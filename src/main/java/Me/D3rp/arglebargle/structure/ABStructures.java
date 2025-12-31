package Me.D3rp.arglebargle.structure;

import Me.D3rp.arglebargle.Main;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;

public class ABStructures {
    public static final DeferredRegister<StructurePieceType> STRUCTURE_PIECES = DeferredRegister.create(Registries.STRUCTURE_PIECE, Main.MOD_ID);
    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES = DeferredRegister.create(Registries.STRUCTURE_TYPE, Main.MOD_ID);


    public static final StructureRegister SEWER_DUNGEON_REGISTRY = new StructureRegister(ResourceLocation.parse(Main.MOD_ID + ":sewer_dungeon"));
    public static final TagKey<Structure> SEWER_DUNGEON_TARGET = TagKey.create(Registries.STRUCTURE, ResourceLocation.parse(Main.MOD_ID +  ":sewer_dungeon_target"));

    public static void register(IEventBus eventBus){
        STRUCTURE_TYPES.register(eventBus);
        STRUCTURE_PIECES.register(eventBus);
    }


}
