package com.daqem.tinymobfarm.item;

import com.daqem.tinymobfarm.config.TinyMobFarmConfig;
import com.daqem.tinymobfarm.TinyMobFarm;
import com.daqem.tinymobfarm.item.component.LassoData;
import com.daqem.tinymobfarm.util.EntityHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class LassoItem extends Item {

    public LassoItem(Properties properties) {
        //noinspection UnstableApiUsage
        super(properties
                .durability(TinyMobFarmConfig.lassoDurability.get()));
    }

    @Override
    public int getEnchantmentValue() {
        return 1;
    }

    public static boolean supportsEnchantment(Enchantment enchantment) {
        return enchantment == Enchantments.MOB_LOOTING || enchantment == Enchantments.UNBREAKING;
    }

    /**
     * Overrides the method that Forge adds to items. On Fabric, EnchantmentHelperMixin calls it.
     */
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return supportsEnchantment(enchantment) || enchantment.category.canEnchant(this);
    }

    public @NotNull InteractionResult interactMob(ItemStack stack, Player player, LivingEntity target) {
        if (LassoData.has(stack)
                || !target.isAlive()
                || !(target instanceof Mob)) {
            return InteractionResult.FAIL;
        }

        if (player instanceof ServerPlayer serverPlayer) {
            ResourceLocation targetLocation = EntityType.getKey(target.getType());
            if (TinyMobFarmConfig.blacklistedMobs.get().contains(targetLocation.toString())) {
                serverPlayer.sendSystemMessage(TinyMobFarm.translatable("error.blacklisted_mob").withStyle(ChatFormatting.RED));
                return InteractionResult.SUCCESS;
            }
            CompoundTag mobData = target.saveWithoutId(new CompoundTag());
            mobData.remove("Fire");
            mobData.remove("HurtTime");

            LassoData lassoData = new LassoData(
                    target.getName().getString(),
                    targetLocation,
                    mobData,
                    target.getHealth(),
                    target.getMaxHealth(),
                    target instanceof Monster,
                    target.getLootTable()
            );

            LassoData.set(stack, lassoData);
            target.discard();
            player.getInventory().setChanged();
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) return InteractionResult.FAIL;

        ItemStack stack = context.getItemInHand();
        if (!LassoData.has(stack)) return InteractionResult.FAIL;

        Direction facing = context.getClickedFace();
        BlockPos pos = context.getClickedPos().offset(facing.getStepX(), facing.getStepY(), facing.getStepZ());
        Level level = context.getLevel();

        if (!player.mayUseItemAt(pos, facing, stack)) return InteractionResult.FAIL;

        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            Entity mob = EntityHelper.getEntityFromLasso(stack, pos, level);
            if (mob != null) level.addFreshEntity(mob);

            LassoData.remove(stack);
            stack.hurtAndBreak(1, serverPlayer, player1 -> {
            });
        }

        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemStack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag tooltipFlag) {
        LassoData data = LassoData.get(itemStack);
        if (data != null) {
            tooltip.add(TinyMobFarm.translatable("tooltip.release_mob.key", ChatFormatting.GRAY));
            tooltip.add(TinyMobFarm.translatable("tooltip.mob_name.key", ChatFormatting.GRAY, getMobName(itemStack)));
            tooltip.add(TinyMobFarm.translatable("tooltip.mob_id.key", ChatFormatting.GRAY, data.mobId().toString()));
            tooltip.add(TinyMobFarm.translatable("tooltip.health.key", ChatFormatting.GRAY, data.mobHealth(), data.mobMaxHealth()));
            if (data.mobHostile()) {
                tooltip.add(TinyMobFarm.translatable("tooltip.hostile.key", ChatFormatting.GRAY));
            }
        } else {
            tooltip.add(TinyMobFarm.translatable("tooltip.capture.key", ChatFormatting.GRAY));
        }
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return LassoData.has(stack) || super.isFoil(stack);
    }

    public Component getMobName(ItemStack itemStack) {
        LassoData data = LassoData.get(itemStack);
        return data == null ? TinyMobFarm.translatable("tooltip.unknown.key") : TinyMobFarm.literal(data.mobName());
    }

}
