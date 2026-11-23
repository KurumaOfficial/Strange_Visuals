package ru.method.linkenvisuals.punchy.client.render;

import net.minecraft.client.model.ModelPart;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import ru.method.linkenvisuals.punchy.client.access.TransformablePart;

public final class CameraAnimationState {
  public static float CAMERA_POS_SCALE = 0.0625F;
  public static float CAMERA_ROT_SCALE = 1.0F;
  private static final float EPSILON = 1.0E-4F;
  private static final Quaternionf ROTATION = new Quaternionf();
  private static final Vector3f OFFSET = new Vector3f();
  private static boolean active;

  private CameraAnimationState() {
  }

  public static void clear() {
    ROTATION.identity();
    OFFSET.zero();
    active = false;
  }

  public static void update(ModelPart cameraPart) {
    if (cameraPart != null && ((Object)cameraPart) instanceof TransformablePart transformable) {
      Matrix4f explicit = transformable.punchy$getExplicitTransform();
      if (explicit == null) {
        clear();
      } else {
        Matrix4f base = new Matrix4f()
          .translate(cameraPart.pivotX, cameraPart.pivotY, cameraPart.pivotZ)
          .rotateZ(cameraPart.roll)
          .rotateY(cameraPart.yaw)
          .rotateX(cameraPart.pitch)
          .scale(cameraPart.xScale, cameraPart.yScale, cameraPart.zScale);
        Matrix4f baseInv = new Matrix4f(base).invert();
        Matrix4f anim = baseInv.mul(explicit, new Matrix4f());
        Vector3f delta = anim.getTranslation(new Vector3f()).mul(CAMERA_POS_SCALE);
        delta.x = -delta.x;
        Quaternionf rot = new Quaternionf();
        anim.getUnnormalizedRotation(rot);
        rot.normalize();
        Vector3f euler = rot.getEulerAnglesZYX(new Vector3f());
        euler.x = -euler.x;
        float swap = euler.y;
        euler.y = euler.z;
        euler.z = swap;
        euler.y = -euler.y;
        euler.z = -euler.z;
        euler.mul(CAMERA_ROT_SCALE);
        rot.rotationZYX(euler.z, euler.y, euler.x);
        ROTATION.set(rot);
        OFFSET.set(delta);
        active = delta.lengthSquared() > 1.0E-4F || Math.abs(ROTATION.w - 1.0F) > 1.0E-4F;
      }
    } else {
      clear();
    }
  }

  public static boolean isActive() {
    return active;
  }

  public static Quaternionf rotation() {
    return new Quaternionf(ROTATION);
  }

  public static Vector3f offset() {
    return new Vector3f(OFFSET);
  }
}
