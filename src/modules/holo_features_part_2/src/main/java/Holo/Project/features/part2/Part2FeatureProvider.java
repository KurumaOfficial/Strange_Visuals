/**
 * Провайдер фич для Part 2 — HUD (Draggable) элементы.
 *
 * <p>Содержит HUD-фичи, реализующие {@link Holo.Project.api.hud.HudElement}.
 * Каждая фича регистрируется в {@code HudManagerService} при инициализации.</p>
 *
 * <p>Соответствие оригиналу:
 * {@code DraggableRepository.setup()} → все элементы здесь.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part2;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class Part2FeatureProvider implements FeatureProvider {

    @Override
    @NotNull
    public List<Feature> provideFeatures() {
        // TODO: [SPLIT REQUIRED] Модуль содержит 15 фич — превышает лимит 10.
        // Необходимо перенести 5 фич в holo_features_part_3:
        //   кандидаты: ScoreboardFeature, TargetHudFeature, BossBarsFeature,
        //              ItemOverlayFeature, NotificationsFeature (F014/F017/F018/F022/F007)
        return List.of(
            new ArmorFeature(),
            new PotionsFeature(),
            new WatermarkFeature(),
            new ModulesListFeature(),
            new HotKeysFeature(),
            new HotBarFeature(),
            new CoolDownsFeature(),
            new ConsumableFeature(),
            new PlayerInfoFeature(),   // F015
            new InventoryFeature(),    // F012
            new NotificationsFeature(), // F014
            new ScoreboardFeature(),  // F017
            new TargetHudFeature(),   // F018
            new BossBarsFeature(),    // F007
            new ItemOverlayFeature()  // F022
        );
    }

    @Override
    @NotNull
    public String providerId() {
        return "holo_features_part_2";
    }
}
