package ru.method.linkenvisuals.punchy.client.config;

import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.debug.PunchyDebug;
import ru.method.linkenvisuals.punchy.client.tuning.MixThePacksScreen;
import ru.method.linkenvisuals.punchy.client.tuning.TuningWorkbenchScreen;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.platform.Services;

public final class PunchyConfigScreen extends Screen {
  private static final int CONTENT_WIDTH = 320;
  private static final int SIDEBAR_WIDTH = 120;
  private static final int SIDEBAR_GAP = 16;
  private static final int MAIN_PANEL_GAP = 12;
  private static final int PROFILE_PANEL_WIDTH = 220;
  private static final int ROW_HEIGHT = 20;
  private static final int ROW_SPACING = 6;
  private static final int RESET_GAP = 10;
  private static final int RESET_WIDTH = 44;
  private static final int BLACKLIST_MODAL_ROW_HEIGHT = 22;
  private static final int BLACKLIST_MODAL_FILTER_ROWS = 2;
  private static final String BLACKLIST_BULK_ENABLE_KEY = "__bulk_enable__";
  private static final String BLACKLIST_BULK_DUAL_KEY = "__bulk_dual__";
  private final Screen parent;
  private final PunchyConfig.Data data;
  private PunchyConfigScreen.Tab tab = PunchyConfigScreen.Tab.SUPPORT;
  private TextFieldWidget blacklistInput;
  private String blacklistDraft = "";
  private int dividerX;
  private int dividerTop;
  private int dividerBottom;
  private List<OrderedText> blacklistHelpLines;
  private int blacklistHelpX;
  private int blacklistHelpY;
  private int blacklistHelpWidth;
  private int blacklistHelpHeight;
  private final List<ButtonWidget> blacklistEntryButtons = new ArrayList<>();
  private final List<ButtonWidget> blacklistDualButtons = new ArrayList<>();
  private final List<ButtonWidget> blacklistRemoveButtons = new ArrayList<>();
  private int blacklistScrollOffset;
  private int blacklistListStartY;
  private int blacklistViewportHeight;
  private int blacklistEntryHeight;
  private int blacklistScrollbarReserve;
  private final List<ClickableWidget> animationWidgets = new ArrayList<>();
  private final List<Integer> animationWidgetBaseY = new ArrayList<>();
  private int animationScrollOffset;
  private int animationListStartY;
  private int animationViewportHeight;
  private int animationEntryHeight;
  private int animationRowCount;
  private boolean draggingBlacklistScrollbar;
  private boolean draggingAnimationScrollbar;
  private boolean draggingBlacklistModalScrollbar;
  private boolean draggingBlacklistNamespaceScrollbar;
  private boolean blacklistModalOpen;
  private TextFieldWidget blacklistSearchInput;
  private String blacklistSearchDraft = "";
  private int blacklistModalLeft;
  private int blacklistModalTop;
  private int blacklistModalRight;
  private int blacklistModalBottom;
  private int blacklistListLeft;
  private int blacklistListRight;
  private int blacklistListTop;
  private int blacklistListBottom;
  private int blacklistCloseButtonLeft;
  private int blacklistCloseButtonTop;
  private int blacklistCloseButtonRight;
  private int blacklistCloseButtonBottom;
  private int blacklistResetButtonLeft;
  private int blacklistResetButtonTop;
  private int blacklistResetButtonRight;
  private int blacklistResetButtonBottom;
  private int blacklistDoneButtonLeft;
  private int blacklistDoneButtonTop;
  private int blacklistDoneButtonRight;
  private int blacklistDoneButtonBottom;
  private int blacklistModalScrollOffset;
  private int blacklistModalMaxScroll;
  private int blacklistNamespaceScrollOffset;
  private int blacklistNamespaceMaxScroll;
  private int blacklistNamespaceAreaLeft;
  private int blacklistNamespaceAreaRight;
  private int blacklistNamespaceAreaTop;
  private int blacklistNamespaceAreaBottom;
  private final List<PunchyConfigScreen.BlacklistCatalogEntry> blacklistCatalogEntries = new ArrayList<>();
  private final List<PunchyConfigScreen.BlacklistCatalogEntry> blacklistFilteredEntries = new ArrayList<>();
  private final List<PunchyConfigScreen.BlacklistModFilter> blacklistModFilters = new ArrayList<>();
  private String blacklistSelectedNamespace = "";
  private final List<PunchyConfigScreen.BlacklistHitbox> blacklistNamespaceHitboxes = new ArrayList<>();
  private final List<PunchyConfigScreen.BlacklistHitbox> blacklistEnableHitboxes = new ArrayList<>();
  private final List<PunchyConfigScreen.BlacklistHitbox> blacklistDualHitboxes = new ArrayList<>();
  private final List<ButtonWidget> profileRowButtons = new ArrayList<>();
  private List<String> profiles = List.of();
  private TextFieldWidget profileNameInput;
  private ButtonWidget profileSaveButton;
  private ButtonWidget profileLoadButton;
  private ButtonWidget profileDeleteButton;
  private ButtonWidget profileOpenFolderButton;
  private ButtonWidget supportDonateButton;
  private int selectedProfile = -1;
  private String activeProfileName = null;
  private int profileListScroll = 0;
  private int profilePanelX = 0;
  private int profilePanelY = 0;
  private int profileListX = 0;
  private int profileListY = 0;
  private int profileListW = 0;
  private int profileListH = 0;
  private int mainPanelLeft = 0;
  private int mainPanelTop = 0;
  private int mainPanelRight = 0;
  private int mainPanelBottom = 0;
  private int leftPanelLeft = 0;
  private int leftPanelTop = 0;
  private int leftPanelRight = 0;
  private int leftPanelBottom = 0;
  private int centerPanelLeft = 0;
  private int centerPanelTop = 0;
  private int centerPanelRight = 0;
  private int centerPanelBottom = 0;
  private int rightPanelLeft = 0;
  private int rightPanelTop = 0;
  private int rightPanelRight = 0;
  private int rightPanelBottom = 0;
  private int contentPanelWidth = 320;
  private int profilePanelWidth = 220;
  private Integer previousGuiScaleValue;
  private boolean forcedGuiScale;

  public PunchyConfigScreen(Screen parent) {
    super(Text.translatable("ru.method.linkenvisuals.punchy.config.title"));
    this.parent = parent;
    this.data = PunchyConfig.snapshot();
  }

  public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
    if (this.blacklistModalOpen && keyCode == 256) {
      this.closeBlacklistModal();
      return true;
    } else {
      return super.keyPressed(keyCode, scanCode, modifiers);
    }
  }

  protected void init() {
    this.applySmallScreenGuiScaleOverride();
    this.syncGuiScaleOverrideDimensions();
    this.rebuild();
  }

  private void rebuild() {
    this.clearChildren();
    this.blacklistInput = null;
    this.blacklistHelpLines = null;
    this.blacklistHelpHeight = 0;
    this.blacklistEntryButtons.clear();
    this.blacklistDualButtons.clear();
    this.blacklistRemoveButtons.clear();
    this.blacklistScrollOffset = 0;
    this.blacklistListStartY = 0;
    this.blacklistViewportHeight = 0;
    this.blacklistEntryHeight = 26;
    this.blacklistScrollbarReserve = 0;
    this.animationWidgets.clear();
    this.animationWidgetBaseY.clear();
    this.animationScrollOffset = 0;
    this.animationListStartY = 0;
    this.animationViewportHeight = 0;
    this.animationEntryHeight = 26;
    this.animationRowCount = 0;
    this.blacklistSearchInput = null;
    this.blacklistNamespaceHitboxes.clear();
    this.blacklistEnableHitboxes.clear();
    this.blacklistDualHitboxes.clear();
    this.blacklistModalMaxScroll = 0;
    this.blacklistNamespaceScrollOffset = 0;
    this.blacklistNamespaceMaxScroll = 0;
    this.profileRowButtons.clear();
    this.profileNameInput = null;
    this.profileSaveButton = null;
    this.profileLoadButton = null;
    this.profileDeleteButton = null;
    this.profileOpenFolderButton = null;
    this.supportDonateButton = null;
    this.profileListScroll = 0;
    if (this.tab == PunchyConfigScreen.Tab.BLACKLIST) {
      this.tab = PunchyConfigScreen.Tab.SUPPORT;
    }

    int tabHeight = 20;
    int tabSpacing = 6;
    int extraSidebarRows = 2;
    PunchyConfigScreen.Tab[] tabs = PunchyConfigScreen.Tab.values();
    int tabsHeight = (tabs.length + extraSidebarRows) * (tabHeight + tabSpacing) - tabSpacing;
    int baseLayoutWidth = Math.min(800, Math.max(680, this.width - 48));
    int layoutWidth = Math.max(520, (int)Math.round(baseLayoutWidth * 0.65));
    layoutWidth = Math.min(layoutWidth, Math.max(520, this.width - 16));
    this.profilePanelWidth = Math.max(170, (int)Math.round(143.0));
    this.contentPanelWidth = Math.max(170, layoutWidth - 120 - 16 - 12 - this.profilePanelWidth);
    int layoutX = Math.max(8, (this.width - layoutWidth) / 2);
    int availableHeight = Math.max(320, this.height - 24);
    int baseMenuHeight = Math.min(320, availableHeight);
    int menuHeight = Math.max(190, (int)Math.round(baseMenuHeight * 0.6));
    menuHeight += extraSidebarRows * (tabHeight + tabSpacing);
    menuHeight = Math.min(menuHeight, availableHeight);
    int menuTop = Math.max(8, (this.height - menuHeight) / 2);
    int menuBottom = menuTop + menuHeight;
    int tabX = layoutX;
    int tabY = menuTop + 8;

    for (int i = 0; i < tabs.length; i++) {
      PunchyConfigScreen.Tab current = tabs[i];
      int visualRow = i >= 2 ? i + extraSidebarRows : i;
      ButtonWidget tabButton;
      if (current == PunchyConfigScreen.Tab.BLACKLIST) {
        tabButton = ButtonWidget.builder(Text.translatable(current.labelKey), button -> this.openBlacklistModal())
          .position(tabX, tabY + visualRow * (tabHeight + tabSpacing))
          .size(120, tabHeight)
          .build();
        tabButton.active = !this.blacklistModalOpen;
      } else {
        tabButton = ButtonWidget.builder(Text.translatable(current.labelKey), button -> {
          this.tab = current;
          this.rebuild();
        }).position(tabX, tabY + visualRow * (tabHeight + tabSpacing)).size(120, tabHeight).build();
        tabButton.active = this.tab != current;
      }

      this.addDrawableChild(tabButton);
    }

    int handEditorY = tabY + 2 * (tabHeight + tabSpacing);
    ButtonWidget handEditorShortcut = (ButtonWidget)this.addDrawableChild(ButtonWidget.builder(Text.literal("Hand Editor"), button -> {
      if (this.client != null) {
        this.client.setScreen(new TuningWorkbenchScreen(this));
      }
    }).position(tabX, handEditorY).size(120, tabHeight).build());
    handEditorShortcut.active = !this.blacklistModalOpen;
    int mixPacksY = tabY + 3 * (tabHeight + tabSpacing);
    ButtonWidget mixPacksShortcut = (ButtonWidget)this.addDrawableChild(ButtonWidget.builder(Text.literal("Mix Packs"), button -> {
      if (this.client != null) {
        this.client.setScreen(new MixThePacksScreen(this));
      }
    }).position(tabX, mixPacksY).size(120, tabHeight).build());
    mixPacksShortcut.active = !this.blacklistModalOpen;
    int startX = layoutX + 120 + 16;
    int profileX = startX + this.contentPanelWidth + 12;
    int row = 0;
    int optionWidth = this.contentPanelWidth - 44 - 10;
    this.dividerX = startX - 8;
    if ((this.dividerX & 1) == 1) {
      this.dividerX--;
    }

    this.dividerTop = tabY - 4;
    this.dividerBottom = tabY + tabsHeight + 4;
    if (this.tab == PunchyConfigScreen.Tab.SUPPORT) {
      row = this.addLinkButton(row, startX, tabY, this.contentPanelWidth, "ru.method.linkenvisuals.punchy.config.support.donate", "https://ko-fi.com/modinpunchy");
      row = this.addLinkButton(row, startX, tabY, this.contentPanelWidth, "ru.method.linkenvisuals.punchy.config.support.discord", "https://discord.gg/CXttaCyGCN");
      row = this.addLinkButton(row, startX, tabY, this.contentPanelWidth, "ru.method.linkenvisuals.punchy.config.support.wiki", "https://github.com/punchy-mod/punchy-wiki/wiki");
      row = this.addLinkButton(row, startX, tabY, this.contentPanelWidth, "ru.method.linkenvisuals.punchy.config.support.bug_report", "https://discord.gg/CXttaCyGCN");
    } else if (this.tab == PunchyConfigScreen.Tab.BLACKLIST) {
      int addWidth = 50;
      int inputWidth = this.contentPanelWidth - addWidth - 10;
      String helpText = Text.translatable("ru.method.linkenvisuals.punchy.config.blacklist.examples").getString();
      this.blacklistHelpX = startX;
      this.blacklistHelpY = tabY + this.rowOffset(row);
      this.blacklistHelpWidth = this.contentPanelWidth;
      float helpScale = 1.0F;
      int helpLineHeight = (int)Math.ceil(9.0F * helpScale);
      int maxChars = Math.max(10, (int)(this.blacklistHelpWidth / (this.textRenderer.getWidth("abcdefghijklmnopqrstuvwxyz") / 26.0F)));
      this.blacklistHelpLines = splitHelpText(helpText, maxChars);
      this.blacklistHelpHeight = this.blacklistHelpLines.size() * helpLineHeight + 4;
      int baseY = tabY + this.blacklistHelpHeight;
      this.blacklistInput = new TextFieldWidget(
        this.textRenderer, startX, baseY + this.rowOffset(row), inputWidth, 20, Text.translatable("ru.method.linkenvisuals.punchy.config.blacklist.input")
      );
      this.blacklistInput.setText(this.blacklistDraft);
      this.addDrawableChild(this.blacklistInput);
      this.addDrawableChild(
        ButtonWidget.builder(Text.translatable("ru.method.linkenvisuals.punchy.config.blacklist.add"), button -> this.handleAddBlacklist())
          .position(startX + inputWidth + 10, baseY + this.rowOffset(row))
          .size(addWidth, 20)
          .build()
      );
      row++;
      if (this.data.itemBlacklist != null) {
        int visibleRows = this.data.itemBlacklist.size() >= 5 ? 4 : 5;
        this.blacklistScrollbarReserve = this.data.itemBlacklist.size() >= 5 ? 7 : 0;
        this.blacklistListStartY = baseY + this.rowOffset(row);
        this.blacklistViewportHeight = visibleRows * this.blacklistEntryHeight - 6;

        for (String entry : this.data.itemBlacklist) {
          if (entry != null && !entry.isBlank()) {
            int dualWidth = 66;
            int removeWidth = 20;
            int labelWidth = this.contentPanelWidth - dualWidth - removeWidth - 20 - this.blacklistScrollbarReserve;
            ButtonWidget labelButton = ButtonWidget.builder(Text.literal(entry), b -> {})
              .position(startX, this.blacklistListStartY + this.blacklistEntryButtons.size() * this.blacklistEntryHeight)
              .size(labelWidth, 20)
              .build();
            labelButton.active = false;
            this.addDrawableChild(labelButton);
            ButtonWidget dualButton = ButtonWidget.builder(this.blacklistDualLabel(this.isBlacklistDualHanded(entry)), button -> {
                this.setBlacklistDualHanded(entry, !this.isBlacklistDualHanded(entry));
                this.rebuild();
              })
              .position(startX + labelWidth + 10, this.blacklistListStartY + this.blacklistDualButtons.size() * this.blacklistEntryHeight)
              .size(dualWidth, 20)
              .build();
            this.addDrawableChild(dualButton);
            ButtonWidget removeButton = ButtonWidget.builder(Text.literal("X"), button -> {
                this.data.itemBlacklist.remove(entry);
                if (this.data.blacklistApplyDualHanded != null) {
                  this.data.blacklistApplyDualHanded.remove(entry);
                }

                this.rebuild();
              })
              .position(
                startX + labelWidth + 10 + dualWidth + 10, this.blacklistListStartY + this.blacklistRemoveButtons.size() * this.blacklistEntryHeight
              )
              .size(removeWidth, 20)
              .build();
            this.addDrawableChild(removeButton);
            this.blacklistEntryButtons.add(labelButton);
            this.blacklistDualButtons.add(dualButton);
            this.blacklistRemoveButtons.add(removeButton);
            row++;
          }
        }

        this.updateBlacklistScroll();
      }
    } else if (this.tab == PunchyConfigScreen.Tab.RENDERING) {
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.render_armor_arms_fp",
        () -> this.data.renderArmorArmsFP,
        value -> this.data.renderArmorArmsFP = value,
        false
      );
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_enhanced_fire_arm_effects",
        () -> !this.data.disableEnhancedFireArmEffects,
        value -> this.data.disableEnhancedFireArmEffects = !value,
        true
      );
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_blur_glow_at_dark",
        () -> this.data.enableBlurGlowAtDark,
        value -> this.data.enableBlurGlowAtDark = value,
        true
      );
    } else if (this.tab == PunchyConfigScreen.Tab.ANIMATION) {
      int buttonHeight = 24;
      int doneY = menuBottom - (buttonHeight + 8);
      this.animationListStartY = tabY;
      int maxVisibleRows = 7;
      this.animationViewportHeight = Math.min(Math.max(0, doneY - 12 - this.animationListStartY), maxVisibleRows * this.animationEntryHeight - 6);
      int var57 = this.addToggleWithResetScrollable(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_particles",
        () -> this.data.enableParticles,
        value -> this.data.enableParticles = value,
        true
      );
      int var58 = this.addToggleWithResetScrollable(
        var57,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_model_parts_glow",
        () -> this.data.enableModelPartsGlow,
        value -> this.data.enableModelPartsGlow = value,
        true
      );
      PunchyConfigScreen.AnimationSpeedSlider slider = new PunchyConfigScreen.AnimationSpeedSlider(
        startX, tabY + this.rowOffset(var58++), optionWidth, 20, this.data
      );
      this.registerAnimationWidget(slider, slider.getY());
      this.registerAnimationWidget(ButtonWidget.builder(Text.translatable("ru.method.linkenvisuals.punchy.config.reset.option"), button -> {
        this.data.animationSpeed = 5.5F;
        slider.setSpeed(this.data.animationSpeed);
        PunchyAnimationManager.setAnimationSpeed(this.data.animationSpeed);
      }).position(startX + optionWidth + 10, tabY + this.rowOffset(var58 - 1)).size(44, 20).build(), tabY + this.rowOffset(var58 - 1));
      int var60 = this.addToggleWithResetScrollable(
        var58,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_boat_fp_animations",
        () -> !this.data.disableBoatFirstPersonAnimations,
        value -> this.data.disableBoatFirstPersonAnimations = !value,
        true
      );
      int var61 = this.addToggleWithResetScrollable(
        var60,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_custom_walk",
        () -> this.data.enableCustomWalk,
        value -> this.data.enableCustomWalk = value,
        true
      );
      int var62 = this.addToggleWithResetScrollable(
        var61,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_sprint_arm_swing",
        () -> this.data.enableSprintArmSwing,
        value -> this.data.enableSprintArmSwing = value,
        true
      );
      int var63 = this.addToggleWithResetScrollable(
        var62,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_fall_arm_animation",
        () -> this.data.enableFallArmAnimation,
        value -> this.data.enableFallArmAnimation = value,
        true
      );
      PunchyConfigScreen.SprintArmSwingIntensitySlider sprintSlider = new PunchyConfigScreen.SprintArmSwingIntensitySlider(
        startX, tabY + this.rowOffset(var63++), optionWidth, 20, this.data
      );
      this.registerAnimationWidget(sprintSlider, sprintSlider.getY());
      this.registerAnimationWidget(ButtonWidget.builder(Text.translatable("ru.method.linkenvisuals.punchy.config.reset.option"), button -> {
        this.data.sprintArmSwingIntensity = 1.0F;
        sprintSlider.setIntensity(this.data.sprintArmSwingIntensity);
      }).position(startX + optionWidth + 10, tabY + this.rowOffset(var63 - 1)).size(44, 20).build(), tabY + this.rowOffset(var63 - 1));
      PunchyConfigScreen.SprintArmSwingSpeedSlider sprintSpeedSlider = new PunchyConfigScreen.SprintArmSwingSpeedSlider(
        startX, tabY + this.rowOffset(var63++), optionWidth, 20, this.data
      );
      this.registerAnimationWidget(sprintSpeedSlider, sprintSpeedSlider.getY());
      this.registerAnimationWidget(ButtonWidget.builder(Text.translatable("ru.method.linkenvisuals.punchy.config.reset.option"), button -> {
        this.data.sprintArmSwingSpeed = 0.0F;
        sprintSpeedSlider.setSpeed(this.data.sprintArmSwingSpeed);
      }).position(startX + optionWidth + 10, tabY + this.rowOffset(var63 - 1)).size(44, 20).build(), tabY + this.rowOffset(var63 - 1));
      int var66 = this.addToggleWithResetScrollable(
        var63,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_crawl_animation",
        () -> this.data.enableCrawlAnimation,
        value -> this.data.enableCrawlAnimation = value,
        true
      );
      int var67 = this.addToggleWithResetScrollable(
        var66,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_climb_animation",
        () -> this.data.enableClimbAnimation,
        value -> this.data.enableClimbAnimation = value,
        true
      );
      int var68 = this.addToggleWithResetScrollable(
        var67,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_swim_animation",
        () -> this.data.enableSwimAnimation,
        value -> this.data.enableSwimAnimation = value,
        true
      );
      int var69 = this.addToggleWithResetScrollable(
        var68,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_elytra_flight_animation",
        () -> this.data.enableElytraFlightAnimation,
        value -> this.data.enableElytraFlightAnimation = value,
        true
      );
      int var70 = this.addToggleWithResetScrollable(
        var69,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.freeze_shake",
        () -> this.data.enableFreezeShake,
        value -> this.data.enableFreezeShake = value,
        true
      );
      int var71 = this.addToggleWithResetScrollable(
        var70,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.freeze_arm_overlay",
        () -> this.data.enableFreezeArmOverlay,
        value -> this.data.enableFreezeArmOverlay = value,
        true
      );
      int var72 = this.addToggleWithResetScrollable(
        var71, startX, tabY, optionWidth, "ru.method.linkenvisuals.punchy.config.option.enable_mud", () -> this.data.enableMud, value -> this.data.enableMud = value, true
      );
      row = this.addToggleWithResetScrollable(
        var72, startX, tabY, optionWidth, "ru.method.linkenvisuals.punchy.config.option.enable_burn", () -> this.data.enableBurn, value -> this.data.enableBurn = value, true
      );
      this.animationRowCount = row;
      this.updateAnimationScroll();
    } else if (this.tab == PunchyConfigScreen.Tab.PHYSICS) {
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_arm_physics",
        () -> !this.data.disableArmPhysics,
        value -> this.data.disableArmPhysics = !value,
        true
      );
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_native_item_physics",
        () -> !this.data.disableNativeItemPhysics,
        value -> this.data.disableNativeItemPhysics = !value,
        true
      );
    } else if (this.tab == PunchyConfigScreen.Tab.MODELS) {
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_boat_minecart_models",
        () -> !this.data.disableBoatMinecartRaftModels,
        value -> this.data.disableBoatMinecartRaftModels = !value,
        true
      );
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_piston_models",
        () -> !this.data.disablePistonModels,
        value -> this.data.disablePistonModels = !value,
        true
      );
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_chest_models",
        () -> !this.data.disableChestModels,
        value -> this.data.disableChestModels = !value,
        true
      );
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.enable_enchanting_table_models",
        () -> !this.data.disableEnchantingTableModels,
        value -> this.data.disableEnchantingTableModels = !value,
        true
      );
    } else {
      row = this.addInteractiveStuffCompatToggle(row, startX, tabY, optionWidth);
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.firstperson_hide_enabled",
        () -> this.data.firstPersonModelHideEnabled,
        value -> this.data.firstPersonModelHideEnabled = value,
        true
      );
      int pitchRowY = tabY + this.rowOffset(row);
      PunchyConfigScreen.FirstPersonHidePitchSlider pitchSlider = new PunchyConfigScreen.FirstPersonHidePitchSlider(
        startX, pitchRowY, optionWidth, 20, this.data
      );
      this.registerAnimationWidget(pitchSlider, pitchRowY);
      this.registerAnimationWidget(ButtonWidget.builder(Text.translatable("ru.method.linkenvisuals.punchy.config.reset.option"), button -> {
        this.data.firstPersonModelHidePitch = 60.0F;
        pitchSlider.setPitch(this.data.firstPersonModelHidePitch);
      }).position(startX + optionWidth + 10, pitchRowY).size(44, 20).build(), pitchRowY);
      row = this.addToggleWithReset(
        ++row, startX, tabY, optionWidth, "ru.method.linkenvisuals.punchy.config.option.enable_mod", () -> this.data.enableMod, value -> this.data.enableMod = value, true
      );
      row = this.addToggleWithReset(
        row, startX, tabY, optionWidth, "ru.method.linkenvisuals.punchy.config.option.enable_tuning", () -> this.data.enableTuning, value -> this.data.enableTuning = value, false
      );
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.bettercombat_compat",
        () -> this.data.bettercombatCompat,
        value -> this.data.bettercombatCompat = value,
        false
      );
      row = this.addToggleWithReset(
        row,
        startX,
        tabY,
        optionWidth,
        "ru.method.linkenvisuals.punchy.config.option.swordblocking_compat",
        () -> this.data.swordBlockingCompat,
        value -> this.data.swordBlockingCompat = value,
        false
      );
    }

    int buttonHeight = 20;
    int doneY = menuBottom - (buttonHeight + 8);
    this.configureCenterScroll(row, tabY, doneY);
    this.initProfilesPanel(profileX, tabY, doneY);
    this.refreshProfiles(true);
    this.updateProfileRowButtons();
    this.updateMainPanelBounds(layoutX, menuTop, layoutWidth, menuBottom);
    if (this.blacklistModalOpen) {
      this.suppressBaseWidgetsForBlacklistModal();
      this.initBlacklistModalWidgets();
    }
  }

  private void applySmallScreenGuiScaleOverride() {
    if (!this.forcedGuiScale && this.client != null && this.client.options != null) {
      if (this.shouldForceSmallScreenGuiScale()) {
        this.previousGuiScaleValue = (Integer)this.client.options.getGuiScale().getValue();
        this.client.getWindow().setScaleFactor(1.0);
        this.forcedGuiScale = true;
      }
    }
  }

  private void syncGuiScaleOverrideDimensions() {
    if (this.forcedGuiScale && this.client != null && this.client.getWindow() != null) {
      this.width = this.client.getWindow().getScaledWidth();
      this.height = this.client.getWindow().getScaledHeight();
    }
  }

  private void restoreGuiScaleOverride() {
    if (this.forcedGuiScale && this.client != null && this.client.options != null && this.previousGuiScaleValue != null) {
      this.client.options.getGuiScale().setValue(this.previousGuiScaleValue);
      int restoredScale = this.previousGuiScaleValue > 0
        ? this.previousGuiScaleValue
        : this.client.getWindow().calculateScaleFactor(this.previousGuiScaleValue, false);
      if (restoredScale < 1) {
        restoredScale = 1;
      }

      this.client.getWindow().setScaleFactor(restoredScale);
      this.forcedGuiScale = false;
      this.previousGuiScaleValue = null;
    } else {
      this.forcedGuiScale = false;
      this.previousGuiScaleValue = null;
    }
  }

  private boolean shouldForceSmallScreenGuiScale() {
    if (this.client != null && this.client.getWindow() != null) {
      int screenWidth = this.client.getWindow().getWidth();
      int screenHeight = this.client.getWindow().getHeight();
      return screenWidth < 1280 || screenHeight < 720;
    } else {
      return false;
    }
  }

  private int rowOffset(int row) {
    return row * 26;
  }

  private <T extends ClickableWidget> T registerAnimationWidget(T widget, int baseY) {
    this.animationWidgets.add(widget);
    this.animationWidgetBaseY.add(baseY);
    widget.setY(baseY - this.animationScrollOffset);
    this.addDrawableChild(widget);
    return widget;
  }

  private void configureCenterScroll(int rowCount, int startY, int doneY) {
    this.animationListStartY = startY;
    int alignedBottom = this.centerPanelBottom - 8;
    this.animationViewportHeight = Math.max(0, alignedBottom - this.animationListStartY);
    this.animationRowCount = Math.max(0, rowCount);
    int totalHeight = this.animationRowCount * this.animationEntryHeight - 6;
    int maxScroll = Math.max(0, totalHeight - this.animationViewportHeight);
    this.animationScrollOffset = clamp(this.animationScrollOffset, 0, maxScroll);
    this.updateAnimationScroll();
  }

  private void initProfilesPanel(int x, int startY, int doneY) {
    this.profilePanelX = x;
    this.profilePanelY = startY;
    this.profileListX = x;
    this.profileListW = this.profilePanelWidth;
    int listRowHeight = 14;
    int maxRows = 6;
    int minRows = 2;
    this.profileListY = startY;
    int buttonGap = 2;
    int listToControlsGap = 6;
    int controlsToBottomActionsGap = 6;
    int controlsBlockHeight = 80 + buttonGap * 3;
    int listBottomMax = doneY - controlsToBottomActionsGap - 20 - listToControlsGap - controlsBlockHeight;
    int availableForList = Math.max(minRows * listRowHeight, listBottomMax - this.profileListY);
    int listRows = MathHelper.clamp(availableForList / listRowHeight, minRows, maxRows);
    this.profileListH = listRows * listRowHeight;
    int nameY = this.profileListY + this.profileListH + listToControlsGap;
    int actionY = nameY + 20 + buttonGap;
    int deleteY = actionY + 20 + buttonGap;
    int openFolderY = deleteY + 20 + buttonGap;

    for (int i = 0; i < listRows; i++) {
      int row = i;
      ButtonWidget rowButton = (ButtonWidget)this.addDrawableChild(
        ButtonWidget.builder(Text.empty(), b -> this.selectProfileAtVisibleRow(row))
          .position(this.profileListX, this.profileListY + i * listRowHeight)
          .size(this.profileListW, listRowHeight - 1)
          .build()
      );
      this.profileRowButtons.add(rowButton);
    }

    this.profileNameInput = (TextFieldWidget)this.addDrawableChild(
      new TextFieldWidget(this.textRenderer, x, nameY, this.profilePanelWidth, 20, Text.translatable("punchy.tuning.ui.profile_name"))
    );
    this.profileNameInput.setMaxLength(64);
    int halfW = (this.profilePanelWidth - 6) / 2;
    this.profileSaveButton = (ButtonWidget)this.addDrawableChild(ButtonWidget.builder(Text.translatable("punchy.tuning.ui.save_profile"), b -> {
      String raw = this.profileNameInput.getText();
      String safe = ConfigProfileManager.sanitizeProfileName(raw);
      if (safe.isBlank()) {
        safe = "config_profile";
        this.profileNameInput.setText(safe);
      }

      boolean ok = ConfigProfileManager.saveCurrentAs(safe, this.data);
      if (ok) {
        ConfigProfileManager.setActiveProfileName(safe);
        this.activeProfileName = safe;
        this.refreshProfiles(false);
        this.selectProfileByName(safe);
        this.updateProfileRowButtons();
      }
    }).position(x, actionY).size(halfW, 20).build());
    this.profileLoadButton = (ButtonWidget)this.addDrawableChild(ButtonWidget.builder(Text.translatable("punchy.tuning.ui.load_profile"), b -> {
      String name = this.selectedProfileName();
      PunchyConfig.Data loaded = name == null ? null : ConfigProfileManager.load(name);
      if (loaded != null) {
        ConfigProfileManager.setActiveProfileName(name);
        this.activeProfileName = name;
        this.applyProfileDataIntoCurrent(loaded);
        this.rebuild();
      }
    }).position(x + halfW + 6, actionY).size(this.profilePanelWidth - halfW - 6, 20).build());
    this.profileDeleteButton = (ButtonWidget)this.addDrawableChild(
      ButtonWidget.builder(Text.translatable("punchy.tuning.ui.delete_profile"), b -> this.openDeleteProfileConfirm())
        .position(x, deleteY)
        .size(this.profilePanelWidth, 20)
        .build()
    );
    int openFolderWidth = this.profilePanelWidth;
    int openFolderHeight = 20;
    this.profileOpenFolderButton = (ButtonWidget)this.addDrawableChild(
      ButtonWidget.builder(Text.translatable("punchy.tuning.ui.open_profiles_folder"), b -> this.openConfigProfilesFolder())
        .position(x, openFolderY)
        .size(openFolderWidth, openFolderHeight)
        .build()
    );
    int bottomButtonWidth = (this.profilePanelWidth - 6) / 2;
    this.addDrawableChild(ButtonWidget.builder(Text.translatable("ru.method.linkenvisuals.punchy.config.reset"), button -> {
      this.resetAll();
      this.rebuild();
    }).position(x, doneY).size(bottomButtonWidth, 20).build());
    this.addDrawableChild(
      ButtonWidget.builder(Text.translatable("gui.done"), button -> this.saveAndClose())
        .position(x + bottomButtonWidth + 6, doneY)
        .size(this.profilePanelWidth - bottomButtonWidth - 6, 20)
        .build()
    );
  }

  private void updateMainPanelBounds(int layoutX, int menuTop, int layoutWidth, int menuBottom) {
    this.mainPanelLeft = Math.max(4, layoutX - 10);
    this.mainPanelRight = Math.min(this.width - 4, layoutX + layoutWidth + 10);
    this.mainPanelTop = Math.max(4, menuTop - 8);
    this.mainPanelBottom = Math.min(this.height - 4, menuBottom + 8);
    this.leftPanelLeft = Math.max(4, layoutX - 4);
    this.leftPanelTop = Math.max(4, menuTop);
    this.leftPanelRight = Math.min(this.width - 4, layoutX + 120 + 4);
    this.leftPanelBottom = Math.min(this.height - 4, menuBottom);
    int contentLeft = layoutX + 120 + 16;
    this.centerPanelLeft = Math.max(4, contentLeft - 4);
    this.centerPanelTop = Math.max(4, menuTop);
    this.centerPanelRight = Math.min(this.width - 4, contentLeft + this.contentPanelWidth + 4);
    this.centerPanelBottom = Math.min(this.height - 4, menuBottom);
    this.rightPanelLeft = Math.max(4, this.profilePanelX - 4);
    this.rightPanelTop = Math.max(4, menuTop);
    this.rightPanelRight = Math.min(this.width - 4, this.profilePanelX + this.profilePanelWidth + 4);
    this.rightPanelBottom = Math.min(this.height - 4, menuBottom);
  }

  private void refreshProfiles(boolean clampSelection) {
    this.profiles = ConfigProfileManager.listProfiles();
    this.activeProfileName = ConfigProfileManager.getActiveProfileName();
    if (this.activeProfileName != null && !this.profiles.contains(this.activeProfileName)) {
      this.activeProfileName = null;
      ConfigProfileManager.setActiveProfileName(null);
    }

    int maxScroll = Math.max(0, this.profiles.size() - this.profileRowButtons.size());
    this.profileListScroll = MathHelper.clamp(this.profileListScroll, 0, maxScroll);
    if (this.profiles.isEmpty()) {
      this.selectedProfile = -1;
      if (this.profileNameInput != null) {
        this.profileNameInput.setText("");
      }
    } else {
      if (this.selectedProfile < 0 || this.selectedProfile >= this.profiles.size() || clampSelection) {
        if (this.activeProfileName != null) {
          this.selectedProfile = this.profiles.indexOf(this.activeProfileName);
        } else {
          this.selectedProfile = clampSelection ? -1 : 0;
        }

        this.selectedProfile = MathHelper.clamp(this.selectedProfile, -1, this.profiles.size() - 1);
      }

      this.ensureSelectedVisibleInProfileList();
      String selected = this.selectedProfileName();
      if (this.profileNameInput != null) {
        this.profileNameInput.setText(selected == null ? "" : selected);
      }
    }
  }

  private void updateProfileRowButtons() {
    for (int i = 0; i < this.profileRowButtons.size(); i++) {
      ButtonWidget rowButton = this.profileRowButtons.get(i);
      int index = this.profileListScroll + i;
      if (index >= 0 && index < this.profiles.size()) {
        String name = this.profiles.get(index);
        boolean selected = name != null && name.equals(this.activeProfileName);
        rowButton.visible = true;
        rowButton.active = true;
        rowButton.setMessage(Text.literal((selected ? "> " : "") + name));
      } else {
        rowButton.visible = true;
        rowButton.active = false;
        rowButton.setMessage(Text.empty());
      }
    }
  }

  private void selectProfileAtVisibleRow(int row) {
    int index = this.profileListScroll + row;
    if (index >= 0 && index < this.profiles.size()) {
      this.selectedProfile = index;
      String selectedName = this.selectedProfileName();
      if (selectedName != null && this.profileNameInput != null) {
        this.profileNameInput.setText(selectedName);
      }

      this.ensureSelectedVisibleInProfileList();
      this.updateProfileRowButtons();
    }
  }

  private void ensureSelectedVisibleInProfileList() {
    if (this.selectedProfile >= 0) {
      int visible = this.profileRowButtons.size();
      if (this.selectedProfile < this.profileListScroll) {
        this.profileListScroll = this.selectedProfile;
      } else if (this.selectedProfile >= this.profileListScroll + visible) {
        this.profileListScroll = this.selectedProfile - visible + 1;
      }

      this.profileListScroll = MathHelper.clamp(this.profileListScroll, 0, Math.max(0, this.profiles.size() - visible));
    }
  }

  private String selectedProfileName() {
    return this.selectedProfile >= 0 && this.selectedProfile < this.profiles.size() ? this.profiles.get(this.selectedProfile) : null;
  }

  private void selectProfileByName(String profileName) {
    if (profileName != null && !profileName.isBlank()) {
      for (int i = 0; i < this.profiles.size(); i++) {
        if (profileName.equals(this.profiles.get(i))) {
          this.selectedProfile = i;
          this.ensureSelectedVisibleInProfileList();
          if (this.profileNameInput != null) {
            this.profileNameInput.setText(profileName);
          }

          return;
        }
      }
    }
  }

  private void openDeleteProfileConfirm() {
    String name = this.selectedProfileName();
    MinecraftClient client = this.client;
    if (name != null && client != null) {
      client.setScreen(
        new ConfirmScreen(
          confirmed -> {
            if (confirmed && ConfigProfileManager.deleteProfile(name)) {
              this.refreshProfiles(true);
              this.updateProfileRowButtons();
            }

            client.setScreen(this);
          },
          Text.translatable("punchy.tuning.ui.confirm_delete_profile.title"),
          Text.translatable("punchy.tuning.ui.confirm_delete_profile.message", new Object[]{name}),
          Text.translatable("punchy.tuning.ui.confirm_delete_profile.confirm"),
          Text.translatable("gui.cancel")
        )
      );
    }
  }

  private boolean isMouseOverProfileList(double x, double y) {
    return x >= this.profileListX && x < this.profileListX + this.profileListW && y >= this.profileListY && y < this.profileListY + this.profileListH;
  }

  private void applyProfileDataIntoCurrent(PunchyConfig.Data source) {
    if (source != null) {
      this.data.renderArmorArmsFP = source.renderArmorArmsFP;
      this.data.interactiveStuffCompat = source.interactiveStuffCompat;
      this.data.bettercombatCompat = source.bettercombatCompat;
      this.data.swordBlockingCompat = source.swordBlockingCompat;
      this.data.animationSpeed = source.animationSpeed;
      this.data.enableMod = source.enableMod;
      this.data.enableTuning = source.enableTuning;
      this.data.disableResourcePackModelParts = source.disableResourcePackModelParts;
      this.data.disableArmPhysics = source.disableArmPhysics;
      this.data.disableNativeItemPhysics = source.disableNativeItemPhysics;
      this.data.disableBoatMinecartRaftModels = source.disableBoatMinecartRaftModels;
      this.data.disablePistonModels = source.disablePistonModels;
      this.data.disableChestModels = source.disableChestModels;
      this.data.disableEnchantingTableModels = source.disableEnchantingTableModels;
      this.data.disableBoatFirstPersonAnimations = source.disableBoatFirstPersonAnimations;
      this.data.disableEnhancedFireArmEffects = source.disableEnhancedFireArmEffects;
      this.data.enableBlurGlowAtDark = source.enableBlurGlowAtDark;
      this.data.enableCrawlAnimation = source.enableCrawlAnimation;
      this.data.enableClimbAnimation = source.enableClimbAnimation;
      this.data.enableSwimAnimation = source.enableSwimAnimation;
      this.data.enableElytraFlightAnimation = source.enableElytraFlightAnimation;
      this.data.enableCustomWalk = source.enableCustomWalk;
      this.data.enableSprintArmSwing = source.enableSprintArmSwing;
      this.data.enableFallArmAnimation = source.enableFallArmAnimation;
      this.data.sprintArmSwingIntensity = source.sprintArmSwingIntensity;
      this.data.sprintArmSwingSpeed = source.sprintArmSwingSpeed;
      this.data.enableFreezeShake = source.enableFreezeShake;
      this.data.enableFreezeArmOverlay = source.enableFreezeArmOverlay;
      this.data.enableMud = source.enableMud;
      this.data.enableSweat = source.enableSweat;
      this.data.enableBurn = source.enableBurn;
      this.data.enableParticles = source.enableParticles;
      this.data.enableModelPartsGlow = source.enableModelPartsGlow;
      this.data.firstPersonModelHideEnabled = source.firstPersonModelHideEnabled;
      this.data.firstPersonModelHidePitch = source.firstPersonModelHidePitch;
      this.data.itemBlacklist = source.itemBlacklist == null ? new ArrayList<>() : new ArrayList<>(source.itemBlacklist);
      this.data.blacklistApplyDualHanded = source.blacklistApplyDualHanded == null
        ? new LinkedHashMap<>()
        : new LinkedHashMap<>(source.blacklistApplyDualHanded);
      PunchyAnimationManager.setAnimationSpeed(this.data.animationSpeed);
    }
  }

  private void openConfigProfilesFolder() {
    try {
      Path dir = ConfigProfileManager.profilesDirectoryPath();
      Files.createDirectories(dir);
      if (Desktop.isDesktopSupported()) {
        Desktop.getDesktop().open(dir.toFile());
      }
    } catch (Exception var2) {
    }
  }

  private void suppressBaseWidgetsForBlacklistModal() {
    for (Element child : this.children()) {
      if (child instanceof ClickableWidget widget) {
        widget.active = false;
        widget.visible = false;
      }
    }
  }

  private int addToggleWithResetScrollable(
    int row, int startX, int startY, int optionWidth, String labelKey, BooleanSupplier getter, Consumer<Boolean> setter, boolean resetValue
  ) {
    int y = startY + this.rowOffset(row);
    ButtonWidget toggle = this.createToggleButton(startX, y, optionWidth, labelKey, getter, setter);
    this.registerAnimationWidget(toggle, y);
    this.registerAnimationWidget(ButtonWidget.builder(Text.translatable("ru.method.linkenvisuals.punchy.config.reset.option"), button -> {
      setter.accept(resetValue);
      toggle.setMessage(this.toggleLabel(labelKey, resetValue));
    }).position(startX + optionWidth + 10, y).size(44, 20).build(), y);
    return row + 1;
  }

  private void handleAddBlacklist() {
    if (this.blacklistInput != null) {
      String raw = this.blacklistInput.getText();
      if (raw != null) {
        String trimmed = raw.trim().toLowerCase(Locale.ROOT);
        if (!trimmed.isEmpty()) {
          if (trimmed.endsWith(":")) {
            trimmed = trimmed.substring(0, trimmed.length() - 1);
          }

          if (trimmed.indexOf(58) >= 0) {
            if (!isValidNamespacedBlacklistPattern(trimmed)) {
              return;
            }
          } else if (!isValidNamespace(trimmed)) {
            return;
          }

          if (this.data.itemBlacklist == null) {
            this.data.itemBlacklist = new ArrayList<>();
          }

          if (this.data.blacklistApplyDualHanded == null) {
            this.data.blacklistApplyDualHanded = new LinkedHashMap<>();
          }

          if (!this.data.itemBlacklist.contains(trimmed)) {
            this.data.itemBlacklist.add(trimmed);
          }

          this.data.blacklistApplyDualHanded.putIfAbsent(trimmed, false);
          this.blacklistDraft = "";
          this.blacklistInput.setText("");
          this.rebuild();
        }
      }
    }
  }

  private static boolean isValidNamespace(String namespace) {
    if (namespace != null && !namespace.isBlank()) {
      for (int i = 0; i < namespace.length(); i++) {
        char c = namespace.charAt(i);
        boolean ok = c >= 'a' && c <= 'z' || c >= '0' && c <= '9' || c == '_' || c == '-' || c == '.';
        if (!ok) {
          return false;
        }
      }

      return true;
    } else {
      return false;
    }
  }

  private static boolean isValidNamespacedBlacklistPattern(String value) {
    if (value != null && !value.isBlank()) {
      int firstColon = value.indexOf(58);
      if (firstColon > 0 && firstColon == value.lastIndexOf(58)) {
        String namespace = value.substring(0, firstColon);
        String path = value.substring(firstColon + 1);
        if (isValidNamespace(namespace) && !path.isBlank()) {
          for (int i = 0; i < path.length(); i++) {
            char c = path.charAt(i);
            boolean ok = c >= 'a' && c <= 'z' || c >= '0' && c <= '9' || c == '_' || c == '-' || c == '.' || c == '/' || c == '*' || c == '?';
            if (!ok) {
              return false;
            }
          }

          return true;
        } else {
          return false;
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private void openBlacklistModal() {
    this.blacklistModalOpen = true;
    this.ensureBlacklistCatalog();
    this.refreshBlacklistFilteredEntries();
    this.blacklistModalScrollOffset = 0;
    this.blacklistNamespaceScrollOffset = 0;
    this.rebuild();
  }

  private void closeBlacklistModal() {
    if (this.blacklistModalOpen) {
      this.blacklistModalOpen = false;
      this.rebuild();
    }
  }

  private void initBlacklistModalWidgets() {
    this.ensureBlacklistCatalog();
    this.computeBlacklistModalLayout();
    int searchX = this.blacklistModalLeft + 14;
    int searchWidth = Math.max(140, this.blacklistModalRight - 14 - searchX);
    int searchY = this.blacklistModalTop + 30;
    this.blacklistSearchInput = new TextFieldWidget(this.textRenderer, searchX, searchY, searchWidth, 20, Text.translatable("ru.method.linkenvisuals.punchy.config.blacklist.search"));
    this.blacklistSearchInput.setText(this.blacklistSearchDraft);
    this.blacklistSearchInput.setPlaceholder(Text.translatable("ru.method.linkenvisuals.punchy.config.blacklist.search"));
    this.blacklistSearchInput.setChangedListener(value -> {
      this.blacklistSearchDraft = value == null ? "" : value;
      this.blacklistModalScrollOffset = 0;
      this.refreshBlacklistFilteredEntries();
    });
    this.addDrawableChild(this.blacklistSearchInput);
  }

  private void ensureBlacklistCatalog() {
    if (this.blacklistCatalogEntries.isEmpty()) {
      Set<String> namespaces = new LinkedHashSet<>();

      for (Item item : Registries.ITEM) {
        if (item != Items.AIR) {
          Identifier id = Registries.ITEM.getId(item);
          if (id != null) {
            ItemStack stack = ItemStack.EMPTY;
            String displayName = id.toString();

            try {
              stack = new ItemStack(item);
              String resolved = stack.getName().getString();
              if (resolved != null && !resolved.isBlank()) {
                displayName = resolved;
              }
            } catch (Throwable var9) {
            }

            String key = id.toString().toLowerCase(Locale.ROOT);
            String namespace = id.getNamespace().toLowerCase(Locale.ROOT);
            this.blacklistCatalogEntries
              .add(new PunchyConfigScreen.BlacklistCatalogEntry(key, namespace, displayName, displayName.toLowerCase(Locale.ROOT), stack));
            namespaces.add(namespace);
          }
        }
      }

      this.blacklistCatalogEntries.sort((left, right) -> {
        int byName = left.displayName.compareToIgnoreCase(right.displayName);
        return byName != 0 ? byName : left.id.compareTo(right.id);
      });

      for (String namespace : namespaces) {
        this.blacklistModFilters.add(new PunchyConfigScreen.BlacklistModFilter(namespace, this.resolveModDisplayName(namespace)));
      }

      this.blacklistModFilters.sort((left, right) -> left.displayName.compareToIgnoreCase(right.displayName));
    }
  }

  private void refreshBlacklistFilteredEntries() {
    this.blacklistFilteredEntries.clear();
    String query = this.blacklistSearchDraft == null ? "" : this.blacklistSearchDraft.trim().toLowerCase(Locale.ROOT);

    for (PunchyConfigScreen.BlacklistCatalogEntry entry : this.blacklistCatalogEntries) {
      if ((this.blacklistSelectedNamespace.isBlank() || this.blacklistSelectedNamespace.equals(entry.namespace))
        && (query.isEmpty() || entry.id.contains(query) || entry.searchName.contains(query))) {
        this.blacklistFilteredEntries.add(entry);
      }
    }

    this.blacklistFilteredEntries.sort((left, right) -> {
      boolean leftEnabled = this.isBlacklistEnabled(left.id);
      boolean rightEnabled = this.isBlacklistEnabled(right.id);
      if (leftEnabled != rightEnabled) {
        return leftEnabled ? -1 : 1;
      } else {
        int byName = left.displayName.compareToIgnoreCase(right.displayName);
        return byName != 0 ? byName : left.id.compareTo(right.id);
      }
    });
    this.blacklistModalScrollOffset = clamp(this.blacklistModalScrollOffset, 0, Math.max(0, this.blacklistModalMaxScroll));
  }

  private void computeBlacklistModalLayout() {
    int modalWidth = Math.min(620, Math.max(460, this.width - 80));
    int modalHeight = Math.min(302, Math.max(202, this.height - 96));
    this.blacklistModalLeft = (this.width - modalWidth) / 2;
    this.blacklistModalTop = (this.height - modalHeight) / 2;
    this.blacklistModalRight = this.blacklistModalLeft + modalWidth;
    this.blacklistModalBottom = this.blacklistModalTop + modalHeight;
    this.blacklistListLeft = this.blacklistModalLeft + 14;
    this.blacklistListRight = this.blacklistModalRight - 14;
    this.blacklistCloseButtonLeft = this.blacklistModalRight - 28;
    this.blacklistCloseButtonTop = this.blacklistModalTop + 8;
    this.blacklistCloseButtonRight = this.blacklistCloseButtonLeft + 20;
    this.blacklistCloseButtonBottom = this.blacklistCloseButtonTop + 20;
    int footerButtonWidth = 98;
    int footerButtonHeight = 18;
    int footerGap = 8;
    int footerTotalWidth = footerButtonWidth * 2 + footerGap;
    int footerStartX = this.blacklistModalLeft + (modalWidth - footerTotalWidth) / 2;
    int footerY = this.blacklistModalBottom - 26;
    this.blacklistResetButtonLeft = footerStartX;
    this.blacklistResetButtonTop = footerY;
    this.blacklistResetButtonRight = footerStartX + footerButtonWidth;
    this.blacklistResetButtonBottom = footerY + footerButtonHeight;
    this.blacklistDoneButtonLeft = this.blacklistResetButtonRight + footerGap;
    this.blacklistDoneButtonTop = footerY;
    this.blacklistDoneButtonRight = this.blacklistDoneButtonLeft + footerButtonWidth;
    this.blacklistDoneButtonBottom = footerY + footerButtonHeight;
  }

  private void ensureBlacklistDataStructures() {
    if (this.data.itemBlacklist == null) {
      this.data.itemBlacklist = new ArrayList<>();
    }

    if (this.data.blacklistApplyDualHanded == null) {
      this.data.blacklistApplyDualHanded = new LinkedHashMap<>();
    }
  }

  private boolean isBlacklistEnabled(String entry) {
    return entry != null && !entry.isBlank() && this.data.itemBlacklist != null ? this.data.itemBlacklist.contains(entry) : false;
  }

  private void moveBlacklistEntryToTop(String entry) {
    this.ensureBlacklistDataStructures();
    this.data.itemBlacklist.removeIf(existing -> entry.equals(existing));
    this.data.itemBlacklist.add(0, entry);
  }

  private void toggleBlacklistEnabled(String entry) {
    if (entry != null && !entry.isBlank()) {
      this.ensureBlacklistDataStructures();
      if (this.isBlacklistEnabled(entry)) {
        this.data.itemBlacklist.removeIf(existing -> entry.equals(existing));
        this.data.blacklistApplyDualHanded.remove(entry);
      } else {
        this.moveBlacklistEntryToTop(entry);
        this.data.blacklistApplyDualHanded.putIfAbsent(entry, false);
        this.blacklistModalScrollOffset = 0;
      }

      this.refreshBlacklistFilteredEntries();
    }
  }

  private void toggleBlacklistDual(String entry) {
    if (entry != null && !entry.isBlank()) {
      this.ensureBlacklistDataStructures();
      if (!this.isBlacklistEnabled(entry)) {
        this.moveBlacklistEntryToTop(entry);
        this.data.blacklistApplyDualHanded.put(entry, true);
        this.blacklistModalScrollOffset = 0;
        this.refreshBlacklistFilteredEntries();
      } else {
        boolean nextValue = !Boolean.TRUE.equals(this.data.blacklistApplyDualHanded.get(entry));
        this.data.blacklistApplyDualHanded.put(entry, nextValue);
      }
    }
  }

  private void toggleBlacklistNamespace(String namespace) {
    if (isValidNamespace(namespace)) {
      if (namespace.equals(this.blacklistSelectedNamespace)) {
        this.blacklistSelectedNamespace = "";
      } else {
        this.blacklistSelectedNamespace = namespace;
      }

      this.blacklistModalScrollOffset = 0;
      this.refreshBlacklistFilteredEntries();
    }
  }

  private String resolveModDisplayName(String namespace) {
    if (namespace == null || namespace.isBlank()) {
      return "";
    } else if ("minecraft".equals(namespace)) {
      return "Minecraft";
    } else {
      String resolved = Services.PLATFORM.getModDisplayName(namespace);
      return resolved != null && !resolved.isBlank() && !resolved.equalsIgnoreCase(namespace) ? resolved : humanizeNamespace(namespace);
    }
  }

  private static String humanizeNamespace(String namespace) {
    String normalized = namespace.replace('_', ' ').replace('-', ' ').trim();
    if (normalized.isBlank()) {
      return namespace;
    } else {
      StringBuilder out = new StringBuilder(normalized.length());
      boolean capitalize = true;

      for (int i = 0; i < normalized.length(); i++) {
        char c = normalized.charAt(i);
        if (c == ' ') {
          out.append(c);
          capitalize = true;
        } else if (capitalize) {
          out.append(Character.toUpperCase(c));
          capitalize = false;
        } else {
          out.append(c);
        }
      }

      return out.toString();
    }
  }

  private boolean allFilteredEnabled() {
    if (this.blacklistFilteredEntries.isEmpty()) {
      return false;
    } else {
      for (PunchyConfigScreen.BlacklistCatalogEntry entry : this.blacklistFilteredEntries) {
        if (!this.isBlacklistEnabled(entry.id)) {
          return false;
        }
      }

      return true;
    }
  }

  private boolean allFilteredDual() {
    if (this.blacklistFilteredEntries.isEmpty()) {
      return false;
    } else {
      for (PunchyConfigScreen.BlacklistCatalogEntry entry : this.blacklistFilteredEntries) {
        if (!this.isBlacklistEnabled(entry.id)) {
          return false;
        }

        if (!this.isBlacklistDualHanded(entry.id)) {
          return false;
        }
      }

      return true;
    }
  }

  private void setFilteredEnableAll(boolean enable) {
    if (!this.blacklistFilteredEntries.isEmpty()) {
      this.ensureBlacklistDataStructures();
      if (enable) {
        for (int i = this.blacklistFilteredEntries.size() - 1; i >= 0; i--) {
          PunchyConfigScreen.BlacklistCatalogEntry entry = this.blacklistFilteredEntries.get(i);
          this.moveBlacklistEntryToTop(entry.id);
          this.data.blacklistApplyDualHanded.putIfAbsent(entry.id, false);
        }
      } else {
        for (PunchyConfigScreen.BlacklistCatalogEntry entry : this.blacklistFilteredEntries) {
          this.data.itemBlacklist.removeIf(existing -> entry.id.equals(existing));
          this.data.blacklistApplyDualHanded.remove(entry.id);
        }
      }

      this.blacklistModalScrollOffset = 0;
      this.refreshBlacklistFilteredEntries();
    }
  }

  private void setFilteredDualAll(boolean dual) {
    if (!this.blacklistFilteredEntries.isEmpty()) {
      this.ensureBlacklistDataStructures();

      for (int i = this.blacklistFilteredEntries.size() - 1; i >= 0; i--) {
        PunchyConfigScreen.BlacklistCatalogEntry entry = this.blacklistFilteredEntries.get(i);
        if (!this.isBlacklistEnabled(entry.id)) {
          this.moveBlacklistEntryToTop(entry.id);
        }

        this.data.blacklistApplyDualHanded.put(entry.id, dual);
      }

      this.blacklistModalScrollOffset = 0;
      this.refreshBlacklistFilteredEntries();
    }
  }

  private void resetBlacklistOnly() {
    PunchyConfig.Data defaults = new PunchyConfig.Data();
    this.data.itemBlacklist = new ArrayList<>(defaults.itemBlacklist);
    this.data.blacklistApplyDualHanded = new LinkedHashMap<>(defaults.blacklistApplyDualHanded);
    this.blacklistModalScrollOffset = 0;
    this.refreshBlacklistFilteredEntries();
  }

  private boolean isMouseInside(double mouseX, double mouseY, int left, int top, int right, int bottom) {
    return mouseX >= left && mouseX <= right && mouseY >= top && mouseY <= bottom;
  }

  private int addLinkButton(int row, int startX, int startY, int width, String labelKey, String url) {
    int y = startY + this.rowOffset(row);
    ButtonWidget linkButton = (ButtonWidget)this.addDrawableChild(
      ButtonWidget.builder(Text.translatable(labelKey), button -> this.openLink(url)).position(startX, y).size(width, 20).build()
    );
    if ("ru.method.linkenvisuals.punchy.config.support.donate".equals(labelKey)) {
      this.supportDonateButton = linkButton;
    }

    return row + 1;
  }

  private void openLink(String url) {
    if (url != null && !url.isBlank() && this.client != null) {
      MinecraftClient client = this.client;
      client.setScreen(new ConfirmLinkScreen(confirmed -> {
        if (confirmed) {
          openUri(url);
        }

        client.setScreen(this);
      }, url, true));
    }
  }

  private static void openUri(String url) {
    if (url != null && !url.isBlank()) {
      try {
        if (!Desktop.isDesktopSupported()) {
          return;
        }

        Desktop desktop = Desktop.getDesktop();
        if (!desktop.isSupported(Action.BROWSE)) {
          return;
        }

        desktop.browse(new URI(url));
      } catch (Exception var2) {
      }
    }
  }

  private int addToggleWithReset(
    int row, int startX, int startY, int optionWidth, String labelKey, BooleanSupplier getter, Consumer<Boolean> setter, boolean resetValue
  ) {
    int y = startY + this.rowOffset(row);
    ButtonWidget toggle = this.createToggleButton(startX, y, optionWidth, labelKey, getter, setter);
    this.registerAnimationWidget(toggle, y);
    this.registerAnimationWidget(ButtonWidget.builder(Text.translatable("ru.method.linkenvisuals.punchy.config.reset.option"), button -> {
      setter.accept(resetValue);
      toggle.setMessage(this.toggleLabel(labelKey, resetValue));
    }).position(startX + optionWidth + 10, y).size(44, 20).build(), y);
    return row + 1;
  }

  private int addInteractiveStuffCompatToggle(int row, int startX, int startY, int optionWidth) {
    int y = startY + this.rowOffset(row);
    ButtonWidget toggle = ButtonWidget.builder(this.interactiveStuffCompatLabel(this.data.interactiveStuffCompat), btn -> {
      this.data.interactiveStuffCompat = !this.data.interactiveStuffCompat;
      btn.setMessage(this.interactiveStuffCompatLabel(this.data.interactiveStuffCompat));
    }).position(startX, y).size(optionWidth, 20).build();
    this.registerAnimationWidget(toggle, y);
    this.registerAnimationWidget(ButtonWidget.builder(Text.translatable("ru.method.linkenvisuals.punchy.config.reset.option"), button -> {
      this.data.interactiveStuffCompat = false;
      toggle.setMessage(this.interactiveStuffCompatLabel(false));
    }).position(startX + optionWidth + 10, y).size(44, 20).build(), y);
    return row + 1;
  }

  private ButtonWidget createToggleButton(int x, int y, int width, String labelKey, BooleanSupplier getter, Consumer<Boolean> setter) {
    return ButtonWidget.builder(this.toggleLabel(labelKey, getter.getAsBoolean()), btn -> {
      boolean next = !getter.getAsBoolean();
      setter.accept(next);
      btn.setMessage(this.toggleLabel(labelKey, next));
    }).position(x, y).size(width, 20).build();
  }

  private Text toggleLabel(String labelKey, boolean value) {
    return Text.translatable(labelKey).append(Text.literal(": ")).append(Text.translatable(value ? "punchy.toggle.on" : "punchy.toggle.off"));
  }

  private Text interactiveStuffCompatLabel(boolean value) {
    return Text.translatable("ru.method.linkenvisuals.punchy.config.option.interactive_stuff_compat")
      .append(Text.literal(": "))
      .append(Text.translatable(value ? "punchy.toggle.on" : "punchy.toggle.off"));
  }

  private void saveAndClose() {
    if (this.data.enableTuning && !this.data.enableMod) {
      this.data.enableMod = true;
    }

    PunchyConfig.Data live = PunchyConfig.snapshot();
    this.data.animationPackSelections = live.animationPackSelections == null ? new LinkedHashMap<>() : new LinkedHashMap<>(live.animationPackSelections);
    this.data.animationPackTypeSelections = live.animationPackTypeSelections == null
      ? new LinkedHashMap<>()
      : new LinkedHashMap<>(live.animationPackTypeSelections);
    this.data.mixSpecificForceOverride = live.mixSpecificForceOverride == null ? new LinkedHashMap<>() : new LinkedHashMap<>(live.mixSpecificForceOverride);
    this.restoreGuiScaleOverride();
    PunchyConfig.applyAndSave(this.data);
    PunchyDebug.setDebugPositionEnabled(this.data.enableTuning && this.data.enableMod);
    PunchyAnimationManager.setAnimationSpeed(PunchyConfig.getAnimationSpeed());
    if (this.client != null) {
      this.client.setScreen(this.parent);
      this.restoreGuiScaleOverride();
    }
  }

  private void resetAll() {
    PunchyConfig.Data defaults = new PunchyConfig.Data();
    this.data.renderArmorArmsFP = defaults.renderArmorArmsFP;
    this.data.interactiveStuffCompat = defaults.interactiveStuffCompat;
    this.data.bettercombatCompat = defaults.bettercombatCompat;
    this.data.swordBlockingCompat = defaults.swordBlockingCompat;
    this.data.animationSpeed = defaults.animationSpeed;
    this.data.enableMod = defaults.enableMod;
    this.data.enableTuning = defaults.enableTuning;
    this.data.disableResourcePackModelParts = defaults.disableResourcePackModelParts;
    this.data.disableArmPhysics = defaults.disableArmPhysics;
    this.data.disableNativeItemPhysics = defaults.disableNativeItemPhysics;
    this.data.disableBoatMinecartRaftModels = defaults.disableBoatMinecartRaftModels;
    this.data.disablePistonModels = defaults.disablePistonModels;
    this.data.disableChestModels = defaults.disableChestModels;
    this.data.disableEnchantingTableModels = defaults.disableEnchantingTableModels;
    this.data.disableBoatFirstPersonAnimations = defaults.disableBoatFirstPersonAnimations;
    this.data.disableEnhancedFireArmEffects = defaults.disableEnhancedFireArmEffects;
    this.data.enableBlurGlowAtDark = defaults.enableBlurGlowAtDark;
    this.data.enableCrawlAnimation = defaults.enableCrawlAnimation;
    this.data.enableClimbAnimation = defaults.enableClimbAnimation;
    this.data.enableSwimAnimation = defaults.enableSwimAnimation;
    this.data.enableElytraFlightAnimation = defaults.enableElytraFlightAnimation;
    this.data.enableCustomWalk = defaults.enableCustomWalk;
    this.data.enableSprintArmSwing = defaults.enableSprintArmSwing;
    this.data.enableFallArmAnimation = defaults.enableFallArmAnimation;
    this.data.sprintArmSwingIntensity = defaults.sprintArmSwingIntensity;
    this.data.sprintArmSwingSpeed = defaults.sprintArmSwingSpeed;
    this.data.enableFreezeShake = defaults.enableFreezeShake;
    this.data.enableFreezeArmOverlay = defaults.enableFreezeArmOverlay;
    this.data.enableMud = defaults.enableMud;
    this.data.enableSweat = defaults.enableSweat;
    this.data.enableBurn = defaults.enableBurn;
    this.data.enableParticles = defaults.enableParticles;
    this.data.enableModelPartsGlow = defaults.enableModelPartsGlow;
    this.data.firstPersonModelHideEnabled = defaults.firstPersonModelHideEnabled;
    this.data.firstPersonModelHidePitch = defaults.firstPersonModelHidePitch;
    this.data.itemBlacklist = new ArrayList<>(defaults.itemBlacklist);
    this.data.blacklistApplyDualHanded = new LinkedHashMap<>(defaults.blacklistApplyDualHanded);
    PunchyAnimationManager.setAnimationSpeed(this.data.animationSpeed);
  }

  public void close() {
    this.saveAndClose();
  }

  public void render(DrawContext graphics, int mouseX, int mouseY, float delta) {
    graphics.fill(0, 0, this.width, this.height, -1442840576);
    if (this.blacklistModalOpen) {
      this.drawConfigPanels(graphics);
      super.render(graphics, mouseX, mouseY, delta);
      this.drawBlacklistModalOverlay(graphics, mouseX, mouseY);
      if (this.blacklistSearchInput != null && this.blacklistSearchInput.visible) {
        this.blacklistSearchInput.render(graphics, mouseX, mouseY, delta);
      }
    } else {
      this.drawConfigPanels(graphics);
      List<ButtonWidget> styledButtons = new ArrayList<>();
      List<Text> originalMessages = new ArrayList<>();
      List<PunchyConfigScreen.StyledConfigSlider> styledSliders = new ArrayList<>();
      List<Text> originalSliderMessages = new ArrayList<>();

      for (Element child : this.children()) {
        if (child instanceof ButtonWidget button && button.visible) {
          styledButtons.add(button);
          originalMessages.add(button.getMessage());
          button.setMessage(Text.empty());
        } else if (child instanceof PunchyConfigScreen.StyledConfigSlider slider && slider.visible) {
          styledSliders.add(slider);
          originalSliderMessages.add(slider.getMessage());
          slider.setMessage(Text.empty());
        }
      }

      super.render(graphics, mouseX, mouseY, delta);

      for (int i = 0; i < styledButtons.size(); i++) {
        styledButtons.get(i).setMessage(originalMessages.get(i));
      }

      for (int i = 0; i < styledSliders.size(); i++) {
        styledSliders.get(i).setMessage(originalSliderMessages.get(i));
      }

      this.renderStyledSliders(graphics, mouseX, mouseY);
      this.renderStyledButtons(graphics, mouseX, mouseY);
      this.drawProfileListPanel(graphics);
      if (this.blacklistHelpLines != null && !this.blacklistHelpLines.isEmpty()) {
        int lineHeight = (int)Math.ceil(9.0F * 1.0F);

        for (int i = 0; i < this.blacklistHelpLines.size(); i++) {
          OrderedText line = this.blacklistHelpLines.get(i);
          int textX = this.blacklistHelpX;
          int textY = this.blacklistHelpY + i * lineHeight;
          graphics.drawText(this.textRenderer, line, textX, textY, -1, false);
        }
      }

      if (this.tab == PunchyConfigScreen.Tab.BLACKLIST && this.blacklistViewportHeight > 0 && !this.blacklistEntryButtons.isEmpty()) {
        int totalHeight = this.blacklistEntryButtons.size() * this.blacklistEntryHeight - 6;
        int maxScroll = Math.max(0, totalHeight - this.blacklistViewportHeight);
        if (maxScroll > 0) {
          int barWidth = 4;
          int barX = this.blacklistHelpX + this.blacklistHelpWidth - barWidth;
          int barTop = this.blacklistListStartY;
          int barBottom = this.blacklistListStartY + this.blacklistViewportHeight;
          graphics.fill(barX, barTop, barX + barWidth, barBottom, -1442840576);
          int trackHeight = Math.max(1, barBottom - barTop);
          int thumbHeight = Math.max(8, Math.round(trackHeight * ((float)this.blacklistViewportHeight / totalHeight)));
          int thumbMax = trackHeight - thumbHeight;
          int thumbOffset = maxScroll == 0 ? 0 : Math.round(thumbMax * ((float)this.blacklistScrollOffset / maxScroll));
          int thumbTop = barTop + thumbOffset;
          int thumbBottom = Math.min(barBottom, thumbTop + thumbHeight);
          graphics.fill(barX, thumbTop, barX + barWidth, thumbBottom, -1);
        }
      }

      if (this.animationViewportHeight > 0 && this.animationRowCount > 0) {
        int totalHeight = this.animationRowCount * this.animationEntryHeight - 6;
        int maxScroll = Math.max(0, totalHeight - this.animationViewportHeight);
        if (maxScroll > 0) {
          int barWidth = 4;
          int barX = Math.max(this.centerPanelLeft + 2, this.centerPanelRight - 7);
          int barTop = this.animationListStartY;
          int barBottom = this.animationListStartY + this.animationViewportHeight;
          graphics.fill(barX, barTop, barX + barWidth, barBottom, -1442840576);
          int trackHeight = Math.max(1, barBottom - barTop);
          int thumbHeight = Math.max(8, Math.round(trackHeight * ((float)this.animationViewportHeight / totalHeight)));
          int thumbMax = trackHeight - thumbHeight;
          int thumbOffset = maxScroll == 0 ? 0 : Math.round(thumbMax * ((float)this.animationScrollOffset / maxScroll));
          int thumbTop = barTop + thumbOffset;
          int thumbBottom = Math.min(barBottom, thumbTop + thumbHeight);
          graphics.fill(barX, thumbTop, barX + barWidth, thumbBottom, -1);
        }
      }
    }
  }

  private void renderStyledSliders(DrawContext graphics, int mouseX, int mouseY) {
    for (Element child : this.children()) {
      if (child instanceof PunchyConfigScreen.StyledConfigSlider slider && slider.visible) {
        slider.drawStyled(graphics, mouseX, mouseY);
      }
    }
  }

  private void drawConfigPanels(DrawContext graphics) {
    int panelFill = -267381478;
    int panelBorder = -11641751;
    graphics.fill(this.mainPanelLeft, this.mainPanelTop, this.mainPanelRight, this.mainPanelBottom, panelFill);
    graphics.fill(this.mainPanelLeft, this.mainPanelTop, this.mainPanelRight, this.mainPanelTop + 1, panelBorder);
    graphics.fill(this.mainPanelLeft, this.mainPanelBottom - 1, this.mainPanelRight, this.mainPanelBottom, panelBorder);
    graphics.fill(this.mainPanelLeft, this.mainPanelTop, this.mainPanelLeft + 1, this.mainPanelBottom, panelBorder);
    graphics.fill(this.mainPanelRight - 1, this.mainPanelTop, this.mainPanelRight, this.mainPanelBottom, panelBorder);
    int sectionFill = 857944122;
    int sectionBorder = 1430145621;
    this.drawSectionPanel(graphics, this.leftPanelLeft, this.leftPanelTop, this.leftPanelRight, this.leftPanelBottom, sectionFill, sectionBorder);
    this.drawSectionPanel(graphics, this.centerPanelLeft, this.centerPanelTop, this.centerPanelRight, this.centerPanelBottom, sectionFill, sectionBorder);
    this.drawSectionPanel(graphics, this.rightPanelLeft, this.rightPanelTop, this.rightPanelRight, this.rightPanelBottom, sectionFill, sectionBorder);
  }

  private void drawSectionPanel(DrawContext graphics, int left, int top, int right, int bottom, int fill, int border) {
    graphics.fill(left, top, right, bottom, fill);
    graphics.fill(left, top, right, top + 1, border);
    graphics.fill(left, bottom - 1, right, bottom, border);
    graphics.fill(left, top, left + 1, bottom, border);
    graphics.fill(right - 1, top, right, bottom, border);
  }

  private void drawProfileListPanel(DrawContext graphics) {
    if (this.profileListW > 0 && this.profileListH > 0) {
      int x0 = this.profileListX;
      int y0 = this.profileListY;
      int x1 = this.profileListX + this.profileListW;
      int y1 = this.profileListY + this.profileListH;
      graphics.fill(x0, y0, x1, y1, 1141641495);
    }
  }

  private void renderStyledButtons(DrawContext graphics, int mouseX, int mouseY) {
    for (Element child : this.children()) {
      if (child instanceof ButtonWidget button && button.visible) {
        boolean destructive = button == this.profileDeleteButton;
        boolean positive = button == this.supportDonateButton;
        this.drawStyledButton(graphics, button, mouseX, mouseY, destructive, positive);
      }
    }
  }

  private void drawStyledButton(DrawContext graphics, ButtonWidget button, int mouseX, int mouseY, boolean destructive, boolean positive) {
    int left = button.getX();
    int top = button.getY();
    int right = left + button.getWidth();
    int bottom = top + button.getHeight();
    boolean hovered = this.isMouseInside(mouseX, mouseY, left, top, right, bottom);
    boolean active = button.active;
    int fill;
    int border;
    int textColor;
    if (!active) {
      fill = -14801620;
      border = -12694955;
      textColor = -8483429;
    } else if (positive) {
      fill = hovered ? -13726141 : -14521293;
      border = -8531567;
      textColor = -1;
    } else if (destructive) {
      fill = hovered ? -7459282 : -9690590;
      border = -3048067;
      textColor = -1;
    } else if (hovered) {
      fill = -12958126;
      border = -7485697;
      textColor = -1;
    } else {
      fill = -13682107;
      border = -7429710;
      textColor = -1;
    }

    graphics.fill(left, top, right, bottom, fill);
    graphics.fill(left, top, right, top + 1, border);
    graphics.fill(left, bottom - 1, right, bottom, border);
    graphics.fill(left, top, left + 1, bottom, border);
    graphics.fill(right - 1, top, right, bottom, border);
    String label = button.getMessage() == null ? "" : button.getMessage().getString();
    int maxTextWidth = Math.max(8, button.getWidth() - 12);
    String renderLabel = this.resolveScrollableButtonLabel(label, maxTextWidth, hovered);
    int textX = left + (button.getWidth() - this.textRenderer.getWidth(renderLabel)) / 2;
    int textY = top + (button.getHeight() - 8) / 2;
    graphics.drawTextWithShadow(this.textRenderer, renderLabel, textX, textY, textColor);
  }

  private String resolveScrollableButtonLabel(String label, int maxTextWidth, boolean hovered) {
    if (label != null && !label.isEmpty()) {
      if (this.textRenderer.getWidth(label) <= maxTextWidth) {
        return label;
      } else if (hovered) {
        String cycle = label + "   ";
        int cycleLength = cycle.length();
        if (cycleLength <= 1) {
          return this.textRenderer.trimToWidth(label, maxTextWidth);
        } else {
          long tick = System.currentTimeMillis() / 150L;
          int offset = (int)(tick % cycleLength);
          String shifted = cycle.substring(offset) + cycle.substring(0, offset);
          String visible = this.textRenderer.trimToWidth(shifted, maxTextWidth);
          if (visible.isBlank()) {
            visible = this.textRenderer.trimToWidth(label, maxTextWidth);
          }

          return visible;
        }
      } else {
        return maxTextWidth > this.textRenderer.getWidth("...")
          ? this.textRenderer.trimToWidth(label, maxTextWidth - this.textRenderer.getWidth("...")) + "..."
          : this.textRenderer.trimToWidth(label, maxTextWidth);
      }
    } else {
      return "";
    }
  }

  public boolean mouseClicked(double mouseX, double mouseY, int button) {
    if (!this.blacklistModalOpen) {
      if (button == 0) {
        if (this.isMouseOverBlacklistScrollbar(mouseX, mouseY)) {
          this.draggingBlacklistScrollbar = true;
          this.updateBlacklistScrollFromMouse(mouseY);
          return true;
        }

        if (this.isMouseOverAnimationScrollbar(mouseX, mouseY)) {
          this.draggingAnimationScrollbar = true;
          this.updateAnimationScrollFromMouse(mouseY);
          return true;
        }
      }

      return super.mouseClicked(mouseX, mouseY, button);
    } else if (button != 0) {
      return true;
    } else if (this.isMouseOverBlacklistModalScrollbar(mouseX, mouseY)) {
      this.draggingBlacklistModalScrollbar = true;
      this.updateBlacklistModalScrollFromMouse(mouseY);
      return true;
    } else if (super.mouseClicked(mouseX, mouseY, button)) {
      return true;
    } else if (this.isMouseOverBlacklistNamespaceScrollbar(mouseX, mouseY)) {
      this.draggingBlacklistNamespaceScrollbar = true;
      this.updateBlacklistNamespaceScrollFromMouse(mouseY);
      return true;
    } else if (this.isMouseInside(
      mouseX, mouseY, this.blacklistResetButtonLeft, this.blacklistResetButtonTop, this.blacklistResetButtonRight, this.blacklistResetButtonBottom
    )) {
      this.resetBlacklistOnly();
      return true;
    } else if (this.isMouseInside(
      mouseX, mouseY, this.blacklistDoneButtonLeft, this.blacklistDoneButtonTop, this.blacklistDoneButtonRight, this.blacklistDoneButtonBottom
    )) {
      this.closeBlacklistModal();
      return true;
    } else {
      for (PunchyConfigScreen.BlacklistHitbox hitbox : this.blacklistNamespaceHitboxes) {
        if (this.isMouseInside(mouseX, mouseY, hitbox.left, hitbox.top, hitbox.right, hitbox.bottom)) {
          this.toggleBlacklistNamespace(hitbox.key);
          return true;
        }
      }

      for (PunchyConfigScreen.BlacklistHitbox hitboxx : this.blacklistEnableHitboxes) {
        if (this.isMouseInside(mouseX, mouseY, hitboxx.left, hitboxx.top, hitboxx.right, hitboxx.bottom)) {
          if ("__bulk_enable__".equals(hitboxx.key)) {
            this.setFilteredEnableAll(!this.allFilteredEnabled());
          } else {
            this.toggleBlacklistEnabled(hitboxx.key);
          }

          return true;
        }
      }

      for (PunchyConfigScreen.BlacklistHitbox hitboxxx : this.blacklistDualHitboxes) {
        if (this.isMouseInside(mouseX, mouseY, hitboxxx.left, hitboxxx.top, hitboxxx.right, hitboxxx.bottom)) {
          if ("__bulk_dual__".equals(hitboxxx.key)) {
            this.setFilteredDualAll(!this.allFilteredDual());
          } else {
            this.toggleBlacklistDual(hitboxxx.key);
          }

          return true;
        }
      }

      return this.isMouseInside(mouseX, mouseY, this.blacklistModalLeft, this.blacklistModalTop, this.blacklistModalRight, this.blacklistModalBottom)
        ? true
        : super.mouseClicked(mouseX, mouseY, button);
    }
  }

  public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
    if (button == 0) {
      if (this.draggingBlacklistModalScrollbar) {
        this.updateBlacklistModalScrollFromMouse(mouseY);
        return true;
      }

      if (this.draggingBlacklistNamespaceScrollbar) {
        this.updateBlacklistNamespaceScrollFromMouse(mouseY);
        return true;
      }

      if (!this.blacklistModalOpen && this.draggingBlacklistScrollbar) {
        this.updateBlacklistScrollFromMouse(mouseY);
        return true;
      }

      if (!this.blacklistModalOpen && this.draggingAnimationScrollbar) {
        this.updateAnimationScrollFromMouse(mouseY);
        return true;
      }
    }

    return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
  }

  public boolean mouseReleased(double mouseX, double mouseY, int button) {
    if (button == 0) {
      this.draggingBlacklistModalScrollbar = false;
      this.draggingBlacklistNamespaceScrollbar = false;
      this.draggingBlacklistScrollbar = false;
      this.draggingAnimationScrollbar = false;
    }

    return super.mouseReleased(mouseX, mouseY, button);
  }

  public boolean mouseScrolled(double mouseX, double mouseY, double scrollDeltaX, double scrollDeltaY) {
    if (!this.blacklistModalOpen && this.isMouseOverProfileList(mouseX, mouseY)) {
      int maxScroll = Math.max(0, this.profiles.size() - this.profileRowButtons.size());
      if (maxScroll > 0) {
        this.profileListScroll = MathHelper.clamp(this.profileListScroll - (int)Math.signum(scrollDeltaY), 0, maxScroll);
        this.updateProfileRowButtons();
        return true;
      }
    }

    if (this.handleBlacklistNamespaceScroll(mouseX, mouseY, scrollDeltaY)) {
      return true;
    } else if (this.handleBlacklistModalScroll(mouseX, mouseY, scrollDeltaY)) {
      return true;
    } else if (this.handleBlacklistScroll(mouseX, mouseY, scrollDeltaY)) {
      return true;
    } else {
      return this.handleAnimationScroll(mouseX, mouseY, scrollDeltaY) ? true : super.mouseScrolled(mouseX, mouseY, scrollDeltaX, scrollDeltaY);
    }
  }

  private boolean handleBlacklistModalScroll(double mouseX, double mouseY, double scrollDelta) {
    if (!this.blacklistModalOpen) {
      return false;
    } else if (this.blacklistModalMaxScroll <= 0) {
      return false;
    } else if (!this.isMouseInside(mouseX, mouseY, this.blacklistListLeft, this.blacklistListTop, this.blacklistListRight, this.blacklistListBottom)) {
      return false;
    } else {
      int deltaPixels = (int)Math.round(scrollDelta * 22.0);
      this.blacklistModalScrollOffset = clamp(this.blacklistModalScrollOffset - deltaPixels, 0, this.blacklistModalMaxScroll);
      return true;
    }
  }

  private boolean handleBlacklistNamespaceScroll(double mouseX, double mouseY, double scrollDelta) {
    if (!this.blacklistModalOpen) {
      return false;
    } else if (this.blacklistNamespaceMaxScroll <= 0) {
      return false;
    } else if (!this.isMouseInside(
      mouseX, mouseY, this.blacklistNamespaceAreaLeft, this.blacklistNamespaceAreaTop, this.blacklistNamespaceAreaRight, this.blacklistNamespaceAreaBottom
    )) {
      return false;
    } else {
      int deltaPixels = (int)Math.round(scrollDelta * 20.0);
      this.blacklistNamespaceScrollOffset = clamp(this.blacklistNamespaceScrollOffset - deltaPixels, 0, this.blacklistNamespaceMaxScroll);
      return true;
    }
  }

  private boolean isMouseOverBlacklistModalScrollbar(double mouseX, double mouseY) {
    if (this.blacklistModalOpen && this.blacklistModalMaxScroll > 0) {
      int barWidth = 4;
      int barX = this.blacklistListRight - barWidth;
      return this.isMouseInside(mouseX, mouseY, barX, this.blacklistListTop, barX + barWidth, this.blacklistListBottom);
    } else {
      return false;
    }
  }

  private boolean isMouseOverBlacklistNamespaceScrollbar(double mouseX, double mouseY) {
    if (this.blacklistModalOpen && this.blacklistNamespaceMaxScroll > 0) {
      int barWidth = 4;
      int barX = this.blacklistNamespaceAreaRight - barWidth;
      return this.isMouseInside(mouseX, mouseY, barX, this.blacklistNamespaceAreaTop, barX + barWidth, this.blacklistNamespaceAreaBottom);
    } else {
      return false;
    }
  }

  private void updateBlacklistModalScrollFromMouse(double mouseY) {
    if (this.blacklistModalMaxScroll > 0) {
      int barTop = this.blacklistListTop;
      int barBottom = this.blacklistListBottom;
      int track = Math.max(1, barBottom - barTop);
      double ratio = (mouseY - barTop) / track;
      this.blacklistModalScrollOffset = clamp((int)Math.round(ratio * this.blacklistModalMaxScroll), 0, this.blacklistModalMaxScroll);
    }
  }

  private void updateBlacklistNamespaceScrollFromMouse(double mouseY) {
    if (this.blacklistNamespaceMaxScroll > 0) {
      int barTop = this.blacklistNamespaceAreaTop;
      int barBottom = this.blacklistNamespaceAreaBottom;
      int track = Math.max(1, barBottom - barTop);
      double ratio = (mouseY - barTop) / track;
      this.blacklistNamespaceScrollOffset = clamp((int)Math.round(ratio * this.blacklistNamespaceMaxScroll), 0, this.blacklistNamespaceMaxScroll);
    }
  }

  private int computeBlacklistChipTotalHeight(int chipLeft, int chipContentRight, int chipHeight, int chipGap) {
    int chipLayoutX = chipLeft;
    int chipLayoutY = 0;
    int chipTotalHeight = chipHeight;

    for (PunchyConfigScreen.BlacklistModFilter filter : this.blacklistModFilters) {
      int chipWidth = Math.max(50, this.textRenderer.getWidth(filter.displayName) + 18);
      if (chipLayoutX + chipWidth > chipContentRight) {
        chipLayoutX = chipLeft;
        chipLayoutY += chipHeight + chipGap;
      }

      chipTotalHeight = Math.max(chipTotalHeight, chipLayoutY + chipHeight);
      chipLayoutX += chipWidth + chipGap;
    }

    return chipTotalHeight;
  }

  private void drawBlacklistModalOverlay(DrawContext graphics, int mouseX, int mouseY) {
    this.ensureBlacklistCatalog();
    this.computeBlacklistModalLayout();
    this.blacklistNamespaceHitboxes.clear();
    this.blacklistEnableHitboxes.clear();
    this.blacklistDualHitboxes.clear();
    graphics.fill(this.blacklistModalLeft, this.blacklistModalTop, this.blacklistModalRight, this.blacklistModalBottom, -267381478);
    int border = -11641751;
    graphics.fill(this.blacklistModalLeft, this.blacklistModalTop, this.blacklistModalRight, this.blacklistModalTop + 1, border);
    graphics.fill(this.blacklistModalLeft, this.blacklistModalBottom - 1, this.blacklistModalRight, this.blacklistModalBottom, border);
    graphics.fill(this.blacklistModalLeft, this.blacklistModalTop, this.blacklistModalLeft + 1, this.blacklistModalBottom, border);
    graphics.fill(this.blacklistModalRight - 1, this.blacklistModalTop, this.blacklistModalRight, this.blacklistModalBottom, border);
    Text titleLabel = Text.translatable("ru.method.linkenvisuals.punchy.config.blacklist.modal_title");
    String titleText = titleLabel.getString();
    if (titleText == null || titleText.isBlank() || titleText.equals("ru.method.linkenvisuals.punchy.config.blacklist.modal_title")) {
      titleText = "Item Blacklist";
    }

    graphics.drawTextWithShadow(this.textRenderer, titleText, this.blacklistModalLeft + 14, this.blacklistModalTop + 12, -1);
    int namespaceTitleY = this.blacklistModalTop + 58;
    String globalLabel = I18n.translate("ru.method.linkenvisuals.punchy.config.blacklist.global", new Object[0]);
    if (globalLabel == null || globalLabel.isBlank() || globalLabel.equals("ru.method.linkenvisuals.punchy.config.blacklist.global")) {
      globalLabel = "Filtrar por mod";
    }

    graphics.drawTextWithShadow(this.textRenderer, globalLabel, this.blacklistModalLeft + 14, namespaceTitleY, -4799537);
    int chipLeft = this.blacklistModalLeft + 14;
    int chipRight = this.blacklistModalRight - 18;
    int chipHeight = 16;
    int chipGap = 4;
    int chipViewportTop = namespaceTitleY + 12;
    int chipViewportHeight = chipHeight * 2 + chipGap * 1;
    int chipViewportBottom = chipViewportTop + chipViewportHeight;
    int chipBarWidth = 4;
    int chipContentRight = chipRight;
    int chipTotalHeight = this.computeBlacklistChipTotalHeight(chipLeft, chipRight, chipHeight, chipGap);
    this.blacklistNamespaceMaxScroll = Math.max(0, chipTotalHeight - chipViewportHeight);
    if (this.blacklistNamespaceMaxScroll > 0) {
      chipContentRight = chipRight - chipBarWidth - 2;
      chipTotalHeight = this.computeBlacklistChipTotalHeight(chipLeft, chipContentRight, chipHeight, chipGap);
      this.blacklistNamespaceMaxScroll = Math.max(0, chipTotalHeight - chipViewportHeight);
    }

    this.blacklistNamespaceScrollOffset = clamp(this.blacklistNamespaceScrollOffset, 0, this.blacklistNamespaceMaxScroll);
    this.blacklistNamespaceAreaLeft = chipLeft;
    this.blacklistNamespaceAreaRight = chipRight;
    this.blacklistNamespaceAreaTop = chipViewportTop;
    this.blacklistNamespaceAreaBottom = chipViewportBottom;
    graphics.fill(chipLeft, chipViewportTop, chipRight, chipViewportBottom, 705631516);
    graphics.fill(chipLeft, chipViewportTop, chipRight, chipViewportTop + 1, 1430145621);
    graphics.fill(chipLeft, chipViewportBottom - 1, chipRight, chipViewportBottom, 1430145621);
    int chipX = chipLeft;
    int chipY = 0;
    int chipRow = 0;
    int chipRowHeight = chipHeight + chipGap;
    int firstVisibleChipRow = Math.max(0, this.blacklistNamespaceScrollOffset / Math.max(1, chipRowHeight));
    int lastVisibleChipRowExclusive = firstVisibleChipRow + 2;

    for (PunchyConfigScreen.BlacklistModFilter filter : this.blacklistModFilters) {
      String label = filter.displayName;
      int chipWidth = Math.max(50, this.textRenderer.getWidth(label) + 18);
      if (chipX + chipWidth > chipContentRight) {
        chipX = chipLeft;
        chipY += chipHeight + chipGap;
        chipRow++;
      }

      if (chipRow >= firstVisibleChipRow && chipRow < lastVisibleChipRowExclusive) {
        int drawTop = chipViewportTop + chipY - this.blacklistNamespaceScrollOffset;
        int drawBottom = drawTop + chipHeight;
        if (drawBottom > chipViewportTop && drawTop < chipViewportBottom) {
          boolean selected = filter.namespace.equals(this.blacklistSelectedNamespace);
          int chipFill = selected ? -13869680 : -14471110;
          int chipBorder = selected ? -7485697 : -9798515;
          graphics.fill(chipX, drawTop, chipX + chipWidth, drawBottom, chipFill);
          graphics.fill(chipX, drawTop, chipX + chipWidth, drawTop + 1, chipBorder);
          graphics.fill(chipX, drawBottom - 1, chipX + chipWidth, drawBottom, chipBorder);
          graphics.fill(chipX, drawTop, chipX + 1, drawBottom, chipBorder);
          graphics.fill(chipX + chipWidth - 1, drawTop, chipX + chipWidth, drawBottom, chipBorder);
          graphics.drawTextWithShadow(this.textRenderer, label, chipX + 8, drawTop + 4, -1);
          int clippedTop = Math.max(drawTop, chipViewportTop);
          int clippedBottom = Math.min(drawBottom, chipViewportBottom);
          if (clippedBottom > clippedTop) {
            this.blacklistNamespaceHitboxes.add(new PunchyConfigScreen.BlacklistHitbox(chipX, clippedTop, chipX + chipWidth, clippedBottom, filter.namespace));
          }

          chipX += chipWidth + chipGap;
        } else {
          chipX += chipWidth + chipGap;
        }
      } else {
        chipX += chipWidth + chipGap;
      }
    }

    if (this.blacklistNamespaceMaxScroll > 0) {
      int barX = chipRight - chipBarWidth;
      int trackHeight = Math.max(1, chipViewportBottom - chipViewportTop);
      int thumbHeight = Math.max(10, Math.round(trackHeight * ((float)chipViewportHeight / chipTotalHeight)));
      int thumbMax = trackHeight - thumbHeight;
      int thumbOffset = this.blacklistNamespaceMaxScroll == 0
        ? 0
        : Math.round(thumbMax * ((float)this.blacklistNamespaceScrollOffset / this.blacklistNamespaceMaxScroll));
      graphics.fill(barX, chipViewportTop, barX + chipBarWidth, chipViewportBottom, -1442840576);
      graphics.fill(
        barX, chipViewportTop + thumbOffset, barX + chipBarWidth, Math.min(chipViewportBottom, chipViewportTop + thumbOffset + thumbHeight), -1
      );
    }

    this.blacklistListLeft = this.blacklistModalLeft + 14;
    this.blacklistListRight = this.blacklistModalRight - 14;
    this.blacklistListTop = chipViewportBottom + 10;
    this.blacklistListBottom = this.blacklistResetButtonTop - 8;
    if (this.blacklistListBottom <= this.blacklistListTop) {
      this.blacklistListBottom = this.blacklistListTop + 22;
    }

    int rawViewportHeight = this.blacklistListBottom - this.blacklistListTop;
    int viewportRows = Math.max(1, rawViewportHeight / 22);
    int viewportHeight = viewportRows * 22;
    this.blacklistListBottom = this.blacklistListTop + viewportHeight;
    int totalHeight = (this.blacklistFilteredEntries.size() + 1) * 22;
    this.blacklistModalMaxScroll = Math.max(0, totalHeight - viewportHeight);
    this.blacklistModalScrollOffset = clamp(this.blacklistModalScrollOffset, 0, this.blacklistModalMaxScroll);
    graphics.fill(this.blacklistListLeft, this.blacklistListTop, this.blacklistListRight, this.blacklistListBottom, 1141641495);
    graphics.fill(this.blacklistListLeft, this.blacklistListTop, this.blacklistListRight, this.blacklistListTop + 1, 1430145621);
    graphics.fill(this.blacklistListLeft, this.blacklistListBottom - 1, this.blacklistListRight, this.blacklistListBottom, 1430145621);
    int actionEnableWidth = 66;
    int actionDualWidth = 66;
    int actionGap = 6;
    int contentRight = this.blacklistListRight - 6;
    int dualLeft = contentRight - actionDualWidth;
    int enableLeft = dualLeft - actionGap - actionEnableWidth;
    boolean bulkEnableOn = this.allFilteredEnabled();
    boolean bulkDualOn = this.allFilteredDual();
    int bulkTop = this.blacklistListTop - this.blacklistModalScrollOffset;
    int bulkBottom = bulkTop + 22;
    if (bulkBottom > this.blacklistListTop && bulkTop < this.blacklistListBottom) {
      graphics.fill(this.blacklistListLeft + 1, bulkTop, this.blacklistListRight - 1, bulkBottom, 859064927);
      String bulkLabel = I18n.translate("ru.method.linkenvisuals.punchy.config.blacklist.bulk", new Object[0]);
      if (bulkLabel == null || bulkLabel.isBlank() || bulkLabel.equals("ru.method.linkenvisuals.punchy.config.blacklist.bulk")) {
        bulkLabel = "Acoes em massa (filtro atual)";
      }

      graphics.drawTextWithShadow(this.textRenderer, bulkLabel, this.blacklistListLeft + 8, bulkTop + 7, -1);
      this.drawBlacklistActionButton(
        graphics,
        enableLeft,
        bulkTop + 2,
        enableLeft + actionEnableWidth,
        bulkBottom - 2,
        this.isMouseInside(mouseX, mouseY, enableLeft, bulkTop + 2, enableLeft + actionEnableWidth, bulkBottom - 2),
        bulkEnableOn,
        this.blacklistFilteredEntries.isEmpty(),
        this.blacklistEnableLabel(bulkEnableOn)
      );
      this.blacklistEnableHitboxes
        .add(new PunchyConfigScreen.BlacklistHitbox(enableLeft, bulkTop + 2, enableLeft + actionEnableWidth, bulkBottom - 2, "__bulk_enable__"));
      this.drawBlacklistActionButton(
        graphics,
        dualLeft,
        bulkTop + 2,
        dualLeft + actionDualWidth,
        bulkBottom - 2,
        this.isMouseInside(mouseX, mouseY, dualLeft, bulkTop + 2, dualLeft + actionDualWidth, bulkBottom - 2),
        bulkDualOn,
        this.blacklistFilteredEntries.isEmpty(),
        this.blacklistDualShortLabel(bulkDualOn)
      );
      this.blacklistDualHitboxes
        .add(new PunchyConfigScreen.BlacklistHitbox(dualLeft, bulkTop + 2, dualLeft + actionDualWidth, bulkBottom - 2, "__bulk_dual__"));
    }

    for (int i = 0; i < this.blacklistFilteredEntries.size(); i++) {
      int rowTop = this.blacklistListTop + (i + 1) * 22 - this.blacklistModalScrollOffset;
      int rowBottom = rowTop + 22;
      if (rowBottom > this.blacklistListTop && rowTop < this.blacklistListBottom) {
        PunchyConfigScreen.BlacklistCatalogEntry entry = this.blacklistFilteredEntries.get(i);
        boolean enabled = this.isBlacklistEnabled(entry.id);
        boolean dual = this.isBlacklistDualHanded(entry.id);
        int rowFill = (i & 1) == 0 ? 706553648 : 438118192;
        graphics.fill(this.blacklistListLeft + 1, rowTop, this.blacklistListRight - 1, rowBottom, rowFill);
        if (enabled) {
          graphics.fill(this.blacklistListLeft + 1, rowTop, this.blacklistListLeft + 3, rowBottom, -9713270);
        }

        int iconY = rowTop + Math.max(0, 3);
        graphics.drawItem(entry.icon, this.blacklistListLeft + 5, iconY);
        int textX = this.blacklistListLeft + 25;
        graphics.drawTextWithShadow(this.textRenderer, entry.displayName, textX, rowTop + 3, -1);
        graphics.drawTextWithShadow(this.textRenderer, entry.id, textX, rowTop + 12, -7429710);
        this.drawBlacklistActionButton(
          graphics,
          enableLeft,
          rowTop + 2,
          enableLeft + actionEnableWidth,
          rowBottom - 2,
          this.isMouseInside(mouseX, mouseY, enableLeft, rowTop + 2, enableLeft + actionEnableWidth, rowBottom - 2),
          enabled,
          false,
          this.blacklistEnableLabel(enabled)
        );
        this.blacklistEnableHitboxes
          .add(new PunchyConfigScreen.BlacklistHitbox(enableLeft, rowTop + 2, enableLeft + actionEnableWidth, rowBottom - 2, entry.id));
        this.drawBlacklistActionButton(
          graphics,
          dualLeft,
          rowTop + 2,
          dualLeft + actionDualWidth,
          rowBottom - 2,
          this.isMouseInside(mouseX, mouseY, dualLeft, rowTop + 2, dualLeft + actionDualWidth, rowBottom - 2),
          dual,
          false,
          this.blacklistDualShortLabel(dual)
        );
        this.blacklistDualHitboxes.add(new PunchyConfigScreen.BlacklistHitbox(dualLeft, rowTop + 2, dualLeft + actionDualWidth, rowBottom - 2, entry.id));
      }
    }

    if (this.blacklistModalMaxScroll > 0) {
      int barWidth = 4;
      int barX = this.blacklistListRight - barWidth;
      int barTop = this.blacklistListTop;
      int barBottom = this.blacklistListBottom;
      int trackHeight = Math.max(1, barBottom - barTop);
      int thumbHeight = Math.max(10, Math.round(trackHeight * ((float)viewportHeight / totalHeight)));
      int thumbMax = trackHeight - thumbHeight;
      int thumbOffset = this.blacklistModalMaxScroll == 0 ? 0 : Math.round(thumbMax * ((float)this.blacklistModalScrollOffset / this.blacklistModalMaxScroll));
      graphics.fill(barX, barTop, barX + barWidth, barBottom, -1442840576);
      graphics.fill(barX, barTop + thumbOffset, barX + barWidth, Math.min(barBottom, barTop + thumbOffset + thumbHeight), -1);
    }

    String resetLabel = I18n.translate("ru.method.linkenvisuals.punchy.config.reset", new Object[0]);
    if (resetLabel == null || resetLabel.isBlank() || resetLabel.equals("ru.method.linkenvisuals.punchy.config.reset")) {
      resetLabel = "Reset";
    }

    String doneLabel = I18n.translate("gui.done", new Object[0]);
    if (doneLabel == null || doneLabel.isBlank() || doneLabel.equals("gui.done")) {
      doneLabel = "Done";
    }

    this.drawBlacklistFooterButton(
      graphics,
      this.blacklistResetButtonLeft,
      this.blacklistResetButtonTop,
      this.blacklistResetButtonRight,
      this.blacklistResetButtonBottom,
      this.isMouseInside(
        mouseX, mouseY, this.blacklistResetButtonLeft, this.blacklistResetButtonTop, this.blacklistResetButtonRight, this.blacklistResetButtonBottom
      ),
      true,
      resetLabel
    );
    this.drawBlacklistFooterButton(
      graphics,
      this.blacklistDoneButtonLeft,
      this.blacklistDoneButtonTop,
      this.blacklistDoneButtonRight,
      this.blacklistDoneButtonBottom,
      this.isMouseInside(
        mouseX, mouseY, this.blacklistDoneButtonLeft, this.blacklistDoneButtonTop, this.blacklistDoneButtonRight, this.blacklistDoneButtonBottom
      ),
      false,
      doneLabel
    );
  }

  private void drawBlacklistActionButton(
    DrawContext graphics, int left, int top, int right, int bottom, boolean hovered, boolean activeState, boolean disabled, String label
  ) {
    int fill;
    int border;
    int textColor;
    if (disabled) {
      fill = -14801620;
      border = -12694955;
      textColor = -8483429;
    } else if (activeState) {
      fill = hovered ? -13994943 : -14393546;
      border = -8662895;
      textColor = -1;
    } else {
      fill = hovered ? -12958126 : -13682107;
      border = -7429710;
      textColor = -1;
    }

    graphics.fill(left, top, right, bottom, fill);
    graphics.fill(left, top, right, top + 1, border);
    graphics.fill(left, bottom - 1, right, bottom, border);
    graphics.fill(left, top, left + 1, bottom, border);
    graphics.fill(right - 1, top, right, bottom, border);
    int textX = left + (right - left - this.textRenderer.getWidth(label)) / 2;
    int textY = top + (bottom - top - 8) / 2;
    graphics.drawTextWithShadow(this.textRenderer, label, textX, textY, textColor);
  }

  private void drawBlacklistFooterButton(DrawContext graphics, int left, int top, int right, int bottom, boolean hovered, boolean destructive, String label) {
    int fill = destructive ? (hovered ? -7459282 : -9690590) : (hovered ? -12958126 : -13682107);
    int border = destructive ? -3048067 : -7429710;
    graphics.fill(left, top, right, bottom, fill);
    graphics.fill(left, top, right, top + 1, border);
    graphics.fill(left, bottom - 1, right, bottom, border);
    graphics.fill(left, top, left + 1, bottom, border);
    graphics.fill(right - 1, top, right, bottom, border);
    int textX = left + (right - left - this.textRenderer.getWidth(label)) / 2;
    int textY = top + (bottom - top - 8) / 2;
    graphics.drawTextWithShadow(this.textRenderer, label, textX, textY, -1);
  }

  private boolean handleBlacklistScroll(double mouseX, double mouseY, double scrollDelta) {
    if (this.tab != PunchyConfigScreen.Tab.BLACKLIST) {
      return false;
    } else if (this.blacklistEntryButtons.isEmpty()) {
      return false;
    } else {
      int viewTop = this.blacklistListStartY;
      int viewBottom = this.blacklistListStartY + this.blacklistViewportHeight;
      if (mouseX < this.blacklistHelpX || mouseX > this.blacklistHelpX + this.blacklistHelpWidth) {
        return false;
      } else if (!(mouseY < viewTop) && !(mouseY > viewBottom)) {
        int totalHeight = this.blacklistEntryButtons.size() * this.blacklistEntryHeight - 6;
        int maxScroll = Math.max(0, totalHeight - this.blacklistViewportHeight);
        if (maxScroll <= 0) {
          return false;
        } else {
          int deltaPixels = (int)Math.round(scrollDelta * this.blacklistEntryHeight);
          this.blacklistScrollOffset = clamp(this.blacklistScrollOffset - deltaPixels, 0, maxScroll);
          this.updateBlacklistScroll();
          return true;
        }
      } else {
        return false;
      }
    }
  }

  private void updateBlacklistScroll() {
    int viewTop = this.blacklistListStartY;
    int viewBottom = this.blacklistListStartY + this.blacklistViewportHeight;

    for (int i = 0; i < this.blacklistEntryButtons.size(); i++) {
      int y = this.blacklistListStartY + i * this.blacklistEntryHeight - this.blacklistScrollOffset;
      ButtonWidget label = this.blacklistEntryButtons.get(i);
      ButtonWidget dual = this.blacklistDualButtons.get(i);
      ButtonWidget remove = this.blacklistRemoveButtons.get(i);
      label.setY(y);
      dual.setY(y);
      remove.setY(y);
      boolean visible = y + 20 > viewTop && y < viewBottom;
      label.visible = visible;
      dual.visible = visible;
      remove.visible = visible;
      label.active = visible;
      dual.active = visible;
      remove.active = visible;
    }
  }

  private boolean isMouseOverBlacklistScrollbar(double mouseX, double mouseY) {
    int totalHeight = this.blacklistEntryButtons.size() * this.blacklistEntryHeight - 6;
    int maxScroll = Math.max(0, totalHeight - this.blacklistViewportHeight);
    if (this.tab == PunchyConfigScreen.Tab.BLACKLIST && maxScroll > 0 && this.blacklistViewportHeight > 0) {
      int barWidth = 4;
      int barX = this.blacklistHelpX + this.blacklistHelpWidth - barWidth;
      return this.isMouseInside(mouseX, mouseY, barX, this.blacklistListStartY, barX + barWidth, this.blacklistListStartY + this.blacklistViewportHeight);
    } else {
      return false;
    }
  }

  private void updateBlacklistScrollFromMouse(double mouseY) {
    int totalHeight = this.blacklistEntryButtons.size() * this.blacklistEntryHeight - 6;
    int maxScroll = Math.max(0, totalHeight - this.blacklistViewportHeight);
    if (maxScroll > 0 && this.blacklistViewportHeight > 0) {
      int barTop = this.blacklistListStartY;
      int barBottom = this.blacklistListStartY + this.blacklistViewportHeight;
      int track = Math.max(1, barBottom - barTop);
      double ratio = (mouseY - barTop) / track;
      this.blacklistScrollOffset = clamp((int)Math.round(ratio * maxScroll), 0, maxScroll);
      this.updateBlacklistScroll();
    }
  }

  private boolean isBlacklistDualHanded(String entry) {
    return entry != null && !entry.isBlank() && this.data.blacklistApplyDualHanded != null
      ? Boolean.TRUE.equals(this.data.blacklistApplyDualHanded.get(entry))
      : false;
  }

  private void setBlacklistDualHanded(String entry, boolean value) {
    if (entry != null && !entry.isBlank()) {
      if (this.data.blacklistApplyDualHanded == null) {
        this.data.blacklistApplyDualHanded = new LinkedHashMap<>();
      }

      this.data.blacklistApplyDualHanded.put(entry, value);
    }
  }

  private Text blacklistDualLabel(boolean value) {
    return Text.translatable("ru.method.linkenvisuals.punchy.config.blacklist.dual_handed.short")
      .append(Text.literal(": "))
      .append(Text.translatable(value ? "punchy.toggle.on" : "punchy.toggle.off"));
  }

  private String blacklistEnableLabel(boolean enabled) {
    String label = I18n.translate("ru.method.linkenvisuals.punchy.config.blacklist.enable", new Object[0]);
    if (label == null || label.isBlank() || label.equals("ru.method.linkenvisuals.punchy.config.blacklist.enable")) {
      label = "Enable";
    }

    String state = I18n.translate(enabled ? "punchy.toggle.on" : "punchy.toggle.off", new Object[0]);
    if (state == null || state.isBlank() || state.equals(enabled ? "punchy.toggle.on" : "punchy.toggle.off")) {
      state = enabled ? "On" : "Off";
    }

    return label + ": " + state;
  }

  private String blacklistDualShortLabel(boolean enabled) {
    String label = Text.translatable("ru.method.linkenvisuals.punchy.config.blacklist.dual_handed.short").getString();
    if (label == null || label.isBlank() || label.equals("ru.method.linkenvisuals.punchy.config.blacklist.dual_handed.short")) {
      label = "Dual";
    }

    String state = I18n.translate(enabled ? "punchy.toggle.on" : "punchy.toggle.off", new Object[0]);
    if (state == null || state.isBlank() || state.equals(enabled ? "punchy.toggle.on" : "punchy.toggle.off")) {
      state = enabled ? "On" : "Off";
    }

    return label + ": " + state;
  }

  private boolean handleAnimationScroll(double mouseX, double mouseY, double scrollDelta) {
    if (this.animationRowCount > 0 && this.animationViewportHeight > 0) {
      int viewTop = this.animationListStartY;
      int viewBottom = this.animationListStartY + this.animationViewportHeight;
      int viewLeft = this.dividerX + 16;
      int viewRight = viewLeft + this.contentPanelWidth;
      if (mouseX < viewLeft || mouseX > viewRight) {
        return false;
      } else if (!(mouseY < viewTop) && !(mouseY > viewBottom)) {
        int totalHeight = this.animationRowCount * this.animationEntryHeight - 6;
        int maxScroll = Math.max(0, totalHeight - this.animationViewportHeight);
        if (maxScroll <= 0) {
          return false;
        } else {
          int deltaPixels = (int)Math.round(scrollDelta * this.animationEntryHeight);
          this.animationScrollOffset = clamp(this.animationScrollOffset - deltaPixels, 0, maxScroll);
          this.updateAnimationScroll();
          return true;
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private boolean isMouseOverAnimationScrollbar(double mouseX, double mouseY) {
    int totalHeight = this.animationRowCount * this.animationEntryHeight - 6;
    int maxScroll = Math.max(0, totalHeight - this.animationViewportHeight);
    if (maxScroll > 0 && this.animationViewportHeight > 0) {
      int barWidth = 4;
      int barX = Math.max(this.centerPanelLeft + 2, this.centerPanelRight - 7);
      return this.isMouseInside(mouseX, mouseY, barX, this.animationListStartY, barX + barWidth, this.animationListStartY + this.animationViewportHeight);
    } else {
      return false;
    }
  }

  private void updateAnimationScrollFromMouse(double mouseY) {
    int totalHeight = this.animationRowCount * this.animationEntryHeight - 6;
    int maxScroll = Math.max(0, totalHeight - this.animationViewportHeight);
    if (maxScroll > 0 && this.animationViewportHeight > 0) {
      int barTop = this.animationListStartY;
      int barBottom = this.animationListStartY + this.animationViewportHeight;
      int track = Math.max(1, barBottom - barTop);
      double ratio = (mouseY - barTop) / track;
      this.animationScrollOffset = clamp((int)Math.round(ratio * maxScroll), 0, maxScroll);
      this.updateAnimationScroll();
    }
  }

  private void updateAnimationScroll() {
    int viewTop = this.animationListStartY;
    int viewBottom = this.animationListStartY + this.animationViewportHeight;

    for (int i = 0; i < this.animationWidgets.size(); i++) {
      ClickableWidget widget = this.animationWidgets.get(i);
      int baseY = this.animationWidgetBaseY.get(i);
      int y = baseY - this.animationScrollOffset;
      widget.setY(y);
      int widgetHeight = Math.max(20, widget.getHeight());
      boolean visible = y >= viewTop && y < viewBottom && y + widgetHeight <= viewBottom;
      widget.visible = visible;
      widget.active = visible;
    }
  }

  private static int clamp(int value, int min, int max) {
    return Math.max(min, Math.min(max, value));
  }

  private static List<OrderedText> splitHelpText(String text, int maxChars) {
    List<OrderedText> lines = new ArrayList<>();
    if (text != null && !text.isBlank()) {
      String[] words = text.split("\\s+");
      StringBuilder line = new StringBuilder();

      for (String word : words) {
        if (line.length() == 0) {
          line.append(word);
        } else if (line.length() + 1 + word.length() > maxChars) {
          lines.add(OrderedText.styledForwardsVisitedString(line.toString(), Style.EMPTY));
          line.setLength(0);
          line.append(word);
        } else {
          line.append(' ').append(word);
        }
      }

      if (line.length() > 0) {
        lines.add(OrderedText.styledForwardsVisitedString(line.toString(), Style.EMPTY));
      }

      return lines;
    } else {
      return lines;
    }
  }

  private static final class AnimationSpeedSlider extends PunchyConfigScreen.StyledConfigSlider {
    private final PunchyConfig.Data data;

    private AnimationSpeedSlider(int x, int y, int width, int height, PunchyConfig.Data data) {
      super(x, y, width, height, Text.empty(), toSliderValue(data.animationSpeed));
      this.data = data;
      this.updateMessage();
    }

    protected void updateMessage() {
      float speed = sliderToSpeed(this.value);
      String formatted = String.format(Locale.ROOT, "%.1f", speed);
      this.setMessage(
        Text.translatable("ru.method.linkenvisuals.punchy.config.option.animation_speed").append(Text.literal(": ")).append(Text.literal(formatted))
      );
    }

    @Override
    protected String sliderLabel() {
      return Text.translatable("ru.method.linkenvisuals.punchy.config.option.animation_speed").getString();
    }

    @Override
    protected String sliderValueText() {
      return String.format(Locale.ROOT, "%.1f", sliderToSpeed(this.value));
    }

    protected void applyValue() {
      float speed = sliderToSpeed(this.value);
      speed = Math.round(speed * 10.0F) / 10.0F;
      this.data.animationSpeed = speed;
      PunchyAnimationManager.setAnimationSpeed(speed);
    }

    private void setSpeed(float speed) {
      this.value = toSliderValue(speed);
      this.updateMessage();
    }

    private static double toSliderValue(float speed) {
      float min = 0.5F;
      float max = 7.0F;
      return (speed - min) / (max - min);
    }

    private static float sliderToSpeed(double sliderValue) {
      float min = 0.5F;
      float max = 7.0F;
      float clamped = (float)Math.min(1.0, Math.max(0.0, sliderValue));
      return min + (max - min) * clamped;
    }
  }

  private static final class BlacklistCatalogEntry {
    private final String id;
    private final String namespace;
    private final String displayName;
    private final String searchName;
    private final ItemStack icon;

    private BlacklistCatalogEntry(String id, String namespace, String displayName, String searchName, ItemStack icon) {
      this.id = id;
      this.namespace = namespace;
      this.displayName = displayName;
      this.searchName = searchName;
      this.icon = icon;
    }
  }

  private static final class BlacklistHitbox {
    private final int left;
    private final int top;
    private final int right;
    private final int bottom;
    private final String key;

    private BlacklistHitbox(int left, int top, int right, int bottom, String key) {
      this.left = left;
      this.top = top;
      this.right = right;
      this.bottom = bottom;
      this.key = key;
    }
  }

  private static final class BlacklistModFilter {
    private final String namespace;
    private final String displayName;

    private BlacklistModFilter(String namespace, String displayName) {
      this.namespace = namespace;
      this.displayName = displayName;
    }
  }

  private static final class FirstPersonHidePitchSlider extends PunchyConfigScreen.StyledConfigSlider {
    private final PunchyConfig.Data data;

    private FirstPersonHidePitchSlider(int x, int y, int width, int height, PunchyConfig.Data data) {
      super(x, y, width, height, Text.empty(), toSliderValue(data.firstPersonModelHidePitch));
      this.data = data;
      this.updateMessage();
    }

    protected void updateMessage() {
      float pitch = sliderToPitch(this.value);
      String formatted = valueText(pitch);
      this.setMessage(
        Text.translatable("ru.method.linkenvisuals.punchy.config.option.firstperson_hide_pitch").append(Text.literal(": ")).append(Text.literal(formatted))
      );
    }

    @Override
    protected String sliderLabel() {
      return Text.translatable("ru.method.linkenvisuals.punchy.config.option.firstperson_hide_pitch").getString();
    }

    @Override
    protected String sliderValueText() {
      return valueText(sliderToPitch(this.value));
    }

    @Override
    protected String sliderReservedValueText() {
      return "never";
    }

    protected void applyValue() {
      float pitch = sliderToPitch(this.value);
      pitch = Math.round(pitch);
      this.data.firstPersonModelHidePitch = pitch;
    }

    private static String valueText(float pitch) {
      return pitch > 85.0F ? "never" : String.format(Locale.ROOT, "%.0f", pitch);
    }

    private void setPitch(float pitch) {
      this.value = toSliderValue(pitch);
      this.updateMessage();
    }

    private static double toSliderValue(float pitch) {
      float min = 0.0F;
      float max = 90.0F;
      return (pitch - min) / (max - min);
    }

    private static float sliderToPitch(double sliderValue) {
      float min = 0.0F;
      float max = 90.0F;
      float clamped = (float)Math.min(1.0, Math.max(0.0, sliderValue));
      return min + (max - min) * clamped;
    }
  }

  private static final class SprintArmSwingIntensitySlider extends PunchyConfigScreen.StyledConfigSlider {
    private final PunchyConfig.Data data;

    private SprintArmSwingIntensitySlider(int x, int y, int width, int height, PunchyConfig.Data data) {
      super(x, y, width, height, Text.empty(), toSliderValue(data.sprintArmSwingIntensity));
      this.data = data;
      this.updateMessage();
    }

    protected void updateMessage() {
      float intensity = sliderToIntensity(this.value);
      int percent = Math.round(intensity * 100.0F);
      this.setMessage(
        Text.translatable("ru.method.linkenvisuals.punchy.config.option.sprint_arm_swing_intensity")
          .append(Text.literal(": "))
          .append(Text.literal(percent + "%"))
      );
    }

    @Override
    protected String sliderLabel() {
      return Text.translatable("ru.method.linkenvisuals.punchy.config.option.sprint_arm_swing_intensity").getString();
    }

    @Override
    protected String sliderValueText() {
      int percent = Math.round(sliderToIntensity(this.value) * 100.0F);
      return percent + "%";
    }

    protected void applyValue() {
      float intensity = sliderToIntensity(this.value);
      intensity = Math.round(intensity * 100.0F) / 100.0F;
      this.data.sprintArmSwingIntensity = intensity;
      this.updateMessage();
    }

    private void setIntensity(float intensity) {
      this.value = toSliderValue(intensity);
      this.updateMessage();
    }

    private static double toSliderValue(float intensity) {
      float min = -1.0F;
      float max = 1.0F;
      return (intensity - min) / (max - min);
    }

    private static float sliderToIntensity(double sliderValue) {
      float min = -1.0F;
      float max = 1.0F;
      float clamped = (float)Math.min(1.0, Math.max(0.0, sliderValue));
      return min + (max - min) * clamped;
    }
  }

  private static final class SprintArmSwingSpeedSlider extends PunchyConfigScreen.StyledConfigSlider {
    private final PunchyConfig.Data data;

    private SprintArmSwingSpeedSlider(int x, int y, int width, int height, PunchyConfig.Data data) {
      super(x, y, width, height, Text.empty(), toSliderValue(data.sprintArmSwingSpeed));
      this.data = data;
      this.updateMessage();
    }

    protected void updateMessage() {
      float speed = sliderToSpeed(this.value);
      int percent = Math.round(speed * 100.0F);
      Text label = Text.translatable("ru.method.linkenvisuals.punchy.config.option.sprint_arm_swing_speed");
      Text valueLabel = Text.literal(percent + "%");
      this.setMessage(label.copy().append(": ").append(valueLabel));
    }

    @Override
    protected String sliderLabel() {
      return Text.translatable("ru.method.linkenvisuals.punchy.config.option.sprint_arm_swing_speed").getString();
    }

    @Override
    protected String sliderValueText() {
      int percent = Math.round(sliderToSpeed(this.value) * 100.0F);
      return percent + "%";
    }

    protected void applyValue() {
      float speed = sliderToSpeed(this.value);
      this.data.sprintArmSwingSpeed = speed;
    }

    private void setSpeed(float speed) {
      this.value = toSliderValue(speed);
      this.updateMessage();
    }

    private static double toSliderValue(float speed) {
      return MathHelper.clamp((speed - -1.0F) / 2.0F, 0.0, 1.0);
    }

    private static float sliderToSpeed(double sliderValue) {
      float value = (float)sliderValue;
      return -1.0F + value * 2.0F;
    }
  }

  private abstract static class StyledConfigSlider extends SliderWidget {
    protected StyledConfigSlider(int x, int y, int width, int height, Text message, double value) {
      super(x, y, width, height, message, value);
    }

    protected abstract String sliderLabel();

    protected abstract String sliderValueText();

    protected String sliderReservedValueText() {
      return this.sliderValueText();
    }

    protected void drawStyled(DrawContext graphics, int mouseX, int mouseY) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (this.visible && mc != null && mc.textRenderer != null) {
        int left = this.getX();
        int top = this.getY();
        int right = left + this.getWidth();
        int bottom = top + this.getHeight();
        boolean hovered = mouseX >= left && mouseX < right && mouseY >= top && mouseY < bottom;
        boolean focused = this.isFocused();
        String label = this.sliderLabel();
        String valueText = this.sliderValueText();
        String reservedValueText = this.sliderReservedValueText();
        int textY = top + (this.getHeight() - 8) / 2;
        int labelX = left + 10;
        int valueX = right - 10 - mc.textRenderer.getWidth(valueText);
        int reservedValueX = right - 10 - mc.textRenderer.getWidth(reservedValueText);
        int maxLabelWidth = Math.max(10, reservedValueX - labelX - 16);
        String clippedLabel = mc.textRenderer.trimToWidth(label, maxLabelWidth);
        int trackLeft = labelX + mc.textRenderer.getWidth(clippedLabel) + 10;
        int trackRight = reservedValueX - 8;
        if (trackRight <= trackLeft + 12) {
          trackLeft = left + 8;
          trackRight = right - 8;
        }

        int trackWidth = Math.max(1, trackRight - trackLeft);
        int fill;
        int border;
        int textColor;
        if (!this.active) {
          fill = -14801620;
          border = -12694955;
          textColor = -8483429;
        } else if (!focused && !hovered) {
          fill = -13682107;
          border = -7429710;
          textColor = -1;
        } else {
          fill = -12958126;
          border = -3048067;
          textColor = -1;
        }

        graphics.fill(left, top, right, bottom, fill);
        graphics.fill(left, top, right, top + 1, border);
        graphics.fill(left, bottom - 1, right, bottom, border);
        graphics.fill(left, top, left + 1, bottom, border);
        graphics.fill(right - 1, top, right, bottom, border);
        int trackTop = top + this.getHeight() / 2 - 2;
        int trackBottom = trackTop + 4;
        graphics.fill(trackLeft, trackTop, trackRight, trackBottom, -1441719774);
        int knobWidth = 8;
        int knobTravel = Math.max(0, trackWidth - knobWidth);
        int knobLeft = trackLeft + (int)Math.round(this.value * knobTravel);
        int knobRight = knobLeft + knobWidth;
        int fillRight = knobLeft + knobWidth / 2;
        graphics.fill(trackLeft, trackTop, fillRight, trackBottom, -7459282);
        int knobFill = !this.active ? -11641751 : (!focused && !hovered ? -7709604 : -3048067);
        graphics.fill(knobLeft, top + 2, knobRight, bottom - 2, knobFill);
        graphics.fill(knobLeft, top + 2, knobRight, top + 3, -4732456);
        graphics.fill(knobLeft, bottom - 3, knobRight, bottom - 2, -14404542);
        graphics.drawTextWithShadow(mc.textRenderer, clippedLabel, labelX, textY, textColor);
        graphics.drawTextWithShadow(mc.textRenderer, valueText, valueX, textY, textColor);
      }
    }
  }

  private static enum Tab {
    SUPPORT("ru.method.linkenvisuals.punchy.config.tab.support"),
    BLACKLIST("ru.method.linkenvisuals.punchy.config.tab.blacklist"),
    RENDERING("ru.method.linkenvisuals.punchy.config.tab.rendering"),
    ANIMATION("ru.method.linkenvisuals.punchy.config.tab.animation"),
    PHYSICS("ru.method.linkenvisuals.punchy.config.tab.physics"),
    MODELS("ru.method.linkenvisuals.punchy.config.tab.models"),
    COMPAT("ru.method.linkenvisuals.punchy.config.tab.compat");

    private final String labelKey;

    private Tab(String labelKey) {
      this.labelKey = labelKey;
    }
  }
}
