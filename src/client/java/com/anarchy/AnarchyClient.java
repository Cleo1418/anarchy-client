package com.anarchy;

import com.anarchy.modules.ModuleManager;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionResult;
import org.lwjgl.glfw.GLFW;

public class AnarchyClient implements ClientModInitializer {
	/** Rechte Shift-Taste oeffnet das Menue. */
	private static final int MENU_KEY = GLFW.GLFW_KEY_RIGHT_SHIFT;
	private boolean menuKeyWasDown;

	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(this::tick);

		AttackEntityCallback.EVENT.register((player, level, hand, entity, hit) -> {
			if (level.isClientSide() && player == Minecraft.getInstance().player) {
				ModuleManager.onAttack(entity);
			}
			return InteractionResult.PASS;
		});

		EspRenderer.register();
	}

	private void tick(Minecraft mc) {
		boolean down = GLFW.glfwGetKey(GLFW.glfwGetCurrentContext(), MENU_KEY) == GLFW.GLFW_PRESS;
		if (down && !menuKeyWasDown && mc.screen == null && mc.player != null) {
			mc.setScreen(new ModuleScreen());
		}
		menuKeyWasDown = down;

		ModuleManager.tick(mc);
	}
}
