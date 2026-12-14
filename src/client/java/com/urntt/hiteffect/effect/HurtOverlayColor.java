package com.urntt.hiteffect.effect;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.urntt.hiteffect.HitEffectClient;
import com.urntt.hiteffect.config.EffectSettings;
import com.urntt.hiteffect.config.HurtColors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Util;

/**
 * Applies the hurt flash color by rewriting the hurt rows of the game's {@link OverlayTexture}. Every entity shader
 * samples those rows while an entity shows its hurt overlay, so the color applies to all entities at once. The rows
 * below them, which hold the white flash some entities use, stay as vanilla wrote them.
 */
public final class HurtOverlayColor {
	/** The overlay texture is 16 pixels wide. */
	private static final int TEXTURE_SIZE = 16;

	/** Rows {@code 0..7} hold the hurt color; {@link OverlayTexture#RED_OVERLAY_V} points into them. */
	private static final int HURT_ROWS = 8;

	/** What vanilla writes into the hurt rows. */
	private static final int VANILLA_ARGB = HurtColors.overlayArgb(HurtColors.VANILLA_COLOR, HurtColors.VANILLA_STRENGTH);

	private static int appliedArgb = VANILLA_ARGB;
	private static boolean applied;

	private HurtOverlayColor() {
	}

	/** The ARGB value the hurt rows should hold for {@code settings} at the current time. */
	public static int targetArgb(final EffectSettings settings) {
		int rgb = settings.rainbow() ? HurtColors.rainbow(Util.getMillis()) : settings.hurtColor();
		return HurtColors.overlayArgb(rgb, settings.hurtStrength());
	}

	/** Rewrites the hurt rows if the settings, or the rainbow, changed since the last update. */
	public static void update(final Minecraft minecraft) {
		int argb = targetArgb(HitEffectClient.settings());
		if (applied && argb == appliedArgb) {
			return;
		}

		// OverlayTextureMixin keeps this texture open for writes.
		GpuTexture texture = minecraft.gameRenderer.overlayTexture().getTextureView().texture();
		try (NativeImage rows = new NativeImage(TEXTURE_SIZE, HURT_ROWS, false)) {
			rows.fillRect(0, 0, TEXTURE_SIZE, HURT_ROWS, argb);
			rows.writeToGpuTexture(RenderSystem.getDevice().createCommandEncoder(), texture, 0, 0, 0, 0);
		}
		appliedArgb = argb;
		applied = true;
	}

	/**
	 * The ARGB value the hurt rows hold: the value last written, or vanilla's before the first update. The GPU texture
	 * cannot be read back, so the client game tests check what the rows draw in screenshots.
	 */
	public static int currentArgb() {
		return appliedArgb;
	}
}
