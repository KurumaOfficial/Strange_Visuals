package me.mioclient;

import java.util.function.BiFunction;
import net.minecraft.util.math.MathHelper;

public enum MioEnum1753 implements MioContract1193, MioContract1416 {
   TOP_LEFT(
      "top_left",
      MioEnum1697.TOP,
      MioEnum0112.LEFT,
      (var0, var1) -> MioType1216.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         0.0F, 0.0F, 10.0F, 10.0F, -1632228768
      )
   ),
   TOP_RIGHT(
      "top_right",
      MioEnum1697.TOP,
      MioEnum0112.RIGHT,
      (var0, var1) -> MioType1216.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         var0 - 10, 0.0F, 10.0F, 10.0F, -1632228768
      )
   ),
   BOTTOM_LEFT(
      "bottom_left",
      MioEnum1697.BOTTOM,
      MioEnum0112.LEFT,
      (var0, var1) -> MioType1216.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         0.0F, var1 - 10, 10.0F, 10.0F, -1632228768
      )
   ),
   BOTTOM_RIGHT(
      "bottom_right",
      MioEnum1697.BOTTOM,
      MioEnum0112.RIGHT,
      (var0, var1) -> MioType1216.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         var0 - 10, var1 - 10, 10.0F, 10.0F, -1632228768
      )
   ),
   TOP_CENTER(
      "top_center",
      MioEnum1697.TOP,
      MioEnum0112.CENTER,
      (var0, var1) -> MioType1216.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         var0.intValue() / 2.0F - 10.0F, 0.0F, 10.0F, 10.0F, -1632228768
      )
   ),
   NONE(
      "none",
      MioEnum1697.FREE,
      MioEnum0112.FREE,
      (var0, var1) -> MioType1216.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         0.0F, 0.0F, var0.intValue(), var1.intValue(), -1632228768
      )
   );

   private final String m$$pKqjXT4Mg3hxYAEq0i7Imi8NYlKaNKcTc8yf1IZFGMECLzEUzJievB3HtED7eQwYuH38OlWhC0FSdUIBq4RIeQPtvRXouvnRc;
   private final MioEnum1697 m$$cwsdsfCFtzaIzPzKnmPxjpHgKOOa7unUHbKb576avwqxy8VYVEipiyddkNMpaFQEbfOHQ7kPZXXwh4wLO9aqGaQfcMftto8Fk;
   private final MioEnum0112 m$$DCUem4DeRvZqC9mZ25Je1wezhZAP5y7OxIilMrEWvnWA4AGAVQtJXhpVPRRmlbV4fCCUjtQpLGtOqEAI0DfHQmNwQTWVqvZnh;
   private final BiFunction<Integer, Integer, MioType1216> m$$UuqNgsbEuXg5fnn6HzyVhBDvpP3SpwXYKzm2M9QZ7URDlDkwKvjF5q89uFmmhAWi3D0OmKrK7JLrwzIzVWypuRWkfqhVXpSEv;

   MioEnum1753(String var3, MioEnum1697 var4, MioEnum0112 var5, BiFunction<Integer, Integer, MioType1216> var6) {
      this.m$$pKqjXT4Mg3hxYAEq0i7Imi8NYlKaNKcTc8yf1IZFGMECLzEUzJievB3HtED7eQwYuH38OlWhC0FSdUIBq4RIeQPtvRXouvnRc = var3;
      this.m$$cwsdsfCFtzaIzPzKnmPxjpHgKOOa7unUHbKb576avwqxy8VYVEipiyddkNMpaFQEbfOHQ7kPZXXwh4wLO9aqGaQfcMftto8Fk = var4;
      this.m$$DCUem4DeRvZqC9mZ25Je1wezhZAP5y7OxIilMrEWvnWA4AGAVQtJXhpVPRRmlbV4fCCUjtQpLGtOqEAI0DfHQmNwQTWVqvZnh = var5;
      this.m$$UuqNgsbEuXg5fnn6HzyVhBDvpP3SpwXYKzm2M9QZ7URDlDkwKvjF5q89uFmmhAWi3D0OmKrK7JLrwzIzVWypuRWkfqhVXpSEv = var6;
   }

   @Override
   public String getName() {
      return this.m$$pKqjXT4Mg3hxYAEq0i7Imi8NYlKaNKcTc8yf1IZFGMECLzEUzJievB3HtED7eQwYuH38OlWhC0FSdUIBq4RIeQPtvRXouvnRc;
   }

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3) {
      return this.m$$HQejc0N44zxvbXdSpcTT4yWXyJWjudx9afQsHgzS4OFogUqZBW5yDZMBlznozpcCoObYBCH9qVeFHmJEmzyVbuZIp89IWNKFK()
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            MathHelper.clamp(
               var1, 0.0, m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth()
            ),
            MathHelper.clamp(
               var3, 0.0, m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight()
            )
         );
   }

   public MioType1216 m$$HQejc0N44zxvbXdSpcTT4yWXyJWjudx9afQsHgzS4OFogUqZBW5yDZMBlznozpcCoObYBCH9qVeFHmJEmzyVbuZIp89IWNKFK() {
      return this.m$$UuqNgsbEuXg5fnn6HzyVhBDvpP3SpwXYKzm2M9QZ7URDlDkwKvjF5q89uFmmhAWi3D0OmKrK7JLrwzIzVWypuRWkfqhVXpSEv
         .apply(
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth(),
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight()
         );
   }

   public MioEnum1697 m$$Sy4V2Jv8AhRmIzc7WRNNXC3SayudytBofmorh2c5Qn4RVQrycFuShuR8GzjocEXZJF1grhoCWkPmpqaS526bPYZMx54LCCJ5j() {
      return this.m$$cwsdsfCFtzaIzPzKnmPxjpHgKOOa7unUHbKb576avwqxy8VYVEipiyddkNMpaFQEbfOHQ7kPZXXwh4wLO9aqGaQfcMftto8Fk;
   }

   public MioEnum0112 m$$VCaNFt5gjxCzH67bbURizbutuKYq7Ll6xRkYY7qQyCDBSJi0NLlj7RyjL27ck2oNMbZF5eKkXQ0sb5IaWsPjhFBs7MVigXhrX() {
      return this.m$$DCUem4DeRvZqC9mZ25Je1wezhZAP5y7OxIilMrEWvnWA4AGAVQtJXhpVPRRmlbV4fCCUjtQpLGtOqEAI0DfHQmNwQTWVqvZnh;
   }

   // $VF: synthetic method
   private static MioEnum1753[] m$$vzzq48PqBq7C8Va2qKzQbA2x2IKQ7Zf5feNrLDr4jeRluXGfiYCpRE2Gn6wRvcEYMkHppSdGkoxWDsXyZW81VUYCcI9E6CFBQ() {
      return new MioEnum1753[]{TOP_LEFT, TOP_RIGHT, BOTTOM_LEFT, BOTTOM_RIGHT, TOP_CENTER, NONE};
   }
}
