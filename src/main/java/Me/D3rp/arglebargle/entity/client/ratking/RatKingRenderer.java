package Me.D3rp.arglebargle.entity.client.ratking;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.entity.client.ModModelLayers;
import Me.D3rp.arglebargle.entity.custom.RatKingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RatKingRenderer extends MobRenderer<RatKingEntity, RatKingModel<RatKingEntity>> {

    public RatKingRenderer(EntityRendererProvider.Context pContext){
        super(pContext, new RatKingModel<>(pContext.bakeLayer(ModModelLayers.RAT_KING_LAYER)), 1.5f);
    }

    @Override
    protected void scale(RatKingEntity entity, PoseStack poseStack, float partialTick) {
        float scale = 2.0f;
        poseStack.scale(scale, scale, scale);
    }

    @Override
    public ResourceLocation getTextureLocation(RatKingEntity pEntity) {
        return ResourceLocation.parse(Main.MOD_ID + ":textures/entity/rat_king.png");
    }
}
