/**
 * Immutable snapshot of a single TargetHud particle for the renderer.
 *
 * <h2>Назначение:</h2>
 * <p>Создаётся в {@code TargetHudFeature.onTick()} через {@code TargetHudParticle.snapshot()},
 * потребляется {@code TargetHudHudRenderer} для batch-рендеринга.</p>
 *
 * <h2>Координаты:</h2>
 * <p>x/y и prevX/prevY — относительно origin HUD-элемента (верхний левый угол панели).
 * Renderer применяет tick-интерполяцию: {@code lerp(prevX, x, partialTick)}.</p>
 *
 * <h2>Texture:</h2>
 * <p>{@code null} для типов CUBE, PYRAMID, NETWORK2D — рендерятся как цветной прямоугольник (MVP).</p>
 *
 * @param x           текущая X-позиция (relative to HUD origin)
 * @param y           текущая Y-позиция
 * @param prevX       предыдущая X (для lerp-интерполяции)
 * @param prevY       предыдущая Y
 * @param rotation    текущий угол поворота (радианы)
 * @param prevRotation предыдущий угол поворота
 * @param alpha       прозрачность [0..1], управляется возрастом частицы
 * @param color       ARGB тинт-цвет частицы (0xFFFFFFFF = без тинта)
 * @param size        размер отображения в пикселях
 * @param texture     Identifier текстуры или {@code null} для цветного прямоугольника
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public record TargetHudParticleState(
    float x,
    float y,
    float prevX,
    float prevY,
    float rotation,
    float prevRotation,
    float alpha,
    int   color,
    float size,
    @Nullable Identifier texture
) {}
