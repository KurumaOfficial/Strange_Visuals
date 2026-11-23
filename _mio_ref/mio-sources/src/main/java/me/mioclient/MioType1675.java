package me.mioclient;

import me.mioclient.mixin.MioContract1924;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.crash.CrashException;

public final class MioType1675 implements MioContract1416 {
   private final AntiCheatModule m$$GIkV5MX3pGsZUukQ8njTTlqUkgh3aG5zxMJ3sSR9sfdy8xfdB4ZJ3A6WK3QeqQz01I8fTeiLv2WRP4fcd7uEdeDaJAE45bsg6;
   private boolean m$$9zetsjU8HvnMTeKe67xc5E1nlr8oHzJAnbLLtH8rF1l0WSFKT6XOvFSrQppDyM5JsPny6itlLLHZY7HT3cKzcFgcXXuivsUd6;
   private static int protectionSeed = 986526253;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType1675(AntiCheatModule var1) {
      this.m$$GIkV5MX3pGsZUukQ8njTTlqUkgh3aG5zxMJ3sSR9sfdy8xfdB4ZJ3A6WK3QeqQz01I8fTeiLv2WRP4fcd7uEdeDaJAE45bsg6 = var1;
   }

   public void m$$rmBLq7eyXsXWavBkQiR4fkmpyIRsjCarJSU8gw9GR1vh2BP82ckWWWNOkXyMP7c7ugVEmL7OY11K7yOyoeJaYaoA43sSlF0zL(int var1) {
      int var3 = -1868466990;
      MioType1675 var2 = this;
      if (var2.m$$F7ngfgIcLqr0vBhwxiNPzS0ObLd69GhmbBBgfLOITa1JqmZieQzvz26F6ewZwghI10BCWu5dvJCI4nfYrlYYtTKmdrlSXHPEc(var3)) {
         MioType0042 var4 = this.m$$GIkV5MX3pGsZUukQ8njTTlqUkgh3aG5zxMJ3sSR9sfdy8xfdB4ZJ3A6WK3QeqQz01I8fTeiLv2WRP4fcd7uEdeDaJAE45bsg6.m$$J45aiz3r6mnO6q2WLzGCm7Mm7X3YZSmUWJa4eN3igPnEiJd8xm9Xz8IS0qbzL75rLEdid1lboJPyvXV7tzfj7WiSGUB8BIx10;
         if (var4.getValue() == MioEnum1289.SILENT) {
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10000 = ((Entity)var5).getX();
            ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10001 = ((Entity)var6).getY();
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10002 = ((Entity)var7).getZ();
            ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var10003 = ((Entity)var8).getYaw();
            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var10004 = ((Entity)var9).getPitch();
            ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            boolean var19 = ((Entity)var10).isOnGround();
            float var18 = var10004;
            float var17 = var10003;
            double var15 = var10002;
            double var13 = var10001;
            double var11 = var10000;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var11, var13, var15, var17, var18, var19
            );
         }

         int var22 = -281238345;
         boolean var21 = true;
         MioType1675 var20 = this;
         var20.m$$gWLRruIVNX5DdQpgJXT5vDSS1VmYwbmHPWpd5RIjpvBLCywqDnN4wmjglVEnyOvCUp0lUpzmJr2ePJSWuK9sxCt9oTB6utFYr(var21, var22);
      }
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1555 var1, int var2) {
      MioType1552.MioType1555 var5 = var1;
      if (var5.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket var3) {
         PlayerMoveC2SPacket var7 = var3;
         MioType1675 var6 = this;
         if (var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7)) {
            float var9 = 0.0F;
            PlayerMoveC2SPacket var8 = var3;
            float var10000 = var8.getYaw(var9);
            float var10001 = MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu;
            int var10 = (1757719675 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
            float var11 = var10000 + var10001 * Float.intBitsToFloat(var10);
            ((MioContract1924)var3).setYaw(var11);
         }
      }
   }

   public boolean m$$F7ngfgIcLqr0vBhwxiNPzS0ObLd69GhmbBBgfLOITa1JqmZieQzvz26F6ewZwghI10BCWu5dvJCI4nfYrlYYtTKmdrlSXHPEc(int var1) {
      Object var3 = null;
      MioType1675 var2 = this;
      return var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((PlayerMoveC2SPacket)var3);
   }

   boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PlayerMoveC2SPacket var1) {
      int var3 = -1661869041;
      if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var3)) {
         int var5 = -833532742;
         MioType0265 var4 = MioClient.m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb;
         double var10000 = var4.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4(var5);
         long var6 = 4617315517961601024L;
         if (var10000 < 5.0) {
            return false;
         }
      }

      MioType0042 var8 = this.m$$GIkV5MX3pGsZUukQ8njTTlqUkgh3aG5zxMJ3sSR9sfdy8xfdB4ZJ3A6WK3QeqQz01I8fTeiLv2WRP4fcd7uEdeDaJAE45bsg6.m$$JTFgqfKjgO3HVnF0WYluJLdvcQo80puAHndGm5zABLa9NkALiwZNOROS6cIDBNaXfWshPuRBKFMqPMNorWrl9kQPkssNUSuJd;
      Boolean var9 = (Boolean)var8.getValue();
      if (!var9) {
         return false;
      }

      int var10 = -2002170807;
      if (MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var10)) {
         return false;
      }

      if (var1 != null) {
         boolean var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof HandledScreen
            && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler
               == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler;
         PlayerMoveC2SPacket var11 = var1;
         if (!var11.changesLook() && !var2) {
            return false;
         }
      }

      return this.m$$GIkV5MX3pGsZUukQ8njTTlqUkgh3aG5zxMJ3sSR9sfdy8xfdB4ZJ3A6WK3QeqQz01I8fTeiLv2WRP4fcd7uEdeDaJAE45bsg6.m$$ynamFmNKyXzdazB3tqC2HDRX95zAq829HoRTi1YsdSsGEJC5KYxzi7O4VMlvHobWVdskj3tlENV10xz5EXdlLfwk1hNJSnTws
         || var1 == null;
   }

   public boolean m$$i77oIuws8ImmtSxKApRymxgXSWLjZ7q9iUp1CmpO1bKUrqmPFcIwWKCkhSk8YISRxyrFwkZpMN9KmhmK6fAe8Ahk3NeOhxaO5(int var1) {
      return false;
   }

   public void m$$gWLRruIVNX5DdQpgJXT5vDSS1VmYwbmHPWpd5RIjpvBLCywqDnN4wmjglVEnyOvCUp0lUpzmJr2ePJSWuK9sxCt9oTB6utFYr(boolean var1, int var2) {
      this.m$$9zetsjU8HvnMTeKe67xc5E1nlr8oHzJAnbLLtH8rF1l0WSFKT6XOvFSrQppDyM5JsPny6itlLLHZY7HT3cKzcFgcXXuivsUd6 = var1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         1278873328934439386L,
         6615980292201585525L,
         -3833963872226182351L,
         -2782584990077532378L,
         2136514518046552340L,
         -8527475038997142312L,
         1141057554639205318L,
         3783430386220781992L,
         -6874266290788403250L,
         -3046251942178315327L,
         -5947426519189671110L,
         313326008156082906L,
         2872725739161553229L,
         -5540162660866663369L,
         -4791548991392787870L,
         5431131496763243081L,
         -4668090889104551634L,
         -7347700246811687798L,
         6075304635725925376L,
         -2726326186664355116L,
         -8762357363735117197L
      };
      c = var0;
      Integer[] var1 = new Integer[21];
      d = var1;
      long[] var2 = new long[]{2066587525385978563L, 3669952142012614605L};
      e = var2;
      Long[] var3 = new Long[2];
      f = var3;
      Object[] var4 = new Object[]{
         "\u0017&\u001dLm0\u0019/ZDj+T.\u0017\u0005s\u0010*\u0000\u0004M0.\np_\u0017gk23ZyrmB\fJq4\u0006J\tBVS\u000f\u001c)I\u0019]4B\u000fg\u0010mo67@ql\u0007?-\u0004SR\u001d;$wre\u00156z\u007f\u0015o\u001c\u0015rJge7H'ZqviJ\u0012zWilNw\u000bYk1\u001e\u000bQ\u0012R",
         "\u007fH\u000fL\u0017_\u007fH\u0018\u0010\u001bPe\u0003\u0018\u000e\u001bEbrIZH\u000e",
         boolean.class,
         "~/uc0,u d,X,{/w",
         int.class,
         float.class,
         "l,\u0014\u007fmub%Swjn/$\u001e6wuV(Mwg\"0!LER-o\u0019nfq[Cy^ksV9;Idh\u007fh\u0001\u000bbm)M\u000bmpMt0p\\!5Ph:jSSvR0`atHo+wui{Xx\t*\\-7\u0007|#\\+X8o^~hi\u0004OfqN5+\bt<",
         "Yz\u0016\n?OYz\u0001V3@C1\u0001H3UD@P\u0011k\u0010",
         "az]hIIos\u001a`NR\"rW!ee{Z\u0016ik\u0010Cr66Lac{\"cn\u001e:X\u0017nYw~(\u0004q\u0015Hnl\u001bSicBy\u0015BbiN(\u0006obiT[\u0014oAu\u007f~'BaqIh\u001a=mo]}\u0018Dj\u0011>x\u001bS\u0016\u007fxO9iG@8JDHlCX&6Ha",
         long.class,
         void.class,
         ";{H\u001cT\u00125r\u000f\u0014S\txsBUg%\u001eM3\u0002OH\u001aR\u0014Gg\u0011\u0007L\bFh9\f_\u0010BK\u0015\fg'\u0002\r:\u001c*\"\bz\u001e0i!\bY-#R^+l'\fP^7\u000e+nW6B\u000e?,h_\u001a~%\u0011J7\u0012\u000f'$P>\u0018^\r/D!\u0015Y\n\u001bn\u0007\u0000W\r\u0018X\n\u001cd",
         double.class,
         "g\u0014^\\ ag\u0014I\u0000,n}_I\u001e,{z.\u001dF{",
         "]W,5s_S^k=tD\u001e_&|*g~hv\u0002)QuX;/)\t\u0002\u0000j3VJZBV\u0016L_\u0003wJ\u001fR@BUq\u0016iYI\u007fN;s}jBi-@^\bZ2+.Xt^0\t{eDfDl[[\u007fQf(\\\u0002jaZ\u001dB`yj;\u001eS{\u007f\n4?kH]]e\u0011~",
         "sP\u007f@W}x_n\u000f6ssTjU",
         "U9\u0019e34[0^m4/\u00161\u0013,\u0019\u0017l\u001aF<b\fZ\u0016_}i8p\fuX\u0002\u001dI\u001aN:(\r\u000f,PC\u0010j^\tO_\u00147AmZd\u000e\u000ei\u001fpD6\u0002b$\u0003k)k^%N^>\u0010n\nC{i\u001cA)qB\u0013,N8\\X\r(v\u0016Sl)\u0012t=C;\u00027]\tO8k",
         "{\u0003tX\\'p\fe\u00170$~\u000egX\u001c",
         "q\u0012c_rEz\u001dr\u0010\u0018Fn\u0011y[",
         "9#a%\u0005O7*&-\u0002Tz+klU\u0018\u0007\u0013,\u001d\u001d\u0015\u001e\u0017:\u000f&Kg+;|\u000eO\u0012\u000f>?<P\u0007'~\n>J7\r';:Z\u001f\u0002\u0018\u0006\u001aQ\u0016\u0012y*\u0000e\u001c%*\u001f)f0\u0001{\t\u0000U ,':\u001cD8\u0017\u0005\u001a)I$(5'Tg`\u0015\u001d\u001d>\u0017\u001c5w\u001d5cc-8; ",
         "\u0011-q\u001e^\u001f\u001f$6\u0016Y\u0004R%{Wm8Nx8$]\u0014\u0004==0x\u0006H\u0001nGf;%z\f\u0006P5\u0010|=\u001e\u0007C\f\u0004g#U\u001d\u0016\u0006\t\u0019v\b\u0012)\u000e8s\nJ/4\u0012f;.\u000e\nK\\\u00042\u0002\u001e@{\u0002\u0012\f0\u0014}7$\u000e&8_4\u000f\"\u0011\u0002O2\t\u00070\u0018\u007f3\u0018\u0001fFd",
         "t\u0001g\u0004?&\u007f\bg\u0017[*2C7\u0011+\u0005%\ri\u0011\u0012\u0012!+r\u00017\u000e'\u0001z\u0012\"\u0005cRX\u0017<\"%\"a\u000b\u0019.\u007f\u0006k\f=%\u007f\fJP\u001d\u0015S\u000fFZ!\f\"\u0006p\u0004\u0015\u0005~\u0015O.\u0005)O/h\u0011 ~l\u0004L\f'uD=a3\u0000-a(e7\u0012\u0017O\u0017C/0s\u007f\tIka0q\u0012jU?)x\t\nR#+!\u0006nW#%zo",
         "$\u000e>@0]\"\u001c*?5\u001fj\b\u0011{\nI;&\u0010y\u0000\u000e\n\u000b\u0017G?q\u0016;sA\u001ch\u001d^\u0010Z\u0001L,\u0002\u000eg\u000fK*Z\u0014~2K8-\nt!L?+(ylL#\u0005![\u000e~ \u0016\tA\u001bn>_*b(A#%4\u0005=k\u0004<\u0011B\u0013\u0002=\u0017\u0005CaT\u001a-pB,}\u0017\u001dN\u0006(Wy\u000e*\u0003(Y\"gt@?N&Y*Y6UFX#Xl\f-\u0003,\u000f23",
         "\u0014\u0003:\\a0\u0012\u0011.#drZ6\nrj\fK\f\u0016E`>\u0015\u0003*B|\u0010'3/o{\u0002\u0018V'^;\u0012=36og&\u001f\u00125jJ13\u0013qB}#$R7\u001a~5$[\u0015FD\u0015'(rx}a\u000b\u000b\u0015Il\u0019-\u001b\u0013sX\u0004\u0013,!@S%3\r\u0013_Z0\b\u0011u\u001cG\u0014\u0017/J\\9`N\u0017&_|!vS2G>7\u0012V2Ie^",
         "G\\rYnwANf&k5\t{=@awJtibwc\u001dKHFqiDsZTU!b_FJ0(jUgLDSJ[FaOEL\f@_kKDX[Tpk\u001f\u000bL\u0018cfwJmFO \u001d\u007fIys$IK@mO%C[S\\jHtI^eku_QYvNAh^\u0002\u001cqvXU<Bh\u007fC5;^j&LQ>^d}%",
         ":\u0005&]\n\u000e(I#P2\n6S<O[\u0006\u000f]<__`hL<\u001d[\u0004mL2F2",
         "\u001d\u000b\u001fQ!|Z\u0003BG]xAF1T!b{]5Q:p[:AJ2dG\u0004\u001fS;\u007f'\u0001\u001aD\"y\u0017AD\n>\u0019",
         "&O4\\]\nuG3\u0019`Q:Z\u000f 1_DK5<\u0006Uv\u0015:\u0000\u0001IX'\n\u0005,NJ\u0018o\r\u001d\u000eZ=\n\u001c,Rn\u001f+\u001f)\u007fy3*[\u0001Hk$k\u001dYK}$b?\u0005q]'\u0011X;H)\u000b2?\nYQ-\"90mL\u0013\u0015\u000b\u0003fm349\u001cox\b(__r\\\u0017\u0016`PPp\u001f)\u001d\u0007Du\u0007SP\u0004R\u007f\f.\u0007\u0010Wgvc\u0004\u0006]l\u000b4\u0010\u0003E\u0016M2\u0011\u001fT&\rl_\u00034-\u0017\"\u001f\u0000\u0004mIl\u0003`\rn\u0012l\t\u0004\bn\u001c7`_YqJl\u000b\u0004V&\u0014S",
         "\u0002G99BF\u0001\u0002x\u0001ZG\u0001\u001f`mh\u0013GE88?\u0011\u001c\u000exa\u000fQB@d\u0001\u0004K\f\u0000g1D\u0015B\u001c\u0007",
         "_\u0000qR\u0006\u000f\f\u00175\u0012l!&\u0001\u001b\u007f\r\u0018\r\u001awtQJ\u001c9\u0015jS*;\u001e.U\tK_9-\\\u001dK;9pN%(\u0013'\u001a\u0013\u0013*+4#E\u0011\u0017 G \u0012\"\u001e,\u001e\u0005T \t;\u0016\u0017r4\b=){d(\u0016\"F(T\u001e\u001d^:-s<5\f@\u001bu,\u0018(>:\u0017,\u0003\u00025\n.R\u001d\u0018\u00035\u001e\u0003\u0018\u0007\u001eJ\u0014\u0013\u001c\u001f\u0019tJ\n\u0015\u0004y",
         "\u001aEr\f\u007fBV\u001ccT\u0002\u001aF\\}\nn(\u0010\u001e!P?\u007f\u0010Al\u0012bOP\u001f\"\u000e\u0002",
         "<Z]Wi6p\u0003L\u000f\u0014n`CRQx\\6\u0001\u000e\u000b(\u000b6^CIt;v\u0000\rU\u0014",
         "x``\f3~49qTN&$yo\n\"\u0014s>4T~Cyai\u00044>.ul\u001cN",
         "-\u001b\u0013r?ps@\u0011h\u0007(=S8uYvx\u001f\u00190>p~\u0018\u0011oH\fk\u001c4}U)M=\u0017AY.I\u0015\u0017S65c\u000e\u0014]]t)\u00017r7wx;\u001fO^&)BOb@\tH<\u001cI{\u0014x%?s6\u0015ZG\u0014J}\nr\u001c\tga\u0000I\u0015>7\u007f\u0003c\u001a/iftc.9\r:,a\u001bDp84r\u0014u",
         "B@\u000e\t6\u0014\u000e\u0019\u001fQKL\u001eY\u0001\u000f'~I\u001eZQt)CA\u0007\u00011T\u0014U\u0002\u0019K",
         "E\u0010$\u000bk\"\u0015O=\u0004\u00197NN(\u007fx/Rt y~.CL*5'=SR8\u0005v8LOG\u0005}5@R:Ri0X(",
         "\u000f\u0007|^\u001di[R{\u0013!lOO.=lLX\u0018\u00023{R\f\"1\u0003Mj\u0000;\u000f&~f'X)<CB\u0012\u001d\u001f_ex \u001c\u00188dI)%'\u0013by\u0007\u0000\"\u0000Gm8\u0004\u0005\u0007LY(\u000e\u0005?k[\"9&\u0005a5:3?9mT_\u0011\u0005\tlB?2\u0019Zn4\u001a23\u0007\u0010D\u0011/\u007fc\u001bv\f\u001e#]Eo\u0005\u0005CSEo\n\u0019>\u0004Qj\u0012c",
         "\u001f=ka7\u000b\u001b9blZU^( N+\t \u007f\u0002?k\u0000\u0017T\u0018|>b)x`odR=djn\u0006T\u001fbbx\u0006J<A?hj\u007f,_1~#z)U*A(q\u0003J>5\nA |5F8k\u0012o0f=p,|>\u007f\u001b~7}9j4\bJZ+\u007f\u0000i\u0002fk>3a?`\u001d\u0005`O\u001dy;;>V\u0014b[<\"TMm?9\"Z\u0016\u0004",
         "\u0002nk\u001eK.N7zF6v^wd\u0018ZD\t74E\u0006\u0013\ns`@_w\u000fsn\u001b6",
         "Mq?\u0018\u0013WN4~ \u000bVN)fL9\u0000\fp>\u001an\u0002J->I\n\u0007J#e ",
         "\u00186[O1J\r3\u001f\u0013M_\u001c yB)M\u001c\\NI1LO.MV}\u0001q",
         "DRw;\u0018E\b\u000bfce\u001d\u0018Kx=\t/O\f#`\\xES~3\u001f\u0005\u0012G{+e"
      };
      g = var4;
      String[] var5 = new String[42];
      var5[2] = "java/lang/Boolean";
      var5[4] = "java/lang/Integer";
      var5[5] = "java/lang/Float";
      var5[9] = "java/lang/Long";
      var5[10] = "java/lang/Void";
      var5[12] = "java/lang/Double";
      h = var5;
   }
}
