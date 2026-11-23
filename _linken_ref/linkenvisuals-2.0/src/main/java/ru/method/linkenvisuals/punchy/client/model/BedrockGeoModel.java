package ru.method.linkenvisuals.punchy.client.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.joml.Vector3f;

public class BedrockGeoModel {
  private final Map<String, BedrockBone> bones = new LinkedHashMap<>();

  public BedrockGeoModel() {
  }

  public void addBone(BedrockBone bone) {
    if (bone != null) {
      this.bones.put(bone.getName(), bone);
    }
  }

  public Map<String, BedrockBone> getBones() {
    return Collections.unmodifiableMap(this.bones);
  }

  public Vector3f getLocalPivot(String boneName) {
    BedrockBone bone = this.bones.get(boneName);
    return bone != null ? bone.getLocalPivot() : null;
  }
}
