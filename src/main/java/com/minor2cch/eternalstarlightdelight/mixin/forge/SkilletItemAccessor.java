package com.minor2cch.eternalstarlightdelight.mixin.forge;

import com.google.common.collect.Multimap;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import vectorwing.farmersdelight.common.item.SkilletItem;

@Mixin(value = SkilletItem.class, remap = false)
public interface SkilletItemAccessor {

    @Accessor("toolAttributes")
    @Mutable
    void setToolAttributes(Multimap<Attribute, AttributeModifier> toolAttributes);
}
