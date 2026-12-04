package com.minor2cch.eternalstarlightdelight.item;

import cn.leolezury.eternalstarlight.common.data.ESDamageTypes;
import cn.leolezury.eternalstarlight.common.item.combat.ESItemTiers;
import cn.leolezury.eternalstarlight.common.registry.ESItems;
import com.mojang.datafixers.util.Pair;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.List;
import java.util.UUID;

public class KnifeOfHungerItem extends KnifeItem {
    public static final UUID HUNGER_DAMAGE_ID = UUID.fromString("d123809f-0028-440d-8128-44469957769d");
    public static final UUID HUNGER_ATTACK_SPEED_ID = UUID.fromString("fdb4c906-47b4-48b0-802f-2f859b954cbc");

    public KnifeOfHungerItem(Tier tier, float attackDamage, float attackSpeed, Item.Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }
    @Override
    public boolean hurtEnemy(@NotNull ItemStack stack, @NotNull LivingEntity entity, @NotNull LivingEntity attacker) {
        return ESItems.DAGGER_OF_HUNGER.get().hurtEnemy(stack, entity, attacker);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        return ESItems.DAGGER_OF_HUNGER.get().use(level, player, hand);
    }

    @Override
    public void inventoryTick(@NotNull ItemStack stack, @NotNull Level level, Entity entity, int slot, boolean bl) {
        if (entity.tickCount % 1200 == 0) {
            CompoundTag tag = stack.getTag();


            float hungerLevel = Mth.clamp(tag != null ? tag.getFloat("HungerLevel") : 0.0F, -1.0F, 1.0F);
            float newHungerLevel = Math.max(-1, hungerLevel - 0.00005f * 1200);
            tag.putFloat("HungerLevel", newHungerLevel);

            if (hungerLevel == -1) {
                entity.hurt(ESDamageTypes.getDamageSource(level, ESDamageTypes.DAGGER_OF_HUNGER), 3);
                newHungerLevel = Math.min(1, newHungerLevel + 0.05f);
                tag.putFloat("HungerLevel", newHungerLevel);
            }
        }

        super.inventoryTick(stack, level, entity, slot, bl);
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        ESItems.DAGGER_OF_HUNGER.get().appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }

    @Override
    public boolean isBarVisible(@NotNull ItemStack stack) {
        return ESItems.DAGGER_OF_HUNGER.get().isBarVisible(stack);
    }

    @Override
    public int getBarWidth(@NotNull ItemStack stack) {
        return ESItems.DAGGER_OF_HUNGER.get().getBarWidth(stack);
    }

    @Override
    public int getBarColor(@NotNull ItemStack stack) {
        return ESItems.DAGGER_OF_HUNGER.get().getBarColor(stack);
    }

    public static Pair<Float, Float> getHungerAttributeModifiers(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        float hungerLevel = Mth.clamp(tag != null ? tag.getFloat("HungerLevel") : 0.0F, -1.0F, 1.0F);
        int state = Math.min(2, (int) ((hungerLevel + 1f) * 1.5f));

        return switch (state) {
            case 0 -> Pair.of(-1F, -2.5F);
            case 2 -> Pair.of(1F, -1.5F);
            default -> Pair.of(0F, -2.0F);
        };
    }
}
