package com.minor2cch.eternalstarlightdelight.mixin;

import com.minor2cch.eternalstarlightdelight.platform.ESDPlatform;
import com.google.common.collect.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.*;

@Mixin(RecipeManager.class)
public class RecipeManagerMixin {
    @Shadow
    private Map<ResourceLocation, Recipe<?>> byName;
    @Shadow
    private Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> recipes;
    /**
     * apply() は全てのレシピをロードして internalMap に詰める処理。
     * ここでRETURN時にフックを入れることで、ロード後に削除が可能。
     */
    @Inject(method = "apply*", at = @At("RETURN"))
    private void onApply(@Coerce Object o, ResourceManager resourceManager, ProfilerFiller profilerFiller, CallbackInfo ci) {
        if(ESDPlatform.REMOVE_RECIPE_LIST.isEmpty()){
            return;
        }

        Map<ResourceLocation, Recipe<?>> newByName = new HashMap<>();
        Multimap<RecipeType<?>, Recipe<?>> newByType = ArrayListMultimap.create();
        byName.forEach((ResourceLocation resourceLocation, Recipe<?> recipe) -> {
            if(!ESDPlatform.REMOVE_RECIPE_LIST.contains(resourceLocation)){
                newByName.put(resourceLocation, recipe);
            }
        });
        byName = newByName;
    }
}
