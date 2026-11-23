package me.mioclient;

import net.minecraft.util.crash.CrashException;

public enum MioEnum1569 implements MioContract1193 {
   BOX("Box"),
   RECT("2D");

   private final String m$$I7RCjLv5AgZJ9FXQVxNAT3ZMZOR1tM2bGKIltGVODZknZzYC2YpDjhEkSs24kpkBT2KadPbPtUcaJTr2czIoxjathejoOEaNs;

   MioEnum1569(String var3) {
      this.m$$I7RCjLv5AgZJ9FXQVxNAT3ZMZOR1tM2bGKIltGVODZknZzYC2YpDjhEkSs24kpkBT2KadPbPtUcaJTr2czIoxjathejoOEaNs = var3;
   }

   @Override
   public String getName() {
      return this.m$$I7RCjLv5AgZJ9FXQVxNAT3ZMZOR1tM2bGKIltGVODZknZzYC2YpDjhEkSs24kpkBT2KadPbPtUcaJTr2czIoxjathejoOEaNs;
   }

   public boolean m$$V5LeTvQofjki2LxYOvcc21se4LmVcZ78BbQpuThE0sfUSflxdwDnHiTuOBWACWTSK3qfVWN5iLxgBcmUtyviTTUoNj5uMlvvc() {
      return this == RECT;
   }

   public boolean m$$qI3WmMtJ7HAwnzY9qDsfDmNh6DGotbYe7iYysOImeytHUXATanIOoLz1rl6yxrZQDZ5eaYOicpWSsiVqxDPbXkOryDAd74fOl() {
      return this == BOX;
   }

   // $VF: synthetic method
   private static MioEnum1569[] m$$bF60OK4CQZXb5gJ8hG4J1IFScbZ3rWOTx32Vw4Dqp5qoMYQrFKvot9690COYdLNF4J9e7DLxp0h6Ugjds0TDGIKoVHwC43Mig() {
      return new MioEnum1569[]{BOX, RECT};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
