package com.anarchy.mixin;

import com.anarchy.modules.Hitbox;
import com.anarchy.modules.ModuleManager;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
	@Inject(method = "getPickRadius", at = @At("RETURN"), cancellable = true, require = 0)
	private void anarchy$hitbox(CallbackInfoReturnable<Float> cir) {
		if (!ModuleManager.HITBOX.enabled) return;
		Entity self = (Entity) (Object) this;
		if (self instanceof Player && self != Minecraft.getInstance().player) {
			cir.setReturnValue(cir.getReturnValue() + Hitbox.expand);
		}
	}
}
