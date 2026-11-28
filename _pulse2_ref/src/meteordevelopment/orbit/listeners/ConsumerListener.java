package meteordevelopment.orbit.listeners;

import aethereal.NativeMethodLookup;
import java.util.function.Consumer;

public class ConsumerListener<T> implements IListener {
   private final Class<T> target;
   private final int priority;
   private final Consumer<T> executor;

   public ConsumerListener(Class<T> var1, int var2, Consumer<T> var3) {
      this.compiled$init$26e9d39f$5(var1, var2, var3);
   }

   public ConsumerListener(Class<T> var1, Consumer<T> var2) {
      this(var1, 0, var2);
   }

   @Override
   public native void call(Object var1);

   @Override
   public native Class<T> getTarget();

   @Override
   public native int getPriority();

   @Override
   public native boolean isStatic();

   static {
      NativeMethodLookup.lookup(ConsumerListener.class, 3);
   }
}
