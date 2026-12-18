package com.daqem.tinymobfarm.fabric.mixin;

import com.daqem.tinymobfarm.item.LassoItem;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EnchantmentHelper.class)
public class EnchantmentHelperMixin {

    // Forge asks the item by itself.
    @ModifyExpressionValue(
            method = "getAvailableEnchantmentResults",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/enchantment/EnchantmentCategory;canEnchant(Lnet/minecraft/world/item/Item;)Z"
            )
    )
    private static boolean tinymobfarm$canEnchantLasso(boolean original, @Local(argsOnly = true) ItemStack itemStack, @Local Enchantment enchantment) {
        return itemStack.getItem() instanceof LassoItem lasso ? lasso.canApplyAtEnchantingTable(itemStack, enchantment) : original;
    }
}
