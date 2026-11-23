package me.mioclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.util.crash.CrashException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public interface MioContract1416 {
   Logger m$$7yOAzy6zUaDtL14XyGYNTibaj5Toijy12FvVVGU117D1GMXOsx6Wbs70mn44utMnlkBJf88TpWH5zqbKf2yX2hO0HWrqnP8CZ = MioContract1416.SourceInitialization.m$$7yOAzy6zUaDtL14XyGYNTibaj5Toijy12FvVVGU117D1GMXOsx6Wbs70mn44utMnlkBJf88TpWH5zqbKf2yX2hO0HWrqnP8CZ;
   MinecraftClient m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh = MioContract1416.SourceInitialization.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
   Gson m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR = MioContract1416.SourceInitialization.m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
   MioType0280 m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z = MioContract1416.SourceInitialization.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
   ExecutorService m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB = MioContract1416.SourceInitialization.m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB;
   String[] a = MioContract1416.SourceInitialization.a;
   String[] b = MioContract1416.SourceInitialization.b;
   Object[] C = MioContract1416.SourceInitialization.C;
   String[] D = MioContract1416.SourceInitialization.D;

   default boolean m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L() {
      return m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player == null
         || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world == null;
   }

   static boolean m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(Object var0) {
      return m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player == var0;
   }

   static boolean m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7() {
      try {
         String var10000 = a(22924, 12317);
         Class<MioContract1416> var1 = MioContract1416.class;
         ClassLoader var4 = var1.getClassLoader();
         boolean var3 = false;
         String var2 = var10000;
         Class.forName(var2, var3, var4);
         return true;
      } catch (Exception var5) {
         return false;
      }
   }

   static String m$$yTCyFijNItis1kNXmOnUHSMS7bu8ALOOdFljZSMtAeRcSJfDbFvXv53kYNNwVcFv8x0N9zNTnKX4JuzmZNtk9vEsBTLL19nBt() {
      return a(22925, 5564);
   }

   private static CrashException d(CrashException var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 22924) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 5;
            case 1 -> 104;
            case 2 -> 46;
            case 3 -> 186;
            case 4 -> 13;
            case 5 -> 231;
            case 6 -> 83;
            case 7 -> 249;
            case 8 -> 228;
            case 9 -> 238;
            case 10 -> 65;
            case 11 -> 98;
            case 12 -> 214;
            case 13 -> 167;
            case 14 -> 61;
            case 15 -> 232;
            case 16 -> 94;
            case 17 -> 125;
            case 18 -> 91;
            case 19 -> 3;
            case 20 -> 126;
            case 21 -> 132;
            case 22 -> 247;
            case 23 -> 219;
            case 24 -> 181;
            case 25 -> 110;
            case 26 -> 73;
            case 27 -> 153;
            case 28 -> 62;
            case 29 -> 53;
            case 30 -> 177;
            case 31 -> 116;
            case 32 -> 27;
            case 33 -> 229;
            case 34 -> 9;
            case 35 -> 143;
            case 36 -> 144;
            case 37 -> 105;
            case 38 -> 230;
            case 39 -> 168;
            case 40 -> 195;
            case 41 -> 252;
            case 42 -> 117;
            case 43 -> 107;
            case 44 -> 189;
            case 45 -> 161;
            case 46 -> 96;
            case 47 -> 158;
            case 48 -> 39;
            case 49 -> 160;
            case 50 -> 166;
            case 51 -> 111;
            case 52 -> 122;
            case 53 -> 171;
            case 54 -> 108;
            case 55 -> 193;
            case 56 -> 194;
            case 57 -> 226;
            case 58 -> 45;
            case 59 -> 81;
            case 60 -> 70;
            case 61 -> 66;
            case 62 -> 197;
            case 63 -> 79;
            case 64 -> 16;
            case 65 -> 41;
            case 66 -> 224;
            case 67 -> 80;
            case 68 -> 82;
            case 69 -> 124;
            case 70 -> 77;
            case 71 -> 48;
            case 72 -> 93;
            case 73 -> 239;
            case 74 -> 128;
            case 75 -> 212;
            case 76 -> 84;
            case 77 -> 64;
            case 78 -> 241;
            case 79 -> 179;
            case 80 -> 207;
            case 81 -> 97;
            case 82 -> 135;
            case 83 -> 92;
            case 84 -> 26;
            case 85 -> 155;
            case 86 -> 227;
            case 87 -> 28;
            case 88 -> 50;
            case 89 -> 203;
            case 90 -> 248;
            case 91 -> 52;
            case 92 -> 180;
            case 93 -> 152;
            case 94 -> 43;
            case 95 -> 235;
            case 96 -> 35;
            case 97 -> 78;
            case 98 -> 174;
            case 99 -> 24;
            case 100 -> 51;
            case 101 -> 163;
            case 102 -> 100;
            case 103 -> 33;
            case 104 -> 188;
            case 105 -> 209;
            case 106 -> 134;
            case 107 -> 218;
            case 108 -> 205;
            case 109 -> 131;
            case 110 -> 206;
            case 111 -> 71;
            case 112 -> 164;
            case 113 -> 216;
            case 114 -> 199;
            case 115 -> 190;
            case 116 -> 240;
            case 117 -> 54;
            case 118 -> 145;
            case 119 -> 115;
            case 120 -> 185;
            case 121 -> 4;
            case 122 -> 221;
            case 123 -> 157;
            case 124 -> 175;
            case 125 -> 150;
            case 126 -> 112;
            case 127 -> 22;
            case 128 -> 139;
            case 129 -> 255;
            case 130 -> 123;
            case 131 -> 243;
            case 132 -> 75;
            case 133 -> 162;
            case 134 -> 250;
            case 135 -> 18;
            case 136 -> 147;
            case 137 -> 251;
            case 138 -> 72;
            case 139 -> 208;
            case 140 -> 47;
            case 141 -> 23;
            case 142 -> 69;
            case 143 -> 95;
            case 144 -> 198;
            case 145 -> 222;
            case 146 -> 99;
            case 147 -> 172;
            case 148 -> 37;
            case 149 -> 225;
            case 150 -> 89;
            case 151 -> 29;
            case 152 -> 20;
            case 153 -> 146;
            case 154 -> 127;
            case 155 -> 74;
            case 156 -> 120;
            case 157 -> 38;
            case 158 -> 40;
            case 159 -> 137;
            case 160 -> 10;
            case 161 -> 173;
            case 162 -> 141;
            case 163 -> 242;
            case 164 -> 215;
            case 165 -> 85;
            case 166 -> 213;
            case 167 -> 156;
            case 168 -> 76;
            case 169 -> 42;
            case 170 -> 138;
            case 171 -> 7;
            case 172 -> 17;
            case 173 -> 182;
            case 174 -> 25;
            case 175 -> 178;
            case 176 -> 246;
            case 177 -> 57;
            case 178 -> 142;
            case 179 -> 184;
            case 180 -> 30;
            case 181 -> 119;
            case 182 -> 102;
            case 183 -> 169;
            case 184 -> 101;
            case 185 -> 2;
            case 186 -> 170;
            case 187 -> 14;
            case 188 -> 165;
            case 189 -> 183;
            case 190 -> 154;
            case 191 -> 63;
            case 192 -> 244;
            case 193 -> 148;
            case 194 -> 44;
            case 195 -> 217;
            case 196 -> 200;
            case 197 -> 220;
            case 198 -> 149;
            case 199 -> 234;
            case 200 -> 223;
            case 201 -> 254;
            case 202 -> 58;
            case 203 -> 106;
            case 204 -> 245;
            case 205 -> 55;
            case 206 -> 67;
            case 207 -> 211;
            case 208 -> 140;
            case 209 -> 49;
            case 210 -> 15;
            case 211 -> 19;
            case 212 -> 88;
            case 213 -> 6;
            case 214 -> 103;
            case 215 -> 192;
            case 216 -> 32;
            case 217 -> 8;
            case 218 -> 159;
            case 219 -> 176;
            case 220 -> 196;
            case 221 -> 109;
            case 222 -> 201;
            case 223 -> 136;
            case 224 -> 60;
            case 225 -> 204;
            case 226 -> 114;
            case 227 -> 202;
            case 228 -> 0;
            case 229 -> 90;
            case 230 -> 253;
            case 231 -> 133;
            case 232 -> 236;
            case 233 -> 237;
            case 234 -> 11;
            case 235 -> 21;
            case 236 -> 59;
            case 237 -> 87;
            case 238 -> 121;
            case 239 -> 130;
            case 240 -> 68;
            case 241 -> 118;
            case 242 -> 12;
            case 243 -> 210;
            case 244 -> 34;
            case 245 -> 233;
            case 246 -> 1;
            case 247 -> 86;
            case 248 -> 151;
            case 249 -> 56;
            case 250 -> 191;
            case 251 -> 129;
            case 252 -> 31;
            case 253 -> 113;
            case 254 -> 36;
            default -> 187;
         };
         int var5 = (var1 & 0xFF) - var4;
         if (var5 < 0) {
            var5 += 256;
         }

         int var6 = ((var1 & 65535) >>> 8) - var4;
         if (var6 < 0) {
            var6 += 256;
         }

         for (int var7 = 0; var7 < var3.length; var7++) {
            int var8 = var7 % 2;
            char var10002 = var3[var7];
            if (var8 == 0) {
               var3[var7] = (char)(var10002 ^ var5);
               var5 = ((var5 >>> 3 | var5 << 5) ^ var3[var7]) & 0xFF;
            } else {
               var3[var7] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var3[var7]) & 0xFF;
            }
         }

         b[var2] = new String(var3).intern();
      }

      return b[var2];
   }

   private static void c() {
      C[0] = "*Qu\u001b\u0017_&YtP^W:Qv\u001b7C&PZ@\u0019\\-[j";
      C[1] = "w\u0019^L/v{\u0011_\u0007f~g\u0019]L\u000fj{\u0018";
      C[2] = "\u0011X\u00134\u000f*\u0011X\u0004h\u0003%\u000b\u0013\u0004v\u00030\fbT+R";
      C[3] = ".37#\u000460;-lI,*140X&*&o\u0007R&''5-X0";
      C[4] = "PPh!TBNXrn\u0019XTRk2\bRTE0\u0005\u0002RYDj/\bd_Ch)\u0019R";
      C[5] = "\u001c;?[}\u0000\u0015}2[B\u0003\u0014.=\u0007H\r\u0010=7\u0007w";
      C[6] = "qo\u0003\u000fqPz`\u0012@\fHig\u001b\t";
      C[7] = "::#am.3|.aR-2/!=";
      C[8] = "9A/\u0019bd2N>V>m5L<\u001b8&\u0007Y)\u001d";
      C[9] = ",Ae/0\u0006'Nt`Q\b,Ep:";
      C[10] = "1pS\u0016\u0011|:\u007fBY||:bV";
      C[11] = boolean.class;
      D[11] = "java/lang/Boolean";
      C[12] = "mY8z\u001d$fV)5p$fK=W\\)c]<";
      C[13] = "4>\u001ei\u0004,>b\u0019V\u0002(hh\u001f;ik8;\u00114Y+\u007fh\u001aV";
      C[14] = ",W!\u0006X)x\u000e;\u001f6s{\u0014\u0001\u0015]u{\u0007\u0016\u001cLx\u007f\u0007\u0012\u001bQq\u0016Pr\u0000\rsq\u001a*\u0001O\u0015";
      C[15] = "2E\u0003,-Vk\u001fG(\\\u0007j\u0006>?9\u0004\r@\u001e<$PjE\n,2i=A\b=;\u00194\u0019\u00138\\Yj\u0010\u001b,?\u00107M\u0013VcPv\u0006\ti:\n2\u0002x";
      C[16] = "A~\u001c=\u00053\u0018$X9tc\u0013;,#\u001dw\u0005\u0003\u0000.\u0018a\u0004GW \u0018o\u0004$\u001e}Eg~";
      C[17] = "`\u0018/4\fa<\u0017!&b56\u0016\u0004\"\r56\u0010@y\u00040#S'|\u0010 5j}'\b =\r:$\u0005#[";
      C[18] = "\u0018[ZxTaC_\u000fz%tLBPfIF\u0018\u0003\r8%(DTIpUs@\u0001K\u0001";
      C[19] = "-z\u0000P\f~'&\u0007o\u001am`\u001d\u0007\u0002\u001d|m\u001d\u0007\u000e\u0007|}#\u0012oP?az\u0010\u0011ZcfE";
      C[20] = "p&@qimzzGN~~.xF2ii\u001dhE#M\u007f(aA#~\u0013|i\\>e\".%\u0003)\u0004-:(\u0006~}\"-~TN5,<&P0?p;\u0019";
   }

   final class SourceInitialization {
      public static Logger m$$7yOAzy6zUaDtL14XyGYNTibaj5Toijy12FvVVGU117D1GMXOsx6Wbs70mn44utMnlkBJf88TpWH5zqbKf2yX2hO0HWrqnP8CZ;
      public static MinecraftClient m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      public static Gson m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
      public static MioType0280 m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      public static ExecutorService m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB;
      public static String[] a;
      public static String[] b;
      public static Object[] C;
      public static String[] D;

      public static void runInitialization() throws Throwable {
         String[] var16 = new String[]{
            "\u00a5\u00beZs\u00c9\u00c1\u001e\u00d6\u00a5^\u009ev^XO\u008b\u000fY{\u00cc\u0014\u001eB@\u00abJK", "\u00b1\u00f2v\u009bH", "j\u0004\u00c6"
         };
         a = var16;
         String[] var17 = new String[3];
         b = var17;
         Object[] var18 = new Object[]{
            "*Qu\u001b\u0017_&YtP^W:Qv\u001b7C&PZ@\u0019\\-[j",
            "w\u0019^L/v{\u0011_\u0007f~g\u0019]L\u000fj{\u0018",
            "\u0011X\u00134\u000f*\u0011X\u0004h\u0003%\u000b\u0013\u0004v\u00030\fbT+R",
            ".37#\u000460;-lI,*140X&*&o\u0007R&''5-X0",
            "PPh!TBNXrn\u0019XTRk2\bRTE0\u0005\u0002RYDj/\bd_Ch)\u0019R",
            "\u001c;?[}\u0000\u0015}2[B\u0003\u0014.=\u0007H\r\u0010=7\u0007w",
            "qo\u0003\u000fqPz`\u0012@\fHig\u001b\t",
            "::#am.3|.aR-2/!=",
            "9A/\u0019bd2N>V>m5L<\u001b8&\u0007Y)\u001d",
            ",Ae/0\u0006'Nt`Q\b,Ep:",
            "1pS\u0016\u0011|:\u007fBY||:bV",
            boolean.class,
            "mY8z\u001d$fV)5p$fK=W\\)c]<",
            "4>\u001ei\u0004,>b\u0019V\u0002(hh\u001f;ik8;\u00114Y+\u007fh\u001aV",
            ",W!\u0006X)x\u000e;\u001f6s{\u0014\u0001\u0015]u{\u0007\u0016\u001cLx\u007f\u0007\u0012\u001bQq\u0016Pr\u0000\rsq\u001a*\u0001O\u0015",
            "2E\u0003,-Vk\u001fG(\\\u0007j\u0006>?9\u0004\r@\u001e<$PjE\n,2i=A\b=;\u00194\u0019\u00138\\Yj\u0010\u001b,?\u00107M\u0013VcPv\u0006\ti:\n2\u0002x",
            "A~\u001c=\u00053\u0018$X9tc\u0013;,#\u001dw\u0005\u0003\u0000.\u0018a\u0004GW \u0018o\u0004$\u001e}Eg~",
            "`\u0018/4\fa<\u0017!&b56\u0016\u0004\"\r56\u0010@y\u00040#S'|\u0010 5j}'\b =\r:$\u0005#[",
            "\u0018[ZxTaC_\u000fz%tLBPfIF\u0018\u0003\r8%(DTIpUs@\u0001K\u0001",
            "-z\u0000P\f~'&\u0007o\u001am`\u001d\u0007\u0002\u001d|m\u001d\u0007\u000e\u0007|}#\u0012oP?az\u0010\u0011ZcfE",
            "p&@qimzzGN~~.xF2ii\u001dhE#M\u007f(aA#~\u0013|i\\>e\".%\u0003)\u0004-:(\u0006~}\"-~TN5,<&P0?p;\u0019"
         };
         C = var18;
         String[] var19 = new String[21];
         var19[11] = "java/lang/Boolean";
         D = var19;
         String var7 = MioContract1416.a(22926, -3155);
         m$$7yOAzy6zUaDtL14XyGYNTibaj5Toijy12FvVVGU117D1GMXOsx6Wbs70mn44utMnlkBJf88TpWH5zqbKf2yX2hO0HWrqnP8CZ = LoggerFactory.getLogger(var7);
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh = MinecraftClient.getInstance();
         GsonBuilder var10000 = new GsonBuilder();
         MioType1460.MioType1462 var10 = new MioType1460.MioType1462();
         Class<Item> var9 = Item.class;
         GsonBuilder var8 = var10000;
         var10000 = var8.registerTypeAdapter(var9, var10);
         MioType1460.MioType1461 var13 = new MioType1460.MioType1461();
         Class<BlockItem> var12 = BlockItem.class;
         GsonBuilder var11 = var10000;
         GsonBuilder var14 = var11.registerTypeAdapter(var12, var13);
         GsonBuilder var15 = var14.setPrettyPrinting();
         m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR = var15.create();
         m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z = new MioType1517();
         m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB = Executors.newCachedThreadPool();
      }

      private SourceInitialization() {
      }
   }
}
