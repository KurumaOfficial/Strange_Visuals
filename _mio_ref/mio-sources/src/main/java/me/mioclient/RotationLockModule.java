package me.mioclient;

import com.mojang.authlib.GameProfile;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class RotationLockModule extends Module {
   private static FreeLookModule m$$eLsc3QlU6Dtls0LkJaE6sJF5CEwd7hp8stIZxGeXL334YBmzvRu1ysipHHEzNtbbim55gz7dDAx4f1UhnEcSglORGJfrwmECV;
   private MioType0042 m$$WH6ZSjJpMgRs8p4SMTmc5MsXnpYwPNQuFNaNNhJx2lCnyL4za4ISzD17ZlSmhreoyOc7RnI2jXnWyIs8rOqv7ihBiaN4TbVgN;
   private MioType0042 m$$VTlQAZFcudoWjTcYLIjFU1LrcVoy6xFFZ2NfSpqJzPmqRc9Du0nSLL2PJb0BFio4Xa9uD5H4u6KvXA50reLsssuBTGz7BAxI2;
   public MioType0042 m$$2oKGggoHv9mrMG5u6kEPg9yh3ew57pLmr8xi02tjEBmUNQl2adUhfxSzieV6FUrzwtNVvzpM1P7YhOzua2gUGciCdYjM4vvJS;
   public MioType0042 m$$9DNO2LCTm9WMQmQkOhuJwygC9qLM3ZbFwgzQH3oPqwfV3JlovX3izWwXJQW4CH6aqY3OCDGMtjtZFZRJjvTPGZKzRuQYHCTpu;
   public MioType0042 m$$YBy32G5opocnyRJjZPoTMHAu8P5OF2qLqPGg3ASoSRoPtPeYOQ1ZlMZ0RXS7drtTaf1S74FXPJatU9LckCfM4C4yzzpwD4l7x;
   public MioType0042 m$$W0d8yoorqIfv58LvyvaUa2lgOieVYVD24Gl8EPLeZnWv8x8WGEXbWeIVi1KCckjjJAdB0PyTNxnInUxt67a6bmU1ZjymWTtEu;
   public MioType0042 m$$TLzZ13q0tBiHDp2ilvWCTjBOQPnJak43Qtbudmfw7HouqKhznwowZpkj8JWlBUHngO9dzQG991JGmNTVxIo7myyx8wgqjkiUf;
   private MioType0042 m$$3vyDGMv5N9n3bHQBuSbbmpQ6zwxodNSMjBBUh1Am6cuXYQeyU7et9VNG5MlgWQIInYwGCi6bwyD4iW6XywkndotKuSisJI5sl;
   private MioType0042 m$$BS8U9M6aUdpldGLO4Pgc0va8rklpJ7M1CLw1ejHRj3YvWYnKMgm8fwykiAKtSeD6xQeVZcYGel6xwPSetjevIPUVgxbbmu0bp;
   private final RotationLockModule.MioContract1653 m$$TTxynDvfuYAC1o4ysmQ3UESxounmqO1KVBoIHd4lmDFWFszgvUgbj8Dzbu6ox06wn1Qpm42ZoPD3fSBpR4RraGJGo0DnSdY0d;
   private final RotationLockModule.MioContract1653 m$$TfTqtY64KYF9rhmBoBK0pcbUH5z0Re5yrgtOTT0F3TQVCKPUnoAtDVqkknhxsLbQQ9ZQstnDoESQMIZpKbVaMOZfvJVYZkaH6;
   private String m$$9EHqjR5l4oDjiTw319zFTAGj0JJLi2rKat107nFd1kTzWc7P0GSwaHrOCfckw5jruHroUqa7DBLdS4Cj17hjLEKw7SUasfxms;
   private static int protectionSeed = 1630367176;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public RotationLockModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      RotationLockModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$TTxynDvfuYAC1o4ysmQ3UESxounmqO1KVBoIHd4lmDFWFszgvUgbj8Dzbu6ox06wn1Qpm42ZoPD3fSBpR4RraGJGo0DnSdY0d = new RotationLockModule.MioType1654();
      this.m$$TfTqtY64KYF9rhmBoBK0pcbUH5z0Re5yrgtOTT0F3TQVCKPUnoAtDVqkknhxsLbQQ9ZQstnDoESQMIZpKbVaMOZfvJVYZkaH6 = new RotationLockModule.MioType1651();
      MioType0042 var10000 = this.m$$WH6ZSjJpMgRs8p4SMTmc5MsXnpYwPNQuFNaNNhJx2lCnyL4za4ISzD17ZlSmhreoyOc7RnI2jXnWyIs8rOqv7ihBiaN4TbVgN;
      Runnable var3 = this::m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx;
      MioType0042 var2 = var10000;
      var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
      var10000 = this.m$$2oKGggoHv9mrMG5u6kEPg9yh3ew57pLmr8xi02tjEBmUNQl2adUhfxSzieV6FUrzwtNVvzpM1P7YhOzua2gUGciCdYjM4vvJS;
      Predicate var10001 = var1x -> {
         MioType0042 var2x = this.m$$WH6ZSjJpMgRs8p4SMTmc5MsXnpYwPNQuFNaNNhJx2lCnyL4za4ISzD17ZlSmhreoyOc7RnI2jXnWyIs8rOqv7ihBiaN4TbVgN;
         return var2x.getValue() == RotationLockModule.MioEnum1652.PLAIN;
      };
      int var6 = 462569197;
      Predicate<Boolean> lambdaLocal5 = var10001;
      MioType0042 var4 = var10000;
      var4.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal5, var6);
      var10000 = this.m$$9DNO2LCTm9WMQmQkOhuJwygC9qLM3ZbFwgzQH3oPqwfV3JlovX3izWwXJQW4CH6aqY3OCDGMtjtZFZRJjvTPGZKzRuQYHCTpu;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$WH6ZSjJpMgRs8p4SMTmc5MsXnpYwPNQuFNaNNhJx2lCnyL4za4ISzD17ZlSmhreoyOc7RnI2jXnWyIs8rOqv7ihBiaN4TbVgN;
         return var2x.getValue() == RotationLockModule.MioEnum1652.PLAIN;
      };
      int var9 = 462569197;
      Predicate<Boolean> lambdaLocal8 = var10001;
      MioType0042 var7 = var10000;
      var7.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal8, var9);
      var10000 = this.m$$YBy32G5opocnyRJjZPoTMHAu8P5OF2qLqPGg3ASoSRoPtPeYOQ1ZlMZ0RXS7drtTaf1S74FXPJatU9LckCfM4C4yzzpwD4l7x;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$WH6ZSjJpMgRs8p4SMTmc5MsXnpYwPNQuFNaNNhJx2lCnyL4za4ISzD17ZlSmhreoyOc7RnI2jXnWyIs8rOqv7ihBiaN4TbVgN;
         return var2x.getValue() == RotationLockModule.MioEnum1652.PLAIN;
      };
      int var12 = 462569197;
      Predicate<Float> lambdaLocal11 = var10001;
      MioType0042 var10 = var10000;
      var10.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal11, var12);
      var10000 = this.m$$W0d8yoorqIfv58LvyvaUa2lgOieVYVD24Gl8EPLeZnWv8x8WGEXbWeIVi1KCckjjJAdB0PyTNxnInUxt67a6bmU1ZjymWTtEu;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$WH6ZSjJpMgRs8p4SMTmc5MsXnpYwPNQuFNaNNhJx2lCnyL4za4ISzD17ZlSmhreoyOc7RnI2jXnWyIs8rOqv7ihBiaN4TbVgN;
         return var2x.getValue() == RotationLockModule.MioEnum1652.PLAIN;
      };
      int var15 = 462569197;
      Predicate<Boolean> lambdaLocal14 = var10001;
      MioType0042 var13 = var10000;
      var13.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal14, var15);
      var10000 = this.m$$TLzZ13q0tBiHDp2ilvWCTjBOQPnJak43Qtbudmfw7HouqKhznwowZpkj8JWlBUHngO9dzQG991JGmNTVxIo7myyx8wgqjkiUf;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$WH6ZSjJpMgRs8p4SMTmc5MsXnpYwPNQuFNaNNhJx2lCnyL4za4ISzD17ZlSmhreoyOc7RnI2jXnWyIs8rOqv7ihBiaN4TbVgN;
         return var2x.getValue() == RotationLockModule.MioEnum1652.PLAIN;
      };
      int var18 = 462569197;
      Predicate<Float> lambdaLocal17 = var10001;
      MioType0042 var16 = var10000;
      var16.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal17, var18);
      var10000 = this.m$$3vyDGMv5N9n3bHQBuSbbmpQ6zwxodNSMjBBUh1Am6cuXYQeyU7et9VNG5MlgWQIInYwGCi6bwyD4iW6XywkndotKuSisJI5sl;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$WH6ZSjJpMgRs8p4SMTmc5MsXnpYwPNQuFNaNNhJx2lCnyL4za4ISzD17ZlSmhreoyOc7RnI2jXnWyIs8rOqv7ihBiaN4TbVgN;
         return var2x.getValue() == RotationLockModule.MioEnum1652.TARGET;
      };
      int var21 = 462569197;
      Predicate<Float> lambdaLocal20 = var10001;
      MioType0042 var19 = var10000;
      var19.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal20, var21);
      var10000 = this.m$$BS8U9M6aUdpldGLO4Pgc0va8rklpJ7M1CLw1ejHRj3YvWYnKMgm8fwykiAKtSeD6xQeVZcYGel6xwPSetjevIPUVgxbbmu0bp;
      String var45 = recoveredText$2();
      MioEnum0731 var24 = MioEnum0731.MIN;
      String var23 = var45;
      MioType0042 var22 = var10000;
      var22.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23, var24);
      var10000 = this.m$$YBy32G5opocnyRJjZPoTMHAu8P5OF2qLqPGg3ASoSRoPtPeYOQ1ZlMZ0RXS7drtTaf1S74FXPJatU9LckCfM4C4yzzpwD4l7x;
      String var46 = recoveredText$3();
      int var27 = 1473752668;
      String var26 = var46;
      MioType0042 var25 = var10000;
      var25.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var26, var27);
      var10000 = this.m$$TLzZ13q0tBiHDp2ilvWCTjBOQPnJak43Qtbudmfw7HouqKhznwowZpkj8JWlBUHngO9dzQG991JGmNTVxIo7myyx8wgqjkiUf;
      String var47 = recoveredText$4();
      int var30 = 1473752668;
      String var29 = var47;
      MioType0042 var28 = var10000;
      var28.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var29, var30);
   }

   @Override
   public void onEnable() {
      MioType0042 var1 = this.m$$WH6ZSjJpMgRs8p4SMTmc5MsXnpYwPNQuFNaNNhJx2lCnyL4za4ISzD17ZlSmhreoyOc7RnI2jXnWyIs8rOqv7ihBiaN4TbVgN;
      if (var1.getValue() != RotationLockModule.MioEnum1652.PLAIN) {
         RotationLockModule var2 = this;
         var2.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx();
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      MioType0042 var3 = this.m$$VTlQAZFcudoWjTcYLIjFU1LrcVoy6xFFZ2NfSpqJzPmqRc9Du0nSLL2PJb0BFio4Xa9uD5H4u6KvXA50reLsssuBTGz7BAxI2;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         int var6 = -452695804;
         RotationLockModule var5 = this;
         RotationLockModule.MioType1655 var2 = var5.m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z(var6);
         RotationLockModule.MioType1655 var7 = var2;
         if (var7.m$$eAXZUpva5WvRWGBIx3mUObfYnb4X5Uk8riuzKI00BesALbRKfXOKOswic1Ql0JOHdz8rNsbdjf5ZXgg7TQwJEEk72DTs0xvcj()) {
            int var9 = -1223290350;
            MioType0626 var8 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            var8.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3(var9);
            MioType0626 var10000 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            float[] var10001 = new float[2];
            RotationLockModule.MioType1655 var10 = var2;
            var10001[0] = var10.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14();
            RotationLockModule.MioType1655 var11 = var2;
            var10001[1] = var11.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR();
            boolean var15 = true;
            short var14 = 1200;
            float[] var13 = var10001;
            MioType0626 var12 = var10000;
            var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var14, var15);
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1208.MioType1212 var1) {
      MioType0042 var3 = this.m$$WH6ZSjJpMgRs8p4SMTmc5MsXnpYwPNQuFNaNNhJx2lCnyL4za4ISzD17ZlSmhreoyOc7RnI2jXnWyIs8rOqv7ihBiaN4TbVgN;
      if (var3.getValue() == RotationLockModule.MioEnum1652.TARGET) {
         int var5 = -1955929507;
         MioType0042 var4 = this.m$$BS8U9M6aUdpldGLO4Pgc0va8rklpJ7M1CLw1ejHRj3YvWYnKMgm8fwykiAKtSeD6xQeVZcYGel6xwPSetjevIPUVgxbbmu0bp;
         if (!var4.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var5)) {
            int var7 = -331045981;
            RotationLockModule var6 = this;
            Vec3d var2 = var6.m$$qvGgKRSijKgm44wBGt4Ufpw0gdHHn7ascjK0PdsPIbydr7eBmDQmgl4iy7mdf62kVbEeNod1qZg3XgNTdqy9Z0UJJO5QzCizS(var7);
            if (var2 != null) {
               ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var10 = ((Entity)var8).getEyePos();
               Vec3d var9 = var2;
               double var10000 = var9.distanceTo(var10);
               MioType0042 var11 = this.m$$BS8U9M6aUdpldGLO4Pgc0va8rklpJ7M1CLw1ejHRj3YvWYnKMgm8fwykiAKtSeD6xQeVZcYGel6xwPSetjevIPUVgxbbmu0bp;
               Float var12 = (Float)var11.getValue();
               if (var10000 <= var12.floatValue()) {
                  RotationLockModule var13 = this;
                  var13.disable();
                  return;
               }
            }
         }
      }

      MioType0042 var14 = this.m$$VTlQAZFcudoWjTcYLIjFU1LrcVoy6xFFZ2NfSpqJzPmqRc9Du0nSLL2PJb0BFio4Xa9uD5H4u6KvXA50reLsssuBTGz7BAxI2;
      Boolean var15 = (Boolean)var14.getValue();
      if (!var15) {
         int var17 = -452695804;
         RotationLockModule var16 = this;
         RotationLockModule.MioType1655 var38 = var16.m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z(
            var17
         );
         RotationLockModule.MioType1655 var18 = var38;
         if (var18.c()) {
            ClientPlayerEntity var39 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            MioType1208.MioType1212 var19 = var1;
            float var10001 = var19.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
            ClientPlayerEntity var10002 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var21 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
            ClientPlayerEntity var20 = var10002;
            float var42 = ((Entity)var20).getLerpedYaw(var21);
            RotationLockModule.MioType1655 var22 = var38;
            float var25 = var22.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14();
            float var24 = var42;
            float var23 = var10001;
            float var27 = MathHelper.lerp(var23, var24, var25);
            ClientPlayerEntity var26 = var39;
            ((Entity)var26).setYaw(var27);
         }

         RotationLockModule.MioType1655 var28 = var38;
         if (var28.d()) {
            ClientPlayerEntity var40 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            MioType1208.MioType1212 var29 = var1;
            float var41 = var29.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
            ClientPlayerEntity var43 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var31 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
            ClientPlayerEntity var30 = var43;
            float var44 = ((Entity)var30).getLerpedPitch(var31);
            RotationLockModule.MioType1655 var32 = var38;
            float var35 = var32.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR();
            float var34 = var44;
            float var33 = var41;
            float var37 = MathHelper.lerp(var33, var34, var35);
            ClientPlayerEntity var36 = var40;
            ((Entity)var36).setPitch(var37);
         }
      }
   }

   public float m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH(float var1, int var2) {
      MioType0042 var3 = this.m$$9DNO2LCTm9WMQmQkOhuJwygC9qLM3ZbFwgzQH3oPqwfV3JlovX3izWwXJQW4CH6aqY3OCDGMtjtZFZRJjvTPGZKzRuQYHCTpu;
      Boolean var4 = (Boolean)var3.getValue();
      if (!var4) {
         int var5 = ((-748063557 + var2 >>> 15 | -748063557 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
         float var6 = (var1 + Float.intBitsToFloat(var5))
            / MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
         return Math.round(var6) * MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
      } else {
         MioType0042 var7 = this.m$$YBy32G5opocnyRJjZPoTMHAu8P5OF2qLqPGg3ASoSRoPtPeYOQ1ZlMZ0RXS7drtTaf1S74FXPJatU9LckCfM4C4yzzpwD4l7x;
         Float var8 = (Float)var7.getValue();
         return var8;
      }
   }

   private float m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi(int var1) {
      MioType0042 var2 = this.m$$TLzZ13q0tBiHDp2ilvWCTjBOQPnJak43Qtbudmfw7HouqKhznwowZpkj8JWlBUHngO9dzQG991JGmNTVxIo7myyx8wgqjkiUf;
      Float var3 = (Float)var2.getValue();
      return var3;
   }

   private Vec3d m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH(Entity var1) {
      float var3 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      Entity var2 = var1;
      Vec3d var10000 = var2.getLerpedPos(var3);
      Entity var4 = var1;
      EntityPose var6 = var4.getPose();
      Entity var5 = var1;
      double var10002 = var5.getEyeHeight(var6);
      double var12 = 0.0;
      double var10 = var10002;
      double var8 = 0.0;
      Vec3d var7 = var10000;
      return var7.add(var8, var10, var12);
   }

   private Vec3d m$$qvGgKRSijKgm44wBGt4Ufpw0gdHHn7ascjK0PdsPIbydr7eBmDQmgl4iy7mdf62kVbEeNod1qZg3XgNTdqy9Z0UJJO5QzCizS(int var1) {
      if (this.m$$9EHqjR5l4oDjiTw319zFTAGj0JJLi2rKat107nFd1kTzWc7P0GSwaHrOCfckw5jruHroUqa7DBLdS4Cj17hjLEKw7SUasfxms == null) {
         return null;
      }

      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var3 = var2.getPlayers();
      Stream var10000 = var3.stream();
      Predicate<AbstractClientPlayerEntity> lambdaLocal5 = var1x -> {
         AbstractClientPlayerEntity var2x = var1x;
         GameProfile var3x = ((PlayerEntity)var2x).getGameProfile();
         return var3x.name().equals(this.m$$9EHqjR5l4oDjiTw319zFTAGj0JJLi2rKat107nFd1kTzWc7P0GSwaHrOCfckw5jruHroUqa7DBLdS4Cj17hjLEKw7SUasfxms);
      };
      Stream var4 = var10000;
      Stream var6 = var4.filter(lambdaLocal5);
      Optional var11 = var6.findFirst();
      Function<AbstractClientPlayerEntity, Vec3d> lambdaLocal8 = this::m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH;
      Optional var7 = var11;
      Optional var12 = var7.map(lambdaLocal8);
      Object var10 = null;
      Optional var9 = var12;
      return (Vec3d)var9.orElse(var10);
   }

   private void m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx() {
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var3 = var2.getPlayers();
      Stream var10000 = var3.stream();
      Predicate<AbstractClientPlayerEntity> lambdaLocal5 = var0 -> {
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != var0) {
            AbstractClientPlayerEntity var2x = var0;
            MioType0973 var1x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (!var1x.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var2x)) {
               return true;
            }
         }

         return false;
      };
      Stream var4 = var10000;
      var10000 = var4.filter(lambdaLocal5);
      Predicate<AbstractClientPlayerEntity> lambdaLocal7 = var0 -> {
         AbstractClientPlayerEntity var1x = var0;
         if (!((LivingEntity)var1x).isDead()) {
            AbstractClientPlayerEntity var2x = var0;
            if (((LivingEntity)var2x).isAlive()) {
               return true;
            }
         }

         return false;
      };
      Stream var6 = var10000;
      var10000 = var6.filter(lambdaLocal7);
      Predicate<AbstractClientPlayerEntity> lambdaLocal9 = var1x -> {
         ClientPlayerEntity var2x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10000x = ((Entity)var2x).getEyePos();
         AbstractClientPlayerEntity var3x = var1x;
         Vec3d var5x = ((Entity)var3x).getEntityPos();
         Vec3d var4x = var10000x;
         double var8x = var4x.distanceTo(var5x);
         MioType0042 var6x = this.m$$3vyDGMv5N9n3bHQBuSbbmpQ6zwxodNSMjBBUh1Am6cuXYQeyU7et9VNG5MlgWQIInYwGCi6bwyD4iW6XywkndotKuSisJI5sl;
         Float var7x = (Float)var6x.getValue();
         return var8x <= var7x.floatValue();
      };
      Stream var8 = var10000;
      var10000 = var8.filter(lambdaLocal9);
      Function<AbstractClientPlayerEntity, Float> lambdaLocal10 = this::m$$fDJmDuLXjPwsZGbo5in30HHVgRdJRiWJIkpEwG00Ub9oVSqer9PPgV8Se717OEFGhEbN33HvG9QJlMDb0TRM6zs2tpT4yWjQ2;
      Comparator var12 = Comparator.comparing(lambdaLocal10);
      Stream var11 = var10000;
      Optional var20 = var11.min(var12);
      Object var14 = null;
      Optional var13 = var20;
      AbstractClientPlayerEntity var1 = (AbstractClientPlayerEntity)var13.orElse(var14);
      String var10001;
      if (var1 == null) {
         var10001 = null;
      } else {
         AbstractClientPlayerEntity var15 = var1;
         GameProfile var16 = ((PlayerEntity)var15).getGameProfile();
         var10001 = var16.name();
      }

      this.m$$9EHqjR5l4oDjiTw319zFTAGj0JJLi2rKat107nFd1kTzWc7P0GSwaHrOCfckw5jruHroUqa7DBLdS4Cj17hjLEKw7SUasfxms = var10001;
   }

   private float m$$fDJmDuLXjPwsZGbo5in30HHVgRdJRiWJIkpEwG00Ub9oVSqer9PPgV8Se717OEFGhEbN33HvG9QJlMDb0TRM6zs2tpT4yWjQ2(Entity var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var10000 = ((Entity)var2).getYaw();
      int var4 = -1836670382;
      Entity var3 = var1;
      float var6 = MioType0626.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(var3, var4)[0];
      float var5 = var10000;
      return MathHelper.angleBetween(var5, var6);
   }

   private RotationLockModule.MioType1655 m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z(int var1) {
      MioType0042 var2 = this.m$$WH6ZSjJpMgRs8p4SMTmc5MsXnpYwPNQuFNaNNhJx2lCnyL4za4ISzD17ZlSmhreoyOc7RnI2jXnWyIs8rOqv7ihBiaN4TbVgN;
      RotationLockModule.MioEnum1652 var3 = (RotationLockModule.MioEnum1652)var2.getValue();

      return switch (var3.ordinal()) {
         case 0 -> {
            RotationLockModule.MioContract1653 var4 = this.m$$TTxynDvfuYAC1o4ysmQ3UESxounmqO1KVBoIHd4lmDFWFszgvUgbj8Dzbu6ox06wn1Qpm42ZoPD3fSBpR4RraGJGo0DnSdY0d;
            yield var4.m$$waF9qt7NPY2XwCkrR00b5JoG7yu637GMggxLjqPii4wTvenI2QrGEzZvuqdhyXuA2iWngp10sVDQWvAoD1KH4fkmu0zEfM6a8();
         }
         case 1 -> {
            RotationLockModule.MioContract1653 var5 = this.m$$TfTqtY64KYF9rhmBoBK0pcbUH5z0Re5yrgtOTT0F3TQVCKPUnoAtDVqkknhxsLbQQ9ZQstnDoESQMIZpKbVaMOZfvJVYZkaH6;
            yield var5.m$$waF9qt7NPY2XwCkrR00b5JoG7yu637GMggxLjqPii4wTvenI2QrGEzZvuqdhyXuA2iWngp10sVDQWvAoD1KH4fkmu0zEfM6a8();
         }
         default -> throw new MatchException(null, null);
      };
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00e9\u00de\u009b2\u000f`\u0085G\u0093\u0018\u0089Mz\u00e1\u00ac\u00b2\u00b1\u00c3\u001c\u00d4",
         "K\u0017G\u00c5z\u00e1K\u00ccQ\u001d",
         "r\\K\u0090\u0091\u00e2\n\u00d8",
         "J\u00d6%9*\u0003\u00d0J\u00d4\u0085<Y",
         "-\u00d1L\u00dd"
      };
      e = var0;
      String[] var1 = new String[5];
      f = var1;
      long[] var2 = new long[]{
         4261154075286509869L,
         1216226723950657922L,
         -9205778308322316056L,
         2912441308458855490L,
         -8123334473913985286L,
         -5452711230103617932L,
         3999241629664274995L,
         5649757907547570548L,
         6518709384641619719L,
         -3071604744651962926L,
         -4492649621843161054L,
         1348911287168850897L,
         -2710403918173738194L,
         -1561108231493113397L,
         -6525789360484166313L,
         4441624637473308454L,
         -3721855994712169224L,
         3654758666208813726L,
         -2536059273954451589L,
         2765146959549738463L,
         1602794864367062004L,
         -7944230861150655686L,
         -1247314199517108513L,
         -1051679951596970910L,
         5686128513302266297L,
         6228828871661493617L,
         -3194065658280978417L,
         6214563736011491096L,
         -6782526315633846685L,
         2341835301690094049L,
         -4858976682984647368L,
         91001255426281571L,
         -3776818852745431332L,
         -6970223854105634403L,
         3558024880654062020L,
         -8258000603414185645L,
         5195996063108939119L,
         6687393346777216737L,
         -3683643429570937528L,
         2767917140807254975L,
         -6247942711713509005L,
         -5879367530596457110L,
         -2353666224355104396L,
         -408341195267108872L,
         1812777410231669551L,
         -6577927128659881415L
      };
      g = var2;
      Integer[] var3 = new Integer[46];
      h = var3;
      long[] var4 = new long[]{4437499638994996131L, 3913020567967528252L, 6562281946610825173L};
      i = var4;
      Long[] var5 = new Long[3];
      j = var5;
      Object[] var6 = new Object[]{
         "\u0004\u001eQq\u001e\t\u000f\u0011@>}\u0004\u001a\u0017",
         float.class,
         int.class,
         "\u0014##?[\u001f\u001f,2p7\u001c\u0011.0?\u001b",
         boolean.class,
         ":95\u0010kw16$_\u0003w?97",
         "0\u000bLl7q>\u0002\u000bd0js\u0003F%nI\u00134\u0016[m\u007f\u0018\u0004[vm'o\\\nj\u0012d7\u001e6O\bqn+*F\u0016n/\t\u0011O-w$#.b7S\u0007\u001e\tt\u0004pe\u0006Rrjv\u0019\u0002PP?K):$5\u001fu\u0012\r\u0006q\u0018,\u0007=:D\u0006N\u00146[G\u0017U\u0012VTf/f0\u0001\u0005H:",
         "g2f[K#l=w\u0014*-g6sN",
         "Hv\u0000\t( Hv\u0017U$/R=\u0017K$:ULC\u0013s",
         "\u0016\u0015\u0013r[c\u0016\u0015\u0004.Wl\f^\u00040Wy\u000b/Uh\u0005",
         double.class,
         "\u000fA:\u000ea8\u0001H}\u0006f#LI0G~=%N[,i (\u0016u\u0019^;Vr\u007f\u0017r\r5^bVp6\u0013uNUG\u0015\nPG\n\u007f'#}C\u000bF\u0007Th{0P5\u0018l&,m\"0wp[9\u001e%|R!j\u001c\u0013kd\u000f} /q!*@<!\u001c~\u00011;\u0016b$\rn\u0002\n\u0014&[_s\u000f\u00000\u001b=\u0006*\u0010XP`9\u0007]-\u0012m\u0006\u0005pf\t_\u0018\u001b@^-C )gD)A07],3A\u0019*`d\t9\u000e.\u0014FTY.0M`&R6P}e.[n(p'[dg\u000bI`W~%\u000f\u0016&'d\u0018\u0000pmZf\u00166q%\t{2V`S\u0010",
         "4Q|J|r4Qk\u0016p}.\u001ak\bph)k;Q\")",
         "{az1TNuh=9SU8ipxUcO1\f\u0010[Yne\u0002?uOog>m{t\u007fG3.VwE4\u0001dJ\u0017Lb\u000e\u0017Y\u0014lr10Turj%+_mb]7&^\u0015Xl\u0013h\u000bgQKm\u0014LXC`\u001a\u0017DIl`\u0013,Qw&Sl3YRGW\u001d\t\u007f\u0010FAb?T",
         void.class,
         "tWm\u0015L\u000fz^*\u001dK\u00147_g\\S\n^X\f7D\u0017S\u0000\"\u0002s\f-d(\f_:NH5M]\u0001hc\u0019Nj\"qF\u0010\u0011R\u0010Xk\u0014\u0010k0/~,+}\u0002czq7@\u0015Ka'@\u0014)^j\u0005:G+h}3\u0014P\u0017Tgv1m\u000bZ\n)\u001a\u001c\fmts\u0016C5q\u0002q@r",
         "\u001cs?@\u0012E\u0012zxH\u0015^_{5\t:zB'Sk\u0013H#._hKI\u001fAhE\u0015\u0019\u0004/ea,I=zs\u007f\u001fFD~Z\u001b\u0001d\u001fzuUO~2ys_N\u001c:yiI\u0015A9[_\u007f\u0015_I#`J1\u001f\u0012]&}N\u001a\u0000E&g8ZIW~l)Y)b|n\u001e\u001eFz){#",
         "j\"oV^Kd+(^YP)*e\u001fn\u0012^~\u0002|\u0001\u0012e\u0013py\u0001\u0017a*\u000b^ZIO\u00141W}nL&.S\u000e|k  \u000f}i76\u000btUHw5*meoj\u001d1OXuN\u00135sUEq\r\u0010iMGv0\u0004h^td\u0013\tia\u0014ms\u0002n\u0002\u0017r\u0004rAOf2s\u0004Av",
         "\u001f\u0018M^;x\u001f\u0018Z\u00027w\u0005SZ\u001c7b\u0002\"\bFc&",
         "&B\"rR5(KezU.eJ(;vo1aDH\u000b\b\u001ch{y\u007f\u0016%\u00125vt\u001d\u0004\u0013NFC\u000f\b\u0010b{ti3\u0012|x_=rJHWv\u001e#DNnkh\u0003I\u007fnA<.r8w\f\u0010\tP[yS\u0000xFC-o\u0019~Dm\\~7\u0006RH\\uc!IDsM\u0013\u001aoZt~",
         "oq",
         "\u001fB.6\u0001|\u0001J4y`y\u0001J79Ne",
         ":O9P{\u000b$G#\u001f\u0016\u0011=^.C4\n?\\",
         "1\u0003PVIT/\u000bJ\u0019\u0001T5\u0001R^\bOu$SY\u0004U2\rH",
         "t\\6-Y)jT,b;5mI",
         "\n\u0004+<'&\u0014\f1sz'\u0012\u0000<0'\u0000\u0014\u00178<d",
         "\u0015J\u000f,\t\u001c\u0015J\u0018p\u0005\u0013\u000f\u0001\u0018n\u0005\u0006\bpM1\\",
         "\u0010\u00103J\u0002\u0013\u0019\u001e0\u0003A\u001d\u0006\u000b6\b\u0006\u001e]8?\t\n,\u0001\u00108\r\u0003\u0019",
         "db\u0018\u000fm8om\t@\u0010 |j\u0000\t",
         "l[P]d#rSJ\u0012,#hYRU%8(jTY.?e[RY",
         "Y\u0016;ZbBY\u0016,\u0006nMC],\u0018nXD,x@=",
         "\u0016E1?'D\u0018Lv7 _UM;v\u000bh\fez>\u0005\u001d4MZa\"l\u0014DN4\u0000\u0013Mg{97z\t\u0017h&{E\u0019Sw\u0004\u0007n5Fy\u0015\fd9\u0017j8\fd#dx8/x\bAK\u0015\u000f|>Wvj\u0003b*Bt\u0013\u0004\u001cIGw\u0004xr\u000fpU>)MOu(\u001f\u0002N/\u0019Z\u001f\u000f",
         long.class,
         "M2$Pu(M23\fy'Wy3\u0012y2P\baL!v",
         "QZn:G\u001aQZyfK\u0015K\u0011yxK\u0000L`.$\u001fC",
         "\u00116",
         "&g\u0016l#\u0001-h\u0007#_\u0018\"h\u0001oa\b",
         "\u001bNTfbd\u0015G\u0013ne\u007fXF^/[_<\u001a\u0014h<q<D\bi9F\u0003Q\trzz\u0014GH=2F1~>B^Z$l>BCID\u0019KARZEHB3]h\u0002J#f}O\u001f~MO:83M\f?B?OE\u00182}25\u001e?{OQB\u001f?R^^\u000fa)9B_@}\u0002|Y",
         "i&ms\\]g/*{[F*.g:CXC)\fQTENq\"dc^0\u0015(jOhS95+MSu\u0012\u0019(zpl7\u0010wBBE\u001a\u0014v{b2\u000f,MmP~\u000bqQPGV\u0010'&\u0004{C\u001b\u0005\\Wyu\f3r@EI\u0016vW}YG{)|\f^p\u0005spSglsq&b\u0016iggJ}kg\u0019vpa\\m+(\u007f][q\u0005\u001aOXvv\u0017%*PG6\u0007\u0000OAvj3\"nBsG$\u000eo\u0006[p6\u0019.@\u0003s \u0019'b_I\u0000\u001aT\u0005apt6wbPa\f\u0010gdjU\u0011.PVY^0\u000eqdFW%5m\u0002\u0005J\u0001*S",
         "'$a`n\u001e)-&hi\u0005d,k)q\u001b\r+\u0000Bf\u0006\u0000s.wQ\u001d~\u0017$y}+\u001d;98\u007f\u0010;\u0010\u0015;H3\"5\u001cdp\u0001\u000b\u0018\u0018eI!|\r ^_\u00130\t}Bb\u0004\u0018\u0012+568\r\u0019\tOe:;\u000e?ar\u0006\u0007\u0014zDO\u001a\ty%o>\u001d>\u0007\u007fca$\"q}5PU'eklO\u0002y\u0014\u001adA00\u00028xmI\u0007(8Y_\u0003\t6\u0019yk\u001d%x\nGV\u0003\u0007.y408'\u0014 gHB\u0019\u0011\u001axkF\u0013-:e}6:twA5\u0006\u000b5<\u007fO2\ru\u001c}p7:'-`m7\u0000\r\u0004IS\u001b\fx;]?\u001a0\u0018\u001d5",
         "gL.K>Fq^dM\u0001Cn[\u007fCmq9\u0016\"\u001c=&9Zx_`\u001ao]xO\u0001",
         "ohH0h~.:R\"\u0011}\u007f&T)Vi5fX\u001dC[nWf**%\u00113E6tgjp\u0004=OWcoY\u0013,]-0j\u0017SR\u0001Ft\n)\\\u0002T\u007fq\u007f\"-3\u0004$Hv>5\u000f'C~:2yv^_4rK\u0001(J\nri4zU\u001e7z `z3nH<Qc\u0016M\nMs\u007fjo\u000e4)z*64tn|hjX$sy0\n]put<:X$p(S",
         "i!U\u000fU\rk!V\b)\u0013zuF.R:'\u0016O\u001bC\u0017\u0011#S sH.?\u001b\u0005P\u00163\u001eM?j0l)g\u0001E\u001f\u0015){]K\t\u0006ij R\u0007\u0012\u0012D'N\u0012,!h_\u0010-\b)[\u000bm\u0016:(J=M6\u0012\u0003\u0013[x\r\u001d$p8F\f:&O\u0010x\t;gJ\u000bbK()gb\u0013\u000b1\"J^E\f12+",
         "\u001bL\u0019{*-\u0018M\u0005fC%\u0010R\u001ca/\u0017D\u001eG9}@\u001a\u0014C~3p\u001eQ\u001cyC",
         "\u0017%\u0017qw\\_ \u0018qK_J \b|'m\u001ebT z:\u001ef\u0019a$\u0003L&\u000eiK\u0003\u001d-\u0012trQ]:\u001a\u001br\u0000V&\u0007\" @A.h\"qK]3Qp1\\U\\",
         "U\u001c<\u00041\u001b\u0001Fd\u0006K\b\b\u0004\u0015\u000b7\u00122\u001f\u0011\u000e,\u0000\u0012xf\u0015/R\u000e\u00146\b*\nnAe\u001b1\u0006W\u0013%\f9i",
         "\rf\nU*3\u000ff\tRV-\u001e2D]\r7\u007fu&t,-\u0002%\u0018S80M_7e\u0019\u0006Lu/g$\u0017he\u0019c28_{\b{f'L[$V,'\u0003a6_.:\n&Ibmy_p6R/&@\\/i3qTN+Z\u0017't_)^\u0014\u0011vB7@\u00133\nG8j-8\u007f'H8orCd\u001b\u0001=2Tlt",
         "oj\u001dN?U2}\r\tG|Ob,a&Edy@jz\u0017uZ\"txwR}\u0019K\"\u00166Z\u001aB6\u0016RZGP\u000euzD-\r8wBW\u0014[:JI$\u0017\f\tCE}2J\u000bTRu l\u001fUTJLz\u0003KK%\u001fJ5@7Y\u001am\u0017he#,k\u0007EA]\r\t\u0007^kV=0\"@lg\u0010N8R4`}\t8J0z\u0011Y%Oh\u001a",
         "e\"vwJ\u000e83tl8V62j`Tdbv1>8\f`>r>E\\)$i\u0007\u0007\b+63zWA1-\n8\u0003C#wwhJY8N4kDC)sizFX[",
         "\u0010C\u000e5\u0000._J\u000b;i9@ZU7\u0005\u000b\u0016\u0018\tmU\\\u0014\u001cD*\u0006eF\\S\"i",
         "\u001f>>5U\u0012P7;;<\u0005O'e7P7\u0019`8o\u0005`\u001c7y N]A&{;<",
         "5\u0019}\u000fcAiGj\u001bY\u00174\u0010t18\u0003.\n\u0018\u0011f\u0003<J(E\"\u0010-v",
         "s\u000b,M0de\u0019fK\u000faz\u001c}EcS([$\u0012>\u0004)\faR}9t\u001dcI\u000f",
         ".<dxuDon~j\fM\u007f\"Flh_\u007f^%<jZ,`ykhR\u0012",
         "}M}5|Ck_73CFtZ,=/t&\u001dwfCBg@>58\u001ckB<Z",
         ")-$4g;f$!:\u000e,y4\u007f6b\u001e*q#h3I-rn+ap\u007f2y#\u000ep.9e>7\"n.mQ",
         "\u00007\rH\u000b\u0010]&\u000fSyHS'\u0011_\u0015z\u0007cK\u0002y\u0013R'\u0001JDNC%\u001a8F\u0016N#HE\u0016_T8q",
         "iPU\u0015\u000f)c\u00144\u000e\u000154\u00014M\\9(\u0002\r\u001f\u001c. m\r\u000b\u0002s2\u0001]\u0016\u0007+R",
         "\u000e\u0005K#v%\u001e\u0004L8\u0015xNK\u0015bnS[<L*i%XWEg|G\u0018\t\\\u0003~c)\"o!v$\u0002<I\u0000sp>\u0003O7KL8\u001dK#gf\u001e\u001ang\\}R\u0006G\u001fg^[6v\u0002eS\u0007\u0005w\u001dL#\u001b#G6Ev)^\u0014>jx.XvkJ@+*\u0015+)Y\u000e\t\u0017[,b\u0006\\L7|\u007f\u0003\u0004,2(y\u000e\b\u001c7||Rg",
         "YM~-$\\\r\u0017&/^@\u0006Nt?\u0000G\u0006TpCg\u0014\u0013Srz5T\u0004[\u001d",
         "Q}\u001f6g7R|\u0003+\u000e?Zc\u001a,b\r\u000e/A{7ZP%E3~jT`\u001a4\u000ec\rn\u0000$71My\bK",
         "64\u0014\u0003P-wf\u000e\u0011).&z4>x Xk\u000e\"O*j5\u0001\u001eH6D\u00071\u001be1V8T\u0013TqF\u001d1\u0002e-r?\u0010\u0001`\u0000e\u0013\u0011EH7w\u0004P\u0003\u00104a\u0004Y!L\u000eA\u0007*Fr75+\t!C&M\r\u0019'y\u0012P3.\u0015J\u0019q\u0013\u000f'U\u0010d(\u0013A\u0016\r@7-~K,33R\u0007\u0011)sjh\u0007\u00129f;\u0011\u0007\u00177sVT\u001cU6s0\u0015NO$\n",
         ") \u0006itNw<[s\nP%8Yjfbqt\u0005045'?Snr\b-|X2\n",
         "))\u00038z6w%\u0001:\u0015+!2\bJw*q2_3-/1ke",
         "\u000eZ_aV?SMO&.\"\u0011Obbq\u0002\u0017\u0016gUr\u001d)CXR@\u0018;WQfr\b6v^C\\\u001d\u0003meGm\u001cSeZ.B''@FAL$UM\u0004^q\u001bRm\u0000Us'\u000e\u0012TY@\u00141F\u0003G\u0013? TAm\u0017x$A{RJ\u000b\u0010W`mB.+qqRT>\u0011NM\u001f\u0013}\fR\u0001!O*\u000eZ?v\u0013 \u0006E\u000fsG%Z*",
         "\u000f@b\u001f!$\u0006M\"F\u0011,J\u0011V\u001aQ\u0006WE(Di\u001b:Bg\rZ\u000f\n|!A*/8]\\\u0010H\n\\\u0000g5~\u0015)Gw\u0016S*\u0017d\u007f\u0010O\u0014\u0005sB&|2'lC>T\u000fW^(\u0015Iy'a)$hsZq%\u0012Ou\u0000xI#c\u000e\tAa,nq<xw@p\u000b\u0001gh|xt\u0002QwL} \u0007\r\u0018",
         "\u0000\r\\+i\u000fH\bS+U\f]\bC&9>\tI\u0018|ki\tNR;:P[\u000eE3UP\n\u0005Y.l\u0002J\u0012QAlSA\u000eLx>\u0013V\u0006#",
         "\fo<\u0016\u001fS\u0013gbZqVZ/{\r?\u0002\u000f\u007f;\")bLS{/\u0012I,;<\u000eLq\u0011L;\u0015\f\rM<K!\u001e\\\u0006Gf\u001d)R\u0017?{8\u000f^\u0010B>=\u000b|;qV\u001a\fJ\u001acu4\fzLb[\u0002\u001eKO;\u007f:=j)}M\u0003=\n5C8\n\u0012V\u000b;v)\u001fvHj4dNK\bnx\u001fLK\u000bi\u0004",
         "7*cuAAktta{\u00176!zh\u0001y4~~4\u001cH3:l{{\u00198 v?CEf7b\u0005",
         "W}0>5kU}39IuD)\u0016\u000f\u000b)\u000enq!\u000bw\u0012ot\u00164b\u0013t7*#tR;\u007f\u0016\u0006M$D\u0013\n\u0013_$D\u000e\u0019s*QG\u001f\nr{X5\u001085y9`0\u001f(MWIwh\u0004~\u00169\u000foxv\u000240b\u0002-%}\u0002\u0001u,%T\u0013\u000e8R3?\u000f\u000fwN\u0018z\u0014Sp*\u0019\u007f!j\"j\u000ewN",
         "PQm\u001d{\u0019Y\\-DK\u0011\u0015\u0000g\u0006r&D}+D\u000fO~Q}8\u0013\u001d\b\u0017o\u0004\u00079]vO\u000e\u0016\u0010A~F<\u0013\u0012E]w\u001a:\u000bBVQ\u0007 \u0010gJk\u000e\u00137TpP\f/>\u007f`{,\u0007\u000fz~,\u0010\u000f\u000fZ\u0017+\u0005(;cWj\u0002\f$@Ux&qN\u0006Vp@\f\u0019S\u0013e~r\u000b]\u0017w\u0012\"\u0016XO\u0017A3\nTPlC3\tS,",
         "=\u0013@)\u0017\\?\u0013C.kB.GS\r;u_\u0013@-Vx|1a\u000b!frP[\u0019,Ml:X.Ww?6]t\u0011F\u007f\u0019}\u0005S\u001fH\u0006E\r/MX(P\u0014,dE\u0010A%\u0000\u001e[\u000f\u0006\u0006,gn\u0019\u000e>-\\h\u0007\\*VuR\u0004Q{7~})s\t\b\u00188'b?SW|\u0000\\DQZe\u0010_x\u0007]e\u0000>",
         "5\"C[`dcd\u0005\u0007\nh>!\u0012Qni_3F_fko6\u0012Z:\u0004",
         "@d*8[e\u000160*\"fP*,4E\u007f0^\u00137`[\u0006[\u0010\u001b\u0018>%\\),|r%j)\u0004}l\u0016j\n\u0007\\?\u0010L7\fhS\u0007fm\u0014Zh\u0013H9!^}>f3<\u001fy:zk~_9\u0000^l\u001aZN\u0004}l\nfx\u0016z3(LI8o\u000b\u007fgRA9;>Om\rK\u0004EZlF=4|\u0018}C<V,\u001fg\u0010if)KbL\u0006",
         "Q4BI{jP<\f\u0000\u0016oL)N r4+4X>Fm\u00199]\u0010]i\u0004I\u000e<\\F\u0010_L\u0014,w\"gVBkw:_\u0002\u0002.vXin8tU\u0005k\u0002DQj!xJ5\u007fN?;I\u0017|V8E}FYJ\u0002U~ Y;?i\u0003\u001aNt\u0000:z\u0018}22|pF|a\r;Ty/0\u0011\u007f\\@}p\u0006w3",
         "T\u0006\u0001\u00023\nW\u0007\u001d\u001fZ\u0002_\u0018\u0004\u001860\t\\UBbg\u000b^\u0015\u00055^Y\u001e\u0002\rZY^\u0018\u0014\rg\u0004O\u001a\u000f\u007f",
         "]WgX\u0007`\t\u0013tI;7I%yJVP\u000eQ{I\u0005nR\u0006yA;m\n\u000ee\u000f\u00051]\fm1",
         "vPv_\u000fRoSt]>\u000b1D{>p2q\u0004]_Q1T\b]U\u000e,X1I8|'z\rt\u001cZ\u001fr!$-A6%\u0018J;Y-z2(\u0015\u0007\u0014gV^\u000ed\u0011^\u0003o\u0019XTy7j\u001a\u0007\fO9,\u0005\u0007\u001fW\u0010_/|U}\u0013[\u001f~%@\u0010Y8a--SL_U\u0013'%]dRW\u007f\u0001}\u0005\u0003R S\u0014^C\tf\t(\bD\tvh",
         "K6> o^\u000f0)#\fKH=!$eH2h?&7L^8\"#o,",
         "++w>>[;*p%]\u0006ke|;\u0012.\b\u0016,/\u0014\u001e\ty]\u0002#S\u000bq@%2Y\r\tb~\u001f<~/l\u0017f-w8V>'&\u001a\u000bbw`$\u0016\u0018O<m\u0018\u0003\u0000o\u0017= ;t{(\u0006R; ]9\u0001\b\u0006\u000br\u001f\u0004<\u0000\tZ$\u0019\r\u0001\nr>!&.\bU\u001d;\\vpwF;\u0001\"4y+8\u0000>)\u0010\u007f\"\u0007|)|/?\u0002$Iw=!Z*-z4e\u0019G",
         "m\u001cFr\u0002t1BQf8)l\u0015#lR6|\u001eZf\u0004<4sM=B%1C\u0019yQ4\r",
         "e]Q\nzssO\u001b\fEvlJ\u0000\u0002)D<\u0006XXE)|Q\u001b\u0004y\u007f{Q\u000be",
         "\u0001\f uIH\u0011\r'n*\u0015AB\u001bM{\u001b?S!QL\u0011\r\r.mK\r#?\u001ehf\n1\u0000{`WJ!%\u001eqf\u0016\u0015\u0007?rc;\u0002+>6K\f\u0010<\u007fp\u0013\u000f\u0006<vRO5&?\u00055q\fR\u0013&R@\u001d*56Tz)7\u000b\u0001fI\"\u0016+ TV+\u0003\u0010<2\u00156'\u000f\u0002\rM\u000b\u0011W*i@\u0002U\u0014G4U\u0014V\u000e+dH\u0011\u000en}pM\u000b\fR+wM\u001bm\u0007ziF\u001f]\u0002.l\u001ap",
         "HJ5<eP\t\u0018/.\u001cSX\u0004\u0002\u001byL\u0018\u00198\u001fV]%C\u0018\u000ecY0j70~X\u001fy#?uDOH\n\r[|>Y,\u0006c\u007f\u001aC8+zJ\u0006Nq WX*Hs\u000ewX,y#\u001e-\u000f1Wu{nU?kx/Z\f>A-0gh\u0016Y\u0018\u001dPM+j\ry[NIs\nA%I\u0010\u0013)-uT\u0015KI{aQ\u000fIu-fQ\u001f(",
         "8\u001a\u0006|'xrA\f\"\\jeC\u0005)5f\\M\u000591\u00008Y\u0006?=<n^\u0006/\\",
         "x[)c8\u0007z[*dD\u0019k\u000f(m$<\u000bj\u001cu\u0015#wQ\u001d3x\u0012\u0001\u0013&i?$>|\u0015W\u0001\u0018vC\u0010Q|\r#_9u)8&b=v  .d3d\u0006\u00055r\u0010\\{ \u001f`\u000f2\u0002\u00199g+k;\u001e+Rnw<\u001a|r\u000bS$\u001a\u0004Y\u0011a8\u001a\u001cO\u0013g>#\rY%\u000e~\u0001 X62(\u0006 HW",
         "\u0002^\\\t\fQC\fF\u001buR\u0012\u0010PI,w\u0002x\u001b\u0014\u0013ZO\rY\u0019,XbFB+2FR~f7\ntudb5\u001ajO\fx53wrDBM$s\u0006f\u001f-\u0004m_@m&\u001c\roEe/Dub\u0007\u0010\u0010MV[@\u001c\n\u000fR\u0004\u0006l\u00102]bM\u0011\u0012<kc\u0005B\u000f\u0018\u000brs[t\u0016\fF\rGE\u0011HTB M\nS\u0005\\L\u001d\u0017V]<II\u0011[Q\fL\u001d\u0014\u0007>",
         "&8$-U\u0011,n.e8\u0003/7&5B\t.=^3X\u000f33;;\u0001W9R06B\u0019%+:`HQH",
         "\u000eg%_cjAn Q\n}^~~]fO\b<\"\u00074\u0018\n8o@e!XxxH\nq\u000efrU:tZc.:",
         "\u001b\u0013\u0014~m\u0003\u0011P\u001f\"\u0015E\b\u0012\u0013tp>\u0014\u0007\u001bm/\u0006HY\fy\u0015",
         ">\u0014a[!Fq\u001ddUHQn\r:Y$c=Hf\u0007t4:K+D'\rh\u000b<LH\r9\u0000 Qq_y\u0017(>",
         "aBN\u001aD\u00175\u0006]\u000bxBf\u00054\u001c\u0018@t\u001cQ\u0014A\u0018~}ZL\u0002N3M\u000e\b\u0011_\u000f",
         "-4\u000f\u0014jh$9OMZ`he\f\t\u0015j\u0007\u0013.\u00168F+,IK%O\u000b5I*4};q\u001a\u001b\u001aE\"v\u001c\f1g\u0007q-\u001b!]\u0005#\u0004\u001b :)\u0003\u0010;\u0003`+-I\u0016+:!%\u001bI`f\u001a#8\u001a\u001cb(p\f%5>\u0014&3+6|5x'O\u0007G\u0006\u000eH.(N%;.wcz r\u0015\u001b3g%*uI6y4;H\u0014'{/I",
         "\u0013\u000bfP\n\r\\\u0002c^c\u001aC\u0012=R\u000f(\u0015Pa\b\\\u007f\u0017T,O\fFE\u0014;Gc\u0016\u0013\n1ZS\u0013G\u000fm5"
      };
      m = var6;
      String[] var7 = new String[94];
      var7[1] = "java/lang/Float";
      var7[2] = "java/lang/Integer";
      var7[4] = "java/lang/Boolean";
      var7[10] = "java/lang/Double";
      var7[14] = "java/lang/Void";
      var7[32] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "RotationLock";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Locks your rotation.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "None";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "YawValue";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "PitchValue";
   }

   interface MioContract1653 {
      RotationLockModule.MioType1655 m$$waF9qt7NPY2XwCkrR00b5JoG7yu637GMggxLjqPii4wTvenI2QrGEzZvuqdhyXuA2iWngp10sVDQWvAoD1KH4fkmu0zEfM6a8();
   }

   public enum MioEnum1652 implements MioContract1193 {
      PLAIN("Plain"),
      TARGET("Target");

      private final String m$$TeGveTxvExH3c3xLaHZxavkpX7f9oDYgWNw55YGPTfPxW4teWAhia6nf8DiwhruRq4Zq8LQqERwQNAH56vDzVgDtARafUNECg;

      MioEnum1652(String var3) {
         this.m$$TeGveTxvExH3c3xLaHZxavkpX7f9oDYgWNw55YGPTfPxW4teWAhia6nf8DiwhruRq4Zq8LQqERwQNAH56vDzVgDtARafUNECg = var3;
      }

      @Override
      public String getName() {
         return this.m$$TeGveTxvExH3c3xLaHZxavkpX7f9oDYgWNw55YGPTfPxW4teWAhia6nf8DiwhruRq4Zq8LQqERwQNAH56vDzVgDtARafUNECg;
      }

      // $VF: synthetic method
      private static RotationLockModule.MioEnum1652[] m$$wngRDRn5GP5UUra14KDj1ezcFSLtz14DTZKPgDMrS5rIoGz8f0Ke4YhcCuseVVnRIleVHRwjYi7LMP2ac5RkIb4x04eQxmcbv() {
         return new RotationLockModule.MioEnum1652[]{PLAIN, TARGET};
      }
   }

   class MioType1651 implements RotationLockModule.MioContract1653 {
      @Override
      public RotationLockModule.MioType1655 m$$waF9qt7NPY2XwCkrR00b5JoG7yu637GMggxLjqPii4wTvenI2QrGEzZvuqdhyXuA2iWngp10sVDQWvAoD1KH4fkmu0zEfM6a8() {
         int var4 = -331045981;
         RotationLockModule var3 = RotationLockModule.this;
         Vec3d var1 = var3.m$$qvGgKRSijKgm44wBGt4Ufpw0gdHHn7ascjK0PdsPIbydr7eBmDQmgl4iy7mdf62kVbEeNod1qZg3XgNTdqy9Z0UJJO5QzCizS(var4);
         if (var1 == null) {
            return new RotationLockModule.MioType1655();
         } else {
            ClientPlayerEntity var6 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            RotationLockModule var5 = RotationLockModule.this;
            Vec3d var10000 = var5.m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH((Entity)var6);
            Vec3d var8 = var1;
            Vec3d var7 = var10000;
            float[] var2 = MioType0626.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var7, var8);
            int var9 = -2002170807;
            if (MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var9)) {
               float[] var11 = var2;
               RotationLockModule.MioType1651 var10 = this;
               return var10.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var11);
            } else {
               return new RotationLockModule.MioType1655(var2[0], var2[1]);
            }
         }
      }

      private RotationLockModule.MioType1655 m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(float[] var1) {
         float var2 = var1[0];
         float var3 = var1[1];
         RotationLockModule.MioType1651 var7 = this;
         float var4 = var7.m$$2zsHWVG2pAlc68PPNJFlUipcbFPeqsfgKiKXhLbbQpG5OCMDPasBmEKkZ9M9pBVFA4gBRM0EebkXAqefCWt8KrU6mPz3VX0Ae();
         float var10 = var3;
         float var9 = var2;
         RotationLockModule.MioType1651 var8 = this;
         Optional var5 = var8.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var9, var10);
         Optional var11 = var5;
         if (var11.isPresent()) {
            Optional var12 = var5;
            Float var13 = (Float)var12.get();
            return new RotationLockModule.MioType1655(var2, var13);
         } else {
            float var17 = var3;
            float var16 = var2;
            float var15 = var4;
            RotationLockModule.MioType1651 var14 = this;
            float var6 = var14.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var15, var16, var17);
            return new RotationLockModule.MioType1655(var6, var3);
         }
      }

      private float m$$2zsHWVG2pAlc68PPNJFlUipcbFPeqsfgKiKXhLbbQpG5OCMDPasBmEKkZ9M9pBVFA4gBRM0EebkXAqefCWt8KrU6mPz3VX0Ae() {
         int var3 = 26918978;
         ClientPlayerEntity var2 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var1 = MioType1663.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC((Entity)var2, var3);
         Vec3d var4 = var1;
         double var10000 = var4.horizontalLength();
         long var5 = 4587366580439587226L;
         float var14;
         if (var10000 < 0.05) {
            ClientPlayerEntity var7 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var14 = ((Entity)var7).getYaw();
         } else {
            var10000 = -var1.x;
            double var10 = var1.z;
            double var8 = var10000;
            double var12 = Math.atan2(var8, var10);
            var14 = (float)Math.toDegrees(var12);
         }

         return var14;
      }

      private Optional m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(float var1, float var2) {
         float var7 = var2;
         float var6 = var1;
         RotationLockModule.MioType1651 var5 = this;
         if (var5.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var6, var7)) {
            float var8 = var2;
            Float var9 = var8;
            return Optional.of(var9);
         }

         int var10 = 1097859072;
         float var3 = 15.0F;

         while (true) {
            int var11 = 1117126656;
            if (!(var3 <= 75.0F)) {
               return Optional.empty();
            }

            float var10000 = var2 + var3;
            int var12 = 1119092736;
            float var14 = 90.0F;
            float var13 = var10000;
            float var4 = Math.min(var13, var14);
            float var17 = var4;
            float var16 = var1;
            RotationLockModule.MioType1651 var15 = this;
            if (var15.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var16, var17)) {
               float var18 = var4;
               Float var19 = var18;
               return Optional.of(var19);
            }

            int var20 = 1097859072;
            var3 += 15.0F;
         }
      }

      private float m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(float var1, float var2, float var3) {
         int var9 = 1112014848;
         float var4 = 50.0F;
         float var10 = var2 - var1;
         float var10000 = MathHelper.wrapDegrees(var10);
         float var13 = var4;
         float var12 = -50.0F;
         float var11 = var10000;
         float var5 = MathHelper.clamp(var11, var12, var13);
         float var14 = var1 + var5;
         float var6 = MathHelper.wrapDegrees(var14);
         float var17 = var3;
         float var16 = var6;
         RotationLockModule.MioType1651 var15 = this;
         if (var15.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var16, var17)) {
            return var6;
         }

         int var18 = 1084227584;

         for (float var7 = 5.0F; var7 <= var4; var7 += 5.0F) {
            if (var5 + var7 <= var4) {
               float var19 = var1 + var5 + var7;
               float var8 = MathHelper.wrapDegrees(var19);
               float var22 = var3;
               float var21 = var8;
               RotationLockModule.MioType1651 var20 = this;
               if (var20.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var21, var22)) {
                  return var8;
               }
            }

            if (var5 - var7 >= -50.0F) {
               float var23 = var1 - var5 - var7;
               float var28 = MathHelper.wrapDegrees(var23);
               float var26 = var3;
               float var25 = var28;
               RotationLockModule.MioType1651 var24 = this;
               if (var24.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var25, var26)) {
                  return var28;
               }
            }

            int var27 = 1084227584;
         }

         return var1;
      }

      private boolean m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(float var1, float var2) {
         ClientPlayerEntity var4 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var3 = ((Entity)var4).getEyePos();
         float var6 = var1;
         float var5 = var2;
         Vec3d var10002 = Vec3d.fromPolar(var5, var6);
         long var7 = 4618441417868443648L;
         double var10 = 6.0;
         Vec3d var9 = var10002;
         Vec3d var13 = var9.multiply(var10);
         Vec3d var12 = var3;
         Vec3d var15 = var12.add(var13);
         Vec3d var14 = var3;
         return MioType1312.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14, var15);
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   class MioType1654 implements RotationLockModule.MioContract1653 {
      @Override
      public RotationLockModule.MioType1655 m$$waF9qt7NPY2XwCkrR00b5JoG7yu637GMggxLjqPii4wTvenI2QrGEzZvuqdhyXuA2iWngp10sVDQWvAoD1KH4fkmu0zEfM6a8() {
         RotationLockModule var10002 = RotationLockModule.this;
         ClientPlayerEntity var1 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var10003 = ((Entity)var1).getYaw();
         int var4 = -1770266582;
         float var3 = var10003;
         RotationLockModule var2 = var10002;
         float var11 = var2.m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH(var3, var4);
         int var6 = 1156201318;
         RotationLockModule var5 = RotationLockModule.this;
         var10003 = var5.m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi(var6);
         MioType0042 var7 = RotationLockModule.this.m$$2oKGggoHv9mrMG5u6kEPg9yh3ew57pLmr8xi02tjEBmUNQl2adUhfxSzieV6FUrzwtNVvzpM1P7YhOzua2gUGciCdYjM4vvJS;
         Boolean var8 = (Boolean)var7.getValue();
         boolean var10004 = var8;
         MioType0042 var9 = RotationLockModule.this.m$$W0d8yoorqIfv58LvyvaUa2lgOieVYVD24Gl8EPLeZnWv8x8WGEXbWeIVi1KCckjjJAdB0PyTNxnInUxt67a6bmU1ZjymWTtEu;
         Boolean var10 = (Boolean)var9.getValue();
         return new RotationLockModule.MioType1655(var11, var10003, var10004, var10);
      }
   }

   record MioType1655(float a, float b, boolean c, boolean d) {
      public MioType1655(float var1, float var2) {
         this(var1, var2, true, true);
      }

      public MioType1655() {
         this(0.0F, 0.0F, false, false);
      }

      public float m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14() {
         if (!this.c) {
            ClientPlayerEntity var1 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            return ((Entity)var1).getYaw();
         } else {
            return this.a;
         }
      }

      public float m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR() {
         if (!this.d) {
            ClientPlayerEntity var1 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            return ((Entity)var1).getPitch();
         } else {
            return this.b;
         }
      }

      public boolean m$$eAXZUpva5WvRWGBIx3mUObfYnb4X5Uk8riuzKI00BesALbRKfXOKOswic1Ql0JOHdz8rNsbdjf5ZXgg7TQwJEEk72DTs0xvcj() {
         return this.c || this.d;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
