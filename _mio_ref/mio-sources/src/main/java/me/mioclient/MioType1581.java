package me.mioclient;

import com.mojang.authlib.GameProfile;

public final class MioType1581 extends MioType0065 {
   private final MioType1581.MioEnum1582 m$$9DPeNCqCZzAvvEcUwWbIuffvSOgNiEjfQs6iGuf1eZcm1SF8K3vCpJTQ9lwlWq7VUpfEfb6CT8kADoDYwZPUdBXUgwFMSgzf6;
   private final GameProfile m$$NlKicwVWEn0JiAA7ngBuOIsenfLvJRhQtseflQZiXenh1zUuqWUNMVi9dDVOaXu4prygeY9JwmZpUk5EbiUDT9yWJHHWKF1tQ;
   private static int protectionSeed;

   public MioType1581(MioType1581.MioEnum1582 var1, GameProfile var2) {
      this.m$$9DPeNCqCZzAvvEcUwWbIuffvSOgNiEjfQs6iGuf1eZcm1SF8K3vCpJTQ9lwlWq7VUpfEfb6CT8kADoDYwZPUdBXUgwFMSgzf6 = var1;
      this.m$$NlKicwVWEn0JiAA7ngBuOIsenfLvJRhQtseflQZiXenh1zUuqWUNMVi9dDVOaXu4prygeY9JwmZpUk5EbiUDT9yWJHHWKF1tQ = var2;
   }

   public MioType1581.MioEnum1582 m$$X9MmYjBe85zGPOUvuhC0Rz1vBjHRbpBJVYUkX2Omk7cdZ9wm3qy1qHBTUCltF192DrWa4Sw0HiKvteEop5HvGUtRRq4ZSfjaz() {
      return this.m$$9DPeNCqCZzAvvEcUwWbIuffvSOgNiEjfQs6iGuf1eZcm1SF8K3vCpJTQ9lwlWq7VUpfEfb6CT8kADoDYwZPUdBXUgwFMSgzf6;
   }

   public GameProfile getProfile() {
      return this.m$$NlKicwVWEn0JiAA7ngBuOIsenfLvJRhQtseflQZiXenh1zUuqWUNMVi9dDVOaXu4prygeY9JwmZpUk5EbiUDT9yWJHHWKF1tQ;
   }

   public enum MioEnum1582 {
      ADD,
      REMOVE;

      // $VF: synthetic method
      private static MioType1581.MioEnum1582[] m$$AAsY0vrbShOU0qkub7z8t0nRnJ1zUQXBKEt3xlZbQGTAAX8SpHziygbm7563LafNMzhgqkUz61p1co2Gwvc25INGZBR5w86fE() {
         return new MioType1581.MioEnum1582[]{ADD, REMOVE};
      }
   }
}
