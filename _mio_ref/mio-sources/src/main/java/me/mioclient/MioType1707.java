package me.mioclient;

import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;
import net.minecraft.world.tick.TickManager;

public class MioType1707 extends MioType1532 implements MioContract1416 {
   private final RegistryEntry m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ;

   public MioType1707(RegistryEntry var1, Supplier<Boolean> var2) {
      super(
         () -> {
            ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Map var10000 = ((LivingEntity)var4).getActiveStatusEffects();
            RegistryEntry var6 = var1;
            Map var5 = var10000;
            StatusEffectInstance var1x = (StatusEffectInstance)var5.get(var6);
            if (var1x == null) {
               return Text.empty();
            }

            int var7 = 1065353216;
            ClientWorld var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            TickManager var9 = var8.getTickManager();
            float var12 = var9.getTickRate();
            float var11 = 1.0F;
            StatusEffectInstance var10 = var1x;
            Text var13 = StatusEffectUtil.getDurationText(var10, var11, var12);
            String var2x = var13.getString();
            String var15 = "0";
            String var14 = var2x;
            if (var14.startsWith(var15)) {
               byte var17 = 1;
               String var16 = var2x;
               var2x = var16.substring(var17);
            }

            StatusEffectInstance var18 = var1x;
            String var26;
            if (var18.getAmplifier() == 0) {
               var26 = "";
            } else {
               StatusEffectInstance var19 = var1x;
               var26 = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19.getAmplifier() + 1)
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$0());
            }

            String var3 = var26;
            String var27 = recoveredText$1();
            Object[] var10001 = new Object[4];
            RegistryEntry var20 = var1;
            StatusEffect var21 = (StatusEffect)var20.value();
            Text var22 = var21.getName();
            var10001[0] = var22.getString();
            var10001[1] = var3;
            var10001[2] = Formatting.WHITE;
            var10001[3] = var2x;
            Object[] var24 = var10001;
            String var23 = var27;
            String var25 = var23.formatted(var24);
            return Text.literal(var25);
         },
         var2
      );
      this.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ = var1;
   }

   public RegistryEntry m$$sAcyZMTVBfzULPth2k3qNhzfV0ZCq3xqOSkZV5u5slI34LEEChnTidneLh4j9ZkZY4GNNaj7kcQEPwBKY3fdAbSNCNXEUrvn5(int var1) {
      return this.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "\u0001 ";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "%s %s%s%s";
   }
}
