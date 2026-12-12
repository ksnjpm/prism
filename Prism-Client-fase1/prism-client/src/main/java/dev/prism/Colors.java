package dev.prism;

public final class Colors {
	public static final int WHITE = 0xFFFFFFFF;
	public static final int ACCENT = 0xFF8AB4FF;
	public static final int DIM = 0xFF9AA0AC;
	public static final int PANEL = 0xA0101018;

	private Colors() {
	}

	public static int argb(int a, int r, int g, int b) {
		return (a & 255) << 24 | (r & 255) << 16 | (g & 255) << 8 | (b & 255);
	}

	/** Same colour with a new alpha (0..1). */
	public static int withAlpha(int color, float alpha) {
		int a = Math.max(0, Math.min(255, (int) (alpha * 255f)));
		return (a << 24) | (color & 0x00FFFFFF);
	}
}
