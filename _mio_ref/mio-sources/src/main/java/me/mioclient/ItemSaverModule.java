package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.crash.CrashException;

public class ItemSaverModule extends Module {
   private static int protectionSeed = 1016910315;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ItemSaverModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0396 var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var5 = ((PlayerEntity)var4).getInventory();
      int var2 = var5.getSelectedSlot();
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var10000 = ((PlayerEntity)var6).getInventory();
      int var8 = var2;
      PlayerInventory var7 = var10000;
      ItemStack var3 = var7.getStack(var8);
      int var10 = 147480960;
      ItemStack var9 = var3;
      if (!m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var9, var10)) {
         int var14 = var2 == 8 ? var2 - 1 : var2 + 1;
         int var12 = -1456070922;
         int var11 = var14;
         MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var11, var12);
         MioType0396 var13 = var1;
         var13.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   public static boolean m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(ItemStack var0, int var1) {
      ItemStack var2 = var0;
      if (!var2.isEmpty()) {
         ItemStack var3 = var0;
         if (var3.isDamageable()) {
            ComponentType var5 = DataComponentTypes.EQUIPPABLE;
            ItemStack var4 = var0;
            if (!((ComponentHolder)var4).contains(var5)) {
               Item var7 = Items.ELYTRA;
               ItemStack var6 = var0;
               if (!var6.isOf(var7)) {
                  int var9 = ((1832653366 + (protectionSeed ^ var1) ^ 31) >>> 10 | (1832653366 + (protectionSeed ^ var1) ^ 31) << 22) - (var1 << 15) ^ 15516;
                  ItemStack var8 = var0;
                  return MioType1623.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var8, var9)
                     > (((1752910979 + (protectionSeed ^ var1) ^ 17) >>> 10 | (1752910979 + (protectionSeed ^ var1) ^ 17) << 22) - (var1 << 15) ^ 254227578);
               }
            }
         }
      }

      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "[\u009cn\u0004W!\u00a5\f~",
         "\u00de^\u00e4\u00810\u00e6\u00bb\f\u00ad\u00e5\u00fe\u009f/\b\u00adJ \u00a7\u00f55\u00c5\u00f0}O\rK\u00f7\"\u00a3\u00e6P\u00b4)\u001b"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         6195586613290148595L,
         -2146829921258450259L,
         8969076509371477816L,
         -3014659940187612673L,
         -2377558345005062403L,
         -2412200718700022798L,
         1983628561556876763L,
         -8951489795923713216L,
         2811448294385972351L,
         -5132235296371570774L,
         5487071816296004637L,
         4172325968750929476L,
         597010309822736182L,
         -4837072502890728053L,
         -5956519170301519968L,
         -7706735586062536328L,
         6123680176662531116L,
         6254492800973383236L,
         -8757168757188241484L,
         -4213147023115794836L,
         4780602891944952829L,
         -7016224897232282835L,
         6940507048396663104L,
         -1838217293199952197L,
         6306225406185133322L,
         -5310488751735798481L
      };
      g = var2;
      Integer[] var3 = new Integer[26];
      h = var3;
      long[] var4 = new long[]{9151650514938510470L, 4524369089507080517L, -4229761280443874549L};
      i = var4;
      Long[] var5 = new Long[3];
      j = var5;
      Object[] var6 = new Object[]{
         "P\u001a9R\u000e\u0004^\u0013~Z\t\u001f\u0013\u00123\u001b\u0003\u0006d\u001dqs\u000b\u0000\u007f\u001bF\f\u0011\u001bP\u0005me\u0015\bu\u0010UP\u0017-_*X\n\u0001'_'N{\t\u000f|/%[?1O\u0016%~\u0013\u001cl\u0011g\u0007+\u0013\u000f\t]K#\u0005\u0004\u001e~E\u0016;[\u000fPT\u0003\u0012\u000f\u0007f\\)R\u0004Fq\\\u0013^n2/\u000b_&R&aQ\u001f",
         "\u001ck\u0015X@l\u001ck\u0002\u0004Lc\u0006 \u0002\u001aLv\u0001QPA\u0014<",
         int.class,
         boolean.class,
         "khIVtKkh^\nxDq#^\u0014xQvR\fN/\u0013",
         "\u0012f\u0004{$`\u001coCs#{Qn\u000e2|B)q\u0019s\u0007U\u0018[^[\u001be\u001e;~T\u001d9\u001ckhO?w<4k/\bu:g|e c\nV\u007fS+iM7o&#~\u00132Ie!8\u000e7~ZxM\rN\u001d~?X62No\n{3Fzd4H(OXD kIgGS\"g;;R!$",
         void.class,
         "l\"C5c\"l\"Tio-viTwo8q\u0018\u0000/8",
         ",\b9G\n\\\"\u0001~O\rGo\u00003\u000e\nyr\u0006rc)c\u0007 D]2jr\u0003_D\u0007V\u0014\u0003qA\u0011qq\u0001ndRK*<TP%\u0001r\u000eSE\u0011\u0004\u0016;vP\u0001V%\u0015BN3\u0001']]i-u;[UC\u0016e$?Q`\u0019\u0001\u0004 F\u007fR\u0003\f\bDYPr\u0010\u001beB7\u0004)]e_;",
         "!lE}D'/e\u0002uC<bdO4h\u000b;L\u000e|f~\u0003d.#A\u000f#m:vcpzN\u000f{T\u0019>>\u001cd\u0018&.z\u0003Fd\r\u0002o\rWo\u0007\u000e>\u001ezo\u0007\u0014M\fzL\u001b?h?Wl\u001f\t~\u0002(`\u0001\u001dk\u0000Qg\u007f~n\u0003F\u001b\u00118Y!|J.x\\\\]a-\u00180.]l",
         long.class,
         "\by\u0001\n\fq\u0006pF\u0002\u000bjKq\u000bC\u0010yStX0\u0006M]wJU)F#Pu#3q\u0000idS\u0002R\u0016-{\u0003\u0013V0ef6\u001cT1qY=\u0012o\t[G(\u0016t\u000bya\t\u0002t\u001ffk\n\u000bV#Pk=#jTZY\u0016\rh=UD\n\tJ\fwb\"3\\\fD}W\u000e'/,h\f,",
         "U\u0016:rc\u0017U\u0016-.o\u0018O]-0o\rH,\u007fk7L",
         "DNYM\u001fpDNN\u0011\u0013\u007f^\u0005N\u000f\u0013jYt\u0014PA(",
         "\twYE\u001f:\u0002xH\n~4\tsLP",
         "0\u0018XJHot\b\\\u001e#p'E|O\u001foU\u0015p,\u001cG0\"@\u001b[sQ2\u0001-|VU$\u0003+dIFPc0Fkf\u0014u-D_w;v\u001cST[S\u0004%\u0018SA\u0002R\u001bII45[;\u0019O5\u0010\u007fDe[Q\u0014E+yOv\u0007u4^/mY|\u0005B(u\u0018}ISKY\u0017~u\u001f{e\u0017_\u0019Avn\u00179",
         "\u0003nG3;g\u0006j\u001e<K=U+\u0018='\u000f\u0006hEaqX\u0002n\u0017fp`[<\u001d+K",
         "L\u0017PsIR]\u0018\u0000B\u0016\u0003N\u001dY.$S\rM\u0004|s_\u000e\u001dX}\u0016TP\u001c^BI\u000f\u0002\u0010^/C\u0013W\u0010>",
         "D[5\u001eEfUTe/\u001a7FQ<C(e\u000b\u000f`/E;\n\\;BO'_\\[",
         "K\u0005J33\u0004Z\n\u001a\u0002lUI\u000fCn^\u0007\u0004Q\u001c\u00023Y\u0005\u0002Do9EP\u0002$",
         "\b]>h[t\u0012E$\u0013Y?Ox\u001bC\\M\r\n+~qW1e{IVW/q\u001eaRa<x\u0006V{j-}\u0005+\fc>]\u001eAD#:\u0007|lFM%T\u001fUM,?n\u000fbbm*\u0007\u0007pQ\\\u000fz\u0019hds\u0018r=ylw(~8P@l]\u000b\u0007^vY.V%iQM\u0012TAmV}R\r}|Y-c\rx|\u0000([T*vM\u0013YVq~\\~SJ$~<",
         "\u001biO\u007f ,Bn\u0019-_qK{F'3C\u001d>\u001b|o\u0014\u001d>\u0019)/+\u0018:@&_",
         ")8Z\u0013|c)r\u0011\u0010\u0000e;.Q\u0019YqVg\u0006&>9lm.\u0007dN,_\u0007?L<sr\u0019HlgH8\u0004?o~.o>\u001aqnKs\u001c\u001bRnTE_#Mcvx?\u001b<z~C\n\u0015l>KpY+a|iE\u001b\u0016]^ih\u0006FOX'o8$zQH`<\u0001[aY2\u0003y:9x>[Ackrs`C9o+9X\u001akef\u0002\\\u0017n~qn\u0002\u001ae~\u0017",
         "*\u0001\u001c\t'Xz\u001b\u001e\fAX9\\\t\f\u0018})4BQ'PdA\u0000\\\u0018RI\n\u001bn\u0006Ly2?r>~^(;p.`d@!p\u0007}Y\b\u001b\b\u0010y-*Fh0gt\f4c(\u0007D\t<jp\u007fIKIUy\\p\fEO;X/J5U\u0006WI\u0001HW\baHI\u001bJ,\u0001Y?\u00021?W{AC\r.X+pC\b.\u0001.H\u001aZ$L\u0015J@^}\u0006-\u0013\u0012T0=",
         "\u001b\u0014(gsC\u001fH22\u0017ia\t\u001d\u0007vPJ\u0012q\f*\u0002[1\u0013\u0012(b|\u0016(-r\u0003\u00181+$f\u0003|1v6^`T/\u001ckhbl<%=j_gO&jYVk\u0016\u0003,[A|\u001e\u0011\nO@z!}\u001cS^eN.,eU\u00192+\u000bG}KH\u001d\rWPo6<oWKE=\fV(\u0000\u001f\n0*iUZMLl.T\u0019Jt5|^Tq",
         "z|?4\u000e\f\u007fxf;~V,9`:\u0012d|y;m~\tx*<fFP* q]\u0000Y/t:a\u0011V\u007fE",
         "@S\r{F\u000bQ\\]J\u0019ZBY\u0004&+\f\u0007\u0004\\v|\u0007\\\u0000\u001fq\u001aMT_\u0003JFV\u000eT\u0003'LJ[Tc"
      };
      m = var6;
      String[] var7 = new String[27];
      var7[2] = "java/lang/Integer";
      var7[3] = "java/lang/Boolean";
      var7[6] = "java/lang/Void";
      var7[10] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ItemSaver";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Prevents your tools from breaking.";
   }
}
