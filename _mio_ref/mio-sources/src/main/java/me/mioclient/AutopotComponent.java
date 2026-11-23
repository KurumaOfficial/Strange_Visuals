package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Collections;
import java.util.Set;
import me.mioclient.portable.NativeBridge;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.crash.CrashException;

public final class AutopotComponent extends MioType0758 {
   private static AutoPotModule m$$WUfKpPLqZKj6xZPRZjhVSP0aYzXWoobphmHRFFib3mNsWKh480gvFsamkcVg7LqZ93FQnmW6lNRJyfLc1xnfzytse5Rsy23w8;

   public AutopotComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$1();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      String var10002 = recoveredText$2();
      int var4 = -415048510;
      Registry var3 = Registries.POTION;
      ArgumentType var6 = MioType1484.registry(var3, var4);
      String var5 = var10002;
      RequiredArgumentBuilder var13 = MioType0758.argument(var5, var6);
      Command var8 = this::m$$IzxcqkpClb8Znlv4jJPsTXKy04vCFgMkaBfmaloOmh91rQYi68ZafUsmGvgvjcdiuck65TUY9MXagqnqjHV2JFZ1PDmEcSaYg;
      RequiredArgumentBuilder var7 = var13;
      ArgumentBuilder var10 = var7.executes(var8);
      LiteralArgumentBuilder var9 = var10001;
      ArgumentBuilder var12 = var9.then(var10);
      LiteralArgumentBuilder var11 = var1;
      var11.then(var12);
   }

   private int m$$IzxcqkpClb8Znlv4jJPsTXKy04vCFgMkaBfmaloOmh91rQYi68ZafUsmGvgvjcdiuck65TUY9MXagqnqjHV2JFZ1PDmEcSaYg(CommandContext var1) {
      String var10001 = recoveredText$2();
      Class<Potion> var5 = Potion.class;
      String var4 = var10001;
      CommandContext<?> var3 = var1;
      Potion var2 = var3.getArgument(var4, var5);
      MioType0530 var10000 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
      Runnable var9 = () -> {
         AutoPotModule var10000x = (AutoPotModule)NativeBridge.module(AutoPotModule.class);
         int var2x = 1047536425;
         AutoPotModule var1x = var10000x;
         if (!var1x.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR(var2x)) {
            var10000x = (AutoPotModule)NativeBridge.module(AutoPotModule.class);
            Potion var3x = var2;
            Set var10001x = Collections.singleton(var3x);
            int var6x = 1872914903;
            Set var5x = var10001x;
            AutoPotModule var4x = var10000x;
            var4x.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5x, var6x);
         }
      };
      byte var8 = 0;
      Runnable var7 = var9;
      MioType0530 var6 = var10000;
      var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
      return 1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "autopot";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "throw";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "effect";
   }
}
