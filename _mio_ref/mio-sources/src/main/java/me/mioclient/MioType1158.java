package me.mioclient;

import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public final class MioType1158 implements MioContract1416 {
   private final Map m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya = new ConcurrentHashMap();
   private final Map m$$JYAUlimNG0VMyiAcYrexHsF30oS1qQ8JRNMOQ9N5yjrPsRtBzs6zz0Q8HJFfi8xVOD6doTczGkXWlggKcN5egu633BHVX3rJS = new ConcurrentHashMap();
   private static int protectionSeed = -1505519614;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType1158() {
      MioType1158 var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1158 var7 = this;
      if (!var7.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType1552.MioType1554 var8 = var1;
         if (var8.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof EntityStatusS2CPacket var2) {
            EntityStatusS2CPacket var9 = var2;
            if (var9.getStatus() == 35) {
               ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               EntityStatusS2CPacket var10 = var2;
               if (var10.getEntity((World)var11) instanceof PlayerEntity var49) {
                  PlayerEntity var12 = var49;
                  GameProfile var13 = var12.getGameProfile();
                  String var53 = var13.name();
                  Map var10000 = this.m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya;
                  BiFunction<String, MioType1158.MioType1159, MioType1158.MioType1159> lambdaLocal16 = (var0, var1x) -> {
                     MioType1158.MioType1159 var10000x;
                     if (var1x == null) {
                        MioType1158.MioType1159 var2x = MioType1158.MioType1159.m$$uRBsV5T7AvDMU2vWZwSJHt2YnFzlYHoAtvKSdihkw0f2vzxk4HQ8LgZmPLeLHYY1f0eUx7tUY9TKAOd3m3RN8Cr31OzC9UVZc;
                        var10000x = var2x.m$$PRDngpmNpmAceo71eYLYuSCoX7j3H4dZMFiavulBDDoCCt4cuC1CKYh1XBNhKvo8aYFysiZhD4V3UwjfQtPo8jlrlCTkGd0Mx();
                     } else {
                        MioType1158.MioType1159 var3 = var1x;
                        var10000x = var3.m$$PRDngpmNpmAceo71eYLYuSCoX7j3H4dZMFiavulBDDoCCt4cuC1CKYh1XBNhKvo8aYFysiZhD4V3UwjfQtPo8jlrlCTkGd0Mx();
                     }

                     return var10000x;
                  };
                  String var15 = var53;
                  Map var14 = var10000;
                  var14.compute(var15, lambdaLocal16);
                  MioType0280 var58 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
                  String var18 = var53;
                  Map var17 = this.m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya;
                  MioType1158.MioType1159 var19 = (MioType1158.MioType1159)var17.get(var18);
                  MioType1092 var21 = new MioType1092(var49, var19.a(), MioType1092.MioEnum1093.TOTEM_POP);
                  MioType0280 var20 = var58;
                  var20.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var21);
               }
            }
         }

         MioType1552.MioType1554 var22 = var1;
         if (var22.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerListS2CPacket var47) {
            PlayerListS2CPacket var23 = var47;
            List var24 = var23.getPlayerAdditionEntries();
            Iterator var51 = var24.iterator();

            while (true) {
               Iterator var25 = var51;
               if (!var25.hasNext()) {
                  break;
               }

               Iterator var26 = var51;
               Entry var54 = (Entry)var26.next();
               Map var59 = this.m$$JYAUlimNG0VMyiAcYrexHsF30oS1qQ8JRNMOQ9N5yjrPsRtBzs6zz0Q8HJFfi8xVOD6doTczGkXWlggKcN5egu633BHVX3rJS;
               Entry var27 = var54;
               GameProfile var28 = var27.profile();
               String var30 = var28.name();
               Map var29 = var59;
               var29.remove(var30);
            }
         }

         MioType1552.MioType1554 var31 = var1;
         if (var31.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerRemoveS2CPacket var48
            )
          {
            PlayerRemoveS2CPacket var60 = var48;

            java.util.List var61;
try {
               PlayerRemoveS2CPacket var32 = var60;
               var61 = var32.profileIds();
            } catch (Throwable var46) {
               throw new MatchException(var46.toString(), var46);
            }

            List var5 = var61;
            List var52 = var5;
            List var33 = var52;
            Iterator var56 = var33.iterator();

            while (true) {
               Iterator var34 = var56;
               if (!var34.hasNext()) {
                  break;
               }

               Iterator var35 = var56;
               UUID var57 = (UUID)var35.next();
               UUID var37 = var57;
               ClientPlayNetworkHandler var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
               PlayerListEntry var6 = var36.getPlayerListEntry(var37);
               if (var6 != null) {
                  Map var62 = this.m$$JYAUlimNG0VMyiAcYrexHsF30oS1qQ8JRNMOQ9N5yjrPsRtBzs6zz0Q8HJFfi8xVOD6doTczGkXWlggKcN5egu633BHVX3rJS;
                  PlayerListEntry var38 = var6;
                  GameProfile var39 = var38.getProfile();
                  String var10001 = var39.name();
                  long var40 = System.currentTimeMillis();
                  Long var44 = var40;
                  String var43 = var10001;
                  Map var42 = var62;
                  var42.put(var43, var44);
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      ClientWorld var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var7 = var6.getPlayers();
      Iterator var2 = var7.iterator();

      while (true) {
         Iterator var8 = var2;
         if (!var8.hasNext()) {
            String var34 = null;
            Map var22 = this.m$$JYAUlimNG0VMyiAcYrexHsF30oS1qQ8JRNMOQ9N5yjrPsRtBzs6zz0Q8HJFfi8xVOD6doTczGkXWlggKcN5egu633BHVX3rJS;
            Set var23 = var22.entrySet();
            Iterator var35 = var23.iterator();

            while (true) {
               Iterator var24 = var35;
               if (!var24.hasNext()) {
                  if (var34 != null) {
                     String var33 = var34;
                     Map var32 = this.m$$JYAUlimNG0VMyiAcYrexHsF30oS1qQ8JRNMOQ9N5yjrPsRtBzs6zz0Q8HJFfi8xVOD6doTczGkXWlggKcN5egu633BHVX3rJS;
                     var32.remove(var33);
                  }

                  return;
               }

               Iterator var25 = var35;
               java.util.Map.Entry var36 = (java.util.Map.Entry)var25.next();
               java.util.Map.Entry var26 = var36;
               Long var27 = (Long)var26.getValue();
               if (var27 + 120000L < System.currentTimeMillis()) {
                  java.util.Map.Entry var28 = var36;
                  var34 = (String)var28.getKey();
                  Map var37 = this.m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya;
                  java.util.Map.Entry var29 = var36;
                  Object var31 = var29.getKey();
                  Map var30 = var37;
                  var30.remove(var31);
               }
            }
         }

         Iterator var9 = var2;
         PlayerEntity var3 = (PlayerEntity)var9.next();
         if (var3 != null) {
            PlayerEntity var10 = var3;
            if (!(MioType0869.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var10) > 0.0F)) {
               PlayerEntity var11 = var3;
               Text var12 = var11.getName();
               String var4 = var12.getString();
               String var14 = var4;
               Map var13 = this.m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya;
               if (var13.containsKey(var14)) {
                  String var16 = var4;
                  Map var15 = this.m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya;
                  MioType1158.MioType1159 var17 = (MioType1158.MioType1159)var15.get(var16);
                  int var5 = var17.a();
                  String var19 = var4;
                  Map var18 = this.m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya;
                  var18.remove(var19);
                  MioType0280 var10000 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
                  MioType1092 var21 = new MioType1092(var3, var5, MioType1092.MioEnum1093.DEATH);
                  MioType0280 var20 = var10000;
                  var20.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var21);
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1574 var1) {
      int var3 = -728590565;
      MioType0431 var2 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      if (var2.m$$YNYXrDeBoo0tcBdtkZdrvKgnXKVkhrZ7QWBeS5J8PxTq1n7TSFkf4Jyf3oubyNt7VTVv9mjqrSkANJzTpGmu8TRyJPiLWcGli(var3) != null) {
         MioType1574 var4 = var1;
         String var10000 = var4.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5();
         int var6 = -728590565;
         MioType0431 var5 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         if (!var10000.equals(var5.m$$YNYXrDeBoo0tcBdtkZdrvKgnXKVkhrZ7QWBeS5J8PxTq1n7TSFkf4Jyf3oubyNt7VTVv9mjqrSkANJzTpGmu8TRyJPiLWcGli(var6).address)) {
            return;
         }
      }

      Map var7 = this.m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya;
      var7.clear();
   }

   public int m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(PlayerEntity var1, int var2) {
      PlayerEntity var3 = var1;
      GameProfile var4 = var3.getGameProfile();
      String var10001 = var4.name();
      int var7 = (((932859324 ^ var2 + 13) + 14 >>> 14 | (932859324 ^ var2 + 13) + 14 << 18) ^ protectionSeed) - 13;
      String var6 = var10001;
      MioType1158 var5 = this;
      return var5.m$$qvud4YhTUfxjyJyZl0Iz4fxCMIerBhPH4jQGIf3zfM5WY2JYtRnmHTmoevZgrwA7VjVcFXjlNAL7Q7LyGBWYGwbxallUyAUMU(var6, var7);
   }

   public int m$$qvud4YhTUfxjyJyZl0Iz4fxCMIerBhPH4jQGIf3zfM5WY2JYtRnmHTmoevZgrwA7VjVcFXjlNAL7Q7LyGBWYGwbxallUyAUMU(String var1, int var2) {
      MioType1158.MioType1159 var5 = MioType1158.MioType1159.m$$uRBsV5T7AvDMU2vWZwSJHt2YnFzlYHoAtvKSdihkw0f2vzxk4HQ8LgZmPLeLHYY1f0eUx7tUY9TKAOd3m3RN8Cr31OzC9UVZc;
      String var4 = var1;
      Map var3 = this.m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya;
      MioType1158.MioType1159 var6 = ((me.mioclient.MioType1158.MioType1159) (java.lang.Object) (var3.getOrDefault(var4, var5)));
      return var6.a();
   }

   public long m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(String var1, int var2) {
      MioType1158.MioType1159 var5 = MioType1158.MioType1159.m$$uRBsV5T7AvDMU2vWZwSJHt2YnFzlYHoAtvKSdihkw0f2vzxk4HQ8LgZmPLeLHYY1f0eUx7tUY9TKAOd3m3RN8Cr31OzC9UVZc;
      String var4 = var1;
      Map var3 = this.m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya;
      MioType1158.MioType1159 var6 = ((me.mioclient.MioType1158.MioType1159) (java.lang.Object) (var3.getOrDefault(var4, var5)));
      return var6.b();
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         3980353531168816754L,
         -4895108124266969877L,
         -5197142749545317550L,
         -2711247621660646017L,
         8054494915896443844L,
         4695364646345719841L,
         1201283368689289211L,
         7887013147715624702L,
         3871165314356887739L,
         -4822086113431671261L,
         -4202550642397454251L,
         -8832259045650801398L,
         -3614022642090638098L,
         -469297187986700659L,
         -8785387977021620691L
      };
      c = var0;
      Integer[] var1 = new Integer[15];
      d = var1;
      long[] var2 = new long[]{8486128253766677393L, 8478388368659168164L, 2506256881332567498L, 5906525608753039972L};
      e = var2;
      Long[] var3 = new Long[4];
      f = var3;
      Object[] var4 = new Object[]{
         "4a\u000b\u0005N\u00194a\u001cYB\u0016.*\u001cGB\u0003)[M\u001c\u0013C~g\u0013JP\u0003\u00056H\u001b\u0016",
         ":N\u007f]&O3@|\u0014eA,Uz\u001f\"Bwfs\u001e.p+Nt\u001a'E",
         "=q =`8#y:r\u0003,'",
         "p\bBmx[{\u0007S\"\u0019Up\fWx",
         "\u000e\u001fI[xJ\u0010\u0017S\u00140J\n\u001dKS9QJ<V|#Q\u0007\nVU8",
         "*\u001dgE\u001cF!\u0012v\naS3\btI",
         long.class,
         "R\u001e\u0019GHCL\u0016\u0003\b/B]\r\u000eR\tD",
         "ama\n\u00180amvV\u0014?{&vH\u0014*|W'\u0012Cj",
         byte.class,
         "]\u0014\u00162YFS\u001dQ:^]\u001e\u001c\u001c{\tS~D\u000e\u000fxX{\u0003I4x\u001aR!\t\u0012h\\q\u0010v\u001a\u0005bF\u000bp+qN\u0002!o'\u0006\u0011\u0005\u000bz,r^t\u0012b%\u007fg^\u0006b\ndBB:YhSyE\u0005_\u0010\u007fZQ9rfU}\u00029r:ascCJ*\u0007\u001fy5\f\u0006spc&a.w",
         "7\u00139\tG\u001e9\u001a~\u0001@\u0005t\u001b3@H!\u0017%N\u0003\u0019\u0017\n\u001c{\u000eT(\u00159~=D\u0006-2z\u0014EEb7q\u0016B\u00010\u001ao/l40\u000f&\u0013@H\u001eCa\u000bT4\u0003#|\b\u001e\u0017\bAA\rD\u0013*5n(l>c2e\\J\u0003\u0000E^<E\u001a0'u-\u001d\u0015n\u0012s\b\u0016\u001fj\"e\u0007IU7R30f(9,\"\nz\u001f3\u001e|\u0005F\u0018/0N5C5(\"qPK\u0004h2T5Z54\u0006v\u0014Y0\u0019\u0011Z\u0015\u001d\u0018.\u0003MT[@-\u0015M]y\u001c\u00175N.\u001e\".Ab\ry\u0013?9D\u001d\u007f)\u000b$z*M\u001a\u0000\u0005Z\u000b\u007f\u0005\t\u0010a\u0017\u0019F\u00144~)",
         int.class,
         "\f#\u0011yX$\u0002*Vq_?O+\u001b0^\u000fW\b\rba\".tosz\u001e\u001b+\\[B\u001d\u0005$e$ts\u0003\u0000j'`\u001fY\u0016xuZ&\u001b/wMu\u0000/7p!u\u0000/<\bpU|Pt}A\t/-\u0002PuK\u001c'\u000fS-Az\u001b3Upc\u0004-<}BE#,!\nNu\u001fX5lag",
         boolean.class,
         "mJ$x\u001btmJ3$\u0017{w\u00013:\u0017nppbaF.",
         "6\u0002\u000fn\u001c\u007f(\n\u0015!~c/\u0017",
         "76\n$-]9?M,*Ft>\u0000m7]\r2S,'\nk;R\u001e\u0012\u00054\u0003p=1s\u0018c@03~b!W?(W3\u001b\u00159-\u0001\u0016\u0011s+\r\\kjBzux3 t\b\u0013^\t*~:4`41i.)S\u0003b\u0017q\u001c\u0005l\u001dbx\u001c\u0003\u0003\"q\u0005>@2\u001eQ=1fn1\u0016/|",
         "\u0003\"X?e\u001f\u0003\"Oci\u0010\u0019iO}i\u0005\u001e\u0018\u001e$1@",
         "\u0002bae*;\tmp*W#\u001ajyc",
         "h\u0019\u0015M\u0005\u0019h\u0019\u0002\u0011\t\u0016rR\u0002\u000f\t\u0003u#PU]G",
         "X[\u0000p7QX[\u0017,;^B\u0010\u00172;KEaCfh\u0000",
         "p\u001a\u000f:\u001e~p\u001a\u0018f\u0012qjQ\u0018x\u0012dm M C",
         "(pw\"[\u0014#\u007ffm9\u0017,v",
         "!P6\u0000\u001b\u0016!P!\\\u0017\u0019;\u001b!B\u0017\f<js\u0017EH",
         "]8\u001e1FV]8\tmJYGs\tsJL@\u0002[-\u0012\b",
         "fu\u0016\u000fX\u0016fu\u0001ST\u0019|>\u0001MT\f{OT\u0012\u0001",
         "''s[z!9/i\u0014\u0001\u0001\u0004\u0002",
         "J\u0007n\u00026eA\b\u007fMLaR\to\u0002zeE",
         ";\tEp@\u007f5\u0000\u0002xGdx\u0001O9O@\u001b?2z\u001ev\u0006\u0006\u0007wSI\u0019#\u0002DCg!(\u0006mB$n-\roE`<\u0000\u0013VkU<\u0015ZjG)\u0012Y\u001drSU\u000f9\u0000q\u0019v\u0004[=tCr&/\u0012Qk_o(\u0019%Mb\f_\"EB{<=\tT\u001atb\b\u000fq\u0011~f8\u0019~N",
         "f=64Nvf=!hBy|v!vBl{\u0007p/\u0015.",
         "\u0003a\u001f\u0012&>\rhX\u001a!%@i\u0015[\u001a\b^eT)'=+\\{\u000f\u00046\u0000hu7\u00003#Hu1\u001f476x\n\u000e\u001b*Uw<>3\u0014j\u0007\u0007\u000b3W1kG&$=iGF=6\u0007ltH\u0019\u001b?0zM|\u001f\u000bjG;\u0019\t(sA=$dWNK:w\u0012\fm\u0007\u001a\u007f2\u0004K\u0003\u0013\u0005",
         float.class,
         "4\u0005\u0005\u0016^O*\r\u001fY#_*",
         "Nc\u000fg\u0011MNc\u0018;\u001dBT(\u0018%\u001dWSYMzD",
         "P:\u000f5VfN2\u0015z5rJ\u007f<:\faC",
         "l-~U3>b$9]4%/%t\u001c\u001f\u0012v\r5T\u0011gN%\u0015\u000b6\u0016n,\u0001^\u0014i7\u000f4S#\u0000s\u007f'Lo?c;8n\u0013\u0014O.6\u007f\u0018\u001eC\u007f%R\u0018\u001eY\f7R;\u0002r)\u0004\u007f\u001b\u0006D?9\u0000\u0017\u0018P*;y\u0010f3/8nl\bu\u0018\u001aT=75\u001dgu\u00164Uq\u0015u\u001b",
         void.class,
         "V\u000b*/1HX\u0002m'6S\u0015\u0003 f,CbVMz\u000ebc\u001bQ\u0010.\u0012\u0003^2)\u0002cY\u001aV;:\u0017V\u0018t2\u001c`Y$f\u0011\td\n\u0014k <_}\u0016Ww7Pr60\u0014:rj*g\u0010?JX\u001cu-\bd\\9kw\u0012eHYK\f\u001dkV\u0014H6\u001b\u007fh\u0017<!\u0014Fp9v\u0012\u0010",
         "\u0013*5snc\u001d#r{ixP\"?:Ad;8WxNA\u0013,~,j9\u0016yInQC\bw*Wf@\u0016\u0004ytCC\u001f6).>N\u001bxJ\\PO\u0011}o&Qx\u0010\u001cxHJg\u000b\u001cQStT\u0010\u0019pjwB/!CS\u007ftN\nIo4NF5pXR=;\u0018/fM<M6lip",
         "K\u001aK\u0007'?K\u001a\\[+0QQ\\E+%V \t\u001dx",
         "u<S2^dj-\u000eQR<t?fh\u0000c.G\b`\u0000>m-S+@+\u0011",
         "mV/|It;W.: |0\t5;\\zWVv\"\u001d(gP#8N\u0017l\u0001tx\u0018y9\u0017v' -l\bpy\u0010+9\u0012#F",
         "\bVPv?>BK\u0001pSoNI\u001a{5xoR\u0005{\u0016eWW\u0001mS8WWXlkkPK\n\u0016",
         "{>JcL]4lT\u007f>C+qI\u0006\u0004\u001e\"<\n6\u0002K8o5",
         "3|\u0016K\\8:%\u0010E#,zk[\u0014z\tj\u0003\u0010IE$'vRDz&\n=Ivd8:\u0005mj\\\n\u001d\u001fihL\u0014'wshe\t\u001a?I\u0010r\rn\u001d\u0014pR\u00137;f{Js\u0007>nr\u0012\u000b\n|\u001bM\u001b(3;\u0017WY,l}gMd#\n6\u001aOj\u0015\u000b~IRNu\u001a\bP)C\"2!JDY*g>+L_0n8\u0017\u0011_0/G",
         "\u007f9U?/E&x\r>K\u0010loP\u001c32'\u000f.i/-\u0012\u0018\u0012\u0003\u0016\u0013p\u0011\u0013\u0018\n<1\t\u0014`->*\u001e\b\u0015\"O?;\n\u0013\u00100\u0010\u0001Y\u001a\u0001\u0017\u001b#&\u001d\u0011\t<#\r\u00197\b\u000b.\u0012!&\u0007\u0004#7#\u0010M&\t\b9w2\u001d|*\u001b\u001b\u0018\u000fy0\u0016\u00190\n\u001d\u0010#4\r\u001a<\"X{\u0004<,\u000384O*/h",
         "W\u0004\u0002*KsFF\t1$\u001ckC?\u0003E%@XS\b\u0019wQ{1\u0016\u001b\u0017v\\\n)Av\u0012{\t Uvv{T2m\u0015^e>o[\u0017fv\u00079Y*m\u0005\u0004nj#a\\!(h4vT3\u000e|5pk_\u0018`+o\u0004\f(V \u0013x\t\u000ft\bA\u0002?\td%e|\u001ekd>Ow.R\u0018*K\u0003\u0014jK-WQnbU2@P\u000e-\u001e$C;",
         "<&\u001a\b)\"?7\u0013[\u0011#8+\u001f\u0002}\u0011iiD^)F?-\u000e\u001bv}38\u0001\u000e\u0011",
         "Xq\u001e\u0006\u007f!\u001fl\u0007\u0013\u001ftK9A\u000f`t\u0016G>9pi%d ]CJ vKR^.][42sK^[\u001c=]~5l0]mN!h4\u001cRM\u001fY\u0017\u0003R_\u0004wK\u0018&n\u001b\u007fE\u001baN\u001aZB\rCS#d*&`\\\u0016/\u0005?ea\u0001G\u0010\u0002'A6u%\u0012^,*ZGc%*\u0003(ES#\u007f\u0019{z\u001a/~Zk\u0002\u000fth\u0001\u0015",
         "9('\u001a^2(!u^0;~<V\u001ane;pw_\tc=w\u007f\u0000\u007f\u001f(sZ\u0012b:\u000eRy.n=\nzy<\u0001& az2jgjnY\u001d\u0000d;Tq i5j-!\rw\u001a\u000bSr&L\u0007;JQ\u001c\u0001\u0006\u0019(z%J\u00191sg\bV\u0013\nzPXH\u0010 uA\u0006Qg AWb[\"2/b\tA71i\u001b",
         "\u0010$@UH F%A\u0013!;Wb\"U\u001a'\u0017!\u0012SO=D\u001e\u0018TE~\u0015.\u001e\u0001_-*$\u0019\u000b\u001c|\u001a\"L\u0011OC",
         "C\fJM'+\u001aM\u0012LC~PZ8H*$\u001b+HN']\u001fGHM?@\u001b/\u001cZ<%\u0016<*SxiG+JF\u0013UL\u0011Fj\u007fy\u00034)@\"c?18H2\\&\u0016\u001dS?E\u000e7\u0016\u001a\"aF\u0016\u001dZ\u001bF\u00046\u001b@yg\f\u0011OC.':&Hx*\u007f7H\u001cL'*\u0005\u0010\u001d*\u007f\u007f\u0018N\r\u0012,x\u0004\u001cw",
         "yQ\u001d\u001bZ\u0019/P\u001c]3\u0011$\r\u0003HR\u001c8(\u0012P3@x\u000fB\u001e\u0003F-\u0015\u0011!Z\u0013!\f\u001b\u0019\u0002\u00162[\u007f",
         "z\u000b\b\u0007.No\u0007\u0003\u0007\u0010N{\t\u0004Z||)N_\u0001\u0010\u0012'L\u0001AzIl\f\u0014=",
         "R2(w\nhDo%)kuX+\u0007\"\u001a\u001a\u000fl rT*\t9:!k",
         "g\n??$Jk\u001f0*C\u0010q\u001d4(?\u0016wps~<\u0014\u007f\b<,\"\b\r",
         "!ZFwR!sDH<12&OJ*v\"O\u0017S#\t6wDT?[L!ZFwR!sDH<1",
         "J3s\u0006-\u001b\u00191(\u0015W\u001e\u0019qy\u0011;,M4%Hf{\u001bwr\u0019+\u0014Ocp\u000eW\u001b\u001fi\u007f\u0017:\u0001\u0017<`v",
         "#\u0015*\t]=zMd\u000ec8/W;\u0013\u000f\nx\u001bdMc?)U+J\u00052z\u00140t\r&#R9K\\>)U[",
         "V)\u0018\u0011\fRC%\u0013\u00112RW+\u0014L^`\u0007kK\u00142S\u0004'\r\u001b[MX1\u000f+",
         "[R\u001bH`,BAKD\u0001 \u0014\u0006\\G|)\u0004{Ee\\+HHT{p\u0017\\\u0012dK=+Ha`xl?rJ}y='aedW:7Vo\u0018fP\u007fz{Ycg xv@^l;jE_FHzfH{RO\u0015ZNcpEza\u0015aHN\u000fg{jFk5QNAdp\feox9m\"X\u001bZKk;]S%\tp9WAEF;/T*\u0015H}*SJZ\u0003k)8",
         "\u0000(8!\u001cPS*c2fUSj26\ng\u0007/nn^0\u0000o03ZHF*\"7f",
         "DmN\u0004\u0005~\u0012lOBlr\u0013+,\u0004WyCh\u001c\u0002\u0002c\u0010W\u0016\u0005\b Ag\u0010P\u0012s~",
         "\u0015^\u000f7`|RC\u0016\"\u0000)\u0006\u0016\u0014;Q&l|\u001471vqX\u00165[wmv\u0013\u0014A#G\u0000S\u0019C5EZ\u0015(p<e\\4.y\u0002\u0010CW\u0017D\u001e\u0017U;\u0003y!l\u000b\u0002.8\u0011aF\u0001\u0012:2WT\u0012c|\u000fJB\u00144[qjk\f\tg1\u001a\u0001\u0017=euO@\u00127}\u0014\u0017^)R:wN\u0007Tb<\"TTkh;(\u0017\u0005[nn2D:",
         "g<9]W\u0006>?l\u000b5\u0017}?']I\u0011{R`\u000bJ\u0013s*/YT\u000f\u0001",
         "\u0003\u001f%~\u001a?\u001b\b?pa5V^\u001a|\u0000j\",(M>=?M\u0006#,m\n\u000b\u001er]o\u001a\u000f:o\u0011l=,\u0005Y\u001e A\t\rP\u000f6;=\u001cI\u0000(1H\n^\u0000\f*\u0014\u001fZ\u0013\u000b\u0004\u0012\u0016hX\u0000\n\f>qZ/*8:a,\u000eA\u001b,*\u0013\u0013\u0004\f\u0006b\u001f,E3|x \t'\u0011z\u0013\r7\u001aC8a\u000b.\u001f\u000bG",
         "\fW\u0001ZA]\u0012\u000b\u0017Xq[\u0005\u0015*_\u000bU\u000e\u0006qO\u0016TY\u0016\u0003I\u000fQ\u0011i",
         "JT\u001dxGq\u0018J\u00133$xCC\u0003\u0016MxYHlt@x\u001c_T'GdN%",
         "/*0/\u0016\u0017$46~g\u00022e\b\u0013\u0017\u000b$\u000787[\u0017c6\u0013\u000b-\u0015e\u0006\u0014+?$|\f\u0013\u0005W6uqz\u000e\t\u0003Xyz.,\u0018]3*\u001c\u000b?Y\u0011\u0017\u0004\u0004#%-w3=Xd\u0000(\t\u001c!dp\u0014\n\u0017\u000e~\f6vW,Y\b\u000fv.6Ltt\u001e\u001c$zt#%-\tAq\u000eN\u000e\u000e|..vV\u000boyJ",
         "'KJ}\u0011\fqJK;x\u0000p\ro=4\u0002s\u0018U#\u0004o'JLzG_!\u001fV)xU&\u0015\u0015xHSs\u000fFGBTyL\u0017wD\u0001c\u001f(",
         "i\"\u0010\u0001\u0011\u00142/S\u0014}\u001acnI\u0014\u0011(7\"\u0015NC\u007fdhX\r\u001aDh}W\u0018}",
         "2#\u0015c\u001e$}q\u000b\u007fl<fg,k\u001c \u000fu\u0003d\u000b87-\u0006w\\\\",
         "tRO4%&/\u0019\u000f!Y*$\u0006\u001bQ5+-R\t#32(\u001av",
         "\u0001\bJs\u0007V\u0017UG-fK\u000b\u0011x\"\u0002Y\u000bm\u001cp\u0002\u0019Y]\u001a%\u0018Jf",
         "r\u001f\tt\u0015q/\u0005R$*yx\u001f\u0014\u001d\u0013+'Gl Pca\u001dW,Eltz",
         "\u00199\u0004?w?O8\u0005y\u001e&Nf\u0001{s\\\u00198\u00028!l\u001fm\u0018k\u001ef\u0018g[:.`M}\b\u0005",
         "@=\u0016\u0002\u001cv\u0016<\u0017Dux\u001c{\u000eI.x\u0006\u0007\u0012V\u0011|\u0018wKUD*z",
         "ol;x6)6-cyR||:^E\u001e\u007f?ncY*|\u0019}kxm =GBN/B\u001bqV 0\"\u0010*jM\u0017W1\u007fxb6S\u001cZaT\u0019el}{TkR\u0013Gf&\u0002S\u0016vEa5)9GHn)x\u0002vJ#\f\"\ridq\u000be\bq6}6c4]Z|\u001duhSv\u001fmcmqb/4\"5p\u0006",
         "\u000b/J4l.Z7@3\u000et\b(K*bF_e\u0015s\u000e(TmN1ds\u001f-[M",
         "h19v2\fuq6{\u0003\u0011>,\u0002]R$hL>Qd\u0013*|8Qo\bqR?a}7}f\u0003X]\u0017rz\u0001$Z+Xm\b&ADJp\u000fb:\u0012-\\\bU`\u001a.B\"u8\u0013oj\"]\u007fKL\\\re2\u0011py)@`=TB!G{;w}cGY\u0005PX2_\\\u001f]d2\u001b3\u0005no8{|NxlS`=\u0014rj=u:\rt\u0000",
         "{\t\u000fk;J-\b\u000e-RB%^\u0004+RPq\\P/*E*J\u000bQ",
         "|\u0005\u000fIY9r@\f\b=xy!MM\\bqz]P]5a\b[IX}\u001e"
      };
      g = var4;
      String[] var5 = new String[83];
      var5[6] = "java/lang/Long";
      var5[9] = "java/lang/Byte";
      var5[12] = "java/lang/Integer";
      var5[14] = "java/lang/Boolean";
      var5[32] = "java/lang/Float";
      var5[37] = "java/lang/Void";
      h = var5;
   }

   private record MioType1159(int a, long b) {
      private static final MioType1158.MioType1159 m$$uRBsV5T7AvDMU2vWZwSJHt2YnFzlYHoAtvKSdihkw0f2vzxk4HQ8LgZmPLeLHYY1f0eUx7tUY9TKAOd3m3RN8Cr31OzC9UVZc;
      private static int protectionSeed = -714900;
      private static final Object[] recordAuxiliary_a;
      private static final String[] recordAuxiliary_b;

      MioType1158.MioType1159 m$$PRDngpmNpmAceo71eYLYuSCoX7j3H4dZMFiavulBDDoCCt4cuC1CKYh1XBNhKvo8aYFysiZhD4V3UwjfQtPo8jlrlCTkGd0Mx() {
         return new MioType1158.MioType1159(this.a + 1, System.currentTimeMillis());
      }

      private static void recordAuxiliaryMethod_a() {
         recordAuxiliary_a[0] = "\u0015\u001e \u0005\u000fk\u001e\u00111Jr~\f\u000b3\t";
         recordAuxiliary_a[1] = long.class;
         recordAuxiliary_b[1] = "java/lang/Long";
         recordAuxiliary_a[2] = "E`\u0011CP8KiVKW#\u0006h\u001b\n|\u0014_@ZBraghz\u001dU\u0010GanHwo\u001eB[E@\u0006Z2HZ\f9JvWxp\u0012fcYi{\u0018j2JD{\u0018pAXDX\u0004[dkix\u0000mrV\u0016t\u001eygTos`\u001abWx\u000f\u000e\\UuB^1\u001cP\bcu2|<zcx";
         recordAuxiliary_a[3] = int.class;
         recordAuxiliary_b[3] = "java/lang/Integer";
         recordAuxiliary_a[4] = "mi\u0011\r!\u001dff\u0000B@\u0013mm\u0004\u0018";
         recordAuxiliary_a[5] = "u'\u001dJ~\u0016- Htn[o'\u001f\u0012yzt8\u001f1dBq<\tt<\u0016kg\u0012MxO~-r";
         recordAuxiliary_a[6] = "\t#TO\u0016/\ntJ\u0004gFwbyl\u0006\u007f\\y\u0015gZ-MZwyXMj}LF\u0002,\u000eZOO\u0016,jZ\u0012].OBDx\u0000\u0018MzWAV\u001apq$B\u0001)y}}gG+njuua?olJ\u0019w#qs%JG\u0015z\u000fYO`7R]#yf'\u007fy]X\u0004'dSVh=^$M H\u0004\u001a}Xj(\u0007\\\u007f\fdZC\tfK\u001a";
      }

      static {
         Object[] var14 = new Object[]{
            "\u0015\u001e \u0005\u000fk\u001e\u00111Jr~\f\u000b3\t",
            long.class,
            "E`\u0011CP8KiVKW#\u0006h\u001b\n|\u0014_@ZBraghz\u001dU\u0010GanHwo\u001eB[E@\u0006Z2HZ\f9JvWxp\u0012fcYi{\u0018j2JD{\u0018pAXDX\u0004[dkix\u0000mrV\u0016t\u001eygTos`\u001abWx\u000f\u000e\\UuB^1\u001cP\bcu2|<zcx",
            int.class,
            "mi\u0011\r!\u001dff\u0000B@\u0013mm\u0004\u0018",
            "u'\u001dJ~\u0016- Htn[o'\u001f\u0012yzt8\u001f1dBq<\tt<\u0016kg\u0012MxO~-r",
            "\t#TO\u0016/\ntJ\u0004gFwbyl\u0006\u007f\\y\u0015gZ-MZwyXMj}LF\u0002,\u000eZOO\u0016,jZ\u0012].OBDx\u0000\u0018MzWAV\u001apq$B\u0001)y}}gG+njuua?olJ\u0019w#qs%JG\u0015z\u000fYO`7R]#yf'\u007fy]X\u0004'dSVh=^$M H\u0004\u001a}Xj(\u0007\\\u007f\fdZC\tfK\u001a"
         };
         recordAuxiliary_a = var14;
         String[] var15 = new String[7];
         var15[1] = "java/lang/Long";
         var15[3] = "java/lang/Integer";
         recordAuxiliary_b = var15;
         long[] var16 = new long[]{-1L, 9108114262290431647L};
         long[] var0 = var16;
         protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(
            9108114262290431647L
         );
         m$$uRBsV5T7AvDMU2vWZwSJHt2YnFzlYHoAtvKSdihkw0f2vzxk4HQ8LgZmPLeLHYY1f0eUx7tUY9TKAOd3m3RN8Cr31OzC9UVZc = new MioType1158.MioType1159(0, var0[0]);
      }
   }
}
