package Me.D3rp.arglebargle.fluid;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.block.ModBlocks;
import Me.D3rp.arglebargle.item.ModItems;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(ForgeRegistries.FLUIDS, Main.MOD_ID);

    public static final RegistryObject<FlowingFluid> SOURCE_SEWER_WATER = FLUIDS.register("sewer_water_fluid",
            () -> new ForgeFlowingFluid.Source(ModFluids.SEWER_WATER_FLUID_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_SEWER_WATER = FLUIDS.register("flowing_sewer_water",
            () -> new ForgeFlowingFluid.Flowing(ModFluids.SEWER_WATER_FLUID_PROPERTIES));


    public static final ForgeFlowingFluid.Properties SEWER_WATER_FLUID_PROPERTIES = new ForgeFlowingFluid.Properties(
            ModFluidTypes.SEWER_WATER_FLUID_TYPE, SOURCE_SEWER_WATER, FLOWING_SEWER_WATER)
            .slopeFindDistance(2).levelDecreasePerBlock(2).block(ModBlocks.SEWER_WATER_BLOCK)
            .bucket(ModItems.SEWER_WATER_BUCKET);


    public static void register(IEventBus eventBus) {
        FLUIDS.register(eventBus);
    }
}