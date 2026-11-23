package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType0379 implements ArgumentType, MioContract1416 {
   private final Module m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i;
   private static int protectionSeed = -1711139385;
   private static final String c = "Setting not found \u0001";
   private static final long[] d;
   private static final Integer[] e;
   private static final long[] f;
   private static final Long[] g;
   private static final Object[] h;
   private static final String[] i;

   public MioType0379(Module var1) {
      this.m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i = var1;
   }

   public String parse(StringReader var1, int var2) {
      try {

      StringReader var3 = var1;
      return var3.readString();
   
      } catch (Throwable $sourceException20) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException20);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      int var5 = 2029360860;
      Module var4 = this.m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i;
      List var6 = var4.getRegistry(var5);
      Stream var10000 = var6.stream();
      Predicate<MioType0042> lambdaLocal8 = var0 -> {
         int var2x = -751463738;
         MioType0042 var1x = var0;
         return !var1x.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var2x);
      };
      Stream var7 = var10000;
      var10000 = var7.filter(lambdaLocal8);
      Function<MioType0042, String> lambdaLocal10 = MioContract1450::getConfigName;
      Stream var9 = var10000;
      Stream var3 = var9.map(lambdaLocal10);
      SuggestionsBuilder var12 = var2;
      Stream var11 = var3;
      return CommandSource.suggestMatching(var11, var12);
   }

   public static MioType0042 getOption(CommandContext var0, Module var1, String var2, int var3) {
      try {

      Class<String> var8 = String.class;
      String var7 = var2;
      CommandContext<?> var6 = var0;
      String var4 = var6.getArgument(var7, var8);
      int var9 = (827423912 ^ var3 << 3) + 10093077 ^ var3;
      int var11 = Integer.reverse(var9) - protectionSeed;
      Module var10 = var1;
      List var12 = var10.getRegistry(var11);
      Stream var10000 = var12.stream();
      Predicate<MioType0042> lambdaLocal14 = var1x -> {
         MioType0042 var2x = var1x;
         String var10000x = var2x.getConfigName();
         String var4x = var4;
         String var3x = var10000x;
         return var3x.equalsIgnoreCase(var4x);
      };
      Stream var13 = var10000;
      Stream var15 = var13.filter(lambdaLocal14);
      Optional var5 = var15.findFirst();
      Optional var16 = var5;
      if (var16.isEmpty()) {
         DynamicCommandExceptionType var20 = new DynamicCommandExceptionType(
            var0x -> {
               Object var1x = var0x;
               String var2x = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var1x))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(c);
               return Text.literal(var2x);
            }
         );
         String var18 = var4;
         DynamicCommandExceptionType var17 = var20;
         throw var17.create(var18);
      } else {
         Optional var19 = var5;
         return (MioType0042)var19.get();
      }
   
      } catch (Throwable $sourceException21) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException21);
      }
}

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         1994749596803014232L,
         7579993715540491540L,
         4417324758962101471L,
         -3630259126001062067L,
         2497206396882580185L,
         -7657695537373623007L,
         -6618126772673718047L,
         7626649820228938579L,
         -3768430782550592243L,
         8475951222775575467L
      };
      d = var0;
      Integer[] var1 = new Integer[10];
      e = var1;
      long[] var2 = new long[]{2718327120967686284L, 4655198722884425926L, 7952836737452461522L};
      f = var2;
      Long[] var3 = new Long[3];
      g = var3;
      Object[] var4 = new Object[]{
         "\u0011\u0010-\u0011J5\u001f\u0019j\u0019M.R\u0018'X\u0013\r2/w&\u0010;9\u001f:\u000b\u0010cNGk\u0017o \u0016\u0005W2u5O0K;k*\u000e\u0012p2P3\u00058O\u001fJ\u0017&\u0005h\ty4D\u001d3\u000f\u001728\u00191-B\u000f\b!EHb13\u0016g\feh&&[9{\n5-::j\u00113M5\u001bR\"\u0011\u001ad5G",
         "\u001c> <IL\u001711s4T\u000468:",
         boolean.class,
         "11\bCc7?8OKd,r9\u0002\nK\boedhb:\u000elhk:;2\u0003_Fdk)mRb];\u00108D|n4i<m\u0018p\u001628BV>\f\u001f;D\\?n\u0017;^Jd3\u0014\u0019h|d-daWI@m?\u001f\u0011~?h-\u0007\u0011dI(d\u0015IoX+\u0004 Kmolk8\u001exR",
         int.class,
         "=Dyx\u0003+#Lc7a7$Q",
         "fd.[l7xl4\u001416~`9Wl\u0011xw=[/",
         "xpqc7\u0005fxk,\u007f\u0005|rskv\u001e<Aug}\u0019qpsg",
         ",Kf\u000eg'2C|A/'(Id\u0006&<hle\u0001*&/E~",
         "\u0014p\thE\u0017\u0014p\u001e4I\u0018\u000e;\u001e*I\r\tJOw\u001fL",
         "\u001c\u0003@\t@f\u0015\rC@\u0003k\r\u0005JFI`\u001a\u001e\u0003TXn\u0018\t^SDf\u0011B~RJn\u001a\u001fYNBg\f.XNAm\u001a\u001e",
         "I9-E[]W17\n\u0016GM;.V\u0007MM,ug\u001aES4>P\u0014JO=\u001dQ\u0001]Q=",
         "\u0002miU?l\fd.]8wAec\u001c\u0013@\u0018M\"T\u001d5 e\u0002\u000b:D\u0000l\u0016^\u0018;YO#S/R\u001d?0Lcm\r{/n\u001fF!n!\u007f\u0014L-?2R\u0014L7L R7P\u001ci\u0013\u007f\u0017T*\u007f.\u0000\u001bJ>j,y\u001c4]o/n`Z\u001bX\rT1e[]pu\u001af;1\u0002u\u0017",
         long.class,
         "y\u007f#lKarp2#*oy{6y",
         "S+nK?\tS+y\u00173\u0006I`y\t3\u0013N\u0011(PdQ",
         "!8!N\b@!86\u0012\u0004O;s6\f\u0004Z<\u0002`RP\u0019",
         "+KpQ<\u0011\"Es\u0018\u007f\u001c:Mz\u001e5\u0017-V3,%\f!Jz-4\u001f,Ao",
         "\u0014:\n)IB\n2\u0010f(G\n2\u0013&\u0006[",
         "\u001fjx?8%\u0016d{v{(\u000elrp1#\u0019w;r:$\b`me{\t\u0013hxp;.?j{e02\b",
         "%\u0005 \u0018Y8.\n1W48.\u0017%",
         "U7'uV\r\\9$<\u0015\u0000D1-:_\u000bS*d>C\u0001S(>2T\fEv\u000e\"U\u0003[1)\u0018T\u000f[9$?~\u001aU=:/R\rX\f3+^",
         "\b)f_['\u0001'e\u0016\u0018*\u0019/l\u0010R!\u000e4%\u0014N+\u000e6\u007f\u0018Y&\u0018hH\u001e[%\n(o\"O&\u001f's4N+\u000e6\u007f\u0018Y&",
         "[eZSErPjK\u001c\"pEaKW\u0019",
         "b`KOGkli\fG@p!hA\u0006jo`C\u000e`\u0018b:3URwo}o\u001fWyE>w\u000bATCi}\u0007\u0017ZO@f\u0006N\u001fQz4\u0010\u0015Kvlw\u000fzXli=RAd~:W1axqa54\u0013\u001fl;MWZXgd\u007f$\u0017{tzw\u0012c\u001beDMWu\u0019=EnQhj",
         "Q\u001b/\u0006v7\u0012\u0006/]\u0019%\u0006\u001e\u001e\u000fv+\u0010\u001e>\u0013\u0019q\u0002\u0004>[i7\u0017\f{b\"0T\u0003#\u000e~*V\u001dD",
         "=t^[[6/:YJe--HBO\u0019=V<]Z\u001c=nxVR\u0003L",
         "sS~\"<_!H+qA\u001c#]8-\u0006\fJPt0|_3D.1$bsS~\"<_!H+qA",
         "QG~\u0006B\u0004JG+\u000e+\u001aU]u\u0004G(\u0004\u001a)\\\u0013\u007f\u0001K.\u0001VBSP{R+\u0015_S/\u001aB\u0010\u0004D+c",
         "v\u0015`\u0012LYd[g\u0003rLp\u0018\u0019\u0017CS Y`\u0003\u0019Rxd",
         ">\"Qm&<#hE(Dt7i@9Df!hF:|5b#@T\u007fe8i\u0002$9p0,;m.7<n\u0006?5bo\u0013",
         "\u0006\u0004~hH\u0015UG5n&W\u0001\u0012iNZW\r\u001dj\u0015\u001fGW\u0019x(M\\\u0002J\u0005",
         "Pg\u00100t\u001f\fwVBa\bMSM$`\u0004^^C'ce\br\u0011 sXZiDs\u000e",
         "g\u001e]:W ;\u000e\u001bHHv*; u\u0014:>\u001e=\u0011F\u0004G*6\"w%\\\u0003\u0000(b*M\n\bsq8}\u000e\u0007\u000b\u0011\u001byY\"qd\u00017?9yf\u001e:  \"L\u001f=\u001d-\u0001m\bk\u0002\u001b\t\u0012k<+\u001c!v%J?\u0000qG8>0&\u0011m\u0001T/'\u0004S;m?\"\u0015s3G%gsD<|X\u00175Q49a^2@#wY\u001a9H<\u0006",
         "3T{/V\u000e&\bt8mZ2\u0016R)\u0002H:\u0007}/m\f5Qy.P^.\u0004*S\u0000\b1Qt(\u0003X\"\u0007\u001b:\\EbWb.\u0006D:j",
         "+(8\u0017Vj~nr\u001ak;<;#\u0004\u0006P/g:EV);=;\u001dk>8o B\u0000)#<.x",
         "q*\ntXv#1_'%&1=Xr^\n'&VlH\u0000!;\\\u0016\u001c!s\"L+N:&q1/_&11\tkT..@",
         "\u0002H,{td_B+;NSv_\u001c\u001a/j]Dp\u0011s8Lg\u0012\u000fqXk@)0+9\u000fg*9?9kgw+\u0007ZCy\u001dv1X{j$ 3ep\u0019'w\u0000l|@\u00021\u0002{kH\u0010\u0017\u0016zmw|\u0001\ndr\u0018/1<o\u000ed*\u0016\u001eG\\\u001e\u001c\u0010\u000ejx`=r\u000eqRk\rK\u007f:P[?&);O^Mp'gH\u001e=62o\r'",
         "7\u0019\rT`pk\u0003\u000fJ\u0007gp\u0019_\\b\u001c0\u0018Y\rb,o\u001dIO\u0007",
         "N`dg1BLiit\\\u0002Movm'\u0015 *rq&APlgycx\u001bx}me\b]mu(\\",
         "9U\u0019k'jfP\t)B4dJ\u000e>8Z8\u0012\u0012!\u007f4o\u001f\u000fiBf~EJ6r9{U\bS",
         "\u001eIh%\u0017kALxgr5CToS\u0013!YN\u0003v\u0003\"N\fydM%_2",
         "HaA\u000e8\u0019\u0017dQL]L\u001db*\b`\u0015H&R_3QN\u001a\u0016M6\u0011\u0011*IH&St",
         "D-\n$ZJ\u0006=\u0014.cP\u00173\u001a;\u000fbKuD`c\t\u0001$B9SV\u00044\u0000\\\\Q@%\u000baYI\u000bqzc\u001cU\u0019rJ;\u0011J\u001bO"
      };
      h = var4;
      String[] var5 = new String[44];
      var5[2] = "java/lang/Boolean";
      var5[4] = "java/lang/Integer";
      var5[13] = "java/lang/Long";
      i = var5;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, 1672039674);
   }
}
