package me.mioclient;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public abstract class MioType0797 implements MioContract0271, MioContract1416 {
   protected final MioType1456 m$$M08hSMBKmZRpJHTX1SUA8ABXAZ7b4C0Gkx7fku1xeIVj3NeHP9hvL4fLWStcBYGd0CUeClExPugefnVrv2012AGSFg2EjWYHy = new MioType1456();
   protected final MioType0051 m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc;
   protected int m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx;
   protected int m$$GPj6X812sJBfU79t9w4W3WsWFNNBHNhK7vnfmNGLwvAigUyb83EmzgRjwk0bx3JZKI3OeNUYetQekwguZVpIKkqcxPj4DU1gQ;
   protected boolean m$$aULPPDDrJcA4hdWuaVQ5lP3Tlh3pmbQ5bFZMABFU7jq0Gq5m1oqhVBCDJ9k5fJMgurE9Fdbf89mHPBqw5kE0EnhdWEl9SwUYI = false;

   public MioType0797(MioType0051 var1) {
      this(var1, 0);
   }

   public MioType0797(MioType0051 var1, int var2) {
      this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc = var1;
      this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx = var2;
   }

   public MioType0051 m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40() {
      return this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var4)) {
         if (!this.m$$aULPPDDrJcA4hdWuaVQ5lP3Tlh3pmbQ5bFZMABFU7jq0Gq5m1oqhVBCDJ9k5fJMgurE9Fdbf89mHPBqw5kE0EnhdWEl9SwUYI
            && (Boolean)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
               .m$$9SSAAiwBQxpO0MZbAvVI0yxFn3XJ1qgBriaEDqcVebnPCzHCeEKJ82sb8mQIR5cXBrU1VhJImoann8XBN4ReqJlIp6pyAtoAH
               .getValue()
            && !this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1256.SILENT)
            && !this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1256.SILENT_HOVER)) {
            MioType0401 var6 = MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  (MioType0478)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                     .m$$KfjXeJ0oTj3y0Q3gprhODpRar747o2M9LxtWCzx2PjiG9gecx2wS26AJDktPGMHZgIv84UZZcQsQg5KNMy0ye0oEYvv1xoTDo
                     .getValue()
               );
            if (var6 != null) {
               var6.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                  (Float)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                     .m$$dnLveawcKhaEI95znJwr1kJzpRzHbvNTLAydhyqtol4bh29L4AAcUMHuULlT3x7k06fRdXBT6AWeSHXvGZewEzeCgdOiqq21J
                     .getValue()
               );
            }
         }

         this.m$$aULPPDDrJcA4hdWuaVQ5lP3Tlh3pmbQ5bFZMABFU7jq0Gq5m1oqhVBCDJ9k5fJMgurE9Fdbf89mHPBqw5kE0EnhdWEl9SwUYI = true;
         MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(-264121043)
            .m$$MexMEMkct87BoxnzDot71CqZxgAbPIADOHwCaQ20Gcv6BOMIiePW0HZydSXEI08gTnUH83p2rxh3VhBSwSz6x3MnFhSYAmWef(-716883930);
         MioType0380.m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ = MioEnum0743.POINTER;
      } else {
         this.m$$aULPPDDrJcA4hdWuaVQ5lP3Tlh3pmbQ5bFZMABFU7jq0Gq5m1oqhVBCDJ9k5fJMgurE9Fdbf89mHPBqw5kE0EnhdWEl9SwUYI = false;
      }

      this.m$$M08hSMBKmZRpJHTX1SUA8ABXAZ7b4C0Gkx7fku1xeIVj3NeHP9hvL4fLWStcBYGd0CUeClExPugefnVrv2012AGSFg2EjWYHy
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var4), 65L
         );
      MioContract0271.super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
   }

   @Override
   public void m$$xbuZusGWRu8ZIWlpUMHf2GgyUiMsGm6QRONpsdrHWG8l9S8gHpHIDEQbjesZMaIsAstava00bQ4dvGLq8aH0KqeExTNrsLyq8(int var1) {
      this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx = var1;
   }

   @Override
   public int m$$lPOOFWzAZf0YbhWWClYfDLv4lLZ8Zg0YGdkuPIEYMhWLe7W0q45nK5nuOE6mgSRCIJlkKXNYj4XWxbryOx5PwrJQxttyabr6s() {
      return this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx;
   }

   protected float m$$ePQGDZYgyd1c0UCswXv9a8k4oZr4Y5DyelkxDCMnd3ADu9el4lgksBvjsmw9BsoYI67FbXF8ujMvXxcKVeoeRlwfGnPs5s3uv() {
      return this.m$$M08hSMBKmZRpJHTX1SUA8ABXAZ7b4C0Gkx7fku1xeIVj3NeHP9hvL4fLWStcBYGd0CUeClExPugefnVrv2012AGSFg2EjWYHy
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182);
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3)
         && !this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1256.SILENT)) {
         if (var5 == 0 && this.m$$BpbEoSMAxaDiYqzygh8kJjgpCXwkXAH72P2TIf1dIzXjknWzBEOejJubVBVnHSq6iZW9Oecxi9CvG9EMmY3VLTZyvOvipXlfk()) {
            if ((Boolean)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
               .m$$UGwwdmpkTgu9AfaayCje7CKSW2dakz4tFdJ9EsFjNAFfsKKV9gSGad0jedj4lQAejwzUQnt8xgfJSCghBIVbzqWtEyCVTEP5i
               .getValue()) {
               MioType0401 var7 = MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     (MioType0478)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                        .m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB
                        .getValue()
                  );
               if (var7 != null) {
                  var7.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                     (Float)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                        .m$$O0i7xXNoBSIaCvSoULqbubA37OGO1MFWEt9qUQ8SQmnNbfr6DyLwX84YuChzj5z4YeE7xOCAuNwsrFAgxHBPFBfqEWhXMPPLn
                        .getValue()
                  );
               }
            }
         } else if (var5 == 1
            && (Boolean)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
               .m$$msujxkBP2PtBwq6wvQiHWqknIEowaatPsk1194WLQc1XWrsUZdMOrY31RfHBCBGhJgJRTVJUwd8F0ZYQH8SWipUhOWH9aQgVe
               .getValue()) {
            MioType0401 var6 = MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  (MioType0478)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                     .m$$uUtYNCUDiIp0QYAfPxsyoJr0SndvLweyv0Zbg1YZrNTyu1AqbcX8ht4CwP966VBgZ5WWR5joE8acXN4d67mtwY9DpC82tezZp
                     .getValue()
               );
            if (var6 != null) {
               var6.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                  (Float)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                     .m$$RYSGf3J2QhsEY2v05c3RkA0F2dGypOIdCH0ITAWYSs3oMysWn5bSRXqywEkD7mLiOX7nICZrW75RXPV4VWh9TOUyN6ogGXySR
                     .getValue()
               );
            }
         }
      }
   }

   @Override
   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3) {
      return var1 > this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
         && var1
            < this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
               + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
         && var3
            > this.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
            )
         && var3
            < this.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
            );
   }

   protected float m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(float var1) {
      return MathHelper.clamp(
         var1,
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
            + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
               .m$$2YLswMkpECx664vfnvZcPmgjbxW2nlOnBOS11cv2qyCz6hnS0nBRRXBAEFOdjzsZzbZJs7LCIlbYFGzYXdDKyDPGuN5hJZErV(712792466)
            - 2,
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
            + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
               .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
      );
   }

   protected int m$$sSY4fwbAFjkkvpwjN0A7V7rGht06HDaJM1VPxDJbEdmEzg78MhRxiIdAzVx9K3kWi1pCzb0q70SA005nkrogbvpO0B3bcm5cm() {
      return this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1256.PADDING_SHIFT) ? 2 : 1;
   }

   protected boolean m$$BpbEoSMAxaDiYqzygh8kJjgpCXwkXAH72P2TIf1dIzXjknWzBEOejJubVBVnHSq6iZW9Oecxi9CvG9EMmY3VLTZyvOvipXlfk() {
      return this instanceof MioType0074 var1
         ? !(var1.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k(306892477) instanceof MioType0844)
         : true;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1256... var1) {
      for (MioEnum1256 var5 : var1) {
         this.m$$GPj6X812sJBfU79t9w4W3WsWFNNBHNhK7vnfmNGLwvAigUyb83EmzgRjwk0bx3JZKI3OeNUYetQekwguZVpIKkqcxPj4DU1gQ = this.m$$GPj6X812sJBfU79t9w4W3WsWFNNBHNhK7vnfmNGLwvAigUyb83EmzgRjwk0bx3JZKI3OeNUYetQekwguZVpIKkqcxPj4DU1gQ
            | var5.m$$vH0N4sPpp0xNNQVSG0hVBUUKblfH3iymaekjeLT1ik499b4ok35NaWKujTUAe0P5oqjrycVTmdGLuP5VXGpQsgNvPFPgJFosd();
      }
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1256 var1) {
      return (
            this.m$$GPj6X812sJBfU79t9w4W3WsWFNNBHNhK7vnfmNGLwvAigUyb83EmzgRjwk0bx3JZKI3OeNUYetQekwguZVpIKkqcxPj4DU1gQ
               & var1.m$$vH0N4sPpp0xNNQVSG0hVBUUKblfH3iymaekjeLT1ik499b4ok35NaWKujTUAe0P5oqjrycVTmdGLuP5VXGpQsgNvPFPgJFosd()
         )
         == var1.m$$vH0N4sPpp0xNNQVSG0hVBUUKblfH3iymaekjeLT1ik499b4ok35NaWKujTUAe0P5oqjrycVTmdGLuP5VXGpQsgNvPFPgJFosd();
   }
}
