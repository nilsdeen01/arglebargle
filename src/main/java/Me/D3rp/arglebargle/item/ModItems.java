package Me.D3rp.arglebargle.item;

import Me.D3rp .arglebargle.Main;
import Me.D3rp.arglebargle.entity.ModEntities;
import Me.D3rp.arglebargle.fluid.ModFluids;
import Me.D3rp.arglebargle.item.custom.DungeonCompassItem;
import Me.D3rp.arglebargle.item.custom.StructurePearlItem;
import Me.D3rp.arglebargle.sound.ModSounds;
import Me.D3rp.arglebargle.structure.ABStructures;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.RecordItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;


public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Main.MOD_ID);

    public static final RegistryObject<Item> SALAMILID_SONG_MUSIC_DISC = ITEMS.register("salamilid_song",
            () -> new RecordItem(6, ModSounds.SALAMILID_SONG, new Item.Properties().stacksTo(1), 1480));

    public static final RegistryObject<Item> GAYGOOSE_SONG_MUSIC_DISC = ITEMS.register("gaygoose_song",
            () -> new RecordItem(6, ModSounds.GAYGOOSE_SONG, new Item.Properties().stacksTo(1), 2820));

    public static final RegistryObject<Item> RAT_KING_PHASE_ONE_DISC = ITEMS.register("rat_king_phase_one",
            () -> new RecordItem(6, ModSounds.RAT_KING_PHASE_ONE, new Item.Properties().stacksTo(1), 1540));

    public static final RegistryObject<Item> RAT_KING_PHASE_TWO_DISC = ITEMS.register("rat_king_phase_two",
            () -> new RecordItem(6, ModSounds.RAT_KING_PHASE_TWO, new Item.Properties().stacksTo(1), 2820));

    public static final RegistryObject<Item> RAT_SPAWN_EGG = ITEMS.register("rat_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.RAT, 0x444744, 0xc4c4c4, new Item.Properties()));


    public static final RegistryObject<Item> RAT_KING_SPAWN_EGG = ITEMS.register("rat_king_spawn_egg",
            () -> new ForgeSpawnEggItem(
                    ModEntities.RAT_KING,
                    0x444744,
                    0x9ace00,
                    new Item.Properties()
            ));

    public static final RegistryObject<Item> SEWER_COMPASS = ITEMS.register(
            "sewer_compass",
            () -> new DungeonCompassItem(
                    new Item.Properties().stacksTo(1),
                    ABStructures.SEWER_DUNGEON_TARGET,
                    "Sewer Dungeon"
            )
    );

    public static final RegistryObject<Item> STRUCTURE_PEARL = ITEMS.register("structure_pearl",
            () -> new StructurePearlItem(new Item.Properties()));



    public static final RegistryObject<Item> SEWER_WATER_BUCKET = ITEMS.register("sewer_water_bucket",
            () -> new BucketItem(ModFluids.SOURCE_SEWER_WATER,

                    new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET)));







    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
