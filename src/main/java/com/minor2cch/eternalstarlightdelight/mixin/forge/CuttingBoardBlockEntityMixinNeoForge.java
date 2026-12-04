package com.minor2cch.eternalstarlightdelight.mixin.forge;

import com.minor2cch.eternalstarlightdelight.ESDUtils;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.RecipeWrapper;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.block.CuttingBoardBlock;
import vectorwing.farmersdelight.common.block.entity.CuttingBoardBlockEntity;
import vectorwing.farmersdelight.common.crafting.CuttingBoardRecipe;
import vectorwing.farmersdelight.common.registry.ModAdvancements;
import vectorwing.farmersdelight.common.utility.ItemUtils;
import vectorwing.farmersdelight.common.utility.TextUtils;

import java.util.List;
import java.util.Optional;

@Mixin(CuttingBoardBlockEntity.class)
public abstract class CuttingBoardBlockEntityMixinNeoForge {
    @Final
    @Shadow(remap = false)
    private ItemStackHandler inventory;

    @Shadow(remap = false)
    protected abstract Optional<CuttingBoardRecipe> getMatchingRecipe(RecipeWrapper recipeWrapper, ItemStack toolStack, @Nullable Player player);

    @Inject(at = @At("HEAD"), method = "processStoredItemUsingTool", cancellable = true, remap = false)
    private void smeltCutting(ItemStack toolStack, Player player, CallbackInfoReturnable<Boolean> cir){
        CuttingBoardBlockEntity be = (CuttingBoardBlockEntity)(Object)this;
        Level level = be.getLevel();
        if (level == null) return;

        if (be.isItemCarvingBoard()) return;
        if(ESDUtils.canSmeltTool(toolStack)){
            Optional<CuttingBoardRecipe> matchingRecipe = getMatchingRecipe(new RecipeWrapper(this.inventory), toolStack, player);

            matchingRecipe.ifPresent(recipe -> {
                List<ItemStack> results = recipe.rollResults(level.random, EnchantmentHelper.getTagEnchantmentLevel(Enchantments.BLOCK_FORTUNE, toolStack), new RecipeWrapper(inventory));
                for (ItemStack resultStack : results) {
                    Direction direction = be.getBlockState().getValue(CuttingBoardBlock.FACING).getCounterClockWise();
                    ItemStack copyStack = resultStack.copy();
                    if(!level.isClientSide){
                        if(ESDUtils.canSmeltStack((ServerLevel) level, copyStack)){
                            copyStack = ESDUtils.smeltStack((ServerLevel) level, copyStack);
                        }
                    }
                    ItemUtils.spawnItemEntity(level, copyStack,
                            be.getBlockPos().getX() + 0.5 + (direction.getStepX() * 0.2), be.getBlockPos().getY() + 0.2, be.getBlockPos().getZ() + 0.5 + (direction.getStepZ() * 0.2),
                            direction.getStepX() * 0.2F, 0.0F, direction.getStepZ() * 0.2F);
                }
                if (!level.isClientSide) {
                    toolStack.hurtAndBreak(1, (ServerPlayer) player, user -> user.broadcastBreakEvent(EquipmentSlot.MAINHAND));
                    if (player != null) {
                        player.awardStat(Stats.ITEM_USED.get(toolStack.getItem()));
                    }
                }

                be.playProcessingSound(recipe.getSoundEventID(), toolStack, be.getStoredItem());
                inventory.extractItem(0, 1, false);
                if (player instanceof ServerPlayer) {
                    ModAdvancements.CUTTING_BOARD.trigger((ServerPlayer) player);
                    if (!be.getStoredItem().isEmpty()) {
                        player.displayClientMessage(TextUtils.block("cutting_board.remaining_items", be.getStoredItem().getCount()), true);
                    } else {
                        player.displayClientMessage(Component.empty(), true);
                    }
                }
            });
            cir.cancel();
            cir.setReturnValue(matchingRecipe.isPresent());
        }

    }
}
