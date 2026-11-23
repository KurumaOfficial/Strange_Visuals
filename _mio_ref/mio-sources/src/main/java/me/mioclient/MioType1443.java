package me.mioclient;

import java.util.Comparator;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.PiglinBruteEntity;
import net.minecraft.entity.mob.PiglinEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.AbstractFireballEntity;
import net.minecraft.entity.projectile.ShulkerBulletEntity;
import net.minecraft.entity.projectile.WindChargeEntity;
import net.minecraft.entity.vehicle.VehicleEntity;
import net.minecraft.util.crash.CrashException;

public final class MioType1443 implements MioContract1416 {
   private boolean m$$AfYItpiBfiprGUmAttdm5qIAHyaMTzpkeXtqqheCkkz8dQOoOCJnlbufG80RzaIU5WaCUyiP6T6xU5T2GC1TVGUqmVeGgISap = false;
   private boolean m$$EmtytwcvQ9y2tAg7LNPQvEE68rImb6d1IqFn9jEFTzTawOFnCWaAhyGTxPvp3NsCqP7zNRq9CEWDsAup6OGZfMDzRjZ3gvMcg = false;
   private boolean m$$AG7HawGRdg6kiwMglAjTCk2WAeMvOlQKya9agAQfo2WgQNJhsnzZOVTfX4tdRGzr3swmq0PkTCB3QFB9eHJH45y9nwCJ3OOKt = false;
   private boolean m$$06WqfmYBfPSE93qszgVt5kvcMMY01I1tFOKc0GG3LHM2ajGUrABZDreo8Lddzyxcp4ZetFhWP7ScY9vFei90JjLXwdWjM8O1V = false;
   private boolean m$$lrYjQTidUdmJPHu6p7oBmNCPPYvpzuJYhVqjbiIdbs2bT7Pc1VeOAaD0Iu6M9neeYVzJhp7ryuX0YjCD4WT2YhlffwpdTf0Tm = false;
   private boolean m$$asTxkyc47AbAi6pHAhdv8ckT9icLCQIYLXdFN8EcOvwGtDyvpNRajEx7YVe5w7HDShHkrcEp9XzrtkHjXCXim4JKeIN8qsNaL = false;
   private boolean m$$PKuIBpE6RDtafmogXAghWb1vsGB0K1dfTAvRjASF4sAnTWzqK43wtLGSDCVR4CSA1yUWMV6vabdJ5XvVFfKcAU2v3IKXljpGj = false;
   private boolean m$$wbpXJ3tHue646fPFwageaKFRq4TDRTqCD2NErvs4HKdJUUuQnKI5pLWUsf9EJTdfMqCuqzqUKfnmRMrSxVl6oQ7GgffzrbvcA = false;
   private float m$$WfsSXOLVkWOpAHwqIlnnlMZ6YT7r5tuTlWM2SgSLjtSlkkSEmT4iJDupU30J4z1lnWwejvS5Z0Fl48kdwMV83VdCiws0zaaIn = 0.0F;
   private float m$$nMjMPSZVUMi5dt9LNQtIkxUhXEqbfbdFvaYCiDNbvtTWP2waKGXndiCmqbrE9hUe131yvrg30rZ4SKpyxAaHE6DMJmjo5G0eP = 0.0F;
   private boolean m$$baFCG1f07dJ1IV9asuWu8YRt0o3LptlQP7WshJC1V2K9NrSCdqZYUwZRTOYqVGhE4WndUwq3sNVTnUcDTSF0t7no8nhCSBrtK = false;
   private boolean m$$nFtDT12IM5d6QCrmyVXCHhhzZU4w7y943Acsi4rJQyY3ckXBHdWkMqxL1puZYYFd7zqbJpnJUfES68vgX3Dy8syrjEPXrLbUz = false;
   private boolean m$$HCgPUZBFI095QwCUgBZu709SEhq9GekdL5qJ3zfMexbvHMNbpY8Ysdgl8JpnLMmZiiBz4lyvGu94e3A2G0Ss3NBLfqcCTO0Cr = false;
   private boolean m$$WibX01ziqn4CAXnKKzCIrKbABJZujS4KkkbQNdkyCtXRLIci6NNFgIG9LWuxXyFesr9hqOitZU2W4IJtEZhHBTaxYwnyY1obH = false;
   private Comparator m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn;
   private Predicate m$$uS1p9HsyI8P50NZaGgEZ9UYHM9qxKw8P7OuniBRpvvN3zRD93E37ERxw3yBVq9b1XBunuvZ5uESldHkYCzJcsz5TEeUhAJP18;
   private static int protectionSeed = 1421929727;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType1443() {
      ClientPlayerEntity var1;
      Function<Entity, Double> lambdaLocal2 = (var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player)::squaredDistanceTo;
      this.m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn = Comparator.comparing(lambdaLocal2);
      this.m$$uS1p9HsyI8P50NZaGgEZ9UYHM9qxKw8P7OuniBRpvvN3zRD93E37ERxw3yBVq9b1XBunuvZ5uESldHkYCzJcsz5TEeUhAJP18 = null;
   }

   public Entity m$$ek4o8RnwSluoVK5UdOtKdnzwmuMQyoqp2LtaASzc1lMmJRHkH3O7I2Bs3PCLPr8ribc1K1Pznu2XCjcNgwrtSdqipU8feQjfd(int var1) {
      Entity var2 = null;
      ClientWorld var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var8 = var7.getEntities();
      Iterator var3 = var8.iterator();

      while (true) {
         Iterator var9 = var3;
         if (!var9.hasNext()) {
            return var2;
         }

         Iterator var10 = var3;
         Entity var4 = (Entity)var10.next();
         if (!(var4 instanceof ExperienceOrbEntity)) {
            Entity var11 = var4;
            if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var11)) {
               int var14 = (1472574396 + (~var1 & protectionSeed) ^ var1 >>> 3) - 1392751612;
               Entity var13 = var4;
               MioType1443 var12 = this;
               if (var12.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var13, var14)) {
                  if (!(var4 instanceof PlayerEntity)) {
                     Entity var15 = var4;
                     if (var15.hasCustomName() && this.m$$nFtDT12IM5d6QCrmyVXCHhhzZU4w7y943Acsi4rJQyY3ckXBHdWkMqxL1puZYYFd7zqbJpnJUfES68vgX3Dy8syrjEPXrLbUz) {
                        continue;
                     }
                  }

                  if (var4 instanceof PlayerEntity var5) {
                     PlayerEntity var16 = var5;
                     if (((Entity)var16).isInvisible()
                        && this.m$$WibX01ziqn4CAXnKKzCIrKbABJZujS4KkkbQNdkyCtXRLIci6NNFgIG9LWuxXyFesr9hqOitZU2W4IJtEZhHBTaxYwnyY1obH) {
                        continue;
                     }
                  }

                  if (this.m$$uS1p9HsyI8P50NZaGgEZ9UYHM9qxKw8P7OuniBRpvvN3zRD93E37ERxw3yBVq9b1XBunuvZ5uESldHkYCzJcsz5TEeUhAJP18 != null) {
                     Entity var18 = var4;
                     Predicate var17 = this.m$$uS1p9HsyI8P50NZaGgEZ9UYHM9qxKw8P7OuniBRpvvN3zRD93E37ERxw3yBVq9b1XBunuvZ5uESldHkYCzJcsz5TEeUhAJP18;
                     if (!var17.test(var18)) {
                        continue;
                     }
                  }

                  boolean var20 = this.m$$baFCG1f07dJ1IV9asuWu8YRt0o3LptlQP7WshJC1V2K9NrSCdqZYUwZRTOYqVGhE4WndUwq3sNVTnUcDTSF0t7no8nhCSBrtK;
                  Entity var19 = var4;
                  double var30 = MioType1312.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var19, var20);
                  float var22 = this.m$$WfsSXOLVkWOpAHwqIlnnlMZ6YT7r5tuTlWM2SgSLjtSlkkSEmT4iJDupU30J4z1lnWwejvS5Z0Fl48kdwMV83VdCiws0zaaIn;
                  float var21 = this.m$$nMjMPSZVUMi5dt9LNQtIkxUhXEqbfbdFvaYCiDNbvtTWP2waKGXndiCmqbrE9hUe131yvrg30rZ4SKpyxAaHE6DMJmjo5G0eP;
                  if (!(var30 > Math.max(var21, var22))) {
                     float var10001;
                     label58: {
                        int var24 = 334435858 - (-1421929728 | var1) ^ var1 >>> 1;
                        MioType1443 var23 = this;
                        if (!var23.m$$QYYW8aXYuf4LE1XItwql3geeASQSpbxc6y2tE1o5cRNiQTnhlCfzMk5e0YgLjSclexsU5RpR51nDLMFcVhyC8NA3JzIt2EzYo(var24)) {
                           int var26 = (1210677768 ^ var1 >>> 4) - -1392751616 ^ protectionSeed & var1;
                           Entity var25 = var4;
                           if (!MioType0744.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var25, var26)) {
                              var10001 = this.m$$WfsSXOLVkWOpAHwqIlnnlMZ6YT7r5tuTlWM2SgSLjtSlkkSEmT4iJDupU30J4z1lnWwejvS5Z0Fl48kdwMV83VdCiws0zaaIn;
                              break label58;
                           }
                        }

                        var10001 = this.m$$nMjMPSZVUMi5dt9LNQtIkxUhXEqbfbdFvaYCiDNbvtTWP2waKGXndiCmqbrE9hUe131yvrg30rZ4SKpyxAaHE6DMJmjo5G0eP;
                     }

                     if (!(var30 > var10001)) {
                        if (var2 != null) {
                           Entity var29 = var2;
                           Entity var28 = var4;
                           Comparator var27 = this.m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn;
                           if (var27.compare(var28, var29) >= 0) {
                              continue;
                           }
                        }

                        var2 = var4;
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m$$QYYW8aXYuf4LE1XItwql3geeASQSpbxc6y2tE1o5cRNiQTnhlCfzMk5e0YgLjSclexsU5RpR51nDLMFcVhyC8NA3JzIt2EzYo(int var1) {
      float var2 = this.m$$WfsSXOLVkWOpAHwqIlnnlMZ6YT7r5tuTlWM2SgSLjtSlkkSEmT4iJDupU30J4z1lnWwejvS5Z0Fl48kdwMV83VdCiws0zaaIn
         - this.m$$nMjMPSZVUMi5dt9LNQtIkxUhXEqbfbdFvaYCiDNbvtTWP2waKGXndiCmqbrE9hUe131yvrg30rZ4SKpyxAaHE6DMJmjo5G0eP;
      double var10000 = Math.abs(var2);
      long var3 = 4576918229304087675L;
      return var10000 <= 0.01;
   }

   private boolean m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(Entity var1, int var2) {
      if (var1 instanceof PlayerEntity var3 && this.m$$AfYItpiBfiprGUmAttdm5qIAHyaMTzpkeXtqqheCkkz8dQOoOCJnlbufG80RzaIU5WaCUyiP6T6xU5T2GC1TVGUqmVeGgISap) {
         int var6 = (308921255 ^ var2 >>> 4) - -1392751616 ^ protectionSeed & var2;
         PlayerEntity var5 = var3;
         MioType1443 var4 = this;
         if (var4.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var5, var6)) {
            return true;
         }
      }

      int var8 = (-1717687191 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
      Entity var7 = var1;
      if ((
            !MioType0869.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var7, var8)
               || !this.m$$AG7HawGRdg6kiwMglAjTCk2WAeMvOlQKya9agAQfo2WgQNJhsnzZOVTfX4tdRGzr3swmq0PkTCB3QFB9eHJH45y9nwCJ3OOKt
               || var1 instanceof VillagerEntity
         )
         && (!(var1 instanceof VillagerEntity) || !this.m$$06WqfmYBfPSE93qszgVt5kvcMMY01I1tFOKc0GG3LHM2ajGUrABZDreo8Lddzyxcp4ZetFhWP7ScY9vFei90JjLXwdWjM8O1V)) {
         int var10 = -1328552544 - (-1421929728 | var2) ^ var2 >>> 1;
         Entity var9 = var1;
         if (MioType0869.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var9, var10)
            && this.m$$lrYjQTidUdmJPHu6p7oBmNCPPYvpzuJYhVqjbiIdbs2bT7Pc1VeOAaD0Iu6M9neeYVzJhp7ryuX0YjCD4WT2YhlffwpdTf0Tm) {
            int var11 = (-748185865 ^ var2 << 3) + 5554412 ^ var2;
            int var13 = Integer.reverse(var11) - protectionSeed;
            Entity var12 = var1;
            if (!MioType0869.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var12, var13)) {
               return true;
            }

            Entity var14 = var1;
            if (MioType0869.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var14)) {
               return true;
            }
         }

         int var15 = -518928619;
         int var10002 = (Integer.reverseBytes(var15) ^ var2 - 37) + 43 << 16;
         int var16 = -518928619;
         int var17 = (var10002 | (Integer.reverseBytes(var16) ^ var2 - 37) + 43 >>> 16) ^ 1421929768;
         int var20 = Integer.reverse(var17) - 37;
         Entity var19 = var1;
         MioType1443 var18 = this;
         if ((
               !var18.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var19, var20)
                  || !this.m$$EmtytwcvQ9y2tAg7LNPQvEE68rImb6d1IqFn9jEFTzTawOFnCWaAhyGTxPvp3NsCqP7zNRq9CEWDsAup6OGZfMDzRjZ3gvMcg
            )
            && (!(var1 instanceof Angerable) || !this.m$$EmtytwcvQ9y2tAg7LNPQvEE68rImb6d1IqFn9jEFTzTawOFnCWaAhyGTxPvp3NsCqP7zNRq9CEWDsAup6OGZfMDzRjZ3gvMcg)
            && (
               !(var1 instanceof EndCrystalEntity)
                  || !this.m$$asTxkyc47AbAi6pHAhdv8ckT9icLCQIYLXdFN8EcOvwGtDyvpNRajEx7YVe5w7HDShHkrcEp9XzrtkHjXCXim4JKeIN8qsNaL
            )) {
            int var23 = (-392737694 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
            Entity var22 = var1;
            MioType1443 var21 = this;
            if ((
                  !var21.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var22, var23)
                     || !this.m$$PKuIBpE6RDtafmogXAghWb1vsGB0K1dfTAvRjASF4sAnTWzqK43wtLGSDCVR4CSA1yUWMV6vabdJ5XvVFfKcAU2v3IKXljpGj
               )
               && (
                  !(var1 instanceof VehicleEntity)
                     || !this.m$$wbpXJ3tHue646fPFwageaKFRq4TDRTqCD2NErvs4HKdJUUuQnKI5pLWUsf9EJTdfMqCuqzqUKfnmRMrSxVl6oQ7GgffzrbvcA
               )) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(Entity var1, int var2) {
      return var1 instanceof PiglinBruteEntity ? false : var1 instanceof PiglinEntity;
   }

   private boolean m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(PlayerEntity var1, int var2) {
      if (this.m$$HCgPUZBFI095QwCUgBZu709SEhq9GekdL5qJ3zfMexbvHMNbpY8Ysdgl8JpnLMmZiiBz4lyvGu94e3A2G0Ss3NBLfqcCTO0Cr) {
         int var4 = ((-1200195265 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-1200195265 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 1421929744;
         PlayerEntity var3 = var1;
         if (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn((LivingEntity)var3, var4)) {
            return false;
         }
      }

      PlayerEntity var5 = var1;
      return ((LivingEntity)var5).isAlive() && var1.deathTime <= 0;
   }

   private boolean m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(Entity var1, int var2) {
      return var1 instanceof AbstractFireballEntity || var1 instanceof WindChargeEntity || var1 instanceof ShulkerBulletEntity;
   }

   public MioType1443 m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(boolean var1, int var2) {
      this.m$$AfYItpiBfiprGUmAttdm5qIAHyaMTzpkeXtqqheCkkz8dQOoOCJnlbufG80RzaIU5WaCUyiP6T6xU5T2GC1TVGUqmVeGgISap = var1;
      return this;
   }

   public MioType1443 m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(boolean var1, int var2) {
      this.m$$EmtytwcvQ9y2tAg7LNPQvEE68rImb6d1IqFn9jEFTzTawOFnCWaAhyGTxPvp3NsCqP7zNRq9CEWDsAup6OGZfMDzRjZ3gvMcg = var1;
      return this;
   }

   public MioType1443 m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(boolean var1, int var2) {
      this.m$$AG7HawGRdg6kiwMglAjTCk2WAeMvOlQKya9agAQfo2WgQNJhsnzZOVTfX4tdRGzr3swmq0PkTCB3QFB9eHJH45y9nwCJ3OOKt = var1;
      return this;
   }

   public MioType1443 m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(boolean var1, int var2) {
      this.m$$06WqfmYBfPSE93qszgVt5kvcMMY01I1tFOKc0GG3LHM2ajGUrABZDreo8Lddzyxcp4ZetFhWP7ScY9vFei90JjLXwdWjM8O1V = var1;
      return this;
   }

   public MioType1443 m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(boolean var1, int var2) {
      this.m$$lrYjQTidUdmJPHu6p7oBmNCPPYvpzuJYhVqjbiIdbs2bT7Pc1VeOAaD0Iu6M9neeYVzJhp7ryuX0YjCD4WT2YhlffwpdTf0Tm = var1;
      return this;
   }

   public MioType1443 m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(boolean var1, int var2) {
      this.m$$asTxkyc47AbAi6pHAhdv8ckT9icLCQIYLXdFN8EcOvwGtDyvpNRajEx7YVe5w7HDShHkrcEp9XzrtkHjXCXim4JKeIN8qsNaL = var1;
      return this;
   }

   public MioType1443 m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(boolean var1, int var2) {
      this.m$$PKuIBpE6RDtafmogXAghWb1vsGB0K1dfTAvRjASF4sAnTWzqK43wtLGSDCVR4CSA1yUWMV6vabdJ5XvVFfKcAU2v3IKXljpGj = var1;
      return this;
   }

   public MioType1443 m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb(boolean var1, int var2) {
      this.m$$wbpXJ3tHue646fPFwageaKFRq4TDRTqCD2NErvs4HKdJUUuQnKI5pLWUsf9EJTdfMqCuqzqUKfnmRMrSxVl6oQ7GgffzrbvcA = var1;
      return this;
   }

   public MioType1443 m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(float var1, int var2) {
      this.m$$WfsSXOLVkWOpAHwqIlnnlMZ6YT7r5tuTlWM2SgSLjtSlkkSEmT4iJDupU30J4z1lnWwejvS5Z0Fl48kdwMV83VdCiws0zaaIn = var1;
      return this;
   }

   public MioType1443 m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(float var1, int var2) {
      int var3 = 1883266352;
      int var10002 = (Integer.reverseBytes(var3) ^ var2 - 37) + 43 << 16;
      int var4 = 1883266352;
      int var5 = (var10002 | (Integer.reverseBytes(var4) ^ var2 - 37) + 43 >>> 16) ^ 1421929768;
      int var8 = Integer.reverse(var5) - 37;
      float var7 = var1;
      MioType1443 var6 = this;
      MioType1443 var10000 = var6.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var7, var8);
      int var11 = ((846220127 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var2) & 0xFF);
      float var10 = var1;
      MioType1443 var9 = var10000;
      return var9.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(var10, var11);
   }

   public MioType1443 m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(float var1, int var2) {
      this.m$$nMjMPSZVUMi5dt9LNQtIkxUhXEqbfbdFvaYCiDNbvtTWP2waKGXndiCmqbrE9hUe131yvrg30rZ4SKpyxAaHE6DMJmjo5G0eP = var1;
      return this;
   }

   public MioType1443 m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(boolean var1, int var2) {
      this.m$$baFCG1f07dJ1IV9asuWu8YRt0o3LptlQP7WshJC1V2K9NrSCdqZYUwZRTOYqVGhE4WndUwq3sNVTnUcDTSF0t7no8nhCSBrtK = var1;
      return this;
   }

   public MioType1443 m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB(boolean var1, int var2) {
      this.m$$nFtDT12IM5d6QCrmyVXCHhhzZU4w7y943Acsi4rJQyY3ckXBHdWkMqxL1puZYYFd7zqbJpnJUfES68vgX3Dy8syrjEPXrLbUz = var1;
      return this;
   }

   public MioType1443 m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(boolean var1, int var2) {
      this.m$$HCgPUZBFI095QwCUgBZu709SEhq9GekdL5qJ3zfMexbvHMNbpY8Ysdgl8JpnLMmZiiBz4lyvGu94e3A2G0Ss3NBLfqcCTO0Cr = var1;
      return this;
   }

   public MioType1443 m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(boolean var1, int var2) {
      this.m$$WibX01ziqn4CAXnKKzCIrKbABJZujS4KkkbQNdkyCtXRLIci6NNFgIG9LWuxXyFesr9hqOitZU2W4IJtEZhHBTaxYwnyY1obH = var1;
      return this;
   }

   public MioType1443 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Comparator var1) {
      this.m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn = var1;
      return this;
   }

   public MioType1443 m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Predicate var1) {
      this.m$$uS1p9HsyI8P50NZaGgEZ9UYHM9qxKw8P7OuniBRpvvN3zRD93E37ERxw3yBVq9b1XBunuvZ5uESldHkYCzJcsz5TEeUhAJP18 = var1;
      return this;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         5631545000591941654L,
         1524079226141502929L,
         8704233481298951456L,
         4912216349179241924L,
         1288301473961183393L,
         -6867443015639111222L,
         5793996535603135532L,
         -2418834037156766483L,
         6630297181918291902L,
         2541559407212548203L,
         -6632632261448952549L,
         2636664699095598178L,
         -3183014950502341483L,
         -8354856316940050800L,
         6206488339602594928L,
         -8923039927579199941L,
         -8648360412538794419L,
         993289224680573638L,
         -7508663844178128787L,
         -8194443057425316571L,
         245000711822713072L,
         -8366226588322714818L,
         8724393021717140281L,
         7755813816865378768L,
         -3134680676478634881L,
         9037798094694191950L,
         1934233732893513259L,
         -8813240621692344321L,
         -1732004153110836305L,
         5089024930647900022L,
         82507357247278712L,
         5749776761280597063L,
         -5403029177530590742L,
         6630871885525631767L,
         -3611168866488311147L,
         -5738834626217964603L,
         -4564254223517297131L
      };
      c = var0;
      Integer[] var1 = new Integer[37];
      d = var1;
      long[] var2 = new long[]{3642330828632591042L, 3683161809908690789L};
      e = var2;
      Long[] var3 = new Long[2];
      f = var3;
      Object[] var4 = new Object[]{
         "X\u001fCz\u0017mV\u0016\u0004r\u0010v\u001b\u0017I3=Na<\u001c#FUW0\u0005bMa}*/G&DD<\u0014%\fT\u0002\n\n\\43S/\u0015@0nLK\u0000{*Wd9*[\u0012[o\u0002Yt\r2S\u0003\u0014A\u001aIc,\u0019dMEL\u000f+]7uC\u001e\u0006G)q{0\ts\rKy\u001b\u0019$&nP/\u0015'O",
         "i[az#ci[v&/ls\u0010v8/yta$g~3",
         int.class,
         boolean.class,
         "zc!LSwzc6\u0010_x`(6\u000e_mgYdT\u000b)",
         "dy&\u0016L\u0003jpa\u001eK\u0018'q,_`/~Ym\u0017nZFqMHI+fxY\u001dkT?[l\u0010\\={+\u007f\u000f\u0010\u0002ko`-l)Gzn<g#K+}\u0011g#QXo\u0011D?z}\\<d;LkaCh%X~c:o[;{`-\u00135}LB\u0017B\n=I?6i\t]%M6d",
         long.class,
         "\u0006o\\C5;\u0018gF\fX!\u0001~KPz:\u0003|",
         "8}@KG\u0012&uZ\u0004\u000f\u0012<\u007fBC\u0006\t|ZCD\n\u0013;sX",
         "g\u0010u{MKy\u0018o4,\\g\u0014`n\u0010",
         "q)\u000eo,/z&\u001f M!q-\u001bz",
         "bBm2!ViM|}B[|K",
         float.class,
         "\t\u001cox\u007f&\u0002\u0013~7\u0015%\u0016\u001fu|",
         double.class,
         "!5;\u0011\u0002\u0016/<|\u0019\u0005\rb=1X> |1p*\u0003\u0015\t\b_\f \u001e\"<Q4$\u001b\u0001\u001cQ2;\u001c\u0015b\\\t*3\b\u0001S?\u001a\u001b6>#\u0004/\u001bueOD\u0002\f\u001f=cE\u0019\u001e%8PK=3\u001dd^NX7)>c8=!\n'e>\u0000Lu\u001ao9S:.9#\u0019[\u001a&\u001f'\u0010!",
         "\u0001h1}^S\u0001h&!R\\\u001b#&?RI\u001cRta\n\r",
         "^y_?`ePp\u00187g~\u001dqUvyGKu\u0012\u0000h\u007f]-\u0017>Q2\u0001T:3Y]|F\u001c\u000bC{}_\u0007\u0000OiZL+\u000bz<{vD'aPGn?\u001ce]vV\u001f\u000bDAKM\u0019=<dAO\u001a3BYId<\u0006s=gS\u001b\u0006gE[.49Qn_T\u001b0D8DK\u0003\u0011;",
         "H5it\u0010jC:x;whV1xpL",
         "\u0000wF\"\bE\u000e~\u0001*\u000f^C\u007fLk\nA*!Y:+E_}Z<(F\t[\u0006#\u000fL }%\u001a)~U~#\u0007Yl\u001as9\u0004\riUb y*F\u0017[\"\f#A T\u001bv5[\u0018a&)'C\u000b$\u0001%6p[d\u00059\u0016D\u0015{)\"\u0010D7c\u0006\u00072d\u000f&\u00196\u0012}?z\t\u001c&",
         "\u001e\u001b|*`1\u0000\u0013fe\u00070\u0011\bk?!6",
         "^\u0010\rp.\u001dP\u0019Jx)\u0006\u001d\u0018\u00079\u0016Bi\u0019MH~7gAaD\u001f\u0005p\u0000sD\r!V&Su\u0016KY\u0017{t4\u0007_\u0012q~\u0004\u0015\u0003\u001eUdp%r\u0016M,\u0001DQ3k[+\u0017~;ZZ \nf\u0016I\\4 y\u0003y\\$\u001aP%IO/\u001fR\fKl\u000e%b\"Yk\t\u0001\n<{N\b",
         "fk?@\u000fefk(\u001c\u0003j| (\u0002\u0003\u007f{Q}]Z",
         ";?bur\"00s:\u0015:4,uv0+",
         "5\u001e1^nd+\u0016+\u0011&d1\u001c3V/\u007fq/5Z$x<\u001e3Z",
         "l%\u001fgMZbaK23\u000e,r\u0019T}7l2?5\\4I>??\u0003)E\u0007+Rq\"g;\u0016vW\u001ao\u0017FGL38.(QT(g\u0004J\u007f\n\u0011z`<di\u0014C5\rsUQd\u0001\bp\n\tR\u000fNo\n\u001aJ&=EqP`%9us ]&;Rl(0e.5X\u0016:\u0013?\u000eY\u0012x \u000bjZZb/v4\u000e\u0015|;\u00045\fVj^",
         "/v[90j#3ZlN2/?LSqn'$U/\"e=v0",
         "\"\u0003\u000f\u0018u\u0005*U\fN\u001cYeFS,ZC,\r37'\u00069$_'Dz; &9yg)\u0010\u0000B^\u0000\u000fW!\u0019aw\u0018 )\u000e Ny.(\u0000Cr\u00151.\u001evs\"\nZ\u0000W\u0002):[\u0001!p7W\\<gF\b\u00072%se\u000b\u0014S:qf\u0018W\u00077!{p\u0013!\u0005#Y\u0012\u0018\r~,_'\u0011\n\fb\u00068\u0014cGs]4Q[\u0007{\u0006(j\b\u0017pZ S\u0000As\fI",
         "%\u0003Fz\tEe\u000fJbimZ\u0007iM\bTq\u001c\u0005FT\u0006`?gXVfG\u0018\\g\f\u0007#?_n\u0018\u0007G?\u0002| do!h!\u0016fW2Qw\u0014[\\AR 'RP\u0018wf%EG\u0010e@1DA/\tV-Z^@Zf\u001bQ\"<_A9ypFiG)TT8H%)O~3x\u001cU\\p\u0019Y|T\u0005{\u000f8%\u0006^cD\u0000e\u000e\u0005\u007f\u007f",
         "P_A\u0014'vS\u0017[\u001bZwWZY\r6E\u0003\u0018\bSf\u0012\u0000\u001bG\u0016?`\u0001\u0019\u0004\u0000Z",
         "m<\f)vuej\u000f\u007f\u001f)*y\u001f&N&@\u0013\u001f*.v]7\u001d(DwA\u0019\u0018\t^#koX\u0004\\5i5\u001e5o<I3?3f\u0002<,\\\n[\u001e;:0\u001ef!@d\t3'\u0011M)\n\u000f%2{;\u0019~c\u000ff-\u001f)DqF\u0004\u0007\u0014x16n\u001c zuc/\u0019*b\u0014;1\"Ou5~+\u001d+v}d$`vp-{nX6xvgUZra0c'[p\"&\u0006",
         "{]L\u001bbQ;\\@\u0003\r\u0006!RU\fw\u0000F\b\u0017\u0000f\b:[\u001c\u001a4my\rH\u000eh\u0011*\u0006R\\\rT)VP^5\u0014!\rLe",
         "+#5@Ny#u6\u0016'%lf7\u001bg>1\u0016dYe. s(G{\t9# `\u0017=\u0005\u00062^~\u0003\u000e&\u0015\u001bx~\u000272[\u001c\f\u0010ug_\u0019\u001b;\u0017;`a\"\u001c\t\u0013Gf\u0018{*<h\u001d\u0001\u001a\u0011 \u001a\u001f\u000bx\n\u0002Ix!\f\u0016=Xj~\u0000 \u0006]E#84;dy+q(8&\u001c{z70\u0016[q/3Y\u001fH!=qa_@z!Jc\u001bY<%8b\u0019\u001a*@",
         "W\u0003)C)iQ\\*XYh\u0004K>E#\u007f/U%b$v\r2|\u001e<y\fN/\u0015&+i\ryA2w\u0015^r[`\u0012",
         "DUn\u00037kM\u001cnPP5VIn\u0006,3P$yV;>T\u001au\u0013:k*",
         "\u0011P&zK\u001d\u0011J*~%\u000e\u0017V =^\u0019z\u0011\"&XOBQ*}DtCG,:\u001eL\u0003Ow&%",
         "\\6]_\f\u0011Lm\u0003Wh\r\u0019\u007f y\b*Z1/]R\bdc<\b\u000b:Q\u0014\u0007IT\u000e\u000fo\u000eu$/o\f)o\u0014$\u0005\u001eY\u000e\u000bQ\u00054*r\u000f+Ik8Y\u0017\u0007Jk?V/\u0012q\u0018XH\"\t\u000b6\t\u000e\u0016,m-\u0003P\u00123yn\bk\u0004-\u000477k(4o\b!i/,s8!2\u0002\u0011M-\u0018V\u0001YW\"e\bU\u0016I6\u0017\tWU_S",
         "+\u001a'cY<l\u0010rg0i}]}y\\[-\u0011%#06-_a{B7/\u001cw\u001e",
         "\u0018MJ@so\u0018WFD\u001d|\u001eKL\u0007fk9D]\u0010f\u0006JZ@\u0000&>\nR\u001b\u001c\u001d?\u001cT\\F%\u007f\u0014\u000f@}",
         "5\u0012C\u0005\u007f>r\u0018\u0016\u0001\u0016kcU\u0019\u001fzY3\u0016GG\u001643W\u0005\u001dd51\u0014\u0013x",
         "yO\u0000NCVw\u000bT\u001b=\u00029\u0018\u0013VZ\u001bYl,U\u007f?oi/y\u0007ZLn\u0016Nc\u0016LX\u0016fb\b\u007fX5eC[y~\bnw7nTRvE\fzz\u0006CA\u0019WT\f^\u0000\u001dSHT\u001c@]ilSxE*mOShy\u001c\u007fH\fJS-Q]4\u001dx6(\u000b\u0004\\P\tdy;'W\u001emJ\u0014CTVwEi\u001d\u0000\u0019iQ\u001b\u001c\u0002Z\u007f4\u0000KF\u0005*K\u0019\u001b\u0002\u000e\u0015",
         "I1)_Oc\u001a.l.\u0012*X)m\u00162L=/HW'K0\u0014\u007fiHB\u000e4n\u0016(\\\u000bz\u007fMO?:\u0010)`\ro\u0006\u0016/u\u0007M*\u0000Zp+=\r$y\u0017-M+9mN\u0016y+sIANX0-\u007fhIo\u000b7}\u001f(_\b:rI&h\u000f5Y~KV\u000f%\\IIZ\r-\u0010\u0017I\u007f\u00043}\u0015\u001dm\u0013K)A\u0016{OsiIMgtq-P\u000bc\u0006p/\u0013\u001d\u0006",
         "\\\u0019Q1%:\u0018QA9A4\n\u001b1x\"?\u0018\u0002C6{ \u001dk\u0001+/*\n\u0019Or0/c[R&:8\u0011\u0015\u000b9?Q",
         "\u001aC6'RwNH>rkjXT('\u0011~H64&5?\u0014H& %R\u0012\u0016\t\u0006[w4&:\u000fPu\u001e\u001fk\u0000'0&3\u001b\b\u001at)#*5\u0016r\u00175d-\t_\u000b\u0003\u00103-?\r\u0011%uVh\u001f#6\u000eVND\u001351[1-\u0016\u0006}\u0005m\u0016!6 QE$\u0005\rp\u0019E\u001e\tiL\u0001v\f\u0006)(\u0002>\u0016\tTu\u0004n\tCl5\f5\u0015xnq\u0015s\u0011\nosVet",
         "w:\u0017F 4\u007fl\u0014\u0010Ih0\u007f\"q\u0018R,:+q4c \u00176\u0019\u0019L`,\u0002Drbq>2{\u0010Vd9\u000bKw|&/6\u0019.0w\t=A\u0010Qz3\u001fk'\u007fY0FMq\\s\u0017\u0019{\"iq#\u0000}tWd\tF\u0019/AX\u00165K\u0017mm\u0018Kf\u00006^!:\\s@n\u0002\u001c pb}.@\u00180j&2{\u001ats`6\t\u001bv0vS",
         "^nbYa\u001f\bppZPG]}yS<u\t1 \rj\"^pcX7\u001dW9c\u000bP",
         ",<t~5t~$u9I9.=9Bv\u007f&- >%t<\u007fExt;?#7yvx)F",
         "\u0014w\u001a\u0012E?P?\n\u001a!=A~z[B:Pl\b\u0015\u001b%U\u0005J\bO/Bw\u0004QP*+",
         "\u0012\u0006q\u001fJJ\u0002]/\u0017.VWO\u0010\u0012eQ>>\u0003-Nn\u0018> \fUtE?y6MV\u001a99\u0011iAB=\u0010>\u001e};\u001d\u0014\u0016MY:3\u0012\u0010\u0011Z6'%9a\u000e6Yr\u001eHz\u001f\u0012/\tK}4$qBEm\u001f\u00048K\u0012c\u0012\u0018\rJ\u007fr7<\u001b5qC$^\u00106\u0014t&\u0002yrDJ\u0003\u001d4\u0016G\u0002\u0019\u0012IKAR\u0006Xq\u000bI\t\u001acsOPO\u001e\u0011rM\u0013Y{",
         "+Sq1\u001e{;\b/9zgn\u001a \u001c\u00019\u001fk(\u00123p\tI4>JG#I\u0015\f\u0000I=h58\u001ees{\u000b\u0005\u0000G%\bxc;g\u001fQ+\u001bAY\u001ak48ES&K).5z\u007f\u0006\rf\u0005K>M3\u001c1M~m1#4z,\\,>4@\u0006u\u0005\u0000\u0018LsJ\u0011l\u0019p\u0013ly\\\u0010{:H48\u00133 GIe\u0015c?\rq%\u001d8#6sa\u0004~'DrcGhB",
         "\u001e\u0015M+T\u001c^\u0014A3;KD\u001aT<AAE\u0010,hI\u001f\\\u0019W$W\u001a\u0018\u007f\u0011?Z^LCQ>VF#",
         "k\u001aOL*\u001e{A\u0011DN\u0002.S\u0015\\v\"H6\u0013y77O;(N\tXF\u0005\b_v8X\u0000FN-_;1,\u0018\u0000\u001dk\r*\u001e\u0015\u0017I!<k\u0010;9\u0006\u0018Hw=I \u0005\\.\u0006} Ox!^\\;\u0011N\bYk\u0000\u000bL\u007f8[\u0003\u0006C)6l\u0004\th\u001e[R\u0004\u0019m)Y^\u0006\u0011!$\u001ez\u0001\nE'V`\u000ew\u0018!\u0006\u007fDOX)]c\u007fM\u001c0\u001bg\rL\u001es\r\u0002",
         "hQcSd\u001f`\u0007`\u0005\rC/\u0014cHBkLg3\\D[M\bBqs\u0016O\u0000_Vb\u001cIx}\rOy:^sd6h3IIMwc^z}\u00040aRiPO=]Gqpdme\u007f\u0005d[V\u0017\u007fQBJQMBzmlTyDxEWIHE{mMqcjyJnk\u00192\u0001h5=EmCfGs\u001crF\u000f\fbG~\u00037Lj\u001cb8d\\a@j\u0001l\nb\u0016\u0003",
         "Z\bcYvuR^`\u000f\u001f)\u001dMVEA3\u007f\u0000>\u0000g%},C\u0005U\u001cs\u001aHS\\=A\u0001t\u0001e<X\u001b?\u007f#\u001cN\u0003}tp0o%mGS4\f<U\u0000t\u0012@\u001fkMV+\u0000,Vrap~\u001aCm|4M\u001a>D\u007f\u0010m\u0018sZe2\u007f\u0002jEQ\u001cM\u0006?\u0000b\u0006W\u000eI?u5I\u001fr[v}S\u0010\u000f\u0006p-LZ7FxvPa5\u0002a0T\u00134\u0000\"&1",
         "2Nn`F2>\u000bo58l6\fCgHp_M8tDi-L:7R\f",
         "C&kmyIKph;\u0010\u0015\u0004c<go\u0015Y\u001dCQ\u007f\bj>]5L+o,6:QO\u0012\u0001IZ|*\u0011\u0001aUR\u001fz6M5b/n2It],P\u0003jk]>K-6p)\u000fT%8sn/U\u0000?eL2l>WNo=YuxWj\u0000N\u001dmj( y/XzQMe\u0000:\u000bz\tP1zoyAJ>\u00072\u007f\u0011Ut?rwJIO=6n\fM=<4-\u001a(",
         "\fy\u001a\u0011vaO`\u0002\u0007\u0017oZt\u0004=vwFN\f;pvWv\u0006w+hSt\n\u0017*1Xbk\u001e{p_-\u0014\u0007+4T\u0012"
      };
      g = var4;
      String[] var5 = new String[57];
      var5[2] = "java/lang/Integer";
      var5[3] = "java/lang/Boolean";
      var5[6] = "java/lang/Long";
      var5[12] = "java/lang/Float";
      var5[14] = "java/lang/Double";
      h = var5;
   }
}
