package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Style6BlurSetting;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.InfoCardView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.render.WorldText;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Style 6's TNT Timer: the seconds left on a primed TNT's fuse, pulsing faster and turning red over
 * the last four seconds (style 6: rate 2 + 6d Hz, swell 0.08 + 0.22d, red (255, 255(1 - d), 255(1 - d))
 * with d the danger). Style 6 shows it once at the bottom of the screen for every TNT within 8 blocks,
 * walls or not; here each label stands over its own TNT, only while the TNT is in plain sight and at
 * most 20 blocks away, so it reveals nothing hidden.
 *
 * <p>The 2.0 reference also has the timer as a HUD card: a TNT icon, the seconds on the nearest fuse in
 * sight and, from the second one, how many are in sight (ADR-0251). The card takes the same TNT and the
 * same limits as the labels, and is a setting of this feature, not a second one.
 */
public final class TntTimerFeature extends Feature implements WorldRender.Listener, InfoCardView {

    private static final double MAX_RANGE = MarkRange.BLOCKS;

    private final FloatSetting range = settings().steppedFloat("range", 8f, 2f, MarkRange.BLOCKS, 1f);
    private final Style6BlurSetting style6Blur = new Style6BlurSetting(settings());
    private final FloatSetting size = settings().steppedFloat("size", 0.03f, 0.012f, 0.08f, 0.001f);
    private final BooleanSetting card = settings().bool("card", true);
    private final FloatSetting cardScale = settings().when(card::get).steppedFloat("cardscale", 1.0f, 0.8f, 2.0f, 0.1f);
    private final WorldText text = new WorldText();
    private final java.util.Map<String, WorldText.Label> labels = new java.util.HashMap<>();
    private final Tween shown = new Tween(0);
    private WorldRender world;
    private long lastFrame;
    private double phase;
    /** What the last frame saw, kept while the card fades out: the nearest fuse in seconds and how many TNT. */
    private float cardSeconds;
    private int cardCount;
    private boolean cardLive;
    private float appear;

    public TntTimerFeature() {
        super("tnttimer", FeatureCategory.VISUALS);
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        style6Blur.install(services);
    }

    @Override
    public boolean style6Blur() {
        return style6Blur.get();
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        world = services.get(WorldRender.class).orElse(null);
        if (world != null) {
            world.addListener(this);
        }
        cardLive = false;
        cardCount = 0;
        cardSeconds = 4;
        appear = 0;
        shown.set(0);
        services.get(Hud.class).ifPresent(hud -> hud.show(HudElements.TNT_TIMER, this));
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        world = null;
        services.get(Hud.class).ifPresent(hud -> hud.hide(HudElements.TNT_TIMER));
        cardLive = false;
    }

    /** The danger of a fuse with {@code seconds} left: 0 from four seconds up, 1 at the blast. */
    static float danger(float seconds) {
        return 1 - Math.min(Math.max(seconds, 0), 4) / 4;
    }

    /** The label's colour at {@code danger}, as style 6 tints its timer. */
    static int color(float danger) {
        int fade = Math.round(255 * (1 - danger));
        return 0xFF000000 | 255 << 16 | fade << 8 | fade;
    }

    static String label(float seconds) {
        return String.format(java.util.Locale.ROOT, "%.1fs", Math.max(seconds, 0));
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (mc.level == null || player == null) {
            return;
        }
        double limit = Math.min(range.get(), MAX_RANGE);
        long now = System.nanoTime();
        double step = lastFrame == 0 ? 0 : Math.min((now - lastFrame) / 1e9, 0.1);
        lastFrame = now;
        float nearest = Float.MAX_VALUE;
        int count = 0;
        Vec3 eye = player.getEyePosition(context.partialTick());
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof PrimedTnt tnt) || entity.isRemoved()) {
                continue;
            }
            Vec3 at = tnt.getPosition(context.partialTick());
            Vec3 middle = at.add(0, tnt.getBbHeight() / 2, 0);
            if (middle.distanceToSqr(eye) > limit * limit || !inSight(mc, player, eye, middle)) {
                continue;
            }
            float seconds = tnt.getFuse() / 20f;
            nearest = Math.min(nearest, seconds);
            count++;
            draw(context, mc, at.add(0, tnt.getBbHeight() + 0.45, 0), seconds);
        }
        cardLive = nearest != Float.MAX_VALUE;
        if (cardLive) {
            cardSeconds = nearest;
            cardCount = count;
        }
        if (nearest != Float.MAX_VALUE) {
            phase = (phase + step * (2 + danger(nearest) * 6) * Math.PI * 2) % (Math.PI * 2);
        }
    }

    private static boolean inSight(Minecraft mc, LocalPlayer player, Vec3 eye, Vec3 target) {
        return mc.level.clip(new ClipContext(eye, target, ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, player))
            .getType() == HitResult.Type.MISS;
    }

    private void draw(WorldRender.Context context, Minecraft mc, Vec3 anchor, float seconds) {
        float danger = danger(seconds);
        float pulse = (float) (Math.sin(phase) + 1) / 2;
        float swell = 1 + (0.08f + 0.22f * danger) * pulse;
        Vec3 view = context.camera();
        var pose = context.pose();
        pose.pushPose();
        try {
            pose.translate(anchor.x - view.x, anchor.y - view.y, anchor.z - view.z);
            pose.mulPose(mc.gameRenderer.getMainCamera().rotation());
            float scale = size.get() * swell;
            pose.scale(scale, -scale, scale);
            String shown = label(seconds);
            if (labels.size() > 128) {
                labels.clear();
            }
            WorldText.Label prepared = labels.computeIfAbsent(shown, value -> WorldText.prepare(mc.font, value));
            int alpha = Math.round(255 * (0.55f + 0.45f * pulse));
            text.draw(prepared, pose.last().pose(), context.buffers(), alpha << 24 | color(danger) & 0xFFFFFF);
        } finally {
            pose.popPose();
        }
    }

    @Override
    public void frame(long nowMillis) {
        double target = card.get() && cardLive ? 1 : 0;
        if (shown.target() != target) {
            shown.to(target, target > 0 ? 0.15 : 0.3, Tween.OUT_QUART, nowMillis);
        }
        appear = shown.value(nowMillis);
    }

    /** Drawn while a TNT is in sight and while the card fades out; {@link #frame} keeps the fade. */
    @Override
    public boolean hasContent() {
        return card.get() && cardLive || appear > 0;
    }

    @Override
    public float appear() {
        return appear;
    }

    @Override
    public ItemStack icon() {
        return TNT;
    }

    private static final ItemStack TNT = new ItemStack(Items.TNT);

    @Override
    public String value() {
        return label(cardSeconds);
    }

    @Override
    public String detail() {
        return cardCount > 1 ? "x" + cardCount : "";
    }

    @Override
    public float danger() {
        return danger(cardSeconds);
    }

    @Override
    public float scale() {
        return cardScale.get();
    }
}
