package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;

public final class ModuleManager extends MioType1036 implements MioContract1416, MioContract1450 {
   private final Object2ObjectOpenHashMap m$$iwGxIypIR5N3blbMYLfScQpzBRpERTsDmc5kmiic2vauX4RwDH08xnohn0xqj5NsDlLWrJ3BCLEWD5DAvun7Zbiddg1KI0sr2 = new Object2ObjectOpenHashMap();

   public ModuleManager() {
      ModuleManager var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
      ModuleManager var3 = this;
      NativeRuntime.lg0pUSiwjyx5xyyuUzfKo58XaSiJjqB9ykY2q050zIbPULPS3rOPsx6n842sQnZo29UrPejRFvfZvHTuOAK3HdLhbJvouKyfgiCO(var3);
      int var5 = 800760812;
      ModuleManager var4 = this;
      var4.m$$zlAwlIwqPB0y5xppjWHLPI9QuYFPnwCaq8cHikZBuopxBED4jcp8YrrAR8YACv6RYwB8vUHjmiKep7Dm9rVJceXlEd0KrTuiH(var5);
      int var7 = -1118140834;
      ModuleManager var6 = this;
      var6.m$$4tfkOnxzKtUGSEkgupJcYRkTrzKbB0MQy2NC5ioBM2EhW5lEVHGlJcRergl1SoQRElukcTwOH536qsMJBP2hVOso1xYQOFRiH(var7);
      List var10000 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
      Function<Module, String> lambdaLocal8 = MioType1695::getName;
      Comparator var10 = Comparator.comparing(lambdaLocal8);
      List var9 = var10000;
      var9.sort(var10);
   }

   private void m$$4tfkOnxzKtUGSEkgupJcYRkTrzKbB0MQy2NC5ioBM2EhW5lEVHGlJcRergl1SoQRElukcTwOH536qsMJBP2hVOso1xYQOFRiH(int var1) {
   }

   private void m$$zlAwlIwqPB0y5xppjWHLPI9QuYFPnwCaq8cHikZBuopxBED4jcp8YrrAR8YACv6RYwB8vUHjmiKep7Dm9rVJceXlEd0KrTuiH(int var1) {
      MioContract0829 var2 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (var2.m$$AfYItpiBfiprGUmAttdm5qIAHyaMTzpkeXtqqheCkkz8dQOoOCJnlbufG80RzaIU5WaCUyiP6T6xU5T2GC1TVGUqmVeGgISap()) {
         BaritoneModule var4 = new BaritoneModule();
         ModuleManager var3 = this;
         var3.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var4);
         ObstaclePasserModule var6 = new ObstaclePasserModule();
         ModuleManager var5 = this;
         var5.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var6);
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1009 var1) {
      short var5 = 292;
      if (!MioType1213.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var5)) {
         KeyBinding var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.pickItemKey;
         List var6 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
         Iterator var3 = var6.iterator();

         while (true) {
            Iterator var7 = var3;
            if (!var7.hasNext()) {
               return;
            }

            Iterator var8 = var3;
            Module var4 = (Module)var8.next();
            Module var9 = var4;
            Keybind var10000 = var9.getKeybind();
            int var11 = -235941614;
            Keybind var10 = var10000;
            boolean var26 = var10.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var11);
            MioType1009 var12 = var1;
            if (var26 == var12.m$$ho5odzwcjYWHGhAoqmdAhe5oQ639MGfArysesHJEqwJIR1ycyfMJfS3FEzLqavXiYFCIi14mgl6QatprqoFBwxoCxepAMMa5G()) {
               Module var13 = var4;
               var10000 = var13.getKeybind();
               int var15 = -1423410056;
               Keybind var14 = var10000;
               int var28 = var14.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var15);
               MioType1009 var16 = var1;
               if (var28 == var16.m$$8bQKA5It4UctDUlrWqVL8QtYMPwg4qRTybN0DcsJZph2PArR2vSygRgSFFEpqjCHoQsEsDK5ltEzzMUr0SzHVN7zhCgzNIyKR()) {
                  KeyBinding var17 = var2;
                  if (!var17.isUnbound()) {
                     Module var18 = var4;
                     var10000 = var18.getKeybind();
                     Key var20 = var2.boundKey;
                     Keybind var19 = var10000;
                     if (MioType1213.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20)) {
                        MioType1009 var21 = var1;
                        var21.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
                     }
                  }

                  Module var22 = var4;
                  var10000 = var22.getKeybind();
                  int var24 = -789644938;
                  Keybind var23 = var10000;
                  if (var23.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var24)
                     == Keybind.MioEnum1293.TOGGLE) {
                     Module var25 = var4;
                     var25.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
                  }
               }
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -200)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      List var6 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
      Iterator var2 = var6.iterator();

      while (true) {
         Iterator var7 = var2;
         if (!var7.hasNext()) {
            return;
         }

         Iterator var8 = var2;
         Module var3 = (Module)var8.next();
         Module var9 = var3;
         Keybind var4 = var9.getKeybind();
         int var11 = -789644938;
         Keybind var10 = var4;
         boolean var5 = var10.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var11)
            == Keybind.MioEnum1293.HOLD;
         int var13 = 18387197;
         Keybind var12 = var4;
         if (!var12.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var13)) {
            int var15 = -789644938;
            Keybind var14 = var4;
            if (var14.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var15) != Keybind.MioEnum1293.TOGGLE
               )
             {
               if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen != null) {
                  Module var16 = var3;
                  if (var16.isToggled() != var5) {
                     continue;
                  }
               }

               Keybind var17 = var4;
               boolean var19 = var5 == MioType1213.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var17);
               Module var18 = var3;
               var18.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var19);
            }
         }
      }
   }

   public List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1311 var1) {
      List var2 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
      Stream var10000 = var2.stream();
      Predicate<Module> lambdaLocal4 = var1x -> {
         int var3x = -595181626;
         Module var2x = var1x;
         return var2x.getCategory(var3x) == var1;
      };
      Stream var3 = var10000;
      var10000 = var3.filter(lambdaLocal4);
      Collector var6 = Collectors.toList();
      Stream var5 = var10000;
      return ((java.util.List) (java.lang.Object) (var5.collect(var6)));
   }

   public List m$$RxVjBeNqpSX1BziYLfdAofJSh1qtNw1TBQ1OVxc8GUEvr2xQ3Gdgjzu5AhO0BWaSxnvRKxlix2KLJcYjiqxpKdEtRWLhYHlGq(int var1) {
      ArrayList var2 = new ArrayList();
      List var10000 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
      Consumer<Module> lambdaLocal4 = var1x -> {
         if (var1x instanceof MioType0259 var2x) {
            MioType0259 var4x = var2x;
            List var3x = var2;
            var3x.add(var4x);
         }
      };
      List var3 = var10000;
      var3.forEach(lambdaLocal4);
      return var2;
   }

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      String var10001 = recoveredText$0();
      String var7 = recoveredText$1();
      String var6 = var10001;
      JsonObject var5 = var1;
      var5.addProperty(var6, var7);
      var10001 = recoveredText$2();
      String var10 = recoveredText$3();
      String var9 = var10001;
      JsonObject var8 = var1;
      var8.addProperty(var9, var10);
      ModuleManager var11 = this;
      List var12 = (List)var11.getRegistry();
      Iterator var2 = var12.iterator();

      while (true) {
         Iterator var13 = var2;
         if (!var13.hasNext()) {
            return var1;
         }

         Iterator var14 = var2;
         Module var3 = (Module)var14.next();
         if (!(var3 instanceof MioType1768)) {
            try {
               Module var15 = var3;
               var10001 = var15.getConfigName();
               Module var16 = var3;
               JsonElement var19 = var16.toJson();
               String var18 = var10001;
               JsonObject var17 = var1;
               var17.add(var18, var19);
            } catch (Exception var20) {
            }
         }
      }
   }

   @Override
   public void fromJson(JsonElement var1) {
      ModuleManager var5 = this;
      List var6 = (List)var5.getRegistry();
      Iterator var2 = var6.iterator();

      while (true) {
         Iterator var7 = var2;
         if (!var7.hasNext()) {
            return;
         }

         Iterator var8 = var2;
         Module var3 = (Module)var8.next();
         if (!(var3 instanceof MioType1768)) {
            try {
               JsonElement var9 = var1;
               JsonObject var10001 = var9.getAsJsonObject();
               Module var10 = var3;
               String var12 = var10.getConfigName();
               JsonObject var11 = var10001;
               JsonElement var14 = var11.get(var12);
               Module var13 = var3;
               var13.fromJson(var14);
            } catch (Exception var15) {
            }
         }
      }
   }

   @Override
   public String getConfigName() {
      return recoveredText$4();
   }

   public boolean m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Module var1) {
      Class var2 = var1.getClass();
      if (MioType0208.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2)) {
         return false;
      }

      Module var3 = var1;
      MioType0208.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
      Object2ObjectOpenHashMap var10000 = this.m$$iwGxIypIR5N3blbMYLfScQpzBRpERTsDmc5kmiic2vauX4RwDH08xnohn0xqj5NsDlLWrJ3BCLEWD5DAvun7Zbiddg1KI0sr2;
      Class var10001 = var1.getClass();
      Module var6 = var1;
      Class var5 = var10001;
      Object2ObjectOpenHashMap var4 = var10000;
      var4.put(var5, var6);
      return super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
   }

   public boolean m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Module var1, int var2) {
      Object2ObjectOpenHashMap var10000 = this.m$$iwGxIypIR5N3blbMYLfScQpzBRpERTsDmc5kmiic2vauX4RwDH08xnohn0xqj5NsDlLWrJ3BCLEWD5DAvun7Zbiddg1KI0sr2;
      Class var10001 = var1.getClass();
      Module var5 = var1;
      Class var4 = var10001;
      Object2ObjectOpenHashMap var3 = var10000;
      var3.remove(var4, var5);
      return super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1);
   }

   @Deprecated
   public Module m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Class var1) {
      Class var3 = var1;
      Object2ObjectOpenHashMap var2 = this.m$$iwGxIypIR5N3blbMYLfScQpzBRpERTsDmc5kmiic2vauX4RwDH08xnohn0xqj5NsDlLWrJ3BCLEWD5DAvun7Zbiddg1KI0sr2;
      return (Module)var2.get(var3);
   }

   // $VF: synthetic method
   @Override
   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioContract1193 var1) {
      Module var10001 = (Module)var1;
      int var4 = -1725710468;
      Module var3 = var10001;
      ModuleManager var2 = this;
      return var2.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var3, var4);
   }

   // $VF: synthetic method
   @Override
   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract1193 var1) {
      Module var3 = (Module)var1;
      ModuleManager var2 = this;
      return var2.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var3);
   }

   // $VF: synthetic method
   @Deprecated
   @Override
   public MioContract1193 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Class var1) {
      Class var3 = var1;
      ModuleManager var2 = this;
      return var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var3);
   }

   // $VF: synthetic method
   @Override
   public boolean unregister(Object var1) {
      Module var10001 = (Module)var1;
      int var4 = -1725710468;
      Module var3 = var10001;
      ModuleManager var2 = this;
      return var2.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var3, var4);
   }

   // $VF: synthetic method
   @Override
   public boolean register(Object var1) {
      Module var3 = (Module)var1;
      ModuleManager var2 = this;
      return var2.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var3);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "client";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "mio-fabric";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "category";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "all";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "modules.json";
   }
}
