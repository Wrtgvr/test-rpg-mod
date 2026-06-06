package net.wrtgvr.testrpgmod;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestRPGMod implements ModInitializer {
	public static final String MOD_ID = "test-rpg-mod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("TestRPGMod init - thanks for playing :D");
	}
}