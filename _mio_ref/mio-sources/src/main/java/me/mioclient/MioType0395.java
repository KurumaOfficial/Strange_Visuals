package me.mioclient;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.awt.Color;
import java.util.function.Consumer;
import me.mioclient.portable.NativeBridge;
import net.minecraft.util.crash.CrashException;

public class MioType0395 extends MioType0866 {
   private static ShaderModule m$$NBDQTMLy9TjbP59MJenbHjp0B6oQu0eQNVJx0nyvI2wPO3q3XGQ8CVhP7VtFE6dEsTgTS13k6Xtinu8Ajx5bLeQIMltHpuahq;

   public MioType0395() {
      super(recoveredText$0(), recoveredText$1(), m$$2klBnswC4JOBLQzVQaFjgnnqqar5P93lfNCuV0i4kq06LXWCYHny0P6LKimMzsow0PjHrCr66FsBwrx6vBGbfVkDGjhSTVa3k);
      int var2 = 1312547943;
      MioType0395 var1 = this;
      var1.m$$BiQbh1mDbauttvKjTYGaAd1vIs8WZMgC68i3wMDDHgM6Cluxph0nLrFm6GC84cexAtbdpOohPkjg4UQOESYH9Nypz0cClKIUG(var2);
   }

   @Override
   public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
      super.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw();
      int var2 = -1127415510;
      MioType0395 var1 = this;
      var1.m$$nJ8lkpJ5dzLXI5AdGG2MuugkvferkjmtARiWE3N08pxbfxCyVmjXdsDHmaSHnmhv5AA5HhtHGaDAzAw2Pgu8q7Z8f6XUAJBon(var2);
      MioType0476 var10000 = this.m$$I7M6u5339GmCqA8x3j93kNCJa8SJRqc7O3DCPreVbH99tWqegIu20BfZr3rUEJl6xb3sYmZrm3hZIQO57XaaRdH96NagakeV7;
      Consumer<Std140Builder> var10001 = var0 -> {
         ShaderModule var10001x = (ShaderModule)NativeBridge.module(ShaderModule.class);
         int var2x = -466117927;
         ShaderModule var1x = var10001x;
         Color var59;
         if (var1x.m$$mUiDID5frVj72WFjAxvYrkwyBvC2MXcKkg2zuBivRZYZOIGquEUwGyNj4TrFFmzn6eyaXBo99DHUGzznHttW0t2A0zfRT3alW(var2x)) {
            var59 = MioType1030.m$$hBY5XLfxxaVcHnycj1FUiCgrkVS0U8w6ZfZKd5zveliTdnqwbLtYczc4NhG46FGO9HqyUdNKyhzdGplV0W8odsQSIUB1PE6ci;
         } else {
            var10001x = (ShaderModule)NativeBridge.module(ShaderModule.class);
            MioType0042 var3x = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$O6LW4aSNoXi0pRv6s5cTiucxQm1WgduxmY4A0vzvoHo1JRWm4gdHsW27wB5rpln0SsDPD3ajktk5t5SpePSwEtJxApa6jzlus;
            Color var10002 = (Color)var3x.getValue();
            int var6 = 1924270654;
            Color var5x = var10002;
            ShaderModule var4x = var10001x;
            var59 = var4x.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var5x, var6);
         }

         int var9 = -1932405438;
         Color var8 = var59;
         Std140Builder var7 = var0;
         MioType0476.putColor(var7, var8, var9);
         MioType0042 var10 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$pSHMqvDWbCX7YOmklngHWIcrIBPu2eTBiRpxmaZ4li570NOvD6IXULuXB5HNZRcWx4WEfO3PvSwwaoHZrwQfyAlXCgcuSknso;
         Color var61 = (Color)var10.getValue();
         int var13 = -1932405438;
         Color var12 = var61;
         Std140Builder var11 = var0;
         MioType0476.putColor(var11, var12, var13);
         MioType0042 var14 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$fxtldV1WNecBsgaRWb8NrAA4Ob1Mx7oeRXiP68ISh4oQ8YkTfRbtWUSNYZSMk8GRzfUbvpb3dgOX7PCaoECnyiKYB3RZ4xm36;
         Boolean var15 = (Boolean)var14.getValue();
         boolean var62 = var15;
         int var17 = 1428467331;
         boolean var16 = var62;
         int var19 = MioType0476.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var16, var17);
         Std140Builder var18 = var0;
         Std140Builder var10000x = var18.putInt(var19);
         var10001x = (ShaderModule)NativeBridge.module(ShaderModule.class);
         int var21 = 59643071;
         ShaderModule var20 = var10001x;
         float var23 = var20.m$$ICEhGP7kekwfbjeFiV9kr9Gkk3Mo7fQex4PKMTXIbs4a8aUvLJkKX8M4IqCCcEQXmg0RIrd7lucE84YRLPLAgnHDVoR3s1Nyo(var21);
         Std140Builder var22 = var10000x;
         var10000x = var22.putFloat(var23);
         var10001x = (ShaderModule)NativeBridge.module(ShaderModule.class);
         int var25 = -237433625;
         ShaderModule var24 = var10001x;
         int var65;
         if (var24.m$$ARDdcpB3Su0vIOTx4kD1zlh5Bw2MTRJRNHtq0R3YuK7M4y3loQ8lLJDtQUROd7TtMXy5H8eRPuEMZlvgjY4XrR20fx3Zb6BT6(var25)) {
            var65 = 0;
         } else {
            MioType0042 var26 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$EUTlAhKFHD5MTZdKeLSJT03etI9swKPNcTnEgeOU5hKSEdweFWZeTvDJMotuqiW6kYFDHK3drDXStBBkbGKCzEVYC3584eG0g;
            Integer var27 = (Integer)var26.getValue();
            var65 = var27;
         }

         int var29 = var65;
         Std140Builder var28 = var10000x;
         var10000x = var28.putInt(var29);
         int var31 = 1428467331;
         boolean var30 = false;
         int var33 = MioType0476.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var30, var31);
         Std140Builder var32 = var10000x;
         var10000x = var32.putInt(var33);
         byte var35 = 2;
         Std140Builder var34 = var10000x;
         var10000x = var34.putInt(var35);
         MioType0042 var36 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$KJpZuFNNk89XH9KoBqxtitPmyqDqXoQdGZaCB6QtU0rkWqdKn1IE9UNgyDd1I8lz1waV90cseExUrndt3pIbPo0YAOgOVFMNo;
         Float var37 = (Float)var36.getValue();
         float var39 = var37;
         Std140Builder var38 = var10000x;
         var10000x = var38.putFloat(var39);
         MioType0042 var40 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$mtGDxglcNXVDcYsPcjmj3Z5R1ENTrOxj4NV1fMOxKsLS9o7miW159utmHKoxVOIkx7T5f5pW1uwCXfd6cnXYFoFRG4gr4XM9L;
         ShaderModule.MioEnum1658 var41 = (ShaderModule.MioEnum1658)var40.getValue();
         int var43 = var41.ordinal();
         Std140Builder var42 = var10000x;
         var10000x = var42.putInt(var43);
         MioType0042 var44 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$GVgwBAfGw8cM1PGoqdNfUTkO5t4JVDf9xQlsDLlXxl9cOxKPA7mSEG8Yzf7TWv7e7mNJrzulLwRxs7PZxTEM56IgaJ1iKNe53;
         Integer var45 = (Integer)var44.getValue();
         int var47 = var45;
         Std140Builder var46 = var10000x;
         var10000x = var46.putInt(var47);
         MioType0042 var48 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$RxQ3a0PLjxBowx6p8AGtd1Ee17czTcA9ZGC159slgdby4DaH6a6Jj2Te9OmCsLskkTbEuBllnqjiUw6UFY8MFECnCG4vhx8WZ;
         Float var49 = (Float)var48.getValue();
         float var51 = var49;
         Std140Builder var50 = var10000x;
         var50.putFloat(var51);
      };
      int var5 = 1193765516;
      Consumer<Std140Builder> lambdaLocal4 = var10001;
      MioType0476 var3 = var10000;
      var3.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(lambdaLocal4, var5);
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
      return "solid.frag";
   }
}
