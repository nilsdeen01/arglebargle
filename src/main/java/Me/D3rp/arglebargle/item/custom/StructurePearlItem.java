package Me.D3rp.arglebargle.item.custom;

import Me.D3rp.arglebargle.structure.ABStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class StructurePearlItem extends Item {


    public StructurePearlItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand usedHand) {
        ItemStack itemStack = player.getItemInHand(usedHand);

        player.startUsingItem(usedHand);

        if (level instanceof ServerLevel serverLevel) {
            BlockPos blockPos = serverLevel.findNearestMapStructure(ABStructures.SEWER_DUNGEON_TARGET, player.blockPosition(), 100, false);
            if (blockPos != null) {
                StructurePearlEntity entity = new StructurePearlEntity(level, player.getX(), player.getEyeY(), player.getZ());
                entity.setItem(itemStack);
                entity.initTargetPos(blockPos);
                level.addFreshEntity(entity);
                level.playSound(
                        null,
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        SoundEvents.ENDER_EYE_LAUNCH,
                        SoundSource.NEUTRAL,
                        0.5f,
                        0.4f / level.getRandom().nextFloat() * 0.4f + 0.8f
                );
                // decrease item stack by 1 if not in creative
                if (!player.getAbilities().instabuild) itemStack.shrink(1);

                player.swing(usedHand, true);
                return InteractionResultHolder.success(itemStack);
            }
            return InteractionResultHolder.success(itemStack);
        }
        return InteractionResultHolder.success(itemStack);
    }
}
