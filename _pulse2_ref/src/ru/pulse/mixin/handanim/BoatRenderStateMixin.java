package ru.pulse.mixin.handanim;

import net.minecraft.client.renderer.entity.state.BoatRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.gS;

@Mixin({BoatRenderState.class})
public class BoatRenderStateMixin implements gS {
   @Unique
   private double handanim$vy;
   @Unique
   private boolean handanim$chestBoat;
   @Unique
   private boolean handanim$inHand;
   @Unique
   private boolean handanim$playerRiding;
   @Unique
   private boolean handanim$lidApplied;
   @Unique
   private boolean handanim$chestPoseValid;
   @Unique
   private float handanim$chestX;
   @Unique
   private float handanim$chestY;
   @Unique
   private float handanim$chestZ;
   @Unique
   private float handanim$chestRotX;
   @Unique
   private float handanim$chestRotY;
   @Unique
   private float handanim$chestRotZ;
   @Unique
   private float handanim$lidOpen;
   @Unique
   private float handanim$lidVel;
   @Unique
   private long handanim$lidLastUpdateNanos;
   @Unique
   private int handanim$light;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void pulse$initDefaults(CallbackInfo var1) {
      this.handanim$light = -1;
   }

   @Override
   public void handanim$setVy(double var1) {
      this.handanim$vy = var1;
   }

   @Override
   public double handanim$getVy() {
      return this.handanim$vy;
   }

   @Override
   public void handanim$setChestBoat(boolean var1) {
      this.handanim$chestBoat = var1;
   }

   @Override
   public boolean handanim$isChestBoat() {
      return this.handanim$chestBoat;
   }

   @Override
   public void handanim$setInHand(boolean var1) {
      this.handanim$inHand = var1;
   }

   @Override
   public boolean handanim$isInHand() {
      return this.handanim$inHand;
   }

   @Override
   public void handanim$setPlayerRiding(boolean var1) {
      this.handanim$playerRiding = var1;
   }

   @Override
   public boolean handanim$isPlayerRiding() {
      return this.handanim$playerRiding;
   }

   @Override
   public void handanim$setLidApplied(boolean var1) {
      this.handanim$lidApplied = var1;
   }

   @Override
   public boolean handanim$isLidApplied() {
      return this.handanim$lidApplied;
   }

   @Override
   public void handanim$setChestPose(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.handanim$chestPoseValid = true;
      this.handanim$chestX = var1;
      this.handanim$chestY = var2;
      this.handanim$chestZ = var3;
      this.handanim$chestRotX = var4;
      this.handanim$chestRotY = var5;
      this.handanim$chestRotZ = var6;
   }

   @Override
   public float handanim$getChestX() {
      return this.handanim$chestX;
   }

   @Override
   public float handanim$getChestY() {
      return this.handanim$chestY;
   }

   @Override
   public float handanim$getChestZ() {
      return this.handanim$chestZ;
   }

   @Override
   public float handanim$getChestRotX() {
      return this.handanim$chestRotX;
   }

   @Override
   public float handanim$getChestRotY() {
      return this.handanim$chestRotY;
   }

   @Override
   public float handanim$getChestRotZ() {
      return this.handanim$chestRotZ;
   }

   @Override
   public boolean handanim$isChestPoseValid() {
      return this.handanim$chestPoseValid;
   }

   @Override
   public void handanim$setChestPoseValid(boolean var1) {
      this.handanim$chestPoseValid = var1;
   }

   @Override
   public void handanim$setLidOpen(float var1) {
      this.handanim$lidOpen = var1;
   }

   @Override
   public float handanim$getLidOpen() {
      return this.handanim$lidOpen;
   }

   @Override
   public void handanim$setLidVel(float var1) {
      this.handanim$lidVel = var1;
   }

   @Override
   public float handanim$getLidVel() {
      return this.handanim$lidVel;
   }

   @Override
   public void handanim$setLidLastUpdateNanos(long var1) {
      this.handanim$lidLastUpdateNanos = var1;
   }

   @Override
   public long handanim$getLidLastUpdateNanos() {
      return this.handanim$lidLastUpdateNanos;
   }

   @Override
   public void handanim$setLight(int var1) {
      this.handanim$light = var1;
   }

   @Override
   public int handanim$getLight() {
      return this.handanim$light;
   }
}
