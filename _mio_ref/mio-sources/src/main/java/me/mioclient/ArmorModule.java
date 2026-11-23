package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWaypointHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.crash.CrashException;

public class ArmorModule extends MioType1768 {
   private static ColorsModule m$$FLpZpz8JLn18QzyHAQRxTCmrNbnlhjroHusRtLNxUkWdgmV9DRKFSZZ3lGzIvt75iXmOtEfaRvAwHO0C78VHVFjrTUhBVSSdP;
   private final MioType0042 m$$Zm27rAPagdIP8ErR5SIp8r2yTppzI6FjpinXOxrP9CyQQHlxwNRA85rqavxRjuy3OkCQv30g9HpPuHx6fIoWBRqEc2fMofYx6;
   private final MioType0042 m$$MsVR04248l6cJMILGxejd0qoaogDfgDCRs07gfG4y73M5RRs7TEJqheWLJJmymYOcRSvBzJQc1OLssXPTUaxx2AM0OWDS3JfE;
   private final MioType0042 m$$FUY0vobGHaFfhDCs2602mOq4ozNoymGakH55NRkmxh32qzAgbdEIVVIer3Baxlzcv9usZgFUfvLKbxIDUcXDftash0DyOJERU;
   private final MioType0042 m$$qesKWJfY9XMMfIRlA5VVE3sUwOmmeX7SO5mas0gBNNwuvTSIPQdah1jLgQ4Ol3GbkwhcdpwxMzvzQ3kPTy6tGUT06LfzKPPo5;
   private final MioType0042 m$$cbovavtfAx80lYYI20ZtjJLCGxis5j3kk0d9wMd6JYTrI3oH68noTQQ4Z1LZGyi3w94bjtYKfupbrjtsayLBZ2U2HT8tVLdAX;
   private final List m$$tNDRK7SdxG09vv8AEhFP14MTj5Cfoxa4tP60DxDUf4SRquAPOmhUwbWmT2cppvM4mRPvAGK0BVUD5tqUoqMT5XOpcBekLm9qz;
   private static int protectionSeed = 116184369;
   private static final String[] g;
   private static final String[] h;
   private static final long[] m;
   private static final Integer[] n;
   private static final long[] q;
   private static final Long[] r;
   private static final Object[] w;
   private static final String[] x;

   public ArmorModule() {
      super(recoveredText$0());
      String var10004 = recoveredText$1();
      boolean var2 = true;
      MioType1316 var4 = new MioType1316(var10004, var2);
      ArmorModule var3 = this;
      this.m$$Zm27rAPagdIP8ErR5SIp8r2yTppzI6FjpinXOxrP9CyQQHlxwNRA85rqavxRjuy3OkCQv30g9HpPuHx6fIoWBRqEc2fMofYx6 = var3.add(var4);
      var10004 = recoveredText$2();
      boolean var5 = true;
      MioType1316 var6 = new MioType1316(var10004, var5);
      MioType0042 var8 = var6.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt();
      ArmorModule var7 = this;
      this.m$$MsVR04248l6cJMILGxejd0qoaogDfgDCRs07gfG4y73M5RRs7TEJqheWLJJmymYOcRSvBzJQc1OLssXPTUaxx2AM0OWDS3JfE = var7.add(var8);
      var10004 = recoveredText$3();
      boolean var9 = true;
      MioType1316 var10002 = new MioType1316(var10004, var9);
      MioType0042[] var11 = new MioType0042[]{this.m$$MsVR04248l6cJMILGxejd0qoaogDfgDCRs07gfG4y73M5RRs7TEJqheWLJJmymYOcRSvBzJQc1OLssXPTUaxx2AM0OWDS3JfE};
      MioType1316 var10 = var10002;
      MioType0042 var13 = var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11);
      ArmorModule var12 = this;
      this.m$$FUY0vobGHaFfhDCs2602mOq4ozNoymGakH55NRkmxh32qzAgbdEIVVIer3Baxlzcv9usZgFUfvLKbxIDUcXDftash0DyOJERU = var12.add(var13);
      var10004 = recoveredText$4();
      boolean var14 = true;
      var10002 = new MioType1316(var10004, var14);
      MioType0042[] var16 = new MioType0042[]{this.m$$MsVR04248l6cJMILGxejd0qoaogDfgDCRs07gfG4y73M5RRs7TEJqheWLJJmymYOcRSvBzJQc1OLssXPTUaxx2AM0OWDS3JfE};
      MioType1316 var15 = var10002;
      MioType0042 var18 = var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16);
      ArmorModule var17 = this;
      this.m$$qesKWJfY9XMMfIRlA5VVE3sUwOmmeX7SO5mas0gBNNwuvTSIPQdah1jLgQ4Ol3GbkwhcdpwxMzvzQ3kPTy6tGUT06LfzKPPo5 = var17.add(var18);
      var10004 = recoveredText$5();
      boolean var19 = false;
      var10002 = new MioType1316(var10004, var19);
      MioType0042[] var21 = new MioType0042[]{this.m$$MsVR04248l6cJMILGxejd0qoaogDfgDCRs07gfG4y73M5RRs7TEJqheWLJJmymYOcRSvBzJQc1OLssXPTUaxx2AM0OWDS3JfE};
      MioType1316 var20 = var10002;
      MioType0042 var23 = var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21);
      ArmorModule var22 = this;
      this.m$$cbovavtfAx80lYYI20ZtjJLCGxis5j3kk0d9wMd6JYTrI3oH68noTQQ4Z1LZGyi3w94bjtYKfupbrjtsayLBZ2U2HT8tVLdAX = var22.add(var23);
      this.m$$tNDRK7SdxG09vv8AEhFP14MTj5Cfoxa4tP60DxDUf4SRquAPOmhUwbWmT2cppvM4mRPvAGK0BVUD5tqUoqMT5XOpcBekLm9qz = new ArrayList(4);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(new MioType0087(this));

      for (int var1 = 0; var1 < 4; var1++) {
         List var10000 = this.m$$tNDRK7SdxG09vv8AEhFP14MTj5Cfoxa4tP60DxDUf4SRquAPOmhUwbWmT2cppvM4mRPvAGK0BVUD5tqUoqMT5XOpcBekLm9qz;
         ArmorModule.MioType1522 var25 = ArmorModule.MioType1522.m$$SpV2otxCQ4ssEFczsTgmviz0OJHDmUxBfyQI62OGcp6ELJMkqRfUvNXDe3ZOpigsOvqFQrkJ8upDAOfNku2gC2lyRmZko96nv();
         List var24 = var10000;
         var24.add(var25);
      }
   }

   @Override
   public void onEnable() {
      List var10000 = this.m$$tNDRK7SdxG09vv8AEhFP14MTj5Cfoxa4tP60DxDUf4SRquAPOmhUwbWmT2cppvM4mRPvAGK0BVUD5tqUoqMT5XOpcBekLm9qz;
      UnaryOperator<ArmorModule.MioType1522> lambdaLocal2 = var0 -> ArmorModule.MioType1522.m$$SpV2otxCQ4ssEFczsTgmviz0OJHDmUxBfyQI62OGcp6ELJMkqRfUvNXDe3ZOpigsOvqFQrkJ8upDAOfNku2gC2lyRmZko96nv();
      List var1 = var10000;
      var1.replaceAll(lambdaLocal2);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1) {
      short var10000 = 9548;
      MinecraftClient var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var16 = var15.getWindow();
      int var2 = var16.getScaledWidth();
      long var10001 = 4801768882006931319L;
      MinecraftClient var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var18 = var17.getWindow();
      int var3 = var18.getScaledHeight();
      byte var4 = 15;
      var10000 = 21120;
      MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
      var10001 = 5870638312448934041L;
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
      MioType0590.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
      ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      List var5 = MioType1238.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((PlayerEntity)var19);

      for (int var6 = 3; var6 >= 0; var6--) {
         int var21 = var6;
         List var20 = var5;
         ItemStack var7 = (ItemStack)var20.get(var21);
         int var23 = var6;
         List var22 = this.m$$tNDRK7SdxG09vv8AEhFP14MTj5Cfoxa4tP60DxDUf4SRquAPOmhUwbWmT2cppvM4mRPvAGK0BVUD5tqUoqMT5XOpcBekLm9qz;
         ArmorModule.MioType1522 var8 = (ArmorModule.MioType1522)var22.get(var23);
         int var25 = 2129156140;
         ItemStack var24 = var7;
         int var9 = MioType1623.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var24, var25);
         ArmorModule.MioType1522 var26 = var8;
         if (var26.b() != var9) {
            long var84 = System.currentTimeMillis();
            ArmorModule.MioType1522 var27 = var8;
            if (var84 >= var27.c()) {
               ArmorModule.MioType1522 var28 = var8;
               ItemStack var30 = var28.a();
               ItemStack var29 = var7;
               long var10 = ItemStack.areItemsEqual(var29, var30) ? System.currentTimeMillis() + 100L : 0L;
               List var85 = this.m$$tNDRK7SdxG09vv8AEhFP14MTj5Cfoxa4tP60DxDUf4SRquAPOmhUwbWmT2cppvM4mRPvAGK0BVUD5tqUoqMT5XOpcBekLm9qz;
               ArmorModule.MioType1522 var33 = new ArmorModule.MioType1522(var7, var9, var10);
               int var32 = var6;
               List var31 = var85;
               var31.set(var32, var33);
            }
         }

         ItemStack var34 = var7;
         if (!var34.isEmpty()) {
            int var36 = 729747048;
            ArmorModule var35 = this;
            int var82 = var35.m$$MfmEtOySSkTmGFsv9UMw7IyL8YyWeaHq0B4mDQw6ZcqcnGL9qa1Ymx3HS0ochifDjnvOTm4GOhfUOUPe9Brd2lYgIBgAfAG2d(var36);
            int var10003 = var2 / 2 + var4;
            int var41 = var3 - var82;
            int var40 = var10003;
            ItemStack var39 = var7;
            MatrixStack var38 = var1;
            ArmorModule var37 = this;
            var37.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var38, var39, var40, var41);
            ItemStack var42 = var7;
            if (var42.isDamageable()) {
               MioType0042 var43 = this.m$$MsVR04248l6cJMILGxejd0qoaogDfgDCRs07gfG4y73M5RRs7TEJqheWLJJmymYOcRSvBzJQc1OLssXPTUaxx2AM0OWDS3JfE;
               Boolean var44 = (Boolean)var43.getValue();
               if (var44) {
                  String var86 = recoveredText$6();
                  Object[] var93 = new Object[2];
                  int var46 = 2129156140;
                  ItemStack var45 = var7;
                  int var47 = MioType1623.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var45, var46);
                  var93[0] = var47;
                  var93[1] = "%";
                  Object[] var49 = var93;
                  String var48 = var86;
                  String var11 = String.format(var48, var49);
                  FontsModule var50 = FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag;
                  float var87;
                  if (var50.isToggled()) {
                     int var51 = 1060320051;
                     var87 = 0.7F;
                  } else {
                     int var52 = 1059481190;
                     var87 = 0.65F;
                  }

                  float var12 = var87;
                  MioType0042 var53 = this.m$$FUY0vobGHaFfhDCs2602mOq4ozNoymGakH55NRkmxh32qzAgbdEIVVIer3Baxlzcv9usZgFUfvLKbxIDUcXDftash0DyOJERU;
                  Boolean var54 = (Boolean)var53.getValue();
                  if (!var54) {
                     String var55 = var11;
                     int var58 = var55.length() - 1;
                     byte var57 = 0;
                     String var56 = var11;
                     var11 = var56.substring(var57, var58);
                     int var59 = 1065353216;
                     var12 = 1.0F;
                  }

                  MioType0042 var60 = ((ColorsModule)NativeBridge.module(ColorsModule.class)).m$$Ze2jXtarGPaC9UyhTOoOBOU88JcXueHHlTwL3sl7zAVGGbM8p3yfR6LokgomOlYAFn1W5tBb7mRncHtzfxfdpnZKRxhivtUb1;
                  MioEnum0548 var88 = (MioEnum0548)var60.getValue();
                  ItemStack var61 = var7;
                  Color var63 = new Color(var61.getItemBarColor(), false);
                  MioEnum0548 var62 = var88;
                  Color var13 = var62.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var63);
                  float var89 = var3 - var82;
                  int var64 = 1081291571;
                  float var90 = var89 - 3.8F;
                  MioType0042 var65 = this.m$$FUY0vobGHaFfhDCs2602mOq4ozNoymGakH55NRkmxh32qzAgbdEIVVIer3Baxlzcv9usZgFUfvLKbxIDUcXDftash0DyOJERU;
                  Boolean var66 = (Boolean)var65.getValue();
                  float var14 = var90 - (var66 ? 0 : 2);
                  MioType0042 var67 = this.m$$cbovavtfAx80lYYI20ZtjJLCGxis5j3kk0d9wMd6JYTrI3oH68noTQQ4Z1LZGyi3w94bjtYKfupbrjtsayLBZ2U2HT8tVLdAX;
                  Boolean var68 = (Boolean)var67.getValue();
                  if (var68) {
                     int var70 = var6;
                     List var69 = this.m$$tNDRK7SdxG09vv8AEhFP14MTj5Cfoxa4tP60DxDUf4SRquAPOmhUwbWmT2cppvM4mRPvAGK0BVUD5tqUoqMT5XOpcBekLm9qz;
                     ArmorModule.MioType1522 var71 = (ArmorModule.MioType1522)var69.get(var70);
                     var10001 = var71.c() - System.currentTimeMillis();
                     long var74 = 0L;
                     long var72 = var10001;
                     float var95 = (float)Math.max(var72, var74);
                     int var76 = 1120403456;
                     var14 -= var95 / 100.0F;
                  }

                  MioType0674 var91 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
                  float var96 = var2;
                  int var77 = 1073741824;
                  float var97 = var96 / 2.0F + var4;
                  int var78 = 1091567616;
                  float var98 = var97 + 9.0F;
                  float var10004 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var11);
                  int var79 = 1056964608;
                  float var99 = var98 - var10004 * 0.5F * var12 - var12;
                  MioType0042 var80 = this.m$$qesKWJfY9XMMfIRlA5VVE3sUwOmmeX7SO5mas0gBNNwuvTSIPQdah1jLgQ4Ol3GbkwhcdpwxMzvzQ3kPTy6tGUT06LfzKPPo5;
                  Boolean var81 = (Boolean)var80.getValue();
                  var91.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var1,
                     var11,
                     var99,
                     var14,
                     var12,
                     var81 ? var13 : this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14)
                  );
               }
            }

            var4 += 18;
         }
      }

      MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
         .m$$xAIpKq2CGe0lthao1l5QDgMYrcu1p6oROgELnJf3O7AOrpBVMR436RiXjTSwO6wkb08ZCEEBzGpSB9DuWtzF3vE9WgfhRNyrs();
      MioType0590.m$$oU6rW46BilUwU9lCzWtCLANi7QjCwv2E9Xdeg2PGSdPg3kkI7V0YNHarEoSKhfjXBa5XVgTnxWnM8PJwDESVtawDKjYQSzDA3();
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
      MioType0910.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, ItemStack var2, int var3, int var4
   ) {
      MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var3, var4, 0.0F, false);
      MioType0042 var5 = this.m$$Zm27rAPagdIP8ErR5SIp8r2yTppzI6FjpinXOxrP9CyQQHlxwNRA85rqavxRjuy3OkCQv30g9HpPuHx6fIoWBRqEc2fMofYx6;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var3, var4);
      }
   }

   private int m$$MfmEtOySSkTmGFsv9UMw7IyL8YyWeaHq0B4mDQw6ZcqcnGL9qa1Ymx3HS0ochifDjnvOTm4GOhfUOUPe9Brd2lYgIBgAfAG2d(int var1) {
      int var3;
      label41: {
         boolean var2;
         label37: {
            ClientPlayNetworkHandler var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
            ClientWaypointHandler var7 = var6.getWaypointHandler();
            var2 = var7.hasWaypoint();
            ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!var8.isSubmergedInWater()) {
               ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               int var10000 = ((Entity)var9).getAir();
               ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (var10000 == ((Entity)var10).getMaxAir()) {
                  break label37;
               }
            }

            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((PlayerEntity)var11).isCreative()) {
               var3 = ((764664217 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var1) & 0xFF);
               break label41;
            }
         }

         ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var12).hasVehicle()) {
            ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((Entity)var13).getVehicle() instanceof LivingEntity var4) {
               double var29 = MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
               LivingEntity var14 = var4;
               float var30 = var14.getMaxHealth();
               int var15 = ((1735169029 + var1 >>> 15 | 1735169029 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
               var30 -= Float.intBitsToFloat(var15);
               int var16 = (1101070336 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
               double var17 = var30 / Float.intBitsToFloat(var16);
               double var32 = Math.ceil(var17);
               long var19 = 4621819117588971520L;
               var3 = (int)(var29 + var32 * 10.0);
               break label41;
            }
         }

         int var28 = (-468754519 ^ var1 >>> 4) - -464737480 ^ protectionSeed & var1;
         ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         int var10001;
         if (((PlayerEntity)var21).isCreative()) {
            if (var2) {
               var10001 = ((764664271 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var1) & 0xFF);
            } else {
               int var22 = (842350451 ^ var1 << 3) + 453845 ^ var1;
               var10001 = Integer.reverse(var22) - protectionSeed;
            }
         } else {
            var10001 = 0;
         }

         var3 = var28 - var10001;
      }

      int var23 = ((-1496365469 + (protectionSeed - var1) >>> 6 | -1496365469 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var24 = Integer.reverseBytes(var23) ^ protectionSeed;
      if (MioType1349.m$$ZnTxgT3x2u3ZKnZFztYUzSSKykLWIIPF99xQEq9MdDgUo4UYH47QtQk1v2T3uiEaGhd1C1ZTmMZ6rNvMTQ6Lqq0fCtT4nSdnd(var24)) {
         int var25 = (889125654 ^ var1 << 3) + 453845 ^ var1;
         int var27 = Integer.reverse(var25) - protectionSeed;
         byte var26 = 0;
         var3 -= MioType1349.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var26, var27);
      }

      return var3;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "w\u00a5J/",
         "\u00bd`\u00cf\u0002\u00aa\u0007\u00b8s",
         "\"4l,\u00d4\u00e4'^y\u00e3",
         "\u0080(h",
         "\u00a5\u00f7\nD\u001f\u00ac\u00a1\u00b8\u00a1*",
         "(r\u0005\u0080\u0085\u00a4\u0094\u0001\u00b8",
         "\u00a7\u00f2\u00f0\r\u00ac"
      };
      g = var0;
      String[] var1 = new String[7];
      h = var1;
      long[] var2 = new long[]{
         -4177209198631582874L,
         -4664173141007068341L,
         -1908241916964870310L,
         3135283340581150439L,
         -7567137346334738332L,
         6590995897532114791L,
         -2932756203215657820L,
         5708608004185317419L,
         -5809321934500634314L,
         -1490829243456160898L,
         -1772696322624215055L,
         8796129313125625770L,
         -991207527251651819L,
         6654236384347766764L,
         7141131513071647493L,
         -6112035673812870943L,
         841547768553106116L,
         2097403845736342057L,
         1490667869401367624L,
         -2974879776720700105L,
         -2719416947089148597L,
         -7732676492001644784L,
         -1686026445185409940L,
         -8055499226281009604L,
         -3091784285243478488L,
         6924676733044982002L,
         35764413272554755L,
         6895488807594147221L,
         6438136885681324779L,
         6850481115531442194L,
         4822687014243712799L,
         -3970241677228604656L,
         -3960594525940227394L,
         -7446945873017138986L,
         8077412921467606362L,
         -2712971422103293582L,
         5491830273856463974L,
         8562703851968532194L,
         178785082042607082L,
         5852471882516577818L,
         4193631286280916114L,
         4307019559286432678L,
         -1971361796763567938L,
         7063371412080821870L,
         719289122182679599L,
         -9162641210034513363L,
         8515494658664345342L,
         -2345011814068698870L,
         9113720745714565468L,
         9207005073197772173L,
         1898534052059856261L,
         -2632637937039580090L,
         -2788126512535117242L,
         -1913715610170369262L,
         2061801246783103351L,
         -3720249306903374152L,
         -3625919274891724976L,
         6842935786304836925L,
         -1305231467105189956L,
         -411002754920883285L,
         1021735973349964225L,
         -4035924131636907375L,
         7203220744828049697L,
         -7977087958540202760L,
         1351869291234314834L,
         -2479475921971777197L,
         -7014428564903627749L,
         -4900077506771268753L,
         6786715927031490700L,
         -300998520306783348L,
         5194920609855356091L,
         6403785193096970907L,
         2185734220591821430L,
         6649595603778553123L,
         -9061741672935406019L,
         547198843819980919L,
         8533640576123076140L,
         -2708548790156388669L,
         267935313110030850L,
         -3810952238380859978L,
         -1682865044935739857L,
         7173238065622970519L,
         5254179717030436963L
      };
      m = var2;
      Integer[] var3 = new Integer[83];
      n = var3;
      long[] var4 = new long[]{1038880400186665601L, 2371627668816989516L, 5316652953414742835L};
      q = var4;
      Long[] var5 = new Long[3];
      r = var5;
      Object[] var6 = new Object[]{
         "z\\Rj+EtU\u0015b,^9TX#\u0007i`|\u0019k\t\u001cXT94.mx]-a\f\u0012!~\u0018l;{e\u000e\u000bswDuJ\u0014Q\u000boY_\u001a@\u0000eU\u000e\tm\u0000eO}\u001bm#ydX(@\u0003}RN\u0015?\u000fcF[\u0017F\b\u001d%^\u0014Qtsci6k%L#lKJ\u000eOC\u00009J\u0003",
         long.class,
         int.class,
         "P}#)?I^td!8R\u0013u)`\u0017v\u000e)O\u0002>Do C\u0001fESOt,8\u0015H!y\b\u0001Eqto\u00162J\bpFr,hSti<br~wo6c\u0010vwu 8MuUC\u00168S\u0005-|#\u001c\u0013^S:\u0014c\u0016LK:\u000e\u0015V\u0005Yb\u0005\u0004Uel`\u00073\u0012\nt5\u0012\u000e",
         "\u001dH[\u0003I=\u0013A\u001c\u000bN&^@QJ\u0010\u0005>w\u00014\u001335GL\u0019\u0013kB\u001f\u001d\u0005l(\u001a]! v=Ch=)h\"\u0002J\u0006 S;\t`9\rI\u001f*]\u001e\u001bz<HEE\u001d\u0014:4AG?A\u0007\u0004y3Za9?N\u0011\u001ef`*~-+x\u00029uL(i\u0019?\u0015C\tQ*\u001dB\u0012'D",
         "'\u0011\u0012_U$,\u001e\u0003\u00109'\"\u001c\u0001_\u0015",
         boolean.class,
         "\rkT\r7S\u0003b\u0013\u00050HNc^D-}\u0003w -\nj\"h\u00005\u0012l\u0014fH\u000bmM.f\u0000\u0006\b\f:M\u000bS&M/]\u0011:\b\t\u0015;\t\f\u0017\u000fTB?%\u001dT\u000eZ\u0013\u00040Y,fN\ngf\u000bT#T\u0019r.o\u0010W5_1K*\u0017\u001cw9=\u001c\u0004\u001f^3@9.\u0006y5|\f\u000ek\u0018\r*^4\u0016e\u0003TO\u000e\nR\tf\u0011\u00016U\u0015H#13x\u0012Z\u001cT;IRJ91*x\u000e~\u001b\u0010)}#i7\u0011mU\u0014{ P+\r\u0017m Y\tQ-M#*no\u00149\u000f\t\t^\u0005A)\u0019\u000fd1\\\u0017.=W:}7\u000f\u000fH3h\f\u0013i\u000b.L\u0013-",
         "1`\u0007E\u0010`/h\u001d\nr|(u",
         "\r\f\u0005;Xr\u0006\u0003\u0014t9|\r\b\u0010.",
         "4o:y~r\u0006L4p9z\u0001Wyqt;_t\u0019F$E\\B\u0012vih\\\u001ae.8t#Y=l\u0004Q9LdY\u0018X'S%{#Q\u001cJ.Q\u001c|\u0006n\rl;j5Mot`l[K\u0013pbN\u000ev#H\u0016+.H\u0018\u007f4o)\u0011\rO\bZ7s\u001eDiY&h\u0018$fx\u001e[:s7V\u000b\u0018",
         "\u0019B0O]h\u0019B'\u0013Qg\u0003\t'\rQr\u0004xsU\u0006",
         "d@\u000f\u0018'1jIH\u0010 *'H\u0005Q\",b}\u0013<~\u0016`HEM\u0007,}RHL7f@RnA-\u0013|@M\u0018\u001c\u000fq`L\u0005\u001c2h\u0015g\r,\u001a`\u0010\u00176\n\rjD\u0012\u001fxllaH@\nnpwO\u0018)6YWc\u00036\u001cqiUL\u001c:?Mr@;\u0007_PuM6\u0012au\u0014@:",
         "E\\CH;QE\\T\u00147^_\u0017T\n7KXf\u0006To\u000f",
         "]Zs\\\u0000\u0001]Zd\u0000\f\u000eG\u0011d\u001e\f\u001b@`1AY",
         "\u007fS\u0016{z4\u007fS\u0001'v;e\u0018\u00019v.biSd%k%",
         "}\u001e\u0003O:1v\u0011\u0012\u0000R1x\u001e\u0001",
         float.class,
         "f/'\u0015\u0004Kf/0I\bD|d0W\bQ{\u0015b\bY\u001b",
         "sPV\u0006:ux_GI]wmTG\u0002f",
         "'\u001b964\u001e,\u0014(yW\u00139\u0012",
         double.class,
         "\u0015Y65}=\u001eV'z\u0017>\nZ,1",
         "lIL\u0018\u0004prAVWLphKN\u0010Ek(}T\u0018X|IX_\u000bKqiZ",
         void.class,
         "&\u0010<\u001e.=&\u0010+B\"2<[+\\\"';*y\u0007zm",
         "_&sd5)_&d89&Emd&93B\u001c6zlq",
         ")g/%3:\"h>jN/0r<)",
         "a#C\u001afSj,RU\u001bKy+[\u001c",
         "eR)D\ni\u0010r\"K\u001b&q|)@\u001f|\u0005",
         "_px=\r]Qy?5\nF\u001cxrt\u0017sQl\f\u001d0dps,\u0005(bF}d;WC|},62\u0002hV'c\u001cC}F=\n2\u0007G %<-\u0001\u0006Y\u0013\u0015'Z\\A?4\nW~}b:]hYO\u000fd#||t<g\u000fQcP\u0006'&yk&04%Pa[\u0015\u001e<wgg >Q",
         "[\u0019ux\u0017S[\u0019b$\u001b\\ARb:\u001bIF#5cB\r",
         "tFM!y0zO\n)~+7NGhe8/K\u0014\u001bs\f!H\u0006~\\\u0007_o9\bF0|V(xw\u0013j\u00127(f\u0017LZ*\u001di\u0015MN\u0015\u0016g.ud\u000b\u0003c5wF-\"w5cY'!~\u0017_o'\u0016V+(e\u0015=x)Aj\b!|\u000bpH.\tF\u001dp{1|{fS\u0013$'Y",
         "#{<F27-r{N5,`s6\u000f3\"xthnj>{zBd\n\n8t]R\u00032|H\"`\u0010\u0016\u000bQU@\u001c)%d_\u001ci5\u0004{|^kh\u0003XQ\u001bn\u000bwDk\u0018\u0011\"w-eB\u0002\f\u0019VS\u001a),\u001e}W{\u000f\u001e\u0019\\Gin\u001e8r!~/-4L'r\u0018h\u0006nq\u001b=",
         ")Aq\t\u00139)AfU\u001f63\nfK\u001f#4{4\u0011Kg",
         "P=)M]AP=>\u0011QNJv>\u000fQ[M\u0007nR\u0000",
         "\u000bND\u0015p_\u0005G\u0003\u001dwDHFN\\S`\nS\u0012\rV^Q{?-UCRO(4lx\u0005g\u000b\u0019Ne\u000fR\u0002\u001fpb\u0015i\\*O\b\tq\u0019,zZ\u0016L.\u001bIz)^\\, y\u0010cX6~F\u0002[_Nu_1\u001c\u001c\u001dha\u001cx\r\u0011.Z,\u001e!!Sz-g+\r`\b6XY2[",
         "_\rl~9CB\u00184\\xNZ\u001e",
         "\u0007\u000bB\u001ac\u001eCR\u0007\u0001\u0011\bQW9C.PV^I\u0019a\u0007Q;\u0002G \nXKX\bw\r=",
         "v\u000e\u001e2LcsWM!rriD[3\u0014eH_D37xpZ@%r $UGnH\u007f(UE^",
         "$2@@D!\"'\u0006\u0019\"*!:\u001b\u0016^D$2@@D!\"'\u0006\u0019\"'\"!\u0018E\u001d9(*\u0001\u007f@6x\u007f\u0018\u001aF#>&~",
         "\u0013\u001fUKe\\\u000e^\u0012\u001d_\u0003\u001e\u001cI\u001631LQ\u0017J_Z\u000b\u001fF\u0016>\u001d\u001fZEq",
         "'6H)\u001d;{1\u0016+cc6vl\bXE^*qt-aV<c\u000f(>a5D(]mz<q &>]:F<\u0007|a\u0010u$_f`$h\nZKB\u0014\u007f2\nh\u007f\u001e\u00117\u0005XJ\u0018\u001ewYfse\u0014\u0013X?!>J4*>Z%r\u001eSJZ\n_\u007f*G_cr\u0002\u001dB\\*qN\u0003yf`\u0015t\u001e8!6/",
         "Aru0|o\u001f))a\u0003<\u0010|\u00105f4\u0002!!wo-\u000e\u0010,s|:\u001bqkg99|",
         "4\u001f\u0007\u0010h*8K\t\u0010R{8\r<L.a\u0002\u00168I5s\"qL\u0014l|e\u0018\u000fH\"'^\u001b\b\u0013-\u007f`\u001a\b\u0015,\u001a",
         "4k&O\bCpj-\"\"xvW\u001eC\u001bSm;\u0015\u001fIBNY\u000b\u001d)eib4GH\u0001Na=SHeN</k+MPVr])uCo$_\u0014~0lsl\u001driI5n\nea[\u0013z\u000bc^7\u0005f\u0015|1d5P\u001e\u0000Ma\u0012r6R7W\u0014b\u001bvIvvb\u0000\\BFO\u001b@Wh6uDLWj\u0006u\u001bNZ5o6G\u0000\u0001\u000e",
         "c6a 1\u0000?1?\"OXrvA|\u0016`b8J\t\u0010\r#\u0018Z)0m\u001d:k(\u0000\u0003\u001b\u0013E=\"\u0004&!ax\"g/\u00058\u001f-Md\u0017y\nuB#\u001cHv\u0003z%\"f\u0019\r\u0007\u001e`j\u00176Z\u001abH<rs\u00154Y\u001f,s=\u0010|\u0007(}?ga<\u0005g#\u0013c$2\u0005%\u001aiGu\u0004`<=.6X.g\u0006",
         "Le\u0001'\u000b|\u0010h\u0004~p)Hwzx@'G7@'L'E\u0007Cq\u001b*\u0011=\u001c}\u001b(!>J*\u0016|\u001baF*\u0014L",
         "\u0013T&so]L\u0006,~UQY\u0011\u0014R\u0004_'\u0000.N3U\u0015^!r4I;l\u0011w\u0019N)St\u007f(\u000e9v\u0011n\u0019R\rT0m\u001c\u007f\u001ax1)4H\bopolK\u001eoyM0q>l\n*\u000eHJ@)M?Y2f9K\u0005m/X\u000ey6f\u000ex/K)o\u001bC3-jr?\\\r\u00122\f\nGx~m[N\u0007H/7QNBrql\r\u001f=",
         "\u001f['t:*AB21E\u007f\u0003\u00130q$~Cx(g\u0007djs\rw!jCu\rd\u001c]}\u000ftZ\u000fXVm\u0003`)DW~.:{Fct.t>ZRa\u0005D\u000b+u[\u0017O\tA\u0015a\u0002T'hw\\\u0012i\b'W_\r6\u0017}S}'3\tAQ{\u0007[\u0005PiB\bZ/uMU \n\u007f#\u0011Yrc<\u007f_\u0002I0|$I\u0004 s j\u0012?s3{|\u0014V0o5'/",
         "~DM\u0004*&\"IH]Q}~GRb<uoMH\r6o)L6\u000f2jxXY\u0005(,y&",
         "\u0017EI&%\u007fD\u0001\u0010#[vEBNz7D\u0015\u0000\u0010,[)\u0011\u0000H&2jMN\u0013\u001d",
         "[<.9IVP~`~,JQ?q#@x\u0006y/t\u0017/]/o#\u0014LX&,~,",
         "|Wi;&\u0019/\u00130>X\u0010.Png4\"~\u001c01XI;Sag9\u000e/\u0016b\u0000",
         "ra\u0015? f(.B8Ey$\"z=!k$^\u001a1$hxoX8=dI",
         "\u00111;^#@Bub[]IC6<\u00021{\u0013ubX]\u0010V53\u0002<WBp0e",
         "\"\u000b\u0011\u000eOc%U\n\u0005-{p\f\u001e\u0019jk\u0019T\u001b\u000bBbx\u0013\u000fNA\u0005\"\u000b\u0011\u000eOc%U\n\u0005-",
         "\u001d,\u001a^BB\u000ej\u001a]8Y\u0019m\u0001_TkK)P\u0003\u0006<\u001d|\r^RZ\u0006u\u001c]8",
         "\u0002p\nT\u0011\u0011\\+V\u0005nDRnoUW\u0015Y)\u0006\u0016\u000b[\u0002\u0012Q\n\u000fU\u000e#\u0013\u0003\u0016Y?",
         "vOg]`0sF$\u0000X6z_y]4\u0004+\u001f)\u0004Xi.\u001d\u007f\u00011*rS$:",
         "$Z\u000fZ@G9\u001bH\fz\u0018)Y\u0013\u0007\u0016*{\u0014C\\z\u001d;YIZ@\u0000z\u001e\u001f`\u001a\u00028\u001fIZ\u0007C\u007fIs\\\u0002\u0002+B\u0012\u001b\u0016G(%",
         "c\u0018F\u000emf0\\\u001f\u000b\u0013o1\u001fAR\u007f]bS\u0011\n#\n`\u001b^Ztk'\u000f\u001bY\u0013",
         "J`%Uj\t\u001a9|\u0003\u0001\u0015Cfz&`\r_\\r f\fNdxl8AOf%VgMOd\u0015\u0001b\rO~z\u000bxKN\u0000",
         "Y+m\u001dK\u0003\u00072xX4VEcQ\u0005hC\u0006\u00138\u0013\u000eNR\u001d@\u0005f}\u001b3R>Fh2\fr\u0000pl(\u000e[-\u0005\u0002\u0019\u0016N\u001a\u0005v\u0005\u0003l>S\u000f4\u001eC_\u000bj\u0015\u0016`ZJ\t5t~\u0002yZ&/oZ\u007f\n;\u0013f&f\r\u0013\t}&hjW\u000bz\u001a\f]\"3__Rh\u0005)oc\u000e\nW)8\nMV\u0019r\u0003_LL\u0006(b\u0018X\t\u0005O",
         "FK9\u0015Ty\u0018\u0010eD+9\u0016Q8G@.2M8.Dy\tV-E\u0014\"A\u0018\\AW?\u0018S7\u0014\u00101E)",
         "Z0q{D2L$0s6}_:|&qm6d8uP8_'d;\u000b\u0003Z0q{D2L$0s6",
         "YMB:[3D\f\u0005lalTN^g\r^\u0002\u000b\u00030Y\t\u0003\u000b\u0000fZ`@WN=a",
         "\u001a46q5B\u001f=u,\rD\u0016$(qavGep,\r\u001bBf.-dX\u001e(u\u0016",
         "?O\\jZjcH\u0002h$2.\u000f`uzme_KF}kyXvCO%y\u007fThZ6p\u001b|Od\u001bg~KGJ&[b\u00057c\u0018i[\u0005@`\u0015G@BWJ\n|ekAIlPdClK,E]BC}-aa\u000bp\\\u001bKdUKG*8Lp7@&XFinCf<EE\r\u0019;eDE0E<;F;",
         "J14\u0002 \u0006\u00166j\u0000^^[q5 <~/\u0006\u0001;\u0003~\u0016`?\u0019o\u007f1\u0004/$=K*=\u0003('Q\u00197?+ R&\u00162)\u0018Q\t!\u000f:\u0006\u0001\b4\u0010*\u000e]\u001b<\u0018\u0000'Q\r\u0010b\u0005\u0003VNfj\u0014 A\u0018fk\u001f\f\u0007,\u001e+\u0014.r\u001e\u001d\u001e[\u0012~581\u0002ctO0\u000beg\u000b\u001c;c_8\u0007\u001c9S",
         "3\u0010n*#<5\u0005(sE\",\b+i?87\rP/|g7Y9l )lbj,{?j\u000b)p5dQ\u0000\"+z?4\u00067m#Y",
         "J\u001bN;zp\u0010T\u0019<\u001fe]\b#\u0010Nk#\u0019\u0019\fya\u0011G\u00160~}?u&5Sz-JC=b:=o&,Sf\tM\u0007/VK\u001ea\u0006k~|\fvG-&\u007f\u001avN\u000fzE:u=hD|NY\u001e\u000fum6\u007f\u000e\tOY+A9;|R\na\u0018\tc[\u001fZ\u0004o F;E:P lOZOj!~\u0013T\u007fk 1\u001aA\u000f1of\u001d$",
         ",Ub/\u001d4h\f'4o*m9~\"\u0000/{\t\u0019q\u00174y\u0002x6\u0003qze",
         "Iwo;\bRI8}gs\n\u0001dKE\"\u0004\u007fuqY\u0015\u000eM+~e\u0012\u0012c\u0019N`?\u0015q&+h\u000eUa\u0003Ny?\tU!oz:$B\rn>\u0012\u0013P\u001a/xJ\u0010F\u001a&Z\u0016*f\u0019U=(\u0013\u00125vZ\u0019\u0002j\u0013f\\#6w-Qn\u0010=V\rp\\\u000f4C6l:L)g)R\u0005\u0017\u0011_w+:\u001fSC8\u0017e\f\u0013\u0017r-xMTAH-<M\t\u0016!n`\u0003R-r.;\u0015TD1ruNoB4kf\t\u0004\u0017se;s",
         "r,S+76x~H.L6;0F+\u0015\u0013+X\rv*>f-O{\u0015<KfTI\u000b\"{^pU3\u0010\\DtW#\u000ef,nW\n\u0013[dT/\u001d\u0017/F\tO=\tv`{D%iFesM}\u0011K'\u0006rt2r`\nh66-&zr\u000b9Km\u0007p\u0005\u000fJ%Tm!o[SM\u0016,,k&\f,1m,p6,umq'_o)#*\u001c\f/r5,uOs<n\u0017",
         "\u0011J\u0007@;`\u0011\u0005\u0015\u001c@8YY:\u0010%\u0010\t2\u000e%\u001b>)\u001000;#D(:\u0001\u007f\u001c\u00041O/1\u0002\u0018\u001c?\u0007x\u0017I\u00103'?c'\u001e\u0006\u0015&\u00121D\u0006\u0017y\f\u0010\u0005D>\u001be\u0012\u001e\u001f\u001f.\u0011\u0017\u0013\u00019\u001c8I:8\u001e.\u00002('\u0013q\u0017\u000f\u0019E\u001a\u001124?\u00107.\u0014:O\u0013~zdK\u0013D\u001798\u0005H\u007fDyc\u0013N\u0016\u0007%-Hu",
         "UlfZ?~Cx'RM5T|{\u00106\"98/T+tP{s\u001apO\u0003;(\fv&@gfWM",
         "'C~l+(:\u00029:\u0011w*@b1}Ex\r<n\u0011.?Cm1pi+\u0006nV",
         "\u0005\u0016JI0*\u0013\u0002\u000bABa\u0004\u0006W\u00039v#\tF\u00149\u001bSA\u0004\u001fyr\u0010\u001dJDB!PF\\B+b\f\b\u0007y",
         "J\r\u0006\u0004%.\u0019I_\u0001['\u0018\n\u0001X7\u0015HI]\u000f[xLH\u0007\u00042;\u0010\u0006\\?",
         "!Q\n0cr{\u001e]7\u0006g6BA\u0005tf#\u001eg\u0016ym&\b\u00001@<\"\u0013k\nx{&\trc=2b,t\"B|VV\u0004\u0004yKW\nB\u001aL@+\u0014D6gRj\bx9g{*7g`cy%\u0003y?C>u1X<dXv\u0001E7?aC#c\u000188VVjjyE{0G[==+\u0005^+gr|\u0002;",
         "8\u001bV,\u001etk_\u000f)`}j\u001cQp\fO:P\f+`):\u0005ZxZr:PR\u0017",
         "\u000fs\u0019 !a\b-\u0002+CmSw\u000f7*ajy\u000f'.\u0007\bh\u00145$fO|Q6C",
         "\t4X+q\u007f\u000fd\u000fk\u001da\bs^uqS[7\u0000)\u001dn\u001b1Aw#o\u001b7@\u0012",
         "A\u001bm@_*G\u000e+\u00199+N\u000f<\u0003YO\u0019Pm\u0019\u0002&Z\f#B9",
         "@Ud\u00136rI\u0000f\u0007U*\u0014\u0013F\u0018\u001e-}bU'5\u0012[bv\u0006.\b\u0006c/<6*Yeo\u001b\u0012=\u0001aF4e\u0001xAB\u001c6%yoD\u001aj&u{s3\u001aru\u0005$\u00143\u0006\\Ny\u00030\u0001wx'H>\u0011\\XnAi\u001fQD[@\u0004\u000et`M?\n?g\u0002F<o\be^/x,vG\u000e$\u0007ot\u0003A\u001f\u0001l0\t\u0004`BntF?",
         "T\t` \u0006\\\nR<qy\u001d\u0004\u0017\u0005!@X\u000fPlb\u001c\u0016Tk;~\u0018\u0018XZyw\u0001\u0014iU`z\u0007WX\u0017ic\u000bf",
         "c\u0006\u0002r\u0010ax\u000f\u0013qzbg\u0017\u000es\u0016P5S_)@\u00076\u0013\u0011{\u001dfq\u0007Txz"
      };
      w = var6;
      String[] var7 = new String[88];
      var7[1] = "java/lang/Long";
      var7[2] = "java/lang/Integer";
      var7[6] = "java/lang/Boolean";
      var7[17] = "java/lang/Float";
      var7[21] = "java/lang/Double";
      var7[24] = "java/lang/Void";
      x = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Armor";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Bar";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Durability";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Percentage";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "BarColor";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Animation";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "%d%s";
   }

   record MioType1522(ItemStack a, int b, long c) {
      static ArmorModule.MioType1522 m$$SpV2otxCQ4ssEFczsTgmviz0OJHDmUxBfyQI62OGcp6ELJMkqRfUvNXDe3ZOpigsOvqFQrkJ8upDAOfNku2gC2lyRmZko96nv() {
         return new ArmorModule.MioType1522(ItemStack.EMPTY, 0, 0L);
      }
   }
}
