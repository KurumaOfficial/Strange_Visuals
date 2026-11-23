package me.mioclient;

import java.awt.Image;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import net.minecraft.util.crash.CrashException;

public final class MioType0843 implements Transferable {
   private Image m$$nopytHfvE3OP7MwXNs9YhLcyp5TQoKVXPlADeR2du79mYDvpDpUk60oAgKsgNtQThCPRuGcW4Arso1A1HtjrkgdLnNbddZuoV;

   public MioType0843(Image var1) {
      this.m$$nopytHfvE3OP7MwXNs9YhLcyp5TQoKVXPlADeR2du79mYDvpDpUk60oAgKsgNtQThCPRuGcW4Arso1A1HtjrkgdLnNbddZuoV = var1;
   }

   @Override
   public DataFlavor[] getTransferDataFlavors() {
      return new DataFlavor[]{DataFlavor.imageFlavor};
   }

   @Override
   public boolean isDataFlavorSupported(DataFlavor var1) {
      return DataFlavor.imageFlavor.equals(var1);
   }

   @Override
   public Object getTransferData(DataFlavor var1) {
      try {

      if (!DataFlavor.imageFlavor.equals(var1)) {
         throw new UnsupportedFlavorException(var1);
      } else {
         return this.m$$nopytHfvE3OP7MwXNs9YhLcyp5TQoKVXPlADeR2du79mYDvpDpUk60oAgKsgNtQThCPRuGcW4Arso1A1HtjrkgdLnNbddZuoV;
      }
   
      } catch (Throwable $sourceException2) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException2);
      }
}

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
