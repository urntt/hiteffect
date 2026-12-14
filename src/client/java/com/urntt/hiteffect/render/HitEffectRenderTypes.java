package com.urntt.hiteffect.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.urntt.hiteffect.HitEffectClient;
import com.urntt.hiteffect.mixin.RenderSetupAccessor;
import com.urntt.hiteffect.mixin.RenderTypeAccessor;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.jspecify.annotations.Nullable;

/**
 * Overlay-capable variants of vanilla's equipment render types.
 *
 * <p>Vanilla's equipment pipelines define {@code NO_OVERLAY}, so armor ignores the hurt overlay even when it is given
 * one. While an entity shows its hurt overlay, equipment is drawn with copies of those render types whose pipelines
 * sample the overlay; everything else about them stays vanilla. The copied pipelines come from vanilla's own entity
 * pipeline builder, with only the overlay switched on, and are compiled on first use like vanilla's.
 */
public final class HitEffectRenderTypes {
	/** The vanilla pipeline variants used by equipment layers that ignore the overlay. */
	private static final List<EntityRenderPipelineVariant> EQUIPMENT_VARIANTS = List.of(
			EntityRenderPipelineVariant.ARMOR_CUTOUT_NO_CULL,
			EntityRenderPipelineVariant.ARMOR_CUTOUT_NO_CULL_GLINT,
			EntityRenderPipelineVariant.ARMOR_DECAL_CUTOUT_NO_CULL,
			EntityRenderPipelineVariant.WOLF_ARMOR_CRACKS);

	private static final String OVERLAY_SUFFIX = "_overlay";

	/** Maps each equipment pipeline to its overlay-capable copy. */
	private static final Map<RenderPipeline, RenderPipeline> OVERLAY_PIPELINES = EQUIPMENT_VARIANTS.stream()
			.collect(Collectors.toUnmodifiableMap(
					HitEffectRenderTypes::pipeline, variant -> pipeline(withOverlay(variant))));

	private static final Map<RenderType, RenderType> OVERLAY_RENDER_TYPES = new ConcurrentHashMap<>();

	private HitEffectRenderTypes() {
	}

	/**
	 * Returns the overlay-capable variant of an equipment render type, or {@code renderType} itself if its pipeline
	 * already samples the overlay or is not an equipment pipeline.
	 */
	public static RenderType withOverlay(final RenderType renderType) {
		if (!OVERLAY_PIPELINES.containsKey(((RenderTypeAccessor) renderType).hiteffect$getNonOitPipeline())) {
			return renderType;
		}
		return OVERLAY_RENDER_TYPES.computeIfAbsent(renderType, HitEffectRenderTypes::createOverlayRenderType);
	}

	/** The pipeline vanilla builds for {@code variant} outside order-independent transparency. */
	private static RenderPipeline pipeline(final EntityRenderPipelineVariant variant) {
		return RenderPipelines.entity(new RenderPipelines.EntityParameters(variant, null));
	}

	/** A copy of {@code variant} that samples the overlay, under a name of its own. */
	private static EntityRenderPipelineVariant withOverlay(final EntityRenderPipelineVariant variant) {
		return new EntityRenderPipelineVariant(
				HitEffectClient.MOD_ID + "_" + variant.name() + OVERLAY_SUFFIX,
				variant.nonOitColorTargetState(),
				variant.nonOitDepthStencilState(),
				variant.lighting(),
				variant.supportsOit(),
				true,
				variant.hasAlphaCutout(),
				variant.hasBackFaceCulling(),
				variant.hasGlint(),
				variant.isEmissive(),
				variant.applyTextureMatrix(),
				variant.dissolve(),
				variant.additive());
	}

	private static RenderType createOverlayRenderType(final RenderType original) {
		RenderTypeAccessor type = (RenderTypeAccessor) original;
		RenderSetupAccessor setup = (RenderSetupAccessor) (Object) type.hiteffect$getState();
		Function<@Nullable OitStage, @Nullable RenderPipeline> pipelines = setup.hiteffect$getPipelineProvider();
		RenderSetup copy = RenderSetupAccessor.hiteffect$create(
				stage -> {
					RenderPipeline pipeline = pipelines.apply(stage);
					return pipeline == null ? null : OVERLAY_PIPELINES.getOrDefault(pipeline, pipeline);
				},
				setup.hiteffect$getTextures(),
				setup.hiteffect$useLightmap(),
				true,
				setup.hiteffect$getLayeringTransform(),
				setup.hiteffect$getTextureTransform(),
				setup.hiteffect$getOutlineProperty(),
				setup.hiteffect$getOutlineTextureName(),
				setup.hiteffect$affectsCrumbling(),
				setup.hiteffect$sortOnUpload(),
				setup.hiteffect$forceSolidModelPhase());
		return RenderType.create(HitEffectClient.MOD_ID + ":" + type.hiteffect$getName() + OVERLAY_SUFFIX, copy);
	}
}
