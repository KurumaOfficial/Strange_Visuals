package me.mioclient;

import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class AutoFishModule extends Module {
   private MioType0042 m$$6CslPs1a3e17WXZRVHRn2OyDoC9wsHavhMNOvJobfP8JQyCujtnJb3F0ld2pYwW6wOI0LqZxHwrwQJgcQU6aHc3Qoc2UWPhYx;
   private MioType0042 m$$9awwZOQ1Yf1D0PUSN7qNleQNH4BxA3EGh7zsBStAAUqccR1V80nEzHVWZ0Li20CMfOePTND49aYDnMMHPU4S698ILMvqv253q;
   private final MioType0557 m$$JpBlTmqaWR08Pn1IF9Hs6IIogoxCWLVi4KimTSckbOAArqLyFTaf46PK7noxcRjb3DYiHzw2BQ32m400VVSPI7bKUOyHPE3vs;
   private boolean m$$5NkTO2RG9KZkWuYPf4PXquRKeZCCqcUUvPIr165Un1JrMPQRgAC6lpbQiAQ7WF4PysElflsAdnn3hXbY9mkX69P87gRB19QXN;
   private static int protectionSeed = 1926599874;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoFishModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      AutoFishModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$JpBlTmqaWR08Pn1IF9Hs6IIogoxCWLVi4KimTSckbOAArqLyFTaf46PK7noxcRjb3DYiHzw2BQ32m400VVSPI7bKUOyHPE3vs = new MioType0557();
   }

   @Override
   public void onEnable() {
      int var2 = -1036018400;
      MioType0557 var1 = this.m$$JpBlTmqaWR08Pn1IF9Hs6IIogoxCWLVi4KimTSckbOAArqLyFTaf46PK7noxcRjb3DYiHzw2BQ32m400VVSPI7bKUOyHPE3vs;
      var1.reset(var2);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlaySoundS2CPacket var2) {
         PlaySoundS2CPacket var5 = var2;
         RegistryEntry var10000 = var5.getSound();
         Predicate<RegistryKey> lambdaLocal7 = this::m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs;
         RegistryEntry var6 = var10000;
         if (var6.matches(lambdaLocal7)
            && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.fishHook != null) {
            PlaySoundS2CPacket var8 = var2;
            double var10002 = var8.getX();
            PlaySoundS2CPacket var9 = var2;
            double var10003 = var9.getY();
            PlaySoundS2CPacket var10 = var2;
            Vec3d var16 = new Vec3d(var10002, var10003, var10.getZ());
            FishingBobberEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.fishHook;
            Vec3d var13 = ((Entity)var11).getEntityPos();
            Vec3d var12 = var16;
            double var17 = var12.distanceTo(var13);
            long var14 = 4607182418800017408L;
            if (var17 <= 1.0) {
               this.m$$5NkTO2RG9KZkWuYPf4PXquRKeZCCqcUUvPIr165Un1JrMPQRgAC6lpbQiAQ7WF4PysElflsAdnn3hXbY9mkX69P87gRB19QXN = true;
            }
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1257 var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var10000 = ((LivingEntity)var3).getOffHandStack();
      Item var5 = Items.FISHING_ROD;
      ItemStack var4 = var10000;
      Hand var2 = var4.isOf(var5) ? Hand.OFF_HAND : Hand.MAIN_HAND;
      Item var7 = Items.FISHING_ROD;
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((LivingEntity)var6).isHolding(var7)) {
         if (this.m$$5NkTO2RG9KZkWuYPf4PXquRKeZCCqcUUvPIr165Un1JrMPQRgAC6lpbQiAQ7WF4PysElflsAdnn3hXbY9mkX69P87gRB19QXN) {
            int var10 = 1859750171;
            Hand var9 = var2;
            AutoFishModule var8 = this;
            var8.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var9, var10);
         }

         MioType0042 var11 = this.m$$6CslPs1a3e17WXZRVHRn2OyDoC9wsHavhMNOvJobfP8JQyCujtnJb3F0ld2pYwW6wOI0LqZxHwrwQJgcQU6aHc3Qoc2UWPhYx;
         Boolean var12 = (Boolean)var11.getValue();
         if (var12) {
            int var14 = -741512664;
            AutoFishModule var13 = this;
            if (var13.m$$eoDYcoFiR8R4Dzb081PfTyeJ3k6nERmWNWaJ0Ttxa31rmKHyd0qkh8zPDRBSzIrWZKiZUji6IxQBFcjfpPIAO2I5XnO2M57YB(var14)) {
               return;
            }
         }

         long var15 = 4607182418800017408L;
         TimeUnit var20 = TimeUnit.MINUTES;
         double var18 = 1.0;
         MioType0557 var17 = this.m$$JpBlTmqaWR08Pn1IF9Hs6IIogoxCWLVi4KimTSckbOAArqLyFTaf46PK7noxcRjb3DYiHzw2BQ32m400VVSPI7bKUOyHPE3vs;
         if (!var17.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18, var20)) {
            if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.fishHook != null) {
               return;
            }

            MioType0557 var34 = this.m$$JpBlTmqaWR08Pn1IF9Hs6IIogoxCWLVi4KimTSckbOAArqLyFTaf46PK7noxcRjb3DYiHzw2BQ32m400VVSPI7bKUOyHPE3vs;
            MioType0042 var21 = this.m$$9awwZOQ1Yf1D0PUSN7qNleQNH4BxA3EGh7zsBStAAUqccR1V80nEzHVWZ0Li20CMfOePTND49aYDnMMHPU4S698ILMvqv253q;
            Float var22 = (Float)var21.getValue();
            double var10001 = var22.floatValue();
            TimeUnit var26 = TimeUnit.SECONDS;
            double var24 = var10001;
            MioType0557 var23 = var34;
            if (!var23.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var26)) {
               return;
            }
         }

         Hand var29 = var2;
         ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ClientPlayerInteractionManager var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
         var27.interactItem((PlayerEntity)var28, var29);
         Hand var31 = var2;
         ClientPlayerEntity var30 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var30.swingHand(var31);
         int var33 = -1036018400;
         MioType0557 var32 = this.m$$JpBlTmqaWR08Pn1IF9Hs6IIogoxCWLVi4KimTSckbOAArqLyFTaf46PK7noxcRjb3DYiHzw2BQ32m400VVSPI7bKUOyHPE3vs;
         var32.reset(var33);
      }
   }

   private void m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(Hand var1, int var2) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.fishHook == null) {
         Hand var5 = var1;
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ClientPlayerInteractionManager var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
         var3.interactItem((PlayerEntity)var4, var5);
         Hand var7 = var1;
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var6.swingHand(var7);
         int var9 = ((-567048358 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var2) & 0xFF);
         MioType0557 var8 = this.m$$JpBlTmqaWR08Pn1IF9Hs6IIogoxCWLVi4KimTSckbOAArqLyFTaf46PK7noxcRjb3DYiHzw2BQ32m400VVSPI7bKUOyHPE3vs;
         var8.reset(var9);
      }

      this.m$$5NkTO2RG9KZkWuYPf4PXquRKeZCCqcUUvPIr165Un1JrMPQRgAC6lpbQiAQ7WF4PysElflsAdnn3hXbY9mkX69P87gRB19QXN = false;
   }

   private boolean m$$eoDYcoFiR8R4Dzb081PfTyeJ3k6nERmWNWaJ0Ttxa31rmKHyd0qkh8zPDRBSzIrWZKiZUji6IxQBFcjfpPIAO2I5XnO2M57YB(int var1) {
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var2 = ((Entity)var7).getRotationVector();
      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var3 = ((Entity)var8).getEyePos();
      long var9 = 4620693217682128896L;
      double var12 = 8.0;
      Vec3d var11 = var2;
      Vec3d var15 = var11.multiply(var12);
      Vec3d var14 = var3;
      MioType0462.MioType0463 var10000 = new MioType0462.MioType0463(var3, var14.add(var15));
      MioContract1705 var17 = (var0, var1x) -> {
         Block var3x = Blocks.WATER;
         BlockState var2x = var1x;
         return ((AbstractBlockState)var2x).isOf(var3x) ? MioEnum0359.SOLID : MioEnum0359.NONE;
      };
      MioType0462.MioType0463 var16 = var10000;
      MioType0462.MioType0463 var18 = var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17);
      MioType0462 var4 = var18.m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR();
      MioType0462 var19 = var4;
      if (MioType0744.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19) instanceof BlockHitResult var6
         )
       {
         BlockHitResult var20 = var6;
         if (var20.getType() == Type.MISS) {
            return true;
         }

         ClientWorld var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockHitResult var21 = var6;
         BlockPos var23 = var21.getBlockPos();
         ClientWorld var22 = var26;
         BlockState var27 = ((World)var22).getBlockState(var23);
         Block var25 = Blocks.WATER;
         BlockState var24 = var27;
         return !((AbstractBlockState)var24).isOf(var25);
      } else {
         return true;
      }
   }

   private boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(RegistryKey var1) {
      RegistryKey var2 = var1;
      Identifier var3 = var2.getValue();
      String var10000 = var3.toString();
      String var5 = recoveredText$2();
      String var4 = var10000;
      return var4.equalsIgnoreCase(var5);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "^&6\u00e8\u00be\u000b0",
         "\u00ed\\\u0013\u00aa\u00a2\u00ee:\u0087~`P\u001f\u00b7)x\u0018\u00db3\u00f9\u00bf\u0013\u0083iS\u00d1\u0083\u00e1<\u00dc\u00cc\u00c7~\u00b7T\u0087\u0095b\u0097",
         "|\u00c0\u0092\u00ac\u00ee~ \u00e3"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         -447582017599682137L,
         -8892782077127610191L,
         2990077959658764436L,
         7166846843657144328L,
         523382757306490502L,
         -8290671742207559273L,
         -5819670127770844501L,
         -1679162532445067189L,
         3355867265367320323L,
         -5518715272860700385L,
         -8554093440831782784L,
         -231058942418813626L,
         -2353452454433014223L,
         7637283735918282784L,
         1084525170828073516L,
         56610544659795490L,
         7425976870193134919L,
         9072882870101191514L,
         6630298002075992911L,
         3520024544528437287L,
         7094624267659217782L,
         8229353030041261408L,
         379796229106770767L,
         -8476080133529609673L,
         5615778849056105506L
      };
      g = var2;
      Integer[] var3 = new Integer[25];
      h = var3;
      long[] var4 = new long[]{
         6099573180036389893L, 9195711092001856274L, 4293918794552181009L, 4888652915805846184L, 9207653197366062747L, 1828904362515405880L
      };
      i = var4;
      Long[] var5 = new Long[6];
      j = var5;
      Object[] var6 = new Object[]{
         "\u0006\u001c7q3[\b\u0015py4@E\u0014=8#\u0002.\u0013!H\u000bv&\u0015\\)\u0018g\t\u0018^t\tM\b:vf>~Z\bOk\u001fD\u001cANE6N\n;z}\u0000g\u0011 sJ=[\u0003JHZh\u0007\u0012-vNjn1IPT3{*<*)>p&3rv\u001e\u0001&)i^\rQ\u0005\u0018q)\"L:OWfo",
         int.class,
         boolean.class,
         "Rhv\u0018t=RhaDx2H#aZx'OR5\u0002/",
         "\f\u001a\u0017a04\f\u001a\u0000=<;\u0016Q\u0000#<.\u0011 Rxdo",
         "x?%\f\b|s04Cd\u007f}26\fH",
         "\u0016lXjt,\u0016lO6x#\f'O(x6\u000bV\u001dv/}",
         void.class,
         "\u0001.\u001e\u00158,\n!\u000fZP,\u0004.\u001c",
         float.class,
         "Uk\u001fV\f;Uk\b\n\u00004O \b\u0014\u0000!HQ]KW",
         "-k>/&\u001e-k)s*\u00117 )m*\u00040Q{7~@",
         "!:K\u0004\u0006\t!:\\X\n\u0006;q\\F\n\u0013<\u0000\u000e\u0018]Y",
         "'2m F\f'2z|J\u0003=yzbJ\u0016:\b(9\u0012\\",
         "ID\u0000,\fPGMG$\u000bK\nL\ne/gif|\u00051rEhJ\u0016QHRu[\u001b?L\u0010pK\u0016]npFd6.JFQYp=IGRY\u0018W|L\u0013h\u0007\u0013~BYi\u0000\u0016YeV\u0018w'}}hZ3V\u0007Pkw(\u0004vot{\u0005'p`xo/0UnEY\u0014S|`\u0013\u001c1+",
         double.class,
         "Bf60\u0015#\\n,\u007fX9Fd5#I3Fsn\u0005R;MR.8O",
         "\r>}\b}\u0001\u00061lG\u0017\u0002\u0012=g\f",
         long.class,
         "?[\u0016\u001ea\u001a1RQ\u0016f\u0001|S\u001cW8\"\u001cdL);\u0014\u0017T\u0001\u0004;L`\fP\u0018D\u000f8Nl=^\u001aa{p4@\u0005 YK={\u001c+st\u0010a8\bNS\u0006R\u001bjV\b\u0000<\u001d\u0016R\n\"i &j~GI\u001e\u001d]\\\u0003NG\bm`6P%\u001bf\u00015A>\u001d\u0006\u000e\u0014y\r?Q_:l",
         "dB\u0016;r)oM\u0007t\u0013'dF\u0003.",
         "\u001b`\u0012w-/\u001b`\u0005+! \u0001+\u00055!5\u0006ZToxv",
         "Jmydy4Jmn8u;P&n&u.WW?x e",
         "2M\u001b,\u001a\u00102M\fp\u0016\u001f(\u0006\fn\u0016\n/w]6D",
         "s\r~`Xk}\u00049h_p0\u0005t)vFkX$OUUq+\u0011eWiW/&F[iF\u001aa{Ct+[(IDO).\u0014ac\\y\u001f<ZIeP\u0012\u0001DFiq\u001b\u0014oGn[)\u001c|kiP<!JAolY'NE1v\u00198K\tcV.\u0005KSiS,\u0016tz`q$\u001f^^ sLtYy]}2ecejw\u0000;lYmk.\t\\\\@l<69Tq,,\u0013\\E@p\u00181}FE]\u000f\u001d|\u0002mj\u001d\n=D5i\u000b\n4fiS+\tG\u0001Wj_%dff{'\u0003t`\\O:=CRoD\u001b\u001db`pM\u000e&~\u00063P*9@",
         "\u0006Rv\u00050u\b[1\r7nEZ|L\u001eX\u001e\u0007,*=K\u0004t\u0019\u0000?w\"p.#3w3Ei\u001e+j^\u0004 ,,Q\\q\u001c\u0004\u000bB\f@4?!{%M\t!.w\u0004D\u001c\n/p.v\u0014\u0019\u0003w%c)/)q\u0019\u0006/+-/\u0003F0.a}#q\r.;w&s\u001e\u0011\u0012~\u0004{\u0017;6",
         ":\u0017 4\u0013\u00064\u001eg<\u0014\u001dy\u001f*}+Y\r\u001e`\fC,\u0003FL\u0000\"\u001e\u0014\u0007^\u00000:2!~1+P=\u0010V0\t\u001c;\u0015\\:9\u000eg\u0019x M>\u0016\u0011`h<_54F\u001f\u0016\f\u001a<w\u001e\u001d\u0011\u0002\u0011d\u0018\t;\u001d\u0004T\u0018\u0019\u00014\"d\u000b\u0012\u00046\u000bf(3>\u0006%t/4\u001an;V\n5",
         ">U\u001d;\"$>U\ng.+$\u001e\ny.>#oZ,yx",
         "sw\b\nj\u0010sw\u001fVf\u001fi<\u001fHf\nnMN\u0017>]~~\u001dWt&/&L",
         " &JA[> &]\u001dW1:m]\u0003W$=\u001c\b\\\u000e",
         "jE*T(\tjE=\b$\u0006p\u000e=\u0016$\u0013w\u007flIvX",
         "\u0011!WTa\u0012\u001f(\u0010\\f\tR)]\u001dp70\u000f#Pq\u001b\rv1K?0D\u0010)aC\u0017\u0004\u0003\u001cifM:-\u0000zI0812In6\u00185#\r{\f+\f4cy2\b&\u0003R^\t\u000b2!kDM2q=OO\u0014\u001e\u0006\u0013XF\u0007\u0013&3qq9\t\u0007\rPO\u000b7\r\u001al[\u001e\u0016\u0013\u0000{|",
         "\u0016EG|e\u001b\u0016EP i\u0014\f\u000eP>i\u0001\u000b\u007f\u0006a:C",
         "(.^xg\u0006(.I$k\t2eI:k\u001c5\u0014\u0018o<_",
         "iMG jHbBVo\u0017PqE_&",
         " \u001b+9=o \u001b<e1`:P<{1u=!n\"c0",
         "H\\'\u0001E\u0004H\\0]I\u000bR\u00170CI\u001eUfa\u0018\u001eZ",
         "DwX*[cJ~\u001f\"\\x\u0007\u007fRcAc~s\u0001\"Q4\u0018z\u0000\u0010d;GB\"3GMk\"\u0012>E@\u0011`\u00051^i@ZG7[?eP!%{b\u0018+\u0010t\u0003F@a&\u0006e`zk,4B^Gp; _mp#E\u007fj;\u001f\\0vj=pc#\u000bH~A_\u00033GX\u001dpD!\n",
         "\nqTw\bz\nqC+\u0004u\u0010:C5\u0004`\u0017K\u0012l\\%",
         "X\u0017\u0015)p\u001cX\u0017\u0002u|\u0013B\\\u0002k|\u0006E-W?%E",
         ")q#Uy!7y9\u001a1!-s!]8:m@'Q3= q!Q",
         "z~)s\u0011ltwn{\u0016w9v#:=@`^br35XvB-\u0014Dx\u007fVx6;!\\cu\u0001Re,pjMmuhoH1FY}aY:LU,rt:LO_`t\u0019PdzSY9TRln&5JFyl_24%|oHNZcKMr\u001fe#N0S4fC\"BS9",
         "KK`\u001d mH\u000b\u007f\u0019Y0KJf\u001c5\u0002\u001c\t6FcUHN:\u0000`/YSk\u000bYl[M?G>-YQ\u007f{",
         "h\u0014\f]~M*Q\u001a\u001e\fR?T\u0006\u0005``h\u0014[[<7i\u0012\u0006\t0\u000f;Q\u0000\u000f\f\u000e/S_^kO-O\u001fb",
         "s\rN`\u0005x|T\\\u0010\u001e1o\u0006BI\n\\&Q}.Bf,y\\t5&\u001ePd\\Gy3N\u0013|\u001cBySd\u007f\u0005$.iAa\u0015A2K@B\u0015^\u0004\bx]\u0018|9h@,\u0001t\u0002]N|EA1\u000epq\u0007c\u0004LMM%c)Q\u001d_#-.o\u007fj*B!kZK\u001aSsT\",\u0001pyP_(J-'7\u001b(\u001acx\\F|@&C\u000bSo\u0011xyGK-\u0018\u001d",
         "(kX\"hD=g\u001bm\u0002A=}\u0003;nsi8Sm:$9e\u000fe<_k?_ \u0002",
         "{\u0005\u000fM\u000fie\u001e\u0003\u00047<u\u001a\u000eZ[\u000e(]T\u00057:g\\VT\u00068$\u001b\b=Z$~\u0000\u0017\u0005Yda\u0004n",
         "\u0012\u001bpY7\u0012\u0017\u0013rZ\fB\f^#\u0006wn\u001aE-\u0018ad\u001cX'bk\u0017O\u0018q_n\u001fM\u001bJ[qTL\u001f-\u001asH\f#",
         "\"1[5m\u0002\"4\u001d?\u0016i\u001d&v\u001cwP6=\u001a\u0017+\u0002'\u001ex\t)b\u00009C6s\u0003d\u001e@?g\u0003\u0000\u001e\u001d-_`(\u0000wpib\u0010\u0013N&k_\u001b`MqXV\u00179h7ZA\u00001z\u0011N@\u0006\u000e\u0016\u0007R^\u0019aE7dUe\u001d@\u0010F}7gv\u0016VP\u0013\u0019WtVK9\u0012gMz\u0000&9\u001e2n\u0003\"b't.Z'eL)z\u0000b^",
         "\u0004]Zk\t)\u0005\u001a_a5=V\u0018GjY\u000f\u0001U\u001e<5gE]\u001ewN7A\u0006Z\r\t\"V^@p\ri\u000b\u0000'=T>\u0000Y\u001ed\t9Kd",
         "\u000f6Z=\u0019L\u0010rU+|\u0014Z#j#\"J\u001foKfEL\u0019hC930\flf+.\u0015*ME\u0017\"\u0012.eE\u0005M\t\u0004~F\u000b&HNqe$LK\u001fKM\u0019%\u001aN2\u001d4;5/LN\u001f\u0000(\u001fUm%M)=7F\u001c\u00066\u0015l[1\u001a<.ela\u0004?\u0004j}?\u001dH\u0004^k[\u0005\u0016\u0011a\u0019\"GH\u0004a'",
         "ZAIx}Q\u0018\u0004_;\u000fN\r\u0001C c|[F\u001ex6+\u000f\u0018F oH\r\u0003\u001ax\u000f",
         "4B^^2-b\u0012[@To0\u0002OMT,e\u0018\\\n?q1B\u00191hd\"\u0013G\u000b$|`\u001a\"",
         "\u0016\u001d\u000eQ8k\u0003\u0011M\u001eRn\u0003\u000bUH>\\WN\u0005\u001fc\u000b\u0007\u0013Y\u0016lpUI\tSR",
         "\u0001G\u0014\u0003\u0002 \u001aX\u0012\u000e`y\u0016^LU\fKG\u001a\u0016\b\\\u001c\u0000\u0019\u001cX\u001d#FM\\\n`%\u0006Y\u0015\u000e\u0007d\u0004EU2",
         "!=B\u0011\u001fycxTRmfv}HI\u0001T&>\u0012\u0016ml~dON\u000ene8\u0017.",
         "&.\u0011x|(%mV9\u001c3'JV;})/\u0011My&t{,Hq$w@",
         "j\u0015\u0007|\u000f\u0004oE\u0018p5\u0019k\u0004#vQ\u000bkx\u0010~IF8\u0001\u0006bG\u0011\u0006",
         "\u0014M\u0005E2c\u000f^\u0001S\u0003aX\b#uRo&\u0019\u0019iee\u0014G\u0016Uby:u&PO~(JCX~>8o&IOb\fM\u0007JJO\u001ba\u0006\u000ebx\tvGH:{\u001fvNjfA?u=\rXxKY\u001ejii3\u007f\u000elS].A9^`V\u000fa\u0018l\u007f_\u001aZ\u0004\n<B>E:5gf\u001d\u0015\u0010\u000bj{\u0015Z\u007fUj~\u0004\u0015\u0018Nyz\u0012$",
         "|L>A\t0i@}\u000ec5iZeX\u000f\u0007=\u001f5\u000e_P~C=\u000e\u0001le\\;\u0003c",
         "m\t-PQ\u001dxEv\u001ci\u0002g\b,F\u000505Ou\u0011Xge\u0011)F\t\u0004g\nu\u001ei",
         "U\u0013F\u0016\f\u0004ZJTf\u0017MIDM*#\n\u0002gK<B;YeX\fJQ\\qD:\u0003\f'\u0012IX\u0014,?Lu -\b'\u0011v\u001a\u0002\b^\u0010P\u00031!\u0014E\u0012\u001f\u0011\u0001U[r*(+>[k\u001c-3&Hx;\u0010\u0000[hZ?8/\u000eKD\u001e* ,n\u0010'O1\u0003n\u0010#O^4c*_J\u0000\u001b\u0012A\u0002\u001eZ^)\u0013\u001b\tXYNR\u0019\u0015\u0018e",
         "v5##MTt.\u007f{-Rt,&#A` h|~-X|5!$NZgiyDDSuix?\u0016\t%,F",
         ".:G\u001b\"\u0014,!\u001bCB\u0012,#B\u001b. xg\u001bMB\u0018$:E\u001c!\u001a?f\u001d|-\u0012$8B\u001f/\tx`\"",
         "\\\u0013PX)\u001a\u0002\u000e\f\u0012YH\u0000\fY\u000e0D9\u0002Y\u001e4\"^\u0016FZeE\u001f\u0014Z\u001aY",
         "1d\tU\u0005\u0000*w\rC4\u0002}!3Wl'0q\u000flM\u0004\u001eM\u0002Ek\u00041m\u0017A\u000f\tjF9\u0019n?\u00115?d\u000e\u00030l\u0013e{=\u0018mBJW^mh.IT\u001f8cNxF5hC\u000bZQ(5K=\u001dD\u0001;L1DJ!\u00143\u001e][X!W\n\u007fN\u00063=(gk*8|)%T\u001bju\u001f\u0019\r\u0017jbs",
         "\u001a\u0013eiJ\u0019\u0017Ifw2\u0012WUU[c\u001c)DoGT\u0016\u001b\u001a`{S\n5(P~~\r'\u00175vOM72Pg~\u0011\u0003\u0010qd{<\u0014<p S\u000b\u0006+1f\u000b\b\u0010+8DW20(K#i\u000bD\u0004hDX\u001a<\"xBb.!\u001cOpQ%\u0000<nBN,\u0015\u0007r$\r11\u0018L\u001bR\u000b@\u0001e'\u000b\u0007@\u0016\ty\t\u0016\u001d\u001bxfM\t\u000by",
         "6\u0011}}\u000fM#\u001d>2eH#\u0007&d\tzwBv2^-'\u001f*:[VuEz\u007fe",
         ":\u0016|b\fx=\bpaggc\u0013er9`c\ta\u000eYkf\u00121>\u000388\t\f",
         "\u0012?K:\f&\r{T,n2\u001dxJ;\u0002\u0000I;\u0015lUW\u0012dU:\n*\u001coT!n",
         "%B ,Cv!\rs)1(-\u000eyr]\u001azC *\u000eM&M\",Q*%\u000eem1",
         "\u0004]6J\u000f0YT!Cr2X\u0019<C\u001e\u0000\u000e\\a\u001bNW\u000e_<ONo\\\u001c:IrnH\u001ee\u0018\u0015/J\u0002%$",
         "\u001afPjJ;\u0018}\f2*=\u0018\u007fUjF\u000fL;\u000f4*1\u0011o\f3QcK?I\rE=\u0010dUnG&L<5",
         "#YCF/qu\tFXI,fNci\u0018\"\u0018_Yu/(*\u0001VI(4\u00043fL\u00053\u0016\f\u0003D4s\u0006)fU\u0005/2\u000bGV\u0000\u0002%'F\u0012(570\u0007Tp6!0\u000ev,\f\u00013}\u0011\u00125u\u001f^v#$\r9Np\u0019\u0010\u0010\u0007yB*\u001b1'Xp5\u0012$\u001cD\u0016v\u000f\u0000\u0003z) -&[\u0001Rrwv\u001e?C&xw\u0006@H,$'b\u0006T2pv\u0005GV.0J",
         "oRS</!oW\u00156T~oXr9\u000b^i\u0001w\u000e\bAWTH\t:DE@A=\bTHaN\u0018&A}zu\u001c\u0017@-rJu8{YWV\u001a6x+Z\u0014\u0005\u000bG,z\u0010\u000e\t{p\u0005D\u0002:HOQ\u0013\u001cic^CQ6m$ZVk\t0Wn@p68rUfa\t.boY]D9yh\r\u0011=/efZ/x%g~X\u00154=%w=",
         "Aw\u0011\u0017do\u00032\u0007T\u0016p\u00167\u001bOzBErC\u0014\u0016)\u0001&AOk-J{\u001f(*d\u0004!\u001e\u0012f|F({",
         ":oE\u001amO5%E\u0019\u0003\u00147{M+b\f+AE-d\r:yOaoK/z\u001b\u001e{H+!\"\bg\u001ci#YZ=L,\u001d",
         "$1X\u001e$(ftN]V7sqRF:\u0005 5\r\u0010Vc&g\\\\1>/pU!",
         "\u0001f\u0016\u0000\u0014F\u001e\"\t\u0016vR\u000e!\u0017\u0001\u001a`ZbHYI7\u0000\"M^\u001f\u0006\u0002a\n\u0000v"
      };
      m = var6;
      String[] var7 = new String[79];
      var7[1] = "java/lang/Integer";
      var7[2] = "java/lang/Boolean";
      var7[7] = "java/lang/Void";
      var7[9] = "java/lang/Float";
      var7[15] = "java/lang/Double";
      var7[18] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoFish";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Fishes.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "minecraft:entity.fishing_bobber.splash";
   }
}
