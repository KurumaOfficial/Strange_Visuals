package me.mioclient;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;

public class MioType0367 {
   private final Map m$$ppqnxoOXjVd3BxoMwvnKY5hbC8QzdkzCn2tIuJz4rYlsGdWS8dD4RVvOCDz1WCa5SS8HYunnphN22sOn0bTqPjtCnAkD7wZ6b = new HashMap();

   public void m$$GlddiBCu1lrKUgLrYvsJdiVqsNVfTgyvFC5SlQXESKJ7GWqUnYco0c7L7itaw91bRtTPeP4Oynxlxk8vS7qpGVWk1Ja9HjjqS(int var1) {
      Map var2 = this.m$$ppqnxoOXjVd3BxoMwvnKY5hbC8QzdkzCn2tIuJz4rYlsGdWS8dD4RVvOCDz1WCa5SS8HYunnphN22sOn0bTqPjtCnAkD7wZ6b;
      Collection var10000 = var2.values();
      Consumer<MioType1725> lambdaLocal4 = MioType1725::m$$NwCasRiFSHiauOh6hDuYtai5Fid8IYB1VIh87MiqCDYdnJv9kMTXNtYkBgOuDOv6Pj3VgZHKgFOVzYXOSWCHWikBsIQfyw2WU;
      Collection var3 = var10000;
      var3.forEach(lambdaLocal4);
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208 var1) {
      BlockPos var2 = null;
      Map var5 = this.m$$ppqnxoOXjVd3BxoMwvnKY5hbC8QzdkzCn2tIuJz4rYlsGdWS8dD4RVvOCDz1WCa5SS8HYunnphN22sOn0bTqPjtCnAkD7wZ6b;
      Collection var6 = var5.values();
      Iterator var3 = var6.iterator();

      while (true) {
         Iterator var7 = var3;
         if (!var7.hasNext()) {
            if (var2 != null) {
               BlockPos var16 = var2;
               Map var15 = this.m$$ppqnxoOXjVd3BxoMwvnKY5hbC8QzdkzCn2tIuJz4rYlsGdWS8dD4RVvOCDz1WCa5SS8HYunnphN22sOn0bTqPjtCnAkD7wZ6b;
               var15.remove(var16);
            }

            return;
         }

         Iterator var8 = var3;
         MioType1725 var4 = (MioType1725)var8.next();
         MioType1208 var10 = var1;
         MioType1725 var9 = var4;
         var9.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10);
         int var12 = 754814309;
         MioType1725 var11 = var4;
         if (var11.m$$9OFv2PoQk1WoGryWQRzJEPzFauZG2PtWpHTek3tyZcCk5ihJ6oO6sC6wKzuJKeW72UfTnb9yctIlrUrXUpmBU0XDlWzLOnGNE(var12)) {
            int var14 = -1960116251;
            MioType1725 var13 = var4;
            var2 = var13.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var14);
         }
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, float var2) {
      Map var10000 = this.m$$ppqnxoOXjVd3BxoMwvnKY5hbC8QzdkzCn2tIuJz4rYlsGdWS8dD4RVvOCDz1WCa5SS8HYunnphN22sOn0bTqPjtCnAkD7wZ6b;
      Function<BlockPos, MioType1725> lambdaLocal6 = var1x -> new MioType1725(var1x, var2);
      BlockPos var5 = var1;
      Map var4 = var10000;
      MioType1725 var3 = ((me.mioclient.MioType1725) (java.lang.Object) (var4.computeIfAbsent(var5, lambdaLocal6)));
      int var9 = 455845771;
      float var8 = var2;
      MioType1725 var7 = var3;
      var7.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var8, var9);
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockPos var1, float var2) {
      Map var10000 = this.m$$ppqnxoOXjVd3BxoMwvnKY5hbC8QzdkzCn2tIuJz4rYlsGdWS8dD4RVvOCDz1WCa5SS8HYunnphN22sOn0bTqPjtCnAkD7wZ6b;
      Function<BlockPos, MioType1725> lambdaLocal6 = var1x -> new MioType1725(var1x, var2);
      BlockPos var5 = var1;
      Map var4 = var10000;
      MioType1725 var3 = ((me.mioclient.MioType1725) (java.lang.Object) (var4.computeIfAbsent(var5, lambdaLocal6)));
      int var9 = 455845771;
      float var8 = var2;
      MioType1725 var7 = var3;
      var7.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var8, var9);
      int var12 = 455845771;
      float var11 = var2;
      MioType1725 var10 = var3;
      var10.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var11, var12);
   }

   public void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(int var1) {
      Map var2 = this.m$$ppqnxoOXjVd3BxoMwvnKY5hbC8QzdkzCn2tIuJz4rYlsGdWS8dD4RVvOCDz1WCa5SS8HYunnphN22sOn0bTqPjtCnAkD7wZ6b;
      var2.clear();
   }

   public void m$$w1HEnoVgfYTB1ixiZcKPnW9Gh2GiIH8aPHK8lVGcIwllzmVIOmr8q2c9RxlZfSxacN3h79QbPhGQaVzvIXxIbPKJlzCBvH2xg(BlockPos var1, int var2) {
      BlockPos var4 = var1;
      Map var3 = this.m$$ppqnxoOXjVd3BxoMwvnKY5hbC8QzdkzCn2tIuJz4rYlsGdWS8dD4RVvOCDz1WCa5SS8HYunnphN22sOn0bTqPjtCnAkD7wZ6b;
      var3.remove(var4);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
