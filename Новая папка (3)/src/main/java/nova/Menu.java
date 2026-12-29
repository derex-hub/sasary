package nova;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class Menu extends Screen {
    private static final String[] CATEGORIES = {"Визуалы", "HUD", "Мир"};
    private static String selected = "HUD";
    private static final int W = 340, H = 200;

    public Menu() { super(Text.literal("Nova")); }

    @Override
    public void render(DrawContext c, int mx, int my, float delta) {
        int x = (width - W) / 2, y = (height - H) / 2;
        c.fill(0, 0, width, height, 0x88000000);
        Draw.round(c, x, y, W, H, 8, Draw.BG);
        c.drawTextWithShadow(textRenderer, "NOVA", x + 16, y + 14, Draw.ACCENT);
        c.drawTextWithShadow(textRenderer, "visuals", x + 16, y + 25, Draw.DIM);

        for (int i = 0; i < CATEGORIES.length; i++) {
            int cy = y + 48 + i * 24;
            boolean active = CATEGORIES[i].equals(selected);
            if (active) Draw.round(c, x + 8, cy, 74, 20, 5, Draw.ACCENT);
            c.drawTextWithShadow(textRenderer, CATEGORIES[i], x + 16, cy + 6, active ? Draw.TEXT : Draw.DIM);
        }

        int i = 0;
        for (Module m : Module.ALL) {
            if (!m.category.equals(selected)) continue;
            int cx = cardX(i), cy = cardY(i);
            boolean hover = inside(mx, my, cx, cy, 116, 34);
            Draw.round(c, cx, cy, 116, 34, 6, hover ? 0xFF25264A : Draw.CARD);
            c.drawTextWithShadow(textRenderer, m.name, cx + 8, cy + 7, m.on ? Draw.TEXT : Draw.DIM);
            // переключатель
            Draw.round(c, cx + 8, cy + 20, 20, 8, 4, m.on ? Draw.ACCENT : 0xFF3A3B5C);
            Draw.round(c, cx + (m.on ? 21 : 9), cy + 21, 6, 6, 3, Draw.TEXT);
            i++;
        }
        c.drawTextWithShadow(textRenderer, "Esc - закрыть", x + 16, y + H - 16, Draw.DIM);
    }

    private int cardX(int i) { return (width - W) / 2 + 92 + (i % 2) * 122; }
    private int cardY(int i) { return (height - H) / 2 + 14 + (i / 2) * 40; }

    private static boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        int x = (width - W) / 2, y = (height - H) / 2;
        for (int i = 0; i < CATEGORIES.length; i++) {
            if (inside(mx, my, x + 8, y + 48 + i * 24, 74, 20)) { selected = CATEGORIES[i]; return true; }
        }
        int i = 0;
        for (Module m : Module.ALL) {
            if (!m.category.equals(selected)) continue;
            if (inside(mx, my, cardX(i), cardY(i), 116, 34)) { m.on = !m.on; return true; }
            i++;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean shouldPause() { return false; }
}
