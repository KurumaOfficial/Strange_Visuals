package ru.method.linkenvisuals.punchy.client.access;

import org.joml.Matrix4f;

public interface TransformablePart {
  void punchy$setExplicitTransform(Matrix4f var1);

  Matrix4f punchy$getExplicitTransform();

  void punchy$setDirectPoseBase(float var1, float var2, float var3, float var4, float var5, float var6);

  boolean punchy$hasDirectPoseBase();

  float punchy$getDirectPoseBaseX();

  float punchy$getDirectPoseBaseY();

  float punchy$getDirectPoseBaseZ();

  float punchy$getDirectPoseBaseXRot();

  float punchy$getDirectPoseBaseYRot();

  float punchy$getDirectPoseBaseZRot();

  void punchy$clearDirectPoseBase();
}
