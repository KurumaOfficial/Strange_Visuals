package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public final class MioType1220 implements MioContract1416 {
   private final HoleSnapModule m$$y2BSY5NLgOB81FwyGVBvTiSaT9Z9jyeD3Mw0oTgnevOqtYA5C3MXbIGOhHgUL3mgfplbDxLxxCfSkxJX4RGXgace57uotgI3i;
   private int m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK;
   private boolean m$$ZjnD8LJGoeO306uf3T3ys6KJSQRIo7xjYrEr9K2491fHQSTtUknlSyIPSCTIwx43lqxnww8tKlh6sXzlzRrbk78pEvXukt0P5;
   private static int protectionSeed = 1647758595;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   public MioType1220(HoleSnapModule var1) {
      this.m$$y2BSY5NLgOB81FwyGVBvTiSaT9Z9jyeD3Mw0oTgnevOqtYA5C3MXbIGOhHgUL3mgfplbDxLxxCfSkxJX4RGXgace57uotgI3i = var1;
      MioType1220 var3 = this;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      MioType1530.MioType1531 var2 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
      float var10000 = var2.m$$7AyUO77k0shnHcW55kXtckSA8tANrauaicW8XIn7TpOMefMF7yQY1k6Y5rDoPKCH9pe4Pik9Rci1yifPfNOJfuYK3zHdRGLWv();
      int var3 = 1065353216;
      if (var10000 > 1.0F) {
         this.m$$ZjnD8LJGoeO306uf3T3ys6KJSQRIo7xjYrEr9K2491fHQSTtUknlSyIPSCTIwx43lqxnww8tKlh6sXzlzRrbk78pEvXukt0P5 = true;
      }

      int var5 = 197641731;
      MioType1220 var4 = this;
      if (!var4.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var5)) {
         this.m$$ZjnD8LJGoeO306uf3T3ys6KJSQRIo7xjYrEr9K2491fHQSTtUknlSyIPSCTIwx43lqxnww8tKlh6sXzlzRrbk78pEvXukt0P5 = false;
      }

      int var7 = 197641731;
      MioType1220 var6 = this;
      if (var6.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var7)
         && this.m$$ZjnD8LJGoeO306uf3T3ys6KJSQRIo7xjYrEr9K2491fHQSTtUknlSyIPSCTIwx43lqxnww8tKlh6sXzlzRrbk78pEvXukt0P5) {
         int var9 = this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK - 1;
         byte var8 = 0;
         this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = Math.max(var8, var9);
      } else {
         MioType0042 var10 = this.m$$y2BSY5NLgOB81FwyGVBvTiSaT9Z9jyeD3Mw0oTgnevOqtYA5C3MXbIGOhHgUL3mgfplbDxLxxCfSkxJX4RGXgace57uotgI3i.m$$LUotIs5inCDlWZJaQdzPLAxVkeZxs4AzzCintKYWeNpBQrPAQM7SkpeVi5JZHXfRKv7virdSSWwtL04z9Xka0H7TwQo9jQycn;
         Integer var11 = (Integer)var10.getValue();
         int var10001 = var11;
         int var13 = this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK + 1;
         int var12 = var10001;
         this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = Math.min(var12, var13);
      }
   }

   public void m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb(int var1) {
      if (this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK > 0) {
         int var3 = (((1229470527 ^ var1 + 14) + 16 >>> 16 | (1229470527 ^ var1 + 14) + 16 << 16) ^ protectionSeed) - 14;
         MioType1220 var2 = this;
         if (var2.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var3)) {
            ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((Entity)var4).isOnGround()) {
               int var6 = (
                     (((-976443025 ^ protectionSeed + var1) >>> 7 | (-976443025 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                        | (((-976443025 ^ protectionSeed + var1) >>> 7 | (-976443025 ^ protectionSeed + var1) << 25) ^ var1) << 29
                  )
                  ^ protectionSeed;
               MioType1463 var5 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
               if (var5.m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO(var6) > 1) {
                  MioType1530.MioType1531 var10000 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
                  HoleSnapModule var10001 = this.m$$y2BSY5NLgOB81FwyGVBvTiSaT9Z9jyeD3Mw0oTgnevOqtYA5C3MXbIGOhHgUL3mgfplbDxLxxCfSkxJX4RGXgace57uotgI3i;
                  MioType0042 var7 = this.m$$y2BSY5NLgOB81FwyGVBvTiSaT9Z9jyeD3Mw0oTgnevOqtYA5C3MXbIGOhHgUL3mgfplbDxLxxCfSkxJX4RGXgace57uotgI3i.m$$5OKTEDHWBMCBKpfSlo3PviFzDoFFw1VfoeJm9I0aKHphcsowIEdeWkBkCvWxrzKvJNymOTYudUoeCYrjLNd3eWGGyhq6GZzwV;
                  Integer var8 = (Integer)var7.getValue();
                  float var11 = var8.intValue();
                  HoleSnapModule var10 = var10001;
                  MioType1530.MioType1531 var9 = var10000;
                  var9.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11);
                  return;
               }
            }
         }
      }
   }

   private boolean m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var2).getEntityPos();
      double var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastZ;
      double var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY;
      double var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastX;
      Vec3d var3 = var10000;
      return var3.squaredDistanceTo(var4, var6, var8) > 0.0;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         4532080592316552237L,
         -8806258138673976632L,
         3904588542413112272L,
         -6388494437974889383L,
         -4702893428716154744L,
         5049112541949528329L,
         -824843225359773468L,
         3781768269784826268L,
         6417371730988747456L,
         -9186104957148385364L,
         8198731184734205795L,
         -6917622915508051954L,
         6220993144878662073L,
         7839140591595834652L,
         4529333944267908232L,
         -3181998783783194267L,
         -7852597729175446204L,
         -3117036429658872253L,
         -1544880532941150265L,
         -8365735283850246050L,
         1622362550879490494L,
         4583870969989658540L,
         8870492469981919469L,
         9210681079916324539L,
         540754214988197199L,
         1137143845216957105L
      };
      c = var0;
      Integer[] var1 = new Integer[26];
      d = var1;
      Object[] var2 = new Object[]{
         "f\u0019G?q}m\u0016Vp\u0016\u007fx\u001dV;-",
         int.class,
         "\u001b\u0006CP1\u0004\u0015\u000f\u0004X6\u001fX\u000eI\u00190:#\u00014I*2\u0006\u0011#L\u001f'\u00180>O\n\u001a&7,X+%\u0004%\u0004\bl\u0011\u0010V\u000fyo%\u001b\u0019.x9\r\u0019\u000f\u001ck2[\u0014'&km\u000eE97|\b&/\u0011\u0004\b\u00149\u00046,I2\u001d0:\"p4^,;\\W=\\>\u0005\\o\u000e[&+\"k\u0012",
         boolean.class,
         "uBX\u0011#+~MI^K+pBZ",
         float.class,
         ">=GJhv52V\u0005\u000b{ 4",
         "tm-+3-zdj#467e'b)\fcyz\u0010\u001c%Knq)\r\u000f,Gav\u0014\u0010@Lo\u001f\u0018\u0014tZo\u0003\t5MrZ0\u0013\u0004z}r\u00039w{0Y\f\u001b(~Mv\u001c\u0003\u001b[AI b*S{f'\b8KbZ#\u0012\u0016x@u7?$*fw2\u0017-H1;\u00126uiI{~o",
         ")\b83>3'\u0001\u007f;9(j\u00002zg\u000b\n7b\u0004d=\u0001\u0007/)dev_~5\u001b&.\u001dB\u0010\u00013w(^\u0019\u001f,6\ne\u0010$5= Z=>\u0011\u001e\u001d}+\r2|\u0005&-c4\u0000\u0001$\u000f6\t09Pj\u00167\u000b\u000er.\u0011n\u001e>N\u001b\u000f\f\r5/\u0018\u001e\u0017\u000bU 9&$)\u0002q\u00173",
         "_066\u0011=T?'yp3_4##",
         "\u001c3n :\u007f\u0012:)(=d_;di\u0012@Bg\u0002\u000b;r#n\u000e\bcs\u001f\u00019%=#\u0004o4\u0001\u0004s=:\"\u001f7|D>\u000b{)^\u001f:$5gD29\"?f&:98)={9\u001b\u000e\u001f=eIc1*\u0019%\u0012\u001dw\u001df \u0000\u0005w\u0007\u0010`I\u0017/\f\u0001c)\"-\u000e6$F:x\u001b\u000b",
         void.class,
         "\u0013/MS,9\u001d&\n[+\"P'G\u001a4f\u000b\r.g-&2\u00139Zp\u0003/\u00063z\u0007'9\u0006\u001aL\u0006\u001b<\u001a\r\n(&.0\rp\u00130O%+y#\u0004O|\u0006]\u001f%-r\f\tv\u00037\u0002\u0000P\u0011\u00148\b\u0013\f'=\fx\u0011Z\u001f>J\u0012\u001bd\r=H\r\u0001i6='2\u0013\f-3I?\u0017v\u0014",
         ",\u0007\u0015;Z3,\u0007\u0002gV<6L\u0002yV)1=V!\u0001",
         "Z\n\u0013e;LT\u0003Tm<W\u0019\u0002\u0019,kYyZ\u000bX\u001aR|\u001dLc\u001a\u0010U?\fE\nVv\u000esMghA\u0015u|\u0013D\u0005?jpd\u001b\u0002\u0015\u007f{\u0010Ts\fgr\u001dmY\u0018g]\u0006HE$\\?1sB\u001bZG\u001dPV'w17w\u0005'wm\u0003yd]O}e\u0015~+\tQ\u0011zd8dy\u0015",
         "\u0000x\u001b''\u000f\u0000x\f{+\u0000\u001a3\fe+\u0015\u001dB]=y",
         double.class,
         "\u0015(=0Y_\u001b!z8^DV 7yus\u000f\bv1{\u00067 Vn\\w\u0017)B;~\bN\nw6Ia\nzd)\u0005^\u001a>{\u000byu6+u\u001ar\u007f:zf7r\u007f \tt7Qc\u000b,G\u001aqg=:ze}y)/x\u001cz\u0007J*{\u000b\u0006i\f\u001dY1WVL\u0018$\u0010|U,tV\u0010q",
         long.class,
         "Tj\u000f.\u0006IQvUP\f\u0011\u0014E^4\u0010\u001ahf]l\u0000\u0017\u0018z\n7m",
         "T\u0012 :\u001e\b[\u001fg<r\u0004\b^?0\u001e6Z\u0019fgCa\fS6o\u0000\u0001\u001f\u00198,r",
         "8\u0001OU82n\u0003_HS0-COb\"lS\u0014m\u0013bed?wP7\u0007Z\u0013\u000fCm7N\u000f\u0005B\u000f1l\t\rT\u000f/O*PDc\u001a_4^R*\u001fZ>Em!\u0014p!Q\u0019\u0003$S\u0017Zj1\u000ea\u0004_J4\u0015_\u0017QS\u0012\u001bD\u0016VF=m91DS\t\fq\r\u0004\u0012:\u0004L\u000br).?=\u0002TY2hfo\u000eG<+<\u0003\tM3(\u0001",
         "\r$7O?wH3q\u0015ByQ$\u0003\u0016>ck?\u0007\u0013%qKX4\u001d~uW((J%\u0018\u000bbsF>q]i#\u0005B",
         "hPkQ\u001bAg\ni\u0011fwG\u0014G1\u0007Nl\u000f+:[\u001c},I$Y|Z\u000br\u001b\u0003\u001d>,q\u0012\u0017\u001dZ,,\u0000/~r2F]\u0019|J!\u007f\u000b\u001bAAR|\\(HM\u000bY\u001a*_Z\u0003K<>^\\<'*\"@CSt\u001a\u0014K?/q=6cmUG;&NI+fY&Uc V`\r@|Pn\n\u001cIm\n\u0016\u001d\f\u0019n\ff\u0001[B\u0003",
         "HsZ<YK\u0014jZ9i\u0010\u001dyb:\u0003I\u0019i\u0012&T\u0012tt\b{\u0004\u0015\u0004h_ i\b\u001e5\u000f'\u0019\u0014Inb",
         "=rg<\u001f.9it(x)-,F\u0012)'S=|\u000e\u001e-acs2\u00191OQC746]n&?\u0005vMKC.4*yib-1\u0007nEci\u00190|R\"/A3jR+\r\u001d\tJQXj#0>}{\r\u0012!F[k\u000b(\u0015[e\\9\u001b\u001ezE}\u000b\u0004\u0017o~amG\nKa_RF>h{p/\u0012'j?\u001anBv0|s8I&s\u0000*;\u0017'1~~\"\u0012v\u0001",
         "V7\rX#\u0005\u00050\nHN\\\u0013'\\_1\\NY#i!A}z=\r\u0012bxhV\u0002\u000f\u0006\u0005E)b\"c\u0006E\u0001m\fVmr-\r<fyv)L\u0003eGG\nS\u0003w\\iVHwFCaXK0fBD_]\u0012{{z7v1tN1\u0018o4IYY\rRvink8B\u000f\u0004rDZ3pVNqXA'E\u0004mg\u0003'VT;\u0019W>S\u0005\u000b",
         "-tg\u0007j*e~!U\u0000&1>P\u0010JyMYCV?>T\u007fJ\u0013|\u0011sWi\u000f1\byOA.~~OyK\t^9G_F2\\%_@IT\\\bRhz\fe\u001fgvW\u001e~\b\u007f\u007fW\u0006n:RXIQ=<,CA6r>&uv\u0011z8axj\u0011x\f-^k\u0012I\u0000Oj\\l})!\u007f{\u001ca~z\u0012f\u0006<.}bzQgC",
         "\u0012|o\u0010G^\u00016aS5[\u0016qfOYiB5<\u00185T\u00185>CTBDtl(_]C5mII\u0001\u0002g\u0006BV\u0006CfgT\nG\u0011\rlK\r\u0006\u0010lz\u0017LT{",
         "!\u0011?=\u0012s%\n,)ut1O}\u001a\u0004LZ\\}0Mj}\u0005\u00028*, \u0000\u0012/\u001erF*r/<Wg\n?:\u0014zBS\u0012\u0012\u0013.A\u001b\u0005\u0016\u0018\u007fX-}\",@$\u0000|\u0002HkQ\u0004\u001a\u0010>Q,\u001b/o-p~R\u00188\u0014(l\u0002,\u000b\u001bWZ!,.$R&\u0011\u0002?/^Y<<SI+'R>:\u001f w\u0011B",
         "S\u0007\u000ep$\r\\\nIvH\u0001\u000fK\u0011z$3X\u000bA'xdXY\u001ecu\b_S\u0011`H",
         "kz\u000bBMmjx\fZ0d;~kRTv;\u0002\u000bTAqip\\G\u000bmV",
         "<\u0004\u000f\u0004IN`\u001d\u000f\u0001y\u0015a\u00187\u0002\u0013Lm\u001eG\u001eD\u0017\u0000\u0003]C\u0014\u0010p\u001f\n\u0018y\rjBZ\u001f\t\u0011=\u00197"
      };
      e = var2;
      String[] var3 = new String[33];
      var3[1] = "java/lang/Integer";
      var3[3] = "java/lang/Boolean";
      var3[5] = "java/lang/Float";
      var3[11] = "java/lang/Void";
      var3[16] = "java/lang/Double";
      var3[18] = "java/lang/Long";
      f = var3;
   }
}
