package nova;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;

public class Hud {
    public static void render(DrawContext c) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        int y = 6;
        if (Module.WATERMARK.on) y = label(c, "Nova Visuals", y, Draw.ACCENT);
        if (Module.FPS.on) y = label(c, "FPS " + mc.getCurrentFps(), y, Draw.TEXT);
        if (Module.COORDS.on) y = label(c, String.format("XYZ %.0f %.0f %.0f",
                mc.player.getX(), mc.player.getY(), mc.player.getZ()), y, Draw.TEXT);
        if (Module.KEYS.on) {
            key(c, "W", mc.options.forwardKey, 30, y);
            key(c, "A", mc.options.leftKey, 6, y + 24);
            key(c, "S", mc.options.backKey, 30, y + 24);
            key(c, "D", mc.options.rightKey, 54, y + 24);
        }
        if (Module.CROSS.on) {
            int x = c.getScaledWindowWidth() / 2, cy = c.getScaledWindowHeight() / 2;
            c.fill(x - 7, cy, x - 3, cy + 1, Draw.ACCENT);
            c.fill(x + 4, cy, x + 8, cy + 1, Draw.ACCENT);
            c.fill(x, cy - 7, x + 1, cy - 3, Draw.ACCENT);
            c.fill(x, cy + 4, x + 1, cy + 8, Draw.ACCENT);
        }
    }

    private static int label(DrawContext c, String text, int y, int color) {
        var font = MinecraftClient.getInstance().textRenderer;
        Draw.round(c, 6, y, font.getWidth(text) + 12, 16, 5, Draw.BG);
        c.drawTextWithShadow(font, text, 12, y + 4, color);
        return y + 20;
    }

    private static void key(DrawContext c, String name, KeyBinding k, int x, int y) {
        Draw.round(c, x, y, 22, 22, 5, k.isPressed() ? Draw.ACCENT : Draw.BG);
        c.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, name, x + 8, y + 7, Draw.TEXT);
    }
}
