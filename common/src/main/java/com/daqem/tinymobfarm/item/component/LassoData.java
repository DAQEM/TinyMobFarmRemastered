package com.daqem.tinymobfarm.item.component;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

/**
 * The mob inside a lasso. Minecraft 1.20.1 has no item components, so it is stored in the NBT of the lasso.
 */
public record LassoData(String mobName, ResourceLocation mobId, CompoundTag mobData, float mobHealth, float mobMaxHealth, boolean mobHostile, ResourceLocation mobLootTableLocation) {

    public static final String CAPTURED_MOB = "capturedMob";

    private static final String MOB_NAME = "mobName";
    private static final String MOB_ID = "mobId";
    private static final String MOB_DATA = "mobData";
    private static final String MOB_HEALTH = "mobHealth";
    private static final String MOB_MAX_HEALTH = "mobMaxHealth";
    private static final String MOB_HOSTILE = "mobHostile";
    private static final String MOB_LOOT_TABLE_LOCATION = "mobLootTableLocation";

    public static boolean has(ItemStack lasso) {
        return get(lasso) != null;
    }

    /**
     * @return The captured mob, or null if the lasso is empty or its NBT is not valid. Copy {@link #mobData()} before changing it.
     */
    public static @Nullable LassoData get(ItemStack lasso) {
        CompoundTag tag = lasso.getTagElement(CAPTURED_MOB);
        if (tag == null) return null;

        ResourceLocation mobId = getLocation(tag, MOB_ID);
        ResourceLocation mobLootTableLocation = getLocation(tag, MOB_LOOT_TABLE_LOCATION);
        if (mobId == null || mobLootTableLocation == null) return null;

        return new LassoData(
                tag.getString(MOB_NAME),
                mobId,
                tag.getCompound(MOB_DATA),
                tag.getFloat(MOB_HEALTH),
                tag.getFloat(MOB_MAX_HEALTH),
                tag.getBoolean(MOB_HOSTILE),
                mobLootTableLocation
        );
    }

    public static void set(ItemStack lasso, LassoData data) {
        CompoundTag tag = new CompoundTag();
        tag.putString(MOB_NAME, data.mobName());
        tag.putString(MOB_ID, data.mobId().toString());
        tag.put(MOB_DATA, data.mobData());
        tag.putFloat(MOB_HEALTH, data.mobHealth());
        tag.putFloat(MOB_MAX_HEALTH, data.mobMaxHealth());
        tag.putBoolean(MOB_HOSTILE, data.mobHostile());
        tag.putString(MOB_LOOT_TABLE_LOCATION, data.mobLootTableLocation().toString());
        lasso.addTagElement(CAPTURED_MOB, tag);
    }

    public static void remove(ItemStack lasso) {
        lasso.removeTagKey(CAPTURED_MOB);
    }

    private static @Nullable ResourceLocation getLocation(CompoundTag tag, String key) {
        return tag.contains(key, Tag.TAG_STRING) ? ResourceLocation.tryParse(tag.getString(key)) : null;
    }
}
