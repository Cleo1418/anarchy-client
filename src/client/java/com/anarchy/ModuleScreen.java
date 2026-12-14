package com.anarchy;

import com.anarchy.modules.Module;
import com.anarchy.modules.ModuleManager;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ModuleScreen extends Screen {
	public ModuleScreen() {
		super(Component.literal("Anarchy Client"));
	}

	private static Component label(Module m) {
		return Component.literal(m.name + ": " + (m.enabled ? "AN" : "AUS"));
	}

	@Override
	protected void init() {
		int w = 150, h = 20, gap = 4;
		int cols = 2;
		int total = ModuleManager.ALL.size();
		int rows = (total + cols - 1) / cols;
		int startX = this.width / 2 - (cols * (w + gap) - gap) / 2;
		int startY = this.height / 2 - (rows * (h + gap) - gap) / 2;
		for (int i = 0; i < total; i++) {
			Module m = ModuleManager.ALL.get(i);
			int x = startX + (i % cols) * (w + gap);
			int y = startY + (i / cols) * (h + gap);
			this.addRenderableWidget(Button.builder(label(m), b -> {
				m.toggle();
				b.setMessage(label(m));
			}).bounds(x, y, w, h).build());
		}
	}

	@Override
	public boolean isPauseScreen() { return false; }
}
