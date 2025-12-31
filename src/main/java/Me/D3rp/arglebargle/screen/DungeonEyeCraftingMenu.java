package Me.D3rp.arglebargle.screen;

import Me.D3rp.arglebargle.block.ModBlocks;
import Me.D3rp.arglebargle.block.entity.DungeonEyeCraftingBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.SlotItemHandler;

public class DungeonEyeCraftingMenu extends AbstractContainerMenu {

    public final DungeonEyeCraftingBlockEntity blockEntity;
    private final Level level;
    private final ContainerData data;

    // Slot indexes
    public enum CraftingSlots {
        INPUT1(0),
        INPUT2(1),
        OUTPUT1(2),
        OUTPUT2(3);

        private final int slotIndex;

        CraftingSlots(int slotIndex) {
            this.slotIndex = slotIndex;
        }

        public int getSlotIndex() {
            return slotIndex;
        }
    }

    // Constructor for client (from packet)
    public DungeonEyeCraftingMenu(int containerId, Inventory inv, FriendlyByteBuf extraData) {
        this(containerId, inv, inv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(2));
    }

    // Constructor for server
    public DungeonEyeCraftingMenu(int containerId, Inventory inv, BlockEntity entity, ContainerData data) {
        super(ModMenuTypes.DUNGEON_EYE_CRAFTING_MENU.get(), containerId);
        checkContainerSize(inv, 4);

        this.blockEntity = (DungeonEyeCraftingBlockEntity) entity;
        this.level = inv.player.level();
        this.data = data;

        // Add player inventory and hotbar
        addPlayerInventory(inv);
        addPlayerHotbar(inv);

        // Add block entity slots
        this.blockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER).ifPresent(iItemHandler -> {
            this.addSlot(new SlotItemHandler(iItemHandler, CraftingSlots.INPUT1.getSlotIndex(), 28, 33));
            this.addSlot(new SlotItemHandler(iItemHandler, CraftingSlots.INPUT2.getSlotIndex(), 49, 33));
            this.addSlot(new SlotItemHandler(iItemHandler, CraftingSlots.OUTPUT1.getSlotIndex(), 113, 33));
            this.addSlot(new SlotItemHandler(iItemHandler, CraftingSlots.OUTPUT2.getSlotIndex(), 134, 33));
        });

        // Sync ContainerData to client
        addDataSlots(data);
    }

    // Check if crafting is in progress
    public boolean isCrafting() {
        return data.get(0) > 0;
    }

    // Get scaled progress for the arrow
    public int getScaledProgress() {
        int progress = data.get(0);
        int maxProgress = data.get(1);
        int progressArrowSize = 26;

        return maxProgress != 0 ? progress * progressArrowSize / maxProgress : 0;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()),
                player, ModBlocks.DUNGEON_EYE_CRAFTING_STATION.get());
    }

    @Override
    public ItemStack quickMoveStack(Player playerIn, int index) {
        Slot sourceSlot = slots.get(index);
        if (sourceSlot == null || !sourceSlot.hasItem()) return ItemStack.EMPTY;
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copyOfSourceStack = sourceStack.copy();

        int VANILLA_SLOT_COUNT = 36;
        int TE_INVENTORY_FIRST_SLOT_INDEX = VANILLA_SLOT_COUNT;
        int TE_INVENTORY_SLOT_COUNT = 4;

        if (index < VANILLA_SLOT_COUNT) {
            if (!moveItemStackTo(sourceStack, TE_INVENTORY_FIRST_SLOT_INDEX, TE_INVENTORY_FIRST_SLOT_INDEX + TE_INVENTORY_SLOT_COUNT, false))
                return ItemStack.EMPTY;
        } else if (index < TE_INVENTORY_FIRST_SLOT_INDEX + TE_INVENTORY_SLOT_COUNT) {
            if (!moveItemStackTo(sourceStack, 0, VANILLA_SLOT_COUNT, false))
                return ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }

        if (sourceStack.isEmpty()) {
            sourceSlot.set(ItemStack.EMPTY);
        } else {
            sourceSlot.setChanged();
        }

        sourceSlot.onTake(playerIn, sourceStack);
        return copyOfSourceStack;
    }

    // ---------------------------
    // Player inventory helper methods
    // ---------------------------
    private void addPlayerInventory(Inventory playerInventory) {
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }
}
