package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;

@kB(
   a = "Client Color",
   b = "Настройка основного цвета клиента",
   c = kz.HUD,
   d = "Задаёт основной цвет клиента, которым окрашены его элементы. Режим выбирается в настройке `Режим`: `Статичный` дает один цвет из `Цвет`, `Градиент` плавно переходит между `Цвет #1` и `Цвет #2`, а `Астольфо`, `Радуга` и `Хэллоуин` меняют цвет сами по кругу. Условий нет, в чат ничего не отправляется и деньги не тратятся. Другие модули, например Fog Blur, могут брать этот цвет для своей подкраски."
)
public class kE extends kA {
   public final qG c;
   public final qA d;
   public final qA g;
   public final qA h;
   private static final Color[] i;
   private static final Color[] j;
   private static final int k = 4000;
   private static final int l = 6000;
   private static final int m = 6000;

   public kE() {
      this.compiled$init$5e8b4f70$1327();
   }

   public native Color p();

   public native int q();

   private native Color a(Color var1, Color var2, long var3);

   private native Color a(Color[] var1, long var2);

   private native Color a(long var1);

   private native float b(long var1);

   private native float c(long var1);

   private native Color a(Color var1, Color var2, float var3);

   static {
      NativeMethodLookup.lookup(kE.class, 1241);
      compiled$clinit$5e8b4f70();
   }
}
