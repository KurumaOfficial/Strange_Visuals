package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.AbstractChestBlock;
import net.minecraft.block.AbstractPlantPartBlock;
import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.AirBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CarpetBlock;
import net.minecraft.block.CoralFanBlock;
import net.minecraft.block.PlantBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SignBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.BlockRenderLayers;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import org.joml.Matrix4f;

public class HighlightModule extends Module {
   private static final Set m$$oPyysrK6oqaf9wahnTtxDguMqX1HyFU95OnLhwu9mM2Qa99diNCvnKtKt6O7kvSx2wq9aapvSiRAc8mEldOVoq4SVuYY32RBH;
   private static final MioType0138 m$$VtRrO63eamP6EqsdkMQ70aN5ipxH0isGqghrytAzjwvYvXtcDP51LewRHf8J0MeD4OeahexDRJPBsYu7AkzORNhnukg5RAxd2 = MioType0138.m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(
      8192
   );
   private static final MioType0138 m$$tKEOZk9rXl1Pd5CcNI8ASEBhUfnoQCpqCh8F01NHx8ugLHDwxD5kLoajiwsRNjOgbcjgr5kp5GTNoxPCir7F47NELM6w7aSsp = MioType0138.m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(
      8192
   );
   private static ReachModule reach;
   private MioType0042 m$$Nl4ECBrazfvFc09VF1ZBrH1q7F7vzXlLiilY2pbLeS1nONP8JqtvwCrc3L9Fse31SY1BjyyE8eNC4w1W5RQ1gy3m7TmEs1vmG;
   private MioType0042 m$$dJwrfvPctEnu0Qicq1r8KUY2gdMjowggItzTQ9fWIJzpzsTjDQi9k9tk1OqkcGrPNNBk0zhaoGhS0qQ0B5D84wwlUPodqthsm;
   private MioType0042 m$$kdaRLcFzplxOzJ2UDj4HtsHfwZLN3QhoT3S9dt4QETTs9yEPw9syRwvR1DzgUudA4r8WjMWPC2Q58432uKeMRcLlZrzKWNBJS;
   private MioType0042 m$$uevXiVFTYhZYHd3tTwYWuHUJaf3SPEcM0UAQaS4k9rUrKUDA79qsZ9xayP3v8JdgQKPsURkVLaN85Vt2oVYVyXHpppfxOAHUy;
   private MioType0042 m$$kuRzfuXstomY0Ll9dItXS0SRjwKoLYOD1Ze5XxRf8HWNtvt3oajzIzOQp2qmLu9cTdMTp2VGL1YE3T4A4Y8y58TRgtfyHTw1p;
   private MioType0042 m$$Edzc74KAnDXclkHeJOIsC1iA0XGOGS8LoAz3u5twLxyJs6FMxYbdj9tLSk0ZgXp2nTMgbRzbu3Mz6bD3snM6Qvc4A9c6uXnCd;
   private BlockHitResult m$$oZf1C6ce1DvrIscDZt8cKW3bxvKlEAAHsI2nFYgeQ2hPiq2asAay0a0Z61UguT21Bej8gmKY2cCkLMXUbFDWbV76sFKjnJw2q;
   private static int protectionSeed = 20646534;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public HighlightModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER, recoveredText$2());
      HighlightModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var4 = 11325847;
      boolean var3 = false;
      HighlightModule var2 = this;
      var2.setDrawn(var3, var4);
      MioType0042 var10000 = this.m$$kdaRLcFzplxOzJ2UDj4HtsHfwZLN3QhoT3S9dt4QETTs9yEPw9syRwvR1DzgUudA4r8WjMWPC2Q58432uKeMRcLlZrzKWNBJS;
      Predicate<Boolean> var10001 = var0 -> {
         ReachModule var1x = (ReachModule)NativeBridge.module(ReachModule.class);
         if (var1x.isToggled()) {
            MioType0042 var2x = ((ReachModule)NativeBridge.module(ReachModule.class)).m$$tnEMFazFcaXL54zH2OoXJ8Hyjhy4vTIFizcL9vu22gyc0xCBDpTfBT84eViD68vbvj9KypBkqOwD57IY3RfRcN4YtpoliTRFV;
            Boolean var3x = (Boolean)var2x.getValue();
            if (var3x) {
               return true;
            }

            MioType0042 var4x = ((ReachModule)NativeBridge.module(ReachModule.class)).m$$G9NvQwRJIADG4iCOpwTCremLunHusRwVP9g6bUMcunyKWGwhyKASrChqLMXZvJs6KdR3k7gVYRLEue0IlwfE5qaLB4lrXxppk;
            Boolean var5x = (Boolean)var4x.getValue();
            if (var5x) {
               return true;
            }
         }

         return false;
      };
      int var7 = 462569197;
      Predicate<Boolean> lambdaLocal6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal6, var7);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0106 var1) {
      int var3 = -1595359821;
      HighlightModule var2 = this;
      if (!var2.m$$GqD8ZtMyiygzQ4thiVL4bYLJj2v8scgQ3vu4Fkay8kffSj8Ishwle2w6SggqnAlS30JQiT38Zc7PGsrLbZg4Om0bSuj4DUzrp(var3)) {
         MioType0106 var4 = var1;
         var4.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      MioType0042 var2 = this.m$$dJwrfvPctEnu0Qicq1r8KUY2gdMjowggItzTQ9fWIJzpzsTjDQi9k9tk1OqkcGrPNNBk0zhaoGhS0qQ0B5D84wwlUPodqthsm;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var6 = -1443190132;
         BlockHitResult var5 = this.m$$oZf1C6ce1DvrIscDZt8cKW3bxvKlEAAHsI2nFYgeQ2hPiq2asAay0a0Z61UguT21Bej8gmKY2cCkLMXUbFDWbV76sFKjnJw2q;
         HighlightModule var4 = this;
         if (!var4.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var6)) {
            return;
         }
      }

      if (this.m$$oZf1C6ce1DvrIscDZt8cKW3bxvKlEAAHsI2nFYgeQ2hPiq2asAay0a0Z61UguT21Bej8gmKY2cCkLMXUbFDWbV76sFKjnJw2q != null) {
         MioType1208.MioType1212 var7 = var1;
         MatrixStack var10001 = var7.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
         BlockHitResult var10002 = this.m$$oZf1C6ce1DvrIscDZt8cKW3bxvKlEAAHsI2nFYgeQ2hPiq2asAay0a0Z61UguT21Bej8gmKY2cCkLMXUbFDWbV76sFKjnJw2q;
         HighlightModule.MioContract0063 var11 = (var1x, var2x, var3x) -> {
            BlockPos var5x = var3x;
            Box var4x = var2x;
            Box var10001x = var4x.offset(var5x);
            MioType0042 var6x = this.m$$Edzc74KAnDXclkHeJOIsC1iA0XGOGS8LoAz3u5twLxyJs6FMxYbdj9tLSk0ZgXp2nTMgbRzbu3Mz6bD3snM6Qvc4A9c6uXnCd;
            MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1x, var10001x, (Color)var6x.getValue()
            );
            BlockPos var8x = var3x;
            Box var7x = var2x;
            var10001x = var7x.offset(var8x);
            MioType0042 var9x = this.m$$kuRzfuXstomY0Ll9dItXS0SRjwKoLYOD1Ze5XxRf8HWNtvt3oajzIzOQp2qmLu9cTdMTp2VGL1YE3T4A4Y8y58TRgtfyHTw1p;
            Color var10002x = (Color)var9x.getValue();
            MioType0042 var10x = this.m$$uevXiVFTYhZYHd3tTwYWuHUJaf3SPEcM0UAQaS4k9rUrKUDA79qsZ9xayP3v8JdgQKPsURkVLaN85Vt2oVYVyXHpppfxOAHUy;
            Float var11x = (Float)var10x.getValue();
            MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1x, var10001x, var10002x, var11x
            );
         };
         BlockHitResult var10 = var10002;
         MatrixStack var9 = var10001;
         HighlightModule var8 = this;
         var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10, var11);
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1210 var1) {
      int var3 = -404575192;
      HighlightModule var2 = this;
      this.m$$oZf1C6ce1DvrIscDZt8cKW3bxvKlEAAHsI2nFYgeQ2hPiq2asAay0a0Z61UguT21Bej8gmKY2cCkLMXUbFDWbV76sFKjnJw2q = var2.m$$26jT6OLP7SJNEsK7g5iER8uJvsYWpgZJuVMfZOuqLHR7bg08fKxa35Zzu26OZh5fqto69OHCKwBT7wW8cR3Q3uDqkp0gFm8Db(
         var3
      );
      MioType0042 var4 = this.m$$dJwrfvPctEnu0Qicq1r8KUY2gdMjowggItzTQ9fWIJzpzsTjDQi9k9tk1OqkcGrPNNBk0zhaoGhS0qQ0B5D84wwlUPodqthsm;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         int var8 = -1443190132;
         BlockHitResult var7 = this.m$$oZf1C6ce1DvrIscDZt8cKW3bxvKlEAAHsI2nFYgeQ2hPiq2asAay0a0Z61UguT21Bej8gmKY2cCkLMXUbFDWbV76sFKjnJw2q;
         HighlightModule var6 = this;
         if (!var6.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var7, var8)
            && this.m$$oZf1C6ce1DvrIscDZt8cKW3bxvKlEAAHsI2nFYgeQ2hPiq2asAay0a0Z61UguT21Bej8gmKY2cCkLMXUbFDWbV76sFKjnJw2q != null) {
            int var11 = 1749784466;
            MioType1208.MioType1210 var10 = var1;
            HighlightModule var9 = this;
            var9.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var10, var11);
         }
      }
   }

   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1208 var1, int var2) {
      m$$VtRrO63eamP6EqsdkMQ70aN5ipxH0isGqghrytAzjwvYvXtcDP51LewRHf8J0MeD4OeahexDRJPBsYu7AkzORNhnukg5RAxd2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         DrawMode.QUADS, VertexFormats.POSITION_COLOR
      );
      m$$tKEOZk9rXl1Pd5CcNI8ASEBhUfnoQCpqCh8F01NHx8ugLHDwxD5kLoajiwsRNjOgbcjgr5kp5GTNoxPCir7F47NELM6w7aSsp.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         DrawMode.LINES, VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH
      );
      MioType1208 var3 = var1;
      MatrixStack var10001 = var3.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
      BlockHitResult var10002 = this.m$$oZf1C6ce1DvrIscDZt8cKW3bxvKlEAAHsI2nFYgeQ2hPiq2asAay0a0Z61UguT21Bej8gmKY2cCkLMXUbFDWbV76sFKjnJw2q;
      HighlightModule.MioContract0063 var7 = (var1x, var2x, var3x) -> {
         int var6x = 990057071;
         float var4x = 0.002F;
         MioType0042 var7x = this.m$$Nl4ECBrazfvFc09VF1ZBrH1q7F7vzXlLiilY2pbLeS1nONP8JqtvwCrc3L9Fse31SY1BjyyE8eNC4w1W5RQ1gy3m7TmEs1vmG;
         if (var7x.getValue() == HighlightModule.MioEnum0064.SIDE) {
            int var8 = -1180874414;
            var4x = -3.0E-4F;
         } else {
            BlockPos var10 = var3x;
            ClientWorld var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            if (((WorldView)var9).isAir(var10)) {
               int var11 = -1146890486;
               var4x = -0.005F;
            }
         }

         BlockPos var13 = var3x;
         Box var12 = var2x;
         Box var10000 = var12.offset(var13);
         double var15 = var4x;
         Box var14 = var10000;
         Box var5x = var14.expand(var15);
         MioType0138 var26 = m$$VtRrO63eamP6EqsdkMQ70aN5ipxH0isGqghrytAzjwvYvXtcDP51LewRHf8J0MeD4OeahexDRJPBsYu7AkzORNhnukg5RAxd2;
         MatrixStack var17 = var1x;
         Entry var18 = var17.peek();
         Matrix4f var10001x = var18.getPositionMatrix();
         MioType0042 var19 = this.m$$Edzc74KAnDXclkHeJOIsC1iA0XGOGS8LoAz3u5twLxyJs6FMxYbdj9tLSk0ZgXp2nTMgbRzbu3Mz6bD3snM6Qvc4A9c6uXnCd;
         Color var20 = (Color)var19.getValue();
         MioType1022.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var26, var10001x, var5x, var20.hashCode()
         );
         MioType0138 var27 = m$$tKEOZk9rXl1Pd5CcNI8ASEBhUfnoQCpqCh8F01NHx8ugLHDwxD5kLoajiwsRNjOgbcjgr5kp5GTNoxPCir7F47NELM6w7aSsp;
         MatrixStack var21 = var1x;
         Entry var28 = var21.peek();
         MioType0042 var22 = this.m$$uevXiVFTYhZYHd3tTwYWuHUJaf3SPEcM0UAQaS4k9rUrKUDA79qsZ9xayP3v8JdgQKPsURkVLaN85Vt2oVYVyXHpppfxOAHUy;
         Float var23 = (Float)var22.getValue();
         float var10003 = var23;
         MioType0042 var24 = this.m$$kuRzfuXstomY0Ll9dItXS0SRjwKoLYOD1Ze5XxRf8HWNtvt3oajzIzOQp2qmLu9cTdMTp2VGL1YE3T4A4Y8y58TRgtfyHTw1p;
         Color var25 = (Color)var24.getValue();
         MioType1022.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var27, var28, var5x, var10003, var25.hashCode()
         );
      };
      BlockHitResult var6 = var10002;
      MatrixStack var5 = var10001;
      HighlightModule var4 = this;
      var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var7);
      m$$VtRrO63eamP6EqsdkMQ70aN5ipxH0isGqghrytAzjwvYvXtcDP51LewRHf8J0MeD4OeahexDRJPBsYu7AkzORNhnukg5RAxd2.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0368.m$$BIpLIu06XtqrSbHfIcIUhblH57NbUfbJWW5yEBTH2k54T3Xvb2DsHlvBzKkyuuYAR49LmSOgaml1i0bBRN4oJLZTq6sL6ItX0()
      );
      m$$tKEOZk9rXl1Pd5CcNI8ASEBhUfnoQCpqCh8F01NHx8ugLHDwxD5kLoajiwsRNjOgbcjgr5kp5GTNoxPCir7F47NELM6w7aSsp.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0368.m$$xtDotTnV8ijXOHCuUFuiwvQ7RBl9BunXBMVO4brONi06VAG6tuspPNVDIwj8NYXWVA2LdLdcGveyLNmt9xNrnnE91mCoYVo22()
      );
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, BlockHitResult var2, HighlightModule.MioContract0063 var3
   ) {
      HighlightModule var11 = this;
      if (!var11.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         BlockHitResult var12 = var2;
         BlockPos var4 = var12.getBlockPos();
         BlockPos var14 = var4;
         ClientWorld var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var5 = ((World)var13).getBlockState(var14);
         int var16 = 1090385819;
         HighlightModule var15 = this;
         if (!var15.m$$T3dCWktosqJcIy5CJCP5v1zuTN8fEHcO7gcI2jr9dNzAPHU9HCl18z15efnQ47gthViYQkIGC6980yOEHMXrzWiMTTlvL93Q7(var16)) {
            BlockState var17 = var5;
            if (((AbstractBlockState)var17).getBlock() instanceof AirBlock) {
               return;
            }
         }

         BlockPos var20 = var4;
         ClientWorld var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var18 = var5;
         VoxelShape var6 = ((AbstractBlockState)var18).getOutlineShape((BlockView)var19, var20);
         VoxelShape var21 = var6;
         if (var21.isEmpty()) {
            int var23 = 1090385819;
            HighlightModule var22 = this;
            if (var22.m$$T3dCWktosqJcIy5CJCP5v1zuTN8fEHcO7gcI2jr9dNzAPHU9HCl18z15efnQ47gthViYQkIGC6980yOEHMXrzWiMTTlvL93Q7(var23)) {
               VoxelShape var24 = VoxelShapes.fullCube();
               Box var86 = var24.getBoundingBox();
               BlockPos var28 = var4;
               Box var27 = var86;
               MatrixStack var26 = var1;
               HighlightModule.MioContract0063 var25 = var3;
               var25.submit(var26, var27, var28);
            }
         } else {
            int var30 = -1595359821;
            HighlightModule var29 = this;
            if (!var29.m$$GqD8ZtMyiygzQ4thiVL4bYLJj2v8scgQ3vu4Fkay8kffSj8Ishwle2w6SggqnAlS30JQiT38Zc7PGsrLbZg4Om0bSuj4DUzrp(var30)) {
               MioType0042 var31 = this.m$$Nl4ECBrazfvFc09VF1ZBrH1q7F7vzXlLiilY2pbLeS1nONP8JqtvwCrc3L9Fse31SY1BjyyE8eNC4w1W5RQ1gy3m7TmEs1vmG;
               if (var31.getValue() == HighlightModule.MioEnum0064.COMPLEX) {
                  VoxelShape var32 = var6;
                  List var33 = var32.getBoundingBoxes();
                  Iterator var7 = var33.iterator();

                  while (true) {
                     Iterator var34 = var7;
                     if (!var34.hasNext()) {
                        break;
                     }

                     Iterator var35 = var7;
                     Box var8 = (Box)var35.next();
                     BlockPos var39 = var4;
                     Box var38 = var8;
                     MatrixStack var37 = var1;
                     HighlightModule.MioContract0063 var36 = var3;
                     var36.submit(var37, var38, var39);
                  }
               } else {
                  MioType0042 var40 = this.m$$Nl4ECBrazfvFc09VF1ZBrH1q7F7vzXlLiilY2pbLeS1nONP8JqtvwCrc3L9Fse31SY1BjyyE8eNC4w1W5RQ1gy3m7TmEs1vmG;
                  if (var40.getValue() == HighlightModule.MioEnum0064.SIDE) {
                     VoxelShape var41 = var6;
                     Box var77 = var41.getBoundingBox();
                     BlockHitResult var42 = var2;
                     Direction var79 = var42.getSide();
                     Box var43 = var77;
                     double var10002 = var43.getLengthX();
                     Box var44 = var77;
                     double var10003 = var44.getLengthY();
                     Box var45 = var77;
                     Vec3d var9 = new Vec3d(var10002, var10003, var45.getLengthZ());
                     Direction var46 = var79;
                     var10002 = var46.getOffsetX() == 0
                        ? MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2
                        : 0.0;
                     Direction var47 = var79;
                     var10003 = var47.getOffsetY() == 0
                        ? MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2
                        : 0.0;
                     Direction var48 = var79;
                     Vec3d var10000 = new Vec3d(
                        var10002,
                        var10003,
                        var48.getOffsetZ() == 0
                           ? MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2
                           : 0.0
                     );
                     Vec3d var50 = var9;
                     Vec3d var49 = var10000;
                     Vec3d var10 = var49.multiply(var50);
                     Box var51 = var77;
                     Vec3d var84 = var51.getCenter();
                     Box var52 = var77;
                     Box var80 = new Box(var84, var52.getCenter());
                     Direction var53 = var79;
                     Vec3d var10001 = var53.getDoubleVector();
                     Vec3d var55 = var9;
                     Vec3d var54 = var10001;
                     var10001 = var54.multiply(var55);
                     double var57 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
                     Vec3d var56 = var10001;
                     Vec3d var60 = var56.multiply(var57);
                     Box var59 = var80;
                     Box var81 = var59.offset(var60);
                     double var66 = var10.z;
                     double var64 = var10.y;
                     double var62 = var10.x;
                     Box var61 = var81;
                     var77 = var61.expand(var62, var64, var66);
                     BlockPos var71 = var4;
                     Box var70 = var77;
                     MatrixStack var69 = var1;
                     HighlightModule.MioContract0063 var68 = var3;
                     var68.submit(var69, var70, var71);
                  } else {
                     VoxelShape var72 = var6;
                     Box var85 = var72.getBoundingBox();
                     BlockPos var76 = var4;
                     Box var75 = var85;
                     MatrixStack var74 = var1;
                     HighlightModule.MioContract0063 var73 = var3;
                     var73.submit(var74, var75, var76);
                  }
               }
            }
         }
      }
   }

   private BlockHitResult m$$26jT6OLP7SJNEsK7g5iER8uJvsYWpgZJuVMfZOuqLHR7bg08fKxa35Zzu26OZh5fqto69OHCKwBT7wW8cR3Q3uDqkp0gFm8Db(int var1) {
      ReachModule var4 = (ReachModule)NativeBridge.module(ReachModule.class);
      if (var4.isToggled()) {
         MioType0042 var5 = ((ReachModule)NativeBridge.module(ReachModule.class)).m$$WRdXIe94TSz1Aa2AJwe5ZpXI3YQWho5pHw6VXP4Zi4AL0823lExa94f1Wv5Qtj55hrVicdmcetOzsFTZq0yRv4j5X4YrdR22D;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6) {
            ReachModule var10000 = (ReachModule)NativeBridge.module(ReachModule.class);
            int var8 = (1803383474 + (~var1 & protectionSeed) ^ var1 >>> 3) - 82586136;
            ReachModule var7 = var10000;
            BlockHitResult var2 = var7.m$$lBvOnNy4PVEa7P6XaiO1uVvJH61QM8CTVHuNtzVachSmqP4zKV0tqcgiwnYmUaEuxVJXDtKGiMoMyIgqzmG4ooDayPLZOjpYE(var8);
            if (var2 != null) {
               BlockHitResult var9 = var2;
               if (var9.getType() != Type.MISS) {
                  BlockHitResult var10 = var2;
                  if (var10.getBlockPos() != null) {
                     var10000 = (ReachModule)NativeBridge.module(ReachModule.class);
                     int var12 = ((285291707 + (protectionSeed ^ var1) ^ 39) >>> 10 | (285291707 + (protectionSeed ^ var1) ^ 39) << 22) - (var1 << 19) ^ 19;
                     ReachModule var11 = var10000;
                     return var11.m$$lBvOnNy4PVEa7P6XaiO1uVvJH61QM8CTVHuNtzVachSmqP4zKV0tqcgiwnYmUaEuxVJXDtKGiMoMyIgqzmG4ooDayPLZOjpYE(var12);
                  }
               }
            }
         }
      }

      int var14 = (848166845 ^ var1 >>> 4) - -82586140 ^ protectionSeed & var1;
      HighlightModule var13 = this;
      if (!var13.m$$T3dCWktosqJcIy5CJCP5v1zuTN8fEHcO7gcI2jr9dNzAPHU9HCl18z15efnQ47gthViYQkIGC6980yOEHMXrzWiMTTlvL93Q7(var14)) {
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget instanceof BlockHitResult var18
            )
          {
            BlockHitResult var15 = var18;
            if (var15.getType() != Type.MISS) {
               return var18;
            }
         }

         return null;
      } else {
         int var16 = (-335627964 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         return ReachModule.m$$NLML0WTrKF4nOfdOHCHVW8aEY5OAJsb3q03Vg15BEAHhZ8RkmHzC1o24sw0o8CNwWngXJICzFXXgSH15bD5FUXxI7Hx72pK4g(var16) instanceof BlockHitResult var3
            ? var3
            : null;
      }
   }

   private boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(BlockHitResult var1, int var2) {
      if (var1 == null) {
         return false;
      }

      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockHitResult var5 = var1;
      BlockPos var7 = var5.getBlockPos();
      ClientWorld var6 = var10000;
      BlockState var3 = ((World)var6).getBlockState(var7);
      BlockState var8 = var3;
      BlockRenderLayer var4 = BlockRenderLayers.getBlockLayer(var8);
      BlockRenderLayer var9 = var4;
      if (!var9.isTranslucent()) {
         BlockState var10 = var3;
         if (!(((AbstractBlockState)var10).getBlock() instanceof AbstractChestBlock)) {
            BlockState var11 = var3;
            if (!(((AbstractBlockState)var11).getBlock() instanceof AbstractSignBlock)) {
               BlockState var12 = var3;
               if (!(((AbstractBlockState)var12).getBlock() instanceof ShulkerBoxBlock)) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private boolean m$$T3dCWktosqJcIy5CJCP5v1zuTN8fEHcO7gcI2jr9dNzAPHU9HCl18z15efnQ47gthViYQkIGC6980yOEHMXrzWiMTTlvL93Q7(int var1) {
      ReachModule var2 = (ReachModule)NativeBridge.module(ReachModule.class);
      if (var2.isToggled()) {
         MioType0042 var3 = ((ReachModule)NativeBridge.module(ReachModule.class)).m$$G9NvQwRJIADG4iCOpwTCremLunHusRwVP9g6bUMcunyKWGwhyKASrChqLMXZvJs6KdR3k7gVYRLEue0IlwfE5qaLB4lrXxppk;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var6 = ((LivingEntity)var5).getMainHandStack();
            Item var10001 = var6.getItem();
            int var9 = -1767483729 - (-20646535 | var1) ^ var1 >>> 1;
            Item var8 = var10001;
            HighlightModule var7 = this;
            if (var7.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var8, var9)) {
               return true;
            }

            ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var11 = ((LivingEntity)var10).getOffHandStack();
            var10001 = var11.getItem();
            int var14 = (int)(-1214883698L ^ var1 >>> 8);
            Item var13 = var10001;
            HighlightModule var12 = this;
            if (var12.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var13, var14)) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(Item var1, int var2) {
      if (var1 instanceof BlockItem var3) {
         BlockItem var5 = var3;
         Block var4 = var5.getBlock();
         if (var4 instanceof PlantBlock || var4 instanceof AbstractPlantPartBlock) {
            return false;
         }

         if (var4 instanceof CarpetBlock) {
            return false;
         }

         if (var4 instanceof CoralFanBlock) {
            return false;
         }

         if (var4 instanceof SignBlock) {
            return false;
         }

         Block var7 = var4;
         Set var6 = m$$oPyysrK6oqaf9wahnTtxDguMqX1HyFU95OnLhwu9mM2Qa99diNCvnKtKt6O7kvSx2wq9aapvSiRAc8mEldOVoq4SVuYY32RBH;
         return !var6.contains(var7);
      } else {
         return false;
      }
   }

   private boolean m$$GqD8ZtMyiygzQ4thiVL4bYLJj2v8scgQ3vu4Fkay8kffSj8Ishwle2w6SggqnAlS30JQiT38Zc7PGsrLbZg4Om0bSuj4DUzrp(int var1) {
      MioType0042 var2 = this.m$$kdaRLcFzplxOzJ2UDj4HtsHfwZLN3QhoT3S9dt4QETTs9yEPw9syRwvR1DzgUudA4r8WjMWPC2Q58432uKeMRcLlZrzKWNBJS;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var5 = (((2132765096 ^ var1 + 18) + 18 >>> 18 | (2132765096 ^ var1 + 18) + 18 << 14) ^ protectionSeed) - 18;
         MioType0042 var4 = this.m$$kdaRLcFzplxOzJ2UDj4HtsHfwZLN3QhoT3S9dt4QETTs9yEPw9syRwvR1DzgUudA4r8WjMWPC2Q58432uKeMRcLlZrzKWNBJS;
         if (var4.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var5)) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      m[0] = "x+S\u000eUss$BA9p}&@\u000e\u0015";
      m[1] = boolean.class;
      n[1] = "java/lang/Boolean";
      m[2] = "vGn\u0011]/xN)\u0019Z45OdXu\u0010(\u0013\u0002:\\\"I\u001a\u000e9\u0004#uu9\u0014Zsn\u001b40c#WN\".P,.J\u000bJN\u000euN$\u0004\u0000\u0014XM\"\u000e\u0001vPM8\u0018Z+So\u000e.Z5#\u00171\u001b~uxiw,\u0001pjqw6w0#c/=f3CV-?Qt,Nx*l";
      m[3] = "FK\u0015'dFHBR/c]\u0005C\u001fn=~etO\u0010>HnD\u0002=>\u0010\u0019\u001cS!ASA^o\u0004[F\u0018ks\rEYYIH\u0004~@Rcw)ddq^P?WG\u0013F\u000b99AoB\t\u001bl|_z}~LBdM_:K\u001bq}c\u000fUybv\u0002\fDbd\u0016\r-|QFA\\\u0003i";
      m[4] = "0!\u0005G<\n;.\u0014\b]\u00040%\u0010R";
      m[5] = "Ld}X3\\Rlg\u0017T]CwjMr[";
      m[6] = "=Dw]|\u0010=D`\u0001p\u001f'\u000f`\u001fp\n ~0J'L";
      m[7] = "=%\u0005\"\t@=%\u0012~\u0005O'n\u0012`\u0005Z \u001fC?Q\u0019";
      m[8] = "&\u000f\u000eZE,&\u000f\u0019\u0006I#<D\u0019\u0018I6;5H@\u001b";
      m[9] = "u;c%M~u;tyAqoptgAdh\u0001!8\u0018";
      m[10] = "k<F\n\u0004Zk<QV\bUqwQH\b@v\u0006\u0000\u0017Z\u000b";
      m[11] = "\u00125C\u0003\u0004F\u00125T_\bI\b~TA\b\\\u000f\u000f\u0005\u001bQ\u001f";
      m[12] = "|Kue)-rB2m.6?C\u007f,q\u000f\"M9b0%WZ/:*\u0018 L8E(&W_\u0011K6\u0016V\u001f\u001eb5\u0013b^!`\u0019{'d\fP&qTX\u001c`\t+H_0i\u0004-~W\u001d8r'!Y-n\u0013v@O(\\\u0014rvt:0\u00172FjlF\n\u001aPA\u001e=0\u0004wV/Qtf|\n\u007f\\\b\u001brtnf\u0014,xF0i(+dh\u0002Y-\u0006cz=<%7#j\u0018Y4\u0006\u007f^:x7\u0003RI\u0016ys+e[\u000185sfM\u00011\u0017/\\m\u0002Bp\u0011e\u0019.a\u0017 ta\bq\u0011\u001a@|6F#)K]\u0016g\u00116BH-{wu_l2E";
      m[13] = "J2|\n!\tJ2kV-\u0006PykH-\u0013W\b<\u0011tW";
      m[14] = "\u0005p\n/yl\u0005p\u001dsuc\u001f;\u001dmuv\u0018JL2,";
      m[15] = void.class;
      n[15] = "java/lang/Void";
      m[16] = "+\b0gqp%\u0001wovkh\u0000:.)Ru\u000e|`hx\u0000\u0019j8rEw\u000f}Gp{\u0000\u001cTInK\u0001\\[`mN5\u001ddbA&p'IR~,\u0003\u001bYbQv\u001f\u001cuk\\p)\u0014X:*zv\u001ahlK+\u0017\fm^L/!7\u007f2Oo\u0011))DRG\u0007\u0002[?hY \u0015jS,";
      m[17] = int.class;
      n[17] = "java/lang/Integer";
      m[18] = "\u00047<v\u000ee\u00047+*\u0002j\u001e|+4\u0002\u007f\u0019\ryaQ>";
      m[19] = "z\u000f\u0011U\"wz\u000f\u0006\t.x`D\u0006\u0017.mg5WMz";
      m[20] = double.class;
      n[20] = "java/lang/Double";
      m[21] = "\rBi\u000bAZ\u0013JsD#F\u0014W";
      m[22] = "ovR]\u001cAa\u007f\u0015U\u001bZ,~X\u0014\u001aj4]NF%GM!,W>{x~\u001f\u007f\u0006xfq&\u00000\u0016`U)\u0003$z:C;Q\u001eCxz4i1eLb3\u00051eLiKT\u0011\u00193!>eMJNW\u0013Q\u000fyDZ\u0010\t\u0005\u001fxf\u0016T'aNi>f\u0001FOtIj1z;`/E#";
      m[23] = "oX\u007fo\u00054oXh3\t;u\u0013h-\t.rb9s\\e";
      m[24] = "t\u0005;x.2t\u0005,$\"=nN,:\"(i?}cz";
      m[25] = "\u0018AgXy>\u0018Ap\u0004u1\u0002\np\u001au$\u0005{!E-s\u0015Hr\u0005g\bD\u0010#";
      m[26] = "\u001f5cl\u0002\u0005\u0011<$d\u0005\u001e\\=i%#\u000e\u0018\b\u00004/\u001e\u001d\u0015 E8$\u00042\u0006t=,\u0006a\u0017V\n%\u0005\u00139b\u0011\u0004#\u001b4l-#\u0013g5E%]?\u001f\u001eE\u0019\u000f7){b\u0011=\u0013f'B\u0019'$\u001b)r\u0018\u0006\u0016\u0015+L\u0018X(\u0016zF2R:&86\r0\u0019\u0007\u000br\u0000\u0003\u001b;\u0006@]";
      m[27] = "i,J\u0013\u0004gi,]O\bhsg]Q\b}t\u0016\f\u000eP";
      m[28] = "]*k\u0006s1]*|Z\u007f>Ga|D\u007f+@\u0010.\u0019+i\u0006";
      m[29] = "\tC2u\u0019v\tC%)\u0015y\u0013\b%7\u0015l\u0014yrmM)";
      m[30] = "ent\u001bOv{fnT2f{";
      m[31] = "\u000f\t\f \b\f\u0001\u0000K(\u000f\u0017L\u0001\u0006i$ \u0015)G!*U-\u0001g~\r$\r\bs+/[T+F&\u00182\u0010[U9T\r\u0000\u001fJ\u001b(&,\nD\n#, [W'#,:(E'\u00000\u0011\rv\n 4'\u001bKu,*3\u000eI\f+TP\u000bJ\u001bW:\u0016<h!\u0006\u0005V9\u0015\u0000-\u00066Ug\u0000 ";
      m[32] = long.class;
      n[32] = "java/lang/Long";
      m[33] = "I\b\u0016sHhG\u0001Q{Os\n\u0000\u001c:\u0010Jr\u001f\u000b{k]C5LSwmEUl\\q1G\u0005zGS\u007fgZy'd}a\tnmLkQ8m[Ga\u0016Y}.OvH\\[mM0UYlR\u0014EV \u000fvSPm\\\\gfsh(hlX@s!JLLc\u0012\tU[No`U@)H";
      m[34] = "\u001dB\u0017&\nb\u001dB\u0000z\u0006m\u0007\t\u0000d\u0006x\u0000xR?S<";
      m[35] = "l\u0016\u0018?\u001f\u0013g\u0019\tpw\u0013i\u0016\u001a";
      m[36] = float.class;
      n[36] = "java/lang/Float";
      m[37] = "{fr4\bMuo5<\u000fV8nx}\t`O6\u0004\u0015\u0007Znb\n:)Lo`6h'w\u007f@;+\ntE3\ta\u0016\u0014Le\u0006\u0012\u0005\u0017lu95\bvrm-.\u0003nbZ?#\u0002\u0016Xk\u001bmWdQLe\u0011\u0010[Cg\u0012\u0012\u0018Jlg\u001b)\rt&Td6\u0005QGP\u0015\f#\u0013FFj:\b";
      m[38] = "H0yjTjH0n6XeR{n(XpU\n9q\u00014\u00026a%Jpya;r\f";
      m[39] = "JbO\b:\u0011H|\u0006k1\nWyP\u00126";
      m[40] = "\tys\u000e2h\u0014l+,se\fj";
      m[41] = "U^w>\u0002\u0016KVmqJ\u0016Q\\u6C\r\u0011os:H\n\\^u:";
      m[42] = ">q_\\]\n>qH\u0000Q\u0005$:H\u001eQ\u0010#K\u001cF\u0006";
      m[43] = "zd\u000e$\u001cgzd\u0019x\u0010h`/\u0019f\u0010}g^K=H7";
      m[44] = "m?wMcCm?`\u0011oLwt`\u000foYp\u00052T7\u0018";
      m[45] = "\u001fy\u0017\u000b\u0004\u0000\u0012`\u001aVa\u000e\u0012\u0005\u001dY\u0006\u0007\u0005b^H_Q|>IQ\u000f\u0010\u001b}X\bYiGjAX\u0018\u000e\u0004{\u0018\u000eaR\u0013bHO\u0006\u0011\u0002;\u001e6Z\u0006\u001bk_Q\u0019\u0017B=&\r\u000e\u000e\u0012|AN\u001fWD\u0005EJPT\u0019lHS]\t|";
      m[46] = "6\u0004#Pl1}\u001c$I\u0001-`\u0012?7:$j\f:Py53ZC";
      m[47] = "p\nsH0\u0005kI%KLXqG_V0BK\\[S+Pk;\u007fFpS/CdU4D\u0017C)Jp\\f\u0002*M!9";
      m[48] = "_EY\u001cu\u0017\u0001\\N\u0012\u0005\u0013\u000fEB\u0015i![\t\u0012J;v_EY\u001cu\u0017\u0001\\N\u0012\u0005K\u001eBL\u0002d\u0015\u0007UBr";
      m[49] = "uU\u001b\u0010\u001c\u0016$\u0013\u000e\u0010vC3\u0003[\u0017\u0014z!h%qI}]i,R5\u0019p\u0012\u0000d,\u0016bm\u001fR'yg@3k\u000bxZA3n\u000b_[o;\u0016\u001cI'\u001f\u000fj\u0006O$\u00123[\u000b\u001c!h3IKHfS\u0006\u0017Ga_d\"V<z P>\u0019\u001d|$vZT:_|WYF8C/c\u000b)\u001cW#EYQ\u0007DgRa\u0015\u001cCa\u0013\u001eI\u0016_x/";
      m[50] = "\rT\u0016O\u0017\u000b\u0004J\u001d\u001alW\u0003D\u0004M\u0000eT\u0003Z\u0015]2QH\u0002\u0015\u0001N\u0005W\u001e\u0011lP\rR\tI\u0013P\u0000I\u0004*";
      m[51] = "\u0001u'C\f|\u000b8}\u001e0J!|\u0013*Qs\ng\u007f!\r!\u001bD\u001d?\u000fA<c&\u0000U XD%\tA <Dx\u001byC\u0014Z\u0012FOA,I+\u0010M|':(G~u+c\r\u0001|b<k\u001f'hc:Ts1t}%; \u0001BvYG%&`^\u000b=\u0013 ps/C2Bph\u0005H\u0002{Uz\f;}\u001e\u000fi\u001c\u007fB\u0011A$\u000f<:\nR`\u0018\u0004";
      m[52] = "MQj\u007fYc\u0016Wsh%v\u0011UreIDE\u0011*?%.\u0000R|rDp\u0019Er\u0002";
      m[53] = "[XL|\u0019+\u000fGPxt2\tTJ$\u0018\u0000^\u0016\u0010zDW\u000fTQ9D+XWH\"th\bQT~L.\u0007TNC\u0018<\u000bEE<\u00192\u000b\u0011*";
      m[54] = "5D\u001e8\u0005&$M@;gw$N\u00068\u001bq\"#G7\u0007q5Y\f/\u0000hX";
      m[55] = "zKZd\u00112!MCsm'&OB~\u0001\u0015r\f\u0013%UB&\u000b@#\u0016,vB\u001e{m";
      m[56] = "-* $_V|l5$5\u0003k|5E{\u001a\u001fke~X\u001a\u0015\u00166ym\u0019:\u001d\u0011^~\u0000\u0003`bvw\u000b\n\b\u0007me\u000f=3;L\u0004\u000b}>&yN\\\u001a\u0010\u0002@G'x<\u001e}\n+\u0000`kRP7\u0018/&_u+87bad\ry\u0013<Fg(.\u001d\u001f\u007fe ,\u000eboo\t}\n\u001d\u001dH\u0001|.*r_\u00065oZwDZ-h\"lW\u001e:PcvI\u000b9;a,W\fG";
      m[57] = "\\Su\"\u0012\u0016\u001d\u0002`7r\u0016\u000bDT2\u0016\u0004\u000b814\u0015\u0017\u001f_r%LAf";
      m[58] = "F58VBI\u001dm(IrR\u000bz\u0005k7s\u001f\t\u001fU1y\u001b0\u0004A\u001epg\u001d\u0003q-\u0007N\u001b\u0012\u00125~e-)\u0014\u000b\u000f\u001c\b,\u0016O}j\u001f\u0003O \u0007}5&o\u0000|\u001e1y\u0013\tH\u001f1sd4Hx0,\u007f0vl$\r\u007f\"X|\u0016z\u0012\u0018{\u001a\u0018\u001e\u007f\u0002v\u0018\u00163\u0010HOdj,/\u0018F\u001b<{W\u0003U_+CMJIE9$\u0015\tWNV";
      m[59] = "r/\u007fCF7r\"dN%-}0uII\u001f/v-\u0014\u001eH)'iC[#+}wD%";
      m[60] = "\u001b0F\u000fCO@6_\u0018?ZG4^\u0015Sh\u001by\u0000r\u0000SS6\u0003JF\\V,>CGGW4N\u0018A^@H";
      m[61] = "Ox\u007fTI\u0017\u0015=)\u0018x\u0011\u001b~Z\\\u0011\u0015\u0010\u0002/M\u0004\u0007\bi-\u0017\u001a\u0000vhg\u001a\u0012R\u000est^\u0005j\u001fsn\u0017I\u000eLyq\u001cx";
      m[62] = "b~3tg$y=ew\u001bva(<wEqa28\u000bc$xs0z\"'\u007f\"U";
      m[63] = "s\u001fEkj;/\u0015YrV!\"\t@r:\u0013vJ\u001f%mD/\bJ~.}$\u000bCdV";
      m[64] = "\"3NI9D65\u001cC\\C61\u0011\u00140qavNMe&!s@\u001c`D4#\u0010\u0003\\";
      m[65] = "OYv[4tNWv\u000f[nNNyQ7\\\u001a\n(\u000e[fDPpTkwM\u000es6";
      m[66] = "3bAR\u0000Ig}]VmPanG\n\u0001b6,\u001dUQ5c#\u001f\u001f\u0000Sn,\u001d\tm";
      m[67] = "3aJ\u0010q\u001c>'L\u000fA\u0015>$\u0016\u0014-'j`ILA\u001c87\u001b\u001c>\u001d67Os";
      m[68] = "*\u0014Q'i!t\rF)\u0019%z\u0014J.u\u0017.P\u0010p\u0019-/\n\u00102w}fTHI$<l\u0006Z(z%{\b*";
      m[69] = "]#d\u0011\u0014\u0013\u0006{t\u000e$\b\u0010l{\"Z*Z\u0006nT|3q) 0\u001a=U!XQY3B\u0002_V\u001d4ypT4z-A\u0006c\u001az\u0004W D\r]5\u00002\\6\u001c\u0011E+p\t[\u000bm%B\u0001i\u0010L\u001e]8h\u0011\u007f\u000f~-C(M\u0001p\u0011V\bs|x\u000fh\u0004M\u0018[:c\u000fD\u0011RhN\u001c\u0000*'\u0010U\u000fD=\u001fTN\bB|`\bD\u0014[@";
      m[70] = "7IGKwl>\u000bCT\u000fc~\u001by\t3|\fKuj0Ti|E]w`\bl\u0004kPE\fz\u0006mHZ\u001f\u000efvjx?JpkhL.esZ\u007fG\u0002\r\u0001c4@\u0018\\W]eZmk^}5\\lNz\u0002IH\bJ@mU\\/Yprr<4\u0007yCn;,Fx\u000f\u007fX\u0000I{3fw*\u0006\rW5}5\r<";
      m[71] = "`\"O5& a,OaI:a5@?%\b5p\u0019`Ifg5M&\"d=+JX";
      m[72] = "Sain\u0007p\u0018ynwjj\u0001|Od\u001avh>bu\u0007t\u0003<8k\u0000\n";
      m[73] = "!o3_m\f+\"i\u0002Q\u000e>{\u000b\u001a\u000e.8\"\u000e-\r1\u0006w1*?4\u0014c8\u001e\r$\u0019B7;#1,Y\f?\u00120|Q3V=\u000b\bt/93\bzym&\u000e7}Yi-\f\u000b!&=!?8\u001erj?l\u0013\u000f`(\u0015hT\u000bu\u0012*5'?c\t\u0015=\u0002\u0004E\u0018*+\u0012>z$gj\u0007\"p/\u0000)\u0016{&V\u000e \u0010t/2]*\u000f\u007f\u001e";
      m[74] = "&#/2=c-('{G:z:*$+\b-}u}\u007f_n8uy\"=z>'sG";
      m[75] = "t\u007f\u001c%I<yf\u0011x,>peQqM3l\u0003\u0016wK;ndUf\u0012m\u0017:FdA+|8\u001czFU";
      m[76] = "\u001e.h\u0007\b\u0014\u0004s|\n9\u0011\u000f1x\u0007U#\\u'Q9\t\u000e'\"\u001e\\\u0018Spc`";
      m[77] = ":?\u0004\u0019.'a}KB\u001f2jz\u001bNs\u0000>>B\u0017\"WmwGC'/vd\u0003T\u001f";
      m[78] = "/\u0017LFh\u0004s\u001dP_T\u001e~\u0001I_8,*B\u0016\u0007k{,\u0011PFiCj\u001eU\\T";
      m[79] = "^L\u0003j\u0002yO\u0011T+|yN\\\t7\u0010K\u001c\u0011Qa|aD\u001b\u0017 \u0013vCRVP";
      m[80] = "4\u0005\u0019z;\u0016uT\fo[\u001c\"B\u001cy\u0007!wW\u000bL>\u0014d4\u00142k\u0013|+-[&\"W\u000e\u000bl\u001b$0!\"I\u0019\u0018W+<\\\u001b%3\u001f,Z7(c\u001c\u0005~\u001a\u0017t%!l+\u0019S0\u001cJ\u00168o?'g\u001d=|)\"R\u0006?h\u0001<Ng(d\u0003\tf?\u001dA\u0011+L<\u0017^R$\u00031\b2\u0004^{*\u001bv\u0013f:0\u0005c\u0010\r8j\u001bdn";
      m[81] = "C\bgk4\u0002\u0012\ru-\r\u001b\u0010\u0010jra)GV1)2~B\u0000sk0F\u0004\u000fvq\rG\u0016\u0010gkfEL\u000e`\u0015";
      m[82] = "aZpqgQvDp=\n^jEwkfl8\u0006.5\nT6\u0001ealY9\u0003s\f";
      m[83] = "C>\r\u0002s[\u001f4\u0011\u001bOA\u0012(\b\u001b#sFkWLw$Bm\u0017L~T\u0019/X\u0017O";
      m[84] = "~K]$x|$\u000e\u000bhI`<mS9&e*]4o\"}*O_mxc-1";
      m[85] = "i4y\u0001/\u001b81kG\u0016\u0002:,t\u0018z0gk.G\u0016X;)jB.\u001e4,p\u007f)\u00171oy\u0003}\b-k\u0014";
      m[86] = "4\u000b\\(OU\u007f\u001fO!-Uy\u001cI)Q.5\u0013I9W\u0012>\u0018Ap-\u001f|\u000eQ4]Dz\u0017FH\u0012B}\b\u0011pTMx\u0012,!\\V5GHrVI>v";
      m[87] = "2l(\\/Sc*=\\E\u0006t:\"X\u001c#dRi\u0005#\u000e)'+\b\u001c\f\u0004l0:\u0002\u00124T\u0014&: \u0013N\u0010$*>)&\n$\u0003#\u0014n0\\\u0014'`Lm<499j\u001f7,Y\to\u0017>t!\u0004-b\u0001}\u0002=jn\u001b?\u0006b,\u001e\u0001\u0002\t\u0004gc\u0003\f?\u0005/0\u001e(_\u0014Y)e<Rck?\u0000}Z2{R\u000f4_2.*\u0014'\u001b%\u0016;\u0014=Rirh\u001e\"YX";
      m[88] = ":nqu)sk(duC&|8Ww/\b\u000fww+8:\u0012\u007fJ=~\b\u0012_Sq=z\"iW\ns-\u001dT`\u000b|,;U1.9r<Ry\u0005\u001b\u0003\r%K\u0007'z`f2q.-6M7s,?0Jj\u001d\u001a \u0011[@rrsheL\u0001\u0003\u0006\u0000ny\u0013\"\u0006\fHo2\u0007rkM4L)2l~342!(i\u000bu(?=j`wr!:\u0014";
      m[89] = "^Y_\u0011FE\u001c]YA,GLK\u0006`KKH0\fZ\u0010M\u001dH\u0017ITZ%";
      m[90] = "&\u0010\u0011Ej;}\u0016\bR\u0016.z\u0014\t_z\u001c.PP\u0004\u0016&/\nSCxvfT\u000b8'3o\u0015\u0015H|5v\u0002i";
      m[91] = "ab4(c1:d-?\u001f$=f,2s\u0016i%}n.A=\".od/mkp7\u001f";
      m[92] = "\u001b\u0010+TJ?@Rd\u000f{*KU4\u0003\u0017\u0018\u0018\u0013j[EO\u001bU/\n\u000b.EL8\u0004{";
      m[93] = "1J\u001dWDAj\bR\fuTa\u000f\u0002\u0000\u0019f5K[[E1f\u0002^\rMI}\u0011\u001a\u001au";
      m[94] = "\u0017.\u001f\u001a\fL^5\u000beX\u0015A)\f\fT,O)\u001c\b2KM1\f\u001bYI\u0017/\u000be";
      m[95] = "em/\u0019\u007f{$<:\f\u001fqs* ]FTcBk\u0000yy.7)\rF{\u0003|2?Xe3D\u0016#`W\u0014^\u0012!pI.6\b!YT\u0013~2YNPg\\o9nN>z\u001d2v.\u000e\u007f\u0015;.V\u0003=`\u0004'u:zl\u001eeqe<\u001c\u0004X~\u0003wa\u0006VH\u0002?2\u001br(\u0013I+`dp%}2\u0001ay=zP\nn(5>(\u0011}l\"\u00069\u0011g%nbj\u001bx._";
      m[96] = "\\\u0002\u0015< OF_\u00011\u0011JM\u001d\u0005<}x\u001eYYd\u0011RL\u000b_%tC\u0011\\\u001e[";
      m[97] = "RI%P*z\u0013At@Gz\u0007T{v\u0001]E\u0019Ul\u001f.RH'A\u001cs@1B`\u0004{mC_]$M`\u0006P\u0011\fou&pk>eY)\\j$Ub\u0011 \u0016\tSR\u0017Dg\u0002_l$ub$\u007fECd@\u0005mtEe\u0015wct<~`\nYP\"@i-dY\u001d$w&A\u0013\u0006!-vzN\td\u0011}qF@\u001e";
      m[98] = "2\u0013nq\u0015/cU{q\u007fztE}\b\u0004$\u00054u\u00066m\u0013\u0016i*OZ9\u0016H\u0018\u0005T'7h,\u001bxi$V\u0011\u0005Z?W%w>z\u0005\u000ev\u000fDD\u00004i,@N<\u0014t:0geYPr\u0000V$\u0012n\b4Pd2l71g6\u0003q*1]\u001c*X\u0014\u001dQi\u0015Lx\u001cm\t3$HCu=\u0017(7\u001f\u007f!\u000e\u0014\"\u000e#2Ql9\u001dg%i-#\u0003r&\u0002/y\u001duX";
      m[99] = "LTiEQ`\u0017\u0016&\u001e`u\u001c\u0011v\u0012\fGHU/K\\\u0010\u001b\u001c*\u001fXh\u0000\u000fn\b`";
      m[100] = "xi\u001d^q%mp\u001f\u0000\u0000z:?9bps,]\tF<okl\"zJmm\\%ZX\\tV\"t0N}+K\u007fn{P#K_K`Ui\u001bmlGQK&uc[-wFBZ lZ\u0019x{Yl*%{pvvV\u0007\u00070TQR>\u0007IND.Eo{\\r.\u0012TJqI+??9tj~\u0005T;.ty{";
      m[101] = "\u0014\n\u0015>\u0016+O\f\f)j>H\u000e\r$\u0006\f\u001cJUrj6\u001d\u0010W8\u0004fTN\u000fC\u0007cGH\u0016-W*\u0019\u0010m.R9\u001f\t\u0003~\u001bgGr\\;\u0012&Y\u0002\u0007=\u000b1%";
      m[102] = "\\8\tB<r\u0007>\u0010U@g\u0000<\u0011X,U\\qN?}~\u0016.\u0001^#g\u0001 q\u000e8z\u0010<\u0001U>c\u0007@";
      m[103] = "\u0007\u000b U\u0015$VM5U\u007fqA]\u0006,.\u007f?L<0\u0019u\r\u00123\f\u001ei# \u0003\t3n1\u001ff\u0001\u0002.!:\u0003\u00103r\u0015\u0018\"\u00136_\u00024#W\u001eh\u0010#b\u0011Fk\u0006#k3\u001aQ& \u0018T$hR\f;3\u0015y**+5/M7\u0014\u001c\u0007\u001cF\u00164=5\u0003O\u0003\u000f!S@R'\u0010\u001flNq\b\u0000 PEz\u0000IZP\u0015q\u0013M%\f\u001fm\nqj\u0011\u000ft\u000f\n!\u0005\u001c}m\u0018+\u0014N%\tK!\u000bE\u0014";
      m[104] = "=ES (\"l\u0003F Bw{\u0013f`\u000e\"\u0005Clh#c8Mp%>r6am%(C\u0013}K#<\",TF@yl*\u0003gz+cg\\Gw\u0019pg~Ry=v:\u0005V'\u0019}8FOP&Il\u0007k@#Nl\u000f{r}J\u0018DS](@8\u0003n|zx\fBK%\u000eO%EQ\u0019(ckU\u0011a3p/B) )n:AB\"sp=?";
      m[105] = "l^\u0006\t_U7X\u001f\u001e#@0Z\u001e\u0013Ord\u0019OH\u001a%0\u001e\u001cNXK`WB\u0016#";
      m[106] = "JgP\u001e\\\rKiPJ3\u0017Kp_\u0014_%\u001f5\u0007L3C^tB\u000fC\u0018XmUs";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Highlight";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Highlights the block you're looking at.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "blockhighlight";
   }

   static {
      String[] var31 = new String[]{
         "rm\u000f/\b\u0082nR\u00e1\u00ad03*\u0099",
         "\u000f\\\u00c7\u00a7\u001f\u00f8e3Sp\u00b0gZs\u000e\u00c5\u0089\u00f9\u00b3\u00d6Y\u00a5`\u0097\u00a9[\u0093w\u00d7\u00a5t]e\u00c3\u008f\u00fb\u001b/\u0000",
         "oH\u00cb%\u009e\u00a8U9U"
      };
      e = var31;
      String[] var32 = new String[3];
      f = var32;
      long[] var33 = new long[]{
         2890678628805255077L,
         -670854745411413498L,
         -7522575888377555578L,
         5907658885680208604L,
         -1224677485318798567L,
         -2441410356792175756L,
         -2915872414039496322L,
         -3693731223480712732L,
         4186341640456620796L,
         6317267740876975505L,
         4961881131537771229L,
         -1881088951005784624L,
         -994761410730656773L,
         -4409690016060541861L,
         8457516577231621887L,
         6645705247858611695L,
         4063683645438030479L,
         -6854152801881562160L,
         -7326566345421172885L,
         3872160543708713302L,
         4113141073703570708L,
         8813577337897482783L,
         -4784990459035202115L,
         3172778345578584376L,
         7909740035773202652L,
         -3733856061307149807L,
         -2471895750114777794L,
         9120173185140775747L,
         7945854702765620009L,
         -5046112432509641047L,
         -8742544781313598238L,
         6954374144583594955L,
         -5097089652391530492L,
         6882025913112767266L,
         -1594145449860866159L,
         4036197841782576964L,
         1890703511616934224L,
         8361164498487421913L,
         2875157649161855291L,
         961434372710633509L,
         -1018257682970417395L,
         -4060810226783658294L,
         -7767556673158044483L,
         8274714799671171044L,
         2169586962246197720L,
         -1531305983974589746L,
         532097583797028538L,
         -8857391992195320610L,
         3537236422151525358L,
         1221884758355320902L,
         7577756490598765769L,
         8445130853033682305L,
         -1532714176579507350L,
         9122215073920037479L,
         -617935496209070003L,
         -8036166788550160937L,
         -2340044159807968299L,
         -336337875316936299L,
         5451254229797189003L,
         5847407089819664626L,
         6134002161946607934L
      };
      g = var33;
      Integer[] var34 = new Integer[61];
      h = var34;
      long[] var35 = new long[]{
         6214138224669115691L,
         8011869815503144183L,
         -7851355973952405734L,
         7241707291320794879L,
         4529447357040054253L,
         5247386328748380350L,
         -3073184103699712080L,
         4620876527017973781L
      };
      i = var35;
      Long[] var36 = new Long[8];
      j = var36;
      Object[] var37 = new Object[]{
         "x+S\u000eUss$BA9p}&@\u000e\u0015",
         boolean.class,
         "vGn\u0011]/xN)\u0019Z45OdXu\u0010(\u0013\u0002:\\\"I\u001a\u000e9\u0004#uu9\u0014Zsn\u001b40c#WN\".P,.J\u000bJN\u000euN$\u0004\u0000\u0014XM\"\u000e\u0001vPM8\u0018Z+So\u000e.Z5#\u00171\u001b~uxiw,\u0001pjqw6w0#c/=f3CV-?Qt,Nx*l",
         "FK\u0015'dFHBR/c]\u0005C\u001fn=~etO\u0010>HnD\u0002=>\u0010\u0019\u001cS!ASA^o\u0004[F\u0018ks\rEYYIH\u0004~@Rcw)ddq^P?WG\u0013F\u000b99AoB\t\u001bl|_z}~LBdM_:K\u001bq}c\u000fUybv\u0002\fDbd\u0016\r-|QFA\\\u0003i",
         "0!\u0005G<\n;.\u0014\b]\u00040%\u0010R",
         "Ld}X3\\Rlg\u0017T]CwjMr[",
         "=Dw]|\u0010=D`\u0001p\u001f'\u000f`\u001fp\n ~0J'L",
         "=%\u0005\"\t@=%\u0012~\u0005O'n\u0012`\u0005Z \u001fC?Q\u0019",
         "&\u000f\u000eZE,&\u000f\u0019\u0006I#<D\u0019\u0018I6;5H@\u001b",
         "u;c%M~u;tyAqoptgAdh\u0001!8\u0018",
         "k<F\n\u0004Zk<QV\bUqwQH\b@v\u0006\u0000\u0017Z\u000b",
         "\u00125C\u0003\u0004F\u00125T_\bI\b~TA\b\\\u000f\u000f\u0005\u001bQ\u001f",
         "|Kue)-rB2m.6?C\u007f,q\u000f\"M9b0%WZ/:*\u0018 L8E(&W_\u0011K6\u0016V\u001f\u001eb5\u0013b^!`\u0019{'d\fP&qTX\u001c`\t+H_0i\u0004-~W\u001d8r'!Y-n\u0013v@O(\\\u0014rvt:0\u00172FjlF\n\u001aPA\u001e=0\u0004wV/Qtf|\n\u007f\\\b\u001brtnf\u0014,xF0i(+dh\u0002Y-\u0006cz=<%7#j\u0018Y4\u0006\u007f^:x7\u0003RI\u0016ys+e[\u000185sfM\u00011\u0017/\\m\u0002Bp\u0011e\u0019.a\u0017 ta\bq\u0011\u001a@|6F#)K]\u0016g\u00116BH-{wu_l2E",
         "J2|\n!\tJ2kV-\u0006PykH-\u0013W\b<\u0011tW",
         "\u0005p\n/yl\u0005p\u001dsuc\u001f;\u001dmuv\u0018JL2,",
         void.class,
         "+\b0gqp%\u0001wovkh\u0000:.)Ru\u000e|`hx\u0000\u0019j8rEw\u000f}Gp{\u0000\u001cTInK\u0001\\[`mN5\u001ddbA&p'IR~,\u0003\u001bYbQv\u001f\u001cuk\\p)\u0014X:*zv\u001ahlK+\u0017\fm^L/!7\u007f2Oo\u0011))DRG\u0007\u0002[?hY \u0015jS,",
         int.class,
         "\u00047<v\u000ee\u00047+*\u0002j\u001e|+4\u0002\u007f\u0019\ryaQ>",
         "z\u000f\u0011U\"wz\u000f\u0006\t.x`D\u0006\u0017.mg5WMz",
         double.class,
         "\rBi\u000bAZ\u0013JsD#F\u0014W",
         "ovR]\u001cAa\u007f\u0015U\u001bZ,~X\u0014\u001aj4]NF%GM!,W>{x~\u001f\u007f\u0006xfq&\u00000\u0016`U)\u0003$z:C;Q\u001eCxz4i1eLb3\u00051eLiKT\u0011\u00193!>eMJNW\u0013Q\u000fyDZ\u0010\t\u0005\u001fxf\u0016T'aNi>f\u0001FOtIj1z;`/E#",
         "oX\u007fo\u00054oXh3\t;u\u0013h-\t.rb9s\\e",
         "t\u0005;x.2t\u0005,$\"=nN,:\"(i?}cz",
         "\u0018AgXy>\u0018Ap\u0004u1\u0002\np\u001au$\u0005{!E-s\u0015Hr\u0005g\bD\u0010#",
         "\u001f5cl\u0002\u0005\u0011<$d\u0005\u001e\\=i%#\u000e\u0018\b\u00004/\u001e\u001d\u0015 E8$\u00042\u0006t=,\u0006a\u0017V\n%\u0005\u00139b\u0011\u0004#\u001b4l-#\u0013g5E%]?\u001f\u001eE\u0019\u000f7){b\u0011=\u0013f'B\u0019'$\u001b)r\u0018\u0006\u0016\u0015+L\u0018X(\u0016zF2R:&86\r0\u0019\u0007\u000br\u0000\u0003\u001b;\u0006@]",
         "i,J\u0013\u0004gi,]O\bhsg]Q\b}t\u0016\f\u000eP",
         "]*k\u0006s1]*|Z\u007f>Ga|D\u007f+@\u0010.\u0019+i\u0006",
         "\tC2u\u0019v\tC%)\u0015y\u0013\b%7\u0015l\u0014yrmM)",
         "ent\u001bOv{fnT2f{",
         "\u000f\t\f \b\f\u0001\u0000K(\u000f\u0017L\u0001\u0006i$ \u0015)G!*U-\u0001g~\r$\r\bs+/[T+F&\u00182\u0010[U9T\r\u0000\u001fJ\u001b(&,\nD\n#, [W'#,:(E'\u00000\u0011\rv\n 4'\u001bKu,*3\u000eI\f+TP\u000bJ\u001bW:\u0016<h!\u0006\u0005V9\u0015\u0000-\u00066Ug\u0000 ",
         long.class,
         "I\b\u0016sHhG\u0001Q{Os\n\u0000\u001c:\u0010Jr\u001f\u000b{k]C5LSwmEUl\\q1G\u0005zGS\u007fgZy'd}a\tnmLkQ8m[Ga\u0016Y}.OvH\\[mM0UYlR\u0014EV \u000fvSPm\\\\gfsh(hlX@s!JLLc\u0012\tU[No`U@)H",
         "\u001dB\u0017&\nb\u001dB\u0000z\u0006m\u0007\t\u0000d\u0006x\u0000xR?S<",
         "l\u0016\u0018?\u001f\u0013g\u0019\tpw\u0013i\u0016\u001a",
         float.class,
         "{fr4\bMuo5<\u000fV8nx}\t`O6\u0004\u0015\u0007Znb\n:)Lo`6h'w\u007f@;+\ntE3\ta\u0016\u0014Le\u0006\u0012\u0005\u0017lu95\bvrm-.\u0003nbZ?#\u0002\u0016Xk\u001bmWdQLe\u0011\u0010[Cg\u0012\u0012\u0018Jlg\u001b)\rt&Td6\u0005QGP\u0015\f#\u0013FFj:\b",
         "H0yjTjH0n6XeR{n(XpU\n9q\u00014\u00026a%Jpya;r\f",
         "JbO\b:\u0011H|\u0006k1\nWyP\u00126",
         "\tys\u000e2h\u0014l+,se\fj",
         "U^w>\u0002\u0016KVmqJ\u0016Q\\u6C\r\u0011os:H\n\\^u:",
         ">q_\\]\n>qH\u0000Q\u0005$:H\u001eQ\u0010#K\u001cF\u0006",
         "zd\u000e$\u001cgzd\u0019x\u0010h`/\u0019f\u0010}g^K=H7",
         "m?wMcCm?`\u0011oLwt`\u000foYp\u00052T7\u0018",
         "\u001fy\u0017\u000b\u0004\u0000\u0012`\u001aVa\u000e\u0012\u0005\u001dY\u0006\u0007\u0005b^H_Q|>IQ\u000f\u0010\u001b}X\bYiGjAX\u0018\u000e\u0004{\u0018\u000eaR\u0013bHO\u0006\u0011\u0002;\u001e6Z\u0006\u001bk_Q\u0019\u0017B=&\r\u000e\u000e\u0012|AN\u001fWD\u0005EJPT\u0019lHS]\t|",
         "6\u0004#Pl1}\u001c$I\u0001-`\u0012?7:$j\f:Py53ZC",
         "p\nsH0\u0005kI%KLXqG_V0BK\\[S+Pk;\u007fFpS/CdU4D\u0017C)Jp\\f\u0002*M!9",
         "_EY\u001cu\u0017\u0001\\N\u0012\u0005\u0013\u000fEB\u0015i![\t\u0012J;v_EY\u001cu\u0017\u0001\\N\u0012\u0005K\u001eBL\u0002d\u0015\u0007UBr",
         "uU\u001b\u0010\u001c\u0016$\u0013\u000e\u0010vC3\u0003[\u0017\u0014z!h%qI}]i,R5\u0019p\u0012\u0000d,\u0016bm\u001fR'yg@3k\u000bxZA3n\u000b_[o;\u0016\u001cI'\u001f\u000fj\u0006O$\u00123[\u000b\u001c!h3IKHfS\u0006\u0017Ga_d\"V<z P>\u0019\u001d|$vZT:_|WYF8C/c\u000b)\u001cW#EYQ\u0007DgRa\u0015\u001cCa\u0013\u001eI\u0016_x/",
         "\rT\u0016O\u0017\u000b\u0004J\u001d\u001alW\u0003D\u0004M\u0000eT\u0003Z\u0015]2QH\u0002\u0015\u0001N\u0005W\u001e\u0011lP\rR\tI\u0013P\u0000I\u0004*",
         "\u0001u'C\f|\u000b8}\u001e0J!|\u0013*Qs\ng\u007f!\r!\u001bD\u001d?\u000fA<c&\u0000U XD%\tA <Dx\u001byC\u0014Z\u0012FOA,I+\u0010M|':(G~u+c\r\u0001|b<k\u001f'hc:Ts1t}%; \u0001BvYG%&`^\u000b=\u0013 ps/C2Bph\u0005H\u0002{Uz\f;}\u001e\u000fi\u001c\u007fB\u0011A$\u000f<:\nR`\u0018\u0004",
         "MQj\u007fYc\u0016Wsh%v\u0011UreIDE\u0011*?%.\u0000R|rDp\u0019Er\u0002",
         "[XL|\u0019+\u000fGPxt2\tTJ$\u0018\u0000^\u0016\u0010zDW\u000fTQ9D+XWH\"th\bQT~L.\u0007TNC\u0018<\u000bEE<\u00192\u000b\u0011*",
         "5D\u001e8\u0005&$M@;gw$N\u00068\u001bq\"#G7\u0007q5Y\f/\u0000hX",
         "zKZd\u00112!MCsm'&OB~\u0001\u0015r\f\u0013%UB&\u000b@#\u0016,vB\u001e{m",
         "-* $_V|l5$5\u0003k|5E{\u001a\u001fke~X\u001a\u0015\u00166ym\u0019:\u001d\u0011^~\u0000\u0003`bvw\u000b\n\b\u0007me\u000f=3;L\u0004\u000b}>&yN\\\u001a\u0010\u0002@G'x<\u001e}\n+\u0000`kRP7\u0018/&_u+87bad\ry\u0013<Fg(.\u001d\u001f\u007fe ,\u000eboo\t}\n\u001d\u001dH\u0001|.*r_\u00065oZwDZ-h\"lW\u001e:PcvI\u000b9;a,W\fG",
         "\\Su\"\u0012\u0016\u001d\u0002`7r\u0016\u000bDT2\u0016\u0004\u000b814\u0015\u0017\u001f_r%LAf",
         "F58VBI\u001dm(IrR\u000bz\u0005k7s\u001f\t\u001fU1y\u001b0\u0004A\u001epg\u001d\u0003q-\u0007N\u001b\u0012\u00125~e-)\u0014\u000b\u000f\u001c\b,\u0016O}j\u001f\u0003O \u0007}5&o\u0000|\u001e1y\u0013\tH\u001f1sd4Hx0,\u007f0vl$\r\u007f\"X|\u0016z\u0012\u0018{\u001a\u0018\u001e\u007f\u0002v\u0018\u00163\u0010HOdj,/\u0018F\u001b<{W\u0003U_+CMJIE9$\u0015\tWNV",
         "r/\u007fCF7r\"dN%-}0uII\u001f/v-\u0014\u001eH)'iC[#+}wD%",
         "\u001b0F\u000fCO@6_\u0018?ZG4^\u0015Sh\u001by\u0000r\u0000SS6\u0003JF\\V,>CGGW4N\u0018A^@H",
         "Ox\u007fTI\u0017\u0015=)\u0018x\u0011\u001b~Z\\\u0011\u0015\u0010\u0002/M\u0004\u0007\bi-\u0017\u001a\u0000vhg\u001a\u0012R\u000est^\u0005j\u001fsn\u0017I\u000eLyq\u001cx",
         "b~3tg$y=ew\u001bva(<wEqa28\u000bc$xs0z\"'\u007f\"U",
         "s\u001fEkj;/\u0015YrV!\"\t@r:\u0013vJ\u001f%mD/\bJ~.}$\u000bCdV",
         "\"3NI9D65\u001cC\\C61\u0011\u00140qavNMe&!s@\u001c`D4#\u0010\u0003\\",
         "OYv[4tNWv\u000f[nNNyQ7\\\u001a\n(\u000e[fDPpTkwM\u000es6",
         "3bAR\u0000Ig}]VmPanG\n\u0001b6,\u001dUQ5c#\u001f\u001f\u0000Sn,\u001d\tm",
         "3aJ\u0010q\u001c>'L\u000fA\u0015>$\u0016\u0014-'j`ILA\u001c87\u001b\u001c>\u001d67Os",
         "*\u0014Q'i!t\rF)\u0019%z\u0014J.u\u0017.P\u0010p\u0019-/\n\u00102w}fTHI$<l\u0006Z(z%{\b*",
         "]#d\u0011\u0014\u0013\u0006{t\u000e$\b\u0010l{\"Z*Z\u0006nT|3q) 0\u001a=U!XQY3B\u0002_V\u001d4ypT4z-A\u0006c\u001az\u0004W D\r]5\u00002\\6\u001c\u0011E+p\t[\u000bm%B\u0001i\u0010L\u001e]8h\u0011\u007f\u000f~-C(M\u0001p\u0011V\bs|x\u000fh\u0004M\u0018[:c\u000fD\u0011RhN\u001c\u0000*'\u0010U\u000fD=\u001fTN\bB|`\bD\u0014[@",
         "7IGKwl>\u000bCT\u000fc~\u001by\t3|\fKuj0Ti|E]w`\bl\u0004kPE\fz\u0006mHZ\u001f\u000efvjx?JpkhL.esZ\u007fG\u0002\r\u0001c4@\u0018\\W]eZmk^}5\\lNz\u0002IH\bJ@mU\\/Yprr<4\u0007yCn;,Fx\u000f\u007fX\u0000I{3fw*\u0006\rW5}5\r<",
         "`\"O5& a,OaI:a5@?%\b5p\u0019`Ifg5M&\"d=+JX",
         "Sain\u0007p\u0018ynwjj\u0001|Od\u001avh>bu\u0007t\u0003<8k\u0000\n",
         "!o3_m\f+\"i\u0002Q\u000e>{\u000b\u001a\u000e.8\"\u000e-\r1\u0006w1*?4\u0014c8\u001e\r$\u0019B7;#1,Y\f?\u00120|Q3V=\u000b\bt/93\bzym&\u000e7}Yi-\f\u000b!&=!?8\u001erj?l\u0013\u000f`(\u0015hT\u000bu\u0012*5'?c\t\u0015=\u0002\u0004E\u0018*+\u0012>z$gj\u0007\"p/\u0000)\u0016{&V\u000e \u0010t/2]*\u000f\u007f\u001e",
         "&#/2=c-('{G:z:*$+\b-}u}\u007f_n8uy\"=z>'sG",
         "t\u007f\u001c%I<yf\u0011x,>peQqM3l\u0003\u0016wK;ndUf\u0012m\u0017:FdA+|8\u001czFU",
         "\u001e.h\u0007\b\u0014\u0004s|\n9\u0011\u000f1x\u0007U#\\u'Q9\t\u000e'\"\u001e\\\u0018Spc`",
         ":?\u0004\u0019.'a}KB\u001f2jz\u001bNs\u0000>>B\u0017\"WmwGC'/vd\u0003T\u001f",
         "/\u0017LFh\u0004s\u001dP_T\u001e~\u0001I_8,*B\u0016\u0007k{,\u0011PFiCj\u001eU\\T",
         "^L\u0003j\u0002yO\u0011T+|yN\\\t7\u0010K\u001c\u0011Qa|aD\u001b\u0017 \u0013vCRVP",
         "4\u0005\u0019z;\u0016uT\fo[\u001c\"B\u001cy\u0007!wW\u000bL>\u0014d4\u00142k\u0013|+-[&\"W\u000e\u000bl\u001b$0!\"I\u0019\u0018W+<\\\u001b%3\u001f,Z7(c\u001c\u0005~\u001a\u0017t%!l+\u0019S0\u001cJ\u00168o?'g\u001d=|)\"R\u0006?h\u0001<Ng(d\u0003\tf?\u001dA\u0011+L<\u0017^R$\u00031\b2\u0004^{*\u001bv\u0013f:0\u0005c\u0010\r8j\u001bdn",
         "C\bgk4\u0002\u0012\ru-\r\u001b\u0010\u0010jra)GV1)2~B\u0000sk0F\u0004\u000fvq\rG\u0016\u0010gkfEL\u000e`\u0015",
         "aZpqgQvDp=\n^jEwkfl8\u0006.5\nT6\u0001ealY9\u0003s\f",
         "C>\r\u0002s[\u001f4\u0011\u001bOA\u0012(\b\u001b#sFkWLw$Bm\u0017L~T\u0019/X\u0017O",
         "~K]$x|$\u000e\u000bhI`<mS9&e*]4o\"}*O_mxc-1",
         "i4y\u0001/\u001b81kG\u0016\u0002:,t\u0018z0gk.G\u0016X;)jB.\u001e4,p\u007f)\u00171oy\u0003}\b-k\u0014",
         "4\u000b\\(OU\u007f\u001fO!-Uy\u001cI)Q.5\u0013I9W\u0012>\u0018Ap-\u001f|\u000eQ4]Dz\u0017FH\u0012B}\b\u0011pTMx\u0012,!\\V5GHrVI>v",
         "2l(\\/Sc*=\\E\u0006t:\"X\u001c#dRi\u0005#\u000e)'+\b\u001c\f\u0004l0:\u0002\u00124T\u0014&: \u0013N\u0010$*>)&\n$\u0003#\u0014n0\\\u0014'`Lm<499j\u001f7,Y\to\u0017>t!\u0004-b\u0001}\u0002=jn\u001b?\u0006b,\u001e\u0001\u0002\t\u0004gc\u0003\f?\u0005/0\u001e(_\u0014Y)e<Rck?\u0000}Z2{R\u000f4_2.*\u0014'\u001b%\u0016;\u0014=Rirh\u001e\"YX",
         ":nqu)sk(duC&|8Ww/\b\u000fww+8:\u0012\u007fJ=~\b\u0012_Sq=z\"iW\ns-\u001dT`\u000b|,;U1.9r<Ry\u0005\u001b\u0003\r%K\u0007'z`f2q.-6M7s,?0Jj\u001d\u001a \u0011[@rrsheL\u0001\u0003\u0006\u0000ny\u0013\"\u0006\fHo2\u0007rkM4L)2l~342!(i\u000bu(?=j`wr!:\u0014",
         "^Y_\u0011FE\u001c]YA,GLK\u0006`KKH0\fZ\u0010M\u001dH\u0017ITZ%",
         "&\u0010\u0011Ej;}\u0016\bR\u0016.z\u0014\t_z\u001c.PP\u0004\u0016&/\nSCxvfT\u000b8'3o\u0015\u0015H|5v\u0002i",
         "ab4(c1:d-?\u001f$=f,2s\u0016i%}n.A=\".od/mkp7\u001f",
         "\u001b\u0010+TJ?@Rd\u000f{*KU4\u0003\u0017\u0018\u0018\u0013j[EO\u001bU/\n\u000b.EL8\u0004{",
         "1J\u001dWDAj\bR\fuTa\u000f\u0002\u0000\u0019f5K[[E1f\u0002^\rMI}\u0011\u001a\u001au",
         "\u0017.\u001f\u001a\fL^5\u000beX\u0015A)\f\fT,O)\u001c\b2KM1\f\u001bYI\u0017/\u000be",
         "em/\u0019\u007f{$<:\f\u001fqs* ]FTcBk\u0000yy.7)\rF{\u0003|2?Xe3D\u0016#`W\u0014^\u0012!pI.6\b!YT\u0013~2YNPg\\o9nN>z\u001d2v.\u000e\u007f\u0015;.V\u0003=`\u0004'u:zl\u001eeqe<\u001c\u0004X~\u0003wa\u0006VH\u0002?2\u001br(\u0013I+`dp%}2\u0001ay=zP\nn(5>(\u0011}l\"\u00069\u0011g%nbj\u001bx._",
         "\\\u0002\u0015< OF_\u00011\u0011JM\u001d\u0005<}x\u001eYYd\u0011RL\u000b_%tC\u0011\\\u001e[",
         "RI%P*z\u0013At@Gz\u0007T{v\u0001]E\u0019Ul\u001f.RH'A\u001cs@1B`\u0004{mC_]$M`\u0006P\u0011\fou&pk>eY)\\j$Ub\u0011 \u0016\tSR\u0017Dg\u0002_l$ub$\u007fECd@\u0005mtEe\u0015wct<~`\nYP\"@i-dY\u001d$w&A\u0013\u0006!-vzN\td\u0011}qF@\u001e",
         "2\u0013nq\u0015/cU{q\u007fztE}\b\u0004$\u00054u\u00066m\u0013\u0016i*OZ9\u0016H\u0018\u0005T'7h,\u001bxi$V\u0011\u0005Z?W%w>z\u0005\u000ev\u000fDD\u00004i,@N<\u0014t:0geYPr\u0000V$\u0012n\b4Pd2l71g6\u0003q*1]\u001c*X\u0014\u001dQi\u0015Lx\u001cm\t3$HCu=\u0017(7\u001f\u007f!\u000e\u0014\"\u000e#2Ql9\u001dg%i-#\u0003r&\u0002/y\u001duX",
         "LTiEQ`\u0017\u0016&\u001e`u\u001c\u0011v\u0012\fGHU/K\\\u0010\u001b\u001c*\u001fXh\u0000\u000fn\b`",
         "xi\u001d^q%mp\u001f\u0000\u0000z:?9bps,]\tF<okl\"zJmm\\%ZX\\tV\"t0N}+K\u007fn{P#K_K`Ui\u001bmlGQK&uc[-wFBZ lZ\u0019x{Yl*%{pvvV\u0007\u00070TQR>\u0007IND.Eo{\\r.\u0012TJqI+??9tj~\u0005T;.ty{",
         "\u0014\n\u0015>\u0016+O\f\f)j>H\u000e\r$\u0006\f\u001cJUrj6\u001d\u0010W8\u0004fTN\u000fC\u0007cGH\u0016-W*\u0019\u0010m.R9\u001f\t\u0003~\u001bgGr\\;\u0012&Y\u0002\u0007=\u000b1%",
         "\\8\tB<r\u0007>\u0010U@g\u0000<\u0011X,U\\qN?}~\u0016.\u0001^#g\u0001 q\u000e8z\u0010<\u0001U>c\u0007@",
         "\u0007\u000b U\u0015$VM5U\u007fqA]\u0006,.\u007f?L<0\u0019u\r\u00123\f\u001ei# \u0003\t3n1\u001ff\u0001\u0002.!:\u0003\u00103r\u0015\u0018\"\u00136_\u00024#W\u001eh\u0010#b\u0011Fk\u0006#k3\u001aQ& \u0018T$hR\f;3\u0015y**+5/M7\u0014\u001c\u0007\u001cF\u00164=5\u0003O\u0003\u000f!S@R'\u0010\u001flNq\b\u0000 PEz\u0000IZP\u0015q\u0013M%\f\u001fm\nqj\u0011\u000ft\u000f\n!\u0005\u001c}m\u0018+\u0014N%\tK!\u000bE\u0014",
         "=ES (\"l\u0003F Bw{\u0013f`\u000e\"\u0005Clh#c8Mp%>r6am%(C\u0013}K#<\",TF@yl*\u0003gz+cg\\Gw\u0019pg~Ry=v:\u0005V'\u0019}8FOP&Il\u0007k@#Nl\u000f{r}J\u0018DS](@8\u0003n|zx\fBK%\u000eO%EQ\u0019(ckU\u0011a3p/B) )n:AB\"sp=?",
         "l^\u0006\t_U7X\u001f\u001e#@0Z\u001e\u0013Ord\u0019OH\u001a%0\u001e\u001cNXK`WB\u0016#",
         "JgP\u001e\\\rKiPJ3\u0017Kp_\u0014_%\u001f5\u0007L3C^tB\u000fC\u0018XmUs"
      };
      m = var37;
      String[] var38 = new String[107];
      var38[1] = "java/lang/Boolean";
      var38[15] = "java/lang/Void";
      var38[17] = "java/lang/Integer";
      var38[20] = "java/lang/Double";
      var38[32] = "java/lang/Long";
      var38[36] = "java/lang/Float";
      n = var38;
      short var10000 = 20835;
      short var10001 = 10614;
      Block var30 = Blocks.BAMBOO;
      Block var29 = Blocks.POINTED_DRIPSTONE;
      Block var28 = Blocks.MOSS_CARPET;
      Block var27 = Blocks.SNOW;
      Block var26 = Blocks.CHORUS_FLOWER;
      Block var25 = Blocks.CACTUS;
      m$$oPyysrK6oqaf9wahnTtxDguMqX1HyFU95OnLhwu9mM2Qa99diNCvnKtKt6O7kvSx2wq9aapvSiRAc8mEldOVoq4SVuYY32RBH = Set.of(var25, var26, var27, var28, var29, var30);
   }

   private interface MioContract0063 {
      void submit(MatrixStack var1, Box var2, BlockPos var3);
   }

   private enum MioEnum0064 implements MioContract1193 {
      SIMPLE("Simple"),
      SIDE("Side"),
      COMPLEX("Complex");

      private final String m$$HcCfpWTx36EJms6TbcJIGH6eRRSboDX2IlUFL6GD0JE0AaipOdOpaKZzdlZyUaVtsdD0SfRPrt6ZfnLaoZwdirZJhg7cGvRGH;

      MioEnum0064(String var3) {
         this.m$$HcCfpWTx36EJms6TbcJIGH6eRRSboDX2IlUFL6GD0JE0AaipOdOpaKZzdlZyUaVtsdD0SfRPrt6ZfnLaoZwdirZJhg7cGvRGH = var3;
      }

      @Override
      public String getName() {
         return this.m$$HcCfpWTx36EJms6TbcJIGH6eRRSboDX2IlUFL6GD0JE0AaipOdOpaKZzdlZyUaVtsdD0SfRPrt6ZfnLaoZwdirZJhg7cGvRGH;
      }

      // $VF: synthetic method
      private static HighlightModule.MioEnum0064[] m$$iNGCREoIKrEwQSu1QP7cjEUdzivS1VMghjgsC8MUvXZltLc4Jb6rAIjxGb62f0MVWwKmpdP7upWS7HzT9iAzWQYGhJOmToYy4() {
         return new HighlightModule.MioEnum0064[]{SIMPLE, SIDE, COMPLEX};
      }
   }
}
