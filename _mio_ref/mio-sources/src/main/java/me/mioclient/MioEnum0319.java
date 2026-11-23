package me.mioclient;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

public enum MioEnum0319 implements MioContract1193 {
   LADDER("Ladder", Items.LADDER),
   VINE("Vine", Items.VINE),
   SCAFFOLDING("Scaffolding", Items.SCAFFOLDING),
   ITEMFRAME("ItemFrame", Items.ITEM_FRAME);

   private final String m$$TW5n2pEJngkveNsQhWs564lISmrJcn4xyzFrU53B1Lc9EtaEX53CKYNp6W88LtkiY3a6vowFGUPPDr5tIf0Z5uqk6eM2wmvqY;
   private final Item m$$Q516AAr00gGuicMznh5QMbq5UToBoaO1Xde0EeriU4k3GOF3lDLdP1QASWyGcizRCqPt4M6zOrEUBcPHO8MyT8oT179g6dkvI;

   MioEnum0319(String var3, Item var4) {
      this.m$$TW5n2pEJngkveNsQhWs564lISmrJcn4xyzFrU53B1Lc9EtaEX53CKYNp6W88LtkiY3a6vowFGUPPDr5tIf0Z5uqk6eM2wmvqY = var3;
      this.m$$Q516AAr00gGuicMznh5QMbq5UToBoaO1Xde0EeriU4k3GOF3lDLdP1QASWyGcizRCqPt4M6zOrEUBcPHO8MyT8oT179g6dkvI = var4;
   }

   @Override
   public String getName() {
      return this.m$$TW5n2pEJngkveNsQhWs564lISmrJcn4xyzFrU53B1Lc9EtaEX53CKYNp6W88LtkiY3a6vowFGUPPDr5tIf0Z5uqk6eM2wmvqY;
   }

   public Item m$$RnC9ZVOaz4XbgjLgTbfd4orKswfxFX4mRkAzI6XyvOz01x9lZgdTp3TCEkZBCcHk7PIy1vxmqwDqN1vR4Q9NFCi44VUdqw3hP() {
      return this.m$$Q516AAr00gGuicMznh5QMbq5UToBoaO1Xde0EeriU4k3GOF3lDLdP1QASWyGcizRCqPt4M6zOrEUBcPHO8MyT8oT179g6dkvI;
   }

   // $VF: synthetic method
   private static MioEnum0319[] m$$x6Jt7LTDzJ6LyLMINyXigSB2oVGyuZZMdc0uATU8veo4tIaN8vqca9HcvWFJZqC9bU1MzgT1T4Hl7vqbD2QtMZdIwsxAnlhjg() {
      return new MioEnum0319[]{LADDER, VINE, SCAFFOLDING, ITEMFRAME};
   }
}
