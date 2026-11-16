package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.NameProtectValue;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.StringSetting;
import java.util.List;
import net.minecraft.client.Minecraft;

/**
 * The reference's NameProtect: the player's name is shown as another text everywhere, in vanilla's
 * texts and the client's own. The reference could hide friends' names too; that waits for the
 * friends list (BACKLOG B-HUD-TAB).
 */
public final class NameProtectFeature extends Feature {

    private final GroupSetting protection = settings().group("protection");
    private final StringSetting name = settings().in(protection).string("name", "Protect", 16);
    private Overrides overrides;
    private NameProtectValue applied;

    public NameProtectFeature() {
        super("nameprotect", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        applied = null;
        update();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        update();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.NAME_PROTECT);
        }
        overrides = null;
        applied = null;
    }

    /** Publishes a new value only when the name or the replacement changed, so the filter keeps its patterns. */
    private void update() {
        String own = Minecraft.getInstance().getUser().getName();
        String replacement = name.value();
        if (applied == null || !applied.replacement().equals(replacement) || !applied.names().getFirst().equals(own)) {
            applied = new NameProtectValue(List.of(own), replacement);
            overrides.set(OverrideSlots.NAME_PROTECT, applied);
        }
    }
}
