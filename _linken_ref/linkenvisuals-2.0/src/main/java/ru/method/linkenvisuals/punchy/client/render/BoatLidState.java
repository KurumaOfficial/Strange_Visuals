package ru.method.linkenvisuals.punchy.client.render;

public interface BoatLidState {
  void punchy$setChestBoat(boolean var1);

  boolean punchy$isChestBoat();

  void punchy$setInHand(boolean var1);

  boolean punchy$isInHand();

  void punchy$setVy(double var1);

  double punchy$getVy();

  void punchy$setLidApplied(boolean var1);

  boolean punchy$isLidApplied();

  void punchy$setChestPose(float var1, float var2, float var3, float var4, float var5, float var6);

  boolean punchy$isChestPoseValid();

  void punchy$setChestPoseValid(boolean var1);

  float punchy$getChestX();

  float punchy$getChestY();

  float punchy$getChestZ();

  float punchy$getChestRotX();

  float punchy$getChestRotY();

  float punchy$getChestRotZ();

  void punchy$setLidOpen(float var1);

  float punchy$getLidOpen();

  void punchy$setLidVel(float var1);

  float punchy$getLidVel();

  void punchy$setLidLastUpdateNanos(long var1);

  long punchy$getLidLastUpdateNanos();

  void punchy$setLight(int var1);

  int punchy$getLight();
}
