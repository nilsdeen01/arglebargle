package Me.D3rp.arglebargle.datagen;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.block.ModBlocks;
import Me.D3rp.arglebargle.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Main.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.SALAMILID_SONG_MUSIC_DISC);
        simpleItem(ModItems.GAYGOOSE_SONG_MUSIC_DISC);
        simpleItem(ModItems.RAT_KING_PHASE_ONE_DISC);
        simpleItem(ModItems.RAT_KING_PHASE_TWO_DISC);
        simpleItem(ModItems.SEWER_WATER_BUCKET);
        simpleItem(ModItems.STRUCTURE_PEARL);

        simpleCake(ModBlocks.CHEESE_WHEEL);
        simpleCake(ModBlocks.BOSS_CHEESE_WHEEL);


        withExistingParent(ModItems.RAT_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.RAT_KING_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.SEWER_COMPASS.getId().getPath(), mcLoc("item/compass"));
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(
                item.getId().getPath(),
                ResourceLocation.parse("item/generated")
        ).texture(
                "layer0",
                ResourceLocation.parse(Main.MOD_ID + ":item/" + item.getId().getPath())
        );
    }

    private ItemModelBuilder simpleCake(RegistryObject<? extends Block> cake) {
        return withExistingParent(
                cake.getId().getPath(),
                modLoc("block/" + cake.getId().getPath() + "_0")
        );
    }

    private ItemModelBuilder simpleBlockItem(RegistryObject<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse(":item/generated")).texture("layer0",
                ResourceLocation.parse(Main.MOD_ID + ":item/" + item.getId().getPath()));
    }

}