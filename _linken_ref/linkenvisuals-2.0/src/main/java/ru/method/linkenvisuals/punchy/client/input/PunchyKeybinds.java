package ru.method.linkenvisuals.punchy.client.input;

import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import ru.method.linkenvisuals.punchy.client.debug.PunchyDebug;
import ru.method.linkenvisuals.punchy.client.debug.PunchyTuningIO;
import ru.method.linkenvisuals.punchy.platform.Services;

public class PunchyKeybinds {
  private static final String CATEGORY = "key.categories.punchy.tuning";
  private static KeyBinding axisXKey;
  private static KeyBinding axisYKey;
  private static KeyBinding axisZKey;
  private static KeyBinding toggleModeKey;
  private static KeyBinding targetArmRightKey;
  private static KeyBinding targetArmLeftKey;
  private static KeyBinding targetItemRightKey;
  private static KeyBinding targetItemLeftKey;
  private static KeyBinding increaseKey;
  private static KeyBinding decreaseKey;
  private static KeyBinding resetKey;
  private static KeyBinding printKey;
  private static KeyBinding saveKey;
  private static KeyBinding togglePivotKey;
  private static PunchyKeybinds.Mode mode = PunchyKeybinds.Mode.TRANSLATE;
  private static PunchyKeybinds.Axis axis = PunchyKeybinds.Axis.X;
  private static PunchyKeybinds.Target target = PunchyKeybinds.Target.ARM_RIGHT;

  public PunchyKeybinds() {
  }

  public static void register() {
    axisXKey = new KeyBinding("key.punchy.tuning.axis_x", 324, "key.categories.punchy.tuning");
    axisYKey = new KeyBinding("key.punchy.tuning.axis_y", 325, "key.categories.punchy.tuning");
    axisZKey = new KeyBinding("key.punchy.tuning.axis_z", 326, "key.categories.punchy.tuning");
    toggleModeKey = new KeyBinding("key.punchy.tuning.toggle_mode", 261, "key.categories.punchy.tuning");
    targetArmRightKey = new KeyBinding("key.punchy.tuning.target_arm_right", 327, "key.categories.punchy.tuning");
    targetArmLeftKey = new KeyBinding("key.punchy.tuning.target_arm_left", 328, "key.categories.punchy.tuning");
    targetItemRightKey = new KeyBinding("key.punchy.tuning.target_item_right", 329, "key.categories.punchy.tuning");
    targetItemLeftKey = new KeyBinding("key.punchy.tuning.target_item_left", 320, "key.categories.punchy.tuning");
    increaseKey = new KeyBinding("key.punchy.tuning.increase", 265, "key.categories.punchy.tuning");
    decreaseKey = new KeyBinding("key.punchy.tuning.decrease", 264, "key.categories.punchy.tuning");
    resetKey = new KeyBinding("key.punchy.tuning.reset", 82, "key.categories.punchy.tuning");
    printKey = new KeyBinding("key.punchy.tuning.print", 335, "key.categories.punchy.tuning");
    saveKey = new KeyBinding("key.punchy.tuning.save_session", 295, "key.categories.punchy.tuning");
    togglePivotKey = new KeyBinding("key.punchy.tuning.toggle_pivot", 296, "key.categories.punchy.tuning");
    Services.CLIENT.registerKeyMapping(axisXKey);
    Services.CLIENT.registerKeyMapping(axisYKey);
    Services.CLIENT.registerKeyMapping(axisZKey);
    Services.CLIENT.registerKeyMapping(toggleModeKey);
    Services.CLIENT.registerKeyMapping(targetArmRightKey);
    Services.CLIENT.registerKeyMapping(targetArmLeftKey);
    Services.CLIENT.registerKeyMapping(targetItemRightKey);
    Services.CLIENT.registerKeyMapping(targetItemLeftKey);
    Services.CLIENT.registerKeyMapping(increaseKey);
    Services.CLIENT.registerKeyMapping(decreaseKey);
    Services.CLIENT.registerKeyMapping(resetKey);
    Services.CLIENT.registerKeyMapping(printKey);
    Services.CLIENT.registerKeyMapping(saveKey);
    Services.CLIENT.registerKeyMapping(togglePivotKey);
    Services.CLIENT.registerClientTickEnd(PunchyKeybinds::handleTick);
  }

  private static void handleTick(MinecraftClient client) {
    if (client != null && client.player != null) {
      if (PunchyDebug.DEBUG_POSITION_ENABLED) {
        if (client.currentScreen == null) {
          PlayerEntity player = client.player;

          while (axisXKey.wasPressed()) {
            axis = PunchyKeybinds.Axis.X;
            toast(player, Text.translatable("punchy.tuning.toast.axis", new Object[]{axisLabel(axis)}));
          }

          while (axisYKey.wasPressed()) {
            axis = PunchyKeybinds.Axis.Y;
            toast(player, Text.translatable("punchy.tuning.toast.axis", new Object[]{axisLabel(axis)}));
          }

          while (axisZKey.wasPressed()) {
            axis = PunchyKeybinds.Axis.Z;
            toast(player, Text.translatable("punchy.tuning.toast.axis", new Object[]{axisLabel(axis)}));
          }

          while (toggleModeKey.wasPressed()) {
            mode = switch (mode) {
              case TRANSLATE -> PunchyKeybinds.Mode.ROTATE;
              case ROTATE -> PunchyKeybinds.Mode.SCALE;
              case SCALE -> PunchyKeybinds.Mode.PIVOT;
              case PIVOT -> PunchyKeybinds.Mode.TRANSLATE;
            };
            toast(player, Text.translatable("punchy.tuning.toast.mode", new Object[]{modeLabel(mode)}));
          }

          while (targetArmRightKey.wasPressed()) {
            target = PunchyKeybinds.Target.ARM_RIGHT;
            toast(player, Text.translatable("punchy.tuning.toast.target", new Object[]{targetLabel(target)}));
          }

          while (targetArmLeftKey.wasPressed()) {
            target = PunchyKeybinds.Target.ARM_LEFT;
            toast(player, Text.translatable("punchy.tuning.toast.target", new Object[]{targetLabel(target)}));
          }

          while (targetItemRightKey.wasPressed()) {
            target = PunchyKeybinds.Target.ITEM_RIGHT;
            toast(player, Text.translatable("punchy.tuning.toast.target", new Object[]{targetLabel(target)}));
          }

          while (targetItemLeftKey.wasPressed()) {
            target = PunchyKeybinds.Target.ITEM_LEFT;
            toast(player, Text.translatable("punchy.tuning.toast.target", new Object[]{targetLabel(target)}));
          }

          while (resetKey.wasPressed()) {
            resetTarget();
            toast(player, formatOffset());
          }

          boolean inc = increaseKey.isPressed() && !decreaseKey.isPressed();
          boolean dec = decreaseKey.isPressed() && !increaseKey.isPressed();
          if (inc || dec) {
            float delta = computeStep(client, mode);
            if (dec) {
              delta *= -1.0F;
            }

            applyDelta(delta, mode);
            toast(player, formatOffset());
          }

          while (printKey.wasPressed()) {
            player.sendMessage(formatOffset(), false);
          }

          while (saveKey.wasPressed()) {
            PunchyTuningIO.saveSession();
            player.sendMessage(Text.translatable("punchy.tuning.toast.saved_session", new Object[]{PunchyTuningIO.getSessionPath()}), false);
          }

          while (togglePivotKey.wasPressed()) {
            PunchyDebug.SHOW_GRIP_PIVOT = !PunchyDebug.SHOW_GRIP_PIVOT;
            toast(
              player,
              Text.translatable(
                "punchy.tuning.toast.grip_pivot",
                new Object[]{PunchyDebug.SHOW_GRIP_PIVOT ? Text.translatable("punchy.toggle.on") : Text.translatable("punchy.toggle.off")}
              )
            );
          }
        }
      }
    }
  }

  private static float computeStep(MinecraftClient client, PunchyKeybinds.Mode mode) {
    float base = mode == PunchyKeybinds.Mode.ROTATE ? 1.0F : 0.05F;
    if (mode == PunchyKeybinds.Mode.SCALE || mode == PunchyKeybinds.Mode.PIVOT) {
      base = 0.05F;
    }

    if (client.options != null) {
      if (client.options.sprintKey.isPressed()) {
        base *= 5.0F;
      }

      if (client.options.sneakKey.isPressed()) {
        base *= 0.2F;
      }
    }

    return base;
  }

  private static void applyDelta(float delta, PunchyKeybinds.Mode mode) {
    if (mode == PunchyKeybinds.Mode.SCALE) {
      addScale(delta);
    } else if (mode == PunchyKeybinds.Mode.PIVOT) {
      addPivot(delta);
    } else {
      switch (axis) {
        case X:
          if (mode == PunchyKeybinds.Mode.ROTATE) {
            addRotX(delta);
          } else {
            addPosX(delta);
          }
          break;
        case Y:
          if (mode == PunchyKeybinds.Mode.ROTATE) {
            addRotY(delta);
          } else {
            addPosY(delta);
          }
          break;
        case Z:
          if (mode == PunchyKeybinds.Mode.ROTATE) {
            addRotZ(delta);
          } else {
            addPosZ(delta);
          }
      }
    }
  }

  private static Text formatOffset() {
    float posX = getPosX();
    float posY = getPosY();
    float posZ = getPosZ();
    float rotX = getRotX();
    float rotY = getRotY();
    float rotZ = getRotZ();
    float scale = getScale();
    float pivotX = getPivotX();
    float pivotY = getPivotY();
    float pivotZ = getPivotZ();
    String posXStr = String.format(Locale.ROOT, "%.3f", posX);
    String posYStr = String.format(Locale.ROOT, "%.3f", posY);
    String posZStr = String.format(Locale.ROOT, "%.3f", posZ);
    String rotXStr = String.format(Locale.ROOT, "%.1f", rotX);
    String rotYStr = String.format(Locale.ROOT, "%.1f", rotY);
    String rotZStr = String.format(Locale.ROOT, "%.1f", rotZ);
    String scaleStr = String.format(Locale.ROOT, "%.3f", scale);
    String pivotXStr = String.format(Locale.ROOT, "%.3f", pivotX);
    String pivotYStr = String.format(Locale.ROOT, "%.3f", pivotY);
    String pivotZStr = String.format(Locale.ROOT, "%.3f", pivotZ);
    return Text.translatable(
      "punchy.tuning.offset_status",
      new Object[]{
        targetLabel(target), modeLabel(mode), axisLabel(axis), posXStr, posYStr, posZStr, rotXStr, rotYStr, rotZStr, scaleStr, pivotXStr, pivotYStr, pivotZStr
      }
    );
  }

  private static void resetTarget() {
    switch (target) {
      case ARM_RIGHT:
        PunchyDebug.ARM_R_POS_X = 0.0F;
        PunchyDebug.ARM_R_POS_Y = 0.0F;
        PunchyDebug.ARM_R_POS_Z = 0.0F;
        PunchyDebug.ARM_R_ROT_X = 0.0F;
        PunchyDebug.ARM_R_ROT_Y = 0.0F;
        PunchyDebug.ARM_R_ROT_Z = 0.0F;
        PunchyDebug.ARM_R_SCALE_X = 1.0F;
        PunchyDebug.ARM_R_SCALE_Y = 1.0F;
        PunchyDebug.ARM_R_SCALE_Z = 1.0F;
        break;
      case ARM_LEFT:
        PunchyDebug.ARM_L_POS_X = 0.0F;
        PunchyDebug.ARM_L_POS_Y = 0.0F;
        PunchyDebug.ARM_L_POS_Z = 0.0F;
        PunchyDebug.ARM_L_ROT_X = 0.0F;
        PunchyDebug.ARM_L_ROT_Y = 0.0F;
        PunchyDebug.ARM_L_ROT_Z = 0.0F;
        PunchyDebug.ARM_L_SCALE_X = 1.0F;
        PunchyDebug.ARM_L_SCALE_Y = 1.0F;
        PunchyDebug.ARM_L_SCALE_Z = 1.0F;
        break;
      case ITEM_RIGHT:
        PunchyDebug.ITEM_R_POS_X = 0.0F;
        PunchyDebug.ITEM_R_POS_Y = 0.0F;
        PunchyDebug.ITEM_R_POS_Z = 0.0F;
        PunchyDebug.ITEM_R_ROT_X = 0.0F;
        PunchyDebug.ITEM_R_ROT_Y = 0.0F;
        PunchyDebug.ITEM_R_ROT_Z = 0.0F;
        PunchyDebug.ITEM_R_SCALE_X = 1.0F;
        PunchyDebug.ITEM_R_SCALE_Y = 1.0F;
        PunchyDebug.ITEM_R_SCALE_Z = 1.0F;
        PunchyDebug.ITEM_R_PIVOT_X = 0.0F;
        PunchyDebug.ITEM_R_PIVOT_Y = 0.0F;
        PunchyDebug.ITEM_R_PIVOT_Z = 0.0F;
        break;
      case ITEM_LEFT:
        PunchyDebug.ITEM_L_POS_X = 0.0F;
        PunchyDebug.ITEM_L_POS_Y = 0.0F;
        PunchyDebug.ITEM_L_POS_Z = 0.0F;
        PunchyDebug.ITEM_L_ROT_X = 0.0F;
        PunchyDebug.ITEM_L_ROT_Y = 0.0F;
        PunchyDebug.ITEM_L_ROT_Z = 0.0F;
        PunchyDebug.ITEM_L_SCALE_X = 1.0F;
        PunchyDebug.ITEM_L_SCALE_Y = 1.0F;
        PunchyDebug.ITEM_L_SCALE_Z = 1.0F;
        PunchyDebug.ITEM_L_PIVOT_X = 0.0F;
        PunchyDebug.ITEM_L_PIVOT_Y = 0.0F;
        PunchyDebug.ITEM_L_PIVOT_Z = 0.0F;
    }
  }

  private static float getPosX() {
    return switch (target) {
      case ARM_RIGHT -> PunchyDebug.ARM_R_POS_X;
      case ARM_LEFT -> PunchyDebug.ARM_L_POS_X;
      case ITEM_RIGHT -> PunchyDebug.ITEM_R_POS_X;
      case ITEM_LEFT -> PunchyDebug.ITEM_L_POS_X;
    };
  }

  private static float getPosY() {
    return switch (target) {
      case ARM_RIGHT -> PunchyDebug.ARM_R_POS_Y;
      case ARM_LEFT -> PunchyDebug.ARM_L_POS_Y;
      case ITEM_RIGHT -> PunchyDebug.ITEM_R_POS_Y;
      case ITEM_LEFT -> PunchyDebug.ITEM_L_POS_Y;
    };
  }

  private static float getPosZ() {
    return switch (target) {
      case ARM_RIGHT -> PunchyDebug.ARM_R_POS_Z;
      case ARM_LEFT -> PunchyDebug.ARM_L_POS_Z;
      case ITEM_RIGHT -> PunchyDebug.ITEM_R_POS_Z;
      case ITEM_LEFT -> PunchyDebug.ITEM_L_POS_Z;
    };
  }

  private static float getRotX() {
    return switch (target) {
      case ARM_RIGHT -> PunchyDebug.ARM_R_ROT_X;
      case ARM_LEFT -> PunchyDebug.ARM_L_ROT_X;
      case ITEM_RIGHT -> PunchyDebug.ITEM_R_ROT_X;
      case ITEM_LEFT -> PunchyDebug.ITEM_L_ROT_X;
    };
  }

  private static float getRotY() {
    return switch (target) {
      case ARM_RIGHT -> PunchyDebug.ARM_R_ROT_Y;
      case ARM_LEFT -> PunchyDebug.ARM_L_ROT_Y;
      case ITEM_RIGHT -> PunchyDebug.ITEM_R_ROT_Y;
      case ITEM_LEFT -> PunchyDebug.ITEM_L_ROT_Y;
    };
  }

  private static float getRotZ() {
    return switch (target) {
      case ARM_RIGHT -> PunchyDebug.ARM_R_ROT_Z;
      case ARM_LEFT -> PunchyDebug.ARM_L_ROT_Z;
      case ITEM_RIGHT -> PunchyDebug.ITEM_R_ROT_Z;
      case ITEM_LEFT -> PunchyDebug.ITEM_L_ROT_Z;
    };
  }

  private static float getScale() {
    return switch (target) {
      case ARM_RIGHT -> PunchyDebug.ARM_R_SCALE_X;
      case ARM_LEFT -> PunchyDebug.ARM_L_SCALE_X;
      case ITEM_RIGHT -> PunchyDebug.ITEM_R_SCALE_X;
      case ITEM_LEFT -> PunchyDebug.ITEM_L_SCALE_X;
    };
  }

  private static float getPivotX() {
    return switch (target) {
      case ITEM_RIGHT -> PunchyDebug.ITEM_R_PIVOT_X;
      case ITEM_LEFT -> PunchyDebug.ITEM_L_PIVOT_X;
      default -> 0.0F;
    };
  }

  private static float getPivotY() {
    return switch (target) {
      case ITEM_RIGHT -> PunchyDebug.ITEM_R_PIVOT_Y;
      case ITEM_LEFT -> PunchyDebug.ITEM_L_PIVOT_Y;
      default -> 0.0F;
    };
  }

  private static float getPivotZ() {
    return switch (target) {
      case ITEM_RIGHT -> PunchyDebug.ITEM_R_PIVOT_Z;
      case ITEM_LEFT -> PunchyDebug.ITEM_L_PIVOT_Z;
      default -> 0.0F;
    };
  }

  private static void addPosX(float delta) {
    switch (target) {
      case ARM_RIGHT:
        PunchyDebug.ARM_R_POS_X += delta;
        break;
      case ARM_LEFT:
        PunchyDebug.ARM_L_POS_X += delta;
        break;
      case ITEM_RIGHT:
        PunchyDebug.ITEM_R_POS_X += delta;
        break;
      case ITEM_LEFT:
        PunchyDebug.ITEM_L_POS_X += delta;
    }
  }

  private static void addPosY(float delta) {
    switch (target) {
      case ARM_RIGHT:
        PunchyDebug.ARM_R_POS_Y += delta;
        break;
      case ARM_LEFT:
        PunchyDebug.ARM_L_POS_Y += delta;
        break;
      case ITEM_RIGHT:
        PunchyDebug.ITEM_R_POS_Y += delta;
        break;
      case ITEM_LEFT:
        PunchyDebug.ITEM_L_POS_Y += delta;
    }
  }

  private static void addPosZ(float delta) {
    switch (target) {
      case ARM_RIGHT:
        PunchyDebug.ARM_R_POS_Z += delta;
        break;
      case ARM_LEFT:
        PunchyDebug.ARM_L_POS_Z += delta;
        break;
      case ITEM_RIGHT:
        PunchyDebug.ITEM_R_POS_Z += delta;
        break;
      case ITEM_LEFT:
        PunchyDebug.ITEM_L_POS_Z += delta;
    }
  }

  private static void addRotX(float delta) {
    switch (target) {
      case ARM_RIGHT:
        PunchyDebug.ARM_R_ROT_X += delta;
        break;
      case ARM_LEFT:
        PunchyDebug.ARM_L_ROT_X += delta;
        break;
      case ITEM_RIGHT:
        PunchyDebug.ITEM_R_ROT_X += delta;
        break;
      case ITEM_LEFT:
        PunchyDebug.ITEM_L_ROT_X += delta;
    }
  }

  private static void addRotY(float delta) {
    switch (target) {
      case ARM_RIGHT:
        PunchyDebug.ARM_R_ROT_Y += delta;
        break;
      case ARM_LEFT:
        PunchyDebug.ARM_L_ROT_Y += delta;
        break;
      case ITEM_RIGHT:
        PunchyDebug.ITEM_R_ROT_Y += delta;
        break;
      case ITEM_LEFT:
        PunchyDebug.ITEM_L_ROT_Y += delta;
    }
  }

  private static void addRotZ(float delta) {
    switch (target) {
      case ARM_RIGHT:
        PunchyDebug.ARM_R_ROT_Z += delta;
        break;
      case ARM_LEFT:
        PunchyDebug.ARM_L_ROT_Z += delta;
        break;
      case ITEM_RIGHT:
        PunchyDebug.ITEM_R_ROT_Z += delta;
        break;
      case ITEM_LEFT:
        PunchyDebug.ITEM_L_ROT_Z += delta;
    }
  }

  private static void addScale(float delta) {
    switch (target) {
      case ARM_RIGHT: {
        float next = clampScale(PunchyDebug.ARM_R_SCALE_X + delta);
        PunchyDebug.ARM_R_SCALE_X = next;
        PunchyDebug.ARM_R_SCALE_Y = next;
        PunchyDebug.ARM_R_SCALE_Z = next;
        break;
      }
      case ARM_LEFT: {
        float next = clampScale(PunchyDebug.ARM_L_SCALE_X + delta);
        PunchyDebug.ARM_L_SCALE_X = next;
        PunchyDebug.ARM_L_SCALE_Y = next;
        PunchyDebug.ARM_L_SCALE_Z = next;
        break;
      }
      case ITEM_RIGHT: {
        float next = clampScale(PunchyDebug.ITEM_R_SCALE_X + delta);
        PunchyDebug.ITEM_R_SCALE_X = next;
        PunchyDebug.ITEM_R_SCALE_Y = next;
        PunchyDebug.ITEM_R_SCALE_Z = next;
        break;
      }
      case ITEM_LEFT: {
        float next = clampScale(PunchyDebug.ITEM_L_SCALE_X + delta);
        PunchyDebug.ITEM_L_SCALE_X = next;
        PunchyDebug.ITEM_L_SCALE_Y = next;
        PunchyDebug.ITEM_L_SCALE_Z = next;
      }
    }
  }

  private static void addPivot(float delta) {
    switch (axis) {
      case X:
        addPivotX(delta);
        break;
      case Y:
        addPivotY(delta);
        break;
      case Z:
        addPivotZ(delta);
    }
  }

  private static void addPivotX(float delta) {
    switch (target) {
      case ITEM_RIGHT:
        PunchyDebug.ITEM_R_PIVOT_X += delta;
        break;
      case ITEM_LEFT:
        PunchyDebug.ITEM_L_PIVOT_X += delta;
    }
  }

  private static void addPivotY(float delta) {
    switch (target) {
      case ITEM_RIGHT:
        PunchyDebug.ITEM_R_PIVOT_Y += delta;
        break;
      case ITEM_LEFT:
        PunchyDebug.ITEM_L_PIVOT_Y += delta;
    }
  }

  private static void addPivotZ(float delta) {
    switch (target) {
      case ITEM_RIGHT:
        PunchyDebug.ITEM_R_PIVOT_Z += delta;
        break;
      case ITEM_LEFT:
        PunchyDebug.ITEM_L_PIVOT_Z += delta;
    }
  }

  private static float clampScale(float value) {
    return Math.max(0.01F, value);
  }

  private static void toast(PlayerEntity player, Text message) {
    player.sendMessage(message, true);
  }

  private static Text axisLabel(PunchyKeybinds.Axis axis) {
    return switch (axis) {
      case X -> Text.translatable("punchy.tuning.axis.x");
      case Y -> Text.translatable("punchy.tuning.axis.y");
      case Z -> Text.translatable("punchy.tuning.axis.z");
    };
  }

  private static Text modeLabel(PunchyKeybinds.Mode mode) {
    return switch (mode) {
      case TRANSLATE -> Text.translatable("punchy.tuning.mode.translate");
      case ROTATE -> Text.translatable("punchy.tuning.mode.rotate");
      case SCALE -> Text.translatable("punchy.tuning.mode.scale");
      case PIVOT -> Text.translatable("punchy.tuning.mode.pivot");
    };
  }

  private static Text targetLabel(PunchyKeybinds.Target target) {
    return switch (target) {
      case ARM_RIGHT -> Text.translatable("punchy.tuning.target.arm_right");
      case ARM_LEFT -> Text.translatable("punchy.tuning.target.arm_left");
      case ITEM_RIGHT -> Text.translatable("punchy.tuning.target.item_right");
      case ITEM_LEFT -> Text.translatable("punchy.tuning.target.item_left");
    };
  }

  private static enum Axis {
    X,
    Y,
    Z;

    private Axis() {
    }
  }

  private static enum Mode {
    TRANSLATE,
    ROTATE,
    SCALE,
    PIVOT;

    private Mode() {
    }
  }

  private static enum Target {
    ARM_RIGHT,
    ARM_LEFT,
    ITEM_RIGHT,
    ITEM_LEFT;

    private Target() {
    }
  }
}
