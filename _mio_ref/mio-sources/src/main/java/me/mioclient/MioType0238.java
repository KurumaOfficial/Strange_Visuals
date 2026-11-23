package me.mioclient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class MioType0238 implements MioContract1416 {
   private final List m$$GYlMuPOxOk5cSlIFyp2D3IWtxVAqjBO6dPttNMcCGYfNXobWN0CyCgju5l7XTy1BACQXG5aDrXJeOw31uJEqb308E3zdLJ7Pp = new ArrayList();
   private final Map m$$B9XiImlNK8yXJV3wWSdnEoLldnb59aCCAR85t2Hh4Ctw4YaOJ4tMPxjzHddy3vRAV9YiwcmHwdJ9qRqrjbxL0meow3eYAS3J1 = new HashMap();
   private Block m$$SW9NP9wVWtNKPZ49mmNwDYxjw0QuRTHncHNuypHEiVdCnP97KymXOnYmdu8QwVwNgiojbzsQRVIxxblDkgsIky3k6tePXpPti;

   public synchronized void m$$EFqldQg2shL2M4Rne8cO9bL7gmrkQjRt3U6Fey3i9uI7UyEiE1ljnKCSifJAgmtPWm6kWuno7zpM4CcvYzwKoMQ4GbchQohNH(BlockPos var1, int var2) {
      Map var10000 = this.m$$B9XiImlNK8yXJV3wWSdnEoLldnb59aCCAR85t2Hh4Ctw4YaOJ4tMPxjzHddy3vRAV9YiwcmHwdJ9qRqrjbxL0meow3eYAS3J1;
      long var4 = System.currentTimeMillis();
      Long var8 = var4;
      BlockPos var7 = var1;
      Map var6 = var10000;
      var6.put(var7, var8);
      BlockPos var10 = var1;
      ClientWorld var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var3 = ((World)var9).getBlockState(var10);
      BlockState var11 = var3;
      if (!((AbstractBlockState)var11).isAir()) {
         BlockState var12 = var3;
         this.m$$SW9NP9wVWtNKPZ49mmNwDYxjw0QuRTHncHNuypHEiVdCnP97KymXOnYmdu8QwVwNgiojbzsQRVIxxblDkgsIky3k6tePXpPti = ((AbstractBlockState)var12).getBlock();
      }
   }

   public synchronized void m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(int var1) {
      Map var10000 = this.m$$B9XiImlNK8yXJV3wWSdnEoLldnb59aCCAR85t2Hh4Ctw4YaOJ4tMPxjzHddy3vRAV9YiwcmHwdJ9qRqrjbxL0meow3eYAS3J1;
      BiConsumer<BlockPos, Long> lambdaLocal3 = this::m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ;
      Map var2 = var10000;
      var2.forEach(lambdaLocal3);
      List var8 = this.m$$GYlMuPOxOk5cSlIFyp2D3IWtxVAqjBO6dPttNMcCGYfNXobWN0CyCgju5l7XTy1BACQXG5aDrXJeOw31uJEqb308E3zdLJ7Pp;
      Map var4;
      Consumer<BlockPos> lambdaLocal6 = (var4 = this.m$$B9XiImlNK8yXJV3wWSdnEoLldnb59aCCAR85t2Hh4Ctw4YaOJ4tMPxjzHddy3vRAV9YiwcmHwdJ9qRqrjbxL0meow3eYAS3J1)::remove;
      List var5 = var8;
      var5.forEach(lambdaLocal6);
      List var7 = this.m$$GYlMuPOxOk5cSlIFyp2D3IWtxVAqjBO6dPttNMcCGYfNXobWN0CyCgju5l7XTy1BACQXG5aDrXJeOw31uJEqb308E3zdLJ7Pp;
      var7.clear();
   }

   public synchronized boolean m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(BlockPos var1, int var2) {
      BlockPos var4 = var1;
      Map var3 = this.m$$B9XiImlNK8yXJV3wWSdnEoLldnb59aCCAR85t2Hh4Ctw4YaOJ4tMPxjzHddy3vRAV9YiwcmHwdJ9qRqrjbxL0meow3eYAS3J1;
      return var3.containsKey(var4);
   }

   public Block m$$7MV04vj6yATyHAy3jRMLusFYpjTRNsWQgWt4sKK4gN6iERY21ajp1oBKOqE0y5CkmyoI8WTVlpjV2qGny9coZgsP6dJPhQv2Q(int var1) {
      return this.m$$SW9NP9wVWtNKPZ49mmNwDYxjw0QuRTHncHNuypHEiVdCnP97KymXOnYmdu8QwVwNgiojbzsQRVIxxblDkgsIky3k6tePXpPti;
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockPos var1, long var2) {
      if (System.currentTimeMillis() - var2 >= 200L) {
         BlockPos var5 = var1;
         List var4 = this.m$$GYlMuPOxOk5cSlIFyp2D3IWtxVAqjBO6dPttNMcCGYfNXobWN0CyCgju5l7XTy1BACQXG5aDrXJeOw31uJEqb308E3zdLJ7Pp;
         var4.add(var5);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
