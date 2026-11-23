package me.mioclient;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public record MioType0817(Vec3d a, Vec3d b) {
   private static int protectionSeed = 654945;
   private static final long[] recordAuxiliary_a;
   private static final Integer[] recordAuxiliary_b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   static MioType0817 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      PlayerEntity var0, Vec3d var1, Box var2
   ) {
      PlayerEntity var4 = var0;
      EntityPose var6 = ((Entity)var4).getPose();
      PlayerEntity var5 = var0;
      double var10002 = ((Entity)var5).getEyeHeight(var6);
      double var12 = 0.0;
      double var10 = var10002;
      double var8 = 0.0;
      Vec3d var7 = var1;
      Vec3d var3 = var7.add(var8, var10, var12);
      return new MioType0817(var1, var3);
   }

   static MioType0817 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      PlayerEntity var0, Vec3d var1, Box var2
   ) {
      long var4 = b(19095, 880420378998877135L);
      double var10002 = Double.longBitsToDouble(var4);
      double var11 = 0.0;
      double var9 = var10002;
      double var7 = 0.0;
      Vec3d var6 = var1;
      var1 = var6.add(var7, var9, var11);
      PlayerEntity var13 = var0;
      EntityPose var15 = ((Entity)var13).getPose();
      PlayerEntity var14 = var0;
      float var25 = ((Entity)var14).getEyeHeight(var15);
      int var16 = -415056174 ^ protectionSeed;
      var10002 = var25 - Float.intBitsToFloat(var16);
      double var22 = 0.0;
      double var20 = var10002;
      double var18 = 0.0;
      Vec3d var17 = var1;
      Vec3d var3 = var17.add(var18, var20, var22);
      return new MioType0817(var1, var3);
   }

   static MioType0817 m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      PlayerEntity var0, Vec3d var1, Box var2, int var3
   ) {
      PlayerEntity var9 = var0;
      Direction var4 = ((LivingEntity)var9).getSleepingDirection();
      PlayerEntity var10 = var0;
      BlockPos var5 = ((Entity)var10).getBlockPos();
      BlockPos var11 = var5;
      Vec3d var10000 = var11.toCenterPos();
      long var12 = b(12488, 3871368369238921623L);
      double var16 = Double.longBitsToDouble(var12);
      Direction var15 = var4;
      Vec3d var14 = var10000;
      Vec3d var6 = var14.offset(var15, var16);
      long var18 = b(13197, 4276519882622849748L);
      double var10002 = Double.longBitsToDouble(var18);
      double var25 = 0.0;
      double var23 = var10002;
      double var21 = 0.0;
      Vec3d var20 = var6;
      Vec3d var7 = var20.add(var21, var23, var25);
      Direction var27 = var4;
      Direction var10001 = var27.getOpposite();
      long var28 = b(14723, 885444728904669407L);
      double var32 = Double.longBitsToDouble(var28);
      Direction var31 = var10001;
      Vec3d var30 = var7;
      Vec3d var8 = var30.offset(var31, var32);
      return new MioType0817(var8, var7);
   }

   static MioType0817 m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
      PlayerEntity var0, Vec3d var1, Box var2, int var3
   ) {
      Box var13 = var2;
      double var10000 = var13.getLengthX();
      Box var14 = var2;
      double var17 = var14.getLengthZ();
      double var15 = var10000;
      double var4 = Math.hypot(var15, var17);
      float var98 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      float var21 = var0.bodyYaw;
      float var20 = var0.lastBodyYaw;
      float var19 = var98;
      float var6 = MathHelper.lerp(var19, var20, var21);
      PlayerEntity var22 = var0;
      float var99;
      if (((Entity)var22).isCrawling()) {
         float var24 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
         PlayerEntity var23 = var0;
         var99 = ((LivingEntity)var23).getLeaningPitch(var24);
      } else {
         float var26 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
         PlayerEntity var25 = var0;
         var99 = ((Entity)var25).getPitch(var26);
      }

      float var7 = var99;
      float var29 = var6;
      float var28 = var7;
      PlayerEntity var27 = var0;
      Vec3d var8 = ((Entity)var27).getRotationVector(var28, var29);
      float var32 = var6;
      float var31 = 0.0F;
      PlayerEntity var30 = var0;
      Vec3d var9 = ((Entity)var30).getRotationVector(var31, var32);
      int var33 = (-1335520954 ^ var3 << 3) + (protectionSeed >>> 8) ^ var3;
      int var34 = Integer.reverse(var33) - protectionSeed;
      float var10 = var7 / Float.intBitsToFloat(var34);
      PlayerEntity var35 = var0;
      if (((LivingEntity)var35).isGliding()) {
         int var36 = (((-955014036 ^ protectionSeed << 4) + var3 >>> 5 | (-955014036 ^ protectionSeed << 4) + var3 << 27) ^ var3 >>> 8) - protectionSeed;
         float var100 = Float.intBitsToFloat(var36);
         float var37 = var10;
         float var101 = var100 - Math.abs(var37);
         int var38 = (int)(b(4022, 1894197404052713195L) ^ protectionSeed << 8 ^ var3 >>> 8);
         float var39 = var101 * Float.intBitsToFloat(var38);
         float var102 = -Math.abs(var39);
         int var40 = (((1933574429 ^ protectionSeed << 1) + var3 >>> 15 | (1933574429 ^ protectionSeed << 1) + var3 << 17) ^ var3 >>> 4) - protectionSeed;
         float var11 = var102 * Float.intBitsToFloat(var40);
         Vec3d var42 = var8;
         Vec3d var41 = var1;
         Vec3d var103 = var41.add(var42);
         int var43 = 603488486;
         int var10002 = (Integer.reverseBytes(var43) ^ var3 - 37) + 43 << 16;
         int var44 = 603488486;
         int var45 = (var10002 | (Integer.reverseBytes(var44) ^ var3 - 37) + 43 >>> 16) ^ protectionSeed + 41;
         int var46 = Integer.reverse(var45) - 37;
         double var48 = Float.intBitsToFloat(var46) * var10;
         Vec3d var47 = var9;
         Vec3d var51 = var47.multiply(var48);
         Vec3d var50 = var103;
         Vec3d var104 = var50.add(var51);
         double var108 = var11;
         double var57 = 0.0;
         double var55 = var108;
         double var53 = 0.0;
         Vec3d var52 = var104;
         var1 = var52.add(var53, var55, var57);
      }

      double var60 = -var4;
      Vec3d var59 = var8;
      Vec3d var63 = var59.multiply(var60);
      Vec3d var62 = var1;
      Vec3d var105 = var62.add(var63);
      Box var64 = var2;
      double var109 = var64.getLengthY() * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      double var70 = 0.0;
      double var68 = var109;
      double var66 = 0.0;
      Vec3d var65 = var105;
      Vec3d var106 = var65.add(var66, var68, var70);
      long var72 = b(4391, 7998087268986810483L);
      double var75 = Double.longBitsToDouble(var72) * var10;
      Vec3d var74 = var9;
      Vec3d var78 = var74.multiply(var75);
      Vec3d var77 = var106;
      Vec3d var107 = var77.add(var78);
      var109 = var10;
      long var79 = b(22555, 8946658317134903616L);
      double var81 = var109 * Double.longBitsToDouble(var79);
      var109 = -Math.abs(var81);
      double var88 = 0.0;
      double var86 = var109;
      double var84 = 0.0;
      Vec3d var83 = var107;
      Vec3d var97 = var83.add(var84, var86, var88);
      long var90 = b(18438, 4574559341119318360L);
      double var93 = var4 * Double.longBitsToDouble(var90);
      Vec3d var92 = var8;
      Vec3d var96 = var92.multiply(var93);
      Vec3d var95 = var97;
      Vec3d var12 = var95.add(var96);
      return new MioType0817(var97, var12);
   }

   public Vec3d m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw(int var1) {
      return this.a;
   }

   public Vec3d m$$YQqCDx0AbD8qG86xFt4qrYtaIRdQCguOhmAP9ol0I0xMvU3q16FxJQdBYz0qfKXE7TagtW3gYhn0Ssap4bVWylLPdXK0HZIui(int var1) {
      return this.b;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 24924) & 32767;
      if (d[var3] == null) {
         d[var3] = c[var3] ^ var1;
      }

      return d[var3];
   }

   private static void recordAuxiliaryMethod_a() {
      e[0] = "jI*D\nYd@mL\rB)A \r&upiaE(\u0000HAA\u001a\u000fqhHUO-\u000e1k`B\u001agu\u001bs]VXe_l\u007f*sIJbn!yE\u001bqC!y_hcC\u0002etMPn\"aB[m\u0011.\u007fVNoh)\u00015Kl\u007fUos|NE\u0004P3y3d/SS\u0015Ad\"";
      e[1] = long.class;
      f[1] = "java/lang/Long";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = "\r\u000b\u0010\u0017Js\r\u000b\u0007KF|\u0017@\u0007UFi\u00101U\u000f\u0012-";
      e[4] = "&}+U}\u0011&}<\tq\u001e<6<\u0017q\u000b;GkK%H";
      e[5] = "%2VG\u0006\u0015.=G\bn\u0015 2T";
      e[6] = float.class;
      f[6] = "java/lang/Float";
      e[7] = "\u000ff\u000f=b\u0007\u000ff\u0018an\b\u0015-\u0018\u007fn\u001d\u0012\\I'<";
      e[8] = double.class;
      f[8] = "java/lang/Double";
      e[9] = "p\\\u00076j|{S\u0016y\u0000\u007fo_\u001d2";
      e[10] = boolean.class;
      f[10] = "java/lang/Boolean";
      e[11] = "$b\u0018\u0013XH$b\u000fOTG>)\u000fQTR9X_\b\u0006\u0013";
      e[12] = "ZT\\\u0003?|Q[ML\\qD]";
      e[13] = "7n\u0017\u0016\u001ez<a\u0006Yyx)j\u0006\u0012B";
      e[14] = "\u00154i});\u00154~!%4\u000f\u007f~?%!\b\u000e/`|";
      e[15] = "u|#D|\u0005u|4\u0018p\no74\u0006p\u001fhFeY$\\";
      e[16] = "4b\"`\f|4b5<\u0000s.)5\"\u0000f)Xd}R-";
      e[17] = "Q\u0001d?\u0001GZ\u000eup`IQ\u0005q*";
      e[18] = "6#R}\u0019\u000e}2I\u007f\"Ua%S|Ng2a\t'\"\fn3X!LY<iC\u001b\u001eRf2\tuK\u0000<)3";
      e[19] = "ks:\u001e\u0011\u007f b!\u001c*$<u;\u001fF\u0016k5fA\u0017A;`>\u001c\u0016/7sk\u001c*";
      e[20] = ":\u007f%`G$7\"!q\u007f{g>y\u007f\u0013I3|%#N\u001e6 ssEpcr)h\u007f\"h(r\"\u0011w:ri\u0018C|`)#v\u0016.:2\u0019$\u001dtaxwqO.zB";
      e[21] = "5C4]9\u0001?Q6V\t\u000bhBA\u0007u\u0011RYE\u0002n\u0003r>2\u0017`Vn\u0006h\u0018j\u0003\u000e\u0002i\fbP`W;Vyj";
      e[22] = "+(gpN?`9|rud|.fq\u0019V(b=&L\u0001+-kl\u0019`s+mmu=s8m,\u001bh!bv\u0016";
      e[23] = "y\t/]\u0002\u00160\u001ad\u0001>@#\u0000]\u0000BGt\u000b?MFQ${`AP\u00149\u0019-EFDI";
      e[24] = "%~\u0002F}E~s\u0011*^f>I=KgM%%6\u00175\\\u0006G(\u0015U{!|\u0017O4\u001f\u0006\u007f\u001e[4{\u0006\"\fcWS\u0018HQUUk\u000bq\u0007Wh`xrPdal!W\u0016fv{)E0rw}\u0016)&nibyz\u0016Xb\u001e\u0005\u007f1zJL\u007fI7jgh\u0001hUj|B\nXl\u0013fE>x]@~\u0018*\u0018U[e\u001e& \u000fToKF";
      e[25] = "Z\u0017\u0017\u001cpF[UD\u0005\u000b\u001b\nW\u001d\u0004g)^\u0013FZ\u000bC\u001bE@\u0013i\u000e\u001fS\u0010c6\u0002\t\u0016\r\u0001{\u0006\u001fF}^w\u0010Z[\u001f\u0013s\u0006\n+@_a\u0001\u001c\u0013A\u001d2\u0018g";
      e[26] = "\t_Z^g\"BNA\\\\y^Y[_0K\u000e\u001b\n\u0005\\ QOP\u00022u\u0003\u0015K8`~YN\u0001V5,\u0003U;";
      e[27] = "\u0003\tZ#?0\f\u0000^>\u00078_G\n(|/2\u0000\u0016;;\"\nZ\u00191nB\u000bH\u000engzQG\u0004;\u0007";
      e[28] = "=;1\u00007\u001eiiu\u0017Z\t9*j\u00016;mi;]kli*d[*\u000e$.r\u000bZ";
      e[29] = "\u0005up\u0016&aQ'4\u0001Kv\u0001d+\u0017'DU'zLs\u0013Qd%M;q\u001c`3\u001dK";
      e[30] = "\u0013^N$;?ZM\u0005x\u0007`RT[8\u0007=_B\u00014ep[TQD:|M\u0011L&wx[A<y{n\u001e\\^4\u007fxN,";
      e[31] = "\f\u0010\"\u001c:]\u0003\u0019&\u0001\u0002UP^r\u0017yBwQc\u0000y/\u0004QvQb\u0017^^|\u0004\u0002\u0016LI#\r:LCCvm";
      e[32] = "\u0014=[\u000e\u001d\u0016\u0005=\u0012\u001c#\u0010\u0010=\u0000\u0005O\"DyY_\u0018u\u0014=[\u000e\u001d\u0016\u0005=\u0012\u001c#";
      e[33] = "EK;\t*\u0015\u000eZ \u000b\u0011N\u0012M:\b}|F\u0001aP/+EN7\u0015}J\u001dH1\u0014\u0011";
      e[34] = "\tYOhN:BHTjua^_Ni\u0019S\r\u001a\u0014>u;_Y^~L4\u000fS\u0017\u000e";
      e[35] = "M[OzjnL\u0019\u001cc\u00113\u001d\u001bEb}\u0001I_\u001c4\u0011kL\rZ~)j\u000e^C\u0005,j\u001a\u0018^=-(I\u0001%";
      e[36] = "\u0016[:c<C_Hq?\u0000\u0015LRH?b\u0016M\u0013&j0LV)taj\u0017\u001cG!30\f&";
      e[37] = "Cq\u0011FM2\b`\nDvi\u0014w\u0010G\u001a[D5K\u0019v0\u001ba\u001b\u001a\u0018eI;\u0000 Jn\u0013`JN\u001f<I{p\u001dJf\u0006pH\u001c\b5\u001f\u000b";
      e[38] = "C}6\u0010|\u0007Onc\u0010@\fDh3\u0013,>\u0015*nIpi\u0014(9\u000b;Q\u0015jj\u0012@";
      e[39] = "bK\u000630xc\tU*K%2\u000b\f+'\u0017fOVuK}#\u0019Q<)0'\u000f\u0001Lv|5\b\u0017tw>f\u0011l";
      e[40] = ";_\u0012\f\u0013\u0017pN\t\u000e(LlY\u0013\rD~8\u0015OR\u0011)hYH\u0006\u0016JyY\u0001\u0014(";
      e[41] = "XuK\u0018Sc\u0013dP\u001ah8\u000fsJ\u0019\u0004\nX7\u0016BX]]cP\u000e\u0018dR3ZGh";
      e[42] = ">t\r'\rF~>]>fOgiR\u0012\u0007W{SZ\u0014\u0001VjkPX_Agw]i\fY:c=e\u001aE=\u007f_(\u001eSm\u000f";
      e[43] = "Pp\\(~\u0003Q2\u000f1\u0005^\u00000V0ilQw\fo;;\u00040\r;;X\u00150D)\u0005\u0006\u0011\"\u000b'gK\u00154[W8\u0007\u00073Mo9ET*6";
      e[44] = "]5\u001b\u0016\u0003\u001c\tg_\u0001n\u000bY$@\u0017\u00029\rg\u0011LWn\t$NM\u001e\fD X\u001dn";
   }

   static {
      long[] var18 = new long[]{
         -4041378771624177653L,
         -3638026316467601641L,
         -6686628828289131378L,
         7553708212256830535L,
         -3022760463938543805L,
         7382415298793776807L,
         -359997584287728143L,
         6471784780101807907L,
         6380844855007074730L,
         -3774257374746583253L,
         -8309151727024401637L,
         -7879245623356981739L,
         -7814486273837765371L,
         -715099829003095696L,
         1543499134375128303L,
         -7835041663842780358L,
         5329404904204770850L,
         1217726404959505678L,
         -2512342376518420242L,
         -926790588798667092L,
         5194077134502786330L,
         -630459329713609459L,
         3876772216189690962L,
         -8610163953277942199L,
         7065359830133515722L
      };
      recordAuxiliary_a = var18;
      Integer[] var19 = new Integer[25];
      recordAuxiliary_b = var19;
      long[] var20 = new long[]{
         3724515184673505605L,
         1894197403093918639L,
         9186245359546706264L,
         752176577306085389L,
         3734378437620411343L,
         351520143542111054L,
         7834155287869317099L,
         4898748050541742707L,
         5849572068881548096L
      };
      c = var20;
      Long[] var21 = new Long[9];
      d = var21;
      Object[] var22 = new Object[]{
         "jI*D\nYd@mL\rB)A \r&upiaE(\u0000HAA\u001a\u000fqhHUO-\u000e1k`B\u001agu\u001bs]VXe_l\u007f*sIJbn!yE\u001bqC!y_hcC\u0002etMPn\"aB[m\u0011.\u007fVNoh)\u00015Kl\u007fUos|NE\u0004P3y3d/SS\u0015Ad\"",
         long.class,
         int.class,
         "\r\u000b\u0010\u0017Js\r\u000b\u0007KF|\u0017@\u0007UFi\u00101U\u000f\u0012-",
         "&}+U}\u0011&}<\tq\u001e<6<\u0017q\u000b;GkK%H",
         "%2VG\u0006\u0015.=G\bn\u0015 2T",
         float.class,
         "\u000ff\u000f=b\u0007\u000ff\u0018an\b\u0015-\u0018\u007fn\u001d\u0012\\I'<",
         double.class,
         "p\\\u00076j|{S\u0016y\u0000\u007fo_\u001d2",
         boolean.class,
         "$b\u0018\u0013XH$b\u000fOTG>)\u000fQTR9X_\b\u0006\u0013",
         "ZT\\\u0003?|Q[ML\\qD]",
         "7n\u0017\u0016\u001ez<a\u0006Yyx)j\u0006\u0012B",
         "\u00154i});\u00154~!%4\u000f\u007f~?%!\b\u000e/`|",
         "u|#D|\u0005u|4\u0018p\no74\u0006p\u001fhFeY$\\",
         "4b\"`\f|4b5<\u0000s.)5\"\u0000f)Xd}R-",
         "Q\u0001d?\u0001GZ\u000eup`IQ\u0005q*",
         "6#R}\u0019\u000e}2I\u007f\"Ua%S|Ng2a\t'\"\fn3X!LY<iC\u001b\u001eRf2\tuK\u0000<)3",
         "ks:\u001e\u0011\u007f b!\u001c*$<u;\u001fF\u0016k5fA\u0017A;`>\u001c\u0016/7sk\u001c*",
         ":\u007f%`G$7\"!q\u007f{g>y\u007f\u0013I3|%#N\u001e6 ssEpcr)h\u007f\"h(r\"\u0011w:ri\u0018C|`)#v\u0016.:2\u0019$\u001dtaxwqO.zB",
         "5C4]9\u0001?Q6V\t\u000bhBA\u0007u\u0011RYE\u0002n\u0003r>2\u0017`Vn\u0006h\u0018j\u0003\u000e\u0002i\fbP`W;Vyj",
         "+(gpN?`9|rud|.fq\u0019V(b=&L\u0001+-kl\u0019`s+mmu=s8m,\u001bh!bv\u0016",
         "y\t/]\u0002\u00160\u001ad\u0001>@#\u0000]\u0000BGt\u000b?MFQ${`AP\u00149\u0019-EFDI",
         "%~\u0002F}E~s\u0011*^f>I=KgM%%6\u00175\\\u0006G(\u0015U{!|\u0017O4\u001f\u0006\u007f\u001e[4{\u0006\"\fcWS\u0018HQUUk\u000bq\u0007Wh`xrPdal!W\u0016fv{)E0rw}\u0016)&nibyz\u0016Xb\u001e\u0005\u007f1zJL\u007fI7jgh\u0001hUj|B\nXl\u0013fE>x]@~\u0018*\u0018U[e\u001e& \u000fToKF",
         "Z\u0017\u0017\u001cpF[UD\u0005\u000b\u001b\nW\u001d\u0004g)^\u0013FZ\u000bC\u001bE@\u0013i\u000e\u001fS\u0010c6\u0002\t\u0016\r\u0001{\u0006\u001fF}^w\u0010Z[\u001f\u0013s\u0006\n+@_a\u0001\u001c\u0013A\u001d2\u0018g",
         "\t_Z^g\"BNA\\\\y^Y[_0K\u000e\u001b\n\u0005\\ QOP\u00022u\u0003\u0015K8`~YN\u0001V5,\u0003U;",
         "\u0003\tZ#?0\f\u0000^>\u00078_G\n(|/2\u0000\u0016;;\"\nZ\u00191nB\u000bH\u000engzQG\u0004;\u0007",
         "=;1\u00007\u001eiiu\u0017Z\t9*j\u00016;mi;]kli*d[*\u000e$.r\u000bZ",
         "\u0005up\u0016&aQ'4\u0001Kv\u0001d+\u0017'DU'zLs\u0013Qd%M;q\u001c`3\u001dK",
         "\u0013^N$;?ZM\u0005x\u0007`RT[8\u0007=_B\u00014ep[TQD:|M\u0011L&wx[A<y{n\u001e\\^4\u007fxN,",
         "\f\u0010\"\u001c:]\u0003\u0019&\u0001\u0002UP^r\u0017yBwQc\u0000y/\u0004QvQb\u0017^^|\u0004\u0002\u0016LI#\r:LCCvm",
         "\u0014=[\u000e\u001d\u0016\u0005=\u0012\u001c#\u0010\u0010=\u0000\u0005O\"DyY_\u0018u\u0014=[\u000e\u001d\u0016\u0005=\u0012\u001c#",
         "EK;\t*\u0015\u000eZ \u000b\u0011N\u0012M:\b}|F\u0001aP/+EN7\u0015}J\u001dH1\u0014\u0011",
         "\tYOhN:BHTjua^_Ni\u0019S\r\u001a\u0014>u;_Y^~L4\u000fS\u0017\u000e",
         "M[OzjnL\u0019\u001cc\u00113\u001d\u001bEb}\u0001I_\u001c4\u0011kL\rZ~)j\u000e^C\u0005,j\u001a\u0018^=-(I\u0001%",
         "\u0016[:c<C_Hq?\u0000\u0015LRH?b\u0016M\u0013&j0LV)taj\u0017\u001cG!30\f&",
         "Cq\u0011FM2\b`\nDvi\u0014w\u0010G\u001a[D5K\u0019v0\u001ba\u001b\u001a\u0018eI;\u0000 Jn\u0013`JN\u001f<I{p\u001dJf\u0006pH\u001c\b5\u001f\u000b",
         "C}6\u0010|\u0007Onc\u0010@\fDh3\u0013,>\u0015*nIpi\u0014(9\u000b;Q\u0015jj\u0012@",
         "bK\u000630xc\tU*K%2\u000b\f+'\u0017fOVuK}#\u0019Q<)0'\u000f\u0001Lv|5\b\u0017tw>f\u0011l",
         ";_\u0012\f\u0013\u0017pN\t\u000e(LlY\u0013\rD~8\u0015OR\u0011)hYH\u0006\u0016JyY\u0001\u0014(",
         "XuK\u0018Sc\u0013dP\u001ah8\u000fsJ\u0019\u0004\nX7\u0016BX]]cP\u000e\u0018dR3ZGh",
         ">t\r'\rF~>]>fOgiR\u0012\u0007W{SZ\u0014\u0001VjkPX_Agw]i\fY:c=e\u001aE=\u007f_(\u001eSm\u000f",
         "Pp\\(~\u0003Q2\u000f1\u0005^\u00000V0ilQw\fo;;\u00040\r;;X\u00150D)\u0005\u0006\u0011\"\u000b'gK\u00154[W8\u0007\u00073Mo9ET*6",
         "]5\u001b\u0016\u0003\u001c\tg_\u0001n\u000bY$@\u0017\u00029\rg\u0011LWn\t$NM\u001e\fD X\u001dn"
      };
      e = var22;
      String[] var23 = new String[45];
      var23[1] = "java/lang/Long";
      var23[2] = "java/lang/Integer";
      var23[6] = "java/lang/Float";
      var23[8] = "java/lang/Double";
      var23[10] = "java/lang/Boolean";
      f = var23;
      long var16 = b(32441, 3182225774751555555L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
