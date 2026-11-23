package me.mioclient;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.stream.Stream;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.crash.CrashException;

public record MioType1673(ItemStack a, ItemStack b) {
   private static int protectionSeed = 829287085;
   private static final long[] recordAuxiliary_a;
   private static final Integer[] recordAuxiliary_b;
   private static final Object[] c;
   private static final String[] d;

   public static MioType1673 m$$1TKlmMIEI4yOIKGB0OSwpo9TbQS8LmXToVpsRrS3zO1xzSuIVntGw1q27XQ1S4DEfzCeKS0XVVcd33gNT2evnldK9e3N0U2SW(ItemStack var0, int var1) {
      ItemStack var8 = var0;
      Item var10000 = var8.getItem();
      int var9 = (316565447 ^ var1 << 3) + 3239402 ^ var1;
      int var11 = Integer.reverse(var9) - protectionSeed;
      Item var10 = var10000;
      if (!MioType0373.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var10, var11)) {
         return null;
      }

      ComponentType var13 = DataComponentTypes.CONTAINER;
      ItemStack var12 = var0;
      ContainerComponent var2 = (ContainerComponent)((ComponentHolder)var12).get(var13);
      if (var2 == null) {
         return null;
      }

      HashMap var3 = new HashMap();
      ContainerComponent var14 = var2;
      Stream var15 = var14.stream();
      List var4 = var15.toList();
      List var16 = var4;
      Iterator var5 = var16.iterator();

      while (true) {
         Iterator var17 = var5;
         if (!var17.hasNext()) {
            HashMap var30 = var3;
            if (var30.isEmpty()) {
               return null;
            }

            HashMap var31 = var3;
            Set var32 = var31.entrySet();
            Stream var40 = var32.stream();
            Comparator var34 = Entry.comparingByValue();
            Stream var33 = var40;
            Optional var41 = var33.max(var34);
            Object var36 = null;
            Optional var35 = var41;
            Entry var39 = (Entry)var35.orElse(var36);
            if (var39 == null) {
               return null;
            }

            Entry var37 = var39;
            Item var38 = (Item)var37.getKey();
            return new MioType1673(var0, var38.getDefaultStack());
         }

         Iterator var18 = var5;
         ItemStack var6 = (ItemStack)var18.next();
         ItemStack var19 = var6;
         if (!var19.isEmpty()) {
            ItemStack var20 = var6;
            Item var7 = var20.getItem();
            byte var21 = 0;
            Integer var24 = Integer.valueOf(var21);
            Item var23 = var7;
            HashMap var22 = var3;
            Integer var25 = ((java.lang.Integer) (java.lang.Object) (var22.getOrDefault(var23, var24)));
            int var26 = 1 + var25;
            Integer var29 = var26;
            Item var28 = var7;
            HashMap var27 = var3;
            var27.put(var28, var29);
         }
      }
   }

   public ItemStack m$$NccSBxqgAMkh3KKGqZt1CoN7LrqQyjuMQzWVLL52Y33mgALbIWcmLkdQpdquiTuQzY9t9aMDo3JsomHOra8fZBvio5ooYolui(int var1) {
      return this.a;
   }

   public ItemStack m$$w7R4Pl2fbwbY6H93sNV62U2yDproolR1X8WsjmkbJTXQ3kg5vV49PRmSPf7QqTR7eG77YYJJpTy2HMch7ZGDe0dE4VqUupVFQ(int var1) {
      return this.b;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{407470194577387305L, 390506733333340471L, -8014915361413583786L};
      recordAuxiliary_a = var0;
      Integer[] var1 = new Integer[3];
      recordAuxiliary_b = var1;
      Object[] var2 = new Object[]{
         "5)%\u0017v\u0003+!?X+\u0002--2\u001bv%+:6\u00175",
         "\u001d^f;nK\u0003V|t\fW\u0004K",
         "\u0014q\u000e&=\u0000\u001f~\u001fiZ\u0002\nu\u001f\"a",
         int.class,
         "}@\u000f$\u0017;cH\u0015kt/g\u0005<+M<n",
         "O\u0018I8uCQ\u0010Sw\u0018YH\t^+:BJ\u000b",
         "\u00007/T\u007f+\u001e?5\u001b\u0018*\u000f$8A>,",
         "*P\\\u0006\u001c(!_MI}&*TI\u0013",
         "\u000eyYiz[\u0010qC&\u001b^\u0010q@f5B",
         " 6Z\bNw.?\u001d\u0000Ilc>PAcJ9\u0014\u0018-Ev\"\u001cF#r-8\u0015!QTZ\u001c0B\"\u001e*\u0019+7VB\u007f9b\u001b,\u001fJ\u001f\u00039\u0003A-7>8\"K-*=\u0013\u0006^l\u0003\u001e2$~m!\u0018\u0011\u0001Bo\u000b\u000b>\tJB$8\u0011\"\u0011N'$\u0002\u0001OP\u001b\u0002=\u001fuw\u007f0G2\u0011",
         "]Xy#ML]Xn\u007fACG\u0013naAV@b<:\u0019\u0017",
         boolean.class,
         "\u000e]%\u001c\u0010.\u000e]2@\u001c!\u0014\u00162^\u001c4\u0013g`\u0005D~",
         "\u001e\"+](U\u001e\"<\u0001$Z\u0004i<\u001f$O\u0003\u0018fA}\u0004",
         "&\u0018NE$U8\u0010T\nGA<",
         "V6_Gy\u001fV6H\u001bu\u0010L}H\u0005u\u0005K\f\u0012Z'G",
         "qHGE\u0017Ro@]\njBo",
         "S\u0014?\u0018\u001e2]\u001dx\u0010\u0019)\u0010\u001c5Q2\u001eI4t\u0019<kq\u001cTF\u001b\u001aQ\u0015@\u00139e\b6u\u001e\u000e\fLFf\u0001B3\\\u0002y#>\u0018p\u0017w25\u0012|Fd\u001f5\u0012f5v\u001f\u0016\u000eM\u0010E26\n{\u0006xM:\u0014o\u0013z4=j\f\u0016y#A\u0004J![\u0019\u0010;\n$&8;8jHT86",
         long.class,
         "1,jgx'; (W~2\u0018p)+\u0002lch95:7:->W",
         "L\u0017\u0011\u007f\u001bj\u001eF\fmp3\u0013\n2t\u0014/\u0018vVqLiI\u0012\u0013eJ/u",
         "\"\u0012T3\u001c?pCI!wyr\u0017T<0i\u001bIEmL;\u007f\fQk\n\u0007\"\u0012T3\u001c?pCI!w",
         "oH\u0011!R\u001a(\bJ#6J2]\t5L@3W;-hH1E\u001c\\\n\u0019o\u0005\f%G_9\u0001q",
         "o\u001e\\{\u001e\u0018,\u001d\u0018=`\u0019>\r\u001c\u0001]Oc\u0005\u0005p\u0012\r0\u000f`",
         "\u001fF\u0012\u0018QB]O\u0018\u0001#C[;F\u0006N$\u001cF\u0012\u0005FUS\u0004A\u000f#\u0019\u0011FZ\u0018RVS\u0015P}",
         "\rh@\u001eY\u0002_m@\u001a<\u0015\u001f9p\u001aw\u0012vHc%\\-PH@\u0004G7\rI\u0019>_\u0015ROY\u0019{\u0002\nKp6\f>skt\u001e_\u001arEr\u0018\u0003\u0019~QE1sM~/\u0012\u0016Z9WdO\u0001Y>|R\u0011JW.WrXC\u0000 ZnmBm1\u007fJ{=c\u0000l(p>\u00067nt\u0019z\u0002\u0001\r$@AUM_|)@PL\b)M\u0005DJN\u0015\u0019A\u0007\u001bQm\u0015C\u0001@3",
         "rW\u0003st9b\r^!\f\u000f]\u0015cIm6v\u000e\u000fB1dg-m\\3\u0004@\nVcie$-Uj}e@-\bxE\u0006h3b%s\u0004P [sq9[SX$B0W\n}b@'@\u0002oDT&F=\u0003RH8YRPb~3%.UE\\\u001bwTcCL6S*B!L-y!r\u0018g$$\b]{f8i\f2\"`a\"QVgtgdm",
         "\u0005D}[I\u001cR\b/\u0003 BVI#\rLp\u0004\u0005~V \u0017Y\n%\u001bLEDE*j",
         "A4D4m\u0004\u00119Jm\n\u0004\u001d&V0f6Me\ng;a\u001dg\u000egp\u0013\u0017kLW",
         "g\u0018{`t@e\u001djh\u0018_c_V{T]`Jled03\u0013!y}A|Qrs\u0018\r>\u0013idiB|@c\u0001%\u0000>[tpjBmQ\u0011",
         "PbV_\u0011\u001f\u0002\u007f\u0019P`\u0016\r|\t^\f$]0W\b\\s\tp\u000eP\u001d\u001d\tc\u0014\t`NP0\u0011\\\u0011\u0001\u0012c\u001b9",
         "\t\u001ceQ}^\u0003\u0010'abE\u0014!aY=\u0011\u0019X,\u001fk\u0015d\u001fmQb^\u0002]d[{,",
         "\u000e+>n>&M(z(@![3Dy0=2x9/+#Jt;)pA",
         "\\\b\f|m*^\r\u001dt\u0001;N~\u0003e}+5\u0003]&j8M\u000f_ 1Z",
         "\u001boj^@a\u0019j{V,i\u000f(\u0000\u0002\u001c!\n1qM^r\u0000T=\u000f\u001ci\u0017%rMOcri0\u000fTt\u0003&r\\^\u0011",
         "@tN+{\u0000\u0012%S9\u0010B\u0014k^3kUy/_u+\u0004\u001djKsm8Cy\u000fr,\\\u0006m\t4\u0010",
         "\u0005F\u001fa.\\W[Pn_UXX@`3g\n\u0015\u001e?_\u0000\u000e\u001fKe'\f\f\u0019\u0010\u0007",
         "&J(eF\u0018$O9m*\u0005)\r8uq\u00053q(d[\u00116\n(n\u0014XO",
         "S9\u001b\u0014Nh\u0014y@\u0016*<\u000458\u0004[STyK\u0011O\"\u001b;\u0018\u001b*",
         "/1Fp\u0005$th\u0003wg}jcEr\u001b{l\u000e\u0003x[fhi@{\u001f \u0016",
         "w\u001cb3f;w\u0016-z\u001f;a\u0006~#z@pA+ze2zMiJ",
         "_\u000b\u0010/M@\r\u0016_ <I\u0002\u0015O.P{PX\u0017x<\u0012\u001eW\u001e \u0007ER\u0005FI"
      };
      c = var2;
      String[] var3 = new String[42];
      var3[3] = "java/lang/Integer";
      var3[11] = "java/lang/Boolean";
      var3[18] = "java/lang/Long";
      d = var3;
   }
}
