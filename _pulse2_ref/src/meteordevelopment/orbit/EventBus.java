package meteordevelopment.orbit;

import aethereal.NativeMethodLookup;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import meteordevelopment.orbit.listeners.IListener;
import meteordevelopment.orbit.listeners.LambdaListener;

public class EventBus implements IEventBus {
   private final Map<Object, List<IListener>> listenerCache;
   private final Map<Class<?>, List<IListener>> staticListenerCache;
   private final Map<Class<?>, EventBus.ListenerList> listenerMap;
   private final List<EventBus.LambdaFactoryInfo> lambdaFactoryInfos;

   public EventBus() {
      this.compiled$init$48b77bcb$2();
   }

   @Override
   public native void registerLambdaFactory(String var1, LambdaListener.Factory var2);

   @Override
   public native boolean isListening(Class<?> var1);

   @Override
   public native <T> T post(T var1);

   @Override
   public native <T extends ICancellable> T post(T var1);

   @Override
   public native void subscribe(Object var1);

   @Override
   public native void subscribe(Class<?> var1);

   @Override
   public native void subscribe(IListener var1);

   private native void subscribe(List<IListener> var1, boolean var2);

   private native void subscribe(IListener var1, boolean var2);

   @Override
   public native void unsubscribe(Object var1);

   @Override
   public native void unsubscribe(Class<?> var1);

   @Override
   public native void unsubscribe(IListener var1);

   private native void unsubscribe(List<IListener> var1, boolean var2);

   private native void unsubscribe(IListener var1, boolean var2);

   private native List<IListener> getListeners(Class<?> var1, Object var2);

   private native void getListeners(List<IListener> var1, Class<?> var2, Object var3);

   private native boolean isValid(Method var1);

   private native LambdaListener.Factory getLambdaFactory(Class<?> var1);

   static {
      NativeMethodLookup.lookup(EventBus.class, 2);
   }

   private static class LambdaFactoryInfo {
      public final String packagePrefix;
      public final LambdaListener.Factory factory;

      public LambdaFactoryInfo(String var1, LambdaListener.Factory var2) {
         this.compiled$init$6216c1d8$0(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(EventBus.LambdaFactoryInfo.class, 0);
      }
   }

   private static final class ListenerList {
      private final CopyOnWriteArrayList<IListener> list;
      volatile IListener[] snapshot;

      private ListenerList() {
         this.compiled$init$3de6f3cb$1();
      }

      native void insert(IListener var1);

      native void remove(IListener var1);

      native boolean isEmpty();

      static {
         NativeMethodLookup.lookup(EventBus.ListenerList.class, 1);
      }
   }
}
