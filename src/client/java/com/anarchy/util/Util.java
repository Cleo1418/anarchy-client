package com.anarchy.util;

import java.util.function.Predicate;

import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public final class Util {
	private Util() {}

	public static final Minecraft mc = Minecraft.getInstance();

	/** Hotbar-Slot (0-8) oder -1 */
	public static int findHotbar(Predicate<ItemStack> p) {
		if (mc.player == null) return -1;
		for (int i = 0; i < 9; i++) {
			if (p.test(mc.player.getInventory().getItem(i))) return i;
		}
		return -1;
	}

	/** Inventar-Slot (0-35) oder -1 */
	public static int findInventory(Predicate<ItemStack> p) {
		if (mc.player == null) return -1;
		for (int i = 0; i < 36; i++) {
			if (p.test(mc.player.getInventory().getItem(i))) return i;
		}
		return -1;
	}

	public static void select(int hotbarSlot) {
		if (mc.player == null || hotbarSlot < 0 || hotbarSlot > 8) return;
		mc.player.getInventory().setSelectedSlot(hotbarSlot);
	}

	public static LivingEntity crosshairLiving() {
		HitResult hr = mc.hitResult;
		if (hr instanceof EntityHitResult ehr && ehr.getEntity() instanceof LivingEntity le && le.isAlive()) {
			return le;
		}
		return null;
	}

	public static void attack(Entity target) {
		if (mc.player == null || mc.gameMode == null || target == null) return;
		mc.gameMode.attack(mc.player, target);
		mc.player.swing(InteractionHand.MAIN_HAND);
	}

	public static boolean cooldownReady() {
		return mc.player != null && mc.player.getAttackStrengthScale(0.0f) >= 0.92f;
	}

	public static boolean falling() {
		return mc.player != null && !mc.player.onGround() && mc.player.fallDistance > 1.5;
	}
}
