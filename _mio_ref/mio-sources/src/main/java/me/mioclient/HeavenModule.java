package me.mioclient;

import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;

public class HeavenModule extends Module {
   private long m$$MUkVUMKyTyH8ksk8D3DlpeqRIK5iMZCpAR6OZp5ikmsOgC7kuwkhKKFBIR5Eio26gvuLMeallgYa3XqFEUNhbCQVnfE3yAlGO;

   public HeavenModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0776 var1) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof DeathScreen) {
         long var10000 = System.currentTimeMillis() - this.m$$MUkVUMKyTyH8ksk8D3DlpeqRIK5iMZCpAR6OZp5ikmsOgC7kuwkhKKFBIR5Eio26gvuLMeallgYa3XqFEUNhbCQVnfE3yAlGO;
         long var8 = 10000L;
         long var6 = 0L;
         long var4 = var10000;
         float var34 = (float)MathHelper.clamp(var4, var6, var8);
         int var10 = 1176256512;
         float var2 = var34 / 10000.0F;
         MioType0776 var11 = var1;
         Vec3d var35 = var11.m$$S8MCFSIQGLTp1nYaq2I82VPgZufw1eedmj6wNOs17Oxa1Nbj1UhtaaTmi8BkesSkk0i843KA2QQSpN6dYpHlwxHt1BYBSEyYG();
         int var12 = 1137180672;
         double var10002 = var2 * 400.0F;
         double var18 = 0.0;
         double var16 = var10002;
         double var14 = 0.0;
         Vec3d var13 = var35;
         Vec3d var3 = var13.add(var14, var16, var18);
         Axis var10001 = Axis.Y;
         long var20 = 4645744490609377280L;
         double var24 = 400.0;
         double var22 = var3.y;
         double var28 = Math.min(var22, var24);
         Axis var27 = var10001;
         Vec3d var26 = var3;
         var3 = var26.withAxis(var27, var28);
         Vec3d var31 = var3;
         MioType0776 var30 = var1;
         var30.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var31);
         MioType0776 var32 = var1;
         var32.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1544.MioType1545 var1) {
      MioType1544.MioType1545 var2 = var1;
      if (var2.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX() instanceof DeathScreen) {
         this.m$$MUkVUMKyTyH8ksk8D3DlpeqRIK5iMZCpAR6OZp5ikmsOgC7kuwkhKKFBIR5Eio26gvuLMeallgYa3XqFEUNhbCQVnfE3yAlGO = System.currentTimeMillis();
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Heaven";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Brings you to heaven after you die.";
   }
}
