package Me.D3rp.arglebargle.compat;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.recipe.DungeonEyeCraftingRecipe;
import Me.D3rp.arglebargle.screen.DungeonEyeCraftingScreen;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeManager;

import java.util.List;

@JeiPlugin
public class JEIModPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.parse(Main.MOD_ID + ":jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new EyeCraftingCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager recipeManager = Minecraft.getInstance().level.getRecipeManager();

        List<DungeonEyeCraftingRecipe> polishingRecipes = recipeManager.getAllRecipesFor(DungeonEyeCraftingRecipe.Type.INSTANCE);
        registration.addRecipes(EyeCraftingCategory.GEM_POLISHING_TYPE, polishingRecipes);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(DungeonEyeCraftingScreen.class, 73, 32, 32, 17,
                EyeCraftingCategory.GEM_POLISHING_TYPE);
    }
}