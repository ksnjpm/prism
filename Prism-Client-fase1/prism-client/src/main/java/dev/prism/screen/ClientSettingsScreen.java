package dev.prism.screen;

import dev.prism.Colors;
import dev.prism.Config;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

/** Simple settings page with toggles for the visual features. */
public class ClientSettingsScreen extends Screen {
	private final Screen parent;

	public ClientSettingsScreen(Screen parent) {
		super(Component.literal("Client"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		int w = 200;
		int x = this.width / 2 - w / 2;
		int y = this.height / 2 - 70;

		toggle(x, y, w, "HUD info bar", () -> Config.hudBar, v -> Config.hudBar = v);
		toggle(x, y + 24, w, "Show FPS", () -> Config.showFps, v -> Config.showFps = v);
		toggle(x, y + 48, w, "Show server", () -> Config.showServer, v -> Config.showServer = v);
		toggle(x, y + 72, w, "Show clock", () -> Config.showClock, v -> Config.showClock = v);
		toggle(x, y + 96, w, "Menu particles", () -> Config.menuParticles, v -> Config.menuParticles = v);

		this.addRenderableWidget(Button.builder(Component.literal("Done"), b -> this.onClose())
				.bounds(x, y + 132, w, 20)
				.build());
	}

	private void toggle(int x, int y, int w, String label, BooleanSupplier getter, Consumer<Boolean> setter) {
		this.addRenderableWidget(Button.builder(text(label, getter.getAsBoolean()), b -> {
			boolean next = !getter.getAsBoolean();
			setter.accept(next);
			b.setMessage(text(label, next));
			Config.save();
		}).bounds(x, y, w, 20).build());
	}

	private static Component text(String label, boolean on) {
		return Component.literal(label + ": " + (on ? "ON" : "OFF"));
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
		super.extractRenderState(g, mouseX, mouseY, delta);
		int tw = this.font.width("Client settings");
		g.text(this.font, "Client settings", this.width / 2 - tw / 2, this.height / 2 - 96, Colors.WHITE, true);
	}

	@Override
	public void onClose() {
		this.minecraft.setScreen(this.parent);
	}
}
