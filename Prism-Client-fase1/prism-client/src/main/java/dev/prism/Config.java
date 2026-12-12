package dev.prism;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Tiny properties-based config. Only visual toggles live here. */
public final class Config {
	public static boolean hudBar = true;
	public static boolean showFps = true;
	public static boolean showServer = true;
	public static boolean showClock = true;
	public static boolean menuParticles = true;

	private Config() {
	}

	private static Path file() {
		return FabricLoader.getInstance().getConfigDir().resolve("prismclient.properties");
	}

	public static void load() {
		Path f = file();
		if (!Files.exists(f)) {
			return;
		}
		Properties p = new Properties();
		try (InputStream in = Files.newInputStream(f)) {
			p.load(in);
		} catch (IOException e) {
			PrismClient.LOGGER.warn("Could not read config", e);
			return;
		}
		hudBar = Boolean.parseBoolean(p.getProperty("hudBar", "true"));
		showFps = Boolean.parseBoolean(p.getProperty("showFps", "true"));
		showServer = Boolean.parseBoolean(p.getProperty("showServer", "true"));
		showClock = Boolean.parseBoolean(p.getProperty("showClock", "true"));
		menuParticles = Boolean.parseBoolean(p.getProperty("menuParticles", "true"));
	}

	public static void save() {
		Properties p = new Properties();
		p.setProperty("hudBar", Boolean.toString(hudBar));
		p.setProperty("showFps", Boolean.toString(showFps));
		p.setProperty("showServer", Boolean.toString(showServer));
		p.setProperty("showClock", Boolean.toString(showClock));
		p.setProperty("menuParticles", Boolean.toString(menuParticles));
		try (OutputStream out = Files.newOutputStream(file())) {
			p.store(out, "Prism Client");
		} catch (IOException e) {
			PrismClient.LOGGER.warn("Could not save config", e);
		}
	}
}
