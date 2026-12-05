package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.features.visuals.lightwear.AuraShapes;
import dev.kuruma.features.visuals.lightwear.BackShapes;
import dev.kuruma.features.visuals.lightwear.CrownShapes;
import dev.kuruma.features.visuals.lightwear.WearMesh;
import dev.kuruma.features.visuals.lightwear.WearTone;
import dev.kuruma.features.visuals.lightwear.WearTube;
import dev.kuruma.features.visuals.lightwear.Wearer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

final class LightwearTest {

    /**
     * Four wearers: time, size, colour, speed (blocks/s), hurt, height, sneaking, eye. The geometry
     * of every shape for them was compared vertex by vertex (positions and colours at nine
     * significant digits, 522 800 vertices) with the reference's own output on 2026-11-28 and found
     * identical (ADR-0191); the digest below freezes that output.
     */
    private static final Object[][] WEARERS = {
        {3.7f, 1.0f, 0xAFC6FF, 0.0f, 0.0f, 1.8f, false, new Vector3f(-0.3f, 1.2f, -2.5f)},
        {12.25f, 1.35f, 0xFF5A2E, 4.3f, 0.6f, 1.5f, true, new Vector3f(2.0f, 0.4f, 1.1f)},
        {0.5f, 0.6f, 0x33FF99, 9.0f, 1.0f, 1.8f, false, new Vector3f(-1.7f, 2.6f, -0.2f)},
        {41.9f, 1.5f, 0x8040C0, 2.0f, 0.15f, 1.8f, false, new Vector3f(0.0f, 1.62f, 3.0f)},
    };
    private static final String CHECKED_DIGEST = "c9d8338c432635a219bca52d4c4c58120ab9566af19530f18cac08b5603c69d5";

    @Test
    void settingsKeepTheReferenceRangesAndWearNothingByDefault() {
        var feature = new LightwearFeature();
        var size = (FloatSetting) feature.setting("size").orElseThrow();
        var speed = (FloatSetting) feature.setting("speed").orElseThrow();
        var clientColor = (BooleanSetting) feature.setting("clientcolor").orElseThrow();
        var color = (ColorSetting) feature.setting("color").orElseThrow();
        assertEquals(LightwearFeature.Crown.NONE, ((EnumSetting<?>) feature.setting("crown").orElseThrow()).value());
        assertEquals(LightwearFeature.Back.NONE, ((EnumSetting<?>) feature.setting("back").orElseThrow()).value());
        assertEquals(LightwearFeature.Aura.NONE, ((EnumSetting<?>) feature.setting("aura").orElseThrow()).value());
        assertEquals(1.0f, size.get());
        assertEquals(1.0f, speed.get());
        assertFalse(clientColor.get());
        assertEquals(0xFFAFC6FF, color.get());
        assertTrue(color.isVisible());
        clientColor.set(true);
        assertFalse(color.isVisible());
        size.set(9.0f);
        assertEquals(1.5f, size.get());
        size.set(0.0f);
        assertEquals(0.6f, size.get());
        speed.set(0.24f);
        assertEquals(0.25f, speed.get(), 1e-6f);
        speed.set(5.0f);
        assertEquals(3.0f, speed.get());
        assertTrue(feature.alwaysEnabled());
        assertFalse(feature.visibleInMenu());
        assertFalse(feature.bindable());
    }

    @Test
    void coloursMixClampAndTurnOnTheHueWheel() {
        assertEquals(0x00FF00, WearTone.turnHue(0xFF0000, 120.0f));
        assertEquals(0x0000FF, WearTone.turnHue(0xFF0000, -120.0f));
        assertEquals(0xAFC6FF, WearTone.turnHue(0xAFC6FF, 360.0f));
        assertEquals(0x808080, WearTone.turnHue(0x808080, 77.0f));
        assertEquals(0x808080, WearTone.toward(0x000000, 0xFFFFFF, 0.5f));
        assertEquals(0xFFFFFF, WearTone.paler(0x123456, 3.0f));
        assertEquals(0x123456, WearTone.darker(0x123456, -1.0f));
        assertEquals(0xFF123456, WearTone.withAlpha(0x123456, 7.0f));
        assertEquals(0x00123456, WearTone.withAlpha(0xAA123456, -0.5f));
        assertEquals(0.5f, WearTone.ease(0.0f, 1.0f, 0.5f));
        assertEquals(0.0f, WearTone.ease(0.2f, 0.4f, 0.1f));
        assertEquals(1.0f, WearTone.ease(0.2f, 0.4f, 0.9f));
    }

    @Test
    void scatterIsRepeatableAndCoversTheUnitRange() {
        float low = 1.0f;
        float high = 0.0f;
        for (int seed = 0; seed < 4096; seed++) {
            float value = WearTone.scatter(seed);
            assertEquals(value, WearTone.scatter(seed));
            assertTrue(value >= 0.0f && value <= 1.0f);
            low = Math.min(low, value);
            high = Math.max(high, value);
        }
        assertTrue(low < 0.01f && high > 0.99f);
        assertEquals(0.0f, WearTone.scatter(0));
    }

    @Test
    void everyShapeWritesTheCheckedGeometry() throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        WearMesh mesh = new WearMesh();
        WearTube tube = new WearTube(mesh);
        CrownShapes crowns = new CrownShapes(mesh, tube);
        BackShapes backs = new BackShapes(mesh, tube);
        AuraShapes auras = new AuraShapes(mesh, tube);
        List<Consumer<Wearer>> shapes = List.of(crowns::halo, crowns::orbit, crowns::spires, backs::kagune, backs::seraph,
            backs::tendrils, auras::shards, auras::embers, auras::runes);
        String[] names = {"halo", "orbit", "spires", "kagune", "seraph", "tendrils", "shards", "embers", "runes"};
        PoseStack.Pose pose = new PoseStack().last();
        Wearer wearer = new Wearer();
        for (int w = 0; w < WEARERS.length; w++) {
            Object[] row = WEARERS[w];
            wearer.time = (float) row[0];
            wearer.size = (float) row[1];
            wearer.rgb = (int) row[2];
            wearer.speed((float) row[3]);
            wearer.hurt = (float) row[4];
            wearer.height = (float) row[5];
            wearer.sneaking = (boolean) row[6];
            for (int s = 0; s < shapes.size(); s++) {
                mesh.clear((Vector3f) row[7]);
                shapes.get(s).accept(wearer);
                for (WearMesh.Layer layer : WearMesh.Layer.values()) {
                    Lines lines = new Lines(names[s] + "@" + w + " " + layer.ordinal());
                    mesh.emit(layer, pose, lines);
                    digest.update(lines.text.toString().getBytes(StandardCharsets.UTF_8));
                }
            }
        }
        assertEquals(CHECKED_DIGEST, HexFormat.of().formatHex(digest.digest()));
    }

    @Test
    void theHaloHasItsBrimsRibsAndCore() {
        WearMesh mesh = new WearMesh();
        Wearer wearer = standing();
        mesh.clear(new Vector3f(0.0f, 1.6f, 4.0f));
        new CrownShapes(mesh, new WearTube(mesh)).halo(wearer);
        int brimQuads = 2 * 7 * 64;
        assertEquals(brimQuads * 4, mesh.vertices(WearMesh.Layer.SOLID));
        assertEquals(0, mesh.vertices(WearMesh.Layer.SHEET));
        assertEquals((brimQuads + 22 * 7 + 13 * 7 + 44) * 4, mesh.vertices(WearMesh.Layer.GLOW));
    }

    @Test
    void eachBladeIsATwelveSidedTubeOfTwentySegments() {
        WearMesh mesh = new WearMesh();
        mesh.clear(new Vector3f(0.0f, 1.6f, -4.0f));
        new BackShapes(mesh, new WearTube(mesh)).kagune(standing());
        assertEquals(2 * 8 * 2 * 20 * 12 * 4, mesh.vertices(WearMesh.Layer.SOLID));
    }

    @Test
    void aTubeWidensAtABendAndKeepsItsRadiusOnAStraight() {
        WearMesh mesh = new WearMesh();
        mesh.clear(new Vector3f(10.0f, 0.0f, 0.0f));
        WearTube tube = new WearTube(mesh);
        tube.start(4);
        Vector3f forward = new Vector3f(0.0f, 0.0f, 1.0f);
        tube.follow(new Vector3f(), forward, 0.1f, 0.1f, 0xFF000000, 0.0f, 0);
        tube.follow(new Vector3f(0.0f, 0.0f, 1.0f), forward, 0.1f, 0.1f, 0xFF000000, 0.0f, 0);
        tube.follow(new Vector3f(1.0f, 0.0f, 1.0f), new Vector3f(1.0f, 0.0f, 0.0f), 0.1f, 0.1f, 0xFF000000, 0.0f, 0);
        List<float[]> points = new ArrayList<>();
        mesh.emit(WearMesh.Layer.SOLID, new PoseStack().last(), new Lines("", points));
        assertEquals(2 * 4 * 4, points.size());
        assertEquals(0, mesh.vertices(WearMesh.Layer.GLOW));
        // Quad corners 2 and 3 lie on the newer ring: the second ring on the straight, then the bend.
        assertEquals(0.1f, distance(points.get(2), 0.0f, 0.0f, 1.0f), 1e-6f);
        float widen = 1.0f / (float) Math.sqrt(0.5);
        assertEquals(0.1f * widen, distance(points.get(4 * 4 + 2), 1.0f, 0.0f, 1.0f), 1e-6f);
    }

    @Test
    void aTurnRotatesPositionsAboutTheVerticalAxis() {
        WearMesh mesh = new WearMesh();
        mesh.clear(new Vector3f());
        mesh.turn((float) (Math.PI / 2.0));
        Vector3f x = new Vector3f(1.0f, 0.5f, 0.0f);
        mesh.glow(x, x, x, x, 0xFFFFFFFF, 0xFFFFFFFF);
        List<float[]> points = new ArrayList<>();
        mesh.emit(WearMesh.Layer.GLOW, new PoseStack().last(), new Lines("", points));
        assertEquals(0.0f, points.get(0)[0], 1e-6f);
        assertEquals(0.5f, points.get(0)[1], 1e-6f);
        assertEquals(-1.0f, points.get(0)[2], 1e-6f);
    }

    private static Wearer standing() {
        Wearer wearer = new Wearer();
        wearer.time = 1.0f;
        wearer.size = 1.0f;
        wearer.rgb = 0xAFC6FF;
        wearer.height = 1.8f;
        return wearer;
    }

    private static float distance(float[] point, float x, float y, float z) {
        float dx = point[0] - x;
        float dy = point[1] - y;
        float dz = point[2] - z;
        return (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    /** Writes vertices as "tag x y z argb" lines (nine significant digits) and keeps their positions. */
    private static final class Lines implements VertexConsumer {
        final StringBuilder text = new StringBuilder();
        private final String tag;
        private final List<float[]> points;
        private float x;
        private float y;
        private float z;

        Lines(String tag) {
            this(tag, new ArrayList<>());
        }

        Lines(String tag, List<float[]> points) {
            this.tag = tag;
            this.points = points;
        }

        @Override
        public VertexConsumer addVertex(float px, float py, float pz) {
            x = px;
            y = py;
            z = pz;
            points.add(new float[] {px, py, pz});
            return this;
        }

        @Override
        public VertexConsumer setColor(int argb) {
            text.append(String.format(Locale.ROOT, "%s %.9g %.9g %.9g %08x\n", tag, x, y, z, argb));
            return this;
        }

        @Override
        public VertexConsumer setColor(int r, int g, int b, int a) {
            return setColor(a << 24 | r << 16 | g << 8 | b);
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            throw new UnsupportedOperationException();
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            throw new UnsupportedOperationException();
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            throw new UnsupportedOperationException();
        }

        @Override
        public VertexConsumer setNormal(float nx, float ny, float nz) {
            throw new UnsupportedOperationException();
        }

        @Override
        public VertexConsumer setLineWidth(float width) {
            throw new UnsupportedOperationException();
        }
    }
}
