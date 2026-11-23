package me.mioclient;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;

public final class MioType1483 implements MioType1367.MioContract1368 {
   private final Map m$$2xdq3Jn4w4FKRjaqt5DIuZV1wJTAW5oWC9JywbJ1m0OZYqV7G5cHipqbRcrlitAmC0f5tNarlHSxbrYV641RS6HCnhuuPpDPW = new ConcurrentHashMap();
   private final Runnable m$$VxACxhlHqJVmxbaDgzU7uKpY6KIoSmIFcv3opPTj43kdOiD0WXQdwuJIn4dFpOFafS38Y2h3tEs2btW8qlRC1SPwudaFm3qPG;

   public MioType1483(Runnable var1) {
      this.m$$VxACxhlHqJVmxbaDgzU7uKpY6KIoSmIFcv3opPTj43kdOiD0WXQdwuJIn4dFpOFafS38Y2h3tEs2btW8qlRC1SPwudaFm3qPG = var1;
   }

   @MioContract0703
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      Map var2 = this.m$$2xdq3Jn4w4FKRjaqt5DIuZV1wJTAW5oWC9JywbJ1m0OZYqV7G5cHipqbRcrlitAmC0f5tNarlHSxbrYV641RS6HCnhuuPpDPW;
      Collection var10000 = var2.values();
      Predicate<Long> lambdaLocal4 = var0 -> {
         long var10000x = System.currentTimeMillis();
         Long var1x = var0;
         return var10000x > var1x;
      };
      Collection var3 = var10000;
      var3.removeIf(lambdaLocal4);
   }

   @MioContract0703
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0577 var1) {
      Map var10000 = this.m$$2xdq3Jn4w4FKRjaqt5DIuZV1wJTAW5oWC9JywbJ1m0OZYqV7G5cHipqbRcrlitAmC0f5tNarlHSxbrYV641RS6HCnhuuPpDPW;
      MioType0577 var2 = var1;
      BlockPos var10001 = var2.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
      long var3 = System.currentTimeMillis() + 1000L;
      Long var7 = var3;
      BlockPos var6 = var10001;
      Map var5 = var10000;
      var5.put(var6, var7);
   }

   @Override
   public void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(BlockPos var1, BlockState var2) {
      BlockPos var5 = var1;
      Map var4 = this.m$$2xdq3Jn4w4FKRjaqt5DIuZV1wJTAW5oWC9JywbJ1m0OZYqV7G5cHipqbRcrlitAmC0f5tNarlHSxbrYV641RS6HCnhuuPpDPW;
      Long var3 = (Long)var4.remove(var5);
      if (var3 != null) {
         long var10000 = System.currentTimeMillis();
         Long var6 = var3;
         if (var10000 < var6) {
            Runnable var7 = this.m$$VxACxhlHqJVmxbaDgzU7uKpY6KIoSmIFcv3opPTj43kdOiD0WXQdwuJIn4dFpOFafS38Y2h3tEs2btW8qlRC1SPwudaFm3qPG;
            var7.run();
         }
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(ChunkPos var1, WorldChunk var2) {
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(ChunkPos var1, WorldChunk var2) {
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
