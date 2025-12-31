package Me.D3rp.arglebargle.block.entity;

import Me.D3rp.arglebargle.recipe.DungeonEyeCraftingRecipe;
import Me.D3rp.arglebargle.screen.DungeonEyeCraftingMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class DungeonEyeCraftingBlockEntity extends BlockEntity implements MenuProvider {

    // ---------------------------
    // Slot layout (MUST match menu)
    // ---------------------------
    public static final int INPUT_START = 0;
    public static final int INPUT_COUNT = 2;
    public static final int OUTPUT_START = 2;
    public static final int OUTPUT_COUNT = 2;
    public static final int TOTAL_SLOTS = 4;

    private final ItemStackHandler itemHandler = new ItemStackHandler(TOTAL_SLOTS) {

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            // Only allow inserting into INPUT slots (0 and 1)
            return slot >= INPUT_START && slot < INPUT_START + INPUT_COUNT;
        }

        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if (!level.isClientSide()) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        }
    };


    private LazyOptional<IItemHandler> lazyItemHandler = LazyOptional.empty();

    private int progress = 0;
    private DungeonEyeCraftingRecipe currentRecipe = null;

    protected final ContainerData data;

    public DungeonEyeCraftingBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.DUNGEON_EYE_CRAFTING_BE.get(), pos, state);

        this.data = new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> progress;
                    case 1 -> currentRecipe != null ? currentRecipe.getCraftingTime() : 0;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                if (index == 0) progress = value;
            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    // ---------------------------
    // Capability
    // ---------------------------
    @Override
    public void onLoad() {
        super.onLoad();
        lazyItemHandler = LazyOptional.of(() -> itemHandler);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        lazyItemHandler.invalidate();
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(
            @NotNull Capability<T> cap,
            @Nullable net.minecraft.core.Direction side
    ) {
        if (cap == ForgeCapabilities.ITEM_HANDLER) {
            return lazyItemHandler.cast();
        }
        return super.getCapability(cap, side);
    }

    // ---------------------------
    // Menu
    // ---------------------------
    @Override
    public Component getDisplayName() {
        return Component.translatable("block.arglebargle.eye_crafting_station");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inv, Player player) {
        return new DungeonEyeCraftingMenu(id, inv, this, data);
    }

    // ---------------------------
    // Saving
    // ---------------------------
    @Override
    protected void saveAdditional(CompoundTag tag) {
        tag.put("inventory", itemHandler.serializeNBT());
        tag.putInt("progress", progress);
        super.saveAdditional(tag);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        itemHandler.deserializeNBT(tag.getCompound("inventory"));
        progress = tag.getInt("progress");
    }

    // ---------------------------
    // Ticking
    // ---------------------------
    public static void tick(Level level, BlockPos pos, BlockState state, DungeonEyeCraftingBlockEntity be) {
        if (level.isClientSide()) return;

        Optional<DungeonEyeCraftingRecipe> recipeOpt = be.getCurrentRecipe();

        if (recipeOpt.isEmpty() || !be.canCraft(recipeOpt.get())) {
            be.progress = 0;
            be.currentRecipe = null;
            return;
        }

        be.currentRecipe = recipeOpt.get();
        be.progress++;

        if (be.progress >= be.currentRecipe.getCraftingTime()) {
            be.craft(be.currentRecipe);
            be.progress = 0;
        }
    }

    // ---------------------------
    // Crafting logic
    // ---------------------------
    private Optional<DungeonEyeCraftingRecipe> getCurrentRecipe() {
        SimpleContainer container = new SimpleContainer(TOTAL_SLOTS);
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            container.setItem(i, itemHandler.getStackInSlot(i));
        }

        return level.getRecipeManager()
                .getRecipeFor(DungeonEyeCraftingRecipe.Type.INSTANCE, container, level);
    }

    private boolean canCraft(DungeonEyeCraftingRecipe recipe) {
        NonNullList<ItemStack> outputs = recipe.getAllOutputs(level.registryAccess());

        for (int i = 0; i < outputs.size(); i++) {
            if (!canInsert(OUTPUT_START + i, outputs.get(i))) {
                return false;
            }
        }
        return true;
    }

    private boolean canInsert(int slot, ItemStack stack) {
        ItemStack existing = itemHandler.getStackInSlot(slot);
        return existing.isEmpty()
                || (ItemStack.isSameItemSameTags(existing, stack)
                && existing.getCount() + stack.getCount() <= existing.getMaxStackSize());
    }

    private void craft(DungeonEyeCraftingRecipe recipe) {
        for (int i = 0; i < INPUT_COUNT; i++) {
            consumeInputWithRemainder(INPUT_START + i);
        }

        NonNullList<ItemStack> outputs = recipe.getAllOutputs(level.registryAccess());
        for (int i = 0; i < outputs.size(); i++) {
            insertOutput(OUTPUT_START + i, outputs.get(i));
        }
    }

    private void consumeInputWithRemainder(int slot) {
        ItemStack stack = itemHandler.getStackInSlot(slot);

        if (stack.isEmpty()) return;

        ItemStack remainder = ItemStack.EMPTY;

        if (stack.hasCraftingRemainingItem()) {
            remainder = stack.getCraftingRemainingItem();
        }

        itemHandler.extractItem(slot, 1, false);

        if (!remainder.isEmpty()) {
            ItemStack current = itemHandler.getStackInSlot(slot);
            if (current.isEmpty()) {
                itemHandler.setStackInSlot(slot, remainder.copy());
            } else {
                // fallback: try output slots
                for (int i = OUTPUT_START; i < OUTPUT_START + OUTPUT_COUNT; i++) {
                    if (itemHandler.insertItem(i, remainder.copy(), false).isEmpty()) {
                        break;
                    }
                }
            }
        }
    }


    private void insertOutput(int slot, ItemStack stack) {
        ItemStack existing = itemHandler.getStackInSlot(slot);

        if (existing.isEmpty()) {
            itemHandler.setStackInSlot(slot, stack.copy());
        } else if (ItemStack.isSameItemSameTags(existing, stack)) {
            existing.grow(stack.getCount());
        }
    }

    // ---------------------------
    // Drops
    // ---------------------------
    public void drops() {
        SimpleContainer container = new SimpleContainer(TOTAL_SLOTS);
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            container.setItem(i, itemHandler.getStackInSlot(i));
        }
        Containers.dropContents(level, worldPosition, container);
    }

    // ---------------------------
    // Networking
    // ---------------------------
    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag() {
        return saveWithoutMetadata();
    }
}
