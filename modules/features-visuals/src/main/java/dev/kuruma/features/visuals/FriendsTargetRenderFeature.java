package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.setting.MultiSelectSetting;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * The reference's FriendsTargetRender: marks what friends nearby are looking at within reach, with
 * the same three markers as TargetRender and its own look. Each target is marked once however
 * many friends aim at it; when the player aims at it too the priority says whose marker shows.
 */
public final class FriendsTargetRenderFeature extends Feature implements WorldRender.Listener, TargetMarks.Look {

    public enum Priority { SELF, FRIEND, BOTH }

    public enum ShowOn { SELF, FRIENDS }

    private static final long FADE_MILLIS = 500;

    private final GroupSetting colors = settings().group("colors");
    private final EnumSetting<TargetMarks.ColorMode> colorMode = settings().in(colors).enumValue("colormode", TargetMarks.ColorMode.class, TargetMarks.ColorMode.CUSTOM);
    private final EnumSetting<TargetMarks.ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", TargetMarks.ColorCount.class, TargetMarks.ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<TargetMarks.RenderKind> kind = settings().enumValue("rendertype", TargetMarks.RenderKind.class, TargetMarks.RenderKind.LEGACY);
    private final GroupSetting legacy = settings().when(() -> kind.value() == TargetMarks.RenderKind.LEGACY).group("legacy");
    private final EnumSetting<TargetMarks.LegacyTexture> legacyTexture = settings().in(legacy)
        .enumValue("legacytexture", TargetMarks.LegacyTexture.class, TargetMarks.LegacyTexture.CAPTURE);
    private final BooleanSetting optimalAim = settings().in(legacy).bool("optimalaim", false);
    private final FloatSetting legacySize = settings().in(legacy).floating("legacysize", 1.0f, 0.5f, 1.5f);
    private final GroupSetting ghosts = settings().when(() -> kind.value() == TargetMarks.RenderKind.GHOSTS).group("ghosts");
    private final GroupSetting ghostsVisual = settings().in(ghosts).group("ghostsvisual");
    private final EnumSetting<TargetMarks.GhostTexture> ghostTexture = settings().in(ghostsVisual)
        .enumValue("ghoststexture", TargetMarks.GhostTexture.class, TargetMarks.GhostTexture.SOFT);
    private final EnumSetting<TargetMarks.GhostBlend> ghostBlend = settings().in(ghostsVisual)
        .enumValue("ghostsblend", TargetMarks.GhostBlend.class, TargetMarks.GhostBlend.PLASMA);
    private final GroupSetting ghostsAnimation = settings().in(ghosts).group("ghostsanimation");
    private final FloatSetting ghostLength = settings().in(ghostsAnimation).floating("ghostslength", 1.3f, 0.5f, 1.5f);
    private final EnumSetting<TargetMarks.Trajectory> trajectory = settings().in(ghostsAnimation)
        .enumValue("ghoststrajectory", TargetMarks.Trajectory.class, TargetMarks.Trajectory.STANDARD);
    private final GroupSetting ghostsSize = settings().in(ghosts).group("ghostssize");
    private final FloatSetting radiusModifier = settings().in(ghostsSize).floating("ghostsradiusmodifier", 1.6f, 0.5f, 2.0f);
    /** Size at the head of each trail (the reference's id names it the start). */
    private final FloatSetting headSize = settings().in(ghostsSize).floating("ghostsstartsize", 0.1f, 0.1f, 1.0f);
    /** Size at the tail of each trail. */
    private final FloatSetting tailSize = settings().in(ghostsSize).floating("ghostsendsize", 0.7f, 0.1f, 1.0f);
    private final IntSetting ghostCount = settings().in(ghostsSize).integer("ghostscount", 4, 1, 8);
    private final IntSetting subdivision = settings().in(ghostsSize).integer("ghostssubdivision", 5, 1, 8);
    private final GroupSetting behavior = settings().group("behavior");
    private final MultiSelectSetting<ShowOn> showOn = settings().in(behavior).multiSelect("showon", ShowOn.class,
        java.util.List.of(ShowOn.values()), java.util.List.of(ShowOn.FRIENDS));
    private final EnumSetting<Priority> priority = settings().in(behavior).enumValue("priority", Priority.class, Priority.FRIEND);
    private final FloatSetting followTime = settings().in(behavior).floating("followtime", 5, 0, 10);
    private final FloatSetting speed = settings().in(behavior).floating("speedmod", 0.7f, 0.5f, 2.0f);
    private final FloatSetting maxDistance = settings().in(behavior).floating("maxdistance", 128, 16, 128);

    private final java.util.Map<java.util.UUID, Aim> aims = new java.util.HashMap<>();
    private final java.util.Map<LivingEntity, Float> marked = new java.util.IdentityHashMap<>();
    private WorldRender world;
    private ClientTheme theme;
    private Friends friends;
    private dev.kuruma.api.feature.FeatureCatalog catalog;
    private TargetMarks marks;
    private long lastFrame;
    private long preparedFrame;

    public FriendsTargetRenderFeature() {
        super("friendstargetrender", FeatureCategory.VISUALS);
    }

    private boolean custom() {
        return colorMode.value() == TargetMarks.ColorMode.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        friends = services.require(Friends.class);
        catalog = services.require(dev.kuruma.api.feature.FeatureCatalog.class);
        marks = new TargetMarks(theme);
        world = services.require(WorldRender.class);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        world = null;
        aims.clear();
        marked.clear();
        lastFrame = 0;
        preparedFrame = 0;
    }

    boolean friendsFirst() {
        return priority.value() == Priority.FRIEND;
    }

    boolean claims(WorldRender.Context context, LivingEntity target) {
        prepare(context);
        return marked.containsKey(target);
    }

    /** What {@code friend} looks at within reach (5.3 blocks in creative, 3.3 otherwise), if alive. */
    private static LivingEntity aimOf(Player friend, float partial) {
        double reach = friend.isCreative() ? 5.3 : 3.3;
        Vec3 start = friend.getEyePosition(partial);
        Vec3 direction = friend.getViewVector(partial);
        Vec3 end = start.add(direction.scale(reach));
        AABB area = friend.getBoundingBox().expandTowards(direction.scale(reach)).inflate(1.0);
        EntityHitResult hit = ProjectileUtil.getEntityHitResult(friend, start, end, area,
            entity -> !entity.isSpectator() && entity.isAlive() && entity instanceof LivingEntity, reach * reach);
        return hit != null && hit.getEntity() instanceof LivingEntity living ? living : null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null) {
            return;
        }
        java.util.Set<java.util.UUID> present = new java.util.HashSet<>();
        for (Player player : minecraft.level.players()) {
            if (player == minecraft.player || !friends.isFriend(player)) {
                continue;
            }
            if (minecraft.player.distanceTo(player) > maxDistance.get()) {
                aims.remove(player.getUUID());
                continue;
            }
            present.add(player.getUUID());
            Aim aim = aims.computeIfAbsent(player.getUUID(), key -> new Aim());
            aim.friend = player;
            LivingEntity previous = aim.target;
            aim.target = aimOf(player, 1);
            if (aim.target != null && (aim.target.isDeadOrDying() || !aim.target.isAlive())) {
                aim.target = null;
            }
            if (previous != null && aim.target == null) {
                aim.lostAt = System.currentTimeMillis();
            }
        }
        aims.keySet().retainAll(present);
        marks.tick(speed.get());
    }

    private static boolean canSee(Player friend, LivingEntity target) {
        return friend != null && target != null && friend.position().distanceTo(target.position()) <= 16
            && friend.hasLineOfSight(target);
    }

    private boolean showable(LivingEntity target) {
        if (target == Minecraft.getInstance().player) {
            return showOn.contains(ShowOn.SELF);
        }
        if (friends.isFriend(target)) {
            return showOn.contains(ShowOn.FRIENDS);
        }
        return true;
    }

    private void prepare(WorldRender.Context context) {
        long frameId = context.frameId();
        if (frameId != 0 && preparedFrame == frameId) {
            return;
        }
        preparedFrame = frameId;
        marked.clear();
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        long nanos = System.nanoTime();
        float frame = lastFrame == 0 ? 0 : (nanos - lastFrame) / 1e6f / FADE_MILLIS;
        lastFrame = nanos;
        if (player == null || aims.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        int[] palette = palette();
        for (Aim aim : aims.values()) {
            LivingEntity target = aim.target != null ? aim.target : aim.last;
            if (target == null || target.level() != player.level() || target.isRemoved()
                || target.isInvisibleTo(player) || !showable(target)) {
                continue;
            }
            boolean show = aim.target != null && canSee(aim.friend, aim.target);
            if (aim.target == null && aim.last != null) {
                show = now - aim.lostAt < (long) (followTime.get() * 1000) && canSee(aim.friend, aim.last)
                    && aim.last.isAlive() && !aim.last.isDeadOrDying();
            }
            aim.shown = Math.clamp(aim.shown + (show ? frame : -frame), 0, 1);
            if (aim.target != null) {
                aim.last = aim.target;
            }
            float fade = aim.shown * (2 - aim.shown);
            if (aim.shown > 0 && context.frustum().isVisible(target.getBoundingBox().inflate(target.getBbWidth()))
                && marks.available(this, fade, palette)) {
                marked.merge(target, fade, Math::max);
            }
        }
    }

    @Override
    public void render(WorldRender.Context context) {
        prepare(context);
        TargetRenderFeature own = priority.value() == Priority.SELF && catalog.isEnabled("targetrender")
            ? catalog.find("targetrender").map(TargetRenderFeature.class::cast).orElse(null) : null;
        float partial = context.partialTick();
        for (java.util.Map.Entry<LivingEntity, Float> entry : marked.entrySet()) {
            LivingEntity target = entry.getKey();
            if (own != null && own.claims(context, target)) {
                continue;
            }
            float red = Math.clamp((target.hurtTime - partial) / 10.0f, 0, 1);
            marks.draw(this, context, target, entry.getValue(), red);
        }
    }

    @Override
    public int[] palette() {
        if (!custom()) {
            return null;
        }
        int count = colorCount.value().ordinal() + 1;
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = customColors.value().get(i);
        }
        return result;
    }

    @Override
    public TargetMarks.RenderKind kind() {
        return kind.value();
    }

    @Override
    public TargetMarks.LegacyTexture legacyTexture() {
        return legacyTexture.value();
    }

    @Override
    public boolean optimalAim() {
        return optimalAim.get();
    }

    @Override
    public boolean staticMode() {
        return false;
    }

    @Override
    public float legacySize() {
        return legacySize.get();
    }

    @Override
    public TargetMarks.GhostTexture ghostTexture() {
        return ghostTexture.value();
    }

    @Override
    public TargetMarks.GhostBlend ghostBlend() {
        return ghostBlend.value();
    }

    @Override
    public float ghostLength() {
        return ghostLength.get();
    }

    @Override
    public TargetMarks.Trajectory trajectory() {
        return trajectory.value();
    }

    @Override
    public float radiusModifier() {
        return radiusModifier.get();
    }

    @Override
    public float headSize() {
        return headSize.get();
    }

    @Override
    public float tailSize() {
        return tailSize.get();
    }

    @Override
    public int ghostCount() {
        return ghostCount.get();
    }

    @Override
    public int subdivision() {
        return subdivision.get();
    }

    @Override
    public float speed() {
        return speed.get();
    }

    private static final class Aim {
        Player friend;
        LivingEntity target;
        LivingEntity last;
        long lostAt;
        float shown;
    }
}
