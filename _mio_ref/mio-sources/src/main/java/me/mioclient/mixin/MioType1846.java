package me.mioclient.mixin;

import com.mojang.authlib.GameProfile;
import java.util.List;
import me.mioclient.IRCModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0270;
import me.mioclient.MioType1714;
import me.mioclient.NameProtectModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.Identifier;
import net.minecraft.util.AssetInfo.TextureAsset;
import net.minecraft.util.AssetInfo.TextureAssetInfo;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayerEntity.class)
public abstract class MioType1846 extends PlayerEntity {
   private static final Identifier m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6 = Identifier.of(
      "mio-mount", "textures/skin_protect.png"
   );
   private static IRCModule m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ;
   private static NameProtectModule m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0;
   @Unique
   private static final List m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB = List.of(
      new MioType1714("cattyyyn", "pepsi.png"), new MioType1714("u3o", "tetris.png"), new MioType1714("asphyxia1337", "suckmy.png")
   );
   private static int protectionSeed;

   public MioType1846(World var1, GameProfile var2) {
      super(var1, var2);
   }

   @Inject(method = "getSkin", at = @At("RETURN"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(CallbackInfoReturnable var1) {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      SkinTextures var3 = (SkinTextures)var1.getReturnValue();
      Object var4 = var3.body();
      PlayerSkinType var5 = var3.model();
      if (((NameProtectModule)NativeBridge.module(NameProtectModule.class)).isToggled()
         && (Boolean)((NameProtectModule)NativeBridge.module(NameProtectModule.class))
            .m$$e0Kr7zzTHUzDPSO3VDwP5zsW0YLfm5MW0N5tehC7AIhAh59S1pfNJNDja0Q1HBMv1kSsjcHOvdpHWLjm41oQWqX4GiGcLDGBa
            .getValue()
         && var2.getGameProfile().name().equals(this.getGameProfile().name())) {
         var4 = new TextureAssetInfo(
            m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6,
            m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6
         );
         var5 = PlayerSkinType.WIDE;
         if ((Boolean)((NameProtectModule)NativeBridge.module(NameProtectModule.class))
            .m$$H7R4Zjqtq4nfBvhT5syU0viXQdrqw17DgC3Uhtan0VdLPmdkUOG6LpFoqUnSlYIXqh59xDDKEFJHxuDMNHv16hRAKFeY5RU9O
            .getValue()) {
            var5 = PlayerSkinType.SLIM;
         }

         var1.setReturnValue(new SkinTextures((TextureAsset)var4, var3.cape(), var3.elytra(), var5, var3.secure()));
      }

      String var6 = this.getGameProfile().name();
      MioType1714 var7 = new MioType1714(var6, "")
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB,
            ((java.util.function.Predicate<me.mioclient.MioType1714>) (var1x -> var1x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(
                  ((1188418756 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (1188418756 ^ protectionSeed ^ protectionSeed << 1) << 29)
                     ^ protectionSeed
                     ^ protectionSeed >>> 1
               )
               .equals(var6)))
         );
      if (var7 != null) {
         TextureAssetInfo var10 = new TextureAssetInfo(
            var7.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar(
               ((-728611023 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-728611023 ^ protectionSeed ^ protectionSeed << 1) << 29)
                  ^ protectionSeed
                  ^ protectionSeed >>> 1
            ),
            var7.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar(
               -522344056 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
            )
         );
         var1.setReturnValue(new SkinTextures((TextureAsset)var4, var10, var3.elytra(), var5, var3.secure()));
         var1.cancel();
      } else if (MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3
            .m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(
               (26 ^ protectionSeed & 0xFF) << 24
                  | (248 ^ protectionSeed >>> 8 & 0xFF) << 16
                  | (117 ^ protectionSeed >>> 16 & 0xFF) << 8
                  | 81 ^ protectionSeed >>> 24 & 0xFF
            )
         && (Boolean)((IRCModule)NativeBridge.module(IRCModule.class))
            .m$$yqH5crb5zUNjfaiaUTWxOPkfAiS7HY1Tb5dcyzheCVG3aA0i0ED5LIp4rzByhlJl7L4dYbQouY3hZZ9c3yNg75VDceyNOEpJb
            .getValue()) {
         Identifier var8 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3
            .m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7(
               this.getGameProfile().name(),
               (-118478518 ^ protectionSeed) >>> (protectionSeed & 31) | (-118478518 ^ protectionSeed) << 32 - (protectionSeed & 31)
            );
         if (var8 != null) {
            TextureAssetInfo var9 = new TextureAssetInfo(var8, var8);
            var1.setReturnValue(new SkinTextures((TextureAsset)var4, var9, var3.elytra(), var5, var3.secure()));
            var1.cancel();
         }
      }
   }

   @Inject(method = "tick", at = @At("TAIL"))
   public void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(CallbackInfo var1) {
      if (MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(this)) {
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(new MioType0270());
      }
   }
}
