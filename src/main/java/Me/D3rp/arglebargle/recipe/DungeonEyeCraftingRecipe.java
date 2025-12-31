package Me.D3rp.arglebargle.recipe;

import Me.D3rp.arglebargle.Main;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class DungeonEyeCraftingRecipe implements Recipe<SimpleContainer> {

    private final NonNullList<Ingredient> inputs;
    private final NonNullList<ItemStack> outputs;
    private final int craftingTime;
    private final ResourceLocation id;

    public DungeonEyeCraftingRecipe(NonNullList<Ingredient> inputs, NonNullList<ItemStack> outputs, int craftingTime, ResourceLocation id) {
        this.inputs = inputs;
        this.outputs = outputs;
        this.craftingTime = craftingTime;
        this.id = id;
    }

    public int getCraftingTime() {
        return craftingTime;
    }

    @Override
    public boolean matches(SimpleContainer container, Level level) {
        if (level.isClientSide()) return false;
        for (int i = 0; i < inputs.size(); i++) {
            if (!inputs.get(i).test(container.getItem(i))) return false;
        }
        return true;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return inputs;
    }

    @Override
    public ItemStack assemble(SimpleContainer container, @Nullable RegistryAccess registryAccess) {
        return outputs.isEmpty() ? ItemStack.EMPTY : outputs.get(0).copy();
    }

    public NonNullList<ItemStack> getAllOutputs(@Nullable RegistryAccess registryAccess) {
        NonNullList<ItemStack> result = NonNullList.create();
        for (ItemStack stack : outputs) result.add(stack.copy());
        return result;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registryAccess) {
        return assemble(null, registryAccess);
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return Serializer.INSTANCE;
    }

    @Override
    public RecipeType<?> getType() {
        return Type.INSTANCE;
    }

    public static class Type implements RecipeType<DungeonEyeCraftingRecipe> {
        public static final Type INSTANCE = new Type();
        public static final String ID = "eye_crafting";
    }

    public static class Serializer implements RecipeSerializer<DungeonEyeCraftingRecipe> {

        public static final Serializer INSTANCE = new Serializer();
        public static final ResourceLocation ID = ResourceLocation.parse(Main.MOD_ID + ":eye_crafting");

        @Override
        public DungeonEyeCraftingRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
            // Inputs
            JsonArray ingredients = GsonHelper.getAsJsonArray(json, "ingredients");
            NonNullList<Ingredient> inputList = NonNullList.withSize(ingredients.size(), Ingredient.EMPTY);
            for (int i = 0; i < ingredients.size(); i++) {
                inputList.set(i, Ingredient.fromJson(ingredients.get(i)));
            }

            // Outputs
            JsonArray outputsJson = GsonHelper.getAsJsonArray(json, "outputs");
            NonNullList<ItemStack> outputList = NonNullList.create();
            for (int i = 0; i < outputsJson.size(); i++) {
                outputList.add(ShapedRecipe.itemStackFromJson(outputsJson.get(i).getAsJsonObject()));
            }

            // Crafting time
            int time = GsonHelper.getAsInt(json, "craftingTime", 78);

            return new DungeonEyeCraftingRecipe(inputList, outputList, time, recipeId);
        }

        @Nullable
        @Override
        public DungeonEyeCraftingRecipe fromNetwork(ResourceLocation recipeId, FriendlyByteBuf buffer) {
            int inputSize = buffer.readInt();
            NonNullList<Ingredient> inputList = NonNullList.withSize(inputSize, Ingredient.EMPTY);
            for (int i = 0; i < inputSize; i++) inputList.set(i, Ingredient.fromNetwork(buffer));

            int outputSize = buffer.readInt();
            NonNullList<ItemStack> outputList = NonNullList.create();
            for (int i = 0; i < outputSize; i++) outputList.add(buffer.readItem());

            int time = buffer.readInt();
            return new DungeonEyeCraftingRecipe(inputList, outputList, time, recipeId);
        }

        @Override
        public void toNetwork(FriendlyByteBuf buffer, DungeonEyeCraftingRecipe recipe) {
            buffer.writeInt(recipe.inputs.size());
            for (Ingredient ingredient : recipe.inputs) ingredient.toNetwork(buffer);

            buffer.writeInt(recipe.outputs.size());
            for (ItemStack stack : recipe.outputs) buffer.writeItemStack(stack, false);

            buffer.writeInt(recipe.getCraftingTime());
        }
    }
}
