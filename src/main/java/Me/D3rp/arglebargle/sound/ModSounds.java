package Me.D3rp.arglebargle.sound;

import Me.D3rp.arglebargle.Main;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, Main.MOD_ID);

    public static final RegistryObject<SoundEvent> RAT_SQUEAK = registerSoundEvents("rat_squeak");
    public static final RegistryObject<SoundEvent> RAT_DIES = registerSoundEvents("rat_dies");


    public static final RegistryObject<SoundEvent> SALAMILID_SONG = registerSoundEvents("salamilid_song");
    public static final RegistryObject<SoundEvent> GAYGOOSE_SONG = registerSoundEvents("gaygoose_song");

    public static final RegistryObject<SoundEvent> RAT_KING_START = registerSoundEvents("rat_king_start");
    public static final RegistryObject<SoundEvent> RAT_KING_PHASE_ONE = registerSoundEvents("rat_king_phase_one");
    public static final RegistryObject<SoundEvent> RAT_KING_PHASE_TWO = registerSoundEvents("rat_king_phase_two");



    private static RegistryObject<SoundEvent> registerSoundEvents(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(Main.MOD_ID, name)));
    }
    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
