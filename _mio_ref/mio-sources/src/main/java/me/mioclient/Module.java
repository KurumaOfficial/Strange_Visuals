package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.util.Formatting;

public class Module extends MioType1695 implements MioContract0457, MioContract1416, MioContract1450, MioContract1502 {
   private final String m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1;
   private final MioEnum1311 m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe;
   private final List m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J;
   private final String[] m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc;
   private Keybind m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj;
   private boolean m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb;
   private boolean m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl;
   private boolean m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8;
   private boolean m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL;
   private static int protectionSeed = 1313441196;
   private static final String[] c;
   private static final String[] d;
   private static final long[] k;
   private static final Integer[] l;
   private static final long[] s;
   private static final Long[] t;
   private static final Object[] I;
   private static final String[] J;

   public Module(String var1, String var2, MioEnum1311 var3, String... var4) {
      super(var1);
      Module var6 = this;
      this.m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1 = new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6.getName())
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$0());
      this.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J = new ArrayList();
      this.m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj = Keybind.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt;
      this.m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl = true;
      this.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe = var3;
      int var9 = -1417730453;
      String var8 = var2;
      Module var7 = this;
      var7.setDescription(var8, var9);
      Supplier<String[]> lambdaLocal11 = () -> new String[0];
      String[] var10 = var4;
      String[] var5 = Objects.requireNonNullElseGet(var10, lambdaLocal11);
      int var13 = var5.length + 1;
      String[] var12 = var5;
      this.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc = Arrays.copyOf(var12, var13);
      this.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc[var5.length] = var1;
   }

   public Module(String var1, MioEnum1311 var2, String... var3) {
      this(var1, "", var2, var3);
   }

   public MioEnum1311 getCategory(int var1) {
      return this.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe;
   }

   public Keybind getKeybind() {
      return this.m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj;
   }

   public String getInfoString(int var1) {
      int var4 = (591992205 ^ var1 >>> 4) - -958797492 ^ protectionSeed & var1;
      Module var3 = this;
      MioType0667 var2 = MioClient.m$$1vXOB7U1XUJyItMYrFeUseQ2EuWtqWdySegbAkf3DYPVLNWyMsAOABMWQUZD98PcqzIzvAjmFGnTd8B0dAJ3zDTbKInaRMcSj;
      String var10000 = var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var4);
      Module var5 = this;
      String var10;
      if (var5.getInfo() != null) {
         Formatting var6 = Formatting.GRAY;
         var10 = String.valueOf(var6);
         Formatting var7 = Formatting.WHITE;
         String var10002 = String.valueOf(var7);
         Module var8 = this;
         String var10003 = var8.getInfo();
         Formatting var9 = Formatting.GRAY;
         var10 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var9))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10003)
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10002)
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1());
      } else {
         var10 = "";
      }

      return new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$2());
   }

   public void setKeybind(Keybind var1, int var2) {
      this.m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj = var1;
   }

   public void modifyKeybind(Function var1, int var2) {
      Keybind var4 = this.m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj;
      Function var3 = var1;
      this.m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj = (Keybind)var3.apply(var4);
   }

   @Override
   public String getDescription() {
      MioType1088 var10000 = MioClient.m$$j35BCGx0n9z1zfwMPxtSIXyBKGMzWVqehts7hnixhakgOWNgxkcDo5dzGLI4P1fk7XHULOXTmO5dsw1d2soKKQSWzvGqGjEYq;
      String var10001 = this.m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1;
      String var3 = super.getDescription();
      String var2 = var10001;
      MioType1088 var1 = var10000;
      return var1.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var2, var3);
   }

   public java.util.Collection getRegistry() {
      return this.getRegistry(2029360860);
   }

   public boolean register(Object value) {
      return this.register((MioType0042)value, -353059421);
   }

   public boolean unregister(Object value) {
      return this.unregister((MioType0042)value, -450665252);
   }

   public List getRegistry(int var1) {
      return this.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J;
   }

   public boolean register(MioType0042 var1, int var2) {
      MioType0042 var4 = var1;
      List var3 = this.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J;
      return var3.add(var4);
   }

   public boolean unregister(MioType0042 var1, int var2) {
      MioType0042 var4 = var1;
      List var3 = this.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J;
      return var3.remove(var4);
   }

   public MioType0042 add(MioType0042 var1) {
      int var4 = -353059421;
      MioType0042 var3 = var1;
      Module var2 = this;
      var2.register(var3, var4);
      return var1;
   }

   public MioType0042 add(MioType0042 var1, MioType0042 var2) {
      MioType0042 var5 = var2;
      List var4 = this.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J;
      int var3 = var4.indexOf(var5) + 1;
      MioType0042 var8 = var1;
      int var7 = var3;
      List var6 = this.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J;
      var6.add(var7, var8);
      return var1;
   }

   @Override
   public boolean isToggled() {
      return this.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb;
   }

   @Override
   public void enable() {
      Module var1 = this;
      if (!var1.isToggled()) {
         this.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb = true;
         Module var3 = this;
         MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
         var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
         MioType0280 var10000 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
         MioType0116 var5 = new MioType0116(this);
         MioType0280 var4 = var10000;
         var4.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5);
         Module var6 = this;
         var6.onToggle();
         Module var7 = this;
         var7.onEnable();
      }
   }

   @Override
   public void disable() {
      Module var1 = this;
      if (var1.isToggled()) {
         Module var3 = this;
         MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
         var2.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var3);
         this.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb = false;
         MioType0280 var10000 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
         MioType0116 var5 = new MioType0116(this);
         MioType0280 var4 = var10000;
         var4.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5);
         Module var6 = this;
         var6.onToggle();
         Module var7 = this;
         var7.onDisable();
      }
   }

   public void onEnable() {
   }

   public void onDisable() {
   }

   public void onToggle() {
   }

   public String getInfo() {
      return null;
   }

   public boolean isDrawn() {
      return this.m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl;
   }

   public void setDrawn(boolean var1, int var2) {
      this.m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl = var1;
   }

   public String[] getAliases(int var1) {
      return this.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc;
   }

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      if (!this.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL) {
         String var10001 = recoveredText$3();
         boolean var5 = this.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb;
         Boolean var8 = var5;
         String var7 = var10001;
         JsonObject var6 = var1;
         var6.addProperty(var7, var8);
      }

      String var48 = recoveredText$4();
      int var10 = -1423410056;
      Keybind var9 = this.m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj;
      int var11 = var9.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var10);
      Integer var14 = var11;
      String var13 = var48;
      JsonObject var12 = var1;
      var12.addProperty(var13, var14);
      var48 = recoveredText$5();
      int var16 = -789644938;
      Keybind var15 = this.m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj;
      Keybind.MioEnum1293 var17 = var15.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var16);
      String var20 = var17.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6();
      String var19 = var48;
      JsonObject var18 = var1;
      var18.addProperty(var19, var20);
      var48 = recoveredText$6();
      int var22 = -235941614;
      Keybind var21 = this.m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj;
      boolean var23 = var21.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var22);
      Boolean var26 = var23;
      String var25 = var48;
      JsonObject var24 = var1;
      var24.addProperty(var25, var26);
      var48 = recoveredText$7();
      boolean var27 = this.m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl;
      Boolean var30 = var27;
      String var29 = var48;
      JsonObject var28 = var1;
      var28.addProperty(var29, var30);
      JsonObject var2 = new JsonObject();
      int var32 = 2029360860;
      Module var31 = this;
      List var33 = var31.getRegistry(var32);
      Iterator var3 = var33.iterator();

      while (true) {
         Iterator var34 = var3;
         if (!var34.hasNext()) {
            var48 = recoveredText$8();
            JsonObject var47 = var2;
            String var46 = var48;
            JsonObject var45 = var1;
            var45.add(var46, var47);
            return var1;
         }

         Iterator var35 = var3;
         MioType0042 var4 = (MioType0042)var35.next();
         int var37 = -751463738;
         MioType0042 var36 = var4;
         if (!var36.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var37)) {
            int var39 = -214931411;
            MioType0042 var38 = var4;
            if (!var38.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var39)) {
               MioType0042 var40 = var4;
               var48 = var40.getConfigName();
               MioType0042 var41 = var4;
               JsonElement var44 = var41.toJson();
               String var43 = var48;
               JsonObject var42 = var2;
               var42.add(var43, var44);
            }
         }
      }
   }

   @Override
   public void fromJson(JsonElement var1) {
      if (var1 instanceof JsonObject var2) {
         String var8 = recoveredText$8();
         JsonObject var7 = var2;
         if (var7.has(var8)) {
            String var10 = recoveredText$8();
            JsonObject var9 = var2;
            if (var9.get(var10) instanceof JsonObject var3) {
               int var12 = 2029360860;
               Module var11 = this;
               List var13 = var11.getRegistry(var12);
               Iterator var52 = var13.iterator();

               while (true) {
                  Iterator var14 = var52;
                  if (!var14.hasNext()) {
                     break;
                  }

                  Iterator var15 = var52;
                  MioType0042 var5 = (MioType0042)var15.next();
                  int var17 = -214931411;
                  MioType0042 var16 = var5;
                  if (!var16.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var17)) {
                     MioType0042 var18 = var5;
                     String var20 = var18.getConfigName();
                     JsonObject var19 = var3;
                     if (var19.has(var20)) {
                        try {
                           MioType0042 var21 = var5;
                           String var23 = var21.getConfigName();
                           JsonObject var22 = var3;
                           JsonElement var25 = var22.get(var23);
                           MioType0042 var24 = var5;
                           var24.fromJson(var25);
                        } catch (Exception var51) {
                        }
                     }
                  }
               }
            }
         }

         String var27 = recoveredText$7();
         JsonObject var26 = var2;
         if (var26.has(var27)) {
            String var29 = recoveredText$7();
            JsonObject var28 = var2;
            JsonElement var30 = var28.get(var29);
            boolean var10001 = var30.getAsBoolean();
            int var33 = 11325847;
            boolean var32 = var10001;
            Module var31 = this;
            var31.setDrawn(var32, var33);
         }

         String var35 = recoveredText$4();
         JsonObject var34 = var2;
         if (var34.has(var35)) {
            Function<Keybind, Keybind> var53 = var1x -> {
               String var3x = recoveredText$4();
               JsonObject var2x = var2;
               JsonElement var4 = var2x.get(var3x);
               int var6 = var4.getAsInt();
               Keybind var5x = var1x;
               Keybind var10000 = var5x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6);
               String var8x = recoveredText$5();
               JsonObject var7x = var2;
               Keybind.MioEnum1293 var10001x;
               if (var7x.has(var8x)) {
                  String var10x = recoveredText$5();
                  JsonObject var9x = var2;
                  JsonElement var11x = var9x.get(var10x);
                  String var12x = var11x.getAsString();
                  var10001x = Keybind.MioEnum1293.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var12x);
               } else {
                  var10001x = Keybind.MioEnum1293.TOGGLE;
               }

               Keybind.MioEnum1293 var14x = var10001x;
               Keybind var13x = var10000;
               return var13x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14x);
            };
            int var38 = -1386210521;
            Function<Keybind, Keybind> lambdaLocal37 = var53;
            Module var36 = this;
            var36.modifyKeybind(lambdaLocal37, var38);
         }

         String var40 = recoveredText$6();
         JsonObject var39 = var2;
         if (var39.has(var40)) {
            Function<Keybind, Keybind> var54 = var1x -> {
               String var3x = recoveredText$6();
               JsonObject var2x = var2;
               JsonElement var4 = var2x.get(var3x);
               boolean var10001x = var4.getAsBoolean();
               int var7x = -60701936;
               boolean var6 = var10001x;
               Keybind var5x = var1x;
               return var5x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6, var7x);
            };
            int var43 = -1386210521;
            Function<Keybind, Keybind> lambdaLocal42 = var54;
            Module var41 = this;
            var41.modifyKeybind(lambdaLocal42, var43);
         }

         String var45 = recoveredText$3();
         JsonObject var44 = var2;
         if (var44.has(var45) && !this.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL) {
            String var47 = recoveredText$3();
            JsonObject var46 = var2;
            JsonElement var48 = var46.get(var47);
            boolean var50 = var48.getAsBoolean();
            Module var49 = this;
            var49.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var50);
         }
      }
   }

   @Override
   public String getConfigName() {
      Module var1 = this;
      return var1.getName();
   }

   public boolean isWip(int var1) {
      return this.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8;
   }

   protected void setWip(boolean var1, int var2) {
      this.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8 = var1;
   }

   protected void ignoreState(int var1) {
      this.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL = true;
   }

   private static Exception b(Exception var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\b\u00b6\u0088\u009d2",
         "\u00a6\u00a9\u00a8\u00bb=",
         "\u00fe?j\u0016\u00f3",
         "Y^\u00a2\u0080w",
         "\u0080b\u00a5\u00bd\n",
         "\u00fe\u00d8",
         "l\u00f6\u00f2",
         "\u00be,\u00be8D\u0093\u00ab\u00a2",
         "G\u00ec\u0081 \u00a3\u0090W\u00c2",
         "W\u0019\u0095",
         "S\u008f\u0010\u00d43\u00ba\u001a",
         "Z\u00ed\u00e3|]\u00c4.",
         "\u009fg[-J\u00ee\u00cc",
         "\u00d2E&&\u00ec",
         "\u00b1\u00a6\u00ad~\u00da\u00a9\u0017\u0005\u00f55\u0094W\u001f\u009ag\u00f7\u001bz\u00dd\u00dd\\\u00a7"
      };
      c = var0;
      String[] var1 = new String[15];
      d = var1;
      long[] var2 = new long[]{
         7111385293783746725L,
         -8757182382832768L,
         -5837156017807315124L,
         -3051717525590588730L,
         2193988203967571548L,
         8329749082342971028L,
         3762426269158786605L,
         -385872983694219590L,
         2557115777211772139L,
         4726981190500452418L,
         -6569754535522883749L,
         7310743525149796446L,
         491810078092624705L,
         -6744165509847912345L,
         1321466311406912498L,
         2584676324512509753L,
         5121142685791319113L,
         6190910799094833956L,
         8951777318124559831L,
         5753999193245678076L,
         -6922257512793479968L,
         2337007950085839724L,
         1201066448121610710L,
         782069265547602094L,
         6312196613181422198L,
         1781050637712815965L,
         -7691950385016100202L,
         4151574427694497906L,
         -4637851086093727989L,
         -4061598259803285665L,
         -1011298176898489102L,
         -8443383704550652125L,
         4752089723762851172L,
         6681586371799977541L,
         -8723844788746480074L,
         947626990802322909L,
         4959413845911235514L,
         -2485078234973453350L,
         6770977466344883626L,
         5557462321906572309L,
         -515018660226064686L,
         337910481436142178L,
         1643906637371100534L
      };
      k = var2;
      Integer[] var3 = new Integer[43];
      l = var3;
      long[] var4 = new long[]{
         2366469752911428943L,
         9006098299546707192L,
         -2496556315954970948L,
         -5957359806384521480L,
         3628360846522140730L,
         3281197806274555696L,
         1705617699695019012L,
         3983299891303649026L,
         1711027225702343932L,
         3857928846440433663L,
         6215122166128094304L
      };
      s = var4;
      Long[] var5 = new Long[11];
      t = var5;
      Object[] var6 = new Object[]{
         "\u0012Zt]R \u001eRu\u0016\u001b(\u0002Zw]\u007f<\u001e[V\u0011_*\u0012A",
         "\u0002zkQ_O\tuz\u001e\"W\u001arsW",
         "W0<lAn[8='\bfG0?llr[1\u0014.ClQ1%",
         "DfG\r\u0000\u0007Jo\u0000\u0005\u0007\u001c\u0007nMD\u0003\u001ckw%\u0013\u0007\u0006\u0018j\u000f:[\u000eYi9V'XMU\b\u001a\u001b9}6\u001eT\u00042Oe!1/\u0005zU\u0005\u000b\u0010#E;:\t-/\u001bw99?\u0010zD\u001aR\u0010\u0011`z>\u0012*\u0003Q{\u001cT\u0010-}o($#\u0006xj\u00022\u0018>fmX7 -dJ\u0019\n\u000b",
         boolean.class,
         int.class,
         "f?':P\u0011h6`2W\n%7-sS\nI.E$W\u0010:3o\r\u000b\u0018{0YawNo\fh-K/_o~cT$m<A\u0006\u007f\u0013X\fe<@5gbZ>}99.Y\u000eo\u0006X\u001dze@\u0007B#^%z\u0015s\"|c@;_6H\u0013s\u0010Z3b\u0005H(D48\u0000p;F\u0013y=[Zf~-\u0003q'h\u0000<9m\u0010b2b6Q\u0017~\u001cP\u0006T:y\u000eoc\\\u000b9\u001eJ\u0006M:e*h'N?H=D&\n\u0017\u007f/SgLO|9Snn\u0013F\u0019P\u001d\t-\u007fm|>n\u001cn\u0015Z.h&Z\bd\u0019Z\u0015Q)D8h\nX<\u007f$\u000eIE\u0018`\u001a",
         "\u0002\u000b\u001f\u000f!d\f\u0002X\u0007&\u007fA\u0003\u0015F\t[\\_s$ i=V\u007f'xh\u00019H\n&8\u001aWE.\u001fh#\u0002S0,gZ\u0006zT2E\u0001\u0002U\u001a|_,\u0001S\u0010}=$\u0001I\u0006&`'#\u007f0&~W[@\u0005\u0002>\f%\u00062};\u001e=\u0006(\u000b{W/^#\u001ax7\u001a\\!-?X\u0002\t4\u0010",
         "\"\u0007X\u0006Q.,\u000e\u001f\u000eV5a\u000fRO\b\u0016\u00018\u00021\u000b \n\bO\u001c\u000bx}P\u001e\u0000t;%\u0012\"%n.|'>,p1=\u0005\u0005%K(6/:\bQ\f\u0015\u0012\u001d\u001eb/w\nF\u0018\f)\u000b\u000eD:Y\u0014;60_y*\u0000\u0001\u0012\u001b~s\u00151..`\u0011\u0006:O-q\n\u0000Z@\fI9\"\r\u0011\"\\",
         "\u0010R\u0018\u007fQ,\u001b]\t00\"\u0010V\rj",
         "b0\u001dy$\"l9Zq#9!8\u00170\u0003\nN\u0010rN&\u0018W\u0002GA\u001az]\u001e_Wu&W\"A#\n\u0003]7d!5\u0014C\u001fUF?\u007f~0t^\u0017%b$a^4\u0006J:Zy\u0017([\u0004EpzxA:\u0005z\u0006~g9@f\b\f6et_<%U\u001bRv\u0015\u0006u\u0013\u0002\"\n=n\u0002\\P\u001e",
         "\u0011U\u0002\u001a\u001aj\u001f\\E\u0012\u001dqR]\bS\u000b0-x\u0018;@m\u0012UUN\u0002`-Wx\u0005\u0019R3IH==N\u000b{o'9L\u001beUO#L2xh\u0007\u00194%|\u001c%DT\u0005bE\u00036_\u001d\u0002u\u0006>VEzxDKiLYA\u0003Gs\u000e]\u001eE7i3Rx\u000eJk=dyF\u0019v\u0019\u0004h0\u0000",
         void.class,
         "\u0013ti9*Z\r|svKM\u0013p|,w",
         "U\u0003!w~<K\u000b;86<Q\u0001#\u007f?'\u00111\"f %V\u0007%",
         "e av\u0006\u0012{({9i\u0015} nd",
         "oVk'pu\u001av`(a:{xk#e`\u000f",
         "\u000f0\f#3}z\u0010\u0007,\"2\u001b\u001e\f'&ho",
         "q\u007fJ\u000f&x\u007fv\r\u0007!c2w@FvmR/R2\u0007fWh\u0015\t\u0007$~JU/\u0017b]{*'z\\j`,\u0016\u000ep.J3\u001ay/)`&\u0011\r`Xy>\u0018\u0000Yrm>7\u001b|nQ\u0005U,Gin\u0003-\u0000d}R.[*C.R.\u0007\u001eMO(\u0016\u0017x!U^P;\fNOM=\u0013\b",
         "\u00171kM#J\u00198,E$QT9a\u0004\u000ff\r\u0011 L\u0001\u001359\u0000\u0013&b\u00150\u0014F\u0004\u001dL\u0013!K3t\bc2T\u007fK\u0018'-v\u0003`42#g\bj8c0J\bj\"\u0010\"J+v\t5\u0011g\u000br?#,\u0018\u0007l+6.a\u0000\u0012H3-v||\u000e\u0004\u000fL-CN\u0001rm\u0006@.m\u0000m\u000b",
         long.class,
         "\u0019\u001caRj\u001c\u0007\u0014{\u001d\b\u0000\u0000\t",
         "\u0012dB\u00063{\u0019kSISb\u0015gQ\u0015",
         "qF#\u001e#]zI2QD_oB2\u001a\u007f",
         "(\u001d!I#Q#\u00120\u0006OR-\u00102Ic",
         "p-\u0018^}Wn%\u0002\u0011\u001aV\u007f>\u000fK<P",
         "69b~mU80%vjNu1h7tb0j\u0004X<n\u000b>={\\l)\u0005\u001cAiR\b\u00186wb\ri\u001f\u0002r0n4\u0004;{f~(\u000f\u001cZCJ,\u0006$FIr)\f\u0001reu4+;Rl|\".\u007f_W\u007f\n\u001b5 C}\u0012\b/viH(d\u0006%Kio\u0012)Ki`b?\u001etU",
         "$\u0000(\n1B*\to\u00026Yg\b\"C;[\u000b\"7%3k|\u0012J.\u0014C~40*2\u001a((W\u0002\u0011Y\u001d\u000eD ,~\u0006\u0012`2a\u007f\f-K\u0015\u001dy>(O\u0002\u001fx1UO\b\u0000O$\u00006()w\u0002\u000bK\f\u001e\u001c\u001e\u0007P\u00157z#(OW ^\u001eQi\r\u0011l|+l\u001e\u0011F\r\"J5a",
         "\u0012-\nyFg\f%\u00106\u000eg\u0016/\bq\u0007|V\n\tv\u000bf\u0011#\u0012",
         "Wv@\u000bk\\Y\u007f\u0007\u0003lG\u0014~JBpe@\u007f_\u001eVvMtZ\b1Qt%^\u0013ZjLbZ\tC\u0003\t+\u001e,EBve*V5dMR+\nszxYW\u0014uVSK\u0016\bIYSbV7V\u0000W`Y\u0003H_w'\t1i\\PA\n\u0001tW\u000bx?#Ra\f!*V[\nM\\\u00070v",
         "\"wquT3/~tq6\"s{S%Y,e{s96vev{,J.p80H[< hs3D2/k\t",
         "`\u001f8zkg\u007f\u00117y\u0011f`\u000bak|\u001c3\u0007mslmk\u0011c+\u0011'1\u001ctp/qo\u00136\u0015",
         ")j\u0007\u0015:w))\u0000WE!$c\u0015m{.\"u\u0014\u001c#8,-i",
         "d/=\u0007/<lbk\u0003K4\u007fue80=c\u0012:@t`urpJ(j\u0005\"d\u001d)?5m}\u0003'Z",
         "I]2\u0014\"J\u001e\u0006:N\u001aH_\u0011\tnKF!\u00003r|L\u0013^<N{P=l\fKVW/SiCg\u0017?v\fRVK\u000bT-QSf\u001cx,\u0015{Q\u000eomS#R\u0018odq\u007fh8l\u0017\u0016AQL@4qp@4f$wJt)X\u0013Ey\u007f\bx2wfv\u001dC.\u0011%k9\\\u0010.&GCT>\u001efJ\u0001RU\u0014zJI\u00052C!B\u0013=",
         "9\u0010\u001bmehh@\u001b6\n*dQ8dq:sL\fuk6o-M8; iJ\u0018yi.\t\u0016\u000fxx5uN\u001a63Q9I\u0013koavP\re\n",
         "TcJ/-T\u00038Bu\u0015VB/C(UM\u001f_\u0010jW]\u000e:\\tIz\u0017jTS%N+OFmLp oa(J\r,~Fh.\u007f><\u0013l+h\u0015^OSSQ2@gtTkUcH[/r4XT)-xVCvzJR\"_IkX\r.irnwP\u0016}OWKX_aL\u0015.H\u001fqIiv]Q:-.)A\u001cf\u0013xwN^\u0003",
         "{(\u001e \u000fS.iL.oJ+}R<(ZB'F:\tI3\u007fP4Q4{(\u001e \u000fS.iL.o",
         "O*\u0014A\u0000cP$\u001bBzqN7*\u0010\u0013sD&[H\u0005}\u001c[\u0011\u0012\bjGeGL\u0007(\"",
         "Kp2Mw\u007f\u00072wP\u001e*Z\"\u0007uN/(`uEs\u00022\\\u001a\u0015D%2B\u000epl!\u0004Q\u0007h[\b\u000f@\u0002k&\u007f\u0006S\"pL7FWx\u0012a5(H+qX>IR\u0011ao\u0011\bGxi}\"9b\u0005we\u0017\u0016u\rSt\u001f\u0012E\u0001V]3\t0tiS\u0005<C)Kd\"(\u007f+/%4\u0007|,S}!I7H\u0014\"=\u0004kvB|2F\u000e",
         "|KCd-yyF\u0006|QET\u0002)O0|\u007f\u0019EDl.n:'ZnNI\u001d\u001ce4/-:\u001fl /I:B~\u0018La$(#.NY7\u0011u,sRD\u0012\"\u001fz^\u001d7d\u001dmI\u0015%B\tlO*IT\u0015rPE\u001ad#y,9\u001fC\u0001Q~C)E\u0011|Z=\b'\u0011gp68\u001e<z`K\u001ce=w~\nx%*fb\u001e\u0004}?()z",
         "C\u001aJ2\u0004[Z\u0010I%uVY\u0002_*u\u0001H\u0011]&\u0004Y^\u001f\u0005[KVJ\u001cF*\u0013@DD;",
         "WKC+@[ZBF/\"B\rwZmKO\u000fV;&FB\t^\u000bi_\\\u0007;",
         "Lo5N[\u0002Gl\u007f\u0017)\u001d\u000b&\u0016Pw\u0007ik~\u0015Q\u0011kG\u0003\u0010c(eq\bFj\tWj4\u0014S\bNp\u007fj\u0015(Xh=aF\u0004yN-Re\u0000\u001aW\u0015\u0015B&Vt+X`\u001f\u0016G\u0016gWDhq\u0003xJ\u0000[q~QI${s3OS\u0006ii*Pg([m\u007f\u0015T2Ae\t*\u0017\u0011Ll2[O\u0007B4O\u001aM\u001fEo\u007fUT\u0001K\n",
         "7lH2bu(bG1\u0018o&p\f4di \u001d\u0016$vv%-\u0016gq4Z",
         "\u0000g'r\n\u0006@jetaS\u0010!RP\u0001tSo]t[Vm=N!\u0002dXJu`]P\u00061|\\-qfR[F\u001dz\f@+'\u0002\u000f\fjX[\u0006u@5Jp\u001eYC5M\u007f&LxF*a+W\u0002h{'\u001frdsqy\u001bmp0zB\rs\riEB!jfVS@&rzfS\u001bX\u0007\r|w|\rF_r\u0017'\u000b\u0006Uf'g\u0006DS\r",
         "U\u0001EjJ6VVDZ[kT3^=JjB\u0017UZ\u000b6\t\u001aD=^w[\u0014$c\u00036I\u000bC6BdGk\u0014>Ue][['Kk8",
         "Y7\\W\u0014S^{\u0015BsP\u0017&@u?M\u00054J@\u0002lgfin\u0015EuZTS\nq\u0000{~R2lbcmW\u0017\n~ibYOx\u0004V\u0013\t\u001cicW\u0014{/|}ocI\u0012\bXV\u0015~8D\u0005Na]2sYz\u0011\b\u0011x~qT[-irD\u0012\t4G\u00032S\u000f:swmr0J\u0004\n{NW\u001fEXu.\tB\u0004JjI\\\u0003VD\n\u0017\u0001BD[mB@\u0010J;",
         " (\u0017\u0019\u0014Gj\"K\u0013dHwnaX.@}vEJ\u0002'!.ZQ\u0001\u0019wpU\u0013d",
         "6\u0012TT\u007fXg\u0011\nJ\u001fZ8\u000fDtq14HQ\b`\f!\fZ\u000f\u001f\n$\u0006GWcR1H\f3t\u000e;LJ\u000eaJ0K5",
         "@5\u0015\u0003}=Cb\u00143eeV_M\u00024}M8\u0018Cfs-dHAwi\u00132\u0016N5\f",
         "\u000e+`i^M\r|aYO\u0010\u000f\u0019{>^\u0011\u0019=pY\u001fMR0a>J\f\u0000>\u00017_\u001c\u0001\u007f80YA\u001aA1=A\u001e\u0006q~$_\u0010c",
         "5]\"\u0014G\u0010b\u0006*N\u007f\u0012#\u0011?_\u0018\u000bCe\u0000\\=/u`\u0003pEJVg:G!\u0006VQ:o \u0018eQ\u0019l\u0001Kcw$g5't]~\u007f\u0007\u001c`s*J\u0003\tM] WB\rIAx\u0015\u0002Mse\u007fq\u0007:wF\u007fa;\feA C\u0011=KT\u0018\u0014:&2\u0002(U\u0012\u0019~p\u0017.D\f~O!R\u001c\u00190\u0004E\u0014\u001f\u00105\u0005\"CD\u0018o=",
         ",j86\u001e]3a;f{_%5*b<OLjk}\tDr<5rK!,j86\u001e]3a;f{",
         ")\u0001\\/V.|\u0004\\{f-uB\u001dv\u001c:^\\\u0006Q\u001b3|v\u0004l\u000b\u0018uG`)\u000f<~F\u0011q\u00192&;Qe\r>{A\u001by\t/\u0018\u0005\t|\u0000*i]\u001frXW",
         "\u0004#- \u0019v\u000f gykiCj(-:f)\u0000(!Z64$*#07(\n/\u0002*c\u0002|o\u000f(u\u0000&)>\u001b|  \b8\u0012BU?k\u0001/^R)\u0007\u0015\u0012a)w>8SQ$:=\u0004Qr\u0012(.u\u0017O\u000f>(\"01/\u00170\u001f\fq_}++\u000e5\n<.!\u0016TR\"\u0015DUe\u0004 *5\rs\nxWz\u0002g\t;&\"\u0014iQF",
         ";7'kO\u00176>\"o-\u0012j;\u0013,D\u0016aGdj_\u001bby24PY\u0007|$'_\r{$1i\u0014i7#84HYx:&:-",
         "G\u0015\\\u001eS\u0006\r\u001f\u0000\u0014#\t\u0010S*_b\u0000\u0001/X_R\u0014\u0019S\u0000J\u001c_}",
         "}\u00037]`g.D8\t\u001adn\u0014,$a:\u001fe$*Ss\tG8\u0006*D#G\u00194`J=f9\u0000~fsu\u0007=`D%\u0006t[[d\u001f_'#!Z\u001ae8\u0000%P&E%\u0016Uy\u007f\b\u0001^eH>C?$QN~c=\u001bTy,R \u0006TC\u0006{\t8xOsD\u001dTys\u0013bud&q:\u0005'\u001a+x?\u0001E_ap0\\9\u0007t>{8|U+p\"_)\u0014y~B",
         "%v\u0002J#>%5\u0005\b\\n,t*_,rE4P@.k{b\u000eOl\u000e",
         "-%l>[O#$|o<\u000e+*}<{\u001eBu{ N\u0014>-nn\u0005p-%l>[O#$|o<",
         "v\u0010\\\u000b\u0001%{\u0019Y\u000fc&,\u001aIY\u0002 6\r^6^%0\u0002M\u0006\u0012gu\u001f$\r\u0018*8\u0004XU\rds`\u001f\n\u0011)/^IT\u001ekJ",
         "^iQD\t9Ag^Gs#Ut\u0002[4,3&\u0006@\u0015?B~\u0010NMB\bc\u001eY\u0017>PvP\u0012s",
         "Dz6\"nFIs3&\f_\u001eV)pc\\\u0015\n~{kZ\u001d:1buTx",
         "_\rxE^ R\u0004}A<?\u0018!g\u0017S:\u000e\u0011\u0000C\u0000,\u0011\u0018>\u0015^#S}",
         "\"^\u00192-gbS[4F22\u0018I?\u0001&xXE\u000b\u0014\u0014#i{<}j\\\rX #('N\u0019+\u0018\u0018.QD\u0005{\u0012`\u000ew\u0001\u0004\u001dLxi\u001c~\u0013Ojbg(m`\r\u00192\u001f9s\u000b\u00121\u00141w\fd`\t\u0010yLV\u0017\u007f\u0005GLt\"-\u001aS\tg675~PU*\u0006,[s\u0017[\u007ff/EI<*'}K)",
         "/<\u000f\u007fr)\"5\n{\u0010-~#\u00169l:iLJ<j5z|\u0006~/(\u0013w\f3b3o/\u0019})W(p\u00050ui~.\nr\u0010",
         "4A1\u001a~wx\u0003t\u0007\u0017\"%\u0013\u0011?*~i\u00074\"N,W~\u0000)}\u001dve)\u001fw\byt \u0017,\u001bkD$\u0018T{H@s=.\u000eR\u000e\u0015&&\fM\u0003\n?}&L\u000472^\u0007[R(\u0004Vx8\u0005\u0001\u0003~\u001cvs\u0015\u001f.-k\u0007\u001a9N\u0007Rm\u00058[9hT\u0015=J\u0019`~\u000fx,<xM/\u0004t)6\u0006KC+5{Zu\u0015u:9?",
         "\u001atoQu=V6*L\u001cbJv^TzcFeSZy`'3$\u0002mm@fePc\r",
         ">p'\u001511='&% l?\u001a\u007f\u0014xq3}*U*\u007fS |\u001asp3jvFy\u0000c~!G,0,g?II",
         "&V\u0017Ck~-U]\u001a\u0019aa\u001fVKfa<a)}v|\u000fB7\u0019E_\nP\\\u0016X;w}#vu^t}\u000by[k\u001fJ'\u0019k[\u000bN#XTX5\u007f\u0000GTJ.Q\\\\ {1YR_g[0|UIEF\tB=bfI<\t\u0012{ct+a\u0007F!T\u001cS2VX9\u0000|P''m&U\u0010V\u007f{(\rm\u0017}c/V]Xd}!3",
         "\u0019\\m\u0006l\u0001\u0014Uh\u0002\u000e\u0018CasRd\u001bH,%_i\u001d@\u001cjFw\u0013%",
         "`\u0005G0MpcRF\u0000Z,qo\u001f1\u00040m\bJpV>\rU\u001c?\u000f1m\u001f\u0016c\u0005A",
         "\n\u001fYA\u00054]DQ\u001b=6\u001cSn\u000be:}1~:\u00027^\u001bd\u0000\u007f>\\\u0006\u000f\u0005x\u0015v#N\u001d\u007f=u\u001c]:XnU<XB\u0002lt9rDgb\u007fN{\"g\u0015mBN\u0016djs\"A\u0014qoj\u0003|$q\"P'@;\u00049j \u00070~({\u0019\u0000\u0004T#P\u001cU\tZ\u001av\u001dD{\u0006(A\rZ\u0007^=\u000fF>@F\"B\u001bB\u0018Sl\t\u007f",
         "@xqKNi_v~H4{AeO\u001fOc_m3GZ-\u0014\tqM_tPx)[Q,-9+CVw\u001dv2]X\u0012",
         "ij;\u0014!D#`g\u001eQK>,MU\nX)1bAQ\u001dbauN6H#3{.",
         "lO;7\u0019\u0003d\u0002m3}\u0019j0}-\u001be7H9p\r\u0005}Bez}",
         "^\u001b\u0003K 0\t@\u000b\u0011\u00182HW/8B5\n\u0003\b.y;\u001a?\u001e,]\u0018\u0003>\u0018\u0018v:Z\u0014.N)4\b\u0016\u0016.s.]\u000bZ\u0001r>\u001f@\t\u0001G5')\t/i\u0013_ ^\tT\u0015\n\u0015\u001cNH\u0015\"C$:In <\u000b,Y\u0010^7\u001d#d7]\u001d\u0000\u0013E\u0010\u0003\u0010X7Q;\u0002\u0018Yq#,\u0015\t\u0000\r{9[BdMrg\r\u0010T\r\u007f%\u000b{",
         "w.\u0015T[\u001a}u\u000fR#A8>\u000b\u001aDXXJ4\u0019a|nO75\u0019\u0019MH\u000e\u0002}UM~\u000e*|K~~-)]\u0018xX\u0010\"itorJ:[O{\\\u001e\u000f_ZVr\u0014\u0012\u001e^RnLP^\u001ehJK4[iliK$g_~n\u0014\u0006MnP{,Qfu)-\u001c\u0010NJe_#k\u0018\u0018f`\u0014UNFi\"q[GCvwA\u0014^]x\u0012",
         "W\u000baN|9\u0006[a\u0015\u0013o\nJHCvmg\u000f?\u001bb`\u0000Z~Il\u0000",
         "`6WqYmm?Ru;|1:n*Ut\\\u007f\u001e}Js;*_/D\u0013",
         "\"St\u000fgi/Zq\u000b\u0005ryOm\\tTsRfSc{\u001eAlClfzXf@{\u0017%X}@ak}M3\u000b\u0005'zDnW5hcZ`2",
         "\u001b51'R\u0003Ln9}j\u0001\ry& 3$\u001d\u0011m}\f\tPd/p3\u000b}/4B-\u0015M\u0017\u0010^\u0015'j\r\u0014\\\u00059Pe\u000e\\,$m-4$; \u0019\u000fiD\u001b>@)\u001bO\u0003^p,\u0013F[&}nfyR\u0005D)jc\u0010\u0001\u001bo\u001ay-\u000e}$g{#8|l4f\u0007Xm\u001a-\u001dQXS'3#\u0007\u0006\\eV&\u0011\u0015S1*~\u0004[\u0018Ul}\r^\u00192;&\u0005\u0004!",
         "R\r\u000fS\u00127QZ\u000ec\u0003jS?\u0014\u0004\u0012kE\u001b\u001fcS7\u000e\u0016\u000e\u0004\u0006v\\\u0018n\u0003Qi\u0006\u0002\u0012\u001cZjVg^\u0007\rdZW\u0011\u001e\u0013j?"
      };
      I = var6;
      String[] var7 = new String[84];
      var7[4] = "java/lang/Boolean";
      var7[5] = "java/lang/Integer";
      var7[12] = "java/lang/Void";
      var7[20] = "java/lang/Long";
      J = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "descriptions.modules.\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "\u0001 [\u0001\u0001\u0001]";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "\u0001\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "enabled";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "key";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "state";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "mouse";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "drawn";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "settings";
   }
}
