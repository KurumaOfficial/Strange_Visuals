package dev.kuruma.features.hud;

import com.mojang.blaze3d.platform.InputConstants;
import dev.kuruma.api.anim.Tween;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HitCounterView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.function.IntPredicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.lwjgl.glfw.GLFW;

/**
 * Style 6's Hit Counter: hits in a row on one target, counted when the target flinches within
 * 600 ms of the swing; the streak lapses after its window, when the target is gone, when the player
 * dies, and - if set - on a swing at nothing, which breaks it in red.
 */
public final class HitCounterFeature extends Feature implements HitCounterView, Attacks.Listener {

    /** How long after a swing the target's flinch still counts it as a hit. */
    private static final long CONFIRM_MILLIS = 600;
    private static final double SHOW = 0.14;
    private static final double HIDE = 0.28;
    private static final double POP = 0.4;
    /** The streak shows from its second hit. */
    private static final int SHOWN_FROM = 2;

    private final BooleanSetting playersOnly = settings().bool("playersonly", true);
    private final FloatSetting window = settings().steppedFloat("window", 4, 1, 15, 0.5f);
    private final BooleanSetting breakOnMiss = settings().bool("breakonmiss", true);
    private final EnumSetting<Placement> placement = settings()
        .enumValue("placement", Placement.class, Placement.UNDER_CROSSHAIR);
    private final BooleanSetting clientColor = settings().bool("clientcolor", true);
    private final ColorSetting color = settings().when(() -> !clientColor.get()).color("color", 0xFF78C8FF);

    private final Tween shown = new Tween(0);
    private final Tween pop = new Tween(0);
    private final IntPredicate swing = this::swung;
    private Attacks attacks;
    private KeyPresses keys;
    private ClientTheme theme;
    private ClientLevel level;
    private int streak;
    private int streakTarget = -1;
    private long lastHit;
    private boolean broken;
    private int displayed;
    private int pending = -1;
    private long pendingSince;
    private int pendingHurtTime;
    private float appear;
    private float popNow;
    private float windowNow;

    public HitCounterFeature() {
        super("hitcounter", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        reset();
        theme = services.require(ClientTheme.class);
        attacks = services.require(Attacks.class);
        keys = services.require(KeyPresses.class);
        attacks.addListener(this);
        keys.addListener(swing);
        services.require(Hud.class).show(HudElements.HIT_COUNTER, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.HIT_COUNTER);
        if (attacks != null) {
            attacks.removeListener(this);
        }
        if (keys != null) {
            keys.removeListener(swing);
        }
        attacks = null;
        keys = null;
        reset();
    }

    private void reset() {
        streak = 0;
        streakTarget = -1;
        lastHit = 0;
        pending = -1;
        broken = false;
        displayed = 0;
        shown.set(0);
        pop.set(0);
    }

    private boolean counts(Entity entity) {
        if (entity == null || entity == Minecraft.getInstance().player) {
            return false;
        }
        return playersOnly.get() ? entity instanceof Player : entity instanceof LivingEntity;
    }

    @Override
    public void beforeAttack(Entity target) {
        if (Minecraft.getInstance().player != null && counts(target)) {
            pending = target.getId();
            pendingSince = System.currentTimeMillis();
            pendingHurtTime = target instanceof LivingEntity living ? living.hurtTime : 0;
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (minecraft.level != level) {
            level = minecraft.level;
            reset();
        }
        if (player == null || level == null) {
            return;
        }
        long now = System.currentTimeMillis();
        if (!player.isAlive()) {
            end(true);
            return;
        }
        if (pending != -1) {
            if (level.getEntity(pending) instanceof LivingEntity target && now - pendingSince <= CONFIRM_MILLIS) {
                if (target.hurtTime > pendingHurtTime) {
                    pending = -1;
                    hit(target, now);
                } else {
                    pendingHurtTime = target.hurtTime;
                }
            } else {
                pending = -1;
            }
        }
        if (streak > 0) {
            Entity target = level.getEntity(streakTarget);
            if (target == null || !target.isAlive() || now - lastHit >= (long) (window.get() * 1000)) {
                end(false);
            }
        }
    }

    private void hit(Entity target, long now) {
        if (streakTarget != target.getId()) {
            streak = 0;
        }
        streakTarget = target.getId();
        streak++;
        broken = false;
        lastHit = now;
        pop.set(1).to(0, POP, Tween.OUT_QUART, now);
    }

    private void end(boolean missed) {
        if (streak > 0) {
            broken = missed;
        }
        streak = 0;
        streakTarget = -1;
        pending = -1;
    }

    /** A press of the attack key with nothing to hit breaks a running streak, if set. */
    private boolean swung(int code) {
        Minecraft minecraft = Minecraft.getInstance();
        if (streak == 0 || !breakOnMiss.get() || minecraft.player == null || minecraft.screen != null
            || !attackKey(minecraft, code)) {
            return false;
        }
        HitResult aim = minecraft.hitResult;
        if (aim != null && aim.getType() != HitResult.Type.MISS
            && (aim.getType() != HitResult.Type.ENTITY || counts(((EntityHitResult) aim).getEntity()))) {
            return false;
        }
        end(true);
        return false;
    }

    private static boolean attackKey(Minecraft minecraft, int code) {
        InputConstants.Key key = InputConstants.getKey(minecraft.options.keyAttack.saveString());
        return key.getValue() == code
            && (key.getType() == InputConstants.Type.MOUSE) == (code <= GLFW.GLFW_MOUSE_BUTTON_LAST);
    }

    @Override
    public void frame(long nowMillis) {
        boolean active = streak >= SHOWN_FROM;
        double target = active ? 1 : 0;
        if (shown.target() != target) {
            shown.to(target, active ? SHOW : HIDE, Tween.OUT_QUAD, nowMillis);
        }
        appear = shown.value(nowMillis);
        popNow = pop.value(nowMillis);
        if (active) {
            displayed = streak;
        }
        windowNow = active ? Math.clamp(1 - (nowMillis - lastHit) / (window.get() * 1000), 0, 1) : 0;
    }

    @Override
    public boolean hasContent() {
        return streak >= SHOWN_FROM || shown.value(System.currentTimeMillis()) > 0.01f;
    }

    @Override
    public Placement placement() {
        return placement.value();
    }

    @Override
    public float appear() {
        return appear;
    }

    @Override
    public int count() {
        return displayed;
    }

    @Override
    public float pop() {
        return popNow;
    }

    @Override
    public float window() {
        return windowNow;
    }

    @Override
    public boolean broken() {
        return streak < SHOWN_FROM && broken;
    }

    @Override
    public int color() {
        return clientColor.get() && theme != null ? theme.accent() | 0xFF000000 : color.get();
    }
}
