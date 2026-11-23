package me.mioclient;

import net.minecraft.util.crash.CrashException;

public enum MioEnum1200 implements MioContract1193 {
   OVERWORLD("overworld", "Overworld"),
   THE_NETHER("the_nether", "Nether"),
   THE_END("the_end", "End");

   private final String m$$rtHmkTecbzZmxtrC9KY6ISlaJEeJioIQAJtKaT3JOevQwslwEVy90RTvTEGaADRk1Vbc66LMI9ZjxaA8aLxpeXm87oOdPlgGe;
   private final String m$$8HJdsGWEtJmgppRtS7jgIaZJDqw6POxeikpkFvjQkMyPVXJjC7O59RleaDhLbnJn6pEyYoKkT50dmUjoXFWNN7j0qwwtkMrjr;

   MioEnum1200(String var3, String var4) {
      this.m$$rtHmkTecbzZmxtrC9KY6ISlaJEeJioIQAJtKaT3JOevQwslwEVy90RTvTEGaADRk1Vbc66LMI9ZjxaA8aLxpeXm87oOdPlgGe = var3;
      this.m$$8HJdsGWEtJmgppRtS7jgIaZJDqw6POxeikpkFvjQkMyPVXJjC7O59RleaDhLbnJn6pEyYoKkT50dmUjoXFWNN7j0qwwtkMrjr = var4;
   }

   public boolean m$$QMWWEWV0qEXEEmxeMmu4sFODi6XD478JWJrXQLbs2qHo0nTkQqkI8U5HgPxbJvivg2NKy0mJ5TBoANaRSlJSqmqhu1TvRY0ap() {
      return this == OVERWORLD;
   }

   public boolean m$$GPnbVS9PPHQGV8R5X62isqWrN5VOVMOOngn6pqF39jTYcyioFP5ErPFCulirjnluWDGRA0NZvlxdQhJAVN2GxdCo1Sg175RkA() {
      return this == THE_NETHER;
   }

   public boolean m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW() {
      return this == THE_END;
   }

   public String m$$cB1Gyh11cJi9CXBUjwJpJ7yS73YjsNt9xjC5w5N2et17yAM3H00RqFVmrU4a9zdx37l0sIiMGzk4MLs9kqWCcEEJjjZnKemLj() {
      return this.m$$8HJdsGWEtJmgppRtS7jgIaZJDqw6POxeikpkFvjQkMyPVXJjC7O59RleaDhLbnJn6pEyYoKkT50dmUjoXFWNN7j0qwwtkMrjr;
   }

   @Override
   public String getName() {
      return this.m$$rtHmkTecbzZmxtrC9KY6ISlaJEeJioIQAJtKaT3JOevQwslwEVy90RTvTEGaADRk1Vbc66LMI9ZjxaA8aLxpeXm87oOdPlgGe;
   }

   // $VF: synthetic method
   private static MioEnum1200[] m$$ezbbQ8Rm8ZTNml9q5lbGNsaVT54X0OVl15zj7hIxWJHl5pnNOASMtiv4N3TLcYdJuH5zkRyP4XV4PwYSJH6lJ420W7kOkFVXH() {
      return new MioEnum1200[]{OVERWORLD, THE_NETHER, THE_END};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
