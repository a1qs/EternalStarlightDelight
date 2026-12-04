package com.minor2cch.eternalstarlightdelight.mixin;

import com.minor2cch.eternalstarlightdelight.ESDUtils;
import com.minor2cch.eternalstarlightdelight.block.entity.StarlightStoveBlockEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import vectorwing.farmersdelight.common.block.entity.AbstractStoveBlockEntity;

import java.util.Optional;

@Mixin(AbstractStoveBlockEntity.class)
public abstract class AbstractStoveBlockEntityMixin {

    @Shadow(remap = false)
    public abstract Optional<? extends AbstractCookingRecipe> getCookingRecipe(ItemStack itemStack);


    @ModifyVariable(method = "placeFood", at = @At(value = "HEAD"), ordinal = 0, argsOnly = true, remap = false)
    private int modifyCookTime(int arg2, Entity entity, ItemStack foodStackToPlace) {
        if(((AbstractStoveBlockEntity)(Object)this) instanceof StarlightStoveBlockEntity be){
            Level level = be.getLevel();
            if(level != null && getCookingRecipe(foodStackToPlace).isPresent()){
                AbstractCookingRecipe recipe = getCookingRecipe(foodStackToPlace).get();
                ItemStack resultStack = recipe.getResultItem(level.registryAccess());
                if(ESDUtils.isESItem(resultStack)){
                    return Math.max(arg2 / 2, 1);
                }
            }
        }
        return arg2;
    }

}
