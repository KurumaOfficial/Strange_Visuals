package me.mioclient;

import java.util.LinkedList;
import net.minecraft.util.crash.CrashException;

public final class MioType0554 extends LinkedList {
   private final int m$$zl3scvBdjxox9kgakU7GHZUSWJdGbGb8VHS8nFBLbmprBC7BRWHKq4RLn3Z1ANDY4j7Id7A4fjjkJYcGAQrisoc0XWkxwUQ59;

   @Override
   public boolean add(Object var1) {
      MioType0554 var2 = this;
      if (var2.size() >= this.m$$zl3scvBdjxox9kgakU7GHZUSWJdGbGb8VHS8nFBLbmprBC7BRWHKq4RLn3Z1ANDY4j7Id7A4fjjkJYcGAQrisoc0XWkxwUQ59) {
         MioType0554 var3 = this;
         var3.removeFirst();
      }

      Object var5 = var1;
      MioType0554 var4 = this;
      return var4.contains(var5) ? false : super.add(var1);
   }

   public MioType0554(int var1) {
      this.m$$zl3scvBdjxox9kgakU7GHZUSWJdGbGb8VHS8nFBLbmprBC7BRWHKq4RLn3Z1ANDY4j7Id7A4fjjkJYcGAQrisoc0XWkxwUQ59 = var1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
