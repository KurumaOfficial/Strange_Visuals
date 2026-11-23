package me.mioclient;

import java.util.Comparator;
import java.util.List;
import net.minecraft.client.gui.widget.TextFieldWidget;

public class MioType0058 extends MioType0051 implements MioContract1416 {
   public MioEnum1311 m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe;

   public MioType0058(MioEnum1311 var1) {
      super(MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var1.getName()));
      this.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe = var1;
      this.m$$a0XmntNBh582OT26xknx05gkhR81GqucbhKY0awCvc7dwgCgFIInejPmKQbRZAdqkIj7ie5P6i28CzBcZsKRH4aEJTLqiRiK0(-105384443);
   }

   @Override
   public void init() {
      this.m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(-2147146223);
      super.init();
   }

   @Override
   protected boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract0271 var1) {
      TextFieldWidget var2 = MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(-264121043)
         .m$$AxNqxM9U7hOhAKkMwsL7tzGQSrxthPKCvJTacNuKHEMypYDVYdbuGBD9rPeUt5gbebyPdAyBj9raYdhiq7Hm2WO3xLORYUYBf(1501015374);
      if (var2 == null) {
         return true;
      }

      if (var1 instanceof MioType0074 var3 && !var2.getText().isEmpty()) {
         for (String var7 : var3.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k(306892477)
            .getAliases(110115921)) {
            if (MioType1510.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var7,
               MioType1510.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(var2.getText(), -1215319162)
            )) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private void m$$a0XmntNBh582OT26xknx05gkhR81GqucbhKY0awCvc7dwgCgFIInejPmKQbRZAdqkIj7ie5P6i28CzBcZsKRH4aEJTLqiRiK0(int var1) {
      ((List)MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf.getRegistry())
         .stream()
         .filter(
            ((java.util.function.Predicate<me.mioclient.Module>) (var1x -> var1x.getCategory(-595181626) == this.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe))
         )
         .sorted(Comparator.comparing(MioType1695::getName))
         .forEach(((java.util.function.Consumer<me.mioclient.Module>) (var1x -> {
            MioType0074 var2 = new MioType0074(var1x, this, 0);
            this.m$$YybeJiXPZ67sE6CDj5juEocU09gpWzIZQoqbJJAVJ0Z3G00TnAYAE84ToynLbQxbnKFzhpJ2UggUH4r5rqcw5KCXuhqFB9Vmc.add(var2);
         })));
   }
}
