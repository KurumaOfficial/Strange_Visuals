package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.matrix.RenderMatrices;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.ui.animation.AnimatedList;
import kotakbaz.rain.ui.animation.AnimatedListItem;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.FloatEasing;
import kotakbaz.rain.ui.api.BaseComponent;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.menu.render.EmptyStateRenderer;
import kotakbaz.rain.util.ScrollUtil;
import kotakbaz.rain.waypoint.EventSnapshot;
import kotakbaz.rain.waypoint.FunTimeEventService;
import kotakbaz.rain.waypoint.FunTimeEventServiceEvent;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class EventCategoryComponent extends BaseComponent implements PipelinedRender {
    private final float contentTopOffset;
    @NotNull private String emptyText;
    private float cachedViewHeight;
    private boolean apiLoading;
    private long apiGeneration;
    @NotNull private final HashMap<Integer, AnimationUtil> actionHoverAnimations;
    @NotNull private ScrollUtil scroll;
    @NotNull private List<EventCategoryComponentEventEntry> items;
    private final float actionIconSize;
    @NotNull private String previousEmptyText;
    private final float footerHeight;
    private final float rowHeight;
    private final float panelWidth;
    @NotNull private final HashMap<Integer, AnimationUtil> cardHoverAnimations;
    @NotNull private final AnimatedList<Integer, EventCategoryComponentEventEntry> listAnimations;
    private final float returnScrollDurationMs;
    @NotNull private final List<EventCategoryComponentEventFilter> filters;
    private final float buttonHeight;
    @NotNull private final AnimationUtil emptyTextAnimation;
    @NotNull private final Vector3f scratchPos;
    private final float buttonGap;
    @NotNull private final Function1<Integer, Unit> onJoinAnarchy;
    @NotNull private String normalizedSearch;
    private long renderedSecond;
    @NotNull private List<AnimatedListItem<EventCategoryComponentEventEntry>> renderedItems;
    private float cachedTotalHeight;
    private final float hoverScrollDurationMs;
    @NotNull private final HashMap<Integer, AnimationUtil> itemAnimations;
    private boolean apiFailed;
    private final float actionButtonSize;
    private final float cardGap;

    private final List<EventCategoryComponentEventEntry> filteredItems() {
        boolean var42;

        Iterable var3 = (Iterable) this.filters;
        boolean var4 = false;
        Iterator var5 = var3.iterator();

        Object var10000;
        while (true) {
            if (var5.hasNext()) {
                Object var6 = var5.next();
                EventCategoryComponentEventFilter var7 = (EventCategoryComponentEventFilter) var6;
                boolean var8 = false;
                if (!var7.getActive()) {
                    continue;
                }

                var10000 = var6;
                break;
            }

            var10000 = null;
            break;
        }

        List var40 =
                (EventCategoryComponentEventFilter) var10000 != null
                        ? ((EventCategoryComponentEventFilter) var10000).getAnarchyRanges()
                        : null;
        if (var40 == null) {
            var40 = CollectionsKt.emptyList();
        }

        List var1 = var40;
        var3 = (Iterable) this.items;
        var4 = false;
        Iterable var27 = var3;
        Collection var30 = (Collection) (new ArrayList());
        boolean var32 = false;

        for (Object var9 : var27) {
            EventCategoryComponentEventEntry var10;
            label82:
            {
                var10 = (EventCategoryComponentEventEntry) var9;
                boolean var11 = false;
                if (!var1.isEmpty()) {
                    Iterable var12 = (Iterable) var1;
                    boolean var13 = false;
                    boolean var41;
                    if (var12 instanceof Collection && ((Collection) var12).isEmpty()) {
                        var41 = false;
                    } else {
                        label115:
                        {
                            for (Object var15 : var12) {
                                IntRange var16 = (IntRange) var15;
                                boolean var17 = false;
                                int var18 = var16.getFirst();
                                int var19 = var16.getLast();
                                int var20 = var10.getAnarchy();
                                if (var18 <= var20 ? var20 <= var19 : false) {
                                    var41 = true;
                                    break label115;
                                }
                            }

                            var41 = false;
                        }
                    }

                    if (!var41) {
                        var42 = false;
                        break label82;
                    }
                }

                var42 = true;
            }

            boolean var21 = var42;
            boolean var39 =
                    StringsKt.isBlank((CharSequence) this.normalizedSearch)
                            || StringsKt.contains(
                                    (CharSequence) var10.getTitle(),
                                    (CharSequence) this.normalizedSearch,
                                    true)
                            || StringsKt.contains(
                                    (CharSequence) var10.getName(),
                                    (CharSequence) this.normalizedSearch,
                                    true)
                            || StringsKt.contains(
                                    (CharSequence) var10.getStatus(),
                                    (CharSequence) this.normalizedSearch,
                                    true);
            if (var21 && var39) {
                var30.add(var9);
            }
        }

        List var2 = (List) var30;
        Iterable var25 = (Iterable) var2;
        boolean var28 = false;
        ArrayList var31 = new ArrayList();
        ArrayList var33 = new ArrayList();

        for (Object var36 : var25) {
            EventCategoryComponentEventEntry var37 = (EventCategoryComponentEventEntry) var36;
            boolean var38 = false;
            if (var37.getHighlighted()) {
                var31.add(var36);
            } else {
                var33.add(var36);
            }
        }

        Pair var23 = new Pair(var31, var33);
        List var26 = (List) var23.component1();
        List var29 = (List) var23.component2();
        return CollectionsKt.plus((Collection) var26, (Iterable) var29);
    }

    public final void setSearchQuery(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "query");
        String var10000 = StringsKt.trim((CharSequence) var1).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        String var2 = var10000;
        if (!Intrinsics.areEqual(var2, this.normalizedSearch)) {
            this.normalizedSearch = var2;
            this.resetScroll();
        }
    }

    public EventCategoryComponent(
            float var1, float var2, @NotNull Function1<? super Integer, Unit> var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public final void setScrollProgress(float var1, boolean var2) {
        float var3 = -this.scroll.max() * RangesKt.coerceIn(var1, 0.0F, 1.0F);
        this.scroll.setTargetValue(var3);
        if (var2 || this.scroll.max() <= 0.0F) {
            this.scroll.setValue(var3);
        }
    }

    private final float toTransformedX(float var1) {
        this.scratchPos.set(var1, 0.0F, 0.0F);
        RenderMatrices.INSTANCE.transformPosition(this.scratchPos);
        return this.scratchPos.x;
    }

    public final float scrollOffsetValue() {
        return this.scroll.value();
    }

    private final EventCategoryComponentPanelArea contentArea() {
        float var1 = this.getX() + this.panelWidth + this.getPadding();
        float var2 = this.getX() + this.getWidth() - 13.333F;
        float var3 = this.getY() + this.contentTopOffset;
        return new EventCategoryComponentPanelArea(
                var1,
                var3,
                RangesKt.coerceAtLeast(var2 - var1, 0.0F),
                RangesKt.coerceAtLeast(
                        this.getY() + this.getHeight() - var3 - this.getPadding(), 0.0F));
    }

    private final void renderCard(
            EventCategoryComponentEventEntry var1,
            float var2,
            float var3,
            float var4,
            int var5,
            int var6,
            float var7) {
        AnimationUtil var10000 = var1.getSelectionAnimation();
        float var10001 = var1.getHighlighted() ? 1.0F : 0.0F;
        Easings var9 = Easings.INSTANCE;
        float var8 =
                var10000.animate(
                        var10001,
                        220.0F,
                        (FloatEasing)
                                (new kotakbaz.rain.ui.animation.easing
                                        .EmphasizedDecelerateEasingAdapter(var9)));
        boolean var32 = this.inside(var2, var3, var4, this.rowHeight, var5, var6);
        Map var11 = (Map) this.cardHoverAnimations;
        Integer var12 = var1.getAnarchy();
        boolean var13 = false;
        Object cardHoverState = var11.get(var12);
        if (cardHoverState == null) {
            boolean var15 = false;
            AnimationUtil var38 = new AnimationUtil(0.0F, 1, null);
            var11.put(var12, var38);
            var10000 = var38;
        } else {
            var10000 = (AnimationUtil) cardHoverState;
        }

        var10000 = var10000;
        var10001 = var32 ? 1.0F : 0.0F;
        Easings var33 = Easings.INSTANCE;
        float var10 =
                RangesKt.coerceIn(
                        var10000.animate(
                                var10001,
                                180.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .StandardDecelerateEasingAdapter(var33))),
                        0.0F,
                        1.0F);
        float var34 = this.getAlpha() * var7;
        Color var35 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.surface(var34 * (0.03F + 0.015F * var10)),
                        ThemeColors.INSTANCE.surface(var34 * (0.05F + 0.015F * var10)),
                        var8);
        Color var36 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.title(var34 * (0.05F + 0.04F * var10)),
                        ThemeColors.INSTANCE.title(var34 * (0.08F + 0.04F * var10)),
                        var8);
        Color var14 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.title(var34 * (0.32F + 0.12F * var10)),
                        ThemeColors.INSTANCE.title(var34),
                        var8);
        Color var39 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.value(var34 * (0.16F + 0.1F * var10)),
                        ThemeColors.INSTANCE.value(var34 * 0.5F),
                        var8);
        EventCategoryComponentPanelArea var16 = this.eventActionButtonBounds(var2, var3, var4);
        boolean var17 = this.contains(var16, var5, var6);
        Map var19 = (Map) this.actionHoverAnimations;
        Integer var20 = var1.getAnarchy();
        boolean var21 = false;
        Object actionHoverState = var19.get(var20);
        if (actionHoverState == null) {
            boolean var23 = false;
            AnimationUtil var45 = new AnimationUtil(0.0F, 1, null);
            var19.put(var20, var45);
            var10000 = var45;
        } else {
            var10000 = (AnimationUtil) actionHoverState;
        }

        var10000 = var10000;
        var10001 = var17 ? 1.0F : 0.0F;
        Easings var40 = Easings.INSTANCE;
        float var18 =
                RangesKt.coerceIn(
                        var10000.animate(
                                var10001,
                                170.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .StandardDecelerateEasingAdapter(var40))),
                        0.0F,
                        1.0F);
        Color var41 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.value(var34 * 0.48F),
                        ThemeColors.INSTANCE.title(var34),
                        var18);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(var35)
                .round(4.0F)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0F, var36)
                .draw(var2, var3, var4, this.rowHeight);
        String var42 = "p";
        float var43 =
                var16.getLeft()
                        + (var16.getWidth()
                                        - MsdfFont.getWidth$default(
                                                FontRegistry.INSTANCE.getICON(),
                                                var42,
                                                this.actionIconSize,
                                                0.0F,
                                                4,
                                                null))
                                * 0.5F;
        float var22 =
                var16.getTop()
                        + (var16.getHeight()
                                        - FontRegistry.INSTANCE
                                                .getICON()
                                                .getHeight(this.actionIconSize))
                                * 0.5F;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON().priority(this.iconsPipeline()),
                var42,
                var43,
                var22,
                this.actionIconSize,
                var41,
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        float var46 = 8.0F;
        float var24 = 5.6F;
        float var25 = var2 + this.getPadding() * 1.5F;
        float var26 = var3 + this.getPadding() * 1.5F;
        float var27 = var26 + this.getDefaultFont().getHeight(var46) + this.getPadding() / 1.5F;
        String var28 =
                this.trimToWidth(
                        var1.getName() + var1.getStatus(), var4 - this.getPadding() * 3.0F, var24);
        float var29 = RangesKt.coerceAtLeast(var16.getLeft() - var25 - this.getPadding(), 0.0F);
        String var30 = this.trimToWidth(var1.getTitle(), var29, var46);
        String var31 = this.trimToWidth(var28, var29, var24);
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                var30,
                var25,
                var26,
                var46,
                var14,
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                var31,
                var25,
                var27,
                var24,
                var39,
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
    }

    private final void renderEmptyState(EventCategoryComponentPanelArea var1, String var2) {
        if (!(var1.getWidth() <= 0.0F) && !(var1.getHeight() <= 0.0F)) {
            if (!Intrinsics.areEqual(var2, this.emptyText)) {
                this.previousEmptyText = this.emptyText;
                this.emptyText = var2;
                AnimationUtil.animate$default(this.emptyTextAnimation, 0.0F, 0.0F, null, 4, null);
            }

            Easings var4 = Easings.INSTANCE;
            float var3 =
                    RangesKt.coerceIn(
                            this.emptyTextAnimation.animate(
                                    1.0F,
                                    190.0F,
                                    (FloatEasing)
                                            (new kotakbaz.rain.ui.animation.easing
                                                    .StandardDecelerateEasingAdapter(var4))),
                            0.0F,
                            1.0F);
            if (((CharSequence) this.previousEmptyText).length() > 0 && var3 < 0.999F) {
                this.renderEmptyLabel(var1, this.previousEmptyText, 1.0F - var3, -2.0F * var3);
            }

            if (((CharSequence) this.emptyText).length() > 0 && var3 > 0.001F) {
                this.renderEmptyLabel(var1, this.emptyText, var3, 2.0F * (1.0F - var3));
            }

            if (var3 >= 0.999F) {
                this.previousEmptyText = "";
            }
        }
    }

    private final EventCategoryComponentButtonLayout buttonLayout(
            EventCategoryComponentPanelArea var1) {
        int var2 = RangesKt.coerceAtLeast(this.filters.size(), 1);
        float var3 =
                RangesKt.coerceAtLeast(
                        (var1.getWidth() - this.buttonGap * (var2 + -1)) / var2, 20.0F);
        float var4 = var2 * var3 + this.buttonGap * (var2 + -1);
        return new EventCategoryComponentButtonLayout(
                var3,
                var1.getLeft() + RangesKt.coerceAtLeast(var1.getWidth() - var4, 0.0F) * 0.5F,
                var1.getTop() + (var1.getHeight() - this.buttonHeight) * 0.5F);
    }

    private final void renderEmptyLabel(
            EventCategoryComponentPanelArea var1, String var2, float var3, float var4) {
        EmptyStateRenderer.render$default(
                EmptyStateRenderer.INSTANCE,
                var2,
                var1.getLeft(),
                var1.getTop(),
                var1.getWidth(),
                var1.getHeight(),
                this.getAlpha() * var3,
                var4,
                0.0F,
                128,
                null);
    }

    private final String trimToWidth(String var1, float var2, float var3) {
        if (var2 <= 0.0F) {
            return "";
        }

        if (MsdfFont.getWidth$default(this.getDefaultFont(), var1, var3, 0.0F, 4, null) <= var2) {
            return var1;
        }

        String var4 = "...";
        if (MsdfFont.getWidth$default(this.getDefaultFont(), var4, var3, 0.0F, 4, null) > var2) {
            return "";
        }

        for (int var5 = var1.length(); var5 > 0; var5--) {
            String var10000 = var1.substring(0, var5);
            Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
            String var6 = StringsKt.trimEnd((CharSequence) var10000).toString() + var4;
            if (MsdfFont.getWidth$default(this.getDefaultFont(), var6, var3, 0.0F, 4, null)
                    <= var2) {
                return var6;
            }
        }

        return var4;
    }

    public final float scrollViewHeight() {
        return this.cachedViewHeight;
    }

    private final void renderList(
            EventCategoryComponentPanelArea var1,
            List<AnimatedListItem<EventCategoryComponentEventEntry>> var2,
            float var3,
            int var4,
            int var5) {
        if (!(var1.getWidth() <= 0.0F) && !(var1.getHeight() <= 0.0F) && !var2.isEmpty()) {
            ScissorState.INSTANCE.start(
                    var1.getLeft(), var1.getTop(), var1.getWidth(), var1.getHeight());
            float var6 = var1.getTop() + var1.getHeight();
            Iterable var7 = (Iterable) var2;
            boolean var8 = false;

            for (Object var10 : var7) {
                AnimatedListItem var11 = (AnimatedListItem) var10;
                boolean var12 = false;
                EventCategoryComponentPanelArea var13 =
                        this.eventCardBounds(var1, var11.getPosition(), var3);
                float var14 = var13.getTop() + (1.0F - var11.getPresence()) * 4.0F;
                if (var14 + this.rowHeight > var1.getTop() && var14 < var6) {
                    this.renderCard(
                            (EventCategoryComponentEventEntry) var11.getValue(),
                            var13.getLeft(),
                            var14,
                            var13.getWidth(),
                            var4,
                            var5,
                            var11.getPresence());
                }
            }

            ScissorState.INSTANCE.end();
        }
    }

    private final void selectFilter(int var1) {
        Iterable var2 = (Iterable) this.filters;
        boolean var3 = false;
        int var4 = 0;

        for (Object var6 : var2) {
            int var7 = var4++;
            if (var7 < 0) {
                CollectionsKt.throwIndexOverflow();
            }

            EventCategoryComponentEventFilter var8 = (EventCategoryComponentEventFilter) var6;
            int var9 = var7;
            boolean var10 = false;
            var8.setActive(var9 == var1);
        }

        this.resetScroll();
    }

    private final float updateScrollOffset(
            EventCategoryComponentEventFilter var1, boolean var2, float var3) {
        long var4 = System.nanoTime();
        float var6 =
                var1.getLastUpdateNs() == 0L
                        ? 0.0F
                        : (float)
                                (RangesKt.coerceAtLeast(var4 - var1.getLastUpdateNs(), 0L) / 1.0E9);
        var1.setLastUpdateNs(var4);
        if (var3 <= 0.0F) {
            var1.setScrollOffset(0.0F);
            return 0.0F;
        } else {
            float var7 = var2 ? this.hoverScrollDurationMs : this.returnScrollDurationMs;
            float var8 = var7 <= 0.0F ? var3 : var3 / (var7 / 1000.0F);
            var1.setScrollOffset(
                    var2
                            ? RangesKt.coerceAtMost(var1.getScrollOffset() + var8 * var6, var3)
                            : RangesKt.coerceAtLeast(var1.getScrollOffset() - var8 * var6, 0.0F));
            return var1.getScrollOffset();
        }
    }

    public final void scrollWheel(float var1) {
        this.scroll.scroll(var1 * 2.5F);
    }

    public void onMouseClick(int var1, int var2, int var3) {
        super.onMouseClick(var1, var2, var3);
        if (var3 == 0) {
            EventCategoryComponentPanelArea var4 = this.contentArea();
            if (this.contains(var4, var1, var2)) {
                EventCategoryComponentPanelArea var5 = this.footerArea(var4);
                EventCategoryComponentPanelArea var6 = this.listArea(var4, var5);
                if (this.contains(var6, var1, var2)) {
                    Iterable var7 = (Iterable) CollectionsKt.asReversed(this.renderedItems);
                    boolean var8 = false;
                    Iterable var18 = var7;
                    Collection var20 = (Collection) (new ArrayList());
                    boolean var11 = false;

                    for (Object var13 : var18) {
                        AnimatedListItem var14 = (AnimatedListItem) var13;
                        boolean var15 = false;
                        if (var14.getPresent()) {
                            var20.add(var13);
                        }
                    }

                    var7 = (Iterable & List) var20;
                    var8 = false;

                    for (Object var21 : var7) {
                        AnimatedListItem var22 = (AnimatedListItem) var21;
                        boolean var23 = false;
                        EventCategoryComponentPanelArea var24 =
                                this.eventCardBounds(
                                        var6, var22.getPosition(), this.scroll.value());
                        float var25 = var24.getTop() + (1.0F - var22.getPresence()) * 4.0F;
                        if (this.contains(
                                this.eventActionButtonBounds(
                                        var24.getLeft(), var25, var24.getWidth()),
                                var1,
                                var2)) {
                            this.onJoinAnarchy.invoke(
                                    ((EventCategoryComponentEventEntry) var22.getValue())
                                            .getAnarchy());
                            return;
                        }
                    }
                } else {
                    Integer var10000 = this.buttonIndex(var5, var1, var2);
                    if (var10000 != null) {
                        int var9 = ((Number) var10000).intValue();
                        boolean var10 = false;
                        this.selectFilter(var9);
                    }
                }
            }
        }
    }

    private final EventCategoryComponentPanelArea eventActionButtonBounds(
            float var1, float var2, float var3) {
        return new EventCategoryComponentPanelArea(
                var1 + var3 - this.getPadding() - this.actionButtonSize,
                var2 + (this.rowHeight - this.actionButtonSize) * 0.5F,
                this.actionButtonSize,
                this.actionButtonSize);
    }

    @NotNull
    @Override
    public ClientRenderPipeline rectPipeline() {
        return ClientRenderPipeline.GUI_RECT;
    }

    private final float contentHeight(int var1) {
        int var2 = (var1 + 1) / 2;
        return var2 == 0 ? 0.0F : var2 * this.rowHeight + (var2 + -1) * this.getPadding();
    }

    @NotNull
    @Override
    public ClientRenderPipeline iconsPipeline() {
        return ClientRenderPipeline.GUI_SPECIAL;
    }

    private final Integer buttonIndex(
            EventCategoryComponentPanelArea var1, float var2, float var3) {
        EventCategoryComponentButtonLayout var4 = this.buttonLayout(var1);
        Iterable var5 = (Iterable) CollectionsKt.getIndices((Collection) this.filters);
        boolean var6 = false;
        Iterator var7 = var5.iterator();

        Object var10000;
        while (true) {
            if (var7.hasNext()) {
                Object var8 = var7.next();
                int var9 = ((Number) var8).intValue();
                boolean var10 = false;
                float var11 = var4.getStartX() + var9 * (var4.getWidth() + this.buttonGap);
                if (!this.inside(
                        var11, var4.getY(), var4.getWidth(), this.buttonHeight, var2, var3)) {
                    continue;
                }

                var10000 = var8;
                break;
            }

            var10000 = null;
            break;
        }

        return (Integer) var10000;
    }

    private final EventCategoryComponentPanelArea eventCardBoundsAtIndex(
            EventCategoryComponentPanelArea var1, int var2, float var3) {
        float var4 = RangesKt.coerceAtLeast((var1.getWidth() - this.cardGap) * 0.5F, 0.0F);
        int var5 = var2 / 2;
        int var6 = var2 % 2;
        return new EventCategoryComponentPanelArea(
                var1.getLeft() + var6 * (var4 + this.cardGap),
                var1.getTop() - var3 + var5 * (this.rowHeight + this.getPadding()),
                var4,
                this.rowHeight);
    }

    public final void resetScroll() {
        this.scroll = new ScrollUtil(0.0F, 1, null);
    }

    private final String emptyStateText(List<EventCategoryComponentEventEntry> var1) {
        if (!((Collection) var1).isEmpty()) {
            return "";
        } else {
            return !((Collection) this.items).isEmpty()
                    ? "Ничего не найдено"
                    : (this.apiLoading
                            ? "Загружаю события..."
                            : (this.apiFailed
                                    ? "Не удалось загрузить события"
                                    : "Событий пока нет"));
        }
    }

    @NotNull
    @Override
    public ClientRenderPipeline textPipeline() {
        return ClientRenderPipeline.GUI_TEXT;
    }

    private final void renderButton(
            float var1,
            float var2,
            float var3,
            EventCategoryComponentEventFilter var4,
            int var5,
            int var6) {
        boolean var7 = this.inside(var1, var2, var3, this.buttonHeight, var5, var6);
        AnimationUtil var10000 = var4.getSelectionAnimation();
        float var10001 = var4.getActive() ? 1.0F : 0.0F;
        Easings var9 = Easings.INSTANCE;
        float var8 =
                var10000.animate(
                        var10001,
                        220.0F,
                        (FloatEasing)
                                (new kotakbaz.rain.ui.animation.easing
                                        .EmphasizedDecelerateEasingAdapter(var9)));
        var10000 = var4.getHoverAnimation();
        var10001 = var7 ? 1.0F : 0.0F;
        Easings var10 = Easings.INSTANCE;
        float var31 =
                RangesKt.coerceIn(
                        var10000.animate(
                                var10001,
                                170.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .StandardDecelerateEasingAdapter(var10))),
                        0.0F,
                        1.0F);
        Color var32 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.surface((0.01F + 0.02F * var31) * this.getAlpha()),
                        ThemeColors.INSTANCE.surface(0.05F * this.getAlpha()),
                        var8);
        Color var11 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.surface((0.07F + 0.02F * var31) * this.getAlpha()),
                        ThemeColors.INSTANCE.title(0.08F * this.getAlpha()),
                        var8);
        Color var12 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.value((0.48F + 0.14F * var31) * this.getAlpha()),
                        ThemeColors.INSTANCE.title(this.getAlpha()),
                        var8);
        float var13 = Math.min(this.buttonHeight * 0.31F, var3 * 0.16F);
        float var14 = 3.0F;
        MsdfFont var15 = FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline());
        float var16 = MsdfFont.getWidth$default(var15, var4.getLabel(), var13, 0.0F, 4, null);
        float var17 = RangesKt.coerceAtLeast(var3 - var14 * 2.0F, 0.0F);
        boolean var18 = var16 > var17;
        float var19 = RangesKt.coerceAtLeast(var16 - var17, 0.0F);
        float var20 = this.updateScrollOffset(var4, var7, var19);
        float var21 = var18 ? var1 + var14 - var20 : var1 + (var3 - var16) * 0.5F;
        float var22 = var2 + (this.buttonHeight - var13) * 0.46F;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(var32)
                .round(4.0F)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0F, var11)
                .draw(var1, var2, var3, this.buttonHeight);
        float var23 = this.toTransformedX(var1 + var14);
        float var24 = this.toTransformedX(var1 + var3 - var14);
        float var25 = Math.min(var23, var24);
        float var26 = Math.max(var23, var24);
        float var27 = RangesKt.coerceIn((var26 - var25) * 0.18F, 2.0F, 6.0F);

        try {
            if (var18) {
                var15.setFade(var25, var26, 0.0F, var27);
            } else {
                var15.resetFade();
            }

            MsdfFont.drawText$default(
                    var15,
                    var4.getLabel(),
                    var21,
                    var22,
                    var13,
                    var12,
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
        } finally {
            var15.resetFade();
        }
    }

    public final float scrollContentHeight() {
        return this.cachedTotalHeight;
    }

    private final boolean contains(EventCategoryComponentPanelArea var1, float var2, float var3) {
        return this.inside(
                var1.getLeft(), var1.getTop(), var1.getWidth(), var1.getHeight(), var2, var3);
    }

    public void render(int var1, int var2, float var3) {
        super.render(var1, var2, var3);
        this.syncItems();
        EventCategoryComponentPanelArea var4 = this.contentArea();
        EventCategoryComponentPanelArea var5 = this.footerArea(var4);
        EventCategoryComponentPanelArea var6 = this.listArea(var4, var5);
        List var7 = this.filteredItems();
        this.renderedItems =
                this.listAnimations.update(var7, EventCategoryComponent::render$lambda$0);
        this.cachedTotalHeight = this.contentHeight(var7.size());
        this.cachedViewHeight = var6.getHeight();
        this.scroll.setMax(
                RangesKt.coerceAtLeast(this.cachedTotalHeight - this.cachedViewHeight, 0.0F));
        this.scroll.update();
        this.renderList(var6, this.renderedItems, this.scroll.value(), var1, var2);
        this.renderEmptyState(var6, this.emptyStateText(var7));
        this.renderButtons(var5, var1, var2);
    }

    private static final int render$lambda$0(EventCategoryComponentEventEntry var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return var0.getAnarchy();
    }

    private final void syncItems() {
        EventSnapshot var1 = FunTimeEventService.INSTANCE.snapshot();
        long var2 = System.currentTimeMillis();
        long var4 = var2 / 1000L;
        if (var1.getGeneration() != this.apiGeneration || var4 != this.renderedSecond) {
            this.apiGeneration = var1.getGeneration();
            this.renderedSecond = var4;
            this.apiLoading = var1.getLoading();
            this.apiFailed = var1.getFailed();
            Iterable var7 = (Iterable) var1.getEvents();
            boolean var8 = false;
            Iterable var9 = var7;
            Collection var10 = (Collection) (new ArrayList());
            boolean var11 = false;

            for (Object var13 : var9) {
                FunTimeEventServiceEvent var14 = (FunTimeEventServiceEvent) var13;
                boolean var15 = false;
                int var16 = var14.getAnarchy();
                if (100 <= var16 ? var16 < 1000 : false) {
                    var10.add(var13);
                }
            }

            List var6 = (List) var10;
            Iterable var37 = (Iterable) var6;
            var var39 = (HashSet & Collection) (new HashSet());
            boolean var41 = false;

            for (Object var45 : var37) {
                FunTimeEventServiceEvent var47 = (FunTimeEventServiceEvent) var45;
                Collection var28 = var39;
                boolean var49 = false;
                var28.add(var47.getAnarchy());
            }

            var var36 = (HashSet & Collection) var39;
            this.itemAnimations.keySet().retainAll((Collection) var36);
            this.cardHoverAnimations.keySet().retainAll((Collection) var36);
            this.actionHoverAnimations.keySet().retainAll((Collection) var36);
            Iterable var38 = (Iterable) var6;
            EventCategoryComponent var54 = this;
            boolean var40 = false;
            Iterable var42 = var38;
            Collection var44 =
                    (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var38, 10)));
            boolean var46 = false;

            for (Object var50 : var42) {
                FunTimeEventServiceEvent var51 = (FunTimeEventServiceEvent) var50;
                Collection var29 = var44;
                boolean var52 = false;
                int var10000 = var51.getAnarchy();
                String var10001 = var51.getAnarchy() + "";
                String var10002 = var51.getName();
                String var10003 = var51.statusText(var2);
                boolean var10004 = var51.getKnown();
                Map var17 = (Map) this.itemAnimations;
                Integer var18 = var51.getAnarchy();
                boolean var19 = false;
                Object var20 = var17.get(var18);
                Object var10005;
                if (var20 == null) {
                    boolean var21 = var10004;
                    String var22 = var10003;
                    String var23 = var10002;
                    String var24 = var10001;
                    int var25 = var10000;
                    boolean var26 = false;
                    AnimationUtil var27 = new AnimationUtil(0.0F, 1, null);
                    var10000 = var25;
                    var10001 = var24;
                    var10002 = var23;
                    var10003 = var22;
                    var10004 = var21;
                    AnimationUtil var53 = var27;
                    var17.put(var18, var53);
                    var10005 = var53;
                } else {
                    var10005 = var20;
                }

                AnimationUtil var30 = (AnimationUtil) var10005;
                boolean var31 = var10004;
                String var32 = var10003;
                String var33 = var10002;
                String var34 = var10001;
                int var35 = var10000;
                var29.add(
                        new EventCategoryComponentEventEntry(
                                var35, var34, var33, var32, var31, var30));
            }

            var54.items = (List<EventCategoryComponentEventEntry>) var44;
        }
    }

    private final EventCategoryComponentPanelArea footerArea(EventCategoryComponentPanelArea var1) {
        float var2 = RangesKt.coerceAtMost(this.footerHeight, var1.getHeight());
        return new EventCategoryComponentPanelArea(
                var1.getLeft(), var1.getTop() + var1.getHeight() - var2, var1.getWidth(), var2);
    }

    private final boolean inside(
            float var1, float var2, float var3, float var4, float var5, float var6) {
        return var5 >= var1 && var5 <= var1 + var3 && var6 >= var2 && var6 <= var2 + var4;
    }

    private final EventCategoryComponentPanelArea listArea(
            EventCategoryComponentPanelArea var1, EventCategoryComponentPanelArea var2) {
        return new EventCategoryComponentPanelArea(
                var1.getLeft(),
                var1.getTop(),
                var1.getWidth(),
                RangesKt.coerceAtLeast(var2.getTop() - var1.getTop() - this.getPadding(), 0.0F));
    }

    private final EventCategoryComponentPanelArea eventCardBounds(
            EventCategoryComponentPanelArea var1, float var2, float var3) {
        int var4 = RangesKt.coerceAtLeast((int) ((float) Math.floor(var2)), 0);
        float var5 = RangesKt.coerceIn(var2 - var4, 0.0F, 1.0F);
        EventCategoryComponentPanelArea var6 = this.eventCardBoundsAtIndex(var1, var4, var3);
        EventCategoryComponentPanelArea var7 = this.eventCardBoundsAtIndex(var1, var4 + 1, var3);
        return new EventCategoryComponentPanelArea(
                var6.getLeft() + (var7.getLeft() - var6.getLeft()) * var5,
                var6.getTop() + (var7.getTop() - var6.getTop()) * var5,
                var6.getWidth(),
                this.rowHeight);
    }

    private final void renderButtons(EventCategoryComponentPanelArea var1, int var2, int var3) {
        if (!(var1.getWidth() <= 0.0F) && !(var1.getHeight() <= 0.0F) && !this.filters.isEmpty()) {
            EventCategoryComponentButtonLayout var4 = this.buttonLayout(var1);
            ScissorState.INSTANCE.start(
                    var1.getLeft(), var1.getTop(), var1.getWidth(), var1.getHeight());
            Iterable var5 = (Iterable) this.filters;
            boolean var6 = false;
            int var7 = 0;

            for (Object var9 : var5) {
                int var10 = var7++;
                if (var10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }

                EventCategoryComponentEventFilter var11 = (EventCategoryComponentEventFilter) var9;
                int var12 = var10;
                boolean var13 = false;
                float var14 = var4.getStartX() + var12 * (var4.getWidth() + this.buttonGap);
                this.renderButton(var14, var4.getY(), var4.getWidth(), var11, var2, var3);
            }

            ScissorState.INSTANCE.end();
        }
    }

    public void onMouseScroll(int var1, int var2, float var3) {
        super.onMouseScroll(var1, var2, var3);
        EventCategoryComponentPanelArea var4 = this.contentArea();
        if (this.contains(this.listArea(var4, this.footerArea(var4)), var1, var2)) {
            this.scrollWheel(var3);
        }
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            float var1, float var2, @NotNull Function1<? super Integer, Unit> var3) {

        Intrinsics.checkNotNullParameter(var3, "onJoinAnarchy");

        return null;
    }

    private EventCategoryComponent(
            ConstructorPrelude1 constructorPrelude,
            float var1,
            float var2,
            @NotNull Function1<? super Integer, Unit> var3) {
        super();
        this.panelWidth = var1;
        this.contentTopOffset = var2;
        this.onJoinAnarchy = (Function1<Integer, Unit>) (Function1<?, ?>) var3;
        this.rowHeight = 33.0F;
        this.cardGap = 5.0F;
        this.buttonHeight = 22.0F;
        this.buttonGap = 4.0F;
        this.footerHeight = 30.0F;
        this.actionButtonSize = 18.0F;
        this.actionIconSize = 5.6F;
        this.hoverScrollDurationMs = 900.0F;
        this.returnScrollDurationMs = 220.0F;
        this.scratchPos = new Vector3f();
        EventCategoryComponentEventFilter[] var4 =
                new EventCategoryComponentEventFilter[] {
                    new EventCategoryComponentEventFilter(
                            "Все", null, true, 0.0F, 0L, null, null, 122, null),
                    new EventCategoryComponentEventFilter(
                            "1x",
                            CollectionsKt.listOf(new IntRange(101, 199)),
                            false,
                            0.0F,
                            0L,
                            null,
                            null,
                            124,
                            null),
                    new EventCategoryComponentEventFilter(
                            "2x",
                            CollectionsKt.listOf(new IntRange(201, 299)),
                            false,
                            0.0F,
                            0L,
                            null,
                            null,
                            124,
                            null),
                    new EventCategoryComponentEventFilter(
                            "3x",
                            CollectionsKt.listOf(new IntRange(301, 399)),
                            false,
                            0.0F,
                            0L,
                            null,
                            null,
                            124,
                            null),
                    new EventCategoryComponentEventFilter(
                            "5x",
                            CollectionsKt.listOf(new IntRange(501, 599)),
                            false,
                            0.0F,
                            0L,
                            null,
                            null,
                            124,
                            null),
                    new EventCategoryComponentEventFilter(
                            "10x",
                            CollectionsKt.listOf(new IntRange(901, 999)),
                            false,
                            0.0F,
                            0L,
                            null,
                            null,
                            124,
                            null)
                };
        this.filters = CollectionsKt.listOf(var4);
        this.itemAnimations = new HashMap();
        this.cardHoverAnimations = new HashMap();
        this.actionHoverAnimations = new HashMap();
        this.listAnimations = new AnimatedList(0.0F, 0.0F, 3, null);
        this.emptyTextAnimation = new AnimationUtil(1.0F);
        this.items = CollectionsKt.emptyList();
        this.renderedItems = CollectionsKt.emptyList();
        this.emptyText = "";
        this.previousEmptyText = "";
        this.normalizedSearch = "";
        this.apiGeneration = -1L;
        this.renderedSecond = -1L;
        this.scroll = new ScrollUtil(0.0F, 1, null);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void setScrollProgress$default(
            EventCategoryComponent eventCategoryComponent,
            float f,
            boolean bl,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        eventCategoryComponent.setScrollProgress(f, bl);
    }
}
