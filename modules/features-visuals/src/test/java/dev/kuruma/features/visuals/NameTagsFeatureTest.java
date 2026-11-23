package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import org.junit.jupiter.api.Test;

final class NameTagsFeatureTest {

    @Test
    void ownLabelIsOffByDefaultAndFollowsTheSetting() {
        var feature = new NameTagsFeature();
        var self = (BooleanSetting) feature.setting("showself").orElseThrow();

        assertFalse(feature.showSelf());
        self.set(true);
        assertTrue(feature.showSelf());
        self.set(false);
        assertFalse(feature.showSelf());
    }
}
