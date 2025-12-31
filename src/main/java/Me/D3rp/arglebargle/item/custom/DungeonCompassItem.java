package Me.D3rp.arglebargle.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CompassItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.tags.TagKey;

import java.util.Optional;

public class DungeonCompassItem extends CompassItem {

    private final TagKey<Structure> targetTag;
    private final String displayName;
    private final int cooldownTicks;

    public DungeonCompassItem(Properties props, TagKey<Structure> targetTag, String displayName) {
        this(props, targetTag, displayName, 100); // default 5s cooldown
    }

    public DungeonCompassItem(Properties props, TagKey<Structure> targetTag, String displayName, int cooldownTicks) {
        super(props);
        this.targetTag = targetTag;
        this.displayName = displayName;
        this.cooldownTicks = cooldownTicks;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide && level instanceof ServerLevel serverLevel) {
            CompoundTag tag = stack.getOrCreateTag();

            long lastUse = tag.getLong("Cooldown");
            if (level.getGameTime() - lastUse < cooldownTicks) {
                player.displayClientMessage(Component.literal("Compass is recharging..."), true);
                return InteractionResultHolder.sidedSuccess(stack, true);
            }
            tag.putLong("Cooldown", level.getGameTime());

            BlockPos nearest = findNearestDungeon(serverLevel, player.blockPosition());

            if (nearest != null) {
                // Update Lodestone-like NBT for vanilla compass tracking
                tag.putBoolean("LodestoneTracked", true);
                tag.putString("LodestoneDimension", level.dimension().location().toString());

                CompoundTag lodestonePos = new CompoundTag();
                lodestonePos.putInt("X", nearest.getX());
                lodestonePos.putInt("Y", nearest.getY());
                lodestonePos.putInt("Z", nearest.getZ());
                tag.put("LodestonePos", lodestonePos);

                stack.setTag(tag);
                // Force client to see updated item
                player.getInventory().setItem(player.getInventory().selected, stack);
                player.containerMenu.broadcastChanges();

                player.displayClientMessage(Component.literal(displayName + " located!" + " It is at: " + lodestonePos), true);
            } else {
                // Clear target if nothing found
                tag.remove("LodestoneTracked");
                tag.remove("LodestonePos");
                tag.remove("LodestoneDimension");

                stack.setTag(tag);
                player.getInventory().setItem(player.getInventory().selected, stack);
                player.containerMenu.broadcastChanges();

                player.displayClientMessage(Component.literal("No " + displayName + " found!"), true);
            }
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    private BlockPos findNearestDungeon(ServerLevel level, BlockPos origin) {
        if (!level.dimension().equals(Level.OVERWORLD)) return null;

        Registry<Structure> structureRegistry = level.registryAccess().registryOrThrow(Registries.STRUCTURE);
        Optional<HolderSet.Named<Structure>> holderSet = structureRegistry.getTag(targetTag);

        if (holderSet.isEmpty()) {
            System.out.println("Dungeon structure tag not found: " + targetTag.location());
            return null;
        }

        var result = level.getChunkSource()
                .getGenerator()
                .findNearestMapStructure(level, holderSet.get(), origin, 100, false);

        return result != null ? result.getFirst() : null;
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        if (!(entity instanceof Player)) return;
        if (level.isClientSide) return;

        var tag = stack.getOrCreateTag();
        if (!tag.contains("LodestoneDimension")) return;

        String lodestoneDim = tag.getString("LodestoneDimension");
        if (!level.dimension().location().toString().equals(lodestoneDim)) {
            tag.remove("LodestoneTracked");
            tag.remove("LodestonePos");
            tag.remove("LodestoneDimension");
        }
    }

}
