package me.mioclient;

import java.awt.Color;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.particle.AscendingParticle;
import net.minecraft.client.particle.AshParticle;
import net.minecraft.client.particle.BillboardParticle;
import net.minecraft.client.particle.DamageParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.PortalParticle;
import net.minecraft.client.particle.TotemParticle;
import net.minecraft.client.particle.WhiteAshParticle;
import net.minecraft.client.particle.FireworksSparkParticle.Explosion;
import net.minecraft.client.particle.FireworksSparkParticle.FireworkParticle;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;

public class ParticlesModule extends Module {
   private final Random m$$ypftV8w3MllX4fxWFj7hBZG4pIHWwA8wqxz2N3S6Nsmno9VtJ44HWER90agpLnewylsP2MK9BhkCrKmh80umx1eioPfGtEyab = new Random();
   private static ColorsModule m$$FLpZpz8JLn18QzyHAQRxTCmrNbnlhjroHusRtLNxUkWdgmV9DRKFSZZ3lGzIvt75iXmOtEfaRvAwHO0C78VHVFjrTUhBVSSdP;
   public MioType0042 m$$chK1IYHOSvSZ5SbCgbVHAaeHZNLLA7ilvsrYBuTjy9en11q9lA5PP2kduBlDQTHzmmJnFBee5QBtifPAR4anQc6Mv3h6DAeXC;
   public MioType0042 m$$8ZELW6DiPd6PhsrIsn1seFeG9JVXLI1Vb6FmZ214ELsCk9SEBRDkt5GpqHTitUROlGDGDPhq54dEm8VGACCwZ2poKhvurUPhp;
   public MioType0042 m$$gqKvAEGVSNgibrOQiqQkJAuh9fYfqcqiXEVVPipgs7AdcZ8W6MLaUSZelLgyEMH8r6QcNn0NKtdlqWCjEIL5H1VQgnC2NClts;
   public MioType0042 m$$HLkXdz8SxVfJNN1aut5aWeRU3qIID7NkvMHoUWP2R0NEAiBjhlrSRoTHUSDV8E3vS3RI63zTGBB2lZ5KbyMdSpkh32RgzNcg5;
   public MioType0042 m$$QOohfeK7L7E2N6fDbVkxgubypJWiO2qQgIPfLKHTmaxshGpI0eOz5jfSAAtfroTZpcnx6XwV7SV118BIr10K2GJY16WJVe31m;
   public MioType0042 m$$5PJh0hri3QLSYlDTW5OSR97ktueDFDPqLQhdyvgNUilabimbZ1TJ77Cv9mrpgfM7kyi54hSFiz3X1rJcFfRWJOIJrtZPKAY1X;
   public MioType0042 m$$IPa60vfj28GNwtTse4ozoUDUrJMzwPyMZ8N9tB3Y0qLPwiAiYyPHT8AWzjNWleva7P3Cdh5kjgNpw39y3ZoU1unVF3XFwaz9z;
   public MioType0042 m$$MaSdWhMiVSpZry8oU5Ct8vkZnWffKhj66DCamWvAWXGYOo19xtdIE3IcPzegjMUHROCYejii1u5EbEsW8AQnZVxeDxilghVCb;
   public MioType0042 m$$9ZxPArUZ9SXmyxkCc7ktqOuqQ4FADQf6IWj7PXxiXrLE5CUaWVTXlXvMuqQqjJNR3UoXLKvJetBnZ8HHvPu1KxOdA1nQBFkHu;
   public MioType0042 m$$0xLnX1vjqhmxNn8GnKW7UUjuYqR4wEM4lXb9aY1I9yeY7su2u7RCU1Q0795pt3V2SJSaGJoYvCUYDdHPRTFvPU60xfzdRd0eT;
   public MioType0042 m$$cYclJkMLmJxM7B2jgvv6PRzaWhansW0WdLZj7ci92cx2igmBzhcc5r5Svx9NydnollSIOt5idWQHaWhkMijgQUlETD8aRojA6;
   public MioType0042 m$$9qGga0y0tvhU8GbcgmhKPyRxfN40uIXXOA5YrfmVn5eRVSOGbLmoRUmbQrMuVIqocnXKSL58ALlyES361OyBMnwk4Bni5qkSu;
   public MioType0042 m$$pbePXd77AdbXnw0wsqvEK4uBFn6XLke0KABuFCF6F8A8td3YitRPhbS47UQUz0nQqdMuCY9mE7vCx7mrf4qivJOSnskvUCjPA;
   public MioType0042 m$$9jvzVooDLhZqrolRgp2gmuOiQ16WVSckgpvbPJbDwmgyWq3dgLxyRdFlYvCQaI5vU47BSNtPpBZCYpK6IRYGcC0BY2LATo3mF;
   public MioType0042 m$$s8xMMOgWfyH48lB60JZzkpWAz8ZgpC4JKvOed2xvk2kUWsCYRiYweJ6dJdsokisZUmgr3NYkeM2X9PQBYZJwU58DVDcXNUsad;
   public MioType0042 m$$MWR4jwflDtKvoeA4rRmZAQnmuiBokE4SRRR77bmXOo0AkTDeGNYakus8hKVzFnS8taeAksUKpMoOXbK23bo2LVuXhVFXtwN2H;
   public MioType0042 m$$LOrUmmMiGJ4rhMQ2JPXqYosnR6NobwqvjKyJyhW1AS3OFkG8BC8X0l9DbI2Hf6DldiemIetWf0T3Dk8si79GzerddnLkuFmgG;
   public MioType0042 m$$S2mNRrjtnctE2T30q9qKMhYrjnyfUGjQHg6U3wfnBQkSPDPGgjoOOxuwAI2a1kHiAA7lUlOmb89Dw2S7WB9fPgInKSKHAcqdD;
   public MioType0042 m$$sWZVuT807SOxs0rTAXPy3q0ukWflZ9WQNoM69siOYweMg1lhiOOw0y4HfRh8700ad7HmU5wCf001b6KA9EQMtGho1FTjvI90x;
   private static int protectionSeed = 202220733;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ParticlesModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      ParticlesModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var4 = 11325847;
      boolean var3 = false;
      ParticlesModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1668 var1) {
      MioType1668 var5 = var1;
      if (var5.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX() instanceof TotemParticle var2) {
         MioType0042 var6 = this.m$$5PJh0hri3QLSYlDTW5OSR97ktueDFDPqLQhdyvgNUilabimbZ1TJ77Cv9mrpgfM7kyi54hSFiz3X1rJcFfRWJOIJrtZPKAY1X;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7) {
            ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var10000 = ((Entity)var8).getBoundingBox();
            TotemParticle var9 = var2;
            Box var11 = ((Particle)var9).getBoundingBox();
            Box var10 = var10000;
            if (var10.intersects(var11)) {
               MioType1668 var12 = var1;
               var12.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            }
         }

         MioType0042 var13 = this.m$$chK1IYHOSvSZ5SbCgbVHAaeHZNLLA7ilvsrYBuTjy9en11q9lA5PP2kduBlDQTHzmmJnFBee5QBtifPAR4anQc6Mv3h6DAeXC;
         Boolean var14 = (Boolean)var13.getValue();
         if (!var14) {
            return;
         }

         byte var16 = 4;
         Random var15 = this.m$$ypftV8w3MllX4fxWFj7hBZG4pIHWwA8wqxz2N3S6Nsmno9VtJ44HWER90agpLnewylsP2MK9BhkCrKmh80umx1eioPfGtEyab;
         if (var15.nextInt(var16) == 0) {
            int var19 = -22891903;
            MioType0042 var18 = this.m$$HLkXdz8SxVfJNN1aut5aWeRU3qIID7NkvMHoUWP2R0NEAiBjhlrSRoTHUSDV8E3vS3RI63zTGBB2lZ5KbyMdSpkh32RgzNcg5;
            ParticlesModule var17 = this;
            int var22 = var17.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var18, var19);
            TotemParticle var21 = var2;
            ParticlesModule var20 = this;
            var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((BillboardParticle)var21, var22);
         } else {
            int var25 = -22891903;
            MioType0042 var24 = this.m$$QOohfeK7L7E2N6fDbVkxgubypJWiO2qQgIPfLKHTmaxshGpI0eOz5jfSAAtfroTZpcnx6XwV7SV118BIr10K2GJY16WJVe31m;
            ParticlesModule var23 = this;
            int var28 = var23.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var24, var25);
            TotemParticle var27 = var2;
            ParticlesModule var26 = this;
            var26.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((BillboardParticle)var27, var28);
         }

         MioType0042 var29 = this.m$$8ZELW6DiPd6PhsrIsn1seFeG9JVXLI1Vb6FmZ214ELsCk9SEBRDkt5GpqHTitUROlGDGDPhq54dEm8VGACCwZ2poKhvurUPhp;
         Float var30 = (Float)var29.getValue();
         float var32 = var30;
         TotemParticle var31 = var2;
         ((BillboardParticle)var31).scale(var32);
         MioType0042 var33 = this.m$$gqKvAEGVSNgibrOQiqQkJAuh9fYfqcqiXEVVPipgs7AdcZ8W6MLaUSZelLgyEMH8r6QcNn0NKtdlqWCjEIL5H1VQgnC2NClts;
         Float var34 = (Float)var33.getValue();
         float var36 = var34;
         TotemParticle var35 = var2;
         ((Particle)var35).move(var36);
      }

      MioType0042 var37 = this.m$$IPa60vfj28GNwtTse4ozoUDUrJMzwPyMZ8N9tB3Y0qLPwiAiYyPHT8AWzjNWleva7P3Cdh5kjgNpw39y3ZoU1unVF3XFwaz9z;
      Boolean var38 = (Boolean)var37.getValue();
      if (var38) {
         MioType1668 var39 = var1;
         if (var39.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX() instanceof FireworkParticle var101) {
            MioType0042 var40 = this.m$$MaSdWhMiVSpZry8oU5Ct8vkZnWffKhj66DCamWvAWXGYOo19xtdIE3IcPzegjMUHROCYejii1u5EbEsW8AQnZVxeDxilghVCb;
            Float var41 = (Float)var40.getValue();
            float var43 = var41;
            FireworkParticle var42 = var101;
            ((Particle)var42).scale(var43);
         }
      }

      MioType0042 var44 = this.m$$IPa60vfj28GNwtTse4ozoUDUrJMzwPyMZ8N9tB3Y0qLPwiAiYyPHT8AWzjNWleva7P3Cdh5kjgNpw39y3ZoU1unVF3XFwaz9z;
      Boolean var45 = (Boolean)var44.getValue();
      if (var45) {
         MioType1668 var46 = var1;
         if (var46.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX() instanceof Explosion var102) {
            int var49 = -22891903;
            MioType0042 var48 = this.m$$9ZxPArUZ9SXmyxkCc7ktqOuqQ4FADQf6IWj7PXxiXrLE5CUaWVTXlXvMuqQqjJNR3UoXLKvJetBnZ8HHvPu1KxOdA1nQBFkHu;
            ParticlesModule var47 = this;
            int var52 = var47.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var48, var49);
            Explosion var51 = var102;
            ParticlesModule var50 = this;
            var50.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((BillboardParticle)var51, var52);
            MioType0042 var53 = this.m$$MaSdWhMiVSpZry8oU5Ct8vkZnWffKhj66DCamWvAWXGYOo19xtdIE3IcPzegjMUHROCYejii1u5EbEsW8AQnZVxeDxilghVCb;
            Float var54 = (Float)var53.getValue();
            float var56 = var54;
            Explosion var55 = var102;
            ((BillboardParticle)var55).scale(var56);
         }
      }

      MioType0042 var57 = this.m$$0xLnX1vjqhmxNn8GnKW7UUjuYqR4wEM4lXb9aY1I9yeY7su2u7RCU1Q0795pt3V2SJSaGJoYvCUYDdHPRTFvPU60xfzdRd0eT;
      Boolean var58 = (Boolean)var57.getValue();
      if (var58) {
         MioType1668 var59 = var1;
         if (var59.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX() instanceof DamageParticle var103) {
            MioType0042 var60 = this.m$$pbePXd77AdbXnw0wsqvEK4uBFn6XLke0KABuFCF6F8A8td3YitRPhbS47UQUz0nQqdMuCY9mE7vCx7mrf4qivJOSnskvUCjPA;
            Color var61 = (Color)var60.getValue();
            int var64 = var61.hashCode();
            DamageParticle var63 = var103;
            ParticlesModule var62 = this;
            var62.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((BillboardParticle)var63, var64);
            MioType0042 var65 = this.m$$cYclJkMLmJxM7B2jgvv6PRzaWhansW0WdLZj7ci92cx2igmBzhcc5r5Svx9NydnollSIOt5idWQHaWhkMijgQUlETD8aRojA6;
            Float var66 = (Float)var65.getValue();
            float var68 = var66;
            DamageParticle var67 = var103;
            ((BillboardParticle)var67).scale(var68);
            MioType0042 var69 = this.m$$9qGga0y0tvhU8GbcgmhKPyRxfN40uIXXOA5YrfmVn5eRVSOGbLmoRUmbQrMuVIqocnXKSL58ALlyES361OyBMnwk4Bni5qkSu;
            Float var70 = (Float)var69.getValue();
            float var72 = var70;
            DamageParticle var71 = var103;
            ((Particle)var71).move(var72);
         }
      }

      MioType0042 var73 = this.m$$9jvzVooDLhZqrolRgp2gmuOiQ16WVSckgpvbPJbDwmgyWq3dgLxyRdFlYvCQaI5vU47BSNtPpBZCYpK6IRYGcC0BY2LATo3mF;
      Boolean var74 = (Boolean)var73.getValue();
      if (var74) {
         MioType1668 var75 = var1;
         if (var75.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX() instanceof PortalParticle var104) {
            MioType0042 var76 = this.m$$MWR4jwflDtKvoeA4rRmZAQnmuiBokE4SRRR77bmXOo0AkTDeGNYakus8hKVzFnS8taeAksUKpMoOXbK23bo2LVuXhVFXtwN2H;
            Color var77 = (Color)var76.getValue();
            int var80 = var77.hashCode();
            PortalParticle var79 = var104;
            ParticlesModule var78 = this;
            var78.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((BillboardParticle)var79, var80);
            MioType0042 var81 = this.m$$s8xMMOgWfyH48lB60JZzkpWAz8ZgpC4JKvOed2xvk2kUWsCYRiYweJ6dJdsokisZUmgr3NYkeM2X9PQBYZJwU58DVDcXNUsad;
            Float var82 = (Float)var81.getValue();
            float var84 = var82;
            PortalParticle var83 = var104;
            ((BillboardParticle)var83).scale(var84);
         }
      }

      MioType0042 var85 = this.m$$LOrUmmMiGJ4rhMQ2JPXqYosnR6NobwqvjKyJyhW1AS3OFkG8BC8X0l9DbI2Hf6DldiemIetWf0T3Dk8si79GzerddnLkuFmgG;
      Boolean var86 = (Boolean)var85.getValue();
      if (var86) {
         MioType1668 var87 = var1;
         if (var87.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX() instanceof AscendingParticle var105) {
            if (var105 instanceof WhiteAshParticle) {
               MioType0042 var88 = this.m$$sWZVuT807SOxs0rTAXPy3q0ukWflZ9WQNoM69siOYweMg1lhiOOw0y4HfRh8700ad7HmU5wCf001b6KA9EQMtGho1FTjvI90x;
               Color var89 = (Color)var88.getValue();
               Color var90 = var89.brighter();
               int var93 = var90.hashCode();
               AscendingParticle var92 = var105;
               ParticlesModule var91 = this;
               var91.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((BillboardParticle)var92, var93);
            }

            if (var105 instanceof AshParticle) {
               ThreadLocalRandom var111 = ThreadLocalRandom.current();
               MioType0042 var94 = this.m$$S2mNRrjtnctE2T30q9qKMhYrjnyfUGjQHg6U3wfnBQkSPDPGgjoOOxuwAI2a1kHiAA7lUlOmb89Dw2S7WB9fPgInKSKHAcqdD;
               Color var112 = (Color)var94.getValue();
               MioType0042 var95 = this.m$$sWZVuT807SOxs0rTAXPy3q0ukWflZ9WQNoM69siOYweMg1lhiOOw0y4HfRh8700ad7HmU5wCf001b6KA9EQMtGho1FTjvI90x;
               Color var10001 = (Color)var95.getValue();
               ThreadLocalRandom var96 = var111;
               Color var4 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var112, var10001, var96.nextFloat()
               );
               Color var97 = var4;
               int var100 = var97.hashCode();
               AscendingParticle var99 = var105;
               ParticlesModule var98 = this;
               var98.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((BillboardParticle)var99, var100);
            }
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BillboardParticle var1, int var2) {
      float var10000 = var2 >> 24;
      int var7 = 1132396544;
      float var3 = var10000 / 255.0F;
      var10000 = (var2 & 0xFF0000) >> 16;
      int var8 = 1132396544;
      float var4 = var10000 / 255.0F;
      var10000 = (var2 & 0xFF00) >> 8;
      int var9 = 1132396544;
      float var5 = var10000 / 255.0F;
      var10000 = var2 & 0xFF;
      int var10 = 1132396544;
      float var6 = var10000 / 255.0F;
      float var14 = var6;
      float var13 = var5;
      float var12 = var4;
      BillboardParticle var11 = var1;
      var11.setColor(var12, var13, var14);
      MioContract0950 var20 = (MioContract0950)var1;
      float var16 = var3;
      MioContract0950 var15 = var20;
      var15.mio$setInitialAlpha(var16);
   }

   private int m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(MioType0042 var1, int var2) {
      MioType0042 var5 = var1;
      Color var3 = (Color)var5.getValue();
      MioType1595 var10000 = (MioType1595)var1;
      int var7 = ((1063136661 + var2 >>> 5 | 1063136661 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
      MioType1595 var6 = var10000;
      if (!var6.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var7)) {
         Color var8 = var3;
         return var8.hashCode();
      } else {
         Color var9 = var3;
         int var22 = var9.getRed();
         Color var10 = var3;
         int var10001 = var10.getGreen();
         Color var11 = var3;
         int var10002 = var11.getBlue();
         Object var15 = null;
         int var14 = var10002;
         int var13 = var10001;
         int var12 = var22;
         float[] var4 = Color.RGBtoHSB(var12, var13, var14, (float[])var15);
         ColorsModule var23 = (ColorsModule)NativeBridge.module(ColorsModule.class);
         int var17 = ((584960604 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (584960604 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 202220750;
         ColorsModule var16 = var23;
         int var24 = (int)var16.m$$FuF4BXl3VoKSPRZlvKnBFBipWOoZ2byaWV8ZVRSglStdL8QicgExnPTUgoKGDsylxukAJhhOiLjkwVYg8uRcZ3Lr7ghy4sbmZ(var17)
            * MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu;
         Random var18 = this.m$$ypftV8w3MllX4fxWFj7hBZG4pIHWwA8wqxz2N3S6Nsmno9VtJ44HWER90agpLnewylsP2MK9BhkCrKmh80umx1eioPfGtEyab;
         var10001 = var18.nextInt();
         int var19 = ((-250660200 + (protectionSeed - var2) >>> 6 | -250660200 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
         var10001 *= Integer.reverseBytes(var19) ^ protectionSeed;
         float var27 = var4[1];
         float var10003 = var4[(1 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 0];
         Color var20 = var3;
         Color var21 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var24, var10001, var27, var10003, var20.getAlpha()
         );
         return var21.hashCode();
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "}g\u0087\u00d5\u00a5#\u009c\u000e\u0001",
         "@\u0001\r\u00ae7$_\u00e0\u00a0?\u00b6H\u009d\u00d3P:-\u00da\u00f1\u00f4\u0003\u0007!\u009d\u0099\u00ee\u00a0\u00fep\fK\u008dP\u00e4\u0093\u00b4\u0018\u0004\u00e4"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -927966919541150093L,
         6524720604580732482L,
         -593976287042773606L,
         -713004138422434586L,
         2680368734340826756L,
         -488753384372861176L,
         2345665288248863399L,
         1300201728276559318L,
         5151066959361576551L,
         -5695577534758191475L,
         -29894277870989746L,
         -6825833020211162472L,
         -2096835485894128812L,
         2674942815017385127L,
         -7281564263140046187L,
         4708919166887878214L,
         6424838133474050351L,
         6746919171461751592L,
         2906076665226918089L,
         1847778098347852656L,
         4394600440738069708L,
         4017229309878454377L,
         4512285548758380003L,
         3039938533391119644L,
         926206404561769864L,
         -5901435408720853034L,
         -1421662314919420689L,
         -6359885471867210538L,
         -8864241163120613279L,
         -410825976070709969L,
         -3195137468683349910L,
         1135714660722930046L,
         -4754810039478135895L,
         -3512867290315052523L,
         -218990715222666407L,
         -962129470071475490L,
         5487519565080431678L,
         3519813856254880072L,
         7437230085247284013L,
         -5433531752364360414L,
         -3663938205189277570L,
         8976344118084520743L,
         -6686545875069280901L,
         444819182977136222L,
         -8207871607576094535L,
         -5546275668921486933L,
         -6413487792306017074L,
         6776868892669347579L,
         -6076933767690741464L,
         2530274299988087375L,
         -3424168141573225648L,
         6726249245891455809L,
         9079310596155119898L,
         3951868599504489982L,
         -6315975264964017459L,
         -2456355820069926112L,
         -5119140906613833853L,
         -1509225069511163878L,
         2987970761206785416L,
         2537437980659424201L,
         7172652031807936257L,
         -7091448351899143996L,
         6868200878156383365L,
         8879683223172608025L
      };
      g = var2;
      Integer[] var3 = new Integer[64];
      h = var3;
      long[] var4 = new long[]{7929389169630826823L, -8601414999211179914L, 5137153796779067896L, 6432138502241861047L, 8041044062970584708L};
      i = var4;
      Long[] var5 = new Long[5];
      j = var5;
      Object[] var6 = new Object[]{
         "\u0018_Dic5\u0018_S5o:\u0002\u0014S+o/\u0005e\u0006r9",
         float.class,
         "P@]\u000bP9P@JW\\6J\u000bJI\\#Mz\u001e\u0015\u000e",
         "\u0007mlid(\u0007m{5h'\u001d&{+h2\u001aW.p>e\ndy4z\u001e_0(",
         "\u001f\"\u001547\t\u0001*\u000f{z\u0013\u001b \u0016'k\u0019\u001b7M\u0001q\u000e\u0010\"\u0007\u0019v\u001f\u0014/14w\u0018\u001a.",
         "\\\f;<[4\\\f,`W;FG,~W.A6x!\u0002",
         "P\u0004nYNf^\r)QI}\u0013\fd\u0010TlD\n\u0007\u0000CN^\u0007ydRp|\u000fuc]K_#8\fOYo\u00148e]Po\u000e-\\\u0012q~\u000exYh>GP%vfdd6\u0013lMS\u0004'\tM\u0015M\f\u0002\u0012^\u0010KXV+Z\u001fne\u0013\u001acIlM (\u0003}q{\u0007!RcXe.vLV",
         "{b.3|G{b9opHa)9qp]fXi$%\u001e",
         int.class,
         void.class,
         "ro-o>dy`< Rgwb>o~",
         boolean.class,
         ",`<W@W,`+\u000bLX6++\u0015LM1Z\u007fM\u001b",
         "9~1u\rR9~&)\u0001]#5&7\u0001H$DwhX",
         "S6xK\u0007LX9i\u0004oLV6z",
         "\u0013mF-\u0000\u0014\u001dd\u0001%\u0007\u000fPeLd\u001e<I{\u0019s\r\u0011=b#u\u0011\u00190Y=\u0010\u001f+7g\u0011&0<;i\"3_B'y#r!5ON\u000e\u0010\u0010\u001fMNY\u0012:\u0019?D*48/\tc2x.(-O'\t=#)J\\x14(:Xv,07_]./\u0001\u000fC\u0004\u0018/\u000b\u0006Q\u0010-^",
         "MuiO@3Mu~\u0013L<W>~\rL)PO*Q\u0014",
         "(hk\u0010\b\u00075}32I\n-{",
         "E$b\u000e3kK-%\u00064p\u0006,hGkI~3\u007f\u0006\u0010^O\u00198.\fnIy\u0018!\n2K)\u000e:(|kv\rZ\u001f~m%\u001a\u00107h]\u0014\u0019&<b\u001au\tS4uDp/\u001063Yu\u0018/oFZ\f{\u000b(Sap(\u001a\u001dpd\u0004\u001c\u0011#C\u007f\r>17`\u001e%!&5lly4T3",
         "d}\rMcLzu\u0017\u0002\u001fX`x\u0014A",
         "Ugeg;\u0012Ugr;7\u001dO,r%7\bH]'~a_Xnp:%$\r: ",
         "\u0013j8\u0013{F\u001dc\u007f\u001b|]Pb2Z\"~0Ub$!H;e/\t!\u0010L=~\u0015^S\u0014\u007fB0DFMJ^9ZY\fhe0a@\u0007BZ\u001d{d$\u007f}\u000bHGFg&\r&A:c$/s|\n[PJSB1lr\u000eT\u001b$\\N;Jy7W/8[b17 \u0019cQ\u0013`q7v",
         "mL\bD;<fC\u0019\u000bZ2mH\u001dQ",
         "Y7pva\u001bW>7~f\u0000\u001a?z?I$\u0007c\u001c]`\u0016fj\u0010^8\u0017Z\u0005'sfGAk*W_\u0017x><Il\u0018\u0001:\u0015-r:Z>:c< w=<i=B\u007f=&\u007ff\u001f|\u001f\u0010If\u0001\fg/|BAW\u0019iK=DE\u0001iQK\u0004\f\u00131ZZ\u0007l&3Xm@\u0003>fMP",
         "\u0019n\u001a\u0003:O\u0017g]\u000b=TZf\u0010J\u0016c\u0003NQ\u0002\u0018\u0016;fq]?g\u001boe\b\u001d\u0018BLP\u0005*q\u0006<C\u001afN\u0016x\\8\u001ae:mR)\u0011o6<A\u0004\u0011o,OS\u00042s\u0007j`)\u0012w1|]V\u001ei%i_/\u0019\u0017Fl\\8ey\u0000[~\u00024F@^\u0003#\u001fE 2q#\u0012",
         long.class,
         "@v\\9[2N\u007f\u001b1\\)\u0003~Vp]4dT\u0014aX\u001eLg\u0001e\u0007*XQ\u0002\u0019\u0006\fz@1\u0018\u0001hWyG=khwb\u000b\u0000_1i*C']?_d:\u0016\u0000\u000b\u0018GE\u0016^\u0012{T3\u0010Xj_&\u0015ma\u0010y!0\u0001\\\u001c\u0018\u007f;\u001e\\\u0011Cd!$E<t+0\u0006E\u0018y\"\u0002\u001e^",
         "Zs[|a\u0014Tz\u001ctf\u000f\u0019{Q5}?xL9FP\fDQC&:\u0010U!\u0006DA\u0010\u0003G\u001d#y\u0001\u007fW$'j\u0013u}\u0002xz.~w\u0013@_)dA\u0005\"G7\\W$}AB}O0rG\u001c|A%yO4{nBy^\u0018cW\u0001uNBo$/@y\r|U\u0017rNBB#/H^",
         "X\\",
         "y\u0014",
         "W\u0010~\u000b\bB\\\u001foDo@I\u0014o\u000fT",
         "\fhqM%=\u0002a6E\"&O`{\u0004\u0014\u00153};jx=.o\nn\u0006\b5g\u001bU#(%`iT<%5@(m=\u000799\u0007o{8Uk\u0018Q}?+UfH\u0000\u0019 ^\u0010uz\n\u0011<;Y\u001e\u0004\tJ\u000bU<b3^\u0007i\u000e\u001d\u0017t\u000fbt4YLhn\"\u0003\u0007K\u000ed'66\\\nn\u000e",
         "!(?\u0001Tfwdf\u0003e2vh>\u0005\t\u0000 ,n]enwm5\u001dU*bl%b\\0r)9SY1`+^",
         "0\u0012YCgRa\u0002\u001f\u000f\u0019\bg\u0010Y0}\tc\u001c%Gu\u0017a\u001f\u0015\u0003`\u0016q`",
         "8Cn\n|\u0010k\f`\u000b\f\u0012(^L+]\u001cVOv7j\u0016d\u0011y\u000bm\nJ#I\u000e@\rX\u001c,\u0006qMH9I\u0017@\u0011|\u001bh\u0014E<k7iPm\u000by (\u00165\bo !4i2O#RSW\u000b;\u000fq4f\u001aC)a2\\.^\u0017V\u0000o%\u007f7w2p,j\fkT31N\u0013Uk1Hy\u0011vQ<\u0013|N\u0010V|\u0005b\fk\u0006fK=r.Z7\u0016i\u0019(\u000foH\u0004",
         "^.%u]V\u0001(%v1_\u00031,r]mS}v$1\u000b\u0005/6h\u000eF\u0017?|\u0015",
         "\u0006\u001bE\u000e\u0006{R\u0001EIoyQ\u001c2\u0015\u0013ck\u00076\u0010\bqK`E\u0004\u001d~I\u001b\u0015\u001eS!7Y\u0014\r\u0004g\u0007\u001d\u0001\f\u0014\u0018",
         "UZ\u00027N\u001bX\u0001\u0007h(D\u0005\u0019\u001f3DvWYDl\u0015!Q\t\u0006?W\u0011\u0015\u001c\u0007/(\u0018\u0004\u001c\u0014+\u0018\\\u0011\u001d\u0004T\u0011M\u0011\u000e\u0000dUX\u0010\u001e\u007fj\u0019\u001a\t\b\u0014lLBWe",
         "\u007fO\u001d,^{._[` ,8G\u001b|F;E\u0007\u0013m\u001d9yV\u0003+QG",
         "Cy/9\u0017\u0018E<\"cfEBp/F\u0000_/=#u\u0000]Tm9;_#",
         "\u001bqdX4eJw\"QJ\t?2J8+0\u0014)&3wb\u0005\nD-u\u0002\"-\u007f\u0012/cF\n|\u001b;c\"\n!\t\u0003\u0000\n\u0014KT5\u00022\u0007r\u00027?9tqU\u000465-T\u0013\u0006!\"%F5\u0012 $\u001a*#\u000e>;uy\u001385G\t|4\u001a\u001d\u0015sJ2\n01\rkP\n+\u001b\u0006[i*:\u0012:aT)$\u001e-\u001bT:)\u001d4`\u0004 gBJ",
         "Ze.iD[\u0000j12)\\\fi.?EnZ-pd)\b\nw4%\u0016E\u0018g~X",
         "1MI\u0014L\u001b-TN\u00153O\u007f\nF7S\u0015\u0001\u001cM\t\t\u0010\tg|/uS6jt\n}G\r\u001bRK\u000bc#h\\9q\u0011\u000eJU\u0017\fr,]B;j[.MP\u0007Ij\nc@4\u000eT\u0016Lw5bs\u0017f\u0015HIh\u0014z\u0012-ks\u0015iH\u001b\f{1o`\u0014\u007f\u00162Cg\u0019\bu\u0003IUv\u000eZ!@R\r^@o\u001f,IHV*@CH\u000bT?&",
         "PF&Z;\u007f\u0001\u0001$\u0005\u0006hV\u0005Q\u0018kj]y#\u0012taE\u0002s\b:>;",
         "Q\u0012|\u000615\u0000U~Y\f-SV$uk!W-yN~+DV)T0t:",
         "\u000b\u0017+SI#\rR&\t8~\n\u001e+,^dgS'\u001f^f\u001c\u0003=Q\u0001\u0018Z\u001e%\u000bFc\n\u0004kT8",
         "\u00115\u000bM9X\u00166\u001c\bSR\u0011$\u0010\u0012?`G`@JS\u000e\u0010!\u001b\ncJ\u0005 \u000bujP\u0015e\u0017DoQ\u0007gp",
         "\"kzYmCr<\u007f4zNd2 XH\u0018 mz4&Oa98\u0004bZ`)G\rxJ%5v\byX'R",
         "w\u000b'zE3-\u00048!(4!\u0007',D\u0006wCxv(h \u0002,4\u0018,5\u0003<K\u00116%F z\u001477DG",
         "\u0014g\u000e\f'lE \fS\u001a{\u0012$|Pgy\u007feFF|j\u00045\\\b#\u0014",
         "E9\u0010\u000fK4Bn\u001c\u0018)9Fy/\u0017M+F\u0005\u001f\u0010S:Qu\u001c\u0005P(+",
         "KW>a:3\u001a\u0010<>\u0007\u0011o\"z>G\u0010jh;)u-^\u0013k3;r Uv+a5[\u0005le>K\u001d\u0018t?y0M\u0002:`\u0007(FWy9b1X\u0011hYd-\u001f\u0017f<}3Y\u0006\u0006",
         "8{%(\u001c\u000e8uqt`\u001314r3\u001b\u0004\u0016;c$\u001bia:m/\u001e\u00121 #p`T,8y7\u001b\u00046v&I",
         "?DY\u0007:ln\u0003[X\u0007{9\u0007([\u007ft={\\Our*\u0000\fU;-T",
         "v!X|%f./\u001exLb;ioj\u0002;]\u0015E,\u0012`T\u001eyM\u001eci\u0006G]\u0002Mv=~P+U-/P~\u0013Y'\u0017\u007fM\u0017hs\u001e]{\b7N$Jx\u0001wq\u001d}J#`T\nml=cg8B^\u000egw\u0002@S.dh\u001bpx|zM.s,\b}(*Afp|} s\u0017qwe#_l!m+|!. ~|:\u0011j5\u007flE",
         "6{\u0003\u001e\u000f$f,\u0006s\u0018)p\"Y\u001f*\u007f4r\u0001sD(u)AC\u0000=t9>J\u001a-1%\u000fO\u001b?3B",
         "]F+\u0003\u0012\u0017\u0007I4X\u007f\u0010\u000bJ+U\u0013\"]\u000e{\r\u007fL\nO MO\b\u001fN02F\u0012\u000f\u000b,\u0003C\u0013\u001d\tK",
         " 8d\u0011Ai#9&\u0001 cxf>\u0003IoAh>\u0013M\t z&\u0017Ff!9$\u0002 ",
         "\u0005\\%\u0016A\f\u001bAt\f.\u001c\u0007M\u0007\u0016G\u0018\f1t\u0017R\u001e\f^uTP\u000bj\f;\u001eH\u0019\u0011\\!P\u0017gT\u0000p\rC\fRU(S.",
         "a3tlhK5)t+\u0001F4/ j_A45$\u00168D)#6&|Q(3I",
         "FzpBu=@th\u0002\u0004=\u00037I]C*kJ~\u000bF\u0006Rr0C})R{1^c\u0007u{a\tO;q\\rP=6a]La|d\u0012]byXfHQt\tK\u0003B}uSh6Qq|^b\u0014Qba]j\u0002K@j\fEhUC`J}9ACm\\8\u0007tY<}8&Jd\\3=?F&k\u00028>T$\f",
         "~pA.=No&\u000f}]Hyc\u0011#1z/'A{]\u0014xf\u001a;mPmg\nDdJ}\"\u0016uaKo q",
         "*\u0015\u0014,&\u000f0\b\u0005cDQmH/hxN\u001f\u0018#\u000b{fz/\u0013<<R\u001b?R\n\u001bw\u001f)P\f\u0003h\f]0\u0017!J,\u0019&\n#~=6%;4u\u0011^W\u0002\u007fr\u000b\u000f\u0001<.h~8\b\u001c~n\u007f\u001d,c\u0002z\u001b\u0019\u0016\f\u001en<\n&\u00139\u000e'T/\"%\t?\u0015.n4j\u0013\u001a-Rz\u0005z\u0005\u00079|P\"[j",
         "X\u0010.fYI\u0015\u0002>,$\u0013\u0004\u0007,{H!XJp\u001c\u0015\u001d\u000b\u00011#X\u000f\u001bKL#_\n\u0010\u001d#\"\u001c\b\u0005{",
         "?:*\u001a#Pn}(E\u001eB.d}BbE.\u0005y\u001d&\u0010i}(Z$OT",
         "oY\f#\u0011\u0006>_J*o^t\u0007.o0~r^+X3aL\u000b\u0014_\u0001d^\u001f\u001dk3tS>\u0012N\u001daf%)J,`6-\u0016#\u0003[B\b\nL\rX0\u0005HS0g7%LX2[kZ\u0018T\u0001hT\u000eOJRCE\u001c\r`V\u0004A\t7_\u000bwu\u001f,`\u0003RN9=_\u0015Bt\u0006\u0001\u0012\u0001Vu\u000e\tb\u0002Cv\u001cs,^\u0003n\u000f\u0018*\u000b[0b",
         "81#7AOk~-61M(,\r&iAIN\u001d\u0017\u000eLjd\u0007-sEhyl(tnB\\-0sFAc>\u0017T\u0015aC;o\u000e\u0017@F\u0011ik\u0019K1\u0018\u000fknY=-;h\u0011G]\"9}\u0014^|\u001f\t}YdX#\u0016\bB^_d\u001drSOfc)XXdc6$VaBb'V_\u0014eq?4XCif]kAZb~&;[\u0014=\u0000`&CNz{0<\r\u0011\u0004",
         "\u001fkL\u0016\u0018\u001bN,NI%\f\u0019(.CIcI$\u0006H[\u0018\u0019>H\u0017%",
         "f;j\u0005{\"3%d\u0000\u0014%c#7\u0001y<C\"z\u0006u)f\r\u007f\u0002t)\u0002}w\u0003\u007f?29b\u0002o@<u \u001by+: xE\u0014"
      };
      m = var6;
      String[] var7 = new String[69];
      var7[1] = "java/lang/Float";
      var7[8] = "java/lang/Integer";
      var7[9] = "java/lang/Void";
      var7[11] = "java/lang/Boolean";
      var7[25] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Particles";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to adjust certain particles.";
   }
}
