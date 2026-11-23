package me.mioclient.mixin;

import me.mioclient.AutoReconnectModule;
import me.mioclient.MioClient;
import me.mioclient.UIModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.ButtonWidget.Builder;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DisconnectedScreen.class)
public class MioType1890 extends Screen {
   private static AutoReconnectModule m$$apFKFhSg0MoELb9oS7BwCfj0JPcBG4J7NyxXpNiOOTQv4itROvWZcKEceoE7lgwiNPkwMNtoFegDQgqZkCt483RezxTDMConq;
   private static UIModule m$$QoMovDnooRxIF0VzDVsZn9ARQ2NNHRDiDZzeESwvgPHlnk5jCxTR5JBs4bVaFCsUh4a15Spyn6SAmVTvtSzW1XytFARbZxvOp;
   @Unique
   private long m$$IyyXFHEcLDntPeG5rQLokO5KPiii11FrzDrTSJ9sdARL4QxlUUww1O3mIABcv5fZ6RSkVozs5Qp7pCh4yBceL2HsanJmHtUNk;
   @Shadow
   @Final
   private DisconnectionInfo info;
   @Shadow
   @Final
   private DirectionalLayoutWidget grid;
   @Unique
   private ButtonWidget m$$xRQsECAQkOGPflncY80Nf0Dx9kXlP0OwIf0ACoobcUO5aGun3uKHjPOWV1tguyykrR9vjon4I9Gmn0F8n4YpHCTTUdk8PXUTa;
   @Unique
   private ButtonWidget m$$O9emtgiXDoPYeypcVCWVh3qWmyskMuNDIcNt6fbz3S3Km6UTN8URdXDOq3afJMDFI1phZYHEPQO1ECFXqoiRORipA0ri0yr02;
   private static int protectionSeed;

   protected MioType1890(Text var1) {
      super(var1);
   }

   @Inject(
      method = "init",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/DisconnectedScreen;refreshWidgetPositions()V", shift = Shift.BEFORE)
   )
   private void m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB(CallbackInfo var1) {
      this.m$$IyyXFHEcLDntPeG5rQLokO5KPiii11FrzDrTSJ9sdARL4QxlUUww1O3mIABcv5fZ6RSkVozs5Qp7pCh4yBceL2HsanJmHtUNk = System.currentTimeMillis();
      Builder var2 = ButtonWidget.builder(
            Text.literal("Reconnect"),
            var1x -> {
               ServerInfo var2x = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz
                  .m$$YNYXrDeBoo0tcBdtkZdrvKgnXKVkhrZ7QWBeS5J8PxTq1n7TSFkf4Jyf3oubyNt7VTVv9mjqrSkANJzTpGmu8TRyJPiLWcGli(
                     (
                           (1042136036 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11
                              | (1042136036 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
                        )
                        ^ protectionSeed >>> 16
                  );
               if (var2x != null) {
                  ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), this.client, ServerAddress.parse(var2x.address), var2x, true, null);
               }
            }
         )
         .width(459579880 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1);
      Builder var3 = ButtonWidget.builder(
            Text.literal("AutoReconnect"),
            var1x -> {
               if (!((AutoReconnectModule)NativeBridge.module(AutoReconnectModule.class)).isToggled()) {
                  MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz.m$$uHljFKOjEUmhFDTus5zJdNFv9hzWmk7LSyDL4Ufp92Gy43PVtnUdO2cmtPuXVvLDifodoFKe7tqHCSZ8eLk9SCgsy2h3j8O87 = false;
               }

               ((AutoReconnectModule)NativeBridge.module(AutoReconnectModule.class))
                  .m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
               this.m$$IyyXFHEcLDntPeG5rQLokO5KPiii11FrzDrTSJ9sdARL4QxlUUww1O3mIABcv5fZ6RSkVozs5Qp7pCh4yBceL2HsanJmHtUNk = System.currentTimeMillis();
               var1x.setFocused(false);
            }
         )
         .width(
            ((74514054 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (74514054 ^ protectionSeed ^ protectionSeed << 1) << 29)
               ^ protectionSeed
               ^ protectionSeed >>> 1
         );
      this.m$$xRQsECAQkOGPflncY80Nf0Dx9kXlP0OwIf0ACoobcUO5aGun3uKHjPOWV1tguyykrR9vjon4I9Gmn0F8n4YpHCTTUdk8PXUTa = var2.build();
      this.m$$O9emtgiXDoPYeypcVCWVh3qWmyskMuNDIcNt6fbz3S3Km6UTN8URdXDOq3afJMDFI1phZYHEPQO1ECFXqoiRORipA0ri0yr02 = var3.build();
      if (MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz
            .m$$YNYXrDeBoo0tcBdtkZdrvKgnXKVkhrZ7QWBeS5J8PxTq1n7TSFkf4Jyf3oubyNt7VTVv9mjqrSkANJzTpGmu8TRyJPiLWcGli(
               ((int)(111058L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 577L) & 65535
            )
         != null) {
         this.addDrawableChild(this.m$$xRQsECAQkOGPflncY80Nf0Dx9kXlP0OwIf0ACoobcUO5aGun3uKHjPOWV1tguyykrR9vjon4I9Gmn0F8n4YpHCTTUdk8PXUTa);
         this.addDrawableChild(this.m$$O9emtgiXDoPYeypcVCWVh3qWmyskMuNDIcNt6fbz3S3Km6UTN8URdXDOq3afJMDFI1phZYHEPQO1ECFXqoiRORipA0ri0yr02);
      }
   }

   @Inject(method = "refreshWidgetPositions", at = @At("TAIL"))
   private void m$$J92UHu15sei0hny7gWXJsH8lCKgAjWW0o74E73LRkAoS5ibvtEBg89RfuaLZ2l0Y4PUrfsxIj9legA8UzKPI0Qjemd92MxqxP(CallbackInfo var1) {
      if (this.m$$xRQsECAQkOGPflncY80Nf0Dx9kXlP0OwIf0ACoobcUO5aGun3uKHjPOWV1tguyykrR9vjon4I9Gmn0F8n4YpHCTTUdk8PXUTa != null) {
         int var2 = this.width / ((~(-8544 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535))
            - ((~((56640 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (39224 ^ protectionSeed >>> 16 & 65535) & 65535);
         this.m$$xRQsECAQkOGPflncY80Nf0Dx9kXlP0OwIf0ACoobcUO5aGun3uKHjPOWV1tguyykrR9vjon4I9Gmn0F8n4YpHCTTUdk8PXUTa
            .setPosition(
               var2,
               Math.min(
                     this.height / ((~(-8544 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535))
                        + this.grid.getHeight() / ((~(-8544 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)),
                     this.height
                        - (
                           (
                                 (-511715501 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13
                                    | (-511715501 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19
                              )
                              ^ protectionSeed >>> 8
                        )
                  )
                  - 1
            );
         this.m$$O9emtgiXDoPYeypcVCWVh3qWmyskMuNDIcNt6fbz3S3Km6UTN8URdXDOq3afJMDFI1phZYHEPQO1ECFXqoiRORipA0ri0yr02
            .setPosition(
               var2,
               Math.min(
                     this.height / ((39260 ^ protectionSeed >>> 16 & 65535) << 16 | 56642 - (protectionSeed & 65535) & 65535)
                        + this.grid.getHeight()
                           / (
                              (64 ^ protectionSeed & 0xFF) << 24
                                 | (221 ^ protectionSeed >>> 8 & 0xFF) << 16
                                 | (92 ^ protectionSeed >>> 16 & 0xFF) << 8
                                 | 155 ^ protectionSeed >>> 24 & 0xFF
                           ),
                     this.height
                        - (
                           ((int)(95900L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                              | (int)(95930L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
                        )
                  )
                  + (
                     (
                           (-1431978688 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11
                              | (-1431978688 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
                        )
                        ^ protectionSeed >>> 16
                  )
            );
      }
   }

   public boolean keyPressed(KeyInput var1) {
      if (var1.key()
            == ((UIModule)NativeBridge.module(UIModule.class))
               .getKeybind()
               .m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                  (12916 ^ protectionSeed >>> 16 & 65535) << 16 | 22968 - (protectionSeed & 65535) & 65535
               )
         && !(this.getFocused() instanceof TextFieldWidget)) {
         ((UIModule)NativeBridge.module(UIModule.class)).enable();
         MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(
               ((-1039742166 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-1039742166 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                  ^ protectionSeed << 8
            )
            .m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx(
               ((-623300346 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-623300346 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                  ^ protectionSeed >>> 8
            );
         return false;
      } else {
         return super.keyPressed(var1);
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      String var5 = this.info.reason().getString();
      if (var5.contains("Mio") && var5.contains("[AutoLog]")) {
         this.m$$O9emtgiXDoPYeypcVCWVh3qWmyskMuNDIcNt6fbz3S3Km6UTN8URdXDOq3afJMDFI1phZYHEPQO1ECFXqoiRORipA0ri0yr02
            .setX((~(-7494 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535));
         this.m$$O9emtgiXDoPYeypcVCWVh3qWmyskMuNDIcNt6fbz3S3Km6UTN8URdXDOq3afJMDFI1phZYHEPQO1ECFXqoiRORipA0ri0yr02
            .setY(
               ((-1474560008 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-1474560008 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                  ^ protectionSeed << 8
            );
      } else {
         this.m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0();
         this.m$$O9emtgiXDoPYeypcVCWVh3qWmyskMuNDIcNt6fbz3S3Km6UTN8URdXDOq3afJMDFI1phZYHEPQO1ECFXqoiRORipA0ri0yr02
            .setMessage(this.m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB());
         this.m$$O9emtgiXDoPYeypcVCWVh3qWmyskMuNDIcNt6fbz3S3Km6UTN8URdXDOq3afJMDFI1phZYHEPQO1ECFXqoiRORipA0ri0yr02.setFocused(false);
         super.render(var1, var2, var3, var4);
      }
   }

   private void m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0() {
      if (((AutoReconnectModule)NativeBridge.module(AutoReconnectModule.class)).isToggled()) {
         float var1 = this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
            (AutoReconnectModule)NativeBridge.module(AutoReconnectModule.class)
         );
         if (!(var1 > 0.0F)) {
            ServerInfo var2 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz
               .m$$YNYXrDeBoo0tcBdtkZdrvKgnXKVkhrZ7QWBeS5J8PxTq1n7TSFkf4Jyf3oubyNt7VTVv9mjqrSkANJzTpGmu8TRyJPiLWcGli(
                  (1305365083 ^ protectionSeed) >>> (protectionSeed & 31) | (1305365083 ^ protectionSeed) << 32 - (protectionSeed & 31)
               );
            if (var2 != null) {
               ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), this.client, ServerAddress.parse(var2.address), var2, true, null);
            }
         }
      }
   }

   private Text m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB() {
      MutableText var1 = Text.literal("AutoReconnect ");
      String var2 = this.info.reason().getString();
      boolean var3 = ((AutoReconnectModule)NativeBridge.module(AutoReconnectModule.class)).isToggled()
         && (!var2.contains("Mio") || !var2.contains("[AutoLog]"));
      float var4 = this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
         (AutoReconnectModule)NativeBridge.module(AutoReconnectModule.class)
      );
      if (MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz.m$$uHljFKOjEUmhFDTus5zJdNFv9hzWmk7LSyDL4Ufp92Gy43PVtnUdO2cmtPuXVvLDifodoFKe7tqHCSZ8eLk9SCgsy2h3j8O87
         )
       {
         return var1.append(Formatting.RED + "AutoLogged");
      } else {
         return var3 ? var1.append(Formatting.GREEN + "%.1fs".formatted(var4)) : var1.append(Formatting.RED + "OFF");
      }
   }

   private float m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(AutoReconnectModule var1) {
      if (var1 == null) {
         return 0.1F;
      }

      float var2 = (Float)var1.m$$sAojUAtrk34rbtJKl0kaMrPkhBRWSncLagNt5B1LyqLeGQKYMuIHeqU9g3qBcfeML4kcZ23ZXYiQGonaopQEycnb0Lu4d9xAo.getValue()
         + (Integer)var1.m$$nXHPHlBetvnO9WqEFXVzt5afncBc0qnftGD9fUwL28qiB40jFTydstbCv1jNRLEjwN6b8Qo0eYxp81WWF0ySwODgplp8plm0j.getValue()
            * ((17624 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535));
      return Math.max(
         var2
            - (float)(System.currentTimeMillis() - this.m$$IyyXFHEcLDntPeG5rQLokO5KPiii11FrzDrTSJ9sdARL4QxlUUww1O3mIABcv5fZ6RSkVozs5Qp7pCh4yBceL2HsanJmHtUNk)
               / 1000.0F,
         0.0F
      );
   }
}
