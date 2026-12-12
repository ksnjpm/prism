package dev.prism;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/** Top-left info bar: player name, server, FPS and clock. Purely cosmetic. */
public final class PrismHud {
	private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm");

	private static long lastFrame = System.nanoTime();
	private static float smoothFps = 60f;

	private PrismHud() {
	}

	public static void register() {
		HudElementRegistry.attachElementBefore(
				VanillaHudElements.CHAT,
				Identifier.fromNamespaceAndPath(PrismClient.MOD_ID, "info_bar"),
				PrismHud::extract
		);
	}

	private static void extract(GuiGraphicsExtractor g, DeltaTracker tick) {
		// Always update the FPS estimate, even when the bar is hidden.
		long now = System.nanoTime();
		float frameSeconds = (now - lastFrame) / 1_000_000_000f;
		lastFrame = now;
		if (frameSeconds > 0f) {
			smoothFps += (1f / frameSeconds - smoothFps) * 0.05f;
		}

		if (!Config.hudBar) {
			return;
		}

		Minecraft mc = Minecraft.getInstance();
		Font font = mc.font;

		List<String> parts = new ArrayList<>();
		parts.add(mc.getUser().getName());
		if (Config.showServer) {
			parts.add(mc.getCurrentServer() != null ? mc.getCurrentServer().ip : "Singleplayer");
		}
		if (Config.showFps) {
			parts.add(Math.round(smoothFps) + " fps");
		}
		if (Config.showClock) {
			parts.add(LocalTime.now().format(CLOCK));
		}

		final int y = 6;
		final int h = 16;
		int x = 6;

		// Accent square that acts as the "logo" of the bar.
		g.fill(x, y, x + h, y + h, Colors.PANEL);
		g.outline(x + 4, y + 4, 8, 8, Colors.ACCENT);
		x += h + 3;

		for (String part : parts) {
			int w = font.width(part) + 12;
			g.fill(x, y, x + w, y + h, Colors.PANEL);
			g.text(font, part, x + 6, y + 4, Colors.WHITE, true);
			x += w + 3;
		}
	}
}
