package Me.D3rp.arglebargle.block.entity;


import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.block.ModBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Main.MOD_ID);

    public static final RegistryObject<BlockEntityType<DungeonEyeCraftingBlockEntity>> DUNGEON_EYE_CRAFTING_BE =
            BLOCK_ENTITIES.register("dungeon_eye_crafting_be", () ->
                    BlockEntityType.Builder.of(DungeonEyeCraftingBlockEntity::new,
                            ModBlocks.DUNGEON_EYE_CRAFTING_STATION.get()).build(null));


    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}