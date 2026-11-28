package pulse;

import java.util.List;
import java.util.Locale;

public interface dQ {
   ob a();

   float b();

   float c();

   float d();

   float e();

   boolean f();

   void g();

   void a(boolean var1);

   void b(boolean var1);

   void c(boolean var1);

   boolean h();

   void i();

   void a(dL var1);

   void a(String var1);

   String b(String var1);

   void a(String var1, String var2);

   List<dr> j();

   void b(dL var1);

   default List<dM.c> k() {
      return List.of();
   }

   default String a(int var1) {
      String var2 = aU.m(var1);
      return var2 != null ? var2.toUpperCase(Locale.ROOT) : "KEY " + var1;
   }

   default int b(int var1) {
      return -1;
   }

   default void a(String var1, String var2, boolean var3) {
   }

   default df a(dD var1, boolean var2) {
      return null;
   }

   default String c(String var1) {
      return var1;
   }

   default void b(String var1, String var2) {
      this.a(var1, var2, false);
   }
}
