package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;

@kB(
   a = "Custom Sounds",
   b = "Заменяет игровые звуки своими: удар, тотем, дезориентация, явная пыль, трапки и пласты",
   c = kz.VISUALS,
   d = "Заменяет игровые звуки своими: удар, тотем, дезориентацию, явную пыль, трапки и пласты. Для удара можно выбрать готовый звук или `Свой` из папки `pulse_sounds/hitsounds`; `Только при крите` играет его лишь на крит. Остальные звуки включаются отдельными переключателями и берут файлы из папок `pulse_sounds`. Принимаются .wav и .mp3; пустая папка выключает ванильный звук. `Звуки построек` включает замену звуков трапок и пластов разом, так как их звук общий."
)
public class mC extends kA {
   private static final String c = "Свой";
   private static final String d = "Файл из папки; .wav и .mp3. Пустая папка - ванильный звук просто выключается";
   private static final String[] g;
   private static final Identifier h;
   private static final Identifier i;
   private static final Identifier j;
   private final qJ k;
   private final qz l;
   private final qG m;
   private final qC n;
   private final qH o;
   private final qz p;
   private final qJ q;
   private final qz r;
   private final qC s;
   private final qH t;
   private final qJ u;
   private final qz v;
   private final qC w;
   private final qH x;
   private final qJ y;
   private final qz z;
   private final qC A;
   private final qH B;
   private final qJ C;
   private final qz D;
   private final qC E;
   private final qH F;
   private final qC G;
   private final qH H;
   private final qJ I;
   private final qz J;
   private final no K;
   private LivingEntity L;

   public mC() {
      this.compiled$init$5e8b4fac$1458();
   }

   @Override
   public native void f();

   @EventHandler
   public native void a(bP var1);

   @EventHandler
   public native void a(bU var1);

   @EventHandler
   public native void a(cg var1);

   private native void a(cg var1, qC var2, qH var3);

   private native float a(SoundInstance var1);

   @EventHandler
   public native void a(cf var1);

   @EventHandler
   public native void a(cr var1);

   @EventHandler
   public native void a(cs var1);

   static {
      NativeMethodLookup.lookup(mC.class, 1367);
      compiled$clinit$5e8b4fac();
   }
}
