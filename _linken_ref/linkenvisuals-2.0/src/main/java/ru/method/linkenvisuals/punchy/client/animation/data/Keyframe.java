package ru.method.linkenvisuals.punchy.client.animation.data;

import org.joml.Quaternionf;
import org.joml.Vector3f;

public record Keyframe(
  float timeStamp,
  Vector3f position,
  Vector3f rotationEuler,
  Quaternionf rotation,
  Vector3f scale,
  String interpolation,
  Vector3f positionV2,
  Vector3f rotationPreEulerV2,
  Vector3f rotationPostEulerV2,
  VectorExpression positionExpression,
  VectorExpression rotationExpression,
  VectorExpression scaleExpression
) {
  public Keyframe(float timeStamp, Vector3f position, Vector3f rotationEuler, Quaternionf rotation, Vector3f scale, String interpolation) {
    this(timeStamp, position, rotationEuler, rotation, scale, interpolation, null, null, null, null, null, null);
  }

  public Keyframe(
    float timeStamp,
    Vector3f position,
    Vector3f rotationEuler,
    Quaternionf rotation,
    Vector3f scale,
    String interpolation,
    VectorExpression positionExpression,
    VectorExpression rotationExpression,
    VectorExpression scaleExpression
  ) {
    this(timeStamp, position, rotationEuler, rotation, scale, interpolation, null, null, null, positionExpression, rotationExpression, scaleExpression);
  }

  public Vector3f sampledPosition(float animTimeSeconds) {
    return sampled(this.position, this.positionExpression, animTimeSeconds, new Vector3f(0.0F, 0.0F, 0.0F));
  }

  public Vector3f sampledPositionV2(float animTimeSeconds) {
    return this.positionV2 != null ? new Vector3f(this.positionV2) : this.sampledPosition(animTimeSeconds);
  }

  public Vector3f sampledRotationEuler(float animTimeSeconds) {
    return sampled(this.rotationEuler, this.rotationExpression, animTimeSeconds, new Vector3f(0.0F, 0.0F, 0.0F));
  }

  public Vector3f sampledScale(float animTimeSeconds) {
    return sampled(this.scale, this.scaleExpression, animTimeSeconds, new Vector3f(1.0F, 1.0F, 1.0F));
  }

  public boolean hasRotationV2() {
    return this.rotationPreEulerV2 != null || this.rotationPostEulerV2 != null;
  }

  public Vector3f sampledRotationPreEulerV2(float animTimeSeconds) {
    if (this.rotationPreEulerV2 != null) {
      return new Vector3f(this.rotationPreEulerV2);
    } else {
      Vector3f legacy = this.sampledRotationEuler(animTimeSeconds);
      return legacy == null ? null : new Vector3f(legacy);
    }
  }

  public Vector3f sampledRotationPostEulerV2(float animTimeSeconds) {
    if (this.rotationPostEulerV2 != null) {
      return new Vector3f(this.rotationPostEulerV2);
    } else {
      Vector3f legacy = this.sampledRotationEuler(animTimeSeconds);
      return legacy == null ? null : new Vector3f(legacy);
    }
  }

  private static Vector3f sampled(Vector3f base, VectorExpression expr, float animTimeSeconds, Vector3f fallback) {
    Vector3f resolvedBase = base != null ? base : fallback;
    return expr != null && expr.isPresent() ? expr.evaluate(resolvedBase, animTimeSeconds) : new Vector3f(resolvedBase);
  }
}
