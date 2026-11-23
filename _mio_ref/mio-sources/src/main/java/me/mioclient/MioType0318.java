package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.FrogEntityModel;
import net.minecraft.client.render.entity.model.VillagerResemblingModel;
import net.minecraft.client.render.entity.model.WitchEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class MioType0318 implements MioContract1416 {
   public static final MioType0138 m$$T4SN0f8vDQgyC835i0nOikfpnYXxYQPb4pL6WjhlTdQYfAGjAx8fAaj3IWpNMiSw7787KdQogmrMjcnWVrUniGUPKd9pE5pRi = MioType0138.m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn()
      .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
   public static final MioType0138 m$$G1WffHmjg5qUygaCcVrSBDHp8dTaE7WeIhQjMJUTtiaV2mBORq5LAyCMaPOi7PR2Zh1MNZSg6QxEAm8uVlyUjKrwC8cKMMQKw = MioType0138.m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn()
      .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         DrawMode.LINES, VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH
      );
   private static final OrderedRenderCommandQueueImpl m$$iGd7BrEPcbJ0k64z6x2fmTAloxcAbQiICtNSvvzR18KOFJ9jpVzfHHrOj3FSK5bUh0GdDZnN7oTo91vAFD6r5LOLllPC0EnFa = new OrderedRenderCommandQueueImpl();
   private static final RenderDispatcher m$$fZlOpt9NC5xmDX5k7m43BgnaEZawb4odzzhWEBhjA0B8O5HpbGUg77o30OVhup8NH6TGfZcbVIUw4JklFas3pL8tXgXWSpb7C = new RenderDispatcher(
      m$$iGd7BrEPcbJ0k64z6x2fmTAloxcAbQiICtNSvvzR18KOFJ9jpVzfHHrOj3FSK5bUh0GdDZnN7oTo91vAFD6r5LOLllPC0EnFa,
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getBlockRenderManager(),
      MioType1164.m$$TAtFQpqvd7bhUBsLd8Rvrm4VIARkFa8y8MWVXS77k22yHA7BCtM51UzkJJCyeVN7G7nhH0tUKewkiLsbUm45fPxYR9qebbJqW,
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getAtlasManager(),
      MioType0339.m$$0NGOghpPJOSUGKNuWiGPNIy1LaOspwATAPgKFFejxtjsOlGElXo1zn4zdbWglBU2WkHVbZKYzsVdIIleNGYIkE3G20K50AkF2,
      MioType1175.m$$kPoQUKWGfQvvzrMZwtU633KvICEOJO0AqMxfXTVdIqgDSqIm7iNwBlT0GomGdcXzJR9KQipUNhrJrLWopypMoJMUlJJmlAzUu,
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer
   );
   public static final MioType0871 m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08 = new MioType0871();
   private static boolean m$$ZjnD8LJGoeO306uf3T3ys6KJSQRIo7xjYrEr9K2491fHQSTtUknlSyIPSCTIwx43lqxnww8tKlh6sXzlzRrbk78pEvXukt0P5;
   private static int protectionSeed;

   private MioType0318() {
      throw new AssertionError();
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -9999)
   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var0) {
      m$$xAIpKq2CGe0lthao1l5QDgMYrcu1p6oROgELnJf3O7AOrpBVMR436RiXjTSwO6wkb08ZCEEBzGpSB9DuWtzF3vE9WgfhRNyrs();
   }

   @MioContract0703
   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0935 var0) {
      if (m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g()) {
         boolean var1 = var0.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre;
         EntityModel var2 = var0.m$$gVWVi4lvzT553PvrOjDRvoi9UoevqsuF0UBVCOCKWN3dy71Pc2Vlt7qQkjBL7ppXdWDuEpAuGXw3h4Y5OH2QqJbNlwMroMM1F();
         if (var2 instanceof VillagerResemblingModel) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, "hat_rim", var1);
         }

         if (var2 instanceof WitchEntityModel) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, "hat", var1);
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, "hat2", var1);
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, "hat3", var1);
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, "hat4", var1);
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, "hat_rim", var1);
         }

         if (var2 instanceof FrogEntityModel) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, "left_foot", var1);
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, "right_foot", var1);
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, "left_hand", var1);
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, "right_hand", var1);
         }
      }
   }

   public static void m$$xAIpKq2CGe0lthao1l5QDgMYrcu1p6oROgELnJf3O7AOrpBVMR436RiXjTSwO6wkb08ZCEEBzGpSB9DuWtzF3vE9WgfhRNyrs() {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MioType0368.m$$NrqvBvHR8hx3LxHc0MmlGzoKtNXxGsIT1txIgGlibUDWI0h6BUBoqX8RmW9hYKGmCXRTeSIZjWiuYoIYmLJVcyDgV4vgboCPn(),
         MioType0368.m$$9Fbby8BNsLN7MALv0hdaV06CoNcJQGhuZg3UulIXM4lxioNeSxfWimStyvVwZRtePJqC8tWODkBzrlKsAF7pefZ1z6clW84zE()
      );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(RenderLayer var0, RenderLayer var1) {
      m$$T4SN0f8vDQgyC835i0nOikfpnYXxYQPb4pL6WjhlTdQYfAGjAx8fAaj3IWpNMiSw7787KdQogmrMjcnWVrUniGUPKd9pE5pRi.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         var0
      );
      m$$G1WffHmjg5qUygaCcVrSBDHp8dTaE7WeIhQjMJUTtiaV2mBORq5LAyCMaPOi7PR2Zh1MNZSg6QxEAm8uVlyUjKrwC8cKMMQKw.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         var1
      );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Color var0, Color var1) {
      m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
         var1
      );
      m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
         var0
      );
   }

   public static void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(double var0) {
      m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(
         (float)var0
      );
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum1618 var0) {
      m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var0
      );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var0, Entity var1) {
      m$$ZjnD8LJGoeO306uf3T3ys6KJSQRIo7xjYrEr9K2491fHQSTtUknlSyIPSCTIwx43lqxnww8tKlh6sXzlzRrbk78pEvXukt0P5 = true;
      m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var0
      );
      CameraRenderState var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer
         .getEntityRenderStates()
         .cameraRenderState;
      Vec3d var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer.getCamera().getCameraPos();
      float var4 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      if (var1 instanceof MioType1699) {
         var4 = 1.0F;
      }

      double var5 = MathHelper.lerp(var4, var1.lastRenderX, var1.getX()) - var3.x;
      double var7 = MathHelper.lerp(var4, var1.lastRenderY, var1.getY()) - var3.y;
      double var9 = MathHelper.lerp(var4, var1.lastRenderZ, var1.getZ()) - var3.z;
      EntityRenderer var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getEntityRenderDispatcher()
         .getRenderer(var1);
      EntityRenderState var12 = var11.getAndUpdateRenderState(var1, var4);
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var12);
      Vec3d var13 = var11.getPositionOffset(var12);
      double var14 = var5 + var13.getX();
      double var16 = var7 + var13.getY();
      double var18 = var9 + var13.getZ();
      var0.push();
      var0.translate(var14, var16, var18);
      var11.render(var12, var0, m$$iGd7BrEPcbJ0k64z6x2fmTAloxcAbQiICtNSvvzR18KOFJ9jpVzfHHrOj3FSK5bUh0GdDZnN7oTo91vAFD6r5LOLllPC0EnFa, var2);
      var0.pop();
      m$$fZlOpt9NC5xmDX5k7m43BgnaEZawb4odzzhWEBhjA0B8O5HpbGUg77o30OVhup8NH6TGfZcbVIUw4JklFas3pL8tXgXWSpb7C.render();
      m$$iGd7BrEPcbJ0k64z6x2fmTAloxcAbQiICtNSvvzR18KOFJ9jpVzfHHrOj3FSK5bUh0GdDZnN7oTo91vAFD6r5LOLllPC0EnFa.onNextFrame();
      m$$ZjnD8LJGoeO306uf3T3ys6KJSQRIo7xjYrEr9K2491fHQSTtUknlSyIPSCTIwx43lqxnww8tKlh6sXzlzRrbk78pEvXukt0P5 = false;
   }

   private static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(EntityRenderState var0) {
      var0.onFire = false;
      var0.displayName = null;
      var0.leashDatas = null;
      if (var0 instanceof BipedEntityRenderState var1) {
         var1.equippedHeadStack = ItemStack.EMPTY;
         var1.equippedChestStack = ItemStack.EMPTY;
         var1.equippedLegsStack = ItemStack.EMPTY;
         var1.equippedFeetStack = ItemStack.EMPTY;
      }

      if (var0 instanceof PlayerEntityRenderState var5) {
         boolean var2 = !(
            MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5) instanceof MioContract1495 var3
               && var3.mio$areLayersForced()
         );
         var5.capeVisible = false;
         var5.hatVisible = var2;
         var5.jacketVisible = var2;
         var5.leftPantsLegVisible = var2;
         var5.rightPantsLegVisible = var2;
         var5.leftSleeveVisible = var2;
         var5.rightSleeveVisible = var2;
         var5.stuckArrowCount = 0;
      }
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      EntityModel var0, String var1, boolean var2
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0.getRootPart(), var1, var2);
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      ModelPart var0, String var1, boolean var2
   ) {
      if (!var0.children.isEmpty()) {
         var0.children.forEach((var2x, var3) -> {
            if (var2x.equals(var1)) {
               var3.hidden = var2;
            }

            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var1, var2);
         });
      }
   }

   public static boolean m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g() {
      return m$$ZjnD8LJGoeO306uf3T3ys6KJSQRIo7xjYrEr9K2491fHQSTtUknlSyIPSCTIwx43lqxnww8tKlh6sXzlzRrbk78pEvXukt0P5;
   }

   static {
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         MioType0318.class
      );
   }
}
