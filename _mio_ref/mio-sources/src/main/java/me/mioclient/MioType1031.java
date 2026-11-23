package me.mioclient;

import java.util.Iterator;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.MapRenderState;
import net.minecraft.client.render.MapRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.map.MapState;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;
import org.joml.Matrix3x2fStack;

public record MioType1031(List a) implements MioContract1416, TooltipComponent {
   private static TooltipsModule m$$KElwKDVNYsmJiw51dZyYEsBEyOXszziPmEFTmAXUXVA5L1ibSzut4zvGt90TKdGC7DtqJ6ehr61cAQfrHHHyICK4pvxMtiSAH;
   private static final MapRenderState m$$H2dUwLmxdCb7FtGontms4AQGzmdAMdx3p6nCUqxQEHp0xjx27KIhYewsbPRWURmie9X45HwybM802H0rR3Jp8eCSKTZJKYOT0;
   private static int protectionSeed;
   private static final String c;
   private static final long[] d;
   private static final Integer[] e;
   private static final long[] f;
   private static final Long[] g;
   private static final Object[] h = new Object[60];
   private static final String[] i = new String[60];

   public int getHeight(TextRenderer var1) {
      return (
               (int)(b(3506, 1737677976404995277L) - (protectionSeed & a(23417, 124675229831287118L)))
                  ^ protectionSeed >>> a(10102, 2025131540124675404L) & a(23417, 124675229831287118L) & a(23417, 124675229831287118L)
            )
            << a(10102, 2025131540124675404L)
         | (int)(b(27166, 226659598769671014L) - (protectionSeed >>> a(10102, 2025131540124675404L) & a(23417, 124675229831287118L)))
            ^ protectionSeed & a(23417, 124675229831287118L) & a(23417, 124675229831287118L);
   }

   public int getWidth(TextRenderer var1) {
      return (
            a(12168, 8182234839866123704L) >>> (a(30179, 8785501838648737751L) & a(6385, 1201566356419646144L))
               | a(6511, 2964594931697816390L) << a(8351, 4164142727076195000L) - (a(13341, 6176000513237237308L) & a(26262, 6898881999935237295L))
         )
         ^ protectionSeed;
   }

   public void drawItems(TextRenderer var1, int var2, int var3, int var4, int var5, DrawContext var6) {
      int var7 = 0;
      int var8 = 0;
      int var9 = MioType0729.m$$3CxQki7mgslBCGGFkUlnV5hcTncIUMA1lhTXzKgNt5VmpjfmAdMAaQaoMHzF0NnFhinP4BRS7SnW6KBaG2tyPqALy1hZqMCII;
      int var10 = MioType0729.m$$beiksKQfV4NTPhDP1NQppD53sRC1yyOnh1ZB8MRSvsJpgNgMy4q1sLOn4pdyBvOOsu7bGIkcmkm6kZxKQsoiRZ0obY80qKe8r;
      ItemStack var11 = null;
      List var19 = this.a;
      Iterator var12 = var19.iterator();

      while (true) {
         Iterator var20 = var12;
         if (!var20.hasNext()) {
            if (var11 != null) {
               Item var55 = Items.AIR;
               ItemStack var54 = var11;
               if (!var54.isOf(var55)) {
                  int var60 = var10;
                  int var59 = var9;
                  ItemStack var58 = var11;
                  TextRenderer var57 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer;
                  DrawContext var56 = var6;
                  var56.drawItemTooltip(var57, var58, var59, var60);
               }
            }

            return;
         }

         Iterator var21 = var12;
         ItemStack var13 = (ItemStack)var21.next();
         int var14 = var2
            + (
                  (a(16801, 6532503880017365897L) ^ protectionSeed & a(5107, 1543133813386975685L))
                     - (protectionSeed >> a(26709, 8781089341570409069L) & a(23417, 124675229831287118L))
               )
               * var7;
         int var15 = var3
            + (
                  (
                           ~(
                                    (a(10669, 3517424921559016351L) >>> a(10102, 2025131540124675404L) ^ protectionSeed & a(23417, 124675229831287118L))
                                       & a(23417, 124675229831287118L)
                                 )
                                 + 1
                              & a(23417, 124675229831287118L)
                        )
                        << a(10102, 2025131540124675404L)
                     | (
                           a(19756, 8851591131753891602L) & a(23417, 124675229831287118L)
                              ^ protectionSeed >>> a(10102, 2025131540124675404L) & a(23417, 124675229831287118L)
                        )
                        & a(23417, 124675229831287118L)
               )
               * var8;
         ItemStack var22 = var13;
         boolean var16 = var22.getCount()
            == (
               a(14666, 2162605950282019702L)
                     - (protectionSeed & a(23417, 124675229831287118L))
                     + (protectionSeed >>> a(10102, 2025131540124675404L) & a(23417, 124675229831287118L))
                  ^ protectionSeed
            );
         if (var9 >= var14
            && var9 <= var14 + (a(21564, 1410681477587557914L) ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1)
            && var10 >= var15
            && var10
               <= var15
                  + (
                     (
                              (int)(
                                    b(6162, 6627326009280903535L)
                                       - (protectionSeed >>> a(10102, 2025131540124675404L) & a(23417, 124675229831287118L))
                                       - (protectionSeed & a(23417, 124675229831287118L))
                                 )
                                 & a(23417, 124675229831287118L)
                           )
                           << a(10102, 2025131540124675404L)
                        | (int)(
                              b(19275, 6147160345950579255L)
                                 - (protectionSeed >>> a(10102, 2025131540124675404L) & a(23417, 124675229831287118L))
                                 + (protectionSeed & a(23417, 124675229831287118L))
                           )
                           & a(23417, 124675229831287118L)
                  )
            && var11 == null) {
            var11 = var13;
         }

         ComponentType var10001 = DataComponentTypes.MAP_ID;
         MapIdComponent var25 = new MapIdComponent(-1);
         ComponentType var24 = var10001;
         ItemStack var23 = var13;
         MapIdComponent var26 = (MapIdComponent)((ComponentHolder)var23).getOrDefault(var24, var25);
         int var17 = var26.id();
         int var29 = var17;
         ItemStack var28 = var13;
         MioType1154 var27 = MioClient.m$$Zv7VVOu7Z9taIjKm8ehZa4ChxWDdSz140aCFUSxCGI0AwuXjcGHsJYCDVP6N3HiX4HzQ25nQWObwLDgtN6WpDWWkJyGDSJqgD;
         MapState var18 = var27.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var28, var29);
         MioType0042 var30 = ((TooltipsModule)NativeBridge.module(TooltipsModule.class)).m$$3jnYuQNjTLfLiG9nrfmG48NRrnY9NfoRJUO5KztruLu1oaULfuDEZ5qo8kMJrBY4LO57VGzEYGJvE6kxMz3qb5EotX1P9yiO2;
         Boolean var31 = (Boolean)var30.getValue();
         if (var31 && var17 != -1 && var18 != null) {
            float var61 = var14 + 1;
            float var36 = var15 + 1;
            float var35 = var61;
            int var34 = var17;
            MapState var33 = var18;
            DrawContext var32 = var6;
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var32, var33, var34, var35, var36);
            int var37 = (
                     a(16798, 8637232379795098556L) >>> a(23523, 1586929219269349852L) & a(16623, 9175977372508310218L)
                        ^ protectionSeed & a(22336, 278103796610850171L)
                  )
                  << a(8831, 7295970903120390210L)
               | (
                     a(1380, 8287519618899840847L) >>> a(10102, 2025131540124675404L) & a(22336, 278103796610850171L)
                        ^ protectionSeed >>> a(21516, 8813743941125692968L) & a(22336, 278103796610850171L)
                  )
                  << a(10102, 2025131540124675404L)
               | (
                     a(1380, 8287519618899840847L) >>> a(3848, 6684612358341231912L) & a(22336, 278103796610850171L)
                        ^ protectionSeed >>> a(10102, 2025131540124675404L) & a(22336, 278103796610850171L)
                  )
                  << a(3848, 6684612358341231912L)
               | a(1380, 8287519618899840847L) & a(22336, 278103796610850171L)
                  ^ protectionSeed >>> a(8831, 7295970903120390210L) & a(22336, 278103796610850171L);
            if (!MioType1213.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var37)) {
               int var62 = var14 + 1;
               int var42 = var15 + 1;
               int var41 = var62;
               ItemStack var40 = var13;
               TextRenderer var39 = var1;
               DrawContext var38 = var6;
               var38.drawStackOverlay(var39, var40, var41, var42);
            }
         } else {
            int var10002 = var14 + 1;
            int var46 = var15 + 1;
            int var45 = var10002;
            ItemStack var44 = var13;
            DrawContext var43 = var6;
            var43.drawItem(var44, var45, var46);
            int var10003 = var14 + 1;
            int var10004 = var15 + 1;
            String var10005;
            if (var16) {
               Formatting var47 = Formatting.RED;
               var10005 = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var47))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(c);
            } else {
               var10005 = null;
            }

            String var53 = var10005;
            int var52 = var10004;
            int var51 = var10003;
            ItemStack var50 = var13;
            TextRenderer var49 = var1;
            DrawContext var48 = var6;
            var48.drawStackOverlay(var49, var50, var51, var52, var53);
         }

         if (++var7
            >= (
               (
                        (int)(
                              b(3506, 1737677976404995277L)
                                 - (protectionSeed >>> a(10102, 2025131540124675404L) & a(23417, 124675229831287118L))
                                 - (protectionSeed & a(23417, 124675229831287118L))
                           )
                           & a(23417, 124675229831287118L)
                     )
                     << a(10102, 2025131540124675404L)
                  | (int)(
                        b(433, 7539239177501089999L)
                           - (protectionSeed >>> a(10102, 2025131540124675404L) & a(23417, 124675229831287118L))
                           + (protectionSeed & a(23417, 124675229831287118L))
                     )
                     & a(23417, 124675229831287118L)
            )) {
            var7 = 0;
            var8++;
         }
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      DrawContext var0, MapState var1, int var2, float var3, float var4
   ) {
      if (var1 != null) {
         DrawContext var7 = var0;
         Matrix3x2fStack var5 = var7.getMatrices();
         MinecraftClient var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         BufferBuilderStorage var9 = var8.getBufferBuilders();
         Immediate var6 = var9.getEntityVertexConsumers();
         Matrix3x2fStack var10 = var5;
         var10.pushMatrix();
         float var13 = var4;
         float var12 = var3;
         Matrix3x2fStack var11 = var5;
         var11.translate(var12, var13);
         int var14 = (
                  ~(
                           (a(3814, 5359741896577254597L) >>> a(10102, 2025131540124675404L) ^ protectionSeed & a(23417, 124675229831287118L))
                              & a(23417, 124675229831287118L)
                        )
                        + 1
                     & a(23417, 124675229831287118L)
               )
               << a(10102, 2025131540124675404L)
            | (
                  a(13285, 6528930674797885903L) & a(23417, 124675229831287118L)
                     ^ protectionSeed >>> a(10102, 2025131540124675404L) & a(23417, 124675229831287118L)
               )
               & a(23417, 124675229831287118L);
         float var10001 = Float.intBitsToFloat(var14);
         int var15 = a(17633, 6752582750435692242L)
               - (protectionSeed & a(23417, 124675229831287118L))
               + (protectionSeed >>> a(10102, 2025131540124675404L) & a(23417, 124675229831287118L))
            ^ protectionSeed;
         float var18 = Float.intBitsToFloat(var15);
         float var17 = var10001;
         Matrix3x2fStack var16 = var5;
         var16.scale(var17, var18);
         float var21 = 0.0F;
         float var20 = 0.0F;
         Matrix3x2fStack var19 = var5;
         var19.translate(var20, var21);
         MinecraftClient var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         MapRenderer var10000 = var22.getMapRenderer();
         MapIdComponent var31 = new MapIdComponent(var2);
         MapRenderState var26 = m$$H2dUwLmxdCb7FtGontms4AQGzmdAMdx3p6nCUqxQEHp0xjx27KIhYewsbPRWURmie9X45HwybM802H0rR3Jp8eCSKTZJKYOT0;
         MapState var25 = var1;
         MapIdComponent var24 = var31;
         MapRenderer var23 = var10000;
         var23.update(var24, var25, var26);
         MapRenderState var28 = m$$H2dUwLmxdCb7FtGontms4AQGzmdAMdx3p6nCUqxQEHp0xjx27KIhYewsbPRWURmie9X45HwybM802H0rR3Jp8eCSKTZJKYOT0;
         DrawContext var27 = var0;
         var27.drawMap(var28);
         Immediate var29 = var6;
         var29.draw();
         Matrix3x2fStack var30 = var5;
         var30.popMatrix();
      }
   }

   public List m$$SvYCGafw5WDWwOyD7D1773cW1X7jAoxzvFE5UZoxALv5na5YPJmyntJMAG6uvlPdYZd8DJlLNk6iibG5ONw9YNzIvUcA14ozm(int var1) {
      return this.a;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
recoveredInitializationExit: {

      recordAuxiliaryMethod_a();
      char[] var10003 = "\fo".toCharArray();
      int var10004 = var10003.length;
      int var16 = 0;
      byte var36 = 9;
      char[] var10002 = var10003;
      int var22 = var10004;
      if (var10004 <= 1) {
         var10003[var16] = (char)(var10003[var16] ^ 9 ^ switch (var16 % 7) {
            case 0 -> 4;
            case 1 -> 86;
            case 2 -> 103;
            case 3 -> 123;
            case 4 -> 75;
            case 5 -> 106;
            default -> 104;
         });
         var16++;
         byte var43 = 9;
      }

      while (var22 > var16) {
         var10002[var16] = (char)(var10002[var16] ^ var36 ^ switch (var16 % 7) {
            case 0 -> 4;
            case 1 -> 86;
            case 2 -> 103;
            case 3 -> 123;
            case 4 -> 75;
            case 5 -> 106;
            default -> 104;
         });
         var16++;
      }

      String var38 = new String(var10002).intern();
      int var24 = -1;
      c = var38;
      long var8 = 3219254054596985403L;
      long[] var14 = new long[28];
      int var11 = 0;
      String var12 = "4o,jG\u00d3\u00d2\u00c9\u00c1B\u0095\u00b0\u00b5\u0089P\u00fc%\u00b3\f\u00c3zb\u00a9'!\u00df\f\u00e9\u00f7I\u00e7\u0003\u00b9\u00e6\u0088\u00a9w\u00cf\u00bd\u00e5\u007f\u00d78\u0001\u009a\u0088\u00b2\u0082\u00be\u0007`\"\u009e.\u00a4\u0001s\u0002K\u00d9\u009f\u009f\u00ec\u008ah\u001ai\u00e6\u00fc\u00b8\u00a0F\u00ac\u00d8\u00faI\u0014\u0084\u00ae\u0093\u009a;/\u00d9eoog\u00af\u00886\u0017jP\u001f\u00bf2\u009di\u00d1\u008a\u00db\u001dj!\u00a9\u00b9[\u00e9\u00ee\u00eaa\u00d7pm\u00da\u0096\u00f3M\u00aa:\u00ae\u0091f\u0013\u00c1\u0093\u00ff<t\u00a3we\u00e0\u00c7\u001b]Kh\u00c9)\u00df\u00fc\u000e\u00dbm(u\u00c3W\u009a\u0099\u00da\u0000\u00e9Y\\\u0087\u000el\u00b4\u0093TZM\u00f1\u001c\u001b\u00a9\u00f8-FV\u009c\b\u000e\u00bc\u00f0\u00fa\u000f`\u000f\r\u00ab\u00c5U\u00e3\u00b3\u00f4\u009ah\u00a3\u00a7\u009a\u0016\u00a6\u0093\u00b6[/\u00b6\u00a15\u0094\u0012\u001d\u00e47";
      int var13 = "4o,jG\u00d3\u00d2\u00c9\u00c1B\u0095\u00b0\u00b5\u0089P\u00fc%\u00b3\f\u00c3zb\u00a9'!\u00df\f\u00e9\u00f7I\u00e7\u0003\u00b9\u00e6\u0088\u00a9w\u00cf\u00bd\u00e5\u007f\u00d78\u0001\u009a\u0088\u00b2\u0082\u00be\u0007`\"\u009e.\u00a4\u0001s\u0002K\u00d9\u009f\u009f\u00ec\u008ah\u001ai\u00e6\u00fc\u00b8\u00a0F\u00ac\u00d8\u00faI\u0014\u0084\u00ae\u0093\u009a;/\u00d9eoog\u00af\u00886\u0017jP\u001f\u00bf2\u009di\u00d1\u008a\u00db\u001dj!\u00a9\u00b9[\u00e9\u00ee\u00eaa\u00d7pm\u00da\u0096\u00f3M\u00aa:\u00ae\u0091f\u0013\u00c1\u0093\u00ff<t\u00a3we\u00e0\u00c7\u001b]Kh\u00c9)\u00df\u00fc\u000e\u00dbm(u\u00c3W\u009a\u0099\u00da\u0000\u00e9Y\\\u0087\u000el\u00b4\u0093TZM\u00f1\u001c\u001b\u00a9\u00f8-FV\u009c\b\u000e\u00bc\u00f0\u00fa\u000f`\u000f\r\u00ab\u00c5U\u00e3\u00b3\u00f4\u009ah\u00a3\u00a7\u009a\u0016\u00a6\u0093\u00b6[/\u00b6\u00a15\u0094\u0012\u001d\u00e47"
         .length();
      int var10 = 0;

      label54:
      while (true) {
         var24 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var24, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var14;
         var24 = var11++;
         long var32 = (var15[0] & 255L) << 56
            | (var15[1] & 255L) << 48
            | (var15[2] & 255L) << 40
            | (var15[3] & 255L) << 32
            | (var15[4] & 255L) << 24
            | (var15[5] & 255L) << 16
            | (var15[6] & 255L) << 8
            | var15[7] & 255L;
         byte var39 = -1;

         while (true) {
            long var47 = var32 ^ var8;
            switch (var39) {
               case 0:
                  var10000[var24] = var47;
                  if (var10 >= var13) {
                     d = var14;
                     e = new Integer[28];
                     protectionSeed = a(31948, 1474273160886089465L);
                     long var0 = 8750087653745517784L;
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "\"\u0096s\u00b8\u0002\u00ed\u00bfg\u00d3\u00deh`q7\u00a0\u008aas\u00f6\u00b5\u00c6\u00ab*\u00c5\u00ee1\u00b3\u00b5\u00d7^\u00eaJ";
                     int var5 = "\"\u0096s\u00b8\u0002\u00ed\u00bfg\u00d3\u00deh`q7\u00a0\u008aas\u00f6\u00b5\u00c6\u00ab*\u00c5\u00ee1\u00b3\u00b5\u00d7^\u00eaJ"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var10000 = var6;
                        var28 = var3++;
                        long var34 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var41 = -1;

                        while (true) {
                           long var49 = var34 ^ var0;
                           switch (var41) {
                              case 0:
                                 var10000[var28] = var49;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Long[6];
                                    long var17 = b(30280, 6516553058183632689L);
                                    protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(
                                       var17
                                    );
                                    m$$H2dUwLmxdCb7FtGontms4AQGzmdAMdx3p6nCUqxQEHp0xjx27KIhYewsbPRWURmie9X45HwybM802H0rR3Jp8eCSKTZJKYOT0 = new MapRenderState();
                                    break recoveredInitializationExit;
                                 }
                                 break;
                              default:
                                 var10000[var28] = var49;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "&\u00c4\r<\u00cb3\u00a4\u001azK\u00cf\u00e86\u0091\u00cd#";
                                 var5 = "&\u00c4\r<\u00cb3\u00a4\u001azK\u00cf\u00e86\u0091\u00cd#".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var10000 = var6;
                           var28 = var3++;
                           var34 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var41 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var10000[var24] = var47;
                  if (var10 < var13) {
                     continue label54;
                  }

                  var12 = "\u0097\u00f2\u0085\u009c\u00a7\u00b9\u00b3f=0]\u00fa\u008a\u00fc\u00dej";
                  var13 = "\u0097\u00f2\u0085\u009c\u00a7\u00b9\u00b3f=0]\u00fa\u008a\u00fc\u00dej".length();
                  var10 = 0;
            }

            int var27 = var10;
            var10 += 8;
            var15 = var12.substring(var27, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var14;
            var24 = var11++;
            var32 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            var39 = 0;
         }
      }
   
}
}

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2608;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 8573) & 32767;
      if (g[var3] == null) {
         g[var3] = f[var3] ^ var1;
      }

      return g[var3];
   }

   private static void recordAuxiliaryMethod_a() {
      h[0] = "\tZL(%\u0004\u0007S\u000b \"\u001fJRFa\t(\u0013z\u0007)\u0007]+R'v ,\u000b[3#\u0002SRx\u0006.5:\u0016\b\u00151y\u0005\u0006L\n\u0013\u0005.*Y\u0004\u0002\u000e$&\b\u0017/\u000e$<{\u0005/-8\u0017^6\u0002\r<!H\u000b}\u0001\"5]\t\u0004\u0006\\VX\n\u0013z2\u0010o()+\rPjU\b\u0000\u000e0\u0006'\b\r";
      h[1] = long.class;
      i[1] = "java/lang/Long";
      h[2] = int.class;
      i[2] = "java/lang/Integer";
      h[3] = "\u0019\u001f~?\u0019\f\u0019\u001fic\u0015\u0003\u0003Ti}\u0015\u0016\u0004%9\"F";
      h[4] = "^6U\u0016 X^6BJ,WD}BT,BC\f\u0012\nz";
      h[5] = "{VN>\u0018%{VYb\u0014*a\u001dY|\u0014?fl\u000b'Lu";
      h[6] = "\u001cY\r\u001br\"\u0017V\u001cT\u000f:\u0004Q\u0015\u001d";
      h[7] = void.class;
      i[7] = "java/lang/Void";
      h[8] = "\b\u0014M\u000en\t\u0016\u001cWA\t\b\u0007\u0007Z\u001b/\u000e";
      h[9] = ",%\u0017DC*'*\u0006\u000b\"$,!\u0002Q";
      h[10] = "p\u0013\u0017!tC{\u001c\u0006n\u0018@u\u001e\u0004!4";
      h[11] = boolean.class;
      i[11] = "java/lang/Boolean";
      h[12] = "<V@/UN2_\u0007'RU\u007f^JfTc=r<3\r\u0017\u0015U/\u0000X\u0018\u000b`\u0002\u0006N{aPW$\nR\u001cI\u0004&kX\u0015X\u0005,[U3f\"6iT\u0000c\u001e8MO({4\u0013O\u0017\u001cX\u0001qwI4\u000b,$Rb\u0001z\u001e\u0007fR\u0017T8zMs\u0003\u0006W\u0014uk\u0012\n\u001f#eb ~/\u0012T";
      h[13] = ",lejJO\"e\"bMTodo#BM(q\u001aU{zv?\u0012`QI\u0007E;nMR2y>bBR\u0010A}IPZ.K~Oqu6|'6`F;}r6jS9`%]YA7h(UHf\u0003}/HHdrP(FVe%>>CQP\fG~^rbtP\nPKP y\u0000pO";
      h[14] = "J\u0014$\u0002SkJ\u00143^_dP_3@_qW.b\u001e";
      h[15] = float.class;
      i[15] = "java/lang/Float";
      h[16] = "Ma'1t6Ma0mx9W*0sx,P[b( m";
      h[17] = ">l \u0001gj>l7]ke$'7Ckp#Vm\u001c92";
      h[18] = "Ia]^\raIaJ\u0002\u0001nS*J\u001c\u0001{T[\u0010BP1";
      h[19] = "e\"\tMfvk+NEam&*\u0003\u0004i[I?\u0010j\u007f\\1?kGfjn\tVMgIk2BZHTL\frPDZi\u0004bTXiZ/PrntC\u0002tqYT}\u0002@WG,z\nKEalLpPNlxo+\u0013\u0011Aki6CsaZf,WV7*?!SjwvL)^Q|";
      h[20] = "\\01(,UB8+gNIE%";
      h[21] = "S\u000e@3u\u001f]\u0007\u0007;r\u0004\u0010\u0006Jz,'p1\u001a\u0004/\u0011{\u0001W)/I\fY\u00065P\nT\u001b:\u0010J\u001f\r.&\u0019T\u0000L\f\u001d\u0010o\u0019G&\"=u=d\u001b\u0005+F\u001e\u0006\u0003^-(\u0018z\u0007\\\u000f}%J?(j]\u001bq\b\n.ZBd86\u001bD w3W\u0018U;qSX9m\bS\u0004\t\u0017x";
      h[22] = "[7\u0004\u0018XjY)M{SqF,\u001b\u0005J7R\u0016\u0017WQn";
      h[23] = "4\r<$gJ4\r+xkE.F+fkP)7{;:";
      h[24] = "W\\.h@4W\\94L;M\u00179*L.Jfiu\u001d";
      h[25] = "5ZFBL\u0001>UW\r$\u00010ZD";
      h[26] = "hZRRknjD\u001b1`uuAMOy3a";
      h[27] = "\r\u0001[Mp\f\r\u0001L\u0011|\u0003\u0017JL\u000f|\u0016\u0010;\u001bV$RG\u0007C\u0002n\u0016<P\u001aZ%";
      h[28] = "vpy\u0002hyvpn^dvl;n@dckJ9\u0019<)";
      h[29] = "\u0013\u001e&\u0016BK\u0013\u001e1JND\tU1TNQ\u000e$c\b\u001f\u001bM";
      h[30] = "IO0\"U\u001f\u0018F=+d\u0012\u0019G1PZ\u000eLT1 ]\f\u001a\u000bM";
      h[31] = "\u001c?+\u00028sH7%\u0000_t\u001f1 X3FLtq\u0001b\u0011\u001d5}P3{K)qC_";
      h[32] = "aR\u0018[L@d\u0011AIuYhT4Y\t[n\\q^\u000bHd\u0015\u0010[H\u0011v,";
      h[33] = "\u0000\u001cY8\u0011?YJ\u00001kpUGG7,`<\u001d@b\brL\u001aB4W\u000e\u0000\u001cY8\u0011?YJ\u00001k";
      h[34] = "Y~{\u0015\rn\u001a~e\u001f3g\u000fy{\b_U]4'P3;\u0007nq\u001eXe\u0006oko";
      h[35] = "Q7Cr]`Tt\u001a`dyB2J\\\r}E(Z\u0019\n\u007fV\"\u0013x\u000f<\u000f0*";
      h[36] = "@.\u001e\u0006b+^9SF\f)F?%Wp3|$!Rk!\\CVSg\"Q(\bRf8 *\fYe-\u001b!\u0000KmH";
      h[37] = "D{Y*,P\u0018nYt^\u0004KiPv26\u001c.\b)faGhQ|8YJ/M.^";
      h[38] = "%I7Uy0m\u0018s+\u0017\u001el#\u001cJ.5wO\u0017\u0016|$T-\t\u0014\u001c\u0003s\u00166N}gT\u0015?Z}\u0003TH-b\u001e+J\"pT\u001c\u0013Y\u001b&V!\u0018*\u0018qe(\u0014s=7g?\u0003{/\u0011s>\u0005DC\u0007o \u001a+\u00107Y+fW\u0015\u0010{\u00034-#\u0016k.\u0010S\u0002tk5:X2M\u0012/6e\u0015}I=0wrtN.0e\u0019*O/*\u0014";
      h[39] = "\u0002\\B1m<A\\\\;S5T[B,?\u0007\u0004\u0017\u001cznPRI\u0018\"5j\t@]/SnC\u001fA7#iAI\u001eKm*\u0001D^;j(W\u001b\"";
      h[40] = "%&\u001c\u0006jhs:\u0010\u0015\u0006g'\"A\u000ejUtd\u001bR>\u0002!.A\u0000f3.<\u0011\u0013\u000636>GV\u007f};?Eiek{dK\u0000ei6`!T;\u007fp0L\u0015oi3^";
      h[41] = ";A\u001b\u0004M\u001f6H\u0019^5\u0001{\u000b\u0001\u0011R\u0018\u001b\u007f>\u0012w<-z=>\u000fY\u000e}\u0004\tk\u0015\u000eK\u0004!j\u000b=K'\"KX;m\u001a)\u007f4,G@1M\u000f8i\u0014\u0004I\u001a\u0015G\u001e\u0019\b\u001e\u0011[F[H^+\u007fA?M)/\\A/q\u001f=[\u001e\r[.\u0013N&Zp5j\u0018\u0016\u001bX\n&j)`\u000e\u001f7]E\fM\u001f)W{YP\u000f=V\u0010\u0007Q\u000e''J\u001cU\u0002h^\u0004\u0011T\u0000W";
      h[42] = "irHJ6\u0007n3\u0007OD\tx%\rY8\u000f~HJH9\u001a5#\u001bA4\u0013\u0004";
      h[43] = "}[:5g{,\t#n]t~\u001f\u0001g9f~catexo\u0013fv3'\u0013";
      h[44] = "%\t&.{U&\u0010&<\u0003Br\u0013z$op\"V&x9'%\u0010#8aV\u007f\u000f\",\u0003\u001cd\u000f`}o_d\u0011jC:Bt\u0005k(dCu\u001f\u001azfLu\u001eq$gMoo&|`Ee^\u007f*9L\u001fR'>9Ir\u0013s(z'";
      h[45] = "-5J\u0015\u0001;.,J\u0007y,z/\u0016\u001f\u0015\u001e*jJDIIy-\u001f\u0013@(|nF\u0001y";
      h[46] = "\u0001\u0010Wy\u0001_U\u0017\u000448\bY\u001eY)Q\u0004`\u0010Y9Ub\u0001\u0002\u00005^RS\u001a\u0002.8";
      h[47] = "o~\u0000\u000b\u00138j=Y\u0019*%{i\u000f\u001bN0}mi\tI6heR\u0002E$`\u0000\u0000\u0003E0d;\u000b\u000fW8\u0001aVXM$}<\u000f\u001fWY";
      h[48] = "\u001bE| ZVEY''#V\u0007\u0010t\u0016moGPRwLlb\\R}\u0013qneF\u0010azLY{4GBDu+\u0005\\k\u0013LE\u0013DpLf'=\u001aIQ\u0002Q&yLhW`1E\tOce2\u001aQym#-\u001aBaDP\u0007a\bKGT7cxvDV\u0010|p\u001b\u0007CwHN\u0011qRL\u001aV@Vj'DWAL\u001bsX\u000eZZ+!@\fA<";
      h[49] = "8{!$7E5<=vQ\u00184z .=*c<qxj}d;=s?\u0010%o+0Q";
      h[50] = "\f\u0002WH7>\u000f\u001bWZO)[\u0018\u000bB#\u001b\u000b]W\u001fpL\r\u001f\u000b_q N\u001f\u0015UOuS\u000f\u0001T$+R\u000e\u001b%v)]\u000e\u001aN((\\\u0014k\u0018r1\f\n\u0006Y&'Od";
      h[51] = "ti\f\u0013{]q*U\u0001BGq~\u0001\u0015BUyx\f\u001dy^uj\u0004x+_u~\u0000C Sgve\u0019}\u0004}j\u0019D$Cg\u0017";
      h[52] = "54\u0016'!46-\u00165Y#b.J-5\u00112k\u0016q`F5-\u00131;7o2\u0012%Y}t2Pt5>t,ZJ`#d8[!>\"e\"*s<-e#A-=,\u007fR\u0017w$|a?V#2?\u000f";
      h[53] = "BR@R\u0016Z\u001a\u0006\u0005HhM_\u0012`k9C!\u0003Zw\u000eI\u0013]UK\tU=oeN$R/P\u0000F\u0015\u0012?ueW$N\u000bWDT!c\u001c{E\u0010\tT\u000el\u0004VQW\u0018l\rt\rm8o~\u00133TLC]t\u0002E4eMr8q)[z@\u000bz\b{[r\u0014s\u001d@G\u0014Wn9_y+RNOSDYQWOA<\u001a\u0014H\u0015\u0001ET\u0019I\u0017>\u0005N\u0003B\u0002U[O\u0002XsW_D\u0001MH\\SV\t(\u001a]SB\r\u0013\u0011QAJh\u0015NC\u0006E\u0005T\u001aUE+";
      h[54] = "\u0000WH\u0005/\u0000CWV\u000f\u0011\tVPH\u0018};\u0000\u0015\u0015@-lQFE\u001bl\u000eJN\u0015E\u0011S@\u0011Y\u0019!\u0001X\u0013B\u007f";
      h[55] = "T\u0017\u0010vTbW\u000e\u0010d,u\u0003\rL|@GQI\u001c&\u0013\u0010\r\u0018\u001d!Fy\r\u001aP%,-S\f\u0016uAl\u0007\u001aU\u001b";
      h[56] = "Mb#]\u000eJN{#Ov]\u001ax\u007fW\u001aoJ=#\fH8M{&K\u0014I\u0017d'_v\u0003\fde\u000e\u001a@\fzo0O]\u001cnn[\u0011\\\u001dt\u001f\t\u0013S\u001dutW\u0012R\u0007\u0004\"\r\u000b\u0002\u0019icY\u001dAw";
      h[57] = "}'>n$*)/0lC-~)54/\u001f)odo{Hq;<h1y-.<6C";
      h[58] = "\u0005\u001fgc\u0013+T\u0016jj\" Q\u001c\\|R<8Xa,S&\b\ny.H@";
      h[59] = "\u000bM)\u000e\u001c\u0013\u0004_y\u001d|I\u0007X10F\u0019Y\u0000I^\u0019I\nL\"\u0000\u0018H\u0010=";
   }
}
