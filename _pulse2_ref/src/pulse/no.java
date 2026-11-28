package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.function.BiConsumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.phys.Vec3;

public final class no implements jY {
   private static final long a = 300L;
   private static final long b = 1500L;
   private final Queue<mb> c;
   private final Map<BlockPos, no.a> d;

   public no() {
      this.compiled$init$5e8b4ff7$1512();
   }

   public native boolean a(ClientboundSoundPacket var1);

   public native void a(BiConsumer<md, Float> var1);

   public native void a();

   private static native md a(List<mb> var0);

   private static native boolean a(List<mb> var0, mg var1);

   private static native md b(List<mb> var0);

   private static native EnumSet<md> a(mb var0);

   private static native Identifier a(Holder<SoundEvent> var0);

   static {
      NativeMethodLookup.lookup(no.class, 1418);
   }

   private static final class a {
      private final List<mb> a;
      private Vec3 b;
      private long c;
      private boolean d;

      private a() {
         this.compiled$init$68f732f4$1511();
      }

      static {
         NativeMethodLookup.lookup(no.a.class, 1417);
      }
   }
}
