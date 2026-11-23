package me.mioclient;

import java.awt.Color;
import java.util.Objects;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.WorldView;

public record MioType1417(ChunkPos a, MioEnum1200 b, MioEnum0792 c) implements MioContract1416 {
   public static MioType1417 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      ChunkPos var0, MioEnum0792 var1
   ) {
      int var2 = 839718121;
      return new MioType1417(var0, MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var2), var1);
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0792 var1) {
      return var1 == this.c;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1208 var1, NewChunksModule var2) {
      NewChunksModule var8 = var2;
      MioEnum0792 var7 = this.c;
      Color[] var3 = var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8);
      if (var3 != null) {
         GameRenderer var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var10 = var9.getCamera();
         BlockPos var4 = var10.getBlockPos();
         ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         int var10000 = ((WorldView)var11).getBottomY();
         MioType0042 var12 = var2.m$$wB6J5WLR5LpToS7SsX3YFHe4kLFYIHUpNariQ5WFBHn6KXEDcuPlNtcVIAL7m55SFX5N1IOw7LKfIP3YHaN2vn0YX4s8aF8xP;
         Integer var13 = (Integer)var12.getValue();
         float var5 = var10000 + var13;
         int var15 = 806099473;
         MioType0042 var14 = var2.m$$wB6J5WLR5LpToS7SsX3YFHe4kLFYIHUpNariQ5WFBHn6KXEDcuPlNtcVIAL7m55SFX5N1IOw7LKfIP3YHaN2vn0YX4s8aF8xP;
         if (var14.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var15)) {
            MioType1208 var16 = var1;
            double var45 = var16.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
            double var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY;
            ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var22 = ((Entity)var17).getY();
            double var20 = var10001;
            double var18 = var45;
            var5 = (float)MathHelper.lerp(var18, var20, var22);
         }

         MioEnum0792 var25 = this.c;
         NewChunksModule var24 = var2;
         if (var24.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var25)) {
            ChunkPos var47 = this.a;
            BlockPos var26 = var4;
            int var28 = ((Vec3i)var26).getY();
            ChunkPos var27 = var47;
            BlockPos var48 = var27.getCenterAtY(var28);
            MioType0042 var29 = var2.m$$0cAdG2dC0VyWyFa4DIwOkUnyL71KqIE8ozGLCKxcFssQWmG6VWiawolGlIGI2iZ30jTAWX8YVauS0G6pK92oMfRNrT9lc1Gn8;
            Integer var30 = (Integer)var29.getValue();
            double var33 = 16 * var30;
            BlockPos var32 = var48;
            BlockPos var31 = var4;
            if (((Vec3i)var31).isWithinDistance((Vec3i)var32, var33)) {
               ChunkPos var35 = this.a;
               double var10002 = var35.getStartX();
               double var10003 = var5;
               ChunkPos var36 = this.a;
               double var10004 = var36.getStartZ();
               ChunkPos var37 = this.a;
               double var10005 = var37.getStartX() + 16;
               double var10006 = var5;
               ChunkPos var38 = this.a;
               Box var6 = new Box(var10002, var10003, var10004, var10005, var10006, var38.getStartZ() + 16);
               int var40 = -303994655;
               Box var39 = var6;
               if (MioType0626.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var39, var40)) {
                  MioType1208 var41 = var1;
                  MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var41.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7(), var6, var3[0]
                  );
                  MioType1208 var42 = var1;
                  MatrixStack var46 = var42.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                  Color var49 = var3[1];
                  MioType0042 var43 = var2.m$$k3RBz1SiHyUmBRYJf6vLy7mvndSi5e6IV3wBjQ4oUIMSKzeovIr9Z3W6dQKyvGdnkoRFV1oQg1eLD5P9yypLTddFRijQbrXr9;
                  Float var44 = (Float)var43.getValue();
                  MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var46, var6, var49, var44);
               }
            }
         }
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         MioType1417 var2 = (MioType1417)var1;
         return Objects.equals(this.a, var2.a) && this.c == var2.c && this.b == var2.b;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      Object[] var1 = new Object[]{this.a, this.b, this.c};
      return Objects.hash(var1);
   }

   public ChunkPos m$$GAKHm2NugJNPNw1wKg2Q1im4mepRBoLyarOnQVEFqF5xQUwTzo69tu7WZAHFEeT5Vbavdp7mScfvUfV8HjgWZbKZoFDbwpIcc(int var1) {
      return this.a;
   }

   public MioEnum1200 m$$6QzHuXgoeahCqpjiITfQeGDyM1oCixrdxCXgomIZckc05KU01pofqheEFY5pRRoyv64NClVgzBMeRHNktoN6WnGVqemYcjgdu(int var1) {
      return this.b;
   }

   public MioEnum0792 m$$b26jmEY3qOAG0mvrcN1deoOAdogJ63RBSWvJIOCJ0GdtbqWjv8qCxB7MFqwlT2pRyrgXkPksXIjCBb5oTgQZS8mwqtgJLVww5(int var1) {
      return this.c;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
