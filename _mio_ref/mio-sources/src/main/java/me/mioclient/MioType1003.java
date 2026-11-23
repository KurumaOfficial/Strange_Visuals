package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.http.HttpRequest;
import java.util.function.BiConsumer;
import java.util.function.Function;

public record MioType1003(String a) implements MioContract1666 {
   public static final MioType0288 m$$INrlSwSKCnYmyvqVxNJZYowIPIYbEbMYdDPwUuXMwyQd34eKDNNafEzwJdIXVLmPrws3UwypXxg6UaQdxC7zXeXsoUl0ioBg7;
   private static int protectionSeed = 846333;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] h;
   private static final Long[] i;
   private static final Object[] l;
   private static final String[] m;

   @Override
   public void m$$e7Qs5d79XSoKfloe5TKVERiFm5QXhmKk8VRQOfyIDq6cA7bvR6etzY3GA1KluVBK5XkTwa9aXthYvdRQGby9mjJE5PJG7mFlc(String var1) {
      JsonObject var2 = new JsonObject();
      String var10001 = recoveredText$0();
      String var5 = var1;
      String var4 = var10001;
      JsonObject var3 = var2;
      var3.addProperty(var4, var5);
      JsonObject var8 = var2;
      String var7 = this.a;
      MioType1003 var6 = this;
      HttpRequest var10 = var6.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var7, var8);
      MioType1003 var9 = this;
      var9.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var10);
   }

   @Override
   public MioType0906.MioEnum0907 m$$yCiMt1QoknjPnUgcoKxW3V1A9supFiVeNxIZmTa6e5ZhXIxispQBaB54DXKqODtdROIMeSLfW8QbK0i9gNvDLPUO0zycjuplM() {
      return MioType0906.MioEnum0907.DISCORD;
   }

   public String m$$CEjmq7JCEkdVouDeSs2RV7f7bBDDnGGcezX5Yyt4fAxxcvvBYvHUMZgjwsEMgQ8O2Er5sbYAKZgbmzYgp3M8WWu5oSIRvhxdv(int var1) {
      return this.a;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 24660) & 32767;
      if (i[var3] == null) {
         i[var3] = h[var3] ^ var1;
      }

      return i[var3];
   }

   private static void b() {
      l[0] = "IM\u0005\u007f|aGDBw{z\nE\u000f6TDWYf\u007ffFqLbBrZ~l{$,aF\u0019Ofwg\u0014|L@EC\u0017GhHCGw`Nt]Go@f@CGL^\u0013Y!?ay\u001ebvjb~JHGk\u0014EnX_i\u0011^JTA^\u0013RnWeT\u001cXd[%Mq\\h|{";
      l[1] = ";1u\u0010\\r%9o_\u0014r?3w\u0018\u001di\u007f\u0012j2\u001di\"%n\u0014\u0000";
      l[2] = "\u0004\u0007Z;ME\u001a\u000f@t\u0005E\u0000\u0005X3\f^@ Y4\u0000D\u0007\tB";
      l[3] = "$k/d\u000f\u0006*bhl\b\u001dgc%-#*>Kde-_\u0006cD:\n.&jPo(Q\u007fIeb\u001f8;9v}S\u0007+}i_/,\u0007hgN$&\u000b9tc$&\u0011Jfc\u0007::oUN'>\fyh1+ \u0018ljH,^{ii_P0=^Ke\u0001\u000f}[6D*\f\u001d7DD'";
      l[4] = long.class;
      m[4] = "java/lang/Long";
      l[5] = int.class;
      m[5] = "java/lang/Integer";
      l[6] = "\u001a\u001d\n@z\u0018\u0014\u0014MH}\u0003Y\u0015\u0000\td5\u0018\t\u0016O}\u00106\u0014qyF\u0019\u001a\rr\u0018A\u00102\u001a\\\u0019y\u001926tc}\u0018NKFj~\u001b\u0016\u000eUH'\u0000:@|\u0015v<\u001e7\\o&\u001f\u000f-f\u001dr N<\u0011B'3@2r\u0015r932hWV\u0007/>n]e%\u00120M\u0014u\u0015D/Lz'";
      l[7] = "\u001au\u0015\u0013-D\u0015`M\u001aw^\u0000:+\u0006wZ\"q\u0012\u0007fY\u0004";
      l[8] = void.class;
      m[8] = "java/lang/Void";
      l[9] = "is[?)jb|JpTrq{C9";
      l[10] = "=R\u001et\u007fi1Z\u001f?6a-R\u001dtRu1S66}k;S\u0007";
      l[11] = ">'\\__\u00152/]\u0014\u0016\u001d.'__r\t2&~\u0013R\u001f><";
      l[12] = "\u0007(NVzp\t!\t^}kD D\u001fI|2\u0019*b[{\u0002'\u0016n`.\u0004|\u0004Av(\u0000,\u0010k}&\u001c(\bbf,\fu\fN\\w\u001c5UND\\#\u0007%hxk.\u0006U\u000fqh:{\u0019TA[\u0000!XI\"-\u0004}4OIs2 #\u0003%x\u0013|\u0012pJq[\u007f\u000b\raE>\u00078YX";
      l[13] = "~^\"D/\u001auQ3\u000bN\u0014~Z7Q";
      l[14] = "\u000f\u0015\u00021\u0000e[\u0001\u0002$1{]\r94jhJ\u0010\u0016 1*H\u0003\u0001*Qt^\u0018@O";
      l[15] = "\r\"\u000f;\u00162M(\u0000sk4\u001d?<a 3tN/^\u000b\fRN\f\u007f\u0010\u0016\u000fOUE\b4PI\u0015b,#\bM<M[\u001fqm8e\b;pC>cT8|W\tJ$l|)^m\r\u0018Ub\u0003z\u000e\u001f~T]1\u0000\u000fUt\u00148W\u0001Xh!9:\u0010}L7F4!n.<EQ\u0016lrU\u0001U)Cb\u0000a\u000b?X#e>\u000f#O\"\u0014j\u001b#Z\u0013X8\u0002+Q\"\u001e0\t#1";
      l[16] = ">1w\u0010FUj*)\u00044Bl7MSL_p.-\rZD1Kr\tFS0:&\u001dFF\u0001";
      l[17] = "f:\u0016\r+_&0\u0019EVYv'\f\n\u000f|fOGW0Q+:\u0005Z\u000fS\u0006q\u001eh\u0011M6I:t)\u007f\u0011S>v9a+;$v\u0010|\u0016s\u001e\u000e\u0007xbQCn'f;w1e?\u0006\u000br9lg~\u00060LSn]?w@I,Y`10S\u0011V\u0006zMQ\u001f`\u00072\u001eL;\u0000\u0016D\u00077k\u00053q\u001c\u0006-\r8y|\n.\u0002`0\u0017^/W5\u000b";
      l[18] = "tb\u0018\u0015YVurA\u007fG\u00014_d.I\u007f%ex\u0019CM{jD\u001e_cIZA3Xqv?I\u0002\u0018aSZX3DUq{[6iB]z\u001f\u001e^PJ;YF]FJ2{\u001agfIA\u001c$^\u0012eb{\u0015OjCr}/{w}EO\u001cpV]d}\u0003yCfx\u001b@dgyF$F\u0012Vzb\u0018\u001a_F#\u0003\u001d\u001fL\u0013b<K\u0010XJ\u0018oECHVcnU\u001a\"";
      l[19] = "\u001al\u000bTU\u001eNwU@'\u000fIziS@\u001eHlMX'X]d@LG\u0006K\u007f\u0001)\u0019\u001eWgTIG\bL&1\u0014_X\u001f-Z@^\rJ\u0016";
      l[20] = "9fgh1T2!5:\u000eyGg\\[o@l|0P3\u0012}_RN1rZxiqk\u0013>_jx\u007f\u0013Z_7jGprA]7qrJRdasOA!g6@FMxBpBQZpPVVP\\O<@JNC op|E?\\jW^mm&\\QN@IX}3N[cSM\n5\u0011hn}w1\u001bn#\r1k\u00162anu2G<\u001f";
      l[21] = "H#B:}\u0014\u0016+X'\u0017\u001aT\u007fl\u0006u\u001a\u0001le\u0000Z\u001c\u0014\r@6[\u0012#(\u001d\u0011I@\u0016lM\u0001[3\u001e\u001ch z\r(nv:kC\u0016\u001aW;|\u0001\u0006\u0019v5W\"=\u0001H)h\u00045\u0016H\u0012'8B\u001e]vl\u0015)\u001ad\u0019x\u0015\u001d!v$oD=cx\u0014jB\u001f\bf\u0011i\u001f\b?YK,\u001aEbY(hC\u0014l'uo\r\t6G+y\u0016HS";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "content";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "url";
   }

   static {
      String[] var27 = new String[]{"Zm\u00fc", "D!\u00e9\u00d2\u00fb\u00ce\u00c2", "\rG\u0016"};
      c = var27;
      String[] var28 = new String[3];
      d = var28;
      long[] var29 = new long[]{4141129331423443438L, -578145381645979344L, -1091258987056484606L, -2309597793214193917L, -5202701959112506586L};
      e = var29;
      Integer[] var30 = new Integer[5];
      f = var30;
      long[] var31 = new long[]{8050878921808877663L, 1628674451035905383L, 5191092275508725647L};
      h = var31;
      Long[] var32 = new Long[3];
      i = var32;
      Object[] var33 = new Object[]{
         "IM\u0005\u007f|aGDBw{z\nE\u000f6TDWYf\u007ffFqLbBrZ~l{$,aF\u0019Ofwg\u0014|L@EC\u0017GhHCGw`Nt]Go@f@CGL^\u0013Y!?ay\u001ebvjb~JHGk\u0014EnX_i\u0011^JTA^\u0013RnWeT\u001cXd[%Mq\\h|{",
         ";1u\u0010\\r%9o_\u0014r?3w\u0018\u001di\u007f\u0012j2\u001di\"%n\u0014\u0000",
         "\u0004\u0007Z;ME\u001a\u000f@t\u0005E\u0000\u0005X3\f^@ Y4\u0000D\u0007\tB",
         "$k/d\u000f\u0006*bhl\b\u001dgc%-#*>Kde-_\u0006cD:\n.&jPo(Q\u007fIeb\u001f8;9v}S\u0007+}i_/,\u0007hgN$&\u000b9tc$&\u0011Jfc\u0007::oUN'>\fyh1+ \u0018ljH,^{ii_P0=^Ke\u0001\u000f}[6D*\f\u001d7DD'",
         long.class,
         int.class,
         "\u001a\u001d\n@z\u0018\u0014\u0014MH}\u0003Y\u0015\u0000\td5\u0018\t\u0016O}\u00106\u0014qyF\u0019\u001a\rr\u0018A\u00102\u001a\\\u0019y\u001926tc}\u0018NKFj~\u001b\u0016\u000eUH'\u0000:@|\u0015v<\u001e7\\o&\u001f\u000f-f\u001dr N<\u0011B'3@2r\u0015r932hWV\u0007/>n]e%\u00120M\u0014u\u0015D/Lz'",
         "\u001au\u0015\u0013-D\u0015`M\u001aw^\u0000:+\u0006wZ\"q\u0012\u0007fY\u0004",
         void.class,
         "is[?)jb|JpTrq{C9",
         "=R\u001et\u007fi1Z\u001f?6a-R\u001dtRu1S66}k;S\u0007",
         ">'\\__\u00152/]\u0014\u0016\u001d.'__r\t2&~\u0013R\u001f><",
         "\u0007(NVzp\t!\t^}kD D\u001fI|2\u0019*b[{\u0002'\u0016n`.\u0004|\u0004Av(\u0000,\u0010k}&\u001c(\bbf,\fu\fN\\w\u001c5UND\\#\u0007%hxk.\u0006U\u000fqh:{\u0019TA[\u0000!XI\"-\u0004}4OIs2 #\u0003%x\u0013|\u0012pJq[\u007f\u000b\raE>\u00078YX",
         "~^\"D/\u001auQ3\u000bN\u0014~Z7Q",
         "\u000f\u0015\u00021\u0000e[\u0001\u0002$1{]\r94jhJ\u0010\u0016 1*H\u0003\u0001*Qt^\u0018@O",
         "\r\"\u000f;\u00162M(\u0000sk4\u001d?<a 3tN/^\u000b\fRN\f\u007f\u0010\u0016\u000fOUE\b4PI\u0015b,#\bM<M[\u001fqm8e\b;pC>cT8|W\tJ$l|)^m\r\u0018Ub\u0003z\u000e\u001f~T]1\u0000\u000fUt\u00148W\u0001Xh!9:\u0010}L7F4!n.<EQ\u0016lrU\u0001U)Cb\u0000a\u000b?X#e>\u000f#O\"\u0014j\u001b#Z\u0013X8\u0002+Q\"\u001e0\t#1",
         ">1w\u0010FUj*)\u00044Bl7MSL_p.-\rZD1Kr\tFS0:&\u001dFF\u0001",
         "f:\u0016\r+_&0\u0019EVYv'\f\n\u000f|fOGW0Q+:\u0005Z\u000fS\u0006q\u001eh\u0011M6I:t)\u007f\u0011S>v9a+;$v\u0010|\u0016s\u001e\u000e\u0007xbQCn'f;w1e?\u0006\u000br9lg~\u00060LSn]?w@I,Y`10S\u0011V\u0006zMQ\u001f`\u00072\u001eL;\u0000\u0016D\u00077k\u00053q\u001c\u0006-\r8y|\n.\u0002`0\u0017^/W5\u000b",
         "tb\u0018\u0015YVurA\u007fG\u00014_d.I\u007f%ex\u0019CM{jD\u001e_cIZA3Xqv?I\u0002\u0018aSZX3DUq{[6iB]z\u001f\u001e^PJ;YF]FJ2{\u001agfIA\u001c$^\u0012eb{\u0015OjCr}/{w}EO\u001cpV]d}\u0003yCfx\u001b@dgyF$F\u0012Vzb\u0018\u001a_F#\u0003\u001d\u001fL\u0013b<K\u0010XJ\u0018oECHVcnU\u001a\"",
         "\u001al\u000bTU\u001eNwU@'\u000fIziS@\u001eHlMX'X]d@LG\u0006K\u007f\u0001)\u0019\u001eWgTIG\bL&1\u0014_X\u001f-Z@^\rJ\u0016",
         "9fgh1T2!5:\u000eyGg\\[o@l|0P3\u0012}_RN1rZxiqk\u0013>_jx\u007f\u0013Z_7jGprA]7qrJRdasOA!g6@FMxBpBQZpPVVP\\O<@JNC op|E?\\jW^mm&\\QN@IX}3N[cSM\n5\u0011hn}w1\u001bn#\r1k\u00162anu2G<\u001f",
         "H#B:}\u0014\u0016+X'\u0017\u001aT\u007fl\u0006u\u001a\u0001le\u0000Z\u001c\u0014\r@6[\u0012#(\u001d\u0011I@\u0016lM\u0001[3\u001e\u001ch z\r(nv:kC\u0016\u001aW;|\u0001\u0006\u0019v5W\"=\u0001H)h\u00045\u0016H\u0012'8B\u001e]vl\u0015)\u001ad\u0019x\u0015\u001d!v$oD=cx\u0014jB\u001f\bf\u0011i\u001f\b?YK,\u001aEbY(hC\u0014l'uo\r\t6G+y\u0016HS"
      };
      l = var33;
      String[] var34 = new String[22];
      var34[4] = "java/lang/Long";
      var34[5] = "java/lang/Integer";
      var34[8] = "java/lang/Void";
      m = var34;
      long var23 = b(3856, 3486098206270517060L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var23);
      BiConsumer<MioType1003, JsonObject> var10000 = (var0, var1) -> {
         String var10001 = recoveredText$1();
         int var3 = ((int)(b(18918, 1628674451035793843L) - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
            | (int)(b(8245, 5191092275508723811L) - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535;
         MioType1003 var2 = var0;
         String var6 = var2.m$$CEjmq7JCEkdVouDeSs2RV7f7bBDDnGGcezX5Yyt4fAxxcvvBYvHUMZgjwsEMgQ8O2Er5sbYAKZgbmzYgp3M8WWu5oSIRvhxdv(var3);
         String var5 = var10001;
         JsonObject var4 = var1;
         var4.addProperty(var5, var6);
      };
      Function<JsonObject, MioType1003> lambdaLocal26 = var0 -> {
         String var2 = recoveredText$1();
         JsonObject var1 = var0;
         JsonElement var3 = var1.get(var2);
         return new MioType1003(var3.getAsString());
      };
      BiConsumer<MioType1003, JsonObject> lambdaLocal25 = var10000;
      m$$INrlSwSKCnYmyvqVxNJZYowIPIYbEbMYdDPwUuXMwyQd34eKDNNafEzwJdIXVLmPrws3UwypXxg6UaQdxC7zXeXsoUl0ioBg7 = MioType0288.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         lambdaLocal25, lambdaLocal26
      );
   }
}
