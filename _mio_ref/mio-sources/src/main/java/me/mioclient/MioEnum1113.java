package me.mioclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import net.minecraft.text.Text;

public enum MioEnum1113 implements MioContract1193, MioContract1416 {
   NAME("Name") {
      @Override
      public Text m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(WelcomerModule var1) {
         MinecraftClient var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         Session var3 = var2.getSession();
         String var4 = recoveredText$0() + var3.getUsername() + recoveredText$1();
         return Text.literal(var4);
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "Hello ";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return " :')";
      }
   },
   UID("UID") {
      private static final long e = -887302748890844228L;

      @Override
      public Text m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(WelcomerModule var1) {
         int var3 = (int)e;
         MioType0956 var2 = MioClient.m$$LbrtKKDYiKU81wyRniIHzTFiJ5FEJFwPQ7dAxkF5GbdL2DTDJ9EdO7D2G5CApJAOmfpOdRS4HrYzV1wIenEmZzPyCcbLk10wg;
         String var4 = recoveredText$0()
            + var2.m$$tvoZyXLqSszl5ZKFI4LaDbz5GR0JgZWF1J2lRlWWRuqI7hx7fyQdVaOFfu7rvhr05pYm4mKfa6TdQvXFC812R7gXNcU4DPIWH(var3)
            + recoveredText$1();
         return Text.literal(var4);
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "Hello uid";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return " :')";
      }
   },
   CUSTOM("Custom") {
      private static final long e = -2300464873242217540L;

      @Override
      public Text m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(WelcomerModule var1) {
         MioType0042 var3 = var1.m$$H0jxoBmvnCjwQQLq41YvdiHdfd3LDIBy9edaDQlHo2DKwJyxyz5wjzD0s8lt5beoGzvoUKJtPW1QdHktLJ6DCTzQCmHPNGR1B;
         String var2 = (String)var3.getValue();
         String var10001 = recoveredText$0();
         MinecraftClient var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         Session var5 = var4.getSession();
         String var8 = var5.getUsername();
         String var7 = var10001;
         String var6 = var2;
         var2 = var6.replace(var7, var8);
         var10001 = recoveredText$1();
         int var10 = (int)e;
         MioType0956 var9 = MioClient.m$$LbrtKKDYiKU81wyRniIHzTFiJ5FEJFwPQ7dAxkF5GbdL2DTDJ9EdO7D2G5CApJAOmfpOdRS4HrYzV1wIenEmZzPyCcbLk10wg;
         int var11 = var9.m$$tvoZyXLqSszl5ZKFI4LaDbz5GR0JgZWF1J2lRlWWRuqI7hx7fyQdVaOFfu7rvhr05pYm4mKfa6TdQvXFC812R7gXNcU4DPIWH(var10);
         String var14 = String.valueOf(var11);
         String var13 = var10001;
         String var12 = var2;
         var2 = var12.replace(var13, var14);
         String var15 = var2;
         return Text.literal(var15);
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "{name}";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "{uid}";
      }
   };

   private final String m$$RqxOUyh3ud4vJJq7LZzRKNks8imxDcAOsNl48nFECranwTqePlB9GuDofYwJvh88DNkys8p2s4etk2dXWNYMSj9N7W76y67dg;

   MioEnum1113(String var3) {
      this.m$$RqxOUyh3ud4vJJq7LZzRKNks8imxDcAOsNl48nFECranwTqePlB9GuDofYwJvh88DNkys8p2s4etk2dXWNYMSj9N7W76y67dg = var3;
   }

   @Override
   public String getName() {
      return this.m$$RqxOUyh3ud4vJJq7LZzRKNks8imxDcAOsNl48nFECranwTqePlB9GuDofYwJvh88DNkys8p2s4etk2dXWNYMSj9N7W76y67dg;
   }

   public Text m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(WelcomerModule var1) {
      return null;
   }

   // $VF: synthetic method
   private static MioEnum1113[] m$$2gGFhCpxJnyAG6ARR4HxyOkRfjutCLNaaDXCxa19iBXXrhdkOU7NCRFM8H2yhT8GnckeNFDekjJsttMUV7klAwpsbC4N2pINB() {
      return new MioEnum1113[]{NAME, UID, CUSTOM};
   }
}
