package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1926;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.thread.ThreadExecutor;

public class AntiAFKModule extends Module {
   private MioType0042 m$$if4kUgUJYvXm4rVMepS3ideePHBib1AgBiKcDUpUoG8POnA6tPoQPA3HTONzC268PksOmnUXIutjNRphwnPDsmlS85CdMRTbC;
   private MioType0042 m$$WlonLRwGgo9UGkJjvICoLFeW4hdmzSV5Oo3ppbxdR3fRcMbMrOO6Hp215lvyTCaqYIylejSr71lBRuYfXJnURbG1XiYZUyssV;
   private MioType0042 m$$pN56KbXt9d2aRodFlYbatxbwaeTFHfP1qcK55Q7j6ek7e3t6IJ39W0YwTnY9LeQguj5xdVfaAKv8RoDybrhm0dNymhimhBMWe;
   private MioType0042 m$$j79ptPzJMqSIJ1rwKB1vIdZ4V1sV1c24PcjXlCc2Bs4S1ab90Ta3esEqQFeQoa0PI9G61DUpeqakDXaHPHW10DleNl6YNTL07;
   private MioType0042 m$$b08JeKk9gL9SkDXooNhIsLcK6oxkWMNsmbOp2AwF9PGJcrWrEY218eJ7nynidyvlIenzpZoVI8ObJz17oSZP63f3o5HTY5KmR;
   private MioType0042 m$$Od8QfgdfaSXpQSesGwQt8VzUDjM9kIFfXomt5IhGVvnnPxxGWdDk69p2msBdLnjM3qduoGQhU3e5nf9ZoGIA2Jau6OF7zYJpq;
   private MioType0042 m$$xWOKAY3gS4HGo2Dv2A3CF1M5oAy1sH3htLzqtWWTUNuru3Ucf7Cif5v3jq6GEb9YIFBaF0FuHGycZL6IsyxHdmTU17AqrCPBF;
   private final MioType0557 m$$P1wMXN2W85aRs8TpQIGczVK0ci6NU9lJaxS1QqIwGiSenC9DGRjPARjzFPlMl4EWudkHgjQrKuoU87c28UGAabkxi2rw5KgVL;
   private final MioType0557 m$$uQWaqzlhXTyolSO3MYMWineG06YMLaDOTDtTqOmKD30B8JjRSV1zrT0Wj1Z6ZrmrWUAAStv5EKrXdIFKzydl740SIXGmjjEaz;
   private boolean m$$qj0NDRgIjceenBxcrOAH0O1kuNNWTMWQ69RmFnW6OTyRW8ZTtkYPQewghTMlYGHQv7xGXyaIzJtzUDawrPoxj3QzFRPjYlMfk;
   private boolean m$$MCOBleRJ6Wh701fgtNh0Y0sQ6wsQUeg6A4RkxmTwVuDLKuaUFqEUCEMNazl5FM5RQc2EuG3I1S1QpIniqrsqy90Ms3dBWL7zw;
   private static int protectionSeed = 189485080;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AntiAFKModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      AntiAFKModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$P1wMXN2W85aRs8TpQIGczVK0ci6NU9lJaxS1QqIwGiSenC9DGRjPARjzFPlMl4EWudkHgjQrKuoU87c28UGAabkxi2rw5KgVL = new MioType0557();
      this.m$$uQWaqzlhXTyolSO3MYMWineG06YMLaDOTDtTqOmKD30B8JjRSV1zrT0Wj1Z6ZrmrWUAAStv5EKrXdIFKzydl740SIXGmjjEaz = new MioType0557();
   }

   @Override
   public void onEnable() {
      int var2 = -1036018400;
      MioType0557 var1 = this.m$$P1wMXN2W85aRs8TpQIGczVK0ci6NU9lJaxS1QqIwGiSenC9DGRjPARjzFPlMl4EWudkHgjQrKuoU87c28UGAabkxi2rw5KgVL;
      var1.reset(var2);
      int var4 = -1036018400;
      MioType0557 var3 = this.m$$uQWaqzlhXTyolSO3MYMWineG06YMLaDOTDtTqOmKD30B8JjRSV1zrT0Wj1Z6ZrmrWUAAStv5EKrXdIFKzydl740SIXGmjjEaz;
      var3.reset(var4);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      int var4 = 1610268087;
      AntiAFKModule var3 = this;
      if (var3.m$$4r4jpucesjAEkRedsQTvV3odCiigU9YpTosv5fSKvwrcAk0LBoaZa06gKXYsQkPHNUTFY1cLTK1lQRzFv2tKQFffOA5QuBfcO(var4)) {
         KeyBinding var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.jumpKey;
         if (var5.isPressed()) {
            MioType0042 var6 = this.m$$pN56KbXt9d2aRodFlYbatxbwaeTFHfP1qcK55Q7j6ek7e3t6IJ39W0YwTnY9LeQguj5xdVfaAKv8RoDybrhm0dNymhimhBMWe;
            Boolean var7 = (Boolean)var6.getValue();
            if (var7) {
               boolean var9 = false;
               KeyBinding var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.jumpKey;
               var8.setPressed(var9);
            }
         }

         MioType0557 var10000 = this.m$$uQWaqzlhXTyolSO3MYMWineG06YMLaDOTDtTqOmKD30B8JjRSV1zrT0Wj1Z6ZrmrWUAAStv5EKrXdIFKzydl740SIXGmjjEaz;
         MioType0042 var10 = this.m$$if4kUgUJYvXm4rVMepS3ideePHBib1AgBiKcDUpUoG8POnA6tPoQPA3HTONzC268PksOmnUXIutjNRphwnPDsmlS85CdMRTbC;
         Float var11 = (Float)var10.getValue();
         double var10001 = var11.floatValue();
         TimeUnit var15 = TimeUnit.SECONDS;
         double var13 = var10001;
         MioType0557 var12 = var10000;
         if (var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var15)) {
            int var17 = -1368653991;
            AntiAFKModule var16 = this;
            List var2 = var16.m$$fSEKJ8ubqVapKV8Zl6FU0ZZwW0rR26v2wkkYGt3SkkjteeBhLtiuWrFL91FuYWGxT79PXjSA37f5C0I3ZnmIZpuFsTMWy2JEy(var17);
            List var18 = var2;
            Collections.shuffle(var18);
            List var19 = var2;
            if (!var19.isEmpty()) {
               byte var21 = 0;
               List var20 = var2;
               Runnable var22 = (Runnable)var20.get(var21);
               var22.run();
            }

            int var24 = -1036018400;
            MioType0557 var23 = this.m$$uQWaqzlhXTyolSO3MYMWineG06YMLaDOTDtTqOmKD30B8JjRSV1zrT0Wj1Z6ZrmrWUAAStv5EKrXdIFKzydl740SIXGmjjEaz;
            var23.reset(var24);
         }

         if (this.m$$qj0NDRgIjceenBxcrOAH0O1kuNNWTMWQ69RmFnW6OTyRW8ZTtkYPQewghTMlYGHQv7xGXyaIzJtzUDawrPoxj3QzFRPjYlMfk) {
            int var27 = -2001240675;
            boolean var26 = true;
            MioType1739 var25 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
            var25.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var26, var27);
         }

         if (this.m$$MCOBleRJ6Wh701fgtNh0Y0sQ6wsQUeg6A4RkxmTwVuDLKuaUFqEUCEMNazl5FM5RQc2EuG3I1S1QpIniqrsqy90Ms3dBWL7zw) {
            int var30 = 979265132;
            boolean var29 = false;
            MioType1739 var28 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
            var28.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var29, var30);
         }

         this.m$$qj0NDRgIjceenBxcrOAH0O1kuNNWTMWQ69RmFnW6OTyRW8ZTtkYPQewghTMlYGHQv7xGXyaIzJtzUDawrPoxj3QzFRPjYlMfk = this.m$$MCOBleRJ6Wh701fgtNh0Y0sQ6wsQUeg6A4RkxmTwVuDLKuaUFqEUCEMNazl5FM5RQc2EuG3I1S1QpIniqrsqy90Ms3dBWL7zw = false;
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0202 var1) {
      MioType0202 var2 = var1;
      if (!var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         MioType0042 var3 = this.m$$WlonLRwGgo9UGkJjvICoLFeW4hdmzSV5Oo3ppbxdR3fRcMbMrOO6Hp215lvyTCaqYIylejSr71lBRuYfXJnURbG1XiYZUyssV;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            int var6 = 1610268087;
            AntiAFKModule var5 = this;
            if (var5.m$$4r4jpucesjAEkRedsQTvV3odCiigU9YpTosv5fSKvwrcAk0LBoaZa06gKXYsQkPHNUTFY1cLTK1lQRzFv2tKQFffOA5QuBfcO(var6)) {
               MioType0202 var7 = var1;
               if (var7.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
                  MioType0202 var8 = var1;
                  if (var8.m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP() != null) {
                     MioType0202 var9 = var1;
                     Text var10 = var9.m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP();
                     String var10000 = var10.getString();
                     int var12 = -890549407;
                     String var11 = var10000;
                     if (MioType0941.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var11, var12)) {
                        MinecraftClient var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                        Runnable var14 = () -> {
                           ClientPlayNetworkHandler var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
                              .networkHandler;
                           ClientPlayerEntity var0 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           Text var1x = ((PlayerEntity)var0).getName();
                           String var10001 = var1x.getString();
                           double var10002 = Math.random();
                           long var2x = 4666723172467343360L;
                           double var4x = var10002 * 10000.0;
                           String var7x = new MioType1511()
                              .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((int)Math.floor(var4x))
                              .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10001)
                              .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$2());
                           ClientPlayNetworkHandler var6x = var10000x;
                           var6x.sendChatCommand(var7x);
                        };
                        MinecraftClient var13 = var15;
                        ((ThreadExecutor)var13).executeSync(var14);
                     }
                  }
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1567 var1) {
      int var3 = -1036018400;
      MioType0557 var2 = this.m$$P1wMXN2W85aRs8TpQIGczVK0ci6NU9lJaxS1QqIwGiSenC9DGRjPARjzFPlMl4EWudkHgjQrKuoU87c28UGAabkxi2rw5KgVL;
      var2.reset(var3);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1009 var1) {
      int var3 = -1036018400;
      MioType0557 var2 = this.m$$P1wMXN2W85aRs8TpQIGczVK0ci6NU9lJaxS1QqIwGiSenC9DGRjPARjzFPlMl4EWudkHgjQrKuoU87c28UGAabkxi2rw5KgVL;
      var2.reset(var3);
   }

   private List m$$fSEKJ8ubqVapKV8Zl6FU0ZZwW0rR26v2wkkYGt3SkkjteeBhLtiuWrFL91FuYWGxT79PXjSA37f5C0I3ZnmIZpuFsTMWy2JEy(int var1) {
      ArrayList var2 = new ArrayList();
      MioType0042 var4 = this.m$$pN56KbXt9d2aRodFlYbatxbwaeTFHfP1qcK55Q7j6ek7e3t6IJ39W0YwTnY9LeQguj5xdVfaAKv8RoDybrhm0dNymhimhBMWe;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         Runnable var7 = () -> this.m$$qj0NDRgIjceenBxcrOAH0O1kuNNWTMWQ69RmFnW6OTyRW8ZTtkYPQewghTMlYGHQv7xGXyaIzJtzUDawrPoxj3QzFRPjYlMfk = true;
         ArrayList var6 = var2;
         var6.add(var7);
      }

      MioType0042 var8 = this.m$$j79ptPzJMqSIJ1rwKB1vIdZ4V1sV1c24PcjXlCc2Bs4S1ab90Ta3esEqQFeQoa0PI9G61DUpeqakDXaHPHW10DleNl6YNTL07;
      Boolean var9 = (Boolean)var8.getValue();
      if (var9) {
         Runnable var11 = () -> this.m$$MCOBleRJ6Wh701fgtNh0Y0sQ6wsQUeg6A4RkxmTwVuDLKuaUFqEUCEMNazl5FM5RQc2EuG3I1S1QpIniqrsqy90Ms3dBWL7zw = true;
         ArrayList var10 = var2;
         var10.add(var11);
      }

      MioType0042 var12 = this.m$$b08JeKk9gL9SkDXooNhIsLcK6oxkWMNsmbOp2AwF9PGJcrWrEY218eJ7nynidyvlIenzpZoVI8ObJz17oSZP63f3o5HTY5KmR;
      Boolean var13 = (Boolean)var12.getValue();
      if (var13) {
         Random var3 = new Random();
         Runnable var15 = () -> {
            ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var2x = MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu;
            Random var1x = var3;
            float var4x = var1x.nextFloat(var2x);
            ClientPlayerEntity var3x = var10000;
            ((Entity)var3x).setYaw(var4x);
            var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            int var5x = 1127481344;
            float var7x = 180.0F;
            Random var6x = var3;
            float var9x = var6x.nextFloat(var7x)
               - MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
            ClientPlayerEntity var8x = var10000;
            ((Entity)var8x).setPitch(var9x);
         };
         ArrayList var14 = var2;
         var14.add(var15);
      }

      MioType0042 var16 = this.m$$Od8QfgdfaSXpQSesGwQt8VzUDjM9kIFfXomt5IhGVvnnPxxGWdDk69p2msBdLnjM3qduoGQhU3e5nf9ZoGIA2Jau6OF7zYJpq;
      Boolean var17 = (Boolean)var16.getValue();
      if (var17) {
         Runnable var19 = () -> {
            MioType0042 var1x = this.m$$xWOKAY3gS4HGo2Dv2A3CF1M5oAy1sH3htLzqtWWTUNuru3Ucf7Cif5v3jq6GEb9YIFBaF0FuHGycZL6IsyxHdmTU17AqrCPBF;
            Boolean var2x = (Boolean)var1x.getValue();
            if (var2x) {
               Hand var4x = Hand.MAIN_HAND;
               ClientPlayerEntity var3x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               var3x.swingHand(var4x);
            } else {
               ((MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh).attack();
            }
         };
         ArrayList var18 = var2;
         var18.add(var19);
      }

      return var2;
   }

   private boolean m$$4r4jpucesjAEkRedsQTvV3odCiigU9YpTosv5fSKvwrcAk0LBoaZa06gKXYsQkPHNUTFY1cLTK1lQRzFv2tKQFffOA5QuBfcO(int var1) {
      MioType0557 var10000 = this.m$$P1wMXN2W85aRs8TpQIGczVK0ci6NU9lJaxS1QqIwGiSenC9DGRjPARjzFPlMl4EWudkHgjQrKuoU87c28UGAabkxi2rw5KgVL;
      MioType0042 var2 = this.m$$if4kUgUJYvXm4rVMepS3ideePHBib1AgBiKcDUpUoG8POnA6tPoQPA3HTONzC268PksOmnUXIutjNRphwnPDsmlS85CdMRTbC;
      Float var3 = (Float)var2.getValue();
      float var10001 = var3;
      int var4 = ((-894336545 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-894336545 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 189485097;
      long var9 = (long)(var10001 * Float.intBitsToFloat(var4));
      int var8 = ((-894719416 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      long var6 = var9;
      MioType0557 var5 = var10000;
      return var5.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6, var8);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u008c\u00c6\u00e5\u0099\u0091\u0096\u00bc\u00125\u0013\u00ea\u00d5K\u00de\u001d\u008c\u00c7\u00ed\u00a9\u0084\u0081J\u00c0\bT\u00a4\u008dU\u0093\u00ef\u00e4\u00db\u0014\u0013\u00a1\u00ef\u009f\u0017\u00f7\u00aa\u00a91Kw\u0014G\u00db\u00ba\u00c6\u0098[\u00d2|8\u00ad\u00a9\u00ad6\u00e1+\u0010\u00d5'\u00d7",
         "\u0019\u00c6>\u0012|@\u00ad",
         "\u00d9\u0099\u0004y,\u00f98\u00ef\u00dd\u0099\u00f0\u0010\u00bc\u00bf\u00c12i\u00e4\u008f\u00dd\u00b6\u001c\u00f5\u0000^M\u00ae\u0086\u00bf\u00b2\u001e\u00d8\u0088\u00c3\u00b3\u0005\u0014\u0082!\u001b\u00c2@\u00d5"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         5650725512306365962L,
         -206027492541239676L,
         -2332170619957492070L,
         -4856914963527236927L,
         4785951612513199384L,
         7011481907369086426L,
         -7241483334484514369L,
         -5097367286946353772L,
         -4361316236310801194L,
         -6994244526894686888L,
         -6091482847930734504L,
         1965257684434438315L,
         1392429487754937111L,
         -2815255043147157117L,
         -3229816461221265316L,
         -5368214177604257254L,
         -3732745763014319093L,
         -8820326546556958433L,
         -8630913683647321939L,
         -4511987608118961892L,
         3200473797007569831L,
         5091879911174255852L,
         4625976925920102436L,
         9021604120092335418L,
         4534156623776488000L,
         -2258527297471134858L,
         -3129220737847617689L,
         -4130455778050916969L,
         -7363639581385314171L,
         -2521556399177286144L,
         8958693014503830647L,
         8808354306634847682L,
         1167354136343424938L,
         8008247385870022119L,
         -606454996851458071L,
         -5943321749070259314L,
         -3990082511916560400L,
         4329614901440593290L,
         -9078263913698116039L,
         -3439187530983570129L,
         4246074928989628167L,
         4874526458987030732L,
         -3815818698351081897L,
         6356182216968697328L,
         -2710942400397891282L,
         8148639837316158206L,
         1864313725592658168L,
         -4221676551761894930L,
         3300571520977716799L,
         2970751441853860768L,
         8332992144364030840L,
         437368828136556651L,
         7998887006913453484L,
         -7556373420823714807L,
         -2547535943723072506L,
         -2994877038510312419L,
         -6445547613035664499L,
         2733775904310720970L,
         6448085522644644624L
      };
      g = var2;
      Integer[] var3 = new Integer[59];
      h = var3;
      long[] var4 = new long[]{85772099848801325L, 230519016545817428L};
      i = var4;
      Long[] var5 = new Long[2];
      j = var5;
      Object[] var6 = new Object[]{
         "M=r=a\u0004C455f\u001f\u000e5xtM(W\u001d9<C]o5\u0019cd,O<\r6FS\u0016\u001f8;q:Ro+$=\u0005B+4\u0006A.n>:\u0017J$bo):J$x\u001c;:i8S9\b\u0017I<e/5hE\"q:7\u0011B\\\u0012?4\u0006>2T\b\u0016<o\r\u0014\rk\u001dD\u000eta\u0019\u001dI",
         "9\u0014l^mh2\u001b}\u0011\ff9\u0010yK",
         void.class,
         "\u001e53\u001c%\u001b\u0015:\"SI\u0018\u001b8 \u001ce",
         boolean.class,
         "\u0013&\u0005\b\u001e\u0014\u0013&\u0012T\u0012\u001b\tm\u0012J\u0012\u000e\u000e\u001cF\u0012E",
         "\u0017b>\u00033_\u0017b)_?P\r))A?E\nX{\u001fh\u000e",
         "\u0017@Ebv\\\u0019I\u0002jqGTHO+/d4\u007f\u001fU,R?ORx,\nH\u0017\u0003dSI\u0010U?AI\\I`#HWC\bB\u0018AlZ\u0003h'lv~ U\u0000zE]BM[|+[>IY^~f\u000eq-;^X5F\u000f\u007fY\u0001 v3JGc3}RIVx5\u001d]hnK\u0017J\fF{",
         ">d\u0011:b\u00115k\u0000u\n\u0011;d\u0013",
         float.class,
         "Q3%}\u001e,Z<42b5U<2~\\%",
         "1\u0018\u0015\u0003BK?\u0011R\u000bEPr\u0010\u001fJ\u001b\u0012\u000b\f]\u0003rf:-h+\u0012\u0017-\u000eA\t}Pi\u0016M\rfi\u0005M\n'\u001aP\u001a2p\r\u001bc\u001bNw&f\u0016=\u0017|;Ye\u001e'\u007f\u001cNKd1_\nQ]$\u001eKZqA(;S9{\u0013\u000f\u001ebW]b9\u0014\u0002^aN\u0010%L\n|N\u0011Et_}",
         int.class,
         ")A\u000f\u0012'87I\u0015]E$0T",
         "6LYNIR6LN\u0012E],\u0007N\fEH+v\u001eP\u0010",
         "_M>\u0012h7AE$]\u0005-Y@-\u00102+ZB;",
         "\u001d\u000b\u0012<qj\u0013\u0002U4vq^\u0003\u0018uR]=)n\u0015LH\u0011'X\u0006,r\u0006:I\u000bBvD?Y\u0006 T$\tv&Sp\u0012\u001eK`@s\u0013\u001dK\b*F\u0018\\z\u0017nD\u0016\u0016{\u0010kc1\u0019\ngZG)'H#+=\u0004$e8yL;;i\u0015ZJ47}?Mo:\nK\u0004.F4\\\u000e!V",
         double.class,
         "|$\u001d\u0004QWb,\u0007K\u001cMx&\u001e\u0017\rGx1E1\u0016Os\u0010\u0005\f\u000b",
         ";?Rz0S56\u0015r7Hx7X3 x2b\u0012q?\u000b\u000elI@7t\u0012\u00111Q7u.,('lin\f\u001f&0P\u0003\u001bLu\u001f_&;6S=E\u0017\u00165V\u001aHb\u0010\tp+^4o\u000f[\u0018fd \u001d\u007f\u0016T\u0002,;E\bD72.\u007foT<9EU\u000f\t4\u0016/\\)R7b*y\u001d",
         "\f\u0000(x\u0013Z\u0012\b27oN\b\u00051t",
         long.class,
         "53\u001ch\u001b153\u000b4\u0017>/x\u000b*\u0017+(\tZs@i",
         "f\u001aQY)Dm\u0015@\u0016T\\~\u0012I_",
         "s\u0003_\u0005l&}\n\u0018\rk=0\u000bUL4\u0004H\u0014B\rO\u0013y>\u0005%S#\u007f^%*U\u007f}\u000e31w1]Q0Q@3[\u0002'\u001bh%k3$-c/,R4Xk8rW\u0012\u001bi~oR%$0\u000bl+F\u0000w\u001eWW\u0015\u0011B=R#!\u001a|\u000eI*\u0003:h-(\u0002\u001c-j!Z^\t_l",
         "1y\u0019\u0002(\u0018?p^\n/\u0003rq\u0013Kw\u0016h~\u0004\u0003/;\u000bE\u0007\u001auG?Tm)\t\u001biRr#\u0017:mY`'\u00128\tr_\u00071\u0015&Sr\u00171\u001c\bnT t\u0011\u0015)U\u001f-\u0019.f\u000f\u001bq\u001f\u0016q\u000e$9\u001e\u000bxu\u0005\fN;%\u007f\u0004\u0003D\t/uWy\u001f\u0010~\\%\u000507(]*8",
         "E<W R\u0001K5\u0010(U\u001a\u00064]icXA.\b\u001al6Fj\u001a\u0001\n4yk\u0001&a]q\u0011K\u001b\u000f7\u007fi==s!Dm\u0013#L9o\u000b\u000f?]8D\u0011\f\u0005m,\u0011\u0017M$m\u001bj\u000fI\u0007tZD>\b\nT\\r*J+C!\u001a*J8C\tQm5<W&Z\u0016\u0012\u001a}\u0006\u001975)v",
         "y`?\u001f7%y`(C;*c+(];?dZx\u0000j",
         "k;\u0003Rt*e2DZs1(3\t\u001bH\"ol}iz\u0013Q;`\bT}CkUNL,2iEJh1~jbiW\u0007q&\u001eL_\u000e`0dxN\u0017o.n\rX\u0000o\nuQM\u0004|\r[WD67\u0006UIl/5)u}h?C\b\u001e^~t|\u0015[IT<p*\u001av.&O\u000fxT(",
         "N~&S_AEq7\u001c<LPw",
         "\u0014!l<&m\u0014!{`*b\u000ej{~*w\t\u001b.!\u007f",
         "\u001czj\"_X\u0017u{m5[\u0003yp&",
         "\u0007\\XN6XJ\u0004O\u0015LIZ\r)\u0015s\u001dH\u0010\u0019P'IIa\u0013^3LR]XHsP6",
         "Y\"\baSoX\"\u00017?~\u0001e!1Cd;~%4Xv\u001b\u0019[1\u000ev\u0007yQ(]ug'\u0016:\u0001~\u0003h\u0014i\u0006\u001f",
         "r\n8eB\u00123O7/y\u00020SE.\u0017\u00156Q9pF\u0001s5",
         "j*g4u8tu\")\u001f &6\u0015\u0014o\u0015SXn?P\u0007`fe?G(i[\u0002\u0002E adf\u0005Z\u001ccF>&X?7Wc\u0001X\u0001DG9>\\+j$c\u0019N\u0000`ya5''iS2\"\"\u0001@c\u0018\u0001e.z@6\u0002\u007f7I `#o(fw?\r{~z'<+t.c+&D%7uv;xn!5j_",
         "\f)Hq<\u0014Tx\u0012\u001fV!KH ~o\nP$+\"=\u001bsF5 ]<T}\nz<Xs~\u0003n<<s#\u0011V_\u0014mIL`],~p\u001ab`'\rsMQi+TV\u000bS~<\\D-G\u007f:c(;[a%\f{\u000bmjYp~,OB\u000b\nH*_o/tiH_t\u0005\u007fYqq<U\fd\u0012ym\u000e\n\u0019A~5\fSyKgf\u000f3",
         ";U4k]\u0010k]11m\u0016v\u0010}\u0006+\f?[\u001d\u001dVI*rq\r55(v\b\u0013\b(:F.h/O\u001c\u0001\u000f3\u00108\u000bv\u0007$Q\u0001jx\u0006*2=\u0006g\u00004\u0007<1\\t*&M:lu+P?$\u0001r\u0016\u0016\t\u001bQ\u001c\u000f\u0002*\u0018B}\u0010\u0000)\u000b\u0001)\u001dP4cE\u000f/R\u0016\u0001N#T\u0003\u0001#\u00023h\u0007\u0014:AMd\fB3\\-n\u0015\u00110<w&\u0012\u001f>\u0000<0R\u0003Z",
         ",!\u0002q}\u00142<\u0016u\u001a\u0005&(\u0002*\u007f\u007f$ \u000f7f\r3'\u0011(\u001a",
         ">g\u0005UEE;-U\u0005$T7hV\u0004@BW$\u0005\u001bFU/i]\f\u001d/n{U\u0011@S0*AT$",
         "XF\rqhCI\u0005\u0015i\u0001\u0006_\u0002\u001ar\u0001LSH\u001enaFJ\u001b\u001d\u000e8\u0012_\u0002\u0013rfCKGw",
         "hx']\u0012+}=!\u0013lva=#E\u0000D0||\u0019T\u0013b3:\u001c\u0012/f&#_l*b,8F\u0010t38}\"",
         "\u000f!\u0018P\u0007a\u0004dHA{eOw\u0011V\u001d`\u0005\u0017\u0012H+X \u001b\u0013P\":<\u001a\u001b\u00185_S'\u001fR)d\\\u001b\fb4A\u001c\u0018.t<L:1\u001fO\u0007E2\u0002\u001cxJ{3\u001f?m1F\u0007\u0012)P<@>\u0019\u0013j\u001a?\u0019;-pB1\u0002\u00074j\u0012r\u001d\u0004+b8F\u0001b<\u0017*yS\u0007\u000e(Ar\u001c7\u0016\u0014\nd\\+r\u0018\u001a1\n;\u0012\u0012\u0003b\t[KF\u0016{\u0007'\u0015\u0017\u0002>c",
         "\u0010 Xf\u0006d\u0014uV*`=\u001fe\u0007?\f\u000fN!_`XXM&\u001a*[2\fc\u0015``a\u001ct\u001c<\u001c?M`YX",
         ",#p*$`=`h2M:j0c\u00156d\u001bAk\u001b\u0004-\rcw7}\u001a'cV\u00057\u00149Bv1)8wQH\f7\u001a!\";j\f:\u001b{h\u0012v\u0004\u001eAw1r\u000e\"aj'\u0002'{,No2\u0016:gp\u0015\u0006\u0010zGr*\u0003'(vo7\u0003\u001d\u0002_F\t/\u0011w`Re.-\u0017F:U#gv#w6+6-%\ne,n/|jo5=,\u001c0'23\" {1r/F",
         "5Z\u000208E+G\u00164_@2R\tv_E8T\u0014p-R?J\u000b\f4@7O\u0012~#G)Pn",
         "\fU,6\u0018%\u0001\u0005)eeq\\B\u001cb\u0001c\\>{4X`@\u000e>`\fa1",
         "\u00076|eof\u0017/ 3\u0017xK\u007f\nfOx\u001f\u000f~IV  \u0016\fc/O:\u001f\t^sR\u0001\u001f\u000b}H{\u0002\u0013\u001cCsM\u0003/-]YT\\\u0015.iXL(\u00159SiQ>\n\fRfo%\u0017\u001beGQ^lp:EF\u0001\u001a9R&C\n.!\\U~\u000bc&fO \u0001>\rczS\u0007<\u0002\u0003u`\u001c0+|)!\t!@",
         "| q1P\ry$hn \u0019!{v>I\u0015\u0018uv.Ms|nm?DO7x-# ",
         "|\"\u001a`.\u001c,d\fbP\u0015\u007f&:d*\u001bt5av\"\u0003,$]r7\u001aoZ",
         "\tg33~\n\bg:e\u0012\u0014S;9~L\u0013S!=\u0002,\u0007]b1fc\u0005\u000eeP",
         " \f\"\u0000`/0\u0015~V\u00181lE.(f\u000e,\u0000S\u0005E\u001dp2Y\u001a{\f\u001c\u0016w\u0004\\k'\ffYZ\u001a\u001e\u000e\\_f\u00049\u0015/\\#m\u0005\u0012{+{\u001e\u0019\u0011/Zu\u0017p\u000bg%r\u001a\u0019\u000f~\u001c!(=\u0000W\u001a^3\u001a7a\u0002g3\u0018\rt]W\b2 d9r?  l\rD\u001a\u00069Ffv,;\u0011`\u0000&j-\u0013\u001e",
         ")\u000fv\u0015F!wMuE>x5\u001e$ss^[\u00027BGCpJ\tv\u000eO}\f\u0004u\u0006OKM\u0015\u0010DG#\f4\u0012A~zc\u0005T\u0005FzQ(TSpSR\u000eT_`FH\u0004l\u000f$WO\u001bwqmE\r{pn\u007fB{q\u0017P R\n\u000b\u0013l{|s\u0018PCSbn\u000fwO'[\u007f;(\u000e|([*H\u0004e{XJ\u0019\u0003l{H2T[{ 2",
         "M\\SVktMH\u0000B\u001buMBLw\u007ftIN0\u0007fy\u001eSTHd*\u00192\u000eDq-AVAF\"* ",
         "\u0017\u0000HmBbB@\u000e3.aK\u0000T7BS\u001cG\b`\u0017\u0004\u001c\u000eK<J8W\u0018\u000b .=H\u0011O4Rc\u0019\u0005\nP",
         ".)Y\u0018\u0005Mq3L\u001fu\u0012x*AG\u0019 .h\u001d\u001dKw++K\u001e\u0014\u0013d)\u0018\u0019uN{;ZD\t\u0010*/\u001f ",
         "<\u000e\u0010d_'iNV:3$`\u000e\f>_\u00164NWe3{\u007f\r\u0000=\u000f0iM\u001cY",
         "7R~[U'i\u0010}\u000b-~+C~\u001c\u0011y\u007f\u0012)\u000bVyN\"!<@w|6\u001e\u0018s `\u0003\t\u0007LtZ^\u0013\u001eq||\u0011\u007f\bvXy\u00108\rdx?+\b\u0001DInW|\tnKV\u0014\u001b\u0005u[A2\u001e(|\"l+\u001e%\u0014\u007f^50(S!{,\u001b(Cu@&\u007f?PQi\u0004\u0005f\u001dz6\u0006\"\u0006\u0017ce\u0005B\\_dk\u000b~\u0017I$wo",
         "_?5:I5\u0012g\"a3,\u0015O! O<n86'_)Rs gCM",
         "\u0015Q~y<\u0017X\ti\"F\u0000I\u0010\u000f+'^M\fo!>\rNl6${\u0011U\\sp/\u0010$",
         "I\n\u0001\u0005Fw\u0011[[k\u0018}\u0013gE48{Jbr7'E\u001f]u\u0005\"W\u000bTA72Z*[d\u0019'o1``(&?9_\t\u0007\u001dK\u001cCf\t\u001e9\u0011\u0001y4!>1\u0005r6\u001dbNQ~\u0005.]\u001a\u0006`V\u0005L\bDJRBH\u001d~u\u000f1|\u000beJ\u0007\u0014G-tu\u0011\u0004}\u0012H8RA;\bK\b\u0017\u0015o\t:\u0001\u0005\u0013}\u0012F_T\u00078v",
         "]P\u0007Nl\u0003L\u0013\u001fV\u0005Y\u001bC!qTWeR\u001bmc]W\f\u0014QdAy>$TIFk\u0001A\\x\u0006{$$MIZO\u0006\u0005NLwX*\u0004\nd@J=EL<C\\=Ln`y|>?\t^@\b\u0012\u001cnoQp4\fhUem\n;ZfnL*\u001ahygY\u0011\u0006\u000e:z}\u000e81nRV\u0015\u0001CyUH\n}Z|MX\u001d\u0001M}\u0002RoGCzPSS\fU:L7",
         "D\u0016\u000e,\u001d'\u001b\f\u001b+mx\u0012\u0015\u0016s\u0001JAPN(m!A\u0002Hy\u0002{F\u0003\u0011\u0014Ts\u0012\u0012\u0012h\n\"\u0006Wv",
         "z0\u000b.Y\u0011}y\u0002>?Hxm\n\u001e^PdW\u0002\u0018XQuo\bTQ\u0014/4\u00187YEt2e?QMew\u0017(VSz\u000b",
         "s+h`|,xn8q\u0000(3}b|G<y=nHR\u000e\"\fP\u007f;p]hsce2&+2h^\u0002/4oF=\bak\\BB\u0007M\u001dB_8\tN\u000fI$nwah2qY#rn9rR+viO#O\nx)}T9\u001fF)_ak\u0000RlLuq/\u007f5~i@6Z\u0016<\u0018:?`=f$q) !\u0002(a|v1b\"x/uQ;vm6{-e'ys\u001f",
         "50.yrpj*;~\u0002/c36&n\u001d3si~\u0002$v4.?dt0\",A",
         "\fGT)&\u001aS]A.VEZDLv:w\f\u0006\u0010,i \tEF/7DFG\u0015(V\u0019YUWu*G\bA\u0012\u0011"
      };
      m = var6;
      String[] var7 = new String[67];
      var7[2] = "java/lang/Void";
      var7[4] = "java/lang/Boolean";
      var7[9] = "java/lang/Float";
      var7[12] = "java/lang/Integer";
      var7[17] = "java/lang/Double";
      var7[21] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AntiAFK";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Prevents you from being kicked for AFK-ing.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "r Hello! This is auto reply talking. \u0001 is currently AFK :'). [\u0001]";
   }

   public static class VisibilityRule01 implements Predicate {
      private AntiAFKModule m$$eJPM00E0SJatnI6WQzk7KsbavUSAebXsS9HXrls5cnOsH6b2AWVpkqEC6QnlMkUGkglBFiiIwHwskdWhVY5PMEx4OkrFWbaJi;

      public VisibilityRule01(AntiAFKModule var1) {
         this.m$$eJPM00E0SJatnI6WQzk7KsbavUSAebXsS9HXrls5cnOsH6b2AWVpkqEC6QnlMkUGkglBFiiIwHwskdWhVY5PMEx4OkrFWbaJi = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$eJPM00E0SJatnI6WQzk7KsbavUSAebXsS9HXrls5cnOsH6b2AWVpkqEC6QnlMkUGkglBFiiIwHwskdWhVY5PMEx4OkrFWbaJi.m$$Od8QfgdfaSXpQSesGwQt8VzUDjM9kIFfXomt5IhGVvnnPxxGWdDk69p2msBdLnjM3qduoGQhU3e5nf9ZoGIA2Jau6OF7zYJpq;
         Boolean var3 = (Boolean)var2.getValue();
         return var3;
      }
   }
}
