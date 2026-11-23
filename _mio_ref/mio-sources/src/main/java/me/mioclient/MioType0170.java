package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat;
import net.caffeinemc.mods.sodium.api.vertex.buffer.VertexBufferWriter;
import net.minecraft.util.crash.CrashException;
import org.lwjgl.system.MemoryStack;

public class MioType0170 extends MioType0138 implements VertexBufferWriter {
   private final boolean m$$AdkcqmeWdo90gtl099nmdYwnlntmuV4XmbZnsRrZdArHTCWCiY7WtDFssW5uznkdP9exLWzImC3ckapbGd4T70eUIehBSFVGG = this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP instanceof VertexBufferWriter;

   public MioType0170(int var1) {
      super(var1);
   }

   @Override
   public void push(MemoryStack var1, long var2, int var4, VertexFormat var5) {
      if (this.m$$AdkcqmeWdo90gtl099nmdYwnlntmuV4XmbZnsRrZdArHTCWCiY7WtDFssW5uznkdP9exLWzImC3ckapbGd4T70eUIehBSFVGG) {
         VertexBufferWriter var10000 = (VertexBufferWriter)this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP;
         VertexFormat var11 = var5;
         int var10 = var4;
         long var8 = var2;
         MemoryStack var7 = var1;
         VertexBufferWriter var6 = var10000;
         var6.push(var7, var8, var10, var11);
      }
   }

   @Override
   public boolean canUseIntrinsics() {
      return this.m$$AdkcqmeWdo90gtl099nmdYwnlntmuV4XmbZnsRrZdArHTCWCiY7WtDFssW5uznkdP9exLWzImC3ckapbGd4T70eUIehBSFVGG;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
