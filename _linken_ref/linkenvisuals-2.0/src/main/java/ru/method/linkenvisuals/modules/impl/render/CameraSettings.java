package ru.method.linkenvisuals.modules.impl.render;

import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.option.Perspective;
import ru.method.linkenvisuals.api.events.impl.EventTick;
import ru.method.linkenvisuals.modules.api.Category;
import ru.method.linkenvisuals.modules.api.Module;
import ru.method.linkenvisuals.modules.settings.impl.BooleanSetting;

/**
 * Плавное переключение вида F5 (перенос smooth-F5 из Kimiko CameraSettings). При переходе в 3-е лицо
 * дистанция камеры плавно выезжает от близкой к полной за ~0.5с. Масштаб применяет CameraMixin к
 * аргументу Camera.clipToSpace(F). Зум камеры не портирован — для этого есть отдельный модуль Zoom.
 */
public class CameraSettings extends Module {

    private static final long F5_MS = 500L;

    private final BooleanSetting smoothF5 = new BooleanSetting("settings.camerasettings.smooth_f5", true);

    private Perspective lastPerspective = Perspective.FIRST_PERSON;
    private long animStart = -1L;

    public CameraSettings() {
        super("CameraSettings", Category.Visuals);
    }

    @EventHandler
    public void onTick(EventTick e) {
        if (mc.options == null) return;
        Perspective p = mc.options.getPerspective();
        if (p != lastPerspective) {
            if (smoothF5.getValue() && p != Perspective.FIRST_PERSON) {
                animStart = System.currentTimeMillis();
            }
            lastPerspective = p;
        }
    }

    /** 1.0 = без эффекта. Пока идёт анимация выезда в 3-е лицо — доля дистанции 0.2→1.0 (ease-out). */
    public float getCameraDistanceScale() {
        if (!isToggle() || !smoothF5.getValue() || animStart < 0L) return 1.0f;
        if (mc.options == null || mc.options.getPerspective() == Perspective.FIRST_PERSON) return 1.0f;
        float t = Math.min(1.0f, (System.currentTimeMillis() - animStart) / (float) F5_MS);
        float eased = 1.0f - (1.0f - t) * (1.0f - t);
        return 0.2f + 0.8f * eased;
    }
}
