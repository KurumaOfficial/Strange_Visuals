package me.mioclient;

import java.util.Iterator;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.RangedWeaponItem;
import net.minecraft.item.TridentItem;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AntiAimModule extends Module {
   private MioType0042 m$$oaUYdZoJxpBXAeJaGdgKa8IK1OLYnbSx4OH6yEWmsbrClVtB00mnaFTRFl4ygGzOTXySDOrpGaqRx9zHBrwaMSZfKBFmH3mZM;
   private MioType0042 m$$fAiLq4aGVcoTbXPDFrwk1lVjPVJdQmuB8wf6p6bbg8s9pyPLNIu07uxDprjmzIdEIt3BFIaUbz5NDbG46E3wmVYlsf8nrz7e3;
   private MioType0042 m$$e9Nop7ma6MNAz4W2Jb5p0hKkxKQCAaFKw1rrblSXYRcAnMGmTl5SFVt6UL8RDdnmvlqcbd0fxDdLa7U6U6VoQZxpc3YhoT6i1;
   private MioType0042 m$$aDwP3VraejD8cYOEziqUX6wPX307vh9Ky8OlkC5vCHpBYSCUm199wdLEzzUJ3HapNSQDo74KGUrIGhAe1J48DAiKmGdAUvlCw;
   private MioType0042 m$$lpKVLcJT4TaCTGFBSGQpmSy6wZVqx2yJi4YHiMtk1UcESemze4B9bdkEhENevEjNRwwosogtnRz4dx791mv3BmezkY56BwXW8;
   private MioType0042 m$$iIZ6qGB5yAFovSdPztTyN1JP7AiVB9FOde5ezwGKlY6ENoh5SYFAasmO7IWkiFLGI1cJoEKkSCJI3BoDoKxQnYQsiOk1m4Fxx;
   private MioType0042 m$$CHpPv74NvVbgoL6g1HruK8f2aOI0ntEK39zBALr6bCqJuwuE3iuW5wTWSbm4iJqxhcJ4URrp5wIPDcyhZJAFI6gWvj92X3eUk;
   private MioType0042 m$$uAQr8pwbrVvPekSR7264ti2hYws4Kre55iAQEHe8NxsbSI2IjucZBXjIjj4hBezi4nxnOZOEDqbdHZqyDL7UKIPpNPsOlrltL;
   private MioType0042 m$$NA21Ugs7qoqbuhdEYBqCclbphw6YOyY62KWIDgHDgqGk7iJJDDHtYeeG3WZPfsZZYQzw20eWJ3GB1GT6g5feCysPCZYcuL6Cx;
   private MioType0042 m$$aBqHIBPpkaJzQerhV0kVAqfKFnbEIkwGAHGHcyH7J5uWWwwDA7191jSqv0xtDnXz6QTcUCK9X27Pr9AxXMPN2nAS83QnznqCU;
   private MioType0042 m$$ob1CIbFBNwgTA6WUTPZkC3aup2bOC3fVN7dJSg1v5AJfngnTRtXTLhhwJcZJHCOdSxlh37aN6rIBLAjr7bytSXsGFmtjshwsi;
   private MioType0042 m$$hAyHRUqqwEsSEmAX0pspXJs64JUlbF8v6iRgasI8ZKaS4sFYXCEMstZUe0Nh741sYWqHDGnvSR6PqCCDWRHa4rNyi7uat9lR5;
   public MioType0042 m$$TQMWZ9L194ke4w6JUXdxDZFNwuQ3gbR3QK8SbrqQZW2tuHBXD2XZ4c2CQqA4IPeWRXXuc4GEAHYYEUvpAN1sLvgp4gfpM1uD3;
   private MioType0042 m$$tPiix0JIKsEx3ALd8UPUk6Gimcg5Z4vKpvMAWDoyPzAirDQuZNJ5TUCYHq0Q5HojkQ3p1XEcUM6AMyrlTjYGI9qvmULcK85QY;
   private boolean m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX;
   private float m$$8RORgQWbDMBSYCyOhFulQES3Js62of8KuOla99wsUC3c3GxOZGQJna7sMJpkSv1qYuR3E0sU6k8FF4LxUSHjbg7SEJkoMan7p;
   private int m$$ETRYSHjpHWZ0aqhoLGvAoDxL46gDC1abVZrwvn7Qj9SJ9wjWqWC2UH3dgINJ94B2R4DLSbqGNPTEaw6ZJy4RlafVKA3nsB2OF;
   private static int protectionSeed = 934624477;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AntiAimModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      AntiAimModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$aDwP3VraejD8cYOEziqUX6wPX307vh9Ky8OlkC5vCHpBYSCUm199wdLEzzUJ3HapNSQDo74KGUrIGhAe1J48DAiKmGdAUvlCw;
      String var10001 = recoveredText$2();
      int var4 = 1473752668;
      String var3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var3, var4);
      var10000 = this.m$$ob1CIbFBNwgTA6WUTPZkC3aup2bOC3fVN7dJSg1v5AJfngnTRtXTLhhwJcZJHCOdSxlh37aN6rIBLAjr7bytSXsGFmtjshwsi;
      var10001 = recoveredText$3();
      int var7 = 1473752668;
      String var6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var6, var7);
      var10000 = this.m$$lpKVLcJT4TaCTGFBSGQpmSy6wZVqx2yJi4YHiMtk1UcESemze4B9bdkEhENevEjNRwwosogtnRz4dx791mv3BmezkY56BwXW8;
      var10001 = recoveredText$4();
      int var10 = 1473752668;
      String var9 = var10001;
      MioType0042 var8 = var10000;
      var8.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var9, var10);
      var10000 = this.m$$hAyHRUqqwEsSEmAX0pspXJs64JUlbF8v6iRgasI8ZKaS4sFYXCEMstZUe0Nh741sYWqHDGnvSR6PqCCDWRHa4rNyi7uat9lR5;
      var10001 = recoveredText$5();
      int var13 = 1473752668;
      String var12 = var10001;
      MioType0042 var11 = var10000;
      var11.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var12, var13);
      var10000 = this.m$$fAiLq4aGVcoTbXPDFrwk1lVjPVJdQmuB8wf6p6bbg8s9pyPLNIu07uxDprjmzIdEIt3BFIaUbz5NDbG46E3wmVYlsf8nrz7e3;
      var10001 = recoveredText$6();
      int var16 = 1473752668;
      String var15 = var10001;
      MioType0042 var14 = var10000;
      var14.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var15, var16);
      var10000 = this.m$$aBqHIBPpkaJzQerhV0kVAqfKFnbEIkwGAHGHcyH7J5uWWwwDA7191jSqv0xtDnXz6QTcUCK9X27Pr9AxXMPN2nAS83QnznqCU;
      var10001 = recoveredText$7();
      int var19 = 1473752668;
      String var18 = var10001;
      MioType0042 var17 = var10000;
      var17.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var18, var19);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType0516 var1) {
      this.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX = false;
      int var7 = -1508255561;
      MioType0626 var6 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
      if (var6.m$$XK9f9BdtH4CmzWSxTSkhOIbDJ88vvKlHLCKcXuINVUUe9lREvqAx4GYzxAhjuGOtBKkhsCIWqIaigXvs81MeZsYRSvRoG2a0i(var7) == null) {
         if (this.m$$ETRYSHjpHWZ0aqhoLGvAoDxL46gDC1abVZrwvn7Qj9SJ9wjWqWC2UH3dgINJ94B2R4DLSbqGNPTEaw6ZJy4RlafVKA3nsB2OF > 0) {
            this.m$$ETRYSHjpHWZ0aqhoLGvAoDxL46gDC1abVZrwvn7Qj9SJ9wjWqWC2UH3dgINJ94B2R4DLSbqGNPTEaw6ZJy4RlafVKA3nsB2OF--;
         } else {
            MioType0516 var8 = var1;
            float var2 = var8.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu();
            MioType0516 var9 = var1;
            float var3 = var9.m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi();
            MioType0042 var10 = this.m$$oaUYdZoJxpBXAeJaGdgKa8IK1OLYnbSx4OH6yEWmsbrClVtB00mnaFTRFl4ygGzOTXySDOrpGaqRx9zHBrwaMSZfKBFmH3mZM;
            Boolean var11 = (Boolean)var10.getValue();
            if (var11) {
               MioType0042 var12 = this.m$$fAiLq4aGVcoTbXPDFrwk1lVjPVJdQmuB8wf6p6bbg8s9pyPLNIu07uxDprjmzIdEIt3BFIaUbz5NDbG46E3wmVYlsf8nrz7e3;
               AntiAimModule.MioEnum1342 var10000 = (AntiAimModule.MioEnum1342)var12.getValue();
               ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               float var16 = ((Entity)var13).getYaw();
               AntiAimModule var15 = this;
               AntiAimModule.MioEnum1342 var14 = var10000;
               var2 = var14.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var15, var16);
               int var18 = -354312882;
               AntiAimModule var17 = this;
               var17.m$$NoSk12IrsyugncbqZs0YMZ97FB73OehiMGoxQYbPAaMQcn3Qv7XNXmQeRShc82vpZLATNmMyAqqCjusuNfaZOBdmdobjWJ7hK(var18);
            }

            MioType0042 var19 = this.m$$NA21Ugs7qoqbuhdEYBqCclbphw6YOyY62KWIDgHDgqGk7iJJDDHtYeeG3WZPfsZZYQzw20eWJ3GB1GT6g5feCysPCZYcuL6Cx;
            Boolean var20 = (Boolean)var19.getValue();
            if (var20) {
               MioType0042 var21 = this.m$$aBqHIBPpkaJzQerhV0kVAqfKFnbEIkwGAHGHcyH7J5uWWwwDA7191jSqv0xtDnXz6QTcUCK9X27Pr9AxXMPN2nAS83QnznqCU;
               AntiAimModule.MioEnum1338 var45 = (AntiAimModule.MioEnum1338)var21.getValue();
               ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               float var25 = ((Entity)var22).getPitch();
               AntiAimModule var24 = this;
               AntiAimModule.MioEnum1338 var23 = var45;
               var3 = var23.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25);
               int var27 = -354312882;
               AntiAimModule var26 = this;
               var26.m$$NoSk12IrsyugncbqZs0YMZ97FB73OehiMGoxQYbPAaMQcn3Qv7XNXmQeRShc82vpZLATNmMyAqqCjusuNfaZOBdmdobjWJ7hK(var27);
            }

            MioType0042 var28 = this.m$$TQMWZ9L194ke4w6JUXdxDZFNwuQ3gbR3QK8SbrqQZW2tuHBXD2XZ4c2CQqA4IPeWRXXuc4GEAHYYEUvpAN1sLvgp4gfpM1uD3;
            Boolean var29 = (Boolean)var28.getValue();
            if (var29) {
               int var31 = -1211868471;
               AntiAimModule var30 = this;
               EndermanEntity var4 = var30.m$$dRD8wcgrntou5zb4XKeTZoZUmne7aNqQSvDB6iKjHmHyW3uvpPvJTXX3PinTqrcWn6vRkTVap9uL0Xlz8TvfrRXl0rg0PtqIB(var31);
               if (var4 != null) {
                  MioType0042 var32 = this.m$$tPiix0JIKsEx3ALd8UPUk6Gimcg5Z4vKpvMAWDoyPzAirDQuZNJ5TUCYHq0Q5HojkQ3p1XEcUM6AMyrlTjYGI9qvmULcK85QY;
                  if (var32.getValue() == AntiAimModule.MioEnum1337.AVOID) {
                     var3 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
                     int var34 = -354312882;
                     AntiAimModule var33 = this;
                     var33.m$$NoSk12IrsyugncbqZs0YMZ97FB73OehiMGoxQYbPAaMQcn3Qv7XNXmQeRShc82vpZLATNmMyAqqCjusuNfaZOBdmdobjWJ7hK(var34);
                  }

                  MioType0042 var35 = this.m$$tPiix0JIKsEx3ALd8UPUk6Gimcg5Z4vKpvMAWDoyPzAirDQuZNJ5TUCYHq0Q5HojkQ3p1XEcUM6AMyrlTjYGI9qvmULcK85QY;
                  if (var35.getValue() == AntiAimModule.MioEnum1337.STARE) {
                     EndermanEntity var36 = var4;
                     Vec3d var46 = ((Entity)var36).getEyePos();
                     int var38 = 628622988;
                     Vec3d var37 = var46;
                     float[] var5 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                        var37, var38
                     );
                     var2 = var5[0];
                     var3 = var5[1];
                     int var40 = -354312882;
                     AntiAimModule var39 = this;
                     var39.m$$NoSk12IrsyugncbqZs0YMZ97FB73OehiMGoxQYbPAaMQcn3Qv7XNXmQeRShc82vpZLATNmMyAqqCjusuNfaZOBdmdobjWJ7hK(var40);
                  }
               }
            }

            if (this.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX) {
               float[] var10001 = new float[]{var2, var3};
               boolean var44 = true;
               short var43 = -999;
               float[] var42 = var10001;
               MioType0626 var41 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
               var41.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var42, var43, var44);
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var5 = ((LivingEntity)var4).getMainHandStack();
      Item var2 = var5.getItem();
      boolean var3 = var2 instanceof RangedWeaponItem || var2 instanceof TridentItem;
      if (var3) {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (var6.isUsingItem()) {
            this.m$$ETRYSHjpHWZ0aqhoLGvAoDxL46gDC1abVZrwvn7Qj9SJ9wjWqWC2UH3dgINJ94B2R4DLSbqGNPTEaw6ZJy4RlafVKA3nsB2OF = 2;
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractItemC2SPacket var2
         )
       {
         PlayerInteractItemC2SPacket var5 = var2;
         Hand var10001 = var5.getHand();
         int var8 = -1829687290;
         Hand var7 = var10001;
         AntiAimModule var6 = this;
         var6.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var7, var8);
      }

      MioType1552.MioType1555 var9 = var1;
      if (var9.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractBlockC2SPacket var14
         )
       {
         PlayerInteractBlockC2SPacket var10 = var14;
         Hand var16 = var10.getHand();
         int var13 = -1829687290;
         Hand var12 = var16;
         AntiAimModule var11 = this;
         var11.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var12, var13);
      }
   }

   private EndermanEntity m$$dRD8wcgrntou5zb4XKeTZoZUmne7aNqQSvDB6iKjHmHyW3uvpPvJTXX3PinTqrcWn6vRkTVap9uL0Xlz8TvfrRXl0rg0PtqIB(int var1) {
      ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var6 = var5.getEntities();
      Iterator var2 = var6.iterator();

      while (true) {
         Iterator var7 = var2;
         if (!var7.hasNext()) {
            return null;
         }

         Iterator var8 = var2;
         Entity var3 = (Entity)var8.next();
         if (var3 instanceof EndermanEntity var4) {
            EndermanEntity var9 = var4;
            if (!var9.isAngry()) {
               EndermanEntity var10 = var4;
               if (((LivingEntity)var10).isAlive()) {
                  MioType0042 var11 = this.m$$tPiix0JIKsEx3ALd8UPUk6Gimcg5Z4vKpvMAWDoyPzAirDQuZNJ5TUCYHq0Q5HojkQ3p1XEcUM6AMyrlTjYGI9qvmULcK85QY;
                  if (var11.getValue() == AntiAimModule.MioEnum1337.AVOID) {
                     EndermanEntity var13 = var4;
                     AntiAimModule var12 = this;
                     if (!var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13)) {
                        continue;
                     }
                  }

                  MioType0042 var14 = this.m$$tPiix0JIKsEx3ALd8UPUk6Gimcg5Z4vKpvMAWDoyPzAirDQuZNJ5TUCYHq0Q5HojkQ3p1XEcUM6AMyrlTjYGI9qvmULcK85QY;
                  if (var14.getValue() == AntiAimModule.MioEnum1337.STARE) {
                     EndermanEntity var15 = var4;
                     Vec3d var10000 = ((Entity)var15).getEyePos();
                     ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     Vec3d var18 = ((Entity)var16).getEyePos();
                     Vec3d var17 = var10000;
                     double var23 = var17.distanceTo(var18);
                     long var19 = 4631952216750555136L;
                     if (var23 > 48.0) {
                        continue;
                     }
                  }

                  int var22 = (-234067555 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
                  Entity var21 = var3;
                  if (MioType0744.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var21, var22)) {
                     return var4;
                  }
               }
            }
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(EndermanEntity var1) {
      int var8 = 1065353216;
      float var10 = 1.0F;
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var11 = ((Entity)var9).getRotationVec(var10);
      Vec3d var2 = var11.normalize();
      EndermanEntity var12 = var1;
      double var10002 = ((Entity)var12).getX();
      ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var10002 -= ((Entity)var13).getX();
      EndermanEntity var14 = var1;
      double var10003 = ((Entity)var14).getEyeY();
      ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var10003 -= ((Entity)var15).getEyeY();
      EndermanEntity var16 = var1;
      double var10004 = ((Entity)var16).getZ();
      ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var3 = new Vec3d(var10002, var10003, var10004 - ((Entity)var17).getZ());
      Vec3d var18 = var3;
      double var4 = var18.length();
      Vec3d var19 = var3;
      var3 = var19.normalize();
      Vec3d var21 = var3;
      Vec3d var20 = var2;
      double var6 = var20.dotProduct(var21);
      long var22 = 4607182418800017408L;
      long var24 = 4582862980812216730L;
      return var6 > 1.0 - 0.025 / var4;
   }

   private void m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(Hand var1, int var2) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null) {
         Hand var6 = var1;
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var3 = ((LivingEntity)var5).getStackInHand(var6);
         ItemStack var7 = var3;
         if (!var7.isEmpty()) {
            ItemStack var8 = var3;
            Item var4 = var8.getItem();
            if (!(var4 instanceof BlockItem)) {
               Item var9 = var4;
               if (!MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9)) {
                  return;
               }
            }

            this.m$$ETRYSHjpHWZ0aqhoLGvAoDxL46gDC1abVZrwvn7Qj9SJ9wjWqWC2UH3dgINJ94B2R4DLSbqGNPTEaw6ZJy4RlafVKA3nsB2OF = (16842752 + (var2 & 3) ^ 0)
                  - (var2 & 65536)
               ^ 16777216;
         }
      }
   }

   public boolean m$$ZjKXIAzzSO2YFsEbHep8hngfRqEXE4ReL77YfWlqJyLUb1IT98GcgOb7cU76m2LspQs4dJm5wkSwDV1jVSYAgosR8oPWHj79d(int var1) {
      return this.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX;
   }

   public void m$$9XzW64oKT2YZPwg84ss4Ru7Auc3pXw65ALmFzeXj760gTucnn2SvAs1TZ6g4WFf3WHAeMOKwZZYzIwSYgDn4sVKHlDiIzDLBH(int var1) {
      this.m$$ETRYSHjpHWZ0aqhoLGvAoDxL46gDC1abVZrwvn7Qj9SJ9wjWqWC2UH3dgINJ94B2R4DLSbqGNPTEaw6ZJy4RlafVKA3nsB2OF = (
            (-176435825 + var1 >>> 15 | -176435825 + var1 << 17) ^ var1 >>> 4
         )
         - protectionSeed;
   }

   private void m$$NoSk12IrsyugncbqZs0YMZ97FB73OehiMGoxQYbPAaMQcn3Qv7XNXmQeRShc82vpZLATNmMyAqqCjusuNfaZOBdmdobjWJ7hK(int var1) {
      this.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX = true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "U-\u00de\rN\u0085E\u0091@\u0092&uV",
         "\u0019\u00ac\r\u00b23\u0014l\u0002j",
         "uX\u00b3\u00c1\u00cd\u0015\u00bd",
         "\u00d1\u00d6bTh\u0013\u0010\f\u0007",
         "\u00b9\u00f6Cv\u00fd\u00ea3|\u0087'\u00f5",
         "\u00c7\u00a3\u00a0\u00fa0\u00c6\u0012\u00bel\u00f0\u001f",
         "\u00ca3\u0014\u00dcX\u00ff@\u00dc\u00f8`QGb\u000b\u00c2E\u00cd\u0082H\u00d3g;\u0083\u00d8)\u00d1\u00c1u\u00d9\u00d7\u001a<",
         "\u00ca\u00e6\\\u00dc}\u001bH"
      };
      e = var0;
      String[] var1 = new String[8];
      f = var1;
      long[] var2 = new long[]{
         -6888597182574109364L,
         4140289566350491101L,
         3761646161178007426L,
         8564017653707572198L,
         6414542412223375159L,
         706958047301588060L,
         6194284174400806703L,
         -8819071373669453766L,
         -7571550463783583467L,
         3976446107811046704L,
         -5950887398342198838L,
         7196332441348908557L,
         1841440205999793330L,
         1661262102047297785L,
         8292503524823969357L,
         -8654786732561402416L,
         7163016659433623742L,
         1626937166267948175L,
         9054899651570797999L,
         6980568226263048951L,
         4896354763226981912L,
         7184291630900599428L,
         6356127917116729175L,
         -5794448040248933492L,
         -8321832071514328158L,
         -4973839622054247276L,
         6163222269128759806L,
         8644562104029249623L,
         -4472829256816568700L,
         -8110152707565063833L,
         -4721343026569958970L,
         7758546747552823150L,
         -3698352857509489392L,
         3979304334234190046L,
         2105291426808768639L,
         -4853605184042638577L,
         -6643094871690227184L,
         7491863415189313243L,
         5376294424432977234L,
         -677579419555914015L,
         -8460713666155175766L,
         -3157951542672972873L,
         296248101076862075L,
         8379159823867383873L,
         -482701823579314934L,
         -4989900888300171584L,
         1677212190950258230L,
         5942449043519237451L,
         -3446427170013621769L,
         -3986376694849660683L,
         -3480685249050395003L,
         -8743223990184825037L,
         1772948714125882481L,
         -7497984762435481332L,
         6550312681198087026L,
         4890486876650033473L,
         645524798362898100L
      };
      g = var2;
      Integer[] var3 = new Integer[57];
      h = var3;
      long[] var4 = new long[]{
         8530450280306191175L,
         6444539509076753764L,
         1590926291283660508L,
         2289853182308141998L,
         8190158585874764792L,
         155871584273991726L,
         7632824303380696482L,
         309152553363344923L,
         4225475225893168406L,
         5356314219630752226L,
         8861685423572550812L,
         33711607110516209L,
         6057568952993655474L,
         5795376342549145210L
      };
      i = var4;
      Long[] var5 = new Long[14];
      j = var5;
      Object[] var6 = new Object[]{
         "4A-Zp)4A:\u0006|&.\n:\u0018|3){n@+",
         " :FRLM :Q\u000e@B:qQ\u0010@W=\u0000\u0003K\u0018\u001d",
         "WC9a+_WC.='PM\b.#'EJy|x\u007f\u0004",
         boolean.class,
         float.class,
         "H2c0\b0H2tl\u0004?Rytr\u0004*U\b%*V",
         double.class,
         ".i)F=F.i>\u001a1I4\">\u00041\\3Sl]f\u001f",
         "\u007f}CQJjtrR\u001e\"jz}A",
         int.class,
         ",d @FP'k1\u000f,S3g:D",
         long.class,
         "Y\u00154cM/W\u001cskJ4\u001a\u001d>*\u0014\u0017z*nT\u0017!q\u001a#y\u0017y\u0006Breh:^\u0000N@r/\u00075RIl0F\u0017i@W)M=VmM\rn\u0000q{~.\f\u0018*}\u0010(p\u001c(_E\u0015@$\\:e+{\u0013~~brn#BK|\u0010}(#Hm\u000b{H,iU8Y\u001f}G@",
         "Oc=\tqBDl,F\fZWk%\u000f",
         void.class,
         ";\r\u000eST\u001c5\u0004I[S\u0007x\u0005\u0004\u001ax0!-ERvE\u0019\u0005e\rQ49\fqXsK`/DUD\"$_WJ\b\u001d4\u001bHht6\u0018\u000eFy\u007f<\u0014_UT\u007f<\u000e,GT\\ %\tty|$\u0013\u001fI\u0006p:\u0007\nK\u007fwDd\u000fHh\u000b*\"8jRZ\u0015b=\u0017sq\u0016\u0002Qes|",
         "\\+rKAXW$c\u0004 V\\/g^",
         "3`7\u000fq\u0003=ip\u0007v\u0018ph=Fk\u0003\tdn\u0007{Tomo5N[0UM\u0016m-\u001c5}\u001bo fwj\u0014t\t7M(\u0012q_\u0012GN\u0000Q\u0002o<\u007fQ)&7vI#O\u0000\r|C\u0011h>0gT\u0005u\r\u00074*Z@[hK_S@]\u0007tL.b\u001e6Hl\u0016m8jg+\u0004 ",
         "T\feeB{T\fr9NtNGr'NaI6#~\u0016$",
         "1=^/~\u000f1=Isr\u0000+vImr\u0015,\u0007\u00189+S",
         "{Sdd\u0019}{Ss8\u0015ra\u0018s&\u0015gfi!xB,",
         "Q%\u0003\u0010\\\\_,D\u0018[G\u0012-\tYYAe*|)\\Wi$@7e{Iv]JZqQ\u000en-ejJ0W\b\u007fjT\u0016\\\u0017WZu$O\u000e\u0007Qhw}\u001e\u0004eY\u000fl\u001cq\u0003u5\u001b0\f]Y%t+OyT0\u001a\u000fLFdpt\u0017vw\b\u0017yOl[P&K\nEWh&\u001d)X",
         "\rm&#\u001dL\rm1\u007f\u0011C\u0017&1a\u0011V\u0010W`5H\u0013",
         "\u000b\u0016Lf-%\u0005\u001f\u000bn*>H\u001eF/+=\u001e\u0004Z;v\u0010\r;\u0011e\u0001:\u001e\u001f\u0014sp8\u0012K\u0001H\n\u0005\u001c2'B0\u000f\u0005\u001f\u0004r=($\u0011:<-{\u0005\u001c\ra'$\u0017C\u000fN\u0006{T\u001e#g\u0000$W\u0018$?\u000f+6\u001d\u0017x6=); I/\u0000\u0007&R\u007fv\u0002WJ\u0010n>\u001d\u001e\t\tG7",
         "`.va/\u000fn'1i(\u0014#&|(\u000fPe;\u001ea)\u0004=~lv\b&C\u0019\u0016g*6d\u001865v.=\"kB\r0B%\u0002N\u007f'D8\r:5$^!;~3-_\u0006+{.&>\u001a\u0013U*\bf=oT\u0000\u0007[)\u001c}4$\\\b!\\5*H.7<#%cz\rCt\u0011w\u00067T5",
         "/^EsF]!W\u0002{AFlVO:C@\u001bQ:JFV\u0017_\u0006T\u007fz7\r\u001b)@p/u(N\u007fk4K\u0011kek*m\u001atM[\u000b_\tm\u001dP\u0016\f;}\u001ed't*\u007fk\u0002\u000bN]S\u0016\\'^2HUx*K\\lVG\u001a\u000b2tlvvl?,vZ.]\ri_V\u0016][JB\u0016/\u001fOf\u001ac\n\u000f'-G\\'BRoJc%o\u0019tx};_!PdE\tx;TfU\u0017BSNf|\n\u007f\u001bt\u001ek\u000e\u000b9)~K\u0010R\u001f[uSpb\u001aS|\u000b\boX&C\u0002+V\u001f*Y@/\tYZC} o\u0012'As\u0016nZt\\Wv\u007f,m",
         "F\u0003,;*xM\f=tF{C\u000e?;j",
         "qz?'\u000f|\u007fsx/\bg2r5n+&fYY\u001dVAKPf,\"_r*(#)TS+S\u0013\u001eF_(\u007f.) d*a-\u0002t%rU\u0002+Wt|S;6!Tqb;\u001cuyJ%\"QY^hF,\u000eI/~^x2P)|p\t#~QjU\t(*vqY&\u0010ZMWG!#",
         "':\u0001BUy)3FJRbd2\u000b\u000b\u000e_|\u0018@\u001a\u007fR\u0013\u000bYwRe+\u000f\u0019iMY3+@jF$%m\u001eG\rF\u0004o{Jtr\u0010\u0017G\u0016\n}z6ch\u0005G\u0019/\u001e[\u000f`\f\u000e}zNp~\u000bCHL\\(8B\u0016^yxog_q\"zo]WdW\u00184LCi\u007f&kV\u001b[",
         " 3#\u007f\u0016-.:dw\u00116c;)6\u00130\u0014<\\F\u0016&\u00182`X/\n8`}%\u0010\u0000 \u0018NB/\u001b;&wg5\u001b%\u0000|x\u001d+\u00042oaM \u0019a]qN\u0014(\u0019Ls;r\u0004#;_F,(3TD\u0005\b%&:`\u00067\u0015fTx<\u0006y\u0001Y &*!0ke\u000f&\u00190=F\u0012f r)`\u0006-9\u0012]_\u0005\b\u001d$X\\)px\u0007_e\u001e\u00144\u0007ie6\u0015*4iF54y2O{>\u0000\u0015%e!&2.1Ku\u00136;\u001ce\u007f\u000ew?\u0018y'L7\u007f\"] (2\b&~ 8\u000e>4y\u007f\u001a$\u000f\u001alGM\u000f\u0014c:w\f'+/HH",
         "\u001f\t",
         "\u0006f",
         "Pzq\b>HNrkGYI_if\u001d\u007fO",
         "s\u001a&xA\u0018}\u0013apF\u00030\u0012,1yGD\u0013f@\u00112JKJLp\u0000]\nXLb${,x}yNt\u001dP|[\u0002r\u0018Zvk\u0010.\u0014~l\u001f _\u001cf$nA|9@SD\u0012S1qRO\u000fK\u001cbT[%T\tRTK\u001f}/bG@\u001a\u007f\u0006`da O(rcf\u0004'6PFg",
         "|b'4\u0015t|b0h\u0019{f)0v\u0019naXb(A*",
         "Z4\u0004\u0001E+Z4\u0013]I$@\u007f\u0013CI1G\u000eF\u001c\u0010",
         "fRoG9Um]~\b^MiAxD{\\",
         "/`z\u0005P^.b3aY\u000b0id\rk[|33a\u0007\rw5i\u0001X\u0018.{\u0003ZY^,k|\f__u\t",
         "S\u0013Yz56R\u0011\u0010\u001e<cL\u001aGr\u000e4\u000bA\u001a&Y2S\u0005I}duAD\u001e\u001e",
         "n\bXLN\u0013?\u0004D@<\nrJT\u0018{\u001e8\nX,n,c;f\u001b\u0007R\u001c_E\u0007Y\u0010g\u001c\u0004\fb n\u0003Y\"\u0001* \\j&~%\f*t;\u0004+\u000f8\u007f@RU _\u0004\u0015e\u00013Y\u000f\u0016n\t7^yGs(9\u001eK0\u0005=\u0007\u001ei\u0005W\"\u0013[z\u0011M\r>\u0002H\r|\u0014\u001b!\n|\r^bZTFS\b/\u00004BXW&^\b\u0002AR%f\u0005\u000eRRg\u0004[\u001dG\u0006^",
         "\u001aj^(\u001aK\u0019sRn!B\u0012gE\u0015KA\u0006qKpPY\u0001z9",
         "\u0017\u00135\u0004BtF\u00181^>gOU\u0004TB}uN\u0000QYoU)pQ\u0006~\u0011\u00150H\u0003})\u0012%\u000e\u0002lIM0WL\u0006",
         "\u0001\u0012Sj5\u0017\u0004\u0004M'S<,\u0016n\u00062\u0005\u0007\r\u0002\rnW\u0016.`\u0013l71\t[,6VU.X%\"V1.\u00057\u001a5\u00190oj,7!#V<.\n*PUk\u001d\u0003&\tp-\u001f\u00141\u0001b\u000b\u000b\u00157>\u000e\u001d\u0017\u000b(Q]-!\u0000T-X\n\u0003(\u0006Wn\f\u0013\u0005\")On\u0013\u001e\b\"\u007fWl\u001c\u001a\u0007Oo1\u001e\n\u0010?i7V\u0010V\u0003).S\u0013n",
         "*9j6\u0014&+;#R\u001ds50t>/%wl.nx%\"k/8\u0018z72aR",
         ",Y\\\\\u0003=oOQ\u001anb|IV\u0000\u0002P+\u000e\r^Q\u0007-VI\u000e\r:jD\bYn",
         "5AG\u0018W{0\u0003GH.yrPw\u000bp'7\u001cVN\u0017!1\u001b^\u0011a]$\u001f{\u0003|x\u0002>X?p\u007f\u0006\u0016X-\u001fd,\r[#t%f\u0002x\f\u001e&78P1wwfA\u0000\u001ciX\u0007?S7RE7&p\r\u001fD\u0015D[4T[=\u001fF\u0019HQ\u0006\u0016qIVR,\u0019`\u0017O%,-vsE{<\u0012\u0000C\u0010,<\u001b:",
         "#\u001b\t \u0017F0^S)lN'O\u0011y\u0010H!\"\u000em\u000b\u0012`M\rt\u0007T[",
         "\u000bB;Q>[\n@r57\u000e\u0014K%Y\u0005XS\u0016}\fRX\r\u0013\"W-\u000e\u000b\u0012{5",
         "\u0005mxr5x\u0015|:.\ngK+Z\u0000;lVMf?J>,bx\u001cQr;\\i#MC\rKHs:|\u0019Dn\u0003NI$lZ>KD9ZW.;f=Jt:Cr[H[1zK\u0007ew\fM~-Di#qI&Xs\u0002cc\bWt8:;\"jX8[X<yP$E8\u000e?kC4f_\u007f2\u007ft\u007fZ|\n!r?\u0007{u%do\u0003\u0007",
         "DLGAtvEN\u000e%}#[EYIOs\u0016\u0014\u000e%u.LBP\u0019)6@\u0019>_a5\u0016IB\u001c&,'",
         "Rm&7\u0000T\u0003a:;rG\u000f\u007f\u0014n\u0016U\u000f\u0003 b\u000bN\u0010f;z\fEb",
         "FC#\n\u000fGVRaV0X\b\u00051_wLBE=kb~\u0019t\u0003\\\u000b\u0000f\u0010 @UB\u001dSaKnr\u0014L<e\rxZ\u0013\u000farwve\u0011|\byuw\u001a\u0007^\u0007Z\u0010aRiSI\u0016jQb[M\u0011\u001c\u0000\u007fzCQ.w\to}Q\fB[pi\u0014\u001fVA_DM-JpFano;\u000bX\u001cI3D]^\u001d\u0010Q\u0005T\u0005\\\u0011mEM\u0000_)5Y\f\u0007\u001aE=RSC$",
         "be\r\u0001RN4c\fX0T4|U\u0006\\f`8\u000eZ0\r:\u007f\\\u0002\rJ(>\u000ba",
         "}t\fC$\u0017+r\r\u001aF\r+mTD*?\u007f)\u000e\u0019FS#)TA9\u0005%(\r#z\u000b9xW\u001e=\u0019x/4",
         "c~N&zp`.\u001d>\u0014$/i\u0010$I\u0001?\u001e\u00189I\u0013_|/:Wq:\u0001>\u001fE\u0019:\"H\u001cv\ns*M?t\u001c9\u0001\u00169S9M!L!P,Q\u0019K|e!}\u007f\u001b\u001e,\u0019s8 \u001aQ+a)L%i\u001aA\u0000J&%:A>\u0019x_\b<\u0017\u0017\u0000o\rY\u0005+ /\u0003G4\u0013E/*8y\u0018%p?a7r",
         "H\u0012HcfGY\u0003Jn\u0003L\u0004]IudUd)vvAqR,uZ9\u0014q+Lm]Xq\u001dLE\\FB\u001doF}\u0015D;RMIyS\u0011\bU{BG?\\`\u007fWj\u0011V}>Sn\r\u000e?~\u0013T)\t[{dP\n\tKGRB\rVimcl\u0018n>Fx\u0015N^\u007fnGY<a\u0004m\u0011\u0018AIzeLTO3?h\u0012\u0014\u001bS`}KZq\bo8\u0015B\u0011Wza[(",
         "U9'6$;\bs27\u0015\"\u001ce0=o6\f\u0007,<KwPy>:[\u001aV'\u0011\u001c%?p\u0017\"\u0015.=Z.s\u001aYxb\u0002\u0003\u0012d<m\u00122/h:S\u0004|7w\u0017O2\b)SwI =o( [\u0012.\u0014(\u0006\u0000\"-+%yi'\u001eg{%R\u0010.:/\r`4\u0015jg\rZ8qVrw\u0001;/n%8\ntLhq\u007fHqp(hzKIv.t'[&4(r60",
         "?G:!(\f|Q7gESoW0})a?\u001bh'E\fzJ0q*N|L!\u001a",
         "k\u0012z5=\u001ecO6;G\u0005)\u0006\u0016E\u0016\u000bW\u0017,Y!\u0001eI#e&\u001dK{\u0013`\u000b\u001aYDvh:ZIa\u0013y\u000b\u0006}C2z\u000e+jo3>&\u001cxxrx~\u001fnx{Z\"%N{\b=\u001c\u001c:W+Z-\rBq;\\\u00179_O\fn$2~o-\\;;kT1:x&OK\u000f\u0005z\fo\u0011'?9\u001abWJ??\u0001eA%}9\u0007t*",
         "\u0001j7!M3\u0000h~EDf\u001ec))v0\\?sx!0\t8r/Ao\u001ca<E",
         "^TP;XD]M\\}cKRRqk\u0013W;\u0013Og\u0003@TQIa\u0012+",
         "d\u001cl\u0002)za\nrOOev\u0005]B\u0010Ep\\Xu\u0013ZN\tgr!_\\\u001dnF\u0013OQ<ac=Zd'Zg\f[4/e\u000e#`@\nya-c2\u0007;~\u0010\\5'?u\u0012`iXky!SV\f<grxG\u001e~Mv?C\u000bDr+Lw\u001d_M#iL;Nr5yv\u0004r?%ft\u0006rZ>~s\r\u0000\u000e=m0YbP.xd`",
         "3>BgQO6aR|jM2'Ye\u0006\u007ffa\u0004>T(2;Re\u0004\u0014n#^>j",
         "i[7;F[<[h%wM1\\=\u0016\u0016U-f5\u0010\u0010T<^?\\H[$S\"d\u0015Y4DR`\u0014V?Yo'\u0006\u0017h:",
         "A'K5^-\u0017!Jl<7\u0017>\u00132P\u0005CzIk<i\u001fz\u00137C?\u0019{JU\u00001\u0005+\u0010hG#D|s",
         "\u0007\u001a;\u0018\u000eRD]\")\u0007C\u0001\u0003'E5\u0011L[q)[T\u0014[pD\u0006\u0014C\f@",
         "*\u000b\u007fE*W+\t6!#\u00025\u0002aM\u0011UrY<\u0018FS*\u001doB{\u00148\\8!",
         "ZE[Ng]R\u0018\u0017@\u001dF\u0018Q-\u0019F@\rG*\u0004fRI\u0012\r\u0015wZf\u0006S/Xq\u0005B%4\"\u0018s\u0010\u000b\u001fXlS\r2/w{}\u0014.'vE\u000f$\u0015AMed\u00182\u0013GxT\u0016[Dc[f9\"\"[Fq\f\"\u0007dhV\u0000\u0010\u0003[M]/,4qFX\u001a\u0001\u001cBa\u000b\u001d(~#G\f\u0005SBc^\t\u0006kOoM\tD\t\u0011|X]}",
         "c$$[#i9\"*YGa,7\u0016t\u0016oR&,h!e`x#T&yNJ\u0013Q\u000b~\\uvY:>LP\u0013H\u000bbxr2K\u000eOo^3\u000f&x}IrI~{kI{k\"AKJ\b\f\u001cx?f+k-iG@;m\u0017]Z~\f_$V{^-m;_ne1\u000bxBJz\u000f4)<0+0J!a|%J\u000f,?<q*P9fr\u001bq_|8j{.J%v\u0000",
         "qE\u0010yney\u0018\\w\u0014~3QL\u0013X+`\u0016O3rgx\u0000\u001d;~'O>M\u0015F|M E/y$v;Y\u0010OeS7\u001e(Wy_\u0018`8K b\u0003X\u0011jYC-prLzy!Y3\u007fDyC^\u0013wGA\u0014Xxi_'-D;$Ga\u0013Z\u0013D\u007f'\u0007OqLgf<jI*\u007f'\u0005\u0018ujf\"\u0006 txq$\u0010\u001a7n|b}",
         "E=k\t\u001dlFm8\u0011s8\t*:8,\u001dZe2\u001a/6Ji\u000f\n6%\\v:\u0013M\u001d\u0018H\u0018\u0014\feu{\f)N1kD\u00196\u001d\u0000b<8Q3\u0007\u007fmi\u0001\f>x?*\u0012)\u0018K^\u000f,7\u0000XT/Z\u0017 TM4\u0018<lt|1-7\u0000]}f1H2ZT'&\u0011\f\\l*jH6\u001e:=\n\u0017#GtW",
         "\u001bd9pWMX# A^\\\u001d}%-l\u000eP#zA\u0001I\u0000}).CO\u0006lB",
         " o<Kf cy1\r\u000b\u007fp\u007f6\u0017gM'8mJ2\u001a!`)\u0019h'frhN\u000b",
         "X@B\u0015C9\u000eFCL!#\u000eY\u001a\u0012M\u0011Z\u001d@D!}\u0006\u001d\u001a\u0017^+\u0000\u001cCu",
         "{UG?>+kD\u0005c\u000145\u0013iNP:K\u0002SRg0y\\\\n`,WnlkM+EQ\tc|kUtlrM7aVMqH\u001avzL5`-dm\rs8.rm\u0004Qd\u0014Rnw6Z-&BTQk<^dDWQ\bCZseb\u0003bzRW}\nwAN1>\u0017S^p\u000ee3%\u0005\u000bbm8zA50eia\u0007\tp|lb?\u000fv`1rPMpf \u0019\u000eG`<h{PTuhQ",
         "4?\u0004$*dw)\tbG;d/\u000ex+\t3hU%\u007f^50\u0011v$cr\"P!G",
         "kJ4[y]{@*\u0019\u0018TmC*KqXTM*[u>0\\/FsQrZ)W\u0018",
         "b~OgO\u001ac|\u0006\u0003FO}wQot\u001c9+\t\u0003Y[z&Z\u007f\u001a\u001cc\u0017",
         "v?\u0016\n^)}yJA!t|?NWMF(s\u0017\t\u001b\u0011izL\u0000Zxz?\u0016\t!",
         "9wdB[\u0006zai\u00046Yign\u001eZk? 3F\u000f<?~6\u0019TCix7@6",
         "sCyjBSrA0\u000eK\u0006lJgbyQ+\u001191.WsUim\u0013\u0010a\u0014>\u000e",
         "\"'`>l1a1mx\u0001nr7jbm\\ s05\u00011g*jnnsa,{\u0005",
         "TK\u0010|uV\\\u0016\\r\u000fM\u0016_p<WAw=`\r0LT\u0017z7MEV\n\u00112Jn|/P*MF\u007f\u0010C\rj\u0015_0Fu0\u0017~5lsU\u0019uBe\u0015UngNP!V\u0011y._#C\u0014`\u000fb\u0013CYZ+^\f6B`,\u0019\u0007LSq\u0015\u001e3fXZ\u0010K>ha|\u0011ZLbHQ\u0014Np>P]O rk\u0010BK\u001c2r\u0015As\u0011>a\u0015\u0003\u0011O-tA:",
         "MZ8\u0013\u001fW]\u001fz\u001e%\u000bN_g\u000bI9\u001a\u0019:Q\u001cnNCl\u000bKR\u0012[`P%",
         "R8]6\\\u0001P5\u0002.'\u001c\u0011yg\u0010v\u0012oh]\fA\u0018]6R0F\u0004s\u0004b5k\u0003a;\u0007=ZCq\u001eb,k\u001fE<C/n2R\u0010BkF\u0005@\u0007\u0003-\u001e\u0006V\u0007\n\u000fB<v\u0004yh|\u0005\u0002(Z\u000fM\u0014z\u000eJ\tw g0};D+F\u0010\\\t[\"S+@o\u0018?w4~P\u001e\u0003Tm\u000b=CC\u0003:;j_\u0018]>T(Y\u001eLU",
         "\u0003 gFi\f\u0002\".\"`Y\u001c)yNR\nYp#\"?L\u0001)uM}J\u00078\u001e"
      };
      m = var6;
      String[] var7 = new String[86];
      var7[3] = "java/lang/Boolean";
      var7[4] = "java/lang/Float";
      var7[6] = "java/lang/Double";
      var7[9] = "java/lang/Integer";
      var7[11] = "java/lang/Long";
      var7[14] = "java/lang/Void";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AntiAim";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Sets your rotations server-side.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "StaticYaw";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "StaticPitch";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "RelativeYaw";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "RelativePitch";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "YawMode";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "PitchMode";
   }

   public enum MioEnum1337 implements MioContract1193 {
      AVOID("Avoid"),
      STARE("Stare");

      private final String m$$StCmF45EP3Ze8tVWBO3T5EtIkHTAbiVPWxyRuKWlX1Uu19QNi6XE1XzK6PeDMP6I2YXVMNpRXDAMRd6Q796m6dBDkaYpOBXot;

      MioEnum1337(String var3) {
         this.m$$StCmF45EP3Ze8tVWBO3T5EtIkHTAbiVPWxyRuKWlX1Uu19QNi6XE1XzK6PeDMP6I2YXVMNpRXDAMRd6Q796m6dBDkaYpOBXot = var3;
      }

      @Override
      public String getName() {
         return this.m$$StCmF45EP3Ze8tVWBO3T5EtIkHTAbiVPWxyRuKWlX1Uu19QNi6XE1XzK6PeDMP6I2YXVMNpRXDAMRd6Q796m6dBDkaYpOBXot;
      }

      // $VF: synthetic method
      private static AntiAimModule.MioEnum1337[] m$$oQ5diYOuCdl837pT8dDCD08mywrt52psIzz0MmiFpAh5hGDwB18P0s6haLYtyASKPk7iHdw9fgWb5eymmocquNI0mojSyDtgr() {
         return new AntiAimModule.MioEnum1337[]{AVOID, STARE};
      }
   }

   private enum MioEnum1338 implements MioContract1193 {
      STATIC("Static") {
         @Override
         public float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(AntiAimModule var1, float var2) {
            MioType0042 var3 = var1.m$$ob1CIbFBNwgTA6WUTPZkC3aup2bOC3fVN7dJSg1v5AJfngnTRtXTLhhwJcZJHCOdSxlh37aN6rIBLAjr7bytSXsGFmtjshwsi;
            Float var4 = (Float)var3.getValue();
            return var4;
         }
      },
      RELATIVE("Relative") {
         @Override
         public float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(AntiAimModule var1, float var2) {
            MioType0042 var3 = var1.m$$hAyHRUqqwEsSEmAX0pspXJs64JUlbF8v6iRgasI8ZKaS4sFYXCEMstZUe0Nh741sYWqHDGnvSR6PqCCDWRHa4rNyi7uat9lR5;
            Float var4 = (Float)var3.getValue();
            float var10000 = var4 + var2;
            float var10001 = -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
            float var7 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
            float var6 = var10001;
            float var5 = var10000;
            return MathHelper.clamp(var5, var6, var7);
         }
      },
      RANDOM("Random") {
         @Override
         public float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(AntiAimModule var1, float var2) {
            return (float)(
               Math.random() * 180.0 - MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl
            );
         }
      };

      private final String m$$0P3Ps7UNv1NLh15hJNpvwyODh6TBc63gDgW1zRmFGcYjuaYpN4GRR3OUACb0RbVsWvLAImWFyx5eCl96Y3caJpV0g2Fh7Y5Ku;

      MioEnum1338(String var3) {
         this.m$$0P3Ps7UNv1NLh15hJNpvwyODh6TBc63gDgW1zRmFGcYjuaYpN4GRR3OUACb0RbVsWvLAImWFyx5eCl96Y3caJpV0g2Fh7Y5Ku = var3;
      }

      @Override
      public String getName() {
         return this.m$$0P3Ps7UNv1NLh15hJNpvwyODh6TBc63gDgW1zRmFGcYjuaYpN4GRR3OUACb0RbVsWvLAImWFyx5eCl96Y3caJpV0g2Fh7Y5Ku;
      }

      public abstract float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(AntiAimModule var1, float var2);

      // $VF: synthetic method
      private static AntiAimModule.MioEnum1338[] m$$ENsiuELihVQp3jw3nbX6ayAysuK7pm7fbWBr6hgTx2gCkCPa4mDOf5YAxXvhCijItT1alGnsfvEKIk9DurFXrdcPbeCKQOtAp() {
         return new AntiAimModule.MioEnum1338[]{STATIC, RELATIVE, RANDOM};
      }
   }

   private enum MioEnum1342 implements MioContract1193 {
      JITTER("Jitter") {
         @Override
         public float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(AntiAimModule var1, float var2) {
            double var10000 = Math.random();
            MioType0042 var5 = var1.m$$CHpPv74NvVbgoL6g1HruK8f2aOI0ntEK39zBALr6bCqJuwuE3iuW5wTWSbm4iJqxhcJ4URrp5wIPDcyhZJAFI6gWvj92X3eUk;
            Float var6 = (Float)var5.getValue();
            var10000 = var10000 * var6.floatValue() * 2.0;
            MioType0042 var7 = var1.m$$CHpPv74NvVbgoL6g1HruK8f2aOI0ntEK39zBALr6bCqJuwuE3iuW5wTWSbm4iJqxhcJ4URrp5wIPDcyhZJAFI6gWvj92X3eUk;
            Float var8 = (Float)var7.getValue();
            var10000 -= var8.floatValue();
            MioType0042 var9 = var1.m$$uAQr8pwbrVvPekSR7264ti2hYws4Kre55iAQEHe8NxsbSI2IjucZBXjIjj4hBezi4nxnOZOEDqbdHZqyDL7UKIPpNPsOlrltL;
            Float var10 = (Float)var9.getValue();
            double var3 = var10000 + var10.floatValue();
            double var11 = var3;
            return (float)MathHelper.wrapDegrees(var11);
         }
      },
      SPIN("Spin") {
         @Override
         public float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(AntiAimModule var1, float var2) {
            float var10001 = var1.m$$8RORgQWbDMBSYCyOhFulQES3Js62of8KuOla99wsUC3c3GxOZGQJna7sMJpkSv1qYuR3E0sU6k8FF4LxUSHjbg7SEJkoMan7p;
            MioType0042 var3 = var1.m$$e9Nop7ma6MNAz4W2Jb5p0hKkxKQCAaFKw1rrblSXYRcAnMGmTl5SFVt6UL8RDdnmvlqcbd0fxDdLa7U6U6VoQZxpc3YhoT6i1;
            Float var4 = (Float)var3.getValue();
            var1.m$$8RORgQWbDMBSYCyOhFulQES3Js62of8KuOla99wsUC3c3GxOZGQJna7sMJpkSv1qYuR3E0sU6k8FF4LxUSHjbg7SEJkoMan7p = var10001 + var4;
            float var5 = var1.m$$8RORgQWbDMBSYCyOhFulQES3Js62of8KuOla99wsUC3c3GxOZGQJna7sMJpkSv1qYuR3E0sU6k8FF4LxUSHjbg7SEJkoMan7p;
            return MathHelper.wrapDegrees(var5);
         }
      },
      FLIP("Flip") {
         @Override
         public float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(AntiAimModule var1, float var2) {
            MioType0042 var4 = var1.m$$uAQr8pwbrVvPekSR7264ti2hYws4Kre55iAQEHe8NxsbSI2IjucZBXjIjj4hBezi4nxnOZOEDqbdHZqyDL7UKIPpNPsOlrltL;
            Float var5 = (Float)var4.getValue();
            float var10000 = var5;
            float var10001;
            if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age % 2 == 0) {
               MioType0042 var6 = var1.m$$iIZ6qGB5yAFovSdPztTyN1JP7AiVB9FOde5ezwGKlY6ENoh5SYFAasmO7IWkiFLGI1cJoEKkSCJI3BoDoKxQnYQsiOk1m4Fxx;
               Float var7 = (Float)var6.getValue();
               var10001 = -var7;
            } else {
               MioType0042 var8 = var1.m$$iIZ6qGB5yAFovSdPztTyN1JP7AiVB9FOde5ezwGKlY6ENoh5SYFAasmO7IWkiFLGI1cJoEKkSCJI3BoDoKxQnYQsiOk1m4Fxx;
               Float var9 = (Float)var8.getValue();
               var10001 = var9;
            }

            float var3 = var10000 + var10001;
            float var10 = var3;
            return MathHelper.wrapDegrees(var10);
         }

         private static CrashException a(CrashException var0) {
            return var0;
         }
      },
      STATIC("Static") {
         @Override
         public float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(AntiAimModule var1, float var2) {
            MioType0042 var3 = var1.m$$aDwP3VraejD8cYOEziqUX6wPX307vh9Ky8OlkC5vCHpBYSCUm199wdLEzzUJ3HapNSQDo74KGUrIGhAe1J48DAiKmGdAUvlCw;
            Float var4 = (Float)var3.getValue();
            return var4;
         }
      },
      RELATIVE("Relative") {
         @Override
         public float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(AntiAimModule var1, float var2) {
            MioType0042 var3 = var1.m$$lpKVLcJT4TaCTGFBSGQpmSy6wZVqx2yJi4YHiMtk1UcESemze4B9bdkEhENevEjNRwwosogtnRz4dx791mv3BmezkY56BwXW8;
            Float var4 = (Float)var3.getValue();
            return var4 + var2;
         }
      },
      RANDOM("Random") {
         @Override
         public float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(AntiAimModule var1, float var2) {
            return (float)(Math.random() * MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu);
         }
      };

      private final String m$$wWmlTuYxKbznetTGJEDYpE5Lf5bY4IxvnwQ077CBh5zdKEgvZbvKAMNbLwdTmvxNzrdCdz0bKdxokAjlYpHPByHyuEQNDRpDj;

      MioEnum1342(String var3) {
         this.m$$wWmlTuYxKbznetTGJEDYpE5Lf5bY4IxvnwQ077CBh5zdKEgvZbvKAMNbLwdTmvxNzrdCdz0bKdxokAjlYpHPByHyuEQNDRpDj = var3;
      }

      @Override
      public String getName() {
         return this.m$$wWmlTuYxKbznetTGJEDYpE5Lf5bY4IxvnwQ077CBh5zdKEgvZbvKAMNbLwdTmvxNzrdCdz0bKdxokAjlYpHPByHyuEQNDRpDj;
      }

      public abstract float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(AntiAimModule var1, float var2);

      // $VF: synthetic method
      private static AntiAimModule.MioEnum1342[] m$$t3E80j8FAdGiklG6mw9Dutx12vlquXsD1BVvs6859QDkpsCIjsl0uuT7MqcPcswvqzlItsdN5aHunXZG6bbKo8q2wXKHBOpAX() {
         return new AntiAimModule.MioEnum1342[]{JITTER, SPIN, FLIP, STATIC, RELATIVE, RANDOM};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private AntiAimModule m$$MQOS8hozrwtadyrQxnRLlLz3lzqDMU6q1A0Eh82ptCB4O8x0pWWc89A84yfx1Sa3pblMzrOUoVacsK6T5Qa6zUwqW2GdfhogT;

      public VisibilityRule01(AntiAimModule var1) {
         this.m$$MQOS8hozrwtadyrQxnRLlLz3lzqDMU6q1A0Eh82ptCB4O8x0pWWc89A84yfx1Sa3pblMzrOUoVacsK6T5Qa6zUwqW2GdfhogT = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$MQOS8hozrwtadyrQxnRLlLz3lzqDMU6q1A0Eh82ptCB4O8x0pWWc89A84yfx1Sa3pblMzrOUoVacsK6T5Qa6zUwqW2GdfhogT.m$$fAiLq4aGVcoTbXPDFrwk1lVjPVJdQmuB8wf6p6bbg8s9pyPLNIu07uxDprjmzIdEIt3BFIaUbz5NDbG46E3wmVYlsf8nrz7e3;
         return var2.getValue() == AntiAimModule.MioEnum1342.SPIN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private AntiAimModule m$$aJrAZrs6oKncCOSbzCECCdwo4g4vJPOcreY0819Yho7qHP3FhGTxrfdheOIpbpYrUYdmmv0xRpi40u9YxEwMCZtX3YmHEvDWE;

      public VisibilityRule02(AntiAimModule var1) {
         this.m$$aJrAZrs6oKncCOSbzCECCdwo4g4vJPOcreY0819Yho7qHP3FhGTxrfdheOIpbpYrUYdmmv0xRpi40u9YxEwMCZtX3YmHEvDWE = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$aJrAZrs6oKncCOSbzCECCdwo4g4vJPOcreY0819Yho7qHP3FhGTxrfdheOIpbpYrUYdmmv0xRpi40u9YxEwMCZtX3YmHEvDWE.m$$fAiLq4aGVcoTbXPDFrwk1lVjPVJdQmuB8wf6p6bbg8s9pyPLNIu07uxDprjmzIdEIt3BFIaUbz5NDbG46E3wmVYlsf8nrz7e3;
         return var2.getValue() == AntiAimModule.MioEnum1342.STATIC;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private AntiAimModule m$$fi5ROg0CzRbuazAUxrlP69E8rwcnWZqI1fuTTkHToo9YxRuHxowMzoRHQCV2fnzy3b78EmHv2Qc2RPGJXSwSg2eyEhZU1C5NR;

      public VisibilityRule03(AntiAimModule var1) {
         this.m$$fi5ROg0CzRbuazAUxrlP69E8rwcnWZqI1fuTTkHToo9YxRuHxowMzoRHQCV2fnzy3b78EmHv2Qc2RPGJXSwSg2eyEhZU1C5NR = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$fi5ROg0CzRbuazAUxrlP69E8rwcnWZqI1fuTTkHToo9YxRuHxowMzoRHQCV2fnzy3b78EmHv2Qc2RPGJXSwSg2eyEhZU1C5NR.m$$fAiLq4aGVcoTbXPDFrwk1lVjPVJdQmuB8wf6p6bbg8s9pyPLNIu07uxDprjmzIdEIt3BFIaUbz5NDbG46E3wmVYlsf8nrz7e3;
         return var2.getValue() == AntiAimModule.MioEnum1342.RELATIVE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private AntiAimModule m$$42udOip2Lh1iX03zNiqQtlIJKZtF9u6H7hnjmziQJF6npybl0jtrp0AY5X1UFDdBhQRj9ZUTLJLJIQZZ1we2Fh3sgAUtmN1V1;

      public VisibilityRule04(AntiAimModule var1) {
         this.m$$42udOip2Lh1iX03zNiqQtlIJKZtF9u6H7hnjmziQJF6npybl0jtrp0AY5X1UFDdBhQRj9ZUTLJLJIQZZ1we2Fh3sgAUtmN1V1 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$42udOip2Lh1iX03zNiqQtlIJKZtF9u6H7hnjmziQJF6npybl0jtrp0AY5X1UFDdBhQRj9ZUTLJLJIQZZ1we2Fh3sgAUtmN1V1.m$$fAiLq4aGVcoTbXPDFrwk1lVjPVJdQmuB8wf6p6bbg8s9pyPLNIu07uxDprjmzIdEIt3BFIaUbz5NDbG46E3wmVYlsf8nrz7e3;
         return var2.getValue() == AntiAimModule.MioEnum1342.FLIP;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private AntiAimModule m$$O6aXN5HcLfG6u0W37xBwzwYRdjBDs819DhV1ZBPO8TwBumMnP0KTzTN6vG4W7nDpkg59utXDIBuK6b1wp4pAry7YyGZ96uWta;

      public VisibilityRule05(AntiAimModule var1) {
         this.m$$O6aXN5HcLfG6u0W37xBwzwYRdjBDs819DhV1ZBPO8TwBumMnP0KTzTN6vG4W7nDpkg59utXDIBuK6b1wp4pAry7YyGZ96uWta = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$O6aXN5HcLfG6u0W37xBwzwYRdjBDs819DhV1ZBPO8TwBumMnP0KTzTN6vG4W7nDpkg59utXDIBuK6b1wp4pAry7YyGZ96uWta.m$$fAiLq4aGVcoTbXPDFrwk1lVjPVJdQmuB8wf6p6bbg8s9pyPLNIu07uxDprjmzIdEIt3BFIaUbz5NDbG46E3wmVYlsf8nrz7e3;
         return var2.getValue() == AntiAimModule.MioEnum1342.JITTER;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private AntiAimModule m$$KGwQgf5Z9pVl4jBc4YUBicK38n2q7KsxsZqYzrXftIGlN2udjgM1NrzLNhU4VyCpS9Qn48jbcbscFC9hWeq9V4zxNkCNTPpuu;

      public VisibilityRule06(AntiAimModule var1) {
         this.m$$KGwQgf5Z9pVl4jBc4YUBicK38n2q7KsxsZqYzrXftIGlN2udjgM1NrzLNhU4VyCpS9Qn48jbcbscFC9hWeq9V4zxNkCNTPpuu = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$KGwQgf5Z9pVl4jBc4YUBicK38n2q7KsxsZqYzrXftIGlN2udjgM1NrzLNhU4VyCpS9Qn48jbcbscFC9hWeq9V4zxNkCNTPpuu.m$$fAiLq4aGVcoTbXPDFrwk1lVjPVJdQmuB8wf6p6bbg8s9pyPLNIu07uxDprjmzIdEIt3BFIaUbz5NDbG46E3wmVYlsf8nrz7e3;
         if (var2.getValue() != AntiAimModule.MioEnum1342.FLIP) {
            MioType0042 var3 = this.m$$KGwQgf5Z9pVl4jBc4YUBicK38n2q7KsxsZqYzrXftIGlN2udjgM1NrzLNhU4VyCpS9Qn48jbcbscFC9hWeq9V4zxNkCNTPpuu.m$$fAiLq4aGVcoTbXPDFrwk1lVjPVJdQmuB8wf6p6bbg8s9pyPLNIu07uxDprjmzIdEIt3BFIaUbz5NDbG46E3wmVYlsf8nrz7e3;
            if (var3.getValue() != AntiAimModule.MioEnum1342.JITTER) {
               return false;
            }
         }

         return true;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private AntiAimModule m$$qgvE2MdQ3IT4rFPGdZiKiwmPpa77OCn5Vk0gxaz2fAmzpo9xBLGeOITl98fknfy0xsk04Yr6QIiblIirsVLcqXxtgAs5XNU3t;

      public VisibilityRule07(AntiAimModule var1) {
         this.m$$qgvE2MdQ3IT4rFPGdZiKiwmPpa77OCn5Vk0gxaz2fAmzpo9xBLGeOITl98fknfy0xsk04Yr6QIiblIirsVLcqXxtgAs5XNU3t = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$qgvE2MdQ3IT4rFPGdZiKiwmPpa77OCn5Vk0gxaz2fAmzpo9xBLGeOITl98fknfy0xsk04Yr6QIiblIirsVLcqXxtgAs5XNU3t.m$$aBqHIBPpkaJzQerhV0kVAqfKFnbEIkwGAHGHcyH7J5uWWwwDA7191jSqv0xtDnXz6QTcUCK9X27Pr9AxXMPN2nAS83QnznqCU;
         return var2.getValue() == AntiAimModule.MioEnum1338.STATIC;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule08 implements Predicate {
      private AntiAimModule m$$FZ2uxWz7y8GhSQ8Ft8cNq7lUkuzoud7qjfrv3ctLIoaL3XSdkGVCfLny4tFX9MMeE67Yu9UsfSX4PNgKSkYU4aU7sSP0BwqUC;

      public VisibilityRule08(AntiAimModule var1) {
         this.m$$FZ2uxWz7y8GhSQ8Ft8cNq7lUkuzoud7qjfrv3ctLIoaL3XSdkGVCfLny4tFX9MMeE67Yu9UsfSX4PNgKSkYU4aU7sSP0BwqUC = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$FZ2uxWz7y8GhSQ8Ft8cNq7lUkuzoud7qjfrv3ctLIoaL3XSdkGVCfLny4tFX9MMeE67Yu9UsfSX4PNgKSkYU4aU7sSP0BwqUC.m$$aBqHIBPpkaJzQerhV0kVAqfKFnbEIkwGAHGHcyH7J5uWWwwDA7191jSqv0xtDnXz6QTcUCK9X27Pr9AxXMPN2nAS83QnznqCU;
         return var2.getValue() == AntiAimModule.MioEnum1338.RELATIVE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
