package me.mioclient;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.MapRenderState;
import net.minecraft.client.render.MapRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.item.map.MapState;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;

public record MioType0737(int a, MapState b) implements MioContract1416, TooltipComponent {
   private static final Identifier m$$x5qU2Zix3COMW8svDYeRHa4KGyGp3pmO2qcVbj4unrXtUHrfEY7zC2hbRi9WZOV5Lb4VHzCshMXb3IPMDQ8UlkvfFkxsLtnfH;
   private static final MapRenderState m$$aMyhJVHVUHKPxT3A4KSteLs1X8D7WzW57Sjkjk7IKrvr4XlJAAiVBlgBrl9WdXJdQJ2tpi9UsOyvcr7RvdL1OjuuwvYiCSnbm = new MapRenderState();
   private static int protectionSeed = 913702;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public int getHeight(TextRenderer var1) {
      return 664790275 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1;
   }

   public int getWidth(TextRenderer var1) {
      return (194 ^ protectionSeed & 0xFF) << 24
         | (251 ^ protectionSeed >>> 8 & 0xFF) << 16
         | (63 ^ protectionSeed >>> 16 & 0xFF) << 8
         | 138 ^ protectionSeed >>> 24 & 0xFF;
   }

   public void drawItems(TextRenderer var1, int var2, int var3, int var4, int var5, DrawContext var6) {
      DrawContext var9 = var6;
      Matrix3x2fStack var7 = var9.getMatrices();
      Matrix3x2fStack var10 = var7;
      var10.pushMatrix();
      float var10001 = var2;
      float var13 = var3;
      float var12 = var10001;
      Matrix3x2fStack var11 = var7;
      var11.translate(var12, var13);
      int var14 = ((int)(b(9269, 3888575327644594763L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
         | (int)(b(78, 2691756111298205235L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
      var10001 = Float.intBitsToFloat(var14);
      int var15 = ((2101362011 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (2101362011 ^ protectionSeed ^ protectionSeed << 1) << 29)
         ^ protectionSeed
         ^ protectionSeed >>> 1;
      float var18 = Float.intBitsToFloat(var15);
      float var17 = var10001;
      Matrix3x2fStack var16 = var7;
      var16.scale(var17, var18);
      int var19 = (~(-1066408385 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535);
      var10001 = Float.intBitsToFloat(var19);
      int var20 = ((-432134012 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-432134012 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
         ^ protectionSeed << 8;
      float var23 = Float.intBitsToFloat(var20);
      float var22 = var10001;
      Matrix3x2fStack var21 = var7;
      var21.scale(var22, var23);
      RenderPipeline var64 = RenderPipelines.GUI_TEXTURED;
      Identifier var10002 = m$$x5qU2Zix3COMW8svDYeRHa4KGyGp3pmO2qcVbj4unrXtUHrfEY7zC2hbRi9WZOV5Lb4VHzCshMXb3IPMDQ8UlkvfFkxsLtnfH;
      int var10008 = ((int)(b(25335, 570692064348173448L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
         | (int)(b(18849, 8364542545842888669L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
      int var10009 = ((-2092941478 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-2092941478 ^ protectionSeed ^ protectionSeed << 1) << 29)
         ^ protectionSeed
         ^ protectionSeed >>> 1;
      int var10010 = -432008955 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed;
      int var35 = (~((64450 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (59007 ^ protectionSeed >>> 16 & 65535) & 65535;
      int var34 = var10010;
      int var33 = var10009;
      int var32 = var10008;
      byte var31 = 0;
      float var30 = 0.0F;
      float var29 = 0.0F;
      byte var28 = 0;
      byte var27 = 0;
      Identifier var26 = var10002;
      RenderPipeline var25 = var64;
      DrawContext var24 = var6;
      var24.drawTexture(var25, var26, var27, var28, var29, var30, var31, var32, var33, var34, var35);
      Matrix3x2fStack var36 = var7;
      var36.popMatrix();
      MinecraftClient var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      BufferBuilderStorage var38 = var37.getBufferBuilders();
      Immediate var8 = var38.getEntityVertexConsumers();
      Matrix3x2fStack var39 = var7;
      var39.pushMatrix();
      var10001 = var2;
      float var42 = var3;
      float var41 = var10001;
      Matrix3x2fStack var40 = var7;
      var40.translate(var41, var42);
      int var43 = -645923902 ^ protectionSeed;
      var10001 = Float.intBitsToFloat(var43);
      int var44 = (~(-1061165505 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535);
      float var47 = Float.intBitsToFloat(var44);
      float var46 = var10001;
      Matrix3x2fStack var45 = var7;
      var45.scale(var46, var47);
      int var48 = ((-423556988 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-423556988 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
         ^ protectionSeed << 8;
      var10001 = Float.intBitsToFloat(var48);
      int var49 = (~((17602 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (58943 ^ protectionSeed >>> 16 & 65535) & 65535;
      float var52 = Float.intBitsToFloat(var49);
      float var51 = var10001;
      Matrix3x2fStack var50 = var7;
      var50.translate(var51, var52);
      MinecraftClient var53 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      MapRenderer var10000 = var53.getMapRenderer();
      MapIdComponent var68 = new MapIdComponent(this.a);
      MapRenderState var57 = m$$aMyhJVHVUHKPxT3A4KSteLs1X8D7WzW57Sjkjk7IKrvr4XlJAAiVBlgBrl9WdXJdQJ2tpi9UsOyvcr7RvdL1OjuuwvYiCSnbm;
      MapState var56 = this.b;
      MapIdComponent var55 = var68;
      MapRenderer var54 = var10000;
      var54.update(var55, var56, var57);
      MapRenderState var59 = m$$aMyhJVHVUHKPxT3A4KSteLs1X8D7WzW57Sjkjk7IKrvr4XlJAAiVBlgBrl9WdXJdQJ2tpi9UsOyvcr7RvdL1OjuuwvYiCSnbm;
      DrawContext var58 = var6;
      var58.drawMap(var59);
      Immediate var60 = var8;
      var60.draw();
      Matrix3x2fStack var61 = var7;
      var61.popMatrix();
   }

   public int m$$ZaGxbvaMTBNTLdSUzjAhgPK77y27jZ9yS8UVkipD4uPOvyFJUVOHHd9VTDVaBMPUjEeGOSGDIXrSOsTDezWt6cgijhKq4uizH(int var1) {
      return this.a;
   }

   public MapState m$$oAPYIY5uYuN5A4HsuFadGvRPvPDFsIw3Pse7unV8XcjYFH3hH0txA239tFwvHctqbgyvny5TFxa9qH2DKcNcoSG4kuuuEDKVg(int var1) {
      return this.b;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 5758) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   private static void recordAuxiliaryMethod_a() {
      g[0] = "ZGB\u001b\u0016^ZGUG\u001aQ@\fUY\u001aDG}\u0005\u0006I";
      g[1] = "ED\u0017+#/GZ^H(4X_\b61rLe\u0004d*+";
      g[2] = "2E\u0000\f\u0006|2E\u0017P\ns(\u000e\u0017N\nf/\u007fG\u0013[";
      g[3] = "C\t7\u0001(OC\t ]$@YB C$U^3p\u001cu";
      g[4] = "\fCjcSI\u0007L{,;I\tCh";
      g[5] = int.class;
      h[5] = "java/lang/Integer";
      g[6] = float.class;
      h[6] = "java/lang/Float";
      g[7] = "VaT6\u000f[T\u007f\u001dU\u0004@KzK+\u001d\u0006_";
      g[8] = "y\t \f\u0006\ry\t7P\n\u0002cB7N\n\u0017d3`\u0017RS3\u000f8C\u0018\u0017HXa\u001bS";
      g[9] = void.class;
      h[9] = "java/lang/Void";
      g[10] = "P\bgChIP\bp\u001fdFJCp\u0001dSM2'X<\u0019";
      g[11] = "wS<0+&wS+l')m\u0018+r'<jiy.vv)";
      g[12] = ":%Ns8K:%Y/4D nY14Q'\u001f\u0003oe\u001b";
      g[13] = "v6\u0018EG\u0018v6\u000f\u0019K\u0017l}\u000f\u0007K\u0002k\f^Y";
      g[14] = "#=,P\b\r*3/\u0019K\u0000,3;\u001bV\u0006n\"(\u000e\u0000\u000e)<$P7\u0007.6$\f5\u000b07-\u0017\u000b\u0007";
      g[15] = "%abSH\u0014%au\u000fD\u001b?*u\u0011D\u000e8[$D\u0013M";
      g[16] = "Kv\u0002`'k@y\u0013/ZsS~\u001af";
      g[17] = "\u001c7W4Vj\u0012>\u0010<Qq_?]}zF\u0006\u0017\u001c5t3>?<jSB\u001e6(?q=G\u0015\u001d2FT\u0003e\u000e-\nk\u0013!\u0011\u000fv@?4\u001f\u001e}J3e\f3}J)\u0016\u001e3^V\u00023-\u001e~R4%\u0010arL 0\u0012\u0018u2C5\u0011\u000f\t\\\u0005\u000235XcE\u0007N\u0014s`%k<\u0014~";
      g[18] = long.class;
      h[18] = "java/lang/Long";
      g[19] = "XB][JKSML\u0014+EXFHN";
      g[20] = "\u001bDEt\u001at\u001b\u0004@\r\u000f$]\\\u001fa=t\u0018\u0000D=jp\u001cVB\u007f\t+LWE\r";
      g[21] = "=$Q\u001d\u0017~}*R\u0010lri;\bF\u0000@:~Y\u001fQ\u0017>|\u0014A\fm~=\u0015Pl";
      g[22] = "50s~t_n`ry\u0006Dku\\-zFm}\u0019};V6\u007fz&kW1\r";
      g[23] = "2S\u0004|48`\u000f\u001bkI96I\u0006w%\u000be\rX-u\\1_\u0006j18>RZ/I5=W\nm-gaH\u001d\u0010";
      g[24] = "uSoq~%.\u0003nv\f>1\u0015e\u000ee:6\u000fuK5{&Tw(n+'S\u0005";
      g[25] = "Ja\fU=7\u0015 TPA.\u0016lx^=4,w|[&&\f\u0010\u000e\u0006}u\n/\u000e]{wp,OP\"/Ib\n\u00069O";
      g[26] = "0=\u000b\u001fN\bkm\n\u0018<\u0017si\u0007^X\u0002uma\u0019A\u0004j`XW\u0004Rq\u0000]XS\bi9\u0013\u001d\u0005\u0013\t=\u0001\u001a\f\u00009l\u0006A\u0002k";
      g[27] = "PKY\u0015P`W\u000b[\u0014)t\u0003\f\u0004\tEFTJU_\u0012\u0011P\n\u0004\u0005S}\u0005\u0013\u001d\u0015)";
      g[28] = "(ptG2$+'p\u0007\n/zbl\u0018f\u001d-%4G2J)%1\u0004s;.e3\u0005\n";
      g[29] = "\"7\u001c>w-yg\u001d9\u00055pc\u0012i\u0005rfe\u0015d<<#3\u000e\u000493ti\u0016=wv\"rv9eq+aFhb*%\n";
      g[30] = "0\u0010J~5\u0010\"\r\u0015xJ \u001e\u0017x\u0017+\u00195\f\u0014\u001cwK$/v\u0002u+\u0003\bM=/Jg/N4;J\u0003/\u0013&\u0003)+1y{5+\u0013\"@-7\u0016\u0018QCz\u0004\u001f\u0014\bf<\u0006\b\u0003\u0000t\u001a\u0012\t\u0005?\u0018\f\u000e\u0017\u001aPK<8\u001cf,N\u001b\u001a44Vx\u001d\n\u0019\u0010(Y\u007f\n\u0002:#iF!\u0010$\u0013Fy&\f\"U)zsN`\u0015\u0016z(Hbo";
      g[31] = "\u007fy\u0012{\u001e\u001b\u007f9\u0017\u0002\u000bK9aHn9\u0019}1\u0012=n\u0016|j\u0016=\u0000E}zO\u0002P\\%jUn\u0005E<z/";
      g[32] = "40\u0014\u0018!Ht>\u0017\u0015ZD`/MC6v7i\u001c\u0018b!2=U\u001cbO1jQ\\Z";
      g[33] = "]W6^8\u0019\u001d\u00167OX\u0006\n\u0010*Y44YVp\u0005`cW\b0X7\u001c\nS$DXR\u0006Q{\u0007(\u001d\u0006\u001c%>hZ\fUuP;[\u001c\fJ\u0000\"\u0003\f\u0016&U;\u001a\u001cl";
      g[34] = "\u000bs\u00157|\u0002\u000b3\u0010NiRMkO\"[\u0005\f1\u0019w\f\u000e@5PvjBOoUNeYSgU*7\u0005Lp(r5\u0003\u000bq\u0017rn\u0005\t\u000b\u0014w0\u0005K4\u0014,6\u000717U!o_\by\u0010wt?\rvG-l\u0006C3\u00116\f\u0003\b7\u001243\u0003S1\u0010N0\u0006\r1Rq0]\u000b3(r5\u0003\u000bq\u0017rn\u0005\t\u000b\u0014w0\u0005K4\u0014,6\u000717\u0011r6E\u000e7Jt4?\u000fqH%vSZhQ5\f";
   }

   static {
      long[] var21 = new long[]{
         2315237289538524132L,
         8299956811897441421L,
         -8202634983229241082L,
         -1573990847910984040L,
         -5485708908974222608L,
         -9054590724616431427L,
         -4656291280335520780L,
         -4125639959534966397L,
         -1956493529145045904L,
         8576352165274558972L,
         7447532805228947858L,
         2677937097135965895L,
         -4126590130935102996L,
         4351921943975209674L,
         3662376353716251638L,
         8144768502242564625L,
         8451594126781980473L,
         5291006005812643196L,
         -6776721798929348354L,
         -6768095398698238251L,
         4568607267168419394L,
         -4483798010550942982L,
         2349157357720856854L,
         -6157274865149700394L,
         -6731792329374191074L,
         850739977520054803L,
         8578212965716687331L,
         438320862813185611L,
         7735687898869722629L,
         -468204539806275313L,
         3946956397039524020L,
         -7085923551004826190L,
         134961573319769838L,
         5742571769926762490L,
         3011224862053047675L,
         9069557389193190843L,
         1606449684127953705L,
         -3316181885275519218L,
         5867844904846297703L,
         2158302883015237228L,
         -3237283202905798441L,
         8042031099730227936L,
         -4445416717428805560L,
         -7864614094649257148L,
         -3313181164681840859L,
         -8229956536679853694L
      };
      c = var21;
      Integer[] var22 = new Integer[46];
      d = var22;
      long[] var23 = new long[]{3888575327644641162L, 570692064348116617L, 8364542545842847260L, 2691756111298262066L, 4026014076871160449L};
      e = var23;
      Long[] var24 = new Long[5];
      f = var24;
      Object[] var25 = new Object[]{
         "ZGB\u001b\u0016^ZGUG\u001aQ@\fUY\u001aDG}\u0005\u0006I",
         "ED\u0017+#/GZ^H(4X_\b61rLe\u0004d*+",
         "2E\u0000\f\u0006|2E\u0017P\ns(\u000e\u0017N\nf/\u007fG\u0013[",
         "C\t7\u0001(OC\t ]$@YB C$U^3p\u001cu",
         "\fCjcSI\u0007L{,;I\tCh",
         int.class,
         float.class,
         "VaT6\u000f[T\u007f\u001dU\u0004@KzK+\u001d\u0006_",
         "y\t \f\u0006\ry\t7P\n\u0002cB7N\n\u0017d3`\u0017RS3\u000f8C\u0018\u0017HXa\u001bS",
         void.class,
         "P\bgChIP\bp\u001fdFJCp\u0001dSM2'X<\u0019",
         "wS<0+&wS+l')m\u0018+r'<jiy.vv)",
         ":%Ns8K:%Y/4D nY14Q'\u001f\u0003oe\u001b",
         "v6\u0018EG\u0018v6\u000f\u0019K\u0017l}\u000f\u0007K\u0002k\f^Y",
         "#=,P\b\r*3/\u0019K\u0000,3;\u001bV\u0006n\"(\u000e\u0000\u000e)<$P7\u0007.6$\f5\u000b07-\u0017\u000b\u0007",
         "%abSH\u0014%au\u000fD\u001b?*u\u0011D\u000e8[$D\u0013M",
         "Kv\u0002`'k@y\u0013/ZsS~\u001af",
         "\u001c7W4Vj\u0012>\u0010<Qq_?]}zF\u0006\u0017\u001c5t3>?<jSB\u001e6(?q=G\u0015\u001d2FT\u0003e\u000e-\nk\u0013!\u0011\u000fv@?4\u001f\u001e}J3e\f3}J)\u0016\u001e3^V\u00023-\u001e~R4%\u0010arL 0\u0012\u0018u2C5\u0011\u000f\t\\\u0005\u000235XcE\u0007N\u0014s`%k<\u0014~",
         long.class,
         "XB][JKSML\u0014+EXFHN",
         "\u001bDEt\u001at\u001b\u0004@\r\u000f$]\\\u001fa=t\u0018\u0000D=jp\u001cVB\u007f\t+LWE\r",
         "=$Q\u001d\u0017~}*R\u0010lri;\bF\u0000@:~Y\u001fQ\u0017>|\u0014A\fm~=\u0015Pl",
         "50s~t_n`ry\u0006Dku\\-zFm}\u0019};V6\u007fz&kW1\r",
         "2S\u0004|48`\u000f\u001bkI96I\u0006w%\u000be\rX-u\\1_\u0006j18>RZ/I5=W\nm-gaH\u001d\u0010",
         "uSoq~%.\u0003nv\f>1\u0015e\u000ee:6\u000fuK5{&Tw(n+'S\u0005",
         "Ja\fU=7\u0015 TPA.\u0016lx^=4,w|[&&\f\u0010\u000e\u0006}u\n/\u000e]{wp,OP\"/Ib\n\u00069O",
         "0=\u000b\u001fN\bkm\n\u0018<\u0017si\u0007^X\u0002uma\u0019A\u0004j`XW\u0004Rq\u0000]XS\bi9\u0013\u001d\u0005\u0013\t=\u0001\u001a\f\u00009l\u0006A\u0002k",
         "PKY\u0015P`W\u000b[\u0014)t\u0003\f\u0004\tEFTJU_\u0012\u0011P\n\u0004\u0005S}\u0005\u0013\u001d\u0015)",
         "(ptG2$+'p\u0007\n/zbl\u0018f\u001d-%4G2J)%1\u0004s;.e3\u0005\n",
         "\"7\u001c>w-yg\u001d9\u00055pc\u0012i\u0005rfe\u0015d<<#3\u000e\u000493ti\u0016=wv\"rv9eq+aFhb*%\n",
         "0\u0010J~5\u0010\"\r\u0015xJ \u001e\u0017x\u0017+\u00195\f\u0014\u001cwK$/v\u0002u+\u0003\bM=/Jg/N4;J\u0003/\u0013&\u0003)+1y{5+\u0013\"@-7\u0016\u0018QCz\u0004\u001f\u0014\bf<\u0006\b\u0003\u0000t\u001a\u0012\t\u0005?\u0018\f\u000e\u0017\u001aPK<8\u001cf,N\u001b\u001a44Vx\u001d\n\u0019\u0010(Y\u007f\n\u0002:#iF!\u0010$\u0013Fy&\f\"U)zsN`\u0015\u0016z(Hbo",
         "\u007fy\u0012{\u001e\u001b\u007f9\u0017\u0002\u000bK9aHn9\u0019}1\u0012=n\u0016|j\u0016=\u0000E}zO\u0002P\\%jUn\u0005E<z/",
         "40\u0014\u0018!Ht>\u0017\u0015ZD`/MC6v7i\u001c\u0018b!2=U\u001cbO1jQ\\Z",
         "]W6^8\u0019\u001d\u00167OX\u0006\n\u0010*Y44YVp\u0005`cW\b0X7\u001c\nS$DXR\u0006Q{\u0007(\u001d\u0006\u001c%>hZ\fUuP;[\u001c\fJ\u0000\"\u0003\f\u0016&U;\u001a\u001cl",
         "\u000bs\u00157|\u0002\u000b3\u0010NiRMkO\"[\u0005\f1\u0019w\f\u000e@5PvjBOoUNeYSgU*7\u0005Lp(r5\u0003\u000bq\u0017rn\u0005\t\u000b\u0014w0\u0005K4\u0014,6\u000717U!o_\by\u0010wt?\rvG-l\u0006C3\u00116\f\u0003\b7\u001243\u0003S1\u0010N0\u0006\r1Rq0]\u000b3(r5\u0003\u000bq\u0017rn\u0005\t\u000b\u0014w0\u0005K4\u0014,6\u000717\u0011r6E\u000e7Jt4?\u000fqH%vSZhQ5\f"
      };
      g = var25;
      String[] var26 = new String[35];
      var26[5] = "java/lang/Integer";
      var26[6] = "java/lang/Float";
      var26[9] = "java/lang/Void";
      var26[18] = "java/lang/Long";
      h = var26;
      String var16 = "textures/map/map_background.png";
      long var18 = b(7797, 1845390870645016591L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var18);
      String var20 = var16;
      m$$x5qU2Zix3COMW8svDYeRHa4KGyGp3pmO2qcVbj4unrXtUHrfEY7zC2hbRi9WZOV5Lb4VHzCshMXb3IPMDQ8UlkvfFkxsLtnfH = Identifier.of(var20);
   }
}
