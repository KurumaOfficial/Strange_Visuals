package dev.kuruma.features.visuals;

import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

/**
 * Style 6's Arrow Nametag: the name of a renamed arrow stuck in the ground, as a vanilla name label
 * at the arrow's height. Style 6 hands the name to the vanilla label, which also shows faintly through
 * walls up to 64 blocks; here the label is drawn only where it is in plain view (depth-tested, no
 * see-through pass) and no further than the range, at most 20 blocks.
 */
public final class ArrowNametagFeature extends Feature implements WorldRender.Listener {

    static final double MAX_RANGE = MarkRange.BLOCKS;
    private static final float SCALE = 0.025f;

    private final FloatSetting range = settings().steppedFloat("range", 16f, 4f, 20f, 1f);
    private WorldRender world;

    public ArrowNametagFeature() {
        super("arrownametag", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        world = services.get(WorldRender.class).orElse(null);
        if (world != null) {
            world.addListener(this);
        }
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        world = null;
    }

    /** The arrow's own name, or the name of the item it was shot as; {@code null} without one. */
    static Component name(Component custom, ItemStack origin) {
        if (custom != null) {
            return custom;
        }
        return origin != null && !origin.isEmpty() && origin.get(DataComponents.CUSTOM_NAME) != null
            ? origin.getHoverName() : null;
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (mc.level == null || player == null) {
            return;
        }
        double limit = Math.min(range.get(), MAX_RANGE);
        Vec3 eye = player.getEyePosition(context.partialTick());
        for (Entity entity : mc.level.entitiesForRendering()) {
            // An arrow in the ground no longer moves; a flying one never stands still.
            if (!(entity instanceof AbstractArrow arrow) || arrow.getDeltaMovement().lengthSqr() > 1.0E-6) {
                continue;
            }
            // Range first (P-13): the name is read only for arrows close enough to show.
            Vec3 at = arrow.getPosition(context.partialTick()).add(0, arrow.getBbHeight(), 0);
            if (at.distanceToSqr(eye) > limit * limit) {
                continue;
            }
            Component name = name(arrow.getCustomName(), arrow.getPickupItemStackOrigin());
            if (name == null) {
                continue;
            }
            draw(context, mc, at, name);
        }
    }

    private static void draw(WorldRender.Context context, Minecraft mc, Vec3 at, Component name) {
        Vec3 view = context.camera();
        var pose = context.pose();
        pose.pushPose();
        try {
            pose.translate(at.x - view.x, at.y - view.y, at.z - view.z);
            pose.mulPose(mc.gameRenderer.getMainCamera().rotation());
            pose.scale(SCALE, -SCALE, SCALE);
            float x = -mc.font.width(name) / 2f;
            int background = (int) (mc.options.getBackgroundOpacity(0.25f) * 255) << 24;
            mc.font.drawInBatch(name, x, 0, 0xFFFFFFFF, false, pose.last().pose(), context.buffers(),
                Font.DisplayMode.NORMAL, background, LightTexture.FULL_BRIGHT);
        } finally {
            pose.popPose();
        }
    }
}
