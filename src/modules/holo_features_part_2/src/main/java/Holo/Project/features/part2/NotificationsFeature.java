/**
 * Notifications HUD feature — in-game popup notifications (S015 NotifSystem).
 *
 * <h2>1:1 маппинг оригинала:</h2>
 * <pre>
 * modules/hud/Notifications.java     →  NotificationsFeature (Feature, 0 настроек)
 * draggables/Notifications.java      →  NotificationsFeature (HudElement) + NotificationsHudRenderer
 *
 * super("Notifications", 0, 50, 100, 15, true)  →  defaultX=0, defaultY=50, canDrag=true
 *
 * list (List&lt;Notification&gt;)           →  notifications (synchronized List&lt;NotificationEntry&gt;)
 * addList(String, long)               →  addNotification(String, long)       (S015 API)
 * addList(Text, long)                 →  addNotification(Text, long)          (S015 API)
 * addList(Text, long, SoundEvent)     →  addNotification(Text, long, Sound)   (S015 API)
 * tick(): remove expired/backwards    →  onTick(): same logic 1:1
 * setScreen(ChatScreen) → example     →  onTick(): detect chat open 1:1
 * list.size() > 12 → removeFirst()    →  size > 12 → remove(0) 1:1
 * sort(comparingDouble(-removeTime))  →  sort(comparingLong(-removeTime)) 1:1
 * </pre>
 *
 * <h2>S015 — NotifSystem:</h2>
 * <p>This class IS the S015 service. Register via
 * {@code ctx.services().register(NotificationsHudSettings.class, this)}.
 * Other features post notifications:
 * {@code services.get(NotificationsHudSettings.class).ifPresent(s -> s.addNotification(...))}.
 * </p>
 *
 * <h2>No mixin required:</h2>
 * <p>Screen change detection via polling in {@code onTick()} — no packet interception needed.
 * This matches the original {@code setScreen(SetScreenEvent)} event pattern.</p>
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
import Holo.Project.api.feature.settings.NotificationEntry;
import Holo.Project.api.feature.settings.NotificationsHudSettings;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class NotificationsFeature implements Feature, HudElement, NotificationsHudSettings {

    // ══════════════════════════════════════════════════════════════════════════
    // DEFAULT POSITION (1:1: super("Notifications", 0, 50, 100, 15, true))
    // ══════════════════════════════════════════════════════════════════════════

    private static final int DEFAULT_X = 0;
    private static final int DEFAULT_Y = 50;

    /**
     * Maximum notification list size.
     * 1:1 with original: {@code if (this.list.size() > 12) this.list.removeFirst()}.
     */
    private static final int MAX_NOTIFICATIONS = 12;

    // ══════════════════════════════════════════════════════════════════════════
    // NOTIFICATION STATE
    // Thread-safe via synchronized(notifications) — game thread writes, render thread reads.
    // ══════════════════════════════════════════════════════════════════════════

    /** Active notification list. 1:1 with original {@code List<Notification> list}. */
    private final List<NotificationEntry> notifications = new ArrayList<>();

    // ══════════════════════════════════════════════════════════════════════════
    // SERVICES
    // ══════════════════════════════════════════════════════════════════════════

    @Nullable private MinecraftClient  client;
    @Nullable private AnimationFactory animationFactory;
    private boolean hudManagerAvailable;

    // ══════════════════════════════════════════════════════════════════════════
    // SCREEN CHANGE TRACKING
    // Used to replicate original setScreen(SetScreenEvent) → addList("Пример Уведомления")
    // ══════════════════════════════════════════════════════════════════════════

    /** Previous tick's chat-screen state. */
    private boolean prevScreenWasChat;

    // ══════════════════════════════════════════════════════════════════════════
    // SETTINGS (0 custom settings — only inherited enabled toggle)
    // ══════════════════════════════════════════════════════════════════════════

    private final NotificationsSettings settings = new NotificationsSettings();

    // ══════════════════════════════════════════════════════════════════════════
    // FEATURE — identity
    // ══════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String id()           { return "notifications"; }
    @Override @NotNull public String displayName()  { return "Notifications"; }
    @Override @NotNull public String description()  { return "In-game popup notifications (S015 NotifSystem)"; }
    @Override @NotNull public FeatureCategory category() { return FeatureCategory.CLIENT; }
    @Override @NotNull public FeatureSettings settings() { return settings; }

    // ══════════════════════════════════════════════════════════════════════════
    // HUD ELEMENT — identity & geometry
    // ══════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String elementId()           { return "notifications"; }
    @Override @NotNull public String elementDisplayName()  { return "Notifications"; }

    /**
     * canDrag = true — 1:1 with original {@code super("Notifications", 0, 50, 100, 15, true)}.
     */
    @Override public boolean canDrag() { return true; }

    @Override public int defaultX() { return DEFAULT_X; }
    @Override public int defaultY() { return DEFAULT_Y; }

    /**
     * Fixed width 100 — 1:1 with original constructor (width param = 100).
     * Actual notification width is dynamic and computed per-notification in the renderer.
     */
    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        return 100;
    }

    /**
     * Fixed row height 15 — 1:1 with original constructor (height param = 15).
     * Total HUD height is computed by the renderer (stack of notifications).
     */
    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        return 15;
    }

    /**
     * Visible when at least one notification is active.
     * 1:1 behaviour: element appears when notifications exist.
     */
    @Override
    public boolean isVisible() {
        if (client == null || client.player == null) return false;
        if (!settings.enabled().isEnabled()) return false;
        synchronized (notifications) {
            return !notifications.isEmpty();
        }
    }

    /** Vanilla fallback — active HUD theme provides {@code NotificationsHudRenderer}. */
    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {}

    // ══════════════════════════════════════════════════════════════════════════
    // FEATURE — lifecycle
    // ══════════════════════════════════════════════════════════════════════════

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        client           = ctx.client();
        animationFactory = ctx.services().require(AnimationFactory.class);

        // Register S015 service — other features can post notifications via this interface
        ctx.services().register(NotificationsHudSettings.class, this);

        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("NotificationsFeature: HudManagerService not found — HUD element will not render");
            return;
        }
        hudManager.register(this);
        hudManagerAvailable = true;
        HoloLogger.info("NotificationsFeature: registered in HudManager; S015 NotifSystem service ready");
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        synchronized (notifications) {
            notifications.clear();
        }
        prevScreenWasChat = false;
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        if (client == null || client.player == null) {
            synchronized (notifications) {
                notifications.clear();
            }
            return;
        }

        boolean currentScreenIsChat = client.currentScreen instanceof ChatScreen;

        // 1:1 with original setScreen(SetScreenEvent e): when ChatScreen opens → example notification
        if (currentScreenIsChat && !prevScreenWasChat) {
            addNotification(Text.literal("Пример Уведомления"), Long.MAX_VALUE);
        }
        prevScreenWasChat = currentScreenIsChat;

        synchronized (notifications) {
            long now = System.currentTimeMillis();

            // 1:1 with original tick() forEach:
            // expired || (isExampleNotif && !isChat) → setDirection(BACKWARDS)
            for (NotificationEntry notif : notifications) {
                boolean expired = now > notif.removeTime();
                boolean isExampleAndChatClosed =
                        notif.text().getString().contains("Пример Уведомления") && !currentScreenIsChat;
                if (expired || isExampleAndChatClosed) {
                    notif.anim().setDirection(Direction.BACKWARDS);
                }
            }

            // 1:1 with original: list.removeIf(notif -> notif.anim.isFinished(BACKWARDS))
            notifications.removeIf(n -> n.anim().isFinished(Direction.BACKWARDS));
        }
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering delegated to active HUD theme (NotificationsHudRenderer)
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        synchronized (notifications) {
            notifications.clear();
        }
        prevScreenWasChat = false;
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (!hudManagerAvailable) return HealthStatus.failed("HudManagerService not available");
        return HealthStatus.ok();
    }

    // ══════════════════════════════════════════════════════════════════════════
    // NOTIFICATIONS HUD SETTINGS — S015 service implementation
    // ══════════════════════════════════════════════════════════════════════════

    /** 1:1 with original {@code addList(String text, long removeTime)}. */
    @Override
    public void addNotification(@NotNull String text, long removeTimeMs) {
        addNotification(Text.literal(text), removeTimeMs, null);
    }

    /** 1:1 with original {@code addList(Text text, long removeTime)}. */
    @Override
    public void addNotification(@NotNull Text text, long removeTimeMs) {
        addNotification(text, removeTimeMs, null);
    }

    /**
     * 1:1 with original {@code addList(Text text, long removeTime, SoundEvent sound)}.
     *
     * <p>Animation: {@code new DecelerateAnimation().setMs(300).setValue(1.0)}
     * → {@code animationFactory.decelerate(300)} set FORWARDS.</p>
     */
    @Override
    public void addNotification(@NotNull Text text, long removeTimeMs, @Nullable SoundEvent sound) {
        if (animationFactory == null) return;

        Animation anim = animationFactory.decelerate(300);
        anim.setDirection(Direction.FORWARDS);

        // removeTime: absolute epoch ms (or MAX_VALUE for persistent)
        long removeTime = removeTimeMs == Long.MAX_VALUE
                ? Long.MAX_VALUE
                : System.currentTimeMillis() + removeTimeMs;

        NotificationEntry entry = new NotificationEntry(text, anim, removeTime);

        synchronized (notifications) {
            notifications.add(entry);
            // 1:1 with original: if (this.list.size() > 12) this.list.removeFirst()
            if (notifications.size() > MAX_NOTIFICATIONS) {
                notifications.remove(0);
            }
            // 1:1 with original: list.sort(Comparator.comparingDouble(notif -> -notif.removeTime))
            notifications.sort(Comparator.comparingLong(n -> -n.removeTime()));
        }

        // TODO S010: SoundManager.playSound(sound) when SoundManager service is available
    }

    /**
     * Returns a thread-safe immutable snapshot for rendering.
     * 1:1 with original {@code list} field accessed in {@code drawDraggable()}.
     */
    @Override
    @NotNull
    public List<NotificationEntry> notifications() {
        synchronized (notifications) {
            return List.copyOf(notifications);
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    // INNER SETTINGS CLASS (0 custom settings)
    // ══════════════════════════════════════════════════════════════════════════

    private static final class NotificationsSettings extends AbstractFeatureSettings {
        // 0 custom settings — enabled() toggle is inherited from AbstractFeatureSettings
    }
}
