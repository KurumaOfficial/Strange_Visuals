package me.mioclient;

import java.util.ArrayList;
import java.util.List;

public enum MioEnum1383 {
   WINTER(1, 2, 12),
   SPRING(3, 4, 5),
   SUMMER(6, 7, 8),
   AUTUMN(9, 10, 11);

   private final List m$$sru47mCGtayDYqnFpf5xyiq5Xw6fidHluZEgaAlcnwrpkFBzPn75tDyZdBVSbJdFyzrqU5Umow3UpQHnLKdhgnVFnalZQbTZf = new ArrayList();

   MioEnum1383(int... var3) {
      for (int var7 : var3) {
         List var10000 = this.m$$sru47mCGtayDYqnFpf5xyiq5Xw6fidHluZEgaAlcnwrpkFBzPn75tDyZdBVSbJdFyzrqU5Umow3UpQHnLKdhgnVFnalZQbTZf;
         int var8 = var7;
         Integer var10 = var8;
         List var9 = var10000;
         var9.add(var10);
      }
   }

   public boolean m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(int var1) {
      List var10000 = this.m$$sru47mCGtayDYqnFpf5xyiq5Xw6fidHluZEgaAlcnwrpkFBzPn75tDyZdBVSbJdFyzrqU5Umow3UpQHnLKdhgnVFnalZQbTZf;
      int var2 = var1;
      Integer var4 = var2;
      List var3 = var10000;
      return var3.contains(var4);
   }

   public static MioEnum1383 m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(int var0) {
      for (MioEnum1383 var4 : values()) {
         int var6 = var0;
         MioEnum1383 var5 = var4;
         if (var5.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var6)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(recoveredText$0());
   }

   // $VF: synthetic method
   private static MioEnum1383[] m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q() {
      return new MioEnum1383[]{WINTER, SPRING, SUMMER, AUTUMN};
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Unknown month";
   }
}
