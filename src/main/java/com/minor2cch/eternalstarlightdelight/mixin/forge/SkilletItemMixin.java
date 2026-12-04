package com.minor2cch.eternalstarlightdelight.mixin.forge;

import com.minor2cch.eternalstarlightdelight.ESDUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import vectorwing.farmersdelight.common.item.SkilletItem;

@Mixin(SkilletItem.class)
public class SkilletItemMixin {
    @Redirect(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/nbt/CompoundTag;putInt(Ljava/lang/String;I)V"))
    private void esItemFastCooking(CompoundTag instance, String pKey, int pValue) {
        Item item = (Item) (Object) this;
        if (ESDUtils.isESItem(item)) {
            instance.putInt(pKey, pValue / 2);
        }
    }
}
