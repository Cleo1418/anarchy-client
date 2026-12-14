package com.anarchy.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public abstract class Module {
	public final String name;
	public boolean enabled;

	protected Module(String name) {
		this.name = name;
	}

	public void toggle() {
		enabled = !enabled;
		if (enabled) onEnable(); else onDisable();
		Minecraft mc = Minecraft.getInstance();
		if (mc.player != null) {
			mc.player.displayClientMessage(Component.literal(name + (enabled ? " an" : " aus")), true);
		}
	}

	public void onEnable() {}
	public void onDisable() {}
	public void onTick(Minecraft mc) {}
}
