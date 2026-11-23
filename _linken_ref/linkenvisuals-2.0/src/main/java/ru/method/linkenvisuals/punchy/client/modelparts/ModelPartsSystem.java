package ru.method.linkenvisuals.punchy.client.modelparts;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import ru.method.linkenvisuals.punchy.client.model.ItemModelDefinition;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

public final class ModelPartsSystem {
  private static final ModelPartsSystem INSTANCE = new ModelPartsSystem();
  private final ResourceStateMachine resources = new ResourceStateMachine();
  private final SelectionStateMachine selection = new SelectionStateMachine();
  private final AnimationStateMachine animation = new AnimationStateMachine();
  private final RenderStateMachine render = new RenderStateMachine();

  private ModelPartsSystem() {
  }

  public static ModelPartsSystem get() {
    return INSTANCE;
  }

  public void onResourceReload(ResourceManager manager) {
    if (!PunchyConfig.disableResourcePackModelParts()) {
      this.resources.load(manager);
      this.selection.onResourcesReload();
    }
  }

  public void tick(MinecraftClient client) {
    if (!PunchyConfig.disableResourcePackModelParts()) {
      this.animation.tick(client);
    }
  }

  public Identifier resolveItemModelId(ItemStack stack, PlayerEntity player) {
    return PunchyConfig.disableResourcePackModelParts() ? null : this.selection.resolveModelId(stack, player);
  }

  public ItemModelDefinition getItemModel(Identifier modelId) {
    return PunchyConfig.disableResourcePackModelParts() ? null : this.selection.getItemModel(modelId);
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
    return PunchyConfig.disableResourcePackModelParts()
      ? false
      : this.render.tryRenderItem(stack, player, arm, poseStack, buffer, packedLight, partialTicks, applyDisplay);
  }

  public int getModelWorldEmission(PlayerEntity player, ItemStack stack) {
    return PunchyConfig.disableResourcePackModelParts() ? 0 : this.selection.getModelWorldEmission(player, stack);
  }
}
