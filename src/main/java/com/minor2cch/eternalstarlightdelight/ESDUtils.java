package com.minor2cch.eternalstarlightdelight;

import cn.leolezury.eternalstarlight.common.EternalStarlight;
import cn.leolezury.eternalstarlight.common.registry.ESMobEffects;
import cn.leolezury.eternalstarlight.common.util.ESAccessoryUtil;
import com.minor2cch.eternalstarlightdelight.platform.ESDPlatform;
import com.minor2cch.eternalstarlightdelight.registry.ESDItems;
import com.mojang.datafixers.util.Pair;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraftforge.registries.ForgeRegistries;
import vectorwing.farmersdelight.common.registry.ModEffects;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

public final class ESDUtils {
    private ESDUtils() {}
    private static final Pair<MobEffectInstance, Float> NOURISHMENT_FRESH_LOW = ESDPlatform.INSTANCE.createPossibleEffect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 600, 0, false, false, false), 1.0F);
    private static final Pair<MobEffectInstance, Float> NOURISHMENT_FRESH_MIDDLE = ESDPlatform.INSTANCE.createPossibleEffect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 1200, 0, false, false, false), 1.0F);
    private static final Pair<MobEffectInstance, Float> NOURISHMENT_FRESH_HIGH = ESDPlatform.INSTANCE.createPossibleEffect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 3600, 0, false, false, false), 1.0F);
    private static final Pair<MobEffectInstance, Float> BOULDERSHROOM_COLONY_EFFECT = ESDPlatform.INSTANCE.createPossibleEffect(new MobEffectInstance(ESMobEffects.STICKY.get(), 3600, 0, false, true, true), 1.0F);
    private static final Pair<MobEffectInstance, Float> MARIMOLD_COLONY_EFFECT = ESDPlatform.INSTANCE.createPossibleEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 3600, 0, false, true, true), 1.0F);
    private static final Pair<MobEffectInstance, Float> GLOWING_MUSHROOM_EFFECT = ESDPlatform.INSTANCE.createPossibleEffect(new MobEffectInstance(MobEffects.GLOWING, 3600, 0, false, true, true), 1.0F);
    private static final Pair<MobEffectInstance, Float> SHINING_MUSHROOM_EFFECT = ESDPlatform.INSTANCE.createPossibleEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 3600, 0, false, true, true), 1.0F);
    private static final Pair<MobEffectInstance, Float> CLOUDSHROOM_MUSHROOM_EFFECT = ESDPlatform.INSTANCE.createPossibleEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 3600, 0, false, true, true), 1.0F);
    public static final String FRESH_FOOD_TAG = "esd_fresh_food";


    public static boolean isESItem(Item item){
        ResourceLocation rl = ForgeRegistries.ITEMS.getKey(item);

        if(rl == null) {
            return false;
        }

        String name = rl.getNamespace();
        return Objects.equals(name, EternalStarlight.ID) || Objects.equals(name, EternalStarlightDelight.MOD_ID);
    }

    public static boolean isESItem(ItemStack stack) {
        return isESItem(stack.getItem());
    }

    @SuppressWarnings("UnusedReturnValue")
    public static boolean completeAdvancement(ServerPlayer player, ResourceLocation advancementId){
        if(player.getServer() != null){
            Advancement advancement = player.getServer().getAdvancements().getAdvancement(advancementId);
            if (advancement != null) {
                AdvancementProgress progress = player.getAdvancements().getOrStartProgress(advancement);
                if (!progress.isDone()) {
                    for (String criterion : progress.getRemainingCriteria()) {
                        player.getAdvancements().award(advancement, criterion);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean canSmeltTool(ItemStack stack){
        if(stack == null || stack.isEmpty()){
            return false;
        }
        return ESAccessoryUtil.getAccessories(stack).contains(ESDItems.THERMAL_SPRINGBLADE_STRAP.get());
    }

    public static boolean canSmeltStack(ServerLevel level, ItemStack stack){
        if(stack.isEmpty()) return false;

        Recipe<?> recipeEntry;
        final RecipeManager.CachedCheck<Container, ? extends AbstractCookingRecipe> matchGetter = RecipeManager.createCheck(RecipeType.SMELTING);
        recipeEntry = matchGetter.getRecipeFor(new SimpleContainer(stack), level).orElse(null);
        return recipeEntry != null;
    }


    public static ItemStack smeltStack(ServerLevel level, ItemStack stack){
        Recipe<?> recipe;
        final RecipeManager.CachedCheck<Container, ? extends AbstractCookingRecipe> matchGetter = RecipeManager.createCheck(RecipeType.SMELTING);
        recipe = matchGetter.getRecipeFor(new SimpleContainer(stack), level).orElse(null);

        if(recipe == null){
            return stack;
        }

        ItemStack copyStack = recipe.getResultItem(level.registryAccess()).copy();
        copyStack.setCount(stack.getCount());
        return copyStack;
    }

    public static void setMakeFresh(ItemStack stack){
        FoodProperties properties = stack.getItem().getFoodProperties(stack, null);

        if(properties != null) {
            // TODO:
//            float saturationModifier = properties.getNutrition() <= 0 ? 0 : properties.getSaturationModifier() / properties.getNutrition();
//            int extraNutrition;
//
//
//            if(properties.getNutrition() < 1){
//                extraNutrition = 0;
//            } else if(properties.getNutrition() < 5){
//                extraNutrition = 1;
//            } else if(properties.getNutrition() < 11){
//                extraNutrition = 2;
//            } else if(properties.getNutrition() < 16){
//                extraNutrition = 3;
//            } else{
//                extraNutrition = 4;
//            }
//
//
//            // forge your builder sucks >:(
//            FoodProperties.Builder builder = new FoodProperties.Builder()
//                    .nutrition(properties.getNutrition() + extraNutrition)
//                    .saturationMod(properties.getSaturationModifier() + extraNutrition * saturationModifier);
//
//            if (properties.isMeat()) builder.meat();
//            if (properties.canAlwaysEat()) builder.alwaysEat();
//            if (properties.isFastFood()) builder.fast();
//            for (Pair<MobEffectInstance, Float> effect : properties.getEffects()) {
//                builder.effect(effect::getFirst, effect.getSecond());
//            }
//            FoodProperties foodProperties = builder.build();
//
//
//            Pair<MobEffectInstance, Float> nourishmentEffect = switch (extraNutrition) {
//                case 2 -> NOURISHMENT_FRESH_LOW;
//                case 3 -> NOURISHMENT_FRESH_MIDDLE;
//                case 4 -> NOURISHMENT_FRESH_HIGH;
//                default -> null;
//            };
//
//            if(properties.getNutrition() > 5 && saturationModifier >= 1.0F && nourishmentEffect != null && !hasSameFoodEffect(foodProperties, ModEffects.NOURISHMENT)){
//                // On eat food event. do allat, cant change food values for different itemstacks
//                stack.set(DataComponents.FOOD, extraFoodEffects(foodProperties, List.of(nourishmentEffect)));
//            }

            stack.getOrCreateTag().putBoolean(FRESH_FOOD_TAG, true);
        }
    }

    public static boolean canMakeFreshTool(ItemStack stack){
        if(stack == null || stack.isEmpty()){
            return false;
        }
        return ESAccessoryUtil.getAccessories(stack).contains(ESDItems.STARFIRE_FLOWER_STRAP.get());
    }

    public static boolean isFreshFood(ItemStack stack){
        if(stack == null || stack.isEmpty() || !stack.hasTag()){
            return false;
        }

        return stack.getOrCreateTag().contains(FRESH_FOOD_TAG);
    }

    public static FoodProperties extraFoodEffects(FoodProperties food, List<Pair<MobEffectInstance, Float>> effects){
        List<Pair<MobEffectInstance, Float>> newEffects = new ArrayList<>(food.getEffects());
        newEffects.addAll(effects);

        FoodProperties.Builder builder = new FoodProperties.Builder()
                .nutrition(food.getNutrition())
                .saturationMod(food.getSaturationModifier());

        if (food.canAlwaysEat()) builder.alwaysEat();
        if (food.isFastFood()) builder.fast();
        if (food.isMeat()) builder.meat();

        for (var effect : newEffects) builder.effect(effect::getFirst, effect.getSecond());


        return builder.build();
    }

    public static boolean hasSameFoodEffect(FoodProperties food, Supplier<MobEffect> effect){
        List<Pair<MobEffectInstance, Float>> newEffects = new ArrayList<>(food.getEffects());

        if(newEffects.isEmpty()){
            return false;
        }
        for(Pair<MobEffectInstance, Float> properties : newEffects){
            if(Objects.equals(properties.getFirst().getEffect(), effect.get())){
                return true;
            }
        }
        return false;
    }


    public static Optional<Pair<MobEffectInstance, Float>> getExtraColonyEffect(ItemStack stack){
        // map maybe? idrc tho
        if(stack.is(ESDItems.BOULDERSHROOM_COLONY.get())){
            return Optional.of(BOULDERSHROOM_COLONY_EFFECT);
        } else if(stack.is(ESDItems.GLOWING_MUSHROOM_COLONY.get())){
            return Optional.of(GLOWING_MUSHROOM_EFFECT);
        } else if(stack.is(ESDItems.SHINING_MUSHROOM_COLONY.get())){
            return Optional.of(SHINING_MUSHROOM_EFFECT);
        } else if(stack.is(ESDItems.MARIMOLD_COLONY.get())){
            return Optional.of(MARIMOLD_COLONY_EFFECT);
        } else if(ForgeRegistries.ITEMS.getKey(stack.getItem()).equals(ResourceLocation.fromNamespaceAndPath("twilightdelight","mushgloom_colony"))){
            return Optional.of(SHINING_MUSHROOM_EFFECT);
        } else if(ForgeRegistries.ITEMS.getKey(stack.getItem()).equals(ResourceLocation.fromNamespaceAndPath("delighto_flight","cloudshroom_colony"))){
            return Optional.of(CLOUDSHROOM_MUSHROOM_EFFECT);
        }
        return Optional.empty();
    }
}
