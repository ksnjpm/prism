package dev.prism.screen;

import dev.prism.Colors;
import dev.prism.Config;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/** Replacement title screen: animated background and a clean text menu on the left. */
public class PrismMenuScreen extends Screen {
	private record Entry(String label, Runnable action) {
	}

	private final List<Entry> entries = new ArrayList<>();
	private final float openedAt = Anim.time();

	private static final int ENTRY_W = 150;
	private static final int ENTRY_H = 18;
	private static final int ENTRY_GAP = 6;

	public PrismMenuScreen() {
		super(Component.literal("Prism Client"));
	}

	private int menuX() {
		return Math.max(24, this.width / 9);
	}

	private int menuY() {
		int total = this.entries.size() * (ENTRY_H + ENTRY_GAP);
		return this.height / 2 - total / 2 + 24;
	}

	@Override
	protected void init() {
		this.entries.clear();
		this.entries.add(new Entry("Singleplayer", () -> this.minecraft.setScreen(new SelectWorldScreen(this))));
		this.entries.add(new Entry("Multiplayer", () -> this.minecraft.setScreen(new JoinMultiplayerScreen(this))));
		this.entries.add(new Entry("Minecraft Settings", () -> this.minecraft.setScreen(new OptionsScreen(this, this.minecraft.options, false)))));
		this.entries.add(new Entry("Client", () -> this.minecraft.setScreen(new ClientSettingsScreen(this))));
		this.entries.add(new Entry("Quit Game", () -> this.minecraft.stop()));

		// One invisible button per entry for click handling; we draw the text ourselves.
		int x = menuX();
		int y = menuY();
		for (Entry entry : this.entries) {
			Button b = Button.builder(Component.literal(entry.label()), btn -> entry.action().run())
					.bounds(x, y, ENTRY_W, ENTRY_H)
					.build();
			b.setAlpha(0f);
			this.addRenderableWidget(b);
			y += ENTRY_H + ENTRY_GAP;
		}
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
		// Vanilla draws the background and our (invisible) buttons first; we cover it fully afterwards.
		super.extractRenderState(g, mouseX, mouseY, delta);

		Anim.background(g, this.width, this.height);
		if (Config.menuParticles) {
			Anim.particles(g, this.width, this.height);
		}

		float t = Anim.time() - openedAt;
		float ease = 1f - (float) Math.pow(1f - Math.min(1f, t / 0.7f), 3);
		float alpha = ease;
		int slide = (int) ((1f - ease) * 24f);

		int x = menuX();
		int y = menuY();

		// Logo + title above the menu.
		Anim.logo(g, x + 14, y - 44, 11, alpha);
		g.pose().pushMatrix();
		g.pose().translate(x + 34 - slide, y - 52);
		g.pose().scale(1.6f, 1.6f);
		g.text(this.font, "Prism Client", 0, 0, Colors.withAlpha(Colors.WHITE, alpha), true);
		g.pose().popMatrix();

		for (int i = 0; i < this.entries.size(); i++) {
			int ey = y + i * (ENTRY_H + ENTRY_GAP);
			int ex = x - slide;
			boolean hovered = mouseX >= x && mouseX < x + ENTRY_W && mouseY >= ey && mouseY < ey + ENTRY_H;

			if (hovered) {
				g.fill(x - 6, ey, x - 4, ey + ENTRY_H, Colors.withAlpha(Colors.ACCENT, alpha));
				g.fill(x - 4, ey, x + ENTRY_W, ey + ENTRY_H, Colors.withAlpha(0xFFFFFFFF, 0.06f * alpha));
			}
			int color = hovered ? Colors.ACCENT : Colors.WHITE;
			int textX = ex + (hovered ? 4 : 0);
			g.text(this.font, this.entries.get(i).label(), textX, ey + 5, Colors.withAlpha(color, alpha), true);
		}

		g.text(this.font, "Minecraft 26.1.2  -  visual only", 6, this.height - 12, Colors.withAlpha(Colors.DIM, 0.8f * alpha), false);
	}
}
