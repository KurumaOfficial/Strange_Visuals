package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import org.joml.Matrix4f;

public class MioType1577 extends MioType1014 {
   private static final Identifier m$$a3vMOguz4UA3a9GvwbETzbgoISlXagawJXELqcitpbMtXJHafeANpI9NIZxZHt59GVybywdQT9leo7F4gLSQQIkIBpU1uuvXR = Identifier.of(
      "mio", "textures/game/atlas.png"
   );
   private final MioEnum0921 m$$ofvbkf5ITtfBIrI3JUMvIpGPgrJ31ehIQvI9DHrImPoCzgKtt1L3PpCqAkLWHLRTJ2lZcshelTBhGdIbBuuIoMAQPbUK4D0gm;
   private MioType0404[][] m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7 = new MioType0404[this.m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(
         -1111659660
      )
      - 1][this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(-285952250)];
   private boolean m$$Dse2e8pXnlfeRsPpUPWd7LkQmC512yhbts1ciYdRoTxCcHIFzM1hWA77gCrneoFJAdevQt94e8R9p1QVWoSqHC9I5t1LX4qX3 = false;
   private boolean m$$tKYMiRaGlM0DxW2uvcsanYd48wOeBJAiIdxekkx4LxrWtGOT24u92NB2Nh1xWp4Dl0srIvJM9vvUUxe4fyKEdgnMM98CVRxaq = false;
   private long m$$AFyTbdSdysvpoCh1ymAF0lFzrfDqAxEngI9rJljs9O0oZvpThXwXWcPY7hmpvitXy8p6h7Su4V3eWzi9mxmtpATvws1kGvEVi = 0L;
   private int m$$spJfuuNgaTb2phJUEFTPWToyHDZfsxER55g1hCXTwK2fMOy9bBCsTqVoCeZQrxG336gyzqEkTGM4xQn6CcLGHXBZDJPVQHcZr = 0;
   private int m$$SkSNnBX5h9ch8XXOD3RKdK68vzWIRiwY8MxgrzK2eOLbe1vvC0dKPCTrrT7mBK47CmKOXpkQYlEKkgxHZrowcrvPLhd0zV4kC = 0;
   private static int protectionSeed = 943082432;

   public MioType1577(MioType0051 var1, MioEnum0921 var2) {
      super(
         var1,
         0,
         var2.m$$fvZZUGwu3lxgesHSTJY21DGgxWbrFZ1GwDYlJk799EPzFBLbhybxl71aAyActF3LvlLw8OuztvFgzgX5t0b8Fx3CfBOcJe4kn(),
         var2.m$$EkhduU1Nnc3GlypqtIzIjZhziw5qIJyVrbw7gpS46FUC1DFFnDEjfRlFczx3NxYGDbAzfbRkMFql86Dq379yu0bdk56tvgRuY()
      );
      this.m$$ofvbkf5ITtfBIrI3JUMvIpGPgrJ31ehIQvI9DHrImPoCzgKtt1L3PpCqAkLWHLRTJ2lZcshelTBhGdIbBuuIoMAQPbUK4D0gm = var2;
   }

   @Override
   protected void m$$Gj6dH3BAoGbVSZqUquycchyKxaIW7SWHRoZQuCiVGTzur56JLMteFGbD7JxsaqqLW20bvZpjwvnpVlvzbxzfSBXjRiESPaazc() {
      if (this.m$$AFyTbdSdysvpoCh1ymAF0lFzrfDqAxEngI9rJljs9O0oZvpThXwXWcPY7hmpvitXy8p6h7Su4V3eWzi9mxmtpATvws1kGvEVi >= 0L
         && System.currentTimeMillis() > this.m$$AFyTbdSdysvpoCh1ymAF0lFzrfDqAxEngI9rJljs9O0oZvpThXwXWcPY7hmpvitXy8p6h7Su4V3eWzi9mxmtpATvws1kGvEVi) {
         this.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(747660834);
      }

      if (!this.m$$CbTTF0ogGjgyRPkSv0sBeP1cmKkP2ZdV29sbOfDVa6qGcAmyC7A97yjR9sUYiULoySvu2lUOVSidp60aumyMJ4qwGr8ylNtXN(1545078864)
         && this.m$$Dse2e8pXnlfeRsPpUPWd7LkQmC512yhbts1ciYdRoTxCcHIFzM1hWA77gCrneoFJAdevQt94e8R9p1QVWoSqHC9I5t1LX4qX3) {
         this.m$$spJfuuNgaTb2phJUEFTPWToyHDZfsxER55g1hCXTwK2fMOy9bBCsTqVoCeZQrxG336gyzqEkTGM4xQn6CcLGHXBZDJPVQHcZr = Math.max(
            this.m$$spJfuuNgaTb2phJUEFTPWToyHDZfsxER55g1hCXTwK2fMOy9bBCsTqVoCeZQrxG336gyzqEkTGM4xQn6CcLGHXBZDJPVQHcZr - 1, 0
         );
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
      this.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var1, 1418750812);
      this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var2, var4);
      if (this.m$$tKYMiRaGlM0DxW2uvcsanYd48wOeBJAiIdxekkx4LxrWtGOT24u92NB2Nh1xWp4Dl0srIvJM9vvUUxe4fyKEdgnMM98CVRxaq) {
         this.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var1, -2132137241);
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
      if (this.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var1, var3, 340265181)) {
         MioEnum0921 var8 = MioEnum0921.values()[(
               this.m$$ofvbkf5ITtfBIrI3JUMvIpGPgrJ31ehIQvI9DHrImPoCzgKtt1L3PpCqAkLWHLRTJ2lZcshelTBhGdIbBuuIoMAQPbUK4D0gm.ordinal() + 1
            )
            % MioEnum0921.values().length];
         ((MioType0305)this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40())
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               MioEnum0487.MINESWEEPER,
               new MioType1577(this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40(), var8)
            );
      } else if (!this.m$$CbTTF0ogGjgyRPkSv0sBeP1cmKkP2ZdV29sbOfDVa6qGcAmyC7A97yjR9sUYiULoySvu2lUOVSidp60aumyMJ4qwGr8ylNtXN(1545078864)) {
         for (int var6 = 0;
            var6 < this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(-285952250);
            var6++
         ) {
            for (int var7 = 1;
               var7 < this.m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(-1111659660);
               var7++
            ) {
               if (this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7, var1, var3)) {
                  if (!this.m$$Dse2e8pXnlfeRsPpUPWd7LkQmC512yhbts1ciYdRoTxCcHIFzM1hWA77gCrneoFJAdevQt94e8R9p1QVWoSqHC9I5t1LX4qX3) {
                     this.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var7 - 1, var6, 436362561);
                  }

                  if (var5 == 0) {
                     this.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var7 - 1, var6);
                  } else if (var5 == 1) {
                     this.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var7 - 1, var6, -1207345998);
                  }
               }
            }
         }

         if (var5 == 0
            && this.m$$5o3M8jIdoOccqrkGwC0DhITsC00s3WKSAhhDG5y8uhHrYP5CkTbdPo6l7P1xkkEyexZAePRXIaCxRaHAmMUz2O5dBe6c1zWr3(-751399464)
            && !this.m$$CbTTF0ogGjgyRPkSv0sBeP1cmKkP2ZdV29sbOfDVa6qGcAmyC7A97yjR9sUYiULoySvu2lUOVSidp60aumyMJ4qwGr8ylNtXN(1545078864)) {
            this.m$$AFyTbdSdysvpoCh1ymAF0lFzrfDqAxEngI9rJljs9O0oZvpThXwXWcPY7hmpvitXy8p6h7Su4V3eWzi9mxmtpATvws1kGvEVi = System.currentTimeMillis() + 3000L;
            this.m$$tKYMiRaGlM0DxW2uvcsanYd48wOeBJAiIdxekkx4LxrWtGOT24u92NB2Nh1xWp4Dl0srIvJM9vvUUxe4fyKEdgnMM98CVRxaq = true;
         }
      }
   }

   @Override
   protected int m$$84pF6SZYwinPjBaKXNEQfEsdGMIFMNpDDmGuSV3aPM6MD3V8NbbDFbDb7YXXh7yczYbYKdnJoRjk0zO4UM0IUg5pjwsbivw18() {
      return 1000;
   }

   @Override
   public int m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() {
      return 8 * this.m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(-1111659660);
   }

   public int m$$RT6MCnsS01r7pcrKqxdwcowN66qULRK5BhwKlFBZmsaHVWHOLLETWAsaJxbZkUSfLplSAWoY8A808gvFahrOdjkB3HnFhGfoV(int var1) {
      return (
            ((1580563048 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var1) & 0xFF)
         )
         * this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(
            Integer.reverse((890397385 ^ var1 << 3) + 3683915 ^ var1) - protectionSeed
         );
   }

   private void m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(MatrixStack var1, int var2) {
      int var10002 = this.m$$spJfuuNgaTb2phJUEFTPWToyHDZfsxER55g1hCXTwK2fMOy9bBCsTqVoCeZQrxG336gyzqEkTGM4xQn6CcLGHXBZDJPVQHcZr;
      MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10002)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001"),
            this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .getX((1076405129 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2))
               + 1,
            this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                     .getY((977416578 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + Float.intBitsToFloat(
                  ((177237025 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (177237025 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 943082449
               ),
            Float.intBitsToFloat((207129902 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2)),
            Color.white
         );
      String var3 = String.valueOf(
         this.m$$ofvbkf5ITtfBIrI3JUMvIpGPgrJ31ehIQvI9DHrImPoCzgKtt1L3PpCqAkLWHLRTJ2lZcshelTBhGdIbBuuIoMAQPbUK4D0gm
               .m$$ve8w3zLVG1mf2G7Oi3Q5AuYD42PpfrJgxJczhcledVCxgBxTGLGGj5O0jtPWAMC0WUzQbZLCp71RgtsZ0vE1I3nRCxjBRgJJj()
            - this.m$$SkSNnBX5h9ch8XXOD3RKdK68vzWIRiwY8MxgrzK2eOLbe1vvC0dKPCTrrT7mBK47CmKOXpkQYlEKkgxHZrowcrvPLhd0zV4kC
      );
      float var4 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var3)
         * Float.intBitsToFloat((1271553596 ^ var2 >>> 4) - 522637564 ^ protectionSeed & var2);
      MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            var3,
            this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                     .getX((-1624989199 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0)
                  + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                     .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               - var4
               - this.m$$36DTeHqi7Gw6uDQYBjzuMLJFtNeMmvq00srnqnxSSopGFQjMm8oJrx5OYhBE4NOdmUD1pc5oDq9NJVjgXDR6lFCWK5BdROZaB(
                  ((302189262 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (302189262 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 943082449
               ),
            this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                     .getY((-379359383 + (~var2 & protectionSeed) ^ var2 >>> 3) - -522637568)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + Float.intBitsToFloat((1270749833 ^ var2 >>> 4) - 522637564 ^ protectionSeed & var2),
            Float.intBitsToFloat((1061998285 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0),
            Color.white
         );
      String var5 = this.m$$ofvbkf5ITtfBIrI3JUMvIpGPgrJ31ehIQvI9DHrImPoCzgKtt1L3PpCqAkLWHLRTJ2lZcshelTBhGdIbBuuIoMAQPbUK4D0gm.getName();
      var4 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var5)
         * Float.intBitsToFloat(
            (
                  (((787426603 ^ protectionSeed + var2) >>> 7 | (787426603 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                     | (((787426603 ^ protectionSeed + var2) >>> 7 | (787426603 ^ protectionSeed + var2) << 25) ^ var2) << 29
               )
               ^ protectionSeed
         );
      MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            var5,
            this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .getX(Integer.reverse((2108531084 ^ var2 << 3) + 3683915 ^ var2) - protectionSeed)
               + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                     .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                  / Float.intBitsToFloat(((-1211430381 + var2 >>> 5 | -1211430381 + var2 << 27) ^ var2 >>> 8) - protectionSeed)
               - var4
                  / Float.intBitsToFloat(
                     Integer.reverseBytes(
                           ((597676482 + (protectionSeed - var2) >>> 6 | 597676482 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2
                        )
                        ^ protectionSeed
                  ),
            this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                     .getY(
                        (
                              (((353505599 ^ protectionSeed + var2) >>> 7 | (353505599 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                                 | (((353505599 ^ protectionSeed + var2) >>> 7 | (353505599 ^ protectionSeed + var2) << 25) ^ var2) << 29
                           )
                           ^ protectionSeed
                     )
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + Float.intBitsToFloat((216391779 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2)),
            Float.intBitsToFloat(
               ((1407905581 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var2) & 0xFF)
            ),
            Color.white
         );
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MatrixStack var1, double var2, double var4) {
      MioType1201.m$$G1CwcLNx8YqSziincbC0Y3RO7pCMVWWWpmCk3g8YvwesJ6U87X9ehJuqPkVTd4IlyyHmemr04oyYdy0PHiMK4a8AD0asKK06t()
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR
         );
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1,
         MioEnum1145.FLAG_NO_BG,
         this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(-285952250) - 1,
         0
      );

      for (int var6 = 0; var6 < this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(-285952250); var6++) {
         for (int var7 = 1;
            var7 < this.m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(-1111659660);
            var7++
         ) {
            int var8 = this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7, var2, var4)
               ? 210
               : 255;
            if (this.m$$tKYMiRaGlM0DxW2uvcsanYd48wOeBJAiIdxekkx4LxrWtGOT24u92NB2Nh1xWp4Dl0srIvJM9vvUUxe4fyKEdgnMM98CVRxaq) {
               var8 = 150;
            }

            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var7 - 1][var6]
                  .m$$XNHy0LILfVUSlfvYRGyliitz7BoAu2OWwCQ8XHcCG1glKrlV0qQUOMegEEUJ9koTwZIDkeu3CuRME2IpsYrwKYu6KQEdwAes0(-1557034319),
               var6,
               var7,
               var8
            );
         }
      }

      MioType1201.m$$G1CwcLNx8YqSziincbC0Y3RO7pCMVWWWpmCk3g8YvwesJ6U87X9ehJuqPkVTd4IlyyHmemr04oyYdy0PHiMK4a8AD0asKK06t()
         .m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
            MioType0368.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
               m$$a3vMOguz4UA3a9GvwbETzbgoISlXagawJXELqcitpbMtXJHafeANpI9NIZxZHt59GVybywdQT9leo7F4gLSQQIkIBpU1uuvXR, false
            )
         );
   }

   private void m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(MatrixStack var1, int var2) {
      int var3 = this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
         / (140563568 - (-943082433 | var2) ^ var2 >>> 1);
      String[] var10000 = new String[Integer.reverse((-1001306232 ^ var2 << 3) + 3683915 ^ var2) - protectionSeed];
      var10000[0] = "You done it!";
      int var10003 = this.m$$spJfuuNgaTb2phJUEFTPWToyHDZfsxER55g1hCXTwK2fMOy9bBCsTqVoCeZQrxG336gyzqEkTGM4xQn6CcLGHXBZDJPVQHcZr;
      var10000[1] = new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10003)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("Score \u0001");

      for (String var7 : var10000) {
         float var8 = this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               / Float.intBitsToFloat((2001477848 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2))
            - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var7)
               / Float.intBitsToFloat(
                  ((-119773330 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
                     - ((protectionSeed ^ var2) & 0xFF)
               );
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               var7,
               this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                     .getX(-1489144447 - (-943082433 | var2) ^ var2 >>> 1)
                  + var8,
               this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                     .getY((((-123459433 ^ var2 + 12) + 16 >>> 16 | (-123459433 ^ var2 + 12) + 16 << 16) ^ protectionSeed) - 12)
                  + var3,
               Color.white
            );
         var3 += MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
            + 1;
      }
   }

   private void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(int var1) {
      this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7 = new MioType0404[this.m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(
            -1680912732 - (-943082433 | var1) ^ var1 >>> 1
         )
         - 1][this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(
         -392791466 - (-943082433 | var1) ^ var1 >>> 1
      )];

      for (int var2 = 0;
         var2
            < this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(
               (-1170611966 + (~var1 & protectionSeed) ^ var1 >>> 3) - -522637568
            );
         var2++
      ) {
         for (int var3 = 0;
            var3
               < this.m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(
                     (1187528297 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1)
                  )
                  - 1;
            var3++
         ) {
            this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var3][var2] = new MioType0404(
               MioEnum1266.NUMBER_0
            );
         }
      }

      this.m$$Dse2e8pXnlfeRsPpUPWd7LkQmC512yhbts1ciYdRoTxCcHIFzM1hWA77gCrneoFJAdevQt94e8R9p1QVWoSqHC9I5t1LX4qX3 = false;
      this.m$$AFyTbdSdysvpoCh1ymAF0lFzrfDqAxEngI9rJljs9O0oZvpThXwXWcPY7hmpvitXy8p6h7Su4V3eWzi9mxmtpATvws1kGvEVi = -1L;
      this.m$$SkSNnBX5h9ch8XXOD3RKdK68vzWIRiwY8MxgrzK2eOLbe1vvC0dKPCTrrT7mBK47CmKOXpkQYlEKkgxHZrowcrvPLhd0zV4kC = 0;
      this.m$$tKYMiRaGlM0DxW2uvcsanYd48wOeBJAiIdxekkx4LxrWtGOT24u92NB2Nh1xWp4Dl0srIvJM9vvUUxe4fyKEdgnMM98CVRxaq = false;
      this.m$$spJfuuNgaTb2phJUEFTPWToyHDZfsxER55g1hCXTwK2fMOy9bBCsTqVoCeZQrxG336gyzqEkTGM4xQn6CcLGHXBZDJPVQHcZr = this.m$$ofvbkf5ITtfBIrI3JUMvIpGPgrJ31ehIQvI9DHrImPoCzgKtt1L3PpCqAkLWHLRTJ2lZcshelTBhGdIbBuuIoMAQPbUK4D0gm
         .m$$ru5diGa13fCvjZAvhqgxcW5b2feaqTwbEwPxgnx3omrHIvneKtJiGNMYiCljQhtKeW53tDtwuLYFW90VThiQf6QZ64mIqXs5e();
   }

   private void m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(int var1, int var2, int var3) {
      this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7 = new MioType0404[this.m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(
            (((914586458 ^ var3 + 21) + 10 >>> 10 | (914586458 ^ var3 + 21) + 10 << 22) ^ protectionSeed) - 21
         )
         - 1][this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(
         (54437240 - (protectionSeed & ~var3) ^ ~var3) - (protectionSeed & var3)
      )];
      HashSet var4 = new HashSet();
      int var5 = (
            this.m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(
                  ((-1618379142 - (((protectionSeed ^ var3) & 0xFF) << 2) ^ var3) - (((protectionSeed ^ var3) & 0xFF) << 1) ^ protectionSeed)
                     - ((protectionSeed ^ var3) & 0xFF)
               )
               - 1
         )
         * this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(
            (-285952504 ^ protectionSeed & var3) - (protectionSeed ^ var3) ^ (protectionSeed | var3)
         );

      while (
         var4.size()
            != this.m$$ofvbkf5ITtfBIrI3JUMvIpGPgrJ31ehIQvI9DHrImPoCzgKtt1L3PpCqAkLWHLRTJ2lZcshelTBhGdIbBuuIoMAQPbUK4D0gm
               .m$$ve8w3zLVG1mf2G7Oi3Q5AuYD42PpfrJgxJczhcledVCxgBxTGLGGj5O0jtPWAMC0WUzQbZLCp71RgtsZ0vE1I3nRCxjBRgJJj()
      ) {
         int var6 = ThreadLocalRandom.current().nextInt(var5);
         if (!this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var2, var6)) {
            var4.add(var6);
         }
      }

      for (int var9 = 0;
         var9 < this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs((int)(-286345893L ^ var3 >>> 8));
         var9++
      ) {
         for (int var7 = 0;
            var7
               < this.m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(
                     Integer.reverse((-425347413 ^ var3 << 3) + 3683915 ^ var3) - protectionSeed
                  )
                  - 1;
            var7++
         ) {
            int var8 = var7
                  * this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(
                     (-285952504 ^ protectionSeed & var3) - (protectionSeed ^ var3) ^ (protectionSeed | var3)
                  )
               + var9;
            if (var4.contains(var8)) {
               this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var7][var9] = new MioType0404(
                  MioEnum1266.BOMB
               );
            } else {
               this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var7][var9] = new MioType0404(
                  MioEnum1266.NUMBER_0
               );
            }

            this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var7][var9].m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 = MioEnum1285.COVERED;
         }
      }

      for (int var10 = 0;
         var10
            < this.m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(
                  -1870118061 - (-943082433 | var3) ^ var3 >>> 1
               )
               - 1;
         var10++
      ) {
         for (int var11 = 0;
            var11
               < this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(
                  (-285952504 ^ protectionSeed & var3) - (protectionSeed ^ var3) ^ (protectionSeed | var3)
               );
            var11++
         ) {
            if (this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var10][var11].m$$U05uTi96mGkb8dZP3n9CzdqQIPHillvB29FvX8kIIQpBZC8VNyzuebcfhKCmy0eDl1LsGzjpKXsWzmEYWyQ9FneYXE8HIPfzX
               != MioEnum1266.BOMB) {
               int var12 = this.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(
                  var10, var11, ((1886614726 + var3 >>> 5 | 1886614726 + var3 << 27) ^ var3 >>> 8) - protectionSeed
               );
               this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var10][var11].m$$U05uTi96mGkb8dZP3n9CzdqQIPHillvB29FvX8kIIQpBZC8VNyzuebcfhKCmy0eDl1LsGzjpKXsWzmEYWyQ9FneYXE8HIPfzX = MioEnum1266.m$$kAQQ2cdj1ufA4OuMQRnJ0PYHc6QGIV5fotvB7vQQclRf1sk9iDGt1ZMZY719GCVrNzaHwo9QumxMPDjJhHjnuSq2yauNHrArx(
                  var12
               );
            }
         }
      }

      this.m$$Dse2e8pXnlfeRsPpUPWd7LkQmC512yhbts1ciYdRoTxCcHIFzM1hWA77gCrneoFJAdevQt94e8R9p1QVWoSqHC9I5t1LX4qX3 = true;
   }

   void m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(int var1, int var2, int var3) {
      MioType0404 var4 = this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var1][var2];
      if (var4.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 != MioEnum1285.OPEN) {
         if (var4.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 == MioEnum1285.FLAGGED) {
            var4.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 = MioEnum1285.COVERED;
            this.m$$SkSNnBX5h9ch8XXOD3RKdK68vzWIRiwY8MxgrzK2eOLbe1vvC0dKPCTrrT7mBK47CmKOXpkQYlEKkgxHZrowcrvPLhd0zV4kC--;
         } else if (var4.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 == MioEnum1285.COVERED
            && this.m$$SkSNnBX5h9ch8XXOD3RKdK68vzWIRiwY8MxgrzK2eOLbe1vvC0dKPCTrrT7mBK47CmKOXpkQYlEKkgxHZrowcrvPLhd0zV4kC
               < this.m$$ofvbkf5ITtfBIrI3JUMvIpGPgrJ31ehIQvI9DHrImPoCzgKtt1L3PpCqAkLWHLRTJ2lZcshelTBhGdIbBuuIoMAQPbUK4D0gm
                  .m$$ve8w3zLVG1mf2G7Oi3Q5AuYD42PpfrJgxJczhcledVCxgBxTGLGGj5O0jtPWAMC0WUzQbZLCp71RgtsZ0vE1I3nRCxjBRgJJj()) {
            var4.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 = MioEnum1285.FLAGGED;
            this.m$$SkSNnBX5h9ch8XXOD3RKdK68vzWIRiwY8MxgrzK2eOLbe1vvC0dKPCTrrT7mBK47CmKOXpkQYlEKkgxHZrowcrvPLhd0zV4kC++;
         }
      }
   }

   void m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(int var1, int var2) {
      MioType0404 var3 = this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var1][var2];
      if (var3.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 == MioEnum1285.OPEN) {
         this.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var1, var2, 2129480696);
      } else if (var3.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 == MioEnum1285.COVERED) {
         if (var3.m$$U05uTi96mGkb8dZP3n9CzdqQIPHillvB29FvX8kIIQpBZC8VNyzuebcfhKCmy0eDl1LsGzjpKXsWzmEYWyQ9FneYXE8HIPfzX == MioEnum1266.BOMB) {
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
         } else {
            if (var3.m$$U05uTi96mGkb8dZP3n9CzdqQIPHillvB29FvX8kIIQpBZC8VNyzuebcfhKCmy0eDl1LsGzjpKXsWzmEYWyQ9FneYXE8HIPfzX == MioEnum1266.NUMBER_0) {
               this.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var1, var2, 60610619);
            }

            var3.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 = MioEnum1285.OPEN;
         }
      }
   }

   void m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(int var1, int var2, int var3) {
      int var4 = this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7.length;
      int var5 = this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[0].length;

      for (int var6 = -1; var6 <= 1; var6++) {
         for (int var7 = -1; var7 <= 1; var7++) {
            int var8 = var1 + var6;
            int var9 = var2 + var7;
            if (var8 >= 0 && var8 < var4 && var9 >= 0 && var9 < var5) {
               MioType0404 var10 = this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var8][var9];
               if (var10.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 == MioEnum1285.COVERED) {
                  this.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var8, var9);
               }
            }
         }
      }
   }

   void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0404 var1) {
      for (MioType0404[] var5 : this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7) {
         for (MioType0404 var9 : var5) {
            if (var9.m$$U05uTi96mGkb8dZP3n9CzdqQIPHillvB29FvX8kIIQpBZC8VNyzuebcfhKCmy0eDl1LsGzjpKXsWzmEYWyQ9FneYXE8HIPfzX == MioEnum1266.BOMB) {
               var9.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 = MioEnum1285.OPEN;
            }
         }
      }

      var1.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 = MioEnum1285.BLOWN;
      this.m$$AFyTbdSdysvpoCh1ymAF0lFzrfDqAxEngI9rJljs9O0oZvpThXwXWcPY7hmpvitXy8p6h7Su4V3eWzi9mxmtpATvws1kGvEVi = System.currentTimeMillis() + 2000L;
      this.m$$spJfuuNgaTb2phJUEFTPWToyHDZfsxER55g1hCXTwK2fMOy9bBCsTqVoCeZQrxG336gyzqEkTGM4xQn6CcLGHXBZDJPVQHcZr = 0;
   }

   private void m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(int var1, int var2, int var3) {
      int var4 = this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7.length;
      int var5 = this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[0].length;
      ArrayDeque var6 = new ArrayDeque();
      int[] var10001 = new int[Integer.reverseBytes(
            ((1513221818 + (protectionSeed - var3) >>> 6 | 1513221818 + (protectionSeed - var3) << 26) ^ protectionSeed + var3) - var3
         )
         ^ protectionSeed];
      var10001[0] = var1;
      var10001[1] = var2;
      var6.add(var10001);

      while (!var6.isEmpty()) {
         int[] var7 = (int[])var6.remove();
         int var8 = var7[0];
         int var9 = var7[1];
         if (this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var8][var9].m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7
            != MioEnum1285.OPEN) {
            this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var8][var9].m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 = MioEnum1285.OPEN;
            if (this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var8][var9].m$$U05uTi96mGkb8dZP3n9CzdqQIPHillvB29FvX8kIIQpBZC8VNyzuebcfhKCmy0eDl1LsGzjpKXsWzmEYWyQ9FneYXE8HIPfzX
               == MioEnum1266.NUMBER_0) {
               for (int var10 = -1; var10 <= 1; var10++) {
                  for (int var11 = -1; var11 <= 1; var11++) {
                     if (var10 != 0 || var11 != 0) {
                        int var12 = var8 + var10;
                        int var13 = var9 + var11;
                        if (var12 >= 0
                           && var12 < var4
                           && var13 >= 0
                           && var13 < var5
                           && this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var12][var13].m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7
                              != MioEnum1285.FLAGGED
                           && this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var12][var13].m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7
                              != MioEnum1285.OPEN) {
                           var10001 = new int[(
                                 (1001036020 - (((protectionSeed ^ var3) & 0xFF) << 2) ^ var3) - (((protectionSeed ^ var3) & 0xFF) << 1) ^ protectionSeed
                              )
                              - ((protectionSeed ^ var3) & 0xFF)];
                           var10001[0] = var12;
                           var10001[1] = var13;
                           var6.add(var10001);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(int var1, int var2, int var3) {
      int var4 = 0;

      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            if (var5 != 0 || var6 != 0) {
               int var7 = var1 + var5;
               int var8 = var2 + var6;
               if (var7 >= 0
                  && var7
                     < this.m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(
                           (((-1808292972 ^ var3 + 21) + 15 >>> 15 | (-1808292972 ^ var3 + 21) + 15 << 17) ^ protectionSeed) - 21
                        )
                        - 1
                  && var8 >= 0
                  && var8
                     < this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(
                        ((-506539049 + var3 >>> 5 | -506539049 + var3 << 27) ^ var3 >>> 8) - protectionSeed
                     )
                  && this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7[var7][var8].m$$U05uTi96mGkb8dZP3n9CzdqQIPHillvB29FvX8kIIQpBZC8VNyzuebcfhKCmy0eDl1LsGzjpKXsWzmEYWyQ9FneYXE8HIPfzX
                     == MioEnum1266.BOMB) {
                  var4++;
               }
            }
         }
      }

      return var4;
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(int var1, int var2, int var3) {
      for (int var4 = -1; var4 <= 1; var4++) {
         for (int var5 = -1; var5 <= 1; var5++) {
            int var6 = (var1 + var5) * this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(-285952250)
               + var2
               + var4;
            if (var6 == var3) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean m$$CbTTF0ogGjgyRPkSv0sBeP1cmKkP2ZdV29sbOfDVa6qGcAmyC7A97yjR9sUYiULoySvu2lUOVSidp60aumyMJ4qwGr8ylNtXN(int var1) {
      return this.m$$AFyTbdSdysvpoCh1ymAF0lFzrfDqAxEngI9rJljs9O0oZvpThXwXWcPY7hmpvitXy8p6h7Su4V3eWzi9mxmtpATvws1kGvEVi != -1L;
   }

   private boolean m$$5o3M8jIdoOccqrkGwC0DhITsC00s3WKSAhhDG5y8uhHrYP5CkTbdPo6l7P1xkkEyexZAePRXIaCxRaHAmMUz2O5dBe6c1zWr3(int var1) {
      for (MioType0404[] var5 : this.m$$UWTVgnwZT4fzZ6ymDLwKGIC27rr1D1YyUUVyyQbXlGDlE7LLF1MomSutw5CYIIGcq6XaN2pcwRzyYrx5E1zLTzBuXXkNBriH7) {
         for (MioType0404 var9 : var5) {
            if (var9.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 == MioEnum1285.COVERED
               && var9.m$$U05uTi96mGkb8dZP3n9CzdqQIPHillvB29FvX8kIIQpBZC8VNyzuebcfhKCmy0eDl1LsGzjpKXsWzmEYWyQ9FneYXE8HIPfzX != MioEnum1266.BOMB) {
               return false;
            }
         }
      }

      return true;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, MioEnum1145 var2, int var3, int var4
   ) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var3, var4, 255);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, MioEnum1145 var2, int var3, int var4, int var5
   ) {
      MioType1216 var6 = this.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var3, var4, -1411436935);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1,
         var6.m$$tGGoB7OpDsoVmWIau9LUHoXq7MTcHhDcv1yix250oEm223uLm9x39mpN7jLvOjzZTzrfyVb04a2fDqjXqkRmIMftSd55KwXEi(-1018478467),
         var6.m$$K7McdqbeiybL7cg9ICdxciw23JwYYF3vQUFkhT2pxKIAVT8HSWCGVK2RoUYIspRM4oOmgfDvsKH3GveWoCvrdC9evNdvmEuLk(1940961322),
         var6.m$$kNHZRjYFS8Jt8Ci72B3mTBY8XZYZYdC8vkmesxF8KOOqXa8ZLkSykgKhG5Qh8HQyqGN2X4XcCuxzClM7J2i2WdydXIGnIwNJu(1197561837),
         var6.m$$mIyrytgrQTfP6fESO6b3HupQoyqQFFqmLfwqQd64lHpvPjygI3nflq8FgnsWgqO3WhFEQaf2uIPuz30BOGlW9FbpE6BBgkz0V(1416817931),
         var5,
         var2
      );
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      int var1, int var2, double var3, double var5
   ) {
      MioType1216 var7 = this.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var1, var2, -1411436935);
      return var3 >= var7.m$$tGGoB7OpDsoVmWIau9LUHoXq7MTcHhDcv1yix250oEm223uLm9x39mpN7jLvOjzZTzrfyVb04a2fDqjXqkRmIMftSd55KwXEi(-1018478467)
         && var3 < var7.m$$kNHZRjYFS8Jt8Ci72B3mTBY8XZYZYdC8vkmesxF8KOOqXa8ZLkSykgKhG5Qh8HQyqGN2X4XcCuxzClM7J2i2WdydXIGnIwNJu(1197561837)
         && var5 >= var7.m$$K7McdqbeiybL7cg9ICdxciw23JwYYF3vQUFkhT2pxKIAVT8HSWCGVK2RoUYIspRM4oOmgfDvsKH3GveWoCvrdC9evNdvmEuLk(1940961322)
         && var5 < var7.m$$mIyrytgrQTfP6fESO6b3HupQoyqQFFqmLfwqQd64lHpvPjygI3nflq8FgnsWgqO3WhFEQaf2uIPuz30BOGlW9FbpE6BBgkz0V(1416817931);
   }

   private boolean m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(double var1, double var3, int var5) {
      return var1
            > this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
               .getX(
                  Integer.reverse(
                        ((Integer.reverseBytes(1346852987) ^ var5 - 37) + 43 << 16 | (Integer.reverseBytes(1346852987) ^ var5 - 37) + 43 >>> 16) ^ 943082473
                     )
                     - 37
               )
         && var1
            < this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .getX(
                     (
                           (((601554059 ^ protectionSeed + var5) >>> 7 | (601554059 ^ protectionSeed + var5) << 25) ^ var5) >>> 3
                              | (((601554059 ^ protectionSeed + var5) >>> 7 | (601554059 ^ protectionSeed + var5) << 25) ^ var5) << 29
                        )
                        ^ protectionSeed
                  )
               + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
         && var3
            > this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .getY(((960422001 + var5 >>> 5 | 960422001 + var5 << 27) ^ var5 >>> 8) - protectionSeed)
               + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
         && var3
            < this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .getY((1210944691 ^ var5 >>> 4) - 522637564 ^ protectionSeed & var5)
               + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + this.m$$36DTeHqi7Gw6uDQYBjzuMLJFtNeMmvq00srnqnxSSopGFQjMm8oJrx5OYhBE4NOdmUD1pc5oDq9NJVjgXDR6lFCWK5BdROZaB((int)(846040509L ^ var5 >>> 8));
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, float var2, float var3, float var4, float var5, int var6, MioEnum1145 var7
   ) {
      Matrix4f var8 = var1.peek().getPositionMatrix();
      int var9 = ColorHelper.withAlpha(var6, -1);
      MioType1201.m$$G1CwcLNx8YqSziincbC0Y3RO7pCMVWWWpmCk3g8YvwesJ6U87X9ehJuqPkVTd4IlyyHmemr04oyYdy0PHiMK4a8AD0asKK06t()
         .vertex(var8, var2, var5, 0.0F)
         .texture(
            var7.m$$qiqyPVrZpBhAfYtmz7NH95GgJYNarH4GSGSDbuPmxxn5IuysQXvQeqpwl6mMHEn6zvvd03pvkvpNUHieDzk30nBHFv1zeNp9e(),
            var7.m$$mIyrytgrQTfP6fESO6b3HupQoyqQFFqmLfwqQd64lHpvPjygI3nflq8FgnsWgqO3WhFEQaf2uIPuz30BOGlW9FbpE6BBgkz0V()
         )
         .color(var9);
      MioType1201.m$$G1CwcLNx8YqSziincbC0Y3RO7pCMVWWWpmCk3g8YvwesJ6U87X9ehJuqPkVTd4IlyyHmemr04oyYdy0PHiMK4a8AD0asKK06t()
         .vertex(var8, var4, var5, 0.0F)
         .texture(
            var7.m$$kNHZRjYFS8Jt8Ci72B3mTBY8XZYZYdC8vkmesxF8KOOqXa8ZLkSykgKhG5Qh8HQyqGN2X4XcCuxzClM7J2i2WdydXIGnIwNJu(),
            var7.m$$mIyrytgrQTfP6fESO6b3HupQoyqQFFqmLfwqQd64lHpvPjygI3nflq8FgnsWgqO3WhFEQaf2uIPuz30BOGlW9FbpE6BBgkz0V()
         )
         .color(var9);
      MioType1201.m$$G1CwcLNx8YqSziincbC0Y3RO7pCMVWWWpmCk3g8YvwesJ6U87X9ehJuqPkVTd4IlyyHmemr04oyYdy0PHiMK4a8AD0asKK06t()
         .vertex(var8, var4, var3, 0.0F)
         .texture(
            var7.m$$kNHZRjYFS8Jt8Ci72B3mTBY8XZYZYdC8vkmesxF8KOOqXa8ZLkSykgKhG5Qh8HQyqGN2X4XcCuxzClM7J2i2WdydXIGnIwNJu(),
            var7.m$$Ou1ep8jwog9lWNgkFA0enJLsT6HKxpvWveBW2PWsQp4V7P3e6RtEuFD9PfL168ak9mVrWcogLJx6LBXrGMnF4okWIgKV2zxXB()
         )
         .color(var9);
      MioType1201.m$$G1CwcLNx8YqSziincbC0Y3RO7pCMVWWWpmCk3g8YvwesJ6U87X9ehJuqPkVTd4IlyyHmemr04oyYdy0PHiMK4a8AD0asKK06t()
         .vertex(var8, var2, var3, 0.0F)
         .texture(
            var7.m$$qiqyPVrZpBhAfYtmz7NH95GgJYNarH4GSGSDbuPmxxn5IuysQXvQeqpwl6mMHEn6zvvd03pvkvpNUHieDzk30nBHFv1zeNp9e(),
            var7.m$$Ou1ep8jwog9lWNgkFA0enJLsT6HKxpvWveBW2PWsQp4V7P3e6RtEuFD9PfL168ak9mVrWcogLJx6LBXrGMnF4okWIgKV2zxXB()
         )
         .color(var9);
   }

   private MioType1216 m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(int var1, int var2, int var3) {
      return new MioType1216(
         this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40().getX((int)(-1617986337L ^ var3 >>> 8))
            + var1
               * this.m$$36DTeHqi7Gw6uDQYBjzuMLJFtNeMmvq00srnqnxSSopGFQjMm8oJrx5OYhBE4NOdmUD1pc5oDq9NJVjgXDR6lFCWK5BdROZaB(
                  (895883845 ^ protectionSeed & var3) - (protectionSeed ^ var3) ^ (protectionSeed | var3)
               ),
         this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
               .getY(((-1195461489 - (protectionSeed ^ var3) ^ var3 + 31) >>> 13 | (-1195461489 - (protectionSeed ^ var3) ^ var3 + 31) << 19) ^ 943082449)
            + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
            + var2
               * this.m$$vUajL7LvIjS0klimb2ZsEX2Vc2PAWRfMGRvcMMQ0i3GhmuHqNIWSmWWccPyqkj6OBi5QPcImHzFwuMoW2m8SVSfpntdHh06Ta(
                  (73680481 - (protectionSeed & ~var3) ^ ~var3) - (protectionSeed & var3)
               ),
         this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
               .getX(((-489930630 + var3 >>> 15 | -489930630 + var3 << 17) ^ var3 >>> 4) - protectionSeed)
            + var1
               * this.m$$36DTeHqi7Gw6uDQYBjzuMLJFtNeMmvq00srnqnxSSopGFQjMm8oJrx5OYhBE4NOdmUD1pc5oDq9NJVjgXDR6lFCWK5BdROZaB(
                  ((-1751474956 + var3 >>> 5 | -1751474956 + var3 << 27) ^ var3 >>> 8) - protectionSeed
               )
            + this.m$$36DTeHqi7Gw6uDQYBjzuMLJFtNeMmvq00srnqnxSSopGFQjMm8oJrx5OYhBE4NOdmUD1pc5oDq9NJVjgXDR6lFCWK5BdROZaB(
               ((-478325287 + (protectionSeed ^ var3) ^ 35) >>> 10 | (-478325287 + (protectionSeed ^ var3) ^ 35) << 22) - (var3 << 18) ^ 7195
            ),
         this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
               .getY((1002895449 ^ var3 >>> 4) - 522637564 ^ protectionSeed & var3)
            + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
            + var2 * this.m$$vUajL7LvIjS0klimb2ZsEX2Vc2PAWRfMGRvcMMQ0i3GhmuHqNIWSmWWccPyqkj6OBi5QPcImHzFwuMoW2m8SVSfpntdHh06Ta((int)(2028278793L ^ var3 >>> 8))
            + this.m$$vUajL7LvIjS0klimb2ZsEX2Vc2PAWRfMGRvcMMQ0i3GhmuHqNIWSmWWccPyqkj6OBi5QPcImHzFwuMoW2m8SVSfpntdHh06Ta(
               Integer.reverseBytes(((1180697302 + (protectionSeed - var3) >>> 6 | 1180697302 + (protectionSeed - var3) << 26) ^ protectionSeed + var3) - var3)
                  ^ protectionSeed
            )
      );
   }

   private int m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs(int var1) {
      return this.m$$gIPbhEBVUiKtkiTHFiFLS1VBYpiHeH66XDiRJyGJGZBqJ0FQdXHJqx3HAsxlVZTGvCcED0NQ0L9DIqfFyQgt8L09VVGoLULIX;
   }

   private int m$$NiLjtV8nBB84TaJE2vWPdAcBwxfelJlmdQiCeUCfOxNN09qb80QoOBuAvqwn272HooOX2Or6g6jz9d72nABsmH91ieKNngMp9(int var1) {
      return this.m$$nU9AlvHSlJqD47eV0ogYPkBOSV03QXVs3Yu1g3i6ObiP2FL4rl0Z7R8RwcF3XADXrwklHt8q981oQ6hYv0CFo0rpFquS4lrL9;
   }
}
