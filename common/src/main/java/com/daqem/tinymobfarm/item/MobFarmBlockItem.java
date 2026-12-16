package com.daqem.tinymobfarm.item;

import com.daqem.knot.registry.creativetab.ItemPropertiesExtension;
import com.daqem.tinymobfarm.TinyMobFarm;
import com.daqem.tinymobfarm.block.MobFarmBlock;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class MobFarmBlockItem extends BlockItem {

    private final MobFarmBlock block;

    public MobFarmBlockItem(MobFarmBlock block, Properties builder) {
        super(block, buildProperties(block, builder));
        this.block = block;
    }

    private static Properties buildProperties(MobFarmBlock block, Properties builder) {
        if (builder instanceof ItemPropertiesExtension extension && block.getMobFarmType().isEnabled()) {
            builder = extension.knot$tab(TinyMobFarm.TINY_MOB_FARM_TAB.getKey());
        }
        return builder.stacksTo(64);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemStack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown())
            this.block.getTooltipBuilder(tooltip::add);
        else tooltip.add(TinyMobFarm.translatable("tooltip.hold_shift", ChatFormatting.GRAY));
        super.appendHoverText(itemStack, level, tooltip, tooltipFlag);
    }
}
