package me.mioclient;

import java.util.Optional;
import net.minecraft.item.ItemStack;
import net.minecraft.village.TradeOffer;

public record MioType0491(ItemStack a, ItemStack b, Optional c) {
   public static final MioType0491 m$$MeOv1tRXLf1VSGmT1xmFuHY036BK7AajOg9ssv2RshNcXAeyWepH9s9aMfHA78TvEsx1GOKnPt6ylanMYyloZxv1lheS6w7T6 = new MioType0491(
      null, null, Optional.empty()
   );
   private static int protectionSeed = 1574665849;
   private static final Object[] recordAuxiliary_a;
   private static final String[] recordAuxiliary_b;

   public static MioType0491 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(TradeOffer var0) {
      TradeOffer var2 = var0;
      ItemStack var3 = var2.getDisplayedFirstBuyItem();
      ItemStack var1 = var3.copy();
      TradeOffer var4 = var0;
      ItemStack var10003 = var4.copySellItem();
      TradeOffer var5 = var0;
      return new MioType0491(var1, var10003, var5.getSecondBuyItem());
   }

   public ItemStack m$$qaCcVAtiN8N9h3MyMRdC2tdIJpOw2M3yuLb3WTG1tMQ3pLUEhQO07xQHZ7gpEa8krxtwbVr6ZW84RxFLH6AeR0uVQOzfc35da(int var1) {
      return this.a;
   }

   public ItemStack m$$BmQ3PFrzXXJnzPBwIht3KHVgN3QuB53qN6x2VDmW3vsl5tj74jC2WcCI2g38hsuGOBRbpr5qdnpS3w0ZJ14WYbPQ5UunB85qx(int var1) {
      return this.b;
   }

   public Optional m$$2nerqxAwjoiM9XRWDm6M7MVBgp7twfdWWeLJgqFLTALMDYT4DvkCkA0BrDpCeVrFUgV8hinCYWMxtWol1AZc4UEHlldXWxS19(int var1) {
      return this.c;
   }

   private static void recordAuxiliaryMethod_a() {
      recordAuxiliary_a[0] = "&R\u001bgIR([\\oNIeZ\u0011.e~<rPfk\u000b\u0004Zp9Lz$Sdln\u0005}pQaYl9\u0000B~\u0015S)D]\\ix\u0005QSMbr\t\u0000@`br\u0013sR`An8VaMaj\u000e@\\2mt\u001aU^Kj\nyP]\\\u0016d?g\u007ffG[\u007fb\u0002GlX\u001f\u000epGa";
      recordAuxiliary_a[1] = long.class;
      recordAuxiliary_b[1] = "java/lang/Long";
      recordAuxiliary_a[2] = int.class;
      recordAuxiliary_b[2] = "java/lang/Integer";
      recordAuxiliary_a[3] = "\n,\u0013\"i\u000e\u0014$\tm\b\u000b\u0014$\n-&\u0017";
      recordAuxiliary_a[4] = ")is;\u0016})idg\u001ar3\"dy\u001ag4S6,J ";
      recordAuxiliary_a[5] = "\u001e~f \u001e&\u001e~q|\u0012)\u00045qb\u0012<\u0003D#9Jv";
      recordAuxiliary_a[6] = "=V\u0015\u0002m\u000b6Y\u0004M\f\u0005=R\u0000\u0017";
      recordAuxiliary_a[7] = "k\u0010To\u0012\u0017`\u001d\u000fp+K=\n\u000ehGyoGQ5+\u00156L\u000e6\u0012\u001e;\u0017\u0011\u000f";
      recordAuxiliary_a[8] = "$r\\&HNo.\u0013z.\u001d{gQo.Jsn\u0015x\u0010\u0001/!I\u001e";
      recordAuxiliary_a[9] = "XP\baX\"\t\u0018\f,%-\u000f^TzI\u001f_\u001d\t \u001aHXOE%Cv\u0013\u0013\ny%";
      recordAuxiliary_a[10] = "\u00181\u0002UH{Iy\u0006\u00185tO?^NYF\u001bs\u0006\u0010\u0004\u0011\u0019%\u0004I\f(\u0012(_V5";
      recordAuxiliary_a[11] = "F$6u0yXqs\u0017[\u0002]O\u0018vb)F#\u0013*08eA\r(P\u001fBz2r1{ey;f1\u001fe$)^R7{NthP\u000fhw\"jm\u0004\u001btuYd\bBQ3[s\u001fJC\u0015Or\u0019u/\u0003Sl\u0006\u001a|3egzfy\u0014GO(\u001cO\u0012Wb\fbnpWy&i^I.8yB'1-m9\u001d\u001epv`9O%qvr?%";
      recordAuxiliary_a[12] = "\u0013\u000eR+\u000foBFVfr`D\u0000\u000e0\u001eR\u0010MThH\u0005\u0012\u001aT7K<\u0019\u0017\u000f(r";
   }

   static {
      Object[] var10 = new Object[]{
         "&R\u001bgIR([\\oNIeZ\u0011.e~<rPfk\u000b\u0004Zp9Lz$Sdln\u0005}pQaYl9\u0000B~\u0015S)D]\\ix\u0005QSMbr\t\u0000@`br\u0013sR`An8VaMaj\u000e@\\2mt\u001aU^Kj\nyP]\\\u0016d?g\u007ffG[\u007fb\u0002GlX\u001f\u000epGa",
         long.class,
         int.class,
         "\n,\u0013\"i\u000e\u0014$\tm\b\u000b\u0014$\n-&\u0017",
         ")is;\u0016})idg\u001ar3\"dy\u001ag4S6,J ",
         "\u001e~f \u001e&\u001e~q|\u0012)\u00045qb\u0012<\u0003D#9Jv",
         "=V\u0015\u0002m\u000b6Y\u0004M\f\u0005=R\u0000\u0017",
         "k\u0010To\u0012\u0017`\u001d\u000fp+K=\n\u000ehGyoGQ5+\u00156L\u000e6\u0012\u001e;\u0017\u0011\u000f",
         "$r\\&HNo.\u0013z.\u001d{gQo.Jsn\u0015x\u0010\u0001/!I\u001e",
         "XP\baX\"\t\u0018\f,%-\u000f^TzI\u001f_\u001d\t \u001aHXOE%Cv\u0013\u0013\ny%",
         "\u00181\u0002UH{Iy\u0006\u00185tO?^NYF\u001bs\u0006\u0010\u0004\u0011\u0019%\u0004I\f(\u0012(_V5",
         "F$6u0yXqs\u0017[\u0002]O\u0018vb)F#\u0013*08eA\r(P\u001fBz2r1{ey;f1\u001fe$)^R7{NthP\u000fhw\"jm\u0004\u001btuYd\bBQ3[s\u001fJC\u0015Or\u0019u/\u0003Sl\u0006\u001a|3egzfy\u0014GO(\u001cO\u0012Wb\fbnpWy&i^I.8yB'1-m9\u001d\u001epv`9O%qvr?%",
         "\u0013\u000eR+\u000foBFVfr`D\u0000\u000e0\u001eR\u0010MThH\u0005\u0012\u001aT7K<\u0019\u0017\u000f(r"
      };
      recordAuxiliary_a = var10;
      String[] var11 = new String[13];
      var11[1] = "java/lang/Long";
      var11[2] = "java/lang/Integer";
      recordAuxiliary_b = var11;
   }
}
