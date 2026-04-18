package com.daniel99j.snowfall;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
import net.minecraft.world.level.GameRules;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Snowfall implements ModInitializer {
	public static final String MOD_ID = "Snowfall";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final GameRules.Key<GameRules.IntegerValue> BLIZZARD_SNOW_LAYERS =
			GameRuleRegistry.register("blizzardSnowLayers", GameRules.Category.MOBS, GameRuleFactory.createIntRule(16));

	@Override
	public void onInitialize() {
		LOGGER.info("Let it snow, let it snow, let it snoooooow!");
	}
}