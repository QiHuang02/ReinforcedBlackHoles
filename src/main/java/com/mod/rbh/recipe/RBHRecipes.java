package com.mod.rbh.recipe;

import com.mod.rbh.ReinforcedBlackHoles;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.ForgeRegistries;
import net.neoforged.neoforge.registries.RegistryObject;

public class RBHRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, ReinforcedBlackHoles.MODID);

    public static final RegistryObject<SimpleCraftingRecipeSerializer<DyeRifleRecipe>> DYE_RIFLE =
            RECIPE_SERIALIZERS.register("dye_rifle",
                    () -> new SimpleCraftingRecipeSerializer<>(DyeRifleRecipe::new));

    public static void register(IEventBus eventBus) {
        RECIPE_SERIALIZERS.register(eventBus);
    }
}
