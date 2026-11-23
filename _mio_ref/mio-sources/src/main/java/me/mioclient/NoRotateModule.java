package me.mioclient;

import java.util.Set;
import me.mioclient.mixin.MioContract1877;
import me.mioclient.mixin.MioContract1924;
import net.minecraft.block.BlockState;
import net.minecraft.block.FallingBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPosition;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class NoRotateModule extends Module {
   private MioType0042 m$$pva3eMcZ5REg6NQv7rN0sFpskZfiFEJySEscEyy3Pi0yTjs0qFHuxDGXuUFJtswq3hDQbasmwahKGUXm8787cV843xUF8rt72;
   private float m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
   private float m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
   private boolean m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g;
   private static int protectionSeed = -276229351;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public NoRotateModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      NoRotateModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket var2
         && this.m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g) {
         MioContract1924 var11 = (MioContract1924)var2;
         var11.setYaw(this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q);
         var11.setPitch(this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB);
         this.m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g = false;
      }

      MioType0042 var5 = this.m$$pva3eMcZ5REg6NQv7rN0sFpskZfiFEJySEscEyy3Pi0yTjs0qFHuxDGXuUFJtswq3hDQbasmwahKGUXm8787cV843xUF8rt72;
      if (var5.getValue() == NoRotateModule.MioEnum0233.CANCEL) {
         int var6 = -1661869041;
         if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var6)) {
            MioType1552.MioType1555 var7 = var1;
            if (var7.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket) {
               int var9 = 1340007899;
               NoRotateModule var8 = this;
               if (!var8.m$$xQoPs7DtQm6gocWhFx4MGic708ouhMZceYDS2yWkZrbVVF3qNIXm39kJeGMUX09FIMk1dVpPcKthRrIlxsz1IVooJaPn0YAa7(var9)) {
                  return;
               }

               MioType1552.MioType1555 var10 = var1;
               var10.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
               return;
            }
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var7 = var1;
      if (var7.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket var2
         )
       {
         NoRotateModule var8 = this;
         if (!var8.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()
            && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age > 20) {
            MinecraftClient var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            if (var9.isInSingleplayer()) {
               return;
            }

            ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            EntityPosition var30 = EntityPosition.fromEntity((Entity)var10);
            PlayerPositionLookS2CPacket var11 = var2;
            EntityPosition var10001 = var11.change();
            PlayerPositionLookS2CPacket var12 = var2;
            Set var15 = var12.relatives();
            EntityPosition var14 = var10001;
            EntityPosition var13 = var30;
            EntityPosition var4 = EntityPosition.apply(var13, var14, var15);
            ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var5 = ((Entity)var16).getYaw();
            ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var6 = ((Entity)var17).getPitch();
            PlayerPositionLookS2CPacket var18 = var2;
            Set var10000 = var18.relatives();
            PositionFlag var20 = PositionFlag.Y_ROT;
            Set var19 = var10000;
            if (var19.contains(var20)) {
               var5 = 0.0F;
            }

            PlayerPositionLookS2CPacket var21 = var2;
            var10000 = var21.relatives();
            PositionFlag var23 = PositionFlag.X_ROT;
            Set var22 = var10000;
            if (var22.contains(var23)) {
               var6 = 0.0F;
            }

            PlayerPositionLookS2CPacket var24 = var2;
            ((MioContract1877)(java.lang.Object)(var24.change())).mio$setYaw(var5);
            PlayerPositionLookS2CPacket var25 = var2;
            ((MioContract1877)(java.lang.Object)(var25.change())).mio$setPitch(var6);
            MioType0042 var26 = this.m$$pva3eMcZ5REg6NQv7rN0sFpskZfiFEJySEscEyy3Pi0yTjs0qFHuxDGXuUFJtswq3hDQbasmwahKGUXm8787cV843xUF8rt72;
            if (var26.getValue() != NoRotateModule.MioEnum0233.SPOOF) {
               int var27 = -1555323580;
               if (!MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var27)) {
                  return;
               }
            }

            EntityPosition var28 = var4;
            this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q = var28.yaw();
            EntityPosition var29 = var4;
            this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = var29.pitch();
            this.m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g = true;
         }
      }
   }

   private boolean m$$xQoPs7DtQm6gocWhFx4MGic708ouhMZceYDS2yWkZrbVVF3qNIXm39kJeGMUX09FIMk1dVpPcKthRrIlxsz1IVooJaPn0YAa7(int var1) {
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!var5.isHoldingOntoLadder()) {
         int var7 = (-1089031401 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((PlayerEntity)var6, var7)) {
            ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            BlockPos var10 = ((Entity)var8).getBlockPos();
            ClientWorld var9 = var10000;
            BlockState var2 = ((World)var9).getBlockState(var10);
            BlockState var11 = var2;
            if (((AbstractBlockState)var11).getBlock() instanceof FallingBlock) {
               return false;
            }

            BlockPos var14 = BlockPos.ORIGIN;
            ClientWorld var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var12 = var2;
            VoxelShape var3 = ((AbstractBlockState)var12).getCollisionShape((BlockView)var13, var14);
            VoxelShape var15 = var3;
            if (!var15.isEmpty()) {
               ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var33 = ((Entity)var16).getY();
               ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var18 = ((Entity)var17).getY();
               double var34 = var33 - Math.floor(var18);
               VoxelShape var20 = var3;
               if (!(var34 >= var20.getBoundingBox().maxY)) {
                  VoxelShape var21 = var3;
                  Box var35 = var21.getBoundingBox();
                  ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  BlockPos var24 = ((Entity)var22).getBlockPos();
                  Box var23 = var35;
                  Box var4 = var23.offset(var24);
                  ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Box var10001 = ((Entity)var25).getBoundingBox();
                  long var26 = -4636005456415188582L;
                  double var29 = -0.05;
                  Box var28 = var10001;
                  Box var32 = var28.expand(var29);
                  Box var31 = var4;
                  return var31.intersects(var32);
               }
            }

            return false;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00b3\u00a7\u00a3\u0019\u0018\u00c0\u008d0",
         "Z\u00d3\u000eT\u0007\u00e9Z\u00fc\"\u00d3\u00db?\u00c0\u00acPv\u0084\u00ea\u0005wQmD\u00ec\u00e7\"\u00a5\u008e]\u009e\u00ea\u00ba\u00e7\u008d\u0087\u00fa(\u00fd@\u00f4+2"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -6789918810914636685L,
         -6730425009298277799L,
         6994972355292034165L,
         -4921819570714832416L,
         4107199420751508287L,
         -4514380870577722247L,
         -8529712259349040463L,
         -3009196472142861191L,
         5596727175039977323L,
         7881447850101173355L,
         -1918734455233566326L,
         2925714898182702741L,
         -1794372694172666952L,
         4029557265893198872L
      };
      g = var2;
      Integer[] var3 = new Integer[14];
      h = var3;
      long[] var4 = new long[]{9131999611485448755L, -2708069590692282338L};
      i = var4;
      Long[] var5 = new Long[2];
      j = var5;
      Object[] var6 = new Object[]{
         "}qK\tUpsx\f\u0001Rk>yA@y\\gQ\u0000\bw)_y WPX\u007fp4\u0002r'&S\u0001\u000fENb#\u0012\u0010\tqrg\r2uZ^r\u0003#~PR#\u0010\u000e~PHP\u0002\u000e]Lcu1#}HUc\f\\qVAv\u000e%v(\"s\r2\nFdD/\b[y$AR)pzD- )}",
         "B,A!\u001a\u000eI#Pn{\u0000B(T4",
         void.class,
         "\n\u0003*kD\u0002\n\u0003=7H\r\u0010H=)H\u0018\u00179lv\u0011",
         "\u0016w\u0012\u0012P\u001a\u0016w\u0005N\\\u0015\f<\u0005P\\\u0000\u000bMT\u000f\u000eK",
         "D\u001es\u0007V3D\u001ed[Z<^UdEZ)Y$5\u001f\u0003j",
         "j\u0007-T\u0011Dj\u0007:\b\u001dKpL:\u0016\u001d^w=hCN\u001f",
         "^+0g\u0013N^+';\u001fAD`'%\u001fTC\u0011v\u007fK",
         "\u007f3P[I1\u007f3G\u0007E>exG\u0019E+b\t\u0013A\u0012",
         "\u001afpzxn\u001afg&ta\u0000-g8tt\u0007\\2g-",
         "E@\r\u007fu'E@\u001a#y(_\u000b\u001a=y=XzKc,v",
         double.class,
         boolean.class,
         "e\u0012bN'hn\u001ds\u0001Mkz\u0011xJ",
         long.class,
         "\u0003g\fCC\u0005\rnKKD\u001e@o\u0006\ni&:DS\u001a\u0012=\fHJ[\u0019\t&R`~r,\u001fD[\u001cX<YrEe`[\bWZyd\u0006\u00173OB~??AebF34z\u0016MYZ\b{[xN!8TV]\u0019-\u0017wddc\u001d\u0018fI~}\u0019 HFJY#\"cV\u001dr\u0006\u000bWZ\u001e\u001b",
         "SEa'U-SEv{Y\"I\u000eveY7N\u007f$?\rs",
         int.class,
         "\\$\u0015W_\bW+\u0004\u0018<\u0005B-",
         "\nt\u001f\u001f*w\u0004}X\u0017-lI|\u0015Vty\u0003Tw\u00149).~^?\u0002\u007f Z~6\u0013\u007f3ve;zNU]hA:v\u0000_y\u0005\u0010W\f xK's=ge\u0017+SR$~\u001d+T>wv\u0004:\u007fR [\u0014pM\u0013UB#\u0011`,Kr4**QS[\u0002&|?ZX\u001c!`_{~\u0005\u0002",
         "\rhOc\u0014O\u0003a\bk\u0013TN`E*Lm6\u007fRk7z\u0007U\u0015C+J\u000155L-\u0016\u0003e#W\u000fX#: 78Z%i7}\u0010L\u0015X4K\u001bFR9$>\u0013Q\f<\u0002}\u0011\u0017\u001195BHb\u0012@Vf\u000fw)<\u0005w:T,H1|\u0004g7A\u0013\\\u0010DVi\fK\u0012H$5\u00199\u0014",
         "|/Xl2\u0003r&\u001fd5\u0018?'R%(\u0003F+\u0001d8T \"\u0000V\r[\u007f\u001a\"u.-Sz\u0012x, )8\u0005w7\tx\u0002Gq2_]\b!c\u0012\u0002 s\u00102j&x9&@\f\u0000B3,r+>\u007f(;f6\rH{E9\u0003['\u000400\u0003]H;#M!\u001ey\u0007\u0003u.8%(Dgc",
         "]\n \u0003\u0012t]\n7_\u001e{GA7A\u001en@0f\u0018F+",
         "TbT5\u0019EZk\u0013=\u001e^\u0017j^|*b\u000b7\u001d\u000f\u001aNAr\u0018\u001b?\\\rNKl!a`5)-\u0017oU3\u00185@\u0019IKB\b\u0012GSI,21RWf+\u00134P\u000f`\u00119!akA/`\u001b^wM;k<XWC\u0015?:maA\u0003\u0013\u0018nJm4)\bhLH\u001538i]NCm#",
         "|FT4[xrO\u0013<\\c?N^}\u0002@_y\u000e\u0003\u0001vTIC.\u0001.#\u0011\u00122~m{S.\u0017dx\"f2\u001ezgcD\t\u0017A~hn6:[ZKS\u0011,hy)KJ*\u0006\u007fUOH\bSBew<ms|^@\u001e)t%Kp\"\u001cjGX{C\u001f{\\^\u001bL>Co|L\u001d\u0010V",
         "\u001a\u0011>\u000b<@\u001a\u0011)W0O\u0000Z)I0Z\u0007+y\u0014a",
         ",3+Vex,3<\niw6x<\u0014ib1\tnH9)p",
         float.class,
         "80\u001fbz}80\b>vr\"{\b vg%\nY{',",
         "\u001b9D/jL\u00150\u0003'mWX1Nflg@\u0012X4SJ9n:%Hv\f1\t\rpu\u0012>0rF\u001b\u0014\u001a?qRwN\f-#hN\f5\"\u001bGh8-%wGh8&]&g\u0014Gn(\u0017;G:\u0018\u0005#yt0\u0015\u0006{s\u0012\f)\u0000&Ql:&(\u0014wK;;_\u0018GwO/97U",
         "\"@\b5v%,IO=q>aH\u0002|R\u007f5cn\u000f/\u0018\u0018jQ>[\u0006!\u0010\u001f1P\r\u0000\u0011d\u0001g\u001f\f\u0012H<Py7\u0010V?{-vHb\u0010R\u000e'Fd)Ox\u0007KU)e,*p\u00120(\u0000\rRq>w\u0010|DijK\tzFG\u001bZ'\u0002Pb\u001bQs%Kn4i\u0003\u001emp3Z",
         "g\u0015\\\u0019\u0013fy\u001dFVnvy",
         "\u00173c F\u0002\u00173t|J\r\rxtbJ\u0018\n\t&<\u0012\\",
         "MD\u0010F4y\u0011PAJ_p\u001dIK\u00113BM\u0005\u0011G_/\u0017LB\u0010`d\u0014LOv",
         "a\u0004\"T\u0014v<Gq\rdw!\u0016cl\u0003Jv\u0005_I=w3Ut^;rCJ/p+sf\u0005+\u0005\u0003om\u007fA^\tCAa)D;q_@yk:\\6CUt4w6\u000bpw\t]HgC\rU\\L\u007fp\f\bLubxv\u0018rW@RQ\u0014i\u007f\u0003Rk\u0003uOSKS\\CDS,5\u000eclFl\u0005\bch\n\u0013\u0005\u001e-nF\"\u000e].r:",
         "Qk{R$:Su{\u0005[o\u0002p$[7]_7~\u0004[0\u001f}<\f4d\u00060{<`r\ta\"W?kSpD",
         "\u00068{n\u001aa[4{/th\u0000><\bO:ZbD=J8[>#d\t3\u0002[",
         "$e\u0012206>wYY\u001b\u0012<Zx8\"9'6sdp(\u0004Tmf\u0010\u000f#oR<qk\u0004l[(q\u000f\u00041I\u0010\u0012'\u001a[\u0014&\u0010\u001f\tbB$-\u0014za\u0015\u0017$\u0018#DS\u00153\u000f+Vu\u00012\t\u0014:c\u001d,\u0016{iS+'j\u0007lt\t\u000f8}Zr\u0019\"\u001c\u0003{\u0010\u001996\bK)h5i&z\u0015g#/)\u000bC((*;;E(,fD",
         "||^ =0 h\u000f,V9,q\u0005w:\u000bz3Y-j\\#3^,3;zpUuV",
         "4\u0002>\u00167olRc\f\\p|EX7aG\u0000\rr*`K69a#loa\fR\u001b`H9;o\u0017\u0010O\n\u0019o\u000b\u0010s\u00123G\u000e2no\u0004o7%{48=\t:Nn9c/\u0006o?U]\u000e\u000e[>\tNL\u0004(<WI\u0013aK\u0000#z\u001e<^\u0016\u0004z>&Q\u000b\u000e@?5%:9bq6d1\u0015}A0d5Y\u0002A&*3\u00153Je)/i",
         "2\u001fDBTO!Z\u001bC.Kp\rh\np\u00155AIO\u0017\u00133FA\u0010ao&Bd\u0002|J\u0000cG>pM\u0004KG,\u001fV.PD\"t\u0017d_g\r\u001e\u00145eO0wEd\u001c\u001f\u001dij\u0005bL6Rw5{o\f\u001fv\u0017\u0019D5Ti?BY\u0018Hc\u0004KnHV`.D\u007f\u0016O\u0017.pir@H;\u001b\u001dC\u0015P5X%",
         "D7\u001b\fN\u0019\u000f4\u001b\u0001(C\u0013,\u0002\u0002DqGh[Y(\u0019\u000e!\u0006\u0014\u0013[\u000e?\u0012e\u0012A\u00079\u0004ZYB\u00074b",
         "\u0006F41@ ZRe=+)VKofG\u001b\u0001\u000e0<\u0017L\u000bM0bW}\u0000\u000e3~+",
         "pS8X-\u000brIvUT\u000e5\u001a`q/PDkh\u007f\u001d\u0019RItSd.xIUa. fhuU0\f({Kh..~\b8\u000e\u0015\u000eDQkvo0AktUk:}KiC\u001b\u0013$\u0006M\u000b+\"eMsq\u001f$%mqN\u001a\u0013w\\lS\u001a)]uEm6%(JQ\u00017\u0019Hl91>\u0012#N7Hk\u000fhZ\t[%\neI9]%\u000e)69Kk\be\u00072\bh\u0014\u0019",
         "X\u0006G_sf\u0004\u0012\u0016S\u0018o\b\u000b\u001c\bt]_KAV%\n_\u0007\r\u0017(e\u000b\u001e@P\u0018",
         "vo\u000e4\u0012_\"?U3|^5.K\u0019\r\u0002KyihM\u000b|Rs+\u0018iB~\u000b8BYVb\u00019 _td\t/ AWGT?LtGYZ)\u0005qBSA\u0016\u000ezhLUb,JKz^\u0011\u001e`yi[1\u001b{GzU(=u\\{R=\u0012\u0003!\\@(&bi`\u0000i\u0015jTfvR\u0016Jx~Ob\u0010J|20b\u0006\u0004z~\u0001iE\u0007f\u0002",
         "\u0017A_~H%\u001a\u0000]cs6\u0018V_fsg\f@\\mH%\f^H\u001cL(\rUI'\u000e(\u0013A8",
         "en\rxs\u0012weD\u007f\u0016Agkh*rSg\u0017\u000fypVzoZ.mA\n",
         "4H**Gg\u007fK*'!=cS3$M\u000f?\u001emC\u001b(\u007fWc,O12\u0010SyF!gIl2E!j/",
         "\u0003mO5!B\u0003o\r FN\u000elQ#*|Z-\r~F\u001b\u0019/R8w\u0010Z,ND",
         "B\u0002<bh\u0013\u001d\u001bfs\u000e\u001d\u0014\u0006:hb/CD`56xEE(h0\u0007\u0007A>3\u000eB\t\u000b\"?a\u0016\u0010Fe\u000f3F\u0017\u0015\"alC\u001f\u001eZ",
         "\u00061yFwD[=y\u0007\u0019M\u00007> \"\u001fZjF\u0015'\u001d[7!Ld\u0016\u0002R",
         "3\t*\f@e<V2\u001c:>7U*;\u0001oj\u0000R\rYja^0PUj 0",
         ".\u001f$xN r\u000but%)~\u0012\u007f/I\u001b(P#u\u0018LqP$t@+(\u0013/-%",
         "|\u0018\u0013|B\u0001}\u0017\u0013t~\u00193Q6G\u000e\u0010%3\u0006cB\fb\u0002-_4\u000ed2*\u007f&?}8-QN-tEDZ\u0010\u0018YMDz5\u0003\\\u0007\u0014H\u0012$X%)P\u001d8$\u0019Ig$Ce4\u0016]\u0005:eD*^\u000e\u0015\u007f8\b\"N7X<1\"7-M@JJ\u0005?{@\u001dq4\u0012@E0\u001aN\u0006 \u001e\b+EE#\u0002t",
         "z5(sZ:%,rb<4,1.yP\u0006{st&\u0000Q~r%dU.{.5n<",
         "WXb\u001cT\f\u000bL3\u0010?\u0005\u0007U9KS7P\u0012b\u0015\u000f`UY(HN[\u0017Y6\\?",
         "!\u0001dC\fyj\u0002dNj#v\u001a}M\u0006\u0011*W!*P!b\u000f{\u0015\u001b\"b\u0002\u001d\u001a\u0010yx\u001a,\u0011Szdf",
         "HD'mj$\u001bG'+T{\b\u001aS,hdzJ_OkL\u001f}ox,x~m.N\u000b]z{,H\u0013Bi\u000fLS1`IKZN3TXdY\u007f$_t\f+FoXn]}x>B\u001bjtXnD\u001aOP'\u0012P~KjH\u000eDYXZW)$B\u0006Sf5#ZGR*$@vHQ\u0016mqMWdu2u\u0015\u000b\u0016",
         "\u001dIF8e%BLN3\u001d.M\u000bH0q\u001c\u0019N\u0011o\u001d{ZHK+,p\u0019KWW",
         "Hu\nV7\nRgA=(\u0011MFLb\b\u0017\u0014C{a\u0017)A||S\u0012;UuHa\u00026tzmO\u0017\u0003oAi~\u0016Sg~\u0000Q-'Bbo_.UO pb\u0011Ro${`-\u000e\u0010pwS\u001e1D'i\u00005 VeC\u0004r$C_|Y\u0001\u0010UDCQ$+sU|G4\u0011Li1\u0004t\fPkIQ#\u0011G\u001b\bR'\u000bZxWV\u007fW(",
         "h\\a\u0006uNg\u0003y\u0016\u000f\u0015l\u0000a14D1T\u0019\u0002q\u0018w\u0000c\u001an\u0003ge",
         "\u001eVPeNQCZP$ V\u0012I\u000f3LdA\u000eQo\u00103\u001a\u0004\u00045YP\u0002\u000b\u00107 R\u001c\n^:B\u000f\u0010\n\u001fT",
         "Us'n\b\u0007X})}y\u001c\u0003q!E\u0018\u0004\u001fK)C\u001e\u0005\u000es#\u000fH\u0004[u?3G\u0012\u001dzN0\t\t\u0000fur\t\u0017\u0014\u0017",
         "!{\b\u00158R9d\u0013\u0005]C\"c\u0012\u0000<N>\u0005WS;P5}\u0002\u0004&GE5\u0014V>Tt>WU\"(",
         "m\u000bH\u007f(]2\u000e@tPV=IFw<di\f\u001e/P\t7LOvoB4LB\u0010",
         "\u0011\u0016kT{YL\u001ak\u0015\u0015^\u001d\t4\u0002ylNNj^$;\u0011\u0016kT{YL\u001ak\u0015\u0015Z\u0013Je\u000bw\u0007\u001fJ$eqE\u0016\t1\u001fiZ\r\u0019T\u0004v\u0004A\u001b6Yz\u0004\u0000u"
      };
      m = var6;
      String[] var7 = new String[67];
      var7[2] = "java/lang/Void";
      var7[11] = "java/lang/Double";
      var7[12] = "java/lang/Boolean";
      var7[14] = "java/lang/Long";
      var7[17] = "java/lang/Integer";
      var7[27] = "java/lang/Float";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NoRotate";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Cancels the rotations server sets for you.";
   }

   enum MioEnum0233 implements MioContract1193 {
      OFF("Off"),
      CANCEL("Cancel"),
      SPOOF("Spoof");

      private final String m$$xBLywLaguo1nMkY2qa1ybwmFONkGL4NgzRr9POfk1AOuNGWJbt17uLks4vFp3ZxKwO9K9ZZbWUCdUrrGRRb6mJgDSmxNZ2qDu;

      MioEnum0233(String var3) {
         this.m$$xBLywLaguo1nMkY2qa1ybwmFONkGL4NgzRr9POfk1AOuNGWJbt17uLks4vFp3ZxKwO9K9ZZbWUCdUrrGRRb6mJgDSmxNZ2qDu = var3;
      }

      @Override
      public String getName() {
         return this.m$$xBLywLaguo1nMkY2qa1ybwmFONkGL4NgzRr9POfk1AOuNGWJbt17uLks4vFp3ZxKwO9K9ZZbWUCdUrrGRRb6mJgDSmxNZ2qDu;
      }

      // $VF: synthetic method
      private static NoRotateModule.MioEnum0233[] m$$nbJGofeo09dXLiBGJjZoB6qoqKru63Gi4mQjAEPGCUdgCzInYlvqGSAMb2g8soYlk1Jnw0OgjUIBnEdgxFVRRz42U5oDMOFNZ() {
         return new NoRotateModule.MioEnum0233[]{OFF, CANCEL, SPOOF};
      }
   }
}
