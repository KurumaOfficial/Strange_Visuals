package ru.method.linkenvisuals.modules.impl.render;


import ru.method.linkenvisuals.modules.api.Category;
import ru.method.linkenvisuals.modules.api.Module;
import ru.method.linkenvisuals.modules.settings.impl.BooleanSetting;
import ru.method.linkenvisuals.modules.settings.impl.NumberSetting;

import java.util.function.Supplier;


public class ViewModel extends Module {

    /** «Анимированное» — портированный Punchy (анимации от первого лица); гейтит весь его пайплайн. */
    private final BooleanSetting punchMode = new BooleanSetting("settings.viewmodel.punch_mode", false);

    // Ручные офсеты/масштабы вьюмодели несовместимы с анимированным режимом (панчи сам управляет
    // рукой) — при включённом «Анимированное» прячем их из GUI.
    private final Supplier<Boolean> manual = () -> !punchMode.getValue();

    public NumberSetting mainX = new NumberSetting("settings.viewmodel.main_x", 0f, -2f, 2f, 0.05f, manual);
    public NumberSetting mainY = new NumberSetting("settings.viewmodel.main_y", 0f, -2f, 2f, 0.05f, manual);
    public NumberSetting mainZ = new NumberSetting("settings.viewmodel.main_z", 0f, -2f, 2f, 0.05f, manual);
    public NumberSetting mainScaleX = new NumberSetting("settings.viewmodel.main_scale_x", 1f, 0f, 3f, 0.05f, manual);
    public NumberSetting mainScaleY = new NumberSetting("settings.viewmodel.main_scale_y", 1f, 0f, 3f, 0.05f, manual);
    public NumberSetting mainScaleZ = new NumberSetting("settings.viewmodel.main_scale_z", 1f, 0f, 3f, 0.05f, manual);
    public NumberSetting offX = new NumberSetting("settings.viewmodel.off_x", 0f, -2f, 2f, 0.05f, manual);
    public NumberSetting offY = new NumberSetting("settings.viewmodel.off_y", 0f, -2f, 2f, 0.05f, manual);
    public NumberSetting offZ = new NumberSetting("settings.viewmodel.off_z", 0f, -2f, 2f, 0.05f, manual);
    public NumberSetting offScaleX = new NumberSetting("settings.viewmodel.off_scale_x", 1f, 0f, 3f, 0.05f, manual);
    public NumberSetting offScaleY = new NumberSetting("settings.viewmodel.off_scale_y", 1f, 0f, 3f, 0.05f, manual);
    public NumberSetting offScaleZ = new NumberSetting("settings.viewmodel.off_scale_z", 1f, 0f, 3f, 0.05f, manual);

    public ViewModel() {
        super("ViewModel", Category.Visuals);
    }

    public boolean isPunchModeEnabled() {
        return punchMode.getValue();
    }
}
