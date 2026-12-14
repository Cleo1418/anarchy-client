package com.anarchy.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/** Rein visuell (nur bei dir): Blitz, Totem-Partikel, Donner beim Kill. */
public class KillAnimation extends Module {
	private LivingEntity last;
	private long lastHitTime;

	public KillAnimation() { super("Kill Animation"); }

	public void onAttack(LivingEntity target) {
		last = target;
		lastHitTime = System.currentTimeMillis();
	}

	@Override
	public void onTick(Minecraft mc) {
		if (last == null || mc.level == null) return;
		if (System.currentTimeMillis() - lastHitTime > 6000) { last = null; return; }
		if (last.isAlive() && !last.isRemoved()) return;

		Vec3 p = last.position();
		last = null;

		LightningBolt bolt = new LightningBolt(EntityType.LIGHTNING_BOLT, mc.level);
		bolt.setPos(p.x, p.y, p.z);
		bolt.setVisualOnly(true);
		mc.level.addEntity(bolt);

		for (int i = 0; i < 40; i++) {
			double dx = (mc.level.random.nextDouble() - 0.5) * 0.8;
			double dy = mc.level.random.nextDouble() * 0.8;
			double dz = (mc.level.random.nextDouble() - 0.5) * 0.8;
			mc.level.addParticle(ParticleTypes.TOTEM_OF_UNDYING, p.x, p.y + 1.0, p.z, dx, dy, dz);
		}
		mc.level.playLocalSound(p.x, p.y, p.z, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 1.0f, 1.0f, false);
	}
}
