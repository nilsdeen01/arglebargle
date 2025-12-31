package Me.D3rp.arglebargle.utils;

import Me.D3rp.arglebargle.Main;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.structure.Structure;

public class ModStructureTags {
    public static final TagKey<Structure> SEWER_DUNGEON = TagKey.create(
            Registries.STRUCTURE,
            ResourceLocation.parse(Main.MOD_ID + ":sewer_dungeon")
    );
}