package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.command.CommandManager;
import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.LegacyEasing;
import kotakbaz.rain.ui.animation.ValueAnimation;
import kotakbaz.rain.ui.animation.easing.StandardAccelerateEasingAdapter;
import kotakbaz.rain.ui.hud.DraggableElement;
import kotakbaz.rain.ui.hud.HudElements;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class NotifyModule extends ClientModule {
    @NotNull public static final NotifyModule INSTANCE;
    @NotNull private static final Color enabledColor;
    @NotNull private static final List<NotifyModuleMessageNotification> remoteNotifications;
    private static boolean defaultPositionResolved;
    private static final long REMOTE_ACTION_VISIBLE_DURATION_MS = 10000L;
    @NotNull private static final String TIME_ICON = "S";
    private static final int MAX_REMOTE_NOTIFICATIONS = 5;
    @NotNull private static AnimationUtil previewAnimation;
    @NotNull private static final Color dividerColor;
    @NotNull private static final Color disabledColor;
    private static final long CONTENT_ANIMATION_MS = 220L;
    @NotNull private static final DraggableElement draggable;
    @NotNull private static final String PREVIEW_TEXT = "Пример уведомления";
    private static final long REMOTE_VISIBLE_DURATION_MS = 6000L;
    private static final long STACK_MOVE_DURATION_MS = 260L;
    private static final long ENTER_DURATION_MS = 360L;
    @NotNull private static final List<NotifyModuleNotificationEntry> notifications;
    @NotNull private static final String REMOTE_NOTIFICATION_PREFIX = "RemoteNotification:";
    private static final long EXIT_DURATION_MS = 260L;
    private static final long VISIBLE_DURATION_MS = 2000L;

    public final void showRemoteNotification(
            long l,
            @NotNull String string,
            @NotNull String string2,
            @NotNull String string3,
            @Nullable String string4,
            @Nullable String string5) {
        List<NotifyModuleMessageSegment> list;
        Intrinsics.checkNotNullParameter(string, "title");
        Intrinsics.checkNotNullParameter(string2, "message");
        Intrinsics.checkNotNullParameter(string3, "level");
        String string6 = this.compactText(string, 28);
        Pair<String, String> pair = this.validatedRemoteAction(string4, string5);
        String actionLabel;
        int n =
                pair != null && (actionLabel = pair.getFirst()) != null
                        ? actionLabel.length() + 3
                        : 0;
        int n2 = RangesKt.coerceAtLeast(96 - string6.length() - n, 32);
        String string7 = this.compactText(string2, n2);
        if (((CharSequence) string6).length() == 0 || ((CharSequence) string7).length() == 0) {
            return;
        }
        List<NotifyModuleMessageSegment> list2 = list = CollectionsKt.createListBuilder();
        boolean bl = false;
        list2.add(
                new NotifyModuleMessageSegment(
                        string6, INSTANCE.remoteLevelColor(string3), false, 4, null));
        list2.add(new NotifyModuleMessageSegment(": ", null, false, 6, null));
        list2.add(new NotifyModuleMessageSegment(string7, null, false, 6, null));
        if (pair != null) {
            list2.add(new NotifyModuleMessageSegment(" \u00b7 ", null, false, 6, null));
            list2.add(new NotifyModuleMessageSegment(pair.getFirst(), null, true, 2, null));
        }
        List list3 = CollectionsKt.build(list);
        MinecraftAccess.getMc()
                .getSoundManager()
                .play(
                        PositionedSoundInstance.ui(
                                SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f));
        long l2 = System.currentTimeMillis();
        CollectionsKt.removeAll(
                remoteNotifications,
                arg_0 -> NotifyModule.showRemoteNotification$lambda$1(l2, arg_0));
        while (remoteNotifications.size() >= 5) {
            remoteNotifications.removeFirst();
        }
        Pair<String, String> pair3 = pair;
        Pair<String, String> pair4 = pair;
        ((Collection) remoteNotifications)
                .add(
                        new NotifyModuleMessageNotification(
                                REMOTE_NOTIFICATION_PREFIX + l,
                                TIME_ICON,
                                list3,
                                list3,
                                l2,
                                l2 + 360L + (pair == null ? 6000L : 10000L),
                                0L,
                                pair3 != null ? pair3.getFirst() : null,
                                pair4 != null ? pair4.getSecond() : null,
                                64,
                                null));
    }

    private static final void onRemoteNotificationClick$lambda$1(URI uRI) {
        Screen screen = MinecraftAccess.getMc().currentScreen;
        if (screen == null) {
            return;
        }
        Screen screen2 = screen;
        ConfirmLinkScreen.open(screen2, uRI);
    }

    public static /* synthetic */ void showRemoteNotification$default(
            NotifyModule notifyModule,
            long l,
            String string,
            String string2,
            String string3,
            String string4,
            String string5,
            int n,
            Object object) {
        if ((n & 0x10) != 0) {
            string4 = null;
        }
        if ((n & 0x20) != 0) {
            string5 = null;
        }
        notifyModule.showRemoteNotification(l, string, string2, string3, string4, string5);
    }

    private final float animatedWidth(
            NotifyModuleNotificationEntry notifyModuleNotificationEntry, float f) {
        if (!notifyModuleNotificationEntry.getWidthInitialized()) {
            notifyModuleNotificationEntry.getWidthAnimation().snap(f);
            notifyModuleNotificationEntry.setWidthInitialized(true);
        } else if (Math.abs(
                        notifyModuleNotificationEntry.getWidthAnimation().getToValue() - (double) f)
                > 0.01) {
            notifyModuleNotificationEntry.getWidthAnimation().update();
            notifyModuleNotificationEntry
                    .getWidthAnimation()
                    .run((double) f, 220L, LegacyEasing.SINE_OUT);
        }
        notifyModuleNotificationEntry.getWidthAnimation().update();
        return RangesKt.coerceAtLeast(
                notifyModuleNotificationEntry.getWidthAnimation().get(),
                HudStyle.INSTANCE.scaled(1.0f));
    }

    private NotifyModule() {
        super(
                "Notify",
                ModuleCategories.getHUD(),
                "Отображение уведомлений клиента",
                "NotifyModule");
    }

    private final float messageTransitionProgress(
            NotifyModuleMessageNotification notifyModuleMessageNotification) {
        if (notifyModuleMessageNotification.getTextTransitionStartedAt() == 0L) {
            return 1.0f;
        }
        long l =
                System.currentTimeMillis()
                        - notifyModuleMessageNotification.getTextTransitionStartedAt();
        float f = RangesKt.coerceIn((float) l / 220.0f, 0.0f, 1.0f);
        if (f >= 1.0f) {
            notifyModuleMessageNotification.setTextTransitionStartedAt(0L);
            notifyModuleMessageNotification.setPreviousSegments(
                    notifyModuleMessageNotification.getSegments());
            return 1.0f;
        }
        return Easings.INSTANCE.standard(f);
    }

    public final void showMessage(@NotNull ClientModule clientModule, @NotNull String string) {
        Intrinsics.checkNotNullParameter(clientModule, "module");
        Intrinsics.checkNotNullParameter(string, "text");
        this.showMessage(
                clientModule,
                clientModule.getCategory().getIcon(),
                CollectionsKt.listOf(new NotifyModuleMessageSegment(string, null, false, 6, null)));
    }

    private final void refreshNotification(
            NotifyModuleNotificationEntry notifyModuleNotificationEntry, long l) {
        if (l >= notifyModuleNotificationEntry.getHideAt()) {
            notifyModuleNotificationEntry.setShownAt(l - 360L);
        }
        notifyModuleNotificationEntry.setHideAt(
                Math.max(l + 2000L, notifyModuleNotificationEntry.getShownAt() + 360L + 2000L));
    }

    private final void updateRemoteActionState(
            NotifyModuleMessageNotification notifyModuleMessageNotification,
            float f,
            float f2,
            float f3,
            float f4) {
        String string = notifyModuleMessageNotification.getActionLabel();
        if (string == null || notifyModuleMessageNotification.getActionUrl() == null) {
            notifyModuleMessageNotification.clearActionBounds();
            return;
        }
        float f5 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), string, f3, 0.0f, 4, null);
        float f6 = this.messageWidth(notifyModuleMessageNotification.getSegments(), f3);
        notifyModuleMessageNotification.setActionX(f + f6 - f5);
        notifyModuleMessageNotification.setActionY(f2);
        notifyModuleMessageNotification.setActionWidth(f5);
        notifyModuleMessageNotification.setActionHeight(
                FontRegistry.INSTANCE.getGS_MEDIUM().getMetrics().getLineHeight() * f3);
        long l = System.currentTimeMillis();
        float f7 =
                (float)
                        (MinecraftAccess.getMc().mouse.getX()
                                / (double) MinecraftAccess.getMc().getWindow().getScaleFactor());
        float f8 =
                (float)
                        (MinecraftAccess.getMc().mouse.getY()
                                / (double) MinecraftAccess.getMc().getWindow().getScaleFactor());
        notifyModuleMessageNotification.setActionHovered(
                MinecraftAccess.getMc().currentScreen instanceof ChatScreen
                        && f4 > 0.4f
                        && l < notifyModuleMessageNotification.getHideAt()
                        && f7 >= notifyModuleMessageNotification.getActionX()
                        && f7
                                <= notifyModuleMessageNotification.getActionX()
                                        + notifyModuleMessageNotification.getActionWidth()
                        && f8 >= notifyModuleMessageNotification.getActionY()
                        && f8
                                <= notifyModuleMessageNotification.getActionY()
                                        + notifyModuleMessageNotification.getActionHeight());
        if (notifyModuleMessageNotification.getActionHovered()) {
            notifyModuleMessageNotification.setHideAt(
                    Math.max(notifyModuleMessageNotification.getHideAt(), l + 500L));
        }
    }

    private final void drawStatus(
            NotifyModuleModuleStateNotification notifyModuleModuleStateNotification,
            float f,
            float f2,
            float f3,
            float f4) {
        float f5 = this.statusTransitionProgress(notifyModuleModuleStateNotification);
        float f6 = HudStyle.INSTANCE.scaled(2.0f);
        if (f5 < 0.999f) {
            FontRegistry.INSTANCE
                    .getGS_MEDIUM()
                    .priority(ClientRenderPipeline.HUD_TEXT)
                    .size(f3)
                    .color(
                            this.stateColor(
                                    notifyModuleModuleStateNotification.getPreviousEnabled(),
                                    f4 * (1.0f - f5)))
                    .drawText(
                            this.statusText(
                                    notifyModuleModuleStateNotification.getPreviousEnabled()),
                            f,
                            f2 - f6 * f5);
        }
        FontRegistry.INSTANCE
                .getGS_MEDIUM()
                .priority(ClientRenderPipeline.HUD_TEXT)
                .size(f3)
                .color(this.stateColor(notifyModuleModuleStateNotification.getEnabled(), f4 * f5))
                .drawText(
                        this.statusText(notifyModuleModuleStateNotification.getEnabled()),
                        f,
                        f2 + f6 * (1.0f - f5));
    }

    @Override
    public void onDisable() {
        notifications.clear();
        previewAnimation = new AnimationUtil(0.0f);
        draggable.setWidth(0.0f);
        draggable.setHeight(0.0f);
    }

    public final void showMessage(
            @NotNull ClientModule clientModule,
            @NotNull String string,
            @NotNull List<NotifyModuleMessageSegment> list) {
        Object collection;
        long l;
        block13:
        {
            Iterable object2;
            block15:
            {
                block14:
                {
                    boolean bl;
                    block12:
                    {
                        Intrinsics.checkNotNullParameter(clientModule, "module");
                        Intrinsics.checkNotNullParameter(string, "icon");
                        Intrinsics.checkNotNullParameter(list, "segments");
                        if (list.isEmpty()) break block14;
                        Iterable iterable = list;
                        boolean bl2 = false;
                        if (iterable instanceof Collection && ((Collection) iterable).isEmpty()) {
                            bl = true;
                        } else {
                            for (Object object2$loopElement : iterable) {
                                NotifyModuleMessageSegment notifyModuleMessageSegment =
                                        (NotifyModuleMessageSegment) object2$loopElement;
                                boolean bl3 = false;
                                if (((CharSequence) notifyModuleMessageSegment.getText()).length()
                                        == 0) continue;
                                bl = false;
                                break block12;
                            }
                            bl = true;
                        }
                    }
                    if (!bl) break block15;
                }
                return;
            }
            if (!this.isEnabled()) {
                this.sendChatFallback(list);
                return;
            }
            l = System.currentTimeMillis();
            object2 = CollectionsKt.asReversedMutable(notifications);
            boolean bl = false;
            Iterable object3 = object2;
            Collection collection2 = new ArrayList();
            boolean bl4 = false;
            Iterator iterator2 = object3.iterator();
            while (iterator2.hasNext()) {
                Object t = iterator2.next();
                if (!(t instanceof NotifyModuleMessageNotification)) continue;
                collection2.add(t);
            }
            object2 = (List) collection2;
            bl = false;
            Iterator matches = object2.iterator();
            while (matches.hasNext()) {
                Object match = matches.next();
                NotifyModuleMessageNotification notifyModuleMessageNotification =
                        (NotifyModuleMessageNotification) match;
                boolean bl5 = false;
                if (!(Intrinsics.areEqual(
                                notifyModuleMessageNotification.getModuleName(),
                                clientModule.getName())
                        && l < notifyModuleMessageNotification.getHideAt() + 260L)) continue;
                collection = match;
                break block13;
            }
            collection = null;
        }
        NotifyModuleMessageNotification notifyModuleMessageNotification =
                (NotifyModuleMessageNotification) ((Object) collection);
        if (notifyModuleMessageNotification != null) {
            if (!Intrinsics.areEqual(notifyModuleMessageNotification.getSegments(), list)) {
                notifyModuleMessageNotification.setPreviousSegments(
                        notifyModuleMessageNotification.getSegments());
                notifyModuleMessageNotification.setSegments(CollectionsKt.toList((Iterable) list));
                notifyModuleMessageNotification.setTextTransitionStartedAt(l);
            }
            this.refreshNotification(notifyModuleMessageNotification, l);
            return;
        }
        ((Collection) notifications)
                .add(
                        new NotifyModuleMessageNotification(
                                clientModule.getName(),
                                string,
                                CollectionsKt.toList((Iterable) list),
                                CollectionsKt.toList((Iterable) list),
                                l,
                                l + 360L + 2000L,
                                0L,
                                null,
                                null,
                                448,
                                null));
    }

    private final Color remoteLevelColor(String string) {
        String string2 = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
        return switch (string2) {
            case "success" -> new Color(85, 255, 125);
            case "warning" -> new Color(255, 190, 70);
            case "error" -> new Color(255, 90, 90);
            default -> new Color(100, 180, 255);
        };
    }

    public final void renderRemoteNotifications(@NotNull OverlayRenderEvent overlayRenderEvent) {
        float f;
        boolean bl;
        Object object;
        float f2;
        MediaPlayerInfoModuleBounds mediaPlayerInfoModuleBounds;
        Intrinsics.checkNotNullParameter(overlayRenderEvent, "event");
        long l = System.currentTimeMillis();
        CollectionsKt.removeAll(
                remoteNotifications,
                arg_0 -> NotifyModule.renderRemoteNotifications$lambda$0(l, arg_0));
        if (remoteNotifications.isEmpty()) {
            return;
        }
        float f3 = this.notificationHeight();
        float f4 = HudStyle.INSTANCE.scaled(4.0f);
        float f5 = HudStyle.INSTANCE.scaled(14.0f);
        WatermarkModuleBounds watermarkModuleBounds = WatermarkModule.INSTANCE.currentBounds();
        MediaPlayerInfoModuleBounds mediaPlayerInfoModuleBounds2 =
                mediaPlayerInfoModuleBounds = MediaPlayerInfoModule.INSTANCE.attachedBounds();
        if (mediaPlayerInfoModuleBounds2 != null) {
            f2 = mediaPlayerInfoModuleBounds2.getCenterX();
        } else {
            object = Float.valueOf(watermarkModuleBounds.getCenterX());
            float f6 = ((Number) object).floatValue();
            bl = false;
            Object object2 = WatermarkModule.INSTANCE.isEnabled() ? object : null;
            f2 =
                    object2 != null
                            ? ((Float) object2).floatValue()
                            : (float) MinecraftAccess.getMc().getWindow().getScaledWidth() / 2.0f;
        }
        float f7 = f2;
        MediaPlayerInfoModuleBounds mediaPlayerInfoModuleBounds3 = mediaPlayerInfoModuleBounds;
        if (mediaPlayerInfoModuleBounds3 != null) {
            MediaPlayerInfoModuleBounds attached = mediaPlayerInfoModuleBounds3;
            bl = false;
            f = attached.getY() + attached.getHeight();
        } else {
            Float bottom =
                    Float.valueOf(watermarkModuleBounds.getY() + watermarkModuleBounds.getHeight());
            float f8 = ((Number) bottom).floatValue();
            boolean bl2 = false;
            Object object3 = WatermarkModule.INSTANCE.isEnabled() ? bottom : null;
            f = object3 != null ? ((Float) object3).floatValue() : 0.0f;
        }
        float f9 = f;
        float f10 = f9 + HudStyle.INSTANCE.scaled(5.0f);
        Iterable renderEntries = remoteNotifications;
        boolean bl3 = false;
        int n = 0;
        Iterator iterator2 = renderEntries.iterator();
        while (iterator2.hasNext()) {
            int n2;
            Object t = iterator2.next();
            if ((n2 = n++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            NotifyModuleMessageNotification notifyModuleMessageNotification =
                    (NotifyModuleMessageNotification) t;
            int n3 = n2;
            boolean bl4 = false;
            float f11 = INSTANCE.animationProgress(notifyModuleMessageNotification, l);
            float f12 = (float) n3 * (f3 + f4);
            float f13 = INSTANCE.animatedStackOffset(notifyModuleMessageNotification, f12);
            float f14 = f10 + f13 - f5 * (1.0f - f11);
            INSTANCE.renderMessageNotification(notifyModuleMessageNotification, f11, f14, f7);
        }
    }

    private final float statusTransitionProgress(
            NotifyModuleModuleStateNotification notifyModuleModuleStateNotification) {
        if (notifyModuleModuleStateNotification.getStatusTransitionStartedAt() == 0L) {
            return 1.0f;
        }
        long l =
                System.currentTimeMillis()
                        - notifyModuleModuleStateNotification.getStatusTransitionStartedAt();
        float f = RangesKt.coerceIn((float) l / 220.0f, 0.0f, 1.0f);
        if (f >= 1.0f) {
            notifyModuleModuleStateNotification.setStatusTransitionStartedAt(0L);
            notifyModuleModuleStateNotification.setPreviousEnabled(
                    notifyModuleModuleStateNotification.getEnabled());
            return 1.0f;
        }
        return Easings.INSTANCE.standard(f);
    }

    private final float messageWidth(List<NotifyModuleMessageSegment> list, float f) {
        Iterable iterable = list;
        double d = 0.0;
        for (Object t : iterable) {
            NotifyModuleMessageSegment notifyModuleMessageSegment = (NotifyModuleMessageSegment) t;
            double d2 = d;
            boolean bl = false;
            double d3 =
                    MsdfFont.getWidth$default(
                            FontRegistry.INSTANCE.getGS_MEDIUM(),
                            notifyModuleMessageSegment.getText(),
                            f,
                            0.0f,
                            4,
                            null);
            d = d2 + d3;
        }
        return (float) d;
    }

    private final float animationProgress(
            NotifyModuleNotificationEntry notifyModuleNotificationEntry, long l) {
        float f;
        long l2 = l - notifyModuleNotificationEntry.getShownAt();
        if (l2 < 0L) {
            f = 0.0f;
        } else if (l2 < 360L) {
            f = Easings.INSTANCE.standard((float) l2 / 360.0f);
        } else if (l < notifyModuleNotificationEntry.getHideAt()) {
            f = 1.0f;
        } else if (l < notifyModuleNotificationEntry.getHideAt() + 260L) {
            long l3 = l - notifyModuleNotificationEntry.getHideAt();
            f = 1.0f - Easings.INSTANCE.standardAccelerate((float) l3 / 260.0f);
        } else {
            f = 0.0f;
        }
        return f;
    }

    private final float renderNotification(
            NotifyModuleNotificationEntry notifyModuleNotificationEntry, float f, float f2) {
        float f3;
        NotifyModuleNotificationEntry notifyModuleNotificationEntry2 =
                notifyModuleNotificationEntry;
        if (notifyModuleNotificationEntry2 instanceof NotifyModuleModuleStateNotification) {
            f3 =
                    this.renderModuleStateNotification(
                            (NotifyModuleModuleStateNotification) notifyModuleNotificationEntry,
                            f,
                            f2);
        } else if (notifyModuleNotificationEntry2 instanceof NotifyModuleMessageNotification) {
            f3 =
                    NotifyModule.renderMessageNotification$default(
                            this,
                            (NotifyModuleMessageNotification) notifyModuleNotificationEntry,
                            f,
                            f2,
                            0.0f,
                            8,
                            null);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return f3;
    }

    private final Pair<String, String> validatedRemoteAction(String string, String string2) {
        Object object;
        Object object2;
        block5:
        {
            block4:
            {
                CharSequence charSequence;
                CharSequence charSequence2;
                if (string == null
                        || (object2 =
                                        ((Regex) (object = new Regex("\\s+")))
                                                .replace(
                                                        charSequence2 = (CharSequence) string,
                                                        (String) (charSequence = " ")))
                                == null) break block4;
                charSequence2 = ((Object) StringsKt.trim((CharSequence) object2)).toString();
                if (charSequence2 == null) break block4;
                CharSequence charSequence3 = charSequence = charSequence2;
                boolean bl = false;
                Object object3 =
                        object =
                                ((CharSequence) charSequence3).length() > 0
                                                && ((String) charSequence3).length() <= 32
                                        ? charSequence
                                        : null;
                if (object != null) break block5;
            }
            return null;
        }
        String object4 = (String) object;
        URI uRI = this.validatedRemoteUri(string2);
        if (uRI == null) {
            return null;
        }
        object2 = uRI;
        return TuplesKt.to(object4, ((URI) object2).toASCIIString());
    }

    private final Color withAlpha(Color color, float f) {
        return RenderColors.INSTANCE.multiplyAlpha(color, RangesKt.coerceIn(f, 0.0f, 1.0f));
    }

    private final void resolveDefaultPosition() {
        if (defaultPositionResolved) {
            return;
        }
        if (!draggable.getHasStoredPosition()) {
            draggable.snapTo(
                    0.0f,
                    (float) MinecraftAccess.getMc().getWindow().getScaledHeight() / 2.0f
                            + HudStyle.INSTANCE.scaled(20.0f));
        }
        defaultPositionResolved = true;
    }

    private final URI validatedRemoteUri(String string) {
        Object object;
        if (string == null || string.length() > 2048) {
            return null;
        }
        Object object2 = this;
        try {
            URI uRI;
            object = object2;
            boolean bl = false;
            URI uRI2 = uRI = URI.create(string);
            boolean bl2 = false;
            if (!StringsKt.equals(uRI2.getScheme(), "https", true)) {
                String string2 = "Failed requirement.";
                throw new IllegalArgumentException(string2.toString());
            }
            CharSequence charSequence = uRI2.getHost();
            if (!(!(charSequence == null || StringsKt.isBlank(charSequence)))) {
                String string3 = "Failed requirement.";
                throw new IllegalArgumentException(string3.toString());
            }
            if (!(uRI2.getUserInfo() == null)) {
                String string4 = "Failed requirement.";
                throw new IllegalArgumentException(string4.toString());
            }
            object = InlineResult.constructor_impl(uRI);
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        return (URI) (InlineResult.isFailure_impl(object2) ? null : object2);
    }

    public final boolean onRemoteNotificationClick(int n, int n2, int n3) {
        Object v0;
        block4:
        {
            if (n3 != 0 || !(MinecraftAccess.getMc().currentScreen instanceof ChatScreen)) {
                return false;
            }
            long l = System.currentTimeMillis();
            Iterable iterable = CollectionsKt.asReversedMutable(remoteNotifications);
            boolean bl = false;
            for (Object t : iterable) {
                NotifyModuleMessageNotification notifyModuleMessageNotification =
                        (NotifyModuleMessageNotification) t;
                boolean bl2 = false;
                if (!(l < notifyModuleMessageNotification.getHideAt()
                        && notifyModuleMessageNotification.getActionUrl() != null
                        && notifyModuleMessageNotification.getActionWidth() > 0.0f
                        && (float) n >= notifyModuleMessageNotification.getActionX()
                        && (float) n
                                <= notifyModuleMessageNotification.getActionX()
                                        + notifyModuleMessageNotification.getActionWidth()
                        && (float) n2 >= notifyModuleMessageNotification.getActionY()
                        && (float) n2
                                <= notifyModuleMessageNotification.getActionY()
                                        + notifyModuleMessageNotification.getActionHeight()))
                    continue;
                v0 = t;
                break block4;
            }
            v0 = null;
        }
        NotifyModuleMessageNotification notifyModuleMessageNotification =
                (NotifyModuleMessageNotification) v0;
        if (notifyModuleMessageNotification == null) {
            return false;
        }
        NotifyModuleMessageNotification notifyModuleMessageNotification2 =
                notifyModuleMessageNotification;
        URI uRI = this.validatedRemoteUri(notifyModuleMessageNotification2.getActionUrl());
        if (uRI == null) {
            return false;
        }
        URI uRI2 = uRI;
        MinecraftAccess.getMc()
                .execute(() -> NotifyModule.onRemoteNotificationClick$lambda$1(uRI2));
        return true;
    }

    private final Color remoteActionColor(boolean bl) {
        return bl ? new Color(150, 215, 255) : new Color(100, 180, 255);
    }

    private final void sendChatFallback(List<NotifyModuleMessageSegment> list) {
        MutableText mutableText = Text.empty();
        Intrinsics.checkNotNullExpressionValue(mutableText, "empty(...)");
        MutableText mutableText2 = mutableText;
        Iterable iterable = list;
        boolean bl = false;
        for (Object t : iterable) {
            MutableText mutableText3;
            NotifyModuleMessageSegment notifyModuleMessageSegment = (NotifyModuleMessageSegment) t;
            boolean bl2 = false;
            mutableText3 = Text.literal(notifyModuleMessageSegment.getText());
            Intrinsics.checkNotNullExpressionValue(mutableText3, "literal(...)");
            Color color;
            if ((color = notifyModuleMessageSegment.getColor()) != null) {
                boolean bl3 = false;
                mutableText3.setStyle(
                        Style.EMPTY.withColor(TextColor.fromRgb(color.getRGB() & 0xFFFFFF)));
            }
            mutableText2.append(mutableText3);
        }
        CommandManager.INSTANCE.sendClientMessage(mutableText2);
    }

    private final void renderOverlay(boolean bl) {
        this.resolveDefaultPosition();
        Easings easings = Easings.INSTANCE;
        float f =
                previewAnimation.animate(
                        bl && MinecraftAccess.getMc().currentScreen instanceof ChatScreen
                                ? 1.0f
                                : 0.0f,
                        80.0f,
                        new StandardAccelerateEasingAdapter(easings));
        if (bl && f > 0.01f) {
            this.renderPreview(draggable.getY(), f);
            return;
        }
        long l = System.currentTimeMillis();
        CollectionsKt.removeAll(
                notifications, arg_0 -> NotifyModule.renderOverlay$lambda$0(l, arg_0));
        if (notifications.isEmpty()) {
            draggable.setWidth(0.0f);
            draggable.setHeight(0.0f);
            return;
        }
        float f2 = this.notificationHeight();
        float f3 = HudStyle.INSTANCE.scaled(4.0f);
        float f4 = HudStyle.INSTANCE.scaled(15.0f);
        float f5 = 0.0f;
        Iterable iterable = notifications;
        boolean bl2 = false;
        int n = 0;
        for (Object t : iterable) {
            int n2;
            if ((n2 = n++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            NotifyModuleNotificationEntry notifyModuleNotificationEntry =
                    (NotifyModuleNotificationEntry) t;
            int n3 = n2;
            boolean bl3 = false;
            float f6 = INSTANCE.animationProgress(notifyModuleNotificationEntry, l);
            float f7 = (float) n3 * (f2 + f3);
            float f8 = INSTANCE.animatedStackOffset(notifyModuleNotificationEntry, f7);
            float f9 = draggable.getY() + f8 + f4 * (1.0f - f6);
            f5 = Math.max(f5, INSTANCE.renderNotification(notifyModuleNotificationEntry, f6, f9));
        }
        draggable.setWidth(f5);
        draggable.setHeight(
                (float) notifications.size() * f2 + (float) (notifications.size() - 1) * f3);
    }

    private static final boolean renderOverlay$lambda$0(
            long l, NotifyModuleNotificationEntry notifyModuleNotificationEntry) {
        Intrinsics.checkNotNullParameter(notifyModuleNotificationEntry, "it");
        return l >= notifyModuleNotificationEntry.getHideAt() + 260L;
    }

    private final String compactText(String string, int n) {
        Regex regex = new Regex("\\s+");
        CharSequence charSequence = string;
        String string2 = " ";
        String string3 =
                ((Object) StringsKt.trim((CharSequence) regex.replace(charSequence, string2)))
                        .toString();
        if (string3.length() <= n) {
            return string3;
        }
        return ((Object)
                                StringsKt.trimEnd(
                                        (CharSequence)
                                                StringsKt.take(
                                                        string3,
                                                        RangesKt.coerceAtLeast(n + -1, 1))))
                        .toString()
                + "\u2026";
    }

    @Subscribe
    public final void onOverlayRender(@NotNull OverlayRenderEvent overlayRenderEvent) {
        Intrinsics.checkNotNullParameter(overlayRenderEvent, "event");
        this.renderOverlay(true);
    }

    private final float renderModuleStateNotification(
            NotifyModuleModuleStateNotification notifyModuleModuleStateNotification,
            float f,
            float f2) {
        float f3 = HudStyle.INSTANCE.scaled(7.5f);
        float f4 = this.notificationHeight();
        float f5 = HudStyle.INSTANCE.scaled(8.0f);
        float f6 = HudStyle.INSTANCE.scaled(5.0f);
        float f7 = HudStyle.INSTANCE.scaled(1.2f);
        float f8 = f4 * 0.38f;
        float f9 = f8 * 1.7f;
        float f10 = f8 / 0.55f;
        String string = "Функция " + notifyModuleModuleStateNotification.getModuleName() + " ";
        String string2 = this.statusText(notifyModuleModuleStateNotification.getEnabled());
        float f11 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), string, f3, 0.0f, 4, null);
        float f12 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), string2, f3, 0.0f, 4, null);
        float f13 = f5 * 2.0f + f9 + f6 * 2.0f + f7 + f11 + f12;
        float f14 = this.animatedWidth(notifyModuleModuleStateNotification, f13);
        float f15 = ((float) MinecraftAccess.getMc().getWindow().getScaledWidth() - f14) / 2.0f;
        float f16 = HudStyle.INSTANCE.scaled(6.0f);
        Color color = this.withAlpha(HudStyle.INSTANCE.getPANEL_COLOR(), f);
        Color color2 = this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f);
        HudStyle.INSTANCE.drawGlow(f15, f2, f14, f4, f16, f);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(f16)
                .draw(f15, f2, f14, f4);
        notifyModuleModuleStateNotification.getToggleAnimation().update();
        HudElements.render$default(
                HudElements.INSTANCE,
                f15 + f5,
                f2 + (f4 - f10) / 2.0f,
                f9,
                f10,
                0.0f,
                RangesKt.coerceIn(
                        notifyModuleModuleStateNotification.getToggleAnimation().get(), 0.0f, 1.0f),
                f,
                1.0f,
                ClientRenderPipeline.HUD_RECT,
                false,
                512,
                null);
        float f17 = f15 + f5 + f9 + f6;
        float f18 = f4 / 3.5f;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(this.withAlpha(dividerColor, f))
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(0.0f)
                .draw(f17, f2 + (f4 - f18) / 2.0f, f7, f18);
        float f19 =
                f2
                        + (f4
                                        - FontRegistry.INSTANCE
                                                        .getGS_MEDIUM()
                                                        .getMetrics()
                                                        .getLineHeight()
                                                * f3)
                                / 2.0f;
        float f20 = f17 + f7 + f6;
        FontRegistry.INSTANCE
                .getGS_MEDIUM()
                .priority(ClientRenderPipeline.HUD_TEXT)
                .size(f3)
                .color(color2)
                .drawText(string, f20, f19);
        this.drawStatus(notifyModuleModuleStateNotification, f20 + f11, f19, f3, f);
        return f14;
    }

    private final float animatedStackOffset(
            NotifyModuleNotificationEntry notifyModuleNotificationEntry, float f) {
        if (!notifyModuleNotificationEntry.getStackOffsetInitialized()) {
            notifyModuleNotificationEntry.getStackOffsetAnimation().snap(f);
            notifyModuleNotificationEntry.setStackOffsetInitialized(true);
        } else if (Math.abs(
                        notifyModuleNotificationEntry.getStackOffsetAnimation().getToValue()
                                - (double) f)
                > 0.01) {
            notifyModuleNotificationEntry.getStackOffsetAnimation().update();
            notifyModuleNotificationEntry
                    .getStackOffsetAnimation()
                    .run((double) f, 260L, LegacyEasing.SINE_OUT);
        }
        notifyModuleNotificationEntry.getStackOffsetAnimation().update();
        return notifyModuleNotificationEntry.getStackOffsetAnimation().get();
    }

    private static final boolean showRemoteNotification$lambda$1(
            long l, NotifyModuleMessageNotification notifyModuleMessageNotification) {
        Intrinsics.checkNotNullParameter(notifyModuleMessageNotification, "it");
        return l >= notifyModuleMessageNotification.getHideAt() + 260L;
    }

    public final void showModuleState(@NotNull ClientModule clientModule, boolean bl) {
        Object collection;
        Object object;
        Object object2;
        long l;
        block4:
        {
            Intrinsics.checkNotNullParameter(clientModule, "module");
            if (!this.isEnabled()) {
                return;
            }
            l = System.currentTimeMillis();
            object2 = CollectionsKt.asReversedMutable(notifications);
            boolean bl2 = false;
            Iterable reversedEntries = (Iterable) object2;
            Collection collection2 = new ArrayList();
            boolean bl3 = false;
            Iterator iterator2 = reversedEntries.iterator();
            while (iterator2.hasNext()) {
                Object t = iterator2.next();
                if (!(t instanceof NotifyModuleModuleStateNotification)) continue;
                collection2.add(t);
            }
            object2 = (List) collection2;
            bl2 = false;
            Iterator matches = ((Iterable) object2).iterator();
            while (matches.hasNext()) {
                Object match = matches.next();
                NotifyModuleModuleStateNotification notifyModuleModuleStateNotification =
                        (NotifyModuleModuleStateNotification) match;
                boolean bl4 = false;
                if (!(Intrinsics.areEqual(
                                notifyModuleModuleStateNotification.getModuleName(),
                                clientModule.getName())
                        && l < notifyModuleModuleStateNotification.getHideAt() + 260L)) continue;
                collection = match;
                break block4;
            }
            collection = null;
        }
        NotifyModuleModuleStateNotification notifyModuleModuleStateNotification =
                (NotifyModuleModuleStateNotification) ((Object) collection);
        if (notifyModuleModuleStateNotification != null) {
            notifyModuleModuleStateNotification.getToggleAnimation().update();
            notifyModuleModuleStateNotification.setPreviousEnabled(
                    notifyModuleModuleStateNotification.getEnabled());
            notifyModuleModuleStateNotification.setEnabled(bl);
            notifyModuleModuleStateNotification.setStatusTransitionStartedAt(l);
            this.refreshNotification(notifyModuleModuleStateNotification, l);
            notifyModuleModuleStateNotification
                    .getToggleAnimation()
                    .run(bl ? 1.0 : 0.0, 220L, LegacyEasing.SINE_OUT);
            return;
        }
        ValueAnimation valueAnimation = new ValueAnimation();
        object = valueAnimation;
        boolean bl5 = false;
        ((ValueAnimation) object).snap(bl ? 0.0 : 1.0);
        ((ValueAnimation) object).run(bl ? 1.0 : 0.0, 220L, LegacyEasing.SINE_OUT);
        object2 = valueAnimation;
        ((Collection) notifications)
                .add(
                        new NotifyModuleModuleStateNotification(
                                clientModule.getName(),
                                bl,
                                l,
                                l + 360L + 2000L,
                                (ValueAnimation) object2,
                                bl,
                                0L,
                                64,
                                null));
    }

    private final float renderMessageNotification(
            NotifyModuleMessageNotification notifyModuleMessageNotification,
            float f,
            float f2,
            float f3) {
        float f4 = HudStyle.INSTANCE.scaled(7.5f);
        float f5 = HudStyle.INSTANCE.scaled(7.0f);
        float f6 = this.notificationHeight();
        float f7 = HudStyle.INSTANCE.scaled(8.0f);
        float f8 = HudStyle.INSTANCE.scaled(5.0f);
        float f9 = HudStyle.INSTANCE.scaled(1.2f);
        float f10 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getICON(),
                        notifyModuleMessageNotification.getIcon(),
                        f5,
                        0.0f,
                        4,
                        null);
        float f11 = this.messageWidth(notifyModuleMessageNotification.getSegments(), f4);
        float f12 = f7 * 2.0f + f10 + f8 * 2.0f + f9 + f11;
        float f13 = this.animatedWidth(notifyModuleMessageNotification, f12);
        float f14 = f3 - f13 / 2.0f;
        float f15 = HudStyle.INSTANCE.scaled(6.0f);
        HudStyle.INSTANCE.drawGlow(f14, f2, f13, f6, f15, f);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(this.withAlpha(HudStyle.INSTANCE.getPANEL_COLOR(), f))
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(f15)
                .draw(f14, f2, f13, f6);
        float f16 =
                f2
                        + (f6 - FontRegistry.INSTANCE.getICON().getMetrics().getLineHeight() * f5)
                                / 2.0f;
        FontRegistry.INSTANCE
                .getICON()
                .priority(ClientRenderPipeline.HUD_TEXT)
                .size(f5)
                .color(this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f))
                .drawText(notifyModuleMessageNotification.getIcon(), f14 + f7, f16);
        float f17 = f14 + f7 + f10 + f8;
        float f18 = f6 / 3.5f;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(this.withAlpha(dividerColor, f))
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(0.0f)
                .draw(f17, f2 + (f6 - f18) / 2.0f, f9, f18);
        float f19 = f17 + f9 + f8;
        float f20 =
                f2
                        + (f6
                                        - FontRegistry.INSTANCE
                                                        .getGS_MEDIUM()
                                                        .getMetrics()
                                                        .getLineHeight()
                                                * f4)
                                / 2.0f;
        this.updateRemoteActionState(notifyModuleMessageNotification, f19, f20, f4, f);
        this.drawMessageText(notifyModuleMessageNotification, f19, f20, f4, f);
        return f13;
    }

    private final Color stateColor(boolean bl, float f) {
        return RenderColors.INSTANCE.multiplyAlpha(
                bl ? enabledColor : disabledColor, RangesKt.coerceIn(f, 0.0f, 1.0f));
    }

    public static /* synthetic */ float renderMessageNotification$default(
            NotifyModule notifyModule,
            NotifyModuleMessageNotification notifyModuleMessageNotification,
            float f,
            float f2,
            float f3,
            int n,
            Object object) {
        if ((n & 8) != 0) {
            f3 = (float) MinecraftAccess.getMc().getWindow().getScaledWidth() / 2.0f;
        }
        return notifyModule.renderMessageNotification(notifyModuleMessageNotification, f, f2, f3);
    }

    private static final boolean renderRemoteNotifications$lambda$0(
            long l, NotifyModuleMessageNotification notifyModuleMessageNotification) {
        Intrinsics.checkNotNullParameter(notifyModuleMessageNotification, "it");
        return l >= notifyModuleMessageNotification.getHideAt() + 260L;
    }

    private final void drawMessageSegments(
            NotifyModuleMessageNotification notifyModuleMessageNotification,
            List<NotifyModuleMessageSegment> list,
            float f,
            float f2,
            float f3,
            float f4) {
        float f5 = 0.0f;
        f5 = f;
        Iterable iterable = list;
        boolean bl = false;
        for (Object t : iterable) {
            Color color;
            NotifyModuleMessageSegment notifyModuleMessageSegment = (NotifyModuleMessageSegment) t;
            boolean bl2 = false;
            if (notifyModuleMessageSegment.isAction()) {
                color =
                        INSTANCE.remoteActionColor(
                                notifyModuleMessageNotification.getActionHovered());
            } else {
                color = notifyModuleMessageSegment.getColor();
                if (color == null) {
                    color = HudStyle.INSTANCE.getTITLE_COLOR();
                }
            }
            Color color2 = color;
            FontRegistry.INSTANCE
                    .getGS_MEDIUM()
                    .priority(ClientRenderPipeline.HUD_TEXT)
                    .size(f3)
                    .color(INSTANCE.withAlpha(color2, f4))
                    .drawText(notifyModuleMessageSegment.getText(), f5, f2);
            f5 +=
                    MsdfFont.getWidth$default(
                            FontRegistry.INSTANCE.getGS_MEDIUM(),
                            notifyModuleMessageSegment.getText(),
                            f3,
                            0.0f,
                            4,
                            null);
        }
    }

    private final String statusText(boolean bl) {
        return bl ? "включена" : "отключена";
    }

    private final void renderPreview(float f, float f2) {
        float f3 = HudStyle.INSTANCE.scaled(7.5f);
        float f4 = HudStyle.INSTANCE.scaled(7.0f);
        float f5 = HudStyle.INSTANCE.headerTextSize() + HudStyle.INSTANCE.margin() * 2.2f;
        float f6 = HudStyle.INSTANCE.scaled(8.0f);
        float f7 = HudStyle.INSTANCE.scaled(5.0f);
        float f8 = HudStyle.INSTANCE.scaled(1.2f);
        float f9 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getICON(), TIME_ICON, f4, 0.0f, 4, null);
        float f10 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), PREVIEW_TEXT, f3, 0.0f, 4, null);
        float f11 = f6 * 2.0f + f9 + f7 * 2.0f + f8 + f10;
        float f12 = ((float) MinecraftAccess.getMc().getWindow().getScaledWidth() - f11) / 2.0f;
        float f13 = HudStyle.INSTANCE.scaled(6.0f);
        HudStyle.INSTANCE.drawGlow(f12, f, f11, f5, f13, f2);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(this.withAlpha(HudStyle.INSTANCE.getPANEL_COLOR(), f2))
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(f13)
                .draw(f12, f, f11, f5);
        float f14 =
                f + (f5 - FontRegistry.INSTANCE.getICON().getMetrics().getLineHeight() * f4) / 2.0f;
        FontRegistry.INSTANCE
                .getICON()
                .priority(ClientRenderPipeline.HUD_TEXT)
                .size(f4)
                .color(this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f2))
                .drawText(TIME_ICON, f12 + f6, f14);
        float f15 = f12 + f6 + f9 + f7;
        float f16 = f5 / 3.5f;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(this.withAlpha(dividerColor, f2))
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(0.0f)
                .draw(f15, f + (f5 - f16) / 2.0f, f8, f16);
        float f17 =
                f
                        + (f5
                                        - FontRegistry.INSTANCE
                                                        .getGS_MEDIUM()
                                                        .getMetrics()
                                                        .getLineHeight()
                                                * f3)
                                / 2.0f;
        FontRegistry.INSTANCE
                .getGS_MEDIUM()
                .priority(ClientRenderPipeline.HUD_TEXT)
                .size(f3)
                .color(this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f2))
                .drawText(PREVIEW_TEXT, f15 + f8 + f7, f17);
        draggable.setWidth(f11);
        draggable.setHeight(f5);
    }

    private final float notificationHeight() {
        return HudStyle.INSTANCE.headerTextSize() + HudStyle.INSTANCE.margin() * 2.2f;
    }

    private final void drawMessageText(
            NotifyModuleMessageNotification notifyModuleMessageNotification,
            float f,
            float f2,
            float f3,
            float f4) {
        float f5 = this.messageTransitionProgress(notifyModuleMessageNotification);
        float f6 = HudStyle.INSTANCE.scaled(2.0f);
        if (f5 < 0.999f) {
            this.drawMessageSegments(
                    notifyModuleMessageNotification,
                    notifyModuleMessageNotification.getPreviousSegments(),
                    f,
                    f2 - f6 * f5,
                    f3,
                    f4 * (1.0f - f5));
        }
        this.drawMessageSegments(
                notifyModuleMessageNotification,
                notifyModuleMessageNotification.getSegments(),
                f,
                f2 + f6 * (1.0f - f5),
                f3,
                f4 * f5);
    }

    static {
        INSTANCE = new NotifyModule();
        draggable = INSTANCE.draggable(INSTANCE.getName(), 0.0f, 0.0f).lockHorizontalCenter();
        dividerColor = new Color(255, 255, 255, 100);
        enabledColor = new Color(85, 255, 85);
        disabledColor = new Color(255, 85, 85);
        notifications = new ArrayList();
        remoteNotifications = new ArrayList();
        previewAnimation = new AnimationUtil(0.0f);
    }
}
