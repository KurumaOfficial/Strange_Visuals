package me.mioclient;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectCollection;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.util.crash.CrashException;

public final class MioType1682 implements MioContract1416 {
   private static final MioType1786 m$$wmOQherYlA1stEepUBrGTRrNOu3ASn0xEznf8E8gAjAUva5R7fZ3Uvh72fGf0KGfo6v96o4qULyE4T4NUoPKRDtMZ1WJxDGnJ = new MioType1786();
   private static RenderDispatcher m$$jxSvxIGulpyl6xaGAHWvFmO1EncvMwDjXV2xhz4PemRZSDdoj9dxi7yJMXDFlqpYKUVANeDfUAFw6fHhi1wQBAAzkGsug97oi;
   private static MioType1727 m$$GtumiE1eJlWfGzOIBymwNfCycEeUj4m9yy3Wn4KRzgn0dxtUC7xZCBzMaV4XNB6gqlzikJfTSbBubSBTYcFXfQr17zC7b88Ye;
   private static MioType1727.MioType1729 m$$RwiKpY35cv4d6LGi7wQQsf3AxBQRU1b6msKsBsy32jJn3uKiC82aQDXnpwXxUGLhH93pcTN3xQmLNLsi5okKK1jkXYsedbDAS;
   private final Object2ObjectOpenHashMap m$$T9B3qjC2eUlnJC3OyYQ6ouUEhXd2YLrB4VSkNgdMJ2RJL6kgVlUkSYQ7MnelDt6ffTnMytlI7R9YJgv0t925qGvxVppYrH6Cy = new Object2ObjectOpenHashMap();
   public boolean m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ;
   public boolean m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE;
   private static int protectionSeed = 418835618;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType1682() {
      String var10001 = recoveredText$0();
      MioType1184 var3 = new MioType1184();
      String var2 = var10001;
      MioType1682 var1 = this;
      var1.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3);
      var10001 = recoveredText$1();
      MioType0395 var6 = new MioType0395();
      String var5 = var10001;
      MioType1682 var4 = this;
      var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
      var10001 = recoveredText$2();
      MioType0673 var9 = new MioType0673();
      String var8 = var10001;
      MioType1682 var7 = this;
      var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9);
      var10001 = recoveredText$3();
      MioType0601 var12 = new MioType0601();
      String var11 = var10001;
      MioType1682 var10 = this;
      var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var12);
      var10001 = recoveredText$4();
      MioType0140 var15 = new MioType0140();
      String var14 = var10001;
      MioType1682 var13 = this;
      var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15);
      var10001 = recoveredText$5();
      MioType0777 var18 = new MioType0777();
      String var17 = var10001;
      MioType1682 var16 = this;
      var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17, var18);
      var10001 = recoveredText$6();
      MioType1667 var21 = new MioType1667();
      String var20 = var10001;
      MioType1682 var19 = this;
      var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21);
      var10001 = recoveredText$7();
      MioType0329 var24 = new MioType0329();
      String var23 = var10001;
      MioType1682 var22 = this;
      var22.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23, var24);
      var10001 = recoveredText$8();
      MioType1640 var27 = new MioType1640();
      String var26 = var10001;
      MioType1682 var25 = this;
      var25.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26, var27);
      var10001 = recoveredText$9();
      MioType0704 var30 = new MioType0704();
      String var29 = var10001;
      MioType1682 var28 = this;
      var28.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29, var30);
      var10001 = recoveredText$10();
      MioType0749 var33 = new MioType0749();
      String var32 = var10001;
      MioType1682 var31 = this;
      var31.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var32, var33);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var1, Runnable var2) {
      int var5 = -1601293873;
      String var4 = var1;
      MioType1682 var3 = this;
      MioContract1620 var10000 = var3.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var4, var5);
      Runnable var7 = var2;
      MioContract1620 var6 = var10000;
      var6.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var7);
   }

   public MioContract1620 m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(String var1, int var2) {
      String var4 = var1;
      Object2ObjectOpenHashMap var3 = this.m$$T9B3qjC2eUlnJC3OyYQ6ouUEhXd2YLrB4VSkNgdMJ2RJL6kgVlUkSYQ7MnelDt6ffTnMytlI7R9YJgv0t925qGvxVppYrH6Cy;
      return (MioContract1620)var3.get(var4);
   }

   public void m$$DY5po8t7kDHWz3ed5WkzfZIIWIE46e70p5qgOYmigVAM5uikpHGjIcVN0n4lSyIWJ8PmZMvhSV1sGymIawnslE56MRK2OaZWO(int var1) {
      Object2ObjectOpenHashMap var5 = this.m$$T9B3qjC2eUlnJC3OyYQ6ouUEhXd2YLrB4VSkNgdMJ2RJL6kgVlUkSYQ7MnelDt6ffTnMytlI7R9YJgv0t925qGvxVppYrH6Cy;
      ObjectCollection var6 = var5.values();
      ObjectIterator var2 = var6.iterator();

      while (true) {
         ObjectIterator var7 = var2;
         if (!var7.hasNext()) {
            return;
         }

         ObjectIterator var8 = var2;
         MioContract1620 var3 = (MioContract1620)var8.next();
         if (var3 instanceof MioContract1058 var4) {
            MioType0546 var10 = (MioType0546)var3;
            MioContract1058 var9 = var4;
            var9.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10);
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var1, MioContract1620 var2) {
      MioContract1620 var5 = var2;
      String var4 = var1;
      Object2ObjectOpenHashMap var3 = this.m$$T9B3qjC2eUlnJC3OyYQ6ouUEhXd2YLrB4VSkNgdMJ2RJL6kgVlUkSYQ7MnelDt6ffTnMytlI7R9YJgv0t925qGvxVppYrH6Cy;
      var3.put(var4, var5);
   }

   public static MioType1727 m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik() {
      if (m$$GtumiE1eJlWfGzOIBymwNfCycEeUj4m9yy3Wn4KRzgn0dxtUC7xZCBzMaV4XNB6gqlzikJfTSbBubSBTYcFXfQr17zC7b88Ye == null) {
         m$$GtumiE1eJlWfGzOIBymwNfCycEeUj4m9yy3Wn4KRzgn0dxtUC7xZCBzMaV4XNB6gqlzikJfTSbBubSBTYcFXfQr17zC7b88Ye = new MioType1727();
      }

      return m$$GtumiE1eJlWfGzOIBymwNfCycEeUj4m9yy3Wn4KRzgn0dxtUC7xZCBzMaV4XNB6gqlzikJfTSbBubSBTYcFXfQr17zC7b88Ye;
   }

   private static RenderDispatcher m$$GDwIxZbgYOYg3cFxXrPc0aOaIWlJ30zikLgmBea6qv3pKCxwhwvJ5zOJO2k6zqNc1CQog4mCNGXemk7jToULJu3XicGLRK8R0(int var0) {
      if (m$$jxSvxIGulpyl6xaGAHWvFmO1EncvMwDjXV2xhz4PemRZSDdoj9dxi7yJMXDFlqpYKUVANeDfUAFw6fHhi1wQBAAzkGsug97oi == null) {
         MioType1786 var10002 = m$$wmOQherYlA1stEepUBrGTRrNOu3ASn0xEznf8E8gAjAUva5R7fZ3Uvh72fGf0KGfo6v96o4qULyE4T4NUoPKRDtMZ1WJxDGnJ;
         MinecraftClient var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         BlockRenderManager var10003 = var1.getBlockRenderManager();
         MioType1727.MioType1729 var10004 = new MioType1727.MioType1729(
            MioType1682::m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik
         );
         MinecraftClient var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         m$$jxSvxIGulpyl6xaGAHWvFmO1EncvMwDjXV2xhz4PemRZSDdoj9dxi7yJMXDFlqpYKUVANeDfUAFw6fHhi1wQBAAzkGsug97oi = new RenderDispatcher(
            var10002,
            var10003,
            var10004,
            var2.getAtlasManager(),
            MioType0339.m$$0NGOghpPJOSUGKNuWiGPNIy1LaOspwATAPgKFFejxtjsOlGElXo1zn4zdbWglBU2WkHVbZKYzsVdIIleNGYIkE3G20K50AkF2,
            MioType1175.m$$kPoQUKWGfQvvzrMZwtU633KvICEOJO0AqMxfXTVdIqgDSqIm7iNwBlT0GomGdcXzJR9KQipUNhrJrLWopypMoJMUlJJmlAzUu,
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer
         );
      }

      return m$$jxSvxIGulpyl6xaGAHWvFmO1EncvMwDjXV2xhz4PemRZSDdoj9dxi7yJMXDFlqpYKUVANeDfUAFw6fHhi1wQBAAzkGsug97oi;
   }

   public static MioType1786 m$$0i5wkBBy4yJh6YAXZVXf2sOfRS9MivZPe6KYHRx6vxPsoyRW1npa0wEkmtm5BXkSdgDFCt7xLjZQe01KsRqNXXvVTAk3HyWRI(int var0) {
      return m$$wmOQherYlA1stEepUBrGTRrNOu3ASn0xEznf8E8gAjAUva5R7fZ3Uvh72fGf0KGfo6v96o4qULyE4T4NUoPKRDtMZ1WJxDGnJ;
   }

   public static void m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(int var0, int var1) {
      short var10000 = 4099;
      m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik()
         .m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var0);
      int var2 = (-312604800 ^ var1 << 3) + 1636076 ^ var1;
      int var3 = Integer.reverse(var2) - protectionSeed;
      m$$0i5wkBBy4yJh6YAXZVXf2sOfRS9MivZPe6KYHRx6vxPsoyRW1npa0wEkmtm5BXkSdgDFCt7xLjZQe01KsRqNXXvVTAk3HyWRI(var3)
         .m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var0);
   }

   public static void m$$xAIpKq2CGe0lthao1l5QDgMYrcu1p6oROgELnJf3O7AOrpBVMR436RiXjTSwO6wkb08ZCEEBzGpSB9DuWtzF3vE9WgfhRNyrs(int var0) {
      int var1 = (1563180929 + (~var0 & protectionSeed) ^ var0 >>> 3) - 1675342472;
      RenderDispatcher var2 = m$$GDwIxZbgYOYg3cFxXrPc0aOaIWlJ30zikLgmBea6qv3pKCxwhwvJ5zOJO2k6zqNc1CQog4mCNGXemk7jToULJu3XicGLRK8R0(var1);
      var2.render();
      int var3 = 724740256 - (-418835619 | var0) ^ var0 >>> 1;
      MioType1786 var4 = m$$0i5wkBBy4yJh6YAXZVXf2sOfRS9MivZPe6KYHRx6vxPsoyRW1npa0wEkmtm5BXkSdgDFCt7xLjZQe01KsRqNXXvVTAk3HyWRI(var3);
      var4.onNextFrame();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "Zk\u0012bEiTbUjBr\u0019c\u0018+[nqZ\u0004[hrPofn\u0019dVZtVKrg6rkeRp={W_TgCd<\\lb7M6mv\u0002i~Y`_\u007f\u007fh?tr\u007f<\u00047zBB7q||g\\6\n`\u0014Vg[DE\u001fiCMkL\u00180\u0007KSh\u0018I\u0007IFaC";
      g[1] = "\u0014d:$c\u0004\u001am},d\u001fWl0ms_0dc\u0004H\u0018\u0013EW\n\\%\b{ 'A\"=e_\u001d:\u0018\u0017Y,0`\n0F#\u0000~8)uC\u000eYRNyg\r^_3Y@x]R\u001aG-&r-\u00153n9^X\rOM:^,\u0012RQ0B(Je@\bl#<D#pd]5gR0>";
      g[2] = "MD/\u0016\u001a\u0014FK>Y}\u0016S@>\u0012F";
      g[3] = int.class;
      h[3] = "java/lang/Integer";
      g[4] = "~?JYv_p6\rQqD=7@\u0010e]}m*\u0000~b+.\u0001AVv[\u000f\u000ew}h$\u0000-rK\u0007J\fTuhx~;\u001e\\UcU\nVsk\u0002y\u001e\tMI\u0004w3\u0002[/JZ5\u0000|mx!8RQL}K/\u0014yT@*0\u0017PJY{\u0013\b\u0007{\u0000|9SDkX{\u001f Z/";
      g[5] = "IPpb@>MMps]>\u000eB?dZ\"TM29A5JA=c]yoF4rM#\u0012k<}K4Tk.r@\u001fAW6ZO'";
      g[6] = "W\u001a\u0003z 7\\\u0015\u00125A9W\u001e\u0016o";
      g[7] = void.class;
      h[7] = "java/lang/Void";
      g[8] = "x\u0003KV.nx\u0003\\\n\"abH\\\u0014\"te9\u000eIu?\"";
      g[9] = "\u0012Hqg%0\u0019G`(X(\n@ia";
      g[10] = "\f\u001eHE\n\t\u0002\u0017\u000fM\r\u0012O\u0016B\f\u0016\u0007\u0019\u001a.D\u000b<R\fVa&\r\u001b\u0014?r\u0010\u0013V4\u001f\u001cWVU<4])-,\u000b)E\u000b\u0014\u0013\r\u0000\u0011$\u0011\n\u0014\u0012R\u0019\u000e&\u0019R\\\t\u00042.7g+!\u0006K_l\u0015PTJ)g(51\u0013\u0016\u001c4%\u0005,\u001fK\"*\u0013\u0010\u000fo)4\u000e-Wk\u0002";
      g[11] = "*r(3-x*r?o!w09?q!b7Ho,p";
      g[12] = "`=rv\u0016:`=e*\u001a5zve4\u001a }\u00077iMj9";
      g[13] = "\u0014#\u0003-\u0002\u0006\u0014#\u0014q\u000e\t\u000eh\u0014o\u000e\u001c\t\u0019@4Y";
      g[14] = "|H\u001a@\"crA]H%x?@\u0010\t\u000eOfhQA\u0000:^@q\u001e'K~IeK\u00054'jPF2]c\u001aCY~bs^\\{\u0002I_KRj\tCS\u001aAG\tCIiSG*_bL`j\n[TZ]\u0015\u0006E@O_l\u0001;#J\\{}Ue}~A,j%x\u0003`\u0007iE\u0014q`\n";
      g[15] = long.class;
      h[15] = "java/lang/Long";
      g[16] = "\u001d(`8P#\u0016'qw,:\u0019'w;\u0012*";
      g[17] = "\u0001w2\f;i\u001f\u007f(C\\h\u000ed%\u0019zn";
      g[18] = "/\u0017LX~*+\nLIc*h\u0005\u0003^d62\n\u000e\u0003\u007f!,\u0006\u0001Ycm\t\u0001\bHs7\u0005\f\u000eAu 2\n\rC";
      g[19] = boolean.class;
      h[19] = "java/lang/Boolean";
      g[20] = "\u001b\u007fw\u001eEl\u0015v0\u0016BwXw}WNf\u001fq*8}e .\u0017'|k2Jh=}s\u0006^l@_Q5+ \ncm\u001e+\u00031\u0014N$I/\u0000fs\u0011T>>U7\u0007+*?cmBj=\nnu9U*\u0006\u001ba1S2\u0010Ah\u001b,2)TH'i6\u001a~YFu;*\u00143\u0007Q<K^";
      g[21] = "=!\u000b0\u0016\u00043(L8\u0011\u001f~)\u0001y5,74\u0017<7;\u0018wt\u0007F(\t\u0015c'\b\u001e9|d.5_\u0017\u0015i\u001f*.c\u0015\\dI\u00018\"D\u0013\u0007\u00197,K\b.9\u0018%\u0012\u00075]\u0016\u000bM56 =\"U\u001469i1T30>\u001a\u0006q1\t1:|u61!<\u0001\u0014\u001e\u0013,\u001b\u0007U2;";
      g[22] = "@\u0005~K\n\u0006D\u0018~Z\u0017\u0006\u0007\u00171M\u0010\u001a]\u0018<\u0010\u000b\rC\u00143J\u0017Af\u0013:[\u0007\u001b`\u00055L\u0005\u001bF\u0003";
      g[23] = "Zn\u0000\u0000Fo\u0001p\fnY9JaY>}g4}X\"Sd'm5\bzT 9\t$Vq+M!\u0001\u0007h\u0003L\u001a%Mw\u000f<\"RqI6c[^P.\u001fc8QP\u007f![\f\u0000M[&X+SN)=Y\u001bQs[9^%\u0001`PY?# Nr\u001a:?\u001e~g?f8-N/'ae\u0017A,\u0016pU\n^uf";
      g[24] = "T\u007fE$4h\u0010o\u00190Mk\u0003x\u001c.!YQ>Mtq\u000eRz\u0019+'jP}\u001dyM";
      g[25] = "\b\u000e<\u0018\")S\u00100v=\u007f\u0018>\u0019'3\u0001\t\u0004\u0005\u001093W\u000b9\u0017%\u001de;<:\"\u000fZ^4\u000bb\u001f\u007f;%:>+]\u001a&?\u0013<q\u001bb\u0017$.fZ$O'8fS\u0006\u0013\u001d\u0018e a-$lI\u0003\u0006\u001c5\u0014o\u0013\u0000&\u0001\tQ$2\u0015\n(q\u0005\u0000\n\u0003=J\u0019fI\u001e\u0019U'YHh6^\u001b<\u0015ghUbg\u0006<1W\u001be\n324^'\u0013:9P\\ \u0017hS";
      g[26] = "~3t\u007fy\u0005~\u007fs;B\u001f#sw .-q5(\u007fyz~}q,+\u0003)v~.B";
      g[27] = "0HC<\r+kVOR\u0012} Ng2H\u00036EYhM\u000bMt\u007f\u0014\u000e4@|Z\u001c\u001a\u000f1Z\u001bj>!BTi\u0010L\f`]Gm/.wJk\u000b\u0006,gXW(7\bIHdo\t\u0014f\u007fe\u0003.\u0015L\u001d\u0018(5\u0016P\u001a}\n.\u0017C@Km&3EhD\u001eK0ioIi(\u0001c]&lG4f]C1Hjm$\u001c6\u0012k5I\u001dh\f(\f\u001aV6\u00152u\u0018Z9\u0016Q";
      g[28] = "A_4\u0010\u00190\u0015A/Tg+F]4l[\"\u001a@5\\]#ORH";
      g[29] = "(\u0018y=*T\u007f\\:;WVx\u0019kb;d*^3=m3)\u001bng=W+\u001cj5W";
      g[30] = "j\u001f\u0003%u=jS\u0004aN'7_\u0000z\"\u0015c\u001e\\$Ns;\u001a\u001b$,8#\u0012]\u001d";
      g[31] = "W\tb8:N\u0000\u0015>:Yq\"\u0001SR8H\t\u001a?Yd\u001a\u00189]Gfz?\u001efx<\u001b[9eq(\u001b?98c\u0010x\u0017'R>&z/4kh$G$Gh?\u0017N(\u001eMy\u0015Y?\u0016__\u0001X9)3I\u001dF&F`y+MZ:e^\te\b@SX\u0019H,>r:\u0019S\u00065B\u00033\u001b\f\u00102|aE\u0019\u0012\u00029=F\\@o8cX\u001fy";
      g[32] = "0\nw\u001b\u0005*2\u0006x\u0018f6\"Vj\u0002\u00077b=r\u0014$-K6W\u0004\u0002#b0W\u0017?\u0014\\J.),\u0011w(Y\u0013\n\rv;tIX\u000fB1t\u0007\u001d\u0013s$_7(bT\u001eM<*\b4$X'\u0004!V\u0019H\u001a+nv\u001aWE44r8}@*\bp>](&\u0019H\u0007R)\f<l\u0010zy\fn2\u0003~E\u001a<~\u0003\u0013E\u00186l\u0010wG\u001f2>z";
      g[33] = "7\u0000\u0010A#Zi\u0011GTYYe\u0004\u0007]\"'g\u0012\u001a\u000b?\u0017k[\u001fBY";
      g[34] = "%\u00040jz\u0011q\u001a+.\u0004\f&\r\n{t\u0010O\u001a-{j\\6\f0pvl";
      g[35] = "2'17Wa;#4h=bsa\u0012\u0017ll\rp(\u000b[f?.'7\\z\u0011\u001c\u00172q}\u0003#r:@=\u0013\u0006\u0017+qa'$6(tL0\b7l\\{\"\u001fv*\u0004x4\u001f\u007f\bXB\u0014\u001c\fof{`0/\bWj\u0018\u0016?\u000em^\u0005(\b<^U$\b)\u000eA\\135h\u0002A\u0015,\u000bWPw') 'Q9-vNkCb='*iDfoM";
      g[36] = "Ie0#m\"\u0003:jc\ta\u001e!dgrvsemx3\"\u001ed3fp\u001bI;l'0vHerd\t";
      g[37] = "JP\\ n=\u0011NPNqkZ\u0004Xsk$<vHre\u0005\u0016\u0002h\u0007D\u0015(lWto\u0000\u0018fb\u007fQ&\bna#*\u0004'|c>*9\u0006dB)e\u001d)\u0005_6}\u007f\tqZ+h\"Kvi-O+\u0019pw\u0005hx\u0006x[\u001cM*N\u0005z5N>0li0J\u001b?_\u0002\u000ee\u0018,}9tp\"L\u0005Tu.<\u000f<\u00035-*\u000fZG%q>v";
      g[38] = "/Or\u001f;bq^%\nAgiS\u0018R..yR(T/{k/$\u0001pri\u001f\"\u0000%`\u0014\u0013w_,b$\u0015v\n>\u001f";
      g[39] = ")Ob\u001b\u0002)%\u0006gRdx>PxI\u0018~8=lMTa,\\y[\u001dfB";
      g[40] = "$Z\u000bPCvzK\\E9drFa\u001dV:rGQ\u001bWo`:]N\bfb\n[O]t\u001f";
      g[41] = "\u0012j\u0001\u000e{PIt\r`d\u0006\u0002I(\u001f@Z|l\u000b1F{A=\u000f.qzT^\u000fXhmGG;\u0004C\u0011\u0016t\u0005\u0003EEKL\t\t?SP=\u001c#JZQf\u001b\u001eC\u0017\\A&';I\u0010t\u001d&j\u0013e_\u0003\u000f=Oe@+0lOM9\u0006<fwjD\u0019[QKEI :B\u001at>dZeO\u0014?\t[;QW\u0006Y\u001ds\u0012Sa\u000eY0\u0014.";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "outline";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "solid";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "rainbow";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "gradient";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "bloom";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "custom";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "sky";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "dof";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "blur_mask";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "bloom_mask";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "glowy";
   }

   static {
      String[] var21 = new String[]{
         "i\u00e8\u00c7E\u00dc%\u00b1\u0019",
         "U\u0092$",
         "4\u0097bd\u00b7",
         "\u0012H3\u00e2\u00e3",
         "1\u00absVH\u0006P",
         "\u00a2\u00a3(\u00dbw\u00ec",
         ",\u00a1\u00e1",
         "\u0011\u00bfyd\u00ab\u00dd\u00a0\b2",
         "GH\u00a9\u0087\u00da",
         "V\u0018\u008b\u008d\u009el~X|-",
         "El^:X\u00c8*"
      };
      c = var21;
      String[] var22 = new String[11];
      d = var22;
      long[] var23 = new long[]{
         2090852553129764221L,
         6433002455383287545L,
         -4141136902351176719L,
         5147114418163953128L,
         6629933555639797907L,
         -2048769487583655516L,
         -315787062215816094L,
         1966805933121665051L,
         3971663110909297636L,
         6348222619844520591L,
         6014705681878034703L
      };
      e = var23;
      Integer[] var24 = new Integer[11];
      f = var24;
      Object[] var25 = new Object[]{
         "Zk\u0012bEiTbUjBr\u0019c\u0018+[nqZ\u0004[hrPofn\u0019dVZtVKrg6rkeRp={W_TgCd<\\lb7M6mv\u0002i~Y`_\u007f\u007fh?tr\u007f<\u00047zBB7q||g\\6\n`\u0014Vg[DE\u001fiCMkL\u00180\u0007KSh\u0018I\u0007IFaC",
         "\u0014d:$c\u0004\u001am},d\u001fWl0ms_0dc\u0004H\u0018\u0013EW\n\\%\b{ 'A\"=e_\u001d:\u0018\u0017Y,0`\n0F#\u0000~8)uC\u000eYRNyg\r^_3Y@x]R\u001aG-&r-\u00153n9^X\rOM:^,\u0012RQ0B(Je@\bl#<D#pd]5gR0>",
         "MD/\u0016\u001a\u0014FK>Y}\u0016S@>\u0012F",
         int.class,
         "~?JYv_p6\rQqD=7@\u0010e]}m*\u0000~b+.\u0001AVv[\u000f\u000ew}h$\u0000-rK\u0007J\fTuhx~;\u001e\\UcU\nVsk\u0002y\u001e\tMI\u0004w3\u0002[/JZ5\u0000|mx!8RQL}K/\u0014yT@*0\u0017PJY{\u0013\b\u0007{\u0000|9SDkX{\u001f Z/",
         "IPpb@>MMps]>\u000eB?dZ\"TM29A5JA=c]yoF4rM#\u0012k<}K4Tk.r@\u001fAW6ZO'",
         "W\u001a\u0003z 7\\\u0015\u00125A9W\u001e\u0016o",
         void.class,
         "x\u0003KV.nx\u0003\\\n\"abH\\\u0014\"te9\u000eIu?\"",
         "\u0012Hqg%0\u0019G`(X(\n@ia",
         "\f\u001eHE\n\t\u0002\u0017\u000fM\r\u0012O\u0016B\f\u0016\u0007\u0019\u001a.D\u000b<R\fVa&\r\u001b\u0014?r\u0010\u0013V4\u001f\u001cWVU<4])-,\u000b)E\u000b\u0014\u0013\r\u0000\u0011$\u0011\n\u0014\u0012R\u0019\u000e&\u0019R\\\t\u00042.7g+!\u0006K_l\u0015PTJ)g(51\u0013\u0016\u001c4%\u0005,\u001fK\"*\u0013\u0010\u000fo)4\u000e-Wk\u0002",
         "*r(3-x*r?o!w09?q!b7Ho,p",
         "`=rv\u0016:`=e*\u001a5zve4\u001a }\u00077iMj9",
         "\u0014#\u0003-\u0002\u0006\u0014#\u0014q\u000e\t\u000eh\u0014o\u000e\u001c\t\u0019@4Y",
         "|H\u001a@\"crA]H%x?@\u0010\t\u000eOfhQA\u0000:^@q\u001e'K~IeK\u00054'jPF2]c\u001aCY~bs^\\{\u0002I_KRj\tCS\u001aAG\tCIiSG*_bL`j\n[TZ]\u0015\u0006E@O_l\u0001;#J\\{}Ue}~A,j%x\u0003`\u0007iE\u0014q`\n",
         long.class,
         "\u001d(`8P#\u0016'qw,:\u0019'w;\u0012*",
         "\u0001w2\f;i\u001f\u007f(C\\h\u000ed%\u0019zn",
         "/\u0017LX~*+\nLIc*h\u0005\u0003^d62\n\u000e\u0003\u007f!,\u0006\u0001Ycm\t\u0001\bHs7\u0005\f\u000eAu 2\n\rC",
         boolean.class,
         "\u001b\u007fw\u001eEl\u0015v0\u0016BwXw}WNf\u001fq*8}e .\u0017'|k2Jh=}s\u0006^l@_Q5+ \ncm\u001e+\u00031\u0014N$I/\u0000fs\u0011T>>U7\u0007+*?cmBj=\nnu9U*\u0006\u001ba1S2\u0010Ah\u001b,2)TH'i6\u001a~YFu;*\u00143\u0007Q<K^",
         "=!\u000b0\u0016\u00043(L8\u0011\u001f~)\u0001y5,74\u0017<7;\u0018wt\u0007F(\t\u0015c'\b\u001e9|d.5_\u0017\u0015i\u001f*.c\u0015\\dI\u00018\"D\u0013\u0007\u00197,K\b.9\u0018%\u0012\u00075]\u0016\u000bM56 =\"U\u001469i1T30>\u001a\u0006q1\t1:|u61!<\u0001\u0014\u001e\u0013,\u001b\u0007U2;",
         "@\u0005~K\n\u0006D\u0018~Z\u0017\u0006\u0007\u00171M\u0010\u001a]\u0018<\u0010\u000b\rC\u00143J\u0017Af\u0013:[\u0007\u001b`\u00055L\u0005\u001bF\u0003",
         "Zn\u0000\u0000Fo\u0001p\fnY9JaY>}g4}X\"Sd'm5\bzT 9\t$Vq+M!\u0001\u0007h\u0003L\u001a%Mw\u000f<\"RqI6c[^P.\u001fc8QP\u007f![\f\u0000M[&X+SN)=Y\u001bQs[9^%\u0001`PY?# Nr\u001a:?\u001e~g?f8-N/'ae\u0017A,\u0016pU\n^uf",
         "T\u007fE$4h\u0010o\u00190Mk\u0003x\u001c.!YQ>Mtq\u000eRz\u0019+'jP}\u001dyM",
         "\b\u000e<\u0018\")S\u00100v=\u007f\u0018>\u0019'3\u0001\t\u0004\u0005\u001093W\u000b9\u0017%\u001de;<:\"\u000fZ^4\u000bb\u001f\u007f;%:>+]\u001a&?\u0013<q\u001bb\u0017$.fZ$O'8fS\u0006\u0013\u001d\u0018e a-$lI\u0003\u0006\u001c5\u0014o\u0013\u0000&\u0001\tQ$2\u0015\n(q\u0005\u0000\n\u0003=J\u0019fI\u001e\u0019U'YHh6^\u001b<\u0015ghUbg\u0006<1W\u001be\n324^'\u0013:9P\\ \u0017hS",
         "~3t\u007fy\u0005~\u007fs;B\u001f#sw .-q5(\u007fyz~}q,+\u0003)v~.B",
         "0HC<\r+kVOR\u0012} Ng2H\u00036EYhM\u000bMt\u007f\u0014\u000e4@|Z\u001c\u001a\u000f1Z\u001bj>!BTi\u0010L\f`]Gm/.wJk\u000b\u0006,gXW(7\bIHdo\t\u0014f\u007fe\u0003.\u0015L\u001d\u0018(5\u0016P\u001a}\n.\u0017C@Km&3EhD\u001eK0ioIi(\u0001c]&lG4f]C1Hjm$\u001c6\u0012k5I\u001dh\f(\f\u001aV6\u00152u\u0018Z9\u0016Q",
         "A_4\u0010\u00190\u0015A/Tg+F]4l[\"\u001a@5\\]#ORH",
         "(\u0018y=*T\u007f\\:;WVx\u0019kb;d*^3=m3)\u001bng=W+\u001cj5W",
         "j\u001f\u0003%u=jS\u0004aN'7_\u0000z\"\u0015c\u001e\\$Ns;\u001a\u001b$,8#\u0012]\u001d",
         "W\tb8:N\u0000\u0015>:Yq\"\u0001SR8H\t\u001a?Yd\u001a\u00189]Gfz?\u001efx<\u001b[9eq(\u001b?98c\u0010x\u0017'R>&z/4kh$G$Gh?\u0017N(\u001eMy\u0015Y?\u0016__\u0001X9)3I\u001dF&F`y+MZ:e^\te\b@SX\u0019H,>r:\u0019S\u00065B\u00033\u001b\f\u00102|aE\u0019\u0012\u00029=F\\@o8cX\u001fy",
         "0\nw\u001b\u0005*2\u0006x\u0018f6\"Vj\u0002\u00077b=r\u0014$-K6W\u0004\u0002#b0W\u0017?\u0014\\J.),\u0011w(Y\u0013\n\rv;tIX\u000fB1t\u0007\u001d\u0013s$_7(bT\u001eM<*\b4$X'\u0004!V\u0019H\u001a+nv\u001aWE44r8}@*\bp>](&\u0019H\u0007R)\f<l\u0010zy\fn2\u0003~E\u001a<~\u0003\u0013E\u00186l\u0010wG\u001f2>z",
         "7\u0000\u0010A#Zi\u0011GTYYe\u0004\u0007]\"'g\u0012\u001a\u000b?\u0017k[\u001fBY",
         "%\u00040jz\u0011q\u001a+.\u0004\f&\r\n{t\u0010O\u001a-{j\\6\f0pvl",
         "2'17Wa;#4h=bsa\u0012\u0017ll\rp(\u000b[f?.'7\\z\u0011\u001c\u00172q}\u0003#r:@=\u0013\u0006\u0017+qa'$6(tL0\b7l\\{\"\u001fv*\u0004x4\u001f\u007f\bXB\u0014\u001c\fof{`0/\bWj\u0018\u0016?\u000em^\u0005(\b<^U$\b)\u000eA\\135h\u0002A\u0015,\u000bWPw') 'Q9-vNkCb='*iDfoM",
         "Ie0#m\"\u0003:jc\ta\u001e!dgrvsemx3\"\u001ed3fp\u001bI;l'0vHerd\t",
         "JP\\ n=\u0011NPNqkZ\u0004Xsk$<vHre\u0005\u0016\u0002h\u0007D\u0015(lWto\u0000\u0018fb\u007fQ&\bna#*\u0004'|c>*9\u0006dB)e\u001d)\u0005_6}\u007f\tqZ+h\"Kvi-O+\u0019pw\u0005hx\u0006x[\u001cM*N\u0005z5N>0li0J\u001b?_\u0002\u000ee\u0018,}9tp\"L\u0005Tu.<\u000f<\u00035-*\u000fZG%q>v",
         "/Or\u001f;bq^%\nAgiS\u0018R..yR(T/{k/$\u0001pri\u001f\"\u0000%`\u0014\u0013w_,b$\u0015v\n>\u001f",
         ")Ob\u001b\u0002)%\u0006gRdx>PxI\u0018~8=lMTa,\\y[\u001dfB",
         "$Z\u000bPCvzK\\E9drFa\u001dV:rGQ\u001bWo`:]N\bfb\n[O]t\u001f",
         "\u0012j\u0001\u000e{PIt\r`d\u0006\u0002I(\u001f@Z|l\u000b1F{A=\u000f.qzT^\u000fXhmGG;\u0004C\u0011\u0016t\u0005\u0003EEKL\t\t?SP=\u001c#JZQf\u001b\u001eC\u0017\\A&';I\u0010t\u001d&j\u0013e_\u0003\u000f=Oe@+0lOM9\u0006<fwjD\u0019[QKEI :B\u001at>dZeO\u0014?\t[;QW\u0006Y\u001ds\u0012Sa\u000eY0\u0014."
      };
      g = var25;
      String[] var26 = new String[42];
      var26[3] = "java/lang/Integer";
      var26[7] = "java/lang/Void";
      var26[15] = "java/lang/Long";
      var26[19] = "java/lang/Boolean";
      h = var26;
   }
}
