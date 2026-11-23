package me.mioclient;

import java.util.function.Consumer;
import me.mioclient.mixin.MioContract1951;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.DrawnTextConsumer.Transformation;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.DrawContext.HoverType;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.math.ColorHelper;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;

public class MioType0771 implements Consumer, DrawnTextConsumer {
   private static FontsModule m$$mi5HQh4JYNMf9b2m1zkbJPh4KVqqQMgqVly7wBV3PH4wJbkuFeuxhkgbzXnJZxakkiqoG8B1pfMFj73JmDHziGDbplvwCTF3J;
   public static boolean m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh = false;
   private Transformation m$$TNNddYYBVVLbWOHBOuM7kCnSGNk1dWJWzM1IinCme4ERkLu3FEY2VDjt12Hmz0PDPB27H4H34ZLHNqxsqndX8Yw9D6OZNTInt;
   private final MioContract1951 m$$0UtvQGSLqXLQ4yFcNEAYERZTZZ1afQCbbHfS9r1r17lSHqBLGK95h2yDzBN8OUAr0QSIhYkMFFjPaitb7SYSVDT6hd3PUtA8Z;
   private final HoverType m$$Q4bV8Ig80DCpf8keIDbnBILZ7SyNnO1ZpXdcmyutY4lsNZJZUSAtHxVjHp2YPldWbrXda2vqUUijHDqYuUVrvQBrIp6Elq4pg;
   private final Consumer m$$bzAS6iPeY4GG1a3c06vW7ExodgAeiCA5nfBXEvpYQzFEoh1zUfNddGPaclRiaBBYntRUFd26IxPiC1irVKNDI96UHzvaptU3c;
   private static int protectionSeed = -466631969;

   public MioType0771(Transformation var1, DrawContext var2, HoverType var3, Consumer var4) {
      this.m$$TNNddYYBVVLbWOHBOuM7kCnSGNk1dWJWzM1IinCme4ERkLu3FEY2VDjt12Hmz0PDPB27H4H34ZLHNqxsqndX8Yw9D6OZNTInt = var1;
      this.m$$0UtvQGSLqXLQ4yFcNEAYERZTZZ1afQCbbHfS9r1r17lSHqBLGK95h2yDzBN8OUAr0QSIhYkMFFjPaitb7SYSVDT6hd3PUtA8Z = (MioContract1951)var2;
      this.m$$Q4bV8Ig80DCpf8keIDbnBILZ7SyNnO1ZpXdcmyutY4lsNZJZUSAtHxVjHp2YPldWbrXda2vqUUijHDqYuUVrvQBrIp6Elq4pg = var3;
      this.m$$bzAS6iPeY4GG1a3c06vW7ExodgAeiCA5nfBXEvpYQzFEoh1zUfNddGPaclRiaBBYntRUFd26IxPiC1irVKNDI96UHzvaptU3c = var4;
   }

   public Transformation getTransformation() {
      return this.m$$TNNddYYBVVLbWOHBOuM7kCnSGNk1dWJWzM1IinCme4ERkLu3FEY2VDjt12Hmz0PDPB27H4H34ZLHNqxsqndX8Yw9D6OZNTInt;
   }

   public void setTransformation(Transformation var1) {
      this.m$$TNNddYYBVVLbWOHBOuM7kCnSGNk1dWJWzM1IinCme4ERkLu3FEY2VDjt12Hmz0PDPB27H4H34ZLHNqxsqndX8Yw9D6OZNTInt = var1;
   }

   public void m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(Style var1, int var2) {
      if (this.m$$Q4bV8Ig80DCpf8keIDbnBILZ7SyNnO1ZpXdcmyutY4lsNZJZUSAtHxVjHp2YPldWbrXda2vqUUijHDqYuUVrvQBrIp6Elq4pg.tooltip && var1.getHoverEvent() != null) {
         this.m$$0UtvQGSLqXLQ4yFcNEAYERZTZZ1afQCbbHfS9r1r17lSHqBLGK95h2yDzBN8OUAr0QSIhYkMFFjPaitb7SYSVDT6hd3PUtA8Z.mio$hoverStyle(var1);
      }

      if (this.m$$Q4bV8Ig80DCpf8keIDbnBILZ7SyNnO1ZpXdcmyutY4lsNZJZUSAtHxVjHp2YPldWbrXda2vqUUijHDqYuUVrvQBrIp6Elq4pg.cursor && var1.getClickEvent() != null) {
         this.m$$0UtvQGSLqXLQ4yFcNEAYERZTZZ1afQCbbHfS9r1r17lSHqBLGK95h2yDzBN8OUAr0QSIhYkMFFjPaitb7SYSVDT6hd3PUtA8Z.mio$clickStyle(var1);
      }

      if (this.m$$bzAS6iPeY4GG1a3c06vW7ExodgAeiCA5nfBXEvpYQzFEoh1zUfNddGPaclRiaBBYntRUFd26IxPiC1irVKNDI96UHzvaptU3c != null) {
         this.m$$bzAS6iPeY4GG1a3c06vW7ExodgAeiCA5nfBXEvpYQzFEoh1zUfNddGPaclRiaBBYntRUFd26IxPiC1irVKNDI96UHzvaptU3c.accept(var1);
      }
   }

   public void text(Alignment var1, int var2, int var3, Transformation var4, OrderedText var5) {
      boolean var6 = this.m$$Q4bV8Ig80DCpf8keIDbnBILZ7SyNnO1ZpXdcmyutY4lsNZJZUSAtHxVjHp2YPldWbrXda2vqUUijHDqYuUVrvQBrIp6Elq4pg.cursor
         || this.m$$Q4bV8Ig80DCpf8keIDbnBILZ7SyNnO1ZpXdcmyutY4lsNZJZUSAtHxVjHp2YPldWbrXda2vqUUijHDqYuUVrvQBrIp6Elq4pg.tooltip
         || this.m$$bzAS6iPeY4GG1a3c06vW7ExodgAeiCA5nfBXEvpYQzFEoh1zUfNddGPaclRiaBBYntRUFd26IxPiC1irVKNDI96UHzvaptU3c != null;
      float var7 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var5);
      float var8 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
      float var9 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
      if (var6) {
         float var10 = this.m$$0UtvQGSLqXLQ4yFcNEAYERZTZZ1afQCbbHfS9r1r17lSHqBLGK95h2yDzBN8OUAr0QSIhYkMFFjPaitb7SYSVDT6hd3PUtA8Z.mio$mouseX();
         float var11 = this.m$$0UtvQGSLqXLQ4yFcNEAYERZTZZ1afQCbbHfS9r1r17lSHqBLGK95h2yDzBN8OUAr0QSIhYkMFFjPaitb7SYSVDT6hd3PUtA8Z.mio$mouseY();
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var5, var10, var11, var7, var3, var8, var9, var4, this
         );
      }

      if (ColorHelper.channelFromFloat(var4.opacity()) != 0) {
         int var12 = ColorHelper.withAlpha(var4.opacity(), -1);
         ((FontsModule)NativeBridge.module(FontsModule.class))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4.pose(), var5, var7, var3, var12, true);
      }
   }

   static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      OrderedText var0, float var1, float var2, float var3, float var4, float var5, float var6, Transformation var7, Consumer var8
   ) {
      ScreenRect var9 = var7.scissor();
      if (var9 == null || !(var1 < var9.getLeft()) && !(var1 >= var9.getRight()) && !(var2 < var9.getTop()) && !(var2 >= var9.getBottom())) {
         Vector2f var10 = var7.pose().invert(new Matrix3x2f()).transformPosition(new Vector2f(var1, var2));
         if (m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var10.x(), var10.y(), var3, var4, var3 + var5, var4 + var6
         )) {
            float var11 = var10.x() - var3;
            float var12 = var10.y() - var4;
            if (!(var12 < 0.0F) && !(var12 >= var6)) {
               float[] var13 = new float[]{0.0F};
               var0.accept(
                  (var3x, var4x, var5x) -> {
                     float var6x = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           OrderedText.styled(var5x, Style.EMPTY)
                        );
                     if (var11 >= var13[0] && var11 < var13[0] + var6x) {
                        var8.accept(var4x);
                        return false;
                     } else {
                        var13[0] += var6x;
                        return true;
                     }
                  }
               );
            }
         }
      }
   }

   public void marqueedText(Text var1, int var2, int var3, int var4, int var5, int var6, Transformation var7) {
      int var8 = (int)MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1.asOrderedText());
      int var9 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
      this.marqueedText(var1, var2, var3, var4, var5, var6, var8, var9, var7);
   }

   private static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      float var0, float var1, float var2, float var3, float var4, float var5
   ) {
      return var0 >= var2 && var0 < var4 && var1 >= var3 && var1 < var5;
   }

   private static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Alignment var0, float var1, OrderedText var2
   ) {
      return switch (MioTypeEnumSwitches11.m$$QI2Fk6WBkjS3Um7Vr8tXTdoM9YLUuAYQkWwOsfSEouU2X86NDNj2bxLAXrKaPqN1sHTjlX4NfDlpZ6Hmn3EKPXRr20mYbTvoO[var0.ordinal()]) {
         case 1 -> var1;
         case 2 -> var1
            - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2)
               / 2.0F;
         case 3 -> var1
            - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2);
         default -> throw new MatchException(null, null);
      };
   }

   // $VF: synthetic method
   @Override
   public void accept(Object var1) {
      this.m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx((Style)var1, 1185846610);
   }

   public static class MioType0773 implements DrawnTextConsumer {
      private static final Transformation m$$hfTu9U3gz56ZMBKFoCzsvcL7hsj8D5AVwmRsODdFn3fojrZW0utg4Xae1FkYqvGfR983I4uKm2tp5qqY0fFCLe7rxCf7CRWte = new Transformation(
         new Matrix3x2f()
      );
      private final float m$$RCJJbqDCSqfOQ1WDaD07KyAddcGrvFpReKifSpED71Y1BLXoluBubonQgi4RHyam9uuKrWVzMC8nZHyOcp5o8sUrXpXUQTAjX;
      private final float m$$FKN8mN0gwXW4Ywc54OLdCtxSbXnRTst8tFcoGnjJUdxWKwGggHpVXFEDiN44mPz3gEDLVR1xgQkZlRRlpaYQBRdrb15wuWGyU;
      private final boolean m$$2zNJF8YHoRZxsI9khDby8KQkc9YUJXztEYDjlrup3pcqz87KMXiCXRqR7eXxLvKp6nnWczfvaCvn5dlAYYG4uWqQ4vPvHPp58;
      private Transformation m$$TNNddYYBVVLbWOHBOuM7kCnSGNk1dWJWzM1IinCme4ERkLu3FEY2VDjt12Hmz0PDPB27H4H34ZLHNqxsqndX8Yw9D6OZNTInt = m$$hfTu9U3gz56ZMBKFoCzsvcL7hsj8D5AVwmRsODdFn3fojrZW0utg4Xae1FkYqvGfR983I4uKm2tp5qqY0fFCLe7rxCf7CRWte;
      private Style m$$RcuvicmDletFQ8VS1aR1uBvfYK3FgdD3VzvEc7khWjkQVraGvVCZ93kqzEDsQhMtaDQCxH5Dzskga0MXRAHH4nr3xoLhcVawE;
      private final Consumer<Style> m$$3HHSSKbHYZO87ApSBXtda8OXeMSITZz44Mcd6oEI0hke9wJroPvG8i6DjSSwjpB3gaIaUEk3cToJfxvQQSwP1KVm0pr4nGIe2;
      private static int protectionSeed = 1826309219;

      public MioType0773(double var1, double var3, boolean var5) {
         this.m$$2zNJF8YHoRZxsI9khDby8KQkc9YUJXztEYDjlrup3pcqz87KMXiCXRqR7eXxLvKp6nnWczfvaCvn5dlAYYG4uWqQ4vPvHPp58 = var5;
         this.m$$3HHSSKbHYZO87ApSBXtda8OXeMSITZz44Mcd6oEI0hke9wJroPvG8i6DjSSwjpB3gaIaUEk3cToJfxvQQSwP1KVm0pr4nGIe2 = var1x -> {
            if (var1x.getClickEvent() != null
               || this.m$$2zNJF8YHoRZxsI9khDby8KQkc9YUJXztEYDjlrup3pcqz87KMXiCXRqR7eXxLvKp6nnWczfvaCvn5dlAYYG4uWqQ4vPvHPp58 && var1x.getInsertion() != null) {
               this.m$$RcuvicmDletFQ8VS1aR1uBvfYK3FgdD3VzvEc7khWjkQVraGvVCZ93kqzEDsQhMtaDQCxH5Dzskga0MXRAHH4nr3xoLhcVawE = var1x;
            }
         };
         this.m$$RCJJbqDCSqfOQ1WDaD07KyAddcGrvFpReKifSpED71Y1BLXoluBubonQgi4RHyam9uuKrWVzMC8nZHyOcp5o8sUrXpXUQTAjX = (float)var1;
         this.m$$FKN8mN0gwXW4Ywc54OLdCtxSbXnRTst8tFcoGnjJUdxWKwGggHpVXFEDiN44mPz3gEDLVR1xgQkZlRRlpaYQBRdrb15wuWGyU = (float)var3;
      }

      public Transformation getTransformation() {
         return this.m$$TNNddYYBVVLbWOHBOuM7kCnSGNk1dWJWzM1IinCme4ERkLu3FEY2VDjt12Hmz0PDPB27H4H34ZLHNqxsqndX8Yw9D6OZNTInt;
      }

      public void setTransformation(Transformation var1) {
         this.m$$TNNddYYBVVLbWOHBOuM7kCnSGNk1dWJWzM1IinCme4ERkLu3FEY2VDjt12Hmz0PDPB27H4H34ZLHNqxsqndX8Yw9D6OZNTInt = var1;
      }

      public void text(Alignment var1, int var2, int var3, Transformation var4, OrderedText var5) {
         float var6 = MioType0771.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var5);
         MioType0771.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var5,
            this.m$$RCJJbqDCSqfOQ1WDaD07KyAddcGrvFpReKifSpED71Y1BLXoluBubonQgi4RHyam9uuKrWVzMC8nZHyOcp5o8sUrXpXUQTAjX,
            this.m$$FKN8mN0gwXW4Ywc54OLdCtxSbXnRTst8tFcoGnjJUdxWKwGggHpVXFEDiN44mPz3gEDLVR1xgQkZlRRlpaYQBRdrb15wuWGyU,
            var6,
            var3,
            MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5),
            MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt(),
            var4,
            this.m$$3HHSSKbHYZO87ApSBXtda8OXeMSITZz44Mcd6oEI0hke9wJroPvG8i6DjSSwjpB3gaIaUEk3cToJfxvQQSwP1KVm0pr4nGIe2
         );
      }

      public void marqueedText(Text var1, int var2, int var3, int var4, int var5, int var6, Transformation var7) {
         int var8 = (int)MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1);
         int var9 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
         this.marqueedText(var1, var2, var3, var4, var5, var6, var8, var9, var7);
      }

      public Style m$$K8HzPqdZotaG9ppRrmqqtiYqkZN7DpjmlQtnvxrkvauNHcbWzCGi7MlQfDiQCfO2AovRvQdbRecW5ynyG0fzscdkRGcRR7vQi() {
         return this.m$$RcuvicmDletFQ8VS1aR1uBvfYK3FgdD3VzvEc7khWjkQVraGvVCZ93kqzEDsQhMtaDQCxH5Dzskga0MXRAHH4nr3xoLhcVawE;
      }
   }
}
