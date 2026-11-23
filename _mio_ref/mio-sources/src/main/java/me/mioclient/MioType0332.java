package me.mioclient;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class MioType0332 implements MioContract1416 {
   private final Map m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J;
   private final MioType0557 m$$YpjUvxEMTbZtUdj1uJOqciKfjwv3uJlBow7HS9LXiHg5z5NQRchnxY0FB05RUw1imKvf5g47PcRPlKJdYTCXeAGmM0dIvnsYs;
   private Vec3d m$$UjNDSk0YCa9ZQe13nsUywDkrJNMJgn5jTCuxHpgK246rltRQYGSHv4PnukaCZ10cBVC9nAoMKLd6frQaSsNKQSqSfaj9uP9MS;
   private static int protectionSeed = -1969650111;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0332() {
      HashMap var1 = new HashMap();
      this.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J = Collections.synchronizedMap(var1);
      this.m$$YpjUvxEMTbZtUdj1uJOqciKfjwv3uJlBow7HS9LXiHg5z5NQRchnxY0FB05RUw1imKvf5g47PcRPlKJdYTCXeAGmM0dIvnsYs = new MioType0557();
      MioType0332 var3 = this;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0510 var1) {
      MioType0332 var4 = this;
      if (!var4.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var8 = -368287667;
         long var6 = 25L;
         MioType0557 var5 = this.m$$YpjUvxEMTbZtUdj1uJOqciKfjwv3uJlBow7HS9LXiHg5z5NQRchnxY0FB05RUw1imKvf5g47PcRPlKJdYTCXeAGmM0dIvnsYs;
         if (var5.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var6, var8)) {
            ClientWorld var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            List var10 = var9.getPlayers();
            Iterator var2 = var10.iterator();

            while (true) {
               Iterator var11 = var2;
               if (!var11.hasNext()) {
                  return;
               }

               Iterator var12 = var2;
               AbstractClientPlayerEntity var3 = (AbstractClientPlayerEntity)var12.next();
               Map var10000 = this.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J;
               AbstractClientPlayerEntity var13 = var3;
               int var14 = ((Entity)var13).getId();
               Integer var10001 = var14;
               MioType0700 var17 = new MioType0700(var3);
               Integer var16 = var10001;
               Map var15 = var10000;
               var15.putIfAbsent(var16, var17);
               var10000 = this.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J;
               AbstractClientPlayerEntity var18 = var3;
               int var19 = ((Entity)var18).getId();
               Integer var21 = var19;
               Map var20 = var10000;
               MioType0700 var25 = (MioType0700)var20.get(var21);
               int var23 = -515668329;
               MioType0700 var22 = var25;
               var22.m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(var23);
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1489 var1) {
      synchronized (this.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J) {
         Map var10000 = this.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J;
         MioType1489 var4 = var1;
         int var5 = var4.getId();
         Integer var7 = var5;
         Map var6 = var10000;
         var6.remove(var7);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1042 var1) {
      Map var2 = this.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J;
      var2.clear();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      this.m$$UjNDSk0YCa9ZQe13nsUywDkrJNMJgn5jTCuxHpgK246rltRQYGSHv4PnukaCZ10cBVC9nAoMKLd6frQaSsNKQSqSfaj9uP9MS = new Vec3d(
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastX,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastZ
      );
   }

   public Vec3d m$$TdjTyDIW6UjLc9UhZiGaYCGrBdKzeb886q6eGDMYnFjc6oJowF29u0BZSbi1waTT6kbRzkSI78t1SSUr7eiv2M6cyqFcJHdLd(int var1) {
      if (this.m$$UjNDSk0YCa9ZQe13nsUywDkrJNMJgn5jTCuxHpgK246rltRQYGSHv4PnukaCZ10cBVC9nAoMKLd6frQaSsNKQSqSfaj9uP9MS == null) {
         return Vec3d.ZERO;
      }

      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var3).getEntityPos();
      Vec3d var5 = this.m$$UjNDSk0YCa9ZQe13nsUywDkrJNMJgn5jTCuxHpgK246rltRQYGSHv4PnukaCZ10cBVC9nAoMKLd6frQaSsNKQSqSfaj9uP9MS;
      Vec3d var4 = var10000;
      Vec3d var2 = var4.subtract(var5);
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var6).isSprinting()) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((LivingEntity)var7).isGliding()) {
            long var8 = 4606281698659794944L;
            long var10 = 4607182418800017408L;
            long var12 = 4606281698659794944L;
            double var19 = 0.9F;
            double var17 = 1.0;
            double var15 = 0.9F;
            Vec3d var14 = var2;
            var2 = var14.multiply(var15, var17, var19);
         }
      }

      return var2;
   }

   public Vec3d m$$g8e7UsiZm1fC2rXcpcZkZIOVjgm9vU0a1CQhGxBjTfmSJvzxJvpPvfqbN2O6d19fuXcvHg9K83BYc1ASjDi38zNLg7QLcmxu8(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var2).getEyePos();
      int var4 = (
            (((2065566373 ^ protectionSeed + var1) >>> 7 | (2065566373 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((2065566373 ^ protectionSeed + var1) >>> 7 | (2065566373 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      MioType0332 var3 = this;
      Vec3d var6 = var3.m$$TdjTyDIW6UjLc9UhZiGaYCGrBdKzeb886q6eGDMYnFjc6oJowF29u0BZSbi1waTT6kbRzkSI78t1SSUr7eiv2M6cyqFcJHdLd(var4);
      Vec3d var5 = var10000;
      return var5.add(var6);
   }

   public synchronized Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PlayerEntity var1, int var2) {
      Map var10000 = this.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J;
      PlayerEntity var4 = var1;
      int var5 = ((Entity)var4).getId();
      Integer var7 = var5;
      Map var6 = var10000;
      if (!var6.containsKey(var7)) {
         PlayerEntity var8 = var1;
         return ((Entity)var8).getBoundingBox();
      } else {
         var10000 = this.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J;
         PlayerEntity var9 = var1;
         int var10 = ((Entity)var9).getId();
         Integer var12 = var10;
         Map var11 = var10000;
         MioType0700 var23 = (MioType0700)var11.get(var12);
         int var14 = 1143755567;
         MioType0700 var13 = var23;
         List var3 = var13.m$$JIiBvp9yW3zcIwmsnGmylVmfRlnnZelLV0f1fiL2t1WuXnezXEfgaUV8qijjO8DKOYDdpI17vZmNm4oh8IzOzD7C6FjWntPcC(var14);
         List var15 = var3;
         if (var15.isEmpty()) {
            PlayerEntity var16 = var1;
            return ((Entity)var16).getBoundingBox();
         } else {
            List var17 = var3;
            int var19 = var17.size() - 1;
            int var18 = var2;
            int var21 = Math.min(var18, var19);
            List var20 = var3;
            return (Box)var20.get(var21);
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -600741534004479310L,
         -1330221607696769879L,
         7936789898742887580L,
         6565980992745898001L,
         2501081672900267395L,
         1753706889314441894L,
         -7442900112053803508L,
         -4612334515183485926L,
         8874719555647555070L,
         -3705587514293371862L,
         1390057368201939597L,
         774634203960480237L,
         2920198674505255342L,
         8605425873038612983L,
         -7331490358206017986L,
         5199474314214229069L,
         1405731699253135756L,
         -4036025844133681928L,
         21896059377421101L,
         -7715040974576380989L,
         -5130957128941888981L,
         5657443504106504329L,
         -957323319823277457L,
         6143325604025891977L
      };
      c = var0;
      Integer[] var1 = new Integer[24];
      d = var1;
      long[] var2 = new long[]{5074273218446964424L, 4211377836413721848L, 780443978713288873L, 7481686992081540312L, 8909677062690236275L};
      e = var2;
      Long[] var3 = new Long[5];
      f = var3;
      Object[] var4 = new Object[]{
         "\u0000-\u001e\"\u0019#\u001e%\u0004mz7\u001a",
         void.class,
         "gV%\u001c~gi_b\u0014y|$^/U.rD\u0006=!_yAAz\u001a_;hc:<O}KRE4\"C|IC\u0005Vo8c\\\t!0?II\u0002U\u007fNPQ\u000bXFdDQ$CcxxjFtX\u007fGl>X{k{AHr\\8{A\u0014FRY\u0001y\u0004 >Cw?(TQYdR\u0000P",
         " XRI2^+WC\u0006SP \\G\\",
         "\u0002LkR:\u0005\u001cDq\u001dW\u001f\u0004AxP`\u0019\u0007Cn",
         "Kg\u007fAOhEn8IHs\bou\bcDQG4@m1io\u0014\u001fJ@If\u0000Jh?\u0010E5G_VT5&X\u0013iDq9zoBhd7kdHd5$FdH~F6FGTUc\u0005kgPcu8\u0014kNw`:ml0\u0014e9z\u0010^RR\u001b@Aa\u0012Wfajbr;\u0014ag",
         long.class,
         int.class,
         "JFL\u0017saAI]X\u0014cTB]\u0013/",
         "W\u001dVpu\u001cI\u0015L?\u0012\u001dX\u000eAe4\u001b",
         "x(,\u0000\u001cfx(;\\\u0010ibc;B\u0010|e\u0012o\u001aC",
         "[W{LW\u0016U^<DP\r\u0018_q\u0005Q=\u0000|gWn\u0010y\u0000\u0005Fu,L_6nM/RP\u000f\u0011{ATt\u0000\u0012o-\u000eb\u0012@U\u0014L[\u001dxz2xC\u001a\u0014z2xHbEZN\u0007\u0000\u0017t\u0006\u001dzv:@D.p{9\u0018NHLG?El6zH\u0017wJ\u0011{U`{z-\u000fA\u0006Th",
         boolean.class,
         "\u001f\\Vouy\u001f\\A3yv\u0005\u0017A-yc\u0002f\u0014r ",
         "6S]6J\t([Gy(\u0015/F",
         "\u0002\u0015U+M\u007f\f\u001c\u0012#JdA\u001d_bnH\"7)\u0002p]\u000e9\u001f\u0011\u0010g\u0019$\u000e\u001c~c[!\u001e\u0011\u001cA;\u001711oe\r\u0000\fw|f\f\u0003\f\u001f\u0016S\u0007B=\u0000RQ\t\b<\u0007Wv.\u0007MpfR69\u000f4\u0017(\u001b:\"/EY$%.\u0002f_+):(qz%\u0014\f\u0013\u0012S+BI6j",
         "\u000b\n\u000fnsT\u0005\u0003HftOH\u0002\u0005'Ui \u0001Mf.b5 HJrt\u00165QEpo\u001e'\u00131_o\u0014\u000ekdp\n,\u001exAoWV\u0000dKY~\r\u001fwQBQ\u0004\u0004t2hO*ZeLts^#VY-C\u001f\rHEUh*=NJY\u000f_+`G~O4VOioW7=Mgx",
         "Z\u00175\u0011\"8Z\u0017\"M.7@\\\"S.\"G-p\tzf",
         "~\u001b{\rW!~\u001blQ[.dPlO[;c!=\u0010\u0002",
         "SI\\U\u001b\u0010XFM\u001ax\u001dM@",
         "\u007fW\u0015\u0001\u0004C\u007fW\u0002]\bLe\u001c\u0002C\bYbmS\u001bZ",
         "\u0000h\u00025\u0002p\u0000h\u0015i\u000e\u007f\u001a#\u0015w\u000ej\u001dRA/Y",
         "#|Op?L-u\bx8W`tE9\u0015\u0013\btYv\u0012f|l,x>v*w,Q1h:C\u0014p\fe~`\u000b)\u0019\u001a=+\u0006.!dvP6*\u0006p?(\u000bd8\u0017\tv6,5{*]\txoe|q,t\u0011j a\u0018~c\u001b8VRY\u001fk\u0005n\rI f\u0002H\bqbu\u001dR2_8",
         double.class,
         "U\n4Rsf^\u0005%\u001d\u0019eJ\t.V",
         "_qe\u001fO6Qx\"\u0017H-\u001cyoVW6SQ8\bG\u001axM\u0003\u0010J7g\"\f!\u001f\u001d\u0001V\u0001Jcms,\u001d\u0004IhDP<\u001cNoBpy<Uk|Z\u0004\u0011\u0016\u000eBQ\u001d\u001aw\u0012hs\u0005\u000br*\u0006D*\u0005o\u001b\u000b_$\nW>\u0006U\u001b\u0013Im\u0007W~4d2z_\u0003\u0003k\u001eT'\u001fCi",
         "\u0007\u0015\u001c8r\u0007^Y\u001e:CDPM\u001f(\u0004T9\u0014\u000e:>\u0004GV\u001e |:\u0007\u0015\u001c8r\u0007^Y\u001e:C",
         "EoYR?\u001d\u0011,RW\u000e\u001cElWNb.\u0017+\u000e\u0019?yE{O\u0017qEAi\\\u0011\u000e",
         "}\u0001PcJ\u0019\u007f\u001dXo!\u0016.\u0011K\u0002\u001b\n&\u0000L;\u001e\u0019$\u001b7",
         "5\u001d#ePV-K/+?D=P.\u001a\u0002S#_}d@C9\u001dC",
         "S\u0017\\tl\u0002\u0001]\ty\r`+TiJlY\u0000O\u0005A0\u000b\u0011lg_2k6K\\`h\nRl_i|\n6l\u0002{Di\u001erh&rk&aQppV-\u0012R'C_!KwaAH6CeGUI0|\tQIW/\u0013Za\u007f\\So_F]t\u0001\u0015i@MY%kH\"MB\u000f`x\u001b1P^K[jb]^\u00168&aM\u0012\u0012FdqWP,",
         "F=\u001dq\u0002q\u0007-[xz*S`Z\u007f\u0005*\u000e\u001e%I\u00157==;-&\u00148/P\";pE\u0002/B\u0016\u0015F\u0002\u0007M8 -5+-\b\u001091/l7\u0013\u0007\u0000\fs7\u0001\u001c.PhC0\u0003&^k\u0004\u0010\u0002\u0003Y}&\r;=1V\u0005\u0002\u000ev\u001eO\u0000?\u0019\u001e\u000brB\u001f.,>b;r2\u0003\\\u0013@5\u001a-\u001a*E&\u00186a*E6\u0004<\u000bx\u0005,FL",
         "p\u0019>o\u001cF$Z5j-Gp\u001a0sAu&]m+\u0014\"p\r(*R\u001et\u001f;,-",
         "\u0018\fV. ULO]+\u0011T\u0018\u000fX2}fHM\u0002i\u0011\u0001\u0007MTm}L\t\u001a[U",
         ")Ko\fON$\u0018iQvYoZ\u0014\u0004\u0013d8\u0014<=\u0011\u007f\u00064)0\r\\\u001a9*<\n~\u001c3\u000e\u000b(F(\u001ah\u0019/x\u0019G\u0013\u0006I_\u001f22&LQ\u00008n#$G\t$\bX\f\u0003rH4_7];&& Kn\u0012.\u001d\u001fN\rz\u0017\u0004\u0006\u0011L{3\u000e?\u000e_\u001d?\u0013X\nc8J\u001baKP<\u000bh\u001f\t@&IVXIE8\u0006<\n\t_zv",
         "M5\u0017;K`T'M!$gK#\u00168HU\u001boLn$n\u001f-\u0014bD~@/\t_",
         "X<#1+2De6[+e]z4:&yxk,[zx^g&b\u007fk\\|]k2<W>1&<kX\u0006",
         " `\u0015\f\u001ap86\u0019Bux52\u000f\u001a\t~3_K\u0013\u0012x\"6I\u000f\u001atI",
         "\u0002\u001b\u001c!\u0003*\b\u001a\u0001nq>\u000f\u0018z-\u001d$\u0013@\u0004o\r>Q~G|\u000e&P\u0000\u0005l\u0014dnC\u0016o\fe\u0010\u0001\u0006uN[",
         "\u0011ga>*\u000f\u001e\u007f*<[[\u001ce\u0019o[\t\u001df%=%K\r|g\u0003",
         "\u0015EN\"%h\u0011W]$Z1\u0015RV{6\u0003A\u001e\u0006$gT\u0017\u0013\fba/BLZqZ;E\u0014H'!n\u001aB[\u001c5iBP\rg`6\u0014C6q1,FQ\nu#?@.",
         "c_X;Gf\u007f\u0006MQC;|e\u001c+I7{\\\u00198K,\u0000_\\4M-9ZO6VV",
         "o/`\u0015\u000f\u0017k=s\u0013pNo8xL\u001c|;|!\u001apFi<&TLB{/ +\u001d@zzg\u0017\u0019Ri|\u0018",
         "`0p\u001d[\u000b|iewHF\u007fK`>Z@nlrw\nAfkuN\u000fRdp\u000eMJ^bq7HY\\y\n4\rUZx31\u001eWA\u0003",
         "g{p\n\u001f&6\u007f*Pt,5> U\u0018\u001ee|z\u0002tt4==\f\n6$'\u007f2",
         "&VxfC{+\u0005~;zl`G\u0003J\u001bC2\u0013pz%2>\u0000\u0000t\u001fr*$$z\u001eW)\u0005\u001bo\u001co\u001e\u0006%O$1\"R/j>30R\u001ev*o!\u0019\u0011F\u0014f%6\u001f;\u0003h.\t\u0006;6J\u000b:\rg\u0002HuT?Y\u001fO)W&kJH>,3GEBr%#T\u001cu\u0014\u0000\n\u000bGe3\u0016\u007fu\u0005u)TAbEi3\u0004(z\u0013e}k",
         "D#\r \u001d\u001e\ffP/-AX0.\u001b]HNR\u001e?\u0011T\tc5\u0003gV\u000fS2#ug\u0016Y5\r\u001du\u001f$\\\u0006C@2,\\&f[7f\f\u0014A|3D1\fN`OxQ;w\u001b\u000eU\u000e\u0001Vb\u000e%2\u0002]M\u0014Y\u0010~\u001do3])~du&!R\u0016Vg\u0010!\u0005-gJ+$(F\u001dVJpT*PX\u001d\u007fl",
         "5\u0015c.UI,\u000794:N3\u0003b-V|cA8z:\u00162\u0000\u007ftDT\"\u001a=J",
         "+\u001e\u000b\u0003#43H\u0007ML<9l\u000e\u00040,B\u0011\u0019B e.\\\u0017\u0015/]",
         ".4UyOPd=Q~>\rr/\fcR?&cP9\u0000hvl\f{Q\u0001n:\u00005>",
         "3\u0010\u0015i#\u001a#J\b+E\u0002v^ u\u000e\u0005\u001f/3J%:9/\u0010k> d.IQ&\u0002;(\tv\u0002\u0015c, Yu)\u001a\f$q&\r\u001b\"\"wz\u000e\u00176\u0015^\nZ\u0017HBy#.>\u0003\u001fn )\u00155A%.9>\u0015\b,y73\t=-\u0014&\u0016-+R\u001a\u0017\u0005O Q\u007f \u0007\u0013I\u0015y\u0005k\u0015\u001ad*\bkHy()\u0018'L\u0007j9\u0002erIg{\u000bb\u001e\u0004i,\u0004Z",
         "noC\u00119\u0016lsK\u001dR\u001f9tb\u001d\"\u0003P?VN>G<rX\u00191\u007f",
         "C;\u000b(6![m\u0007fY'Gxkj57W:\u0015(%-\u0015\u0004Q-<)Q=T>>2*",
         "d;#\u0018jfv,`SU>&~GE7\u0007{\u001eZvk\u0006h\u0016p\u0018\b;X3T@\u0004\u0010E(QE\u0016)g8+\u0019k\"4?Te\u0010\nl\u001cyBk<H5dgojwjQ{\u000e1kkd@\t\u000741qs'8Q\u0013$\u0019)bQ\tFSj6k,!lk0{+UB\u0017\u001bf\u0016w)h7u/%W*'om\u001bD>#4-'@,02R",
         "\u001bk\f\u00018EOvAYH\\\u0013r\u0012t)D\u000fH\u001ar/E\u001ep\u0010>tZEs\u001eO'WE.}Qu\u0002\n/\u0006\u0004*T\u0019\u0014",
         "'7+f\u0003\u001e;n>\f\u0012C!j+ah\u0014>h4wQ\u0011-j/\fRT!l.5WG#wU",
         "JR\u0012\u0018n{\u001e\u0011\u0019\u001d_zJQ\u001c\u00043H\u0019\u0014FS_/U\u0013\u0010[3b[D\u001fc",
         "i\u0001f\u001cIQm\u0013u\u001a6\bi\u0016~EZ:=R$\u001a6\u0000o\u0012 ]\n\u0004}\u0001&\"[\u0006|Ta\u001e_\u0014oR\u001e",
         "rB#\u001e\u00042n\u001b6t\u0004f|\u0011'tV=h\u0003-\u001e\u0004}rA]",
         "eAG\u001c@\u0019&\u0012\\\u0006*\u0010/\u001dO\u001fP\f8\u001aV\u0012F.7\u0003$\u001c\u0010\u00154\u0010\u0014\u0000I\u0000^\u0018\u001e\u0001@\u0000n\u0004G\u0014*"
      };
      g = var4;
      String[] var5 = new String[60];
      var5[1] = "java/lang/Void";
      var5[6] = "java/lang/Long";
      var5[7] = "java/lang/Integer";
      var5[12] = "java/lang/Boolean";
      var5[23] = "java/lang/Double";
      h = var5;
   }
}
