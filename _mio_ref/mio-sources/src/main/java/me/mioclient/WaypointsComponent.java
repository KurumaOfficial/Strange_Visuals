package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.Entity;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.math.Vec3d;

public final class WaypointsComponent extends MioType0758 {
   private static int protectionSeed = -881347423;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] k;
   private static final String[] l;

   public WaypointsComponent() {
      super(recoveredText$0());
      String[] var2 = new String[]{recoveredText$1()};
      WaypointsComponent var1 = this;
      var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$2();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      String var10002 = recoveredText$3();
      int var3 = -931208301;
      MioType0278 var5 = MioType0278.fancyString(var3);
      String var4 = var10002;
      RequiredArgumentBuilder var93 = MioType0758.argument(var4, var5);
      String var10003 = recoveredText$4();
      MioType1188 var7 = new MioType1188();
      String var6 = var10003;
      RequiredArgumentBuilder var104 = MioType0758.argument(var6, var7);
      Command var9 = var0 -> {
         String var10001x = recoveredText$3();
         Class<String> var7x = String.class;
         String var6x = var10001x;
         CommandContext<?> var5x = var0;
         String var1x = var5x.getArgument(var6x, var7x);
         var10001x = recoveredText$4();
         Class<Vec3d> var10x = Vec3d.class;
         String var9x = var10001x;
         CommandContext<?> var8x = var0;
         Vec3d var2x = var8x.getArgument(var9x, var10x);
         short var10000x = 28206;
         int var11x = 839718121;
         MioEnum1200 var12x = MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var11x);
         String var13x = var12x.m$$cB1Gyh11cJi9CXBUjwJpJ7yS73YjsNt9xjC5w5N2et17yAM3H00RqFVmrU4a9zdx37l0sIiMGzk4MLs9kqWCcEEJjjZnKemLj();
         String var3x = var13x.toLowerCase();
         short var29x = -17601;
         int var14x = 61620698;
         MioType0167 var4x = new MioType0167(
            var1x, var2x, var3x, m$$kPoQUKWGfQvvzrMZwtU633KvICEOJO0AqMxfXTVdIqgDSqIm7iNwBlT0GomGdcXzJR9KQipUNhrJrLWopypMoJMUlJJmlAzUu(var14x)
         );
         MioType0167 var16x = var4x;
         MioType0640 var15x = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
         var15x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var16x);
         String var17x = recoveredText$23();
         MutableText var25x = Text.literal(var17x);
         MioType0167 var18x = var4x;
         Text var20x = var18x.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf();
         MutableText var19x = var25x;
         MutableText var26x = var19x.append(var20x);
         String var22x = recoveredText$26();
         MutableText var21x = var26x;
         MutableText var27x = var21x.append(var22x);
         byte var24x = -1;
         MutableText var23x = var27x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var23x, var24x);
         return 1;
      };
      RequiredArgumentBuilder var8 = var104;
      RequiredArgumentBuilder var105 = (RequiredArgumentBuilder)var8.executes(var9);
      String var10004 = recoveredText$5();
      MioType1228 var11 = new MioType1228(MioEnum1200.class, recoveredText$5());
      String var10 = var10004;
      RequiredArgumentBuilder var112 = MioType0758.argument(var10, var11);
      Command var13 = var0 -> {
         String var10001x = recoveredText$3();
         Class<String> var7x = String.class;
         String var6x = var10001x;
         CommandContext<?> var5x = var0;
         String var1x = var5x.getArgument(var6x, var7x);
         var10001x = recoveredText$4();
         Class<Vec3d> var10x = Vec3d.class;
         String var9x = var10001x;
         CommandContext<?> var8x = var0;
         Vec3d var2x = var8x.getArgument(var9x, var10x);
         var10001x = recoveredText$5();
         Class<MioEnum1200> var13x = MioEnum1200.class;
         String var12x = var10001x;
         CommandContext<?> var11x = var0;
         MioEnum1200 var3x = var11x.getArgument(var12x, var13x);
         short var10000x = 28223;
         MioEnum1200 var14x = var3x;
         String var15x = var14x.m$$cB1Gyh11cJi9CXBUjwJpJ7yS73YjsNt9xjC5w5N2et17yAM3H00RqFVmrU4a9zdx37l0sIiMGzk4MLs9kqWCcEEJjjZnKemLj();
         String var10005 = var15x.toLowerCase();
         int var16x = 61620698;
         MioType0167 var4x = new MioType0167(
            var1x, var2x, var10005, m$$kPoQUKWGfQvvzrMZwtU633KvICEOJO0AqMxfXTVdIqgDSqIm7iNwBlT0GomGdcXzJR9KQipUNhrJrLWopypMoJMUlJJmlAzUu(var16x)
         );
         short var32x = 24829;
         MioType0167 var18x = var4x;
         MioType0640 var17x = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
         var17x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var18x);
         String var19x = recoveredText$23();
         MutableText var27x = Text.literal(var19x);
         MioType0167 var20x = var4x;
         Text var22x = var20x.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf();
         MutableText var21x = var27x;
         MutableText var28x = var21x.append(var22x);
         String var24x = recoveredText$26();
         MutableText var23x = var28x;
         MutableText var29x = var23x.append(var24x);
         byte var26x = -1;
         MutableText var25x = var29x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var25x, var26x);
         return 1;
      };
      RequiredArgumentBuilder var12 = var112;
      ArgumentBuilder var15 = var12.executes(var13);
      RequiredArgumentBuilder var14 = var105;
      ArgumentBuilder var17 = var14.then(var15);
      RequiredArgumentBuilder var16 = var93;
      RequiredArgumentBuilder var94 = (RequiredArgumentBuilder)var16.then(var17);
      Command var19 = var0 -> {
         String var10001x = recoveredText$3();
         Class<String> var7x = String.class;
         String var6x = var10001x;
         CommandContext<?> var5x = var0;
         String var1x = var5x.getArgument(var6x, var7x);
         short var10000x = 28206;
         int var8x = 839718121;
         MioEnum1200 var9x = MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var8x);
         String var10x = var9x.m$$cB1Gyh11cJi9CXBUjwJpJ7yS73YjsNt9xjC5w5N2et17yAM3H00RqFVmrU4a9zdx37l0sIiMGzk4MLs9kqWCcEEJjjZnKemLj();
         String var2x = var10x.toLowerCase();
         short var26x = -17601;
         ClientPlayerEntity var11x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var3x = ((Entity)var11x).getEntityPos();
         int var12x = 61620698;
         MioType0167 var4x = new MioType0167(
            var1x, var3x, var2x, m$$kPoQUKWGfQvvzrMZwtU633KvICEOJO0AqMxfXTVdIqgDSqIm7iNwBlT0GomGdcXzJR9KQipUNhrJrLWopypMoJMUlJJmlAzUu(var12x)
         );
         MioType0167 var14x = var4x;
         MioType0640 var13x = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
         var13x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14x);
         String var15x = recoveredText$23();
         MutableText var23x = Text.literal(var15x);
         MioType0167 var16x = var4x;
         Text var18x = var16x.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf();
         MutableText var17x = var23x;
         MutableText var24x = var17x.append(var18x);
         String var20x = recoveredText$26();
         MutableText var19x = var24x;
         MutableText var25x = var19x.append(var20x);
         byte var22x = -1;
         MutableText var21x = var25x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var21x, var22x);
         return 1;
      };
      RequiredArgumentBuilder var18 = var94;
      ArgumentBuilder var21 = var18.executes(var19);
      LiteralArgumentBuilder var20 = var10001;
      ArgumentBuilder var23 = var20.then(var21);
      LiteralArgumentBuilder var22 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var22.then(var23);
      String[] var24 = new String[]{recoveredText$6(), recoveredText$7(), recoveredText$8()};
      RequiredArgumentBuilder var87 = MioType0758.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24);
      var10002 = recoveredText$9();
      StringArgumentType var26 = StringArgumentType.string();
      String var25 = var10002;
      RequiredArgumentBuilder var96 = MioType0758.argument(var25, var26);
      SuggestionProvider var28 = WaypointsComponent::m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5;
      RequiredArgumentBuilder var27 = var96;
      RequiredArgumentBuilder var97 = var27.suggests(var28);
      var10003 = recoveredText$3();
      StringArgumentType var30 = StringArgumentType.string();
      String var29 = var10003;
      RequiredArgumentBuilder var107 = MioType0758.argument(var29, var30);
      SuggestionProvider var32 = WaypointsComponent::m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji;
      RequiredArgumentBuilder var31 = var107;
      RequiredArgumentBuilder var108 = var31.suggests(var32);
      Command var34 = var0 -> {
         String var10001x = recoveredText$3();
         Class<String> var5x = String.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var0;
         String var1x = var3x.getArgument(var4x, var5x);
         var10001x = recoveredText$9();
         Class<String> var8x = String.class;
         String var7x = var10001x;
         CommandContext<?> var6x = var0;
         String var2x = var6x.getArgument(var7x, var8x);
         short var10000x = 28206;
         MioType0640 var9x = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
         List var23x = (List)var9x.getRegistry();
         Predicate<MioType0167> lambdaLocal11 = var2xx -> {
            int var4xx = 919828054;
            MioType0167 var3xx = var2xx;
            String var6xx = var3xx.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var4xx);
            String var5xx = var2x;
            if (var5xx.equalsIgnoreCase(var6xx)) {
               MioType0167 var7xx = var2xx;
               String var9xx = var7xx.getName();
               String var8xx = var1x;
               if (var8xx.equalsIgnoreCase(var9xx)) {
                  return true;
               }
            }

            return false;
         };
         List var10x = var23x;
         var10x.removeIf(lambdaLocal11);
         String var12x = recoveredText$23();
         MutableText var19x = Text.literal(var12x);
         String var14x = var1x;
         MutableText var13x = var19x;
         MutableText var20x = var13x.append(var14x);
         String var16x = recoveredText$25();
         MutableText var15x = var20x;
         MutableText var21x = var15x.append(var16x);
         byte var18x = -1;
         MutableText var17x = var21x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var17x, var18x);
         return 1;
      };
      RequiredArgumentBuilder var33 = var108;
      ArgumentBuilder var36 = var33.executes(var34);
      RequiredArgumentBuilder var35 = var97;
      ArgumentBuilder var38 = var35.then(var36);
      RequiredArgumentBuilder var37 = var87;
      ArgumentBuilder var40 = var37.then(var38);
      LiteralArgumentBuilder var39 = var10000;
      var10000 = (LiteralArgumentBuilder)var39.then(var40);
      String var41 = recoveredText$10();
      var10001 = MioType0758.literal(var41);
      var10002 = recoveredText$9();
      StringArgumentType var43 = StringArgumentType.string();
      String var42 = var10002;
      RequiredArgumentBuilder var99 = MioType0758.argument(var42, var43);
      SuggestionProvider var45 = WaypointsComponent::m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5;
      RequiredArgumentBuilder var44 = var99;
      RequiredArgumentBuilder var100 = var44.suggests(var45);
      var10003 = recoveredText$3();
      StringArgumentType var47 = StringArgumentType.string();
      String var46 = var10003;
      RequiredArgumentBuilder var110 = MioType0758.argument(var46, var47);
      SuggestionProvider var49 = WaypointsComponent::m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji;
      RequiredArgumentBuilder var48 = var110;
      RequiredArgumentBuilder var111 = var48.suggests(var49);
      var10004 = recoveredText$11();
      StringArgumentType var51 = StringArgumentType.string();
      String var50 = var10004;
      RequiredArgumentBuilder var114 = MioType0758.argument(var50, var51);
      Command var53 = var0 -> {
         String var10001x = recoveredText$3();
         Class<String> var9x = String.class;
         String var8x = var10001x;
         CommandContext<?> var7x = var0;
         String var1x = var7x.getArgument(var8x, var9x);
         var10001x = recoveredText$9();
         Class<String> var12x = String.class;
         String var11x = var10001x;
         CommandContext<?> var10x = var0;
         String var2x = var10x.getArgument(var11x, var12x);
         var10001x = recoveredText$11();
         Class<String> var15x = String.class;
         String var14x = var10001x;
         CommandContext<?> var13x = var0;
         String var3x = var13x.getArgument(var14x, var15x);
         Predicate<MioType0167> lambdaLocal4 = var2xx -> {
            int var4x = 919828054;
            MioType0167 var3xx = var2xx;
            String var6xx = var3xx.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var4x);
            String var5xx = var2x;
            if (var5xx.equalsIgnoreCase(var6xx)) {
               MioType0167 var7xx = var2xx;
               String var9xx = var7xx.getName();
               String var8xx = var1x;
               if (var8xx.equalsIgnoreCase(var9xx)) {
                  return true;
               }
            }

            return false;
         };
         Predicate<MioType0167> lambdaLocal17 = lambdaLocal4;
         MioType0640 var16x = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
         Optional var10000x = var16x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal17);
         Object var19x = null;
         Optional var18x = var10000x;
         MioType0167 var5x = (MioType0167)var18x.orElse(var19x);
         if (var5x == null) {
            String var20x = recoveredText$17();
            Text var49x = Text.of(var20x);
            byte var22x = -1;
            Text var21x = var49x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21x, var22x);
            return 1;
         } else {
            MioType0640 var23x = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
            List var47x = (List)var23x.getRegistry();
            Predicate<MioType0167> lambdaLocal25 = lambdaLocal4;
            List var24x = var47x;
            var24x.removeIf(lambdaLocal25);
            short var48x = 28206;
            MioType0640 var26x = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
            List var52x = (List)var26x.getRegistry();
            int var28x = 1303915574;
            MioType0167 var27x = var5x;
            Vec3d var10005 = var27x.m$$S8MCFSIQGLTp1nYaq2I82VPgZufw1eedmj6wNOs17Oxa1Nbj1UhtaaTmi8BkesSkk0i843KA2QQSpN6dYpHlwxHt1BYBSEyYG(var28x);
            int var30x = -149699316;
            MioType0167 var29x = var5x;
            String var10006 = var29x.m$$q0yakKmBIB3CddBhGX50aGZ9rbdqeffRzRxkBqGIm7QWjZFpsqiXDZglccVqhrTVKzgWJYqnYNBeOV3AB4bmyJjppRd6WGx9y(var30x);
            int var32x = 919828054;
            MioType0167 var31x = var5x;
            MioType0167 var34x = new MioType0167(
               var3x, var10005, var10006, var31x.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var32x)
            );
            List var33x = var52x;
            var33x.add(var34x);
            String var35x = recoveredText$23();
            MutableText var6x = Text.literal(var35x);
            String var37x = var1x;
            MutableText var36x = var6x;
            var6x = var36x.append(var37x);
            String var39x = recoveredText$24();
            MutableText var38x = var6x;
            var6x = var38x.append(var39x);
            String var41x = var3x;
            MutableText var40x = var6x;
            var6x = var40x.append(var41x);
            byte var43x = -1;
            MutableText var42x = var6x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var42x, var43x);
            return 1;
         }
      };
      RequiredArgumentBuilder var52 = var114;
      ArgumentBuilder var55 = var52.executes(var53);
      RequiredArgumentBuilder var54 = var111;
      ArgumentBuilder var57 = var54.then(var55);
      RequiredArgumentBuilder var56 = var100;
      ArgumentBuilder var59 = var56.then(var57);
      LiteralArgumentBuilder var58 = var10001;
      ArgumentBuilder var61 = var58.then(var59);
      LiteralArgumentBuilder var60 = var10000;
      var10000 = (LiteralArgumentBuilder)var60.then(var61);
      String var62 = recoveredText$12();
      var10001 = MioType0758.literal(var62);
      Command var64 = var0 -> {
         MioType0640 var3x = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
         List var4x = (List)var3x.getRegistry();
         Stream var10000x = var4x.stream();
         Function<MioType0167, Boolean> lambdaLocal5 = MioType0167::isToggled;
         Comparator var6x = Comparator.comparing(lambdaLocal5);
         Comparator var8x = var6x.reversed();
         Stream var7x = var10000x;
         var10000x = var7x.sorted(var8x);
         Function<MioType0167, Text> lambdaLocal10 = MioType0167::m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf;
         Stream var9x = var10000x;
         Stream var11x = var9x.map(lambdaLocal10);
         List var1x = var11x.toList();
         MutableText var2x = Text.empty();
         String var13x = recoveredText$21();
         MutableText var12x = var2x;
         var12x.append(var13x);
         String var14x = recoveredText$22();
         MutableText var16x = Text.literal(var14x);
         List var15x = var1x;
         Text var18x = Texts.join(var15x, (Text)var16x);
         MutableText var17x = var2x;
         var17x.append(var18x);
         byte var20x = -1;
         MutableText var19x = var2x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var19x, var20x);
         return 1;
      };
      LiteralArgumentBuilder var63 = var10001;
      ArgumentBuilder var66 = var63.executes(var64);
      LiteralArgumentBuilder var65 = var10000;
      var65.then(var66);
      String var67 = recoveredText$13();
      var10001 = MioType0758.literal(var67);
      var10002 = recoveredText$3();
      StringArgumentType var69 = StringArgumentType.string();
      String var68 = var10002;
      RequiredArgumentBuilder var102 = MioType0758.argument(var68, var69);
      SuggestionProvider var71 = WaypointsComponent::m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji;
      RequiredArgumentBuilder var70 = var102;
      RequiredArgumentBuilder var103 = var70.suggests(var71);
      Command var73 = var0 -> {
         short var10000x = 3308;
         String var10002x = recoveredText$3();
         Class<String> var8x = String.class;
         String var7x = var10002x;
         CommandContext<?> var6x = var0;
         String var1x = var6x.getArgument(var7x, var8x);
         int var9x = 61620698;
         String var2x = m$$kPoQUKWGfQvvzrMZwtU633KvICEOJO0AqMxfXTVdIqgDSqIm7iNwBlT0GomGdcXzJR9KQipUNhrJrLWopypMoJMUlJJmlAzUu(var9x);
         Predicate<MioType0167> lambdaLocal3 = var2xx -> {
            int var4xx = 919828054;
            MioType0167 var3x = var2xx;
            String var6xx = var3x.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var4xx);
            String var5xx = var2x;
            if (var5xx.equalsIgnoreCase(var6xx)) {
               MioType0167 var7xx = var2xx;
               String var9xx = var7xx.getName();
               String var8xx = var1x;
               if (var8xx.equalsIgnoreCase(var9xx)) {
                  return true;
               }
            }

            return false;
         };
         Predicate<MioType0167> lambdaLocal11 = lambdaLocal3;
         MioType0640 var10x = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
         Optional var26x = var10x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal11);
         Object var13x = null;
         Optional var12x = var26x;
         MioType0167 var4x = (MioType0167)var12x.orElse(var13x);
         if (var4x == null) {
            String var14x = recoveredText$17();
            Text var29x = Text.of(var14x);
            byte var16x = -1;
            Text var15x = var29x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15x, var16x);
            return 1;
         } else {
            MioType0167 var17x = var4x;
            boolean var19x = !var17x.isToggled();
            MioType0167 var18x = var4x;
            var18x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var19x);
            String var27x = recoveredText$18();
            Object[] var10001x = new Object[]{var1x, null};
            MioType0167 var20x = var4x;
            var10001x[1] = var20x.isToggled() ? recoveredText$19() : recoveredText$20();
            Object[] var22x = var10001x;
            String var21x = var27x;
            String var5x = var21x.formatted(var22x);
            String var23x = var5x;
            MutableText var28x = Text.literal(var23x);
            byte var25x = -1;
            MutableText var24x = var28x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var24x, var25x);
            return 1;
         }
      };
      RequiredArgumentBuilder var72 = var103;
      ArgumentBuilder var75 = var72.executes(var73);
      LiteralArgumentBuilder var74 = var10001;
      ArgumentBuilder var77 = var74.then(var75);
      LiteralArgumentBuilder var76 = var1;
      var76.then(var77);
      MioContract0829 var78 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (var78.m$$AfYItpiBfiprGUmAttdm5qIAHyaMTzpkeXtqqheCkkz8dQOoOCJnlbufG80RzaIU5WaCUyiP6T6xU5T2GC1TVGUqmVeGgISap()) {
         MioType1492 var91 = new MioType1492();
         LiteralArgumentBuilder var81 = var1;
         MioType1492 var80 = var91;
         WaypointsComponent var79 = this;
         var79.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var80, var81);
         MioType0479 var92 = new MioType0479();
         LiteralArgumentBuilder var84 = var1;
         MioType0479 var83 = var92;
         WaypointsComponent var82 = this;
         var82.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var83, var84);
      }
   }

   static CompletableFuture m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(
      CommandContext var0, SuggestionsBuilder var1
   ) {
      MioType0640 var2 = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
      List var3 = (List)var2.getRegistry();
      Stream var10000 = var3.stream();
      Function<MioType0167, String> lambdaLocal5 = WaypointsComponent::m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM;
      Stream var4 = var10000;
      Stream var6 = var4.map(lambdaLocal5);
      var10000 = var6.distinct();
      SuggestionsBuilder var8 = var1;
      Stream var7 = var10000;
      return CommandSource.suggestMatching(var7, var8);
   }

   static CompletableFuture m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      CommandContext var0, SuggestionsBuilder var1, String var2
   ) {
      MioType0640 var4 = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
      List var5 = (List)var4.getRegistry();
      Stream var10000 = var5.stream();
      Predicate<MioType0167> lambdaLocal7 = var1x -> {
         int var3x = 919828054;
         MioType0167 var2x = var1x;
         String var10000x = var2x.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var3x);
         String var5x = var2;
         String var4x = var10000x;
         return var4x.equalsIgnoreCase(var5x);
      };
      Stream var6 = var10000;
      var10000 = var6.filter(lambdaLocal7);
      Function<MioType0167, String> lambdaLocal9 = MioType0167::getName;
      Stream var8 = var10000;
      Stream var3 = var8.map(lambdaLocal9);
      SuggestionsBuilder var11 = var1;
      Stream var10 = var3;
      return CommandSource.suggestMatching(var10, var11);
   }

   static CompletableFuture m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(
      CommandContext var0, SuggestionsBuilder var1
   ) {
      String var2;
      try {
         String var10001 = recoveredText$9();
         Class<String> var6 = String.class;
         String var5 = var10001;
         CommandContext<?> var4 = var0;
         var2 = var4.getArgument(var5, var6);
      } catch (IllegalArgumentException var11) {
         int var7 = 61620698;
         var2 = m$$kPoQUKWGfQvvzrMZwtU633KvICEOJO0AqMxfXTVdIqgDSqIm7iNwBlT0GomGdcXzJR9KQipUNhrJrLWopypMoJMUlJJmlAzUu(var7);
      }

      String var10 = var2;
      SuggestionsBuilder var9 = var1;
      CommandContext<?> var8 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9, var10);
   }

   static String m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0167 var0) {
      int var3 = 919828054;
      MioType0167 var2 = var0;
      String var4 = var2.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var3);
      String var1 = var4.toLowerCase();
      String var6 = ":";
      String var5 = var1;
      return var5.contains(var6)
         ? new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$14())
         : var1;
   }

   static String m$$kPoQUKWGfQvvzrMZwtU633KvICEOJO0AqMxfXTVdIqgDSqIm7iNwBlT0GomGdcXzJR9KQipUNhrJrLWopypMoJMUlJJmlAzUu(int var0) {
      ClientPlayNetworkHandler var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
      ServerInfo var1 = var3.getServerInfo();
      if (var1 == null) {
         return recoveredText$15();
      }

      String var5 = ":";
      String var4 = var1.address;
      String[] var2 = var4.split(var5);
      if (var2.length == ((1792465535 + var0 >>> 5 | 1792465535 + var0 << 27) ^ var0 >>> 8) - protectionSeed) {
         String var10000 = var2[1];
         String var7 = recoveredText$16();
         String var6 = var10000;
         if (var6.equalsIgnoreCase(var7)) {
            return var2[0];
         }
      }

      return var1.address;
   }

   static Vec3d m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(CommandContext var0, int var1) {
      String var10001 = recoveredText$3();
      Class<String> var6 = String.class;
      String var5 = var10001;
      CommandContext<?> var4 = var0;
      String var2 = var4.getArgument(var5, var6);
      MioType0640 var10000 = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
      Predicate<MioType0167> lambdaLocal8 = var1x -> {
         int var2x = 61620698;
         String var10002 = m$$kPoQUKWGfQvvzrMZwtU633KvICEOJO0AqMxfXTVdIqgDSqIm7iNwBlT0GomGdcXzJR9KQipUNhrJrLWopypMoJMUlJJmlAzUu(var2x);
         int var6x = -1362463652;
         String var5x = var10002;
         String var4x = var2;
         MioType0167 var3x = var1x;
         return var3x.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var4x, var5x, var6x);
      };
      MioType0640 var7 = var10000;
      Optional var13 = var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal8);
      Object var10 = null;
      Optional var9 = var13;
      MioType0167 var3 = (MioType0167)var9.orElse(var10);
      if (var3 == null) {
         return null;
      }

      int var12 = ((1683707990 + var1 >>> 5 | 1683707990 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      MioType0167 var11 = var3;
      return WaypointsModule.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var11, var12);
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00f4v\u00cfhO\u00ea",
         "\f\u001b",
         ":X4(I\u00eb\u00b8\u00d8\b\u0083)T",
         "y\u00e8\u001d\u00d7h\u00d7r\u00d2\u0005",
         "\u008e\u009c\u0015\u00ae\u009b\u00c2\u009fhp\u0099E\u00e4\n\u0000\n\u00df\u00adD",
         "R\"\u000e",
         "\u00c0T\u00d6\u00a2",
         "\u001c\u0088\u00060n\u00bc\u0007\u00e5\u00ca",
         "!\u00ed\u00a1\u009c\u009a)\u0099W\u0019",
         "\\L\u00ce\u009f\u00b4\u008c\u00d7\u00da]\u00b2z\u0017\u001eDuor",
         "][\u00f9\u00c3\u00f1P",
         "\u00bb.\u00b3\u00f8O\b\u00051#",
         "\u0006\u00e3\u00cd",
         "\u0083m\u00b4\u0090\u00af\u0005\u0019\u0090\u00a0\u0086_\u0007I|bP\u00a0\u00b5",
         "W\u0080w\u00f5\tP",
         "W\u0089$\u0019",
         ")\u00e6\u00c5\u00e1\u0081+\u00dcUK",
         "7\u00cd\u00a3\u00af\u0019\u008ab\u001a\u00eb\u00aa\u00ac\u0014\u00c7*6mbD\u00d0\u00c3",
         "\u0082\u00b4\u00d8\u00bcBh",
         "iw ",
         "\u00feN\u009elu",
         "\u00de\u00ba\u0010z}g\u00e4",
         "g\u0005\u00a9\u00b6X\u00a9J~\u00ee&\u001d\u0092\u00c9\u000f\u0084\u00c9\u000e",
         "/\u008fm\u00db\u00f4\u0084",
         "\u00ceN\u00b6v\u008f\u0004",
         "K/\u00ad\u00d8\u008c\f}\u00b1\u007f\u00ec\u009e\u00d0A*\u000f\u009f",
         "\u0088:\u00d5z\u0083X\u009c;\u0010",
         "\u00af\u00ce\u00b0\u00cf{\u0086.\u009bb\u009a\u008c\u0005\u00fb\u00fd\u00c2\u0097\u00c6",
         "\u00835\u001f\u0019\u00ba\u00e9",
         "\u00cc\u0098\u001d\u00bf6[",
         "\u0016\u00cb",
         "\u0088\u00aa\u0083e",
         "\u00fbqV",
         "Lc\tD\u00e95q9k\u0099(\u00d38C\u0010\u00842\u0013\u00995\u0092\u009e\u0005|",
         "\u00ad\u00171"
      };
      c = var0;
      String[] var1 = new String[35];
      d = var1;
      long[] var2 = new long[]{
         -2813429710808193564L,
         8817497884404190559L,
         1400633896200364793L,
         8936188755061623331L,
         2537642526681111741L,
         937862124898837431L,
         1329303668639997140L,
         -3550509562744402896L,
         2881576263973713677L,
         7791425824099330938L,
         2081865860368589254L,
         6909561869701950904L,
         7046872411322343089L,
         4073981780332707291L,
         -8263081199373711254L,
         7508818541046267381L,
         -8152344438395074188L,
         7648673047331084254L,
         382987853490532100L,
         285985614187450305L,
         7258392428495846019L,
         -8259241937099245384L,
         869771372635629894L,
         4399412276681608649L,
         -1860715972991615974L,
         1550073678523537182L,
         -262721432625247105L,
         5000956391437295250L,
         -9035345345394232884L,
         -213633759111156790L,
         2068584145449840931L,
         7189107230240815071L,
         -3683624838781508413L,
         -742711180635129363L,
         -7653974755705375874L,
         -1041852447862843774L,
         -402448877321627327L,
         2860717199258871482L,
         -2260507314488334124L,
         3648542974984171706L,
         -7249316819748749021L,
         -6167870727313800445L,
         5756751654377691805L,
         -3708695918830865650L,
         -231637797734329255L,
         6102944434100481105L,
         5423902340577117402L,
         -730515518192568642L,
         2400853936918794465L,
         7562375395912358221L,
         -5090001575117396645L,
         5553888331636093703L,
         -1457968579530632840L,
         535309831252577796L,
         2829991974134650907L,
         -5512903345059946035L,
         6666514881602842939L,
         -8514789809369454651L,
         3454639617116190031L,
         -1604203409646344119L,
         -3534052598180578789L,
         8026379090735135338L,
         -3188578532149157020L,
         -7702552250053198295L,
         -7686600157411684196L,
         4022986265019099840L,
         7271455745155817658L,
         -752878967141618597L
      };
      e = var2;
      Integer[] var3 = new Integer[68];
      f = var3;
      long[] var4 = new long[]{
         8639047628578648739L,
         4411483247869348892L,
         3189080396627479050L,
         460391534231830402L,
         5280045515389162879L,
         4638679260462000028L,
         8473028511150234928L
      };
      i = var4;
      Long[] var5 = new Long[7];
      j = var5;
      Object[] var6 = new Object[]{
         "<H>0Z\u00042Ay8]\u001f\u007f@4yZ\\)b\"9T?d\u001d[\u000fF\u001c(X_\u0012T\u0001&\u0014f\u0018b\u0005\u0005cD5W_?B\\.R?7\u001fT3ySe\u001c_%{\n\u0001O')V_5\u001aQ\u0015x\u0005\u0002B~\u0015\u0006]3\u001d\u007f\u001ek\u001b0\u001fH+]\u001f\u001e}Thv\u0006\u0010\u001b&'\u0003\u001b\"\u0014S\u0017z",
         int.class,
         "r,\u00054Ojy#\u0014{2rj$\u001d2",
         "e0\u000fIkfl>\f\u0000(kt6\u0005\u0006b`c-L\u0004igr:\u001a\u0013(Ji2\u000f\u0006hmE0\f\u0013cqr",
         "3\u000fN-j28\u0000_b\u000728\u001dK",
         "x`#T7\rso2\u001bV\u0003xd6A",
         "\u001cs\u0007e'3\u0015}\u0004,d>\ru\r*.5\u001anD8?;\u0018y\u0019?#3\u001129>-;\u001ao\u001e\"%2\f^\u001f\"&8\u001an",
         "lm>\u0000ubre$O8xho=\u0013)rhxf\"4zv`-\u0015:uji\u000e\u0014/bti",
         "#f+U%~-ol]\"e`n!\u001c6P8Wo\t|h\tpG@xw%PVl\u001fg\"puk\u0004w;h\u007f~?]\u0005k4M?b+6sZ-W9Mn\u007f']':W{\u001bE!WJK\u000by;A=O\u001cf\tJ4Y\u001av|vQt\u0014g raJt[~a\\Ax)vDGI\u0016",
         "m=\u00196W s5\u0003y\u001f i?\u001b>\u0016;)\f\u001d2\u001d<d=\u001b2",
         "\\|\u00146m\u0016Bt\u000ey\f\u0013Bt\r9\"\u000f",
         "V\u001ec\u0013\u001d'V\u001etO\u0011(LUtQ\u0011=K$%\bF\u007f",
         "~_o+\u0010.pV(#\u00175=WebLrcW\u0016\u0002<vi\t\"$1)\"kv\u001f\u0012\u0004YI$(; \"{5.Mwf\u000f\rr\u001a+u\t#\u0000\f(pT4\t6\"P|\u0006+\u0014\tgB8\u000bL1vB,'!\u0007I~\bq>0ky\u00052\u000f3Z|\u000br.\u0010%^t\u0002MyPY\u00122L",
         "MgZ\u00181kMgMD=dW,MZ=qP]\u001c\u0002o",
         "\ft\t,<\u001b\u0012|\u0013c^\u0007\u0015a",
         boolean.class,
         "s;8;\\#s;/gP,ip/yP9n\u0001y'\u0004z",
         "\t,\b+\u0000M\u0017$\u0012dmW\u000f!\u001b)ZQ\f#",
         "1TOIA\u001b?]\bAF\u0000r\\E\u0000pB5F\u0010s\u007f,2\u0002\u0002h\u0019.\r\u0003\u0019OrG\u0005ySr\u001c-\u000b\u0001%T`;0\u0005\u000bJ_#\u001bc\u0017VN\"0y\u0014l~6e\u007fUM~\u0001\u001egQng@0V\u0010cGF\u0006BRBP;nBRQP\u0013%\u0005-UD<.~\nsn\u001cm_-@e",
         void.class,
         "\u000548p\u0011\u0007\u00054/,\u001d\b\u001f\u007f/2\u001d\u001d\u0018\u000e{jJ",
         "\rNr(\u0012%\u0003G5 \u0015>NFxa\u001c;\u0006I\u0017s\r}\u0017b\u0013$\b=4Ql!9)&lm,\u001c&%H4\u001d=>S\u001f\u0011\u0006\u0003#*[,\u0000\r\u001bWn5+\u0014\u0012\u000fd8!<9\u0006\u001a\u0012\u000f\u001f\u0000TN8\u0017\r\u0007.yn\u00009\u000f5E\u00187\u0017\t\u0006q\u0014}!+\u0015Rh(\u0010~\bz\u000eu\u001c",
         "A/n\u0015vcO&)\u001dqx\u0002'd\\Rnu\u000f\u0019HfhO\u007fx\u001e-i\\2-O)>B~\u0013Az{J&\r:/Zt%63]9K\u007fr\nxIC3\u0012\u0001-jC\u0010#+|}\u001a\u000e1\u0015UtX\u0005\u0013\u001bTXI:p,|;G\u007f:=qH\u001f~((Wee8\u0015\u001fP`o!\u000b\u0015Q",
         "{}\\3B=ut\u001b;E&8uVz@9Q+C+a=$w@-b>rQ\u001c2E4[w?\u000bc\u0006.t9\u0016\u0013\u0014ay#\u0015G\u0011.h:h`>lQ8\u001di9[^\u0001g\u007f#ck<8m;p.\u001b4|\b n\u001f(\\<nq33Z<Li\u001c\u0016x\u001ct,\u0003'X\u0005Dp\u0013\rl",
         "t\n}\nMvj\u0002gE\u0010wl\u000ej\u0006MPj\u0019n\n\u000e",
         "7\u0015;r\u0000\u001e)\u001d!=H\u001e3\u00179zA\u0005s28}M\u001f4\u001b#",
         "d|\u0003z\u001aTd|\u0014&\u0016[~7\u00148\u0016NyFEe@\u000f",
         "tx&fq$zqanv?7p,/]\bnXmgS}VpM8t\fvyYmVs/Zl`a\u001ak*\u007f\u007f-%{n`]Q\u000eW{nLZ\u0004[*}aZ\u0004AYoay\u0018j|\\LY\u001c\\ja3U\u0002H\u007fcJR|+z`].\u0012mMBg\u007f--H?FT.M$MFY",
         long.class,
         "(P\u001dl|f!^\u001e%?k9V\u0017#u`.M^ d`'[\u00150?[.N\u0005+cl/~\u0002%dd.Q\u0004\u0000d`'[\u00150",
         "n%\u001dkwDg+\u001e\"4I\u007f#\u0017$~Bh8^'oBa.\u001574j\u007f-\u0005(\u007fEy\b\u0005,vOh8",
         "+<o:7T\"2lstY::eu>R-!,u(\\=>gz.Hf\u0000vf3U/\u0012ps/V-=v@#K-",
         "vUn\u001dtix\\)\u0015sr5]dT$nJI\t\u001dsQ-\u00013\u0017[pwvs%rH_\u0004,\bl?\u007f_\u0017BqH|Fq\u0015KmbV\u0014\tilAV\u000b?*T^[)\u0002Jl/B!9\u007fb\u007f\u0006\u0014\n,\\rD6?naNf6\u0012s1\\`x\u0015MSii\u0017\u001aIvHY\u0006Hv",
         "-#+6\r{$-(\u007fNv<%!y\u0004}+>h[\u000fy#-(|",
         "'u>WW\u001e)|y_P\u0005d}4\u001eo\u0019\tz]o|&\"E{o_\u00079_&n\u0006=!}yhF\u001a\u0005j!lo5rVXLk\u001d!rYbm\u001b}qUvZ2\r%U\b\r\u0015$Q|CP\u0002'VWu\u000eI)F|UG@~HqIrA\u0013YTmd>\u001dhG\u000fo=x_ES\u0006",
         "-\u0019,\u007f5l$\u0017/6va<\u001f&0<j+\u0004o3-j\"\u0012$#vO'\u0002$#9o\u000f\u0004&$5f \u0002\u0003$1o*\u00133",
         "\u0007K@7\u0010,rkK8\u0001c\u000fsX?\b*g",
         "0W4B*J9Y7\u000biG!Q>\r#L6Jw\u001f2B4]*\u0018.J=\u0016\n\u0019 B6K-\u0005(K\u0003J6\u001a.A6J",
         "I'\u0016h& G.Q`!;\n/\u001c!\u001b{w\f\bcw9`\u0013_|\fw\u0017wQ5!\u0000M)^u!\u0016|:aT\u001f-\u00102t3\u0018%L.la\u001e\u0016B\u0003\u007fo\u000e7\u001c$yd%|m\u0015HK\u0002&w5\u000f2wxo&ij(\"V\u000fRf!\u0018r0mk&\bq\u0012sav?awHW&",
         "\u0004+$WOI\r%'\u001e\fD\u0015-.\u0018FO\u00026g\u0018PA\u0012),\u0017VUI\u0005;\u001eWK\u0002*=-[V\u0002",
         ".c~bI\b[CumXG&[fjQ\u000eN",
         "hCGl=\u0006vK]#P\u001coRP\u007fr\u0007mP",
         "~r\u0006:X*~r\u0011fT%d9\u0011xT0cH@!\u0003w",
         "\f\u0001\u0002(n;\u0007\u000e\u0013g\u0003?\u0007\u0012',1\"\u0003\u000e\u0017,",
         "Gv\\K\u001c{2VWD\r4ONDC\u0004}'",
         "YmgffhYmp:jgC&p$jrDW%{?",
         "(kY!5I(kN}9F2 Nc9S5Q\u001b;j",
         ",^D\u0001h\u0013Y~O\u000ey\\8pD\u0005}\u0006L",
         "VlV\u001f9&Xe\u0011\u0017>=\u0015d\\V ,T~L&f/y~H3aq}}*=\u00019t]@1b WZ,'5\f~L\"\u001f&\u001e_m\u000e\b\u001a\u0000l|J58\u007fBO\u0000\u0002?=rhJ\u0016$1x|0 h\u0013k9\u0014<*\r\td4\u00055qY\u007fL:;/t{O\u0015\u0004%j{\"4i",
         "\u0001\u0005] P~]\u0017\u001f4,xS\u0001\u00025@J\u0005E[l\u0017\u001d\u0007\u001e\u001e)]}B\u001f\u00008,\"FB\u0010.O~T\u0000\u0004R",
         "\u0004V}I1q\u0000Ww\u0004P+\u0004\u0013,\u0012<\u0019VTuEaNXP#Lj1Q\u0015,\u0012P",
         "C}\f>\u0004\u0019\u001dcEj~_@h[\u0007\u001aNE|^w\u0006]\u001c;=c\u0013FYfM\u007f\u0000\u001f\u001e\u0005",
         "0Rqp*l}X3rKcmO\u000f.s28Da\"q0d#fq)dc\u001c7(*4\u0001",
         "cCD\u0015\u001a\u007fh\u0018D\u0014*v\u007f\blKs.4\\[\u0001vL\u001c_Y\u0010xs>B\u001dNUU<U{HN*iD`OU*\u0003a\\Kgb\u001e\u001f[;[*\u000fA\u001f\u0016Li\u0016\u001bb5ix\n\u0019lKJq\u0001\u001e\u001e\u0011jW\u0017DG0wLhV})jtcE\u001cM\u0016BbC\u001cKmU?Ahq\u0013p/_R\u0011Vq1N#HIo(UC\rHq9$\u001aOFr?EZ\u0015CpSM@\u0013Dql\u001c\u0019\u0010\u0014\u0013",
         "\fkc\u0005\u0015 \u0001u&W)\u0011*\u007fMkH(\u0001d!`\u0014z\u0010GC~\u0016\u001a7`xAL{SG{HX{7G&Z`\u0018\u001fYL\u0007V\u001a'JuQT',9v\u0006g. `S@e97hAfq81W-pm&.8~@[-RD{gy\u0005\u0000>Mai($@l\u0003i3\u000eK\\:K8T<&GX:\rk\u001c\u0003\u0017/\u000fk}CM*\r\u0007",
         "\u0004\u0014b\u0015$Z\u0004\u00103\u0014NCF\u000588wi\u001bIjK%d\u000b\u0018\u0018\"\u0004{\bV\u0011\n\f\u0019\u001brlI\u001fD\u0011o/C>D!\u0014,O\b\u001c\u0007UjM?o/\u0012\u0013Jv|\u0013g\r\u00174{V@b\u0000\"VQ\u00167J5g\u000bl\u001c\u0000-\u001a/m(C-_5b8?\u0003d\bK\u0001\u0014\rK\u000fm1rwE\u0016R\"\u00122D\bCS",
         "3PT:vw2I\u0003)\u001854V\u000eJ|$1B\u000b:`7h\u0005h.u,-X\u00182fuj;",
         "\u001bk;D\u0005=\u0015te^|bY?$S\u001b{9K\u001bP>_\u000fN\u0018|F:,I!K\"v,\u007f!c#h\u001f\u007f\u0002`\u0002;\u0019Y?k6W\u000eses\u0004l\u001a]1F\u0000y7s;[A}3oc\u0019\u0001=\tKd}\u0004J\rhdm8|\u001fo;O\u0012M1z\u0003\u00189VH,3Y\u0011i\u0004^\f\"L`\u0012wnNG;\u0012v^K\u001fe\u001bqa\u001aFfK\u0013",
         "\u0016\rRDXE\u0017\u0003GF)X\\Ea}xV\"T[aO\\\u0010\nT]H@>8dXeG,\u0007\u0001PT\u0007<\"dAe[\b\u0000EB`v\u001f,D\u0006HA\r;\u0005@\u0010B\u001b;\fbLx;8\u007f\u0005rAO\u0014\\bCP72Ldyd*\f{VJo\u000b,ZdUf\u001e\u0017F\u0002\u0016{:\bx=TZ\u0010\u0014\u0005QMQ\u0015\b=^Q\fI\u0013\u0007\u0000OE\u001di",
         "uY\u001b9p\u0013aU\u0012(M\u0017rE\u0019!!%%\u0006Gwvr&Z\u0005=<\u0012c[\u001b,M\u0018\u007f[\u0006{,\fsR\u0017F",
         "\u0010mb0\u000fGL\u007f $sABi=%\u001fs\u0013.a}H$Eu?=NEQy6,s",
         ";1\u001eMe?:?\u000bO\u0014\"qy-tE,\u000fh\u0017hr&=6\u0018Tu:\u0013\u0004(QX=\u0001;MYi}\u0011\u001e(HX!%<\tK]\f2\u0010\b\u000fu; \u0007II-86\u0007@kq\u0002\u0016\u00043\fO;b(\u0010k~*\u001a\u000e\u0000mD\u001e\u000707_w\u0015&\u0010\u0016mh\u001c3+\n\u000b+\u0001\u0017444r#2,\u0000Ls-'.qS\u007f{-;ORf,>U\u001d])<'o\u0015\b%!]",
         "8x'~Yf4a-\u0011B:r@W@LDczKwFv=uwpZX\u000fEr]]J0 zl\u001dZ\u0015Ek]An7dhXly\u001be,p[k\f$j(X}\f-Htb]\u000f^/J[)#}H{JQ\u0005mNA~L;Z|rum\u001b{Nm|x g(.a\\?Y\u0017+M('$*kGqg\u001c+uUq`$qkBv^%tm\\g>`usM\u0016c zn^*c${`'",
         "0?g\u001f'K*||C\u001cU!;u\u001apgwx,D&0&;p\u0013{\u0000>%rC\u001c\u000f4xg\u0001\u007fS&:s}#Hs5i\u001e\u007fZ1!\u0015",
         "]*cx\u0000$\u0018+}iq*\u00033zj\r8\t%\u001f|\u0017 \tvc~\u000e)\bI&`\r?\u0015)ca\u0013.d",
         "\u001c\u0015N4P\u0017\u001c\u000bHeiA\u0012\t[d\u0013/M\u000fCh\u0014WH\u0003\u0017ei@\u000b\u0004\u001a0Q@\u0015\u0002K\t",
         "dqu0Bfl|x/\u007fo#!M\u0015.a]0w\t\u0019konx5\u001ewA\\H03pSc-8\u00020CFH)3lwdi*6A`Hhn\u001evr_)(Fud_ \n\u001aOD\\Sm$v0pp\n\u0015gHV`\f/SUhW>\u001cXtHv\f\u0003Qasjj@LElTU@r0\u007fm6\u001c`rk\u0011lAfnap,\u001bcl\r}<Bqu7uiNl\u000f",
         "\nxC'4;Oy]6E'T_X#(!xrD1EbPgD-%'QyU\\",
         "/=OI\u0007'.3ZKv636]U\u001b95Y\u0019S\n$89\\R\u00145I#E]\u0017:v5EO\u001d_*!\u0011\t\fet?X]v",
         "\"*%Po8\"4#\u0001Vl,)0\f0k1R#\u0015?=tj#\u000b9lM",
         "V \u0012U\u0019WV>\u0014\u0004 \u0013^\u001c\u001a\u0013\\o\b)\u0005\nA\tE#G\b ",
         "6\u001byD\u0007&=@yE7/*PE\u0010r\u0001H'_yx\u000eZ\u0004'Ff#\u007fF_\u0010\r\u0014^\u0013L]Y5?\u0011sLR(8\u0003XgLs9;nI\u000e\fl\u001e'}W6o\u0015BEVzL\u001fs[l)eD\u007f\u0010\u000bqE5$yn\u0011~: Lf2F\u0018aPw6?6Ojl\u0007w-Q \u000etj\u001drAN.o\u001f\u001e\u0011\b%?Fa\u0018M*a|",
         "\u000e\u0007:)p\u007fC\rx+\u0011cR\u0013#5|XQvz)uxB\u000e\u007f%!u?\u001f')\u007f{\u0000N~*/\u0019",
         "1s;1\u00135:(;0#<-8&$D%ML\u0019'a\u0001{I\u001a\u000b\u0019dXN#<}(Xx#\u0014|6kx\u0000\u0017]em^=\u001ci\tztg\u0004[2nZ31_'Ct9,\u001e#Ghan^c}Lf\n[\u0014yof\u001ag\"kh98M\u0013E}\u0001of\b<+1.N7pY\u000eUJ:cz>j\u001bc`*\\9Jdznf1\u001fhg\u0014",
         "0`\u0005\u00145A<y\u000f{.\u001dzgm\u001c\u0012l\u0015[z\u0015\u0012O(vO>\u0019N*Y\u000b@pr(E~6\fs\u0011<|\u0002\u000eA8Ti%'p/ky 2p3;T=4{2X\r4,T\u0019h^+9s\f5v\"*I\u000bBU\u0001\tK\u0012[R\u0003:I\u0013cw>\u0016U\u0014FP\u001f\u0002C\u000by5Bu]7hT\u0002/X5\u0004\f\u00187J'dI\u0019)[V",
         "#|@w\u0014b\u007fn\u0002chdqx\u001fb\u0004V ?C:P\u0001%g\u0003~\u0019a`f\u001dohk|f\u00008\t\u007fpo\u0011\u0005",
         "]\u00026>1 RGj5Vz\u0018qk(;\u001d^\u00047j1sR\u000656V!Z\u0004648-X\u0006jS",
         " \u0005\u001aq\u0018Dx\u000f\\0uS8\u000eE,\u001a( \u0005\u001aq\u0018Dx\u000f\\0u",
         "\u0014Gm\u007f\u0004z\u0015Ix}uf\u0013_o|\u001cfr\u001aaz\u000es\u0012_`d\u001f\u0002\u0015H>v\u001b<\u0014Qieu",
         "9\fEw\u0005\u0005|\r[ft\by\u0012Ph\u000f$o\t^v\u0019.i\u0014T\fM\u0006|\u0014Hl\b\u0007b\u00059e\u0017\u0007n\r\u00064N\u0004>o",
         "Z:!)X8[44+)%\u0010r4!N<p\u0006\u000b\"k\u0018F\u0003\b\u000e\u0013}e\u000419w1e21\u0011v/V2\u0012\u0012W|P\u0014/\u0019c\u0010G>u\u0001Q+S\u0010!4U>~>+)\u0014:z\"skTz@\u0006t\u000fQ\rD%t\u001fm;V\"+=G\nx7\u0013jl\u0011\u0001a#+D.M\u0013\u001cPT'\\#v<M,Y?N<@}G$t4\u0015qZ^",
         " \u000bXu9Z~\u0015\u0011!C\u001b>\u001c\u0006!8\u001c8s\u0011=3\u001f9\u0018\u0006<<\u001cC\u0010\u0011}z\u001ayN\u000f4.`",
         "z}e\u0015\u0018tqrl\u0000w|/0\\\t&X\u007fdt-\u0019x{fZ:\u0012P\u007f`y\u0002J`BUU\u0016\u001e\\_nm\u0004\u001aI\u007fel\u0007\u001aR`\u007fgW\u001b@D{R,5\u007fgvh\t8);Fg\u000e6D>C|,*hbD+;Ii^!I]8R:@K(*`fBx(\u0018XXumg\u001ezarwXO#b\"\u0015",
         "5}\u00156|W1f\u00162\u001b\u000f&e\u0015?w=w$Jc'j4#\n8p\t3$\u0010 \u001b",
         "G?S\u000boAG!UZV\u001cA?:V<\u0003Z(\u0007\\:\u0006DGUN?D\u0011\u007fUP9\u0015(",
         "fC;Xh\u0010<Om\u001c\u0013IjTg\u0007\u007f{6\u00129\\\u0013C\u007fA:Y+CaGk`/HuO9XuVbH\u0007]/AxQ;]+@v(",
         "=d)uMr~d2u4p/p\u001e\fe~Qa$\u0010Rtc?+,UhM\r\u001b)xo_2~!I/O\u0017\u001b0xs{5:3}^l\u0019;wUi~\u000ez1\rjh\u000es\u0013QPH\r\u0000toi<!#\u0013^xD\u00073\u0015dLY9\u0004'WGx\u0019%\u0015HNm\"9s\u000bSI=\u0007L\nwg=?4\u000f{30Bs\n,n;\u007f|Ope\\",
         "\u001e\u001a5\u001a V\u0015A5\u001b\u0010UC\u0001\u0014\u0017uW.D1\u0002kKN\u00010\u001cz:",
         "r:L\u000e+^99\fW\u001a]d<XKaJeBNIc\u00188;\u0005J#A\t",
         "\u0005\u0015O\u0011\u0012&@\u0014Q\u0000c=D\u0012R\u0016c\u007f_\nH\u001b\u0003:^\u0014Yj\u001e!\\\u000b\u000b\u0006\u0007*Y\u00173",
         "[]A|\u00011\u001e\\_mp:\u0005XAn\u00117\u0019>@7\u0019=\u0018ZYv\u001d#bW^e\u001e3]\u0006\u0007fNQ",
         "y'T\u000ekXr|T\u000f[U2\u001cT\u00054P$,3\u00038V'\"\fRaUw@",
         "enSb'8&nHb^06*b61> *B*^5'3V<n-91\u0006[",
         "Gi\u00152\u0004oI:O(hjKm\u0018#3xXj\u0015=h=\u001cg\u0012>\t}Fb\u0010R\rfDk\u001f9\u00035\u001eqs",
         "cI\u0014E\u0004C=W]\u0011~\u0014p\\N\u0001\u0002\u0014{1@\u000e\u0013\u0015fSOCEF\u0000UH\u0019\u0007\u001apI[@@y",
         "}6\u0019BX-=<@\u0002`\u007f* nA\u000fm\"1AG`)$ \\J\u0000l%>M;[*&bXA\tb>!'\u0007X(~;I\u000bZ*\"\\",
         "!\fZ\u0002Qtj\u000f\u001a[`f=\u0011[T\u001al<\u001b#]\nw(\u001b\u001eW\fr6tXE\u00192k\r\u0013FYkZ",
         "|L\u001dp\tN|R\u001b!0\rtN\b \\vhL\rr\u0001\u000f#OM+0\u0019k]It\b\u0019u[\u0018M",
         "VM>~aa\u001d\u001a!zXy\n\u000e\u0001#\u0013~c\u007f\u0012\u001c8AE\u007f1=#[\u0018~h\u0007;yGx( \u001fn\u001f|\u0001\u000fhRf\\\u0005';vgr\u0003!gukf4\b\u0017!k\u0018c/>UBS>8=Rie`s3BBE)zdLOY\u001c{\t]j}\n\u0004\u0007ly\u001f\u0001\u0007b[{ChCh{AFh/c AGXzfpGN9:<uE\"i|7%\u001c]`98{&",
         "lPK,\u000e#!Z\t.o>![X'\nE2Y\\sV}2GZ\"o",
         "K(.\rxR@s.\fH[Wc0Q9W\u0018\f,#\tt@\u0004%\u0005\u0002^4\u001ftQ!q)~3\u0003$G\u0016!'3:d\u000b,\u0003\u0010\u0007\u007f\u001ep\u00106*l572\u0010)n7\u001d&\r#U%6)\u0013\u0014`8=&6\no\u0002)\u0018/\u0002S<\u0011r \u0002\u0002\u0011*8+*F\u0003\u0015%W\u0017q\u000b~8iq\u0000\u0017.%\b1Z\u0012,IP+B\u0000>)\u0015*\\\u0011O",
         "`K\u0017U)&k\u0010\u0017T\u0019/|\u0000\u0001Ne'1l.|R\u0007\u0002\u0014;NAqoA0V@ hP\bv)7\"\u0010\u001fnT/aH3HH.\u000fwN\u000ff:3j\u001c\fK/m`\"kf\u0001hm2}y7\r@\u0010\u000ff64|LX]8!A)_}\u0001:H.~D\b\u0012V\u0002|c-\"s\u001e1&2o^\fRz -Jp",
         "2\u000fR7B\u001c9TR6r\u0015.Dh<\u0013JZ6Z\r-\u001dGWtc?Mr\u0011l2NOb\u0015H/\u0002LE6w\u0019\r\u00009\u0013\u007f\u0010\u001c\u0016C'n\t\u0013\bIRx\u001e\u0013,R\u000em\u001a\u0000+|\bd(K r\u0016L1I\u000fR\"H!?.9\u0001^j\u00003|\u0016t\"\f\f=)\u000e83)_\u000b\bSKNn\tY2\u000b\u0014k\u000b5j\u0011\fy\u0019U/\u0010\u0012hh",
         "\u001bk;\rm]\u0017cl\b\u0012\u0005X,*,h\u001c\u0018[e\u001a~1\u000ee\u000e0sZ4D1\t)\u0010(8\r7)\f\u001aX\f(Q\"\u0010~\u0014\u0018X2&~0\nN\"?|<\bX^4{l/_\rNY/\u0015o\n\u0004[o\nM\u001d5il(T\u0003\u001fl\u001c\u0007(P\u0012q\nPP9&K9\"_$/R\u0014h+^\u0018a9\tk\u0004\u001dcU\u0006/Q\u0013j)\u0006+\u0000\u0012\u0000",
         "5\u0010\u0011\u001etq4\tF\r\u001a\"\"\u0016F\u0013f\"){H\u001cw#4\u0019GQ!pR\u001f@\u000bc,\"\u0003SR$O",
         "d\u0001Z4Z{p\rS%g\u007fc\u001dX,\u000bM7Y\bv]\u001a1\u0019\u00079\u001bym\u000bE-gpn\u0003Gv\u0006db\nVK"
      };
      k = var6;
      String[] var7 = new String[106];
      var7[1] = "java/lang/Integer";
      var7[15] = "java/lang/Boolean";
      var7[19] = "java/lang/Void";
      var7[28] = "java/lang/Long";
      l = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "waypoints";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "wp";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "add";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "pos";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "dimension";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "remove";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "delete";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "del";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "server";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "rename";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "target";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "list";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "toggle";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "\"\u0001\"";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "singleplayer";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "25565";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return "Waypoint not found";
   }

   // $VF: synthetic method
   private static String recoveredText$18() {
      return "Made the waypoint %s %s.";
   }

   // $VF: synthetic method
   private static String recoveredText$19() {
      return "visible";
   }

   // $VF: synthetic method
   private static String recoveredText$20() {
      return "invisible";
   }

   // $VF: synthetic method
   private static String recoveredText$21() {
      return "Waypoints list: ";
   }

   // $VF: synthetic method
   private static String recoveredText$22() {
      return ", ";
   }

   // $VF: synthetic method
   private static String recoveredText$23() {
      return "Waypoint ";
   }

   // $VF: synthetic method
   private static String recoveredText$24() {
      return " has been renamed to";
   }

   // $VF: synthetic method
   private static String recoveredText$25() {
      return " has been removed";
   }

   // $VF: synthetic method
   private static String recoveredText$26() {
      return " has been created";
   }
}
