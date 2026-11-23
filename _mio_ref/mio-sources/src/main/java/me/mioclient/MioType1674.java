package me.mioclient;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.ProjectionMatrix2;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.crash.CrashException;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;

public final class MioType1674 implements MioContract1416 {
   public static final ProjectionMatrix2 m$$ZdXKEwwlzZKS1giOzCgos1BM0gmuAN4YUfmTEja9yKymAxEYwt5pcvQACcvQQl8HKISaf4GSAKMXtyT33Nu5ADGjnILRDOs0v;
   private static GpuBufferSlice m$$qCZyJPX3UP1pJOnf3NOxGN9yvT104Zy4FS45le8dGHJRSd19q348PSj5wb474HopPVFYU72oxREIhTETbcCBUPWWfiobCwNBd;
   private static ProjectionType m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR;
   private static int protectionSeed = 379578938;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   private MioType1674() {
   }

   public static MatrixStack m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(DrawContext var0) {
      DrawContext var1 = var0;
      Matrix3x2fStack var2 = var1.getMatrices();
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2);
   }

   public static MatrixStack m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Matrix3x2fStack var0) {
      MatrixStack var1 = new MatrixStack();
      MatrixStack var2 = var1;
      Entry var3 = var2.peek();
      Matrix4f var10000 = var3.getPositionMatrix();
      Matrix3x2fStack var4 = var0;
      float var10001 = var4.m00();
      Matrix3x2fStack var5 = var0;
      float var10002 = var5.m01();
      Matrix3x2fStack var6 = var0;
      float var10005 = var6.m10();
      Matrix3x2fStack var7 = var0;
      float var10006 = var7.m11();
      int var8 = 1065353216;
      Matrix3x2fStack var9 = var0;
      float var10013 = var9.m20();
      Matrix3x2fStack var10 = var0;
      float var10014 = var10.m21();
      int var11 = 1065353216;
      float var28 = 1.0F;
      float var27 = 0.0F;
      float var26 = var10014;
      float var25 = var10013;
      float var24 = 0.0F;
      float var23 = 1.0F;
      float var22 = 0.0F;
      float var21 = 0.0F;
      float var20 = 0.0F;
      float var19 = 0.0F;
      float var18 = var10006;
      float var17 = var10005;
      float var16 = 0.0F;
      float var15 = 0.0F;
      float var14 = var10002;
      float var13 = var10001;
      Matrix4f var12 = var10000;
      var12.set(var13, var14, var15, var16, var17, var18, var19, var20, var21, var22, var23, var24, var25, var26, var27, var28);
      return var1;
   }

   public static void m$$Kd8yzxL8L8CSwfgV85wncQFFedoQ5bXGr0fxW2wqNtZmHzHd7inW27xdyCK1Ei09pj8r7AldVXvRAwkwBrklfJZdWkyiRSyNx(int var0) {
      if (m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR == null
         || m$$qCZyJPX3UP1pJOnf3NOxGN9yvT104Zy4FS45le8dGHJRSd19q348PSj5wb474HopPVFYU72oxREIhTETbcCBUPWWfiobCwNBd == null) {
         MinecraftClient var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         Window var1 = var4.getWindow();
         Window var5 = var1;
         float var10000 = var5.getFramebufferWidth();
         Window var6 = var1;
         float var2 = var10000 / var6.getScaleFactor();
         Window var7 = var1;
         var10000 = var7.getFramebufferHeight();
         Window var8 = var1;
         float var3 = var10000 / var8.getScaleFactor();
         m$$qCZyJPX3UP1pJOnf3NOxGN9yvT104Zy4FS45le8dGHJRSd19q348PSj5wb474HopPVFYU72oxREIhTETbcCBUPWWfiobCwNBd = RenderSystem.getProjectionMatrixBuffer();
         m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR = RenderSystem.getProjectionType();
         float var11 = var3;
         float var10 = var2;
         ProjectionMatrix2 var9 = m$$ZdXKEwwlzZKS1giOzCgos1BM0gmuAN4YUfmTEja9yKymAxEYwt5pcvQACcvQQl8HKISaf4GSAKMXtyT33Nu5ADGjnILRDOs0v;
         GpuBufferSlice var22 = var9.set(var10, var11);
         ProjectionType var13 = ProjectionType.ORTHOGRAPHIC;
         GpuBufferSlice var12 = var22;
         RenderSystem.setProjectionMatrix(var12, var13);
         Matrix4f var23 = RenderSystem.getModelViewMatrix();
         Matrix4f var10001 = new Matrix4f();
         int var14 = (
               (((-1111118525 ^ protectionSeed + var0) >>> 7 | (-1111118525 ^ protectionSeed + var0) << 25) ^ var0) >>> 3
                  | (((-1111118525 ^ protectionSeed + var0) >>> 7 | (-1111118525 ^ protectionSeed + var0) << 25) ^ var0) << 29
            )
            ^ protectionSeed;
         float var18 = Float.intBitsToFloat(var14);
         float var17 = 0.0F;
         float var16 = 0.0F;
         Matrix4f var15 = var10001;
         Matrix4f var20 = var15.setTranslation(var16, var17, var18);
         Matrix4f var19 = var23;
         var19.set(var20);
      }
   }

   public static void m$$IGNoHTXImACgTr05srfTZa7z9RMAuMVIX9J2N7x2T7faSiFmSjpjVxFgvkIRKWtCw7T3GPA9EA2FK3nnp6XCwGgTdOWeFR0oX(int var0) {
      if (m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR != null
         && m$$qCZyJPX3UP1pJOnf3NOxGN9yvT104Zy4FS45le8dGHJRSd19q348PSj5wb474HopPVFYU72oxREIhTETbcCBUPWWfiobCwNBd != null) {
         ProjectionType var2 = m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR;
         GpuBufferSlice var1 = m$$qCZyJPX3UP1pJOnf3NOxGN9yvT104Zy4FS45le8dGHJRSd19q348PSj5wb474HopPVFYU72oxREIhTETbcCBUPWWfiobCwNBd;
         RenderSystem.setProjectionMatrix(var1, var2);
         Matrix4f var3 = RenderSystem.getModelViewMatrix();
         var3.identity();
         m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR = null;
         m$$qCZyJPX3UP1pJOnf3NOxGN9yvT104Zy4FS45le8dGHJRSd19q348PSj5wb474HopPVFYU72oxREIhTETbcCBUPWWfiobCwNBd = null;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      e[0] = "\u0007HD}[r\tA\u0003u\\iD@N4EQ\u0018Y\u000eC\ng\u000et\u0018}aM\u0003\u001f\"\\^tYU> bJYI\f@cU!g\u0006f{e(w0f_w>g)dSu(\u001b\"c\u0003R/HXA@h\u001fO\u0012C\u0000w=X#q\u0003U$F\ttszX\u0015\u0004ie- |0SV_/a9J{";
      e[1] = ".\r\"Qs@,\u0013k2x[3\u0016=La\u001d',1\u001ezD";
      e[2] = "\fy\\t2_\fyK(>P\u00162K6>E\u0011C\u001cog\u0001";
      e[3] = "6\u001b9sO86\u001b./C7,P.1C\"+!~n\u0010";
      e[4] = "Q\u007fo$t\u0005Zp~k\u001c\u0005T\u007fm";
      e[5] = int.class;
      f[5] = "java/lang/Integer";
      e[6] = float.class;
      f[6] = "java/lang/Float";
      e[7] = "W\u0014h_K$Y\u001d/WL?\u0014\u001cb\u0016g\bM4#^i}u\u001c\u0003\u0001N\fU\u0015\u0017Tls\f6\"Y[\u001aHF1F\u0017%X\u0002.dk\u000et\u0017 u`\u0004xF3X`\u0004b5!XC\u0018I\u0010\u0012uc\u001c\u007f\u0006/\no\u0002k\u0013-sh|\b\u0016.d\u0014\u0012N!\f^E-\u000e$q\u007fn.nH\u0003\u007fc";
      e[8] = long.class;
      f[8] = "java/lang/Long";
      e[9] = "+p\u0014O\fu)n],\u0007n6k\u000bU\u0000";
      e[10] = "B$Rl]/@:\u001b\u000fV4_?MvQ#";
      e[11] = "kWz+w\rkWmw{\u0002q\u001cmi{\u0017vm?5.U";
      e[12] = "Q l\u007fH\u001bQ {#D\u0014Kk{=D\u0001L\u001a)`\u0017E\u0007";
      e[13] = "\u0011b+b`s\u0018l(+#~\u001el<)>x\\o3*ky\u0000~h\u000b}i0x *hn!a//h";
      e[14] = "?\u0018\u0013F\u0002\u001d6\u0016\u0010\u000fA\u00100\u0016\u0004\r\\\u0016r\u0004\u0007\u001b\u001b\u00171\u0004P:\n\u001c8\u0012\f;\u0016\u0001(\u0012\u0013";
      e[15] = "\u001f\u000f>m\u0012\u0012\u001f\u000f)1\u001e\u001d\u0005D)/\u001e\b\u00025{sLMG";
      e[16] = void.class;
      f[16] = "java/lang/Void";
      e[17] = "\u0010&0\f\b\u001e\u0010&'P\u0004\u0011\nm'N\u0004\u0004\r\u001cw\u0013U";
      e[18] = "v*I\u001c\u0016;v*^@\u001a4la^^\u001a!k\u0010\t\u0007Ce<,QS\b!G{\u000b\u0004N";
      e[19] = "\f0g\u0003G\u001f\u0007?vL&\u0011\f4r\u0016";
      e[20] = "\u001ck\u0014\u001b,qDoC\u0016F/A*n\u0019:5{1j\u001c!'[V\u001f\u0000?7E.X\u001c,/'jM\u0004$#W?_I!N";
      e[21] = "\u0005k?yR/\u0003}9g;/VlG=\u00055U~<`A5\u0007\u0010yyC/Rk\u007foE1;";
      e[22] = "#1m\u007f%\u001e$qg \u0015\u0005q1=vy7 ql,\u0015[d4$sm\u001cx'<\u0011";
      e[23] = "\u001f(>\u001dkE\u0018h4B[^M(n\u00147l\u001ch>B[\u0000X-w\u0011#GD>os";
      e[24] = ";\u0012e-y:<RorI!i\u00125$%\u00138Sm}I\u007f|\u0017,!18`\u00044C";
      e[25] = "Ey\u0003!e\u001c\u00048R/^s<??\u0017?J\u0017$S\u001cc\u0018\u0006\u00071\u0002ax! \n=;\u0019E\u0007\t4/\u0019!\u0007T&\u0017z\t\u0019>{!x1\n\u0007-#E:y\u0004z\u0010L6 !<\u0012[!(3\u001a\u0006Z'\u0017_\f\u001aD8x\f<,OD\u0004\t\u001b\u000eg\u0016~?\u001d\u001eJ2\u0000\u001e\u007f\u001eQ\u0018\u000b.F`\u001fG>\u0017-#K\u0013}n}&X\u0001%\u0016::K\u0019G";
      e[26] = "PEWeviX\u0005J\u000b)(\u00129\u000fb0rGIZp}w*";
      e[27] = "C8J\"$\"D|\u001a|N2Gz>\u007f\"0NX\u001au1\u0018Cz\u0001y>]\u0014}\u0003c'&\u0012k\u0005}N";
      e[28] = "\u001c[~e\u001c\u0010\u001aMx{u\nNM`b\u0014\u0017S 8e\r\u0010K[>s\u000b\u000e\"";
      e[29] = "@eFBi`Zi\\\u001dT9Fw_\u001a8\u000b\u00111\u0001Mo\\\u0014w\u000f\u0013d\"\u00137\u0005LT";
      e[30] = "mZMOK\u001dj\u001e\u001d\u0011!\ri\u0018$\u000fF\u0000i\u000f\u0000\u0014F\u0004A\r\u0000\u000f@\u0012N\u0019\u0012\u001bL\u0018\u0004U\u001a\u000e_S=X\u001fNHb";
      e[31] = "z\u0012\u0003KG*zXE M}2??qC\u0003#\u0005#FI1}\n\u001fAU\u001fO:\u001alR\rp_\u0012]\u0012\u001dU:\u0003lN)w\u001b\u0000ic>[\u001aDAT,L[\u0002\u0019W:LR Em\u001aO!G{Tnc\u0002 JE\u0016E\u0012&pq\u000b{%\u0014Cz*[\u0004&\\s?`\u0018@\u001fn\u001b\u007f&\u007fZT5pY\u0006R\u0014(\u001eZ\u0005ENa!\u0003\u0001_CQ";
      e[32] = "\n-B\u001b\f.U+YPvz]>_M\u001aH\r{\u0003\u0016F\u001fJ>[DLfB~F*";
      e[33] = "xVw6B|p\u0016jX\u001d<;*/1\u0004goZz#Ib\u0002";
      e[34] = "<\u0019.BtC`GpS\u0017Z=]pY{hj\u001a/\u0000.?nZhE~DhLn[\u0017";
      e[35] = "i.\u0005\u000eZBan\u0018`\u0005\u0002+R]\t\u001cY~\"\b\u001bQ\\\u0013";
      e[36] = "\u007f=BcQ,w}_\r\u000em<A\u001ad\u00177h1OvZ2\u0005";
      e[37] = "\"$XD-H*dE*r\u000b`X\u0000CkS5(UQ&VX";
      e[38] = "Y\u0014h\u0007g1\u0018\u001a;\u0004\t>\u0004\u0005e\u0004e\fV@=R3[U\u0010y\u0001d+\u0000\u00024\u0004\tg\u0000\u0005g\u000ey2\u0012Hbc8=\u0012\u00074Z58R\u0010\u0005";
      e[39] = "+x\u0000'&Y,<PyL]/:ig+D/-M|+@\u0007/Mg-VBwWf2\u0017{zR&%&+#\u000b~0\u001c=7]bLL|v\u000f}6@&4\u000e\u001d";
      e[40] = "t1\u001df\\\u0019suM86\tpst&Q\u0004pdP=Q\u0000A~T16\u000fx5O \f\u0019lcS\\";
      e[41] = "tPI\u000b89rFO\u0015Q9'Wm\n8$1OX\f0%,+\r\u0019- '[X\u000b`%J\u0017X\f3/:BJA6BvBM\u0012<2#P\u0000\u0017Q|1SJ\u0019*z'UTp";
      e[42] = "-v5\u0015urtr/\u0018E(yp0\u0014)\u001a.7oM}Mx4n\u000f&1$j0\u001eE";
      e[43] = "Uo3x+O]/.\u0016t\f\u0016\u0013k\u007fmTBc>m Q/";
      e[44] = "dHy:{{b^\u007f$\u0012{7O\u0001}{|8^q(i1=3=(nb7Ch:#gZ\u000fh=pm*Zzpu\u0000fZ}#\u007fp3H0&\u0012<3Oc,bi!\u0002fA.i&Ql1{{kT\u0001}{|8^q(i1=3=(nb7Ch:#gZ\u000fh=pm*Zzpu\u0000fZ}#\u007fp3H0&\u0012<3Oc,bi!\u0002fA.i&Ql1{{kT\u0001}{|8^q(i1=3=(nb7Ch:#gZ\u000fh=pm*Zzpu\u0000fZ}#\u007fp3H0&\u0012>!Kz(i87MdA";
   }

   static {
      long[] var18 = new long[]{
         -5102243149095795424L,
         6718376406261458614L,
         4722218830799554590L,
         -6788180203430145676L,
         9223084074441812132L,
         -2508197749391514537L,
         -2199235514674784999L,
         7822740886086940172L,
         5908397862566079305L,
         -2977914006733496797L,
         5266108532481188803L,
         2207135516412306149L,
         5482476655308360688L,
         -3187890824931706550L,
         -6889598630603692346L,
         -1157016822937685887L,
         -8432741564221851769L,
         -23557666368693142L,
         -9213718157599142118L,
         -3807712748727617129L,
         -4146408956384042903L,
         -8764394271120888624L,
         -8803724372889794188L,
         135051641281631862L,
         -7369139388819976587L,
         -2715925416988895864L,
         1735206250609834655L,
         -8931218085166884959L
      };
      c = var18;
      Integer[] var19 = new Integer[28];
      d = var19;
      Object[] var20 = new Object[]{
         "\u0007HD}[r\tA\u0003u\\iD@N4EQ\u0018Y\u000eC\ng\u000et\u0018}aM\u0003\u001f\"\\^tYU> bJYI\f@cU!g\u0006f{e(w0f_w>g)dSu(\u001b\"c\u0003R/HXA@h\u001fO\u0012C\u0000w=X#q\u0003U$F\ttszX\u0015\u0004ie- |0SV_/a9J{",
         ".\r\"Qs@,\u0013k2x[3\u0016=La\u001d',1\u001ezD",
         "\fy\\t2_\fyK(>P\u00162K6>E\u0011C\u001cog\u0001",
         "6\u001b9sO86\u001b./C7,P.1C\"+!~n\u0010",
         "Q\u007fo$t\u0005Zp~k\u001c\u0005T\u007fm",
         int.class,
         float.class,
         "W\u0014h_K$Y\u001d/WL?\u0014\u001cb\u0016g\bM4#^i}u\u001c\u0003\u0001N\fU\u0015\u0017Tls\f6\"Y[\u001aHF1F\u0017%X\u0002.dk\u000et\u0017 u`\u0004xF3X`\u0004b5!XC\u0018I\u0010\u0012uc\u001c\u007f\u0006/\no\u0002k\u0013-sh|\b\u0016.d\u0014\u0012N!\f^E-\u000e$q\u007fn.nH\u0003\u007fc",
         long.class,
         "+p\u0014O\fu)n],\u0007n6k\u000bU\u0000",
         "B$Rl]/@:\u001b\u000fV4_?MvQ#",
         "kWz+w\rkWmw{\u0002q\u001cmi{\u0017vm?5.U",
         "Q l\u007fH\u001bQ {#D\u0014Kk{=D\u0001L\u001a)`\u0017E\u0007",
         "\u0011b+b`s\u0018l(+#~\u001el<)>x\\o3*ky\u0000~h\u000b}i0x *hn!a//h",
         "?\u0018\u0013F\u0002\u001d6\u0016\u0010\u000fA\u00100\u0016\u0004\r\\\u0016r\u0004\u0007\u001b\u001b\u00171\u0004P:\n\u001c8\u0012\f;\u0016\u0001(\u0012\u0013",
         "\u001f\u000f>m\u0012\u0012\u001f\u000f)1\u001e\u001d\u0005D)/\u001e\b\u00025{sLMG",
         void.class,
         "\u0010&0\f\b\u001e\u0010&'P\u0004\u0011\nm'N\u0004\u0004\r\u001cw\u0013U",
         "v*I\u001c\u0016;v*^@\u001a4la^^\u001a!k\u0010\t\u0007Ce<,QS\b!G{\u000b\u0004N",
         "\f0g\u0003G\u001f\u0007?vL&\u0011\f4r\u0016",
         "\u001ck\u0014\u001b,qDoC\u0016F/A*n\u0019:5{1j\u001c!'[V\u001f\u0000?7E.X\u001c,/'jM\u0004$#W?_I!N",
         "\u0005k?yR/\u0003}9g;/VlG=\u00055U~<`A5\u0007\u0010yyC/Rk\u007foE1;",
         "#1m\u007f%\u001e$qg \u0015\u0005q1=vy7 ql,\u0015[d4$sm\u001cx'<\u0011",
         "\u001f(>\u001dkE\u0018h4B[^M(n\u00147l\u001ch>B[\u0000X-w\u0011#GD>os",
         ";\u0012e-y:<RorI!i\u00125$%\u00138Sm}I\u007f|\u0017,!18`\u00044C",
         "Ey\u0003!e\u001c\u00048R/^s<??\u0017?J\u0017$S\u001cc\u0018\u0006\u00071\u0002ax! \n=;\u0019E\u0007\t4/\u0019!\u0007T&\u0017z\t\u0019>{!x1\n\u0007-#E:y\u0004z\u0010L6 !<\u0012[!(3\u001a\u0006Z'\u0017_\f\u001aD8x\f<,OD\u0004\t\u001b\u000eg\u0016~?\u001d\u001eJ2\u0000\u001e\u007f\u001eQ\u0018\u000b.F`\u001fG>\u0017-#K\u0013}n}&X\u0001%\u0016::K\u0019G",
         "PEWeviX\u0005J\u000b)(\u00129\u000fb0rGIZp}w*",
         "C8J\"$\"D|\u001a|N2Gz>\u007f\"0NX\u001au1\u0018Cz\u0001y>]\u0014}\u0003c'&\u0012k\u0005}N",
         "\u001c[~e\u001c\u0010\u001aMx{u\nNM`b\u0014\u0017S 8e\r\u0010K[>s\u000b\u000e\"",
         "@eFBi`Zi\\\u001dT9Fw_\u001a8\u000b\u00111\u0001Mo\\\u0014w\u000f\u0013d\"\u00137\u0005LT",
         "mZMOK\u001dj\u001e\u001d\u0011!\ri\u0018$\u000fF\u0000i\u000f\u0000\u0014F\u0004A\r\u0000\u000f@\u0012N\u0019\u0012\u001bL\u0018\u0004U\u001a\u000e_S=X\u001fNHb",
         "z\u0012\u0003KG*zXE M}2??qC\u0003#\u0005#FI1}\n\u001fAU\u001fO:\u001alR\rp_\u0012]\u0012\u001dU:\u0003lN)w\u001b\u0000ic>[\u001aDAT,L[\u0002\u0019W:LR Em\u001aO!G{Tnc\u0002 JE\u0016E\u0012&pq\u000b{%\u0014Cz*[\u0004&\\s?`\u0018@\u001fn\u001b\u007f&\u007fZT5pY\u0006R\u0014(\u001eZ\u0005ENa!\u0003\u0001_CQ",
         "\n-B\u001b\f.U+YPvz]>_M\u001aH\r{\u0003\u0016F\u001fJ>[DLfB~F*",
         "xVw6B|p\u0016jX\u001d<;*/1\u0004goZz#Ib\u0002",
         "<\u0019.BtC`GpS\u0017Z=]pY{hj\u001a/\u0000.?nZhE~DhLn[\u0017",
         "i.\u0005\u000eZBan\u0018`\u0005\u0002+R]\t\u001cY~\"\b\u001bQ\\\u0013",
         "\u007f=BcQ,w}_\r\u000em<A\u001ad\u00177h1OvZ2\u0005",
         "\"$XD-H*dE*r\u000b`X\u0000CkS5(UQ&VX",
         "Y\u0014h\u0007g1\u0018\u001a;\u0004\t>\u0004\u0005e\u0004e\fV@=R3[U\u0010y\u0001d+\u0000\u00024\u0004\tg\u0000\u0005g\u000ey2\u0012Hbc8=\u0012\u00074Z58R\u0010\u0005",
         "+x\u0000'&Y,<PyL]/:ig+D/-M|+@\u0007/Mg-VBwWf2\u0017{zR&%&+#\u000b~0\u001c=7]bLL|v\u000f}6@&4\u000e\u001d",
         "t1\u001df\\\u0019suM86\tpst&Q\u0004pdP=Q\u0000A~T16\u000fx5O \f\u0019lcS\\",
         "tPI\u000b89rFO\u0015Q9'Wm\n8$1OX\f0%,+\r\u0019- '[X\u000b`%J\u0017X\f3/:BJA6BvBM\u0012<2#P\u0000\u0017Q|1SJ\u0019*z'UTp",
         "-v5\u0015urtr/\u0018E(yp0\u0014)\u001a.7oM}Mx4n\u000f&1$j0\u001eE",
         "Uo3x+O]/.\u0016t\f\u0016\u0013k\u007fmTBc>m Q/",
         "dHy:{{b^\u007f$\u0012{7O\u0001}{|8^q(i1=3=(nb7Ch:#gZ\u000fh=pm*Zzpu\u0000fZ}#\u007fp3H0&\u0012<3Oc,bi!\u0002fA.i&Ql1{{kT\u0001}{|8^q(i1=3=(nb7Ch:#gZ\u000fh=pm*Zzpu\u0000fZ}#\u007fp3H0&\u0012<3Oc,bi!\u0002fA.i&Ql1{{kT\u0001}{|8^q(i1=3=(nb7Ch:#gZ\u000fh=pm*Zzpu\u0000fZ}#\u007fp3H0&\u0012>!Kz(i87MdA"
      };
      e = var20;
      String[] var21 = new String[45];
      var21[5] = "java/lang/Integer";
      var21[6] = "java/lang/Float";
      var21[8] = "java/lang/Long";
      var21[16] = "java/lang/Void";
      f = var21;
      String var12 = "gui_mio";
      int var16 = 1148846080;
      int var17 = 1177280512;
      m$$ZdXKEwwlzZKS1giOzCgos1BM0gmuAN4YUfmTEja9yKymAxEYwt5pcvQACcvQQl8HKISaf4GSAKMXtyT33Nu5ADGjnILRDOs0v = new ProjectionMatrix2(
         var12, 1000.0F, 11000.0F, true
      );
   }
}
