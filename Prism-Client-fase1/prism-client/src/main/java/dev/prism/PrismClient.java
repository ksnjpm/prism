package dev.prism;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PrismClient implements ClientModInitializer {
	public static final String MOD_ID = "prismclient";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	/** The "Press to enter" intro is shown once per game launch. */
	public static boolean introShown = false;

	@Override
	public void onInitializeClient() {
		Config.load();
		PrismHud.register();
		LOGGER.info("Prism Client loaded (visual-only).");
	}
}
