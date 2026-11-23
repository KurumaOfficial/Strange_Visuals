package me.mioclient;

import net.minecraft.network.packet.Packet;

public abstract sealed class MioType1552 extends MioType0065 permits MioType1552.MioType1555, MioType1552.MioType1554, MioType1552.MioType1553 {
   private final Packet m$$5pTnEYmNG9nwDmkfLH4D12fviQqmmnJcuFzrDG3EgJXSVIkGIhPQdIHuW0DtS8PJYYGjyrbBEDmSyLF6nzSqC5ylnB401le3t;
   private static int protectionSeed;

   protected MioType1552(Packet var1) {
      this.m$$5pTnEYmNG9nwDmkfLH4D12fviQqmmnJcuFzrDG3EgJXSVIkGIhPQdIHuW0DtS8PJYYGjyrbBEDmSyLF6nzSqC5ylnB401le3t = var1;
   }

   public Packet m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() {
      return this.m$$5pTnEYmNG9nwDmkfLH4D12fviQqmmnJcuFzrDG3EgJXSVIkGIhPQdIHuW0DtS8PJYYGjyrbBEDmSyLF6nzSqC5ylnB401le3t;
   }

   public static final class MioType1553 extends MioType1552 {
      private static int protectionSeed;

      public MioType1553(Packet var1) {
         super(var1);
      }
   }

   public static final class MioType1554 extends MioType1552 {
      private static int protectionSeed;

      public MioType1554(Packet var1) {
         super(var1);
      }
   }

   public static final class MioType1555 extends MioType1552 {
      private static int protectionSeed;

      public MioType1555(Packet var1) {
         super(var1);
      }
   }
}
