package me.mioclient;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;

public interface MioContract1705 {
   MioContract1705 m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ = MioContract1705.SourceInitialization.m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ;
   MioContract1705 m$$sUygfxU6heD0hWtTqy4RcvAegrQUK8jrSydYpb8ZMxhfYYV4Ng9VHnSc6awhojk8nAd9DZS56NK47pe7rsbUoSwa1BAqt4Hgl = MioContract1705.SourceInitialization.m$$sUygfxU6heD0hWtTqy4RcvAegrQUK8jrSydYpb8ZMxhfYYV4Ng9VHnSc6awhojk8nAd9DZS56NK47pe7rsbUoSwa1BAqt4Hgl;
   Object[] a = MioContract1705.SourceInitialization.a;
   String[] b = MioContract1705.SourceInitialization.b;

   MioEnum0359 test(BlockPos var1, BlockState var2);

   static MioContract1705 m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(BlockPos var0) {
      return (var1, var2) -> var1.equals(var0) ? MioEnum0359.IGNORE : MioEnum0359.NONE;
   }

   static MioContract1705 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Collection var0) {
      Collection var2 = var0;
      if (var2.isEmpty()) {
         return m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ;
      } else if (var0 instanceof Set var1) {
         Set var3 = var1;
         return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
      } else {
         Collection var4 = var0;
         return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4);
      }
   }

   static MioContract1705 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Set var0) {
      return (var1, var2) -> {
         BlockPos var4 = var1;
         Set var3 = var0;
         return var3.contains(var4) ? MioEnum0359.IGNORE : MioEnum0359.NONE;
      };
   }

   static MioContract1705 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Iterable var0) {
      return (var1, var2) -> {
         Iterable var5 = var0;
         Iterator var3 = var5.iterator();

         BlockPos var4;
         do {
            Iterator var6 = var3;
            if (!var6.hasNext()) {
               return MioEnum0359.NONE;
            }

            Iterator var7 = var3;
            var4 = (BlockPos)var7.next();
         } while (!var1.equals(var4));

         return MioEnum0359.IGNORE;
      };
   }

   static MioContract1705 m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(BlockPos var0) {
      return var0 == null
         ? m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ
         : (var1, var2) -> var1.equals(var0) ? MioEnum0359.SOLID : MioEnum0359.NONE;
   }

   static MioContract1705 m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Iterable var0) {
      return (var1, var2) -> {
         Iterable var5 = var0;
         Iterator var3 = var5.iterator();

         BlockPos var4;
         do {
            Iterator var6 = var3;
            if (!var6.hasNext()) {
               return MioEnum0359.NONE;
            }

            Iterator var7 = var3;
            var4 = (BlockPos)var7.next();
         } while (!var1.equals(var4));

         return MioEnum0359.SOLID;
      };
   }

   static MioContract1705 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioContract1705... var0) {
      MioContract1705[] var2 = var0;
      Stream var10000 = Arrays.stream(var2);
      Predicate<MioContract1705> lambdaLocal4 = var0x -> var0x
         != m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ;
      Stream var3 = var10000;
      var10000 = var3.filter(lambdaLocal4);
      IntFunction<MioContract1705[]> lambdaLocal6 = MioContract1705[]::new;
      Stream var5 = var10000;
      MioContract1705[] var1 = ((me.mioclient.MioContract1705[]) (java.lang.Object) (var5.toArray(lambdaLocal6)));
      if (var1.length == 0) {
         return m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ;
      } else {
         return var1.length == 1 ? var1[0] : (var1x, var2x) -> {
            for (MioContract1705 var6x : var1) {
               BlockState var10 = var2x;
               BlockPos var9 = var1x;
               MioContract1705 var8 = var6x;
               MioEnum0359 var7x = var8.test(var9, var10);
               if (var7x != MioEnum0359.NONE) {
                  return var7x;
               }
            }

            return MioEnum0359.NONE;
         };
      }
   }

   // $VF: synthetic method
   private static MioEnum0359 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var0, BlockState var1
   ) {
      BlockState var2 = var1;
      Block var3 = ((AbstractBlockState)var2).getBlock();
      return var3.getBlastResistance() < 600.0F ? MioEnum0359.IGNORE : MioEnum0359.NONE;
   }

   // $VF: synthetic method
   private static MioEnum0359 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      BlockPos var0, BlockState var1
   ) {
      return MioEnum0359.NONE;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      a[0] = ":nG\u001e*N:nPB&A %P\\&T'T\u0001\u0002s\u001f";
      a[1] = float.class;
      b[1] = "java/lang/Float";
      a[2] = "\t('\u001ew\u0017\t(0B{\u0018\u0013c0\\{\r\u0014\u0012a\u0006\"N";
      a[3] = "=\u0005\f}wj#\r\u00162\u0010k2\u0016\u001bh6m";
      a[4] = "l\u0011$\\uJg\u001e5\u0013\u0014Dl\u00151I";
      a[5] = "%\r|\u0016\"9.\u0002mYE!*\u001ek\u0015`0";
      a[6] = boolean.class;
      b[6] = "java/lang/Boolean";
      a[7] = "a)\"_\u0006#\u007f!8\u0010{3\u007f";
      a[8] = "\u0010<\u001bX\u0006S\u001e5\\P\u0001HS4\u0011\u0011\u0017v1\u0012o\\\u0016Z\fk}GXqE\rem$V\u0005\u001ePe\u0001\f;0Lv.q9,~E\tw\u0019(o\u0001\u001cM*\u0011xo\u001es\t;O^9H\n/mg#\f3lqC(U\u001f\u001b_T!F\u0012;\u007f}\u0016x\b\u001aA\\(J6\u0010V`<_\u0017\u000eLw\u001b";
      a[9] = "HFgF$(VN}\tI2NKtD~4MI";
      a[10] = "\u0019\u0013J 1\u0010\u0007\u001bPol\u0011\u0001\u0017],16\u0007\u0000Y r";
      a[11] = "\u001d\fPv2>\u0003\u0004J9z>\u0019\u000eR~s%Y$HcZ>\u0019\u000eR~s%";
      a[12] = "3F1\u00115jFf:\u001e$%'h1\u0015 \u007fS";
      a[13] = "os[\u0004nqq{AK\u0001vwsT\u0016";
      a[14] = "\u0013w\t\u000b\u001cJfW\u0002\u0004\r\u0005\u0007Y\t\u000f\t_s";
      a[15] = "\u0013+\u007fNh\u0013\r#e\u0001 \u0013\u0017)}F)\bW\u001a{J\"\u000f\u001a+}J";
      a[16] = "\n?v`:D\n?a<6K\u0010ta\"6^\u0017\u00050}d\u0015";
      a[17] = "<f]\b\u0000k2o\u001a\u0000\u0007p\u007fnWA*u&W\u0011\u001c-\\9t\u001c?\u0003`(d\u0014]\u001doie\u000b3\u0003q\u0017i1-+B$N25>w\u0019Q@\b\u001e2c2C\u0012\u00032\"o\u0006\u0015Zg(g\u000b\u001c\u001do3f\u001a\u0015\nN3k\u0006R\u000bA9IK<\u00027\u001ck\u001a)Y=$h6\u0014!U03&\f.";
      a[18] = "):g%L\u001a04fNN\u001e>:>\"|B\u007f`aNU\u0001/%6/S\u0016?Z";
      a[19] = ".\u0000pq]=v\u0016j\u007f>1y\u001fk\u000f\u0005fv\u0017}bF,.\u0005\u0017";
      a[20] = "Um\u0006vw\u0005\rf@\u007fOC\rI\u0006=&Nj0B?w_Te\u0017;t?[y\u000753D\u00048\f~O";
      a[21] = "RyZW4HR!QKNOC7DK)V#C{H\fr\u0015Fxdt\u00176AAS\u0010[6wA{\u0011E\u0005wbx0\u0016\u0003Q_s\u0004z\u0014{\u0005k6A\u0000UQ^2T-{[CsP)g\u0003\u00013\u0010\u0013C\u0004e6g\u0017`\u0004u\nQ\u0005g[W `+rc\u0000\u000b{R$SA#D\u001eVl:uZ\f*Q@sL\u0016\u007f>\u0007,N\u0002a\\\u0007tE\u001e\u001b";
      a[22] = "}i\u0014}\u0007o <\u001c}mj8O\u0017f\u0011zC>\u001drV5$`\t`\r\u000b";
      a[23] = "P\u0003\u0012\u0016D_P[\u0019\n>A\u0000\u001a\n{T^\u0002\r\u001cBTX]\u0018vA\u0006\u0007\u0010X\u001a\u0017XP\u0001a\u001dB_PR\u001f\u0014\u001fN\rm";
      a[24] = "OP|\u0010\u001a\t\u0019\u000e+\u0001#\u0000\u0018\u0014&\nO2OV|U\u001fe\u001e\bx\u0006D\f\u0007\u0006ym";
      a[25] = "%yYvw\u0015#oC#\u0018\u000ebd@.d\bd\t\u0000(\u007f\u0011}cX>e\u001f\u001e";
      a[26] = "\u0013;\nh\u001b\tK-\u0010fx\u0003@/+{\b\u001f)h\u0002zC]N6\u0016h\u0018c";
      a[27] = "c\u0017H$\u001c6cOC8f1rYp\t7?\fHJ\u0015\u00005>\u0016E)\u0007)\u0010$u,*.\u0002\u001b\u0010$\u001bn\u0012>u5*2&\u001cT6/\u001f10Ur\u0007(#'\u00144_+5'\u001d\u0016\u0003\u0011\u0015$nq=(a\bM\u0016\f9\u0019.]\u00106\r\u0004\u0010j\"\u0005\u0006%0K\u0010\u001a\u000f0\u000bWvY\u0012\u0014\u0014iI[jf\u0007Hr\\e>M,t\u000403\u000fNt\\;/u";
      a[28] = "i(\u00122Gh7*\u0017=|n$;\u00137\u0019\u0015i8\u0005,\u0000n6y\u000eg|*5;OfFr>}F^";
      a[29] = "C\u001f ;9\u0010\u001b\u0014f2\u0001D\u001d\u0016&g{*\u0015\u0012'd9\u001a\u0001\u0011+h\u0001\u0015\u0011\bk2;M\u001aNb\n";
      a[30] = "U\u0003\u001a\u0005\nqR\fBOn!\u000f[^\u001e\u000f,\u0013=\u0019F\f2\u0002PZ\fT h\u0001M\u001bUt\u000f_Y\t\u000eJ";
   }

   final class SourceInitialization {
      public static MioContract1705 m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ;
      public static MioContract1705 m$$sUygfxU6heD0hWtTqy4RcvAegrQUK8jrSydYpb8ZMxhfYYV4Ng9VHnSc6awhojk8nAd9DZS56NK47pe7rsbUoSwa1BAqt4Hgl;
      public static Object[] a;
      public static String[] b;

      public static void runInitialization() throws Throwable {
         a = new Object[31];
         b = new String[31];
         MioContract1705.a();
         m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ = MioContract1705::m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ;
         m$$sUygfxU6heD0hWtTqy4RcvAegrQUK8jrSydYpb8ZMxhfYYV4Ng9VHnSc6awhojk8nAd9DZS56NK47pe7rsbUoSwa1BAqt4Hgl = MioContract1705::m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM;
      }

      private SourceInitialization() {
      }
   }
}
