package ru.method.linkenvisuals.punchy.client.tuning;

import java.awt.Desktop;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.renderer.layer.VanillaFirstPersonItemLayer;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public final class MixThePacksScreen extends Screen {
  private static final int ROW_HEIGHT = 20;
  private static final int ROW_SPACING = 4;
  private static final int ROW_STEP = 24;
  private static final int SCROLLBAR_WIDTH = 4;
  private static final int SCROLLBAR_GAP = 6;
  private static final int SCROLLBAR_RESERVE = 10;
  private static final int EXPANDED_CHILD_INSET = 10;
  private static final int MAX_PROFILE_ROWS = 6;
  private static final int PROFILE_ROW_HEIGHT = 14;
  private static final int PANEL_GAP = 12;
  private final Screen parent;
  private final Set<String> expandedSlots = new HashSet<>();
  private final List<MixThePacksScreen.RowEntry> rows = new ArrayList<>();
  private final List<Integer> rowBaseY = new ArrayList<>();
  private final List<ClickableWidget> rowWidgets = new ArrayList<>();
  private final List<ButtonWidget> profileRowButtons = new ArrayList<>();
  private List<String> profiles = List.of();
  private ButtonWidget doneButton;
  private ButtonWidget resetOrderButton;
  private TextFieldWidget filterBox;
  private TextFieldWidget profileNameBox;
  private ButtonWidget saveProfileButton;
  private ButtonWidget loadProfileButton;
  private ButtonWidget deleteProfileButton;
  private ButtonWidget openProfilesButton;
  private int selectedProfile = -1;
  private int profileListScroll = 0;
  private String statusMessage = "";
  private int scrollOffset = 0;
  private int maxScroll = 0;
  private int listLeft = 0;
  private int listRight = 0;
  private int listTop = 0;
  private int listBottom = 0;
  private int containerLeft = 0;
  private int containerTop = 0;
  private int containerRight = 0;
  private int containerBottom = 0;
  private int selectorWidth = 0;
  private int rowWidth = 0;
  private int profilePanelX = 0;
  private int profilePanelW = 0;
  private int listTitleX = 0;
  private int listTitleY = 0;
  private int profilePanelTop = 0;
  private int profilesTitleX = 0;
  private int profilesTitleY = 0;
  private int profileListX = 0;
  private int profileListY = 0;
  private int profileListW = 0;
  private int profileListH = 0;
  private int profileVisibleRows = 6;
  private int profilePanelScroll = 0;
  private int profilePanelMaxScroll = 0;
  private int footerRowY = 0;
  private boolean compactLayout = false;
  private String filterText = "";
  private boolean hasUnsavedProfileChanges = false;
  private PunchyConfig.Data mixSessionBaseline = null;
  private boolean initializedOnce = false;
  private final Map<String, String> stagedPackSelections = new LinkedHashMap<>();
  private final Map<String, String> stagedPackTypeSelections = new LinkedHashMap<>();
  private final Map<String, String> previewPackSelections = new LinkedHashMap<>();
  private final Map<String, String> previewPackTypeSelections = new LinkedHashMap<>();
  private boolean deleteProfileConfirmOpen = false;
  private String pendingDeleteProfileName = null;
  private int deleteModalLeft = 0;
  private int deleteModalTop = 0;
  private int deleteModalRight = 0;
  private int deleteModalBottom = 0;
  private int deleteConfirmButtonLeft = 0;
  private int deleteConfirmButtonTop = 0;
  private int deleteConfirmButtonRight = 0;
  private int deleteConfirmButtonBottom = 0;
  private int deleteCancelButtonLeft = 0;
  private int deleteCancelButtonTop = 0;
  private int deleteCancelButtonRight = 0;
  private int deleteCancelButtonBottom = 0;

  public MixThePacksScreen(Screen parent) {
    super(Text.translatable("punchy.mixpacks.title"));
    this.parent = parent;
  }

  protected void init() {
    this.clearChildren();
    this.rows.clear();
    this.rowBaseY.clear();
    this.rowWidgets.clear();
    this.profileRowButtons.clear();
    this.scrollOffset = 0;
    boolean preserveStagedChanges = this.initializedOnce && this.hasUnsavedProfileChanges;
    if (!preserveStagedChanges) {
      this.mixSessionBaseline = PunchyConfig.snapshot();
      this.hasUnsavedProfileChanges = false;
      this.initializeStagedSelectionsFromCurrent();
    }

    this.initializedOnce = true;
    int sidePadding = 24;
    int contentPadding = 14;
    int safeWidth = Math.max(420, this.width - sidePadding * 2);
    int safeHeight = Math.max(300, this.height - 24);
    int containerWidth = Math.min(760, safeWidth);
    int containerHeight = Math.min(266, safeHeight);
    containerWidth = Math.min(containerWidth, Math.max(1, this.width - 8));
    containerHeight = Math.min(containerHeight, Math.max(1, this.height - 8));
    this.containerLeft = (this.width - containerWidth) / 2;
    this.containerTop = (this.height - containerHeight) / 2;
    this.containerRight = this.containerLeft + containerWidth;
    this.containerBottom = this.containerTop + containerHeight;
    this.footerRowY = this.containerBottom - contentPadding - 20;
    this.profilePanelW = MathHelper.clamp(containerWidth / 3, 220, 300);
    int contentTop = this.containerTop + 12;
    int contentBottom = this.footerRowY - 8;
    int estimatedProfileHeight = 210;
    this.listLeft = this.containerLeft + contentPadding;
    int leftAreaWidth = containerWidth - this.profilePanelW - 12;
    this.compactLayout = leftAreaWidth < 300 || contentBottom - contentTop < estimatedProfileHeight;
    if (this.compactLayout) {
      this.profilePanelX = this.containerLeft + contentPadding;
      this.profilePanelW = containerWidth - contentPadding * 2;
      this.listRight = this.containerRight - contentPadding;
      this.listTop = contentTop;
      this.profilePanelTop = Math.max(contentTop + 120, contentBottom - estimatedProfileHeight);
      this.listBottom = this.profilePanelTop - 8;
      if (this.listBottom < this.listTop + 80) {
        this.listBottom = this.listTop + 80;
        this.profilePanelTop = this.listBottom + 8;
      }
    } else {
      this.profilePanelX = this.containerRight - contentPadding - this.profilePanelW;
      this.profilePanelTop = contentTop;
      this.listRight = this.profilePanelX - 12;
      this.listTop = contentTop;
      this.listBottom = contentBottom;
    }

    this.selectorWidth = Math.max(92, Math.min(150, Math.max(96, (this.listRight - this.listLeft) / 3)));
    this.rowWidth = Math.max(100, this.listRight - this.listLeft - this.selectorWidth - 6 - 10);
    this.listTitleX = this.listLeft;
    this.listTitleY = this.listTop - 14;
    this.filterBox = (TextFieldWidget)this.addDrawableChild(
      new TextFieldWidget(
        this.textRenderer, this.listLeft, this.listTop, this.rowWidth + 6 + this.selectorWidth, 20, Text.translatable("punchy.mixpacks.search")
      )
    );
    this.filterBox.setMaxLength(80);
    this.filterBox.setText(this.filterText == null ? "" : this.filterText);
    this.filterBox.setPlaceholder(Text.translatable("punchy.mixpacks.search"));
    this.filterBox.setChangedListener(value -> {
      this.filterText = value == null ? "" : value;
      this.rebuildRows();
    });
    this.listTop += 26;
    this.resetOrderButton = (ButtonWidget)this.addDrawableChild(
      ButtonWidget.builder(Text.translatable("punchy.mixpacks.reset_resourcepack_order"), button -> this.applyResetToResourcePackOrderAndUnloadProfile())
        .position(0, 0)
        .size(220, 20)
        .build()
    );
    this.doneButton = (ButtonWidget)this.addDrawableChild(
      ButtonWidget.builder(Text.translatable("gui.done"), button -> this.close())
        .position(0, 0)
        .size(this.profilePanelW, 20)
        .build()
    );
    this.initProfilesPanel();
    if (this.compactLayout) {
      int halfW = (this.profilePanelW - 4) / 2;
      this.resetOrderButton.setX(this.profilePanelX);
      this.resetOrderButton.setY(this.footerRowY);
      this.resetOrderButton.setWidth(halfW);
      this.doneButton.setX(this.profilePanelX + halfW + 4);
      this.doneButton.setY(this.footerRowY);
      this.doneButton.setWidth(this.profilePanelW - halfW - 4);
    } else {
      this.resetOrderButton.setX(this.listLeft);
      this.resetOrderButton.setY(this.footerRowY);
      this.resetOrderButton.setWidth(this.listRight - this.listLeft);
      this.doneButton.setX(this.profilePanelX);
      this.doneButton.setY(this.footerRowY);
      this.doneButton.setWidth(this.profilePanelW);
    }

    this.recalcProfilePanelScroll();
    this.refreshProfiles(true);
    this.rebuildRows();
    this.recalcDeleteConfirmLayout();
  }

  private void initProfilesPanel() {
    this.profilesTitleX = this.profilePanelX;
    this.profilesTitleY = this.profilePanelTop;
    this.profileListX = this.profilePanelX;
    this.profileListY = this.profilePanelTop;
    this.profileListW = this.profilePanelW;
    int openProfilesY = this.footerRowY - 24;
    int profileBottomLimit = openProfilesY - 8;
    int maxRowsFit = (profileBottomLimit - this.profilePanelTop - 66) / 14;
    this.profileVisibleRows = MathHelper.clamp(maxRowsFit, 2, 6);
    this.profileListH = this.profileVisibleRows * 14;
    this.profileNameBox = (TextFieldWidget)this.addDrawableChild(
      new TextFieldWidget(
        this.textRenderer,
        this.profilePanelX,
        this.profileListY + this.profileListH + 6,
        this.profilePanelW,
        20,
        Text.translatable("punchy.tuning.ui.profile_name")
      )
    );
    this.profileNameBox.setMaxLength(64);
    int halfW = (this.profilePanelW - 4) / 2;
    this.saveProfileButton = (ButtonWidget)this.addDrawableChild(
      ButtonWidget.builder(
          Text.translatable("punchy.tuning.ui.save_profile"),
          button -> {
            String name = this.profileNameBox.getText();
            if (name == null || name.isBlank()) {
              name = "mix_profile";
              this.profileNameBox.setText(name);
            }

            PunchyConfig.Data previous = PunchyConfig.snapshot();
            PunchyConfig.replaceAnimationPackSelections(this.stagedPackSelections, this.stagedPackTypeSelections, previous.mixSpecificForceOverride);
            boolean ok = MixProfileManager.saveCurrentAs(name);
            if (!ok) {
              PunchyConfig.replaceAnimationPackSelections(
                previous.animationPackSelections, previous.animationPackTypeSelections, previous.mixSpecificForceOverride
              );
            } else {
              PunchyAnimationManager.requestTuningReload();
            }

            this.statusMessage = ok
              ? Text.translatable("punchy.tuning.ui.status.profile_saved", new Object[]{name}).getString()
              : Text.translatable("punchy.tuning.ui.status.profile_save_failed").getString();
            if (ok) {
              this.hasUnsavedProfileChanges = false;
              this.mixSessionBaseline = PunchyConfig.snapshot();
              this.initializeStagedSelectionsFromCurrent();
            }

            this.refreshProfiles(true);
            this.rebuildRows();
          }
        )
        .position(this.profilePanelX, this.profileNameBox.getY() + 24)
        .size(halfW, 20)
        .build()
    );
    this.loadProfileButton = (ButtonWidget)this.addDrawableChild(
      ButtonWidget.builder(
          Text.translatable("punchy.tuning.ui.load_profile"),
          button -> {
            String name = this.selectedProfileName();
            boolean ok = name != null && MixProfileManager.loadProfile(name);
            this.statusMessage = ok
              ? Text.translatable("punchy.tuning.ui.status.profile_loaded", new Object[]{name}).getString()
              : Text.translatable("punchy.tuning.ui.status.profile_load_failed").getString();
            if (ok) {
              this.hasUnsavedProfileChanges = false;
              this.mixSessionBaseline = PunchyConfig.snapshot();
              this.initializeStagedSelectionsFromCurrent();
            }

            this.refreshProfiles(false);
            this.rebuildRows();
          }
        )
        .position(this.profilePanelX + halfW + 4, this.profileNameBox.getY() + 24)
        .size(this.profilePanelW - halfW - 4, 20)
        .build()
    );
    this.deleteProfileButton = (ButtonWidget)this.addDrawableChild(
      ButtonWidget.builder(Text.translatable("punchy.tuning.ui.delete_profile"), button -> this.openDeleteProfileConfirm())
        .position(this.profilePanelX, this.profileNameBox.getY() + 46)
        .size(this.profilePanelW, 20)
        .build()
    );
    this.openProfilesButton = (ButtonWidget)this.addDrawableChild(
      ButtonWidget.builder(
          Text.translatable("punchy.tuning.ui.open_profiles_folder"),
          button -> {
            boolean ok = this.openProfilesFolder();
            this.statusMessage = ok
              ? Text.translatable("punchy.tuning.ui.status.profiles_folder_opened").getString()
              : Text.translatable("punchy.tuning.ui.status.profiles_folder_open_failed").getString();
          }
        )
        .position(this.profilePanelX, openProfilesY)
        .size(this.profilePanelW, 20)
        .build()
    );

    for (int i = 0; i < this.profileVisibleRows; i++) {
      int row = i;
      ButtonWidget rowButton = (ButtonWidget)this.addDrawableChild(
        ButtonWidget.builder(Text.empty(), button -> this.selectProfileAtVisibleRow(row))
          .position(this.profileListX, this.profileListY + i * 14)
          .size(this.profileListW, 13)
          .build()
      );
      this.profileRowButtons.add(rowButton);
    }
  }

  public boolean shouldPause() {
    return false;
  }

  public void render(DrawContext graphics, int mouseX, int mouseY, float partialTick) {
    graphics.fill(0, 0, this.width, this.height, -1610612736);
    graphics.fill(this.containerLeft, this.containerTop, this.containerRight, this.containerBottom, -15657446);
    graphics.fill(this.containerLeft, this.containerTop, this.containerRight, this.containerTop + 1, -14011848);
    graphics.fill(this.containerLeft, this.containerBottom - 1, this.containerRight, this.containerBottom, -14011848);
    graphics.fill(this.containerLeft, this.containerTop, this.containerLeft + 1, this.containerBottom, -14011848);
    graphics.fill(this.containerRight - 1, this.containerTop, this.containerRight, this.containerBottom, -14011848);
    int sectionFill = 857944122;
    int sectionBorder = 1430145621;
    int sectionTop = (this.filterBox != null ? this.filterBox.getY() : this.listTop) - 6;
    int leftPanelLeft = this.listLeft - 4;
    int leftPanelRight = this.listRight + 4;
    int leftPanelBottom = this.resetOrderButton.getY() + this.resetOrderButton.getHeight() + 6;
    graphics.fill(leftPanelLeft, sectionTop, leftPanelRight, leftPanelBottom, sectionFill);
    graphics.fill(leftPanelLeft, sectionTop, leftPanelRight, sectionTop + 1, sectionBorder);
    graphics.fill(leftPanelLeft, leftPanelBottom - 1, leftPanelRight, leftPanelBottom, sectionBorder);
    graphics.fill(leftPanelLeft, sectionTop, leftPanelLeft + 1, leftPanelBottom, sectionBorder);
    graphics.fill(leftPanelRight - 1, sectionTop, leftPanelRight, leftPanelBottom, sectionBorder);
    int rightPanelLeft = this.profilePanelX - 4;
    int rightPanelRight = this.profilePanelX + this.profilePanelW + 4;
    int rightPanelBottom = this.doneButton.getY() + this.doneButton.getHeight() + 6;
    graphics.fill(rightPanelLeft, sectionTop, rightPanelRight, rightPanelBottom, sectionFill);
    graphics.fill(rightPanelLeft, sectionTop, rightPanelRight, sectionTop + 1, sectionBorder);
    graphics.fill(rightPanelLeft, rightPanelBottom - 1, rightPanelRight, rightPanelBottom, sectionBorder);
    graphics.fill(rightPanelLeft, sectionTop, rightPanelLeft + 1, rightPanelBottom, sectionBorder);
    graphics.fill(rightPanelRight - 1, sectionTop, rightPanelRight, rightPanelBottom, sectionBorder);
    graphics.fill(this.profileListX, this.profileListY, this.profileListX + this.profileListW, this.profileListY + this.profileListH, 1426985752);
    this.drawExpandedTypeGroups(graphics);
    List<ButtonWidget> styledButtons = new ArrayList<>();
    List<Text> originalMessages = new ArrayList<>();

    for (Element child : this.children()) {
      if (child instanceof ButtonWidget button && button.visible) {
        styledButtons.add(button);
        originalMessages.add(button.getMessage());
        button.setMessage(Text.empty());
      }
    }

    super.render(graphics, mouseX, mouseY, partialTick);

    for (int i = 0; i < styledButtons.size(); i++) {
      styledButtons.get(i).setMessage(originalMessages.get(i));
    }

    graphics.drawTextWithShadow(
      this.textRenderer, this.statusMessage == null ? "" : this.statusMessage, this.profilesTitleX, this.openProfilesButton.getY() - 12, 11075504
    );
    this.drawStyledButtons(graphics, mouseX, mouseY);
    this.drawRowIcons(graphics);
    this.drawScrollbar(graphics);
    this.drawDeleteProfileConfirmOverlay(graphics, mouseX, mouseY);
  }

  private void drawStyledButtons(DrawContext graphics, int mouseX, int mouseY) {
    for (ClickableWidget widget : this.rowWidgets) {
      if (widget instanceof ButtonWidget button) {
        this.drawBlacklistButtonStyle(graphics, button, mouseX, mouseY, false);
      }
    }

    for (ButtonWidget rowButton : this.profileRowButtons) {
      this.drawBlacklistButtonStyle(graphics, rowButton, mouseX, mouseY, false);
    }

    this.drawBlacklistButtonStyle(graphics, this.resetOrderButton, mouseX, mouseY, false);
    this.drawBlacklistButtonStyle(graphics, this.doneButton, mouseX, mouseY, false);
    this.drawBlacklistButtonStyle(graphics, this.saveProfileButton, mouseX, mouseY, false);
    this.drawBlacklistButtonStyle(graphics, this.loadProfileButton, mouseX, mouseY, false);
    this.drawBlacklistButtonStyle(graphics, this.deleteProfileButton, mouseX, mouseY, true);
    this.drawBlacklistButtonStyle(graphics, this.openProfilesButton, mouseX, mouseY, false);
  }

  private void drawBlacklistButtonStyle(DrawContext graphics, ButtonWidget button, int mouseX, int mouseY, boolean destructive) {
    if (button != null && button.visible) {
      int left = button.getX();
      int top = button.getY();
      int right = left + button.getWidth();
      int bottom = top + button.getHeight();
      boolean hovered = isMouseInside(mouseX, mouseY, left, top, right, bottom);
      boolean active = button.active;
      int fill;
      int border;
      int textColor;
      if (!active) {
        fill = -14801620;
        border = -12694955;
        textColor = -8483429;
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

  private void drawExpandedTypeGroups(DrawContext graphics) {
    if (!this.rows.isEmpty()) {
      int contentLeft = this.listLeft;
      int contentRight = this.listLeft + this.rowWidth + 6 + this.selectorWidth;
      int i = 0;

      while (i < this.rows.size()) {
        MixThePacksScreen.RowEntry row = this.rows.get(i);
        if (!row.child()) {
          i++;
        } else {
          String slotId = row.slotId();
          int end = i;

          while (true) {
            if (end + 1 < this.rows.size()) {
              MixThePacksScreen.RowEntry next = this.rows.get(end + 1);
              if (next.child() && slotId.equals(next.slotId())) {
                end++;
                continue;
              }
            }

            int startY = this.rowBaseY.get(i) - this.scrollOffset;
            int endY = this.rowBaseY.get(end) - this.scrollOffset + 20;
            int padX = 0;
            int padTop = 3;
            int padBottom = 3;
            int boxLeft = contentLeft - padX;
            int boxRight = contentRight + padX;
            int boxTop = Math.max(this.listTop, startY - padTop);
            int boxBottom = Math.min(this.listBottom, endY + padBottom);
            if (boxBottom > boxTop) {
              int fillColor = 856890146;
              int borderColor = -1439020458;
              graphics.fill(boxLeft, boxTop, boxRight, boxBottom, fillColor);
              graphics.fill(boxLeft, boxTop, boxRight, boxTop + 1, borderColor);
              graphics.fill(boxLeft, boxBottom - 1, boxRight, boxBottom, borderColor);
              graphics.fill(boxLeft, boxTop, boxLeft + 1, boxBottom, borderColor);
              graphics.fill(boxRight - 1, boxTop, boxRight, boxBottom, borderColor);
            }

            i = end + 1;
            break;
          }
        }
      }
    }
  }

  public boolean mouseClicked(double mouseX, double mouseY, int button) {
    if (!this.deleteProfileConfirmOpen) {
      if (button == 0 && this.isMouseOverList(mouseX, mouseY) && this.isMouseOverScrollBar(mouseX, mouseY)) {
        this.updateScrollFromMouse(mouseY);
        return true;
      } else {
        return super.mouseClicked(mouseX, mouseY, button);
      }
    } else {
      this.recalcDeleteConfirmLayout();
      if (button == 0 || button == 0) {
        if (isMouseInside(
          mouseX, mouseY, this.deleteConfirmButtonLeft, this.deleteConfirmButtonTop, this.deleteConfirmButtonRight, this.deleteConfirmButtonBottom
        )) {
          this.confirmDeleteProfile();
          return true;
        }

        if (isMouseInside(mouseX, mouseY, this.deleteCancelButtonLeft, this.deleteCancelButtonTop, this.deleteCancelButtonRight, this.deleteCancelButtonBottom)
          )
         {
          this.cancelDeleteProfileConfirm();
          return true;
        }

        if (!isMouseInside(mouseX, mouseY, this.deleteModalLeft, this.deleteModalTop, this.deleteModalRight, this.deleteModalBottom)) {
          this.cancelDeleteProfileConfirm();
          return true;
        }
      }

      return true;
    }
  }

  public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
    if (this.deleteProfileConfirmOpen) {
      return true;
    } else if (verticalAmount == 0.0) {
      return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    } else if (this.isMouseOverProfileList(mouseX, mouseY)) {
      int maxListScroll = Math.max(0, this.profiles.size() - this.profileVisibleRows);
      this.profileListScroll = MathHelper.clamp(this.profileListScroll - (int)Math.signum(verticalAmount), 0, maxListScroll);
      this.updateProfileRowButtons();
      return true;
    } else if (this.isMouseOverProfilePanel(mouseX, mouseY) && this.profilePanelMaxScroll > 0) {
      int delta = (int)Math.round(verticalAmount * 16.0);
      this.setProfilePanelScroll(MathHelper.clamp(this.profilePanelScroll - delta, 0, this.profilePanelMaxScroll));
      return true;
    } else if (this.isMouseOverList(mouseX, mouseY) && this.maxScroll > 0) {
      int delta = (int)Math.round(verticalAmount * 24.0);
      this.scrollOffset = MathHelper.clamp(this.scrollOffset - delta, 0, this.maxScroll);
      this.updateRowVisibility();
      return true;
    } else {
      return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }
  }

  public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
    if (this.deleteProfileConfirmOpen) {
      if (keyCode == 256) {
        this.cancelDeleteProfileConfirm();
        return true;
      } else if (keyCode != 257 && keyCode != 335) {
        return true;
      } else {
        this.confirmDeleteProfile();
        return true;
      }
    } else if (keyCode == 299) {
      this.close();
      return true;
    } else {
      return super.keyPressed(keyCode, scanCode, modifiers);
    }
  }

  public void close() {
    if (this.client != null) {
      if (this.deleteProfileConfirmOpen) {
        this.cancelDeleteProfileConfirm();
      } else if (!this.hasUnsavedProfileChanges) {
        this.client.setScreen(this.parent);
      } else {
        this.client
          .setScreen(
            new ConfirmScreen(
              confirmed -> {
                if (this.client != null) {
                  if (!confirmed) {
                    this.client.setScreen(this);
                  } else {
                    this.initializeStagedSelectionsFromCurrent();
                    this.hasUnsavedProfileChanges = false;
                    this.client.setScreen(this.parent);
                  }
                }
              },
              Text.translatable("punchy.tuning.ui.confirm_unsaved_profile.title"),
              Text.translatable("punchy.tuning.ui.confirm_unsaved_profile.message"),
              Text.translatable("punchy.tuning.ui.confirm_unsaved_profile.ignore_exit"),
              Text.translatable("punchy.tuning.ui.confirm_unsaved_profile.cancel")
            )
          );
      }
    }
  }

  private void recalcScroll() {
    int totalHeight = this.rows.isEmpty() ? 0 : this.rows.size() * 24 - 4;
    int viewport = Math.max(0, this.listBottom - this.listTop);
    this.maxScroll = Math.max(0, totalHeight - viewport);
    this.scrollOffset = MathHelper.clamp(this.scrollOffset, 0, this.maxScroll);
  }

  private void rebuildRows() {
    if (!this.rows.isEmpty()) {
      for (ClickableWidget widget : this.rowWidgets) {
        this.remove(widget);
      }
    }

    this.rows.clear();
    this.rowBaseY.clear();
    this.rowWidgets.clear();
    List<String> sourceSlotIds = PunchyAnimationManager.getMixPackAnimationNames();
    List<String> slotIds = sourceSlotIds == null ? new ArrayList<>() : new ArrayList<>(sourceSlotIds);
    String emptyHandSlotId = "kind:empty_hand";
    if (slotIds.remove(emptyHandSlotId)) {
      slotIds.add(0, emptyHandSlotId);
    }

    for (String slotId : slotIds) {
      if (this.matchesFilter(slotId)) {
        this.addMainRow(slotId);
      }
    }

    this.recalcScroll();
    this.updateRowVisibility();
  }

  private void addMainRow(String slotId) {
    List<PunchyAnimationManager.PackOption> options = PunchyAnimationManager.getMixPackOptions(slotId);
    String selectedId = this.stagedMainSelection(slotId);
    int index = selectedIndex(options, selectedId);
    int y = this.listTop + this.rows.size() * 24;
    String friendlyName = PunchyAnimationManager.getMixPackEntryLabel(slotId);
    if (friendlyName == null || friendlyName.isBlank()) {
      friendlyName = slotId;
    }

    ButtonWidget nameButton = (ButtonWidget)this.addDrawableChild(
      ButtonWidget.builder(Text.literal(friendlyName), button -> {}).position(this.listLeft, y).size(this.rowWidth, 20).build()
    );
    ButtonWidget selectorButton = (ButtonWidget)this.addDrawableChild(ButtonWidget.builder(Text.literal(optionLabel(options, index)), button -> {
      String current = this.stagedMainSelection(slotId);
      int currentIndex = selectedIndex(options, current);
      int nextIndex = options.isEmpty() ? -1 : (currentIndex + 1) % options.size();
      if (nextIndex >= 0) {
        PunchyAnimationManager.PackOption next = options.get(nextIndex);
        this.stageMainSelection(slotId, next.optionId());
        this.hasUnsavedProfileChanges = true;
        this.rebuildRows();
      }
    }).position(this.listLeft + this.rowWidth + 6, y).size(this.selectorWidth, 20).build());
    this.rows.add(new MixThePacksScreen.RowEntry(slotId, null, false, nameButton, selectorButton));
    this.rowBaseY.add(y);
    this.rowWidgets.add(nameButton);
    this.rowWidgets.add(selectorButton);
  }

  private boolean matchesFilter(String slotId) {
    if (this.filterText != null && !this.filterText.isBlank()) {
      String query = this.filterText.toLowerCase().trim();
      String slotKey = slotId == null ? "" : slotId.toLowerCase();
      String label = PunchyAnimationManager.getMixPackEntryLabel(slotId);
      String normalizedLabel = label == null ? "" : label.toLowerCase();
      return slotKey.contains(query) || normalizedLabel.contains(query);
    } else {
      return true;
    }
  }

  private void drawRowIcons(DrawContext graphics) {
    for (MixThePacksScreen.RowEntry row : this.rows) {
      if (row != null && !row.child() && row.nameButton().visible) {
        ItemStack stack = this.resolveDisplayStack(row.slotId());
        if (stack != null && !stack.isEmpty()) {
          ButtonWidget button = row.nameButton();
          int iconX = button.getX() + 5;
          int iconY = button.getY() + Math.max(0, (button.getHeight() - 16) / 2);
          graphics.drawItem(stack, iconX, iconY);
        }
      }
    }
  }

  private ItemStack resolveDisplayStack(String slotId) {
    if (slotId != null && !slotId.isBlank()) {
      if (slotId.startsWith("specific:")) {
        Identifier id = Identifier.tryParse(slotId.substring("specific:".length()));
        if (id != null) {
          Item item = Registries.ITEM.getOptionalValue(id).orElse(Items.AIR);
          if (item != Items.AIR) {
            return new ItemStack(item);
          }
        }
      }

      if (slotId.startsWith("kind:")) {
        String rawKind = slotId.substring("kind:".length()).trim();

        try {
          VanillaFirstPersonItemLayer.ToolKind kind = VanillaFirstPersonItemLayer.ToolKind.valueOf(rawKind.toUpperCase(Locale.ROOT));
          return this.representativeStack(kind);
        } catch (IllegalArgumentException var4) {
        }
      }

      return ItemStack.EMPTY;
    } else {
      return ItemStack.EMPTY;
    }
  }

  private ItemStack representativeStack(VanillaFirstPersonItemLayer.ToolKind kind) {
    Item item = switch (kind) {
      case EMPTY_HAND -> Items.AIR;
      case SWORD -> Items.DIAMOND_SWORD;
      case AXE -> Items.DIAMOND_AXE;
      case PICKAXE -> Items.DIAMOND_PICKAXE;
      case SHOVEL -> Items.DIAMOND_SHOVEL;
      case HOE -> Items.DIAMOND_HOE;
      case SPEAR -> this.resolveSpearDisplayItem();
      case TRIDENT -> Items.TRIDENT;
      case FOOD -> Items.COOKED_BEEF;
      case LANTERN -> Items.LANTERN;
      case CREATURE_BUCKET -> Items.AXOLOTL_BUCKET;
      case BUCKET -> Items.WATER_BUCKET;
      case MINECART -> Items.MINECART;
      case BOAT -> Items.OAK_BOAT;
      case BOW -> Items.BOW;
      case ARROW -> Items.ARROW;
      case CROSSBOW -> Items.CROSSBOW;
      case SHIELD -> Items.SHIELD;
      case FISHING_ROD -> Items.FISHING_ROD;
      case SPYGLASS -> Items.SPYGLASS;
      case FLINT -> Items.FLINT_AND_STEEL;
      case MACE -> Items.MACE;
      case TORCH -> Items.TORCH;
      case CHEST -> Items.CHEST;
      case BUTTON_PLATE -> Items.STONE_PRESSURE_PLATE;
      case TRAPDOOR -> Items.OAK_TRAPDOOR;
      case CARPET -> Items.RED_CARPET;
      case BED -> Items.RED_BED;
      case FULL_BLOCK, BLOCK, BUILDING_BLOCKS -> Items.STONE;
      case COLORED_BLOCKS -> Items.RED_WOOL;
      case NATURAL_BLOCKS -> Items.GRASS_BLOCK;
      case FUNCTIONAL_BLOCKS -> Items.CRAFTING_TABLE;
      case REDSTONE -> Items.REDSTONE;
      default -> Items.PAPER;
    };
    return item == Items.AIR ? ItemStack.EMPTY : new ItemStack(item);
  }

  private Item resolveSpearDisplayItem() {
    Identifier diamondSpearId = Identifier.tryParse("minecraft:diamond_spear");
    if (diamondSpearId != null) {
      Item diamondSpear = Registries.ITEM.getOptionalValue(diamondSpearId).orElse(Items.AIR);
      if (diamondSpear != Items.AIR) {
        return diamondSpear;
      }
    }

    Identifier spearId = Identifier.tryParse("minecraft:spear");
    if (spearId != null) {
      Item spear = Registries.ITEM.getOptionalValue(spearId).orElse(Items.AIR);
      if (spear != Items.AIR) {
        return spear;
      }
    }

    return Items.TRIDENT;
  }

  private void addTypeRows(String slotId) {
    for (String typeId : PunchyAnimationManager.getMixPackExpandableEntryTypes(slotId)) {
      List<PunchyAnimationManager.PackOption> typeOptions = this.buildTypeOptionsForDisplay(slotId, typeId);
      String selectedType = this.stagedTypeSelection(slotId, typeId);
      int typeIndex = selectedIndex(typeOptions, selectedType);
      int childY = this.listTop + this.rows.size() * 24;
      int childInset = Math.min(10, Math.max(4, this.rowWidth / 8));
      int childNameX = this.listLeft + childInset;
      int childNameWidth = Math.max(80, this.rowWidth - childInset * 2);
      int childSelectorX = this.listLeft + this.rowWidth + 6 - childInset;
      String typeLabel = "  - " + prettyTypeLabel(typeId);
      ButtonWidget childNameButton = (ButtonWidget)this.addDrawableChild(
        ButtonWidget.builder(Text.literal(typeLabel), button -> {}).position(childNameX, childY).size(childNameWidth, 20).build()
      );
      childNameButton.active = false;
      ButtonWidget childSelectorButton = (ButtonWidget)this.addDrawableChild(
        ButtonWidget.builder(Text.literal(optionLabel(typeOptions, typeIndex)), button -> {
          String currentType = this.stagedTypeSelection(slotId, typeId);
          int currentTypeIndex = selectedIndex(typeOptions, currentType);
          int nextTypeIndex = typeOptions.isEmpty() ? -1 : (currentTypeIndex + 1) % typeOptions.size();
          if (nextTypeIndex >= 0) {
            PunchyAnimationManager.PackOption next = typeOptions.get(nextTypeIndex);
            this.stageTypeSelection(slotId, typeId, next.optionId());
            this.hasUnsavedProfileChanges = true;
            this.rebuildRows();
          }
        }).position(childSelectorX, childY).size(this.selectorWidth, 20).build()
      );
      this.rows.add(new MixThePacksScreen.RowEntry(slotId, typeId, true, childNameButton, childSelectorButton));
      this.rowBaseY.add(childY);
      this.rowWidgets.add(childNameButton);
      this.rowWidgets.add(childSelectorButton);
    }
  }

  private void updateRowVisibility() {
    for (int i = 0; i < this.rows.size(); i++) {
      MixThePacksScreen.RowEntry row = this.rows.get(i);
      int base = this.rowBaseY.get(i);
      int y = base - this.scrollOffset;
      row.nameButton().setY(y);
      row.selectorButton().setY(y);
      boolean visible = y + 20 > this.listTop && y < this.listBottom;
      row.nameButton().visible = visible;
      row.nameButton().active = visible && !row.child();
      row.selectorButton().visible = visible;
      row.selectorButton().active = visible;
    }
  }

  private void drawScrollbar(DrawContext graphics) {
    if (this.maxScroll > 0) {
      int barWidth = 4;
      int barX = this.listRight - 4;
      int barTop = this.listTop;
      int barBottom = this.listBottom;
      graphics.fill(barX, barTop, barX + barWidth, barBottom, 1427118368);
      int trackHeight = Math.max(1, barBottom - barTop);
      int totalHeight = this.rows.size() * 24 - 4;
      int thumbHeight = Math.max(10, Math.round(trackHeight * ((float)(this.listBottom - this.listTop) / totalHeight)));
      int thumbMax = trackHeight - thumbHeight;
      int thumbOffset = this.maxScroll == 0 ? 0 : Math.round(thumbMax * ((float)this.scrollOffset / this.maxScroll));
      int thumbTop = barTop + thumbOffset;
      graphics.fill(barX, thumbTop, barX + barWidth, Math.min(barBottom, thumbTop + thumbHeight), -2827553);
    }
  }

  private boolean isMouseOverList(double x, double y) {
    return x >= this.listLeft && x <= this.listRight && y >= this.listTop && y <= this.listBottom;
  }

  private boolean isMouseOverScrollBar(double x, double y) {
    int barX = this.listRight - 4;
    return x >= barX && x <= this.listRight && y >= this.listTop && y <= this.listBottom;
  }

  private boolean isMouseOverProfileList(double x, double y) {
    return x >= this.profileListX && x <= this.profileListX + this.profileListW && y >= this.profileListY && y <= this.profileListY + this.profileListH;
  }

  private boolean isMouseOverProfilePanel(double x, double y) {
    int top = this.profilesTitleY - 2;
    int bottom = this.doneButton.getY() - 6;
    return x >= this.profilePanelX && x <= this.profilePanelX + this.profilePanelW && y >= top && y <= bottom;
  }

  private void updateScrollFromMouse(double mouseY) {
    int trackHeight = this.listBottom - this.listTop;
    if (trackHeight > 0) {
      float ratio = (float)((mouseY - this.listTop) / trackHeight);
      ratio = MathHelper.clamp(ratio, 0.0F, 1.0F);
      this.scrollOffset = (int)(ratio * this.maxScroll);
      this.updateRowVisibility();
    }
  }

  private void recalcProfilePanelScroll() {
    this.profilePanelScroll = 0;
    this.profilePanelMaxScroll = 0;
  }

  private void openDeleteProfileConfirm() {
    String name = this.selectedProfileName();
    if ((name == null || name.isBlank()) && this.profileNameBox != null) {
      String typedName = this.profileNameBox.getText();
      if (typedName != null) {
        typedName = typedName.trim();
        if (!typedName.isBlank() && this.profiles.contains(typedName)) {
          this.selectedProfile = this.profiles.indexOf(typedName);
          this.ensureSelectedVisibleInProfileList();
          this.updateProfileRowButtons();
          name = typedName;
        }
      }
    }

    if (name != null && !name.isBlank()) {
      this.pendingDeleteProfileName = name;
      this.recalcDeleteConfirmLayout();
      this.deleteProfileConfirmOpen = true;
    } else {
      this.statusMessage = Text.translatable("punchy.tuning.ui.status.profile_delete_failed").getString();
    }
  }

  private void cancelDeleteProfileConfirm() {
    this.deleteProfileConfirmOpen = false;
    this.pendingDeleteProfileName = null;
  }

  private void confirmDeleteProfile() {
    String name = this.pendingDeleteProfileName;
    this.cancelDeleteProfileConfirm();
    boolean ok = name != null && !name.isBlank() && MixProfileManager.deleteProfile(name);
    if (ok) {
      this.applyResetToResourcePackOrderAndUnloadProfile();
    }

    this.statusMessage = ok
      ? Text.translatable("punchy.tuning.ui.status.profile_deleted", new Object[]{name}).getString()
      : Text.translatable("punchy.tuning.ui.status.profile_delete_failed").getString();
    this.refreshProfiles(true);
  }

  private void applyResetToResourcePackOrderAndUnloadProfile() {
    PunchyAnimationManager.resetMixPacksToResourcePackOrder();
    MixProfileManager.unloadActiveProfileToDefault();
    this.stagedPackSelections.clear();
    this.stagedPackTypeSelections.clear();
    this.setPreviewToResourcePackOrder();
    this.hasUnsavedProfileChanges = false;
    this.mixSessionBaseline = PunchyConfig.snapshot();
    this.initializeStagedSelectionsFromCurrent();
    this.refreshProfiles(true);
    this.rebuildRows();
  }

  private void recalcDeleteConfirmLayout() {
    int modalWidth = Math.min(380, Math.max(260, this.containerRight - this.containerLeft - 48));
    int modalHeight = 112;
    this.deleteModalLeft = this.containerLeft + (this.containerRight - this.containerLeft - modalWidth) / 2;
    this.deleteModalTop = this.containerTop + (this.containerBottom - this.containerTop - modalHeight) / 2;
    this.deleteModalRight = this.deleteModalLeft + modalWidth;
    this.deleteModalBottom = this.deleteModalTop + modalHeight;
    int buttonHeight = 20;
    int buttonGap = 8;
    int buttonWidth = (modalWidth - 32 - buttonGap) / 2;
    this.deleteCancelButtonLeft = this.deleteModalLeft + 16;
    this.deleteCancelButtonTop = this.deleteModalBottom - 30;
    this.deleteCancelButtonRight = this.deleteCancelButtonLeft + buttonWidth;
    this.deleteCancelButtonBottom = this.deleteCancelButtonTop + buttonHeight;
    this.deleteConfirmButtonLeft = this.deleteCancelButtonRight + buttonGap;
    this.deleteConfirmButtonTop = this.deleteCancelButtonTop;
    this.deleteConfirmButtonRight = this.deleteConfirmButtonLeft + buttonWidth;
    this.deleteConfirmButtonBottom = this.deleteConfirmButtonTop + buttonHeight;
  }

  private void drawDeleteProfileConfirmOverlay(DrawContext graphics, int mouseX, int mouseY) {
    if (this.deleteProfileConfirmOpen) {
      graphics.getMatrices().push();
      graphics.getMatrices().translate(0.0F, 0.0F, 500.0F);
      graphics.fill(0, 0, this.width, this.height, -805306368);
      graphics.fill(this.deleteModalLeft, this.deleteModalTop, this.deleteModalRight, this.deleteModalBottom, -15657446);
      int border = -11641751;
      graphics.fill(this.deleteModalLeft, this.deleteModalTop, this.deleteModalRight, this.deleteModalTop + 1, border);
      graphics.fill(this.deleteModalLeft, this.deleteModalBottom - 1, this.deleteModalRight, this.deleteModalBottom, border);
      graphics.fill(this.deleteModalLeft, this.deleteModalTop, this.deleteModalLeft + 1, this.deleteModalBottom, border);
      graphics.fill(this.deleteModalRight - 1, this.deleteModalTop, this.deleteModalRight, this.deleteModalBottom, border);
      Text title = nonBlankTranslatable("punchy.tuning.ui.confirm_delete_profile.title", "Voc\u00ea realmente quer fazer isso?");
      String targetName = this.pendingDeleteProfileName == null ? "-" : this.pendingDeleteProfileName;
      Text message = nonBlankTranslatable("punchy.tuning.ui.confirm_delete_profile.message", "Delete profile \"" + targetName + "\"?", targetName);
      String titleText = title.getString();
      String messageText = message.getString();
      int titleX = this.deleteModalLeft + (this.deleteModalRight - this.deleteModalLeft - this.textRenderer.getWidth(titleText)) / 2;
      int messageX = this.deleteModalLeft + (this.deleteModalRight - this.deleteModalLeft - this.textRenderer.getWidth(messageText)) / 2;
      graphics.drawTextWithShadow(this.textRenderer, titleText, titleX, this.deleteModalTop + 12, -1);
      graphics.drawTextWithShadow(this.textRenderer, messageText, messageX, this.deleteModalTop + 34, -3747624);
      boolean hoverCancel = isMouseInside(
        mouseX, mouseY, this.deleteCancelButtonLeft, this.deleteCancelButtonTop, this.deleteCancelButtonRight, this.deleteCancelButtonBottom
      );
      boolean hoverConfirm = isMouseInside(
        mouseX, mouseY, this.deleteConfirmButtonLeft, this.deleteConfirmButtonTop, this.deleteConfirmButtonRight, this.deleteConfirmButtonBottom
      );
      this.drawModalButton(
        graphics,
        this.deleteCancelButtonLeft,
        this.deleteCancelButtonTop,
        this.deleteCancelButtonRight,
        this.deleteCancelButtonBottom,
        hoverCancel,
        false,
        nonBlankTranslatable("gui.cancel", "Cancel")
      );
      this.drawModalButton(
        graphics,
        this.deleteConfirmButtonLeft,
        this.deleteConfirmButtonTop,
        this.deleteConfirmButtonRight,
        this.deleteConfirmButtonBottom,
        hoverConfirm,
        true,
        nonBlankTranslatable("punchy.tuning.ui.confirm_delete_profile.confirm", "Delete")
      );
      graphics.getMatrices().pop();
    }
  }

  private void drawModalButton(DrawContext graphics, int left, int top, int right, int bottom, boolean hovered, boolean destructive, Text label) {
    int fill = destructive ? (hovered ? -7459282 : -9690590) : (hovered ? -12958126 : -13682107);
    int border = destructive ? -3048067 : -7429710;
    graphics.fill(left, top, right, bottom, fill);
    graphics.fill(left, top, right, top + 1, border);
    graphics.fill(left, bottom - 1, right, bottom, border);
    graphics.fill(left, top, left + 1, bottom, border);
    graphics.fill(right - 1, top, right, bottom, border);
    String labelText = label.getString();
    int textX = left + (right - left - this.textRenderer.getWidth(labelText)) / 2;
    int textY = top + (bottom - top - 8) / 2;
    graphics.drawTextWithShadow(this.textRenderer, labelText, textX, textY, -1);
  }

  private static boolean isMouseInside(double mouseX, double mouseY, int left, int top, int right, int bottom) {
    return mouseX >= left && mouseX <= right && mouseY >= top && mouseY <= bottom;
  }

  private static Text nonBlankTranslatable(String key, String fallback, Object... args) {
    Text translated = Text.translatable(key, args);
    String resolved = translated.getString();
    return (Text)(resolved != null && !resolved.isBlank() && !resolved.equals(key) ? translated : Text.literal(fallback));
  }

  private void setProfilePanelScroll(int newValue) {
    int clamped = MathHelper.clamp(newValue, 0, this.profilePanelMaxScroll);
    if (clamped != this.profilePanelScroll) {
      int delta = clamped - this.profilePanelScroll;
      this.profilePanelScroll = clamped;
      int shift = -delta;
      this.profilesTitleY += shift;
      this.profileListY += shift;
      this.profileNameBox.setY(this.profileNameBox.getY() + shift);
      this.saveProfileButton.setY(this.saveProfileButton.getY() + shift);
      this.loadProfileButton.setY(this.loadProfileButton.getY() + shift);
      this.deleteProfileButton.setY(this.deleteProfileButton.getY() + shift);
      this.openProfilesButton.setY(this.openProfilesButton.getY() + shift);

      for (ButtonWidget rowButton : this.profileRowButtons) {
        rowButton.setY(rowButton.getY() + shift);
      }
    }
  }

  private void refreshProfiles(boolean clampSelection) {
    this.profiles = MixProfileManager.listProfiles();
    this.profileListScroll = MathHelper.clamp(this.profileListScroll, 0, Math.max(0, this.profiles.size() - this.profileVisibleRows));
    if (this.profiles.isEmpty()) {
      this.selectedProfile = -1;
      if (this.profileNameBox != null) {
        this.profileNameBox.setText("");
      }

      this.updateProfileRowButtons();
    } else {
      if (this.selectedProfile < 0 || this.selectedProfile >= this.profiles.size() || clampSelection) {
        String active = MixProfileManager.getActiveProfileName();
        if (active != null) {
          int activeIndex = this.profiles.indexOf(active);
          if (activeIndex >= 0) {
            this.selectedProfile = activeIndex;
          }
        } else if (clampSelection) {
          this.selectedProfile = -1;
        }

        if (this.selectedProfile < 0 && !clampSelection) {
          this.selectedProfile = 0;
        } else if (this.selectedProfile >= 0) {
          this.selectedProfile = MathHelper.clamp(this.selectedProfile, 0, this.profiles.size() - 1);
        }
      }

      this.ensureSelectedVisibleInProfileList();
      String selected = this.selectedProfileName();
      if (this.profileNameBox != null) {
        if (selected != null && !selected.isBlank()) {
          this.profileNameBox.setText(selected);
        } else {
          this.profileNameBox.setText("");
        }
      }

      this.updateProfileRowButtons();
    }
  }

  private void ensureSelectedVisibleInProfileList() {
    if (this.selectedProfile >= 0) {
      int maxScroll = Math.max(0, this.profiles.size() - this.profileVisibleRows);
      if (this.selectedProfile < this.profileListScroll) {
        this.profileListScroll = this.selectedProfile;
      } else if (this.selectedProfile >= this.profileListScroll + this.profileVisibleRows) {
        this.profileListScroll = this.selectedProfile - this.profileVisibleRows + 1;
      }

      this.profileListScroll = MathHelper.clamp(this.profileListScroll, 0, maxScroll);
    }
  }

  private void updateProfileRowButtons() {
    for (int i = 0; i < this.profileRowButtons.size(); i++) {
      ButtonWidget rowButton = this.profileRowButtons.get(i);
      int index = this.profileListScroll + i;
      if (index >= 0 && index < this.profiles.size()) {
        String name = this.profiles.get(index);
        boolean selected = index == this.selectedProfile;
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
      if (selectedName != null && this.profileNameBox != null) {
        this.profileNameBox.setText(selectedName);
      }

      this.ensureSelectedVisibleInProfileList();
      this.updateProfileRowButtons();
    }
  }

  private String selectedProfileName() {
    return this.selectedProfile >= 0 && this.selectedProfile < this.profiles.size() ? this.profiles.get(this.selectedProfile) : null;
  }

  private boolean openProfilesFolder() {
    try {
      Path dir = MixProfileManager.profilesDirectoryPath();
      Util.getOperatingSystem().open(dir);
      return true;
    } catch (Exception var4) {
      try {
        Path dirx = MixProfileManager.profilesDirectoryPath();
        if (Desktop.isDesktopSupported()) {
          Desktop.getDesktop().open(dirx.toFile());
          return true;
        }
      } catch (Exception var3) {
      }

      return false;
    }
  }

  private void initializeStagedSelectionsFromCurrent() {
    PunchyConfig.Data snapshot = PunchyConfig.snapshot();
    this.stagedPackSelections.clear();
    this.stagedPackTypeSelections.clear();
    this.previewPackSelections.clear();
    this.previewPackTypeSelections.clear();
    if (snapshot != null) {
      if (snapshot.animationPackSelections != null) {
        this.stagedPackSelections.putAll(snapshot.animationPackSelections);
      }

      if (snapshot.animationPackTypeSelections != null) {
        this.stagedPackTypeSelections.putAll(snapshot.animationPackTypeSelections);
      }
    }
  }

  private String stagedMainSelection(String slotId) {
    if (this.stagedPackSelections.containsKey(slotId)) {
      String selected = this.stagedPackSelections.get(slotId);
      return selected != null && !selected.isBlank() ? selected : "punchy_default";
    } else {
      String previewSelected = this.previewPackSelections.get(slotId);
      if (previewSelected != null && !previewSelected.isBlank()) {
        return previewSelected;
      } else {
        String selected = this.stagedPackSelections.get(slotId);
        if (selected != null && !selected.isBlank()) {
          return selected;
        } else {
          String effective = PunchyAnimationManager.getSelectedMixPackOption(slotId);
          return effective != null && !effective.isBlank() ? effective : "punchy_default";
        }
      }
    }
  }

  private String stagedTypeSelection(String slotId, String typeId) {
    String key = slotId + "|" + (typeId == null ? "" : typeId.trim().toLowerCase(Locale.ROOT));
    String selected = this.stagedPackTypeSelections.get(key);
    if (selected != null && !selected.isBlank()) {
      return selected;
    } else {
      String previewSelected = this.previewPackTypeSelections.get(key);
      if (previewSelected != null && !previewSelected.isBlank()) {
        return previewSelected;
      } else {
        String effectiveType = PunchyAnimationManager.getSelectedMixPackTypeOption(slotId, typeId);
        return effectiveType != null && !effectiveType.isBlank() ? effectiveType : this.stagedMainSelection(slotId);
      }
    }
  }

  private void stageMainSelection(String slotId, String optionId) {
    if (slotId != null && !slotId.isBlank()) {
      String keyPrefix = slotId + "|";
      this.stagedPackTypeSelections.keySet().removeIf(key -> key != null && key.startsWith(keyPrefix));
      this.previewPackSelections.remove(slotId);
      this.previewPackTypeSelections.keySet().removeIf(key -> key != null && key.startsWith(keyPrefix));
      if (optionId != null && !optionId.isBlank()) {
        String normalized = optionId.trim().toLowerCase(Locale.ROOT);
        if (normalized.isBlank()) {
          this.stagedPackSelections.remove(slotId);
        } else {
          this.stagedPackSelections.put(slotId, normalized);
        }
      } else {
        this.stagedPackSelections.remove(slotId);
      }
    }
  }

  private void stageTypeSelection(String slotId, String typeId, String optionId) {
    if (slotId != null && !slotId.isBlank() && typeId != null && !typeId.isBlank()) {
      String normalizedType = typeId.trim().toLowerCase(Locale.ROOT);
      String key = slotId + "|" + normalizedType;
      this.previewPackTypeSelections.remove(key);
      String normalizedOption = optionId == null ? "" : optionId.trim().toLowerCase(Locale.ROOT);
      String main = this.stagedMainSelection(slotId);
      if (!normalizedOption.isBlank() && !"punchy_default".equals(normalizedOption) && !normalizedOption.equals(main)) {
        this.stagedPackTypeSelections.put(key, normalizedOption);
      } else {
        this.stagedPackTypeSelections.remove(key);
      }
    }
  }

  private void setPreviewToResourcePackOrder() {
    this.previewPackSelections.clear();
    this.previewPackTypeSelections.clear();
    List<String> slots = PunchyAnimationManager.getMixPackAnimationNames();
    if (slots != null && !slots.isEmpty()) {
      for (String slotId : slots) {
        if (slotId != null && !slotId.isBlank()) {
          String mainOption = resolveResourceOrderMainOption(slotId);
          this.previewPackSelections.put(slotId, mainOption);
          List<String> types = PunchyAnimationManager.getMixPackEntryTypes(slotId);
          if (types != null && !types.isEmpty()) {
            for (String typeId : types) {
              if (typeId != null && !typeId.isBlank()) {
                String key = slotId + "|" + typeId.trim().toLowerCase(Locale.ROOT);
                String typeOption = resolveResourceOrderTypeOption(slotId, typeId, mainOption);
                if (typeOption != null && !typeOption.isBlank()) {
                  this.previewPackTypeSelections.put(key, typeOption);
                }
              }
            }
          }
        }
      }
    }
  }

  private static String resolveResourceOrderMainOption(String slotId) {
    List<PunchyAnimationManager.PackOption> options = PunchyAnimationManager.getMixPackOptions(slotId);
    if (options != null && !options.isEmpty()) {
      for (PunchyAnimationManager.PackOption option : options) {
        if (option != null && option.optionId() != null && !option.optionId().isBlank() && !"punchy_default".equals(option.optionId())) {
          return option.optionId();
        }
      }

      return "punchy_default";
    } else {
      return "punchy_default";
    }
  }

  private static String resolveResourceOrderTypeOption(String slotId, String typeId, String mainOption) {
    List<String> options = PunchyTuningConfig.getMixPackSlotEntryTypeOptionIds(slotId, typeId);
    if (options != null && !options.isEmpty()) {
      for (String option : options) {
        if (option != null && !option.isBlank() && !"punchy_default".equals(option)) {
          return option;
        }
      }

      return mainOption != null && !mainOption.isBlank() ? mainOption : "punchy_default";
    } else {
      return mainOption != null && !mainOption.isBlank() ? mainOption : "punchy_default";
    }
  }

  private List<PunchyAnimationManager.PackOption> buildTypeOptionsForDisplay(String slotId, String typeId) {
    List<String> optionIds = PunchyTuningConfig.getMixPackSlotEntryTypeOptionIds(slotId, typeId);
    List<String> normalized = new ArrayList<>(optionIds == null ? List.of() : optionIds);
    String main = this.stagedMainSelection(slotId);
    if (main != null && !main.isBlank() && !normalized.contains(main)) {
      normalized.add(0, main);
    }

    if (normalized.isEmpty()) {
      return List.of();
    } else {
      List<PunchyAnimationManager.PackOption> result = new ArrayList<>(normalized.size());

      for (String optionId : normalized) {
        if (!"punchy_default".equals(optionId)) {
          result.add(new PunchyAnimationManager.PackOption(optionId, this.displayPackOptionLabel(optionId)));
        }
      }

      return result;
    }
  }

  private String displayPackOptionLabel(String optionId) {
    if (optionId == null || optionId.isBlank()) {
      return "Unknown";
    } else if ("pack:punchy:punchy".equals(optionId)) {
      return "\u00a7bPunchy! \u00a7eDefault";
    } else {
      String cleaned = optionId;
      if (optionId.startsWith("pack:")) {
        cleaned = optionId.substring("pack:".length());
      }

      if (cleaned.startsWith("file/")) {
        cleaned = cleaned.substring("file/".length());
      }

      if (cleaned.startsWith("file\\")) {
        cleaned = cleaned.substring("file\\".length());
      }

      if (cleaned.endsWith(".zip")) {
        cleaned = cleaned.substring(0, cleaned.length() - 4);
      }

      if (cleaned.endsWith(".jar")) {
        cleaned = cleaned.substring(0, cleaned.length() - 4);
      }

      cleaned = cleaned.replace('_', ' ').replace('-', ' ').trim();
      return cleaned.isBlank() ? optionId : cleaned;
    }
  }

  private static int selectedIndex(List<PunchyAnimationManager.PackOption> options, String selected) {
    if (options != null && !options.isEmpty()) {
      for (int i = 0; i < options.size(); i++) {
        if (options.get(i).optionId().equals(selected)) {
          return i;
        }
      }

      return 0;
    } else {
      return -1;
    }
  }

  private static String optionLabel(List<PunchyAnimationManager.PackOption> options, int selectedIndex) {
    return options != null && !options.isEmpty() && selectedIndex >= 0 && selectedIndex < options.size() ? options.get(selectedIndex).label() : "-";
  }

  private static String prettyTypeLabel(String type) {
    if (type != null && !type.isBlank()) {
      String value = type.trim().replace('_', ' ');
      value = value.replaceAll("([a-z])([A-Z])", "$1 $2");
      String[] parts = value.toLowerCase(Locale.ROOT).split("\\s+");
      StringBuilder out = new StringBuilder();

      for (String part : parts) {
        if (!part.isBlank()) {
          if (!out.isEmpty()) {
            out.append(' ');
          }

          out.append(Character.toUpperCase(part.charAt(0)));
          if (part.length() > 1) {
            out.append(part.substring(1));
          }
        }
      }

      return out.toString();
    } else {
      return "Type";
    }
  }

  private record RowEntry(String slotId, String entryType, boolean child, ButtonWidget nameButton, ButtonWidget selectorButton) {
  }
}
