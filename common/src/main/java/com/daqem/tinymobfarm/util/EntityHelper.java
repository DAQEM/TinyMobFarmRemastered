package com.daqem.tinymobfarm.util;

import com.daqem.tinymobfarm.config.TinyMobFarmConfig;
import com.daqem.tinymobfarm.item.component.LassoData;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import java.util.ArrayList;
import java.util.List;

public class EntityHelper {

    public static List<ItemStack> generateLoot(ServerLevel level, ItemStack stack) {
        LassoData data = LassoData.get(stack);
        Entity entity = getEntityFromLasso(stack, BlockPos.ZERO, level);
        if (data == null || entity == null) return new ArrayList<>();

        ServerPlayer daniel = FakePlayerHelper.getPlayer(level);
        if (daniel == null) {
            throw new IllegalStateException("Failed to retrieve fake player");
        }

        // The looting level comes from the weapon of the killer, so it is moved from the lasso to a sword.
        ItemStack weapon = new ItemStack(Items.DIAMOND_SWORD);
        int lootingLevel = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.MOB_LOOTING, stack);
        if (TinyMobFarmConfig.allowLassoLooting.get() && lootingLevel > 0) {
            weapon.enchant(Enchantments.MOB_LOOTING, lootingLevel);
        }
        daniel.setItemInHand(InteractionHand.MAIN_HAND, weapon);

        // EntityHooks.generateLoot of Knot always uses the loot table of the entity type. In Minecraft 1.20.1 that one
        // has no wool for sheep, because each color has its own loot table.
        LootTable lootTable = level.getServer().getLootData().getLootTable(data.mobLootTableLocation());
        List<ItemStack> loot = lootTable.getRandomItems(new LootParams.Builder(level)
                .withParameter(LootContextParams.ORIGIN, entity.position())
                .withParameter(LootContextParams.DAMAGE_SOURCE, level.damageSources().playerAttack(daniel))
                .withParameter(LootContextParams.KILLER_ENTITY, daniel)
                .withParameter(LootContextParams.DIRECT_KILLER_ENTITY, daniel)
                .withParameter(LootContextParams.LAST_DAMAGE_PLAYER, daniel)
                .withParameter(LootContextParams.THIS_ENTITY, entity)
                .create(LootContextParamSets.ENTITY));

        daniel.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        return loot;
    }

    public static Entity getEntityFromLasso(ItemStack lasso, BlockPos pos, Level level) {
        LassoData data = LassoData.get(lasso);
        if (data == null) return null;
        CompoundTag mobData = data.mobData().copy();
        ResourceLocation id = data.mobId();

        DoubleTag x = DoubleTag.valueOf(pos.getX() + 0.5);
        DoubleTag y = DoubleTag.valueOf(pos.getY());
        DoubleTag z = DoubleTag.valueOf(pos.getZ() + 0.5);
        ListTag mobPos = new ListTag();
        mobPos.add(x);
        mobPos.add(y);
        mobPos.add(z);
        mobData.put("Pos", mobPos);
        mobData.putString("id", id.toString());

        Entity entity = EntityType.loadEntityRecursive(mobData, level, e -> e);
        if (entity != null) {
            entity.xRotO = entity.getXRot();
            entity.yRotO = entity.getYRot();
            if (entity instanceof net.minecraft.world.entity.LivingEntity living) {
                living.yBodyRotO = living.yBodyRot;
                living.yHeadRotO = living.yHeadRot;
            }
        }
        return entity;
    }
}