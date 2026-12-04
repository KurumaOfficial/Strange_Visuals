package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.features.visuals.halo.HaloTorus;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

/**
 * A halo that is a solid, shaded ring over one's own head with a soft glow round it, a tube rather than
 * the flat ring of the other halo (ADR-0426): its colour, ring radius, tube width, lift, and whether it
 * bobs, are settings, as is how finely it is made. It is made coarser at a distance. Worn from the
 * cosmetics menu with the hats, drawn only on oneself, and not in the first-person view unless asked for.
 */
public final class HaloTorusFeature extends Feature implements WorldRender.Listener {

    private static final float LIGHT_X = 0.35f;
    private static final float LIGHT_Y = 1.0f;
    private static final float LIGHT_Z = 0.25f;
    private static final float LIGHT_LENGTH = (float) Math.sqrt(LIGHT_X * LIGHT_X + LIGHT_Y * LIGHT_Y + LIGHT_Z * LIGHT_Z);

    private final EnumSetting<HaloTorus.Quality> quality = settings().enumValue("quality", HaloTorus.Quality.class,
        HaloTorus.Quality.MEDIUM);
    private final FloatSetting radius = settings().steppedFloat("radius", 0.36f, 0.18f, 0.90f, 0.01f);
    private final FloatSetting thickness = settings().steppedFloat("thickness", 0.06f, 0.02f, 0.16f, 0.01f);
    private final FloatSetting lift = settings().steppedFloat("lift", 0.10f, -0.60f, 0.60f, 0.01f);
    private final BooleanSetting animate = settings().bool("animate", true);
    private final GroupSetting colors = settings().group("colors");
    private final BooleanSetting clientColor = settings().in(colors).bool("clientcolor", false);
    private final ColorSetting color = settings().in(colors).when(() -> !clientColor.get()).color("color", 0xFFFFFFFF);
    private final BooleanSetting firstPerson = settings().bool("firstperson", true);

    private final HaloTorus torus = new HaloTorus();
    private final int[] level = new int[3];
    private WorldRender worldRender;
    private ClientTheme theme;

    public HaloTorusFeature() {
        super("halotorus", FeatureCategory.VISUALS);
    }

    @Override
    public boolean visibleInMenu() {
        return false;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        var catalog = services.require(FeatureCatalog.class);
        services.require(Cosmetics.class).register(new Cosmetics.Category("hats", "cosmetics.category.hats"),
            new Cosmetics.Item(id(), nameKey(), descriptionKey(), settingList(), () -> catalog.isEnabled(id()),
                enabled -> catalog.setEnabled(id(), enabled), (Cosmetics.AvatarAppearance) state -> { }));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        worldRender = services.require(WorldRender.class);
        worldRender.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (worldRender != null) {
            worldRender.removeListener(this);
        }
        worldRender = null;
        theme = null;
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null || theme == null || player.isInvisible() || player.isSpectator()
            || minecraft.options.getCameraType().isFirstPerson() && !firstPerson.get()) {
            return;
        }
        float partial = context.partialTick();
        var eye = context.camera();
        double cx = Mth.lerp(partial, player.xo, player.getX()) - eye.x;
        double cy = Mth.lerp(partial, player.yo, player.getY()) + player.getBbHeight() + 0.12 + lift.get() - eye.y;
        double cz = Mth.lerp(partial, player.zo, player.getZ()) - eye.z;
        if (animate.get()) {
            double seconds = (System.currentTimeMillis() % 1_000_000L) / 1000.0;
            cy += Math.sin(seconds * 2.8) * Mth.clamp(thickness.get() * 0.8f, 0.0f, 0.12f);
        }
        double distance = Math.sqrt(cx * cx + cy * cy + cz * cz);
        HaloTorus.level(quality.value(), distance, level);
        torus.ensure(level[0], level[1]);
        // The camera is at the origin, so the way to it is the way back along the centre.
        float vx = distance > 1.0e-6 ? (float) (-cx / distance) : 0.0f;
        float vy = distance > 1.0e-6 ? (float) (-cy / distance) : 0.0f;
        float vz = distance > 1.0e-6 ? (float) (-cz / distance) : 1.0f;
        torus.shade(vx, vy, vz, LIGHT_X / LIGHT_LENGTH, LIGHT_Y / LIGHT_LENGTH, LIGHT_Z / LIGHT_LENGTH);
        int argb = clientColor.get() ? theme.accent() : color.get();
        float ring = radius.get();
        float tube = Math.max(0.010f, thickness.get() * 0.5f);
        Matrix4f pose = context.pose().last().pose();
        draw(context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_QUADS), pose, (float) cx, (float) cy, (float) cz, ring, tube,
            argb, 1.0f);
        int glow = level[2];
        if (glow > 0) {
            VertexConsumer glowOut = context.buffers().getBuffer(WorldPipelines.GLOW_QUADS);
            for (int pass = 0; pass < glow; pass++) {
                draw(glowOut, pose, (float) cx, (float) cy, (float) cz, ring, tube * HaloTorus.GLOW_WIDTH[pass], argb,
                    HaloTorus.GLOW_ALPHA[pass]);
            }
        }
    }

    private void draw(VertexConsumer out, Matrix4f pose, float cx, float cy, float cz, float ring, float tube, int argb,
                      float alphaScale) {
        int a = Mth.clamp((int) ((argb >>> 24) * alphaScale), 0, 255);
        int r = argb >> 16 & 0xFF;
        int g = argb >> 8 & 0xFF;
        int b = argb & 0xFF;
        int major = torus.major();
        int minor = torus.minor();
        for (int i = 0; i < major; i++) {
            int i1 = i + 1;
            for (int j = 0; j < minor; j++) {
                int j1 = j + 1;
                vertex(out, pose, cx, cy, cz, ring, tube, i, j, a, r, g, b);
                vertex(out, pose, cx, cy, cz, ring, tube, i1, j, a, r, g, b);
                vertex(out, pose, cx, cy, cz, ring, tube, i1, j1, a, r, g, b);
                vertex(out, pose, cx, cy, cz, ring, tube, i, j1, a, r, g, b);
            }
        }
    }

    private void vertex(VertexConsumer out, Matrix4f pose, float cx, float cy, float cz, float ring, float tube, int i, int j,
                        int a, int r, int g, int b) {
        float light = torus.brightness(i, j);
        out.addVertex(pose, cx + torus.x(i, j, ring, tube), cy + torus.y(j, tube), cz + torus.z(i, j, ring, tube))
            .setColor(a << 24 | (int) (r * light) << 16 | (int) (g * light) << 8 | (int) (b * light));
    }
}
