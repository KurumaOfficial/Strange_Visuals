package me.mioclient;

import java.util.Set;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CarpetBlock;
import net.minecraft.block.SnowBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.state.State;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public final class MioType0298 implements MioContract1416 {
   private static final Set m$$wRSRvze7JubEJpPoUC5M2e76xYWBi1SpompforZ6Bb0D7AEUCrgABVskncy6Z45KZscSRQezWM2wB4JpCk2hZLFBm8PvzlPfn;
   private static int protectionSeed = 2099107160;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType0298() {
   }

   public static boolean m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(BlockPos var0, int var1) {
      BlockPos var4 = var0;
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var2 = ((World)var3).getBlockState(var4);
      int var6 = (1318538985 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      BlockState var5 = var2;
      if (m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var6)) {
         BlockState var7 = var2;
         if (!(((AbstractBlockState)var7).getBlock() instanceof CarpetBlock)) {
            return true;
         }
      }

      return false;
   }

   public static boolean m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb(BlockPos var0, int var1) {
      BlockPos var3 = var0;
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var10000 = ((World)var2).getBlockState(var3);
      int var5 = (-1336365337 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
      BlockState var4 = var10000;
      return m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var5);
   }

   public static boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(BlockState var0, int var1) {
      BlockState var3 = var0;
      Block var2 = ((AbstractBlockState)var3).getBlock();
      BlockState var4 = var0;
      if (!((AbstractBlockState)var4).isAir()) {
         Block var6 = var2;
         Set var5 = m$$wRSRvze7JubEJpPoUC5M2e76xYWBi1SpompforZ6Bb0D7AEUCrgABVskncy6Z45KZscSRQezWM2wB4JpCk2hZLFBm8PvzlPfn;
         if (!var5.contains(var6)) {
            Block var8 = Blocks.SNOW;
            BlockState var7 = var0;
            if (((AbstractBlockState)var7).isOf(var8)) {
               int var10 = ((747329464 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var1) & 0xFF);
               BlockState var9 = var0;
               if (m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var9, var10)) {
                  return false;
               }
            }

            BlockPos var13 = BlockPos.ORIGIN;
            ClientWorld var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var11 = var0;
            VoxelShape var14 = ((AbstractBlockState)var11).getCollisionShape((BlockView)var12, var13);
            if (var14.isEmpty()) {
               Block var16 = Blocks.COBWEB;
               BlockState var15 = var0;
               if (!((AbstractBlockState)var15).isOf(var16)) {
                  return false;
               }
            }

            return true;
         }
      }

      return false;
   }

   static boolean m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(BlockState var0, int var1) {
      IntProperty var10001 = SnowBlock.LAYERS;
      byte var2 = 0;
      Integer var5 = Integer.valueOf(var2);
      IntProperty var4 = var10001;
      BlockState var3 = var0;
      Integer var6 = (Integer)((State)var3).get((Property)var4, var5);
      return var6 < (-883777411 + (~var1 & protectionSeed) ^ var1 >>> 3) - -193505952;
   }

   public static boolean m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(BlockState var0) {
      BlockState var1 = var0;
      Block var2 = ((AbstractBlockState)var1).getBlock();
      float var10000 = var2.getBlastResistance();
      int var3 = 1142292480;
      if (var10000 >= 600.0F) {
         BlockState var4 = var0;
         Block var5 = ((AbstractBlockState)var4).getBlock();
         if (((AbstractBlock)var5).getHardness() >= 0.0F) {
            return true;
         }
      }

      return false;
   }

   public static boolean m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(BlockState var0, int var1) {
      BlockState var2 = var0;
      Block var3 = ((AbstractBlockState)var2).getBlock();
      float var10000 = var3.getBlastResistance();
      int var4 = ((-362464336 + var1 >>> 5 | -362464336 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      if (var10000 >= Float.intBitsToFloat(var4)) {
         BlockState var5 = var0;
         Block var6 = ((AbstractBlockState)var5).getBlock();
         if (((AbstractBlock)var6).getHardness() < 0.0F) {
            return true;
         }
      }

      return false;
   }

   public static boolean m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(BlockState var0) {
      BlockState var1 = var0;
      Block var2 = ((AbstractBlockState)var1).getBlock();
      float var10000 = var2.getBlastResistance();
      int var3 = 1142292480;
      if (var10000 < 600.0F) {
         BlockState var4 = var0;
         Block var5 = ((AbstractBlockState)var4).getBlock();
         if (var5.getBlastResistance() >= 0.0F) {
            return true;
         }
      }

      BlockState var6 = var0;
      Block var7 = ((AbstractBlockState)var6).getBlock();
      return ((AbstractBlock)var7).getHardness() == 0.0F;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "\u0014\u0014}(&T\u0014\u0014jt*[\u000e_jj*N\t.;0s\r";
      g[1] = "\u0003iJ4\u0000c\u0003i]h\fl\u0019\"]v\fy\u001eS\f(Y2";
      g[2] = boolean.class;
      h[2] = "java/lang/Boolean";
      g[3] = ":\tRjCD:\tE6OK BE(O^'3\u0017}\u001c\u001f";
      g[4] = "\u0010\nHU-L\u0010\n_\t!C\nA_\u0017!V\r0\u000eHs\u001d";
      g[5] = "p~9-{>p~.qw1j5.ow$mD\u007f5#";
      g[6] = "\u0012)\\c\u0010/\u001c \u001bk\u00174Q!V*8\"\nu;X)\u0018F\u001b\u00137\u0018\u000f\u001d\rKI>\u0016-\u001f\u0005\u007f(.\u00105\"t\u001c\u00154.1L\u0013q\u001b$\u0015a\nu+>DY,\t\u0017;'?*\u0011(.\u0001g\u001c\u0003\u0005u6c3\u000e'\u000b\u0016W7.:'E>8\u001a\f~1CK\nM>\nL3\n, B^N";
      g[7] = int.class;
      h[7] = "java/lang/Integer";
      g[8] = "\u0004\u0012|\ta\r\u001a\u001afF\u001c\u001d\u001a";
      g[9] = "b\u001cp.19i\u0013aaP7b\u0018e;";
      g[10] = "\u001a/]N}C\u001a/J\u0012qL\u0000dJ\fqY\u0007\u0015\u001fS(";
      g[11] = float.class;
      h[11] = "java/lang/Float";
      g[12] = "\"\u0007o\u000b8\u0013)\b~DP\u0013'\u0007m";
      g[13] = "2\u001d'y|i<\u0014`q{rq\u0015-0PE(=lx^0\u0010\u0015L'yA0\u001cXr[>i?m\u007flW-O~` h=\u000baB\\C\u0011\u001eoSWI\u001dO|~WI\u0007<n~tU,\u0019]STQ\u001a\u000f`,XO\u000e\u001abU_1m\u001faB#_+(Cxr`k->YYc\u000bALYT";
      g[14] = long.class;
      h[14] = "java/lang/Long";
      g[15] = "cf9F\f\u000fhi(\tk\r}b(BP";
      g[16] = "$T\u0014C\u0004j$T\u0003\u001f\be>\u001f\u0003\u0001\bp9nRZ_:";
      g[17] = ")h|%w\u000e\"gmj\u001a\r.yk68\u0000/l";
      g[18] = "~N\u0017F\b 1\f\u000eVf9-<JXZc.RN\u001f\u0001#C\u0002\n\u001a[3-\u0006MA\u001b^}BH\u001b\u000b0y\u0005\u0013[f`=\u0000IK\bdz[\t&X \u007f\u0001\u0019H\\g$At\u0018\u0018b~Q\u001a\u001c_9><IT\u0005>-B\u0006\u0016\u001c.C";
      g[19] = "&'U\u007f@!!cX\u001eO*<8Nr}}\u007fh\u0014$*6z6\u0017lW|~b)'Rx~9\u0018\"R<#X";
      g[20] = "\u0003a]owx\u0018k_mFc\fele\"\u007f\u0007\u0019\u000fc8s\u0012eLh~3j";
      g[21] = ".\u0005\u0005_\"M5\u000f\u0007]\u0013I.\u0019\u0017QTYG@\u0005BbO;\u0003\u000e\u0004\"7.\u0005\u0005_\"M5\u000f\u0007]\u0013";
      g[22] = "Jj\u0011\fVe\nl\u001e_kfZ-\u001b#\u00108+\\\u0013-\"q=~\u000f\u0001[F\u0017~.3\u0011H\t_\u000e\u0007\u000fdGL0:\u0011F\u0011?C\\*f+f\u0010$PX.\\\u000f\u0007TR\u0012|\u0012\u0011${K16Y\u0014J\nz\b# LJZ\n\u001c%{\u0018k\u0017\u0001%A2B>?\tMG}*S\bq'[Bc\r|\n`\u0018\u0005\n8\u0007\u0001O\f\u0015r\u000e}\f\u0007S2v8\n\\UbG=\n\u0018\b\u0003";
      g[23] = "\b\u001db\u0014}vB\u00196*jf\u0005GkFX:D\u001d4*0vFX4U7eDA\f";
      g[24] = "w\u0015r\u0019\u0000\u007fpQ\u007fx\u000ftm\ni\u0014=#/P7Ej iU0\u0019[%i\u0011mx";
      g[25] = "Y\u001d \"aX^Y-CnSC\u0002;/\\\u0004\u0001Xf{\u000b\u0004Q[$*h\\D\r`C0\u0001M\u0006%(1DU\u001f\\xuGF\u001cd o\u000eFb";
      g[26] = "<{\u001c\u0017zTqiNP\u0013[j|8\roAPg<\btSp\u0000O\u0003mKt|\f\b+\u000b\f?\u000fSl\u0002s8\u001cQu:";
      g[27] = "jR\u001138\u0016-R]2V\u00108\u0016\u0001n:\"eQ[1VNj\u0018\u0005p=O/\u0000\u001c\t0\n)\u000b\u000bo7N$j";
      g[28] = "\u0003x\u000eb\u0000vK4\u000bea\u0014v1'Q\u0000-]*KZ\\\u007fL\t)D^\u001fk.\u0012{\u0004~\u000f\t\u0011r\u0010~k\tL`(\u001dC\u0017&=\u001e\u001f{\u0004\u001fk\u001c\"pw\u001c</+|.9z-<k&+\\9=m\u0019GJ%#rv\u0014z\u0013(\u000e\n\u0011]1\u0000\\p'[!-x\u000e\u00069!6R\u00056\u0000\b*@y\fx\r!\r%v=\u000e8C1\n~\u0005~\u0003I";
      g[29] = "=\u001fT*@d:[YKOo'\u0000O'}8eZ\u0010w*sa\u000e\u00169W9eZ(";
      g[30] = "\u000eX\u0019\u0004\\)VBP\u0004\"tXZ\u0000\u001aNF\f\u001fYE\"(M\u0019^\u001c\u0013-M]\u0003}";
      g[31] = "6\u0011\u0003;\u001f\bv\u0017\fh\"\u000b&V94i\fO'*\u000bB3i'\t*Y)4&P\u0010A\u000bk \u00107e\u001c3$9\u0018\u0012 J\u0004=0A\u0004K*;6\u001d\u0007G>\f\u001fmSG@[8D'n\u000b\u0006/G E=XdI0n\u001d\u0011m\u001e>c\u0001$ls/F%2\u0013}\u001eUG9\u0010\u0018)W\u001bPTD\u0011v\u001b\n2CU{z];\\\u001fr\u0006\u001e0\u001a_\nC\u0018k\u001c\u000f;F\u0018/An";
      g[32] = ")YE)So.\u001dHH\\d3F^$n7v\u0019\u0007w9c%Y@4Gy6Z^HRe1\u001f\u00027G47O9#Uwv\u001dF6\u0004q&&";
      g[33] = "\u0014'\u00141\u0018{[e\r!vnN3\u000b8\u0017cRUI/J8D;Mh\u0011x)l\u000fnHd\u0018i\u000f*\u0015\u0005";
      g[34] = "b\u000f\u0005o\f:(\u000bQQ\u001b*oU\f=)|-\bVl~xn\n\u0014i\u0001\u007f}\b\rQ";
   }

   static {
      long[] var24 = new long[]{
         -2936827596760461042L,
         -5141662721418049667L,
         -6734717770007680973L,
         -4359922767780132694L,
         6184381300318444100L,
         -2283162421529230403L,
         -7399388038201455334L,
         -6010736560721600358L,
         -7383100626129332294L,
         -5620965584461357274L,
         8051352977984997830L,
         116085208848236222L,
         5041956491630695872L,
         3723732011442432045L,
         7702593350333350006L,
         -2116548698422739941L,
         -6369101107121904513L,
         -7726288639625228195L,
         6892746203536950945L,
         -3254168482456969044L,
         -857753448839398994L,
         4113753074196720485L,
         -3500593716459796797L,
         4831114147570405355L,
         4574427590629795184L,
         5510387235714079612L,
         -1639779318863693453L
      };
      c = var24;
      Integer[] var25 = new Integer[27];
      d = var25;
      long[] var26 = new long[]{3236782292543498265L, 3403191522681021319L, 8068154609515818602L};
      e = var26;
      Long[] var27 = new Long[3];
      f = var27;
      Object[] var28 = new Object[]{
         "\u0014\u0014}(&T\u0014\u0014jt*[\u000e_jj*N\t.;0s\r",
         "\u0003iJ4\u0000c\u0003i]h\fl\u0019\"]v\fy\u001eS\f(Y2",
         boolean.class,
         ":\tRjCD:\tE6OK BE(O^'3\u0017}\u001c\u001f",
         "\u0010\nHU-L\u0010\n_\t!C\nA_\u0017!V\r0\u000eHs\u001d",
         "p~9-{>p~.qw1j5.ow$mD\u007f5#",
         "\u0012)\\c\u0010/\u001c \u001bk\u00174Q!V*8\"\nu;X)\u0018F\u001b\u00137\u0018\u000f\u001d\rKI>\u0016-\u001f\u0005\u007f(.\u00105\"t\u001c\u00154.1L\u0013q\u001b$\u0015a\nu+>DY,\t\u0017;'?*\u0011(.\u0001g\u001c\u0003\u0005u6c3\u000e'\u000b\u0016W7.:'E>8\u001a\f~1CK\nM>\nL3\n, B^N",
         int.class,
         "\u0004\u0012|\ta\r\u001a\u001afF\u001c\u001d\u001a",
         "b\u001cp.19i\u0013aaP7b\u0018e;",
         "\u001a/]N}C\u001a/J\u0012qL\u0000dJ\fqY\u0007\u0015\u001fS(",
         float.class,
         "\"\u0007o\u000b8\u0013)\b~DP\u0013'\u0007m",
         "2\u001d'y|i<\u0014`q{rq\u0015-0PE(=lx^0\u0010\u0015L'yA0\u001cXr[>i?m\u007flW-O~` h=\u000baB\\C\u0011\u001eoSWI\u001dO|~WI\u0007<n~tU,\u0019]STQ\u001a\u000f`,XO\u000e\u001abU_1m\u001faB#_+(Cxr`k->YYc\u000bALYT",
         long.class,
         "cf9F\f\u000fhi(\tk\r}b(BP",
         "$T\u0014C\u0004j$T\u0003\u001f\be>\u001f\u0003\u0001\bp9nRZ_:",
         ")h|%w\u000e\"gmj\u001a\r.yk68\u0000/l",
         "~N\u0017F\b 1\f\u000eVf9-<JXZc.RN\u001f\u0001#C\u0002\n\u001a[3-\u0006MA\u001b^}BH\u001b\u000b0y\u0005\u0013[f`=\u0000IK\bdz[\t&X \u007f\u0001\u0019H\\g$At\u0018\u0018b~Q\u001a\u001c_9><IT\u0005>-B\u0006\u0016\u001c.C",
         "&'U\u007f@!!cX\u001eO*<8Nr}}\u007fh\u0014$*6z6\u0017lW|~b)'Rx~9\u0018\"R<#X",
         "\u0003a]owx\u0018k_mFc\fele\"\u007f\u0007\u0019\u000fc8s\u0012eLh~3j",
         ".\u0005\u0005_\"M5\u000f\u0007]\u0013I.\u0019\u0017QTYG@\u0005BbO;\u0003\u000e\u0004\"7.\u0005\u0005_\"M5\u000f\u0007]\u0013",
         "Jj\u0011\fVe\nl\u001e_kfZ-\u001b#\u00108+\\\u0013-\"q=~\u000f\u0001[F\u0017~.3\u0011H\t_\u000e\u0007\u000fdGL0:\u0011F\u0011?C\\*f+f\u0010$PX.\\\u000f\u0007TR\u0012|\u0012\u0011${K16Y\u0014J\nz\b# LJZ\n\u001c%{\u0018k\u0017\u0001%A2B>?\tMG}*S\bq'[Bc\r|\n`\u0018\u0005\n8\u0007\u0001O\f\u0015r\u000e}\f\u0007S2v8\n\\UbG=\n\u0018\b\u0003",
         "\b\u001db\u0014}vB\u00196*jf\u0005GkFX:D\u001d4*0vFX4U7eDA\f",
         "w\u0015r\u0019\u0000\u007fpQ\u007fx\u000ftm\ni\u0014=#/P7Ej iU0\u0019[%i\u0011mx",
         "Y\u001d \"aX^Y-CnSC\u0002;/\\\u0004\u0001Xf{\u000b\u0004Q[$*h\\D\r`C0\u0001M\u0006%(1DU\u001f\\xuGF\u001cd o\u000eFb",
         "<{\u001c\u0017zTqiNP\u0013[j|8\roAPg<\btSp\u0000O\u0003mKt|\f\b+\u000b\f?\u000fSl\u0002s8\u001cQu:",
         "jR\u001138\u0016-R]2V\u00108\u0016\u0001n:\"eQ[1VNj\u0018\u0005p=O/\u0000\u001c\t0\n)\u000b\u000bo7N$j",
         "\u0003x\u000eb\u0000vK4\u000bea\u0014v1'Q\u0000-]*KZ\\\u007fL\t)D^\u001fk.\u0012{\u0004~\u000f\t\u0011r\u0010~k\tL`(\u001dC\u0017&=\u001e\u001f{\u0004\u001fk\u001c\"pw\u001c</+|.9z-<k&+\\9=m\u0019GJ%#rv\u0014z\u0013(\u000e\n\u0011]1\u0000\\p'[!-x\u000e\u00069!6R\u00056\u0000\b*@y\fx\r!\r%v=\u000e8C1\n~\u0005~\u0003I",
         "=\u001fT*@d:[YKOo'\u0000O'}8eZ\u0010w*sa\u000e\u00169W9eZ(",
         "\u000eX\u0019\u0004\\)VBP\u0004\"tXZ\u0000\u001aNF\f\u001fYE\"(M\u0019^\u001c\u0013-M]\u0003}",
         "6\u0011\u0003;\u001f\bv\u0017\fh\"\u000b&V94i\fO'*\u000bB3i'\t*Y)4&P\u0010A\u000bk \u00107e\u001c3$9\u0018\u0012 J\u0004=0A\u0004K*;6\u001d\u0007G>\f\u001fmSG@[8D'n\u000b\u0006/G E=XdI0n\u001d\u0011m\u001e>c\u0001$ls/F%2\u0013}\u001eUG9\u0010\u0018)W\u001bPTD\u0011v\u001b\n2CU{z];\\\u001fr\u0006\u001e0\u001a_\nC\u0018k\u001c\u000f;F\u0018/An",
         ")YE)So.\u001dHH\\d3F^$n7v\u0019\u0007w9c%Y@4Gy6Z^HRe1\u001f\u00027G47O9#Uwv\u001dF6\u0004q&&",
         "\u0014'\u00141\u0018{[e\r!vnN3\u000b8\u0017cRUI/J8D;Mh\u0011x)l\u000fnHd\u0018i\u000f*\u0015\u0005",
         "b\u000f\u0005o\f:(\u000bQQ\u001b*oU\f=)|-\bVl~xn\n\u0014i\u0001\u007f}\b\rQ"
      };
      g = var28;
      String[] var29 = new String[35];
      var29[2] = "java/lang/Boolean";
      var29[7] = "java/lang/Integer";
      var29[11] = "java/lang/Float";
      var29[14] = "java/lang/Long";
      h = var29;
      Block var23 = Blocks.TRIPWIRE;
      Block var22 = Blocks.TRIPWIRE_HOOK;
      Block var21 = Blocks.LIGHT;
      Block var20 = Blocks.GLOW_LICHEN;
      Block var19 = Blocks.SOUL_FIRE;
      Block var18 = Blocks.FIRE;
      m$$wRSRvze7JubEJpPoUC5M2e76xYWBi1SpompforZ6Bb0D7AEUCrgABVskncy6Z45KZscSRQezWM2wB4JpCk2hZLFBm8PvzlPfn = Set.of(var18, var19, var20, var21, var22, var23);
   }
}
