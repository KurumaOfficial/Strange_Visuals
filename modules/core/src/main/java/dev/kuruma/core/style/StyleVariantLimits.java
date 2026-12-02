package dev.kuruma.core.style;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.StyleVariants;
import java.util.Collection;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Limits the settings whose options are interface styles (the designs, ADR-0378) to the styles the build offers
 * (ADR-0366). One pass, before the config is read, so a design that is not on offer is neither listed nor taken
 * from a config file or a profile. A build without a restriction does nothing here.
 */
public final class StyleVariantLimits {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/styles");

    private StyleVariantLimits() {
    }

    /** @return how many settings were limited */
    public static int apply(Collection<? extends Feature> features, StylePolicy policy) {
        Objects.requireNonNull(features, "features");
        Objects.requireNonNull(policy, "policy");
        int limited = 0;
        for (Feature feature : features) {
            for (Setting<?> setting : feature.settingList()) {
                if (setting instanceof EnumSetting<?> choice && choice.styleSurface() != null) {
                    StyleFilter filter = filterOf(choice.styleSurface(), policy);
                    if (filter.restricted()) {
                        choice.limitStyles(filter::allowsPalette);
                        limited++;
                        LOGGER.info("The setting '{}' offers only the designs of {}: {}", choice.nameKey(), filter, choice.options());
                    }
                }
            }
        }
        return limited;
    }

    private static StyleFilter filterOf(String surface, StylePolicy policy) {
        return switch (surface) {
            case StyleVariants.GUI -> policy.gui();
            case StyleVariants.HUD -> policy.hud();
            case StyleVariants.START -> policy.start();
            default -> throw new IllegalArgumentException("Unknown style surface '" + surface + "'");
        };
    }
}
