package io.yukkuric.thaumaturge_hacks.datagen;

import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.aspect.TTAspects;
import com.leclowndu93150.thaumaturge.data.recipe.builders.workbench.ArcaneWorkbenchShapedRecipeBuilder;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import io.yukkuric.thaumaturge_hacks.block.THBlocks;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.concurrent.CompletableFuture;

public class ThaumaturgeHacksRecipeProvider extends RecipeProvider {
    private HolderLookup.Provider registries;
    private HolderGetter<Item> items;

    public ThaumaturgeHacksRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput, HolderLookup.Provider provider) {
        this.registries = provider;
        this.items = provider.lookupOrThrow(Registries.ITEM);

        ArcaneWorkbenchShapedRecipeBuilder thaumiumRod = arcaneShaped(new ItemStack(THBlocks.RIFT_ROD_THAUMIUM.get()), 114)
                .define('I', TTItems.INGOT_THAUMIUM.get())
                .pattern(" I ")
                .pattern(" I ")
                .pattern(" I ")
                .allAspects();
        thaumiumRod
                .unlockedBy("has_ingot_thaumium", has(TTItems.INGOT_THAUMIUM.get()))
                .save(recipeOutput);

        ArcaneWorkbenchShapedRecipeBuilder voidRod = arcaneShaped(new ItemStack(THBlocks.RIFT_ROD_VOID.get()), 514)
                .define('I', TTItems.INGOT_VOID.get())
                .pattern(" I ")
                .pattern(" I ")
                .pattern(" I ");
        for (var aspect : TTAspects.PRIMALS) {
            voidRod.aspect(aspect, 3);
        }
        voidRod
                .unlockedBy("has_ingot_void", has(TTItems.INGOT_VOID.get()))
                .save(recipeOutput);
    }

    private ArcaneWorkbenchShapedRecipeBuilder arcaneShaped(ItemStack result, int vis) {
        return new ArcaneWorkbenchShapedRecipeBuilder(
                RecipeCategory.MISC, result, items, registries.lookupOrThrow(IAspect.REGISTRY_KEY), vis);
    }
}
