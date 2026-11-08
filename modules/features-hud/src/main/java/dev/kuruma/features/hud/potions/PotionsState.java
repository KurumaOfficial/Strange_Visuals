package dev.kuruma.features.hud.potions;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;

/**
 * Mutable Potions state, advanced once per client tick.
 */
final class PotionsState {
    private final List<PotionsRow> rows = new ArrayList<>();

    List<PotionsRow> rows() {
        return rows;
    }

    void tick(Player player, PotionsSettings settings, long nowMs) {
        for (int i = 0; i < rows.size(); i++) {
            rows.get(i).seen(false);
        }

        for (MobEffectInstance effect : player.getActiveEffects()) {
            Holder<MobEffect> type = effect.getEffect();
            PotionsRow row = find(type);
            if (row == null) {
                row = new PotionsRow(type, effect);
                rows.add(row);
            }
            row.instance(effect);
            row.refresh(settings.romanNumerals());
            row.seen(true);
            row.target(true, nowMs);
        }

        for (int i = rows.size() - 1; i >= 0; i--) {
            PotionsRow row = rows.get(i);
            if (!row.seen()) {
                row.target(false, nowMs);
                if (row.value(nowMs) <= 0.01f) {
                    rows.remove(i);
                }
            }
        }
    }

    void reset() {
        rows.clear();
    }

    private PotionsRow find(Holder<MobEffect> type) {
        for (int i = 0; i < rows.size(); i++) {
            PotionsRow row = rows.get(i);
            if (row.effect().equals(type)) {
                return row;
            }
        }
        return null;
    }
}
