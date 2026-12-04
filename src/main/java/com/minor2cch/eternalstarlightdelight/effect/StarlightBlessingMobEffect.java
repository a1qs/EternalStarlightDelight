package com.minor2cch.eternalstarlightdelight.effect;

import cn.leolezury.eternalstarlight.common.registry.ESDataAttachments;
import cn.leolezury.eternalstarlight.common.registry.ESMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class StarlightBlessingMobEffect extends MobEffect {
    public StarlightBlessingMobEffect(MobEffectCategory mobEffectCategory, int i) {
        super(mobEffectCategory, i);
    }
    @Override
    public void applyEffectTick(@NotNull LivingEntity livingEntity, int i) {
        if(livingEntity.hasEffect(ESMobEffects.NUMBNESS.get())){
            float damage = ESDataAttachments.NUMBNESS_DAMAGE.getData(livingEntity);
            if (damage > 0.0F) {
                ESDataAttachments.NUMBNESS_DAMAGE.setData(livingEntity, Math.max(damage - 1, 0.0F));
            }
        }
    }


    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        int k = 100 >> amplifier;
        return k == 0 || duration % k == 0;
    }
}
