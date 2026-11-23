package me.mioclient;

import io.netty.channel.Channel;
import io.netty.channel.EventLoop;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.session.Session;
import net.minecraft.util.crash.CrashException;

public class MioType0204 implements MioContract1416 {
   private static final CopyOnWriteArrayList m$$IY9JKra6rG3tSaS9bXmScBfZgU8QVwLHC6tKRCwWLpf1QQO5NMT6OJTxePy9FNu2Ql6U5B3JqAxsCFjfVfrInaDJmX5LPStMx = new CopyOnWriteArrayList();
   private static int protectionSeed = -838373830;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Channel var0) {
      Channel var2 = var0;
      EventLoop var10000 = var2.eventLoop();
      Runnable var10001 = () -> {
         MioEnum1439 var3x = MioEnum1439.FRIEND;
         MioType0973 var2x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
         List var1x = var2x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x);
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null) {
            Predicate<String> lambdaLocal5 = var0xx -> {
               String var2xx = var0xx;
               ClientPlayNetworkHandler var1xx = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
               return var1xx.getPlayerListEntry(var2xx) == null;
            };
            List var4x = var1x;
            var4x.removeIf(lambdaLocal5);
         } else {
            List var6 = var1x;
            var6.clear();
         }

         MinecraftClient var7x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         Session var8 = var7x.getSession();
         String var10003 = var8.getUsername();
         IntFunction<String[]> lambdaLocal10 = String[]::new;
         List var9x = var1x;
         MioType0299 var12 = new MioType0299(var10003, (String[])var9x.toArray(lambdaLocal10));
         Channel var11x = var0;
         var11x.writeAndFlush(var12);
      };
      TimeUnit var9 = TimeUnit.SECONDS;
      long var7 = 10L;
      long var5 = 0L;
      Runnable var4 = var10001;
      EventLoop var3 = var10000;
      io.netty.util.concurrent.ScheduledFuture var1 = var3.scheduleAtFixedRate(var4, var5, var7, var9);
      io.netty.util.concurrent.ScheduledFuture var11 = var1;
      CopyOnWriteArrayList var10 = m$$IY9JKra6rG3tSaS9bXmScBfZgU8QVwLHC6tKRCwWLpf1QQO5NMT6OJTxePy9FNu2Ql6U5B3JqAxsCFjfVfrInaDJmX5LPStMx;
      var10.add(var11);
   }

   public static void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(int var0) {
      CopyOnWriteArrayList var1 = m$$IY9JKra6rG3tSaS9bXmScBfZgU8QVwLHC6tKRCwWLpf1QQO5NMT6OJTxePy9FNu2Ql6U5B3JqAxsCFjfVfrInaDJmX5LPStMx;
      if (!var1.isEmpty()) {
         CopyOnWriteArrayList var10000 = m$$IY9JKra6rG3tSaS9bXmScBfZgU8QVwLHC6tKRCwWLpf1QQO5NMT6OJTxePy9FNu2Ql6U5B3JqAxsCFjfVfrInaDJmX5LPStMx;
         Consumer<ScheduledFuture> lambdaLocal3 = var0x -> {
            boolean var2x = true;
            ScheduledFuture var1x = var0x;
            var1x.cancel(var2x);
         };
         CopyOnWriteArrayList var2 = var10000;
         var2.forEach(lambdaLocal3);
         CopyOnWriteArrayList var4 = m$$IY9JKra6rG3tSaS9bXmScBfZgU8QVwLHC6tKRCwWLpf1QQO5NMT6OJTxePy9FNu2Ql6U5B3JqAxsCFjfVfrInaDJmX5LPStMx;
         var4.clear();
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      e[0] = ".F\u0011;\u0002^.F\u0006g\u000eQ4\r\u0006y\u000eD3|S&[";
      e[1] = "\u001f<8\u0013Sk\u00143)\\.s\u00074 \u0015";
      e[2] = "{=2$Rm{=%x^bav%f^wf\u0007p>\u000f";
      e[3] = "*\u0002\u0006\f\u001b`4\n\u001cCVz.\u0000\u0005\u001fGp.\u0017^>V}%\u0007\u0005\u0001Pq\u0006\u0016\u0004\u0018Gp";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = ">7#\u0014\t[ ?9[DA:5 \u0007UK:\"{6H^-\u0019;\"UG 3\u0014\u0007UO-\u001a<\u0006S";
      e[6] = "!)\f\r~Z?!\u0016B6Z%+\u000e\u0005?Ae\u000b\u0015\u0002#Z&-\b";
      e[7] = void.class;
      f[7] = "java/lang/Void";
      e[8] = "&=\u00030$1-2\u0012\u007fE?&9\u0016%";
      e[9] = "\rj\\yUk\u0010|\\tX~\nk\u0017{\u001eZ\u0012`\u001cc|p\u000bu";
      e[10] = "\u0010\u001e)oUI\u001b\u00118 )P\u0014\u0011>l\u0017@";
      e[11] = long.class;
      f[11] = "java/lang/Long";
      e[12] = "*<\u0015\u0010W#44\u000f_\u001a9.>\u0016\u0003\u000b3.)M%\u0010;%\b\r\u0018\r";
      e[13] = "\u001d{a>+\u001a\u0000ma%:\u0007\u0018:,? \r\u0001f=5 \u001aZG,8+\n\u0001x*4\b\u001b\u0000a=5";
      e[14] = "~E%j\u0018\u0004cS%g\u0015\u0011yDnhS3\u007fKej\u0018\u001c";
      e[15] = "4=\u001b\n3%:4\\\u00024>w5\u0011C\u0003|\u0000av l|;\f\u0004%ly?5\u007f\u00027'\u0011\u000bE\u000b\u0010\u0000\u00129Z\u000fc\u00125?TS\u0010\u0007i)\u007f(8&)*^1\b\u00014\u0002E\u00135\u001b\u0010\fA/8+/\u0012d5 )(/p43\u001a:\f}5\fz3lv2oy,\u001b\u0006\u001d\"\bllp\u001d\u001b";
      e[16] = "D\u00198hE(J\u0010\u007f`B3\u0007\u00112!\\\u0000s\u0006lkZ\u000f\u0018\u001b|s\u001d!~%|tc\u007f\u001a3zC|\u0005K\u0019xH|>n;L\u007f\u0014tj\n{aa\u0000\u0011Jb]} cNW0T${MeQ\u00144k\u001d@VT3\u0011\u000ebLi#J)swe\u0012\u007fHwKn\"h\u0012c_g\u0011\u001b5lQ\u0014";
      e[17] = "\u0013ene+v\rmt*Ij\np";
      e[18] = "$\u007f\u001d>f\u001c$\u007f\nbj\u0013>4\n|j\u00069EZ!;";
      e[19] = "2RY#KN2RN\u007fGA(\u0019NaGT/h\u001e?\u0016";
      e[20] = "t}^\n@_juDE\b_p\u007f\\\u0002\u0001D0LZ\u000e\nC}}\\\u000e";
      e[21] = "y\u0002\b[; g\n\u0012\u0014s }\u0000\nSz;=*\u0010NS }\u0000\nSz;";
      e[22] = "\u0006j^RM?sJU]\\p\u0012D^VX*f";
      e[23] = ")ws`V#4asm[6.v8b\u001d\u0014(y3`V;\u0006m){A2";
      e[24] = "Q\u0010T:jc_\u0019\u00132mx\u0012\u0018^sFOK0\u001f;H:s\u0018?doKS\u0011+1M4\n2\u001e<z]NB\r#6b^\u0006\u0012\u0001JIr\u0013\u001c\u0010AC~B\u000f=ACd1\u001d=b_O\u0014.\u0010B[y\u0002\u0013oNEm\u0017\u0011\u0016I;\u000e\u0012\u0012\u00015UH%0;dj\b M\u001aOihL?\u001aB";
      e[25] = int.class;
      f[25] = "java/lang/Integer";
      e[26] = "\\}\\r{?_y\\.\u001c5\u000bmeta5];[,w:Y\u0001^v 6\u0017}_tedg";
      e[27] = "C?s7\t>Gn7ot8\u0005)QK%6{8kW\u0012<Ifdk\u0015 gTTn8'uk1f\tgeNTw8;Qlut=\u0016F@t0\u0015!TW5vM\"BW<T\u0011\u0018bTO3/!\u0016xlT\u001e0n^|R$\u0004s`K`\u0017\u000fR@jR\b\u0006G{v4K\u001bcdH\u000b\u001e%Fwu1\u0015fHg\r`J;W8uzN<H\u0005";
      e[28] = "*Edf62.Xm}Z8,X={6\nx\u0019a,Z18H?`4b&X`\u001c";
      e[29] = "I\u001550T@S\u00112/iBON40\u0004yL+>#UBP\u0014j7\u0005\u0005\"\u0010lr\u0003H^\u0011n7Q8";
      e[30] = "5\t/\u0010\\0/\r(\u000fa#:Z \u0014au0\rr^_\"?X+n";
      e[31] = ";,X\u0019\u001be.nEY+\t\u0010-kuJ0;6\u0007~\u0016b*\u0015e`\u0014\u0002\r2^_Nci\u0015]VZc\r\u0015\u0000Db\u0000%\u000bj\u0019T\u0002\u001d\u0018SOV?\u0016kP\u0018e6\u001a2u^g!\r:gxs \u000b\u0005\u000bno>\u0014jX^Y5h\u0016]y{\u001d:lk\u007fk0\u001e\u0012J\u001dk+4\u0019z$\u0014>12HBR84d:DM $6DEU8)U";
      e[32] = "l&T7~\u0010o\"Tk\u0019\u0012,\u0017\bte\u0002WaR0s\u0003+`Pu!s";
      e[33] = "[P\u0000\u000b6\u0011\bN\u0010TJ\u001aZU\f\u000e&(\u000e\u0017SWJ\u0006SK\n\u0014:\u0007\nMl";
      e[34] = "\u0011\u0005t8\u001f9\u001f\u0018,%d{D\u001b{.\u0019dB2j\f\u0005pB\u0017L+\u0018m/Dt9\\mC\u001fq>]\u0000\u0010\u001es%\u0016fV\u0018vsd?J\u001eq0\u0002yL\u001b'BTm\u0012\u0016*,X`L\u0006\u0016s[8TKw!_{\u0013{";
      e[35] = "\t\u001d/m\u0004sX_v~j\"F\b/r.(_\u001dI0\u0014-B\u001ep>\tu_e";
      e[36] = "\u0014!7}[\\\u0017%7!<QH'C/W_/ah4\u0001RU%l%\u0007?\u001234}\f\u0001E<a$<";
      e[37] = "}adK\u00021gecT?5q\u0016xOV8\u00162}KQrzax^_Ix98\r\u0004#,6eP?";
      e[38] = "[I\u0007M\u0003_\n\u000b^^m\u001c\u0010P\u001dC$\u0005\u0006\u007f\u0005S\u0016\u0003j\f\u001cGWYTT\nHSc\u0005Q\n\u001f\u0006\u0007\u0018Z\u0006\u0015m";
      e[39] = "v~2\u0017zSt9yS\u0018R%'b\u0006|9w~5\u0001hEv|pS\u0018\u0002s}c\u001bd\u0003q81k";
      e[40] = "3S.\u0018\u0018\b(\r#s\u001a\u000f*U.\u001f(Xf\nus\u0006\u00064S4\u0003\u0007_25p\u0013\u0001\u0019/JrI\u0002\u001cV";
      e[41] = "E$\u0004H}\u0014F \u0004\u0014\u001a\u001c\u001a5T\t\u001aJ\u0010b\u0006C$\u001d\u001f7_s";
   }

   static {
      long[] var14 = new long[]{3601187335543957092L, 4917394801675685288L};
      c = var14;
      Long[] var15 = new Long[2];
      d = var15;
      Object[] var16 = new Object[]{
         ".F\u0011;\u0002^.F\u0006g\u000eQ4\r\u0006y\u000eD3|S&[",
         "\u001f<8\u0013Sk\u00143)\\.s\u00074 \u0015",
         "{=2$Rm{=%x^bav%f^wf\u0007p>\u000f",
         "*\u0002\u0006\f\u001b`4\n\u001cCVz.\u0000\u0005\u001fGp.\u0017^>V}%\u0007\u0005\u0001Pq\u0006\u0016\u0004\u0018Gp",
         boolean.class,
         ">7#\u0014\t[ ?9[DA:5 \u0007UK:\"{6H^-\u0019;\"UG 3\u0014\u0007UO-\u001a<\u0006S",
         "!)\f\r~Z?!\u0016B6Z%+\u000e\u0005?Ae\u000b\u0015\u0002#Z&-\b",
         void.class,
         "&=\u00030$1-2\u0012\u007fE?&9\u0016%",
         "\rj\\yUk\u0010|\\tX~\nk\u0017{\u001eZ\u0012`\u001cc|p\u000bu",
         "\u0010\u001e)oUI\u001b\u00118 )P\u0014\u0011>l\u0017@",
         long.class,
         "*<\u0015\u0010W#44\u000f_\u001a9.>\u0016\u0003\u000b3.)M%\u0010;%\b\r\u0018\r",
         "\u001d{a>+\u001a\u0000ma%:\u0007\u0018:,? \r\u0001f=5 \u001aZG,8+\n\u0001x*4\b\u001b\u0000a=5",
         "~E%j\u0018\u0004cS%g\u0015\u0011yDnhS3\u007fKej\u0018\u001c",
         "4=\u001b\n3%:4\\\u00024>w5\u0011C\u0003|\u0000av l|;\f\u0004%ly?5\u007f\u00027'\u0011\u000bE\u000b\u0010\u0000\u00129Z\u000fc\u00125?TS\u0010\u0007i)\u007f(8&)*^1\b\u00014\u0002E\u00135\u001b\u0010\fA/8+/\u0012d5 )(/p43\u001a:\f}5\fz3lv2oy,\u001b\u0006\u001d\"\bllp\u001d\u001b",
         "D\u00198hE(J\u0010\u007f`B3\u0007\u00112!\\\u0000s\u0006lkZ\u000f\u0018\u001b|s\u001d!~%|tc\u007f\u001a3zC|\u0005K\u0019xH|>n;L\u007f\u0014tj\n{aa\u0000\u0011Jb]} cNW0T${MeQ\u00144k\u001d@VT3\u0011\u000ebLi#J)swe\u0012\u007fHwKn\"h\u0012c_g\u0011\u001b5lQ\u0014",
         "\u0013ene+v\rmt*Ij\np",
         "$\u007f\u001d>f\u001c$\u007f\nbj\u0013>4\n|j\u00069EZ!;",
         "2RY#KN2RN\u007fGA(\u0019NaGT/h\u001e?\u0016",
         "t}^\n@_juDE\b_p\u007f\\\u0002\u0001D0LZ\u000e\nC}}\\\u000e",
         "y\u0002\b[; g\n\u0012\u0014s }\u0000\nSz;=*\u0010NS }\u0000\nSz;",
         "\u0006j^RM?sJU]\\p\u0012D^VX*f",
         ")ws`V#4asm[6.v8b\u001d\u0014(y3`V;\u0006m){A2",
         "Q\u0010T:jc_\u0019\u00132mx\u0012\u0018^sFOK0\u001f;H:s\u0018?doKS\u0011+1M4\n2\u001e<z]NB\r#6b^\u0006\u0012\u0001JIr\u0013\u001c\u0010AC~B\u000f=ACd1\u001d=b_O\u0014.\u0010B[y\u0002\u0013oNEm\u0017\u0011\u0016I;\u000e\u0012\u0012\u00015UH%0;dj\b M\u001aOihL?\u001aB",
         int.class,
         "\\}\\r{?_y\\.\u001c5\u000bmeta5];[,w:Y\u0001^v 6\u0017}_tedg",
         "C?s7\t>Gn7ot8\u0005)QK%6{8kW\u0012<Ifdk\u0015 gTTn8'uk1f\tgeNTw8;Qlut=\u0016F@t0\u0015!TW5vM\"BW<T\u0011\u0018bTO3/!\u0016xlT\u001e0n^|R$\u0004s`K`\u0017\u000fR@jR\b\u0006G{v4K\u001bcdH\u000b\u001e%Fwu1\u0015fHg\r`J;W8uzN<H\u0005",
         "*Edf62.Xm}Z8,X={6\nx\u0019a,Z18H?`4b&X`\u001c",
         "I\u001550T@S\u00112/iBON40\u0004yL+>#UBP\u0014j7\u0005\u0005\"\u0010lr\u0003H^\u0011n7Q8",
         "5\t/\u0010\\0/\r(\u000fa#:Z \u0014au0\rr^_\"?X+n",
         ";,X\u0019\u001be.nEY+\t\u0010-kuJ0;6\u0007~\u0016b*\u0015e`\u0014\u0002\r2^_Nci\u0015]VZc\r\u0015\u0000Db\u0000%\u000bj\u0019T\u0002\u001d\u0018SOV?\u0016kP\u0018e6\u001a2u^g!\r:gxs \u000b\u0005\u000bno>\u0014jX^Y5h\u0016]y{\u001d:lk\u007fk0\u001e\u0012J\u001dk+4\u0019z$\u0014>12HBR84d:DM $6DEU8)U",
         "l&T7~\u0010o\"Tk\u0019\u0012,\u0017\bte\u0002WaR0s\u0003+`Pu!s",
         "[P\u0000\u000b6\u0011\bN\u0010TJ\u001aZU\f\u000e&(\u000e\u0017SWJ\u0006SK\n\u0014:\u0007\nMl",
         "\u0011\u0005t8\u001f9\u001f\u0018,%d{D\u001b{.\u0019dB2j\f\u0005pB\u0017L+\u0018m/Dt9\\mC\u001fq>]\u0000\u0010\u001es%\u0016fV\u0018vsd?J\u001eq0\u0002yL\u001b'BTm\u0012\u0016*,X`L\u0006\u0016s[8TKw!_{\u0013{",
         "\t\u001d/m\u0004sX_v~j\"F\b/r.(_\u001dI0\u0014-B\u001ep>\tu_e",
         "\u0014!7}[\\\u0017%7!<QH'C/W_/ah4\u0001RU%l%\u0007?\u001234}\f\u0001E<a$<",
         "}adK\u00021gecT?5q\u0016xOV8\u00162}KQrzax^_Ix98\r\u0004#,6eP?",
         "[I\u0007M\u0003_\n\u000b^^m\u001c\u0010P\u001dC$\u0005\u0006\u007f\u0005S\u0016\u0003j\f\u001cGWYTT\nHSc\u0005Q\n\u001f\u0006\u0007\u0018Z\u0006\u0015m",
         "v~2\u0017zSt9yS\u0018R%'b\u0006|9w~5\u0001hEv|pS\u0018\u0002s}c\u001bd\u0003q81k",
         "3S.\u0018\u0018\b(\r#s\u001a\u000f*U.\u001f(Xf\nus\u0006\u00064S4\u0003\u0007_25p\u0013\u0001\u0019/JrI\u0002\u001cV",
         "E$\u0004H}\u0014F \u0004\u0014\u001a\u001c\u001a5T\t\u001aJ\u0010b\u0006C$\u001d\u001f7_s"
      };
      e = var16;
      String[] var17 = new String[42];
      var17[4] = "java/lang/Boolean";
      var17[7] = "java/lang/Void";
      var17[11] = "java/lang/Long";
      var17[25] = "java/lang/Integer";
      f = var17;
   }
}
