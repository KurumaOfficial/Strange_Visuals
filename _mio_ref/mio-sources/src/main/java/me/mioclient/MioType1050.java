package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.math.MatrixStack;

public class MioType1050 extends MioType0380 implements MioContract1416 {
   private static HUDModule hud;
   private static final List m$$KnPJsTZMU1AmfAV6SCg8Z0wxi3WORNcnHjNpOVrwNcRC4aREsvOMGktmTKVons2gCWaVEQU0xIe2xuMq8AzJ8AHZ8iIClPDAn = Collections.synchronizedList(
      new ArrayList()
   );
   public static final MioType1315 m$$KrIBfGyoWRj8k870kaOo19vF6p5WGq9KwxsshIGMqTz2pM6F9SltbXoElvdz8gFwYtD16Zn5TUs9sRM4JwbVb1bqVg34wNYf8 = new MioType1315();
   private final MioType0634 m$$UVwbkXxDRwwco7IunNIzcqkHAElG2XmMqqMP4OyVvHf0unqtZyA21PMTAjOMCy3xZEvGCpFtHiXXzM7BTD7iUdcTg7B3WUVvM = new MioType0634();
   private final MioType1557 m$$NBSTv5ONSuwsT2rNNZwFgep5bIHs6Zo0z6T1NHuIY5OnnmUiwJlFC1nf1JrAUcVg1XzasoD8ZdimBa5TWjeX5Mu25wcUVElQQ = new MioType1557(2.0F, true);
   private final MioType0868 m$$HrinA34REYPAuDTEz9WM9smyt7488wI98WswRD9ROwQB1q2P735JySY4hr3UFKDscyc6ZXXfAvXENs74vhXZTWK3nhjnxqeP6 = new MioType0868();
   private boolean m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K;
   private boolean m$$4JT1hNrnkS1f3w6V9uAMtr4yyuZiygn5M4QwHJqGOQYAKkx6b7HcvDxO56gRilcYKkqA8Q89LaTKFROO4Ur0tVLqSCr1ktr1p;
   private boolean m$$1mLB1PzhEoxgI6T8x3nr3r9g0dgtZzBr2tEERgwNxts8BmMiBPzYSWjHdyYUo73PAqYCoF3SMzoMVJxDTA5PLOdcisnOg8OHs;
   private float m$$hCKYhWNebkj9Ewou1YRjq3BmbBdukxrnZW1693drkIIcBeJJnJFfipKY3b2eBYw7RDo6xTGIl1E1IvFx605BYVTtsgl2tRdBm;
   private float m$$m8t6SMj7ORmUoXocba6P5DWBvZKh7UCvLpSJ8uc9TlQSEY0ZJIH3NenzyCUyPPu1uZprdwvG4mg6Xc5XFR120A4iyzgnpFt61;
   private float m$$62HT9UxdEegeZDRBwrwlFBfix6jdQ1QholbQy385urqToDduMYqlxvHsP5PH3kcC5otFY6tZNA5YJ9p0sqwJ4aKPBW4ab6Jw0;
   private float m$$pEBpTVIgv1ZCeQlO3nwQWDAAf0DYCrDsVMgu6CD1JeGgIpsM27ecsAl6m5vakqCVaWnUu2wuKVr8sb3A0tyIW4dXunEQA1T0p;
   private static int protectionSeed = -684487923;

   public MioType1050() {
      this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57
         .add(this.m$$HrinA34REYPAuDTEz9WM9smyt7488wI98WswRD9ROwQB1q2P735JySY4hr3UFKDscyc6ZXXfAvXENs74vhXZTWK3nhjnxqeP6);

      for (MioEnum1753 var4 : MioEnum1753.values()) {
         m$$KnPJsTZMU1AmfAV6SCg8Z0wxi3WORNcnHjNpOVrwNcRC4aREsvOMGktmTKVons2gCWaVEQU0xIe2xuMq8AzJ8AHZ8iIClPDAn.add(new MioType0660(var4));
      }
   }

   @Override
   protected void init() {
      super.init();
      this.m$$4JT1hNrnkS1f3w6V9uAMtr4yyuZiygn5M4QwHJqGOQYAKkx6b7HcvDxO56gRilcYKkqA8Q89LaTKFROO4Ur0tVLqSCr1ktr1p = true;
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      MatrixStack var5 = MioType1674.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         1.0F, 1.0F, 1.0F, this.m$$Yyd1FNgDvM5mI70OA1IMwFFRmIAyKcBJbjYRfeaIBsg9wn9CvKtr8rM7RSoHnWL15UiIhjr1swpEE53Ti78CxHZSFX7nakrco(-1208767851)
      );
      m$$KrIBfGyoWRj8k870kaOo19vF6p5WGq9KwxsshIGMqTz2pM6F9SltbXoElvdz8gFwYtD16Zn5TUs9sRM4JwbVb1bqVg34wNYf8.m$$1TKlmMIEI4yOIKGB0OSwpo9TbQS8LmXToVpsRrS3zO1xzSuIVntGw1q27XQ1S4DEfzCeKS0XVVcd33gNT2evnldK9e3N0U2SW(
         false, 1615207116
      );
      this.m$$62HT9UxdEegeZDRBwrwlFBfix6jdQ1QholbQy385urqToDduMYqlxvHsP5PH3kcC5otFY6tZNA5YJ9p0sqwJ4aKPBW4ab6Jw0 = var2;
      this.m$$pEBpTVIgv1ZCeQlO3nwQWDAAf0DYCrDsVMgu6CD1JeGgIpsM27ecsAl6m5vakqCVaWnUu2wuKVr8sb3A0tyIW4dXunEQA1T0p = var3;
      float var6 = var1.getScaledWindowWidth() / 2.0F;
      float var7 = var1.getScaledWindowHeight() / 2.0F;
      Color var8 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         Color.white, (int)(MioType0910.m$$Wq6B3JdS2XOJQHdh2rmAluw80IYjK3lQFPyTarRInytdSAuvtJHZBqnCt9iL7gpaVKODhlCxEN7SrD4T3LyHaF1Z0SotkZHw9()[3] * 0.4F)
      );
      MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
         var5, var6 - 0.5F, 0.0F, var6 + 0.5F, var7 * 2.0F, var8
      );
      MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
         var5, 0.0F, var7 - 0.5F, var6 - 0.5F, var7 + 0.5F, var8
      );
      MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
         var5, var6 + 0.5F, var7 - 0.5F, var6 * 2.0F, var7 + 0.5F, var8
      );
      this.m$$UVwbkXxDRwwco7IunNIzcqkHAElG2XmMqqMP4OyVvHf0unqtZyA21PMTAjOMCy3xZEvGCpFtHiXXzM7BTD7iUdcTg7B3WUVvM
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var2, var3, var4);
      this.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var5, var2, var3, -759511264);
      if (this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K) {
         MioType0660 var9 = this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum1753.NONE);
         MioType0883 var10 = (MioType0883)var9.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149)
            .getLast();
         float[] var11 = var10.m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo();
         var10.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            Math.max(
               0.0F,
               Math.min(
                  var1.getScaledWindowWidth() - var11[0],
                  var2 - this.m$$hCKYhWNebkj9Ewou1YRjq3BmbBdukxrnZW1693drkIIcBeJJnJFfipKY3b2eBYw7RDo6xTGIl1E1IvFx605BYVTtsgl2tRdBm
               )
            ),
            true
         );
         var10.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            Math.max(
               0.0F,
               Math.min(
                  var1.getScaledWindowHeight() - var11[1],
                  var3 - this.m$$m8t6SMj7ORmUoXocba6P5DWBvZKh7UCvLpSJ8uc9TlQSEY0ZJIH3NenzyCUyPPu1uZprdwvG4mg6Xc5XFR120A4iyzgnpFt61
               )
            ),
            true
         );
         var10.m$$MtgvfKjfYH2u82oBUd3C0A3l1DQMUbjPLhREOF1hE5rtzYCdcYHrcPFjGv7sNcIfLuOQOU9mSk26NE2c8DcOIq97orI1diFWs();
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var5, var10, var11);
      }

      float var12 = this.m$$NBSTv5ONSuwsT2rNNZwFgep5bIHs6Zo0z6T1NHuIY5OnnmUiwJlFC1nf1JrAUcVg1XzasoD8ZdimBa5TWjeX5Mu25wcUVElQQ
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      this.m$$NBSTv5ONSuwsT2rNNZwFgep5bIHs6Zo0z6T1NHuIY5OnnmUiwJlFC1nf1JrAUcVg1XzasoD8ZdimBa5TWjeX5Mu25wcUVElQQ
         .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(
            m$$KrIBfGyoWRj8k870kaOo19vF6p5WGq9KwxsshIGMqTz2pM6F9SltbXoElvdz8gFwYtD16Zn5TUs9sRM4JwbVb1bqVg34wNYf8.m$$HisUnejRcK4V042GBMyJK069XegM6QWTm1MsG4i880E55A5OETWwZkBjpNTKwCvn4tyNx9839qYK9zXUURuisH5qzTnh2lyIt(
               2125935461
            ),
            612736200
         );
      if (m$$KrIBfGyoWRj8k870kaOo19vF6p5WGq9KwxsshIGMqTz2pM6F9SltbXoElvdz8gFwYtD16Zn5TUs9sRM4JwbVb1bqVg34wNYf8.m$$HisUnejRcK4V042GBMyJK069XegM6QWTm1MsG4i880E55A5OETWwZkBjpNTKwCvn4tyNx9839qYK9zXUURuisH5qzTnh2lyIt(
            2125935461
         )
         || var12 > 0.1) {
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var5,
               m$$KrIBfGyoWRj8k870kaOo19vF6p5WGq9KwxsshIGMqTz2pM6F9SltbXoElvdz8gFwYtD16Zn5TUs9sRM4JwbVb1bqVg34wNYf8.m$$H0jxoBmvnCjwQQLq41YvdiHdfd3LDIBy9edaDQlHo2DKwJyxyz5wjzD0s8lt5beoGzvoUKJtPW1QdHktLJ6DCTzQCmHPNGR1B(
                  -1760989065
               ),
               m$$KrIBfGyoWRj8k870kaOo19vF6p5WGq9KwxsshIGMqTz2pM6F9SltbXoElvdz8gFwYtD16Zn5TUs9sRM4JwbVb1bqVg34wNYf8.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(
                     -263477109
                  )
                  + 10.0F
                     * (1.0F - var12)
                     * m$$KrIBfGyoWRj8k870kaOo19vF6p5WGq9KwxsshIGMqTz2pM6F9SltbXoElvdz8gFwYtD16Zn5TUs9sRM4JwbVb1bqVg34wNYf8.m$$n7F1kpL3GaD6jyzif00NU5g9fHUFoMjIhOASmNRNCykupqDbtQ1zVlO0azNozdaTHDVfIei3PchLUc87cewZWveyPGNIlOViU(
                        1887531712
                     ),
               m$$KrIBfGyoWRj8k870kaOo19vF6p5WGq9KwxsshIGMqTz2pM6F9SltbXoElvdz8gFwYtD16Zn5TUs9sRM4JwbVb1bqVg34wNYf8.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(
                  -539519108
               ),
               MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                  Color.white, (int)(var12 * 255.0F)
               )
            );
      }

      super.render(var1, var2, var3, var4);
      if (this.m$$4JT1hNrnkS1f3w6V9uAMtr4yyuZiygn5M4QwHJqGOQYAKkx6b7HcvDxO56gRilcYKkqA8Q89LaTKFROO4Ur0tVLqSCr1ktr1p) {
         this.m$$gOLFcdPw5X3OgJqaKEXI9coM5ff2evpAby52jR4nI7kqNbunEh5iRB5DqJJPK5mEVMHXFsNufFD55spbRM1X4NPU7uwHLvr99(-772928890);
         this.m$$4JT1hNrnkS1f3w6V9uAMtr4yyuZiygn5M4QwHJqGOQYAKkx6b7HcvDxO56gRilcYKkqA8Q89LaTKFROO4Ur0tVLqSCr1ktr1p = false;
      }
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2) {
      MioType0591 var3 = null;

      for (MioType0660 var5 : ((java.util.List<me.mioclient.MioType0660>) (java.util.List) (m$$KnPJsTZMU1AmfAV6SCg8Z0wxi3WORNcnHjNpOVrwNcRC4aREsvOMGktmTKVons2gCWaVEQU0xIe2xuMq8AzJ8AHZ8iIClPDAn))) {
         for (int var6 = var5.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149).size() - 1;
            var6 >= 0;
            var6--
         ) {
            MioType0883 var7 = (MioType0883)var5.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(
                  -648181149
               )
               .get(var6);
            if (var7.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J()
               && var3 == null
               && var7.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1.x(), var1.y())
               && !(
                  var7 instanceof MioType1372 var8
                     && var8.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(
                        var1.x(), var1.y(), -808444648
                     )
               )) {
               if (var1.button() == 0) {
                  var3 = new MioType0591(
                     var5.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(-966077260), var7
                  );
                  this.m$$hCKYhWNebkj9Ewou1YRjq3BmbBdukxrnZW1693drkIIcBeJJnJFfipKY3b2eBYw7RDo6xTGIl1E1IvFx605BYVTtsgl2tRdBm = (int)(
                     var1.x() - var7.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
                  );
                  this.m$$m8t6SMj7ORmUoXocba6P5DWBvZKh7UCvLpSJ8uc9TlQSEY0ZJIH3NenzyCUyPPu1uZprdwvG4mg6Xc5XFR120A4iyzgnpFt61 = (int)(
                     var1.y() - var7.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
                  );
                  this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K = true;
                  var7.m$$yx5gbWwuo07MenGjvRbVFVeyyJWSFj2AfIJHZbr6MJMwECx5ptttnwDfzsiRb8rqlhBdVpri2PcHIIJQrbexxt7GCjOTmf8UP(true);
                  var7.m$$IPXPMjwOBIfY1pfBPv44QkipXv1ZbT6uCA6APd97jMjHH3yDVA3cuwppjaiajDrL80VbidRa3mvn5wz2jMMWc6VpmZW1D32ci();
               } else if (var1.button() == 1) {
                  MioType0074 var9 = ((me.mioclient.MioType0074) (java.lang.Object) (this.m$$HrinA34REYPAuDTEz9WM9smyt7488wI98WswRD9ROwQB1q2P735JySY4hr3UFKDscyc6ZXXfAvXENs74vhXZTWK3nhjnxqeP6
                     .m$$h0SdOE7mXtT5fPqyaqnKf8hzuUng9pWnjFlh6wW1lysKtYIvIAWO0yBt2va8HUOcFCQDXhMjF5v0wZtS0c96QVNa4K9IibbcG(512729065)
                     .stream()
                     .map(MioType0074.class::cast)
                     .filter(
                        ((java.util.function.Predicate<me.mioclient.MioType0074>) (var1x -> var1x.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k(306892477)
                           == var7.m$$W5pPv7dyALJWbvmFvCCtxKUcwaH67TCZ96KKVfMKSOzEDdwSGH3AfHUCoZYcUBXW2MsFj4d76fXAyoZeJFXqt7dHOaWDKk8i4()))
                     )
                     .findFirst()
                     .orElseThrow()));
                  var9.m$$qqmQveVuDAXeRbksb9UJI7ZhJXUuCJeOd6zWw9dncuOJBzLqIU3oYr6fJ45WaKGZY12TnE8XRCGMay61p8jjBNNHYvOOniQyY(148902297);
               }
            }
         }
      }

      if (var3 != null) {
         this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               (MioEnum1753)var3.m$$qw9JdPSE45NAIieSzMnXIlD6bKVhlc2zo5LDJw8fcBZNNGfpk4QRb3d5yPWYD1dxQWEgtoF7GjnyNw2M3q0JF3mWCMpxsjyqq(1444804765)
            )
            .m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149)
            .remove(var3.m$$GO1O07yT9TmkpzNb27Kq8FlU9IQVdm6AoI9obAbncSgR8gFa5JsbnlKRPi8tejQXesCg5Xy5FkHJjQFLH18CsFJtx4jwdksFA(1585873783));
         this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum1753.NONE)
            .m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149)
            .addLast((MioType0883)var3.m$$GO1O07yT9TmkpzNb27Kq8FlU9IQVdm6AoI9obAbncSgR8gFa5JsbnlKRPi8tejQXesCg5Xy5FkHJjQFLH18CsFJtx4jwdksFA(1585873783));
         ((MioType0883)var3.m$$GO1O07yT9TmkpzNb27Kq8FlU9IQVdm6AoI9obAbncSgR8gFa5JsbnlKRPi8tejQXesCg5Xy5FkHJjQFLH18CsFJtx4jwdksFA(1585873783))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1753.NONE);
      } else {
         this.m$$UVwbkXxDRwwco7IunNIzcqkHAElG2XmMqqMP4OyVvHf0unqtZyA21PMTAjOMCy3xZEvGCpFtHiXXzM7BTD7iUdcTg7B3WUVvM
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1.x(), var1.y(), var1.button());
      }

      return super.mouseClicked(var1, var2);
   }

   @Override
   public boolean mouseReleased(Click var1) {
      this.m$$UVwbkXxDRwwco7IunNIzcqkHAElG2XmMqqMP4OyVvHf0unqtZyA21PMTAjOMCy3xZEvGCpFtHiXXzM7BTD7iUdcTg7B3WUVvM
         .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1.x(), var1.y(), var1.button(), 2145781211);
      boolean var2 = super.mouseReleased(var1);
      if (this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K) {
         this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K = false;
         MioType0660 var3 = this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum1753.NONE);
         MioType0883 var4 = (MioType0883)var3.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149)
            .getLast();
         var4.m$$yx5gbWwuo07MenGjvRbVFVeyyJWSFj2AfIJHZbr6MJMwECx5ptttnwDfzsiRb8rqlhBdVpri2PcHIIJQrbexxt7GCjOTmf8UP(false);
         var3.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149).remove(var4);
         int var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth();
         int var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight();
         var4.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var5, var6, 5.0F);

         for (MioType0660 var8 : ((java.util.List<me.mioclient.MioType0660>) (java.util.List) (m$$KnPJsTZMU1AmfAV6SCg8Z0wxi3WORNcnHjNpOVrwNcRC4aREsvOMGktmTKVons2gCWaVEQU0xIe2xuMq8AzJ8AHZ8iIClPDAn))) {
            for (MioType0883 var10 : ((java.util.List<me.mioclient.MioType0883>) (java.util.List) (var8.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149)))) {
               if (var10.m$$HQejc0N44zxvbXdSpcTT4yWXyJWjudx9afQsHgzS4OFogUqZBW5yDZMBlznozpcCoObYBCH9qVeFHmJEmzyVbuZIp89IWNKFK()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var4.m$$HQejc0N44zxvbXdSpcTT4yWXyJWjudx9afQsHgzS4OFogUqZBW5yDZMBlznozpcCoObYBCH9qVeFHmJEmzyVbuZIp89IWNKFK()
                  )) {
                  this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                        var8.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(-966077260)
                     )
                     .m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149)
                     .addLast(var4);
                  var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var8.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(-966077260)
                  );
                  return true;
               }
            }
         }

         for (MioEnum1753 var14 : MioEnum1753.values()) {
            if (var14.m$$HQejc0N44zxvbXdSpcTT4yWXyJWjudx9afQsHgzS4OFogUqZBW5yDZMBlznozpcCoObYBCH9qVeFHmJEmzyVbuZIp89IWNKFK()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var4.m$$HQejc0N44zxvbXdSpcTT4yWXyJWjudx9afQsHgzS4OFogUqZBW5yDZMBlznozpcCoObYBCH9qVeFHmJEmzyVbuZIp89IWNKFK()
                     .m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(5.0F, -315380106)
               )) {
               this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14)
                  .m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149)
                  .addLast(var4);
               var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14);
               return true;
            }
         }
      }

      return var2;
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      boolean var2 = false;

      for (MioType0051 var4 : ((java.util.ArrayList<me.mioclient.MioType0051>) (java.util.ArrayList) (this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57))) {
         if (var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            this.m$$62HT9UxdEegeZDRBwrwlFBfix6jdQ1QholbQy385urqToDduMYqlxvHsP5PH3kcC5otFY6tZNA5YJ9p0sqwJ4aKPBW4ab6Jw0,
            this.m$$pEBpTVIgv1ZCeQlO3nwQWDAAf0DYCrDsVMgu6CD1JeGgIpsM27ecsAl6m5vakqCVaWnUu2wuKVr8sb3A0tyIW4dXunEQA1T0p
         )) {
            var2 = true;
            break;
         }
      }

      if (!var2) {
         MioType0883 var5 = this.m$$XQhJLQSaNFKfN4LFX1UDqclK7feN4pjTpFblS7uMGb2GGYzh6S79qMHWMT6lzWnj31R2DY7vme0XnOTNW2Zi7SOb5DI9fFYhw(606423271);
         MioType1516 var6 = this.m$$ezbbQ8Rm8ZTNml9q5lbGNsaVT54X0OVl15zj7hIxWJHl5pnNOASMtiv4N3TLcYdJuH5zkRyP4XV4PwYSJH6lJ420W7kOkFVXH(var1.key(), -1555314902);
         if (var6 != null && var5 != null && var5.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J()) {
            var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               var5.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
                  + var6.m$$toUJdJgnDW8v8sRPpCqM8GloTcCbqikr7fAT5gUCwr7l4o8PIc1bXtjwTgvvB2aLelHbs0t1TbFynzp7ftPWuQC8YiVuT1cDY(-1498914870),
               true
            );
            var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
               var5.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
                  + var6.m$$uL4sbhUoP6v5C4eXE3NGHZN85Cm8jBMAp57TFOTB5vamNnqGGoBavSkPkuQgvo8XR7D5MKfGhJvurrxiZWhyJSrMtkc0Y1fiq(-437206623),
               true
            );
            var5.m$$MtgvfKjfYH2u82oBUd3C0A3l1DQMUbjPLhREOF1hE5rtzYCdcYHrcPFjGv7sNcIfLuOQOU9mSk26NE2c8DcOIq97orI1diFWs();
         } else {
            switch (var1.key()) {
               case 73:
                  if (!(
                     MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(-264121043)
                        .m$$nL58P0XKKKA4hBHMKwBq3pJDEFieCjbx0L8MjxWfSCp4QUQ57EiKbpVPa0fMrJS4ePmlM4WL3teq4mrvX1yB1YSsWmEwnBUtI(1965474447) instanceof MioType1578
                  )) {
                     this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        MioEnum1753.BOTTOM_LEFT, MioEnum1753.BOTTOM_RIGHT
                     );
                     this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        MioEnum1753.TOP_LEFT, MioEnum1753.TOP_RIGHT
                     );
                     this.m$$MtgvfKjfYH2u82oBUd3C0A3l1DQMUbjPLhREOF1hE5rtzYCdcYHrcPFjGv7sNcIfLuOQOU9mSk26NE2c8DcOIq97orI1diFWs(-908478991);
                  }
                  break;
               case 259:
               case 261:
                  if (var5 != null && var5.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J()) {
                     var5.m$$W5pPv7dyALJWbvmFvCCtxKUcwaH67TCZ96KKVfMKSOzEDdwSGH3AfHUCoZYcUBXW2MsFj4d76fXAyoZeJFXqt7dHOaWDKk8i4()
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(false);
                  }
            }
         }
      }

      return super.keyPressed(var1);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return super.mouseScrolled(var1, var3, var5, var7);
   }

   @Override
   public void close() {
      super.close();
      if (this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K) {
         ((MioType0883)this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum1753.NONE)
               .m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149)
               .getLast())
            .m$$yx5gbWwuo07MenGjvRbVFVeyyJWSFj2AfIJHZbr6MJMwECx5ptttnwDfzsiRb8rqlhBdVpri2PcHIIJQrbexxt7GCjOTmf8UP(false);
         this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K = false;
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1753 var1, MioType0883 var2) {
      this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1)
         .m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149)
         .add(var2);
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0883 var1) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1753.NONE, var1);
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0883 var1, int var2) {
      for (MioType0660 var4 : ((java.util.List<me.mioclient.MioType0660>) (java.util.List) (this.m$$6ZKfz0R1vAFaoxDquPLfO17DIUsQXogSK0wALpZTuBbniWANECdWHO2omLbnjdQ0mBRT7RE4svv2kI9YUTOiYMhwnnWsO6UqG(
         (int)(-599414145L ^ var2 >>> 8)
      )))) {
         if (var4.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(
               ((-681162885 + var2 >>> 15 | -681162885 + var2 << 17) ^ var2 >>> 4) - protectionSeed
            )
            .remove(var1)) {
            return;
         }
      }
   }

   public List m$$6ZKfz0R1vAFaoxDquPLfO17DIUsQXogSK0wALpZTuBbniWANECdWHO2omLbnjdQ0mBRT7RE4svv2kI9YUTOiYMhwnnWsO6UqG(int var1) {
      return m$$KnPJsTZMU1AmfAV6SCg8Z0wxi3WORNcnHjNpOVrwNcRC4aREsvOMGktmTKVons2gCWaVEQU0xIe2xuMq8AzJ8AHZ8iIClPDAn;
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      MatrixStack var1, double var2, double var4, int var6
   ) {
      if (!(Boolean)((HUDModule)NativeBridge.module(HUDModule.class))
         .m$$GlddiBCu1lrKUgLrYvsJdiVqsNVfTgyvFC5SlQXESKJ7GWqUnYco0c7L7itaw91bRtTPeP4Oynxlxk8vS7qpGVWk1Ja9HjjqS
         .getValue()) {
         this.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
            var1, var2, var4, ((296288877 + var6 >>> 5 | 296288877 + var6 << 27) ^ var6 >>> 8) - protectionSeed
         );
      } else {
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         MioType1010.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
            ((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$q3LP3uwL0SCQe3PCHGAgDG496CAX5eGki7pZUPmu022ciBoHLlyHAYXrq3Q3yQToMl9xozUD9P7fekA8yveaSudh3aib4CHyj(
                  ((1616937853 - (protectionSeed ^ var6) ^ var6 + 31) >>> 13 | (1616937853 - (protectionSeed ^ var6) ^ var6 + 31) << 19) ^ -684487906
               ),
            ((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$MwuSgcDc4OMXrP49zYWqSy7czN3JDORd7me6QkG5SgVrvIVYDdMArQLfrSnMG9tjeGhgQmGD8paZQCaTQUb6T2sJsPzG3aMwB(
                  (1125143120 ^ var6 >>> 4) - -1557015608 ^ protectionSeed & var6
               ),
            Float.intBitsToFloat((1106822124 - (protectionSeed & ~var6) ^ ~var6) - (protectionSeed & var6)),
            Float.intBitsToFloat((1073191002 ^ protectionSeed & var6) - (protectionSeed ^ var6) ^ (protectionSeed | var6))
         );
         MioType1010.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(() -> {
            this.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var1, var2, var4, -1732372098);
            MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         }, Color.black);
         MioType1010.m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06("glowy");
         MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r,
            MioType1757.m$$WY7CeWXVaTYG6HQcBizbeIvJ3yO07cEg9dkJPvzjz8n096gjA5hgRPv0TuEhLbqtkypiVPa16kZC7I8W5v9HdZJe4rsLweAzO
         );
      }
   }

   public void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
      MatrixStack var1, double var2, double var4, int var6
   ) {
      for (MioType0660 var8 : ((java.util.List<me.mioclient.MioType0660>) (java.util.List) (this.m$$6ZKfz0R1vAFaoxDquPLfO17DIUsQXogSK0wALpZTuBbniWANECdWHO2omLbnjdQ0mBRT7RE4svv2kI9YUTOiYMhwnnWsO6UqG(
         (-472288079 + (~var6 & protectionSeed) ^ var6 >>> 3) - 1557015604
      )))) {
         var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
      }

      if (this.m$$1mLB1PzhEoxgI6T8x3nr3r9g0dgtZzBr2tEERgwNxts8BmMiBPzYSWjHdyYUo73PAqYCoF3SMzoMVJxDTA5PLOdcisnOg8OHs) {
         for (MioType0660 var12 : ((java.util.List<me.mioclient.MioType0660>) (java.util.List) (m$$KnPJsTZMU1AmfAV6SCg8Z0wxi3WORNcnHjNpOVrwNcRC4aREsvOMGktmTKVons2gCWaVEQU0xIe2xuMq8AzJ8AHZ8iIClPDAn))) {
            for (MioType0883 var10 : ((java.util.List<me.mioclient.MioType0883>) (java.util.List) (var12.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(
               ((-1474344253 - (protectionSeed ^ var6) ^ var6 + 31) >>> 13 | (-1474344253 - (protectionSeed ^ var6) ^ var6 + 31) << 19) ^ -684487906
            )))) {
               var10.m$$MtgvfKjfYH2u82oBUd3C0A3l1DQMUbjPLhREOF1hE5rtzYCdcYHrcPFjGv7sNcIfLuOQOU9mSk26NE2c8DcOIq97orI1diFWs();
            }
         }

         this.m$$1mLB1PzhEoxgI6T8x3nr3r9g0dgtZzBr2tEERgwNxts8BmMiBPzYSWjHdyYUo73PAqYCoF3SMzoMVJxDTA5PLOdcisnOg8OHs = false;
      }
   }

   public MioType0660 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum1753 var1) {
      for (MioType0660 var3 : ((java.util.List<me.mioclient.MioType0660>) (java.util.List) (this.m$$6ZKfz0R1vAFaoxDquPLfO17DIUsQXogSK0wALpZTuBbniWANECdWHO2omLbnjdQ0mBRT7RE4svv2kI9YUTOiYMhwnnWsO6UqG(-587265687)))) {
         if (var3.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(-966077260) == var1) {
            return var3;
         }
      }

      return null;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      DrawContext var1, MatrixStack var2, MioType0883 var3, float[] var4
   ) {
      float var5 = var1.getScaledWindowWidth();
      float var6 = var1.getScaledWindowHeight();
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var2,
         var3,
         var4[0],
         var5,
         ((HUDModule)NativeBridge.module(HUDModule.class))
            .m$$vpncm1fJaHXcphveMiWCteDLuBPveWoCMyAqGvWylZD7dPf168YCKeQTsAstFyjtusUzoGZtxFVVI0KMrtRREgiDBrG6Hv9Qy(1175070475),
         true
      );
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var2,
         var3,
         var4[1],
         var6,
         ((HUDModule)NativeBridge.module(HUDModule.class))
            .m$$RWSmMUJWOiq9IzOqAfj51hRLl5Vgq6REYJFBUyeTPwmRckDjFTKKTHiskAaSDSkOCpSMZRpfbgfa4R2RU2bDuKfdRuXskE1mx(-1740968102),
         false
      );
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, MioType0883 var2, float var3, float var4, float var5, boolean var6
   ) {
      float var7 = var6
         ? var2.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
         : var2.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK();
      float var8 = var4 / 2.0F;
      float var9;
      if (Math.abs(var7 + var3 / 2.0F - var8) <= 5.0F) {
         var9 = var8 - var3 / 2.0F;
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var9 - 0.5F, var6);
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var9 + var3, var6);
      } else if (Math.abs(var7 - var5) <= 5.0F) {
         var9 = var5;
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var9 - 0.5F, var6);
      } else {
         if (!(Math.abs(var7 + var3 - (var4 - var5)) <= 5.0F)) {
            return;
         }

         var9 = var4 - var5 - var3;
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var9 + var3, var6);
      }

      if (var6) {
         var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var9, true);
      } else {
         var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9, true);
      }
   }

   private void m$$gOLFcdPw5X3OgJqaKEXI9coM5ff2evpAby52jR4nI7kqNbunEh5iRB5DqJJPK5mEVMHXFsNufFD55spbRM1X4NPU7uwHLvr99(int var1) {
      MioType0051 var2 = (MioType0051)this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.getFirst();
      int var3 = var2.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo();
      int var4 = var2.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
      int var5 = (int)(
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth()
               / Float.intBitsToFloat((1090519550 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216)
            - var3 * Float.intBitsToFloat((1052770814 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216)
      );
      int var6 = (int)(
         (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight() - var4)
            / Float.intBitsToFloat((int)(1087499786L ^ var1 >>> 8))
      );
      var2.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(
         var5, 1303147671 - (684487922 | var1) ^ var1 >>> 1
      );
      var2.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(
         var6, (-774131885 ^ var1 >>> 4) - -1557015608 ^ protectionSeed & var1
      );
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1753 var1, MioEnum1753 var2) {
      MioType0660 var3 = this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1);
      MioType0660 var4 = this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
      ArrayList var5 = new ArrayList(var3.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149));
      var3.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149).clear();

      for (MioType0883 var7 : ((java.util.List<me.mioclient.MioType0883>) (java.util.List) (var4.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149)))) {
         var3.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149).add(var7);
      }

      var4.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149).clear();

      for (MioType0883 var9 : ((java.util.ArrayList<me.mioclient.MioType0883>) (java.util.ArrayList) (var5))) {
         var4.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(-648181149).add(var9);
      }
   }

   private MioType0883 m$$XQhJLQSaNFKfN4LFX1UDqclK7feN4pjTpFblS7uMGb2GGYzh6S79qMHWMT6lzWnj31R2DY7vme0XnOTNW2Zi7SOb5DI9fFYhw(int var1) {
      for (MioType0660 var3 : ((java.util.List<me.mioclient.MioType0660>) (java.util.List) (m$$KnPJsTZMU1AmfAV6SCg8Z0wxi3WORNcnHjNpOVrwNcRC4aREsvOMGktmTKVons2gCWaVEQU0xIe2xuMq8AzJ8AHZ8iIClPDAn))) {
         for (MioType0883 var5 : ((java.util.List<me.mioclient.MioType0883>) (java.util.List) (var3.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(
            (1604099203 + (~var1 & protectionSeed) ^ var1 >>> 3) - 1557015604
         )))) {
            if (var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               this.m$$62HT9UxdEegeZDRBwrwlFBfix6jdQ1QholbQy385urqToDduMYqlxvHsP5PH3kcC5otFY6tZNA5YJ9p0sqwJ4aKPBW4ab6Jw0,
               this.m$$pEBpTVIgv1ZCeQlO3nwQWDAAf0DYCrDsVMgu6CD1JeGgIpsM27ecsAl6m5vakqCVaWnUu2wuKVr8sb3A0tyIW4dXunEQA1T0p
            )) {
               return var5;
            }
         }
      }

      return null;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, double var2, boolean var4
   ) {
      int var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth();
      int var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight();
      float var7 = (float)var2;
      if (var4) {
         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1, var7, 0.0F, var7 + 0.5F, var6, Color.yellow
         );
      } else {
         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1, 0.0F, var7, var5, var7 + 0.5F, Color.yellow
         );
      }
   }

   public void m$$MtgvfKjfYH2u82oBUd3C0A3l1DQMUbjPLhREOF1hE5rtzYCdcYHrcPFjGv7sNcIfLuOQOU9mSk26NE2c8DcOIq97orI1diFWs(int var1) {
      this.m$$1mLB1PzhEoxgI6T8x3nr3r9g0dgtZzBr2tEERgwNxts8BmMiBPzYSWjHdyYUo73PAqYCoF3SMzoMVJxDTA5PLOdcisnOg8OHs = true;
   }

   @Override
   public void m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(MatrixStack var1) {
   }

   @Override
   protected boolean m$$tvEnY3BvD4sqD45qmHClaci3rfsJkg8iaI47FwxyZcZnM6IeKkzyUxomDuZOwMPh0n1vZjTeXsJfNKaEkcmQVoNJKXMo8nHUi() {
      return false;
   }

   private MioType1516 m$$ezbbQ8Rm8ZTNml9q5lbGNsaVT54X0OVl15zj7hIxWJHl5pnNOASMtiv4N3TLcYdJuH5zkRyP4XV4PwYSJH6lJ420W7kOkFVXH(int var1, int var2) {
      return switch (var1) {
         case 262 -> new MioType1516(1, 0);
         case 263 -> new MioType1516(-1, 0);
         case 264 -> new MioType1516(0, 1);
         case 265 -> new MioType1516(0, -1);
         default -> null;
      };
   }
}
