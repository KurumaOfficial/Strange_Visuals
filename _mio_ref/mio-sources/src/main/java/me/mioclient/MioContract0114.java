package me.mioclient;

import net.minecraft.util.crash.CrashException;

public interface MioContract0114 {
   long c = -6696935866119328733L;

   boolean m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(String var1);

   void m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(String var1);

   default void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(String var1) {
      int var4 = (int)c;
      String var3 = var1;
      String[] var2 = MioType1510.m$$gWLRruIVNX5DdQpgJXT5vDSS1VmYwbmHPWpd5RIjpvBLCywqDnN4wmjglVEnyOvCUp0lUpzmJr2ePJSWuK9sxCt9oTB6utFYr(var3, var4);
      if (var2.length > 1) {
         String[] var6 = var2;
         MioContract0114 var5 = this;
         var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6);
      } else {
         String var8 = var1 == null ? "" : var1;
         MioContract0114 var7 = this;
         var7.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var8);
      }
   }

   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(String[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         String var4 = var1[var2];
         MioContract0114 var3 = this;
         if (var3.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var4)) {
            String var6 = var1[(var2 + 1) % var1.length];
            MioContract0114 var5 = this;
            var5.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var6);
            return;
         }
      }

      String var8 = var1[0];
      MioContract0114 var7 = this;
      var7.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var8);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
