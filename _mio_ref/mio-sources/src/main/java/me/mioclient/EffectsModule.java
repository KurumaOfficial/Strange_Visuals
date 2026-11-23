package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntry.Reference;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class EffectsModule extends MioType1768 {
   private final MioType0042 m$$767v7Epv7SsSh6WPjjDdRmlAOCN45wvZGkBTUCeTxJtVrquxrOz14U8n84Fm28SgYQ3KrMW4DSlhL3QAALuWEtNd0NGA8g1c0;
   private final MioType0042 m$$hNsPgvRCs39Yn3Ud3cZ1nY92Qiut5cLJOGKh8UaK1jGjI4oQTJJEcR58C8ry9fXxKQvPEN47zFIVEkR3eITtmCGewvnrZ4Q0s;
   private final MioType0042 m$$STzsTSheS0UK4DBHa7qY9M4w7HjbGW04ogwnlx3iiiTFBvpdZfooqOOSeHrgOkcVwCRaQfXb9mvjhZ6hT4PtKdWHJAI9iPMvj;
   private final List m$$cF58AAql8i5UphGjGEBhckhICdpi3ootF3yTnGldCbr9yYmo9aoCrHkv7LHLWGTmNFdik4X8NJBdmkFg3Ovq1SUEPIBUJL3rC;

   public EffectsModule() {
      super(recoveredText$0(), recoveredText$1());
      MioType0394 var3 = new MioType0394(recoveredText$2(), MioEnum1089.ANY);
      EffectsModule var2 = this;
      this.m$$767v7Epv7SsSh6WPjjDdRmlAOCN45wvZGkBTUCeTxJtVrquxrOz14U8n84Fm28SgYQ3KrMW4DSlhL3QAALuWEtNd0NGA8g1c0 = var2.add(var3);
      MioType1310 var5 = new MioType1310(recoveredText$0(), Registries.STATUS_EFFECT);
      EffectsModule var4 = this;
      this.m$$hNsPgvRCs39Yn3Ud3cZ1nY92Qiut5cLJOGKh8UaK1jGjI4oQTJJEcR58C8ry9fXxKQvPEN47zFIVEkR3eITtmCGewvnrZ4Q0s = var4.add(var5);
      String var10004 = recoveredText$3();
      boolean var6 = false;
      MioType1316 var8 = new MioType1316(var10004, var6);
      EffectsModule var7 = this;
      this.m$$STzsTSheS0UK4DBHa7qY9M4w7HjbGW04ogwnlx3iiiTFBvpdZfooqOOSeHrgOkcVwCRaQfXb9mvjhZ6hT4PtKdWHJAI9iPMvj = var7.add(var8);
      this.m$$cF58AAql8i5UphGjGEBhckhICdpi3ootF3yTnGldCbr9yYmo9aoCrHkv7LHLWGTmNFdik4X8NJBdmkFg3Ovq1SUEPIBUJL3rC = new ArrayList();
      MioType0983 var1 = new MioType0983(this, this.m$$cF58AAql8i5UphGjGEBhckhICdpi3ootF3yTnGldCbr9yYmo9aoCrHkv7LHLWGTmNFdik4X8NJBdmkFg3Ovq1SUEPIBUJL3rC) {
         @Override
         public Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float var1, MioType1532 var2x) {
            MioType1707 var10000 = (MioType1707)var2x;
            int var5x = -1762535428;
            MioType1707 var4x = var10000;
            RegistryEntry var6x = var4x.m$$sAcyZMTVBfzULPth2k3qNhzfV0ZCq3xqOSkZV5u5slI34LEEChnTidneLh4j9ZkZY4GNNaj7kcQEPwBKY3fdAbSNCNXEUrvn5(var5x);
            StatusEffect var3x = (StatusEffect)var6x.value();
            MioType0042 var7x = EffectsModule.this.m$$STzsTSheS0UK4DBHa7qY9M4w7HjbGW04ogwnlx3iiiTFBvpdZfooqOOSeHrgOkcVwCRaQfXb9mvjhZ6hT4PtKdWHJAI9iPMvj;
            Boolean var8x = (Boolean)var7x.getValue();
            if (var8x) {
               StatusEffect var9 = var3x;
               return new Color(var9.getColor(), false);
            } else {
               return super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2x);
            }
         }

         private static CrashException a(CrashException var0) {
            return var0;
         }
      };
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
      this.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(-485518890)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1753.BOTTOM_RIGHT);
      MioType0042 var10000 = this.m$$hNsPgvRCs39Yn3Ud3cZ1nY92Qiut5cLJOGKh8UaK1jGjI4oQTJJEcR58C8ry9fXxKQvPEN47zFIVEkR3eITtmCGewvnrZ4Q0s;
      Predicate<Set> var10001 = var1x -> {
         MioType0042 var2x = this.m$$767v7Epv7SsSh6WPjjDdRmlAOCN45wvZGkBTUCeTxJtVrquxrOz14U8n84Fm28SgYQ3KrMW4DSlhL3QAALuWEtNd0NGA8g1c0;
         return var2x.getValue() != MioEnum1089.ANY;
      };
      int var11 = 462569197;
      Predicate<Set> lambdaLocal10 = var10001;
      MioType0042 var9 = var10000;
      var9.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal10, var11);
   }

   @Override
   public void onEnable() {
      List var1 = this.m$$cF58AAql8i5UphGjGEBhckhICdpi3ootF3yTnGldCbr9yYmo9aoCrHkv7LHLWGTmNFdik4X8NJBdmkFg3Ovq1SUEPIBUJL3rC;
      var1.clear();
      Registry var2 = Registries.STATUS_EFFECT;
      Stream var10000 = ((RegistryWrapper)var2).streamEntries();
      Consumer<Reference> lambdaLocal4 = var1x -> {
         List var10000x = this.m$$cF58AAql8i5UphGjGEBhckhICdpi3ootF3yTnGldCbr9yYmo9aoCrHkv7LHLWGTmNFdik4X8NJBdmkFg3Ovq1SUEPIBUJL3rC;
         MioType1707 var3x = new MioType1707(var1x, () -> {
            boolean var12;
            label13: {
               ClientPlayerEntity var2xx = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Map var10000xx = ((LivingEntity)var2xx).getActiveStatusEffects();
               Reference var4x = var1x;
               Map var3xx = var10000xx;
               if (var3xx.containsKey(var4x)) {
                  MioType0042 var5 = this.m$$767v7Epv7SsSh6WPjjDdRmlAOCN45wvZGkBTUCeTxJtVrquxrOz14U8n84Fm28SgYQ3KrMW4DSlhL3QAALuWEtNd0NGA8g1c0;
                  MioEnum1089 var11 = (MioEnum1089)var5.getValue();
                  Reference var6 = var1x;
                  StatusEffect var10001 = (StatusEffect)var6.value();
                  MioType0042 var9 = this.m$$hNsPgvRCs39Yn3Ud3cZ1nY92Qiut5cLJOGKh8UaK1jGjI4oQTJJEcR58C8ry9fXxKQvPEN47zFIVEkR3eITtmCGewvnrZ4Q0s;
                  StatusEffect var8 = var10001;
                  MioEnum1089 var7 = var11;
                  if (var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9)) {
                     var12 = true;
                     break label13;
                  }
               }

               var12 = false;
            }

            boolean var10 = var12;
            return var10;
         });
         List var2x = var10000x;
         var2x.add(var3x);
      };
      Stream var3 = var10000;
      var3.forEach(lambdaLocal4);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      List var10000 = this.m$$cF58AAql8i5UphGjGEBhckhICdpi3ootF3yTnGldCbr9yYmo9aoCrHkv7LHLWGTmNFdik4X8NJBdmkFg3Ovq1SUEPIBUJL3rC;
      Function<MioType1707, String> lambdaLocal2 = var0 -> {
         int var2x = -1762535428;
         MioType1707 var1x = var0;
         RegistryEntry var3x = var1x.m$$sAcyZMTVBfzULPth2k3qNhzfV0ZCq3xqOSkZV5u5slI34LEEChnTidneLh4j9ZkZY4GNNaj7kcQEPwBKY3fdAbSNCNXEUrvn5(var2x);
         StatusEffect var4x = (StatusEffect)var3x.value();
         Text var5 = var4x.getName();
         return var5.getString();
      };
      Comparator var4 = Comparator.comparing(lambdaLocal2);
      List var3 = var10000;
      var3.sort(var4);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Effects";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "potions";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Selection";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Vanilla";
   }
}
