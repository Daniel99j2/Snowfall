package com.daniel99j.snowfall.mixin;

import com.daniel99j.snowfall.Snowfall;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.storage.ServerLevelData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ServerLevel.class)
public abstract class BlizzardSnowMixin {
	@Shadow
	@Final
	private ServerLevelData serverLevelData;

	@WrapOperation(method = "tickChunk", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/GameRules;getInt(Lnet/minecraft/world/level/GameRules$Key;)I"))
	private int makeSnowTall(GameRules instance, GameRules.Key<GameRules.IntegerValue> key, Operation<Integer> original) {
		if(key.getId().equals(GameRules.RULE_SNOW_ACCUMULATION_HEIGHT.getId()) && this.serverLevelData.isThundering()) return instance.getInt(Snowfall.BLIZZARD_SNOW_LAYERS);
		return original.call(instance, key);
	}
}