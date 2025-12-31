package Me.D3rp.arglebargle.item;

import Me.D3rp.arglebargle.Main;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Main.MOD_ID);


    public static final RegistryObject<CreativeModeTab> ARGLE_BARGLE_TAB = CREATIVE_MODE_TABS.register("argle_bargle_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SALAMILID_SONG_MUSIC_DISC.get()))
                    .title(Component.translatable("creativetab.arglebargle.arglebargle_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        ModItems.ITEMS.getEntries().forEach(item -> {
                            output.accept(item.get());
                        });
                    }).build());


    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
