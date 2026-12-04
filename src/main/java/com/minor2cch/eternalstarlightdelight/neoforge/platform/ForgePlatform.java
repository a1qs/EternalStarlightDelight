package com.minor2cch.eternalstarlightdelight.neoforge.platform;

import com.minor2cch.eternalstarlightdelight.EternalStarlightDelight;
import com.minor2cch.eternalstarlightdelight.block.entity.StarlightStoveBlockEntity;
import com.minor2cch.eternalstarlightdelight.neoforge.block.entity.DeepSilverCookingPotBlockEntityNeoForge;
import com.minor2cch.eternalstarlightdelight.neoforge.registry.ESDBlockEntityTypesNeoForge;
import com.minor2cch.eternalstarlightdelight.platform.ESDPlatform;
import com.minor2cch.eternalstarlightdelight.registry.ESDBlocks;
import com.minor2cch.eternalstarlightdelight.registry.ESDCreativeTabs;
import com.google.auto.service.AutoService;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import org.apache.commons.lang3.function.TriFunction;
import vectorwing.farmersdelight.common.block.AbstractStoveBlock;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.nio.file.Path;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Supplier;

@Mod.EventBusSubscriber(modid = EternalStarlightDelight.MOD_ID)
@AutoService(ESDPlatform.class)
public class ForgePlatform implements ESDPlatform {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, EternalStarlightDelight.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, EternalStarlightDelight.MOD_ID);
    private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EternalStarlightDelight.MOD_ID);
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, EternalStarlightDelight.MOD_ID);
    private static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, EternalStarlightDelight.MOD_ID);
    private static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, EternalStarlightDelight.MOD_ID);
    private static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, EternalStarlightDelight.MOD_ID);
    private static final List<TriFunction<Player, Level, InteractionHand, InteractionResultHolder<ItemStack>>> ITEM_USE_FUNCTIONS = new ArrayList<>();
    private static final List<SepFunction<Player, Level, InteractionHand, Direction, BlockPos, Vec3, Boolean, InteractionResult>> ITEM_USE_ON_BLOCK_FUNCTIONS = new ArrayList<>();
    private static final List<TriFunction<LivingEntity, DamageSource, Float, Boolean>> ALLOW_DAMAGE_FUNCTIONS = new ArrayList<>();
    public static final HashMap<Item, Float> COMPOST_TRUE_MAP = new HashMap<>();
    private static final List<Runnable> DELAY_RUNNABLE_LIST = new ArrayList<>();

    @Override
    public ModLoader getModLoader() {
        return ModLoader.FORGE;
    }

    @Override
    public <T extends Block> Supplier<T> blockRegister(String id, Supplier<T> block) {
        return BLOCKS.register(id, block);
    }

    @Override
    public <T extends Item> Supplier<T> itemRegister(String id, Supplier<T> item) {
        return ITEMS.register(id, item);
    }

    @Override
    public Supplier<CreativeModeTab> creativeModeTabRegister(String id, Supplier<ItemStack> stack, BiConsumer<CreativeModeTab.ItemDisplayParameters, CreativeModeTab.Output> createTab) {
        return CREATIVE_MODE_TABS.register(id, () -> ESDCreativeTabs.createBuilder(CreativeModeTab.builder(), id, stack, createTab));
    }

    @Override
    public Supplier<MobEffect> mobEffectRegister(String id, Supplier<MobEffect> effect) {
        return MOB_EFFECTS.register(id, effect);
    }

    @Override
    public Path getConfigPath() {
        return FMLPaths.CONFIGDIR.get();
    }

    @Override
    public boolean isModLoaded(String id) {
        return ModList.get().isLoaded(id);
    }

    @Override
    public <T extends BlockEntity>Supplier<BlockEntityType<T>> blockEntityRegister(String id, Supplier<BlockEntityType<T>> type) {
        return BLOCK_ENTITIES.register(id, type);
    }
    @Override
    @SuppressWarnings("all")
    public <T extends BlockEntity>BlockEntityType<T> getBlockEntityType(BiFunction<BlockPos, BlockState, T> factory, Set<Block> validBlocks){
        return new BlockEntityType<>(
                factory::apply,
                validBlocks,
                null
        );
    }

    @Override
    public <T> void modifyFoodProperties(Supplier<Item> item, FoodProperties properties) {
        item.get().foodProperties = properties;
    }

    @Override
    public <T> void modifyMaxDamage(Supplier<Item> item, int newMaxDamage) {
        item.get().maxDamage = newMaxDamage;
    }

    @Override
    public void useItemCallBack(TriFunction<Player, Level, InteractionHand, InteractionResultHolder<ItemStack>> function) {
        ITEM_USE_FUNCTIONS.add(function);
    }

    @Override
    public void compostItemRegister(Item item, float value) {
        COMPOST_TRUE_MAP.put(item, value);
    }


    public static void registryInit(IEventBus modEventBus){
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
        MOB_EFFECTS.register(modEventBus);
        SOUND_EVENTS.register(modEventBus);
        RECIPE_SERIALIZERS.register(modEventBus);
    }


    @SubscribeEvent
    public static void rightClickEvent(PlayerInteractEvent.RightClickItem event){
        for(TriFunction<Player, Level, InteractionHand, InteractionResultHolder<ItemStack>> function : ITEM_USE_FUNCTIONS){
            InteractionResultHolder<ItemStack> result = function.apply(event.getEntity(), event.getLevel(),event.getHand());
            if(result.getResult() == InteractionResult.SUCCESS || result.getResult() == InteractionResult.CONSUME){
                event.setCanceled(true);
                event.setCancellationResult(result.getResult());
                break;
            }
        }
    }
    public static void init(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> DELAY_RUNNABLE_LIST.forEach(Runnable::run));
    }
    @Override
    public void delayedInit(Runnable runnable){
        DELAY_RUNNABLE_LIST.add(runnable);
    }
    @Override
    public BiFunction<BlockPos, BlockState, ? extends BlockEntity> instanceDeepSilverCookingPotBlockEntity() {
        return DeepSilverCookingPotBlockEntityNeoForge::new;
    }
    @SuppressWarnings("all")
    @Override
    public Supplier<BlockEntityType<? extends BlockEntity>> registerDeepSilverCookingPot(String id) {
        return BLOCK_ENTITIES.register(id, () -> BlockEntityType.Builder.of(DeepSilverCookingPotBlockEntityNeoForge::new,
                ESDBlocks.DEEPSILVER_COOKING_POT.get()).build(null));
    }

    @Override
    public ItemStack getMealFromItem(ItemStack cookingPotStack) {
        if (!cookingPotStack.is(ModItems.COOKING_POT.get())) {
            return ItemStack.EMPTY;
        }

        CompoundTag compound = cookingPotStack.getTagElement("BlockEntityTag");
        if (compound != null) {
            CompoundTag inventoryTag = compound.getCompound("Inventory");
            if (inventoryTag.contains("Items", Tag.TAG_LIST)) {
                ItemStackHandler handler = new ItemStackHandler();
                handler.deserializeNBT(inventoryTag);
                return handler.getStackInSlot(6);
            }
        }

        return ItemStack.EMPTY;
    }

    @Override
    public BlockEntityType<?> getDeepSilverCookingPotBlockEntity() {
        return ESDBlockEntityTypesNeoForge.DEEPSILVER_COOKING_POT.get();
    }

    @Override
    public Supplier<SoundEvent> soundTypeRegister(String id) {
        ResourceLocation soundId = EternalStarlightDelight.of(id);
        return SOUND_EVENTS.register(id, () -> SoundEvent.createVariableRangeEvent(soundId));
    }

    @Override
    public <T extends RecipeSerializer<?>> Supplier<T> recipeSerializerRegister(String id, Supplier<T> recipeSerializer) {
        return RECIPE_SERIALIZERS.register(id, recipeSerializer);
    }
    @Override
    public void allowDamageEventRegister(TriFunction<LivingEntity, DamageSource, Float, Boolean> function) {
        ALLOW_DAMAGE_FUNCTIONS.add(function);
    }

    @SubscribeEvent
    public static void allowDamageEvent(LivingDamageEvent event){
        for(TriFunction<LivingEntity, DamageSource, Float, Boolean> function : ALLOW_DAMAGE_FUNCTIONS){
            boolean result = function.apply(event.getEntity(), event.getSource(), event.getAmount());
            if(!result){
                event.setAmount(0);
                event.setCanceled(true);
                break;
            }
        }
    }

    @Override
    public Pair<MobEffectInstance, Float> createPossibleEffect(MobEffectInstance effect, float probability) {
        return new Pair<>(effect, probability);
    }

    @Override
    public void smokeParticles(StarlightStoveBlockEntity blockEntity) {
        assert blockEntity.getLevel() != null;

        var items = blockEntity.getItems();
        for (int i = 0; i < items.getSlots(); ++i) {
            if (items.getStackInSlot(i).isEmpty()) continue;
            if (blockEntity.getLevel().random.nextFloat() >= 0.2F) continue;
            Vec2 itemOffset = blockEntity.getStoveItemOffset(i);
            Direction direction = blockEntity.getBlockState().getValue(AbstractStoveBlock.FACING);
            if (direction.get2DDataValue() % 2 != 0)
                itemOffset = new Vec2(itemOffset.y, itemOffset.x);
            double x = (blockEntity.getBlockPos().getX() + 0.5D) - (direction.getStepX() * itemOffset.x) + (direction.getClockWise().getStepX() * itemOffset.x);
            double y = blockEntity.getBlockPos().getY() + 1.0D;
            double z = (blockEntity.getBlockPos().getZ() + 0.5D) - (direction.getStepZ() * itemOffset.y) + (direction.getClockWise().getStepZ() * itemOffset.y);

            for (int k = 0; k < 3; ++k) {
                blockEntity.getLevel().addParticle(ParticleTypes.SMOKE, x, y, z, 0.0D, 5.0E-4D, 0.0D);
            }
        }
    }
    @Override
    public void useBlockCallBack(SepFunction<Player, Level, InteractionHand, Direction, BlockPos, Vec3, Boolean, InteractionResult> function) {
        ITEM_USE_ON_BLOCK_FUNCTIONS.add(function);
    }
    @SubscribeEvent
    public static void useOnBlockEvent(PlayerInteractEvent.RightClickBlock event){
            for(SepFunction<Player, Level, InteractionHand, Direction, BlockPos, Vec3, Boolean, InteractionResult> function : ITEM_USE_ON_BLOCK_FUNCTIONS){
                InteractionResult result = function.accept(event.getEntity(), event.getLevel(),event.getHand(), event.getFace(), event.getPos(), event.getHitVec().getLocation(), event.getHitVec().isInside());
                if(result == InteractionResult.SUCCESS || result == InteractionResult.CONSUME){
                    event.setCanceled(true);
                    event.setCancellationResult(result == InteractionResult.SUCCESS ? InteractionResult.SUCCESS : InteractionResult.CONSUME);
                    break;
                }
            }
    }
}
