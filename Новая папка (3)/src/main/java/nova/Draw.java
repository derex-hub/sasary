package nova;

import net.minecraft.client.gui.DrawContext;

public class Draw {
    public static final int BG = 0xF20F1020, CARD = 0xFF1A1B31, ACCENT = 0xFF8B7CFF,
            TEXT = 0xFFF1F0FF, DIM = 0xFF8785A8;

    /** Прямоугольник со скруглёнными углами. */
    public static void round(DrawContext c, int x, int y, int w, int h, int r, int color) {
        c.fill(x, y + r, x + w, y + h - r, color);
        for (int i = 0; i < r; i++) {
            double dy = r - i - 0.5;
            int in = r - (int) Math.round(Math.sqrt(r * r - dy * dy));
            c.fill(x + in, y + i, x + w - in, y + i + 1, color);
            c.fill(x + in, y + h - i - 1, x + w - in, y + h - i, color);
        }
    }
}
