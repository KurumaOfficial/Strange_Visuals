package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.Consumer;

public interface ak {
   ak a = () -> "https://127.0.0.1";
   ak b = new ak() {
      @Override
      public native String url();

      @Override
      public native void a(Consumer<String> var1);

      static {
         NativeMethodLookup.lookup(<unrepresentable>.class, 127);
      }
   };

   String url();

   default void a(Consumer<String> var1) {
      var1.accept(this.url());
   }
}
