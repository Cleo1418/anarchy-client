package com.anarchy.modules;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.AABB;

public class StorageEsp extends Module {
	public record Box(AABB box, float r, float g, float b) {}

	public static volatile List<Box> boxes = List.of();
	private int timer;

	public StorageEsp() { super("Storage ESP"); }

	@Override
	public void onDisable() { boxes = List.of(); }

	@Override
	public void onTick(Minecraft mc) {
		if (mc.level == null || mc.player == null) return;
		if (timer-- > 0) return;
		timer = 20;

		List<Box> out = new ArrayList<>();
		ChunkPos center = mc.player.chunkPosition();
		int r = Math.min(mc.options.getEffectiveRenderDistance(), 10);
		for (int cx = -r; cx <= r; cx++) {
			for (int cz = -r; cz <= r; cz++) {
				ChunkAccess chunk = mc.level.getChunk(center.x + cx, center.z + cz, ChunkStatus.FULL, false);
				if (chunk == null) continue;
				for (BlockEntity be : chunk.getBlockEntities().values()) {
					AABB bb = new AABB(be.getBlockPos());
					if (be instanceof ShulkerBoxBlockEntity) out.add(new Box(bb, 0.9f, 0.3f, 1.0f));
					else if (be instanceof EnderChestBlockEntity) out.add(new Box(bb, 0.6f, 0.2f, 0.9f));
					else if (be instanceof ChestBlockEntity) out.add(new Box(bb, 1.0f, 0.65f, 0.1f));
					else if (be instanceof BarrelBlockEntity) out.add(new Box(bb, 0.7f, 0.45f, 0.2f));
					else if (be instanceof HopperBlockEntity) out.add(new Box(bb, 0.6f, 0.6f, 0.6f));
					else if (be instanceof DispenserBlockEntity) out.add(new Box(bb, 0.3f, 0.7f, 1.0f));
				}
			}
		}
		boxes = out;
	}
}
