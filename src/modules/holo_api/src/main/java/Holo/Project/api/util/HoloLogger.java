package Holo.Project.api.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Логгер для Holo Visuals.
 *
 * <p>Обёртка над SLF4J с поддержкой:</p>
 * <ul>
 *   <li>Уровни логирования (ERROR, WARN, INFO, DEBUG, TRACE)</li>
 *   <li>Форматирование сообщений с {}</li>
 *   <li>Включение/выключение DEBUG через конфиг</li>
 * </ul>
 *
 * <h2>Использование:</h2>
 * <pre>{@code
 * HoloLogger.info("Feature {} enabled", featureId);
 * HoloLogger.error("Failed to load config", exception);
 * HoloLogger.debug("Processing {} items", count);  // только если debugEnabled
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public final class HoloLogger {

    private static final Logger LOGGER = LoggerFactory.getLogger("Holo");
    private static volatile boolean debugEnabled = false;

    private HoloLogger() {
        throw new AssertionError("No instances");
    }

    /**
     * Устанавливает флаг debug логирования.
     *
     * @param enabled true для включения
     */
    public static void setDebugEnabled(boolean enabled) {
        debugEnabled = enabled;
    }

    /**
     * Проверяет, включён ли debug режим.
     *
     * @return true если включён
     */
    public static boolean isDebugEnabled() {
        return debugEnabled;
    }

    /**
     * Логирует ошибку.
     *
     * @param message сообщение
     * @param args аргументы
     */
    public static void error(String message, Object... args) {
        LOGGER.error(format(message, args));
    }

    /**
     * Логирует ошибку с исключением.
     *
     * @param message сообщение
     * @param throwable исключение
     */
    public static void error(String message, Throwable throwable) {
        LOGGER.error(message, throwable);
    }

    /**
     * Логирует предупреждение.
     *
     * @param message сообщение
     * @param args аргументы
     */
    public static void warn(String message, Object... args) {
        LOGGER.warn(format(message, args));
    }

    /**
     * Логирует информацию.
     *
     * @param message сообщение
     * @param args аргументы
     */
    public static void info(String message, Object... args) {
        LOGGER.info(format(message, args));
    }

    /**
     * Логирует debug сообщение (только если debugEnabled=true).
     *
     * @param message сообщение
     * @param args аргументы
     */
    public static void debug(String message, Object... args) {
        if (debugEnabled) {
            LOGGER.info("[DEBUG] " + format(message, args));
        }
    }

    /**
     * Логирует debug сообщение с исключением (только если debugEnabled=true).
     *
     * @param message сообщение
     * @param throwable исключение
     */
    public static void debug(String message, Throwable throwable) {
        if (debugEnabled) {
            LOGGER.info("[DEBUG] " + message, throwable);
        }
    }

    /**
     * Логирует trace сообщение (только если debugEnabled=true).
     *
     * @param message сообщение
     * @param args аргументы
     */
    public static void trace(String message, Object... args) {
        if (debugEnabled) {
            LOGGER.info("[TRACE] " + format(message, args));
        }
    }

    /**
     * Форматирует сообщение, заменяя {} на аргументы.
     *
     * @param message шаблон
     * @param args аргументы
     * @return отформатированное сообщение
     */
    private static String format(String message, Object... args) {
        if (args == null || args.length == 0) {
            return message;
        }

        StringBuilder sb = new StringBuilder(message.length() + args.length * 16);
        int argIndex = 0;
        int lastIndex = 0;

        for (int i = 0; i < message.length() - 1; i++) {
            if (message.charAt(i) == '{' && message.charAt(i + 1) == '}') {
                sb.append(message, lastIndex, i);
                if (argIndex < args.length) {
                    sb.append(args[argIndex++]);
                } else {
                    sb.append("{}");
                }
                lastIndex = i + 2;
                i++; // skip '}'
            }
        }

        sb.append(message, lastIndex, message.length());
        return sb.toString();
    }
}
