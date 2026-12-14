package com.anarchy.modules;

import com.anarchy.util.Util;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;

public class AutoMace extends Module {
	public AutoMace() { super("Auto Mace"); }

	@Override
	public void onTick(Minecraft mc) {
		if (mc.player == null || !Util.falling()) return;
		LivingEntity target = Util.crosshairLiving();
		if (target == null || mc.player.distanceTo(target) > 4.5f) return;
		int mace = Util.findHotbar(s -> s.is(Items.MACE));
		if (mace < 0) return;
		Util.select(mace);
		if (Util.cooldownReady()) Util.attack(target);
	}
}
