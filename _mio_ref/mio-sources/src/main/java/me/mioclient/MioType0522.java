package me.mioclient;

import java.net.SocketAddress;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.ClientConnection;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;

public final class MioType0522 {
   private transient long spawnTime = System.currentTimeMillis();
   private final String m$$CfylhCixqrLxzm2z7dR5fjioY36FJB35QCXqjdGOcDG3Mqx78NQc1AMVGd3GudAKQjzq5ufEayCAIyXsHXjddgS076wQ7lWf0;
   private final String m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz;
   private final int m$$WYGLFpz2GtMFYezyEuBKXHWT3wUBgoPUvvsSaAMpWRPjElIg16wGsqs7d74VR6Em1n4sGVO8TqawMPXJzTP0KsnunZS1LgWiK;
   private final int m$$MSJKsm0u9Ax2c21WoZZuWpb2CM0ihnUdKen8IVgV7Y5ydGaoVP7Ui8JPYObN8jfyG6n0gGnnLCkhpRTAyVd1k1hbjHzpeTUZv;
   private final int m$$Lm3DzSDLphQglM1ldGbvFCY5WndJLbb5naKMpc3YL2ghReI4zFudzR6JZXsWkJWqyazRrUviGOQX30mSQxhL7xrFmkk8F6oUu;
   private transient BlockPos m$$JjYOy5QJHuLYmT5QgpUru0jpFOMKUrdiE5Tq5iqtn913uakU0QlTzVq666ydecaM1ZIZmk441upwwzjs4BumbHpV3Pb6ILf2L;
   private static int protectionSeed;
   private static final String a;
   private static final long[] b;
   private static final Integer[] c;
   private static final Object[] d = new Object[30];
   private static final String[] e = new String[30];

   public MioType0522(String var1, String var2, int var3, int var4, int var5) {
      this.m$$CfylhCixqrLxzm2z7dR5fjioY36FJB35QCXqjdGOcDG3Mqx78NQc1AMVGd3GudAKQjzq5ufEayCAIyXsHXjddgS076wQ7lWf0 = var1;
      this.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz = var2;
      this.m$$WYGLFpz2GtMFYezyEuBKXHWT3wUBgoPUvvsSaAMpWRPjElIg16wGsqs7d74VR6Em1n4sGVO8TqawMPXJzTP0KsnunZS1LgWiK = var3;
      this.m$$MSJKsm0u9Ax2c21WoZZuWpb2CM0ihnUdKen8IVgV7Y5ydGaoVP7Ui8JPYObN8jfyG6n0gGnnLCkhpRTAyVd1k1hbjHzpeTUZv = var4;
      this.m$$Lm3DzSDLphQglM1ldGbvFCY5WndJLbb5naKMpc3YL2ghReI4zFudzR6JZXsWkJWqyazRrUviGOQX30mSQxhL7xrFmkk8F6oUu = var5;
   }

   public MioType0522(String var1, String var2, BlockPos var3) {
      this.m$$CfylhCixqrLxzm2z7dR5fjioY36FJB35QCXqjdGOcDG3Mqx78NQc1AMVGd3GudAKQjzq5ufEayCAIyXsHXjddgS076wQ7lWf0 = var1;
      this.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz = var2;
      BlockPos var4 = var3;
      this.m$$WYGLFpz2GtMFYezyEuBKXHWT3wUBgoPUvvsSaAMpWRPjElIg16wGsqs7d74VR6Em1n4sGVO8TqawMPXJzTP0KsnunZS1LgWiK = ((Vec3i)var4).getX();
      BlockPos var5 = var3;
      this.m$$MSJKsm0u9Ax2c21WoZZuWpb2CM0ihnUdKen8IVgV7Y5ydGaoVP7Ui8JPYObN8jfyG6n0gGnnLCkhpRTAyVd1k1hbjHzpeTUZv = ((Vec3i)var5).getY();
      BlockPos var6 = var3;
      this.m$$Lm3DzSDLphQglM1ldGbvFCY5WndJLbb5naKMpc3YL2ghReI4zFudzR6JZXsWkJWqyazRrUviGOQX30mSQxhL7xrFmkk8F6oUu = ((Vec3i)var6).getZ();
   }

   public String m$$i7xO2dgT50KRuwyuOOgjw9vEQnTNThd4noLsaTf2DnJ841OxHaPb7te4d7AHKnSonH56b0oCXpa2XvntOPD5EmA66z0ps9CJI(int var1) {
      return this.m$$CfylhCixqrLxzm2z7dR5fjioY36FJB35QCXqjdGOcDG3Mqx78NQc1AMVGd3GudAKQjzq5ufEayCAIyXsHXjddgS076wQ7lWf0;
   }

   public String m$$1MVr3eJZgXtMVja8TBP6chBYrxC7A9EzEdVsmluUUEff24E0nql1csl7q4TL5BrM7hrWI1dyGtLEPryGWLrRmd6dmEohD8x7i(int var1) {
      String var2 = this.m$$CfylhCixqrLxzm2z7dR5fjioY36FJB35QCXqjdGOcDG3Mqx78NQc1AMVGd3GudAKQjzq5ufEayCAIyXsHXjddgS076wQ7lWf0;
      return Formatting.strip(var2);
   }

   public String m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(int var1) {
      return this.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz;
   }

   public int getX(int var1) {
      return this.m$$WYGLFpz2GtMFYezyEuBKXHWT3wUBgoPUvvsSaAMpWRPjElIg16wGsqs7d74VR6Em1n4sGVO8TqawMPXJzTP0KsnunZS1LgWiK;
   }

   public int getY(int var1) {
      return this.m$$MSJKsm0u9Ax2c21WoZZuWpb2CM0ihnUdKen8IVgV7Y5ydGaoVP7Ui8JPYObN8jfyG6n0gGnnLCkhpRTAyVd1k1hbjHzpeTUZv;
   }

   public int m$$HjiSIVZ9dUS8TlMKpIxE8affaHRwy8tWK80lG8agx1AklKkIPp8LYUwz2Tztlc8UU8urjP2wM63nvWp7yHGGqtJGHxTTA5cuq(int var1) {
      return this.m$$Lm3DzSDLphQglM1ldGbvFCY5WndJLbb5naKMpc3YL2ghReI4zFudzR6JZXsWkJWqyazRrUviGOQX30mSQxhL7xrFmkk8F6oUu;
   }

   public BlockPos m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(int var1) {
      if (this.m$$JjYOy5QJHuLYmT5QgpUru0jpFOMKUrdiE5Tq5iqtn913uakU0QlTzVq666ydecaM1ZIZmk441upwwzjs4BumbHpV3Pb6ILf2L == null) {
         this.m$$JjYOy5QJHuLYmT5QgpUru0jpFOMKUrdiE5Tq5iqtn913uakU0QlTzVq666ydecaM1ZIZmk441upwwzjs4BumbHpV3Pb6ILf2L = new BlockPos(
            this.m$$WYGLFpz2GtMFYezyEuBKXHWT3wUBgoPUvvsSaAMpWRPjElIg16wGsqs7d74VR6Em1n4sGVO8TqawMPXJzTP0KsnunZS1LgWiK,
            this.m$$MSJKsm0u9Ax2c21WoZZuWpb2CM0ihnUdKen8IVgV7Y5ydGaoVP7Ui8JPYObN8jfyG6n0gGnnLCkhpRTAyVd1k1hbjHzpeTUZv,
            this.m$$Lm3DzSDLphQglM1ldGbvFCY5WndJLbb5naKMpc3YL2ghReI4zFudzR6JZXsWkJWqyazRrUviGOQX30mSQxhL7xrFmkk8F6oUu
         );
      }

      return this.m$$JjYOy5QJHuLYmT5QgpUru0jpFOMKUrdiE5Tq5iqtn913uakU0QlTzVq666ydecaM1ZIZmk441upwwzjs4BumbHpV3Pb6ILf2L;
   }

   public long getSpawnTime(int var1) {
      return this.spawnTime;
   }

   public void reset(int var1) {
      this.spawnTime = System.currentTimeMillis();
   }

   public boolean m$$JSoAl0USS9T9wefCPoW4i4GgSH6Lrm3SBMuPNPXhJNtXKSY6r6Spvlvc7qivBh79Vf3bOi13GVgAU14snIhr9DUAkkotn5VaK(int var1) {
      int var2 = (a(21338, 6662709391128315038L) + (~var1 & protectionSeed) ^ var1 >>> 3) - -2043553172;
      return m$$YAFqEmkdGEnFKXUjm8VQOMWS7WXRsO5EjtknJDdEbqA6L8054AtJq3J0bPwQccTozhTfn6mrCV6zn3BJoKCsXcJNGeXJoEylk(var2)
         .equals(this.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz);
   }

   public static String m$$YAFqEmkdGEnFKXUjm8VQOMWS7WXRsO5EjtknJDdEbqA6L8054AtJq3J0bPwQccTozhTfn6mrCV6zn3BJoKCsXcJNGeXJoEylk(int var0) {
      String var1 = null;

      try {
         MinecraftClient var4 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         ClientPlayNetworkHandler var5 = var4.getNetworkHandler();
         ClientConnection var6 = var5.getConnection();
         SocketAddress var2 = var6.getAddress();
         SocketAddress var7 = var2;
         var1 = var7.toString();
         int var9 = (
               (
                     (a(30522, 1622158993867333880L) ^ var0 + 5) + a(21560, 6426215290395706361L) >>> a(2664, 7292429901284613547L)
                        | (a(3851, 7386082841439213774L) ^ var0 + 5) + a(2664, 7292429901284613547L)
                           << a(10368, 3246906903656808256L) - a(2664, 7292429901284613547L)
                  )
                  ^ protectionSeed
            )
            - 5;
         String var8 = var1;
         int var3 = var8.indexOf(var9);
         if (var3 > 0) {
            int var12 = var3;
            byte var11 = 0;
            String var10 = var1;
            var1 = var10.substring(var11, var12);
         }

         while (true) {
            String var14 = ".";
            String var13 = var1;
            if (!var13.endsWith(var14)) {
               break;
            }

            String var15 = var1;
            int var18 = var15.length() - 1;
            byte var17 = 0;
            String var16 = var1;
            var1 = var16.substring(var17, var18);
         }
      } catch (Throwable var20) {
      }

      if (var1 != null) {
         String var19 = var1;
         if (!var19.isEmpty()) {
            return var1;
         }
      }

      return a;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
recoveredInitializationExit: {

      a();
      char[] var10003 = "J=J\u0016t\t9U5]\u0014j".toCharArray();
      int var10004 = var10003.length;
      int var12 = 0;
      byte var27 = 95;
      char[] var10002 = var10003;
      int var16 = var10004;
      if (var10004 <= 1) {
         var10003[var12] = (char)(var10003[var12] ^ 95 ^ switch (var12 % 7) {
            case 0 -> 102;
            case 1 -> 11;
            case 2 -> 123;
            case 3 -> 46;
            case 4 -> 71;
            case 5 -> 51;
            default -> 22;
         });
         var12++;
         byte var32 = 95;
      }

      while (var16 > var12) {
         var10002[var12] = (char)(var10002[var12] ^ var27 ^ switch (var12 % 7) {
            case 0 -> 102;
            case 1 -> 11;
            case 2 -> 123;
            case 3 -> 46;
            case 4 -> 71;
            case 5 -> 51;
            default -> 22;
         });
         var12++;
      }

      String var29 = new String(var10002).intern();
      int var18 = -1;
      a = var29;
      long var4 = 339865714673814323L;
      long[] var10 = new long[7];
      int var7 = 0;
      String var8 = "\u00bf\u0093\u0015aYM\u00b4S|J\u0011\u0000HO\u00c8\u00c5\n\u00c6?\u00ee~I\u00edKQ\u0094&O\u00ad\u00f6\u0016\u0097\u00a1\u00f5\u0004\u00ffTR\u00bf\u00ec";
      int var9 = "\u00bf\u0093\u0015aYM\u00b4S|J\u0011\u0000HO\u00c8\u00c5\n\u00c6?\u00ee~I\u00edKQ\u0094&O\u00ad\u00f6\u0016\u0097\u00a1\u00f5\u0004\u00ffTR\u00bf\u00ec"
         .length();
      int var6 = 0;

      label36:
      while (true) {
         var18 = var6;
         var6 += 8;
         byte[] var11 = var8.substring(var18, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var10;
         var18 = var7++;
         long var25 = (var11[0] & 255L) << 56
            | (var11[1] & 255L) << 48
            | (var11[2] & 255L) << 40
            | (var11[3] & 255L) << 32
            | (var11[4] & 255L) << 24
            | (var11[5] & 255L) << 16
            | (var11[6] & 255L) << 8
            | var11[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var36 = var25 ^ var4;
            switch (var30) {
               case 0:
                  var10000[var18] = var36;
                  if (var6 >= var9) {
                     b = var10;
                     c = new Integer[7];
                     protectionSeed = a(19843, 7775908968335039045L);
                     long var2 = 1080792661257368701L;
                     long var22 = 6578193225157859660L;
                     byte var23 = -1;
                     long var0 = 6176072057046068529L;
                     protectionSeed = 562853531;
                     break recoveredInitializationExit;
                  }
                  break;
               default:
                  var10000[var18] = var36;
                  if (var6 < var9) {
                     continue label36;
                  }

                  var8 = "hd?+\u00d5t\u0095}!\u00c3D\u00b3\u00f2\u00e55\u0018";
                  var9 = "hd?+\u00d5t\u0095}!\u00c3D\u00b3\u00f2\u00e55\u0018".length();
                  var6 = 0;
            }

            int var21 = var6;
            var6 += 8;
            var11 = var8.substring(var21, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var10;
            var18 = var7++;
            var25 = (var11[0] & 255L) << 56
               | (var11[1] & 255L) << 48
               | (var11[2] & 255L) << 40
               | (var11[3] & 255L) << 32
               | (var11[4] & 255L) << 24
               | (var11[5] & 255L) << 16
               | (var11[6] & 255L) << 8
               | var11[7] & 255L;
            var30 = 0;
         }
      }
   
}
}

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6080;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   private static void a() {
      d[0] = "~,} \bNu#louVf$e&";
      d[1] = boolean.class;
      e[1] = "java/lang/Boolean";
      d[2] = "LGICB4LG^\u001fN;V\f^\u0001N.Q}\u000e\\\u001f";
      d[3] = "\u001b^\u0017mW\u0002\u001b^\u00001[\r\u0001\u0015\u0000/[\u0018\u0006dUp\u000e";
      d[4] = int.class;
      e[4] = "java/lang/Integer";
      d[5] = "ahm~[Oahz\"W@{#z<WU|R+e\u0005\u0013";
      d[6] = "Dq\u000e)\u0006DKdV\u001bGIEu\f\tLN\\u\u000b;";
      d[7] = "N\u0000B\u0003r9E\u000fSL\u00137N\u0004W\u0016";
      d[8] = "$K%R\u0019@*BbZ\u001e[gC/\u001b5l>knS;\u0019\u0006CN\f\u001ch&JZY>\u0017\u007fioT\t~;\u0019|KEA+]ci9j\u0007Hmx2`\u000b\u0019~U2`\u0011jlU\u0011|:O_x1x\fYb\u0007=f\u0018L`~:\u0018{IciFv=~AS\u0017I}{<r<J\u001d\u0017Nr1";
      d[9] = long.class;
      e[9] = "java/lang/Long";
      d[10] = "V+i+{S]$xd\u0006FO>z'";
      d[11] = "P:R+\u0002\u0003^3\u0015#\u0005\u0018\u00132Xb\"+s04\u00123%P\u001e?!?\u001e\rj\u000f4\r8g>K<R>p\u001e\t\u000b=%ef6t%[Em(q\r\rn6:+8\u0006M5*>-\u000bK45\u0014 ;I\u001c\u000bq?_z\u000f=\u007f.-\u000f\u00197u\u0005\u0002Mi$\u0005\u001c+Z\u000b\u0018\t<\t{\rL)3";
      d[12] = "N@:`q\u0003N@-<}\fT\u000b-\"}\u0019Sz\u007f|(";
      d[13] = "\u001e_G\u001b\u0011_\u001e_PG\u001dP\u0004\u0014PY\u001dE\u0003e\u0001\u0006O\u000e";
      d[14] = "hEGD8G4F\u0015\u001b[]4\u0003\u001e\u00197o`GD@c8b\u0014GO*\\4\u0002OO[";
      d[15] = "\u0011/g\\A\u0010A%{Y}\u001fS9b]\u001b\br\"}]8\u0015J'yK}JN:u\u000f\u0007\u001a\u0015~(0";
      d[16] = "lJ>D\rq?N:4QkmI\u0005U@m\u0001_\"PL<}\f&T<4mK9]Vjg\\;4";
      d[17] = ";Rz[T^rYf\u00001ZoHe^]h;\t;\u00031\u00059\fnSMQgS99";
      d[18] = "\u000b\u0013\n\\xHX\u0017\u000e,2I\f\u0010\u0012V(R\tkUGp\u0005\u0017\u000f\u0003Qx\u0005fP\u0005\u0015xE\u0002\u0006\u0013\u001dx4\u000b\u0013\n\\xHX\u0017\u000e,";
      d[19] = "\u001f3 \u0016i\u000eL7$f<\u001f\u0014$8\u0006XI\u0019ru\u0017<\u001f\u000fzuf";
      d[20] = "]sVrNN\u0000}Xrp~$uvL\u0011G\u000fn\u001aGM\u0015\u001eMxYOu9jCf\u0015\u0014]M@o\u0001\u00149M\u001d}9w\u0011Sw \u000fu)@Nv\rH\"3M!>A.jhg<V9bzA(W?]\u0016W4I 2Eg\u0002B\\N@@ j\u000e4vF0G*JW$0\\\u0000Ag\u001dNL\u0019`\u0018g\u001e\u0017]='&\u001b\u0015Q|Cp\r\u001dQ\r";
      d[21] = "aM\u0005\u0004B^1S\u0013D>U7W\fRRgc\u0013S\b\u00030fKR\u0005YQ%JWE>";
      d[22] = "\u0000oRB\u00159T\u007f]Akg\u00138jp%{rqXU$OYZxi6`Z$e`,G`O\u0004f;XDS\u0006t\t~\\ryu\u0007OUmr\u0007/2\u0007)\u0007p\u0017@F/y\u0001\u0001Z@MPR7eMtgW\r<ZnpgUpY/q{\fAtokR)Dpyk{\fONpX9Pi\u0006%J]\u0006\u007f\u000e%;T\u0013fO%G\u0007\u0017b?";
      d[23] = "n>8'\u001c=2=jx\u007f'2xaz\u0013\u0015f<;#DBdo8,\u000e&2y0,\u007f";
      d[24] = "Wj[\u0000V\u000b\u000bi\t_5\u0011\u000b,\u0002]Y#_hX\u0004\tt];[\u000bD\u0010\u000b-S\u000b5";
      d[25] = "\u001a\u0016hj1HI\u0012l\u001aaO:\u000btfq4N\u0002uyi^\u0010\bb{\u0000";
      d[26] = "\u0012>#*\u001eFF`|}t_Ey{&\u0018m\u00145!pJ:\u0013crp\bTC}d0t";
      d[27] = "<FL0sZ0\u0018Kv\t[a]T,ei1\u001a\u0005KdFhQ\u000577Bl!Y3mN=]\n7i>";
      d[28] = "1x]8D<}~Y;|;k\u0018\u001d:\u001d!cC\f8\u00187=?_<\u001cG";
      d[29] = "\u0002q\u0007WJ\u0011Qu\u0003'\u001a\u000b\u0003d\u0013`\u0015mTbZ\u0016\n\t\u0002tR\u0016{V\u00040RV\u001f\u0000\u00128R'";
   }
}
