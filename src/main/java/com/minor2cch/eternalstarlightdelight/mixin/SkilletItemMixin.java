package com.minor2cch.eternalstarlightdelight.mixin;

import com.minor2cch.eternalstarlightdelight.ESDUtils;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.item.SkilletItem;

import java.util.Optional;
import java.util.function.Consumer;

@Mixin(SkilletItem.class)
public class SkilletItemMixin {
    @Unique
    private ItemStack skilletItem$Mixin;
    @Unique
    private Level level$Mixin;
    @Unique
    private LivingEntity entity$Mixin;

    @Inject(at = @At("HEAD"), method = "finishUsingItem")
    public void setVariables(ItemStack stack, Level level, LivingEntity entity, CallbackInfoReturnable<ItemStack> cir){
        skilletItem$Mixin = stack;
        level$Mixin = level;
        entity$Mixin = entity;
    }

    // Im sure this works
    @Redirect(
            method = "finishUsingItem(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/Optional;ifPresent(Ljava/util/function/Consumer;)V"
            )
    )
    private void extraCookingForSkillet(Optional<CampfireCookingRecipe> instance, Consumer<CampfireCookingRecipe> action) {
        if(ESDUtils.canMakeFreshTool(skilletItem$Mixin)){
            Player player = (Player) entity$Mixin;

            CompoundTag tag = skilletItem$Mixin.getTagElement("Cooking");
            ItemStack ingredientStack = ItemStack.of(tag);

            if (!ingredientStack.isEmpty()) {
                instance.ifPresent((recipe) -> {
                    ItemStack resultStack = recipe.assemble(new SimpleContainer(ingredientStack), level$Mixin.registryAccess()).copy();
                    ESDUtils.setMakeFresh(resultStack);
                    if (!player.getInventory().add(resultStack)) {
                        player.drop(resultStack, false);
                    }
                    if (player instanceof ServerPlayer) {
                        CriteriaTriggers.CONSUME_ITEM.trigger((ServerPlayer) player, skilletItem$Mixin);
                    }
                });
            }
        } else {
            instance.ifPresent(action);
        }
    }
}
