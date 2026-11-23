package me.mioclient;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.village.TradeOffer;

public record MioType0922(Item a, Item b) {
   private static int protectionSeed = -933040;
   private static final long[] recordAuxiliary_a;
   private static final Integer[] recordAuxiliary_b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   public static MioType0922 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(TradeOffer var0) {
      TradeOffer var3 = var0;
      ItemStack var4 = var3.getDisplayedFirstBuyItem();
      Item var1 = var4.getItem();
      TradeOffer var5 = var0;
      ItemStack var6 = var5.getSellItem();
      Item var2 = var6.getItem();
      return new MioType0922(var1, var2);
   }

   public static MioType0922 m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType0491 var0, int var1) {
      int var3 = (int)(b(20806, 3292083755048947800L) ^ protectionSeed << 8 ^ var1 >>> 8);
      MioType0491 var2 = var0;
      ItemStack var4 = var2.m$$qaCcVAtiN8N9h3MyMRdC2tdIJpOw2M3yuLb3WTG1tMQ3pLUEhQO07xQHZ7gpEa8krxtwbVr6ZW84RxFLH6AeR0uVQOzfc35da(var3);
      Item var10002 = var4.getItem();
      int var6 = (-1312967996 + (~var1 & protectionSeed) ^ var1 >>> 3) - (protectionSeed << 2);
      MioType0491 var5 = var0;
      ItemStack var7 = var5.m$$BmQ3PFrzXXJnzPBwIht3KHVgN3QuB53qN6x2VDmW3vsl5tj74jC2WcCI2g38hsuGOBRbpr5qdnpS3w0ZJ14WYbPQ5UunB85qx(var6);
      return new MioType0922(var10002, var7.getItem());
   }

   public Item m$$wuzJdtay7xHfnpgEly6NbNpPf2vMWkHcwNhBGjEZXW2X9uGFcroT6AjjzWYiFb3EbOJfxR9S2qE0HNEpWxZBCaEWYfN9jdrlS(int var1) {
      return this.a;
   }

   public Item m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh(int var1) {
      return this.b;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 286) & 32767;
      if (d[var3] == null) {
         d[var3] = c[var3] ^ var1;
      }

      return d[var3];
   }

   private static void recordAuxiliaryMethod_a() {
      e[0] = "Y;\u0000d@ZW2GlGA\u001a3\n-lvC\u001bKeb\u0003{3k:Er[:\u007fog\r\u0002\u0019JbPdFiY}\u001c[V-F_`pz8HNkzvi[ckzl\u001aIcHfG?zNhbq)G1d|e<EHc\u0002\u00069F_\u001fl@\u000edeNS\u0000\u000b\u0019DeP`gkDh";
      e[1] = long.class;
      f[1] = "java/lang/Long";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = "}j\u001f\u000f\u0016\u001a}j\bS\u001a\u0015g!\bM\u001a\u0000`PZ\u0018JG";
      e[4] = "\u0012hbOOr\u0012hu\u0013C}\b#u\rCh\u000fR'V\u001b\"";
      e[5] = "<:K\u000eRP<:\\R^_&q\\L^J!\u0000\u000e\u0017\u0006\u000b";
      e[6] = "CW\u0012\u001c\r M^U\u0014\n;\u0000_\u0018U##[YNI\u0015:Ddl\u0010\u001d\u001clz\u007f\u0019':|Vf\u0014\u0016\u0001a[\nI\u001e\u0006m`D\bS\nCSk@\u00028lFL@=\u0016[HD\u0019)\u001cmWD\u001c\f\u0002dx\r9\u000f,MQv\u001cR;Oqy\u000736ed\u007f\u001b\u00035|\u0005M\u0000\u0011%\u001b[o\u0006\u0006";
      e[7] = "i?\u001dKvXb0\f\u0004\u0017Vi;\b^";
      e[8] = "s\"\u00142Px;8E:m'$=\u0019<\u0001\u0015y{Dcmy\"}\u001c*\u0001+6qG[";
      e[9] = "T;SQ%8\u0011b\u0004\u000e_\"DtD\u0000\u0014,6\u0011A\b\u0019w.i]R\u001a6-\u0002Q\"e;\u0004\u0019\u007f\u0011\u00188R\u001d\u0006\u0018\"\u0003\u0002cb5\u0010~\u0014\u001ddR'\u00035\u0015]0\u0018\u007fW(d)\rx\u0007 p\u0000o$\u0012(A\u00165\u0019\u0012fo6o{2(s-\u001fy!5gQ\"\u00191\u001fO\u00074|U4Tie}\u0010$PS?!\f9=R4{\r)Q\u0000 wVX";
      e[10] = "`,\u0017t\u0010,%u@+j6pc3)3h\u0004\u0001\u0003>:\u0003\u001e)\u000b\u0014 ,\u001d/\u0005w)\u0013\u0002 ?w3.\u0016rB5,m,u'\u0000\u000f\fg1\u0002(W/>pE.!i\u0003$2\rP<g\u007f\u00197\u0017\u001c\u001b\u0005#&\u0012)a6\u0015*\u0012\bg0A\u001e(j`\u0010(&2\na\u0012\u0004* ca6\tLPi$3\u0014v\n58.yw\u0001o9>\u0015%\u0015cbO";
      e[11] = "_\u0012$f|K\\Ta\fLd@\u007fOmuO[\u0013D1'^xqZ3Gy_Jei&\u001dxIl}&yx\u0014~EEQf~#sGiuGuqzb\u0006D\"Bsn_ad@dyWsBTe\u007fh\u001fTH{`\u0007Ld~p\u001c{IC\\XN\u0001\u007fELuj\u007f^'Ln@tn\u001evw\u001fTT~6aD8\u0014$tbM\u0002Nxh\u007f ";
      e[12] = "\u001dkH\u001a+\u0001O\u007fDAZ\bK|\u0014\u00186:\u00191LNZVDz\u0004\u0003`\u0001\\~\u0011\u007f";
      e[13] = "V!A\u000b\nh\u001e;\u0010\u000377\u0001>L\u0005[\u0005Us\u0016]\rRW)\u0010\u0007F>\u0005=\u001c\\7";
   }

   static {
      long[] var18 = new long[]{-5573287669532962481L, -5627786444650791427L, -9098318000596932713L, -8436146613449369527L};
      recordAuxiliary_a = var18;
      Integer[] var19 = new Integer[4];
      recordAuxiliary_b = var19;
      long[] var20 = new long[]{-3292083756196830885L, 241778586071503018L};
      c = var20;
      Long[] var21 = new Long[2];
      d = var21;
      Object[] var22 = new Object[]{
         "Y;\u0000d@ZW2GlGA\u001a3\n-lvC\u001bKeb\u0003{3k:Er[:\u007fog\r\u0002\u0019JbPdFiY}\u001c[V-F_`pz8HNkzvi[ckzl\u001aIcHfG?zNhbq)G1d|e<EHc\u0002\u00069F_\u001fl@\u000edeNS\u0000\u000b\u0019DeP`gkDh",
         long.class,
         int.class,
         "}j\u001f\u000f\u0016\u001a}j\bS\u001a\u0015g!\bM\u001a\u0000`PZ\u0018JG",
         "\u0012hbOOr\u0012hu\u0013C}\b#u\rCh\u000fR'V\u001b\"",
         "<:K\u000eRP<:\\R^_&q\\L^J!\u0000\u000e\u0017\u0006\u000b",
         "CW\u0012\u001c\r M^U\u0014\n;\u0000_\u0018U##[YNI\u0015:Ddl\u0010\u001d\u001clz\u007f\u0019':|Vf\u0014\u0016\u0001a[\nI\u001e\u0006m`D\bS\nCSk@\u00028lFL@=\u0016[HD\u0019)\u001cmWD\u001c\f\u0002dx\r9\u000f,MQv\u001cR;Oqy\u000736ed\u007f\u001b\u00035|\u0005M\u0000\u0011%\u001b[o\u0006\u0006",
         "i?\u001dKvXb0\f\u0004\u0017Vi;\b^",
         "s\"\u00142Px;8E:m'$=\u0019<\u0001\u0015y{Dcmy\"}\u001c*\u0001+6qG[",
         "T;SQ%8\u0011b\u0004\u000e_\"DtD\u0000\u0014,6\u0011A\b\u0019w.i]R\u001a6-\u0002Q\"e;\u0004\u0019\u007f\u0011\u00188R\u001d\u0006\u0018\"\u0003\u0002cb5\u0010~\u0014\u001ddR'\u00035\u0015]0\u0018\u007fW(d)\rx\u0007 p\u0000o$\u0012(A\u00165\u0019\u0012fo6o{2(s-\u001fy!5gQ\"\u00191\u001fO\u00074|U4Tie}\u0010$PS?!\f9=R4{\r)Q\u0000 wVX",
         "`,\u0017t\u0010,%u@+j6pc3)3h\u0004\u0001\u0003>:\u0003\u001e)\u000b\u0014 ,\u001d/\u0005w)\u0013\u0002 ?w3.\u0016rB5,m,u'\u0000\u000f\fg1\u0002(W/>pE.!i\u0003$2\rP<g\u007f\u00197\u0017\u001c\u001b\u0005#&\u0012)a6\u0015*\u0012\bg0A\u001e(j`\u0010(&2\na\u0012\u0004* ca6\tLPi$3\u0014v\n58.yw\u0001o9>\u0015%\u0015cbO",
         "_\u0012$f|K\\Ta\fLd@\u007fOmuO[\u0013D1'^xqZ3Gy_Jei&\u001dxIl}&yx\u0014~EEQf~#sGiuGuqzb\u0006D\"Bsn_ad@dyWsBTe\u007fh\u001fTH{`\u0007Ld~p\u001c{IC\\XN\u0001\u007fELuj\u007f^'Ln@tn\u001evw\u001fTT~6aD8\u0014$tbM\u0002Nxh\u007f ",
         "\u001dkH\u001a+\u0001O\u007fDAZ\bK|\u0014\u00186:\u00191LNZVDz\u0004\u0003`\u0001\\~\u0011\u007f",
         "V!A\u000b\nh\u001e;\u0010\u000377\u0001>L\u0005[\u0005Us\u0016]\rRW)\u0010\u0007F>\u0005=\u001c\\7"
      };
      e = var22;
      String[] var23 = new String[14];
      var23[1] = "java/lang/Long";
      var23[2] = "java/lang/Integer";
      f = var23;
      long var16 = b(14042, 4502094773696116677L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
