package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.lang.reflect.Array;
import java.util.concurrent.CompletableFuture;
import net.minecraft.util.crash.CrashException;

public class MioType1756 implements ArgumentType {
   private final ArgumentType m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW;
   private final Class m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA;
   private static int protectionSeed = 516225338;
   private static final long[] a;
   private static final Integer[] b;
   private static final Object[] c;
   private static final String[] d;

   public MioType1756(MioContract1364 var1) {
      this.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW = var1;
      MioContract1364 var2 = var1;
      this.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA = var2.getReifiedType();
   }

   public MioType1756(ArgumentType var1, Class var2) {
      this.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW = var1;
      this.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA = var2;
   }

   public Object[] parse(StringReader var1, int var2) {
      try {

      StringReader var7 = var1;
      String var3 = var7.getRemaining();
      StringReader var8 = var1;
      int var10 = var8.getTotalLength();
      StringReader var9 = var1;
      var9.setCursor(var10);
      String var12 = " ";
      String var11 = var3;
      String[] var4 = var11.split(var12);
      int var10001 = var4.length;
      int var15 = ((677591240 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var2) & 0xFF);
      int var14 = var10001;
      MioType1756 var13 = this;
      Object[] var5 = var13.createArray(var14, var15);

      for (int var6 = 0; var6 < var4.length; var6++) {
         ArgumentType var10002 = this.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW;
         StringReader var17 = new StringReader(var4[var6]);
         ArgumentType var16 = var10002;
         var5[var6] = var16.parse(var17);
      }

      return var5;
   
      } catch (Throwable $sourceException61) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException61);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      SuggestionsBuilder var5 = var2;
      String var10000 = var5.getRemaining();
      String var7 = " ";
      String var6 = var10000;
      String[] var3 = var6.split(var7);
      if (var3.length == 0) {
         SuggestionsBuilder var10 = var2;
         CommandContext<?> var9 = var1;
         ArgumentType var8 = this.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW;
         return var8.listSuggestions(var9, var10);
      } else {
         SuggestionsBuilder var11 = var2;
         int var19 = var11.getStart();
         SuggestionsBuilder var12 = var2;
         String var13 = var12.getRemaining();
         int var20 = var19 + var13.length();
         String var14 = var3[var3.length - 1];
         int var4 = var20 - var14.length();
         ArgumentType var21 = this.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW;
         SuggestionsBuilder var15 = var2;
         SuggestionsBuilder var18 = new SuggestionsBuilder(var15.getInput(), var4);
         CommandContext<?> var17 = var1;
         ArgumentType var16 = var21;
         return var16.listSuggestions(var17, var18);
      }
   }

   private Object[] createArray(int var1, int var2) {
      int var4 = var1;
      Class var3 = this.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA;
      return (Object[])Array.newInstance(var3, var4);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         3368414343072296600L,
         -8392529727027617689L,
         -6343420344733525477L,
         -7027546698865214091L,
         93347933044170129L,
         -1879752573258514381L,
         -660201144947331477L,
         -7755894042774247501L,
         -1278356165068694487L,
         -2755275578143939802L,
         7231840776322468382L,
         -6289903591596990631L,
         -96162427627286874L,
         8599499889607588357L,
         -5588769312088881967L,
         8299333963356088845L,
         6509536747086700579L,
         -5612544792802625412L
      };
      a = var0;
      Integer[] var1 = new Integer[18];
      b = var1;
      Object[] var2 = new Object[]{
         "9\u007f5\u0006M70q6O\u000e:(y?ID1?bv{T*3~?zE9>u*",
         int.class,
         void.class,
         "Fr/B?\\M}>\rBD^z7D",
         "&=#\nI\u0007S\u001d(\u0005XH.\u0005;\u0002Q\u0001F",
         "Ws&h\u001b*^}%!X'Fu,'\u0012,Qne'\u0004\"Aq.(\u00026\u001a]9!\u0003(Qr?\u0012\u000f5Q",
         "0\u001c\u000e 7q;\u0013\u001foV\u007f0\u0018\u001b5",
         "\u000e\u0005\u000eB)/\u0000\fIJ.4M\r\u0004\u000b9!)\u0012p\u001f\b\r:7oA\u0017997N`8\bZ\u0018zI\u0019,;\u0012\u0019N\u0005\u00057\u0004\u0012N\u00162QXE]1s !hJ\r\u000e\r\nwN\u001687\bW_!\u000fVRHv\u0007\u00064)zjv\u000f1\u0010o\u001f\u000f8,\u001a\u0017\u007ft\u000f\u001a4\u0016I\u0013:TUAX\u0017",
         "GXX.:\u00052xS!+JSvX*/\u0010'",
         "! n\"h1/))*o*b(dkl\u0015\u001d,0\bW<\u0002\u001cy#4\u0013\u001a,$\u000em\u001a\u0015'+>d\u0004u'p=N$\u000e|\u0011'@6!\f.\u000eF\u001260tzsf'\t&\u0000k8&?*\u001bg*\r\u0016\u0019;G+u+&&ko\u007f\u000e\f{G\u0018\u001e&\u00118hk\u0004,\u0013vq\b(\u001d)|x",
         "b\u0015\u0018\u000fM-i\u001a\t@ -i\u0007\u001d",
         "m}\u0018;K/\u0018]\u00134Z`yS\u0018?^:\r",
         "n\n\"E=&g\u0004!\f~+\u007f\f(\n4 h\u0017a\b?'y\u00007\u001f~\nb\b\"\n>-N\n!\u001f51y",
         "xr\n\u000eDzq|\tG\u0007wit\u0000AM|~oIS\\r|x\u0014T@zu34UNr~n\u0013IF{h_\u0012IEq~o",
         "\u001d!\u0006<\u000fy\u0003)\u001csBc\u0019#\u0005/Si\u00194^\u001eNa\u0007,\u0015)@n\u001b%6(Uy\u0005%",
         "3\u0000/B\u0012\u007f8\u000f>\rNv?\r<@H=\u0018\u0013+BE",
         "LnEz\u0005\bBg\u0002r\u0002\u0013\u000ffO3)$VN\u000e{'Qnf.$\u0000 No:q\"_\u0017L\u000f|\u00156S<\u001ccY\tCx\u0003A%\"om\rP.(c<\u001e}.(yO\f}\r4Rj?P-0d|\u0002/!.pi\u0000V&P\u0013l\u0003AZ>U[!{\u000b\u0001\u0015^\\Z \u0002u2.Z-",
         long.class,
         "_#Bgt*^2\u0019\rh*\u001f\u0012Ywh \u0019YUiwx[6Z0~GZ=\\tz8Z5Yn\u0013",
         "]Fq\u0012\u0013e[X;\f-|YXJ\u000eVf]A`\u0005-%[^q\u0014\u0013!\t\u001djh\\~P\u00183\u0007S'Y'7\u000f@`\fBm\u0002Ws4",
         "7\rv:\u0015\u001cl\u0006e\u007fl\u0016u\u0007h9lWc\u001cv<\u001d\fh\u000f3EWU3\u0011y:R\u0006s[\t",
         "JzWp\r\"@\"Hu<;\u0010dSEA0\u001erTb]8\u0017d/.Zd\u001b#Tr\u0003%O\u001f\u001eqV9\u0014.Lo\u0004gq.TqMo\u001btP\u007f[_",
         "<\u0019`Lf\u00006A\u007fIW\u0005n\u0006cOWA}\u001arE:@lA\u0018\u001e0\u0010}D}D=\u0007n|",
         "FCB\u001d\u001c7\u001d\u0003\u000e\u0000!d\u0015G%\u001d@e\u0019V\u0013,Ps\u0015;@\u001fXq\u0004\u0005DM\u001bjx",
         "\u000e\\*C\u0013A\u000fMq)\u001bAN|!L\u001dMTG*Ft\u0016\\Y3P\u0005MWJv)",
         "\u001ex\u0017\u0011\u0018FLfEO}\u0018Bk'\u001a\u0018\u001eNq\u001c\u0011\u0012w\u0015y\u0002\b\u0004\u0006Nr\u0011M}",
         "z\u0012^\u0015\u0017v!\u0019MPnc-\u001aN\u0016\u000e\u00071\u0018EUVh>ALj",
         "\te\u000e\u0007(j\u0005i\u0005\rF\u0002't3'';\fo_,{i\u001dL=2y\t:k\u0006\r#h^L\u0005\u00047h:LX\u0016\u000f\u000b\u0012R2K9\t*A\u000b\u001d;4!2\bJ\b=-k-\f\n*:c?*\u001e+<\\S<\u00025#3\u0000\f4>_O\u0005+\u0016\u0016\r53-\u0006;)K\u0012O\u0006 \u0003@\"v-i\u001ft\u001e\f},\u00076b\u0007\"4\\4\r\b{=c",
         "+\u000e\u0006<\fdy\u0010Tbi:w\u001d7&\u0000/fa\u001d>\rj\"\u000e\u0012g\u0004U",
         "xACuu7yP\u0018\u001f}78gBc{>\u0000VCpn:DJA{-b+E\u0018r\u0012",
         "DmJt_5\u001fk\u0007>-<\u00038^9@\u001e\u0003/^4-&\u001d1\b}B)D874I3FmX;\u0010:ye\ftD3\u0003+\u000b!AW",
         "\u0018\u001a6N/mC\u001c{\u0004]wLX0\u0012]3_D!\u001802N\u001fK\u000e9k\u001a\u001a$\u0001`b%\u0012pN4k_\\w\u001b1\u000f",
         "ltAL\t_>j\u0013\u0012l\u00010gjL\u0014\u0013!\u001b\u0011D\u0013\u0011$jJO\u0000T]"
      };
      c = var2;
      String[] var3 = new String[33];
      var3[1] = "java/lang/Integer";
      var3[2] = "java/lang/Void";
      var3[17] = "java/lang/Long";
      d = var3;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, 592314249);
   }
}
