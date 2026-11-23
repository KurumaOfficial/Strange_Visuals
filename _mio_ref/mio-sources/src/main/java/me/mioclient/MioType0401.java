package me.mioclient;

import java.io.ByteArrayInputStream;
import me.mioclient.mixin.MioContract1868;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.thread.ThreadExecutor;

public class MioType0401 implements MioContract1416 {
   public static final MioType0401 m$$Fq7Opqy6dqvJ0m2grTzUerYYpfojhnSRBlsNzka7eWWJaAutSNTDAUD2OrcKMTHbE3kL5Ayghs55GkY1HwbfcD3q3zIx3qeKN = new MioType0401(null) {
      @Override
      public void m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(float var1) {
      }

      @Override
      public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Vec3d var1, float var2) {
      }
   };
   private final byte[] m$$j2PLEkQVHCXa7h7xOZyJyuYqz5hSDOrdx9Oah3JTFXNnTBqpG0KfdGjZexnRtlGVaBeAGwNYxi2LDOlgMwip3Nmu1hxLCYwRh;
   private static int protectionSeed = 1108749016;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0401(byte[] var1) {
      this.m$$j2PLEkQVHCXa7h7xOZyJyuYqz5hSDOrdx9Oah3JTFXNnTBqpG0KfdGjZexnRtlGVaBeAGwNYxi2LDOlgMwip3Nmu1hxLCYwRh = var1;
   }

   public void m$$yPsYai4PNIFzTGL0t2a4loamcRLQBwacPJZ5LU5BXiPJET78vWC0IuzALVuPys7AFHkMXAbwtUdzpOxUealG9NW9kxQZtxXKC() {
      int var1 = 1065353216;
      float var3 = 1.0F;
      MioType0401 var2 = this;
      var2.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var3);
   }

   public void m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(Vec3d var1) {
      int var2 = 1065353216;
      float var5 = 1.0F;
      Vec3d var4 = var1;
      MioType0401 var3 = this;
      var3.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4, var5);
   }

   public void m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(float var1) {
      MinecraftClient var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      if (var3.getSoundManager() != null) {
         try {
            MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Runnable var5 = () -> {
               MioType0401 var3x = this;
               MioType1018 var2 = new MioType1018(
                  new ByteArrayInputStream(var3x.m$$cQ1NydaC7IieFYuC9G6okp6uT1zJA79rWsAR9SJIKQwzy73qGEpyXWWkNaSezajYXkzO5FkHM30bfQt83DHqJM6Za4xwcnu3N())
               );
               ((MioContract1868)var2).setVolume(var1);
               MinecraftClient var4x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               SoundManager var10000x = var4x.getSoundManager();
               MioType1018 var6 = var2;
               SoundManager var5x = var10000x;
               var5x.play((SoundInstance)var6);
            };
            MinecraftClient var4 = var10000;
            ((ThreadExecutor)var4).execute(var5);
         } catch (Exception var7) {
            var7.printStackTrace();
         }
      }
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Vec3d var1, float var2) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         try {
            MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Runnable var5 = () -> {
               MioType0401 var4x = this;
               MioType1018 var3 = new MioType1018(
                  var1, new ByteArrayInputStream(var4x.m$$cQ1NydaC7IieFYuC9G6okp6uT1zJA79rWsAR9SJIKQwzy73qGEpyXWWkNaSezajYXkzO5FkHM30bfQt83DHqJM6Za4xwcnu3N())
               );
               ((MioContract1868)var3).setVolume(var2);
               MinecraftClient var5x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               SoundManager var10000x = var5x.getSoundManager();
               MioType1018 var7x = var3;
               SoundManager var6 = var10000x;
               var6.play((SoundInstance)var7x);
            };
            MinecraftClient var4 = var10000;
            ((ThreadExecutor)var4).execute(var5);
         } catch (Exception var7) {
            var7.printStackTrace();
         }
      }
   }

   private byte[] m$$cQ1NydaC7IieFYuC9G6okp6uT1zJA79rWsAR9SJIKQwzy73qGEpyXWWkNaSezajYXkzO5FkHM30bfQt83DHqJM6Za4xwcnu3N() {
      return this.m$$j2PLEkQVHCXa7h7xOZyJyuYqz5hSDOrdx9Oah3JTFXNnTBqpG0KfdGjZexnRtlGVaBeAGwNYxi2LDOlgMwip3Nmu1hxLCYwRh;
   }

   private static void a() {
      g[0] = "2P\u0018?X2<Y_7_)qX\u0012vt-\t\u0006W:Uhn\u0000Q=]7\u0018|D9x%\u0005Yb\u0018[\u0019\t^f0[\u000bfEL+X\u0005\r\u0004\u0006${*g\u0007W\u001eS\u0017\u000eV\u0006g\u0003:\u0010yg\u0019P\u0011+dW\u0000s+feubX\u0012-z]9E?1pf0ro/sL?c16\u0004L\u000bu";
      g[1] = "\u00077";
      g[2] = "\u0000\u0016G)\u000e\u0003\u0000\u0016Pu\u0002\f\u001a]Pk\u0002\u0019\u001d,\u00006S";
      g[3] = "\u007ft0e\".\u007ft'9.!e?''.4bNuz{s";
      g[4] = "\u001d\riw\u0019~\u001d\r~+\u0015q\u0007F~5\u0015d\u00007,hE$";
      g[5] = "+O\u000e\u000bj\u0011+O\u0019Wf\u001e1\u0004\u0019If\u000b6uK\u00143HaI\u0016Dt\u000b\u001a\u001bK\u00106@";
      g[6] = "C%|R}FM,;Zz]\u0000-v\u001bQjY\u00057S_\u001fa-\u0017\fxnA$\u0003YZ\u0011\u0018\u00076Tmx\\w%K!GL3:i]l`&4xVflw'UVfv\u00045Uuz]!\u0006xU~k7;\u0007Y`\u007f\"9~^\u001e\u001c':i\"pZ\u0010\u0018SsO\u001a\u0015erXLzy\u0017rU";
      g[7] = long.class;
      h[7] = "java/lang/Long";
      g[8] = int.class;
      h[8] = "java/lang/Integer";
      g[9] = "5BE*L\u0015>MTe0\f1MR)\u000e\u001c";
      g[10] = void.class;
      h[10] = "java/lang/Void";
      g[11] = "\u007fv-\u0007G\u0016ty<H,\u0002vr+\u0012\u0000\u0015{";
      g[12] = "?\u001d.!*u4\u0012?nBu:\u001d,";
      g[13] = float.class;
      h[13] = "java/lang/Float";
      g[14] = "W+YvShW+N*_gM`N4_rJ\u0011\u001fl\r";
      g[15] = "B\u001d*\f$wI\u0012;CEyB\u0019?\u0019";
      g[16] = "t{\u0006$ \\dvN[?\u00002<\u0005<&`F\u0003\u0006\u0019\u0002VC\u0000*aguD9\u001d\u0005+ur95\u00045Fr\u001a6%f@T'=\u0011\nW~}%#1CP)\u0010'$n~#\rf jb{O&`PF|+#\u0017Te|;\u001f!Fb#\u00195\u0010hw\u001bN\u001e\u000b\u0011!+\u000f64]S\u0014tj#\u0014s~\u0004)&RbFE0>E#6\u001f jO\u001ex\u000519Td\"\u001a:',";
      g[17] = "$ LO\u0012Mi=DI-Ta;@XvPr1ExWEp7&\u001a\\Fx\"\\@CMfZ";
      g[18] = "u\"!J\u0012Fr%$NmX!>!C\u0001ju~q\u001fm\u0007p=%E\u0010L!&*$";
      g[19] = "\u0006D_ya\u0007\u0016I\u0017\u0006~[@\u0012t?]\u0006\u0000\u0010f9Z\u0016\u00017|{PF#GJecI\u0011%\u0014tY>SHWY`>6HvDZ45\u0006_w$L\u00156`~j'3&N@r,\u0001\u000bDdJ'\u000f\u000bj;U\u0014,<\u0016>q\u00195\u0005\u001d=W7\u0015;h8I\u001eP\tRm}\nW?-?!\u0005\b\b\u001d=qK\u001ey";
      g[20] = "\u000e~bVQ\u001f^7f\u001bi\u001bX{LE\u0015\u0001b`H@\u000e\u0013B\u0007;Y\u0019\u0019\u000678\u0015\u0006\u0017>6m@\u0000GNl}\u0014\nz";
      g[21] = "\u000e\t02:\u0018\u001e\u0004xM%DHy\u001c\u0002\u001a(Y{/\u0010=P\bR$w\u00023#O=\u0013-\u0014.k\u0012\u000f:.\u0015O2\u000e?$\u0015W\u001b\u0000*\u0013;o\u000f*\u001a\"[p)w\u0005T_H9+0-\u001cx\u001e\u0010-WU{\u001ct\n\u0015\u0007p{\f\u001d\u0010YS~\u0016\t%\u0016K)#;\u0001'\u0004\u001cp\u000b!'PB|+\f\r\t2&;X\u00074|<*\u000b\u001cN&#!\u0015d";
      g[22] = "z\u0016\u001amc4&\u0018O}\n\u0017\u0002\u0001wAk.)\u001a\u001bJ7|89yT5\u001c\u001f\u001eBko}{9Ab{}\u001f9\u001cpC\u001e7'v-u\u001c\u000f4O{w!\u0004GL,D(\b\u001eijF?\u001f\u0016{LR>\u0019)\u0017ZN \u0006FDjx+z:AMZ\u0003(@wKJ.\f>V)J5&5f\u00107.<\u0015Kwc)~\u0005&-w5%A\u0016.;*+y";
      g[23] = ")?1\u0012I<bn*\u001d($~\u007f.\u0011D\u0016/3qM({o24GP.wl#v\u00133)}r\u0007NzyzN";
      g[24] = "\u0012gMJAh\u0015`HN>~[jFYB~+9GB\\uM?SAZ\u0013\u0015vGGFiOiLY>";
   }

   static {
      long[] var18 = new long[]{
         527426240304529511L, -7630099648949929413L, 1594749997348675861L, 1020593079986519373L, 7831306697784989467L, -3592170451872842626L
      };
      c = var18;
      Integer[] var19 = new Integer[6];
      d = var19;
      long[] var20 = new long[]{2196754558468983987L, 4274881240832918068L, 188387280477090212L};
      e = var20;
      Long[] var21 = new Long[3];
      f = var21;
      Object[] var22 = new Object[]{
         "2P\u0018?X2<Y_7_)qX\u0012vt-\t\u0006W:Uhn\u0000Q=]7\u0018|D9x%\u0005Yb\u0018[\u0019\t^f0[\u000bfEL+X\u0005\r\u0004\u0006${*g\u0007W\u001eS\u0017\u000eV\u0006g\u0003:\u0010yg\u0019P\u0011+dW\u0000s+feubX\u0012-z]9E?1pf0ro/sL?c16\u0004L\u000bu",
         "\u00077",
         "\u0000\u0016G)\u000e\u0003\u0000\u0016Pu\u0002\f\u001a]Pk\u0002\u0019\u001d,\u00006S",
         "\u007ft0e\".\u007ft'9.!e?''.4bNuz{s",
         "\u001d\riw\u0019~\u001d\r~+\u0015q\u0007F~5\u0015d\u00007,hE$",
         "+O\u000e\u000bj\u0011+O\u0019Wf\u001e1\u0004\u0019If\u000b6uK\u00143HaI\u0016Dt\u000b\u001a\u001bK\u00106@",
         "C%|R}FM,;Zz]\u0000-v\u001bQjY\u00057S_\u001fa-\u0017\fxnA$\u0003YZ\u0011\u0018\u00076Tmx\\w%K!GL3:i]l`&4xVflw'UVfv\u00045Uuz]!\u0006xU~k7;\u0007Y`\u007f\"9~^\u001e\u001c':i\"pZ\u0010\u0018SsO\u001a\u0015erXLzy\u0017rU",
         long.class,
         int.class,
         "5BE*L\u0015>MTe0\f1MR)\u000e\u001c",
         void.class,
         "\u007fv-\u0007G\u0016ty<H,\u0002vr+\u0012\u0000\u0015{",
         "?\u001d.!*u4\u0012?nBu:\u001d,",
         float.class,
         "W+YvShW+N*_gM`N4_rJ\u0011\u001fl\r",
         "B\u001d*\f$wI\u0012;CEyB\u0019?\u0019",
         "t{\u0006$ \\dvN[?\u00002<\u0005<&`F\u0003\u0006\u0019\u0002VC\u0000*aguD9\u001d\u0005+ur95\u00045Fr\u001a6%f@T'=\u0011\nW~}%#1CP)\u0010'$n~#\rf jb{O&`PF|+#\u0017Te|;\u001f!Fb#\u00195\u0010hw\u001bN\u001e\u000b\u0011!+\u000f64]S\u0014tj#\u0014s~\u0004)&RbFE0>E#6\u001f jO\u001ex\u000519Td\"\u001a:',",
         "$ LO\u0012Mi=DI-Ta;@XvPr1ExWEp7&\u001a\\Fx\"\\@CMfZ",
         "u\"!J\u0012Fr%$NmX!>!C\u0001ju~q\u001fm\u0007p=%E\u0010L!&*$",
         "\u0006D_ya\u0007\u0016I\u0017\u0006~[@\u0012t?]\u0006\u0000\u0010f9Z\u0016\u00017|{PF#GJecI\u0011%\u0014tY>SHWY`>6HvDZ45\u0006_w$L\u00156`~j'3&N@r,\u0001\u000bDdJ'\u000f\u000bj;U\u0014,<\u0016>q\u00195\u0005\u001d=W7\u0015;h8I\u001eP\tRm}\nW?-?!\u0005\b\b\u001d=qK\u001ey",
         "\u000e~bVQ\u001f^7f\u001bi\u001bX{LE\u0015\u0001b`H@\u000e\u0013B\u0007;Y\u0019\u0019\u000678\u0015\u0006\u0017>6m@\u0000GNl}\u0014\nz",
         "\u000e\t02:\u0018\u001e\u0004xM%DHy\u001c\u0002\u001a(Y{/\u0010=P\bR$w\u00023#O=\u0013-\u0014.k\u0012\u000f:.\u0015O2\u000e?$\u0015W\u001b\u0000*\u0013;o\u000f*\u001a\"[p)w\u0005T_H9+0-\u001cx\u001e\u0010-WU{\u001ct\n\u0015\u0007p{\f\u001d\u0010YS~\u0016\t%\u0016K)#;\u0001'\u0004\u001cp\u000b!'PB|+\f\r\t2&;X\u00074|<*\u000b\u001cN&#!\u0015d",
         "z\u0016\u001amc4&\u0018O}\n\u0017\u0002\u0001wAk.)\u001a\u001bJ7|89yT5\u001c\u001f\u001eBko}{9Ab{}\u001f9\u001cpC\u001e7'v-u\u001c\u000f4O{w!\u0004GL,D(\b\u001eijF?\u001f\u0016{LR>\u0019)\u0017ZN \u0006FDjx+z:AMZ\u0003(@wKJ.\f>V)J5&5f\u00107.<\u0015Kwc)~\u0005&-w5%A\u0016.;*+y",
         ")?1\u0012I<bn*\u001d($~\u007f.\u0011D\u0016/3qM({o24GP.wl#v\u00133)}r\u0007NzyzN",
         "\u0012gMJAh\u0015`HN>~[jFYB~+9GB\\uM?SAZ\u0013\u0015vGGFiOiLY>"
      };
      g = var22;
      String[] var23 = new String[25];
      var23[7] = "java/lang/Long";
      var23[8] = "java/lang/Integer";
      var23[10] = "java/lang/Void";
      var23[13] = "java/lang/Float";
      h = var23;
   }
}
