package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Easing;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.render.Argb;
import dev.kuruma.render.WorldText;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/** Style 5's rising damage labels for confirmed hits on visible living targets. */
public final class DamageNumbersFeature extends Feature implements Attacks.Listener, WorldRender.Listener {

    private static final long CONFIRMATION_NANOS = 350_000_000L;
    private static final int CRITICAL_COLOR = 0xFFFCFE3C;
    private static final double SURFACE_CLEARANCE = 0.56;

    private final FloatSetting size = settings().steppedFloat("size", 0.032f, 0.012f, 0.08f, 0.001f);
    private final FloatSetting duration = settings().steppedFloat("duration", 850f, 300f, 1800f, 50f);
    private final FloatSetting rise = settings().floating("rise", 0.42f, 0.0f, 1.5f, 2);
    private final BooleanSetting themeColor = settings().bool("themecolor", false);
    private final ColorSetting color = settings().when(() -> !themeColor.get()).color("color", 0xFFFFFFFF);
    private final BooleanSetting criticalColor = settings().bool("criticalcolor", true);
    private final WorldText text = new WorldText();
    private final Pending[] pending = new Pending[8];
    private final Number[] numbers = new Number[12];
    private int nextPending;
    private int nextNumber;
    private int visibleCount;
    private ClientLevel level;
    private Attacks attacks;
    private WorldRender world;
    private ClientTheme theme;

    public DamageNumbersFeature() {
        super("damagenumbers", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        world = services.require(WorldRender.class);
        attacks = services.require(Attacks.class);
        theme = services.require(ClientTheme.class);
        attacks.addListener(this);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (attacks != null) {
            attacks.removeListener(this);
        }
        if (world != null) {
            world.removeListener(this);
        }
        attacks = null;
        world = null;
        theme = null;
        reset(null);
    }

    @Override
    public void beforeAttack(Entity target) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = viewer(mc);
        if (player == null || !(target instanceof LivingEntity living) || !living.isAlive()
            || !(mc.hitResult instanceof EntityHitResult hit) || hit.getEntity() != living || !eligible(player, living)) {
            return;
        }
        Vec3 eye = player.getEyePosition();
        Vec3 impact = hit.getLocation();
        double distanceSquared = eye.distanceToSqr(impact);
        if (distanceSquared > square(player.entityInteractionRange())) {
            return;
        }
        if (level != mc.level) {
            reset(mc.level);
        }
        // Rendered parts such as a pig's snout can stick out well beyond the interaction box.
        Vec3 anchor = impact.lerp(eye, surfaceOffset(distanceSquared));
        int index = pendingIndex(living);
        if (index == -1) {
            index = nextPending;
            nextPending = (nextPending + 1) % pending.length;
        }
        pending[index] = new Pending(living, impact, anchor, System.nanoTime(), living.getLastDamageSource());
    }

    @Override
    public void landed(Attacks.Hit hit) {
        int index = pendingIndex(hit.target());
        if (index == -1) {
            return;
        }
        Pending waiting = pending[index];
        pending[index] = null;
        long now = System.nanoTime();
        int dealt = damage(hit.damaging(), hit.killed(), hit.target() instanceof Player, hit.healthBefore(), hit.healthAfter());
        if (dealt == 0 || now - waiting.born >= CONFIRMATION_NANOS) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = viewer(mc);
        if (level != mc.level || player == null) {
            return;
        }
        // A nearby health update alone can have been caused by someone else's hit.
        DamageSource source = hit.target().getLastDamageSource();
        if (source == null || source == waiting.previousSource || source.getEntity() != player
            || source.getDirectEntity() != player || !eligible(player, hit.target())) {
            return;
        }

        var label = WorldText.prepare(mc.font, Integer.toString(dealt));
        if (numbers[nextNumber] == null) {
            visibleCount++;
        }
        numbers[nextNumber] = new Number(waiting.impact, waiting.anchor, now,
            (long) duration.get() * 1_000_000L, rise.get(), hit.critical(), label);
        nextNumber = (nextNumber + 1) % numbers.length;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (level == null) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        if (level != mc.level || viewer(mc) == null) {
            reset(null);
            return;
        }
        long now = System.nanoTime();
        boolean awaiting = false;
        for (int i = 0; i < pending.length; i++) {
            Pending waiting = pending[i];
            if (waiting == null) {
                continue;
            }
            if (now - waiting.born >= CONFIRMATION_NANOS) {
                pending[i] = null;
            } else {
                awaiting = true;
            }
        }
        for (int i = 0; i < numbers.length; i++) {
            Number number = numbers[i];
            if (number != null && now - number.born >= number.life) {
                numbers[i] = null;
                visibleCount--;
            }
        }
        if (!awaiting && visibleCount == 0) {
            level = null;
        }
    }

    @Override
    public void render(WorldRender.Context context) {
        if (visibleCount == 0) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = viewer(mc);
        if (level != mc.level || player == null) {
            return;
        }
        long now = System.nanoTime();
        double range = square(player.entityInteractionRange());
        for (Number number : numbers) {
            if (number != null && number.impact.distanceToSqr(player.getX(), player.getEyeY(), player.getZ()) <= range) {
                draw(context, mc, number, now);
            }
        }
    }

    private void draw(WorldRender.Context context, Minecraft mc, Number number, long now) {
        float progress = Math.clamp((now - number.born) / (float) number.life, 0.0f, 1.0f);
        float alpha = opacity(progress);
        if (alpha <= 0.01f) {
            return;
        }
        Vec3 view = context.camera();
        Vec3 anchor = number.anchor;
        var pose = context.pose();
        pose.pushPose();
        try {
            double lift = number.rise * Easing.EASE_OUT.apply(progress);
            pose.translate(anchor.x - view.x, anchor.y + lift - view.y, anchor.z - view.z);
            pose.mulPose(mc.gameRenderer.getMainCamera().rotation());
            float scale = size.get() * scaleAt(progress);
            pose.scale(scale, -scale, scale);
            int tint = number.critical && criticalColor.get() ? CRITICAL_COLOR : themeColor.get() ? theme.accent() : color.get();
            text.draw(number.label, pose.last().pose(), context.buffers(), Argb.fade(tint, alpha));
        } finally {
            pose.popPose();
        }
    }

    private static LocalPlayer viewer(Minecraft mc) {
        LocalPlayer player = mc.player;
        return mc.level != null && player != null && mc.getCameraEntity() == player && !player.isSpectator()
            && !mc.showOnlyReducedInfo() ? player : null;
    }

    private static boolean eligible(LocalPlayer player, LivingEntity target) {
        return target != player && target.level() == player.level() && !target.isSpectator() && !target.isInvisible()
            && !target.isInvisibleTo(player) && player.isWithinEntityInteractionRange(target, 0) && player.hasLineOfSight(target);
    }

    private int pendingIndex(LivingEntity entity) {
        for (int i = 0; i < pending.length; i++) {
            if (pending[i] != null && pending[i].target == entity) {
                return i;
            }
        }
        return -1;
    }

    private void reset(ClientLevel next) {
        Arrays.fill(pending, null);
        Arrays.fill(numbers, null);
        visibleCount = 0;
        nextPending = 0;
        nextNumber = 0;
        level = next;
    }

    private static double square(double value) {
        return value * value;
    }

    static double surfaceOffset(double distanceSquared) {
        return Math.min(0.5, SURFACE_CLEARANCE / Math.sqrt(distanceSquared));
    }

    static int damage(boolean confirmed, boolean killed, boolean player, float before, float after) {
        if (!confirmed || !Float.isFinite(before) || !Float.isFinite(after) || after < 0 || player && (killed || after == 0)) {
            return 0;
        }
        float delta = before - after;
        return delta > 0.05f ? Math.max(1, Math.round(delta)) : 0;
    }

    static float opacity(float age) {
        if (age < 0.12f) {
            return (float) Easing.EASE_OUT.apply(age / 0.12f);
        }
        return age > 0.72f ? 1.0f - (float) Easing.EASE_OUT.apply((age - 0.72f) / 0.28f) : 1.0f;
    }

    static float scaleAt(float age) {
        return age < 0.18f ? 0.45f + 0.55f * (float) Easing.BACK.apply(age / 0.18f) : 1.0f;
    }

    private record Pending(LivingEntity target, Vec3 impact, Vec3 anchor, long born, DamageSource previousSource) {
    }

    private record Number(Vec3 impact, Vec3 anchor, long born, long life, float rise, boolean critical, WorldText.Label label) {
    }
}
