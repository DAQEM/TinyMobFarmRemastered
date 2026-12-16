package com.daqem.tinymobfarm.client.gui;

import com.daqem.tinymobfarm.blockentity.MobFarmBlockEntity;
import com.daqem.tinymobfarm.item.LassoItem;
import com.daqem.tinymobfarm.item.component.LassoData;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class LassoSlot extends Slot {

	public LassoSlot(Container container, int i, int j, int k) {
		super(container, i, j, k);
	}

	@Override
	public boolean mayPlace(ItemStack stack) {
		return stack.getItem() instanceof LassoItem && LassoData.has(stack);
	}
	
	@Override
	public int getMaxStackSize() {
		return 1;
	}

	@Override
	public void setChanged() {
		super.setChanged();
		if (this.container instanceof MobFarmBlockEntity mobFarmBlockEntity) {
			mobFarmBlockEntity.saveAndSync();
		}
	}
}
