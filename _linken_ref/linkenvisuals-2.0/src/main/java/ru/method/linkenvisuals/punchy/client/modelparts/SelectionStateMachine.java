package ru.method.linkenvisuals.punchy.client.modelparts;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import ru.method.linkenvisuals.punchy.client.model.ItemModelDefinition;
import ru.method.linkenvisuals.punchy.client.model.ResourcePackGeoRegistry;
import ru.method.linkenvisuals.punchy.client.model.ResourcePackItemModelRegistry;

final class SelectionStateMachine {
  SelectionStateMachine() {
  }

  void onResourcesReload() {
  }

  Identifier resolveModelId(ItemStack stack, PlayerEntity player) {
    return stack != null && !stack.isEmpty() && player != null ? ResourcePackGeoRegistry.getModelForTarget(stack, player) : null;
  }

  ItemModelDefinition getItemModel(Identifier modelId) {
    return ResourcePackItemModelRegistry.getModel(modelId);
  }

  int getModelWorldEmission(PlayerEntity player, ItemStack stack) {
    if (player != null && stack != null && !stack.isEmpty()) {
      Identifier modelId = this.resolveModelId(stack, player);
      if (modelId == null) {
        return 0;
      } else {
        ItemModelDefinition model = this.getItemModel(modelId);
        if (model == null) {
          return 0;
        } else {
          int max = 0;

          for (ItemModelDefinition.Element element : model.getElements()) {
            if (element.hasWorldLight()) {
              max = Math.max(max, element.getLightEmission());
            }
          }

          return max;
        }
      }
    } else {
      return 0;
    }
  }
}
