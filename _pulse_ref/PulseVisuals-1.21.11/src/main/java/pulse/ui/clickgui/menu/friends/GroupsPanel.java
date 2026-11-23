package pulse.ui.clickgui.menu.friends;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.Pulse;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.BottomFadeElement;
import pulse.ui.clickgui.common.ScrollElement;
import pulse.ui.clickgui.menu.markers.MarkerSettings;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.services.tracker.v2.GroupManagerClient;
import pulse.services.tracker.v2.GroupMemberDto;
import pulse.services.tracker.v2.PartyHealthTracker;
import pulse.services.tracker.v2.RemoteTextureLoader;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class GroupsPanel {
   private static final float a = 4.0F;
   private static final float b = 8.0F;
   private static final float c = 8.0F;
   private static final float d = 9.5F;
   private static final float e = 8.0F;
   private static final int f = 2;
   private static final float g = 1.0F;
   private static final float h = 2.0F;
   private CloudFriendItemElement i;
   private final List<CloudFriendItemElement> j = new ArrayList<>();
   private long k = -1L;
   private final ScrollElement l = new ScrollElement(2.0F, 20.0F);
   private final BottomFadeElement m;
   private BiConsumer<CloudFriendEntry, CloudFriendItemElement.ProfileOpenContext> n;
   private float o;
   private float p;
   private float q;
   private float r;

   public GroupsPanel() {
      this.l.b(10.0F);
      this.l.a(ClickGuiColors.b);
      this.l.b(ClickGuiColors.d);
      this.m = new BottomFadeElement(25, 5.0F, 9.0F);
   }

   public void a(BiConsumer<CloudFriendEntry, CloudFriendItemElement.ProfileOpenContext> var1) {
      this.n = var1;
      if (this.i != null) {
         this.i.a(var1);
      }

      for (CloudFriendItemElement var3 : this.j) {
         var3.a(var1);
      }
   }

   public void a(CloudFriendEntry var1) {
      if (var1 == null) {
         this.i = null;
      } else {
         this.i = new CloudFriendItemElement(var1, false, CloudFriendItemElement.PillMode.b, true);
         this.i.a(this.n);
      }
   }

   @Compile
   public void b(CloudFriendEntry var1) {
      CloudFriendItemElement item = new CloudFriendItemElement(var1, false, CloudFriendItemElement.PillMode.c, true);
      item.a(this.n);
      this.j.add(item);
   }

   public boolean a() {
      return this.i != null;
   }

   private void c() {
      GroupManagerClient var1 = GroupManagerClient.a();
      long var2 = var1.b();
      if (var2 != this.k) {
         this.k = var2;
         this.i = null;
         this.j.clear();
         if (var1.c()) {
            int var4 = var1.h();

            for (GroupMemberDto var6 : var1.d()) {
               CloudFriendEntry.Status var7 = "online".equals(var6.e()) ? CloudFriendEntry.Status.a : CloudFriendEntry.Status.b;
               String var8 = var6.c() != null ? var6.c() : (var6.b() != null ? var6.b() : "?");
               String var9 = var6.b() != null ? var6.b() : var8;
               CloudFriendEntry var10 = new CloudFriendEntry(var6.a(), var8, var9, var7, var6.f());
               var10.a(var6.d());
               var10.b(var6.g());
               var10.c(var6.h());
               var10.a(var6.i());
               if (var6.g() != null) {
                  RemoteTextureLoader.a(var6.g());
               }

               if (var6.h() != null) {
                  RemoteTextureLoader.a(var6.h());
               }

               if (var6.a() == var4) {
                  this.i = new CloudFriendItemElement(var10, false, CloudFriendItemElement.PillMode.b, true);
                  this.i.a(this.n);
               } else {
                  CloudFriendItemElement var11 = new CloudFriendItemElement(var10, false, CloudFriendItemElement.PillMode.c, true);
                  var11.a(this.n);
                  this.j.add(var11);
               }
            }
         }
      }
   }

   public List<CloudFriendItemElement> b() {
      return this.j;
   }

   private void d() {
      if (GroupManagerClient.a().c()) {
         int var1 = Pulse.n() != null ? Pulse.n().f() : -1;
         PartyHealthTracker var2 = PartyHealthTracker.a();
         if (this.i != null) {
            this.a(this.i.a(), var1, var2);
         }

         for (CloudFriendItemElement var4 : this.j) {
            this.a(var4.a(), var1, var2);
         }
      }
   }

   private void a(CloudFriendEntry var1, int var2, PartyHealthTracker var3) {
      if (MarkerSettings.j() && var1.j() != var2) {
         PartyHealthTracker.Health var4 = var3.a(var1.j(), var1.k());
         if (var4 != null) {
            var1.a(var4.hp(), var4.maxHp(), var4.absorption());
         } else {
            var1.e();
         }
      } else {
         var1.e();
      }
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9) {
      this.c();
      this.d();
      this.o = var3;
      this.p = var4;
      this.q = var5;
      this.r = var6;
      this.l.a();
      byte var10 = 8;
      var2.a().a(var3, var4 + var10 / 2.0F, var5, var6 - var10, var1);
      FontRenderer var11 = Fonts.b[14];
      Color var12 = ClickGuiColors.a;
      float var13 = var3 + 1.0F;
      float var14 = var5 - 2.0F;
      if (this.i == null && this.j.isEmpty()) {
         this.a(var1, var3, var4, var5, var6);
         var2.a().a(var1);
         this.m.a(var1, var2, var3, var4 + 1.5F, var5, var6, var9);
      } else {
         float var15 = var4 + 4.0F - this.l.b();
         if (this.i != null) {
            String var16 = "Лидер группы";
            var11.a(var16, var13, var15, var12, var1);
            var15 += var11.b(var16) / 2.0F + 8.0F;
            this.i.a(var1, var2, var13, var15, var14, var7, var8, var9);
            var15 += this.i.b() + 8.0F;
         }

         if (!this.j.isEmpty()) {
            String var26 = "Участники группы";
            var11.a(var26, var13, var15, var12, var1);
            var15 += var11.b(var26) / 2.0F + 8.0F;
            float var17 = (var14 - 9.5F) / 2.0F;
            float var18 = var13;
            float var19 = var13 + var17 + 9.5F;
            float var20 = var15;
            float var21 = var15;

            for (int var22 = 0; var22 < this.j.size(); var22++) {
               CloudFriendItemElement var23 = this.j.get(var22);
               if (var22 % 2 == 0) {
                  var23.a(var1, var2, var18, var20, var17, var7, var8, var9);
                  var20 += var23.b() + 8.0F;
               } else {
                  var23.a(var1, var2, var19, var21, var17, var7, var8, var9);
                  var21 += var23.b() + 8.0F;
               }
            }
         }

         var2.a().a(var1);
         float var27 = this.e();
         if (var27 > var6) {
            float var28 = var3 + var5 + 18.0F;
            this.l.a(var1, var2, var28, var4 + 4.0F, var6 - 4.0F, var27, var6 - 4.0F, var7, var8, false);
         }

         this.m.a(var1, var2, var3, var4 + 1.5F, var5, var6, var9);
      }
   }

   private void a(MatrixStack var1, float var2, float var3, float var4, float var5) {
      FontRenderer var6 = Fonts.b[24];
      FontRenderer var7 = Fonts.a[15];
      String var8 = "У тебя пока-что нету группы :(";
      String var9 = "Пригласи друга в группу из вкладки «Облачные»";
      float var10 = var6.a(var8);
      float var11 = var7.a(var9);
      float var12 = var2 + (var4 - var10) / 2.0F;
      float var13 = var3 + var5 / 2.0F - 20.0F;
      float var14 = var2 + (var4 - var11) / 2.0F;
      float var15 = var13 + 15.0F;
      var6.a(var8, var12, var13, ClickGuiColors.a, var1);
      var7.a(var9, var14, var15, ClickGuiColors.b, var1);
   }

   private float e() {
      FontRenderer var1 = Fonts.b[14];
      float var2 = 0.0F;
      if (this.i != null) {
         var2 += var1.b("Лидер группы") / 2.0F + 8.0F;
         var2 += this.i.b() + 8.0F;
      }

      if (!this.j.isEmpty()) {
         var2 += var1.b("Участники группы") / 2.0F + 8.0F;
         float var3 = 0.0F;
         float var4 = 0.0F;

         for (int var5 = 0; var5 < this.j.size(); var5++) {
            float var6 = this.j.get(var5).b() + 8.0F;
            if (var5 % 2 == 0) {
               var3 += var6;
            } else {
               var4 += var6;
            }
         }

         var2 += Math.max(var3, var4) - 8.0F;
      }

      return var2;
   }

   public boolean a(float var1, float var2, float var3, float var4, int var5, int var6, int var7) {
      if (!MouseUtil.a(var1, var2, var3, var4, (double)var5, (double)var6)) {
         return false;
      } else {
         if (var7 == 0) {
            float var8 = var1 + var3 + 18.0F;
            float var9 = this.e();
            if (var9 > var4 && this.l.a(var8, var2 + 4.0F, var4 - 4.0F, var9, var4 - 4.0F, var5, var6)) {
               return true;
            }
         }

         if (this.i != null && this.i.a(var5, var6, var7)) {
            return true;
         } else {
            for (CloudFriendItemElement var11 : this.j) {
               if (var11.a(var5, var6, var7)) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public void a(int var1, int var2) {
      this.l.d();
   }

   public void a(int var1, int var2, double var3, double var5) {
      if (this.l.c()) {
         float var7 = this.e();
         float var8 = this.r - 4.0F;
         this.l.a(var2, var7, var8);
      }
   }

   public void a(float var1, int var2, int var3) {
      if (MouseUtil.a(this.o, this.p, this.q, this.r, (double)var2, (double)var3)) {
         float var4 = this.e();
         float var5 = this.r - 4.0F;
         this.l.a(var1, var4, var5);
      }
   }

   static {
      NativeMethodLookup.lookup(GroupsPanel.class, 17);
   }
}
