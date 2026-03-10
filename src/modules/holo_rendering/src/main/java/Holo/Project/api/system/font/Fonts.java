package Holo.Project.api.system.font;

import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.Font;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Реестр кастомных шрифтов (порт из оригинального Holo_Visuals).
 *
 * <p>Используется для 1:1 визуала GUI Theme 1 (INTER_BOLD по умолчанию).</p>
 */
public final class Fonts {

    private static final Logger LOGGER = LoggerFactory.getLogger("HoloFonts");

    /**
     * Namespace модуля, в котором хранятся файлы шрифтов.
     *
     * <p>Шрифты расположены в ресурсах {@code holo_rendering} —
     * {@code assets/holo_rendering/fonts/}.</p>
     */
    private static final String FONT_NAMESPACE = "holo_rendering";

    private static final Map<FontKey, FontRenderer> fontCache = new HashMap<>();

    /**
     * Загружает шрифт из ресурсов модов.
     */
    @NotNull
    public static FontRenderer create(float size, @NotNull String name) {
        try (InputStream inputStream = openFontStream(name)) {
            if (inputStream == null) {
                throw new IllegalStateException("Font resource not found: " + name);
            }
            Font font = Font.createFont(Font.TRUETYPE_FONT, Objects.requireNonNull(inputStream))
                .deriveFont(Font.PLAIN, size / 2.0F);
            return new FontRenderer(font, size / 2.0F);
        } catch (Exception e) {
            LOGGER.error("Failed to load font '{}'", name, e);
            throw new RuntimeException("Failed to load font: " + name, e);
        }
    }

    /**
     * Инициализирует кэш шрифтов (4..32) для всех типов.
     */
    public static void init() {
        for (Type type : Type.values()) {
            for (int size = 4; size <= 32; size++) {
                fontCache.put(new FontKey(size, type), create(size, type.typeName));
            }
        }
    }

    /**
     * Возвращает шрифт INTER_BOLD заданного размера.
     */
    @NotNull
    public static FontRenderer getSize(int size) {
        return getSize(size, Type.INTER_BOLD);
    }

    /**
     * Возвращает шрифт указанного типа и размера.
     */
    @NotNull
    public static FontRenderer getSize(int size, @NotNull Type type) {
        return fontCache.computeIfAbsent(new FontKey(size, type), key -> create(size, type.typeName));
    }

    private static InputStream openFontStream(@NotNull String name) {
        String basePath = "assets/" + FONT_NAMESPACE + "/fonts/" + name;
        ClassLoader loader = Fonts.class.getClassLoader();
        InputStream otf = loader.getResourceAsStream(basePath + ".otf");
        if (otf != null) {
            return otf;
        }
        return loader.getResourceAsStream(basePath + ".ttf");
    }

    private record FontKey(int size, Type type) {
    }

    public enum Type {
        SF_DEFAULT("sfpromedium"),
        SF_BOLD("sfprosemibold"),
        INTER_DEFAULT("inter"),
        INTER_BOLD("inter_bold"),
        ICO("ico"),
        JET_DEFAULT("jetbrains_mono"),
        JET_BOLD("jetbrains_mono_bold");

        private final String typeName;

        Type(String typeName) {
            this.typeName = typeName;
        }

        public String getTypeName() {
            return typeName;
        }
    }

    private Fonts() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
