package pulse.ui.clickgui.menu.friends;

import java.util.function.Predicate;

public final class FriendsListPanel$$Lambda$11 implements Predicate {
   private final String c0;

   public FriendsListPanel$$Lambda$11(String var1) {
      this.c0 = var1;
   }

   @Override
   public boolean test(Object var1) {
      return FriendsListPanel.a(this.c0, (FriendEntry)var1);
   }
}
