package com.minor2cch.eternalstarlightdelight;

import cn.leolezury.eternalstarlight.common.item.combat.ESItemTiers;
import cn.leolezury.eternalstarlight.common.registry.ESFoods;
import cn.leolezury.eternalstarlight.common.registry.ESItems;
import cn.leolezury.eternalstarlight.common.util.ESTags;
import com.minor2cch.eternalstarlightdelight.config.ESDConfigLoader;
import com.minor2cch.eternalstarlightdelight.platform.ESDPlatform;
import com.minor2cch.eternalstarlightdelight.registry.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import vectorwing.farmersdelight.common.registry.ModEffects;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.List;


public final class EternalStarlightDelight {
    public static final String MOD_ID = "eternal_starlight_delight";
    public static final String MOD_NAME = "Eternal Starlight's Delight";
    public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);
    private EternalStarlightDelight() {}
    public static void init() {
        ESDConfigLoader.load();
        ESDBlocks.init();
        ESDItems.init();
        ESDCreativeTabs.init();
        ESDBlockEntityTypes.init();
        ESDMobEffects.init();
        ESDSoundEvents.init();
        ESDRecipeSerializers.init();
        ESDAllowDamageEvents.init();
        ESDPlatform.INSTANCE.delayedInit(ESDCompostablePuts::init);
        ESDPlatform.INSTANCE.delayedInit(EternalStarlightDelight::modifyItemComponent);
        ESDPlatform.INSTANCE.removeRecipe(ResourceLocation.fromNamespaceAndPath("fces","torreya_log"));//Farmer's Cutting: Eternal Starlightがある場合は上書き
        ESDPlatform.INSTANCE.delayedInit(EternalStarlightDelight::extraTag);
        ESDItemUseEvents.init();
    }
    public static ResourceLocation of(String id){
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, id);
    }
    private static void modifyItemComponent(){

        if(ESDConfigLoader.getConfig().getOverrideList().getESDSoupStackOverride()){
            ESItems.BOULDERSHROOM_STEM.get().maxStackSize = 16;
            ESItems.PUNGENCY_STEW.get().maxStackSize = 16;
            ESItems.CRINOA_PORRIDGE.get().maxStackSize = 16;
        }

        if(ESDConfigLoader.getConfig().getOverrideList().getExtraESDSoupEffect()){
            // When eat item -> apply effect
            ESDPlatform.INSTANCE.modifyFoodProperties(ESItems.CRINOA_PORRIDGE, ESDUtils.extraFoodEffects(ESFoods.CRINOA_PORRIDGE.get(),
                    List.of(ESDPlatform.INSTANCE.createPossibleEffect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 3600, 0, false, false, false), 1.0F))
            ));

            ESDPlatform.INSTANCE.modifyFoodProperties(ESItems.BOULDERSHROOM_STEW, ESDUtils.extraFoodEffects(ESFoods.BOULDERSHROOM_STEW.get(),
                    List.of(ESDPlatform.INSTANCE.createPossibleEffect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 2400, 0, false, false, false), 1.0F))
            ));
        }

        ESDPlatform.INSTANCE.modifyMaxDamage(ESDItems.DEEPSILVER_SKILLET, ESItemTiers.DEEPSILVER.getUses());
        ESDPlatform.INSTANCE.modifyMaxDamage(ESDItems.KNIFE_OF_HUNGER, -1);
    }

    private static void extraTag(){
        if(ESDConfigLoader.getConfig().getBoomerangUsableKnife()){
            ESDPlatform.INSTANCE.injectItemTag(CommonTags.Items.TOOLS_KNIVES, ESItems.ENERGY_BOOMERANG.get());
            ESDPlatform.INSTANCE.injectItemTag(ModTags.Items.KNIVES, ESItems.ENERGY_BOOMERANG.get());
        }
        if(ESDConfigLoader.getConfig().getEatableMushroomColonies()){
            ESDPlatform.INSTANCE.injectItemTag(ESTags.Items.CONSUMABLE_WHEN_WEARING_FUNGUS_AMULET, ModTags.Items.MUSHROOM_COLONIES);
            if(ESDPlatform.INSTANCE.isModLoaded("delighto_flight")){
                ESDPlatform.INSTANCE.injectItemTag(ESTags.Items.CONSUMABLE_WHEN_WEARING_FUNGUS_AMULET, ResourceLocation.fromNamespaceAndPath("delighto_flight", "cloudshroom_colony"));
                ESDPlatform.INSTANCE.injectItemTag(ModTags.Items.MUSHROOM_COLONIES, ResourceLocation.fromNamespaceAndPath("delighto_flight", "cloudshroom_colony"));
            }
            ESDPlatform.INSTANCE.injectItemTag(ESTags.Items.CONSUMABLE_WHEN_WEARING_FUNGUS_AMULET, ResourceLocation.fromNamespaceAndPath("minecraft", "dirt"));
        }
    }
}
