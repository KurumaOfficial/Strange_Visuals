package kotakbaz.rain.ui.mainmenu;

import kotakbaz.rain.account.AccountManager;
import kotakbaz.rain.account.AccountManagerAccountEntry;
import kotakbaz.rain.account.AccountManagerAccountType;
import kotakbaz.rain.account.AccountManagerAddResult;
import kotakbaz.rain.account.MicrosoftAccountService;
import kotakbaz.rain.account.MicrosoftAccountServiceDeviceCode;
import kotakbaz.rain.account.MicrosoftAccountServiceLoginResult;
import kotakbaz.rain.account.PlayerSkinCache;
import kotakbaz.rain.account.ProfileBridge;
import kotakbaz.rain.account.SessionSwitcher;
import kotakbaz.rain.audio.ClientSounds;
import kotakbaz.rain.config.MainMenuSettings;
import kotakbaz.rain.friend.FriendManagerFriendEntry;
import kotakbaz.rain.render.ClientRenderDispatcher;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.matrix.RenderMatrices;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.pipeline.RectType;
import kotakbaz.rain.render.shape.AdvancedRectRenderer;
import kotakbaz.rain.render.shape.BlurredRectRenderer;
import kotakbaz.rain.render.shape.TextureRectRenderer;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.render.texture.RainGlTexture;
import kotakbaz.rain.render.texture.TextureLoader;
import kotakbaz.rain.render.ui.GuiRenderQueue;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.lang.reflect.Constructor;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

public final class RainMainMenuScreen extends Screen {
    @NotNull
    private final HashMap<String, RainMainMenuScreenAccountCardAnimationState>
            accountCardAnimations;

    @Deprecated public static final float EXIT_SLIDER_COMPLETE_DURATION_MS = 160.0f;
    @Deprecated public static final float ACCOUNTS_SCROLL_SNAP_DISTANCE = 0.01f;
    @Deprecated public static final float ACCOUNTS_BUTTON_HOVER_OUTLINE_OFFSET = 4.0f;
    @Deprecated public static final long BRAND_TITLE_DELAY_MS = 40L;
    @Deprecated public static final float BRAND_TITLE_Y = 378.0f;
    @Deprecated public static final float MAIN_ICON_SIZE = 110.0f;
    @Deprecated public static final float ACCOUNTS_PANEL_HEIGHT = 350.0f;
    @Deprecated public static final float BRAND_TITLE_SIZE = 20.0f;
    @Deprecated public static final float EXIT_SLIDER_COMPLETE_THRESHOLD = 0.9f;
    @Deprecated public static final int ACCOUNTS_SIDEBAR_BUTTON_FILL_ALPHA = 8;
    @Deprecated public static final float ACCOUNTS_CONTENT_FIELD_HEIGHT = 40.0f;
    private float exitSliderAnimationDurationMs;
    @Deprecated public static final float ACCOUNTS_CONTROL_TEXT_LEFT_PADDING = 15.0f;
    @Deprecated public static final float WELCOME_START_OFFSET_Y = 9.0f;
    @Deprecated @NotNull public static final String ACCOUNTS_HEADER_ICON = "X";
    @Deprecated public static final float MENU_SWITCH_BUTTON_X = 120.0f;
    @Deprecated public static final float ACCOUNT_CARD_ALL_Y = 714.0f;
    @Deprecated public static final float EXIT_SLIDER_TRAVEL = 320.0f;
    @Deprecated public static final float ACCOUNTS_LIST_CLIP_HEIGHT = 270.0f;
    @Deprecated public static final float BOTTOM_BUTTON_X = 770.0f;
    private boolean exitSliderAnimating;
    @Nullable private String selectedAccountName;
    @Deprecated public static final float BRAND_VERSION_SIZE = 14.0f;
    @Deprecated public static final float ACCOUNTS_SCROLL_HIT_WIDTH = 14.0f;
    @Deprecated public static final float ACCOUNT_CARD_FAVOURITE_ICON_OFFSET_Y = 17.0f;
    @Deprecated public static final float ACCOUNTS_FAVOURITE_LABEL_X = 847.0f;
    @Deprecated public static final float VISUAL_CATEGORY_ICON_SIZE = 24.0f;
    @Deprecated public static final float SETTINGS_ICON_SIZE = 16.0f;
    @Deprecated public static final float ACCOUNTS_CONTENT_ACTION_CLEAR_THRESHOLD = 0.9f;
    private long accountsActionSliderAnimationStartedAt;
    @Deprecated public static final float ACCOUNT_CARD_DATE_SIZE = 12.0f;
    @Deprecated public static final float ACCOUNT_CARD_COLUMN_GAP = 15.0f;
    private float accountListScrollVelocity;
    @Deprecated public static final float ACCOUNT_CARD_HOVER_SCALE = 0.014f;
    @Deprecated public static final float EXIT_SLIDER_RETURN_DURATION_MS = 320.0f;
    @NotNull private final AnimationUtil nicknameFocusAnimation;
    private boolean accountListScrollDragging;
    @Deprecated public static final int ACCOUNT_CARD_FAVOURITE_ACTIVE_ALPHA = 64;
    private long accountListLastInteractionAt;
    @Deprecated public static final int ACCOUNT_CARD_SELECTED_NAME_ALPHA = 255;
    @Deprecated public static final float ACCOUNTS_FIELD_FOCUS_DURATION_MS = 180.0f;
    @Deprecated public static final long ACCOUNT_CARD_FAVOURITE_POP_DURATION_MS = 260L;
    @Deprecated public static final float ACCOUNTS_PANEL_X = 563.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_BUTTON_HEIGHT = 40.0f;
    @Deprecated public static final long ACCOUNTS_SCROLL_BAR_ACTIVE_DURATION_MS = 700L;
    private float exitSliderAnimationFrom;
    @Deprecated public static final long WELCOME_PREFIX_DELAY_MS = 120L;
    @Deprecated public static final long ACCOUNT_CARD_APPEAR_STAGGER_MS = 24L;
    @Deprecated public static final float SKIN_TEXTURE_SIZE = 64.0f;
    @Deprecated public static final int EXIT_SLIDER_PROGRESS_ALPHA = 38;
    @Deprecated public static final float ACCOUNT_CARD_REMOVE_SHIFT_X = 10.0f;
    @Deprecated public static final float ACCOUNT_CARD_HEIGHT = 50.0f;
    @Deprecated public static final int ACCOUNTS_SIDEBAR_DESCRIPTION_ALPHA = 64;
    @Deprecated public static final float ACCOUNTS_SEARCH_ICON_DIVIDER_X = 1099.0f;
    @NotNull private final AnimationUtil allLineYAnimation;
    @Deprecated @NotNull public static final String ACCOUNTS_EMPTY_TEXT = "Ничего не найдено";
    @Deprecated public static final int ACCOUNTS_SEARCH_MAX_LENGTH = 32;
    @Deprecated public static final float BUTTON_HOVER_BORDER_WIDTH = 2.0f;
    @Deprecated public static final long ACCOUNTS_INPUT_FEEDBACK_DURATION_MS = 440L;
    @Deprecated @NotNull public static final String WELCOME_ICON = "a";
    @NotNull private final AnimationUtil allLabelYAnimation;
    @Deprecated public static final float ACCOUNTS_CONTROL_TEXT_VERTICAL_FACTOR = 0.5f;
    @Deprecated public static final float BUTTON_FILL_OPACITY = 0.03f;
    @Deprecated public static final float ACCOUNTS_SECTION_LINE_HEIGHT = 1.0f;
    @Deprecated public static final float ACCOUNTS_EMPTY_TEXT_SIZE = 14.0f;
    @Deprecated public static final float BOTTOM_BUTTON_Y = 976.0f;
    @NotNull private static final Color BUTTON_SHADOW_COLOR;
    @Deprecated public static final float ACCOUNTS_CONTROL_ICON_SIZE = 14.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_BUTTON_FOURTH_Y = 812.0f;
    @Deprecated public static final float CORNER_BUTTON_MARGIN = 44.0f;
    @NotNull private static final HashMap<String, FriendManagerFriendEntry> ACCOUNT_SKIN_ENTRIES;
    @Deprecated public static final float ACCOUNT_CARD_SELECTION_DURATION_MS = 190.0f;
    private float accountListScrollGrabOffset;
    @Deprecated public static final int BUTTON_HOVER_CONTENT_ALPHA = 191;
    @Deprecated public static final float ACCOUNT_CARD_CLIP_MARGIN = 8.0f;
    @Deprecated @NotNull public static final String ACCOUNTS_ALL_LABEL = "All";
    @NotNull private static final RainMainMenuScreenCompanion Companion;
    @Deprecated public static final float MENU_SWITCH_ICON_SIZE = 20.0f;
    private float exitSliderProgress;
    @Deprecated public static final int ACCOUNTS_NICKNAME_ICON_DIVIDER_ALPHA = 38;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_MIDDLE_LINE_Y = 738.0f;
    @Deprecated public static final float ACCOUNTS_CONTROL_TEXT_Y_OFFSET = -2.0f;
    @Deprecated public static final int ACCOUNTS_SIDEBAR_HEADER_ALPHA = 128;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_HEADER_Y = 542.0f;
    @Deprecated public static final float ACCOUNT_CARD_FAVOURITE_Y = 623.0f;
    @Deprecated public static final float ACCOUNT_CARD_MICROSOFT_LOGO_SIZE = 13.0f;
    @Deprecated public static final float ACCOUNT_CARD_STROKE_WIDTH = 0.85f;
    @Deprecated @NotNull public static final String ACCOUNTS_HEADER_TITLE = "Accounts";
    @Deprecated public static final float BUTTON_TEXT_SMOOTHNESS = 0.6f;
    @Deprecated public static final float ACCOUNT_CARD_LAYOUT_DURATION_MS = 240.0f;
    private boolean nicknameInputFocused;
    @Deprecated public static final int ACCOUNT_CARD_UNSELECTED_HEAD_ALPHA = 204;
    @Deprecated public static final int ACCOUNTS_SCROLL_TRACK_ALPHA = 5;
    @NotNull private volatile String microsoftLoginLabel;
    @Deprecated public static final float CONTENT_CENTER_X = 960.0f;
    @Deprecated public static final long WELCOME_USERNAME_DELAY_MS = 220L;
    @Deprecated public static final int ACCOUNTS_SIDEBAR_BUTTON_STROKE_ALPHA = 13;
    @Deprecated public static final float BUTTON_HOVER_OUTLINE_OFFSET = 6.0f;
    @Deprecated public static final float ACCOUNTS_EMPTY_TEXT_CENTER_X = 1092.0f;
    private float accountListScroll;
    @Deprecated public static final float ACCOUNT_CARD_MICROSOFT_LOGO_OFFSET_X = 50.0f;
    @Deprecated public static final float ACCOUNTS_ALL_LABEL_X = 847.0f;
    @Deprecated public static final float ACCOUNTS_ALL_LABEL_Y = 687.0f;
    @Deprecated public static final int ACCOUNT_CARD_NAME_ALPHA = 140;
    private long accountListScrollUpdatedAtNanos;
    @Deprecated public static final float ACCOUNTS_CONTENT_SEARCH_WIDTH = 300.0f;
    @Deprecated public static final float BACKGROUND_HEIGHT = 1620.0f;
    @NotNull private final AnimationUtil accountScrollBarAnimation;
    @Deprecated public static final float PAGE_HEADER_TRANSITION_DURATION_MS = 320.0f;
    @Deprecated public static final int BUTTON_HOVER_BORDER_ALPHA = 64;
    @Deprecated public static final float ACCOUNTS_FAVOURITE_LINE_Y = 602.0f;
    @Deprecated public static final float ACCOUNT_CARD_DATE_OFFSET_Y = 26.0f;
    @Deprecated public static final float BOTTOM_BUTTON_SQUARE_SIZE = 60.0f;
    @Deprecated @NotNull public static final String ACCOUNTS_THIRD_BUTTON_ICON = "c";
    @Deprecated public static final float BOTTOM_ACTION_ICON_ROW_Y = 934.0f;
    @Deprecated public static final float ACCOUNTS_EMPTY_TEXT_Y = 720.0f;
    @Deprecated public static final int ACCOUNT_CARD_SELECTED_DATE_ALPHA = 64;
    @Deprecated public static final float ACCOUNTS_CONTENT_ACTION_X = 1155.0f;
    @Deprecated public static final int ACCOUNTS_BUTTON_HOVER_CONTENT_ALPHA = 191;
    @Deprecated public static final int ACCOUNT_CARD_SELECTED_FILL_ALPHA = 13;
    @Deprecated public static final float ACCOUNTS_SCROLL_ACTIVE_WIDTH = 3.0f;
    @Deprecated public static final float ACCOUNTS_PANEL_Y = 526.0f;
    @NotNull private final HashMap<String, FriendManagerFriendEntry> accountSkinEntries;
    @Deprecated @NotNull public static final String ACCOUNTS_SEARCH_LABEL = "Search...";
    @Deprecated public static final float ACCOUNT_CARD_FAVOURITE_ICON_OFFSET_X = 165.0f;
    @Deprecated public static final float ACCOUNTS_PLAYER_ICON_OFFSET_X = 3.0f;
    @Deprecated public static final int ACCOUNTS_NICKNAME_MAX_LENGTH = 16;
    @Deprecated @NotNull public static final String SETTINGS_ICON = "f";
    @Deprecated public static final int ACCOUNT_CARD_DELETE_ALPHA = 64;
    @Deprecated public static final float ACCOUNTS_SCROLL_SMOOTH_TIME_SECONDS = 0.14f;
    @Deprecated @NotNull public static final String BRAND_VERSION = "1.21.11";
    @Deprecated public static final float MAIN_ICON_LAYOUT_SCALE = 2.0f;
    @Deprecated public static final int ACCOUNTS_CONTENT_FIELD_FILL_ALPHA = 3;
    @Deprecated public static final int ACCOUNTS_CONTROL_TEXT_ALPHA = 64;
    private final long welcomeAnimationStartedAt = Util.getMeasuringTimeMs();
    @Deprecated public static final float ACCOUNTS_CONTENT_SEARCH_X = 839.0f;
    @Deprecated public static final float BOTTOM_ACTION_ICON_GAP = 22.0f;
    @Deprecated public static final float ACCOUNTS_SCROLL_TRACK_X = 1337.0f;
    @Deprecated @NotNull public static final String EXIT_SLIDER_RELEASE_LABEL = "Release to exit";
    private long accountsClearFinishesAt;
    @Deprecated public static final long ACCOUNT_CARD_APPEAR_DURATION_MS = 220L;
    @Deprecated public static final float BUTTON_BORDER_WIDTH = 1.0f;
    @Deprecated public static final float SMALL_BUTTON_WIDTH = 240.0f;
    @Deprecated public static final float BUTTON_HEIGHT = 60.0f;
    @Deprecated public static final long ACCOUNT_CARD_REMOVAL_DURATION_MS = 180L;
    @Deprecated public static final int BUTTON_BORDER_ALPHA = 31;
    @Deprecated public static final float ACCOUNTS_PANEL_WIDTH = 800.0f;
    @Deprecated public static final float BUTTON_RADIUS = 22.0f;
    @Deprecated public static final float SMALL_BUTTON_BOTTOM_Y = 609.0f;
    private boolean accountsActionSliderAnimating;
    @Deprecated public static final float DESIGN_WIDTH = 1920.0f;
    @Deprecated @NotNull public static final String ACCOUNTS_ACTION_SLIDER_ICON = "9";
    @Deprecated @NotNull public static final String ACCOUNTS_FIRST_BUTTON_LABEL = "Nickname...";
    @NotNull private static final List<String> RANDOM_ACCOUNT_PREFIXES;
    private boolean exitAfterSliderAnimation;
    @Deprecated public static final long ACCOUNT_CARD_CLEAR_STAGGER_MS = 20L;
    @Deprecated public static final float ACCOUNT_CARD_DELETE_ICON_OFFSET_X = 201.0f;
    @Deprecated public static final float ACCOUNTS_SECTION_TEXT_SIZE = 12.0f;
    @Deprecated public static final float ACCOUNTS_MICROSOFT_LOGO_SIZE = 14.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_TOP_LINE_Y = 603.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_LINE_HEIGHT = 1.0f;
    @Deprecated public static final int ACCOUNTS_SIDEBAR_BUTTON_FIRST_STROKE_ALPHA = 8;
    @Deprecated public static final int ACCOUNTS_CONTENT_FIELD_STROKE_ALPHA = 8;
    @NotNull private final AnimationUtil searchFocusAnimation;
    @Deprecated public static final float ACCOUNT_CARD_WIDTH = 233.0f;
    private long exitSliderAnimationStartedAt;
    @NotNull private final AnimationUtil pageHeaderAnimation;

    @Deprecated @NotNull
    public static final String ACCOUNTS_SIDEBAR_DESCRIPTION_FIRST = "Add, edit, and manage";

    @Deprecated public static final int BRAND_RAIN_ALPHA = 255;
    private boolean nicknameFeedbackSuccess;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_BUTTON_RADIUS = 10.0f;
    @Deprecated public static final float WELCOME_ICON_Y = 460.0f;
    @Deprecated public static final float WELCOME_ANIMATION_DURATION_MS = 700.0f;
    @Deprecated public static final float ACCOUNTS_FAVOURITE_LABEL_Y = 596.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_HEADER_CENTER_X = 693.0f;
    @Deprecated public static final long BRAND_VERSION_DELAY_MS = 120L;
    @Deprecated public static final float ACCOUNT_CARD_RADIUS = 15.0f;
    private boolean exitSliderDragging;
    private volatile boolean microsoftLoginInProgress;
    private long accountsClearStartedAt;
    @Deprecated public static final float SMALL_BUTTON_LEFT_X = 712.0f;
    @Deprecated public static final int ACCOUNTS_EMPTY_TEXT_ALPHA = 38;
    @Deprecated public static final int ACCOUNTS_CONTENT_ACTION_HANDLE_FILL_ALPHA = 8;
    @Deprecated public static final float ACCOUNTS_PANEL_STROKE_WIDTH = 1.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_MIDDLE_LINE_WIDTH = 140.0f;
    private static final Color BUTTON_GRADIENT_TOP;
    @Deprecated public static final float WELCOME_ICON_SIZE = 20.0f;
    @Deprecated public static final float ACCOUNTS_NICKNAME_ICON_DIVIDER_X = 758.0f;
    @Deprecated public static final float SMALL_BUTTON_HEIGHT = 61.0f;
    @Deprecated public static final float ACCOUNT_CARD_MICROSOFT_LOGO_GAP = 0.5f;
    @Deprecated public static final float ACCOUNT_CARD_MICROSOFT_LOGO_OFFSET_Y = 13.0f;
    @Deprecated public static final float ACCOUNTS_SEARCH_TEXT_LEFT_PADDING = 14.0f;
    @Deprecated public static final int BUTTON_ICON_ALPHA = 38;
    @Deprecated @NotNull public static final String ACCOUNTS_FAVOURITE_LABEL = "Favourite accounts";
    @Deprecated public static final float MAIN_ICON_CENTER_Y = 235.0f;
    @Deprecated public static final float ACCOUNTS_SCROLL_TRACK_HEIGHT = 251.0f;
    @Deprecated public static final float ACCOUNTS_ACTION_SLIDER_ICON_SIZE = 13.0f;
    private float accountsActionSliderGrabOffset;
    @Deprecated public static final float ACCOUNTS_SCROLL_SNAP_VELOCITY = 0.1f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_DESCRIPTION_LINE_HEIGHT = 13.0f;
    @Deprecated @NotNull public static final String ACCOUNT_CARD_DELETE_ICON = "v";
    @Deprecated public static final float ACCOUNTS_LIST_CLIP_WIDTH = 500.0f;
    @Deprecated public static final int ACCOUNTS_BUTTON_HOVER_FILL_ALPHA = 235;
    @Deprecated @NotNull public static final String ACCOUNTS_THIRD_BUTTON_LABEL = "Microsoft login";
    @Deprecated public static final float ACCOUNTS_SIDEBAR_BUTTON_X = 587.0f;
    @Deprecated public static final float BRAND_VERSION_Y = 401.0f;
    @Deprecated public static final float BUTTON_X = 712.0f;
    @Deprecated public static final int ACCOUNTS_CONTROL_ICON_ALPHA = 64;
    @Deprecated public static final float ACCOUNTS_ALL_LINE_Y = 693.0f;
    @Deprecated public static final float ACCOUNT_CARD_FAVOURITE_POP_SCALE = 0.18f;
    @Deprecated @NotNull public static final String ACCOUNTS_FOURTH_BUTTON_LABEL = "Random account";
    @Deprecated @NotNull public static final String ACCOUNTS_SIDEBAR_HEADER = "Alt Manager";
    @Deprecated public static final float ACCOUNT_CARD_NAME_OFFSET_X = 50.0f;
    @Deprecated public static final float ACCOUNTS_SCROLL_TRACK_WIDTH = 2.0f;
    @Deprecated public static final int ACCOUNTS_SCROLL_ACTIVE_THUMB_ALPHA = 50;
    @Deprecated @NotNull public static final String ACCOUNTS_SECOND_BUTTON_ICON = "b";
    @Deprecated public static final float BOTTOM_ACTION_ICON_SIZE = 18.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_WIDTH = 260.0f;
    @Deprecated @NotNull public static final String ACCOUNTS_FIRST_BUTTON_ICON = "c";
    @Deprecated public static final float ACCOUNT_CARD_ROW_GAP = 16.0f;
    @Deprecated public static final float ACCOUNT_CARD_HEAD_SIZE = 30.0f;
    @Deprecated public static final float BUTTON_ICON_SIZE = 15.0f;
    @Deprecated public static final float ACCOUNTS_PLAYER_ICON_SIZE = 15.5f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_BUTTON_SECOND_Y = 677.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_DESCRIPTION_Y = 562.0f;
    @Deprecated @NotNull public static final String ACCOUNTS_ACTION_LABEL = "Clear all";
    @Deprecated public static final float ACCOUNT_CARD_HOVER_DURATION_MS = 170.0f;
    @Deprecated public static final float ACCOUNTS_SCROLL_THUMB_HEIGHT = 184.0f;
    @Deprecated public static final float ACCOUNTS_CONTENT_FIELD_Y = 542.0f;
    @Deprecated public static final float ACCOUNTS_ACTION_LABEL_OFFSET_X = 4.0f;
    @Deprecated public static final int ACCOUNT_CARD_SELECTED_ICON_ALPHA = 128;
    @Deprecated public static final int ACCOUNTS_SECTION_TEXT_ALPHA = 38;
    @Deprecated public static final float ACCOUNTS_SCROLL_TRACK_Y = 601.0f;
    @Deprecated @NotNull public static final String ACCOUNTS_SECOND_BUTTON_LABEL = "Add account";
    @NotNull private String searchInput;
    @Deprecated public static final float ACCOUNTS_CONTENT_ACTION_WIDTH = 192.0f;
    @Deprecated public static final float ACCOUNT_CARD_APPEAR_START_SCALE = 0.96f;
    @Deprecated public static final float ACCOUNTS_NICKNAME_ICON_DIVIDER_WIDTH = 1.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_BUTTON_FIRST_Y = 625.0f;
    @Deprecated public static final int ACCOUNT_CARD_MAX_ALL = 4;
    @Deprecated public static final int ACCOUNT_CARD_CLEAR_MAX_STAGGERED = 8;
    @Deprecated public static final float ACCOUNTS_CONTROL_TEXT_SIZE = 14.0f;
    @Deprecated public static final float BUTTON_TEXT_SIZE = 16.0f;
    @Deprecated public static final int ACCOUNTS_SCROLL_THUMB_ALPHA = 13;
    @Deprecated public static final float ACCOUNTS_NICKNAME_ICON_DIVIDER_Y = 637.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_HEADER_SIZE = 14.0f;

    @NotNull
    private final Map<RainMainMenuScreenMainMenuButton, AnimationUtil> buttonHoverAnimations;

    @Deprecated public static final float WELCOME_TEXT_SIZE = 16.0f;
    private float accountListScrollTarget;
    @Deprecated public static final float DESIGN_HEIGHT = 1080.0f;
    @Deprecated public static final float ACCOUNTS_FAVOURITE_LINE_X = 963.0f;
    private float accountsActionSliderAnimationFrom;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_BUTTON_WIDTH = 212.0f;
    @Deprecated public static final float ACCOUNTS_SCROLL_MAX_FRAME_TIME_SECONDS = 0.05f;
    @Deprecated public static final float BUTTON_SHADOW_BLUR = 55.0f;
    @Deprecated public static final float BUTTON_HOVER_DURATION_MS = 220.0f;
    @Deprecated public static final float ACCOUNT_CARD_NAME_OFFSET_Y = 10.0f;
    @Deprecated public static final float ACCOUNT_CARD_NAME_SIZE = 14.0f;
    @Deprecated public static final float ACCOUNTS_ACTION_SLIDER_ICON_OFFSET_X = -1.5f;
    @Deprecated public static final float ACCOUNTS_PANEL_FILL_OPACITY = 0.03f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_MIDDLE_LINE_X = 623.0f;
    private boolean accountCardsInitialized;
    @Deprecated public static final float BUTTON_ICON_RIGHT_PADDING = 24.0f;
    @Deprecated public static final int ACCOUNT_CARD_FILL_ALPHA = 8;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_BUTTON_THIRD_Y = 760.0f;
    @Deprecated public static final float ACCOUNT_CARD_X = 839.0f;
    @Deprecated public static final float ACCOUNTS_CONTROL_ICON_RIGHT_PADDING = 15.0f;
    @Deprecated @NotNull public static final String BRAND_RAIN = "Rain";
    @Deprecated public static final float ACCOUNT_CARD_MICROSOFT_TEXT_OFFSET_X = 66.0f;
    @NotNull private final AnimationUtil allCardsYAnimation;
    @Deprecated public static final float ACCOUNT_CARD_ICON_HIT_SIZE = 24.0f;
    @Deprecated public static final float ACCOUNTS_LIST_CLIP_Y = 590.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_BUTTON_BORDER_WIDTH = 0.85f;
    @Deprecated public static final float ACCOUNT_CARD_HEAD_OFFSET_X = 10.0f;
    @Deprecated public static final float ACCOUNT_CARD_HEAD_RADIUS = 9.0f;
    @Deprecated public static final float BUTTON_WIDTH = 502.0f;
    @Deprecated public static final int ACCOUNT_CARD_STROKE_ALPHA = 13;
    @Deprecated public static final int ACCOUNT_CARD_FAVOURITE_ALPHA = 38;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_TOP_LINE_X = 587.0f;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_DESCRIPTION_SIZE = 11.0f;
    private boolean searchInputFocused;
    @Deprecated public static final float ACCOUNTS_SIDEBAR_TOP_LINE_WIDTH = 212.0f;
    @Deprecated public static final float BOTTOM_SMALL_BUTTON_ICON_SIZE = 20.0f;
    @Deprecated public static final float VISUAL_CATEGORY_ICON_OFFSET_X = -0.2f;
    @Deprecated public static final float ACCOUNTS_SEARCH_ICON_DIVIDER_Y = 554.0f;
    @NotNull private RainMainMenuScreenMainMenuPage activePage;
    @Deprecated @NotNull public static final String WELCOME_PREFIX = "Добро пожаловать, ";
    @Deprecated public static final int ACCOUNTS_SIDEBAR_LINE_ALPHA = 13;
    @Deprecated public static final float BACKGROUND_WIDTH = 2880.0f;
    @Deprecated public static final float ACCOUNTS_MICROSOFT_LOGO_GAP = 1.5f;
    @Deprecated public static final int ACCOUNTS_SIDEBAR_BUTTON_FIRST_FILL_ALPHA = 3;
    @NotNull private final List<AnimationUtil> bottomActionHoverAnimations;
    @Deprecated public static final float ACCOUNTS_CONTENT_ACTION_HANDLE_SIZE = 40.0f;
    @Deprecated @NotNull public static final String ACCOUNT_CARD_FAVOURITE_ACTIVE_ICON = "x";
    @Deprecated public static final int BRAND_VERSION_ALPHA = 38;
    @NotNull private static final List<String> RANDOM_ACCOUNT_SUFFIXES;
    @Deprecated public static final float SMALL_BUTTON_RIGHT_X = 974.0f;
    private static int selectedBackgroundIndex;
    @NotNull private final AnimationUtil accountEmptyStateAnimation;
    @NotNull private String nicknameInput;
    private float exitSliderGrabOffset;
    @NotNull private List<RainMainMenuScreenRenderedAccountCard> renderedAccountCards;
    @Deprecated public static final int ACCOUNTS_BUTTON_HOVER_STROKE_ALPHA = 64;
    @Deprecated public static final float ACCOUNTS_CONTENT_ACTION_SLIDER_TRAVEL = 152.0f;
    @Deprecated public static final float ACCOUNTS_NICKNAME_ICON_DIVIDER_HEIGHT = 16.0f;
    @Deprecated public static final float BOTTOM_ACTION_HOVER_DURATION_MS = 180.0f;
    @Deprecated public static final int ACCOUNTS_PANEL_STROKE_ALPHA = 13;
    @Deprecated @NotNull public static final String ACCOUNT_CARD_FAVOURITE_ICON = "z";
    @Deprecated public static final int ACCOUNTS_SECTION_LINE_ALPHA = 25;
    @Deprecated public static final float ACCOUNTS_SCROLL_BAR_ANIMATION_DURATION_MS = 160.0f;
    @Deprecated public static final float ACCOUNT_CARD_HEAD_OFFSET_Y = 10.0f;
    @Deprecated @NotNull public static final String ACCOUNTS_SEARCH_ICON = "n";
    @Deprecated public static final float ACCOUNTS_HEADER_ICON_SIZE = 20.7f;
    private float exitSliderAnimationTarget;
    @Deprecated @NotNull public static final String ACCOUNTS_FOURTH_BUTTON_ICON = "d";
    @Deprecated public static final float ACCOUNTS_FAVOURITE_LINE_WIDTH = 358.0f;
    @Deprecated public static final float CORNER_BUTTON_SIZE = 60.0f;
    @Deprecated public static final float CORNER_BUTTON_GAP = 16.0f;
    @Deprecated @NotNull public static final String EXIT_SLIDER_LABEL = "Slide to exit";
    @Deprecated public static final int ACCOUNT_CARD_DATE_ALPHA = 38;
    @Deprecated public static final float BOTTOM_BUTTON_WIDTH = 380.0f;
    @Deprecated public static final int ACCOUNTS_SCROLL_ACTIVE_TRACK_ALPHA = 10;
    @Deprecated public static final int BUTTON_TEXT_ALPHA = 38;
    @Deprecated public static final float SMALL_BUTTON_TOP_Y = 532.0f;
    private float accountsActionSliderProgress;
    @Deprecated public static final int ACCOUNT_CARD_MAX_FAVOURITES = 2;
    @Deprecated public static final float ACCOUNTS_ALL_LINE_X = 870.0f;
    @Deprecated public static final int WELCOME_PREFIX_ALPHA = 64;
    @Deprecated public static final float ACCOUNTS_LIST_CLIP_X = 831.0f;
    @Deprecated public static final float ACCOUNT_CARD_FAVOURITE_ICON_SIZE = 16.0f;
    @Deprecated public static final float ACCOUNTS_SCROLL_STEP = 48.0f;
    @Deprecated public static final float BUTTON_Y = 692.0f;
    @Deprecated public static final float BUTTON_TEXT_LEFT_PADDING = 24.0f;
    @Deprecated public static final float ACCOUNT_CARD_ICON_OFFSET_Y = 18.0f;
    @Deprecated public static final float PAGE_HEADER_TRANSITION_OFFSET_Y = 7.0f;
    @Deprecated public static final float BOTTOM_ACTION_HIT_PADDING = 7.0f;
    @Deprecated public static final int ACCOUNT_CARD_SELECTED_STROKE_ALPHA = 38;
    @NotNull private static final List<RainMainMenuScreenBottomAction> BOTTOM_ACTIONS;
    @Deprecated @NotNull public static final String BRAND_VISUALS = "Visuals";
    private boolean accountsActionSliderDragging;
    @Deprecated public static final float ACCOUNTS_CONTENT_ACTION_RETURN_DURATION_MS = 260.0f;
    @Deprecated public static final float ACCOUNTS_ALL_LINE_WIDTH = 451.0f;
    @Deprecated public static final float WELCOME_Y = 487.0f;
    @Deprecated public static final float BOTTOM_BUTTON_HEIGHT = 60.0f;

    @Deprecated @NotNull
    public static final String ACCOUNTS_SIDEBAR_DESCRIPTION_SECOND = "your accounts";

    @Deprecated public static final float ACCOUNTS_SECTION_LAYOUT_DURATION_MS = 240.0f;
    @Deprecated public static final float ACCOUNT_CARD_ICON_SIZE = 14.0f;
    @Deprecated public static final int BRAND_VISUALS_ALPHA = 128;
    @Deprecated public static final int WELCOME_USERNAME_ALPHA = 191;
    @Deprecated public static final int BOTTOM_ACTION_HOVER_ALPHA = 64;
    @Deprecated public static final float ACCOUNTS_CONTENT_FIELD_RADIUS = 10.0f;
    @Deprecated @NotNull public static final String VISUAL_CATEGORY_ICON = "b";
    private long nicknameFeedbackStartedAt;
    @NotNull private static final Color BUTTON_GRADIENT_BOTTOM;
    @Deprecated public static final float ACCOUNTS_PANEL_RADIUS = 24.0f;
    @Deprecated public static final float ACCOUNTS_CONTENT_FIELD_STROKE_WIDTH = 0.85f;

    @Override
    public boolean keyPressed(@NotNull KeyInput keyInput) {
        Intrinsics.checkNotNullParameter(keyInput, "event");
        if (keyInput.key() == 256 && this.activePage == RainMainMenuScreenMainMenuPage.ACCOUNTS) {
            this.activePage = RainMainMenuScreenMainMenuPage.HOME;
            this.nicknameInputFocused = false;
            this.searchInputFocused = false;
            this.accountsActionSliderDragging = false;
            this.accountsActionSliderAnimating = false;
            this.accountsActionSliderProgress = 0.0f;
            this.accountListScrollDragging = false;
            this.accountListScroll = 0.0f;
            this.accountListScrollTarget = 0.0f;
            this.accountListScrollVelocity = 0.0f;
            this.accountListScrollUpdatedAtNanos = 0L;
            return true;
        }
        if (this.activePage == RainMainMenuScreenMainMenuPage.ACCOUNTS && this.searchInputFocused) {
            if (keyInput.key() == 259) {
                this.searchInput = StringsKt.dropLast(this.searchInput, 1);
                return true;
            }
            if (keyInput.isPaste()) {
                String string = GLFW.glfwGetClipboardString(this.client.getWindow().getHandle());
                if (string == null) {
                    return true;
                }
                String string2 = string;
                this.appendSearchInput(string2);
                return true;
            }
        } else if (this.activePage == RainMainMenuScreenMainMenuPage.ACCOUNTS
                && this.nicknameInputFocused) {
            if (keyInput.key() == 259) {
                this.nicknameInput = StringsKt.dropLast(this.nicknameInput, 1);
                return true;
            }
            if (keyInput.key() == 257 || keyInput.key() == 335) {
                this.createNicknameAccount();
                return true;
            }
            if (keyInput.isPaste()) {
                String string = GLFW.glfwGetClipboardString(this.client.getWindow().getHandle());
                if (string == null) {
                    return true;
                }
                String string3 = string;
                this.appendNicknameInput(string3);
                return true;
            }
        }
        return super.keyPressed(keyInput);
    }

    private final void clearAllAccounts() {
        boolean bl;
        Object object;
        Object rain$value;
        List<AccountManagerAccountEntry> list = AccountManager.INSTANCE.clear();
        if (list == null) {
            Collection<RainMainMenuScreenAccountCardAnimationState> collection =
                    this.accountCardAnimations.values();
            Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
            Iterable iterable = collection;
            boolean bl2 = false;
            for (Object t : iterable) {
                RainMainMenuScreenAccountCardAnimationState
                        rainMainMenuScreenAccountCardAnimationState =
                                (RainMainMenuScreenAccountCardAnimationState) t;
                boolean bl3 = false;
                rainMainMenuScreenAccountCardAnimationState.setClearDelayMs(0L);
            }
            return;
        }
        kotlin.sequences.Sequence rain$removedUuids =
                SequencesKt.distinct(
                        SequencesKt.mapNotNull(
                                SequencesKt.filter(
                                        CollectionsKt.asSequence((Iterable) list),
                                        RainMainMenuScreen::clearAllAccounts$lambda$1),
                                RainMainMenuScreen::clearAllAccounts$lambda$2));
        Object object3 = MicrosoftAccountService.INSTANCE;
        boolean bl4 = false;
        Iterator iterator2 = rain$removedUuids.iterator();
        while (iterator2.hasNext()) {
            rain$value = iterator2.next();
            object = (UUID) rain$value;
            bl = false;
            ((MicrosoftAccountService) object3).remove((UUID) object);
        }
        Collection<FriendManagerFriendEntry> collection = this.accountSkinEntries.values();
        Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
        Iterable rain$skins = (Iterable) collection;
        object3 = PlayerSkinCache.INSTANCE;
        bl4 = false;
        iterator2 = rain$skins.iterator();
        while (iterator2.hasNext()) {
            rain$value = iterator2.next();
            object = (FriendManagerFriendEntry) rain$value;
            bl = false;
            ((PlayerSkinCache) object3).clear((FriendManagerFriendEntry) object);
        }
        this.accountSkinEntries.clear();
        this.accountCardAnimations.clear();
        this.renderedAccountCards = CollectionsKt.emptyList();
        this.selectedAccountName = null;
        this.accountListScroll = 0.0f;
        this.accountListScrollTarget = 0.0f;
        this.accountListScrollVelocity = 0.0f;
        this.accountListScrollUpdatedAtNanos = 0L;
    }

    private final void openModsScreen() {
        try {
            Class<?> clazz = Class.forName("com.terraformersmc.modmenu.gui.ModsScreen");
            Class[] classArray = new Class[] {Screen.class};
            Constructor<?> constructor = clazz.getConstructor(classArray);
            MinecraftClient minecraftClient = MinecraftClient.getInstance();
            Object[] objectArray = new Object[] {this};
            Object obj = constructor.newInstance(objectArray);
            Intrinsics.checkNotNull(
                    obj,
                    "null cannot be cast to non-null type net.minecraft.client.gui.screens.Screen");
            minecraftClient.setScreen((Screen) obj);
        } catch (ReflectiveOperationException reflectiveOperationException) {
            reflectiveOperationException.printStackTrace();
        }
    }

    private final void drawAccountsScrollBar(
            float f, float f2, float f3, float f4, float f5, float f6) {
        boolean bl =
                f4 > 0.0f
                        && (this.accountListScrollDragging
                                || this.isAccountListHovered(f5, f6)
                                || Util.getMeasuringTimeMs() - this.accountListLastInteractionAt
                                        < 700L);
        Easings easings = Easings.INSTANCE;
        float f7 =
                RangesKt.coerceIn(
                        this.accountScrollBarAnimation.animate(
                                bl ? 1.0f : 0.0f,
                                160.0f,
                                new StandardDecelerateEasingAdapter(easings)),
                        0.0f,
                        1.0f);
        float f8 = 2.0f + 1.0f * f7;
        float f9 = f + (1337.0f - (f8 - 2.0f) * 0.5f) * f3;
        float f10 = f2 + 601.0f * f3;
        float f11 = f8 * f3;
        float f12 = 251.0f * f3;
        float f13 = 184.0f * f3;
        float f14 = f4 <= 0.0f ? 0.0f : RangesKt.coerceIn(this.accountListScroll / f4, 0.0f, 1.0f);
        float f15 = f10 + (f12 - f13) * f14;
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(255, 255, 255, MathKt.roundToInt((float) 5 + (float) 5 * f7)))
                .round(f11 * 0.5f)
                .draw(f9, f10, f11, f12);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(255, 255, 255, MathKt.roundToInt((float) 13 + (float) 37 * f7)))
                .round(f11 * 0.5f)
                .draw(f9, f15, f11, f13);
    }

    private final void createNicknameAccount() {
        if (RainMainMenuScreenSwitchTable.$EnumSwitchMapping$0[
                        AccountManager.INSTANCE.add(this.nicknameInput).ordinal()]
                == 1) {
            this.preloadAccountSkin(this.nicknameInput);
            this.nicknameFeedbackSuccess = true;
            this.nicknameFeedbackStartedAt = Util.getMeasuringTimeMs();
            this.nicknameInput = "";
            this.nicknameInputFocused = false;
        } else {
            this.nicknameFeedbackSuccess = false;
            this.nicknameFeedbackStartedAt = Util.getMeasuringTimeMs();
        }
    }

    private final void beginAccountScrollDrag(float f) {
        RainMainMenuScreenAccountListLayout rainMainMenuScreenAccountListLayout =
                this.accountListLayout();
        if (rainMainMenuScreenAccountListLayout.getMaxScroll() <= 0.0f) {
            return;
        }
        float f2 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f3 = ((float) this.height - 1080.0f * f2) * 0.5f;
        float f4 =
                RangesKt.coerceIn(
                        this.accountListScroll / rainMainMenuScreenAccountListLayout.getMaxScroll(),
                        0.0f,
                        1.0f);
        float f5 = f3 + (601.0f + 67.0f * f4) * f2;
        this.accountListScrollDragging = true;
        this.accountListLastInteractionAt = Util.getMeasuringTimeMs();
        this.accountListScrollGrabOffset = f - f5;
    }

    private final void finishExitSliderDrag() {
        this.exitSliderDragging = false;
        if (this.exitSliderProgress >= 0.9f) {
            this.startExitSliderAnimation(1.0f, 160.0f, true);
        } else {
            this.startExitSliderAnimation(0.0f, 320.0f, false);
        }
    }

    private final void completePendingAccountActions() {
        if (this.accountsClearStartedAt != 0L) {
            this.clearAllAccounts();
            this.accountsClearStartedAt = 0L;
            this.accountsClearFinishesAt = 0L;
            return;
        }
        Map<?, ?> rain$pending = (Map) this.accountCardAnimations;
        boolean bl = false;
        LinkedHashMap rain$removed = new LinkedHashMap();
        for (Map.Entry object3 : rain$pending.entrySet()) {
            RainMainMenuScreenAccountCardAnimationState
                    rainMainMenuScreenAccountCardAnimationState =
                            (RainMainMenuScreenAccountCardAnimationState) object3.getValue();
            boolean bl2 = false;
            if (!(rainMainMenuScreenAccountCardAnimationState.getRemovalStartedAt() != 0L))
                continue;
            rain$removed.put(object3.getKey(), object3.getValue());
        }
        List list = CollectionsKt.toList(((Map) rain$removed).keySet());
        Iterable rain$keys = (Iterable) list;
        bl = false;
        Iterator rain$iterator = rain$keys.iterator();
        while (rain$iterator.hasNext()) {
            Object iterator2 = rain$iterator.next();
            String string = (String) ((Object) iterator2);
            boolean bl3 = false;
            this.removeAccountImmediately(string);
        }
    }

    private final void drawAccountHeadPart(
            int n,
            float f,
            float f2,
            float f3,
            float f4,
            Color color,
            float f5,
            float f6,
            float f7,
            float f8) {
        float f9 = 0.015625f;
        Renderers.INSTANCE
                .getTEXTURE_RECT()
                .priority(ClientRenderPipeline.WINDOW_SPECIAL)
                .texture(n)
                .pixelated(64.0f)
                .draw(
                        f,
                        f2,
                        f3,
                        f3,
                        color,
                        f4,
                        0.0f,
                        f5 * f9,
                        f8 * f9,
                        (f7 - f5) * f9,
                        (f6 - f8) * f9,
                        1.0f);
    }

    private final void startExitSliderAnimation(float f, float f2, boolean bl) {
        this.exitSliderAnimationFrom = this.exitSliderProgress;
        this.exitSliderAnimationTarget = f;
        this.exitSliderAnimationStartedAt = Util.getMeasuringTimeMs();
        this.exitSliderAnimationDurationMs = f2;
        this.exitAfterSliderAnimation = bl;
        this.exitSliderAnimating = true;
    }

    private final boolean isExitSliderHandleHovered(float f, float f2) {
        float f3 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f4 = ((float) this.width - 1920.0f * f3) * 0.5f;
        float f5 = ((float) this.height - 1080.0f * f3) * 0.5f;
        float f6 = f4 + (770.0f + 320.0f * this.exitSliderProgress) * f3;
        float f7 = f5 + 976.0f * f3;
        float f8 = 60.0f * f3;
        return f >= f6 && f <= f6 + f8 && f2 >= f7 && f2 <= f7 + f8;
    }

    private final void drawAccountsSidebarLine(
            float f, float f2, float f3, float f4, float f5, float f6) {
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(255, 255, 255, 13))
                .round(0.0f)
                .draw(f + f4 * f3, f2 + f5 * f3, f6 * f3, 1.0f);
    }

    private static final Unit startMicrosoftLogin$lambda$0$0(
            RainMainMenuScreen rainMainMenuScreen,
            MicrosoftAccountServiceDeviceCode microsoftAccountServiceDeviceCode) {
        Intrinsics.checkNotNullParameter(microsoftAccountServiceDeviceCode, "deviceCode");
        rainMainMenuScreen.client.execute(
                () ->
                        RainMainMenuScreen.startMicrosoftLogin$lambda$0$0$0(
                                rainMainMenuScreen, microsoftAccountServiceDeviceCode));
        return Unit.INSTANCE;
    }

    private final boolean isAccountsActionSliderHandleHovered(float f, float f2) {
        float f3 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f4 = ((float) this.width - 1920.0f * f3) * 0.5f;
        float f5 = ((float) this.height - 1080.0f * f3) * 0.5f;
        float f6 = f4 + (1155.0f + 152.0f * this.accountsActionSliderProgress) * f3;
        float f7 = f5 + 542.0f * f3;
        float f8 = 40.0f * f3;
        return f >= f6 && f <= f6 + f8 && f2 >= f7 && f2 <= f7 + f8;
    }

    private final void renderBackground() {
        block2:
        {
            float f = (float) this.width / (float) this.height;
            float f2 = 1.7777778f;
            float f3 = 0.0f;
            float f4 = 0.0f;
            if (f > f2) {
                f3 = this.width;
                f4 = (float) this.width / f2;
            } else {
                f3 = (float) this.height * f2;
                f4 = this.height;
            }
            float f5 = ((float) this.width - f3) / 2.0f;
            float f6 = ((float) this.height - f4) / 2.0f;
            String string =
                    MainMenuBackgrounds.getMAIN_MENU_BACKGROUND_TEXTURE_KEYS()
                            .get(selectedBackgroundIndex);
            RainGlTexture rainGlTexture = TextureLoader.INSTANCE.get(string);
            if (rainGlTexture == null) break block2;
            RainGlTexture rainGlTexture2 = rainGlTexture;
            boolean bl = false;
            TextureRectRenderer textureRectRenderer =
                    Renderers.INSTANCE
                            .getTEXTURE_RECT()
                            .priority(ClientRenderPipeline.GUI_RECT)
                            .texture(rainGlTexture2.getTexId());
            Color color = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color, "WHITE");
            TextureRectRenderer.draw$default(
                    textureRectRenderer,
                    f5 - 2.0f,
                    f6 - 2.0f,
                    f3 + 4.0f,
                    f4 + 4.0f,
                    color,
                    0.0f,
                    0.0f,
                    0.0f,
                    1.0f,
                    0.0f,
                    -1.0f,
                    0.0f,
                    2752,
                    null);
        }
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3, double d4) {
        float f;
        if (this.activePage == RainMainMenuScreenMainMenuPage.ACCOUNTS
                && this.isAccountListHovered((float) d, (float) d2)
                && (f = this.accountListLayout().getMaxScroll()) > 0.0f) {
            this.accountListScrollTarget =
                    RangesKt.coerceIn(this.accountListScrollTarget - (float) d4 * 48.0f, 0.0f, f);
            this.accountListLastInteractionAt = Util.getMeasuringTimeMs();
            return true;
        }
        return super.mouseScrolled(d, d2, d3, d4);
    }

    @Override
    public boolean charTyped(@NotNull CharInput charInput) {
        Intrinsics.checkNotNullParameter(charInput, "event");
        if (this.activePage == RainMainMenuScreenMainMenuPage.ACCOUNTS && charInput.isValidChar()) {
            if (this.searchInputFocused) {
                String string = charInput.asString();
                Intrinsics.checkNotNullExpressionValue(string, "codepointAsString(...)");
                this.appendSearchInput(string);
                return true;
            }
            if (this.nicknameInputFocused) {
                String string = charInput.asString();
                Intrinsics.checkNotNullExpressionValue(string, "codepointAsString(...)");
                this.appendNicknameInput(string);
                return true;
            }
        }
        return super.charTyped(charInput);
    }

    private final void drawVisualCategoryIcon(float f, float f2, float f3, float f4) {
        float f5 = 24.0f * f3;
        float f6 = f + 73.8f * f3;
        float f7 = f2 + 994.0f * f3;
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE
                        .getICON()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                "b",
                f6,
                f7,
                f5,
                this.buttonContentColor(f4),
                0.0f,
                32,
                null);
    }

    private final boolean removeAccountImmediately(String string) {
        boolean bl;
        Object object;
        Object object2;
        Object object3;
        AccountManagerAccountEntry accountManagerAccountEntry =
                AccountManager.INSTANCE.find(string);
        if (!AccountManager.INSTANCE.remove(string)) {
            String string2 = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
            RainMainMenuScreenAccountCardAnimationState
                    rainMainMenuScreenAccountCardAnimationState =
                            this.accountCardAnimations.get(string2);
            if (rainMainMenuScreenAccountCardAnimationState != null) {
                rainMainMenuScreenAccountCardAnimationState.setRemovalStartedAt(0L);
            }
            return false;
        }
        String string3 = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
        FriendManagerFriendEntry friendManagerFriendEntry = this.accountSkinEntries.remove(string3);
        if (friendManagerFriendEntry != null) {
            object3 = friendManagerFriendEntry;
            object2 = PlayerSkinCache.INSTANCE;
            object = object3;
            bl = false;
            ((PlayerSkinCache) object2).clear((FriendManagerFriendEntry) object);
        }
        AccountManagerAccountEntry accountManagerAccountEntry2 = accountManagerAccountEntry;
        if ((accountManagerAccountEntry2 != null ? accountManagerAccountEntry2.getType() : null)
                == AccountManagerAccountType.MICROSOFT) {
            UUID uUID = accountManagerAccountEntry.getUuid();
            if (uUID != null) {
                object3 = uUID;
                object2 = MicrosoftAccountService.INSTANCE;
                object = object3;
                bl = false;
                ((MicrosoftAccountService) object2).remove((UUID) object);
            }
        }
        if (StringsKt.equals(this.selectedAccountName, string, true)) {
            this.selectedAccountName = null;
        }
        return true;
    }

    public static /* synthetic */ void drawAccountsContentField$default(
            RainMainMenuScreen rainMainMenuScreen,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            boolean bl,
            int n,
            Object object) {
        if ((n & 0x20) != 0) {
            f6 = 0.0f;
        }
        if ((n & 0x40) != 0) {
            bl = false;
        }
        rainMainMenuScreen.drawAccountsContentField(f, f2, f3, f4, f5, f6, bl);
    }

    private final void updatePendingAccountActions() {
        long l = Util.getMeasuringTimeMs();
        if (this.accountsClearStartedAt != 0L) {
            if (l >= this.accountsClearFinishesAt) {
                this.clearAllAccounts();
                this.accountsClearStartedAt = 0L;
                this.accountsClearFinishesAt = 0L;
            }
            return;
        }
        Map<?, ?> rain$pending = (Map) this.accountCardAnimations;
        boolean bl = false;
        LinkedHashMap rain$removed = new LinkedHashMap();
        for (Map.Entry object3 : rain$pending.entrySet()) {
            RainMainMenuScreenAccountCardAnimationState
                    rainMainMenuScreenAccountCardAnimationState =
                            (RainMainMenuScreenAccountCardAnimationState) object3.getValue();
            boolean bl2 = false;
            if (!(rainMainMenuScreenAccountCardAnimationState.getRemovalStartedAt() != 0L
                    && l - rainMainMenuScreenAccountCardAnimationState.getRemovalStartedAt()
                            >= 180L)) continue;
            rain$removed.put(object3.getKey(), object3.getValue());
        }
        List list = CollectionsKt.toList(((Map) rain$removed).keySet());
        Iterable rain$keys = (Iterable) list;
        bl = false;
        Iterator rain$iterator = rain$keys.iterator();
        while (rain$iterator.hasNext()) {
            Object iterator2 = rain$iterator.next();
            String string = (String) ((Object) iterator2);
            boolean bl3 = false;
            if (!this.removeAccountImmediately(string)) continue;
            this.accountCardAnimations.remove(string);
        }
    }

    private final void beginExitSliderDrag(float f) {
        float f2 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f3 = ((float) this.width - 1920.0f * f2) * 0.5f;
        float f4 = f3 + (770.0f + 320.0f * this.exitSliderProgress) * f2;
        this.exitSliderDragging = true;
        this.exitSliderAnimating = false;
        this.exitAfterSliderAnimation = false;
        this.exitSliderGrabOffset = f - f4;
    }

    private static final void activateMicrosoftAccount$lambda$0(
            UUID uUID,
            RainMainMenuScreen rainMainMenuScreen,
            AccountManagerAccountEntry accountManagerAccountEntry) {
        try {
            MicrosoftAccountServiceLoginResult microsoftAccountServiceLoginResult =
                    MicrosoftAccountService.INSTANCE.restore(uUID);
            if (microsoftAccountServiceLoginResult == null) {
                throw new IllegalStateException(
                        "Saved Microsoft authorization was not found".toString());
            }
            MicrosoftAccountServiceLoginResult microsoftAccountServiceLoginResult2 =
                    microsoftAccountServiceLoginResult;
            SessionSwitcher.switchMicrosoft(
                            microsoftAccountServiceLoginResult2.getName(),
                            microsoftAccountServiceLoginResult2.getUuid(),
                            microsoftAccountServiceLoginResult2.getAccessToken())
                    .join();
            rainMainMenuScreen.client.execute(
                    () ->
                            RainMainMenuScreen.activateMicrosoftAccount$lambda$0$0(
                                    rainMainMenuScreen, accountManagerAccountEntry));
        } catch (Throwable throwable) {
            throwable.printStackTrace();
            rainMainMenuScreen.client.execute(
                    () ->
                            RainMainMenuScreen.activateMicrosoftAccount$lambda$0$1(
                                    rainMainMenuScreen));
        }
    }

    public static /* synthetic */ void drawAccountsRightAlignedIcon$default(
            RainMainMenuScreen rainMainMenuScreen,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            String string,
            float f7,
            boolean bl,
            float f8,
            float f9,
            int n,
            Object object) {
        if ((n & 0x80) != 0) {
            f7 = 0.0f;
        }
        if ((n & 0x100) != 0) {
            bl = false;
        }
        if ((n & 0x200) != 0) {
            f8 = 14.0f;
        }
        if ((n & 0x400) != 0) {
            f9 = 0.0f;
        }
        rainMainMenuScreen.drawAccountsRightAlignedIcon(
                f, f2, f3, f4, f5, f6, string, f7, bl, f8, f9);
    }

    private static final void startMicrosoftLogin$lambda$0$2(
            RainMainMenuScreen rainMainMenuScreen) {
        rainMainMenuScreen.microsoftLoginLabel = "Login failed";
        rainMainMenuScreen.microsoftLoginInProgress = false;
    }

    private final RainMainMenuScreenBottomAction bottomActionAt(float f, float f2) {
        Object v0;
        block1:
        {
            float f3 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
            float f4 = ((float) this.width - 1920.0f * f3) * 0.5f;
            float f5 = ((float) this.height - 1080.0f * f3) * 0.5f;
            float f6 = 7.0f * f3;
            Iterable iterable = this.bottomActionLayouts(f4, f5, f3);
            boolean bl = false;
            for (Object t : iterable) {
                RainMainMenuScreenBottomActionLayout rainMainMenuScreenBottomActionLayout =
                        (RainMainMenuScreenBottomActionLayout) t;
                boolean bl2 = false;
                if (!(f >= rainMainMenuScreenBottomActionLayout.getX() - f6
                        && f
                                <= rainMainMenuScreenBottomActionLayout.getX()
                                        + rainMainMenuScreenBottomActionLayout.getWidth()
                                        + f6
                        && f2 >= rainMainMenuScreenBottomActionLayout.getY() - f6
                        && f2
                                <= rainMainMenuScreenBottomActionLayout.getY()
                                        + rainMainMenuScreenBottomActionLayout.getSize()
                                        + f6)) continue;
                v0 = t;
                break block1;
            }
            v0 = null;
        }
        RainMainMenuScreenBottomActionLayout rainMainMenuScreenBottomActionLayout =
                (RainMainMenuScreenBottomActionLayout) v0;
        return rainMainMenuScreenBottomActionLayout != null
                ? rainMainMenuScreenBottomActionLayout.getAction()
                : null;
    }

    private final void drawAccountsSearchIconDivider(float f, float f2, float f3) {
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(255, 255, 255, 38))
                .round(0.0f)
                .draw(f + 1099.0f * f3, f2 + 554.0f * f3, 1.0f, 16.0f * f3);
    }

    private final Color buttonContentColor(float f) {
        int n = MathKt.roundToInt(255.0f * (1.0f - f));
        int n2 = MathKt.roundToInt((float) 38 + (float) 153 * f);
        return new Color(n, n, n, n2);
    }

    private final void drawExitSliderLabels(float f, float f2, float f3) {
        float f4 = 16.0f * f3;
        float f5 = f + 960.0f * f3;
        float f6 = f2 + 996.24f * f3;
        float f7 = RangesKt.coerceIn(1.0f - this.exitSliderProgress / 0.7f, 0.0f, 1.0f);
        float f8 = RangesKt.coerceIn((this.exitSliderProgress - 0.65f) / 0.25f, 0.0f, 1.0f);
        if (f7 > 0.0f) {
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE
                            .getGS_MEDIUM()
                            .priority(ClientRenderPipeline.WINDOW_TEXT)
                            .smoothness(0.6f),
                    EXIT_SLIDER_LABEL,
                    f5,
                    f6,
                    f4,
                    new Color(255, 255, 255, MathKt.roundToInt((float) 38 * f7)),
                    0.0f,
                    32,
                    null);
        }
        if (f8 > 0.0f) {
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE
                            .getGS_MEDIUM()
                            .priority(ClientRenderPipeline.WINDOW_TEXT)
                            .smoothness(0.6f),
                    EXIT_SLIDER_RELEASE_LABEL,
                    f5,
                    f6,
                    f4,
                    new Color(255, 255, 255, MathKt.roundToInt((float) 38 * f8)),
                    0.0f,
                    32,
                    null);
        }
    }

    private static final void drawAccountCards$drawAnimatedCard(
            RainMainMenuScreen rainMainMenuScreen,
            Ref.IntRef intRef,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            long l,
            ArrayList<RainMainMenuScreenRenderedAccountCard> arrayList,
            boolean bl,
            AccountManagerAccountEntry accountManagerAccountEntry,
            float f7,
            float f8) {
        Object object;
        String string = accountManagerAccountEntry.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String string2 = string;
        Map map = rainMainMenuScreen.accountCardAnimations;
        Object object2 = string2;
        boolean bl2 = false;
        Object v = map.get(object2);
        if (v == null) {
            boolean bl3 = false;
            RainMainMenuScreenAccountCardAnimationState
                    rainMainMenuScreenAccountCardAnimationState =
                            new RainMainMenuScreenAccountCardAnimationState(
                                    f7,
                                    f8,
                                    bl
                                            ? l
                                                    + (long)
                                                                    RangesKt.coerceAtMost(
                                                                            intRef.element, 7)
                                                            * 24L
                                            : l - 220L);
            map.put(object2, rainMainMenuScreenAccountCardAnimationState);
            object = rainMainMenuScreenAccountCardAnimationState;
        } else {
            object = v;
        }
        RainMainMenuScreenAccountCardAnimationState rainMainMenuScreenAccountCardAnimationState =
                (RainMainMenuScreenAccountCardAnimationState) object;
        int n = intRef.element;
        intRef.element = n + 1;
        object2 = Easings.INSTANCE;
        float f9 =
                rainMainMenuScreenAccountCardAnimationState
                        .getX()
                        .animate(
                                f7, 240.0f, new StandardDecelerateEasingAdapter((Easings) object2));
        Easings easings = Easings.INSTANCE;
        float f10 =
                rainMainMenuScreenAccountCardAnimationState
                                .getY()
                                .animate(f8, 240.0f, new StandardDecelerateEasingAdapter(easings))
                        - f;
        if (!rainMainMenuScreen.isAccountCardInsideClip(f10, 8.0f)) {
            easings = Easings.INSTANCE;
            rainMainMenuScreenAccountCardAnimationState
                    .getHover()
                    .animate(0.0f, 170.0f, new StandardDecelerateEasingAdapter(easings));
            return;
        }
        boolean bl4 =
                rainMainMenuScreen.drawAccountCard(
                        accountManagerAccountEntry,
                        rainMainMenuScreenAccountCardAnimationState,
                        f2,
                        f3,
                        f4,
                        f9,
                        f10,
                        f5,
                        f6,
                        l);
        if (bl4
                && RainMainMenuScreen.isAccountCardInsideClip$default(
                        rainMainMenuScreen, f10, 0.0f, 2, null)) {
            ((Collection) arrayList)
                    .add(
                            new RainMainMenuScreenRenderedAccountCard(
                                    accountManagerAccountEntry.getName(), f9, f10));
        }
    }

    private static final UUID clearAllAccounts$lambda$2(
            AccountManagerAccountEntry accountManagerAccountEntry) {
        Intrinsics.checkNotNullParameter(accountManagerAccountEntry, "it");
        return accountManagerAccountEntry.getUuid();
    }

    private final void drawAccountsContentSections(
            float f,
            float f2,
            float f3,
            RainMainMenuScreenAccountListLayout rainMainMenuScreenAccountListLayout,
            float f4) {
        if (!((Collection) rainMainMenuScreenAccountListLayout.getFavourites()).isEmpty()) {
            this.drawAccountsContentSectionLine(f, f2, f3, 963.0f, 602.0f - f4, 358.0f);
            this.drawAccountsContentSectionLabel(
                    f, f2, f3, 847.0f, 596.0f - f4, ACCOUNTS_FAVOURITE_LABEL);
        }
        this.drawAccountsContentSectionLine(
                f, f2, f3, 870.0f, rainMainMenuScreenAccountListLayout.getAllLineY() - f4, 451.0f);
        this.drawAccountsContentSectionLabel(
                f,
                f2,
                f3,
                847.0f,
                rainMainMenuScreenAccountListLayout.getAllLabelY() - f4,
                ACCOUNTS_ALL_LABEL);
    }

    private final boolean drawAccountCard(
            AccountManagerAccountEntry accountManagerAccountEntry,
            RainMainMenuScreenAccountCardAnimationState rainMainMenuScreenAccountCardAnimationState,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            long l) {
        boolean bl = this.isDesignButtonHovered(f6, f7, f4, f5, 233.0f, 50.0f);
        Easings easings = Easings.INSTANCE;
        float f8 =
                RangesKt.coerceIn(
                        rainMainMenuScreenAccountCardAnimationState
                                .getHover()
                                .animate(
                                        bl ? 1.0f : 0.0f,
                                        170.0f,
                                        new StandardDecelerateEasingAdapter(easings)),
                        0.0f,
                        1.0f);
        Easings easings2 = Easings.INSTANCE;
        float f9 =
                RangesKt.coerceIn(
                        rainMainMenuScreenAccountCardAnimationState
                                .getSelection()
                                .animate(
                                        StringsKt.equals(
                                                        this.selectedAccountName,
                                                        accountManagerAccountEntry.getName(),
                                                        true)
                                                ? 1.0f
                                                : 0.0f,
                                        190.0f,
                                        new StandardDecelerateEasingAdapter(easings2)),
                        0.0f,
                        1.0f);
        float f10 =
                RangesKt.coerceIn(
                        (float) (l - rainMainMenuScreenAccountCardAnimationState.getAppearedAt())
                                / (float) 220L,
                        0.0f,
                        1.0f);
        float f11 = Easings.INSTANCE.emphasizedDecelerate(f10);
        long l2 =
                rainMainMenuScreenAccountCardAnimationState.getRemovalStartedAt() != 0L
                        ? rainMainMenuScreenAccountCardAnimationState.getRemovalStartedAt()
                        : (this.accountsClearStartedAt != 0L
                                ? this.accountsClearStartedAt
                                        + rainMainMenuScreenAccountCardAnimationState
                                                .getClearDelayMs()
                                : 0L);
        float f12 =
                l2 == 0L ? 0.0f : RangesKt.coerceIn((float) (l - l2) / (float) 180L, 0.0f, 1.0f);
        float f13 = Easings.INSTANCE.standardDecelerate(f12);
        float f14 = RangesKt.coerceIn(f11 * (1.0f - f13), 0.0f, 1.0f);
        if (f14 <= 0.001f) {
            return false;
        }
        float f15 = f4 + 10.0f * f13;
        float f16 = 0.96f + 0.04000002f * f11 + 0.014f * f8 - 0.035f * f13;
        float f17 = f + f15 * f3;
        float f18 = f2 + f5 * f3;
        float f19 = 233.0f * f3;
        float f20 = 50.0f * f3;
        float f21 = 0.85f;
        float f22 = 15.0f * f3;
        float f23 = RangesKt.coerceAtLeast(f22 - f21, 0.0f);
        float f24 = (float) 13 + (float) 25 * f9;
        float f25 = f24 + ((float) 64 - f24) * f8;
        float f26 = (float) 8 + (float) 5 * f9;
        float f27 = f26 + (18.0f - f26) * f8;
        float f28 =
                accountManagerAccountEntry.getType() == AccountManagerAccountType.MICROSOFT
                        ? 66.0f
                        : 50.0f;
        RenderMatrices.INSTANCE.pushMatrix();
        RenderMatrices.INSTANCE.startScale(f17 + f19 * 0.5f, f18 + f20 * 0.5f, f16);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(255, 255, 255, this.animatedAlpha(f25, f14)))
                .round(f22)
                .draw(f17, f18, f19, f20);
        float f29 = f17 + f21;
        float f30 = f18 + f21;
        float f31 = f19 - f21 * 2.0f;
        float f32 = f20 - f21 * 2.0f;
        BlurredRectRenderer blurredRectRenderer =
                Renderers.INSTANCE.getBLURRED_RECT().priority(ClientRenderPipeline.WINDOW_RECT);
        Color color = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color, "BLACK");
        blurredRectRenderer.color(color).round(f23).mix(0.03f * f14).draw(f29, f30, f31, f32);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(255, 255, 255, this.animatedAlpha(f27, f14)))
                .round(f23)
                .draw(f29, f30, f31, f32);
        this.drawAccountHead(accountManagerAccountEntry, f9, f14, f, f2, f3, f15, f5);
        if (accountManagerAccountEntry.getType() == AccountManagerAccountType.MICROSOFT) {
            this.drawAccountMicrosoftLogo(f, f2, f3, f15, f5, f14);
        }
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE
                        .getGS_MEDIUM()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                accountManagerAccountEntry.getName(),
                f + (f15 + f28) * f3,
                f2 + (f5 + 10.0f) * f3,
                14.0f * f3,
                new Color(255, 255, 255, this.animatedAlpha((float) 140 + (float) 115 * f9, f14)),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE
                        .getGS_REGULAR()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                accountManagerAccountEntry.getAddedAt(),
                f + (f15 + 50.0f) * f3,
                f2 + (f5 + 26.0f) * f3,
                12.0f * f3,
                new Color(255, 255, 255, this.animatedAlpha((float) 38 + (float) 26 * f9, f14)),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        this.drawAccountCardIcons(
                accountManagerAccountEntry,
                f9,
                f8,
                f14,
                rainMainMenuScreenAccountCardAnimationState,
                f,
                f2,
                f3,
                f15,
                f5,
                l);
        RenderMatrices.INSTANCE.popMatrix();
        return f14 >= 0.55f && f13 < 0.15f;
    }

    private final boolean isAccountListHovered(float f, float f2) {
        return this.isDesignButtonHovered(f, f2, 831.0f, 590.0f, 513.0f, 270.0f);
    }

    private final int animatedAlpha(float f, float f2) {
        return RangesKt.coerceIn(MathKt.roundToInt(f * f2), 0, 255);
    }

    private final float buttonHoverProgress(
            RainMainMenuScreenMainMenuButton rainMainMenuScreenMainMenuButton,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            boolean bl) {
        float f10 = f3 + f6 * f5;
        float f11 = f4 + f7 * f5;
        boolean bl2 = bl || f >= f10 && f <= f10 + f8 * f5 && f2 >= f11 && f2 <= f11 + f9 * f5;
        Easings easings = Easings.INSTANCE;
        return MapsKt.getValue(this.buttonHoverAnimations, rainMainMenuScreenMainMenuButton)
                .animate(bl2 ? 1.0f : 0.0f, 220.0f, new StandardDecelerateEasingAdapter(easings));
    }

    private final void drawSettingsIcon(float f, float f2, float f3, float f4) {
        float f5 = 16.0f * f3;
        float f6 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getICON(), SETTINGS_ICON, f5, 0.0f, 4, null);
        float f7 = f + 1190.0f * f3 - f6;
        float f8 = f2 + 631.5f * f3;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON().priority(ClientRenderPipeline.WINDOW_TEXT),
                SETTINGS_ICON,
                f7,
                f8,
                f5,
                this.buttonContentColor(f4),
                0.0f,
                0.6f,
                0.0f,
                0,
                0.0f,
                928,
                null);
    }

    public static /* synthetic */ Color accountsControlContentColor$default(
            RainMainMenuScreen rainMainMenuScreen, float f, int n, int n2, Object object) {
        if ((n2 & 2) != 0) {
            n = 64;
        }
        return rainMainMenuScreen.accountsControlContentColor(f, n);
    }

    private final void startMicrosoftLogin() {
        Thread thread;
        if (this.microsoftLoginInProgress) {
            return;
        }
        this.microsoftLoginInProgress = true;
        this.microsoftLoginLabel = "Opening browser...";
        Thread thread2 =
                thread =
                        new Thread(
                                () -> RainMainMenuScreen.startMicrosoftLogin$lambda$0(this),
                                "Rain Microsoft Login");
        boolean bl = false;
        thread2.setDaemon(true);
        thread2.start();
    }

    private final void drawAccountsControlLabels(
            float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        String string;
        boolean bl = this.nicknameInputFocused && Util.getMeasuringTimeMs() / 500L % 2L == 0L;
        boolean bl2 = this.searchInputFocused && Util.getMeasuringTimeMs() / 500L % 2L == 0L;
        String string2 =
                ((CharSequence) this.nicknameInput).length() > 0
                        ? this.nicknameInput + (bl ? "|" : "")
                        : (this.nicknameInputFocused
                                ? (bl ? "|" : "")
                                : ACCOUNTS_FIRST_BUTTON_LABEL);
        string =
                ((CharSequence) this.searchInput).length() > 0
                        ? this.searchInput + (bl2 ? "|" : "")
                        : (this.searchInputFocused ? (bl2 ? "|" : "") : ACCOUNTS_SEARCH_LABEL);
        int n =
                this.nicknameInputFocused || ((CharSequence) this.nicknameInput).length() > 0
                        ? 140
                        : 64;
        this.drawAccountsLeftAlignedLabel(f, f2, f3, 602.0f, 625.0f, string2, f4, n);
        RainMainMenuScreen.drawAccountsLeftAlignedLabel$default(
                this, f, f2, f3, 602.0f, 677.0f, ACCOUNTS_SECOND_BUTTON_LABEL, f5, 0, 128, null);
        RainMainMenuScreen.drawAccountsLeftAlignedLabel$default(
                this, f, f2, f3, 602.0f, 760.0f, this.microsoftLoginLabel, f6, 0, 128, null);
        RainMainMenuScreen.drawAccountsLeftAlignedLabel$default(
                this, f, f2, f3, 602.0f, 812.0f, ACCOUNTS_FOURTH_BUTTON_LABEL, f7, 0, 128, null);
        RainMainMenuScreen.drawAccountsLeftAlignedLabel$default(
                this,
                f,
                f2,
                f3,
                853.0f,
                542.0f,
                string,
                0.0f,
                this.searchInputFocused || ((CharSequence) this.searchInput).length() > 0
                        ? 140
                        : 64,
                64,
                null);
        float f8 = 1255.0f;
        int n2 =
                RangesKt.coerceIn(
                        MathKt.roundToInt(
                                (float) 64 * (1.0f - this.accountsActionSliderProgress / 0.65f)),
                        0,
                        64);
        if (n2 > 0) {
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE
                            .getGS_MEDIUM()
                            .priority(ClientRenderPipeline.WINDOW_TEXT)
                            .smoothness(0.6f),
                    ACCOUNTS_ACTION_LABEL,
                    f + f8 * f3,
                    f2 + this.accountsControlTextY(542.0f) * f3,
                    14.0f * f3,
                    new Color(255, 255, 255, n2),
                    0.0f,
                    32,
                    null);
        }
    }

    private final void drawButtonLabel(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            String string,
            float f8) {
        float f9 = 16.0f * f3;
        float f10 = f + (f4 + 24.0f) * f3;
        float f11 = f2 + (f5 + (f7 - 16.0f) * 0.46f) * f3;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE
                        .getGS_MEDIUM()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                string,
                f10,
                f11,
                f9,
                this.buttonContentColor(f8),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    @Override
    public boolean mouseReleased(@NotNull Click click) {
        Intrinsics.checkNotNullParameter(click, "event");
        if (click.button() == 0 && this.accountListScrollDragging) {
            this.accountListScrollDragging = false;
            return true;
        }
        if (click.button() == 0 && this.accountsActionSliderDragging) {
            this.finishAccountsActionSliderDrag();
            return true;
        }
        if (click.button() == 0 && this.exitSliderDragging) {
            this.finishExitSliderDrag();
            return true;
        }
        return super.mouseReleased(click);
    }

    private final void beginClearAllAccountsAnimation() {
        long l;
        if (this.accountsClearStartedAt != 0L || AccountManager.INSTANCE.entries().isEmpty()) {
            return;
        }
        this.accountsClearStartedAt = l = Util.getMeasuringTimeMs();
        Iterable iterable = this.renderedAccountCards;
        boolean bl = false;
        int n = 0;
        for (Object t : iterable) {
            int n2;
            if ((n2 = n++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RainMainMenuScreenRenderedAccountCard rainMainMenuScreenRenderedAccountCard =
                    (RainMainMenuScreenRenderedAccountCard) t;
            int n3 = n2;
            boolean bl2 = false;
            String string =
                    rainMainMenuScreenRenderedAccountCard.getAccountName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            RainMainMenuScreenAccountCardAnimationState
                    rainMainMenuScreenAccountCardAnimationState =
                            this.accountCardAnimations.get(string);
            if (rainMainMenuScreenAccountCardAnimationState == null) continue;
            rainMainMenuScreenAccountCardAnimationState.setClearDelayMs(
                    (long) RangesKt.coerceAtMost(n3, 7) * 20L);
        }
        int n4 =
                RangesKt.coerceAtLeast(
                        RangesKt.coerceAtMost(this.renderedAccountCards.size(), 8), 1);
        this.accountsClearFinishesAt = l + 180L + (long) (n4 + -1) * 20L;
    }

    private static final boolean clearAllAccounts$lambda$1(
            AccountManagerAccountEntry accountManagerAccountEntry) {
        Intrinsics.checkNotNullParameter(accountManagerAccountEntry, "it");
        return accountManagerAccountEntry.getType() == AccountManagerAccountType.MICROSOFT;
    }

    private final void drawAccountsContentSectionLine(
            float f, float f2, float f3, float f4, float f5, float f6) {
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(255, 255, 255, 25))
                .round(0.0f)
                .draw(f + f4 * f3, f2 + f5 * f3, f6 * f3, 1.0f);
    }

    private final void drawExitSliderProgress(float f, float f2, float f3) {
        if (this.exitSliderProgress <= 0.001f) {
            return;
        }
        float f4 = 1.0f * f3;
        float f5 = f + 770.0f * f3 + f4;
        float f6 = f2 + 976.0f * f3 + f4;
        float f7 = (30.0f + 320.0f * this.exitSliderProgress) * f3 - f4;
        float f8 = 60.0f * f3 - f4 * 2.0f;
        float f9 = 21.0f * f3;
        int n = MathKt.roundToInt((float) 38 * this.exitSliderProgress);
        Color color = new Color(255, 255, 255, n);
        Color color2 = new Color(189, 189, 189, n);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(color, color, color2, color2)
                .round(RangesKt.coerceAtMost(f9, f7 * 0.5f))
                .draw(f5, f6, f7, f8);
    }

    public static final /* synthetic */ Color access$getBUTTON_SHADOW_COLOR$cp() {
        return BUTTON_SHADOW_COLOR;
    }

    private final void activateMicrosoftAccount(
            AccountManagerAccountEntry accountManagerAccountEntry) {
        Thread thread;
        UUID uUID = accountManagerAccountEntry.getUuid();
        if (uUID == null) {
            return;
        }
        UUID uUID2 = uUID;
        if (this.microsoftLoginInProgress) {
            return;
        }
        this.microsoftLoginInProgress = true;
        this.microsoftLoginLabel = "Switching...";
        Thread thread2 =
                thread =
                        new Thread(
                                () ->
                                        RainMainMenuScreen.activateMicrosoftAccount$lambda$0(
                                                uUID2, this, accountManagerAccountEntry),
                                "Rain Account Switch");
        boolean bl = false;
        thread2.setDaemon(true);
        thread2.start();
    }

    public static final /* synthetic */ int access$getSelectedBackgroundIndex$cp() {
        return selectedBackgroundIndex;
    }

    @Override
    public boolean mouseDragged(@NotNull Click click, double d, double d2) {
        Intrinsics.checkNotNullParameter(click, "event");
        if (click.button() == 0 && this.accountListScrollDragging) {
            this.updateAccountScrollDrag((float) click.y());
            return true;
        }
        if (click.button() == 0 && this.accountsActionSliderDragging) {
            this.updateAccountsActionSliderDrag((float) click.x());
            return true;
        }
        if (click.button() == 0 && this.exitSliderDragging) {
            this.updateExitSliderDrag((float) click.x());
            return true;
        }
        return super.mouseDragged(click, d, d2);
    }

    private final void renderAccountsPanel(float f, float f2) {
        float f3;
        float f4;
        float f5 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f6 = ((float) this.width - 1920.0f * f5) * 0.5f;
        float f7 = ((float) this.height - 1080.0f * f5) * 0.5f;
        float f8 = f6 + 563.0f * f5;
        float f9 = f7 + 526.0f * f5;
        float f10 = 800.0f * f5;
        float f11 = 350.0f * f5;
        float f12 = 260.0f * f5;
        float f13 = 24.0f * f5;
        float f14 = 1.0f * f5;
        float f15 = 1.0f;
        float f16 = RangesKt.coerceAtLeast(f13 - f14, 0.0f);
        Color color = new Color(255, 255, 255, 13);
        Easings easings = Easings.INSTANCE;
        float f17 =
                this.nicknameFocusAnimation.animate(
                        this.nicknameInputFocused ? 1.0f : 0.0f,
                        180.0f,
                        new StandardDecelerateEasingAdapter(easings));
        Easings easings2 = Easings.INSTANCE;
        float f18 =
                this.searchFocusAnimation.animate(
                        this.searchInputFocused ? 1.0f : 0.0f,
                        180.0f,
                        new StandardDecelerateEasingAdapter(easings2));
        float f19 = this.nicknameFeedbackProgress();
        if (!this.nicknameFeedbackSuccess && f19 > 0.0f) {
            f4 = 1.0f - f19;
            f3 = (float) (Math.sin((double) f4 * Math.PI * 8.0) * (double) f19 * (double) 3.0f);
        } else {
            f3 = 0.0f;
        }
        float f20 = f3;
        f4 =
                RainMainMenuScreen.buttonHoverProgress$default(
                        this,
                        RainMainMenuScreenMainMenuButton.ACCOUNT_ADD,
                        f,
                        f2,
                        f6,
                        f7,
                        f5,
                        587.0f,
                        677.0f,
                        212.0f,
                        40.0f,
                        false,
                        1024,
                        null);
        float f21 =
                RainMainMenuScreen.buttonHoverProgress$default(
                        this,
                        RainMainMenuScreenMainMenuButton.ACCOUNT_MICROSOFT,
                        f,
                        f2,
                        f6,
                        f7,
                        f5,
                        587.0f,
                        760.0f,
                        212.0f,
                        40.0f,
                        false,
                        1024,
                        null);
        float f22 =
                RainMainMenuScreen.buttonHoverProgress$default(
                        this,
                        RainMainMenuScreenMainMenuButton.ACCOUNT_RANDOM,
                        f,
                        f2,
                        f6,
                        f7,
                        f5,
                        587.0f,
                        812.0f,
                        212.0f,
                        40.0f,
                        false,
                        1024,
                        null);
        this.drawButtonShadow(f8, f9, f10, f11, f13, f5);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(color)
                .round(f13)
                .draw(f8, f9, f10, f11);
        BlurredRectRenderer blurredRectRenderer =
                Renderers.INSTANCE.getBLURRED_RECT().priority(ClientRenderPipeline.WINDOW_RECT);
        Color color2 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color2, "BLACK");
        blurredRectRenderer
                .color(color2)
                .round(f16)
                .mix(0.03f)
                .draw(f8 + f14, f9 + f14, f10 - f14 * 2.0f, f11 - f14 * 2.0f);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(192, 192, 192, 8))
                .round(new Vector4f(f16, 0.0f, f16, 0.0f))
                .draw(f8 + f14, f9 + f14, f12 - f14, f11 - f14 * 2.0f);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(color)
                .round(0.0f)
                .draw(f8 + f12 - f15, f9 + f14, f15, f11 - f14 * 2.0f);
        this.drawAccountsSidebarButton(
                f6 + f20 * f5, f7, f5, 625.0f, f17, true, f19, this.nicknameFeedbackSuccess);
        RainMainMenuScreen.drawAccountsSidebarButton$default(
                this, f6, f7, f5, 677.0f, f4, false, 0.0f, false, 224, null);
        RainMainMenuScreen.drawAccountsSidebarButton$default(
                this, f6, f7, f5, 760.0f, f21, false, 0.0f, false, 224, null);
        RainMainMenuScreen.drawAccountsSidebarButton$default(
                this, f6, f7, f5, 812.0f, f22, false, 0.0f, false, 224, null);
        this.drawAccountsSidebarLine(f6, f7, f5, 587.0f, 603.0f, 212.0f);
        this.drawAccountsSidebarLine(f6, f7, f5, 623.0f, 738.0f, 140.0f);
        this.drawAccountsNicknameIconDivider(f6, f7, f5);
        RainMainMenuScreen.drawAccountsContentField$default(
                this, f6, f7, f5, 839.0f, 300.0f, f18, false, 64, null);
        RainMainMenuScreen.drawAccountsContentField$default(
                this, f6, f7, f5, 1155.0f, 192.0f, 0.0f, false, 96, null);
        RainMainMenuScreen.drawAccountsContentField$default(
                this,
                f6,
                f7,
                f5,
                1155.0f + 152.0f * this.accountsActionSliderProgress,
                40.0f,
                0.0f,
                true,
                32,
                null);
        this.drawAccountsSearchIconDivider(f6, f7, f5);
        this.drawAccountsSidebarHeader(f6, f7, f5);
        this.drawAccountsControlLabels(f6, f7, f5, f17, f4, f21, f22);
        this.drawAccountsControlIcons(f6, f7, f5, f17, f4, f21, f22);
        RainMainMenuScreenAccountListLayout rainMainMenuScreenAccountListLayout =
                this.accountListLayout();
        Easings easings3 = Easings.INSTANCE;
        StandardDecelerateEasingAdapter standardDecelerateEasingAdapter =
                new StandardDecelerateEasingAdapter(easings3);
        easings3 = Easings.INSTANCE;
        StandardDecelerateEasingAdapter standardDecelerateEasingAdapterValue2 =
                new StandardDecelerateEasingAdapter(easings3);
        easings3 = Easings.INSTANCE;
        RainMainMenuScreenAccountListLayout rainMainMenuScreenAccountListLayout2 =
                RainMainMenuScreenAccountListLayout.copy$default(
                        rainMainMenuScreenAccountListLayout,
                        null,
                        null,
                        this.allLabelYAnimation.animate(
                                rainMainMenuScreenAccountListLayout.getAllLabelY(),
                                240.0f,
                                standardDecelerateEasingAdapter),
                        this.allLineYAnimation.animate(
                                rainMainMenuScreenAccountListLayout.getAllLineY(),
                                240.0f,
                                standardDecelerateEasingAdapterValue2),
                        this.allCardsYAnimation.animate(
                                rainMainMenuScreenAccountListLayout.getAllCardsY(),
                                240.0f,
                                new StandardDecelerateEasingAdapter(easings3)),
                        0.0f,
                        35,
                        null);
        this.updateAccountListScroll(rainMainMenuScreenAccountListLayout2.getMaxScroll());
        ScissorState.INSTANCE.start(f6 + 831.0f * f5, f7 + 590.0f * f5, 500.0f * f5, 270.0f * f5);
        this.drawAccountsContentSections(
                f6, f7, f5, rainMainMenuScreenAccountListLayout2, this.accountListScroll);
        this.drawAccountCards(
                f6, f7, f5, rainMainMenuScreenAccountListLayout, this.accountListScroll, f, f2);
        ScissorState.INSTANCE.end();
        this.drawAccountsScrollBar(
                f6, f7, f5, rainMainMenuScreenAccountListLayout2.getMaxScroll(), f, f2);
    }

    private final void drawButtonIcon(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            String string,
            float f8) {
        float f9 = this.normalizedButtonIconSize(string);
        float f10 = f9 * f3;
        float f11 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getICON2(), string, f10, 0.0f, 4, null);
        float f12 = f + (f4 + f6 - 24.0f) * f3 - f11;
        float f13 = f2 + (f5 + (f7 - f9) * 0.5f) * f3;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON2().priority(ClientRenderPipeline.WINDOW_TEXT),
                string,
                f12,
                f13,
                f10,
                this.buttonContentColor(f8),
                0.0f,
                0.6f,
                0.0f,
                0,
                0.0f,
                928,
                null);
    }

    private final void drawAccountCards(
            float f,
            float f2,
            float f3,
            RainMainMenuScreenAccountListLayout rainMainMenuScreenAccountListLayout,
            float f4,
            float f5,
            float f6) {
        float f7;
        float f8;
        int n;
        int n2;
        boolean bl;
        int n3;
        AccountManagerAccountEntry accountManagerAccountEntry;
        int n4;
        Object t;
        ArrayList<RainMainMenuScreenRenderedAccountCard> arrayList =
                new ArrayList<RainMainMenuScreenRenderedAccountCard>();
        long l = Util.getMeasuringTimeMs();
        Ref.IntRef intRef = new Ref.IntRef();
        boolean bl2 = this.accountCardsInitialized;
        boolean bl3 =
                rainMainMenuScreenAccountListLayout.getFavourites().isEmpty()
                        && rainMainMenuScreenAccountListLayout.getRegular().isEmpty();
        Object object = Easings.INSTANCE;
        float f9 =
                RangesKt.coerceIn(
                        this.accountEmptyStateAnimation.animate(
                                bl3 ? 1.0f : 0.0f,
                                220.0f,
                                new StandardDecelerateEasingAdapter((Easings) object)),
                        0.0f,
                        1.0f);
        if (bl3) {
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE
                            .getGS_MEDIUM()
                            .priority(ClientRenderPipeline.WINDOW_TEXT)
                            .smoothness(0.6f),
                    ACCOUNTS_EMPTY_TEXT,
                    f + 1092.0f * f3,
                    f2 + (720.0f + 4.0f * (1.0f - f9)) * f3,
                    14.0f * f3,
                    new Color(255, 255, 255, this.animatedAlpha(38.0f, f9)),
                    0.0f,
                    32,
                    null);
            this.renderedAccountCards = CollectionsKt.emptyList();
            this.accountCardsInitialized = true;
            return;
        }
        Iterable rain$cards = (Iterable) rainMainMenuScreenAccountListLayout.getFavourites();
        boolean bl4 = false;
        int n5 = 0;
        Iterator iterator2 = rain$cards.iterator();
        while (iterator2.hasNext()) {
            t = iterator2.next();
            if ((n4 = n5++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            accountManagerAccountEntry = (AccountManagerAccountEntry) t;
            n3 = n4;
            bl = false;
            n2 = n3 % 2;
            n = n3 / 2;
            f8 = 839.0f + (float) n2 * 248.0f;
            f7 = 623.0f + (float) n * 66.0f;
            RainMainMenuScreen.drawAccountCards$drawAnimatedCard(
                    this,
                    intRef,
                    f4,
                    f,
                    f2,
                    f3,
                    f5,
                    f6,
                    l,
                    arrayList,
                    bl2,
                    accountManagerAccountEntry,
                    f8,
                    f7);
        }
        rain$cards = (Iterable) rainMainMenuScreenAccountListLayout.getRegular();
        bl4 = false;
        n5 = 0;
        iterator2 = rain$cards.iterator();
        while (iterator2.hasNext()) {
            t = iterator2.next();
            if ((n4 = n5++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            accountManagerAccountEntry = (AccountManagerAccountEntry) t;
            n3 = n4;
            bl = false;
            n2 = n3 % 2;
            n = n3 / 2;
            f8 = 839.0f + (float) n2 * 248.0f;
            f7 = rainMainMenuScreenAccountListLayout.getAllCardsY() + (float) n * 66.0f;
            RainMainMenuScreen.drawAccountCards$drawAnimatedCard(
                    this,
                    intRef,
                    f4,
                    f,
                    f2,
                    f3,
                    f5,
                    f6,
                    l,
                    arrayList,
                    bl2,
                    accountManagerAccountEntry,
                    f8,
                    f7);
        }
        this.renderedAccountCards = arrayList;
        this.accountCardsInitialized = true;
    }

    private final boolean isVanillaMenuButtonHovered(float f, float f2) {
        float f3 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f4 = ((float) this.width - 1920.0f * f3) * 0.5f;
        float f5 = ((float) this.height - 1080.0f * f3) * 0.5f;
        float f6 = f4 + 120.0f * f3;
        float f7 = f5 + 976.0f * f3;
        float f8 = 60.0f * f3;
        return f >= f6 && f <= f6 + f8 && f2 >= f7 && f2 <= f7 + f8;
    }

    private final void drawAccountsLeftAlignedLabel(
            float f, float f2, float f3, float f4, float f5, String string, float f6, int n) {
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE
                        .getGS_MEDIUM()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                string,
                f + f4 * f3,
                f2 + this.accountsControlTextY(f5) * f3,
                14.0f * f3,
                this.accountsControlContentColor(f6, n),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private final void createRandomAccount() {
        int n = 100;
        int n2 = 0;
        while (n2 < n) {
            StringBuilder stringBuilder;
            int n3 = n2++;
            boolean bl = false;
            StringBuilder stringBuilder2 = stringBuilder = new StringBuilder();
            boolean bl2 = false;
            stringBuilder2.append(
                    (String)
                            CollectionsKt.random(
                                    (Collection) RANDOM_ACCOUNT_PREFIXES, Random.Default));
            stringBuilder2.append(
                    (String)
                            CollectionsKt.random(
                                    (Collection) RANDOM_ACCOUNT_SUFFIXES, Random.Default));
            stringBuilder2.append(Random.Default.nextInt(10, 1000));
            String string = StringsKt.take(stringBuilder.toString(), 16);
            switch (RainMainMenuScreenSwitchTable.$EnumSwitchMapping$0[
                    AccountManager.INSTANCE.add(string).ordinal()]) {
                case 1:
                    {
                        this.preloadAccountSkin(string);
                        this.selectedAccountName = string;
                        this.nicknameInputFocused = false;
                        return;
                    }
                case 2:
                    {
                        break;
                    }
                default:
                    {
                        return;
                    }
            }
        }
    }

    private final float entranceProgress(long l, long l2) {
        float f = RangesKt.coerceIn((float) (l - l2) / 700.0f, 0.0f, 1.0f);
        return Easings.INSTANCE.emphasizedDecelerate(f);
    }

    private final Color accountsControlContentColor(float f, int n) {
        int n2 = MathKt.roundToInt(255.0f * (1.0f - f));
        int n3 = MathKt.roundToInt((float) n + (float) (191 - n) * f);
        return new Color(n2, n2, n2, n3);
    }

    private final RainMainMenuScreenAccountListLayout accountListLayout() {
        String string = ((Object) StringsKt.trim((CharSequence) this.searchInput)).toString();
        Iterable iterable = AccountManager.INSTANCE.entries();
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection rain$filtered = (Collection) new ArrayList();
        boolean bl2 = false;
        for (Object object : iterable2) {
            Object object2 = (AccountManagerAccountEntry) object;
            boolean bl3 = false;
            if (!(((CharSequence) string).length() == 0
                    || StringsKt.contains(
                            (CharSequence) ((AccountManagerAccountEntry) object2).getName(),
                            string,
                            true))) continue;
            rain$filtered.add(object);
        }
        List list = (List) rain$filtered;
        Iterable iterable4 = list;
        boolean bl4 = false;
        Iterable rain$favouriteInput = (Iterable) iterable4;
        Collection rain$favourites = (Collection) new ArrayList();
        boolean bl5 = false;
        for (Object object2 : rain$favouriteInput) {
            AccountManagerAccountEntry accountManagerAccountEntry =
                    (AccountManagerAccountEntry) object2;
            boolean bl6 = false;
            if (!accountManagerAccountEntry.getFavourite()) continue;
            rain$favourites.add(object2);
        }
        List rain$favouriteList = (List) rain$favourites;
        Iterable iterable6 = list;
        boolean bl7 = false;
        Iterable rain$regularInput = (Iterable) iterable6;
        Collection collection = new ArrayList();
        boolean bl8 = false;
        for (Object e : rain$regularInput) {
            AccountManagerAccountEntry accountManagerAccountEntry = (AccountManagerAccountEntry) e;
            boolean bl9 = false;
            if (accountManagerAccountEntry.getFavourite()) continue;
            collection.add(e);
        }
        List rain$regularList = (List) collection;
        int n = (rain$favouriteList.size() + 1) / 2;
        float f = (float) RangesKt.coerceAtLeast(n - 1, 0) * 66.0f;
        boolean bl10 = !((Collection) rain$favouriteList).isEmpty();
        float f2 = bl10 ? 687.0f + f : 596.0f;
        float f3 = bl10 ? 693.0f + f : 602.0f;
        float f4 = bl10 ? 714.0f + f : 623.0f;
        int n2 = (rain$regularList.size() + 1) / 2;
        float f5 = f3 + 1.0f;
        if (n > 0) {
            f5 = Math.max(f5, 623.0f + (float) (n - 1) * 66.0f + 50.0f);
        }
        if (n2 > 0) {
            f5 = Math.max(f5, f4 + (float) (n2 - 1) * 66.0f + 50.0f);
        }
        float f6 = 852.0f;
        return new RainMainMenuScreenAccountListLayout(
                (List<AccountManagerAccountEntry>) rain$favouriteList,
                (List<AccountManagerAccountEntry>) rain$regularList,
                f2,
                f3,
                f4,
                RangesKt.coerceAtLeast(f5 - f6, 0.0f));
    }

    private final void renderWelcomeIcon(float f) {
        float f2 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f3 = ((float) this.width - 1920.0f * f2) * 0.5f;
        float f4 = ((float) this.height - 1080.0f * f2) * 0.5f;
        float f5 = 20.0f * f2;
        float f6 = f3 + 960.0f * f2;
        float f7 = f4 + 460.0f * f2;
        float f8 = 1.0f - f;
        if (f8 > 0.001f) {
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE
                            .getICON2()
                            .priority(ClientRenderPipeline.WINDOW_TEXT)
                            .smoothness(0.6f),
                    WELCOME_ICON,
                    f6,
                    f7 - 7.0f * f * f2,
                    f5,
                    new Color(255, 255, 255, MathKt.roundToInt(64.0f * f8)),
                    0.0f,
                    32,
                    null);
        }
        if (f > 0.001f) {
            float f9 = 20.7f * f2;
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE
                            .getICON2()
                            .priority(ClientRenderPipeline.WINDOW_TEXT)
                            .smoothness(0.6f),
                    ACCOUNTS_HEADER_ICON,
                    f6,
                    f7 + 7.0f * (1.0f - f) * f2,
                    f9,
                    new Color(255, 255, 255, MathKt.roundToInt(64.0f * f)),
                    0.0f,
                    32,
                    null);
        }
    }

    @Override
    public boolean mouseClicked(@NotNull Click click, boolean bl) {
        Intrinsics.checkNotNullParameter(click, "event");
        if (click.button() == 0) {
            float f;
            RainMainMenuScreenBottomAction rainMainMenuScreenBottomAction =
                    this.bottomActionAt((float) click.x(), (float) click.y());
            if (rainMainMenuScreenBottomAction != null) {
                RainMainMenuScreenBottomAction rainMainMenuScreenBottomAction2 =
                        rainMainMenuScreenBottomAction;
                boolean bl2 = false;
                Util.getOperatingSystem()
                        .open(URI.create(rainMainMenuScreenBottomAction2.getUrl()));
                return true;
            }
            if (this.isBackgroundButtonHovered((float) click.x(), (float) click.y())) {
                selectedBackgroundIndex =
                        (selectedBackgroundIndex + 1)
                                % MainMenuBackgrounds.getMAIN_MENU_BACKGROUND_TEXTURE_KEYS().size();
                MainMenuSettings.INSTANCE.saveBackgroundIndex(
                        selectedBackgroundIndex,
                        MainMenuBackgrounds.getMAIN_MENU_BACKGROUND_TEXTURE_KEYS().size());
                this.client
                        .getSoundManager()
                        .play(
                                PositionedSoundInstance.ui(
                                        ClientSounds.INSTANCE.getCHANGE(), 1.0f, 1.0f));
                return true;
            }
            if (this.isVanillaMenuButtonHovered((float) click.x(), (float) click.y())) {
                MainMenuSettings.setCustomMenuEnabled(false);
                this.client
                        .getSoundManager()
                        .play(
                                PositionedSoundInstance.ui(
                                        ClientSounds.INSTANCE.getCHANGE(), 1.0f, 1.0f));
                this.client.setScreen(new TitleScreen());
                return true;
            }
            if (this.isExitSliderHandleHovered((float) click.x(), (float) click.y())) {
                this.beginExitSliderDrag((float) click.x());
                return true;
            }
            if (this.activePage == RainMainMenuScreenMainMenuPage.ACCOUNTS
                    && this.isAccountScrollThumbHovered((float) click.x(), (float) click.y())) {
                this.beginAccountScrollDrag((float) click.y());
                return true;
            }
            if (this.activePage == RainMainMenuScreenMainMenuPage.ACCOUNTS
                    && this.isAccountsActionSliderHandleHovered(
                            (float) click.x(), (float) click.y())) {
                this.beginAccountsActionSliderDrag((float) click.x());
                return true;
            }
            if (this.activePage == RainMainMenuScreenMainMenuPage.ACCOUNTS) {
                float f2 = (float) click.x();
                if (this.isDesignButtonHovered(
                        f2, f = (float) click.y(), 839.0f, 542.0f, 300.0f, 40.0f)) {
                    this.searchInputFocused = true;
                    this.nicknameInputFocused = false;
                    return true;
                }
                this.searchInputFocused = false;
                if (this.isDesignButtonHovered(f2, f, 587.0f, 625.0f, 212.0f, 40.0f)) {
                    this.nicknameInputFocused = true;
                    return true;
                }
                if (this.isDesignButtonHovered(f2, f, 587.0f, 677.0f, 212.0f, 40.0f)) {
                    this.createNicknameAccount();
                    return true;
                }
                if (this.isDesignButtonHovered(f2, f, 587.0f, 760.0f, 212.0f, 40.0f)) {
                    this.startMicrosoftLogin();
                    return true;
                }
                if (this.isDesignButtonHovered(f2, f, 587.0f, 812.0f, 212.0f, 40.0f)) {
                    this.createRandomAccount();
                    return true;
                }
                if (this.handleAccountCardClick(f2, f)) {
                    return true;
                }
                this.nicknameInputFocused = false;
            }
            if (this.activePage == RainMainMenuScreenMainMenuPage.HOME) {
                float f3 = (float) click.x();
                f = (float) click.y();
                MinecraftClient minecraftClient = MinecraftClient.getInstance();
                Intrinsics.checkNotNullExpressionValue(minecraftClient, "getInstance(...)");
                MinecraftClient minecraftClient2 = minecraftClient;
                if (this.isDesignButtonHovered(f3, f, 712.0f, 532.0f, 240.0f, 61.0f)) {
                    minecraftClient2.setScreen(new SelectWorldScreen(this));
                    return true;
                }
                if (this.isDesignButtonHovered(f3, f, 974.0f, 532.0f, 240.0f, 61.0f)) {
                    minecraftClient2.setScreen(new MultiplayerScreen(this));
                    return true;
                }
                if (this.isDesignButtonHovered(f3, f, 712.0f, 609.0f, 240.0f, 61.0f)) {
                    this.openModsScreen();
                    return true;
                }
                if (this.isDesignButtonHovered(f3, f, 974.0f, 609.0f, 240.0f, 61.0f)) {
                    minecraftClient2.setScreen(new OptionsScreen(this, minecraftClient2.options));
                    return true;
                }
                if (this.isDesignButtonHovered(f3, f, 712.0f, 692.0f, 502.0f, 60.0f)) {
                    this.activePage = RainMainMenuScreenMainMenuPage.ACCOUNTS;
                    return true;
                }
            }
        }
        return super.mouseClicked(click, bl);
    }

    private static final void startMicrosoftLogin$lambda$0$0$0(
            RainMainMenuScreen rainMainMenuScreen,
            MicrosoftAccountServiceDeviceCode microsoftAccountServiceDeviceCode) {
        GLFW.glfwSetClipboardString(
                rainMainMenuScreen.client.getWindow().getHandle(),
                microsoftAccountServiceDeviceCode.getUserCode());
        rainMainMenuScreen.microsoftLoginLabel = "Finish in browser...";
        Util.getOperatingSystem()
                .open(URI.create(microsoftAccountServiceDeviceCode.getDirectVerificationUri()));
    }

    private final float normalizedButtonIconSize(String string) {
        return switch (string) {
            case "7" -> 17.0f;
            case ACCOUNTS_ACTION_SLIDER_ICON -> 20.0f;
            case "y" -> 20.0f;
            default -> 15.0f;
        };
    }

    private final void drawAccountsContentSectionLabel(
            float f, float f2, float f3, float f4, float f5, String string) {
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE
                        .getGS_MEDIUM()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                string,
                f + f4 * f3,
                f2 + f5 * f3,
                12.0f * f3,
                new Color(255, 255, 255, 38),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private final void renderMainIcon() {
        float f = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f2 = 220.0f * f;
        float f3 = 235.0f * f - f2 * 0.5f;
        GuiRenderQueue.enqueueA(
                (float) this.width * 0.5f + f2 * 0.13f, f3, f2, Color.WHITE.getRGB());
    }

    private final void finishAccountsActionSliderDrag() {
        this.accountsActionSliderDragging = false;
        if (this.accountsActionSliderProgress >= 0.9f) {
            this.beginClearAllAccountsAnimation();
        }
        this.accountsActionSliderAnimationFrom = this.accountsActionSliderProgress;
        this.accountsActionSliderAnimationStartedAt = Util.getMeasuringTimeMs();
        this.accountsActionSliderAnimating = true;
    }

    public static final /* synthetic */ Color access$getBUTTON_GRADIENT_TOP$cp() {
        return BUTTON_GRADIENT_TOP;
    }

    private final void appendSearchInput(String string) {
        if (this.searchInput.length() >= 32) {
            return;
        }
        String string2 = string;
        boolean bl = false;
        CharSequence charSequence = string2;
        StringBuilder appendable = new StringBuilder();
        boolean bl2 = false;
        int n = charSequence.length();
        for (int i = 0; i < n; ++i) {
            char c;
            char c2 = c = charSequence.charAt(i);
            boolean bl3 = false;
            if (!(Character.isLetterOrDigit(c2) || c2 == '_')) continue;
            appendable.append(c);
        }
        String string3 = ((StringBuilder) appendable).toString();
        int n2 = 32 - this.searchInput.length();
        this.searchInput = this.searchInput + StringsKt.take(string3, n2);
    }

    private final void drawAccountsContentField(
            float f, float f2, float f3, float f4, float f5, float f6, boolean bl) {
        float f7 = f + f4 * f3;
        float f8 = f2 + 542.0f * f3;
        float f9 = f5 * f3;
        float f10 = 40.0f * f3;
        float f11 = 0.85f;
        float f12 = 10.0f * f3;
        float f13 = RangesKt.coerceAtLeast(f12 - f11, 0.0f);
        int n = MathKt.roundToInt((float) 8 + (float) 56 * f6);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(255, 255, 255, n))
                .round(f12)
                .draw(f7, f8, f9, f10);
        float f14 = f7 + f11;
        float f15 = f8 + f11;
        float f16 = f9 - f11 * 2.0f;
        float f17 = f10 - f11 * 2.0f;
        BlurredRectRenderer blurredRectRenderer =
                Renderers.INSTANCE.getBLURRED_RECT().priority(ClientRenderPipeline.WINDOW_RECT);
        Color color = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color, "BLACK");
        blurredRectRenderer.color(color).round(f13).mix(0.03f).draw(f14, f15, f16, f17);
        if (bl) {
            int n2 = 8;
            Renderers.INSTANCE.getADVANCED_RECT().priority(ClientRenderPipeline.WINDOW_RECT);
            Renderers.INSTANCE
                    .getADVANCED_RECT()
                    .type(RectType.BASIC)
                    .color(
                            new Color(255, 255, 255, n2),
                            new Color(255, 255, 255, n2),
                            new Color(189, 189, 189, n2),
                            new Color(189, 189, 189, n2))
                    .radialGradient()
                    .round(f13)
                    .draw(f14, f15, f16, f17);
            Renderers.INSTANCE.getADVANCED_RECT().pixelated(0.0f);
        } else {
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(ClientRenderPipeline.WINDOW_RECT)
                    .color(new Color(255, 255, 255, 3))
                    .round(f13)
                    .draw(f14, f15, f16, f17);
        }
    }

    static {
        Companion = new RainMainMenuScreenCompanion(null);
        BUTTON_SHADOW_COLOR = new Color(0.0f, 0.0f, 0.0f, 0.55f);
        BUTTON_GRADIENT_TOP = Color.WHITE;
        BUTTON_GRADIENT_BOTTOM = new Color(189, 189, 189);
        RainMainMenuScreenBottomAction[] objectArray = new RainMainMenuScreenBottomAction[3];
        objectArray[0] = new RainMainMenuScreenBottomAction("O", "https://t.me/rainvisuals");
        objectArray[1] = new RainMainMenuScreenBottomAction("8", "https://discord.gg/Nb2S8A7Qhk");
        objectArray[2] = new RainMainMenuScreenBottomAction("L", "https://youtu.be/uRYyz3ICQTw");
        BOTTOM_ACTIONS = CollectionsKt.listOf(objectArray);
        String[] rain$accountPrefixes = new String[10];
        rain$accountPrefixes[0] = "Shadow";
        rain$accountPrefixes[1] = "Frost";
        rain$accountPrefixes[2] = "Lunar";
        rain$accountPrefixes[3] = "Neon";
        rain$accountPrefixes[4] = "Swift";
        rain$accountPrefixes[5] = "Dark";
        rain$accountPrefixes[6] = "Cloud";
        rain$accountPrefixes[7] = "Pixel";
        rain$accountPrefixes[8] = "Nova";
        rain$accountPrefixes[9] = "Ghost";
        RANDOM_ACCOUNT_PREFIXES = CollectionsKt.listOf(rain$accountPrefixes);
        String[] rain$accountSuffixes = new String[10];
        rain$accountSuffixes[0] = "Fox";
        rain$accountSuffixes[1] = "Wolf";
        rain$accountSuffixes[2] = "Ace";
        rain$accountSuffixes[3] = "Cat";
        rain$accountSuffixes[4] = "Raven";
        rain$accountSuffixes[5] = "Byte";
        rain$accountSuffixes[6] = "Storm";
        rain$accountSuffixes[7] = "Mint";
        rain$accountSuffixes[8] = "Star";
        rain$accountSuffixes[9] = "Void";
        RANDOM_ACCOUNT_SUFFIXES = CollectionsKt.listOf(rain$accountSuffixes);
        ACCOUNT_SKIN_ENTRIES = new HashMap();
        selectedBackgroundIndex =
                MainMenuSettings.INSTANCE.loadBackgroundIndex(
                        MainMenuBackgrounds.getMAIN_MENU_BACKGROUND_TEXTURE_KEYS().size());
    }

    private final boolean isBackgroundButtonHovered(float f, float f2) {
        float f3 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f4 = ((float) this.width - 1920.0f * f3) * 0.5f;
        float f5 = ((float) this.height - 1080.0f * f3) * 0.5f;
        float f6 = f4 + 44.0f * f3;
        float f7 = f5 + 976.0f * f3;
        float f8 = 60.0f * f3;
        return f >= f6 && f <= f6 + f8 && f2 >= f7 && f2 <= f7 + f8;
    }

    public static final /* synthetic */ Color access$getBUTTON_GRADIENT_BOTTOM$cp() {
        return BUTTON_GRADIENT_BOTTOM;
    }

    private final void drawAccountsMicrosoftLogo(float f, float f2, float f3, float f4) {
        float f5 = 14.0f * f3;
        float f6 = 1.5f * f3;
        float f7 = (f5 - f6) * 0.5f;
        float f8 = f + 770.0f * f3;
        float f9 = f2 + 773.0f * f3;
        Color[] colorArray =
                new Color[] {
                    new Color(242, 80, 34),
                    new Color(127, 186, 0),
                    new Color(0, 164, 239),
                    new Color(255, 185, 0)
                };
        Color[] colorArray2 = colorArray;
        int n = colorArray2.length;
        for (int i = 0; i < n; ++i) {
            Color color = colorArray2[i];
            Color color2 =
                    new Color(
                            MathKt.roundToInt(255.0f + ((float) color.getRed() - 255.0f) * f4),
                            MathKt.roundToInt(255.0f + ((float) color.getGreen() - 255.0f) * f4),
                            MathKt.roundToInt(255.0f + ((float) color.getBlue() - 255.0f) * f4),
                            MathKt.roundToInt((float) 64 + (float) 191 * f4));
            int n2 = i % 2;
            int n3 = i / 2;
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(ClientRenderPipeline.WINDOW_RECT)
                    .color(color2)
                    .round(0.0f)
                    .draw(f8 + (float) n2 * (f7 + f6), f9 + (float) n3 * (f7 + f6), f7, f7);
        }
    }

    private final void appendNicknameInput(String string) {
        if (this.nicknameInput.length() >= 16) {
            return;
        }
        String string2 = string;
        boolean bl = false;
        CharSequence charSequence = string2;
        StringBuilder appendable = new StringBuilder();
        boolean bl2 = false;
        int n = charSequence.length();
        for (int i = 0; i < n; ++i) {
            char c;
            char c2 = c = charSequence.charAt(i);
            boolean bl3 = false;
            if (!(Character.isLetterOrDigit(c2) || c2 == '_')) continue;
            appendable.append(c);
        }
        String string3 = ((StringBuilder) appendable).toString();
        int n2 = 16 - this.nicknameInput.length();
        this.nicknameInput = this.nicknameInput + StringsKt.take(string3, n2);
    }

    private final void renderBranding() {
        float f = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f2 = ((float) this.width - 1920.0f * f) * 0.5f;
        float f3 = ((float) this.height - 1080.0f * f) * 0.5f;
        long l = Util.getMeasuringTimeMs() - this.welcomeAnimationStartedAt;
        float f4 = this.entranceProgress(l, 40L);
        float f5 = this.entranceProgress(l, 120L);
        float f6 = f2 + 960.0f * f;
        float f7 = 20.0f * f;
        float f8 = 14.0f * f;
        float f9 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_SEMI(), BRAND_RAIN, f7, 0.0f, 4, null);
        float f10 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_SEMI(), BRAND_VISUALS, f7, 0.0f, 4, null);
        float f11 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), BRAND_VERSION, f8, 0.0f, 4, null);
        float f12 = f6 - (f9 + f10) * 0.5f;
        float f13 = f3 + 378.0f * f + 9.0f * f * (1.0f - f4);
        float f14 = f6 - f11 * 0.5f;
        float f15 = f3 + 401.0f * f + 9.0f * f * (1.0f - f5);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_SEMI().priority(ClientRenderPipeline.WINDOW_TEXT),
                BRAND_RAIN,
                f12,
                f13,
                f7,
                new Color(255, 255, 255, MathKt.roundToInt((float) 255 * f4)),
                0.0f,
                0.6f,
                0.0f,
                0,
                0.0f,
                928,
                null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_SEMI().priority(ClientRenderPipeline.WINDOW_TEXT),
                BRAND_VISUALS,
                f12 + f9,
                f13,
                f7,
                new Color(255, 255, 255, MathKt.roundToInt((float) 128 * f4)),
                0.0f,
                0.6f,
                0.0f,
                0,
                0.0f,
                928,
                null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.WINDOW_TEXT),
                BRAND_VERSION,
                f14,
                f15,
                f8,
                new Color(255, 255, 255, MathKt.roundToInt((float) 38 * f5)),
                0.0f,
                0.6f,
                0.0f,
                0,
                0.0f,
                928,
                null);
    }

    private final void drawAccountCardIcons(
            AccountManagerAccountEntry accountManagerAccountEntry,
            float f,
            float f2,
            float f3,
            RainMainMenuScreenAccountCardAnimationState rainMainMenuScreenAccountCardAnimationState,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            long l) {
        float f9 = f7 + 165.0f;
        float f10 = f7 + 201.0f;
        float f11 = f8 + 18.0f;
        float f12 = f8 + 17.0f;
        String string =
                accountManagerAccountEntry.getFavourite()
                        ? ACCOUNT_CARD_FAVOURITE_ACTIVE_ICON
                        : ACCOUNT_CARD_FAVOURITE_ICON;
        int n = accountManagerAccountEntry.getFavourite() ? 64 : 38;
        float f13 = (float) n + (float) (128 - n) * f;
        float f14 = f13 + ((float) 128 - f13) * f2;
        float f15 =
                rainMainMenuScreenAccountCardAnimationState.getFavouritePopStartedAt() == 0L
                        ? 1.0f
                        : RangesKt.coerceIn(
                                (float)
                                                (l
                                                        - rainMainMenuScreenAccountCardAnimationState
                                                                .getFavouritePopStartedAt())
                                        / (float) 260L,
                                0.0f,
                                1.0f);
        float f16 =
                rainMainMenuScreenAccountCardAnimationState.getFavouritePopStartedAt() == 0L
                                || f15 >= 1.0f
                        ? 0.0f
                        : (f15 < 0.45f
                                ? Easings.INSTANCE.standardDecelerate(f15 / 0.45f)
                                : 1.0f
                                        - Easings.INSTANCE.standardDecelerate(
                                                (f15 - 0.45f) / 0.55f));
        float f17 = 16.0f * (1.0f + 0.18f * f16);
        float f18 = (f17 - 16.0f) * 0.5f;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE
                        .getICON2()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                string,
                f4 + (f9 - f18) * f6,
                f5 + (f12 - f18) * f6,
                f17 * f6,
                new Color(255, 255, 255, this.animatedAlpha(f14, f3)),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE
                        .getICON2()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                ACCOUNT_CARD_DELETE_ICON,
                f4 + f10 * f6,
                f5 + f11 * f6,
                14.0f * f6,
                new Color(
                        255,
                        255,
                        255,
                        this.animatedAlpha((float) 64 + (float) 64 * Math.max(f, f2), f3)),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    public static final /* synthetic */ List access$getBOTTOM_ACTIONS$cp() {
        return BOTTOM_ACTIONS;
    }

    private final void updateAccountListScroll(float f) {
        float f2;
        boolean bl;
        long l = System.nanoTime();
        this.accountListScrollTarget = RangesKt.coerceIn(this.accountListScrollTarget, 0.0f, f);
        if (f <= 0.0f) {
            this.accountListScroll = 0.0f;
            this.accountListScrollTarget = 0.0f;
            this.accountListScrollVelocity = 0.0f;
            this.accountListScrollUpdatedAtNanos = l;
            return;
        }
        if (this.accountListScrollDragging) {
            this.accountListScroll = this.accountListScrollTarget;
            this.accountListScrollVelocity = 0.0f;
            this.accountListScrollUpdatedAtNanos = l;
            return;
        }
        float f3 =
                this.accountListScrollUpdatedAtNanos == 0L
                        ? 0.016666668f
                        : RangesKt.coerceIn(
                                (float) (l - this.accountListScrollUpdatedAtNanos) / 1.0E9f,
                                0.0f,
                                0.05f);
        this.accountListScrollUpdatedAtNanos = l;
        if (f3 <= 0.0f) {
            return;
        }
        float f4 = RangesKt.coerceIn(this.accountListScroll, 0.0f, f);
        float f5 = this.accountListScrollTarget;
        float f6 = 14.285714f;
        float f7 = f6 * f3;
        float f8 = 1.0f / (1.0f + f7 + 0.48f * f7 * f7 + 0.235f * f7 * f7 * f7);
        float f9 = f4 - f5;
        float f10 = (this.accountListScrollVelocity + f6 * f9) * f3;
        this.accountListScrollVelocity = (this.accountListScrollVelocity - f6 * f10) * f8;
        float f11 = f5 + (f9 + f10) * f8;
        boolean bl2 = bl = f5 > f4 && f11 > f5 || f5 < f4 && f11 < f5;
        if (bl || Math.abs(f11 - f5) <= 0.01f && Math.abs(this.accountListScrollVelocity) <= 0.1f) {
            f11 = f5;
            this.accountListScrollVelocity = 0.0f;
        }
        if (!((f2 = RangesKt.coerceIn(f11, 0.0f, f)) == f11)) {
            this.accountListScrollVelocity = 0.0f;
        }
        this.accountListScroll = f2;
    }

    private final void drawAccountsControlIcons(
            float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.drawAccountsRightAlignedIcon(
                f, f2, f3, 587.0f, 625.0f, 212.0f, "c", f4, true, 15.5f, 3.0f);
        RainMainMenuScreen.drawAccountsRightAlignedIcon$default(
                this, f, f2, f3, 587.0f, 677.0f, 212.0f, "b", f5, false, 0.0f, 0.0f, 1792, null);
        this.drawAccountsMicrosoftLogo(f, f2, f3, f6);
        RainMainMenuScreen.drawAccountsRightAlignedIcon$default(
                this,
                f,
                f2,
                f3,
                587.0f,
                812.0f,
                212.0f,
                ACCOUNTS_FOURTH_BUTTON_ICON,
                f7,
                false,
                0.0f,
                0.0f,
                1792,
                null);
        RainMainMenuScreen.drawAccountsRightAlignedIcon$default(
                this,
                f,
                f2,
                f3,
                839.0f,
                542.0f,
                300.0f,
                ACCOUNTS_SEARCH_ICON,
                0.0f,
                false,
                0.0f,
                0.0f,
                1920,
                null);
        float f8 = 13.0f * f3;
        float f9 = 1155.0f + 152.0f * this.accountsActionSliderProgress + 20.0f + -1.5f;
        float f10 = 555.5f;
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE
                        .getICON2()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                ACCOUNTS_ACTION_SLIDER_ICON,
                f + f9 * f3,
                f2 + f10 * f3,
                f8,
                new Color(255, 255, 255, 64),
                0.0f,
                32,
                null);
    }

    private final void preloadAccountSkins() {
        Iterable iterable = AccountManager.INSTANCE.entries();
        boolean bl = false;
        for (Object t : iterable) {
            AccountManagerAccountEntry accountManagerAccountEntry = (AccountManagerAccountEntry) t;
            boolean bl2 = false;
            this.preloadAccountSkin(accountManagerAccountEntry.getName());
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void removed() {
        this.completePendingAccountActions();
        super.removed();
    }

    private final void updateExitSliderDrag(float f) {
        float f2 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f3 = ((float) this.width - 1920.0f * f2) * 0.5f;
        float f4 = f3 + 770.0f * f2;
        float f5 = 320.0f * f2;
        float f6 = f - this.exitSliderGrabOffset;
        this.exitSliderProgress = RangesKt.coerceIn((f6 - f4) / f5, 0.0f, 1.0f);
    }

    public static final /* synthetic */ void access$setSelectedBackgroundIndex$cp(int n) {
        selectedBackgroundIndex = n;
    }

    private final float centeredButtonIconOffsetX(String string) {
        String string2 = string;
        return Intrinsics.areEqual(string2, ACCOUNTS_ACTION_SLIDER_ICON)
                ? -1.5f
                : (Intrinsics.areEqual(string2, "y") ? -0.7f : 0.0f);
    }

    private final void drawAccountsRightAlignedIcon(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            String string,
            float f7,
            boolean bl,
            float f8,
            float f9) {
        float f10 = f8 * f3;
        MsdfFont msdfFont = bl ? FontRegistry.INSTANCE.getICON() : FontRegistry.INSTANCE.getICON2();
        float f11 = MsdfFont.getWidth$default(msdfFont, string, f10, 0.0f, 4, null);
        float f12 = f + (f4 + f6 - 15.0f + f9) * f3 - f11;
        float f13 = f2 + (f5 + (40.0f - f8) * 0.5f) * f3;
        MsdfFont.drawText$default(
                msdfFont.priority(ClientRenderPipeline.WINDOW_TEXT).smoothness(0.6f),
                string,
                f12,
                f13,
                f10,
                RainMainMenuScreen.accountsControlContentColor$default(this, f7, 0, 2, null),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private final boolean isAccountScrollThumbHovered(float f, float f2) {
        RainMainMenuScreenAccountListLayout rainMainMenuScreenAccountListLayout =
                this.accountListLayout();
        if (rainMainMenuScreenAccountListLayout.getMaxScroll() <= 0.0f) {
            return false;
        }
        float f3 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f4 = ((float) this.width - 1920.0f * f3) * 0.5f;
        float f5 = ((float) this.height - 1080.0f * f3) * 0.5f;
        float f6 =
                RangesKt.coerceIn(
                        this.accountListScroll / rainMainMenuScreenAccountListLayout.getMaxScroll(),
                        0.0f,
                        1.0f);
        float f7 = 601.0f + 67.0f * f6;
        float f8 = f4 + 1330.0f * f3;
        float f9 = f5 + f7 * f3;
        return f >= f8 && f <= f8 + 14.0f * f3 && f2 >= f9 && f2 <= f9 + 184.0f * f3;
    }

    private final void drawAccountMicrosoftLogo(
            float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = 13.0f * f3;
        float f8 = 0.5f * f3;
        float f9 = (f7 - f8) * 0.5f;
        float f10 = f + (f4 + 50.0f) * f3;
        float f11 = f2 + (f5 + 13.0f) * f3;
        int n = this.animatedAlpha(255.0f, f6);
        Color[] colorArray =
                new Color[] {
                    new Color(242, 80, 34, n),
                    new Color(127, 186, 0, n),
                    new Color(0, 164, 239, n),
                    new Color(255, 185, 0, n)
                };
        Color[] colorArray2 = colorArray;
        int n2 = colorArray2.length;
        for (int i = 0; i < n2; ++i) {
            int n3 = i % 2;
            int n4 = i / 2;
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(ClientRenderPipeline.WINDOW_TEXT)
                    .color(colorArray2[i])
                    .round(0.0f)
                    .draw(f10 + (float) n3 * (f9 + f8), f11 + (float) n4 * (f9 + f8), f9, f9);
        }
    }

    private final void drawGlassButton(
            float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = f + f4 * f3;
        float f10 = f2 + f5 * f3;
        this.drawGlassButtonAt(f9, f10, f6 * f3, f7 * f3, f3, f8);
    }

    private final void updateExitSliderAnimation() {
        if (!this.exitSliderAnimating) {
            return;
        }
        float f =
                RangesKt.coerceIn(
                        (float) (Util.getMeasuringTimeMs() - this.exitSliderAnimationStartedAt)
                                / this.exitSliderAnimationDurationMs,
                        0.0f,
                        1.0f);
        float f2 =
                this.exitSliderAnimationTarget > this.exitSliderAnimationFrom
                        ? Easings.INSTANCE.standardDecelerate(f)
                        : Easings.INSTANCE.emphasizedDecelerate(f);
        this.exitSliderProgress =
                this.exitSliderAnimationFrom
                        + (this.exitSliderAnimationTarget - this.exitSliderAnimationFrom) * f2;
        if (f < 1.0f) {
            return;
        }
        this.exitSliderProgress = this.exitSliderAnimationTarget;
        this.exitSliderAnimating = false;
        if (this.exitAfterSliderAnimation) {
            this.exitAfterSliderAnimation = false;
            this.client.scheduleStop();
        }
    }

    private static final void activateMicrosoftAccount$lambda$0$0(
            RainMainMenuScreen rainMainMenuScreen,
            AccountManagerAccountEntry accountManagerAccountEntry) {
        rainMainMenuScreen.selectedAccountName = accountManagerAccountEntry.getName();
        rainMainMenuScreen.microsoftLoginLabel = ACCOUNTS_THIRD_BUTTON_LABEL;
        rainMainMenuScreen.microsoftLoginInProgress = false;
    }

    private final void updateAccountsActionSliderDrag(float f) {
        float f2 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f3 = ((float) this.width - 1920.0f * f2) * 0.5f;
        float f4 = f3 + 1155.0f * f2;
        float f5 = 152.0f * f2;
        float f6 = f - this.accountsActionSliderGrabOffset;
        this.accountsActionSliderProgress = RangesKt.coerceIn((f6 - f4) / f5, 0.0f, 1.0f);
    }

    public static /* synthetic */ void drawAccountsLeftAlignedLabel$default(
            RainMainMenuScreen rainMainMenuScreen,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            String string,
            float f6,
            int n,
            int n2,
            Object object) {
        if ((n2 & 0x40) != 0) {
            f6 = 0.0f;
        }
        if ((n2 & 0x80) != 0) {
            n = 64;
        }
        rainMainMenuScreen.drawAccountsLeftAlignedLabel(f, f2, f3, f4, f5, string, f6, n);
    }

    private final void drawAccountHead(
            AccountManagerAccountEntry accountManagerAccountEntry,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7) {
        Object object;
        Object object2;
        String string = accountManagerAccountEntry.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String string2 = string;
        Map rain$skinMap = (Map) this.accountSkinEntries;
        Object object4 = string2;
        int n = 0;
        Object v = rain$skinMap.get(object4);
        if (v == null) {
            boolean bl = false;
            object2 =
                    new FriendManagerFriendEntry(
                            accountManagerAccountEntry.getName(),
                            accountManagerAccountEntry.getAddedAt(),
                            false,
                            4,
                            null);
            rain$skinMap.put(object4, object2);
            object = object2;
        } else {
            object = v;
        }
        FriendManagerFriendEntry friendManagerFriendEntry = (FriendManagerFriendEntry) object;
        Object object3 = PlayerSkinCache.INSTANCE.resolveTexture(friendManagerFriendEntry);
        AbstractTexture abstractTexture =
                this.client.getTextureManager().getTexture((Identifier) object3);
        Intrinsics.checkNotNullExpressionValue(abstractTexture, "getTexture(...)");
        object4 = abstractTexture;
        object2 = EntityUtils.getGlTextureView((AbstractTexture) object4).texture();
        GlTexture glTexture = object2 instanceof GlTexture ? (GlTexture) object2 : null;
        if (glTexture == null) {
            return;
        }
        n = glTexture.getGlId();
        float f8 = f3 + (f6 + 10.0f) * f5;
        float f9 = f4 + (f7 + 10.0f) * f5;
        float f10 = 30.0f * f5;
        float f11 = 9.0f * f5;
        Color color =
                new Color(255, 255, 255, this.animatedAlpha((float) 204 + (float) 51 * f, f2));
        this.drawAccountHeadPart(n, f8, f9, f10, f11, color, 8.0f, 8.0f, 16.0f, 16.0f);
        this.drawAccountHeadPart(n, f8, f9, f10, f11, color, 40.0f, 8.0f, 48.0f, 16.0f);
    }

    private static final void activateMicrosoftAccount$lambda$0$1(
            RainMainMenuScreen rainMainMenuScreen) {
        rainMainMenuScreen.microsoftLoginLabel = "Switch failed";
        rainMainMenuScreen.microsoftLoginInProgress = false;
    }

    private final boolean isDesignButtonHovered(
            float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f8 = ((float) this.width - 1920.0f * f7) * 0.5f;
        float f9 = ((float) this.height - 1080.0f * f7) * 0.5f;
        float f10 = f8 + f3 * f7;
        float f11 = f9 + f4 * f7;
        return f >= f10 && f <= f10 + f5 * f7 && f2 >= f11 && f2 <= f11 + f6 * f7;
    }

    private final void drawBottomActionIcons(float f, float f2, float f3, float f4, float f5) {
        float f6 = 7.0f * f3;
        Iterable iterable = this.bottomActionLayouts(f, f2, f3);
        boolean bl = false;
        int n = 0;
        for (Object t : iterable) {
            int n2;
            if ((n2 = n++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RainMainMenuScreenBottomActionLayout rainMainMenuScreenBottomActionLayout =
                    (RainMainMenuScreenBottomActionLayout) t;
            int n3 = n2;
            boolean bl2 = false;
            boolean bl3 =
                    f4 >= rainMainMenuScreenBottomActionLayout.getX() - f6
                            && f4
                                    <= rainMainMenuScreenBottomActionLayout.getX()
                                            + rainMainMenuScreenBottomActionLayout.getWidth()
                                            + f6
                            && f5 >= rainMainMenuScreenBottomActionLayout.getY() - f6
                            && f5
                                    <= rainMainMenuScreenBottomActionLayout.getY()
                                            + rainMainMenuScreenBottomActionLayout.getSize()
                                            + f6;
            Easings easings = Easings.INSTANCE;
            float f7 =
                    this.bottomActionHoverAnimations
                            .get(n3)
                            .animate(
                                    bl3 ? 1.0f : 0.0f,
                                    180.0f,
                                    new StandardDecelerateEasingAdapter(easings));
            int n4 = MathKt.roundToInt((float) 38 + (float) 26 * f7);
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getICON2().priority(ClientRenderPipeline.WINDOW_TEXT),
                    rainMainMenuScreenBottomActionLayout.getAction().getIcon(),
                    rainMainMenuScreenBottomActionLayout.getX(),
                    rainMainMenuScreenBottomActionLayout.getY(),
                    rainMainMenuScreenBottomActionLayout.getSize(),
                    new Color(255, 255, 255, n4),
                    0.0f,
                    0.6f,
                    0.0f,
                    0,
                    0.0f,
                    928,
                    null);
        }
    }

    private final void updateAccountsActionSliderAnimation() {
        if (!this.accountsActionSliderAnimating) {
            return;
        }
        float f =
                RangesKt.coerceIn(
                        (float)
                                        (Util.getMeasuringTimeMs()
                                                - this.accountsActionSliderAnimationStartedAt)
                                / 260.0f,
                        0.0f,
                        1.0f);
        this.accountsActionSliderProgress =
                this.accountsActionSliderAnimationFrom
                        * (1.0f - Easings.INSTANCE.emphasizedDecelerate(f));
        if (f >= 1.0f) {
            this.accountsActionSliderProgress = 0.0f;
            this.accountsActionSliderAnimating = false;
        }
    }

    private final void renderButtons(float f, float f2, boolean bl) {
        float f3 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f4 = ((float) this.width - 1920.0f * f3) * 0.5f;
        float f5 = ((float) this.height - 1080.0f * f3) * 0.5f;
        float f6 =
                RainMainMenuScreen.buttonHoverProgress$default(
                        this,
                        RainMainMenuScreenMainMenuButton.SINGLEPLAYER,
                        f,
                        f2,
                        f4,
                        f5,
                        f3,
                        712.0f,
                        532.0f,
                        240.0f,
                        61.0f,
                        false,
                        1024,
                        null);
        float f7 =
                RainMainMenuScreen.buttonHoverProgress$default(
                        this,
                        RainMainMenuScreenMainMenuButton.MULTIPLAYER,
                        f,
                        f2,
                        f4,
                        f5,
                        f3,
                        974.0f,
                        532.0f,
                        240.0f,
                        61.0f,
                        false,
                        1024,
                        null);
        float f8 =
                RainMainMenuScreen.buttonHoverProgress$default(
                        this,
                        RainMainMenuScreenMainMenuButton.MODS,
                        f,
                        f2,
                        f4,
                        f5,
                        f3,
                        712.0f,
                        609.0f,
                        240.0f,
                        61.0f,
                        false,
                        1024,
                        null);
        float f9 =
                RainMainMenuScreen.buttonHoverProgress$default(
                        this,
                        RainMainMenuScreenMainMenuButton.ACCOUNTS,
                        f,
                        f2,
                        f4,
                        f5,
                        f3,
                        712.0f,
                        692.0f,
                        502.0f,
                        60.0f,
                        false,
                        1024,
                        null);
        float f10 =
                RainMainMenuScreen.buttonHoverProgress$default(
                        this,
                        RainMainMenuScreenMainMenuButton.SETTINGS,
                        f,
                        f2,
                        f4,
                        f5,
                        f3,
                        974.0f,
                        609.0f,
                        240.0f,
                        61.0f,
                        false,
                        1024,
                        null);
        float f11 = 770.0f + 320.0f * this.exitSliderProgress;
        float f12 =
                this.buttonHoverProgress(
                        RainMainMenuScreenMainMenuButton.EXIT_ICON,
                        f,
                        f2,
                        f4,
                        f5,
                        f3,
                        f11,
                        976.0f,
                        60.0f,
                        60.0f,
                        this.exitSliderDragging
                                || this.exitSliderAnimating
                                        && this.exitSliderAnimationTarget == 1.0f);
        float f13 =
                RainMainMenuScreen.buttonHoverProgress$default(
                        this,
                        RainMainMenuScreenMainMenuButton.BACKGROUND,
                        f,
                        f2,
                        f4,
                        f5,
                        f3,
                        44.0f,
                        976.0f,
                        60.0f,
                        60.0f,
                        false,
                        1024,
                        null);
        float f14 =
                RainMainMenuScreen.buttonHoverProgress$default(
                        this,
                        RainMainMenuScreenMainMenuButton.VANILLA_MENU,
                        f,
                        f2,
                        f4,
                        f5,
                        f3,
                        120.0f,
                        976.0f,
                        60.0f,
                        60.0f,
                        false,
                        1024,
                        null);
        if (bl) {
            this.drawGlassButton(f4, f5, f3, 712.0f, 532.0f, 240.0f, 61.0f, f6);
            this.drawGlassButton(f4, f5, f3, 974.0f, 532.0f, 240.0f, 61.0f, f7);
            this.drawGlassButton(f4, f5, f3, 712.0f, 609.0f, 240.0f, 61.0f, f8);
            this.drawGlassButton(f4, f5, f3, 974.0f, 609.0f, 240.0f, 61.0f, f10);
            this.drawGlassButton(f4, f5, f3, 712.0f, 692.0f, 502.0f, 60.0f, f9);
        }
        this.drawGlassButton(f4, f5, f3, 770.0f, 976.0f, 380.0f, 60.0f, 0.0f);
        this.drawExitSliderProgress(f4, f5, f3);
        this.drawGlassButton(f4, f5, f3, f11, 976.0f, 60.0f, 60.0f, f12);
        this.drawGlassButton(f4, f5, f3, 44.0f, 976.0f, 60.0f, 60.0f, f13);
        this.drawGlassButton(f4, f5, f3, 120.0f, 976.0f, 60.0f, 60.0f, f14);
        if (bl) {
            this.drawButtonLabel(f4, f5, f3, 712.0f, 532.0f, 240.0f, 61.0f, "Singleplayer", f6);
            this.drawButtonLabel(f4, f5, f3, 974.0f, 532.0f, 240.0f, 61.0f, "Multiplayer", f7);
            this.drawButtonLabel(f4, f5, f3, 712.0f, 609.0f, 240.0f, 61.0f, "Mods", f8);
            this.drawButtonLabel(f4, f5, f3, 974.0f, 609.0f, 240.0f, 61.0f, "Settings", f10);
            this.drawButtonLabel(
                    f4, f5, f3, 712.0f, 692.0f, 502.0f, 60.0f, ACCOUNTS_HEADER_TITLE, f9);
            this.drawButtonIcon(f4, f5, f3, 712.0f, 532.0f, 240.0f, 61.0f, "6", f6);
            this.drawButtonIcon(f4, f5, f3, 974.0f, 532.0f, 240.0f, 61.0f, "0", f7);
            this.drawButtonIcon(f4, f5, f3, 712.0f, 609.0f, 240.0f, 61.0f, "7", f8);
            this.drawButtonIcon(
                    f4, f5, f3, 712.0f, 692.0f, 502.0f, 60.0f, ACCOUNTS_HEADER_ICON, f9);
            this.drawSettingsIcon(f4, f5, f3, f10);
        }
        this.drawCenteredButtonIcon(
                f4, f5, f3, f11, 976.0f, 60.0f, 60.0f, ACCOUNTS_ACTION_SLIDER_ICON, f12);
        this.drawVisualCategoryIcon(f4, f5, f3, f13);
        this.drawCenteredButtonIcon(f4, f5, f3, 120.0f, 976.0f, 60.0f, 60.0f, "y", f14);
        this.drawBottomActionIcons(f4, f5, f3, f, f2);
        this.drawExitSliderLabels(f4, f5, f3);
    }

    private final void drawAccountsNicknameIconDivider(float f, float f2, float f3) {
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(255, 255, 255, 38))
                .round(0.0f)
                .draw(f + 758.0f * f3, f2 + 637.0f * f3, 1.0f, 16.0f * f3);
    }

    public static /* synthetic */ boolean isAccountCardInsideClip$default(
            RainMainMenuScreen rainMainMenuScreen, float f, float f2, int n, Object object) {
        if ((n & 2) != 0) {
            f2 = 0.0f;
        }
        return rainMainMenuScreen.isAccountCardInsideClip(f, f2);
    }

    private static final void startMicrosoftLogin$lambda$0(RainMainMenuScreen rainMainMenuScreen) {
        try {
            MicrosoftAccountServiceLoginResult microsoftAccountServiceLoginResult =
                    MicrosoftAccountService.INSTANCE.login(
                            arg_0 ->
                                    RainMainMenuScreen.startMicrosoftLogin$lambda$0$0(
                                            rainMainMenuScreen, arg_0));
            SessionSwitcher.switchMicrosoft(
                            microsoftAccountServiceLoginResult.getName(),
                            microsoftAccountServiceLoginResult.getUuid(),
                            microsoftAccountServiceLoginResult.getAccessToken())
                    .join();
            rainMainMenuScreen.client.execute(
                    () ->
                            RainMainMenuScreen.startMicrosoftLogin$lambda$0$1(
                                    microsoftAccountServiceLoginResult, rainMainMenuScreen));
        } catch (Throwable throwable) {
            throwable.printStackTrace();
            rainMainMenuScreen.client.execute(
                    () -> RainMainMenuScreen.startMicrosoftLogin$lambda$0$2(rainMainMenuScreen));
        }
    }

    private final void drawGlassButtonAt(
            float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = 22.0f * f5;
        float f8 = (1.0f + 1.0f * f6) * f5;
        int n = MathKt.roundToInt((float) 31 + (float) 33 * f6);
        float f9 = 6.0f * f6 * f5;
        float f10 = 0.03f + 0.97f * f6;
        this.drawButtonShadow(f, f2, f3, f4, f7, f5);
        BlurredRectRenderer blurredRectRenderer =
                Renderers.INSTANCE.getBLURRED_RECT().priority(ClientRenderPipeline.WINDOW_RECT);
        Color color = BUTTON_GRADIENT_TOP;
        Intrinsics.checkNotNullExpressionValue(color, "BUTTON_GRADIENT_TOP");
        Color color2 = BUTTON_GRADIENT_TOP;
        Intrinsics.checkNotNullExpressionValue(color2, "BUTTON_GRADIENT_TOP");
        blurredRectRenderer
                .color(color, color2, BUTTON_GRADIENT_BOTTOM, BUTTON_GRADIENT_BOTTOM)
                .radialGradient()
                .round(f7)
                .mix(f10)
                .draw(f, f2, f3, f4);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(0, 0, 0, 0))
                .border(f8, new Color(255, 255, 255, n))
                .round(f7 + f9)
                .draw(f - f9, f2 - f9, f3 + f9 * 2.0f, f4 + f9 * 2.0f);
    }

    private final void drawButtonShadow(float f, float f2, float f3, float f4, float f5, float f6) {
        AdvancedRectRenderer advancedRectRenderer = Renderers.INSTANCE.getADVANCED_RECT();
        advancedRectRenderer.priority(ClientRenderPipeline.WINDOW_RECT);
        AdvancedRectRenderer.drawShadow$default(
                advancedRectRenderer,
                f,
                f2,
                f3,
                f4,
                f5,
                55.0f * f6,
                BUTTON_SHADOW_COLOR,
                0.0f,
                128,
                null);
    }

    public static final /* synthetic */ List access$getRANDOM_ACCOUNT_SUFFIXES$cp() {
        return RANDOM_ACCOUNT_SUFFIXES;
    }

    private final List<RainMainMenuScreenBottomActionLayout> bottomActionLayouts(
            float f, float f2, float f3) {
        int n;
        Collection<Object> collection;
        Collection object2;
        float f4 = 18.0f * f3;
        float f5 = 22.0f * f3;
        Iterable iterable = BOTTOM_ACTIONS;
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection$widths =
                new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        boolean bl2 = false;
        for (Object object2$deferredElement : iterable2) {
            RainMainMenuScreenBottomAction rainMainMenuScreenBottomAction =
                    (RainMainMenuScreenBottomAction) object2$deferredElement;
            collection = collection$widths;
            n = 0;
            collection.add(
                    Float.valueOf(
                            MsdfFont.getWidth$default(
                                    FontRegistry.INSTANCE.getICON2(),
                                    rainMainMenuScreenBottomAction.getIcon(),
                                    f4,
                                    0.0f,
                                    4,
                                    null)));
        }
        List list = (List) collection$widths;
        float f6 = CollectionsKt.sumOfFloat(list) + f5 * (float) (BOTTOM_ACTIONS.size() - 1);
        float f7 = 0.0f;
        f7 = f + 960.0f * f3 - f6 * 0.5f;
        float f8 = f2 + 934.0f * f3;
        Iterable iterable3 = BOTTOM_ACTIONS;
        bl2 = false;
        Iterable collection2 = iterable3;
        object2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable3, 10));
        boolean bl3 = false;
        n = 0;
        Iterator iterator2 = collection2.iterator();
        while (iterator2.hasNext()) {
            RainMainMenuScreenBottomActionLayout rainMainMenuScreenBottomActionLayout;
            int n2;
            Object t = iterator2.next();
            if ((n2 = n++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RainMainMenuScreenBottomAction rainMainMenuScreenBottomAction =
                    (RainMainMenuScreenBottomAction) t;
            int n3 = n2;
            collection = object2;
            boolean bl4 = false;
            RainMainMenuScreenBottomActionLayout rainMainMenuScreenBottomActionLayout2 =
                    rainMainMenuScreenBottomActionLayout =
                            new RainMainMenuScreenBottomActionLayout(
                                    rainMainMenuScreenBottomAction,
                                    f7,
                                    f8,
                                    ((Number) list.get(n3)).floatValue(),
                                    f4);
            boolean bl5 = false;
            f7 += ((Number) list.get(n3)).floatValue() + f5;
            collection.add(rainMainMenuScreenBottomActionLayout);
        }
        return (List) object2;
    }

    private final void drawCenteredButtonIcon(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            String string,
            float f8) {
        float f9 = this.normalizedButtonIconSize(string);
        float f10 = f9 * f3;
        float f11 = f + (f4 + f6 * 0.5f + this.centeredButtonIconOffsetX(string)) * f3;
        float f12 = f2 + (f5 + (f7 - f9) * 0.5f) * f3;
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE
                        .getICON2()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                string,
                f11,
                f12,
                f10,
                this.buttonContentColor(f8),
                0.0f,
                32,
                null);
    }

    private final void preloadAccountSkin(String string) {
        Object object;
        AccountManagerAccountEntry accountManagerAccountEntry =
                AccountManager.INSTANCE.find(string);
        if (accountManagerAccountEntry == null) {
            return;
        }
        AccountManagerAccountEntry accountManagerAccountEntry2 = accountManagerAccountEntry;
        Map map = this.accountSkinEntries;
        String string2 = accountManagerAccountEntry2.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
        String string3 = string2;
        boolean bl = false;
        Object v = map.get(string3);
        if (v == null) {
            boolean bl2 = false;
            FriendManagerFriendEntry friendManagerFriendEntry =
                    new FriendManagerFriendEntry(
                            accountManagerAccountEntry2.getName(),
                            accountManagerAccountEntry2.getAddedAt(),
                            false,
                            4,
                            null);
            map.put(string3, friendManagerFriendEntry);
            object = friendManagerFriendEntry;
        } else {
            object = v;
        }
        FriendManagerFriendEntry friendManagerFriendEntry = (FriendManagerFriendEntry) object;
        PlayerSkinCache.INSTANCE.requestSkin(friendManagerFriendEntry);
    }

    private static final void startMicrosoftLogin$lambda$0$1(
            MicrosoftAccountServiceLoginResult microsoftAccountServiceLoginResult,
            RainMainMenuScreen rainMainMenuScreen) {
        AccountManagerAddResult accountManagerAddResult =
                AccountManager.INSTANCE.addMicrosoft(
                        microsoftAccountServiceLoginResult.getName(),
                        microsoftAccountServiceLoginResult.getUuid());
        if (accountManagerAddResult == AccountManagerAddResult.SAVE_FAILED) {
            MicrosoftAccountService.INSTANCE.remove(microsoftAccountServiceLoginResult.getUuid());
            rainMainMenuScreen.microsoftLoginLabel = "Save failed";
        } else {
            rainMainMenuScreen.preloadAccountSkin(microsoftAccountServiceLoginResult.getName());
            rainMainMenuScreen.selectedAccountName = microsoftAccountServiceLoginResult.getName();
            rainMainMenuScreen.microsoftLoginLabel = ACCOUNTS_THIRD_BUTTON_LABEL;
            if (accountManagerAddResult == AccountManagerAddResult.ADDED
                    || accountManagerAddResult == AccountManagerAddResult.UPDATED) {
                rainMainMenuScreen
                        .client
                        .getSoundManager()
                        .play(
                                PositionedSoundInstance.ui(
                                        ClientSounds.INSTANCE.getMIC(), 1.0f, 1.0f));
            }
        }
        rainMainMenuScreen.microsoftLoginInProgress = false;
    }

    private final float nicknameFeedbackProgress() {
        if (this.nicknameFeedbackStartedAt == 0L) {
            return 0.0f;
        }
        float f =
                RangesKt.coerceIn(
                        (float) (Util.getMeasuringTimeMs() - this.nicknameFeedbackStartedAt)
                                / (float) 440L,
                        0.0f,
                        1.0f);
        if (f >= 1.0f) {
            this.nicknameFeedbackStartedAt = 0L;
        }
        return 1.0f - Easings.INSTANCE.standardDecelerate(f);
    }

    public static final /* synthetic */ HashMap access$getACCOUNT_SKIN_ENTRIES$cp() {
        return ACCOUNT_SKIN_ENTRIES;
    }

    private final void beginAccountsActionSliderDrag(float f) {
        float f2 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f3 = ((float) this.width - 1920.0f * f2) * 0.5f;
        float f4 = f3 + (1155.0f + 152.0f * this.accountsActionSliderProgress) * f2;
        this.accountsActionSliderDragging = true;
        this.accountsActionSliderAnimating = false;
        this.accountsActionSliderGrabOffset = f - f4;
    }

    private final boolean isAccountCardInsideClip(float f, float f2) {
        return f + 50.0f >= 590.0f - f2 && f <= 860.0f + f2;
    }

    private final void drawAccountsSidebarButton(
            float f, float f2, float f3, float f4, float f5, boolean bl, float f6, boolean bl2) {
        float f7;
        float f8 = 4.0f * f5 * f3;
        float f9 = f + 587.0f * f3 - f8;
        float f10 = f2 + f4 * f3 - f8;
        float f11 = 212.0f * f3 + f8 * 2.0f;
        float f12 = 40.0f * f3 + f8 * 2.0f;
        float f13 = 0.85f;
        float f14 = 10.0f * f3 + f8;
        float f15 = RangesKt.coerceAtLeast(f14 - f13, 0.0f);
        int n = bl ? 8 : 13;
        int n2 = MathKt.roundToInt((float) n + (float) (64 - n) * f5);
        if (f6 > 0.001f) {
            f7 = 2.5f * f6 * f3;
            Color color =
                    bl2
                            ? new Color(98, 214, 142, MathKt.roundToInt(56.0f * f6))
                            : new Color(255, 102, 102, MathKt.roundToInt(64.0f * f6));
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(ClientRenderPipeline.WINDOW_RECT)
                    .color(color)
                    .round(f14 + f7)
                    .draw(f9 - f7, f10 - f7, f11 + f7 * 2.0f, f12 + f7 * 2.0f);
        }
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(255, 255, 255, n2))
                .round(f14)
                .draw(f9, f10, f11, f12);
        f7 = f9 + f13;
        float f16 = f10 + f13;
        float f17 = f11 - f13 * 2.0f;
        float f18 = f12 - f13 * 2.0f;
        BlurredRectRenderer blurredRectRenderer =
                Renderers.INSTANCE.getBLURRED_RECT().priority(ClientRenderPipeline.WINDOW_RECT);
        Color color = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color, "BLACK");
        blurredRectRenderer.color(color).round(f15).mix(0.03f).draw(f7, f16, f17, f18);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.WINDOW_RECT)
                .color(new Color(192, 192, 192, 8))
                .round(f15)
                .draw(f7, f16, f17, f18);
        int n3 = bl ? 3 : 8;
        int n4 = MathKt.roundToInt((float) n3 + (float) (235 - n3) * f5);
        int n5 = bl ? MathKt.roundToInt(255.0f + -66.0f * f5) : 189;
        Renderers.INSTANCE.getADVANCED_RECT().priority(ClientRenderPipeline.WINDOW_RECT);
        Renderers.INSTANCE
                .getADVANCED_RECT()
                .type(RectType.BASIC)
                .color(
                        new Color(255, 255, 255, n4),
                        new Color(255, 255, 255, n4),
                        new Color(n5, n5, n5, n4),
                        new Color(n5, n5, n5, n4))
                .radialGradient()
                .round(f15)
                .draw(f7, f16, f17, f18);
        Renderers.INSTANCE.getADVANCED_RECT().pixelated(0.0f);
    }

    public static /* synthetic */ void drawAccountsSidebarButton$default(
            RainMainMenuScreen rainMainMenuScreen,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            boolean bl,
            float f6,
            boolean bl2,
            int n,
            Object object) {
        if ((n & 0x20) != 0) {
            bl = false;
        }
        if ((n & 0x40) != 0) {
            f6 = 0.0f;
        }
        if ((n & 0x80) != 0) {
            bl2 = false;
        }
        rainMainMenuScreen.drawAccountsSidebarButton(f, f2, f3, f4, f5, bl, f6, bl2);
    }

    public RainMainMenuScreen() {
        super(Text.literal("Rain Visuals"));
        Object object;
        Iterable iterable = RainMainMenuScreenMainMenuButton.getEntries();
        RainMainMenuScreen rainMainMenuScreen = this;
        boolean bl = false;
        LinkedHashMap linkedHashMap =
                new LinkedHashMap(
                        RangesKt.coerceAtLeast(
                                MapsKt.mapCapacity(
                                        CollectionsKt.collectionSizeOrDefault(iterable, 10)),
                                16));
        Iterable iterable2 = iterable;
        Map map = linkedHashMap;
        boolean bl2 = false;
        for (Object t : iterable2) {
            RainMainMenuScreenMainMenuButton rainMainMenuScreenMainMenuButton =
                    (RainMainMenuScreenMainMenuButton) ((Object) t);
            Object t2 = t;
            Map rain$buttonMap = map;
            boolean bl3 = false;
            AnimationUtil animationUtil = new AnimationUtil(0.0f, 1, null);
            rain$buttonMap.put(t2, animationUtil);
        }
        this.buttonHoverAnimations = map;
        int n = BOTTOM_ACTIONS.size();
        rainMainMenuScreen = this;
        ArrayList arrayList = new ArrayList(n);
        int n2 = 0;
        while (n2 < n) {
            int n3;
            int n4 = n3 = n2++;
            object = arrayList;
            bl2 = false;
            ((ArrayList) object).add(new AnimationUtil(0.0f, 1, null));
        }
        this.bottomActionHoverAnimations = arrayList;
        this.pageHeaderAnimation = new AnimationUtil(0.0f, 1, null);
        this.nicknameFocusAnimation = new AnimationUtil(0.0f, 1, null);
        this.searchFocusAnimation = new AnimationUtil(0.0f, 1, null);
        this.accountScrollBarAnimation = new AnimationUtil(0.0f, 1, null);
        this.accountEmptyStateAnimation = new AnimationUtil(0.0f, 1, null);
        this.allLabelYAnimation = new AnimationUtil(596.0f);
        this.allLineYAnimation = new AnimationUtil(602.0f);
        this.allCardsYAnimation = new AnimationUtil(623.0f);
        this.activePage = RainMainMenuScreenMainMenuPage.HOME;
        this.nicknameInput = "";
        this.searchInput = "";
        this.microsoftLoginLabel = ACCOUNTS_THIRD_BUTTON_LABEL;
        this.renderedAccountCards = CollectionsKt.emptyList();
        this.accountSkinEntries = ACCOUNT_SKIN_ENTRIES;
        this.accountCardAnimations = new HashMap();
        this.preloadAccountSkins();
    }

    private final float accountsControlTextY(float f) {
        return f + 13.0f + -2.0f;
    }

    private final void updateAccountScrollDrag(float f) {
        RainMainMenuScreenAccountListLayout rainMainMenuScreenAccountListLayout =
                this.accountListLayout();
        if (rainMainMenuScreenAccountListLayout.getMaxScroll() <= 0.0f) {
            this.accountListScroll = 0.0f;
            return;
        }
        float f2 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f3 = ((float) this.height - 1080.0f * f2) * 0.5f;
        float f4 = f3 + 601.0f * f2;
        float f5 = 67.0f * f2;
        float f6 = f - this.accountListScrollGrabOffset;
        float f7 = RangesKt.coerceIn((f6 - f4) / f5, 0.0f, 1.0f);
        this.accountListScrollTarget =
                this.accountListScroll = rainMainMenuScreenAccountListLayout.getMaxScroll() * f7;
        this.accountListScrollVelocity = 0.0f;
        this.accountListScrollUpdatedAtNanos = System.nanoTime();
        this.accountListLastInteractionAt = Util.getMeasuringTimeMs();
    }

    public static /* synthetic */ float buttonHoverProgress$default(
            RainMainMenuScreen rainMainMenuScreen,
            RainMainMenuScreenMainMenuButton rainMainMenuScreenMainMenuButton,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            boolean bl,
            int n,
            Object object) {
        if ((n & 0x400) != 0) {
            bl = false;
        }
        return rainMainMenuScreen.buttonHoverProgress(
                rainMainMenuScreenMainMenuButton, f, f2, f3, f4, f5, f6, f7, f8, f9, bl);
    }

    private final boolean handleAccountCardClick(float f, float f2) {
        for (RainMainMenuScreenRenderedAccountCard rainMainMenuScreenRenderedAccountCard :
                CollectionsKt.asReversed(this.renderedAccountCards)) {
            AccountManagerAccountEntry accountManagerAccountEntry;
            String string =
                    rainMainMenuScreenRenderedAccountCard.getAccountName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            RainMainMenuScreenAccountCardAnimationState
                    rainMainMenuScreenAccountCardAnimationState =
                            this.accountCardAnimations.get(string);
            if (this.accountsClearStartedAt != 0L) continue;
            RainMainMenuScreenAccountCardAnimationState
                    rainMainMenuScreenAccountCardAnimationState2 =
                            rainMainMenuScreenAccountCardAnimationState;
            if ((rainMainMenuScreenAccountCardAnimationState2 != null
                            ? rainMainMenuScreenAccountCardAnimationState2.getRemovalStartedAt()
                            : 0L)
                    != 0L) continue;
            float f3 = rainMainMenuScreenRenderedAccountCard.getDesignX() + 201.0f + 7.0f;
            float f4 = rainMainMenuScreenRenderedAccountCard.getDesignX() + 165.0f + 8.0f;
            float f5 = rainMainMenuScreenRenderedAccountCard.getDesignY() + 18.0f + 7.0f;
            float f6 = rainMainMenuScreenRenderedAccountCard.getDesignY() + 17.0f + 8.0f;
            float f7 = 12.0f;
            if (this.isDesignButtonHovered(f, f2, f3 - f7, f5 - f7, 24.0f, 24.0f)) {
                long l = Util.getMeasuringTimeMs();
                RainMainMenuScreenAccountCardAnimationState
                        rainMainMenuScreenAccountCardAnimationState3 =
                                rainMainMenuScreenAccountCardAnimationState;
                if (rainMainMenuScreenAccountCardAnimationState3 == null) {
                    RainMainMenuScreenAccountCardAnimationState
                            rainMainMenuScreenAccountCardAnimationState4;
                    RainMainMenuScreenAccountCardAnimationState
                            rainMainMenuScreenAccountCardAnimationState5 =
                                    rainMainMenuScreenAccountCardAnimationState4 =
                                            new RainMainMenuScreenAccountCardAnimationState(
                                                    rainMainMenuScreenRenderedAccountCard
                                                            .getDesignX(),
                                                    rainMainMenuScreenRenderedAccountCard
                                                            .getDesignY(),
                                                    l - 220L);
                    boolean bl = false;
                    Map map = this.accountCardAnimations;
                    String string2 =
                            rainMainMenuScreenRenderedAccountCard
                                    .getAccountName()
                                    .toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
                    map.put(string2, rainMainMenuScreenAccountCardAnimationState5);
                    rainMainMenuScreenAccountCardAnimationState3 =
                            rainMainMenuScreenAccountCardAnimationState4;
                }
                RainMainMenuScreenAccountCardAnimationState
                        rainMainMenuScreenAccountCardAnimationState6 =
                                rainMainMenuScreenAccountCardAnimationState3;
                rainMainMenuScreenAccountCardAnimationState6.setRemovalStartedAt(l);
                return true;
            }
            if (this.isDesignButtonHovered(f, f2, f4 - f7, f6 - f7, 24.0f, 24.0f)) {
                if (AccountManager.INSTANCE.toggleFavourite(
                        rainMainMenuScreenRenderedAccountCard.getAccountName())) {
                    RainMainMenuScreenAccountCardAnimationState
                            rainMainMenuScreenAccountCardAnimationState7 =
                                    rainMainMenuScreenAccountCardAnimationState;
                    if (rainMainMenuScreenAccountCardAnimationState7 != null) {
                        rainMainMenuScreenAccountCardAnimationState7.setFavouritePopStartedAt(
                                Util.getMeasuringTimeMs());
                    }
                }
                return true;
            }
            if (!this.isDesignButtonHovered(
                    f,
                    f2,
                    rainMainMenuScreenRenderedAccountCard.getDesignX(),
                    rainMainMenuScreenRenderedAccountCard.getDesignY(),
                    233.0f,
                    50.0f)) continue;
            AccountManagerAccountEntry accountManagerAccountEntry2 =
                    accountManagerAccountEntry =
                            AccountManager.INSTANCE.find(
                                    rainMainMenuScreenRenderedAccountCard.getAccountName());
            if ((accountManagerAccountEntry2 != null ? accountManagerAccountEntry2.getType() : null)
                    == AccountManagerAccountType.MICROSOFT) {
                this.activateMicrosoftAccount(accountManagerAccountEntry);
            } else {
                SessionSwitcher.switchOffline(
                        rainMainMenuScreenRenderedAccountCard.getAccountName());
                this.selectedAccountName = rainMainMenuScreenRenderedAccountCard.getAccountName();
            }
            return true;
        }
        return false;
    }

    private final void drawAccountsSidebarHeader(float f, float f2, float f3) {
        float f4 = f + 693.0f * f3;
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE
                        .getGS_SEMI()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                ACCOUNTS_SIDEBAR_HEADER,
                f4,
                f2 + 542.0f * f3,
                14.0f * f3,
                new Color(255, 255, 255, 128),
                0.0f,
                32,
                null);
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE
                        .getGS_REGULAR()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                ACCOUNTS_SIDEBAR_DESCRIPTION_FIRST,
                f4,
                f2 + 562.0f * f3,
                11.0f * f3,
                new Color(255, 255, 255, 64),
                0.0f,
                32,
                null);
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE
                        .getGS_REGULAR()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                ACCOUNTS_SIDEBAR_DESCRIPTION_SECOND,
                f4,
                f2 + 575.0f * f3,
                11.0f * f3,
                new Color(255, 255, 255, 64),
                0.0f,
                32,
                null);
    }

    private final void drawCenteredButtonLabel(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            String string,
            float f8) {
        float f9 = 16.0f * f3;
        float f10 = f + (f4 + f6 * 0.5f) * f3;
        float f11 = f2 + (f5 + (f7 - 16.0f) * 0.46f) * f3;
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE
                        .getGS_MEDIUM()
                        .priority(ClientRenderPipeline.WINDOW_TEXT)
                        .smoothness(0.6f),
                string,
                f10,
                f11,
                f9,
                this.buttonContentColor(f8),
                0.0f,
                32,
                null);
    }

    private final void renderWelcome(float f) {
        float f2 = Math.min((float) this.width / 1920.0f, (float) this.height / 1080.0f);
        float f3 = ((float) this.width - 1920.0f * f2) * 0.5f;
        float f4 = ((float) this.height - 1080.0f * f2) * 0.5f;
        long l = Util.getMeasuringTimeMs() - this.welcomeAnimationStartedAt;
        float f5 = this.entranceProgress(l, 120L);
        float f6 = this.entranceProgress(l, 220L);
        float f7 = 16.0f * f2;
        float f8 = f4 + 487.0f * f2;
        String string = ProfileBridge.getUsername();
        float f9 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), WELCOME_PREFIX, f7, 0.0f, 4, null);
        MsdfFont msdfFont = FontRegistry.INSTANCE.getGS_MEDIUM();
        Intrinsics.checkNotNull(string);
        float f10 = MsdfFont.getWidth$default(msdfFont, string, f7, 0.0f, 4, null);
        float f11 = f3 + 960.0f * f2 - (f9 + f10) * 0.5f;
        float f12 = 1.0f - f;
        float f13 = -7.0f * f * f2;
        float f14 = 7.0f * (1.0f - f) * f2;
        if (f12 > 0.001f) {
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.WINDOW_TEXT),
                    WELCOME_PREFIX,
                    f11,
                    f8 + 9.0f * f2 * (1.0f - f5) + f13,
                    f7,
                    new Color(255, 255, 255, MathKt.roundToInt((float) 64 * f5 * f12)),
                    0.0f,
                    0.6f,
                    0.0f,
                    0,
                    0.0f,
                    928,
                    null);
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.WINDOW_TEXT),
                    string,
                    f11 + f9,
                    f8 + 9.0f * f2 * (1.0f - f6) + f13,
                    f7,
                    new Color(255, 255, 255, MathKt.roundToInt((float) 191 * f6 * f12)),
                    0.0f,
                    0.6f,
                    0.0f,
                    0,
                    0.0f,
                    928,
                    null);
        }
        if (f > 0.001f) {
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE
                            .getGS_MEDIUM()
                            .priority(ClientRenderPipeline.WINDOW_TEXT)
                            .smoothness(0.6f),
                    ACCOUNTS_HEADER_TITLE,
                    f3 + 960.0f * f2,
                    f8 + f14,
                    f7,
                    new Color(255, 255, 255, MathKt.roundToInt((float) 191 * f)),
                    0.0f,
                    32,
                    null);
        }
    }

    @Override
    public void render(@NotNull DrawContext drawContext, int n, int n2, float f) {
        Intrinsics.checkNotNullParameter(drawContext, "context");
        ClientRenderDispatcher.INSTANCE.ensureLoaded();
        this.updateExitSliderAnimation();
        this.updateAccountsActionSliderAnimation();
        this.updatePendingAccountActions();
        Easings easings = Easings.INSTANCE;
        float f2 =
                this.pageHeaderAnimation.animate(
                        this.activePage == RainMainMenuScreenMainMenuPage.ACCOUNTS ? 1.0f : 0.0f,
                        320.0f,
                        new StandardDecelerateEasingAdapter(easings));
        this.renderBackground();
        this.renderBranding();
        this.renderWelcomeIcon(f2);
        this.renderWelcome(f2);
        this.renderButtons(n, n2, this.activePage == RainMainMenuScreenMainMenuPage.HOME);
        if (this.activePage == RainMainMenuScreenMainMenuPage.ACCOUNTS) {
            this.renderAccountsPanel(n, n2);
        }
    }

    public static final /* synthetic */ List access$getRANDOM_ACCOUNT_PREFIXES$cp() {
        return RANDOM_ACCOUNT_PREFIXES;
    }
}
