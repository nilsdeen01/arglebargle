package Me.D3rp.arglebargle.block.entity;

import Me.D3rp.arglebargle.recipe.DungeonEyeCraftingRecipe;
import Me.D3rp.arglebargle.screen.DungeonEyeCraftingMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Direction;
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

    private final ItemStackHandler itemHandler = new ItemStackHandler(10) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if (!level.isClientSide()) level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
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
                return 2; // progress + maxProgress
            }
        };
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ITEM_HANDLER) return lazyItemHandler.cast();
        return super.getCapability(cap, side);
    }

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

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) inventory.setItem(i, itemHandler.getStackInSlot(i));
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.arglebargle.eye_crafting_station");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new DungeonEyeCraftingMenu(containerId, playerInventory, this, this.data);
    }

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
    public void tick(Level level, BlockPos pos, BlockState state) {
        Optional<DungeonEyeCraftingRecipe> recipeOpt = getCurrentRecipe();

        if (recipeOpt.isEmpty() || !hasRecipe(recipeOpt.get())) {
            progress = 0;
            currentRecipe = null;
            setChanged(level, pos, state);
            return;
        }

        currentRecipe = recipeOpt.get();
        progress++;
        setChanged(level, pos, state);

        if (progress >= currentRecipe.getCraftingTime()) {
            craftItem(currentRecipe);
            progress = 0;
        }
    }

    public static <T extends DungeonEyeCraftingBlockEntity> void tick(Level level, BlockPos pos, BlockState state, T blockEntity) {
        blockEntity.tick(level, pos, state);
    }

    private boolean hasRecipe(DungeonEyeCraftingRecipe recipe) {
        NonNullList<ItemStack> outputs = recipe.getAllOutputs(level.registryAccess());
        for (int i = 0; i < outputs.size(); i++) {
            if (!canInsertItem(i + recipe.getIngredients().size(), outputs.get(i))) return false;
        }
        return true;
    }

    private boolean canInsertItem(int slot, ItemStack stack) {
        ItemStack existing = itemHandler.getStackInSlot(slot);
        return existing.isEmpty() || (existing.is(stack.getItem()) && existing.getCount() + stack.getCount() <= existing.getMaxStackSize());
    }

    private Optional<DungeonEyeCraftingRecipe> getCurrentRecipe() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) inventory.setItem(i, itemHandler.getStackInSlot(i));

        return level.getRecipeManager().getRecipeFor(DungeonEyeCraftingRecipe.Type.INSTANCE, inventory, level);
    }

    private void craftItem(DungeonEyeCraftingRecipe recipe) {
        for (int i = 0; i < recipe.getIngredients().size(); i++) consumeItem(i);

        NonNullList<ItemStack> outputs = recipe.getAllOutputs(level.registryAccess());
        for (int i = 0; i < outputs.size(); i++) insertOutput(i + recipe.getIngredients().size(), outputs.get(i));
    }

    private void consumeItem(int slot) {
        ItemStack stack = itemHandler.extractItem(slot, 1, false);
        if (stack.isEmpty()) return;

        stack = stack.copy();
        itemHandler.setStackInSlot(slot, stack); // optional safety
    }

    private void insertOutput(int slot, ItemStack stack) {
        ItemStack existing = itemHandler.getStackInSlot(slot);
        if (existing.isEmpty()) itemHandler.setStackInSlot(slot, stack.copy());
        else if (existing.is(stack.getItem())) existing.grow(stack.getCount());
    }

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
