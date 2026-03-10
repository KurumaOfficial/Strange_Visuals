package Holo.Project.api.feature;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Хранилище привязанных клавиш для default-методов {@link Feature}.
 *
 * <p>Вынесено из интерфейса, чтобы исключить mutable state в {@code interface}-поле
 * (public static mutable field — нарушение инкапсуляции и ABI-стабильности).
 * Доступ только из методов {@link Feature#getKey()} / {@link Feature#setKey(int)}.</p>
 *
 * <p>Features являются синглтонами, поэтому утечек памяти нет.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
final class FeatureKeyHolder {

    /** Карта {@code Feature → GLFW key code}. -1 означает «нет привязки». */
    static final Map<Feature, Integer> KEYS = new ConcurrentHashMap<>();

    private FeatureKeyHolder() {
        throw new AssertionError("utility class");
    }
}
