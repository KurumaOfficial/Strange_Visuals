/**
 * Провайдер фич для Part 3.
 *
 * <p>Текущие фичи (10/10):</p>
 * <ul>
 *   <li>F040 HitBubbles        — 3D-пузыри при ударе</li>
 *   <li>F041 HitParticles      — 3D-частицы при ударе</li>
 *   <li>F042 TotemParticles    — 3D-частицы при срабатывании тотема</li>
 *   <li>F039 AmbientParticles  — окружающие 3D-частицы вокруг игрока</li>
 *   <li>F014 Notifications     — всплывающие уведомления</li>
 *   <li>F017 Scoreboard        — кастомный скорборд</li>
 *   <li>F018 TargetHud         — HUD цели (HP, обмундования, частицы)</li>
 *   <li>F007 BossBars          — кастомные boss barсы</li>
 *   <li>F022 ItemOverlay       — оверлей предметов (прочность/стак/кулдаун)</li>
 *   <li>F025 TotemPop          — кастомная анимация тотема бессмертия (размер/прозрачность)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part3;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class Part3FeatureProvider implements FeatureProvider {

    @Override
    @NotNull
    public List<Feature> provideFeatures() {
        return List.of(
            new HitBubblesFeature(),          // F040 — HitBubbles        (PARTICLES/OTHER)
            new HitParticlesFeature(),        // F041 — HitParticles      (PARTICLES/OTHER)
            new TotemParticlesFeature(),      // F042 — TotemParticles    (PARTICLES/OTHER)
            new AmbientParticlesFeature(),    // F039 — AmbientParticles  (PARTICLES/OTHER)
            new NotificationsFeature(),       // F014 — Notifications     (HUD Draggable)
            new ScoreboardFeature(),          // F017 — Scoreboard        (HUD Draggable)
            new TargetHudFeature(),           // F018 — TargetHud         (HUD Draggable)
            new BossBarsFeature(),            // F007 — BossBars          (HUD Draggable)
            new ItemOverlayFeature(),         // F022 — ItemOverlay       (HUD Static)
            new TotemPopFeature()             // F025 — TotemPop          (HUD Static) — лимит 10/10
        );
    }
}
