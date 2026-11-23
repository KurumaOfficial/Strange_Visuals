package me.mioclient;

import java.awt.Color;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.DiffuseLighting.Type;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.crash.CrashException;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class PlayerModelModule extends MioType1768 {
   public static boolean m$$EkhduU1Nnc3GlypqtIzIjZhziw5qIJyVrbw7gpS46FUC1DFFnDEjfRlFczx3NxYGDbAzfbRkMFql86Dq379yu0bdk56tvgRuY = false;
   private static int protectionSeed = -410919230;
   private static final String g = "PlayerModel";
   private static final long[] h;
   private static final Integer[] m;
   private static final long[] n;
   private static final Long[] q;
   private static final Object[] r;
   private static final String[] w;

   public PlayerModelModule() {
      super(g);
      MioType1372 var1 = new MioType1372(this);
      var1.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(this, -294610118);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1) {
      GameRenderer var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var6 = var5.getCamera();
      if (var6.getCameraPos() != null) {
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Quaternionf var10000 = new Quaternionf();
         int var7 = 1078530011;
         float var9 = (float) Math.PI;
         Quaternionf var8 = var10000;
         Quaternionf var3 = var8.rotateZ(var9);
         ClientPlayerEntity var10 = var2;
         float var10003 = ((Entity)var10).getHeight();
         int var11 = 1073741824;
         Vector3f var4 = new Vector3f(0.0F, var10003 / 2.0F, 0.0F);
         int var12 = 1103626240;
         int var13 = 1109393408;
         int var14 = 1108082688;
         ClientPlayerEntity var21 = var2;
         Quaternionf var20 = var3;
         Vector3f var19 = var4;
         float var18 = 35.0F;
         float var17 = 40.0F;
         float var16 = 25.0F;
         MatrixStack var15 = var1;
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var15, var16, var17, var18, var19, var20, (LivingEntity)var21
         );
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, float var1, float var2, float var3, Vector3f var4, Quaternionf var5, LivingEntity var6
   ) {
      MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud, Color.black
      );
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
      MioType0590.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
      MatrixStack var11 = var0;
      var11.push();
      double var10001 = var1;
      double var10002 = var2;
      long var12 = 4632233691727265792L;
      double var19 = 50.0;
      double var17 = var10002;
      double var15 = var10001;
      MatrixStack var14 = var0;
      var14.translate(var15, var17, var19);
      float var24 = -var3;
      float var23 = var3;
      float var22 = var3;
      MatrixStack var21 = var0;
      var21.scale(var22, var23, var24);
      float var28 = var4.z;
      float var27 = var4.y;
      float var26 = var4.x;
      MatrixStack var25 = var0;
      var25.translate(var26, var27, var28);
      Quaternionf var30 = var5;
      MatrixStack var29 = var0;
      var29.multiply(var30);
      GameRenderer var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      DiffuseLighting var10000 = var31.getDiffuseLighting();
      Type var33 = Type.ENTITY_IN_UI;
      DiffuseLighting var32 = var10000;
      var32.setShaderLights(var33);
      GameRenderer var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      OrderedRenderCommandQueueImpl var7 = var34.getEntityRenderCommandQueue();
      GameRenderer var35 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      CameraRenderState var8 = var35.getEntityRenderStates().cameraRenderState;
      MinecraftClient var36 = MinecraftClient.getInstance();
      EntityRenderManager var9 = var36.getEntityRenderDispatcher();
      float var39 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      LivingEntity var38 = var6;
      EntityRenderManager var37 = var9;
      EntityRenderState var10 = var37.getAndUpdateRenderState((Entity)var38, var39);
      List var40 = var10.shadowPieces;
      var40.clear();
      OrderedRenderCommandQueueImpl var51 = var7;
      MatrixStack var50 = var0;
      double var48 = 0.0;
      double var46 = 0.0;
      double var44 = 0.0;
      CameraRenderState var43 = var8;
      EntityRenderState var42 = var10;
      EntityRenderManager var41 = var9;
      var41.render(var42, var43, var44, var46, var48, var50, (OrderedRenderCommandQueue)var51);
      MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
         .m$$xAIpKq2CGe0lthao1l5QDgMYrcu1p6oROgELnJf3O7AOrpBVMR436RiXjTSwO6wkb08ZCEEBzGpSB9DuWtzF3vE9WgfhRNyrs();
      MatrixStack var52 = var0;
      var52.pop();
      GameRenderer var53 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      var10000 = var53.getDiffuseLighting();
      Type var55 = Type.ITEMS_FLAT;
      DiffuseLighting var54 = var10000;
      var54.setShaderLights(var55);
      MioType0590.m$$oU6rW46BilUwU9lCzWtCLANi7QjCwv2E9Xdeg2PGSdPg3kkI7V0YNHarEoSKhfjXBa5XVgTnxWnM8PJwDESVtawDKjYQSzDA3();
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
      MioType0910.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
   }

   @Override
   public float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW() {
      float[] var10000 = new float[2];
      int var1 = 1112014848;
      var10000[0] = 50.0F;
      int var2 = 1117782016;
      var10000[1] = 80.0F;
      return var10000;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -2435842495288812164L,
         -3689837689938293523L,
         -349507332253319363L,
         6965482702837853299L,
         8454528601140568959L,
         -3110037549577363799L,
         2609601689316452681L,
         3064393164375798826L,
         -6475195426204928730L,
         -7421219125625787547L,
         -9215364529833875125L,
         451248459560319038L,
         439429421241495588L,
         -3406982865182765315L,
         -7553280649042963920L,
         893414821885577455L,
         4156167474356301501L,
         -6047594256242195078L,
         6945459884101401159L,
         563479487538197651L,
         -5101282542009184517L,
         -2867725845310074139L,
         1806485261853303974L,
         -6308654418155614205L,
         -8184855460834759009L,
         8630538703211205409L,
         7690947280586349653L,
         -1638999275129281718L,
         -4309949216839736136L,
         -9041433905546295915L,
         816181284737103097L,
         -1505076968174206378L,
         -5606773446609105275L,
         -5969023341712322188L,
         -3913069889326940557L,
         7934969634923835904L,
         5142771223007179164L
      };
      h = var0;
      Integer[] var1 = new Integer[37];
      m = var1;
      long[] var2 = new long[]{8163801854255924930L, 606271321230713843L, 3732425840353295707L, 4274011935002759299L};
      n = var2;
      Long[] var3 = new Long[4];
      q = var3;
      Object[] var4 = new Object[]{
         "\u0014SZ\"@3\u0014SM~L<\u000e\u0018M`L)\ti\u001d<\u0015",
         "\u0018l7\"\u000e\u0007\u0018l ~\u0002\b\u0002' `\u0002\u001d\u0005Vp<[J\u0015e\"\u007f\u00101G8q;W",
         void.class,
         "\f\u0001gtB \f\u0001p(N/\u0016Jp6N:\u0011;'o\u0017~",
         float.class,
         "1W6\n5f1W!V9i+\u001c!H9|,mq\u0015h",
         "\u000e^bk \u0013\u000e^u7,\u001c\u0014\u0015u),\t\u0013d.|u",
         "`Y&g\r)`Y1;\u0001&z\u00121%\u00013}ccyPq9",
         "RbQtOQRbF(C^H)F6CKOX\u0014h\u0012\u000f\t",
         double.class,
         "\u0004ogWed\u0004op\u000bik\u001e$p\u0015i~\u0019U\"H>8S",
         "enMs  enZ/,/\u007f%Z1,:xT\u000ehz",
         "0$T`'\u00020$C<+\r*oC\"+\u0018-\u001e\u0011\u007f|^f",
         "\u0000\u001e\u000e H\u0019\u001e\u0016\u0014o*\u0005\u0019\u000b",
         "A\u0016gxI=A\u0016p$E2[]p:E'\\,\"d\u001dc",
         "wY\t7\u001d\u0000uG@H\u0002\u000elN\u001cw\u001e\u0000vM\r",
         "\\3!@ByW<0\u000f(zC0;D",
         long.class,
         "CU\f:\u001eRCU\u001bf\u0012]Y\u001e\u001bx\u0012H^oI%E\r\u001c",
         "O\u0003KB\u001bwM\u001d\u0002=\u0004yT\u0014^\u0002\u0018wN\u0017",
         "XJ\u000eJ\u001a8SE\u001f\u0005r8]J\f",
         int.class,
         "Xc4W+aXc#\u000b'nB(#\u0015'{EYtH~<",
         "\u0000uw\b,\n\u0000u`T \u0005\u001a>`J \u0010\u001dO1\u0012r",
         "\u0002\u0011){\u0013[\u0002\u0011>'\u001fT\u0018Z>9\u001fA\u001f+jaH",
         "\u0004cGaI~\nj\u0000iNeGkM(ut<c-jXa\u001frZHeZ\u001cp\u0006Zn'\u0005W+o\u0017@Q>\b]XP _\u001cTp'\nW\u0006dS\u007f&>&iEW1I\u001adip\u0006E?ZNy\\7\u0010jzr\"\u007f^aoX\u001cNZfzC/\u007f>vJs&J\u0018m\u0015V3l\u001f<\u0011",
         "4eUja<6{\u001c\u0012n0/x@wm",
         "C\u0017\u00123JnC\u0017\u0005oFaY\\\u0005qFt^-W.\u0017>",
         "k;\u0004P&\u001fe2CX!\u0004(3\u000e\u0019\n3q\u001bOQ\u0004FI3o\u000e#7i:{[\u0001H0\u0019NV6!ti]Iz\u001ed-Bk\u00065H8Lz\r?Di_W\r?^\u001aMW.#u?~z\u000e'C)C\u0005\u00029W<A|\u0005G49Bky)r\u000e`Q(\u00162\u000b\u001dp\u0003\u0015Rgop\u000e",
         "\u007f\n9\u0011]Zt\u0005(^<T\u007f\u000e,\u0004",
         "2 {~F\u001d%:lj \u00049${gM,^bnpK\u001cg4(*\u001a~2 {~F\u001d%:lj ",
         ";c\u0004\u0006VXe%[x\tH|=\u0005\u0014;\u001a9eYDl\u001c18R@\n\u001c}0[xU[03]\u001d\u0015O{0b",
         "u.JFy:t,CZ\u0019`\"lCCuRs.\u001f\u001d'\u0005ulHO{<#*\u0012\u001e\u0019?3{HF iu!\u0019$#y${A\u001du?~*#\u001dg5!/F]s~\"\u0010",
         "\u007f\"z\u0002V\u0001 a4B+\n.g&XG8z&x\u0006+S9|6ZR\u0010*v'?",
         "]i7YrBUw=Q\u000b\u001bVzMRw\u0001laIWl\u0013L\u0006jK4F@~~MeA0<{X`\u0018\tj=\u00021z",
         "5,+|Wlv?!m2pd*,k^B6l}3\f\u00154gu3\\)il>22+4n<tKwlk&\f\fst/6p\tq5,L2Thp,07V)sVrjOls*wh\u000eo\tlrePu6mplL\u00156ksnM-f1pl2,wf\"3Wlc-!\f",
         "\r8lT\u0012A_ntB*\u001aP{lXF(\u0002==\u0006\u0010\u007f\rz7\u000fI\u000eX:j\u0002*",
         "\u001a/G\u000eo^El\tN\u0012UKj\u001bT~g\u001f+F\n\u0012\f\u001f*FN|S\\d\u00063",
         "\u0001\u0011X\u000b&\u001aSG@\u001d\u001eA\\RX\u0007rs\u000e\u0017\u0001Y\"$\n\u0010^\u001e$YTV\u0001`",
         "N\u000b\u001f}jAR\u001f\u0017c\u000e_M\u001d\u001e\u007fbm\u001fXG%0:OY\u0004xnJR\u0018\u0005g\u000e",
         "<@\u0016e\fKlW\u001bihBiG\u0019th\u0010s\u001a\u001e1\rPgQ\u001d\u000e",
         "Lje|WoAqf;jVjo\bU\u000boAtd^W=PW\u0006@U]wp=\u007f\u000f<\u0013W>v\u001b<wWcd#__I\t9\u0015]gZ0o\u0017`l)38$i`p\u0016~&~wx\u0004X2\u007fqGhN.an(;~\u0018j\u0012T>Y:B@.\b_*odP)=*tN[\u0019\u0004\u0001kQff`\u000bzT~Yi\u0012;\u0012g!}\u0014j\u0015\u0017",
         " \u000e]\n1-c\u001dW\u001bT1q\bZ\u001d8\u0003#N\u000bEkT-\u0004K\u0005$i L\u0001JTn`\u001fQ\u0018m8&E\u0000zie%KTF4nnJ:",
         "yw~Xr-xb)@\u0019+{w Au\u0019/4~\u0016#N,w+M{wz1q\u001c\u0019",
         "\u0019\f?\u0016\u001c)\u0018\u000e6\n|sNN6\u0013\u0010A\u0019\bgLC\u0016J]hO\u0000'YS<\u001b|/]\u00028K\u0019oII;t",
         ">,:\u0002}&?.3\u001e\u001d|in3\u0007qN>(bX!\u0019:t.\u0019ge?vo\u001a\u001d'bo*\u001aa\"`.)`#\u007fyk)\u001c&}8hSYc)j-6\u0019wbi\u0012",
         "1:[~0\u000208RbPXfxR{<j1>\u0003$k=2z\u0002roXrnIqP",
         "#H\rttTq\u001e\u0015bL\u000f~\u000b\rx =*FQ&|j}\u001d\fz(\u0011a\t\u0004dL",
         "\u001d\u00183(L\u000eN\u0001i=<\u001b\u0010\u0019=\b]\u0003\f#5\u000e[\u0002\u001d\u001b?BW\u0010\b\u000em&]\u0001\r\u0016R|Z\u0002\u000e\u0005.yXC\r\u007f",
         "T\"*`\u001f8\b\")pg&\u0018d\nZ6(fu0F\u0001\"T+?z\u0006>z\u0019\u000f\u007f+9h&jw\u001ayx\u0003\u000ff+%L!.e.\b[\r/!\u0006?I\u001ang^<_\u001agE\u0002\u0006\u007f\u0019\u0014\"<?\u000b57E\r.s\u0013'C7\u001an-\u0010q\u0004\u0011O\r1C\u001b\u0018Z6-%X\u0005~)\u0013\u001a]}]*6%\\\u007fT6V \u001b(_*ov]r\u000eHlf\f(Vq: Vy4r*q\f!\r$l+]CUu=*\u001fr[&n{g/L!3|\u00048V6'\u001a\u00062\b+=d[#Y/V#\u0019sZw3c\r8YH",
         "VFj\u0019\u001f#WDc\u0005\u007fy\u0001\u0004c\u001c\u0013KVB2CN\u001cU\u00063\u0015@y\u0015\u0012x\u0016\u007f",
         "eje<3\u0003dhl SY2(l9?ken=fn<e(g51\u00053n=dS\u0006#?g<jPee6^i@4?ng?\u0006nn\fg-\f1ki'9G2T",
         "Oni#M,\u001d8q5uw\u0012-i/\u0019E@k8qM\u0012\u0014610\u001fu\u001e)4\"u"
      };
      r = var4;
      String[] var5 = new String[53];
      var5[2] = "java/lang/Void";
      var5[4] = "java/lang/Float";
      var5[9] = "java/lang/Double";
      var5[17] = "java/lang/Long";
      var5[21] = "java/lang/Integer";
      w = var5;
   }
}
