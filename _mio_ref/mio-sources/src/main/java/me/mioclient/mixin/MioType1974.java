package me.mioclient.mixin;

import com.mojang.authlib.GameProfile;
import me.mioclient.MioContract1497;
import net.minecraft.client.network.PlayerListEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerListEntry.class)
public class MioType1974 implements MioContract1497 {
   @Unique
   private long m$$YjWkfAKQ2TdmZwkjfudnhse2kYWKtUNXKhq2cNZVB97M68ltga5ijXolxW3Z3kP7uC38tuZkF4dRx0vyBOPSIYE5hOMMdpmWk;
   private static int protectionSeed;

   @Inject(method = "<init>", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      GameProfile var1, boolean var2, CallbackInfo var3
   ) {
      this.m$$YjWkfAKQ2TdmZwkjfudnhse2kYWKtUNXKhq2cNZVB97M68ltga5ijXolxW3Z3kP7uC38tuZkF4dRx0vyBOPSIYE5hOMMdpmWk = System.currentTimeMillis();
   }

   @Override
   public long mio$getJoinTime() {
      return this.m$$YjWkfAKQ2TdmZwkjfudnhse2kYWKtUNXKhq2cNZVB97M68ltga5ijXolxW3Z3kP7uC38tuZkF4dRx0vyBOPSIYE5hOMMdpmWk;
   }
}
