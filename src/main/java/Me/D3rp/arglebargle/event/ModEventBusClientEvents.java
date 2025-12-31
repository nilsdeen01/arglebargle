package Me.D3rp.arglebargle.event;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.entity.client.ModModelLayers;
import Me.D3rp.arglebargle.entity.client.rat.RatModel;
import Me.D3rp.arglebargle.entity.client.ratking.RatKingModel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Main.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(ModModelLayers.RAT_LAYER, RatModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.RAT_KING_LAYER, RatKingModel::createBodyLayer);
    }
}
