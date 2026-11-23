package me.mioclient;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.function.Consumer;

public class MioType0863 implements MioContract1420 {
   private static Method m$$wQKXl78xAULYcyfWdgbCoeh0HmH9s2MhJltXW6mcQ9qApjr6sIzAZmHQeRt7Lc4Fhr2hpgquV3LyJMFoMp3fTFhssYrv71QV5;
   private final Class m$$MRSGAPe6FgxC9aofWcnZAArsTwxgj53WTmapXVe9430tD7IHi2eqyg9PO9R1zGYrDzlD7BuDajYBc4Hj0O2tCsUcqUKll29zT;
   private final boolean m$$AQA4Y5m5xKkyXXPcnzUZTAXQMPFY3GiqNuGSxvjkfZamPWf4hS4D8C9sukxfAIWPgMCk4zlSHgnRmFCC37xmpHpGnTiw0RHI8;
   private final int m$$fWaw53oS236yc3ResnRG7k4IMcSGJihcVv70kMWU0OJX9v7rYO6wGVF4bEShYiVMG7OZCBzFEqsAM5yOW7knF8mKFkVTRVKDF;
   private Consumer m$$9PMjC6Vumi0JrfOi1qcjsES34oWCVClXilscDzFoLuVwOgQM9oUgAEpc7c2eIYMAM2x5KIsapkexJgKFOcc3mitKXHrN26uXF;
   private static int protectionSeed;

   public MioType0863(MioType0863.MioContract0864 var1, Class var2, Object var3, Method var4) {
      this.m$$MRSGAPe6FgxC9aofWcnZAArsTwxgj53WTmapXVe9430tD7IHi2eqyg9PO9R1zGYrDzlD7BuDajYBc4Hj0O2tCsUcqUKll29zT = var4.getParameters()[0].getType();
      this.m$$AQA4Y5m5xKkyXXPcnzUZTAXQMPFY3GiqNuGSxvjkfZamPWf4hS4D8C9sukxfAIWPgMCk4zlSHgnRmFCC37xmpHpGnTiw0RHI8 = Modifier.isStatic(var4.getModifiers());
      this.m$$fWaw53oS236yc3ResnRG7k4IMcSGJihcVv70kMWU0OJX9v7rYO6wGVF4bEShYiVMG7OZCBzFEqsAM5yOW7knF8mKFkVTRVKDF = var4.getAnnotation(MioContract0703.class)
         .m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs();

      try {
         String var5 = var4.getName();
         Lookup var6 = var1.create(m$$wQKXl78xAULYcyfWdgbCoeh0HmH9s2MhJltXW6mcQ9qApjr6sIzAZmHQeRt7Lc4Fhr2hpgquV3LyJMFoMp3fTFhssYrv71QV5, var2);
         MethodType var7 = MethodType.methodType(void.class, var4.getParameters()[0].getType());
         MethodHandle var8;
         MethodType var9;
         if (this.m$$AQA4Y5m5xKkyXXPcnzUZTAXQMPFY3GiqNuGSxvjkfZamPWf4hS4D8C9sukxfAIWPgMCk4zlSHgnRmFCC37xmpHpGnTiw0RHI8) {
            var8 = var6.findStatic(var2, var5, var7);
            var9 = MethodType.methodType(Consumer.class);
         } else {
            var8 = var6.findVirtual(var2, var5, var7);
            var9 = MethodType.methodType(Consumer.class, var2);
         }

         MethodHandle var10 = LambdaMetafactory.metafactory(var6, "accept", var9, MethodType.methodType(void.class, Object.class), var8, var7).getTarget();
         if (this.m$$AQA4Y5m5xKkyXXPcnzUZTAXQMPFY3GiqNuGSxvjkfZamPWf4hS4D8C9sukxfAIWPgMCk4zlSHgnRmFCC37xmpHpGnTiw0RHI8) {
            this.m$$9PMjC6Vumi0JrfOi1qcjsES34oWCVClXilscDzFoLuVwOgQM9oUgAEpc7c2eIYMAM2x5KIsapkexJgKFOcc3mitKXHrN26uXF = (Consumer)var10.invoke();
         } else {
            this.m$$9PMjC6Vumi0JrfOi1qcjsES34oWCVClXilscDzFoLuVwOgQM9oUgAEpc7c2eIYMAM2x5KIsapkexJgKFOcc3mitKXHrN26uXF = (Consumer)var10.invoke((Object)var3);
         }
      } catch (Throwable var11) {
         var11.printStackTrace();
      }
   }

   @Override
   public void m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(Object var1) {
      this.m$$9PMjC6Vumi0JrfOi1qcjsES34oWCVClXilscDzFoLuVwOgQM9oUgAEpc7c2eIYMAM2x5KIsapkexJgKFOcc3mitKXHrN26uXF.accept(var1);
   }

   @Override
   public Class m$$d1LGNLYflrb7PrmVlzNrdRq7bX5xRd7JCiuMltEVre0AllBLYMPEGNItAGS1XgX34omulUqrr4BBtPNqrOAzeJo4acORWTkVF() {
      return this.m$$MRSGAPe6FgxC9aofWcnZAArsTwxgj53WTmapXVe9430tD7IHi2eqyg9PO9R1zGYrDzlD7BuDajYBc4Hj0O2tCsUcqUKll29zT;
   }

   @Override
   public int m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR() {
      return this.m$$fWaw53oS236yc3ResnRG7k4IMcSGJihcVv70kMWU0OJX9v7rYO6wGVF4bEShYiVMG7OZCBzFEqsAM5yOW7knF8mKFkVTRVKDF;
   }

   @Override
   public boolean m$$JeK3MZOr8qNihjkukWQjZYvFa7Ka7JXlvaXaMWhvyWc65x7a3IqpzAyofQfjGMEzWL1ay6TwgwqEoTtvskWgyfJmSUCQ3UoOf() {
      return this.m$$AQA4Y5m5xKkyXXPcnzUZTAXQMPFY3GiqNuGSxvjkfZamPWf4hS4D8C9sukxfAIWPgMCk4zlSHgnRmFCC37xmpHpGnTiw0RHI8;
   }

   static {
      try {
         m$$wQKXl78xAULYcyfWdgbCoeh0HmH9s2MhJltXW6mcQ9qApjr6sIzAZmHQeRt7Lc4Fhr2hpgquV3LyJMFoMp3fTFhssYrv71QV5 = MethodHandles.class
            .getDeclaredMethod("privateLookupIn", Class.class, Lookup.class);
      } catch (NoSuchMethodException var1) {
         var1.printStackTrace();
      }
   }

   public interface MioContract0864 {
      Lookup create(Method var1, Class var2);
   }
}
