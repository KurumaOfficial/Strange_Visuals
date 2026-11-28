package pulse;

import aethereal.NativeMethodLookup;

@kB(
   a = "Aspect Ratio",
   b = "Изменяет соотношение сторон экрана",
   c = kz.VISUALS,
   d = "Меняет соотношение сторон изображения: 16:9, 4:3, 21:9, 1:1 или свой вариант. При включении картинка плавно перестраивается к выбранному соотношению, а не прыгает. Для варианта «Кастом» задайте `Соотношение` от 0.5 до 3.0: значение 1.78 примерно соответствует 16:9. Растягивает или сжимает картинку, поэтому интерфейс может выглядеть вытянутым."
)
public class mu extends kA {
   public final qG c;
   public final qH d;
   private final Z g;
   private boolean h;

   public mu() {
      this.compiled$init$5e8b4fde$1449();
   }

   @Override
   public native void e();

   @Override
   public native void f();

   public native float p();

   private native float r();

   static {
      NativeMethodLookup.lookup(mu.class, 1358);
   }
}
