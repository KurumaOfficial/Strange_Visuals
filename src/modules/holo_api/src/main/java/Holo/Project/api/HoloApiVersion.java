package Holo.Project.api;

/**
 * Информация о версии Holo API.
 *
 * <p>Используется для проверки совместимости модулей:</p>
 * <ul>
 *   <li>Модули проверяют API версию при загрузке</li>
 *   <li>Несовместимые модули не загружаются</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public final class HoloApiVersion {

    /** Текущая версия API */
    public static final String VERSION = "4.0.0";

    /** Минимальная совместимая версия */
    public static final String COMPATIBLE_MIN = "4.0.0";

    /** Major версия */
    public static final int MAJOR = 4;

    /** Minor версия */
    public static final int MINOR = 0;

    /** Patch версия */
    public static final int PATCH = 0;

    private HoloApiVersion() {
        throw new AssertionError("No instances");
    }

    /**
     * Проверяет совместимость версии модуля с текущим API.
     *
     * @param moduleApiVersion версия API, для которой написан модуль
     * @return true если версии совместимы
     */
    public static boolean isCompatible(String moduleApiVersion) {
        if (moduleApiVersion == null || moduleApiVersion.isBlank()) {
            return false;
        }

        try {
            String[] parts = moduleApiVersion.split("\\.");
            if (parts.length < 2) {
                return false;
            }

            int moduleMajor = Integer.parseInt(parts[0]);
            int moduleMinor = Integer.parseInt(parts[1]);

            // Major версия должна совпадать
            // Minor версия модуля не должна быть выше текущей
            return moduleMajor == MAJOR && moduleMinor <= MINOR;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
