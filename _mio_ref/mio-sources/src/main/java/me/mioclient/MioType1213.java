package me.mioclient;

import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import org.lwjgl.glfw.GLFW;

public final class MioType1213 implements MioContract1416 {
   private static final Map m$$NrqvBvHR8hx3LxHc0MmlGzoKtNXxGsIT1txIgGlibUDWI0h6BUBoqX8RmW9hYKGmCXRTeSIZjWiuYoIYmLJVcyDgV4vgboCPn;
   private static int protectionSeed = -1726865468;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] g;
   private static final Long[] h;
   private static final Object[] i;
   private static final String[] j;

   private MioType1213() {
   }

   public static String m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Keybind var0) {
      int var2 = -1423410056;
      Keybind var1 = var0;
      int var10000 = var1.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var2);
      int var4 = -235941614;
      Keybind var3 = var0;
      boolean var6 = var3.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var4);
      int var5 = var10000;
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5, var6);
   }

   public static String m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(int var0, boolean var1) {
      if (var0 < 0) {
         return recoveredText$0();
      }

      if (var1) {
         return new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1());
      }

      KeyInput var2 = new KeyInput(var0, 0, 0);
      Key var3 = InputUtil.fromKeyCode(var2);
      String var10000 = var3.getTranslationKey();
      String var10001 = recoveredText$2();
      String var6 = "";
      String var5 = var10001;
      String var4 = var10000;
      var10000 = var4.replaceAll(var5, var6);
      String var9 = "_";
      String var8 = ".";
      String var7 = var10000;
      String var10 = var7.replace(var8, var9);
      return var10.toUpperCase();
   }

   public static Keybind m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb(String var0, int var1) {
      Locale var7 = Locale.ROOT;
      String var6 = var0;
      String var2 = var6.toLowerCase(var7);
      String var9 = recoveredText$3();
      String var8 = var2;
      if (var8.startsWith(var9)) {
         int var11 = (16777732 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216;
         String var10 = var2;
         String var30 = var10.substring(var11);

         try {
            String var12 = var30;
            int var33 = Integer.parseInt(var12);
            boolean var14 = true;
            int var13 = var33;
            return Keybind.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var14);
         } catch (NumberFormatException var29) {
            throw new IllegalArgumentException(
               new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var30)
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$4())
            );
         }
      } else {
         Map var10000 = m$$NrqvBvHR8hx3LxHc0MmlGzoKtNXxGsIT1txIgGlibUDWI0h6BUBoqX8RmW9hYKGmCXRTeSIZjWiuYoIYmLJVcyDgV4vgboCPn;
         Locale var16 = Locale.ROOT;
         String var15 = var2;
         String var18 = var15.toUpperCase(var16);
         Map var17 = var10000;
         Integer var3 = (Integer)var17.get(var18);
         if (var3 != null) {
            Integer var19 = var3;
            int var32 = var19;
            boolean var21 = false;
            int var20 = var32;
            return Keybind.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21);
         } else {
            String var24 = ".";
            String var23 = "_";
            String var22 = var2;
            String var4 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22.replace(var23, var24))
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5());
            String var25 = var4;
            Key var5 = InputUtil.fromTranslationKey(var25);
            Key var26 = var5;
            int var31 = var26.getCode();
            boolean var28 = false;
            int var27 = var31;
            return Keybind.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var27, var28);
         }
      }
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Keybind var0) {
      int var2 = -235941614;
      Keybind var1 = var0;
      if (var1.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var2)) {
         int var4 = -1423410056;
         Keybind var3 = var0;
         int var10000 = var3.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var4);
         int var6 = 1324550072;
         int var5 = var10000;
         return m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var5, var6);
      } else {
         int var8 = -1423410056;
         Keybind var7 = var0;
         int var9 = var7.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var8);
         return m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var9);
      }
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(KeyBinding var0) {
      Key var1 = var0.boundKey;
      Key var2 = var1;
      if (var2.getCategory() == Type.MOUSE) {
         Key var3 = var1;
         int var10000 = var3.getCode();
         int var5 = 1324550072;
         int var4 = var10000;
         return m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var4, var5);
      } else {
         Key var6 = var1;
         int var7 = var6.getCode();
         return m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var7);
      }
   }

   public static boolean m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(int var0) {
      if (var0 <= 7) {
         return false;
      }

      MinecraftClient var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var2 = var1.getWindow();
      long var10000 = var2.getHandle();
      int var5 = var0;
      long var3 = var10000;
      return GLFW.glfwGetKey(var3, var5) == 1;
   }

   public static boolean m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(int var0, int var1) {
      MinecraftClient var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var3 = var2.getWindow();
      long var10000 = var3.getHandle();
      int var6 = var0;
      long var4 = var10000;
      return GLFW.glfwGetMouseButton(var4, var6) == 1;
   }

   public static boolean m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(int var0) {
      MinecraftClient var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var2 = var1.getWindow();
      long var10000 = var2.getHandle();
      int var5 = (16843602 + (var0 & 3) ^ 512) - (var0 & 65536) ^ 16777216;
      long var3 = var10000;
      return GLFW.glfwGetKey(var3, var5) == 1;
   }

   public static boolean m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE(int var0) {
      MinecraftClient var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var2 = var1.getWindow();
      long var10000 = var2.getHandle();
      int var3 = -1518771119;
      int var10001 = (Integer.reverseBytes(var3) ^ var0 - 37) + 43 << 16;
      int var4 = -1518771119;
      int var5 = (var10001 | (Integer.reverseBytes(var4) ^ var0 - 37) + 43 >>> 16) ^ -1726865427;
      int var8 = Integer.reverse(var5) - 37;
      long var6 = var10000;
      return GLFW.glfwGetKey(var6, var8) == 1;
   }

   public static boolean m$$UFHktAeURm2p60FKzmLd8dpC6NzJvUI72c4oW4DbQJhy0XKHDjsEyMMu9Qd3vCz4h1ouzyqRvKAvkfZPFKyhZtmVRZ3xpj15F(int var0) {
      MinecraftClient var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var2 = var1.getWindow();
      long var10000 = var2.getHandle();
      int var5 = (int)(7295720L ^ var0 >>> 8);
      long var3 = var10000;
      return GLFW.glfwGetKey(var3, var5) == 1;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Keybind var0, Key var1) {
      Key var2 = var1;
      if (var2.getCategory() == Type.MOUSE) {
         int var4 = -235941614;
         Keybind var3 = var0;
         if (!var3.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var4)) {
            return false;
         }
      }

      int var6 = -1423410056;
      Keybind var5 = var0;
      int var10000 = var5.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var6);
      Key var7 = var1;
      return var10000 == var7.getCode();
   }

   public static Map m$$kkG31uJo2o2sIldInlnfMoMUHT8lKH8FwaQKlC8pH6KlzIJCBkMFs9TqusNfFif6ijWZ6vmvwnxiAmqnZqnHSNb4qysWRhaSG(int var0) {
      return m$$NrqvBvHR8hx3LxHc0MmlGzoKtNXxGsIT1txIgGlibUDWI0h6BUBoqX8RmW9hYKGmCXRTeSIZjWiuYoIYmLJVcyDgV4vgboCPn;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static void a() {
      i[0] = "\u000b\t%$PK\u0005\u0000b,WPH\u0001/mSP$\u0018G:WJW\u0005m\u0013\u000bB\u0016\u0006[\u007fw\u0014\u0002:j3Ku2Y|}T~\u0000\nC\u0018\u007fI5:g\"@o\nTX }cT\u0018[\u0010o\\5+x{@]/\u0015\\;zO\u001e\u0014~}@a2\u0000J\rsJ7\u0005`\u001bHr)\u0002:\u001epa+%{#[";
      i[1] = int.class;
      j[1] = "java/lang/Integer";
      i[2] = boolean.class;
      j[2] = "java/lang/Boolean";
      i[3] = "\u0011jw\fn\u0006\u001fc0\u0004i\u001dRb}Eo+\u0010N\u000b\u00106_8i\u0018#cP&\\5%u3Ll`\u00071\u001a1u3\u0005P\u00108d2\u000f`\u001d\u001eZ\u0015\u0015R\u001c-_)\u001bv\u0007\u0005G\u00030t_1d6RL\u0001\u00197\u001b\u0007i*,F)$]\u001a:h\u000fYv;.:`7N#?6(\u0000^*\rB\u00181o";
      i[4] = "/;g\u000bvo$4vD\u000bw73\u007f\r";
      i[5] = "\u0007%\u0019O\u0002\u0000\f*\b\u0000o\u0004\f6<K]\u0019\b*\fK";
      i[6] = "u>q-R\bu>fq^\u0007oufo^\u0012h\u000465\bT";
      i[7] = "\u000fycKEN\u000fyt\u0017IA\u00152t\tIT\u0012C&T\u0011\u0017Y";
      i[8] = "F\u007f8a2/F\u007f/=> \\4/#>5[E\u007fyhs\fy .,5w)|y";
      i[9] = "\u0013\u0001CJLF\u0018\u000eR\u0005+D\r\u0005RN\u0010";
      i[10] = "w\u00039\bx0i\u000b#G\u001b$m";
      i[11] = "V\t\u0015\rC\u0000]\u0006\u0004B\"\u000eV\r\u0000\u0018";
      i[12] = "\"<PS\u00067<4J\u001cd-+<JW";
      i[13] = "\u0016P])\u0019J\u0016PJu\u0015E\f\u001bJk\u0015P\u000bj\u001a1C\u0016\\VEf\u0007P'\u0006\u00190";
      i[14] = "HMhue-HM\u007f)i\"R\u0006\u007f7i7Uw-k<u";
      i[15] = long.class;
      j[15] = "java/lang/Long";
      i[16] = "\u0010\u0017\u000e\u0005\bM\u0010\u0017\u0019Y\u0004B\n\\\u0019G\u0004W\r-I\u001aU";
      i[17] = "PO\u0001\u0000Z*UZ\n\u0000Q1YJHiz\u001bh";
      i[18] = "w\u001b%&p\u0005i\u0013?i\u0013\u0011m^\u0016)*\u0002d";
      i[19] = "s\bX\u0011K8}\u0001\u001f\u0019L#0\u0000RXg\u0014i(\u0013\u0010iaQ\u00003ON\u0010q\t'\u001alo(*\u0012\u0017[\u0006lZ\u0001\b\u00179|\u001e\u001e*k\u0012P\u000b\u0010;`\u0018\\Z\u0003\u0016`\u0018F)\u0011\u0016C\u0004m\f\";c\u0000[\u001a\u001fDo\u001eO\u000f\u001d=h`,\n\u001e*\u0014\u000ej=<\u0010E1*8A1n2JT31c";
      i[20] = "dKGl\u0007R\u0011rYd\u001d\u001drf])4]KuT6";
      i[21] = "\u0016\u007fb|`MTa)h\u0006HNe\u0005\u007fbTE\u0019%}lYL\"j{v)";
      i[22] = "P^\u001d\u0006V\f\u0012@V\u00120\u0016\u0007\\Y\u0001w\u0006nFO\u0006@\fU\tI\u001c0V\b\u0001N\nT\u0014\u0016JZl";
      i[23] = "z,$jc\u0011\"-1yXMlk0x?T\f\u001f\u000f{\u001ap:\u001a\fWb\u0015\u0019\u001d5`\u0006Y\u0019+5H\u0007G*+\u0016K&\u0014,\r+@\u0012x;'qX C/\t%m$V\u0002'/peR\u0006;w2%\u0012<\u001fpV e8<pF\u001cS*;/d6b\u0004.\u00173\u001dy}x'r5F1\n\u0018\t&C*7.2iE0Gsh#\u0013&}!f=N@}515X=;;p8(";
      i[24] = "b\u001aYyf%t\bTEo9 \rX\u0005tdP^\u001a\u0007du5\u0012\u0004\u0019Cle\u001a#uwP@\b\u001d\u001cI[`/X\u001a4Wq\b\u0018~FE3]\u001c{QnQ\u0001#\u0003hIO)\u0004\u0004R.l\u0006+\u007fKOW\u001aY}A-L8\n\u001akYP\u0007\u001b\b4Uf<\u001e'imr\u0001'\u001ba$n\u0002e;a\u007f|\u0007^tge\fZ\u0004>1s6\b\n l\u0015";
      i[25] = "\u0014OV\u0018DRFBWQ;ULAL\u0010;\u0007UG\u0007\\\u0003H\u0012\u0004Ia\u0004GP\f\u000bYK\u0000\u0013B6\nY\u0001\u0017EO\\Q\u0000@=";
      i[26] = "u\u0003(sY%3\ri~)#2\u0016kbS9)\u0013\u0010`B2?\u0018+/D(OFo&D(2\u0000agIX";
      i[27] = "x~^w\r2r{Mxc\u000eP\u007fpG\u00027{d\u001cL^ejG~R\\\u0005M`Em\u0006d)GFd\u0012dMG\u001bv*\u0007eYq+\u001c\u0005]JH}\u001e8V9K*-1Z`nl/&Mh|J;'KW\u0010\\'9T8Cl\u00112(DFK3\u001az>pM#7^@Q/#,tKa\u0016\n%{mL(\u001emli!h\b6dc\u001a'\u000e,\u0014";
      i[28] = "ox$t}\u000en02y\u0014\u00003v>ux2b6o*\u0014\f'e4\u007f*\u0018or0\u0012";
      i[29] = "xr;\n]U>|z\u0007-R/ug\u000eFE\u000bigg\u0017Wz`s\u001aQY;m\u0003]R\u0010/}~\u001b\\Q\"\r9\u0018\u0015E2p\u007f\u0016THB";
      i[30] = "`r'_3fgrdQX;0i9I4\td)e\u0012X 6\u007f)Jco0eY";
      i[31] = "q\u001fIG\\t#\u0012H\u000e#y! OBY\u007f\"\u0016)S\u0013z&\u0001\u0011\u0007\u001dg.m\u0017LCg0\u0007EAB.O";
      i[32] = "b] z\u001a\u001a Ckn|\u00041Etj\u0007\u0013\\Erz\f\u001ag\nt`|\u00007QitGO1K\u0019";
      i[33] = "aN|\t1c1Z/\u0012KlfH,\u0007'^1\u000erPp\t:F6\u0006\"b;\u000e \u000bK";
      i[34] = "S8%9\u0004\bG<q+8\r\\?1\u001bU\u001e}63/U(E-23^bQ(!>U\\E`6:8\u001cS;>0\u0003SU!N*S\bH5ueU\u00128";
      i[35] = "2 c\u0013\b$5  \u001dcyb;}\u0005\u000fK6{![c&p\u007fp\u0012\u001e`~>}b";
      i[36] = "\nr+}\u00035\u001ev\u007fo?0\u0005u?_R#\"v1\u0010V&\u000eq-.Bn\u0019u@nT5\u0011\u007f{!R/ae+zO;Z*-`?";
      i[37] = "B?\u0015g\u0001\u0016T-\u0018[\b\n\u0000\u0016Y\u0003\u0004kb\u0006hd\tHH\u001cR\u0019\u0000JUwW\u001e+`p6O\u0019\u0003cO%h>PCo \u0010dRbj\n\u0016\u0001\\i\u001d\u0003p\u0001+{\u00116D\u0002Teq9F\u0017Q|P\u0004v\u0017\u001cFt8ib\u0007|s\u007fb\u0018\u0016mJxV2\u001dFO-[<$`N<)%\u0006L\\\"\u0012j\u0000V,8B1\u001dB\u0017wD+m";
      i[38] = "E (VO6\u0003.i[?0\u00036jGD\u0014\u001e#p;\u00054G2`FC:\u0006?\u0010\u0002^0D9*PP.\u0019_";
      i[39] = "\"\u001eAc\u0007!`\u0000\nwa?q\u0006\u0015s\u001a(V\t\u0004d\u001aEb\u0013\u0012y\u0005~-\u0015\b\t\u001f.v\b\u001c2P(lx";
      i[40] = "Frc*Qq\u0000|\"'!v\u0011u?.Ja|6!!^`Ap5\u007fA\fGw=8M1\u0001cc'!6\u0003567\\p\rt;G";
      i[41] = "Y_% -\u0000\u000bR$iR\u0005\nQEf-\u0010V\u0010})jS\u0018-z&([Z\u00155ak\u0015g";
      i[42] = "BNGri=\u001aORaRaT\tFK\u001cX\u0014I`*=[1E` bF=|tM\u0010M\u001f@Ii6u\u0017l\u0019X-\\@UwN5G\u001f\u007f\u0015`k~\u0002\u001bc{\b{;NRl4>\u001czWokf*t\u0011pku2]bZ\u0010?\u0018^fj\u0012O%]dM\rGH\u001eq*9yBh`\u0011,o\u0012UM*ci\b%\u0010p)?\u001e\u001fB~7bx";
      i[43] = "r\u0015\u007f\u0006/hq\u001d-\u001a\u0015r#\u0011'\u0000y@wPvW(\u0017sU?Yh{*R*\u0006\u0015*)\u00136\f--)P8g";
      i[44] = "6\b=Vr\u00145\u0000oJH\u000eg\feP$<3M4\u0007qk0\u000f=Z8\u0016v\u0001|WHVm\u000et\\pQmMz7";
      i[45] = "JxlE\u0010\u0005\u0012yyV+Y\\?M\u001cr\u0001\u0017kzVwc?hxGy\\\u001du<\u0019Tz\u001fbZ\u001fO\u0005JsA\u0018T\u0005 V}\u001cfM=(zlZ\u0005,v>AMF5,CbhW).M\u001cK^\")?Fkx4sfgvcKa\\~k[@r=\u001a\u0017mAt=\u001clz\u001cvI&UW\u001acf\u001d\u001aQ\u0000\u0013|MAL\u0014(3K[<Iry\u001dM\u0006\u001b|g@+";
      i[46] = "\u007fL\u001f(n*9B^%\u001e+\"n_=s-\u000eZ\\(\u001eg8\bZ9%59SLE$(}^W8b&<S'";
      i[47] = "\r\n%\u0014X\u0011\n\nf\u001a3L]\u0011;\u0002_~\tQg_3\u0018]\u0011aXIY\tV<e";
      i[48] = "oMPn\u000e&)C\u0011c~'2o\u0010{\u0013!\u001e[\u0013n~a*\n\u0005s\u0003'$K\b\u0003";
      i[49] = "z \\\\X-<.\u001dQ(,'\u001b\u0003NE*\u000b6\u001f\\(`=d\u0019M\u00132<?\u000f1\u0012/x2\u0014LT!9?d";
      i[50] = "Bmo{24\u0000s$oT(\u0015q-|\u00156\u0000\u000blnl=\fv*`-0|u={$4G:;aT";
      i[51] = " \u001c[!%46\u000eV\u001d,(b9'L\"Vs\u0003;{(d-\f\u0007|4J\u001f<\u0002Q3X Y\n`sH\u0005<\u001bQ/|'\u001d\u0018T\u0002k\u000b\u001c\\|5y\u001c]\u001a$6o\u001cT8x\fO\u001f'_F5;3\u00048w$C\u0015\u0014>M\u0010^+#\f~\u001b\u007f\u000b\u0002>a\u0012j0\u001eX\"\u000fN/ gc\"n>\u0001\\,$tN\\\u0006frbt\u000e\bx/\u0004 \u001c[!%46\u000eV\u001d";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NONE";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "MOUSE\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "key.keyboard.";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "mouse";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Unknown mouse key: \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "key.keyboard.\u0001";
   }

   static {
      String[] var47 = new String[]{
         "\u00f6\u00d4\u00e7",
         "x\u00a9{6_",
         "\u00e2\u00e0\u0095\u00ff",
         "\u00ce\u00a3\u008d\u0000\u00b20",
         "\u00fd\u00e7\u00c2j",
         "\u0000>\u007f\u00f9\u00fdM=@",
         "b\u00ab\u00d8\u00b8r\u00c3\u00a2\u00c1\u009as\u00e6\u009fb\u00ce\u00ee\u0098\u00a2\u00e0\"`",
         "x\u001dpD3\u0006\u0019k\u001a\"\u00b3md",
         "H\u001e\u00b86\u00ad\u00fe",
         "\u008a\u00f0\u0001'",
         "\u00bb\u00dc?\u00e6q",
         "NW|\u001b1",
         "\u00a8\tj\u00c6pVqa\u0017c\u0012EPA"
      };
      c = var47;
      String[] var48 = new String[13];
      d = var48;
      long[] var49 = new long[]{
         -5877699758265906377L,
         -2522550773466640600L,
         6910675874636913216L,
         3537736783245345793L,
         -5189628316123878585L,
         4818192947813349273L,
         9061164777350154569L,
         -7489916475128406116L,
         7004018260343552265L,
         7727912995530655517L,
         -8299221111878298740L,
         -4749509625200044399L,
         1358865972355843043L,
         -4010581336494725071L,
         3854067651755578244L,
         -2817150205638662605L,
         -3812332990714359063L,
         1426601065986559599L,
         6098317165714564550L,
         -5865528010890728142L,
         2681822114024476821L,
         -1326372691993255520L,
         -5900965306220527675L,
         2660691516123000407L,
         -2386032538429733331L,
         6902038942229365051L,
         1116438583936779726L,
         -5844548346017557788L,
         -5924682343686419184L,
         -5150961953831373346L,
         158270628243575081L,
         7193329351322057372L,
         3130158719355807130L,
         -6316643093111769756L,
         -5928588421159649373L,
         -1611700063018416560L,
         -6992070812614458109L,
         -3291005404619693239L,
         -1387902874390182748L,
         -6553362042971813276L,
         -4015590660919815648L,
         2666250357661245523L,
         -7472585891809130297L,
         -8673135082374688109L,
         5663397361518251299L,
         8862904446460794949L,
         3773166572245485610L,
         -929206650426030951L,
         -7927601656097176825L,
         -2976243551983631218L,
         8438613010123861025L,
         -4948112593048278276L,
         -1683361296943238186L,
         8243350806596818172L,
         6113972771095776571L,
         7908244528984472234L,
         2400475222937678434L,
         2736634061618614512L,
         -141584806501878956L,
         -4157162257384681663L,
         7308599685255627866L,
         3447163918852082551L,
         7368131252008633936L,
         3197753805915993540L,
         -8347834536621817296L,
         -1087927998068396910L,
         -638962067875680381L
      };
      e = var49;
      Integer[] var50 = new Integer[67];
      f = var50;
      long[] var51 = new long[]{
         7519063860413298352L,
         2456500469794596077L,
         2813319149297624779L,
         4143915581816839181L,
         8580241392044259719L,
         5091934975367117731L,
         2665448915734295473L,
         3726579699033175313L,
         5228644114274755211L,
         4153386498773047011L,
         1619965459511982796L
      };
      g = var51;
      Long[] var52 = new Long[11];
      h = var52;
      Object[] var53 = new Object[]{
         "\u000b\t%$PK\u0005\u0000b,WPH\u0001/mSP$\u0018G:WJW\u0005m\u0013\u000bB\u0016\u0006[\u007fw\u0014\u0002:j3Ku2Y|}T~\u0000\nC\u0018\u007fI5:g\"@o\nTX }cT\u0018[\u0010o\\5+x{@]/\u0015\\;zO\u001e\u0014~}@a2\u0000J\rsJ7\u0005`\u001bHr)\u0002:\u001epa+%{#[",
         int.class,
         boolean.class,
         "\u0011jw\fn\u0006\u001fc0\u0004i\u001dRb}Eo+\u0010N\u000b\u00106_8i\u0018#cP&\\5%u3Ll`\u00071\u001a1u3\u0005P\u00108d2\u000f`\u001d\u001eZ\u0015\u0015R\u001c-_)\u001bv\u0007\u0005G\u00030t_1d6RL\u0001\u00197\u001b\u0007i*,F)$]\u001a:h\u000fYv;.:`7N#?6(\u0000^*\rB\u00181o",
         "/;g\u000bvo$4vD\u000bw73\u007f\r",
         "\u0007%\u0019O\u0002\u0000\f*\b\u0000o\u0004\f6<K]\u0019\b*\fK",
         "u>q-R\bu>fq^\u0007oufo^\u0012h\u000465\bT",
         "\u000fycKEN\u000fyt\u0017IA\u00152t\tIT\u0012C&T\u0011\u0017Y",
         "F\u007f8a2/F\u007f/=> \\4/#>5[E\u007fyhs\fy .,5w)|y",
         "\u0013\u0001CJLF\u0018\u000eR\u0005+D\r\u0005RN\u0010",
         "w\u00039\bx0i\u000b#G\u001b$m",
         "V\t\u0015\rC\u0000]\u0006\u0004B\"\u000eV\r\u0000\u0018",
         "\"<PS\u00067<4J\u001cd-+<JW",
         "\u0016P])\u0019J\u0016PJu\u0015E\f\u001bJk\u0015P\u000bj\u001a1C\u0016\\VEf\u0007P'\u0006\u00190",
         "HMhue-HM\u007f)i\"R\u0006\u007f7i7Uw-k<u",
         long.class,
         "\u0010\u0017\u000e\u0005\bM\u0010\u0017\u0019Y\u0004B\n\\\u0019G\u0004W\r-I\u001aU",
         "PO\u0001\u0000Z*UZ\n\u0000Q1YJHiz\u001bh",
         "w\u001b%&p\u0005i\u0013?i\u0013\u0011m^\u0016)*\u0002d",
         "s\bX\u0011K8}\u0001\u001f\u0019L#0\u0000RXg\u0014i(\u0013\u0010iaQ\u00003ON\u0010q\t'\u001alo(*\u0012\u0017[\u0006lZ\u0001\b\u00179|\u001e\u001e*k\u0012P\u000b\u0010;`\u0018\\Z\u0003\u0016`\u0018F)\u0011\u0016C\u0004m\f\";c\u0000[\u001a\u001fDo\u001eO\u000f\u001d=h`,\n\u001e*\u0014\u000ej=<\u0010E1*8A1n2JT31c",
         "dKGl\u0007R\u0011rYd\u001d\u001drf])4]KuT6",
         "\u0016\u007fb|`MTa)h\u0006HNe\u0005\u007fbTE\u0019%}lYL\"j{v)",
         "P^\u001d\u0006V\f\u0012@V\u00120\u0016\u0007\\Y\u0001w\u0006nFO\u0006@\fU\tI\u001c0V\b\u0001N\nT\u0014\u0016JZl",
         "z,$jc\u0011\"-1yXMlk0x?T\f\u001f\u000f{\u001ap:\u001a\fWb\u0015\u0019\u001d5`\u0006Y\u0019+5H\u0007G*+\u0016K&\u0014,\r+@\u0012x;'qX C/\t%m$V\u0002'/peR\u0006;w2%\u0012<\u001fpV e8<pF\u001cS*;/d6b\u0004.\u00173\u001dy}x'r5F1\n\u0018\t&C*7.2iE0Gsh#\u0013&}!f=N@}515X=;;p8(",
         "b\u001aYyf%t\bTEo9 \rX\u0005tdP^\u001a\u0007du5\u0012\u0004\u0019Cle\u001a#uwP@\b\u001d\u001cI[`/X\u001a4Wq\b\u0018~FE3]\u001c{QnQ\u0001#\u0003hIO)\u0004\u0004R.l\u0006+\u007fKOW\u001aY}A-L8\n\u001akYP\u0007\u001b\b4Uf<\u001e'imr\u0001'\u001ba$n\u0002e;a\u007f|\u0007^tge\fZ\u0004>1s6\b\n l\u0015",
         "\u0014OV\u0018DRFBWQ;ULAL\u0010;\u0007UG\u0007\\\u0003H\u0012\u0004Ia\u0004GP\f\u000bYK\u0000\u0013B6\nY\u0001\u0017EO\\Q\u0000@=",
         "u\u0003(sY%3\ri~)#2\u0016kbS9)\u0013\u0010`B2?\u0018+/D(OFo&D(2\u0000agIX",
         "x~^w\r2r{Mxc\u000eP\u007fpG\u00027{d\u001cL^ejG~R\\\u0005M`Em\u0006d)GFd\u0012dMG\u001bv*\u0007eYq+\u001c\u0005]JH}\u001e8V9K*-1Z`nl/&Mh|J;'KW\u0010\\'9T8Cl\u00112(DFK3\u001az>pM#7^@Q/#,tKa\u0016\n%{mL(\u001emli!h\b6dc\u001a'\u000e,\u0014",
         "ox$t}\u000en02y\u0014\u00003v>ux2b6o*\u0014\f'e4\u007f*\u0018or0\u0012",
         "xr;\n]U>|z\u0007-R/ug\u000eFE\u000bigg\u0017Wz`s\u001aQY;m\u0003]R\u0010/}~\u001b\\Q\"\r9\u0018\u0015E2p\u007f\u0016THB",
         "`r'_3fgrdQX;0i9I4\td)e\u0012X 6\u007f)Jco0eY",
         "q\u001fIG\\t#\u0012H\u000e#y! OBY\u007f\"\u0016)S\u0013z&\u0001\u0011\u0007\u001dg.m\u0017LCg0\u0007EAB.O",
         "b] z\u001a\u001a Ckn|\u00041Etj\u0007\u0013\\Erz\f\u001ag\nt`|\u00007QitGO1K\u0019",
         "aN|\t1c1Z/\u0012KlfH,\u0007'^1\u000erPp\t:F6\u0006\"b;\u000e \u000bK",
         "S8%9\u0004\bG<q+8\r\\?1\u001bU\u001e}63/U(E-23^bQ(!>U\\E`6:8\u001cS;>0\u0003SU!N*S\bH5ueU\u00128",
         "2 c\u0013\b$5  \u001dcyb;}\u0005\u000fK6{![c&p\u007fp\u0012\u001e`~>}b",
         "\nr+}\u00035\u001ev\u007fo?0\u0005u?_R#\"v1\u0010V&\u000eq-.Bn\u0019u@nT5\u0011\u007f{!R/ae+zO;Z*-`?",
         "B?\u0015g\u0001\u0016T-\u0018[\b\n\u0000\u0016Y\u0003\u0004kb\u0006hd\tHH\u001cR\u0019\u0000JUwW\u001e+`p6O\u0019\u0003cO%h>PCo \u0010dRbj\n\u0016\u0001\\i\u001d\u0003p\u0001+{\u00116D\u0002Teq9F\u0017Q|P\u0004v\u0017\u001cFt8ib\u0007|s\u007fb\u0018\u0016mJxV2\u001dFO-[<$`N<)%\u0006L\\\"\u0012j\u0000V,8B1\u001dB\u0017wD+m",
         "E (VO6\u0003.i[?0\u00036jGD\u0014\u001e#p;\u00054G2`FC:\u0006?\u0010\u0002^0D9*PP.\u0019_",
         "\"\u001eAc\u0007!`\u0000\nwa?q\u0006\u0015s\u001a(V\t\u0004d\u001aEb\u0013\u0012y\u0005~-\u0015\b\t\u001f.v\b\u001c2P(lx",
         "Frc*Qq\u0000|\"'!v\u0011u?.Ja|6!!^`Ap5\u007fA\fGw=8M1\u0001cc'!6\u0003567\\p\rt;G",
         "Y_% -\u0000\u000bR$iR\u0005\nQEf-\u0010V\u0010})jS\u0018-z&([Z\u00155ak\u0015g",
         "BNGri=\u001aORaRaT\tFK\u001cX\u0014I`*=[1E` bF=|tM\u0010M\u001f@Ii6u\u0017l\u0019X-\\@UwN5G\u001f\u007f\u0015`k~\u0002\u001bc{\b{;NRl4>\u001czWokf*t\u0011pku2]bZ\u0010?\u0018^fj\u0012O%]dM\rGH\u001eq*9yBh`\u0011,o\u0012UM*ci\b%\u0010p)?\u001e\u001fB~7bx",
         "r\u0015\u007f\u0006/hq\u001d-\u001a\u0015r#\u0011'\u0000y@wPvW(\u0017sU?Yh{*R*\u0006\u0015*)\u00136\f--)P8g",
         "6\b=Vr\u00145\u0000oJH\u000eg\feP$<3M4\u0007qk0\u000f=Z8\u0016v\u0001|WHVm\u000et\\pQmMz7",
         "JxlE\u0010\u0005\u0012yyV+Y\\?M\u001cr\u0001\u0017kzVwc?hxGy\\\u001du<\u0019Tz\u001fbZ\u001fO\u0005JsA\u0018T\u0005 V}\u001cfM=(zlZ\u0005,v>AMF5,CbhW).M\u001cK^\")?Fkx4sfgvcKa\\~k[@r=\u001a\u0017mAt=\u001clz\u001cvI&UW\u001acf\u001d\u001aQ\u0000\u0013|MAL\u0014(3K[<Iry\u001dM\u0006\u001b|g@+",
         "\u007fL\u001f(n*9B^%\u001e+\"n_=s-\u000eZ\\(\u001eg8\bZ9%59SLE$(}^W8b&<S'",
         "\r\n%\u0014X\u0011\n\nf\u001a3L]\u0011;\u0002_~\tQg_3\u0018]\u0011aXIY\tV<e",
         "oMPn\u000e&)C\u0011c~'2o\u0010{\u0013!\u001e[\u0013n~a*\n\u0005s\u0003'$K\b\u0003",
         "z \\\\X-<.\u001dQ(,'\u001b\u0003NE*\u000b6\u001f\\(`=d\u0019M\u00132<?\u000f1\u0012/x2\u0014LT!9?d",
         "Bmo{24\u0000s$oT(\u0015q-|\u00156\u0000\u000blnl=\fv*`-0|u={$4G:;aT",
         " \u001c[!%46\u000eV\u001d,(b9'L\"Vs\u0003;{(d-\f\u0007|4J\u001f<\u0002Q3X Y\n`sH\u0005<\u001bQ/|'\u001d\u0018T\u0002k\u000b\u001c\\|5y\u001c]\u001a$6o\u001cT8x\fO\u001f'_F5;3\u00048w$C\u0015\u0014>M\u0010^+#\f~\u001b\u007f\u000b\u0002>a\u0012j0\u001eX\"\u000fN/ gc\"n>\u0001\\,$tN\\\u0006frbt\u000e\bx/\u0004 \u001c[!%46\u000eV\u001d"
      };
      i = var53;
      String[] var54 = new String[52];
      var54[1] = "java/lang/Integer";
      var54[2] = "java/lang/Boolean";
      var54[15] = "java/lang/Long";
      j = var54;
      Entry[] var10000 = new Entry[7];
      short var25 = 344;
      Integer var27 = Integer.valueOf(var25);
      String var26 = "rshift";
      var10000[0] = Map.entry(var26, var27);
      short var28 = 345;
      Integer var30 = Integer.valueOf(var28);
      String var29 = "rctrl";
      var10000[1] = Map.entry(var29, var30);
      short var31 = 345;
      Integer var33 = Integer.valueOf(var31);
      String var32 = "ralt";
      var10000[2] = Map.entry(var32, var33);
      short var34 = 340;
      Integer var36 = Integer.valueOf(var34);
      String var35 = "shift";
      var10000[3] = Map.entry(var35, var36);
      short var37 = 342;
      Integer var39 = Integer.valueOf(var37);
      String var38 = "alt";
      var10000[4] = Map.entry(var38, var39);
      short var40 = 341;
      Integer var42 = Integer.valueOf(var40);
      String var41 = "ctrl";
      var10000[5] = Map.entry(var41, var42);
      short var43 = 280;
      Integer var45 = Integer.valueOf(var43);
      String var44 = "capslock";
      var10000[6] = Map.entry(var44, var45);
      Entry[] var46 = var10000;
      m$$NrqvBvHR8hx3LxHc0MmlGzoKtNXxGsIT1txIgGlibUDWI0h6BUBoqX8RmW9hYKGmCXRTeSIZjWiuYoIYmLJVcyDgV4vgboCPn = Map.ofEntries(var46);
   }
}
