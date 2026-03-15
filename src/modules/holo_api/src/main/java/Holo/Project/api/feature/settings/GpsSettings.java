/**
 * GpsSettings — интерфейс настроек GPS-компаса.
 *
 * <p>Порт оригинала: {@code modules/world/Gps.java}.</p>
 *
 * <h2>Настройки (12 шт., 4 группы):</h2>
 * <ul>
 *   <li>{@code anchorType}         — "Point" | "Crosshair", default="Point"</li>
 *   <li>{@code arrowGroup}:
 *     <ul>
 *       <li>{@code arrowType}      — "Fill" | "Outline", default="Fill"</li>
 *       <li>{@code arrowSize}      — float 16.0 [8..32]</li>
 *       <li>{@code compassRadius}  — float 50.0 [30..100]</li>
 *     </ul>
 *   </li>
 *   <li>{@code markerGroup}:
 *     <ul>
 *       <li>{@code showBeam}       — boolean, default=true</li>
 *       <li>{@code markerSize}     — float 16.0 [8..32]</li>
 *     </ul>
 *   </li>
 *   <li>{@code distanceGroup}:
 *     <ul>
 *       <li>{@code showDistance}   — boolean, default=false</li>
 *       <li>{@code distancePos}    — "Arrow" | "Location Icon"</li>
 *       <li>{@code distanceTextPos}— "Above" | "Follow" | "Bottom" (conditional visibility)</li>
 *       <li>{@code distanceColor}  — ColorSetting 0xFFFFFFFF</li>
 *     </ul>
 *   </li>
 *   <li>{@code autoDeleteGroup}:
 *     <ul>
 *       <li>{@code autoDelete}     — boolean, default=false</li>
 *       <li>{@code autoDeleteDist} — float 5.0 [1..10], visible: autoDelete</li>
 *     </ul>
 *   </li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

public interface GpsSettings {

    /** Включён ли модуль. */
    boolean isEnabled();

    /** Текущая целевая позиция или {@code null}. */
    @Nullable
    BlockPos getTargetPos();

    /**
     * Игнорировать ли Y-координату цели.
     *
     * <p>true — GPS ведёт только по XZ (команда {@code /gps <x> <z>}).</p>
     */
    boolean isIgnoreY();

    /** "Point" | "Crosshair". */
    String getAnchorType();

    /** "Fill" | "Outline". */
    String getArrowType();

    /** Размер стрелки [8..32]. */
    float getArrowSize();

    /** Радиус орбиты в режиме Crosshair [30..100]. */
    float getCompassRadius();

    /** Показывать ли иконку на месте цели. */
    boolean isShowBeam();

    /** Размер иконки цели [8..32]. */
    float getMarkerSize();

    /** Показывать ли дистанцию. */
    boolean isShowDistance();

    /** "Arrow" | "Location Icon". */
    String getDistancePosition();

    /** "Above" | "Follow" | "Bottom". */
    String getDistanceTextPosition();

    /** ARGB цвет текста дистанции (0xFFFFFFFF = белый). */
    int getDistanceColor();

    /** Автоматически сбрасывать цель при достижении. */
    boolean isAutoDelete();

    /** Дистанция для авто-сброса [1..10]. */
    float getAutoDeleteDistance();
}
