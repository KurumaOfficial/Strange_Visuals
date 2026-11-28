package pulse;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface kB {
   String a();

   String b();

   kz c();

   String d() default "";
}
