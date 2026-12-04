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
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.features.visuals.halo.HaloSprites;
import dev.kuruma.render.WorldTexture;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * A halo of glowing sprites over one's own head: a ring of soft points that turn and breathe, and a smaller
 * one inside it turning the other way, in a colour of one's own, the client's, or a rainbow (ADR-0426). Worn
 * from the cosmetics menu with the hats. It hangs in the world over the player rather than following the
 * head's pose, and is not drawn in the first-person view unless asked for.
 */
public final class HaloSpritesFeature extends Feature implements WorldRender.Listener {

    private static final WorldTexture BLOOM = WorldTexture.classpath("/assets/kuruma/textures/cubes/dashbloom.png");
    private static final int MAX_COUNT = 20;

    private final FloatSetting radius = settings().steppedFloat("radius", 0.78f, 0.3f, 1.8f, 0.01f);
    private final FloatSetting height = settings().steppedFloat("height", 0.28f, -0.2f, 1.1f, 0.02f);
    private final FloatSetting size = settings().steppedFloat("size", 0.30f, 0.10f, 0.70f, 0.02f);
    private final IntSetting count = settings().integer("count", 12, 6, MAX_COUNT);
    private final FloatSetting speed = settings().steppedFloat("speed", 0.95f, 0.2f, 2.4f, 0.05f);
    private final IntSetting alpha = settings().integer("alpha", 170, 20, 255);
    private final GroupSetting colors = settings().group("colors");
    private final BooleanSetting rainbow = settings().in(colors).bool("rainbow", false);
    private final BooleanSetting clientColor = settings().in(colors).when(() -> !rainbow.get()).bool("clientcolor", false);
    private final ColorSetting color = settings().in(colors).when(() -> !rainbow.get() && !clientColor.get())
        .color("color", 0xFFFFDC78);
    private final BooleanSetting firstPerson = settings().bool("firstperson", false);

    private final double[] spot = new double[HaloSprites.LENGTH];
    private final Vector3f cameraRight = new Vector3f();
    private final Vector3f cameraUp = new Vector3f();
    private WorldRender worldRender;
    private ClientTheme theme;

    public HaloSpritesFeature() {
        super("halosprites", FeatureCategory.VISUALS);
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
        RenderType type = BLOOM.type(dev.kuruma.render.WorldPipelines.Blend.ADD, true);
        if (type == null) {
            return;
        }
        float partial = context.partialTick();
        var eye = context.camera();
        double cx = Mth.lerp(partial, player.xo, player.getX()) - eye.x;
        double cy = Mth.lerp(partial, player.yo, player.getY()) + player.getBbHeight() + height.get() - eye.y;
        double cz = Mth.lerp(partial, player.zo, player.getZ()) - eye.z;
        Camera camera = minecraft.gameRenderer.getMainCamera();
        cameraRight.set(1, 0, 0).rotate(camera.rotation());
        cameraUp.set(0, 1, 0).rotate(camera.rotation());
        long now = System.currentTimeMillis();
        double orbit = now * 0.0017 * speed.get();
        int total = count.get();
        VertexConsumer out = context.buffers().getBuffer(type);
        Matrix4f pose = context.pose().last().pose();
        int fixed = clientColor.get() ? theme.accent() & 0xFFFFFF : color.get() & 0xFFFFFF;
        for (int ring = 0; ring < 2; ring++) {
            boolean inner = ring == 1;
            int n = inner ? HaloSprites.innerCount(total) : total;
            for (int i = 0; i < n; i++) {
                HaloSprites.place(inner, i, n, orbit, radius.get(), size.get(), spot);
                int a = Mth.clamp((int) (alpha.get() * spot[HaloSprites.ALPHA]), 0, 255);
                if (a <= 2) {
                    continue;
                }
                int rgb = rainbow.get()
                    ? Mth.hsvToRgb((float) ((now * 0.00024 + spot[HaloSprites.PHASE] * 0.08) % 1.0), 0.85f, 1.0f) & 0xFFFFFF
                    : fixed;
                quad(out, pose, (float) (cx + spot[HaloSprites.X]), (float) (cy + spot[HaloSprites.Y]),
                    (float) (cz + spot[HaloSprites.Z]), (float) spot[HaloSprites.SIZE] * 0.5f, a << 24 | rgb);
            }
        }
    }

    /** A square turned to the camera, centred on the point (camera-relative), with the bloom's uv. */
    private void quad(VertexConsumer out, Matrix4f pose, float x, float y, float z, float half, int color) {
        float rx = cameraRight.x * half;
        float ry = cameraRight.y * half;
        float rz = cameraRight.z * half;
        float ux = cameraUp.x * half;
        float uy = cameraUp.y * half;
        float uz = cameraUp.z * half;
        out.addVertex(pose, x - rx + ux, y - ry + uy, z - rz + uz).setUv(0.0f, 0.0f).setColor(color);
        out.addVertex(pose, x - rx - ux, y - ry - uy, z - rz - uz).setUv(0.0f, 1.0f).setColor(color);
        out.addVertex(pose, x + rx - ux, y + ry - uy, z + rz - uz).setUv(1.0f, 1.0f).setColor(color);
        out.addVertex(pose, x + rx + ux, y + ry + uy, z + rz + uz).setUv(1.0f, 0.0f).setColor(color);
    }
}
