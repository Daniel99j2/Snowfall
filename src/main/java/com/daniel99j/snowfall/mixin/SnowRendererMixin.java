package com.daniel99j.snowfall.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LevelRenderer.class)
public abstract class SnowRendererMixin {
	@Shadow
	@Final
	private Minecraft minecraft;
	@Unique
    private static final ResourceLocation BLIZZARD_LOCATION = new ResourceLocation("snowfall", "textures/environment/blizzard.png");

	@Unique
	private static final ResourceLocation LIGHT_SNOW_LOCATION = new ResourceLocation("snowfall", "textures/environment/snow_light.png");

	@WrapOperation(method = "renderSnowAndRain", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderTexture(ILnet/minecraft/resources/ResourceLocation;)V"))
	private void editSnowTexture(int unit, ResourceLocation resourceLocation, Operation<Void> original) {
		if(Minecraft.getInstance().level.getThunderLevel(1) > 0) {
			RenderSystem.setShaderTexture(unit, BLIZZARD_LOCATION);
		} else if(Minecraft.getInstance().level.getRainLevel(1) < 1.0F) {
			RenderSystem.setShaderTexture(unit, LIGHT_SNOW_LOCATION);
		} else original.call(unit, resourceLocation);
	}

	@Redirect(method = "renderSnowAndRain", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F"))
	private float makeItAlwaysSnow(ClientLevel instance, float v) {
		return 1;
	}

	@WrapOperation(method = "renderSnowAndRain", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/Biome;hasPrecipitation()Z"))
	private boolean makeItNotAlwaysRain(Biome instance, Operation<Boolean> original) {
		return original.call(instance) && (instance.getBaseTemperature() <= 0.2f || this.minecraft.level.getRainLevel(1) > 0.0F);
	}

	@WrapOperation(method = "renderSnowAndRain", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/Biome;getPrecipitationAt(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/biome/Biome$Precipitation;"))
	private Biome.Precipitation fixEdgeCases(Biome instance, BlockPos blockPos, Operation<Biome.Precipitation> original) { //very punny haha
		if(this.minecraft.level.getRainLevel(1.0F) == 0.0F) return Biome.Precipitation.SNOW;
		return original.call(instance, blockPos);
	}
}