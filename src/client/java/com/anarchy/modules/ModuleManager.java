package com.anarchy.modules;

import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public final class ModuleManager {
	private ModuleManager() {}

	public static final AutoTotem AUTO_TOTEM = new AutoTotem();
	public static final AutoTap DOUBLE_TAP = new AutoTap("Auto Double Tap", 2);
	public static final AutoTap TRIPLE_TAP = new AutoTap("Auto Triple Tap", 3);
	public static final Hitbox HITBOX = new Hitbox();
	public static final Zoom ZOOM = new Zoom();
	public static final AutoMace AUTO_MACE = new AutoMace();
	public static final StunSlam STUN_SLAM = new StunSlam();
	public static final ShieldDrain SHIELD_DRAIN = new ShieldDrain();
	public static final AutoCart AUTO_CART = new AutoCart();
	public static final KillAnimation KILL_ANIMATION = new KillAnimation();
	public static final StorageEsp STORAGE_ESP = new StorageEsp();
	public static final BlockEsp BLOCK_ESP = new BlockEsp();

	public static final List<Module> ALL = List.of(
		AUTO_TOTEM, DOUBLE_TAP, TRIPLE_TAP, HITBOX, ZOOM, AUTO_MACE, STUN_SLAM,
		SHIELD_DRAIN, AUTO_CART, KILL_ANIMATION, STORAGE_ESP, BLOCK_ESP
	);

	private static boolean tapping;

	public static void tick(Minecraft mc) {
		if (mc.player == null || mc.level == null) return;
		for (Module m : ALL) {
			if (m.enabled) m.onTick(mc);
		}
	}

	/** Wird aufgerufen, wenn du eine Entity schlaegst. */
	public static void onAttack(Entity target) {
		if (tapping) return;
		Minecraft mc = Minecraft.getInstance();
		if (mc.player == null || mc.gameMode == null) return;

		if (target instanceof LivingEntity le && KILL_ANIMATION.enabled) KILL_ANIMATION.onAttack(le);

		int taps = 1;
		if (DOUBLE_TAP.enabled) taps = Math.max(taps, DOUBLE_TAP.taps);
		if (TRIPLE_TAP.enabled) taps = Math.max(taps, TRIPLE_TAP.taps);
		if (taps <= 1) return;

		tapping = true;
		try {
			for (int i = 1; i < taps; i++) mc.gameMode.attack(mc.player, target);
		} finally {
			tapping = false;
		}
	}
}
