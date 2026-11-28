package pulse;

import java.util.List;
import java.util.function.Consumer;

public interface dE {
   void a(dO var1);

   void a(dC var1);

   void a(String var1, Consumer<String> var2);

   void a(dL var1, boolean var2);

   void a(dL var1);

   void b(dL var1);

   void c(dL var1);

   dG d(dL var1);

   void a(dG var1, String var2);

   default void a(dG var1, String var2, Consumer<dD> var3) {
      this.a(var1, var2);
   }

   default void a(dG var1) {
   }

   default void b(dG var1) {
   }

   void c(dG var1);

   default boolean a(dJ.a var1) {
      return true;
   }

   default boolean a(dJ var1, dJ.a var2) {
      return this.a(var2);
   }

   default boolean a(dJ var1) {
      return false;
   }

   default boolean b(dJ var1) {
      return false;
   }

   default void c(dJ var1) {
   }

   default void d(dJ var1) {
   }

   dJ a(String var1, List<dL> var2, Consumer<String> var3);

   default dJ a(String var1, List<dL> var2) {
      return this.a(var1, var2, var0 -> {});
   }

   void b(String var1, Consumer<String> var2);

   void e(dJ var1);

   void a(dJ.b var1, boolean var2);

   void f(dJ var1);

   void g(dJ var1);

   void h(dJ var1);

   void i(dJ var1);

   void a(dJ var1, String var2, Consumer<String> var3);

   void a(dJ var1, dL var2, Consumer<String> var3);

   void a(dJ var1, dL var2);

   void a(dJ var1, dL var2, dJ.d var3);

   void b(dJ var1, dL var2);

   default dJ a(dJ.b var1) {
      return null;
   }

   void a(dJ var1, boolean var2);
}
