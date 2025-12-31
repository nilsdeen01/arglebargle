package Me.D3rp.arglebargle.entity;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.entity.custom.RatEntity;
import Me.D3rp.arglebargle.entity.custom.RatKingEntity;
import Me.D3rp.arglebargle.item.custom.StructurePearlEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Main.MOD_ID);


    public static final RegistryObject<EntityType<RatEntity>> RAT =
            ENTITY_TYPES.register("rat",
                    () -> EntityType.Builder.of(RatEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 0.5f)
                            .build("rat"));

    public static final RegistryObject<EntityType<RatKingEntity>> RAT_KING =
            ENTITY_TYPES.register("rat_king",
                    () -> EntityType.Builder.of(RatKingEntity::new, MobCategory.MONSTER)
                            .sized(3f, 2f)
                            .build("rat_king"));

    public static final RegistryObject<EntityType<StructurePearlEntity>> STRUCTURE_PEARL = ENTITY_TYPES.register("structure_pearl",
            () -> EntityType.Builder.<StructurePearlEntity>of(StructurePearlEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .build(ResourceLocation.parse(Main.MOD_ID + ":structure_pearl").toString()));



    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
