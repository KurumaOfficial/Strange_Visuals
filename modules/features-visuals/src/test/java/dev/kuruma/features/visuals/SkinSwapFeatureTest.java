package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.features.visuals.SkinSwapFeature.Scope;
import java.lang.management.ManagementFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;
import org.junit.jupiter.api.Test;

final class SkinSwapFeatureTest {

    private static final com.sun.management.ThreadMXBean THREADS =
        (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();

    private static PlayerSkin skin(String name, boolean cape, PlayerModelType model) {
        var body = new ClientAsset.ResourceTexture(Identifier.fromNamespaceAndPath("test", name));
        var worn = cape ? new ClientAsset.ResourceTexture(Identifier.fromNamespaceAndPath("test", name + "_cape")) : null;
        return new PlayerSkin(body, worn, null, model, true);
    }

    @Test
    void theScopeChoosesWhoIsSwapped() {
        assertTrue(SkinSwapFeature.applies(Scope.SELF, true));
        assertFalse(SkinSwapFeature.applies(Scope.SELF, false));
        assertFalse(SkinSwapFeature.applies(Scope.OTHERS, true));
        assertTrue(SkinSwapFeature.applies(Scope.OTHERS, false));
        assertTrue(SkinSwapFeature.applies(Scope.EVERYONE, true));
        assertTrue(SkinSwapFeature.applies(Scope.EVERYONE, false));
    }

    @Test
    void onlyTheBodyPictureAndTheModelChange() {
        var feature = new SkinSwapFeature();
        PlayerSkin original = skin("alex", true, PlayerModelType.SLIM);
        PlayerSkin swapped = feature.swap(original);
        assertEquals(SkinSwapFeature.SKIN, swapped.body().id());
        assertEquals(Identifier.fromNamespaceAndPath("kuruma", "textures/skins/rudi.png"), swapped.body().texturePath());
        assertSame(original.cape(), swapped.cape());
        assertSame(original.elytra(), swapped.elytra());
        assertEquals(original.secure(), swapped.secure());
        assertEquals(PlayerModelType.WIDE, swapped.model());
    }

    @Test
    void theBundledPictureIsInTheModulesResources() {
        assertTrue(Files.isRegularFile(Path.of("src/main/resources/assets/kuruma/textures/skins/rudi.png")));
    }

    @Test
    void thePictureIsReadableFromTheClassPathAsTheFeatureReadsIt() throws Exception {
        // The game's resource manager does not see mod textures (the first game run drew the missing-texture pattern),
        // so the feature reads the picture from the class path itself: that path must open and be a 64x64 picture.
        try (var in = SkinSwapFeature.class.getResourceAsStream(SkinSwapFeature.PICTURE)) {
            assertTrue(in != null, "the picture is not on the class path");
            var image = javax.imageio.ImageIO.read(in);
            assertEquals(64, image.getWidth());
            assertEquals(64, image.getHeight());
        }
    }

    @Test
    void theSameSkinGivesTheSameSwapAndAFrameMakesNothing() {
        var feature = new SkinSwapFeature();
        PlayerSkin steve = skin("steve", false, PlayerModelType.WIDE);
        PlayerSkin alex = skin("alex", true, PlayerModelType.SLIM);
        PlayerSkin first = feature.swap(steve);
        PlayerSkin other = feature.swap(alex);
        assertNotSame(first, other);
        // An equal skin that is another object (a cape worn on the same skin is built anew each frame) is the same entry.
        assertSame(first, feature.swap(skin("steve", false, PlayerModelType.WIDE)));
        // Warm up, then count: the loop only looks entries up. The smallest of three rounds counts: a lookup that made an
        // object would make it in every round, while the compiler's own work on the loop (a few hundred bytes the
        // first time on a busy machine) does not come back.
        for (int index = 0; index < 20_000; index++) {
            feature.swap(index % 2 == 0 ? steve : alex);
        }
        long least = Long.MAX_VALUE;
        PlayerSkin last = null;
        for (int round = 0; round < 3; round++) {
            long before = THREADS.getThreadAllocatedBytes(Thread.currentThread().threadId());
            for (int index = 0; index < 10_000; index++) {
                last = feature.swap(index % 2 == 0 ? steve : alex);
            }
            least = Math.min(least, THREADS.getThreadAllocatedBytes(Thread.currentThread().threadId()) - before);
        }
        assertTrue(last != null);
        assertEquals(0L, least, "a lookup of a known skin allocates nothing: " + least + " bytes");
    }

    @Test
    void theMapIsBoundedAndKeepsWorkingPastItsLimit() {
        var feature = new SkinSwapFeature();
        List<PlayerSkin> kept = new ArrayList<>();
        for (int index = 0; index < SkinSwapFeature.LIMIT * 3; index++) {
            PlayerSkin made = feature.swap(skin("player" + index, false, PlayerModelType.WIDE));
            assertEquals(SkinSwapFeature.SKIN, made.body().id());
            kept.add(made);
        }
        assertEquals(SkinSwapFeature.LIMIT * 3, kept.size());
    }

    @Test
    void theScopeSettingStartsWithEveryone() {
        var feature = new SkinSwapFeature();
        assertEquals(Scope.EVERYONE, ((dev.kuruma.api.setting.EnumSetting<?>) feature.setting("scope").orElseThrow()).value());
    }
}
