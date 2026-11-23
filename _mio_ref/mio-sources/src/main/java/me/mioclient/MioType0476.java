package me.mioclient;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.SamplerCache;
import net.minecraft.util.crash.CrashException;
import org.lwjgl.system.MemoryStack;

public class MioType0476 {
   public static final String m$$n8E3GlKB4sKQAxrROs4gloz6rOQcSHBxvv4JwjRHpsFQTZZyBt9NoRzHZPpdFsxIw87Cj93x8u02QTv4yKQ4hTFLfrF26Gk9z = "ScreenInfo";
   public static final String m$$gtuP6XipP82kd2lNbJeJn1TzQmq4KFgheSou4YBCqrXhFrFnfiQj3hjMZhiHfaOvwu7nMd7DbdKUMCX78kaK9DSUB0m55KeQn = "Config";
   private static final int m$$fPk1sBnW8qHjROEGRIUrGOE0tnSf217Q2YTlrmgYqFRTxV2d99h2FN5gJgc74cvLiPXs3lYcUOWsF9T8VJV67oJQLudHUyZsE;
   private static final int m$$Vo3Zxj6lHUodUEfhUnjysA8umDLJ7izc8mX1PTkX7QG4lhcUBDWPsZI3gU9rFO45dCeK6hvV7V5ubEHZd6hoKQvQAmiybIbBR = 256;
   private final GpuBuffer m$$1FFajcJ7dEOQems4BgCR1ifkCHQXgwL3RPr0PPrQMYdK1DXHB4RwRacvgKwliUvU5OpG1uTNb5fXvTubVQMFSFT4Bb1uGP9hy;
   private final GpuBuffer m$$i8IvXNWorUv4shN1syXjN7kL7XxeUjYB5zb7dvW32ucKRCjZ0jj6RxNj9uDGJNVlfToqEUs3Mv1yyKAC0nKQC9YSQldf4bdfH;
   private final Map m$$WBuwA0UyUSydHAav7hREDiZh37i4LzbKLVzpeYHLE2RVKYX1h4aPZYvUJQ0n329cNlE9xSifwTsGfi75hgqS4aLd1JwEqLbOu;
   private static int protectionSeed = -1197834302;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0476(String var1) {
      super();
short var10000 = 27456;
      
      long var10001 = 8868519606266459161L;
      this.m$$WBuwA0UyUSydHAav7hREDiZh37i4LzbKLVzpeYHLE2RVKYX1h4aPZYvUJQ0n329cNlE9xSifwTsGfi75hgqS4aLd1JwEqLbOu = new Object2ObjectArrayMap();
      short var2 = 136;
      GpuDevice var13 = RenderSystem.getDevice();
      java.util.function.Supplier<java.lang.String> var10002 = () -> new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$3());
      long var6 = m$$fPk1sBnW8qHjROEGRIUrGOE0tnSf217Q2YTlrmgYqFRTxV2d99h2FN5gJgc74cvLiPXs3lYcUOWsF9T8VJV67oJQLudHUyZsE;
      short var5 = var2;
      Supplier<String> lambdaLocal4 = var10002;
      GpuDevice var3 = var13;
      this.m$$1FFajcJ7dEOQems4BgCR1ifkCHQXgwL3RPr0PPrQMYdK1DXHB4RwRacvgKwliUvU5OpG1uTNb5fXvTubVQMFSFT4Bb1uGP9hy = var3.createBuffer(lambdaLocal4, var5, var6);
      GpuDevice var14 = RenderSystem.getDevice();
      var10002 = () -> new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$2());
      long var11 = 256L;
      short var10 = var2;
      Supplier<String> lambdaLocal9 = var10002;
      GpuDevice var8 = var14;
      this.m$$i8IvXNWorUv4shN1syXjN7kL7XxeUjYB5zb7dvW32ucKRCjZ0jj6RxNj9uDGJNVlfToqEUs3Mv1yyKAC0nKQC9YSQldf4bdfH = var8.createBuffer(lambdaLocal9, var10, var11);
   }

   public void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Consumer var1, int var2) {
      MemoryStack var3 = MemoryStack.stackPush();

      try {
         int var7 = (int)(4662890L ^ var2 >>> 8);
         MemoryStack var6 = var3;
         Std140Builder var4 = Std140Builder.onStack(var6, var7);
         Std140Builder var9 = var4;
         Consumer var8 = var1;
         var8.accept(var9);
         GpuDevice var10 = RenderSystem.getDevice();
         CommandEncoder var10000 = var10.createCommandEncoder();
         GpuBuffer var11 = this.m$$i8IvXNWorUv4shN1syXjN7kL7XxeUjYB5zb7dvW32ucKRCjZ0jj6RxNj9uDGJNVlfToqEUs3Mv1yyKAC0nKQC9YSQldf4bdfH;
         GpuBufferSlice var10001 = var11.slice();
         Std140Builder var12 = var4;
         ByteBuffer var15 = var12.get();
         GpuBufferSlice var14 = var10001;
         CommandEncoder var13 = var10000;
         var13.writeToBuffer(var14, var15);
      } catch (Throwable var21) {
         if (var3 != null) {
            try {
               MemoryStack var17 = var3;
               var17.close();
            } catch (Throwable var20) {
               var21.addSuppressed(var20);
            }
         }

         throw var21;
      }

      if (var3 != null) {
         MemoryStack var16 = var3;
         var16.close();
      }
   }

   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Framebuffer var1) {
      MemoryStack var2 = MemoryStack.stackPush();

      try {
         int var6 = m$$fPk1sBnW8qHjROEGRIUrGOE0tnSf217Q2YTlrmgYqFRTxV2d99h2FN5gJgc74cvLiPXs3lYcUOWsF9T8VJV67oJQLudHUyZsE;
         MemoryStack var5 = var2;
         Std140Builder var10000 = Std140Builder.onStack(var5, var6);
         float var10001 = var1.textureWidth;
         float var9 = var1.textureHeight;
         float var8 = var10001;
         Std140Builder var7 = var10000;
         Std140Builder var3 = var7.putVec2(var8, var9);
         GpuDevice var10 = RenderSystem.getDevice();
         CommandEncoder var22 = var10.createCommandEncoder();
         GpuBuffer var11 = this.m$$1FFajcJ7dEOQems4BgCR1ifkCHQXgwL3RPr0PPrQMYdK1DXHB4RwRacvgKwliUvU5OpG1uTNb5fXvTubVQMFSFT4Bb1uGP9hy;
         GpuBufferSlice var23 = var11.slice();
         Std140Builder var12 = var3;
         ByteBuffer var15 = var12.get();
         GpuBufferSlice var14 = var23;
         CommandEncoder var13 = var22;
         var13.writeToBuffer(var14, var15);
      } catch (Throwable var21) {
         if (var2 != null) {
            try {
               MemoryStack var17 = var2;
               var17.close();
            } catch (Throwable var20) {
               var21.addSuppressed(var20);
            }
         }

         throw var21;
      }

      if (var2 != null) {
         MemoryStack var16 = var2;
         var16.close();
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      String var1, GpuTextureView var2, GpuSampler var3
   ) {
      Map var10000 = this.m$$WBuwA0UyUSydHAav7hREDiZh37i4LzbKLVzpeYHLE2RVKYX1h4aPZYvUJQ0n329cNlE9xSifwTsGfi75hgqS4aLd1JwEqLbOu;
      MioType0476.MioType0477 var6 = new MioType0476.MioType0477(var2, var3);
      String var5 = var1;
      Map var4 = var10000;
      var4.put(var5, var6);
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(String var1, Framebuffer var2) {
      Framebuffer var3 = var2;
      GpuTextureView var10002 = var3.getColorAttachmentView();
      SamplerCache var10003 = RenderSystem.getSamplerCache();
      FilterMode var5 = FilterMode.LINEAR;
      SamplerCache var4 = var10003;
      GpuSampler var9 = var4.get(var5);
      GpuTextureView var8 = var10002;
      String var7 = var1;
      MioType0476 var6 = this;
      var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8, var9);
   }

   public void bind(RenderPass var1, int var2) {
      String var10001 = recoveredText$0();
      GpuBuffer var5 = this.m$$1FFajcJ7dEOQems4BgCR1ifkCHQXgwL3RPr0PPrQMYdK1DXHB4RwRacvgKwliUvU5OpG1uTNb5fXvTubVQMFSFT4Bb1uGP9hy;
      String var4 = var10001;
      RenderPass var3 = var1;
      var3.setUniform(var4, var5);
      var10001 = recoveredText$1();
      GpuBuffer var8 = this.m$$i8IvXNWorUv4shN1syXjN7kL7XxeUjYB5zb7dvW32ucKRCjZ0jj6RxNj9uDGJNVlfToqEUs3Mv1yyKAC0nKQC9YSQldf4bdfH;
      String var7 = var10001;
      RenderPass var6 = var1;
      var6.setUniform(var7, var8);
      Map var10000 = this.m$$WBuwA0UyUSydHAav7hREDiZh37i4LzbKLVzpeYHLE2RVKYX1h4aPZYvUJQ0n329cNlE9xSifwTsGfi75hgqS4aLd1JwEqLbOu;
      BiConsumer<String, MioType0476.MioType0477> lambdaLocal10 = (var1x, var2x) -> {
         MioType0476.MioType0477 var3x = var2x;
         GpuTextureView var10002 = var3x.a();
         MioType0476.MioType0477 var4x = var2x;
         GpuSampler var8x = var4x.b();
         GpuTextureView var7x = var10002;
         String var6x = var1x;
         RenderPass var5x = var1;
         var5x.bindTexture(var6x, var7x, var8x);
      };
      Map var9 = var10000;
      var9.forEach(lambdaLocal10);
   }

   public void close(int var1) {
      GpuBuffer var2 = this.m$$1FFajcJ7dEOQems4BgCR1ifkCHQXgwL3RPr0PPrQMYdK1DXHB4RwRacvgKwliUvU5OpG1uTNb5fXvTubVQMFSFT4Bb1uGP9hy;
      var2.close();
      GpuBuffer var3 = this.m$$i8IvXNWorUv4shN1syXjN7kL7XxeUjYB5zb7dvW32ucKRCjZ0jj6RxNj9uDGJNVlfToqEUs3Mv1yyKAC0nKQC9YSQldf4bdfH;
      var3.close();
   }

   public static Std140Builder putColor(Std140Builder var0, Color var1, int var2) {
      Color var3 = var1;
      float var10001 = var3.getRed();
      int var4 = ((98823613 + var2 >>> 5 | 98823613 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
      var10001 /= Float.intBitsToFloat(var4);
      Color var5 = var1;
      float var10002 = var5.getGreen();
      int var6 = -720519136 - (1197834301 | var2) ^ var2 >>> 1;
      var10002 /= Float.intBitsToFloat(var6);
      Color var7 = var1;
      float var10003 = var7.getBlue();
      int var8 = (-1460135698 ^ var2 << 3) + 12098175 ^ var2;
      int var9 = Integer.reverse(var8) - protectionSeed;
      var10003 /= Float.intBitsToFloat(var9);
      Color var10 = var1;
      float var10004 = var10.getAlpha();
      int var11 = (-1151271168 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
      float var16 = var10004 / Float.intBitsToFloat(var11);
      float var15 = var10003;
      float var14 = var10002;
      float var13 = var10001;
      Std140Builder var12 = var0;
      return var12.putVec4(var13, var14, var15, var16);
   }

   public static int m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(boolean var0, int var1) {
      return var0 ? 1 : 0;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "]D2{\f%CL(4o1G";
      g[1] = "=9E)J.66Tf+ ==P<";
      g[2] = "?h]\t\u001b\u001c\"}\u0005+Z\u0011:{";
      g[3] = int.class;
      h[3] = "java/lang/Integer";
      g[4] = "G\u0019-m\u0011WL\u0016<\"yWB\u0019/";
      g[5] = float.class;
      h[5] = "java/lang/Float";
      g[6] = "Ab\"t:PJm3;]R_f3pf";
      g[7] = "rk\\~|\u0018{e_7?\u0015}eK5\"\u0013?fD6w\u0012cw\u001f\u0003e\u0013 0\u0001\u0012d\u001e}`T\"";
      g[8] = "iZ\u0000\u0016Q>`T\u0003_\u00123fT\u0017]\u000f5$F\u0014KH4gFC\u007fL$NP\u001bQ_4";
      g[9] = "<\u0014_\u0002F+\"\u001cEM\u000e+8\u0016]\n\u00070x&\\\u0013\u00182?\u0010[";
      g[10] = long.class;
      h[10] = "java/lang/Long";
      g[11] = "s2\u0005E*nz<\u0006\fic|<\u0012\u000ete>?\u001d\r!db.F,7tR(\u000e\r\"s";
      g[12] = "z<0\u0019E<s23P\u00061u2'R\u001b77 $D\\6t seM=}6/dQ m60";
      g[13] = "jhT5Uzda\u0013=Ra)`^|{^h]#\bT!WC0lWah{N3eLVEM\f\nZnb\u000b>k\"E\\\u001e5IGIfL\u000b{YR9I\u001eJ~w^\u0017<yLqg=hFycn6\u0014\u000bLOx>=n]fy\u000f(N&oXCmmT3E7lT^Vz\u0012\u0017z1j)^\ftLdWO6h{ne\u00119T|rK#\tQQuY\u001clY`5I9\tHQi}\u001b(KTDj7)\u000f|sx hI$pn akxJN#\u0012\fFs:\u000f1kwbB)!mMV_\u0017\u0016_~]~77maTk\f+\u000b\"IO\u0013\u0015";
      g[14] = "*l4_W\u0001#b7\u0016\u0014\f%b#\u0014\t\ngw<\tN\u001b;f*_}\u001e<W<\tN\u001b;f\u000f\u0018_\u0019";
      g[15] = "AH`\u001cA\\HFcU\u0002QNFwW\u001fW\fTtAXVOT#`I]FB\u007fbM@Q";
      g[16] = "ECG\u0006\u0007\u000eNLVIz\u0016]K_\u0000";
      g[17] = "E^B@#RE^U\u001c/]_\u0015U\u0002/HXd\u0007\\\u007f\b\u001c";
      g[18] = void.class;
      h[18] = "java/lang/Void";
      g[19] = "t6-\u00181]j>7Wy]p4/\u0010pF0\u00152:pFm\"6\u001cm";
      g[20] = "o\u0012Fzu&f\u001cE36+`\u001cQ1+-\"\u000eR'l,a\u000e\u0005\u0017w$a\u001cE0]'o\u0012O1j";
      g[21] = "\u0002k\u001f%dI\u0007~\u0014%{G\u001em\u001df&s\bt\u0017yqm\u0019x\u001b`";
      g[22] = "5HSQ}%6F\u000br*?:kPV5.-";
      g[23] = "4O\u001c\u0015#C?@\rZYG,A\u001d\u0015oC;";
      g[24] = "=O[Y`I4AX\u0010#D2AL\u0012>BpBC\u0011kC,S\u00180}S\u001cUP\u0011hT\rL_\u0014h";
      g[25] = "\r_.W8\u001f\u0004Q-\u001e{\u0012\u0002Q9\u001cf\u0014@R6\u001f3\u0015\u001cCm*!\u0014_\u0004s*<\n\u000bs\"\u00156\u0005\u0002Q7\u0016'";
      g[26] = "Pw}Y-+^~:Q*0\u0013\u007fw\u0010\u0001\u0007JW6X\u000frr\u007f\u0016\u0007(\u0003Rv\u0002R\n|\u000bU7_=\u0015O%$@q*_a;b\r\u0001st5s\u0006\u000b\u007f%&^\u0006\u000beV4^%\u0017Ns\u0007s\u0005\u0013xe:\f\t\rlp8u\u000es\u000fu;br\u001dIB\u0019X#\"\tGdy\b!i+\u0016y\u0005";
      g[27] = "JMa'E;JMv{I4P\u0006veI!Ww'>\u001e";
      g[28] = ",l`B\u0011W\"e'J\u0016Lodj\u000b?s.Y\u0017\u007f\u0010\f\u0011G\u0004\u001b\u0013L.\u007fzD!a\u0010Ay{Nw(f?I/\u000f\u0003X*B\rj\u000fbx|?t\u0014=}i\u000eS1Z#K=a7c\t\u001f\u0002T%j\u0002cOa\t|\nJ*p };_\n\u000b)\\w\u001a)yuA\u0003\u001b\u0010s\u0010~&`>";
      g[29] = "3vI\u001a\u0012\b3v^F\u001e\u0007)=^X\u001e\u0012.L\f\u0006NRk";
      g[30] = "\u0018A\u001c3VN\u0011O\u001fz\u0015C\u0017O\u000bx\bEUZ\u0014eOT\tK\u00023}H\u0017Z\u0014ovN\u001fK";
      g[31] = "\u0011@5.9\u001d\u000fH/aq\u001d\u0015B7&x\u0006Ub,!d\u001d\u0016D1";
      g[32] = "p\u001c\u001e\u001cGf&\u0003\u0003W;tt\u0005.AZa~\u0003\u0016'Q>!\t\u0014Z\\a Ds\u0017\u0006}~\u001f\u001cUVj\"y\u0018AQ3v@\u001fCQo\u0019";
      g[33] = "CV\u0011\u0017$\u0013EB\u001fD\u001b\u0019\u0004A\u0018\u0006v9\u0019I\u0014\u0013}\u001e3J\u001a\u001dw\u001f\u0004,\u001c@fLGP\u000b\u0015v\u0013~";
      g[34] = "g)\u001ezKG/rUu&F7{Q\u001c\u0017G6kH{J\\(x.";
      g[35] = "D\u0015\u0016({\u0004_\u0003\u0017rE\u001aI\u0016,wt\bD\u0017O?5\f[j";
      g[36] = "\u0013}\nLx&\bk\u000b\u0016F/\u000e~nD-msbO\u0013#i\u0002yY\u0012yW";
      g[37] = ":VtO\u0018r|P7Ws~g\u0010\u0002I\u000fd]\u000b\u0006L\u0014v}lr\u0019\u000e\u007f|\u000f:X\n`\u0001PuF\u0015\u007feS*A\u0003\u001f";
      g[38] = "@PIkq'AJQt\n0Q^XmR6VW3cm1HL_bw)W7";
      g[39] = "'z\u001c8G#$)@-{\u0015\u00028t\u0016\u001a,)#\u0018\u001dF~8\u0000z\u0003D\u001e\u001f'A<\u001e\u007f{\u0000B5\n\u007f\u001f\u0000\u001f'2\u001c7\u001euz\u0004\u001e\u000f\rL,\u0006#\u0004~O{5*\b'j=7=\u001f/x\u001b#<\u0019\u0010\u0014\r?\"\u0006\u007fG=\t)z\u0003B\u001a+\u0001(yt\u001c;,\f\u0007U~;7&\feGD|v%I>\u0011,!x%}J:&=F5\u000b>9@";
      g[40] = "\u0013C6/qnNX, \u000boGM\u00059fmL1prv`WR83r\u007f*";
      g[41] = "\u001cdE!3\f^4R}U\bH>L+U\bJ3\u000b)l\u000fH3WF";
      g[42] = "P?X\u000f\u0019sJa\nk\u000evI]\b\u0007\u0016pJ \u0001T\u0015b5d]\u000b\rtHm\u000e\b\u001f\u000b\f1Q\u0010\tv\u0005bR\u0002v";
      g[43] = "~Q\u001e\u001dj\u0013;^\u001f\u0014\rU/R\u0019\u0017vBB\u0016E\u0010mR!^\u0004\u0014r/x\u001d\t\rpL0\\\r\u0012\r";
      g[44] = "V\u001f{\u000e\u000fp\u001aBiStx\u0016_E\u0003\u001f<k\u001f&\u0000\u0012`\u000f\u001cy\u0007\u0004\u0000W\u001eu\b\u0014dTAr\u001et<VM}\u000e\u0010?\tJknH=\u0005E{\nKb\u0002S\u001bSH`\u000bXk\u001f\u0015rV#";
      g[45] = "\u0012q\u0011<|B^,\u0003a\u0007]B1q2zNF+A7{X^M";
      g[46] = "\tA\fpMW]\u0001\u0019+-P\n\u001302UA\u001c\u0012\u00104@Uf\u0010U(\u0012Y\bD\u0015=I9\r\u0019\u0001sB\u0000\n\u001b\u0001/-";
      g[47] = ";\t\u000b\u0013\u001f\u001f,\\\u001bL&\u001c,R\n@z\u0004\u001cN\u0018CK\u0019VSGKA\u0003;\r\u0018]Bc8N\nD@S=O\u001c\\&\b0YJB\u001f\u000f2Y\u0016-";
      g[48] = ":3\n\u001eI\u0001xc\u001dB/\u0015no\u0013\u0014/\u000e;h\u001f\u0019BPd~\u001cy";
      g[49] = "f0\u000el\u0012\n;+\u0014ch\u000b2>8d\u0015\t_xC}\b\u0019<0\u0002y\u0017d";
      g[50] = "^~\\\t\u0017N_dD\u0016lIW~]\u0001lIUs\u001a\u0003UNWsFl";
      g[51] = "\u0013v\u0015\b\u000e\u0000Nm\u000f\u0007t\u0001Gx \u0000\f\u000eC\u0004SU\t\u000eWg\u001b\u0014\r\u0011*";
      g[52] = "ng@;XvhsNhg|)pI*\n].sN;\u001d\u0017m\u007f\u001d(\fe\"~Bfg-b`@+\u0004e#d_VX,cxL/\r|4% fZe4{O$\nrh\u001d";
      g[53] = "i=\u007f3\u0018H{:k8xTf-b:\u0014f4h<fI1:.b \u001eVg5|3x";
      g[54] = "\u0006\u001d;a\u0016MJ@)<mEF]\u0005l\u0006\u0007;\u001dfo\u000b]_\u001e9h\u001d=\u0007\u001c5g\rY\u0004C2qm\u0000\u0007A;z\u001dLZSf\u0001";
      g[55] = "g+#\u0012\u0015\u001b}?p\u0012(\u0004)\u007fG.y\nWn}2N\u0000e0r\u000eI\u001cK\u0002B\u000bd\u001bY='\u0003U[I\u0018B\u0012d\u0007}:c\u0011a*j\u0016bUI\u001dx\u0001#\u0013\u0011\u001en\u0001*1M$N\u0002YVs\u001d:.z1B\fB\bj7x8_6]\u0005K3~\u0016|7T:k-`Q\u0017'O2^nBP=#|\u0013O\u000f<n\u001b_W\u0001x5|\u0002L\u001fkSq\u0015V_9ik\u0002\u0018\u0013\u00058}\u0004\u0014\u000e<?\u007f\u0004Ha";
      g[56] = ".M\f\u000f9CxR\u0011DE@&N\rh(Z;U\u001bYE@v\u0010\u0011S8M)\u0011\\4tU'U\u0007S)N9Fa^>Ty\u0014[D)\u001a5(\nR/\u0016(\u0011\rP/JG";
      g[57] = "%EP\u0016\"Q?\u001b\u0002r#N:jP\u0019-),@\u0001\u0016v\u0019<L\b\u0010MB&M\u0005\u001dtE$MYr";
      g[58] = "_\"9Zw\u0011\u0001&c\u0003L\u0001\u0002$\u001f\u00072\u000f\u00045SW6\u000e\u0002g2Q\"\u0000QX";
      g[59] = ";\u0006_4\u001e/w[Mie8`aC=\u000e<\u0006WX.\u0000$jVB6\u001f_<\u000bB4\u0018<tJF+eb:Z_/\u0015.gH\u0002T";
      g[60] = "g)h*es4{:*\u0003*i:5!o\u0018;{ow?O`z'-s=ew0+\u0003%\u007f8kz9?hv'F";
      g[61] = "};\u0017D5I  \rKOH)51E#'~x\u0016H2D69\u0012WO";
      g[62] = "K\u000bd|\u0011\u0019\u0003P/s|\u0003V\u0018oB\u0017\nBY\u000bP?\u000f\n\u0005%['-5Q(Q\u0011W h\u001awA\u0001Blhu\u0000\"!Y5K,,B}\u0012}\u0004\u0017&]5J\u0000V#^5T\u0017\\\u001ep7q\u0004\u000f\bh>t\u0013*8N%k3!Fw,S\u0003=\u0017o\u000fU14\u0010VmTF'1\r;\u001a\u0016\u001d\u0004\nh \f\nJFT";
      g[63] = "(s\u0010'O\u0010vwJ~t\u0000uu!~\u0011\u0017|d\u0000\\\u001d\u0004xdzt\u001bRtoF'I\u0000t\t";
      g[64] = "mY\"oH<nIx-$9bOp/XP0H},[-9\u001b~>$;oN!8\u001d<mN}W";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ScreenInfo";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Config";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "mio \u0001 Config";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "mio \u0001 ScreenInfo";
   }

   static {
      String[] var27 = new String[]{
         "\u00c9%|@E\u00c5",
         "\u00ee\u00ce\u0096\u00b3\u008b\u00d1\u00f1\u00f782",
         ":5\u0002B\u008a\u0085",
         "\u00c9\u00cf\u0096\u009dQ\u00b7X\u00b1@\\Q,\u00aaHS\u00c5",
         "v\u0096a\u00b6\u00af\u00d2\u0097\u0011\u00b7\u00c6<\u0015",
         "Cn#\u00a7=S'\u00a7\u00e28"
      };
      a = var27;
      String[] var28 = new String[6];
      b = var28;
      long[] var29 = new long[]{
         6166478735905728779L,
         -3368409205628107199L,
         -8044077923657279124L,
         75734015881438639L,
         8858726329527866867L,
         -1444002235411857565L,
         -4320599562216863015L,
         -2382184131752101302L,
         6994748054017090596L,
         8432297238359147730L,
         836568793051915158L,
         8986499862943050501L,
         734445932979245096L
      };
      c = var29;
      Integer[] var30 = new Integer[13];
      d = var30;
      long[] var31 = new long[]{
         7951179008316478820L,
         1143681270131648847L,
         8868519606266383429L,
         4096208577888098841L,
         2049460802618555642L,
         2647710105125449239L,
         -8694402441711587513L
      };
      e = var31;
      Long[] var32 = new Long[7];
      f = var32;
      Object[] var33 = new Object[]{
         "]D2{\f%CL(4o1G",
         "=9E)J.66Tf+ ==P<",
         "?h]\t\u001b\u001c\"}\u0005+Z\u0011:{",
         int.class,
         "G\u0019-m\u0011WL\u0016<\"yWB\u0019/",
         float.class,
         "Ab\"t:PJm3;]R_f3pf",
         "rk\\~|\u0018{e_7?\u0015}eK5\"\u0013?fD6w\u0012cw\u001f\u0003e\u0013 0\u0001\u0012d\u001e}`T\"",
         "iZ\u0000\u0016Q>`T\u0003_\u00123fT\u0017]\u000f5$F\u0014KH4gFC\u007fL$NP\u001bQ_4",
         "<\u0014_\u0002F+\"\u001cEM\u000e+8\u0016]\n\u00070x&\\\u0013\u00182?\u0010[",
         long.class,
         "s2\u0005E*nz<\u0006\fic|<\u0012\u000ete>?\u001d\r!db.F,7tR(\u000e\r\"s",
         "z<0\u0019E<s23P\u00061u2'R\u001b77 $D\\6t seM=}6/dQ m60",
         "jhT5Uzda\u0013=Ra)`^|{^h]#\bT!WC0lWah{N3eLVEM\f\nZnb\u000b>k\"E\\\u001e5IGIfL\u000b{YR9I\u001eJ~w^\u0017<yLqg=hFycn6\u0014\u000bLOx>=n]fy\u000f(N&oXCmmT3E7lT^Vz\u0012\u0017z1j)^\ftLdWO6h{ne\u00119T|rK#\tQQuY\u001clY`5I9\tHQi}\u001b(KTDj7)\u000f|sx hI$pn akxJN#\u0012\fFs:\u000f1kwbB)!mMV_\u0017\u0016_~]~77maTk\f+\u000b\"IO\u0013\u0015",
         "*l4_W\u0001#b7\u0016\u0014\f%b#\u0014\t\ngw<\tN\u001b;f*_}\u001e<W<\tN\u001b;f\u000f\u0018_\u0019",
         "AH`\u001cA\\HFcU\u0002QNFwW\u001fW\fTtAXVOT#`I]FB\u007fbM@Q",
         "ECG\u0006\u0007\u000eNLVIz\u0016]K_\u0000",
         "E^B@#RE^U\u001c/]_\u0015U\u0002/HXd\u0007\\\u007f\b\u001c",
         void.class,
         "t6-\u00181]j>7Wy]p4/\u0010pF0\u00152:pFm\"6\u001cm",
         "o\u0012Fzu&f\u001cE36+`\u001cQ1+-\"\u000eR'l,a\u000e\u0005\u0017w$a\u001cE0]'o\u0012O1j",
         "\u0002k\u001f%dI\u0007~\u0014%{G\u001em\u001df&s\bt\u0017yqm\u0019x\u001b`",
         "5HSQ}%6F\u000br*?:kPV5.-",
         "4O\u001c\u0015#C?@\rZYG,A\u001d\u0015oC;",
         "=O[Y`I4AX\u0010#D2AL\u0012>BpBC\u0011kC,S\u00180}S\u001cUP\u0011hT\rL_\u0014h",
         "\r_.W8\u001f\u0004Q-\u001e{\u0012\u0002Q9\u001cf\u0014@R6\u001f3\u0015\u001cCm*!\u0014_\u0004s*<\n\u000bs\"\u00156\u0005\u0002Q7\u0016'",
         "Pw}Y-+^~:Q*0\u0013\u007fw\u0010\u0001\u0007JW6X\u000frr\u007f\u0016\u0007(\u0003Rv\u0002R\n|\u000bU7_=\u0015O%$@q*_a;b\r\u0001st5s\u0006\u000b\u007f%&^\u0006\u000beV4^%\u0017Ns\u0007s\u0005\u0013xe:\f\t\rlp8u\u000es\u000fu;br\u001dIB\u0019X#\"\tGdy\b!i+\u0016y\u0005",
         "JMa'E;JMv{I4P\u0006veI!Ww'>\u001e",
         ",l`B\u0011W\"e'J\u0016Lodj\u000b?s.Y\u0017\u007f\u0010\f\u0011G\u0004\u001b\u0013L.\u007fzD!a\u0010Ay{Nw(f?I/\u000f\u0003X*B\rj\u000fbx|?t\u0014=}i\u000eS1Z#K=a7c\t\u001f\u0002T%j\u0002cOa\t|\nJ*p };_\n\u000b)\\w\u001a)yuA\u0003\u001b\u0010s\u0010~&`>",
         "3vI\u001a\u0012\b3v^F\u001e\u0007)=^X\u001e\u0012.L\f\u0006NRk",
         "\u0018A\u001c3VN\u0011O\u001fz\u0015C\u0017O\u000bx\bEUZ\u0014eOT\tK\u00023}H\u0017Z\u0014ovN\u001fK",
         "\u0011@5.9\u001d\u000fH/aq\u001d\u0015B7&x\u0006Ub,!d\u001d\u0016D1",
         "p\u001c\u001e\u001cGf&\u0003\u0003W;tt\u0005.AZa~\u0003\u0016'Q>!\t\u0014Z\\a Ds\u0017\u0006}~\u001f\u001cUVj\"y\u0018AQ3v@\u001fCQo\u0019",
         "CV\u0011\u0017$\u0013EB\u001fD\u001b\u0019\u0004A\u0018\u0006v9\u0019I\u0014\u0013}\u001e3J\u001a\u001dw\u001f\u0004,\u001c@fLGP\u000b\u0015v\u0013~",
         "g)\u001ezKG/rUu&F7{Q\u001c\u0017G6kH{J\\(x.",
         "D\u0015\u0016({\u0004_\u0003\u0017rE\u001aI\u0016,wt\bD\u0017O?5\f[j",
         "\u0013}\nLx&\bk\u000b\u0016F/\u000e~nD-msbO\u0013#i\u0002yY\u0012yW",
         ":VtO\u0018r|P7Ws~g\u0010\u0002I\u000fd]\u000b\u0006L\u0014v}lr\u0019\u000e\u007f|\u000f:X\n`\u0001PuF\u0015\u007feS*A\u0003\u001f",
         "@PIkq'AJQt\n0Q^XmR6VW3cm1HL_bw)W7",
         "'z\u001c8G#$)@-{\u0015\u00028t\u0016\u001a,)#\u0018\u001dF~8\u0000z\u0003D\u001e\u001f'A<\u001e\u007f{\u0000B5\n\u007f\u001f\u0000\u001f'2\u001c7\u001euz\u0004\u001e\u000f\rL,\u0006#\u0004~O{5*\b'j=7=\u001f/x\u001b#<\u0019\u0010\u0014\r?\"\u0006\u007fG=\t)z\u0003B\u001a+\u0001(yt\u001c;,\f\u0007U~;7&\feGD|v%I>\u0011,!x%}J:&=F5\u000b>9@",
         "\u0013C6/qnNX, \u000boGM\u00059fmL1prv`WR83r\u007f*",
         "\u001cdE!3\f^4R}U\bH>L+U\bJ3\u000b)l\u000fH3WF",
         "P?X\u000f\u0019sJa\nk\u000evI]\b\u0007\u0016pJ \u0001T\u0015b5d]\u000b\rtHm\u000e\b\u001f\u000b\f1Q\u0010\tv\u0005bR\u0002v",
         "~Q\u001e\u001dj\u0013;^\u001f\u0014\rU/R\u0019\u0017vBB\u0016E\u0010mR!^\u0004\u0014r/x\u001d\t\rpL0\\\r\u0012\r",
         "V\u001f{\u000e\u000fp\u001aBiStx\u0016_E\u0003\u001f<k\u001f&\u0000\u0012`\u000f\u001cy\u0007\u0004\u0000W\u001eu\b\u0014dTAr\u001et<VM}\u000e\u0010?\tJknH=\u0005E{\nKb\u0002S\u001bSH`\u000bXk\u001f\u0015rV#",
         "\u0012q\u0011<|B^,\u0003a\u0007]B1q2zNF+A7{X^M",
         "\tA\fpMW]\u0001\u0019+-P\n\u001302UA\u001c\u0012\u00104@Uf\u0010U(\u0012Y\bD\u0015=I9\r\u0019\u0001sB\u0000\n\u001b\u0001/-",
         ";\t\u000b\u0013\u001f\u001f,\\\u001bL&\u001c,R\n@z\u0004\u001cN\u0018CK\u0019VSGKA\u0003;\r\u0018]Bc8N\nD@S=O\u001c\\&\b0YJB\u001f\u000f2Y\u0016-",
         ":3\n\u001eI\u0001xc\u001dB/\u0015no\u0013\u0014/\u000e;h\u001f\u0019BPd~\u001cy",
         "f0\u000el\u0012\n;+\u0014ch\u000b2>8d\u0015\t_xC}\b\u0019<0\u0002y\u0017d",
         "^~\\\t\u0017N_dD\u0016lIW~]\u0001lIUs\u001a\u0003UNWsFl",
         "\u0013v\u0015\b\u000e\u0000Nm\u000f\u0007t\u0001Gx \u0000\f\u000eC\u0004SU\t\u000eWg\u001b\u0014\r\u0011*",
         "ng@;XvhsNhg|)pI*\n].sN;\u001d\u0017m\u007f\u001d(\fe\"~Bfg-b`@+\u0004e#d_VX,cxL/\r|4% fZe4{O$\nrh\u001d",
         "i=\u007f3\u0018H{:k8xTf-b:\u0014f4h<fI1:.b \u001eVg5|3x",
         "\u0006\u001d;a\u0016MJ@)<mEF]\u0005l\u0006\u0007;\u001dfo\u000b]_\u001e9h\u001d=\u0007\u001c5g\rY\u0004C2qm\u0000\u0007A;z\u001dLZSf\u0001",
         "g+#\u0012\u0015\u001b}?p\u0012(\u0004)\u007fG.y\nWn}2N\u0000e0r\u000eI\u001cK\u0002B\u000bd\u001bY='\u0003U[I\u0018B\u0012d\u0007}:c\u0011a*j\u0016bUI\u001dx\u0001#\u0013\u0011\u001en\u0001*1M$N\u0002YVs\u001d:.z1B\fB\bj7x8_6]\u0005K3~\u0016|7T:k-`Q\u0017'O2^nBP=#|\u0013O\u000f<n\u001b_W\u0001x5|\u0002L\u001fkSq\u0015V_9ik\u0002\u0018\u0013\u00058}\u0004\u0014\u000e<?\u007f\u0004Ha",
         ".M\f\u000f9CxR\u0011DE@&N\rh(Z;U\u001bYE@v\u0010\u0011S8M)\u0011\\4tU'U\u0007S)N9Fa^>Ty\u0014[D)\u001a5(\nR/\u0016(\u0011\rP/JG",
         "%EP\u0016\"Q?\u001b\u0002r#N:jP\u0019-),@\u0001\u0016v\u0019<L\b\u0010MB&M\u0005\u001dtE$MYr",
         "_\"9Zw\u0011\u0001&c\u0003L\u0001\u0002$\u001f\u00072\u000f\u00045SW6\u000e\u0002g2Q\"\u0000QX",
         ";\u0006_4\u001e/w[Mie8`aC=\u000e<\u0006WX.\u0000$jVB6\u001f_<\u000bB4\u0018<tJF+eb:Z_/\u0015.gH\u0002T",
         "g)h*es4{:*\u0003*i:5!o\u0018;{ow?O`z'-s=ew0+\u0003%\u007f8kz9?hv'F",
         "};\u0017D5I  \rKOH)51E#'~x\u0016H2D69\u0012WO",
         "K\u000bd|\u0011\u0019\u0003P/s|\u0003V\u0018oB\u0017\nBY\u000bP?\u000f\n\u0005%['-5Q(Q\u0011W h\u001awA\u0001Blhu\u0000\"!Y5K,,B}\u0012}\u0004\u0017&]5J\u0000V#^5T\u0017\\\u001ep7q\u0004\u000f\bh>t\u0013*8N%k3!Fw,S\u0003=\u0017o\u000fU14\u0010VmTF'1\r;\u001a\u0016\u001d\u0004\nh \f\nJFT",
         "(s\u0010'O\u0010vwJ~t\u0000uu!~\u0011\u0017|d\u0000\\\u001d\u0004xdzt\u001bRtoF'I\u0000t\t",
         "mY\"oH<nIx-$9bOp/XP0H},[-9\u001b~>$;oN!8\u001d<mN}W"
      };
      g = var33;
      String[] var34 = new String[65];
      var34[3] = "java/lang/Integer";
      var34[5] = "java/lang/Float";
      var34[10] = "java/lang/Long";
      var34[18] = "java/lang/Void";
      h = var34;
      Std140SizeCalculator var25 = new Std140SizeCalculator();
      Std140SizeCalculator var26 = var25.putVec2();
      m$$fPk1sBnW8qHjROEGRIUrGOE0tnSf217Q2YTlrmgYqFRTxV2d99h2FN5gJgc74cvLiPXs3lYcUOWsF9T8VJV67oJQLudHUyZsE = var26.get();
   }

   private record MioType0477(GpuTextureView a, GpuSampler b) {
   }
}
