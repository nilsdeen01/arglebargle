package Me.D3rp.arglebargle;

import Me.D3rp.arglebargle.block.ModBlocks;
import Me.D3rp.arglebargle.block.entity.ModBlockEntities;
import Me.D3rp.arglebargle.entity.ModEntities;
import Me.D3rp.arglebargle.entity.client.rat.RatRenderer;
import Me.D3rp.arglebargle.entity.client.ratking.RatKingRenderer;
import Me.D3rp.arglebargle.entity.renderer.StructurePearlRenderer;
import Me.D3rp.arglebargle.fluid.ModFluidTypes;
import Me.D3rp.arglebargle.fluid.ModFluids;
import Me.D3rp.arglebargle.item.ModCreativeModeTabs;
import Me.D3rp.arglebargle.item.ModItems;
import Me.D3rp.arglebargle.recipe.ModRecipes;
import Me.D3rp.arglebargle.screen.DungeonEyeCraftingScreen;
import Me.D3rp.arglebargle.screen.ModMenuTypes;
import Me.D3rp.arglebargle.sound.ModSounds;
import Me.D3rp.arglebargle.structure.ABStructures;
import com.mojang.logging.LogUtils;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Main.MOD_ID)
public class Main {

    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "arglebargle";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public Main() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);


        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        ModCreativeModeTabs.register(modEventBus);

        ModItems.register(modEventBus);

        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);

        ModSounds.register(modEventBus);

        ModEntities.register(modEventBus);

        ModFluids.register(modEventBus);
        ModFluidTypes.register(modEventBus);

        ABStructures.register(modEventBus);

        ModMenuTypes.register(modEventBus);

        ModRecipes.register(modEventBus);
        ModRecipes.SERIALIZERS.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register(ModEntities.RAT.get(), RatRenderer::new);
            EntityRenderers.register(ModEntities.RAT_KING.get(), RatKingRenderer::new);
            EntityRenderers.register(ModEntities.STRUCTURE_PEARL.get(), StructurePearlRenderer::new);

            ItemBlockRenderTypes.setRenderLayer(ModFluids.SOURCE_SEWER_WATER.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModFluids.FLOWING_SEWER_WATER.get(), RenderType.translucent());

            MenuScreens.register(ModMenuTypes.DUNGEON_EYE_CRAFTING_MENU.get(), DungeonEyeCraftingScreen::new);

        }
    }
}
