package Me.D3rp.arglebargle.entity.client;

import Me.D3rp.arglebargle.Main;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class ModModelLayers {
    public static final ModelLayerLocation RAT_LAYER = new ModelLayerLocation(
            ResourceLocation.parse(Main.MOD_ID + "rat_layer"), "main"
    );

    public static final ModelLayerLocation RAT_KING_LAYER = new ModelLayerLocation(
            ResourceLocation.parse(Main.MOD_ID + "rat_king_layer"), "main"
    );
}
