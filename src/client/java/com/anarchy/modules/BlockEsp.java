package com.anarchy.modules;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;

public class BlockEsp extends Module {
	public static volatile List<StorageEsp.Box> boxes = List.of();
	private static final int RADIUS = 24;
	private int timer;

	public BlockEsp() { super("Block ESP"); }

	@Override
	public void onDisable() { boxes = List.of(); }

	private static float[] color(Block b) {
		if (b == Blocks.DIAMOND_ORE || b == Blocks.DEEPSLATE_DIAMOND_ORE) return new float[] {0.2f, 1.0f, 1.0f};
		if (b == Blocks.ANCIENT_DEBRIS) return new float[] {0.6f, 0.3f, 0.2f};
		if (b == Blocks.SPAWNER) return new float[] {1.0f, 0.2f, 0.2f};
		if (b == Blocks.EMERALD_ORE || b == Blocks.DEEPSLATE_EMERALD_ORE) return new float[] {0.2f, 1.0f, 0.3f};
		return null;
	}

	@Override
	public void onTick(Minecraft mc) {
		if (mc.level == null || mc.player == null) return;
		if (timer-- > 0) return;
		timer = 40;

		List<StorageEsp.Box> out = new ArrayList<>();
		BlockPos c = mc.player.blockPosition();
		BlockPos.MutableBlockPos m = new BlockPos.MutableBlockPos();
		int minY = Math.max(mc.level.getMinY(), c.getY() - RADIUS);
		int maxY = Math.min(mc.level.getMaxY(), c.getY() + RADIUS);
		for (int x = c.getX() - RADIUS; x <= c.getX() + RADIUS; x++) {
			for (int z = c.getZ() - RADIUS; z <= c.getZ() + RADIUS; z++) {
				for (int y = minY; y <= maxY; y++) {
					m.set(x, y, z);
					float[] col = color(mc.level.getBlockState(m).getBlock());
					if (col != null) out.add(new StorageEsp.Box(new AABB(m), col[0], col[1], col[2]));
				}
			}
		}
		boxes = out;
	}
}
