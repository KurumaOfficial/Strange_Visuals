package ru.method.linkenvisuals.punchy.client.tuning;

import java.awt.Desktop;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import ru.method.linkenvisuals.punchy.client.render.FishingLineProxyTuning;
import ru.method.linkenvisuals.punchy.client.render.ToolKindResolver;
import ru.method.linkenvisuals.punchy.client.render.ToolTuning;
import ru.method.linkenvisuals.punchy.client.renderer.layer.ArmToolTuning;
import ru.method.linkenvisuals.punchy.client.renderer.layer.PlayerArmModelLayer;
import ru.method.linkenvisuals.punchy.client.renderer.layer.VanillaFirstPersonItemLayer;
import ru.method.linkenvisuals.punchy.client.state.SpearStateMachine;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public final class TuningWorkbenchScreen extends Screen {
  private TuningWorkbenchScreen.Scope scope = TuningWorkbenchScreen.Scope.SPECIFIC;
  private boolean leftHand = false;
  private VanillaFirstPersonItemLayer.ToolKind selectedKind = VanillaFirstPersonItemLayer.ToolKind.AXE;
  private ButtonWidget scopeButton;
  private ButtonWidget handButton;
  private ButtonWidget targetButton;
  private ButtonWidget kindButton;
  private ButtonWidget resetButton;
  private ButtonWidget resetCurrentButton;
  private ButtonWidget mirrorButton;
  private ButtonWidget reloadTuningButton;
  private ButtonWidget saveProfileButton;
  private ButtonWidget loadProfileButton;
  private ButtonWidget deleteProfileButton;
  private ButtonWidget importProfileButton;
  private ButtonWidget doneButton;
  private TuningWorkbenchScreen.FloatSlider offX;
  private TuningWorkbenchScreen.FloatSlider offY;
  private TuningWorkbenchScreen.FloatSlider offZ;
  private TuningWorkbenchScreen.FloatSlider rotX;
  private TuningWorkbenchScreen.FloatSlider rotY;
  private TuningWorkbenchScreen.FloatSlider rotZ;
  private TuningWorkbenchScreen.FloatSlider scale;
  private TuningWorkbenchScreen.FloatSlider pivotX;
  private TuningWorkbenchScreen.FloatSlider pivotY;
  private TuningWorkbenchScreen.FloatSlider pivotZ;
  private final List<TuningWorkbenchScreen.FloatSlider> sliders = new ArrayList<>();
  private final List<ClickableWidget> uiWidgets = new ArrayList<>();
  private TuningWorkbenchScreen.FloatSlider activeSlider = null;
  private TextFieldWidget profileNameBox;
  private List<String> profiles = List.of();
  private int selectedProfile = -1;
  private String statusMessage = "";
  private boolean syncing = false;
  private boolean compactLayout = false;
  private int scrollOffset = 0;
  private int maxScroll = 0;
  private int profilesTitleX = 0;
  private int profilesTitleY = 0;
  private int profileListX = 0;
  private int profileListY = 0;
  private int profileListW = 0;
  private int profileListH = 0;
  private int profileListScroll = 0;
  private boolean draggingMainScrollbar = false;
  private boolean draggingProfileScrollbar = false;
  private final List<ButtonWidget> profileRowButtons = new ArrayList<>();
  private int containerLeft = 0;
  private int containerRight = 0;
  private int mainScrollX = 0;
  private int mainScrollTop = 0;
  private int mainScrollBottom = 0;
  private int profileScrollX = 0;
  private int profileScrollTop = 0;
  private int profileScrollBottom = 0;
  private int mainPanelLeft = 0;
  private int mainPanelTop = 0;
  private int mainPanelRight = 0;
  private int mainPanelBottom = 0;
  private int leftPanelLeft = 0;
  private int leftPanelTop = 0;
  private int leftPanelRight = 0;
  private int leftPanelBottom = 0;
  private int rightPanelLeft = 0;
  private int rightPanelTop = 0;
  private int rightPanelRight = 0;
  private int rightPanelBottom = 0;
  private TuningWorkbenchScreen.EditorTarget editorTarget = TuningWorkbenchScreen.EditorTarget.ITEM;
  private boolean hasUnsavedProfileChanges = false;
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
  private final Screen parentScreen;

  public TuningWorkbenchScreen() {
    this(null);
  }

  public TuningWorkbenchScreen(Screen parentScreen) {
    super(Text.translatable("punchy.tuning.ui.title"));
    this.parentScreen = parentScreen;
  }

  public static boolean shouldRenderPivotMarker() {
    MinecraftClient mc = MinecraftClient.getInstance();
    return mc != null && mc.currentScreen instanceof TuningWorkbenchScreen screen;
  }

  protected void init() {
    this.clearChildren();
    this.sliders.clear();
    this.uiWidgets.clear();
    this.profileRowButtons.clear();
    int sliderW = 200;
    int sliderH = 20;
    this.scopeButton = this.addUiWidget(ButtonWidget.builder(this.scopeLabel(), button -> {
      if (this.isArmEditor()) {
        this.scope = switch (this.scope) {
          case GLOBAL -> TuningWorkbenchScreen.Scope.SPECIFIC;
          case SPECIFIC -> TuningWorkbenchScreen.Scope.GLOBAL;
        };
        this.refreshHeaderButtons();
        this.loadFromCurrentProfile();
        this.layoutWidgets();
      }
    }).position(0, 0).size(110, 20).build());
    this.handButton = this.addUiWidget(ButtonWidget.builder(this.handLabel(), button -> {
      this.leftHand = !this.leftHand;
      this.autoKindFromHeldItem();
      this.refreshHeaderButtons();
      this.loadFromCurrentProfile();
      this.layoutWidgets();
    }).position(0, 0).size(90, 20).build());
    this.targetButton = this.addUiWidget(ButtonWidget.builder(this.targetLabel(), button -> {
      this.cycleEditorTarget();
      this.normalizeScopeForTarget();
      this.activeSlider = null;
      this.refreshHeaderButtons();
      this.loadFromCurrentProfile();
      this.layoutWidgets();
    }).position(0, 0).size(92, 20).build());
    this.kindButton = this.addUiWidget(ButtonWidget.builder(this.kindLabel(), button -> {}).position(0, 0).size(160, 20).build());
    this.kindButton.active = false;
    this.offX = this.addSlider(0, 0, sliderW, sliderH, "offX", -2.0F, 2.0F);
    this.offY = this.addSlider(0, 0, sliderW, sliderH, "offY", -2.0F, 2.0F);
    this.offZ = this.addSlider(0, 0, sliderW, sliderH, "offZ", -2.0F, 2.0F);
    this.rotX = this.addSlider(0, 0, sliderW, sliderH, "rotX", -180.0F, 180.0F);
    this.rotY = this.addSlider(0, 0, sliderW, sliderH, "rotY", -180.0F, 180.0F);
    this.rotZ = this.addSlider(0, 0, sliderW, sliderH, "rotZ", -180.0F, 180.0F);
    this.scale = this.addSlider(0, 0, sliderW, sliderH, "scale", 0.1F, 3.0F);
    this.pivotX = this.addSlider(0, 0, sliderW, sliderH, "pivotX", -1.0F, 1.0F);
    this.pivotY = this.addSlider(0, 0, sliderW, sliderH, "pivotY", -1.0F, 1.0F);
    this.pivotZ = this.addSlider(0, 0, sliderW, sliderH, "pivotZ", -1.0F, 1.0F);
    this.resetButton = this.addUiWidget(
      ButtonWidget.builder(
          Text.translatable("punchy.tuning.ui.reset_to_default"),
          button -> {
            boolean ok = TuningProfileManager.unloadActiveProfileToDefault();
            this.statusMessage = ok
              ? Text.translatable("punchy.tuning.ui.status.reset_to_default_done").getString()
              : Text.translatable("punchy.tuning.ui.status.reset_to_default_failed").getString();
            if (ok) {
              this.hasUnsavedProfileChanges = false;
            }

            this.refreshProfiles(true);
            this.loadFromCurrentProfile();
          }
        )
        .position(0, 0)
        .size(120, 20)
        .build()
    );
    this.resetCurrentButton = this.addUiWidget(ButtonWidget.builder(Text.translatable("punchy.tuning.ui.reset_current"), button -> {
      this.resetCurrentProfile();
      this.loadFromCurrentProfile();
    }).position(0, 0).size(120, 20).build());
    this.mirrorButton = this.addUiWidget(ButtonWidget.builder(Text.translatable("punchy.tuning.ui.mirror_hand"), button -> {
      this.mirrorToOtherHand();
      this.loadFromCurrentProfile();
    }).position(0, 0).size(120, 20).build());
    this.reloadTuningButton = this.addUiWidget(
      ButtonWidget.builder(
          Text.translatable("punchy.tuning.ui.export_tuning_helper_dev"),
          button -> {
            boolean ok = PunchyTuningConfig.exportTuningHelperDevAndOpen();
            this.statusMessage = ok
              ? Text.translatable("punchy.tuning.ui.status.export_tuning_helper_dev_done").getString()
              : Text.translatable("punchy.tuning.ui.status.export_tuning_helper_dev_failed").getString();
          }
        )
        .position(0, 0)
        .size(120, 20)
        .build()
    );
    this.profileNameBox = new TextFieldWidget(this.textRenderer, 0, 0, 220, 20, Text.translatable("punchy.tuning.ui.profile_name"));
    this.profileNameBox.setMaxLength(64);
    this.addUiWidget(this.profileNameBox);
    this.saveProfileButton = this.addUiWidget(
      ButtonWidget.builder(
          Text.translatable("punchy.tuning.ui.save_profile"),
          button -> {
            String name = this.profileNameBox.getText();
            if (name == null || name.isBlank()) {
              name = this.defaultProfileName();
              this.profileNameBox.setText(name);
            }

            boolean ok = TuningProfileManager.saveCurrentAs(name);
            this.statusMessage = ok
              ? Text.translatable("punchy.tuning.ui.status.profile_saved", new Object[]{name}).getString()
              : Text.translatable("punchy.tuning.ui.status.profile_save_failed").getString();
            if (ok) {
              this.hasUnsavedProfileChanges = false;
            }

            this.refreshProfiles(true);
          }
        )
        .position(0, 0)
        .size(106, 20)
        .build()
    );
    this.loadProfileButton = this.addUiWidget(
      ButtonWidget.builder(
          Text.translatable("punchy.tuning.ui.load_profile"),
          button -> {
            String name = this.selectedProfileName();
            boolean ok = name != null && TuningProfileManager.loadProfile(name);
            this.statusMessage = ok
              ? Text.translatable("punchy.tuning.ui.status.profile_loaded", new Object[]{name}).getString()
              : Text.translatable("punchy.tuning.ui.status.profile_load_failed").getString();
            if (ok) {
              this.hasUnsavedProfileChanges = false;
            }

            this.loadFromCurrentProfile();
            this.refreshProfiles(false);
          }
        )
        .position(0, 0)
        .size(106, 20)
        .build()
    );
    this.deleteProfileButton = this.addUiWidget(
      ButtonWidget.builder(Text.translatable("punchy.tuning.ui.delete_profile"), button -> this.openDeleteProfileConfirm())
        .position(0, 0)
        .size(220, 20)
        .build()
    );
    this.importProfileButton = this.addUiWidget(
      ButtonWidget.builder(
          Text.translatable("punchy.tuning.ui.open_profiles_folder"),
          button -> {
            boolean ok = this.openProfilesFolder();
            this.statusMessage = ok
              ? Text.translatable("punchy.tuning.ui.status.profiles_folder_opened").getString()
              : Text.translatable("punchy.tuning.ui.status.profiles_folder_open_failed").getString();
          }
        )
        .position(0, 0)
        .size(220, 20)
        .build()
    );
    this.doneButton = this.addUiWidget(
      ButtonWidget.builder(Text.translatable("gui.done"), button -> this.close()).position(0, 0).size(220, 20).build()
    );

    for (int i = 0; i < 6; i++) {
      int row = i;
      ButtonWidget rowButton = this.addUiWidget(
        ButtonWidget.builder(Text.empty(), button -> this.selectProfileAtVisibleRow(row)).position(0, 0).size(220, 14).build()
      );
      this.profileRowButtons.add(rowButton);
    }

    this.normalizeScopeForTarget();
    this.hasUnsavedProfileChanges = false;
    this.refreshProfiles(true);
    this.autoKindFromHeldItem();
    this.refreshHeaderButtons();
    this.loadFromCurrentProfile();
    this.layoutWidgets();
  }

  public boolean shouldPause() {
    return false;
  }

  public void close() {
    if (this.hasUnsavedProfileChanges) {
      this.confirmDiscardUnsavedProfileChanges();
    } else {
      this.discardUnsavedChangesAndClose();
    }
  }

  private void discardUnsavedChangesAndClose() {
    MinecraftClient client = this.client;
    if (client != null) {
      PunchyTuningConfig.reloadActiveProfileFast(client.getResourceManager());
      if (this.parentScreen != null) {
        client.setScreen(this.parentScreen);
        return;
      }
    }

    super.close();
  }

  private void confirmDiscardUnsavedProfileChanges() {
    MinecraftClient client = this.client;
    if (client == null) {
      this.discardUnsavedChangesAndClose();
    } else {
      client.setScreen(
        new ConfirmScreen(
          result -> {
            if (result) {
              this.hasUnsavedProfileChanges = false;
              this.discardUnsavedChangesAndClose();
            } else {
              client.setScreen(this);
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

  public void render(DrawContext guiGraphics, int mouseX, int mouseY, float partialTick) {
    this.applyFocusVisibility();
    if (this.activeSlider != null) {
      this.activeSlider.drawStyled(guiGraphics, mouseX, mouseY);
    } else {
      guiGraphics.fill(0, 0, this.width, this.height, -2013265920);
      this.drawWorkbenchPanels(guiGraphics);
      List<ButtonWidget> styledButtons = new ArrayList<>();
      List<Text> originalButtonMessages = new ArrayList<>();
      List<TuningWorkbenchScreen.FloatSlider> styledSliders = new ArrayList<>();
      List<Text> originalSliderMessages = new ArrayList<>();

      for (ClickableWidget widget : this.uiWidgets) {
        if (widget instanceof ButtonWidget button && button.visible) {
          styledButtons.add(button);
          originalButtonMessages.add(button.getMessage());
          button.setMessage(Text.empty());
        } else if (widget instanceof TuningWorkbenchScreen.FloatSlider slider && slider.visible) {
          styledSliders.add(slider);
          originalSliderMessages.add(slider.getMessage());
          slider.setMessage(Text.empty());
        }
      }

      super.render(guiGraphics, mouseX, mouseY, partialTick);

      for (int i = 0; i < styledButtons.size(); i++) {
        styledButtons.get(i).setMessage(originalButtonMessages.get(i));
      }

      for (int i = 0; i < styledSliders.size(); i++) {
        styledSliders.get(i).setMessage(originalSliderMessages.get(i));
      }

      this.renderStyledSliders(guiGraphics, mouseX, mouseY);
      this.renderStyledButtons(guiGraphics, mouseX, mouseY);
      guiGraphics.drawTextWithShadow(this.textRenderer, this.title, 14, 4, 16777215);
      guiGraphics.drawTextWithShadow(
        this.textRenderer, Text.translatable("punchy.tuning.ui.held_item", new Object[]{this.currentHeldItemString()}), 14, this.height - 28, 14737632
      );
      this.renderKindButtonContent(guiGraphics);
      this.renderProfileList(guiGraphics);
      this.renderProfileScrollbar(guiGraphics);
      this.renderMainScrollbar(guiGraphics);
      guiGraphics.drawTextWithShadow(this.textRenderer, this.statusMessage == null ? "" : this.statusMessage, this.profilesTitleX, this.height - 14, 11075504);
      this.drawDeleteProfileConfirmOverlay(guiGraphics, mouseX, mouseY);
    }
  }

  private void renderStyledSliders(DrawContext guiGraphics, int mouseX, int mouseY) {
    for (TuningWorkbenchScreen.FloatSlider slider : this.sliders) {
      if (slider.visible) {
        slider.drawStyled(guiGraphics, mouseX, mouseY);
      }
    }
  }

  private void renderStyledButtons(DrawContext guiGraphics, int mouseX, int mouseY) {
    for (ClickableWidget widget : this.uiWidgets) {
      if (widget instanceof ButtonWidget button && button.visible) {
        boolean destructive = button == this.deleteProfileButton;
        this.drawBlacklistButtonStyle(guiGraphics, button, mouseX, mouseY, destructive);
      }
    }
  }

  private void drawBlacklistButtonStyle(DrawContext guiGraphics, ButtonWidget button, int mouseX, int mouseY, boolean destructive) {
    int left = button.getX();
    int top = button.getY();
    int right = left + button.getWidth();
    int bottom = top + button.getHeight();
    boolean hovered = mouseX >= left && mouseX < right && mouseY >= top && mouseY < bottom;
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

    guiGraphics.fill(left, top, right, bottom, fill);
    guiGraphics.fill(left, top, right, top + 1, border);
    guiGraphics.fill(left, bottom - 1, right, bottom, border);
    guiGraphics.fill(left, top, left + 1, bottom, border);
    guiGraphics.fill(right - 1, top, right, bottom, border);
    String label = button.getMessage() == null ? "" : button.getMessage().getString();
    int maxTextWidth = Math.max(8, button.getWidth() - 12);
    String renderLabel = this.resolveScrollableButtonLabel(label, maxTextWidth, hovered);
    int textX = left + (button.getWidth() - this.textRenderer.getWidth(renderLabel)) / 2;
    int textY = top + (button.getHeight() - 8) / 2;
    guiGraphics.drawTextWithShadow(this.textRenderer, renderLabel, textX, textY, textColor);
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

  private void drawWorkbenchPanels(DrawContext guiGraphics) {
    int panelFill = -267381478;
    int panelBorder = -11641751;
    guiGraphics.fill(this.mainPanelLeft, this.mainPanelTop, this.mainPanelRight, this.mainPanelBottom, panelFill);
    guiGraphics.fill(this.mainPanelLeft, this.mainPanelTop, this.mainPanelRight, this.mainPanelTop + 1, panelBorder);
    guiGraphics.fill(this.mainPanelLeft, this.mainPanelBottom - 1, this.mainPanelRight, this.mainPanelBottom, panelBorder);
    guiGraphics.fill(this.mainPanelLeft, this.mainPanelTop, this.mainPanelLeft + 1, this.mainPanelBottom, panelBorder);
    guiGraphics.fill(this.mainPanelRight - 1, this.mainPanelTop, this.mainPanelRight, this.mainPanelBottom, panelBorder);
    int sectionFill = 857944122;
    int sectionBorder = 1430145621;
    guiGraphics.fill(this.leftPanelLeft, this.leftPanelTop, this.leftPanelRight, this.leftPanelBottom, sectionFill);
    guiGraphics.fill(this.leftPanelLeft, this.leftPanelTop, this.leftPanelRight, this.leftPanelTop + 1, sectionBorder);
    guiGraphics.fill(this.leftPanelLeft, this.leftPanelBottom - 1, this.leftPanelRight, this.leftPanelBottom, sectionBorder);
    guiGraphics.fill(this.leftPanelLeft, this.leftPanelTop, this.leftPanelLeft + 1, this.leftPanelBottom, sectionBorder);
    guiGraphics.fill(this.leftPanelRight - 1, this.leftPanelTop, this.leftPanelRight, this.leftPanelBottom, sectionBorder);
    guiGraphics.fill(this.rightPanelLeft, this.rightPanelTop, this.rightPanelRight, this.rightPanelBottom, sectionFill);
    guiGraphics.fill(this.rightPanelLeft, this.rightPanelTop, this.rightPanelRight, this.rightPanelTop + 1, sectionBorder);
    guiGraphics.fill(this.rightPanelLeft, this.rightPanelBottom - 1, this.rightPanelRight, this.rightPanelBottom, sectionBorder);
    guiGraphics.fill(this.rightPanelLeft, this.rightPanelTop, this.rightPanelLeft + 1, this.rightPanelBottom, sectionBorder);
    guiGraphics.fill(this.rightPanelRight - 1, this.rightPanelTop, this.rightPanelRight, this.rightPanelBottom, sectionBorder);
  }

  public void renderBackground(DrawContext guiGraphics, int mouseX, int mouseY, float partialTick) {
    if (this.activeSlider == null) {
      super.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
    }
  }

  public void renderInGameBackground(DrawContext guiGraphics) {
    if (this.activeSlider == null) {
      super.renderInGameBackground(guiGraphics);
    }
  }

  public void tick() {
    super.tick();
    this.autoKindFromHeldItem();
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
    } else {
      return super.keyPressed(keyCode, scanCode, modifiers);
    }
  }

  public boolean mouseClicked(double mouseX, double mouseY, int button) {
    if (this.deleteProfileConfirmOpen) {
      if (button == 0) {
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
      }

      return true;
    } else {
      if (button == 0 && this.activeSlider == null) {
        if (this.maxScroll > 0 && this.isMouseOverMainScrollbar(mouseX, mouseY)) {
          this.draggingMainScrollbar = true;
          this.updateMainScrollFromMouse(mouseY);
          return true;
        }

        if (this.maxProfileScroll() > 0 && this.isMouseOverProfileScrollbar(mouseX, mouseY)) {
          this.draggingProfileScrollbar = true;
          this.updateProfileScrollFromMouse(mouseY);
          return true;
        }
      }

      boolean handled = super.mouseClicked(mouseX, mouseY, button);
      if (button == 0) {
        this.activeSlider = null;

        for (TuningWorkbenchScreen.FloatSlider slider : this.sliders) {
          if (slider.visible && slider.active && slider.isMouseOver(mouseX, mouseY)) {
            this.activeSlider = slider;
            break;
          }
        }

        if (this.activeSlider == null && this.trySelectProfileFromList(mouseX, mouseY)) {
          handled = true;
        }

        this.applyFocusVisibility();
      }

      return handled;
    }
  }

  public boolean mouseReleased(double mouseX, double mouseY, int button) {
    if (this.deleteProfileConfirmOpen) {
      return true;
    } else {
      if (button == 0) {
        this.draggingMainScrollbar = false;
        this.draggingProfileScrollbar = false;
      }

      boolean handled = super.mouseReleased(mouseX, mouseY, button);
      if (button == 0 && this.activeSlider != null) {
        this.activeSlider = null;
        this.applyFocusVisibility();
      }

      return handled;
    }
  }

  public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
    if (this.deleteProfileConfirmOpen) {
      return true;
    } else {
      if (button == 0) {
        if (this.draggingMainScrollbar) {
          this.updateMainScrollFromMouse(mouseY);
          return true;
        }

        if (this.draggingProfileScrollbar) {
          this.updateProfileScrollFromMouse(mouseY);
          return true;
        }
      }

      return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }
  }

  public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
    if (this.deleteProfileConfirmOpen) {
      return true;
    } else {
      if (this.activeSlider == null && verticalAmount != 0.0 && this.isMouseOverProfileList(mouseX, mouseY)) {
        int visible = this.visibleProfileRows();
        int maxListScroll = Math.max(0, this.profiles.size() - visible);
        if (maxListScroll > 0) {
          this.profileListScroll = MathHelper.clamp(this.profileListScroll - (int)Math.signum(verticalAmount), 0, maxListScroll);
          this.updateProfileRowButtons();
          return true;
        }
      }

      if (this.activeSlider == null && this.maxScroll > 0 && verticalAmount != 0.0) {
        this.scrollOffset = MathHelper.clamp(this.scrollOffset - (int)Math.round(verticalAmount * 24.0), 0, this.maxScroll);
        this.layoutWidgets();
        return true;
      } else {
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
      }
    }
  }

  private void autoKindFromHeldItem() {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null && mc.player != null) {
      ItemStack stack = mc.player.getStackInHand(this.leftHand ? Hand.OFF_HAND : Hand.MAIN_HAND);
      if (stack == null || stack.isEmpty()) {
        ItemStack other = mc.player.getStackInHand(this.leftHand ? Hand.MAIN_HAND : Hand.OFF_HAND);
        if (other != null && !other.isEmpty()) {
          this.leftHand = !this.leftHand;
          stack = other;
        }
      }

      if (stack != null && !stack.isEmpty()) {
        VanillaFirstPersonItemLayer.ToolKind resolved = this.resolveTuningKind(stack);
        if (this.isFishingLineEditor() && !this.isFishingRodStack(stack)) {
          this.editorTarget = TuningWorkbenchScreen.EditorTarget.ITEM;
          this.normalizeScopeForTarget();
          this.loadFromCurrentProfile();
        }

        if (resolved != this.selectedKind) {
          this.selectedKind = resolved;
          this.refreshHeaderButtons();
          this.loadFromCurrentProfile();
        } else {
          this.refreshHeaderButtons();
        }
      } else {
        this.refreshHeaderButtons();
      }
    }
  }

  private String currentHeldItemString() {
    if (this.isFishingLineEditor()) {
      return "fishing line proxy: rod";
    } else if (this.isArmSpecificEmptyHandTarget()) {
      return Text.translatable("punchy.tuning.selection.empty_hand").getString();
    } else {
      Identifier id = this.heldItemId();
      return id == null ? Text.translatable("punchy.tuning.selection.none_item").getString() : id.toString();
    }
  }

  private ItemStack heldItemStack() {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null && mc.player != null) {
      ItemStack stack = mc.player.getStackInHand(this.leftHand ? Hand.OFF_HAND : Hand.MAIN_HAND);
      return stack == null ? ItemStack.EMPTY : stack;
    } else {
      return ItemStack.EMPTY;
    }
  }

  private VanillaFirstPersonItemLayer.ToolKind resolveTuningKind(ItemStack stack) {
    return SpearStateMachine.isSpearStack(stack) ? VanillaFirstPersonItemLayer.ToolKind.SPEAR : ToolKindResolver.resolveItemKind(stack, this.selectedKind);
  }

  private TuningWorkbenchScreen.FloatSlider addSlider(int x, int y, int width, int height, String key, float min, float max) {
    TuningWorkbenchScreen.FloatSlider slider = new TuningWorkbenchScreen.FloatSlider(x, y, width, height, key, min, max, value -> {
      if (!this.syncing) {
        this.applyToCurrentProfile();
      }
    });
    this.sliders.add(slider);
    this.addUiWidget(slider);
    return slider;
  }

  private void loadFromCurrentProfile() {
    this.configureSliderRangesForCurrentTarget();
    ToolTuning.Profile itemProfile = this.isItemEditor() ? this.getCurrentProfile() : null;
    ArmToolTuning.Profile armProfile = this.isArmEditor() ? this.getCurrentArmProfile() : null;
    FishingLineProxyTuning.Profile fishingLineProfile = this.isFishingLineEditor() ? this.getCurrentFishingLineProfile() : null;
    boolean has = itemProfile != null || armProfile != null || fishingLineProfile != null;
    boolean hideArmGlobalRotation = this.shouldHideArmGlobalRotationControls();
    this.syncing = true;
    if (itemProfile != null) {
      this.offX.setFloat(itemProfile.offX);
      this.offY.setFloat(itemProfile.offY);
      this.offZ.setFloat(itemProfile.offZ);
      this.rotX.setFloat(itemProfile.rotX);
      this.rotY.setFloat(itemProfile.rotY);
      this.rotZ.setFloat(itemProfile.rotZ);
      this.scale.setFloat(itemProfile.scale);
      this.pivotX.setFloat(itemProfile.pivotX);
      this.pivotY.setFloat(itemProfile.pivotY);
      this.pivotZ.setFloat(itemProfile.pivotZ);
    } else if (armProfile != null) {
      ArmToolTuning.Profile base = this.armEditorBaseProfile();
      this.offX.setFloat(armProfile.offX - base.offX);
      this.offY.setFloat(armProfile.offY - base.offY);
      this.offZ.setFloat(armProfile.offZ - base.offZ);
      this.rotX.setFloat(armProfile.rotX - base.rotX);
      this.rotY.setFloat(armProfile.rotY - base.rotY);
      this.rotZ.setFloat(armProfile.rotZ - base.rotZ);
      this.scale.setFloat(armProfile.scale);
      this.pivotX.setFloat(0.0F);
      this.pivotY.setFloat(0.0F);
      this.pivotZ.setFloat(0.0F);
    } else if (fishingLineProfile != null) {
      this.offX.setFloat(fishingLineProfile.offX);
      this.offY.setFloat(fishingLineProfile.offY);
      this.offZ.setFloat(fishingLineProfile.offZ);
      this.rotX.setFloat(fishingLineProfile.rotX);
      this.rotY.setFloat(fishingLineProfile.rotY);
      this.rotZ.setFloat(fishingLineProfile.rotZ);
      this.scale.setFloat(fishingLineProfile.scale);
      this.pivotX.setFloat(0.0F);
      this.pivotY.setFloat(0.0F);
      this.pivotZ.setFloat(0.0F);
    }

    this.syncing = false;

    for (TuningWorkbenchScreen.FloatSlider slider : this.sliders) {
      slider.active = has;
    }

    if (this.isArmEditor()) {
      this.rotX.active = !hideArmGlobalRotation && has;
      this.rotY.active = !hideArmGlobalRotation && has;
      this.rotZ.active = !hideArmGlobalRotation && has;
      this.rotX.visible = !hideArmGlobalRotation;
      this.rotY.visible = !hideArmGlobalRotation;
      this.rotZ.visible = !hideArmGlobalRotation;
      this.pivotX.active = false;
      this.pivotY.active = false;
      this.pivotZ.active = false;
      this.pivotX.visible = false;
      this.pivotY.visible = false;
      this.pivotZ.visible = false;
      if (this.activeSlider != null && (this.activeSlider.isPivotSlider() || hideArmGlobalRotation && this.activeSlider.isRotationSlider())) {
        this.activeSlider = null;
      }
    } else if (this.isFishingLineEditor()) {
      this.pivotX.active = false;
      this.pivotY.active = false;
      this.pivotZ.active = false;
      this.pivotX.visible = false;
      this.pivotY.visible = false;
      this.pivotZ.visible = false;
      if (this.activeSlider != null && this.activeSlider.isPivotSlider()) {
        this.activeSlider = null;
      }
    }
  }

  private void configureSliderRangesForCurrentTarget() {
    if (this.isFishingLineEditor()) {
      this.offX.setRange(-32.0F, 32.0F);
      this.offY.setRange(-32.0F, 32.0F);
      this.offZ.setRange(-32.0F, 32.0F);
      this.rotX.setRange(-720.0F, 720.0F);
      this.rotY.setRange(-720.0F, 720.0F);
      this.rotZ.setRange(-720.0F, 720.0F);
      this.scale.setRange(0.01F, 10.0F);
      this.pivotX.setRange(-1.0F, 1.0F);
      this.pivotY.setRange(-1.0F, 1.0F);
      this.pivotZ.setRange(-1.0F, 1.0F);
    } else {
      this.offX.setRange(-2.0F, 2.0F);
      this.offY.setRange(-2.0F, 2.0F);
      this.offZ.setRange(-2.0F, 2.0F);
      this.rotX.setRange(-180.0F, 180.0F);
      this.rotY.setRange(-180.0F, 180.0F);
      this.rotZ.setRange(-180.0F, 180.0F);
      this.scale.setRange(0.1F, 3.0F);
      this.pivotX.setRange(-1.0F, 1.0F);
      this.pivotY.setRange(-1.0F, 1.0F);
      this.pivotZ.setRange(-1.0F, 1.0F);
    }
  }

  private ToolTuning.Profile getCurrentProfile() {
    boolean targetLeftArm = this.selectedHandTargetsLeftArm();

    return switch (this.scope) {
      case GLOBAL -> ToolTuning.getGlobal(targetLeftArm);
      case SPECIFIC -> {
        ItemStack held = this.heldItemStack();
        yield held != null && !held.isEmpty() ? ToolTuning.getSpecificProfile(held, this.selectedKind, targetLeftArm) : null;
      }
    };
  }

  private void applyToCurrentProfile() {
    if (this.isFishingLineEditor()) {
      FishingLineProxyTuning.Profile profile = this.getCurrentFishingLineProfile();
      if (profile == null) {
        this.statusMessage = "Hold a fishing rod to edit fishing line proxy";
      } else {
        profile.offX = this.offX.getFloat();
        profile.offY = this.offY.getFloat();
        profile.offZ = this.offZ.getFloat();
        profile.rotX = this.rotX.getFloat();
        profile.rotY = this.rotY.getFloat();
        profile.rotZ = this.rotZ.getFloat();
        profile.scale = this.scale.getFloat();
        FishingLineProxyTuning.apply(FishingLineProxyTuning.Kind.ROD, this.selectedHandTargetsLeftArm(), profile);
        this.hasUnsavedProfileChanges = true;
      }
    } else if (this.isArmEditor()) {
      ArmToolTuning.Profile profile = this.getCurrentArmProfile();
      if (profile == null) {
        this.statusMessage = Text.translatable("punchy.tuning.toast.hold_item_edit_specific").getString();
      } else {
        ArmToolTuning.Profile base = this.armEditorBaseProfile();
        profile.offX = base.offX + this.offX.getFloat();
        profile.offY = base.offY + this.offY.getFloat();
        profile.offZ = base.offZ + this.offZ.getFloat();
        profile.rotX = base.rotX + this.rotX.getFloat();
        profile.rotY = base.rotY + this.rotY.getFloat();
        profile.rotZ = base.rotZ + this.rotZ.getFloat();
        profile.scale = this.scale.getFloat();
        PlayerArmModelLayer.ToolKind armKind = this.currentArmKind();
        boolean targetLeftArm = this.selectedHandTargetsLeftArm();
        switch (this.scope) {
          case GLOBAL:
            ArmToolTuning.commitGlobal(targetLeftArm);
            break;
          case SPECIFIC:
            Identifier id = this.heldItemId();
            if (id == null) {
              ArmToolTuning.commitKind(PlayerArmModelLayer.ToolKind.EMPTY_HAND, targetLeftArm);
            } else {
              ArmToolTuning.commitSpecific(id, targetLeftArm);
            }
        }

        this.hasUnsavedProfileChanges = true;
      }
    } else {
      ToolTuning.Profile profile = this.getCurrentProfile();
      if (profile == null) {
        this.statusMessage = Text.translatable("punchy.tuning.toast.hold_item_edit_specific").getString();
      } else {
        profile.offX = this.offX.getFloat();
        profile.offY = this.offY.getFloat();
        profile.offZ = this.offZ.getFloat();
        profile.rotX = this.rotX.getFloat();
        profile.rotY = this.rotY.getFloat();
        profile.rotZ = this.rotZ.getFloat();
        profile.scale = this.scale.getFloat();
        profile.pivotX = this.pivotX.getFloat();
        profile.pivotY = this.pivotY.getFloat();
        profile.pivotZ = this.pivotZ.getFloat();
        profile.recomputeRadians();
        boolean targetLeftArm = this.selectedHandTargetsLeftArm();
        switch (this.scope) {
          case GLOBAL:
            ToolTuning.commitGlobal(targetLeftArm);
            break;
          case SPECIFIC:
            Identifier id = this.heldItemId();
            if (id == null) {
              return;
            }

            ItemStack held = this.heldItemStack();
            Integer cmd = null;
            String renamed = null;
            if (held != null && !held.isEmpty()) {
              cmd = ToolTuning.resolveCustomModelDataForDebug(held);
              renamed = ToolTuning.resolveStackRenamedKeyForDebug(held);
            }

            ToolTuning.Profile right = held != null && !held.isEmpty()
              ? ToolTuning.getSpecificProfile(held, this.selectedKind, false)
              : ToolTuning.getSpecificProfile(id, this.selectedKind, false);
            ToolTuning.Profile left = held != null && !held.isEmpty()
              ? ToolTuning.getSpecificProfile(held, this.selectedKind, true)
              : ToolTuning.getSpecificProfile(id, this.selectedKind, true);
            ToolTuning.applySpecific(id, cmd, this.selectedKind, renamed, null, null, null, null, null, right, left);
        }

        this.hasUnsavedProfileChanges = true;
      }
    }
  }

  private void resetCurrentProfile() {
    if (this.isFishingLineEditor()) {
      FishingLineProxyTuning.reset(FishingLineProxyTuning.Kind.ROD, this.selectedHandTargetsLeftArm());
      this.loadFromCurrentProfile();
      this.hasUnsavedProfileChanges = true;
      this.statusMessage = Text.translatable("punchy.tuning.ui.status.current_reset").getString();
    } else if (this.isArmEditor()) {
      ArmToolTuning.Profile profile = this.getCurrentArmProfile();
      if (profile != null) {
        this.syncing = true;
        this.offX.setFloat(0.0F);
        this.offY.setFloat(0.0F);
        this.offZ.setFloat(0.0F);
        this.rotX.setFloat(0.0F);
        this.rotY.setFloat(0.0F);
        this.rotZ.setFloat(0.0F);
        this.scale.setFloat(this.armEditorBaseProfile().scale);
        this.syncing = false;
        this.applyToCurrentProfile();
        this.statusMessage = Text.translatable("punchy.tuning.ui.status.current_reset").getString();
      }
    } else {
      ToolTuning.Profile profile = this.getCurrentProfile();
      if (profile != null) {
        this.syncing = true;
        this.offX.setFloat(0.0F);
        this.offY.setFloat(0.0F);
        this.offZ.setFloat(0.0F);
        this.rotX.setFloat(0.0F);
        this.rotY.setFloat(0.0F);
        this.rotZ.setFloat(0.0F);
        this.scale.setFloat(1.0F);
        this.pivotX.setFloat(0.0F);
        this.pivotY.setFloat(0.0F);
        this.pivotZ.setFloat(0.0F);
        this.syncing = false;
        this.applyToCurrentProfile();
        this.statusMessage = Text.translatable("punchy.tuning.ui.status.current_reset").getString();
      }
    }
  }

  private void mirrorToOtherHand() {
    if (this.isFishingLineEditor()) {
      FishingLineProxyTuning.Profile src = this.getCurrentFishingLineProfile();
      if (src != null) {
        FishingLineProxyTuning.apply(FishingLineProxyTuning.Kind.ROD, !this.selectedHandTargetsLeftArm(), FishingLineProxyTuning.mirror(src));
        this.hasUnsavedProfileChanges = true;
        this.statusMessage = Text.translatable("punchy.tuning.ui.status.mirrored").getString();
      }
    } else if (this.isArmEditor()) {
      ArmToolTuning.Profile src = this.getCurrentArmProfile();
      if (src != null) {
        ArmToolTuning.Profile mirrored = src.mirror();
        boolean other = !this.selectedHandTargetsLeftArm();
        PlayerArmModelLayer.ToolKind armKind = this.currentArmKind();
        switch (this.scope) {
          case GLOBAL:
            ArmToolTuning.applyGlobal(other, mirrored);
            ArmToolTuning.commitGlobal(other);
            break;
          case SPECIFIC:
            Identifier id = this.heldItemId();
            if (id == null) {
              ArmToolTuning.apply(PlayerArmModelLayer.ToolKind.EMPTY_HAND, other, mirrored);
              ArmToolTuning.commitKind(PlayerArmModelLayer.ToolKind.EMPTY_HAND, other);
            } else {
              ArmToolTuning.Profile right = other ? ArmToolTuning.getSpecificProfile(id, armKind, false) : mirrored;
              ArmToolTuning.Profile left = other ? mirrored : ArmToolTuning.getSpecificProfile(id, armKind, true);
              ArmToolTuning.applySpecific(id, armKind, right, left);
            }
        }

        this.statusMessage = Text.translatable("punchy.tuning.ui.status.mirrored").getString();
      }
    } else {
      ToolTuning.Profile src = this.getCurrentProfile();
      if (src != null) {
        ToolTuning.Profile mirrored = src.mirror();
        boolean other = !this.selectedHandTargetsLeftArm();
        switch (this.scope) {
          case GLOBAL:
            ToolTuning.applyGlobal(other, mirrored);
            ToolTuning.commitGlobal(other);
            break;
          case SPECIFIC:
            Identifier id = this.heldItemId();
            if (id == null) {
              return;
            }

            ItemStack held = this.heldItemStack();
            Integer cmd = null;
            String renamed = null;
            if (held != null && !held.isEmpty()) {
              cmd = ToolTuning.resolveCustomModelDataForDebug(held);
              renamed = ToolTuning.resolveStackRenamedKeyForDebug(held);
            }

            ToolTuning.Profile right = other
              ? (
                held != null && !held.isEmpty()
                  ? ToolTuning.getSpecificProfile(held, this.selectedKind, false)
                  : ToolTuning.getSpecificProfile(id, this.selectedKind, false)
              )
              : mirrored;
            ToolTuning.Profile left = other
              ? mirrored
              : (
                held != null && !held.isEmpty()
                  ? ToolTuning.getSpecificProfile(held, this.selectedKind, true)
                  : ToolTuning.getSpecificProfile(id, this.selectedKind, true)
              );
            ToolTuning.applySpecific(id, cmd, this.selectedKind, renamed, null, null, null, null, null, right, left);
        }

        this.statusMessage = Text.translatable("punchy.tuning.ui.status.mirrored").getString();
      }
    }
  }

  private Text scopeLabel() {
    return Text.translatable(this.scope.key);
  }

  private Text handLabel() {
    return this.leftHand ? Text.translatable("punchy.tuning.ui.hand.off") : Text.translatable("punchy.tuning.ui.hand.main");
  }

  private Text kindLabel() {
    return this.isFishingLineEditor()
      ? Text.literal("Editing fishing line proxy: rod")
      : Text.translatable("punchy.tuning.ui.editing_item", new Object[]{this.currentHeldItemString()});
  }

  private void renderKindButtonContent(DrawContext guiGraphics) {
    if (this.kindButton != null && this.kindButton.visible) {
      int x = this.kindButton.getX();
      int y = this.kindButton.getY();
      int height = this.kindButton.getHeight();
      ItemStack stack = this.heldItemStack();
      if (stack != null && !stack.isEmpty()) {
        int iconX = x + 5;
        int iconY = y + Math.max(0, (height - 16) / 2);
        this.renderItemIcon(guiGraphics, stack, iconX, iconY);
      }
    }
  }

  private void renderItemIcon(DrawContext guiGraphics, ItemStack stack, int x, int y) {
    if (stack != null && !stack.isEmpty() && guiGraphics != null) {
      guiGraphics.drawItem(stack, x, y);
    }
  }

  private Text targetLabel() {
    return switch (this.editorTarget) {
      case ITEM -> Text.translatable("punchy.tuning.ui.editor.item");
      case ARM -> Text.translatable("punchy.tuning.ui.editor.arm");
      case FISHING_LINE -> Text.literal("Line");
    };
  }

  private Identifier heldItemId() {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null && mc.player != null) {
      ItemStack stack = mc.player.getStackInHand(this.leftHand ? Hand.OFF_HAND : Hand.MAIN_HAND);
      return stack != null && !stack.isEmpty() ? Registries.ITEM.getId(stack.getItem()) : null;
    } else {
      return null;
    }
  }

  private void refreshProfiles(boolean clampSelection) {
    this.profiles = TuningProfileManager.listProfiles();
    this.profileListScroll = MathHelper.clamp(this.profileListScroll, 0, Math.max(0, this.profiles.size() - this.visibleProfileRows()));
    if (this.profiles.isEmpty()) {
      this.selectedProfile = -1;
      if (this.profileNameBox != null) {
        this.profileNameBox.setText("");
      }

      this.updateProfileRowButtons();
    } else {
      if (this.selectedProfile < 0 || this.selectedProfile >= this.profiles.size() || clampSelection) {
        String active = TuningProfileManager.getActiveProfileName();
        if (active != null) {
          int activeIndex = this.profiles.indexOf(active);
          if (activeIndex >= 0) {
            this.selectedProfile = activeIndex;
          }
        } else if (clampSelection) {
          this.selectedProfile = -1;
        }

        if (this.selectedProfile < 0) {
          if (!clampSelection) {
            this.selectedProfile = 0;
          }
        } else {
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

  private String selectedProfileName() {
    return this.selectedProfile >= 0 && this.selectedProfile < this.profiles.size() ? this.profiles.get(this.selectedProfile) : null;
  }

  private void refreshHeaderButtons() {
    if (this.scopeButton != null) {
      this.scopeButton.setMessage(this.scopeLabel());
      this.scopeButton.active = this.isArmEditor();
    }

    if (this.handButton != null) {
      this.handButton.setMessage(this.handLabel());
    }

    if (this.targetButton != null) {
      this.targetButton.setMessage(this.targetLabel());
    }

    if (this.kindButton != null) {
      this.kindButton.setMessage(this.kindButtonLabel());
      this.kindButton.active = false;
    }
  }

  private Text kindButtonLabel() {
    String fullText = this.kindLabel().getString();
    int width = this.kindButton != null ? this.kindButton.getWidth() : 160;
    int availableWidth = Math.max(40, width - 34);
    String renderText = this.textRenderer.trimToWidth(fullText, availableWidth);
    return Text.literal("    " + renderText);
  }

  private String defaultProfileName() {
    Identifier id = this.heldItemId();
    String base = this.isFishingLineEditor()
      ? "fishing_line_proxy"
      : (this.isArmSpecificEmptyHandTarget() ? "empty_hand" : (id == null ? "tuning" : id.getPath()));
    String hand = this.leftHand ? "off" : "main";
    String sc = this.scope.name().toLowerCase(Locale.ROOT);
    return base + "_" + hand + "_" + sc;
  }

  private void layoutWidgets() {
    if (this.scopeButton != null) {
      int sidePadding = 24;
      int maxMenuWidth = 800;
      int gap = 6;
      int row = 20;
      int panelGap = 12;
      int availableWidth = Math.max(260, this.width - sidePadding * 2);
      int totalWidth = Math.min(maxMenuWidth, availableWidth);
      int targetPanelWidth = MathHelper.clamp(totalWidth / 3, 220, 300);
      int leftWidth = totalWidth - targetPanelWidth - panelGap;
      this.compactLayout = leftWidth < 280;
      if (this.compactLayout) {
        leftWidth = totalWidth;
        targetPanelWidth = totalWidth;
      }

      int top = this.computeContainerTop(this.compactLayout, row, gap);
      int leftX = (this.width - totalWidth) / 2;
      this.containerLeft = leftX;
      this.containerRight = leftX + totalWidth;
      int rightX = this.compactLayout ? leftX : leftX + leftWidth + panelGap;
      if (this.compactLayout) {
        int headerW = (leftWidth - gap * 3) / 4;
        this.place(this.scopeButton, leftX, top, headerW);
        this.place(this.handButton, leftX + headerW + gap, top, headerW);
        this.place(this.targetButton, leftX + (headerW + gap) * 2, top, headerW);
        this.place(this.kindButton, leftX + (headerW + gap) * 3, top, leftWidth - (headerW + gap) * 3);
      } else {
        int scopeW = Math.min(120, Math.max(96, leftWidth / 4));
        int handW = Math.min(95, Math.max(80, leftWidth / 5));
        int targetW = Math.min(110, Math.max(92, leftWidth / 6));
        int kindW = leftWidth - scopeW - handW - targetW - gap * 3;
        this.place(this.scopeButton, leftX, top, scopeW);
        this.place(this.handButton, leftX + scopeW + gap, top, handW);
        this.place(this.targetButton, leftX + scopeW + gap + handW + gap, top, targetW);
        this.place(this.kindButton, leftX + scopeW + gap + handW + gap + targetW + gap, top, kindW);
      }

      int y = top + row + 2;
      this.place(this.offX, leftX, y, leftWidth);
      y += row + 2;
      this.place(this.offY, leftX, y, leftWidth);
      y += row + 2;
      this.place(this.offZ, leftX, y, leftWidth);
      y += row + 2;
      if (!this.shouldHideArmGlobalRotationControls()) {
        this.place(this.rotX, leftX, y, leftWidth);
        y += row + 2;
        this.place(this.rotY, leftX, y, leftWidth);
        y += row + 2;
        this.place(this.rotZ, leftX, y, leftWidth);
        y += row + 2;
      }

      this.place(this.scale, leftX, y, leftWidth);
      y += row + 2;
      this.place(this.pivotX, leftX, y, leftWidth);
      y += row + 2;
      this.place(this.pivotY, leftX, y, leftWidth);
      y += row + 2;
      this.place(this.pivotZ, leftX, y, leftWidth);
      y += row + gap;
      int profileY = this.compactLayout ? y + row + gap + 12 : top;
      int listRows = 6;
      int listRowHeight = 14;
      int listPadding = 4;
      int listHeight = listRows * listRowHeight + listPadding * 2;
      this.profileListX = rightX;
      this.profileListY = profileY - this.scrollOffset;
      this.profileListW = targetPanelWidth;
      this.profileListH = listHeight;
      this.layoutProfileRowButtons();
      profileY += listHeight + 6;
      this.place(this.profileNameBox, rightX, profileY, targetPanelWidth);
      profileY += row + 4;
      int profileActionW = (targetPanelWidth - gap) / 2;
      this.place(this.saveProfileButton, rightX, profileY, profileActionW);
      this.place(this.loadProfileButton, rightX + profileActionW + gap, profileY, targetPanelWidth - profileActionW - gap);
      profileY += row + 2;
      this.place(this.deleteProfileButton, rightX, profileY, targetPanelWidth);
      profileY += row + 14;
      int doneY = profileY + row + 2;
      int openFolderY = Math.max(profileY, doneY - (row + 8));
      this.place(this.importProfileButton, rightX, openFolderY, targetPanelWidth);
      this.place(this.doneButton, rightX, doneY, targetPanelWidth);
      profileY = doneY + row + gap;
      int actionY = Math.max(y, doneY);
      int actionW = (leftWidth - gap * 3) / 4;
      int lastActionW = leftWidth - actionW * 3 - gap * 3;
      this.place(this.resetButton, leftX, actionY, actionW);
      this.place(this.resetCurrentButton, leftX + actionW + gap, actionY, actionW);
      this.place(this.mirrorButton, leftX + (actionW + gap) * 2, actionY, actionW);
      this.place(this.reloadTuningButton, leftX + (actionW + gap) * 3, actionY, lastActionW);
      int leftBottom = actionY + row + gap;
      int contentBottom = Math.max(leftBottom, profileY) + 8;
      this.maxScroll = Math.max(0, contentBottom - (this.height - 8));
      this.scrollOffset = MathHelper.clamp(this.scrollOffset, 0, this.maxScroll);
      if (this.maxScroll > 0) {
        this.reflowWithScroll(totalWidth, leftX, leftWidth, rightX, targetPanelWidth, top, gap, row);
      } else {
        this.profilesTitleX = rightX;
        this.profilesTitleY = this.profileTitleY(top, this.compactLayout, leftBottom);
      }

      this.updateWorkbenchPanelRects(leftX, leftWidth, rightX, targetPanelWidth);
      this.updateMainScrollbarRects();
      this.updateProfileScrollbarRects();
      if (this.kindButton != null) {
        this.kindButton.setMessage(this.kindButtonLabel());
      }
    }
  }

  private int computeContainerTop(boolean compact, int row, int gap) {
    int headerHeight = row + 2;
    int sliderHeight = (row + 2) * 9 + row + gap;
    int actionHeight = row + gap;
    int leftColumnHeight = headerHeight + sliderHeight + actionHeight;
    int listRows = 6;
    int listRowHeight = 14;
    int listPadding = 4;
    int listHeight = listRows * listRowHeight + listPadding * 2;
    int rightColumnHeight = listHeight + 6;
    rightColumnHeight += row + 4;
    rightColumnHeight += row + 2;
    rightColumnHeight += row + 14;
    rightColumnHeight += row + 2;
    rightColumnHeight += row + gap;
    int contentHeight = compact ? leftColumnHeight + 12 + rightColumnHeight : Math.max(leftColumnHeight, rightColumnHeight);
    return Math.max(12, (this.height - contentHeight) / 2);
  }

  private void reflowWithScroll(int totalWidth, int leftX, int leftWidth, int rightX, int panelWidth, int top, int gap, int row) {
    if (this.compactLayout) {
      int headerW = (leftWidth - gap * 3) / 4;
      this.place(this.scopeButton, leftX, top, headerW);
      this.place(this.handButton, leftX + headerW + gap, top, headerW);
      this.place(this.targetButton, leftX + (headerW + gap) * 2, top, headerW);
      this.place(this.kindButton, leftX + (headerW + gap) * 3, top, leftWidth - (headerW + gap) * 3);
    } else {
      int scopeW = Math.min(120, Math.max(96, leftWidth / 4));
      int handW = Math.min(95, Math.max(80, leftWidth / 5));
      int targetW = Math.min(110, Math.max(92, leftWidth / 6));
      int kindW = leftWidth - scopeW - handW - targetW - gap * 3;
      this.place(this.scopeButton, leftX, top, scopeW);
      this.place(this.handButton, leftX + scopeW + gap, top, handW);
      this.place(this.targetButton, leftX + scopeW + gap + handW + gap, top, targetW);
      this.place(this.kindButton, leftX + scopeW + gap + handW + gap + targetW + gap, top, kindW);
    }

    int y = top + row + 2;
    this.place(this.offX, leftX, y, leftWidth);
    y += row + 2;
    this.place(this.offY, leftX, y, leftWidth);
    y += row + 2;
    this.place(this.offZ, leftX, y, leftWidth);
    y += row + 2;
    if (!this.shouldHideArmGlobalRotationControls()) {
      this.place(this.rotX, leftX, y, leftWidth);
      y += row + 2;
      this.place(this.rotY, leftX, y, leftWidth);
      y += row + 2;
      this.place(this.rotZ, leftX, y, leftWidth);
      y += row + 2;
    }

    this.place(this.scale, leftX, y, leftWidth);
    y += row + 2;
    this.place(this.pivotX, leftX, y, leftWidth);
    y += row + 2;
    this.place(this.pivotY, leftX, y, leftWidth);
    y += row + 2;
    this.place(this.pivotZ, leftX, y, leftWidth);
    y += row + gap;
    int profileY = this.compactLayout ? y + row + gap + 12 : top;
    int listRows = 6;
    int listRowHeight = 14;
    int listPadding = 4;
    int listHeight = listRows * listRowHeight + listPadding * 2;
    this.profileListX = rightX;
    this.profileListY = profileY - this.scrollOffset;
    this.profileListW = panelWidth;
    this.profileListH = listHeight;
    this.layoutProfileRowButtons();
    profileY += listHeight + 6;
    this.place(this.profileNameBox, rightX, profileY, panelWidth);
    profileY += row + 4;
    int profileActionW = (panelWidth - gap) / 2;
    this.place(this.saveProfileButton, rightX, profileY, profileActionW);
    this.place(this.loadProfileButton, rightX + profileActionW + gap, profileY, panelWidth - profileActionW - gap);
    profileY += row + 2;
    this.place(this.deleteProfileButton, rightX, profileY, panelWidth);
    profileY += row + 14;
    int doneY = profileY + row + 2;
    int openFolderY = Math.max(profileY, doneY - (row + 8));
    this.place(this.importProfileButton, rightX, openFolderY, panelWidth);
    this.place(this.doneButton, rightX, doneY, panelWidth);
    int actionY = Math.max(y, doneY);
    int actionW = (leftWidth - gap * 3) / 4;
    int lastActionW = leftWidth - actionW * 3 - gap * 3;
    this.place(this.resetButton, leftX, actionY, actionW);
    this.place(this.resetCurrentButton, leftX + actionW + gap, actionY, actionW);
    this.place(this.mirrorButton, leftX + (actionW + gap) * 2, actionY, actionW);
    this.place(this.reloadTuningButton, leftX + (actionW + gap) * 3, actionY, lastActionW);
    int leftBottom = actionY + row + gap;
    this.profilesTitleX = rightX;
    this.profilesTitleY = this.profileTitleY(top, this.compactLayout, leftBottom);
    if (this.kindButton != null) {
      this.kindButton.setMessage(this.kindButtonLabel());
    }

    this.recalcDeleteConfirmLayout();
  }

  private int profileTitleY(int top, boolean compact, int leftBottom) {
    int profileTop = compact ? leftBottom + 12 : top;
    return profileTop - 12 - this.scrollOffset;
  }

  private void renderProfileList(DrawContext guiGraphics) {
    if (this.profileListW > 0 && this.profileListH > 0) {
      int x0 = this.profileListX;
      int y0 = this.profileListY;
      int x1 = this.profileListX + this.profileListW;
      int y1 = this.profileListY + this.profileListH;
      guiGraphics.fill(x0, y0, x1, y1, 1141641495);
      if (this.profiles.isEmpty()) {
        guiGraphics.drawTextWithShadow(this.textRenderer, Text.translatable("punchy.tuning.selection.none_item"), x0 + 6, y0 + 6, 10526880);
      }
    }
  }

  private void renderMainScrollbar(DrawContext guiGraphics) {
    if (this.maxScroll > 0) {
      int barW = 4;
      guiGraphics.fill(this.mainScrollX, this.mainScrollTop, this.mainScrollX + barW, this.mainScrollBottom, -1442840576);
      int trackH = Math.max(1, this.mainScrollBottom - this.mainScrollTop);
      int viewH = Math.max(1, this.height - 16);
      int contentH = viewH + this.maxScroll;
      int thumbH = Math.max(10, Math.round(trackH * ((float)viewH / contentH)));
      int thumbMax = Math.max(0, trackH - thumbH);
      int thumbOffset = this.maxScroll == 0 ? 0 : Math.round(thumbMax * ((float)this.scrollOffset / this.maxScroll));
      int thumbTop = this.mainScrollTop + thumbOffset;
      guiGraphics.fill(this.mainScrollX, thumbTop, this.mainScrollX + barW, Math.min(this.mainScrollBottom, thumbTop + thumbH), -1);
    }
  }

  private void renderProfileScrollbar(DrawContext guiGraphics) {
    int maxListScroll = this.maxProfileScroll();
    if (maxListScroll > 0 && this.profileListH > 0) {
      int barW = 4;
      guiGraphics.fill(this.profileScrollX, this.profileScrollTop, this.profileScrollX + barW, this.profileScrollBottom, -1442840576);
      int trackH = Math.max(1, this.profileScrollBottom - this.profileScrollTop);
      int visible = Math.max(1, this.visibleProfileRows());
      int total = Math.max(visible, this.profiles.size());
      int thumbH = Math.max(10, Math.round(trackH * ((float)visible / total)));
      int thumbMax = Math.max(0, trackH - thumbH);
      int thumbOffset = maxListScroll == 0 ? 0 : Math.round(thumbMax * ((float)this.profileListScroll / maxListScroll));
      int thumbTop = this.profileScrollTop + thumbOffset;
      guiGraphics.fill(this.profileScrollX, thumbTop, this.profileScrollX + barW, Math.min(this.profileScrollBottom, thumbTop + thumbH), -1);
    }
  }

  private int visibleProfileRows() {
    if (this.profileListH <= 0) {
      return 1;
    } else {
      int rows = (this.profileListH - 8) / 14;
      return Math.max(1, rows);
    }
  }

  private boolean isMouseOverProfileList(double mouseX, double mouseY) {
    return mouseX >= this.profileListX
      && mouseX < this.profileListX + this.profileListW
      && mouseY >= this.profileListY
      && mouseY < this.profileListY + this.profileListH;
  }

  private boolean isMouseOverMainScrollbar(double mouseX, double mouseY) {
    return mouseX >= this.mainScrollX && mouseX < this.mainScrollX + 4 && mouseY >= this.mainScrollTop && mouseY < this.mainScrollBottom;
  }

  private boolean isMouseOverProfileScrollbar(double mouseX, double mouseY) {
    return mouseX >= this.profileScrollX && mouseX < this.profileScrollX + 4 && mouseY >= this.profileScrollTop && mouseY < this.profileScrollBottom;
  }

  private boolean trySelectProfileFromList(double mouseX, double mouseY) {
    if (this.isMouseOverProfileList(mouseX, mouseY) && !this.profiles.isEmpty()) {
      int relativeY = (int)mouseY - (this.profileListY + 4);
      int row = relativeY / 14;
      if (row < 0) {
        return false;
      } else {
        int index = this.profileListScroll + row;
        if (index >= 0 && index < this.profiles.size()) {
          this.selectedProfile = index;
          String selectedName = this.selectedProfileName();
          if (selectedName != null) {
            this.profileNameBox.setText(selectedName);
          }

          this.updateProfileRowButtons();
          return true;
        } else {
          return false;
        }
      }
    } else {
      return false;
    }
  }

  private void ensureSelectedVisibleInProfileList() {
    if (this.selectedProfile >= 0) {
      int visible = this.visibleProfileRows();
      if (this.selectedProfile < this.profileListScroll) {
        this.profileListScroll = this.selectedProfile;
      } else if (this.selectedProfile >= this.profileListScroll + visible) {
        this.profileListScroll = this.selectedProfile - visible + 1;
      }

      int maxListScroll = Math.max(0, this.profiles.size() - visible);
      this.profileListScroll = MathHelper.clamp(this.profileListScroll, 0, maxListScroll);
    }
  }

  private void updateMainScrollbarRects() {
    this.mainScrollX = Math.max(6, this.containerRight + 6);
    if (this.mainScrollX > this.width - 8) {
      this.mainScrollX = this.width - 8;
    }

    this.mainScrollTop = 18;
    this.mainScrollBottom = Math.max(this.mainScrollTop + 12, this.height - 18);
  }

  private void updateProfileScrollbarRects() {
    this.profileScrollX = Math.max(this.profileListX + 2, this.profileListX + this.profileListW - 6);
    this.profileScrollTop = this.profileListY + 2;
    this.profileScrollBottom = this.profileListY + Math.max(6, this.profileListH - 2);
  }

  private void updateMainScrollFromMouse(double mouseY) {
    int trackH = Math.max(1, this.mainScrollBottom - this.mainScrollTop);
    int knobCenter = MathHelper.clamp((int)Math.round(mouseY) - this.mainScrollTop, 0, trackH);
    int newOffset = (int)Math.round((double)knobCenter / trackH * this.maxScroll);
    this.scrollOffset = MathHelper.clamp(newOffset, 0, this.maxScroll);
    this.layoutWidgets();
  }

  private void updateProfileScrollFromMouse(double mouseY) {
    int maxListScroll = this.maxProfileScroll();
    int trackH = Math.max(1, this.profileScrollBottom - this.profileScrollTop);
    int knobCenter = MathHelper.clamp((int)Math.round(mouseY) - this.profileScrollTop, 0, trackH);
    int newOffset = (int)Math.round((double)knobCenter / trackH * maxListScroll);
    this.profileListScroll = MathHelper.clamp(newOffset, 0, maxListScroll);
    this.updateProfileRowButtons();
  }

  private int maxProfileScroll() {
    return Math.max(0, this.profiles.size() - this.visibleProfileRows());
  }

  private void updateWorkbenchPanelRects(int leftX, int leftWidth, int rightX, int rightWidth) {
    int mainLeft = Math.min(leftX, rightX) - 10;
    int mainRight = Math.max(leftX + leftWidth, rightX + rightWidth) + 10;
    int topY = Math.min(this.scopeButton.getY(), this.profileListY) - 12;
    int bottomY = Math.max(
        this.reloadTuningButton.getY() + this.reloadTuningButton.getHeight(), this.doneButton.getY() + this.doneButton.getHeight()
      )
      + 10;
    this.mainPanelLeft = MathHelper.clamp(mainLeft, 4, this.width - 4);
    this.mainPanelRight = MathHelper.clamp(mainRight, 4, this.width - 4);
    this.mainPanelTop = MathHelper.clamp(topY, 4, this.height - 4);
    this.mainPanelBottom = MathHelper.clamp(bottomY, 4, this.height - 4);
    if (this.mainPanelBottom <= this.mainPanelTop + 2) {
      this.mainPanelBottom = Math.min(this.height - 4, this.mainPanelTop + 3);
    }

    this.leftPanelLeft = MathHelper.clamp(leftX - 4, 4, this.width - 4);
    this.leftPanelRight = MathHelper.clamp(leftX + leftWidth + 4, 4, this.width - 4);
    this.leftPanelTop = MathHelper.clamp(this.scopeButton.getY() - 6, 4, this.height - 4);
    this.leftPanelBottom = MathHelper.clamp(this.reloadTuningButton.getY() + this.reloadTuningButton.getHeight() + 6, 4, this.height - 4);
    if (this.leftPanelBottom <= this.leftPanelTop + 2) {
      this.leftPanelBottom = Math.min(this.height - 4, this.leftPanelTop + 3);
    }

    this.rightPanelLeft = MathHelper.clamp(rightX - 4, 4, this.width - 4);
    this.rightPanelRight = MathHelper.clamp(rightX + rightWidth + 4, 4, this.width - 4);
    this.rightPanelTop = MathHelper.clamp(this.profileListY - 6, 4, this.height - 4);
    this.rightPanelBottom = MathHelper.clamp(this.doneButton.getY() + this.doneButton.getHeight() + 6, 4, this.height - 4);
    if (this.rightPanelBottom <= this.rightPanelTop + 2) {
      this.rightPanelBottom = Math.min(this.height - 4, this.rightPanelTop + 3);
    }

    this.recalcDeleteConfirmLayout();
  }

  private void openDeleteProfileConfirm() {
    String name = this.selectedProfileName();
    if (name != null && !name.isBlank()) {
      this.pendingDeleteProfileName = name;
      this.deleteProfileConfirmOpen = true;
      this.activeSlider = null;
      this.applyFocusVisibility();
      this.recalcDeleteConfirmLayout();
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
    boolean ok = name != null && !name.isBlank() && TuningProfileManager.deleteProfile(name);
    if (ok) {
      ok = TuningProfileManager.unloadActiveProfileToDefault();
      if (ok) {
        this.hasUnsavedProfileChanges = false;
        this.loadFromCurrentProfile();
      }
    }

    this.statusMessage = ok
      ? Text.translatable("punchy.tuning.ui.status.profile_deleted", new Object[]{name}).getString()
      : Text.translatable("punchy.tuning.ui.status.profile_delete_failed").getString();
    this.cancelDeleteProfileConfirm();
    this.refreshProfiles(true);
  }

  private void recalcDeleteConfirmLayout() {
    int modalWidth = Math.min(380, Math.max(260, this.mainPanelRight - this.mainPanelLeft - 48));
    int modalHeight = 112;
    this.deleteModalLeft = this.mainPanelLeft + (this.mainPanelRight - this.mainPanelLeft - modalWidth) / 2;
    this.deleteModalTop = this.mainPanelTop + (this.mainPanelBottom - this.mainPanelTop - modalHeight) / 2;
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

  private void drawDeleteProfileConfirmOverlay(DrawContext guiGraphics, int mouseX, int mouseY) {
    if (this.deleteProfileConfirmOpen) {
      guiGraphics.getMatrices().push();
      guiGraphics.getMatrices().translate(0.0F, 0.0F, 500.0F);
      guiGraphics.fill(this.mainPanelLeft, this.mainPanelTop, this.mainPanelRight, this.mainPanelBottom, -1610612736);
      guiGraphics.fill(this.deleteModalLeft, this.deleteModalTop, this.deleteModalRight, this.deleteModalBottom, -15657446);
      int border = -11641751;
      guiGraphics.fill(this.deleteModalLeft, this.deleteModalTop, this.deleteModalRight, this.deleteModalTop + 1, border);
      guiGraphics.fill(this.deleteModalLeft, this.deleteModalBottom - 1, this.deleteModalRight, this.deleteModalBottom, border);
      guiGraphics.fill(this.deleteModalLeft, this.deleteModalTop, this.deleteModalLeft + 1, this.deleteModalBottom, border);
      guiGraphics.fill(this.deleteModalRight - 1, this.deleteModalTop, this.deleteModalRight, this.deleteModalBottom, border);
      Text title = nonBlankTranslatable("punchy.tuning.ui.confirm_delete_profile.title", "Voce realmente quer fazer isso?");
      String targetName = this.pendingDeleteProfileName == null ? "-" : this.pendingDeleteProfileName;
      Text message = nonBlankTranslatable("punchy.tuning.ui.confirm_delete_profile.message", "Delete profile \"" + targetName + "\"?", targetName);
      String titleText = title.getString();
      String messageText = message.getString();
      int titleX = this.deleteModalLeft + (this.deleteModalRight - this.deleteModalLeft - this.textRenderer.getWidth(titleText)) / 2;
      int messageX = this.deleteModalLeft + (this.deleteModalRight - this.deleteModalLeft - this.textRenderer.getWidth(messageText)) / 2;
      guiGraphics.drawTextWithShadow(this.textRenderer, titleText, titleX, this.deleteModalTop + 12, -1);
      guiGraphics.drawTextWithShadow(this.textRenderer, messageText, messageX, this.deleteModalTop + 34, -3747624);
      boolean hoverCancel = isMouseInside(
        mouseX, mouseY, this.deleteCancelButtonLeft, this.deleteCancelButtonTop, this.deleteCancelButtonRight, this.deleteCancelButtonBottom
      );
      boolean hoverConfirm = isMouseInside(
        mouseX, mouseY, this.deleteConfirmButtonLeft, this.deleteConfirmButtonTop, this.deleteConfirmButtonRight, this.deleteConfirmButtonBottom
      );
      this.drawModalButton(
        guiGraphics,
        this.deleteCancelButtonLeft,
        this.deleteCancelButtonTop,
        this.deleteCancelButtonRight,
        this.deleteCancelButtonBottom,
        hoverCancel,
        false,
        nonBlankTranslatable("gui.cancel", "Cancel")
      );
      this.drawModalButton(
        guiGraphics,
        this.deleteConfirmButtonLeft,
        this.deleteConfirmButtonTop,
        this.deleteConfirmButtonRight,
        this.deleteConfirmButtonBottom,
        hoverConfirm,
        true,
        nonBlankTranslatable("punchy.tuning.ui.confirm_delete_profile.confirm", "Delete")
      );
      guiGraphics.getMatrices().pop();
    }
  }

  private void drawModalButton(DrawContext guiGraphics, int left, int top, int right, int bottom, boolean hovered, boolean destructive, Text label) {
    int fill = destructive ? (hovered ? -7459282 : -9690590) : (hovered ? -12958126 : -13682107);
    int border = destructive ? -3048067 : -7429710;
    guiGraphics.fill(left, top, right, bottom, fill);
    guiGraphics.fill(left, top, right, top + 1, border);
    guiGraphics.fill(left, bottom - 1, right, bottom, border);
    guiGraphics.fill(left, top, left + 1, bottom, border);
    guiGraphics.fill(right - 1, top, right, bottom, border);
    String labelText = label.getString();
    int textX = left + (right - left - this.textRenderer.getWidth(labelText)) / 2;
    int textY = top + (bottom - top - 8) / 2;
    guiGraphics.drawTextWithShadow(this.textRenderer, labelText, textX, textY, -1);
  }

  private static boolean isMouseInside(double mouseX, double mouseY, int left, int top, int right, int bottom) {
    return mouseX >= left && mouseX <= right && mouseY >= top && mouseY <= bottom;
  }

  private static Text nonBlankTranslatable(String key, String fallback, Object... args) {
    Text translated = Text.translatable(key, args);
    String resolved = translated.getString();
    return (Text)(resolved != null && !resolved.isBlank() && !resolved.equals(key) ? translated : Text.literal(fallback));
  }

  private void layoutProfileRowButtons() {
    int rowHeight = 14;
    int rowButtonHeight = rowHeight - 1;
    int startY = this.profileListY + 4;
    int rowWidth = Math.max(10, this.profileListW);

    for (int i = 0; i < this.profileRowButtons.size(); i++) {
      ButtonWidget rowButton = this.profileRowButtons.get(i);
      rowButton.setX(this.profileListX);
      rowButton.setY(startY + i * rowHeight);
      rowButton.setWidth(rowWidth);
      rowButton.setHeight(rowButtonHeight);
    }

    this.updateProfileRowButtons();
  }

  private void updateProfileRowButtons() {
    int visible = this.visibleProfileRows();
    int startIndex = MathHelper.clamp(this.profileListScroll, 0, Math.max(0, this.profiles.size() - visible));

    for (int i = 0; i < this.profileRowButtons.size(); i++) {
      ButtonWidget rowButton = this.profileRowButtons.get(i);
      int index = startIndex + i;
      if (index < this.profiles.size() && i < visible) {
        String name = this.profiles.get(index);
        boolean selected = index == this.selectedProfile;
        rowButton.visible = true;
        rowButton.active = true;
        rowButton.setMessage(Text.literal((selected ? "> " : "") + name));
      } else {
        rowButton.visible = false;
        rowButton.active = false;
        rowButton.setMessage(Text.empty());
      }
    }
  }

  private void selectProfileAtVisibleRow(int row) {
    int visible = this.visibleProfileRows();
    if (row >= 0 && row < visible) {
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
  }

  private boolean openProfilesFolder() {
    try {
      Path dir = TuningProfileManager.profilesDirectoryPath();
      Util.getOperatingSystem().open(dir);
      return true;
    } catch (Exception var4) {
      try {
        Path dirx = TuningProfileManager.profilesDirectoryPath();
        if (Desktop.isDesktopSupported()) {
          Desktop.getDesktop().open(dirx.toFile());
          return true;
        }
      } catch (Exception var3) {
      }

      return false;
    }
  }

  private void place(ClickableWidget widget, int x, int baseY, int width) {
    widget.setX(x);
    widget.setY(baseY - this.scrollOffset);
    widget.setWidth(width);
  }

  private void applyFocusVisibility() {
    boolean hideArmGlobalRotation = this.shouldHideArmGlobalRotationControls();
    boolean hidePivotInCurrentMode = this.isArmEditor() || this.isFishingLineEditor();
    if (this.activeSlider != null) {
      for (ClickableWidget widget : this.uiWidgets) {
        boolean keep = widget == this.activeSlider;
        widget.visible = keep;
        widget.active = keep;
      }
    } else {
      for (ClickableWidget widget : this.uiWidgets) {
        widget.visible = true;
        widget.active = true;
      }

      ToolTuning.Profile profile = this.isItemEditor() ? this.getCurrentProfile() : null;
      ArmToolTuning.Profile armProfile = this.isArmEditor() ? this.getCurrentArmProfile() : null;
      FishingLineProxyTuning.Profile fishingLineProfile = this.isFishingLineEditor() ? this.getCurrentFishingLineProfile() : null;
      boolean has = this.isArmEditor() ? armProfile != null : (this.isFishingLineEditor() ? fishingLineProfile != null : profile != null);

      for (TuningWorkbenchScreen.FloatSlider slider : this.sliders) {
        slider.active = has;
        if (hidePivotInCurrentMode && slider.isPivotSlider()) {
          slider.visible = false;
          slider.active = false;
        } else if (hideArmGlobalRotation && slider.isRotationSlider()) {
          slider.visible = false;
          slider.active = false;
        } else {
          slider.visible = true;
        }
      }

      if (this.kindButton != null) {
        this.kindButton.active = false;
      }
    }
  }

  private <T extends ClickableWidget> T addUiWidget(T widget) {
    T added = (T)this.addDrawableChild(widget);
    this.uiWidgets.add(added);
    return added;
  }

  private void normalizeScopeForTarget() {
    if (!this.isArmEditor()) {
      this.scope = TuningWorkbenchScreen.Scope.SPECIFIC;
    }

    if (this.isFishingLineEditor() && !this.isHeldFishingRod()) {
      this.editorTarget = TuningWorkbenchScreen.EditorTarget.ITEM;
    }
  }

  private void cycleEditorTarget() {
    if (this.editorTarget == TuningWorkbenchScreen.EditorTarget.ITEM) {
      this.editorTarget = TuningWorkbenchScreen.EditorTarget.ARM;
    } else if (this.editorTarget == TuningWorkbenchScreen.EditorTarget.ARM) {
      this.editorTarget = this.isHeldFishingRod() ? TuningWorkbenchScreen.EditorTarget.FISHING_LINE : TuningWorkbenchScreen.EditorTarget.ITEM;
    } else {
      this.editorTarget = TuningWorkbenchScreen.EditorTarget.ITEM;
    }
  }

  private boolean isItemEditor() {
    return this.editorTarget == TuningWorkbenchScreen.EditorTarget.ITEM;
  }

  private boolean isArmEditor() {
    return this.editorTarget == TuningWorkbenchScreen.EditorTarget.ARM;
  }

  private boolean isFishingLineEditor() {
    return this.editorTarget == TuningWorkbenchScreen.EditorTarget.FISHING_LINE;
  }

  private FishingLineProxyTuning.Profile getCurrentFishingLineProfile() {
    return !this.isHeldFishingRod() ? null : FishingLineProxyTuning.get(FishingLineProxyTuning.Kind.ROD, this.selectedHandTargetsLeftArm());
  }

  private boolean isHeldFishingRod() {
    return this.isFishingRodStack(this.heldItemStack());
  }

  private boolean isFishingRodStack(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      Identifier id = Registries.ITEM.getId(stack.getItem());
      return id != null && "minecraft".equals(id.getNamespace()) && "fishing_rod".equals(id.getPath());
    } else {
      return false;
    }
  }

  private static FishingLineProxyTuning.Profile copyFishingLineProfile(FishingLineProxyTuning.Profile src) {
    return src == null ? null : new FishingLineProxyTuning.Profile(src.offX, src.offY, src.offZ, src.rotX, src.rotY, src.rotZ, src.scale);
  }

  private boolean isArmSpecificEmptyHandTarget() {
    return this.isArmEditor() && this.scope == TuningWorkbenchScreen.Scope.SPECIFIC && this.heldItemId() == null;
  }

  private boolean shouldHideArmGlobalRotationControls() {
    return this.isArmEditor() && this.scope == TuningWorkbenchScreen.Scope.GLOBAL;
  }

  private PlayerArmModelLayer.ToolKind currentArmKind() {
    PlayerArmModelLayer.ToolKind mappedKind = this.armKindForSelectedItemKind();
    if (mappedKind != null) {
      return mappedKind;
    } else {
      MinecraftClient mc = MinecraftClient.getInstance();
      ItemStack stack = ItemStack.EMPTY;
      if (mc != null && mc.player != null) {
        stack = mc.player.getStackInHand(this.leftHand ? Hand.OFF_HAND : Hand.MAIN_HAND);
      }

      return ToolKindResolver.resolveArmKind(stack, PlayerArmModelLayer.ToolKind.AXE);
    }
  }

  private PlayerArmModelLayer.ToolKind armKindForSelectedItemKind() {
    try {
      return PlayerArmModelLayer.ToolKind.valueOf(this.selectedKind.name());
    } catch (IllegalArgumentException var2) {
      return null;
    }
  }

  private ArmToolTuning.Profile getCurrentArmProfile() {
    PlayerArmModelLayer.ToolKind armKind = this.currentArmKind();
    boolean targetLeftArm = this.selectedHandTargetsLeftArm();

    return switch (this.scope) {
      case GLOBAL -> ArmToolTuning.getGlobal(targetLeftArm);
      case SPECIFIC -> {
        Identifier id = this.heldItemId();
        yield id == null
          ? ArmToolTuning.get(PlayerArmModelLayer.ToolKind.EMPTY_HAND, targetLeftArm)
          : ArmToolTuning.getSpecificProfile(id, armKind, targetLeftArm);
      }
    };
  }

  private ArmToolTuning.Profile armEditorBaseProfile() {
    if (!this.isArmEditor()) {
      return new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
    } else {
      boolean targetLeftArm = this.selectedHandTargetsLeftArm();

      return switch (this.scope) {
        case GLOBAL -> PunchyTuningConfig.getDefaultGlobalArmBase(targetLeftArm);
        case SPECIFIC -> new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      };
    }
  }

  private boolean selectedHandTargetsLeftArm() {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null && mc.player != null) {
      boolean mainArmIsLeft = mc.player.getMainArm() == Arm.LEFT;
      return this.leftHand ? !mainArmIsLeft : mainArmIsLeft;
    } else {
      return this.leftHand;
    }
  }

  private void applyArmGlobalToAllSpecifics(boolean left, ArmToolTuning.Profile newGlobal) {
    if (newGlobal != null) {
      Map<Identifier, ArmToolTuning.SpecificSnapshot> specifics = ArmToolTuning.snapshotSpecifics();

      for (Entry<Identifier, ArmToolTuning.SpecificSnapshot> entry : specifics.entrySet()) {
        Identifier id = entry.getKey();
        ArmToolTuning.SpecificSnapshot snap = entry.getValue();
        if (id != null && snap != null) {
          ArmToolTuning.Profile right = snap.right();
          ArmToolTuning.Profile leftProfile = snap.left();
          ArmToolTuning.Profile target = left ? leftProfile : right;
          if (target != null) {
            target.offX = newGlobal.offX;
            target.offY = newGlobal.offY;
            target.offZ = newGlobal.offZ;
            target.rotX = newGlobal.rotX;
            target.rotY = newGlobal.rotY;
            target.rotZ = newGlobal.rotZ;
            target.scale = newGlobal.scale;
          }

          ArmToolTuning.applySpecific(id, snap.kind(), right, leftProfile);
        }
      }
    }
  }

  private static enum EditorTarget {
    ITEM,
    ARM,
    FISHING_LINE;

    private EditorTarget() {
    }
  }

  private static final class FloatSlider extends SliderWidget {
    private final String key;
    private float min;
    private float max;
    private final Consumer<Float> onChanged;
    private boolean draggingRelative;
    private double dragStartMouseX;
    private double dragStartValue;

    private FloatSlider(int x, int y, int width, int height, String key, float min, float max, Consumer<Float> onChanged) {
      super(x, y, width, height, Text.empty(), 0.0);
      this.key = key;
      this.min = min;
      this.max = max;
      this.onChanged = onChanged;
      this.setFloat(0.0F);
    }

    private float getFloat() {
      return MathHelper.lerp((float)this.value, this.min, this.max);
    }

    private void setFloat(float value) {
      float clamped = MathHelper.clamp(value, this.min, this.max);
      this.value = (clamped - this.min) / (this.max - this.min);
      this.updateMessage();
    }

    private void setRange(float min, float max) {
      if (!(max <= min)) {
        float current = this.getFloat();
        this.min = min;
        this.max = max;
        this.setFloat(current);
      }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (this.visible && this.active && button == 0 && this.isMouseOver(mouseX, mouseY)) {
        this.draggingRelative = true;
        this.dragStartMouseX = mouseX;
        this.dragStartValue = this.value;
        this.setFocused(true);
        return true;
      } else {
        return false;
      }
    }

    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
      if (this.draggingRelative && button == 0) {
        int travel = Math.max(1, this.getWidth() - 8);
        double delta = (mouseX - this.dragStartMouseX) / travel;
        this.value = MathHelper.clamp(this.dragStartValue + delta, 0.0, 1.0);
        this.updateMessage();
        this.applyValue();
        return true;
      } else {
        return false;
      }
    }

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
      if (button == 0 && this.draggingRelative) {
        this.draggingRelative = false;
        return true;
      } else {
        return false;
      }
    }

    private void drawStyled(DrawContext guiGraphics, int mouseX, int mouseY) {
      if (this.visible) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && mc.textRenderer != null) {
          int left = this.getX();
          int top = this.getY();
          int right = left + this.getWidth();
          int bottom = top + this.getHeight();
          boolean hovered = mouseX >= left && mouseX < right && mouseY >= top && mouseY < bottom;
          boolean focused = this.isFocused();
          String label = displayKey(this.key);
          String valueText = String.format(Locale.ROOT, "%.3f", this.getFloat());
          int textY = top + (this.getHeight() - 8) / 2;
          int labelX = left + 10;
          int valueX = right - 10 - mc.textRenderer.getWidth(valueText);
          int maxLabelWidth = Math.max(10, valueX - labelX - 16);
          String clippedLabel = mc.textRenderer.trimToWidth(label, maxLabelWidth);
          int trackLeft = labelX + mc.textRenderer.getWidth(clippedLabel) + 10;
          int trackRight = valueX - 8;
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
            border = -7485697;
            textColor = -1;
          }

          guiGraphics.fill(left, top, right, bottom, fill);
          guiGraphics.fill(left, top, right, top + 1, border);
          guiGraphics.fill(left, bottom - 1, right, bottom, border);
          guiGraphics.fill(left, top, left + 1, bottom, border);
          guiGraphics.fill(right - 1, top, right, bottom, border);
          int trackTop = top + this.getHeight() / 2 - 2;
          int trackBottom = trackTop + 4;
          guiGraphics.fill(trackLeft, trackTop, trackRight, trackBottom, -1441719774);
          int knobWidth = 8;
          int knobTravel = Math.max(0, trackWidth - knobWidth);
          int knobLeft = trackLeft + (int)Math.round(this.value * knobTravel);
          int knobRight = knobLeft + knobWidth;
          int fillRight = knobLeft + knobWidth / 2;
          guiGraphics.fill(trackLeft, trackTop, fillRight, trackBottom, -13869680);
          int knobFill = !this.active ? -11641751 : (!focused && !hovered ? -9798515 : -7485697);
          guiGraphics.fill(knobLeft, top + 2, knobRight, bottom - 2, knobFill);
          guiGraphics.fill(knobLeft, top + 2, knobRight, top + 3, -4732456);
          guiGraphics.fill(knobLeft, bottom - 3, knobRight, bottom - 2, -14404542);
          guiGraphics.drawTextWithShadow(mc.textRenderer, clippedLabel, labelX, textY, textColor);
          guiGraphics.drawTextWithShadow(mc.textRenderer, valueText, valueX, textY, textColor);
        }
      }
    }

    protected void updateMessage() {
      String v = String.format(Locale.ROOT, "%.3f", this.getFloat());
      this.setMessage(Text.literal(this.key + ": " + v));
    }

    protected void applyValue() {
      if (this.onChanged != null) {
        this.onChanged.accept(this.getFloat());
      }
    }

    private boolean isPivotSlider() {
      return "pivotX".equals(this.key) || "pivotY".equals(this.key) || "pivotZ".equals(this.key);
    }

    private boolean isRotationSlider() {
      return "rotX".equals(this.key) || "rotY".equals(this.key) || "rotZ".equals(this.key);
    }

    private static String displayKey(String key) {
      if (key != null && !key.isBlank()) {
        return switch (key) {
          case "offX" -> "Offset X";
          case "offY" -> "Offset Y";
          case "offZ" -> "Offset Z";
          case "rotX" -> "Rotation X";
          case "rotY" -> "Rotation Y";
          case "rotZ" -> "Rotation Z";
          case "pivotX" -> "Pivot X";
          case "pivotY" -> "Pivot Y";
          case "pivotZ" -> "Pivot Z";
          case "scale" -> "Scale";
          default -> key;
        };
      } else {
        return "";
      }
    }
  }

  private static enum Scope {
    GLOBAL("punchy.tuning.ui.scope.global"),
    SPECIFIC("punchy.tuning.ui.scope.specific");

    final String key;

    private Scope(String key) {
      this.key = key;
    }
  }
}
