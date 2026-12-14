package com.anarchy.modules;

import com.anarchy.util.Util;

import net.minecraft.client.Minecraft;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.LivingEntity;

/** Schlaegt mit der Axt auf blockende Gegner, bis der Schild runter ist. */
public class ShieldDrain extends Module {
	public ShieldDrain() { super("Shield Drain"); }

	@Override
	public void onTick(Minecraft mc) {
		if (mc.player == null) return;
		LivingEntity target = Util.crosshairLiving();
		if (target == null || !target.isBlocking() || mc.player.distanceTo(target) > 4.5f) return;
		int axe = Util.findHotbar(s -> s.is(ItemTags.AXES));
		if (axe < 0) return;
		Util.select(axe);
		if (Util.cooldownReady()) Util.attack(target);
	}
}
