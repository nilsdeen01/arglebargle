package Me.D3rp.arglebargle.entity.client.ratking;

import Me.D3rp.arglebargle.entity.custom.RatKingEntity;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class RatKingBossMusic extends AbstractTickableSoundInstance {

    private final RatKingEntity boss;

    private boolean fadingOut = false;
    private int fadeTicks = 0;
    private static final int MAX_FADE_TICKS = 40;

    public RatKingBossMusic(RatKingEntity boss, SoundEvent sound) {
        super(sound, SoundSource.RECORDS, RandomSource.create());
        this.boss = boss;

        this.looping = true;
        this.volume = 1.0F;
        this.pitch = 1.0F;
        this.relative = false;

        // 🔥 THIS IS THE MISSING PIECE
        this.x = boss.getX();
        this.y = boss.getY();
        this.z = boss.getZ();
    }


    @Override
    public void tick() {
        if (!boss.isAlive()) {
            startFadeOut();
        }

        // 🔥 Keep sound attached to boss
        this.x = boss.getX();
        this.y = boss.getY();
        this.z = boss.getZ();

        if (fadingOut) {
            fadeTicks++;
            volume = 1.0F * (1.0F - (float) fadeTicks / MAX_FADE_TICKS);

            if (fadeTicks >= MAX_FADE_TICKS) {
                stop();
            }
        }
    }

    public void startFadeOut() {
        if (!fadingOut) {
            fadingOut = true;
            fadeTicks = 0;
        }
    }

    @Override
    public boolean canPlaySound() {
        return true;
    }
}
