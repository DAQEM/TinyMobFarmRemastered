package com.daqem.tinymobfarm.mixin;

import com.daqem.tinymobfarm.TinyMobFarm;
import com.daqem.tinymobfarm.config.TinyMobFarmConfig;
import com.google.gson.JsonElement;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Mixin(RecipeManager.class)
public class RecipeManagerMixin {

    @ModifyExpressionValue(
            method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/Map;entrySet()Ljava/util/Set;",
                    // The second call is on the parsed recipes, which are grouped by type
                    ordinal = 0,
                    remap = false
            )
    )
    private Set<Map.Entry<ResourceLocation, JsonElement>> tinymobfarm$filterRecipes(Set<Map.Entry<ResourceLocation, JsonElement>> original) {
        return original.stream().filter(entry -> {
            ResourceLocation id = entry.getKey();
            if (!TinyMobFarmConfig.woodFarmEnabled.get() && id.equals(TinyMobFarm.getId("wood_farm"))) return false;
            if (!TinyMobFarmConfig.stoneFarmEnabled.get() && id.equals(TinyMobFarm.getId("stone_farm"))) return false;
            if (!TinyMobFarmConfig.ironFarmEnabled.get() && id.equals(TinyMobFarm.getId("iron_farm"))) return false;
            if (!TinyMobFarmConfig.goldFarmEnabled.get() && id.equals(TinyMobFarm.getId("gold_farm"))) return false;
            if (!TinyMobFarmConfig.diamondFarmEnabled.get() && id.equals(TinyMobFarm.getId("diamond_farm"))) return false;
            if (!TinyMobFarmConfig.emeraldFarmEnabled.get() && id.equals(TinyMobFarm.getId("emerald_farm"))) return false;
            if (!TinyMobFarmConfig.infernoFarmEnabled.get() && id.equals(TinyMobFarm.getId("inferno_farm"))) return false;
            if (!TinyMobFarmConfig.ultimateFarmEnabled.get() && id.equals(TinyMobFarm.getId("ultimate_farm"))) return false;
            return true;
        }).collect(Collectors.toCollection(LinkedHashSet::new));
    }
}
