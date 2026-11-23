package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import me.mioclient.NoPacketKickModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.handler.PacketCodecDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PacketCodecDispatcher.class)
public class MioType1950 {
   private static NoPacketKickModule m$$9efdkFSi6PblreQPbQvsaiLNJrN9vB0LrHvtCLzPCcoTK0pi9ngjC6hPh83sRjwIRTFHMaGgTIKzyJnFnwbP4n8jGhX0Xng01;
   private static int protectionSeed;

   @WrapOperation(
      method = "decode(Lio/netty/buffer/ByteBuf;)Ljava/lang/Object;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/network/codec/PacketCodec;decode(Ljava/lang/Object;)Ljava/lang/Object;")
   )
   private Object m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      PacketCodec var1, Object var2, Operation var3
   ) {
      if (!((NoPacketKickModule)NativeBridge.module(NoPacketKickModule.class)).isToggled()) {
         Object[] var7 = new Object[-1726879370 ^ protectionSeed];
         var7[0] = var1;
         var7[1] = var2;
         return var3.call(var7);
      }

      try {
         Object[] var10001 = new Object[451707776 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1];
         var10001[0] = var1;
         var10001[1] = var2;
         return var3.call(var10001);
      } catch (DecoderException var6) {
         ((NoPacketKickModule)NativeBridge.module(NoPacketKickModule.class))
            .m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
               var6, (20578 ^ protectionSeed >>> 16 & 65535) << 16 | 47995 - (protectionSeed & 65535) & 65535
            );
         if (var2 instanceof ByteBuf var5) {
            var5.skipBytes(var5.readableBytes());
         }

         throw var6;
      }
   }
}
