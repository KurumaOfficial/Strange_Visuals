package me.mioclient;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Spliterator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;

public class SelfTrapModule extends AutoTrapModule {
   private Object m$$xchjVjTVYUhmo8FlOpqZ4L60q55C2stH5Mgu2eGl3X595wPaHd51adf09d8a3SEZT4gLCXjnUnG1xSpFJ0flCHoacMe3GqeVB;
   private Object m$$dqDQRbCIjiSQzubZIDwactsZhqRnw8W7tGojpoYoJbjraXFdreV5BCRCo4j2WJX6VEGgGxKi0lq0tlLIuwx5BfDGN70cJztYM;
   private Object m$$Gq08j4N0VbPRZ3siDk7Dgy81fd2UgWRVjMbBelBkOF3GCwR7kvG2X0NSd7QDD01V6dRz9Co6PNhZLMpmsuZ0IG9wpr3lpYLbX;
   protected Object m$$8bPPcHuKShy4NeyGMKtrkXpoGPEEiQgUeCtLRl3QqOGygCrCOFZjkJnoaNBID8yDXJdjLxWvnaDwOfBnl0oNfHLVasjJO6W5g;
   private static int protectionSeed = 378631419;
   private static final String[] i;
   private static final String[] j;
   private static final long[] q;
   private static final Integer[] r;
   private static final long[] y;
   private static final Long[] z;
   private static final Object[] O;
   private static final String[] P;

   public SelfTrapModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      int var3 = 1555497271;
      boolean var2 = true;
      SelfTrapModule var1 = this;
      var1.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var2, var3);
      int var5 = 1768937285;
      SelfTrapModule var4 = this;
      var4.m$$3hfd0TbL7YGx36Sh1p8TWNZdp5qe02bBkABSwGTHxN0kIgN09fLx4UJDdDTMqkk7HWM9mEHjlFdvgx9YG3g7zMzOkGnWnznBG(var5);
      int var8 = -450665252;
      MioType0042 var7 = this.m$$12orZkvR7flsxlGaRpbcmYPMhcMuQKD41ANU69yxDAjAtlMRRUPUc6ZjzhS95ATcwgjOEROvEQRuDnJkLVISx4h6XP7rQqSmz;
      SelfTrapModule var6 = this;
      var6.unregister(var7, var8);
      int var11 = -450665252;
      MioType0042 var10 = this.m$$FyzWg88cwPC9iAmArrOLIPhJl9Dq8hq6ggE3cDok6gT2pZP7Cxs7AC7Qy7KRm5Q0xMpwvNh0nmvnkO2XdnV99RTIZbk0VmCVb;
      SelfTrapModule var9 = this;
      var9.unregister(var10, var11);
      int var14 = -450665252;
      MioType0042 var13 = this.m$$sZZB3YQsUre35VOoRrkLsodB5Fnmw2ZbT9ZKhp8hT17gcqfmfOAIKFePRjGC8N26HxJJCCzR8BZZCjpUhJvgXh2W71Anfw2hi;
      SelfTrapModule var12 = this;
      var12.unregister(var13, var14);
      int var17 = -450665252;
      MioType0042 var16 = this.m$$Xk9HW4bC74YcoXwg5tA7ZqV2Lz46jEg3R1LigFmRveWgpdyEz8G6kYkCsbf75nWHeFzpiGqoqFjrjv4NCvIEadCJZ2RxhoUOc;
      SelfTrapModule var15 = this;
      var15.unregister(var16, var17);
      int var20 = -450665252;
      MioType0042 var19 = this.m$$RF6Ny3A5bs6bvE4m6wS1BbFT5vP1Xu5nYX8lCSFgWIdbhuPGmkQqkOlf0n25JLWwkjOeseRP9GclDP2VUs9n3Xagx4ZE2tDeG;
      SelfTrapModule var18 = this;
      var18.unregister(var19, var20);
      int var23 = -450665252;
      MioType0042 var22 = this.m$$O2lZ1NM5YiI3axwW0kzyQ0m8IYiWvKgDcWbKesyDczkcQHkRWpfByAUrYKWEKJJWzGQhWVExGoY8iw00Z0z4ulqipG4uLFODk;
      SelfTrapModule var21 = this;
      var21.unregister(var22, var23);
   }

   @Override
   public String getInfo() {
      return null;
   }

   @Override
   public List m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba() {
      List var1 = super.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba();
      Predicate<BlockPos> lambdaLocal3 = this::m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH;
      List var2 = var1;
      var2.removeIf(lambdaLocal3);
      int var5 = 262282775;
      SelfTrapModule var4 = this;
      if (var4.m$$6VTEYM6lFjLkUJ55XXWyBUDGSm6NLXICoNwwuBKW9SyMl2TaKDMS78WNvG8tjHvDsxqjdsaYD6dkYaUZ3Rpf0tojMJZn3F7BZ(var5)) {
         int var6 = 1337892051;
         if (MioType0342.m$$5F0vhbBTo3QynEeP6VYDZxHtv57C56JJ5L3gDWpesybHqLZQPgEnW4BceBZnndgeezJ6LYPL9zEOuM2qJprcuPjMqJqaDAEpa(var6)) {
            return Collections.emptyList();
         }
      }

      int var8 = 874993496;
      SelfTrapModule var7 = this;
      if (var7.m$$LTNuc1vANUl6HQuEJ2E6Z9c1FaMi8ydmG32D6TjkaIopWZqMQ8nQn2ui2pjHISUzv8TKRCpOhVvsz94XIKAhr05gvgM2kren3(var8)) {
         int var10 = -2009263132;
         SelfTrapModule var9 = this;
         if (var9.m$$C1jgWJnAXdDlTTkuY97V20KI9mWb7TsSsC9hOtKYBhrtiVFric2EIYN8x5t4BfG8hRQk31hZMo3YSyvBq7hdRILqO8kVhNH6z(var10) == null) {
            return Collections.emptyList();
         }
      }

      int var12 = -1245111855;
      SelfTrapModule var11 = this;
      if (var11.m$$fdIYQaBf9VykujTjPO5DWGLdpvBKEZnVGaG6DWp4elRalUV3pduqNk0WT3QohOyJO4mLO92bCseFoYi7yLH5k0zSbu8pFL6K6(var12)) {
         int var14 = -130419953;
         MioType1494 var13 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
         if (!var13.m$$e5aD5lPFjoiq4WB5STjPMHgHaYPTo0uXm0vU5KrnkwtPn8ux5MG9Ia4zjM6vRJjZcg61gDVFg5kMSBzs3VPOHA6pHGBNfVKEO(var14)) {
            return Collections.emptyList();
         }
      }

      return var1;
   }

   @Override
   protected PlayerEntity m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr() {
      return m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
   }

   private void m$$3hfd0TbL7YGx36Sh1p8TWNZdp5qe02bBkABSwGTHxN0kIgN09fLx4UJDdDTMqkk7HWM9mEHjlFdvgx9YG3g7zMzOkGnWnznBG(int var1) {
      String var10004 = recoveredText$2();
      boolean var2 = false;
      MioType1316 var4 = new MioType1316(var10004, var2);
      SelfTrapModule var3 = this;
      this.m$$xchjVjTVYUhmo8FlOpqZ4L60q55C2stH5Mgu2eGl3X595wPaHd51adf09d8a3SEZT4gLCXjnUnG1xSpFJ0flCHoacMe3GqeVB = var3.add(var4);
      var10004 = recoveredText$3();
      boolean var5 = false;
      MioType1316 var7 = new MioType1316(var10004, var5);
      SelfTrapModule var6 = this;
      this.m$$dqDQRbCIjiSQzubZIDwactsZhqRnw8W7tGojpoYoJbjraXFdreV5BCRCo4j2WJX6VEGgGxKi0lq0tlLIuwx5BfDGN70cJztYM = var6.add(var7);
      var10004 = recoveredText$4();
      boolean var8 = false;
      MioType1316 var9 = new MioType1316(var10004, var8);
      MioType0042 var11 = var9.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt();
      SelfTrapModule var10 = this;
      this.m$$Gq08j4N0VbPRZ3siDk7Dgy81fd2UgWRVjMbBelBkOF3GCwR7kvG2X0NSd7QDD01V6dRz9Co6PNhZLMpmsuZ0IG9wpr3lpYLbX = var10.add(var11);
      var10004 = recoveredText$5();
      int var12 = (-479363803 ^ var1 >>> 4) - -1514525680 ^ protectionSeed & var1;
      float var13 = Float.intBitsToFloat(var12);
      Float var10005 = var13;
      int var14 = ((1082041724 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      float var15 = Float.intBitsToFloat(var14);
      Float var10006 = var15;
      int var16 = (1086390271 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
      float var17 = Float.intBitsToFloat(var16);
      MioType0535 var10002 = new MioType0535(var10004, var10005, var10006, var17, ((java.util.function.Predicate<java.lang.Float>) (var1x -> {
         int var3x = -567919307;
         SelfTrapModule var2x = this;
         return var2x.m$$R7LGK4M1WGrkmUvOoE9kCNqQgsHNz02OBjMZIy4Z9nYxDZpTnb4iD4RUi4N31Jff6X892wxBtdUxeSPnlUU13ttyfNJtUqt3n(var3x);
      })));
      String var19 = "m";
      MioType0535 var18 = var10002;
      MioType0535 var21 = var18.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var19);
      SelfTrapModule var20 = this;
      this.m$$8bPPcHuKShy4NeyGMKtrkXpoGPEEiQgUeCtLRl3QqOGygCrCOFZjkJnoaNBID8yDXJdjLxWvnaDwOfBnl0oNfHLVasjJO6W5g = var20.add(var21);
   }

   private boolean m$$fdIYQaBf9VykujTjPO5DWGLdpvBKEZnVGaG6DWp4elRalUV3pduqNk0WT3QohOyJO4mLO92bCseFoYi7yLH5k0zSbu8pFL6K6(int var1) {
      MioType0042 var2 = (MioType0042)this.m$$xchjVjTVYUhmo8FlOpqZ4L60q55C2stH5Mgu2eGl3X595wPaHd51adf09d8a3SEZT4gLCXjnUnG1xSpFJ0flCHoacMe3GqeVB;
      Boolean var3 = (Boolean)var2.getValue();
      return var3;
   }

   private boolean m$$LTNuc1vANUl6HQuEJ2E6Z9c1FaMi8ydmG32D6TjkaIopWZqMQ8nQn2ui2pjHISUzv8TKRCpOhVvsz94XIKAhr05gvgM2kren3(int var1) {
      MioType0042 var2 = (MioType0042)this.m$$Gq08j4N0VbPRZ3siDk7Dgy81fd2UgWRVjMbBelBkOF3GCwR7kvG2X0NSd7QDD01V6dRz9Co6PNhZLMpmsuZ0IG9wpr3lpYLbX;
      Boolean var3 = (Boolean)var2.getValue();
      return var3;
   }

   private boolean m$$R7LGK4M1WGrkmUvOoE9kCNqQgsHNz02OBjMZIy4Z9nYxDZpTnb4iD4RUi4N31Jff6X892wxBtdUxeSPnlUU13ttyfNJtUqt3n(int var1) {
      MioType0042 var10000 = (MioType0042)this.m$$Gq08j4N0VbPRZ3siDk7Dgy81fd2UgWRVjMbBelBkOF3GCwR7kvG2X0NSd7QDD01V6dRz9Co6PNhZLMpmsuZ0IG9wpr3lpYLbX;
      int var3 = ((847086416 + var1 >>> 5 | 847086416 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      MioType0042 var2 = var10000;
      return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
   }

   private float m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO(int var1) {
      MioType0042 var2 = (MioType0042)this.m$$8bPPcHuKShy4NeyGMKtrkXpoGPEEiQgUeCtLRl3QqOGygCrCOFZjkJnoaNBID8yDXJdjLxWvnaDwOfBnl0oNfHLVasjJO6W5g;
      Float var3 = (Float)var2.getValue();
      return var3;
   }

   private boolean m$$6VTEYM6lFjLkUJ55XXWyBUDGSm6NLXICoNwwuBKW9SyMl2TaKDMS78WNvG8tjHvDsxqjdsaYD6dkYaUZ3Rpf0tojMJZn3F7BZ(int var1) {
      MioType0042 var2 = (MioType0042)this.m$$dqDQRbCIjiSQzubZIDwactsZhqRnw8W7tGojpoYoJbjraXFdreV5BCRCo4j2WJX6VEGgGxKi0lq0tlLIuwx5BfDGN70cJztYM;
      Boolean var3 = (Boolean)var2.getValue();
      return var3;
   }

   private Entity m$$C1jgWJnAXdDlTTkuY97V20KI9mWb7TsSsC9hOtKYBhrtiVFric2EIYN8x5t4BfG8hRQk31hZMo3YSyvBq7hdRILqO8kVhNH6z(int var1) {
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var3 = var2.getEntities();
      Spliterator var10000 = var3.spliterator();
      boolean var5 = false;
      Spliterator var4 = var10000;
      Stream var14 = StreamSupport.stream(var4, var5);
      Predicate<Entity> lambdaLocal7 = var1x -> {
         if (var1x != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            Entity var3x = var1x;
            ClientPlayerEntity var2x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var10000x = ((Entity)var2x).distanceTo(var3x);
            int var5x = -2615995;
            SelfTrapModule var4x = this;
            if (var10000x <= var4x.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO(var5x)
               && var1x instanceof PlayerEntity) {
               MioType0973 var12x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               Entity var6x = var1x;
               Text var7x = var6x.getName();
               String var10001 = var7x.getString();
               int var10x = -1278762885;
               String var9x = var10001;
               MioType0973 var8x = var12x;
               if (!var8x.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var9x, var10x)) {
                  Entity var11x = var1x;
                  if (var11x.isAlive()) {
                     return true;
                  }
               }
            }
         }

         return false;
      };
      Stream var6 = var14;
      Stream var15 = var6.filter(lambdaLocal7);
      ClientPlayerEntity var8;
      Function<Entity, Double> lambdaLocal9 = (var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player)::squaredDistanceTo;
      Comparator var11 = Comparator.comparing(lambdaLocal9);
      Stream var10 = var15;
      Optional var16 = var10.min(var11);
      Object var13 = null;
      Optional var12 = var16;
      return (Entity)var12.orElse(var13);
   }

   private boolean m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH(BlockPos var1) {
      int var5 = -1867568495;
      boolean var4 = true;
      boolean var3 = true;
      BlockPos var2 = var1;
      if (!MioType1431.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var2, var3, var4, var5)) {
         return true;
      }

      MioType0042 var6 = this.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf;
      Boolean var7 = (Boolean)var6.getValue();
      if (var7) {
         return false;
      }

      int var8 = -561111701;
      boolean var10001 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var8);
      MioType0042 var9 = this.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq;
      Boolean var10 = (Boolean)var9.getValue();
      boolean var13 = var10;
      boolean var12 = var10001;
      BlockPos var11 = var1;
      return MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var12, var13) == null;
   }

   @Override
   protected boolean m$$nHItgD2AHABbywbibGQEzx05mgwF3c0iYwNH8Fgt13Gko6rDjlFacUiAX5UF5dDukcOOVxW6ig9mcb6PunuBNetyAHtUwTmWO() {
      return false;
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u001eM\u009b\u001bJ",
         "\u00d6\u00c5Rv\u00fa\\h\u00fd'y",
         "\u00e2\u00aa\u0001\u00b2\u00ea\u00ecA\u00f9c\u001c\u00ce/\u0094\b\u00be\u00db\u00d03[\u00e4\u0082\u00e0x",
         "\u001b,6*s\u009d\u00d1\u00ff",
         "\u0092\u0099\u0098\u00e9\u00ba\u0004zg",
         "\u00a0g\u00de6i\u00e4u\b\u0087\u00cbvZ"
      };
      i = var0;
      String[] var1 = new String[6];
      j = var1;
      long[] var2 = new long[]{
         9129600877668966467L,
         -94621157843873630L,
         -4050476270144388016L,
         -1124306875443401905L,
         1071580358309485445L,
         276443054663078551L,
         -2565103879855359879L,
         -4892361316785587471L,
         2060938264839994185L,
         46066776972781260L,
         -4078816881401962209L,
         -640629395748911407L,
         -5999232402421641110L,
         -6633457341060854212L,
         -2292647290530130514L,
         485467471811766790L,
         -6498234969787242355L,
         -1677191807668780421L,
         -9143855566175523871L,
         -2631310959667294747L,
         2333493360238570043L,
         1949352558590853987L,
         -7519147321706157589L,
         -5547463820512886785L,
         -6208956056930874482L,
         -1622589555747622552L,
         1735460372695681635L,
         -2044528036124576508L,
         3963450924838356907L,
         -6346531013836989134L,
         -2839267054832385775L,
         -3269685570323451097L,
         -5905054344087310598L,
         -6329818795727670709L,
         2147353768932670392L,
         6158473707657616391L,
         1587366036958259692L,
         8451734826011941129L,
         8627880636670376889L,
         3909900084453964823L,
         3355482602264874231L,
         -1455708069155308475L,
         8220109308251854277L,
         -368359470311117316L,
         -2700791966660767931L,
         6189930864832345914L,
         9113422550363760838L,
         -5644000062172952125L,
         3317980241762019268L,
         6209382020358089850L,
         8298339635588599658L,
         -6104905941195277250L,
         -5323533621697159486L,
         5366268581528229082L,
         -6785724763764659999L,
         5047255263840315504L,
         -6353347783807163040L,
         -5401396784337464732L,
         4480757960993500062L,
         7472337715692449509L,
         -6141162967372862426L,
         -4964982453025187819L,
         1912131846770818953L
      };
      q = var2;
      Integer[] var3 = new Integer[63];
      r = var3;
      long[] var4 = new long[]{
         7569824660820233067L,
         1479341858377723226L,
         3381286363462325647L,
         5814565317498429227L,
         2690312759354169036L,
         7940905992193866094L,
         7016492215845415652L,
         6865487133465530876L,
         41594254636074180L
      };
      y = var4;
      Long[] var5 = new Long[9];
      z = var5;
      Object[] var6 = new Object[]{
         "gy4w\u0003slv%8opbt'wC",
         boolean.class,
         "\tWxW=K\u0007^?_:PJ_r\u001eds*h\"`gE!XoMg\u001dV\u0000>Q\u0018^\u000eB\u0002t\u0002KWw\u001e}\u001cT\u0016U%t'M\u001d\u007f\u001aY=i>B=O\u000eJ\\ZfI`L ^dk5q\u0010f\u0010\u000e\u0015O+Q2J\u0012\u0016>a\u000e\u007f\ft-jo|\u001do+\n`]%\\\t]1s0",
         "NQnd\u0012NE^\u007f+s@NU{q",
         "\"\u007fy\u0010Cr\"\u007fnLO}84nROh?E;\r\u0016",
         "V\u00115\u007f`%]\u001e$0\u0007=Y\u0002\"|\",",
         "B.1lbi\\&+#\u0003l\\&(c-p",
         "a\bXbYm\u007f\u0000B-4wf\u0019Oq\u0016ld\u001b",
         "M@C\u000fn SHY@& IBA\u0007/;\tg@\u0000#!NN[",
         "t:$Wtmj2>\u0018\u0015zt>1B)",
         "[\u0001(\u000b\u001cRE\t2DASC\u0005?\u0007\u001ctE\u0012;\u000b_",
         "pnD\u0003c\u001bnf^L>\u001ahjS\u000fc=n}W\u0003 =o\u007fB\r?\u001a",
         "u\u007f\u0000&3\u001ekw\u001aiN\u001bsw\u0002\"o\nkq\u0004",
         "a\u0000y\u001dOg\u007f\bcR\u0007ge\u0002{\u0015\u000e|%1}\u0019\u0005{h\u0000{\u0019",
         int.class,
         "Vv/bpCVv8>|LL=8 |YKLj~$\u001d",
         "$j#\u0003(9$j4_$6>!4A$#9Pe\u0018sa",
         " BJj\u0000\b+M[%}\u00108JRl",
         "?\r<>\u0010\t1\u0004{6\u0017\u0012|\u00056w P\u000bQQ\u0014OP0<#\u0011OU4\u0005X6\u0014\u000b\u001a;b?3,\u0019\t};@>>\u000fsg3+b\u0019X\u001c\u001b\n\"\u001ay\u0005+-?2b'\u00167\u001b<f\u001b\u001b\u0007$\"C\u0001\u0003\u0005#\u001fW\u0000\u001061<Z\u0001/V8\\Q\u0006LU'+!)\u0001$g\\W)8",
         "y\u0018\u0003Sh y\u0018\u0014\u000fd/cS\u0014\u0011d:d\"@I3",
         float.class,
         "))`Ur7' ']u,j!j\u001ca4w?-NY<.4!@\"3#-%m,\u001f\f\u0016\u001bkL\u0012 \u000b,\u007fy`\u0012\u0004\u001d\u0000u\u001e\u0006\u0000,Uk*\u0006\u000fyzI\u000f\f\u0007?\fI\u0014*\u007f\u0014\tZ\u0016\u0000\u0015zR,\u0011 {\u000f\f}2.'\u0004ax\u001f\u0005\u001d<Qh7'|\u0016op 3\u0019\u001f\r\"",
         "lwf!=.gxwnU.iwd",
         "%3U :\u0005+:\u0012(=\u001ef;_ik\u0007\u001b!>.\t.:;C~7\t.&\f\u0004\u0018?\u000f\u0010\r.\u0000=2\u0001)>69$.\u001e '!p1\r\u0000\u000b\f:1B:\u0019\u00058,K}f8{o\u001e+\u0019\b90\u0001\u0007\u00003%g\u0015\u0015\u0004\u0000\u000115\u0004\u0006\u0004\u0002\u00077\u0019\u0018\u001a\u0005%K\u001c\u00170;.>|g",
         "\u0018S\u0014\\R\u0018\u0016ZSTU\u0003[[\u001e\u0015r\r\rUKZK4\u0019T\u0002kU\u001b\u0003\u0002P{k\u0004!nqH\u000bC\u0003u|Vv\u001c\u0014t\\\\Z\u001b\u001ayWY\u0002F\u0007gcX\rO/W\\dH\u001a2@]GQ\u0014\u0011_ORPA@boh\u0002:-W]@U\u0006\u001f~l\u0003q1/\u0007juV2\u0016e[h\\",
         "x~u\u0015+\u0000vw2\u001d,\u001b;v\u007f\\\u0003?&*\u0019>*\rG#\u0015=r\f{L\"\u0010,\\`\"/4\u0015\fYw9*&\u0003 s\u0010N8!{w?\u0000v;Vt9\nwY^t#\u001c,\u0004]V\u0015*,\u001a-.*\u001f\bZvPl(w_dHl2\u0001\u001f-Z49\u0010\u001cMo6;'[\"wc.\u001a",
         void.class,
         "\"_d/(p<W~`Jl;J",
         "hLy\u0011FtvDc^+nnAj\u0013\u001chmC|",
         "s92'rq}0u/uj018nXRJ\u001am~#I|\u0016t?(}V\f^\u001aCXo\u001aexiH),{\u0001Q/x\td\u001dUrgmq&OKO\u001f[\u0006wGD$()h.x%e\u001c\u007fUH\nh9(Yg)Z\u0000Rih8w\u001aLmP\u0016x.hWR=hyCr{\tdz*",
         "Y$\u0007f\\5W-@n[.\u001a,\r/Gn\u00044\u0011^r\u0019vu^{T\u0015Nq@OAlV2\u001czq/Vug2l7V\u0004B3A7M\u0012\u001ejr\u0014Y9E=\u0006\"y\u0007@ac\nr\u0011DY\u007f(Nr\u0010~[,R'hsD0]%\u0019h\u007f#B\u0004{[S+d\u0003yO~\t@t[=C",
         "a\u001b\u0004|p\u001fo\u0012Ctw\u0004\"\u0013\u000e5v\u0007t\t\u0012!+*g6Y\u007f\\\u0000t\u0012\\i-\u0002xFIRW?v?oXm5o\u0012Lh`\u0012N\u001cr&pAo\u0011E{z\u001e}NGT[A>\u0013k}]\u001e=\u0015l%R\u0011\\\u0010_bk\u0007C6hSr:m+\u001ae+8=GXtc't\u0004A]j",
         "LEi!H'LE~}D(V\u000e~cD=Q\u007f/<\u0016v",
         "i`3,7/i`$p; s+$n;5tZu1ov",
         "Q.([Fk_'oSAp\u0012&\"\u0012jGK\u000ecZd2s&C\u0005CCS/WPa<\n\fb]VUN|qB\u001aj^8n`fAr-`qmK~|s\\mKd\u000fa\\NWO*RqnSy<o\u000ebMm)mwe3\u000e,n`\u0019]H\u001bLZHb\b\u001e1{cahrC{n",
         long.class,
         "\n{l\u007fT$\u0004{*u:'K(\u0015Q|?\f=/D|\u001f\u0003:\u0011TG\u000f%>\u001c3hs\f=\u001fd\u007f#Wu=huy]HoQX!\u000eE6ue\u0010\u001eA\b=\\\u001b\u0001>,l\u0000:\u0005D\u0010Vg0\u00194\rN`\t\u001fC1SD9\u00155m]{\u0001.d+5\u0007-\u0019k\u00147Y8\nbj\rS+\u0002{-c\u0005}WhQv^3\u0015=nq\u00030g",
         "\u0015\f6\tXQ\u0014\u0004=\u000fd\u001d\u0013\u0014!X\u0005\u001b\t\u000367^XMU-\u0007\b\fH\fL^\r\u0005\n\u0012\"\b[P\u0019n7S\u0015\u0012LQ0\u000e\u0016`",
         "9\u001c- lG7\u001ck*\u0002DxO[k`N\u000b!v\u001bRM\u0018\u0007L\u000ea\\\u0005R/\f8\u0019\u0017\"!7]Kk?k\tyje\u0003W.Ap\u001e\u0003j.c\u007f\u001a\u0019q98l\u00152Vbr\u001c(_Z<M\u001149I19\u001841U59p\u000f\u0012n\u0018{\u001e4\u000fJ\u0013FX\u0013Ss\fbg\u0014]bRkH1\u001cl<=\u001ed\u000f\u0010;z^?\u0005-(hG=c",
         "WxkHuNDjrJ\u0013\u0016S|tD\u007f$\u00030,\u001e\u0013\bZqf\u001a,\u000f\u0007r\u0014",
         "\u000b\":\u001299\u0016\"r\u0000\u0006s\u0007>/\u001ekH\u0004[y\u0003w{\n4%\u001e{3j ,\u0011t0U'q\u0012\u0006",
         "\u0002x;Px\u001c\u001c{4G\u0019C\n{\u001cCeY0`\u0018F~K\u0010\u0007?K|]\u0010ii\u001d)Nlj<O L\u00107n_x\"",
         "\u0003!\"\n&\u0005_c'V\u0017^J6=\u000eN{Z^vSqV\u0017+4^NT:`/lPJ\nX\u000bphx-B\u000frxf\u0017*\u0015rQ{*b/\nF\u007f^@rjfa\u0007f\u0000a~\u00017c\bh&y:!}W/Z\u0003fqMm^\\ \u0001WPQ:k|U^g;#/Hz\u0007*U63r\u000bX|/IjE\u001cxMHsJ\u0014#rO.Ifa)Be\u0002YftA\u0017R\u000f\u007f2Oy\u0004Y*!3l_\u0017ht\fk\u0002\u0014\u001a",
         "^\u00160<qQZ\u0018/:\u0014Q\u0018d%zy6XQ+cu\u000e\u000fO'1\u0014\f\u001aC#`,[\u0004Oq\u0001",
         "\u0016N\u0012w\tb\u0016\u0014\u00062h\t4S&\u001d\t0\u001fHJ\u0016Ub\u000ek(\bW\u0002)L\u00137\rcMk\u0010>\u0019c)kM,!\u0000\u0001u'q\u0017\u00029f\u001e'\u0015?2\u0015\u001dp&6>L86$!)D*\u00100 /{F\u0006,>0\u0014\u00156\u001a5Lh\u0010\u00118\u001d\u001e\u0012&\u0017(0:l\u0007u(+\u0010g7L\u000f7@Q\u0019<\t!\u0016Sw%\u0001>\u000fW\u0019sWk\u001c+",
         "ZTR\u001c-RN\fG\u0001N\t\u001d\u001fb\n)\u0012IxNW\u0005\u0012H\u000fv \u000e>hYx:?\u0016Zm\u00065!\u000b\ro\u0001\\35}T{(5#S\nNY\u001c\bK\u000br(q\u0000|wY\u0018.\u0005|\tB=\u0007T\u000ep\u0007\b\r!ryD\frUN\\F\\\u000e\u0000RX\u0003,(7\u0001\u000fe\"\r\u0015\u0001O\u0006g%\u0000PZ\u0000\u001a\"WCL<\u000e'\tNORXq\\]3G\u0003?\u001e\b\f@^<l",
         "\u0010][0SlEE@3k9\u0011EFl\u0007\u000bA\u0006\u001d:k5\u0004FMmV&\u0016_O\u000b\u00066\u0011\u0000Hw[d\u0001X&",
         "\u0006rk\u00158nZ0nI\t5OevqL.^,M\u00156\u0012#\u0004c\u0016c\u0014\u000f\u0018X\u0016F\u000b9 4O1-\u0003\u0003`\u0013m\u0001%saKp0:)M@2< q@oe=\u0013\u0003Vgj\u00002-?}D!\u0013\u0007c\\R\t,\u0000^iD1?\u0011?LR6Y9mKc\u0014X\"_^x\u000e\u001d\t`,`9\u00066xB6oS%\u0004Wm!\u0011p;P0\"c",
         "rmN\u0017|3(oH\u0011\u0013/!o\u000bKi8\nq\u0010ln1(\u0016LRy7-.\u001bLueL,\u000e@q4t{\u0010L#U",
         "$/a(z[*/'\"\u0014Xe|26Ul\u00109\u00164%c83!8H_\u0011\u0017a\u0016Kr\r<$$^~\u0004\u0002:\u0004[T\u0006n\u0010\u0005l\u0001$4\u00063p`\u0017k$6iD\u000f3d\u0005H\u0006\u00107<\u001de\u007f\u000el9\u001eS\fs:\u0017!ys.\u0001=eey\tm?bff#-l\"Zyw\u0013bZ}T,/ 4+\u0002y<\\!pL;ic&-OI",
         "H\u0017\u0001E34\u001dY\u001b\u0005V6\u0017\u0003|Ai-\u001b_\u000eD2:\u0013e@C'n\u0013\u0002DM8hv",
         "\u0001p(\u0002l\u0016^!2SU\u0010Nc~pm\u000b\u0002%\tb2N;>%s8-\\\u0011\u0012r\u0007\u0005\"3=\u0003j>_q\u0001|h1Y \u000fa-\u0018\u0019>)~,10\u0016\u001bQ\u0018\u0013=s\tU8?0)%R:\u0018\u000f=\u0001\u0000\u0011$:\u000brL\u00182\u001f\nyG\u0017\r\u0018$>f70\u001b\r:W\u0019</7*><\u001c\u00070?PjJR#CE1\u0004\u0010v|Bl\u0007b",
         "(T\u0011ETn6W\u001eR5./O\u0001Zr>FF\u0016Z\f>:\u001bDJTP(T\u0011ETn6W\u001eR5",
         "v\n\u000b}:\u0006e\u0018\u0012\u007f\\^r\u000e\u0014q0l\"NK)\\Q L\u0014q'\nn\u0000E\u0016",
         "`c^D\u0015snc\u0018N{p!0\u000eG4,uyYQ%SQa\nT\u001dmSD\u0012k\u0005%I,(G4J}&\u001at\u0006{vl;S\u0002^<\\[o)e0z<g;zW^&\n\u001cESa\u001ay@PMs\u001bU\"K\u007fn<])EuR!\n\u0019Q`L\nr\u0001O_`/iA\u007fRx$6\u0012|hc\u001fXD*=pc[\u0011x4r\u001f\u0006Chl\u001c",
         "\u0007B6GaJ\tBpM\u000fIF\u00115kSa;x5QAN.^Vw2\u0011:mTDEq&rPP1j.mJ~hj\u0015Bv\u007fLs[fzpk\u00166THyJwU\rTsqcZAiuq`\u0011MrWcW\u0003lG\u000bcO;TVg4v\u0012S3IhN/\u007fYS4bUwY5fE\u000fBw[0\u0013ZQ\u000bNk]\u0018\u00044I6^j",
         "\u000b@M :#]\u0014Hy[v\u001dT>@<oAC\u0007~\u0012CUENy2t\u000b\b7W\u001c\u007fm\u0002\u000b\"?)u1\ne\u0017^\b6)!<\\_I0_\u001bQo\u0017\u0018\u007f8mi27#\u0003sX\u0003J+\u0017]\u000eI\u0014X\u0007\\_81V\tBm\u0005<[\u000bRh\u0007:Abco;\u001c#!\\l\u0017\u001e\u001b2zT\u0007\tud,\u0001\u0014u`?bCAJgba1",
         "\u001c(f\u0019R;J|c@3dKl\u0000KWvK\u0010dZYiG(3DU;&",
         "pAK2xk&\u0014\u00157\n)4\u001dNwg(%\u0005Hq\nb(\u0000B1i6+HR\u000b",
         "\u001f4:nkP\u00037mh\fKPj:nebA\"\u000f\u001dnI\u001d?k\fF\u0013'\u001a5\u000bIn\u0013\u0006>\u0002Tr\u001b~*\u0003i\u0016\u0002\u001bj\u0010vH\u001f9+\u000bj\u001e\u00016j\u0016C\u001f=/k!nkB8\r\u0011n|\u0017)ijcb\"\b8nok'\f%(7p$\u0001\u0017\u001a2V<\t\u001d\u0015bp?\u000b\u0010SeG\u00199+=3\u0011L*W(h_\u000e\u007fh/5\\|",
         "\u001cU7D&=L\u0011\u0007\u0000w0\\C@\u0010\u001e/E_uG!(\u0018\\\u0007Ced\u001b\u0016n\u0013!T",
         "k?ShX\u001c=kV19I}+\u0011\rKHhw7\u001eFCmaP9\u007f\u0012iz;\u0002GUm`\"k\u0002\u001c)E$*}R\u001d?T\fFe\u001cc\u0012\u0012sn`}\u0014>X|!a(1XUa^7h\\Wnj)7|\u0010>X\b4[v=h\u0015?\u0000O\bJ3\t\u0007\u0016\u001d?:bFk0Y\u0017S\u0003\u0014i<\ncU@lek",
         "B\r\u0000Sx-\u0012I0\u0003'#\u001b\u001bY\u000f\u001e-\u001b\u000b]i; \u000e\u0004\tV<}\rv",
         "nLTNE@5\u0002\u0018\u001f\"Ti\u000f1RXZb\u001cjENZmO\u0017B\u0019I{s",
         "8.pl\\4<-bq,)?3weh%!7\u000buU6(t;hU~:K",
         "1\u0005Q|j8g\u0014\u0004uZ`f\u000b\ny6R2GS'`\u00057O\u000e'(<a\u001aP\"Z",
         "\u001b\u001aY`~cGX\\<O8R\rj\u0019\u001e6,\u001cP\u0005)<\u001eB_9. 0po<\u0003'\"O\n42g2jo%\u0003;\u0006HN&\u0006\u0016\u0011dOb.!\u0003s\u000e$v\"\u0015s\u0007\u0006*\u00185pta\u0014!A\\W\u0006%09zG\u0000\u001f\u0004$Dp2,\u000f\u0005dQ\u00003\u0006\u0010_Mfp\u001b4@sY*m@GT#2#\u0004C6\"+,\f\u0018\t%v/~ZR(=dA]\u000f+O;F\u001cMc40CEPY",
         "\u0013\u0005Xf \u001a\r\u0006WqAJ\u0019\u001d\\h\u001fM\u0019\u0007X\u0014,N\u0010C[hq\u001c\u0000\u001b5",
         "]\u00125T\u001faXI\"\\%x\u0007H3P_r\u0006BK\u0004\\}_R:DCa^-v\u0006[~Z_s]Lv`",
         "muY\u000eu\u0000<<\u001fI\u0017T/+\u000f7l\n^Z\u00079^CHx\u001b\u0015'tbx:'mz|Y\u001a\u0013sV2J$.mtd9WHVT^`\u00040,j[Z\u001b\u0013(`gz\u0006\u0005XI>7\"Mhx\u007f|\u001c7\\~?\\\u001e\bYImm\u0003\u0015YsGD*+u\u007f2{>GtCR]VwlUru_Hk\bq\u0007\u000f\u001erN\u007fiYH']\u0003f_G*\u0000qi\u001aI*1",
         "j2B\u001bY\u001cd2\u0004\u00117\u001f+a%Vs5Dq:Ph5}.\u001a4I=`\u0000N\n|<~\u0014\u0010\u0012w<uuE.}\u0018B\u001f>\u0018\u000b(6+.\u0019{(\u007f\u0011\u0019\u0003\u000b\u001bKq%4VFAvF+Y\u00149\u001dOX\r\u0005w\u0007\u0003\u0005j\nj\u0016'\u000fS'ZtD\u0015K\u000bi\u000b=\u0015j\u0003{v\u0019i^\u0013b2\u0003\u0007\bE7!\u007f\u0012S\u000but@\u0015\u000e\b\u0007",
         "X\"\u001bP}zV\"]Z\u0013y\u0019q\u001dB}p\r\u0001Lf,Mz-\u001d\u001cH|\f%\u0016~LZg1^\u001fjq\rgLhpU\u007f\u0006YmO\\E\u001b\u001eARsse\u0017LWl\t\u0000dn\u007fPi\u0018_Ap#u\u0002c\u0013vQu?Bl\u007fbZ-\u0017s\\'ZbTga[V\u0012@}unS\u0017i\"zuP\"ZL,#\u00051&C*,\blTLo\"\b]",
         "\bUs\u0006E;Y\u001c5A'c\nKLE\u001f2]F|\u0013K7\u0004'vG\u001f1\u0007\u0017 \u0013\u001ahf",
         "PvoUr0\u0004{~\fH'\u0013ji\u0000-\\_t}\u0004r?\u000bw5\u0014H'\u000bavPw Vb\u0004W:!Vuc\u0002t;\u0016\u0010",
         "\u001e\u0003\br\u001f>\t\u0015Rwo<]U\u0006I!\u0005\u001d\u0015 (\u0000\u00068\u0019 \"_\u001b4 4O-\u0010\u0016\u001c\tk\u000b(\u001e0YZ\u0010\u0001I\t7L\b\u001a\u0016#UbV#\u000bG#y5&2\u0012\u0012n\tc\u0015&\u0017mV;#(QrV(;\u0001\"X-b\u0011\u0002&h/\u0012,\u0001$O0\u001aAB1(\u0004$K4 \u0013\u00045\u0010\u0010Un\u0003b\u0003\u0006i|\u00158\u0010\t\u000ek\u0003b\u0015y",
         "N?5w%?\u001bq/7@6\u0011)4#:XA.9< 7\u001d35t@f\u00020q+'3L*1N"
      };
      O = var6;
      String[] var7 = new String[76];
      var7[1] = "java/lang/Boolean";
      var7[14] = "java/lang/Integer";
      var7[20] = "java/lang/Float";
      var7[26] = "java/lang/Void";
      var7[35] = "java/lang/Long";
      P = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "SelfTrap";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Covers you with blocks.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "OnlyHole";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "OnlyStanding";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Smart";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "EnemyRange";
   }
}
