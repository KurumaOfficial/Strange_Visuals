package me.mioclient;

import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.OrderedText;

public interface MioContract0492 {
   MessageSignatureData getSignature();

   void setSignature(MessageSignatureData var1);

   OrderedText getContent();

   void setContent(OrderedText var1);

   MioType1557 getProgress();

   long mio$getAddTime();

   void mio$setAddTime(long var1);
}
