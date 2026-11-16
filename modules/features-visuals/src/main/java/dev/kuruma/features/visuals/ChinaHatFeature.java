package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.PlayerDecorations;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import org.joml.Vector3f;

/**
 * The reference's ChinaHat: a translucent cone on the player's head, turning with it and spinning
 * slowly, coloured by the accent or by up to four colours spread round the brim, darker underneath,
 * with a darker rim line; on friends too if wanted.
 */
public final class ChinaHatFeature extends Feature implements PlayerDecorations.Decoration {

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    private static final int STEP = 9;
    private static final float BRIM_Y = 0.3f;
    private static final float RADIUS = 0.65f;
    private static final float RIM_WIDTH = 4;
    private static final int SEGMENTS = 360 / STEP;
    private static final float[] SIN = new float[SEGMENTS + 1];
    private static final float[] COS = new float[SEGMENTS + 1];

    static {
        for (int i = 0; i <= SEGMENTS; i++) {
            double angle = Math.toRadians(i * STEP);
            SIN[i] = (float) Math.sin(angle) * RADIUS;
            COS[i] = (float) -Math.cos(angle) * RADIUS;
        }
    }

    private final GroupSetting colors = settings().group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .enumValue("colorcount", ColorCount.class, ColorCount.QUARTET);
    private final MultiColorSetting customColors = settings().in(colors).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final GroupSetting alpha = settings().group("alpha");
    private final FloatSetting centerAlpha = settings().in(alpha).floating("centeralpha", 1, 0, 1);
    private final FloatSetting edgeAlpha = settings().in(alpha).floating("edgealpha", 0.4f, 0, 1);
    private final dev.kuruma.api.setting.BooleanSetting onFriends = settings().bool("renderonfriends", false);
    private final FloatSetting rotationSpeed = settings().floating("rotationspeed", -0.2f, -3, 3);
    private final int[] segmentColors = new int[SEGMENTS + 1];
    private final Vector3f normal = new Vector3f();
    private PlayerDecorations decorations;
    private ClientTheme theme;
    private dev.kuruma.api.client.Friends friends;

    public ChinaHatFeature() {
        super("chinahat", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        decorations = services.require(PlayerDecorations.class);
        friends = services.require(dev.kuruma.api.client.Friends.class);
        decorations.add(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (decorations != null) {
            decorations.remove(this);
        }
        decorations = null;
    }

    /** The colour at {@code degrees} round the brim: custom colours blended in turn, or the accent. */
    private int colorAt(int degrees, int accent) {
        if (colorMode.value() != ColorMode.CUSTOM) {
            return accent;
        }
        int count = colorCount.value().ordinal() + 1;
        float span = 360f / count;
        float angle = degrees % 360;
        int first = (int) (angle / span) % count;
        int second = (first + 1) % count;
        return lerp(customColors.value().get(first), customColors.value().get(second), angle % span / span);
    }

    private static int lerp(int from, int to, float t) {
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            int a = from >>> shift & 0xFF;
            int b = to >>> shift & 0xFF;
            result |= Math.round(a + (b - a) * t) << shift;
        }
        return result;
    }

    /** The reference's {@code darker}: each channel loses a tenth, {@code steps} times. */
    private static int darker(int argb, int steps) {
        int r = argb >> 16 & 0xFF;
        int g = argb >> 8 & 0xFF;
        int b = argb & 0xFF;
        for (int i = 0; i < steps; i++) {
            r -= r / 10;
            g -= g / 10;
            b -= b / 10;
        }
        return argb & 0xFF000000 | r << 16 | g << 8 | b;
    }

    private static int withAlpha(int argb, float alpha) {
        return argb & 0x00FFFFFF | (int) (alpha * 255) << 24;
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state, PlayerModel model) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null) {
            return;
        }
        if (state.id != minecraft.player.getId()
            && !(onFriends.get() && friends.isFriend(minecraft.level.getEntity(state.id)))) {
            return;
        }
        model.head.translateAndRotate(pose);
        pose.translate(0, state.headEquipment.isEmpty() ? -0.72f : -0.78f, 0);
        float speed = rotationSpeed.get();
        if (speed != 0) {
            pose.mulPose(Axis.YP.rotationDegrees(System.currentTimeMillis() % 360000L / 1000.0f * speed * 360.0f));
        }
        int accent = theme.accent() | 0xFF000000;
        for (int i = 0; i <= SEGMENTS; i++) {
            segmentColors[i] = colorAt(i * STEP, accent);
        }
        float center = centerAlpha.get();
        float edge = edgeAlpha.get();
        collector.submitCustomGeometry(pose, WorldPipelines.TRIANGLES, (at, consumer) -> {
            for (int i = 0; i < SEGMENTS; i++) {
                consumer.addVertex(at, 0, 0, 0).setColor(withAlpha(segmentColors[i], center));
                consumer.addVertex(at, SIN[i], BRIM_Y, COS[i]).setColor(withAlpha(segmentColors[i], edge));
                consumer.addVertex(at, SIN[i + 1], BRIM_Y, COS[i + 1]).setColor(withAlpha(segmentColors[i + 1], edge));
            }
            for (int i = 0; i < SEGMENTS; i++) {
                consumer.addVertex(at, SIN[i + 1], BRIM_Y, COS[i + 1]).setColor(withAlpha(darker(segmentColors[i + 1], 4), edge));
                consumer.addVertex(at, SIN[i], BRIM_Y, COS[i]).setColor(withAlpha(darker(segmentColors[i], 4), edge));
                consumer.addVertex(at, 0, 0, 0).setColor(withAlpha(darker(segmentColors[i], 1), center));
            }
        });
        if (minecraft.screen instanceof InventoryScreen || minecraft.screen instanceof CreativeModeInventoryScreen) {
            return;
        }
        collector.submitCustomGeometry(pose, RenderTypes.lines(), (at, consumer) -> rim(at, consumer));
    }

    private void rim(PoseStack.Pose at, VertexConsumer consumer) {
        for (int i = 0; i < SEGMENTS; i++) {
            normal.set(SIN[i + 1] - SIN[i], 0, COS[i + 1] - COS[i]).normalize();
            consumer.addVertex(at, SIN[i], BRIM_Y, COS[i]).setColor(darker(segmentColors[i], 1) | 0xFF000000)
                .setNormal(at, normal).setLineWidth(RIM_WIDTH);
            consumer.addVertex(at, SIN[i + 1], BRIM_Y, COS[i + 1]).setColor(darker(segmentColors[i + 1], 1) | 0xFF000000)
                .setNormal(at, normal).setLineWidth(RIM_WIDTH);
        }
    }
}
