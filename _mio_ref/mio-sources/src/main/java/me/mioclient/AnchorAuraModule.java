package me.mioclient;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.state.State;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Property;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;

public class AnchorAuraModule extends Module {
   private static AntiCheatModule m$$MVjW7Fa0u51BTVBFp2YUccDcxM55twpimAPV7JvI8NwooR7BfX6BWM2ZxAb8I1AofZXmytKQewq6vNYoPcTI2mNw16dxZCEQs;
   private static OffhandModule m$$pmBSt366bu9AssgVl5mVn9apYFHgKWE0aSAYnXaTC6rp0Xf9OGGl4cItksLAl8ymscTY1Xja9IXYQVpXeq1o1gp1RJKXH33Pp;
   private static AutoCrystalModule m$$cWWl6QJF13sjUrI0nA676g6AhVvm281cmHLADt8WsjpMZMpny1tu4Df9Zd1W8MtAEQD01qcO6kFY1vGfg8S5yMaFtab5YhgEw;
   private static SpeedMineModule m$$H6TH1k15NfpkmzhIlFXL536Lgk8kFNi7eiGUlPdayhXUvkVBoQxZAPZIUAGvOmJpiG8HQSwecjDUgTubZiDbMWhsfh5ywyDRy;
   private MioType0042 m$$KdKasQFslTtonuUMQVmKCtlt0WWLw5MNqM47AzGnKZhA8ZpALa8vkOIo8dbLJS75YWnEP8D7P9VdkQiFngNQgbwXzXnj56Sjw;
   private MioType0042 m$$IqO5TrlyI6h6XJyH4fAr6Ht0Pc7exWkoiHYcnWILGDZ5LYXJg66vmrBjeXdsm8KzxpQncBxeGI0KgXIJ2WuSzxMc5YDORcjZN;
   private MioType0042 m$$sCeNXLRXausdU5LpBeKhezzIAiF86et67vRBQiJO7V0roXkFQ0eMNA8kcYIGt1VvHXSRhA9KOIQYTnCpNBfm369OaNb2jJx8B;
   private MioType0042 m$$wPVwPLsIadpVSzLLTxOd41AAvT4a3wTbVbNaNqJjXW4G7t5nnxaDZAOmFkPFUUx7DQAEX1KWs1VDcxuDjmadcXa6tqeer7QhQ;
   private MioType0042 m$$8aZ9rEozS1kJyafItTGMQDqqI8g5Io28fc52XGtnzT9eV1T1s0bgxLdz3vf4TDvqSDmPRybDX7DCNVTxhIBnSA883f1rdlLlb;
   private MioType0042 m$$GIaG40n68gVwKzchvuSfEKr5KZPoa0EG5gU4dp5jLiMjmRd7Tjppf918ggMxYxbdaCH13mSOtpMnN8JG7zMokJMrczzXSZdcG;
   private MioType0042 m$$ldDRjRQfUm0EJDbTSTIqGN93nSvHMz5OE3KKCtZV2g5P9gcWrtVgINBW92HkV4Tyns3u9DdeV7MlRvMCkNxJtwgZp8N21hHy5;
   private MioType0042 m$$7tZbFvsRDJrNGKCtjUn7PcmuJQqznaVVAStY1xdozoccM23kBgLRQ6HXo1QsvGGFn4G8pNdrhVgeXgxnl2ezqkCa9hFQEXats;
   private MioType0042 m$$uNzTphw5R5BVJb9lfzeWDM2DKBYGzPbduS129vq47d8sgX0CWMzhOQ7DuwmL94nvbsdSLfeoB41us5ewqU7xZdhED7cBORJyp;
   private MioType0042 m$$MT7LYFlCgBD5cbSXNpBLcIBEA4DoBuc6nIMtoVxqx5qakr0j0AbNvW6KpghCi1SZmipqkGif2EEdLHCOSMcPO8ntD6em9YNty;
   private MioType0042 m$$TgVHiKplaDX1BIJfv7U8qZepY96mpZmY66gd0JQv7ECwah3bKRcOnZqE4ZMJkv0uxmN2usE0vXZiLXYECzN7IPlS1y97KTfaT;
   private MioType0042 m$$95UIWVVJT9Weq830DqLHQcnATa3MCG26fBjhXLcduGKkPdEiyngGEc1wuiGFBM3fcKuRskqybhKUKoJDWn91kal40XCugnDPf;
   private MioType0042 m$$R96zppgINLdkXzRLYIbQ3AgmOml4PPppZlgT7aYnrWw64gagOloOJdmigGhIOO8UPeQDPVYxz5Y2YO9UfV1PYSzRMa4HRySJt;
   private MioType0042 m$$wDBWyTOxfzWNhMLkyQH40CXQ7wkMwHxmvTrz9wrdFHbIwsvoLK855SnKaaG9WZif373nX5ZtTC2wS56ywmtQoR6I6bGOnxW1o;
   private MioType0042 m$$q8RPaa81mqCKNSZ7KNzp6hP0telSSlL8gXR8yE2bIk7LrL8sgBpc5kmuNOKNi10BEpuVDG1mJlLylt05QnWU4Vc3zUMReB9ek;
   private MioType0042 m$$yKtHraFzf3CWWtaYZmt1bfy8jqo0E4oEsnDtPNa6Dw70y8OmJP9K19BOcSqjUPu0ZNdljv7UTqJTR9viZBzCZbsL494W5NTgJ;
   private MioType0042 m$$W9AbOwm20kEUofy2WNBkShTNTBfQpgfrCtlyj9O50gafD25VbjuxtB76P62DZO08jkSMqgUesNciI5Osv2RVzJ8YAnkwWVkXa;
   private MioType0042 m$$obD2ldXvo5S8JtdRf52OaPWgOoDZBAt3EjaAOBegaq5yYJdzNYRchajBM3jfOCFx8WQBCpQCIOOYZDhHHrLQ4SueW11Y53FG3;
   private MioType0042 m$$WZYmuf16PdshKTXrhI18EvQDGon7RDfx1ok9vykckfiXGmPO1RepZgfaCtIG2uve9TelIVY5Mis8rJDC3S9TQr0yUSqPg5rlx;
   private MioType0042 m$$6s9KKqUeNd0yY92cuzScVPnhJukStF2BuR7DZbZ3OizIxT106L5OYMxRR21rYADsYMsUq789BwaeiI70KEABZFqWqkUhYKFTf;
   private MioType0042 m$$vtocVTP0CoRNK7FWUmNArdWECLiNN3Ym2ysdPkq3CaNycyRTP36bMrSezWE0lMyZ7B2i5jhsEXmXGGjBv5z3kZXEAZPCoR9Kd;
   private MioType0042 m$$KhOSOlEVYrrP0zhMJBSLdq0JJZ2DTOUSvmtYgnjSERfXzxRY5NQreFgqnbqO6Ehe18ehmG6AeeNKZJoIrgS4eSBxK4ACsYt4B;
   private CompletableFuture m$$UhjBtFtx9iPJVHPOuZiIevB04jBdJkeaqsqzeVcMud3BS8KoJCPGEce1ybSmQkFQyhhRhh7OjluTrdjYDLn3jPZz90aIxT8JG;
   private final Mutable m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
   private final MioType0557 m$$OhDdmBqyimfLJi7QBqQ0KmOeotUNxL7c5PsxZ9PudNRlps4oXUWxFyXmMUYJMftfITzA39Fux28cxvQwzprhrkbpoide0Avsy;
   public final AtomicReference m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
   public MioType0637 m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe;
   private static int protectionSeed = 1592392285;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AnchorAuraModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.RED))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1()),
         MioEnum1311.COMBAT
      );
      AnchorAuraModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN = new Mutable();
      this.m$$OhDdmBqyimfLJi7QBqQ0KmOeotUNxL7c5PsxZ9PudNRlps4oXUWxFyXmMUYJMftfITzA39Fux28cxvQwzprhrkbpoide0Avsy = new MioType0557();
      this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB = new AtomicReference();
      MioType0093 var10000 = MioClient.m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE;
      MioType0093.MioType0095 var3 = new MioType0093.MioType0095(
         this,
         this.m$$q8RPaa81mqCKNSZ7KNzp6hP0telSSlL8gXR8yE2bIk7LrL8sgBpc5kmuNOKNi10BEpuVDG1mJlLylt05QnWU4Vc3zUMReB9ek,
         this.m$$yKtHraFzf3CWWtaYZmt1bfy8jqo0E4oEsnDtPNa6Dw70y8OmJP9K19BOcSqjUPu0ZNdljv7UTqJTR9viZBzCZbsL494W5NTgJ,
         () -> {
            int var0 = 1065353216;
            float var1x = 1.0F;
            return var1x;
         },
         this.m$$obD2ldXvo5S8JtdRf52OaPWgOoDZBAt3EjaAOBegaq5yYJdzNYRchajBM3jfOCFx8WQBCpQCIOOYZDhHHrLQ4SueW11Y53FG3,
         () -> {
            boolean var0 = false;
            return var0;
         },
         this.m$$W9AbOwm20kEUofy2WNBkShTNTBfQpgfrCtlyj9O50gafD25VbjuxtB76P62DZO08jkSMqgUesNciI5Osv2RVzJ8YAnkwWVkXa,
         450
      );
      MioType0093 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
   }

   @Override
   public void onEnable() {
      this.m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe = null;
      if (this.m$$UhjBtFtx9iPJVHPOuZiIevB04jBdJkeaqsqzeVcMud3BS8KoJCPGEce1ybSmQkFQyhhRhh7OjluTrdjYDLn3jPZz90aIxT8JG != null) {
         try {
            Object var3 = null;
            CompletableFuture var2 = this.m$$UhjBtFtx9iPJVHPOuZiIevB04jBdJkeaqsqzeVcMud3BS8KoJCPGEce1ybSmQkFQyhhRhh7OjluTrdjYDLn3jPZz90aIxT8JG;
            var2.complete(var3);
         } catch (CancellationException var4) {
         }
      }
   }

   @Override
   public void onToggle() {
      Object var2 = null;
      AtomicReference var1 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
      var1.set(var2);
   }

   @Override
   public String getInfo() {
      if (this.m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe != null) {
         String var10000 = recoveredText$2();
         Object[] var10001 = new Object[2];
         int var2 = -1766767786;
         MioType0637 var1 = this.m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe;
         PlayerEntity var3 = var1.m$$UVy2gA9c7lrQlYNIJL9PbfNIWLCK1M4vsBHL7fMvRrz4KQ3pABcCrNodCFPfUbZk9lvxH4TYta3KgDO23IrwyazmQS16CkgzX(var2);
         Text var4 = var3.getName();
         var10001[0] = var4.getString();
         int var6 = -712413608;
         MioType0637 var5 = this.m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe;
         double var7 = var5.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J(var6);
         var10001[1] = var7;
         Object[] var10 = var10001;
         String var9 = var10000;
         return var9.formatted(var10);
      } else {
         return null;
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      int var7 = 839718121;
      MioEnum1200 var8 = MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var7);
      if (var8.m$$GPnbVS9PPHQGV8R5X62isqWrN5VOVMOOngn6pqF39jTYcyioFP5ErPFCulirjnluWDGRA0NZvlxdQhJAVN2GxdCo1Sg175RkA()) {
         String var9 = recoveredText$3();
         Text var77 = Text.of(var9);
         MioType0941.MioEnum0942 var12 = MioType0941.MioEnum0942.HIGH;
         MessageSignatureData var11 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         Text var10 = var77;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11, var12);
         AnchorAuraModule var13 = this;
         var13.disable();
      } else {
         int var15 = -1119682096;
         AnchorAuraModule var14 = this;
         var14.m$$19oz8Xys7eThxbR7clqzjE7EJEptkAhSTZq8Lm4k5UK4yo6pshqzlE2BVqZRG0mixfKLaku0NgJC4L3eZHD5c1eOUMnORgVtC(var15);
         int var17 = 1148354159;
         AnchorAuraModule var16 = this;
         if (!var16.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var17)) {
            AtomicReference var18 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
            MioType0926 var2 = (MioType0926)var18.get();
            if (var2 != null) {
               int var20 = -962215313;
               AnchorAuraModule var19 = this;
               if (var19.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k(var20) != null) {
                  int var22 = 775821673;
                  MioType0926 var21 = var2;
                  BlockPos var3 = var21.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var22);
                  BlockPos var24 = var3;
                  ClientWorld var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  BlockState var4 = ((World)var23).getBlockState(var24);
                  ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  PlayerInventory var26 = ((PlayerEntity)var25).getInventory();
                  int var5 = var26.getSelectedSlot();
                  Block var28 = Blocks.RESPAWN_ANCHOR;
                  BlockState var27 = var4;
                  if (((AbstractBlockState)var27).isOf(var28)) {
                     int var31 = 919187497;
                     BlockPos var30 = var3;
                     AnchorAuraModule var29 = this;
                     Direction var6 = var29.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var30, var31);
                     if (var6 == null) {
                        return;
                     }

                     MioType0557 var10000 = this.m$$OhDdmBqyimfLJi7QBqQ0KmOeotUNxL7c5PsxZ9PudNRlps4oXUWxFyXmMUYJMftfITzA39Fux28cxvQwzprhrkbpoide0Avsy;
                     MioType0042 var32 = this.m$$KdKasQFslTtonuUMQVmKCtlt0WWLw5MNqM47AzGnKZhA8ZpALa8vkOIo8dbLJS75YWnEP8D7P9VdkQiFngNQgbwXzXnj56Sjw;
                     Integer var33 = (Integer)var32.getValue();
                     int var10001 = var33;
                     int var35 = -655700711;
                     MioType0431 var34 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
                     long var78 = var10001 + var34.m$$E9TUCQq6PRMURnhIbGGMqnDJ12F31MvFKyNNnsh7LNSQJpNvr7NgIPVN4eX3hPIXESqmhpunXkdTlVmObTLGt3EVlDkbvZyZC(var35);
                     int var39 = -1642444778;
                     long var37 = var78;
                     MioType0557 var36 = var10000;
                     if (!var36.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var37, var39)) {
                        return;
                     }

                     IntProperty var41 = RespawnAnchorBlock.CHARGES;
                     BlockState var40 = var4;
                     Integer var42 = (Integer)((State)var40).get((Property)var41);
                     if (var42 == 0) {
                        int var46 = var5;
                        Direction var45 = var6;
                        BlockPos var44 = var3;
                        AnchorAuraModule var43 = this;
                        var43.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var44, var45, var46);
                     }

                     MioType0042 var47 = this.m$$7tZbFvsRDJrNGKCtjUn7PcmuJQqznaVVAStY1xdozoccM23kBgLRQ6HXo1QsvGGFn4G8pNdrhVgeXgxnl2ezqkCa9hFQEXats;
                     Boolean var48 = (Boolean)var47.getValue();
                     if (var48) {
                        MioType0626 var75 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                        BlockPos var49 = var3;
                        Vec3d var79 = var49.toCenterPos();
                        int var51 = 628622988;
                        Vec3d var50 = var79;
                        float[] var80 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                           var50, var51
                        );
                        byte var54 = 100;
                        float[] var53 = var80;
                        MioType0626 var52 = var75;
                        var52.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var53, var54);
                     }

                     BlockPos var55 = var3;
                     Vec3d var10003 = Vec3d.ofCenter((Vec3i)var55);
                     Hand var60 = Hand.MAIN_HAND;
                     Vec3d var59 = var10003;
                     Direction var58 = var6;
                     BlockPos var57 = var3;
                     AnchorAuraModule var56 = this;
                     var56.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var57, var58, var59, var60);
                     MioType0042 var61 = this.m$$TgVHiKplaDX1BIJfv7U8qZepY96mpZmY66gd0JQv7ECwah3bKRcOnZqE4ZMJkv0uxmN2usE0vXZiLXYECzN7IPlS1y97KTfaT;
                     Boolean var62 = (Boolean)var61.getValue();
                     if (var62) {
                        ClientWorld var76 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                        Block var63 = Blocks.AIR;
                        BlockState var66 = var63.getDefaultState();
                        BlockPos var65 = var3;
                        ClientWorld var64 = var76;
                        ((World)var64).setBlockState(var65, var66);
                     }
                  }

                  int var68 = -814940930;
                  MioType0926 var67 = var2;
                  Direction var10002 = var67.m$$N7KnZY2fWg238w03wd7WNbXaa4s9OO9qPTnU6cfPi23QMLdWjrLArWvxlQRvVTihfRpdh8UZPWnioWN70af4zkQ29YsG8vw2I(var68);
                  int var70 = -962215313;
                  AnchorAuraModule var69 = this;
                  Hand var74 = var69.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k(var70);
                  Direction var73 = var10002;
                  BlockPos var72 = var3;
                  AnchorAuraModule var71 = this;
                  var71.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var72, var73, var74);
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType0042 var4 = this.m$$95UIWVVJT9Weq830DqLHQcnATa3MCG26fBjhXLcduGKkPdEiyngGEc1wuiGFBM3fcKuRskqybhKUKoJDWn91kal40XCugnDPf;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         AtomicReference var6 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
         if (var6.get() != null) {
            MioType1552.MioType1554 var7 = var1;
            if (var7.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof BlockUpdateS2CPacket var2
               && this.m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe != null) {
               BlockUpdateS2CPacket var8 = var2;
               BlockState var9 = var8.getState();
               if (((AbstractBlockState)var9).isAir()) {
                  BlockUpdateS2CPacket var10 = var2;
                  BlockPos var10000 = var10.getPos();
                  AtomicReference var11 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
                  MioType0926 var10001 = (MioType0926)var11.get();
                  int var13 = 775821673;
                  MioType0926 var12 = var10001;
                  if (var10000.equals(var12.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var13))) {
                     AtomicReference var14 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
                     var10001 = (MioType0926)var14.get();
                     int var16 = 775821673;
                     MioType0926 var15 = var10001;
                     BlockPos var27 = var15.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var16);
                     AtomicReference var17 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
                     MioType0926 var10002 = (MioType0926)var17.get();
                     int var19 = -814940930;
                     MioType0926 var18 = var10002;
                     Direction var28 = var18.m$$N7KnZY2fWg238w03wd7WNbXaa4s9OO9qPTnU6cfPi23QMLdWjrLArWvxlQRvVTihfRpdh8UZPWnioWN70af4zkQ29YsG8vw2I(var19);
                     int var21 = -962215313;
                     AnchorAuraModule var20 = this;
                     Hand var25 = var20.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k(var21);
                     Direction var24 = var28;
                     BlockPos var23 = var27;
                     AnchorAuraModule var22 = this;
                     var22.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var23, var24, var25);
                  }
               }
            }

            return;
         }
      }
   }

   public boolean m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(BlockPos var1, int var2) {
      AnchorAuraModule var3 = this;
      if (var3.isToggled()) {
         int var5 = (
               (((338884940 ^ protectionSeed + var2) >>> 7 | (338884940 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((338884940 ^ protectionSeed + var2) >>> 7 | (338884940 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed;
         AnchorAuraModule var4 = this;
         if (!var4.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var5)) {
            int var7 = (((-220089336 ^ var2 + 13) + 14 >>> 14 | (-220089336 ^ var2 + 13) + 14 << 18) ^ protectionSeed) - 13;
            MioType0406 var6 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
            MioEnum1200 var8 = var6.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var7);
            if (!var8.m$$GPnbVS9PPHQGV8R5X62isqWrN5VOVMOOngn6pqF39jTYcyioFP5ErPFCulirjnluWDGRA0NZvlxdQhJAVN2GxdCo1Sg175RkA()) {
               AtomicReference var9 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
               if (var9.get() == null) {
                  return false;
               }

               int var12 = (
                     (((-100202476 ^ protectionSeed + var2) >>> 7 | (-100202476 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                        | (((-100202476 ^ protectionSeed + var2) >>> 7 | (-100202476 ^ protectionSeed + var2) << 25) ^ var2) << 29
                  )
                  ^ protectionSeed;
               BlockPos var11 = var1;
               AnchorAuraModule var10 = this;
               return var10.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var11, var12);
            }
         }
      }

      return false;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, Direction var2, int var3) {
      BlockPos var7 = var1;
      Vec3d var10000 = var7.toCenterPos();
      double var10 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      Direction var9 = var2;
      Vec3d var8 = var10000;
      Vec3d var4 = var8.offset(var9, var10);
      int var13 = -11958361;
      Item var12 = Items.GLOWSTONE;
      Hand var5 = MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var12, var13);
      MioType0042 var14 = this.m$$7tZbFvsRDJrNGKCtjUn7PcmuJQqznaVVAStY1xdozoccM23kBgLRQ6HXo1QsvGGFn4G8pNdrhVgeXgxnl2ezqkCa9hFQEXats;
      Boolean var15 = (Boolean)var14.getValue();
      if (var15) {
         MioType0626 var39 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
         int var17 = 628622988;
         Vec3d var16 = var4;
         float[] var10001 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var16, var17);
         byte var20 = 100;
         float[] var19 = var10001;
         MioType0626 var18 = var39;
         var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20);
      }

      if (var5 != null) {
         Hand var25 = Hand.MAIN_HAND;
         Vec3d var24 = var4;
         Direction var23 = var2;
         BlockPos var22 = var1;
         AnchorAuraModule var21 = this;
         var21.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22, var23, var24, var25);
      } else {
         int var27 = -1693824131;
         Item var26 = Items.GLOWSTONE;
         int var6 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var26, var27);
         if (var6 != -1) {
            int var29 = -1456070922;
            int var28 = var6;
            MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var28, var29);
            Hand var34 = Hand.MAIN_HAND;
            Vec3d var33 = var4;
            Direction var32 = var2;
            BlockPos var31 = var1;
            AnchorAuraModule var30 = this;
            var30.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31, var32, var33, var34);
            int var36 = -1456070922;
            int var35 = var3;
            MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var35, var36);
         }
      }

      int var38 = -1036018400;
      MioType0557 var37 = this.m$$OhDdmBqyimfLJi7QBqQ0KmOeotUNxL7c5PsxZ9PudNRlps4oXUWxFyXmMUYJMftfITzA39Fux28cxvQwzprhrkbpoide0Avsy;
      var37.reset(var38);
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockPos var1, Direction var2, Hand var3) {
      int var10 = 306836243;
      BlockPos var9 = var1;
      AnchorAuraModule var8 = this;
      if (!var8.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var9, var10)) {
         int var4;
         int var5;
         boolean var58;
         label58: {
            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var12 = ((PlayerEntity)var11).getInventory();
            var4 = var12.getSelectedSlot();
            int var14 = -1693824131;
            Item var13 = Items.RESPAWN_ANCHOR;
            var5 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var13, var14);
            int var16 = -377772978;
            BlockPos var15 = var1;
            if (MioType1431.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var15, var16) == null) {
               AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
               int var18 = -780296236;
               AntiCheatModule var17 = var10000;
               if (var17.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var18)) {
                  MioType0042 var19 = this.m$$uNzTphw5R5BVJb9lfzeWDM2DKBYGzPbduS129vq47d8sgX0CWMzhOQ7DuwmL94nvbsdSLfeoB41us5ewqU7xZdhED7cBORJyp;
                  Boolean var20 = (Boolean)var19.getValue();
                  if (var20) {
                     var58 = true;
                     break label58;
                  }
               }
            }

            var58 = false;
         }

         boolean var6 = var58;
         if (var5 != -1 || var3 != Hand.MAIN_HAND) {
            MioType0042 var21 = this.m$$7tZbFvsRDJrNGKCtjUn7PcmuJQqznaVVAStY1xdozoccM23kBgLRQ6HXo1QsvGGFn4G8pNdrhVgeXgxnl2ezqkCa9hFQEXats;
            Boolean var22 = (Boolean)var21.getValue();
            if (var22) {
               MioType0626 var59 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
               BlockPos var23 = var1;
               Vec3d var10001 = var23.toCenterPos();
               Direction var25 = var2;
               Vec3d var24 = var10001;
               float[] var61 = MioType0626.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25);
               byte var28 = 100;
               float[] var27 = var61;
               MioType0626 var26 = var59;
               var26.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var27, var28);
            }

            ClientPlayerEntity var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var60 = ((LivingEntity)var29).getMainHandStack();
            Item var31 = Items.RESPAWN_ANCHOR;
            ItemStack var30 = var60;
            boolean var7 = !var30.isOf(var31);
            if (var7) {
               int var33 = -1456070922;
               int var32 = var5;
               MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var32, var33);
            }

            if (var6) {
               int var35 = 235895651;
               Hand var34 = var3;
               var3 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var34, var35);
               int var36 = 711019043;
               MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var36);
            }

            Direction var38 = var2;
            BlockPos var37 = var1;
            BlockPos var10002 = var37.offset(var38);
            int var41 = 1270506055;
            BlockPos var40 = var10002;
            AnchorAuraModule var39 = this;
            Vec3d var62 = var39.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var40, var41);
            MioType0042 var42 = this.m$$uNzTphw5R5BVJb9lfzeWDM2DKBYGzPbduS129vq47d8sgX0CWMzhOQ7DuwmL94nvbsdSLfeoB41us5ewqU7xZdhED7cBORJyp;
            Boolean var43 = (Boolean)var42.getValue();
            boolean var10003 = var43;
            int var49 = 520718947;
            Hand var48 = var3;
            boolean var47 = var10003;
            Direction var46 = var2;
            Vec3d var45 = var62;
            BlockPos var44 = var1;
            if (MioType1431.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
               var44, var45, var46, var47, var48, var49
            )) {
               MioType0042 var50 = this.m$$wDBWyTOxfzWNhMLkyQH40CXQ7wkMwHxmvTrz9wrdFHbIwsvoLK855SnKaaG9WZif373nX5ZtTC2wS56ywmtQoR6I6bGOnxW1o;
               Boolean var51 = (Boolean)var50.getValue();
               if (var51) {
                  BlockPos var54 = var1;
                  AnchorAuraModule var53 = this;
                  MioType0093 var52 = MioClient.m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE;
                  var52.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var53, var54);
               }
            }

            if (var6) {
               int var55 = 711019043;
               MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var55);
            }

            if (var7) {
               int var57 = -1456070922;
               int var56 = var4;
               MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var56, var57);
            }
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var1, Direction var2, Vec3d var3, Hand var4
   ) {
      MioType1463 var10000 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
      Runnable var10001 = () -> {
         BlockHitResult var5x = new BlockHitResult(var3, var2, var1, false);
         Hand var4x = var4;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4x, var5x);
         MioEnum0366 var8 = MioEnum0366.INTERACT;
         Hand var7x = var4;
         MioType0038 var6x = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
         var6x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7x, var8);
      };
      int var7 = 1861932672;
      Runnable var6 = var10001;
      MioType1463 var5 = var10000;
      var5.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var6, var7);
   }

   private void m$$19oz8Xys7eThxbR7clqzjE7EJEptkAhSTZq8Lm4k5UK4yo6pshqzlE2BVqZRG0mixfKLaku0NgJC4L3eZHD5c1eOUMnORgVtC(int var1) {
      AtomicReference var3 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
      if (var3.get() != null) {
         AtomicReference var4 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
         MioType0926 var10001 = (MioType0926)var4.get();
         int var6 = (-1123868708 ^ var1 >>> 4) - -2074601848 ^ protectionSeed & var1;
         MioType0926 var5 = var10001;
         BlockPos var36 = var5.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var6);
         int var9 = (1947378744 ^ var1 >>> 4) - -2074601848 ^ protectionSeed & var1;
         BlockPos var8 = var36;
         AnchorAuraModule var7 = this;
         if (var7.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var8, var9)) {
            Object var11 = null;
            AtomicReference var10 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
            var10.set(var11);
         }
      }

      if (this.m$$UhjBtFtx9iPJVHPOuZiIevB04jBdJkeaqsqzeVcMud3BS8KoJCPGEce1ybSmQkFQyhhRhh7OjluTrdjYDLn3jPZz90aIxT8JG != null) {
         CompletableFuture var12 = this.m$$UhjBtFtx9iPJVHPOuZiIevB04jBdJkeaqsqzeVcMud3BS8KoJCPGEce1ybSmQkFQyhhRhh7OjluTrdjYDLn3jPZz90aIxT8JG;
         if (var12.isDone()) {
            AtomicReference var13 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
            if (var13.get() == null) {
               try {
                  CompletableFuture var14 = this.m$$UhjBtFtx9iPJVHPOuZiIevB04jBdJkeaqsqzeVcMud3BS8KoJCPGEce1ybSmQkFQyhhRhh7OjluTrdjYDLn3jPZz90aIxT8JG;
                  MioType0926 var2 = (MioType0926)var14.get();
                  if (var2 == null) {
                     Object var16 = null;
                     AtomicReference var15 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
                     var15.set(var16);
                  } else {
                     MioType0926 var18 = var2;
                     AtomicReference var17 = this.m$$Ke282SObj5VklcgPLMMBCCAMG8NsYtzINI6Dk78B3c7G45sjsQCJ7ZQmssw8GGgal6EhDhFgM9EUqgs92yrXuqbGXJfrboSOB;
                     var17.set(var18);
                     int var20 = (-1087674733 ^ var1 >>> 4) - -2074601848 ^ protectionSeed & var1;
                     MioType0926 var19 = var2;
                     this.m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe = var19.m$$bVp2riCymoI0kWvBtHFWvW4sd6fplsbVkm8XBiJFGKOQcRBsJUtbWiJQE2KbyMtQcbKXmUByYlRPgytRoZJGpuefBrxJPhufC(
                        var20
                     );
                  }
               } catch (InterruptedException | ExecutionException var35) {
                  var35.printStackTrace();
               }
            }
         }
      }

      if (this.m$$UhjBtFtx9iPJVHPOuZiIevB04jBdJkeaqsqzeVcMud3BS8KoJCPGEce1ybSmQkFQyhhRhh7OjluTrdjYDLn3jPZz90aIxT8JG != null) {
         CompletableFuture var22 = this.m$$UhjBtFtx9iPJVHPOuZiIevB04jBdJkeaqsqzeVcMud3BS8KoJCPGEce1ybSmQkFQyhhRhh7OjluTrdjYDLn3jPZz90aIxT8JG;
         if (!var22.isDone()) {
            CompletableFuture var23 = this.m$$UhjBtFtx9iPJVHPOuZiIevB04jBdJkeaqsqzeVcMud3BS8KoJCPGEce1ybSmQkFQyhhRhh7OjluTrdjYDLn3jPZz90aIxT8JG;
            if (!var23.isCancelled()) {
               return;
            }
         }
      }

      if (this.m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe != null) {
         int var25 = ((-410200946 + var1 >>> 5 | -410200946 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
         MioType0637 var24 = this.m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe;
         PlayerEntity var10000 = var24.m$$UVy2gA9c7lrQlYNIJL9PbfNIWLCK1M4vsBHL7fMvRrz4KQ3pABcCrNodCFPfUbZk9lvxH4TYta3KgDO23IrwyazmQS16CkgzX(var25);
         MioType0042 var26 = this.m$$wPVwPLsIadpVSzLLTxOd41AAvT4a3wTbVbNaNqJjXW4G7t5nnxaDZAOmFkPFUUx7DQAEX1KWs1VDcxuDjmadcXa6tqeer7QhQ;
         Float var27 = (Float)var26.getValue();
         double var29 = var27.floatValue();
         PlayerEntity var28 = var10000;
         if (MioType0637.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29)) {
            this.m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe = null;
         }
      }

      Supplier<MioType0926> var37 = this::m$$wo75fin3uG4mbkkCYGX40yMRqka0zNgpJUd4RNvqJH1YO45rnHtzek86tmGcxJYxxq8jvFGzFeyg4jo6XTXISkZEPVaNzxjpA;
      ExecutorService var32 = m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB;
      Supplier<MioType0926> lambdaLocal31 = var37;
      CompletableFuture var38 = CompletableFuture.supplyAsync(lambdaLocal31, var32);
      Function<Throwable, MioType0926> lambdaLocal34 = var0 -> null;
      CompletableFuture var33 = var38;
      this.m$$UhjBtFtx9iPJVHPOuZiIevB04jBdJkeaqsqzeVcMud3BS8KoJCPGEce1ybSmQkFQyhhRhh7OjluTrdjYDLn3jPZz90aIxT8JG = var33.exceptionally(lambdaLocal34);
   }

   private Direction m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(BlockPos var1, int var2) {
      BlockPos var5 = var1;
      List var3 = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5);
      int var6 = (
            (((1861706780 ^ protectionSeed + var2) >>> 7 | (1861706780 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
               | (((1861706780 ^ protectionSeed + var2) >>> 7 | (1861706780 ^ protectionSeed + var2) << 25) ^ var2) << 29
         )
         ^ protectionSeed;
      Direction var4 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var6)
         ? null
         : Direction.DOWN;
      List var7 = var3;
      if (!var7.isEmpty()) {
         byte var9 = 0;
         List var8 = var3;
         var4 = (Direction)var8.get(var9);
      }

      return var4;
   }

   private Vec3d m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(BlockPos var1, int var2) {
      BlockPos var5 = var1;
      MioEnum0791 var4 = MioEnum0791.X8;
      List var3 = var4.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var5);
      List var6 = var3;
      Stream var10000 = var6.stream();
      Predicate<Vec3d> lambdaLocal8 = var1x -> {
         int var3x = 100281933;
         Vec3d var2x = var1x;
         if (!MioType1312.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var2x, var3x)) {
            ClientPlayerEntity var4x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var10000x = ((Entity)var4x).getEyePos();
            Vec3d var6x = var1x;
            Vec3d var5x = var10000x;
            double var9x = var5x.distanceTo(var6x);
            MioType0042 var7x = this.m$$sCeNXLRXausdU5LpBeKhezzIAiF86et67vRBQiJO7V0roXkFQ0eMNA8kcYIGt1VvHXSRhA9KOIQYTnCpNBfm369OaNb2jJx8B;
            Float var8x = (Float)var7x.getValue();
            if (!(var9x <= var8x.floatValue())) {
               return false;
            }
         }

         return true;
      };
      Stream var7 = var10000;
      var10000 = var7.filter(lambdaLocal8);
      Function<Vec3d, Double> lambdaLocal9 = var0 -> {
         ClientPlayerEntity var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10000x = ((Entity)var1x).getEyePos();
         Vec3d var3x = var0;
         Vec3d var2x = var10000x;
         double var4x = var2x.distanceTo(var3x);
         return var4x;
      };
      Comparator var11 = Comparator.comparing(lambdaLocal9);
      Stream var10 = var10000;
      Optional var16 = var10.min(var11);
      BlockPos var12 = var1;
      Vec3d var14 = var12.toCenterPos();
      Optional var13 = var16;
      return ((net.minecraft.util.math.Vec3d) (java.lang.Object) (var13.orElse(var14)));
   }

   private MioType0926 m$$wo75fin3uG4mbkkCYGX40yMRqka0zNgpJUd4RNvqJH1YO45rnHtzek86tmGcxJYxxq8jvFGzFeyg4jo6XTXISkZEPVaNzxjpA() {
      MioType0926 var1 = null;
      MioType0042 var16 = this.m$$IqO5TrlyI6h6XJyH4fAr6Ht0Pc7exWkoiHYcnWILGDZ5LYXJg66vmrBjeXdsm8KzxpQncBxeGI0KgXIJ2WuSzxMc5YDORcjZN;
      Float var17 = (Float)var16.getValue();
      double var18 = var17.floatValue();
      double var2 = -Math.floor(var18);

      while (true) {
         MioType0042 var20 = this.m$$IqO5TrlyI6h6XJyH4fAr6Ht0Pc7exWkoiHYcnWILGDZ5LYXJg66vmrBjeXdsm8KzxpQncBxeGI0KgXIJ2WuSzxMc5YDORcjZN;
         Float var21 = (Float)var20.getValue();
         double var22 = var21.floatValue();
         if (!(var2 < Math.ceil(var22))) {
            return var1;
         }

         MioType0042 var24 = this.m$$IqO5TrlyI6h6XJyH4fAr6Ht0Pc7exWkoiHYcnWILGDZ5LYXJg66vmrBjeXdsm8KzxpQncBxeGI0KgXIJ2WuSzxMc5YDORcjZN;
         Float var25 = (Float)var24.getValue();
         double var26 = var25.floatValue();
         double var4 = -Math.floor(var26);

         while (true) {
            MioType0042 var28 = this.m$$IqO5TrlyI6h6XJyH4fAr6Ht0Pc7exWkoiHYcnWILGDZ5LYXJg66vmrBjeXdsm8KzxpQncBxeGI0KgXIJ2WuSzxMc5YDORcjZN;
            Float var29 = (Float)var28.getValue();
            double var30 = var29.floatValue();
            if (!(var4 < Math.ceil(var30))) {
               long var106 = 4607182418800017408L;
               var2++;
               break;
            }

            MioType0042 var32 = this.m$$IqO5TrlyI6h6XJyH4fAr6Ht0Pc7exWkoiHYcnWILGDZ5LYXJg66vmrBjeXdsm8KzxpQncBxeGI0KgXIJ2WuSzxMc5YDORcjZN;
            Float var33 = (Float)var32.getValue();
            double var34 = var33.floatValue();
            double var6 = -Math.floor(var34);

            while (true) {
               MioType0042 var36 = this.m$$IqO5TrlyI6h6XJyH4fAr6Ht0Pc7exWkoiHYcnWILGDZ5LYXJg66vmrBjeXdsm8KzxpQncBxeGI0KgXIJ2WuSzxMc5YDORcjZN;
               Float var37 = (Float)var36.getValue();
               double var38 = var37.floatValue();
               if (!(var6 < Math.ceil(var38))) {
                  long var104 = 4607182418800017408L;
                  var4++;
                  break;
               }

               Mutable var10000 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
               ClientPlayerEntity var40 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var10001 = ((Entity)var40).getX() + var2;
               ClientPlayerEntity var41 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var10002 = ((Entity)var41).getEyeY() + var4;
               ClientPlayerEntity var42 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var48 = ((Entity)var42).getZ() + var6;
               double var46 = var10002;
               double var44 = var10001;
               Mutable var43 = var10000;
               var43.set(var44, var46, var48);
               int var51 = 1595531749;
               Mutable var50 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
               if (!MioType1431.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr((BlockPos)var50, var51)) {
                  boolean var109;
label103: {
                     int var53 = -934748809;
                     AnchorAuraModule var52 = this;
                     if (var52.m$$kv2y40jFU7ZXMyQaN4TPUjNU62oiTWJhavKos6kydNqkottKIVR39PgK6x7XbMSDOThnnYELcF5u91zSYO7x6RcPfNKA1hwJf(var53)) {
                        var10000 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                        SpeedMineModule var113 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
                        int var55 = -755079400;
                        SpeedMineModule var54 = var113;
                        if (var10000.equals(var54.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var55))) {
                           var109 = true;
                           break label103;
                        }
                     }

                     var109 = false;
                  }

                  boolean var8 = var109;
                  Mutable var56 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                  label98:
                  if (!MioType1312.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5((BlockPos)var56)
                     || var8) {
                     Box var110 = new Box(this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN);
                     boolean var59 = true;
                     boolean var58 = true;
                     Box var57 = var110;
                     if (MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var57, var58, var59)) {
                        int var62 = 306836243;
                        Mutable var61 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                        AnchorAuraModule var60 = this;
                        if (!var60.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL((BlockPos)var61, var62)
                           )
                         {
                           break label98;
                        }
                     }

                     Mutable var64 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                     MioEnum0791 var63 = MioEnum0791.X8;
                     List var9 = var63.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((BlockPos)var64);
                     List var65 = var9;
                     boolean var10 = MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var65);
                     ClientPlayerEntity var66 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     Vec3d var111 = ((Entity)var66).getEyePos();
                     Mutable var67 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                     Vec3d var69 = ((BlockPos)var67).toCenterPos();
                     Vec3d var68 = var111;
                     double var11 = var68.distanceTo(var69);
                     if (!var10) {
                        MioType0042 var70 = this.m$$sCeNXLRXausdU5LpBeKhezzIAiF86et67vRBQiJO7V0roXkFQ0eMNA8kcYIGt1VvHXSRhA9KOIQYTnCpNBfm369OaNb2jJx8B;
                        Float var71 = (Float)var70.getValue();
                        if (var11 > var71.floatValue()) {
                           break label98;
                        }
                     }

                     MioType0042 var72 = this.m$$IqO5TrlyI6h6XJyH4fAr6Ht0Pc7exWkoiHYcnWILGDZ5LYXJg66vmrBjeXdsm8KzxpQncBxeGI0KgXIJ2WuSzxMc5YDORcjZN;
                     Float var73 = (Float)var72.getValue();
                     if (!(var11 > var73.floatValue())) {
                        Direction var13;
                        MioType0637 var14;
                        label84: {
                           label83: {
                              var10000 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                              int var74 = -561111701;
                              boolean var114 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(
                                 var74
                              );
                              MioType0042 var75 = this.m$$sCeNXLRXausdU5LpBeKhezzIAiF86et67vRBQiJO7V0roXkFQ0eMNA8kcYIGt1VvHXSRhA9KOIQYTnCpNBfm369OaNb2jJx8B;
                              Float var76 = (Float)var75.getValue();
                              boolean var79 = var76 <= 0.0F;
                              boolean var78 = var114;
                              Mutable var77 = var10000;
                              var13 = MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 (BlockPos)var77, var78, var79
                              );
                              int var82 = 2087703215;
                              Mutable var81 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                              AnchorAuraModule var80 = this;
                              var14 = var80.m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl(
                                 (BlockPos)var81, var82
                              );
                              if (var13 == null) {
                                 MioType0042 var83 = this.m$$uNzTphw5R5BVJb9lfzeWDM2DKBYGzPbduS129vq47d8sgX0CWMzhOQ7DuwmL94nvbsdSLfeoB41us5ewqU7xZdhED7cBORJyp;
                                 Boolean var84 = (Boolean)var83.getValue();
                                 if (var84) {
                                    break label83;
                                 }
                              }

                              int var87 = 306836243;
                              Mutable var86 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                              AnchorAuraModule var85 = this;
                              if (!var85.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(
                                 (BlockPos)var86, var87
                              )) {
                                 break label84;
                              }
                           }

                           var13 = Direction.DOWN;
                        }

                        if (var13 == null) {
                           Mutable var89 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                           ClientWorld var88 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                           FluidState var90 = ((World)var88).getFluidState((BlockPos)var89);
                           if (!var90.isEmpty()) {
                              MioType0042 var91 = this.m$$MT7LYFlCgBD5cbSXNpBLcIBEA4DoBuc6nIMtoVxqx5qakr0j0AbNvW6KpghCi1SZmipqkGif2EEdLHCOSMcPO8ntD6em9YNty;
                              Boolean var92 = (Boolean)var91.getValue();
                              if (var92) {
                                 var13 = Direction.DOWN;
                              }
                           }
                        }

                        if (var13 != null && var14 != null) {
                           MioType0637 var95 = var14;
                           Mutable var94 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                           AnchorAuraModule var93 = this;
                           if (!var93.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                              (BlockPos)var94, var95
                           )) {
                              Mutable var96 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                              MioType0926 var15 = new MioType0926(var96.toImmutable(), var13, var14);
                              int var99 = 306836243;
                              Mutable var98 = this.m$$rNzEKY5rxthJyi7OAq7saUpb4QJORnQ3ozKZm4VF4JD95kHssavW6k7PGBnzaW1SShv2qczI3ieYOt51wqhwnDO0sZ31wSmZN;
                              AnchorAuraModule var97 = this;
                              if (var97.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(
                                 (BlockPos)var98, var99
                              )) {
                                 return var15;
                              }

                              MioType0926 var101 = var1;
                              MioType0926 var100 = var15;
                              var1 = var100.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var101);
                           }
                        }
                     }
                  }
               }

               long var102 = 4607182418800017408L;
               var6++;
            }
         }
      }
   }

   private MioType0637 m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl(BlockPos var1, int var2) {
      int var10 = (int)(-936070491L ^ var2 >>> 8);
      AnchorAuraModule var9 = this;
      boolean var3 = var9.m$$kv2y40jFU7ZXMyQaN4TPUjNU62oiTWJhavKos6kydNqkottKIVR39PgK6x7XbMSDOThnnYELcF5u91zSYO7x6RcPfNKA1hwJf(var10);
      MioType0637 var4 = null;
      ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var12 = var11.getPlayers();
      Iterator var5 = var12.iterator();

      while (true) {
         Iterator var13 = var5;
         if (!var13.hasNext()) {
            return var4;
         }

         Iterator var14 = var5;
         PlayerEntity var6 = (PlayerEntity)var14.next();
         MioType0042 var15 = this.m$$wPVwPLsIadpVSzLLTxOd41AAvT4a3wTbVbNaNqJjXW4G7t5nnxaDZAOmFkPFUUx7DQAEX1KWs1VDcxuDjmadcXa6tqeer7QhQ;
         Float var16 = (Float)var15.getValue();
         double var18 = var16.floatValue();
         PlayerEntity var17 = var6;
         if (!MioType0637.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17, var18)) {
            BlockPos var20 = var1;
            Vec3d var10000 = var20.toCenterPos();
            PlayerEntity var21 = var6;
            Box var10002 = ((Entity)var21).getBoundingBox();
            long var22 = 4617315517961601024L;
            int var26 = (
                  (((1821746048 ^ protectionSeed + var2) >>> 7 | (1821746048 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                     | (((1821746048 ^ protectionSeed + var2) >>> 7 | (1821746048 ^ protectionSeed + var2) << 25) ^ var2) << 29
               )
               ^ protectionSeed;
            BlockPos var25 = var1;
            AnchorAuraModule var24 = this;
            BlockPos var10005 = !var24.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var25, var26)
                  && !var3
               ? null
               : var1;
            Object var34 = null;
            BlockPos var33 = var10005;
            boolean var32 = true;
            double var30 = 5.0;
            Box var29 = var10002;
            PlayerEntity var28 = var6;
            Vec3d var27 = var10000;
            double var7 = MioType1623.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var27, (LivingEntity)var28, var29, var30, var32, var33, (BlockPos)var34
            );
            MioType0042 var35 = this.m$$8aZ9rEozS1kJyafItTGMQDqqI8g5Io28fc52XGtnzT9eV1T1s0bgxLdz3vf4TDvqSDmPRybDX7DCNVTxhIBnSA883f1rdlLlb;
            Float var36 = (Float)var35.getValue();
            if (!(var36.floatValue() > var7)
               && !(var7 < MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2)) {
               if (var4 != null) {
                  int var38 = ((-149993444 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
                     - ((protectionSeed ^ var2) & 0xFF);
                  MioType0637 var37 = var4;
                  if (!(var7 > var37.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J(var38))) {
                     continue;
                  }
               }

               var4 = new MioType0637(var6, var7);
            }
         }
      }
   }

   private Hand m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k(int var1) {
      boolean var13;
      label25: {
         OffhandModule var4 = (OffhandModule)NativeBridge.module(OffhandModule.class);
         if (var4.isToggled()) {
            MioType0042 var5 = ((OffhandModule)NativeBridge.module(OffhandModule.class)).m$$Z3uIMX4XPCzWfQuisgXeRdLHTiJVJMVKk7nB7XTqayltsx8pdw2ggJ1rG8U9WC0ENt2pmqh8GjZtJHLTvYSzwO2VkMw5v7ANd;
            MioEnum1733 var10000 = (MioEnum1733)var5.getValue();
            boolean var7 = false;
            MioEnum1733 var6 = var10000;
            if (var6.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var7) == Items.RESPAWN_ANCHOR) {
               var13 = true;
               break label25;
            }
         }

         var13 = false;
      }

      boolean var2 = var13;
      Item var14 = Items.RESPAWN_ANCHOR;
      int var8 = -1750147922;
      int var10001 = (Integer.reverseBytes(var8) ^ var1 - 37) + 43 << 16;
      int var9 = -1750147922;
      int var10 = (var10001 | (Integer.reverseBytes(var9) ^ var1 - 37) + 43 >>> 16) ^ 1592392326;
      int var12 = Integer.reverse(var10) - 37;
      Item var11 = var14;
      Hand var3 = MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var11, var12);
      if (var2 && var3 == null) {
         return null;
      } else {
         return var2 ? Hand.OFF_HAND : Hand.MAIN_HAND;
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, MioType0637 var2) {
      if (var2 == null) {
         return true;
      }

      int var12 = -934748809;
      AnchorAuraModule var11 = this;
      BlockPos var64;
      if (var11.m$$kv2y40jFU7ZXMyQaN4TPUjNU62oiTWJhavKos6kydNqkottKIVR39PgK6x7XbMSDOThnnYELcF5u91zSYO7x6RcPfNKA1hwJf(var12)) {
         SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var14 = -755079400;
         SpeedMineModule var13 = var10000;
         var64 = var13.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var14);
      } else {
         var64 = null;
      }

      boolean var4;
      double var8;
      boolean var68;
label57: {
         label63: {
            BlockPos var3 = var64;
            int var17 = 306836243;
            BlockPos var16 = var1;
            AnchorAuraModule var15 = this;
            var4 = var15.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var16, var17);
            BlockPos var18 = var1;
            Vec3d var65 = Vec3d.ofCenter((Vec3i)var18);
            ClientPlayerEntity var19;
            ClientPlayerEntity var10001 = var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var10002 = ((Entity)var19).getBoundingBox();
            long var20 = 4617315517961601024L;
            int var24 = 306836243;
            BlockPos var23 = var1;
            AnchorAuraModule var22 = this;
            BlockPos var10005 = var22.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var23, var24)
               ? var1
               : var3;
            Object var32 = null;
            BlockPos var31 = var10005;
            boolean var30 = true;
            double var28 = 5.0;
            Box var27 = var10002;
            ClientPlayerEntity var26 = var10001;
            Vec3d var25 = var65;
            double var5 = MioType1623.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var25, (LivingEntity)var26, var27, var28, var30, var31, (BlockPos)var32
            );
            int var34 = -712413608;
            MioType0637 var33 = var2;
            double var66 = var33.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J(var34);
            int var36 = -1766767786;
            MioType0637 var35 = var2;
            PlayerEntity var37 = var35.m$$UVy2gA9c7lrQlYNIJL9PbfNIWLCK1M4vsBHL7fMvRrz4KQ3pABcCrNodCFPfUbZk9lvxH4TYta3KgDO23IrwyazmQS16CkgzX(var36);
            boolean var7 = var66
               >= MioType0869.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var37);
            BlockPos var38 = var1;
            Vec3d var67 = Vec3d.ofCenter((Vec3i)var38);
            int var40 = -1766767786;
            MioType0637 var39 = var2;
            PlayerEntity var69 = var39.m$$UVy2gA9c7lrQlYNIJL9PbfNIWLCK1M4vsBHL7fMvRrz4KQ3pABcCrNodCFPfUbZk9lvxH4TYta3KgDO23IrwyazmQS16CkgzX(var40);
            int var42 = -1766767786;
            MioType0637 var41 = var2;
            PlayerEntity var43 = var41.m$$UVy2gA9c7lrQlYNIJL9PbfNIWLCK1M4vsBHL7fMvRrz4KQ3pABcCrNodCFPfUbZk9lvxH4TYta3KgDO23IrwyazmQS16CkgzX(var42);
            var10002 = ((Entity)var43).getBoundingBox();
            long var44 = 4617315517961601024L;
            int var48 = 306836243;
            BlockPos var47 = var1;
            AnchorAuraModule var46 = this;
            var10005 = var46.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var47, var48) ? var1 : var3;
            Object var56 = null;
            BlockPos var55 = var10005;
            boolean var54 = true;
            double var52 = 5.0;
            Box var51 = var10002;
            PlayerEntity var50 = var69;
            Vec3d var49 = var67;
            var8 = MioType1623.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var49, (LivingEntity)var50, var51, var52, var54, var55, (BlockPos)var56
            );
            if (!var7) {
               MioType0042 var57 = this.m$$GIaG40n68gVwKzchvuSfEKr5KZPoa0EG5gU4dp5jLiMjmRd7Tjppf918ggMxYxbdaCH13mSOtpMnN8JG7zMokJMrczzXSZdcG;
               Float var58 = (Float)var57.getValue();
               if (var5 >= var58.floatValue()) {
                  break label63;
               }
            }

            int var59 = 805030793;
            if (var5 >= MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var59)) {
               MioType0042 var60 = this.m$$ldDRjRQfUm0EJDbTSTIqGN93nSvHMz5OE3KKCtZV2g5P9gcWrtVgINBW92HkV4Tyns3u9DdeV7MlRvMCkNxJtwgZp8N21hHy5;
               Boolean var61 = (Boolean)var60.getValue();
               if (var61) {
                  break label63;
               }
            }

            var68 = false;
            break label57;
         }

         var68 = true;
      }

      boolean var10 = var68;
      if (var4 && !var10) {
         return false;
      }

      MioType0042 var62 = this.m$$8aZ9rEozS1kJyafItTGMQDqqI8g5Io28fc52XGtnzT9eV1T1s0bgxLdz3vf4TDvqSDmPRybDX7DCNVTxhIBnSA883f1rdlLlb;
      Float var63 = (Float)var62.getValue();
      return !(var63.floatValue() > var8)
            && !(var8 < MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2)
         ? var10
         : true;
   }

   private boolean m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(BlockPos var1, int var2) {
      BlockPos var7 = var1;
      MioEnum0791 var6 = MioEnum0791.X8;
      List var3 = var6.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var7);
      List var8 = var3;
      Float var10000;
      if (!MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8)) {
         MioType0042 var9 = this.m$$sCeNXLRXausdU5LpBeKhezzIAiF86et67vRBQiJO7V0roXkFQ0eMNA8kcYIGt1VvHXSRhA9KOIQYTnCpNBfm369OaNb2jJx8B;
         var10000 = (Float)var9.getValue();
      } else {
         MioType0042 var10 = this.m$$IqO5TrlyI6h6XJyH4fAr6Ht0Pc7exWkoiHYcnWILGDZ5LYXJg66vmrBjeXdsm8KzxpQncBxeGI0KgXIJ2WuSzxMc5YDORcjZN;
         var10000 = (Float)var10.getValue();
      }

      Float var11 = var10000;
      double var4 = var11.floatValue();
      int var14 = (((-211555114 ^ var2 + 21) + 15 >>> 15 | (-211555114 ^ var2 + 21) + 15 << 17) ^ protectionSeed) - 21;
      BlockPos var13 = var1;
      AnchorAuraModule var12 = this;
      MioType0637 var17 = var12.m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl(var13, var14);
      BlockPos var16 = var1;
      AnchorAuraModule var15 = this;
      if (!var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17)) {
         ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var46 = ((Entity)var18).getEyePos();
         BlockPos var19 = var1;
         Vec3d var21 = var19.toCenterPos();
         Vec3d var20 = var46;
         if (!(var20.distanceTo(var21) > var4)) {
            BlockPos var23 = var1;
            ClientWorld var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var24 = ((World)var22).getBlockState(var23);
            label41:
            if (((AbstractBlockState)var24).isAir()) {
               int var27 = ((-948056045 + var2 >>> 15 | -948056045 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
               BlockPos var26 = var1;
               AnchorAuraModule var25 = this;
               if (var25.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var26, var27) != null) {
                  int var28 = ((-1998939208 + var2 >>> 15 | -1998939208 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
                  boolean var10001 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var28);
                  MioType0042 var29 = this.m$$sCeNXLRXausdU5LpBeKhezzIAiF86et67vRBQiJO7V0roXkFQ0eMNA8kcYIGt1VvHXSRhA9KOIQYTnCpNBfm369OaNb2jJx8B;
                  Float var30 = (Float)var29.getValue();
                  boolean var33 = var30 <= 0.0F;
                  boolean var32 = var10001;
                  BlockPos var31 = var1;
                  if (MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31, var32, var33)
                     != null) {
                     break label41;
                  }
               }

               MioType0042 var34 = this.m$$uNzTphw5R5BVJb9lfzeWDM2DKBYGzPbduS129vq47d8sgX0CWMzhOQ7DuwmL94nvbsdSLfeoB41us5ewqU7xZdhED7cBORJyp;
               Boolean var35 = (Boolean)var34.getValue();
               if (!var35) {
                  return true;
               }
            }

            boolean var39 = false;
            boolean var38 = true;
            Block var37 = Blocks.RESPAWN_ANCHOR;
            BlockPos var36 = var1;
            if (!MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var36, var37, var38, var39)) {
               int var40 = 1396498831;
               int var10002 = (Integer.reverseBytes(var40) ^ var2 - 37) + 43 << 16;
               int var41 = 1396498831;
               int var42 = (var10002 | (Integer.reverseBytes(var41) ^ var2 - 37) + 43 >>> 16) ^ 1592392326;
               int var45 = Integer.reverse(var42) - 37;
               BlockPos var44 = var1;
               AnchorAuraModule var43 = this;
               if (!var43.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var44, var45)) {
                  return true;
               }
            }

            return false;
         }
      }

      return true;
   }

   private boolean m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(BlockPos var1, int var2) {
      BlockPos var4 = var1;
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var10000 = ((World)var3).getBlockState(var4);
      Block var6 = Blocks.RESPAWN_ANCHOR;
      BlockState var5 = var10000;
      return ((AbstractBlockState)var5).isOf(var6);
   }

   private boolean m$$kv2y40jFU7ZXMyQaN4TPUjNU62oiTWJhavKos6kydNqkottKIVR39PgK6x7XbMSDOThnnYELcF5u91zSYO7x6RcPfNKA1hwJf(int var1) {
      boolean var26;
      label32: {
         int var4 = (2109996796 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         float var2 = Float.intBitsToFloat(var4);
         SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var6 = ((1247881944 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var1) & 0xFF);
         SpeedMineModule var5 = var10000;
         double var22 = var5.m$$VYaI0CQbtllTBalatniyf17kYALDbb7G681DSsxj0F85P6TvdZvIJFEhNemLZYW5hqO7XMxQeQxsk6fhds1CDbrhQmle0p2qN(var6);
         SpeedMineModule var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var8 = (1843035268 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         SpeedMineModule var7 = var10001;
         double var23 = var22 + var7.m$$4gpcZST4YOQmsTWR9gV1n81hgbYk6gKWnL1Regl9eKR9KTMxHRBmsqDnIa87Bw6kXJMSNXWQNin9emGEsXcvUkxRyD0ceWN4k(var8) * var2;
         MioType0042 var9 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$YJcUwwZy2Q7zrjW7kQ8j3G8F2FMLXwFF7lSUTOdh1Dthi04MbqSU5gQzwCDHpPKouR5jwgv7MQNmhhy05hs6SoV7jP05qXaDq;
         Float var10 = (Float)var9.getValue();
         if (var23 >= var10.floatValue()) {
            SpeedMineModule var24 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            int var12 = ((-1203812673 + (protectionSeed ^ var1) ^ 33) >>> 10 | (-1203812673 + (protectionSeed ^ var1) ^ 33) << 22) - (var1 << 14) ^ 3037;
            SpeedMineModule var11 = var24;
            if (var11.m$$ZYRL5c4Rj2p6R6b0oWggMJokOph9Y0RrbOQsKIDGWY3ZUZ9DsNQ4un2qHrSfBH18psd3zFt9sY7hG2LCPK6TlvwNJ44TIvsCi(var12) != null) {
               SpeedMineModule var25 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
               int var13 = (1235669324 ^ var1 << 3) + 6220282 ^ var1;
               int var15 = Integer.reverse(var13) - protectionSeed;
               SpeedMineModule var14 = var25;
               BlockPos var16 = var14.m$$ZYRL5c4Rj2p6R6b0oWggMJokOph9Y0RrbOQsKIDGWY3ZUZ9DsNQ4un2qHrSfBH18psd3zFt9sY7hG2LCPK6TlvwNJ44TIvsCi(var15);
               if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var16)) {
                  var26 = true;
                  break label32;
               }
            }
         }

         var26 = false;
      }

      boolean var3 = var26;
      MioType0042 var17 = this.m$$R96zppgINLdkXzRLYIbQ3AgmOml4PPppZlgT7aYnrWw64gagOloOJdmigGhIOO8UPeQDPVYxz5Y2YO9UfV1PYSzRMa4HRySJt;
      Boolean var18 = (Boolean)var17.getValue();
      if (var18) {
         if (var3) {
            return true;
         }

         SpeedMineModule var27 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         long var20 = 100L;
         SpeedMineModule var19 = var27;
         if (!var19.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var20)) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(int var1) {
      AnchorAuraModule var2 = this;
      if (var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         return true;
      }

      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((LivingEntity)var3).isSleeping()) {
         return true;
      }

      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (var4.isUsingItem()) {
         MioType0042 var5 = this.m$$vtocVTP0CoRNK7FWUmNArdWECLiNN3Ym2ysdPkq3CaNycyRTP36bMrSezWE0lMyZ7B2i5jhsEXmXGGjBv5z3kZXEAZPCoR9Kd;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6) {
            return true;
         }
      }

      ClientPlayerInteractionManager var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      if (var7.isBreakingBlock()) {
         MioType0042 var8 = this.m$$6s9KKqUeNd0yY92cuzScVPnhJukStF2BuR7DZbZ3OizIxT106L5OYMxRR21rYADsYMsUq789BwaeiI70KEABZFqWqkUhYKFTf;
         Boolean var9 = (Boolean)var8.getValue();
         if (var9) {
            return true;
         }
      }

      AutoCrystalModule var10 = (AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class);
      if (var10.isToggled()) {
         AtomicReference var11 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$yPTEGQMRNhrTSqU1v9sUONK69fCwJqABD0BSP5Es4lshBrRRicxwDU9M4S0jl9716MnblSMSOIyQ8MIgTcalVIaojQbb387s2;
         if (var11.get() != null && this.m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe != null) {
            AtomicReference var12 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$yPTEGQMRNhrTSqU1v9sUONK69fCwJqABD0BSP5Es4lshBrRRicxwDU9M4S0jl9716MnblSMSOIyQ8MIgTcalVIaojQbb387s2;
            MioType0216 var10000 = (MioType0216)var12.get();
            int var14 = ((-50774515 + var1 >>> 5 | -50774515 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            MioType0216 var13 = var10000;
            double var21 = var13.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J(var14);
            int var16 = -584658594 - (-1592392286 | var1) ^ var1 >>> 1;
            MioType0637 var15 = this.m$$i0MK4fBOHKnp5WiwFpNDsgu98tqB1gx0NSPYpo5GGitIbVWPhEGl3K01ajrufiKgNHUAMBgjUmd3OrAl1PrC68gxYunCKpWqe;
            if (var21 > var15.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J(var16)) {
               return true;
            }
         }
      }

      int var17 = ((-444428480 + (protectionSeed - var1) >>> 6 | -444428480 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var18 = Integer.reverseBytes(var17) ^ protectionSeed;
      float var22 = MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var18);
      MioType0042 var19 = this.m$$KhOSOlEVYrrP0zhMJBSLdq0JJZ2DTOUSvmtYgnjSERfXzxRY5NQreFgqnbqO6Ehe18ehmG6AeeNKZJoIrgS4eSBxK4ACsYt4B;
      Float var20 = (Float)var19.getValue();
      return var22 < var20;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "p\u00de\u00a7*S\u007f\u00bd\f:\u00ca\u00ac\u00b0\u0089y{K\u00b8%\u0088\u00e1\u00b6}\u0001\u000e\u00bf\u00d6\u001f",
         "\u009d\f\u00b9JW^)\u0082>\u00ea",
         "\u00a7Ii2<\u00c3`\u00e3\u00e5\u0013\u00fd-\u0006\u00d9\u00c9\u0018\u0080\u00c1Z\u0016\u0080\u00a2\u0007\u00a5\u00fc\u00dd\u00d4asa\u0004\u0004A\u0011`=\u0094\u008f\u00b6K\u00c4Ty\u00af \u00bb\u00ad\u0086\u0012\u00ea\u0095\u00be?\u009c\fz\u009d \u00f9`\u00e8@\u0082M\u00f7\u00e8)\u00bc\u00ba\u0080\u00b0",
         "\u00d2\u00be\u00f7\u00earW\u00feg"
      };
      e = var0;
      String[] var1 = new String[4];
      f = var1;
      long[] var2 = new long[]{
         8798014969143046373L,
         -2983103254762494124L,
         -9212913891304564260L,
         1284030414994920448L,
         5997537786174185851L,
         -1586352473138219263L,
         -2348580570832346157L,
         -7407970718764558865L,
         -7129231796815482783L,
         -3656406302466090656L,
         -7590924612568144678L,
         3484904782831476496L,
         -3057318252826580653L,
         7208749550891081324L,
         -6927722353933563649L,
         3700182178852123858L,
         3425740345725387984L,
         -251642408946293990L,
         7742525526336126246L,
         6656188898632266274L,
         -7567852876046363302L,
         2216381904355467144L,
         -7792283308196841832L,
         2488511955893935411L,
         -3027402774497220601L,
         -8993565528984943350L,
         6266728767206563599L,
         -6025988389188030498L,
         4161875798313664241L,
         8311390203567188056L,
         5871969655695658971L,
         8282132288601492066L,
         3659913629123787374L,
         -3381994044977850790L,
         1748632697677115444L,
         3866929249202375699L,
         -1195542779168902420L,
         -1141939916312400945L,
         -1187229530970344225L,
         5666829212746096274L,
         -8006412601126246726L,
         -8524709240445744202L,
         5105228105438623625L,
         8514107877323087L,
         5202839292725897452L,
         -2043495123290728752L,
         -5372005046633152140L,
         4016231628800259010L,
         -3595508173279683821L,
         -3158463296207053768L,
         2501844133543856400L,
         4686966654951987030L,
         5206442351723197883L,
         8340205962287946617L,
         4874650222324943098L,
         283782361174389605L,
         584738725496708694L,
         7546199514947852002L,
         -8616348465280401178L,
         5565369132530727823L,
         -845927427516418144L,
         4818780038222048591L,
         379525012818062522L,
         -218842532778190556L,
         -3234723616760650977L,
         5242220296162074060L,
         5627015727989713143L,
         4462763247505340807L,
         2599483463229692967L,
         -7269406308681040558L,
         3701887657331132776L,
         5928098922422905094L,
         -6627657401594605507L,
         -1955174798349925696L,
         -8921983287523422993L,
         -6492363858842510532L,
         4808798048500667637L,
         1307215972156577631L,
         -2950274147681825329L,
         4917197388647356153L,
         -8280463840500234369L,
         -4289375735987181306L,
         -6843613317297293515L,
         -7788050672147052367L,
         7528439172810929225L,
         4212757090854072495L,
         -886769256473117289L,
         1718074907852426472L,
         2457339669262291571L,
         -7152581459738686402L,
         3880396640745058897L,
         -6960289421574244446L,
         -6945793873142030252L,
         8593788884328531979L,
         8289620770016888310L,
         -8145825541333797437L,
         3249852115972483459L,
         -8278028194781604321L,
         3612297748982615695L,
         -101707341726520937L,
         -2342694093914470253L,
         1464096792659171624L,
         -1292445276702864962L,
         -6803631982308273579L,
         -1857147739894730390L,
         -6141566014643686879L,
         2299020345140854421L,
         -163035827990309022L,
         -9115021418930249098L,
         8197174080770856729L,
         1353698256715738659L,
         8849251774500808373L,
         -1911272630693285067L,
         -7263233093753290178L,
         -4451941780313625148L,
         -8148377784610742071L,
         -8466188529944791066L,
         -5970827749635806973L,
         6355932384489497638L,
         -4514904959262857119L,
         113312207049495328L,
         7340436716580993754L,
         -8455457633827627914L,
         2363737535621878944L,
         -1323245234334519020L,
         8614400541956920874L,
         -2292390374124639206L,
         -5302014980927123808L,
         -2428885586609168021L,
         7787845050142545716L,
         4335277208779616756L,
         3197783141606315185L,
         -1256248766131228592L,
         3360814533314301988L,
         -2145968747773788412L,
         -8816895845017763708L,
         -489035826537960214L,
         -915197534025352899L,
         -7400734995686647311L,
         -6174056578521073429L,
         4457869532895193971L,
         -1240355925688144085L,
         1727154566649587223L,
         1768537577628029197L,
         -2334062276806786228L,
         1092205944857224475L,
         6236408280229127804L,
         -8878777034630268079L,
         -7416564744543153694L,
         -565620631546750657L,
         -3608420396946427219L,
         2449928284965332208L,
         4528945264443363106L,
         -1804583712282730831L,
         1270610853397340608L,
         -4936198613392747161L,
         5966541508047443865L,
         6648367936955629598L,
         7079312758651572530L,
         20454982280469847L,
         2123031485100686775L,
         -1140537081807520494L,
         8264903262111257345L,
         6207986547020541900L,
         8862448213298879351L,
         -7414409634306766855L,
         2793858273108706868L,
         -2234370655910696639L,
         1856079587658272121L,
         2924891572084413364L
      };
      g = var2;
      Integer[] var3 = new Integer[170];
      h = var3;
      long[] var4 = new long[]{
         7294284301273398429L,
         5447862975861245751L,
         9111997805478631726L,
         5846815384192330298L,
         4245945277619188455L,
         3033341517570733779L,
         8089067047305949230L,
         1475449236389293833L,
         7691907638582335900L,
         8198348291011253485L,
         6547618722785449852L,
         852282200957588788L,
         4088819037601914513L,
         -8966320766569506984L,
         7181356712686587762L,
         8731109812659646023L,
         8950321025584839548L,
         1940939063265114212L,
         3144013251846648564L,
         4742560383014720009L,
         -2894334016583423688L,
         5251769584745425437L,
         1095842433888353784L,
         4620248363086633390L,
         3645762762936124021L,
         5018831877629666338L,
         7300315798381605352L,
         1726662473016029376L,
         1788991974274954139L,
         7123572969127461836L,
         -9043583604701759228L,
         -8394200445130061243L,
         -2720625394414158076L,
         619536505154362266L,
         3215001690053282378L
      };
      i = var4;
      Long[] var5 = new Long[35];
      j = var5;
      Object[] var6 = new Object[]{
         "\u0007|\u000euc[\u0007|\u0019)oT\u001d7\u00197oA\u001aFHm<\u0004",
         "\u001du<\u001c\u00114\u001du+@\u001d;\u0007>+^\u001d.\u0000Oz\u0001Oe",
         "0\u001btw^M>\u00123\u007fYVs\u0013~>gM';\u001cX^e\u0016\u000f\u000e_dT6\u0011>k]u\n\u001f\u001eI]t>-.qPSm1\u000b,mR\u0014\u00175(el2\u0006\"#US\u001797pVf06\u0014LDN\u001f\t#u`m\u0007==`^L\u0011\u001co*NE;9ni{F\u000f\b-t\u000fkl\u0004\u0011RM",
         "\u00183\u007fbOT\u00183h>C[\u0002xh CN\u0005\t9\u007f\u0017\r",
         "&ny\u001b;k&nnG7d<%nY7q;T<\u0007`:",
         void.class,
         "\b\u0010\u000e\t\u0015\u007f\b\u0010\u0019U\u0019p\u0012[\u0019K\u0019e\u0015*H\u0011@&",
         boolean.class,
         "?z\u0000PhT4u\u0011\u001f\u0004W:w\u0013P(",
         "e|#\u0005QMkud\rVV&t)Lo{OUK\u0018B\u0010Om@.aGr`H\u001dziPQZ<\u000bU][j\u0007hw~o~;YcEiZ:hHMuD\u000f\t\u0014\u007f^~\u0019K\u0015l.9>j\u0014Mt<\u0006\fQOOBPlSin@8`hrM]XsQflc2k\u0013D~Z\u0001s",
         int.class,
         "!\u0017\u0000O\u0005d/\u001eGG\u0002\u007fb\u001f\n\u0006\u001fd\u001b\u0013YG\u000f3}\u001aXu:<\"\"zV\u0019J\u000eBJ[\u001bGt\u0000]T\u0000n%:\u001fR\u00058\u00000y@%e}KH\u0011]A%\u0001~c;g\u001f\u000btQ\u001cY\"\u0010cE\u0001j\u0015C\u001d\u001a4<z<h\u00134:\u0015\u0003{n\u0016y$?[V\u0019_x\u0010\u001cDT",
         "9\u000bWZG\f9\u000b@\u0006K\u0003#@@\u0018K\u0016$1\u0011A\u0013S",
         "\u001dE3:HV\u0003M)u\u0005L\u0019G0)\u0014F\u0019Pk:\u0012L\u001aM&u'W\u0018I,84F\u0011A7>\b@\u0012",
         "T\u0011Xq~{_\u001eI>\u001fuT\u0015Md",
         "\u0004\u0019<*I_\n\u0010{\"NDG\u00116c\u0010g'&f\u001d\u0013Q,\u0016+0\u0013\t[Nz,lJ\u0003\fF\tv_Z9Z\u0000h@\u001b\u001ba\tSY\u00101^$I}3\fy2z^Q\u0014\"4\u0014X-\u0010 \u0016Ae\u001d(Tsa[&\u001fv7f\u00023/J\u0002x` $+\u0001i{&D$ QH\u0004\u0013u\u000eD",
         "\u0010\u0003L\u0013a/\u0010\u0003[Om \nH[Qm5\r9\u000e\u000e:",
         "y@\u0000}_'rO\u001127'|@\u0002",
         float.class,
         "!\u0002lV\u0011?/\u000b+^\u0016$b\nf\u001f9\u0000\u007fV\u0000}\u00102\u001e_\f~H3\"0;S\u0016c9^6w/3\u0000\u000b i\u001c<y\u000f\t\r\u0002\u001e\"\u000b&CL\u0004\u000f\b IMf\u0007\b:_\u0016;\u0004*\fi\u0016%tR3\\2e/,ukM`=4uq; t&-z*#\u0014\u0013/x\u001dd{\u000bzm ",
         "@?1\bahN6v\u0000fs\u00037;AgC\u001b\u0014-\u0013XnbhO\u0002CRW7|*{QI8EUM?O\u001cJVYS\u0015\nX\u0004cjW3W<LLc+PPLLc (\u0001l0\u001ch]00ca\u001ep\u0004rPk\u0013s\\x6W/u\u0001ZHa ]3|o`=*?LS\u0014)L\u0010^",
         "+\u0007d\u000fyE%\u000e#\u0007~^h\u000fnFEsv\u0003/4xF\u0003:\u0000\u0012[M(\u000e\u000e*_H\u000b.\u000e,@O\u001fP\u0003\u0017Q`\u00023\f!aH<\f|\u001aTH\u007fW\u0010Zy_\u0015\u000f<[bM/\n\u000fUF`\u0017V\u0001P#d#\f<&Fr\u0000\u0015: {\u001f\u007f(0'(i$\u000b|\u0007 I,-x\u000eZ",
         "*\u0017\u001enRL$\u001eYfUWi\u001f\u0014'\f\u00153AXWn\u001570SsVU?=dGpL\u001e\u0007ujTy3;~ncR\b\u0016~k\u000bQ\r'\u0006wXQpCArRt\u0013\u0002\u007fHqV/\u001a\bwu\u0010r1FMYz\u0011\u0019dU\nWs\u0002QuOK\u0011\u0001\\QQT\u000f\u0004gK\to\u0013\u0002\u0002iV",
         double.class,
         "ed>U\u0007\u000eed)\t\u000b\u0001\u007f/)\u0017\u000b\u0014x^}O\\",
         "5N};)Z;G:3.AvFwr\rf\u0012` ;p@aj+d#\u0007i|<\f\u001a@\u000f[1d\u0003xhB;8\u0015Q\u0013N=n\tc?}d\u000fuL<l29\u0016eo~:n\ne\u0001d1\u0018x_>R\u0014`.\u0005?l=8\fv3C#\u0004\u0014t!}7g+\u00040I9\u001e:E=\u007f\u0006\f6",
         "z\u007f+!RVqp:n5Td{:%\u000e",
         "k:\u0002[\u0012;k:\u0015\u0007\u001e4qq\u0015\u0019\u001e!v\u0000DAL",
         "i5\u001b1\u001f\u001ai5\fm\u0013\u0015s~\fs\u0013\u0000t\u000f]*DB",
         ">K\u0016`'S5D\u0007/ZK&C\u000ef",
         "Yi}We>Yij\u000bi1C\"j\u0015i$DS;K<o",
         "9\u0004\u000bZ\u0006*9\u0004\u001c\u0006\n%#O\u001c\u0018\n0$>IGS",
         "c8]lJcm1\u001adMx 0W%D}h?87U;y\u0014<`P{Z'CeaoH\u001aBhD`K>\u001bYex=i>B[eD-\u0003DU]9\u0018\u001aoLTa\u0012\u0017ed\u007fhl=KGF:8\u0017SUA@\u000fADaI[37sOOh\u0007;9ym{$GlH8f\f!1D",
         "j.&{\u001a%d'as\u001d>)&,2+|n<yA$\u0012ixkZB\u0010Vyp})y^\u0003:@G\u0013P{Lf;\u0005k\u007fbx\u0004\u001d@\u0019~d\u0015\u001ck\u0003}^%\b>\u0005<\u007f%?E\u001d8\\<~k,yQ\u001cx]8;p\u000b\u000558;c\u000b-~\u007fDg\u001f\u0002u\u0004cA5\"6%Dr>",
         "\u0016z\u001et \u000f\u0016z\t(,\u0000\f1\t6,\u0015\u000b@]n{_",
         "kT8 \u0015je]\u007f(\u0012q(\\2i$3oFg\u001a+]h\u0002u\u0001M_W\u0003n&&6_y$\u001bH\\Q\u0001R=4Jj\u0005|#\u000bRAc`?\u001aSjyc\u0005*G?\u007f\"$*pDg&\u000731jVg\n\u00137\\B%+\u0004J4B%8\u0004b\u007f\u0005Z<\u0010Mt~}\u001a:m7_Z)1!k\u00152\u00194\\ek##(koY},\u0014lswO\u001c\u0011Atepy\u0019p4uU\u001c\bAhAw=\u000bDEV[<OlrDL}\t4qRLt+hKrO\u0007LVr\u0006c$+gc~E4-]Wc{\u0003\u001fn\\B[\"-qUW`>K2Hs\u007f\u0000",
         "\u007f+\u0014,k\u0014\u007f+\u0003pg\u001be`\u0003ng\u000eb\u0011R1>O",
         "4CL\u001c\u0018F4C[@\u0014I.\b[^\u0014\\)y\t\u0004C\u001e",
         "R\u001d\u0010e\f4\\\u0014Wm\u000b/\u0011\u0015\u001a,/\u0003r?lL1\u0016^1Z_Q,I,KR?(\u000b)[_]\nk\u001ft\u007f..]\bI9=-\\\u000bIQW\u0018WJxN\u0013\u001aY\u0000yI\u0016=~\u000f\b>'\u0019f1JzVcK2ga\u0004\u0012t-kL'\u0014{!\u007ff01u\u001cI]S\u0018{J\fx+",
         long.class,
         "8EO;X?6L\b3_${MEr|e/f)\u0001\u0001\u0002\u0002o\u00160u\u001c;\u0015X?~\u0017\u001a\u0014#\u000fI\u0005\u0016\u0017\u000f2~c-\u0015\u00111U7lM%\u001e|\u0014=C#'ab\u001dN\u0012'K60uU>\u0006\u001a\u0017W60Y\nfA.de\u0013`C\u0000\u0015t=\u0018U%\u0015\u007fi?N):G\u0019\u0004h7=t",
         "e:",
         "}2\u0010jd\u001b}2\u00076h\u0014gy\u0007(h\u0001`\bVs?K",
         "Hmw VpCbfo;sO|`3\u0019~Ni",
         "5ML\u000ezz;D\u000b\u0006}avEFGU}\u001d_.\u0005ZX5K\u0007Q~ 0\u001e0\u0013EZ.\u0010S*rY0c\u0000\tWZ9QPS*W=\u001f3!DV7\u001a\u0016[Ea6{\u00015^~-{(.`M6~\t\u0017c[\tF:.kmhm0\u0012 W`R\t%F$\u001d\u007fV\u001bY%kQ\u0015\u0014d",
         ".?",
         "o9[I\rLa0\u001cA\nW,1Q\u0000\u000fHEoDQ.L03GW-Of\u0015\u001bH\nEO38q,w:0>l\\eu=$o\b`:,=\u0012/Ox\u0015?g&HO\u001a\u0006\u001d0Rw/;B\"Jdj\u001cN3y4*\u0018R\u0013Mz54I\u0015MX-\u001bl7m`h\u0004]\u0017tP4\u0014w#",
         "Ais60\u0007O`4>7\u001c\u0002ay\u007f PzO4h+)Zd0n) fkh\u0002:<iEd\u0011`;xx75*-XK6\u00185\u000eKZ\u001bm4YBj\r,\n\u0018^b\u0018h(\fVx*3\f\u0003\u001fy.\u0001\u001c]X<i\u0010(<\u001bC%?\u0001\"z>%\u000f\u0017\u001ei?-)\u0015\u001cXm(3#",
         "Q)NX\u001d9Q)Y\u0004\u00116KbY\u001a\u0011#L\u0013\u000bAIb",
         "u\u001cU\u0010k){\u0015\u0012\u0018l26\u0014_Yk\f+\u0012\u001e4H\u0016^4(\nS\u001f+\u00173\u0013f#M\u0017\u001d\u0016p\u0004(\u0015\u000233>s(8\u0007Dt+\u001a?\u0012pqO/\u001a\u0007`#|\u0001.\u0019Rt~I1>L\u0000bO9\u0014w\u0010}+=7xt]4*(3vU\u001c(\u000e1\u0007I\u000f\t\u0015VqpI\t\bZ",
         "-N^\u0014@T#G\u0019\u001cGOnFT]lx7n\u0015\u0015b\r\u000fF5JE|/O!\u001fg\u0003vl\u0014\u0012Pj2\u001c\u0007\r\u001cU\"X\u0018/`~\u000eM\u0016>kt\u0002\u001c\u0005\u0013kt\u0018o\u0017\u0013Hh3J$>hl\u0005\\\u0019Adr\u0011I\u001b8c\frL\u0018/\u001fb4{:\u0015N]t~G4e^\u0014\u001254h",
         "(1\u001bws^#>\n8\u0019]72\u0001s",
         "j(]?\u0011\u0007d!\u001a7\u0016\u001c) Wv=\u001cJ\u0002\u0015\u0016;?D\u001d!!0+d\u0019)f6\u0018P(J\u0019;*c~\u0017*,\u0007Q>\u0019\u001b>\u001dB\u0015\u0002'\u0002\u0005U \u0001\u000419a~\u0019$HPF\u001c\"\u001c4+C\u001f$\u0015\u0001^Q|\u001b\u000b5<i>@5\u000b\u0003J;#e\u0012QK~J9\u001a9C!\u00124\f",
         "kfw$V\u0019`ifk1\u0001du`'\u0014\u0010",
         "Z8M\u0014~9T1\n\u001cy\"\u00190G]x!O*[I%\f\\\u0015\u0010\u0017R&O1\u0015\u0001#$Ce\u0000:Y\u0019M\u001c&0c\u0013T1\u0005\u0000n4u?;N~gT2\f\u0013t8Fm\u000e<Ug\u00050\"\u0015S8\u00066%M\\7g3\u0016\ne!x\u0015!;|\u001cV\bS\r%\u001e\u0006d\u0011\u001cm\u0001O'\b5d",
         "4pJHIw:y\r@Nlwx@\u0001rs8v\n@\u0011~iaR\u0012Sb\u0012[%rCT\tX\u0005\\\u0019s0D\rqmR\b'5}g@0~\tHbu!r\u0011Ioj\u0000r&bmu\u0003lQhOW\u001dG)C\u0010j)\u007f\u0001\u0017\u0010}\u001fZWFCB\u0013&\u0015_O[\u0014%-Gb`\u0015s\u0007ju",
         "\u001c3\u001d\u00044j\u0002;\u0007KVv\u0005&",
         "\u00039@?\u0013\u0004\u00039Wc\u001f\u000b\u0019rW}\u001f\u001e\u001e\u0003\u0005#GZ",
         "_\u001d\"M^]_\u001d5\u0011RREV5\u000fRGB'dP\u000b",
         "\u0012&O@D\b\u001c/\bHC\u0013Q.E\tX\u0000I+\u0016zN4G(\u0004\u001fa?9\u000f;i{\b\u001a6*\u0019J+\fr5I[/*:(|T-+.\u0017wZ\u0016\u0013\u0004\tb^\r\u0011&/CJ\r\u00059%@C/9\u000f%wk\u0013N\u0005\u0017\\E\u0011'\n\n@A3\u0016(,h{%\u0016\u001b3\u001dF^5s&Fd",
         "B`L?\u0012\u0015B`[c\u001e\u001aX+[}\u001e\u000f_Z\t\"OE",
         "\u001a\u0019\\E\u00157\u001a\u0019K\u0019\u00198\u0000RK\u0007\u0019-\u0007#\u0019]Mi",
         "-\u00192f~Q#\u0010unyJn\u00118/B\nu3jYVl\u0006\nXim\b\"&UL`g48Lj|zs\u001dqqEPw\u0014(Jv\u000b#\u000exI}j\u0017,*`gX-JphuRtNd:Og\fMhBSSr;W^ f\u0012:-ooV96[F\"J/\u001dX:Xg50rLG",
         "F'Fn\u0002MH.\u0001f\u0005V\u0005/L'YHd\u0005,2\u001eudr9F\reh\u000b\u0003M\u001ecrw\nD,Dy2)3Rr\u001a%\u0010s\u0001tL2YD\u0001\u0014\u0018u\tp;J\u001e.85\u000fg_\u0015]m\u0005mA6%U\u0007L]#;W/E_(+{\u001eiA\f\ne\u001fUF\u0001\u0011d\u0001QC\b\u0002F2",
         "Q\u0005*f\u0001\f_\fmn\u0006\u0017\u0012\r /Z\ts'@:\u001d4sPUN\u000e$\u007f)oE\u001d\"eUfL/\u0005n\u0010E;Q3\r\u0007|{\u00025[\u00105L\u0002U\u000fWex8\u000b\t\fT=\f&H71e\u0006,V\u0014I]\u0004\rJ\u0001W_,\u0004H\nGs\u001d(V.fm\u001c\u0014Q#}l\u0002\u0010T*nN1GQD y\u0011\fH$TF\u0012)l\u0012QE>Q\t1V|\t5E1`|!4[\u0002`_\"\u0015\b\u0004Fb)!d\u0013l81\u0013_\u0007Bl\u0004\u0017J*lf\u0019VN.p>[\u0016\u000e\u0014T9?\u0013y\u0010w9//O\u0002pf\r\u0005~,e^Z.eU3n\u001b\u0006Z\u0019AQ",
         "u\u000f]q\u007fwk\u0007G>\u0018vz\u001cJd>p",
         "]\u000b.\u0012{E(+%\u001dj\nI%.\u0016nP=",
         "%-Mc%\u000e;%W,h\u0014!/Npy\u001e!8\u0015Ad\u0016? ^vj\u0019#)}w\u007f\u000e=)",
         "\u00105zXb\u001e\u000e=`\u0017*\u001e\u00147xP#\u0005T\u0012yW/\u001f\u0013;b",
         ";\u001d9u\u000fn0\u0012(:dz2\u0019?`Hm?",
         "W\u0018N[k/I\u0010T\u0014#/S\u001aLS*4\u0013*MJ56T\u001cJ",
         "e\u0011\b%v\n{\u0019\u0012j;\u0010a\u0013\u000b6*\u001aa\u0004P\u0001 \u001al\u0005\n+*",
         "\u000ek\u0006\u00056&\u000ek\u0011Y:)\u0014 \u0011G:<\u0013QC\u001cbv",
         "MG",
         "^[\u0006=DDPRA5C_\u001dS\fty\u0013Gyy\u001fAE\u0002w\u001a3wYd\u007f_6WLAU\u00109b`\u0005i\u0011$e\u007fjOa%~dDyf\u0003wyX\u007f\u0011\u001auGtDd\u0004~I\nIGbIRKlK)\u001e]`\u007f@#h\u0013]XP\u0016hZQU~2A\u001b`r\u001b6}EbOC\ty",
         "\u0012?#\u0011\u0004w\u001c6d\u0019\u0003lQ7)X.T+\u001c|HUO\u001d\u0010e\t^{7\nO,5^\u000e\u001ctN\u001fNH*j7')\u0019\u000fu+#t\u0006k`\u00109M.\u0019J0\u0001A%\"9\u001f\u001e(\u0019#t*\tS)\fy\u000f^_\u0006/K6$o\t>f,:k1\u0010i\u0018\u001eQ3;yO5t\u001a\u000fuL\\",
         "%q\u001fk<O+xXc;Tfy\u0015\"-\u0015\u0019\\\u0005JfH&qH?$E\u0019set?w\u0007mUL\u001bk?_rV\u001fi/AH>\u0005i\u0006\\uv?\u0011\u0011X\u0001Tbq1FXr\u0010z)&hw\u0018sq^e5mLx}\\raV:y\u00034\u0011L\u0007ve\u007flN\t@d7?S- uA&",
         "`Ct\u0007nCnJ3\u000fiX#K~N]tEu\u000f\u0019u\u0019Aj(\\]@\\t4]RhWg,YqDW_\u001b\u00197kG\u0012\u001e\u0013@OkQ\u001d\u0013c|xjb0VvWhb,4z5o\nY4nwPc\u0001DtJr\u000b\t5v\u007fh\u0002\u0003d\\t|\u001d\u000ec[@V;\u001bm\\C`6\u0007^",
         "\u000f]\u007f,XD\u000f]hpTK\u0015\u0016hnT^\u0012g91\u0006\u0015E[gcF^>\n81\f",
         "bm1fyabm&:unx&&$u{\u007fWv~%8",
         "KUy\u0000N}@ZhO-pU\\",
         "\u000f1\u000f0@X\u00119\u0015\u007f!]\u00119\u0016?\u000fA",
         "~nA#>+`f[lS1y\u007fV0q*{}",
         "\u000bD\u00144F6\u0015L\u000e{\u001b7\u0013@\u00038F\u0010\u0015W\u00074\u0005",
         "\rrC\u0015K~\u0013zYZ\u0003~\tpA\u001d\neICG\u0011\u0001b\u0004rA\u0011",
         "N @p)bN W,%mTkW2%xS\u001a\u0007gr>",
         "-\f\u0015gq6#\u0005Rov-n\u0004\u001f.(\u0017\u0007&\\bh\t\n&h__\u0012\u000e\u001clc_\t\u000e B;T8\u000f\u001aK}Y\r\u00019\\A^\u001f%\u0003C~r*\u000f\u0005|Ot\u0001/XAd,#$\u000blmt\u001b\u0015[laP\u000f\"3pSb*\u0016\rrCt<\u000e.bCs\u001cs.\t:Slp(PL*",
         ",\u001680VB\"\u001f\u007f8QYo\u001e2y{\u001e\f\u0004AjRW\u0019\u0019fd\t|xCD\rVN\u0000F_j~Z/Dzkkj8=z\u0014UZq\u001a!\rVC\u0012\"{l\t\u001et<'o\nhq\nw\u001csj/2s\u001bq\u007f\u0011\u001a!4ja,\u0000Q\u001ck\u001av\u0007G:ttr\u0007S\u001bHC#\u000bO2\u000e",
         "Sgw\u0010)|]n0\u0018.g\u0010o}Y1#KE\u0014$(cr[\u0003\u0019uFoN\t9\u0002byN \u000f\u0003^|R7I-cnx73\u0016u\u000fm\u0011:&A\u000f4<\u001e\u001a`m:6JsFwJ:\u0013\u0014Qx@)O\"xL0+\u0019\u001a{\nZ!'\bx\bE;*3xgz)O(v\tw-5\u0011",
         "\u0000en=\u000f\u0013\u000bj\u007frs\n\u0004jy>M\u001a",
         "#\u00106h\u0015\f=\u0011u&h\r,\u001d-3\u0004?zYtjSh\"\u000e<k\u0010\f$\b(9h\n0\u001aq)\f\u00141Y?T",
         "Z\rs_z\u0001\u0001\u001d|]\u001bX]\u0018@\u000b\u007fDVd!\u000f @\u0000\n|^cY;",
         "2g\u0005V\u001fP'/\u000eLx\u000b:\"\u000eS\u00149geW\nx\u00155<\u001eU\u0003\u0002g.n\r\u001aU>#\u0002[\u001cR,,n",
         "\u000fn%Do{I2(T:\u0003P2?X\u00022O02OziW%,$",
         "M\u007fTK{$D,\u0015\u000e\u0001xJl\u0005\u0012mJ\u001d!_N\u0001 \u001f-\b\u0011{o\u001f ^u",
         ")b\u001a}vv6b\u0011(\u001d*zq\u0005NS\u0013:1#/r\u0010\u001f=#%-\r\u0013\u00047H_\u000618\nly>9\u0014Z]b\u0017n-4Kz\f1\u0007Ve$5,c ~G0\u00156\u0011i{u2\u0002\u0014j$-\u0004\fRu$>\u001c%!__t6&%o]\u0004\u000b%'HB\fff2/v2l\u0010#\u0014f-4-\u000boq\u007f&]W, \"2'\u0018,-tV",
         "\"i7\u0005D\u001d7#y\u0001-A.n\r\u0018Q[\u0014u\t\u001dJI4\u0012x\u0014\u0016Ys|%EU@Hy8\u0016OGu*{\u0001\u001c ",
         "6#\u001e6\u0004qo)\u0005e\u0004Ab:\u0007d\f=n-\n`\u0010%~JUc\u00108w3S7HpaJU`\u0006~\u007fz\fj\u001d-\u007fJ",
         "!Cly=1s\u0006=l+_}U{p{\u0006XE\u0013;&9u\bfy+\u0006w%-b\u0019\u0018i\u0015\u0015F\u0005 [2\u000fB\u00070E\bgX\u0007\u0019X5/b\u007f\u000e\\A\r?\u001f.B\u0018+M\u00146\"(.E\u001dnZ%l0\"gy\u001c+<8%}CmL\"\u0018r%&1 \u0016D$nb=2$5\u0018{F$z\u001b'a=3(\tWb~-|\u001f.b61yymkx=vInm6e\u0018Do=+;b\u000bo0}_\"\u0002.=z/&\u0000-{F`uB.;(=$\u00017\u0000{g%\u00143z4g(BW",
         "W)k%\n\u0004@{yU\u000e\u0012P+n9<F\u0014s8nkEGuk;[FA;3U\u0010\u001dN;h.\u0007O\\K",
         "4#\u0010\f\u0015\u0006ffA\u0019\u0003hh5\u0007\u00073-s$N<WWOYf\u0012T\u0002Iuz)T'VCBE\rPpya\u0011Q\f\\_\u0011\u0010\t\u0011m@K<\u0002SaZ\u00131-\u0004`ia'%\u000b]HON?%|ie\u0012\u001e3TVb/+%lEsN\u000e3k#[\u001c\t\u0002I\"@.\u001c\u0019Sgk\u0011nW`\"RN\u0000\n1aKuSP0tO\u000f\u001cP=\"+",
         "/*V{\f\fepN|o\\so' \u0016\\cx_{\u000eI}\u0013",
         "\u0006!5\u007fVM\u00057! ?C\u0004,;\"SqRkfz\u0006&\u000bh)!Y_\u000b 5$?",
         "\u0005\u0017\u0002@\u001e[LM\tJfJ\u0011\u000e_[f\u000f\u0011NK\u001c\bR@\rR']MANTK\f\u000b\u0003\u001f2",
         "F-sfe,X`,hYp\npIV\b~tasJ?tF?|v8hh\rLs\u0015oz2){$/j\u0017Lj\u0015s^5mi\u0010^I\u0019l-8i[\u000e-k`jM\u000e$I<Pm\rW.\u0002i\u0019!tI3xa\u0007dO\tL|9S}:G]\u0019rO%NH\"n)fSl=P\u0016`+Ofiy2jC%~\u00166v\u001d.(}3t[e\u0015+a(K8oda%\u001d\\",
         "\u0004zx;\u000f8R'c:ETVuc=>;^#pdU>\\e;YQ7\u0006j?2T5@!\u0002",
         "Q\u0017@\u0000z:R\u0001T_\u00134S\u001aN]\u007f\u0006\u0000_\u0017\u0001\u0013l\u0006[C^i#\u0006V\u0015:",
         "=\u0004*X\u0003IaK1Q\u0012qa\u0017~}< oioG \u0017e[1H\u001c\u0010yu\u0003x\u0019=~g<\u001d\u0011\f>w\u0019x\u0000=bC;Y\u00038OT\u0017XG\u0010xF\u0000\u0019\u0001H{P\u0000\u0010#\u0014Ap\u0003cD*x\u0004/@#\u001bi|\tP%!]a7g\u0017\u0012V@\u0017F%\r_U,ZCNBq3d|H4F(M\u0010\u000bkB;\u001a|L<\u0006?E\u0006\u0003<\u000bi!",
         "M\u001c\\BF5S\u001d\u0004\b%l\u0010S\fP|x}\u001a[o\u001b0G\u0010sNAG\u0007\"Zvi5X\u000fD\u0001IncEYvJw\u0005\u0012cSTg`\u000eARwg\u007f8\u0002jhj]\u0005bR\u0019sU>W\\I7`\r\u0004bDuB8F_xWB\u0015[\u000fjQ\f\u0012em_Xc\u001daH~hrO^0\u001ad\u0007\u0006\u0006^G5D\u001f=\u000fH2EDSR\u0019q\\\u007f\u0006M\u00182Z\u0013W\u000bZc<",
         "G!J\u0004\u001e^^3\u0005\u0003x[C\"k\u0003\u001cIC^\u0004\u0013\u0017IE&_\u000b\u0002W.",
         "(\u0001t~<RlYw7x6tJ1=0Qm*E\u00023tI\u001c@\u0001\u001f\f,?G8(h`?q8\u0000i~\fq\u001b\u0003H-\nW&\b|A\u001d}|\u0010Nz\tS(%Jo$}\"8\u000bk azzK+\u001aE}\u001eN\\\u001ef}\u000erj\fa\",X[\"t\u001a{s@[\"*:[\u007f\u0017P\u0015A\fj\u001f {1\bh\u001cfGxQo\ry #Uh\u001a,GzK,]{++\rn\f\u001d",
         "\u0006^=J\u001cH@\n8\u0019%AQJ#\u0017bU\u001b\n/#wg@;\u0011\u0014\u001e\u0019?_2\b@[D\u001cs\u0003{kM\u0003.-\u0018a\u0003\\\u001d)gn/*\u00034\u001d`,8\bOK\u001e\u0003_s\u001a|J\u0010Yx\u0019wB\u0014^\u000eHjc\u001a\u001e<?\u001cv$\u001e\u001e\nNi0[\r\u001eTF\u001d\u0002?\u0002e_8!}sG\u001c\u000f\u0002%\nGT\u0013\u0007CLH\u001f\u0004]-\u0011\u0019\\\u001dfz\u001d\u001c\u001d\u0011\u000f{\u000fO^\u0014f",
         "A\r^vZm\u0006\u0006F\u007f88TPkGi6*AQ[^<\u0018\u001f^gY 6-nbt'$\u0012\u000bjEg47n{t;\u0000\u0015Oxq\u0016\u00179N<Y!\u0005.\u000fz\u0001\"\u0013.\u0006X]\u00183-u?c!G\u0001VXR0?'F^h\u0004\"\u0019ql[\u000f\u00039P^D\u0006\u0016\u0002L8\u0007\u001b2\u001dr\u0007C?\u001a\fV|Tm\b|Wv^-DEI;\u0001#xA\u000f:U9\u0002\u000e\u000f7\u0003]",
         "8\n!+{\u000etW&.F\u0014d\u001b07\u001a)1\u000e'\u0002#\u001c\"m8|v\u001b:r\u0001\u0015;*\u0011W'\"\u0006,vx\u000e\u0007\u0004\u0010\u0011r\u0010\u0012\u0006-uF\u0000\u0014* %E)0\u0007\u001f2|\r\"6\u0011\u0015i0\u0004\u000b0)f\u000b)\u00005:p\u000e\u001c\u001b7.X\u0010\u0000z \"Z%(\"\u0015\u0007H\u0007\u0002!\u001f\u0018\u000b\bM{IuZ.74Ix\fJ='\u0011.\b5?{\u0018\"7",
         "IR9j\"\u0005\u0014\u00161e^\u0007\u001e\b&6\u0019\u0017wQcf3\u001d\r\u001eckeyIR9j\"\u0005\u0014\u00161e^",
         ".|!Y2~o}s\u001bq\u0005ro1]!}|\u0011F=rTP\u001ax\u001a\u0012ZMrr?wc'z}\u000e$Tt}r\"\u0011cSzG\f!a&.^;\u007fFK\u0006m!\u0014Or8d-(D~s\"+1;t\u0013_$\u0015CG\u001cD'/c&.x.\u0003~G(c<-uM2QY%hH\u0005!\u0002N:zxdZ g+;}a!f,1 \n$djz\u001d",
         "#\n)}\u0001&2\u000bl=y&8\u0014- >6Q\u001f3v\u000be:\u001a10@X#\n)}\u0001&2\u000bl=y",
         "\u0003\u0019nJ^*D\u0012vC<\u007f\u0016D>\n[h\n8v@\u0003wf\bwQf%Q\f~I^W\u0005%EvDfY!g``HCXC^\u0000y\u00075D\u0007M}\u0004\u0010|[Eh^%=qbch2H\u0003Y{J\u0006D\u007fUyGPAT~Q\u0006,<VnZvUl\u0002Q]g-a|fud\u0014L;\u0003w\u0001\u0011<U^&B\b\u0007\u0000A'\u0001\u000ekQ\u0007ePh",
         "W\b\u000fe7uB@\u0004\u007fP._M\u0004`<\u001c\u000b\u0001X:nK\u000b\n];\"$RH\u001cw-K",
         "=Y\u001b!XS>^X$*G4\u0003{dug2Z~Svx\f\u000fATD}\u001e\u001bH`vm\u0013:GEXx&!|Aiyv)C(FB\u0002\f_GHAp\u0001\u001dXu~w!\u0019SwB+^M_Dq\u0014\n\u001aA\u0017Z\u0005\u0018Xk\u0013\u001d\u0001\rbTNn5\u001bykFK\u000e=hTP[4\u0002T\u0019\u001bX \u001bMa@@5\u0005&\"W\u001ct\u0000Js\u0011^%f",
         "/\b\u001fkD\u001c6[O6zE;KD=\u0016wh\b\u0019a@ iZ\u001f#AN4\u000b\\:z",
         "=\u000e;\u0012fJ|\u000fiP%1a\u001d+\u0013@\u0000[\\eO{wD~D\u0012Zux_?\u0010AUD\rCm'{:NnSk\u0000Jr[\u0011Ji:]us$kJ\u000b~xYwE\u007fv`{z4OIV\\QHvvPzkiA_\u0010CP;U]e[^zC[Z\u007ft;Hb`eh^_Gh\u001a\u000ei\n~\u0011tS8Ig*aSfAfQv\u0001t1",
         "O6YEX.^7\u001c\u0005 4Z*O?A,F\u0010G9G-W(MuZ?\u0000.@\u0016\u0019m\\1 \u001aCkOqK\u001fA-\u0004L",
         "u7\\\u0003;\f4;XF-g\"3\u0007F+\u001dLk\u0006[\"\u0003*<\\\u0007\u007f\u0006Lk\u0006\u0005\u007f\u001a'*\n\u0001:\fL",
         "0F`{\nT.\u000b?u6\b|\u001bCN\u007f\u00137X;s]\"jlb4}V\u0014H{fW\u0006\u0002x|o\u007f\\\u0000I@z\u007f\ragXY{\b\u0012MIHL!.oj4n3\nUj@s\u0017*V\\GgP\u0015etb\r\b\blBBO\u0006\u0012tc5R5-|_OZ\u0001\u000fuaad1\t\u000eD\u000b\t\u0000kN=eTQ(W\u0006dUV\"\nmaW\u0010i7",
         "K*i)7-Mz+*^&Fn>&:''.*qe,K\u007fl34J",
         "j\bT\u0014{n7\\\u0011etnuS\u000f\tF:0\bPT\u0011xkQ\u0018\u0004jo9Ch",
         "AV6\u0018Y2^V=M2n\u0012E\u001a1c`lT -Tj^\n/\u0011Svp8\u001f\u0014~qb\u0007z\u001cO1r\"\u001f\r~mF\u0000>\u000e{@Q,?JSwC;~\f\u000btU;w.WNu8\u0004Iiw\u0001\u0014'.Xfy27(bRd\f\u0000\u001aQYE,!(NPP\u0017=N\rMt\b\u0003q\u000b2\u000fR \bQ2N\u0002$q\u000f3\u0003\u0004\"\u000b@3\u000eRF",
         "jr\\`y7idH?\u00109h\u007fR=|\u000b83\bk\u0010e92Qe g:oC8\u0010",
         "\u0005x4F_\u000bC?|\u001fN4YhjxveW\u0016{BjR]$%MVUA\n\u0017}SxF\u0018(\u0018[I\u0006\b\r}JxZ</\\I}w+\u0003]\rU@9\u0014\u001cK\rC/\u0014\u0015iQy\u000f\u0017f\u000eo@{;Ei^Q\u0003\u001dUode\u001e#b]Wn?\u0003CoHg*8_\t\u000bz\u000e'a6V\u00046\"BOVL*'$\u000f\tXtyTNS]:x$\u000f\b\r'y\u0014\r\u000bP5$$YW\u00076{O\\UA}F\u0019\u000e\tQ <V\u000e\u0004\u0007D=FTD]?*\u0014F4G&$TWOPt6$]KS&!\u0019\u000e\bDuF",
         "4\"M6Q%19\r*VOj;<(K\"\rp\b#M$u+\u00106SO<8\u001e1[7g \u000b/0",
         "M!\u001ch9G\u001dsY40x\u00115\t'\u001d\u0002\bu~h+\u0014%c@\u0003\u0001\u0019NYa<8C\u0004E\u001d\u0000\u0006C\u0018w}\u0001\u0019;6}[\u0019)2&K[=;$6RY192JY^a\u001e5\u0019#|\"$\u0005\u001ei~b;'\tXLa\u0019>\u0017rI\u00116BD\u007fT\u0007a:-Kn4\u001350Bw\u0019YG\u0019\"\\c7\u001aHaEX<\u0004\u000f(J5\"\u0014\r|%",
         "\u0013`RF\f\u0004\u0014vI_\u0012}O\"\u0000d\u0017\u0007Llpb\u0005;e?\u0010\u0016J0Nbpe\u0015#\u0013dFK3=ad\u001cU\u0013FAt\u0015eO\rT@Ls\u0017\u001cEM\u0010N8$ONo\u001f+\u0013\u0015cuu%1K`vU5\u0001lC]^(FH>pt0\u001cKslN'!S1k`:%LbrcwBG5U\u0014\u0019\u001f\u0016vL/JE\u0017cHU\u0005E\u001a5,",
         "w\u00045?\f\u0014%Ad*\u001az+\u0012\"$\nB\u000btG\"/\u0003\u001esJ\u0019\u0018=qzt9\tB\u0011dqw\u0018\u0019v\u0007@\u001dN44W|\u001bH!>uP\r=$\u0012\u0005w)\u001eC\u0014uQ4\n\u001a/AQ~.\u0015w`J \u0018<pWq:\u001aK\u0011gr7\u0015\u001d\u001fPu8>*rnu(;\u001dpbw w\u0001,\\~'\f\u0016~N\u000ey\u001aA7\u0005`$K\u0002.>4-I\u0018 \u000e7+\u0007@N",
         "'\u0004 \u000fl}9\u0014\"[\u0003unT\u0014fez\u001c#jf[P\u001b7\u0005\u000eY-\u0012Fa_xi\u001d\u0002\u001d\u0003]W\u001c=\u001cye\u007f$F#GM+s\u001a\u0007oha#\u001f\u0015f>]8 \u0015u~t#\u00029Xgm\u001d4\u0014dJ(\u0004*%Zs|\u001b\u0018\u0019w]Vx7+RHw{#4\u0007<-\u0018\u001b\u0012>>(\u007f\u0015?Dq(rC[",
         "N\u0011\u001fqA\u0015AX@5|\u0002\u0004\f!\u000e-\fz\u001d\u001b\u0012\u001a\u0006HC\u0014.\u001d\u001afq$+0\u001dtNA#\u0001]dk$20\u0001PI\u000515,Ge\u0004u\u001d\u001bUrE3E\u0018CrL\u0011\u0019\"cq?v'\u001b\u0017]\u001c\u0011\u0016\no{\f\u0017,>rE;%\u001f5Se\u001a\u0017\u0000<F^\u0006qC!bA8N\u001e\u0016S\u001c\u0000*\u0000\u0017\u0010R}(\u001a\u001dA\u0019Ft\u0018\u0001F \u001a%\u000e\tE]\u001d%E\u0019(\u001b\u0000sG\u0001DJF1\u0016g",
         "{/C>J[\"%XmJk#=}f\\\u0006B{\t<W\u000f84\t1\u0001k",
         "\u001b\u0007_\f\rBM[T\u0019\u001b/G\u000bJ\t\u0007Cu_\u000eQ^\u0015\"\u001dT\u000b\u0010NY\n\u0006\u0019`",
         "y\u007f#\"\u000fa\"y>wM\u0007%+lv\u0002G>v\u001c%@E.gyi^[\t~)ay7=B\fsG^\u0003I,T\u0002X~E=sB<\fW\u007f&F9\u001b|\u001dzyA\"[\u0003R^F\u0018< }q=\u0001]\u001ba\u0003?\u000b?\u0000CPX!K\u001c|AJ~G*GDe#\u007f>z}Y+6\"y?>9m'eS`~{>#?8-<9#Qe|\u007f \u0018\u0004z}<&tU<?m@",
         "z!?\u000fy/yu2\u0010d\u0014&7q1]t\u0001t?>y.#Jm-,w\u0011\u007f\u001a\u0016m(%!a\u001fQX\u0004A\u00028Kh\u000f+\u0010H*wz+:;Vs\u0000ge)}k,de.rS9_\u0016Il^\"%8\u0018*j\u0007C#\u0012tn\u0018W`\u0019Ox\u0006*9&OT\u001fA\u00060MS\u0007]60\u0016o!y-\u0015mxsk]M--\u007fi2\u0014ol3f]",
         "6A&\u000e1\nqJ>\u0007S_#\u001c,\u0001iK3\b-1\u000e\u0005]`\n\u000e\nSI\f\u0013'\u000eXImqE4[So\r\u001f:DLW4A0Kcv6\u001c4Fss\u000e!\t\u0001>h <mJ0`%:\bvHl/\u00195kBt$1nG>\t=$\u0002}0@q%8bav\f6jZpr!\u007flW4It\u00111\u0006wPOBk\u0007bT5\rk\n40",
         "0T)>r\u0006w_17\u0010S%\t-\u0006RkX\u0018\u0002\bhR@K\u0011\u001d,WiG?wTxn\u001ep\r-{[T~%NmXg&?I\u0007cX?wSud\u001e\u007f.*L7i\u001c#m\u007f[~?tN_PD\u0000,-nt@\r\rOgmZ\u0012!oL4^\f~N\u000eV\u007f2\u0013vnCwpOkTkU!4|\u0006y%\u007f\"+O2K\"shV\t\u0018xr}RsWx\u007f+6",
         "9Z9p ok\u001fhe6\u0001eL.U\u001bPk2?o\u0007ga\u0000a`;`}.SP>Mz<l56|:,IP'Mf\u0018kq$HK\u000fGp``|\u001dP1&8\u007f\u000bP8\u0004dE+SKcZ|_\u007fh\u0004km'Yx\u0002QY:gO0bR\u001bGn\u0002}[\u000e|rd>F*cL[zb\u0002rh m0\u0010\u0002j)e`_hsd<a`?1fld\u001ap1k:\u0000]:46ez\u0012:9`\u0001=X?d?{rX22[",
         "`jS8Kbc|Gg\"lbg]eN^4\"\u0000>\u0012\tv$\u00063\u001c5owVn\"",
         "\u0000D_:=\u0002YNDi=2BPU})CpV\\c&2\u0000FVj-\rKA\u0013832\u0000ABy!\tZJB9s2\u0000D_:=\u0002YNDi=2",
         "\u000b\u0004x\u000efbP\u0014w\f\u0007 \u0007\u0013xI|7 \u001ci^|ZU\u0000.J<4\bQmS\u0007e\u0007Vl\bi8V\u0015u3",
         "`g|'\u0011o6a{5\u001e\u0003<h;.\u000bo\u000e<zqR2Y8\u007fs\u0001g#w\u007f~W\u0003",
         "\u00183\u0014\f-\u000e\u001c?\u000f\u0002 6D\u007f]4\u0001gJ\u0001L\u000e\u001dP@3\u0012\u0001!W\\\u001d 1$z[\u000f\u001fT,K\u001b\u001f:1=zG+\u0018\u0010>\u007fj<4\u0011zW].#P<\u000f^8#Y\u001eSd\u0018 *ym]l\f\t\u001e\\L\u0014*\u0019\u0018fx\t\u0014.*Us(4\u000f\u0018Jz=\u000f\u0013~\tg\u0019\u0010-A\fZ*LT1\bX)\nhxP\u0018.KQ}XY-\u001ahzK\u001ch\u0017\u0004+\r^9q",
         "\u00104,r/\\Bq}g92L\";W\u0014cB\\*m\bTHntb4ST@FR1~SRy79O\u0013B\\R(~Ov~s+{baRroSUsE3)\u000bVeE:\u000bWlEFIliU1jj\u000bXDILz\rbpTrM?Q{uRl\rNr`ipk\roDvNT\u000b\u0015?t4d\t\u0016bfiT\u000f\u00113zo.@\u0011>,\u000bi\n\u0014csq&\n\u00195\u00176l\u000fDjmyl\u0002\u0012\u000e",
         "\u0001\u001d\u0001u=\u001b\u001e\u001d\n VGR\u000eJp)G\u000fp5F9Z<S+\"\ny9A@-\u0017\u001dDl?M:xGl\u0017B\u0014M,[;\"$}8_?c\u001b~\u0006n\u001c|\u001bl\u001d@@go]\u0002HNd(}\u0003mIr\n`:S!Y)o\u000f\u0018\u000e@,R\u0018p\u001b}nr/B.m\u0017\u001f3mL\u001c-@\u001cR\u0010g:\u0012\u000e\"L$kO\u001aX\u0003$f\u0019~",
         "BXU;\u000f^B\u0002Q+b\u0007\u0013\u001bV \u000e5G^\bz^b\u0002\u0000N,\u000b\u001bB\fHzb\u001fB\b\u000ev[\u001a@\u0006IG",
         "iY \n5iwXcDHbfT\u0000J2lmG[U'|4P?S!hf(",
         ">B;4\tJ=T/k`D<O5i\fvo\u000bi1`\u0018<\u000e4t\rB3\u000b,v`",
         "\u0004(52DQ]jt~K>Fovc_[=*i1\u000fCVke5JU=",
         "\u001ehpR4-L-!G\"CB~gE\n\u000f_luO?2~\u000e'l\u0011%W\u001c\u001bQ,:ci:{-\u0002~\u000b\"h('\u0018\u0017(g&\u007fjm\u0017\u0016v,{\n\u0016\u0011\u0004\u001fn\u0014.f6\"\u001a1\u0017\u0010\u0001\bVl\u000fd\"\u0002a0;\u0014w!j\u00170Q$\u001d{\u001b\u0005\u0017v\u0004UjsVp\na\u001e,wO8E0;J4/\u0017\"K\u0012tz\u001b $K6;W/K",
         "&9\\huYa2Da\u0017\f3ds_N,B\u000buV~\f$\u0007eR.\u0011avHWrSe\u0015Ji~P/\"giFQzp\u007f)zSY6R#e-t'seV\u0016P\u0018{\\Q-o\u000fiwE0&\u0011Ph/Qx7\b@J\t`\b~%|2z\u0005^x.,]5idz\u0016O\u0014\u000b\u0019(\u0004$1\u000ewuUg(5$/Tr,Ok/Y$H",
         "^^\u000fe3q\u0019U\u0017lQ$K\u0003<Slx\u0007\u0017\u0019N\b*9n-E;\u001b\u0018u\u0004s1\u000e\u0017d\r{j\u001d\u0005T\tt\u0012}&P^Qh\b<\u001e8J`\n#\u0013'S; \"\u0014\u001a^\u0018\u00015B\u0005h\u0010~V\u0015,o8\u001a\u0018c8sh+\u0005\u00177U\b\u0001<}(T\u001d?\u0006D8Q\f\u001f\u000en\"\u0014*#\u0005_\u0007o=q\u0017/Yyj8\\A\u0004()!g\u0012^)<%\u001d]^$jA",
         "z\u0010{fS\\=\u001bco1\toMh+_U\u001c$@mt'\u000e\u001d\u007f{h\f\u001a\u001e\\G\f\n:3SPV\u0014!\u0007XgU\u000b<:\u007fL\n\u0011' @y\u0001*\"\r~tL7?\u000fvW\b\u0003\u001a*hVK<\u0004\u0010*R\n,(\u0005]w\n<\f<bWH'\u001a\u0007MOL\u0000,3c{n>\u0018\u001bv\u0017J\u000e!\u0011sl]\\3a-z\n\u0015x\u000fp+I\fC\u0001cqAPz\u001f..Ol",
         "J\u0018`#Pv\r\u0013x*2#_EYno>:\u00038o~;\t\u000fX\u001fk%\u0010\u0002O+@\"\u000b'e\u0012Q?)%i4K:\u001e/Fb\\#\f\u0017x3\u0002\u0000\t\rr\u000bb}\u0015\u000e3i\t\u0019\u001a\u0012b#\\\bO3b9Iw4\u0015qj\r#KQQ#i\r5\u0003G\f\b\"\u0011\u0011e\u001fp9BPjR\r+H\u00102<Pz\u000b\t\thI?NUylK<\bi",
         "R\b\u0013}T\bR@\u000fx2\u0014]L\u0001~^&\f\u000b[!\fq\n[_{\\A\t]\u0011#2\u001eS\u000b\u0013$Y\u001bQMX\u0019PIBT\u0007`P\u0001^Qa",
         ".mj\"\bNifr+j\u001b;0_\u0013;\u0015E!e\u000f\f\u001fw\u007fj3\u000b\u0003YMZ6&\u0004Kr?>\u0017D[WZ/&\u0018ou{,#5xYzh\u000b\u0002jN;.S\u0001|N2\f\u000f;\\MAk1\u0002(ab\f\u0000\u0013PGr\n:'MyE8\t,lYd\n\u0016%ybxlU8]}FS\u0011\u001culb(\u0006Ng\u001c98T\u001cy,:>\u001aD\u0017~;!\u000e\u0018n~s=\u000b~-gznV\u000e)ey(jEj!85\u0006\u0014,ciS",
         "J\u0015\u001a\\x9\r\u001e\u0002U\u001al_H8v}u\u0003_\u0001HSY\u0017YHOsnI\u00141a]e/\u001e\r\u0014~37-\fSVDJ*/\u0017}F\u001dU6iZK-\u000b\u001eIyw+.1\u0015Bi\u001a\u001fL\u001dVGLU\u0012nFF\u001d$7`HX/\u0019:mJH*\u001b<w#y-'\u001a\u0015`F.\u000b\u0018-ak\u0011\u0014\u0012Vv9\u0003dL@!pH\n\u0011\u0011bis\u0006K_~o\n\u0006\u0003C{\t",
         ",5\u001cIDL/#\b\u0016-B.8\u0012\u0014Apy\u007fII\u0015','I\u0001\u0010L)%\u000fJ-",
         "\u0002\u001f9}K+\u0001\u0018zx9\u000b4XU\u0014X2\u001fC9\u001f\u0004`\u000e`[\u0001\u0006\u0000)G`>\\aM`c7Ha)`>%p\u0002\u0001~TxF\u00009mm.D=2\u001enyw4>GK?u#)OY\u0019a\"/p5\u000f}<0\u001ff?K7Lcc\u0018i\u001f\u001e\u0019U\u001ey2:gt|y)\u0010lDEC6MBd&\u0000d\u0011]\u0004zTb\t\u001bj'\u0005!\u0010 ",
         "\r\u0002\u001f2O\u001e\rJ\u00037)\u0002\u0002F\r1E0U\u0006\\k\u0012g\u0017[\u0002?\u0013\u0001\u000eU\tg)\u0005WH\t0P\u0005\u001fT\fV",
         "s,*\u0007:>=x\"FS%o>\r\u000f\r{*r,Jj},u$\u0015\u001c\u00019q\u0001\u0007\u0001$\u001fP\";\r#\u001bx\")b81c!'\ty{l\u0002\bcz*V*5\n+{/z\u0018\u0014\u0004\u001aQ)3/\u0019*H\n\tb\u0018\b*!0)\u0007 q<\u001d5\r\u001bx\u000bM+\u000e1w\u001a\u00132y1C\fwc r,q\u001e/:|\"@",
         "@*,\u0005j2\np4\u0002\tv\u001co]^pb\fx%\u0005hw\u0012\u0013f\u001246\u0017\u007f7Tvgq",
         "\u0014\u000e|-v*T\u001d|qv\u0014HM9{Uo\u0016<Hs[]_*jow$h\u0000jNEnf\u001eKnqpJPXPLnh\u0006+#*UH<rpR/v9Hoq+|\u0005hrg[U\\%V/kd\u001dnhU_b]NjjZU\u000f\u007fwwZo%V^IvcPiJ%w_0O\"\u0015.V\u0018(.e*T\u001bn\u0012*y\u0016\u0018.|w(U\u0001\u0015(nm\u0010]e,lnVa",
         "d1\u0014\u000b:?z0LAYf9~\u001c9\"8H\u000f\u00147\u0010q^-\b\u001biFt-))#Hj\f\t\u001d=d$\u001f7 #FrlDF\u0018fH5\u0017>bXM\u000f\b\u001dfRq/\u0015\u000b\u0016{(b1C&Ji)\u000f9\u0012L)\t\r\u0006\u0017{{8\u0010\u001b\u0017AQ\u00119%;M$.-I:qD\bEy)bu4J\u0006+>|8uF48li\u001b\u001be{uRO\u0002 >)\"K\u0000#x\u0015",
         "Ik!c+*\u001bu/8Gp\u000b%\r\u0016\u000ek@fu+,Z\u001dR,l\f.cv5>&~uF27\u000e$ww\u000e\"\u000eu\u0016Y\u0016\u0001\npes\u0007\u0010=YYQ$l\u001fK}k$\u0018\u0002o]h\u0012\u001f\u0016(b[::|p\u007fR\f\u001a>~eJ-m#MZB\u0011\u0017+yxK/9\u0015I~0\nSxx\u001cps=%)_iH<$.U4#9&h\u001e\t",
         "W\u00008:\u001a,\u0016\u0001jxYW\u000b\u0013(P7\r*\u0002o><5TG:XX=VX[m\t\u0012,XgE\u001e7_n<X\u001c=)f\u007fA'\u001b!`U94\n<\u000eHy \u000eRBb8\u001f\u0017\u0014djH&n^G\u007fn]% C5y7h\u000ep>F-\u000f-\u0001Xf\u0018((}8>:\u0016\u0010DOcfh\u0003\u0004}9\b5RGd\u0002\u001d5\fOey\ng\u001e?",
         "Q \f)FV\bbMeI9\tgXo]E\u000fa5,\u0005S\bvMjY^\u0018#5",
         "m@G\\-\u0003-_\\\rBX\u007f\u0016|&\u0013V\u0001\u0007F:$\\3YI\u0006#@\u001dky\u0003\u000eG\u000fT\u001c\u000b?\u0007\u001fqy\u001a\u000e[+SX\u0019\u000bv<\u007fY]#A.h\u0018\u001b{B8h\u00119'x\u0018kb^\u0019AlGA9(P\u0014aQ?\u0012d\t_f\r!o(\u007fG?>f=D[Y}{\u0019[ef|G4\u0000OX<X/Q X8ZiU\u001e\u0018'A8:",
         "nto)+\u000b'.d#S\u0005;:6\u000e([JK>\u0000\u001a\u0012\\i\",c%vi\u0003\u001e)+hH#*7\u0007&[\u001d\u0017)%p(nq\u0012\u0005Jq=\th;OK\"*l1sk?<\u001c\u0018*&\u001bt,)km%\u000e\u0018/+M'1\u001d\u0018y|:,\u001d\"SU\u0013\u00121.&j\u0007~0\u0012FLoN)\u000f*t?-j]vk_q>[n-1,o\u0018w\u0016bvn\rsl-vc[\u0017",
         "\u0011\u0007=\r-kH\r&^-[G\u000332l\"G\u0013$J7:R\rO",
         "%\u007ft%(&d~&gk]yldC\u00054]x\u0003D>!x$\u0014W=9u<.|%3%\u007f+L\u001d\u0019P*\"\"\u001bc,y\u0004F/-~x\u0006-i\u0005\"\u001c6q\u0006#]\u0002\u0006P4\u001bq%\fO\u0005\u0002! 1Zk\rY0\u0011p\r-g#vs41gy\u0003Q>'|\u0019-y9edz1[Tbq{1&:? 8(\u001d?\"s\"/ ladqH",
         "UA}sI=L\f$rv2[Oyt\u001a\u0000\u0007\u000e'/vk\tPe~JkSTu\u0013",
         "rUc9TV5^{06\u0003g\bV\bg\r\u0019\u0019l\u0014P\u0007+Gc(W\u001b\u0005uS-z\u001c\u0017J6%K\\\u0007oS4z\u00003Mr7\u007f-$assW\u001a6v25\u000f\u0019 v;\u0017S#\u0000uHpm\u001atYk\u0017\\\u000b\f\u007f{\u0011f?\u0011AL#U40am\u0011J=%Zqw\t \u0001EOHM\u0004)Tk3ZV;$0#\b\u0004%\u00143%F\\K\u001bgsO]%F60VfpY7sP\n!\u001fu\"6",
         ".m\r\bfe.%\u0011\r\u0000y!)\u001f\u000blKumEV\u0000~t'\u001b\ny~<;\u001elo\u007fw'B\u0007j}1l\u007f",
         "``\u0001O6}2%PZ \u0013<v\u0016f=K0\u0017tv\f,=4^l6Q46C\u00073V\u001f\u001cfF+Q7\u001fYU\fvd?yPt,f\u001e|zrIh\u0015\u000bs\u0014I\u001f\u0007\u0007F J`\u0019gI\"_e\u0000Ft\u0012_(:bH\r*3\u0000e\u000f\u0006P\"\u0011\\\b2z):Y]?t\u0010\u001cXLMh;8JW6\u007fi*:\t ( aTTqk9Z\u0007\u000ep~= H\u000e}(Y",
         "G\u0000\u000ftA`\u0015E^aW\u000e\u001b\u0016\u0018Qz_\u0015h\tkfh\u001fZWdZo\u0003teT_B\u0004fZ1WsDv\u007fTFB\u0018B]uEG5Uqt\u0001o\u0002Gf5G7\u0001Qf<ek;qeO\u0002U\u0002\u0005Iled\u0013}o|c^'`QKQm,Aqjcr%TJv\u000518pUH:u\u001cXDlAbNJ40\u00023\u0013^N\u007f\u0002>E:\t5\u0007c\u001a@F5\n5~\u0000_3X`N\u0003Y}\u0000\u000e",
         "\u000f*\u001a\u0017\b\u0016\u001a`T\u0013aE\u00016\u0003\u0017?B\u0001,\u0007k\nT\n3\rVY\u0017\u001d`j",
         "zqL\fU\u000f#{W_U?(\u007f[KAR?u>\u0002\\P>sFYDE \u0018\u0003\u000b\u0018R'bL\u000b\u0015\u0004C",
         "b-7%;9u\u007f%U?/e/29\r~'rheZ !=13# i!4U",
         "\u001cvS\"\u007f:A\"\u0016Sp:\u0003-\b?BnFvWc\u0015k@.\u0013>)k\u001a*\u0003S",
         "R\u0017\u00159qb\u0014D\u00161\u0011k\u0003X?kMSd-\u000bdITj)(<qOE;=\u001fhhc6K`_5\u00161\f\u0014R\u007fi2\u0014!q1k2)\u0003Svi\n\beWan,,\u001c-c\u007fO\u0012\u0002P^b/\u000b?qvR\u0012\"9}RK*\u0017\u001d{Rk;\u000ea\\PK8\u00110o\\^&9Z.c\u0014\rI4s2W\u0014re|5VO\u001c8-vOt",
         "hZ$BqAz\u0010#X@[*L`T~^y?v`p]kZYk\u000ezT,C\\-CE\\r\u007f;\u0007Z\fc{\u001dOG9ly\u001c[x2bB$qf'fY&S@\u0006rY2LJ\u0005{{\u000ezJ2SGypx\u0019}E\u0010\u007fe\u0005yg!]C-Cq!n\\X~\n\u0002\u0006I\u0003\\;\u007fS=\u0019&U\"\u0002~\u0000\u001dP?Qd\u0007 \u0003|F7`",
         "j:!Hr)3x`\u0004}F<ldt?+hx#\u001abz+a\u0018Ey).j`\u001ea<0\u0001",
         "w\fAv2z1PLfg\u0002.TPP2r2=\u0016.bo*GY.o9N",
         "ic>'Vj/7;toc>w\u001c^>m@f&B\tgr8)~\u000e{\\\n\u0019{#|N5|s\u0012<^\u0010\u0019b#`j28a&M}\u001e9%\u000ezo\txcVyy\tqA\nCY\n\u0002&4z-&!A\u0005kU\u00001G?_H>\u0006u\fTi\u001e'G\u0013]|%;!P@X:\u0005\u001eVh+b,wWzx!)\u001ePk)\"{p\r:j;@%\u0012;)=,tTyx[",
         "\u0006c\u000ba9k\u0000e\u001f3Aa\u0002v\u001f7=s\b`zg(1\u000ev\u0004.#c\u000e1z=.~Zt\u001e;(j\b\f",
         "x[x\"q\u0002|Wc,|:$\u00171>\"W\u0010P'>YB\u0019\nO\u001f}F.\u0002A}^\u0000\u0004Gx+CV\u000f[v\u0000BS,U|>v\u000b,\u007fM\u0016Wt\u001bY@$SC3kQ'BUqPszdS\u007f\u0005-)]P9gZ}l_\u001a^M{OG\u0006vF\u0006@|=FX<P|\u001ezV\u001d\u001d\u0005,\u0000d}sX}C}F&G|\u0000{*w\u0001>Q\u001d",
         "G\u001ary\u0000HD\ff&iFE\u0017|$\u0005t\u0012P'yP#G\b'1THB\nazi",
         "s\u00123-BX*\u0018(~Bh+\u0000\n{T\u0003'\u001f%\u007f^hwC|\u007fV\u00128Cq)2",
         "\u00050TfN-Sl_sX@Y<AcD,km\u0003>\u001ep<3\u0005qG&E3MmB@",
         "Z\u001f-\rd\u0001ZE)\u001d\tX\u000b\\.\u0016ej\\\u001f~L3=\u0005R*\u00116W\u001c\u001fs\u0010\t\u0000^\u001d#\u0015sO^\u0010uq",
         "q\ttjD\b1\u0016o;+Sc_y\u000eS\f5\u0012X!NQ\u000eKp\u000fU|33]\u000fUis\b\u007fnEN+\by\u000eHS\u007f#Y1ix\u00000T\t@l\u0005\bQ\rW\\\u0010\u0012Q\tf\f\f\u0019b\u0015Wo$\u0019P\u0000Nk\u0005\u0002B4qn \u0002o\nLd\r<k-FX\u0005\tc\u0012sV2\u001dXP\u0014[t\n(>I\n7\u0013\u00130ZP?O*.\u0017\u000f1s",
         "xic*+\u0017?b{#IBm4p!\u0015\u007f8!g\u0014,J+BxjyM3]A\u00034|\u0018xg4\tz\u007fWN\u0011\u000bF\u0018]P\u0004\t{|i@\u0002%v,ji&\bI;SM49G\u001cFp\u0012\u0004f IK?\u000fc3_N\n\u0014a'wP\u0016uv+ue>-C\u000egG\u0014.I\u0011$H[2E#hk %\u00171\u001856r^zvhg1GA\"ae+Iq!g+s'",
         "uG[7;Eu\u001d_'V\u001c$\u0004X,:.sF\u0002rkyt@\u0005&2\u0003;@\bpV",
         "hu[\u000bc\u001b(j@Z\f@z#cMcN:?atO}+s\u0002\\KnoK\fa4Kl7Fn`t<Q\u0005Qj\u00157R`\u000fWZ9h^kKN\u001fqGTC\u007f26sVvaiM]Rm\u0014jD\u0004Hb\u001a(lD\u0000Hk/^\u0003m^\u001ajFx`oI\u001b_\u0007\\K\u001c\nK{13Hmv\u0007_n\u0019.o<JnG&nG]<UV",
         "v3n\u0007z\u0004dyi\u001dK\u001e4%'C\u0012;$Ml\u001e-\u0016i8.\u0013\u0012\u0014Ds5!\f\ntK\u0011=48SQ\u0015?$&i9\u000f?\r;Tq5G\u001a? Sh':!yu\u001a,\"AIp\u0012%z9D2g\u001as\u001a}uk\u00001\u001e\"3\u001b\u001a\f\u0011Dxf\u0018\u0002'E05\u0005&GTF,~r@y6-A*A)d-~ \u0004wk0CsG`8W",
         "\u0012K\u0007c=f\u0014\u001bE`T`\u0005(^i;e\u0013\u00189;l<\u0013\u0010Ctl1Et",
         "{a\u0019\u0017\u001c\u001fn)\u0012\r{Ds$\u0012\u0012\u0017v.cHM{Z|:\u0002\u0014\u0000M.(rIDBb5NI\u001eFrX",
         "'o\u0017G=Dgp\f\u0016R\u001f596B\u0011\u001cKDJ\u0013\r\u0015#.@\u0002jAfyO\"\u0014\u0010I|\u0019A)K^RA\u0004\n&\u007fHN\u0016<\"x/K$\u0017>uJ\u0012\u0007\u00163cJ\u000e\r6#Ck.!3\u001awO\b\u00112JDG(\"4\u001b~J6Bj\u0013w)\u0002\u001e\u000b@(D\u000b2b\u0004f/1}m\u0017\"lK\u00130FaupG9D{{@D?\n#\u0015",
         "Hl,JY\bV!sDeT\u00041\u0017d\u0014\u000bGT{QZURD.k#pjY{b\u000f_n\\\u0015~.r\u0011XvD\u001e{hYuT Org8\u0006&h\u0013e\u0003p\u000ezR[-V.\u007fps\u0017P7R\u0019y4J%\rtL6S^rGQ\r\u0000^pRb;S\u0017TqFs\u0004.RGo\u001a:Z\\\u0013dqT\u0007\rP}J\u0003[X\u0012a%Q\u001aTQvJ",
         "\rQJEG\u0013\u0013P\u0012\u000f$JP\u001e[\n}o@v\u0010WBB\r\u0003RZ}@ HIhc^\u0010pmt[l7jivKr\r\u0002svbo0JI\u000eukDh\u0014nUu\u001dNfeM\u0015-Knl\u0015m \t\u001bS\u001cN\u0019N\u0017I^JF\bgScE C\u001aQms!\u000bILI\u00130}P7TN\u001cT\u0014HV\u0012\u0015X+\bI\u0014\u0005\tEU\u0018W\u001c2\u0014Z\u001fVG\\I\u000b\\O|",
         "@i]%\u0002T\u001byR'c\u0016L~]b\u0018\u0001!?]#\u001aWOb\f`\u0003l\u001em\u000baX\u0002C<Hxc",
         "k\bb4S7*\u0004fqE\\7\f;\r\u00178lV#<^3c\u00023\r\u0017?n\u0017<g\u0012$.\u000b;\r",
         "\u0005\u007f_p$\u001fW>S33pY,J*?\u001ck|\u0006pip\u0005}\u0007)g@\u0007~Z;:p",
         "0~\u0016$|/l1\r-m\u0017lmB\u0001CFb\u0013S;_qh!\r4cvt\u000f?\u0004f[s\u001d\u0000anj3\r%\u0004\u007f[o9\u0007%|^B.+$8vu<<e~.v*<l\\rL\n?\u001f;Lu~\u0013<\\}d\u00065,ZGP\u001b\u000b\u001bht[:+:ZkR/\u0010&<(O\u000b\u000f\u0018\u0003.f=\u00013b{t$\u00013\u0003lk#\u001e<x{91nf~*2'\u000278hcA",
         "\n\\:g(\u0017\u001f\u0016tcAT\tC7v\u0006D`L5t#M]\u001fvcp*\n\\:g(\u0017\u001f\u0016tcA",
         "y/W\u001el&/rL\u001f&J.)J\u001b'J/.\u0016\u000e`!*,PE]%#v_A6 !0\u0014|",
         "\u0014\u0001+&|BF@'ek-HR>|gAz\u0002~#?-ON9 }IQOzn\u0000",
         "+KI(?!l@Q!]t>\u0016Z(:m^be+\u001fIhgf\u0007g,K`_0\u0003`KV_\u0018\u0002~xV|\u001b#-~pA\u0010\u0017AiZ\u001b\b%z}tO=!oPZE `kTF\u001db +nb\u001a\u0006%\\jA\u001a\u0016\u0019jxFE43[VS}c\u0018@/\u0005M\"0\u007fcwrY&spJA\"1!b:\u001a2cs|\n\u00194-+\u0012\u0000[ `-b\u0004Y#&\u0011)G\u001db;}x\u0001_3]",
         "\u0017x\u0000\u0003\u001c\u0011J<\b\f`\u0007N!\u0006_\t\u000bw/\u0006O\rm\u0014~__\u0004\u0017[~R\t`",
         "a\u0011jr;\u001d \u001080xf=\u0002z%\u001d(\u0004B:\u0003|\t\u0007g6\u0003vV\u001ak\u000f\u0017\u001b$\u0011I3*?\u0002)A\u001fz\u000e\u0019\u0000\u0016&\u0014\u0018\u0001\u001bI\fv6_\"Th\u0000-<'m=1:\u0000bJ\t49_:|\u0007r&_)d.\u0001\f$cN-\u0005<&\u0013s.\u0007\u001b9\u001b\u001em\u0012|\r%\u0014\u001b\u0003G\u001c7\u00134*$_eO+Jz^eC205^h\u0015V",
         "c|W\u0018$K%(RK\u001dB4huaLLJyO}{Fx'@A|ZV\u0015pDQ]D*\u0015L`\u001dT\u000fp]QA`-Q^Tlw\u0001P\u001a|[e\u0016\u0011\\$Xs\u0016\u0018~xbS\u0015k\u0019F['9H~wJ_\u001fXxM~B!oJ~uc\u0001Nxa|v:R\u001e\"aR%l!\u007f\u001fj OX\u007fWv%)\u001bv\u0019z*\u0019\u0018pW\"D\u0010O$\u001et-\u0011]w]qD",
         "\u0016V\u000e\u0016\u0004)_]\u0001B\u0014\u0018DUUU\u0013bNT_-CrKKHTE&\u0013\u0003^-C|\u0011\tN\u001c\nw\u001e]^-",
         ".9\u0005EI\u001f;q\u000e_.D&|\u000e@Bv{=V\u001e.Z)b\u001eFUM{pn\u001b\u0011B7mR\u001bKF'\u0000S\u001f\u0013L/z\u001c\u001f\u001e\u001aK",
         "\u000e\u0019d=>.XEo((CR\u0015q84/`A5aky7\u0017nc!~\\\u0012l%jCX\u001b6*n(]\u0019paS,TC\u007fe8)V\u00054Xj\"^\u001d`5<~U\bvX",
         "$\u00164dQ_q^fr1\u0002e\u0002\u001fVA\u000bs`/r\r\u00174Q\u0004N{\u00152a\u0003ni$+k\u0004@\u00016\"\u0016mK_\u0003\u000f\u001emkz\u0018\nT=Y]?\u000ev\u0000AR#rJ`vkX3g?LJ!3\u0017\u0003OA\u000e)k!3\u0001,\u000eo\u00183x6\u001b\u0013c[J$-\u00134`{\t\u0016\u0016\u0019\u000b\f_tC9qC_y\u0015]",
         "\u000bR\\XB;Q]Y@@VWR\u001dY_:e\u0004X\u0004\u0007j2O\u0000Y^iMM\\PRV\u000f\u0007\\T\\,@\u0007Q\u00028",
         "_\u0019y\n0q\u0006[8F?\u001e\u0007Y\rS:b\u0017\"}\u000e\u007fs\u0002X2\u000er%f",
         "T\u0018z^'3K\u0018q\u000bLo\u0007\u000bcw71vzky\u0005x`XwU|OJXVg6ATyvS(m\u001ajHn6OL\u0019;\b\rov@hpwQszwSs[OZjE\u0003r\u0016\u0017N\r3CW\\pw\u0007E\u0017|rH\u0002rEMoU\u0002HodFk.D\u001a[R\u0007/xz}:7.2YClN.zEF\n\b!1R\u001cdUprK'7\u000fqgO]x\u000f|1+",
         ">\u0016iy\u00175<CxiKL\u007f\u0006v`S\u0017{\u0015|es6n\u0017z\u0006\u00141:GqjEwx\u0016\u0017",
         "_O-!-\u001f\\Y9~D\u0011]B#|(#\n\u0005x\"{t_]xiy\u001fZ_>\"D",
         "{p%\b\u0002ndp.]i2(c*%\u0013+h\u0014e\u0013\u0005\u0006~*\u000e9\bmD\u000b1\u0000R'Xw\r>R;j\u0017\f!*\u0015`1\u0014\u0011#\u0005V10\u00035\u0015O3<\u0001#iD4l&$:>\u0016/\u001c\u0014=t\u0014o\u00036*E&l!/4o#\u001c\u000eSgb>\nY+\u000eV\u00049+$\u0013_\u001d\u0014aV:?6n\u000f\u000bk|/U\u0004\u0015,5 8\u001a\u0005.aO",
         "f3\u0012\u00036Be%\u0006\\_Ld>\u001c^3~7{E\u0004_\u00141\u007f\u0011]%[1rG9"
      };
      m = var6;
      String[] var7 = new String[228];
      var7[5] = "java/lang/Void";
      var7[7] = "java/lang/Boolean";
      var7[10] = "java/lang/Integer";
      var7[18] = "java/lang/Float";
      var7[23] = "java/lang/Double";
      var7[39] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AnchorAura";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Explodes respawn anchors to kill players. \n\u0001Doesn't work in the nether.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "%s, %.1f";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Doesn't work in the nether!";
   }

   public static class VisibilityRule01 implements Predicate {
      private AnchorAuraModule m$$ZB2U5Oq0PCNSmfYgxygnJCN00EM3GU2HJgDibQNNvjd4WojS5JypsGYcUGtKw0p6tKo79uR26qApAjoMv3lnIqsr1thOujATL;

      public VisibilityRule01(AnchorAuraModule var1) {
         this.m$$ZB2U5Oq0PCNSmfYgxygnJCN00EM3GU2HJgDibQNNvjd4WojS5JypsGYcUGtKw0p6tKo79uR26qApAjoMv3lnIqsr1thOujATL = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$ZB2U5Oq0PCNSmfYgxygnJCN00EM3GU2HJgDibQNNvjd4WojS5JypsGYcUGtKw0p6tKo79uR26qApAjoMv3lnIqsr1thOujATL.m$$wDBWyTOxfzWNhMLkyQH40CXQ7wkMwHxmvTrz9wrdFHbIwsvoLK855SnKaaG9WZif373nX5ZtTC2wS56ywmtQoR6I6bGOnxW1o;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private AnchorAuraModule m$$2PmPJNM8Fp88zuIwsMu5FLdKR5nkVb55EQDXsM5FIUUcdy4CBm2pt1WCI6bi2ntP0ZEo5wD8snlOUiQNvLhrzhOtpj5yBGmOE;

      public VisibilityRule02(AnchorAuraModule var1) {
         this.m$$2PmPJNM8Fp88zuIwsMu5FLdKR5nkVb55EQDXsM5FIUUcdy4CBm2pt1WCI6bi2ntP0ZEo5wD8snlOUiQNvLhrzhOtpj5yBGmOE = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$2PmPJNM8Fp88zuIwsMu5FLdKR5nkVb55EQDXsM5FIUUcdy4CBm2pt1WCI6bi2ntP0ZEo5wD8snlOUiQNvLhrzhOtpj5yBGmOE.m$$wDBWyTOxfzWNhMLkyQH40CXQ7wkMwHxmvTrz9wrdFHbIwsvoLK855SnKaaG9WZif373nX5ZtTC2wS56ywmtQoR6I6bGOnxW1o;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
