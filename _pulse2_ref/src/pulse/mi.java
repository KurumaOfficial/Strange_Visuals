package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class mi implements jY {
   public static final long a = 1000L;
   public static final long b = 1500L;
   private static final double c = 24.0;
   private static final double d = 3.0;
   private final Queue<mb> g;
   private final List<mb> h;
   private final Set<BlockPos> i;
   private final List<mi.a> j;

   public mi() {
      this.compiled$init$5e8b4fd2$1436();
   }

   public native void a(ClientboundSoundPacket var1);

   public native void a(boolean var1, boolean var2);

   public native mi.a a(md var1, Vec3 var2, double var3, long var5, long var7);

   public native void a();

   private native md a(Player var1);

   private native Identifier a(Holder<SoundEvent> var1);

   static {
      NativeMethodLookup.lookup(mi.class, 1346);
   }

   public record a() {
      private final BlockPos a;
      private final md b;
      private final long c;

      public a(BlockPos var1, md var2, long var3) {
         this.compiled$init$68f6a80f$1435(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native BlockPos a();

      public native md b();

      public native long c();

      static {
         NativeMethodLookup.lookup(mi.a.class, 1345);
      }
   }
}
