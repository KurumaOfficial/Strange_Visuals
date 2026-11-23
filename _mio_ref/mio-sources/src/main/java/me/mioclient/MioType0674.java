package me.mioclient;

import java.awt.Color;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.math.ColorHelper;

public final class MioType0674 implements MioContract1416 {
   private static NameProtectModule m$$98SUcUq5JQuGJk3mt4boFIqwPpSa1BRjcKhsVzKDWNvqBT6blEHceWEFdG4AlutjhrpdlQJREipnzo8G4SRUR7Hs8UYC7kwsL;
   public static final MioType0674 m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td = new MioType0674();
   private static boolean m$$sNzqyVFgRfroWM5Ob0NRYDlYBVmRlESwTzYvIFcuqEc5b8ZJAjgEuZYYBIJf8hJseaRzRjYeHTaHvqef3nttMoQ98Tl7pAx85;
   private static int m$$fPMSYg7fPjljzYOOiYjwwDmpk48AfrlpjlxKBEjy1wn9D5vozEYUkl0fR7VijbpCyLBO9Dr8drZ3IXkkjQbI3d4ddl8n0Trcg = 0;
   private MioType1540 m$$cvBG1BkF5wLILn7Q6Mj7aMQeItTkBGtSOwfU9REHMrETwMIeGUx0IoXbme0OqZKnMkF1WbVroWjMI0xsW4ojIA5NjyIkDGLR9;
   private static int protectionSeed;

   private MioType0674() {
   }

   public static String m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(Object var0) {
      return Character.toUpperCase(var0.toString().charAt(0)) + var0.toString().toLowerCase().substring(1);
   }

   public static String m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(Object var0) {
      StringBuilder var1 = new StringBuilder();
      String var2 = var0.toString();

      for (String var6 : var2.split(" ")) {
         var1.append(m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var6));
         var1.append(" ");
      }

      var1.deleteCharAt(Math.max(var1.length() - 1, 0));
      return var1.toString();
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var0, char var1) {
      for (int var2 = 0; var2 < var0.length(); var2++) {
         if (var0.charAt(var2) == var1) {
            return true;
         }
      }

      return false;
   }

   public MioType1540 m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm() {
      if (this.m$$cvBG1BkF5wLILn7Q6Mj7aMQeItTkBGtSOwfU9REHMrETwMIeGUx0IoXbme0OqZKnMkF1WbVroWjMI0xsW4ojIA5NjyIkDGLR9 == null) {
         this.m$$cvBG1BkF5wLILn7Q6Mj7aMQeItTkBGtSOwfU9REHMrETwMIeGUx0IoXbme0OqZKnMkF1WbVroWjMI0xsW4ojIA5NjyIkDGLR9 = this.m$$e86hdpSFSBIvK6HlLZmZisERXLlAULepRuF8aP9FmS4VajSQB7HDpPfpaU0ABHIpVlRVqQ7YrodYTF3hXFZdoJaINV0AAnVO2();
      }

      return this.m$$cvBG1BkF5wLILn7Q6Mj7aMQeItTkBGtSOwfU9REHMrETwMIeGUx0IoXbme0OqZKnMkF1WbVroWjMI0xsW4ojIA5NjyIkDGLR9;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1540 var1) {
      if (var1 != null) {
         this.m$$cvBG1BkF5wLILn7Q6Mj7aMQeItTkBGtSOwfU9REHMrETwMIeGUx0IoXbme0OqZKnMkF1WbVroWjMI0xsW4ojIA5NjyIkDGLR9 = var1;
         System.gc();
      }
   }

   public MioType1540 m$$e86hdpSFSBIvK6HlLZmZisERXLlAULepRuF8aP9FmS4VajSQB7HDpPfpaU0ABHIpVlRVqQ7YrodYTF3hXFZdoJaINV0AAnVO2() {
      FontsModule var1 = FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag;
      return MioType1540.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         (String)var1.m$$nMASJWEv3USy87XG8kYRMj1tcSXgTP4DHp1k2W58Nhrco7JOlqqJ6rwpwJZIIutDnGUDreUii78WiD11mP66CMrD6DzidE6xV.getValue(),
         (Integer)var1.m$$YGndxdYUUl40HsfsAgVoMBrm3khoY8QzOcWn84N4msRgvxYCsvDyV08zqcKBsCv7CWISPVIFXo7w5QZVTMmGbc8a6PxC63n4w.getValue() * 2,
         (MioEnum1169)var1.m$$NY933HvAYozNVTq76GD7clu7jjLrPqvhzKmAW9R8sfJ2EzAVxjvZgfZ7wZi69roT7YPooY2tpuw7C3y7nWBLEZuCF3fSQ6gqC.getValue(),
         var1.m$$89POLMpspfhaAbD0DwuSZDPpmqcBVYSR1UxYCkhmwQ6PDePWdJrlRN2PCedKYcpMfz24Uk4I6vgqsyBYpnqaIk8wkShTn5UO3(905944878)
      );
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, String var2, float var3, float var4, int var5
   ) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, Text.of(var2), var3, var4, var5);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, String var2, float var3, float var4, int var5, TextLayerType var6
   ) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, Text.of(var2), var3, var4, var5, var6);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, Text var2, float var3, float var4, int var5
   ) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1, var2, var3, var4, var5, TextLayerType.NORMAL
      );
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, Text var2, float var3, float var4, int var5, TextLayerType var6
   ) {
      if (ColorHelper.getAlpha(var5) != 0) {
         if (FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag.isToggled()) {
            this.m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var1, var2.asOrderedText(), var3, var4, var5, false
               );
         } else {
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer
               .draw(
                  var2,
                  (int)var3,
                  (int)var4,
                  var5,
                  false,
                  var1.peek().getPositionMatrix(),
                  this.m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm()
                     .m$$S9KtIHNoPVrtqIPc1xVaAusBbVCckudbNHOZEYmonH6q9kqIttDSmtCjSDidkEAgiozxElFIXTDQWQcgTg1SX96AkUvoa39VP(-1580262839),
                  var6,
                  0,
                  15728880
               );
         }
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, String var2, float var3, float var4, Color var5
   ) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, Text.of(var2), var3, var4, var5);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, String var2, float var3, float var4, Color var5, TextLayerType var6
   ) {
      this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, Text.of(var2), var3, var4, var5.hashCode(), var6
      );
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, Text var2, float var3, float var4, Color var5
   ) {
      this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var2, var3, var4, var5.hashCode());
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, Text var2, float var3, float var4, Color var5, TextLayerType var6
   ) {
      this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var2, var3, var4, var5.hashCode(), var6);
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MatrixStack var1, Text var2, float var3, float var4, int var5
   ) {
      this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var2, var3, var4, var5, TextLayerType.NORMAL
      );
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MatrixStack var1, Text var2, float var3, float var4, int var5, TextLayerType var6
   ) {
      if (ColorHelper.getAlpha(var5) != 0) {
         if (FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag.isToggled()) {
            this.m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var1, var2.asOrderedText(), var3, var4, var5, true
               );
         } else {
            boolean var7 = m$$y51CWUTIXBao1QHPJsdnS6lLQb2ROvA1SOfCEXxWdvNCEPNDOQmPLNEZdwYwLBMvLUvhTMfo6kbgFGDrydB2gG816vpYmN2EQ();
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer
               .draw(
                  var2,
                  (int)var3,
                  (int)var4,
                  var5,
                  var7,
                  var1.peek().getPositionMatrix(),
                  this.m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm()
                     .m$$S9KtIHNoPVrtqIPc1xVaAusBbVCckudbNHOZEYmonH6q9kqIttDSmtCjSDidkEAgiozxElFIXTDQWQcgTg1SX96AkUvoa39VP(-1580262839),
                  var6,
                  0,
                  15728880
               );
         }
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, String var2, float var3, float var4, float var5, int var6
   ) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, Text.of(var2), var3, var4, var5, var6);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, Text var2, float var3, float var4, float var5, int var6
   ) {
      var1.push();
      var1.scale(var5, var5, var5);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var3 / var5, var4 / var5, var6);
      var1.scale(1.0F / var5, 1.0F / var5, 1.0F / var5);
      var1.pop();
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, String var2, float var3, float var4, float var5, Color var6
   ) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, Text.of(var2), var3, var4, var5, var6);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, Text var2, float var3, float var4, float var5, Color var6
   ) {
      var1.push();
      var1.scale(var5, var5, var5);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var3 / var5, var4 / var5, var6);
      var1.scale(1.0F / var5, 1.0F / var5, 1.0F / var5);
      var1.pop();
   }

   public void m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN() {
      this.m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm()
         .m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN(977921597);
   }

   public float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(OrderedText var1) {
      StringBuilder var2 = new StringBuilder();
      var1.accept((var1x, var2x, var3) -> {
         var2.appendCodePoint(var3);
         return true;
      });
      return this.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var2.toString());
   }

   public float m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Text var1) {
      return this.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var1.getString());
   }

   public float m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(String var1) {
      if (((NameProtectModule)NativeBridge.module(NameProtectModule.class)).isToggled()
         && !this.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         var1 = ((NameProtectModule)NativeBridge.module(NameProtectModule.class))
            .m$$OAJeKimWntwdeHKCMkJRhNlDq3bhz0P8PPjtKdgUhZokmwQSp1xSM5Sq72dODEerIWrsSccbuhsOvao2ZUU0LGuz90pc9HAZm(var1, 1132976439);
      }

      return FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag.isToggled()
            && this.m$$cvBG1BkF5wLILn7Q6Mj7aMQeItTkBGtSOwfU9REHMrETwMIeGUx0IoXbme0OqZKnMkF1WbVroWjMI0xsW4ojIA5NjyIkDGLR9 != null
         ? this.m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm()
            .m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE(var1, -15686490)
         : m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer.getWidth(var1);
   }

   public int m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() {
      if (FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag.isToggled()
         && this.m$$cvBG1BkF5wLILn7Q6Mj7aMQeItTkBGtSOwfU9REHMrETwMIeGUx0IoXbme0OqZKnMkF1WbVroWjMI0xsW4ojIA5NjyIkDGLR9 != null) {
         return this.m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm()
               .m$$9R952OeassWr6Xu3lKdrBugF5mMJEBL3goi4PEhImElLPc29tdXNTfXT6Ex30P19yrgCPvpq4hPFQ6bmYfvc19iVyOmwDERv4(-1621267819)
            - 1;
      } else {
         return m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer == null ? 9 : 9;
      }
   }

   public boolean m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe() {
      return FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag.isToggled();
   }

   public boolean m$$HisUnejRcK4V042GBMyJK069XegM6QWTm1MsG4i880E55A5OETWwZkBjpNTKwCvn4tyNx9839qYK9zXUURuisH5qzTnh2lyIt() {
      return FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag
         .m$$HisUnejRcK4V042GBMyJK069XegM6QWTm1MsG4i880E55A5OETWwZkBjpNTKwCvn4tyNx9839qYK9zXUURuisH5qzTnh2lyIt(-201453547);
   }

   public static int m$$f7WdYweqfYNY6F8xWxON85AzRbMIM6F3YeajNckb0j4JFDvKhebCRxLzIXn6bS3ERcBxcGtdDLX1tyu72uQfj1EarVLlSUszK() {
      return (Integer)FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag
         .m$$e3qGV0Ax8trvWjTg6F5Wn7zI4WBThyJBu7TbIXudtxraJfdLkqKJBlvzgKAdDHIHv7qNkzOjS5e3JH3pu2RItr9bOi1wFYwGt
         .getValue();
   }

   public static float m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz() {
      return (Float)FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag
         .m$$QIY1qfiA1yuIjUJ6by8WwXflq0E53wi3XNnKsr66Y5RiRrbA02WJm8sgvPKiUrQ5HILOP7gaAQcVE02L0jdXFJ3hOJfYGHsfV
         .getValue();
   }

   public static int m$$7zVRJWKyFvGN03MBcjyzPRaZitaUftvB53Ko0nGvfdq6i954unHLtZJ1fugLcSPUDsoc6mU48UBXMTEyiaHIJHDxBNAiIJ18Z() {
      return (Integer)FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag
         .m$$2bjOmQdlXp2Prn4dK3EV3akJMlj9VCVjJDHLNXaRTXMb6Xp5hW5CajeO5ZQCDiZjbMtZCPcTmV0qhK6Ij1CNQsp4wqnlrBNB1
         .getValue();
   }

   public static void m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(int var0) {
      m$$fPMSYg7fPjljzYOOiYjwwDmpk48AfrlpjlxKBEjy1wn9D5vozEYUkl0fR7VijbpCyLBO9Dr8drZ3IXkkjQbI3d4ddl8n0Trcg = var0;
   }

   public static int m$$2dtYEbAyGhz2JPc76TJ5smkwEBWPY8olBBczAKcZTBR5qWUdAs2xTNEgaMisyn4mfE0VuscMEGycC5D0Hs7KqyN2MqSEld0Ag() {
      return m$$fPMSYg7fPjljzYOOiYjwwDmpk48AfrlpjlxKBEjy1wn9D5vozEYUkl0fR7VijbpCyLBO9Dr8drZ3IXkkjQbI3d4ddl8n0Trcg;
   }

   public static String m$$IzxcqkpClb8Znlv4jJPsTXKy04vCFgMkaBfmaloOmh91rQYi68ZafUsmGvgvjcdiuck65TUY9MXagqnqjHV2JFZ1PDmEcSaYg(String var0) {
      return var0.replaceAll("[^a-zA-Z0-9.\\-]", "_");
   }

   public static void m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(boolean var0) {
      m$$sNzqyVFgRfroWM5Ob0NRYDlYBVmRlESwTzYvIFcuqEc5b8ZJAjgEuZYYBIJf8hJseaRzRjYeHTaHvqef3nttMoQ98Tl7pAx85 = var0;
   }

   public static boolean m$$y51CWUTIXBao1QHPJsdnS6lLQb2ROvA1SOfCEXxWdvNCEPNDOQmPLNEZdwYwLBMvLUvhTMfo6kbgFGDrydB2gG816vpYmN2EQ() {
      return true;
   }
}
