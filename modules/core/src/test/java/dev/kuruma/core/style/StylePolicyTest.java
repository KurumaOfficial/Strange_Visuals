package dev.kuruma.core.style;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.core.module.ModuleSource;
import dev.kuruma.core.module.ModuleSource.RootStyles;
import java.util.List;
import org.junit.jupiter.api.Test;

class StylePolicyTest {

    private static final String SINGLE_HASH = "c5a44a3ff7464fcebf9fe92790537e54f0072d042807c4bbb1797cc150ba2ed1";
    private static final String ALL_HASH = "b3d07e37c14f190bef397213291d899ab287066a36fd02df3e107ad83624888d";
    private static final String MIXED_HASH = "f512a207b3bbbcc7664212a23f049bf301b95ba54933b95d2258efea36bf3f4b";

    private static String record(String lists, String hash) {
        return "{\n  \"version\": 1,\n" + lists + "  \"hash\": \"" + hash + "\"\n}";
    }

    private static final String SINGLE = record(
        "  \"gui\": [\"style6\"],\n  \"hud\": [\"style6\"],\n  \"start\": [\"style6\"],\n", SINGLE_HASH);

    @Test
    void theHashMatchesWhatTheBuildComputes() {
        // The same three vectors are asserted by the build logic's StyleSelectionTest.
        assertEquals(SINGLE_HASH, StylePolicy.hash(StylePolicy.canonical(
            List.of("style6"), List.of("style6"), List.of("style6"))));
        assertEquals(ALL_HASH, StylePolicy.hash(StylePolicy.canonical(null, null, null)));
        assertEquals(MIXED_HASH, StylePolicy.hash(StylePolicy.canonical(
            List.of("style6", "style1"), null, List.of("style6", "style1"))));
    }

    @Test
    void aRecordOfOneStyleOffersOnlyThatStyle() {
        StylePolicy policy = StylePolicy.parse(SINGLE, RootStyles.NOT_BUNDLED);

        assertTrue(policy.restricted());
        assertTrue(policy.gui().allows("style6"));
        assertFalse(policy.gui().allows("style1"));
        assertFalse(policy.hud().allows("style5"));
        assertFalse(policy.start().allows("style2"));
        assertEquals(SINGLE_HASH, policy.hash());
    }

    @Test
    void aRecordWithoutListsOffersEverything() {
        StylePolicy policy = StylePolicy.parse(record("", ALL_HASH), RootStyles.NOT_BUNDLED);

        assertFalse(policy.restricted());
        assertTrue(policy.gui().allows("style3"));
        assertTrue(policy.hud().allows("style8_classic"));
    }

    @Test
    void aRecordEditedAfterTheBuildIsRefused() {
        // style1 added to the list without the hash: the way a hand edit would open a style
        String widened = record("  \"gui\": [\"style6\", \"style1\"],\n  \"hud\": [\"style6\"],\n  \"start\": [\"style6\"],\n", SINGLE_HASH);
        assertEquals("the record was changed after the build (hash mismatch)",
            assertThrows(IllegalArgumentException.class, () -> StylePolicy.parse(widened, RootStyles.NOT_BUNDLED)).getMessage());

        // a list removed, so that the surface is open
        String opened = record("  \"hud\": [\"style6\"],\n  \"start\": [\"style6\"],\n", SINGLE_HASH);
        assertThrows(IllegalArgumentException.class, () -> StylePolicy.parse(opened, RootStyles.NOT_BUNDLED));

        // the hash removed
        assertThrows(IllegalArgumentException.class,
            () -> StylePolicy.parse(SINGLE.replace("\"hash\"", "\"h\""), RootStyles.NOT_BUNDLED));
    }

    @Test
    void aRecordThatIsNotAWellFormedRecordIsRefused() {
        for (String broken : List.of(
            "", "[]", "not json", "{}",
            record("  \"gui\": [],\n", SINGLE_HASH),
            record("  \"gui\": \"style6\",\n", SINGLE_HASH),
            record("  \"gui\": [\"Style6\"],\n", SINGLE_HASH),
            record("  \"gui\": [6],\n", SINGLE_HASH),
            record("  \"menu\": [\"style6\"],\n", SINGLE_HASH),
            SINGLE.replace("\"version\": 1", "\"version\": 2"))) {
            assertThrows(IllegalArgumentException.class, () -> StylePolicy.parse(broken, RootStyles.NOT_BUNDLED), broken);
        }
    }

    @Test
    void theRootMetadataMustAgreeWhenTheBundleIsLoaded() {
        assertEquals(SINGLE_HASH, StylePolicy.parse(SINGLE, new RootStyles(true, SINGLE_HASH)).hash());
        // the core of another build under this root: the full build's record, this root's hash
        assertThrows(IllegalArgumentException.class,
            () -> StylePolicy.parse(record("", ALL_HASH), new RootStyles(true, SINGLE_HASH)));
        // a root whose hash was taken out
        assertThrows(IllegalArgumentException.class, () -> StylePolicy.parse(SINGLE, new RootStyles(true, null)));
        // without a root (a development run, extracted modules) the record stands alone
        assertTrue(StylePolicy.parse(SINGLE, RootStyles.NOT_BUNDLED).restricted());
    }

    @Test
    void denyAllOffersNothingAndUnrestrictedOffersEverything() {
        StylePolicy none = StylePolicy.denyAll();
        assertTrue(none.restricted());
        assertFalse(none.gui().allows("style1"));
        assertFalse(none.hud().allows("style1"));
        assertFalse(none.start().allows("style1"));

        StylePolicy all = StylePolicy.unrestricted();
        assertFalse(all.restricted());
        assertTrue(all.start().allows("style8"));
    }

    @Test
    void explicitListsFormAPolicyForTests() {
        StylePolicy policy = StylePolicy.of(List.of("style6"), null, List.of("style5"));
        assertTrue(policy.gui().allows("style6"));
        assertTrue(policy.hud().allows("style9"));
        assertFalse(policy.start().allows("style6"));
    }

    @Test
    void theBuildRecordInTheCoreIsFoundAndSound() {
        ModuleSource source = new ModuleSource() {
            @Override
            public <T> List<Entry<T>> find(Class<T> type, String entrypointKey) {
                return List.of();
            }

            @Override
            public List<String> moduleIds() {
                return List.of("kuruma_core");
            }
        };

        StylePolicy policy = StylePolicy.load(source);

        // Whatever styles this build was asked for, its own record must verify; a failed check would be the deny-all policy.
        assertNotNull(policy.hash(), "the generated record is missing or does not verify");
    }
}
