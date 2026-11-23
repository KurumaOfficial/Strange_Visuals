package pulse.ui.clickgui.menu.friends;

import java.util.function.Consumer;

public final class FriendsListPanel$$Lambda$10 implements Consumer {
   private final FriendsListPanel c0;

   public FriendsListPanel$$Lambda$10(FriendsListPanel var1) {
      this.c0 = var1;
   }

   @Override
   public void accept(Object var1) {
      this.c0.b((FriendEntry)var1);
   }
}
