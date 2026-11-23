package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.BiConsumer;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class MioType1367 implements MioContract1416 {
   private final int m$$PRDngpmNpmAceo71eYLYuSCoX7j3H4dZMFiavulBDDoCCt4cuC1CKYh1XBNhKvo8aYFysiZhD4V3UwjfQtPo8jlrlCTkGd0Mx;
   private final BiConsumer<ChunkPos, WorldChunk> m$$0LpOoDN9lPZSrSUn8ZsHIAyBt0nCbUhEa2wpjCSMXJ9JBjShFMRtthmItuCerqezLhWsS0nBhi4OU7JKXeG2PFZMBVpswpRwB;
   private final BiConsumer m$$Gja7oU7llNk97otSoQcxw6bBUq3z3U5dXF8o9H4jwJVbipKOGjyORhbqtVzIi8ir2hbxPUpHdb2txo0ae4NX7ZalC6cnl9qnb;
   private final BiConsumer m$$KlHlkBboeOnGR0I3fL3bL11ZQAF3r3IelIeclIaPL5NQSeGYvNQjQIkoLwgfr2fZGepkZQu6WzDycLdMvhiupXHTZ6rk5J1XG;
   private ExecutorService m$$YtDx6lT1CtuEZ5sSFBAjWneiJlxZFGQIyyR00zypSgWMcVxldXP6vFZuPE7iTF6q7mcRTJ8J79lhNkO5L6CoJH5lMtfneMKHf;
   private static int protectionSeed = 2071611784;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   public MioType1367(int var1, BiConsumer<ChunkPos, WorldChunk> var2, BiConsumer var3, BiConsumer var4) {
      this.m$$PRDngpmNpmAceo71eYLYuSCoX7j3H4dZMFiavulBDDoCCt4cuC1CKYh1XBNhKvo8aYFysiZhD4V3UwjfQtPo8jlrlCTkGd0Mx = var1;
      this.m$$0LpOoDN9lPZSrSUn8ZsHIAyBt0nCbUhEa2wpjCSMXJ9JBjShFMRtthmItuCerqezLhWsS0nBhi4OU7JKXeG2PFZMBVpswpRwB = var2;
      this.m$$Gja7oU7llNk97otSoQcxw6bBUq3z3U5dXF8o9H4jwJVbipKOGjyORhbqtVzIi8ir2hbxPUpHdb2txo0ae4NX7ZalC6cnl9qnb = var3;
      this.m$$KlHlkBboeOnGR0I3fL3bL11ZQAF3r3IelIeclIaPL5NQSeGYvNQjQIkoLwgfr2fZGepkZQu6WzDycLdMvhiupXHTZ6rk5J1XG = var4;
   }

   public MioType1367(int var1, MioType1367.MioContract1368 var2) {
      this(
         var1,
         var2::m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ,
         ((java.util.function.BiConsumer<net.minecraft.util.math.ChunkPos, net.minecraft.world.chunk.WorldChunk>) (var2::m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs)),
         ((java.util.function.BiConsumer<net.minecraft.util.math.BlockPos, net.minecraft.block.BlockState>) (var2::m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8))
      );
   }

   public void m$$RI9rRdTmwfyIOe6mkOQn1ytLCFutOioviFkA5OZYaeFoojcV1gI9rmmnOfIcHs5Y004w05HO8qYUiVDS03dHjuO1Qqb64pekd(int var1) {
      int var4 = -241829928 - (-2071611785 | var1) ^ var1 >>> 1;
      int var3 = this.m$$PRDngpmNpmAceo71eYLYuSCoX7j3H4dZMFiavulBDDoCCt4cuC1CKYh1XBNhKvo8aYFysiZhD4V3UwjfQtPo8jlrlCTkGd0Mx;
      MioType1367 var2 = this;
      this.m$$YtDx6lT1CtuEZ5sSFBAjWneiJlxZFGQIyyR00zypSgWMcVxldXP6vFZuPE7iTF6q7mcRTJ8J79lhNkO5L6CoJH5lMtfneMKHf = var2.m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(
         var3, var4
      );
      MioType1367 var6 = this;
      MioType0280 var5 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var5.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var6);
   }

   public void m$$VZ56YGhbA52iVfCVMhxho4zjAfvpjtCsIUks7rTRluJSUHjNYmB38gL32JaQqqkd8Rz4kQ5nzc8wONXI0PuTOWKMjxVqejhsS(int var1) {
      MioType1367 var3 = this;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var3);
      ExecutorService var4 = this.m$$YtDx6lT1CtuEZ5sSFBAjWneiJlxZFGQIyyR00zypSgWMcVxldXP6vFZuPE7iTF6q7mcRTJ8J79lhNkO5L6CoJH5lMtfneMKHf;
      var4.shutdownNow();
      this.m$$YtDx6lT1CtuEZ5sSFBAjWneiJlxZFGQIyyR00zypSgWMcVxldXP6vFZuPE7iTF6q7mcRTJ8J79lhNkO5L6CoJH5lMtfneMKHf = null;
   }

   public void m$$et5sS1ASFljHyF1I7dIPgOtXbQFoReAfAGBHmsZeiAasdSJ0dWeqQRq557npSQDlY8dDNQ2xlWP3LO7HoEAHtnqsONx0yYk84(int var1) {
      ExecutorService var2 = this.m$$YtDx6lT1CtuEZ5sSFBAjWneiJlxZFGQIyyR00zypSgWMcVxldXP6vFZuPE7iTF6q7mcRTJ8J79lhNkO5L6CoJH5lMtfneMKHf;
      var2.shutdownNow();
      int var5 = (393530816 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      int var4 = this.m$$PRDngpmNpmAceo71eYLYuSCoX7j3H4dZMFiavulBDDoCCt4cuC1CKYh1XBNhKvo8aYFysiZhD4V3UwjfQtPo8jlrlCTkGd0Mx;
      MioType1367 var3 = this;
      this.m$$YtDx6lT1CtuEZ5sSFBAjWneiJlxZFGQIyyR00zypSgWMcVxldXP6vFZuPE7iTF6q7mcRTJ8J79lhNkO5L6CoJH5lMtfneMKHf = var3.m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(
         var4, var5
      );
   }

   public void m$$vWY3oEoYcY1KlV69PwSF0X96o6ogB8in1rTwdjPDXN2pRdxcL98kHmuBRG3SZK6I3DXHapchLhY5GH2bJHjbj1BkwBIl0i1UD(int var1) {
      if (this.m$$0LpOoDN9lPZSrSUn8ZsHIAyBt0nCbUhEa2wpjCSMXJ9JBjShFMRtthmItuCerqezLhWsS0nBhi4OU7JKXeG2PFZMBVpswpRwB != null) {
         int var4 = (99317056 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         List var5 = MioType1312.m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio(var4);
         Iterator var2 = var5.iterator();

         while (true) {
            Iterator var6 = var2;
            if (!var6.hasNext()) {
               break;
            }

            Iterator var7 = var2;
            WorldChunk var3 = (WorldChunk)var7.next();
            Runnable var9 = () -> {
               BiConsumer var10000 = this.m$$0LpOoDN9lPZSrSUn8ZsHIAyBt0nCbUhEa2wpjCSMXJ9JBjShFMRtthmItuCerqezLhWsS0nBhi4OU7JKXeG2PFZMBVpswpRwB;
               WorldChunk var2x = var3;
               ChunkPos var10001 = ((Chunk)var2x).getPos();
               WorldChunk var5x = var3;
               ChunkPos var4x = var10001;
               BiConsumer var3x = var10000;
               var3x.accept(var4x, var5x);
            };
            MioType1367 var8 = this;
            var8.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var9);
         }
      }
   }

   @MioContract0703
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1552.MioType1554 var1) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         if (this.m$$KlHlkBboeOnGR0I3fL3bL11ZQAF3r3IelIeclIaPL5NQSeGYvNQjQIkoLwgfr2fZGepkZQu6WzDycLdMvhiupXHTZ6rk5J1XG != null) {
            MioType1552.MioType1554 var8 = var1;
            if (var8.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof BlockUpdateS2CPacket var2
               )
             {
               Runnable var10 = () -> {
                  BiConsumer var10000x = this.m$$KlHlkBboeOnGR0I3fL3bL11ZQAF3r3IelIeclIaPL5NQSeGYvNQjQIkoLwgfr2fZGepkZQu6WzDycLdMvhiupXHTZ6rk5J1XG;
                  BlockUpdateS2CPacket var2x = var2;
                  BlockPos var10001 = var2x.getPos();
                  BlockUpdateS2CPacket var3x = var2;
                  BlockState var6 = var3x.getState();
                  BlockPos var5x = var10001;
                  BiConsumer var4x = var10000x;
                  var4x.accept(var5x, var6);
               };
               MioType1367 var9 = this;
               var9.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var10);
               return;
            }
         }

         if (this.m$$KlHlkBboeOnGR0I3fL3bL11ZQAF3r3IelIeclIaPL5NQSeGYvNQjQIkoLwgfr2fZGepkZQu6WzDycLdMvhiupXHTZ6rk5J1XG != null) {
            MioType1552.MioType1554 var11 = var1;
            if (var11.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ChunkDeltaUpdateS2CPacket var3
               )
             {
               Runnable var13 = () -> {
                  BiConsumer<BlockPos, BlockState> lambdaLocal3 = (var1xx, var2xx) -> {
                     BiConsumer var10000x = this.m$$KlHlkBboeOnGR0I3fL3bL11ZQAF3r3IelIeclIaPL5NQSeGYvNQjQIkoLwgfr2fZGepkZQu6WzDycLdMvhiupXHTZ6rk5J1XG;
                     BlockPos var3x = var1xx;
                     BlockPos var10001 = var3x.toImmutable();
                     BlockState var6 = var2xx;
                     BlockPos var5x = var10001;
                     BiConsumer var4x = var10000x;
                     var4x.accept(var5x, var6);
                  };
                  ChunkDeltaUpdateS2CPacket var2x = var3;
                  var2x.visitUpdates(lambdaLocal3);
               };
               MioType1367 var12 = this;
               var12.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var13);
               return;
            }
         }

         if (this.m$$Gja7oU7llNk97otSoQcxw6bBUq3z3U5dXF8o9H4jwJVbipKOGjyORhbqtVzIi8ir2hbxPUpHdb2txo0ae4NX7ZalC6cnl9qnb != null) {
            MioType1552.MioType1554 var14 = var1;
            if (var14.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof UnloadChunkS2CPacket var4
               )
             {
               UnloadChunkS2CPacket var10000 = var4;

               net.minecraft.util.math.ChunkPos var27;
try {
                  UnloadChunkS2CPacket var15 = var10000;
                  var27 = var15.pos();
               } catch (Throwable var22) {
                  throw new MatchException(var22.toString(), var22);
               }

               ChunkPos var7 = var27;
               ChunkPos var5 = var7;
               ChunkPos var25 = new ChunkPos(var5.x, var5.z);
               int var18 = var25.z;
               int var17 = var25.x;
               ClientWorld var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               WorldChunk var26 = ((World)var16).getChunk(var17, var18);
               Runnable var20 = () -> {
                  WorldChunk var5x = var26;
                  ChunkPos var4x = var25;
                  BiConsumer var3x = this.m$$Gja7oU7llNk97otSoQcxw6bBUq3z3U5dXF8o9H4jwJVbipKOGjyORhbqtVzIi8ir2hbxPUpHdb2txo0ae4NX7ZalC6cnl9qnb;
                  var3x.accept(var4x, var5x);
               };
               MioType1367 var19 = this;
               var19.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var20);
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0277 var1) {
      if (this.m$$0LpOoDN9lPZSrSUn8ZsHIAyBt0nCbUhEa2wpjCSMXJ9JBjShFMRtthmItuCerqezLhWsS0nBhi4OU7JKXeG2PFZMBVpswpRwB != null) {
         Runnable var3 = () -> {
            BiConsumer var10000 = this.m$$0LpOoDN9lPZSrSUn8ZsHIAyBt0nCbUhEa2wpjCSMXJ9JBjShFMRtthmItuCerqezLhWsS0nBhi4OU7JKXeG2PFZMBVpswpRwB;
            MioType0277 var2x = var1;
            WorldChunk var3x = var2x.m$$UmN2r0pwHVH9EPHZOe0V3wS3p1VDp03YsabEmWYCRlm5RtZ1JMHhlYAuLuHUXsBg5BnDhIheJailISNPihFoEHkEZyHdmz47i();
            ChunkPos var10001 = ((Chunk)var3x).getPos();
            MioType0277 var4 = var1;
            WorldChunk var7 = var4.m$$UmN2r0pwHVH9EPHZOe0V3wS3p1VDp03YsabEmWYCRlm5RtZ1JMHhlYAuLuHUXsBg5BnDhIheJailISNPihFoEHkEZyHdmz47i();
            ChunkPos var6 = var10001;
            BiConsumer var5 = var10000;
            var5.accept(var6, var7);
         };
         MioType1367 var2 = this;
         var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var3);
      }
   }

   public ExecutorService m$$hBY5XLfxxaVcHnycj1FUiCgrkVS0U8w6ZfZKd5zveliTdnqwbLtYczc4NhG46FGO9HqyUdNKyhzdGplV0W8odsQSIUB1PE6ci(int var1) {
      return this.m$$YtDx6lT1CtuEZ5sSFBAjWneiJlxZFGQIyyR00zypSgWMcVxldXP6vFZuPE7iTF6q7mcRTJ8J79lhNkO5L6CoJH5lMtfneMKHf;
   }

   private void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Runnable var1) {
      if (this.m$$PRDngpmNpmAceo71eYLYuSCoX7j3H4dZMFiavulBDDoCCt4cuC1CKYh1XBNhKvo8aYFysiZhD4V3UwjfQtPo8jlrlCTkGd0Mx == 0) {
         Runnable var2 = var1;
         var2.run();
      } else {
         Runnable var4 = var1;
         ExecutorService var3 = this.m$$YtDx6lT1CtuEZ5sSFBAjWneiJlxZFGQIyyR00zypSgWMcVxldXP6vFZuPE7iTF6q7mcRTJ8J79lhNkO5L6CoJH5lMtfneMKHf;
         var3.execute(var4);
      }
   }

   private ExecutorService m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(int var1, int var2) {
      byte var4 = 1;
      int var3 = var1;
      int var5 = Math.max(var3, var4);
      return Executors.newFixedThreadPool(var5);
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{-3967999931382485515L, -7690097346259690517L, -6342822642480464399L, -1911714223137657978L};
      c = var0;
      Integer[] var1 = new Integer[4];
      d = var1;
      Object[] var2 = new Object[]{
         "Rt7V\u000fXY{&\u0019lUL}",
         int.class,
         "P8N\u001a&{N0TUkaT:M\tzkT-\u0016>pkY,L\u0014z}",
         "\u0011w.&\u001a_\u000f\u007f4iWE\u0015u-5FO\u0015bv\u0002LO\u0018c,(Fy\u001ed..WO",
         "\u001e#\u0012\u0004#\u0010\u0010*U\f$\u000b]+\u0018M!\u00144u\r\u001c\u0000\u0010A)\u000e\u001a\u0003\u0013\u0017\u000fR\u0005$\u0019>)q<\u0002+K*w!r9\u0004'm\"&<K6t_\u0001\u0013\t\u000fv*\b\u0014>\u0000OP\u001e\u000e\u00065r\u000f\f\u0016\u0015pU\u0003\u001d%E0Q\u001f=\u0011\u000b/}\u0004;\u0011)7R!\u00191\u0011rM\u00109(!.]:\r",
         "pKi RInCso0Ui^",
         "/ \u0010\u0019k*1(\nV\f+ 3\u0007\f*-",
         "KvZ,b)@yKc\u0003'KrO9",
         "7\u0011m^mk9\u0018*Vjpt\u0019g\u0017iW\u0014>%ZGM\nM2\u000b5`\t\u0010 rPA\u0011\u0018\r\u0000M|1.\u0000EB0\u0019\f\u0015ebJ+\u00069jNK16\u0002R27\u001c02TVF\u0017<\fggC1\u001c%\u0000va\u0010\u000e\u0014\u0006w4b\u0000\u0014\u007flA\u001f:0aRH8\u00079^6V3\"sE3",
         "}jZ\u001f`\u001fveKP\u001c\u0006yeM\u001c\"\u0016",
         void.class,
         boolean.class,
         "\u000f\u0007fG5_\u0011\u000f|\b}_\u000b\u0005dOtDK$yetD\u0016\u0013}Ci",
         "\u007fw{G|%\u007fwl\u001bp*e<l\u0005p?bM=Q t",
         "llf{Ftllq'J{v'q9JnqV#l\u0019.",
         "1g:\\ex?n}Tbcro0\u00155m\u00127\"aDf\u0017peZD$>R%|Tb\u001dcZt9\\*x\\EMpnRCI:/ixVBN`\u0018aNKCY2uNdX|.Iu\u0006oG)vs~Cd=J^\biCnJ^T]M\u000f0fD;!\u0015F hON\u000fUM@K",
         "M~\"!\u001f^Cwe)\u0018E\u000ev(hOVYQ:\"\ftzK\u007f:\u001fF\u0014B4\u001dO]\u0019AC;\u0001g\u0014,8>=fbLI)FfyAg8\u0004VH/@<9v\u0011zZx0PyxB\u001d2ZE+X\bD@ctn\r\u0002bOi\\\t\u001bEsP{\u00035_iU[\u0015\u001c\u0007E\"B~5",
         "@\nsF`\u001b@\nd\u001al\u0014ZAd\u0004l\u0001]05^?D",
         "c?o\b\u0010[c?xT\u001cTytxJ\u001cA~\u0005)\u0015N\n",
         "\u00001XE-\t\u00001O\u0019!\u0006\u001azO\u0007!\u0013\u001d\u000b\u001e]xP",
         "Pbo^RFPbx\u0002^IJ)x\u001c^\\MX-C\u0007",
         "hWi*e2hW~vi=r\u001c~hi(um/2>m",
         "\u001bO\fY\u00126\u0015FKQ\u0015-XG\u0006\u0010\b6!KUQ\u0018aGBTc-n\u0018zv@\u000e\u00184\u001aFM\f\u0015NXQB\u0017<\u001fb\u0013D\u0012j:huV27G\u0013D\u0007J\u0013\u001fYru,5%SxG\u000b\u000b\u0018HoS\u00168/\u001b\u0011\f#n@dd\u0005#h/[wx\u0001+\u001egW@\u000e\rBH\u0010RC",
         "\u0007q%6h\u0012\u0007q2jd\u001d\u001d:2td\b\u001aKc-<M",
         "S,hI5hX#y\u0006OlK\"iIyh\\",
         "g \u001f|@>l/\u000e3=&\u007f(\u0007z",
         "]{/^\u007f9SrhVx\"\u001es%\u0017S\u0015G[d_]`\u007fsD\u0000z\u0011_zPUXn\u0006YeXo\u0007B)vG#8Rmie_\u0013~xgtT\u0019r)tYT\u0019hZfYw\u0005C\u007fUtW\u0001uih\u000b[\u001fa|jr\\a\u0002yie \u000fDNK_q0\u0004K6~Z3d'D~W",
         long.class,
         "3~$2\u001e\u00193~3n\u0012\u0016)53p\u0012\u0003.Db*@G",
         "\rB~\u001cfA\u0018R|\u000f\u0016\u001e\u000bWw\u0006z,_\u0012,Y'{\n\u0013t\u0005u\u001a\u0017Yg\u0019\u0016",
         "X*y'\u0011RE`yz~ZXlt|\u0012h\u0005,%$~\u0006\rrxc\u0015\u0006Mjf\u001bG\u0007W|lpGGOb\u0014*\u0015MZ.ie\u0006D[\u0010",
         "Psg3\u0012[\u0013|08nC\u0001iwJSO\u0005ss#SL\r}\u000b",
         "]`o K\u0004\u000fo}~2\u0003\u0006mpiNjPlt{J\u0003Po|u2W\u0007owi[W\u0004gy\u0011\f\u0018Q{#+[\u000e\u0012;\u001d",
         ":MwkC&i[s%smyEH+\u0001+y\u001dr|\u0017h9#",
         "!G\u0018`,-)BGc@\u0012\u0004Qx\b!+/J\u0014\u0003}y>iv\u001d\u007f\u0019\u0019NM\"%x}iN+1x\u0019i\u00139\t\u001b1wyd?\u0019\td@2=$\u0002\u0017Ce\u000e-\u000eNf#\f:\u0019Ft\u0005\u0018;\u001fy\u0018\u0013\u0004%\u0000\u0016K#2.|jN\u0004\u0010\u0006.\u0010x\u0002\u0000+\nnY`\u00000 eiY\"z/\u0015H&;* \u0011)`x\",QB`8:2)",
         "K)\u0014UK!Ck\u0012\t1;Bp\u0010=\bo\u001f+h\u0003[`Hk\b\u0010X-G\u0015",
         "\u001c#VS@\u0017N,Y\u0001>\nYbS\\A\n\u0004\u001c,jQ\u00177?2\u000eb42-Y\u0001\u007fPO\u0000&aR5L\u0000\u000en|\u0000'7\"\u000eL033&Os3\r\u0002\u0005Ps!\u0016,YK\u0007\u0010\t$WH@0\b\u0001P^b-1?8uA\"\u0004t\u0017lD\u001f\u0013\u001c\u0002Q\u0006?$.7A\u007fR8\u0001U0\u0003\u0005\u001c$\u0010Y\u0003\u0006\u0014*h\u000eLS\bpRYZ\u0010HN",
         "\u0015T\"\u0004)0G[-VW-P\u0015E\u001d\t72X-X/!0tP]\u001d\u0018>B[\u000b\u00149\fYgY-8\u0015C,'k\u0018\u0003[n,84\"}~\u001f\u001b0AdFX<\u0016\rGx\u0015\u001e/MtE*)t3BP540\u0000B-\u001c7\u0014 @`\u0002-62Zy\u001d\u0019\u0018\u0000^,X*\u0002\u001aVZgj\"\u0015Sd\u000ej!\u001d]\u001cY%t\u0001\u0007&\u000e37A9",
         "^[\u007f\u000e).\f\u001c6SX;O\t`u\u0014&]\u001bj@)\u0007?IIn>.-utS!\u001aXT^R\u0019\u0007:LMW<a&FBYd\u0013\\y3\t7\u0002;x4{\u0004\u0017%@CI9c\u0000y5~\u0013/]aA]\u0019\u0018\u0001U1\b:\u0013&^t[\u0006\u0002*k2\t\u001f,[\u001ds\u000f\u0011\u0018/BR0f0\\[>\u00015&X\u0015\u000e\u000e*b\u001e\u001b4Y<!^%",
         "2;\u001c<\u0014[5*N`uNphn +\u00105$OeL\u00163#G::j&'b('O\u0000\u0006A\u0014+H\u0004.A\u0006DS.5B\b/\u0012d:a'E\u00115\u0000I\u001a,@dy\u001972o\u0005\u0007J\u001c\tr5\u001ei&Ds\u0017|B\u001f\u000fl?'_2\u0013f\u0004.hb\re.!y<\u0014\u0012.\u0015oX\u001aG$-@)M\u0011=.#",
         "hbn\u000fc\u001e{:w\u0016X@.uN\n\u001e\u001fxak\u0010\u0018{Bh^7\u0018wE4+1cZYbkV\u0006iza(>#Lh\u0014v0\tnX=vR\u0002YP`Q*\u0018Ef\bZ\u0012\u001cXB\u0004C\u0014\u0012J?\u0013u#8db4Q\u00069AC\u0002U79EL>^/;hP(S\u0003=W>froiNp6-\u0012&]y7\u0013",
         "i)>9d\u001a\"<-'\u0000E.8&(|C(U`+l].+#$;VR",
         "$N=bgGaN?i\u0006\u0011p@Kxv\u001aqceck\u001eqgb~bw$\u0007gu~\u001c$G\u007fk\u0006MyFwh7\u0006&\u0003=\u0019",
         "AR@!6\u001a\u001cWF*S\u0005O\u0016@7?7\u0019R\u001ejj`\u0012\fRa*\u000e@\u0003@?S^PV]ni\tF\u0015\u001dP",
         "\u00124\u001aY\u0014#Yk_\u0013eiH-\u001fG\u0002mN\u0016\u0004Te)T2\u001bO[bA!\u0005+",
         "]Y}s&~\nDe,A\"K\u000fO\f\"$Y@@~&!\u000b\\R\t\u0019y:\u001dj1%\u0018Wc]\tz>\b@T\u001d;}\u0007MF\u000e\u00135-Mb):\u0017\u001e@^\t;\u0015\\{>!\f~\u0007ma\u0004y<$O}\n8w^^h\u0003\r(+\u0019sx#\t\u0016Ad)\u0005;\rXM-\u00106\u0006BhCx\u007f\u0005Ow(x?\u001dQ\u000fx=%\u001fG13(6\u0001#",
         "k\u0010^U~\u0014vZMI\u001d\u0010jT]Vq\">\u0010\u0005\u000f'uk\u0010^U~\u0014vZMI\u001d",
         "PzJ+O_\u001fiC*qG\fmX#\u001duX+\u0000|M\"\b{\b)\u000fB\u001bxE&q",
         "n\u0017\u00050T4+\u001bB\f\u000e=${\u00024\t8,\u0010\u0002t\u0011&TB\u0003n\u0007,?BCv\u0019TmCY`\u0013?m\u0003A~k",
         "B:\ry*7W*\u000fjZhD/\u0004c6Z\u0010j_<j\rE7\u0016h$uJ.\n\u007fZ",
         "V\u001c\u000f&\u0007c\u0015\u0013X-{}\u0003\r%2\u000bajI\u0012.Dr\u0001\u001d_4\u001e\u001d",
         "4\u0013\u0001JG!\u007fLD\u00006}~\u001a\u0013EJ}\u000eI\u0016\u0007H ?\u001a\u0000\u0003\u0006\u00100\u0005DE\b*g\u0013\u0007\u00056",
         "S\u0000\"!a|\fZ='\f?Tg,fm%\\<0z5)_\\(%4<3",
         "%BbnW\u0011w\u0005+3&\u00044\u0010p>w\u0003%rY\u0011H<Fr]\u0000V\u000eHay0tXFdznM\u001aYDm\u001cE<gdz,H\u0003B{Z\u0017B<~\u0006w\u001avXS\rX\u0002z^{\\(3h\u000bAwp*i+dMM\r{=]ew=h\u0000JX_\u000fV'~mb<K!wb\\P\u001fYzPk;\u001f\u0019bN\u0013i\u001e\u0003tDxi^\u001bj<)4_\u0013i\rbk\u001aY\u0018"
      };
      e = var2;
      String[] var3 = new String[54];
      var3[1] = "java/lang/Integer";
      var3[10] = "java/lang/Void";
      var3[11] = "java/lang/Boolean";
      var3[27] = "java/lang/Long";
      f = var3;
   }

   public interface MioContract1368 {
      void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(ChunkPos var1, WorldChunk var2);

      void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(ChunkPos var1, WorldChunk var2);

      void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(BlockPos var1, BlockState var2);
   }
}
