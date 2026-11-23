package me.mioclient;

import net.minecraft.util.crash.CrashException;

public enum MioEnum1693 implements MioContract1193 {
   BEST("Best"),
   TURTLE("Turtle"),
   GOLD("Golden"),
   NONE("None");

   private final String m$$JRJwfh7vMtyN69KS8nPLxmxVhk3QO4APD7XbDESJnSVt7vtZz65eYNmVJ9u3lKZPpVNOCBOj3Fi9YyBkh3Fx6E2MsckwpxRtj;

   MioEnum1693(String var3) {
      this.m$$JRJwfh7vMtyN69KS8nPLxmxVhk3QO4APD7XbDESJnSVt7vtZz65eYNmVJ9u3lKZPpVNOCBOj3Fi9YyBkh3Fx6E2MsckwpxRtj = var3;
   }

   @Override
   public String getName() {
      return this.m$$JRJwfh7vMtyN69KS8nPLxmxVhk3QO4APD7XbDESJnSVt7vtZz65eYNmVJ9u3lKZPpVNOCBOj3Fi9YyBkh3Fx6E2MsckwpxRtj;
   }

   public boolean m$$ps23cEUJjLOyMLXUm39GtKDgaBa5MDE3W8uuVpCE5ZjcJlyxHsVPquP6nzHQiumeEnCJnHe5tVrMULOlbLJZ1bfMOpcxY0wwa() {
      return this == TURTLE;
   }

   public boolean m$$H6uACYm8zGp2Y7gDiQVFsbOk8A5e3TBJ6uIyezths5pGl7NN4LEzXEtAKkpBBHOXSUvm5daVCwrqAOyX9jQsOWqeCCJbw4K7O() {
      return this == GOLD;
   }

   public boolean m$$xFYXHRdVWPqx9hyab44XaGpzzldNzBVhg9jaCF7vOCCPoPCGFYD3hpppPjEIJZyyjaFwsCAAxA69aBJK4KNT2Tf45x9YOMvQb() {
      return this == NONE;
   }

   // $VF: synthetic method
   private static MioEnum1693[] m$$Kt8HP7unewv5lwfiPWrL9Jw6gCkzln5lzWSn05w0dGThE2hdIQSeJFxoeeVh7TIT9bLbOuTXMHZI26kPNaB2PD56Ccqop0zpK() {
      return new MioEnum1693[]{BEST, TURTLE, GOLD, NONE};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
