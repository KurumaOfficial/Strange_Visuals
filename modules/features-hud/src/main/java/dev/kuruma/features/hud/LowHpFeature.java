package dev.kuruma.features.hud;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.LowHpView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/**
 * Style 6's Low HP: below a share of the maximum health, a heart beats with two Gaussian strokes a
 * beat, faster the lower the health, beside the health left, and the screen's edges glow from amber
 * to red; a hit flashes it, and a heartbeat can sound on every beat.
 */
public final class LowHpFeature extends Feature implements LowHpView {

    /** The appear and disappear times of the reference, in seconds. */
    private static final double IN = 0.18;
    private static final double OUT = 0.3;
    /** How much faster the heart beats at full severity: 1 + 1.4 beats a second. */
    private static final double RATE = 1.4;
    /** How fast a hit's flash fades, per second. */
    private static final float FLASH_FADE = 3.5f;
    /** The longest step one frame may advance the beat by, so a stall does not skip beats. */
    private static final float MAX_STEP = 0.1f;

    private final FloatSetting threshold = settings().steppedFloat("threshold", 35, 10, 75, 5);
    private final GroupSetting display = settings().group("display");
    private final EnumSetting<Placement> placement = settings().in(display)
        .enumValue("placement", Placement.class, Placement.ABOVE_HOTBAR);
    private final BooleanSetting heart = settings().in(display).bool("heart", true);
    private final BooleanSetting edges = settings().in(display).bool("edges", true);
    private final FloatSetting edgeStrength = settings().in(display).when(() -> edges.get())
        .steppedFloat("edgestrength", 0.6f, 0.1f, 1, 0.05f);
    private final GroupSetting sound = settings().group("sound");
    private final BooleanSetting heartbeat = settings().in(sound).bool("heartbeat", false);
    private final FloatSetting volume = settings().in(sound).when(() -> heartbeat.get())
        .steppedFloat("volume", 0.5f, 0.1f, 1, 0.05f);

    private final Tween shown = new Tween(0);
    private boolean critical;
    private float severity;
    private float health = -1;
    private String healthText = "";
    private int extraRows;
    private double phase;
    private long lastFrame;
    private float flash;
    private int lastHurtTime;
    private float appear;
    private float beat;

    public LowHpFeature() {
        super("lowhp", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        shown.set(0);
        phase = 0;
        lastFrame = 0;
        flash = 0;
        lastHurtTime = 0;
        services.require(Hud.class).show(HudElements.LOW_HP, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.LOW_HP);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            critical = false;
            return;
        }
        float max = Math.max(1, player.getMaxHealth());
        float now = Math.max(0, player.getHealth()) + player.getAbsorptionAmount();
        if (now != health) {
            health = now;
            healthText = text(now);
        }
        float share = Math.clamp(health / max, 0, 1);
        float limit = threshold.get() / 100;
        critical = player.isAlive() && !player.isSpectator() && !player.isCreative() && share <= limit;
        severity = limit <= 0 ? 1 : Math.clamp(1 - share / limit, 0, 1);
        extraRows = Math.clamp((int) Math.ceil((player.getMaxHealth() + player.getAbsorptionAmount()) / 20) - 1, 0, 4);
    }

    @Override
    public void frame(long nowNanos) {
        long nowMillis = nowNanos / 1_000_000;
        float step = lastFrame == 0 ? 0 : (float) ((nowNanos - lastFrame) / 1.0e9);
        lastFrame = nowNanos;
        step = Math.clamp(step, 0, MAX_STEP);
        if (critical && shown.target() < 1) {
            shown.to(1, IN, Tween.OUT_QUAD, nowMillis);
        } else if (!critical && shown.target() > 0) {
            shown.to(0, OUT, Tween.OUT_QUAD, nowMillis);
        }
        phase += step * (1 + RATE * severity);
        boolean wrapped = phase >= 1;
        phase %= 1;
        Minecraft minecraft = Minecraft.getInstance();
        if (wrapped && critical && heartbeat.get()) {
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.WARDEN_HEARTBEAT,
                1.2f + 0.4f * severity, volume.get()));
        }
        LocalPlayer player = minecraft.player;
        int hurtTime = player == null ? 0 : player.hurtTime;
        if (hurtTime > lastHurtTime) {
            flash = 1;
        }
        lastHurtTime = hurtTime;
        flash = Math.max(0, flash - step * FLASH_FADE);
        appear = shown.value(nowMillis);
        beat = Math.clamp(wave(phase) + flash, 0, 1);
    }

    /** Health as the reference writes it: rounded to a tenth, without the decimal when it is whole. */
    static String text(float health) {
        float tenths = Math.round(health * 10) / 10.0f;
        return Math.abs(tenths - Math.round(tenths)) < 0.05f ? String.valueOf(Math.round(tenths))
            : String.format(java.util.Locale.ROOT, "%.1f", tenths);
    }

    /** The reference's beat: a stroke at the start of the cycle and a weaker one 0.24 later. */
    static float wave(double phase) {
        return (float) Math.min(1, stroke(phase, 0, 0.055) + 0.55 * stroke(phase, 0.24, 0.06));
    }

    /** A Gaussian bump of width {@code sigma} round {@code centre}, wrapping round the cycle. */
    private static double stroke(double phase, double centre, double sigma) {
        double distance = phase - centre;
        distance -= Math.floor(distance + 0.5);
        return Math.exp(-(distance * distance) / (2 * sigma * sigma));
    }

    @Override
    public boolean hasContent() {
        return critical || shown.value(System.currentTimeMillis()) > 0.01f;
    }

    @Override
    public Placement placement() {
        return placement.value();
    }

    @Override
    public boolean heart() {
        return heart.get();
    }

    @Override
    public boolean edges() {
        return edges.get();
    }

    @Override
    public float edgeStrength() {
        return edgeStrength.get();
    }

    @Override
    public float appear() {
        return appear;
    }

    @Override
    public float beat() {
        return beat;
    }

    @Override
    public float severity() {
        return severity;
    }

    @Override
    public CharSequence health() {
        return healthText;
    }

    @Override
    public int extraHeartRows() {
        return extraRows;
    }
}
