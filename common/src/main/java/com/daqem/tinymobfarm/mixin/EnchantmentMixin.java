package com.daqem.tinymobfarm.mixin;

import com.daqem.tinymobfarm.item.LassoItem;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Enchantment.class)
public class EnchantmentMixin {

    // Used by anvils and /enchant. The enchanting table only looks at the category, see LassoItem#canApplyAtEnchantingTable.
    @ModifyReturnValue(method = "canEnchant", at = @At("RETURN"))
    private boolean canEnchant(boolean original, ItemStack itemStack) {
        return original || itemStack.getItem() instanceof LassoItem && LassoItem.supportsEnchantment((Enchantment) (Object) this);
    }
}
