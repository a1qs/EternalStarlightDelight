package com.minor2cch.eternalstarlightdelight.mixin;

import com.minor2cch.eternalstarlightdelight.registry.ESDItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import vectorwing.farmersdelight.common.item.SkilletItem;

@Mixin(SkilletItem.SkilletEvents.class)
public class SkilletEventsMixin {
    @Redirect(method = "playSkilletAttackSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/world/item/Item;)Z"))
    private static boolean appendESSkillet(ItemStack instance, Item pItem) {
        return instance.is(pItem) || instance.is(ESDItems.DEEPSILVER_SKILLET.get());
    }
}
