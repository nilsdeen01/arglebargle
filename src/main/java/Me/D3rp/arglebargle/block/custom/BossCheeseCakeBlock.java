package Me.D3rp.arglebargle.block.custom;

import Me.D3rp.arglebargle.entity.ModEntities;
import Me.D3rp.arglebargle.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;


public class BossCheeseCakeBlock extends CakeBlock {

    private static final int SPAWN_RADIUS = 10; // blocks
    private static final int DELAY_TICKS = 220; // 11 seconds (20 ticks = 1 second)
    public static final BooleanProperty ACTIVE = BooleanProperty.create("active");

    public BossCheeseCakeBlock(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any().setValue(ACTIVE, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ACTIVE);
    }

    @Override
    public InteractionResult use(BlockState state,
                                 Level level,
                                 BlockPos pos,
                                 Player player,
                                 InteractionHand hand,
                                 BlockHitResult hit) {

        // Cancel interaction if already active
        if (state.getValue(ACTIVE)) {
            return InteractionResult.PASS; // or FAIL
        }

        if (!level.isClientSide && state.getValue(BITES) == 0) {
            // Mark as active
            level.setBlock(pos, state.setValue(ACTIVE, true), 3);

            // Play music, schedule boss, etc.
            level.playSound(null, pos, ModSounds.RAT_KING_START.get(), SoundSource.RECORDS, 1f, 1f);
            level.scheduleTick(pos, this, DELAY_TICKS);

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    @Override
    public PushReaction getPistonPushReaction(BlockState state) {
        return PushReaction.BLOCK;
    }


    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.tick(state, level, pos, random);

        spawnBossRandomly(level, pos);
    }

    /**
     * Spawn the boss at a random location around the cake.
     */
    private void spawnBossRandomly(ServerLevel level, BlockPos centerPos) {

        level.setBlock(centerPos, Blocks.AIR.defaultBlockState(), 3);

        RandomSource random = level.random;

        // Circular offset
        double angle = random.nextDouble() * 2 * Math.PI;
        double radius = random.nextDouble() * SPAWN_RADIUS;
        int dx = (int) Math.round(Math.cos(angle) * radius);
        int dz = (int) Math.round(Math.sin(angle) * radius);

        // Keep same Y as the cake, or optionally random small offset
        int dy = 0; // you could do: random.nextInt(3) - 1 for small variation

        BlockPos spawnPos = centerPos.offset(dx, dy, dz);

        // Spawn the boss directly here
        Mob mob = ModEntities.RAT_KING.get().create(level);
        if (mob != null) {
            mob.moveTo(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5,
                    random.nextFloat() * 360F, 0);
            level.addFreshEntity(mob);
        }
    }

}