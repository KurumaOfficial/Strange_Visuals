/**
 * PlayerInfo HUD feature — BPS / TPS / XYZ info panel.
 *
 * <p>Displays a horizontal or vertical panel at the bottom of the screen
 * showing speed (BPS), server tick rate (TPS), and player coordinates (XYZ).</p>
 *
 * <h2>1:1 маппинг оригинала:</h2>
 * <pre>
 * modules/hud/PlayerInfo.java (Module)    →  PlayerInfoFeature (Feature + HudElement)
 * draggables/PlayerInfo.java              →  PlayerInfoHudRenderer (holo_hud_theme_1)
 * super("PlayerInfo", 3, 0, 92, 16, false) → defaultX=3, defaultY=0, canDrag=false
 *
 * position            SelectSetting  "Horizontal"|"Vertical"  default="Horizontal"
 * style               SelectSetting  "Mono"|"Split"           default="Split"
 * showBackground      BooleanSetting                          default=true
 * coloredSeparators   BooleanSetting  visible: Horizontal+Mono  default=false
 * separatorGradient   BooleanSetting  visible: coloredSep+H+M   default=false
 * playerInfoComponents MultiSelect    BPS/TPS/XYZ              default=all
 * </pre>
 *
 * <h2>TPS tracking (1:1 оригинал):</h2>
 * <p>Raw TPS = clamp(20 * 1e9 / deltaNanos, 0, 20) — identical to original
 * {@code ServerUtil.packet()} intercept of {@code WorldTimeUpdateS2CPacket}.
 * Smoothed each tick via {@code interpolate(smoothed, raw)} — identical to
 * original {@code TPSComponent.tick()}.</p>
 *
 * <h2>BPS tracking (1:1 оригинал):</h2>
 * <p>BPS = sqrt(dx² + dy² + dz²) × 20 per tick — identical to original
 * {@code BPSComponent.render()} using {@code entity.squaredDistanceTo(prevPos) * 20}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part2;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.AnimationFactory;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiSelectSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.PlayerInfoHudSettings;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.features.part2.playerinfo.PlayerInfoComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;

public final class PlayerInfoFeature implements Feature, HudElement, PlayerInfoHudSettings {

    // ══════════════════════════════════════════════════════════════════════════
    // DEFAULT POSITION (1:1: super("PlayerInfo", 3, 0, 92, 16, false))
    // ══════════════════════════════════════════════════════════════════════════

    /** Default X from original constructor: super("PlayerInfo", 3, 0, ...). */
    private static final int DEFAULT_X = 3;

    /**
     * Default Y = 0; renderer auto-positions to bottom of screen each frame,
     * overriding this value — identical to original's {@code setY(screenH - 24)} pattern.
     */
    private static final int DEFAULT_Y = 0;

    // ══════════════════════════════════════════════════════════════════════════
    // TPS TRACKING (1:1 оригинал: ServerUtil.packet)
    // ══════════════════════════════════════════════════════════════════════════

    /** Nanosecond timestamp of the last WorldTimeUpdateS2CPacket. 0 = not yet received. */
    private volatile long lastTpsNano = 0L;

    /** Raw TPS from the latest packet (not smoothed). Volatile: written by network thread, read in tick. */
    private volatile float rawTps = 20.0f;

    /** Smoothed TPS — lerped towards rawTps every tick. Volatile: written in tick, read in render. */
    private volatile float smoothedTps = 20.0f;

    // ══════════════════════════════════════════════════════════════════════════
    // BPS TRACKING (1:1 оригинал: BPSComponent.render → entity.prevX/Y/Z)
    // ══════════════════════════════════════════════════════════════════════════

    private double prevPlayerX = 0.0;
    private double prevPlayerY = 0.0;
    private double prevPlayerZ = 0.0;
    private boolean prevPosInitialised = false;

    /** Smoothed BPS — lerped towards rawBps every tick. */
    private volatile float smoothedBps = 0.0f;

    // ══════════════════════════════════════════════════════════════════════════
    // XYZ (1:1 оригинал: XYZComponent.tick → mc.player.getBlockPos())
    // ══════════════════════════════════════════════════════════════════════════

    private volatile int lastX = 0;
    private volatile int lastY = 0;
    private volatile int lastZ = 0;

    // ══════════════════════════════════════════════════════════════════════════
    // CHAT-HIDE ANIMATION (Vertical mode, 1:1 оригинал: chatHideAnimation DecelerateAnimation 250ms)
    // ══════════════════════════════════════════════════════════════════════════

    @Nullable private Animation chatHideAnim;

    // ══════════════════════════════════════════════════════════════════════════
    // SERVICES
    // ══════════════════════════════════════════════════════════════════════════

    @Nullable private MinecraftClient client;
    private boolean hudManagerAvailable;

    // ══════════════════════════════════════════════════════════════════════════
    // SETTINGS
    // ══════════════════════════════════════════════════════════════════════════

    private final PlayerInfoSettings settings = new PlayerInfoSettings();

    // ══════════════════════════════════════════════════════════════════════════
    // FEATURE — identity
    // ══════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String id()          { return "player_info"; }
    @Override @NotNull public String displayName() { return "PlayerInfo"; }
    @Override @NotNull public String description()  { return "BPS / TPS / XYZ info panel"; }
    @Override @NotNull public FeatureCategory category() { return FeatureCategory.CLIENT; }
    @Override @NotNull public FeatureSettings settings()  { return settings; }

    // ══════════════════════════════════════════════════════════════════════════
    // HUD ELEMENT — identity & geometry
    // ══════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String elementId()          { return "player_info"; }
    @Override @NotNull public String elementDisplayName() { return "PlayerInfo"; }

    /**
     * canDrag = false — 1:1 with original super("PlayerInfo", 3, 0, 92, 16, false).
     * The renderer auto-positions the element to the bottom of the screen each frame.
     */
    @Override public boolean canDrag() { return false; }

    @Override public int defaultX() { return DEFAULT_X; }
    @Override public int defaultY() { return DEFAULT_Y; }

    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        // Approximate; actual width is computed dynamically by the renderer
        return 92;
    }

    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        return 16;
    }

    @Override
    public boolean isVisible() {
        return client != null
            && client.player != null
            && settings.enabled().isEnabled();
    }

    /** Vanilla fallback — active HUD theme provides PlayerInfoHudRenderer. */
    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {}

    // ══════════════════════════════════════════════════════════════════════════
    // FEATURE — lifecycle
    // ══════════════════════════════════════════════════════════════════════════

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        client = ctx.client();

        // Register as PlayerInfoHudSettings service so renderer + mixin can access us
        ctx.services().register(PlayerInfoHudSettings.class, this);

        // Create chat-hide animation (Vertical mode, 1:1 original DecelerateAnimation 250ms)
        AnimationFactory animFactory = ctx.services().get(AnimationFactory.class).orElse(null);
        if (animFactory != null) {
            chatHideAnim = animFactory.decelerate(250);
            chatHideAnim.setValue(1.0);
        } else {
            HoloLogger.warn("PlayerInfoFeature: AnimationFactory unavailable — chat-hide animation disabled");
        }

        // Register in HudManager
        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("PlayerInfoFeature: HudManagerService not found — HUD element will not render");
            return;
        }
        hudManager.register(this);
        hudManagerAvailable = true;
        HoloLogger.info("PlayerInfoFeature: registered in HudManager");
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        resetTracking();
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        if (client == null || client.player == null) return;
        tickBps();
        tickXyz();
        tickTpsSmoothing();
        tickChatAnimation();
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering delegated to active HUD theme (PlayerInfoHudRenderer)
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        resetTracking();
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (!hudManagerAvailable) return HealthStatus.failed("HudManagerService not available");
        return HealthStatus.ok();
    }

    // ══════════════════════════════════════════════════════════════════════════
    // PLAYER INFO HUD SETTINGS — settings accessors
    // ══════════════════════════════════════════════════════════════════════════

    @Override public boolean isVertical()       { return "Vertical".equals(settings.position.value()); }
    @Override public boolean isSplitStyle()      { return "Split".equals(settings.style.value()); }
    @Override public boolean showBackground()    { return settings.showBackground.isEnabled(); }
    @Override public boolean coloredSeparators() { return settings.coloredSeparators.isEnabled(); }
    @Override public boolean separatorGradient() { return settings.separatorGradient.isEnabled(); }
    @Override public boolean isBpsEnabled()      { return settings.playerInfoComponents.isSelected(PlayerInfoComponent.BPS); }
    @Override public boolean isTpsEnabled()      { return settings.playerInfoComponents.isSelected(PlayerInfoComponent.TPS); }
    @Override public boolean isXyzEnabled()      { return settings.playerInfoComponents.isSelected(PlayerInfoComponent.XYZ); }

    // ══════════════════════════════════════════════════════════════════════════
    // PLAYER INFO HUD SETTINGS — live data accessors
    // ══════════════════════════════════════════════════════════════════════════

    @Override public float smoothedBps() { return smoothedBps; }
    @Override public float smoothedTps() { return smoothedTps; }
    @Override public int lastX()         { return lastX; }
    @Override public int lastY()         { return lastY; }
    @Override public int lastZ()         { return lastZ; }

    @Override
    public float chatHideAlpha() {
        if (chatHideAnim == null) return 1.0f;
        return chatHideAnim.getOutputFloat();
    }

    // ══════════════════════════════════════════════════════════════════════════
    // PLAYER INFO HUD SETTINGS — events
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Called by MixinClientPlayNetworkHandler when WorldTimeUpdateS2CPacket is received.
     *
     * <p>1:1 with original {@code ServerUtil.packet(PacketEvent e)}:<br>
     * {@code rawTPS = clamp(20 * 1e9 / deltaNanos, 0, 20)} using System.nanoTime().</p>
     */
    @Override
    public void onWorldTimeUpdate() {
        long now = System.nanoTime();
        if (lastTpsNano != 0L) {
            float computed = 20.0f * (1_000_000_000f / (float)(now - lastTpsNano));
            rawTps = MathHelper.clamp(computed, 0.0f, 20.0f);
        }
        lastTpsNano = now;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // TICK HELPERS
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Updates smoothed BPS.
     * 1:1 with original BPSComponent.render(): sqrt(entity.squaredDistanceTo(prevPos)) * 20.
     */
    private void tickBps() {
        if (client == null || client.player == null) return;
        double px = client.player.getX();
        double py = client.player.getY();
        double pz = client.player.getZ();

        if (prevPosInitialised) {
            double dx = px - prevPlayerX;
            double dy = py - prevPlayerY;
            double dz = pz - prevPlayerZ;
            float rawBps = (float)(Math.sqrt(dx * dx + dy * dy + dz * dz) * 20.0);
            smoothedBps = interpolate(smoothedBps, rawBps);
        } else {
            prevPosInitialised = true;
        }

        prevPlayerX = px;
        prevPlayerY = py;
        prevPlayerZ = pz;
    }

    /**
     * Updates lastX/Y/Z.
     * 1:1 with original XYZComponent.tick(): lastPos = mc.player.getBlockPos().
     */
    private void tickXyz() {
        if (client == null || client.player == null) return;
        BlockPos pos = client.player.getBlockPos();
        lastX = pos.getX();
        lastY = pos.getY();
        lastZ = pos.getZ();
    }

    /**
     * Smooths TPS towards rawTps every tick.
     * 1:1 with original TPSComponent.tick(): tpsValue = MathUtil.interpolate(tpsValue, ServerUtil.TPS).
     */
    private void tickTpsSmoothing() {
        smoothedTps = interpolate(smoothedTps, rawTps);
    }

    /**
     * Updates the chat-hide animation direction.
     * 1:1 with original: chatHideAnimation.setDirection(isChatOpen ? BACKWARDS : FORWARDS).
     */
    private void tickChatAnimation() {
        if (chatHideAnim == null || client == null) return;
        boolean chatOpen = client.currentScreen instanceof ChatScreen;
        chatHideAnim.setDirection(chatOpen ? Direction.BACKWARDS : Direction.FORWARDS);
    }

    /** Linear interpolation with factor 0.3 per tick — mirrors original MathUtil.interpolate(). */
    private static float interpolate(float current, float target) {
        return current + (target - current) * 0.3f;
    }

    private void resetTracking() {
        rawTps = 20.0f;
        smoothedTps = 20.0f;
        smoothedBps = 0.0f;
        lastTpsNano = 0L;
        prevPosInitialised = false;
        lastX = 0;
        lastY = 0;
        lastZ = 0;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // INNER SETTINGS CLASS
    // ══════════════════════════════════════════════════════════════════════════

    private final class PlayerInfoSettings extends AbstractFeatureSettings {

        /**
         * position — "Horizontal" | "Vertical", default="Horizontal".
         * 1:1 with original: position.value("Horizontal","Vertical").selected("Horizontal").
         */
        final SelectSettingImpl<String> position = register(new SelectSettingImpl<>(
            "position",
            "Position",
            "Display components horizontally (row) or vertically (column)",
            "Horizontal",
            List.of("Horizontal", "Vertical")
        ));

        /**
         * style — "Mono" | "Split", default="Split".
         * 1:1 with original: style.value("Mono","Split").selected("Split").
         */
        final SelectSettingImpl<String> style = register(new SelectSettingImpl<>(
            "style",
            "Style",
            "All components in one box (Mono) or each component in its own box (Split)",
            "Split",
            List.of("Mono", "Split")
        ));

        /**
         * showBackground — default=true.
         * 1:1 with original: showBackground.setValue(true).
         */
        final BooleanSettingImpl showBackground = register(new BooleanSettingImpl(
            "show_background",
            "Show Background",
            "Draw a semi-transparent background box",
            true
        ));

        /**
         * coloredSeparators — default=false.
         * visible: Horizontal AND Mono. 1:1 with original visibility lambda.
         */
        final BooleanSettingImpl coloredSeparators = register(createColoredSeparators());

        /**
         * separatorGradient — default=false.
         * visible: coloredSeparators AND Horizontal AND Mono. 1:1 with original.
         */
        final BooleanSettingImpl separatorGradient = register(createSeparatorGradient());

        /**
         * playerInfoComponents — BPS/TPS/XYZ all selected by default.
         * 1:1 with original: playerInfoComponents.value("BPS","TPS","XYZ").selected("BPS","TPS","XYZ").
         */
        final MultiSelectSettingImpl<PlayerInfoComponent> playerInfoComponents = register(
            new MultiSelectSettingImpl<>(
                "player_info_components",
                "Components",
                "Which info panels to show",
                PlayerInfoComponent.class,
                EnumSet.allOf(PlayerInfoComponent.class)
            )
        );

        private BooleanSettingImpl createColoredSeparators() {
            BooleanSettingImpl s = new BooleanSettingImpl(
                "colored_separators",
                "Colored Separators",
                "Draw separator lines in the client accent colour (Horizontal+Mono only)",
                false
            );
            // visible: !Vertical && Mono
            s.visibleWhen(() -> !position.value().equals("Vertical")
                && style.value().equals("Mono"));
            return s;
        }

        private BooleanSettingImpl createSeparatorGradient() {
            BooleanSettingImpl s = new BooleanSettingImpl(
                "separator_gradient",
                "Separator Gradient",
                "Animate the separator colour as a cycling gradient",
                false
            );
            // visible: coloredSeparators && !Vertical && Mono
            s.visibleWhen(() -> coloredSeparators.isEnabled()
                && !position.value().equals("Vertical")
                && style.value().equals("Mono"));
            return s;
        }
    }
}
