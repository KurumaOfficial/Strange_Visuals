package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.avatar.AvatarInstallerAvatarEntry;
import kotakbaz.rain.avatar.AvatarManager;
import kotakbaz.rain.avatar.AvatarPreviewRenderer;
import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.ModuleCategory;
import kotakbaz.rain.module.ModuleManager;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.ui.animation.AnimatedList;
import kotakbaz.rain.ui.animation.AnimatedListItem;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.EmphasizedDecelerateEasingAdapter;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.api.BaseComponent;
import kotakbaz.rain.ui.menu.catalog.AvatarCatalogModel;
import kotakbaz.rain.ui.menu.catalog.AvatarCatalogModelStatus;
import kotakbaz.rain.ui.menu.layout.RowBounds;
import kotakbaz.rain.ui.menu.render.EmptyStateRenderer;
import kotakbaz.rain.util.ScrollUtil;

import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public final class AvatarCategoryComponent extends BaseComponent {
    private final float modelsCardHeight;
    @NotNull private List<AnimatedListItem<AvatarCategoryComponentModelCard>> renderedModelCards;
    @NotNull private String normalizedSearch;
    @NotNull private final List<ClientModule> categoryModules;
    @NotNull private final HashMap<String, AnimationUtil> modelHoverAnimations;
    private final float panelWidth;
    @NotNull private final AnimationUtil modelLoadingAnimation;
    @NotNull private final ModuleCategory category;
    @NotNull private static final Set<ModuleCategory> MODULE_CATEGORIES;
    @NotNull private String lastModuleSignature;
    @NotNull public static final AvatarCategoryComponentCompanion Companion;
    @NotNull private ScrollUtil scroll;
    private final float modelsPreviewMaxWidth;
    @NotNull private final AvatarCatalogModel modelCatalog;
    @NotNull private final AnimationUtil emptyStateAnimation;
    @NotNull private final AnimationUtil modelHintHeightAnimation;
    private float cachedTotalHeight;
    @NotNull private String selectedModelAvatarId;
    @NotNull private final AnimationUtil modelRetryHoverAnimation;
    private float cachedViewHeight;
    private final int modelsCardColumns;

    @NotNull
    private final LinkedHashMap<ClientModule, AvatarCategoryComponentModuleLayoutState>
            moduleStates;

    private final float contentTopOffset;

    @NotNull
    private final AnimatedList<String, AvatarCategoryComponentModelCard> modelListAnimations;

    @NotNull private final HashMap<String, AnimationUtil> modelSelectionAnimations;
    @Nullable private RowBounds modelRetryBounds;

    private final void refreshVisibleModulesIfNeeded() {
        String var1 = this.currentModuleSignature();
        if (!Intrinsics.areEqual(var1, this.lastModuleSignature)) {
            this.syncModuleStates();
            this.scroll = new ScrollUtil(0.0F, 1, null);
        }
    }

    private final void syncModuleStates() {
        Collection var10000 = this.moduleStates.values();
        Intrinsics.checkNotNullExpressionValue(var10000, "<get-values>(...)");
        Iterable var1 = (Iterable) var10000;
        boolean var2 = false;

        for (Object var4 : var1) {
            AvatarCategoryComponentModuleLayoutState var5 =
                    (AvatarCategoryComponentModuleLayoutState) var4;
            boolean var6 = false;
            var5.setPresent(false);
        }

        float var15 = 0.0F;
        float var16 = 0.0F;
        Iterable var17 = (Iterable) this.filteredModules();
        boolean var18 = false;

        for (Object var20 : var17) {
            ClientModule var7 = (ClientModule) var20;
            boolean var8 = false;
            Map var9 = (Map) this.moduleStates;
            ClientModule var10 = var7;
            boolean var11 = false;
            Object var12 = var9.get(var10);
            Object var26;
            if (var12 == null) {
                boolean var13 = false;
                AvatarCategoryComponentModuleLayoutState var24 =
                        new AvatarCategoryComponentModuleLayoutState(
                                new ModuleSettingsPanel(var7),
                                false,
                                0.0F,
                                0.0F,
                                0.0F,
                                null,
                                62,
                                null);
                var9.put(var10, var24);
                var26 = var24;
            } else {
                var26 = var12;
            }

            AvatarCategoryComponentModuleLayoutState var14 =
                    (AvatarCategoryComponentModuleLayoutState) var26;
            var14.setPresent(true);
            Float var22 = var14.getPreparedHeight();
            float preparedHeightValue = ((Number) var22).floatValue();
            boolean var25 = false;
            Float acceptedPreparedHeight = preparedHeightValue > 0.0F ? var22 : null;
            float var21 =
                    acceptedPreparedHeight != null
                            ? acceptedPreparedHeight
                            : var14.getComponent().getDefaultHeight();
            if (var15 <= var16) {
                var14.setTargetColumn(0.0F);
                var15 += var21 + this.getPadding();
            } else {
                var14.setTargetColumn(1.0F);
                var16 += var21 + this.getPadding();
            }
        }

        this.lastModuleSignature = this.currentModuleSignature();
    }

    private final RowBounds modelsCardBounds(RowBounds var1, float var2, float var3) {
        int var4 = RangesKt.coerceAtLeast((int) ((float) Math.floor(var2)), 0);
        float var5 = RangesKt.coerceIn(var2 - var4, 0.0F, 1.0F);
        RowBounds var6 = this.modelsCardBoundsAtIndex(var1, var4, var3);
        RowBounds var7 = this.modelsCardBoundsAtIndex(var1, var4 + 1, var3);
        return new RowBounds(
                var6.getLeft() + (var7.getLeft() - var6.getLeft()) * var5,
                var6.getTop() + (var7.getTop() - var6.getTop()) * var5,
                var6.getWidth(),
                this.modelsCardHeight);
    }

    private final float layoutModules() {
        float var1 = 0.0F;
        float var2 = 0.0F;
        Collection var10000 = this.moduleStates.values();
        Intrinsics.checkNotNullExpressionValue(var10000, "<get-values>(...)");
        Iterable var3 = (Iterable) var10000;
        boolean var4 = false;
        Iterable var5 = var3;
        Collection var6 = (Collection) (new ArrayList());
        boolean var7 = false;

        for (Object var9 : var5) {
            AvatarCategoryComponentModuleLayoutState var10 =
                    (AvatarCategoryComponentModuleLayoutState) var9;
            boolean var11 = false;
            if (var10.getPresent()) {
                var6.add(var9);
            }
        }

        var3 = (Iterable & List) var6;
        var4 = false;

        for (Object var21 : var3) {
            AvatarCategoryComponentModuleLayoutState var24 =
                    (AvatarCategoryComponentModuleLayoutState) var21;
            boolean var27 = false;
            float var30 = var24.getComponent().prepareLayout();
            var24.setPreparedHeight(var30);
            if (var24.getTargetColumn() < 0.5F) {
                var24.setTargetY(var1);
                var1 += var30 + this.getPadding();
            } else {
                var24.setTargetY(var2);
                var2 += var30 + this.getPadding();
            }
        }

        var10000 = this.moduleStates.values();
        Intrinsics.checkNotNullExpressionValue(var10000, "<get-values>(...)");
        var3 = (Iterable) var10000;
        var4 = false;
        var5 = var3;
        var6 = (Collection) (new ArrayList());
        var7 = false;

        for (Object var31 : var5) {
            AvatarCategoryComponentModuleLayoutState var32 =
                    (AvatarCategoryComponentModuleLayoutState) var31;
            boolean var33 = false;
            if (!var32.getPresent()) {
                var6.add(var31);
            }
        }

        var3 = (Iterable & List) var6;
        var4 = false;

        for (Object var23 : var3) {
            AvatarCategoryComponentModuleLayoutState var26 =
                    (AvatarCategoryComponentModuleLayoutState) var23;
            boolean var29 = false;
            var26.setPreparedHeight(var26.getComponent().prepareLayout());
        }

        return RangesKt.coerceAtLeast(Math.max(var1, var2) - this.getPadding(), 0.0F);
    }

    public void onMouseRelease(int var1, int var2, int var3) {
        super.onMouseRelease(var1, var2, var3);
        Collection var10000 = this.moduleStates.values();
        Intrinsics.checkNotNullExpressionValue(var10000, "<get-values>(...)");
        Iterable var4 = (Iterable) var10000;
        boolean var5 = false;
        Iterable var6 = var4;
        Collection var7 = (Collection) (new ArrayList());
        boolean var8 = false;

        for (Object var10 : var6) {
            AvatarCategoryComponentModuleLayoutState var11 =
                    (AvatarCategoryComponentModuleLayoutState) var10;
            boolean var12 = false;
            if (var11.getPresent()) {
                var7.add(var10);
            }
        }

        var4 = (Iterable & List) var7;
        var5 = false;

        for (Object var16 : var4) {
            AvatarCategoryComponentModuleLayoutState var17 =
                    (AvatarCategoryComponentModuleLayoutState) var16;
            boolean var18 = false;
            var17.getComponent().onMouseRelease(var1, var2, var3);
        }
    }

    public final void resetScroll() {
        this.scroll = new ScrollUtil(0.0F, 1, null);
    }

    public void onKeyPress(int var1, int var2, int var3) {
        super.onKeyPress(var1, var2, var3);
        if (this.insideContent(var1, var2)) {
            Collection var10000 = this.moduleStates.values();
            Intrinsics.checkNotNullExpressionValue(var10000, "<get-values>(...)");
            Iterable var4 = (Iterable) var10000;
            boolean var5 = false;
            Iterable var6 = var4;
            Collection var7 = (Collection) (new ArrayList());
            boolean var8 = false;

            for (Object var10 : var6) {
                AvatarCategoryComponentModuleLayoutState var11 =
                        (AvatarCategoryComponentModuleLayoutState) var10;
                boolean var12 = false;
                if (var11.getPresent()) {
                    var7.add(var10);
                }
            }

            var4 = (Iterable & List) var7;
            var5 = false;

            for (Object var16 : var4) {
                AvatarCategoryComponentModuleLayoutState var17 =
                        (AvatarCategoryComponentModuleLayoutState) var16;
                boolean var18 = false;
                var17.getComponent().onKeyPress(var1, var2, var3);
            }
        }
    }

    private final void renderModelPreview(
            RowBounds var1, AvatarInstallerAvatarEntry var2, float var3) {
        float var4 = AvatarPreviewRenderer.getPreviewAspectRatio();
        float var5 = RangesKt.coerceAtLeast(var1.getWidth() - this.getPadding() * 3.2F, 0.0F);
        float var6 = RangesKt.coerceAtLeast(var1.getHeight() - this.getPadding() * 2.0F, 0.0F);
        float var7 = Math.min(this.modelsPreviewMaxWidth, Math.min(var5, var6 * var4));
        float var8 = var7 / var4;
        if (!(var7 <= 0.0F) && !(var8 <= 0.0F)) {
            float var9 = var1.getLeft() + (var1.getWidth() - var7) * 0.5F;
            float var10 = var1.getTop() + (var1.getHeight() - var8) * 0.5F;
            AvatarPreviewRenderer.enqueue(
                    var2.id(), var9, var10, var7, var8, RangesKt.coerceIn(var3, 0.0F, 1.0F));
            if (!AvatarPreviewRenderer.isPreviewReady(var2.id())) {
                float var11 = Math.min(var7, var8) * 0.36F;
                MsdfFont.drawCenteredText$default(
                        FontRegistry.INSTANCE.getICON().priority(ClientRenderPipeline.GUI_SPECIAL),
                        AvatarManager.isFiguraLoaded() && !AvatarManager.hasPreviewFailed(var2.id())
                                ? "g"
                                : "!",
                        var9 + var7 * 0.5F,
                        var10 + (var8 - var11) * 0.48F,
                        var11,
                        ThemeColors.INSTANCE.value(var3 * 0.42F),
                        0.0F,
                        32,
                        null);
            }
        }
    }

    private final boolean isModelsCategory() {
        return Intrinsics.areEqual(this.category, ModuleCategories.getMODELS());
    }

    public final void setSearchQuery(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "query");
        String var10000 = StringsKt.trim((CharSequence) var1).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        String var2 = var10000;
        if (!Intrinsics.areEqual(var2, this.normalizedSearch)) {
            this.normalizedSearch = var2;
            if (this.isModelsCategory()) {
                this.scroll = new ScrollUtil(0.0F, 1, null);
            } else {
                this.syncModuleStates();
                this.scroll = new ScrollUtil(0.0F, 1, null);
            }
        }
    }

    private final void renderModules(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            int var7,
            int var8,
            float var9) {
        Iterator var10 = this.moduleStates.entrySet().iterator();

        while (var10.hasNext()) {
            Object var10000 = ((Entry) var10.next()).getValue();
            Intrinsics.checkNotNullExpressionValue(var10000, "<get-value>(...)");
            AvatarCategoryComponentModuleLayoutState var11 =
                    (AvatarCategoryComponentModuleLayoutState) var10000;
            AnimationUtil var18 = var11.getPresenceAnimation();
            float var10001 = var11.getPresent() ? 1.0F : 0.0F;
            Easings var13 = Easings.INSTANCE;
            float var12 =
                    RangesKt.coerceIn(
                            var18.animate(
                                    var10001, 190.0F, new StandardDecelerateEasingAdapter(var13)),
                            0.0F,
                            1.0F);
            if (!var11.getPresent() && var12 <= 0.001F) {
                var10.remove();
            } else {
                ModuleSettingsPanel var17 = var11.getComponent();
                float var14 = var2 + var11.getTargetY() + (1.0F - var12) * 5.0F;
                float var15 = var11.getPreparedHeight();
                boolean var16 = var14 + var15 > var5 && var14 < var6;
                var17.setAlpha(this.getAlpha() * var12);
                var17.setX(var1 + var11.getTargetColumn() * (var3 + var4));
                var17.setY(var14);
                var17.setWidth(var3);
                var17.setHeight(var15);
                var17.setViewport(var5, var6);
                if (var16) {
                    var17.render(var7, var8, var9);
                }
            }
        }
    }

    private final void renderModelsCards(
            RowBounds var1,
            List<AnimatedListItem<AvatarCategoryComponentModelCard>> var2,
            float var3,
            int var4,
            int var5) {
        if (!(var1.getWidth() <= 0.0F) && !(var1.getHeight() <= 0.0F)) {
            ScissorState.INSTANCE.start(
                    var1.getLeft(), var1.getTop(), var1.getWidth(), var1.getHeight());
            Iterable var6 = (Iterable) var2;
            boolean var7 = false;

            for (Object var9 : var6) {
                AnimatedListItem var10 = (AnimatedListItem) var9;
                boolean var11 = false;
                RowBounds var12 = this.modelsCardBounds(var1, var10.getPosition(), var3);
                RowBounds var13 =
                        RowBounds.copy$default(
                                var12,
                                0.0F,
                                var12.getTop() + (1.0F - var10.getPresence()) * 5.0F,
                                0.0F,
                                0.0F,
                                13,
                                null);
                if (var13.getTop() + var13.getHeight() > var1.getTop()
                        && var13.getTop() < var1.getTop() + var1.getHeight()) {
                    this.renderModelsCard(
                            var13,
                            (AvatarCategoryComponentModelCard) var10.getValue(),
                            var4,
                            var5,
                            var10.getPresence());
                }
            }

            ScissorState.INSTANCE.end();
        }
    }

    public final float scrollMaxValue() {
        return this.scroll.max();
    }

    private final boolean insideContent(float var1, float var2) {
        RowBounds var3 = this.contentArea();
        return var1 >= var3.getLeft()
                && var1 <= var3.getLeft() + var3.getWidth()
                && var2 >= var3.getTop()
                && var2 <= var3.getTop() + var3.getHeight();
    }

    private final void renderEmptyState(
            float var1, float var2, float var3, float var4, float var5) {
        float var6 = FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(12.0F);
        float var7 = -RangesKt.coerceAtLeast(var4 - var6, 0.0F) * 0.1F;
        EmptyStateRenderer.render$default(
                EmptyStateRenderer.INSTANCE,
                "Ничего не найдено",
                var1,
                var2,
                var3,
                var4,
                this.getAlpha() * var5,
                var7,
                0.0F,
                128,
                null);
    }

    private final void renderModelsEmptyState(
            RowBounds var1, AvatarCatalogModelStatus var2, int var3, int var4, float var5) {
        if (!(var1.getWidth() <= 0.0F) && !(var1.getHeight() <= 0.0F)) {
            boolean var6 = var2 == AvatarCatalogModelStatus.LOADING;
            float var10001 = var6 ? 1.0F : 0.0F;
            Easings var8 = Easings.INSTANCE;
            float var7 =
                    RangesKt.coerceIn(
                            this.modelLoadingAnimation.animate(
                                    var10001, 320.0F, new StandardDecelerateEasingAdapter(var8)),
                            0.0F,
                            1.0F);
            float var27 =
                    1.0F
                            - var7
                                    * (0.18F
                                            * (1.0F
                                                    - (float)
                                                            Math.cos(
                                                                    System.nanoTime()
                                                                            % 1600000000L
                                                                            / 1.6E9
                                                                            * Math.PI
                                                                            * 2)));
            String var9 =
                    var2 == AvatarCatalogModelStatus.LOADING
                            ? "Загружаем модели…"
                            : (var2 == AvatarCatalogModelStatus.FAILED
                                    ? "Не удалось загрузить модели"
                                    : (var2 == AvatarCatalogModelStatus.READY
                                                    && !StringsKt.isBlank(
                                                            (CharSequence) this.normalizedSearch)
                                            ? "Ничего не найдено"
                                            : "Моделей пока нет"));
            float var10 = var1.getLeft() + var1.getWidth() * 0.5F;
            boolean var11 =
                    var2 == AvatarCatalogModelStatus.FAILED
                            || var2 == AvatarCatalogModelStatus.LOADING;
            float var12 = var11 ? -23.0F + 4.0F * var7 : 0.0F;
            float var13 =
                    EmptyStateRenderer.textY$default(
                                    EmptyStateRenderer.INSTANCE,
                                    var1.getTop(),
                                    var1.getHeight(),
                                    0.0F,
                                    4,
                                    null)
                            + var12;
            EmptyStateRenderer.render$default(
                    EmptyStateRenderer.INSTANCE,
                    var9,
                    var1.getLeft(),
                    var1.getTop(),
                    var1.getWidth(),
                    var1.getHeight(),
                    this.getAlpha() * var5 * var27,
                    var12,
                    0.0F,
                    128,
                    null);
            if (!var11) {
                this.modelRetryBounds = null;
            } else {
                float var14 = var13 + FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(12.0F) + 7.0F;
                List var15 =
                        var6
                                ? CollectionsKt.listOf("Это может занять несколько секунд.")
                                : this.modelCatalog.failureHints();
                AnimationUtil var10000 = this.modelHintHeightAnimation;
                var10001 = RangesKt.coerceAtLeast(var15.size() - 2, 0) * 10;
                Easings var17 = Easings.INSTANCE;
                float var16 =
                        var10000.animate(
                                var10001, 320.0F, new StandardDecelerateEasingAdapter(var17));
                Iterable var28 = (Iterable) var15;
                boolean var18 = false;
                int var19 = 0;

                for (Object var21 : var28) {
                    int var22 = var19++;
                    if (var22 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }

                    String var23 = (String) var21;
                    int var24 = var22;
                    boolean var25 = false;
                    float var26 =
                            Math.min(
                                    6.5F,
                                    6.5F
                                            * RangesKt.coerceAtLeast(var1.getWidth() - 12.0F, 1.0F)
                                            / RangesKt.coerceAtLeast(
                                                    MsdfFont.getWidth$default(
                                                            FontRegistry.INSTANCE.getGS_MEDIUM(),
                                                            var23,
                                                            6.5F,
                                                            0.0F,
                                                            4,
                                                            null),
                                                    1.0F));
                    MsdfFont.drawCenteredText$default(
                            FontRegistry.INSTANCE
                                    .getGS_MEDIUM()
                                    .priority(ClientRenderPipeline.GUI_TEXT),
                            var23,
                            var10,
                            var14 + var24 * 10.0F,
                            var26,
                            ThemeColors.INSTANCE.value(this.getAlpha() * 0.58F * var5 * var27),
                            0.0F,
                            32,
                            null);
                }

                RowBounds var29 =
                        new RowBounds(
                                var10 - 43.0F, var14 + 24.0F + var16 - 8.0F * var7, 86.0F, 19.0F);
                this.modelRetryBounds = var6 ? null : var29;
                var18 = !var6 && this.inside(var29, var3, var4);
                var10001 = var18 ? 1.0F : 0.0F;
                Easings var32 = Easings.INSTANCE;
                float var31 =
                        RangesKt.coerceIn(
                                this.modelRetryHoverAnimation.animate(
                                        var10001,
                                        170.0F,
                                        new StandardDecelerateEasingAdapter(var32)),
                                0.0F,
                                1.0F);
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(ClientRenderPipeline.GUI_RECT)
                        .color(
                                ThemeColors.INSTANCE.surface(
                                        this.getAlpha() * var5 * (0.04F + 0.04F * var31)))
                        .round(3.5F)
                        .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                        .border(
                                1.0F,
                                ThemeColors.INSTANCE.title(
                                        this.getAlpha() * var5 * (0.08F + 0.08F * var31)))
                        .draw(var29.getLeft(), var29.getTop(), var29.getWidth(), var29.getHeight());
                MsdfFont.drawCenteredText$default(
                        FontRegistry.INSTANCE
                                .getGS_MEDIUM()
                                .priority(ClientRenderPipeline.GUI_TEXT),
                        var6 ? "Загружаем…" : "Повторить загрузку",
                        var10,
                        var29.getTop() + (var29.getHeight() - 6.0F) * 0.46F,
                        6.0F,
                        ThemeColors.INSTANCE.title(
                                this.getAlpha()
                                        * var5
                                        * var27
                                        * (0.64F + 0.24F * var31 * (1.0F - var7))),
                        0.0F,
                        32,
                        null);
            }
        }
    }

    public void render(int var1, int var2, float var3) {
        super.render(var1, var2, var3);
        RowBounds var4 = this.contentArea();
        if (this.isModelsCategory()) {
            this.renderModelsContent(var4, var1, var2);
        } else {
            this.refreshVisibleModulesIfNeeded();
            RowBounds var5 = var4;
            float var6 = var5.getLeft();
            float var7 = var5.getTop();
            float var8 = var5.getWidth();
            float var9 = var5.getHeight();
            float var10 = this.getPadding();
            float var11 = RangesKt.coerceAtLeast((var8 - var10) * 0.5F, 0.0F);
            float var12 = this.layoutModules();
            this.cachedTotalHeight = var12;
            this.cachedViewHeight = var9;
            this.scroll.setMax(RangesKt.coerceAtLeast(var12 - var9, 0.0F));
            this.scroll.update();
            float var13 = this.scroll.value();
            ScissorState.INSTANCE.start(var6, var7, var8, var9);
            float var14 = var7 + var9;
            this.renderModules(var6, var7 - var13, var11, var10, var7, var14, var1, var2, var3);
            ScissorState.INSTANCE.end();
            AnimationUtil var10000 = this.emptyStateAnimation;
            float var10001 = this.filteredModules().isEmpty() ? 1.0F : 0.0F;
            Easings var16 = Easings.INSTANCE;
            float var15 =
                    RangesKt.coerceIn(
                            var10000.animate(
                                    var10001, 190.0F, new StandardDecelerateEasingAdapter(var16)),
                            0.0F,
                            1.0F);
            if (var15 > 0.001F) {
                this.renderEmptyState(var6, var7, var8, var9, var15);
            }
        }
    }

    private final void handleModelsClick(int var1, int var2, int var3) {
        if (var3 == 0) {
            RowBounds var4 = this.contentArea();
            if (this.inside(var4, var1, var2)) {
                RowBounds var5 = this.modelRetryBounds;
                if (var5 != null
                        && this.inside(var5, var1, var2)
                        && this.modelCatalog.status() != AvatarCatalogModelStatus.LOADING) {
                    this.modelCatalog.retry();
                    this.modelRetryBounds = null;
                } else {
                    Iterable var6 = (Iterable) this.renderedModelCards;
                    boolean var7 = false;
                    Iterable var8 = var6;
                    Collection var9 = (Collection) (new ArrayList());
                    boolean var10 = false;

                    for (Object var12 : var8) {
                        AnimatedListItem var13 = (AnimatedListItem) var12;
                        boolean var14 = false;
                        if (var13.getPresent()) {
                            var9.add(var12);
                        }
                    }

                    var6 = (Iterable & List) var9;
                    var7 = false;

                    for (Object var19 : var6) {
                        AnimatedListItem var20 = (AnimatedListItem) var19;
                        boolean var21 = false;
                        AvatarInstallerAvatarEntry var22 =
                                ((AvatarCategoryComponentModelCard) var20.getValue()).getAvatar();
                        RowBounds var23 =
                                this.modelsCardBounds(
                                        var4, var20.getPosition(), this.scroll.value());
                        if (this.inside(var23, var1, var2)) {
                            String var24 = var22.id();
                            boolean var15 =
                                    Intrinsics.areEqual(this.selectedModelAvatarId, var24)
                                            || AvatarManager.isApplied(var24)
                                            || AvatarManager.isApplying(var24);
                            if (var15) {
                                this.selectedModelAvatarId = "";
                                AvatarManager.removeAppliedAvatar();
                            } else {
                                Intrinsics.checkNotNull(var24);
                                this.selectedModelAvatarId = var24;
                                AvatarManager.installAndApplyAsync(var24);
                            }

                            return;
                        }
                    }
                }
            }
        }
    }

    public void onMouseClick(int var1, int var2, int var3) {
        super.onMouseClick(var1, var2, var3);
        if (this.insideContent(var1, var2)) {
            if (this.isModelsCategory()) {
                this.handleModelsClick(var1, var2, var3);
            } else {
                Collection var10000 = this.moduleStates.values();
                Intrinsics.checkNotNullExpressionValue(var10000, "<get-values>(...)");
                Iterable var4 = (Iterable) var10000;
                boolean var5 = false;
                Iterable var6 = var4;
                Collection var7 = (Collection) (new ArrayList());
                boolean var8 = false;

                for (Object var10 : var6) {
                    AvatarCategoryComponentModuleLayoutState var11 =
                            (AvatarCategoryComponentModuleLayoutState) var10;
                    boolean var12 = false;
                    if (var11.getPresent()) {
                        var7.add(var10);
                    }
                }

                var4 = (Iterable & List) var7;
                var5 = false;

                for (Object var16 : var4) {
                    AvatarCategoryComponentModuleLayoutState var17 =
                            (AvatarCategoryComponentModuleLayoutState) var16;
                    boolean var18 = false;
                    var17.getComponent().onMouseClick(var1, var2, var3);
                }
            }
        }
    }

    private final void renderModelsContent(RowBounds var1, int var2, int var3) {
        Iterable var5 = (Iterable) this.modelCatalog.cards(this.normalizedSearch);
        boolean var6 = false;
        Iterable var7 = var5;
        Collection var8 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
        boolean var9 = false;

        for (Object var11 : var7) {
            AvatarInstallerAvatarEntry var12 = (AvatarInstallerAvatarEntry) var11;
            Collection var14 = var8;
            boolean var13 = false;
            String var10002 = var12.id();
            Intrinsics.checkNotNullExpressionValue(var10002, "id(...)");
            var14.add(new AvatarCategoryComponentModelCard(var10002, var12));
        }

        List var4 = (List) var8;
        AvatarCatalogModelStatus var15 = this.modelCatalog.status();
        this.renderedModelCards =
                this.modelListAnimations.update(
                        var4, (Function1) AvatarCategoryComponentKeyAdapter.INSTANCE);
        this.cachedTotalHeight = this.modelsCardsHeight(var4.size());
        this.cachedViewHeight = var1.getHeight();
        this.scroll.setMax(
                RangesKt.coerceAtLeast(this.cachedTotalHeight - this.cachedViewHeight, 0.0F));
        this.scroll.update();
        this.renderModelsCards(var1, this.renderedModelCards, this.scroll.value(), var2, var3);
        AnimationUtil var10000 = this.emptyStateAnimation;
        float var10001 = var4.isEmpty() ? 1.0F : 0.0F;
        Easings var17 = Easings.INSTANCE;
        float var16 =
                RangesKt.coerceIn(
                        var10000.animate(
                                var10001, 190.0F, new StandardDecelerateEasingAdapter(var17)),
                        0.0F,
                        1.0F);
        if (var16 > 0.001F) {
            this.renderModelsEmptyState(var1, var15, var2, var3, var16);
        } else {
            this.modelRetryBounds = null;
        }
    }

    private final RowBounds modelsCardBoundsAtIndex(RowBounds var1, int var2, float var3) {
        float var4 =
                RangesKt.coerceAtLeast(
                        (var1.getWidth() - this.getPadding() * (this.modelsCardColumns - 1))
                                / this.modelsCardColumns,
                        0.0F);
        int var5 = var2 / this.modelsCardColumns;
        int var6 = var2 % this.modelsCardColumns;
        return new RowBounds(
                var1.getLeft() + var6 * (var4 + this.getPadding()),
                var1.getTop() - var3 + var5 * (this.modelsCardHeight + this.getPadding()),
                var4,
                this.modelsCardHeight);
    }

    private static final CharSequence currentModuleSignature$lambda$0(ClientModule var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return (CharSequence) (var0.getCategory().getName() + ":" + var0.getName());
    }

    private final boolean inside(RowBounds var1, float var2, float var3) {
        return var2 >= var1.getLeft()
                && var2 <= var1.getLeft() + var1.getWidth()
                && var3 >= var1.getTop()
                && var3 <= var1.getTop() + var1.getHeight();
    }

    @NotNull
    public final ModuleCategory getCategory() {
        return this.category;
    }

    public final void scrollWheel(float var1) {
        this.scroll.scroll(var1 * 2.5F);
    }

    private final RowBounds contentArea() {
        float var1 = this.getX() + this.panelWidth + this.getPadding();
        float var2 = this.getX() + this.getWidth() - 13.333F;
        float var3 = this.getY() + this.contentTopOffset;
        float var4 = RangesKt.coerceAtLeast(var2 - var1, 0.0F);
        float var5 =
                RangesKt.coerceAtLeast(
                        this.getY() + this.getHeight() - var3 - this.getPadding(), 0.0F);
        return new RowBounds(var1, var3, var4, var5);
    }

    private final boolean isModuleCategory() {
        return MODULE_CATEGORIES.contains(this.category);
    }

    public final float scrollViewHeight() {
        return this.cachedViewHeight;
    }

    private final String currentModuleSignature() {
        return KotlinDefaults.joinToString$default(
                (Iterable<ClientModule>) this.filteredModules(),
                (CharSequence) "\u0000",
                null,
                null,
                0,
                null,
                (Function1<ClientModule, CharSequence>)
                        AvatarCategoryComponent::currentModuleSignature$lambda$0,
                30,
                null);
    }

    private final float modelsCardsHeight(int var1) {
        if (var1 <= 0) {
            return 0.0F;
        }

        int var2 = (var1 + this.modelsCardColumns - 1) / this.modelsCardColumns;
        return var2 * this.modelsCardHeight + (var2 + -1) * this.getPadding();
    }

    private final void renderModelsCard(
            RowBounds var1, AvatarCategoryComponentModelCard var2, int var3, int var4, float var5) {
        AvatarInstallerAvatarEntry var6 = var2.getAvatar();
        boolean var7 = this.inside(var1, var3, var4);
        boolean var8 =
                Intrinsics.areEqual(var6.id(), this.selectedModelAvatarId)
                        || AvatarManager.isApplied(var6.id());
        Map var10 = (Map) this.modelHoverAnimations;
        String var11 = var2.getKey();
        boolean var12 = false;
        Object hoverMapValue = var10.get(var11);
        Object var10000;
        if (hoverMapValue == null) {
            boolean var14 = false;
            AnimationUtil var25 = new AnimationUtil(0.0F, 1, null);
            var10.put(var11, var25);
            var10000 = var25;
        } else {
            var10000 = hoverMapValue;
        }

        AnimationUtil hoverAnimation = (AnimationUtil) var10000;
        float var10001 = var7 ? 1.0F : 0.0F;
        Easings var16 = Easings.INSTANCE;
        float var9 =
                RangesKt.coerceIn(
                        hoverAnimation.animate(
                                var10001, 180.0F, new StandardDecelerateEasingAdapter(var16)),
                        0.0F,
                        1.0F);
        Map var18 = (Map) this.modelSelectionAnimations;
        String var21 = var2.getKey();
        boolean selectionLookupInline = false;
        Object selectionMapValue = var18.get(var21);
        if (selectionMapValue == null) {
            boolean var15 = false;
            AnimationUtil var28 = new AnimationUtil(0.0F, 1, null);
            var18.put(var21, var28);
            var10000 = var28;
        } else {
            var10000 = selectionMapValue;
        }

        AnimationUtil selectionAnimation = (AnimationUtil) var10000;
        var10001 = var8 ? 1.0F : 0.0F;
        Easings var19 = Easings.INSTANCE;
        float var17 =
                RangesKt.coerceIn(
                        selectionAnimation.animate(
                                var10001, 220.0F, new EmphasizedDecelerateEasingAdapter(var19)),
                        0.0F,
                        1.0F);
        float var20 = this.getAlpha() * var5;
        Color var22 = ThemeColors.INSTANCE.surface(var20 * (0.03F + 0.02F * var17 + 0.01F * var9));
        Color var13 = ThemeColors.INSTANCE.title(var20 * (0.05F + 0.03F * var17 + 0.025F * var9));
        Color var26 = ThemeColors.INSTANCE.value(var20 * (0.34F + 0.12F * var9));
        Color var29 =
                RenderColors.INSTANCE.interpolateColor(
                        var26, ThemeColors.INSTANCE.title(var20 * (0.86F + 0.14F * var9)), var17);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.GUI_RECT)
                .color(var22)
                .round(4.0F)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0F, var13)
                .draw(var1.getLeft(), var1.getTop(), var1.getWidth(), var1.getHeight());
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.GUI_RECT)
                .color(var29)
                .round(0.3F)
                .draw(
                        var1.getLeft() + var1.getWidth() - this.getPadding() * 1.5F,
                        var1.getTop() + this.getPadding(),
                        2.5F,
                        2.5F);
        this.renderModelPreview(var1, var6, var20);
    }

    public final void setScrollProgress(float var1, boolean var2) {
        float var3 = this.scroll.max();
        if (var3 <= 0.0F) {
            this.scroll.setValue(0.0F).setTargetValue(0.0F);
        } else {
            float var4 = -var3 * RangesKt.coerceIn(var1, 0.0F, 1.0F);
            this.scroll.setTargetValue(var4);
            if (var2) {
                this.scroll.setValue(var4);
            }
        }
    }

    public final float scrollContentHeight() {
        return this.cachedTotalHeight;
    }

    public final float scrollOffsetValue() {
        return this.scroll.value();
    }

    public AvatarCategoryComponent(@NotNull ModuleCategory var1, float var2, float var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public void onMouseScroll(int var1, int var2, float var3) {
        super.onMouseScroll(var1, var2, var3);
        if (this.insideContent(var1, var2)) {
            this.scrollWheel(var3);
        }
    }

    private final List<ClientModule> filteredModules() {
        boolean var32;

        List var10000;
        if (StringsKt.isBlank((CharSequence) this.normalizedSearch)) {
            Iterable var1 = (Iterable) this.categoryModules;
            boolean var2 = false;
            Iterable var3 = var1;
            Collection var4 = (Collection) (new ArrayList());
            boolean var5 = false;

            for (Object var7 : var3) {
                ClientModule var8 = (ClientModule) var7;
                boolean var9 = false;
                if (var8.isVisibleInGui()) {
                    var4.add(var7);
                }
            }

            var10000 = (List) var4;
        } else {
            if (!this.isModuleCategory()) {
                var10000 = this.categoryModules;
            } else {
                Iterable var12 = (Iterable) ModuleManager.INSTANCE.getModules();
                boolean var14 = false;
                Iterable var16 = var12;
                Collection var18 = (Collection) (new ArrayList());
                boolean var20 = false;

                for (Object var24 : var16) {
                    ClientModule var26 = (ClientModule) var24;
                    boolean var10 = false;
                    if (MODULE_CATEGORIES.contains(var26.getCategory())) {
                        var18.add(var24);
                    }
                }

                var10000 = (List) var18;
            }

            List var11 = var10000;
            Iterable var13 = (Iterable) var11;
            boolean var15 = false;
            Iterable var17 = var13;
            Collection var19 = (Collection) (new ArrayList());
            boolean var21 = false;

            for (Object var25 : var17) {
                label39:
                {
                    label38:
                    {
                        ClientModule var27 = (ClientModule) var25;
                        boolean var28 = false;
                        if (var27.isVisibleInGui()) {
                            String var30 = var27.getName().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(var30, "toLowerCase(...)");
                            if (KotlinDefaults.contains$default(
                                    (CharSequence) var30,
                                    (CharSequence) this.normalizedSearch,
                                    false,
                                    2,
                                    null)) {
                                break label38;
                            }

                            String var31 = var27.getDesc().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(var31, "toLowerCase(...)");
                            if (KotlinDefaults.contains$default(
                                    (CharSequence) var31,
                                    (CharSequence) this.normalizedSearch,
                                    false,
                                    2,
                                    null)) {
                                break label38;
                            }
                        }

                        var32 = false;
                        break label39;
                    }

                    var32 = true;
                }

                if (var32) {
                    var19.add(var25);
                }
            }

            var10000 = (List) var19;
        }

        return var10000;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull ModuleCategory var1, float var2, float var3) {

        Intrinsics.checkNotNullParameter(var1, "category");

        return null;
    }

    private AvatarCategoryComponent(
            ConstructorPrelude1 constructorPrelude,
            @NotNull ModuleCategory var1,
            float var2,
            float var3) {
        super();
        this.category = var1;
        this.panelWidth = var2;
        this.contentTopOffset = var3;
        this.modelsCardColumns = 4;
        this.modelsCardHeight = 74.0F;
        this.modelsPreviewMaxWidth = 40.0F;
        this.modelCatalog = new AvatarCatalogModel();
        this.modelListAnimations = new AnimatedList(0.0F, 0.0F, 3, null);
        this.modelHoverAnimations = new HashMap();
        this.modelSelectionAnimations = new HashMap();
        this.modelRetryHoverAnimation = new AnimationUtil(0.0F, 1, null);
        this.modelLoadingAnimation = new AnimationUtil(0.0F, 1, null);
        this.modelHintHeightAnimation = new AnimationUtil(0.0F, 1, null);
        this.renderedModelCards = CollectionsKt.emptyList();
        this.selectedModelAvatarId = "";
        Iterable var4 = (Iterable) ModuleManager.INSTANCE.getModules();
        AvatarCategoryComponent var13 = this;
        boolean var5 = false;
        Iterable var6 = var4;
        Collection var7 = (Collection) (new ArrayList());
        boolean var8 = false;

        for (Object var10 : var6) {
            ClientModule var11 = (ClientModule) var10;
            boolean var12 = false;
            if (Intrinsics.areEqual(var11.getCategory(), this.category)) {
                var7.add(var10);
            }
        }

        this.categoryModules = (List<ClientModule>) var7;
        this.moduleStates = new LinkedHashMap();
        this.emptyStateAnimation = new AnimationUtil(0.0F, 1, null);
        this.scroll = new ScrollUtil(0.0F, 1, null);
        this.normalizedSearch = "";
        this.lastModuleSignature = "";
        this.syncModuleStates();
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void setScrollProgress$default(
            AvatarCategoryComponent avatarCategoryComponent,
            float f,
            boolean bl,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        avatarCategoryComponent.setScrollProgress(f, bl);
    }

    static {
        ModuleCategory[] var0 =
                new ModuleCategory[] {
                    ModuleCategories.getRENDER(),
                    ModuleCategories.getPLAYER(),
                    ModuleCategories.getHUD()
                };
        Companion = new AvatarCategoryComponentCompanion(null);
        MODULE_CATEGORIES = SetsKt.setOf(var0);
    }
}
