package ru.pulse.mixin.optimization.models;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import org.lwjgl.system.MemoryUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import pulse.nB;

@Mixin({BufferBuilder.class})
public class BufferBuilderRawMixin implements nB {
   @Shadow
   private int vertices;
   @Shadow
   @Final
   private int vertexSize;
   @Shadow
   private long vertexPointer;
   @Shadow
   @Final
   private ByteBufferBuilder buffer;
   @Shadow
   private int elementsToFill;
   @Shadow
   @Final
   private VertexFormat format;
   @Shadow
   @Final
   private PrimitiveTopology primitiveTopology;

   @Override
   public boolean pulse$accepts(VertexFormat var1) {
      return var1 == this.format;
   }

   @Override
   public boolean pulse$quads(VertexFormat var1) {
      return var1 == this.format && this.primitiveTopology == PrimitiveTopology.QUADS;
   }

   @Override
   public long pulse$reserve(int var1) {
      int var2 = var1 * this.vertexSize;
      long var3 = this.buffer.reserve(var2);
      this.vertices += var1;
      this.vertexPointer = var3 + var2 - this.vertexSize;
      this.elementsToFill = 0;
      return var3;
   }

   @Override
   public void pulse$push(long var1, int var3) {
      int var4 = var3 * this.vertexSize;
      long var5 = this.buffer.reserve(var4);
      MemoryUtil.memCopy(var1, var5, var4);
      this.vertices += var3;
      this.vertexPointer = var5 + var4 - this.vertexSize;
      this.elementsToFill = 0;
   }
}
