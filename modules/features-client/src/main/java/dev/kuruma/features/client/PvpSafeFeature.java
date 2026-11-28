package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.LerpingBossEvent;

/**
 * PvP Safe (ADR-0173): while the server shows a PvP boss bar, leaving from the pause menu asks
 * first, with the chosen start screen style's question or vanilla's.
 *
 * <p>Style 6's module of that name: the player is "in PvP" while any boss bar's text has "pvp" or
 * "пвп" in any case, or "дуэль". Only what the player sees is read. Departure: that module also
 * blocks the player's own lobby commands in chat; this feature does not touch chat.
 */
public final class PvpSafeFeature extends Feature {

    /** Any letter case, Cyrillic too: the reference's pattern ignored only the case of Latin letters. */
    private static final Pattern PVP = Pattern.compile("(?iu)(?:pvp|пвп)");
    private final BooleanSupplier inPvp = PvpSafeFeature::inPvp;
    private Overrides overrides;

    public PvpSafeFeature() {
        super("pvpsafe", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.LEAVE_GUARD, inPvp);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.LEAVE_GUARD);
            overrides = null;
        }
    }

    /** Whether a boss bar on screen says the player is in PvP. */
    static boolean inPvp() {
        var minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            return false;
        }
        for (LerpingBossEvent bar : minecraft.gui.getBossOverlay().events.values()) {
            if (isPvp(bar.getName().getString())) {
                return true;
            }
        }
        return false;
    }

    /** Whether boss bar text {@code text} marks PvP. */
    static boolean isPvp(String text) {
        return text.toLowerCase(Locale.ROOT).contains("дуэль") || PVP.matcher(text).find();
    }
}
