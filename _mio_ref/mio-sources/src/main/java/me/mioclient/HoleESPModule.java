package me.mioclient;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public class HoleESPModule extends Module {
   private MioType0042 m$$vD2sYUuN3OsuahlBi5Q8kHnVeFnYAdZKKSXI6kMmRcRf8YsBzs7f0etqP5SPgWxavogSIc9XNYeI1bqBnPIb8cCpKweKRWIxR;
   private MioType0042 m$$nvW5xsuaEi7448akuMchqTONwfU149AfC7r9qIcjzeUUKw5EZ4DI6Kq8Xkqijquyiyx4kKp6WKXTsPznQwcwUDHZbHCzbMuZi;
   private MioType0042 m$$ZTsHMljwgCKntg3JRHsvIgNxhikaZRF8AFfnZBYJallW8jPCflm8SqGXGiXJosMOP6bIeIuvqEjXKKOhtS1cRUOmxvxi8YTzp;
   private MioType0042 m$$v6ErgCvW51Cn0xiLpg9CoxRe4i8XOCTCgsddd6WF8O9A5aSn5h0qK3LQmoXN4gxNMyx9Cgl7QgoPZCeYKMH7kq4ql6mQMgOel;
   private MioType0042 m$$FIj2N2EfcpuwVriLlmAPM8rvNFCokjtZteaA0HNwewFGPdiNrNEsLhEKdIxyS3ctwaBST06y5OLrhU9WIRxJk347XVL0siAI9;
   private MioType0042 m$$tmn9JDPUBrqpZ8RCQpw1gtz5G252WAOqEX4qXKOqQZ9AvAk8oknj1AVjvB77sPRkvktimOS3OObJSdB4WaaK7eM0pmBjD8ngC;
   private MioType0042 m$$qyDCcTmGRw8mcPRaHI17GfkT0tUWHJia3uZZRjzSUBGLFzSyefvOvw40UOzZeBD1nL5P56wZBVKCE4SMZnImpYukHArDFYx7K;
   private MioType0042 m$$vJmtYYoWZOUOUG5qbObgK0goOJu6bTZXCVCO0HjY16fuuXXvYLOwS8yaoDebIKC1nj8HYXyynSp0yZgSfoxaVo6ucVkfT0Jq1;
   private MioType0042 m$$B4PYzKa9mXRSHoU00kJlfXAmQz62tuinyqsoWNxSf3WQlsfJ79ERKuEz1BbfpObGHW6gIgVLr2zxIbkGr8pbQa0acPkouqqNd;
   private MioType0042 m$$sh7JPFnNJTotacAgCOp2G9vj2HHibHRKHAIRMeRnWL41MurhCmf9JTaoQ6i62pxLBmQgUEguAjZBeOpq1gOSSftEfytM6Xx0Q;
   private MioType0042 m$$NzgEJFleZjhbXinmhdrMQPdrNFFIac6nslCSAUPB22l0p89c4r9DdSjFDDC6mQYMZyFhC1ChHiRWttqD4nJLCObgpsMM56Cw2;
   private MioType0042 m$$sr9VeyYLk1OtkErgYc2UZ3Q6PrTzeqkpDz1mt1z5wpvdKxFv7PZDwxU3pt4nGXqIVZlso3z4y1dIu899ClSCNYOrJi0qIe5Js;
   private MioType0042 m$$cVjijyarVNqINas1DNaJuPVD1eOLil8jsNluMpDnDm0ww5Oj9sBqjrIu7sa9O5yJDSoWiooDPG15ohRj2a5r4c6RQq6amse5E;
   private MioType0042 m$$EB5xewNqcbPmsOCZ3BVYKuTepVHsN1xRmvQBahx1x4LdV8cauyUrDfV5bFuUs5zwHL4WIdAxWSdKT9jgZwZB9avWTU6G1JBeS;
   private MioType0042 m$$NpsqFl3I24ShMVblzX7sznytWxN6WDDOQu7ac26GoAMN1ZqhmHRJ12jJAAtpRXEifFNA559EhgQzoAfexdSgIpvHUdafn9Ox7;
   private MioType0042 m$$nPAd6g18da4SGqbszCTtkIWLgezk2mkjiK2FkJtcA2bASVFTVO9M0X1BO9B6fgX9AvMrTUtNEayia3mlOXYbmKFMRkoFXtxCW;
   private MioType0042 m$$OlZN2PGZAfI1rkZXuQr94rWK3zo0vwYQLdbvTinaBY0tvoYEgOMsg0s29SVjpxh1RZtaBXl2PaNOxXCixswh1RINCjSICEp0m;
   private MioType0042 m$$ddV5SC4HtrMXgZHYNvWjbuP3oQgCWcemTXrAp3ZvuOZNjtltw9ikwSqwZ75QnaUqeASrjWFSWm6KFBsgN9saVwtU1GIpLACK8;

   public HoleESPModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      HoleESPModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @Override
   public String getInfo() {
      int var2 = 1398681691;
      MioType1494 var1 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
      List var3 = var1.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO(var2);
      int var4 = var3.size();
      return String.valueOf(var4);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      MioType1208.MioType1212 var17 = var1;
      double var10000 = var17.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
      double var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY;
      ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var23 = ((Entity)var18).getY();
      double var21 = var10001;
      double var19 = var10000;
      double var2 = MathHelper.lerp(var19, var21, var23);
      GameRenderer var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var26 = var25.getCamera();
      Vec3d var4 = var26.getCameraPos();
      int var27 = 1396976350;
      Box var5 = new Box(MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var27));
      int var29 = 1398681691;
      MioType1494 var28 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
      List var30 = var28.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO(var29);
      Iterator var6 = var30.iterator();

      while (true) {
         Iterator var31 = var6;
         if (!var31.hasNext()) {
            return;
         }

         Iterator var32 = var6;
         MioType0045 var7 = (MioType0045)var32.next();
         MioType0042 var33 = this.m$$sh7JPFnNJTotacAgCOp2G9vj2HHibHRKHAIRMeRnWL41MurhCmf9JTaoQ6i62pxLBmQgUEguAjZBeOpq1gOSSftEfytM6Xx0Q;
         Boolean var34 = (Boolean)var33.getValue();
         if (!var34) {
            int var36 = 1835204806;
            MioType0045 var35 = var7;
            if (var35.m$$PRabLOm2MAfZREQnpbM7JhBJGmJAdHEJq5R3bxaH6xDlrbP5ARPVJ1x4C5uTM37rmA2Yc7drzCdegnknl7N4dEpoMiSXsoati(var36)) {
               continue;
            }
         }

         int var38 = 1152675546;
         MioType0045 var37 = var7;
         BlockPos var176 = var37.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var38);
         MioType0042 var39 = this.m$$FIj2N2EfcpuwVriLlmAPM8rvNFCokjtZteaA0HNwewFGPdiNrNEsLhEKdIxyS3ctwaBST06y5OLrhU9WIRxJk347XVL0siAI9;
         Integer var40 = (Integer)var39.getValue();
         double var43 = var40.intValue();
         Vec3d var42 = var4;
         BlockPos var41 = var176;
         if (((Vec3i)var41).isWithinDistance((Position)var42, var43)) {
            ClientPlayerEntity var45 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var177 = ((Entity)var45).getBoundingBox();
            int var47 = 456285739;
            MioType0045 var46 = var7;
            Box var49 = var46.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var47);
            Box var48 = var177;
            if (var48.intersects(var49)) {
               MioType0042 var50 = this.m$$qyDCcTmGRw8mcPRaHI17GfkT0tUWHJia3uZZRjzSUBGLFzSyefvOvw40UOzZeBD1nL5P56wZBVKCE4SMZnImpYukHArDFYx7K;
               Boolean var51 = (Boolean)var50.getValue();
               if (var51) {
                  MioType0042 var52 = this.m$$vJmtYYoWZOUOUG5qbObgK0goOJu6bTZXCVCO0HjY16fuuXXvYLOwS8yaoDebIKC1nj8HYXyynSp0yZgSfoxaVo6ucVkfT0Jq1;
                  Boolean var53 = (Boolean)var52.getValue();
                  if (!var53) {
                     continue;
                  }
               }
            }

            int var55 = 456285739;
            MioType0045 var54 = var7;
            Box var178 = var54.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var55);
            int var57 = -303994655;
            Box var56 = var178;
            if (MioType0626.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var56, var57)) {
               MioType0042 var58 = this.m$$EB5xewNqcbPmsOCZ3BVYKuTepVHsN1xRmvQBahx1x4LdV8cauyUrDfV5bFuUs5zwHL4WIdAxWSdKT9jgZwZB9avWTU6G1JBeS;
               Color var8 = (Color)var58.getValue();
               MioType0042 var59 = this.m$$NpsqFl3I24ShMVblzX7sznytWxN6WDDOQu7ac26GoAMN1ZqhmHRJ12jJAAtpRXEifFNA559EhgQzoAfexdSgIpvHUdafn9Ox7;
               Color var9 = (Color)var59.getValue();
               int var61 = 1835204806;
               MioType0045 var60 = var7;
               if (var60.m$$PRabLOm2MAfZREQnpbM7JhBJGmJAdHEJq5R3bxaH6xDlrbP5ARPVJ1x4C5uTM37rmA2Yc7drzCdegnknl7N4dEpoMiSXsoati(var61)) {
                  MioType0042 var62 = this.m$$NzgEJFleZjhbXinmhdrMQPdrNFFIac6nslCSAUPB22l0p89c4r9DdSjFDDC6mQYMZyFhC1ChHiRWttqD4nJLCObgpsMM56Cw2;
                  var8 = (Color)var62.getValue();
                  MioType0042 var63 = this.m$$sr9VeyYLk1OtkErgYc2UZ3Q6PrTzeqkpDz1mt1z5wpvdKxFv7PZDwxU3pt4nGXqIVZlso3z4y1dIu899ClSCNYOrJi0qIe5Js;
                  var9 = (Color)var63.getValue();
               } else {
                  int var65 = 1243262413;
                  MioType0045 var64 = var7;
                  if (var64.m$$6a4b3lnLWY0u40cHZFHl5NELVM1EWHSOUnhhpbzOExpkTrcO5fI5bplnrz8t0hJm9KxiWdBjM9g9HkB3U3B88hLbkJDGk4jEy(var65)
                     == MioType0045.MioEnum0046.UNSAFE) {
                     MioType0042 var66 = this.m$$OlZN2PGZAfI1rkZXuQr94rWK3zo0vwYQLdbvTinaBY0tvoYEgOMsg0s29SVjpxh1RZtaBXl2PaNOxXCixswh1RINCjSICEp0m;
                     var8 = (Color)var66.getValue();
                     MioType0042 var67 = this.m$$ddV5SC4HtrMXgZHYNvWjbuP3oQgCWcemTXrAp3ZvuOZNjtltw9ikwSqwZ75QnaUqeASrjWFSWm6KFBsgN9saVwtU1GIpLACK8;
                     var9 = (Color)var67.getValue();
                  }
               }

               double var10;
               boolean var180;
label79: {
                  int var69 = 1152675546;
                  MioType0045 var68 = var7;
                  BlockPos var70 = var68.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var69);
                  Vec3d var72 = var70.toCenterPos();
                  Vec3d var71 = var4;
                  var10 = var71.distanceTo(var72);
                  int var74 = 456285739;
                  MioType0045 var73 = var7;
                  Box var179 = var73.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var74);
                  Box var76 = var5;
                  Box var75 = var179;
                  if (var75.intersects(var76)) {
                     MioType0042 var77 = this.m$$qyDCcTmGRw8mcPRaHI17GfkT0tUWHJia3uZZRjzSUBGLFzSyefvOvw40UOzZeBD1nL5P56wZBVKCE4SMZnImpYukHArDFYx7K;
                     Boolean var78 = (Boolean)var77.getValue();
                     if (var78) {
                        var180 = true;
                        break label79;
                     }
                  }

                  var180 = false;
               }

               boolean var12 = var180;
               MioType0042 var79 = this.m$$vJmtYYoWZOUOUG5qbObgK0goOJu6bTZXCVCO0HjY16fuuXXvYLOwS8yaoDebIKC1nj8HYXyynSp0yZgSfoxaVo6ucVkfT0Jq1;
               Boolean var80 = (Boolean)var79.getValue();
               if (var80) {
                  MioType0042 var81 = this.m$$B4PYzKa9mXRSHoU00kJlfXAmQz62tuinyqsoWNxSf3WQlsfJ79ERKuEz1BbfpObGHW6gIgVLr2zxIbkGr8pbQa0acPkouqqNd;
                  Float var82 = (Float)var81.getValue();
                  if (var10 >= var82.floatValue() || var12) {
                     int var83 = 1065353216;
                     float var190 = (float)var10;
                     MioType0042 var84 = this.m$$B4PYzKa9mXRSHoU00kJlfXAmQz62tuinyqsoWNxSf3WQlsfJ79ERKuEz1BbfpObGHW6gIgVLr2zxIbkGr8pbQa0acPkouqqNd;
                     Float var85 = (Float)var84.getValue();
                     float var10002 = var85;
                     MioType0042 var86 = this.m$$FIj2N2EfcpuwVriLlmAPM8rvNFCokjtZteaA0HNwewFGPdiNrNEsLhEKdIxyS3ctwaBST06y5OLrhU9WIRxJk347XVL0siAI9;
                     Integer var87 = (Integer)var86.getValue();
                     float var90 = var87.intValue();
                     float var89 = var10002;
                     float var88 = var190;
                     float var13 = 1.0F
                        - MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var88, var89, var90);
                     if (var12) {
                        double var91 = var2;
                        var13 = (float)(var2 - Math.floor(var91));
                     }

                     Color var93 = var8;
                     var8 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                        var8, (int)(var13 * var93.getAlpha())
                     );
                     Color var94 = var9;
                     var9 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                        var9, (int)(var13 * var94.getAlpha())
                     );
                  }
               }

               MioType0042 var95 = this.m$$vD2sYUuN3OsuahlBi5Q8kHnVeFnYAdZKKSXI6kMmRcRf8YsBzs7f0etqP5SPgWxavogSIc9XNYeI1bqBnPIb8cCpKweKRWIxR;
               HoleESPModule.MioEnum1745 var96 = (HoleESPModule.MioEnum1745)var95.getValue();
               switch (var96.ordinal()) {
                  case 1:
                     MioType1208.MioType1212 var97 = var1;
                     MatrixStack var182 = var97.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                     int var99 = 456285739;
                     MioType0045 var98 = var7;
                     Box var192 = var98.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var99);
                     int var101 = 1152675546;
                     MioType0045 var100 = var7;
                     BlockPos var102 = var100.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var101);
                     float var195 = ((Vec3i)var102).getY();
                     MioType0042 var103 = this.m$$v6ErgCvW51Cn0xiLpg9CoxRe4i8XOCTCgsddd6WF8O9A5aSn5h0qK3LQmoXN4gxNMyx9Cgl7QgoPZCeYKMH7kq4ql6mQMgOel;
                     Float var104 = (Float)var103.getValue();
                     double var106 = var195 + var104;
                     Box var105 = var192;
                     MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var182, var105.withMaxY(var106), var8
                     );
                     break;
                  case 2:
                     MioType1208.MioType1212 var108 = var1;
                     MatrixStack var181 = var108.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                     int var110 = 456285739;
                     MioType0045 var109 = var7;
                     Box var191 = var109.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var110);
                     int var112 = 1152675546;
                     MioType0045 var111 = var7;
                     BlockPos var113 = var111.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var112);
                     double var115 = ((Vec3i)var113).getY() + 1;
                     Box var114 = var191;
                     MioType1103.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                        var181, var114.withMaxY(var115), var8
                     );
               }

               MioType0042 var117 = this.m$$nvW5xsuaEi7448akuMchqTONwfU149AfC7r9qIcjzeUUKw5EZ4DI6Kq8Xkqijquyiyx4kKp6WKXTsPznQwcwUDHZbHCzbMuZi;
               if (var117.getValue() != HoleESPModule.MioEnum1745.NONE) {
                  MioType0042 var118 = this.m$$ZTsHMljwgCKntg3JRHsvIgNxhikaZRF8AFfnZBYJallW8jPCflm8SqGXGiXJosMOP6bIeIuvqEjXKKOhtS1cRUOmxvxi8YTzp;
                  Float var119 = (Float)var118.getValue();
                  float var174 = var119;
                  MioType0042 var120 = this.m$$nvW5xsuaEi7448akuMchqTONwfU149AfC7r9qIcjzeUUKw5EZ4DI6Kq8Xkqijquyiyx4kKp6WKXTsPznQwcwUDHZbHCzbMuZi;
                  if (var120.getValue() == HoleESPModule.MioEnum1745.GRADIENT) {
                     int var122 = 456285739;
                     MioType0045 var121 = var7;
                     Box var183 = var121.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var122);
                     int var124 = 1152675546;
                     MioType0045 var123 = var7;
                     BlockPos var125 = var123.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var124);
                     double var127 = ((Vec3i)var125).getY() + 1;
                     Box var126 = var183;
                     Box var14 = var126.withMaxY(var127);
                     MioType1208.MioType1212 var129 = var1;
                     MatrixStack var184 = var129.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                     Color var130 = var9;
                     MioType1103.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                        var184, var14, var130.hashCode(), var174
                     );
                  }

                  MioType0042 var131 = this.m$$tmn9JDPUBrqpZ8RCQpw1gtz5G252WAOqEX4qXKOqQZ9AvAk8oknj1AVjvB77sPRkvktimOS3OObJSdB4WaaK7eM0pmBjD8ngC;
                  Boolean var132 = (Boolean)var131.getValue();
                  if (var132) {
                     MioType0042 var133 = this.m$$FIj2N2EfcpuwVriLlmAPM8rvNFCokjtZteaA0HNwewFGPdiNrNEsLhEKdIxyS3ctwaBST06y5OLrhU9WIRxJk347XVL0siAI9;
                     Integer var134 = (Integer)var133.getValue();
                     float var185 = var134.intValue() - (float)var10;
                     int var135 = 1065353216;
                     int var136 = 1086324736;
                     float var139 = var174 + 6.0F;
                     float var138 = 1.0F;
                     float var137 = var185;
                     float var175 = Math.clamp(var137, var138, var139);
                     int var140 = 1041865114;
                     Color var15 = MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9, 0.15F);
                     MioType1208.MioType1212 var141 = var1;
                     MatrixStack var186 = var141.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                     int var143 = 456285739;
                     MioType0045 var142 = var7;
                     Box var193 = var142.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var143);
                     int var145 = 1152675546;
                     MioType0045 var144 = var7;
                     BlockPos var146 = var144.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var145);
                     float var196 = ((Vec3i)var146).getY();
                     MioType0042 var147 = this.m$$v6ErgCvW51Cn0xiLpg9CoxRe4i8XOCTCgsddd6WF8O9A5aSn5h0qK3LQmoXN4gxNMyx9Cgl7QgoPZCeYKMH7kq4ql6mQMgOel;
                     Float var148 = (Float)var147.getValue();
                     double var150 = var196 + var148;
                     Box var149 = var193;
                     MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var186, var149.withMaxY(var150), var15, var175
                     );
                     MioType0042 var152 = this.m$$nvW5xsuaEi7448akuMchqTONwfU149AfC7r9qIcjzeUUKw5EZ4DI6Kq8Xkqijquyiyx4kKp6WKXTsPznQwcwUDHZbHCzbMuZi;
                     if (var152.getValue() == HoleESPModule.MioEnum1745.GRADIENT) {
                        int var154 = 456285739;
                        MioType0045 var153 = var7;
                        Box var187 = var153.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var154);
                        int var156 = 1152675546;
                        MioType0045 var155 = var7;
                        BlockPos var157 = var155.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var156);
                        double var159 = ((Vec3i)var157).getY() + 1;
                        Box var158 = var187;
                        Box var16 = var158.withMaxY(var159);
                        MioType1208.MioType1212 var161 = var1;
                        MatrixStack var188 = var161.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                        Color var162 = var15;
                        MioType1103.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                           var188, var16, var162.hashCode(), var175
                        );
                     }
                  }

                  MioType1208.MioType1212 var163 = var1;
                  MatrixStack var189 = var163.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                  int var165 = 456285739;
                  MioType0045 var164 = var7;
                  Box var194 = var164.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var165);
                  int var167 = 1152675546;
                  MioType0045 var166 = var7;
                  BlockPos var168 = var166.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var167);
                  float var197 = ((Vec3i)var168).getY();
                  MioType0042 var169 = this.m$$v6ErgCvW51Cn0xiLpg9CoxRe4i8XOCTCgsddd6WF8O9A5aSn5h0qK3LQmoXN4gxNMyx9Cgl7QgoPZCeYKMH7kq4ql6mQMgOel;
                  Float var170 = (Float)var169.getValue();
                  double var172 = var197 + var170;
                  Box var171 = var194;
                  MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var189, var171.withMaxY(var172), var9, var174
                  );
               }
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "HoleESP";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Highlights the spots that are safe from end crystals.";
   }

   public enum MioEnum1745 implements MioContract1193 {
      NONE("None"),
      SOLID("Solid"),
      GRADIENT("Gradient");

      private final String m$$GYPyYw3vs3kn26BtBsK3teAzTPA8CsY4GSpTbc0yFRSG0psTksMeKj6YPJE0uXBYckyoZkUAD7fuwt23grpk2HTW6PPwLs1Ng;

      MioEnum1745(String var3) {
         this.m$$GYPyYw3vs3kn26BtBsK3teAzTPA8CsY4GSpTbc0yFRSG0psTksMeKj6YPJE0uXBYckyoZkUAD7fuwt23grpk2HTW6PPwLs1Ng = var3;
      }

      @Override
      public String getName() {
         return this.m$$GYPyYw3vs3kn26BtBsK3teAzTPA8CsY4GSpTbc0yFRSG0psTksMeKj6YPJE0uXBYckyoZkUAD7fuwt23grpk2HTW6PPwLs1Ng;
      }

      // $VF: synthetic method
      private static HoleESPModule.MioEnum1745[] m$$Zm27rAPagdIP8ErR5SIp8r2yTppzI6FjpinXOxrP9CyQQHlxwNRA85rqavxRjuy3OkCQv30g9HpPuHx6fIoWBRqEc2fMofYx6() {
         return new HoleESPModule.MioEnum1745[]{NONE, SOLID, GRADIENT};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private HoleESPModule m$$WrzLQXBTrdXazIAwWQn11VYlhisesPW9PJ237bL4pMYtWI9UvBWjRkMegfY4DBaolWa4mkZ36qRdjXmXaRgEj33PAmshIXakA;

      public VisibilityRule01(HoleESPModule var1) {
         this.m$$WrzLQXBTrdXazIAwWQn11VYlhisesPW9PJ237bL4pMYtWI9UvBWjRkMegfY4DBaolWa4mkZ36qRdjXmXaRgEj33PAmshIXakA = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$WrzLQXBTrdXazIAwWQn11VYlhisesPW9PJ237bL4pMYtWI9UvBWjRkMegfY4DBaolWa4mkZ36qRdjXmXaRgEj33PAmshIXakA.m$$vJmtYYoWZOUOUG5qbObgK0goOJu6bTZXCVCO0HjY16fuuXXvYLOwS8yaoDebIKC1nj8HYXyynSp0yZgSfoxaVo6ucVkfT0Jq1;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private HoleESPModule m$$AI4LEv7csfld8CoPYsPeWFre8HuhHmeGFREKE2vxdGROCvQ2QlscJDe7eU69aZ3yKPix5xHluxk2Bm5O3wjag2OWFKihOqr7N;

      public VisibilityRule02(HoleESPModule var1) {
         this.m$$AI4LEv7csfld8CoPYsPeWFre8HuhHmeGFREKE2vxdGROCvQ2QlscJDe7eU69aZ3yKPix5xHluxk2Bm5O3wjag2OWFKihOqr7N = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$AI4LEv7csfld8CoPYsPeWFre8HuhHmeGFREKE2vxdGROCvQ2QlscJDe7eU69aZ3yKPix5xHluxk2Bm5O3wjag2OWFKihOqr7N.m$$sh7JPFnNJTotacAgCOp2G9vj2HHibHRKHAIRMeRnWL41MurhCmf9JTaoQ6i62pxLBmQgUEguAjZBeOpq1gOSSftEfytM6Xx0Q;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private HoleESPModule m$$8fFlonkVchZXzgGVOKynLHKfSGg7UNGpc4rdQvN7hI0bhWcGw2BT5uw8ZdKiwcKBjniStyKE2IDz3I39zlmG3AIhB2Mz72lJu;

      public VisibilityRule03(HoleESPModule var1) {
         this.m$$8fFlonkVchZXzgGVOKynLHKfSGg7UNGpc4rdQvN7hI0bhWcGw2BT5uw8ZdKiwcKBjniStyKE2IDz3I39zlmG3AIhB2Mz72lJu = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$8fFlonkVchZXzgGVOKynLHKfSGg7UNGpc4rdQvN7hI0bhWcGw2BT5uw8ZdKiwcKBjniStyKE2IDz3I39zlmG3AIhB2Mz72lJu.m$$sh7JPFnNJTotacAgCOp2G9vj2HHibHRKHAIRMeRnWL41MurhCmf9JTaoQ6i62pxLBmQgUEguAjZBeOpq1gOSSftEfytM6Xx0Q;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private HoleESPModule m$$J2cNBp41X5MOtkix2c4UUXdh3y8tUGyHFonBJlNk40E8Jc5HgDp4SuWSdEJPOFw3ymS4Ggy3l46XuOmqPIFZdgXCXQjHc3T6g;

      public VisibilityRule04(HoleESPModule var1) {
         this.m$$J2cNBp41X5MOtkix2c4UUXdh3y8tUGyHFonBJlNk40E8Jc5HgDp4SuWSdEJPOFw3ymS4Ggy3l46XuOmqPIFZdgXCXQjHc3T6g = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$J2cNBp41X5MOtkix2c4UUXdh3y8tUGyHFonBJlNk40E8Jc5HgDp4SuWSdEJPOFw3ymS4Ggy3l46XuOmqPIFZdgXCXQjHc3T6g.m$$cVjijyarVNqINas1DNaJuPVD1eOLil8jsNluMpDnDm0ww5Oj9sBqjrIu7sa9O5yJDSoWiooDPG15ohRj2a5r4c6RQq6amse5E;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private HoleESPModule m$$sfixi6IEHouBnkRG3X15HwE7qOvUwsAwuhnJXglp54mgcT8jNEiZiVLLeEBaK6yiyYJmiKo1pi0ch0N6hI1S0m8nEmtJ0JwtC;

      public VisibilityRule05(HoleESPModule var1) {
         this.m$$sfixi6IEHouBnkRG3X15HwE7qOvUwsAwuhnJXglp54mgcT8jNEiZiVLLeEBaK6yiyYJmiKo1pi0ch0N6hI1S0m8nEmtJ0JwtC = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$sfixi6IEHouBnkRG3X15HwE7qOvUwsAwuhnJXglp54mgcT8jNEiZiVLLeEBaK6yiyYJmiKo1pi0ch0N6hI1S0m8nEmtJ0JwtC.m$$cVjijyarVNqINas1DNaJuPVD1eOLil8jsNluMpDnDm0ww5Oj9sBqjrIu7sa9O5yJDSoWiooDPG15ohRj2a5r4c6RQq6amse5E;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private HoleESPModule m$$bBhnHsqODbWhQCeTLuEFyRISVCokvBQ62Wb4zMsPHNe6gSWzrd3lY6P3i1FrhPZaBrDY7xw2Ii07KQlMi5f3gSdQAMBdSu37b;

      public VisibilityRule06(HoleESPModule var1) {
         this.m$$bBhnHsqODbWhQCeTLuEFyRISVCokvBQ62Wb4zMsPHNe6gSWzrd3lY6P3i1FrhPZaBrDY7xw2Ii07KQlMi5f3gSdQAMBdSu37b = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$bBhnHsqODbWhQCeTLuEFyRISVCokvBQ62Wb4zMsPHNe6gSWzrd3lY6P3i1FrhPZaBrDY7xw2Ii07KQlMi5f3gSdQAMBdSu37b.m$$nPAd6g18da4SGqbszCTtkIWLgezk2mkjiK2FkJtcA2bASVFTVO9M0X1BO9B6fgX9AvMrTUtNEayia3mlOXYbmKFMRkoFXtxCW;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private HoleESPModule m$$xIo1PtK0QHS3AXVhjK0MwzmFkuxmELUjOZsWiYamW2SmlLlmacw6wLSQhPTtN7OIGUsucWeGXSuNYxkopIjVrsL5hF4eHoZP6;

      public VisibilityRule07(HoleESPModule var1) {
         this.m$$xIo1PtK0QHS3AXVhjK0MwzmFkuxmELUjOZsWiYamW2SmlLlmacw6wLSQhPTtN7OIGUsucWeGXSuNYxkopIjVrsL5hF4eHoZP6 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$xIo1PtK0QHS3AXVhjK0MwzmFkuxmELUjOZsWiYamW2SmlLlmacw6wLSQhPTtN7OIGUsucWeGXSuNYxkopIjVrsL5hF4eHoZP6.m$$nPAd6g18da4SGqbszCTtkIWLgezk2mkjiK2FkJtcA2bASVFTVO9M0X1BO9B6fgX9AvMrTUtNEayia3mlOXYbmKFMRkoFXtxCW;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
