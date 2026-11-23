package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.config.ConfigEntry;
import kotakbaz.rain.config.ConfigManager;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.effect.PanelGlowRenderer;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.social.cloud.CloudConfigOrigin;
import kotakbaz.rain.ui.animation.AnimatedList;
import kotakbaz.rain.ui.animation.AnimatedListItem;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.api.BaseComponent;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.menu.ConfigEntryActionBounds;
import kotakbaz.rain.ui.menu.ConfigStorageTab;
import kotakbaz.rain.ui.menu.layout.ConfigActionRect;
import kotakbaz.rain.ui.menu.layout.ConfigActionTarget;
import kotakbaz.rain.ui.menu.layout.PanelBounds;
import kotakbaz.rain.ui.menu.render.EmptyStateRenderer;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.ScrollUtil;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

public final class ConfigCategoryComponent extends BaseComponent implements PipelinedRender {
    @NotNull private final Function1<Boolean, Unit> onPageChanged;
    @NotNull private String renamingConfigText;
    private float pageSlideDirection;
    @Nullable private String settingsPopupConfigName;
    @NotNull private List<AnimatedListItem<ConfigEntryComponent>> renderedConfigEntries;
    private final float contentTopOffset;
    private final float settingsPopupTextSize;
    @NotNull private ScrollUtil scroll;
    @NotNull private List<ConfigEntry> configs;
    @NotNull private final AnimationUtil pageContentAnimation;
    private final int configNameMaxLength;
    @NotNull private final AnimationUtil emptyStateAnimation;
    private final float settingsPopupButtonHeight;
    @NotNull private final List<AnimationUtil> settingsPopupButtonHoverAnimations;
    private float cachedTotalHeight;
    private final float settingsPopupHeight;
    private final int columnCount;
    @Nullable private String renamingConfigName;
    @NotNull private final Function2<String, String, Unit> onDeleteOwnedCloud;
    @NotNull private final Pair<String, String> updateConfigButton;
    private final float panelWidth;
    private int configStateVersion;
    private final float settingsPopupIconGap;
    private final float settingsPopupIconSize;
    @NotNull private final Pair<String, String> renameConfigButton;
    private final float settingsPopupInset;
    private float cachedViewHeight;
    @NotNull private final Function1<String, Unit> onShareConfig;
    private final float settingsPopupButtonGap;
    private final float settingsPopupTextOpticalOffset;
    @NotNull private final Function1<String, Unit> onSaveToCloud;
    private boolean settingsPopupOpen;
    @NotNull private final AnimationUtil settingsPopupAnimation;
    @NotNull private final ArrayList<ConfigEntryComponent> configEntries;
    @NotNull private final Pair<String, String> shareConfigButton;
    @NotNull private ConfigStorageTab currentPage;
    private final float settingsPopupButtonHorizontalPadding;
    @NotNull private final Function1<String, Unit> onUpdateConfig;
    @NotNull private final Function2<String, String, Unit> onDeleteReceivedCloud;
    @NotNull private final Pair<String, String> saveCloudConfigButton;
    @NotNull private final AnimatedList<String, ConfigEntryComponent> configListAnimations;

    private final ConfigActionTarget activeSettingsPopup(PanelBounds var1) {
        String var2 = this.settingsPopupConfigName;
        if (var2 == null) {
            return null;
        }

        Iterable var5 = (Iterable) this.configEntries;
        boolean var6 = false;
        Iterator var7 = var5.iterator();

        Object var10000;
        while (true) {
            if (var7.hasNext()) {
                Object var8 = var7.next();
                ConfigEntryComponent var9 = (ConfigEntryComponent) var8;
                boolean var10 = false;
                if (!Intrinsics.areEqual(var9.getConfigName(), var2)) {
                    continue;
                }

                var10000 = var8;
                break;
            }

            var10000 = null;
            break;
        }

        ConfigEntryComponent popupEntry = (ConfigEntryComponent) var10000;
        if (popupEntry == null) {
            return null;
        } else {
            ConfigEntryComponent var3 = popupEntry;
            float var4 = var1.getTop() + var1.getHeight();
            if (!(var3.getY() + var3.getHeight() <= var1.getTop()) && !(var3.getY() >= var4)) {
                ConfigEntryActionBounds var11 = var3.settingsButtonBounds();
                float var12 =
                        var11.getTop() + (var11.getHeight() - this.settingsPopupHeight) * 0.5F;
                float var13 =
                        RangesKt.coerceIn(
                                var12,
                                var1.getTop(),
                                RangesKt.coerceAtLeast(
                                        var4 - this.settingsPopupHeight, var1.getTop()));
                return new ConfigActionTarget(
                        var2,
                        new ConfigActionRect(
                                var11.getRight() + this.getPadding() * 0.4F,
                                var13,
                                this.getSettingsPopupWidth(),
                                this.settingsPopupHeight));
            } else {
                return null;
            }
        }
    }

    private final void syncEntries(boolean var1) {
        if (var1) {
            ConfigManager.INSTANCE.refreshVisibleConfigsNow();
        }

        int var2 = ConfigManager.INSTANCE.getStateVersion();
        if (var1 || var2 != this.configStateVersion) {
            List var3 = ConfigManager.INSTANCE.getVisibleConfigs();
            Iterable var5 = (Iterable) var3;
            boolean var6 = false;
            Iterable var7 = var5;
            Collection var8 = (Collection) (new ArrayList());
            int var9 = 0;

            for (Object var11 : var7) {
                ConfigEntry var12 = (ConfigEntry) var11;
                boolean var13 = false;

                if (switch (this.currentPage) {
                    case LOCAL -> var12.getCloudOrigin() == null;
                    case CLOUD -> var12.getCloudOrigin() != null;
                    default -> throw new NoWhenBranchMatchedException();
                }) {
                    var8.add(var11);
                }
            }

            List var4 = (List) var8;
            boolean var23 = !Intrinsics.areEqual(var4, this.configs);
            if (var23) {
                this.configs = var4;
                var7 = (Iterable) this.configEntries;
                boolean var29 = false;
                var9 =
                        RangesKt.coerceAtLeast(
                                MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var7, 10)),
                                16);
                Iterable var37 = var7;
                Map var41 = (Map) (new LinkedHashMap(var9));
                boolean var45 = false;

                for (Object var14 : var37) {
                    ConfigEntryComponent var15 = (ConfigEntryComponent) var14;
                    Map var21 = var41;
                    boolean var16 = false;
                    var21.put(var15.getConfigName(), var14);
                }

                Map var24 = var41;
                this.configEntries.clear();
                var7 = (Iterable) var4;
                ArrayList var60 = this.configEntries;
                boolean var30 = false;
                Iterable var34 = var7;
                Collection var38 =
                        (Collection)
                                (new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
                boolean var42 = false;

                for (Object var50 : var34) {
                    Collection var22;
                    ConfigEntryComponent var63;
                    label102:
                    {
                        ConfigEntry var53 = (ConfigEntry) var50;
                        var22 = var38;
                        boolean var56 = false;
                        ConfigEntryComponent var59 =
                                (ConfigEntryComponent) var24.get(var53.getName());
                        if (var59 != null) {
                            ConfigEntryComponent var17 = var59;
                            ConfigEntryComponent var18 = var17;
                            boolean var19 = false;
                            String var10001 = var53.getDisplayName();
                            String var10002 = var53.getAuthor();
                            boolean var10003 = var53.getCloudOrigin() != null;
                            CloudConfigOrigin var10004 = var53.getCloudOrigin();
                            boolean var64 = var10004 != null ? var10004.getOwned() : false;
                            CloudConfigOrigin var10005 = var53.getCloudOrigin();
                            ConfigEntryComponent var20 =
                                    var18.matchesMetadata(
                                                    var10001,
                                                    var10002,
                                                    var10003,
                                                    var64,
                                                    var10005 != null ? var10005.getShared() : false)
                                            ? var17
                                            : null;
                            if (var20 != null) {
                                var63 = var20;
                                break label102;
                            }
                        }

                        var63 = this.createConfigEntry(var53);
                    }

                    var22.add(var63);
                }

                var60.addAll((Collection & List) var38);
                var7 = (Iterable) var4;
                boolean var31 = false;
                Iterable var35 = var7;
                Collection var39 =
                        (Collection)
                                (new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
                boolean var43 = false;

                for (Object var51 : var35) {
                    ConfigEntry var54 = (ConfigEntry) var51;
                    Collection var61 = var39;
                    boolean var57 = false;
                    var61.add(var54.getName());
                }

                if (!CollectionsKt.contains(
                        (Iterable & List) var39, this.settingsPopupConfigName)) {
                    this.closeSettingsPopup(true);
                }

                var7 = (Iterable) var4;
                boolean var32 = false;
                Iterable var36 = var7;
                Collection var40 =
                        (Collection)
                                (new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
                boolean var44 = false;

                for (Object var52 : var36) {
                    ConfigEntry var55 = (ConfigEntry) var52;
                    Collection var62 = var40;
                    boolean var58 = false;
                    var62.add(var55.getName());
                }

                if (!CollectionsKt.contains((Iterable & List) var40, this.renamingConfigName)) {
                    this.cancelConfigRename();
                }
            }

            this.configStateVersion = ConfigManager.INSTANCE.getStateVersion();
        }
    }

    private final void renderSettingsPopupButtons(
            float var1, float var2, float var3, float var4, int var5, int var6) {
        Iterable var7 = (Iterable) this.settingsPopupButtons();
        boolean var8 = false;
        int var9 = 0;

        for (Object var11 : var7) {
            int var12 = var9++;
            if (var12 < 0) {
                CollectionsKt.throwIndexOverflow();
            }

            Pair var13 = (Pair) var11;
            int var14 = var12;
            boolean var15 = false;
            String var16 = (String) var13.component1();
            String var17 = (String) var13.component2();
            float var18 =
                    var2 + var14 * (this.settingsPopupButtonHeight + this.settingsPopupButtonGap);
            boolean var19 =
                    var5 >= var1
                            && var5 <= var1 + var3
                            && var6 >= var18
                            && var6 <= var18 + this.settingsPopupButtonHeight;
            AnimationUtil var24 =
                    (AnimationUtil) this.settingsPopupButtonHoverAnimations.get(var14);
            float var10001 = var19 ? 1.0F : 0.0F;
            Easings var20 = Easings.INSTANCE;
            float var21 =
                    RangesKt.coerceIn(
                            var24.animate(
                                    var10001, 170.0F, new StandardDecelerateEasingAdapter(var20)),
                            0.0F,
                            1.0F);
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(this.textPipeline())
                    .color(ThemeColors.INSTANCE.surface((0.035F + 0.035F * var21) * var4))
                    .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                    .round(3.0F)
                    .border(1.0F, ThemeColors.INSTANCE.title((0.06F + 0.06F * var21) * var4))
                    .draw(
                            var1,
                            var18,
                            RangesKt.coerceAtLeast(var3, 0.0F),
                            this.settingsPopupButtonHeight);
            float var23 =
                    MsdfFont.getWidth$default(
                            FontRegistry.INSTANCE.getICON2(),
                            var16,
                            this.settingsPopupIconSize,
                            0.0F,
                            4,
                            null);
            float var22 = var1 + this.settingsPopupButtonHorizontalPadding;
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getICON2().priority(this.textPipeline()),
                    var16,
                    var22,
                    var18
                            + (this.settingsPopupButtonHeight
                                            - FontRegistry.INSTANCE
                                                    .getICON2()
                                                    .getHeight(this.settingsPopupIconSize))
                                    * 0.5F,
                    this.settingsPopupIconSize,
                    ThemeColors.INSTANCE.title((0.82F + 0.18F * var21) * var4),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                    var17,
                    var22 + var23 + this.settingsPopupIconGap,
                    var18
                            + (this.settingsPopupButtonHeight
                                            - FontRegistry.INSTANCE
                                                    .getGS_MEDIUM()
                                                    .getHeight(this.settingsPopupTextSize))
                                    * 0.5F
                            - this.settingsPopupTextOpticalOffset,
                    this.settingsPopupTextSize,
                    ThemeColors.INSTANCE.title((0.82F + 0.18F * var21) * var4),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
        }
    }

    private final boolean insideContent(float var1, float var2) {
        PanelBounds var3 = this.contentArea();
        return var1 >= var3.getLeft()
                && var1 <= var3.getLeft() + var3.getWidth()
                && var2 >= var3.getTop()
                && var2 <= var3.getTop() + var3.getHeight();
    }

    private final void saveConfigRename() {
        java.lang.String var18;

        if (this.renamingConfigName != null) {
            String var1 = this.renamingConfigName;
            String var2 = StringsKt.trim((CharSequence) this.renamingConfigText).toString();
            Iterable var5 = (Iterable) this.configEntries;
            boolean var6 = false;
            Iterator var7 = var5.iterator();

            Object var10000;
            while (true) {
                if (var7.hasNext()) {
                    Object var8 = var7.next();
                    ConfigEntryComponent var9 = (ConfigEntryComponent) var8;
                    boolean var10 = false;
                    if (!Intrinsics.areEqual(var9.getConfigName(), var1)) {
                        continue;
                    }

                    var10000 = var8;
                    break;
                }

                var10000 = null;
                break;
            }

            label45:
            {
                ConfigEntryComponent var4 = (ConfigEntryComponent) var10000;
                if (var4 != null) {
                    String var11 = var4.getDisplayName();
                    if (var11 != null) {
                        var18 = var11;
                        break label45;
                    }
                }

                var18 = var1;
            }

            String var3 = var18;
            if (Intrinsics.areEqual(var2, var3)) {
                this.cancelConfigRename();
                syncEntries$default(this, false, 1, null);
            } else {
                switch (ConfigManager.INSTANCE.rename(var1, var2)) {
                    case RENAMED:
                    case UNCHANGED:
                        this.cancelConfigRename();
                        syncEntries$default(this, false, 1, null);
                        if (this.currentPage == ConfigStorageTab.CLOUD) {
                            CloudConfigOrigin var12 = ConfigManager.INSTANCE.getCloudOrigin(var2);
                            if (var12 != null) {
                                CloudConfigOrigin var14 = var12;
                                CloudConfigOrigin var15 = var14;
                                boolean var16 = false;
                                CloudConfigOrigin var13 = var15.getOwned() ? var14 : null;
                                if (var13 != null) {
                                    var16 = false;
                                    this.onSaveToCloud.invoke(var2);
                                }
                            }
                        }
                        break;
                    case NOT_FOUND:
                        this.cancelConfigRename();
                        this.syncEntries(true);
                    case ALREADY_EXISTS:
                    case INVALID_NAME:
                    case SAVE_FAILED:
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    private final ConfigEntryComponent createConfigEntry(ConfigEntry var1) {
        CloudConfigOrigin ownedOrigin;
        CloudConfigOrigin sharedOrigin;
        return new ConfigEntryComponent(
                var1.getName(),
                var1.getDisplayName(),
                var1.getAuthor(),
                var1.getCloudOrigin() != null,
                (ownedOrigin = var1.getCloudOrigin()) != null ? ownedOrigin.getOwned() : false,
                (sharedOrigin = var1.getCloudOrigin()) != null ? sharedOrigin.getShared() : false,
                rain$configEntry$0(this),
                rain$configEntry$1(this),
                rain$configEntry$2(this));
    }

    public void onMouseRelease(int var1, int var2, int var3) {
        super.onMouseRelease(var1, var2, var3);
    }

    public ConfigCategoryComponent(
            float var1,
            float var2,
            @NotNull Function1<? super String, Unit> var3,
            @NotNull Function1<? super String, Unit> var4,
            @NotNull Function1<? super String, Unit> var5,
            @NotNull Function2<? super String, ? super String, Unit> var6,
            @NotNull Function2<? super String, ? super String, Unit> var7,
            @NotNull Function1<? super Boolean, Unit> var8) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6, var7, var8),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6,
                var7,
                var8);
    }

    private final String resolveTypedKey(int var1) {
        boolean var9;

        String var10000 = GLFW.glfwGetKeyName(var1, 0);
        if (var10000 == null) {
            return null;
        }

        String var2 = var10000;
        if (!this.isShiftDown()) {
            return var2;
        }

        if (Intrinsics.areEqual(var2, "-")) {
            return "_";
        }

        CharSequence var3 = (CharSequence) var2;
        boolean var4 = false;
        int var5 = 0;

        while (true) {
            if (var5 >= var3.length()) {
                var9 = true;
                break;
            }

            char var6 = var3.charAt(var5);
            char var7 = var6;
            boolean var8 = false;
            if (!Character.isLetter(var7)) {
                var9 = false;
                break;
            }

            var5++;
        }

        if (var9) {
            var10000 = var2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
        } else {
            var10000 = var2;
        }

        return var10000;
    }

    public void onKeyPress(int var1, int var2, int var3) {
        super.onKeyPress(var1, var2, var3);
        if (this.renamingConfigName != null) {
            this.handleConfigRenameKey(var3);
        }
    }

    private final void closeSettingsPopup(boolean var1) {
        this.settingsPopupOpen = false;
        if (var1) {
            AnimationUtil.animate$default(this.settingsPopupAnimation, 0.0F, 0.0F, null, 4, null);
            this.settingsPopupConfigName = null;
        }
    }

    private final float getSettingsPopupWidth() {
        float var10000 = this.settingsPopupInset * 2.0F;
        Pair[] var1 =
                new Pair[] {
                    this.renameConfigButton,
                    this.updateConfigButton,
                    this.shareConfigButton,
                    this.saveCloudConfigButton
                };
        Iterable var8 = (Iterable) CollectionsKt.listOf(var1);
        float var6 = var10000;
        Iterator var2 = var8.iterator();
        if (!var2.hasNext()) {
            throw new NoSuchElementException();
        }

        Pair var3 = (Pair) var2.next();
        boolean var4 = false;
        float var9 = this.settingsPopupButtonContentWidth(var3);

        while (var2.hasNext()) {
            Pair var10 = (Pair) var2.next();
            boolean var5 = false;
            float var11 = this.settingsPopupButtonContentWidth(var10);
            var9 = Math.max(var9, var11);
        }

        float var7 = var9;
        return var6 + var7 + this.settingsPopupButtonHorizontalPadding * 2.0F;
    }

    private final void handleConfigRenameKey(int var1) {
        switch (var1) {
            case 32:
                this.appendToConfigRename(" ");
                return;
            case 256:
                this.cancelConfigRename();
                return;
            case 257:
            case 335:
                this.saveConfigRename();
                return;
            case 259:
                this.renamingConfigText = StringsKt.dropLast(this.renamingConfigText, 1);
                return;
            case 261:
                this.renamingConfigText = "";
                return;
            default:
                String var10000 = this.resolveTypedKey(var1);
                if (var10000 != null) {
                    String var2 = var10000;
                    if (this.isAllowedConfigNameKey(var2)) {
                        this.appendToConfigRename(var2);
                    }
                }
        }
    }

    public final void showPage(boolean var1) {
        this.selectPage(var1 ? ConfigStorageTab.CLOUD : ConfigStorageTab.LOCAL);
    }

    private final void renderEmptyState(PanelBounds var1, float var2) {
        float var3 = this.getAlpha() * var2;
        String var4 =
                this.currentPage == ConfigStorageTab.LOCAL
                        ? "Локальных конфигов нет"
                        : "Cloud-конфигов нет";
        String var5 =
                this.currentPage == ConfigStorageTab.LOCAL
                        ? "Создай первый конфиг кнопкой сверху"
                        : "Активируй ключ кнопкой сверху";
        float var6 = 5.8F;
        float var7 = var1.getLeft() + var1.getWidth() * 0.5F;
        float var8 = 4.0F;
        float var9 = var8 + FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(var6);
        float var10 = -12.0F;
        float var11 =
                EmptyStateRenderer.INSTANCE.textY(var1.getTop(), var1.getHeight(), var9) + var10;
        EmptyStateRenderer.INSTANCE.render(
                var4,
                var1.getLeft(),
                var1.getTop(),
                var1.getWidth(),
                var1.getHeight(),
                var3,
                var10,
                var9);
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                var5,
                var7,
                var11 + FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(12.0F) + var8,
                var6,
                ThemeColors.INSTANCE.value(0.38F * var3),
                0.0F,
                32,
                null);
    }

    private final PanelBounds contentArea() {
        return this.baseContentArea();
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

    private final float contentHeight() {
        if (this.configEntries.isEmpty()) {
            return 0.0F;
        }

        int var1 = (this.configEntries.size() + this.columnCount - 1) / this.columnCount;
        float var2 =
                ((ConfigEntryComponent) CollectionsKt.first((List) this.configEntries))
                        .getDefaultHeight();
        return var1 * var2 + (var1 + -1) * this.getPadding();
    }

    private final void renderSettingsPopup(PanelBounds var1, int var2, int var3) {
        ConfigActionTarget var10000 = this.activeSettingsPopup(var1);
        if (var10000 != null) {
            ConfigActionTarget var4 = var10000;
            float var10001 = this.settingsPopupOpen ? 1.0F : 0.0F;
            Easings var6 = Easings.INSTANCE;
            float var5 =
                    RangesKt.coerceIn(
                            this.settingsPopupAnimation.animate(
                                    var10001, 180.0F, new StandardDecelerateEasingAdapter(var6)),
                            0.0F,
                            1.0F);
            if (var5 <= 0.001F) {
                if (!this.settingsPopupOpen) {
                    this.settingsPopupConfigName = null;
                }
            } else {
                float var11 = this.getAlpha() * var5;
                float var7 = var4.getBounds().getLeft() - (1.0F - var5) * 4.0F;
                float var8 =
                        ConfigManager.INSTANCE.isConfigActive(var4.getConfigName()) ? 1.0F : 0.0F;
                float var9 = 0.03F + 0.02F * var8;
                float var10 = 0.05F + 0.03F * var8;
                PanelGlowRenderer.draw$default(
                        PanelGlowRenderer.INSTANCE,
                        this.textPipeline(),
                        var7,
                        var4.getBounds().getTop(),
                        var4.getBounds().getWidth(),
                        var4.getBounds().getHeight(),
                        4.0F,
                        var11,
                        0.0F,
                        128,
                        null);
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(this.textPipeline())
                        .color(ThemeColors.INSTANCE.panel(var11))
                        .round(4.0F)
                        .draw(
                                var7,
                                var4.getBounds().getTop(),
                                var4.getBounds().getWidth(),
                                var4.getBounds().getHeight());
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(this.textPipeline())
                        .color(ThemeColors.INSTANCE.surface(var9 * var11))
                        .round(4.0F)
                        .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                        .border(1.0F, ThemeColors.INSTANCE.title(var10 * var11))
                        .draw(
                                var7,
                                var4.getBounds().getTop(),
                                var4.getBounds().getWidth(),
                                var4.getBounds().getHeight());
                this.renderSettingsPopupButtons(
                        var7 + this.settingsPopupInset,
                        var4.getBounds().getTop() + this.settingsPopupInset,
                        var4.getBounds().getWidth() - this.settingsPopupInset * 2.0F,
                        var11,
                        var2,
                        var3);
            }
        }
    }

    private static final Unit createConfigEntry$lambda$2(
            ConfigCategoryComponent var0, String var1) {
        Intrinsics.checkNotNullParameter(var1, "selectedConfig");
        if (Intrinsics.areEqual(var0.settingsPopupConfigName, var1)) {
            closeSettingsPopup$default(var0, false, 1, null);
        }

        CloudConfigOrigin var2 = ConfigManager.INSTANCE.getCloudOrigin(var1);
        if (var2 != null ? var2.getOwned() : false) {
            var0.onDeleteOwnedCloud.invoke(var1, var2.getConfigId());
        } else if (var2 != null ? var2.getAccountSynced() : false) {
            var0.onDeleteReceivedCloud.invoke(var1, var2.getConfigId());
        } else if (ConfigManager.INSTANCE.remove(var1)) {
            syncEntries$default(var0, false, 1, null);
        }

        return Unit.INSTANCE;
    }

    private static final Unit createConfigEntry$lambda$0(
            ConfigCategoryComponent var0, String var1) {
        Intrinsics.checkNotNullParameter(var1, "selectedConfig");
        if (ConfigManager.INSTANCE.load(var1)) {
            syncEntries$default(var0, false, 1, null);
        }

        return Unit.INSTANCE;
    }

    @NotNull
    public ClientRenderPipeline rectPipeline() {
        return ClientRenderPipeline.GUI_RECT;
    }

    private final void startConfigRename(String var1) {
        if (!Intrinsics.areEqual(this.renamingConfigName, var1)) {
            this.renamingConfigName = var1;
            Iterable var3 = (Iterable) this.configEntries;
            ConfigCategoryComponent var9 = this;
            boolean var4 = false;
            Iterator var5 = var3.iterator();

            Object var10000;
            while (true) {
                if (var5.hasNext()) {
                    Object var6 = var5.next();
                    ConfigEntryComponent var7 = (ConfigEntryComponent) var6;
                    boolean var8 = false;
                    if (!Intrinsics.areEqual(var7.getConfigName(), var1)) {
                        continue;
                    }

                    var10000 = var6;
                    break;
                }

                var10000 = null;
                break;
            }

            String var10001;
            label21:
            {
                ConfigEntryComponent var2 = (ConfigEntryComponent) var10000;
                if (var2 != null) {
                    String var10 = var2.getDisplayName();
                    if (var10 != null) {
                        var10001 = var10;
                        break label21;
                    }
                }

                var10001 = var1;
            }

            var9.renamingConfigText = var10001;
        }
    }

    public void onMouseScroll(int var1, int var2, float var3) {
        super.onMouseScroll(var1, var2, var3);
        if (this.insideContent(var1, var2)) {
            this.scrollWheel(var3);
        }
    }

    private final void selectPage(ConfigStorageTab var1) {
        if (var1 != this.currentPage) {
            this.pageSlideDirection = var1.ordinal() > this.currentPage.ordinal() ? 1.0F : -1.0F;
            this.currentPage = var1;
            AnimationUtil.animate$default(this.pageContentAnimation, 0.0F, 0.0F, null, 4, null);
            this.scroll = new ScrollUtil(0.0F, 1, null);
            this.closeSettingsPopup(true);
            this.cancelConfigRename();
            this.configs = CollectionsKt.emptyList();
            this.configEntries.clear();
            this.configStateVersion = Integer.MIN_VALUE;
            syncEntries$default(this, false, 1, null);
            this.onPageChanged.invoke(this.currentPage == ConfigStorageTab.CLOUD);
        }
    }

    @NotNull
    public ClientRenderPipeline iconsPipeline() {
        return ClientRenderPipeline.GUI_SPECIAL;
    }

    public void render(int var1, int var2, float var3) {
        super.render(var1, var2, var3);
        syncEntries$default(this, false, 1, null);
        this.renderedConfigEntries =
                this.configListAnimations.update(
                        (List) this.configEntries,
                        (Function1) ConfigCategoryComponentConfigNameAdapter.INSTANCE);
        PanelBounds var4 = this.contentArea();
        this.cachedTotalHeight = this.contentHeight();
        this.cachedViewHeight = var4.getHeight();
        Easings var6 = Easings.INSTANCE;
        float var5 =
                RangesKt.coerceIn(
                        this.pageContentAnimation.animate(
                                1.0F, 220.0F, new StandardDecelerateEasingAdapter(var6)),
                        0.0F,
                        1.0F);
        this.scroll.setMax(
                RangesKt.coerceAtLeast(this.cachedTotalHeight - this.cachedViewHeight, 0.0F));
        this.scroll.update();
        float var22 = this.scroll.value();
        ScissorState.INSTANCE.start(
                var4.getLeft(), var4.getTop(), var4.getWidth(), var4.getHeight());
        float var7 =
                RangesKt.coerceAtLeast(
                        (var4.getWidth() - this.getPadding() * (this.columnCount - 1))
                                / this.columnCount,
                        0.0F);
        float var8 = var4.getTop() + var4.getHeight();
        Iterable var9 = (Iterable) this.renderedConfigEntries;
        boolean var10 = false;

        for (Object var12 : var9) {
            AnimatedListItem var13 = (AnimatedListItem) var12;
            boolean var14 = false;
            ConfigEntryComponent var15 = (ConfigEntryComponent) var13.getValue();
            float var16 = var15.getDefaultHeight();
            PanelBounds var17 = this.configEntryBounds(var4, var13.getPosition(), var22, var16);
            float var18 = var17.getTop() + (1.0F - var13.getPresence()) * 4.0F;
            float var19 = var18 + var16;
            boolean var20 = var19 > var4.getTop() && var18 < var8;
            var15.setAlpha(this.getAlpha() * var5 * var13.getPresence());
            var15.setX(var17.getLeft() + (1.0F - var5) * this.pageSlideDirection * 7.0F);
            var15.setY(var18);
            var15.setWidth(var7);
            var15.setHeight(var16);
            boolean var21 = ConfigManager.INSTANCE.isConfigActive(var15.getConfigName());
            var15.setSelected(var21);
            var15.setLoaded(var21);
            var15.setRenaming(Intrinsics.areEqual(var15.getConfigName(), this.renamingConfigName));
            var15.setRenameText(var15.getRenaming() ? this.renamingConfigText : "");
            if (var20) {
                var15.render(var1, var2, var3);
            }
        }

        AnimationUtil var10000 = this.emptyStateAnimation;
        float var10001 = this.configEntries.isEmpty() ? 1.0F : 0.0F;
        Easings var24 = Easings.INSTANCE;
        float var23 =
                RangesKt.coerceIn(
                        var10000.animate(
                                var10001, 190.0F, new StandardDecelerateEasingAdapter(var24)),
                        0.0F,
                        1.0F);
        if (var23 > 0.001F) {
            this.renderEmptyState(var4, var5 * var23);
        }

        ScissorState.INSTANCE.end();
        this.renderSettingsPopup(var4, var1, var2);
    }

    public final void scrollWheel(float var1) {
        this.scroll.scroll(var1 * 2.5F);
    }

    public final void resetScroll() {
        this.scroll = new ScrollUtil(0.0F, 1, null);
        this.closeSettingsPopup(true);
        this.cancelConfigRename();
        this.syncEntries(true);
    }

    private final float settingsPopupButtonContentWidth(Pair<String, String> var1) {
        String var2 = (String) var1.component1();
        String var3 = (String) var1.component2();
        return MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getICON2(),
                        var2,
                        this.settingsPopupIconSize,
                        0.0F,
                        4,
                        null)
                + this.settingsPopupIconGap
                + MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(),
                        var3,
                        this.settingsPopupTextSize,
                        0.0F,
                        4,
                        null);
    }

    public final float scrollContentHeight() {
        return this.cachedTotalHeight;
    }

    public final boolean isCloudPage() {
        return this.currentPage == ConfigStorageTab.CLOUD;
    }

    private final void cancelConfigRename() {
        this.renamingConfigName = null;
        this.renamingConfigText = "";
    }

    private final PanelBounds configEntryBoundsAtIndex(
            PanelBounds var1, int var2, float var3, float var4) {
        float var5 =
                RangesKt.coerceAtLeast(
                        (var1.getWidth() - this.getPadding() * (this.columnCount - 1))
                                / this.columnCount,
                        0.0F);
        int var6 = var2 % this.columnCount;
        int var7 = var2 / this.columnCount;
        return new PanelBounds(
                var1.getLeft() + var6 * (var5 + this.getPadding()),
                var1.getTop() - var3 + var7 * (var4 + this.getPadding()),
                var5,
                var4);
    }

    private final PanelBounds baseContentArea() {
        float var1 = this.getX() + this.panelWidth + this.getPadding();
        float var2 = this.getX() + this.getWidth() - 13.333F;
        float var3 = this.getY() + this.contentTopOffset;
        float var4 = RangesKt.coerceAtLeast(var2 - var1, 0.0F);
        float var5 =
                RangesKt.coerceAtLeast(
                        this.getY() + this.getHeight() - var3 - this.getPadding(), 0.0F);
        return new PanelBounds(var1, var3, var4, var5);
    }

    public final void clearInputFocus() {
        closeSettingsPopup$default(this, false, 1, null);
        this.cancelConfigRename();
    }

    public final float scrollViewHeight() {
        return this.cachedViewHeight;
    }

    private final boolean isAllowedConfigNameKey(String var1) {
        CharSequence var2 = (CharSequence) var1;
        boolean var3 = false;
        int var4 = 0;

        boolean var10000;
        while (true) {
            if (var4 >= var2.length()) {
                var10000 = true;
                break;
            }

            char var5 = var2.charAt(var4);
            char var6 = var5;
            boolean var7 = false;
            if (!Character.isLetterOrDigit(var6) && var6 != '-' && var6 != '_') {
                var10000 = false;
                break;
            }

            var4++;
        }

        return var10000;
    }

    private final void appendToConfigRename(String var1) {
        if (((CharSequence) var1).length() != 0
                && this.renamingConfigText.length() < this.configNameMaxLength) {
            this.renamingConfigText =
                    StringsKt.take(this.renamingConfigText + var1, this.configNameMaxLength);
        }
    }

    @NotNull
    public ClientRenderPipeline textPipeline() {
        return ClientRenderPipeline.GUI_TEXT;
    }

    private static final Unit createConfigEntry$lambda$1(
            ConfigCategoryComponent var0, String var1) {
        Intrinsics.checkNotNullParameter(var1, "selectedConfig");
        if (Intrinsics.areEqual(var0.settingsPopupConfigName, var1) && var0.settingsPopupOpen) {
            closeSettingsPopup$default(var0, false, 1, null);
        } else {
            if (!Intrinsics.areEqual(var0.settingsPopupConfigName, var1)) {
                AnimationUtil.animate$default(
                        var0.settingsPopupAnimation, 0.0F, 0.0F, null, 4, null);
            }

            var0.settingsPopupConfigName = var1;
            var0.settingsPopupOpen = true;
        }

        return Unit.INSTANCE;
    }

    private final List<Pair<String, String>> settingsPopupButtons() {
        Pair[] var1 =
                new Pair[] {
                    this.renameConfigButton,
                    this.updateConfigButton,
                    this.currentPage == ConfigStorageTab.CLOUD
                            ? this.shareConfigButton
                            : this.saveCloudConfigButton
                };
        return CollectionsKt.listOf(var1);
    }

    private final PanelBounds configEntryBounds(
            PanelBounds var1, float var2, float var3, float var4) {
        int var5 = RangesKt.coerceAtLeast((int) ((float) Math.floor(var2)), 0);
        float var6 = RangesKt.coerceIn(var2 - var5, 0.0F, 1.0F);
        PanelBounds var7 = this.configEntryBoundsAtIndex(var1, var5, var3, var4);
        PanelBounds var8 = this.configEntryBoundsAtIndex(var1, var5 + 1, var3, var4);
        return new PanelBounds(
                var7.getLeft() + (var8.getLeft() - var7.getLeft()) * var6,
                var7.getTop() + (var8.getTop() - var7.getTop()) * var6,
                var7.getWidth(),
                var4);
    }

    private final ConfigActionRect settingsPopupButtonBounds(ConfigActionTarget var1, int var2) {
        return new ConfigActionRect(
                var1.getBounds().getLeft() + this.settingsPopupInset,
                var1.getBounds().getTop()
                        + this.settingsPopupInset
                        + var2 * (this.settingsPopupButtonHeight + this.settingsPopupButtonGap),
                RangesKt.coerceAtLeast(
                        var1.getBounds().getWidth() - this.settingsPopupInset * 2.0F, 0.0F),
                this.settingsPopupButtonHeight);
    }

    private final boolean isShiftDown() {
        long var1 = MinecraftAccess.getMc().getWindow().getHandle();
        return GLFW.glfwGetKey(var1, 340) == 1 || GLFW.glfwGetKey(var1, 344) == 1;
    }

    private static final Unit _init_$lambda$0(boolean var0) {
        return Unit.INSTANCE;
    }

    public void onMouseClick(int var1, int var2, int var3) {
        super.onMouseClick(var1, var2, var3);
        float var4 = var1;
        float var5 = var2;
        ConfigActionTarget var6 = activeSettingsPopup$default(this, null, 1, null);
        if (var3 == 0 && this.settingsPopupOpen) {
            boolean var27;
            label107:
            {
                if (var6 != null) {
                    ConfigActionRect var10000 = var6.getBounds();
                    if (var10000 != null) {
                        var27 = var10000.contains(var4, var5);
                        break label107;
                    }
                }

                var27 = false;
            }

            if (var27) {
                if (this.settingsPopupButtonBounds(var6, 0).contains(var4, var5)) {
                    this.startConfigRename(var6.getConfigName());
                    closeSettingsPopup$default(this, false, 1, null);
                } else if (this.settingsPopupButtonBounds(var6, 1).contains(var4, var5)) {
                    this.onUpdateConfig.invoke(var6.getConfigName());
                    closeSettingsPopup$default(this, false, 1, null);
                } else if (this.settingsPopupButtonBounds(var6, 2).contains(var4, var5)) {
                    if (this.currentPage == ConfigStorageTab.CLOUD) {
                        this.onShareConfig.invoke(var6.getConfigName());
                    } else {
                        this.onSaveToCloud.invoke(var6.getConfigName());
                    }

                    closeSettingsPopup$default(this, false, 1, null);
                }

                return;
            }
        }

        if (var3 == 0 && this.renamingConfigName != null) {
            Iterable var8 = (Iterable) this.configEntries;
            boolean var9 = false;
            Iterator var10 = var8.iterator();

            Object var28;
            while (true) {
                if (!var10.hasNext()) {
                    var28 = null;
                    break;
                }

                Object var11 = var10.next();
                ConfigEntryComponent var12 = (ConfigEntryComponent) var11;
                boolean var13 = false;
                if (Intrinsics.areEqual(var12.getConfigName(), this.renamingConfigName)) {
                    var28 = var11;
                    break;
                }
            }

            ConfigEntryComponent var7 = (ConfigEntryComponent) var28;
            if (var7 != null ? var7.isInsideRenameEditor(var4, var5) : false) {
                return;
            }

            this.cancelConfigRename();
        }

        if (!this.insideContent(var4, var5)) {
            if (var3 == 0) {
                closeSettingsPopup$default(this, false, 1, null);
            }
        } else {
            Iterable var15 = (Iterable) this.configEntries;
            boolean var17 = false;
            boolean var29;
            if (var15 instanceof Collection && ((Collection) var15).isEmpty()) {
                var29 = false;
            } else {
                Iterator var19 = var15.iterator();

                while (true) {
                    if (!var19.hasNext()) {
                        var29 = false;
                        break;
                    }

                    Object var21 = var19.next();
                    ConfigEntryComponent var23 = (ConfigEntryComponent) var21;
                    boolean var25 = false;
                    if (var23.isInsideSettings(var4, var5)) {
                        var29 = true;
                        break;
                    }
                }
            }

            boolean var14 = var29;
            if (var3 == 0 && !var14) {
                closeSettingsPopup$default(this, false, 1, null);
            }

            var15 = (Iterable) this.configEntries;
            var17 = false;

            for (Object var22 : var15) {
                ConfigEntryComponent var24 = (ConfigEntryComponent) var22;
                boolean var26 = false;
                var24.onMouseClick(var1, var2, var3);
            }
        }
    }

    public final float scrollOffsetValue() {
        return this.scroll.value();
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            float var1,
            float var2,
            @NotNull Function1<? super String, Unit> var3,
            @NotNull Function1<? super String, Unit> var4,
            @NotNull Function1<? super String, Unit> var5,
            @NotNull Function2<? super String, ? super String, Unit> var6,
            @NotNull Function2<? super String, ? super String, Unit> var7,
            @NotNull Function1<? super Boolean, Unit> var8) {

        Intrinsics.checkNotNullParameter(var3, "onShareConfig");
        Intrinsics.checkNotNullParameter(var4, "onUpdateConfig");
        Intrinsics.checkNotNullParameter(var5, "onSaveToCloud");
        Intrinsics.checkNotNullParameter(var6, "onDeleteOwnedCloud");
        Intrinsics.checkNotNullParameter(var7, "onDeleteReceivedCloud");
        Intrinsics.checkNotNullParameter(var8, "onPageChanged");

        return null;
    }

    private ConfigCategoryComponent(
            ConstructorPrelude1 constructorPrelude,
            float var1,
            float var2,
            @NotNull Function1<? super String, Unit> var3,
            @NotNull Function1<? super String, Unit> var4,
            @NotNull Function1<? super String, Unit> var5,
            @NotNull Function2<? super String, ? super String, Unit> var6,
            @NotNull Function2<? super String, ? super String, Unit> var7,
            @NotNull Function1<? super Boolean, Unit> var8) {
        super();
        this.panelWidth = var1;
        this.contentTopOffset = var2;
        this.onShareConfig = (Function1) var3;
        this.onUpdateConfig = (Function1) var4;
        this.onSaveToCloud = (Function1) var5;
        this.onDeleteOwnedCloud = (Function2) var6;
        this.onDeleteReceivedCloud = (Function2) var7;
        this.onPageChanged = (Function1) var8;
        this.columnCount = 2;
        this.pageContentAnimation = new AnimationUtil(1.0F);
        this.configEntries = new ArrayList();
        this.configListAnimations = new AnimatedList(0.0F, 0.0F, 3, null);
        this.renderedConfigEntries = CollectionsKt.emptyList();
        this.emptyStateAnimation = new AnimationUtil(0.0F, 1, null);
        this.configs = CollectionsKt.emptyList();
        this.currentPage = ConfigStorageTab.LOCAL;
        this.pageSlideDirection = 1.0F;
        this.configStateVersion = Integer.MIN_VALUE;
        this.scroll = new ScrollUtil(0.0F, 1, null);
        this.settingsPopupAnimation = new AnimationUtil(0.0F, 1, null);
        byte var9 = 3;
        ConfigCategoryComponent var15 = this;
        ArrayList var10 = new ArrayList(var9);

        for (int var11 = 0; var11 < var9; var11++) {
            ArrayList var16 = var10;
            boolean var14 = false;
            var16.add(new AnimationUtil(0.0F, 1, null));
        }

        this.settingsPopupButtonHoverAnimations = (List<AnimationUtil>) var10;
        this.settingsPopupInset = 4.0F;
        this.settingsPopupButtonHeight = 15.0F;
        this.settingsPopupButtonGap = 2.0F;
        this.settingsPopupButtonHorizontalPadding = 5.0F;
        this.settingsPopupTextSize = 6.2F;
        this.settingsPopupTextOpticalOffset = 0.8F;
        this.settingsPopupIconSize = 6.4F;
        this.settingsPopupIconGap = 3.0F;
        this.configNameMaxLength = 24;
        this.renameConfigButton = TuplesKt.to("1", "Переименовать конфиг");
        this.updateConfigButton = TuplesKt.to("t", "Сохранить изменения");
        this.shareConfigButton = TuplesKt.to("2", "Поделится конфигом");
        this.saveCloudConfigButton = TuplesKt.to("2", "Сохранить в Cloud");
        this.settingsPopupHeight =
                this.settingsPopupInset * 2.0F
                        + this.settingsPopupButtonHeight * 3.0F
                        + this.settingsPopupButtonGap * 2.0F;
        this.renamingConfigText = "";
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void setScrollProgress$default(
            ConfigCategoryComponent configCategoryComponent,
            float f,
            boolean bl,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        configCategoryComponent.setScrollProgress(f, bl);
    }

    public static /* synthetic */ void syncEntries$default(
            ConfigCategoryComponent configCategoryComponent, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        configCategoryComponent.syncEntries(bl);
    }

    public static /* synthetic */ ConfigActionTarget activeSettingsPopup$default(
            ConfigCategoryComponent configCategoryComponent,
            PanelBounds panelBounds,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            panelBounds = configCategoryComponent.contentArea();
        }
        return configCategoryComponent.activeSettingsPopup(panelBounds);
    }

    public static /* synthetic */ void closeSettingsPopup$default(
            ConfigCategoryComponent configCategoryComponent, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        configCategoryComponent.closeSettingsPopup(bl);
    }

    public /* synthetic */ ConfigCategoryComponent(
            float f,
            float f2,
            Function1 function1,
            Function1 function12,
            Function1 function13,
            Function2 function2,
            Function2 function22,
            Function1 function14,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                f,
                f2,
                function1,
                function12,
                function13,
                function2,
                function22,
                (((n & 0x80) != 0)
                        ? (function14 =
                                (Function1<Boolean, Unit>) ConfigCategoryComponent::_init_$lambda$0)
                        : function14));
    }

    private static final Function1<String, Unit> rain$configEntry$0(
            ConfigCategoryComponent receiver) {
        return value -> ConfigCategoryComponent.createConfigEntry$lambda$0(receiver, value);
    }

    private static final Function1<String, Unit> rain$configEntry$1(
            ConfigCategoryComponent receiver) {
        return value -> ConfigCategoryComponent.createConfigEntry$lambda$1(receiver, value);
    }

    private static final Function1<String, Unit> rain$configEntry$2(
            ConfigCategoryComponent receiver) {
        return value -> ConfigCategoryComponent.createConfigEntry$lambda$2(receiver, value);
    }
}
