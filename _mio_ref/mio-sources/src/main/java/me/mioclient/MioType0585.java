package me.mioclient;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.util.crash.CrashException;

public final class MioType0585 implements MioContract1416 {
   private static final Set m$$OnZKybphAzQtAWx0K5uBVDNyBONT0FWwZfY8nb1quP2rMUz245IXArGCLh3NMHmuU74ys3AStshFbAGg8K6AjPT0k4HpzVBGw = new HashSet();
   private static Perspective m$$4rvrl5nN7nUuqJ7QZtsK2iRN0WoSQcJOrnS8lfpdvXHSoEzrCHceHUrQbgRWOBQNMDhftAzlTBNFygrgXeTYEuZiFIxJ4Ia4B;
   private static int protectionSeed = -1886357925;
   private static final Object[] c;
   private static final String[] d;

   private MioType0585() {
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(SimpleOption var0, Object var1) {
      MioContract1472 var10000 = (MioContract1472)(java.lang.Object)(var0);
      Object var3 = var1;
      MioContract1472 var2 = var10000;
      var2.forceSetValue(var3);
   }

   public static void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioContract1193 var0, int var1) {
      Set var2 = m$$OnZKybphAzQtAWx0K5uBVDNyBONT0FWwZfY8nb1quP2rMUz245IXArGCLh3NMHmuU74ys3AStshFbAGg8K6AjPT0k4HpzVBGw;
      if (var2.isEmpty()) {
         GameOptions var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
         m$$4rvrl5nN7nUuqJ7QZtsK2iRN0WoSQcJOrnS8lfpdvXHSoEzrCHceHUrQbgRWOBQNMDhftAzlTBNFygrgXeTYEuZiFIxJ4Ia4B = var3.getPerspective();
      }

      Set var10000 = m$$OnZKybphAzQtAWx0K5uBVDNyBONT0FWwZfY8nb1quP2rMUz245IXArGCLh3NMHmuU74ys3AStshFbAGg8K6AjPT0k4HpzVBGw;
      MioContract1193 var4 = var0;
      String var6 = var4.getName();
      Set var5 = var10000;
      var5.add(var6);
   }

   public static void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioContract1193 var0, int var1) {
      Set var10000 = m$$OnZKybphAzQtAWx0K5uBVDNyBONT0FWwZfY8nb1quP2rMUz245IXArGCLh3NMHmuU74ys3AStshFbAGg8K6AjPT0k4HpzVBGw;
      MioContract1193 var2 = var0;
      String var4 = var2.getName();
      Set var3 = var10000;
      var3.remove(var4);
      Set var5 = m$$OnZKybphAzQtAWx0K5uBVDNyBONT0FWwZfY8nb1quP2rMUz245IXArGCLh3NMHmuU74ys3AStshFbAGg8K6AjPT0k4HpzVBGw;
      if (var5.isEmpty() && m$$4rvrl5nN7nUuqJ7QZtsK2iRN0WoSQcJOrnS8lfpdvXHSoEzrCHceHUrQbgRWOBQNMDhftAzlTBNFygrgXeTYEuZiFIxJ4Ia4B != null) {
         Perspective var7 = m$$4rvrl5nN7nUuqJ7QZtsK2iRN0WoSQcJOrnS8lfpdvXHSoEzrCHceHUrQbgRWOBQNMDhftAzlTBNFygrgXeTYEuZiFIxJ4Ia4B;
         GameOptions var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
         var6.setPerspective(var7);
         m$$4rvrl5nN7nUuqJ7QZtsK2iRN0WoSQcJOrnS8lfpdvXHSoEzrCHceHUrQbgRWOBQNMDhftAzlTBNFygrgXeTYEuZiFIxJ4Ia4B = null;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      c[0] = "1\u000fIoJ/1\u000f^3F +D^-F5,5\u000ep\u0012";
      c[1] = "[)-Ce/[):\u001fi Ab:\u0001i5F\u0013lY1~";
      c[2] = "\u000fP\u0000\"OM\u0011X\u001am2]\u0011";
      c[3] = boolean.class;
      d[3] = "java/lang/Boolean";
      c[4] = "\u001a/|$s%\u0011 mk\u0012+\u001a+i1";
      c[5] = "`Ay|\u0004jnH>t\u0003q#Is5\nRAv%d$SC|bU\tT}C\u001dI90{`\u0004B\\S`} s\u0000M]s'uXWDN'g/IN] `)kC\u0010 |\u0007bar\u0012\u007f\u0014J{g\u0002a]iXT-|'w?A\u0007[>Rxonb\u0015Fy\u001d8E/3xP\u0011H\u001f";
      c[6] = ";W.\u0000\u0005\u00060X?Ox\u001e#_6\u0006";
      c[7] = ".y\u00141cR pS9dImq\u001ex{xsri5\u007fp'mY::E2S|okU:Y[?X\b&)Wn2\u000b\u000bVK\u0010OS:}R\u000feX$-y\u0017:m\u001a$C\tCzsO\u00021@p\u0014Xr\u00049X/H\u0002\u0010kg-I\n\u0017I\u0004uLy\u000bx\n-kT?`R2+I\u0010\u007f";
      c[8] = void.class;
      d[8] = "java/lang/Void";
      c[9] = "8In\u0010d\u000b6@)\u0018c\u0010{AdYH'\"i%\u0011FR\u001aA\u0005Na#:H\u0011\u001bC\\ck$\u0016t5'\u001b7\t8\n7_(+D!\u001bJ&:O+\u0017\u001b5\u0017O+\rh'\u0017l7&M\u0014:L3\u0010[)E@-\u0004N+<GSgK(+;=!|\n\u0011j\u0002ayw0A\u0001\u0001\u0015\u00050L";
      c[10] = long.class;
      d[10] = "java/lang/Long";
      c[11] = int.class;
      d[11] = "java/lang/Integer";
      c[12] = "w2-\u00112236)ZRm5\u0012uP.}NejB5l 5bKo\f";
      c[13] = "pQDAdO4U@\n\u0004\u000b$Y\u001e\u0006iqrU\u001f\u0016k\u000f2]\u0004\u0015\u0004K3V\u001e\u0018j\u001b;_Dx";
      c[14] = "=/\u0013lK$n7\u0005\u0005W)}+\u000eie\u007f8sU92;<s\u0006a\u0002t01i";
      c[15] = "1z\u000fg(Bs{\u0015wVPkm\u0006p\rSpI\u0004y+S\f,\u0004{8Qrl\f`;>2*\u001dd;So&StV";
      c[16] = "\u000b*`e8\u0016X2v\f$\u001bK.}`\u0016M\u000ev&7A\t\nvuhqF\u00064\u001a2|\u0006N#wopH^N";
      c[17] = "\\mvG1D\u0018ir\fQ\u0013\tlKE8\u001c\u000bo5\u00050\u0007\b\u0000q\u0004;\u001d\u0005n!\f2Ge";
      c[18] = "I\u001cO`E\u0004\u000f\u001cBtz/3\u001b\"X\u001b\u0016\u0018\u0000NSGD\t#,ME$.\u0004\u0017r\u001fEJ#\u0014{\u000bE.#Ii3&\u0006=#4\u0005$>.\u001ab\u0007\u00195]\u001954\u00109\u0004<s6\u0007.\f.U\"\u0006(3BC>\u00187\\\u0011s\b\u0013K \u0014T*;\u0019Z\"R:\u0016=$\u00030:\r\u0017/3\tD\u000f\u000b\u001aOb\u0017F\u0007\ns9BF\u000b\u0011\u0014k@\u0016\nc";
      c[19] = "\u0003kNn\u001bj\u0003!C|vhR/al\u0013j?oG`\u0012b\u0000/Xk\u0014\u0007";
   }

   static {
      Object[] var10 = new Object[]{
         "1\u000fIoJ/1\u000f^3F +D^-F5,5\u000ep\u0012",
         "[)-Ce/[):\u001fi Ab:\u0001i5F\u0013lY1~",
         "\u000fP\u0000\"OM\u0011X\u001am2]\u0011",
         boolean.class,
         "\u001a/|$s%\u0011 mk\u0012+\u001a+i1",
         "`Ay|\u0004jnH>t\u0003q#Is5\nRAv%d$SC|bU\tT}C\u001dI90{`\u0004B\\S`} s\u0000M]s'uXWDN'g/IN] `)kC\u0010 |\u0007bar\u0012\u007f\u0014J{g\u0002a]iXT-|'w?A\u0007[>Rxonb\u0015Fy\u001d8E/3xP\u0011H\u001f",
         ";W.\u0000\u0005\u00060X?Ox\u001e#_6\u0006",
         ".y\u00141cR pS9dImq\u001ex{xsri5\u007fp'mY::E2S|okU:Y[?X\b&)Wn2\u000b\u000bVK\u0010OS:}R\u000feX$-y\u0017:m\u001a$C\tCzsO\u00021@p\u0014Xr\u00049X/H\u0002\u0010kg-I\n\u0017I\u0004uLy\u000bx\n-kT?`R2+I\u0010\u007f",
         void.class,
         "8In\u0010d\u000b6@)\u0018c\u0010{AdYH'\"i%\u0011FR\u001aA\u0005Na#:H\u0011\u001bC\\ck$\u0016t5'\u001b7\t8\n7_(+D!\u001bJ&:O+\u0017\u001b5\u0017O+\rh'\u0017l7&M\u0014:L3\u0010[)E@-\u0004N+<GSgK(+;=!|\n\u0011j\u0002ayw0A\u0001\u0001\u0015\u00050L",
         long.class,
         int.class,
         "w2-\u00112236)ZRm5\u0012uP.}NejB5l 5bKo\f",
         "pQDAdO4U@\n\u0004\u000b$Y\u001e\u0006iqrU\u001f\u0016k\u000f2]\u0004\u0015\u0004K3V\u001e\u0018j\u001b;_Dx",
         "=/\u0013lK$n7\u0005\u0005W)}+\u000eie\u007f8sU92;<s\u0006a\u0002t01i",
         "1z\u000fg(Bs{\u0015wVPkm\u0006p\rSpI\u0004y+S\f,\u0004{8Qrl\f`;>2*\u001dd;So&StV",
         "\u000b*`e8\u0016X2v\f$\u001bK.}`\u0016M\u000ev&7A\t\nvuhqF\u00064\u001a2|\u0006N#wopH^N",
         "\\mvG1D\u0018ir\fQ\u0013\tlKE8\u001c\u000bo5\u00050\u0007\b\u0000q\u0004;\u001d\u0005n!\f2Ge",
         "I\u001cO`E\u0004\u000f\u001cBtz/3\u001b\"X\u001b\u0016\u0018\u0000NSGD\t#,ME$.\u0004\u0017r\u001fEJ#\u0014{\u000bE.#Ii3&\u0006=#4\u0005$>.\u001ab\u0007\u00195]\u001954\u00109\u0004<s6\u0007.\f.U\"\u0006(3BC>\u00187\\\u0011s\b\u0013K \u0014T*;\u0019Z\"R:\u0016=$\u00030:\r\u0017/3\tD\u000f\u000b\u001aOb\u0017F\u0007\ns9BF\u000b\u0011\u0014k@\u0016\nc",
         "\u0003kNn\u001bj\u0003!C|vhR/al\u0013j?oG`\u0012b\u0000/Xk\u0014\u0007"
      };
      c = var10;
      String[] var11 = new String[20];
      var11[3] = "java/lang/Boolean";
      var11[8] = "java/lang/Void";
      var11[10] = "java/lang/Long";
      var11[11] = "java/lang/Integer";
      d = var11;
   }
}
