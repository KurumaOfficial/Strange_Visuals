package me.mioclient;

import net.minecraft.util.crash.CrashException;

public enum MioEnum1684 implements MioContract1193 {
   SINGLE("Single"),
   MULTI("Multi");

   private final String m$$Ml33KujENkSez1TPJd2Awkdz1tM5JxDygZQgf1xR3dHwl8wH5QPycciAiT5BZjodeomCNe0sq45n9p7fK2oD0RHoqSqkaQiTt;

   MioEnum1684(String var3) {
      this.m$$Ml33KujENkSez1TPJd2Awkdz1tM5JxDygZQgf1xR3dHwl8wH5QPycciAiT5BZjodeomCNe0sq45n9p7fK2oD0RHoqSqkaQiTt = var3;
   }

   @Override
   public String getName() {
      return this.m$$Ml33KujENkSez1TPJd2Awkdz1tM5JxDygZQgf1xR3dHwl8wH5QPycciAiT5BZjodeomCNe0sq45n9p7fK2oD0RHoqSqkaQiTt;
   }

   public boolean m$$ExlF1Ar4ehiu4XNPPyFB2vrn4ZADx4hNPCTQurbQd6FwtVg74serPiIAgSLXmEpuHiiETnNfNduDHm2FN9kod2ZSrpUhmUBXX() {
      return this == SINGLE;
   }

   public boolean m$$1nBLRKS5Fs4as13Ax1bQUaYR0Vr63EOZKli8K7R2bZ5M0XPU5LM07aiT8grudzfuWTwJHXo5VDafhuspyUYCHtiytHG4AKoWr() {
      return this == MULTI;
   }

   // $VF: synthetic method
   private static MioEnum1684[] m$$Q5dimVSIv2NuSkezTPTumgyBVnjg80qF6uHClGAnSK9SLP7hCMnx7Qh2dYYRE720qj07IZnMlvHO9JlDY2YPPnX4iLk01OH02() {
      return new MioEnum1684[]{SINGLE, MULTI};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
