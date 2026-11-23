package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.world.CollisionView;

public abstract class MioType1580 implements MioContract1416 {
   protected final SpeedModule m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI;
   protected double m$$PjrNosbGy89MbMtQ9Hpu57IlmhT54EGBJnuCSxLqTR0wkE4v0Ru2GcNpoOC9n1BJpLPNIrLZxnTWgprA9bqcXATywSfOodQRj;
   protected double m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
   protected double m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96;
   protected int m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU;

   protected MioType1580(SpeedModule var1) {
      long var2 = 4598847156609680094L;
      this.m$$PjrNosbGy89MbMtQ9Hpu57IlmhT54EGBJnuCSxLqTR0wkE4v0Ru2GcNpoOC9n1BJpLPNIrLZxnTWgprA9bqcXATywSfOodQRj = 0.2873;
      long var4 = 4598847156609680094L;
      this.m$$PjrNosbGy89MbMtQ9Hpu57IlmhT54EGBJnuCSxLqTR0wkE4v0Ru2GcNpoOC9n1BJpLPNIrLZxnTWgprA9bqcXATywSfOodQRj = 0.2873;
      this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI = var1;
   }

   public abstract void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1362 var1);

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0515 var1) {
      MioType0515 var6 = var1;
      if (var6.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         int var7 = -1661869041;
         if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var7)) {
            this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = 4;
            this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = 0.0;
         }

         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var2 = ((Entity)var8).getX()
            - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastX;
         ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var4 = ((Entity)var9).getZ()
            - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastZ;
         double var10 = var2 * var2 + var4 * var4;
         this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96 = Math.sqrt(var10);
      }
   }

   public void m$$CQoDutVF8L7y5IwdPddrKeRezP3tBFu6H0NOEp0SlHZcBzS7fC78SgWQRAhkMYzPlI1Jkm4yxrg5Vp3SGJ1qr8sjnnh2ZpG1r() {
   }

   public void onEnable(int var1) {
   }

   public boolean m$$IuGBuOKX9BZdL9s8jmkVwZ08401x7WN0QRRN9AoWKMChjqmeOLe6kStJ0w58bejY5FW7GMcNjmcsuttcuNN7k6AEa74JoEaaq(int var1) {
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var10001 = ((Entity)var2).getBoundingBox();
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var9 = 0.0;
      double var7 = ((Entity)var3).getVelocity().y;
      double var5 = 0.0;
      Box var4 = var10001;
      Box var12 = var4.offset(var5, var7, var9);
      ClientWorld var11 = var10000;
      return !((CollisionView)var11).isSpaceEmpty(var12);
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }
}
