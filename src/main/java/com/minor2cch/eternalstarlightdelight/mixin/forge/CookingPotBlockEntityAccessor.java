package com.minor2cch.eternalstarlightdelight.mixin.forge;

import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import vectorwing.farmersdelight.common.block.entity.CookingPotBlockEntity;

@Mixin(CookingPotBlockEntity.class)
public interface CookingPotBlockEntityAccessor {
    @Accessor(value = "inputHandler", remap = false)
    LazyOptional<IItemHandler> getInputHandler();
    @Accessor(value = "outputHandler", remap = false)
    LazyOptional<IItemHandler> getOutputHandler();
}
