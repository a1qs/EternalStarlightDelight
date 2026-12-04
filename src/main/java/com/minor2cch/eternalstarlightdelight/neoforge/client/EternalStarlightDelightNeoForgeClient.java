package com.minor2cch.eternalstarlightdelight.neoforge.client;

import cn.leolezury.eternalstarlight.common.EternalStarlight;
import com.minor2cch.eternalstarlightdelight.EternalStarlightDelight;
import com.minor2cch.eternalstarlightdelight.client.EternalStarlightDelightClient;
import com.minor2cch.eternalstarlightdelight.registry.ESDBlockEntityTypes;
import com.minor2cch.eternalstarlightdelight.registry.ESDItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import vectorwing.farmersdelight.client.renderer.*;

@Mod.EventBusSubscriber(modid = EternalStarlightDelight.MOD_ID, value = Dist.CLIENT)
public class EternalStarlightDelightNeoForgeClient {
    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        EternalStarlightDelightClient.init();

        event.enqueueWork(() -> {
//            ItemProperties.register(ESDItems.DEEPSILVER_SKILLET.get(), ResourceLocation.withDefaultNamespace("cooking"),
//                    (stack, world, entity, s) ->
//                            stack.getOrDefault(ModDataComponents.SKILLET_INGREDIENT, ItemStackWrapper.EMPTY).getStack().isEmpty() ? 0 : 1);

            ItemProperties.register(ESDItems.KNIFE_OF_HUNGER.get(), EternalStarlight.id("hunger_state"), (stack, level, entity, i) -> {
                //Math.min(2f, (stack.component(ESDataComponents.HUNGER_LEVEL.get(), 0f) + 1f) * 1.5f) / 2f
                CompoundTag tag = stack.getTag();

                return Math.min(2f, ((tag != null ? tag.getFloat("HungerLevel") : 0F) + 1F) * 1.5F) / 2f;

            });
        });
    }


    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ESDBlockEntityTypes.DEEPSILVER_SKILLET.get(), SkilletRenderer::new);
        event.registerBlockEntityRenderer(ESDBlockEntityTypes.STARLIGHT_STOVE.get(), DefaultStoveRenderer::new);
    }

    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event) {
        EternalStarlightDelightClient.TOOLTIP_FUNCTIONS.forEach((consumer) ->
                consumer.accept(event.getItemStack(), event.getEntity(), event.getFlags(), event.getToolTip()));
    }
}
