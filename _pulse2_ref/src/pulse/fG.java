package pulse;

import org.joml.Matrix4f;

public interface fG {
   void handanim$setExplicitTransform(Matrix4f var1);

   Matrix4f handanim$getExplicitTransform();

   void handanim$setBlendedGripTransform(Matrix4f var1);

   Matrix4f handanim$getBlendedGripTransform();

   void handanim$setDirectPoseBase(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9);

   boolean handanim$hasDirectPoseBase();

   float handanim$getDirectPoseBaseX();

   float handanim$getDirectPoseBaseY();

   float handanim$getDirectPoseBaseZ();

   float handanim$getDirectPoseBaseXRot();

   float handanim$getDirectPoseBaseYRot();

   float handanim$getDirectPoseBaseZRot();

   float handanim$getDirectPoseBaseXScale();

   float handanim$getDirectPoseBaseYScale();

   float handanim$getDirectPoseBaseZScale();

   void handanim$clearDirectPoseBase();
}
