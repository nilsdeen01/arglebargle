package Me.D3rp.arglebargle.datagen;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Main.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        cakeBlock(ModBlocks.CHEESE_WHEEL, "cheese");
        cakeBlock(ModBlocks.BOSS_CHEESE_WHEEL, "cheese");

        simpleBlockWithItem(ModBlocks.DUNGEON_EYE_CRAFTING_STATION.get(),
                new ModelFile.UncheckedModelFile(modLoc("block/dungeon_eye_crafting_station")));
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }

    private void cakeBlock(RegistryObject<? extends Block> block, String textureName) {
        ResourceLocation top = modLoc("block/" + textureName + "_top");
        ResourceLocation side = modLoc("block/" + textureName + "_side");
        ResourceLocation bottom = modLoc("block/" + textureName + "_bottom");
        ResourceLocation inside = modLoc("block/" + textureName + "_inner");

        ModelFile[] models = new ModelFile[7];

        for (int i = 0; i < 7; i++) {
            String modelName = block.getId().getPath() + "_" + i;

            models[i] = models().withExistingParent(
                            modelName,
                            mcLoc(i == 0 ? "block/cake" : "block/cake_slice" + i)
                    ).texture("top", top)
                    .texture("side", side)
                    .texture("bottom", bottom)
                    .texture("inside", inside);
        }

        getVariantBuilder(block.get())
                .forAllStates(state -> {
                    int bites = state.getValue(CakeBlock.BITES);
                    return ConfiguredModel.builder()
                            .modelFile(models[bites])
                            .build();
                });
    }

}