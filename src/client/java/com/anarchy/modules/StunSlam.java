package com.anarchy.modules;

import com.anarchy.util.Util;

import net.minecraft.client.Minecraft;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;

/** Im Fall: Axt gegen Schild, danach Mace-Smash. */
public class StunSlam extends Module {
	private boolean axeHit;

	public StunSlam() { super("Stun Slam"); }

	@Override
	public void onDisable() { axeHit = false; }

	@Override
	public void onTick(Minecraft mc) {
		if (mc.player == null || !Util.falling()) { axeHit = false; return; }
		LivingEntity target = Util.crosshairLiving();
		if (target == null || mc.player.distanceTo(target) > 4.5f) return;

		int axe = Util.findHotbar(s -> s.is(ItemTags.AXES));
		int mace = Util.findHotbar(s -> s.is(Items.MACE));
		if (axe < 0 || mace < 0) return;

		if (!axeHit && target.isBlocking()) {
			Util.select(axe);
			if (Util.cooldownReady()) {
				Util.attack(target);
				axeHit = true;
			}
		} else if (axeHit) {
			Util.select(mace);
			if (Util.cooldownReady()) {
				Util.attack(target);
				axeHit = false;
			}
		}
	}
}
