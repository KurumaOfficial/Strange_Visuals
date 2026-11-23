package pulse.ui.clickgui.common.settings;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.core.settings.KeySetting;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;
import pulse.utils.animation.TextScrollAnimation;

@Environment(EnvType.CLIENT)
public class KeySettingElement implements SettingElement {
   public static final float a = 20.0F;
   private static final float b = 8.0F;
   private static final Color c = ClickGuiColors.C;
   private static final Color d = ClickGuiColors.D;
   private final String e;
   private int f;
   private boolean g;
   private final KeySetting h;
   private final Animation i = new Animation();
   private final Animation j = new Animation();
   private final Animation k = new Animation();
   private final TextScrollAnimation l = new TextScrollAnimation();
   private boolean m = false;
   private boolean n = true;
   private float o;
   private float p;
   private float q;
   private float r;

   public KeySettingElement(KeySetting var1) {
      this.h = var1;
      this.e = var1.l();
      this.f = var1.b();
      this.g = false;
   }

   public KeySettingElement(String var1, int var2) {
      this.h = null;
      this.e = var1;
      this.f = var2;
      this.g = false;
   }

   @Override
   public String a() {
      return this.e;
   }

   @Override
   public float b() {
      return 20.0F;
   }

   public int e() {
      return this.f;
   }

   public void a(int var1) {
      this.f = var1;
      if (this.h != null) {
         this.h.a(var1);
      }
   }

   public void f() {
      this.g = false;
      this.j.d(0.0);
      this.k.d(1.0);
      this.n = true;
      this.i.d(0.0);
      this.m = false;
   }

   @Override
   public boolean a_() {
      return this.g;
   }

   private String g() {
      if (this.g) {
         return "|";
      } else {
         return this.f <= 0 ? "-" : this.c(this.f);
      }
   }

   private String b(int var1) {
      int var2 = var1 - 1450;
      switch (var2) {
         case 0:
            return "ЛКМ";
         case 1:
            return "ПКМ";
         case 2:
            return "СКМ";
         default:
            return "M" + var2;
      }
   }

   private String c(int var1) {
      if (var1 >= 1450) {
         return this.b(var1);
      } else {
         switch (var1) {
            case 32:
               return "SPACE";
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 40:
            case 41:
            case 42:
            case 43:
            case 58:
            case 60:
            case 62:
            case 63:
            case 64:
            case 94:
            case 95:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 144:
            case 145:
            case 146:
            case 147:
            case 148:
            case 149:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
            case 160:
            case 161:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 167:
            case 168:
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case 184:
            case 185:
            case 186:
            case 187:
            case 188:
            case 189:
            case 190:
            case 191:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            case 198:
            case 199:
            case 200:
            case 201:
            case 202:
            case 203:
            case 204:
            case 205:
            case 206:
            case 207:
            case 208:
            case 209:
            case 210:
            case 211:
            case 212:
            case 213:
            case 214:
            case 215:
            case 216:
            case 217:
            case 218:
            case 219:
            case 220:
            case 221:
            case 222:
            case 223:
            case 224:
            case 225:
            case 226:
            case 227:
            case 228:
            case 229:
            case 230:
            case 231:
            case 232:
            case 233:
            case 234:
            case 235:
            case 236:
            case 237:
            case 238:
            case 239:
            case 240:
            case 241:
            case 242:
            case 243:
            case 244:
            case 245:
            case 246:
            case 247:
            case 248:
            case 249:
            case 250:
            case 251:
            case 252:
            case 253:
            case 254:
            case 255:
            case 270:
            case 271:
            case 272:
            case 273:
            case 274:
            case 275:
            case 276:
            case 277:
            case 278:
            case 279:
            case 285:
            case 286:
            case 287:
            case 288:
            case 289:
            case 302:
            case 303:
            case 304:
            case 305:
            case 306:
            case 307:
            case 308:
            case 309:
            case 310:
            case 311:
            case 312:
            case 313:
            case 314:
            case 315:
            case 316:
            case 317:
            case 318:
            case 319:
            case 336:
            case 337:
            case 338:
            case 339:
            default:
               return "KEY" + var1;
            case 39:
               return "'";
            case 44:
               return ",";
            case 45:
               return "-";
            case 46:
               return ".";
            case 47:
               return "/";
            case 48:
               return "0";
            case 49:
               return "1";
            case 50:
               return "2";
            case 51:
               return "3";
            case 52:
               return "4";
            case 53:
               return "5";
            case 54:
               return "6";
            case 55:
               return "7";
            case 56:
               return "8";
            case 57:
               return "9";
            case 59:
               return ";";
            case 61:
               return "=";
            case 65:
               return "A";
            case 66:
               return "B";
            case 67:
               return "C";
            case 68:
               return "D";
            case 69:
               return "E";
            case 70:
               return "F";
            case 71:
               return "G";
            case 72:
               return "H";
            case 73:
               return "I";
            case 74:
               return "J";
            case 75:
               return "K";
            case 76:
               return "L";
            case 77:
               return "M";
            case 78:
               return "N";
            case 79:
               return "O";
            case 80:
               return "P";
            case 81:
               return "Q";
            case 82:
               return "R";
            case 83:
               return "S";
            case 84:
               return "T";
            case 85:
               return "U";
            case 86:
               return "V";
            case 87:
               return "W";
            case 88:
               return "X";
            case 89:
               return "Y";
            case 90:
               return "Z";
            case 91:
               return "[";
            case 92:
               return "\\";
            case 93:
               return "]";
            case 96:
               return "`";
            case 256:
               return "ESC";
            case 257:
               return "ENTER";
            case 258:
               return "TAB";
            case 259:
               return "BACK";
            case 260:
               return "INS";
            case 261:
               return "DEL";
            case 262:
               return "RIGHT";
            case 263:
               return "LEFT";
            case 264:
               return "DOWN";
            case 265:
               return "UP";
            case 266:
               return "PGUP";
            case 267:
               return "PGDN";
            case 268:
               return "HOME";
            case 269:
               return "END";
            case 280:
               return "CAPS";
            case 281:
               return "SCROLL";
            case 282:
               return "NUM";
            case 283:
               return "PRINT";
            case 284:
               return "PAUSE";
            case 290:
               return "F1";
            case 291:
               return "F2";
            case 292:
               return "F3";
            case 293:
               return "F4";
            case 294:
               return "F5";
            case 295:
               return "F6";
            case 296:
               return "F7";
            case 297:
               return "F8";
            case 298:
               return "F9";
            case 299:
               return "F10";
            case 300:
               return "F11";
            case 301:
               return "F12";
            case 320:
               return "NUM0";
            case 321:
               return "NUM1";
            case 322:
               return "NUM2";
            case 323:
               return "NUM3";
            case 324:
               return "NUM4";
            case 325:
               return "NUM5";
            case 326:
               return "NUM6";
            case 327:
               return "NUM7";
            case 328:
               return "NUM8";
            case 329:
               return "NUM9";
            case 330:
               return "NUM.";
            case 331:
               return "NUM/";
            case 332:
               return "NUM*";
            case 333:
               return "NUM-";
            case 334:
               return "NUM+";
            case 335:
               return "NUMENTER";
            case 340:
               return "LSHIFT";
            case 341:
               return "LCTRL";
            case 342:
               return "LALT";
            case 343:
               return "LWIN";
            case 344:
               return "RSHIFT";
            case 345:
               return "RCTRL";
            case 346:
               return "RALT";
            case 347:
               return "RWIN";
            case 348:
               return "MENU";
         }
      }
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      FontRenderer var10 = Fonts.a[14];
      float var11 = 20.0F * var9;
      float var12 = 8.0F * var9;
      boolean var13 = MouseUtil.a(var3, var4, var5, var11, (double)var6, (double)var7);
      this.l.a(var13);
      this.j.a();
      this.i.a();
      if (this.g) {
         this.k.a();
         if (this.k.d()) {
            this.n = !this.n;
            this.k.a(this.n ? 1.0 : 0.30000015050545875, 0.5, Easings.i);
         }
      } else {
         this.k.d(1.0);
         this.n = true;
      }

      float var14 = (float)this.j.j();
      float var15 = (float)this.k.j();
      int var16 = (int)(255.0F * var8);
      String var17 = this.g();
      float var18 = var10.a(var17) * var9;
      float var19 = var10.b(var17) * var9;
      float var20 = 5.0F * var9;
      float var21 = 20.0F * var9;
      float var22 = Math.max(var21, var18 + var20 * 2.0F) - 2.5F;
      float var23 = 14.0F * var9;
      float var24 = var3 + var5 - var12;
      float var25 = var24 - var22;
      float var26 = var25 - (var3 + var12) - 4.0F * var9;
      float var27 = var4 + var11 / 2.0F - var10.b(this.e) * var9 / 4.0F;
      this.l.a(var1, var2, var10, this.e, var3 + var12, var27, var26, var9, ClickGuiColors.a, var8);
      float var28 = var10.b(this.e) * var9;
      float var29 = var27 + var28 / 2.0F - var23 / 2.0F - 5.0F * var9;
      this.o = var25;
      this.p = var29;
      this.q = var22;
      this.r = var23;
      float var30 = 4.0F * var9;
      Color var31 = ColorUtils.a(ClickGuiColors.m, c, var14);
      Color var32 = ColorUtils.a(ClickGuiColors.r, d, var14);
      Color var33 = ClickGuiColors.a(var31, var16);
      Color var34 = ClickGuiColors.a(var32, var16);
      var2.a(var25 - 0.5F * var9, var29 - 0.5F * var9, var22 + var9, var23 + var9, var30, var33, var33, var34, var34, var1);
      Color var35 = ColorUtils.a(ClickGuiColors.e, ClickGuiColors.y, var14);
      Color var36 = ColorUtils.a(ClickGuiColors.f, ClickGuiColors.z, var14);
      Color var37 = ClickGuiColors.a(var35, var16);
      Color var38 = ClickGuiColors.a(var36, var16);
      var2.a(var25, var29, var22, var23, var30, var37, var37, var38, var38, var1);
      float var39 = var25 + var22 / 2.0F;
      float var40 = var29 + var23 / 2.0F;
      float var41 = Math.round(var39 - var18 / 2.0F);
      float var42 = Math.round(var40 - var19 / 2.0F);
      int var43 = this.g ? (int)(255.0F * var8 * var15) : var16;
      Color var44 = ClickGuiColors.a(ClickGuiColors.a, var43);
      var1.push();
      var1.translate(var41, var42, 0.0F);
      var1.scale(var9, var9, 1.0F);
      var1.translate(-var41, -var42, 0.0F);
      var10.a(var17, var41, var42 + 4.0F, var44, var1);
      var1.pop();
      boolean var45 = MouseUtil.a(var25, var29, var22, var23, (double)var6, (double)var7);
      if (var45 != this.m) {
         this.i.a(var45 ? 1.0 : 0.0, 0.15000007643143812, Easings.h);
         this.m = var45;
      }

      if (var45 || this.g) {
         MouseUtil.g();
      }
   }

   @Override
   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      if (this.g) {
         this.d(1450);
         return true;
      } else {
         float var6 = 8.0F;
         FontRenderer var7 = Fonts.a[14];
         String var8 = this.g();
         float var9 = 5.0F;
         float var10 = 20.0F;
         float var11 = var7.a(var8);
         float var12 = Math.max(var10, var11 + var9 * 2.0F);
         float var13 = 14.0F;
         float var14 = var1 + var3 - var6;
         float var15 = var14 - var12;
         float var16 = var7.b(this.e);
         float var17 = var2 + 10.0F - var16 / 4.0F;
         float var18 = var17 + var16 / 2.0F - var13 / 2.0F - 5.0F;
         if (MouseUtil.a(var15, var18, var12, var13, (double)var4, (double)var5)) {
            this.g = true;
            this.j.a(1.0, 0.20000001714375487, Easings.h);
            this.k.d(1.0);
            this.n = false;
            this.k.a(0.30000015050545875, 0.5, Easings.i);
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public boolean b(float var1, float var2, float var3, int var4, int var5) {
      if (this.g) {
         this.d(1451);
         return true;
      } else {
         return false;
      }
   }

   private void d(int var1) {
      this.g = false;
      this.j.a(0.0, 0.20000001714375487, Easings.h);
      this.f = var1;
      if (this.h != null) {
         this.h.a(this.f);
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      if (!this.g) {
         return false;
      } else {
         if (var1 != 256 && var1 != 261 && var1 != 259) {
            this.d(var1);
         } else {
            this.d(-1);
         }

         return true;
      }
   }

   @Override
   public boolean d() {
      return this.h == null || this.h.r();
   }
}
