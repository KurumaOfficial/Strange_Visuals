package pulse.ui.clickgui.invmanager;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;
import org.joml.Quaternionf;
import org.lwjgl.glfw.GLFW;
import pulse.Pulse;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.keybind.HoverAnim;
import pulse.ui.clickgui.keybind.KbColors;
import pulse.ui.clickgui.keybind.KbUtil;
import pulse.ui.clickgui.keybind.WelcomeElement;
import pulse.ui.clickgui.keybind.WelcomeState;
import pulse.core.handler.HandlerRegistry;
import pulse.core.handler.impl.InventoryBuilderHandler;
import pulse.features.modules.hud.HudRenderContext;
import pulse.core.api.IMinecraft;
import pulse.features.modules.utilities.inventory.InventoryStore;
import pulse.utils.render.AlphaFramebuffer;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.core.Renderer2D;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.input.MouseUtil;
import pulse.utils.render.ScaleUtils;
import pulse.utils.render.TextureRegistry;
import pulse.utils.math.Vec2i;

@Environment(EnvType.CLIENT)
public class InventoryManagerScreen extends Screen implements IMinecraft {
   private static final float a = 8.0F;
   private static final float b = 16.0F;
   private static final float c = 260.0F;
   private static final float f = 6.0F;
   private static final float g = 28.0F;
   private static final float h = 86.0F;
   private static final float i = 70.0F;
   private static final float j = 16.0F;
   private static final float k = 8.0F;
   private static final double l = 2.400001144656565;
   private static final float m = 19.0F;
   private static final float n = 24.0F;
   private static final float o = 4.0F;
   private static final int p = 4;
   private static final float q = 108.0F;
   private static final float r = 12.0F;
   private static final float s = 167.0F;
   private static final float t = 16.0F;
   private static final float u = 12.0F;
   private static final float v = 12.0F;
   private static final float w = 12.0F;
   private static final float x = 40.0F;
   private static final float y = 18.0F;
   private static final float z = 1.0F;
   private static final float A = 170.0F;
   private static final float B = 186.0F;
   private static final float C = 452.0F;
   private final Screen D;
   private final Animation E = new Animation();
   private final Animation F = new Animation();
   private float G;
   private final InvTextInput H = new InvTextInput("Название инвентаря");
   private final WelcomeElement I = new WelcomeElement(
      "Добро пожаловать в раздел \"Менеджер инвентарей\"",
      "Сохраняйте свои инвентари и собирайте их заново по подсказкам: загруженный шаблон подсвечивает в открытом инвентаре призрачные иконки предметов, которые ещё не на месте. Полный контроль над вашим сетапом вместе с Pulse Visuals <3",
      "\ue92e",
      WelcomeState::b,
      WelcomeState::d
   );
   private List<InventoryStore.Entry> J = List.of();
   private final HoverAnim K = new HoverAnim();
   private final HoverAnim L = new HoverAnim();
   private final HoverAnim M = new HoverAnim();
   private final HoverAnim N = new HoverAnim();
   private final HoverAnim O = new HoverAnim(0.25);
   private String P = "";
   private final Animation Q = new Animation();
   private final Animation R = new Animation();
   private final Map<String, HoverAnim> S = new HashMap<>();
   private final Map<String, HoverAnim> T = new HashMap<>();
   private final Map<String, HoverAnim> U = new HashMap<>();
   private final Map<String, HoverAnim> V = new HashMap<>();
   private final Map<String, Animation> W = new HashMap<>();
   private final Map<String, HoverAnim> X = new HashMap<>();
   private String Y;
   private long Z;
   private static final float aa = 128.0F;
   private static final float ab = 8.0F;
   private static final float ac = 16.0F;
   private String ad;
   private boolean ae;
   private float af;
   private float ag;
   private float ah;
   private float ai;
   private float aj;
   private final Animation ak = new Animation();
   private final Animation al = new Animation();
   private final HoverAnim am = new HoverAnim();
   private final HoverAnim an = new HoverAnim();
   private static final float ao = 144.0F;
   private static final float ap = 8.0F;
   private static final float aq = 18.0F;
   private static final float ar = 16.0F;
   private String as;
   private boolean at;
   private float au;
   private float av;
   private float aw;
   private float ax;
   private float ay;
   private final Animation az = new Animation();
   private final Animation aA = new Animation();
   private final InvTextInput aB = new InvTextInput("Новое имя");
   private final HoverAnim aC = new HoverAnim();
   private final HoverAnim aD = new HoverAnim();
   private final HoverAnim aE = new HoverAnim();
   private final Map<String, Map<Integer, ItemStack>> aF = new HashMap<>();
   private String aG;
   private final Animation aH = new Animation();
   private String aI;
   private final List<InventoryManagerScreen.PendingIcon> aJ = new ArrayList<>();
   private int aK;
   private int aL;
   private MatrixStack aM = new MatrixStack();
   private float aN;
   private float aO;
   private float aP;
   private float aQ;
   private float aR;

   public InventoryManagerScreen() {
      this(null);
   }

   public InventoryManagerScreen(Screen var1) {
      super(Text.literal("Inventory Manager"));
      this.D = var1;
   }

   @Override
   protected void init() {
      super.init();
      this.a();
      this.E.d(0.0);
      this.E.a(1.0, 0.19999997771610883, Easings.n);
   }

   private void a() {
      this.J = InventoryStore.a();
      this.aF.clear();
      this.S.keySet().removeIf(var1 -> this.J.stream().noneMatch(var1x -> var1x.a.equals(var1)));
      this.T.keySet().removeIf(var1 -> this.J.stream().noneMatch(var1x -> var1x.a.equals(var1)));
      this.U.keySet().removeIf(var1 -> this.J.stream().noneMatch(var1x -> var1x.a.equals(var1)));
      this.V.keySet().removeIf(var1 -> this.J.stream().noneMatch(var1x -> var1x.a.equals(var1)));
      this.X.keySet().removeIf(var1 -> this.J.stream().noneMatch(var1x -> var1x.a.equals(var1)));
      if (this.aG != null && this.J.stream().noneMatch(var1 -> var1.a.equals(this.aG))) {
         this.aG = null;
      }
   }

   private InventoryBuilderHandler b() {
      return HandlerRegistry.l;
   }

   private void a(String var1) {
      if (var1 != null && !var1.equals(this.aG)) {
         this.aG = var1;
         this.aH.d(0.0);
         this.aH.a(1.0, 0.25, Easings.h);
      }
   }

   private Map<Integer, ItemStack> c() {
      return this.aG == null ? null : this.aF.computeIfAbsent(this.aG, var0 -> {
         var var1 = InventoryStore.d(var0);
         return var1 != null ? var1 : Map.of();
      });
   }

   private void d() {
      this.aN = IMinecraft.u().getWidth() / 2.0F;
      this.aO = IMinecraft.u().getHeight() / 2.0F;
      float var1 = 195.0F;
      this.aP = this.aN / 2.0F - 226.0F;
      this.aQ = this.aO / 2.0F - var1 / 2.0F + 28.0F;
      this.aR = this.aP + 260.0F + 6.0F;
   }

   private float e() {
      return this.aQ - 28.0F;
   }

   private float f() {
      return this.aQ + 8.0F;
   }

   private float g() {
      return this.f() + 19.0F + 6.0F;
   }

   private float h() {
      return this.g() + 108.0F + 6.0F;
   }

   private float i() {
      return this.aP + 260.0F - 86.0F + 8.0F;
   }

   private float j() {
      return this.e() + 1.0F + 6.0F;
   }

   private boolean k() {
      return d.player != null && this.l() && !InventoryStore.a(this.H.b()).isEmpty();
   }

   private boolean l() {
      if (d.player == null) {
         return false;
      } else {
         PlayerInventory var1 = d.player.getInventory();

         for (int var2 = 0; var2 < var1.size(); var2++) {
            if (!var1.getStack(var2).isEmpty()) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean m() {
      return this.ad != null && !this.ae;
   }

   private float n() {
      float var1 = this.J.size() * 24.0F + Math.max(0, this.J.size() - 1) * 4.0F;
      return Math.max(0.0F, var1 - 108.0F);
   }

   private static String a(int var0, String var1, String var2, String var3) {
      int var4 = var0 % 10;
      int var5 = var0 % 100;
      if (var4 == 1 && var5 != 11) {
         return var1;
      } else {
         return var4 < 2 || var4 > 4 || var5 >= 12 && var5 <= 14 ? var3 : var2;
      }
   }

   private static String a(FontRenderer var0, String var1, float var2) {
      if (var0.a(var1) <= var2) {
         return var1;
      } else {
         String var3 = "…";

         for (int var4 = var1.length() - 1; var4 > 0; var4--) {
            String var5 = var1.substring(0, var4) + var3;
            if (var0.a(var5) <= var2) {
               return var5;
            }
         }

         return var3;
      }
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public void a(int var1, int var2, float var3) {
      this.a(var1, var2, var3, -1.0F);
   }

   public void a(int var1, int var2, float var3, float var4) {
      if (!this.aM.isEmpty()) {
         this.aM = new MatrixStack();
      }

      this.aM.loadIdentity();
      ScaleUtils.a(2.0);
      Vec2i var5 = ScaleUtils.a((double)var1, (double)var2);
      boolean var6 = this.m() || this.v();
      this.aK = var6 ? -10000 : var5.a();
      this.aL = var6 ? -10000 : var5.b();
      this.d();
      this.E.a();
      float var7 = var4 >= 0.0F ? var4 : (float)this.E.j();
      Render var8 = Pulse.l().p();
      Renderer2D var9 = Pulse.l().o();
      int var10 = IMinecraft.u().getFramebufferWidth();
      int var11 = IMinecraft.u().getFramebufferHeight();
      KbUtil.a();
      this.aJ.clear();
      this.aI = null;
      this.al.a();
      if (var6 && this.al.j() < 1.0 && this.al.d()) {
         this.al.a(1.0, 0.19999997771610883, Easings.h);
      } else if (!var6 && this.al.j() > 0.0 && this.al.d()) {
         this.al.a(0.0, 0.19999997771610883, Easings.h);
      }

      float var13 = (float)this.al.j();

      try {
         var9.a(var10, var11);

         try {
            var9.b(2.0F, 2.0F);

            try {
               AlphaFramebuffer.a(0.0F, 0.0F, this.aN, this.aO);
               Identifier var14 = TextureRegistry.a("shadow");
               var8.a(var14, 0.0F, 0.0F, this.aN, this.aO, Color.WHITE, this.aM);
               this.a(this.aM, var8);
               this.b(this.aM, var8);
               KbUtil.a(this.aM, var8, this.aP, this.aQ, 260.0F, 167.0F, 16.0F, KbColors.a, false, true, false, false);
               this.c(this.aM, var8);
               this.d(this.aM, var8);
               this.e(this.aM, var8);
               this.f(this.aM, var8);
               this.I.a(this.aM, var8, this.aN / 2.0F, this.aQ + 167.0F + 40.0F, this.aK, this.aL, !var6);
               var9.a();
            } finally {
               var9.h();
            }

            AlphaFramebuffer.a(var8, var7, this.aM);
         } finally {
            var9.c();
         }
      } catch (Throwable var46) {
         var46.printStackTrace();
      }

      ScaleUtils.a();
      this.aH.a();
      float var50 = var7 * (float)this.aH.j();
      DrawContext var15 = HudRenderContext.a();
      if (var15 != null) {
         for (InventoryManagerScreen.PendingIcon var17 : this.aJ) {
            this.a(var15, var17.a, var17.b, var17.c, var50);
         }

         HudRenderContext.c();
      }

      boolean var51 = this.ad != null || this.as != null || var13 > 0.01F;
      if (var51) {
         ScaleUtils.a(2.0);

         try {
            var9.a(var10, var11);

            try {
               var9.b(2.0F, 2.0F);

               try {
                  AlphaFramebuffer.a(0.0F, 0.0F, this.aN, this.aO);
                  if (var13 > 0.01F) {
                     var8.a(0.0F, 0.0F, this.aN, this.aO, new Color(0.0F, 0.0F, 0.0F, var13 * 0.3137255F), this.aM);
                  }

                  this.a(this.aM, var8, var5.a(), var5.b());
                  this.b(this.aM, var8, var5.a(), var5.b());
                  var9.a();
               } finally {
                  var9.h();
               }

               AlphaFramebuffer.a(var8, var7, this.aM);
            } finally {
               var9.c();
            }
         } catch (Throwable var49) {
            var49.printStackTrace();
         }

         ScaleUtils.a();
      }

      KbUtil.b();
   }

   private void a(MatrixStack var1, Render var2) {
      FontRenderer var3 = Fonts.d[16];
      FontRenderer var4 = Fonts.b[16];
      float var5 = this.e() - 16.0F;
      float var6 = this.K.a(this.a((double)this.aK, (double)this.aL));
      KbUtil.a(var6 > 0.5F);
      Color var7 = KbUtil.a(KbColors.e, KbColors.f, var6);
      float var8 = KbUtil.a(var3, "\ue92a");
      var3.a("\ue92a", this.aP, var5 - var8 / 2.0F, var7, var1);
      var4.a("Назад", this.aP + var3.a("\ue92a") + 4.0F, var5 - KbUtil.a(var4) / 2.0F, var7, var1);
   }

   private boolean a(double var1, double var3) {
      FontRenderer var5 = Fonts.d[16];
      FontRenderer var6 = Fonts.b[16];
      float var7 = var5.a("\ue92a") + 4.0F + var6.a("Назад");
      return KbUtil.a(var1, var3, this.aP, this.e() - 16.0F - 8.0F, var7, 16.0F);
   }

   private void b(MatrixStack var1, Render var2) {
      float var3 = this.e();
      float var4 = var3 + 14.0F;
      FontRenderer var5 = Fonts.d[24];
      FontRenderer var6 = Fonts.b[24];
      float var7 = KbUtil.a(var5, "\ue92e");
      var5.a("\ue92e", this.aP + 8.0F, var4 - var7 / 2.0F, KbColors.e, var1);
      var6.a("Менеджер инвентарей", this.aP + 8.0F + var5.a("\ue92e") + 4.0F, var4 - KbUtil.a(var6, "Менеджер инвентарей") / 2.0F, KbColors.f, var1);
      FontRenderer var8 = Fonts.a[12];
      String var9 = this.J.size() + " " + a(this.J.size(), "сохранение", "сохранения", "сохранений");
      var8.a(var9, this.aP + 452.0F - 8.0F - var8.a(var9), var4 - KbUtil.a(var8) / 2.0F, KbColors.e, var1);
      float var10 = this.aP + 260.0F - 86.0F;
      float var11 = var3 + 1.0F;
      KbUtil.a(var1, var2, var10, var11, 86.0F, 28.0F, 16.0F, KbColors.a, false, false, true, true);
      Identifier var12 = TextureRegistry.a("vec_rad");
      float var13 = var10 - 8.0F + 1.0F;
      float var14 = var11 + 28.0F - 8.0F;
      float var15 = var13 + 4.0F;
      float var16 = var14 + 4.0F;
      var1.push();
      var1.translate(var15, var16, 0.0F);
      var1.multiply(new Quaternionf().rotationZ((float)Math.toRadians(180.0)));
      var1.translate(-var15, -var16, 0.0F);
      var2.a(var12, var13, var14, 8.0F, 8.0F, Color.WHITE, var1);
      var1.pop();
      float var17 = this.i();
      float var18 = this.j();
      boolean var19 = this.k();
      float var20 = this.M.a(var19 && KbUtil.a(this.aK, this.aL, var17, var18, 70.0F, 16.0F));
      KbUtil.a(var20 > 0.5F && var19);
      float var21 = var19 ? 1.0F : 0.4F;
      Color var22 = KbUtil.a(KbColors.d, new Color(125, 98, 240), var20);
      var2.a(var17, var18, 70.0F, 16.0F, 8.0F, KbUtil.a(var22, var21), var1);
      var2.b(var17, var18, 70.0F, 16.0F, 8.0F, 0.5F, KbUtil.a(KbColors.f, 0.12F * var21), var1);
      this.R.a();
      if (this.R.d()) {
         this.R.d(0.0);
         this.R.a(1.0, 2.400001144656565, Easings.f);
      }

      if (var19) {
         KbUtil.a(var1, var2, var17, var18, 70.0F, 16.0F, 8.0F, (float)this.R.j(), KbColors.f, 0.39215687F);
      }

      this.Q.a();
      float var23 = (float)this.Q.j();
      if (var23 > 0.01F) {
         var2.a(var17, var18, 70.0F, 16.0F, 8.0F, new Color(255, 255, 255, (int)(var23 * 70.0F)), var1);
      }

      FontRenderer var24 = Fonts.d[16];
      FontRenderer var25 = Fonts.b[12];
      String var26 = "Сохранить";
      float var27 = var24.a("\ue929");
      float var28 = var27 + 2.0F + var25.a(var26);
      float var29 = var17 + (70.0F - var28) / 2.0F;
      float var30 = var18 + 8.0F;
      var24.a("\ue929", var29, var30 - KbUtil.a(var24, "\ue929") / 2.0F, KbUtil.a(KbColors.f, var21), var1);
      var25.a(var26, var29 + var27 + 2.0F, var30 - KbUtil.a(var25, var26) / 2.0F, KbUtil.a(KbColors.f, var21), var1);
   }

   private void c(MatrixStack var1, Render var2) {
      float var3 = this.f();
      float var4 = 244.0F;
      boolean var5 = KbUtil.a(this.aK, this.aL, this.aP + 8.0F, var3, var4, 19.0F);
      float var6 = this.L.a(var5 || this.H.a());
      KbUtil.a(var5);
      var2.a(this.aP + 8.0F, var3, var4, 19.0F, 8.0F, KbUtil.a(KbColors.c, KbColors.g, var6), var1);
      this.H.a(var1, var2, this.aP + 8.0F, var3, 19.0F, 1.0F);
   }

   private void d(MatrixStack var1, Render var2) {
      float var3 = this.g();
      float var4 = this.aP + 8.0F;
      float var5 = 244.0F;
      if (this.J.isEmpty()) {
         FontRenderer var12 = Fonts.a[12];
         String var13 = "Нет сохранённых инвентарей";
         var12.b(var13, this.aP + 130.0F, var3 + 54.0F - KbUtil.a(var12) / 2.0F, KbColors.e, var1);
      } else {
         float var6 = this.n();
         if (this.G > var6) {
            this.G = var6;
            this.F.d(var6);
         }

         this.F.a();
         float var7 = Math.max(0.0F, Math.min((float)this.F.j(), var6));
         boolean var8 = KbUtil.a(this.aK, this.aL, var4, var3, var5, 108.0F);
         var2.b(var4, var3, var5 + 4.0F, 108.0F, var1);

         for (int var9 = 0; var9 < this.J.size(); var9++) {
            float var10 = var3 + var9 * 28.0F - var7;
            if (!(var10 + 24.0F < var3) && !(var10 > var3 + 108.0F)) {
               this.a(var1, var2, this.J.get(var9), var4, var10, var5, var8);
            }
         }

         var2.a(var1);
         if (var6 > 0.0F) {
            float var14 = this.J.size() * 24.0F + (this.J.size() - 1) * 4.0F;
            float var15 = Math.max(8.0F, 108.0F * (108.0F / var14));
            float var11 = var3 + var7 / var6 * (108.0F - var15);
            var2.a(this.aP + 260.0F - 0.5F, var3, 1.0F, 108.0F, 1.0F, KbColors.g, var1);
            var2.a(this.aP + 260.0F - 1.0F, var11, 2.0F, var15, 2.0F, KbColors.k, var1);
         }
      }
   }

   private void a(MatrixStack var1, Render var2, InventoryStore.Entry var3, float var4, float var5, float var6, boolean var7) {
      boolean var8 = this.a(var3);
      boolean var9 = var7 && KbUtil.a(this.aK, this.aL, var4, var5, var6, 24.0F);
      if (var9) {
         this.aI = var3.a;
      }

      float var10 = this.S.computeIfAbsent(var3.a, var0 -> new HoverAnim()).a(var9);
      float var11 = this.X.computeIfAbsent(var3.a, var0 -> new HoverAnim(0.35000007824382917)).a(var8);
      Color var12 = KbUtil.a(KbColors.b, KbColors.c, var10);
      if (var11 > 0.01F) {
         Color var13 = KbUtil.a(var12, KbColors.d, var11);
         Color var14 = KbUtil.a(var12, KbColors.h, var11);
         float var15 = 8.0F / Math.max(1.0F, ScaleUtils.d());
         var2.a(var4, var5, var6, 24.0F, var15, var13, var14, var13, var14, var1);
      } else {
         var2.a(var4, var5, var6, 24.0F, 8.0F, var12, var1);
      }

      float var43 = var4 + var6 - 6.0F - 12.0F;
      float var44 = var5 + 6.0F;
      boolean var45 = var9 && KbUtil.a(this.aK, this.aL, var43, var44, 12.0F, 12.0F);
      float var16 = this.U.computeIfAbsent(var3.a, var0 -> new HoverAnim()).a(var45);
      KbUtil.a(var45);
      var2.a(var43, var44, 12.0F, 12.0F, 4.0F, KbUtil.a(KbColors.i, KbUtil.a(0.2F, 0.55F, var16)), var1);
      KbUtil.a(var1, (int)var43 + 6.0F, (int)var44 + 6.0F + 1.0F, KbUtil.a(Fonts.d[12], "\ue92b"), KbUtil.a(KbColors.i, KbColors.f, var16));
      float var17 = var43 - 4.0F - 12.0F;
      float var18 = var5 + 6.0F;
      boolean var19 = var9 && KbUtil.a(this.aK, this.aL, var17, var18, 12.0F, 12.0F);
      float var20 = this.V.computeIfAbsent(var3.a, var0 -> new HoverAnim()).a(var19);
      KbUtil.a(var19);
      var2.a(var17, var18, 12.0F, 12.0F, 4.0F, KbUtil.a(KbColors.g, KbUtil.a(0.45F, 0.85F, var20)), var1);
      FontRenderer var21 = Fonts.d[12];
      float var22 = var21.a("\ue909");
      float var23 = KbUtil.a(var21, "\ue909");
      var21.a("\ue909", var17 + (12.0F - var22) / 2.0F, var18 + (12.0F - var23) / 2.0F, KbUtil.a(KbColors.e, KbColors.f, var20), var1);
      FontRenderer var24 = Fonts.b[12];
      String var25 = var8 ? "Активен" : "Загрузить";
      float var26 = var24.a(var25) + 12.0F;
      float var27 = var17 - 6.0F - var26;
      float var28 = var5 + 6.0F;
      boolean var29 = var9 && KbUtil.a(this.aK, this.aL, var27, var28, var26, 12.0F);
      float var30 = this.T.computeIfAbsent(var3.a, var0 -> new HoverAnim()).a(var29);
      KbUtil.a(var29);
      Color var31 = var8 ? KbColors.d : KbUtil.a(KbColors.g, KbColors.d, var30);
      Color var32 = var8 ? KbColors.f : KbUtil.a(KbColors.e, KbColors.f, var30);
      var2.a(var27, var28, var26, 12.0F, 8.0F, var31, var1);
      Animation var33 = this.W.get(var3.a);
      if (var33 != null) {
         var33.a();
         float var34 = (float)var33.j();
         if (var34 > 0.01F) {
            var2.a(var27, var28, var26, 12.0F, 8.0F, new Color(255, 255, 255, (int)(var34 * 80.0F)), var1);
         }
      }

      var24.b(var25, var27 + var26 / 2.0F, var28 + (12.0F - KbUtil.a(var24, var25)) / 2.0F, var32, var1);
      FontRenderer var46 = Fonts.b[16];
      FontRenderer var35 = Fonts.a[12];
      float var36 = var4 + 6.0F;
      float var37 = var27 - 6.0F - var36;
      float var38 = KbUtil.a(var46);
      float var39 = var38 + 1.0F + KbUtil.a(var35);
      float var40 = var5 + (24.0F - var39) / 2.0F;
      var46.a(a(var46, var3.a, var37), var36, var40, KbColors.f, var1);
      String var41 = var3.b + " " + a(var3.b, "предмет", "предмета", "предметов");
      Color var42 = KbUtil.a(KbColors.e, KbUtil.a(KbColors.f, 0.7F), var11);
      var35.a(a(var35, var41, var37), var36, var40 + var38 + 1.0F, var42, var1);
   }

   private void e(MatrixStack var1, Render var2) {
      FontRenderer var3 = Fonts.a[12];
      float var4 = this.h();
      float var5 = var4 + (12.0F - KbUtil.a(var3)) / 2.0F;
      boolean var6 = this.b().f() && this.b().h() != null;
      if (var6) {
         this.P = this.b().h();
      }

      float var7 = this.O.a(var6);
      float var8 = var4 + 6.0F - 2.0F;
      var2.a(this.aP + 8.0F, var8, 4.0F, 4.0F, 4.0F, KbUtil.a(KbColors.e, KbColors.d, var7), var1);
      float var9 = this.aP + 8.0F + 8.0F;
      FontRenderer var10 = Fonts.b[12];
      float var11 = var10.a("Выключить") + 12.0F;
      float var12 = this.aP + 260.0F - 8.0F - var11;
      if (var6) {
         String var13 = "Активен: ";
         var3.a(var13, var9, var5, KbColors.e, var1);
         float var14 = var12 - 6.0F - var9 - var3.a(var13);
         var3.a(a(var3, this.P, var14), var9 + var3.a(var13), var5, KbColors.f, var1);
      } else {
         var3.a("Оверлей выключен", var9, var5, KbColors.e, var1);
      }

      if (var7 > 0.01F) {
         boolean var15 = var6 && KbUtil.a(this.aK, this.aL, var12, var4, var11, 12.0F);
         float var16 = this.N.a(var15);
         KbUtil.a(var15);
         var2.a(var12, var4, var11, 12.0F, 8.0F, KbUtil.a(KbColors.i, KbUtil.a(0.2F, 0.45F, var16) * var7), var1);
         var10.b(
            "Выключить",
            var12 + var11 / 2.0F,
            var4 + (12.0F - KbUtil.a(var10, "Выключить")) / 2.0F,
            KbUtil.b(KbUtil.a(KbColors.i, KbColors.f, var16), var7),
            var1
         );
      }
   }

   private boolean b(String var1) {
      for (InventoryStore.Entry var3 : this.J) {
         if (var3.a.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   private void f(MatrixStack var1, Render var2) {
      var2.a(this.aR, this.aQ, 186.0F, 167.0F, 16.0F, KbColors.a, var1);
      FontRenderer var3 = Fonts.d[16];
      FontRenderer var4 = Fonts.b[16];
      float var5 = this.aQ + 8.0F + 8.0F;
      var3.a("\ue92d", this.aR + 8.0F, var5 - KbUtil.a(var3, "\ue92d") / 2.0F, KbColors.e, var1);
      float var6 = this.aR + 8.0F + var3.a("\ue92d") + 4.0F;
      float var7 = var5 - KbUtil.a(var4) / 2.0F;
      var4.a("Просмотр", var6, var7, KbColors.f, var1);
      String var8 = this.b().h();
      if (this.b().f() && var8 != null && this.b(var8)) {
         this.a(var8);
      } else {
         this.a(this.aI);
      }

      this.aH.a();
      var var9 = this.c();
      if (this.aG != null && var9 != null) {
         float var19 = (float)this.aH.j();
         FontRenderer var20 = Fonts.a[12];
         float var21 = var6 + var4.a("Просмотр") + 3.0F;
         float var22 = var7 + KbUtil.a(var4) - KbUtil.a(var20);
         var20.a(a(var20, this.aG, this.aR + 186.0F - 8.0F - var21), var21, var22, KbUtil.a(KbColors.e, var19), var1);
         float var23 = this.aR + 8.0F;
         float var24 = this.aQ + 8.0F + 16.0F + 6.0F;

         for (int var25 = 0; var25 < 4; var25++) {
            this.a(var1, var2, var23 + var25 * 19.0F, var24, (ItemStack)var9.get(39 - var25), var19);
         }

         this.a(var1, var2, var23 + 152.0F, var24, (ItemStack)var9.get(40), var19);
         float var26 = var24 + 18.0F + 5.0F;

         for (int var27 = 0; var27 < 3; var27++) {
            for (int var18 = 0; var18 < 9; var18++) {
               this.a(var1, var2, var23 + var18 * 19.0F, var26 + var27 * 19.0F, (ItemStack)var9.get(9 + var27 * 9 + var18), var19);
            }
         }

         float var28 = var26 + 57.0F + 3.0F;

         for (int var29 = 0; var29 < 9; var29++) {
            this.a(var1, var2, var23 + var29 * 19.0F, var28, (ItemStack)var9.get(var29), var19);
         }
      } else {
         FontRenderer var10 = Fonts.a[12];
         List<String> var11 = KbUtil.c(var10, "Наведите на сохранение, чтобы увидеть его содержимое", 170.0F);
         float var12 = KbUtil.a(var10);
         float var13 = 2.0F;
         float var14 = var11.size() * var12 + Math.max(0, var11.size() - 1) * var13;
         float var15 = this.aQ + 83.5F - var14 / 2.0F;

         for (String var17 : var11) {
            var10.b(var17, this.aR + 93.0F, var15, KbColors.e, var1);
            var15 += var12 + var13;
         }
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, ItemStack var5, float var6) {
      boolean var7 = var5 == null || var5.isEmpty();
      boolean var8 = !var7 && KbUtil.a(this.aK, this.aL, var3, var4, 18.0F, 18.0F);
      KbUtil.a(var8);
      Color var9 = var7 ? KbColors.h : (var8 ? KbColors.g : KbColors.b);
      var2.a(var3, var4, 18.0F, 18.0F, 4.0F, KbUtil.a(var9, var6), var1);
      if (var8) {
         var2.b(var3, var4, 18.0F, 18.0F, 4.0F, 0.5F, KbUtil.a(KbColors.d, var6), var1);
      }

      if (!var7) {
         this.aJ.add(new InventoryManagerScreen.PendingIcon(var5, var3 + 1.0F, var4 + 1.0F));
      }
   }

   @Compile
   private ItemStack a(int var1, int var2) {
      if (this.aG == null) {
         return null;
      }
      Map<Integer, ItemStack> inventory = this.c();
      if (inventory == null) {
         return null;
      }
      float left = this.aR + 8.0F;
      float top = this.aQ + 8.0F + 16.0F + 6.0F;
      float gridTop = top + 18.0F + 5.0F;
      for (int index = 0; index < 4; index++) {
         if (KbUtil.a((double)var1, (double)var2, (float)index * 19.0F + left, top, 18.0F, 18.0F)) {
            return inventory.get(39 - index);
         }
      }
      if (KbUtil.a((double)var1, (double)var2, left + 152.0F, top, 18.0F, 18.0F)) {
         return inventory.get(40);
      }
      for (int row = 0; row < 3; row++) {
         for (int column = 0; column < 9; column++) {
            if (KbUtil.a((double)var1, (double)var2, (float)column * 19.0F + left, (float)row * 19.0F + gridTop, 18.0F, 18.0F)) {
               return inventory.get(column + (row + 1) * 9);
            }
         }
      }
      for (int column = 0; column < 9; column++) {
         if (KbUtil.a((double)var1, (double)var2, (float)column * 19.0F + left, gridTop + 57.0F + 3.0F, 18.0F, 18.0F)) {
            return inventory.get(column);
         }
      }
      return null;
   }

   private void a(DrawContext var1, ItemStack var2, float var3, float var4, float var5) {
      if (!(var5 < 0.01F) && var2 != null && !var2.isEmpty()) {
         float var6 = d.getWindow().getScaleFactor();
         if (var6 <= 0.0F) {
            var6 = 1.0F;
         }

         float var7 = 2.0F / var6;
         Matrix3x2fStack var8 = var1.getMatrices();
         var8.pushMatrix();
         var8.translate(var3 * var7, var4 * var7);
         if (Math.abs(var7 - 1.0F) > 1.0E-4F) {
            var8.scale(var7, var7);
         }

         var1.drawItem(var2, 0, 0);
         var1.drawStackOverlay(d.textRenderer, var2, 0, 0);
         if (var5 < 0.99F) {
            int var9 = (int)((1.0F - var5) * 255.0F) << 24 | 1644833;
            var1.fill(-1, -1, 17, 17, var9);
         }

         var8.popMatrix();
      }
   }

   private boolean a(InventoryStore.Entry var1) {
      return var1.a.equals(this.b().h()) && !this.b().g().isEmpty();
   }

   private static boolean o() {
      long var0 = MinecraftClient.getInstance().getWindow().getHandle();
      return GLFW.glfwGetKey(var0, 340) == 1 || GLFW.glfwGetKey(var0, 344) == 1;
   }

   private void p() {
      String var1 = InventoryStore.a(this.H.b());
      if (!var1.isEmpty() && d.player != null) {
         if (InventoryStore.c(var1)) {
            this.Q.d(1.0);
            this.Q.a(0.0, 0.35000007824382917, Easings.h);
            this.H.c();
            this.H.a(false);
            this.a();
         }
      }
   }

   private void b(InventoryStore.Entry var1) {
      Animation var2 = this.W.computeIfAbsent(var1.a, var0 -> new Animation());
      var2.d(1.0);
      var2.a(0.0, 0.35000007824382917, Easings.h);
      if (this.a(var1)) {
         this.b().e();
      } else {
         var var3 = InventoryStore.d(var1.a);
         if (var3 != null && !var3.isEmpty()) {
            this.b().a(var1.a, var3);
         }
      }
   }

   private void a(String var1, float var2, float var3) {
      this.w();
      this.ad = var1;
      this.ae = false;
      this.af = var2;
      this.ag = var3;
      this.ak.d(0.0);
      this.ak.a(1.0, 0.18000001536740523, Easings.n);
   }

   private void q() {
      if (this.ad != null && !this.ae) {
         this.ae = true;
         this.ak.a(0.0, 0.1500000901819251, Easings.n);
      }
   }

   private void c(String var1) {
      if (var1.equals(this.b().h())) {
         this.b().e();
      }

      InventoryStore.e(var1);
      this.a();
   }

   private void r() {
      if (this.ad != null) {
         this.c(this.ad);
      }

      this.q();
   }

   private String s() {
      return "Подтвердите удаление сохранения \"" + this.ad + "\". Вернуть его будет невозможно.";
   }

   private float t() {
      float var1 = 112.0F;
      float var2 = KbUtil.a(Fonts.a[12], this.s(), var1, 2.0F);
      return 24.0F + var2 + 6.0F + 16.0F + 6.0F;
   }

   private void a(MatrixStack var1, Render var2, int var3, int var4) {
      if (this.ad != null) {
         this.ak.a();
         float var5 = (float)this.ak.j();
         if (this.ae && this.ak.d()) {
            this.ad = null;
         } else {
            float var6 = 128.0F;
            float var7 = this.t();
            this.ah = Math.max(4.0F, Math.min(this.af - var6 / 2.0F, this.aN - var6 - 4.0F));
            this.ai = Math.max(4.0F, Math.min(this.ag + KbUtil.c(), this.aO - var7 - 4.0F));
            this.aj = var7;
            Color var8 = KbUtil.a(KbColors.b, var5);
            var2.a(this.ah, this.ai, var6, var7, 8.0F, var8, var1);
            KbUtil.a(var1, var2, this.ah, this.ai, var6, var7, KbUtil.ArrowDir.a, var8);
            float var9 = var6 - 16.0F;
            float var10 = this.ah + 8.0F;
            float var11 = this.ai + 6.0F;
            FontRenderer var12 = Fonts.d[16];
            FontRenderer var13 = Fonts.b[16];
            FontRenderer var14 = Fonts.a[12];
            FontRenderer var15 = Fonts.b[12];
            float var16 = var12.a("\ue92c");
            var12.a("\ue92c", var10, var11 + (16.0F - KbUtil.a(var12, "\ue92c")) / 2.0F, KbUtil.a(KbColors.i, var5), var1);
            var13.a("Удаление", var10 + var16 + 4.0F, var11 + (16.0F - KbUtil.a(var13, "Удаление")) / 2.0F, KbUtil.a(KbColors.f, var5), var1);
            float var17 = KbUtil.a(var1, var2, var14, this.s(), var10, var11 + 16.0F + 2.0F, var9, 2.0F, KbUtil.a(KbColors.e, var5));
            float var18 = var11 + 16.0F + 2.0F + var17 + 6.0F;
            float var19 = (var9 - 6.0F) / 2.0F;
            float var20 = var10 + var19 + 6.0F;
            float var21 = var9 - var19 - 6.0F;
            boolean var22 = !this.ae;
            boolean var23 = var22 && KbUtil.a(var3, var4, var10, var18, var19, 16.0F);
            KbUtil.a(var23);
            float var24 = this.am.a(var23);
            var2.a(var10, var18, var19, 16.0F, 8.0F, KbUtil.a(KbColors.i, (0.2F + 0.2F * var24) * var5), var1);
            var15.b("Удалить", var10 + var19 / 2.0F, var18 + (16.0F - KbUtil.a(var15, "Удалить")) / 2.0F, KbUtil.a(KbColors.i, var5), var1);
            boolean var25 = var22 && KbUtil.a(var3, var4, var20, var18, var21, 16.0F);
            KbUtil.a(var25);
            float var26 = this.an.a(var25);
            var2.a(var20, var18, var21, 16.0F, 8.0F, KbUtil.a(KbUtil.a(KbColors.c, KbColors.g, var26), var5), var1);
            var15.b(
               "Отмена",
               var20 + var21 / 2.0F,
               var18 + (16.0F - KbUtil.a(var15, "Отмена")) / 2.0F,
               KbUtil.a(KbUtil.a(KbColors.e, KbColors.f, var26), var5),
               var1
            );
         }
      }
   }

   private boolean b(int var1, int var2) {
      float var3 = 112.0F;
      float var4 = this.ah + 8.0F;
      float var5 = KbUtil.a(Fonts.a[12], this.s(), var3, 2.0F);
      float var6 = this.ai + 6.0F + 16.0F + 2.0F + var5 + 6.0F;
      float var7 = (var3 - 6.0F) / 2.0F;
      float var8 = var4 + var7 + 6.0F;
      float var9 = var3 - var7 - 6.0F;
      if (KbUtil.a(var1, var2, var4, var6, var7, 16.0F)) {
         this.r();
         return true;
      } else if (KbUtil.a(var1, var2, var8, var6, var9, 16.0F)) {
         this.q();
         return true;
      } else {
         return false;
      }
   }

   private boolean v() {
      return this.as != null && !this.at;
   }

   private void b(String var1, float var2, float var3) {
      this.q();
      this.as = var1;
      this.at = false;
      this.au = var2;
      this.av = var3;
      this.aB.a(var1);
      this.aB.a(true);
      this.az.d(0.0);
      this.az.a(1.0, 0.18000001536740523, Easings.n);
   }

   private void w() {
      if (this.as != null && !this.at) {
         this.at = true;
         this.aB.a(false);
         this.az.a(0.0, 0.1500000901819251, Easings.n);
      }
   }

   private boolean x() {
      if (this.as == null) {
         return false;
      } else {
         String var1 = InventoryStore.a(this.aB.b());
         return var1.isEmpty() ? false : var1.equals(this.as) || !InventoryStore.b(var1);
      }
   }

   private void y() {
      if (this.as != null) {
         String var1 = InventoryStore.a(this.aB.b());
         if (var1.isEmpty() || var1.equals(this.as)) {
            this.w();
         } else if (InventoryStore.b(var1)) {
            this.aA.d(1.0);
            this.aA.a(0.0, 0.4000000193842882, Easings.h);
         } else {
            boolean var2 = this.as.equals(this.b().h());
            if (InventoryStore.a(this.as, var1)) {
               if (var2) {
                  var var3 = InventoryStore.d(var1);
                  if (var3 != null && !var3.isEmpty()) {
                     this.b().a(var1, var3);
                  }
               }

               if (this.as.equals(this.aG)) {
                  this.aG = var1;
               }

               this.a();
            }

            this.w();
         }
      }
   }

   private float z() {
      return 72.0F;
   }

   private void b(MatrixStack var1, Render var2, int var3, int var4) {
      if (this.as != null) {
         this.az.a();
         float var5 = (float)this.az.j();
         if (this.at && this.az.d()) {
            this.as = null;
         } else {
            float var6 = 144.0F;
            float var7 = this.z();
            this.aw = Math.max(4.0F, Math.min(this.au - var6 / 2.0F, this.aN - var6 - 4.0F));
            this.ax = Math.max(4.0F, Math.min(this.av + KbUtil.c(), this.aO - var7 - 4.0F));
            this.ay = var7;
            Color var8 = KbUtil.a(KbColors.b, var5);
            var2.a(this.aw, this.ax, var6, var7, 8.0F, var8, var1);
            KbUtil.a(var1, var2, this.aw, this.ax, var6, var7, KbUtil.ArrowDir.a, var8);
            float var9 = var6 - 16.0F;
            float var10 = this.aw + 8.0F;
            float var11 = this.ax + 6.0F;
            FontRenderer var12 = Fonts.d[16];
            FontRenderer var13 = Fonts.b[16];
            float var14 = var12.a("\ue909");
            var12.a("\ue909", var10, var11 + (16.0F - KbUtil.a(var12, "\ue909")) / 2.0F, KbUtil.a(KbColors.f, var5), var1);
            var13.a("Переименовать", var10 + var14 + 4.0F, var11 + (16.0F - KbUtil.a(var13, "Переименовать")) / 2.0F, KbUtil.a(KbColors.f, var5), var1);
            float var15 = var11 + 16.0F + 4.0F;
            boolean var16 = KbUtil.a(var3, var4, var10, var15, var9, 18.0F);
            float var17 = this.aE.a(var16 || this.aB.a());
            var2.a(var10, var15, var9, 18.0F, 8.0F, KbUtil.a(KbUtil.a(KbColors.c, KbColors.g, var17), var5), var1);
            this.aA.a();
            float var18 = (float)this.aA.j();
            if (var18 > 0.01F) {
               var2.b(var10, var15, var9, 18.0F, 8.0F, 1.0F, KbUtil.a(KbColors.i, var18 * var5), var1);
            }

            this.aB.a(var1, var2, var10, var15, 18.0F, var5);
            float var19 = var15 + 18.0F + 6.0F;
            float var20 = (var9 - 6.0F) / 2.0F;
            float var21 = var10 + var20 + 6.0F;
            float var22 = var9 - var20 - 6.0F;
            FontRenderer var23 = Fonts.b[12];
            boolean var24 = !this.at;
            boolean var25 = this.x();
            boolean var26 = var24 && var25 && KbUtil.a(var3, var4, var10, var19, var20, 16.0F);
            KbUtil.a(var26);
            float var27 = this.aC.a(var26);
            float var28 = var25 ? var5 : var5 * 0.4F;
            var2.a(var10, var19, var20, 16.0F, 8.0F, KbUtil.a(KbUtil.a(KbColors.d, new Color(125, 98, 240), var27), var28), var1);
            var23.b("Сохранить", var10 + var20 / 2.0F, var19 + (16.0F - KbUtil.a(var23, "Сохранить")) / 2.0F, KbUtil.a(KbColors.f, var28), var1);
            boolean var29 = var24 && KbUtil.a(var3, var4, var21, var19, var22, 16.0F);
            KbUtil.a(var29);
            float var30 = this.aD.a(var29);
            var2.a(var21, var19, var22, 16.0F, 8.0F, KbUtil.a(KbUtil.a(KbColors.c, KbColors.g, var30), var5), var1);
            var23.b(
               "Отмена",
               var21 + var22 / 2.0F,
               var19 + (16.0F - KbUtil.a(var23, "Отмена")) / 2.0F,
               KbUtil.a(KbUtil.a(KbColors.e, KbColors.f, var30), var5),
               var1
            );
         }
      }
   }

   private boolean c(int var1, int var2) {
      float var3 = 128.0F;
      float var4 = this.aw + 8.0F;
      float var5 = this.ax + 6.0F + 16.0F + 4.0F;
      float var6 = var5 + 18.0F + 6.0F;
      float var7 = (var3 - 6.0F) / 2.0F;
      float var8 = var4 + var7 + 6.0F;
      float var9 = var3 - var7 - 6.0F;
      if (KbUtil.a(var1, var2, var4, var6, var7, 16.0F)) {
         this.y();
         return true;
      } else if (KbUtil.a(var1, var2, var8, var6, var9, 16.0F)) {
         this.w();
         return true;
      } else {
         this.aB.a(KbUtil.a(var1, var2, var4, var5, var3, 18.0F));
         return false;
      }
   }

   @Compile
   @Override
   public native boolean mouseClicked(Click click, boolean doubled);

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      if (!this.m() && !this.v()) {
         this.d();
         Vec2i var9 = ScaleUtils.a(mouseX, mouseY);
         if (KbUtil.a(var9.a(), var9.b(), this.aP, this.aQ, 260.0F, 167.0F)) {
            this.G = Math.max(0.0F, Math.min(this.G - (float)verticalAmount * 18.0F, this.n()));
            this.F.a(this.G, 0.25, Easings.n);
            return true;
         } else {
            return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
         }
      } else {
         return true;
      }
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      int var2 = input.key();
      int var3 = input.modifiers();
      if (var2 == 256) {
         if (this.v()) {
            this.w();
         } else if (this.m()) {
            this.q();
         } else {
            this.close();
         }

         return true;
      } else if (this.v()) {
         if (var2 != 257 && var2 != 335) {
            this.aB.a(var2, var3);
            return true;
         } else {
            this.y();
            return true;
         }
      } else if (this.m()) {
         return true;
      } else {
         if (this.H.a()) {
            if (var2 == 257 || var2 == 335) {
               if (this.k()) {
                  this.p();
               } else {
                  this.H.a(false);
               }

               return true;
            }

            if (this.H.a(var2, var3)) {
               return true;
            }
         }

         return super.keyPressed(input);
      }
   }

   @Override
   public boolean charTyped(CharInput input) {
      char var2 = (char)input.codepoint();
      if (this.v()) {
         this.aB.a(var2);
         return true;
      } else {
         return this.H.a(var2) ? true : super.charTyped(input);
      }
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   @Override
   public void removed() {
      MouseUtil.h();
      MouseUtil.l();
   }

   @Override
   public void close() {
      d.setScreen(this.D);
   }

   @Override
   public boolean shouldPause() {
      return false;
   }

   static {
      NativeMethodLookup.lookup(InventoryManagerScreen.class, 7);
   }

   @Environment(EnvType.CLIENT)
   private static final class PendingIcon {
      final ItemStack a;
      final float b;
      final float c;

      PendingIcon(ItemStack var1, float var2, float var3) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
      }
   }
}
