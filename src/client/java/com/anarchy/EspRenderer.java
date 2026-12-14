package com.anarchy;

import com.anarchy.modules.BlockEsp;
import com.anarchy.modules.ModuleManager;
import com.anarchy.modules.StorageEsp;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShapeRenderer;
import net.minecraft.world.phys.Vec3;

/**
 * Zeichnet die ESP-Kaesten. Das ist die Stelle in 1.21.11, an der sich
 * Rendering-APIs am haeufigsten aendern - bei Compile-Fehlern zuerst hier schauen.
 * Kaesten sind tiefengetestet (nicht durch Waende). Durch Waende braucht eine eigene RenderPipeline.
 */
public final class EspRenderer {
	private EspRenderer() {}

	public static void register() {
		WorldRenderEvents.AFTER_ENTITIES.register(EspRenderer::render);
	}

	private static void render(WorldRenderContext ctx) {
		boolean storage = ModuleManager.STORAGE_ESP.enabled;
		boolean blocks = ModuleManager.BLOCK_ESP.enabled;
		if (!storage && !blocks) return;

		PoseStack pose = ctx.matrices();
		MultiBufferSource consumers = ctx.consumers();
		if (pose == null || consumers == null) return;

		Vec3 cam = ctx.worldState().cameraRenderState.pos;
		VertexConsumer vc = consumers.getBuffer(RenderType.lines());

		if (storage) draw(pose, vc, StorageEsp.boxes, cam);
		if (blocks) draw(pose, vc, BlockEsp.boxes, cam);
	}

	private static void draw(PoseStack pose, VertexConsumer vc, java.util.List<StorageEsp.Box> list, Vec3 cam) {
		for (StorageEsp.Box b : list) {
			ShapeRenderer.renderLineBox(pose, vc, b.box().move(-cam.x, -cam.y, -cam.z), b.r(), b.g(), b.b(), 1.0f);
		}
	}
}
