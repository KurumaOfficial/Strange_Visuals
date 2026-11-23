package ru.method.linkenvisuals.punchy.client.modelparts.util;

import net.minecraft.client.model.ModelPart;
import org.joml.Matrix4f;
import ru.method.linkenvisuals.punchy.client.access.TransformablePart;

public final class ModelPartMath {
  private ModelPartMath() {
  }

  public static Matrix4f getLocalMatrix(ModelPart part) {
    if (part == null) {
      return null;
    } else {
      if (((Object)part) instanceof TransformablePart transformable) {
        Matrix4f explicit = transformable.punchy$getExplicitTransform();
        if (explicit != null) {
          return new Matrix4f(explicit);
        }
      }

      return new Matrix4f()
        .translate(part.pivotX, part.pivotY, part.pivotZ)
        .rotateZ(part.roll)
        .rotateY(part.yaw)
        .rotateX(part.pitch)
        .scale(part.xScale, part.yScale, part.zScale);
    }
  }
}
