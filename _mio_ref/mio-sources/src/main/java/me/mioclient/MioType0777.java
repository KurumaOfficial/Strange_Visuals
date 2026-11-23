package me.mioclient;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.awt.Color;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Consumer;
import me.mioclient.portable.NativeBridge;
import net.minecraft.util.crash.CrashException;

public class MioType0777 extends MioType0866 implements MioContract1058 {
   private static final String m$$g3hM7cVFMzM6OqGgoPMBJuXveIk1zE8578yrWhB7CZJ4k4jMS4Od9D1aJhPI7T4Yl7PmVKvs6fpNvhNSb1DvyUp7L9mzNUNwn = "vec4\\s+mainImage\\s*\\(\\s*bool\\s+outline\\s*\\)\\s*\\{[\\s\\S]*?\\}";
   private static ShaderModule m$$QSiZ7uZRrRvcKFs3fFLVMQon2kRJYYBr3XVaQHYs103jCHDwaO5I778gvrD7yL3ARRCUVmAVkjlHylmqbtWeXexLhn4UiSft0;

   public MioType0777() {
      super(recoveredText$0(), recoveredText$1(), m$$BOFmfnLllDpz6IinXdfmBY0F4aSCfeKFjlWQDzaQUFuyHhk1rYFLajpTsvM6RTLxj0zHhm00n4VFfSFL0cgrTqoR1adAylXif);
      MioType0777 var2 = this;
      MioType0777 var1 = this;
      var1.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2);
   }

   @Override
   public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
      super.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw();
      int var2 = -1127415510;
      MioType0777 var1 = this;
      var1.m$$nJ8lkpJ5dzLXI5AdGG2MuugkvferkjmtARiWE3N08pxbfxCyVmjXdsDHmaSHnmhv5AA5HhtHGaDAzAw2Pgu8q7Z8f6XUAJBon(var2);
      MioType0476 var10000 = this.m$$I7M6u5339GmCqA8x3j93kNCJa8SJRqc7O3DCPreVbH99tWqegIu20BfZr3rUEJl6xb3sYmZrm3hZIQO57XaaRdH96NagakeV7;
      Consumer<Std140Builder> var10001 = var0 -> {
         ShaderModule var10001x = (ShaderModule)NativeBridge.module(ShaderModule.class);
         int var2x = -466117927;
         ShaderModule var1x = var10001x;
         Color var80;
         if (var1x.m$$mUiDID5frVj72WFjAxvYrkwyBvC2MXcKkg2zuBivRZYZOIGquEUwGyNj4TrFFmzn6eyaXBo99DHUGzznHttW0t2A0zfRT3alW(var2x)) {
            MioType0042 var3x = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$pSHMqvDWbCX7YOmklngHWIcrIBPu2eTBiRpxmaZ4li570NOvD6IXULuXB5HNZRcWx4WEfO3PvSwwaoHZrwQfyAlXCgcuSknso;
            var80 = MioType1030.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((Color)var3x.getValue());
         } else {
            var10001x = (ShaderModule)NativeBridge.module(ShaderModule.class);
            MioType0042 var4x = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$O6LW4aSNoXi0pRv6s5cTiucxQm1WgduxmY4A0vzvoHo1JRWm4gdHsW27wB5rpln0SsDPD3ajktk5t5SpePSwEtJxApa6jzlus;
            Color var10002 = (Color)var4x.getValue();
            int var7 = 1924270654;
            Color var6 = var10002;
            ShaderModule var5x = var10001x;
            var80 = var5x.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var6, var7);
         }

         int var10 = -1932405438;
         Color var9 = var80;
         Std140Builder var8 = var0;
         MioType0476.putColor(var8, var9, var10);
         MioType0042 var11 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$pSHMqvDWbCX7YOmklngHWIcrIBPu2eTBiRpxmaZ4li570NOvD6IXULuXB5HNZRcWx4WEfO3PvSwwaoHZrwQfyAlXCgcuSknso;
         Color var82 = (Color)var11.getValue();
         int var14 = -1932405438;
         Color var13 = var82;
         Std140Builder var12 = var0;
         MioType0476.putColor(var12, var13, var14);
         MioType0042 var15 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$fxtldV1WNecBsgaRWb8NrAA4Ob1Mx7oeRXiP68ISh4oQ8YkTfRbtWUSNYZSMk8GRzfUbvpb3dgOX7PCaoECnyiKYB3RZ4xm36;
         Boolean var16 = (Boolean)var15.getValue();
         boolean var83 = var16;
         int var18 = 1428467331;
         boolean var17 = var83;
         int var20 = MioType0476.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var17, var18);
         Std140Builder var19 = var0;
         Std140Builder var10000x = var19.putInt(var20);
         var10001x = (ShaderModule)NativeBridge.module(ShaderModule.class);
         int var22 = 59643071;
         ShaderModule var21 = var10001x;
         float var24 = var21.m$$ICEhGP7kekwfbjeFiV9kr9Gkk3Mo7fQex4PKMTXIbs4a8aUvLJkKX8M4IqCCcEQXmg0RIrd7lucE84YRLPLAgnHDVoR3s1Nyo(var22);
         Std140Builder var23 = var10000x;
         var10000x = var23.putFloat(var24);
         var10001x = (ShaderModule)NativeBridge.module(ShaderModule.class);
         int var26 = -237433625;
         ShaderModule var25 = var10001x;
         int var86;
         if (var25.m$$ARDdcpB3Su0vIOTx4kD1zlh5Bw2MTRJRNHtq0R3YuK7M4y3loQ8lLJDtQUROd7TtMXy5H8eRPuEMZlvgjY4XrR20fx3Zb6BT6(var26)) {
            var86 = 0;
         } else {
            MioType0042 var27 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$EUTlAhKFHD5MTZdKeLSJT03etI9swKPNcTnEgeOU5hKSEdweFWZeTvDJMotuqiW6kYFDHK3drDXStBBkbGKCzEVYC3584eG0g;
            Integer var28 = (Integer)var27.getValue();
            var86 = var28;
         }

         int var30 = var86;
         Std140Builder var29 = var10000x;
         var10000x = var29.putInt(var30);
         int var32 = 1428467331;
         boolean var31 = false;
         int var34 = MioType0476.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var31, var32);
         Std140Builder var33 = var10000x;
         var10000x = var33.putInt(var34);
         MioType0042 var35 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$pkehxXpPvBq5nkAePEvk8Ku99tMNDYq5xAmlhRROm78u9LhIskR6etRIq9tE2R9wPzLopD4bYYExvM7OT0gbFYlvP0QopSUsk;
         Boolean var36 = (Boolean)var35.getValue();
         boolean var87 = var36;
         int var38 = 1428467331;
         boolean var37 = var87;
         int var40 = MioType0476.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var37, var38);
         Std140Builder var39 = var10000x;
         var10000x = var39.putInt(var40);
         MioType0042 var41 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$Hbv6P76xNVo2Leg1IILSTVjffJbaCuz9h3ImbpZH2CNkXpwqoQnVhkDjvQDz72fVznSewSqNiE0II2jmcod7APtAArOOQ3CrZ;
         Integer var42 = (Integer)var41.getValue();
         int var44 = var42;
         Std140Builder var43 = var10000x;
         var10000x = var43.putInt(var44);
         MioType0042 var45 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$mtGDxglcNXVDcYsPcjmj3Z5R1ENTrOxj4NV1fMOxKsLS9o7miW159utmHKoxVOIkx7T5f5pW1uwCXfd6cnXYFoFRG4gr4XM9L;
         ShaderModule.MioEnum1658 var46 = (ShaderModule.MioEnum1658)var45.getValue();
         int var48 = var46.ordinal();
         Std140Builder var47 = var10000x;
         var10000x = var47.putInt(var48);
         MioType0042 var49 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$GVgwBAfGw8cM1PGoqdNfUTkO5t4JVDf9xQlsDLlXxl9cOxKPA7mSEG8Yzf7TWv7e7mNJrzulLwRxs7PZxTEM56IgaJ1iKNe53;
         Integer var50 = (Integer)var49.getValue();
         int var52 = var50;
         Std140Builder var51 = var10000x;
         var10000x = var51.putInt(var52);
         MioType0042 var53 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$RxQ3a0PLjxBowx6p8AGtd1Ee17czTcA9ZGC159slgdby4DaH6a6Jj2Te9OmCsLskkTbEuBllnqjiUw6UFY8MFECnCG4vhx8WZ;
         Float var54 = (Float)var53.getValue();
         float var56 = var54;
         Std140Builder var55 = var10000x;
         var10000x = var55.putFloat(var56);
         MioType0042 var57 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$KJpZuFNNk89XH9KoBqxtitPmyqDqXoQdGZaCB6QtU0rkWqdKn1IE9UNgyDd1I8lz1waV90cseExUrndt3pIbPo0YAOgOVFMNo;
         Float var58 = (Float)var57.getValue();
         float var60 = var58;
         Std140Builder var59 = var10000x;
         var10000x = var59.putFloat(var60);
         float var88 = (float)(
            System.currentTimeMillis() - m$$GKZW4ZcNg5POwZdTqN1FmEmbfugrszxfZSLNuynYNNhhj47QRsz3DUeu0poHxMsKyL3U3rVf9M8RaYLpjzG3ns7vCcvJB7ER8
         );
         int var61 = 1148846080;
         float var63 = var88 / 1000.0F;
         Std140Builder var62 = var10000x;
         var10000x = var62.putFloat(var63);
         int var65 = 806099473;
         MioType0042 var64 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$Y6f1AMGqy985oMMwzHO8m81sW5HFL33C0g9QR1ptYWq4TvrnrdvsZ5C2qluXkVOCjdDbW1hdaQcHolQU12pdwmxyvVLeA7RWc;
         boolean var89 = !var64.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var65);
         int var67 = 1428467331;
         boolean var66 = var89;
         int var69 = MioType0476.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var66, var67);
         Std140Builder var68 = var10000x;
         var68.putInt(var69);
      };
      int var5 = 1193765516;
      Consumer<Std140Builder> lambdaLocal4 = var10001;
      MioType0476 var3 = var10000;
      var3.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(lambdaLocal4, var5);
   }

   @Override
   public MioType0600 m$$aGVWehyiEvh7KMq11a1Z6Wk4pM8ApHvED1ujSIzExHLbKWeP5o5rVCJrWVoXPkQGMgt8eZ9GS2yoqe4hQNUaKz7I5OnOt3WFC() {
      try {

      Path var10000 = MioType0151.m$$zlBWPI7IJb21LJUuBNw2NRSdTHDho2LCUhAxflAQQF6G3WkoERPGlmcUvRnbouvVPRkuxEvN6dt2xf9rlQIhJbXSaxIPorJgy;
      String var5 = recoveredText$1();
      Path var4 = var10000;
      Path var1 = var4.resolve(var5);
      String var2 = MioType0590.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(
         this.m$$XzFV1udFd61DBVFmRkXDSTmTP74GoU9fFXTCS5gXjLLcCWwTuZi5F6EKUwgrx0FU1Sb1UNX1U73kwLuBFXIuOWWik6tzqh3w7
      );
      String var3 = MioType0590.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(
         this.m$$W7IhYPs0fZ08Uz9aNb2hGjcM4LjPYJd6umvhEACecVPiuFOQFvuR6L7qBsmMWUPcmo7QS7DKiETuriK9vW7SSuwEGhpYRiX6u
      );
      String var10001 = recoveredText$2();
      Path var6 = var1;
      String var9 = Files.readString(var6);
      String var8 = var10001;
      String var7 = var3;
      var3 = var7.replaceFirst(var8, var9);
      int var13 = -599533593;
      String var12 = var3;
      String var11 = var2;
      MioType0777 var10 = this;
      return var10.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var11, var12, var13);
   
      } catch (Throwable $sourceException35) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException35);
      }
}

   private static CrashException b(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "base.vert";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "custom.frag";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "vec4\\s+mainImage\\s*\\(\\s*bool\\s+outline\\s*\\)\\s*\\{[\\s\\S]*?\\}";
   }
}
