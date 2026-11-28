package pulse;

import aethereal.NativeMethodLookup;
import java.time.LocalDate;

public class aO {
   private String a;
   private LocalDate b;
   private String c;
   private int d;

   public aO(String var1) {
      this.compiled$init$5e8b4e44$207(var1);
   }

   public aO(String var1, LocalDate var2) {
      this.compiled$init$5e8b4e44$208(var1, var2);
   }

   public native String a();

   public native void a(String var1);

   public native LocalDate b();

   public native void a(LocalDate var1);

   public native String c();

   static {
      NativeMethodLookup.lookup(aO.class, 177);
   }
}
