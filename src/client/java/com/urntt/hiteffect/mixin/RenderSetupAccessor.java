package com.urntt.hiteffect.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * Reads a {@link RenderSetup} and creates a copy of it, so that a render type can be duplicated with other pipelines
 * without restating vanilla's settings.
 */
@Mixin(RenderSetup.class)
public interface RenderSetupAccessor {
	@Invoker("<init>")
	static RenderSetup hiteffect$create(
			final Function<@Nullable OitStage, @Nullable RenderPipeline> pipelineProvider,
			final Map<String, ?> textures,
			final boolean useLightmap,
			final boolean useOverlay,
			final LayeringTransform layeringTransform,
			final TextureTransform textureTransform,
			final RenderSetup.OutlineProperty outlineProperty,
			final @Nullable String outlineTextureName,
			final boolean affectsCrumbling,
			final boolean sortOnUpload,
			final boolean forceSolidModelPhase) {
		throw new AssertionError();
	}

	@Accessor("pipelineProvider")
	Function<@Nullable OitStage, @Nullable RenderPipeline> hiteffect$getPipelineProvider();

	@Accessor("textures")
	Map<String, ?> hiteffect$getTextures();

	@Accessor("useLightmap")
	boolean hiteffect$useLightmap();

	@Accessor("layeringTransform")
	LayeringTransform hiteffect$getLayeringTransform();

	@Accessor("textureTransform")
	TextureTransform hiteffect$getTextureTransform();

	@Accessor("outlineProperty")
	RenderSetup.OutlineProperty hiteffect$getOutlineProperty();

	@Accessor("outlineTextureName")
	@Nullable String hiteffect$getOutlineTextureName();

	@Accessor("affectsCrumbling")
	boolean hiteffect$affectsCrumbling();

	@Accessor("sortOnUpload")
	boolean hiteffect$sortOnUpload();

	@Accessor("forceSolidModelPhase")
	boolean hiteffect$forceSolidModelPhase();
}
