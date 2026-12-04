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

import java.util.UUID;
import java.util.function.Supplier;

public final class ESDMobEffects {
    private static final UUID ESD_ARMOR_ID = UUID.fromString("801df843-29e2-453e-b38d-717701f35bf6");
    private static final UUID ESD_ARMOR_TOUGHNESS_ID = UUID.fromString("7e1b840e-d9ac-40a2-acec-cb5203eca056");
    private static final UUID ESD_METEOR_COUNTER_CHANCE_ID = UUID.fromString("8ce7c422-c00e-4a4d-94dc-a3e2a594729c");
    private static final UUID ESD_HEAL_MULTIPLIER_ID = UUID.fromString("1b652dc1-2afe-466f-aba3-56827bb1ddea");


    private ESDMobEffects() {}
    public static final Supplier<MobEffect> ETHER_INFESTED = registerMobEffect("ether_infested", () -> new EmptyMobEffect(MobEffectCategory.HARMFUL, 0xD1FFE1)
            .addAttributeModifier(Attributes.ARMOR, ESD_ARMOR_ID.toString(), -0.25, AttributeModifier.Operation.MULTIPLY_TOTAL)
            .addAttributeModifier(Attributes.ARMOR_TOUGHNESS, ESD_ARMOR_TOUGHNESS_ID.toString(), -0.25, AttributeModifier.Operation.MULTIPLY_TOTAL));
    public static final Supplier<MobEffect> METEOR_OMEN = registerMobEffect("meteor_omen", () -> new EmptyMobEffect(MobEffectCategory.BENEFICIAL, 0xE9ADED)
            .addAttributeModifier(ESAttributes.METEOR_COUNTERATTACK_CHANCE.get(), ESD_METEOR_COUNTER_CHANCE_ID.toString(), 0.25, AttributeModifier.Operation.ADDITION));
    public static final Supplier<MobEffect> STARLIGHT_BLESSING = registerMobEffect("starlight_blessing", () -> new StarlightBlessingMobEffect(MobEffectCategory.BENEFICIAL, 0x7597EB)
            .addAttributeModifier(ESAttributes.HEAL_MULTIPLIER.get(), ESD_HEAL_MULTIPLIER_ID.toString(), 0.25, AttributeModifier.Operation.ADDITION));

    public static final Supplier<MobEffect> STARFIRE_WARMTH = registerMobEffect("starfire_warmth", () -> new StarfireWarmthMobEffect(MobEffectCategory.BENEFICIAL, 0xFF7D3D));

    private static Supplier<MobEffect> registerMobEffect(String id, Supplier<MobEffect> effect){
        return ESDPlatform.INSTANCE.mobEffectRegister(id, effect);
    }

    public static void init(){
    }
}
