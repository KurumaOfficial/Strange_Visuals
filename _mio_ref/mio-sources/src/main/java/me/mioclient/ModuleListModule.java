package me.mioclient;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.stream.Stream;
import net.minecraft.util.crash.CrashException;

public class ModuleListModule extends MioType1768 {
   public final MioType0042 m$$fcTxag5wkf4gQwltEkR7nOmhmXQhCRAhiXJWYMECats1x6lr2shS47WgG6n8bZ5tSPhR46bHdhREjuCrPoSM7f7ANfjPeXw37;
   public final MioType0042 m$$XtlBNnlHh59y46JijZcMJtpiQEGFWuwbMex3VuTGvTCiLeW4KiG1V3UTdioZQgXJTyzEqdbMboF6P1mkqmK2yg00A61CIUlWJ;
   private final List m$$vvkDHZMEPMArEim4kUfAxr20B5IDrUu46EVLUF0ekLAFm9urH4dmIkSiX35hKaB13Laf5Uek0RSl2sTwV3tqDFbZ6OeQGkVUm;

   public ModuleListModule() {
      super(recoveredText$0(), recoveredText$1());
      String var10004 = recoveredText$2();
      boolean var1 = false;
      MioType1316 var3 = new MioType1316(var10004, var1);
      ModuleListModule var2 = this;
      this.m$$fcTxag5wkf4gQwltEkR7nOmhmXQhCRAhiXJWYMECats1x6lr2shS47WgG6n8bZ5tSPhR46bHdhREjuCrPoSM7f7ANfjPeXw37 = var2.add(var3);
      MioType0394 var5 = new MioType0394(recoveredText$3(), HUDModule.MioEnum0413.LENGTH);
      ModuleListModule var4 = this;
      this.m$$XtlBNnlHh59y46JijZcMJtpiQEGFWuwbMex3VuTGvTCiLeW4KiG1V3UTdioZQgXJTyzEqdbMboF6P1mkqmK2yg00A61CIUlWJ = var4.add(var5);
      this.m$$vvkDHZMEPMArEim4kUfAxr20B5IDrUu46EVLUF0ekLAFm9urH4dmIkSiX35hKaB13Laf5Uek0RSl2sTwV3tqDFbZ6OeQGkVUm = new ArrayList();
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         new MioType0983(this, this.m$$vvkDHZMEPMArEim4kUfAxr20B5IDrUu46EVLUF0ekLAFm9urH4dmIkSiX35hKaB13Laf5Uek0RSl2sTwV3tqDFbZ6OeQGkVUm)
      );
      this.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(-485518890)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1753.TOP_RIGHT);
   }

   @Override
   public void onEnable() {
      List var1 = this.m$$vvkDHZMEPMArEim4kUfAxr20B5IDrUu46EVLUF0ekLAFm9urH4dmIkSiX35hKaB13Laf5Uek0RSl2sTwV3tqDFbZ6OeQGkVUm;
      var1.clear();
      ModuleManager var2 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
      List var3 = (List)var2.getRegistry();
      Stream var10000 = var3.stream();
      Function<Module, MioType0331> lambdaLocal5 = var1x -> new MioType0331(this, var1x);
      Stream var4 = var10000;
      var10000 = var4.map(lambdaLocal5);
      List var6;
      Consumer<MioType0331> lambdaLocal8 = (var6 = this.m$$vvkDHZMEPMArEim4kUfAxr20B5IDrUu46EVLUF0ekLAFm9urH4dmIkSiX35hKaB13Laf5Uek0RSl2sTwV3tqDFbZ6OeQGkVUm)::add;
      Stream var7 = var10000;
      var7.forEach(lambdaLocal8);
   }

   @MioContract0703
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      MioType0042 var2 = this.m$$XtlBNnlHh59y46JijZcMJtpiQEGFWuwbMex3VuTGvTCiLeW4KiG1V3UTdioZQgXJTyzEqdbMboF6P1mkqmK2yg00A61CIUlWJ;
      if (var2.getValue() == HUDModule.MioEnum0413.ALPHABET) {
         List var10000 = this.m$$vvkDHZMEPMArEim4kUfAxr20B5IDrUu46EVLUF0ekLAFm9urH4dmIkSiX35hKaB13Laf5Uek0RSl2sTwV3tqDFbZ6OeQGkVUm;
         Function<MioType0331, String> lambdaLocal3 = var0 -> {
            int var2x = 662706236;
            MioType0331 var1x = var0;
            Module var10000x = var1x.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k(var2x);
            int var4x = 1233317891;
            Module var3x = var10000x;
            return var3x.getInfoString(var4x);
         };
         Comparator var5 = Comparator.comparing(lambdaLocal3);
         List var4 = var10000;
         var4.sort(var5);
      } else {
         List var9 = this.m$$vvkDHZMEPMArEim4kUfAxr20B5IDrUu46EVLUF0ekLAFm9urH4dmIkSiX35hKaB13Laf5Uek0RSl2sTwV3tqDFbZ6OeQGkVUm;
         ToDoubleFunction<MioType0331> lambdaLocal6 = var0 -> {
            MioType0674 var10000x = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
            int var2x = 662706236;
            MioType0331 var1x = var0;
            Module var10001 = var1x.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k(var2x);
            int var4x = 1233317891;
            Module var3x = var10001;
            return -var10000x.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var3x.getInfoString(var4x));
         };
         Comparator var8 = Comparator.comparingDouble(lambdaLocal6);
         List var7 = var9;
         var7.sort(var8);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ModuleList";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "arraylist";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "OnlyBound";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Sort";
   }
}
