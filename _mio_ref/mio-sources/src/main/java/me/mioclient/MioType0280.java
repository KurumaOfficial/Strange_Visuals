package me.mioclient;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

public class MioType0280 implements MioContract1130 {
   private final Map m$$NHiiLDHGgafemXer9bo1zmcY5oCs0bmgoxgLr2ruPWUu0TbGZQhkePMD0XgySqtRg3ieUr2BnSB2xvw2FSUjOeamQHfOCa9YR = new ConcurrentHashMap();
   private final Map m$$UtyqoOCa1tDE0CSb2yW4wyymd7j9z6yeOrKvSpwNUIqbqCCU8GCtUb31oEZaNJmsjUbklC7jN4tV8jvawmZCH4GGIH83jvv7Z = new ConcurrentHashMap();
   private final Map m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA = new ConcurrentHashMap();
   private final List m$$sLYPlyrNJiVP4fVqfJONKQaO2s2RafryIwm8zHi8xVCKWMqe6ZCrE2FYylRXKY9HKiaOF8uvGJyB9DPz6x20AIWmF3vQYaz6k = new ArrayList();
   private static int protectionSeed;

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      String var1, MioType0863.MioContract0864 var2
   ) {
      synchronized (this.m$$sLYPlyrNJiVP4fVqfJONKQaO2s2RafryIwm8zHi8xVCKWMqe6ZCrE2FYylRXKY9HKiaOF8uvGJyB9DPz6x20AIWmF3vQYaz6k) {
         this.m$$sLYPlyrNJiVP4fVqfJONKQaO2s2RafryIwm8zHi8xVCKWMqe6ZCrE2FYylRXKY9HKiaOF8uvGJyB9DPz6x20AIWmF3vQYaz6k.add(new MioType0280.MioType0281(var1, var2));
      }
   }

   @Override
   public Object m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(Object var1) {
      List var2 = (List)this.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA.get(var1.getClass());
      if (var2 != null) {
         for (MioContract1420 var4 : ((java.util.List<me.mioclient.MioContract1420>) (java.util.List) (var2))) {
            var4.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var1);
         }
      }

      return var1;
   }

   @Override
   public MioContract1589 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract1589 var1) {
      List var2 = (List)this.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA.get(var1.getClass());
      if (var2 != null) {
         var1.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(false);

         for (MioContract1420 var4 : ((java.util.List<me.mioclient.MioContract1420>) (java.util.List) (var2))) {
            var4.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var1);
            if (var1.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
               break;
            }
         }
      }

      return var1;
   }

   @Override
   public void m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(Object var1) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1.getClass(), var1), false
      );
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Class var1) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, null), true
      );
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract1420 var1) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, false);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(List var1, boolean var2) {
      for (MioContract1420 var4 : ((java.util.List<me.mioclient.MioContract1420>) (java.util.List) (var1))) {
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var2);
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract1420 var1, boolean var2) {
      if (var2) {
         if (var1.m$$JeK3MZOr8qNihjkukWQjZYvFa7Ka7JXlvaXaMWhvyWc65x7a3IqpzAyofQfjGMEzWL1ay6TwgwqEoTtvskWgyfJmSUCQ3UoOf()) {
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               (java.util.List) this.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA
                  .computeIfAbsent(
                     var1.m$$d1LGNLYflrb7PrmVlzNrdRq7bX5xRd7JCiuMltEVre0AllBLYMPEGNItAGS1XgX34omulUqrr4BBtPNqrOAzeJo4acORWTkVF(),
                     var0 -> new CopyOnWriteArrayList()
                  ),
               var1
            );
         }
      } else {
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            (java.util.List) this.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA
               .computeIfAbsent(
                  var1.m$$d1LGNLYflrb7PrmVlzNrdRq7bX5xRd7JCiuMltEVre0AllBLYMPEGNItAGS1XgX34omulUqrr4BBtPNqrOAzeJo4acORWTkVF(),
                  var0 -> new CopyOnWriteArrayList()
               ),
            var1
         );
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(List var1, MioContract1420 var2) {
      int var3 = 0;

      while (
         var3 < var1.size()
            && var2.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR()
               <= ((MioContract1420)var1.get(var3)).m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR()
      ) {
         var3++;
      }

      var1.add(var3, var2);
   }

   @Override
   public void m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(Object var1) {
      this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1.getClass(), var1), false
      );
   }

   @Override
   public void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Class var1) {
      this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, null), true
      );
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioContract1420 var1) {
      this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, false);
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(List var1, boolean var2) {
      for (MioContract1420 var4 : ((java.util.List<me.mioclient.MioContract1420>) (java.util.List) (var1))) {
         this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4, var2);
      }
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioContract1420 var1, boolean var2) {
      List var3 = (List)this.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA
         .get(var1.m$$d1LGNLYflrb7PrmVlzNrdRq7bX5xRd7JCiuMltEVre0AllBLYMPEGNItAGS1XgX34omulUqrr4BBtPNqrOAzeJo4acORWTkVF());
      if (var3 != null) {
         if (var2) {
            if (var1.m$$JeK3MZOr8qNihjkukWQjZYvFa7Ka7JXlvaXaMWhvyWc65x7a3IqpzAyofQfjGMEzWL1ay6TwgwqEoTtvskWgyfJmSUCQ3UoOf()) {
               var3.remove(var1);
            }
         } else {
            var3.remove(var1);
         }
      }
   }

   private List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Class var1, Object var2) {
      Function<Object, List> lambdaLocal3 = var3x -> {
         CopyOnWriteArrayList var4 = new CopyOnWriteArrayList();
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var1, var2);
         return var4;
      };
      if (var2 == null) {
         return ((java.util.List) (java.lang.Object) (this.m$$UtyqoOCa1tDE0CSb2yW4wyymd7j9z6yeOrKvSpwNUIqbqCCU8GCtUb31oEZaNJmsjUbklC7jN4tV8jvawmZCH4GGIH83jvv7Z.computeIfAbsent(var1, lambdaLocal3)));
      }

      for (Object var5 : this.m$$NHiiLDHGgafemXer9bo1zmcY5oCs0bmgoxgLr2ruPWUu0TbGZQhkePMD0XgySqtRg3ieUr2BnSB2xvw2FSUjOeamQHfOCa9YR.keySet()) {
         if (var5 == var2) {
            return (List)this.m$$NHiiLDHGgafemXer9bo1zmcY5oCs0bmgoxgLr2ruPWUu0TbGZQhkePMD0XgySqtRg3ieUr2BnSB2xvw2FSUjOeamQHfOCa9YR.get(var2);
         }
      }

      List var6 = lambdaLocal3.apply(var2);
      this.m$$NHiiLDHGgafemXer9bo1zmcY5oCs0bmgoxgLr2ruPWUu0TbGZQhkePMD0XgySqtRg3ieUr2BnSB2xvw2FSUjOeamQHfOCa9YR.put(var2, var6);
      return var6;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(List var1, Class var2, Object var3) {
      for (Method var7 : var2.getDeclaredMethods()) {
         if (this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7)) {
            var1.add(
               new MioType0863(
                  this.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var2), var2, var3, var7
               )
            );
         }
      }

      if (var2.getSuperclass() != null) {
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2.getSuperclass(), var3);
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Method var1) {
      if (!var1.isAnnotationPresent(MioContract0703.class)) {
         return false;
      } else if (var1.getReturnType() != void.class) {
         return false;
      } else {
         return var1.getParameterCount() != 1 ? false : !var1.getParameters()[0].getType().isPrimitive();
      }
   }

   protected MioType0863.MioContract0864 m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Class var1) {
      synchronized (this.m$$sLYPlyrNJiVP4fVqfJONKQaO2s2RafryIwm8zHi8xVCKWMqe6ZCrE2FYylRXKY9HKiaOF8uvGJyB9DPz6x20AIWmF3vQYaz6k) {
         for (MioType0280.MioType0281 var4 : ((java.util.List<me.mioclient.MioType0280.MioType0281>) (java.util.List) (this.m$$sLYPlyrNJiVP4fVqfJONKQaO2s2RafryIwm8zHi8xVCKWMqe6ZCrE2FYylRXKY9HKiaOF8uvGJyB9DPz6x20AIWmF3vQYaz6k))) {
            if (var1.getName().startsWith(var4.a)) {
               return var4.b;
            }
         }
      }

      throw new MioType1565(var1);
   }

   private record MioType0281(String a, MioType0863.MioContract0864 b) {
      private static int protectionSeed;
   }
}
