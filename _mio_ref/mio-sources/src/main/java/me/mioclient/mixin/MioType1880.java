package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import java.util.Optional;
import me.mioclient.ChestSearchBarModule;
import me.mioclient.InventoryTweaksModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0729;
import me.mioclient.MioType0857;
import me.mioclient.MioType1031;
import me.mioclient.MioType1147;
import me.mioclient.MioType1213;
import me.mioclient.MioType1537;
import me.mioclient.TooltipsModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.tooltip.HoveredTooltipPositioner;
import net.minecraft.client.input.KeyInput;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.map.MapState;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(HandledScreen.class)
public class MioType1880 implements MioContract1416 {
   private static ChestSearchBarModule m$$REpNm1JauFS5PgdVmQZ8Gx5XJabgRWzt8kS9pxYW6Hn3UOjfxiNCNow7gxU1rzBDLMIt2tC8GF2Ph7WLjI4BWyK9oGtNge48Q;
   private static TooltipsModule m$$uWmepcsQa58fXrxLzJMILiMWv3X5gNgQXgywkAd7hkFOs5TEeoiTrVY6JfKmE4oUhurIu0JNYBXZ8tNqS7JkjDN7dYbqoBNfm;
   private static InventoryTweaksModule m$$jXyJTSvGi5JghvvbrS6nvjsVZIXeMB2CJv2Yp7GgGBHkfQUDbWoDZkQ6mbAnfDKKiIFAJMKCbUmziWuoprwEzMRvv7nux8snm;
   @Shadow
   @Nullable
   protected Slot focusedSlot;
   @Unique
   private int m$$Wxs83AaZ6oFwVOFgJcPoBTsLf7V0WAmPLVLqgNY3brwHvc9k4nZ6PEVsyf728xrErKBHJwPlbBk4YsTjeTggcktZ6lysSb1sb;
   @Unique
   private int m$$lxT45jBgncLf86QT7LuNEhMYjgT8At0k6aN8pAVlPTrtwJbwvZVubE6VYIoxOQsWY1Xw4HtoMM4OgsSqrRIPTplmFzxiCSfg8;
   @Unique
   private int m$$pPuOLpME9ltQikPaEy4gDgs6OUammAchVIDevSiX7xM9HDNymjvDoohmYXvjeG4y3MsDEwTdvGvjRzlSm2g1uxZkxnYx1oEjo;
   @Unique
   private int m$$ok1IEH4pDWpJvPxmpqTPShtMywKyzyOvM4XhvvYk8b0zBjNzjpyrHFODpNmePvxuSW0kWMBZPyEE5WxqUie3qjHrg1oPPhrnO;
   @Unique
   private Slot m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O;
   @Unique
   private MapState m$$DYfr5HbJ1bivESzo2xl9hDap4dmeZspx4xQA2OZTJpnqPRUIYN1zzgjE8rknTzbU87kCEMcV5VnqvL5RQQq0RxaciyP4VD0Iz;
   @Unique
   private int m$$mkFIlIqwpaaP1V3LbSbHmwtk1fVvOqeIVRRMwCXlm6Btli4QXT6LASkVtofSJXgCjLVNGWVWf9QlGhv3EuY46DY09JpjkvO1O;
   @Unique
   private final MioType1147 m$$JdwYpOkEAs48n4AlP9pkZgUHUMBGotoWMp54ddW1uWKqBWGEgZzUoVWQ95HMriIldJVoxJQleztcSmQPpZpabkhmeeAnA4sdv = new MioType1147(
      (HandledScreen)(Object)this
   );
   private static int protectionSeed;

   @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(KeyInput var1, CallbackInfoReturnable var2) {
      if ((ChestSearchBarModule)NativeBridge.module(ChestSearchBarModule.class) != null
         && ((ChestSearchBarModule)NativeBridge.module(ChestSearchBarModule.class)).isToggled()
         && MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6 != null
         && MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6.isFocused()
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.inventoryKey.matchesKey(var1)) {
         var2.setReturnValue(true);
      }
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void m$$bUWHXOl5q9gtMqphOOFyoH7SPiBmOoF4zXpNxaoKx5BeBiK3vxkDfxkSbfpJaqsNI7bUOnfoGQh6zb6Mr5kRtzG8yWGbGybso(CallbackInfo var1) {
      this.m$$JdwYpOkEAs48n4AlP9pkZgUHUMBGotoWMp54ddW1uWKqBWGEgZzUoVWQ95HMriIldJVoxJQleztcSmQPpZpabkhmeeAnA4sdv
         .m$$NwCasRiFSHiauOh6hDuYtai5Fid8IYB1VIh87MiqCDYdnJv9kMTXNtYkBgOuDOv6Pj3VgZHKgFOVzYXOSWCHWikBsIQfyw2WU();
   }

   @Inject(method = "drawMouseoverTooltip(Lnet/minecraft/client/gui/DrawContext;II)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, int var2, int var3, CallbackInfo var4
   ) {
      this.m$$JdwYpOkEAs48n4AlP9pkZgUHUMBGotoWMp54ddW1uWKqBWGEgZzUoVWQ95HMriIldJVoxJQleztcSmQPpZpabkhmeeAnA4sdv
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1);
      this.m$$JdwYpOkEAs48n4AlP9pkZgUHUMBGotoWMp54ddW1uWKqBWGEgZzUoVWQ95HMriIldJVoxJQleztcSmQPpZpabkhmeeAnA4sdv
         .m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(var2);
      this.m$$JdwYpOkEAs48n4AlP9pkZgUHUMBGotoWMp54ddW1uWKqBWGEgZzUoVWQ95HMriIldJVoxJQleztcSmQPpZpabkhmeeAnA4sdv
         .m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(var3);
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         this.m$$JdwYpOkEAs48n4AlP9pkZgUHUMBGotoWMp54ddW1uWKqBWGEgZzUoVWQ95HMriIldJVoxJQleztcSmQPpZpabkhmeeAnA4sdv
      );
   }

   @Inject(method = "renderMain(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("HEAD"))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      DrawContext var1, int var2, int var3, float var4, CallbackInfo var5
   ) {
      if (!MioType1213.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(
         (117 ^ protectionSeed & 0xFF) << 24
            | (79 ^ protectionSeed >>> 8 & 0xFF) << 16
            | (70 ^ protectionSeed >>> 16 & 0xFF) << 8
            | 204 ^ protectionSeed >>> 24 & 0xFF
      )) {
         this.m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O = this.focusedSlot;
      }

      this.m$$Wxs83AaZ6oFwVOFgJcPoBTsLf7V0WAmPLVLqgNY3brwHvc9k4nZ6PEVsyf728xrErKBHJwPlbBk4YsTjeTggcktZ6lysSb1sb = var2;
      this.m$$lxT45jBgncLf86QT7LuNEhMYjgT8At0k6aN8pAVlPTrtwJbwvZVubE6VYIoxOQsWY1Xw4HtoMM4OgsSqrRIPTplmFzxiCSfg8 = var3;
   }

   @Inject(method = "getSlotAt(DD)Lnet/minecraft/screen/slot/Slot;", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      double var1, double var3, CallbackInfoReturnable var5
   ) {
      if (this.m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O != null
         && ((TooltipsModule)NativeBridge.module(TooltipsModule.class))
            .m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(
               this.m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O.getStack(),
               (764501544 ^ protectionSeed) >>> (protectionSeed & 31) | (764501544 ^ protectionSeed) << 32 - (protectionSeed & 31)
            )) {
         var5.setReturnValue(this.m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O);
      }
   }

   @ModifyExpressionValue(
      method = "mouseClicked",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;isClickOutsideBounds(DDII)Z")
   )
   public boolean m$$bUWHXOl5q9gtMqphOOFyoH7SPiBmOoF4zXpNxaoKx5BeBiK3vxkDfxkSbfpJaqsNI7bUOnfoGQh6zb6Mr5kRtzG8yWGbGybso(boolean var1) {
      return this.m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O != null
            && ((TooltipsModule)NativeBridge.module(TooltipsModule.class))
               .m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(
                  this.m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O.getStack(),
                  ((int)(65535L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - -21367L) & 65535
               )
         ? false
         : var1;
   }

   @ModifyArgs(
      method = "mouseClicked",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;onMouseClick(Lnet/minecraft/screen/slot/Slot;IILnet/minecraft/screen/slot/SlotActionType;)V",
         ordinal = 1
      )
   )
   private void m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB(Args var1) {
      int var2 = var1.<Integer>get(-1706602633 ^ protectionSeed);
      if (this.m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O != null
         && ((TooltipsModule)NativeBridge.module(TooltipsModule.class))
            .m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(
               this.m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O.getStack(),
               (764501544 ^ protectionSeed) >>> (protectionSeed & 31) | (764501544 ^ protectionSeed) << 32 - (protectionSeed & 31)
            )
         && var2 == 0
         && this.m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O.getStack().isIn(ItemTags.BUNDLES)) {
         var1.set(-1706602633 ^ protectionSeed, 1);
      }
   }

   @ModifyArgs(
      method = "mouseReleased",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;onMouseClick(Lnet/minecraft/screen/slot/Slot;IILnet/minecraft/screen/slot/SlotActionType;)V",
         ordinal = 9
      )
   )
   private void m$$VzuGEw6f0oKo5OLqk5sACQr9LQHPg3Qc8HhwotLIQj5JXB2qtiq3xzjlEgyJHGrlnNgWdwwfNlpx6ttdWyXwxa3j0loZzd98l(Args var1) {
      Slot var2 = var1.get(0);
      int var3 = var1.<Integer>get(279970950 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1);
      if (((InventoryTweaksModule)NativeBridge.module(InventoryTweaksModule.class)).isToggled()
         && ((InventoryTweaksModule)NativeBridge.module(InventoryTweaksModule.class))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3)) {
         var1.set(
            ((-1630953174 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-1630953174 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8,
            var3 == 0 ? 1 : 0
         );
      }
   }

   @WrapWithCondition(
      method = "drawMouseoverTooltip(Lnet/minecraft/client/gui/DrawContext;II)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawTooltip(Lnet/minecraft/client/font/TextRenderer;Ljava/util/List;Ljava/util/Optional;IILnet/minecraft/util/Identifier;)V"
      )
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, TextRenderer var2, List var3, Optional var4, int var5, int var6, Identifier var7
   ) {
      if (this.m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O != null
         && ((TooltipsModule)NativeBridge.module(TooltipsModule.class))
            .m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(
               this.m$$QMv23CkAJYrvS1Bom1uuiLH34Z5cxlvEAn1Gm9x4OKHtrx0HPPObeeR3BJqiec24NwRKVYRu6HrIK8asooYwO56lDhYFtnN6O.getStack(),
               -1606751942 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )) {
         var5 = this.m$$pPuOLpME9ltQikPaEy4gDgs6OUammAchVIDevSiX7xM9HDNymjvDoohmYXvjeG4y3MsDEwTdvGvjRzlSm2g1uxZkxnYx1oEjo;
         var6 = this.m$$ok1IEH4pDWpJvPxmpqTPShtMywKyzyOvM4XhvvYk8b0zBjNzjpyrHFODpNmePvxuSW0kWMBZPyEE5WxqUie3qjHrg1oPPhrnO;
      } else {
         this.m$$pPuOLpME9ltQikPaEy4gDgs6OUammAchVIDevSiX7xM9HDNymjvDoohmYXvjeG4y3MsDEwTdvGvjRzlSm2g1uxZkxnYx1oEjo = var5;
         this.m$$ok1IEH4pDWpJvPxmpqTPShtMywKyzyOvM4XhvvYk8b0zBjNzjpyrHFODpNmePvxuSW0kWMBZPyEE5WxqUie3qjHrg1oPPhrnO = var6;
      }

      List var8 = MioType0857.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var3, var4);
      MioType0729 var9 = new MioType0729(
         (Screen)(java.lang.Object)(this),
         var8,
         var5,
         var6,
         this.m$$Wxs83AaZ6oFwVOFgJcPoBTsLf7V0WAmPLVLqgNY3brwHvc9k4nZ6PEVsyf728xrErKBHJwPlbBk4YsTjeTggcktZ6lysSb1sb,
         this.m$$lxT45jBgncLf86QT7LuNEhMYjgT8At0k6aN8pAVlPTrtwJbwvZVubE6VYIoxOQsWY1Xw4HtoMM4OgsSqrRIPTplmFzxiCSfg8
      );
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var9);
      if (!var9.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         ((MioContract1951)var1)
            .drawTooltipsHook(
               var2,
               var9.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(),
               var5,
               var6,
               HoveredTooltipPositioner.INSTANCE,
               null
            );
      }

      return false;
   }

   @Inject(method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;II)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, Slot var2, int var3, int var4, CallbackInfo var5
   ) {
      this.m$$DYfr5HbJ1bivESzo2xl9hDap4dmeZspx4xQA2OZTJpnqPRUIYN1zzgjE8rknTzbU87kCEMcV5VnqvL5RQQq0RxaciyP4VD0Iz = null;
      ItemStack var6 = var2.getStack();
      if (var6.isOf(Items.FILLED_MAP)) {
         int var7 = ((MapIdComponent)var6.getOrDefault(DataComponentTypes.MAP_ID, new MapIdComponent(-1))).id();
         if (var7 != -1) {
            this.m$$mkFIlIqwpaaP1V3LbSbHmwtk1fVvOqeIVRRMwCXlm6Btli4QXT6LASkVtofSJXgCjLVNGWVWf9QlGhv3EuY46DY09JpjkvO1O = var7;
            this.m$$DYfr5HbJ1bivESzo2xl9hDap4dmeZspx4xQA2OZTJpnqPRUIYN1zzgjE8rknTzbU87kCEMcV5VnqvL5RQQq0RxaciyP4VD0Iz = MioClient.m$$Zv7VVOu7Z9taIjKm8ehZa4ChxWDdSz140aCFUSxCGI0AwuXjcGHsJYCDVP6N3HiX4HzQ25nQWObwLDgtN6WpDWWkJyGDSJqgD
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6, var7);
         }
      }
   }

   @WrapWithCondition(
      method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;II)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawItem(Lnet/minecraft/item/ItemStack;III)V")
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, ItemStack var2, int var3, int var4, int var5
   ) {
      return !((TooltipsModule)NativeBridge.module(TooltipsModule.class)).isToggled()
         || !(Boolean)((TooltipsModule)NativeBridge.module(TooltipsModule.class))
            .m$$3jnYuQNjTLfLiG9nrfmG48NRrnY9NfoRJUO5KztruLu1oaULfuDEZ5qo8kMJrBY4LO57VGzEYGJvE6kxMz3qb5EotX1P9yiO2
            .getValue()
         || this.m$$DYfr5HbJ1bivESzo2xl9hDap4dmeZspx4xQA2OZTJpnqPRUIYN1zzgjE8rknTzbU87kCEMcV5VnqvL5RQQq0RxaciyP4VD0Iz == null;
   }

   @WrapWithCondition(
      method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;II)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawStackOverlay(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V"
      )
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, TextRenderer var2, ItemStack var3, int var4, int var5, String var6, @Local(argsOnly = true) Slot var7
   ) {
      if (((TooltipsModule)NativeBridge.module(TooltipsModule.class)).isToggled()
         && (Boolean)((TooltipsModule)NativeBridge.module(TooltipsModule.class))
            .m$$3jnYuQNjTLfLiG9nrfmG48NRrnY9NfoRJUO5KztruLu1oaULfuDEZ5qo8kMJrBY4LO57VGzEYGJvE6kxMz3qb5EotX1P9yiO2
            .getValue()
         && this.m$$DYfr5HbJ1bivESzo2xl9hDap4dmeZspx4xQA2OZTJpnqPRUIYN1zzgjE8rknTzbU87kCEMcV5VnqvL5RQQq0RxaciyP4VD0Iz != null) {
         MioType1031.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            this.m$$DYfr5HbJ1bivESzo2xl9hDap4dmeZspx4xQA2OZTJpnqPRUIYN1zzgjE8rknTzbU87kCEMcV5VnqvL5RQQq0RxaciyP4VD0Iz,
            this.m$$mkFIlIqwpaaP1V3LbSbHmwtk1fVvOqeIVRRMwCXlm6Btli4QXT6LASkVtofSJXgCjLVNGWVWf9QlGhv3EuY46DY09JpjkvO1O,
            var4,
            var5
         );
         if (!MioType1213.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(
            (~((20341 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (39697 ^ protectionSeed >>> 16 & 65535) & 65535
         )) {
            var1.drawStackOverlay(var2, var3, var4, var5);
         }

         return false;
      } else {
         return true;
      }
   }
}
