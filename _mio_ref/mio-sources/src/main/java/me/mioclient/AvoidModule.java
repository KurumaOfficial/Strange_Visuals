package me.mioclient;

import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.BlockStateRaycastContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldView;
import net.minecraft.world.chunk.ChunkManager;

public class AvoidModule extends Module {
   private MioType0042 m$$zMefnEeVyXk46cf7wYL4SqEbWbz3uRopv9JZmKdVlJlUlKaOI5xhCX8ATiqM6l9KSXST1zzVy4lf528sXf4X9y5kyP61B9KQP;
   private MioType0042 m$$oXphER40nDtdKBz7Ujox0CaiAuKhMxNMsc9ttRnlOlU2Ajd97T62PJDipnrKJeAB4FTefULcJDurGKjVYYT9OoN6i8sP1GNHj;
   private MioType0042 m$$I5oxbh64rW853iHk0lG4pZzoajcETNIESR2y8i3B8hni91WyMhiNZ1e9GwBBQUcPYDZmnAz88Euu3nJp9RMPKtPmrRJItqSKB;
   private MioType0042 m$$KIIQL5QDd1g45UNQtdY3XnwNgCVfUhYQ1DwPWgc3STDQX728IHCsiISCEw2qF0GxjbqbYfro0DMpzWxb1VrRCXIAjQ0oDu8X7;
   private MioType0042 m$$UOndohMmiXW4id2WzacqGlbD9mdfsbrfIEcdCGdEXvmddNJlaQDLjiCBYzwORNSr3kdui27ER7rlENe3BrKh45TbLeqWsis7X;
   private static int protectionSeed = -369740515;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AvoidModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT, recoveredText$2());
      AvoidModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var4 = 11325847;
      boolean var3 = false;
      AvoidModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$I5oxbh64rW853iHk0lG4pZzoajcETNIESR2y8i3B8hni91WyMhiNZ1e9GwBBQUcPYDZmnAz88Euu3nJp9RMPKtPmrRJItqSKB;
      Boolean var2 = (Boolean)var1.getValue();
      String var10000;
      if (var2) {
         MioType0042 var3 = this.m$$KIIQL5QDd1g45UNQtdY3XnwNgCVfUhYQ1DwPWgc3STDQX728IHCsiISCEw2qF0GxjbqbYfro0DMpzWxb1VrRCXIAjQ0oDu8X7;
         var10000 = MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var3.getValue());
      } else {
         var10000 = null;
      }

      return var10000;
   }

   @Override
   public void onDisable() {
      AvoidModule var2 = this;
      MioType1530 var1 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
      var1.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var2);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0270 var1) {
      MioType0042 var2 = this.m$$zMefnEeVyXk46cf7wYL4SqEbWbz3uRopv9JZmKdVlJlUlKaOI5xhCX8ATiqM6l9KSXST1zzVy4lf528sXf4X9y5kyP61B9KQP;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var5 = -1214256276;
         AvoidModule var4 = this;
         if (!var4.m$$LqwNV86Ud8sRnjAw8EAHGZv4gyNdYJwo2kUxaQns7RrqU0RVRKMJdlY5YURNQgxCZCfuEp4WmOOVmgvBomx2CTfmFaARR5LP3(var5)) {
            MioType1530 var10000 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
            MioType0042 var6 = this.m$$oXphER40nDtdKBz7Ujox0CaiAuKhMxNMsc9ttRnlOlU2Ajd97T62PJDipnrKJeAB4FTefULcJDurGKjVYYT9OoN6i8sP1GNHj;
            Float var7 = (Float)var6.getValue();
            float var10 = var7;
            AvoidModule var9 = this;
            MioType1530 var8 = var10000;
            var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
            return;
         }
      }

      AvoidModule var12 = this;
      MioType1530 var11 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
      var11.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var12);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      MioType0042 var2 = this.m$$I5oxbh64rW853iHk0lG4pZzoajcETNIESR2y8i3B8hni91WyMhiNZ1e9GwBBQUcPYDZmnAz88Euu3nJp9RMPKtPmrRJItqSKB;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var5 = -251355492;
         AvoidModule var4 = this;
         var4.m$$wH64I3yhn3q03fxYR0XQV5QMjv9wAFQqNwmq3t43egkBrv214kf4NvuDuJj23Q5v1i2ny1wYZ6XFL1xGUOfwCU0z8AUiTcIuI(var5);
      }
   }

   private void m$$wH64I3yhn3q03fxYR0XQV5QMjv9wAFQqNwmq3t43egkBrv214kf4NvuDuJj23Q5v1i2ny1wYZ6XFL1xGUOfwCU0z8AUiTcIuI(int var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((Entity)var3).isOnGround()) {
         int var4 = (
               (((-1002403333 ^ protectionSeed + var1) >>> 7 | (-1002403333 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                  | (((-1002403333 ^ protectionSeed + var1) >>> 7 | (-1002403333 ^ protectionSeed + var1) << 25) ^ var1) << 29
            )
            ^ protectionSeed;
         if (!(MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var4) <= 0.0F)) {
            ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var10003 = ((Entity)var5).getEntityPos();
            ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10006 = ((Entity)var6).getX();
            ClientWorld var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            double var10007 = ((WorldView)var7).getBottomY() - 1;
            ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            BlockStateRaycastContext var10 = new BlockStateRaycastContext(var10003, new Vec3d(var10006, var10007, ((Entity)var8).getZ()), var0 -> {
               BlockState var1x = var0;
               return ((AbstractBlockState)var1x).isSolid();
            });
            ClientWorld var9 = var10000;
            BlockHitResult var2 = ((BlockView)var9).raycast(var10);
            BlockHitResult var11 = var2;
            if (var11.getType() != Type.MISS) {
               return;
            }

            ClientWorld var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            int var35 = ((WorldView)var12).getBottomY();
            MioType0042 var13 = this.m$$UOndohMmiXW4id2WzacqGlbD9mdfsbrfIEcdCGdEXvmddNJlaQDLjiCBYzwORNSr3kdui27ER7rlENe3BrKh45TbLeqWsis7X;
            Integer var14 = (Integer)var13.getValue();
            double var36 = var35 + var14;
            ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (var36 < ((Entity)var15).getY()) {
               return;
            }

            MioType0042 var16 = this.m$$KIIQL5QDd1g45UNQtdY3XnwNgCVfUhYQ1DwPWgc3STDQX728IHCsiISCEw2qF0GxjbqbYfro0DMpzWxb1VrRCXIAjQ0oDu8X7;
            if (var16.getValue() == AvoidModule.MioEnum0631.TELEPORT) {
               long var17 = 4621819117588971520L;
               double var24 = 0.0;
               double var22 = 10.0;
               double var20 = 0.0;
               ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ((Entity)var19).setVelocity(var20, var22, var24);
            } else {
               ClientPlayerEntity var26;
               ClientPlayerEntity var37 = var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var10001 = ((Entity)var26).getVelocity();
               double var29 = 0.0;
               Axis var28 = Axis.Y;
               Vec3d var27 = var10001;
               Vec3d var32 = var27.withAxis(var28, var29);
               ClientPlayerEntity var31 = var37;
               ((Entity)var31).setVelocity(var32);
               boolean var34 = true;
               ClientPlayerEntity var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ((Entity)var33).setOnGround(var34);
            }

            return;
         }
      }
   }

   private boolean m$$LqwNV86Ud8sRnjAw8EAHGZv4gyNdYJwo2kUxaQns7RrqU0RVRKMJdlY5YURNQgxCZCfuEp4WmOOVmgvBomx2CTfmFaARR5LP3(int var1) {
      ClientWorld var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientChunkManager var2 = var6.getChunkManager();
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ChunkPos var3 = ((Entity)var7).getChunkPos();

      for (int var4 = -1; var4 <= 1; var4++) {
         for (int var5 = -1; var5 <= 1; var5++) {
            int var10001 = var3.x + var4;
            int var10 = var3.z + var5;
            int var9 = var10001;
            ClientChunkManager var8 = var2;
            if (!((ChunkManager)var8).isChunkLoaded(var9, var10)) {
               return false;
            }
         }
      }

      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "I\u009f49*\f\u00b0g",
         "\u0085\u00f0\u008fT]\\\u0016[\u0018\u000fH\u00c2\u00ab\u00e5#y5\u008d\u0001\u00f0\u00df\u00a3h\u00e0.\u009f'\u00b9\u00d4\u00fb@\u0099M\u00b5\u0083p\u0089\u00a8x\u00e4\u00f4\u00f2\u00d37K}\u00c6\u008bM[X\u00e6",
         "R\u00b1L\u00e7o"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         5663190138237113017L,
         -4133197421721473881L,
         -8897806950468143871L,
         1413140958917788034L,
         -7499095700481185253L,
         774166340962268582L,
         8453618642817822356L,
         -8749166777655340071L,
         5505473388472774159L,
         6563311886634062584L,
         -8220766128461875567L,
         -8192224310937195966L,
         5829167238197368149L,
         -3770531770793758048L,
         2948211197036395191L,
         -1018449615402895780L,
         -5580157562372896547L,
         -5178069002596016893L,
         -8312608783916621065L
      };
      g = var2;
      Integer[] var3 = new Integer[19];
      h = var3;
      long[] var4 = new long[]{7611150819900701135L, 7602468879286668218L, 9148976565825847235L, -4898385508969532834L};
      i = var4;
      Long[] var5 = new Long[4];
      j = var5;
      Object[] var6 = new Object[]{
         "\nT2M9D\u0001[#\u0002^F\u0014P#Ie",
         int.class,
         "pa,a\f@pa;=\u0000Oj*;#\u0000Zm[o{W",
         "\u0013?y2t6\u0013?nnx9\ttnpx,\u000e\u0005?(*",
         double.class,
         void.class,
         "m#)b\u0011!m#>>\u001d.wh> \u001d;p\u0019k\u007fD",
         "#[\u0011dbW-RVleL`S\u001b-Ht\u001axN=3o,tW|8[\u0006n}YS~?xF;ynyNXBA\t(kG^ET7\u000fRe_m\u001f}xEga\u0014F\u000bjx\b(GF_os\u0018hKz8\u007f7KyCBO8ZTY\\K\u0000t[mxq\u0002_K:ST+kG9:",
         float.class,
         boolean.class,
         "IU_4\u0000vIUHh\fyS\u001eHv\flTo\u0018#[*",
         "\u0007\u0011\u000fD\tD\u0007\u0011\u0018\u0018\u0005K\u001dZ\u0018\u0006\u0005^\u001a+IY]\t\n\u0018\u001a\u0019\u0017r[@K",
         "b\u00102\u001a~\u0018b\u0010%Fr\u0017x[%Xr\u0002\u007f*s\u0003#C",
         "eDOs{BeDX/wM\u007f\u000fX1wXx~\tn#\u001b/BW<eXT\u0013\bh'",
         "\u0005n;\u001a\u000f-\u000ea*Ue.\u001am!\u001e",
         long.class,
         "-\b}\u001dZ(#\u0001:\u0015]3n\u0000wT\u0003\u0010\u000e7'*\u0000&\u0005\u0007j\u0007\u0000~r_;\u001b\u007f=*\u001d\u0007>e(s(\u001b7{72\n >@.9 \u001f\u0013Z\n\u001a\u001d8\u0005i)x\u0005c\u0003\u0007/\u0004\u0001a!R\u001249\u0015Dr,\u000f\u000e7\u0000uu\u001a>\u000b5k\u0017\t5j6z\f\u000fUe\u0017B?-\u000249W",
         "\u0016S\n\u0018\u001f\u0003\u001d\\\u001bW~\r\u0016W\u001f\r",
         "\u0011:\u0012D\u007f?\u0011:\u0005\u0018s0\u000bq\u0005\u0006s%\f\u0000WS e",
         "e_\u0005v\u0001te_\u0012*\r{\u007f\u0014\u00124\rnxeGk]",
         "cw\u0017C;Yhx\u0006\fWZfz\u0004C{",
         "\u0004V\u00192(/\n_^:/4G^\u0013{\f\u0004!\u0000`%2s?\u0006F\u0011\u0010\"&|rfu\u0010\n^Bo\u0018\u0005^Db\u0014\u00072Qy\u0002\u00078\u0017\u0019Tz\u000ev'.]P\u001ew\u0010Z]Sj&\u001a\u0000Tu\u0018xp!jo\u001a\u001b\f\u0010ecl\u0017,>UG,\f\"<eY\u0006r\u0002^[tm)q[wU(\u0014",
         "\u0006\u0014/\u0000?Y\b\u001dh\b8BE\u001c%I%x\u0011\u0000x;\u0010Q9\u0017s\u0002\u0001{^>c]\u0018d25m4\u0014`\u0006#m(\u0005A?\u000bX\u001b\u001fp\b\u0004p(5\u0003\tI['\u0017\\\f4t7\u000fo)8K\u000bn^!\u0002d\f\u0004L9\u001bX\b\u001eb\n9w\u001c3PX\u001fu\u0019\u001bY:H99:\u0001\u001b0yUc",
         "!*\u00159\u0019n/#R1\u001eub\"\u001fp1Q\u007f~y\u0012\u0018c\u001ewu\u0011@b\"\u0018B<\u001e29vO\u0018'b\u0000#Y\u0006\u0014my'pb\nO\"#_,DU\u000f Y&E7\u0007 C0\u001ej\u0004\u0002u\u0006\u001ettzJ3:4/\u0004\f\u0004E1=\u001c\f\u001e3qt\u000eT\u0015\"r\u0014;V\u0017\u00155{#\u0003\u0002(",
         "\u0006d|8}\u000b\rkmw\u0015\u000b\u0003d~",
         "p@@7\u001c\u001f~I\u0007?\u001b\u00043HJ~03j`\u000b6>FRH+i\u00197rA?<;H+b\n1\f!o\u0012\u0019.@\u001e\u007fV\u0006\f<5SC\b\u001d7?_\u0012\u001b07?Ea\t0\u0014#nD:\u001d4'XR\u0007b89LG\u0005\u001b?G/B\u0006\fC)iu$6\u0012\u0016)pY\u00179\u0015I\u001c+\u00174",
         "Sdape\u0011Sdv,i\u001eI/v2i\u000bN^'h0H",
         "\u0003q:PjPG'gl:KB\u00163\b&@>qcU#\u001dEy8\u0006 -",
         "vbHk\u007f3**\u000fy\u001a&!'R`v\u0014s`\u000b7+CvjV~s%%b[b\u001a",
         "M<\u0004nfo\u0011tC|\u0003z\u001ay\u001eeoHN5A32\u001fM4\u001a{jy\u001e<\u0017g\u0003$\u0016>\u001ef>b\u0016o\u0013\u0002",
         "K&=k!&L.+9B}\tc4D\u000e`\u001bq>q3Ay#\u001d_$hk\u001f b;\\\u001e>\nc\u0003A|&\u0019f&'`,\u0016h~U\u001a\u0013g8-D}\u0012`J\u001eQc*\u0017x#%F\u0013aO\ti\u001b\u000b\u0015l\u0003^G?e9 U`4 j\u001cDl\u0001f8\u0005j\u001dw'>\u000b^i(\u0006\u0001,i\\09gycW2Z:##E+g|#rHO",
         "\u0019)\u007fz\u007f\u0002\\fp!\u001c_\b8X*a]\u0019qYZqGii#!pWKwYsYTjn|PU\u007fE\u007f`%BUo~`t}D\u001fhLX~yoiSD[V\u001aVP# J\u0014\u007fZ+NV\u0014z \"%Kfv@Yx\u007f\u001cnBWa^`%l\"\u007fQZ[GGVTvf_\u001a%\u0003\u001dl-a-XNo\u001d'cA\u0015$es'\u0007V\u0014",
         "/Bi6\u00024tPd;9^\u000bEJ\u0004Xg ^&\u000f\u000451}D\u0011\u0006U\u0016Z\u007f.\\4r}|'H4\u0016}!5pW>cKhFU\u0006pr>Dh\r\u0003qiwa\u0001ZT/uv\u0016RF\taw\u0010m*\u001f}i\u000f\u0002y/Kbs~|\biJ!\u0004J\u000eyg\u0005zkly|/q[UP~0C`m\u00012,A\u001bl\u000057\r`d[f4=",
         "<d\u0000\u0010h\u0010|a\r\b\u0017\u0007my\u000b\u0005{5;?[R/b0wU\u0004qS?|\tZ\u0017]?lV\u0007t\u0006yx[b",
         "'\u0018h7\u001d($Os>#: XT3G( $aj\u0018-7Uue_1M",
         "7C$pxp6\u001bnp\u0017+uSXmh\b\u0007O\"I{~\"%zv^1i2UTX\u001c'CseQ\"\b=cs--\u0004\u000fuMq5f%fmJv\u0003!FWR\f5\u001bM)F\u0013\u00039E{g\u0005\u000b4riZ6e ySP\u0010<\u0010b^p+)EWHy+\u0017\u0016UNMs\u001d''\u0014.w`\u0007,o&,3\u0004\u001c*x03Ffh'68\u007f",
         "%cG&R\u0019|>F98\f)}\u001b3T>y8@j\u0007izn\u0005>\u0001\u001381\u000358",
         "A:pN\u0005+\u001dr7\\`>\u0016\u007fjE\f\fB3:\u001aX[Axz]\u001e!\u0010ssB`a\u0000su\\\u001a0\u000bzj\"Z \u000b|tX\u000b+\u0002c\n\u0019\u0001`\u001bg7_\u00011\u0016\u0003",
         "\u0010n<FQ\u001aL&{T4\u000fG+&MX=\u0013gy\u001b\u0004j\u0010f\"S]\fCn/O4",
         "!;|\t| }s;\u001b\u00195v~f\u0002u\u0007 ;:Z'Ppb6\u0003p vnl\u000b\u0019",
         "\u0013W8\u00028,SR5\u001aG;BJ3\u0017+\t\u0014\u000fmHx^\u0016\u000fj\bw%\u001eT9\u000bG",
         "T,Zf`\\\u0000>\u0011z\u0003\f^+\u000fjj\u0000g%\u000fznf\u0007#\u0015m:\u001cE|\u0013f\u0003",
         "d%\u0005\u0002Es1/\u000e\u0000&ng(0\u0007OjlTB\u0012X\u007f3.\u0000M^t\nmED^%qe\u001e\u0017]\u001515G\u001dB(w5\u0016\u0010&",
         "\u001f\u001b6\u0017n]CSq\u0005\u000bHH^,\u001cgz\u001f\u001e|@3-\u001bM2\u00112WY\u00124\u001a\u000b\u0016D\u0019,\u001f6PDH!{",
         "\f_F_'MP\u0016@\u0019NR\b\u0000JZ\u0010U\b\u001aN&sC\u0017V\u0013^'\u0007Q\u0015#",
         "\u001a\u0001\u001e&>eAG\n+[cHB\u0017|7Q\u001c\u0001H+`\u0006\u0015\u0006G$b:@W\u001d+[",
         "tE]\u0006\u001el(\r\u001a\u0014{y#\u0000G\r\u0017KtG\u001cSK\u001ct\u0007W\u0015\u0005f%\f^\n{",
         "w8\u001cGTap0\n\u00157:5}'mf4Kl\u001dqQ>y2\u0012MV\"W\u0000\"H{%E?G@JeU\u001a\"Q{9a8\u0003R~\u0014v\u0014\u0002\u0016V#d\u0003CP\u000e r\u0003JrR\u001aR\u00009\u0015l#&,\u001ar]2^\n\ntg\u0006C4=FT\rb\u0014\u001ctK\u0004w/\u0000\u0012\b\u0019S0>-Y.`.\u0018K\f$k,{\u0010H$(a\u0003D\fbkQ@L\f?}l\u0006L]2\u0019",
         "(gv{wusu{vL+3}Ye\u0013\u000b5$\\R\u0010\u0014\u000bqcU\"\u0011\u0019eja\u0010\u0001\u0014DeD>\u0014!_^@\u000f\u0015qWa) .\u0005r}F.-w\u007f?Y\u0013\u0012p_;R\u0011., o^\"\u001d\u0013t8@q6\u0002fzjuq\u0006s@U(\u00022e[j '\tCJU673|v\u0018'}s`~i3r4|\u0004#-v(|9e-'%\u0018",
         "\u007f\u0001V\n\u0007G?\u0004[\u0012xP.\u001c]\u001f\u0014byQ\u0006ExY \\R\u0002\u0019_/\u0001\u0002x",
         "\u000bp;auZW8|s\u0010O\\5!j|}\u000brz4/*\u000b21rnPZ98m\u0010",
         "CI^Me4\u0010ASQ\f7\u0014\u0004ZS`\u0005BH\u0006\u0005=RH\u0018^Sho\u001d@\u0004R\fh\u0002\bEJv9\t\u0001Z46c\u001d\u0001SRek\u0010\u001d:",
         "E\u0013\u001c\"\u001bBOO]7$OKHK\u0007EWWrC\u0001CVFJIMMYSP_u\u001c\u0015OR$w_[SP^&TRL.",
         "dd\u0002\u001a\u0002!e<H\u001amz&tE>S#KcK\u001e\u000b$s`\u0001\u0010\u001dNP`j'3\"S\u001dX\u0000\\`C\u0016c\u0007+`o!\u0001\u0002Q$g7Y4\u0017a0a\u0006\u001d\u0003#L&G2\u0010]hb\u0001'Pa39\u0000\u0018\u001c&u\th@=QNaJ10Xd'q#Um:\u0011g\u001f1tK%{~T&3 \n\u0005\\}`#:E\f$j<\u0007\u0003\fugX",
         "o\u00076\u000f)\u0017i\bk_S\u0013n\u0018j\u0007?!:^3Zhv:]3\u0018c\r2\u0006`\u001bSO:]rP(Ga\u000eq`m\u0019}\u000e3\u001a/F{\u0005\n",
         "+>\u001fc\u0007)wvXqb<|{\u0005h\u000e\u000e+;U5RY/h\u001be[#m7\u001dnb",
         "@\u001d]]\u001f\t\u001cU\u001aOz\u001c\u0017XGV\u0016.@\u001f\u001c\u000bCy@_WN\u0004\u0003\u0011T^Qz"
      };
      m = var6;
      String[] var7 = new String[57];
      var7[1] = "java/lang/Integer";
      var7[4] = "java/lang/Double";
      var7[5] = "java/lang/Void";
      var7[8] = "java/lang/Float";
      var7[9] = "java/lang/Boolean";
      var7[15] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Avoid";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Prevents you from getting into dangerous situations.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "AntiVoid";
   }

   public enum MioEnum0631 implements MioContract1193 {
      TELEPORT("Teleport"),
      CANCEL("Cancel");

      private final String m$$BlZZmBHl52tDjopig043eibEXOoFHCnR0xHwySU2vs1xPVsgZJNJssqoDzfrIACxo8qA8hX5fBvNYOxF7s3usQBRTZnTZ4AXc;

      MioEnum0631(String var3) {
         this.m$$BlZZmBHl52tDjopig043eibEXOoFHCnR0xHwySU2vs1xPVsgZJNJssqoDzfrIACxo8qA8hX5fBvNYOxF7s3usQBRTZnTZ4AXc = var3;
      }

      @Override
      public String getName() {
         return this.m$$BlZZmBHl52tDjopig043eibEXOoFHCnR0xHwySU2vs1xPVsgZJNJssqoDzfrIACxo8qA8hX5fBvNYOxF7s3usQBRTZnTZ4AXc;
      }

      // $VF: synthetic method
      private static AvoidModule.MioEnum0631[] m$$6KkP2YMktZ6YlMSHQgqOGspzlZjlL14XRvc6jbBjeeqCObNsE7hUl31Q5YbMlxrbHGXapYDlMnlPdGjNcjaOmTbP6h3iqsFqf() {
         return new AvoidModule.MioEnum0631[]{TELEPORT, CANCEL};
      }
   }
}
