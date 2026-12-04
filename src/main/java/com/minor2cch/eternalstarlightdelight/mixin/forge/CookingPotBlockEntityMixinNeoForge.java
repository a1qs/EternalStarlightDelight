package com.minor2cch.eternalstarlightdelight.mixin.forge;

import com.minor2cch.eternalstarlightdelight.ESDUtils;
import com.minor2cch.eternalstarlightdelight.block.entity.DeepSilverCookingPotInterface;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.RecipeWrapper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.block.entity.CookingPotBlockEntity;
import vectorwing.farmersdelight.common.crafting.CookingPotRecipe;

@Mixin(CookingPotBlockEntity.class)
public class CookingPotBlockEntityMixinNeoForge {
    @Shadow(remap = false)
    private int cookTime;
    @Final
    @Shadow(remap = false)
    private ItemStackHandler inventory;

    @Inject(at = @At("HEAD"), method = "processCooking", remap = false)
    private void injectSkilletBlockEntityCooking(CookingPotRecipe recipe, CookingPotBlockEntity cookingPot, CallbackInfoReturnable<Boolean> cir){
        if(this instanceof DeepSilverCookingPotInterface potInterface){
            Level level = potInterface.getLevel();
            ItemStack resultStack = recipe.assemble(new RecipeWrapper(this.inventory), level.registryAccess());
            if(ESDUtils.isESItem(resultStack)){
                cookTime++;
            }
        }


    }
}
