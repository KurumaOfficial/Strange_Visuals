package ru.method.linkenvisuals.punchy.client.bedrockitems;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.render.ToolTuning;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

public final class BedrockItemSystem {
  private static final BedrockItemSystem INSTANCE = new BedrockItemSystem();
  private static final EnumMap<Arm, Matrix4f> CURRENT_PHYSICS_DELTA = new EnumMap<>(Arm.class);
  private final List<BedrockItemDefinition> definitions = new ArrayList<>();
  // These lookups happen from the first-person renderer every frame. Cache the
  // common (non-custom-name) path so item/tag matching is not repeated per frame.
  private final Map<Item, BedrockItemDefinition> definitionCache = new java.util.HashMap<>();
  private final Map<Item, Boolean> customNameDefinitionCache = new java.util.HashMap<>();
  private final BedrockAxolPhysicsStateMachine axolPhysicsState = new BedrockAxolPhysicsStateMachine();
  private final BedrockPufferPhysicsStateMachine pufferPhysicsState = new BedrockPufferPhysicsStateMachine();

  private BedrockItemSystem() {
  }

  public static BedrockItemSystem get() {
    return INSTANCE;
  }

  public static void setCurrentPhysicsDelta(Arm arm, Matrix4f delta) {
    if (arm != null) {
      if (delta == null) {
        CURRENT_PHYSICS_DELTA.remove(arm);
      } else {
        CURRENT_PHYSICS_DELTA.put(arm, new Matrix4f(delta));
      }
    }
  }

  public static Matrix4f getCurrentPhysicsDelta(Arm arm) {
    if (arm == null) {
      return null;
    } else {
      Matrix4f stored = CURRENT_PHYSICS_DELTA.get(arm);
      return stored == null ? null : new Matrix4f(stored);
    }
  }

  public static void clearCurrentPhysicsDelta(Arm arm) {
    if (arm != null) {
      CURRENT_PHYSICS_DELTA.remove(arm);
    }
  }

  public void onResourceReload(ResourceManager manager) {
    if (!PunchyConfig.disableResourcePackModelParts()) {
      this.definitions.clear();
      this.definitionCache.clear();
      this.customNameDefinitionCache.clear();
      this.definitions.addAll(BedrockItemDefinition.loadAll(manager));

      for (BedrockItemDefinition def : this.definitions) {
        def.loadResources(manager);
      }
    }
  }

  public void tick(MinecraftClient client) {
    if (!PunchyConfig.disableResourcePackModelParts()) {
      PunchyAnimationManager.updateItemOverrides(client);
      BedrockItemAnimationManager.tick(client);
      this.axolPhysicsState.tick(client);
      this.pufferPhysicsState.tick(client);
    }
  }

  BedrockAxolPhysicsStateMachine.FeedbackPose getAxolPhysicsPose(Arm arm, float partialTicks) {
    return this.axolPhysicsState.getPose(arm, partialTicks);
  }

  BedrockPufferPhysicsStateMachine.FeedbackPose getPufferPhysicsPose(Arm arm, float partialTicks) {
    return this.pufferPhysicsState.getPose(arm, partialTicks);
  }

  public boolean hasSlimeBonePhysics(ItemStack stack) {
    if (!PunchyConfig.disableResourcePackModelParts() && stack != null && !stack.isEmpty()) {
      BedrockItemDefinition def = this.resolveDefinition(stack);
      if (def != null && def.hasSlimeBonePhysics()) {
        return true;
      } else {
        JsonElement tuningBonePhysics = ToolTuning.getSpecificBonePhysics(stack);
        if (tuningBonePhysics == null) {
          return false;
        } else {
          Map<String, BedrockItemDefinition.BonePhysicsSpec> parsed = BedrockItemDefinition.parseBonePhysics(tuningBonePhysics);

          for (BedrockItemDefinition.BonePhysicsSpec spec : parsed.values()) {
            if (spec != null && spec.enableSlimePhysics()) {
              return true;
            }
          }

          return false;
        }
      }
    } else {
      return false;
    }
  }

  public boolean tryRenderItem(
    ItemStack stack,
    ClientPlayerEntity player,
    Arm arm,
    MatrixStack poseStack,
    VertexConsumerProvider buffer,
    int packedLight,
    float partialTicks,
    boolean applyDisplay
  ) {
    if (PunchyConfig.disableResourcePackModelParts()) {
      return false;
    } else if (stack == null || stack.isEmpty() || player == null || arm == null) {
      return false;
    } else if (this.isBlockedByCustomName(stack)) {
      return false;
    } else {
      BedrockItemDefinition def = this.resolveDefinition(stack);
      return def == null ? false : BedrockItemRenderer.render(def, stack, player, arm, poseStack, buffer, packedLight, partialTicks, applyDisplay);
    }
  }

  BedrockItemDefinition resolveDefinition(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      Item item = stack.getItem();
      if (this.definitionCache.containsKey(item)) {
        return this.definitionCache.get(item);
      }
      BedrockItemDefinition fallback = null;
      boolean hasNamedMatch = false;

      for (BedrockItemDefinition def : this.definitions) {
        if (def != null && matchesItemList(stack, def.getItems())) {
          if (def.hasCustomName()) {
            hasNamedMatch = true;
            if (def.matchesCustomName(stack)) {
              return def;
            }
          } else if (fallback == null) {
            fallback = def;
          }
        }
      }

      // Named definitions depend on the stack's custom name and cannot be
      // cached by Item alone. The overwhelmingly common unnamed path can.
      if (hasNamedMatch) {
        return null;
      }
      this.definitionCache.put(item, fallback);
      return fallback;
    } else {
      return null;
    }
  }

  static boolean matchesItemList(ItemStack stack, List<String> items) {
    if (stack != null && !stack.isEmpty() && items != null && !items.isEmpty()) {
      Identifier itemId = Registries.ITEM.getId(stack.getItem());
      if (itemId == null) {
        return false;
      } else {
        String current = itemId.toString();

        for (String entry : items) {
          if (entry != null && !entry.isBlank()) {
            String trimmed = entry.trim();
            if (trimmed.startsWith("#")) {
              Identifier tagId = Identifier.tryParse(trimmed.substring(1));
              if (tagId != null) {
                TagKey<Item> tagKey = TagKey.of(RegistryKeys.ITEM, tagId);
                if (stack.isIn(tagKey)) {
                  return true;
                }
              }
            } else {
              Identifier parsed = Identifier.tryParse(trimmed);
              if (parsed != null && current.equals(parsed.toString())) {
                return true;
              }
            }
          }
        }

        return false;
      }
    } else {
      return false;
    }
  }

  boolean isBlockedByCustomName(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      Item item = stack.getItem();
      Boolean hasCustomDefinitions = this.customNameDefinitionCache.get(item);
      if (hasCustomDefinitions == null) {
        boolean found = false;
        for (BedrockItemDefinition def : this.definitions) {
          if (def != null && def.hasCustomName() && matchesItemList(stack, def.getItems())) {
            found = true;
            break;
          }
        }
        hasCustomDefinitions = found;
        this.customNameDefinitionCache.put(item, found);
      }
      if (!hasCustomDefinitions) {
        return false;
      }
      boolean namedExists = false;

      for (BedrockItemDefinition def : this.definitions) {
        if (def != null && matchesItemList(stack, def.getItems()) && def.hasCustomName()) {
          namedExists = true;
          if (def.matchesCustomName(stack)) {
            return false;
          }
        }
      }

      return namedExists;
    } else {
      return false;
    }
  }
}
