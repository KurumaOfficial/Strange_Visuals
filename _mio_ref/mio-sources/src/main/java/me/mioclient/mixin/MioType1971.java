package me.mioclient.mixin;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import java.util.function.BooleanSupplier;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0302;
import me.mioclient.MioType1552;
import me.mioclient.NoPacketKickModule;
import me.mioclient.PingSpoofModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public class MioType1971 {
   private static NoPacketKickModule m$$VJgFVw0M4neyILNawxbRecjoK0fDZS1hJOEWCCXAbRbFTokov8UfRRV3soqm5PFJLqdwVttNoHAqMmbu3Z8uq1qkqkRbBVSPz;
   private static PingSpoofModule m$$m7DyfP391cyJNbwDK5Bo2DPUFUWav4xNyUObETAlg5XlytPQWOiFnMLHGqjM5ivoQl80YYCFwSWoldToq9hWaflBIRTY499qc;
   @Shadow
   public Channel channel;
   @Shadow
   @Final
   private NetworkSide side;
   private static int protectionSeed;

   @Inject(method = "channelActive", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ChannelHandlerContext var1, CallbackInfo var2
   ) {
      if (this.side == NetworkSide.CLIENTBOUND) {
         ChannelPipeline var3 = var1.pipeline();
         if (var3.get("mio_delayed_handler") == null) {
            ClientConnection var4 = (ClientConnection)(java.lang.Object)(this);
            BooleanSupplier var5 = () -> var4.getPacketListener() instanceof ClientPlayPacketListener;
            var3.addFirst("mio_delayed_handler", new MioType0302((PingSpoofModule)NativeBridge.module(PingSpoofModule.class), var5));
         }
      }
   }

   @Inject(method = "method_10770*", at = @At("HEAD"), cancellable = true)
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ChannelHandlerContext var1, Packet var2, CallbackInfo var3
   ) {
      if (this.channel.isOpen() && var2 != null) {
         try {
            MioType1552.MioType1554 var4 = new MioType1552.MioType1554(var2);
            MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
               .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4);
            if (var4.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
               var3.cancel();
            }
         } catch (Exception var5) {
         }
      }
   }

   @Inject(method = "sendImmediately(Lnet/minecraft/network/packet/Packet;Lio/netty/channel/ChannelFutureListener;Z)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Packet var1, ChannelFutureListener var2, boolean var3, CallbackInfo var4
   ) {
      if (this.side == NetworkSide.CLIENTBOUND) {
         try {
            MioType1552.MioType1555 var5 = new MioType1552.MioType1555(var1);
            MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
               .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5);
            if (var5.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
               var4.cancel();
            }
         } catch (Exception var6) {
         }
      }
   }

   @Inject(method = "sendInternal(Lnet/minecraft/network/packet/Packet;Lio/netty/channel/ChannelFutureListener;Z)V", at = @At("TAIL"))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      Packet var1, ChannelFutureListener var2, boolean var3, CallbackInfo var4
   ) {
      if (this.side == NetworkSide.CLIENTBOUND) {
         try {
            MioType1552.MioType1553 var5 = new MioType1552.MioType1553(var1);
            MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
               .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5);
         } catch (Exception var6) {
         }
      }
   }

   @Inject(method = "exceptionCaught", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ChannelHandlerContext var1, Throwable var2, CallbackInfo var3
   ) {
      if (((NoPacketKickModule)NativeBridge.module(NoPacketKickModule.class)).isToggled()) {
         ((NoPacketKickModule)NativeBridge.module(NoPacketKickModule.class))
            .m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
               var2, (-915098483 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
            );
         var3.cancel();
      }
   }
}
