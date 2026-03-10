/**
 * Конфигурация Holo Core.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.config;

import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class HoloConfig {

    private static final String CONFIG_FILE = "holo/config.properties";

    private boolean testMode = false;
    private boolean debugLogging = false;

    public HoloConfig() {
        load();
    }

    /**
     * Включён ли TestMode (диагностика в GUI).
     *
     * @return true если включён
     */
    public boolean isTestMode() {
        return testMode;
    }

    /**
     * Устанавливает TestMode.
     *
     * @param testMode новое значение
     */
    public void setTestMode(boolean testMode) {
        this.testMode = testMode;
    }

    /**
     * Включено ли debug логирование.
     *
     * @return true если включено
     */
    public boolean isDebugLogging() {
        return debugLogging;
    }

    /**
     * Устанавливает debug логирование.
     *
     * @param debugLogging новое значение
     */
    public void setDebugLogging(boolean debugLogging) {
        this.debugLogging = debugLogging;
        HoloLogger.setDebugEnabled(debugLogging);
    }

    /**
     * Загружает конфиг из файла.
     */
    public void load() {
        Path configPath = getConfigPath();

        if (!Files.exists(configPath)) {
            HoloLogger.debug("Config file not found, using defaults");
            return;
        }

        try (InputStream is = Files.newInputStream(configPath)) {
            Properties props = new Properties();
            props.load(is);

            testMode = Boolean.parseBoolean(props.getProperty("testMode", "false"));
            debugLogging = Boolean.parseBoolean(props.getProperty("debugLogging", "false"));

            HoloLogger.setDebugEnabled(debugLogging);
            HoloLogger.debug("Config loaded from {}", configPath);
        } catch (IOException e) {
            HoloLogger.error("Failed to load config: {}", e.getMessage());
        }
    }

    /**
     * Сохраняет конфиг в файл.
     */
    public void save() {
        Path configPath = getConfigPath();

        try {
            Files.createDirectories(configPath.getParent());

            Properties props = new Properties();
            props.setProperty("testMode", String.valueOf(testMode));
            props.setProperty("debugLogging", String.valueOf(debugLogging));

            try (OutputStream os = Files.newOutputStream(configPath)) {
                props.store(os, "Holo Visuals Configuration");
            }

            HoloLogger.debug("Config saved to {}", configPath);
        } catch (IOException e) {
            HoloLogger.error("Failed to save config: {}", e.getMessage());
        }
    }

    @NotNull
    private Path getConfigPath() {
        return Path.of(System.getProperty("user.dir"), "config", CONFIG_FILE);
    }
}
