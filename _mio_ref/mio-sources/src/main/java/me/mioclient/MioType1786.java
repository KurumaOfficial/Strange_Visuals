package me.mioclient;

import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.MovingBlockRenderState;
import net.minecraft.client.render.command.BatchingRenderCommandQueue;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderCommandQueue;
import net.minecraft.client.render.command.ModelCommandRenderer.CrumblingOverlayCommand;
import net.minecraft.client.render.command.OrderedRenderCommandQueue.Custom;
import net.minecraft.client.render.command.OrderedRenderCommandQueue.LayeredCustom;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState.LeashData;
import net.minecraft.client.render.item.ItemRenderState.Glint;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;

public class MioType1786 extends OrderedRenderCommandQueueImpl {
   private int m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB;
   private int[] m$$eRsGYF83jA83ISy2SJHGJ40mWFIGtUhYOmQMHfceI4kTzQ6SBoMpux8Krtl1csOWqJocTngfBF1Ae7o8IZdPUx6Gya0aoZ6Xz;
   private static int protectionSeed;

   public void m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(int var1) {
      this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB = var1;
   }

   public BatchingRenderCommandQueue getBatchingQueue(int var1) {
      return this.getBatchingQueues().computeIfAbsent(var1, var1x -> new MioType1786.MioType1787(this));
   }

   private class MioType1787 extends BatchingRenderCommandQueue {
      private static int protectionSeed;

      public MioType1787(OrderedRenderCommandQueueImpl var2) {
         super(var2);
      }

      public void submitShadowPieces(MatrixStack var1, float var2, List var3) {
      }

      public void submitLabel(MatrixStack var1, Vec3d var2, int var3, Text var4, boolean var5, int var6, double var7, CameraRenderState var9) {
      }

      public void submitText(
         MatrixStack var1, float var2, float var3, OrderedText var4, boolean var5, TextLayerType var6, int var7, int var8, int var9, int var10
      ) {
      }

      public void submitFire(MatrixStack var1, EntityRenderState var2, Quaternionf var3) {
      }

      public void submitLeash(MatrixStack var1, LeashData var2) {
      }

      public void submitModel(
         Model var1, Object var2, MatrixStack var3, RenderLayer var4, int var5, int var6, int var7, Sprite var8, int var9, CrumblingOverlayCommand var10
      ) {
         super.submitModel(
            var1,
            var2,
            var3,
            var4,
            var5,
            var6,
            MioType1786.this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB,
            var8,
            0,
            var10
         );
      }

      public void submitModelPart(
         ModelPart var1,
         MatrixStack var2,
         RenderLayer var3,
         int var4,
         int var5,
         Sprite var6,
         boolean var7,
         boolean var8,
         int var9,
         CrumblingOverlayCommand var10,
         int var11
      ) {
         super.submitModelPart(
            var1,
            var2,
            var3,
            var4,
            var5,
            var6,
            var7,
            var8,
            MioType1786.this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB,
            var10,
            var11
         );
      }

      public void submitBlock(MatrixStack var1, BlockState var2, int var3, int var4, int var5) {
      }

      public void submitMovingBlock(MatrixStack var1, MovingBlockRenderState var2) {
      }

      public void submitBlockStateModel(
         MatrixStack var1, RenderLayer var2, BlockStateModel var3, float var4, float var5, float var6, int var7, int var8, int var9
      ) {
         var4 = ColorHelper.getRed(MioType1786.this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB)
            / 255.0F;
         var5 = ColorHelper.getGreen(MioType1786.this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB)
            / 255.0F;
         var6 = ColorHelper.getBlue(MioType1786.this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB)
            / 255.0F;
         super.submitBlockStateModel(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }

      public void submitItem(MatrixStack var1, ItemDisplayContext var2, int var3, int var4, int var5, int[] var6, List var7, RenderLayer var8, Glint var9) {
         if (MioType1786.this.m$$eRsGYF83jA83ISy2SJHGJ40mWFIGtUhYOmQMHfceI4kTzQ6SBoMpux8Krtl1csOWqJocTngfBF1Ae7o8IZdPUx6Gya0aoZ6Xz == null
            || MioType1786.this.m$$eRsGYF83jA83ISy2SJHGJ40mWFIGtUhYOmQMHfceI4kTzQ6SBoMpux8Krtl1csOWqJocTngfBF1Ae7o8IZdPUx6Gya0aoZ6Xz[0]
               != MioType1786.this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB) {
            int[] var10001 = new int[(
                  (883271221 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (883271221 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
               )
               ^ protectionSeed >>> 16];
            var10001[0] = MioType1786.this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB;
            var10001[1] = MioType1786.this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB;
            var10001[(15466 ^ protectionSeed >>> 16 & 65535) << 16 | 36023 - (protectionSeed & 65535) & 65535] = MioType1786.this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB;
            var10001[(~(-15753 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)] = MioType1786.this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB;
            MioType1786.this.m$$eRsGYF83jA83ISy2SJHGJ40mWFIGtUhYOmQMHfceI4kTzQ6SBoMpux8Krtl1csOWqJocTngfBF1Ae7o8IZdPUx6Gya0aoZ6Xz = var10001;
         }

         super.submitItem(
            var1,
            var2,
            var3,
            var4,
            var5,
            MioType1786.this.m$$eRsGYF83jA83ISy2SJHGJ40mWFIGtUhYOmQMHfceI4kTzQ6SBoMpux8Krtl1csOWqJocTngfBF1Ae7o8IZdPUx6Gya0aoZ6Xz,
            var7,
            var8,
            var9
         );
      }

      public void submitCustom(MatrixStack var1, RenderLayer var2, Custom var3) {
      }

      public void submitCustom(LayeredCustom var1) {
      }
   }
}
