package me.mioclient;

import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1926;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.EntityHitResult;

public class MioType1361 extends Module {
   private MioType0042 m$$4Zh3d48TVFGKbfYvTZgkWaGifyZCc9dSfw35prhcBsi7Qco1DnKvCTgzFABlC5QgB5jkuVvsrTZ14oFHuZX3SoWwU0uYbkJyQ;
   private MioType0042 m$$btnJ9iNAwMVYHmgLGkCT5rHt3t181S4SFJZjtdeW0ncrCG95bj4AbfRhldPiOfDfV7SNhEWpITXn1L52u65wAOdAazcmTBIpD;
   private MioType0042 m$$nj4p8LZ4T9U4XDaxtXsaurdqUm9YVbRlJRRaIX5DkjarTmYV6SuHjNC5VjWp11FymeoqZ2dWgx4ZQxxTdULIt4eUX6T5K5qGc;
   private MioType0042 m$$B76Vs2tC2x7mSDw302jThZKefQPBrhOLSfWawEME7oP66aYasoUgcZjHC7xzYprD86daoCAIJYdjgF82eu8aurjVVMCeRkATL;
   private MioType0042 m$$UZa0vCASlO5PDYTq0zWjeAffUzxUPo0ZW0oFYoDOzjGt7g855cGQAQ1WZkqa6S8ckCYHiMieVyBTl0f1UwjjiRkUnYr8aekcB;
   private MioType0042 m$$qKYxx37USvrVb5L06Ewtw4IYcP22UYLfjOHozc9YdEDnFgmpSvwAHfLXIB4AEkmUszOzezHaGUX5tnY47AUKkZ6gUcjG5KLuY;
   private MioType0042 m$$peLupXp03JmTIFpG0Kx0KLaj785jZYMpzDk2TZ97cRz589MqF4d0rZpmXBngKLYUTs7orPKW63vMrmBpTFGSP5NMMrXQVz2Cr;
   private MioType0042 m$$1GA4ZIidf4JkZBtFimVVCGz573SuKQdVZ6zXNeg5Ug6y4PuawiRTjq0QJa8k85XRbxOOBv0GHFJPUoHVay3hkWHrdTz4qQ8u7;
   private MioType0042 m$$wP3qbnND1pC28dG9HaDsu1vZNY3xIfgq0uKcn5oCqseDT1Q7RhcGHEiVKCcJ3RAeDBQV1C0eAu6dwdLOC0DEYt5EoTnjPmWXd;
   private MioType0042 m$$zzThZBsgPu2teHnUDED1yseDg6QTMQmBxaVYTP9E3pEGfVIJxkufQmkLEKroHbk9sDqXOnyRgfdxUe51NRHYACZTEAN6JufAN;
   private final MioType0557 m$$sL2poAShQ1H6r2Qyn8UdgQzSRl9NMZg7o0OvVL9lRMOvMa9BWunqfLjFMT09vWQh11IaGDcyh1TqdyDlqEmAe7OZh90uiUabY;
   private static int protectionSeed = 880942;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public MioType1361() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      MioType1361 var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$sL2poAShQ1H6r2Qyn8UdgQzSRl9NMZg7o0OvVL9lRMOvMa9BWunqfLjFMT09vWQh11IaGDcyh1TqdyDlqEmAe7OZh90uiUabY = new MioType0557();
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      MioType0515 var4 = var1;
      if (var4.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         MioType1361 var5 = this;
         if (!var5.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var7 = ((LivingEntity)var6).getMainHandStack();
            if (!(var7.getItem() instanceof AxeItem)) {
               ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ItemStack var10000 = ((LivingEntity)var8).getMainHandStack();
               ComponentType var10 = DataComponentTypes.WEAPON;
               ItemStack var9 = var10000;
               if (!((ComponentHolder)var9).contains(var10)) {
                  MioType0042 var11 = this.m$$btnJ9iNAwMVYHmgLGkCT5rHt3t181S4SFJZjtdeW0ncrCG95bj4AbfRhldPiOfDfV7SNhEWpITXn1L52u65wAOdAazcmTBIpD;
                  Boolean var12 = (Boolean)var11.getValue();
                  if (var12) {
                     return;
                  }
               }
            }

            if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget instanceof EntityHitResult var13
               )
             {
               Entity var2;
               boolean var55;
               label81: {
                  var2 = var13.getEntity();
                  if (var2 instanceof PlayerEntity) {
                     MioType0973 var54 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                     Entity var14 = var2;
                     Text var15 = var14.getName();
                     String var10001 = var15.getString();
                     int var18 = (
                           (-1870608318 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-1870608318 ^ protectionSeed) - (protectionSeed & 65535) >>> 25
                        )
                        ^ protectionSeed << 8;
                     String var17 = var10001;
                     MioType0973 var16 = var54;
                     if (!var16.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var17, var18)) {
                        MioType0042 var19 = this.m$$qKYxx37USvrVb5L06Ewtw4IYcP22UYLfjOHozc9YdEDnFgmpSvwAHfLXIB4AEkmUszOzezHaGUX5tnY47AUKkZ6gUcjG5KLuY;
                        Boolean var20 = (Boolean)var19.getValue();
                        if (var20) {
                           var55 = true;
                           break label81;
                        }
                     }
                  }

                  var55 = false;
               }

               boolean var3 = var55;
               if (var3) {
                  MioType0042 var21 = this.m$$peLupXp03JmTIFpG0Kx0KLaj785jZYMpzDk2TZ97cRz589MqF4d0rZpmXBngKLYUTs7orPKW63vMrmBpTFGSP5NMMrXQVz2Cr;
                  Boolean var22 = (Boolean)var21.getValue();
                  if (var22) {
                     PlayerEntity var56 = (PlayerEntity)var2;
                     int var24 = ((int)(c(23155, 1038872096909468350L) - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                        | (int)(c(32519, 507371756635228110L) - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535;
                     PlayerEntity var23 = var56;
                     if (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                        (LivingEntity)var23, var24
                     )) {
                        var3 = false;
                     }
                  }
               }

               Entity var25 = var2;
               if (var25.isAlive()) {
                  label73:
                  if (!var3) {
                     if (var2 instanceof PassiveEntity) {
                        MioType0042 var26 = this.m$$1GA4ZIidf4JkZBtFimVVCGz573SuKQdVZ6zXNeg5Ug6y4PuawiRTjq0QJa8k85XRbxOOBv0GHFJPUoHVay3hkWHrdTz4qQ8u7;
                        Boolean var27 = (Boolean)var26.getValue();
                        if (var27) {
                           break label73;
                        }
                     }

                     if (var2 instanceof Monster) {
                        MioType0042 var28 = this.m$$wP3qbnND1pC28dG9HaDsu1vZNY3xIfgq0uKcn5oCqseDT1Q7RhcGHEiVKCcJ3RAeDBQV1C0eAu6dwdLOC0DEYt5EoTnjPmWXd;
                        Boolean var29 = (Boolean)var28.getValue();
                        if (var29) {
                           break label73;
                        }
                     }

                     if (!(var2 instanceof EndCrystalEntity)) {
                        return;
                     }

                     MioType0042 var30 = this.m$$zzThZBsgPu2teHnUDED1yseDg6QTMQmBxaVYTP9E3pEGfVIJxkufQmkLEKroHbk9sDqXOnyRgfdxUe51NRHYACZTEAN6JufAN;
                     Boolean var31 = (Boolean)var30.getValue();
                     if (!var31) {
                        return;
                     }
                  }

                  ClientPlayerEntity var57 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  int var32 = (~((55937 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (26461 ^ protectionSeed >>> 16 & 65535) & 65535;
                  float var34 = Float.intBitsToFloat(var32);
                  ClientPlayerEntity var33 = var57;
                  float var58 = ((PlayerEntity)var33).getAttackCooldownProgress(var34);
                  int var35 = ((1738033410 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (1738033410 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                     ^ protectionSeed << 8;
                  if (var58 >= Float.intBitsToFloat(var35)) {
                     MioType0557 var59 = this.m$$sL2poAShQ1H6r2Qyn8UdgQzSRl9NMZg7o0OvVL9lRMOvMa9BWunqfLjFMT09vWQh11IaGDcyh1TqdyDlqEmAe7OZh90uiUabY;
                     MioType0042 var36 = this.m$$nj4p8LZ4T9U4XDaxtXsaurdqUm9YVbRlJRRaIX5DkjarTmYV6SuHjNC5VjWp11FymeoqZ2dWgx4ZQxxTdULIt4eUX6T5K5qGc;
                     Double var37 = (Double)var36.getValue();
                     double var62 = var37 * Math.random();
                     TimeUnit var41 = TimeUnit.SECONDS;
                     double var39 = var62;
                     MioType0557 var38 = var59;
                     if (var38.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var39, var41)) {
                        Entity var43 = var2;
                        ClientPlayerEntity var42 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        float var60 = ((Entity)var42).distanceTo(var43);
                        MioType0042 var44 = this.m$$4Zh3d48TVFGKbfYvTZgkWaGifyZCc9dSfw35prhcBsi7Qco1DnKvCTgzFABlC5QgB5jkuVvsrTZ14oFHuZX3SoWwU0uYbkJyQ;
                        Float var45 = (Float)var44.getValue();
                        if (var60 <= var45) {
                           MioType0042 var46 = this.m$$B76Vs2tC2x7mSDw302jThZKefQPBrhOLSfWawEME7oP66aYasoUgcZjHC7xzYprD86daoCAIJYdjgF82eu8aurjVVMCeRkATL;
                           Integer var47 = (Integer)var46.getValue();
                           int var63 = var47;
                           int var49 = (
                                 (-2130009306 ^ protectionSeed) - (protectionSeed & 65535) << 7
                                    | (-2130009306 ^ protectionSeed) - (protectionSeed & 65535) >>> 25
                              )
                              ^ protectionSeed << 8;
                           int var48 = var63;
                           boolean var51 = MioType1663.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(
                              var48, var49
                           );
                           MioType1361 var50 = this;
                           var50.m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI(var51);
                           MioType0557 var61 = this.m$$sL2poAShQ1H6r2Qyn8UdgQzSRl9NMZg7o0OvVL9lRMOvMa9BWunqfLjFMT09vWQh11IaGDcyh1TqdyDlqEmAe7OZh90uiUabY;
                           int var53 = ((int)(c(15560, 4247393401196135424L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                              | (int)(c(16769, 4501483523955013962L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
                           MioType0557 var52 = var61;
                           var52.reset(var53);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI(boolean var1) {
      if (var1) {
         Hand var3 = Hand.MAIN_HAND;
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var2.swingHand(var3);
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((PlayerEntity)var4).resetTicksSinceLastAttack();
      } else {
         ((MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh).attack();
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 30921) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   private static void f() {
      m[0] = ")C=\tl\u0012'Jz\u0001k\tjK7@@>3cv\bNK\u000bKVWi:+BB\u0002KEraw\u000f|,6\u0011d\u00100\u0013&U{2L8\n@u#G2\u0006\u0011f\u000eG2\u001cbt\u000ed.7GG#D*\u0001Qz\\H4\u0015Dx%OJvA{23$0vY\bb\u001bps$)I\u0018\u0010\u001fV)D";
      m[1] = long.class;
      n[1] = "java/lang/Long";
      m[2] = int.class;
      n[2] = "java/lang/Integer";
      m[3] = "\u001dE@\\\t\u000f\u0016JQ\u0013n\r\u0003AQXU";
      m[4] = " kj\u0007\u0001~.b-\u000f\u0006ecc`N+]\u0019H5^PF/D,\u001f[r\u0005^\u0006:0W<H=X\u001aGz~#!\" +[<=&}4?)\u0006<D\u001cM\u0003&\u0004H\u0017vp\t\u001b!+w=<\fZ\u001bX0\u0019[V4{\u0002 !f;j/:?b\u0003D \u000e\u001bX\u0001o0Y0}([<ZY";
      m[5] = "\"d>\u0000\u001eu\"d)\\\u0012z8/)B\u0012o?^{\u001dC%";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = "c*\b|sZc*\u001f \u007fUya\u001f>\u007f@~\u0010M`'\u0004";
      m[8] = "\u001es@K|r\u001esW\u0017p}\u00048W\tph\u0003I\u0003Q'";
      m[9] = float.class;
      n[9] = "java/lang/Float";
      m[10] = "d\n/\u007fueo\u0005>0\u0019fa\u0007<\u007f5";
      m[11] = ".;\\>\u000bW.;Kb\u0007X4pK|\u0007M3\u0001\u001a%P\u000f";
      m[12] = "\u0000OBto\u0010\u000b@S;\u0012\b\u0018GZr";
      m[13] = "\u001f_7Gx>\u001f_ \u001bt1\u0005\u0014 \u0005t$\u0002er^,n";
      m[14] = "Z\np)\u0018VQ\u0005afpV_\nr";
      m[15] = "tOZ#\\HzF\u001d+[S7GPjB\u0016Qo\u001a!c@\u007fs \f\u0004NaC.-~ww}M\t]\u0015^C=\u0006\rFIb?vYq^I=9YKcG\"\u0007zJk\u0012\u0005|V\u001eKR\u0018\u0014StaK\u0017\u0000\u0006O.\u0013%,eO^{\u0015\u0018OQPr\f\u0007WwR`\u00184veobF6R";
      m[16] = "\u0006Cm6\u001eJ\u0006Czj\u0012E\u001c\bzt\u0012P\u001by*!E\u0015";
      m[17] = "xZ>\u00072ZvSy\u000f5A;R4N\u0013OEwy\u001e/tdTW\"\"]BTx\u00027Y&Y#)\u0019\u0001GoXZ\u001f|'Sy\u00033}RmQ\u0002bR~\u000e$\u0007\u000eQ}Oq\fn`oe!,+Bxx|$\u001d\u0005mQr#\u0011\\cq]\\>Er\bh8*ggVzR\b\u007fBzq\u0013\t";
      m[18] = "\u0013!{.^8\u001d(<&Y#P)qgb0\u0017v\u0005\u0015P\u0001)!\u0018t~o;q-2f>Js=6B#\u0006p\u001a\u0015}\u0015\t<f0u\u001c\u0018*\u001c\u0004d\u0005\u00174\u0016qr\u0012\u0017\u0010\r-g\u0016\u0004\u0017#+n$O\u001c-5F=M3\r\u0001B-;\u0012f\"Tf\u0004\u000f#5~.\b0b\n\u000447\u0015\u0000(\u0002";
      m[19] = "7U%O\rL9\\bG\nWt]/\u0006\u000bgl~9T4J\u0015\u0002[E/v ]hm\u0017u>RQ\u0012!\u001b8v^\u00115wb`LC\u000fN YC{ h\u0014AD\u0017 h\u0014J<F\u0000\u0014k\u0002Iw\\G\u0016tdC\u001et\u001cyg\u001b\u0014\u0012 EaF6l\u0016JIt\u0010K\u0017W>x wcCXW2";
      m[20] = "\u001a(5k$k\u0014!rc#pY ?\"\u00142.tXA{2\u0015\u0019*D{7\u0011 Qc i?\u001ekj\u0007N<,tnt\\\u001b*z2\u0007IG<QI/h\u0007?pP\u001fO\u001a\u0017kr\"U>\u0019oN/e\u0001\u0007JT7g\u0006:^U$T\u0014\u0019ST\u001b4\u001dyXSx7\u0002\u000e(|5FBy^|\f";
      m[21] = "kb`Mb\u001f`mq\u0002\u0001\u0012uk";
      m[22] = double.class;
      n[22] = "java/lang/Double";
      m[23] = "R`Bu![YoS:KXMcXq";
      m[24] = "-GQKA-#N\u0016CF6nO[\u0002E\u00078PJek\u00115tFa_\n\u0019a\u000eVD\u0015#a+\u0017y\u0016\bILI]z8E7Lp(8a\u0016hZ\u0017\u0005x\u0013ba3\u0019PF\u0012b/sU\u0007hx\u0012\u0011w\u0015\u007fy$\f\u0013\u0018\u0010x0\u0019q>LI\u0006\u000bM3d\u0019\u0001\"sHQ\u001f$\u0002`\u001bLd";
      m[25] = void.class;
      n[25] = "java/lang/Void";
      m[26] = "f<fqQsh5!yVh%4l8rDF\u001e\u001aXlQj\u0010,K\fk}\r=Fbo?\b-K\u0000M_>\u0002ksii)?-`jh*?E\n_ck\u000eZN]m!\u000f]KzJ.~*z^R\u0010<n\u000b$\u007f\u0013\u0011uYU@\f\u001dXzSO\u0000\trmvA=?I\u000e_Okzlv";
      m[27] = "n\u0001H\u007f0#p\tR0}9j\u0003Kll3j\u0014\u0010Jw;a5Pwj";
      m[28] = "1=\u001d`#q1=\n</~+v\n\"/k,\u0007P}})";
      m[29] = "tUW33mz\\\u0010;4v7]]zjUWj\r\u0004ic\\Z@)i;+\u0002\u00115\u0016xs@-\u0010\fm*u1\u0019\u0012rkW\n\u0010)k`}5=3OC@\u0012+\u0000l!XI-nj]\\K\u000f;Wmd?j\u001biVS\u001d.\u001c0Cc!\u001b\u0002RPh@\u0018\u0013IV\bO9+zt_\u001e\u0017>";
      m[30] = "\u000fC<H#-\u0004L-\u0007B#\u000fG)]";
      m[31] = "%\r[UL-%\rL\t@\"?FL\u0017@787\u001eL\u0018v";
      m[32] = "~8/\tyP~88Uu_ds8KuJc\u0002j\u0015\"\u0001";
      m[33] = "gVTBV@9\u0003E^0L;\u0011aNTP0m\u0005\u001fVG:\t@\u0017\fV]";
      m[34] = "W\u001bK^q`\u0011\nQX\u0001n\u0007\u000bRXm\\WG\n\u0002\u00017U\b@Ne2ZO\f?";
      m[35] = "0E%^4NbCgOL\u0012?P_T0\b\u0005K[Q+\u001a%,/\r*\u0019>Hj\u0005p\bY\u0012y\r7\u00184C-\u0005+s";
      m[36] = "Q/[b\u0006(QsInk.\u0017;\rr\u0014.JErD\u00043yfl 7\u0010|t\u0007/*t\u0001YxO\u0007\u0011\u0002YP@)$in| \u0019\u0014}jxa&\u0017C[[~&\u0005Xu\u0007eR4G}\tf\u0015\u0014FX\u000ep7\t\u007fff[\u0014\u0006J-IB\u0011;]E\\\u007fS\u001bjwio*vvX\u000b\u001eQs]}Qz\u0014{\u0007l6$S-QpRa[w@\u0017\n!\u00149Js\u000f.Su;";
      m[37] = ">E9Y\ro6Z7\\td9]=F\u0018Vm\u001eb\u0011N\u0001iM$@\u0004j/\\>Ft";
      m[38] = " dM`\u0004G$v\u0018mm\u001ff5bj5\u001f2E\u0016E,G\r\\doU(\u0017UaR\t5,Ucq2\u001c/YtO\t*.eEQ#3q_Fe\"+\u0005_Q_\u00136\u0013@d^\u001c\b\b]si=6s&\u00186?!,PQ^\\$'dIP/\u0019&)Nj5G,teo\u00004*vj\u000f\u0006\u001f{pPi\u0006\u0001w}(";
      m[39] = "\u001e}g\u001a\u000e\r\u000es:a`1\bO\u0006\u0000Y\u001a\u0013#\r\\\u000b\u000b0A\u0013^k,\u0017z,\u0004\nH0y%\u0010\n,0$7(i\u0004.Nj\u001ek<=w<\u001cV7Ntk/_;\u0017Q--H,\u001fC\u000b9I* /\u001d%W5O|-\u0013\\I3y\n1t\u001bIO\f!Y?7nn!B\u0015<^WX\tNIz6\u001eTH\u0017\u001emYT\u001f\u0017z(Q\u000e\u000ep";
      m[40] = "\u001f\u0002ib30\u0015\u001atbH:^DEv/!\n#i+\u0003!\u000bTQ\\\b\r+\u0002_F9%\u00196!I'8N4& 5\u0006>\u000f\\T3\u0010\u0010Qi%\u001a;\bPUTw3?,~d(6?ReA\u0001gM+ t\u000b\u00121\"cptf\r\u0007a \b3\u0011\u0003$P.\u0004BTB^\u000b&B\u0014!\u001bx:J\u0013\u007f{!>\b\u000b\u001b!p9\u0018\u000f\u007fdxc\th'$7-\u0003\f\"+par";
      m[41] = "4< Q|^h=7W\u0006\\0+&_c&7,p\u0001=\u001d /1\b\u0006";
      m[42] = "Lk#a9\u001a\u00145!eI\u0013\u001f*':%!Oi|lIK\u001e/&-\"\r\u000f5 ]w\u001aJ-,0&NB1G";
      m[43] = "\u0018PJ(p\u0006\u0016\u0003Jq@\u001b\u0010NKu-)\u001eW\\|@\u0019\u0016\t\u0018*{\u000e\u0015H\u0011\u0011";
      m[44] = "6#^N\bDi,DVj\u0004::OXjDo'HC\u000e\u0001g}Y$\n\u0015*q\u0012\u0018\t\u0004*>\"";
      m[45] = "\fVYI\b7JGCOx9\\F@O\u0014\u000b\f\u0006\u001f\u0017xcI\u0002KO\u0006l@Q\u001d(";
      m[46] = "h1cd.k0oa`^b;pg?2Pi1=`e\u00076gzhn;5vz'^";
      m[47] = "zX\t\u001a\u00012f\u000bJ\r9bt\u0019%\u000f]pte\u001f\f\u0005fc_F\f^n\u0019";
      m[48] = "![\u000fkuv{K\fx\u001ar6\u0018Vd\"RP}PAcGWpkv](^NKg\"H@K\u0005vy/#zo TmsFi&AgQj\u007fSDK!M[p#MQkFdzvek\f@u.DpRv\\)sKHt+HCHE{}FtOJPJ+JOZU})FMR\u0019!e&\r\fzws$Y4#\"qpSPf*+a4\b&eekP\r)\")\u001a";
      m[49] = "\u0013g\u0016i!\u0014K9\u0014mQ\u001d@&\u00122=/\u0012`LlQFAb\t><\u0017\u0015j\u0015Uo\u0014\u0015!\u00198>@\u001d=r";
      m[50] = "J*\u0005B\"!Hm\u0013IR \u0012p\u0019A;,+~\u0019Q?JI(\u0002^#.L'E\u0012R";
      m[51] = "(@}R\u0019\u0011'I.\u0004~\u0000zD\u001eE\u0004\u000eqWE\t\u001bWl\\%P\u001f\u0015t8";
      m[52] = ")uJ#blq+H'\u0012ez4Nx~W)p\u0012 \u00121{x\\/pm'0D\u001f";
      m[53] = "X&OVa]\n \rG\u0019\u000eU(\u0016AG\tU2\u0012='\f\t4\u0014PvX\u0001(\u007f";
      m[54] = "jLSIsU<NVZ\u0014Q*\rlwdX<o\\S(D{^wo^F}npOLwddwa$em\u0019\u001ejzP@\u0011\u001eJ_KE[NxxlAys`wp=E\u0013WN\u000b|hLmor|\u0018pnd]fdR\u0012$\u007fA`k\u0012]eT\u001c\u0010zowb\u001cGA^ZY\u0019j*(\u000byS_N-\u0004>\u001f.";
      m[55] = "\u0015oq\u0007S\u0011\u0003rvU5JV:GPI]CT7\u0006\bw6ZjB|q>VnqrO\u0018&1fXd\u001eQgFp\u0011\u0004-7pda\u0000o4wuC;]BgeV\u001c._[eq8GG\u007fGb\u0004m3u{oJlM[Kr9RHPWc\u0001R\\m_\u0016\u0001kGc{VJ{O<\t\u0010\u0005d\u007fX\f\u001fB(\u000e\\^RJ&2_OR\u0005\u0016";
      m[56] = "}\u0007\u001dZkW\"\b\u0007B\t\b0I=pX\u0006NX\u0007lo\f|\u0006\bPh\u0010R48UE\u0017@\u000b]]tWP.8LE\u000bd\f\u0019O@&s \u0018\u000bh\u0011a7YM0\u0012w7Pol(W4#\bR\u0011#\u0018\u0000oc\u0000[>\u0010iY4F\u0000'[j?g \u0006iu6r\u001b\u001a\u000f6+V\u0004$0g\f&\\Z\u000bp\u000fgUaQt\u0002}\f\u001bLl\u0006ee]\u000fv\u001fm\u0001X\u00001S\u001c";
      m[57] = "KQ:4\u000e7[_gOT4@ow\u0010t2\u0019j@\u0013k\fLUG!n\u001eX\\s\u0013~\u0013ySV=k&bhR\fjvjW;#Q\u0002OKT-RpB\tK\u0010mwb\r@\u0012Q+\u001dYL!b\u0014I\u000eRrI\u0005[Lxv\u000e\u0001NvG+}5Xmx#X\u000e~|G5H4A@\n+XsNH0rX(F2j$O\u007f\u0015\u000ei5O0%";
      m[58] = "(\u0013)T0PtOaL\u0000Wt\u0003yAle$@)\u001c>2{\u001cp[1^&Bx\u001d\u0000\u000e&\u0000kWd\u000b)G'&";
      m[59] = "sy\u0011\u000e\u00135+'\u0013\nc< 8\u0015U\u000f\u000es}M\u000ec<#?\nM\u0004&)(\r2\u000320tE\u000e\u0000#0;u";
      m[60] = "F!uA?M\u001a}=Y\u000fJ\u001a1%TcxH|}\u0002\u000fJM?9AtPN.$3";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Trigger";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Attacks entities under your crosshair.";
   }

   static {
      String[] var25 = new String[]{
         "\u00f90\"\u009d\u00dd\u0095\u00c7\u0094\u0080\u00d8\u00ad\u00d1;\u0017\u00f8\u00d5\u00f6\u00d2\u0094\u00e5T&c\u0081'\u0013\u0014\u0099\u00dde\u00db\u00e3\u008a\t--\u009a\u00cf",
         "l\u00e0:Gd\u0006u"
      };
      e = var25;
      String[] var26 = new String[2];
      f = var26;
      long[] var27 = new long[]{
         -5101144554850513255L,
         5823106682417217207L,
         1805374272268559033L,
         -6729409968055987934L,
         6058753700458624611L,
         -3141076479996673625L,
         929622343134564121L,
         5098764747144767834L,
         767254383616591116L,
         -5195944091745295617L,
         -6316745195436622535L,
         7081939506785233763L,
         2587513304130734290L,
         4928994149047439911L,
         6345783835875043543L,
         -1425098944366576106L,
         2329903356237215376L,
         2183277337998135077L,
         5765632272796336289L,
         1878391546067024733L,
         -8302925055283278644L,
         6401894907351351160L,
         -3839903189467319492L
      };
      g = var27;
      Integer[] var28 = new Integer[23];
      h = var28;
      long[] var29 = new long[]{507371756635175934L, 4247393401196152035L, 4501483523954988212L, 2161985280774087908L, 1038872096909441635L};
      i = var29;
      Long[] var30 = new Long[5];
      j = var30;
      Object[] var31 = new Object[]{
         ")C=\tl\u0012'Jz\u0001k\tjK7@@>3cv\bNK\u000bKVWi:+BB\u0002KEraw\u000f|,6\u0011d\u00100\u0013&U{2L8\n@u#G2\u0006\u0011f\u000eG2\u001cbt\u000ed.7GG#D*\u0001Qz\\H4\u0015Dx%OJvA{23$0vY\bb\u001bps$)I\u0018\u0010\u001fV)D",
         long.class,
         int.class,
         "\u001dE@\\\t\u000f\u0016JQ\u0013n\r\u0003AQXU",
         " kj\u0007\u0001~.b-\u000f\u0006ecc`N+]\u0019H5^PF/D,\u001f[r\u0005^\u0006:0W<H=X\u001aGz~#!\" +[<=&}4?)\u0006<D\u001cM\u0003&\u0004H\u0017vp\t\u001b!+w=<\fZ\u001bX0\u0019[V4{\u0002 !f;j/:?b\u0003D \u000e\u001bX\u0001o0Y0}([<ZY",
         "\"d>\u0000\u001eu\"d)\\\u0012z8/)B\u0012o?^{\u001dC%",
         boolean.class,
         "c*\b|sZc*\u001f \u007fUya\u001f>\u007f@~\u0010M`'\u0004",
         "\u001es@K|r\u001esW\u0017p}\u00048W\tph\u0003I\u0003Q'",
         float.class,
         "d\n/\u007fueo\u0005>0\u0019fa\u0007<\u007f5",
         ".;\\>\u000bW.;Kb\u0007X4pK|\u0007M3\u0001\u001a%P\u000f",
         "\u0000OBto\u0010\u000b@S;\u0012\b\u0018GZr",
         "\u001f_7Gx>\u001f_ \u001bt1\u0005\u0014 \u0005t$\u0002er^,n",
         "Z\np)\u0018VQ\u0005afpV_\nr",
         "tOZ#\\HzF\u001d+[S7GPjB\u0016Qo\u001a!c@\u007fs \f\u0004NaC.-~ww}M\t]\u0015^C=\u0006\rFIb?vYq^I=9YKcG\"\u0007zJk\u0012\u0005|V\u001eKR\u0018\u0014StaK\u0017\u0000\u0006O.\u0013%,eO^{\u0015\u0018OQPr\f\u0007WwR`\u00184veobF6R",
         "\u0006Cm6\u001eJ\u0006Czj\u0012E\u001c\bzt\u0012P\u001by*!E\u0015",
         "xZ>\u00072ZvSy\u000f5A;R4N\u0013OEwy\u001e/tdTW\"\"]BTx\u00027Y&Y#)\u0019\u0001GoXZ\u001f|'Sy\u00033}RmQ\u0002bR~\u000e$\u0007\u000eQ}Oq\fn`oe!,+Bxx|$\u001d\u0005mQr#\u0011\\cq]\\>Er\bh8*ggVzR\b\u007fBzq\u0013\t",
         "\u0013!{.^8\u001d(<&Y#P)qgb0\u0017v\u0005\u0015P\u0001)!\u0018t~o;q-2f>Js=6B#\u0006p\u001a\u0015}\u0015\t<f0u\u001c\u0018*\u001c\u0004d\u0005\u00174\u0016qr\u0012\u0017\u0010\r-g\u0016\u0004\u0017#+n$O\u001c-5F=M3\r\u0001B-;\u0012f\"Tf\u0004\u000f#5~.\b0b\n\u000447\u0015\u0000(\u0002",
         "7U%O\rL9\\bG\nWt]/\u0006\u000bgl~9T4J\u0015\u0002[E/v ]hm\u0017u>RQ\u0012!\u001b8v^\u00115wb`LC\u000fN YC{ h\u0014AD\u0017 h\u0014J<F\u0000\u0014k\u0002Iw\\G\u0016tdC\u001et\u001cyg\u001b\u0014\u0012 EaF6l\u0016JIt\u0010K\u0017W>x wcCXW2",
         "\u001a(5k$k\u0014!rc#pY ?\"\u00142.tXA{2\u0015\u0019*D{7\u0011 Qc i?\u001ekj\u0007N<,tnt\\\u001b*z2\u0007IG<QI/h\u0007?pP\u001fO\u001a\u0017kr\"U>\u0019oN/e\u0001\u0007JT7g\u0006:^U$T\u0014\u0019ST\u001b4\u001dyXSx7\u0002\u000e(|5FBy^|\f",
         "kb`Mb\u001f`mq\u0002\u0001\u0012uk",
         double.class,
         "R`Bu![YoS:KXMcXq",
         "-GQKA-#N\u0016CF6nO[\u0002E\u00078PJek\u00115tFa_\n\u0019a\u000eVD\u0015#a+\u0017y\u0016\bILI]z8E7Lp(8a\u0016hZ\u0017\u0005x\u0013ba3\u0019PF\u0012b/sU\u0007hx\u0012\u0011w\u0015\u007fy$\f\u0013\u0018\u0010x0\u0019q>LI\u0006\u000bM3d\u0019\u0001\"sHQ\u001f$\u0002`\u001bLd",
         void.class,
         "f<fqQsh5!yVh%4l8rDF\u001e\u001aXlQj\u0010,K\fk}\r=Fbo?\b-K\u0000M_>\u0002ksii)?-`jh*?E\n_ck\u000eZN]m!\u000f]KzJ.~*z^R\u0010<n\u000b$\u007f\u0013\u0011uYU@\f\u001dXzSO\u0000\trmvA=?I\u000e_Okzlv",
         "n\u0001H\u007f0#p\tR0}9j\u0003Kll3j\u0014\u0010Jw;a5Pwj",
         "1=\u001d`#q1=\n</~+v\n\"/k,\u0007P}})",
         "tUW33mz\\\u0010;4v7]]zjUWj\r\u0004ic\\Z@)i;+\u0002\u00115\u0016xs@-\u0010\fm*u1\u0019\u0012rkW\n\u0010)k`}5=3OC@\u0012+\u0000l!XI-nj]\\K\u000f;Wmd?j\u001biVS\u001d.\u001c0Cc!\u001b\u0002RPh@\u0018\u0013IV\bO9+zt_\u001e\u0017>",
         "\u000fC<H#-\u0004L-\u0007B#\u000fG)]",
         "%\r[UL-%\rL\t@\"?FL\u0017@787\u001eL\u0018v",
         "~8/\tyP~88Uu_ds8KuJc\u0002j\u0015\"\u0001",
         "gVTBV@9\u0003E^0L;\u0011aNTP0m\u0005\u001fVG:\t@\u0017\fV]",
         "W\u001bK^q`\u0011\nQX\u0001n\u0007\u000bRXm\\WG\n\u0002\u00017U\b@Ne2ZO\f?",
         "0E%^4NbCgOL\u0012?P_T0\b\u0005K[Q+\u001a%,/\r*\u0019>Hj\u0005p\bY\u0012y\r7\u00184C-\u0005+s",
         "Q/[b\u0006(QsInk.\u0017;\rr\u0014.JErD\u00043yfl 7\u0010|t\u0007/*t\u0001YxO\u0007\u0011\u0002YP@)$in| \u0019\u0014}jxa&\u0017C[[~&\u0005Xu\u0007eR4G}\tf\u0015\u0014FX\u000ep7\t\u007fff[\u0014\u0006J-IB\u0011;]E\\\u007fS\u001bjwio*vvX\u000b\u001eQs]}Qz\u0014{\u0007l6$S-QpRa[w@\u0017\n!\u00149Js\u000f.Su;",
         ">E9Y\ro6Z7\\td9]=F\u0018Vm\u001eb\u0011N\u0001iM$@\u0004j/\\>Ft",
         " dM`\u0004G$v\u0018mm\u001ff5bj5\u001f2E\u0016E,G\r\\doU(\u0017UaR\t5,Ucq2\u001c/YtO\t*.eEQ#3q_Fe\"+\u0005_Q_\u00136\u0013@d^\u001c\b\b]si=6s&\u00186?!,PQ^\\$'dIP/\u0019&)Nj5G,teo\u00004*vj\u000f\u0006\u001f{pPi\u0006\u0001w}(",
         "\u001e}g\u001a\u000e\r\u000es:a`1\bO\u0006\u0000Y\u001a\u0013#\r\\\u000b\u000b0A\u0013^k,\u0017z,\u0004\nH0y%\u0010\n,0$7(i\u0004.Nj\u001ek<=w<\u001cV7Ntk/_;\u0017Q--H,\u001fC\u000b9I* /\u001d%W5O|-\u0013\\I3y\n1t\u001bIO\f!Y?7nn!B\u0015<^WX\tNIz6\u001eTH\u0017\u001emYT\u001f\u0017z(Q\u000e\u000ep",
         "\u001f\u0002ib30\u0015\u001atbH:^DEv/!\n#i+\u0003!\u000bTQ\\\b\r+\u0002_F9%\u00196!I'8N4& 5\u0006>\u000f\\T3\u0010\u0010Qi%\u001a;\bPUTw3?,~d(6?ReA\u0001gM+ t\u000b\u00121\"cptf\r\u0007a \b3\u0011\u0003$P.\u0004BTB^\u000b&B\u0014!\u001bx:J\u0013\u007f{!>\b\u000b\u001b!p9\u0018\u000f\u007fdxc\th'$7-\u0003\f\"+par",
         "4< Q|^h=7W\u0006\\0+&_c&7,p\u0001=\u001d /1\b\u0006",
         "Lk#a9\u001a\u00145!eI\u0013\u001f*':%!Oi|lIK\u001e/&-\"\r\u000f5 ]w\u001aJ-,0&NB1G",
         "\u0018PJ(p\u0006\u0016\u0003Jq@\u001b\u0010NKu-)\u001eW\\|@\u0019\u0016\t\u0018*{\u000e\u0015H\u0011\u0011",
         "6#^N\bDi,DVj\u0004::OXjDo'HC\u000e\u0001g}Y$\n\u0015*q\u0012\u0018\t\u0004*>\"",
         "\fVYI\b7JGCOx9\\F@O\u0014\u000b\f\u0006\u001f\u0017xcI\u0002KO\u0006l@Q\u001d(",
         "h1cd.k0oa`^b;pg?2Pi1=`e\u00076gzhn;5vz'^",
         "zX\t\u001a\u00012f\u000bJ\r9bt\u0019%\u000f]pte\u001f\f\u0005fc_F\f^n\u0019",
         "![\u000fkuv{K\fx\u001ar6\u0018Vd\"RP}PAcGWpkv](^NKg\"H@K\u0005vy/#zo TmsFi&AgQj\u007fSDK!M[p#MQkFdzvek\f@u.DpRv\\)sKHt+HCHE{}FtOJPJ+JOZU})FMR\u0019!e&\r\fzws$Y4#\"qpSPf*+a4\b&eekP\r)\")\u001a",
         "\u0013g\u0016i!\u0014K9\u0014mQ\u001d@&\u00122=/\u0012`LlQFAb\t><\u0017\u0015j\u0015Uo\u0014\u0015!\u00198>@\u001d=r",
         "J*\u0005B\"!Hm\u0013IR \u0012p\u0019A;,+~\u0019Q?JI(\u0002^#.L'E\u0012R",
         "(@}R\u0019\u0011'I.\u0004~\u0000zD\u001eE\u0004\u000eqWE\t\u001bWl\\%P\u001f\u0015t8",
         ")uJ#blq+H'\u0012ez4Nx~W)p\u0012 \u00121{x\\/pm'0D\u001f",
         "X&OVa]\n \rG\u0019\u000eU(\u0016AG\tU2\u0012='\f\t4\u0014PvX\u0001(\u007f",
         "jLSIsU<NVZ\u0014Q*\rlwdX<o\\S(D{^wo^F}npOLwddwa$em\u0019\u001ejzP@\u0011\u001eJ_KE[NxxlAys`wp=E\u0013WN\u000b|hLmor|\u0018pnd]fdR\u0012$\u007fA`k\u0012]eT\u001c\u0010zowb\u001cGA^ZY\u0019j*(\u000byS_N-\u0004>\u001f.",
         "\u0015oq\u0007S\u0011\u0003rvU5JV:GPI]CT7\u0006\bw6ZjB|q>VnqrO\u0018&1fXd\u001eQgFp\u0011\u0004-7pda\u0000o4wuC;]BgeV\u001c._[eq8GG\u007fGb\u0004m3u{oJlM[Kr9RHPWc\u0001R\\m_\u0016\u0001kGc{VJ{O<\t\u0010\u0005d\u007fX\f\u001fB(\u000e\\^RJ&2_OR\u0005\u0016",
         "}\u0007\u001dZkW\"\b\u0007B\t\b0I=pX\u0006NX\u0007lo\f|\u0006\bPh\u0010R48UE\u0017@\u000b]]tWP.8LE\u000bd\f\u0019O@&s \u0018\u000bh\u0011a7YM0\u0012w7Pol(W4#\bR\u0011#\u0018\u0000oc\u0000[>\u0010iY4F\u0000'[j?g \u0006iu6r\u001b\u001a\u000f6+V\u0004$0g\f&\\Z\u000bp\u000fgUaQt\u0002}\f\u001bLl\u0006ee]\u000fv\u001fm\u0001X\u00001S\u001c",
         "KQ:4\u000e7[_gOT4@ow\u0010t2\u0019j@\u0013k\fLUG!n\u001eX\\s\u0013~\u0013ySV=k&bhR\fjvjW;#Q\u0002OKT-RpB\tK\u0010mwb\r@\u0012Q+\u001dYL!b\u0014I\u000eRrI\u0005[Lxv\u000e\u0001NvG+}5Xmx#X\u000e~|G5H4A@\n+XsNH0rX(F2j$O\u007f\u0015\u000ei5O0%",
         "(\u0013)T0PtOaL\u0000Wt\u0003yAle$@)\u001c>2{\u001cp[1^&Bx\u001d\u0000\u000e&\u0000kWd\u000b)G'&",
         "sy\u0011\u000e\u00135+'\u0013\nc< 8\u0015U\u000f\u000es}M\u000ec<#?\nM\u0004&)(\r2\u000320tE\u000e\u0000#0;u",
         "F!uA?M\u001a}=Y\u000fJ\u001a1%TcxH|}\u0002\u000fJM?9AtPN.$3"
      };
      m = var31;
      String[] var32 = new String[61];
      var32[1] = "java/lang/Long";
      var32[2] = "java/lang/Integer";
      var32[6] = "java/lang/Boolean";
      var32[9] = "java/lang/Float";
      var32[22] = "java/lang/Double";
      var32[25] = "java/lang/Void";
      n = var32;
      long var23 = c(17925, 3424875337299705551L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var23);
   }

   public static class VisibilityRule01 implements Predicate {
      private MioType1361 m$$JKG3MrOAfW92uc0lZ4zLOH2kIs6xI4H8t6j2SHlwyAy7mSnC0UO00cBtediCB4NkXdpmqv2QyVzSsiJEUUJddEPPHK6rEeSrA;

      public VisibilityRule01(MioType1361 var1) {
         this.m$$JKG3MrOAfW92uc0lZ4zLOH2kIs6xI4H8t6j2SHlwyAy7mSnC0UO00cBtediCB4NkXdpmqv2QyVzSsiJEUUJddEPPHK6rEeSrA = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$JKG3MrOAfW92uc0lZ4zLOH2kIs6xI4H8t6j2SHlwyAy7mSnC0UO00cBtediCB4NkXdpmqv2QyVzSsiJEUUJddEPPHK6rEeSrA.m$$UZa0vCASlO5PDYTq0zWjeAffUzxUPo0ZW0oFYoDOzjGt7g855cGQAQ1WZkqa6S8ckCYHiMieVyBTl0f1UwjjiRkUnYr8aekcB;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private MioType1361 m$$kNWnNnEyqU2qWNPbTFrdQUBxWT4vpWS1DbmTRv8sjYtWbaOxH5OPeFdPNubqOWvvF6FoGdzMtJ2Ul3atYTtfcHTHanBZwhBP8;

      public VisibilityRule02(MioType1361 var1) {
         this.m$$kNWnNnEyqU2qWNPbTFrdQUBxWT4vpWS1DbmTRv8sjYtWbaOxH5OPeFdPNubqOWvvF6FoGdzMtJ2Ul3atYTtfcHTHanBZwhBP8 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$kNWnNnEyqU2qWNPbTFrdQUBxWT4vpWS1DbmTRv8sjYtWbaOxH5OPeFdPNubqOWvvF6FoGdzMtJ2Ul3atYTtfcHTHanBZwhBP8.m$$UZa0vCASlO5PDYTq0zWjeAffUzxUPo0ZW0oFYoDOzjGt7g855cGQAQ1WZkqa6S8ckCYHiMieVyBTl0f1UwjjiRkUnYr8aekcB;
         if (var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3)) {
            int var5 = 298435390;
            MioType0042 var4 = this.m$$kNWnNnEyqU2qWNPbTFrdQUBxWT4vpWS1DbmTRv8sjYtWbaOxH5OPeFdPNubqOWvvF6FoGdzMtJ2Ul3atYTtfcHTHanBZwhBP8.m$$qKYxx37USvrVb5L06Ewtw4IYcP22UYLfjOHozc9YdEDnFgmpSvwAHfLXIB4AEkmUszOzezHaGUX5tnY47AUKkZ6gUcjG5KLuY;
            if (var4.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var5)) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private MioType1361 m$$priFMUa4hpp5YScgLLazLyI2PeWjZoVXAxDVgyDyRFMWiny4tEaN6GoZSqY3o0oUo7KAbEebuLcKzLLpfCUmMOIbmgF9qQkW5;
      private static int protectionSeed = 1303872987;
      private static final long[] a;
      private static final Integer[] b;
      private static final long[] c;
      private static final Long[] d;
      private static final Object[] e;
      private static final String[] f;

      public VisibilityRule03(MioType1361 var1) {
         this.m$$priFMUa4hpp5YScgLLazLyI2PeWjZoVXAxDVgyDyRFMWiny4tEaN6GoZSqY3o0oUo7KAbEebuLcKzLLpfCUmMOIbmgF9qQkW5 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var10000 = this.m$$priFMUa4hpp5YScgLLazLyI2PeWjZoVXAxDVgyDyRFMWiny4tEaN6GoZSqY3o0oUo7KAbEebuLcKzLLpfCUmMOIbmgF9qQkW5.m$$UZa0vCASlO5PDYTq0zWjeAffUzxUPo0ZW0oFYoDOzjGt7g855cGQAQ1WZkqa6S8ckCYHiMieVyBTl0f1UwjjiRkUnYr8aekcB;
         int var3 = ((int)(b(18514, 5633723138977084768L) - 34267L) ^ 19895) << 16 | (int)(b(9616, 3044701033166952611L) - 19895L) ^ 34267;
         MioType0042 var2 = var10000;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }

      private static long b(int var0, long var1) {
         int var3 = (var0 ^ (int)var1 ^ 32050) & 32767;
         if (d[var3] == null) {
            d[var3] = c[var3] ^ var1;
         }

         return d[var3];
      }

      static {
         long[] var0 = new long[]{1130483508152321042L, 3937263056899977661L, -981917881307836607L, 8221668162334340513L, 1818367917678900056L};
         a = var0;
         Integer[] var1 = new Integer[5];
         b = var1;
         long[] var2 = new long[]{5633723138977060665L, 3044701033166982207L};
         c = var2;
         Long[] var3 = new Long[2];
         d = var3;
         Object[] var4 = new Object[]{
            "BX2dEeLQulB~\u0001P8-\u001c]aghS\u001fkjW%~\u001f3\u001d\u000ftb`pEMHGze\u001cxTNdz]ZoG_cVpPjEGuMw|vd\u0017U,z\u0018bkQ.XM_[iZ=ma`^xyj8unDLtZfe%OeA`\u0005*n]rBR{@H",
            int.class,
            boolean.class,
            "%s\nuoj.|\u001b:\u000ed%w\u001f`",
            "\".\u000793 p:[H3t>\u00010/*()8\u000e\u0001\u0006</q\t!1bb\b'\u000f:\u0004h4R,l\u001c[5\u0015\u0004\u001ba\\\u0016Q/\u00196#\u000f/\b\u0014\u0006}'\u000f+(\u0000X\bS\u001061iu[\u0004\u0018g#+(\u0014\u00196R\u000e&\u001a\u0007\u0004o\u0003+\u0018\u0017\u0001m\u00051q&\u0006Q#S2\u0019\u0005}!kq=drsV,f\"vJR&f?,#\u0002%n8\u0012"
         };
         e = var4;
         String[] var5 = new String[]{null, "java/lang/Integer", "java/lang/Boolean", null, null};
         f = var5;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private MioType1361 m$$VFufL15CiymVLoeuBR57PgUPWdBfVPlnG5WlUR6Kjm5cMZDgDeJxqEUQrppoKFQZNU2N5zrwbTALvODwaOatVEWBI4aWuHiPz;

      public VisibilityRule04(MioType1361 var1) {
         this.m$$VFufL15CiymVLoeuBR57PgUPWdBfVPlnG5WlUR6Kjm5cMZDgDeJxqEUQrppoKFQZNU2N5zrwbTALvODwaOatVEWBI4aWuHiPz = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$VFufL15CiymVLoeuBR57PgUPWdBfVPlnG5WlUR6Kjm5cMZDgDeJxqEUQrppoKFQZNU2N5zrwbTALvODwaOatVEWBI4aWuHiPz.m$$UZa0vCASlO5PDYTq0zWjeAffUzxUPo0ZW0oFYoDOzjGt7g855cGQAQ1WZkqa6S8ckCYHiMieVyBTl0f1UwjjiRkUnYr8aekcB;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private MioType1361 m$$pSe6SltPzfpGPCbZlopu3veRHcKVQORJu9ttViqOpH38QjJXbKADobyGGzqWXVOeY6qlYSoCBzoY8vZXbUVBnO1Ip6X7EUPFl;
      private static int protectionSeed = 1435623642;
      private static final long[] a;
      private static final Integer[] b;
      private static final long[] c;
      private static final Long[] d;
      private static final Object[] e;
      private static final String[] f;

      public VisibilityRule05(MioType1361 var1) {
         this.m$$pSe6SltPzfpGPCbZlopu3veRHcKVQORJu9ttViqOpH38QjJXbKADobyGGzqWXVOeY6qlYSoCBzoY8vZXbUVBnO1Ip6X7EUPFl = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var10000 = this.m$$pSe6SltPzfpGPCbZlopu3veRHcKVQORJu9ttViqOpH38QjJXbKADobyGGzqWXVOeY6qlYSoCBzoY8vZXbUVBnO1Ip6X7EUPFl.m$$UZa0vCASlO5PDYTq0zWjeAffUzxUPo0ZW0oFYoDOzjGt7g855cGQAQ1WZkqa6S8ckCYHiMieVyBTl0f1UwjjiRkUnYr8aekcB;
         int var3 = ((int)(b(7130, 1729071236472072379L) - 21905L - 57562L) & 65535) << 16 | (int)(b(30934, 3324950501175528374L) - 21905L + 57562L) & 65535;
         MioType0042 var2 = var10000;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }

      private static long b(int var0, long var1) {
         int var3 = (var0 ^ (int)var1 ^ 29537) & 32767;
         if (d[var3] == null) {
            d[var3] = c[var3] ^ var1;
         }

         return d[var3];
      }

      static {
         long[] var0 = new long[]{5560776863622950437L, -7006296644274278959L, -4277329860837376078L, -6389278441598366847L, -7044530781557269864L};
         a = var0;
         Integer[] var1 = new Integer[5];
         b = var1;
         long[] var2 = new long[]{1729071236471988367L, 3324950501175540803L};
         c = var2;
         Long[] var3 = new Long[2];
         d = var3;
         Object[] var4 = new Object[]{
            "jx%\f\b\u0014dqb\u0004\u000f\u000f)p/EQ,IG\u007f;R\u001aBw2\u0016RB5/c\n-\u0001mm_/7\u00144XC&)\u000buzx/\u0012\u0012~PG\u0002\b6]m`\u0014;\u0015?u;\u0012U\u0013Cq90\u0000.sIMU \u0010H~o\u0011'I]NS$9+NE2'(0H%=\u0006\u0010\u0003jrl(\u0005",
            int.class,
            boolean.class,
            "J8?~G\u000eA7.1&\u0000J<*k",
            "\u0003\u0015~\u0011DNWMxqG\u001c\u0014<N\u0016^@\u0003\u0005p8rT\u0005Lw\u0018E\nH5Y6NlB\t,\u0015\u0018tq\bk=o\tv+/\u0016m^\t2Q1`nW\u001aq\u0012\\hr5-)BYCH%=l\u000f\t\u0016V-m^x3X#slE>U!ciG8OHRn{\u001e-\u000bmmW\u001c\u0015H\u001fR\u0000\u001dpNAM\u0004w,\u0000KID\u0017hOAL8"
         };
         e = var4;
         String[] var5 = new String[]{null, "java/lang/Integer", "java/lang/Boolean", null, null};
         f = var5;
      }
   }
}
