package com.daqem.tinymobfarm.mixin;

import com.daqem.tinymobfarm.TinyMobFarm;
import com.daqem.tinymobfarm.config.TinyMobFarmConfig;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.stream.Stream;

@Mixin(RecipeMap.class)
public class RecipeManagerMixin {

    @ModifyExpressionValue(
            method = "create(Lnet/minecraft/core/HolderLookup;)Lnet/minecraft/world/item/crafting/RecipeMap;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/core/HolderLookup;listElements()Ljava/util/stream/Stream;"
            )
    )
    private static Stream<Holder.Reference<Recipe<?>>> tinymobfarm$filterRecipes(Stream<Holder.Reference<Recipe<?>>> original) {
        return original.filter(holder -> {
            Identifier id = holder.key().identifier();
            if (!TinyMobFarmConfig.woodFarmEnabled.get() && id.equals(TinyMobFarm.getId("wood_farm"))) return false;
            if (!TinyMobFarmConfig.stoneFarmEnabled.get() && id.equals(TinyMobFarm.getId("stone_farm"))) return false;
            if (!TinyMobFarmConfig.ironFarmEnabled.get() && id.equals(TinyMobFarm.getId("iron_farm"))) return false;
            if (!TinyMobFarmConfig.goldFarmEnabled.get() && id.equals(TinyMobFarm.getId("gold_farm"))) return false;
            if (!TinyMobFarmConfig.diamondFarmEnabled.get() && id.equals(TinyMobFarm.getId("diamond_farm"))) return false;
            if (!TinyMobFarmConfig.emeraldFarmEnabled.get() && id.equals(TinyMobFarm.getId("emerald_farm"))) return false;
            if (!TinyMobFarmConfig.infernoFarmEnabled.get() && id.equals(TinyMobFarm.getId("inferno_farm"))) return false;
            if (!TinyMobFarmConfig.ultimateFarmEnabled.get() && id.equals(TinyMobFarm.getId("ultimate_farm"))) return false;
            return true;
        });
    }
}
