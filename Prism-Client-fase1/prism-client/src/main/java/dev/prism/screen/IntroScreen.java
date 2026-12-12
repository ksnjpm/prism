package dev.prism.screen;

import dev.prism.Colors;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Black intro with the spinning logo. Click anywhere to enter the main menu. */
public class IntroScreen extends Screen {
	private final float openedAt = Anim.time();

	public IntroScreen() {
		super(Component.literal("Prism Client"));
	}

	@Override
	protected void init() {
		// Invisible full-screen button: any click enters the menu.
		Button enter = Button.builder(Component.empty(), b -> this.minecraft.setScreen(new PrismMenuScreen()))
				.bounds(0, 0, this.width, this.height)
				.build();
		enter.setAlpha(0f);
		this.addRenderableWidget(enter);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
		super.extractRenderState(g, mouseX, mouseY, delta);

		float t = Anim.time() - openedAt;
		float fade = Math.min(1f, t / 1.2f);

		Anim.background(g, this.width, this.height);
		Anim.particles(g, this.width, this.height);

		float cx = this.width / 2f;
		float cy = this.height / 2f - 20;
		Anim.logo(g, cx, cy, 26, fade);

		String title = "PRISM CLIENT";
		int tw = this.font.width(title);
		g.text(this.font, title, (int) (cx - tw / 2f), (int) (cy + 44), Colors.withAlpha(Colors.WHITE, fade), true);

		String hint = "Click to enter";
		float pulse = 0.4f + 0.4f * (float) Math.sin(Anim.time() * 2.2f);
		int hw = this.font.width(hint);
		g.text(this.font, hint, (int) (cx - hw / 2f), (int) (cy + 60), Colors.withAlpha(Colors.DIM, fade * (0.5f + pulse)), false);
	}
}
