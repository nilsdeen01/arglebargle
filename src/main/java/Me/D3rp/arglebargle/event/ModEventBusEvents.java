package Me.D3rp.arglebargle.event;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.entity.ModEntities;
import Me.D3rp.arglebargle.entity.custom.RatEntity;
import Me.D3rp.arglebargle.entity.custom.RatKingEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Main.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerLayer(EntityAttributeCreationEvent event){
        event.put(ModEntities.RAT.get(), RatEntity.createAttributes().build());
        event.put(ModEntities.RAT_KING.get(), RatKingEntity.createAttributes().build());
    }
}
