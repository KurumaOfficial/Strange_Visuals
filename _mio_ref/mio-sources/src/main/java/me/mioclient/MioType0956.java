package me.mioclient;

import me.mioclient.portable.ClientBranding;
import net.minecraft.util.crash.CrashException;

public final class MioType0956 {
   private static String username = null;
   private static int m$$kkG31uJo2o2sIldInlnfMoMUHT8lKH8FwaQKlC8pH6KlzIJCBkMFs9TqusNfFif6ijWZ6vmvwnxiAmqnZqnHSNb4qysWRhaSG = -1;
   private static int m$$73LD5do3QLVgoKGJqSp9RvUUL5mFSJiFjOb4FBnsLz6xqMy8y7QrGxUIFATsf0MXiKrnvKQ49L65rgXc5A4GpfqZvkgm6iB6k = -1;
   private static int protectionSeed = 18686005;
   private static final long[] a;
   private static final Integer[] b;
   private static final Object[] c;
   private static final String[] d;

   public MioType0956() {
      if (username == null) {
         username = ClientBranding.USER_NAME;
      }
   }

   public String m$$53cGHMAzKxYRfpk7jEOsK1i6s3szQXeg3VqJjtL2h2mjQdSWqIEdVcUUDkao4wPFJM0XykoklpyOPQLkFMWKt0EKriK7QylYL(int var1) {
      return username;
   }

   public int m$$tvoZyXLqSszl5ZKFI4LaDbz5GR0JgZWF1J2lRlWWRuqI7hx7fyQdVaOFfu7rvhr05pYm4mKfa6TdQvXFC812R7gXNcU4DPIWH(int var1) {
      return m$$kkG31uJo2o2sIldInlnfMoMUHT8lKH8FwaQKlC8pH6KlzIJCBkMFs9TqusNfFif6ijWZ6vmvwnxiAmqnZqnHSNb4qysWRhaSG;
   }

   public boolean m$$y8VCi3rAvhm5pHJg5YcTEI9J9STtjnsEtGkClfgVF6m1nfPwSprnE3qdztwhUk3usZE5t04KqT7OxdXJV2xTNvE3prLttauhz(int var1) {
      return true;
   }

   public boolean m$$bYG2avhD1QwVq2dGHYUGvN9qRFj9SdUbQFYL0fzj2zdodJUzQVR0bOFinermadqoRFWi5wEw17FnDl4FX7YoPCqTVqC1y5JOy(int var1) {
      int var2 = ((-191761164 + (protectionSeed - var1) >>> 6 | -191761164 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var4 = Integer.reverseBytes(var2) ^ protectionSeed;
      MioType0956 var3 = this;
      return var3.m$$y8VCi3rAvhm5pHJg5YcTEI9J9STtjnsEtGkClfgVF6m1nfPwSprnE3qdztwhUk3usZE5t04KqT7OxdXJV2xTNvE3prLttauhz(var4)
         || m$$73LD5do3QLVgoKGJqSp9RvUUL5mFSJiFjOb4FBnsLz6xqMy8y7QrGxUIFATsf0MXiKrnvKQ49L65rgXc5A4GpfqZvkgm6iB6k
            == (424364935 + (~var1 & protectionSeed) ^ var1 >>> 3) - 74744020;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         448026674562878597L,
         8420204906442754289L,
         375833246867269541L,
         -95828207594099645L,
         6248488012355062736L,
         -3241668891328182431L,
         -3977360766683149869L,
         5559175764601921320L,
         3111384881291791839L,
         -4181125088164538946L
      };
      a = var0;
      Integer[] var1 = new Integer[10];
      b = var1;
      Object[] var2 = new Object[]{
         "7\b\u0018\u0004)39\u0001_\f.(t\u0000\u0012M\u0005\u001f-(S\u0005\u000bj\u0015\u0000sZ,\u001b5\tg\u000f\u000edl*R\u00029\r(ZA\u001du28\u001e^?\t\u0019\u0014\u000bP.\u0002\u0013\u0018ZC\u0003\u0002\u0013\u0002)Q\u0003!\u000f)\fb.\u0001\u000b\u001f\u001a_Q\r\u0015\u000b\u000f](\nkh\n^?v\u0005.=|\u0005':n8\u0001$\f9\u000eTs$\u0001",
         long.class,
         int.class,
         "+n:\u00193\u001c%g}\u00114\u0007hf0P\u0002!\u0016=yD,\u0002\u0013\u007fZ?/:3DECn\u0015'n\u007f\u000e\u001b2/r'\u0001\u00189qM]>\u0011\u0012\u001elP2n>ts|F5\u001c2s-\u0005*\u0002\ny^\u001d\u0010\u0003+dW\"\u0018)w:AF\u0018\u001d\u0004Lx$\u0015\u0019\fIl\u000e+:\u007fsl\u00126\u001f-;g7\u001d",
         boolean.class,
         "8@\u000eEP{3O\u001f\n7y&D\u001fA\f",
         "$A}U^\u001d$Aj\tR\u0012>\nj\u0017R\u00079{:J\u0003",
         "\u0007FR$N3\u0007FExB<\u001d\rEfB)\u001a|\u00158\u0013",
         "cCDIj0hLU\u0006\u0017({K\\O",
         "o3^c\"\u001bd<O,C\u0015o7Kv",
         "\u001ad]nZ\u000fIhEef\u0014J$T9\n&\u001ef\u000b`fLC<R<\u0019\rI)\u000f^",
         "\u0012.?\u0018omW48VVwC66N:E\u0017wj\u0019V/\u0012#f\u0015(|\u001e;m)",
         "fe>\u0016*w`19\u0018Xjp qK\u0006D=7z2&o91x;\u001a`a]k'\u0015NmN1 \u0004s>j{6$@?Gd\u00157Q\u00122eB>a\u0004s[\u0003\"i\u00117y\u0017*s#l]\u0018cr'^MF$7`Oy'gH,`P9\u00065,PF\u0005\u00154$vD\u0007$f!lr{b7.sxJ34,j\u0000@c>:~c\u0001c2$\f",
         "\u001brC\u001b\u0010P^hDU)JJjJMEx\u001e+\u0017\u0013)\u0013C\u007f\u001b\u0013VVYxU*",
         "cK,#2\u0018uZ;S\u0004`|d\u00112=Kg\b\u001anoZDj\u0004l\u000f}cQ;6n\u0019DR2\"n}D\u000f \u001a\rUZe},\u000fmI\\+.2f:_|\u001d;jcz:\u001f,}kh\u001c\u000b-{T\u0004\n\u00173d;W:!8\u0018GR\u001d\u0003\u0010J=d\u001b\u0013=nCEy\u0013&DHu@j=Dm\u0004>n<Md5zk$[|\u0004+h&B\u0004",
         ";AR+D\">_R94$mAD:O3JNU-O^:\u0007[?Lok\u0004Y&4d8MV8\u00055;OO@"
      };
      c = var2;
      String[] var3 = new String[16];
      var3[1] = "java/lang/Long";
      var3[2] = "java/lang/Integer";
      var3[4] = "java/lang/Boolean";
      d = var3;
   }
}
