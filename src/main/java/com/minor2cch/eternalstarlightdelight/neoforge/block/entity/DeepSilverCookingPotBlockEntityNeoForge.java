package com.minor2cch.eternalstarlightdelight.neoforge.block.entity;

import com.minor2cch.eternalstarlightdelight.block.entity.DeepSilverCookingPotInterface;
import com.minor2cch.eternalstarlightdelight.mixin.forge.CookingPotBlockEntityAccessor;
import com.minor2cch.eternalstarlightdelight.neoforge.registry.ESDBlockEntityTypesNeoForge;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.block.entity.CookingPotBlockEntity;

import javax.annotation.Nonnull;

public class DeepSilverCookingPotBlockEntityNeoForge extends CookingPotBlockEntity implements DeepSilverCookingPotInterface {
    public DeepSilverCookingPotBlockEntityNeoForge(BlockPos pos, BlockState state) {
        super(pos, state);
    }
    @Override
    public @NotNull BlockEntityType<?> getType() {
        return ESDBlockEntityTypesNeoForge.DEEPSILVER_COOKING_POT.get();
    }

    @Override
    public void animationTick(Level level, BlockPos pos, BlockState state) {
        CookingPotBlockEntity.animationTick(level, pos, state, this);
    }
    @Override
    public void cookingTick(Level level, BlockPos pos, BlockState state) {
        CookingPotBlockEntity.cookingTick(level, pos, state, this);
    }
    @Override
    public Level getLevel(){
        return super.getLevel();
    }


    @Override
    @Nonnull
    public <T> LazyOptional<T> getCapability(Capability<T> cap, @Nullable Direction side) {
        if (cap.equals(ForgeCapabilities.ITEM_HANDLER)) {
            if (side == null || side.equals(Direction.UP)) {
                return ((CookingPotBlockEntityAccessor)this).getInputHandler().cast();
            } else {
                return ((CookingPotBlockEntityAccessor)this).getOutputHandler().cast();
            }
        }
        return super.getCapability(cap, side);
    }
}
