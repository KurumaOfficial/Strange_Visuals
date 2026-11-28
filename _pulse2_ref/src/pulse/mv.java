package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Atmosphere",
   b = "Своё время суток и погода в мире",
   c = kz.VISUALS,
   d = "Меняет время суток и погоду только у вас, на экране. `Время суток` - день, закат, ночь, полночь, рассвет или «Как на сервере». `Погода` - ясно, дождь, снег, гроза или «Как на сервере». Смена плавная, работает только в мире. Время меняется, даже если сервер его присылает, и видите это только вы. В режиме «Снег» вместо дождя падает снег, а небо остаётся ясным. Значение «Как на сервере» отключает подмену."
)
public class mv extends kA {
   private static final String c = "Как на сервере";
   private final qG d;
   private final qG g;
   private final Z h;
   private final Z i;
   private final Z j;

   public mv() {
      this.compiled$init$5e8b4fdf$1450();
   }

   @EventHandler
   public native void a(cr var1);

   private static native void a(Z var0, double var1, double var3);

   @EventHandler
   public native void a(cf var1);

   public native boolean p();

   public native boolean q();

   public native boolean r();

   public native long s();

   public native float t();

   public native float u();

   public native float v();

   private native long w();

   private native float x();

   private native float y();

   static {
      NativeMethodLookup.lookup(mv.class, 1359);
   }
}
