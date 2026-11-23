package me.mioclient;

import com.google.gson.JsonElement;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public interface MioContract1666 {
   HttpClient m$$fgPDkVwkhvf3Q37LCcjYoMteMU2HXRlAsC5eKHXuqCRHgXz3ucZWbNB5s66bOp6eS5ULdLSStyZ3OH1W2P5depMiWfTiOQjAF = MioContract1666.SourceInitialization.m$$fgPDkVwkhvf3Q37LCcjYoMteMU2HXRlAsC5eKHXuqCRHgXz3ucZWbNB5s66bOp6eS5ULdLSStyZ3OH1W2P5depMiWfTiOQjAF;
   String[] a = MioContract1666.SourceInitialization.a;
   String[] b = MioContract1666.SourceInitialization.b;
   long g = MioContract1666.SourceInitialization.g;
   Object[] j = MioContract1666.SourceInitialization.j;
   String[] k = MioContract1666.SourceInitialization.k;

   void m$$e7Qs5d79XSoKfloe5TKVERiFm5QXhmKk8VRQOfyIDq6cA7bvR6etzY3GA1KluVBK5XkTwa9aXthYvdRQGby9mjJE5PJG7mFlc(String var1);

   MioType0906.MioEnum0907 m$$yCiMt1QoknjPnUgcoKxW3V1A9supFiVeNxIZmTa6e5ZhXIxispQBaB54DXKqODtdROIMeSLfW8QbK0i9gNvDLPUO0zycjuplM();

   default void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(HttpRequest var1) {
      HttpClient var10000 = m$$fgPDkVwkhvf3Q37LCcjYoMteMU2HXRlAsC5eKHXuqCRHgXz3ucZWbNB5s66bOp6eS5ULdLSStyZ3OH1W2P5depMiWfTiOQjAF;
      BodyHandler var4 = BodyHandlers.ofString();
      HttpRequest var3 = var1;
      HttpClient var2 = var10000;
      CompletableFuture var10 = var2.sendAsync(var3, var4);
      TimeUnit var8 = TimeUnit.SECONDS;
      long var6 = g;
      CompletableFuture var5 = var10;
      CompletableFuture var9 = var5.orTimeout(var6, var8);
      var9.join();
   }

   default HttpRequest m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(String var1, JsonElement var2) {
      JsonElement var3 = var2;
      String var4 = var3.toString();
      BodyPublisher var6 = BodyPublishers.ofString(var4);
      String var5 = var1;
      Builder var10000 = MioType1779.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
      String var10001 = a(-21877, -26139);
      String var9 = a(-21879, -31208);
      String var8 = var10001;
      Builder var7 = var10000;
      var10000 = var7.header(var8, var9);
      var10001 = a(-21880, -8888);
      String var12 = a(-21878, 23326);
      String var11 = var10001;
      Builder var10 = var10000;
      Builder var13 = var10.header(var11, var12);
      return var13.build();
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -21877) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 2;
            case 1 -> 66;
            case 2 -> 109;
            case 3 -> 183;
            case 4 -> 67;
            case 5 -> 74;
            case 6 -> 208;
            case 7 -> 42;
            case 8 -> 169;
            case 9 -> 155;
            case 10 -> 147;
            case 11 -> 65;
            case 12 -> 64;
            case 13 -> 89;
            case 14 -> 59;
            case 15 -> 79;
            case 16 -> 224;
            case 17 -> 203;
            case 18 -> 71;
            case 19 -> 148;
            case 20 -> 220;
            case 21 -> 192;
            case 22 -> 252;
            case 23 -> 95;
            case 24 -> 117;
            case 25 -> 218;
            case 26 -> 194;
            case 27 -> 33;
            case 28 -> 61;
            case 29 -> 29;
            case 30 -> 245;
            case 31 -> 105;
            case 32 -> 4;
            case 33 -> 246;
            case 34 -> 43;
            case 35 -> 206;
            case 36 -> 69;
            case 37 -> 82;
            case 38 -> 214;
            case 39 -> 75;
            case 40 -> 111;
            case 41 -> 196;
            case 42 -> 179;
            case 43 -> 96;
            case 44 -> 181;
            case 45 -> 83;
            case 46 -> 10;
            case 47 -> 167;
            case 48 -> 139;
            case 49 -> 231;
            case 50 -> 112;
            case 51 -> 0;
            case 52 -> 116;
            case 53 -> 164;
            case 54 -> 185;
            case 55 -> 46;
            case 56 -> 85;
            case 57 -> 173;
            case 58 -> 11;
            case 59 -> 219;
            case 60 -> 57;
            case 61 -> 52;
            case 62 -> 138;
            case 63 -> 27;
            case 64 -> 204;
            case 65 -> 141;
            case 66 -> 156;
            case 67 -> 54;
            case 68 -> 88;
            case 69 -> 81;
            case 70 -> 23;
            case 71 -> 197;
            case 72 -> 137;
            case 73 -> 102;
            case 74 -> 212;
            case 75 -> 119;
            case 76 -> 12;
            case 77 -> 228;
            case 78 -> 21;
            case 79 -> 177;
            case 80 -> 53;
            case 81 -> 97;
            case 82 -> 216;
            case 83 -> 240;
            case 84 -> 193;
            case 85 -> 62;
            case 86 -> 80;
            case 87 -> 239;
            case 88 -> 160;
            case 89 -> 16;
            case 90 -> 253;
            case 91 -> 175;
            case 92 -> 166;
            case 93 -> 248;
            case 94 -> 103;
            case 95 -> 159;
            case 96 -> 8;
            case 97 -> 223;
            case 98 -> 35;
            case 99 -> 38;
            case 100 -> 78;
            case 101 -> 158;
            case 102 -> 171;
            case 103 -> 237;
            case 104 -> 126;
            case 105 -> 188;
            case 106 -> 172;
            case 107 -> 178;
            case 108 -> 18;
            case 109 -> 24;
            case 110 -> 225;
            case 111 -> 63;
            case 112 -> 198;
            case 113 -> 31;
            case 114 -> 251;
            case 115 -> 127;
            case 116 -> 108;
            case 117 -> 19;
            case 118 -> 199;
            case 119 -> 236;
            case 120 -> 210;
            case 121 -> 140;
            case 122 -> 45;
            case 123 -> 222;
            case 124 -> 77;
            case 125 -> 91;
            case 126 -> 241;
            case 127 -> 176;
            case 128 -> 134;
            case 129 -> 170;
            case 130 -> 104;
            case 131 -> 202;
            case 132 -> 161;
            case 133 -> 207;
            case 134 -> 235;
            case 135 -> 131;
            case 136 -> 72;
            case 137 -> 17;
            case 138 -> 211;
            case 139 -> 144;
            case 140 -> 32;
            case 141 -> 154;
            case 142 -> 113;
            case 143 -> 191;
            case 144 -> 93;
            case 145 -> 195;
            case 146 -> 9;
            case 147 -> 98;
            case 148 -> 238;
            case 149 -> 201;
            case 150 -> 55;
            case 151 -> 230;
            case 152 -> 37;
            case 153 -> 41;
            case 154 -> 22;
            case 155 -> 114;
            case 156 -> 227;
            case 157 -> 184;
            case 158 -> 68;
            case 159 -> 92;
            case 160 -> 115;
            case 161 -> 209;
            case 162 -> 121;
            case 163 -> 151;
            case 164 -> 44;
            case 165 -> 242;
            case 166 -> 135;
            case 167 -> 132;
            case 168 -> 118;
            case 169 -> 136;
            case 170 -> 129;
            case 171 -> 3;
            case 172 -> 215;
            case 173 -> 47;
            case 174 -> 153;
            case 175 -> 73;
            case 176 -> 100;
            case 177 -> 243;
            case 178 -> 94;
            case 179 -> 30;
            case 180 -> 163;
            case 181 -> 250;
            case 182 -> 145;
            case 183 -> 39;
            case 184 -> 58;
            case 185 -> 70;
            case 186 -> 51;
            case 187 -> 247;
            case 188 -> 84;
            case 189 -> 5;
            case 190 -> 180;
            case 191 -> 162;
            case 192 -> 124;
            case 193 -> 6;
            case 194 -> 20;
            case 195 -> 182;
            case 196 -> 157;
            case 197 -> 26;
            case 198 -> 76;
            case 199 -> 168;
            case 200 -> 25;
            case 201 -> 130;
            case 202 -> 86;
            case 203 -> 99;
            case 204 -> 128;
            case 205 -> 213;
            case 206 -> 14;
            case 207 -> 186;
            case 208 -> 249;
            case 209 -> 48;
            case 210 -> 107;
            case 211 -> 28;
            case 212 -> 133;
            case 213 -> 152;
            case 214 -> 234;
            case 215 -> 123;
            case 216 -> 233;
            case 217 -> 150;
            case 218 -> 205;
            case 219 -> 60;
            case 220 -> 142;
            case 221 -> 254;
            case 222 -> 15;
            case 223 -> 101;
            case 224 -> 232;
            case 225 -> 49;
            case 226 -> 122;
            case 227 -> 244;
            case 228 -> 110;
            case 229 -> 50;
            case 230 -> 13;
            case 231 -> 221;
            case 232 -> 106;
            case 233 -> 189;
            case 234 -> 226;
            case 235 -> 146;
            case 236 -> 255;
            case 237 -> 149;
            case 238 -> 36;
            case 239 -> 87;
            case 240 -> 174;
            case 241 -> 217;
            case 242 -> 1;
            case 243 -> 143;
            case 244 -> 190;
            case 245 -> 187;
            case 246 -> 165;
            case 247 -> 90;
            case 248 -> 200;
            case 249 -> 56;
            case 250 -> 229;
            case 251 -> 7;
            case 252 -> 125;
            case 253 -> 40;
            case 254 -> 120;
            default -> 34;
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

   private static void a() {
      j[0] = "4VT\u0016d\u001d;C\f\u001f>\u0007.\u0019j\u0003>\u0003\fRQ\u0007%\u001d-R\u00065%\u0017'\u007fC\u0019.\u001f;EQ";
      j[1] = "9H~\u0018GL6]&\u0011\u001dV#\u0007@\r\u001dR\u0001L{\t\u0006L L,;\u0006F*ai\u0017\rN6[";
      j[2] = "a.*\u0002\\N\u007f&0M\u0011Te,)\u0011\u0000^e;r \u001dV{#9\u0017\u0013Yg*\u001a\u0016\u0006Ny*";
      j[3] = "pzi+\u001cw{uxd}yp~|>";
      j[4] = long.class;
      k[4] = "java/lang/Long";
      j[5] = "(h=X`16`'\u0017-+,j>K<!,}em')'\\%P:";
      j[6] = "3M`\u0002R|<X8\u000b\bf)\u0002^\u0017\bb\u001a@\u007f\u0006\u0012f";
      j[7] = "\u000f\u0001\u0014*b!\u0000\u0014L#8;\u0015N*?8?7\u0005\u0013>)<\u0011";
      j[8] = "O7iq&3@\"1x|)UxWd|-w3nem.Qr]ea1A3m";
      j[9] = "\tp\u0000p0#\u0005x\u0001;y+\u0019p\u0003p\u001d?\u0005q(22!\u000fq\u0019";
      j[10] = "s\u0000>HHCx\u000f/\u00075[k\b&N";
      j[11] = "\u0005 \u001e\"\u0014\u0015\n5F+N\u000f\u001fo 7N\u000b=$\u00196_\b\u001be*,^\u0002?4\n/S\b\u0007$\u001a0";
      j[12] = "\u007fo\u0016\u0003-YpzN\nwCe (\u0016wGGk\u0011\u0017fDa*\"\rgNE{\u0002\u000ejD}k\u0012";
      j[13] = ">X\r\u0013\n!0QJ\u001b\r:}P\u0007Z\u0019\u001b\u001eK\u0016\u0013\"\u007fdwk;\f|1qG'7|\u0014nq\u001f[%cHK<\u000fy?dmL\u000e!\"Ur\u0016\"*`YhN/\u00057X[<9\r8ez\u0012P\u0017\u0016D[8\f6\u0000ld?1\u0003\u0016Tw.P&\u0000S\u0011\u0006\u0002!1q\u0010\u001d04*kU6\u000f";
      j[14] = "\u007ff\"8gbz{+[~t@e?:\u007fu\u001b`'jg!b~t7\u0019";
      j[15] = "!o5\u0000-@#)5\u0006O\u0013aphPOEc,4[.F$a7<";
      j[16] = "]X\"\u00117h\u0011_l\u000eK\u007f\u0004i!\u0011*e\f2c\u001ar=XTe\u000179c";
      j[17] = "q=\u007f=t\u0004t`z>\u0006\u001a >u\f}\u0010+3\u0019yy\\u?xz>\u0011vX`'7\u001fv!~tjawafy9\u001a,:e8\u0006";
      j[18] = "Ye\u0018\u0012Bj\u0002>\u001bS}s\u0004=\u0001.Gr\u001f&\u0007IG-\u000e1g";
      j[19] = "Rhc\u000eKx\t3`Otd\u0012\r}W\u0019d\u0015-\u001c\t\u0018b\u0003.wO\u000foYQ'W\u00128\u00126q\u0003Nlhk%MH<\u00130~N\t\u0003";
      j[20] = ".\t4quO,O4w\u0017\u0016~\u001ea mv-\u00064s,\u0010+\u001dqw\u0017HbN3vqNy\u000b7M*\b*Kot(N*M\r";
      j[21] = "!#\u001ah6g$~\u001fkDdp9<l8zV\"\u001d}\"~\u001dz\u0019v<px\u007fDs?\u0002";
      j[22] = "%,\\\u0007\u0011:\"oG\t*ct\rC\u0002KbuV\u0001\t\u0013:!0\u0007\u0012V>\u001af[D\u001bvd&Q\u0004\u0010\u0004";
      j[23] = "%;3:c\u001aq;6d\r\u00138~\u0013G\\\u001dFo)[k\u0017t1&gl\u000bZ\u0003\u0016bA\fH<sjpLX\u0019\u0016{A\u0010l;7xD={\u00176<l\ni\u0000wz4\t\u007f\u0000~Xh3_\u0003\r?V\n+/.Xg\u001bS\t>^]/N7\tln$o\u0017(^q-z,4820^3\n\u00073\u0007-lta5\u001chhO7iJ% 1wc\n.Rry4Jvkp?4L\u0014";
   }

   final class SourceInitialization {
      public static HttpClient m$$fgPDkVwkhvf3Q37LCcjYoMteMU2HXRlAsC5eKHXuqCRHgXz3ucZWbNB5s66bOp6eS5ULdLSStyZ3OH1W2P5depMiWfTiOQjAF;
      public static String[] a;
      public static String[] b;
      public static long g;
      public static Object[] j;
      public static String[] k;

      public static void runInitialization() throws Throwable {
         String[] var9 = new String[]{
            "\u00e1\u001b\u00a6\f0\u00fc\u00e9\u0093\u00d8\u00cf",
            "\u00b9e\n\u00beVU\u00ef\u00d1\u00d9\u00af\u0011X\u00eb\u00b25%",
            "N\u0018B\u0004\u00a6\u00c2Pr\u00b7\u00c2>\u00bc\u0083",
            "P\u00c7O\u000e/UX$\u00a5u\u001a\u009d"
         };
         a = var9;
         String[] var10 = new String[4];
         b = var10;
         g = 15L;
         Object[] var11 = new Object[]{
            "4VT\u0016d\u001d;C\f\u001f>\u0007.\u0019j\u0003>\u0003\fRQ\u0007%\u001d-R\u00065%\u0017'\u007fC\u0019.\u001f;EQ",
            "9H~\u0018GL6]&\u0011\u001dV#\u0007@\r\u001dR\u0001L{\t\u0006L L,;\u0006F*ai\u0017\rN6[",
            "a.*\u0002\\N\u007f&0M\u0011Te,)\u0011\u0000^e;r \u001dV{#9\u0017\u0013Yg*\u001a\u0016\u0006Ny*",
            "pzi+\u001cw{uxd}yp~|>",
            long.class,
            "(h=X`16`'\u0017-+,j>K<!,}em')'\\%P:",
            "3M`\u0002R|<X8\u000b\bf)\u0002^\u0017\bb\u001a@\u007f\u0006\u0012f",
            "\u000f\u0001\u0014*b!\u0000\u0014L#8;\u0015N*?8?7\u0005\u0013>)<\u0011",
            "O7iq&3@\"1x|)UxWd|-w3nem.Qr]ea1A3m",
            "\tp\u0000p0#\u0005x\u0001;y+\u0019p\u0003p\u001d?\u0005q(22!\u000fq\u0019",
            "s\u0000>HHCx\u000f/\u00075[k\b&N",
            "\u0005 \u001e\"\u0014\u0015\n5F+N\u000f\u001fo 7N\u000b=$\u00196_\b\u001be*,^\u0002?4\n/S\b\u0007$\u001a0",
            "\u007fo\u0016\u0003-YpzN\nwCe (\u0016wGGk\u0011\u0017fDa*\"\rgNE{\u0002\u000ejD}k\u0012",
            ">X\r\u0013\n!0QJ\u001b\r:}P\u0007Z\u0019\u001b\u001eK\u0016\u0013\"\u007fdwk;\f|1qG'7|\u0014nq\u001f[%cHK<\u000fy?dmL\u000e!\"Ur\u0016\"*`YhN/\u00057X[<9\r8ez\u0012P\u0017\u0016D[8\f6\u0000ld?1\u0003\u0016Tw.P&\u0000S\u0011\u0006\u0002!1q\u0010\u001d04*kU6\u000f",
            "\u007ff\"8gbz{+[~t@e?:\u007fu\u001b`'jg!b~t7\u0019",
            "!o5\u0000-@#)5\u0006O\u0013aphPOEc,4[.F$a7<",
            "]X\"\u00117h\u0011_l\u000eK\u007f\u0004i!\u0011*e\f2c\u001ar=XTe\u000179c",
            "q=\u007f=t\u0004t`z>\u0006\u001a >u\f}\u0010+3\u0019yy\\u?xz>\u0011vX`'7\u001fv!~tjawafy9\u001a,:e8\u0006",
            "Ye\u0018\u0012Bj\u0002>\u001bS}s\u0004=\u0001.Gr\u001f&\u0007IG-\u000e1g",
            "Rhc\u000eKx\t3`Otd\u0012\r}W\u0019d\u0015-\u001c\t\u0018b\u0003.wO\u000foYQ'W\u00128\u00126q\u0003Nlhk%MH<\u00130~N\t\u0003",
            ".\t4quO,O4w\u0017\u0016~\u001ea mv-\u00064s,\u0010+\u001dqw\u0017HbN3vqNy\u000b7M*\b*Kot(N*M\r",
            "!#\u001ah6g$~\u001fkDdp9<l8zV\"\u001d}\"~\u001dz\u0019v<px\u007fDs?\u0002",
            "%,\\\u0007\u0011:\"oG\t*ct\rC\u0002KbuV\u0001\t\u0013:!0\u0007\u0012V>\u001af[D\u001bvd&Q\u0004\u0010\u0004",
            "%;3:c\u001aq;6d\r\u00138~\u0013G\\\u001dFo)[k\u0017t1&gl\u000bZ\u0003\u0016bA\fH<sjpLX\u0019\u0016{A\u0010l;7xD={\u00176<l\ni\u0000wz4\t\u007f\u0000~Xh3_\u0003\r?V\n+/.Xg\u001bS\t>^]/N7\tln$o\u0017(^q-z,4820^3\n\u00073\u0007-lta5\u001chhO7iJ% 1wc\n.Rry4Jvkp?4L\u0014"
         };
         j = var11;
         String[] var12 = new String[24];
         var12[4] = "java/lang/Long";
         k = var12;
         m$$fgPDkVwkhvf3Q37LCcjYoMteMU2HXRlAsC5eKHXuqCRHgXz3ucZWbNB5s66bOp6eS5ULdLSStyZ3OH1W2P5depMiWfTiOQjAF = HttpClient.newHttpClient();
      }

      private SourceInitialization() {
      }
   }
}
