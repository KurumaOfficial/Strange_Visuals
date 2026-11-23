package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectCollection;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import me.mioclient.mixin.MioContract1898;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;

public class MioType1190 implements ArgumentType {
   private static final DynamicCommandExceptionType m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC = new DynamicCommandExceptionType(
      var0 -> {
         Object var1 = var0;
         String var2 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var1))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$2());
         return Text.literal(var2);
      }
   );
   private static int protectionSeed = -59130076;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   public Keybind parse(StringReader var1, int var2) {
      try {

      StringReader var5 = var1;
      String var6 = var5.readString();
      String var3 = var6.trim();

      try {
         int var8 = ((-143856989 + var2 >>> 15 | -143856989 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
         String var7 = var3;
         return MioType1213.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb(var7, var8);
      } catch (IllegalArgumentException var11) {
         String var10 = var3;
         DynamicCommandExceptionType var9 = m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC;
         throw var9.create(var10);
      }
   
      } catch (Throwable $sourceException41) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException41);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      SuggestionsBuilder var9 = var2;
      String var3 = var9.getRemaining();
      boolean var4 = false;
      String var10 = var3;

      for (int var5 = var10.length(); var5 > 0; var5--) {
         int var12 = var5 - 1;
         String var11 = var3;
         char var6 = var11.charAt(var12);
         char var13 = var6;
         if (Character.isLetter(var13)) {
            char var14 = var6;
            var4 = Character.isUpperCase(var14);
            break;
         }
      }

      MioContract1898 var53 = (MioContract1898)(java.lang.Object)(Type.KEYSYM);
      Int2ObjectMap var15 = var53.getKeyMap();
      ObjectCollection var16 = var15.values();
      ObjectIterator var54 = var16.iterator();

      while (true) {
         ObjectIterator var17 = var54;
         if (!var17.hasNext()) {
            int var34 = -1279534699;
            Map var35 = MioType1213.m$$kkG31uJo2o2sIldInlnfMoMUHT8lKH8FwaQKlC8pH6KlzIJCBkMFs9TqusNfFif6ijWZ6vmvwnxiAmqnZqnHSNb4qysWRhaSG(var34);
            Set var36 = var35.keySet();
            Iterator recoveredIteratorResult$0 = var36.iterator();

            while (true) {
               Iterator var37 = recoveredIteratorResult$0;
               if (!var37.hasNext()) {
                  for (int var56 = 0; var56 < 5; var56++) {
                     String var58 = new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var56)
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1());
                     String var47 = var58;
                     String var46 = var3;
                     if (CommandSource.shouldSuggest(var46, var47)) {
                        String var64;
                        if (var4) {
                           var64 = var58;
                        } else {
                           Locale var49 = Locale.ROOT;
                           String var48 = var58;
                           var64 = var48.toLowerCase(var49);
                        }

                        String var51 = var64;
                        SuggestionsBuilder var50 = var2;
                        var50.suggest(var51);
                     }
                  }

                  SuggestionsBuilder var52 = var2;
                  return var52.buildFuture();
               }

               Iterator var38 = recoveredIteratorResult$0;
               String var57 = (String)var38.next();
               String var39 = var3;
               String var61 = var39.toUpperCase();
               String var41 = var57;
               String var40 = var61;
               if (CommandSource.shouldSuggest(var40, var41)) {
                  String var63;
                  if (var4) {
                     var63 = var57;
                  } else {
                     Locale var43 = Locale.ROOT;
                     String var42 = var57;
                     var63 = var42.toLowerCase(var43);
                  }

                  String var45 = var63;
                  SuggestionsBuilder var44 = var2;
                  var44.suggest(var45);
               }
            }
         }

         ObjectIterator var18 = var54;
         Key var7 = (Key)var18.next();
         Key var19 = var7;
         String var10000 = var19.getTranslationKey();
         String var10001 = recoveredText$0();
         String var22 = "";
         String var21 = var10001;
         String var20 = var10000;
         var10000 = var20.replaceAll(var21, var22);
         String var25 = "_";
         String var24 = ".";
         String var23 = var10000;
         String var26 = var23.replace(var24, var25);
         String var8 = var26.toUpperCase();
         String var27 = var3;
         var10000 = var27.toUpperCase();
         String var29 = var8;
         String var28 = var10000;
         if (CommandSource.shouldSuggest(var28, var29)) {
            if (var4) {
               var10001 = var8;
            } else {
               Locale var31 = Locale.ROOT;
               String var30 = var8;
               var10001 = var30.toLowerCase(var31);
            }

            String var33 = var10001;
            SuggestionsBuilder var32 = var2;
            var32.suggest(var33);
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static void a() {
      e[0] = "\u001c\u001e!~t=\u0015\u0010\"770\r\u0018+1};\u001a\u0003b\u0003m \u0016\u001f+\u0002|3\u001b\u0014>";
      e[1] = "ak=G\u0011Gjd,\bl_yc%A";
      e[2] = "h\u001d\u0005jT!a\u0013\u0006#\u0017,y\u001b\u000f%]'n\u0000F!A-n\u0002\u001c-V x\\,=W/f\u001b\u000b\u0007V#f\u0013\u0006 |6h\u0017\u00180P!e&\u00114\\";
      e[3] = "4_A\n\u0002D?PPEcJ4[T\u001f";
      e[4] = "2F\"\u0002\f0;H!KO=#@(M\u000564[aI\u0019<4Y;E\u000e1\"\u0007\fC\f20G+\u007f\u00181%H7i\u0019<4Y;E\u000e1";
      e[5] = "yjRNC\u0011wc\u0015FD\n:bX\u0007B<xN.R\u001bHPi=aNGN\\\u0010gX$$lEE\u001c\rYu\u0016G}\u0007Pd\u0017MM\nvZ0W\u007f\u000bE_\fY[\u0010mG&rYHYd\u0013\u0010a\u0016q7>ED=DF\ffp\rRh*\u001b[,F:Euc4W6\rBs=eB=sB";
      e[6] = int.class;
      f[6] = "java/lang/Integer";
      e[7] = "\f\bQf\u0019 \u0002\u0001\u0016n\u001e;O\u0000[/\u001a;#\u00193x\u001e!P\u0004\u0019QB)\u0011\u0007/=>\u007f\u0005;\u001eq\u0002\u001e5X\b?\u001d\u0015\u0007\u000b7Z6\"2;\u0013`\t\u0004\rU,b4\bS\u0019/R&72*\f9\t6(\u0014(y3$\u0019\u0015\n?\t\n5\u0001>O:!0\u0004\u0014Y\u0001\u0019.\u0003N\\9\n,$\u000fa\u0012";
      e[8] = "\u0015\u0002_j0\u0014\u001b\u000b\u0018b7\u000fV\nU#>)>3\u0015c\u0018H\u001f00o\u0018B@-<V\f/2&\u001ej1\u000b\u0014\u001e\u0016Fa:\u000f7A\u007f\u000f,\u0017,\u001eUm\u0002I\u0015\u00031\u001b\u0019*\u0010:d*\u000e\u0016U\u001dP/\rI\r+^i\u0012I\u001e3w\u001a82T\u0019t\u001e\b0$$w\u001c//,I4\tH\u001b\u0012CB\u0018";
      e[9] = "$kI\u0006E\u0007$k^ZI\b> ^DI\u001d9Q\u000f\u001d\u001e_";
      e[10] = "]U}ssl]Uj/\u007fcG\u001ej1\u007fv@o<o+5";
      e[11] = "]}B}\u0015XSt\u0005u\u0012C\u001euH49tG]\t|7\u0001\u007fu)#\u0010p_|=v2\u000f\u0006_\b{\u0005fB/\u001bdIYRk\u0004F5r~~\nW>xr/\u0019z>xh\\\u000bz\u001ddCy8W=`uo\u0005(1~az\u0007Q6\u0000\u0002\u007f\u0004FJnDH&|\u001bQ\u0004M[]0Rd!)]=";
      e[12] = long.class;
      f[12] = "java/lang/Long";
      e[13] = "4Tq|NE?[`3#A?GTx\u0011\\;[dx";
      e[14] = "\u001eE-\u001bw\u0012\u0017K.R4\u001f\u000fC'T~\u0014\u0018XnFo\u001a\u001aO3As\u0012\u0013\u0004\u0013@}\u001a\u0018Y4\\u\u0013\u000eh5\\v\u0019\u0018X";
      e[15] = "0B>d6@0B)8:O*\t)&:Z-xx{l\u001b";
      e[16] = boolean.class;
      f[16] = "java/lang/Boolean";
      e[17] = "\u001d\nU\u0018H\u0007\u0003\u0002OW/\u0006\u0012\u0019B\r\t\u0000";
      e[18] = "/K\u0014b\u001aX1C\u000e-gH1";
      e[19] = char.class;
      f[19] = "java/lang/Character";
      e[20] = "C~y6mU]vcy OG|z%1EGk!\u0014,MYsj#\"BEzI\"7U[z";
      e[21] = "\u0006ol!L`\u0018gvn/t\u001c";
      e[22] = "fGmUA:bZmD\\:!U\"S[&{Z/\u000e@1eV T\\}@Q)EL'L\\/LJ0{Z,N";
      e[23] = "WR\\&(\u001cSO\\75\u001c\u0010@\u0013 2\u0000JO\u001e})\u0017TC\u0011'5[qD\u00186%\u0001wR\u0017!'\u0001QT";
      e[24] = "xWn\u001cT\u001axWy@X\u0015b\u001cy^X\u0000em)\u0004\u000eF2QvSJ\u0000I\u0001*\u0004";
      e[25] = "=Q3z~d9L3kcdzC||dx Lq!yc V3F~yfj\u007feun h|\u007f";
      e[26] = "!NW<[\t*AFs6\r*]@>\u0001\u00009";
      e[27] = "\u0015\"?~(+\u000b*%1J1\u001c\"%z";
      e[28] = "$\u0006u<1r$\u0000x#Qfh\u0012{4*a\u0015D-\"nxg\u0000l%(\u001d$\u0006u<1r$\u0000x#Q";
      e[29] = "\fJH1[b\b\u0014Cz4`\bWL-XR_\u0014\u0015q\n\u0005\\\u0012WuQw\u0018SP34<\\P\u0013/Fx\u001dWUJ^h\f\u0011M3Y>XV,";
      e[30] = "\u001f)n\r\u000e^N:n\u0014dU\u0018%os^\u0002\u001f6k\u001dX\f\u0019,\u0013";
      e[31] = "6\u001d\u0014\u0017pgr\\\u0013Q\u0015kf@\u0012ER{\u000f\u001e^Bvma\u0018PDl\u00156\u001d\u0014\u0017pgr\\\u0013Q\u0015";
      e[32] = "nfO\u000f\u0007>+{\u0013\u0002{f=u\u0010\u0018\u0017Tl2L@C\u0003i0\u000b@\u001eq-q\f\u0006{<;r\u0012@\u0003<=u\u0019\u007f";
      e[33] = "x\u0016|h$\u001f<W{.A\u0006!F}\u001e=m}Vin.P(@;(A\u0001&Uf6*U<\u001f~W";
      e[34] = "gc!\u0002Q1ge,\u001d11;d\u001a\nT77~!\u0001^^o!;XT,+`<\u001e1";
      e[35] = "\\\u0013\u001c3u(\u001b\u0010G3I\u001d'\u0010r\u0013($\f\u000b\u001e\u0018tv\u001d(|\u0006v\u0016:\u000fG9,w^(D08w:(\u0019\"\u0000\u0014\u00126s\u007f6\u0016*%J)4+!VI~\u0007\"-\u000fl8\u00055:\u0007~\u001e\u00114<8\u0012\b\r*#WA8;!_+D\u001f\u0019\t\rQr\u0019\t$)/S{\t?\u0003$cBy [\u0002E26t\u0005\u0012#~0!Z\u0007\u001e+&s\u001ch";
      e[36] = "\u0002|qQ,bF=v\u0017IjV=n\u0007\"}r!nnp)@zo\u001c4hG<\nWpk\u0004 x\u00131lBE3W2/^7w\u00165i;";
      e[37] = "\u00017F3\u001cN\u0013%\u0004 #G\u00039_$OuWy\u0003z#\u001bW>\u0000&Q_\u00169FC";
      e[38] = "T\u0018t\u00113w\u0005Kv\u001cUfWU\u0013\u0012)\u0005QEy\u0014<kJDs\u001cU";
      e[39] = "Ro'`oe\u001f*3xTcB\u007f8z\u001ez*(<`mg\u0000\u0001`h,d6m\u001c>8X\u0007! _\b;\u0011o?T:h.\n\u0014c\u000fX\n0+E0652\u0016Inz6\u0002\u0004v\u000fI\u0015i+w\u0015w1)\u0011e$v\u0013o+K\bb'\u001f\u0018`\rg\r\t#X\u0013`W\f\u001bK\u0011G\u001610\u0006m?\u0015l?t)~\u0012*Z:-hW<go;:\u0011Sg6$t\u0012/g>-xn";
      e[40] = "X{QFeUS7VD\u001c_B\u0003GZ`SCGFAf_X,\u0012[,G9-GO&_@*\u0011\u001ba>";
      e[41] = "6Q=|Q\"=\u001d:~((,0>dE3\u001c\u0004=q(%0\u0017'}Cq*]?\u001cB$>W'eErj\u0010F";
      e[42] = "<*\u0011\u001a\u0018\bxk\u0016\\}\u0000hk\u000eL\u0016\u0017\u0005\"T\u001e\u0001\nlp\f\u0015\u0004z4-QY\r\u0013fuZ\\}C<hU@\u000f\u0007}o\u0013%";
      e[43] = "\u001d9vo,'\u00068|gE(\n5=m9.\fX-x87\u001c5|k8.v";
      e[44] = "\u001b1X7\nK\t'iu\u0006F\u0015\u0017\u0015u\nI\u0016LP6\u0010\u0010\u001c>\u0014w\u0017Vy";
      e[45] = "\fR[\u0010\u0010bRZ\u0000\u0001(dOGX\u0005E\u000f\u000f\u001b[\u001aPa\t\u0015]\u0000(5GS\n\u0003\u0010j\u0005\u0012Hy";
      e[46] = "#*\u0002d?\u0014gk\u0005\"Z\u0002wu\u0016':f&j\u0017b5[s|E$Z";
      e[47] = "L\u000e_\u001c\u001ca\u0015QLBbi\u001bIZ\u0013bs\u000f\u0002\u0019\u001f\u0006a\u00193\u001d\u0007\f(\u001d\u000eH\u0011^nr\u000e\u0011\u000e\u0010m\u000e\u000e\u0019\u0007\u001c\u0011";
      e[48] = "\u0005:Q76<\u0005<\\(V9I T>\u0018.H<J?V>\u0004~Y\"(8KxHR";
      e[49] = ">r0s\fcs7$k7e.b.vx;;3\u000fr\rg85\fq[Ad*+{rgG\u0013\rI\u0007dA\u000e}[Hi[\r)^\u0007xBp\u000eqEA@\u0005\u0007vrNy\u007f\u0011lJ{D \u0003tY>c,\u0012G\t~g02sGaK+4seyd\u000e\u0016S]<{?6Jm`k\u0015\u0002\u0015\u000bylw\"(^o>1M{\u000b<l(?*X>aN";
      e[50] = "<\u0019mu\u000b\rm\nmla\u0000?\u001eVf\u0011\u001cV\u000f}b[\u0001/\b+6\u001c`";
      e[51] = ")!c\u007f:.m`d9_ jy}@fek'}2\"$la\u0018";
      e[52] = "\\e\u000fiT9[`\u0007o)=Nn\u0012mU;H\u0003\u0006uX6T;RzC,2";
      e[53] = "W~l\u0007\u0003\u0002\u0013?kAf\f\t\u001ao@\u000b\n%.lUfIW<(]\u0014\r\u0016;n8";
      e[54] = "\u0017&}#=\u0003\f,8/T\r\u001e\"~2/s\u0019 d2)\u0016\u001e%l4T";
      e[55] = "JZvQ\u007fk\u000e\u001bq\u0017\u001ae\u0014'j\u0011wc8\nv\u0003\u001ax\b\u0019s\u0012j#N[qn# \b\\h\u001cga\u000f\u001a\r";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "key.keyboard.";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "MOUSE\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Key not found: \u0001";
   }

   static {
      String[] var21 = new String[]{
         "j\u00f9\u00fc\u00ca%a", "\u00e5<\u00c3`E\u0082\u00d7\u00fb\u00c30\u0088/\u0003", "Q\u00b0q\u00ff\u0016\u00b4\u00154>\u00cd\u0018U\u00bc3_\u001a"
      };
      a = var21;
      String[] var22 = new String[3];
      b = var22;
      long[] var23 = new long[]{
         1563609851255312901L,
         -102997293840531829L,
         -8029611335189956649L,
         -7688573849760058528L,
         3485113810056437220L,
         -6568474258535214963L,
         -4524153530330006744L,
         6973025498427532663L,
         -5983199981339968971L,
         -399382768638636618L,
         -8337591554650771232L,
         -691826486974000981L,
         8864282407589139668L,
         2840594907001715778L,
         -1720972064219114834L,
         6821103478258279511L,
         -786883536257597089L,
         -6122120155419819732L,
         3802096942225608505L,
         2331000458199170810L,
         9116368857323820790L,
         7779272122348070285L,
         8196300910790405640L,
         1252132916441113204L,
         -6180903084784846960L,
         -4249048005513407736L
      };
      c = var23;
      Integer[] var24 = new Integer[26];
      d = var24;
      Object[] var25 = new Object[]{
         "\u001c\u001e!~t=\u0015\u0010\"770\r\u0018+1};\u001a\u0003b\u0003m \u0016\u001f+\u0002|3\u001b\u0014>",
         "ak=G\u0011Gjd,\bl_yc%A",
         "h\u001d\u0005jT!a\u0013\u0006#\u0017,y\u001b\u000f%]'n\u0000F!A-n\u0002\u001c-V x\\,=W/f\u001b\u000b\u0007V#f\u0013\u0006 |6h\u0017\u00180P!e&\u00114\\",
         "4_A\n\u0002D?PPEcJ4[T\u001f",
         "2F\"\u0002\f0;H!KO=#@(M\u000564[aI\u0019<4Y;E\u000e1\"\u0007\fC\f20G+\u007f\u00181%H7i\u0019<4Y;E\u000e1",
         "yjRNC\u0011wc\u0015FD\n:bX\u0007B<xN.R\u001bHPi=aNGN\\\u0010gX$$lEE\u001c\rYu\u0016G}\u0007Pd\u0017MM\nvZ0W\u007f\u000bE_\fY[\u0010mG&rYHYd\u0013\u0010a\u0016q7>ED=DF\ffp\rRh*\u001b[,F:Euc4W6\rBs=eB=sB",
         int.class,
         "\f\bQf\u0019 \u0002\u0001\u0016n\u001e;O\u0000[/\u001a;#\u00193x\u001e!P\u0004\u0019QB)\u0011\u0007/=>\u007f\u0005;\u001eq\u0002\u001e5X\b?\u001d\u0015\u0007\u000b7Z6\"2;\u0013`\t\u0004\rU,b4\bS\u0019/R&72*\f9\t6(\u0014(y3$\u0019\u0015\n?\t\n5\u0001>O:!0\u0004\u0014Y\u0001\u0019.\u0003N\\9\n,$\u000fa\u0012",
         "\u0015\u0002_j0\u0014\u001b\u000b\u0018b7\u000fV\nU#>)>3\u0015c\u0018H\u001f00o\u0018B@-<V\f/2&\u001ej1\u000b\u0014\u001e\u0016Fa:\u000f7A\u007f\u000f,\u0017,\u001eUm\u0002I\u0015\u00031\u001b\u0019*\u0010:d*\u000e\u0016U\u001dP/\rI\r+^i\u0012I\u001e3w\u001a82T\u0019t\u001e\b0$$w\u001c//,I4\tH\u001b\u0012CB\u0018",
         "$kI\u0006E\u0007$k^ZI\b> ^DI\u001d9Q\u000f\u001d\u001e_",
         "]U}ssl]Uj/\u007fcG\u001ej1\u007fv@o<o+5",
         "]}B}\u0015XSt\u0005u\u0012C\u001euH49tG]\t|7\u0001\u007fu)#\u0010p_|=v2\u000f\u0006_\b{\u0005fB/\u001bdIYRk\u0004F5r~~\nW>xr/\u0019z>xh\\\u000bz\u001ddCy8W=`uo\u0005(1~az\u0007Q6\u0000\u0002\u007f\u0004FJnDH&|\u001bQ\u0004M[]0Rd!)]=",
         long.class,
         "4Tq|NE?[`3#A?GTx\u0011\\;[dx",
         "\u001eE-\u001bw\u0012\u0017K.R4\u001f\u000fC'T~\u0014\u0018XnFo\u001a\u001aO3As\u0012\u0013\u0004\u0013@}\u001a\u0018Y4\\u\u0013\u000eh5\\v\u0019\u0018X",
         "0B>d6@0B)8:O*\t)&:Z-xx{l\u001b",
         boolean.class,
         "\u001d\nU\u0018H\u0007\u0003\u0002OW/\u0006\u0012\u0019B\r\t\u0000",
         "/K\u0014b\u001aX1C\u000e-gH1",
         char.class,
         "C~y6mU]vcy OG|z%1EGk!\u0014,MYsj#\"BEzI\"7U[z",
         "\u0006ol!L`\u0018gvn/t\u001c",
         "fGmUA:bZmD\\:!U\"S[&{Z/\u000e@1eV T\\}@Q)EL'L\\/LJ0{Z,N",
         "WR\\&(\u001cSO\\75\u001c\u0010@\u0013 2\u0000JO\u001e})\u0017TC\u0011'5[qD\u00186%\u0001wR\u0017!'\u0001QT",
         "xWn\u001cT\u001axWy@X\u0015b\u001cy^X\u0000em)\u0004\u000eF2QvSJ\u0000I\u0001*\u0004",
         "=Q3z~d9L3kcdzC||dx Lq!yc V3F~yfj\u007feun h|\u007f",
         "!NW<[\t*AFs6\r*]@>\u0001\u00009",
         "\u0015\"?~(+\u000b*%1J1\u001c\"%z",
         "$\u0006u<1r$\u0000x#Qfh\u0012{4*a\u0015D-\"nxg\u0000l%(\u001d$\u0006u<1r$\u0000x#Q",
         "\fJH1[b\b\u0014Cz4`\bWL-XR_\u0014\u0015q\n\u0005\\\u0012WuQw\u0018SP34<\\P\u0013/Fx\u001dWUJ^h\f\u0011M3Y>XV,",
         "\u001f)n\r\u000e^N:n\u0014dU\u0018%os^\u0002\u001f6k\u001dX\f\u0019,\u0013",
         "6\u001d\u0014\u0017pgr\\\u0013Q\u0015kf@\u0012ER{\u000f\u001e^Bvma\u0018PDl\u00156\u001d\u0014\u0017pgr\\\u0013Q\u0015",
         "nfO\u000f\u0007>+{\u0013\u0002{f=u\u0010\u0018\u0017Tl2L@C\u0003i0\u000b@\u001eq-q\f\u0006{<;r\u0012@\u0003<=u\u0019\u007f",
         "x\u0016|h$\u001f<W{.A\u0006!F}\u001e=m}Vin.P(@;(A\u0001&Uf6*U<\u001f~W",
         "gc!\u0002Q1ge,\u001d11;d\u001a\nT77~!\u0001^^o!;XT,+`<\u001e1",
         "\\\u0013\u001c3u(\u001b\u0010G3I\u001d'\u0010r\u0013($\f\u000b\u001e\u0018tv\u001d(|\u0006v\u0016:\u000fG9,w^(D08w:(\u0019\"\u0000\u0014\u00126s\u007f6\u0016*%J)4+!VI~\u0007\"-\u000fl8\u00055:\u0007~\u001e\u00114<8\u0012\b\r*#WA8;!_+D\u001f\u0019\t\rQr\u0019\t$)/S{\t?\u0003$cBy [\u0002E26t\u0005\u0012#~0!Z\u0007\u001e+&s\u001ch",
         "\u0002|qQ,bF=v\u0017IjV=n\u0007\"}r!nnp)@zo\u001c4hG<\nWpk\u0004 x\u00131lBE3W2/^7w\u00165i;",
         "\u00017F3\u001cN\u0013%\u0004 #G\u00039_$OuWy\u0003z#\u001bW>\u0000&Q_\u00169FC",
         "T\u0018t\u00113w\u0005Kv\u001cUfWU\u0013\u0012)\u0005QEy\u0014<kJDs\u001cU",
         "Ro'`oe\u001f*3xTcB\u007f8z\u001ez*(<`mg\u0000\u0001`h,d6m\u001c>8X\u0007! _\b;\u0011o?T:h.\n\u0014c\u000fX\n0+E0652\u0016Inz6\u0002\u0004v\u000fI\u0015i+w\u0015w1)\u0011e$v\u0013o+K\bb'\u001f\u0018`\rg\r\t#X\u0013`W\f\u001bK\u0011G\u001610\u0006m?\u0015l?t)~\u0012*Z:-hW<go;:\u0011Sg6$t\u0012/g>-xn",
         "X{QFeUS7VD\u001c_B\u0003GZ`SCGFAf_X,\u0012[,G9-GO&_@*\u0011\u001ba>",
         "6Q=|Q\"=\u001d:~((,0>dE3\u001c\u0004=q(%0\u0017'}Cq*]?\u001cB$>W'eErj\u0010F",
         "<*\u0011\u001a\u0018\bxk\u0016\\}\u0000hk\u000eL\u0016\u0017\u0005\"T\u001e\u0001\nlp\f\u0015\u0004z4-QY\r\u0013fuZ\\}C<hU@\u000f\u0007}o\u0013%",
         "\u001d9vo,'\u00068|gE(\n5=m9.\fX-x87\u001c5|k8.v",
         "\u001b1X7\nK\t'iu\u0006F\u0015\u0017\u0015u\nI\u0016LP6\u0010\u0010\u001c>\u0014w\u0017Vy",
         "\fR[\u0010\u0010bRZ\u0000\u0001(dOGX\u0005E\u000f\u000f\u001b[\u001aPa\t\u0015]\u0000(5GS\n\u0003\u0010j\u0005\u0012Hy",
         "#*\u0002d?\u0014gk\u0005\"Z\u0002wu\u0016':f&j\u0017b5[s|E$Z",
         "L\u000e_\u001c\u001ca\u0015QLBbi\u001bIZ\u0013bs\u000f\u0002\u0019\u001f\u0006a\u00193\u001d\u0007\f(\u001d\u000eH\u0011^nr\u000e\u0011\u000e\u0010m\u000e\u000e\u0019\u0007\u001c\u0011",
         "\u0005:Q76<\u0005<\\(V9I T>\u0018.H<J?V>\u0004~Y\"(8KxHR",
         ">r0s\fcs7$k7e.b.vx;;3\u000fr\rg85\fq[Ad*+{rgG\u0013\rI\u0007dA\u000e}[Hi[\r)^\u0007xBp\u000eqEA@\u0005\u0007vrNy\u007f\u0011lJ{D \u0003tY>c,\u0012G\t~g02sGaK+4seyd\u000e\u0016S]<{?6Jm`k\u0015\u0002\u0015\u000bylw\"(^o>1M{\u000b<l(?*X>aN",
         "<\u0019mu\u000b\rm\nmla\u0000?\u001eVf\u0011\u001cV\u000f}b[\u0001/\b+6\u001c`",
         ")!c\u007f:.m`d9_ jy}@fek'}2\"$la\u0018",
         "\\e\u000fiT9[`\u0007o)=Nn\u0012mU;H\u0003\u0006uX6T;RzC,2",
         "W~l\u0007\u0003\u0002\u0013?kAf\f\t\u001ao@\u000b\n%.lUfIW<(]\u0014\r\u0016;n8",
         "\u0017&}#=\u0003\f,8/T\r\u001e\"~2/s\u0019 d2)\u0016\u001e%l4T",
         "JZvQ\u007fk\u000e\u001bq\u0017\u001ae\u0014'j\u0011wc8\nv\u0003\u001ax\b\u0019s\u0012j#N[qn# \b\\h\u001cga\u000f\u001a\r"
      };
      e = var25;
      String[] var26 = new String[56];
      var26[6] = "java/lang/Integer";
      var26[12] = "java/lang/Long";
      var26[16] = "java/lang/Boolean";
      var26[19] = "java/lang/Character";
      f = var26;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, 1351457664);
   }
}
