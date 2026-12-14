package com.anarchy.modules;

import com.anarchy.util.Util;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Cart-Bomb: Aktivator-Schiene unter den Gegner, Redstone-Block daneben,
 * TNT-Loren auf die Schiene. Ein Schritt pro Tick.
 */
public class AutoCart extends Module {
	private int step;
	private BlockPos rail;

	public AutoCart() { super("Auto Cart"); }

	@Override
	public void onDisable() { step = 0; rail = null; }

	@Override
	public void onTick(Minecraft mc) {
		if (mc.player == null || mc.level == null || mc.gameMode == null) return;

		if (step == 0) {
			Player target = null;
			double best = 20.25; // 4.5 Bloecke
			for (Player p : mc.level.players()) {
				if (p == mc.player || !p.isAlive()) continue;
				double d = mc.player.distanceToSqr(p);
				if (d < best) { best = d; target = p; }
			}
			if (target == null) return;
			BlockPos pos = target.blockPosition();
			if (!mc.level.getBlockState(pos).isAir()) return;
			if (mc.level.getBlockState(pos.below()).isAir()) return;
			rail = pos;
			step = 1;
			return;
		}

		if (rail == null || mc.player.distanceToSqr(Vec3.atCenterOf(rail)) > 36) { step = 0; return; }

		switch (step) {
			case 1 -> {
				int s = Util.findHotbar(i -> i.is(Items.ACTIVATOR_RAIL));
				if (s < 0) { step = 0; return; }
				Util.select(s);
				place(mc, rail.below(), Direction.UP);
				step = 2;
			}
			case 2 -> {
				int s = Util.findHotbar(i -> i.is(Items.REDSTONE_BLOCK));
				if (s < 0) { step = 0; return; }
				Util.select(s);
				BlockPos side = rail.east();
				if (!mc.level.getBlockState(side).isAir()) side = rail.west();
				place(mc, side.below(), Direction.UP);
				step = 3;
			}
			case 3 -> {
				int s = Util.findHotbar(i -> i.is(Items.TNT_MINECART));
				if (s < 0) { step = 0; return; }
				Util.select(s);
				place(mc, rail, Direction.UP);
				step = 0;
				rail = null;
			}
			default -> step = 0;
		}
	}

	private static void place(Minecraft mc, BlockPos against, Direction face) {
		Vec3 hit = Vec3.atCenterOf(against).add(0, 0.5, 0);
		BlockHitResult bhr = new BlockHitResult(hit, face, against, false);
		mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, bhr);
		mc.player.swing(InteractionHand.MAIN_HAND);
	}
}
