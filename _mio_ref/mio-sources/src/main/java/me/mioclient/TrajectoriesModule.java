package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.WitherSkullEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import org.joml.Vector3f;

public class TrajectoriesModule extends Module {
   private final MioType0070 m$$TjyxZi5ISV1CuApIFceqQnemz0LJtUdmJ1pOzVkqOjTqf2ZWF52dHVFY7Qwhv927KXQGsbRLlZqavXsmS3gscP5NvrF9uTZjK = new MioType0070();
   private MioType0042 m$$w3YrEuWOyncNThdl55yDlsWi0DslYwXooEPIiqkoGwWNbq0XcgT2nx6bs4xNEDgsMFjlyFo2VSgQHNqtN3ESzlvdEGlCdStL1;
   private MioType0042 m$$uR4EGdQbKLAGJXN4BVdy9KQ2QJYP9ua5J5gtjcM74OFpUOUCWH84QejeyfkbsV5fNEw4CyUWv3E5ZisiDUVgORpw8XY2yDcH1;
   private MioType0042 m$$FvZxZL6J4RBDkTIVspAk3zDqELYbBMzmhOk67EcYdTkWBl8e9jxpSqcQbMpSQIbnsnhM6xz4F0iNofZ7uRln3YIggODq7H6AW;
   private MioType0042 m$$jJuKqTFPeTug7iKO8NoNXFWJ6HJb2EhPDSpcqLkTjMv4OxUyfUamkMSePL6FnTtH6Q2mFfX2j3PcY7YqnyskIYjL1HG5yksUt;
   private MioType0042 m$$i45E0UX7aG9m2yMKdWPafzu5BKVNr84CyTAO5qf84cP8rafcX3Vpoc9bkatqXZCLaVQOBEl1f2ZI72t8NFRIL0p41o8Gok8gV;
   private MioType0042 m$$DIfIkOvfzB3oQLnoOHDPsgVD9gJNBQkhxv1qbuEWkbnLulDfULJFznulLoxX4OKP3XUCd3doMkbjkMcYF3L3weXQDkVJGclxL;
   private MioType0042 m$$gpNJYfAQO0ErEKi8yo0b48gaVXpi4KtZDCySLbszSoXDDThAEY99nOO6QbwHRVUaCXNmC8drVnPXzCUH0B54xQ5ObwSsFKPDd;
   protected MioType0042 m$$tKqm31sPVBfz3EgvH80FaSqKiNZMsit7h6U9UjJfHEJZ8dMZqHtw9K4UBJgfpykRmgjTyeXBn17NMjZ0zhoVg6063g8CwGiEr;
   protected MioType0042 m$$EMXIQ58PdLQatyCQlkHNFOMmiKGlnuWihzGBHlKvwm425736Xge1uQzpCyWPfEFrO5ut6Xh0zPvO8PBMedma8Yoh5Jr2xecq7;
   protected MioType0042 m$$yn2DuFfZrqGNFc63PuUxkSYKKIBOx3j5fht5zmnRTVwAIY2GWAqUWgqjylikI9GHpb4niTnmNSZfNpnvIV6b1EpTqQXnL9QXM;
   protected MioType0042 m$$m4Sh0D10RJqIw2T2YBB8iE2PhJkMajiMNzt5tmUUQx4MlmIsVoxiMugR5asHr4cHf2btv6c1M1ReKsDSKgfKPqLsOrW6hh5qX;
   protected MioType0042 m$$7Auxk96Mob6Auzzcxkp75RhPYBpHtU765YMCXlEDx8j69oH6S1rUCXnBlO0CIo743JfS1SZa4vvYW2vRScEgKRr03MnCUIslS;
   protected MioType0042 m$$NXL2NJH9Hk5CS2NwxVp8Vq63SJXDHQnHhtAhna2eVlXrctB36pLFFMknV9OwVlqxX5iDvuJOGBbcBwuCpWu2yiDCn5JWlUGvD;
   private final Map m$$Ejrpc0HD3nEWm7sabw79E5XORGI9lH1zV5C7JFOB8djC9JvzVGYAm2Lh5ylsc3qOfHaRYVJi5m8pAFgGvuZ9iUPYuFTe58Bkw;
   private final MioType0557 m$$fSQoQ6joMBU2XjqsCmcNUAP2eqEnSsaOtPjtJV6v9DmNg89TVKswiDlWzn2XJp3vs2eaUFcxbSKmJCxyTBguk5WPtAFPH95r6;
   private Vec3d m$$7yYmfc6d1f92bz8lKcAFy5PmMCj7cDEAtvVRXNUr7OcEJUHB6CCGjxgEjsmAH7ppBgUphyTkMjdbwMISH5AIwrOnivdOvJIu8;
   private float m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt;
   private static int protectionSeed = 1612834516;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public TrajectoriesModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      TrajectoriesModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$Ejrpc0HD3nEWm7sabw79E5XORGI9lH1zV5C7JFOB8djC9JvzVGYAm2Lh5ylsc3qOfHaRYVJi5m8pAFgGvuZ9iUPYuFTe58Bkw = new HashMap();
      this.m$$fSQoQ6joMBU2XjqsCmcNUAP2eqEnSsaOtPjtJV6v9DmNg89TVKswiDlWzn2XJp3vs2eaUFcxbSKmJCxyTBguk5WPtAFPH95r6 = new MioType0557();
      this.m$$7yYmfc6d1f92bz8lKcAFy5PmMCj7cDEAtvVRXNUr7OcEJUHB6CCGjxgEjsmAH7ppBgUphyTkMjdbwMISH5AIwrOnivdOvJIu8 = Vec3d.ZERO;
      MioType0042 var10000 = this.m$$i45E0UX7aG9m2yMKdWPafzu5BKVNr84CyTAO5qf84cP8rafcX3Vpoc9bkatqXZCLaVQOBEl1f2ZI72t8NFRIL0p41o8Gok8gV;
      Map var2;
      Runnable var4 = (var2 = this.m$$Ejrpc0HD3nEWm7sabw79E5XORGI9lH1zV5C7JFOB8djC9JvzVGYAm2Lh5ylsc3qOfHaRYVJi5m8pAFgGvuZ9iUPYuFTe58Bkw)::clear;
      MioType0042 var3 = var10000;
      var3.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4);
      int var7 = 11325847;
      boolean var6 = false;
      TrajectoriesModule var5 = this;
      var5.setDrawn(var6, var7);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1574 var1) {
      Map var2 = this.m$$Ejrpc0HD3nEWm7sabw79E5XORGI9lH1zV5C7JFOB8djC9JvzVGYAm2Lh5ylsc3qOfHaRYVJi5m8pAFgGvuZ9iUPYuFTe58Bkw;
      var2.clear();
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1257 var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      this.m$$7yYmfc6d1f92bz8lKcAFy5PmMCj7cDEAtvVRXNUr7OcEJUHB6CCGjxgEjsmAH7ppBgUphyTkMjdbwMISH5AIwrOnivdOvJIu8 = ((Entity)var2).getVelocity();
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      int var4 = ((LivingEntity)var3).getItemUseTime();
      this.m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt = BowItem.getPullProgress(var4);
      MioType0042 var5 = this.m$$i45E0UX7aG9m2yMKdWPafzu5BKVNr84CyTAO5qf84cP8rafcX3Vpoc9bkatqXZCLaVQOBEl1f2ZI72t8NFRIL0p41o8Gok8gV;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         Map var7 = this.m$$Ejrpc0HD3nEWm7sabw79E5XORGI9lH1zV5C7JFOB8djC9JvzVGYAm2Lh5ylsc3qOfHaRYVJi5m8pAFgGvuZ9iUPYuFTe58Bkw;
         Set var10000 = var7.keySet();
         Predicate<Integer> lambdaLocal9 = var0 -> {
            ClientWorld var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            Integer var1x = var0;
            int var3x = var1x;
            ClientWorld var2x = var10000x;
            return var2x.getEntityById(var3x) == null;
         };
         Set var8 = var10000;
         var8.removeIf(lambdaLocal9);
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      int var12 = -368287667;
      long var10 = 25L;
      MioType0557 var9 = this.m$$fSQoQ6joMBU2XjqsCmcNUAP2eqEnSsaOtPjtJV6v9DmNg89TVKswiDlWzn2XJp3vs2eaUFcxbSKmJCxyTBguk5WPtAFPH95r6;
      boolean var2 = var9.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var10, var12);
      ClientWorld var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var14 = var13.getEntities();
      Iterator var3 = var14.iterator();

      while (true) {
         Iterator var15 = var3;
         if (!var15.hasNext()) {
            return;
         }

         Iterator var16 = var3;
         Entity var4 = (Entity)var16.next();
         int var19 = -664804664;
         Entity var18 = var4;
         TrajectoriesModule var17 = this;
         if (var17.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var18, var19)) {
            boolean var5 = false;
            TrajectoriesModule.MioType1385 var6 = new TrajectoriesModule.MioType1385();
            if (var4 instanceof ProjectileEntity var7) {
               ProjectileEntity var21 = var7;
               MioType0070 var20 = this.m$$TjyxZi5ISV1CuApIFceqQnemz0LJtUdmJ1pOzVkqOjTqf2ZWF52dHVFY7Qwhv927KXQGsbRLlZqavXsmS3gscP5NvrF9uTZjK;
               if (!var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21)) {
                  continue;
               }

               MioType1208.MioType1212 var22 = var1;
               float var24 = var22.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
               ProjectileEntity var23 = var7;
               Vec3d var26 = ((Entity)var23).getLerpedPos(var24);
               TrajectoriesModule.MioType1385 var25 = var6;
               var25.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var26);
            } else if (var4 instanceof PlayerEntity var8) {
               MioType0070 var10000 = this.m$$TjyxZi5ISV1CuApIFceqQnemz0LJtUdmJ1pOzVkqOjTqf2ZWF52dHVFY7Qwhv927KXQGsbRLlZqavXsmS3gscP5NvrF9uTZjK;
               int var29 = -289277511;
               PlayerEntity var28 = var8;
               TrajectoriesModule var27 = this;
               Hand var31 = var27.m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(var28, var29);
               PlayerEntity var30 = var8;
               ItemStack var10002 = ((LivingEntity)var30).getStackInHand(var31);
               MioType1208.MioType1212 var32 = var1;
               double var39 = var32.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
               boolean var38 = true;
               double var36 = 0.0;
               ItemStack var35 = var10002;
               PlayerEntity var34 = var8;
               MioType0070 var33 = var10000;
               if (!var33.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  (Entity)var34, var35, var36, var38, var39
               )) {
                  continue;
               }

               var5 = true;
            }

            List var63 = Collections.emptyList();
            MioType0042 var41 = this.m$$i45E0UX7aG9m2yMKdWPafzu5BKVNr84CyTAO5qf84cP8rafcX3Vpoc9bkatqXZCLaVQOBEl1f2ZI72t8NFRIL0p41o8Gok8gV;
            Boolean var42 = (Boolean)var41.getValue();
            if (var42) {
               Map var64 = this.m$$Ejrpc0HD3nEWm7sabw79E5XORGI9lH1zV5C7JFOB8djC9JvzVGYAm2Lh5ylsc3qOfHaRYVJi5m8pAFgGvuZ9iUPYuFTe58Bkw;
               Entity var43 = var4;
               int var44 = var43.getId();
               Integer var10001 = var44;
               Function<Integer, List> lambdaLocal47 = var0 -> new ArrayList();
               Integer var46 = var10001;
               Map var45 = var64;
               var63 = ((java.util.List) (java.lang.Object) (var45.computeIfAbsent(var46, lambdaLocal47)));
               if (var2 && var4 instanceof ProjectileEntity) {
                  MioType1208.MioType1212 var48 = var1;
                  float var50 = var48.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
                  Entity var49 = var4;
                  Vec3d var52 = var49.getLerpedPos(var50);
                  List var51 = var63;
                  var51.add(var52);
                  List var53 = var63;
                  if (var53.size() > 100) {
                     List var54 = var63;
                     var54.removeFirst();
                  }
               }
            }

            TrajectoriesModule.MioType1385 var55 = var6;
            var55.m$$SQyCYSG1Mll1krkQZJAimGGnu1yzB5YJgBtqdQWUuL4V4xXN73iiR7GUldyIP1awxpy0slCYwoCWmCe90b9qVRoST8z8eYngn();
            Entity var57 = var4;
            TrajectoriesModule.MioType1385 var56 = var6;
            var56.m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N(var57);
            boolean var61 = var5;
            List var60 = var63;
            MioType1208.MioType1212 var59 = var1;
            TrajectoriesModule.MioType1385 var58 = var6;
            var58.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var59, var60, var61);
            TrajectoriesModule.MioType1385 var62 = var6;
            var62.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
         }
      }
   }

   private Hand m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(PlayerEntity var1, int var2) {
      PlayerEntity var4 = var1;
      ItemStack var5 = ((LivingEntity)var4).getMainHandStack();
      Item var3 = var5.getItem();
      int var8 = (657343728 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
      Item var7 = var3;
      MioType0070 var6 = this.m$$TjyxZi5ISV1CuApIFceqQnemz0LJtUdmJ1pOzVkqOjTqf2ZWF52dHVFY7Qwhv927KXQGsbRLlZqavXsmS3gscP5NvrF9uTZjK;
      return var6.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var7, var8)
         ? Hand.MAIN_HAND
         : Hand.OFF_HAND;
   }

   private boolean m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(Entity var1, int var2) {
      if (var1 instanceof WitherSkullEntity) {
         return false;
      }

      if (var1 instanceof PlayerEntity) {
         MioType0042 var3 = this.m$$FvZxZL6J4RBDkTIVspAk3zDqELYbBMzmhOk67EcYdTkWBl8e9jxpSqcQbMpSQIbnsnhM6xz4F0iNofZ7uRln3YIggODq7H6AW;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            if (var1 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
               MioType0042 var5 = this.m$$uR4EGdQbKLAGJXN4BVdy9KQ2QJYP9ua5J5gtjcM74OFpUOUCWH84QejeyfkbsV5fNEw4CyUWv3E5ZisiDUVgORpw8XY2yDcH1;
               Boolean var6 = (Boolean)var5.getValue();
               if (var6) {
                  return false;
               }
            }

            return true;
         }
      }

      MioType0042 var7 = this.m$$jJuKqTFPeTug7iKO8NoNXFWJ6HJb2EhPDSpcqLkTjMv4OxUyfUamkMSePL6FnTtH6Q2mFfX2j3PcY7YqnyskIYjL1HG5yksUt;
      Boolean var8 = (Boolean)var7.getValue();
      if (!var8) {
         return false;
      }

      if (var1 instanceof EnderPearlEntity) {
         MioType0042 var9 = this.m$$m4Sh0D10RJqIw2T2YBB8iE2PhJkMajiMNzt5tmUUQx4MlmIsVoxiMugR5asHr4cHf2btv6c1M1ReKsDSKgfKPqLsOrW6hh5qX;
         Boolean var10 = (Boolean)var9.getValue();
         return var10;
      }

      if (var1 instanceof ExperienceBottleEntity) {
         MioType0042 var11 = this.m$$7Auxk96Mob6Auzzcxkp75RhPYBpHtU765YMCXlEDx8j69oH6S1rUCXnBlO0CIo743JfS1SZa4vvYW2vRScEgKRr03MnCUIslS;
         Boolean var12 = (Boolean)var11.getValue();
         return var12;
      }

      if (var1 instanceof ProjectileEntity) {
         MioType0042 var13 = this.m$$NXL2NJH9Hk5CS2NwxVp8Vq63SJXDHQnHhtAhna2eVlXrctB36pLFFMknV9OwVlqxX5iDvuJOGBbcBwuCpWu2yiDCn5JWlUGvD;
         Boolean var14 = (Boolean)var13.getValue();
         if (var14) {
            return true;
         }
      }

      return false;
   }

   public Vec3d m$$jN47028bjrKKCP1BhDgXnrE1HCQ3u7qQUtSH7ppA2ejumnpQinyiXGioAuZQ08h79UsXO0QGKsgU5uFXfvF5I1g3SbEiP15Xd(int var1) {
      return this.m$$7yYmfc6d1f92bz8lKcAFy5PmMCj7cDEAtvVRXNUr7OcEJUHB6CCGjxgEjsmAH7ppBgUphyTkMjdbwMISH5AIwrOnivdOvJIu8;
   }

   public float m$$K2gd5SQ2L0HAeO634Wy50kPN4DSzQgmqG4ydu9jm1LKF2P5GnGyWRMq2kGBRfiuCUDyOjjj2U7j6DVLrbJwyz6AXlIU83MMjB(int var1) {
      return this.m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00a9S\u008a<y\u00c3\u0092\u0018\u00da\u00e8\u0002*",
         "Et\u0005\u00c5\u009e\u0001\u00bav\u00cc\u0098\u00b1W\u008b\u008a\u00f9\u00baf`%w\u00ef6_\u008a\u00bd@\u00e1\u00efx@i\u009e\fAhTG\u00a3k\u00fe&\u00865g"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -7642540604333313518L,
         8519915670803227129L,
         3898478145606419122L,
         4915012105497638182L,
         -6322827896931353408L,
         -124861248158054584L,
         -4907045688667235203L,
         7398424231277178387L,
         -7956092117646369466L,
         652956008040475805L,
         -5636199806976874664L,
         3738671479043080938L,
         -739525297200064260L,
         4202712813766318381L,
         -6840090706067141471L
      };
      g = var2;
      Integer[] var3 = new Integer[15];
      h = var3;
      long[] var4 = new long[]{
         860713526560851748L, -1430048359365267592L, 4882230325284073231L, 6835241128148433357L, -1218496705975808593L, 3826044995882516018L
      };
      i = var4;
      Long[] var5 = new Long[6];
      j = var5;
      Object[] var6 = new Object[]{
         "wU\u0019&\t.|Z\bin,iQ\b\"U",
         int.class,
         "\u0001bP\u0014CD\u0001bGHOK\u001b)GVO^\u001cX\u0012\t\u0016",
         "\u001f\u0001\u0005G|T\u001f\u0001\u0012\u001bp[\u0005J\u0012\u0005pN\u0002;@[(\n",
         "? tQ$\u00074/e\u001eH\u0004:-gQd",
         boolean.class,
         "\u0004nY3E(\ng\u001e;B3GfSz\u001c\u0010'Q\u0003\u0004\u001f&,aN)\u001f~[9\u001f5`=\u0003{#\u0010z(ZN?\u0019d7\u001bl\u0004\u0010_.\u0010F;=E\n3{\u001c+v)QcG-\u0018/-gE\u000fM\u0012\u001d_1jm,&h\u0013.ju3X/\u001bt\u0017 SN\u0018e\f&3A9]?\u0004d\u0010\u0017H",
         "C?$@_DH05\u000f>JC;1U",
         "-\rAA1\u0016&\u0002P\u000eM\u000f)\u0002VBs\u001f",
         void.class,
         "ENF>.\u0018KG\u00016)\u0003\u0006FLw\u0006'\u001b\u001a*\u0015/\u0015z\u0013&\u0016w\u0014F|\u0011;)D]\u0012\u001c\u001f\u0010\u0014dG\n\u0001#\u001b\u001dC#e=9FG\f+s#kD\n!rAcD\u00107)\u001c`f&\u0001)\u0002\u0010\u001e\u00194\rBK`_\u0003rGYx_\u0019\u0004\u0007\u0010j\u0007\u0012\u0015\u0004p_\u0005\u0010\"C\u001fGP\u0005\u001f",
         "\rl\u000eFn\t\u0013d\u0014\t\u000f\u001e\rh\u001bS3",
         ":\"^:>\t4+\u001929\u0012y*Ts\u0012% \u0002\u0015;\u001cP\u0018*5d;!8#!1\u0019^a\u0000\u0014<.7%p\u0007#b\b54\u0018\u0001\u001e#\u0019!\u0016\u0010\u0015)\u0015p\u0005=\u0015)\u000f\u0003\u0017=65$&$\u0010\u00161\u00120\u0019o\u001a/\u0006%\u001b\u0016\u001dQe \u0018\u0001a?#\u0017:;0\u0000c\u0012G\u001a\u001b\u0003\u0003~5\u001a\u0016",
         "bec\u000f#\u0015|my@@\u0001x",
         "\u0016S\u0010k\u001ap\u0018ZWc\u001dkU[\u001a\"Bi)YH@\u001fIHxQ3EF7cXN\u001aN#\u0004\u000ee\u001bm\u0015OZRBQ1soTEu\u0015TdE>e*xGC\tu2}z68K\u000eLfc\u0002/\u0010n\tbE+\u001frFu\u0019G\u0017\u0003kh\n}\rcSJ=m\u001a_\b2D[9_j4\u001c",
         "{' \u0019'\u0007{'7E+\bal7[+\u001df\u001de\u0000s\\",
         "+\\R\u0011\u001e|+\\EM\u0012s1\u0017ES\u0012f6f\u0017\tF\"",
         "\u001a'`YX.\u001a'w\u0005T!\u0000lw\u001bT4\u0007\u001d%@\f~",
         long.class,
         "R@{\u0001\u0001YR@l]\rVH\u000blC\rCOz8\u001bZ",
         "\u00022M?\u001d%\u00022Zc\u0011*\u0018yZ}\u0011?\u001f\b\u000b%C",
         "sS\u0013\u001dx\u0018m[\tR\u0005\bm",
         "\u0017.\u0013Bxp\t&\t\r0p\u0013,\u0011J9kS\u001f\u0017F2l\u001e.\u0011F",
         "<K?F\u0013Y<K(\u001a\u001fV&\u0000(\u0004\u001fC!qz_K\u0003",
         float.class,
         ">(1j4\f0!vb3\u0017} ;#3Tj{ga>3e\u0003S]$Sf\tesl\u000f\u000b$YUe\u00107\u0006Q6\u0005Z1.z0m\u0007&/Ljo\u00192uj4\u000bV8\u001aq^)\u0014!\u001cE6%R6 k`k&k\u0017^Sk\"\u001f\u0000Yi:\u0013\u001b:vF\u0010T`}{a$\u0000$~eT5G>i;S\u0015:0\u0017*i\t\r:%tf5\n&\u000bFV0'!\u0019y38\u0016a\t\\V)'==~w*\"\u0010*Rvn\n'8E7(R$.E>\n\u000e\u001e\u000eFMm0'zjn\n\u00016\u0002L~\f;\u0002\u001frI>\b\t>Rh\f\u0017\u0000+itjT\u001d\u000fvJ",
         "s/>L[Xs/)\u0010WWid)\u000eWBn\u0015{P\u0000\t",
         ":\u001e\u0007'7($\u0016\u001dhP)5\r\u00102v/",
         "xj4/H$fb.`*8a\u007f",
         "(L0CcU&EwKdNkD:\nbx\u001c\u001cFblB=HHMBT<Jt\u001fLo,jy\\al\u0016\u0019K\u0016}\f\u001fODen\u000f?_{Bcn!GoYhv1p}Ti\u000e\u000bAY\u001a<|\u0002f'f{C\u0010MPesR?MY^flu~&AnI\u0014zW{H\u000b\u0015l(Mc",
         "on;7J]qf!x\u0002]kl9?\u000bF+I88\u0007\\l`#",
         double.class,
         "`yg:\u001a>`ypf\u00161z2px\u0016$}C\"\"@a",
         "=\bq\u0007mw6\u0007`H\no2\u001bf\u0004/~",
         "Ld-hBaBmj`Ez\u000fl'!E9\u00187{cH^\u0017OO_R>\u0014Eyq\u001abyhEW\u0013}EJM4s7Cbf2\u001bjTcPh\u0019t@9v6};JVm\\_ySPY4S?Dlwb\u001dK\u0019[BQ\u001dOmLEkL~ivjDf9\u00121gcRmV2yVC",
         "\u000f-u\u001aNm\u0011%oU#w\t f\u0018\u0014q\n\"p",
         "v\u0001]\u0002\"lx\b\u001a\n%w5\tWK\u0001[V#!+\u001fNz-\u00178\u007ftm0\u00065\u0011p/5\u00168sRO\u00039\u0018\u0000vy\u0014\u0004^\u0013ux\u0017\u00046y@sV5)=B}\u001c4.8eZ\u0013EY\tAB-\u0007\u001dx;o.*\u0006*JP1&+\tL_=2\u0001\u001eiQ\u0000\u0004:}@_VA\u001f\u0005",
         "I\u000bf\rp8G\u0002!\u0005w#\n\u0003lDq\u0015}[\u0010,\u007f/\\\u000f\u001e\u0003Q9]\r\"Q_\u0002M-/\u0012r\u0001w^\u001dXna~\b\u0012+}b^\u0018-\fp\u0003@\u00009\u0017{\u001bP7+\u001azcj\u0006\u000fT/\u0011c!q(h.q\n\u0006+`?^\n\u000f\u0010u\u0001\u00149p\u000f}$u=\u00015[ft+~\u0003psIJl\u0018,\u0006lZ\u0004Sq9A\u0017q\u0011|\u0006C::\nN\u0018]\n\u0002.R o-\u0018*P0q\u0017p0P\u0019l*8\n(\u000eh^\u001aWH.v\u0007<%C6\u001679-Jnn:{XugM\u0003<To%I\\z$u\u0018F:1Yw\u0016p;y\nj2\u0010*\u000f\u0013",
         "~$t\u0007E+{8u\u001f|~2m\u001f#\rPO\u001a\u000bC9\u007fzx'\u0000\u001fBL\u0003\r\u001b\u0019TQ'9C\riT|\u00158\u0013Qb8(##Fc\u0005x$@kN\u0007{A\u001dzD~\u000b'\u0018wo\u0000\u001cC\u0015dn95B\u0007\u007fU\u0010;\u001d7D{\n)KDq/8\u001a \u001b@Bq6J\u0011Jx.\"zBec.5\u0007\fbsqD",
         "G?\u0019^H\u001c\u0014?\u001d,\u0015\u0005\u0005\u0013\u0011H\t\u000ey3\u0014UD\u0000\u0010w\u001c^t",
         "W\u000bA\u007f?t\u0004\u000bE\r}b\r\u0004MJm\u000b\u0017\u0015Y=`bS\u001dR\r=y\b\u000b\u001crny\fy",
         "3\\4<ItiJ7zqw#\u001c.u\u0016nCh\u0011v3Jum\u0012ZK/Vj+m/cV\\+E.}e\\\bF\u000f.cz5M;BtPoU\ty`~;`\rlMP1}LhILi?\f(shn[\t_wKnK5ieL1i\u001fXKY\t>4C2\u000f9\u007f\u001c|~}\u0006\u0004O)tUi8\r#5HT:\u000fo`A)t\b\u007f?0",
         "SK\u0012\u0013:mYLCNV2T[\u001fE:\u0000\u0004\u0016N\u0012V6\u0000B\u0006Hg/YF\u001a\"<)_\u0016@\u001f+4[J\u007f",
         "9x|LC6&(qC'76bj.\u001a?>p}TD!\".\u0016",
         "w{CO\u0016Tmq@Kv@tx\u00160\bWl:\u0018YL_g\n",
         "\u0006\u000bbxEA\u0004\u0004'&'\u001eID!\u0018CE.Y7\u0006w\u001c\u001cT2(l\u0018\u0001$a\u0004m7\u00152#,\u001d\u0006'\n9zZ\u0006?2m:\u001f\u0007]\u0004\u0001\u0000E$\u0000\u0006m|`\u001b$\u0015%\rN?:V&/M'=(\u0012~h;\u00078\u0011\u0018hJ:\u0004l\"\u007f\u0005\u0005W\u0015 LC7\u0011\u001f~M\u0010\bV;AH\u001d\u0002\u0019#>J\u0018\u0007\t\\",
         "w(\u0011yM\u0015jyF?=Av5JgQs%q\u00160=Zw0\u001acT\u001e\u007f;*",
         "x<]\u000b\u001e\u0004~0SC%\n/pMVI8y4\u001c\f\u001do-jJ@Z\u0010/oOP%\u0002/4DUU\u001e{~\u00121",
         "V\u001eB8p@L\u0014A<\u0010FX\u0003zz~JV\u0004\u0000$`V\boA8pC\t\f\u00047-U4",
         "$1P5y\b{8\u0005s\u0017L'l\fszw$\t\u0005<xKs1\r2v_J2\u0014m{\u000b)w\u001b0m6",
         "3\u00075OS-f\u00007[?;e\u000f(TC=C\u0004\u0019CD=d\u0016P\u0014Q5`\u0001*JO)>j4\u0013S\"8QkGFn\u0002W>L];x\t P\u0003P",
         "n>)\\E\u001a7>bY}\u001d+*\u000fz,\u0013U;5f\u001b\u0019ge:Z\u001c\u0005IW\n_1\u0002[hoW\u0000BKM\nF1\u001e\u007fo+E43hC*\u0001\u001c\u0004zTkGD\u0007lTbe\u0018=LW\u0011\u0002&\u00048{2e\u0017\u0015@]\"c-!]c\u0015Q\u001e*|C4c\u0001#ix(\u0005B>Mg\u0016:GHw<hQADytSP\u0003\u001e69nG\u001e\u001aj\u00066\u0000\u0010Fk88P\u0002\u0006\u0007=,Z\u0011Edx#\u0007\u0007xb<>\u0004\u0011Fll,D}Cxf?\u0007\u001e\u0006w;):",
         "q\u000fM3c](\u000f\u00066[Z4\u001bk\u0015\nTJ\nQ\t=^xT^5:BVfn0\u0017EDY\u000b8&\u0005T|n)\u0017Y`^O*\u0012twrNn:Cee\u000f(b@se\u0006\n>zSfum\u0000C'JV\n1R_lF\f\u000bfBRq>8mcrP\f'dvILjdyRVrU>D\u007f\u0006U6#MuR7n$_t\nT++\u0002b7",
         "C\u0003V9ckE\u000fXqXe\u0014OFd4WD\r\u001c3X~\u0015J\u0016`1:\u001dA&",
         "HD:0\u0007\u0006\u0002]w87:<AT\u0019V\u0003\u0017Z8\u0012\nQ\u0006yZ\f\b1!^a3RPEyb:FP!y?(~3\tgUuH11tl#J\f:\u0007oty\u00056^J2{\u0012!VX\u0014o\u0013'i4\u0002s\r8\u0006g2E\u0006Dzb\u0015g.\u0016\u0000T\u0013w\u00032~uqw\u0018\u0018uEH\\\u0017\u0017\u0004k2NU\u0011Z\u00056[\u0011HZlrS\u001ax",
         "  \u0013we]%<\u0012o\\\blidla\u0011-5Zh\u000e1%\u0007ZF=V%4\u001eFd'}\u000bs:\u000e\u000b\u000f\u001bDz'6\u000b\u001d\u001dT\u001b\u0002{$as'$#&ea\u0017\t.\u001eQV#S;\fFQ +/\u001a\u001c`\u001eT\u001euiX9\u001c~!lO\u0013\u001d9>~x3S~\bx`\u0012\u0002y~e\nf]0\u007f\u0018a`Q>7#4\"\u0010/4^z%\u0000pE",
         "?\u0013}\u0015\u0015\t~\u0015|\u001bz\u0013m\fq\b\u0000\u0004F\u0012j/\u0007\rdu1\u0007\u001f\u000bk\u000fo\u0019\u0003U\u0000Hb\f\u0018\u0002z\u0016|\u0010Fi",
         "u\u0016[Kp6pI\u001eI\u001f8oF\\\u001ac>i+D\u0019u;wL[Ix4\u0013",
         "v\u0018=F>V#\u00120PWYtT1F;k&\u0017k\u001bWBuQaB>\u0006}ZQN1[hW.L4^x(",
         "Uve2[aO|f6;tZb:3V@V}&1;3Yb?&AmG~aM",
         "\\\u0002v.1H\t\u0005t:]V\u0000\u001eH%!5\u0003W(p3\u000b\\^}6]",
         "I+#x\u0015l\u0013= >-e\u0018;\u001d)Iw\u0018G~.Hh\u001e= 0T6u",
         "\u0010,b_\tl\u00112`\u0006b0Z\u007f\u0005o\u000e\u0011)\u001c VXe4\u001e&y)\f\u00071<|X\u0016$* s=\u00159l\bV\u001el1n8Y-6On\u0012v_\r\u0004)+\u0005$mL7 EY:3#\u0001o\u001fd/\u0012\u000b_\u001b%Mj\u0006^\u0001,\u000f\u0011\u001bv:79+\u0010s_\u0017=<\t@\t\u0011=/\u0016=\b9\u001bb5\u0007\u0002>J?YC\u000e,F00\u0007\u0006'v2`X\u001b?G+9\\\u0007U",
         "J8U\u0012m:Wi\u0002T\u001dnK%\u000e\fq\\\u001fiQZ-\u000bK4V\u0002y{W`\u001cT\u001d",
         "?&m\n\"Iout\u0005\u0012\u001ec*`V{\u0012Z$`F\u007ft?2dW/\u0017z=9A\u0012",
         "]LqH3T\bXh\u001aAI\u000f^]X(M\u0004\"*]!^_AoR|Hb\\}[qQ\u000b\u0018uPA\f\u001c_~S<B\u001bO!\"",
         "MAX\b\bEQB\u0019\u001a5XOTU\u0002qTQP)\u0011D\rULF\u000bN\u000eQ,",
         "7+C}alu(\tcQuc)\u0013u=G7eJ+k\u0010hh\u000e*>\u007fm7K(Q",
         "s\r8y\u000b1n\u00042-i7{\n?/\u0005\u0005-NnuQRy\u001089\u0016-{\u0015=)i?{N6,\u0019#/\u0004`H",
         "\bTHj\u001fQ\rHIr&\u0004D\u001d\u001e(K#1C$&z\u0003\tOI(iQ(|\u0001o\u00191\u0003{6xy\n(u\u0018tx;\u0003IE[X\u0003Ru(p@[TZ4i{&QH(v\u0017\u0010\u000e_\u0012y{1\u0002\u000b\"Z\\[6~\u0019,\u001cX0Q\u0017'\u0016:9AIYI$+\u000b\u0001M\u001b-4]9\u0017\u0018\u001f\u0015^\tjV\u0018\u0005\u0001x",
         "UzU\u00198S\fz\u001e\u001c\u0000T\u0010n^$jO|&]!ion\u0010\u0017\u000fE\br\u0019S\u0018qS]\u0004i2Z]\u00049PC8KA%\u00119A\u000b\u0007%}9j\f\u007f0]<zSM\u0019h\u000f;\fV\u001aF\u0012DhC&W\u001b\u007fsa<^>COw>w\u0007i\f\\(` \\@{\u000eQ$:\tb>u\u007fiL\r#@\u0014eQGy/\u0001lH\f!FEdC<yP\u001fl\f_<_Bz1",
         "8RN\u0019\u001d\t*\u0002\tY,]l\u0012h\u0005gZ\u0005c{:Le#cX\u001bW\u007f~b\u0001!O]!dA\u0006kJy`h)\u001cv\u0000@l\u0001OR\u0001nj\u0007\u0013Q\rz].c\u0005\r\u0004\n\tJq$OW\u001eIv\u000fy\tUGf$Y@\\\u0010h)Eu]}y\fac\"sH\u001f\u0003h!\u0016\u007f\u001d_\u0001eGG/\u0003_\u001fU\u0005)]1\u001b@Ap]X_HJ@\u0005N\u0005@\u0005#@AXV8",
         "2NE(P>-\u001eH'499_i'D%P\u001fP*Xd3Z_wNY",
         "\u00057d\u001cY1O.)\u0014i9N/\u0006\u00196\u0019Hv\u0003.5\u0006v#<)\u0007\u0003d75\u001d5\u0013i\u0016:8\u001b\u0006\\\r\u0001<*\u0007\f\u0005>U\u0005<x \":\u000b?\n-`%6\u0000\r\rd.4<Qr0\"\u0007\u000fn&g<T$\u007f4%\u0016Pc{!\u001f)\r\u0010O7\u0004\u0016\u00055t\u0011\u0015)\u0013%N.)dT1P(0\u001e\n/Lv[Z\u0017\"Z;&\u0014\u00102\u0005J",
         "\u007f\t\u0004!\u001bSz\u0015\u00059\"\u00063@[\u0004l\u001fGW\u000b?O\u001fM*X8z\u001cb!\u007f\u001fi\u0005[\\\f7`\u000eR4i,r\ne\u000fU\r\u0013\u000e%\u0002H8YYB,l\u0001P\" \u0000p<\u001d.X\\\u0005\u0013G2@\u0013H\u001eb.`\u000b\f s\b!/R\u0007p-v!q>r%t2\f.x\f%6s\\O\u000e'\u0005P,SZmS4b\\\u001ep\u001dI,[\u000e/l",
         "`_\u001ad\f/jXK9`pgO\u00172\fB4\u000bKj`\u007ftUFj]hiQ\u001aU",
         "J5Rqjm\b6\u0018oZt\u001e7\u0002y6FCw\\/Zo\u001f2R}3+\u00179b$jaIp\t\"fo\u0001K",
         "X-$\u001cCZ]1%\u0004z\u000f\u0014dH!+\u0001jur=\u001c\u000bX+}\u0001\u001b\u0017v\u0019M\u00046\u0010d&(\f\u0007Pt\u0003M\u001d6\f@!l\u001e3!W\rmZ\u001b\u0016E\u001a,\u001cC\u0015S\u001a%>\u001f/s\u0019VY!\u0016\u00075u>\u0010\u0007\u007f\u0013e8*3b-R\n\u00198C\rs8\u00061V6o^E,r)Qa\u0002\u0012\u0004!*\u0018\u0006\u0014\u0005s\u0014\u0003\u000bRG({\u0019\u0001QCH/\u001e\u001a\u0006\u0005+j\u0011G\u00108vj\u001c\u0015\u001bE8m\fJj",
         ">\u001c,uw[?\u0002.,\u001c\u0007tOmm@:!ZzXy\u000f29e&,\b*&\\Oa9\u0001\u0003zx\\?f,S]^\u0003\u0001&MH\\>e\u0012]Np35\u0011tj]\f\"(Pxl\u0002\u0005=m^Q#92VsZ&*$SFA$>\fMZ 32\u000exrx\u0006\u0017\u001cZX{\f\b_U\u0017&R(Y,| ^&\u0011\u0017ip\u001bh\u0000~-x\u0010XXhwp_;\u001dg*fb",
         ".%bVk\u001f{\"`B\u0007\t{%nJ\u0007\\a5hAz\u0012f%70",
         "AYs;\u001bWVDwg$\u000fF[umH=\u0014\u0016-;$\u0003V\u0016teO\u000fK\\.\n"
      };
      m = var6;
      String[] var7 = new String[81];
      var7[1] = "java/lang/Integer";
      var7[5] = "java/lang/Boolean";
      var7[9] = "java/lang/Void";
      var7[18] = "java/lang/Long";
      var7[24] = "java/lang/Float";
      var7[31] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Trajectories";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Draws trajectories for projectiles and bows.";
   }

   private class MioType1385 {
      private final List m$$x3FcDhqPPHF5j2mluFfRnlT35rb8CcuoylHELGuWhCApLO6rrveb5cE5Vvq3c0wNPuExOlylT3Xl58iMSMHPd4e0EvQG7X0jh = new ArrayList();
      private boolean m$$hb5LvT41qdy46CwnhCKqqGdpiRZsaJmg5gKzuDQSYipeBdZxjZAz76xgXNUTWrxPlBnejIbad4BxAnKxRXVfptYRGpmbfStkm;
      private Vec3d m$$nJ8AHIe2oD1nS6K4KCJ5pPAePAYZ0XG7RtO2chE8lckrR7VcTdKyOf1q9gZMyxCy44ngeIjQ9EFSjbzbpyRDXIrMqqUULqMCz;
      private Direction m$$HyUIIFpbxu9p1u9RlWWyNenpFjdOK9otRsun7h0HC48D2zc9pFVeo1np3kZV1BkFsqpMBBsqFTYP4fyL5Q7GDw6w38cAhHkwb;
      private Entity m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q;
      private Entity m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;

      public void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI() {
         List var1 = this.m$$x3FcDhqPPHF5j2mluFfRnlT35rb8CcuoylHELGuWhCApLO6rrveb5cE5Vvq3c0wNPuExOlylT3Xl58iMSMHPd4e0EvQG7X0jh;
         var1.clear();
         this.m$$hb5LvT41qdy46CwnhCKqqGdpiRZsaJmg5gKzuDQSYipeBdZxjZAz76xgXNUTWrxPlBnejIbad4BxAnKxRXVfptYRGpmbfStkm = false;
         this.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q = null;
      }

      public void m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N(Entity var1) {
         this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c = var1;
      }

      public void m$$SQyCYSG1Mll1krkQZJAimGGnu1yzB5YJgBtqdQWUuL4V4xXN73iiR7GUldyIP1awxpy0slCYwoCWmCe90b9qVRoST8z8eYngn() {
         TrajectoriesModule.MioType1385 var3 = this;
         var3.m$$liroBwGT5hMzHCAPuZk5BgwT3CQrenMAK01xkJPP63HidLrTkuKfMsVojuQII8Qn8QdXGfgJkzfaqwiPd7dtc7NBj2eTudJqH();

         for (int var1 = 0; var1 < 2000; var1++) {
            int var5 = -491984496;
            MioType0070 var4 = TrajectoriesModule.this.m$$TjyxZi5ISV1CuApIFceqQnemz0LJtUdmJ1pOzVkqOjTqf2ZWF52dHVFY7Qwhv927KXQGsbRLlZqavXsmS3gscP5NvrF9uTZjK;
            HitResult var2 = var4.m$$GJxBmAqTOeTXfqs1tlDRpUlFxcW5uMEz8pr9hHGwh5NDNk029jVI20pbMzv86AyewODKcWQnRoQZ2Y9cQqQLDyong1JylTjbU(var5);
            if (var2 != null) {
               HitResult var7 = var2;
               TrajectoriesModule.MioType1385 var6 = this;
               var6.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var7);
               break;
            }

            TrajectoriesModule.MioType1385 var8 = this;
            var8.m$$liroBwGT5hMzHCAPuZk5BgwT3CQrenMAK01xkJPP63HidLrTkuKfMsVojuQII8Qn8QdXGfgJkzfaqwiPd7dtc7NBj2eTudJqH();
         }
      }

      private void m$$liroBwGT5hMzHCAPuZk5BgwT3CQrenMAK01xkJPP63HidLrTkuKfMsVojuQII8Qn8QdXGfgJkzfaqwiPd7dtc7NBj2eTudJqH() {
         Vec3d var2 = new Vec3d(
            TrajectoriesModule.this.m$$TjyxZi5ISV1CuApIFceqQnemz0LJtUdmJ1pOzVkqOjTqf2ZWF52dHVFY7Qwhv927KXQGsbRLlZqavXsmS3gscP5NvrF9uTZjK
               .m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0
               .x,
            TrajectoriesModule.this.m$$TjyxZi5ISV1CuApIFceqQnemz0LJtUdmJ1pOzVkqOjTqf2ZWF52dHVFY7Qwhv927KXQGsbRLlZqavXsmS3gscP5NvrF9uTZjK
               .m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0
               .y,
            TrajectoriesModule.this.m$$TjyxZi5ISV1CuApIFceqQnemz0LJtUdmJ1pOzVkqOjTqf2ZWF52dHVFY7Qwhv927KXQGsbRLlZqavXsmS3gscP5NvrF9uTZjK
               .m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0
               .z
         );
         TrajectoriesModule.MioType1385 var1 = this;
         var1.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var2);
      }

      private void m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(Vec3d var1) {
         Vec3d var3 = var1;
         List var2 = this.m$$x3FcDhqPPHF5j2mluFfRnlT35rb8CcuoylHELGuWhCApLO6rrveb5cE5Vvq3c0wNPuExOlylT3Xl58iMSMHPd4e0EvQG7X0jh;
         var2.add(var3);
      }

      private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(HitResult var1) {
         HitResult var3 = var1;
         if (var3.getType() == Type.BLOCK) {
            BlockHitResult var2 = (BlockHitResult)var1;
            this.m$$hb5LvT41qdy46CwnhCKqqGdpiRZsaJmg5gKzuDQSYipeBdZxjZAz76xgXNUTWrxPlBnejIbad4BxAnKxRXVfptYRGpmbfStkm = true;
            BlockHitResult var4 = var2;
            this.m$$nJ8AHIe2oD1nS6K4KCJ5pPAePAYZ0XG7RtO2chE8lckrR7VcTdKyOf1q9gZMyxCy44ngeIjQ9EFSjbzbpyRDXIrMqqUULqMCz = ((HitResult)var4).getPos();
            BlockHitResult var5 = var2;
            this.m$$HyUIIFpbxu9p1u9RlWWyNenpFjdOK9otRsun7h0HC48D2zc9pFVeo1np3kZV1BkFsqpMBBsqFTYP4fyL5Q7GDw6w38cAhHkwb = var5.getSide();
            List var10000 = this.m$$x3FcDhqPPHF5j2mluFfRnlT35rb8CcuoylHELGuWhCApLO6rrveb5cE5Vvq3c0wNPuExOlylT3Xl58iMSMHPd4e0EvQG7X0jh;
            HitResult var6 = var1;
            Vec3d var8 = var6.getPos();
            List var7 = var10000;
            var7.add(var8);
         } else {
            HitResult var9 = var1;
            if (var9.getType() == Type.ENTITY) {
               EntityHitResult var10 = (EntityHitResult)var1;
               this.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q = var10.getEntity();
               if (this.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q
                  == MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
                  this.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q = null;
               }
            }
         }
      }

      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MioType1208.MioType1212 var1, List var2, boolean var3
      ) {
         if (var3) {
            MioType1208.MioType1212 var7 = var1;
            MatrixStack var8 = var7.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            var8.pop();
            MioType1208.MioType1212 var9 = var1;
            MatrixStack var10 = var9.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            var10.push();
            MioType1208.MioType1212 var11 = var1;
            MatrixStack var10000 = var11.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            MioType1208.MioType1212 var12 = var1;
            MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var10000, var12.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o()
            );
            MioType1208.MioType1212 var13 = var1;
            MioType0910.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
               var13.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7()
            );
         }

         boolean var18 = var3;
         Object var17 = null;
         List var16 = var2;
         MioType1208.MioType1212 var15 = var1;
         TrajectoriesModule.MioType1385 var14 = this;
         Vec3d var4 = var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var15, var16, (Vec3d)var17, var18
         );
         boolean var23 = var3;
         Vec3d var22 = var4;
         List var21 = this.m$$x3FcDhqPPHF5j2mluFfRnlT35rb8CcuoylHELGuWhCApLO6rrveb5cE5Vvq3c0wNPuExOlylT3Xl58iMSMHPd4e0EvQG7X0jh;
         MioType1208.MioType1212 var20 = var1;
         TrajectoriesModule.MioType1385 var19 = this;
         var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21, var22, var23);
         if (this.m$$hb5LvT41qdy46CwnhCKqqGdpiRZsaJmg5gKzuDQSYipeBdZxjZAz76xgXNUTWrxPlBnejIbad4BxAnKxRXVfptYRGpmbfStkm) {
            MioType1208.MioType1212 var24 = var1;
            MatrixStack var25 = var24.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            Entry var5 = var25.peek();
            Vec3d var42 = this.m$$nJ8AHIe2oD1nS6K4KCJ5pPAePAYZ0XG7RtO2chE8lckrR7VcTdKyOf1q9gZMyxCy44ngeIjQ9EFSjbzbpyRDXIrMqqUULqMCz;
            MinecraftClient var26 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Camera var27 = var26.getEntityRenderDispatcher().camera;
            Vec3d var29 = var27.getCameraPos();
            Vec3d var28 = var42;
            Vec3d var6 = var28.subtract(var29);
            Direction var30 = this.m$$HyUIIFpbxu9p1u9RlWWyNenpFjdOK9otRsun7h0HC48D2zc9pFVeo1np3kZV1BkFsqpMBBsqFTYP4fyL5Q7GDw6w38cAhHkwb;
            Axis var43 = var30.getAxis();
            int var31 = 1048576000;
            MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var43,
               0.25F,
               32,
               (var3x, var4x) -> {
                  MioType0042 var6x = TrajectoriesModule.this.m$$DIfIkOvfzB3oQLnoOHDPsgVD9gJNBQkhxv1qbuEWkbnLulDfULJFznulLoxX4OKP3XUCd3doMkbjkMcYF3L3weXQDkVJGclxL;
                  Color var7x = (Color)var6x.getValue();
                  int var9x = var7x.hashCode();
                  byte var8x = 60;
                  int var5x = ColorHelper.withAlpha(var8x, var9x);
                  float var10001x = (float)var6.x;
                  float var10002 = (float)var6.y;
                  float var13x = (float)var6.z;
                  float var12x = var10002;
                  float var11x = var10001x;
                  Vector3f var10x = var3x;
                  var10x.add(var11x, var12x, var13x);
                  var10001x = (float)var6.x;
                  var10002 = (float)var6.y;
                  float var17x = (float)var6.z;
                  float var16x = var10002;
                  float var15x = var10001x;
                  Vector3f var14x = var4x;
                  var14x.add(var15x, var16x, var17x);
                  MioType0138 var10000x = MioType1103.m$$oYiqlIb8gn5r0oJ97rFxEVmnoRIKJrTt5wZB84nwCsLwYOzLvqOk3YsEmXhj7Yvp8cvywRaPgaZkyVkW27eo4Hmr5teY38mJS();
                  var10002 = (float)var6.x;
                  float var10003 = (float)var6.y;
                  float var22x = (float)var6.z;
                  float var21x = var10003;
                  float var20x = var10002;
                  Entry var19x = var5;
                  MioType0138 var18x = var10000x;
                  net.minecraft.client.render.VertexConsumer var10000xResult23 = var18x.vertex(var19x, var20x, var21x, var22x);
                  int var24x = var5x;
                  VertexConsumer var23x = var10000xResult23;
                  var23x.color(var24x);
                  var10000x = MioType1103.m$$oYiqlIb8gn5r0oJ97rFxEVmnoRIKJrTt5wZB84nwCsLwYOzLvqOk3YsEmXhj7Yvp8cvywRaPgaZkyVkW27eo4Hmr5teY38mJS();
                  float var29x = var3x.z;
                  float var28x = var3x.y;
                  float var27x = var3x.x;
                  Entry var26x = var5;
                  MioType0138 var25x = var10000x;
                  net.minecraft.client.render.VertexConsumer var10000xResult30 = var25x.vertex(var26x, var27x, var28x, var29x);
                  int var31x = var5x;
                  VertexConsumer var30x = var10000xResult30;
                  var30x.color(var31x);
                  var10000x = MioType1103.m$$oYiqlIb8gn5r0oJ97rFxEVmnoRIKJrTt5wZB84nwCsLwYOzLvqOk3YsEmXhj7Yvp8cvywRaPgaZkyVkW27eo4Hmr5teY38mJS();
                  float var36x = var4x.z;
                  float var35x = var4x.y;
                  float var34x = var4x.x;
                  Entry var33x = var5;
                  MioType0138 var32x = var10000x;
                  net.minecraft.client.render.VertexConsumer var10000xResult37 = var32x.vertex(var33x, var34x, var35x, var36x);
                  int var38x = var5x;
                  VertexConsumer var37x = var10000xResult37;
                  var37x.color(var38x);
                  var10000x = MioType1103.m$$oYiqlIb8gn5r0oJ97rFxEVmnoRIKJrTt5wZB84nwCsLwYOzLvqOk3YsEmXhj7Yvp8cvywRaPgaZkyVkW27eo4Hmr5teY38mJS();
                  var10002 = (float)var6.x;
                  var10003 = (float)var6.y;
                  float var43x = (float)var6.z;
                  float var42x = var10003;
                  float var41x = var10002;
                  Entry var40x = var5;
                  MioType0138 var39x = var10000x;
                  net.minecraft.client.render.VertexConsumer var10000xResult44 = var39x.vertex(var40x, var41x, var42x, var43x);
                  int var45x = var5x;
                  VertexConsumer var44x = var10000xResult44;
                  var44x.color(var45x);
                  var10000x = MioType1103.m$$OXdjRJUd4b5IvvWwb1G0kgpJHksddSQhwnMZmVEe2P71vE0jlmvPI6gsduD7xb7aHBtiGzMQuJpjo66nKpUEEynIeVkkT62PT();
                  var10002 = var3x.x;
                  var10003 = var3x.y;
                  float var10004 = var3x.z;
                  float var10005 = var4x.x;
                  float var10006 = var4x.y;
                  float var10007 = var4x.z;
                  MioType0042 var46 = TrajectoriesModule.this.m$$w3YrEuWOyncNThdl55yDlsWi0DslYwXooEPIiqkoGwWNbq0XcgT2nx6bs4xNEDgsMFjlyFo2VSgQHNqtN3ESzlvdEGlCdStL1;
                  Float var47 = (Float)var46.getValue();
                  float var10008 = var47;
                  MioType0042 var48 = TrajectoriesModule.this.m$$DIfIkOvfzB3oQLnoOHDPsgVD9gJNBQkhxv1qbuEWkbnLulDfULJFznulLoxX4OKP3XUCd3doMkbjkMcYF3L3weXQDkVJGclxL;
                  Color var49 = (Color)var48.getValue();
                  MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var10000x, var5, var10002, var10003, var10004, var10005, var10006, var10007, var10008, var49.hashCode()
                  );
               }
            );
         }

         if (var3) {
            MioType1208.MioType1212 var32 = var1;
            MatrixStack var33 = var32.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            var33.pop();
            MioType1208.MioType1212 var34 = var1;
            MatrixStack var35 = var34.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            var35.push();
            MioType1208.MioType1212 var36 = var1;
            MioType0910.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
               var36.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7()
            );
         }

         if (this.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q != null
            && this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c
               == MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            MioType1208.MioType1212 var37 = var1;
            MatrixStack var44 = var37.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            Entity var10001 = this.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q;
            MioType1208.MioType1212 var38 = var1;
            float var40 = var38.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
            Entity var39 = var10001;
            Box var45 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var39, var40);
            MioType0042 var41 = TrajectoriesModule.this.m$$DIfIkOvfzB3oQLnoOHDPsgVD9gJNBQkhxv1qbuEWkbnLulDfULJFznulLoxX4OKP3XUCd3doMkbjkMcYF3L3weXQDkVJGclxL;
            MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var44,
               var45,
               MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Color)var41.getValue(), 60)
            );
         }
      }

      private Vec3d m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MioType1208.MioType1212 var1, List var2, Vec3d var3, boolean var4
      ) {
         Vec3d var5 = var3;
         MioType0042 var16 = TrajectoriesModule.this.m$$DIfIkOvfzB3oQLnoOHDPsgVD9gJNBQkhxv1qbuEWkbnLulDfULJFznulLoxX4OKP3XUCd3doMkbjkMcYF3L3weXQDkVJGclxL;
         Color var17 = (Color)var16.getValue();
         int var6 = var17.hashCode();
         List var18 = var2;
         Iterator var7 = var18.iterator();

         while (true) {
            Iterator var19 = var7;
            if (!var19.hasNext()) {
               return var5;
            }

            Iterator var20 = var7;
            Vec3d var8 = (Vec3d)var20.next();
            if (var5 != null) {
               MinecraftClient var21 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               Camera var22 = var21.getEntityRenderDispatcher().camera;
               Vec3d var9 = var22.getCameraPos();
               Vec3d var23 = var5;
               double var10000 = var23.getX();
               Vec3d var24 = var9;
               float var10 = (float)(var10000 - var24.getX());
               Vec3d var25 = var5;
               var10000 = var25.getY();
               Vec3d var26 = var9;
               float var11 = (float)(var10000 - var26.getY());
               Vec3d var27 = var5;
               var10000 = var27.getZ();
               Vec3d var28 = var9;
               float var12 = (float)(var10000 - var28.getZ());
               Vec3d var29 = var8;
               var10000 = var29.getX();
               Vec3d var30 = var9;
               float var13 = (float)(var10000 - var30.getX());
               Vec3d var31 = var8;
               var10000 = var31.getY();
               Vec3d var32 = var9;
               float var14 = (float)(var10000 - var32.getY());
               Vec3d var33 = var8;
               var10000 = var33.getZ();
               Vec3d var34 = var9;
               float var15 = (float)(var10000 - var34.getZ());
               MioType0138 var44 = MioType1103.m$$OXdjRJUd4b5IvvWwb1G0kgpJHksddSQhwnMZmVEe2P71vE0jlmvPI6gsduD7xb7aHBtiGzMQuJpjo66nKpUEEynIeVkkT62PT();
               MioType1208.MioType1212 var35 = var1;
               MatrixStack var36 = var35.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
               Entry var10001 = var36.peek();
               MioType0042 var37 = TrajectoriesModule.this.m$$w3YrEuWOyncNThdl55yDlsWi0DslYwXooEPIiqkoGwWNbq0XcgT2nx6bs4xNEDgsMFjlyFo2VSgQHNqtN3ESzlvdEGlCdStL1;
               Float var38 = (Float)var37.getValue();
               MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var44, var10001, var10, var11, var12, var13, var14, var15, var38, var6
               );
            }

            var5 = var8;
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
