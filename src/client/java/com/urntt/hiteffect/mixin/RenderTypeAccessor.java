package com.urntt.hiteffect.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes the setup, pipeline and name of a {@link RenderType}, so that it can be duplicated with other pipelines.
 */
@Mixin(RenderType.class)
public interface RenderTypeAccessor {
	@Accessor("state")
	RenderSetup hiteffect$getState();

	@Accessor("nonOitPipeline")
	RenderPipeline hiteffect$getNonOitPipeline();

	@Accessor("name")
	String hiteffect$getName();
}
