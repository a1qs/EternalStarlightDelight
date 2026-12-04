package com.minor2cch.eternalstarlightdelight.mixin.forge;

import cn.leolezury.eternalstarlight.common.item.combat.BoomerangItem;
import cn.leolezury.eternalstarlight.common.item.combat.EnergyBoomerangItem;
import com.minor2cch.eternalstarlightdelight.config.ESDConfigLoader;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraftforge.common.ToolAction;
import org.spongepowered.asm.mixin.Mixin;
import vectorwing.farmersdelight.common.item.KnifeItem;

@Mixin(EnergyBoomerangItem.class)
public abstract class EnergyBoomerangItemMixin extends BoomerangItem {
    public EnergyBoomerangItemMixin(Tier tier, int damage, float speed, Properties props) {
        super(tier, damage, speed, props);
    }

    @Override
    public boolean canPerformAction(ItemStack stack, ToolAction toolAction) {
        return ESDConfigLoader.getConfig().getBoomerangUsableKnife()
                ? KnifeItem.KNIFE_ACTIONS.contains(toolAction)
                : super.canPerformAction(stack, toolAction);
    }
}
