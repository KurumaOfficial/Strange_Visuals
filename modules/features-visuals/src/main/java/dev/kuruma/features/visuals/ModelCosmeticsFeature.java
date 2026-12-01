package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.StringSetting;
import dev.kuruma.features.visuals.bedrock.ModelCatalog;
import dev.kuruma.features.visuals.bedrock.WearerMotion;
import dev.kuruma.features.visuals.bedrock.WornModel;
import dev.kuruma.render.WorldTexture;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.Util;
import org.joml.Quaternionf;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Bedrock models worn as cosmetics - hats, wings, pets and things on the back - on one's own player
 * only (nobody else sees them). Every model of the catalog is an item of the cosmetics menu; one per
 * slot is worn, and which one is kept in the slot's setting.
 *
 * <p>A model follows its player part (head or body) as the part is posed, turned upright, moved by
 * its offset (the body adds −0.3 blocks), turned and scaled, and plays the animation of what the
 * player is doing: gliding, flying, swimming, sneaking, walking, standing still for ten seconds, or
 * idle (ADR-0174 … ADR-0177).
 */
public final class ModelCosmeticsFeature extends Feature {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/cosmetics");
    private static final long AFK_MILLIS = 10_000L;
    private static final double MOVING = 0.003f;
    private static final double STILL = 0.001f;
    private static final float HALF_TURN = (float) Math.toRadians(180.0f);

    private final StringSetting[] slots = new StringSetting[ModelCatalog.Slot.values().length];
    private final WornModel[] worn = new WornModel[slots.length];
    private final String[] failed = new String[slots.length];
    private final Quaternionf turn = new Quaternionf();
    private List<ModelCatalog.Entry> catalog = List.of();
    private WorldTexture[] textures = new WorldTexture[0];
    private boolean placed;
    private double lastX;
    private double lastY;
    private double lastZ;
    private long stillSince;

    public ModelCosmeticsFeature() {
        super("cosmeticmodels", FeatureCategory.VISUALS);
        for (ModelCatalog.Slot slot : ModelCatalog.Slot.values()) {
            slots[slot.ordinal()] = settings().string(slot.name().toLowerCase(Locale.ROOT), "", 64);
        }
    }

    @Override
    public boolean alwaysEnabled() {
        return true;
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
        try {
            catalog = ModelCatalog.read();
        } catch (IOException | RuntimeException e) {
            LOGGER.error("The cosmetic model catalog cannot be read; no models are offered", e);
            return;
        }
        textures = new WorldTexture[catalog.size()];
        var cosmetics = services.require(Cosmetics.class);
        for (int i = 0; i < catalog.size(); i++) {
            ModelCatalog.Entry entry = catalog.get(i);
            textures[i] = ModelCatalog.texture(entry);
            StringSetting slot = slots[entry.slot().ordinal()];
            String category = switch (entry.slot()) {
                case HAT -> "hats";
                case WINGS -> "wings";
                case PET -> "pets";
                case BACK -> "backpacks";
                case SHIELD -> "shields";
            };
            cosmetics.register(new Cosmetics.Category(category, "cosmetics.category." + category),
                new Cosmetics.Item(entry.id(), "cosmetics.model." + entry.id(), "cosmetics.model.desc", List.of(),
                    () -> entry.id().equals(slot.value()), on -> wear(entry, on),
                    (pose, collector, light, state, model) -> submit(entry, false, pose, collector, light, state, model),
                    (pose, collector, light, state, model) -> submit(entry, true, pose, collector, light, state, model)));
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        for (int i = 0; i < slots.length; i++) {
            sync(i);
        }
    }

    private void wear(ModelCatalog.Entry entry, boolean on) {
        int slot = entry.slot().ordinal();
        if (on) {
            slots[slot].set(entry.id());
        } else if (entry.id().equals(slots[slot].value())) {
            slots[slot].set("");
        }
        sync(slot);
    }

    /** Reads the slot's model when its setting names another one; a model that fails is tried again only after a change. */
    private void sync(int slot) {
        String id = slots[slot].value();
        WornModel current = worn[slot];
        if (current != null && current.entry().id().equals(id) || id.equals(failed[slot])) {
            return;
        }
        worn[slot] = null;
        failed[slot] = null;
        if (id.isEmpty()) {
            return;
        }
        for (int i = 0; i < catalog.size(); i++) {
            if (catalog.get(i).id().equals(id)) {
                try {
                    worn[slot] = ModelCatalog.load(catalog.get(i), textures[i]);
                } catch (IOException | RuntimeException e) {
                    failed[slot] = id;
                    LOGGER.error("Cosmetic model '{}' cannot be read; it is not drawn", id, e);
                }
                return;
            }
        }
        failed[slot] = id;
        LOGGER.warn("Cosmetic model '{}' is not in the catalog; it is not drawn", id);
    }

    private void submit(ModelCatalog.Entry entry, boolean doll, PoseStack pose, SubmitNodeCollector collector, int light,
                        AvatarRenderState state, PlayerModel model) {
        LocalPlayer player = Minecraft.getInstance().player;
        WornModel model3d = worn[entry.slot().ordinal()];
        if (player == null || model3d == null || model3d.entry() != entry || !doll && state.id != player.getId()) {
            return;
        }
        var type = model3d.type();
        if (type == null) {
            return;
        }
        long now = Util.getMillis();
        model3d.pose().update(motion(player, now), now);
        var drawer = model3d.drawer(doll);
        drawer.prepare(light, entry.frames() == null ? 0.0f : entry.frames().offset(now));
        place(pose, entry, switch (entry.attach()) {
            case HEAD -> model.head;
            case BODY -> model.body;
            case LEFT_ARM -> model.leftArm;
        });
        collector.submitCustomGeometry(pose, type, drawer);
    }

    /** Follows the part as posed, turns upright, then applies the model's offset, rotation and scale. */
    private void place(PoseStack pose, ModelCatalog.Entry entry, ModelPart part) {
        pose.translate(part.x / 16.0f, part.y / 16.0f, part.z / 16.0f);
        if (part.xRot != 0.0f || part.yRot != 0.0f || part.zRot != 0.0f) {
            pose.mulPose(turn.rotationZYX(part.zRot, part.yRot, part.xRot));
        }
        pose.mulPose(turn.rotationZ(HALF_TURN));
        pose.translate(entry.x(), entry.y() + entry.attach().lift(), entry.z());
        if (entry.yaw() != 0.0f) {
            pose.mulPose(turn.rotationY((float) Math.toRadians(entry.yaw())));
        }
        if (entry.pitch() != 0.0f) {
            pose.mulPose(turn.rotationX((float) Math.toRadians(entry.pitch())));
        }
        if (entry.roll() != 0.0f) {
            pose.mulPose(turn.rotationZ((float) Math.toRadians(entry.roll())));
        }
        pose.scale(entry.scale(), entry.scale(), entry.scale());
    }

    /** What the player is doing, first match wins; standing still is checked only when nothing else applies. */
    private WearerMotion motion(LocalPlayer player, long now) {
        if (player.isFallFlying()) {
            return WearerMotion.ELYTRA;
        }
        if (player.getAbilities().flying) {
            return WearerMotion.FLYING;
        }
        if (player.isSwimming()) {
            return WearerMotion.SWIMMING;
        }
        if (player.isShiftKeyDown()) {
            return WearerMotion.SNEAK;
        }
        var velocity = player.getDeltaMovement();
        if (velocity.x * velocity.x + velocity.z * velocity.z > MOVING) {
            return WearerMotion.MOVING;
        }
        return still(player, now) ? WearerMotion.AFK : WearerMotion.IDLE;
    }

    private boolean still(LocalPlayer player, long now) {
        double dx = player.getX() - lastX;
        double dy = player.getY() - lastY;
        double dz = player.getZ() - lastZ;
        if (!placed || dx * dx + dy * dy + dz * dz > STILL) {
            placed = true;
            lastX = player.getX();
            lastY = player.getY();
            lastZ = player.getZ();
            stillSince = now;
            return false;
        }
        return now - stillSince > AFK_MILLIS;
    }
}
