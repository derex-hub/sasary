package nova;

import java.util.List;

/** Одна функция в меню: название, категория, включена ли. */
public class Module {
    public final String name, category;
    public boolean on;

    Module(String name, String category, boolean on) {
        this.name = name; this.category = category; this.on = on;
    }

    public static final Module WATERMARK = new Module("Водяной знак", "HUD", true);
    public static final Module FPS = new Module("FPS", "HUD", true);
    public static final Module COORDS = new Module("Координаты", "HUD", true);
    public static final Module KEYS = new Module("Клавиши WASD", "HUD", false);
    public static final Module CROSS = new Module("Прицел", "Визуалы", false);

    // Модули без функций (new Module) - заготовки на будущее
    public static final List<Module> ALL = List.of(
        WATERMARK, FPS, COORDS, KEYS, CROSS,
        new Module("Частицы", "Визуалы", false),
        new Module("Китайская шляпа", "Визуалы", false),
        new Module("Подсветка блока", "Визуалы", false),
        new Module("Своё небо", "Мир", false),
        new Module("Время суток", "Мир", false));
}
