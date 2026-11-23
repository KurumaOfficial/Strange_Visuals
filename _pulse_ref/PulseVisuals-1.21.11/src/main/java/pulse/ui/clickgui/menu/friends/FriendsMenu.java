package pulse.ui.clickgui.menu.friends;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.Pulse;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.ClickGuiScreen;
import pulse.ui.clickgui.Menu;
import pulse.ui.clickgui.MenuType;
import pulse.ui.clickgui.common.BottomFadeElement;
import pulse.ui.clickgui.common.TabsElement;
import pulse.ui.clickgui.common.provider.TabsProvider;
import pulse.core.api.IMinecraft;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.services.tracker.v2.CloudFriendsCache;
import pulse.services.tracker.v2.RealtimeSyncServiceV2;
import pulse.utils.input.MouseUtil;
import pulse.services.accounts.UserInfo;

@Environment(EnvType.CLIENT)
public class FriendsMenu implements TabsProvider, Menu {
   private static final String[] a = new String[]{"Облачные", "Локальные", "Группы"};
   private static final int b = 0;
   private static final int c = 1;
   private static final int d = 2;
   private static final int e = 3;
   private float f;
   private float g;
   private float h;
   private float i;
   private static final float j = 48.0F;
   private static final float k = 19.0F;
   private final TabsElement l;
   private final CloudFriendsListPanel m;
   private final FriendsListPanel n;
   private final GroupsPanel o;
   private final FriendsSettingsPanel p;
   private final FriendProfileOverlay q;
   private final BottomFadeElement r;
   private int s = 0;
   private int t;
   private int u;

   public FriendsMenu() {
      this.l = new TabsElement(this);
      this.m = new CloudFriendsListPanel();
      this.n = new FriendsListPanel();
      this.o = new GroupsPanel();
      this.p = new FriendsSettingsPanel();
      this.q = new FriendProfileOverlay();
      this.r = new BottomFadeElement(25, 10.0F, 7.5F);
      this.r.c(5.5F);
      this.m.a((var1, var2) -> this.a(var1, FriendProfileOverlay.Mode.a, var2));
      this.o.a((var1, var2) -> {
         FriendProfileOverlay.Mode var3;
         if (this.a(var1)) {
            var3 = FriendProfileOverlay.Mode.d;
         } else if (this.b(var1)) {
            var3 = FriendProfileOverlay.Mode.c;
         } else {
            var3 = FriendProfileOverlay.Mode.b;
         }

         this.a(var1, var3, var2);
      });
   }

   private boolean a(CloudFriendEntry var1) {
      UserInfo var2 = Pulse.n();
      return var2 != null && var1.j() == var2.f();
   }

   private boolean b(CloudFriendEntry var1) {
      return var1.j() == 0 ? false : CloudFriendsCache.a().a(var1.j()) == null;
   }

   private void a(CloudFriendEntry var1, FriendProfileOverlay.Mode var2, CloudFriendItemElement.ProfileOpenContext var3) {
      float var4 = IMinecraft.u().getWidth() / 2.0F;
      float var5 = IMinecraft.u().getHeight() / 2.0F;
      RealtimeSyncServiceV2 var6 = RealtimeSyncServiceV2.L();
      this.q.a(var3x -> {
         if (var3x.j() != 0) {
            if (var2 == FriendProfileOverlay.Mode.a) {
               var6.b(var3x.j());
            } else if (var2 == FriendProfileOverlay.Mode.b) {
               if (this.a(var3x)) {
                  var6.A();
               } else {
                  var6.d(var3x.j());
               }
            } else if (var2 == FriendProfileOverlay.Mode.c) {
               var6.d(var3x.j());
            } else if (var2 == FriendProfileOverlay.Mode.d) {
               var6.A();
            }
         }
      });
      this.q.b(var2x -> {
         if (var2x.j() != 0) {
            if (var2 == FriendProfileOverlay.Mode.a) {
               var6.c(var2x.j());
            } else if (var2 == FriendProfileOverlay.Mode.c) {
               var6.a(var2x.j());
            }
         }
      });
      this.q.a(var1, var2, var3.a, var3.b, var4, var5);
   }

   @Override
   public String[] c() {
      return a;
   }

   @Override
   public int d() {
      return this.s;
   }

   @Override
   public void a(int var1) {
      if (var1 >= 0 && (var1 < a.length || var1 == 3)) {
         if (this.s != var1) {
            if (this.q.b()) {
               this.q.a();
            }

            if (this.s == 3) {
               this.p.c();
            }

            this.s = var1;
         }
      }
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6) {
      this.t = var5;
      this.u = var6;
      this.l.a(var1, var2, var3, var4, var5, var6);
      float var7 = ClickGuiScreen.e();
      float var8 = ClickGuiScreen.f();
      float var9 = var3 + 19.0F;
      float var10 = var4 + 48.0F;
      float var11 = var7 - 38.0F;
      float var12 = var8 - 48.0F - 9.5F;
      this.a(var1, var3, var4, var7, var5, var6);
      switch (this.s) {
         case 0:
            this.m.a(var1, var2, var9, var10, var11, var12 - 8.0F, var5, var6, 1.0F);
            break;
         case 1:
            this.n.a(var1, var2, var9, var10, var11, var12 - 8.0F, var5, var6, 1.0F);
            break;
         case 2:
            this.o.a(var1, var2, var9, var10, var11, var12 - 8.0F, var5, var6, 1.0F);
            break;
         case 3:
            this.p.a(var1, var2, var3, var4, var5, var6);
      }

      this.r.a(var1, var2, var3, var4, var5, var6);
   }

   private void a(MatrixStack var1, float var2, float var3, float var4, int var5, int var6) {
      FontRenderer var7 = Fonts.b[14];
      String var8 = "Настройки";
      float var9 = var7.a(var8);
      float var10 = 7.0F;
      this.f = var2 + var4 - 19.0F - var9;
      this.g = var3 + 19.0F;
      this.h = var9;
      this.i = var10;
      boolean var11 = this.s == 3;
      boolean var12 = MouseUtil.a(this.f, this.g, var9, var10, (double)var5, (double)var6);
      Color var13 = var11 ? ClickGuiColors.aa : (var12 ? ClickGuiColors.N : ClickGuiColors.b);
      var7.a(var8, this.f, this.g, var13, var1);
      if (var12) {
         MouseUtil.g();
      }
   }

   public void a(MatrixStack var1, Render var2) {
      if (this.s == 3) {
         this.p.a(var1, var2, this.t, this.u);
      }

      this.q.a(var1, var2, this.t, this.u);
   }

   public boolean e() {
      return this.q.b() || this.s == 3 && this.p.b();
   }

   @Override
   public void a(float var1, float var2, int var3, int var4) {
      if (this.q.b()) {
         this.q.a(var3, var4, 0);
      } else if (MouseUtil.a(this.f, this.g, this.h, this.i, (double)var3, (double)var4)) {
         this.a(3);
      } else {
         this.l.a(var1, var2, var3, var4);
         float var5 = ClickGuiScreen.e();
         float var6 = ClickGuiScreen.f();
         float var7 = var1 + 19.0F;
         float var8 = var2 + 48.0F;
         float var9 = var5 - 38.0F;
         float var10 = var6 - 48.0F - 9.5F - 8.0F;
         switch (this.s) {
            case 0:
               this.m.a(var7, var8, var9, var10, var3, var4, 0);
               break;
            case 1:
               this.n.a(var7, var8, var9, var10, var3, var4);
               break;
            case 2:
               this.o.a(var7, var8, var9, var10, var3, var4, 0);
               break;
            case 3:
               this.p.a(var1, var2, var3, var4);
         }
      }
   }

   @Override
   public void b(float var1, float var2, int var3, int var4) {
      if (this.q.b()) {
         this.q.a(var3, var4, 1);
      } else {
         float var5 = ClickGuiScreen.e();
         float var6 = ClickGuiScreen.f();
         float var7 = var1 + 19.0F;
         float var8 = var2 + 48.0F;
         float var9 = var5 - 38.0F;
         float var10 = var6 - 48.0F - 9.5F - 8.0F;
         switch (this.s) {
            case 0:
               this.m.a(var7, var8, var9, var10, var3, var4, 1);
            case 1:
            default:
               break;
            case 2:
               this.o.a(var7, var8, var9, var10, var3, var4, 1);
               break;
            case 3:
               this.p.b(var1, var2, var3, var4);
         }
      }
   }

   @Override
   public void c(float var1, float var2, int var3, int var4) {
      switch (this.s) {
         case 0:
            this.m.a(var3, var4);
            break;
         case 1:
            this.n.a(var3, var4);
            break;
         case 2:
            this.o.a(var3, var4);
            break;
         case 3:
            this.p.c(var1, var2, var3, var4);
      }
   }

   @Override
   public void a(float var1, float var2, int var3, int var4, double var5, double var7) {
      switch (this.s) {
         case 0:
            this.m.a(var3, var4, var5, var7);
            break;
         case 1:
            this.n.a(var3, var4, var5, var7);
            break;
         case 2:
            this.o.a(var3, var4, var5, var7);
            break;
         case 3:
            this.p.a(var1, var2, var3, var4, var5, var7);
      }
   }

   @Override
   public void a(float var1) {
      switch (this.s) {
         case 0:
            this.m.a(var1, this.t, this.u);
            break;
         case 1:
            this.n.a(var1, this.t, this.u);
            break;
         case 2:
            this.o.a(var1, this.t, this.u);
            break;
         case 3:
            this.p.a(var1);
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      switch (this.s) {
         case 0:
            return this.m.a(var1, var2, var3);
         case 1:
            return this.n.a(var1, var2, var3);
         case 2:
         default:
            return false;
         case 3:
            return this.p.a(var1, var2, var3);
      }
   }

   @Override
   public boolean b() {
      switch (this.s) {
         case 0:
            return this.m.b();
         case 1:
            return this.n.c();
         case 2:
         default:
            return false;
         case 3:
            return this.p.b();
      }
   }

   public boolean a(char var1, int var2) {
      switch (this.s) {
         case 0:
            return this.m.a(var1, var2);
         case 1:
            return this.n.a(var1, var2);
         default:
            return false;
      }
   }

   @Override
   public MenuType a() {
      return MenuType.c;
   }

   public FriendsListPanel f() {
      return this.n;
   }
}
