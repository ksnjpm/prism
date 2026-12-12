package dev.prism.screen;

import dev.prism.Colors;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.Random;

/** Shared drawing helpers for the animated menu look. */
final class Anim {
	private static final long START = System.nanoTime();
	private static final int PARTICLES = 48;
	private static final float[] PX = new float[PARTICLES];
	private static final float[] PY = new float[PARTICLES];
	private static final float[] PS = new float[PARTICLES];
	private static final float[] PV = new float[PARTICLES];

	static {
		Random r = new Random(1337);
		for (int i = 0; i < PARTICLES; i++) {
			PX[i] = r.nextFloat();
			PY[i] = r.nextFloat();
			PS[i] = 1 + r.nextInt(3);
			PV[i] = 0.01f + r.nextFloat() * 0.03f;
		}
	}

	private Anim() {
	}

	/** Seconds since the game started drawing menus. */
	static float time() {
		return (System.nanoTime() - START) / 1_000_000_000f;
	}

	/** Dark gradient with slowly moving vertical "curtain" stripes. */
	static void background(GuiGraphicsExtractor g, int w, int h) {
		g.fillGradient(0, 0, w, h, 0xFF15161C, 0xFF07070A);
		float t = time();
		for (int x = 0; x < w; x += 4) {
			float wave = 0.5f + 0.5f * (float) Math.sin(x * 0.018f + t * 0.7f);
			float wave2 = 0.5f + 0.5f * (float) Math.sin(x * 0.006f - t * 0.35f);
			float a = 0.02f + 0.07f * wave * wave2;
			g.fill(x, 0, x + 4, h, Colors.withAlpha(0xFFB8C4E0, a));
		}
	}

	/** Small squares drifting upwards. */
	static void particles(GuiGraphicsExtractor g, int w, int h) {
		float t = time();
		for (int i = 0; i < PARTICLES; i++) {
			float y = ((PY[i] - t * PV[i]) % 1f + 1f) % 1f;
			float x = PX[i] + 0.01f * (float) Math.sin(t * 0.5f + i);
			int px = (int) (x * w);
			int py = (int) (y * h);
			int s = (int) PS[i];
			float twinkle = 0.35f + 0.35f * (float) Math.sin(t * 1.5f + i * 1.7f);
			g.fill(px, py, px + s, py + s, Colors.withAlpha(0xFFFFFFFF, twinkle));
		}
	}

	/** The "prism" logo: two counter-rotating outlined squares plus a core. */
	static void logo(GuiGraphicsExtractor g, float cx, float cy, float size, float alpha) {
		float t = time();
		spinSquare(g, cx, cy, size, t * 0.6f, Colors.withAlpha(Colors.WHITE, alpha));
		spinSquare(g, cx, cy, size, -t * 0.6f + (float) Math.PI / 4f, Colors.withAlpha(Colors.ACCENT, alpha));
		int core = Math.max(2, (int) (size * 0.18f));
		spinSquare(g, cx, cy, core, t * 1.4f, Colors.withAlpha(Colors.WHITE, alpha));
	}

	private static void spinSquare(GuiGraphicsExtractor g, float cx, float cy, float half, float angle, int color) {
		g.pose().pushMatrix();
		g.pose().translate(cx, cy);
		g.pose().rotate(angle);
		int s = (int) half;
		g.outline(-s, -s, s * 2, s * 2, color);
		g.pose().popMatrix();
	}
}
