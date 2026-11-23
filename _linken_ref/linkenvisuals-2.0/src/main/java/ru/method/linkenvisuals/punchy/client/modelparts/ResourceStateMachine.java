package ru.method.linkenvisuals.punchy.client.modelparts;

import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import ru.method.linkenvisuals.punchy.client.model.ResourcePackGeoRegistry;
import ru.method.linkenvisuals.punchy.client.model.ResourcePackItemModelRegistry;
import ru.method.linkenvisuals.punchy.client.model.SimpleBedrockGeo;
import ru.method.linkenvisuals.punchy.client.model.SimpleBedrockGeoThirdPerson;
import ru.method.linkenvisuals.punchy.util.ResourceLocationCompat;

final class ResourceStateMachine {
  private ResourceStateMachine.State state = ResourceStateMachine.State.UNLOADED;

  ResourceStateMachine() {
  }

  void load(ResourceManager manager) {
    if (manager == null) {
      this.state = ResourceStateMachine.State.FAILED;
    } else {
      this.state = ResourceStateMachine.State.LOADING;

      try {
        Identifier playerGeoId = ResourceLocationCompat.fromNamespaceAndPath("punchy", "geo/player.geo.json");
        SimpleBedrockGeo.load(playerGeoId);
        Identifier thirdGeoId = ResourceLocationCompat.fromNamespaceAndPath("punchy", "geo/player_3_per.geo.json");
        SimpleBedrockGeoThirdPerson.load(thirdGeoId);
        ResourcePackGeoRegistry.load(manager);
        ResourcePackItemModelRegistry.load(manager);
        this.state = ResourceStateMachine.State.READY;
      } catch (Throwable var4) {
        this.state = ResourceStateMachine.State.FAILED;
      }
    }
  }

  ResourceStateMachine.State getState() {
    return this.state;
  }

  static enum State {
    UNLOADED,
    LOADING,
    READY,
    FAILED;

    private State() {
    }
  }
}
