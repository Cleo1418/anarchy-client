package com.anarchy.modules;

import com.anarchy.util.Util;

import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;

public class AutoTotem extends Module {
	private int delay;

	public AutoTotem() { super("Auto Totem"); }

	@Override
	public void onTick(Minecraft mc) {
		if (mc.player == null || mc.gameMode == null) return;
		if (delay > 0) { delay--; return; }
		if (mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) return;

		int slot = Util.findInventory(s -> s.is(Items.TOTEM_OF_UNDYING));
		if (slot < 0) return;
		int containerSlot = slot < 9 ? slot + 36 : slot;
		// Button 40 = Offhand-Swap
		mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId, containerSlot, 40, ClickType.SWAP, mc.player);
		delay = 2;
	}
}
