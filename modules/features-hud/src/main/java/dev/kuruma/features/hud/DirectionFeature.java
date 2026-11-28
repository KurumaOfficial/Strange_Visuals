package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.DirectionView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;

/**
 * Where the player faces, in words and degrees (ADR-0229). The heading is the eighth of the
 * compass the yaw falls in, with the world axis it looks along; "precise" adds the pitch and
 * tenths of a degree, "name" turns the compass word off. Everything shown is what the player's own
 * view already says (the debug screen's facing line).
 */
public final class DirectionFeature extends Feature implements DirectionView {

    /** The eighths of the compass from yaw 0 (south) round to the west, as the game numbers yaw. */
    static final String[] NAME_KEYS = {
        "feature.direction.south", "feature.direction.southwest", "feature.direction.west",
        "feature.direction.northwest", "feature.direction.north", "feature.direction.northeast",
        "feature.direction.east", "feature.direction.southeast"};
    static final String[] AXES = {"+Z", "-X +Z", "-X", "-X -Z", "-Z", "+X -Z", "+X", "+X +Z"};

    private final BooleanSetting precise = settings().bool("precise", false);
    private final BooleanSetting name = settings().bool("name", true);
    private LocalizationService lang;
    private String heading = "";
    private String detail = "";
    private int shownYaw = Integer.MIN_VALUE;
    private int shownPitch = Integer.MIN_VALUE;
    private boolean shownPrecise;
    private String shownLanguage = "";

    public DirectionFeature() {
        super("direction", FeatureCategory.HUD);
    }

    /** The eighth of the compass {@code yaw} falls in: 0 south, then clockwise seen from above. */
    static int sector(float yaw) {
        return Math.floorMod(Math.round(Mth.wrapDegrees(yaw) / 45f), 8);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        lang = services.require(LocalizationService.class);
        services.require(Hud.class).show(HudElements.DIRECTION, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.DIRECTION);
        heading = "";
        detail = "";
        shownYaw = Integer.MIN_VALUE;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        float yaw = Mth.wrapDegrees(player.getYRot());
        float pitch = player.getXRot();
        boolean fine = precise.get();
        // Tenths when precise, whole degrees otherwise: the text is rebuilt only when it would change.
        int yawKey = Math.round(yaw * (fine ? 10 : 1));
        int pitchKey = fine ? Math.round(pitch * 10) : 0;
        String language = lang.language();
        boolean named = name.get();
        if (yawKey == shownYaw && pitchKey == shownPitch && fine == shownPrecise && language.equals(shownLanguage)
            && named == !heading.isEmpty()) {
            return;
        }
        shownYaw = yawKey;
        shownPitch = pitchKey;
        shownPrecise = fine;
        shownLanguage = language;
        int sector = sector(yaw);
        heading = named ? lang.get(NAME_KEYS[sector]) : "";
        detail = fine
            ? String.format(Locale.ROOT, "%.1f, %.1f, %s", yaw, pitch, AXES[sector])
            : yawKey + ", " + AXES[sector];
    }

    @Override
    public String heading() {
        return heading;
    }

    @Override
    public String detail() {
        return detail;
    }
}
