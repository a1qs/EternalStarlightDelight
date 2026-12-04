package com.minor2cch.eternalstarlightdelight.mixin.forge;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.minor2cch.eternalstarlightdelight.item.KnifeOfHungerItem;
import com.mojang.datafixers.util.Pair;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackMixin {
    @Inject(
            method = "getAttributeModifiers(Lnet/minecraft/world/entity/EquipmentSlot;)Lcom/google/common/collect/Multimap;",
            at = @At("RETURN"),
            cancellable = true
    )
    private void modifyKnifeOfHungerAttributes(EquipmentSlot slot, CallbackInfoReturnable<Multimap<Attribute, AttributeModifier>> cir) {
        ItemStack stack = (ItemStack) (Object) this;

        if (!(stack.getItem() instanceof KnifeOfHungerItem)) return;


        Multimap<Attribute, AttributeModifier> modifiers = cir.getReturnValue();
        if (modifiers == null) return;

        Multimap<Attribute, AttributeModifier> newMap = HashMultimap.create(modifiers);

        Pair<Float, Float> attributeModifiers = KnifeOfHungerItem.getHungerAttributeModifiers(stack);

        newMap.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(KnifeOfHungerItem.HUNGER_DAMAGE_ID, "hunger_damage", attributeModifiers.getFirst(), AttributeModifier.Operation.ADDITION));
        newMap.put(Attributes.ATTACK_SPEED, new AttributeModifier(KnifeOfHungerItem.HUNGER_ATTACK_SPEED_ID, "hunger_attack_speed", attributeModifiers.getSecond(), AttributeModifier.Operation.ADDITION));
        // i guess thats right idk

        cir.setReturnValue(newMap);
    }
}
