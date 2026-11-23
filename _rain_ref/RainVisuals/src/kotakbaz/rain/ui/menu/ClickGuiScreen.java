package kotakbaz.rain.ui.menu;

import kotakbaz.rain.account.ProfileBridge;
import kotakbaz.rain.audio.ClientSounds;
import kotakbaz.rain.client.ClickGuiSettings;
import kotakbaz.rain.client.ClientTheme;
import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.config.ConfigEntry;
import kotakbaz.rain.config.ConfigManager;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.ModuleCategory;
import kotakbaz.rain.module.modules.hud.RainUserDirectory;
import kotakbaz.rain.module.modules.render.Menu3DModule;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.effect.PanelGlowRenderer;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.matrix.RenderMatrices;
import kotakbaz.rain.render.mesh.BoxMeshRenderer;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.BlurredRectRenderer;
import kotakbaz.rain.render.shape.TextureRectRenderer;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.render.texture.RainGlTexture;
import kotakbaz.rain.render.texture.TextureLoader;
import kotakbaz.rain.server.FunTimeConnector;
import kotakbaz.rain.server.ServerContext;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.social.cloud.CloudConfigException;
import kotakbaz.rain.social.cloud.CloudConfigLibrary;
import kotakbaz.rain.social.cloud.CloudConfigOrigin;
import kotakbaz.rain.social.cloud.CloudConfigService;
import kotakbaz.rain.social.cloud.CloudShareKey;
import kotakbaz.rain.social.cloud.OwnedCloudConfig;
import kotakbaz.rain.social.cloud.ReceivedCloudConfig;
import kotakbaz.rain.ui.animation.AnimatedList;
import kotakbaz.rain.ui.animation.AnimatedListItem;
import kotakbaz.rain.ui.animation.AnimatedText;
import kotakbaz.rain.ui.animation.AnimatedTextLayer;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.SelectionTransition;
import kotakbaz.rain.ui.animation.easing.EmphasizedDecelerateEasingAdapter;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.api.CustomScreen;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.ui.menu.component.AvatarCategoryComponent;
import kotakbaz.rain.ui.menu.component.CategoryComponent;
import kotakbaz.rain.ui.menu.component.ConfigCategoryComponent;
import kotakbaz.rain.ui.menu.component.EventCategoryComponent;
import kotakbaz.rain.ui.menu.component.FriendsCategoryComponent;
import kotakbaz.rain.ui.menu.component.ModuleComponent;
import kotakbaz.rain.ui.menu.component.ThemePicker;
import kotakbaz.rain.ui.menu.component.WaypointCategoryComponent;
import kotakbaz.rain.ui.menu.layout.CategoryPage;
import kotakbaz.rain.ui.menu.layout.MenuLayout;
import kotakbaz.rain.ui.menu.layout.MenuMetrics;
import kotakbaz.rain.ui.menu.layout.PanelPageState;
import kotakbaz.rain.ui.menu.layout.PanelPageStateRenderState;
import kotakbaz.rain.ui.menu.layout.SquareBounds;
import kotakbaz.rain.ui.menu.render.AnimatedScrollBar;
import kotakbaz.rain.ui.menu.render.MenuHeaderRenderer;
import kotakbaz.rain.ui.menu.render.MenuScrollBarRendererState;
import kotakbaz.rain.ui.menu.render.UserCardRenderer;
import kotakbaz.rain.ui.menu.setting.BindSettingComponent;
import kotakbaz.rain.ui.menu.setting.BooleanSettingComponent;
import kotakbaz.rain.ui.menu.setting.ModuleSettingComponent;
import kotakbaz.rain.ui.menu.setting.SliderSettingComponent;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.util.Util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.Color;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;

public final class ClickGuiScreen extends CustomScreen implements PipelinedRender {
    @NotNull private static final AnimationUtil avatarPopupCloseHoverAnimation;
    @NotNull private static final String AVATAR_POPUP_OPEN_GUI_BIND_LABEL = "Кнопка GUI";
    @NotNull private static final String AVATAR_POPUP_OPEN_GUI_BIND_ICON = "i";
    private static final int AVATAR_POPUP_GLOW_INDEX = 7;
    @NotNull private static final AnimationUtil configCreatePopupAnimation;
    @NotNull private static final AnimationUtil eventServerConfirmAcceptHoverAnimation;
    @NotNull private static final AnimationUtil eventServerConfirmCancelHoverAnimation;
    @NotNull private static final AnimationUtil categoryIndicatorXAnim;
    @NotNull private static final String AVATAR_POPUP_INFO_URL = "https://rainvisuals.pro";
    private static final float OPEN_START_SCALE = 0.92F;
    @NotNull private static final AnimationUtil configKeyPopupHeightAnimation;
    private static boolean topBarTextSelected;
    @NotNull private static final AnimationUtil configShareCreateHoverAnimation;
    @NotNull private static final AnimationUtil configShareResultsAnimation;
    private static final float GUI_BACKGROUND_ANIMATION_DURATION = 220.0F;
    private static final float CONFIG_SHARE_BUTTON_HEIGHT = 17.0F;

    @NotNull
    private static final Map<CategoryPage, AnimatedList<ModuleCategory, ModuleCategory>>
            categoryListAnimations;

    private static final int CONFIG_SHARE_MAX_ACTIVATIONS = 1000;
    private static final int AVATAR_POPUP_TRANSPARENCY_INDEX = 5;
    private static boolean configCreateUnloadPrompt;
    private static final float CONFIG_SHARE_TRANSITION_DURATION = 240.0F;
    @NotNull private static final String AVATAR_POPUP_INFO_VALUE = "Открыть";
    private static final float CONFIG_CREATE_POPUP_WIDTH = 142.0F;
    @NotNull private static final AnimatedText configShareButtonTextTransition;
    @NotNull private static final AnimationUtil categoryIndicatorHAnim;
    @NotNull private static final BooleanSettingComponent avatarPopupGuiBackgroundComponent;
    private static final float CONFIG_SHARE_MODAL_WIDTH = 155.0F;
    private static boolean configShareManagingExisting;
    @Nullable private static Integer eventServerConfirmAnarchy;
    @NotNull private static final SliderSettingComponent avatarPopupTransparencyComponent;
    private static boolean configCreateCloudSaveMode;
    @Nullable private static ClickGuiScreenConfigShareField configShareFocusedField;
    private static final float CONFIG_SHARE_MODAL_PADDING = 7.0F;
    private static final float CONFIG_KEY_POPUP_PADDING = 7.0F;
    @NotNull private static final AnimationUtil configCreateInputFocusAnimation;
    @NotNull private static String configKeyText;
    @NotNull private static final AnimationUtil eventServerConfirmAnimation;
    @NotNull private static final AnimationUtil configShareInfinityHoverAnimation;
    @NotNull private static final SliderSettingComponent avatarPopupGuiScaleComponent;
    @NotNull private static final HashMap<String, AnimationUtil> configShareRevokeHoverAnimations;
    @Nullable private static String configShareErrorText;
    @NotNull private static final MenuHeaderRenderer topBarRenderer;
    private static final int AVATAR_POPUP_OPEN_GUI_BIND_INDEX = 2;
    @NotNull private static final AnimationUtil configCreateConfirmHoverAnimation;
    private static final float CONFIG_KEY_POPUP_GAP = 5.0F;
    private static final Logger logger;
    @NotNull private static final AnimationUtil configKeyPopupAnimation;
    private static final float topBarHeight;
    @NotNull private static final ThemePicker themeColorPicker;
    private static final float AVATAR_POPUP_SETTING_HEIGHT = 18.0F;
    @NotNull private static final AnimationUtil configKeyInputFocusAnimation;
    @NotNull private static final String AVATAR_POPUP_EMOTE_BIND_ICON = "o";
    private static final int CONFIG_KEY_LENGTH = 26;
    private static final int AVATAR_POPUP_GUI_BACKGROUND_INDEX = 6;
    @NotNull private static final String AVATAR_POPUP_HUD_SCALE_MAX_VALUE_TEXT = "200%";
    private static final int AVATAR_POPUP_SETTING_COUNT = 11;
    private static final float EVENT_SERVER_CONFIRM_HEIGHT = 68.0F;
    private static boolean configShareCheckingExisting;
    @NotNull private static final AnimationUtil configShareActivationsFocusAnimation;
    @NotNull private static final String AVATAR_POPUP_SOCIALS_ICON = "c";
    @NotNull private static final AnimationUtil configKeyUploadAnimation;
    private static final float CONFIG_SHARE_MODAL_GAP = 5.0F;

    @NotNull
    private static final HashMap<ModuleCategory, AnimationUtil> subcategoryIndicatorPositions;

    @NotNull private static final BooleanSettingComponent avatarPopupGlowComponent;
    private static boolean configShareSubmitting;
    @NotNull private static final AnimatedText themeColorTextTransition;
    private static final float AVATAR_POPUP_MARGIN = 6.0F;
    @NotNull private static final String AVATAR_POPUP_GLOW_LABEL = "Свечение";
    private static boolean configKeyInputFocused;
    @NotNull private static final String AVATAR_POPUP_HUD_SCALE_LABEL = "Размер худа";
    private static boolean configCreatePopupOpen;
    private static float categoryContentAlpha;
    private static float configShareRenderedModalHeight;
    @NotNull private static final HashMap<ModuleCategory, AnimationUtil> subcategoryIndicatorAlphas;
    @NotNull private static final AnimationUtil openAnimation;
    @NotNull private static final BooleanSettingComponent avatarPopupSocialsComponent;
    @NotNull private static final AnimatedText configKeyStatusTransition;
    @NotNull private static final AnimationUtil avatarPopupGuiBackgroundAnimation;
    @Nullable private static ClickGuiScreenAvatarPopupBindTarget avatarPopupBindCapture;
    private static boolean draggingScrollBar;
    private static final int CONFIG_SHARE_MAX_KEYS = 10;
    @NotNull private static final BindSettingComponent avatarPopupOpenGuiBindComponent;
    private static final float uiPadding;
    private static boolean configShareInfiniteActivations;
    @NotNull private static final String AVATAR_POPUP_INFO_ICON = "S";
    @NotNull private static final AnimationUtil configShareCopyFeedbackAnimation;
    @NotNull private static final ConfigCategoryComponent configsCategoryComponent;
    private static final float AVATAR_POPUP_GROUP_GAP = 9.0F;
    @NotNull private static final AnimatedText configCreateStatusTransition;
    @NotNull private static final String AVATAR_POPUP_SOCIALS_LABEL = "Игроки с Rain";
    @NotNull private static final AnimationUtil categoryIndicatorYAnim;
    private static boolean eventServerConfirmOpen;
    @NotNull private static final WaypointCategoryComponent pointsCategoryComponent;
    private static final float AVATAR_POPUP_BOOLEAN_HEIGHT = 15.0F;
    @Nullable private static String configShareConfigName;
    @NotNull private static final String AVATAR_POPUP_GUI_BACKGROUND_LABEL = "Фон гуи";
    @NotNull private static final String AVATAR_POPUP_INFO_LABEL = "Инфо";
    @NotNull private static final EventCategoryComponent eventsCategoryComponent;
    @NotNull private static final HashMap<ModuleCategory, ModuleCategory> subcategorySelections;
    @NotNull private static final AnimationUtil configShareMoreHoverAnimation;
    @NotNull private static final String AVATAR_POPUP_HUD_SCALE_ICON = "G";
    @NotNull private static final Regex configKeyPattern;
    @NotNull private static final String CONFIG_SHARE_MODAL_TITLE = "Создание клауд-конфига";
    @NotNull private static final AnimationUtil configShareModalHeightAnimation;
    private static final float CONFIG_SHARE_KEY_ROW_HEIGHT = 13.0F;
    private static final float CONFIG_KEY_POPUP_STATUS_HEIGHT = 84.0F;
    private static boolean modelPreviewRenderingEnabled;
    private static final float CONFIG_CREATE_POPUP_COMPACT_HEIGHT = 77.0F;
    @NotNull private static final int[] avatarPopupGroupStarts;
    private static final long CONFIG_SHARE_COPY_FEEDBACK_DURATION_MS = 1400L;
    @NotNull private static final AnimationUtil themeColorHoverAnimation;
    private static boolean closing;
    private static float configCreateRenderedPopupHeight;
    private static final float EVENT_SERVER_CONFIRM_GAP = 5.0F;
    private static float configShareInfinityProgress;
    @NotNull private static String moduleSearchText;
    private static boolean avatarPopupOpen;
    @NotNull private static final SliderSettingComponent avatarPopupGlowLevelComponent;
    @Nullable private static String configKeyStatusText;
    private static final int AVATAR_POPUP_GUI_SCALE_INDEX = 0;
    @NotNull private static String configCreateText;
    private static final int CONFIG_SHARE_INPUT_MAX_LENGTH = 4;
    private static final int AVATAR_POPUP_EMOTE_BIND_INDEX = 3;
    @NotNull private static final BindSettingComponent avatarPopupEmoteBindComponent;
    @NotNull private static final Map<ModuleCategory, AvatarCategoryComponent> categoryComponents;
    @NotNull private static final AnimationUtil configShareLoadingAnimation;
    private static final float CONFIG_KEY_INPUT_HEIGHT = 20.0F;
    @NotNull private static final AnimationUtil configKeyCancelHoverAnimation;
    private static final float CONFIG_SHARE_KEY_ROW_GAP = 2.0F;

    @NotNull
    private static final AnimatedList<String, ClickGuiScreenGeneratedConfigKey>
            configShareKeyListAnimations;

    private static final int maxModuleSearchLength;
    private static boolean configCloudSaveExistingMode;
    @NotNull private static final List<ModuleCategory> menuCategories;
    private static final float CONFIG_KEY_POPUP_COMPACT_HEIGHT = 77.0F;
    @NotNull private static final String AVATAR_POPUP_GUI_SCALE_LABEL = "Размер гуи";
    private static final float CONFIG_KEY_POPUP_WIDTH = 142.0F;
    @NotNull private static final String AVATAR_POPUP_GUI_SCALE_ICON = "F";
    private static boolean configCreateInputFocused;
    private static final float AVATAR_POPUP_ROW_TEXT_SIZE = 7.0F;
    @NotNull private static final UserCardRenderer backgroundRenderer;
    @NotNull private static final AnimatedScrollBar scrollBarRenderer;
    private static int configKeyRequestId;
    private static boolean configKeyPopupOpen;
    @NotNull private static final AnimatedText configShareTitleTransition;
    private static boolean configCloudSaveSubmitting;
    private static int cloudLibrarySyncRequestId;
    private static final float CONFIG_SHARE_INPUT_HEIGHT = 19.0F;
    @NotNull private static List<ClickGuiScreenGeneratedConfigKey> configShareGeneratedKeys;
    private static boolean configCreateTextSelected;
    private static final float CONFIG_KEY_BUTTON_HEIGHT = 17.0F;
    private static float configKeyRenderedPopupHeight;
    private static long configShareCopiedAtMs;
    @Nullable private static MenuScrollBarRendererState scrollBarState;
    private static final float AVATAR_POPUP_HEADER_TEXT_SIZE = 9.0F;
    @NotNull private static final String AVATAR_POPUP_GUI_SCALE_MAX_VALUE_TEXT = "150%";
    private static final float CONFIG_SHARE_LOADING_MODAL_HEIGHT = 54.0F;
    private static final float EVENT_SERVER_CONFIRM_WIDTH = 155.0F;
    @NotNull private static final ClickGuiScreenInitializerSource avatarPopupSocialsSetting;

    @NotNull
    private static Map<ModuleCategory, ClickGuiScreenCategoryDropdownState> categoryDropdownStates;

    @NotNull private static final String CONFIG_CREATE_POPUP_TITLE = "Создание конфига";
    private static final float OPEN_ANIMATION_DURATION = 220.0F;
    @NotNull private static final String AVATAR_POPUP_GLOW_ICON = "Y";
    private static final int AVATAR_POPUP_THEME_INDEX = 4;
    @NotNull private static final AnimationUtil configCreatePopupHeightAnimation;
    @NotNull private static final AnimationUtil configCreateButtonAnimation;
    @NotNull private static final String CONFIG_KEY_POPUP_TITLE = "Активируйте ключ конфига";
    private static final float EVENT_SERVER_CONFIRM_BUTTON_HEIGHT = 17.0F;
    private static int configCloudSaveRequestId;
    @NotNull private static final String AVATAR_POPUP_EMOTE_BIND_LABEL = "Кнопка эмоций";
    private static int configShareRequestId;
    @NotNull private static final AnimationUtil configShareCopyHoverAnimation;
    private static float guiBackgroundProgress;
    @NotNull private static final AnimationUtil avatarPopupAnimation;
    @NotNull private static final AnimationUtil configShareModalAnimation;
    @NotNull private static final String AVATAR_POPUP_INFO_ACTION_ICON = "Z";
    @NotNull private static final String AVATAR_POPUP_GUI_BACKGROUND_ICON = "f";
    @NotNull private static final String AVATAR_POPUP_GLOW_LEVEL_LABEL = "Уровень";
    private static boolean searchFocused;
    @NotNull private static String configShareActivationsText;
    private static boolean configKeyTextSelected;
    private static final float CONFIG_CREATE_POPUP_STATUS_HEIGHT = 84.0F;
    private static boolean configShareModalOpen;
    @NotNull private static final AnimationUtil avatarPopupGlowLevelAnimation;
    private static boolean categoryIndicatorInitialized;
    private static final int AVATAR_POPUP_HUD_SCALE_INDEX = 1;
    @NotNull private static final AnimationUtil configShareInfinityAnimation;
    private static final int AVATAR_POPUP_INFO_INDEX = 10;
    private static final float categoryShiftDistance;
    @NotNull private static final List<CategoryComponent> components;
    @NotNull private static final ModuleComponent pagesComponent;
    private static final float EVENT_SERVER_CONFIRM_PADDING = 7.0F;
    private static float lastRenderedScale;
    @NotNull private static final String AVATAR_POPUP_CLOSE_ICON = "h";
    private static final int CONFIG_CREATE_NAME_MAX_LENGTH = 24;
    @NotNull private static final SliderSettingComponent avatarPopupHudScaleComponent;
    @NotNull private static final PanelPageState pageState;
    @NotNull private static final AnimationUtil configCreateCancelHoverAnimation;
    @Nullable private static String configShareManagedConfigId;
    @NotNull private static final FriendsCategoryComponent friendsCategoryComponent;
    @Nullable private static String configCreateStatusText;
    private static final float CONFIG_SHARE_MODAL_HEIGHT = 76.0F;
    private static boolean configKeySubmitting;
    @NotNull private static final AnimationUtil categoryIndicatorWAnim;
    private static final int AVATAR_POPUP_SOCIALS_INDEX = 9;
    @NotNull private static final SelectionTransition<ModuleCategory> categoryTransition;
    private static float scrollBarGrabOffset;
    private static final int AVATAR_POPUP_GLOW_LEVEL_INDEX = 8;
    private static float avatarPopupGlowLevelProgress;
    @NotNull private static final AnimationUtil avatarHoverAnimation;
    @NotNull private static final ModuleCategory pointsSettingsCategory;
    @NotNull public static final ClickGuiScreen INSTANCE;
    @NotNull private static final AnimationUtil configKeyUploadHoverAnimation;

    private final void copyGeneratedConfigKeys() {
        if (!configShareGeneratedKeys.isEmpty()) {
            String var1 =
                    KotlinDefaults.joinToString$default(
                            (Iterable) configShareGeneratedKeys,
                            (CharSequence) "\n",
                            null,
                            null,
                            0,
                            null,
                            (Function1) ClickGuiScreenKeyAdapter.INSTANCE,
                            30,
                            null);
            GLFW.glfwSetClipboardString(
                    MinecraftAccess.getMc().getWindow().getHandle(), (CharSequence) var1);
            configShareCopiedAtMs = System.currentTimeMillis();
        }
    }

    private static final Unit deleteReceivedCloudConfig$lambda$0(
            String var0, String var1, Unit var2, Throwable var3) {
        MinecraftAccess.getMc()
                .execute(
                        () ->
                                ClickGuiScreen.deleteReceivedCloudConfig$lambda$0$0(
                                        var3, var0, var1));
        return Unit.INSTANCE;
    }

    private final void renderConfigShareCopyButton(
            ClickGuiScreenPopupRect var1, float var2, float var3) {
        int var4 = RangesKt.coerceIn(MathKt.roundToInt(var2 * 255.0F), 0, 255);
        int var5 = RangesKt.coerceIn(MathKt.roundToInt(255.0F - 10.0F * var3), 0, 255);
        long var6 = System.currentTimeMillis();
        boolean var8 = configShareCopiedAtMs > 0L && var6 - configShareCopiedAtMs < 1400L;
        float var10001 = var8 ? 1.0F : 0.0F;
        Easings var10 = Easings.INSTANCE;
        float var9 =
                RangesKt.coerceIn(
                        configShareCopyFeedbackAnimation.animate(
                                var10001, 180.0F, new StandardDecelerateEasingAdapter(var10)),
                        0.0F,
                        1.0F);
        String var16 = "Скопировать";
        String var11 = "Скопировано!";
        float var12 = 6.2F;
        float var13 = var1.getY() + (var1.getHeight() - var12) * 0.46F;
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.textPipeline())
                .color(new Color(var5, var5, var5, var4))
                .round(3.5F)
                .border(1.0F, new Color(var5, var5, var5, var4))
                .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        if (var9 < 0.999F) {
            int var14 = RangesKt.coerceIn(MathKt.roundToInt(var4 * (1.0F - var9)), 0, 255);
            float var15 =
                    var1.getX()
                            + (var1.getWidth()
                                            - MsdfFont.getWidth$default(
                                                    FontRegistry.INSTANCE.getGS_MEDIUM(),
                                                    var16,
                                                    var12,
                                                    0.0F,
                                                    4,
                                                    null))
                                    * 0.5F;
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                    var16,
                    var15,
                    var13 - var9 * 3.0F,
                    var12,
                    new Color(0, 0, 0, var14),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
        }

        if (var9 > 0.001F) {
            int var17 = RangesKt.coerceIn(MathKt.roundToInt(var4 * var9), 0, 255);
            float var18 =
                    var1.getX()
                            + (var1.getWidth()
                                            - MsdfFont.getWidth$default(
                                                    FontRegistry.INSTANCE.getGS_MEDIUM(),
                                                    var11,
                                                    var12,
                                                    0.0F,
                                                    4,
                                                    null))
                                    * 0.5F;
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                    var11,
                    var18,
                    var13 + (1.0F - var9) * 3.0F,
                    var12,
                    new Color(0, 0, 0, var17),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
        }
    }

    private final void renderConfigKeyPopup(
            MenuLayout var1, boolean var2, float var3, float var4, float var5) {
        if (!var2) {
            AnimationUtil.animate$default(configKeyPopupAnimation, 0.0F, 0.0F, null, 4, null);
            configKeyRenderedPopupHeight = 77.0F;
            AnimationUtil.animate$default(
                    configKeyPopupHeightAnimation, 77.0F, 0.0F, null, 4, null);
        } else {
            float var10001 = configKeyPopupOpen ? 1.0F : 0.0F;
            Easings var7 = Easings.INSTANCE;
            float var6 =
                    RangesKt.coerceIn(
                            configKeyPopupAnimation.animate(
                                    var10001, 180.0F, new StandardDecelerateEasingAdapter(var7)),
                            0.0F,
                            1.0F);
            if (!(var6 <= 0.001F)) {
                float var26 = var3 * var6;
                float var8 = configKeyStatusText == null ? 77.0F : 84.0F;
                Easings var9 = Easings.INSTANCE;
                configKeyRenderedPopupHeight =
                        configKeyPopupHeightAnimation.animate(
                                var8, 180.0F, new StandardDecelerateEasingAdapter(var9));
                ClickGuiScreenPopupRect var27 = this.configKeyPopupBounds(var1);
                ClickGuiScreenPopupRect var10 =
                        ClickGuiScreenPopupRect.copy$default(
                                var27,
                                0.0F,
                                var27.getY() - (1.0F - var6) * 4.0F,
                                0.0F,
                                0.0F,
                                13,
                                null);
                PanelGlowRenderer.draw$default(
                        PanelGlowRenderer.INSTANCE,
                        this.textPipeline(),
                        var10.getX(),
                        var10.getY(),
                        var10.getWidth(),
                        var10.getHeight(),
                        5.0F,
                        var26,
                        0.0F,
                        128,
                        null);
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(this.textPipeline())
                        .color(ThemeColors.INSTANCE.panel(var26))
                        .round(5.0F)
                        .draw(var10.getX(), var10.getY(), var10.getWidth(), var10.getHeight());
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(this.textPipeline())
                        .color(ThemeColors.INSTANCE.surface(0.04F * var26))
                        .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                        .round(5.0F)
                        .border(1.0F, ThemeColors.INSTANCE.title(0.08F * var26))
                        .draw(var10.getX(), var10.getY(), var10.getWidth(), var10.getHeight());
                float var11 = 8.0F;
                MsdfFont.drawCenteredText$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                        "Активируйте ключ конфига",
                        var10.getX() + var10.getWidth() * 0.5F,
                        var10.getY() + 7.0F - 0.4F,
                        var11,
                        ThemeColors.INSTANCE.title(0.9F * var26),
                        0.0F,
                        32,
                        null);
                ClickGuiScreenPopupRect var12 = this.configKeyDividerBounds(var10);
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(this.textPipeline())
                        .color(ThemeColors.INSTANCE.title(0.1F * var26))
                        .round(0.5F)
                        .draw(var12.getX(), var12.getY(), var12.getWidth(), var12.getHeight());
                this.renderConfigKeyInput(this.configKeyInputBounds(var10), var26);
                ClickGuiScreenPopupRect var13 = this.configKeyUploadButtonBounds(var10);
                ClickGuiScreenPopupRect var14 = this.configKeyCancelButtonBounds(var10);
                AnimationUtil var10000 = configKeyUploadHoverAnimation;
                var10001 = var13.contains(var4, var5) ? 1.0F : 0.0F;
                Easings var16 = Easings.INSTANCE;
                float var15 =
                        RangesKt.coerceIn(
                                var10000.animate(
                                        var10001,
                                        170.0F,
                                        new StandardDecelerateEasingAdapter(var16)),
                                0.0F,
                                1.0F);
                var10000 = configKeyCancelHoverAnimation;
                var10001 = var14.contains(var4, var5) ? 1.0F : 0.0F;
                Easings var17 = Easings.INSTANCE;
                float var28 =
                        RangesKt.coerceIn(
                                var10000.animate(
                                        var10001,
                                        170.0F,
                                        new StandardDecelerateEasingAdapter(var17)),
                                0.0F,
                                1.0F);
                this.renderConfigKeyButton(
                        var13,
                        configKeySubmitting ? "..." : "Загрузить",
                        this.canSubmitConfigKey(),
                        var26,
                        true,
                        var15);
                renderConfigKeyButton$default(
                        this, var14, "Отмена", true, var26, false, var28, 16, null);
                List var29 = configKeyStatusTransition.update(configKeyStatusText);
                ClickGuiScreenPopupRect var18 = this.configKeyCancelButtonBounds(var10);
                float var19 = RangesKt.coerceIn((var10.getHeight() - 77.0F) / 7.0F, 0.0F, 1.0F);
                Iterable var20 = (Iterable) var29;
                boolean var21 = false;

                for (Object var23 : var20) {
                    AnimatedTextLayer var24 = (AnimatedTextLayer) var23;
                    boolean var25 = false;
                    MsdfFont.drawCenteredText$default(
                            FontRegistry.INSTANCE.getGS_MEDIUM().priority(INSTANCE.textPipeline()),
                            var24.getText(),
                            var10.getX() + var10.getWidth() * 0.5F,
                            var18.getY() + var18.getHeight() + 2.2F + var24.getOffsetY(),
                            5.3F,
                            ThemeColors.INSTANCE.value(0.72F * var26 * var19 * var24.getAlpha()),
                            0.0F,
                            32,
                            null);
                }
            }
        }
    }

    private final ClickGuiScreenPopupRect eventServerConfirmBounds() {
        return new ClickGuiScreenPopupRect(
                MinecraftAccess.getMc().getWindow().getScaledWidth() * 0.5F - 77.5F,
                MinecraftAccess.getMc().getWindow().getScaledHeight() * 0.5F - 34.0F,
                155.0F,
                68.0F);
    }

    private static final Unit render$lambda$6$1(float var0, boolean var1) {
        pointsCategoryComponent.setScrollProgress(var0, var1);
        return Unit.INSTANCE;
    }

    private static final Unit render$lambda$6$0(float var0, boolean var1) {
        configsCategoryComponent.setScrollProgress(var0, var1);
        return Unit.INSTANCE;
    }

    private final void confirmEventServerJoin() {
        if (eventServerConfirmAnarchy != null) {
            int var1 = eventServerConfirmAnarchy;
            eventServerConfirmOpen = false;
            eventServerConfirmAnarchy = null;
            FunTimeConnector.INSTANCE.connect(var1);
        }
    }

    private final void showConfigShareCreationForm() {
        int var1 = configShareRequestId++;
        configShareGeneratedKeys = CollectionsKt.emptyList();
        configShareManagingExisting = false;
        configShareCheckingExisting = false;
        configShareActivationsText = "";
        configShareInfiniteActivations = false;
        configShareErrorText = null;
        configShareFocusedField = null;
        AnimationUtil.animate$default(configShareResultsAnimation, 0.0F, 0.0F, null, 4, null);
    }

    private static final void deleteReceivedCloudConfig$lambda$1(
            Function2 var0, Object var1, Object var2) {
        var0.invoke(var1, var2);
    }

    private static final Unit loadExistingCloudKeys$lambda$1(
            int var0, String var1, String var2, String var3, List var4, Throwable var5) {
        MinecraftAccess.getMc()
                .execute(
                        () ->
                                ClickGuiScreen.loadExistingCloudKeys$lambda$1$0(
                                        var0, var1, var5, var4, var2, var3));
        return Unit.INSTANCE;
    }

    private static final Unit render$lambda$6$3(float var0, boolean var1) {
        eventsCategoryComponent.setScrollProgress(var0, var1);
        return Unit.INSTANCE;
    }

    private final boolean isCtrlDown() {
        long var1 = MinecraftAccess.getMc().getWindow().getHandle();
        return GLFW.glfwGetKey(var1, 341) == 1 || GLFW.glfwGetKey(var1, 345) == 1;
    }

    private static final String renderConfigShareModal$lambda$1(
            ClickGuiScreenGeneratedConfigKey var0) {
        Intrinsics.checkNotNullParameter(var0, "generated");
        CharSequence var1 = (CharSequence) var0.getId();
        Object var10000;
        if (StringsKt.isBlank(var1)) {
            boolean var2 = false;
            var10000 = var0.getKey();
        } else {
            var10000 = var1;
        }

        return (String) var10000;
    }

    private final void submitConfigCreate() {
        if (!StringsKt.isBlank((CharSequence) configCreateText)) {
            switch (ConfigManager.INSTANCE.create(configCreateText)) {
                case CREATED:
                    this.closeConfigCreatePopup(true);
                    configsCategoryComponent.resetScroll();
                    break;
                case ALREADY_EXISTS:
                    configCreateStatusText = "Такой конфиг уже есть";
                    break;
                case INVALID_NAME:
                    configCreateStatusText = "Неверное название";
                    break;
                case CLOUD_SOURCE:
                    configCreateUnloadPrompt = true;
                    configCreateInputFocused = false;
                    configCreateTextSelected = false;
                    configCreateStatusText = null;
                    break;
                case SAVE_FAILED:
                    configCreateStatusText = "Не удалось сохранить";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    private static final void revokeCloudKeyAt$lambda$1$0(
            int var0, Throwable var1, ClickGuiScreenGeneratedConfigKey var2) {
        if (var0 == configShareRequestId && configShareModalOpen) {
            if (var1 != null) {
                configShareErrorText = INSTANCE.cloudErrorText(var1);
            } else {
                Iterable var3 = (Iterable) configShareGeneratedKeys;
                boolean var4 = false;
                Iterable var5 = var3;
                Collection var6 = (Collection) (new ArrayList());
                boolean var7 = false;

                for (Object var9 : var5) {
                    ClickGuiScreenGeneratedConfigKey var10 =
                            (ClickGuiScreenGeneratedConfigKey) var9;
                    boolean var11 = false;
                    if (!Intrinsics.areEqual(var10.getId(), var2.getId())) {
                        var6.add(var9);
                    }
                }

                configShareGeneratedKeys = (List<ClickGuiScreenGeneratedConfigKey>) var6;
                if (configShareConfigName != null) {
                    ConfigManager.INSTANCE.setCloudConfigShared(
                            configShareConfigName,
                            !((Collection) configShareGeneratedKeys).isEmpty());
                    ConfigManager.INSTANCE.refreshVisibleConfigsNow();
                    if (configShareGeneratedKeys.isEmpty()) {
                        INSTANCE.showConfigShareCreationForm();
                    }
                }
            }
        }
    }

    private final void renderConfigShareInput(
            ClickGuiScreenPopupRect var1,
            String var2,
            String var3,
            boolean var4,
            float var5,
            float var6,
            float var7) {
        float var8 = 6.3F;
        float var9 = var1.getX() + 5.0F;
        float var10 = var1.getY() + (var1.getHeight() - var8) * 0.46F;
        float var11 = RangesKt.coerceAtLeast(var1.getWidth() - 10.0F, 0.0F);
        String var12 =
                ((CharSequence) var2).length() > 0
                        ? this.trimConfigKeyToWidth(var2, var11, var8)
                        : (var4 ? "" : var3);
        float var13 = 0.55F + 0.45F * var7;
        Color var14 =
                ((CharSequence) var2).length() > 0
                        ? ThemeColors.INSTANCE.title(0.8F * var5 * var13)
                        : ThemeColors.INSTANCE.value(0.48F * var5 * var13);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.textPipeline())
                .color(ThemeColors.INSTANCE.surface((0.025F + 0.025F * var6) * var5))
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .round(3.5F)
                .border(1.0F, ThemeColors.INSTANCE.title((0.07F + 0.06F * var6) * var5))
                .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                var12,
                var9,
                var10,
                var8,
                var14,
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        boolean var15 =
                var4 && configShareModalOpen && System.currentTimeMillis() / 450L % 2L == 0L;
        if (var15) {
            float var16 =
                    var9
                            + MsdfFont.getWidth$default(
                                    FontRegistry.INSTANCE.getGS_MEDIUM(),
                                    var12,
                                    var8,
                                    0.0F,
                                    4,
                                    null)
                            + 0.8F;
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                    "|",
                    var16,
                    var10,
                    var8,
                    ThemeColors.INSTANCE.title(0.88F * var5),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
        }
    }

    private final ClickGuiScreenPopupRect animatedGeneratedConfigKeyBounds(
            ClickGuiScreenPopupRect var1, float var2) {
        ClickGuiScreenPopupRect var3 = this.configShareDividerBounds(var1);
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F,
                var3.getY() + var3.getHeight() + 5.0F + var2 * 15.0F,
                var1.getWidth() - 14.0F,
                13.0F);
    }

    private final void renderAvatarPopupComponent(
            ModuleSettingComponent<?> var1,
            float var2,
            float var3,
            float var4,
            ClickGuiScreenAvatarPopupMetrics var5,
            float var6,
            int var7,
            int var8,
            float var9) {
        float var10 = var5.getScale();
        float var11 = var1.getComponentHeight() * var10;
        var1.setX(this.unscaleAvatarPopupX(var2, var10));
        var1.setY(this.unscaleAvatarPopupY(var3 + (var5.getSettingHeight() - var11) * 0.5F, var10));
        var1.setWidth(RangesKt.coerceAtLeast(var4 / var10, 0.0F));
        var1.setAlpha(RangesKt.coerceIn(var6, 0.0F, 1.0F));
        RenderMatrices.INSTANCE.pushMatrix();
        RenderMatrices.INSTANCE.startScale(
                this.getX() + this.getWidth() * 0.5F,
                this.getY() + this.getHeight() * 0.5F,
                var5.getScale());
        var1.render(
                this.unscaleMouseX(var7, var5.getScale()),
                this.unscaleMouseY(var8, var5.getScale()),
                var9);
        RenderMatrices.INSTANCE.popMatrix();
    }

    private final void renderAvatarPopup(
            MenuLayout var1, float var2, float var3, int var4, int var5, float var6, float var7) {
        if (!avatarPopupOpen || !ClickGuiSettings.INSTANCE.getGlowLevelSetting().isVisible()) {
            avatarPopupGlowLevelComponent.cancelDragging();
        }

        AnimationUtil var10000 = avatarPopupGlowLevelAnimation;
        float var10001 = ClickGuiSettings.INSTANCE.getGlowLevelSetting().isVisible() ? 1.0F : 0.0F;
        Easings var8 = Easings.INSTANCE;
        avatarPopupGlowLevelProgress =
                RangesKt.coerceIn(
                        var10000.animate(
                                var10001, 180.0F, new StandardDecelerateEasingAdapter(var8)),
                        0.0F,
                        1.0F);
        float var61 = RangesKt.coerceIn(var6 * var2, 0.0F, 1.0F);
        if (!(var61 <= 0.01F)) {
            ClickGuiScreenAvatarPopupMetrics var9 = this.avatarPopupMetrics(var3);
            ClickGuiScreenPopupRect var10 = this.avatarPopupBounds(var1, var3, var9);
            float var11 = var10.getX();
            float var12 = var10.getY() + (1.0F - var6) * var9.scaled(4.0F);
            ClickGuiScreenPopupRect var13 =
                    new ClickGuiScreenPopupRect(var11, var12, var9.getWidth(), var9.getHeight());
            PanelGlowRenderer.INSTANCE.draw(
                    this.rectPipeline(),
                    var11,
                    var12,
                    var9.getWidth(),
                    var9.getHeight(),
                    var9.getCornerRadius(),
                    var61,
                    var9.getScale());
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(this.rectPipeline())
                    .round(var9.getCornerRadius())
                    .color(
                            ThemeColors.INSTANCE.panel(
                                    ThemeColors.INSTANCE.getPanelBase().getAlpha()
                                            / 255.0F
                                            * var61))
                    .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                    .draw(var11, var12, var9.getWidth(), var9.getHeight());
            float var14 = var9.scaled(5.5F);
            float var15 = var9.scaled(29.0F);
            float var16 = var11 + var14;
            float var17 = var12 + var14;
            float var18 = var9.getWidth() - var14 * 2.0F;
            float var19 = var9.scaled(5.5F);
            BoxMeshRenderer.INSTANCE.draw(
                    this.rectPipeline(), var16, var17, var18, var15, var19, var61);
            float var20 = var9.scaled(18.0F);
            float var21 = var16 + var9.scaled(5.5F);
            float var22 = var17 + (var15 - var20) * 0.5F;
            float var23 = var9.scaled(4.5F);
            RainGlTexture var24 = TextureLoader.INSTANCE.get("interface_avatar");
            if (var24 != null) {
                TextureRectRenderer var73 =
                        Renderers.INSTANCE
                                .getTEXTURE_RECT()
                                .priority(this.iconsPipeline())
                                .texture(var24.getTexId());
                Color var10005 = Color.WHITE;
                Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
                var73.draw(
                        var21, var22, var20, var20, var10005, var23, 0.0F, 0.0F, 1.0F, 1.0F, -1.0F,
                        var61);
            } else {
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(this.rectPipeline())
                        .round(var23)
                        .color(new Color(40, 45, 55, (int) (200 * var61)))
                        .draw(var21, var22, var20, var20);
            }

            ClickGuiScreenPopupRect var25 = this.avatarPopupCloseBounds(var13, var9);
            boolean var26 = var25.contains(var4, var5);
            var10001 = var26 ? 1.0F : 0.0F;
            Easings var28 = Easings.INSTANCE;
            float var27 =
                    RangesKt.coerceIn(
                            avatarPopupCloseHoverAnimation.animate(
                                    var10001, 180.0F, new StandardDecelerateEasingAdapter(var28)),
                            0.0F,
                            1.0F);
            float var62 = var9.scaled(8.5F);
            RenderColors var74 = RenderColors.INSTANCE;
            RenderColors var77 = RenderColors.INSTANCE;
            Color var10002 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
            Color var78 = var77.setAlpha(var10002, 0.2F * var61);
            RenderColors var79 = RenderColors.INSTANCE;
            Color var10003 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
            Color var29 =
                    var74.interpolateColor(var78, var79.setAlpha(var10003, 0.6F * var61), var27);
            float var30 =
                    var25.getX()
                            + (var25.getWidth()
                                            - MsdfFont.getWidth$default(
                                                    FontRegistry.INSTANCE.getICON2(),
                                                    "h",
                                                    var62,
                                                    0.0F,
                                                    4,
                                                    null))
                                    * 0.5F;
            float var31 =
                    var25.getY()
                            + (var25.getHeight()
                                            - FontRegistry.INSTANCE.getICON2().getHeight(var62))
                                    * 0.5F;
            FontRegistry.INSTANCE
                    .getICON2()
                    .priority(this.iconsPipeline())
                    .size(var62)
                    .color(var29)
                    .drawText("h", var30, var31);
            float var32 = var21 + var20 + var9.scaled(5.5F);
            String var33 = ProfileBridge.getUsername();
            int var34 = ProfileBridge.getUid();
            float var35 = var9.scaled(6.7F);
            float var36 = var17 + var9.scaled(6.5F);
            float var37 = var9.scaled(5.8F);
            float var38 = var36 + var9.scaled(1.2F);
            float var39 = var9.scaled(2.5F);
            MsdfFont var40 = FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline());
            Intrinsics.checkNotNull(var33);
            float var41 = MsdfFont.getWidth$default(var40, var33, var35, 0.0F, 4, null);
            String var42 = "[" + var34 + "]";
            MsdfFont.drawText$default(
                    var40,
                    var33,
                    var32,
                    var36,
                    var35,
                    ThemeColors.INSTANCE.title(var61),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
            MsdfFont.drawText$default(
                    var40,
                    var42,
                    var32 + var41 + var39,
                    var38,
                    var37,
                    ThemeColors.INSTANCE.title(0.45F * var61),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
            String var43 = ProfileBridge.getSubscriptionTill();
            float var44 = var17 + var9.scaled(16.5F);
            float var45 = var9.scaled(5.0F);
            MsdfFont var75 = FontRegistry.INSTANCE.getGS_REGULAR().priority(this.textPipeline());
            Intrinsics.checkNotNull(var43);
            MsdfFont.drawText$default(
                    var75,
                    var43,
                    var32,
                    var44,
                    var45,
                    ThemeColors.INSTANCE.value(0.72F * var61),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
            float var46 = var9.getWidth() - var9.scaled(14.0F);
            float var47 = var11 + var9.scaled(7.0F);
            Color var48 = ThemeColors.INSTANCE.title(0.045F * var61);
            int[] var49 = avatarPopupGroupStarts;
            boolean var50 = false;
            int var51 = 0;

            for (int var52 = var49.length; var51 < var52; var51++) {
                int var53 = var49[var51];
                int var54 = var53;
                boolean var55 = false;
                int var56 =
                        ((Number)
                                        var9.getSettingIndices()
                                                .get(var9.getSettingIndices().indexOf(var54) - 1))
                                .intValue();
                ClickGuiScreenPopupRect var57 =
                        INSTANCE.avatarPopupSettingBounds(var13, var9, var56);
                ClickGuiScreenPopupRect var58 =
                        INSTANCE.avatarPopupSettingBounds(var13, var9, var54);
                float var59 = var57.getY() + var57.getHeight();
                float var60 = var59 + (var58.getY() - var59) * 0.5F - 0.5F;
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(INSTANCE.rectPipeline())
                        .color(var48)
                        .draw(var47, var60, var46, 1.0F);
            }

            Iterable var63 = (Iterable) var9.getSettingIndices();
            var50 = false;

            for (Object var66 : var63) {
                int var67 = ((Number) var66).intValue();
                boolean var68 = false;
                ClickGuiScreenPopupRect var69 =
                        INSTANCE.avatarPopupSettingBounds(var13, var9, var67);
                float var70 = var69.getX();
                float var71 = var69.getY();
                float var72 = var69.getWidth();
                switch (var67) {
                    case 0:
                        INSTANCE.renderAvatarPopupComponent(
                                (ModuleSettingComponent<?>) avatarPopupGuiScaleComponent,
                                var70,
                                var71,
                                var72,
                                var9,
                                var61,
                                var4,
                                var5,
                                var7);
                        break;
                    case 1:
                        INSTANCE.renderAvatarPopupComponent(
                                (ModuleSettingComponent<?>) avatarPopupHudScaleComponent,
                                var70,
                                var71,
                                var72,
                                var9,
                                var61,
                                var4,
                                var5,
                                var7);
                        break;
                    case 2:
                        INSTANCE.renderAvatarPopupComponent(
                                (ModuleSettingComponent<?>) avatarPopupOpenGuiBindComponent,
                                var70,
                                var71,
                                var72,
                                var9,
                                var61,
                                var4,
                                var5,
                                var7);
                        break;
                    case 3:
                        INSTANCE.renderAvatarPopupComponent(
                                (ModuleSettingComponent<?>) avatarPopupEmoteBindComponent,
                                var70,
                                var71,
                                var72,
                                var9,
                                var61,
                                var4,
                                var5,
                                var7);
                        break;
                    case 4:
                        INSTANCE.renderAvatarPopupThemeSetting(var69, var9, var61, var4, var5);
                        break;
                    case 5:
                        INSTANCE.renderAvatarPopupComponent(
                                (ModuleSettingComponent<?>) avatarPopupTransparencyComponent,
                                var70,
                                var71,
                                var72,
                                var9,
                                var61,
                                var4,
                                var5,
                                var7);
                        break;
                    case 6:
                        INSTANCE.renderAvatarPopupComponent(
                                (ModuleSettingComponent<?>) avatarPopupGuiBackgroundComponent,
                                var70,
                                var71,
                                var72,
                                var9,
                                var61,
                                var4,
                                var5,
                                var7);
                        break;
                    case 7:
                        INSTANCE.renderAvatarPopupComponent(
                                (ModuleSettingComponent<?>) avatarPopupGlowComponent,
                                var70,
                                var71,
                                var72,
                                var9,
                                var61,
                                var4,
                                var5,
                                var7);
                        break;
                    case 8:
                        INSTANCE.renderAvatarPopupGlowLevel(var69, var9, var61, var4, var5, var7);
                        break;
                    case 9:
                        INSTANCE.renderAvatarPopupComponent(
                                (ModuleSettingComponent<?>) avatarPopupSocialsComponent,
                                var70,
                                var71,
                                var72,
                                var9,
                                var61,
                                var4,
                                var5,
                                var7);
                        break;
                    case 10:
                        INSTANCE.renderAvatarPopupInfoSetting(var70, var71, var72, var9, var61);
                }
            }

            this.placeAvatarPopupThemePicker(var13, var9);
            themeColorPicker.render(var4, var5, var61);
        }
    }

    private final ClickGuiScreenPopupRect configCreateDividerBounds(ClickGuiScreenPopupRect var1) {
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F, var1.getY() + 7.0F + 15.0F, var1.getWidth() - 14.0F, 1.0F);
    }

    private static final Unit createGeneratedConfigKeys$lambda$2(
            int var0, String var1, OwnedCloudConfig var2, Throwable var3) {
        MinecraftAccess.getMc()
                .execute(
                        () ->
                                ClickGuiScreen.createGeneratedConfigKeys$lambda$2$0(
                                        var0, var1, var3, var2));
        return Unit.INSTANCE;
    }

    private final boolean isShiftDown() {
        long var1 = MinecraftAccess.getMc().getWindow().getHandle();
        return GLFW.glfwGetKey(var1, 340) == 1 || GLFW.glfwGetKey(var1, 344) == 1;
    }

    private final void openExistingConfigCloudSave(String var1) {
        closeConfigKeyPopup$default(this, false, 1, null);
        configCreatePopupOpen = true;
        configCreateCloudSaveMode = true;
        configCloudSaveExistingMode = true;
        configCloudSaveSubmitting = false;
        configCreateUnloadPrompt = false;
        configCreateInputFocused = false;
        configCreateTextSelected = false;
        configCreateText = var1;
        configCreateStatusText = null;
        this.saveConfigToCloud(var1);
    }

    private final void handleConfigCreateInput(int var1) {
        boolean var28;
        boolean var30;

        if (var1 == 256) {
            closeConfigCreatePopup$default(this, false, 1, null);
        } else if (configCreateUnloadPrompt) {
            switch (var1) {
                case 257:
                case 335:
                    this.submitCloudConfigUnload();
            }
        } else if (configCreateInputFocused) {
            if (this.isCtrlDown()) {
                switch (var1) {
                    case 65:
                        configCreateTextSelected = ((CharSequence) configCreateText).length() > 0;
                        return;
                    case 67:
                        if (configCreateTextSelected
                                && ((CharSequence) configCreateText).length() > 0) {
                            GLFW.glfwSetClipboardString(
                                    MinecraftAccess.getMc().getWindow().getHandle(),
                                    (CharSequence) configCreateText);
                        }

                        return;
                    case 86:
                        String var31 =
                                GLFW.glfwGetClipboardString(
                                        MinecraftAccess.getMc().getWindow().getHandle());
                        if (var31 == null) {
                            return;
                        }

                        String var15 = var31;
                        String var17 = var15;
                        ClickGuiScreen var14 = this;
                        boolean var19 = false;
                        CharSequence var21 = (CharSequence) var17;
                        var var23 = (StringBuilder & Appendable) (new StringBuilder());
                        boolean var25 = false;
                        int var27 = 0;

                        for (int var10 = var21.length(); var27 < var10; var27++) {
                            char var11 = var21.charAt(var27);
                            char var12 = var11;
                            boolean var13 = false;
                            if (this.isAllowedConfigCreateChar(var12)) {
                                var23.append(var11);
                            }
                        }

                        var14.appendConfigCreateText(((StringBuilder) var23).toString());
                        return;
                }
            }

            switch (var1) {
                case 32:
                    this.appendConfigCreateText(" ");
                    return;
                case 257:
                case 335:
                    if (configCreateCloudSaveMode) {
                        this.submitConfigCloudSave();
                    } else {
                        this.submitConfigCreate();
                    }

                    return;
                case 259:
                    configCreateStatusText = null;
                    if (configCreateTextSelected) {
                        configCreateText = "";
                        configCreateTextSelected = false;
                    } else {
                        configCreateText = StringsKt.dropLast(configCreateText, 1);
                    }

                    return;
                case 261:
                    configCreateStatusText = null;
                    configCreateText = "";
                    configCreateTextSelected = false;
                    return;
                default:
                    String var10000 = GLFW.glfwGetKeyName(var1, 0);
                    if (var10000 != null) {
                        label111:
                        {
                            String var2 = var10000;
                            if (this.isShiftDown()) {
                                CharSequence var4 = (CharSequence) var2;
                                boolean var5 = false;
                                int var6 = 0;

                                while (true) {
                                    if (var6 >= var4.length()) {
                                        var28 = true;
                                        break;
                                    }

                                    char var7 = var4.charAt(var6);
                                    char var8 = var7;
                                    boolean var9 = false;
                                    if (!Character.isLetter(var8)) {
                                        var28 = false;
                                        break;
                                    }

                                    var6++;
                                }

                                if (var28) {
                                    var10000 = var2.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(
                                            var10000, "toUpperCase(...)");
                                    break label111;
                                }
                            }

                            var10000 = var2;
                        }

                        String var3 = var10000;
                        CharSequence var16 = (CharSequence) var3;
                        boolean var18 = false;
                        int var20 = 0;

                        while (true) {
                            if (var20 >= var16.length()) {
                                var30 = true;
                                break;
                            }

                            char var22 = var16.charAt(var20);
                            char var24 = var22;
                            boolean var26 = false;
                            if (!this.isAllowedConfigCreateChar(var24)) {
                                var30 = false;
                                break;
                            }

                            var20++;
                        }

                        if (var30) {
                            this.appendConfigCreateText(var3);
                        }
                    }
            }
        }
    }

    private static final Unit pagesComponent$lambda$0(CategoryPage var0, int var1) {
        Intrinsics.checkNotNullParameter(var0, "page");
        INSTANCE.selectCategoryPage(var0, var1);
        return Unit.INSTANCE;
    }

    private final void handleEventServerConfirmMouseClick(float var1, float var2, int var3) {
        if (var3 == 0) {
            ClickGuiScreenPopupRect var4 = this.eventServerConfirmBounds();
            if (this.eventServerConfirmAcceptBounds(var4).contains(var1, var2)) {
                this.confirmEventServerJoin();
            } else if (this.eventServerConfirmCancelBounds(var4).contains(var1, var2)) {
                this.closeEventServerConfirm();
            } else if (!var4.contains(var1, var2)) {
                this.closeEventServerConfirm();
            }
        }
    }

    private final ClickGuiScreenPopupRect avatarPopupSocialsBounds(
            ClickGuiScreenPopupRect var1, ClickGuiScreenAvatarPopupMetrics var2) {
        return this.avatarPopupSettingBounds(var1, var2, 9);
    }

    private final ClickGuiScreenPopupRect avatarPopupSettingBounds(
            ClickGuiScreenPopupRect var1, ClickGuiScreenAvatarPopupMetrics var2, int var3) {
        float var4 = var2.scaled(6.0F);
        float var5 = var2.scaled(5.5F);
        float var6 = var2.scaled(29.0F);
        float var7 = var2.scaled(10.0F);
        float var8 = var1.getY() + var5 + var6 + var7;
        int[] var10 = avatarPopupGroupStarts;
        boolean var11 = false;
        int var12 = 0;
        int var13 = 0;

        for (int var14 = var10.length; var13 < var14; var13++) {
            int var15 = var10[var13];
            int var16 = var15;
            boolean var17 = false;
            if (var16 <= var3) {
                var12++;
            }
        }

        float var9 = var12 * var2.scaled(9.0F);
        float var18 = var3 > 8 ? var3 - 1.0F + var2.getGlowLevelProgress() : var3;
        float var19 = var3 == 8 ? var2.getGlowLevelProgress() : 1.0F;
        float var20 =
                var8
                        + var18 * (var2.getSettingHeight() + var2.getSettingGap())
                        + var9
                        - var2.getSettingGap() * (1.0F - var19);
        return new ClickGuiScreenPopupRect(
                var1.getX() + var4,
                var20,
                var1.getWidth() - var4 * 2.0F,
                var2.getSettingHeight() * var19);
    }

    @NotNull
    public ClientRenderPipeline rectPipeline() {
        return ClientRenderPipeline.GUI_RECT;
    }

    private final void appendToConfigShareActivations(String var1) {
        if (((CharSequence) var1).length() != 0) {
            if (configShareActivationsText.length() < 4) {
                String var3 = var1;
                String var13 = configShareActivationsText;
                boolean var4 = false;
                CharSequence var5 = (CharSequence) var3;
                var var6 = (StringBuilder & Appendable) (new StringBuilder());
                boolean var7 = false;
                int var8 = 0;

                for (int var9 = var5.length(); var8 < var9; var8++) {
                    char var10 = var5.charAt(var8);
                    char var11 = var10;
                    boolean var12 = false;
                    if (Character.isDigit(var11)) {
                        var6.append(var10);
                    }
                }

                String var2 = StringsKt.take(var13 + ((StringBuilder) var6).toString(), 4);
                this.updateConfigShareActivations(var2);
            }
        }
    }

    private final ClickGuiScreenPopupRect configShareDividerBounds(ClickGuiScreenPopupRect var1) {
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F, var1.getY() + 7.0F + 15.0F, var1.getWidth() - 14.0F, 1.0F);
    }

    private final void renderConfigKeyInput(ClickGuiScreenPopupRect var1, float var2) {
        boolean var3 = ((CharSequence) configKeyText).length() > 0;
        boolean var4 = configKeyInputFocused && configKeyPopupOpen;
        float var10001 = var4 ? 1.0F : 0.0F;
        Easings var6 = Easings.INSTANCE;
        float var5 =
                RangesKt.coerceIn(
                        configKeyInputFocusAnimation.animate(
                                var10001, 190.0F, new StandardDecelerateEasingAdapter(var6)),
                        0.0F,
                        1.0F);
        float var16 = 6.3F;
        float var7 = var1.getX() + 5.0F;
        float var8 = var1.getY() + (var1.getHeight() - var16) * 0.46F;
        float var9 = RangesKt.coerceAtLeast(var1.getWidth() - 10.0F, 0.0F);
        String var10 = "Введите ключ..";
        String var11 =
                var3 ? this.trimConfigKeyToWidth(configKeyText, var9, var16) : (var4 ? "" : var10);
        Color var12 =
                var3
                        ? ThemeColors.INSTANCE.title(0.8F * var2)
                        : ThemeColors.INSTANCE.value(0.48F * var2);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.textPipeline())
                .color(ThemeColors.INSTANCE.surface((0.025F + 0.025F * var5) * var2))
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .round(3.5F)
                .border(1.0F, ThemeColors.INSTANCE.title((0.07F + 0.06F * var5) * var2))
                .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        float var13 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), var11, var16, 0.0F, 4, null);
        if (var4 && configKeyTextSelected && ((CharSequence) var11).length() > 0) {
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.textPipeline())
                    .color(ThemeColors.INSTANCE.title(0.16F * var2))
                    .round(2.0F)
                    .draw(var7 - 1.5F, var8 - 2.0F, var13 + 3.0F, var16 + 4.0F);
        }

        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                var11,
                var7,
                var8,
                var16,
                var12,
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        boolean var14 =
                var4 && !configKeyTextSelected && System.currentTimeMillis() / 450L % 2L == 0L;
        if (var14) {
            float var15 = var7 + var13 + 0.8F;
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                    "|",
                    var15,
                    var8,
                    var16,
                    ThemeColors.INSTANCE.title(0.88F * var2),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
        }
    }

    private final float unscaleAvatarPopupY(float var1, float var2) {
        float var3 = this.getY() + this.getHeight() * 0.5F;
        return (var1 - var3) / var2 + var3;
    }

    private static final boolean components$lambda$0$0(ModuleCategory var0) {
        ModuleCategory var10000 = (ModuleCategory) categoryTransition.getNext();
        if (var10000 == null) {
            var10000 = (ModuleCategory) categoryTransition.getCurrent();
        }

        ModuleCategory var1 = var10000;
        return Intrinsics.areEqual(var1, var0)
                || CollectionsKt.contains((Iterable) var0.getSubcategories(), var1);
    }

    private final ClickGuiScreenPopupRect configKeyPopupBounds(MenuLayout var1) {
        return new ClickGuiScreenPopupRect(
                var1.getTopBarConfigAuxButtonX() + var1.getTopBarConfigButtonSize() - 142.0F,
                var1.getTopBarY() + var1.getTopBarHeight() + 5.0F,
                142.0F,
                configKeyRenderedPopupHeight);
    }

    public void close() {
        if (avatarPopupOpen && themeColorPicker.isOpen()) {
            themeColorPicker.close();
        } else if (eventServerConfirmOpen) {
            this.closeEventServerConfirm();
        } else if (!closing) {
            if (!Menu3DModule.INSTANCE.requestCloseSnapshot()) {
                closing = true;
                modelPreviewRenderingEnabled = false;
                configKeyPopupOpen = false;
                configKeyInputFocused = false;
                configKeyTextSelected = false;
                configKeySubmitting = false;
                configKeyStatusText = null;
                int var1 = configKeyRequestId++;
                configCreatePopupOpen = false;
                configCreateCloudSaveMode = false;
                configCloudSaveExistingMode = false;
                configCloudSaveSubmitting = false;
                var1 = configCloudSaveRequestId++;
                configCreateUnloadPrompt = false;
                configCreateInputFocused = false;
                configCreateTextSelected = false;
                configCreateStatusText = null;
                configShareModalOpen = false;
                configShareFocusedField = null;
                configShareGeneratedKeys = CollectionsKt.emptyList();
                configShareInfiniteActivations = false;
                configShareCopiedAtMs = 0L;
                configShareSubmitting = false;
                configShareCheckingExisting = false;
                configShareErrorText = null;
                var1 = configShareRequestId++;
                configShareManagingExisting = false;
                configShareManagedConfigId = null;
                eventServerConfirmOpen = false;
                eventServerConfirmAnarchy = null;
                var1 = cloudLibrarySyncRequestId++;
                this.setAvatarPopupOpen(false);
                avatarPopupGuiScaleComponent.cancelDragging();
                avatarPopupGlowLevelComponent.cancelDragging();
                this.clearAvatarPopupBindCapture();
                searchFocused = false;
                topBarTextSelected = false;
                draggingScrollBar = false;
                scrollBarGrabOffset = 0.0F;
                this.clearCategoryInputFocus();
            }
        }
    }

    public final float renderedScale() {
        return lastRenderedScale;
    }

    private final ClickGuiScreenPopupRect eventServerConfirmDividerBounds(
            ClickGuiScreenPopupRect var1) {
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F, var1.getY() + 7.0F + 15.0F, var1.getWidth() - 14.0F, 1.0F);
    }

    private final void closeEventServerConfirm() {
        eventServerConfirmOpen = false;
    }

    private final void closeConfigShareModal() {
        int var1 = configShareRequestId++;
        configShareSubmitting = false;
        configShareCheckingExisting = false;
        configShareManagingExisting = false;
        configShareManagedConfigId = null;
        configShareModalOpen = false;
        configShareFocusedField = null;
    }

    private final ClickGuiScreenPopupRect configShareCreateButtonBounds(
            ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 = this.configShareInputRowBounds(var1);
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F,
                var2.getY() + var2.getHeight() + 5.0F,
                var1.getWidth() - 14.0F,
                17.0F);
    }

    private final void applyScrollBarDrag(
            Function2<? super Float, ? super Boolean, Unit> var1, float var2) {
        if (scrollBarState != null) {
            MenuScrollBarRendererState var3 = scrollBarState;
            if (var3.getCanScroll()) {
                float var4 =
                        RangesKt.coerceAtLeast(var3.getTrackHeight() - var3.getThumbHeight(), 0.0F);
                if (var4 <= 0.0F) {
                    var1.invoke(0.0F, true);
                } else {
                    float var5 =
                            RangesKt.coerceIn(
                                    var2 - var3.getTrackY() - scrollBarGrabOffset, 0.0F, var4);
                    var1.invoke(var5 / var4, true);
                }
            }
        }
    }

    private static final Unit deleteOwnedCloudConfig$lambda$0(
            String var0, String var1, Unit var2, Throwable var3) {
        MinecraftAccess.getMc()
                .execute(() -> ClickGuiScreen.deleteOwnedCloudConfig$lambda$0$0(var3, var0, var1));
        return Unit.INSTANCE;
    }

    private final void clearAvatarPopupBindCapture() {
        avatarPopupBindCapture = null;
        avatarPopupEmoteBindComponent.cancelListening();
        avatarPopupOpenGuiBindComponent.cancelListening();
    }

    private final void configureAvatarPopupComponent(
            ModuleSettingComponent<?> var1,
            ClickGuiScreenPopupRect var2,
            ClickGuiScreenAvatarPopupMetrics var3) {
        float var4 = var3.getScale();
        float var5 = var1.getComponentHeight() * var4;
        var1.setX(this.unscaleAvatarPopupX(var2.getX(), var4));
        var1.setY(this.unscaleAvatarPopupY(var2.getY() + (var2.getHeight() - var5) * 0.5F, var4));
        var1.setWidth(RangesKt.coerceAtLeast(var2.getWidth() / var4, 0.0F));
    }

    private static final void submitConfigKey$lambda$0$0(
            int var0, Throwable var1, ReceivedCloudConfig var2) {
        if (var0 == configKeyRequestId && configKeyPopupOpen) {
            configKeySubmitting = false;
            if (var1 != null) {
                configKeyStatusText = INSTANCE.cloudErrorText(var1);
            } else {
                String var3 =
                        ConfigManager.INSTANCE.syncReceivedCloudConfig(
                                var2.getName(),
                                var2.getOwnerName(),
                                var2.getConfigId(),
                                var2.getContentHash(),
                                var2.getPayload());
                if (var3 == null) {
                    configKeyStatusText = "Не удалось сохранить конфиг";
                } else {
                    ConfigManager.INSTANCE.refreshVisibleConfigsNow();
                    INSTANCE.selectCategory(ModuleCategories.getCLOUD_CONFIGS());
                    INSTANCE.closeConfigKeyPopup(true);
                }
            }
        }
    }

    private final ClickGuiScreenPopupRect configShareInputRowBounds(ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 = this.configShareDividerBounds(var1);
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F,
                var2.getY() + var2.getHeight() + 5.0F,
                var1.getWidth() - 14.0F,
                19.0F);
    }

    private final void renderAvatarPopupRows(
            float var1, float var2, float var3, ClickGuiScreenAvatarPopupMetrics var4, float var5) {
        List<ClickGuiScreenAvatarPopupRow> var6 = this.avatarPopupRows();
        float var7 = var4.rowLeadingSize();
        float var8 = var4.rowLeadingGap();
        float var9 = var4.scaled(1.0F);
        float var10 = var4.scaled(3.0F);
        float var11 = var4.scaled(3.0F);
        float var12 = var4.scaled(1.0F);
        float var13 = var3;

        for (ClickGuiScreenAvatarPopupRow var15 : var6) {
            float var16 = var13 + (var4.getRowHeight() - var4.getRowTextSize()) / 2.0F;
            float var17 = RangesKt.coerceIn(var5, 0.0F, 1.0F);
            float var18 =
                    MsdfFont.getWidth$default(
                            FontRegistry.INSTANCE.getICON(), var15.getIcon(), var7, 0.0F, 4, null);
            float var19 = var1 + var18 + var8;
            float var20 = var13 + var9 + (var4.getRowHeight() - var7) / 2.0F;
            FontRegistry.INSTANCE
                    .getICON()
                    .priority(this.iconsPipeline())
                    .size(var7)
                    .color(
                            RenderColors.INSTANCE.setAlpha(
                                    HudStyle.INSTANCE.getTITLE_COLOR(), var17))
                    .drawText(var15.getIcon(), var1, var20);
            this.renderAvatarPopupDivider(
                    var1 + var18 + (var8 - var4.scaled(0.5F) - var4.rowDividerWidth()) / 2.0F,
                    var13 + var9,
                    var4.getRowHeight(),
                    var4,
                    var17);
            FontRegistry.INSTANCE
                    .getGS_MEDIUM()
                    .priority(this.textPipeline())
                    .size(var4.getRowTextSize())
                    .color(
                            RenderColors.INSTANCE.setAlpha(
                                    HudStyle.INSTANCE.getTITLE_COLOR(), var17))
                    .drawText(var15.getText(), var19, var16);
            float var21 =
                    MsdfFont.getWidth$default(
                            FontRegistry.INSTANCE.getGS_MEDIUM(),
                            var15.getValue(),
                            var4.getRowTextSize(),
                            0.0F,
                            4,
                            null);
            float var22 = RangesKt.coerceAtLeast(var21 + var10 * 2.0F, var21 + var10 * 2.5F);
            float var23 = var4.getRowTextSize() + var10 * 2.0F;
            float var24 = var2 - var21 - var10 * 2.0F;
            float var25 = var16 - var10 / 1.5F;
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(this.rectPipeline())
                    .drawWithBorder(
                            var24,
                            var25,
                            var22,
                            var23,
                            var11,
                            RenderColors.INSTANCE.setAlpha(
                                    HudStyle.INSTANCE.getHEADER_COLOR(), var17 * 0.2F),
                            0.9F,
                            var12,
                            RenderColors.INSTANCE.setAlpha(
                                    HudStyle.INSTANCE.getHEADER_COLOR(), var17 * 0.1F));
            FontRegistry.INSTANCE
                    .getGS_MEDIUM()
                    .priority(this.textPipeline())
                    .size(var4.getRowTextSize())
                    .color(
                            RenderColors.INSTANCE.setAlpha(
                                    HudStyle.INSTANCE.getTITLE_COLOR(), var17))
                    .drawText(var15.getValue(), var24 + var22 / 2.0F - var21 / 2.0F, var16);
            var13 += var4.getRowHeight();
        }
    }

    @NotNull
    public ClientRenderPipeline textPipeline() {
        return ClientRenderPipeline.GUI_TEXT;
    }

    private final float openProgress() {
        float var1 = closing ? 0.0F : 1.0F;
        Easings var2 = Easings.INSTANCE;
        return RangesKt.coerceIn(
                openAnimation.animate(var1, 220.0F, new EmphasizedDecelerateEasingAdapter(var2)),
                0.0F,
                1.0F);
    }

    public boolean shouldRemove() {
        return closing && this.openProgress() <= 0.02F;
    }

    private final void updateConfigShareActivations(String var1) {
        configShareErrorText = null;
        if (!configShareInfiniteActivations) {
            configShareActivationsText = var1;
        }
    }

    public final float getY() {
        return MinecraftAccess.getMc().getWindow().getScaledHeight() * 0.5F
                - this.getHeight() * 0.5F;
    }

    private static final Unit render$lambda$6$4(
            AvatarCategoryComponent var0, float var1, boolean var2) {
        var0.setScrollProgress(var1, var2);
        return Unit.INSTANCE;
    }

    private final ClickGuiScreenPopupRect configKeyInputBounds(ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 = this.configKeyDividerBounds(var1);
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F,
                var2.getY() + var2.getHeight() + 5.0F,
                var1.getWidth() - 14.0F,
                20.0F);
    }

    private final ClickGuiScreenAvatarPopupMetrics avatarPopupMetrics(float var1) {
        float var2 = 10.0F + avatarPopupGlowLevelProgress;
        float var3 = 231.0F + avatarPopupGroupStarts.length * 9.0F + 7.0F;
        float var4 =
                RangesKt.coerceAtLeast(
                        Math.min(
                                var1,
                                Math.min(
                                        (MinecraftAccess.getMc().getWindow().getScaledHeight()
                                                        - 12.0F)
                                                / var3,
                                        (MinecraftAccess.getMc().getWindow().getScaledWidth()
                                                        - 12.0F)
                                                / 142.0F)),
                        0.01F);
        float var5 = 6.0F * var4;
        float var6 = 9.0F * var4;
        float var7 = 7.0F * var4;
        float var8 = var7 + var5 * 1.2F;
        float var9 = 5.5F * var4;
        float var10 = 29.0F * var4;
        float var11 = 10.0F * var4;
        float var12 = 16.5F * var4;
        float var13 = 0.5F * var4;
        float var14 = avatarPopupGroupStarts.length * 9.0F * var4;
        float var15 = 7.0F * var4;
        Iterable var17 = (Iterable) RangesKt.until(0, 11);
        boolean var18 = false;
        Iterable var19 = var17;
        Collection var20 = (Collection) (new ArrayList());
        boolean var21 = false;

        for (Object var23 : var19) {
            int var24 = ((Number) var23).intValue();
            boolean var25 = false;
            if (var24 != 8 || avatarPopupGlowLevelProgress > 0.0F) {
                var20.add(var23);
            }
        }

        List var16 = (List) var20;
        float var26 = var12 * var2 + var13 * (var2 - 1.0F) + var14;
        float var27 = var11 + var26 + var15;
        float var28 = var9 + var10 + var27;
        float var29 = 142.0F * var4;
        return new ClickGuiScreenAvatarPopupMetrics(
                var4,
                var29,
                var28,
                var10 + var9,
                var8,
                var5,
                var6,
                var7,
                var12,
                var13,
                var16,
                avatarPopupGlowLevelProgress,
                9.0F * var4,
                6.5F * var4);
    }

    private final void renderEventServerConfirmButton(
            ClickGuiScreenPopupRect var1, String var2, boolean var3, float var4, float var5) {
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.textPipeline())
                .color(ThemeColors.INSTANCE.surface((0.025F + 0.025F * var5) * var4))
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .round(3.5F)
                .border(1.0F, ThemeColors.INSTANCE.title((0.055F + 0.05F * var5) * var4))
                .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        if (var3) {
            int var6 = RangesKt.coerceIn(MathKt.roundToInt(255.0F - 10.0F * var5), 0, 255);
            Color var7 =
                    new Color(
                            var6,
                            var6,
                            var6,
                            RangesKt.coerceIn(MathKt.roundToInt(255.0F * var4), 0, 255));
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.textPipeline())
                    .color(var7)
                    .round(3.5F)
                    .border(1.0F, var7)
                    .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        }

        float var8 = 6.2F;
        Color var9 =
                var3
                        ? new Color(
                                0,
                                0,
                                0,
                                RangesKt.coerceIn(MathKt.roundToInt(255.0F * var4), 0, 255))
                        : ThemeColors.INSTANCE.title((0.86F + 0.1F * var5) * var4);
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                var2,
                var1.getX() + var1.getWidth() * 0.5F,
                var1.getY() + (var1.getHeight() - var8) * 0.46F,
                var8,
                var9,
                0.0F,
                32,
                null);
    }

    private final ClickGuiScreenPopupRect configKeyUploadButtonBounds(
            ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 = this.configKeyInputBounds(var1);
        float var3 = var1.getWidth() - 14.0F;
        float var4 = (var3 - 5.0F) * 0.5F;
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F, var2.getY() + var2.getHeight() + 5.0F, var4, 17.0F);
    }

    private final void commitModuleSearch(String var1) {
        if (((CharSequence) var1).length() != 0) {
            if (topBarTextSelected) {
                this.updateModuleSearchText(StringsKt.take(var1, maxModuleSearchLength));
            } else {
                this.appendModuleSearch(var1);
            }
        }
    }

    private final boolean canSubmitConfigCloudSave() {
        return this.configCloudSaveValidationError() == null;
    }

    private final ClickGuiScreenPopupRect configKeyDividerBounds(ClickGuiScreenPopupRect var1) {
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F, var1.getY() + 7.0F + 15.0F, var1.getWidth() - 14.0F, 1.0F);
    }

    private static final void saveConfigToCloud$lambda$1(Function2 var0, Object var1, Object var2) {
        var0.invoke(var1, var2);
    }

    private final void handleConfigPageChanged(boolean var1) {
        closeConfigCreatePopup$default(this, false, 1, null);
        closeConfigKeyPopup$default(this, false, 1, null);
        searchFocused = false;
        topBarTextSelected = false;
        draggingScrollBar = false;
        scrollBarGrabOffset = 0.0F;
        if (var1) {
            ConfigManager.INSTANCE.refreshVisibleConfigsNow();
            this.synchronizeOwnedCloudConfigs();
        }
    }

    private final float unscaleAvatarPopupX(float var1, float var2) {
        float var3 = this.getX() + this.getWidth() * 0.5F;
        return (var1 - var3) / var2 + var3;
    }

    private final void renderConfigCreateInput(ClickGuiScreenPopupRect var1, float var2) {
        boolean var3 = ((CharSequence) configCreateText).length() > 0;
        boolean var4 = configCreateInputFocused && configCreatePopupOpen;
        float var10001 = var4 ? 1.0F : 0.0F;
        Easings var6 = Easings.INSTANCE;
        float var5 =
                RangesKt.coerceIn(
                        configCreateInputFocusAnimation.animate(
                                var10001, 190.0F, new StandardDecelerateEasingAdapter(var6)),
                        0.0F,
                        1.0F);
        float var14 = 6.3F;
        float var7 = var1.getX() + 5.0F;
        float var8 = var1.getY() + (var1.getHeight() - var14) * 0.46F;
        float var9 = RangesKt.coerceAtLeast(var1.getWidth() - 10.0F, 0.0F);
        String var10 =
                var3
                        ? this.trimConfigKeyToWidth(configCreateText, var9, var14)
                        : (var4 ? "" : "Название конфига..");
        Color var11 =
                var3
                        ? ThemeColors.INSTANCE.title(0.8F * var2)
                        : ThemeColors.INSTANCE.value(0.48F * var2);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.textPipeline())
                .color(ThemeColors.INSTANCE.surface((0.025F + 0.025F * var5) * var2))
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .round(3.5F)
                .border(1.0F, ThemeColors.INSTANCE.title((0.07F + 0.06F * var5) * var2))
                .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        float var12 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), var10, var14, 0.0F, 4, null);
        if (var4 && configCreateTextSelected && ((CharSequence) var10).length() > 0) {
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.textPipeline())
                    .color(ThemeColors.INSTANCE.title(0.16F * var2))
                    .round(2.0F)
                    .draw(var7 - 1.5F, var8 - 2.0F, var12 + 3.0F, var14 + 4.0F);
        }

        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                var10,
                var7,
                var8,
                var14,
                var11,
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        boolean var13 =
                var4 && !configCreateTextSelected && System.currentTimeMillis() / 450L % 2L == 0L;
        if (var13) {
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                    "|",
                    var7 + var12 + 0.8F,
                    var8,
                    var14,
                    ThemeColors.INSTANCE.title(0.88F * var2),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
        }
    }

    private final float avatarPopupContentInset(ClickGuiScreenAvatarPopupMetrics var1) {
        return var1.getMargin() * 1.2F;
    }

    private final void openConfigFolder() {
        Util.getOperatingSystem().open(ConfigManager.INSTANCE.getConfigPath().toFile());
    }

    private final boolean canSubmitConfigCreate() {
        return !StringsKt.isBlank((CharSequence) configCreateText)
                && ConfigManager.INSTANCE.canCreate(configCreateText)
                && ConfigManager.INSTANCE.canCreateFromCurrent();
    }

    private final void appendModuleSearch(String var1) {
        if (((CharSequence) var1).length() != 0) {
            if (moduleSearchText.length() < maxModuleSearchLength) {
                this.updateModuleSearchText(
                        StringsKt.take(moduleSearchText + var1, maxModuleSearchLength));
            }
        }
    }

    public final float getX() {
        return MinecraftAccess.getMc().getWindow().getScaledWidth() * 0.5F - this.getWidth() * 0.5F;
    }

    private final float configShareTargetModalHeight() {
        if (configShareCheckingExisting) {
            return 54.0F;
        }

        if (configShareGeneratedKeys.isEmpty()) {
            return 76.0F;
        }

        float var1 =
                configShareGeneratedKeys.size() * 13.0F
                        + RangesKt.coerceAtLeast(configShareGeneratedKeys.size() - 1, 0) * 2.0F;
        return 28.0F + var1 + 5.0F + 17.0F + 7.0F;
    }

    private final void clearCategoryInputFocus() {
        configsCategoryComponent.clearInputFocus();
        pointsCategoryComponent.clearInputFocus();
        friendsCategoryComponent.clearInputFocus();
    }

    private static final Unit saveConfigToCloud$lambda$0(
            boolean var0, int var1, String var2, OwnedCloudConfig var3, Throwable var4) {
        MinecraftAccess.getMc()
                .execute(
                        () ->
                                ClickGuiScreen.saveConfigToCloud$lambda$0$0(
                                        var0, var1, var2, var4, var3));
        return Unit.INSTANCE;
    }

    private final boolean isUsableCloudKey(CloudShareKey var1) {
        return !var1.getRevoked()
                && (var1.getRemainingActivations() == null || var1.getRemainingActivations() > 0);
    }

    private static final void createGeneratedConfigKeys$lambda$3(
            Function2 var0, Object var1, Object var2) {
        var0.invoke(var1, var2);
    }

    private final boolean isLeftMousePressed() {
        return GLFW.glfwGetMouseButton(MinecraftAccess.getMc().getWindow().getHandle(), 0) == 1;
    }

    private static final ModuleCategory render$lambda$0$0(ModuleCategory var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return var0;
    }

    private final void submitCloudConfigUnload() {
        if (!ConfigManager.INSTANCE.unloadActiveCloudConfig()) {
            configCreateStatusText = "Не удалось сбросить настройки";
        } else {
            this.closeConfigCreatePopup(true);
            configsCategoryComponent.resetScroll();
        }
    }

    private ClickGuiScreen() {}

    private final void openRainVisualsSite() {
        Util.getOperatingSystem().open(URI.create("https://rainvisuals.pro"));
    }

    private final boolean isFriendsCategory(ModuleCategory var1) {
        return Intrinsics.areEqual(var1, ModuleCategories.getFRIENDS());
    }

    private final void renderSubcategoryIndicators(
            MenuLayout var1,
            CategoryPage var2,
            List<AnimatedListItem<ModuleCategory>> var3,
            ModuleCategory var4,
            float var5,
            float var6) {
        Iterable var8 = (Iterable) var2.getCategories();
        boolean var9 = false;
        Iterable var10 = var8;
        Collection var11 = (Collection) (new ArrayList());
        boolean var12 = false;

        for (Object var14 : var10) {
            ModuleCategory var15 = (ModuleCategory) var14;
            boolean var16 = false;
            if (!((Collection) var15.getSubcategories()).isEmpty()) {
                var11.add(var14);
            }
        }

        for (ModuleCategory var25 : (List<ModuleCategory>) var11) {
            ModuleCategory var10000;
            if (var4 != null) {
                ModuleCategory var27 = var4;
                ModuleCategory var29 = var27;
                var12 = false;
                var10000 = var25.getSubcategories().contains(var29) ? var27 : null;
            } else {
                var10000 = null;
            }

            ModuleCategory var26 = var10000;
            if (var26 != null) {
                ((Map) subcategorySelections).put(var25, var26);
            }

            Map var30 = (Map) subcategoryIndicatorAlphas;
            ModuleCategory var34 = var25;
            boolean var36 = false;
            Object alphaValue = var30.get(var34);
            Object var57;
            if (alphaValue == null) {
                boolean var40 = false;
                AnimationUtil var41 = new AnimationUtil(0.0F, 1, null);
                var30.put(var34, var41);
                var57 = var41;
            } else {
                var57 = alphaValue;
            }

            AnimationUtil alphaAnimation = (AnimationUtil) var57;
            float var10001 = var26 != null ? 1.0F : 0.0F;
            Easings var31 = Easings.INSTANCE;
            float var28 =
                    RangesKt.coerceIn(
                            alphaAnimation.animate(
                                    var10001, 180.0F, new StandardDecelerateEasingAdapter(var31)),
                            0.0F,
                            1.0F);
            ModuleCategory var59 = (ModuleCategory) subcategorySelections.get(var25);
            if (var59 != null) {
                ModuleCategory var32 = var59;
                ClickGuiScreenCategoryDropdownState var60 =
                        (ClickGuiScreenCategoryDropdownState) categoryDropdownStates.get(var32);
                if (var60 != null) {
                    ClickGuiScreenCategoryDropdownState var35 = var60;
                    Iterable var42 = (Iterable) var3;
                    boolean var44 = false;
                    Iterator var17 = var42.iterator();

                    while (true) {
                        Object var61;
                        if (var17.hasNext()) {
                            Object var18 = var17.next();
                            AnimatedListItem var19 = (AnimatedListItem) var18;
                            boolean var20 = false;
                            if (!Intrinsics.areEqual(var19.getValue(), var25)) {
                                continue;
                            }

                            var61 = (AnimatedListItem) var18;
                        } else {
                            var61 = null;
                        }

                        var61 = var61;
                        if (var61 != null) {
                            AnimatedListItem var37 = (AnimatedListItem) var61;
                            float var38 = var25.getSubcategories().indexOf(var32);
                            Map var45 = (Map) subcategoryIndicatorPositions;
                            ModuleCategory var48 = var25;
                            boolean var50 = false;
                            Object positionValue = var45.get(var48);
                            Object var63;
                            if (positionValue == null) {
                                boolean var54 = false;
                                AnimationUtil var55 = new AnimationUtil(var38);
                                var45.put(var48, var55);
                                var63 = var55;
                            } else {
                                var63 = positionValue;
                            }

                            AnimationUtil positionAnimation = (AnimationUtil) var63;
                            Easings var46 = Easings.INSTANCE;
                            float var43 =
                                    positionAnimation.animate(
                                            var38,
                                            140.0F,
                                            new StandardDecelerateEasingAdapter(var46));
                            SquareBounds var47 =
                                    var1.categorySlot(
                                            var37.getPosition() + 1.0F + var43, 0.5F, true);
                            float var49 = var47.getX() + var6;
                            float var51 = var47.getY() + var35.getOffsetY();
                            Color var52 = ThemeColors.INSTANCE.accent(var5 * var28);
                            SquareBounds var56 = var35.getClip();
                            float var21 = Math.max(var51, var56.getY());
                            float var22 =
                                    Math.min(
                                            var51 + var47.getHeight(),
                                            var56.getY() + var56.getHeight());
                            float var23 = RangesKt.coerceAtLeast(var22 - var21, 0.0F);
                            if (var23 > 0.001F) {
                                Renderers.INSTANCE
                                        .getBASIC_RECT()
                                        .priority(this.rectPipeline())
                                        .round(Math.min(4.0F, var23 * 0.5F))
                                        .color(var52)
                                        .draw(var49, var21, var47.getWidth(), var23);
                            }

                            ScissorState.INSTANCE.start(
                                    var56.getX(),
                                    var56.getY(),
                                    var56.getWidth(),
                                    var56.getHeight());
                            float var24 = 7.0F;
                            MsdfFont.drawText$default(
                                    FontRegistry.INSTANCE.getICON2().priority(this.iconsPipeline()),
                                    ">",
                                    var49 - 7.0F,
                                    var51
                                            + (var47.getHeight()
                                                            - FontRegistry.INSTANCE
                                                                    .getICON2()
                                                                    .getHeight(var24))
                                                    * 0.5F,
                                    var24,
                                    var52,
                                    0.0F,
                                    0.0F,
                                    0.0F,
                                    0,
                                    0.0F,
                                    992,
                                    null);
                            ScissorState.INSTANCE.end();
                        }
                        break;
                    }
                }
            }
        }
    }

    private final void renderAvatarPopupGlowLevel(
            ClickGuiScreenPopupRect var1,
            ClickGuiScreenAvatarPopupMetrics var2,
            float var3,
            int var4,
            int var5,
            float var6) {
        if (!(var1.getHeight() <= 0.0F)) {
            ScissorState.INSTANCE.start(
                    var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());

            try {
                this.renderAvatarPopupComponent(
                        (ModuleSettingComponent<?>) avatarPopupGlowLevelComponent,
                        var1.getX(),
                        var1.getY() - (var2.getSettingHeight() - var1.getHeight()) * 0.5F,
                        var1.getWidth(),
                        var2,
                        var3 * var2.getGlowLevelProgress(),
                        var4,
                        var5,
                        var6);
            } finally {
                ScissorState.INSTANCE.end();
            }
        }
    }

    public void onKeyPress(int var1, int var2, int var3) {
        super.onKeyPress(var1, var2, var3);
        if (!closing) {
            if (avatarPopupOpen && themeColorPicker.isOpen()) {
                themeColorPicker.keyPress(var3);
            } else if (eventServerConfirmOpen) {
                this.handleEventServerConfirmKey(var3);
            } else if (configShareModalOpen) {
                this.handleConfigShareKey(var3);
            } else {
                ModuleCategory var4 = (ModuleCategory) categoryTransition.getCurrent();
                if (configCreatePopupOpen) {
                    this.handleConfigCreateInput(var3);
                } else if (configKeyPopupOpen && configKeyInputFocused) {
                    this.handleConfigKeyInput(var3);
                } else if (avatarPopupBindCapture != null) {
                    this.handleAvatarPopupBindKey(var3);
                } else if (searchFocused) {
                    this.handleModuleSearchInput(var3);
                } else {
                    float var5 = currentScale$default(this, 0.0F, 1, null);
                    int var6 = this.unscaleMouseX(var1, var5);
                    int var7 = this.unscaleMouseY(var2, var5);
                    if (this.isConfigCategory(var4)) {
                        configsCategoryComponent.onKeyPress(var6, var7, var3);
                    } else if (this.isPointsCategory(var4)) {
                        pointsCategoryComponent.onKeyPress(var6, var7, var3);
                    } else if (this.isFriendsCategory(var4)) {
                        friendsCategoryComponent.onKeyPress(var6, var7, var3);
                    } else if (this.isEventsCategory(var4)) {
                        eventsCategoryComponent.onKeyPress(var6, var7, var3);
                    } else if (var4 != null) {
                        ModuleCategory var8 = var4;
                        boolean var9 = false;
                        AvatarCategoryComponent var10000 =
                                (AvatarCategoryComponent) categoryComponents.get(var8);
                        if (var10000 != null) {
                            var10000.onKeyPress(var6, var7, var3);
                        }
                    }
                }
            }
        }
    }

    public final boolean canRenderModelPreviews() {
        return modelPreviewRenderingEnabled;
    }

    private final Throwable unwrapAsyncError(Throwable var1) {
        Throwable var2 = var1;

        while ((var2 instanceof CompletionException || var2 instanceof ExecutionException)
                && var2.getCause() != null) {
            Throwable var10000 = var2.getCause();
            Intrinsics.checkNotNull(var10000);
            var2 = var10000;
        }

        return var2;
    }

    private final void createGeneratedConfigKeys() {
        if (configShareSubmitting) {
            return;
        }
        String configName = configShareConfigName;
        if (configName == null) {
            return;
        }
        Integer maximumActivations;
        if (configShareInfiniteActivations) {
            maximumActivations = null;
        } else {
            int finiteCount;
            validActivationCount:
            {
                Integer parsed = StringsKt.toIntOrNull(configShareActivationsText);
                if (parsed != null) {
                    Integer candidate = parsed;
                    int value = ((Number) candidate).intValue();
                    Integer accepted = (1 <= value ? value < 1001 : false) ? candidate : null;
                    if (accepted != null) {
                        finiteCount = accepted.intValue();
                        break validActivationCount;
                    }
                }
                configShareErrorText = "Количество активаций: от 1 до 1000";
                return;
            }
            maximumActivations = Integer.valueOf(finiteCount);
        }
        configShareFocusedField = null;
        configShareCopiedAtMs = 0L;
        AnimationUtil.animate$default(configShareCopyFeedbackAnimation, 0.0F, 0.0F, null, 4, null);
        configShareErrorText = null;
        configShareSubmitting = true;
        configShareRequestId++;
        int requestId = configShareRequestId;
        java.util.concurrent.CompletableFuture<OwnedCloudConfig> shareRequest =
                CloudConfigService.INSTANCE.createShare(configName, maximumActivations);
        Function2<OwnedCloudConfig, Throwable, Unit> shareCallback =
                (result, error) ->
                        ClickGuiScreen.createGeneratedConfigKeys$lambda$2(
                                requestId, configName, result, error);
        java.util.function.BiConsumer<Object, Object> shareRequestCompletion =
                (Object result, Object error) ->
                        ClickGuiScreen.createGeneratedConfigKeys$lambda$3(
                                shareCallback, result, error);
        shareRequest.whenComplete(shareRequestCompletion);
    }

    private final void renderAvatarPopupInfoSetting(
            float var1, float var2, float var3, ClickGuiScreenAvatarPopupMetrics var4, float var5) {
        float var6 = RangesKt.coerceIn(var5, 0.0F, 1.0F);
        float var7 = var4.scaled(5.0F);
        float var8 = var4.scaled(7.8F);
        float var9 = var4.scaled(6.4F);
        float var10 = var4.scaled(5.8F);
        float var11 = var4.scaled(5.5F);
        float var12 = var1 + var7;
        float var13 = var2 + var4.scaled(4.35F);
        float var14 = var12 + var8 + var4.scaled(4.6F);
        float var15 = var2 + var4.scaled(4.05F);
        float var16 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), "Открыть", var10, 0.0F, 4, null);
        float var17 = var4.scaled(3.0F);
        float var18 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getICON(), "Z", var11, 0.0F, 4, null);
        float var19 = var16 + var17 + var18;
        float var20 = var1 + var3 - var4.scaled(5.0F) - var19;
        float var21 = var2 + var4.scaled(4.05F) + var4.scaled(0.3F);
        float var22 = var1 + var3 - var4.scaled(5.0F) - var11;
        float var23 =
                var2
                        + (var4.getSettingHeight()
                                        - FontRegistry.INSTANCE.getICON().getHeight(var11))
                                * 0.5F;
        FontRegistry.INSTANCE
                .getICON()
                .priority(this.iconsPipeline())
                .size(var8)
                .color(ThemeColors.INSTANCE.icon(var6 * 0.92F))
                .drawText("S", var12, var13);
        FontRegistry.INSTANCE
                .getGS_MEDIUM()
                .priority(this.textPipeline())
                .size(var9)
                .color(ThemeColors.INSTANCE.value(var6 * 0.92F))
                .drawText("Инфо", var14, var15);
        FontRegistry.INSTANCE
                .getGS_MEDIUM()
                .priority(this.textPipeline())
                .size(var10)
                .color(ThemeColors.INSTANCE.value(var6 * 0.82F))
                .drawText("Открыть", var20, var21);
        FontRegistry.INSTANCE
                .getICON()
                .priority(this.iconsPipeline())
                .size(var11)
                .color(ThemeColors.INSTANCE.value(var6 * 0.75F))
                .drawText("Z", var20 + var16 + var17, var23);
    }

    private static final void saveConfigToCloud$lambda$0$0(
            boolean var0, int var1, String var2, Throwable var3, OwnedCloudConfig var4) {
        boolean var5 =
                var0
                        && var1 == configCloudSaveRequestId
                        && configCreatePopupOpen
                        && configCreateCloudSaveMode
                        && StringsKt.equals(configCreateText, var2, true);
        if (var5) {
            configCloudSaveSubmitting = false;
        }

        if (var3 != null) {
            if (var5) {
                configCreateStatusText = INSTANCE.cloudErrorText(var3);
            }
        } else {
            boolean var6 =
                    ConfigManager.markOwnedCloudConfig$default(
                            ConfigManager.INSTANCE,
                            var2,
                            var4.getId(),
                            var4.getOwnerName(),
                            var4.getContentHash(),
                            var4.getRevision(),
                            var4.getName(),
                            null,
                            64,
                            null);
            if (!var6) {
                if (var5) {
                    configCreateStatusText = "Не удалось сохранить конфиг";
                }
            } else {
                ConfigManager.INSTANCE.refreshVisibleConfigsNow();
                if (var5) {
                    INSTANCE.closeConfigCreatePopup(true);
                }

                if (!var0 || var5) {
                    INSTANCE.selectCategory(ModuleCategories.getCLOUD_CONFIGS());
                }
            }
        }
    }

    private final void setAvatarPopupOpen(boolean var1) {
        avatarPopupOpen = var1;
        if (!var1) {
            themeColorPicker.close();
            avatarPopupTransparencyComponent.cancelDragging();
        }
    }

    private final void handleConfigShareKey(int var1) {
        boolean var21;

        if (var1 == 256) {
            this.closeConfigShareModal();
        } else if (!configShareCheckingExisting) {
            if (!((Collection) configShareGeneratedKeys).isEmpty()) {
                if (this.isCtrlDown() && var1 == 67) {
                    this.copyGeneratedConfigKeys();
                }
            } else if (var1 == 258) {
                configShareFocusedField =
                        configShareInfiniteActivations
                                ? null
                                : ClickGuiScreenConfigShareField.ACTIVATIONS;
            } else if (configShareFocusedField == ClickGuiScreenConfigShareField.ACTIVATIONS) {
                if (this.isCtrlDown() && var1 == 86) {
                    String var22 =
                            GLFW.glfwGetClipboardString(
                                    MinecraftAccess.getMc().getWindow().getHandle());
                    if (var22 != null) {
                        String var14 = var22;
                        String var15 = var14;
                        ClickGuiScreen var13 = this;
                        boolean var16 = false;
                        CharSequence var17 = (CharSequence) var15;
                        var var18 = (StringBuilder & Appendable) (new StringBuilder());
                        boolean var19 = false;
                        int var20 = 0;

                        for (int var9 = var17.length(); var20 < var9; var20++) {
                            char var10 = var17.charAt(var20);
                            char var11 = var10;
                            boolean var12 = false;
                            if (Character.isDigit(var11)) {
                                var18.append(var10);
                            }
                        }

                        var13.appendToConfigShareActivations(((StringBuilder) var18).toString());
                    }
                } else {
                    switch (var1) {
                        case 257:
                        case 335:
                            this.createGeneratedConfigKeys();
                            return;
                        case 259:
                            this.updateConfigShareActivations(
                                    StringsKt.dropLast(configShareActivationsText, 1));
                            return;
                        case 261:
                            this.updateConfigShareActivations("");
                            return;
                        default:
                            String var10000 = GLFW.glfwGetKeyName(var1, 0);
                            if (var10000 != null) {
                                String var2 = var10000;
                                CharSequence var3 = (CharSequence) var2;
                                boolean var4 = false;
                                int var5 = 0;

                                while (true) {
                                    if (var5 >= var3.length()) {
                                        var21 = true;
                                        break;
                                    }

                                    char var6 = var3.charAt(var5);
                                    char var7 = var6;
                                    boolean var8 = false;
                                    if (!Character.isDigit(var7)) {
                                        var21 = false;
                                        break;
                                    }

                                    var5++;
                                }

                                if (var21) {
                                    this.appendToConfigShareActivations(var2);
                                }
                            }
                    }
                }
            }
        }
    }

    private final void handleEventServerConfirmKey(int var1) {
        switch (var1) {
            case 256:
                this.closeEventServerConfirm();
                break;
            case 257:
            case 335:
                this.confirmEventServerJoin();
        }
    }

    private static final Unit synchronizeOwnedCloudConfigs$lambda$0(
            int var0, int var1, CloudConfigLibrary var2, Throwable var3) {
        MinecraftAccess.getMc()
                .execute(
                        () ->
                                ClickGuiScreen.synchronizeOwnedCloudConfigs$lambda$0$0(
                                        var0, var3, var2, var1));
        return Unit.INSTANCE;
    }

    private final void loadExistingCloudKeys(String var1, int var2) {
        String var3;
        String var10000;
        label17:
        {
            var3 = ConfigManager.INSTANCE.cloudPayloadHash(var1);
            CloudConfigOrigin var5 = ConfigManager.INSTANCE.getCloudOrigin(var1);
            if (var5 != null) {
                CloudConfigOrigin var7 = var5;
                CloudConfigOrigin var8 = var7;
                boolean var9 = false;
                CloudConfigOrigin var6 = var8.getOwned() ? var7 : null;
                if (var6 != null) {
                    var10000 = var6.getConfigId();
                    break label17;
                }
            }

            var10000 = null;
        }

        String var4 = var10000;
        CloudConfigService.INSTANCE
                .listOwned()
                .whenComplete(
                        rain$futureAdapter$loadExistingCloudKeys(
                                (Function2<List, Throwable, Unit>)
                                        (rain$loadValue, rain$loadError) ->
                                                ClickGuiScreen.loadExistingCloudKeys$lambda$1(
                                                        var2,
                                                        var1,
                                                        var3,
                                                        var4,
                                                        rain$loadValue,
                                                        rain$loadError)));
    }

    private final ClickGuiScreenPopupRect configCreateInputBounds(ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 = this.configCreateDividerBounds(var1);
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F,
                var2.getY() + var2.getHeight() + 5.0F,
                var1.getWidth() - 14.0F,
                20.0F);
    }

    private final ClickGuiScreenPopupRect configShareInfinityButtonBounds(
            ClickGuiScreenPopupRect var1, float var2) {
        ClickGuiScreenPopupRect var3 = this.configShareInputRowBounds(var1);
        ClickGuiScreenPopupRect var4 = this.configShareActivationsInputBounds(var1);
        float var5 = RangesKt.coerceIn(var2, 0.0F, 1.0F);
        float var6 = var4.getX() + var4.getWidth() + 5.0F;
        float var7 = 19.0F;
        return new ClickGuiScreenPopupRect(
                var6 + (var3.getX() - var6) * var5,
                var3.getY(),
                var7 + (var3.getWidth() - var7) * var5,
                19.0F);
    }

    public final float getWidth() {
        return 425.0F;
    }

    private final void deleteOwnedCloudConfig(String var1, String var2) {
        CloudConfigService.INSTANCE
                .revokeConfig(var2)
                .whenComplete(
                        rain$futureAdapter$deleteOwnedCloudConfig(
                                (Function2<Unit, Throwable, Unit>)
                                        (rain$futureValue, rain$futureError) ->
                                                ClickGuiScreen.deleteOwnedCloudConfig$lambda$0(
                                                        var2,
                                                        var1,
                                                        rain$futureValue,
                                                        rain$futureError)));
    }

    private final void synchronizeOwnedCloudConfigs() {
        cloudLibrarySyncRequestId++;
        int var1 = cloudLibrarySyncRequestId;
        int var2 = ConfigManager.INSTANCE.getStateVersion();
        CloudConfigService.INSTANCE
                .listLibrary()
                .whenComplete(
                        rain$futureAdapter$synchronizeOwnedCloudConfigs(
                                (Function2<CloudConfigLibrary, Throwable, Unit>)
                                        (rain$syncValue, rain$syncError) ->
                                                ClickGuiScreen
                                                        .synchronizeOwnedCloudConfigs$lambda$0(
                                                                var1,
                                                                var2,
                                                                rain$syncValue,
                                                                rain$syncError)));
    }

    private final void handleConfigShareMouseClick(float var1, float var2, int var3) {
        if (var3 == 0) {
            ClickGuiScreenPopupRect var4 = configShareModalBounds$default(this, 0.0F, 1, null);
            if (configShareCheckingExisting) {
                if (!var4.contains(var1, var2)) {
                    this.closeConfigShareModal();
                }
            } else if (!((Collection) configShareGeneratedKeys).isEmpty()) {
                if (configShareManagingExisting
                        && this.configShareMoreButtonBounds(var4).contains(var1, var2)) {
                    this.showConfigShareCreationForm();
                } else if (!configShareManagingExisting
                        || !this.revokeCloudKeyAt(var1, var2, var4)) {
                    if (this.configShareCopyButtonBounds(var4).contains(var1, var2)) {
                        this.copyGeneratedConfigKeys();
                    } else if (!var4.contains(var1, var2)) {
                        this.closeConfigShareModal();
                    }
                }
            } else {
                if (configShareInfinityButtonBounds$default(this, var4, 0.0F, 2, null)
                        .contains(var1, var2)) {
                    configShareInfiniteActivations = !configShareInfiniteActivations;
                    configShareErrorText = null;
                    configShareFocusedField = null;
                } else if (!configShareInfiniteActivations
                        && this.configShareActivationsInputBounds(var4).contains(var1, var2)) {
                    configShareFocusedField = ClickGuiScreenConfigShareField.ACTIVATIONS;
                } else if (this.configShareCreateButtonBounds(var4).contains(var1, var2)) {
                    this.createGeneratedConfigKeys();
                } else if (var4.contains(var1, var2)) {
                    configShareFocusedField = null;
                } else {
                    this.closeConfigShareModal();
                }
            }
        }
    }

    private final void submitConfigCloudSave() {
        String var1 = this.configCloudSaveValidationError();
        if (var1 != null) {
            configCreateStatusText = var1;
            logger.warn(
                    "Cloud config create click rejected before save: config='{}', reason={}",
                    StringsKt.trim((CharSequence) configCreateText).toString(),
                    var1);
        } else {
            String var2 = StringsKt.trim((CharSequence) configCreateText).toString();
            configCreateText = var2;
            if (configCloudSaveExistingMode) {
                logger.info("Retrying Cloud save for existing config '{}'", var2);
                this.saveConfigToCloud(var2);
            } else {
                Iterable var4 = (Iterable) ConfigManager.INSTANCE.getVisibleConfigs();
                boolean var5 = false;
                Iterator var6 = var4.iterator();

                Object var10000;
                while (true) {
                    if (!var6.hasNext()) {
                        var10000 = null;
                        break;
                    }

                    Object var7 = var6.next();
                    ConfigEntry var8 = (ConfigEntry) var7;
                    boolean var9 = false;
                    if (StringsKt.equals(var8.getName(), var2, true)
                            && var8.getCloudOrigin() == null) {
                        var10000 = var7;
                        break;
                    }
                }

                ConfigEntry var3 = (ConfigEntry) var10000;
                if (var3 != null) {
                    configCreateText = var3.getName();
                    logger.info(
                            "Cloud config create uses existing local config '{}'", var3.getName());
                    this.saveConfigToCloud(var3.getName());
                } else {
                    logger.info("Creating local snapshot '{}' before Cloud save", var2);
                    switch (ConfigManager.INSTANCE.create(var2)) {
                        case CREATED:
                            this.saveConfigToCloud(var2);
                            return;
                        case ALREADY_EXISTS:
                            configCreateStatusText = "Такой конфиг уже есть";
                            return;
                        case INVALID_NAME:
                            configCreateStatusText = "Неверное название";
                            return;
                        case CLOUD_SOURCE:
                            configCreateUnloadPrompt = true;
                            configCreateInputFocused = false;
                            configCreateTextSelected = false;
                            configCreateStatusText = null;
                            return;
                        case SAVE_FAILED:
                            configCreateStatusText = "Не удалось сохранить";
                            return;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
    }

    private final void submitConfigKey() {
        if (!configKeySubmitting) {
            if (!this.canSubmitConfigKey()) {
                configKeyStatusText = "Неверный формат ключа";
            } else {
                String var10000 =
                        StringsKt.trim((CharSequence) configKeyText)
                                .toString()
                                .toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
                String var1 = var10000;
                configKeyText = var1;
                configKeyInputFocused = false;
                configKeyTextSelected = false;
                configKeyStatusText = null;
                configKeySubmitting = true;
                configKeyRequestId++;
                int var2 = configKeyRequestId;
                CloudConfigService.INSTANCE
                        .redeem(var1)
                        .whenComplete(
                                rain$futureAdapter$submitConfigKey(
                                        (Function2<ReceivedCloudConfig, Throwable, Unit>)
                                                (rain$submitValue, rain$submitError) ->
                                                        ClickGuiScreen.submitConfigKey$lambda$0(
                                                                var2,
                                                                rain$submitValue,
                                                                rain$submitError)));
            }
        }
    }

    private final List<ClickGuiScreenAvatarPopupRow> avatarPopupRows() {
        return CollectionsKt.emptyList();
    }

    private final void renderConfigShareModal(float var1, float var2, float var3) {
        float var10001 = configShareModalOpen ? 1.0F : 0.0F;
        Easings var5 = Easings.INSTANCE;
        float var4 =
                RangesKt.coerceIn(
                        configShareModalAnimation.animate(
                                var10001, 220.0F, new StandardDecelerateEasingAdapter(var5)),
                        0.0F,
                        1.0F);
        if (var4 <= 0.001F) {
            if (!configShareModalOpen) {
                configShareConfigName = null;
                configShareActivationsText = "";
                configShareGeneratedKeys = CollectionsKt.emptyList();
                configShareInfiniteActivations = false;
                configShareCopiedAtMs = 0L;
                configShareSubmitting = false;
                configShareCheckingExisting = false;
                configShareErrorText = null;
                configShareManagingExisting = false;
                configShareManagedConfigId = null;
            }
        } else {
            float var22 = var1 * var4;
            boolean var6 = !((Collection) configShareGeneratedKeys).isEmpty();
            var10001 = var6 ? 1.0F : 0.0F;
            Easings var8 = Easings.INSTANCE;
            float var7 =
                    RangesKt.coerceIn(
                            configShareResultsAnimation.animate(
                                    var10001, 240.0F, new StandardDecelerateEasingAdapter(var8)),
                            0.0F,
                            1.0F);
            var10001 = !var6 && configShareInfiniteActivations ? 1.0F : 0.0F;
            var8 = Easings.INSTANCE;
            configShareInfinityProgress =
                    RangesKt.coerceIn(
                            configShareInfinityAnimation.animate(
                                    var10001, 220.0F, new StandardDecelerateEasingAdapter(var8)),
                            0.0F,
                            1.0F);
            var10001 =
                    !var6
                                    && !configShareInfiniteActivations
                                    && configShareFocusedField
                                            == ClickGuiScreenConfigShareField.ACTIVATIONS
                            ? 1.0F
                            : 0.0F;
            Easings var9 = Easings.INSTANCE;
            float var24 =
                    RangesKt.coerceIn(
                            configShareActivationsFocusAnimation.animate(
                                    var10001, 180.0F, new StandardDecelerateEasingAdapter(var9)),
                            0.0F,
                            1.0F);
            AnimationUtil var10000 = configShareModalHeightAnimation;
            var10001 = this.configShareTargetModalHeight();
            var9 = Easings.INSTANCE;
            configShareRenderedModalHeight =
                    RangesKt.coerceAtLeast(
                            var10000.animate(
                                    var10001, 240.0F, new StandardDecelerateEasingAdapter(var9)),
                            60.0F);
            float var26 = 32.0F;
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.textPipeline())
                    .color(
                            new Color(
                                    0,
                                    0,
                                    0,
                                    RangesKt.coerceIn(MathKt.roundToInt(127.5F * var22), 0, 255)))
                    .round(0.0F)
                    .draw(
                            -var26,
                            -var26,
                            MinecraftAccess.getMc().getWindow().getScaledWidth() + var26 * 2.0F,
                            MinecraftAccess.getMc().getWindow().getScaledHeight() + var26 * 2.0F);
            ClickGuiScreenPopupRect var10 =
                    this.configShareModalBounds(configShareRenderedModalHeight);
            ClickGuiScreenPopupRect var11 =
                    ClickGuiScreenPopupRect.copy$default(
                            var10, 0.0F, var10.getY() + (1.0F - var4) * 5.0F, 0.0F, 0.0F, 13, null);
            PanelGlowRenderer.draw$default(
                    PanelGlowRenderer.INSTANCE,
                    this.textPipeline(),
                    var11.getX(),
                    var11.getY(),
                    var11.getWidth(),
                    var11.getHeight(),
                    5.0F,
                    var22,
                    0.0F,
                    128,
                    null);
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.textPipeline())
                    .color(ThemeColors.INSTANCE.panel(var22))
                    .round(5.0F)
                    .draw(var11.getX(), var11.getY(), var11.getWidth(), var11.getHeight());
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(this.textPipeline())
                    .color(ThemeColors.INSTANCE.surface(0.04F * var22))
                    .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                    .round(5.0F)
                    .border(1.0F, ThemeColors.INSTANCE.title(0.08F * var22))
                    .draw(var11.getX(), var11.getY(), var11.getWidth(), var11.getHeight());
            float var12 = 8.0F;
            String var38;
            if (configShareManagingExisting && configShareErrorText != null) {
                var38 = configShareErrorText;
                Intrinsics.checkNotNull(configShareErrorText);
            } else {
                var38 = configShareManagingExisting ? "Ключи конфига" : "Создание клауд-конфига";
            }

            String var13 = var38;
            Iterable var14 = (Iterable) configShareTitleTransition.update(var13);
            boolean var15 = false;

            for (Object var17 : var14) {
                AnimatedTextLayer var18 = (AnimatedTextLayer) var17;
                boolean var19 = false;
                MsdfFont.drawCenteredText$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM().priority(INSTANCE.textPipeline()),
                        var18.getText(),
                        var11.getX() + var11.getWidth() * 0.5F,
                        var11.getY() + 7.0F - 0.4F + var18.getOffsetY(),
                        var12,
                        ThemeColors.INSTANCE.title(0.9F * var22 * var18.getAlpha()),
                        0.0F,
                        32,
                        null);
            }

            ClickGuiScreenPopupRect var27 = this.configShareDividerBounds(var11);
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.textPipeline())
                    .color(ThemeColors.INSTANCE.title(0.1F * var22))
                    .round(0.5F)
                    .draw(var27.getX(), var27.getY(), var27.getWidth(), var27.getHeight());
            var15 = var6 && configShareManagingExisting;
            float var29 = !configShareCheckingExisting && !var15 ? var22 * (1.0F - var7) : 0.0F;
            if (var29 > 0.001F) {
                this.renderConfigShareInput(
                        this.configShareActivationsInputBounds(var11),
                        configShareActivationsText,
                        "Количество активаций..",
                        configShareFocusedField == ClickGuiScreenConfigShareField.ACTIVATIONS
                                && !configShareInfiniteActivations,
                        var29 * (1.0F - configShareInfinityProgress),
                        var24,
                        1.0F - configShareInfinityProgress);
                ClickGuiScreenPopupRect var30 =
                        this.configShareInfinityButtonBounds(var11, configShareInfinityProgress);
                var10000 = configShareInfinityHoverAnimation;
                var10001 = var30.contains(var2, var3) ? 1.0F : 0.0F;
                Easings var36 = Easings.INSTANCE;
                float var32 =
                        RangesKt.coerceIn(
                                var10000.animate(
                                        var10001,
                                        170.0F,
                                        new StandardDecelerateEasingAdapter(var36)),
                                0.0F,
                                1.0F);
                this.renderConfigShareInfinityButton(
                        var30, var29, 1.0F, configShareInfinityProgress, var32);
                ClickGuiScreenPopupRect var37 = this.configShareCreateButtonBounds(var11);
                var10000 = configShareCreateHoverAnimation;
                var10001 = var37.contains(var2, var3) ? 1.0F : 0.0F;
                Easings var21 = Easings.INSTANCE;
                float var20 =
                        RangesKt.coerceIn(
                                var10000.animate(
                                        var10001,
                                        170.0F,
                                        new StandardDecelerateEasingAdapter(var21)),
                                0.0F,
                                1.0F);
                this.renderConfigShareCreateButton(var37, var29, var20);
            }

            var10001 = configShareCheckingExisting ? 1.0F : 0.0F;
            Easings var33 = Easings.INSTANCE;
            float var31 =
                    RangesKt.coerceIn(
                            configShareLoadingAnimation.animate(
                                    var10001, 190.0F, new StandardDecelerateEasingAdapter(var33)),
                            0.0F,
                            1.0F);
            if (var31 > 0.001F) {
                ClickGuiScreenPopupRect var34 = this.configShareInputRowBounds(var11);
                MsdfFont.drawCenteredText$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                        "Загрузка...",
                        var34.getX() + var34.getWidth() * 0.5F,
                        var34.getY() + (var34.getHeight() - 6.2F) * 0.46F,
                        6.2F,
                        ThemeColors.INSTANCE.value(0.72F * var22 * var31),
                        0.0F,
                        32,
                        null);
            }

            float var35 = var22 * var7;
            if (!(var35 > 0.001F) || !var6 && !configShareKeyListAnimations.hasItems()) {
                if (!var6 && configShareKeyListAnimations.hasItems()) {
                    configShareKeyListAnimations.update(
                            CollectionsKt.emptyList(),
                            ClickGuiScreen::renderConfigShareModal$lambda$1);
                }
            } else {
                this.renderGeneratedConfigKeys(var11, var35, var7, var2, var3);
            }
        }
    }

    private final void deleteReceivedCloudConfig(String var1, String var2) {
        CloudConfigService.INSTANCE
                .removeReceived(var2)
                .whenComplete(
                        rain$futureAdapter$deleteReceivedCloudConfig(
                                (Function2<Unit, Throwable, Unit>)
                                        (rain$futureValue, rain$futureError) ->
                                                ClickGuiScreen.deleteReceivedCloudConfig$lambda$0(
                                                        var2,
                                                        var1,
                                                        rain$futureValue,
                                                        rain$futureError)));
    }

    private final ClickGuiScreenPopupRect avatarBounds(MenuLayout var1) {
        SquareBounds var2 = var1.getProfileCardBounds();
        return new ClickGuiScreenPopupRect(
                var2.getX(), var2.getY(), var2.getWidth(), var2.getHeight());
    }

    public void onMouseScroll(int var1, int var2, float var3) {
        if (!avatarPopupOpen || !themeColorPicker.isOpen()) {
            super.onMouseScroll(var1, var2, var3);
            if (!closing && !configShareModalOpen && !eventServerConfirmOpen) {
                float var4 = currentScale$default(this, 0.0F, 1, null);
                int var5 = this.unscaleMouseX(var1, var4);
                int var6 = this.unscaleMouseY(var2, var4);
                if (!(categoryContentAlpha <= 0.5F)) {
                    ModuleCategory var7 = (ModuleCategory) categoryTransition.getCurrent();
                    boolean var8 = this.isConfigCategory(var7);
                    boolean var9 = this.isPointsCategory(var7);
                    boolean var10 = this.isFriendsCategory(var7);
                    boolean var11 = this.isEventsCategory(var7);
                    MenuScrollBarRendererState var12 = scrollBarState;
                    float var13 = var5;
                    float var14 = var6;
                    if (var8) {
                        if (var12 != null && var12.contains(var13, var14)) {
                            configsCategoryComponent.scrollWheel(var3);
                        } else {
                            configsCategoryComponent.onMouseScroll(var5, var6, var3);
                        }
                    } else if (var9) {
                        if (var12 != null && var12.contains(var13, var14)) {
                            pointsCategoryComponent.scrollWheel(var3);
                        } else {
                            pointsCategoryComponent.onMouseScroll(var5, var6, var3);
                        }
                    } else if (var10) {
                        if (var12 != null && var12.contains(var13, var14)) {
                            friendsCategoryComponent.scrollWheel(var3);
                        } else {
                            friendsCategoryComponent.onMouseScroll(var5, var6, var3);
                        }
                    } else if (var11) {
                        if (var12 != null && var12.contains(var13, var14)) {
                            eventsCategoryComponent.scrollWheel(var3);
                        } else {
                            eventsCategoryComponent.onMouseScroll(var5, var6, var3);
                        }
                    } else if (var7 != null) {
                        ModuleCategory var15 = var7;
                        boolean var16 = false;
                        AvatarCategoryComponent var10000 =
                                (AvatarCategoryComponent) categoryComponents.get(var15);
                        if (var10000 != null) {
                            AvatarCategoryComponent var17 = var10000;
                            if (var12 != null && var12.contains(var13, var14)) {
                                var17.scrollWheel(var3);
                            } else {
                                var17.onMouseScroll(var5, var6, var3);
                            }
                        }
                    }
                }
            }
        }
    }

    private final void placeAvatarPopupThemePicker(
            ClickGuiScreenPopupRect var1, ClickGuiScreenAvatarPopupMetrics var2) {
        ClickGuiScreenPopupRect var3 = this.avatarPopupSettingBounds(var1, var2, 4);
        themeColorPicker.place(
                var1.getX(), var3.getY(), var1.getWidth(), var3.getHeight(), var2.getScale());
    }

    private static final void submitConfigKey$lambda$1(Function2 var0, Object var1, Object var2) {
        var0.invoke(var1, var2);
    }

    private static final void revokeCloudKeyAt$lambda$2(Function2 var0, Object var1, Object var2) {
        var0.invoke(var1, var2);
    }

    private final boolean isAllowedConfigCreateChar(char var1) {
        return var1 >= ' '
                && !KotlinDefaults.contains$default(
                        (CharSequence) "\\/:*?\"<>|", var1, false, 2, null);
    }

    private final boolean isAllowedConfigKeyChar(char var1) {
        return Character.isLetterOrDigit(var1) || var1 == '-';
    }

    private final ClickGuiScreenPopupRect configShareMoreButtonBounds(
            ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 = this.configShareCopyButtonBounds(var1);
        return new ClickGuiScreenPopupRect(
                var2.getX() + var2.getWidth() + 5.0F,
                var2.getY(),
                var2.getWidth(),
                var2.getHeight());
    }

    private final ClickGuiScreenPopupRect avatarPopupThemeActionBounds(
            ClickGuiScreenPopupRect var1, ClickGuiScreenAvatarPopupMetrics var2) {
        return new ClickGuiScreenPopupRect(
                var1.getX() + var1.getWidth() - var2.scaled(61.0F),
                var1.getY(),
                var2.scaled(61.0F),
                var1.getHeight());
    }

    private final ClickGuiScreenPopupRect avatarPopupGuiBackgroundBounds(
            ClickGuiScreenPopupRect var1, ClickGuiScreenAvatarPopupMetrics var2) {
        return this.avatarPopupSettingBounds(var1, var2, 6);
    }

    private static final void createGeneratedConfigKeys$lambda$2$0(
            int var0, String var1, Throwable var2, OwnedCloudConfig var3) {
        if (var0 == configShareRequestId
                && configShareModalOpen
                && Intrinsics.areEqual(configShareConfigName, var1)) {
            configShareSubmitting = false;
            if (var2 != null) {
                configShareErrorText = INSTANCE.cloudErrorText(var2);
            } else {
                ConfigManager var10000 = ConfigManager.INSTANCE;
                String var10002 = var3.getId();
                String var10003 = var3.getOwnerName();
                String var10004 = var3.getContentHash();
                int var10005 = var3.getRevision();
                String var10006 = var3.getName();
                Iterable var4 = (Iterable) var3.getKeys();
                ClickGuiScreen var5 = INSTANCE;
                String var20 = var10006;
                int var19 = var10005;
                String var18 = var10004;
                String var17 = var10003;
                String var16 = var10002;
                String var15 = var1;
                ConfigManager var14 = var10000;
                boolean var6 = false;
                boolean var39;
                if (var4 instanceof Collection && ((Collection) var4).isEmpty()) {
                    var39 = false;
                } else {
                    Iterator var7 = var4.iterator();

                    while (true) {
                        if (!var7.hasNext()) {
                            var39 = false;
                            break;
                        }

                        Object var8 = var7.next();
                        CloudShareKey var9 = (CloudShareKey) var8;
                        boolean var10 = false;
                        if (var5.isUsableCloudKey(var9)) {
                            var39 = true;
                            break;
                        }
                    }
                }

                boolean var21 = var39;
                if (!var14.markOwnedCloudConfig(var15, var16, var17, var18, var19, var20, var21)) {
                    configShareErrorText = "Не удалось сохранить конфиг";
                } else {
                    ConfigManager.INSTANCE.refreshVisibleConfigsNow();
                    var4 = (Iterable) var3.getKeys();
                    var5 = INSTANCE;
                    var6 = false;
                    Iterable var28 = var4;
                    Collection var30 = (Collection) (new ArrayList());
                    boolean var32 = false;

                    for (Object var11 : var28) {
                        CloudShareKey var12 = (CloudShareKey) var11;
                        boolean var13 = false;
                        if (var5.isUsableCloudKey(var12)) {
                            var30.add(var11);
                        }
                    }

                    var4 = (Iterable & List) var30;
                    boolean var25 = false;
                    Iterable var27 = var4;
                    Collection var29 =
                            (Collection)
                                    (new ArrayList(
                                            CollectionsKt.collectionSizeOrDefault(var4, 10)));
                    boolean var31 = false;

                    for (Object var35 : var27) {
                        CloudShareKey var36 = (CloudShareKey) var35;
                        Collection var38 = var29;
                        boolean var37 = false;
                        var38.add(
                                new ClickGuiScreenGeneratedConfigKey(
                                        var36.getKey(),
                                        var36.getMaxActivations(),
                                        var36.getRemainingActivations(),
                                        var36.getId()));
                    }

                    configShareGeneratedKeys = (List<ClickGuiScreenGeneratedConfigKey>) var29;
                    configShareManagingExisting = false;
                    configShareManagedConfigId = var3.getId();
                    AnimationUtil.animate$default(
                            configShareResultsAnimation, 0.0F, 0.0F, null, 4, null);
                    AnimationUtil.animate$default(
                            configShareCopyFeedbackAnimation, 0.0F, 0.0F, null, 4, null);
                }
            }
        }
    }

    private final void appendConfigKey(String var1) {
        if (((CharSequence) var1).length() != 0) {
            configKeyStatusText = null;
            if (configKeyTextSelected) {
                configKeyText = "";
                configKeyTextSelected = false;
            }

            if (configKeyText.length() < 26) {
                String var2 = var1;
                String var12 = configKeyText;
                boolean var3 = false;
                CharSequence var4 = (CharSequence) var2;
                var var5 = (StringBuilder & Appendable) (new StringBuilder());
                boolean var6 = false;
                int var7 = 0;

                for (int var8 = var4.length(); var7 < var8; var7++) {
                    char var9 = var4.charAt(var7);
                    char var10 = var9;
                    boolean var11 = false;
                    if (this.isAllowedConfigKeyChar(var10)) {
                        var5.append(var9);
                    }
                }

                configKeyText = StringsKt.take(var12 + ((StringBuilder) var5).toString(), 26);
            }
        }
    }

    private final ClickGuiScreenPopupRect configShareRevokeButtonBounds(
            ClickGuiScreenPopupRect var1) {
        return new ClickGuiScreenPopupRect(
                var1.getX() + var1.getWidth() - 11.0F, var1.getY(), 11.0F, var1.getHeight());
    }

    public void onMouseClick(int var1, int var2, int var3) {
        super.onMouseClick(var1, var2, var3);
        if (!closing) {
            if (eventServerConfirmOpen) {
                this.handleEventServerConfirmMouseClick(var1, var2, var3);
            } else if (configShareModalOpen) {
                this.handleConfigShareMouseClick(var1, var2, var3);
            } else {
                float var4 = currentScale$default(this, 0.0F, 1, null);
                int var5 = this.unscaleMouseX(var1, var4);
                int var6 = this.unscaleMouseY(var2, var4);
                CategoryComponent var10000 =
                        (CategoryComponent) CollectionsKt.firstOrNull(components);
                float var7 = var10000 != null ? var10000.getPadding() : uiPadding;
                ModuleCategory var8 = (ModuleCategory) categoryTransition.getCurrent();
                boolean var9 = this.isConfigCategory(var8);
                boolean var10 = var9 && configsCategoryComponent.isCloudPage();
                boolean var11 = this.isPointsCategory(var8);
                boolean var12 = this.isFriendsCategory(var8);
                boolean var13 = this.isEventsCategory(var8);
                MenuLayout var14 =
                        new MenuLayout(
                                this.getX(),
                                this.getY(),
                                this.getWidth(),
                                this.getHeight(),
                                this.getPanelWidth(),
                                uiPadding,
                                topBarHeight,
                                var7,
                                components.size(),
                                var9,
                                var11,
                                var10);
                float var15 = var5;
                float var16 = var6;
                boolean var17 = var14.isInsideTopBarSearchInput(var15, var16);
                boolean var18 = var9 && var14.isInsideTopBarConfigCreateAction(var15, var16);
                boolean var19 = var9 && var10 && var14.isInsideTopBarConfigAuxAction(var15, var16);
                boolean var20 = var9 && !var10 && var14.isInsideTopBarFolderAction(var15, var16);
                if (avatarPopupOpen) {
                    ClickGuiScreenAvatarPopupMetrics var21 = this.avatarPopupMetrics(var4);
                    ClickGuiScreenPopupRect var22 = this.avatarPopupBounds(var14, var4, var21);
                    this.placeAvatarPopupThemePicker(var22, var21);
                    if (themeColorPicker.contains(var1, var2)) {
                        themeColorPicker.click(var1, var2, var3);
                        return;
                    }

                    ClickGuiScreenPopupRect var23 = this.avatarPopupSettingBounds(var22, var21, 4);
                    if (var3 == 0
                            && this.avatarPopupThemeActionBounds(var23, var21)
                                    .contains(var1, var2)) {
                        this.clearAvatarPopupBindCapture();
                        themeColorPicker.toggle();
                        return;
                    }

                    if (themeColorPicker.isOpen()) {
                        themeColorPicker.close();
                        return;
                    }
                }

                if (var3 == 0) {
                    if (this.avatarBounds(var14).contains(var15, var16)) {
                        closeConfigKeyPopup$default(this, false, 1, null);
                        closeConfigCreatePopup$default(this, false, 1, null);
                        this.setAvatarPopupOpen(!avatarPopupOpen);
                        avatarPopupGlowLevelComponent.cancelDragging();
                        if (avatarPopupOpen) {
                            avatarPopupSocialsSetting.set(RainUserDirectory.INSTANCE.isEnabled());
                            ((BooleanSetting) avatarPopupGuiBackgroundComponent.getSetting())
                                    .set(ClickGuiSettings.INSTANCE.renderGuiBackground());
                            ((SliderSetting) avatarPopupGuiScaleComponent.getSetting())
                                    .setClamped(ClickGuiSettings.INSTANCE.scalePercent());
                            ((SliderSetting) avatarPopupHudScaleComponent.getSetting())
                                    .setClamped(ClickGuiSettings.INSTANCE.hudScalePercent());
                        }

                        this.clearAvatarPopupBindCapture();
                        searchFocused = false;
                        topBarTextSelected = false;
                        this.clearCategoryInputFocus();
                        return;
                    }

                    if (avatarPopupOpen) {
                        ClickGuiScreenAvatarPopupMetrics var32 = this.avatarPopupMetrics(var4);
                        ClickGuiScreenPopupRect var36 = this.avatarPopupBounds(var14, var4, var32);
                        if (this.avatarPopupCloseBounds(var36, var32).contains(var1, var2)) {
                            this.setAvatarPopupOpen(false);
                            this.clearAvatarPopupBindCapture();
                            return;
                        }

                        int var39 = this.unscaleMouseX(var1, var32.getScale());
                        int var24 = this.unscaleMouseY(var2, var32.getScale());
                        Iterable var25 = (Iterable) var32.getSettingIndices();
                        boolean var26 = false;

                        for (Object var28 : var25) {
                            int var29 = ((Number) var28).intValue();
                            boolean var30 = false;
                            ClickGuiScreenPopupRect var31 =
                                    INSTANCE.avatarPopupSettingBounds(var36, var32, var29);
                            if (var31.contains(var1, var2)) {
                                switch (var29) {
                                    case 0:
                                        INSTANCE.configureAvatarPopupComponent(
                                                (ModuleSettingComponent<?>)
                                                        avatarPopupGuiScaleComponent,
                                                var31,
                                                var32);
                                        avatarPopupGuiScaleComponent.onMouseClick(var39, var24, 0);
                                        return;
                                    case 1:
                                        INSTANCE.configureAvatarPopupComponent(
                                                (ModuleSettingComponent<?>)
                                                        avatarPopupHudScaleComponent,
                                                var31,
                                                var32);
                                        avatarPopupHudScaleComponent.onMouseClick(var39, var24, 0);
                                        return;
                                    case 3:
                                        INSTANCE.configureAvatarPopupComponent(
                                                (ModuleSettingComponent<?>)
                                                        avatarPopupEmoteBindComponent,
                                                var31,
                                                var32);
                                        avatarPopupEmoteBindComponent.onMouseClick(var39, var24, 0);
                                        avatarPopupBindCapture =
                                                avatarPopupEmoteBindComponent.isListening()
                                                        ? ClickGuiScreenAvatarPopupBindTarget
                                                                .EMOTE_WHEEL
                                                        : null;
                                        return;
                                    case 2:
                                        INSTANCE.configureAvatarPopupComponent(
                                                (ModuleSettingComponent<?>)
                                                        avatarPopupOpenGuiBindComponent,
                                                var31,
                                                var32);
                                        avatarPopupOpenGuiBindComponent.onMouseClick(
                                                var39, var24, 0);
                                        avatarPopupBindCapture =
                                                avatarPopupOpenGuiBindComponent.isListening()
                                                        ? ClickGuiScreenAvatarPopupBindTarget
                                                                .OPEN_GUI
                                                        : null;
                                        return;
                                    case 7:
                                        INSTANCE.configureAvatarPopupComponent(
                                                (ModuleSettingComponent<?>)
                                                        avatarPopupGlowComponent,
                                                var31,
                                                var32);
                                        avatarPopupGlowComponent.onMouseClick(var39, var24, 0);
                                        avatarPopupGlowLevelComponent.cancelDragging();
                                        return;
                                    case 8:
                                        if (ClickGuiSettings.INSTANCE
                                                        .getGlowLevelSetting()
                                                        .isVisible()
                                                && !(var32.getGlowLevelProgress() < 0.95F)) {
                                            INSTANCE.configureAvatarPopupComponent(
                                                    (ModuleSettingComponent<?>)
                                                            avatarPopupGlowLevelComponent,
                                                    var31,
                                                    var32);
                                            avatarPopupGlowLevelComponent.onMouseClick(
                                                    var39, var24, 0);
                                            return;
                                        }

                                        return;
                                    case 6:
                                        INSTANCE.configureAvatarPopupComponent(
                                                (ModuleSettingComponent<?>)
                                                        avatarPopupGuiBackgroundComponent,
                                                var31,
                                                var32);
                                        avatarPopupGuiBackgroundComponent.onMouseClick(
                                                var39, var24, 0);
                                        return;
                                    case 9:
                                        INSTANCE.configureAvatarPopupComponent(
                                                (ModuleSettingComponent<?>)
                                                        avatarPopupSocialsComponent,
                                                var31,
                                                var32);
                                        avatarPopupSocialsComponent.onMouseClick(var39, var24, 0);
                                        return;
                                    case 10:
                                        if (INSTANCE.avatarPopupInfoActionBounds(var36, var32)
                                                .contains(var1, var2)) {
                                            INSTANCE.openRainVisualsSite();
                                        }

                                        return;
                                    case 5:
                                        INSTANCE.configureAvatarPopupComponent(
                                                (ModuleSettingComponent<?>)
                                                        avatarPopupTransparencyComponent,
                                                var31,
                                                var32);
                                        avatarPopupTransparencyComponent.onMouseClick(
                                                var39, var24, 0);
                                        return;
                                    case 4:
                                    default:
                                        break;
                                }
                            }
                        }

                        if (var36.contains(var1, var2)) {
                            return;
                        }

                        this.clearAvatarPopupBindCapture();
                        this.setAvatarPopupOpen(false);
                    }

                    if (var18) {
                        if (var10) {
                            this.openConfigCloudSavePopup();
                            searchFocused = false;
                            topBarTextSelected = false;
                            this.clearCategoryInputFocus();
                            return;
                        }

                        if (configCreatePopupOpen) {
                            closeConfigCreatePopup$default(this, false, 1, null);
                        } else {
                            configCreatePopupOpen = true;
                            configCreateCloudSaveMode = false;
                            configCloudSaveExistingMode = false;
                            configCreateUnloadPrompt =
                                    !ConfigManager.INSTANCE.canCreateFromCurrent();
                            configCreateInputFocused = false;
                            configCreateTextSelected = false;
                            configCreateStatusText = null;
                        }

                        closeConfigKeyPopup$default(this, false, 1, null);
                        searchFocused = false;
                        topBarTextSelected = false;
                        this.clearCategoryInputFocus();
                        return;
                    }

                    if (var19) {
                        closeConfigCreatePopup$default(this, false, 1, null);
                        if (configKeyPopupOpen) {
                            closeConfigKeyPopup$default(this, false, 1, null);
                        } else {
                            configKeyPopupOpen = true;
                            configKeySubmitting = false;
                        }

                        configKeyInputFocused = false;
                        configKeyTextSelected = false;
                        configKeyStatusText = null;
                        searchFocused = false;
                        topBarTextSelected = false;
                        this.clearCategoryInputFocus();
                        return;
                    }

                    if (var9 && configCreatePopupOpen) {
                        ClickGuiScreenPopupRect var33 = this.configCreatePopupBounds(var14);
                        if (var33.contains(var15, var16)) {
                            if (!configCreateUnloadPrompt
                                    && !configCloudSaveExistingMode
                                    && this.configCreateInputBounds(var33).contains(var15, var16)) {
                                configCreateInputFocused = true;
                                configCreateTextSelected = false;
                                configCreateStatusText = null;
                            } else if (this.configCreateConfirmButtonBounds(var33)
                                    .contains(var15, var16)) {
                                if (configCreateUnloadPrompt) {
                                    this.submitCloudConfigUnload();
                                } else if (configCreateCloudSaveMode) {
                                    this.submitConfigCloudSave();
                                } else {
                                    this.submitConfigCreate();
                                }
                            } else if (this.configCreateCancelButtonBounds(var33)
                                    .contains(var15, var16)) {
                                this.closeConfigCreatePopup(true);
                            } else {
                                configCreateInputFocused = false;
                                configCreateTextSelected = false;
                            }

                            return;
                        }

                        closeConfigCreatePopup$default(this, false, 1, null);
                    }

                    if (var9 && configKeyPopupOpen) {
                        ClickGuiScreenPopupRect var34 = this.configKeyPopupBounds(var14);
                        if (var34.contains(var15, var16)) {
                            if (this.configKeyInputBounds(var34).contains(var15, var16)) {
                                configKeyInputFocused = true;
                                configKeyTextSelected = false;
                            } else if (this.configKeyUploadButtonBounds(var34)
                                    .contains(var15, var16)) {
                                this.submitConfigKey();
                            } else if (this.configKeyCancelButtonBounds(var34)
                                    .contains(var15, var16)) {
                                this.closeConfigKeyPopup(true);
                            } else {
                                configKeyInputFocused = false;
                                configKeyTextSelected = false;
                            }

                            return;
                        }

                        closeConfigKeyPopup$default(this, false, 1, null);
                    }

                    if (var20) {
                        closeConfigKeyPopup$default(this, false, 1, null);
                        closeConfigCreatePopup$default(this, false, 1, null);
                        searchFocused = false;
                        topBarTextSelected = false;
                        this.clearCategoryInputFocus();
                        this.openConfigFolder();
                        return;
                    }

                    searchFocused = var17;
                    topBarTextSelected = false;
                    if (var17) {
                        this.clearCategoryInputFocus();
                        return;
                    }
                }

                if (!pagesComponent.mouseClicked(var5, var6, pageState)) {
                    for (ModuleCategory var40 :
                            (List<ModuleCategory>)
                                    PanelPageState.visibleCategories$default(
                                            pageState, null, 1, null)) {
                        Iterable var50 = (Iterable) components;
                        boolean var53 = false;
                        Iterator var56 = var50.iterator();

                        while (true) {
                            if (!var56.hasNext()) {
                                var10000 = null;
                                break;
                            }

                            Object var58 = var56.next();
                            CategoryComponent var60 = (CategoryComponent) var58;
                            boolean var61 = false;
                            if (Intrinsics.areEqual(var60.getCategory(), var40)) {
                                var10000 = (CategoryComponent) var58;
                                break;
                            }
                        }

                        var10000 = var10000;
                        if (var10000 != null) {
                            CategoryComponent var43 = var10000;
                            if (!(var43.getAlpha() <= 0.05F)) {
                                ClickGuiScreenCategoryDropdownState var64 =
                                        (ClickGuiScreenCategoryDropdownState)
                                                categoryDropdownStates.get(var40);
                                SquareBounds var47 = var64 != null ? var64.getClip() : null;
                                if ((var47 == null
                                                || !(var6 < var47.getY())
                                                        && !(var6
                                                                >= var47.getY()
                                                                        + var47.getHeight()))
                                        && var5 >= var43.getX()
                                        && var5 <= var43.getX() + var43.getWidth()
                                        && var6 >= var43.getY()
                                        && var6 <= var43.getY() + var43.getHeight()) {
                                    this.selectCategory(var43.getCategory());
                                    return;
                                }
                            }
                        }
                    }

                    if (var3 == 0 && categoryContentAlpha > 0.5F) {
                        MenuScrollBarRendererState var38 = scrollBarState;
                        AvatarCategoryComponent var65;
                        if (var8 != null) {
                            ModuleCategory var44 = var8;
                            Map var48 = categoryComponents;
                            ModuleCategory var51 = var44;
                            boolean var54 = false;
                            var65 = (AvatarCategoryComponent) var48.get(var51);
                        } else {
                            var65 = null;
                        }

                        AvatarCategoryComponent var41 = var65;
                        ConfigCategoryComponent var45 = var9 ? configsCategoryComponent : null;
                        WaypointCategoryComponent var49 = var11 ? pointsCategoryComponent : null;
                        FriendsCategoryComponent var52 = var12 ? friendsCategoryComponent : null;
                        EventCategoryComponent var55 = var13 ? eventsCategoryComponent : null;
                        if (var38 != null
                                && (var41 != null
                                        || var45 != null
                                        || var49 != null
                                        || var52 != null
                                        || var55 != null)
                                && var38.contains(var15, var16)) {
                            if (var38.getCanScroll()) {
                                float var57 =
                                        RangesKt.coerceAtLeast(
                                                var38.getTrackHeight() - var38.getThumbHeight(),
                                                0.0F);
                                if (var57 > 0.0F) {
                                    if (var38.thumbContains(var15, var16)) {
                                        draggingScrollBar = true;
                                        scrollBarGrabOffset =
                                                RangesKt.coerceIn(
                                                        var16 - var38.getThumbY(),
                                                        0.0F,
                                                        var38.getThumbHeight());
                                    } else {
                                        float var59 =
                                                RangesKt.coerceIn(
                                                        var16
                                                                - var38.getTrackY()
                                                                - var38.getThumbHeight() * 0.5F,
                                                        0.0F,
                                                        var57);
                                        if (var45 != null) {
                                            var45.setScrollProgress(var59 / var57, true);
                                            Unit rainScrollUnit0 = Unit.INSTANCE;
                                        } else if (var49 != null) {
                                            var49.setScrollProgress(var59 / var57, true);
                                            Unit rainScrollUnit1 = Unit.INSTANCE;
                                        } else if (var52 != null) {
                                            var52.setScrollProgress(var59 / var57, true);
                                            Unit rainScrollUnit2 = Unit.INSTANCE;
                                        } else if (var55 != null) {
                                            var55.setScrollProgress(var59 / var57, true);
                                            Unit rainScrollUnit3 = Unit.INSTANCE;
                                        } else if (var41 != null) {
                                            var41.setScrollProgress(var59 / var57, true);
                                            Unit rainScrollUnit4 = Unit.INSTANCE;
                                        } else {
                                            Object var69 = null;
                                        }

                                        draggingScrollBar = true;
                                        scrollBarGrabOffset = var38.getThumbHeight() * 0.5F;
                                    }
                                }
                            }

                            return;
                        }
                    }

                    if (!(categoryContentAlpha <= 0.5F)) {
                        if (var9) {
                            configsCategoryComponent.onMouseClick(var5, var6, var3);
                            Unit rainClickUnit0 = Unit.INSTANCE;
                        } else if (var11) {
                            pointsCategoryComponent.onMouseClick(var5, var6, var3);
                            Unit rainClickUnit1 = Unit.INSTANCE;
                        } else if (var12) {
                            friendsCategoryComponent.onMouseClick(var5, var6, var3);
                            Unit rainClickUnit2 = Unit.INSTANCE;
                        } else if (var13) {
                            eventsCategoryComponent.onMouseClick(var5, var6, var3);
                            Unit rainClickUnit3 = Unit.INSTANCE;
                        } else if (var8 != null) {
                            ModuleCategory var42 = var8;
                            boolean var46 = false;
                            AvatarCategoryComponent var66 =
                                    (AvatarCategoryComponent) categoryComponents.get(var42);
                            if (var66 != null) {
                                var66.onMouseClick(var5, var6, var3);
                                Unit rainClickUnit4 = Unit.INSTANCE;
                            } else {
                                Object var67 = null;
                            }
                        } else {
                            Object var68 = null;
                        }
                    }
                }
            }
        }
    }

    private static final void loadExistingCloudKeys$lambda$2(
            Function2 var0, Object var1, Object var2) {
        var0.invoke(var1, var2);
    }

    private final boolean isPointsCategory(ModuleCategory var1) {
        return Intrinsics.areEqual(var1, ModuleCategories.getPOINTS());
    }

    private static final void synchronizeOwnedCloudConfigs$lambda$0$0(
            int var0, Throwable var1, CloudConfigLibrary var2, int var3) {
        if (var0 == cloudLibrarySyncRequestId) {
            if (var1 != null) {
                Throwable var29 = INSTANCE.unwrapAsyncError(var1);
                Logger var82 = logger;
                Object[] var31 = new Object[] {var29.getClass().getSimpleName(), null, null};
                String var84 = var29.getMessage();
                if (var84 == null) {
                    var84 = "no message";
                }

                var31[1] = var84;
                var31[2] = var29;
                var82.error("Cloud library synchronization failed: {}: {}", var31);
            } else {
                Iterable var5 = (Iterable) var2.getOwned();
                boolean var6 = false;
                Iterable var7 = var5;
                Collection var8 = (Collection) (new ArrayList());
                boolean var9 = false;

                for (Object var11 : var7) {
                    OwnedCloudConfig var12 = (OwnedCloudConfig) var11;
                    boolean var13 = false;
                    if (!var12.getRevoked()) {
                        var8.add(var11);
                    }
                }

                List var4 = (List) var8;
                Iterable var32 = (Iterable) var4;
                var var34 = (HashSet & Collection) (new HashSet());
                boolean var40 = false;

                for (Object var52 : var32) {
                    OwnedCloudConfig var58 = (OwnedCloudConfig) var52;
                    Collection var28 = var34;
                    boolean var64 = false;
                    var28.add(var58.getId());
                }

                HashSet var30 = (HashSet) var34;
                var7 = (Iterable) var2.getReceived();
                var8 = (HashSet & Collection) (new HashSet());
                var9 = false;

                for (Object var59 : var7) {
                    ReceivedCloudConfig var65 = (ReceivedCloudConfig) var59;
                    Collection var77 = var8;
                    boolean var70 = false;
                    var77.add(var65.getConfigId());
                }

                HashSet var33 = (HashSet) var8;
                if (ConfigManager.INSTANCE.getStateVersion() == var3) {
                    var7 = (Iterable) ConfigManager.INSTANCE.getVisibleConfigs();
                    boolean var42 = false;
                    Iterable var48 = var7;
                    Collection var54 = (Collection) (new ArrayList());
                    boolean var60 = false;

                    for (Object var71 : var48) {
                        ConfigEntry var14 = (ConfigEntry) var71;
                        boolean var15 = false;
                        CloudConfigOrigin var10000 = var14.getCloudOrigin();
                        boolean var78;
                        if (var10000 == null) {
                            var78 = false;
                        } else {
                            CloudConfigOrigin var16 = var10000;
                            var78 =
                                    var16.getOwned()
                                            ? !var30.contains(var16.getConfigId())
                                            : (var16.getAccountSynced()
                                                            && var2.getReceivedSupported()
                                                    ? !var33.contains(var16.getConfigId())
                                                    : false);
                        }

                        if (var78) {
                            var54.add(var71);
                        }
                    }

                    var7 = (Iterable & List) var54;
                    boolean var43 = false;

                    for (Object var55 : var7) {
                        ConfigEntry var61 = (ConfigEntry) var55;
                        boolean var67 = false;
                        Logger var79 = logger;
                        CloudConfigOrigin var10003 = var61.getCloudOrigin();
                        var79.info(
                                "Removing stale Cloud config '{}': server no longer has configId={}",
                                var61.getName(),
                                var10003 != null ? var10003.getConfigId() : null);
                        ConfigManager.INSTANCE.remove(var61.getName());
                    }
                } else {
                    logger.debug(
                            "Skipping stale Cloud cleanup because local config state changed during synchronization");
                }

                var7 = (Iterable) var4;
                boolean var44 = false;

                for (Object var56 : var7) {
                    OwnedCloudConfig var62 = (OwnedCloudConfig) var56;
                    boolean var68 = false;
                    ConfigManager var80 = ConfigManager.INSTANCE;
                    String var10001 = var62.getName();
                    String var10002 = var62.getOwnerName();
                    String var83 = var62.getId();
                    String var10004 = var62.getContentHash();
                    int var10005 = var62.getRevision();
                    Iterable var72 = (Iterable) var62.getKeys();
                    ClickGuiScreen var74 = INSTANCE;
                    int var75 = var10005;
                    String var76 = var10004;
                    String var17 = var83;
                    String var18 = var10002;
                    String var19 = var10001;
                    ConfigManager var20 = var80;
                    boolean var21 = false;
                    boolean var81;
                    if (var72 instanceof Collection && ((Collection) var72).isEmpty()) {
                        var81 = false;
                    } else {
                        Iterator var22 = var72.iterator();

                        while (true) {
                            if (!var22.hasNext()) {
                                var81 = false;
                                break;
                            }

                            Object var23 = var22.next();
                            CloudShareKey var24 = (CloudShareKey) var23;
                            boolean var25 = false;
                            if (var74.isUsableCloudKey(var24)) {
                                var81 = true;
                                break;
                            }
                        }
                    }

                    boolean var26 = var81;
                    String var27 =
                            var20.syncOwnedCloudConfig(
                                    var19, var18, var17, var76, var75, var26, var62.getPayload());
                    if (var27 == null) {
                        logger.error(
                                "Owned Cloud config synchronization failed: configId={}, name='{}'",
                                var62.getId(),
                                var62.getName());
                    }
                }

                var7 = (Iterable) var2.getReceived();
                boolean var45 = false;

                for (Object var57 : var7) {
                    ReceivedCloudConfig var63 = (ReceivedCloudConfig) var57;
                    boolean var69 = false;
                    String var73 =
                            ConfigManager.INSTANCE.syncReceivedCloudConfig(
                                    var63.getName(),
                                    var63.getOwnerName(),
                                    var63.getConfigId(),
                                    var63.getContentHash(),
                                    var63.getPayload());
                    if (var73 == null) {
                        logger.error(
                                "Received Cloud config synchronization failed: configId={}, name='{}'",
                                var63.getConfigId(),
                                var63.getName());
                    }
                }

                ConfigManager.INSTANCE.refreshVisibleConfigsNow();
            }
        }
    }

    private final ClickGuiScreenPopupRect avatarPopupInfoActionBounds(
            ClickGuiScreenPopupRect var1, ClickGuiScreenAvatarPopupMetrics var2) {
        return this.avatarPopupSettingBounds(var1, var2, 10);
    }

    private final ClickGuiScreenPopupRect avatarPopupCloseBounds(
            ClickGuiScreenPopupRect var1, ClickGuiScreenAvatarPopupMetrics var2) {
        float var3 = var2.scaled(5.5F);
        float var4 = var2.scaled(29.0F);
        float var5 = var1.getX() + var3;
        float var6 = var1.getY() + var3;
        float var7 = var1.getWidth() - var3 * 2.0F;
        float var8 = var2.scaled(12.5F);
        return new ClickGuiScreenPopupRect(
                var5 + var7 - var8 - var2.scaled(6.0F), var6 + (var4 - var8) * 0.5F, var8, var8);
    }

    private final float currentScale(float var1) {
        float var2 =
                MenuMetrics.fitMenuScale(
                        ClickGuiSettings.INSTANCE.scale(),
                        MinecraftAccess.getMc().getWindow().getScaledWidth(),
                        MinecraftAccess.getMc().getWindow().getScaledHeight(),
                        this.getWidth(),
                        this.getHeight());
        float var3 = 0.92F + 0.07999998F * var1;
        return RangesKt.coerceAtLeast(var2 * var3, 0.01F);
    }

    private final ClickGuiScreenPopupRect configCreateConfirmButtonBounds(
            ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 = this.configCreateInputBounds(var1);
        float var3 = var1.getWidth() - 14.0F;
        float var4 = (var3 - 5.0F) * 0.5F;
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F, var2.getY() + var2.getHeight() + 5.0F, var4, 17.0F);
    }

    private final String cloudErrorText(Throwable var1) {
        Throwable var2 = this.unwrapAsyncError(var1);
        CloudConfigException var3 =
                var2 instanceof CloudConfigException ? (CloudConfigException) var2 : null;
        if (var3 == null) {
            String var15 = var2.getClass().getSimpleName();
            String var10001 = var2.getMessage();
            if (var10001 == null) {
                var10001 = "без описания";
            }

            return var15 + ": " + var10001;
        } else {
            String var10000;
            label92:
            {
                String var5 = var3.getCode();
                switch (var5.hashCode()) {
                    case -2047910192:
                        if (var5.equals("invalid_cloud_identity")) {
                            var10000 = "Не удалось подтвердить аккаунт Cloud";
                            break label92;
                        }
                        break;
                    case -1745575786:
                        if (var5.equals("rate_limit_exceeded")) {
                            var10000 = "Слишком много запросов, попробуйте через минуту";
                            break label92;
                        }
                        break;
                    case -1326222873:
                        if (var5.equals("imported_cloud_config")) {
                            var10000 = "Полученный чужой конфиг нельзя публиковать повторно";
                            break label92;
                        }
                        break;
                    case -1054914010:
                        if (var5.equals("own_key")) {
                            var10000 = "Данный конфиг уже есть";
                            break label92;
                        }
                        break;
                    case -926334392:
                        if (var5.equals("cloud_config_limit")) {
                            var10000 = "Лимит аккаунта: максимум 10 Cloud-конфигов";
                            break label92;
                        }
                        break;
                    case -909530989:
                        if (var5.equals("cloud_config_name_conflict")) {
                            var10000 = "Cloud-конфиг с таким названием уже существует";
                            break label92;
                        }
                        break;
                    case -807181357:
                        if (var5.equals("config_too_large")) {
                            var10000 = "Конфиг слишком большой для Cloud";
                            break label92;
                        }
                        break;
                    case -434428962:
                        if (var5.equals("invalid_local_config")) {
                            var10000 = "Локальный конфиг повреждён или отсутствует";
                            break label92;
                        }
                        break;
                    case 460212909:
                        if (var5.equals("cloud_library_limit")) {
                            var10000 = "Библиотека полученных конфигов заполнена";
                            break label92;
                        }
                        break;
                    case 506202997:
                        if (var5.equals("invalid_server_response")) {
                            var10000 = "Сервер вернул повреждённый ответ";
                            break label92;
                        }
                        break;
                    case 620910836:
                        if (var5.equals("unauthorized")) {
                            var10000 = "Сервер отклонил подпись запроса";
                            break label92;
                        }
                        break;
                    case 1299764309:
                        if (var5.equals("invalid_or_exhausted_key")) {
                            var10000 = "Ключ неверный, отозван или уже использован";
                            break label92;
                        }
                        break;
                    case 1615526678:
                        if (var5.equals("not_found")) {
                            var10000 = "Конфиг или ключ уже удалён на сервере";
                            break label92;
                        }
                        break;
                    case 1720001617:
                        if (var5.equals("cloud_key_limit")) {
                            var10000 = "Слишком много активных ключей этого конфига";
                            break label92;
                        }
                }

                var10000 = null;
            }

            String var4 = var10000;
            if (var4 != null) {
                return var4;
            }

            StringBuilder var10 = new StringBuilder();
            StringBuilder var6 = var10;
            boolean var7 = false;
            var6.append(var3.getCode());
            var10000 = var3.getDetails();
            if (var10000 != null) {
                String var8 = var10000;
                boolean var9 = false;
                var6.append(": ");
                var6.append(var8);
            }

            Integer var14 = var3.getHttpStatus();
            if (var14 != null) {
                int var11 = ((Number) var14).intValue();
                boolean var12 = false;
                var6.append(" [HTTP ");
                var6.append(var11);
                var6.append(']');
            }

            return var10.toString();
        }
    }

    private final void closeConfigKeyPopup(boolean var1) {
        int var2 = configKeyRequestId++;
        configKeySubmitting = false;
        configKeyPopupOpen = false;
        configKeyInputFocused = false;
        configKeyTextSelected = false;
        if (var1) {
            configKeyText = "";
            configKeyStatusText = null;
            AnimationUtil.animate$default(configKeyUploadAnimation, 0.0F, 0.0F, null, 4, null);
        }
    }

    public void render(int var1, int var2, float var3) {
        super.render(var1, var2, var3);
        float var4 = this.openProgress();
        modelPreviewRenderingEnabled =
                !closing
                        && Intrinsics.areEqual(
                                categoryTransition.getCurrent(), ModuleCategories.getMODELS());
        float var5 = this.currentScale(var4);
        lastRenderedScale = var5;
        int var6 = this.unscaleMouseX(var1, var5);
        int var7 = this.unscaleMouseY(var2, var5);
        ModuleCategory var8 = (ModuleCategory) categoryTransition.getCurrent();
        boolean var9 = this.isConfigCategory(var8);
        boolean var10 = var9 && configsCategoryComponent.isCloudPage();
        boolean var11 = this.isPointsCategory(var8);
        boolean var12 = this.isFriendsCategory(var8);
        boolean var13 = this.isEventsCategory(var8);
        CategoryComponent var10000 = (CategoryComponent) CollectionsKt.firstOrNull(components);
        float var14 = var10000 != null ? var10000.getPadding() : uiPadding;
        MenuLayout var15 =
                new MenuLayout(
                        this.getX(),
                        this.getY(),
                        this.getWidth(),
                        this.getHeight(),
                        this.getPanelWidth(),
                        uiPadding,
                        topBarHeight,
                        var14,
                        components.size(),
                        var9,
                        var11,
                        var10);
        boolean var16 = !closing && this.avatarBounds(var15).contains(var6, var7);
        AnimationUtil rainAvatarHover = avatarHoverAnimation;
        float var10001 = var16 ? 1.0F : 0.0F;
        Easings var18 = Easings.INSTANCE;
        float var17 =
                RangesKt.coerceIn(
                        rainAvatarHover.animate(
                                var10001, 180.0F, new StandardDecelerateEasingAdapter(var18)),
                        0.0F,
                        1.0F);
        AnimationUtil rainAvatarPopup = avatarPopupAnimation;
        var10001 = avatarPopupOpen ? 1.0F : 0.0F;
        Easings var19 = Easings.INSTANCE;
        float var64 =
                RangesKt.coerceIn(
                        rainAvatarPopup.animate(
                                var10001, 220.0F, new StandardDecelerateEasingAdapter(var19)),
                        0.0F,
                        1.0F);
        AnimationUtil var163 = avatarPopupGuiBackgroundAnimation;
        var10001 = ClickGuiSettings.INSTANCE.renderGuiBackground() ? 1.0F : 0.0F;
        var19 = Easings.INSTANCE;
        guiBackgroundProgress =
                RangesKt.coerceIn(
                        var163.animate(
                                var10001, 220.0F, new StandardDecelerateEasingAdapter(var19)),
                        0.0F,
                        1.0F);
        categoryContentAlpha = categoryTransition.updateAndGetAlpha();
        if (categoryContentAlpha <= 0.5F) {
            draggingScrollBar = false;
            scrollBarGrabOffset = 0.0F;
        }

        float var66 = (1.0F - categoryContentAlpha) * categoryShiftDistance;
        RenderMatrices.INSTANCE.pushMatrix();
        this.renderBackdrop(var4, guiBackgroundProgress);
        RenderMatrices.INSTANCE.startScale(
                this.getX() + this.getWidth() * 0.5F, this.getY() + this.getHeight() * 0.5F, var5);
        backgroundRenderer.render(var15, var4, var17, var64);
        SquareBounds var20 = var15.getPageSwitcherBounds();
        pagesComponent.render(
                var20.getX(),
                var20.getY(),
                var20.getWidth(),
                var20.getHeight(),
                var6,
                var7,
                var4,
                pageState);
        PanelPageStateRenderState var21 = pageState.update(var15.getUiPadding());
        Map var23 = categoryListAnimations;
        boolean var24 = false;
        Map var25 = var23;
        Map var26 = (Map) (new LinkedHashMap(MapsKt.mapCapacity(var23.size())));
        boolean var27 = false;
        Iterable var28 = (Iterable) var25.entrySet();
        Map var29 = var26;
        boolean var30 = false;

        for (Object var32 : var28) {
            Entry var33 = (Entry) var32;
            Map var34 = var29;
            boolean var35 = false;
            Object var179 = var33.getKey();
            Entry var36 = (Entry) var32;
            Object var62 = var179;
            Map var61 = var34;
            boolean var37 = false;
            CategoryPage var38 = (CategoryPage) var36.getKey();
            AnimatedList var39 = (AnimatedList) var36.getValue();
            List var63 =
                    var39.update(
                            pageState.visibleCategories(var38),
                            (Function1<ModuleCategory, ModuleCategory>)
                                    ClickGuiScreen::render$lambda$0$0);
            var61.put(var62, var63);
        }

        Map var22 = var29;
        var23 = var22;
        var24 = false;
        var25 = var23;
        Collection var73 = (Collection) (new ArrayList());
        var27 = false;

        for (Entry var79 : (java.util.Set<Entry>) var25.entrySet()) {
            Entry var81 = var79;
            boolean var85 = false;
            CategoryPage var88 = (CategoryPage) var81.getKey();
            List var90 = (List) var81.getValue();
            Iterable var92 = (Iterable) var90;
            boolean var94 = false;
            Iterable var97 = var92;
            Collection var100 = (Collection) (new ArrayList());
            boolean var103 = false;
            Iterable var106 = var97;
            boolean var40 = false;

            for (Object var42 : var106) {
                Object var43 = var42;
                boolean var44 = false;
                AnimatedListItem var45 = (AnimatedListItem) var43;
                boolean var46 = false;
                ClickGuiScreenCategoryDropdownState var164 =
                        INSTANCE.categoryDropdownState(
                                var15, var88, var90, (ModuleCategory) var45.getValue());
                Pair var165;
                if (var164 != null) {
                    ClickGuiScreenCategoryDropdownState var47 = var164;
                    boolean var48 = false;
                    var165 = TuplesKt.to(var45.getValue(), var47);
                } else {
                    var165 = null;
                }

                if (var165 != null) {
                    Pair var49 = var165;
                    boolean var50 = false;
                    var100.add(var49);
                }
            }

            var var82 = (Iterable & List) var100;
            CollectionsKt.addAll(var73, var82);
        }

        categoryDropdownStates = MapsKt.toMap((Iterable & List) var73);
        float var68 = 1.0F;
        float var70 = var15.getY() + 61.0F;
        float var72 = var15.getY() + var15.getHeight() - 33.0F;
        ScissorState.INSTANCE.start(
                var15.getX() - var68, var70, var15.getPanelWidth() + var68 * 2.0F, var72 - var70);
        ModuleCategory var166 = (ModuleCategory) categoryTransition.getNext();
        if (var166 == null) {
            var166 = (ModuleCategory) categoryTransition.getCurrent();
        }

        ModuleCategory var74 = var166;
        List var76 = (List) MapsKt.getValue(var22, var21.getCurrentPage());
        ModuleCategory var167;
        if (var74 != null) {
            ModuleCategory var83 = var74;
            boolean var86 = false;
            var167 = var21.getCurrentPage().parentOf(var83);
            if (var167 == null) {
                var167 = var83;
            }
        } else {
            var167 = null;
        }

        ModuleCategory var78 = var167;
        int var80 =
                RangesKt.coerceAtLeast(
                        CollectionsKt.indexOf(
                                pageState.visibleCategories(var21.getCurrentPage()), var78),
                        0);
        SquareBounds var84 = MenuLayout.categorySlot$default(var15, var80, 0.5F, false, 4, null);
        float var87 = var84.getX();
        float var89 = var84.getY();
        float var91 = var84.getWidth();
        float var93 = var84.getHeight();
        float var95 = 0.0F;
        float var98 = 0.0F;
        float var101 = 0.0F;
        float var104 = 0.0F;
        if (!categoryIndicatorInitialized) {
            categoryIndicatorInitialized = true;
            var95 =
                    AnimationUtil.animate$default(
                            categoryIndicatorXAnim, var87, 0.0F, null, 4, null);
            var98 =
                    AnimationUtil.animate$default(
                            categoryIndicatorYAnim, var89, 0.0F, null, 4, null);
            var101 =
                    AnimationUtil.animate$default(
                            categoryIndicatorWAnim, var91, 0.0F, null, 4, null);
            var104 =
                    AnimationUtil.animate$default(
                            categoryIndicatorHAnim, var93, 0.0F, null, 4, null);
        } else {
            AnimationUtil rainIndicatorX = categoryIndicatorXAnim;
            Easings var107 = Easings.INSTANCE;
            var95 =
                    rainIndicatorX.animate(
                            var87, 140.0F, new StandardDecelerateEasingAdapter(var107));
            AnimationUtil rainIndicatorY = categoryIndicatorYAnim;
            var107 = Easings.INSTANCE;
            var98 =
                    rainIndicatorY.animate(
                            var89, 140.0F, new StandardDecelerateEasingAdapter(var107));
            AnimationUtil rainIndicatorW = categoryIndicatorWAnim;
            var107 = Easings.INSTANCE;
            var101 =
                    rainIndicatorW.animate(
                            var91, 140.0F, new StandardDecelerateEasingAdapter(var107));
            AnimationUtil rainIndicatorH = categoryIndicatorHAnim;
            var107 = Easings.INSTANCE;
            var104 =
                    rainIndicatorH.animate(
                            var93, 140.0F, new StandardDecelerateEasingAdapter(var107));
        }

        float var111 = var95 + var21.getActivePageOffset();
        float var112 = var98;
        float var113 = 4.0F;
        Iterable var115 = (Iterable) var76;
        boolean var118 = false;
        boolean var168;
        if (var115 instanceof Collection && ((Collection) var115).isEmpty()) {
            var168 = false;
        } else {
            Iterator var121 = var115.iterator();

            while (true) {
                if (!var121.hasNext()) {
                    var168 = false;
                    break;
                }

                Object var125 = var121.next();
                AnimatedListItem var129 = (AnimatedListItem) var125;
                boolean var133 = false;
                if (var129.getPresent()) {
                    var168 = true;
                    break;
                }
            }
        }

        float var114 = var168 ? var4 : 0.0F;
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .round(var113)
                .color(ThemeColors.INSTANCE.accent(var114))
                .draw(var111, var112, var101, var104);
        if (var21.getSwitching() && var21.getPreviousPage() != null) {
            List var116 = (List) MapsKt.getValue(var22, var21.getPreviousPage());
            float var119 = var21.previousAlpha(var4);
            float var122 = var21.getPageOffset() * var21.getProgress();
            this.renderSubcategoryIndicators(
                    var15, var21.getPreviousPage(), var116, var74, var119, var122);
            Iterable var126 = (Iterable) var116;
            boolean var130 = false;

            for (Object var137 : var126) {
                AnimatedListItem var140 = (AnimatedListItem) var137;
                boolean var51 = false;
                ModuleCategory var52 = (ModuleCategory) var140.getValue();
                Iterable var53 = (Iterable) components;
                boolean var54 = false;
                Iterator var55 = var53.iterator();

                while (true) {
                    if (!var55.hasNext()) {
                        var10000 = null;
                        break;
                    }

                    Object var56 = var55.next();
                    CategoryComponent var57 = (CategoryComponent) var56;
                    boolean var58 = false;
                    if (Intrinsics.areEqual(var57.getCategory(), var52)) {
                        var10000 = (CategoryComponent) var56;
                        break;
                    }
                }

                var10000 = var10000;
                if (var10000 != null) {
                    CategoryComponent var59 = var10000;
                    SquareBounds var60 =
                            var15.categorySlot(
                                    var140.getPosition(),
                                    var59.getPadding(),
                                    var21.getPreviousPage().parentOf(var52) != null);
                    var59.setAlpha(var119);
                    var59.setX(var60.getX() + var122);
                    ClickGuiScreenCategoryDropdownState var148 =
                            (ClickGuiScreenCategoryDropdownState) categoryDropdownStates.get(var52);
                    var59.setY(var60.getY() + (var148 != null ? var148.getOffsetY() : 0.0F));
                    var59.setWidth(var60.getWidth());
                    var59.setHeight(var60.getHeight());
                    SquareBounds var152 = var148 != null ? var148.getClip() : null;
                    if (var152 != null) {
                        SquareBounds var156 = var152;
                        boolean var159 = false;
                        ScissorState.INSTANCE.start(
                                var156.getX(),
                                var156.getY(),
                                var156.getWidth(),
                                var156.getHeight());
                        Unit rainClipUnit0a = Unit.INSTANCE;
                        Unit rainClipUnit0b = Unit.INSTANCE;
                    } else {
                        Object var171 = null;
                    }

                    var59.render(var6, var7, var3);
                    if (var152 != null) {
                        ScissorState.INSTANCE.end();
                    }
                }
            }
        }

        float var117 = var21.currentAlpha(var4);
        float var120 = var21.getActivePageOffset();
        this.renderSubcategoryIndicators(
                var15, var21.getCurrentPage(), var76, var74, var117, var120);
        Iterable var123 = (Iterable) var76;
        boolean var127 = false;

        for (Object var135 : var123) {
            AnimatedListItem var138 = (AnimatedListItem) var135;
            boolean var141 = false;
            ModuleCategory var143 = (ModuleCategory) var138.getValue();
            Iterable var145 = (Iterable) components;
            boolean var149 = false;
            Iterator var153 = var145.iterator();

            while (true) {
                if (!var153.hasNext()) {
                    var10000 = null;
                    break;
                }

                Object var154 = var153.next();
                CategoryComponent var157 = (CategoryComponent) var154;
                boolean var160 = false;
                if (Intrinsics.areEqual(var157.getCategory(), var143)) {
                    var10000 = (CategoryComponent) var154;
                    break;
                }
            }

            var10000 = var10000;
            if (var10000 != null) {
                CategoryComponent var161 = var10000;
                SquareBounds var162 =
                        var15.categorySlot(
                                var138.getPosition(),
                                var161.getPadding(),
                                var21.getCurrentPage().parentOf(var143) != null);
                var161.setAlpha(var117);
                var161.setX(var162.getX() + var120);
                ClickGuiScreenCategoryDropdownState var146 =
                        (ClickGuiScreenCategoryDropdownState) categoryDropdownStates.get(var143);
                var161.setY(var162.getY() + (var146 != null ? var146.getOffsetY() : 0.0F));
                var161.setWidth(var162.getWidth());
                var161.setHeight(var162.getHeight());
                SquareBounds var150 = var146 != null ? var146.getClip() : null;
                if (var150 != null) {
                    SquareBounds var155 = var150;
                    boolean var158 = false;
                    ScissorState.INSTANCE.start(
                            var155.getX(), var155.getY(), var155.getWidth(), var155.getHeight());
                    Unit rainClipUnit1a = Unit.INSTANCE;
                    Unit rainClipUnit1b = Unit.INSTANCE;
                } else {
                    Object var174 = null;
                }

                var161.render(var6, var7, var3);
                if (var150 != null) {
                    ScissorState.INSTANCE.end();
                }
            }
        }

        ScissorState.INSTANCE.end();
        AvatarCategoryComponent var124 = null;
        var127 = false;
        boolean var132 = false;
        boolean var136 = false;
        boolean var139 = false;
        if (var8 != null) {
            ModuleCategory var144 = var8;
            boolean var147 = false;
            if (var9) {
                if (draggingScrollBar && categoryContentAlpha > 0.5F) {
                    INSTANCE.applyScrollBarDrag(ClickGuiScreen::render$lambda$6$0, var7);
                }

                configsCategoryComponent.setAlpha(categoryContentAlpha * var4);
                configsCategoryComponent.setX(INSTANCE.getX());
                configsCategoryComponent.setY(INSTANCE.getY() + var66);
                configsCategoryComponent.setWidth(INSTANCE.getWidth());
                configsCategoryComponent.setHeight(INSTANCE.getHeight());
                configsCategoryComponent.render(var6, var7, var3);
                var127 = true;
            } else if (var11) {
                if (draggingScrollBar && categoryContentAlpha > 0.5F) {
                    INSTANCE.applyScrollBarDrag(ClickGuiScreen::render$lambda$6$1, var7);
                }

                pointsCategoryComponent.setAlpha(categoryContentAlpha * var4);
                pointsCategoryComponent.setX(INSTANCE.getX());
                pointsCategoryComponent.setY(INSTANCE.getY() + var66);
                pointsCategoryComponent.setWidth(INSTANCE.getWidth());
                pointsCategoryComponent.setHeight(INSTANCE.getHeight());
                pointsCategoryComponent.render(var6, var7, var3);
                var132 = true;
            } else if (var12) {
                if (draggingScrollBar && categoryContentAlpha > 0.5F) {
                    INSTANCE.applyScrollBarDrag(ClickGuiScreen::render$lambda$6$2, var7);
                }

                friendsCategoryComponent.setAlpha(categoryContentAlpha * var4);
                friendsCategoryComponent.setX(INSTANCE.getX());
                friendsCategoryComponent.setY(INSTANCE.getY() + var66);
                friendsCategoryComponent.setWidth(INSTANCE.getWidth());
                friendsCategoryComponent.setHeight(INSTANCE.getHeight());
                friendsCategoryComponent.render(var6, var7, var3);
                var136 = true;
            } else if (var13) {
                if (draggingScrollBar && categoryContentAlpha > 0.5F) {
                    INSTANCE.applyScrollBarDrag(ClickGuiScreen::render$lambda$6$3, var7);
                }

                eventsCategoryComponent.setAlpha(categoryContentAlpha * var4);
                eventsCategoryComponent.setX(INSTANCE.getX());
                eventsCategoryComponent.setY(INSTANCE.getY() + var66);
                eventsCategoryComponent.setWidth(INSTANCE.getWidth());
                eventsCategoryComponent.setHeight(INSTANCE.getHeight());
                eventsCategoryComponent.render(var6, var7, var3);
                var139 = true;
            } else {
                AvatarCategoryComponent var175 =
                        (AvatarCategoryComponent) categoryComponents.get(var144);
                if (var175 != null) {
                    AvatarCategoryComponent var151 = var175;
                    if (draggingScrollBar && categoryContentAlpha > 0.5F) {
                        INSTANCE.applyScrollBarDrag(
                                (scroll, animated) ->
                                        ClickGuiScreen.render$lambda$6$4(var151, scroll, animated),
                                var7);
                    }

                    var151.setAlpha(categoryContentAlpha * var4);
                    var151.setX(INSTANCE.getX());
                    var151.setY(INSTANCE.getY() + var66);
                    var151.setWidth(INSTANCE.getWidth());
                    var151.setHeight(INSTANCE.getHeight());
                    var151.render(var6, var7, var3);
                    var124 = var151;
                }
            }
            Unit rainRenderUnitA = Unit.INSTANCE;
            Unit rainRenderUnitB = Unit.INSTANCE;
        } else {
            Object var176 = null;
        }

        ModuleCategory var142 = this.currentTopBarCategory(var8);
        topBarRenderer.render(
                var15,
                var142,
                moduleSearchText,
                searchFocused,
                topBarTextSelected && ((CharSequence) moduleSearchText).length() > 0,
                var5,
                var9,
                var10,
                var6,
                var7,
                var4);
        this.renderConfigCreatePopup(var15, var9, var4, var6, var7);
        this.renderConfigKeyPopup(var15, var9 && var10, var4, var6, var7);
        scrollBarState =
                var132
                        ? scrollBarRenderer.render(
                                var15,
                                pointsCategoryComponent.scrollContentHeight(),
                                pointsCategoryComponent.scrollViewHeight(),
                                pointsCategoryComponent.scrollOffsetValue(),
                                categoryContentAlpha * var4,
                                var6,
                                var7,
                                draggingScrollBar)
                        : (var136
                                ? scrollBarRenderer.render(
                                        var15,
                                        friendsCategoryComponent.scrollContentHeight(),
                                        friendsCategoryComponent.scrollViewHeight(),
                                        friendsCategoryComponent.scrollOffsetValue(),
                                        categoryContentAlpha * var4,
                                        var6,
                                        var7,
                                        draggingScrollBar)
                                : (var139
                                        ? scrollBarRenderer.render(
                                                var15,
                                                eventsCategoryComponent.scrollContentHeight(),
                                                eventsCategoryComponent.scrollViewHeight(),
                                                eventsCategoryComponent.scrollOffsetValue(),
                                                categoryContentAlpha * var4,
                                                var6,
                                                var7,
                                                draggingScrollBar)
                                        : (var127
                                                ? scrollBarRenderer.render(
                                                        var15,
                                                        configsCategoryComponent
                                                                .scrollContentHeight(),
                                                        configsCategoryComponent.scrollViewHeight(),
                                                        configsCategoryComponent
                                                                .scrollOffsetValue(),
                                                        categoryContentAlpha * var4,
                                                        var6,
                                                        var7,
                                                        draggingScrollBar)
                                                : (var124 != null
                                                        ? scrollBarRenderer.render(
                                                                var15,
                                                                var124.scrollContentHeight(),
                                                                var124.scrollViewHeight(),
                                                                var124.scrollOffsetValue(),
                                                                categoryContentAlpha * var4,
                                                                var6,
                                                                var7,
                                                                draggingScrollBar)
                                                        : scrollBarRenderer.render(
                                                                var15,
                                                                0.0F,
                                                                0.0F,
                                                                0.0F,
                                                                categoryContentAlpha * var4,
                                                                var6,
                                                                var7,
                                                                draggingScrollBar)))));
        RenderMatrices.INSTANCE.popMatrix();
        this.renderAvatarPopup(var15, var4, var5, var1, var2, var64, var3);
        this.renderConfigShareModal(var4, var1, var2);
        this.renderEventServerConfirm(var4, var1, var2);
    }

    private final ClickGuiScreenPopupRect configShareActivationsInputBounds(
            ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 = this.configShareInputRowBounds(var1);
        float var3 = 24.0F;
        return new ClickGuiScreenPopupRect(
                var2.getX(),
                var2.getY(),
                RangesKt.coerceAtLeast(var2.getWidth() - var3, 0.0F),
                19.0F);
    }

    private final void selectTopBarText(String var1) {
        topBarTextSelected = ((CharSequence) var1).length() > 0;
    }

    private final void renderAvatarPopupDivider(
            float var1, float var2, float var3, ClickGuiScreenAvatarPopupMetrics var4, float var5) {
        float var6 = var3 / 2.5F;
        BlurredRectRenderer var10000 =
                Renderers.INSTANCE.getBLURRED_RECT().priority(this.rectPipeline());
        RenderColors var10001 = RenderColors.INSTANCE;
        Color var10002 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        var10000.color(var10001.setAlpha(var10002, 0.39F * var5))
                .mix(0.9F)
                .round(0.0F)
                .draw(var1, var2 + var3 / 2.0F - var6 / 2.0F, var4.rowDividerWidth(), var6);
    }

    private final void handleAvatarPopupBindKey(int var1) {
        if (avatarPopupBindCapture != null) {
            ClickGuiScreenAvatarPopupBindTarget var2 = avatarPopupBindCapture;
            if (var1 == 256) {
                this.clearAvatarPopupBindCapture();
            } else {
                boolean var3 =
                        switch (var2) {
                            case EMOTE_WHEEL -> ClickGuiSettings.INSTANCE.setEmoteWheelKey(var1);
                            case OPEN_GUI -> ClickGuiSettings.INSTANCE.setOpenKey(var1);
                            default -> throw new NoWhenBranchMatchedException();
                        };
                if (var3) {
                    this.clearAvatarPopupBindCapture();
                    MinecraftAccess.getMc()
                            .getSoundManager()
                            .play(
                                    (SoundInstance)
                                            PositionedSoundInstance.ui(
                                                    ClientSounds.INSTANCE.getSLIDER(), 1.0F, 1.0F));
                }
            }
        }
    }

    private final Color hudAlpha(Color var1, float var2) {
        return RenderColors.INSTANCE.setAlpha(var1, var1.getAlpha() / 255.0F * var2);
    }

    private final void openConfigCloudSavePopup() {
        closeConfigKeyPopup$default(this, false, 1, null);
        if (configCreatePopupOpen && configCreateCloudSaveMode) {
            closeConfigCreatePopup$default(this, false, 1, null);
        } else {
            configCreatePopupOpen = true;
            configCreateCloudSaveMode = true;
            configCloudSaveExistingMode = false;
            configCloudSaveSubmitting = false;
            configCreateUnloadPrompt = !ConfigManager.INSTANCE.canCreateFromCurrent();
            configCreateInputFocused = false;
            configCreateTextSelected = false;
            configCreateText = "";
            configCreateStatusText = null;
            logger.info("Cloud config create popup opened");
        }
    }

    private final ModuleCategory currentTopBarCategory(ModuleCategory var1) {
        return this.isPointsCategory(var1) && pointsCategoryComponent.isSettingsPageOpen()
                ? pointsSettingsCategory
                : var1;
    }

    private final int unscaleMouseY(int var1, float var2) {
        float var3 = this.getY() + this.getHeight() * 0.5F;
        return (int) ((var1 - var3) / var2 + var3);
    }

    private final void updateModuleSearchText(String var1) {
        if (!Intrinsics.areEqual(var1, moduleSearchText)) {
            moduleSearchText = var1;
            topBarTextSelected = false;
            Iterable var2 = (Iterable) categoryComponents.values();
            boolean var3 = false;

            for (Object var5 : var2) {
                AvatarCategoryComponent var6 = (AvatarCategoryComponent) var5;
                boolean var7 = false;
                var6.setSearchQuery(moduleSearchText);
            }

            pointsCategoryComponent.setSearchQuery(moduleSearchText);
            friendsCategoryComponent.setSearchQuery(moduleSearchText);
            eventsCategoryComponent.setSearchQuery(moduleSearchText);
        }
    }

    private final int unscaleMouseX(int var1, float var2) {
        float var3 = this.getX() + this.getWidth() * 0.5F;
        return (int) ((var1 - var3) / var2 + var3);
    }

    private final String trimConfigKeyToWidth(String var1, float var2, float var3) {
        if (MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), var1, var3, 0.0F, 4, null)
                <= var2) {
            return var1;
        }

        String var4 = var1;

        while (var4.length() > 1
                && MsdfFont.getWidth$default(
                                FontRegistry.INSTANCE.getGS_MEDIUM(), var4, var3, 0.0F, 4, null)
                        > var2) {
            var4 = StringsKt.drop(var4, 1);
        }

        return var4;
    }

    private final ClickGuiScreenPopupRect avatarPopupBounds(
            MenuLayout var1, float var2, ClickGuiScreenAvatarPopupMetrics var3) {
        ClickGuiScreenPopupRect var4 = this.avatarBounds(var1);
        float var5 = this.getX() + this.getWidth() * 0.5F;
        float var6 = this.getY() + this.getHeight() * 0.5F;
        float var7 = var5 + (var4.getX() - var5) * var2;
        float var8 = var6 + (var4.getY() - var6) * var2;
        float var9 = var3.scaled(6.0F);
        float var10 = var3.scaled(5.0F);
        float var11 = var3.scaled(8.0F);
        float var12 = var3.getSettingHeight() + var3.getSettingGap();
        float var13 = var3.getHeight() + var12 * (1.0F - var3.getGlowLevelProgress());
        float var14 = var13 - var12;
        float var15 =
                RangesKt.coerceAtLeast(
                        MinecraftAccess.getMc().getWindow().getScaledWidth()
                                - var3.getWidth()
                                - var9,
                        var9);
        float var16 =
                RangesKt.coerceAtLeast(
                        MinecraftAccess.getMc().getWindow().getScaledHeight() - var13 - var9, var9);
        float var17 = RangesKt.coerceIn(var7 - var3.getWidth() - var9 - var10, var9, var15);
        float var18 =
                RangesKt.coerceIn(var8 + var4.getHeight() * var2 - var14 + var11, var9, var16);
        return new ClickGuiScreenPopupRect(var17, var18, var3.getWidth(), var3.getHeight());
    }

    private final void appendConfigCreateText(String var1) {
        if (((CharSequence) var1).length() != 0) {
            if (configCreateTextSelected) {
                configCreateText = "";
                configCreateTextSelected = false;
            }

            if (configCreateText.length() < 24) {
                String var2 = var1;
                String var12 = configCreateText;
                boolean var3 = false;
                CharSequence var4 = (CharSequence) var2;
                var var5 = (StringBuilder & Appendable) (new StringBuilder());
                boolean var6 = false;
                int var7 = 0;

                for (int var8 = var4.length(); var7 < var8; var7++) {
                    char var9 = var4.charAt(var7);
                    char var10 = var9;
                    boolean var11 = false;
                    if (this.isAllowedConfigCreateChar(var10)) {
                        var5.append(var9);
                    }
                }

                configCreateText = StringsKt.take(var12 + ((StringBuilder) var5).toString(), 24);
                configCreateStatusText = null;
            }
        }
    }

    private final float avatarPopupSettingTextYOffset(ClickGuiScreenAvatarPopupMetrics var1) {
        return var1.scaled(0.65F);
    }

    public void onMouseRelease(int var1, int var2, int var3) {
        super.onMouseRelease(var1, var2, var3);
        if (avatarPopupOpen) {
            ClickGuiScreenAvatarPopupMetrics var4 =
                    this.avatarPopupMetrics(currentScale$default(this, 0.0F, 1, null));
            int var5 = this.unscaleMouseX(var1, var4.getScale());
            int var6 = this.unscaleMouseY(var2, var4.getScale());
            avatarPopupGuiScaleComponent.onMouseRelease(var5, var6, var3);
            avatarPopupHudScaleComponent.onMouseRelease(var5, var6, var3);
            avatarPopupGlowLevelComponent.onMouseRelease(var5, var6, var3);
            avatarPopupTransparencyComponent.onMouseRelease(var5, var6, var3);
        }

        if (var3 == 0 && draggingScrollBar) {
            draggingScrollBar = false;
            scrollBarGrabOffset = 0.0F;
        } else {
            float var10 = currentScale$default(this, 0.0F, 1, null);
            int var11 = this.unscaleMouseX(var1, var10);
            int var12 = this.unscaleMouseY(var2, var10);
            ModuleCategory var7 = (ModuleCategory) categoryTransition.getCurrent();
            if (this.isConfigCategory(var7)) {
                configsCategoryComponent.onMouseRelease(var11, var12, var3);
            } else if (this.isPointsCategory(var7)) {
                pointsCategoryComponent.onMouseRelease(var11, var12, var3);
            } else if (this.isFriendsCategory(var7)) {
                friendsCategoryComponent.onMouseRelease(var11, var12, var3);
            } else if (this.isEventsCategory(var7)) {
                eventsCategoryComponent.onMouseRelease(var11, var12, var3);
            } else if (var7 != null) {
                ModuleCategory var8 = var7;
                boolean var9 = false;
                AvatarCategoryComponent var10000 =
                        (AvatarCategoryComponent) categoryComponents.get(var8);
                if (var10000 != null) {
                    var10000.onMouseRelease(var11, var12, var3);
                }
            }
        }
    }

    private final ClickGuiScreenCategoryDropdownState categoryDropdownState(
            MenuLayout var1,
            CategoryPage var2,
            List<AnimatedListItem<ModuleCategory>> var3,
            ModuleCategory var4) {
        java.lang.Object var34;

        ModuleCategory var10000 = var2.parentOf(var4);
        if (var10000 == null) {
            return null;
        }

        ModuleCategory var5 = var10000;
        Iterable var8 = (Iterable) var3;
        boolean var9 = false;
        Iterator var10 = var8.iterator();

        while (true) {
            if (var10.hasNext()) {
                Object var11 = var10.next();
                AnimatedListItem var12 = (AnimatedListItem) var11;
                boolean var13 = false;
                if (!Intrinsics.areEqual(var12.getValue(), var5)) {
                    continue;
                }

                var34 = var11;
                break;
            }

            var34 = null;
            break;
        }

        AnimatedListItem var35 = (AnimatedListItem) var34;
        if ((AnimatedListItem) var34 == null) {
            return null;
        }

        AnimatedListItem var6 = var35;
        Iterable var19 = (Iterable) var3;
        boolean var21 = false;
        Iterable var24 = var19;
        Collection var28 = (Collection) (new ArrayList());
        boolean var32 = false;

        for (Object var15 : var24) {
            AnimatedListItem var16 = (AnimatedListItem) var15;
            boolean var17 = false;
            if (var5.getSubcategories().contains(var16.getValue())) {
                var28.add(var15);
            }
        }

        var10 = ((Iterable) ((List) var28)).iterator();
        Float var36;
        if (!var10.hasNext()) {
            var36 = null;
        } else {
            AnimatedListItem var25 = (AnimatedListItem) var10.next();
            boolean var29 = false;
            float var26 = var25.getPresence();

            while (var10.hasNext()) {
                AnimatedListItem var30 = (AnimatedListItem) var10.next();
                var32 = false;
                float var31 = var30.getPresence();
                var26 = Math.max(var26, var31);
            }

            var36 = var26;
        }

        float var7 = var36 != null ? var36 : 0.0F;
        SquareBounds var18 =
                MenuLayout.categorySlot$default(var1, var6.getPosition(), 0.5F, false, 4, null);
        SquareBounds var20 = var1.categorySlot(var6.getPosition() + 1.0F, 0.5F, true);
        SquareBounds var23 =
                var1.categorySlot(var6.getPosition() + var5.getSubcategories().size(), 0.5F, true);
        float var27 = var18.getY() + var18.getHeight();
        return new ClickGuiScreenCategoryDropdownState(
                new SquareBounds(
                        var1.getX() - 1.0F,
                        var27,
                        var1.getPanelWidth() + 2.0F,
                        (var23.getY() + var23.getHeight() - var27) * var7),
                -(var20.getY() - var18.getY()) * (1.0F - var7));
    }

    private final void handleConfigKeyInput(int var1) {
        boolean var28;
        boolean var30;

        if (this.isCtrlDown()) {
            switch (var1) {
                case 65:
                    configKeyTextSelected = ((CharSequence) configKeyText).length() > 0;
                    return;
                case 67:
                    if (configKeyTextSelected && ((CharSequence) configKeyText).length() > 0) {
                        GLFW.glfwSetClipboardString(
                                MinecraftAccess.getMc().getWindow().getHandle(),
                                (CharSequence) configKeyText);
                    }

                    return;
                case 86:
                    String var31 =
                            GLFW.glfwGetClipboardString(
                                    MinecraftAccess.getMc().getWindow().getHandle());
                    if (var31 == null) {
                        return;
                    }

                    String var15 = var31;
                    String var17 = var15;
                    ClickGuiScreen var14 = this;
                    boolean var19 = false;
                    CharSequence var21 = (CharSequence) var17;
                    var var23 = (StringBuilder & Appendable) (new StringBuilder());
                    boolean var25 = false;
                    int var27 = 0;

                    for (int var10 = var21.length(); var27 < var10; var27++) {
                        char var11 = var21.charAt(var27);
                        char var12 = var11;
                        boolean var13 = false;
                        if (this.isAllowedConfigKeyChar(var12)) {
                            var23.append(var11);
                        }
                    }

                    var14.appendConfigKey(((StringBuilder) var23).toString());
                    return;
            }
        }

        switch (var1) {
            case 257:
            case 335:
                this.submitConfigKey();
                return;
            case 259:
                configKeyStatusText = null;
                if (configKeyTextSelected) {
                    configKeyText = "";
                    configKeyTextSelected = false;
                } else {
                    configKeyText = StringsKt.dropLast(configKeyText, 1);
                }

                return;
            case 261:
                configKeyStatusText = null;
                if (configKeyTextSelected) {
                    configKeyText = "";
                    configKeyTextSelected = false;
                }

                return;
            default:
                String var10000 = GLFW.glfwGetKeyName(var1, 0);
                if (var10000 != null) {
                    label99:
                    {
                        String var2 = var10000;
                        if (this.isShiftDown()) {
                            CharSequence var4 = (CharSequence) var2;
                            boolean var5 = false;
                            int var6 = 0;

                            while (true) {
                                if (var6 >= var4.length()) {
                                    var28 = true;
                                    break;
                                }

                                char var7 = var4.charAt(var6);
                                char var8 = var7;
                                boolean var9 = false;
                                if (!Character.isLetter(var8)) {
                                    var28 = false;
                                    break;
                                }

                                var6++;
                            }

                            if (var28) {
                                var10000 = var2.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(
                                        var10000, "toUpperCase(...)");
                                break label99;
                            }
                        }

                        var10000 = var2;
                    }

                    String var3 = var10000;
                    CharSequence var16 = (CharSequence) var3;
                    boolean var18 = false;
                    int var20 = 0;

                    while (true) {
                        if (var20 >= var16.length()) {
                            var30 = true;
                            break;
                        }

                        char var22 = var16.charAt(var20);
                        char var24 = var22;
                        boolean var26 = false;
                        if (!this.isAllowedConfigKeyChar(var24)) {
                            var30 = false;
                            break;
                        }

                        var20++;
                    }

                    if (var30) {
                        this.appendConfigKey(var3);
                    }
                }
        }
    }

    public final float getPanelWidth() {
        return 100.0F;
    }

    private final float getModuleStartOffset() {
        return 8.0F + topBarHeight + uiPadding;
    }

    private static final String renderGeneratedConfigKeys$lambda$0(
            ClickGuiScreenGeneratedConfigKey var0) {
        Intrinsics.checkNotNullParameter(var0, "generated");
        CharSequence var1 = (CharSequence) var0.getId();
        Object var10000;
        if (StringsKt.isBlank(var1)) {
            boolean var2 = false;
            var10000 = var0.getKey();
        } else {
            var10000 = var1;
        }

        return (String) var10000;
    }

    private final ClickGuiScreenPopupRect configCreateCancelButtonBounds(
            ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 = this.configCreateConfirmButtonBounds(var1);
        return new ClickGuiScreenPopupRect(
                var2.getX() + var2.getWidth() + 5.0F,
                var2.getY(),
                var2.getWidth(),
                var2.getHeight());
    }

    private final ClickGuiScreenPopupRect configShareCopyButtonBounds(
            ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 =
                this.configShareGeneratedKeyBounds(
                        var1, RangesKt.coerceAtLeast(configShareGeneratedKeys.size() - 1, 0));
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F,
                var2.getY() + var2.getHeight() + 5.0F,
                configShareManagingExisting
                        ? (var1.getWidth() - 14.0F - 5.0F) * 0.5F
                        : var1.getWidth() - 14.0F,
                17.0F);
    }

    private final ClickGuiScreenPopupRect configCreatePopupBounds(MenuLayout var1) {
        float var2 =
                configCreateCloudSaveMode
                        ? var1.getTopBarConfigCreateButtonX()
                        : var1.getTopBarConfigCreateButtonX();
        return new ClickGuiScreenPopupRect(
                var2 + var1.getTopBarConfigButtonSize() - 142.0F,
                var1.getTopBarY() + var1.getTopBarHeight() + 5.0F,
                142.0F,
                configCreateRenderedPopupHeight);
    }

    private final ClickGuiScreenPopupRect eventServerConfirmAcceptBounds(
            ClickGuiScreenPopupRect var1) {
        float var2 = var1.getWidth() - 14.0F;
        float var3 = (var2 - 5.0F) * 0.5F;
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F, var1.getY() + var1.getHeight() - 7.0F - 17.0F, var3, 17.0F);
    }

    private final boolean canSubmitConfigKey() {
        Regex var10000 = configKeyPattern;
        String var10001 =
                StringsKt.trim((CharSequence) configKeyText).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10001, "toUpperCase(...)");
        return var10000.matches((CharSequence) var10001) && !configKeySubmitting;
    }

    private static final void deleteOwnedCloudConfig$lambda$1(
            Function2 var0, Object var1, Object var2) {
        var0.invoke(var1, var2);
    }

    private final void renderConfigCreatePopup(
            MenuLayout var1, boolean var2, float var3, float var4, float var5) {
        if (!var2) {
            AnimationUtil.animate$default(configCreatePopupAnimation, 0.0F, 0.0F, null, 4, null);
            configCreateRenderedPopupHeight = 77.0F;
            AnimationUtil.animate$default(
                    configCreatePopupHeightAnimation, 77.0F, 0.0F, null, 4, null);
        } else {
            float var10001 = configCreatePopupOpen ? 1.0F : 0.0F;
            Easings var7 = Easings.INSTANCE;
            float var6 =
                    RangesKt.coerceIn(
                            configCreatePopupAnimation.animate(
                                    var10001, 180.0F, new StandardDecelerateEasingAdapter(var7)),
                            0.0F,
                            1.0F);
            if (!(var6 <= 0.001F)) {
                float var26 = var3 * var6;
                float var8 = configCreateStatusText == null ? 77.0F : 84.0F;
                Easings var9 = Easings.INSTANCE;
                configCreateRenderedPopupHeight =
                        configCreatePopupHeightAnimation.animate(
                                var8, 180.0F, new StandardDecelerateEasingAdapter(var9));
                ClickGuiScreenPopupRect var27 = this.configCreatePopupBounds(var1);
                ClickGuiScreenPopupRect var10 =
                        ClickGuiScreenPopupRect.copy$default(
                                var27,
                                0.0F,
                                var27.getY() - (1.0F - var6) * 4.0F,
                                0.0F,
                                0.0F,
                                13,
                                null);
                PanelGlowRenderer.draw$default(
                        PanelGlowRenderer.INSTANCE,
                        this.textPipeline(),
                        var10.getX(),
                        var10.getY(),
                        var10.getWidth(),
                        var10.getHeight(),
                        5.0F,
                        var26,
                        0.0F,
                        128,
                        null);
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(this.textPipeline())
                        .color(ThemeColors.INSTANCE.panel(var26))
                        .round(5.0F)
                        .draw(var10.getX(), var10.getY(), var10.getWidth(), var10.getHeight());
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(this.textPipeline())
                        .color(ThemeColors.INSTANCE.surface(0.04F * var26))
                        .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                        .round(5.0F)
                        .border(1.0F, ThemeColors.INSTANCE.title(0.08F * var26))
                        .draw(var10.getX(), var10.getY(), var10.getWidth(), var10.getHeight());
                String var11 =
                        configCreateUnloadPrompt
                                ? "Клауд-конфиг загружен"
                                : (configCloudSaveExistingMode
                                        ? "Сохранить в Cloud"
                                        : (configCreateCloudSaveMode
                                                ? "Создание Cloud-конфига"
                                                : "Создание конфига"));
                MsdfFont.drawCenteredText$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                        var11,
                        var10.getX() + var10.getWidth() * 0.5F,
                        var10.getY() + 7.0F - 0.4F,
                        8.0F,
                        ThemeColors.INSTANCE.title(0.9F * var26),
                        0.0F,
                        32,
                        null);
                ClickGuiScreenPopupRect var12 = this.configCreateDividerBounds(var10);
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(this.textPipeline())
                        .color(ThemeColors.INSTANCE.title(0.1F * var26))
                        .round(0.5F)
                        .draw(var12.getX(), var12.getY(), var12.getWidth(), var12.getHeight());
                if (configCreateUnloadPrompt) {
                    ClickGuiScreenPopupRect var13 = this.configCreateInputBounds(var10);
                    MsdfFont.drawCenteredText$default(
                            FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                            "Сначала выгрузите его",
                            var13.getX() + var13.getWidth() * 0.5F,
                            var13.getY() + (var13.getHeight() - 6.1F) * 0.46F,
                            6.1F,
                            ThemeColors.INSTANCE.value(0.72F * var26),
                            0.0F,
                            32,
                            null);
                } else {
                    this.renderConfigCreateInput(this.configCreateInputBounds(var10), var26);
                }

                ClickGuiScreenPopupRect var28 = this.configCreateConfirmButtonBounds(var10);
                ClickGuiScreenPopupRect var14 = this.configCreateCancelButtonBounds(var10);
                AnimationUtil var10000 = configCreateConfirmHoverAnimation;
                var10001 = var28.contains(var4, var5) ? 1.0F : 0.0F;
                Easings var16 = Easings.INSTANCE;
                float var15 =
                        RangesKt.coerceIn(
                                var10000.animate(
                                        var10001,
                                        170.0F,
                                        new StandardDecelerateEasingAdapter(var16)),
                                0.0F,
                                1.0F);
                var10000 = configCreateCancelHoverAnimation;
                var10001 = var14.contains(var4, var5) ? 1.0F : 0.0F;
                Easings var17 = Easings.INSTANCE;
                float var29 =
                        RangesKt.coerceIn(
                                var10000.animate(
                                        var10001,
                                        170.0F,
                                        new StandardDecelerateEasingAdapter(var17)),
                                0.0F,
                                1.0F);
                this.renderConfigCreateConfirmButton(
                        var28,
                        configCreateUnloadPrompt
                                ? true
                                : (configCreateCloudSaveMode
                                        ? this.canSubmitConfigCloudSave()
                                        : this.canSubmitConfigCreate()),
                        var26,
                        var15,
                        configCreateUnloadPrompt
                                ? "Выгрузить"
                                : (configCreateCloudSaveMode && configCloudSaveSubmitting
                                        ? "Сохранение"
                                        : (configCloudSaveExistingMode
                                                ? "Повторить"
                                                : (configCreateCloudSaveMode
                                                        ? "Создать"
                                                        : "Создать"))));
                renderConfigKeyButton$default(
                        this, var14, "Отмена", true, var26, false, var29, 16, null);
                List var30 = configCreateStatusTransition.update(configCreateStatusText);
                ClickGuiScreenPopupRect var18 = this.configCreateCancelButtonBounds(var10);
                float var19 = RangesKt.coerceIn((var10.getHeight() - 77.0F) / 7.0F, 0.0F, 1.0F);
                Iterable var20 = (Iterable) var30;
                boolean var21 = false;

                for (Object var23 : var20) {
                    AnimatedTextLayer var24 = (AnimatedTextLayer) var23;
                    boolean var25 = false;
                    MsdfFont.drawCenteredText$default(
                            FontRegistry.INSTANCE.getGS_MEDIUM().priority(INSTANCE.textPipeline()),
                            var24.getText(),
                            var10.getX() + var10.getWidth() * 0.5F,
                            var18.getY() + var18.getHeight() + 2.2F + var24.getOffsetY(),
                            5.3F,
                            ThemeColors.INSTANCE.value(0.72F * var26 * var19 * var24.getAlpha()),
                            0.0F,
                            32,
                            null);
                }
            }
        }
    }

    private static final Unit revokeCloudKeyAt$lambda$1(
            int var0, ClickGuiScreenGeneratedConfigKey var1, Unit var2, Throwable var3) {
        MinecraftAccess.getMc()
                .execute(() -> ClickGuiScreen.revokeCloudKeyAt$lambda$1$0(var0, var3, var1));
        return Unit.INSTANCE;
    }

    private final void renderGeneratedConfigKeys(
            ClickGuiScreenPopupRect var1, float var2, float var3, float var4, float var5) {
        List var6 =
                configShareKeyListAnimations.update(
                        configShareGeneratedKeys,
                        ClickGuiScreen::renderGeneratedConfigKeys$lambda$0);
        Iterable var7 = (Iterable) var6;
        boolean var8 = false;
        int var9 = 0;

        for (Object var11 : var7) {
            int var12 = var9++;
            if (var12 < 0) {
                CollectionsKt.throwIndexOverflow();
            }

            AnimatedListItem var13 = (AnimatedListItem) var11;
            int var14 = var12;
            boolean var15 = false;
            ClickGuiScreenGeneratedConfigKey var16 =
                    (ClickGuiScreenGeneratedConfigKey) var13.getValue();
            float var17 = var14 * 0.045F;
            float var18 =
                    RangesKt.coerceIn(
                                    (var3 - var17) / RangesKt.coerceAtLeast(1.0F - var17, 0.01F),
                                    0.0F,
                                    1.0F)
                            * var13.getPresence();
            if (!(var18 <= 0.001F)) {
                float var19 = var2 * var18;
                ClickGuiScreenPopupRect var20 =
                        INSTANCE.animatedGeneratedConfigKeyBounds(var1, var13.getPosition());
                ClickGuiScreenPopupRect var21 =
                        ClickGuiScreenPopupRect.copy$default(
                                var20,
                                0.0F,
                                var20.getY() + (1.0F - var18) * 3.0F,
                                0.0F,
                                0.0F,
                                13,
                                null);
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(INSTANCE.textPipeline())
                        .color(ThemeColors.INSTANCE.surface(0.035F * var19))
                        .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                        .round(3.0F)
                        .border(1.0F, ThemeColors.INSTANCE.title(0.06F * var19))
                        .draw(var21.getX(), var21.getY(), var21.getWidth(), var21.getHeight());
                float var22 = 5.6F;
                float var23 =
                        var21.getY()
                                + (var21.getHeight()
                                                - FontRegistry.INSTANCE
                                                        .getGS_MEDIUM()
                                                        .getHeight(var22))
                                        * 0.5F
                                - 0.4F;
                MsdfFont.drawText$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM().priority(INSTANCE.textPipeline()),
                        var16.getKey(),
                        var21.getX() + 4.0F,
                        var23,
                        var22,
                        ThemeColors.INSTANCE.title(0.84F * var19),
                        0.0F,
                        0.0F,
                        0.0F,
                        0,
                        0.0F,
                        992,
                        null);
                Integer var24 = var16.getActivations();
                if (var24 == null) {
                    float var25 = 6.1F;
                    float var26 =
                            MsdfFont.getWidth$default(
                                    FontRegistry.INSTANCE.getICON2(), "5", var25, 0.0F, 4, null);
                    MsdfFont.drawText$default(
                            FontRegistry.INSTANCE.getICON2().priority(INSTANCE.textPipeline()),
                            "5",
                            var21.getX()
                                    + var21.getWidth()
                                    - var26
                                    - 4.0F
                                    - (configShareManagingExisting ? 11.0F : 0.0F),
                            var21.getY()
                                    + (var21.getHeight()
                                                    - FontRegistry.INSTANCE
                                                            .getICON2()
                                                            .getHeight(var25))
                                            * 0.5F,
                            var25,
                            ThemeColors.INSTANCE.value(0.68F * var19),
                            0.0F,
                            0.0F,
                            0.0F,
                            0,
                            0.0F,
                            992,
                            null);
                } else {
                    Integer var50 = var16.getRemainingActivations();
                    int var39 = var50 != null ? var50.intValue() : var24.intValue();
                    String var41 =
                            configShareManagingExisting ? "×" + var39 + "/" + var24 : "×" + var24;
                    float var27 =
                            MsdfFont.getWidth$default(
                                    FontRegistry.INSTANCE.getGS_MEDIUM(),
                                    var41,
                                    var22,
                                    0.0F,
                                    4,
                                    null);
                    float var28 = configShareManagingExisting ? 11.0F : 0.0F;
                    MsdfFont.drawText$default(
                            FontRegistry.INSTANCE.getGS_MEDIUM().priority(INSTANCE.textPipeline()),
                            var41,
                            var21.getX() + var21.getWidth() - var27 - 4.0F - var28,
                            var23,
                            var22,
                            ThemeColors.INSTANCE.value(0.62F * var19),
                            0.0F,
                            0.0F,
                            0.0F,
                            0,
                            0.0F,
                            992,
                            null);
                }

                if (configShareManagingExisting) {
                    ClickGuiScreenPopupRect var40 = INSTANCE.configShareRevokeButtonBounds(var21);
                    Map var43 = (Map) configShareRevokeHoverAnimations;
                    CharSequence var46 = (CharSequence) var16.getId();
                    Object var51;
                    if (StringsKt.isBlank(var46)) {
                        boolean var29 = false;
                        var51 = var16.getKey();
                    } else {
                        var51 = var46;
                    }

                    Object var47 = var51;
                    boolean var48 = false;
                    Object var30 = var43.get(var47);
                    if (var30 == null) {
                        boolean var31 = false;
                        AnimationUtil var49 = new AnimationUtil(0.0F, 1, null);
                        var43.put(var47, var49);
                        var51 = var49;
                    } else {
                        var51 = var30;
                    }

                    AnimationUtil copyAnimation = (AnimationUtil) var51;
                    float var10001 = var40.contains(var4, var5) ? 1.0F : 0.0F;
                    Easings var44 = Easings.INSTANCE;
                    float var42 =
                            RangesKt.coerceIn(
                                    copyAnimation.animate(
                                            var10001,
                                            170.0F,
                                            new StandardDecelerateEasingAdapter(var44)),
                                    0.0F,
                                    1.0F);
                    float var45 = 5.7F;
                    MsdfFont.drawCenteredText$default(
                            FontRegistry.INSTANCE.getICON().priority(INSTANCE.textPipeline()),
                            "i",
                            var40.getX() + var40.getWidth() * 0.5F,
                            var40.getY()
                                    + (var40.getHeight()
                                                    - FontRegistry.INSTANCE
                                                            .getICON()
                                                            .getHeight(var45))
                                            * 0.5F,
                            var45,
                            RenderColors.INSTANCE.interpolateColor(
                                    ThemeColors.INSTANCE.value(0.72F * var19),
                                    ThemeColors.INSTANCE.title(var19),
                                    var42),
                            0.0F,
                            32,
                            null);
                }
            }
        }

        float var32 = RangesKt.coerceIn((var3 - 0.25F) / 0.75F, 0.0F, 1.0F);
        if (var32 > 0.001F) {
            ClickGuiScreenPopupRect var33 = this.configShareCopyButtonBounds(var1);
            AnimationUtil var54 = configShareCopyHoverAnimation;
            float var56 = var33.contains(var4, var5) ? 1.0F : 0.0F;
            Easings var35 = Easings.INSTANCE;
            float var34 =
                    RangesKt.coerceIn(
                            var54.animate(
                                    var56, 170.0F, new StandardDecelerateEasingAdapter(var35)),
                            0.0F,
                            1.0F);
            this.renderConfigShareCopyButton(var33, var2 * var32, var34);
            if (configShareManagingExisting) {
                ClickGuiScreenPopupRect var36 = this.configShareMoreButtonBounds(var1);
                var54 = configShareMoreHoverAnimation;
                var56 = var36.contains(var4, var5) ? 1.0F : 0.0F;
                Easings var38 = Easings.INSTANCE;
                float var37 =
                        RangesKt.coerceIn(
                                var54.animate(
                                        var56, 170.0F, new StandardDecelerateEasingAdapter(var38)),
                                0.0F,
                                1.0F);
                renderConfigKeyButton$default(
                        this, var36, "Создать ещё", true, var2 * var32, false, var37, 16, null);
            }
        }
    }

    private final boolean isEventsCategory(ModuleCategory var1) {
        return Intrinsics.areEqual(var1, ModuleCategories.getEVENTS());
    }

    private final void selectCategory(ModuleCategory var1) {
        if (categoryTransition.getNext() == null) {
            ModuleCategory var2 =
                    pageState.selectCategory(
                            Intrinsics.areEqual(var1, ModuleCategories.getCONFIGS())
                                    ? (configsCategoryComponent.isCloudPage()
                                            ? ModuleCategories.getCLOUD_CONFIGS()
                                            : ModuleCategories.getLOCAL_CONFIGS())
                                    : var1);
            if (categoryTransition.select(var2)) {
                closeConfigKeyPopup$default(this, false, 1, null);
                closeConfigCreatePopup$default(this, false, 1, null);
                if (this.isConfigCategory(var2)) {
                    configsCategoryComponent.showPage(
                            Intrinsics.areEqual(var2, ModuleCategories.getCLOUD_CONFIGS()));
                    configsCategoryComponent.resetScroll();
                } else if (this.isPointsCategory(var2)) {
                    pointsCategoryComponent.resetScroll();
                } else if (this.isFriendsCategory(var2)) {
                    friendsCategoryComponent.resetScroll();
                } else if (this.isEventsCategory(var2)) {
                    eventsCategoryComponent.resetScroll();
                } else {
                    AvatarCategoryComponent var10000 =
                            (AvatarCategoryComponent) categoryComponents.get(var2);
                    if (var10000 != null) {
                        var10000.resetScroll();
                    }
                }

                this.clearCategoryInputFocus();
                draggingScrollBar = false;
                scrollBarGrabOffset = 0.0F;
            }
        }
    }

    private final void saveConfigToCloud(String var1) {
        if (!configCloudSaveSubmitting) {
            CloudConfigOrigin var2 = ConfigManager.INSTANCE.getCloudOrigin(var1);
            if (var2 != null ? !var2.getOwned() : false) {
                if (configCreatePopupOpen && configCreateCloudSaveMode) {
                    configCreateStatusText = "Чужой конфиг нельзя сохранить";
                }
            } else {
                boolean var3 =
                        configCreatePopupOpen
                                && configCreateCloudSaveMode
                                && StringsKt.equals(configCreateText, var1, true);
                if (var3) {
                    configCloudSaveSubmitting = true;
                    configCreateStatusText = null;
                }

                configCloudSaveRequestId++;
                int var4 = configCloudSaveRequestId;
                CloudConfigService.INSTANCE
                        .saveOwned(var1)
                        .whenComplete(
                                rain$futureAdapter$saveConfigToCloud(
                                        (Function2<OwnedCloudConfig, Throwable, Unit>)
                                                (rain$saveValue, rain$saveError) ->
                                                        ClickGuiScreen.saveConfigToCloud$lambda$0(
                                                                var3,
                                                                var4,
                                                                var1,
                                                                rain$saveValue,
                                                                rain$saveError)));
            }
        }
    }

    static {
        INSTANCE = new ClickGuiScreen();
        logger = LoggerFactory.getLogger("Rain Config UI");
        configKeyPattern =
                new Regex("^RAIN-CONFIG-[A-HJ-NP-Z2-9]{4}-[A-HJ-NP-Z2-9]{4}-[A-HJ-NP-Z2-9]{4}$");
        int[] var0 = new int[] {2, 4, 9};
        avatarPopupGroupStarts = var0;
        uiPadding = 5.0F;
        topBarHeight = 27.0F;
        maxModuleSearchLength = 12;
        Iterable var13 = (Iterable) CategoryPage.getEntries();
        boolean var1 = false;
        Iterable var2 = var13;
        Collection var3 = (Collection) (new ArrayList());
        boolean var4 = false;

        for (Object var6 : var2) {
            CategoryPage var7 = (CategoryPage) var6;
            boolean var8 = false;
            Iterable var77 = (Iterable) var7.getCategories();
            CollectionsKt.addAll(var3, var77);
        }

        var var14 = (Iterable & List) var3;
        var1 = false;
        var2 = var14;
        var3 = (Collection) (new ArrayList());
        var4 = false;

        for (Object var72 : var2) {
            ModuleCategory var78 = (ModuleCategory) var72;
            boolean var84 = false;
            Iterable var79 =
                    (Iterable)
                            CollectionsKt.plus(
                                    (Collection) CollectionsKt.listOf(var78),
                                    (Iterable) var78.getSubcategories());
            CollectionsKt.addAll(var3, var79);
        }

        menuCategories = (List<ModuleCategory>) var3;
        categoryTransition = new SelectionTransition(CollectionsKt.firstOrNull(menuCategories));
        categoryContentAlpha = 1.0F;
        categoryShiftDistance = 17.0F;
        pageState = new PanelPageState();
        Iterable var15 = (Iterable) CategoryPage.getEntries();
        var1 = false;
        LinkedHashMap var44 =
                new LinkedHashMap(
                        RangesKt.coerceAtLeast(
                                MapsKt.mapCapacity(
                                        CollectionsKt.collectionSizeOrDefault(var15, 10)),
                                16));
        Iterable var58 = var15;
        Map var63 = (Map) var44;
        boolean var68 = false;

        for (Object var80 : var58) {
            CategoryPage var85 = (CategoryPage) var80;
            Object var11 = var80;
            Map var10 = var63;
            boolean var9 = false;
            AnimatedList var12 = new AnimatedList(240.0F, 240.0F);
            var10.put(var11, var12);
        }

        categoryListAnimations = var63;
        categoryDropdownStates = MapsKt.emptyMap();
        subcategorySelections = new HashMap();
        subcategoryIndicatorPositions = new HashMap();
        subcategoryIndicatorAlphas = new HashMap();
        pagesComponent = new ModuleComponent(INSTANCE, ClickGuiScreen::pagesComponent$lambda$0);
        Iterable var16 = (Iterable) menuCategories;
        var1 = false;
        var2 = var16;
        var3 = (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10)));
        var4 = false;

        for (Object var74 : var2) {
            ModuleCategory var81 = (ModuleCategory) var74;
            Collection var90 = var3;
            boolean var86 = false;
            var90.add(
                    new CategoryComponent(
                            var81, () -> ClickGuiScreen.components$lambda$0$0(var81)));
        }

        components = (List<CategoryComponent>) var3;
        Iterable var17 = (Iterable) menuCategories;
        var1 = false;
        var2 = var17;
        var3 = (Collection) (new ArrayList());
        var4 = false;

        for (Object var75 : var2) {
            ModuleCategory var82 = (ModuleCategory) var75;
            boolean var87 = false;
            if (var82.getSubcategories().isEmpty()
                    && !INSTANCE.isConfigCategory(var82)
                    && !Intrinsics.areEqual(var82, ModuleCategories.getPOINTS())
                    && !Intrinsics.areEqual(var82, ModuleCategories.getFRIENDS())
                    && !Intrinsics.areEqual(var82, ModuleCategories.getEVENTS())) {
                var3.add(var75);
            }
        }

        var var18 = (Iterable & List) var3;
        var1 = false;
        LinkedHashMap var47 =
                new LinkedHashMap(
                        RangesKt.coerceAtLeast(
                                MapsKt.mapCapacity(
                                        CollectionsKt.collectionSizeOrDefault(var18, 10)),
                                16));
        Iterable var61 = var18;
        Map var66 = (Map) var47;
        var68 = false;

        for (Object var83 : var61) {
            ModuleCategory var88 = (ModuleCategory) var83;
            Object var92 = var83;
            Map var91 = var66;
            boolean var89 = false;
            AvatarCategoryComponent var93 =
                    new AvatarCategoryComponent(
                            var88, INSTANCE.getPanelWidth(), INSTANCE.getModuleStartOffset());
            var91.put(var92, var93);
        }

        categoryComponents = var66;
        configsCategoryComponent =
                new ConfigCategoryComponent(
                        INSTANCE.getPanelWidth(),
                        INSTANCE.getModuleStartOffset(),
                        new ClickGuiScreenOpenConfigShareModalAdapter(INSTANCE),
                        new ClickGuiScreenUpdateExistingConfigAdapter(INSTANCE),
                        new ClickGuiScreenOpenExistingConfigCloudSaveAdapter(INSTANCE),
                        new ClickGuiScreenDeleteOwnedCloudConfigAdapter(INSTANCE),
                        new ClickGuiScreenDeleteReceivedCloudConfigAdapter(INSTANCE),
                        new ClickGuiScreenHandleConfigPageChangedAdapter(INSTANCE));
        pointsCategoryComponent =
                new WaypointCategoryComponent(
                        INSTANCE.getPanelWidth(), INSTANCE.getModuleStartOffset());
        friendsCategoryComponent =
                new FriendsCategoryComponent(
                        INSTANCE.getPanelWidth(), INSTANCE.getModuleStartOffset());
        eventsCategoryComponent =
                new EventCategoryComponent(
                        INSTANCE.getPanelWidth(),
                        INSTANCE.getModuleStartOffset(),
                        new ClickGuiScreenRequestEventAnarchyJoinAdapter(INSTANCE));
        pointsSettingsCategory =
                new ModuleCategory(
                        "Points Settings",
                        ModuleCategories.getPOINTS().getIcon(),
                        "Общие настройки меток",
                        ModuleCategories.getPOINTS().getSearchPlaceholder(),
                        ModuleCategories.getPOINTS().getSearchFieldIcon(),
                        false,
                        null,
                        false,
                        224,
                        null);
        backgroundRenderer = new UserCardRenderer(INSTANCE);
        topBarRenderer = new MenuHeaderRenderer(INSTANCE);
        scrollBarRenderer = new AnimatedScrollBar(INSTANCE);
        categoryIndicatorXAnim = new AnimationUtil(0.0F, 1, null);
        categoryIndicatorYAnim = new AnimationUtil(0.0F, 1, null);
        categoryIndicatorWAnim = new AnimationUtil(0.0F, 1, null);
        categoryIndicatorHAnim = new AnimationUtil(0.0F, 1, null);
        openAnimation = new AnimationUtil(0.0F, 1, null);
        configKeyPopupAnimation = new AnimationUtil(0.0F, 1, null);
        configKeyPopupHeightAnimation = new AnimationUtil(77.0F);
        configKeyUploadAnimation = new AnimationUtil(0.0F, 1, null);
        configKeyInputFocusAnimation = new AnimationUtil(0.0F, 1, null);
        configKeyStatusTransition = new AnimatedText(0.0F, 0.0F, 3, null);
        configKeyUploadHoverAnimation = new AnimationUtil(0.0F, 1, null);
        configKeyCancelHoverAnimation = new AnimationUtil(0.0F, 1, null);
        configCreatePopupAnimation = new AnimationUtil(0.0F, 1, null);
        configCreatePopupHeightAnimation = new AnimationUtil(77.0F);
        configCreateButtonAnimation = new AnimationUtil(0.0F, 1, null);
        configCreateInputFocusAnimation = new AnimationUtil(0.0F, 1, null);
        configCreateStatusTransition = new AnimatedText(0.0F, 0.0F, 3, null);
        configCreateConfirmHoverAnimation = new AnimationUtil(0.0F, 1, null);
        configCreateCancelHoverAnimation = new AnimationUtil(0.0F, 1, null);
        configShareModalAnimation = new AnimationUtil(0.0F, 1, null);
        configShareModalHeightAnimation = new AnimationUtil(76.0F);
        configShareResultsAnimation = new AnimationUtil(0.0F, 1, null);
        configShareInfinityAnimation = new AnimationUtil(0.0F, 1, null);
        configShareActivationsFocusAnimation = new AnimationUtil(0.0F, 1, null);
        configShareCopyFeedbackAnimation = new AnimationUtil(0.0F, 1, null);
        configShareButtonTextTransition = new AnimatedText(0.0F, 0.0F, 3, null);
        configShareTitleTransition = new AnimatedText(0.0F, 0.0F, 3, null);
        configShareLoadingAnimation = new AnimationUtil(0.0F, 1, null);
        configShareKeyListAnimations = new AnimatedList(0.0F, 0.0F, 3, null);
        configShareInfinityHoverAnimation = new AnimationUtil(0.0F, 1, null);
        configShareCreateHoverAnimation = new AnimationUtil(0.0F, 1, null);
        configShareCopyHoverAnimation = new AnimationUtil(0.0F, 1, null);
        configShareMoreHoverAnimation = new AnimationUtil(0.0F, 1, null);
        configShareRevokeHoverAnimations = new HashMap();
        eventServerConfirmAnimation = new AnimationUtil(0.0F, 1, null);
        eventServerConfirmAcceptHoverAnimation = new AnimationUtil(0.0F, 1, null);
        eventServerConfirmCancelHoverAnimation = new AnimationUtil(0.0F, 1, null);
        avatarPopupAnimation = new AnimationUtil(0.0F, 1, null);
        avatarPopupGlowLevelProgress =
                ClickGuiSettings.INSTANCE.getGlowLevelSetting().isVisible() ? 1.0F : 0.0F;
        avatarPopupGlowLevelAnimation = new AnimationUtil(avatarPopupGlowLevelProgress);
        avatarHoverAnimation = new AnimationUtil(0.0F, 1, null);
        avatarPopupCloseHoverAnimation = new AnimationUtil(0.0F, 1, null);
        themeColorPicker = new ThemePicker();
        themeColorHoverAnimation = new AnimationUtil(0.0F, 1, null);
        themeColorTextTransition = new AnimatedText(240.0F, 1.2F);
        SliderSettingComponent var19 =
                new SliderSettingComponent(ClickGuiSettings.INSTANCE.getScaleSetting());
        SliderSettingComponent var34 = var19;
        boolean var48 = false;
        var34.setApplyOnRelease(true);
        var34.setDrawBackground(false);
        var34.setCompactStyle(true);
        var34.setUseMediumFont(true);
        var34.setLeadingIcon("F");
        var34.setLeadingIconFont(FontRegistry.INSTANCE.getICON());
        var34.setCustomName("Размер гуи");
        var34.setShowPercent(true);
        var34.setGrayStyle(true);
        avatarPopupGuiScaleComponent = var19;
        SliderSettingComponent var20 =
                new SliderSettingComponent(ClickGuiSettings.INSTANCE.getHudScaleSetting());
        SliderSettingComponent var35 = var20;
        boolean var49 = false;
        var35.setDrawBackground(false);
        var35.setCompactStyle(true);
        var35.setUseMediumFont(true);
        var35.setLeadingIcon("G");
        var35.setLeadingIconFont(FontRegistry.INSTANCE.getICON());
        var35.setCustomName("Размер худа");
        var35.setShowPercent(true);
        var35.setGrayStyle(true);
        avatarPopupHudScaleComponent = var20;
        BindSettingComponent var21 =
                new BindSettingComponent(
                        ClickGuiSettings.INSTANCE.getEmoteWheelKeySetting(), true, "o");
        BindSettingComponent var36 = var21;
        boolean var50 = false;
        var36.setDrawBackground(false);
        var36.setGrayStyle(true);
        avatarPopupEmoteBindComponent = var21;
        BindSettingComponent var22 =
                new BindSettingComponent(ClickGuiSettings.INSTANCE.getOpenKeySetting(), true, "i");
        BindSettingComponent var37 = var22;
        boolean var51 = false;
        var37.setDrawBackground(false);
        var37.setGrayStyle(true);
        avatarPopupOpenGuiBindComponent = var22;
        BooleanSettingComponent var23 =
                new BooleanSettingComponent(ClickGuiSettings.INSTANCE.getGlowSetting());
        BooleanSettingComponent var38 = var23;
        boolean var52 = false;
        var38.setDrawBackground(false);
        var38.setUseMediumFont(true);
        var38.setLeadingIcon("Y");
        var38.setLeadingIconFont(FontRegistry.INSTANCE.getICON2());
        var38.setCustomName("Свечение");
        var38.setGrayStyle(true);
        avatarPopupGlowComponent = var23;
        SliderSettingComponent var24 =
                new SliderSettingComponent(ClickGuiSettings.INSTANCE.getGlowLevelSetting());
        SliderSettingComponent var39 = var24;
        boolean var53 = false;
        var39.setDrawBackground(false);
        var39.setCompactStyle(true);
        var39.setUseMediumFont(true);
        var39.setLeadingIcon("U");
        var39.setLeadingIconFont(FontRegistry.INSTANCE.getICON2());
        var39.setCustomName("Уровень");
        var39.setGrayStyle(true);
        avatarPopupGlowLevelComponent = var24;
        BooleanSettingComponent var25 =
                new BooleanSettingComponent(ClickGuiSettings.INSTANCE.getGuiBackgroundSetting());
        BooleanSettingComponent var40 = var25;
        boolean var54 = false;
        var40.setDrawBackground(false);
        var40.setUseMediumFont(true);
        var40.setLeadingIcon("f");
        var40.setLeadingIconFont(FontRegistry.INSTANCE.getICON());
        var40.setCustomName("Фон гуи");
        var40.setGrayStyle(true);
        avatarPopupGuiBackgroundComponent = var25;
        boolean var26 = RainUserDirectory.INSTANCE.isEnabled();
        avatarPopupSocialsSetting = new ClickGuiScreenInitializerSource(var26);
        BooleanSettingComponent var27 = new BooleanSettingComponent(avatarPopupSocialsSetting);
        BooleanSettingComponent var41 = var27;
        boolean var55 = false;
        var41.setDrawBackground(false);
        var41.setUseMediumFont(true);
        var41.setLeadingIcon("c");
        var41.setLeadingIconFont(FontRegistry.INSTANCE.getICON());
        var41.setCustomName("Игроки с Rain");
        var41.setGrayStyle(true);
        avatarPopupSocialsComponent = var27;
        SliderSettingComponent var28 =
                new SliderSettingComponent(
                        ClickGuiSettings.INSTANCE.getBackgroundTransparencySetting());
        SliderSettingComponent var42 = var28;
        boolean var56 = false;
        var42.setDrawBackground(false);
        var42.setCompactStyle(true);
        var42.setUseMediumFont(true);
        var42.setLeadingIcon("I");
        var42.setLeadingIconFont(FontRegistry.INSTANCE.getICON2());
        var42.setShowPercent(true);
        var42.setGrayStyle(true);
        avatarPopupTransparencyComponent = var28;
        avatarPopupGuiBackgroundAnimation =
                new AnimationUtil(ClickGuiSettings.INSTANCE.renderGuiBackground() ? 1.0F : 0.0F);
        guiBackgroundProgress = ClickGuiSettings.INSTANCE.renderGuiBackground() ? 1.0F : 0.0F;
        configKeyText = "";
        configKeyRenderedPopupHeight = 77.0F;
        configCreateText = "";
        configCreateRenderedPopupHeight = 77.0F;
        configShareActivationsText = "";
        configShareGeneratedKeys = CollectionsKt.emptyList();
        configShareRenderedModalHeight = 76.0F;
        lastRenderedScale = 1.0F;
        moduleSearchText = "";
    }

    private static final Unit submitConfigKey$lambda$0(
            int var0, ReceivedCloudConfig var1, Throwable var2) {
        MinecraftAccess.getMc()
                .execute(() -> ClickGuiScreen.submitConfigKey$lambda$0$0(var0, var2, var1));
        return Unit.INSTANCE;
    }

    private static final void loadExistingCloudKeys$lambda$1$0(
            int var0, String var1, Throwable var2, List var3, String var4, String var5) {
        if (var0 == configShareRequestId
                && configShareModalOpen
                && Intrinsics.areEqual(configShareConfigName, var1)) {
            configShareCheckingExisting = false;
            if (var2 == null
                    && ((CharSequence) configShareActivationsText).length() <= 0
                    && !configShareInfiniteActivations
                    && ((Collection) configShareGeneratedKeys).isEmpty()) {
                Intrinsics.checkNotNull(var3);
                Iterable var8 = (Iterable) var3;
                boolean var9 = false;
                Iterator var10 = var8.iterator();

                Object var10000;
                while (true) {
                    if (!var10.hasNext()) {
                        var10000 = null;
                        break;
                    }

                    Object var11 = var10.next();
                    OwnedCloudConfig var12 = (OwnedCloudConfig) var11;
                    boolean var13 = false;
                    if (!var12.getRevoked()
                            && (var5 != null
                                    ? Intrinsics.areEqual(var12.getId(), var5)
                                    : (var4 != null
                                                    && Intrinsics.areEqual(
                                                            var12.getContentHash(), var4)
                                            ? true
                                            : StringsKt.equals(var12.getName(), var1, true)))) {
                        var10000 = (OwnedCloudConfig) var11;
                        break;
                    }
                }

                var10000 = var10000;
                if ((OwnedCloudConfig) var10000 != null) {
                    OwnedCloudConfig var6 = (OwnedCloudConfig) var10000;
                    if (var4 != null && Intrinsics.areEqual(var6.getContentHash(), var4)) {
                        var8 = (Iterable) var6.getKeys();
                        ClickGuiScreen var21 = INSTANCE;
                        boolean var23 = false;
                        Iterable var25 = var8;
                        Collection var27 = (Collection) (new ArrayList());
                        boolean var29 = false;

                        for (Object var15 : var25) {
                            CloudShareKey var16 = (CloudShareKey) var15;
                            boolean var17 = false;
                            if (var21.isUsableCloudKey(var16)) {
                                var27.add(var15);
                            }
                        }

                        List var7 = CollectionsKt.take((Iterable & List) var27, 10);
                        if (!var7.isEmpty()) {
                            var8 = (Iterable) var7;
                            var9 = false;
                            Iterable var24 = var8;
                            Collection var26 =
                                    (Collection)
                                            (new ArrayList(
                                                    CollectionsKt.collectionSizeOrDefault(
                                                            var8, 10)));
                            boolean var28 = false;

                            for (Object var31 : var24) {
                                CloudShareKey var32 = (CloudShareKey) var31;
                                Collection var18 = var26;
                                boolean var33 = false;
                                var18.add(
                                        new ClickGuiScreenGeneratedConfigKey(
                                                var32.getKey(),
                                                var32.getMaxActivations(),
                                                var32.getRemainingActivations(),
                                                var32.getId()));
                            }

                            configShareGeneratedKeys =
                                    (List<ClickGuiScreenGeneratedConfigKey>) var26;
                            configShareManagingExisting = true;
                            configShareManagedConfigId = var6.getId();
                            AnimationUtil.animate$default(
                                    configShareResultsAnimation, 0.0F, 0.0F, null, 4, null);
                        }
                    }
                }
            }
        }
    }

    private final void renderEventServerConfirm(float var1, float var2, float var3) {
        float var10001 = eventServerConfirmOpen ? 1.0F : 0.0F;
        Easings var5 = Easings.INSTANCE;
        float var4 =
                RangesKt.coerceIn(
                        eventServerConfirmAnimation.animate(
                                var10001, 220.0F, new StandardDecelerateEasingAdapter(var5)),
                        0.0F,
                        1.0F);
        if (var4 <= 0.001F) {
            if (!eventServerConfirmOpen) {
                eventServerConfirmAnarchy = null;
            }
        } else {
            float var17 = var1 * var4;
            float var6 = 32.0F;
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.textPipeline())
                    .color(
                            new Color(
                                    0,
                                    0,
                                    0,
                                    RangesKt.coerceIn(MathKt.roundToInt(127.5F * var17), 0, 255)))
                    .round(0.0F)
                    .draw(
                            -var6,
                            -var6,
                            MinecraftAccess.getMc().getWindow().getScaledWidth() + var6 * 2.0F,
                            MinecraftAccess.getMc().getWindow().getScaledHeight() + var6 * 2.0F);
            ClickGuiScreenPopupRect var7 = this.eventServerConfirmBounds();
            ClickGuiScreenPopupRect var8 =
                    ClickGuiScreenPopupRect.copy$default(
                            var7, 0.0F, var7.getY() + (1.0F - var4) * 5.0F, 0.0F, 0.0F, 13, null);
            PanelGlowRenderer.draw$default(
                    PanelGlowRenderer.INSTANCE,
                    this.textPipeline(),
                    var8.getX(),
                    var8.getY(),
                    var8.getWidth(),
                    var8.getHeight(),
                    5.0F,
                    var17,
                    0.0F,
                    128,
                    null);
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.textPipeline())
                    .color(ThemeColors.INSTANCE.panel(var17))
                    .round(5.0F)
                    .draw(var8.getX(), var8.getY(), var8.getWidth(), var8.getHeight());
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(this.textPipeline())
                    .color(ThemeColors.INSTANCE.surface(0.04F * var17))
                    .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                    .round(5.0F)
                    .border(1.0F, ThemeColors.INSTANCE.title(0.08F * var17))
                    .draw(var8.getX(), var8.getY(), var8.getWidth(), var8.getHeight());
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                    "Вы хотите перейти на FunTime?",
                    var8.getX() + var8.getWidth() * 0.5F,
                    var8.getY() + 7.0F - 0.4F,
                    8.0F,
                    ThemeColors.INSTANCE.title(0.9F * var17),
                    0.0F,
                    32,
                    null);
            ClickGuiScreenPopupRect var9 = this.eventServerConfirmDividerBounds(var8);
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.textPipeline())
                    .color(ThemeColors.INSTANCE.title(0.1F * var17))
                    .round(0.5F)
                    .draw(var9.getX(), var9.getY(), var9.getWidth(), var9.getHeight());
            Integer var10 = eventServerConfirmAnarchy;
            String var11 =
                    var10 == null
                            ? "Вы хотите перейти на FunTime?"
                            : "Войти на анархию " + var10 + " после подключения?";
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                    var11,
                    var8.getX() + var8.getWidth() * 0.5F,
                    var9.getY() + var9.getHeight() + 5.2F,
                    5.8F,
                    ThemeColors.INSTANCE.value(0.72F * var17),
                    0.0F,
                    32,
                    null);
            ClickGuiScreenPopupRect var12 = this.eventServerConfirmAcceptBounds(var8);
            ClickGuiScreenPopupRect var13 = this.eventServerConfirmCancelBounds(var8);
            AnimationUtil var10000 = eventServerConfirmAcceptHoverAnimation;
            var10001 = var12.contains(var2, var3) ? 1.0F : 0.0F;
            Easings var15 = Easings.INSTANCE;
            float var14 =
                    RangesKt.coerceIn(
                            var10000.animate(
                                    var10001, 170.0F, new StandardDecelerateEasingAdapter(var15)),
                            0.0F,
                            1.0F);
            var10000 = eventServerConfirmCancelHoverAnimation;
            var10001 = var13.contains(var2, var3) ? 1.0F : 0.0F;
            Easings var16 = Easings.INSTANCE;
            float var18 =
                    RangesKt.coerceIn(
                            var10000.animate(
                                    var10001, 170.0F, new StandardDecelerateEasingAdapter(var16)),
                            0.0F,
                            1.0F);
            this.renderEventServerConfirmButton(var12, "Да", true, var17, var14);
            this.renderEventServerConfirmButton(var13, "Отмена", false, var17, var18);
        }
    }

    private final void selectCategoryPage(CategoryPage var1, int var2) {
        if (categoryTransition.getNext() == null) {
            pageState.selectPage(var1, var2, (ModuleCategory) categoryTransition.getCurrent());
            if (var1.getCategories().isEmpty()) {
                categoryTransition.clear();
                closeConfigKeyPopup$default(this, false, 1, null);
                closeConfigCreatePopup$default(this, false, 1, null);
                this.clearCategoryInputFocus();
                draggingScrollBar = false;
                scrollBarGrabOffset = 0.0F;
            } else {
                ModuleCategory var3 = pageState.rememberedSelection(var1);
                this.selectCategory(var3);
            }
        }
    }

    private final ClickGuiScreenPopupRect configShareModalBounds(float var1) {
        return new ClickGuiScreenPopupRect(
                MinecraftAccess.getMc().getWindow().getScaledWidth() * 0.5F - 77.5F,
                MinecraftAccess.getMc().getWindow().getScaledHeight() * 0.5F - var1 * 0.5F,
                155.0F,
                var1);
    }

    private static final void synchronizeOwnedCloudConfigs$lambda$1(
            Function2 var0, Object var1, Object var2) {
        var0.invoke(var1, var2);
    }

    private final void renderConfigShareInfinityButton(
            ClickGuiScreenPopupRect var1, float var2, float var3, float var4, float var5) {
        if (!(var1.getWidth() <= 0.01F) && !(var3 <= 0.001F)) {
            float var6 = var2 * var3;
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(this.textPipeline())
                    .color(ThemeColors.INSTANCE.surface((0.025F + 0.025F * var5) * var6))
                    .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                    .round(3.5F)
                    .border(1.0F, ThemeColors.INSTANCE.title((0.07F + 0.05F * var5) * var6))
                    .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
            if (var4 > 0.001F) {
                int var7 = RangesKt.coerceIn(MathKt.roundToInt(255.0F * var6 * var4), 0, 255);
                int var8 = RangesKt.coerceIn(MathKt.roundToInt(255.0F - 10.0F * var5), 0, 255);
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(this.textPipeline())
                        .color(new Color(var8, var8, var8, var7))
                        .round(3.5F)
                        .border(1.0F, new Color(var8, var8, var8, var7))
                        .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
            }

            float var11 = 6.5F;
            Color var12 = ThemeColors.INSTANCE.title(0.72F * var6);
            Color var9 =
                    new Color(0, 0, 0, RangesKt.coerceIn(MathKt.roundToInt(255.0F * var6), 0, 255));
            Color var10 = RenderColors.INSTANCE.interpolateColor(var12, var9, var4);
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE.getICON2().priority(this.textPipeline()),
                    "5",
                    var1.getX() + var1.getWidth() * 0.5F,
                    var1.getY()
                            + (var1.getHeight() - FontRegistry.INSTANCE.getICON2().getHeight(var11))
                                    * 0.5F,
                    var11,
                    var10,
                    0.0F,
                    32,
                    null);
        }
    }

    private final String configCloudSaveValidationError() {
        String var1 = StringsKt.trim((CharSequence) configCreateText).toString();
        if (((CharSequence) var1).length() == 0) {
            return "Введите название";
        }

        if (configCloudSaveSubmitting) {
            return "Сохранение уже выполняется";
        }

        if (!ConfigManager.INSTANCE.isValidName(var1)) {
            return "Неверное название";
        }

        Iterable var3 = (Iterable) ConfigManager.INSTANCE.getVisibleConfigs();
        boolean var4 = false;
        Iterator var5 = var3.iterator();

        Object var10000;
        while (true) {
            if (var5.hasNext()) {
                Object var6 = var5.next();
                ConfigEntry var7 = (ConfigEntry) var6;
                boolean var8 = false;
                if (!StringsKt.equals(var7.getName(), var1, true)) {
                    continue;
                }

                var10000 = var6;
                break;
            }

            var10000 = null;
            break;
        }

        ConfigEntry var2 = (ConfigEntry) var10000;
        if (configCloudSaveExistingMode) {
            String var9;
            if (var2 == null) {
                var9 = "Конфиг не найден";
            } else {
                CloudConfigOrigin var10 = var2.getCloudOrigin();
                var9 = (var10 != null ? !var10.getOwned() : false) ? "Чужой Cloud-конфиг" : null;
            }

            return var9;
        } else {
            return var2 != null && var2.getCloudOrigin() == null
                    ? null
                    : (var2 != null
                            ? "Такой конфиг уже есть в Cloud"
                            : (ConfigManager.INSTANCE.canCreate(var1)
                                            && ConfigManager.INSTANCE.canCreateFromCurrent()
                                    ? null
                                    : "Нельзя создать конфиг"));
        }
    }

    private final ClickGuiScreenPopupRect eventServerConfirmCancelBounds(
            ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 = this.eventServerConfirmAcceptBounds(var1);
        return new ClickGuiScreenPopupRect(
                var2.getX() + var2.getWidth() + 5.0F,
                var2.getY(),
                var2.getWidth(),
                var2.getHeight());
    }

    private final void openConfigShareModal(String var1) {
        configShareConfigName = var1;
        configShareActivationsText = "";
        configShareGeneratedKeys = CollectionsKt.emptyList();
        configShareInfiniteActivations = false;
        configShareRenderedModalHeight = 54.0F;
        configShareInfinityProgress = 0.0F;
        configShareCopiedAtMs = 0L;
        configShareSubmitting = false;
        configShareCheckingExisting = true;
        configShareErrorText = null;
        configShareManagingExisting = false;
        configShareManagedConfigId = null;
        configShareRequestId++;
        int var2 = configShareRequestId;
        configShareFocusedField = null;
        AnimationUtil.animate$default(configShareModalHeightAnimation, 54.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configShareResultsAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configShareInfinityAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(
                configShareActivationsFocusAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configShareCopyFeedbackAnimation, 0.0F, 0.0F, null, 4, null);
        configShareModalOpen = true;
        closeConfigKeyPopup$default(this, false, 1, null);
        closeConfigCreatePopup$default(this, false, 1, null);
        this.setAvatarPopupOpen(false);
        searchFocused = false;
        topBarTextSelected = false;
        this.loadExistingCloudKeys(var1, var2);
    }

    private final void renderConfigKeyButton(
            ClickGuiScreenPopupRect var1,
            String var2,
            boolean var3,
            float var4,
            boolean var5,
            float var6) {
        float var7 = 6.2F;
        float var10000;
        if (var5) {
            float var10001 = var3 ? 1.0F : 0.0F;
            Easings var9 = Easings.INSTANCE;
            var10000 =
                    RangesKt.coerceIn(
                            configKeyUploadAnimation.animate(
                                    var10001, 220.0F, new StandardDecelerateEasingAdapter(var9)),
                            0.0F,
                            1.0F);
        } else {
            var10000 = 0.0F;
        }

        float var8 = var10000;
        float var20 = (var5 ? 0.025F : (var3 ? 0.065F : 0.025F)) + 0.025F * var6;
        float var10 = (var5 ? 0.055F : (var3 ? 0.11F : 0.055F)) + 0.05F * var6;
        float var11 = (var5 ? 0.42F : (var3 ? 0.86F : 0.42F)) + 0.1F * var6;
        int var12 = RangesKt.coerceIn(MathKt.roundToInt(var4 * 255.0F), 0, 255);
        Color var13 = ThemeColors.INSTANCE.surface(var20 * var4);
        Color var14 = ThemeColors.INSTANCE.title(var10 * var4);
        Color var15 = ThemeColors.INSTANCE.title(var11 * var4);
        Color var16 =
                RenderColors.INSTANCE.interpolateColor(var15, new Color(0, 0, 0, var12), var8);
        float var17 =
                var1.getX()
                        + (var1.getWidth()
                                        - MsdfFont.getWidth$default(
                                                FontRegistry.INSTANCE.getGS_MEDIUM(),
                                                var2,
                                                var7,
                                                0.0F,
                                                4,
                                                null))
                                * 0.5F;
        float var18 = var1.getY() + (var1.getHeight() - var7) * 0.46F;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.textPipeline())
                .color(var13)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .round(3.5F)
                .border(1.0F, var14)
                .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        if (var8 > 0.001F) {
            int var19 = RangesKt.coerceIn(MathKt.roundToInt(255.0F - 10.0F * var6), 0, 255);
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.textPipeline())
                    .color(
                            new Color(
                                    var19,
                                    var19,
                                    var19,
                                    RangesKt.coerceIn(MathKt.roundToInt(var12 * var8), 0, 255)))
                    .round(3.5F)
                    .border(
                            1.0F,
                            new Color(
                                    var19,
                                    var19,
                                    var19,
                                    RangesKt.coerceIn(MathKt.roundToInt(var12 * var8), 0, 255)))
                    .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        }

        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                var2,
                var17,
                var18,
                var7,
                var16,
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
    }

    private final void handleModuleSearchInput(int var1) {
        if (this.isCtrlDown() && var1 == 65) {
            this.selectTopBarText(moduleSearchText);
        } else {
            switch (var1) {
                case 32:
                    this.commitModuleSearch(" ");
                    return;
                case 257:
                case 335:
                    searchFocused = false;
                    topBarTextSelected = false;
                    return;
                case 259:
                    if (topBarTextSelected) {
                        this.updateModuleSearchText("");
                        return;
                    } else {
                        if (((CharSequence) moduleSearchText).length() > 0) {
                            if (this.isCtrlDown()) {
                                int var3 = moduleSearchText.length();

                                while (var3 > 0
                                        && CharsKt.isWhitespace(
                                                moduleSearchText.charAt(var3 + -1))) {
                                    var3--;
                                }

                                while (var3 > 0
                                        && !CharsKt.isWhitespace(
                                                moduleSearchText.charAt(var3 + -1))) {
                                    var3--;
                                }

                                String var4 = moduleSearchText.substring(0, var3);
                                Intrinsics.checkNotNullExpressionValue(var4, "substring(...)");
                                this.updateModuleSearchText(var4);
                            } else {
                                this.updateModuleSearchText(
                                        StringsKt.dropLast(moduleSearchText, 1));
                            }
                        }

                        return;
                    }
                case 261:
                    this.updateModuleSearchText("");
                    return;
                default:
                    String var10000 = GLFW.glfwGetKeyName(var1, 0);
                    if (var10000 != null) {
                        String var2 = var10000;
                        if (var2.length() == 1) {
                            String var10001 = var2.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
                            this.commitModuleSearch(var10001);
                        }
                    }
            }
        }
    }

    private final boolean isConfigCategory(ModuleCategory var1) {
        return Intrinsics.areEqual(var1, ModuleCategories.getCONFIGS())
                || Intrinsics.areEqual(var1, ModuleCategories.getLOCAL_CONFIGS())
                || Intrinsics.areEqual(var1, ModuleCategories.getCLOUD_CONFIGS());
    }

    public void init() {
        Menu3DModule.INSTANCE.onMenuOpened();
        closing = false;
        configKeyPopupOpen = false;
        configKeyInputFocused = false;
        configKeyText = "";
        configKeyTextSelected = false;
        configKeySubmitting = false;
        configKeyStatusText = null;
        int var1 = configKeyRequestId++;
        configKeyRenderedPopupHeight = 77.0F;
        configCreatePopupOpen = false;
        configCreateCloudSaveMode = false;
        configCloudSaveExistingMode = false;
        configCloudSaveSubmitting = false;
        var1 = configCloudSaveRequestId++;
        configCreateUnloadPrompt = false;
        configCreateInputFocused = false;
        configCreateText = "";
        configCreateTextSelected = false;
        configCreateStatusText = null;
        configCreateRenderedPopupHeight = 77.0F;
        configShareModalOpen = false;
        configShareConfigName = null;
        configShareFocusedField = null;
        configShareActivationsText = "";
        configShareGeneratedKeys = CollectionsKt.emptyList();
        configShareInfiniteActivations = false;
        configShareRenderedModalHeight = 76.0F;
        configShareInfinityProgress = 0.0F;
        configShareCopiedAtMs = 0L;
        configShareSubmitting = false;
        configShareCheckingExisting = false;
        configShareErrorText = null;
        configShareManagingExisting = false;
        configShareManagedConfigId = null;
        var1 = configShareRequestId++;
        eventServerConfirmOpen = false;
        eventServerConfirmAnarchy = null;
        this.setAvatarPopupOpen(false);
        this.clearAvatarPopupBindCapture();
        AnimationUtil.animate$default(openAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configKeyPopupAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configKeyPopupHeightAnimation, 77.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configKeyUploadAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configKeyInputFocusAnimation, 0.0F, 0.0F, null, 4, null);
        configKeyStatusTransition.reset();
        AnimationUtil.animate$default(configKeyUploadHoverAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configKeyCancelHoverAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configCreatePopupAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configCreatePopupHeightAnimation, 77.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configCreateButtonAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configCreateInputFocusAnimation, 0.0F, 0.0F, null, 4, null);
        configCreateStatusTransition.reset();
        AnimationUtil.animate$default(configCreateConfirmHoverAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configCreateCancelHoverAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configShareModalAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configShareModalHeightAnimation, 76.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configShareResultsAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configShareInfinityAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(
                configShareActivationsFocusAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configShareCopyFeedbackAnimation, 0.0F, 0.0F, null, 4, null);
        configShareButtonTextTransition.reset();
        configShareTitleTransition.reset();
        AnimationUtil.animate$default(configShareLoadingAnimation, 0.0F, 0.0F, null, 4, null);
        configShareKeyListAnimations.clear();
        AnimationUtil.animate$default(configShareInfinityHoverAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configShareCreateHoverAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configShareCopyHoverAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(configShareMoreHoverAnimation, 0.0F, 0.0F, null, 4, null);
        configShareRevokeHoverAnimations.clear();
        AnimationUtil.animate$default(eventServerConfirmAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(
                eventServerConfirmAcceptHoverAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(
                eventServerConfirmCancelHoverAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(avatarPopupAnimation, 0.0F, 0.0F, null, 4, null);
        avatarPopupGlowLevelProgress =
                AnimationUtil.animate$default(
                        avatarPopupGlowLevelAnimation,
                        ClickGuiSettings.INSTANCE.getGlowLevelSetting().isVisible() ? 1.0F : 0.0F,
                        0.0F,
                        null,
                        4,
                        null);
        AnimationUtil.animate$default(avatarHoverAnimation, 0.0F, 0.0F, null, 4, null);
        AnimationUtil.animate$default(avatarPopupCloseHoverAnimation, 0.0F, 0.0F, null, 4, null);
        this.clearAvatarPopupBindCapture();
    }

    private final void renderBackdrop(float var1, float var2) {
        float var3 = RangesKt.coerceIn(0.38F * var1 * var2, 0.0F, 1.0F);
        if (!(var3 <= 0.0F)) {
            float var4 = 32.0F;
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.rectPipeline())
                    .color(new Color(0, 0, 0, RangesKt.coerceIn((int) (var3 * 255.0F), 0, 255)))
                    .round(0.0F)
                    .draw(
                            -var4,
                            -var4,
                            MinecraftAccess.getMc().getWindow().getScaledWidth() + var4 * 2.0F,
                            MinecraftAccess.getMc().getWindow().getScaledHeight() + var4 * 2.0F);
        }
    }

    private final void closeConfigCreatePopup(boolean var1) {
        int var2 = configCloudSaveRequestId++;
        configCreatePopupOpen = false;
        configCreateCloudSaveMode = false;
        configCloudSaveExistingMode = false;
        configCloudSaveSubmitting = false;
        configCreateUnloadPrompt = false;
        configCreateInputFocused = false;
        configCreateTextSelected = false;
        if (var1) {
            configCreateText = "";
            configCreateStatusText = null;
            AnimationUtil.animate$default(configCreateButtonAnimation, 0.0F, 0.0F, null, 4, null);
        }
    }

    private final ClickGuiScreenPopupRect configShareGeneratedKeyBounds(
            ClickGuiScreenPopupRect var1, int var2) {
        ClickGuiScreenPopupRect var3 = this.configShareDividerBounds(var1);
        return new ClickGuiScreenPopupRect(
                var1.getX() + 7.0F,
                var3.getY() + var3.getHeight() + 5.0F + var2 * 15.0F,
                var1.getWidth() - 14.0F,
                13.0F);
    }

    @NotNull
    public ClientRenderPipeline iconsPipeline() {
        return ClientRenderPipeline.GUI_SPECIAL;
    }

    private final void renderAvatarPopupThemeSetting(
            ClickGuiScreenPopupRect var1,
            ClickGuiScreenAvatarPopupMetrics var2,
            float var3,
            int var4,
            int var5) {
        float var6 = var2.scaled(7.8F);
        float var7 = var1.getX() + var2.scaled(5.0F);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON2().priority(this.iconsPipeline()),
                "r",
                var7,
                var1.getY() + var2.scaled(4.35F),
                var6,
                ThemeColors.INSTANCE.icon(var3 * 0.92F),
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                "Theme",
                var7 + var6 + var2.scaled(4.6F),
                var1.getY() + var2.scaled(4.05F),
                var2.scaled(6.4F),
                ThemeColors.INSTANCE.value(var3 * 0.92F),
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        boolean var8 = this.avatarPopupThemeActionBounds(var1, var2).contains(var4, var5);
        float var10001 = !var8 && !themeColorPicker.isOpen() ? 0.0F : 1.0F;
        Easings var10 = Easings.INSTANCE;
        float var9 =
                RangesKt.coerceIn(
                        themeColorHoverAnimation.animate(
                                var10001, 150.0F, new StandardDecelerateEasingAdapter(var10)),
                        0.0F,
                        1.0F);
        float var21 = var2.scaled(4.3F + 0.35F * var9);
        float var11 = var1.getX() + var1.getWidth() - var2.scaled(9.3F);
        float var12 = var1.getY() + var1.getHeight() * 0.5F;
        float var13 = var2.scaled(5.8F);
        Iterable var14 =
                (Iterable)
                        themeColorTextTransition.update(
                                ClientTheme.hex$default(ClientTheme.INSTANCE, null, 1, null));
        boolean var15 = false;

        for (Object var17 : var14) {
            AnimatedTextLayer var18 = (AnimatedTextLayer) var17;
            boolean var19 = false;
            float var20 =
                    var11
                            - var2.scaled(9.3F)
                            - MsdfFont.getWidth$default(
                                    FontRegistry.INSTANCE.getGS_MEDIUM(),
                                    var18.getText(),
                                    var13,
                                    0.0F,
                                    4,
                                    null);
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(INSTANCE.textPipeline()),
                    var18.getText(),
                    var20,
                    var1.getY() + var2.scaled(4.35F + var18.getOffsetY()),
                    var13,
                    ThemeColors.INSTANCE.value(var3 * var18.getAlpha() * (0.82F + 0.18F * var9)),
                    0.0F,
                    0.0F,
                    0.0F,
                    0,
                    0.0F,
                    992,
                    null);
        }

        float var22 = RangesKt.coerceAtLeast(var21 - 1.0F, 0.0F);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .round(var22)
                .color(RenderColors.INSTANCE.setAlpha(ClientTheme.INSTANCE.getDisplayColor(), var3))
                .border(
                        var2.scaled(1.2F),
                        ThemeColors.INSTANCE.title(var3 * (0.24F + 0.32F * var9)))
                .draw(var11 - var21, var12 - var21, var21 * 2.0F, var21 * 2.0F);
    }

    private final void updateExistingConfig(String var1) {
        CloudConfigOrigin var2 = ConfigManager.INSTANCE.getCloudOrigin(var1);
        if (!ConfigManager.INSTANCE.save(var1)) {
            logger.warn("Failed to update config '{}' from current settings", var1);
        } else {
            ConfigManager.INSTANCE.refreshVisibleConfigsNow();
            logger.info("Updated config '{}' from current settings", var1);
            if (var2 != null ? var2.getOwned() : false) {
                this.openExistingConfigCloudSave(var1);
            }
        }
    }

    private static final Unit render$lambda$6$2(float var0, boolean var1) {
        friendsCategoryComponent.setScrollProgress(var0, var1);
        return Unit.INSTANCE;
    }

    private static final void deleteReceivedCloudConfig$lambda$0$0(
            Throwable var0, String var1, String var2) {
        if (var0 != null) {
            Throwable var4 = INSTANCE.unwrapAsyncError(var0);
            CloudConfigException var3 =
                    var4 instanceof CloudConfigException ? (CloudConfigException) var4 : null;
            if (!Intrinsics.areEqual(var3 != null ? var3.getCode() : null, "not_found")) {
                Logger var10000 = logger;
                Object[] var6 =
                        new Object[] {
                            var1,
                            var2,
                            INSTANCE.cloudErrorText(var0),
                            INSTANCE.unwrapAsyncError(var0)
                        };
                var10000.error(
                        "Received Cloud config removal failed: configId={}, name='{}', reason={}",
                        var6);
                return;
            }
        }

        CloudConfigOrigin var5 = ConfigManager.INSTANCE.getCloudOrigin(var2);
        if ((var5 != null ? !var5.getOwned() : false)
                && Intrinsics.areEqual(var5.getConfigId(), var1)) {
            ConfigManager.INSTANCE.remove(var2);
            ConfigManager.INSTANCE.refreshVisibleConfigsNow();
        }
    }

    private final boolean revokeCloudKeyAt(float var1, float var2, ClickGuiScreenPopupRect var3) {
        Iterable var6 = (Iterable) CollectionsKt.getIndices((Collection) configShareGeneratedKeys);
        boolean var7 = false;
        Iterator var8 = var6.iterator();

        Object var10000;
        while (true) {
            if (var8.hasNext()) {
                Object var9 = var8.next();
                int var10 = ((Number) var9).intValue();
                boolean var11 = false;
                ClickGuiScreenPopupRect var12 = INSTANCE.configShareGeneratedKeyBounds(var3, var10);
                if (!INSTANCE.configShareRevokeButtonBounds(var12).contains(var1, var2)) {
                    continue;
                }

                var10000 = (Integer) var9;
                break;
            }

            var10000 = null;
            break;
        }

        var10000 = var10000;
        if (var10000 != null) {
            int var4 = ((Integer) var10000).intValue();
            ClickGuiScreenGeneratedConfigKey var5 =
                    (ClickGuiScreenGeneratedConfigKey) configShareGeneratedKeys.get(var4);
            if (StringsKt.isBlank((CharSequence) var5.getId())) {
                return true;
            }

            configShareRequestId++;
            int var13 = configShareRequestId;
            java.util.concurrent.CompletableFuture<Unit> revokeRequest =
                    CloudConfigService.INSTANCE.revokeKey(var5.getId());
            Function2<Unit, Throwable, Unit> revokeCallback =
                    (result, error) ->
                            ClickGuiScreen.revokeCloudKeyAt$lambda$1(var13, var5, result, error);
            java.util.function.BiConsumer<Object, Object> revokeRequestCompletion =
                    (Object result, Object error) ->
                            ClickGuiScreen.revokeCloudKeyAt$lambda$2(revokeCallback, result, error);
            revokeRequest.whenComplete(revokeRequestCompletion);
            return true;
        } else {
            return false;
        }
    }

    private final ClickGuiScreenPopupRect configKeyCancelButtonBounds(
            ClickGuiScreenPopupRect var1) {
        ClickGuiScreenPopupRect var2 = this.configKeyUploadButtonBounds(var1);
        return new ClickGuiScreenPopupRect(
                var2.getX() + var2.getWidth() + 5.0F,
                var2.getY(),
                var2.getWidth(),
                var2.getHeight());
    }

    private final void requestEventAnarchyJoin(int var1) {
        if (ServerContext.INSTANCE.isFunTime()) {
            ClientPlayNetworkHandler var10000 = MinecraftAccess.getMc().getNetworkHandler();
            if (var10000 != null) {
                var10000.sendChatCommand("an" + var1);
            }
        } else {
            eventServerConfirmAnarchy = var1;
            eventServerConfirmOpen = true;
            AnimationUtil.animate$default(
                    eventServerConfirmAcceptHoverAnimation, 0.0F, 0.0F, null, 4, null);
            AnimationUtil.animate$default(
                    eventServerConfirmCancelHoverAnimation, 0.0F, 0.0F, null, 4, null);
            this.setAvatarPopupOpen(false);
            searchFocused = false;
            topBarTextSelected = false;
            this.clearCategoryInputFocus();
        }
    }

    private final void renderConfigShareCreateButton(
            ClickGuiScreenPopupRect var1, float var2, float var3) {
        int var4 = RangesKt.coerceIn(MathKt.roundToInt(var2 * 255.0F), 0, 255);
        int var5 = RangesKt.coerceIn(MathKt.roundToInt(255.0F - 10.0F * var3), 0, 255);
        String var10000;
        if (configShareSubmitting) {
            var10000 = "...";
        } else if (configShareErrorText != null) {
            var10000 = configShareErrorText;
            Intrinsics.checkNotNull(configShareErrorText);
        } else {
            var10000 = "Создать";
        }

        String var6 = var10000;
        float var7 = 6.2F;
        float var8 = var1.getY() + (var1.getHeight() - var7) * 0.46F;
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.textPipeline())
                .color(new Color(var5, var5, var5, var4))
                .round(3.5F)
                .border(1.0F, new Color(var5, var5, var5, var4))
                .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        Iterable var9 = (Iterable) configShareButtonTextTransition.update(var6);
        boolean var10 = false;

        for (Object var12 : var9) {
            AnimatedTextLayer var13 = (AnimatedTextLayer) var12;
            boolean var14 = false;
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(INSTANCE.textPipeline()),
                    var13.getText(),
                    var1.getX() + var1.getWidth() * 0.5F,
                    var8 + var13.getOffsetY(),
                    var7,
                    new Color(
                            0,
                            0,
                            0,
                            RangesKt.coerceIn(MathKt.roundToInt(var4 * var13.getAlpha()), 0, 255)),
                    0.0F,
                    32,
                    null);
        }
    }

    private final void renderConfigCreateConfirmButton(
            ClickGuiScreenPopupRect var1, boolean var2, float var3, float var4, String var5) {
        float var10001 = var2 ? 1.0F : 0.0F;
        Easings var7 = Easings.INSTANCE;
        float var6 =
                RangesKt.coerceIn(
                        configCreateButtonAnimation.animate(
                                var10001, 220.0F, new StandardDecelerateEasingAdapter(var7)),
                        0.0F,
                        1.0F);
        int var13 = RangesKt.coerceIn(MathKt.roundToInt(255.0F * var3), 0, 255);
        float var8 = 6.2F;
        Color var9 = ThemeColors.INSTANCE.title(0.42F * var3);
        Color var10 = RenderColors.INSTANCE.interpolateColor(var9, new Color(0, 0, 0, var13), var6);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.textPipeline())
                .color(ThemeColors.INSTANCE.surface((0.025F + 0.025F * var4) * var3))
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .round(3.5F)
                .border(1.0F, ThemeColors.INSTANCE.title((0.055F + 0.05F * var4) * var3))
                .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        if (var6 > 0.001F) {
            int var11 = RangesKt.coerceIn(MathKt.roundToInt(var13 * var6), 0, 255);
            int var12 = RangesKt.coerceIn(MathKt.roundToInt(255.0F - 10.0F * var4), 0, 255);
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.textPipeline())
                    .color(new Color(var12, var12, var12, var11))
                    .round(3.5F)
                    .border(1.0F, new Color(var12, var12, var12, var11))
                    .draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
        }

        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                var5,
                var1.getX() + var1.getWidth() * 0.5F,
                var1.getY() + (var1.getHeight() - var8) * 0.46F,
                var8,
                var10,
                0.0F,
                32,
                null);
    }

    private static final void deleteOwnedCloudConfig$lambda$0$0(
            Throwable var0, String var1, String var2) {
        if (var0 != null) {
            Throwable var4 = INSTANCE.unwrapAsyncError(var0);
            CloudConfigException var3 =
                    var4 instanceof CloudConfigException ? (CloudConfigException) var4 : null;
            if (!Intrinsics.areEqual(var3 != null ? var3.getCode() : null, "not_found")) {
                Logger var10000 = logger;
                Object[] var6 =
                        new Object[] {
                            var1,
                            var2,
                            INSTANCE.cloudErrorText(var0),
                            INSTANCE.unwrapAsyncError(var0)
                        };
                var10000.error(
                        "Cloud config deletion failed: configId={}, name='{}', reason={}", var6);
                return;
            }

            logger.info(
                    "Cloud config '{}' is already absent on the server; removing stale local card",
                    var2);
        }

        CloudConfigOrigin var5 = ConfigManager.INSTANCE.getCloudOrigin(var2);
        if ((var5 != null ? var5.getOwned() : false)
                && Intrinsics.areEqual(var5.getConfigId(), var1)) {
            ConfigManager.INSTANCE.remove(var2);
            ConfigManager.INSTANCE.refreshVisibleConfigsNow();
        }
    }

    public final float getHeight() {
        return 250.0F;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ float currentScale$default(
            ClickGuiScreen clickGuiScreen, float f, int n, Object object) {
        if ((n & 1) != 0) {
            f = clickGuiScreen.openProgress();
        }
        return clickGuiScreen.currentScale(f);
    }

    public static final /* synthetic */ void access$requestEventAnarchyJoin(
            ClickGuiScreen clickGuiScreen, int n) {
        clickGuiScreen.requestEventAnarchyJoin(n);
    }

    public static /* synthetic */ ClickGuiScreenPopupRect avatarPopupBounds$default(
            ClickGuiScreen clickGuiScreen,
            MenuLayout menuLayout,
            float f,
            ClickGuiScreenAvatarPopupMetrics clickGuiScreenAvatarPopupMetrics,
            int n,
            Object object) {
        if ((n & 4) != 0) {
            clickGuiScreenAvatarPopupMetrics = clickGuiScreen.avatarPopupMetrics(f);
        }
        return clickGuiScreen.avatarPopupBounds(menuLayout, f, clickGuiScreenAvatarPopupMetrics);
    }

    public static /* synthetic */ void closeConfigCreatePopup$default(
            ClickGuiScreen clickGuiScreen, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        clickGuiScreen.closeConfigCreatePopup(bl);
    }

    public static final /* synthetic */ void access$openConfigShareModal(
            ClickGuiScreen clickGuiScreen, String string) {
        clickGuiScreen.openConfigShareModal(string);
    }

    public static /* synthetic */ void closeConfigKeyPopup$default(
            ClickGuiScreen clickGuiScreen, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        clickGuiScreen.closeConfigKeyPopup(bl);
    }

    public static final /* synthetic */ void access$updateExistingConfig(
            ClickGuiScreen clickGuiScreen, String string) {
        clickGuiScreen.updateExistingConfig(string);
    }

    public static final /* synthetic */ void access$deleteOwnedCloudConfig(
            ClickGuiScreen clickGuiScreen, String string, String string2) {
        clickGuiScreen.deleteOwnedCloudConfig(string, string2);
    }

    public static final /* synthetic */ void access$deleteReceivedCloudConfig(
            ClickGuiScreen clickGuiScreen, String string, String string2) {
        clickGuiScreen.deleteReceivedCloudConfig(string, string2);
    }

    public static final /* synthetic */ void access$openExistingConfigCloudSave(
            ClickGuiScreen clickGuiScreen, String string) {
        clickGuiScreen.openExistingConfigCloudSave(string);
    }

    public static /* synthetic */ void renderConfigCreateConfirmButton$default(
            ClickGuiScreen clickGuiScreen,
            ClickGuiScreenPopupRect clickGuiScreenPopupRect,
            boolean bl,
            float f,
            float f2,
            String string,
            int n,
            Object object) {
        if ((n & 0x10) != 0) {
            string = "Создать";
        }
        clickGuiScreen.renderConfigCreateConfirmButton(clickGuiScreenPopupRect, bl, f, f2, string);
    }

    public static final /* synthetic */ void access$handleConfigPageChanged(
            ClickGuiScreen clickGuiScreen, boolean bl) {
        clickGuiScreen.handleConfigPageChanged(bl);
    }

    public static /* synthetic */ void renderConfigKeyButton$default(
            ClickGuiScreen clickGuiScreen,
            ClickGuiScreenPopupRect clickGuiScreenPopupRect,
            String string,
            boolean bl,
            float f,
            boolean bl2,
            float f2,
            int n,
            Object object) {
        if ((n & 0x10) != 0) {
            bl2 = false;
        }
        if ((n & 0x20) != 0) {
            f2 = 0.0f;
        }
        clickGuiScreen.renderConfigKeyButton(clickGuiScreenPopupRect, string, bl, f, bl2, f2);
    }

    public static final /* synthetic */ int[] access$getAvatarPopupGroupStarts$p() {
        return avatarPopupGroupStarts;
    }

    public static /* synthetic */ ClickGuiScreenPopupRect configShareInfinityButtonBounds$default(
            ClickGuiScreen clickGuiScreen,
            ClickGuiScreenPopupRect clickGuiScreenPopupRect,
            float f,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            f = configShareInfinityProgress;
        }
        return clickGuiScreen.configShareInfinityButtonBounds(clickGuiScreenPopupRect, f);
    }

    public static /* synthetic */ ClickGuiScreenPopupRect configShareModalBounds$default(
            ClickGuiScreen clickGuiScreen, float f, int n, Object object) {
        if ((n & 1) != 0) {
            f = configShareRenderedModalHeight;
        }
        return clickGuiScreen.configShareModalBounds(f);
    }

    private static final java.util.function.BiConsumer<Object, Object>
            rain$futureAdapter$deleteOwnedCloudConfig(Function2 rain$futureFunction) {
        return (rain$futureValue, rain$futureError) ->
                ClickGuiScreen.deleteOwnedCloudConfig$lambda$1(
                        rain$futureFunction, rain$futureValue, rain$futureError);
    }

    private static final java.util.function.BiConsumer<Object, Object>
            rain$futureAdapter$deleteReceivedCloudConfig(Function2 rain$futureFunction) {
        return (rain$futureValue, rain$futureError) ->
                ClickGuiScreen.deleteReceivedCloudConfig$lambda$1(
                        rain$futureFunction, rain$futureValue, rain$futureError);
    }

    private static final java.util.function.BiConsumer<Object, Object>
            rain$futureAdapter$synchronizeOwnedCloudConfigs(Function2 rain$syncFunction) {
        return (rain$syncValue, rain$syncError) ->
                ClickGuiScreen.synchronizeOwnedCloudConfigs$lambda$1(
                        rain$syncFunction, rain$syncValue, rain$syncError);
    }

    private static final java.util.function.BiConsumer<Object, Object>
            rain$futureAdapter$submitConfigKey(Function2 rain$submitFunction) {
        return (rain$submitValue, rain$submitError) ->
                ClickGuiScreen.submitConfigKey$lambda$1(
                        rain$submitFunction, rain$submitValue, rain$submitError);
    }

    private static final java.util.function.BiConsumer<Object, Object>
            rain$futureAdapter$loadExistingCloudKeys(Function2 rain$loadFunction) {
        return (rain$loadValue, rain$loadError) ->
                ClickGuiScreen.loadExistingCloudKeys$lambda$2(
                        rain$loadFunction, rain$loadValue, rain$loadError);
    }

    private static final java.util.function.BiConsumer<Object, Object>
            rain$futureAdapter$saveConfigToCloud(Function2 rain$saveFunction) {
        return (rain$saveValue, rain$saveError) ->
                ClickGuiScreen.saveConfigToCloud$lambda$1(
                        rain$saveFunction, rain$saveValue, rain$saveError);
    }
}
