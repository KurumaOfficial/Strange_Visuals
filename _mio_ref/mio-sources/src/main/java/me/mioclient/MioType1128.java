package me.mioclient;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.crash.CrashException;

public final class MioType1128 implements MioContract1193 {
   private final Map m$$MbVReXuLNqVtxnniMuNyK2mXte8CZYPAigE5AbCOvusiSKoMkF6ijoEK62qXDQC8MRQPGXWaVm8XyyOcIgVgkwTMp4juVHxOQ = new HashMap();
   private final String m$$J2kXZJDIPHqVl04LPzHvzMrqyOYwRKaXf3jycm33aGhj0K1GyoKZUIJg0HnrYUNM0KW60XtzPby5lsy2q9TCARJPfygIOXV2W;

   public MioType1128(String var1) {
      this.m$$J2kXZJDIPHqVl04LPzHvzMrqyOYwRKaXf3jycm33aGhj0K1GyoKZUIJg0HnrYUNM0KW60XtzPby5lsy2q9TCARJPfygIOXV2W = var1;
   }

   @Override
   public String getName() {
      return this.m$$J2kXZJDIPHqVl04LPzHvzMrqyOYwRKaXf3jycm33aGhj0K1GyoKZUIJg0HnrYUNM0KW60XtzPby5lsy2q9TCARJPfygIOXV2W;
   }

   public Map m$$u6pcczs28HtZlKofrrYOJMxES7UZPnagNIQT6lhS5UihnJm98nbc4CBhK4GY0rXJhKbyx4dAHQZhpVk9y8GO6YdUNkPXc1Ckx(int var1) {
      return this.m$$MbVReXuLNqVtxnniMuNyK2mXte8CZYPAigE5AbCOvusiSKoMkF6ijoEK62qXDQC8MRQPGXWaVm8XyyOcIgVgkwTMp4juVHxOQ;
   }

   public record MioType1129(int a, String b) {
      private static int protectionSeed = -547733;
      private static final long[] recordAuxiliary_a;
      private static final Integer[] recordAuxiliary_b;
      private static final long[] c;
      private static final Long[] d;
      private static final Object[] e;
      private static final String[] f;

      public boolean m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(ItemStack var1) {
         ItemStack var2 = var1;
         Item var3 = var2.getItem();
         if (Item.getRawId(var3) == this.a) {
            int var5 = ((int)(b(22948, 3247113146448121919L) - (protectionSeed & 65535)) & 65535) << 16
               | (int)((protectionSeed >>> 16 & 65535) - b(22584, 4292161042796220833L)) & 65535;
            ItemStack var4 = var1;
            if (Objects.equals(
               MioType0327.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4, var5), this.b
            )) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }

      private static long b(int var0, long var1) {
         int var3 = (var0 ^ (int)var1 ^ 18841) & 32767;
         if (d[var3] == null) {
            d[var3] = c[var3] ^ var1;
         }

         return d[var3];
      }

      private static void recordAuxiliaryMethod_a() {
         e[0] = "\u000bW\u0015&rs\u0005^R.uhH_\u001foYq6_K\u001f-^/\u0007t\u0006_tVhn\u000fZI\nuU\u000fXj1\\V\u0003OT\njW?~J s\b\u0005}~!k|\u0005jD\u0010vj\u001a_E\u001fHq\u0007Hr>v\n|#-<aU\njE_d^>rK,Y_suq6\u0007U.^t\u0003tS,Q";
         e[1] = "[\u0018k}\u0013M[\u0018|!\u001fBAS|?\u001fWF\".dG\u001d";
         e[2] = int.class;
         f[2] = "java/lang/Integer";
         e[3] = "DeZh\u0010\u007fOjK'mg\\mBn";
         e[4] = "P+oX:\fP+x\u00046\u0003J`x\u001a6\u0016M\u0011*AnW";
         e[5] = "\u000b?:RCT\u00056}ZDOH70\u001box\u0011\u001fqSa\r)7Q\fF|\t>EYd\u0003P\u001dpTSj\u0014mcK\u001fU\u0004)|ic~(<rxht$maUht>\u001esUKh\u0015;@xkl#-}\u0007gr78\u007f~`\fT=|i\u001cb\u0012\n^SM]R\u000f#rf^2cQrk";
         e[6] = long.class;
         f[6] = "java/lang/Long";
         e[7] = "(\u0007S\u0016Fd#\bBY'j(\u0003F\u0003";
         e[8] = "),N\u0019U_;jJpL\u001dgm\u001c!Cw\rm\u0010A\u0013j)o\u0012+\u0012v\u0007j31F\\q*>3P^+l\u000f\u0000Y~-M\t\tg\u000b2.04{\f$B$\tDwz{\tHtz7x5JWL%kD\fjQ3m\u0013+\u0014q\u001au.\u0017T\u0001pn\u001a\u0015\u0010T1k\u0010\rq\f/Pu\t\u0012K'q\u001e\u0015EHK(O\u001d\u0016\nz-N\u0019V1qu\u001c@H\t -\u001a\u0015)";
         e[9] = "iYE\u0017I(u\u000eF{O.l\u0002X\u0017}|!Z\u000e{\u0011snY\u0003\u0012\u001b>(X?";
         e[10] = "\u0016EI\u001a#5]]G\u001dA\u001ciOd5 %BT\b>|wSwj ~\u0017tPQ\u001f$v\u0010wR\u00160vtw\u000f\u0004\b\u0015\\ieY>\u0017dz\\\u000f<*o\t_X\u000f#cPz\u001e\r4tXh8\u00195rg\u0004.\u0005+m\bW\u001e3 \u0011tR9\u0011\bC\u000ed?\u0001%gpE]\u0001>M{ud}7]TW\u001d9$\u0015\b5^{#\u0012\f\u0004[z'R7";
         e[11] = "'J{~N)-\u0007=\u007fr%q\u0006e\"\u001e\u0017#J5}r{,\u0004>y\u001bqaB?EHzqE>tM{u\u0005\u0005";
      }

      static {
         long[] var18 = new long[]{7330857013290914613L, 3114983839451769664L, 7456649890644021570L, 3324453596473614622L, 1418546501881936705L};
         recordAuxiliary_a = var18;
         Integer[] var19 = new Integer[5];
         recordAuxiliary_b = var19;
         long[] var20 = new long[]{4292161042796228922L, 7201778932081175357L, 3247113146448206710L};
         c = var20;
         Long[] var21 = new Long[3];
         d = var21;
         Object[] var22 = new Object[]{
            "\u000bW\u0015&rs\u0005^R.uhH_\u001foYq6_K\u001f-^/\u0007t\u0006_tVhn\u000fZI\nuU\u000fXj1\\V\u0003OT\njW?~J s\b\u0005}~!k|\u0005jD\u0010vj\u001a_E\u001fHq\u0007Hr>v\n|#-<aU\njE_d^>rK,Y_suq6\u0007U.^t\u0003tS,Q",
            "[\u0018k}\u0013M[\u0018|!\u001fBAS|?\u001fWF\".dG\u001d",
            int.class,
            "DeZh\u0010\u007fOjK'mg\\mBn",
            "P+oX:\fP+x\u00046\u0003J`x\u001a6\u0016M\u0011*AnW",
            "\u000b?:RCT\u00056}ZDOH70\u001box\u0011\u001fqSa\r)7Q\fF|\t>EYd\u0003P\u001dpTSj\u0014mcK\u001fU\u0004)|ic~(<rxht$maUht>\u001esUKh\u0015;@xkl#-}\u0007gr78\u007f~`\fT=|i\u001cb\u0012\n^SM]R\u000f#rf^2cQrk",
            long.class,
            "(\u0007S\u0016Fd#\bBY'j(\u0003F\u0003",
            "),N\u0019U_;jJpL\u001dgm\u001c!Cw\rm\u0010A\u0013j)o\u0012+\u0012v\u0007j31F\\q*>3P^+l\u000f\u0000Y~-M\t\tg\u000b2.04{\f$B$\tDwz{\tHtz7x5JWL%kD\fjQ3m\u0013+\u0014q\u001au.\u0017T\u0001pn\u001a\u0015\u0010T1k\u0010\rq\f/Pu\t\u0012K'q\u001e\u0015EHK(O\u001d\u0016\nz-N\u0019V1qu\u001c@H\t -\u001a\u0015)",
            "iYE\u0017I(u\u000eF{O.l\u0002X\u0017}|!Z\u000e{\u0011snY\u0003\u0012\u001b>(X?",
            "\u0016EI\u001a#5]]G\u001dA\u001ciOd5 %BT\b>|wSwj ~\u0017tPQ\u001f$v\u0010wR\u00160vtw\u000f\u0004\b\u0015\\ieY>\u0017dz\\\u000f<*o\t_X\u000f#cPz\u001e\r4tXh8\u00195rg\u0004.\u0005+m\bW\u001e3 \u0011tR9\u0011\bC\u000ed?\u0001%gpE]\u0001>M{ud}7]TW\u001d9$\u0015\b5^{#\u0012\f\u0004[z'R7",
            "'J{~N)-\u0007=\u007fr%q\u0006e\"\u001e\u0017#J5}r{,\u0004>y\u001bqaB?EHzqE>tM{u\u0005\u0005"
         };
         e = var22;
         String[] var23 = new String[12];
         var23[2] = "java/lang/Integer";
         var23[6] = "java/lang/Long";
         f = var23;
         long var16 = b(14328, 2990018623428492896L);
         protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
      }
   }
}
