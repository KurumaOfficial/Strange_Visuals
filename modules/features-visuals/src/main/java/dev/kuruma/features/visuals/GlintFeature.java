package dev.kuruma.features.visuals;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.IntSetting;
import java.util.function.Consumer;
import net.minecraft.resources.Identifier;

/**
 * Enchantment glint in a colour of one's own: every glint draws with a white streak texture tinted
 * by the colour, its pattern spread one to five times wider (ADR-0092).
 */
public final class GlintFeature extends Feature {

    /** The white streak texture the glint is drawn with. */
    static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("kuruma", "textures/glint/shine.png");
    /** The spreads 1 to 5, as fractions of the reference's 6.25. */
    private static final float[] SPREADS = {0.16f, 0.24f, 0.32f, 0.42f, 0.5f};

    private final ColorSetting color = settings().color("color", 0xFFFFFFFF);
    private final IntSetting spread = settings().integer("spread", 1, 1, 5);
    private final Consumer<Object> applyListener = value -> apply();
    private Overrides overrides;

    public GlintFeature() {
        super("glint", FeatureCategory.VISUALS);
    }

    /** How much wider the glint pattern is at {@code spread} (1 to 5). */
    static float scale(int spread) {
        return 6.25f * SPREADS[spread - 1];
    }

    /** The look for {@code argb} and {@code spread}: the colour's alpha is not used. */
    static OverrideSlots.GlintLook look(int argb, int spread) {
        return new OverrideSlots.GlintLook(TEXTURE, (argb >> 16 & 0xFF) / 255.0f, (argb >> 8 & 0xFF) / 255.0f,
            (argb & 0xFF) / 255.0f, scale(spread));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        color.addListener(applyListener);
        spread.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        color.removeListener(applyListener);
        spread.removeListener(applyListener);
        if (overrides != null) {
            overrides.clear(OverrideSlots.GLINT);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides != null) {
            overrides.set(OverrideSlots.GLINT, look(color.get(), spread.get()));
        }
    }
}
