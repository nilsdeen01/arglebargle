package Me.D3rp.arglebargle.entity.client.rat;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.entity.client.ModModelLayers;
import Me.D3rp.arglebargle.entity.custom.RatEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RatRenderer extends MobRenderer<RatEntity, RatModel<RatEntity>> {

    public RatRenderer(EntityRendererProvider.Context pContext){
        super(pContext, new RatModel<>(pContext.bakeLayer(ModModelLayers.RAT_LAYER)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(RatEntity pEntity) {
        return ResourceLocation.parse(Main.MOD_ID + ":textures/entity/rat.png");
    }
}
