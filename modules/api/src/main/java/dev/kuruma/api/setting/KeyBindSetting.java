package dev.kuruma.api.setting;

/**
 * GLFW key-code setting used for menu and fake-input keybinds.
 */
final class KeyBindSetting extends AbstractSetting<Integer> {
    static final int UNKNOWN = -1;
    static final int MAX_KEY = 348;

    KeyBindSetting(String id, int defaultKey) {
        super(id, SettingType.KEYBIND, Integer.class, defaultKey);
    }

    @Override
    protected Integer validate(Integer candidate) {
        return Math.max(UNKNOWN, Math.min(MAX_KEY, candidate));
    }
}
