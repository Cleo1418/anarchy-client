package com.anarchy.mixin;

import com.anarchy.modules.ModuleManager;
import com.anarchy.modules.Zoom;

import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
	@Inject(method = "getFov", at = @At("RETURN"), cancellable = true, require = 0)
	private void anarchy$zoom(CallbackInfoReturnable<Float> cir) {
		if (ModuleManager.ZOOM.enabled) {
			cir.setReturnValue(cir.getReturnValue() / Zoom.factor);
		}
	}
}
