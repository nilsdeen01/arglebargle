package Me.D3rp.arglebargle.compat;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.block.ModBlocks;
import Me.D3rp.arglebargle.recipe.DungeonEyeCraftingRecipe;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class EyeCraftingCategory implements IRecipeCategory<DungeonEyeCraftingRecipe> {
    public static final ResourceLocation UID = ResourceLocation.parse(Main.MOD_ID + ":eye_crafting");
    public static final ResourceLocation TEXTURE = ResourceLocation.parse(Main.MOD_ID + ":textures/gui/dungeon_eye_crafting_station_gui.png");

    public static final RecipeType<DungeonEyeCraftingRecipe> GEM_POLISHING_TYPE =
            new RecipeType<>(UID, DungeonEyeCraftingRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;

    public EyeCraftingCategory(IGuiHelper helper) {
        this.background = helper.createDrawable(TEXTURE, 0, 0, 176, 83);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModBlocks.DUNGEON_EYE_CRAFTING_STATION.get()));
    }

    @Override
    public RecipeType<DungeonEyeCraftingRecipe> getRecipeType() {
        return GEM_POLISHING_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("block.arglebargle.block.arglebargle.eye_crafting_station");
    }

    @Override
    public IDrawable getBackground() {
        return this.background;
    }

    @Override
    public IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, DungeonEyeCraftingRecipe recipe, IFocusGroup focuses) {
        // Add inputs dynamically
        int startX = 28;
        int startY = 33;
        int spacing = 21;

        for (int i = 0; i < recipe.getIngredients().size(); i++) {
            builder.addSlot(RecipeIngredientRole.INPUT, startX + i * spacing, startY)
                    .addIngredients(recipe.getIngredients().get(i));
        }

        // Add outputs dynamically
        NonNullList<ItemStack> outputs = recipe.getAllOutputs(null);
        startX = 113;
        startY = 33;

        for (int i = 0; i < outputs.size(); i++) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, startX + i * spacing, startY)
                    .addItemStack(outputs.get(i));
        }
    }

}