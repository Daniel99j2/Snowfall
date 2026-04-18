package com.daniel99j.snowfall.mixin;

import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.Util;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public abstract class FogMixin {
	@Shadow
	private static long biomeChangedTime;

	@Shadow
	private static float fogRed;

	@Shadow
	private static float fogGreen;

	@Shadow
	private static float fogBlue;

	@Inject(method = "setupColor", at = @At(value = "HEAD"))
	private static void colourFog(Camera camera, float f, ClientLevel clientLevel, int i, float g, CallbackInfo ci) {
		if(Minecraft.getInstance().level.getThunderLevel(1) > 0) {
			fogRed = 0.723f;
			fogGreen = 0.734f;
			fogBlue = 0.785f;
			biomeChangedTime = -1L;
			RenderSystem.clearColor(fogRed, fogGreen, fogBlue, 0.0f);
		}
	}

	@Inject(method = "setupFog", at = @At(value = "HEAD"), cancellable = true)
	private static void makeItFoggy(Camera camera, FogRenderer.FogMode fogMode, float f, boolean bl, float g, CallbackInfo ci) {
		if(Minecraft.getInstance().level.getThunderLevel(1) > 0) {
			ci.cancel();
			RenderSystem.setShaderFogStart(0);
			RenderSystem.setShaderFogEnd(10);
			RenderSystem.setShaderFogShape(FogShape.SPHERE);
		}
	}
}