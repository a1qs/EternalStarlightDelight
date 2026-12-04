package com.minor2cch.eternalstarlightdelight.registry;

import cn.leolezury.eternalstarlight.common.registry.ESAttributes;
import com.minor2cch.eternalstarlightdelight.EternalStarlightDelight;
import com.minor2cch.eternalstarlightdelight.effect.EmptyMobEffect;
import com.minor2cch.eternalstarlightdelight.effect.StarfireWarmthMobEffect;
import com.minor2cch.eternalstarlightdelight.effect.StarlightBlessingMobEffect;
import com.minor2cch.eternalstarlightdelight.platform.ESDPlatform;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.function.Supplier;

public final class ESDMobEffects {
    private ESDMobEffects() {}
    public static final Supplier<MobEffect> ETHER_INFESTED = registerMobEffect("ether_infested", () -> new EmptyMobEffect(MobEffectCategory.HARMFUL, 0xD1FFE1)
            .addAttributeModifier(Attributes.ARMOR, EternalStarlightDelight.of("ether_infested_armor").toString(), -0.25, AttributeModifier.Operation.MULTIPLY_TOTAL)
            .addAttributeModifier(Attributes.ARMOR_TOUGHNESS, EternalStarlightDelight.of("ether_infested_armor_toughness").toString(), -0.25, AttributeModifier.Operation.MULTIPLY_TOTAL));
    public static final Supplier<MobEffect> METEOR_OMEN = registerMobEffect("meteor_omen", () -> new EmptyMobEffect(MobEffectCategory.BENEFICIAL, 0xE9ADED)
            .addAttributeModifier(ESAttributes.METEOR_COUNTERATTACK_CHANCE.get(), EternalStarlightDelight.of("meteor_extra_chance").toString(), 0.25, AttributeModifier.Operation.ADDITION));
    public static final Supplier<MobEffect> STARLIGHT_BLESSING = registerMobEffect("starlight_blessing", () -> new StarlightBlessingMobEffect(MobEffectCategory.BENEFICIAL, 0x7597EB)
            .addAttributeModifier(ESAttributes.HEAL_MULTIPLIER.get(), EternalStarlightDelight.of("extra_heal_multiplier").toString(), 0.25, AttributeModifier.Operation.ADDITION));

    public static final Supplier<MobEffect> STARFIRE_WARMTH = registerMobEffect("starfire_warmth", () -> new StarfireWarmthMobEffect(MobEffectCategory.BENEFICIAL, 0xFF7D3D));

    private static Supplier<MobEffect> registerMobEffect(String id, Supplier<MobEffect> effect){
        return ESDPlatform.INSTANCE.mobEffectRegister(id, effect);
    }

    public static void init(){
    }
}
