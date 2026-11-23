package me.mioclient;

import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;

public final class MioType0205 implements MioContract1416 {
   private static final long m$$qlNY1urJ6mEGN0x5o45mBfnqxJDJdALi1WFY5Ek66PofqyOgr0KjI3K5kZIbEHtr8ynd11Jp5YLI4iBRj1IlizmasWokBdi4J = 1000000000L;
   private final Deque m$$emPUziSCq57XPAdTfafxADlXgdojW6p9oSsvbQ91MT87veZ6B3y5TQ8bGdoqEc2EvkMQKQ32SmHwUMRvgMHdI78mLRs7q7NYm = new ArrayDeque();
   private long m$$Zv1D9ITATMIFFxlT5YgvsX6hnquvQhxPKsSVcy5OB0ApgScmDcO7GusTN9BIA5MEbh2sWCf2Igm5by70pFAlMSjO2DutEA0ys = System.nanoTime();
   private long m$$1mgJJpek3U4aNeOFOmmGJ2EmZIZUw370NnX1cHOIxNZTJVH8OpLsb4yysTTvzDqA1gjT8QRfPDzqkqvKt89ZU0mZbgS0oaBAH;
   private int m$$7HpLI5dsre6SRFbCqf0LGag8K8jkhvAVmxwEN1uoldRtsrcnwHvJrfNzgvbaLcJ7gLWpWElRG1GoXfI1CSEXY0VidpQKxw1EC;
   private static int protectionSeed = 755645755;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public void m$$ZI88o7F1e5FvSppes6AJRol4nSzs5s8FPB1LBJLgRKv5V4d4xMBge0aycxil5kr9OL5dN3cS4sGbYGvjEa3kMJpoAtPH276LW(int var1) {
      long var2 = System.nanoTime();
      Deque var10000 = this.m$$emPUziSCq57XPAdTfafxADlXgdojW6p9oSsvbQ91MT87veZ6B3y5TQ8bGdoqEc2EvkMQKQ32SmHwUMRvgMHdI78mLRs7q7NYm;
      long var4 = var2 + 1000000000L;
      Long var7 = var4;
      Deque var6 = var10000;
      var6.add(var7);

      while (true) {
         Deque var8 = this.m$$emPUziSCq57XPAdTfafxADlXgdojW6p9oSsvbQ91MT87veZ6B3y5TQ8bGdoqEc2EvkMQKQ32SmHwUMRvgMHdI78mLRs7q7NYm;
         if (var8.isEmpty()) {
            break;
         }

         Deque var9 = this.m$$emPUziSCq57XPAdTfafxADlXgdojW6p9oSsvbQ91MT87veZ6B3y5TQ8bGdoqEc2EvkMQKQ32SmHwUMRvgMHdI78mLRs7q7NYm;
         Long var10 = (Long)var9.peekFirst();
         if (var2 <= var10) {
            break;
         }

         Deque var11 = this.m$$emPUziSCq57XPAdTfafxADlXgdojW6p9oSsvbQ91MT87veZ6B3y5TQ8bGdoqEc2EvkMQKQ32SmHwUMRvgMHdI78mLRs7q7NYm;
         var11.remove();
      }

      Deque var12 = this.m$$emPUziSCq57XPAdTfafxADlXgdojW6p9oSsvbQ91MT87veZ6B3y5TQ8bGdoqEc2EvkMQKQ32SmHwUMRvgMHdI78mLRs7q7NYm;
      this.m$$7HpLI5dsre6SRFbCqf0LGag8K8jkhvAVmxwEN1uoldRtsrcnwHvJrfNzgvbaLcJ7gLWpWElRG1GoXfI1CSEXY0VidpQKxw1EC = var12.size();
      this.m$$1mgJJpek3U4aNeOFOmmGJ2EmZIZUw370NnX1cHOIxNZTJVH8OpLsb4yysTTvzDqA1gjT8QRfPDzqkqvKt89ZU0mZbgS0oaBAH = 1000000000L
         / (var2 - this.m$$Zv1D9ITATMIFFxlT5YgvsX6hnquvQhxPKsSVcy5OB0ApgScmDcO7GusTN9BIA5MEbh2sWCf2Igm5by70pFAlMSjO2DutEA0ys);
      this.m$$Zv1D9ITATMIFFxlT5YgvsX6hnquvQhxPKsSVcy5OB0ApgScmDcO7GusTN9BIA5MEbh2sWCf2Igm5by70pFAlMSjO2DutEA0ys = var2;
   }

   public int m$$W6yAqq7NUF8FZxCu6GZoWG1N6bXkli5SFNdKPs3sWLMG54qBaj3dQ9npgiNmpqh1RPknXlFhxgrseTogidNXaQShc4zMQSsxV(int var1) {
      return this.m$$7HpLI5dsre6SRFbCqf0LGag8K8jkhvAVmxwEN1uoldRtsrcnwHvJrfNzgvbaLcJ7gLWpWElRG1GoXfI1CSEXY0VidpQKxw1EC;
   }

   public float m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(float var1, int var2) {
      int var3 = (-1077542914 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
      float var10000 = Float.intBitsToFloat(var3)
         / ((float)this.m$$1mgJJpek3U4aNeOFOmmGJ2EmZIZUw370NnX1cHOIxNZTJVH8OpLsb4yysTTvzDqA1gjT8QRfPDzqkqvKt89ZU0mZbgS0oaBAH * var1);
      int var4 = (1048575998 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 16777216;
      float var7 = Float.intBitsToFloat(var4);
      float var6 = 0.0F;
      float var5 = var10000;
      return MathHelper.clamp(var5, var6, var7);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         6574683601886389364L,
         -2590670253728865485L,
         -1412372497416724447L,
         9138726701792007847L,
         6376871451929841903L,
         7457345196600985424L,
         4440435324960984114L,
         -2399672810587352975L,
         627021360165969966L,
         -2978792341556251121L
      };
      c = var0;
      Integer[] var1 = new Integer[10];
      d = var1;
      long[] var2 = new long[]{7001945017165964386L, 6586631737302140843L, 4920133182059835185L};
      e = var2;
      Long[] var3 = new Long[3];
      f = var3;
      Object[] var4 = new Object[]{
         "\u0016Rw\u0010\u0016\u0011\u001d]f_k\u0004\u000fGd\u001c",
         long.class,
         "(\u0002s\u001f%u#\rbPMu-\u0002q",
         int.class,
         float.class,
         "ek\u0004`\u0010\u001eek\u0013<\u001c\u0011\u007f \u0013\"\u001c\u0004xQC{NE",
         "\u0012^\f\u0007ty\fV\u0016H\u001ei\tJ\u001f",
         "E5sE\u0015\u0017N:b\nt\u0019E1fP",
         "Vn3<_a]a\"s=bRh",
         boolean.class,
         "\u0007Uob*?\t\\(j-$D]e+\u0006\u0013\u001du$c\bf%]\u0004</\u0017\u0005T\u0010i\rh\\w%d:\u0001\u0018\u00076{v>\bC)Y\n\u0015$V'H\u0001\u001f(\u00074e\u0001\u001f2t&e\"\u0003\u0019Q\u0015H\u0002\u0007/G(7\u000e\u0019;R*N\tgXW)Yu\t\u001e`\u000bc$6^evB\u000f5>\t\u0004B\u0002",
         "\u0004\u0014g_Lr\u0001\u001a0\\.lU\rfBC\u0016\u0005\b>\\Lg\u0003\u0017cB.",
         "L\u0019\u001a5\u00131I\u0017M6q.\u0011\u0017\u0011VKj\u0012\fD:J%\u001d\u000b|",
         "T%_H60\u000f(P\u000e_?\u0002>O\u00153\rV\u007f\u0014LdZT{\u0015\u0015o<\u0011$CI_aVxHB9$\t.\u0014rdcU%\u001f\u0014!<\u0003y/If`\brI\f96TB",
         ".?'\u0005S4+1p\u00061(\u007f.\"(P*i?A[Qor!0]N2lC",
         "\u0015\u001e:N\r\u0004E\u00068Oi\u0005J\u0002\rD\u0015\u001fp\u0019\tA\u000e\rP~}\u001a\u000b\r\u0014\u0012|U\u0004\n,E~\u001f\u000eTJ\u0000!IRd",
         "\u000f_\u0015u\u0011\u0000\u0003GZruXU_\nG\u001cXOTe MG\b\b\u001dcED_9",
         "5\n|7\t\u00020\u0004+4k\u0007r;\u007f,\u0017\u0017\tHt?\f\u00169\u0018a7\nf",
         "FCNGj\f\u0006^\u0017\"2\u0001\u001eH)C1\u0005x\u0016MYnY\u0000UEZ9h",
         "\u0014{h|\u0014u\u0018c'{p7@ye}7')$ kJxQg(h\u001dI\u0014{h|\u0014u\u0018c'{p",
         "KIg,94NG0/[9\u001bY\u0001r;o\u0017Wpt$2\t5?!07\u0007\u0005o481w",
         ">\u001dr%\u0007\u001enN '7qE]N\u000bVHnF\"\u0000\n\u001a\u007fe@\u001e\bzXB{!R\u001b<ex(F\u001bXe%:~xp{OgHzHhv1JGC\u001bufyNOBP {YXJB\u0006oX^u.\u0010sFA\u001a} EM=fx\u0007geo\u001cN\u0001wHKbocwSai_Z\u000e\u001bz\u001f.\"M\u0013yH\u001f`\bAh\u001dsaGNo%"
      };
      g = var4;
      String[] var5 = new String[22];
      var5[1] = "java/lang/Long";
      var5[3] = "java/lang/Integer";
      var5[4] = "java/lang/Float";
      var5[9] = "java/lang/Boolean";
      h = var5;
   }
}
