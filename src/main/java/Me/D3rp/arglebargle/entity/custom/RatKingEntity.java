package Me.D3rp.arglebargle.entity.custom;

import Me.D3rp.arglebargle.entity.ModEntities;
import Me.D3rp.arglebargle.entity.client.ratking.RatKingBossMusic;
import Me.D3rp.arglebargle.sound.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class RatKingEntity extends Monster {

    /* ---------------- CONSTANTS ---------------- */
    private static final double BOSS_DETECTION_RANGE = 40.0D;

    // 🐀 RAT SUMMONING
    private static final int RAT_SUMMON_COOLDOWN = 20 * 10; // 10 seconds
    private static final int MAX_RATS_NEARBY = 12;
    private static final double RAT_PLAYER_RANGE = 32.0D;
    private static final double RAT_CHECK_RADIUS = 24.0D;

    /* ---------------- STATE ---------------- */
    private int ratSummonTimer = 0;

    /* ---------------- ANIMATION ---------------- */
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    /* ---------------- PHASE ---------------- */
    public enum RatKingPhase {
        PHASE_ONE,
        PHASE_TWO
    }

    private static final EntityDataAccessor<Integer> PHASE =
            SynchedEntityData.defineId(RatKingEntity.class, EntityDataSerializers.INT);

    /* ---------------- BOSS BAR ---------------- */
    private final ServerBossEvent bossEvent =
            new ServerBossEvent(Component.literal("Rat King"),
                    BossEvent.BossBarColor.YELLOW,
                    BossEvent.BossBarOverlay.NOTCHED_20);

    /* ---------------- CLIENT MUSIC ---------------- */
    @OnlyIn(Dist.CLIENT)
    private RatKingBossMusic bossMusic;
    @OnlyIn(Dist.CLIENT)
    private RatKingPhase lastMusicPhase;

    /* ---------------- CONSTRUCTOR ---------------- */
    public RatKingEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.setPersistenceRequired();
    }

    /* ---------------- ATTRIBUTES ---------------- */
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 250.0D)
                .add(Attributes.FOLLOW_RANGE, 48.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.3D);
    }

    /* ---------------- DATA ---------------- */
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(PHASE, 0);
    }

    public RatKingPhase getPhase() {
        return this.entityData.get(PHASE) == 0
                ? RatKingPhase.PHASE_ONE
                : RatKingPhase.PHASE_TWO;
    }

    private void setPhase(RatKingPhase phase) {
        this.entityData.set(PHASE, phase == RatKingPhase.PHASE_ONE ? 0 : 1);
    }

    /* ---------------- AI ---------------- */
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1,
                new MeleeAttackGoal(this, 1.35D, true) {
                    @Override
                    protected double getAttackReachSqr(LivingEntity target) {
                        return getPhase() == RatKingPhase.PHASE_TWO ? 18.0D : 16.0D;
                    }
                });
        this.goalSelector.addGoal(2,
                new WaterAvoidingRandomStrollGoal(this, 0.4D) {
                    @Override
                    public boolean canUse() {
                        return getTarget() == null;
                    }
                });
        this.goalSelector.addGoal(3,
                new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.targetSelector.addGoal(0,
                new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    /* ---------------- TICK ---------------- */
    @Override
    public void tick() {
        super.tick();

        // Client-side only
        if (this.level().isClientSide) {
            setupAnimationStates();
            handleBossMusic();
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();

        // Sprint when aggressive
        if (this.getTarget() != null) {
            this.setSprinting(true);
        }

        // Update boss bar
        bossEvent.setProgress(this.getHealth() / this.getMaxHealth());

        // Phase transition
        if (!this.level().isClientSide
                && getPhase() == RatKingPhase.PHASE_ONE
                && this.getHealth() <= this.getMaxHealth() * 0.5F) {
            enterPhaseTwo();
        }

        // Phase 2 rat summoning
        if (!this.level().isClientSide) {
            handleRatSummoning();
        }
    }

    /* ---------------- DAMAGE ---------------- */
    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean result = super.hurt(source, amount);

        if (source.getEntity() instanceof Player player) {
            this.setTarget(player);
        }

        return result;
    }

    /* ---------------- PHASE TWO ---------------- */
    private void enterPhaseTwo() {
        setPhase(RatKingPhase.PHASE_TWO);

        this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.30D);
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(5.5D);
        this.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(0.9D);

        // Initial summon
        summonRats(6);
        ratSummonTimer = RAT_SUMMON_COOLDOWN;
    }

    /* ---------------- RAT SUMMONING ---------------- */
    private void handleRatSummoning() {
        if (getPhase() != RatKingPhase.PHASE_TWO) return;

        Player nearbyPlayer = this.level().getNearestPlayer(this, RAT_PLAYER_RANGE);
        if (nearbyPlayer == null) return;

        if (ratSummonTimer > 0) {
            ratSummonTimer--;
            return;
        }

        int ratsNearby = this.level().getEntitiesOfClass(
                RatEntity.class,
                this.getBoundingBox().inflate(RAT_CHECK_RADIUS)
        ).size();

        if (ratsNearby >= MAX_RATS_NEARBY) return;

        // Summon wave
        summonRats(3);
        ratSummonTimer = RAT_SUMMON_COOLDOWN;
    }

    private void summonRats(int count) {
        Player targetPlayer = this.level().getNearestPlayer(this, RAT_PLAYER_RANGE);

        for (int i = 0; i < count; i++) {
            RatEntity rat = ModEntities.RAT.get().create(this.level());
            if (rat == null) continue;

            rat.moveTo(
                    this.getX() + (this.random.nextDouble() - 0.5D) * 4.0D,
                    this.getY(),
                    this.getZ() + (this.random.nextDouble() - 0.5D) * 4.0D,
                    this.getYRot(),
                    0
            );

            if (targetPlayer != null) {
                rat.makeAggressive(targetPlayer);
            }

            rat.setPersistenceRequired();
            this.level().addFreshEntity(rat);
        }
    }

    /* ---------------- BOSS BAR ---------------- */
    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bossEvent.removePlayer(player);
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        bossEvent.removeAllPlayers();
    }

    /* ---------------- CLIENT MUSIC ---------------- */
    @OnlyIn(Dist.CLIENT)
    private void handleBossMusic() {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;

        boolean inRange =
                this.isAlive() &&
                        player.distanceTo(this) <= BOSS_DETECTION_RANGE;

        if (!inRange) {
            stopBossMusic();
            return;
        }

        RatKingPhase currentPhase = getPhase();

        if (bossMusic == null || lastMusicPhase != currentPhase) {
            switchMusic(currentPhase);
        }
    }

    @OnlyIn(Dist.CLIENT)
    private void switchMusic(RatKingPhase phase) {
        Minecraft mc = Minecraft.getInstance();

        if (bossMusic != null) {
            bossMusic.startFadeOut();
        }

        SoundEvent sound = switch (phase) {
            case PHASE_ONE -> ModSounds.RAT_KING_PHASE_ONE.get();
            case PHASE_TWO -> ModSounds.RAT_KING_PHASE_TWO.get();
        };

        bossMusic = new RatKingBossMusic(this, sound);
        mc.getSoundManager().play(bossMusic);
        lastMusicPhase = phase;
    }

    @OnlyIn(Dist.CLIENT)
    private void stopBossMusic() {
        if (bossMusic != null) {
            bossMusic.startFadeOut();
            bossMusic = null;
            lastMusicPhase = null;
        }
    }

    /* ---------------- ANIMATION ---------------- */
    private void setupAnimationStates() {
        if (idleAnimationTimeout <= 0) {
            idleAnimationTimeout = this.random.nextInt(40) + 80;
            idleAnimationState.start(this.tickCount);
        } else {
            idleAnimationTimeout--;
        }
    }

    /* ---------------- MISC ---------------- */
    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }
}
