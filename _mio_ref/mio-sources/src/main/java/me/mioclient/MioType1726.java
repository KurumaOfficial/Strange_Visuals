package me.mioclient;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.Identifier;

public class MioType1726 implements MioContract0163, MioContract1416 {
   protected final MioType0600 m$$CAZYfjanBuk83MOhIH7YIXkAJixAt536e3aWdG9mVF4NjxtahdNEZjKZPfUUsaBOmGIDNSZXbhHsDbFJr31gHaIgaDxaRk1SQ;
   protected final MioType0476 m$$wGcCXivZ1GImnSsrlfFjSNiRCZHcmgx8WE82BbCu5S0Le5KPPu8dS258DTUN5S200oDdXUCH9XuklfwmMRJ3IMB0ehtHWHkK6;
   protected final Framebuffer m$$QzzdR18IvQJTm4bNEciHCdLaTOtL5o84ubCANResZVX7E3D05t7ngkn0K4s7xFTudk6nu2W2vt8ZhwkkG5zlPgJMUZOgp1vsm;
   protected Framebuffer m$$P8p2wJoi41r24rjzZXGMaC4WBIXsE3okd99vQ3S7kbK0kQ9QQGvYXrlfmJgdycQExy3d9AMog4pU5gAqk2nudSZ7NuLmwbaGO;
   private static final String c = "u_Texture";

   public MioType1726(MioType0600 var1, Framebuffer var2) {
      this.m$$CAZYfjanBuk83MOhIH7YIXkAJixAt536e3aWdG9mVF4NjxtahdNEZjKZPfUUsaBOmGIDNSZXbhHsDbFJr31gHaIgaDxaRk1SQ = var1;
      int var4 = 1736807645;
      MioType0600 var3 = var1;
      RenderPipeline var5 = var3.pipeline(var4);
      Identifier var6 = var5.getLocation();
      this.m$$wGcCXivZ1GImnSsrlfFjSNiRCZHcmgx8WE82BbCu5S0Le5KPPu8dS258DTUN5S200oDdXUCH9XuklfwmMRJ3IMB0ehtHWHkK6 = new MioType0476(var6.toString());
      this.m$$QzzdR18IvQJTm4bNEciHCdLaTOtL5o84ubCANResZVX7E3D05t7ngkn0K4s7xFTudk6nu2W2vt8ZhwkkG5zlPgJMUZOgp1vsm = var2;
   }

   @Override
   public void m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(Framebuffer var1) {
      this.m$$P8p2wJoi41r24rjzZXGMaC4WBIXsE3okd99vQ3S7kbK0kQ9QQGvYXrlfmJgdycQExy3d9AMog4pU5gAqk2nudSZ7NuLmwbaGO = var1;
      MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         this.m$$QzzdR18IvQJTm4bNEciHCdLaTOtL5o84ubCANResZVX7E3D05t7ngkn0K4s7xFTudk6nu2W2vt8ZhwkkG5zlPgJMUZOgp1vsm
      );
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         this.m$$QzzdR18IvQJTm4bNEciHCdLaTOtL5o84ubCANResZVX7E3D05t7ngkn0K4s7xFTudk6nu2W2vt8ZhwkkG5zlPgJMUZOgp1vsm
      );
      MioType1726 var2 = this;
      var2.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw();
      int var4 = 1736807645;
      MioType0600 var3 = this.m$$CAZYfjanBuk83MOhIH7YIXkAJixAt536e3aWdG9mVF4NjxtahdNEZjKZPfUUsaBOmGIDNSZXbhHsDbFJr31gHaIgaDxaRk1SQ;
      RenderPipeline var5 = var3.pipeline(var4);
      Identifier var6 = var5.getLocation();
      String var10000 = var6.toString();
      Framebuffer var10 = this.m$$QzzdR18IvQJTm4bNEciHCdLaTOtL5o84ubCANResZVX7E3D05t7ngkn0K4s7xFTudk6nu2W2vt8ZhwkkG5zlPgJMUZOgp1vsm;
      MioType0476 var9 = this.m$$wGcCXivZ1GImnSsrlfFjSNiRCZHcmgx8WE82BbCu5S0Le5KPPu8dS258DTUN5S200oDdXUCH9XuklfwmMRJ3IMB0ehtHWHkK6;
      MioType0600 var8 = this.m$$CAZYfjanBuk83MOhIH7YIXkAJixAt536e3aWdG9mVF4NjxtahdNEZjKZPfUUsaBOmGIDNSZXbhHsDbFJr31gHaIgaDxaRk1SQ;
      String var7 = var10000;
      MioType0091.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8, var9, var10);
   }

   @Override
   public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
      Framebuffer var3 = this.m$$P8p2wJoi41r24rjzZXGMaC4WBIXsE3okd99vQ3S7kbK0kQ9QQGvYXrlfmJgdycQExy3d9AMog4pU5gAqk2nudSZ7NuLmwbaGO;
      String var2 = c;
      MioType0476 var1 = this.m$$wGcCXivZ1GImnSsrlfFjSNiRCZHcmgx8WE82BbCu5S0Le5KPPu8dS258DTUN5S200oDdXUCH9XuklfwmMRJ3IMB0ehtHWHkK6;
      var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var3);
   }

   @Override
   public Framebuffer m$$LPTBs3f8PQb1cGdHQ7HO2mqRSElY1312Owwt1NQRiY5BNT5qRawEPEc0a5DFvnVAv6aTVKYFs9FPNSLMUdwOY4CVKmGY94zrL() {
      return this.m$$QzzdR18IvQJTm4bNEciHCdLaTOtL5o84ubCANResZVX7E3D05t7ngkn0K4s7xFTudk6nu2W2vt8ZhwkkG5zlPgJMUZOgp1vsm;
   }

   @Override
   public MioType0600 m$$uiqgtPA5fL2omLT5D6dDOH9t2W01xPJdRxXciVVA5IFYo2XN5FkUFEuQI9HP83S5vW1Fg9BTKqk2pepawKCnSgcgFC6X1Hal2() {
      return this.m$$CAZYfjanBuk83MOhIH7YIXkAJixAt536e3aWdG9mVF4NjxtahdNEZjKZPfUUsaBOmGIDNSZXbhHsDbFJr31gHaIgaDxaRk1SQ;
   }
}
