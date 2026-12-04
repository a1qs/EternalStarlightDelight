package com.minor2cch.eternalstarlightdelight.mixin.forge;

import com.minor2cch.eternalstarlightdelight.neoforge.platform.ForgePlatform;
import net.minecraft.world.level.block.ComposterBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ComposterBlock.class)
public class CompostBlockMixin {


    @Inject(method = "bootStrap", at = @At("TAIL"))
    private static void addCompostables(CallbackInfo ci) {
        ComposterBlock.COMPOSTABLES.putAll(ForgePlatform.COMPOST_TRUE_MAP);
    }
}
