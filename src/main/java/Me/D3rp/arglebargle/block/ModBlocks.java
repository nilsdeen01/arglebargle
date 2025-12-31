package Me.D3rp.arglebargle.block;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.block.custom.BossCheeseCakeBlock;
import Me.D3rp.arglebargle.block.custom.DungeonEyeCraftingBlock;
import Me.D3rp.arglebargle.fluid.ModFluids;
import Me.D3rp.arglebargle.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

import static net.minecraft.world.level.block.Blocks.OAK_PLANKS;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Main.MOD_ID);

    /*
        Blocks
     */

    public static final RegistryObject<LiquidBlock> SEWER_WATER_BLOCK = BLOCKS.register("sewer_water_block",
            () -> new LiquidBlock(ModFluids.SOURCE_SEWER_WATER, BlockBehaviour.Properties.copy(Blocks.WATER)));

    public static final RegistryObject<CakeBlock> CHEESE_WHEEL = registerBlock("cheese_wheel",
            () -> new CakeBlock(BlockBehaviour.Properties.copy(Blocks.CAKE)));

    public static final RegistryObject<CakeBlock> BOSS_CHEESE_WHEEL = registerBlock("boss_cheese",
            () -> new BossCheeseCakeBlock(BlockBehaviour.Properties.copy(Blocks.CAKE).strength(-1f, 360000000f)));

    public static final RegistryObject<Block> DUNGEON_EYE_CRAFTING_STATION = registerBlock(
            "dungeon_eye_crafting_station",
            () -> new DungeonEyeCraftingBlock(BlockBehaviour.Properties.copy(OAK_PLANKS).noOcclusion()));

    /*
        Helper functions
     */
    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}
