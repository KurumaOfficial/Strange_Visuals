package me.mioclient;

import java.time.Instant;
import java.util.BitSet;
import java.util.Collections;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.network.message.ArgumentSignatureDataMap;
import net.minecraft.network.message.LastSeenMessageList.Acknowledgment;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatCommandSignedC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.util.crash.CrashException;

public class IllegalDisconnectModule extends Module {
   private static final String[] m$$zS5hxfW4sk0vzt2Ikq6GZwOr23En4fdNp04uYYNezaz5sdGJiIgOPxC4yXu0pkpm6u0ifC1Xy5qnvA8OWNtbEeC1jUv5iK0t2;
   public MioType0042 m$$VmCC339Ltn5Yf8tCmHjDr0AVKbmQKqXTRxbXzmKtyEdLV1k6DsUGrOq48DAquFFKwgjdlvNMa8LDy9M8X8wBviZPuR0H5HmOF;
   private final MioType0557 m$$Q5cM7iqXvEiQnhoZiJoNZYpSyHBn5HxIFY7nq3CNTLGpI6yhliIh6VhEYqOVBXh8K4XASxxP1b9q8ntxDA0oMraWCAaY1rwB9;
   private boolean m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx;
   private boolean m$$LCepYmDc4aefMnP4iRrrUd91VJc1cwZzIOCsARqBzWnQPn1MHpDIPNmM5P9MqgxIi9oxGiPBuLQH3SGtfWHd2ALHGxudUREAP;
   private static int protectionSeed;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m = new Object[49];
   private static final String[] n = new String[49];

   public IllegalDisconnectModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.EXPLOIT);
      IllegalDisconnectModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$Q5cM7iqXvEiQnhoZiJoNZYpSyHBn5HxIFY7nq3CNTLGpI6yhliIh6VhEYqOVBXh8K4XASxxP1b9q8ntxDA0oMraWCAaY1rwB9 = new MioType0557();
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0755 var1) {
      label16: {
         if (this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx) {
            int var5 = -1642444778;
            long var3 = 1000L;
            MioType0557 var2 = this.m$$Q5cM7iqXvEiQnhoZiJoNZYpSyHBn5HxIFY7nq3CNTLGpI6yhliIh6VhEYqOVBXh8K4XASxxP1b9q8ntxDA0oMraWCAaY1rwB9;
            if (var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var5)) {
               break label16;
            }
         }

         if (!this.m$$LCepYmDc4aefMnP4iRrrUd91VJc1cwZzIOCsARqBzWnQPn1MHpDIPNmM5P9MqgxIi9oxGiPBuLQH3SGtfWHd2ALHGxudUREAP) {
            return;
         }
      }

      int var6 = -1322583418;
      m$$gzGyhO2Rm6AKRi94bT1yDEpkYYBXeizVsso6VOXL4mNOpVn1IV3jSu2j9pOhaKmSGp8BAM2s6Hje6islpATR5XDMGnyuYYfIa(var6);
      this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx = false;
      this.m$$LCepYmDc4aefMnP4iRrrUd91VJc1cwZzIOCsARqBzWnQPn1MHpDIPNmM5P9MqgxIi9oxGiPBuLQH3SGtfWHd2ALHGxudUREAP = false;
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DisconnectS2CPacket
         && this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx) {
         this.m$$LCepYmDc4aefMnP4iRrrUd91VJc1cwZzIOCsARqBzWnQPn1MHpDIPNmM5P9MqgxIi9oxGiPBuLQH3SGtfWHd2ALHGxudUREAP = true;
      }
   }

   public void m$$HCgPUZBFI095QwCUgBZu709SEhq9GekdL5qJ3zfMexbvHMNbpY8Ysdgl8JpnLMmZiiBz4lyvGu94e3A2G0Ss3NBLfqcCTO0Cr(int var1) {
      label15: {
         MioType0042 var2 = this.m$$VmCC339Ltn5Yf8tCmHjDr0AVKbmQKqXTRxbXzmKtyEdLV1k6DsUGrOq48DAquFFKwgjdlvNMa8LDy9M8X8wBviZPuR0H5HmOF;
         Boolean var3 = (Boolean)var2.getValue();
         if (var3) {
            int var4 = (int)(1308311662L ^ var1 >>> 8);
            if (m$$uGvXGU6CZ6Ek7Yg2iDu0pxeGMqm5QOeuw2XD2vbFWMKlMlp7HLFtcLajLydQu0iO2WkAQy3npmeolbvd2ZCshIKyOvwXQ9VRo(var4)) {
               break label15;
            }
         }

         MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         if (!var5.isInSingleplayer()) {
            int var10 = ((1076754892 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (1076754892 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 435815131;
            m$$yp4Fve3U9kLF2YCrA9Jidg7UIiYrMxxAJ5oUqK6DiSvxLWENxvrbrHmpPen6BaOHWryElJeyQ5e2NAlK5jwxKPVkBzyl8kLjR(var10);
            this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx = true;
            int var12 = (((-2144593602 ^ var1 + 15) + 12 >>> 12 | (-2144593602 ^ var1 + 15) + 12 << 20) ^ protectionSeed) - 15;
            MioType0557 var11 = this.m$$Q5cM7iqXvEiQnhoZiJoNZYpSyHBn5HxIFY7nq3CNTLGpI6yhliIh6VhEYqOVBXh8K4XASxxP1b9q8ntxDA0oMraWCAaY1rwB9;
            var11.reset(var12);
            return;
         }
      }

      int var6 = 545827983;
      int var10000 = (Integer.reverseBytes(var6) ^ var1 - 37) + 43 << 16;
      int var7 = 545827983;
      int var8 = (var10000 | (Integer.reverseBytes(var7) ^ var1 - 37) + 43 >>> 16) ^ 435815155;
      int var9 = Integer.reverse(var8) - 37;
      m$$gzGyhO2Rm6AKRi94bT1yDEpkYYBXeizVsso6VOXL4mNOpVn1IV3jSu2j9pOhaKmSGp8BAM2s6Hje6islpATR5XDMGnyuYYfIa(var9);
   }

   public static void m$$yp4Fve3U9kLF2YCrA9Jidg7UIiYrMxxAJ5oUqK6DiSvxLWENxvrbrHmpPen6BaOHWryElJeyQ5e2NAlK5jwxKPVkBzyl8kLjR(int var0) {
      String var10002 = recoveredText$2();
      Instant var10003 = Instant.now();
      ArgumentSignatureDataMap var10005 = new ArgumentSignatureDataMap(Collections.emptyList());
      byte[] var1 = new byte[1];
      ChatCommandSignedC2SPacket var2 = new ChatCommandSignedC2SPacket(var10002, var10003, 0L, var10005, new Acknowledgment(1, BitSet.valueOf(var1), (byte)-1));
      MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var2);
   }

   public static void m$$gzGyhO2Rm6AKRi94bT1yDEpkYYBXeizVsso6VOXL4mNOpVn1IV3jSu2j9pOhaKmSGp8BAM2s6Hje6islpATR5XDMGnyuYYfIa(int var0) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         MinecraftClient var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         ServerInfo var1 = var3.getCurrentServerEntry();
         MinecraftClient var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         if (var4.isInSingleplayer()) {
            MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            var5.disconnectWithSavingScreen();
         } else {
            MinecraftClient var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            var6.disconnectWithProgressScreen();
         }

         TitleScreen var2 = new TitleScreen();
         if (var1 != null) {
            ServerInfo var7 = var1;
            if (var7.isRealm()) {
               MinecraftClient var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               RealmsMainScreen var9 = new RealmsMainScreen(var2);
               MinecraftClient var8 = var12;
               var8.setScreen((Screen)var9);
               return;
            }
         }

         MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         MultiplayerScreen var11 = new MultiplayerScreen(var2);
         MinecraftClient var10 = var10000;
         var10.setScreen((Screen)var11);
      }
   }

   public static boolean m$$uGvXGU6CZ6Ek7Yg2iDu0pxeGMqm5QOeuw2XD2vbFWMKlMlp7HLFtcLajLydQu0iO2WkAQy3npmeolbvd2ZCshIKyOvwXQ9VRo(int var0) {
      ClientPlayNetworkHandler var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
      String var1 = ((ClientCommonNetworkHandler)var6).getBrand();
      if (var1 == null) {
         var1 = "";
      }

      for (String var5 : m$$zS5hxfW4sk0vzt2Ikq6GZwOr23En4fdNp04uYYNezaz5sdGJiIgOPxC4yXu0pkpm6u0ifC1Xy5qnvA8OWNtbEeC1jUv5iK0t2) {
         String var8 = var5;
         String var7 = var1;
         if (var7.contains(var8)) {
            return true;
         }
      }

      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
recoveredInitializationExit: {

      f();
      String[] var21 = new String[4];
      int var19 = 0;
      String var18 = "$\u001f\u0085\u00a7rf\u00fb[9Q8Z8\u00fa\u00f6\u0093\u00be%\u00aco\u00c51\u00e3~Y\u00f7\u00d9\u00ec\u00a9\u00bf\u00e0\u00f4,\u0092\u00bb\u00f5\u00f7\u0095\u0001\u00de\rbY\u008b\u00bd-\u00e2\u0017\u00edH}\u0099u\u00b4k\u00f85\u0091\u00c16\u00fd(\u0087F\u00ef\u0096`o3\u00d5\u009e\u00fb\u0011\"\u00b4\u0094\u0099o\u00ba\u00c2\u00a2\u00c11\u00a5\u00b7\u00b9d\u00c3e4\u0005\u000e\bK\u00fa\u00cc\u009e\u0085\u0012\r\u009d\u00f8";
      int var20 = "$\u001f\u0085\u00a7rf\u00fb[9Q8Z8\u00fa\u00f6\u0093\u00be%\u00aco\u00c51\u00e3~Y\u00f7\u00d9\u00ec\u00a9\u00bf\u00e0\u00f4,\u0092\u00bb\u00f5\u00f7\u0095\u0001\u00de\rbY\u008b\u00bd-\u00e2\u0017\u00edH}\u0099u\u00b4k\u00f85\u0091\u00c16\u00fd(\u0087F\u00ef\u0096`o3\u00d5\u009e\u00fb\u0011\"\u00b4\u0094\u0099o\u00ba\u00c2\u00a2\u00c11\u00a5\u00b7\u00b9d\u00c3e4\u0005\u000e\bK\u00fa\u00cc\u009e\u0085\u0012\r\u009d\u00f8"
         .length();
      char var17 = 11;
      int var27 = -1;

      label79:
      while (true) {
         byte var10000 = 41;
         String var10001 = var18.substring(++var27, var27 + var17);
         byte var10002 = -1;

         while (true) {
            char[] var45;
label74: {
               char[] var51 = var10001.toCharArray();
               int var10004 = var51.length;
               int var22 = 0;
               byte var54 = var10000;
               var45 = var51;
               int var34 = var10004;
               byte var62;
               char[] var69;
               int var10006;
               if (var10004 <= 1) {
                  var69 = var51;
                  var62 = var10000;
                  var10006 = var22;
               } else {
                  var54 = var10000;
                  var34 = var10004;
                  if (var10004 <= var22) {
                     break label74;
                  }

                  var69 = var51;
                  var62 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var69[var10006] = (char)(var69[var10006] ^ var62 ^ switch (var22 % 7) {
                     case 0 -> 67;
                     case 1 -> 116;
                     case 2 -> 26;
                     case 3 -> 102;
                     case 4 -> 90;
                     case 5 -> 126;
                     default -> 88;
                  });
                  var22++;
                  if (var54 == 0) {
                     var10006 = var54;
                     var69 = var45;
                     var62 = var54;
                  } else {
                     if (var34 <= var22) {
                        break;
                     }

                     var69 = var45;
                     var62 = var54;
                     var10006 = var22;
                  }
               }
            }

            String var56 = new String(var45).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var56;
                  if ((var27 += var17) >= var20) {
                     e = var21;
                     f = new String[4];
                     long var8 = 4412238996905485848L;
                     long[] var14 = new long[36];
                     int var11 = 0;
                     String var12 = "ws\u00d0\u00a0*\u00b8\u00b8\u00f6\u0084\u0098>\u0007O\u00f5\u00f6.\u0083\u0086\u0081j\u00fb\u00dfJJ\u0002\u00a9\\\u00c7\u00842\u00cf\u0014\u0090\u009c&\u0004\u0085+\rM\u00c5\u001e~\u00ff#s\u00c8h\u0092\u00c3y:\u00f9R\u00fbl2\u00bf\\\u00ac\u00c6O\u0017\u00d2\n|f\u001f\u000b\u0084\u00bd\u009a\u00ed\u00b0\u00e4\u00d9\u0093\u00d0W\u0014\u008a\u00cb\u00dd7&\u0004X\u00e3k\u00e9\u00c7Lz\u001c\u008b\u00d1\u00ea\u00ae\u0006\u009e\u00d4\u00a1M\u0001O\u00e9o\u0099\u00d6d\u00eeG@^?\u0015\u00d0\u00b2\u0087\u00d7\u00e8\u00fd\u0097|\u00d7-\u00ed\u00a6\u0094\u00fd\u00a2\u00e4\u0004\u00b1l :\u00d9\u00cf\u00b7\u00ea\u00e0&*\u008aHRn\u00aa\u00ba^\u0010\u00b3\u00d7}\u0099\u0084\u00ac\u001b\u00d4\u00e7~o\u00d4\u00e4\u00ec\u00afV=\u00cfJ\u0010\u00ee|u;\u00ba\u00f4\u00ea\u00f8l\u00e1\u00fe\u00c0\u00fc\u0017'\u00b9b\u00e98\u00e7Y\u00fb\u00cegD\u00b2j\u00d7c\u00b4J\u00b5\u00adZC\u00d2@\u00a3~\b\u009c\u0086\u00ff\u0092\r!C\u009f\u001f\u001c\rOr\u00fa}\u0006\u00f2\u00fd3\u0080\u0095\u00cd\u00bc\u00e2\u0094\u00e6(w\u0086\u00fe\u00f1g\u00f3\u00a3\u00d1\u0017h\u00a7&c\u0010@\u001e\u00c8\u00e2\u000b^Vw\u00fbiz\u00e1\u00b6\u0080\u008b*i\u0011J";
                     int var13 = "ws\u00d0\u00a0*\u00b8\u00b8\u00f6\u0084\u0098>\u0007O\u00f5\u00f6.\u0083\u0086\u0081j\u00fb\u00dfJJ\u0002\u00a9\\\u00c7\u00842\u00cf\u0014\u0090\u009c&\u0004\u0085+\rM\u00c5\u001e~\u00ff#s\u00c8h\u0092\u00c3y:\u00f9R\u00fbl2\u00bf\\\u00ac\u00c6O\u0017\u00d2\n|f\u001f\u000b\u0084\u00bd\u009a\u00ed\u00b0\u00e4\u00d9\u0093\u00d0W\u0014\u008a\u00cb\u00dd7&\u0004X\u00e3k\u00e9\u00c7Lz\u001c\u008b\u00d1\u00ea\u00ae\u0006\u009e\u00d4\u00a1M\u0001O\u00e9o\u0099\u00d6d\u00eeG@^?\u0015\u00d0\u00b2\u0087\u00d7\u00e8\u00fd\u0097|\u00d7-\u00ed\u00a6\u0094\u00fd\u00a2\u00e4\u0004\u00b1l :\u00d9\u00cf\u00b7\u00ea\u00e0&*\u008aHRn\u00aa\u00ba^\u0010\u00b3\u00d7}\u0099\u0084\u00ac\u001b\u00d4\u00e7~o\u00d4\u00e4\u00ec\u00afV=\u00cfJ\u0010\u00ee|u;\u00ba\u00f4\u00ea\u00f8l\u00e1\u00fe\u00c0\u00fc\u0017'\u00b9b\u00e98\u00e7Y\u00fb\u00cegD\u00b2j\u00d7c\u00b4J\u00b5\u00adZC\u00d2@\u00a3~\b\u009c\u0086\u00ff\u0092\r!C\u009f\u001f\u001c\rOr\u00fa}\u0006\u00f2\u00fd3\u0080\u0095\u00cd\u00bc\u00e2\u0094\u00e6(w\u0086\u00fe\u00f1g\u00f3\u00a3\u00d1\u0017h\u00a7&c\u0010@\u001e\u00c8\u00e2\u000b^Vw\u00fbiz\u00e1\u00b6\u0080\u008b*i\u0011J"
                        .length();
                     int var10 = 0;

                     label53:
                     while (true) {
                        int var36 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var29 = var14;
                        int var37 = var11++;
                        long var49 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var57 = -1;

                        while (true) {
                           long var67 = var49 ^ var8;
                           switch (var57) {
                              case 0:
                                 var29[var37] = var67;
                                 if (var10 >= var13) {
                                    g = var14;
                                    h = new Integer[36];
                                    protectionSeed = 778805;
                                    long var0 = 4449694419975130485L;
                                    long[] var6 = new long[3];
                                    int var3 = 0;
                                    String var4 = "D\u00c9\u0084Q\u00c6XR\u00c8!~\u0090r\u0090w\u0091X\u008a\u00f4a\u00e3c\u00c6\u000e\u0082";
                                    int var5 = "D\u00c9\u0084Q\u00c6XR\u00c8!~\u0090r\u0090w\u0091X\u008a\u00f4a\u00e3c\u00c6\u000e\u0082".length();
                                    int var2 = 0;

                                    do {
                                       int var39 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var39, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       int var40 = var3++;
                                       var67 = (
                                             (var7[0] & 255L) << 56
                                                | (var7[1] & 255L) << 48
                                                | (var7[2] & 255L) << 40
                                                | (var7[3] & 255L) << 32
                                                | (var7[4] & 255L) << 24
                                                | (var7[5] & 255L) << 16
                                                | (var7[6] & 255L) << 8
                                                | var7[7] & 255L
                                          )
                                          ^ var0;
                                       byte var59 = -1;
                                       var6[var40] = var67;
                                    } while (var2 < var5);

                                    i = var6;
                                    j = new Long[3];
                                    long var23 = 3649078576505245067L;
                                    protectionSeed = 435815114;
                                    m$$zS5hxfW4sk0vzt2Ikq6GZwOr23En4fdNp04uYYNezaz5sdGJiIgOPxC4yXu0pkpm6u0ifC1Xy5qnvA8OWNtbEeC1jUv5iK0t2 = new String[]{
                                       "ZenithProxy"
                                    };
                                    break recoveredInitializationExit;
                                 }
                                 break;
                              default:
                                 var29[var37] = var67;
                                 if (var10 < var13) {
                                    continue label53;
                                 }

                                 var12 = "\u00c3\u00e3\u00f5TO\u00e5f\u0015\u00b2ED\u0006\u00c2=\u00ecP";
                                 var13 = "\u00c3\u00e3\u00f5TO\u00e5f\u0015\u00b2ED\u0006\u00c2=\u00ecP".length();
                                 var10 = 0;
                           }

                           int var38 = var10;
                           var10 += 8;
                           var15 = var12.substring(var38, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var29 = var14;
                           var37 = var11++;
                           var49 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var57 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var27);
                  break;
               default:
                  var21[var19++] = var56;
                  if ((var27 += var17) < var20) {
                     var17 = var18.charAt(var27);
                     continue label79;
                  }

                  var18 = "\u00dc[\u0011c\u00fc}\u009c_\u00e6p6\u0096dr\u0088\u00f2\u0081{\u00e0\u00cf";
                  var20 = "\u00dc[\u0011c\u00fc}\u009c_\u00e6p6\u0096dr\u0088\u00f2\u0081{\u00e0\u00cf".length();
                  var17 = 2;
                  var27 = -1;
            }

            var10000 = 42;
            var10001 = var18.substring(++var27, var27 + var17);
            var10002 = 0;
         }
      }
   
}
}

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      m[0] = "h\u0013E\u0014JFf\u001a\u0002\u001cM]+\u001bO]fjr3\u000e\u0015h\u001fJ\u001b.JOnj\u0012:\u001fm\u001131\u000f\u0012ZxwA\u001c\r\u0016Gg\u0005\u0003/jlK\u0010\r>afGA\u001e\u0013af]2\f\u0013Bzv\u0017?>b~@\u0001\u0002An`T\u0014\u00008i\u001e7\u0011\u0003/\u0015pq&!\u0015DO1#\\4oLQO.4b";
      m[1] = "\n\u0019Q\u007fa\u001b\u0001\u0016@0\u0000\u0015\n\u001dDj";
      m[2] = void.class;
      n[2] = "java/lang/Void";
      m[3] = "\u001e4tz\u0014N\u0010=3r\u0013U]<~3$U7)l{)\u00100%/R'\u0014\u0000\u0002\u001cU<K$??~7M\u000b\u000b\u001cP,h\n(\b'M[\n!\tp*l\u0010\u0007\"{\u0019y#g,Q'T#\u0014m~)gE mz\u001es'\u001bb]J\u0018\u001f9\u0014|2\u0014?g\u0019x7iF=\u0017c\u001bO\u0016\u001c\u0011_\u001b";
      m[4] = int.class;
      n[4] = "java/lang/Integer";
      m[5] = "*1ze?\u0014*1m93\u001b0zm'3\u000e7\u000b=zb";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = "-\u000bU&\\\u0001&\u0004Di0\u0002(\u0006F&\u001c";
      m[8] = "4{t'\u0000O?tehgM*\u007fe#\\";
      m[9] = "\u0007G :>+\tNg290DO*s\u001d\u001c'e\\\u0013\u0003\t\u000bkj\u0000c3\u001cv{\r\r7^sk\u0000o\u0015>ED \u001c1\bRyf\u000f2\tQy\u000ee\u0007\u0002\u0010H\u0011!\u0005\fZI\u0016$\"+U8a\u0015\u00063kz%d|\u001ehW>6\r!w[\u0013\u0015\u000b.{O9\u0002. Fy\u0002a\u0007.\u0010<'\u0019";
      m[10] = ")\u0005TAqa'\f\u0013Ivzj\r^\b(Y\n:\u000ev+o\u0001\nC[+7vR\u0012GTt.\u0010.bNaw%2kP~6\u0007\tbkg=-6OqC\u001e\u0010\u0011YB`|\bJ_,f\u0000\fH}y[04<\u0018Ye\u000b\u0003\u001e\\^<\u001e3\"i@^\r8CjQE\u000bXLKiv)\u000f\u001de|";
      m[11] = "\u007f,\u0017!O=a$\rn\"'y!\u0004#\u0015!z#\u0012";
      m[12] = "w+E\r\u0012\u001di#_Bp\u0001n>";
      m[13] = "/\u0017 U\u001d)!\u001eg]\u001a2l\u001f*\u001c.\u001e\n![K\u0006s\u000e>|\u000e.*\u0013 `\u000f!\u0002\u00183x\u000b\u0002.\u0018\u000bOKD\u0001\bFJA3%$\u0005IA\u0010\u00167>6b%\u001c\u0018<6~G\u0010z;^\u000bG\u00048\u00047S7\u001e\u0005&_[F\u001c0<VQ\u00176;(I\\\u00101\u000f\u0002oI\u001e6\f4bU-";
      m[14] = "\u001dh-j?\u0017\u001dh:63\u0018\u0007#:(3\r\u0000RkqkH";
      m[15] = "m<jz8\rs4p5T\u0011s\u000eyo";
      m[16] = "%\u001f";
      m[17] = "\u0014^@fW<\u0017RS)0&\rKWi\r";
      m[18] = long.class;
      n[18] = "java/lang/Long";
      m[19] = "U\u001b\bp;L[\u0012Ox<W\u0016\u0013\u00029!Lo\u001fQx1\u001b\t\u0016PJ\u0004\u0014V.ri'bzNBd%o\u0000\fUk>FQ6\u0017m;\u0010t<q\u007f\u001bM\tG@.ciQ\rv\\\u0005Ok\u0007|n\"qV\u001ckz?BaO\u0015%\n\u0014\u000e0`,\n\u0012a\u000fsQ(QP3Si'w\f\u001c\u0014{j";
      m[20] = "09\u0002NA);6\u0013\u0001<1(1\u001aH";
      m[21] = "\u0011^1461\u001aQ {[5\u001aM\u00140i(\u001eQ$0";
      m[22] = "e\u001c]\u000f4\u001ee\u001cJS8\u0011\u007fWJM8\u0004x&\u001f\u0012m";
      m[23] = "7P@A\f\f7PW\u001d\u0000\u0003-\u001bW\u0003\u0000\u0016*j\u0002[S";
      m[24] = "\nCKmxH\nC\\1tG\u0010\b\\/tR\u0017y\u000bp\"";
      m[25] = "\u0005IT\u001bZ\u000fM\u0013\u001c\ra\f\u0013\u0005\u001c\u0011]'ADV4P\n{gW8*\u0013v\u0018/\b\r\u0006\u0000t,\b0\u0013zY\u001d #TXt\u0014*_%^r\u0013\u0019%6ro\u001d\u0017\u001b\u0003Ei\b\u00119\u0004Y\u0017'\u0000&)`S\u001c$\u0005+RX4T\fSy`\t*\\\u000b@Y.1?\nu[\u001c\rQ\n{K7iZSUD\u0014\u0012Z\u001b\u0004WmSYWD\u0018\u0001\u0003_\u0011N)";
      m[26] = "(\b^\u0016pYn\u0005\u001b\u0017\u001eSyH\u0005\u001bra-\tYF\u001e\nn\u000fYM&I*Y\u0002|";
      m[27] = "emm'j<wk:u\u00127g~5{~\u000578e%+R6xn #ju<8{\u0012";
      m[28] = "j\u000b2\u00052\u001dj];\tU\n0U&\u0001<\u0006\t[&\u00118`kHyPdX(\f/\u000bU";
      m[29] = "t;zP\u0000{'=nZ<*~2k\u0002]'bTyWQpg)+\u0001\u0001'\u0019hmP\u0000p!+)\u0006[A";
      m[30] = " \u001fJK;\u001blASNT\u0007uWS_\u0010\u000bkS/\u001e2Z\u007fH]L:\n /";
      m[31] = "\u001d(+1]*K&2m,,\u0000h-\u007fK5`\u001c\u0012|n\u0011V\u0019\u0011P\u0016tu\u001e(gr8u((Os&F(\u000bLRu@\u000e6Gf\u0019W$l_T\"C\n8jP7n$2w\u00113j8j5QsP\u001cmQT\u0004T?mAh2F82cB\u0003h-\n4i\u0018\u0011{:uA']\t\u0005\u000e\u001d3G'/gO#S-W4\u0014wWu;d\u00121]D";
      m[32] = "K=I\u0019}<R<MyD\u001fW\u001c'\u0018}4Lp,D/%o\u00122FO\u0002H)\r\u001c.fo*\u0004\b.\u0002ow\u00160M*q\u001dK\u0006O\u0012b$\u001d\u0004r\u0019\u0011'J7{\u0015H\u0002\f5l\u0002@\u0010*!m\u0004\u007f|<=s\u001b\u0010/\f\u000bxgl*+)P5\u0016\u001c-9}\u0011h=O9f;c\rv\u0012ja],\u0011\u001fy2KMMC|6V6M\u000b-%/";
      m[33] = "%a\u0011S\u001dcm;YE&`3-UnXUP\\\u0016jt;Rb\u0017pI?~MU\u0019^urNmXC8FFE\\Y?OM\u0012_LK@DkEcag>hehytEACbtsXU\u0019GB%^Kh\u007ft$gPDKb{kVM\u001cWTzH`etX\u007fWq\u007f4A[O!\u001d?ulQZ\u001dw$\u007f(\u001d\\>#0\u0010^\u0018hx\u0001";
      m[34] = "yal*n`?l)+\u0000j(!7'lX|`jp\u0000`*el8nr,2>@";
      m[35] = "_\u001c\u0010-M:\u0019\u0011U,#0\u000e\\K O\u0002\\\u001a\u0012\u007f\u001bUY\u0018\u0015<\u00129\t\u001eS6#";
      m[36] = "w\u0018\u0018\u0013~\r?BP\u0005E\u000eaTN\u0013\n\u001a-?\u001b; U\u0004;{\u0000tW'$\u0018\u0010\t&5\u001bp0\u000f; \u0019S?>\u0010*F\u007f&\u0015/q\u001dg&=5+A`?~\t\u0016\u0005\u001b\u0003t\u0013\n\u0018H\" 0\u0002\u0000\u0011+\f.w\u0003\u001f!'\u0006s\u0019Z\u0005=\"\u0011\"\u001c1\t.\u0002\u001eP\u001c\u0014:#9Ha~Q'\u0015X\u001a~\u0019v\u0006![}U6IM\u000b{\u0013<x";
      m[37] = "RSy\u007fG?JMsw:{RJ?*}k;D~6\u0007nXHy~]\u0005RSy\u007fG?JMsw:";
      m[38] = "\t\u0005%\u000eqF^Z#\u0006N\u001fIO\u0014\u0015\u0010A\f\u00035PwG\n\u0004=\u000f\u0001;\u001f\u0000\u0018\u001d\u001c\u001e9!;!\u0010\u0019=\t;3\u007f\u0002\u0017\u00128=\u0014C]\u001d\u001b\u0012~@\f'3/\u0017\u0011]^c\u0002\t>< 0)2#\f9\u0013\u0013\u007f\".[8*4=\u0006\u0000%\u0007(7=\t\u0012W64\u0017\u0006\u0003\t/C\u00172\u0015m\u007f\u0000\u000e\u0000!\u0004-\u0010\u001a\nY";
      m[39] = "}\u001d!\u000e@0d\u001c%nM,|0c1m*%5T2r\u0014p\nS\u0000w\u0006d\u0003g2g\u000bE\fB\u001cr>^7F-snV\b/\u0002H\u001as\u0014@\fKh~V_1to^RT3H3!\u0006X\u0000{\fuQFSP\u001dg\u0013lW\u0017\u0019r)S\nd-d2l\u0002A\u0016B#S\u0014Q,}\u001f\u001e\u0012Q>p\u0004\"\u0015Ui\u0019W&PPfu\u0007 \u0016ZW";
      m[40] = "M\u0013~\u0017.w\u001b\u001as\u0000M-AT\u0012\u0017u'MH.A|*Z+";
      m[41] = ";7[XZ\u0010;e\u001a\u0010+\u0013k*F\u001aP\u0004\u0006o\u0011\nF\u0010}oY[Ui=nA\rR\u0012=&\u0010\u001e+";
      m[42] = "XIHK\u0015f\u001d[YA,e\u000bML[,$\\\\L^W$\u0014\r_'\u0016'XM\u0010KF!\u001eG!";
      m[43] = "i},wAH,o=}xT{.,[\u0003\n\n_$U1C\u001c}8yHt6}\u0019K\u0002z(\\9\u007f\u001cVfO\u0007B\u0002t0<t$9T\ne'\\Cj\u000f_8\u007fG`3\u007f%i7Ij2\u0001!\u0007x+y?[3~kY=d6I9h y6s\u0013A\tG\u001a\u007ff~\u001d+\u001bC\u0006Xu\u001b\u0013Mmp$|\u001e^>fE B[:{> \n\n)\u0002yaC\rf::%\u0015VW";
      m[44] = "Jh(\"tw\u0015i<q\u0014/Ix8.x\u001d\u0019>gx,JIk5r(p\u001am!x\u0014";
      m[45] = ";\u0018& %\rz_=&I\u0001i[\u001ep-\u0013i'<c \u0007m\u001b;gwn";
      m[46] = "#f^\u007f\u0004\u0010ek\u001b~j\u001ar&\u0005r\u0006(&g]*j\u0010g#\n|[\u0013s?\u0004\u0015PG!!Ty\u0000Ag+e";
      m[47] = "\f#ye\r(J.<dc\"]c\"h\u000f\u0010\u000f%z>RG\n'|tR+Z!:~c";
      m[48] = "\u0011t\u001c\u000f\u0011$\u0011&]G`'Ai\u0001M\u001b0ff\u0010Z\u001b]\u0017-\u0006Z\u0019&\u0017eWI`f\u0016}\u0001N\u001bf^,\u00127";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "IllegalDisconnect";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Makes you disconnect via sending invalid packets so you don't stay logged onto the server.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return ":)";
   }
}
