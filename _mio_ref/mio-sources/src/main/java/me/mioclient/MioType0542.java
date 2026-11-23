package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.crash.CrashException;

public class MioType0542 implements Runnable, MioContract1416 {
   private final SpeedMineModule m$$IWlYSamxGcutQDzeb9uEhJm9TjE9523xQQ4Dg5XxQvhBNYwKPvDJawpnPSg2YCDnXoByuknAgTWJ0KU0ss7PovPcUy7V2PAaF;
   private final long m$$NjiA0OtEyqlXbW7K6OA2HNBboH6aEfEh8r9iVn5yfGprN6Uf1LFLpcIZ53r8gGdXEvZ6L61lDOET4y8PLHwTWQBFSuE6WUvQy;
   private final Item m$$RX5mmZjJm3cnJABZGwksdKl7IpDJL4gEu4sdf7y3X8Sk0AZmrCCUKw8A1Tump2FKbppnwln7vEZrWkK1JwkBSiRre2fRe6ETy;
   private final int m$$0LCeUz15yjXTmxL4VAzTs2Rcmcx2gyZmqRDmOSgDKYCmyuLlPPryQMvputZ4ZlaNucDH13zu66MT9lcMvHanLVKbkVYHix3DD;
   private final int m$$QczRB4q3FtmlVFAkgjavj41CadGwb1W6CVCklBI70EpRTfqXmGEG46vogPtQNHMuo6FjELphhN7WMAShv5PATPGWQlCsMse8p;
   private static int protectionSeed = -655898;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0542(SpeedMineModule var1, Item var2, int var3, int var4) {
      this.m$$RX5mmZjJm3cnJABZGwksdKl7IpDJL4gEu4sdf7y3X8Sk0AZmrCCUKw8A1Tump2FKbppnwln7vEZrWkK1JwkBSiRre2fRe6ETy = var2;
      this.m$$0LCeUz15yjXTmxL4VAzTs2Rcmcx2gyZmqRDmOSgDKYCmyuLlPPryQMvputZ4ZlaNucDH13zu66MT9lcMvHanLVKbkVYHix3DD = var3;
      this.m$$QczRB4q3FtmlVFAkgjavj41CadGwb1W6CVCklBI70EpRTfqXmGEG46vogPtQNHMuo6FjELphhN7WMAShv5PATPGWQlCsMse8p = var4;
      this.m$$NjiA0OtEyqlXbW7K6OA2HNBboH6aEfEh8r9iVn5yfGprN6Uf1LFLpcIZ53r8gGdXEvZ6L61lDOET4y8PLHwTWQBFSuE6WUvQy = System.currentTimeMillis();
      this.m$$IWlYSamxGcutQDzeb9uEhJm9TjE9523xQQ4Dg5XxQvhBNYwKPvDJawpnPSg2YCDnXoByuknAgTWJ0KU0ss7PovPcUy7V2PAaF = var1;
   }

   @Override
   public void run() {
      SpeedMineModule var10000 = this.m$$IWlYSamxGcutQDzeb9uEhJm9TjE9523xQQ4Dg5XxQvhBNYwKPvDJawpnPSg2YCDnXoByuknAgTWJ0KU0ss7PovPcUy7V2PAaF;
      int var2 = ((int)(b(907, 2295692349510669799L) - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
         | (int)(b(21444, 8667958659420063147L) - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535;
      SpeedMineModule var1 = var10000;
      if (var1.m$$I1nSHx2jdJSBaWHYt2AV7sLt3bkL3bH94ksnfYVjA1U6ztSuPQOkvTlJefRu1buVmCmjPuEbQVYyCYBAgNFT1nkHXS9P2X9EX(var2) != null) {
         int var4 = (~((33965 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (45958 ^ protectionSeed >>> 16 & 65535) & 65535;
         SpeedMineModule var3 = this.m$$IWlYSamxGcutQDzeb9uEhJm9TjE9523xQQ4Dg5XxQvhBNYwKPvDJawpnPSg2YCDnXoByuknAgTWJ0KU0ss7PovPcUy7V2PAaF;
         if (!var3.m$$I1nSHx2jdJSBaWHYt2AV7sLt3bkL3bH94ksnfYVjA1U6ztSuPQOkvTlJefRu1buVmCmjPuEbQVYyCYBAgNFT1nkHXS9P2X9EX(var4).equals(this)) {
            return;
         }
      }

      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var12 = ((PlayerEntity)var5).getInventory();
      int var7 = this.m$$QczRB4q3FtmlVFAkgjavj41CadGwb1W6CVCklBI70EpRTfqXmGEG46vogPtQNHMuo6FjELphhN7WMAShv5PATPGWQlCsMse8p;
      PlayerInventory var6 = var12;
      ItemStack var13 = var6.getStack(var7);
      Item var9 = this.m$$RX5mmZjJm3cnJABZGwksdKl7IpDJL4gEu4sdf7y3X8Sk0AZmrCCUKw8A1Tump2FKbppnwln7vEZrWkK1JwkBSiRre2fRe6ETy;
      ItemStack var8 = var13;
      if (!var8.isOf(var9)) {
         int var11 = (~((33009 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (36433 ^ protectionSeed >>> 16 & 65535) & 65535;
         int var10 = this.m$$0LCeUz15yjXTmxL4VAzTs2Rcmcx2gyZmqRDmOSgDKYCmyuLlPPryQMvputZ4ZlaNucDH13zu66MT9lcMvHanLVKbkVYHix3DD;
         MioType1253.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var10, var11);
      }
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof MioType0542 var2
         ? var2.m$$NjiA0OtEyqlXbW7K6OA2HNBboH6aEfEh8r9iVn5yfGprN6Uf1LFLpcIZ53r8gGdXEvZ6L61lDOET4y8PLHwTWQBFSuE6WUvQy
            == this.m$$NjiA0OtEyqlXbW7K6OA2HNBboH6aEfEh8r9iVn5yfGprN6Uf1LFLpcIZ53r8gGdXEvZ6L61lDOET4y8PLHwTWQBFSuE6WUvQy
         : false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 22125) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   private static void a() {
      g[0] = "c\u0019{Z\u001ach\u0016j\u0015gvz\fhV";
      g[1] = long.class;
      h[1] = "java/lang/Long";
      g[2] = "7sf^\u0019@9z!V\u001e[t{l\u0017%\u001boY>a1}\u001c`\fQ\n\u00198L\u0001t\u0007v.R\u0018R\u001bkiw%I\"Am~|r\u0011\u001a9d,q\u001a{\rF~X\u0000I7 $P\u0012Cn$0\u0002(v\u0016'<z4BhQ\u0003fGw\bPyW\bG#\\\u000f~E[5w\f\u0002?v/Z&t ";
      g[3] = int.class;
      h[3] = "java/lang/Integer";
      g[4] = "Z-r\u000feKT$5\u0007bP\u0019%xFFg\u0002--;8TT\u0010>-\\os\"dQ:i~\u001fl,zC~;j[Y\\\u0003x5\u00128HD;*\u0000`Mm|8\u000e[h\u0007\u000b\t\u0014oQp+\u0005Q9Vf*\t\tHoe.4\u0003D\u0014tqj\rkKp\u001e/#ze\u000e.\u000b\tUT^z87h";
      g[5] = "5l'\u0004\f\u001c5l0X\u0000\u0013/'0F\u0000\u0006(Vb\u001dXL";
      g[6] = "T\fg6SZT\fpj_UNGpt_@I6\"/\u0007\u0001";
      g[7] = boolean.class;
      h[7] = "java/lang/Boolean";
      g[8] = "!P\u0017rvS!P\u0000.z\\;\u001b\u00000zI<jRj-\u000b";
      g[9] = "\u000b\u000eK\u001c\u001cc\u000b\u000e\\@\u0010l\u0011E\\^\u0010y\u00164\b\u0006G";
      g[10] = "H]k\u0016\btFT,\u001e\u000fo\u000bUa_\bQ\u0016S 2+Kcu\u0016\f0B\u0016V\r\u0015\u0005~pV#\u0010\u0013Y\u0015T<5PcNi\u0006\u0001')\u0016[\u0001\u0014\u0013,rn$\u0001\u0003~A@\u0010\u001f1)C\b\u000f8/]_\u000e\u0007\u0012\u0014M@j\u00031\u001b)`u\u0014.P+h]\u0016\bRZtN7\u00135,M\b7\u000e9";
      g[11] = void.class;
      h[11] = "java/lang/Void";
      g[12] = "(T\u0004;HM&]C3OVk\\\u000erda2tO:j\u0014\n\\oeMe*U{0o\u001asvN=Xs7\u0006]\"\u0014L'BB\u0000hg\u000bWL\u0011cm\u0007\u0006_<cm\u001duM<@q6P~\u0011`u\u0000FCnlk\u0014SA\u0017k\u0015wVB\u0000\u0017{1a`:FDqd\u001d\u001bmG\u0011\bo\u001b`";
      g[13] = "`\u0012'=5*k\u001d6rT$`\u00162(";
      g[14] = "\u0003sD xwCk\u0007%\u0005c\u0016;~pc]zg\u0005+iDa]V\u0016EWF-v\u0017:}~k\u0004#fB\u0001}\u007fx9eAqQ\u0018[ds.bwwzajg\u0010BeDK[\u000bhh`j\u0006#xX_\\Z+]{w}f\u0017TwqFu\u0000j@tK\u0006/fFjL\u000e\u0011?V\u000bZoI?8\u0002'_/bk],?sx7\u0005t\u0007;:kU\u0017";
      g[15] = "c\u000fjZ\u001akiIw4Hp(\ndR_Q3\u0015dqBi6\u0011r4[a\"@e\fL|/p";
      g[16] = "]HUNp>\u0002Q\u0010\u001c\u001f#\u000eRH\u0014s\u0011X\u0017\u0015O/F^VVBq(R\u0011J\u0017\u001f";
      g[17] = "t[K\u000e+s|\u0007\u0012\u000eB\\\u0000@y$#e+[\u0015/\u007f7:xw1}W\u001d_L\u000e'6yxO\u000736\u001dx\u0012\u0015\u000bU5fxH=W\ruA\u001e?j\u0006\u0006BI\fc\n_g\u000f\u000et\u001dWu)\u001au\u001bh\u0019?\u0006k\u0004\u0007J\u000f0`x{O(\u0012H*\u0001y.\u0002e\u000e\u007fXL\u0002~$thu:b4\bDM-\u007f98\u0012Kz>$^O\u0018%5D";
      g[18] = "i\u0010<\u0001W!)\u000f ]4#?\t,XX\u0011iLq\u0000\bFn\u0015!PZ+#\u0019+T4{m\u0019pBP!h\u001b6?";
      g[19] = "kZ/c#vg\u001d36M};^15!Ok\u001ejbM\"h\u001aa2+\u007f;EjRv}&\u001c256b:@Q";
      g[20] = "\u0012n\u001f\u0005\u0019+L;\u000e\u0015w#\u0001&\u000eY78\\V]\u001b5(M3\u0011\u0005+\u000fTc\u0019\"G;hF\u000b\u001c.\u0005cf,Y(xow\u000b\u0019L\n}5^\u001dI\u001dVW\u0002\"1$qI*\u00056\u001e\u0016j\u0005*M\u0007wQ\u0019XO\r\u0015J;\u000b('aV\u0004\u001a:xm`?\u001f\u0015%Ut\u0002&)-\u001ch\u0001dMx\u0015:\u0000\u0002\u0010+J1`^I~\u001dj\u0006\u0003\u001a!\u0016\n_\u001f\u0012 Fk\n\u001e\u001d:-";
   }

   static {
      long[] var18 = new long[]{
         6685227159563476365L,
         6013587511941250515L,
         -9110047776158585631L,
         2269013644914202486L,
         1510809387364439841L,
         2354947633918353474L,
         5684575793200443215L,
         -975796564331857493L,
         -6271236548333207722L
      };
      c = var18;
      Integer[] var19 = new Integer[9];
      d = var19;
      long[] var20 = new long[]{990424860751142643L, 2295692349510746928L, 8667958659420106160L};
      e = var20;
      Long[] var21 = new Long[3];
      f = var21;
      Object[] var22 = new Object[]{
         "c\u0019{Z\u001ach\u0016j\u0015gvz\fhV",
         long.class,
         "7sf^\u0019@9z!V\u001e[t{l\u0017%\u001boY>a1}\u001c`\fQ\n\u00198L\u0001t\u0007v.R\u0018R\u001bkiw%I\"Am~|r\u0011\u001a9d,q\u001a{\rF~X\u0000I7 $P\u0012Cn$0\u0002(v\u0016'<z4BhQ\u0003fGw\bPyW\bG#\\\u000f~E[5w\f\u0002?v/Z&t ",
         int.class,
         "Z-r\u000feKT$5\u0007bP\u0019%xFFg\u0002--;8TT\u0010>-\\os\"dQ:i~\u001fl,zC~;j[Y\\\u0003x5\u00128HD;*\u0000`Mm|8\u000e[h\u0007\u000b\t\u0014oQp+\u0005Q9Vf*\t\tHoe.4\u0003D\u0014tqj\rkKp\u001e/#ze\u000e.\u000b\tUT^z87h",
         "5l'\u0004\f\u001c5l0X\u0000\u0013/'0F\u0000\u0006(Vb\u001dXL",
         "T\fg6SZT\fpj_UNGpt_@I6\"/\u0007\u0001",
         boolean.class,
         "!P\u0017rvS!P\u0000.z\\;\u001b\u00000zI<jRj-\u000b",
         "\u000b\u000eK\u001c\u001cc\u000b\u000e\\@\u0010l\u0011E\\^\u0010y\u00164\b\u0006G",
         "H]k\u0016\btFT,\u001e\u000fo\u000bUa_\bQ\u0016S 2+Kcu\u0016\f0B\u0016V\r\u0015\u0005~pV#\u0010\u0013Y\u0015T<5PcNi\u0006\u0001')\u0016[\u0001\u0014\u0013,rn$\u0001\u0003~A@\u0010\u001f1)C\b\u000f8/]_\u000e\u0007\u0012\u0014M@j\u00031\u001b)`u\u0014.P+h]\u0016\bRZtN7\u00135,M\b7\u000e9",
         void.class,
         "(T\u0004;HM&]C3OVk\\\u000erda2tO:j\u0014\n\\oeMe*U{0o\u001asvN=Xs7\u0006]\"\u0014L'BB\u0000hg\u000bWL\u0011cm\u0007\u0006_<cm\u001duM<@q6P~\u0011`u\u0000FCnlk\u0014SA\u0017k\u0015wVB\u0000\u0017{1a`:FDqd\u001d\u001bmG\u0011\bo\u001b`",
         "`\u0012'=5*k\u001d6rT$`\u00162(",
         "\u0003sD xwCk\u0007%\u0005c\u0016;~pc]zg\u0005+iDa]V\u0016EWF-v\u0017:}~k\u0004#fB\u0001}\u007fx9eAqQ\u0018[ds.bwwzajg\u0010BeDK[\u000bhh`j\u0006#xX_\\Z+]{w}f\u0017TwqFu\u0000j@tK\u0006/fFjL\u000e\u0011?V\u000bZoI?8\u0002'_/bk],?sx7\u0005t\u0007;:kU\u0017",
         "c\u000fjZ\u001akiIw4Hp(\ndR_Q3\u0015dqBi6\u0011r4[a\"@e\fL|/p",
         "]HUNp>\u0002Q\u0010\u001c\u001f#\u000eRH\u0014s\u0011X\u0017\u0015O/F^VVBq(R\u0011J\u0017\u001f",
         "t[K\u000e+s|\u0007\u0012\u000eB\\\u0000@y$#e+[\u0015/\u007f7:xw1}W\u001d_L\u000e'6yxO\u000736\u001dx\u0012\u0015\u000bU5fxH=W\ruA\u001e?j\u0006\u0006BI\fc\n_g\u000f\u000et\u001dWu)\u001au\u001bh\u0019?\u0006k\u0004\u0007J\u000f0`x{O(\u0012H*\u0001y.\u0002e\u000e\u007fXL\u0002~$thu:b4\bDM-\u007f98\u0012Kz>$^O\u0018%5D",
         "i\u0010<\u0001W!)\u000f ]4#?\t,XX\u0011iLq\u0000\bFn\u0015!PZ+#\u0019+T4{m\u0019pBP!h\u001b6?",
         "kZ/c#vg\u001d36M};^15!Ok\u001ejbM\"h\u001aa2+\u007f;EjRv}&\u001c256b:@Q",
         "\u0012n\u001f\u0005\u0019+L;\u000e\u0015w#\u0001&\u000eY78\\V]\u001b5(M3\u0011\u0005+\u000fTc\u0019\"G;hF\u000b\u001c.\u0005cf,Y(xow\u000b\u0019L\n}5^\u001dI\u001dVW\u0002\"1$qI*\u00056\u001e\u0016j\u0005*M\u0007wQ\u0019XO\r\u0015J;\u000b('aV\u0004\u001a:xm`?\u001f\u0015%Ut\u0002&)-\u001ch\u0001dMx\u0015:\u0000\u0002\u0010+J1`^I~\u001dj\u0006\u0003\u001a!\u0016\n_\u001f\u0012 Fk\n\u001e\u001d:-"
      };
      g = var22;
      String[] var23 = new String[21];
      var23[1] = "java/lang/Long";
      var23[3] = "java/lang/Integer";
      var23[7] = "java/lang/Boolean";
      var23[11] = "java/lang/Void";
      h = var23;
      long var16 = b(14069, 1811208471600521368L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
