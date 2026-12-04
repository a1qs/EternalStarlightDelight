package com.minor2cch.eternalstarlightdelight.mixin;

import cn.leolezury.eternalstarlight.common.registry.ESFoods;
import cn.leolezury.eternalstarlight.common.registry.ESItems;
import cn.leolezury.eternalstarlight.common.util.ESAccessoryUtil;
import cn.leolezury.eternalstarlight.common.util.ESTags;
import com.minor2cch.eternalstarlightdelight.ESDUtils;
import com.minor2cch.eternalstarlightdelight.config.ESDConfigLoader;
import com.minor2cch.eternalstarlightdelight.item.ESDDrinkableItem;
import com.minor2cch.eternalstarlightdelight.item.KnifeOfHungerItem;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.Objects;

@Mixin(Player.class)
public class PlayerMixin {
    @Inject(method = "attack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;getAttributeValue(Lnet/minecraft/world/entity/ai/attributes/Attribute;)D", ordinal = 0))
    private void beforeAttack(Entity entity, CallbackInfo ci) {
        Player player = (Player) (Object) this;
        ItemStack mainHand = player.getMainHandItem();
        ItemStack offhand = player.getOffhandItem();
        if (ItemStack.isSameItem(mainHand, offhand) && mainHand.getItem() instanceof KnifeOfHungerItem) {
            entity.invulnerableTime = 0;
        }
    }
    @Inject(method = "eat", at = @At("HEAD"), cancellable = true)
    private void extraEatFungus(Level level, ItemStack food, CallbackInfoReturnable<ItemStack> cir) {
        Player player = (Player) (Object) this;
        if(ESDConfigLoader.getConfig().getEatableMushroomColonies()
                && ESAccessoryUtil.getActiveAccessoriesOnArmors(player).contains(ESItems.FUNGUS_AMULET.get())
                && food.is(ESTags.Items.CONSUMABLE_WHEN_WEARING_FUNGUS_AMULET)
                && food.is(ModTags.Items.MUSHROOM_COLONIES)
                && Objects.equals(food.getFoodProperties(player), ESFoods.FUNGUS.get())){
            ESDUtils.getExtraColonyEffect(food).ifPresent((effect) -> player.addEffect(effect.getFirst()));
            cir.setReturnValue(player.eat(level, food));
            cir.cancel();
        }

    }
    @Redirect(
            method = "eat(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/item/ItemStack;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/Level;playSound(Lnet/minecraft/world/entity/player/Player;DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"
            )
    )
    private void redirectBurpSound(
            Level instance, Player pPlayer, double pX, double pY, double pZ, SoundEvent pSound, SoundSource pCategory, float pVolume, float pPitch, Level ignored, ItemStack pFood
    ) {
        if (pSound == SoundEvents.PLAYER_BURP) {
            if(pFood.getItem() instanceof ESDDrinkableItem){
                return;
            }
        }

        instance.playSound(pPlayer, pX, pY, pZ, pSound, pCategory, pVolume, pPitch);
    }
}
