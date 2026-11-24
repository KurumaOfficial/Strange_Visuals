package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.tags.ItemTags;
import org.joml.Quaternionf;

/**
 * A halo over the player's own head: a thin translucent ring ({@link HaloRing}) that follows the
 * head, in the client's accent or a colour of one's own, sitting a little lower on a helmet. Worn
 * from the cosmetics menu, like the hats; drawn only on oneself and never on a baby model. Its
 * behaviour, sizes and alphas follow the Nimb of the reference (ADR-0091).
 */
public final class HaloFeature extends Feature {

    private final FloatSetting thickness = settings().steppedFloat("thickness", 0.05f, 0.01f, 0.2f, 0.01f);
    private final FloatSetting radius = settings().steppedFloat("radius", 0.5f, 0.3f, 1.5f, 0.05f);
    private final FloatSetting height = settings().steppedFloat("height", -0.1f, -1.0f, 0.5f, 0.05f);
    private final GroupSetting colors = settings().group("colors");
    private final BooleanSetting clientColor = settings().in(colors).bool("clientcolor", true);
    private final ColorSetting color = settings().in(colors).when(() -> !clientColor.get()).color("color", 0xFFFFFFFF);

    private final Quaternionf flip = new Quaternionf();
    private final SubmitNodeCollector.CustomGeometryRenderer faces = this::faces;
    private final SubmitNodeCollector.CustomGeometryRenderer edges = this::edges;
    private final HaloRing.Faces faceSink = this::face;
    private final HaloRing.Edges edgeSink = this::edge;
    private PoseStack.Pose drawPose;
    private VertexConsumer drawConsumer;
    private float red;
    private float green;
    private float blue;
    private float inner;
    private float ring;
    private ClientTheme theme;

    public HaloFeature() {
        super("halo", FeatureCategory.VISUALS);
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
                enabled -> catalog.setEnabled(id(), enabled), this::submitWorld, this::submitDoll));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        theme = null;
    }

    private void submitWorld(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state,
                             PlayerModel model) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null && state.id == minecraft.player.getId()) {
            submit(pose, collector, state, model);
        }
    }

    private void submitDoll(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state,
                            PlayerModel model) {
        submit(pose, collector, state, model);
    }

    private void submit(PoseStack pose, SubmitNodeCollector collector, AvatarRenderState state, PlayerModel model) {
        if (theme == null || state.isBaby) {
            return;
        }
        int argb = clientColor.get() ? theme.accent() : color.get();
        red = (argb >> 16 & 0xFF) / 255.0f;
        green = (argb >> 8 & 0xFF) / 255.0f;
        blue = (argb & 0xFF) / 255.0f;
        inner = radius.get();
        ring = thickness.get();
        pose.pushPose();
        model.head.translateAndRotate(pose);
        pose.translate(0.0f, HaloRing.lift(height.get(), state.headEquipment.is(ItemTags.HEAD_ARMOR)), 0.0f);
        pose.mulPose(flip.rotationZ((float) Math.toRadians(180.0)));
        collector.submitCustomGeometry(pose, WorldPipelines.SORTED_TRANSLUCENT_TRIANGLES, faces);
        collector.submitCustomGeometry(pose, WorldPipelines.TRANSLUCENT_WIDE_LINES, edges);
        pose.popPose();
    }

    private void faces(PoseStack.Pose at, VertexConsumer consumer) {
        drawPose = at;
        drawConsumer = consumer;
        HaloRing.faces(inner, ring, faceSink);
    }

    private void face(float x, float y, float z, float alpha) {
        drawConsumer.addVertex(drawPose, x, y, z).setColor(red, green, blue, alpha);
    }

    private void edges(PoseStack.Pose at, VertexConsumer consumer) {
        drawPose = at;
        drawConsumer = consumer;
        HaloRing.edges(inner, ring, edgeSink);
    }

    private void edge(float x0, float y0, float z0, float x1, float y1, float z1, float dx, float dz, float alpha) {
        drawConsumer.addVertex(drawPose, x0, y0, z0).setColor(red, green, blue, alpha)
            .setNormal(drawPose, dx, 0.0f, dz).setLineWidth(HaloRing.LINE_WIDTH);
        drawConsumer.addVertex(drawPose, x1, y1, z1).setColor(red, green, blue, alpha)
            .setNormal(drawPose, dx, 0.0f, dz).setLineWidth(HaloRing.LINE_WIDTH);
    }
}
