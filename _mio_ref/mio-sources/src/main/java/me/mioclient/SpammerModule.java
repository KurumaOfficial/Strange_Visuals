package me.mioclient;

import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.function.UnaryOperator;
import me.mioclient.portable.NativeBridge;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.apache.commons.io.FileUtils;

public class SpammerModule extends Module {
   private MioType0042 m$$v62zGoKp39Fa4UQC5Hyp0l8ALH9xp1Trhj1fPeU5ZZrGhsw1yoKXXXndJ3Szhr0mHae6BT0keOXgfEdbXvnuWZDCRThCz7iVt;
   private MioType0042 m$$sxwAVLT0PTfDk42qy1jRTNVr4jSe9OYJw57dzZygoM0EWNmFwWpu56nRRGHCQXjJlaOXZAZ5F6iLpSKnY9Vxo92jzDewCCmPt;
   private MioType0042 m$$63E8qfsqgwcE3GgadN2DXjn6uSfPL06jvgjoQgPuGK2iaSMACLM6PQ98VFdewnSxsMcKJA3RklNX2eXB6bd2yJWH8kwrF3wog;
   private MioType0042 m$$dvceJAPRz8Tt7sYDB2aRr2MK9nfqt5dDcGpub7UXWOAoFBGLTGvrZWukOAN4Wc5EwgthpRyqrtTR44BVumlke749rLlmNQVKO;
   private MioType0042 m$$7OhMP1By0HEp4gQn0yikeS4qwPi09r4uRAXwaa6VmUn3ESjOqZwezxtPP3kqQAnDvBoUZxeDOk1KbDctohzATjtwDVqK969os;
   private MioType0042 m$$x1XsKENJJPTbrThKC6hBCZi5LtN8dt45FoayFjl2ggvJndg6kjeVDykFchmU6Zjw9LvHyCM9g2Lwsl9EChRxfPRzkutGci8Cc;
   private static IRCModule m$$uLhRhjo9wrBM0YGebqFvTX8pRqFPYq6g7Qw7j4dpvNwnlGsHGbUYlk0mUENhKIuwjidvyJUzfON14g1XeYLIqwIJ3R1tqTzqn;
   private final Random m$$dMHFIzUciOWpSvgWl2bvNwB4lmMQhbS0U716YyWHOQwmhmQzxMpqgJ2jQItHazG7bsEwpPcRl5XFyI2jeNqXmh846iKJCyhZF;
   private final List m$$FIe5g3V6zYSptcL86Pbd4ZugjNhTZglCW6wVqVxzKlr9C06XllkBGkB5IkPOHwm3IGU4Ud8IjKzyB36Lz9CZNPriPDuToT2Wj;
   private final MioType0557 m$$BR2ydspBmUGnnKkkoIEKRY6EED6lCxse9xZnCjJXlRirji1ejfCHJ70exvyiE73YBZFiY3eyGsdmpNJy1g5ycTGTbtwNGsIKg;
   private int m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe;

   public SpammerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      SpammerModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$dMHFIzUciOWpSvgWl2bvNwB4lmMQhbS0U716YyWHOQwmhmQzxMpqgJ2jQItHazG7bsEwpPcRl5XFyI2jeNqXmh846iKJCyhZF = new Random();
      this.m$$FIe5g3V6zYSptcL86Pbd4ZugjNhTZglCW6wVqVxzKlr9C06XllkBGkB5IkPOHwm3IGU4Ud8IjKzyB36Lz9CZNPriPDuToT2Wj = new ArrayList();
      this.m$$BR2ydspBmUGnnKkkoIEKRY6EED6lCxse9xZnCjJXlRirji1ejfCHJ70exvyiE73YBZFiY3eyGsdmpNJy1g5ycTGTbtwNGsIKg = new MioType0557();
      this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe = 0;
      MioType0042 var10000 = this.m$$v62zGoKp39Fa4UQC5Hyp0l8ALH9xp1Trhj1fPeU5ZZrGhsw1yoKXXXndJ3Szhr0mHae6BT0keOXgfEdbXvnuWZDCRThCz7iVt;
      Runnable var3 = this::m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E;
      MioType0042 var2 = var10000;
      var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
      var10000 = this.m$$63E8qfsqgwcE3GgadN2DXjn6uSfPL06jvgjoQgPuGK2iaSMACLM6PQ98VFdewnSxsMcKJA3RklNX2eXB6bd2yJWH8kwrF3wog;
      Runnable var5 = () -> {
         MioType0042 var1x = this.m$$63E8qfsqgwcE3GgadN2DXjn6uSfPL06jvgjoQgPuGK2iaSMACLM6PQ98VFdewnSxsMcKJA3RklNX2eXB6bd2yJWH8kwrF3wog;
         Boolean var2x = (Boolean)var1x.getValue();
         if (var2x) {
            MioType0042 var10000x = this.m$$63E8qfsqgwcE3GgadN2DXjn6uSfPL06jvgjoQgPuGK2iaSMACLM6PQ98VFdewnSxsMcKJA3RklNX2eXB6bd2yJWH8kwrF3wog;
            boolean var3x = false;
            Boolean var5x = var3x;
            MioType0042 var4x = var10000x;
            var4x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5x);
            SpammerModule var6x = this;
            var6x.m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E();
         }
      };
      MioType0042 var4 = var10000;
      var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5);
   }

   @Override
   public void onEnable() {
      SpammerModule var1 = this;
      var1.m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ChatMessageC2SPacket) {
         MioType0042 var3 = this.m$$dvceJAPRz8Tt7sYDB2aRr2MK9nfqt5dDcGpub7UXWOAoFBGLTGvrZWukOAN4Wc5EwgthpRyqrtTR44BVumlke749rLlmNQVKO;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            int var6 = -1036018400;
            MioType0557 var5 = this.m$$BR2ydspBmUGnnKkkoIEKRY6EED6lCxse9xZnCjJXlRirji1ejfCHJ70exvyiE73YBZFiY3eyGsdmpNJy1g5ycTGTbtwNGsIKg;
            var5.reset(var6);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      MioType0557 var10000 = this.m$$BR2ydspBmUGnnKkkoIEKRY6EED6lCxse9xZnCjJXlRirji1ejfCHJ70exvyiE73YBZFiY3eyGsdmpNJy1g5ycTGTbtwNGsIKg;
      MioType0042 var3 = this.m$$sxwAVLT0PTfDk42qy1jRTNVr4jSe9OYJw57dzZygoM0EWNmFwWpu56nRRGHCQXjJlaOXZAZ5F6iLpSKnY9Vxo92jzDewCCmPt;
      Float var4 = (Float)var3.getValue();
      double var10001 = var4.floatValue();
      TimeUnit var8 = TimeUnit.SECONDS;
      double var6 = var10001;
      MioType0557 var5 = var10000;
      if (var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var8)) {
         List var9 = this.m$$FIe5g3V6zYSptcL86Pbd4ZugjNhTZglCW6wVqVxzKlr9C06XllkBGkB5IkPOHwm3IGU4Ud8IjKzyB36Lz9CZNPriPDuToT2Wj;
         if (!var9.isEmpty()) {
            java.util.List var30;
int var31;
label29: {
               var30 = this.m$$FIe5g3V6zYSptcL86Pbd4ZugjNhTZglCW6wVqVxzKlr9C06XllkBGkB5IkPOHwm3IGU4Ud8IjKzyB36Lz9CZNPriPDuToT2Wj;
               MioType0042 var10 = this.m$$7OhMP1By0HEp4gQn0yikeS4qwPi09r4uRAXwaa6VmUn3ESjOqZwezxtPP3kqQAnDvBoUZxeDOk1KbDctohzATjtwDVqK969os;
               Boolean var11 = (Boolean)var10.getValue();
               if (var11) {
                  List var12 = this.m$$FIe5g3V6zYSptcL86Pbd4ZugjNhTZglCW6wVqVxzKlr9C06XllkBGkB5IkPOHwm3IGU4Ud8IjKzyB36Lz9CZNPriPDuToT2Wj;
                  if (var12.size() > 1) {
                     Random var32 = this.m$$dMHFIzUciOWpSvgWl2bvNwB4lmMQhbS0U716YyWHOQwmhmQzxMpqgJ2jQItHazG7bsEwpPcRl5XFyI2jeNqXmh846iKJCyhZF;
                     List var13 = this.m$$FIe5g3V6zYSptcL86Pbd4ZugjNhTZglCW6wVqVxzKlr9C06XllkBGkB5IkPOHwm3IGU4Ud8IjKzyB36Lz9CZNPriPDuToT2Wj;
                     int var15 = var13.size() - 1;
                     Random var14 = var32;
                     var31 = var14.nextInt(var15);
                     break label29;
                  }
               }

               var31 = this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe;
            }

            label24: {
               int var17 = var31;
               List var16 = var30;
               String var2 = (String)var16.get(var17);
               IRCModule var18 = (IRCModule)NativeBridge.module(IRCModule.class);
               if (var18.isToggled()) {
                  MioType0042 var19 = ((IRCModule)NativeBridge.module(IRCModule.class)).m$$ONVduXk04qBfjKvnRc1T41uww8JFLodhCDocvfD5StoyhbbVv2KcaIVdItsFguZ5jjbMLvycKMwkxssmu5GRf4GJBYhHbCuug;
                  String var21 = (String)var19.getValue();
                  String var20 = var2;
                  if (var20.startsWith(var21)) {
                     break label24;
                  }
               }

               int var23 = -1720953652;
               String var22 = var2;
               MioType0941.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var22, var23);
            }

            int var33 = this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe + 1;
            List var24 = this.m$$FIe5g3V6zYSptcL86Pbd4ZugjNhTZglCW6wVqVxzKlr9C06XllkBGkB5IkPOHwm3IGU4Ud8IjKzyB36Lz9CZNPriPDuToT2Wj;
            this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe = var33 % var24.size();
            int var26 = -1036018400;
            MioType0557 var25 = this.m$$BR2ydspBmUGnnKkkoIEKRY6EED6lCxse9xZnCjJXlRirji1ejfCHJ70exvyiE73YBZFiY3eyGsdmpNJy1g5ycTGTbtwNGsIKg;
            var25.reset(var26);
            MioType0042 var27 = this.m$$x1XsKENJJPTbrThKC6hBCZi5LtN8dt45FoayFjl2ggvJndg6kjeVDykFchmU6Zjw9LvHyCM9g2Lwsl9EChRxfPRzkutGci8Cc;
            Boolean var28 = (Boolean)var27.getValue();
            if (var28) {
               SpammerModule var29 = this;
               var29.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
            }
         }
      }
   }

   private void m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E() {
      try {
         Path var30 = MioType0151.m$$rzNqCbO04Q1wSexmQoq6dhokH7DAGdnQGVrVRDb8xeii9yytFJxVk0C696U8U06C9Tn7332aqTNVgEIEXqj4kXEwaer8CAfNA;
         MioType0042 var3 = this.m$$v62zGoKp39Fa4UQC5Hyp0l8ALH9xp1Trhj1fPeU5ZZrGhsw1yoKXXXndJ3Szhr0mHae6BT0keOXgfEdbXvnuWZDCRThCz7iVt;
         String var5 = (String)var3.getValue();
         Path var4 = var30;
         var30 = var4.resolve(var5);
         String[] var7 = new String[]{recoveredText$2()};
         Path var6 = var30;
         Path var1 = MioType0694.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
         Path var8 = var1;
         File var9 = var8.toFile();
         if (!var9.exists()) {
            throw new RuntimeException(recoveredText$3());
         }

         this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe = 0;
         List var10 = this.m$$FIe5g3V6zYSptcL86Pbd4ZugjNhTZglCW6wVqVxzKlr9C06XllkBGkB5IkPOHwm3IGU4Ud8IjKzyB36Lz9CZNPriPDuToT2Wj;
         var10.clear();
         List var32 = this.m$$FIe5g3V6zYSptcL86Pbd4ZugjNhTZglCW6wVqVxzKlr9C06XllkBGkB5IkPOHwm3IGU4Ud8IjKzyB36Lz9CZNPriPDuToT2Wj;
         Path var11 = var1;
         File var34 = var11.toFile();
         Charset var13 = StandardCharsets.UTF_8;
         File var12 = var34;
         List var15 = FileUtils.readLines(var12, var13);
         List var14 = var32;
         var14.addAll(var15);
      } catch (Exception var28) {
         SpammerModule var16 = this;
         if (!var16.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            MioType0042 var17 = this.m$$v62zGoKp39Fa4UQC5Hyp0l8ALH9xp1Trhj1fPeU5ZZrGhsw1yoKXXXndJ3Szhr0mHae6BT0keOXgfEdbXvnuWZDCRThCz7iVt;
            String var2 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((String)var17.getValue())
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$4());
            String var18 = var2;
            MutableText var10000 = Text.literal(var18);
            UnaryOperator<Style> lambdaLocal20 = var0 -> {
               Formatting var2x = Formatting.RED;
               Style var1x = var0;
               return var1x.withColor(var2x);
            };
            MutableText var19 = var10000;
            var10000 = var19.styled(lambdaLocal20);
            String var22 = var28.toString();
            int var10001 = var22.hashCode();
            int var24 = -627233106;
            int var23 = var10001;
            MessageSignatureData var33 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var23, var24
            );
            MioType0941.MioEnum0942 var27 = MioType0941.MioEnum0942.LOW;
            MessageSignatureData var26 = var33;
            MutableText var25 = var10000;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var25, var26, var27);
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Spammer";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Spams messages from a selected text file.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return ".txt";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Invalid spammer file path";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Failed to open spammer file \u0001";
   }
}
