package me.mioclient;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;

public class MapModule extends MioType1768 {
   private static NewChunksModule m$$liroBwGT5hMzHCAPuZk5BgwT3CQrenMAK01xkJPP63HidLrTkuKfMsVojuQII8Qn8QdXGfgJkzfaqwiPd7dtc7NBj2eTudJqH;
   private static final Identifier m$$GBG5mtP6Q3PQu5c53v96C7EbpV6qfLdbmnN9gwAiys819rZ4lWhFXRdfKYH5XJ8hivv0mjOP7EnjmDkjV7WllG6gisVxHbNhq = Identifier.of(
      "mio", "textures/nav.png"
   );
   private static final float m$$6IHT05AcfSx9gCY3D9LdEwdkAbC0XpAYQlHk5ScgjZpKkmh32HR7Jtg3YthMoMuheNrfZSZ5MB1zq011I97AnQJZooVvg0n25 = 16.0F;
   private static final float m$$Mv617Q7EbjM3s6z6q3uFqhkw5ObPK5bv9myaqyhlmmSh1aCZAteIGFuB5TiLP9InPrn154vkIw136k1z1D7TzZkSgpiYVcPPO = 8.0F;
   private final MioType0042 m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw;
   private final MioType0042 m$$uiqgtPA5fL2omLT5D6dDOH9t2W01xPJdRxXciVVA5IFYo2XN5FkUFEuQI9HP83S5vW1Fg9BTKqk2pepawKCnSgcgFC6X1Hal2;
   private final MioType0042 m$$z5v7dslnvJpj8c3UpPJdJTtR3JYT5QRiem2zBy5Q1nTRzPRqW4yMuohXJCNyMViIexUecGAnPYTmHSh9poMUwuWfJm677cOXO;
   private final MioType0042 m$$trgu8e2zje34wO7Jnju9WR0uPxWG7CsODwivFaHrBkD31w6bpMw5yd3MEAsXNZZmyvOBJmXH1XNRQrKbQCqZlw2I3D1y5qbvZ;
   private final MioType0042 m$$4959228kzlFqhAsTzNacAD0krhtbBZa3Fdb5sts3ChLNrTsnzHeTpnPEKL7doRbtnvGsqvIatJeCGQSVvJvETFZUHYPYdeggw;
   private final MioType0042 m$$09uXVqicIXJSrVQ43iyKJWYJY7FmnzcEoo5ssftkagNYSiyVT2lgdRcWS5wd49QZyisQ2FXEjeF4LpqQEiQSr9bYoTXKYL2UD;
   private static int protectionSeed = -1009996944;
   private static final String[] g;
   private static final String[] h;
   private static final long[] m;
   private static final Integer[] n;
   private static final long[] q;
   private static final Long[] r;
   private static final Object[] w;
   private static final String[] x;

   public MapModule() {
      super(recoveredText$0(), recoveredText$1());
      MioType0394 var3 = new MioType0394(recoveredText$2(), MapModule.MioEnum1548.ARROW);
      MapModule var2 = this;
      this.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw = var2.add(var3);
      String var10004 = recoveredText$3();
      int var4 = 1117257728;
      float var5 = 76.0F;
      Float var10005 = var5;
      int var6 = 1112014848;
      float var7 = 50.0F;
      Float var10006 = var7;
      int var8 = 1140457472;
      float var9 = 500.0F;
      MioType0535 var11 = new MioType0535(var10004, var10005, var10006, var9);
      MapModule var10 = this;
      this.m$$uiqgtPA5fL2omLT5D6dDOH9t2W01xPJdRxXciVVA5IFYo2XN5FkUFEuQI9HP83S5vW1Fg9BTKqk2pepawKCnSgcgFC6X1Hal2 = var10.add(var11);
      var10004 = recoveredText$4();
      int var12 = 1117257728;
      float var13 = 76.0F;
      var10005 = var13;
      int var14 = 1112014848;
      float var15 = 50.0F;
      var10006 = var15;
      int var16 = 1132068864;
      float var17 = 250.0F;
      MioType0535 var19 = new MioType0535(var10004, var10005, var10006, var17);
      MapModule var18 = this;
      this.m$$z5v7dslnvJpj8c3UpPJdJTtR3JYT5QRiem2zBy5Q1nTRzPRqW4yMuohXJCNyMViIexUecGAnPYTmHSh9poMUwuWfJm677cOXO = var18.add(var19);
      MioType1595 var21 = new MioType1595(recoveredText$2(), Color.white);
      MapModule var20 = this;
      this.m$$trgu8e2zje34wO7Jnju9WR0uPxWG7CsODwivFaHrBkD31w6bpMw5yd3MEAsXNZZmyvOBJmXH1XNRQrKbQCqZlw2I3D1y5qbvZ = var20.add(var21);
      MioType1595 var23 = new MioType1595(recoveredText$5(), new Color(10, 10, 10, 50));
      MapModule var22 = this;
      this.m$$4959228kzlFqhAsTzNacAD0krhtbBZa3Fdb5sts3ChLNrTsnzHeTpnPEKL7doRbtnvGsqvIatJeCGQSVvJvETFZUHYPYdeggw = var22.add(var23);
      MioType1595 var25 = new MioType1595(recoveredText$6(), new Color(10, 10, 10, 100));
      MapModule var24 = this;
      this.m$$09uXVqicIXJSrVQ43iyKJWYJY7FmnzcEoo5ssftkagNYSiyVT2lgdRcWS5wd49QZyisQ2FXEjeF4LpqQEiQSr9bYoTXKYL2UD = var24.add(var25);
      MioType0042 var10000 = this.m$$trgu8e2zje34wO7Jnju9WR0uPxWG7CsODwivFaHrBkD31w6bpMw5yd3MEAsXNZZmyvOBJmXH1XNRQrKbQCqZlw2I3D1y5qbvZ;
      String var10001 = recoveredText$7();
      int var28 = 1473752668;
      String var27 = var10001;
      MioType0042 var26 = var10000;
      var26.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var27, var28);
      int var30 = 1543924813;
      MioType0042 var29 = this.m$$trgu8e2zje34wO7Jnju9WR0uPxWG7CsODwivFaHrBkD31w6bpMw5yd3MEAsXNZZmyvOBJmXH1XNRQrKbQCqZlw2I3D1y5qbvZ;
      var29.m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(var30);
      Formatting var31 = Formatting.YELLOW;
      var10001 = new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var31))
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$8());
      int var34 = -1417730453;
      String var33 = var10001;
      MapModule var32 = this;
      var32.setDescription(var33, var34);
      MioType1372 var1 = new MioType1372(this);
      var1.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(this, -294610118);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1) {
      float[] var2 = this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
         .m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo();
      if (var2 != null) {
         int var3 = MioType0910.m$$Wq6B3JdS2XOJQHdh2rmAluw80IYjK3lQFPyTarRInytdSAuvtJHZBqnCt9iL7gpaVKODhlCxEN7SrD4T3LyHaF1Z0SotkZHw9()[3];
         MioType0910.m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(255);
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         MioType0910.m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var3);
         MioType0910 var10000 = MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg;
         MioType0042 var10 = this.m$$uiqgtPA5fL2omLT5D6dDOH9t2W01xPJdRxXciVVA5IFYo2XN5FkUFEuQI9HP83S5vW1Fg9BTKqk2pepawKCnSgcgFC6X1Hal2;
         Float var11 = (Float)var10.getValue();
         float var10004 = var11;
         MioType0042 var12 = this.m$$z5v7dslnvJpj8c3UpPJdJTtR3JYT5QRiem2zBy5Q1nTRzPRqW4yMuohXJCNyMViIexUecGAnPYTmHSh9poMUwuWfJm677cOXO;
         Float var13 = (Float)var12.getValue();
         float var10005 = var13;
         MioType0042 var14 = this.m$$4959228kzlFqhAsTzNacAD0krhtbBZa3Fdb5sts3ChLNrTsnzHeTpnPEKL7doRbtnvGsqvIatJeCGQSVvJvETFZUHYPYdeggw;
         var10000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1, 0.0F, 0.0F, var10004, var10005, (Color)var14.getValue()
         );
         var10000 = MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg;
         int var15 = -1082130432;
         int var16 = -1082130432;
         MioType0042 var17 = this.m$$uiqgtPA5fL2omLT5D6dDOH9t2W01xPJdRxXciVVA5IFYo2XN5FkUFEuQI9HP83S5vW1Fg9BTKqk2pepawKCnSgcgFC6X1Hal2;
         Float var18 = (Float)var17.getValue();
         var10004 = var18;
         MioType0042 var19 = this.m$$z5v7dslnvJpj8c3UpPJdJTtR3JYT5QRiem2zBy5Q1nTRzPRqW4yMuohXJCNyMViIexUecGAnPYTmHSh9poMUwuWfJm677cOXO;
         Float var20 = (Float)var19.getValue();
         var10005 = var20;
         MioType0042 var21 = this.m$$09uXVqicIXJSrVQ43iyKJWYJY7FmnzcEoo5ssftkagNYSiyVT2lgdRcWS5wd49QZyisQ2FXEjeF4LpqQEiQSr9bYoTXKYL2UD;
         var10000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1, -1.0F, -1.0F, var10004, var10005, (Color)var21.getValue()
         );
         MioType0042 var22 = this.m$$uiqgtPA5fL2omLT5D6dDOH9t2W01xPJdRxXciVVA5IFYo2XN5FkUFEuQI9HP83S5vW1Fg9BTKqk2pepawKCnSgcgFC6X1Hal2;
         Float var23 = (Float)var22.getValue();
         float var81 = var23;
         int var24 = 1073741824;
         float var4 = var81 / 2.0F;
         MioType0042 var25 = this.m$$z5v7dslnvJpj8c3UpPJdJTtR3JYT5QRiem2zBy5Q1nTRzPRqW4yMuohXJCNyMViIexUecGAnPYTmHSh9poMUwuWfJm677cOXO;
         Float var26 = (Float)var25.getValue();
         float var82 = var26;
         int var27 = 1073741824;
         float var5 = var82 / 2.0F;
         MatrixStack var28 = var1;
         var28.push();
         float var32 = 0.0F;
         float var31 = var5;
         float var30 = var4;
         MatrixStack var29 = var1;
         var29.translate(var30, var31, var32);
         NewChunksModule var83 = (NewChunksModule)NativeBridge.module(NewChunksModule.class);
         int var34 = -496137364;
         NewChunksModule var33 = var83;
         List var35 = var33.m$$KhvDuLDvhV7dAzyARMx5jMwA1CPy3bVEY65UgXh54ymb8eqfLaDCZCpR2WAiuccxAYsejG6a5RZnDAWnXkPg45ugITrzjh9GC(var34);
         Iterator var6 = var35.iterator();

         while (true) {
            Iterator var36 = var6;
            if (!var36.hasNext()) {
               NewChunksModule var85 = (NewChunksModule)NativeBridge.module(NewChunksModule.class);
               int var47 = -2116542054;
               NewChunksModule var46 = var85;
               List var48 = var46.m$$0pdw4D1OAWs932DrRcMA36yupY0JvYrVMOVgdEhaPQ6aiOk1SYRYGlJ1CczLWqVPseV88QPHqo2mRjWipktbeg0VXtIxXOiA4(var47);
               var6 = var48.iterator();

               while (true) {
                  Iterator var49 = var6;
                  if (!var49.hasNext()) {
                     MatrixStack var70 = var1;
                     var70.pop();
                     MioType1636.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                        (int)this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                           .m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(),
                        (int)this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                           .m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(),
                        (int)var2[0],
                        (int)var2[1]
                     );
                     MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
                     MioType1636.m$$u3oNiiYo1UunB9vBY6XHFmZT8RcQ1bPnFA59U0IqEVoG4sDVFePecTU21zpWNJxlnGmjsND7NZd7bfCGw80aA2fuwgmfEM1F0();
                     float var74 = var5;
                     float var73 = var4;
                     MatrixStack var72 = var1;
                     MapModule var71 = this;
                     var71.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var72, var73, var74);
                     return;
                  }

                  Iterator var50 = var6;
                  MioType1417 var76 = (MioType1417)var50.next();
                  int var52 = -1622621870;
                  MioType1417 var51 = var76;
                  ChunkPos var54 = var51.m$$GAKHm2NugJNPNw1wKg2Q1im4mepRBoLyarOnQVEFqF5xQUwTzo69tu7WZAHFEeT5Vbavdp7mScfvUfV8HjgWZbKZoFDbwpIcc(var52);
                  MapModule var53 = this;
                  if (var53.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var54)) {
                     int var56 = -67791929;
                     MioType1417 var55 = var76;
                     MioEnum0792 var86 = var55.m$$b26jmEY3qOAG0mvrcN1deoOAdogJ63RBSWvJIOCJ0GdtbqWjv8qCxB7MFqwlT2pRyrgXkPksXIjCBb5oTgQZS8mwqtgJLVww5(var56);
                     NewChunksModule var58 = (NewChunksModule)NativeBridge.module(NewChunksModule.class);
                     MioEnum0792 var57 = var86;
                     if (var57.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var58) != null) {
                        int var60 = -67791929;
                        MioType1417 var59 = var76;
                        MioEnum0792 var87 = var59.m$$b26jmEY3qOAG0mvrcN1deoOAdogJ63RBSWvJIOCJ0GdtbqWjv8qCxB7MFqwlT2pRyrgXkPksXIjCBb5oTgQZS8mwqtgJLVww5(var60);
                        NewChunksModule var62 = (NewChunksModule)NativeBridge.module(NewChunksModule.class);
                        MioEnum0792 var61 = var87;
                        Color var77 = var61.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var62)[0];
                        int var63 = 1048576000;
                        var77 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var77, 0.25F);
                        int var65 = -1622621870;
                        MioType1417 var64 = var76;
                        ChunkPos var79 = var64.m$$GAKHm2NugJNPNw1wKg2Q1im4mepRBoLyarOnQVEFqF5xQUwTzo69tu7WZAHFEeT5Vbavdp7mScfvUfV8HjgWZbKZoFDbwpIcc(var65);
                        Color var69 = var77;
                        ChunkPos var68 = var79;
                        MatrixStack var67 = var1;
                        MapModule var66 = this;
                        var66.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var67, var68, var69);
                     }
                  }
               }
            }

            Iterator var37 = var6;
            BlockPos var7 = (BlockPos)var37.next();
            ChunkPos var8 = new ChunkPos(var7);
            ChunkPos var39 = var8;
            MapModule var38 = this;
            if (var38.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var39)) {
               MioType0042 var40 = ((NewChunksModule)NativeBridge.module(NewChunksModule.class)).m$$lAfeEhcVSNUXARyMQi16QmHFHCOmGUhFzxYcTg8YLan9Or2poPBaExT1cvflSMBIqc2BFUwWJqdKtq8DWZcLgzl5XPIYwCsip;
               Color var84 = (Color)var40.getValue();
               int var41 = 1053609165;
               Color var9 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var84, 0.4F);
               Color var45 = var9;
               ChunkPos var44 = var8;
               MatrixStack var43 = var1;
               MapModule var42 = this;
               var42.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var43, var44, var45);
            }
         }
      }
   }

   @Override
   public float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW() {
      float[] var10000 = new float[2];
      MioType0042 var1 = this.m$$uiqgtPA5fL2omLT5D6dDOH9t2W01xPJdRxXciVVA5IFYo2XN5FkUFEuQI9HP83S5vW1Fg9BTKqk2pepawKCnSgcgFC6X1Hal2;
      Float var2 = (Float)var1.getValue();
      var10000[0] = var2;
      MioType0042 var3 = this.m$$z5v7dslnvJpj8c3UpPJdJTtR3JYT5QRiem2zBy5Q1nTRzPRqW4yMuohXJCNyMViIexUecGAnPYTmHSh9poMUwuWfJm677cOXO;
      Float var4 = (Float)var3.getValue();
      var10000[1] = var4;
      return var10000;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChunkPos var1) {
      MioType0042 var3 = this.m$$uiqgtPA5fL2omLT5D6dDOH9t2W01xPJdRxXciVVA5IFYo2XN5FkUFEuQI9HP83S5vW1Fg9BTKqk2pepawKCnSgcgFC6X1Hal2;
      Float var4 = (Float)var3.getValue();
      double var10000 = var4.floatValue();
      MioType0042 var5 = this.m$$z5v7dslnvJpj8c3UpPJdJTtR3JYT5QRiem2zBy5Q1nTRzPRqW4yMuohXJCNyMViIexUecGAnPYTmHSh9poMUwuWfJm677cOXO;
      Float var6 = (Float)var5.getValue();
      double var9 = var6.floatValue();
      double var7 = var10000;
      var10000 = Math.hypot(var7, var9);
      long var11 = 4625196817309499392L;
      double var13 = var10000 / 16.0;
      int var2 = (int)Math.ceil(var13);
      ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ChunkPos var17 = ((Entity)var15).getChunkPos();
      ChunkPos var16 = var1;
      return var16.getSquaredDistance(var17) <= var2 * var2;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, ChunkPos var2, Color var3
   ) {
      GameRenderer var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var8 = var7.getCamera();
      Vec3d var4 = var8.getCameraPos();
      ChunkPos var9 = var2;
      float var10000 = (float)(var4.x - var9.getStartX());
      int var10 = 1073741824;
      var10000 /= 2.0F;
      int var11 = 1090519040;
      float var5 = var10000 - 8.0F;
      ChunkPos var12 = var2;
      var10000 = (float)(var4.z - var12.getStartZ());
      int var13 = 1073741824;
      var10000 /= 2.0F;
      int var14 = 1090519040;
      float var6 = var10000 - 8.0F;
      MatrixStack var15 = var1;
      var15.push();
      float var19 = 0.0F;
      float var18 = var6;
      float var17 = var5;
      MatrixStack var16 = var1;
      var16.translate(var17, var18, var19);
      int var20 = 1090519040;
      int var21 = 1090519040;
      MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var1, 0.0F, 0.0F, 8.0F, 8.0F, var3);
      MatrixStack var22 = var1;
      var22.pop();
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, float var2, float var3) {
      MatrixStack var6 = var1;
      var6.push();
      float var10 = 0.0F;
      float var9 = var3;
      float var8 = var2;
      MatrixStack var7 = var1;
      var7.translate(var8, var9, var10);
      MioType0042 var11 = this.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw;
      if (var11.getValue() == MapModule.MioEnum1548.DOT) {
         int var12 = -1082130432;
         int var13 = -1082130432;
         int var14 = 1065353216;
         int var15 = 1065353216;
         MioType0042 var16 = this.m$$trgu8e2zje34wO7Jnju9WR0uPxWG7CsODwivFaHrBkD31w6bpMw5yd3MEAsXNZZmyvOBJmXH1XNRQrKbQCqZlw2I3D1y5qbvZ;
         MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               var1, -1.0F, -1.0F, 1.0F, 1.0F, (Color)var16.getValue()
            );
      } else {
         MioType0042 var17 = this.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw;
         if (var17.getValue() == MapModule.MioEnum1548.ARROW) {
            int var18 = 1028443341;
            int var19 = 1028443341;
            int var20 = 1065353216;
            float var24 = 1.0F;
            float var23 = 0.05F;
            float var22 = 0.05F;
            MatrixStack var21 = var1;
            var21.scale(var22, var23, var24);
            RotationAxis var10001 = RotationAxis.POSITIVE_Z;
            float var10002 = MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
            GameRenderer var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
            Camera var26 = var25.getCamera();
            float var28 = var10002 + var26.getYaw();
            RotationAxis var27 = var10001;
            Quaternionf var30 = var27.rotationDegrees(var28);
            MatrixStack var29 = var1;
            var29.multiply(var30);
            float var4 = MioType0910.m$$Wq6B3JdS2XOJQHdh2rmAluw80IYjK3lQFPyTarRInytdSAuvtJHZBqnCt9iL7gpaVKODhlCxEN7SrD4T3LyHaF1Z0SotkZHw9()[3];
            MioType0042 var31 = this.m$$trgu8e2zje34wO7Jnju9WR0uPxWG7CsODwivFaHrBkD31w6bpMw5yd3MEAsXNZZmyvOBJmXH1XNRQrKbQCqZlw2I3D1y5qbvZ;
            int var5 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               (Color)var31.getValue(), var4
            );
            MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               m$$GBG5mtP6Q3PQu5c53v96C7EbpV6qfLdbmnN9gwAiys819rZ4lWhFXRdfKYH5XJ8hivv0mjOP7EnjmDkjV7WllG6gisVxHbNhq,
               -128,
               -128,
               0.0F,
               0.0F,
               256,
               256,
               256,
               256,
               var5
            );
            MinecraftClient var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            BufferBuilderStorage var33 = var32.getBufferBuilders();
            Immediate var34 = var33.getEntityVertexConsumers();
            var34.draw();
         }
      }

      MatrixStack var35 = var1;
      var35.pop();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void g() {
      w[0] = "2\u001e1\u00077q<\u0017v\u000f0jq\u0016;NnI\u0011!k0m\u007f\u001a\u0011&\u001dm'mIw\u0001\u0012d5\u000bK$\bql>W-\u0016n-\u001cl$-w&6S\t7S\u0005\u000bt\u001f\u0004pg\u0013/\u0019jv\u001b\u0017-;?K+/Y^\u001fu\u0010\u0018{\u001a\u0018,\u0005(G/\u0006N\u0016#&,\u0017U\u0010C)\r/f2\u0014x#:";
      w[1] = int.class;
      x[1] = "java/lang/Integer";
      w[2] = ")IE\u0007v(\"FTH\u000b01A]\u0001";
      w[3] = void.class;
      x[3] = "java/lang/Void";
      w[4] = "2?dj\u0000U<6#b\u0007Nq7n#(jlk\bA\u0001X\rb\u0004BYY1\r3o\u0007\t*c>K>Y\u00136(U\rVj2\u00011\u0013t16.\u007f]n\u001c5(u\\\f\u001452c\u0007Q\u0017\u0017\u0004U\u0007Ogo;`#\u000f<\u0011}W\\\n.\t}M*Jg\u001b%F;I\u0007.'D\f\u000eh6rQ1";
      w[5] = "G\u0014aY\u0013nI\u001d&Q\u0014u\u0004\u001ck\u0010\u00024{9{xIiD\u00146\r\u000bd{\u0016\u001bF\u0010Ve\b+~4J]:\fd0HM$6\f*Hd9\u000bD\u00100s=\u007ffMPS#&@?[KC\u0016E7R\u0013;\u001b\u0007Bm\u001a\u0018\"@NwX\u001c}\u0006>me\u0013\u001bMCok%\u001a\u0005\u0010rOE\u000bs\t";
      w[6] = "/\u001b\u001e=\\:$\u0014\u000fr=4/\u001f\u000b(";
      w[7] = "U8\u001cu\u0003\u0010^7\r:k\u0010P8\u001e";
      w[8] = float.class;
      x[8] = "java/lang/Float";
      w[9] = "\u0019=%,UE\u00174b$R^Z5/eOp\u0010\u000f\\qv^;\u000fa\u001bXX\u0019 x\"\nY?2a%\b@\u000e\u0012=2\u0004S7\u0000m4l\u0012F\u001f]\u0011\u0005k-\u000eoqIF\u00162d\u0010S\u001e#\u001a;qSZ\u0001mx\u0002\u000e\u0018#la\u0004PeB>X\fEkM\u001cY3qBM\u00029;[e\u001e.M\u0014t";
      w[10] = "],s\u0003\u0014Q],d_\u0018^GgdA\u0018K@\u00166\u0014K\u000b";
      w[11] = boolean.class;
      x[11] = "java/lang/Boolean";
      w[12] = "c-\bY{Lc-\u001f\u0005wCyf\u001f\u001bwV~\u0017HB.\u0012";
      w[13] = "\u0015vw\u001c?V\u000b~mSXW\u001ae`\t~Q";
      w[14] = "@:f\u0003\u007f,N3!\u000bx7\u00032lJsvL\u001b}\u0002F\u0005G0!\u001f\"\u0014oj\u001b:|\u0013`\u0017/&w\u001a}\u000b'^c\u001b@o>;#\b_1#\u0019b\u0013Cg=\u0016#\u000ejf\u0001\u000f\"9G\u0012~\u0018D\tG\u0005+\t rJ\u001b\u001e(qvF\u0012\u001b,l0\u001e\t\u0018!^\u0002\u001b/\u0000)T\rK\t\u0003+Y";
      w[15] = "L\u000eCC\u0012\\R\u0006Y\fp@U\u001b";
      w[16] = "\\\u00163ld^R\u001ftdcE\u001f\u001e9%bv\\\u001bvd8g]4Jg|\u0007d<\u007fuBah\"WYDe}\u0010/RUu\u00031NXh\u0006\b0gU9]S\u0011LwaS\u0000\"dF9\u0002\u0005FjU?Tv2l[<bY'Z3i|xDU2ugI7DC@\u0001z=|KI{\u0006\u0014swI";
      w[17] = "\u0010/\u0001Z1t\u001e&FR6oS'\u000b\u0013\nwD:FpkK\u0018\u000ez\u00007l\u001e?kt\u0017w\n?k}\u001fk$\u0013_N\u000eq,\u001dcQiV\n$YZ=]'\beuiII\u0006}V\u0016,J<\u001b{0L\u0019!]@\f]\u001axhv\u001ex\u0012\u000bd^\u0001\u007f3\u0005\u0018s\u0011PH\u0006[n=i>\rvB\u0001";
      w[18] = ".\u0004\u0004p\u0003,3\u0011\\RB!+\u0017";
      w[19] = "Q\u0002%\u0015:8$/8\u0000b\u001ae\" \u0006w";
      w[20] = "\u00103\u001f\u0010]r\u00103\bLQ}\nx\bRQh\r\t_\u000f\b/";
      w[21] = "\u000bc=[Oc\u000bc*\u0007Cl\u0011(*\u0019Cy\u0016Y~M\u00119";
      w[22] = "l\u0013\u0019ZtIn\rP%kGw\u0004\f\u001awIm\u0007";
      w[23] = "DgS\u0014\u001e\"DgDH\u0012-^,DV\u00128Y]\u0013\u000fJ|\u000eaK[\u00008u6\u0012\u0003K";
      w[24] = "iG\u001e]MIiG\t\u0001AFs\f\t\u001fASt}^F\u0019\u0019";
      w[25] = "\u000f#j\u007fd\u000b\u000f#}#h\u0004\u0015h}=h\u0011\u0012\u0019-`9";
      w[26] = "gVq\u001b\u0007qeH8d\u0018\u007f|Ad[\u0004qfBu";
      w[27] = "\u000ey\u00138)\u0019\u000ey\u0004d%\u0016\u00142\u0004z%\u0003\u0013CP#s";
      w[28] = "(t\u0014t?{(t\u0003(3t2?\u000363a5NWnd";
      w[29] = "\"zq\u0006Y!)u`I:,<s";
      w[30] = double.class;
      x[30] = "java/lang/Double";
      w[31] = "JMGn-\u0011ABV!G\u0012UN]j";
      w[32] = long.class;
      x[32] = "java/lang/Long";
      w[33] = "\u000e\u0013'!\"Z\u000e\u00130}.U\u0014X0c.@\u0013)a6y\u0003";
      w[34] = "h\nAP\u0016nf\u0003\u0006X\u0011u+\u0002K\u0019:Br*\nQ47J\u0002*\u000e\u0013Fj\u000b>[193(\u000bV\u0006PwX\u0018IJog\u001c\u0007k6DK\t\tz=NGX\u001aW=N]+\bW\u001eRv\u000e;z>V@\u0018\u0006\u00052HT\r\u0004|567\b\u0007kIXq?%Q\u0018g1:Xp3dQV*p>";
      w[35] = "\n3jT\u000b#\n3}\b\u0007,\u0010x}\u0016\u00079\u0017\t,NU";
      w[36] = "8;tmY94ep\u000e\\otl53\t%\u0005D\r?g(5H\u0011D\u0006%\u00049$Ut\u0004:Yv0Z2i}\u0002v\u00021#cx`x:?|%?r}\u0013e$?r\f5i*pH\u001c\u001cj\u001aO[\u0018\u0007[\u0007p\bz%WyE\b &:qW\u0002\ba{\u00157f\n;_5BEs?MH7\u00063#6ymXs`\u0007(2\u0005 8}$l\u0001C";
      w[37] = "\u0006$!?t:\nz%\\qlJxy\u001be&\ntM\u000eW};Jzg)\u0002_if9ky\u001c(m\u0002[p\u0003uCaQ>\\FG\u001e^\u0012*XZdP\u00118S!2.>_(t\u0005z-Y#w\u000er)^U&\u0013S'\u001egQeF\u0019\u001eEd7Y\r[Vp-v \u0002dl\u001co\u0005!&\u001df. \u0018j#'d1\n\u0018$cd;W)~=$xf\"q>k,\u0019!\"=/@";
      w[38] = "\u0011*\u0011\u001f\u000b@\u00107\u0013\\3IG6oE\u000f\u001cH:\u0015IQ\u0018+:S\u0019P@Q6\r\u001d3";
      w[39] = "D&\u001b\u0004\u000feE-\u001e\rlxVs|/=v(bF3\n|\u001a<I\u000f\r`4\u000ey\n g&1\u001c\u0002\u0011'6\u0014y\u0013 {\u00026X\u0010%V\u0015\u001aYT\ra\u0007\r\u0018\u0012Ub\u0011\r\u00110\tX1\u000ebW7aE\"A0\u0006p=\u0004Q6<D :f\u0004\u000fO\u0001\u001aG6\u0010F\u0014![PS[0>eoS#\u001b$Q\u0004\u0016p\u000b` _P!\u0019d[\u0011\u001cd@_";
      w[40] = "-{$Bq832&@Ib,v\"X%Px;y\u0004q\u0007|qrZ2i<k}DI";
      w[41] = "j\b!DS\u001cd\u0003/D)\u001d6\u001am|\u0015\u0010$\u0013v\u000eJ\u0010#\u0015\u0011";
      w[42] = "\u001d-\u001216XF*\bnF\u001eK159=\u000e\\,\u0001('\u0002@MCn&\u001bTs\u0002$7\t&tF$=T\u0017.\u0018d~e\u001c!\u001b+*\u001a\u001fr\u0018oF";
      w[43] = "m]\u0012L_I,\u0017\u0003^-\t>\u0003\u000f_j\u0019W[\u0019MT\u0010%\u0004\u0019JRwm]\u0012L_I,\u0017\u0003^-";
      w[44] = "\u000f'Jl[\u0016]~Pyd\tTces\u0018\u0013nxav\u0003\u0001N\u001f\u0016-\u0014\u0013\u0003.LsTP2\"T\"\u0001\u0013\\bN-\u001fh";
      w[45] = "l>T^&r8&\u0005\u001cEnn$\f\u0006)\\9cTY}\u000bla\u0012\u001f4y:&\u0003QE";
      w[46] = "lN\u0005\u0016\u001cVh_\u0015\u001avuNJ)v\u0017LeQE}K\u001etr'cI~SU\u001c\\\u0013\u001f7r\u001fU\u0007\u001fSrBG?|{l(\u001a\t~C\u007f\u0011L\u000bCH\f\u0012\u001b8JDU7]:]S]%{.\\UbIm2BJ\r\u001a]\u0004I6q\u001fz&ad\u000b)|6L@u\b\u001e6Wj~8'\u0013Z3\u000fB\u001f\rXrMx\u001eIWq\u0003ID\u0017\u001722";
      w[47] = "y-z5^\u0007w.mg!_<<Cm_vmTLsAd/|I\u007fPsJUp0C\u007foY9FyK+z^@p\u0004-Mo]A\u0007,aeg\u0011Wi~DdmqB[xW\u001beYq}fJJYA{`Cu.y=Ws\\\\Y_kqYH\u007f<0\\UQLz\u007fCZ!_K\r\u0018\u0005`k1<B[ (\u0000dX\u0004o/~d_Yn\u0010";
      w[48] = "\u0015&G9Fa@f\u000ftv;Ss\u0017>H<\u001a\u0012,?\u000f\u00196\u0010Ea\b$\u0014\u0019Dh\u001b98\u0016\u0011c\u0019\u001cAd'N-\u0001\u0001\u001d<C=\u001cG\u0010\u0011x\u001c' =\u00034\u000f\u0015\u000f\u0015BA8'\u0000;!>\u000e\u0004\u000e%\u0012T\u0015\u0006\u001c$-E\u0014\u001555@c*1&\r&4\u0013!\u0006#\u0012F2\u0000\u0000 @\u0004Oa\u000f$L5\u0015?Og}oG$\u00103Mt\u0012g\u0018_";
      w[49] = "P:II[jH9\t\\1m^e\u00156RtW8\u0010\tP<PvqUCb\u000feNW\u000beA\u0004";
      w[50] = "H\t\u007f\u000ehh\u001aPe\u001bWh\u001cUg\u001d\u0010xu\fa@2m\u001bL{O,\u0016H\t\u007f\u000ehh\u001aPe\u001bW";
      w[51] = "\u0010$kN#l\u0010#6O\u001cs\u00050/X`u\u0003]dS,*\u0003:jX\"*y";
      w[52] = "ihu\u0015Q\rhcp\u001c2\u0010{=\u0012>c\u001e\u0005,(\"T\u00147r'\u001eS\b\u0019@\u0017\u001b~\u000f\u000b\u007fr\u0013OO\u001bZ\u0017\u0002~\u0013/x6\u0001{>8T7ES\t*Cv\u0003\u000b\n<C\u007f!W0\u001c@\fFi\thl/!X\u0018\u0010J?'b,\rt\b\u0015Q',T)'N.9o5A\r3\u001dp\u000b~\u0002\tfa-\u0003\u0003\rlmNA\f\u0014,`%\u0004_\u0004h\u0011%\u001cM\u001f/l4\u001c[\nW+\"\u001cM\u0019((q\u001f\tu";
      w[53] = "0\u0015yf_.1\u0011sj<6m\u0015(qP\u0004:Sy.\rS:\u0005*iP,9V)-<";
      w[54] = "j\u001e' EZf@#CJMv|r'XM\n\u001ep<\\GxAp;Z ";
      w[55] = "Q]!\u0011r\u0000PY+\u001d\u0011\u0018\f]p\u0006}*[\u001b!Y,}\\Z \u0004j\u0013\u001c@/\u001a\u0011@\u001a\u0011u\u001a\u007f\u0000\u0000\u001eka,\u0006QDk\u000fl\u001c^Z\u0010[}\u001f\u001eMoX.\u001cZ!";
      w[56] = "u(DCHym+\u0004V\"ugn\u001b@\"vdr@]\u001dt,u\u000e<Agr*\u001d\u0003C/ud|_Pq*wC]\u0018vd\u0016";
      w[57] = "#l\u001b\n7o\"h\u0011\u0006Tw~lJ\u001d8E/.\u0016Cj\u0012.k\u001a\u001f/|nq\u0015\u0001T/h O\u0001:or/Qzii#uQ\u0014)s,k*@8pl|UCks(\u0010";
      w[58] = "T\u000506[:\u0006U)i7oZC+7[]\f\u0006wo\t\n\b\u0001*+FaMR:o7";
      w[59] = "\be??\u001d5\u0014#c3$+\u0002`h-E6\u0003Pl>^<\bg\u0001l_a\u0000go,En\u001e\u001co+Ai\u0019&\u007f!Zke";
      w[60] = "\u0010(B(MLU{Rl<BBjC4Pp\u001f-\u0019c<\u001e\u0010fXb\rDN&\u001bS";
      w[61] = "\u000f\u0013d\b4\u001a\u0001\u0010sZKBJ\u0002&H'XZb'w\u0002x\u001d\u001f%\n\u0007]<E[yp\u0019\u0017Sfase\u0018\u007fdn\u000e`8Ar}+N>w Y*`\u0005\u0017Ea\u0011v)J\\\t\u0000L\u0014jAI\u0015\u007f\u001dC@\u0000{~>ngWqB<LAQ3D\u001aDs_sy6R_@\u001b`\u0007g\"0r\u0018\u0016U/\u0001(FV\u0016\u001eY2\u0019\u0019\u0011`Y5D\u0018.";
      w[62] = "\u001b)V.\u0002fIpL;=vBvZ,cqBl^P\u0000c\u0016tH>@y\u0019j3";
      w[63] = "+5'yn\u001e}r67\u001f\t)p9`s;~6h6$l~`;xs\u0013}38<\u001f";
      w[64] = "y\u0005tx\u000eTeVhs4WrDsvXe!\u0000-,\t2%\u0002soF\fdHb}4\b%Xmc\nIoI\u007f\u0011R\u000fxQ)wN\\dZ\u0013";
      w[65] = "\u0014\u0000lhe\u0003\u0015\u000bia\u0006\u001e\u0006U\u000bCW\u0010xD1_`\u001aJ\u001a>cg\u0006d(\u000efJ\u0001v\u0017kn{Af2\u000e\u007fJ\u001dR\u0010/|O0E<.8g\u0007W+o~?\u0004A+f\\c>a(\u0015;]\u0007\u0015\u00046\\l\u0016m\"&ZV\"p\u001c\u0011he)Q<0Zz D\u0007,<9=`\u0018\u0012\u00036\u0007\u001b\t4~7\u0003\u0011\u0005W>}KO\u00029~gDQyjx6\u001eQ\u0017*b9\u0000*C;ay\u0017U@hb={";
      w[66] = "Lv}\u0002\\\r\u001965OlW\n#\bv/rC5\u0001B\u0003p`W\u0001@UMe`}fUSC3\"R\u0014hlh\u0003N\u0005Hai\u001ea!|_AzO5oYS5XR\u0003Zrx`>{fA\nR0\u000fxe.A\u0000J\u0019j\u001cT\u0002L{a\u0019\u000f,PIP\u0015U/`AA\u000bU\u0013Jgd,?U\rVtv\u000e\u000fS\u00167G\u0000RS]~,E\u0001C\u0019\u000f";
      w[67] = "\u0014\r7\u007f\u0002l\nD5}:6\u0015\u00001eV\u0004GEh?\u0004S\u001f\u0006.?\\7\u0016\u0001l\u007f:";
      w[68] = "P\f\u0000@xV\u0015_\u0010\u0004\tX\u0002N\u0001\\ejR\b\\\u00057=P\f\u0000@xV\u0015_\u0010\u0004\t\u0004PB\u001a\n8^\u000e\u0002Y;";
      w[69] = "\u00162&\u001a\u0019\"\u0007v&Wa-\u001av&\u0001\r\u001fM0wZYH\u0018l~Y\u00021Lt/\u001ba";
      w[70] = "_\u0004f\u001fvNQ\u000fh\u001f\fI\u0007\u001d\u0010J|UnVj\u001bo\u0012\u0015\u0018&^6)";
      w[71] = "5G\r<4B4C\u00070WZhG\\+;h?\u0001\rth?dU\u00047*\u0007t[]>W\u0005iYC (\u0006:Z\u0007L";
      w[72] = "AKz]\u0005)@OpQf1\u001cK+J\n\u0003K\rz\u0015]TK[)R\n+H\b*\u0016f";
      w[73] = "l\u0002n(Q\rm\u000b8}.\u0010c\u0014>vB\"7Yb(\u001eub\u00198l\u0016J|P:n.";
      w[74] = "6*\u001ds\u0001\u000fl2\u0013}|Q51\u0012H\u001dI)\u000b\u001aN\u001bH83\u0010\u0002\u0019HkjG:\u0007J*(}a\u000eQn6BcFV W";
      w[75] = "p?\u001e\t\n(5l\u000eM{&\"}\u001f\u0015\u0017\u0014\u007f:EL{zpq\u0004CJ .1Gr";
      w[76] = "y'Y\u0013\u0017\u0014br\u001a\u001b{A>:\u007f<*O@+E \u001dEruJ\u001c\u001aY\\Gz\u00197^Nx\u001f\u0011\u0006\u001e^]z\u00007Bj\u007f[\u00032o}SZG\u001aXoD\u001b\u0001B[yD\u0012#\u001eaYGaD X-kB#\u0011IUMR%+}Hse\u0017\u0018viSD%\u0007\u007f|hXCDbXwf|\u0012\u0019h.\\A\u001c\u001a\u007f|#\u0010\u0000\u001c\"k\\A\u0017Kp\u0016";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Map";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "minimap";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Pointer";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Width";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Height";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Background";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Outline";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "PointerColor";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "\u0001Primarily used for NewChunks";
   }

   static {
      String[] var29 = new String[]{
         "\u0000\u00e23\u00b0V\u00d0B",
         "\u009c\u00e7\u0007",
         "(\u00eel\u00fb\u00e5\u000bX(\u00e7\u00ba",
         "\u0080\u00d5#VT\f\u0002",
         "q/\u00f7\u00d5~",
         "%\u00f0&\u00a3\u00c6\u00fcf\u00d0*i\u00ee\u00f8\u00be\u00d7R\u00e3",
         "\u00f7\u00b8,\u00a0\u0016\u009b\u00e3",
         "n\u009fb",
         "'\u0097\u00b7\u00c1\u00a7\u001dF\u0087\u0098\u00cd\u00d2\u009a\r\u00ed\u00d8T\u0095\u00c1j\u009a?\u0012\u0017\u00c8\u0013GiX\u00fd",
         "\u00e5\u00cd\u0094\u0017\u00be\u001d",
         "p\u0084=|\u0097Iz\u00a3\u001c3n\u00f5",
         "/qK\u0003\u00a7ED"
      };
      g = var29;
      String[] var30 = new String[12];
      h = var30;
      long[] var31 = new long[]{
         5108491747076195925L,
         -8791483723690242364L,
         1235896168866434065L,
         -480209160257013441L,
         5396822463878409794L,
         9115896261292152251L,
         7975211808317285771L,
         -365332385151343886L,
         7626754215152331440L,
         -3662077333323209662L,
         -2744521247631104436L,
         6715468475805484794L,
         5483389235266714918L,
         -6192418436132626492L,
         -1719308804858495656L,
         -6397968380172391803L,
         3930465665820972521L,
         -761269524804288998L,
         -3838415791284338834L,
         5509193276552628796L,
         7940406040696728965L,
         3607777161241458144L,
         1966802621551191196L,
         -4901520272859492623L,
         6548688061421440992L,
         -3069537149559351726L,
         8310851582167709165L,
         -4759563251136600383L,
         8977011853589959115L,
         1526098482431118095L,
         6311881083533433517L,
         -1387038673146359291L,
         -7345509872841821855L,
         -2411499049517361347L,
         -6911562379024465525L,
         6328073088117369173L,
         2043587360083513923L,
         -5749609057377533851L,
         -7429100843063852134L,
         -1817516747588852303L,
         -1129247433661913120L,
         -9127923343936691879L,
         2669704261382406316L,
         7005130114816541400L,
         742868462397825592L,
         7567207368970627576L,
         7873994783467757149L,
         6780894523595713549L,
         7649747263934287651L,
         -2044723554188823L,
         4848599801660842528L,
         -6968527459759194428L,
         5702386891893988786L,
         -4406571520900402954L,
         -1496159762193802200L,
         -8431004163089289165L,
         687586027979697487L,
         -4392542119574141543L,
         3606075393993806903L,
         -1104587158848325566L,
         8690294533147097533L,
         -5385715088837709326L,
         -5227344792649684926L,
         -8277282763338648226L,
         -758810821606193769L,
         -8055749606723684455L,
         5159216342841583806L,
         3350447737192522770L,
         3075344867716782912L,
         -5508325118385297469L,
         -5452196594658469040L,
         -7172249584334509669L,
         4287819810451845418L,
         -2254340786184307035L,
         -2860984048791666652L,
         -6771941933857801063L,
         -1138240984772774075L,
         -1432724735578231808L,
         4313412709184748042L,
         -1726453602273223794L,
         -9062404053412170657L,
         7929852196010454167L,
         -7274453831208027370L,
         -7836849603364236026L,
         -1007016372025782697L,
         3625846741964379194L,
         2307737477564354578L,
         -2204537422585149479L,
         -3690190585354998903L,
         -3294528576870279213L,
         8775123432282736362L,
         -3485394237640789485L,
         8692703455420103267L,
         7727585207828037618L,
         -3281641380297857784L,
         5803517755757817243L,
         -2229790583188762713L,
         -429360253965452711L,
         -4689199723376670365L,
         664842732587916229L,
         518770482546819354L,
         -568109095428281209L,
         3820675052154366404L
      };
      m = var31;
      Integer[] var32 = new Integer[103];
      n = var32;
      long[] var33 = new long[]{
         723121508787181211L,
         8696273362967602013L,
         8731451581079487459L,
         7203016053893479305L,
         7278877981052926532L,
         4423148487847165858L,
         3266704831434417084L,
         3850167131169399026L,
         2923239279394794918L,
         5056496515595163868L,
         249222385382413935L,
         1383468989647549020L,
         7201763458729481710L,
         2303096365312029103L,
         1271697294353776490L,
         1001610193174737862L,
         3604846858733069162L,
         8683672456194721653L,
         6471331902379159966L,
         5515977042512710542L,
         4101435091695915066L,
         8820387113273305678L,
         2079346573525691320L,
         1453085016020537718L,
         4164509003183074093L,
         8869788249636611337L
      };
      q = var33;
      Long[] var34 = new Long[26];
      r = var34;
      Object[] var35 = new Object[]{
         "2\u001e1\u00077q<\u0017v\u000f0jq\u0016;NnI\u0011!k0m\u007f\u001a\u0011&\u001dm'mIw\u0001\u0012d5\u000bK$\bql>W-\u0016n-\u001cl$-w&6S\t7S\u0005\u000bt\u001f\u0004pg\u0013/\u0019jv\u001b\u0017-;?K+/Y^\u001fu\u0010\u0018{\u001a\u0018,\u0005(G/\u0006N\u0016#&,\u0017U\u0010C)\r/f2\u0014x#:",
         int.class,
         ")IE\u0007v(\"FTH\u000b01A]\u0001",
         void.class,
         "2?dj\u0000U<6#b\u0007Nq7n#(jlk\bA\u0001X\rb\u0004BYY1\r3o\u0007\t*c>K>Y\u00136(U\rVj2\u00011\u0013t16.\u007f]n\u001c5(u\\\f\u001452c\u0007Q\u0017\u0017\u0004U\u0007Ogo;`#\u000f<\u0011}W\\\n.\t}M*Jg\u001b%F;I\u0007.'D\f\u000eh6rQ1",
         "G\u0014aY\u0013nI\u001d&Q\u0014u\u0004\u001ck\u0010\u00024{9{xIiD\u00146\r\u000bd{\u0016\u001bF\u0010Ve\b+~4J]:\fd0HM$6\f*Hd9\u000bD\u00100s=\u007ffMPS#&@?[KC\u0016E7R\u0013;\u001b\u0007Bm\u001a\u0018\"@NwX\u001c}\u0006>me\u0013\u001bMCok%\u001a\u0005\u0010rOE\u000bs\t",
         "/\u001b\u001e=\\:$\u0014\u000fr=4/\u001f\u000b(",
         "U8\u001cu\u0003\u0010^7\r:k\u0010P8\u001e",
         float.class,
         "\u0019=%,UE\u00174b$R^Z5/eOp\u0010\u000f\\qv^;\u000fa\u001bXX\u0019 x\"\nY?2a%\b@\u000e\u0012=2\u0004S7\u0000m4l\u0012F\u001f]\u0011\u0005k-\u000eoqIF\u00162d\u0010S\u001e#\u001a;qSZ\u0001mx\u0002\u000e\u0018#la\u0004PeB>X\fEkM\u001cY3qBM\u00029;[e\u001e.M\u0014t",
         "],s\u0003\u0014Q],d_\u0018^GgdA\u0018K@\u00166\u0014K\u000b",
         boolean.class,
         "c-\bY{Lc-\u001f\u0005wCyf\u001f\u001bwV~\u0017HB.\u0012",
         "\u0015vw\u001c?V\u000b~mSXW\u001ae`\t~Q",
         "@:f\u0003\u007f,N3!\u000bx7\u00032lJsvL\u001b}\u0002F\u0005G0!\u001f\"\u0014oj\u001b:|\u0013`\u0017/&w\u001a}\u000b'^c\u001b@o>;#\b_1#\u0019b\u0013Cg=\u0016#\u000ejf\u0001\u000f\"9G\u0012~\u0018D\tG\u0005+\t rJ\u001b\u001e(qvF\u0012\u001b,l0\u001e\t\u0018!^\u0002\u001b/\u0000)T\rK\t\u0003+Y",
         "L\u000eCC\u0012\\R\u0006Y\fp@U\u001b",
         "\\\u00163ld^R\u001ftdcE\u001f\u001e9%bv\\\u001bvd8g]4Jg|\u0007d<\u007fuBah\"WYDe}\u0010/RUu\u00031NXh\u0006\b0gU9]S\u0011LwaS\u0000\"dF9\u0002\u0005FjU?Tv2l[<bY'Z3i|xDU2ugI7DC@\u0001z=|KI{\u0006\u0014swI",
         "\u0010/\u0001Z1t\u001e&FR6oS'\u000b\u0013\nwD:FpkK\u0018\u000ez\u00007l\u001e?kt\u0017w\n?k}\u001fk$\u0013_N\u000eq,\u001dcQiV\n$YZ=]'\beuiII\u0006}V\u0016,J<\u001b{0L\u0019!]@\f]\u001axhv\u001ex\u0012\u000bd^\u0001\u007f3\u0005\u0018s\u0011PH\u0006[n=i>\rvB\u0001",
         ".\u0004\u0004p\u0003,3\u0011\\RB!+\u0017",
         "Q\u0002%\u0015:8$/8\u0000b\u001ae\" \u0006w",
         "\u00103\u001f\u0010]r\u00103\bLQ}\nx\bRQh\r\t_\u000f\b/",
         "\u000bc=[Oc\u000bc*\u0007Cl\u0011(*\u0019Cy\u0016Y~M\u00119",
         "l\u0013\u0019ZtIn\rP%kGw\u0004\f\u001awIm\u0007",
         "DgS\u0014\u001e\"DgDH\u0012-^,DV\u00128Y]\u0013\u000fJ|\u000eaK[\u00008u6\u0012\u0003K",
         "iG\u001e]MIiG\t\u0001AFs\f\t\u001fASt}^F\u0019\u0019",
         "\u000f#j\u007fd\u000b\u000f#}#h\u0004\u0015h}=h\u0011\u0012\u0019-`9",
         "gVq\u001b\u0007qeH8d\u0018\u007f|Ad[\u0004qfBu",
         "\u000ey\u00138)\u0019\u000ey\u0004d%\u0016\u00142\u0004z%\u0003\u0013CP#s",
         "(t\u0014t?{(t\u0003(3t2?\u000363a5NWnd",
         "\"zq\u0006Y!)u`I:,<s",
         double.class,
         "JMGn-\u0011ABV!G\u0012UN]j",
         long.class,
         "\u000e\u0013'!\"Z\u000e\u00130}.U\u0014X0c.@\u0013)a6y\u0003",
         "h\nAP\u0016nf\u0003\u0006X\u0011u+\u0002K\u0019:Br*\nQ47J\u0002*\u000e\u0013Fj\u000b>[193(\u000bV\u0006PwX\u0018IJog\u001c\u0007k6DK\t\tz=NGX\u001aW=N]+\bW\u001eRv\u000e;z>V@\u0018\u0006\u00052HT\r\u0004|567\b\u0007kIXq?%Q\u0018g1:Xp3dQV*p>",
         "\n3jT\u000b#\n3}\b\u0007,\u0010x}\u0016\u00079\u0017\t,NU",
         "8;tmY94ep\u000e\\otl53\t%\u0005D\r?g(5H\u0011D\u0006%\u00049$Ut\u0004:Yv0Z2i}\u0002v\u00021#cx`x:?|%?r}\u0013e$?r\f5i*pH\u001c\u001cj\u001aO[\u0018\u0007[\u0007p\bz%WyE\b &:qW\u0002\ba{\u00157f\n;_5BEs?MH7\u00063#6ymXs`\u0007(2\u0005 8}$l\u0001C",
         "\u0006$!?t:\nz%\\qlJxy\u001be&\ntM\u000eW};Jzg)\u0002_if9ky\u001c(m\u0002[p\u0003uCaQ>\\FG\u001e^\u0012*XZdP\u00118S!2.>_(t\u0005z-Y#w\u000er)^U&\u0013S'\u001egQeF\u0019\u001eEd7Y\r[Vp-v \u0002dl\u001co\u0005!&\u001df. \u0018j#'d1\n\u0018$cd;W)~=$xf\"q>k,\u0019!\"=/@",
         "\u0011*\u0011\u001f\u000b@\u00107\u0013\\3IG6oE\u000f\u001cH:\u0015IQ\u0018+:S\u0019P@Q6\r\u001d3",
         "D&\u001b\u0004\u000feE-\u001e\rlxVs|/=v(bF3\n|\u001a<I\u000f\r`4\u000ey\n g&1\u001c\u0002\u0011'6\u0014y\u0013 {\u00026X\u0010%V\u0015\u001aYT\ra\u0007\r\u0018\u0012Ub\u0011\r\u00110\tX1\u000ebW7aE\"A0\u0006p=\u0004Q6<D :f\u0004\u000fO\u0001\u001aG6\u0010F\u0014![PS[0>eoS#\u001b$Q\u0004\u0016p\u000b` _P!\u0019d[\u0011\u001cd@_",
         "-{$Bq832&@Ib,v\"X%Px;y\u0004q\u0007|qrZ2i<k}DI",
         "j\b!DS\u001cd\u0003/D)\u001d6\u001am|\u0015\u0010$\u0013v\u000eJ\u0010#\u0015\u0011",
         "\u001d-\u001216XF*\bnF\u001eK159=\u000e\\,\u0001('\u0002@MCn&\u001bTs\u0002$7\t&tF$=T\u0017.\u0018d~e\u001c!\u001b+*\u001a\u001fr\u0018oF",
         "m]\u0012L_I,\u0017\u0003^-\t>\u0003\u000f_j\u0019W[\u0019MT\u0010%\u0004\u0019JRwm]\u0012L_I,\u0017\u0003^-",
         "\u000f'Jl[\u0016]~Pyd\tTces\u0018\u0013nxav\u0003\u0001N\u001f\u0016-\u0014\u0013\u0003.LsTP2\"T\"\u0001\u0013\\bN-\u001fh",
         "l>T^&r8&\u0005\u001cEnn$\f\u0006)\\9cTY}\u000bla\u0012\u001f4y:&\u0003QE",
         "lN\u0005\u0016\u001cVh_\u0015\u001avuNJ)v\u0017LeQE}K\u001etr'cI~SU\u001c\\\u0013\u001f7r\u001fU\u0007\u001fSrBG?|{l(\u001a\t~C\u007f\u0011L\u000bCH\f\u0012\u001b8JDU7]:]S]%{.\\UbIm2BJ\r\u001a]\u0004I6q\u001fz&ad\u000b)|6L@u\b\u001e6Wj~8'\u0013Z3\u000fB\u001f\rXrMx\u001eIWq\u0003ID\u0017\u001722",
         "y-z5^\u0007w.mg!_<<Cm_vmTLsAd/|I\u007fPsJUp0C\u007foY9FyK+z^@p\u0004-Mo]A\u0007,aeg\u0011Wi~DdmqB[xW\u001beYq}fJJYA{`Cu.y=Ws\\\\Y_kqYH\u007f<0\\UQLz\u007fCZ!_K\r\u0018\u0005`k1<B[ (\u0000dX\u0004o/~d_Yn\u0010",
         "\u0015&G9Fa@f\u000ftv;Ss\u0017>H<\u001a\u0012,?\u000f\u00196\u0010Ea\b$\u0014\u0019Dh\u001b98\u0016\u0011c\u0019\u001cAd'N-\u0001\u0001\u001d<C=\u001cG\u0010\u0011x\u001c' =\u00034\u000f\u0015\u000f\u0015BA8'\u0000;!>\u000e\u0004\u000e%\u0012T\u0015\u0006\u001c$-E\u0014\u001555@c*1&\r&4\u0013!\u0006#\u0012F2\u0000\u0000 @\u0004Oa\u000f$L5\u0015?Og}oG$\u00103Mt\u0012g\u0018_",
         "P:II[jH9\t\\1m^e\u00156RtW8\u0010\tP<PvqUCb\u000feNW\u000beA\u0004",
         "H\t\u007f\u000ehh\u001aPe\u001bWh\u001cUg\u001d\u0010xu\fa@2m\u001bL{O,\u0016H\t\u007f\u000ehh\u001aPe\u001bW",
         "\u0010$kN#l\u0010#6O\u001cs\u00050/X`u\u0003]dS,*\u0003:jX\"*y",
         "ihu\u0015Q\rhcp\u001c2\u0010{=\u0012>c\u001e\u0005,(\"T\u00147r'\u001eS\b\u0019@\u0017\u001b~\u000f\u000b\u007fr\u0013OO\u001bZ\u0017\u0002~\u0013/x6\u0001{>8T7ES\t*Cv\u0003\u000b\n<C\u007f!W0\u001c@\fFi\thl/!X\u0018\u0010J?'b,\rt\b\u0015Q',T)'N.9o5A\r3\u001dp\u000b~\u0002\tfa-\u0003\u0003\rlmNA\f\u0014,`%\u0004_\u0004h\u0011%\u001cM\u001f/l4\u001c[\nW+\"\u001cM\u0019((q\u001f\tu",
         "0\u0015yf_.1\u0011sj<6m\u0015(qP\u0004:Sy.\rS:\u0005*iP,9V)-<",
         "j\u001e' EZf@#CJMv|r'XM\n\u001ep<\\GxAp;Z ",
         "Q]!\u0011r\u0000PY+\u001d\u0011\u0018\f]p\u0006}*[\u001b!Y,}\\Z \u0004j\u0013\u001c@/\u001a\u0011@\u001a\u0011u\u001a\u007f\u0000\u0000\u001eka,\u0006QDk\u000fl\u001c^Z\u0010[}\u001f\u001eMoX.\u001cZ!",
         "u(DCHym+\u0004V\"ugn\u001b@\"vdr@]\u001dt,u\u000e<Agr*\u001d\u0003C/ud|_Pq*wC]\u0018vd\u0016",
         "#l\u001b\n7o\"h\u0011\u0006Tw~lJ\u001d8E/.\u0016Cj\u0012.k\u001a\u001f/|nq\u0015\u0001T/h O\u0001:or/Qzii#uQ\u0014)s,k*@8pl|UCks(\u0010",
         "T\u000506[:\u0006U)i7oZC+7[]\f\u0006wo\t\n\b\u0001*+FaMR:o7",
         "\be??\u001d5\u0014#c3$+\u0002`h-E6\u0003Pl>^<\bg\u0001l_a\u0000go,En\u001e\u001co+Ai\u0019&\u007f!Zke",
         "\u0010(B(MLU{Rl<BBjC4Pp\u001f-\u0019c<\u001e\u0010fXb\rDN&\u001bS",
         "\u000f\u0013d\b4\u001a\u0001\u0010sZKBJ\u0002&H'XZb'w\u0002x\u001d\u001f%\n\u0007]<E[yp\u0019\u0017Sfase\u0018\u007fdn\u000e`8Ar}+N>w Y*`\u0005\u0017Ea\u0011v)J\\\t\u0000L\u0014jAI\u0015\u007f\u001dC@\u0000{~>ngWqB<LAQ3D\u001aDs_sy6R_@\u001b`\u0007g\"0r\u0018\u0016U/\u0001(FV\u0016\u001eY2\u0019\u0019\u0011`Y5D\u0018.",
         "\u001b)V.\u0002fIpL;=vBvZ,cqBl^P\u0000c\u0016tH>@y\u0019j3",
         "+5'yn\u001e}r67\u001f\t)p9`s;~6h6$l~`;xs\u0013}38<\u001f",
         "y\u0005tx\u000eTeVhs4WrDsvXe!\u0000-,\t2%\u0002soF\fdHb}4\b%Xmc\nIoI\u007f\u0011R\u000fxQ)wN\\dZ\u0013",
         "\u0014\u0000lhe\u0003\u0015\u000bia\u0006\u001e\u0006U\u000bCW\u0010xD1_`\u001aJ\u001a>cg\u0006d(\u000efJ\u0001v\u0017kn{Af2\u000e\u007fJ\u001dR\u0010/|O0E<.8g\u0007W+o~?\u0004A+f\\c>a(\u0015;]\u0007\u0015\u00046\\l\u0016m\"&ZV\"p\u001c\u0011he)Q<0Zz D\u0007,<9=`\u0018\u0012\u00036\u0007\u001b\t4~7\u0003\u0011\u0005W>}KO\u00029~gDQyjx6\u001eQ\u0017*b9\u0000*C;ay\u0017U@hb={",
         "Lv}\u0002\\\r\u001965OlW\n#\bv/rC5\u0001B\u0003p`W\u0001@UMe`}fUSC3\"R\u0014hlh\u0003N\u0005Hai\u001ea!|_AzO5oYS5XR\u0003Zrx`>{fA\nR0\u000fxe.A\u0000J\u0019j\u001cT\u0002L{a\u0019\u000f,PIP\u0015U/`AA\u000bU\u0013Jgd,?U\rVtv\u000e\u000fS\u00167G\u0000RS]~,E\u0001C\u0019\u000f",
         "\u0014\r7\u007f\u0002l\nD5}:6\u0015\u00001eV\u0004GEh?\u0004S\u001f\u0006.?\\7\u0016\u0001l\u007f:",
         "P\f\u0000@xV\u0015_\u0010\u0004\tX\u0002N\u0001\\ejR\b\\\u00057=P\f\u0000@xV\u0015_\u0010\u0004\t\u0004PB\u001a\n8^\u000e\u0002Y;",
         "\u00162&\u001a\u0019\"\u0007v&Wa-\u001av&\u0001\r\u001fM0wZYH\u0018l~Y\u00021Lt/\u001ba",
         "_\u0004f\u001fvNQ\u000fh\u001f\fI\u0007\u001d\u0010J|UnVj\u001bo\u0012\u0015\u0018&^6)",
         "5G\r<4B4C\u00070WZhG\\+;h?\u0001\rth?dU\u00047*\u0007t[]>W\u0005iYC (\u0006:Z\u0007L",
         "AKz]\u0005)@OpQf1\u001cK+J\n\u0003K\rz\u0015]TK[)R\n+H\b*\u0016f",
         "l\u0002n(Q\rm\u000b8}.\u0010c\u0014>vB\"7Yb(\u001eub\u00198l\u0016J|P:n.",
         "6*\u001ds\u0001\u000fl2\u0013}|Q51\u0012H\u001dI)\u000b\u001aN\u001bH83\u0010\u0002\u0019HkjG:\u0007J*(}a\u000eQn6BcFV W",
         "p?\u001e\t\n(5l\u000eM{&\"}\u001f\u0015\u0017\u0014\u007f:EL{zpq\u0004CJ .1Gr",
         "y'Y\u0013\u0017\u0014br\u001a\u001b{A>:\u007f<*O@+E \u001dEruJ\u001c\u001aY\\Gz\u00197^Nx\u001f\u0011\u0006\u001e^]z\u00007Bj\u007f[\u00032o}SZG\u001aXoD\u001b\u0001B[yD\u0012#\u001eaYGaD X-kB#\u0011IUMR%+}Hse\u0017\u0018viSD%\u0007\u007f|hXCDbXwf|\u0012\u0019h.\\A\u001c\u001a\u007f|#\u0010\u0000\u001c\"k\\A\u0017Kp\u0016"
      };
      w = var35;
      String[] var36 = new String[77];
      var36[1] = "java/lang/Integer";
      var36[3] = "java/lang/Void";
      var36[8] = "java/lang/Float";
      var36[11] = "java/lang/Boolean";
      var36[30] = "java/lang/Double";
      var36[32] = "java/lang/Long";
      x = var36;
   }

   private enum MioEnum1548 implements MioContract1193 {
      NONE("None"),
      ARROW("Arrow"),
      DOT("Dot");

      private final String m$$BiQbh1mDbauttvKjTYGaAd1vIs8WZMgC68i3wMDDHgM6Cluxph0nLrFm6GC84cexAtbdpOohPkjg4UQOESYH9Nypz0cClKIUG;

      MioEnum1548(String var3) {
         this.m$$BiQbh1mDbauttvKjTYGaAd1vIs8WZMgC68i3wMDDHgM6Cluxph0nLrFm6GC84cexAtbdpOohPkjg4UQOESYH9Nypz0cClKIUG = var3;
      }

      @Override
      public String getName() {
         return this.m$$BiQbh1mDbauttvKjTYGaAd1vIs8WZMgC68i3wMDDHgM6Cluxph0nLrFm6GC84cexAtbdpOohPkjg4UQOESYH9Nypz0cClKIUG;
      }

      // $VF: synthetic method
      private static MapModule.MioEnum1548[] m$$gmGNYEPk6oZo2BDtEgd8aqGgse7AwPTv7ZJSGjKhNsYXykCb0xLKv3mN7kEIpFJnr4xShtTcnUs7VPcMdKOSZEEudSI0BfoV5() {
         return new MapModule.MioEnum1548[]{NONE, ARROW, DOT};
      }
   }
}
