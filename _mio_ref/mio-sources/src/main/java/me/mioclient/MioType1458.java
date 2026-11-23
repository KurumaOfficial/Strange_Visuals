package me.mioclient;

import com.mojang.blaze3d.textures.FilterMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.crash.CrashException;

public class MioType1458 implements MioContract1416, MioContract1620 {
   protected final List m$$hFu5TueKdUQn0uZWEDAFhPJfDk9IPq6DydzPBzS3byVKtBlUKujLJP7exaBqjN4eKwlr0gaW5RPMiQg7Haj9LiHxsYO9blx6E = new ArrayList();
   protected final Framebuffer m$$PLS8bMrNZiWMp72HTqUJJXwidif4M0BaXdMsz7elHzq7r0MM3SWNVL318uWNiOYXvCMqhzE7dqZyXYofxcQhc7Y2TkbUwsOin;
   private boolean m$$4GJRBgETICB3d8qOTuDIUzq2o2mfiUYmwq88y2TKqLP5rptBY8W9kU6FB2StJNaPpToAPD0wkGScZO1eDKS6YWcjfQjB4kD2T;
   private FilterMode m$$qzfwKsJFeLQxxJAao3KYvfpgqaWUGgmQt1jM6oqUYPTgcZj7mlOF0EHEWC2zwARQ7II9kXpPGbHj1Gub7lLFoBMJPyCn1maGY = FilterMode.NEAREST;

   public MioType1458(Framebuffer var1) {
      this.m$$PLS8bMrNZiWMp72HTqUJJXwidif4M0BaXdMsz7elHzq7r0MM3SWNVL318uWNiOYXvCMqhzE7dqZyXYofxcQhc7Y2TkbUwsOin = var1;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract0163 var1) {
      MioContract0163 var3 = var1;
      List var2 = this.m$$hFu5TueKdUQn0uZWEDAFhPJfDk9IPq6DydzPBzS3byVKtBlUKujLJP7exaBqjN4eKwlr0gaW5RPMiQg7Haj9LiHxsYO9blx6E;
      var2.add(var3);
   }

   @Override
   public void m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(Runnable var1) {
      List var5 = this.m$$hFu5TueKdUQn0uZWEDAFhPJfDk9IPq6DydzPBzS3byVKtBlUKujLJP7exaBqjN4eKwlr0gaW5RPMiQg7Haj9LiHxsYO9blx6E;
      if (!var5.isEmpty()) {
         int var7 = -1937570321;
         MioType1458 var6 = this;
         Framebuffer var2 = var6.m$$z5v7dslnvJpj8c3UpPJdJTtR3JYT5QRiem2zBy5Q1nTRzPRqW4yMuohXJCNyMViIexUecGAnPYTmHSh9poMUwuWfJm677cOXO(var7);
         List var8 = this.m$$hFu5TueKdUQn0uZWEDAFhPJfDk9IPq6DydzPBzS3byVKtBlUKujLJP7exaBqjN4eKwlr0gaW5RPMiQg7Haj9LiHxsYO9blx6E;
         Iterator var3 = var8.iterator();

         while (true) {
            Iterator var9 = var3;
            if (!var9.hasNext()) {
               MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var2,
                  this.m$$4GJRBgETICB3d8qOTuDIUzq2o2mfiUYmwq88y2TKqLP5rptBY8W9kU6FB2StJNaPpToAPD0wkGScZO1eDKS6YWcjfQjB4kD2T
                     ? MioType1757.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o
                     : MioType1757.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX,
                  this.m$$qzfwKsJFeLQxxJAao3KYvfpgqaWUGgmQt1jM6oqUYPTgcZj7mlOF0EHEWC2zwARQ7II9kXpPGbHj1Gub7lLFoBMJPyCn1maGY
               );
               return;
            }

            Iterator var10 = var3;
            MioContract0163 var4 = (MioContract0163)var10.next();
            Framebuffer var12 = var2;
            MioContract0163 var11 = var4;
            var11.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var12);
            MioContract0163 var13 = var4;
            var2 = var13.m$$LPTBs3f8PQb1cGdHQ7HO2mqRSElY1312Owwt1NQRiY5BNT5qRawEPEc0a5DFvnVAv6aTVKYFs9FPNSLMUdwOY4CVKmGY94zrL();
         }
      }
   }

   @Override
   public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
   }

   @Override
   public MioType0600 m$$uiqgtPA5fL2omLT5D6dDOH9t2W01xPJdRxXciVVA5IFYo2XN5FkUFEuQI9HP83S5vW1Fg9BTKqk2pepawKCnSgcgFC6X1Hal2() {
      List var1 = this.m$$hFu5TueKdUQn0uZWEDAFhPJfDk9IPq6DydzPBzS3byVKtBlUKujLJP7exaBqjN4eKwlr0gaW5RPMiQg7Haj9LiHxsYO9blx6E;
      MioType0600 var10000;
      if (var1.isEmpty()) {
         var10000 = null;
      } else {
         List var2 = this.m$$hFu5TueKdUQn0uZWEDAFhPJfDk9IPq6DydzPBzS3byVKtBlUKujLJP7exaBqjN4eKwlr0gaW5RPMiQg7Haj9LiHxsYO9blx6E;
         MioContract0163 var3 = (MioContract0163)var2.getFirst();
         var10000 = var3.m$$uiqgtPA5fL2omLT5D6dDOH9t2W01xPJdRxXciVVA5IFYo2XN5FkUFEuQI9HP83S5vW1Fg9BTKqk2pepawKCnSgcgFC6X1Hal2();
      }

      return var10000;
   }

   protected Framebuffer m$$z5v7dslnvJpj8c3UpPJdJTtR3JYT5QRiem2zBy5Q1nTRzPRqW4yMuohXJCNyMViIexUecGAnPYTmHSh9poMUwuWfJm677cOXO(int var1) {
      return this.m$$PLS8bMrNZiWMp72HTqUJJXwidif4M0BaXdMsz7elHzq7r0MM3SWNVL318uWNiOYXvCMqhzE7dqZyXYofxcQhc7Y2TkbUwsOin;
   }

   protected void m$$trgu8e2zje34wO7Jnju9WR0uPxWG7CsODwivFaHrBkD31w6bpMw5yd3MEAsXNZZmyvOBJmXH1XNRQrKbQCqZlw2I3D1y5qbvZ(int var1) {
      this.m$$4GJRBgETICB3d8qOTuDIUzq2o2mfiUYmwq88y2TKqLP5rptBY8W9kU6FB2StJNaPpToAPD0wkGScZO1eDKS6YWcjfQjB4kD2T = true;
   }

   protected void m$$4959228kzlFqhAsTzNacAD0krhtbBZa3Fdb5sts3ChLNrTsnzHeTpnPEKL7doRbtnvGsqvIatJeCGQSVvJvETFZUHYPYdeggw(int var1) {
      this.m$$qzfwKsJFeLQxxJAao3KYvfpgqaWUGgmQt1jM6oqUYPTgcZj7mlOF0EHEWC2zwARQ7II9kXpPGbHj1Gub7lLFoBMJPyCn1maGY = FilterMode.LINEAR;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
