package com.urntt.hiteffect.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Keeps the texture behind {@link OverlayTexture} writable, so that {@link com.urntt.hiteffect.effect.HurtOverlayColor}
 * can rewrite its hurt rows. Vanilla fills the texture once and then closes its own handle on it: the view keeps the
 * texture alive for drawing, but a closed texture rejects writes. This defers that close until the overlay texture
 * itself is closed. It changes nothing that is drawn, so Disabled mode still looks vanilla.
 */
@Mixin(OverlayTexture.class)
public abstract class OverlayTextureMixin {
	@Shadow
	@Final
	private GpuTextureView textureView;

	@WrapOperation(
			method = "<init>",
			at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/textures/GpuTexture;close()V"))
	private void hiteffect$keepWritable(final GpuTexture texture, final Operation<Void> original) {
		// Closed in close() instead.
	}

	@Inject(method = "close", at = @At("TAIL"))
	private void hiteffect$closeTexture(final CallbackInfo ci) {
		this.textureView.texture().close();
	}
}
