package me.mioclient;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.AbstractWindChargeEntity;
import net.minecraft.entity.projectile.ExplosiveProjectileEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.projectile.WitherSkullEntity;
import net.minecraft.entity.projectile.thrown.ThrownEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.EggItem;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.ExperienceBottleItem;
import net.minecraft.item.FishingRodItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SnowballItem;
import net.minecraft.item.ThrowablePotionItem;
import net.minecraft.item.TridentItem;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.BlockView;
import net.minecraft.world.CollisionView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.chunk.ChunkManager;
import org.joml.Quaterniond;
import org.joml.Vector3d;

public class MioType0070 implements MioContract1416 {
   private static TrajectoriesModule m$$SGAzJg3gdmNXDomTaVM2K3IQRampOfuN7UmVH4xxC3V9HL1G2HQZpuyToKo2J1I0Iqr5tlVW5J4UlmfWWaapzajbUb6ZxqWOw;
   private static AutoBowReleaseModule m$$bVhNkEIstwddKNpa8gTPffNgWIUTyFpHpZMNGSCdlhdH1mNmYoJLL0g6CaASCmDhEM5D8NWYRLBdRMwcvrO11ldFB4HDpgqqs;
   private static final HitResult m$$fGEeiLdYefQCfpUrkSr2uJUYhYg7BwTOXFvx60sb1qAdHxvc35YEcJjMW9nsyxyffRRaSx0KKcP9mxK2xoPqH1vqkdaNMC9Dq = new HitResult(
      Vec3d.ZERO
   ) {
      public Type getType() {
         return Type.MISS;
      }
   };
   private static final Mutable m$$uxCoYEUepmmAhcugEUIWwwGRaDffkSWNQa1GN0Vd3Mq9mWeldJtzUtPHBGq6f1OtmlYDCpBHPmEbNG6KqJwjsL2aU1l74AYwO = new Mutable();
   private static Vec3d m$$Un9cQgIL3VWqanvtbOvrnmz3aDEpmSjB9bpVsoA8H8w41MycLIKzDfQH60WTG8yiXd6vLX4uzDuzH3mjS2Z4GUej0YbPCtQiN = new Vec3d(0.0, 0.0, 0.0);
   private static Vec3d m$$spduY1O57ZTcQIxehRyBZQWmKjmT70kAAEEUXC7jQXu6wJp9qKvr1sEUCa9WOOfnWZaRRsZA3WBZVs3ohiuOjITJwPq5sIZOY = new Vec3d(0.0, 0.0, 0.0);
   public final Vector3d m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0 = new Vector3d();
   private final Vector3d m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0 = new Vector3d();
   private MioType0070.MioEnum0072 m$$p74kwM7NgTE4c4MvojvLlwvxaUh2gprrqttYgTBfUUOkGzWIVSduAAFzwBF6cvajLfmhVoTX2TaXCV7a8v0JJJTujAispLVNi;
   private double m$$BLEpnWVH59L3Mi3XwqLhGw0FG7qNwkeISE8mGwyFzYbNTqPI9d0NRohcvvx1L1Gk0N4cKKxnMphZPeefkijUTow06p4uXa1SS;
   private double m$$Od9ooyMYA1S74Va0yc7fcXbptIluVAV3oEFzsaXezShVhzlY4qFF2ahrWAXXS9NqYwSgHRcgari5lJ6d8NeDlYqjBs53seOtG;
   private double m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z;
   private double m$$LNS0ArcBVga0wfbiXIUrj3XRxmrHQWbLkMq949eVWiCT525QIbgKmUmQfVNK2EkOU4wovTnzkRPBeztakmWSpBsdheVBlv73B;
   private double m$$bVrbFLhJ2Wbt4LgtgFG34Oodai6DWQfBiBFatjikCkFNfuFMsXCBCIKePBsbQAczdysRAeHGm2MLgCIKw4Hl4qANGcF4KfmV3;
   private double m$$HbaUn1muGAh9cAEfJAQmRKEByhnsvRKdRAuLTlolBeJuOAOYJvAQeStTHxjoOc9tgfN1ltB5eXHF7mXvJgMhujyH9OOo1lMAp;
   private Entity m$$d2vXRebkV7XjcmnZabsfTAvBFG6kmVh97loFQzqSnbXIJcudWwb9pJTcXqIoazASf62T5VgJLMZd8m8BPXaXaUMlOGg27ZKHw;
   private Entity m$$936h14q6I2JPaIpP1xOTzH0V3nyv2AyjyyIydul2QBss93KKmIRjs4hrTiM0wtMi6kF9Hj5weSSiOoe1Q52Bj9r3XFx7UwC5o;
   private boolean m$$k3WklFgRU4CBwzVOlXJTnzHDvDAiyf5Rb3d6DYfcGvfiugY5PDHMbNZAipm7700ZsSyphMn7RGp2k6owJ2Un2JIoWs3PTRkjg;
   private int m$$5w5EZqLQiAQe37pHZFEs1vJlLpdJ4diARSHth5KJraS4qMKr7jEZlMIF7ctB9WQjRGShP4TyX6JV6VHOsCxpQV7iJBhBuvm9i;
   private static int protectionSeed = 1322508960;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public boolean m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(Item var1, int var2) {
      if (var1 instanceof BowItem) {
         MioType0042 var3 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$tKqm31sPVBfz3EgvH80FaSqKiNZMsit7h6U9UjJfHEJZ8dMZqHtw9K4UBJgfpykRmgjTyeXBn17NMjZ0zhoVg6063g8CwGiEr;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            return true;
         }
      }

      if (var1 instanceof CrossbowItem) {
         MioType0042 var5 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$EMXIQ58PdLQatyCQlkHNFOMmiKGlnuWihzGBHlKvwm425736Xge1uQzpCyWPfEFrO5ut6Xh0zPvO8PBMedma8Yoh5Jr2xecq7;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6) {
            return true;
         }
      }

      if (var1 instanceof FishingRodItem) {
         MioType0042 var7 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$NXL2NJH9Hk5CS2NwxVp8Vq63SJXDHQnHhtAhna2eVlXrctB36pLFFMknV9OwVlqxX5iDvuJOGBbcBwuCpWu2yiDCn5JWlUGvD;
         Boolean var8 = (Boolean)var7.getValue();
         if (var8) {
            return true;
         }
      }

      if (var1 instanceof TridentItem) {
         MioType0042 var9 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$yn2DuFfZrqGNFc63PuUxkSYKKIBOx3j5fht5zmnRTVwAIY2GWAqUWgqjylikI9GHpb4niTnmNSZfNpnvIV6b1EpTqQXnL9QXM;
         Boolean var10 = (Boolean)var9.getValue();
         if (var10) {
            return true;
         }
      }

      if (var1 instanceof EnderPearlItem) {
         MioType0042 var11 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$m4Sh0D10RJqIw2T2YBB8iE2PhJkMajiMNzt5tmUUQx4MlmIsVoxiMugR5asHr4cHf2btv6c1M1ReKsDSKgfKPqLsOrW6hh5qX;
         Boolean var12 = (Boolean)var11.getValue();
         if (var12) {
            return true;
         }
      }

      if (var1 instanceof ExperienceBottleItem) {
         MioType0042 var13 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$7Auxk96Mob6Auzzcxkp75RhPYBpHtU765YMCXlEDx8j69oH6S1rUCXnBlO0CIo743JfS1SZa4vvYW2vRScEgKRr03MnCUIslS;
         Boolean var14 = (Boolean)var13.getValue();
         if (var14) {
            return true;
         }
      }

      if (var1 instanceof ThrowablePotionItem || var1 instanceof SnowballItem || var1 instanceof EggItem) {
         MioType0042 var15 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$NXL2NJH9Hk5CS2NwxVp8Vq63SJXDHQnHhtAhna2eVlXrctB36pLFFMknV9OwVlqxX5iDvuJOGBbcBwuCpWu2yiDCn5JWlUGvD;
         Boolean var16 = (Boolean)var15.getValue();
         if (var16) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Entity var1, ItemStack var2, double var3, boolean var5, double var6
   ) {
      ItemStack var11 = var2;
      Item var8 = var11.getItem();
      if (var8 instanceof TridentItem) {
         ItemStack var13 = var2;
         RegistryKey var12 = Enchantments.RIPTIDE;
         if (MioType1060.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var12, var13)) {
            return false;
         }
      }

      label103: {
         if (var8 instanceof BowItem) {
            MioType0042 var14 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$tKqm31sPVBfz3EgvH80FaSqKiNZMsit7h6U9UjJfHEJZ8dMZqHtw9K4UBJgfpykRmgjTyeXBn17NMjZ0zhoVg6063g8CwGiEr;
            Boolean var15 = (Boolean)var14.getValue();
            if (var15) {
               TrajectoriesModule var10001 = (TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class);
               int var17 = -1388706546;
               TrajectoriesModule var16 = var10001;
               double var200 = var16.m$$K2gd5SQ2L0HAeO634Wy50kPN4DSzQgmqG4ydu9jm1LKF2P5GnGyWRMq2kGBRfiuCUDyOjjj2U7j6DVLrbJwyz6AXlIU83MMjB(var17);
               ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               int var19 = ((LivingEntity)var18).getItemUseTime();
               double var24 = BowItem.getPullProgress(var19);
               double var22 = var200;
               double var20 = var6;
               double var199 = MathHelper.lerp(var20, var22, var24);
               if (var199 <= 0.0) {
                  long var26 = 4607182418800017408L;
                  var199 = 1.0;
                  AutoBowReleaseModule var28 = (AutoBowReleaseModule)NativeBridge.module(AutoBowReleaseModule.class);
                  if (var28.isToggled()) {
                     AutoBowReleaseModule var10000 = (AutoBowReleaseModule)NativeBridge.module(AutoBowReleaseModule.class);
                     int var30 = -1391744935;
                     AutoBowReleaseModule var29 = var10000;
                     int var31 = var29.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf(var30);
                     var199 = BowItem.getPullProgress(var31);
                  }
               }

               long var32 = 4613937818241073152L;
               double var202 = var199 * 3.0;
               long var34 = 4587366580546961408L;
               long var36 = 4603579539098121011L;
               double var51 = var6;
               boolean var50 = var5;
               double var48 = 0.6;
               double var46 = 0.05F;
               double var44 = var3;
               double var42 = var202;
               double var40 = 0.0;
               Entity var39 = var1;
               MioType0070 var38 = this;
               var38.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var39, var40, var42, var44, var46, var48, var50, var51
               );
               break label103;
            }
         }

         if (var8 instanceof CrossbowItem) {
            MioType0042 var53 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$EMXIQ58PdLQatyCQlkHNFOMmiKGlnuWihzGBHlKvwm425736Xge1uQzpCyWPfEFrO5ut6Xh0zPvO8PBMedma8Yoh5Jr2xecq7;
            Boolean var54 = (Boolean)var53.getValue();
            if (var54) {
               ItemStack var55 = var2;
               if (!CrossbowItem.isCharged(var55)) {
                  return false;
               }

               ComponentType var57 = DataComponentTypes.CHARGED_PROJECTILES;
               ItemStack var56 = var2;
               ChargedProjectilesComponent var9 = (ChargedProjectilesComponent)((ComponentHolder)var56).get(var57);
               if (var9 == null) {
                  return false;
               }

               Item var59 = Items.FIREWORK_ROCKET;
               ChargedProjectilesComponent var58 = var9;
               if (var58.contains(var59)) {
                  double var10003 = CrossbowItem.getSpeed(var9);
                  long var60 = 4603579539098121011L;
                  double var75 = var6;
                  boolean var74 = var5;
                  double var72 = 0.6;
                  double var70 = 0.0;
                  double var68 = var3;
                  double var66 = var10003;
                  double var64 = 0.0;
                  Entity var63 = var1;
                  MioType0070 var62 = this;
                  var62.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var63, var64, var66, var68, var70, var72, var74, var75
                  );
               } else {
                  double var201 = CrossbowItem.getSpeed(var9);
                  long var77 = 4587366580546961408L;
                  long var79 = 4603579539098121011L;
                  double var94 = var6;
                  boolean var93 = var5;
                  double var91 = 0.6;
                  double var89 = 0.05F;
                  double var87 = var3;
                  double var85 = var201;
                  double var83 = 0.0;
                  Entity var82 = var1;
                  MioType0070 var81 = this;
                  var81.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var82, var83, var85, var87, var89, var91, var93, var94
                  );
               }
               break label103;
            }
         }

         if (var8 instanceof FishingRodItem) {
            MioType0042 var96 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$NXL2NJH9Hk5CS2NwxVp8Vq63SJXDHQnHhtAhna2eVlXrctB36pLFFMknV9OwVlqxX5iDvuJOGBbcBwuCpWu2yiDCn5JWlUGvD;
            Boolean var97 = (Boolean)var96.getValue();
            if (var97) {
               int var102 = -1753357619;
               double var100 = var6;
               Entity var99 = var1;
               MioType0070 var98 = this;
               var98.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var99, var100, var102);
               break label103;
            }
         }

         if (var8 instanceof TridentItem) {
            MioType0042 var103 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$yn2DuFfZrqGNFc63PuUxkSYKKIBOx3j5fht5zmnRTVwAIY2GWAqUWgqjylikI9GHpb4niTnmNSZfNpnvIV6b1EpTqQXnL9QXM;
            Boolean var104 = (Boolean)var103.getValue();
            if (var104) {
               long var105 = 4612811918334230528L;
               long var107 = 4587366580546961408L;
               long var109 = 4607092346807469998L;
               double var124 = var6;
               boolean var123 = var5;
               double var121 = 0.99;
               double var119 = 0.05F;
               double var117 = var3;
               double var115 = 2.5;
               double var113 = 0.0;
               Entity var112 = var1;
               MioType0070 var111 = this;
               var111.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var112, var113, var115, var117, var119, var121, var123, var124
               );
               break label103;
            }
         }

         label106: {
            if (var8 instanceof SnowballItem || var8 instanceof EggItem) {
               MioType0042 var126 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$NXL2NJH9Hk5CS2NwxVp8Vq63SJXDHQnHhtAhna2eVlXrctB36pLFFMknV9OwVlqxX5iDvuJOGBbcBwuCpWu2yiDCn5JWlUGvD;
               Boolean var127 = (Boolean)var126.getValue();
               if (var127) {
                  break label106;
               }
            }

            if (var8 instanceof EnderPearlItem) {
               MioType0042 var128 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$m4Sh0D10RJqIw2T2YBB8iE2PhJkMajiMNzt5tmUUQx4MlmIsVoxiMugR5asHr4cHf2btv6c1M1ReKsDSKgfKPqLsOrW6hh5qX;
               Boolean var129 = (Boolean)var128.getValue();
               if (var129) {
                  break label106;
               }
            }

            if (var8 instanceof ExperienceBottleItem) {
               MioType0042 var151 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$7Auxk96Mob6Auzzcxkp75RhPYBpHtU765YMCXlEDx8j69oH6S1rUCXnBlO0CIo743JfS1SZa4vvYW2vRScEgKRr03MnCUIslS;
               Boolean var152 = (Boolean)var151.getValue();
               if (var152) {
                  long var153 = -4597049319638433792L;
                  long var155 = 4604480259023595110L;
                  long var157 = 4589708452245819884L;
                  long var159 = 4605380978949069210L;
                  double var174 = var6;
                  boolean var173 = var5;
                  double var171 = 0.8;
                  double var169 = 0.07;
                  double var167 = var3;
                  double var165 = 0.7;
                  double var163 = -20.0;
                  Entity var162 = var1;
                  MioType0070 var161 = this;
                  var161.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var162, var163, var165, var167, var169, var171, var173, var174
                  );
                  break label103;
               }
            }

            if (!(var8 instanceof ThrowablePotionItem)) {
               return false;
            }

            MioType0042 var176 = ((TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class)).m$$NXL2NJH9Hk5CS2NwxVp8Vq63SJXDHQnHhtAhna2eVlXrctB36pLFFMknV9OwVlqxX5iDvuJOGBbcBwuCpWu2yiDCn5JWlUGvD;
            Boolean var177 = (Boolean)var176.getValue();
            if (!var177) {
               return false;
            }

            long var178 = -4597049319638433792L;
            long var180 = 4587366580439587226L;
            long var182 = 4605380978949069210L;
            double var197 = var6;
            boolean var196 = var5;
            double var194 = 0.8;
            double var192 = 0.05;
            double var190 = var3;
            double var188 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
            double var186 = -20.0;
            Entity var185 = var1;
            MioType0070 var184 = this;
            var184.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var185, var186, var188, var190, var192, var194, var196, var197
            );
            break label103;
         }

         long var130 = 4609434218613702656L;
         long var132 = 4584304132692975288L;
         long var134 = 4605380978949069210L;
         double var149 = var6;
         boolean var148 = var5;
         double var146 = 0.8;
         double var144 = 0.03;
         double var142 = var3;
         double var140 = 1.5;
         double var138 = 0.0;
         Entity var137 = var1;
         MioType0070 var136 = this;
         var136.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var137, var138, var140, var142, var144, var146, var148, var149
         );
      }

      this.m$$p74kwM7NgTE4c4MvojvLlwvxaUh2gprrqttYgTBfUUOkGzWIVSduAAFzwBF6cvajLfmhVoTX2TaXCV7a8v0JJJTujAispLVNi = MioType0070.MioEnum0072.HAND;
      return true;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Entity var1, double var2, double var4, double var6, double var8, double var10, boolean var12, double var13
   ) {
      Vector3d var10000 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0;
      double var10002 = var1.lastX;
      Entity var29 = var1;
      double var34 = var29.getX();
      double var32 = var10002;
      double var30 = var13;
      double var10001 = MathHelper.lerp(var30, var32, var34);
      double var10003 = var1.lastY;
      Entity var36 = var1;
      double var41 = var36.getY();
      double var39 = var10003;
      double var37 = var13;
      var10002 = MathHelper.lerp(var37, var39, var41);
      Entity var43 = var1;
      EntityPose var45 = var43.getPose();
      Entity var44 = var1;
      var10002 += var44.getEyeHeight(var45);
      double var10004 = var1.lastZ;
      Entity var46 = var1;
      double var51 = var46.getZ();
      double var49 = var10004;
      double var47 = var13;
      double var58 = MathHelper.lerp(var47, var49, var51);
      double var56 = var10002;
      double var54 = var10001;
      Vector3d var53 = var10000;
      var53.set(var54, var56, var58);
      float var61 = (float)var13;
      Entity var60 = var1;
      double var15 = var60.getYaw(var61);
      float var63 = (float)var13;
      Entity var62 = var1;
      double var17 = var62.getPitch(var63);
      double var19;
      double var21;
      double var23;
      if (var6 == 0.0) {
         double var64 = var15 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
         double var146 = -Math.sin(var64);
         double var66 = var17 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
         var19 = var146 * Math.cos(var66);
         double var68 = (var17 + var2) * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
         var21 = -Math.sin(var68);
         double var70 = var15 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
         double var147 = Math.cos(var70);
         double var72 = var17 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
         var23 = var147 * Math.cos(var72);
      } else {
         int var74 = 1065353216;
         float var76 = 1.0F;
         Entity var75 = var1;
         Vec3d var25 = var75.getOppositeRotationVector(var76);
         Quaterniond var148 = new Quaterniond();
         double var84 = var25.z;
         double var82 = var25.y;
         double var80 = var25.x;
         double var78 = var6;
         Quaterniond var77 = var148;
         Quaterniond var26 = var77.setAngleAxis(var78, var80, var82, var84);
         int var86 = 1065353216;
         float var88 = 1.0F;
         Entity var87 = var1;
         Vec3d var27 = var87.getRotationVec(var88);
         Vector3d var28 = new Vector3d(var27.x, var27.y, var27.z);
         Quaterniond var90 = var26;
         Vector3d var89 = var28;
         var89.rotate(var90);
         var19 = var28.x;
         var21 = var28.y;
         var23 = var28.z;
      }

      double var96 = var23;
      double var94 = var21;
      double var92 = var19;
      Vector3d var91 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
      Vector3d var98 = var91.set(var92, var94, var96);
      var10000 = var98.normalize();
      double var100 = var4;
      Vector3d var99 = var10000;
      var99.mul(var100);
      if (var12) {
         Entity var102 = var1;
         Vec3d var145 = var102.getVelocity();
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player == var1) {
            var10000 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
            TrajectoriesModule var156 = (TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class);
            int var104 = 1549937239;
            TrajectoriesModule var103 = var156;
            double var109 = var145.x;
            double var107 = var103.m$$jN47028bjrKKCP1BhDgXnrE1HCQ3u7qQUtSH7ppA2ejumnpQinyiXGioAuZQ08h79UsXO0QGKsgU5uFXfvF5I1g3SbEiP15Xd(var104).x;
            double var105 = var13;
            var10001 = MathHelper.lerp(var105, var107, var109);
            Entity var111 = var1;
            if (var111.isOnGround()) {
               var10002 = 0.0;
            } else {
               TrajectoriesModule var159 = (TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class);
               int var113 = 1549937239;
               TrajectoriesModule var112 = var159;
               double var118 = var145.y;
               double var116 = var112.m$$jN47028bjrKKCP1BhDgXnrE1HCQ3u7qQUtSH7ppA2ejumnpQinyiXGioAuZQ08h79UsXO0QGKsgU5uFXfvF5I1g3SbEiP15Xd(var113).y;
               double var114 = var13;
               var10002 = MathHelper.lerp(var114, var116, var118);
            }

            TrajectoriesModule var160 = (TrajectoriesModule)NativeBridge.module(TrajectoriesModule.class);
            int var121 = 1549937239;
            TrajectoriesModule var120 = var160;
            double var126 = var145.z;
            double var124 = var120.m$$jN47028bjrKKCP1BhDgXnrE1HCQ3u7qQUtSH7ppA2ejumnpQinyiXGioAuZQ08h79UsXO0QGKsgU5uFXfvF5I1g3SbEiP15Xd(var121).z;
            double var122 = var13;
            double var133 = MathHelper.lerp(var122, var124, var126);
            double var131 = var10002;
            double var129 = var10001;
            Vector3d var128 = var10000;
            var128.add(var129, var131, var133);
         } else {
            var10000 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
            var10001 = -var145.x;
            Entity var135 = var1;
            var10002 = var135.isOnGround() ? 0.0 : var145.y;
            double var141 = -var145.z;
            double var139 = var10002;
            double var137 = var10001;
            Vector3d var136 = var10000;
            var136.add(var137, var139, var141);
         }
      }

      this.m$$BLEpnWVH59L3Mi3XwqLhGw0FG7qNwkeISE8mGwyFzYbNTqPI9d0NRohcvvx1L1Gk0N4cKKxnMphZPeefkijUTow06p4uXa1SS = var8;
      long var143 = 4607092346807469998L;
      this.m$$Od9ooyMYA1S74Va0yc7fcXbptIluVAV3oEFzsaXezShVhzlY4qFF2ahrWAXXS9NqYwSgHRcgari5lJ6d8NeDlYqjBs53seOtG = 0.99;
      this.m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z = var10;
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ProjectileEntity var1) {
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ProjectileEntity var5 = var1;
      Box var10002 = ((Entity)var5).getBoundingBox();
      double var7 = MioType0725.m$$xKPTRfnvQ8e4cz8ltPsNjeMSRqX6qYDZAym2ckjvL1SuMNERu9ZP8Q9kJlUWkVk0WDxEd58tlgc3NilDUuOsy2cFNjylvGtAb;
      Box var6 = var10002;
      Box var11 = var6.expand(var7);
      ProjectileEntity var10 = var1;
      ClientWorld var9 = var10000;
      if (!((CollisionView)var9).isSpaceEmpty((Entity)var10, var11)) {
         return false;
      }

      this.m$$LNS0ArcBVga0wfbiXIUrj3XRxmrHQWbLkMq949eVWiCT525QIbgKmUmQfVNK2EkOU4wovTnzkRPBeztakmWSpBsdheVBlv73B = 0.0;
      long var12 = 4607092346807469998L;
      this.m$$Od9ooyMYA1S74Va0yc7fcXbptIluVAV3oEFzsaXezShVhzlY4qFF2ahrWAXXS9NqYwSgHRcgari5lJ6d8NeDlYqjBs53seOtG = 0.99;
      if (var1 instanceof TridentEntity) {
         long var14 = 4607092346807469998L;
         this.m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z = 0.99;
         MioType0070.MioEnum0072 var10001 = MioType0070.MioEnum0072.PERSISTENT;
         ProjectileEntity var16 = var1;
         double var93 = ((Entity)var16).getWidth();
         ProjectileEntity var17 = var1;
         double var22 = ((Entity)var17).getHeight();
         double var20 = var93;
         MioType0070.MioEnum0072 var19 = var10001;
         MioType0070 var18 = this;
         var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20, var22);
      } else if (var1 instanceof PersistentProjectileEntity) {
         long var24 = 4603579539098121011L;
         this.m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z = 0.6;
         MioType0070.MioEnum0072 var89 = MioType0070.MioEnum0072.PERSISTENT;
         ProjectileEntity var26 = var1;
         double var94 = ((Entity)var26).getWidth();
         ProjectileEntity var27 = var1;
         double var32 = ((Entity)var27).getHeight();
         double var30 = var94;
         MioType0070.MioEnum0072 var29 = var89;
         MioType0070 var28 = this;
         var28.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29, var30, var32);
      } else if (var1 instanceof ThrownEntity) {
         long var34 = 4605380978949069210L;
         this.m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z = 0.8;
         MioType0070.MioEnum0072 var90 = MioType0070.MioEnum0072.THROWN;
         ProjectileEntity var36 = var1;
         double var95 = ((Entity)var36).getWidth();
         ProjectileEntity var37 = var1;
         double var42 = ((Entity)var37).getHeight();
         double var40 = var95;
         MioType0070.MioEnum0072 var39 = var90;
         MioType0070 var38 = this;
         var38.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var39, var40, var42);
      } else if (var1 instanceof AbstractWindChargeEntity var3) {
         long var44 = 4607182418800017408L;
         this.m$$Od9ooyMYA1S74Va0yc7fcXbptIluVAV3oEFzsaXezShVhzlY4qFF2ahrWAXXS9NqYwSgHRcgari5lJ6d8NeDlYqjBs53seOtG = 1.0;
         long var46 = 4607182418800017408L;
         this.m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z = 1.0;
         this.m$$LNS0ArcBVga0wfbiXIUrj3XRxmrHQWbLkMq949eVWiCT525QIbgKmUmQfVNK2EkOU4wovTnzkRPBeztakmWSpBsdheVBlv73B = var3.accelerationPower;
         MioType0070.MioEnum0072 var91 = MioType0070.MioEnum0072.EXPLOSIVE;
         ProjectileEntity var48 = var1;
         double var96 = ((Entity)var48).getWidth();
         ProjectileEntity var49 = var1;
         double var54 = ((Entity)var49).getHeight();
         double var52 = var96;
         MioType0070.MioEnum0072 var51 = var91;
         MioType0070 var50 = this;
         var50.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var51, var52, var54);
      } else {
         if (!(var1 instanceof ExplosiveProjectileEntity var2) || var1 instanceof WitherSkullEntity) {
            return false;
         }

         long var56 = 4606732058837280358L;
         this.m$$Od9ooyMYA1S74Va0yc7fcXbptIluVAV3oEFzsaXezShVhzlY4qFF2ahrWAXXS9NqYwSgHRcgari5lJ6d8NeDlYqjBs53seOtG = 0.95;
         long var58 = 4605380978949069210L;
         this.m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z = 0.8;
         this.m$$LNS0ArcBVga0wfbiXIUrj3XRxmrHQWbLkMq949eVWiCT525QIbgKmUmQfVNK2EkOU4wovTnzkRPBeztakmWSpBsdheVBlv73B = var2.accelerationPower;
         MioType0070.MioEnum0072 var92 = MioType0070.MioEnum0072.EXPLOSIVE;
         ProjectileEntity var60 = var1;
         double var97 = ((Entity)var60).getWidth();
         ProjectileEntity var61 = var1;
         double var66 = ((Entity)var61).getHeight();
         double var64 = var97;
         MioType0070.MioEnum0072 var63 = var92;
         MioType0070 var62 = this;
         var62.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var63, var64, var66);
      }

      ProjectileEntity var68 = var1;
      Vec3d var88 = ((Entity)var68).getEntityPos();
      ProjectileEntity var69 = var1;
      Vec3d var4 = ((Entity)var69).getVelocity();
      double var75 = var88.z;
      double var73 = var88.y;
      double var71 = var88.x;
      Vector3d var70 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0;
      var70.set(var71, var73, var75);
      double var82 = var4.z;
      double var80 = var4.y;
      double var78 = var4.x;
      Vector3d var77 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
      var77.set(var78, var80, var82);
      ProjectileEntity var84 = var1;
      this.m$$BLEpnWVH59L3Mi3XwqLhGw0FG7qNwkeISE8mGwyFzYbNTqPI9d0NRohcvvx1L1Gk0N4cKKxnMphZPeefkijUTow06p4uXa1SS = ((Entity)var84).getFinalGravity();
      this.m$$d2vXRebkV7XjcmnZabsfTAvBFG6kmVh97loFQzqSnbXIJcudWwb9pJTcXqIoazASf62T5VgJLMZd8m8BPXaXaUMlOGg27ZKHw = var1;
      ProjectileEntity var85 = var1;
      this.m$$936h14q6I2JPaIpP1xOTzH0V3nyv2AyjyyIydul2QBss93KKmIRjs4hrTiM0wtMi6kF9Hj5weSSiOoe1Q52Bj9r3XFx7UwC5o = var85.getOwner();
      this.m$$5w5EZqLQiAQe37pHZFEs1vJlLpdJ4diARSHth5KJraS4qMKr7jEZlMIF7ctB9WQjRGShP4TyX6JV6VHOsCxpQV7iJBhBuvm9i = var1.age;
      this.m$$k3WklFgRU4CBwzVOlXJTnzHDvDAiyf5Rb3d6DYfcGvfiugY5PDHMbNZAipm7700ZsSyphMn7RGp2k6owJ2Un2JIoWs3PTRkjg = false;
      int var87 = 182401979;
      MioType0070 var86 = this;
      var86.m$$53mQc9elWwzEfw6TJ0hUtj5y87TjzKyj9jKJy70t1xUqEneAePc7O7NxKxG0VlhxWPVTl4TXW4yMg3ulKaJrxxo8QWuTLN1f9(var87);
      return true;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MioType0070.MioEnum0072 var1, double var2, double var4
   ) {
      this.m$$p74kwM7NgTE4c4MvojvLlwvxaUh2gprrqttYgTBfUUOkGzWIVSduAAFzwBF6cvajLfmhVoTX2TaXCV7a8v0JJJTujAispLVNi = var1;
      this.m$$bVrbFLhJ2Wbt4LgtgFG34Oodai6DWQfBiBFatjikCkFNfuFMsXCBCIKePBsbQAczdysRAeHGm2MLgCIKw4Hl4qANGcF4KfmV3 = var2;
      this.m$$HbaUn1muGAh9cAEfJAQmRKEByhnsvRKdRAuLTlolBeJuOAOYJvAQeStTHxjoOc9tgfN1ltB5eXHF7mXvJgMhujyH9OOo1lMAp = var4;
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Entity var1, double var2, int var4) {
      double var10001 = var1.lastYaw;
      Entity var19 = var1;
      double var24 = var19.getYaw();
      double var22 = var10001;
      double var20 = var2;
      double var5 = MathHelper.lerp(var20, var22, var24);
      var10001 = var1.lastPitch;
      Entity var26 = var1;
      double var31 = var26.getPitch();
      double var29 = var10001;
      double var27 = var2;
      double var7 = MathHelper.lerp(var27, var29, var31);
      double var10000 = -var5 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      long var33 = 4614256656748904448L;
      double var35 = var10000 - (float) Math.PI;
      double var9 = Math.cos(var35);
      var10000 = -var5 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      long var37 = 4614256656748904448L;
      double var39 = var10000 - (float) Math.PI;
      double var11 = Math.sin(var39);
      double var41 = -var7 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      double var13 = -Math.cos(var41);
      double var43 = -var7 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      double var15 = Math.sin(var43);
      Vector3d var123 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0;
      double var10002 = var1.lastX;
      Entity var45 = var1;
      double var50 = var45.getX();
      double var48 = var10002;
      double var46 = var2;
      var10001 = MathHelper.lerp(var46, var48, var50);
      double var10003 = var1.lastY;
      Entity var52 = var1;
      double var57 = var52.getY();
      double var55 = var10003;
      double var53 = var2;
      var10002 = MathHelper.lerp(var53, var55, var57);
      Entity var59 = var1;
      EntityPose var61 = var59.getPose();
      Entity var60 = var1;
      var10002 += var60.getEyeHeight(var61);
      double var10004 = var1.lastZ;
      Entity var62 = var1;
      double var67 = var62.getZ();
      double var65 = var10004;
      double var63 = var2;
      double var74 = MathHelper.lerp(var63, var65, var67);
      double var72 = var10002;
      double var70 = var10001;
      Vector3d var69 = var123;
      var69.set(var70, var72, var74);
      long var76 = 4599075939470750515L;
      var10001 = var11 * 0.3;
      long var78 = 4599075939470750515L;
      double var85 = var9 * 0.3;
      double var83 = 0.0;
      double var81 = var10001;
      Vector3d var80 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0;
      var80.sub(var81, var83, var85);
      Vector3d var124 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
      var10001 = -var11;
      var10002 = -(var15 / var13);
      long var87 = -4606056518893174784L;
      long var89 = 4617315517961601024L;
      double var95 = 5.0;
      double var93 = -5.0;
      double var91 = var10002;
      var10002 = MathHelper.clamp(var91, var93, var95);
      double var102 = -var9;
      double var100 = var10002;
      double var98 = var10001;
      Vector3d var97 = var124;
      var97.set(var98, var100, var102);
      Vector3d var104 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
      double var17 = var104.length();
      long var105 = 4603579539098121011L;
      var10001 = 0.6 / var17 + MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      long var107 = 4603579539098121011L;
      var10002 = 0.6 / var17 + MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      long var109 = 4603579539098121011L;
      double var116 = 0.6 / var17 + MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      double var114 = var10002;
      double var112 = var10001;
      Vector3d var111 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
      var111.mul(var112, var114, var116);
      long var118 = 4584304132692975288L;
      this.m$$BLEpnWVH59L3Mi3XwqLhGw0FG7qNwkeISE8mGwyFzYbNTqPI9d0NRohcvvx1L1Gk0N4cKKxnMphZPeefkijUTow06p4uXa1SS = 0.03;
      long var120 = 4606461842859638129L;
      this.m$$Od9ooyMYA1S74Va0yc7fcXbptIluVAV3oEFzsaXezShVhzlY4qFF2ahrWAXXS9NqYwSgHRcgari5lJ6d8NeDlYqjBs53seOtG = 0.92;
      this.m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z = 0.0;
   }

   public HitResult m$$GJxBmAqTOeTXfqs1tlDRpUlFxcW5uMEz8pr9hHGwh5NDNk029jVI20pbMzv86AyewODKcWQnRoQZ2Y9cQqQLDyong1JylTjbU(int var1) {
      if (this.m$$p74kwM7NgTE4c4MvojvLlwvxaUh2gprrqttYgTBfUUOkGzWIVSduAAFzwBF6cvajLfmhVoTX2TaXCV7a8v0JJJTujAispLVNi == MioType0070.MioEnum0072.HAND) {
         int var8 = (1613991007 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         MioType0070 var7 = this;
         return var7.m$$ojFiDZRDcKP8x7BZkPtqIED3ykYLhT8ECF5N3GMrZrSeXBYdVPYeCv5N7feRMKeDBQkVt9Ch9h3aoMe1NpdI3TRB0X0NbT0KJ(var8);
      }

      int var10 = (
            (((65224500 ^ protectionSeed + var1) >>> 7 | (65224500 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((65224500 ^ protectionSeed + var1) >>> 7 | (65224500 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      MioType0070 var9 = this;
      boolean var2 = var9.m$$XnO6v3Ea0gEh7SFsr4en2pMoU7HpVt95IqPrnjy3FoLJXyWZeDdr67EprTPGG3kQmCZWuZ82usptsadQOh29E6GaUZD8aV5UL(var10);
      double var3 = var2
         ? this.m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z
         : this.m$$Od9ooyMYA1S74Va0yc7fcXbptIluVAV3oEFzsaXezShVhzlY4qFF2ahrWAXXS9NqYwSgHRcgari5lJ6d8NeDlYqjBs53seOtG;
      MioType0070.MioEnum0072 var11 = this.m$$p74kwM7NgTE4c4MvojvLlwvxaUh2gprrqttYgTBfUUOkGzWIVSduAAFzwBF6cvajLfmhVoTX2TaXCV7a8v0JJJTujAispLVNi;
      switch (var11.ordinal()) {
         case 1:
            double var17 = 0.0;
            double var15 = this.m$$BLEpnWVH59L3Mi3XwqLhGw0FG7qNwkeISE8mGwyFzYbNTqPI9d0NRohcvvx1L1Gk0N4cKKxnMphZPeefkijUTow06p4uXa1SS;
            double var13 = 0.0;
            Vector3d var12 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
            var12.sub(var13, var15, var17);
            double var20 = var3;
            Vector3d var19 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
            var19.mul(var20);
            break;
         case 2:
            if (var2) {
               double var36 = this.m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z;
               Vector3d var35 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
               var35.mul(var36);
            }

            int var39 = (
                  (((1418750289 ^ protectionSeed + var1) >>> 7 | (1418750289 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                     | (((1418750289 ^ protectionSeed + var1) >>> 7 | (1418750289 ^ protectionSeed + var1) << 25) ^ var1) << 29
               )
               ^ protectionSeed;
            MioType0070 var38 = this;
            var38.m$$53mQc9elWwzEfw6TJ0hUtj5y87TjzKyj9jKJy70t1xUqEneAePc7O7NxKxG0VlhxWPVTl4TXW4yMg3ulKaJrxxo8QWuTLN1f9(var39);
            break;
         case 3:
            Vector3d var22 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
            double var5 = var22.length();
            long var23 = 4532020583461814272L;
            if (var5 >= 1.0E-5F) {
               double var10001 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0.x
                  / var5
                  * this.m$$LNS0ArcBVga0wfbiXIUrj3XRxmrHQWbLkMq949eVWiCT525QIbgKmUmQfVNK2EkOU4wovTnzkRPBeztakmWSpBsdheVBlv73B;
               double var10002 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0.y
                  / var5
                  * this.m$$LNS0ArcBVga0wfbiXIUrj3XRxmrHQWbLkMq949eVWiCT525QIbgKmUmQfVNK2EkOU4wovTnzkRPBeztakmWSpBsdheVBlv73B;
               double var30 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0.z
                  / var5
                  * this.m$$LNS0ArcBVga0wfbiXIUrj3XRxmrHQWbLkMq949eVWiCT525QIbgKmUmQfVNK2EkOU4wovTnzkRPBeztakmWSpBsdheVBlv73B;
               double var28 = var10002;
               double var26 = var10001;
               Vector3d var25 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
               var25.add(var26, var28, var30);
            }

            double var33 = var3;
            Vector3d var32 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
            var32.mul(var33);
      }

      m$$spduY1O57ZTcQIxehRyBZQWmKjmT70kAAEEUXC7jQXu6wJp9qKvr1sEUCa9WOOfnWZaRRsZA3WBZVs3ohiuOjITJwPq5sIZOY = new Vec3d(
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.x,
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.y,
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.z
      );
      Vec3d var76 = new Vec3d(
         this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0.x,
         this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0.y,
         this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0.z
      );
      Vec3d var41 = var76;
      Vec3d var40 = m$$spduY1O57ZTcQIxehRyBZQWmKjmT70kAAEEUXC7jQXu6wJp9qKvr1sEUCa9WOOfnWZaRRsZA3WBZVs3ohiuOjITJwPq5sIZOY;
      m$$Un9cQgIL3VWqanvtbOvrnmz3aDEpmSjB9bpVsoA8H8w41MycLIKzDfQH60WTG8yiXd6vLX4uzDuzH3mjS2Z4GUej0YbPCtQiN = var40.add(var41);
      int var44 = (-1179771072 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      Vec3d var43 = var76;
      MioType0070 var42 = this;
      HitResult var6 = var42.m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(var43, var44);
      HitResult var45 = var6;
      if (var45.getType() != Type.MISS) {
         return var6;
      }

      Vector3d var47 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
      Vector3d var46 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0;
      var46.add(var47);
      MioType0070.MioEnum0072 var48 = this.m$$p74kwM7NgTE4c4MvojvLlwvxaUh2gprrqttYgTBfUUOkGzWIVSduAAFzwBF6cvajLfmhVoTX2TaXCV7a8v0JJJTujAispLVNi;
      switch (var48.ordinal()) {
         case 2:
            if (!var2) {
               double var50 = this.m$$Od9ooyMYA1S74Va0yc7fcXbptIluVAV3oEFzsaXezShVhzlY4qFF2ahrWAXXS9NqYwSgHRcgari5lJ6d8NeDlYqjBs53seOtG;
               Vector3d var49 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
               var49.mul(var50);
            }

            double var57 = 0.0;
            double var55 = this.m$$BLEpnWVH59L3Mi3XwqLhGw0FG7qNwkeISE8mGwyFzYbNTqPI9d0NRohcvvx1L1Gk0N4cKKxnMphZPeefkijUTow06p4uXa1SS;
            double var53 = 0.0;
            Vector3d var52 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
            var52.sub(var53, var55, var57);
            break;
         default:
            int var60 = (
                  (((1418750289 ^ protectionSeed + var1) >>> 7 | (1418750289 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                     | (((1418750289 ^ protectionSeed + var1) >>> 7 | (1418750289 ^ protectionSeed + var1) << 25) ^ var1) << 29
               )
               ^ protectionSeed;
            MioType0070 var59 = this;
            var59.m$$53mQc9elWwzEfw6TJ0hUtj5y87TjzKyj9jKJy70t1xUqEneAePc7O7NxKxG0VlhxWPVTl4TXW4yMg3ulKaJrxxo8QWuTLN1f9(var60);
      }

      int var61 = 629069727;
      int var77 = (Integer.reverseBytes(var61) ^ var1 - 37) + 43 << 16;
      int var62 = 629069727;
      int var63 = (var77 | (Integer.reverseBytes(var62) ^ var1 - 37) + 43 >>> 16) ^ 1322509001;
      int var65 = Integer.reverse(var63) - 37;
      MioType0070 var64 = this;
      var64.m$$rc5SMydtNCxIveeUwbJI9PxetJdKIZuu1E9nNYmRgjnIv6CJO0DZPImcJqioAsnRi6MDHFe99UK6v3r2SmnhUapLhBydYF5aX(var65);
      this.m$$5w5EZqLQiAQe37pHZFEs1vJlLpdJ4diARSHth5KJraS4qMKr7jEZlMIF7ctB9WQjRGShP4TyX6JV6VHOsCxpQV7iJBhBuvm9i++;
      ClientWorld var66 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      if (this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.y < ((WorldView)var66).getBottomY()) {
         return m$$fGEeiLdYefQCfpUrkSr2uJUYhYg7BwTOXFvx60sb1qAdHxvc35YEcJjMW9nsyxyffRRaSx0KKcP9mxK2xoPqH1vqkdaNMC9Dq;
      }

      double var72 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.z;
      double var70 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.y;
      double var68 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.x;
      Mutable var67 = m$$uxCoYEUepmmAhcugEUIWwwGRaDffkSWNQa1GN0Vd3Mq9mWeldJtzUtPHBGq6f1OtmlYDCpBHPmEbNG6KqJwjsL2aU1l74AYwO;
      var67.set(var68, var70, var72);
      Mutable var75 = m$$uxCoYEUepmmAhcugEUIWwwGRaDffkSWNQa1GN0Vd3Mq9mWeldJtzUtPHBGq6f1OtmlYDCpBHPmEbNG6KqJwjsL2aU1l74AYwO;
      ClientWorld var74 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      return !((WorldView)var74).isChunkLoaded((BlockPos)var75)
         ? m$$fGEeiLdYefQCfpUrkSr2uJUYhYg7BwTOXFvx60sb1qAdHxvc35YEcJjMW9nsyxyffRRaSx0KKcP9mxK2xoPqH1vqkdaNMC9Dq
         : null;
   }

   private HitResult m$$ojFiDZRDcKP8x7BZkPtqIED3ykYLhT8ECF5N3GMrZrSeXBYdVPYeCv5N7feRMKeDBQkVt9Ch9h3aoMe1NpdI3TRB0X0NbT0KJ(int var1) {
      m$$spduY1O57ZTcQIxehRyBZQWmKjmT70kAAEEUXC7jQXu6wJp9qKvr1sEUCa9WOOfnWZaRRsZA3WBZVs3ohiuOjITJwPq5sIZOY = new Vec3d(
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.x,
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.y,
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.z
      );
      Vector3d var6 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
      Vector3d var5 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0;
      var5.add(var6);
      Vector3d var10000 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
      int var8 = (int)(-1840423428L ^ var1 >>> 8);
      MioType0070 var7 = this;
      double var10 = var7.m$$fAkkzdTmcZBmFnc9V6zlHJXQQVChyKcwIKvFikrwZKZxVK7be25XYNJfwm23v0sc7wWfEV1N6AOCfKruVU7tj5WWUwEZMG2nQ(var8)
         ? this.m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z
         : this.m$$Od9ooyMYA1S74Va0yc7fcXbptIluVAV3oEFzsaXezShVhzlY4qFF2ahrWAXXS9NqYwSgHRcgari5lJ6d8NeDlYqjBs53seOtG;
      Vector3d var9 = var10000;
      var9.mul(var10);
      double var17 = 0.0;
      double var15 = this.m$$BLEpnWVH59L3Mi3XwqLhGw0FG7qNwkeISE8mGwyFzYbNTqPI9d0NRohcvvx1L1Gk0N4cKKxnMphZPeefkijUTow06p4uXa1SS;
      double var13 = 0.0;
      Vector3d var12 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
      var12.sub(var13, var15, var17);
      ClientWorld var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      if (this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.y < ((WorldView)var19).getBottomY()) {
         return m$$fGEeiLdYefQCfpUrkSr2uJUYhYg7BwTOXFvx60sb1qAdHxvc35YEcJjMW9nsyxyffRRaSx0KKcP9mxK2xoPqH1vqkdaNMC9Dq;
      }

      long var20 = 4625196817309499392L;
      int var2 = (int)(this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.x / 16.0);
      long var22 = 4625196817309499392L;
      int var3 = (int)(this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.z / 16.0);
      ClientWorld var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientChunkManager var31 = var24.getChunkManager();
      int var27 = var3;
      int var26 = var2;
      ClientChunkManager var25 = var31;
      if (!((ChunkManager)var25).isChunkLoaded(var26, var27)) {
         return m$$fGEeiLdYefQCfpUrkSr2uJUYhYg7BwTOXFvx60sb1qAdHxvc35YEcJjMW9nsyxyffRRaSx0KKcP9mxK2xoPqH1vqkdaNMC9Dq;
      }

      m$$Un9cQgIL3VWqanvtbOvrnmz3aDEpmSjB9bpVsoA8H8w41MycLIKzDfQH60WTG8yiXd6vLX4uzDuzH3mjS2Z4GUej0YbPCtQiN = new Vec3d(
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.x,
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.y,
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.z
      );
      int var29 = (1669742493 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      MioType0070 var28 = this;
      HitResult var4 = var28.m$$GFfwzr50NwfRPT8mFrdNsipSxdvFrXdvStSafkHDwZ8pRJWBgDrJCAZNn2GpTb3EvGa1voOx88km4ywF1YfcL6YI2Sw8ajgoa(var29);
      HitResult var30 = var4;
      return var30.getType() == Type.MISS ? null : var4;
   }

   private boolean m$$fAkkzdTmcZBmFnc9V6zlHJXQQVChyKcwIKvFikrwZKZxVK7be25XYNJfwm23v0sc7wWfEV1N6AOCfKruVU7tj5WWUwEZMG2nQ(int var1) {
      double var8 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.z;
      double var6 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.y;
      double var4 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.x;
      Mutable var3 = m$$uxCoYEUepmmAhcugEUIWwwGRaDffkSWNQa1GN0Vd3Mq9mWeldJtzUtPHBGq6f1OtmlYDCpBHPmEbNG6KqJwjsL2aU1l74AYwO;
      var3.set(var4, var6, var8);
      Mutable var11 = m$$uxCoYEUepmmAhcugEUIWwwGRaDffkSWNQa1GN0Vd3Mq9mWeldJtzUtPHBGq6f1OtmlYDCpBHPmEbNG6KqJwjsL2aU1l74AYwO;
      ClientWorld var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      FluidState var2 = ((World)var10).getFluidState((BlockPos)var11);
      FluidState var12 = var2;
      if (var12.getFluid() != Fluids.WATER) {
         FluidState var13 = var2;
         if (var13.getFluid() != Fluids.FLOWING_WATER) {
            return false;
         }
      }

      double var10000 = this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.y
         - (int)this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.y;
      FluidState var14 = var2;
      return var10000 <= var14.getHeight();
   }

   private HitResult m$$GFfwzr50NwfRPT8mFrdNsipSxdvFrXdvStSafkHDwZ8pRJWBgDrJCAZNn2GpTb3EvGa1voOx88km4ywF1YfcL6YI2Sw8ajgoa(int var1) {
      Vec3d var2 = m$$Un9cQgIL3VWqanvtbOvrnmz3aDEpmSjB9bpVsoA8H8w41MycLIKzDfQH60WTG8yiXd6vLX4uzDuzH3mjS2Z4GUej0YbPCtQiN;
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      RaycastContext var6 = new RaycastContext(
         m$$spduY1O57ZTcQIxehRyBZQWmKjmT70kAAEEUXC7jQXu6wJp9qKvr1sEUCa9WOOfnWZaRRsZA3WBZVs3ohiuOjITJwPq5sIZOY,
         m$$Un9cQgIL3VWqanvtbOvrnmz3aDEpmSjB9bpVsoA8H8w41MycLIKzDfQH60WTG8yiXd6vLX4uzDuzH3mjS2Z4GUej0YbPCtQiN,
         ShapeType.COLLIDER,
         this.m$$zQkZrzppyTyL8ulYo1z7NvYkaWz75ELpEdA5Wg01jnOsqLgisrUMlOttesRRAQtRDyNlQJjqg0aKghv0dfS8oHrcT3DjDHB4Z == 0.0
            ? FluidHandling.ANY
            : FluidHandling.NONE,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
      );
      ClientWorld var5 = var10000;
      BlockHitResult var3 = ((BlockView)var5).raycast(var6);
      BlockHitResult var7 = var3;
      if (((HitResult)var7).getType() != Type.MISS) {
         BlockHitResult var8 = var3;
         var2 = ((HitResult)var8).getPos();
      }

      var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientPlayerEntity var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10002 = m$$spduY1O57ZTcQIxehRyBZQWmKjmT70kAAEEUXC7jQXu6wJp9qKvr1sEUCa9WOOfnWZaRRsZA3WBZVs3ohiuOjITJwPq5sIZOY;
      Box var10004 = new Box(m$$spduY1O57ZTcQIxehRyBZQWmKjmT70kAAEEUXC7jQXu6wJp9qKvr1sEUCa9WOOfnWZaRRsZA3WBZVs3ohiuOjITJwPq5sIZOY, var2);
      long var9 = 4607182418800017408L;
      double var12 = 1.0;
      Box var11 = var10004;
      var10004 = var11.expand(var12);
      Predicate<Entity> var10005 = var0 -> {
         Entity var1x = var0;
         if (!var1x.isSpectator()) {
            Entity var2x = var0;
            if (var2x.isAlive()) {
               Entity var3x = var0;
               if (var3x.canHit()) {
                  return true;
               }
            }
         }

         return false;
      };
      int var14 = ((996774357 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      float var21 = Float.intBitsToFloat(var14);
      Predicate<Entity> lambdaLocal20 = var10005;
      Box var19 = var10004;
      Vec3d var18 = var2;
      Vec3d var17 = var10002;
      ClientPlayerEntity var16 = var10001;
      ClientWorld var15 = var10000;
      EntityHitResult var4 = ProjectileUtil.getEntityCollision((World)var15, (Entity)var16, var17, var18, var19, lambdaLocal20, var21);
      return (HitResult)(var4 == null ? var3 : var4);
   }

   private Box m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB(int var1) {
      long var4 = 4611686018427387904L;
      double var2 = this.m$$bVrbFLhJ2Wbt4LgtgFG34Oodai6DWQfBiBFatjikCkFNfuFMsXCBCIKePBsbQAczdysRAeHGm2MLgCIKw4Hl4qANGcF4KfmV3 / 2.0;
      return new Box(
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.x - var2,
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.y,
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.z - var2,
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.x + var2,
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.y
            + this.m$$HbaUn1muGAh9cAEfJAQmRKEByhnsvRKdRAuLTlolBeJuOAOYJvAQeStTHxjoOc9tgfN1ltB5eXHF7mXvJgMhujyH9OOo1lMAp,
         this.m$$vvcBQJHpXHX0r7na4NuTxeJcq8Q9hQFO74J6QMVA13BqxsyTGWJc0x9VAJh1YseF4cmG0XXuwHG06RSSHvLrHHNRS3bSo3Rm0.z + var2
      );
   }

   private void m$$53mQc9elWwzEfw6TJ0hUtj5y87TjzKyj9jKJy70t1xUqEneAePc7O7NxKxG0VlhxWPVTl4TXW4yMg3ulKaJrxxo8QWuTLN1f9(int var1) {
      if (!this.m$$k3WklFgRU4CBwzVOlXJTnzHDvDAiyf5Rb3d6DYfcGvfiugY5PDHMbNZAipm7700ZsSyphMn7RGp2k6owJ2Un2JIoWs3PTRkjg) {
         if (this.m$$936h14q6I2JPaIpP1xOTzH0V3nyv2AyjyyIydul2QBss93KKmIRjs4hrTiM0wtMi6kF9Hj5weSSiOoe1Q52Bj9r3XFx7UwC5o == null) {
            this.m$$k3WklFgRU4CBwzVOlXJTnzHDvDAiyf5Rb3d6DYfcGvfiugY5PDHMbNZAipm7700ZsSyphMn7RGp2k6owJ2Un2JIoWs3PTRkjg = true;
         } else {
            int var3 = (568601637 ^ var1 << 3) + 5166050 ^ var1;
            int var5 = Integer.reverse(var3) - protectionSeed;
            MioType0070 var4 = this;
            Box var10000 = var4.m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB(var5);
            double var11 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0.z;
            double var9 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0.y;
            double var7 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0.x;
            Box var6 = var10000;
            var10000 = var6.stretch(var7, var9, var11);
            long var13 = 4607182418800017408L;
            double var16 = 1.0;
            Box var15 = var10000;
            Box var2 = var15.expand(var16);
            Entity var18 = this.m$$936h14q6I2JPaIpP1xOTzH0V3nyv2AyjyyIydul2QBss93KKmIRjs4hrTiM0wtMi6kF9Hj5weSSiOoe1Q52Bj9r3XFx7UwC5o;
            Entity var19 = var18.getRootVehicle();
            Stream var10001 = var19.streamSelfAndPassengers();
            Predicate var21 = EntityPredicates.CAN_HIT;
            Stream var20 = var10001;
            var10001 = var20.filter(var21);
            Predicate<Entity> lambdaLocal23 = var1x -> {
               Entity var2x = var1x;
               Box var4x = var2x.getBoundingBox();
               Box var3x = var2;
               return var3x.intersects(var4x);
            };
            Stream var22 = var10001;
            this.m$$k3WklFgRU4CBwzVOlXJTnzHDvDAiyf5Rb3d6DYfcGvfiugY5PDHMbNZAipm7700ZsSyphMn7RGp2k6owJ2Un2JIoWs3PTRkjg = var22.noneMatch(lambdaLocal23);
         }
      }
   }

   private void m$$rc5SMydtNCxIveeUwbJI9PxetJdKIZuu1E9nNYmRgjnIv6CJO0DZPImcJqioAsnRi6MDHFe99UK6v3r2SmnhUapLhBydYF5aX(int var1) {
      int var2 = ((857930042 + (protectionSeed - var1) >>> 6 | 857930042 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var4 = Integer.reverseBytes(var2) ^ protectionSeed;
      MioType0070 var3 = this;
      Box var10000 = var3.m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB(var4);
      long var5 = 4611686018427387904L;
      double var12 = 0.0;
      double var10 = 2.0;
      double var8 = 0.0;
      Box var7 = var10000;
      Box var14 = var7.expand(var8, var10, var12);
      Stream var34 = BlockPos.stream(var14);
      Function<BlockPos, BlockPos> lambdaLocal16 = BlockPos::toImmutable;
      Stream var15 = var34;
      Stream var35 = var15.map(lambdaLocal16);
      Predicate<BlockPos> lambdaLocal18 = var0 -> {
         BlockPos var2x = var0;
         ClientWorld var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var3x = ((World)var1x).getBlockState(var2x);
         return ((AbstractBlockState)var3x).getBlock() == Blocks.BUBBLE_COLUMN;
      };
      Stream var17 = var35;
      if (var17.anyMatch(lambdaLocal18)) {
         long var19 = -4571373524106608640L;
         double var26 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0.z;
         double var24 = -999.0;
         double var22 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0.x;
         Vector3d var21 = this.m$$iapfxNsxdNKGbWcrtSuip05JUGxjO0pxzD4qAkzgQq7D99NgE9HRo0FryVEm8vjp2qhpYflIm49Vom2bZQPsTDlVcRw6Wrqf0;
         Vector3d var28 = var21.set(var22, var24, var26);
         Vector3d var36 = var28.normalize();
         long var29 = 4609434218613702656L;
         double var32 = 1.5;
         Vector3d var31 = var36;
         var31.mul(var32);
      }
   }

   private boolean m$$XnO6v3Ea0gEh7SFsr4en2pMoU7HpVt95IqPrnjy3FoLJXyWZeDdr67EprTPGG3kQmCZWuZ82usptsadQOh29E6GaUZD8aV5UL(int var1) {
      int var14 = (44881455 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      MioType0070 var13 = this;
      Box var10000 = var13.m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB(var14);
      long var15 = 4562254508917369340L;
      double var18 = 0.001;
      Box var17 = var10000;
      Box var2 = var17.contract(var18);
      double var20 = var2.minX;
      int var3 = MathHelper.floor(var20);
      double var22 = var2.maxX;
      int var4 = MathHelper.ceil(var22);
      double var24 = var2.minY;
      int var5 = MathHelper.floor(var24);
      double var26 = var2.maxY;
      int var6 = MathHelper.ceil(var26);
      double var28 = var2.minZ;
      int var7 = MathHelper.floor(var28);
      double var30 = var2.maxZ;
      int var8 = MathHelper.ceil(var30);

      for (int var9 = var3; var9 < var4; var9++) {
         for (int var10 = var5; var10 < var6; var10++) {
            for (int var11 = var7; var11 < var8; var11++) {
               int var35 = var11;
               int var34 = var10;
               int var33 = var9;
               Mutable var32 = m$$uxCoYEUepmmAhcugEUIWwwGRaDffkSWNQa1GN0Vd3Mq9mWeldJtzUtPHBGq6f1OtmlYDCpBHPmEbNG6KqJwjsL2aU1l74AYwO;
               var32.set(var33, var34, var35);
               Mutable var37 = m$$uxCoYEUepmmAhcugEUIWwwGRaDffkSWNQa1GN0Vd3Mq9mWeldJtzUtPHBGq6f1OtmlYDCpBHPmEbNG6KqJwjsL2aU1l74AYwO;
               ClientWorld var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               FluidState var12 = ((World)var36).getFluidState((BlockPos)var37);
               TagKey var39 = FluidTags.WATER;
               FluidState var38 = var12;
               if (var38.isIn(var39)) {
                  float var43 = var10;
                  Mutable var42 = m$$uxCoYEUepmmAhcugEUIWwwGRaDffkSWNQa1GN0Vd3Mq9mWeldJtzUtPHBGq6f1OtmlYDCpBHPmEbNG6KqJwjsL2aU1l74AYwO;
                  ClientWorld var41 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  FluidState var40 = var12;
                  if (var43 + var40.getHeight((BlockView)var41, (BlockPos)var42) >= var2.minY) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private HitResult m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(Vec3d var1, int var2) {
      Vec3d var3 = m$$Un9cQgIL3VWqanvtbOvrnmz3aDEpmSjB9bpVsoA8H8w41MycLIKzDfQH60WTG8yiXd6vLX4uzDuzH3mjS2Z4GUej0YbPCtQiN;
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      RaycastContext var7 = new RaycastContext(
         m$$spduY1O57ZTcQIxehRyBZQWmKjmT70kAAEEUXC7jQXu6wJp9qKvr1sEUCa9WOOfnWZaRRsZA3WBZVs3ohiuOjITJwPq5sIZOY,
         m$$Un9cQgIL3VWqanvtbOvrnmz3aDEpmSjB9bpVsoA8H8w41MycLIKzDfQH60WTG8yiXd6vLX4uzDuzH3mjS2Z4GUej0YbPCtQiN,
         ShapeType.COLLIDER,
         FluidHandling.NONE,
         this.m$$d2vXRebkV7XjcmnZabsfTAvBFG6kmVh97loFQzqSnbXIJcudWwb9pJTcXqIoazASf62T5VgJLMZd8m8BPXaXaUMlOGg27ZKHw
      );
      ClientWorld var6 = var10000;
      BlockHitResult var4 = ((CollisionView)var6).getCollisionsIncludingWorldBorder(var7);
      BlockHitResult var8 = var4;
      if (((HitResult)var8).getType() != Type.MISS) {
         BlockHitResult var9 = var4;
         var3 = ((HitResult)var9).getPos();
      }

      var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Entity var10001 = this.m$$d2vXRebkV7XjcmnZabsfTAvBFG6kmVh97loFQzqSnbXIJcudWwb9pJTcXqIoazASf62T5VgJLMZd8m8BPXaXaUMlOGg27ZKHw;
      Vec3d var10002 = m$$spduY1O57ZTcQIxehRyBZQWmKjmT70kAAEEUXC7jQXu6wJp9qKvr1sEUCa9WOOfnWZaRRsZA3WBZVs3ohiuOjITJwPq5sIZOY;
      int var11 = 956302349 - (-1322508961 | var2) ^ var2 >>> 1;
      MioType0070 var10 = this;
      Box var10004 = var10.m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB(var11);
      Vec3d var13 = var1;
      Box var12 = var10004;
      var10004 = var12.stretch(var13);
      long var14 = 4607182418800017408L;
      double var17 = 1.0;
      Box var16 = var10004;
      var10004 = var16.expand(var17);
      Predicate<Entity> var10005 = this::m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq;
      float var10006 = this.m$$5w5EZqLQiAQe37pHZFEs1vJlLpdJ4diARSHth5KJraS4qMKr7jEZlMIF7ctB9WQjRGShP4TyX6JV6VHOsCxpQV7iJBhBuvm9i
         - (((-1186903036 + (protectionSeed ^ var2) ^ 18) >>> 10 | (-1186903036 + (protectionSeed ^ var2) ^ 18) << 22) - (var2 << 17) ^ 661254480);
      int var19 = (212170350 ^ var2 >>> 4) - -995068548 ^ protectionSeed & var2;
      var10006 /= Float.intBitsToFloat(var19);
      int var20 = (-23122769 ^ var2 << 3) + 5166050 ^ var2;
      int var21 = Integer.reverse(var20) - protectionSeed;
      float var24 = Float.intBitsToFloat(var21);
      float var23 = 0.0F;
      float var22 = var10006;
      float var31 = Math.clamp(var22, var23, var24);
      Predicate<Entity> lambdaLocal30 = var10005;
      Box var29 = var10004;
      Vec3d var28 = var3;
      Vec3d var27 = var10002;
      Entity var26 = var10001;
      ClientWorld var25 = var10000;
      EntityHitResult var5 = ProjectileUtil.getEntityCollision((World)var25, var26, var27, var28, var29, lambdaLocal30, var31);
      return (HitResult)(var5 == null ? var4 : var5);
   }

   private boolean m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(Entity var1) {
      Entity var2 = var1;
      if (!var2.isSpectator()) {
         Entity var3 = var1;
         if (var3.canBeHitByProjectile()) {
            if (this.m$$p74kwM7NgTE4c4MvojvLlwvxaUh2gprrqttYgTBfUUOkGzWIVSduAAFzwBF6cvajLfmhVoTX2TaXCV7a8v0JJJTujAispLVNi == MioType0070.MioEnum0072.EXPLOSIVE
               && var1.noClip) {
               return false;
            }

            if (this.m$$936h14q6I2JPaIpP1xOTzH0V3nyv2AyjyyIydul2QBss93KKmIRjs4hrTiM0wtMi6kF9Hj5weSSiOoe1Q52Bj9r3XFx7UwC5o != null
               && !this.m$$k3WklFgRU4CBwzVOlXJTnzHDvDAiyf5Rb3d6DYfcGvfiugY5PDHMbNZAipm7700ZsSyphMn7RGp2k6owJ2Un2JIoWs3PTRkjg) {
               Entity var5 = var1;
               Entity var4 = this.m$$936h14q6I2JPaIpP1xOTzH0V3nyv2AyjyyIydul2QBss93KKmIRjs4hrTiM0wtMi6kF9Hj5weSSiOoe1Q52Bj9r3XFx7UwC5o;
               if (var4.isConnectedThroughVehicle(var5)) {
                  return false;
               }
            }

            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "!mqQ\u0004>!mf\r\b1;&f\u0013\b$<W3LQ";
      g[1] = "T\u000fS_ZlT\u000fD\u0003VcNDD\u001dVvI5\u0015B\u0004=";
      g[2] = ":\u0005*e5\u0005:\u0005=99\n N='9\u001f'?l}`\\";
      g[3] = "D\u001b+\u0004\u0000HD\u001b<X\fG^P<F\fRY!m\u0018Y\u0019";
      g[4] = ">%\u001dd\u007fO>%\n8s@$n\n&sU#\u001fZs'\u001f";
      g[5] = "lU\u0018;LBlU\u000fg@Mv\u001e\u000fy@Xqo_,\u0017\u001e";
      g[6] = "IXw;FnBWft.nLXu";
      g[7] = int.class;
      h[7] = "java/lang/Integer";
      g[8] = float.class;
      h[8] = "java/lang/Float";
      g[9] = "\u0015=\u000f\b\n\u007f\u0015=\u0018T\u0006p\u000fv\u0018J\u0006e\b\u0007I\u0015^";
      g[10] = "G-Zx-lG-M$!c]fM:!vZ\u0017\u001cbs";
      g[11] = "yi\u0012VN/yi\u0005\nB c\"\u0005\u0014B5dSTK\u001abt`\u0007\u000bP\u0019%8V";
      g[12] = "\u000fpfDj\"\u000fpq\u0018f-\u0015;q\u0006f8\u0012J Y?";
      g[13] = double.class;
      h[13] = "java/lang/Double";
      g[14] = "\u007fW\u0011{T3\u007fW\u0006'X<e\u001c\u00069X)bmTc\u000eo";
      g[15] = "\u0001\n5\u0004\\a\u0001\n\"XPn\u001bA\"FP{\u001c0p\u0013\u0002?";
      g[16] = "\u0004bHD%C\u0004b_\u0018)L\u001e)_\u0006)Y\u0019X\rXq\u001d";
      g[17] = "o\u0002\u007fd(fq\ne+`fk\u0000}li}+3{`bzf\u0002}`";
      g[18] = "4_\\r\u0002\u001f4_K.\u000e\u0010.\u0014K0\u000e\u0005)e\u001beY@";
      g[19] = "X\u0005zH\u0004\u001eS\nk\u0007n\u001dG\u0006`L";
      g[20] = long.class;
      h[20] = "java/lang/Long";
      g[21] = "v`md\u0004\u0013v`z8\b\u001cl+z&\b\tkZ(|^L";
      g[22] = boolean.class;
      h[22] = "java/lang/Boolean";
      g[23] = "?4\u0011\u000e|w1=V\u0006{l|<\u001bG$n\u0000>I%yNa\u001fPV#A\u001e\u0004Y+|I\nc\u000f\u0000}j<([7$V\u0018\u0014n1#r<3e Xb\u0003\u001fF&or\u001b\u001a{S^L'+g\u0006d(9\t\b\u0007#,6\u0015G\u0010\u007f@>dj\rlz$\u0004R/[j38\tW\"\\\u00108kQz";
      g[24] = "L'%vRAB.b~UZ\u000f//?\nXs-}]Wx\u0012\fd.\rwm\u0017mSR\u007fyp;xS\\O;oO\n`k\u0007ZI\rDO QXvTp\fr^ADh\tO+pzT8S~J\u001eJ\u001a<\u007f\r\u001aE\u0006shQvMw^uBLW\u0017fWu\\@+=/\fjc+_)T\nLf/OswB\u0018>uo@H*`zSGT\u0004RJVjS\u0016m/^[\u0013\u0006HJOjO2jkLob%Fj\bGU7Q+N\u001fV!Q\"lCl\u0001RQ\u000b}Uu~rlLD\rXbjvp\u0010fUXE{1FtjZr$}h\f\u0019o\u0000bV";
      g[25] = void.class;
      h[25] = "java/lang/Void";
      g[26] = "c}t\u0017|$ac=os(x`a\nr";
      g[27] = "H%\u0015[0\tC*\u0004\u0014\\\nM(\u0006[p";
      g[28] = "t\n)De%z\u0003nLb>7\u0002#\r<\u001dW5ss?+\\\u0005>^?s+]oB@0s\u001fSgZ%**OnD:k\btg\u007f#`\"KJe\u0007C\u001fl\\V$!\u00077Z8\"]\u00035xm\u001fm;A\u001dM!V\fcYJxC<_lT\u001aP7>oE\u0001VW1N}2t\u0000``h";
      g[29] = "Gg\\N6\tLhM\u0001W\u0007GcI[";
      g[30] = "#R\u0005IU(-[BAR3`Z\u000f\u0000y\u00049rNHwq\u0001Zn\u0017P\u0000!SzBr\u007fxpOOE\u0016<\u0000\\P\t),DCru\u0002\u0000QMc~\b\f\u0000^N~\b\u0016sLN]\u0014=V\u007fc}\u0010\u000b@B\u001cq\u000e\u001fU@evp|PCr\n\u001e:gaH[!zb\u001cip\"\u001a\u000eni}";
      g[31] = "Ukb\u000e\u000f\u0002^dsAh\u0000Kos\nS";
      g[32] = "k'*@\u0000\f`(;\u000fc\u0001u.";
      g[33] = "|\u0001Lx^\u001b|\u0001[$R\u0014fJ[:R\u0001a;\u000b`\u0002B";
      g[34] = "-\u000f\tY\u0000]-\u000f\u001e\u0005\fR7D\u001e\u001b\fG05OD^\fg\t\u0011\u0016\u001eG\u001cXNDT";
      g[35] = "%3Eo\u0000\f%3R3\f\u0003?xR-\f\u00168\t\u0000x_W";
      g[36] = "W\u0006_r\u000f9W\u0006H.\u00036MMH0\u0003#J<\u0018iQb";
      g[37] = "=\u001f[o2V=\u001fL3>Y'TL->L %\u0019yi\r";
      g[38] = "R`TCI\u0007LhN\f\u0014\u0006JdCOI!LsGC\n";
      g[39] = "zd\u0018JI\u0012xzQ2F\u001eay\rWG\u001e";
      g[40] = "\u0006.8\u001d\fp\b'\u007f\u0015\u000bkE&2T\u000b(R}n\u0016\u0006O]\u0005Z*\u001c/^\u000fl\u0004Ts3\"P\"]l\u000f\u0000XA=&\t(sGU{\u001e)E\u001dWe\nscC3*\u0000\u001cx)\u0011h\u0019\u001aLA\u001d.\u000e&b\u0017SZS\u0011W$S^'\u0006P\u001e\u0002o#<\u007f1((X{r\u0016\u001c|\u001cxl#\r";
      g[41] = "W\"iYbwW\"~\u0005nxMi~\u001bnmJ\u0018*C9";
      g[42] = "wd6\u0000w\u0015wd!\\{\u001am/!B{\u000fj^s\u0019,H";
      g[43] = ",0\rPL\r,0\u001a\f@\u00026{\u001a\u0012@\u00171\nHI\u0018]";
      g[44] = "\nS\u00024n\b\u0004ZE<i\u0013I[\b}F7T\u0007n\u001fo\u00055\u000eb\u001c7\u0004\taU1iT\u0012\u000fX\u0015P\u0004+ZN\u000bc\u000bR^go})\tZH!33$YN+2Q,YT=i\f/{b\u000bi\u0012_\u0003]>MR\u0004}\u001b\t2W\u0016e\u001b\u0013D\u0017_wC\u0018U\u0014?BA\u001abSPZ\u0014\u000f_";
      g[45] = "%R\u007f\u0018\fB%RhD\u0000M?\u0019hZ\u0000X8h2\u0005R\u001a";
      g[46] = "\u00059\u001d\u0007\u0011~\u00059\n[\u001dq\u001fr\nE\u001dd\u0018\u0003X\u001eI$";
      g[47] = "\bW\u001dC\u0012P\u0006^ZK\u0015KK_\u0017\n4M\u0006FUD\u0001^/\n\u0004x-w]\u0001\u0002xJL\u0015ZzK=X4V^t\u0013f7[\u0000b\u001fN.@zI\u0014e\u0006X\\g(\n=HE\u001fNg-Si]\u0017S\u0014\u007frC#Q\u0010pIJ\rh\u0001^\u0005e\u0001\nU\u0001\u007f@\u0012j\tw\nxIL3z}`\u001e";
      g[48] = "LXFN|>LXQ\u0012p1V\u0013Q\fp$Qb\u000bR&o";
      g[49] = "o=\u001b\u0010fBo=\fLjMuv\fRjXr\u0007^\t2\u0019";
      g[50] = "R>\u007fYz\n\\78Q}\u0011\u00116u\u0010q\u000ee>\u0002vA\u0004f\u001e\u0007PQ\u0007h\n\u0007zX<K/b\u0005zQ\u000f\u00037Q~Qm\u0018\u0017\u0000I<n5'\rz\u0017m9#`G\u0017U\u0014\bvd2k,$@dQTc\u001bWWU{\u0019\u0017V'#R\u0015dl~3lh\u001bWQ5\u000b\u0002%lQ5\n\u0015:{a";
      g[51] = "ED\\8\u0003mEDKd\u000fb_\u000fKz\u000fwX~\u001d%\\5";
      g[52] = "E.x%\u0000^[&bjH^A,z-AE\u0001\t{*M_F `";
      g[53] = ":X{)<t:Xlu0{ \u0013lk0n'b;7d-";
      g[54] = "\"sf\u000b,{ m/t3u9dsK/{#e";
      g[55] = "7vW&\u001955h\u001eY\u0006;,aBf\u001a56`S";
      g[56] = "A:;1\b2A:,m\u0004=[q,s\u0004(\\\u0000y,T";
      g[57] = "vo\u0011#\u0012\\vo\u0006\u007f\u001eSl$\u0006a\u001eFkUV;N\u0004";
      g[58] = "\n7F\"a\r\u000e0Fi^Y\rpM|2kZ7\u0016!g<Q5\u0014x7L\u001bk_}^";
      g[59] = "\u001c[?=_5N\u00100BA*^\u000bh.sw\u0019R1B\u001dzYS3'B7S\u0013\u000f'V|\u001c\tu\u007fEv\u001ak";
      g[60] = "79\u001a\u0001HB~<E\u0019\"T(.0\u0012^V._\u001eC\u0018P\"g\u001bD\\^N1\u001a@EMr&EAR=";
      g[61] = "H<*`o\u001dL;*+PIO{!><{\u001f7ydPBM<&)lU\u0012=1Y";
      g[62] = "\"x@\b\u000eL:rM\u00022\u00164`P\u000b^$g$\f\\2N7b\u000e\u0002IJ>r\u000fl";
      g[63] = "m?)?;\u000b,bo3EU||w5)g.?'kEM)9-k8@inoR+_*ggn<\u0000+p\u0017";
      g[64] = "BHvO\u0000w\u000e_w\u0010fh\u0018Y\r\u001e\u001ar\"B\t\u001b\u0001`\u0002%z\u0011\u00187\u0010^~\u0018\b6~\u0018!\r\u001ay\u0015Ix\u000fX\t";
      g[65] = "m\\0_W\u0014=^kP1\u001a/\u0002\u0014c_\u0000qTf\u0015w\u0000mt\u0003q\u0001\u001aMT7kJ\u001e{u+AO1y~7Sj\u0003XG5Nq3||kUk=\\d4aK=Hg\tkWELV\u0007G\n2}a2\u0014O\u0018D^k\u001dR\u001a?_$c\b.mE\u001f\u0013`>9u$\u001dX\u001dlI2-\f\u0011}\u00105V\b\u0018m\u0011[\u0013]\u0010g\u001f!RA\u0007~.";
      g[66] = "R\u000f\u0011]\u001b\\_OF\u001f\"DBKH\u0000Nv\u0012\u0007\u0016V\u001e!QUW\u0006ZPF\rS\u0019\"BUWD\u0017F\u001e\u001e]Og";
      g[67] = "\u0010G;he \u0014@;#Zt\u0017\u0000066FABllg\u0011G\u001a\"-*z\u0016C oZ";
      g[68] = "T9\u0003T;|P>\u0003\u001f\u0004(S~\b\nh\u001a\u00019RP\u0004#Q9\u000f\u001d84\u000e8\u0018m";
      g[69] = "XR;HEX\\U;\u0003z\f_\u00150\u0016\u0016>\u000bYo@Ji\r\r2\u0018\u001fU\u000eR.\u0018z";
      g[70] = "nFp6%w3\u001d)o@ba^Ge$pa\"zv a|F&=*j\f";
      g[71] = "S8_;{&\u0006bX \u00112R2^$\u0011dP)G,z5\t+\u0005\\,?D'K7}fFe;aw+J+P0.)\b[\u0006:c%F0Wcag6";
      g[72] = "\u0000Gb;\u0019#\u000bSjd&)\u0006Y\u007fnB.\u0013N\u001afB7]\u001cvmV?\u0002#";
      g[73] = "}8\u0012/|f+,\u0018|\u0011y !\u0016r}KteO/\u0011-td\u0015|ag*/\u0010\u0015 %t>\u001fej{?;v$(%.4\u0006nvn+]Fpu& '\u0010d\u007fuM";
      g[74] = "'b\u000e\u001a\u0016@u9K\u0000'I$\"\u0014\u001aK{t`EM\u0016,xgM\u001eN\\29\u0006\u001b'";
      g[75] = "\\^uo\u001d3XYu$\"g[\u0019~1NU\u000b[ f\"h\r\u000e'i\u0013l\n\u000elV";
      g[76] = "\bt\u000e2\u001c\u000bZ?\u0001M\u0002\u0014J$Y!0B\u000fz\u0006rgDX:\u0000#\u001c@Q*\u0001M";
      g[77] = "]\\bGs Y[b\fLtZ\u001bi\u0019 F\nX8BL{\f\f0A}\u007f\u000b\f{~\"~\f\u0000yB5!\r\u0017\t";
      g[78] = "WN{k\u007fdSI{ @0P\tp5,\u0002\u0004E l|U\u0000\u0013b.0>QJ`l@jY\u0017y7|i\u0006\u000byR";
      g[79] = "\u0018K\u000e)\u0000y\bJ\u001d3}'\u0013G\u0000\u0004\u001c?\u000f}\b\u0002\u001a>\u001eE\u0002N\u0010)\u0019\\\u0003w\u0007*\u000fSo\u007fDz\u0017H\u001f5\u001a1\u0012!";
      g[80] = "\u000bu\u001f\u000fB4Bp@\u0017(%\u0013w\f\u0018RK\u0019+J\u0018Ds\u001c,\u000e\u0016(2\u0014|\n\u001fW{\u0011#\u0012u";
      g[81] = "p\u001d\u000fG~cv\u0011\u001fXO=z]\u0005N#\u000f.\u0019\\\u0011tX*O\u001b\u0017!#.F\u000b\u0016Oey_[G4apOZ)r6i\u001f\u000bRv?y\u001eeNs2y\u0010^H\u007f\"f!";
      g[82] = "\u0013\u0015=\u0016\u001bB\u0011Lj\u0003eND\u0000B@\nGUwX@!\u0013(el=[\u0010TspG]H0j=6>Y1Cd\u0003*\u0017\u0019@|K\u0007NQhB4_sUcg5\u0014t2ix@\u0006d\"vo\u001b\u0018`5`p=\u0007I\n\u0016\\E\u0007\u0015$rE\u0000\u000fi\u0017]sD,{\fm\\J^n-NKzXE\u0016\u0012o\u0001\\L\u0006\u0013\u0001G\u0003Y\u0014\\j\u0016Z[V,";
      g[83] = "i0KNJ\u001f6}A\u000ev\u001f=qP\u0011\u001a-j<\u000fOKz`hTL\u001b\u00006|^\u001fv\u00036bJ\u001c\tJ3=Rv";
      g[84] = "ss\u0012*\u0000p2`\u001a30yff\u001b6\\K2'@l\b\u001c:#B2Ylp}\t70-2#\u00188@glh\u001dQ\u0001%2y\u0012!K{y|{`\t%hs\u000b*Wnm\u001a";
      g[85] = "A9`%'(\u0011;;*A&\u0003gS\u001c\u0007\u001bJ,r\u0012(se Q4!zE$1k9\u0006@\"V\u0019\u0000.w\u0012a\u0017\u001d\u000eo%p<>:L*I%\u001c3\u0016\u0015Ao-\u0012K\u0013J\b\u0000~a!vo\u000e(u\fA\u0012&\u001a\u001e\u0002u\u0010*#\u0017{p\f:&W5O\u0015&\u0005\u0014\u0011pm-yK\u000bAW|-Que,x$At\u000bg$'\u0015&q10-FK";
      g[86] = "41/\\'hd3tSAfvo4\u0013\u0018Cf\u0007\u007fN'n+r=C\u0018l\u00069&q\u0006r6\u0001\u0002m>@\u0011\u001b\u0006o.^+s\u001co\u0007C\u0016;&\u0017\u0010Gb\u0019{w0Y;?\t|(9\u000b:\u0001upA\u0006xtJyb??xP;f`y\bJ\u0006i\u00062uH\b_\u0007z&U,?\u0016\f?.+81z{\u001f/?11D\u001fx:9*4U&q<Cy@?=48}I/<Z#&\u0015{;c( \u0017 \u0003";
      g[87] = "E$8lD8A#8'{lBc32\u0017^\u0015$hlD\t\u001e&j6\u0012yTx!3{";
      g[88] = "\u0004OWEc'\u0000HW\u000e\\s\u0003\b\\\u001b0ASD\u0002G\\x\u0001O[\f`o^NL|";
      g[89] = "XC\u0004_#`\n\u0018AE\u0012i[\u0003\u001e_~[\tDG\b#\f\t\u001b\u001cQw0\nD\u0000Q\u0012";
      g[90] = "0\u0012_^K\u00074\u001dR\\&\b\"\u0005TVJ:pF\u000e\u000b&P!\u0007\n_]T(\u0017\u000b1\u001b\u000b=\u0005DZJR?G4";
      g[91] = "up\\H_f#dV\u001b2y(iX\u0015^K|-\u0001K2-|,[\u001bBg\"g^r\u0002y!/U\bTm+|8";
      g[92] = "gaMk6uluE4\tbky5f0 elE,nk`\u0005\u0004n0zouN0{\u007f\u00064\fnjpv~R%o\u0019gaMk6uluE4\t";
      g[93] = "O\u0004>2\u0014B\bE6tr\u001f\u001cQ;D\r*z\u0011\u0019oN\u0015t;\tN/\u0010\u0001E\u0003A.\u001dM\u0006eyM=T\u001e\"Z\t\u0011\u007f@\u001eOM\u0011Z\u0006\u0014GO+\b6$B9D\u000f\r z0!y\u0018\u0007TO\u0019o'aP\u001b\u0000N\u0003#j+7\u0000\u0002de\r@KBaW(!SM844A\b\u000f7\u000bO\u0014NC7pK\u001d^BY6\u001c\u0004\u000e\u0013\"2\u0015\u0014\u000f}";
      g[94] = "-U\u001eMoTwKUE\u0002N$N\u0001NyY\u0003A\u0010Yy4t^\u0012\nlOpW\u0002\u000b\u0002\t'NRZy\r.^S4";
      g[95] = "?xJX\u0017`<'VXr9m`HV\u001e\u000b9$\u0011\u0000rcd~ATN`;bA1M8buM\rNg~u(";
      g[96] = "\u001d\u000e\u0011/-\u0002\u0016\u001a\u0019p\u0012\u0007\u0010\u0006i\"+W\u001f\u0003\u0019hu\u001c\u001ajX*+\r\u0015\u001a\u0012t`\b|[P*q\u0007\f\u0011\u000eatn\u001d\u000e\u0011/-\u0002\u0016\u001a\u0019p\u0012";
      g[97] = "CBBiE_\u0011\tM\u0016[@\u0001\u0012\u0015zi\u0013DMK)>\u0016BOIoRK\u0014H\b\u0016\u0005I\u0007\u0017\u0000i@S\u0001Ir";
      g[98] = "R4Dl\\1\u0004 N?1.\u000f-@1]\u001c[i\u0018g1z[hC?A0\u0005#FV\u0000r[2I&J,\u00107 g\br\u00018P-V9\u0004Q\u00103Uq\u000f+F'_\"b";
      g[99] = "\u0007hYfL\u0015FtN\u007f}\nTxVe\u00118\u0000;\t2Fo\u0006u\u0007\u007f\u0000\u0013CzL9}";
      g[100] = "yz\u001a\u0006\u0006\u001ern\u0012Y9\u0017ezb\u000b\u0000K{w\u0012A^\u0000~\u001e\u0003^AN'r\bJI\u0011\u0018";
      g[101] = "\u0010|S\u0005\u007fnB'\u0016\u001fNg\u0013<I\u0005\"UGp\u0016S~\u0002A$K\u000b+>B{W\u000bN";
      g[102] = "]\u0012\u0010k5i\r\u0010KdSg\u001fL+\u007f\u0014<M[6pkm~\u0000DB\u001dyI\\\u0016\u007fizv\u0007&&\u0013zm\u001cJ$\u0012{k\u001a\u001d{\"9}\u0007?[\u0003sl2\u0016U?x\r_6a)^k/4\"0[V+)F.P\u0003Z\u0006b+~H\t\u0017@\u0014b\tQ6'\u001ckn27):\\\u000e=?\u0019nlM^\u0015bje]_{w<9T\u0010G`c8C`";
      g[103] = "\f\u007f+jp\u0005\u0007k#5O\u0013\ng:*\"iT!?n \u0006\u0006b!+qi\f\u007f+jp\u0005\u0007k#5O";
      g[104] = "D\u001e;O=_\u0014\u001c`@[Q\u0006@*Vfoo\u001d<A\u001d\u007fZ-.P6iU\u0006\u0012|jlZ\u0001,\u007f7wk>-@by\u001b\n\u0016l>nE\u000e6|%\na.\u0017\u0005\u0017fr-5V\u0019MK\u000b\u0019F=nKR\u0015q\u001bzG]a`\u0018\nTW*\u0007\u0000QL\f\rT#pJ&!Q\nz\u0017\u0005\u0000=fZTR>FbSDSP]9\u000f\u0010TiV?\rKl";
      g[105] = "N8\u001d\b@\u0006\u001e:F\u0007&\b\ffKAC4K{\u001b\u001ey\u0012R\u0007\u0018\u0005\u00181br\u0016'Z\u000f\u001d;FEz\u000fR\t\u0007\u0018\u0017\u000fc\b\u0007E\u001e\u0011\u0019:+\u0003k\u000bM\u0003\u001b\"MRgu0\ne\u001dor(\u001eF\u001d\u007f\u0012(&BQ|\u001a)FW(Oq\u000b\u001ee\u0004b0\u0006\nA]y\u0015\u000b&b+\u0019$Gz\u001b\u0003^t\u0018\u0001\u001f\nNuv\u001aDV\u001arO\u0011BTAJ";
      g[106] = "55rI(^|0-QBG+5pv+]'3\u001dXz\u001b!?%]}_/Ss\\yF<od\u0003xQL";
      g[107] = "@r~SdDDu~\u0018[\u0010G5u\r7\"\u0013y.Ueu\u0013qjPk\u000eX;)\u001a?u";
      g[108] = "M-\u0018%\u0017fI*\u0018n(2Jj\u0013{D\u0000\u001b'J$\u0018WIyH{Xk^&Il(";
      g[109] = "w\u0015&\n5E6\t1\u0013\u0004Z$\u0005)\thhpFv^8?v\u001d+\u0007a\u0003uB7\u0007\u0004";
      g[110] = "wISbmmpI\fa\u001dNW\u000ecP|w|\u0015\u000f[ %m6mE\"EJ\u0011Vzx$.6Usl$J6\baTGb(b<bEZ;[j`xQHX=Sq]\u0011}{QfJ\u0019o]EgL&\u0003KYySIP{or/5U\\MZ}OcZ]wY1B8]ls:r\u0001pv~\u000b^8guh\u00042<sb-\u0018I8zr,v";
      g[111] = "bE2o\u001fF2Gi`yH \u001b7T\u001aN~[\u0005x\u0012\u007fFR\u0017{\u0012\u001cR\t+y9o\\n\u0000C2M}t2b8nry8~\u0003R^t\u000bm'n3]4'D}]q\u001bs\u0006H6\f'%\u0002F3H\u0006s4s5qgT>fbt#`'p3K; &rQH\u0014O<b6Q\u0000\u001dDCr\t7f@Jb\bYs\u0016\u0016kGedI\u0017|7";
      g[112] = "AWX\u0001\u000fl\u0013\u001cW~\u0011s\u0003\u0007\u000f\u0012#$E\\TFt'B\u001cPB\u0011x\u000f\u0016\u0010~\u001aqD\u0000\u0018B\r.E\u0017h";
      g[113] = "\u0013\u0005o`CHA^*zrA\u0010Eu`\u001esD\u0006+7K$@_g{\u0002O\u0011\u0006e9r";
      g[114] = "J\u001a\u001f\u0005S2\u0012\t\u0015\u00031-B\u0014D\\]\u001f\u0016U\u001b\u0004\u000bH\u0016SE\u0006RqB\u000eAQ_H";
      g[115] = "N|<\u000beo\u0006lcVUoSj3U9]\u0003)o\te\nOx!\nig[j7WUdQ-4Bis\u000e,#2";
      g[116] = "O\u0003~kYS\u001dX;qhZLCdk\u0004h\u001c\u000f>=h\u000fD[>a\u0012YPQm\f";
      g[117] = "\u0000IC-\u001d\u000e\b\u000fS(oW^X[%\bN>,d&-j\b)g\nU\u000f+.^=1C+\u0018^\u00150]\u0018\u0018}\u0016\u0011\u000e\u001e>@\u001d%b\t\u0014\u001a\u0005\u0017Y\u001d:N0\u0013L0\u0014D-RH4\b\u001co\u0012\b\u000e,\u001b\u000b\u0017\u007f\n\u000f\u001b\u001b+I\u0018\bD9\u0001x6\u001d|n*cOKL/\u0002\\\u00039sT\u001dQ\u0015\u0004^k\u0000\r\u0013\u000b!)W\u000bHM\\$\u0017\\\ntO;TU\u0002HXdUBr";
      g[118] = "o2YEyo|2\r\u0018\u00062z%R@o1\u0000t]X8;{pTH9U";
      g[119] = "JB8%K\u000b\u0018\u0019}?z\u0002I\u0002\"%\u00160\u001dA|r@g\u0019\u00180>\n\fHA2|z";
      g[120] = "\u0001\u001f)\u0016\u0014\u0016@\f!\u000f$\u001f\u0014\n \nH-@H|V\u001azHOy\u000eM\n\u0002\u00112\u000b$K@O#\u0004T\u0001\u001e\u0004&m\u0015C@\u0015)\u001d_\u001d\u000b\u0010@\\\u001dC\u001a\u001f0\u0016C\b\u001fv";
      g[121] = "hj\rA2$0y\u0007GP;`dV\u0018<\t7 \tOm^0~D\u0003 5a'FAP";
      g[122] = "\u001d2'^E+Hh E//\u00197C\b\u0016m\u001b83BH&\u001eQr\u0000\u00167\u0011!8^]2x";
      g[123] = "3~I\u001f\f*a5F`\u00125q.\u001e\f h0~F`\u001dcfwFQ\u0019df<yP\u0012<7#\u0003\u0006\u00066dN\u0017\u000fL?}r\u0000PM(\r";
      g[124] = "vlP\u00048\u0005#6W\u001fR\u0011tt4RkCpfD\u00185\bu\u000f\u0005Zk\u0019z\u007fO\u0004 \u001c\u0013";
      g[125] = ":#\u0006\u0014:#>$\u0006_\u0005w=d\rJiEi(V\u001d<\u0012i \u0012\u00175i\"jQ]a\u0012m~\u001fQuy<'\u001d\u0013\u0005";
      g[126] = "93cn/\u00022'k1\u0010\n51t.pnin\"1y\u001e#0i4\u0010";
      g[127] = "$\r\u0003]\\#/\u0019\u000b\u0002c*8\r{PZv&\u0000\u000b\u001a\u0004=#iJXZ,,\u0019\u0000\u0006\u0011)EXBX\u0000&5\u0012\u001c\u0013\u0005O$\r\u0003]\\#/\u0019\u000b\u0002c";
      g[128] = "@G\bh9\u001c\u0003Z\u000b\u007fA\u0019\u0014ZUu-+C\u0018\u000f*}|CKD~,A\u0004\u001c\b,A";
      g[129] = "PGG\u001e\u001aZ\u0006SMMwE\r^CC\u001bwQ\u0013\u001f$GE\u0004\u0018N^\u0011Q\u000eK#J\u0018\u001b\u0007R\u001f]G\u001a\u0010\"";
      g[130] = "g\u0000v\u0000\ruc\u0007vK2!`G}^^\u00136\u0005!\u0004\u000eD0]oEB/a\u0004m\u00072";
      g[131] = "Xu\u0001>r`Tt\u0012e\u00168\\3\u0003gz\n\npY:(][v\u0007>ug\u000e&\u0001`\u00167\n$Z?'3\r$\u0011\u0000)9S&\u0006<*fO&c?r?X*_<-#XOSerg\\5\u0005qx41$[:{1\t!\\~u]\f)\u0011|f6]p\u0013>\u00166Mw\rq*7R/\u0001\u0000";
      g[132] = "k}]v\u0007q=iW%jn6dY+\u0006\\b(\ttV\u000bd|[%\u000f7g#G%j;>|\u0003!\u0010m*vPL";
      g[133] = "F*oP\u0007;Kj8\u0012>#Vn6\rR\u0011\u0004#n[>7U`nVS#Gv3j";
      g[134] = "IaKoV~MfK$i*N&@1\u0005\u0018\u001ej\u001afirE(\\&\u0002#\u001c*\u001eVV+A3EjUt]3 ";
      g[135] = "\r\b\u001caW\u007f\t\u000f\u001c*h+\nO\u0017?\u0004\u0019]\u000fGbXN\t\\L?\u0018r\u001e\u0003M(h";
      g[136] = "M\u001aY*\u001bc\u001fQVU\u0005|\u000fJ\u000e97!H\u0010QUY,\b\u0012U0\u0006a\u0002Ril\u0001,\tR\t/\u001c/\u001e*";
      g[137] = "':,< [#=,w\u001f\u000f }'bs=w=}=#j4g(\u007fu\u0015}bwg\u001f";
      g[138] = "j\u0010#(AOj\u0014yi=Tl2u7RQz\u0002\u00126R\u000ep\u001e.!\r\u000fgn";
      g[139] = "#\u001b\u000efGf{\b\u0004`%y+\u0015U?IK\u007fT\nf\u001e\u001c!\fWdFf4P\t5%%{\u0012\rd@z6\u0018MX\u0018z4\u0015E3I#6W5";
      g[140] = "wTqo6\u0011'V*`P\u001f5\nDDi!%hT^\u000f\u001bVzGOi\u0016X\u007fgW/\"ST[,\u001c\u0007&|AR:\u0014u\u007f~w/8[H@w\u0011\u001c|\u001dAD\u0016\ny\u0019ZD0!{Ey]+FwF$\".\u0016wZsm6\u001a J\\w\u001c'X\u001f_p)AiM!&\u001f<R\u0017{\u001do\u001e{O\u007f!lAgO\u001a >\u0004'Ha$7\u0014&&$q?\u001e(\\em(\u0007\u0019";
      g[141] = "\f\u0007&\"N|\\\u0005}-(rNY*2fv.'\u0017\u001cCT:E=obE\u0001-1)iZ.N<3yS\u0002)}\u001dcY_3v\u001fmm0\u000f\u0016=x]3\u0019\u0013\byz)\u000bp\u0016\u0017y\u000f/\b\u0013E[(,.\u000eT&)\u0015|0\u0013~\u00050 ino\u000e4v\fr]Z%u\u0016BKZ6\u000fP\u0015y\u001cK#+\u0011p\fJMnDx\u0006D7/Xo\u001fu";
      g[142] = "*m&yf{.j&2Y/-*-'5\u001dzmvyiJqot#0:;1?&Y";
      g[143] = "\u001f@sB1mITy\u0011\\rBYw\u001f0@\u0016\u001d.D\\&\u0016\u001ct\u0011,lHWqxlrK\u001fz\u0002:fAL\u0017";
      g[144] = "i,\u0017\"aM32\\*\fW`7\b!w@\rt\u000b%2Cvp\u000253-0'\u001bebV4.\u000bd\f";
      g[145] = "\tdv0\u001a$\rcv{%p\u000e#}nIB^`%4%(\u0005-ayNy\\/#\t\u0018s\u0011#mbI*\u0013a\u001d";
      g[146] = "o9Q\u0018wp7*[\u001e\u0015og7\nAy]3vU\u0018*\nr6\u0005[*{d%\u001a\u001a\u0015dep\rV)s:q\u001a&";
      g[147] = "\u0013]GS\u0003-\u0018IO\f<:\u000fS?^\u0005x\u0011PO\u0014[3\u00149\u000eV\u0005\"\u001bID\bN'r\b\u0006V_(\u0002BX\u001dZA\u0013]GS\u0003-\u0018IO\f<";
      g[148] = "\u0011-/3([\u001a9'l\u0017^\u001c%WutY\u0000,+lmW\u000fI6ko\u000bO%=\u007fgTp";
      g[149] = "\u0011\u001cd|H\u001d\u0013E3i6\u0011F\t:V\nKR\u001fhzT\u000e)f\u0013H\u000f>\ni7@P\u000e'\u001c\u0018[oO\u0017\u001a!Ik\b1eghN=PH:mS\u0012\u0012|9vG\u0015:j9w\u007f\t8|` VK[x#@qL3j\u001bkY)WX\u0016@X\n$\u0018\u0019)YO1O\u0015qnMWu4\u0010\u000b\u001a\u0014\u001b6k\u000f\u0013\u0004\u001aX/R\u0016\u0003@d,\r\n\u0003%";
      g[150] = "7\f%\n$>~\tz\u0012N$'\u0012JIv!$\r8\nr!1\u001bJ\t(.4\u00005@-q,j";
      g[151] = "+R'UR\u001fy\u0019(*L\u0000i\u0002pF~T*]+\u0010)V*_,SE\u000b|Xm*\u0012\to\u0007eUW\u0013iY\u0017";
      g[152] = "P\u0015\u001af\u001ca\u0002N_|-hSU\u0000fAZ\u0004\u0015Q;\u0014\rT\u0012\u000b8\u0012<P\u0015\u000bs-";
      g[153] = "8s\b\u001eR\"hqS\u00114,z-?,e\"\u0004<\u00050R(6b\n\fU4\u0018P:\tx3\no_\u0001Is\u001aJ:\u0010x/.h\u001b\u0013}\u00029D\u001aWU5+S[\u0011\r6=SR3Q\f\u001dP!To5i|\u00023^$\u0011Z\u00125d\u0010\fd%\u0007W\u001b-D\u00045H\u00128\u007f\u0018S\u000b\u000f\u001c`&l^r=8\\]Zu=sc]\rp5h\u0013\u0017S;0\u0001RU\r*?q\u0018\u000bF/V0ZUW &z\u0004\u001eRIg8Z\u000f]9-f\u0011\n4xo8\u0000\u0005D21s\u0005lZ&mf\u0013PMylqc]\rp5h\u0013\u0017S;0\u0001\u0003\u000e\u000fsn8\b\b\r(V";
      g[154] = ",aP`wQw)[-\u001e[*vDqwW\u0013xDas1#~\u001b{n\r4!\u001al\u001e";
      g[155] = "*=*\u000f7%#i+\u00066Ghi6\"o(wi\u0003\u001bh<\u00135sRj.c\u007f-\u0019oG\"=s\b`7hc8\r\tv*=)\u0002y<tv,k8~*g#\u001br abJR0'w:([d&~;J";
      g[156] = "4NJA2(0IJ\n\r|3\tA\u001faNcK\u0010E\r$8\u0007]\bfua\u0005\u001fx0\u007f,\tQ\u0013a&.K!";
      g[157] = "]:?0H\u0013[6//yMWz59\u0015\u007f\u0003>lfC(\u000b?l=\u0010XAa'8y\u0019\u0003?67\tS]t3^H\u0011\u0003e<.\u0002OH`U9EBT7n?IRK\u0006";
      g[158] = "SF2-\u0019|\u0012U:4)uFS;1EG\u0012\u0012`k\u0016\u0010\u001a\u0016b5@`PH)0)-EQe8R)LAdV";
      g[159] = "$f,^3NtdwQU@f8\u001bl\u0004N\u0018)!p3D*w.L4X\u0004E\u001eI\u0019_\u0016z{A(\u001f\u0006_\u001eP\u0019C2}?S\u001cn%Q>\u00174Y7F\u007fQlZ!Fvs0`\u0001E\u0005\u0014\u000eYui&s?H\rO6u\u0005|\u0010q\u0001G6w1Q u)~$j<\u0013jc\u0000u\u0002,:^ w8\u0016)^t*G\u001dl\u001c)}7W2W,\u0014v\u0015lF#d<K'CJt%\u0017o\u001ds\u007f#\u00154%";
      g[160] = "\n3#WO\u0012K +N\u007f\u001b\u001f&*K\u0013)Kgq\u001cC~CcsO\u0016\u000e\t=8J\u007fC\u001c$tB\u0004G\u00154u,";
      g[161] = "\u001eWs4\u001eR\u001aPs\u007f!\u0006\u0019\u0010xjM4I\\\"<!S\u0011\b\"`[\u0005\u0005\u0002q\r";
      g[162] = "N2tA\\V\u001cy{>BI\fb#Rp\u001eA9y>\u001e\u001e\u000e?!W^E\u001d98>";
      g[163] = "\u0012]zG&hR\u0006iA?\u0001N\nx\u001a$m|^>Cy:+Zj\u0004}oP^c\u0014|\u0001\u0016\tzD-z\u0012\u0000jECoD\\c\n\u007fx\u001b]tz";
   }

   static {
      long[] var18 = new long[]{
         -8088591300174511989L,
         430456048815939644L,
         -5812534632087405990L,
         -645243999340113303L,
         -1387567845047237480L,
         3682166077069493112L,
         -2743880208276760382L,
         7188676392470911960L,
         7392751901594833293L,
         -7539640523622525287L,
         4778504408104093877L,
         3385639067189522250L,
         -6845852158005612340L,
         3356028606863167024L,
         6589035847733674414L,
         4997505018112507060L,
         -1560589005853013693L,
         5679367074560458997L,
         -8334941087331969561L,
         6735072170962364662L,
         -2917063006441633661L,
         2229251578133028738L,
         4818936274391282519L,
         -8106666192380078738L,
         -6944219644771713127L,
         -8478796824825133254L,
         6905751615947155164L,
         4509633268516394192L,
         9121904531102368667L,
         -4962896927862919595L,
         6877657961743982462L,
         -2988740671644460122L,
         8842322302738598560L,
         5242218978880192772L,
         -7570799419102281085L,
         7419691056933035423L,
         -4675512293915244361L,
         424388478758599198L,
         5961928137677191650L,
         -8570134439177470886L,
         -74342555813895431L,
         -6416967218016165332L,
         -6964580483241298581L,
         9086001433872654686L,
         -5649204884819029442L,
         -363872345830398559L,
         -8613601171911434131L,
         8242269257062463141L,
         -8215457704770459378L,
         -5222240958787711280L,
         3081768649315235047L,
         -216451194344152375L,
         8214605699768843595L,
         8575971511706723267L,
         -8219700816789829206L,
         6823259482013088893L,
         -1423955479034857785L,
         -5803813519156296518L,
         3171573249258115704L,
         5031564860896437415L,
         5737296492489691144L,
         783410297483399940L,
         -3153099382291478347L,
         4671611409217809363L,
         -5836970680648060782L,
         2983575688096345309L,
         5246379816808111490L
      };
      c = var18;
      Integer[] var19 = new Integer[67];
      d = var19;
      long[] var20 = new long[]{
         3492670048243821668L,
         6784257207696373901L,
         6800422929957618453L,
         8614406651370113626L,
         9083368034408570603L,
         7084754359290804130L,
         -7623094150549980908L,
         406586760118884413L,
         6238548911086828457L,
         30922450936796192L,
         -987650400325665164L,
         4217286110642568797L,
         5059070642036269092L,
         4174316092200946415L,
         -1703237771922203476L,
         5155397718016635537L,
         5642399499939159328L,
         4349609126514027196L,
         8847882498171210909L,
         7071703098126332255L,
         6860060885899479350L,
         4967952480697227169L,
         1005102311840085674L,
         3673712650436162780L,
         6051318842796388410L,
         3432233113792255085L,
         1641720356140295706L,
         7111124857108963720L,
         5775766200813703608L,
         1894576621797253861L,
         6832252609053488695L,
         2045241039600427601L,
         3380614360789107189L,
         2280871419452385330L,
         2366875904431314425L,
         74579559935807224L,
         7909868011669946883L,
         3995987916984023397L,
         2545193491619074976L,
         3826850599010253979L,
         -4051181967995696328L,
         542222367441982707L,
         -8085719710618525498L,
         -1697713956126816878L
      };
      e = var20;
      Long[] var21 = new Long[44];
      f = var21;
      Object[] var22 = new Object[]{
         "!mqQ\u0004>!mf\r\b1;&f\u0013\b$<W3LQ",
         "T\u000fS_ZlT\u000fD\u0003VcNDD\u001dVvI5\u0015B\u0004=",
         ":\u0005*e5\u0005:\u0005=99\n N='9\u001f'?l}`\\",
         "D\u001b+\u0004\u0000HD\u001b<X\fG^P<F\fRY!m\u0018Y\u0019",
         ">%\u001dd\u007fO>%\n8s@$n\n&sU#\u001fZs'\u001f",
         "lU\u0018;LBlU\u000fg@Mv\u001e\u000fy@Xqo_,\u0017\u001e",
         "IXw;FnBWft.nLXu",
         int.class,
         float.class,
         "\u0015=\u000f\b\n\u007f\u0015=\u0018T\u0006p\u000fv\u0018J\u0006e\b\u0007I\u0015^",
         "G-Zx-lG-M$!c]fM:!vZ\u0017\u001cbs",
         "yi\u0012VN/yi\u0005\nB c\"\u0005\u0014B5dSTK\u001abt`\u0007\u000bP\u0019%8V",
         "\u000fpfDj\"\u000fpq\u0018f-\u0015;q\u0006f8\u0012J Y?",
         double.class,
         "\u007fW\u0011{T3\u007fW\u0006'X<e\u001c\u00069X)bmTc\u000eo",
         "\u0001\n5\u0004\\a\u0001\n\"XPn\u001bA\"FP{\u001c0p\u0013\u0002?",
         "\u0004bHD%C\u0004b_\u0018)L\u001e)_\u0006)Y\u0019X\rXq\u001d",
         "o\u0002\u007fd(fq\ne+`fk\u0000}li}+3{`bzf\u0002}`",
         "4_\\r\u0002\u001f4_K.\u000e\u0010.\u0014K0\u000e\u0005)e\u001beY@",
         "X\u0005zH\u0004\u001eS\nk\u0007n\u001dG\u0006`L",
         long.class,
         "v`md\u0004\u0013v`z8\b\u001cl+z&\b\tkZ(|^L",
         boolean.class,
         "?4\u0011\u000e|w1=V\u0006{l|<\u001bG$n\u0000>I%yNa\u001fPV#A\u001e\u0004Y+|I\nc\u000f\u0000}j<([7$V\u0018\u0014n1#r<3e Xb\u0003\u001fF&or\u001b\u001a{S^L'+g\u0006d(9\t\b\u0007#,6\u0015G\u0010\u007f@>dj\rlz$\u0004R/[j38\tW\"\\\u00108kQz",
         "L'%vRAB.b~UZ\u000f//?\nXs-}]Wx\u0012\fd.\rwm\u0017mSR\u007fyp;xS\\O;oO\n`k\u0007ZI\rDO QXvTp\fr^ADh\tO+pzT8S~J\u001eJ\u001a<\u007f\r\u001aE\u0006shQvMw^uBLW\u0017fWu\\@+=/\fjc+_)T\nLf/OswB\u0018>uo@H*`zSGT\u0004RJVjS\u0016m/^[\u0013\u0006HJOjO2jkLob%Fj\bGU7Q+N\u001fV!Q\"lCl\u0001RQ\u000b}Uu~rlLD\rXbjvp\u0010fUXE{1FtjZr$}h\f\u0019o\u0000bV",
         void.class,
         "c}t\u0017|$ac=os(x`a\nr",
         "H%\u0015[0\tC*\u0004\u0014\\\nM(\u0006[p",
         "t\n)De%z\u0003nLb>7\u0002#\r<\u001dW5ss?+\\\u0005>^?s+]oB@0s\u001fSgZ%**OnD:k\btg\u007f#`\"KJe\u0007C\u001fl\\V$!\u00077Z8\"]\u00035xm\u001fm;A\u001dM!V\fcYJxC<_lT\u001aP7>oE\u0001VW1N}2t\u0000``h",
         "Gg\\N6\tLhM\u0001W\u0007GcI[",
         "#R\u0005IU(-[BAR3`Z\u000f\u0000y\u00049rNHwq\u0001Zn\u0017P\u0000!SzBr\u007fxpOOE\u0016<\u0000\\P\t),DCru\u0002\u0000QMc~\b\f\u0000^N~\b\u0016sLN]\u0014=V\u007fc}\u0010\u000b@B\u001cq\u000e\u001fU@evp|PCr\n\u001e:gaH[!zb\u001cip\"\u001a\u000eni}",
         "Ukb\u000e\u000f\u0002^dsAh\u0000Kos\nS",
         "k'*@\u0000\f`(;\u000fc\u0001u.",
         "|\u0001Lx^\u001b|\u0001[$R\u0014fJ[:R\u0001a;\u000b`\u0002B",
         "-\u000f\tY\u0000]-\u000f\u001e\u0005\fR7D\u001e\u001b\fG05OD^\fg\t\u0011\u0016\u001eG\u001cXNDT",
         "%3Eo\u0000\f%3R3\f\u0003?xR-\f\u00168\t\u0000x_W",
         "W\u0006_r\u000f9W\u0006H.\u00036MMH0\u0003#J<\u0018iQb",
         "=\u001f[o2V=\u001fL3>Y'TL->L %\u0019yi\r",
         "R`TCI\u0007LhN\f\u0014\u0006JdCOI!LsGC\n",
         "zd\u0018JI\u0012xzQ2F\u001eay\rWG\u001e",
         "\u0006.8\u001d\fp\b'\u007f\u0015\u000bkE&2T\u000b(R}n\u0016\u0006O]\u0005Z*\u001c/^\u000fl\u0004Ts3\"P\"]l\u000f\u0000XA=&\t(sGU{\u001e)E\u001dWe\nscC3*\u0000\u001cx)\u0011h\u0019\u001aLA\u001d.\u000e&b\u0017SZS\u0011W$S^'\u0006P\u001e\u0002o#<\u007f1((X{r\u0016\u001c|\u001cxl#\r",
         "W\"iYbwW\"~\u0005nxMi~\u001bnmJ\u0018*C9",
         "wd6\u0000w\u0015wd!\\{\u001am/!B{\u000fj^s\u0019,H",
         ",0\rPL\r,0\u001a\f@\u00026{\u001a\u0012@\u00171\nHI\u0018]",
         "\nS\u00024n\b\u0004ZE<i\u0013I[\b}F7T\u0007n\u001fo\u00055\u000eb\u001c7\u0004\taU1iT\u0012\u000fX\u0015P\u0004+ZN\u000bc\u000bR^go})\tZH!33$YN+2Q,YT=i\f/{b\u000bi\u0012_\u0003]>MR\u0004}\u001b\t2W\u0016e\u001b\u0013D\u0017_wC\u0018U\u0014?BA\u001abSPZ\u0014\u000f_",
         "%R\u007f\u0018\fB%RhD\u0000M?\u0019hZ\u0000X8h2\u0005R\u001a",
         "\u00059\u001d\u0007\u0011~\u00059\n[\u001dq\u001fr\nE\u001dd\u0018\u0003X\u001eI$",
         "\bW\u001dC\u0012P\u0006^ZK\u0015KK_\u0017\n4M\u0006FUD\u0001^/\n\u0004x-w]\u0001\u0002xJL\u0015ZzK=X4V^t\u0013f7[\u0000b\u001fN.@zI\u0014e\u0006X\\g(\n=HE\u001fNg-Si]\u0017S\u0014\u007frC#Q\u0010pIJ\rh\u0001^\u0005e\u0001\nU\u0001\u007f@\u0012j\tw\nxIL3z}`\u001e",
         "LXFN|>LXQ\u0012p1V\u0013Q\fp$Qb\u000bR&o",
         "o=\u001b\u0010fBo=\fLjMuv\fRjXr\u0007^\t2\u0019",
         "R>\u007fYz\n\\78Q}\u0011\u00116u\u0010q\u000ee>\u0002vA\u0004f\u001e\u0007PQ\u0007h\n\u0007zX<K/b\u0005zQ\u000f\u00037Q~Qm\u0018\u0017\u0000I<n5'\rz\u0017m9#`G\u0017U\u0014\bvd2k,$@dQTc\u001bWWU{\u0019\u0017V'#R\u0015dl~3lh\u001bWQ5\u000b\u0002%lQ5\n\u0015:{a",
         "ED\\8\u0003mEDKd\u000fb_\u000fKz\u000fwX~\u001d%\\5",
         "E.x%\u0000^[&bjH^A,z-AE\u0001\t{*M_F `",
         ":X{)<t:Xlu0{ \u0013lk0n'b;7d-",
         "\"sf\u000b,{ m/t3u9dsK/{#e",
         "7vW&\u001955h\u001eY\u0006;,aBf\u001a56`S",
         "A:;1\b2A:,m\u0004=[q,s\u0004(\\\u0000y,T",
         "vo\u0011#\u0012\\vo\u0006\u007f\u001eSl$\u0006a\u001eFkUV;N\u0004",
         "\n7F\"a\r\u000e0Fi^Y\rpM|2kZ7\u0016!g<Q5\u0014x7L\u001bk_}^",
         "\u001c[?=_5N\u00100BA*^\u000bh.sw\u0019R1B\u001dzYS3'B7S\u0013\u000f'V|\u001c\tu\u007fEv\u001ak",
         "79\u001a\u0001HB~<E\u0019\"T(.0\u0012^V._\u001eC\u0018P\"g\u001bD\\^N1\u001a@EMr&EAR=",
         "H<*`o\u001dL;*+PIO{!><{\u001f7ydPBM<&)lU\u0012=1Y",
         "\"x@\b\u000eL:rM\u00022\u00164`P\u000b^$g$\f\\2N7b\u000e\u0002IJ>r\u000fl",
         "m?)?;\u000b,bo3EU||w5)g.?'kEM)9-k8@inoR+_*ggn<\u0000+p\u0017",
         "BHvO\u0000w\u000e_w\u0010fh\u0018Y\r\u001e\u001ar\"B\t\u001b\u0001`\u0002%z\u0011\u00187\u0010^~\u0018\b6~\u0018!\r\u001ay\u0015Ix\u000fX\t",
         "m\\0_W\u0014=^kP1\u001a/\u0002\u0014c_\u0000qTf\u0015w\u0000mt\u0003q\u0001\u001aMT7kJ\u001e{u+AO1y~7Sj\u0003XG5Nq3||kUk=\\d4aK=Hg\tkWELV\u0007G\n2}a2\u0014O\u0018D^k\u001dR\u001a?_$c\b.mE\u001f\u0013`>9u$\u001dX\u001dlI2-\f\u0011}\u00105V\b\u0018m\u0011[\u0013]\u0010g\u001f!RA\u0007~.",
         "R\u000f\u0011]\u001b\\_OF\u001f\"DBKH\u0000Nv\u0012\u0007\u0016V\u001e!QUW\u0006ZPF\rS\u0019\"BUWD\u0017F\u001e\u001e]Og",
         "\u0010G;he \u0014@;#Zt\u0017\u0000066FABllg\u0011G\u001a\"-*z\u0016C oZ",
         "T9\u0003T;|P>\u0003\u001f\u0004(S~\b\nh\u001a\u00019RP\u0004#Q9\u000f\u001d84\u000e8\u0018m",
         "XR;HEX\\U;\u0003z\f_\u00150\u0016\u0016>\u000bYo@Ji\r\r2\u0018\u001fU\u000eR.\u0018z",
         "nFp6%w3\u001d)o@ba^Ge$pa\"zv a|F&=*j\f",
         "S8_;{&\u0006bX \u00112R2^$\u0011dP)G,z5\t+\u0005\\,?D'K7}fFe;aw+J+P0.)\b[\u0006:c%F0Wcag6",
         "\u0000Gb;\u0019#\u000bSjd&)\u0006Y\u007fnB.\u0013N\u001afB7]\u001cvmV?\u0002#",
         "}8\u0012/|f+,\u0018|\u0011y !\u0016r}KteO/\u0011-td\u0015|ag*/\u0010\u0015 %t>\u001fej{?;v$(%.4\u0006nvn+]Fpu& '\u0010d\u007fuM",
         "'b\u000e\u001a\u0016@u9K\u0000'I$\"\u0014\u001aK{t`EM\u0016,xgM\u001eN\\29\u0006\u001b'",
         "\\^uo\u001d3XYu$\"g[\u0019~1NU\u000b[ f\"h\r\u000e'i\u0013l\n\u000elV",
         "\bt\u000e2\u001c\u000bZ?\u0001M\u0002\u0014J$Y!0B\u000fz\u0006rgDX:\u0000#\u001c@Q*\u0001M",
         "]\\bGs Y[b\fLtZ\u001bi\u0019 F\nX8BL{\f\f0A}\u007f\u000b\f{~\"~\f\u0000yB5!\r\u0017\t",
         "WN{k\u007fdSI{ @0P\tp5,\u0002\u0004E l|U\u0000\u0013b.0>QJ`l@jY\u0017y7|i\u0006\u000byR",
         "\u0018K\u000e)\u0000y\bJ\u001d3}'\u0013G\u0000\u0004\u001c?\u000f}\b\u0002\u001a>\u001eE\u0002N\u0010)\u0019\\\u0003w\u0007*\u000fSo\u007fDz\u0017H\u001f5\u001a1\u0012!",
         "\u000bu\u001f\u000fB4Bp@\u0017(%\u0013w\f\u0018RK\u0019+J\u0018Ds\u001c,\u000e\u0016(2\u0014|\n\u001fW{\u0011#\u0012u",
         "p\u001d\u000fG~cv\u0011\u001fXO=z]\u0005N#\u000f.\u0019\\\u0011tX*O\u001b\u0017!#.F\u000b\u0016Oey_[G4apOZ)r6i\u001f\u000bRv?y\u001eeNs2y\u0010^H\u007f\"f!",
         "\u0013\u0015=\u0016\u001bB\u0011Lj\u0003eND\u0000B@\nGUwX@!\u0013(el=[\u0010TspG]H0j=6>Y1Cd\u0003*\u0017\u0019@|K\u0007NQhB4_sUcg5\u0014t2ix@\u0006d\"vo\u001b\u0018`5`p=\u0007I\n\u0016\\E\u0007\u0015$rE\u0000\u000fi\u0017]sD,{\fm\\J^n-NKzXE\u0016\u0012o\u0001\\L\u0006\u0013\u0001G\u0003Y\u0014\\j\u0016Z[V,",
         "i0KNJ\u001f6}A\u000ev\u001f=qP\u0011\u001a-j<\u000fOKz`hTL\u001b\u00006|^\u001fv\u00036bJ\u001c\tJ3=Rv",
         "ss\u0012*\u0000p2`\u001a30yff\u001b6\\K2'@l\b\u001c:#B2Ylp}\t70-2#\u00188@glh\u001dQ\u0001%2y\u0012!K{y|{`\t%hs\u000b*Wnm\u001a",
         "A9`%'(\u0011;;*A&\u0003gS\u001c\u0007\u001bJ,r\u0012(se Q4!zE$1k9\u0006@\"V\u0019\u0000.w\u0012a\u0017\u001d\u000eo%p<>:L*I%\u001c3\u0016\u0015Ao-\u0012K\u0013J\b\u0000~a!vo\u000e(u\fA\u0012&\u001a\u001e\u0002u\u0010*#\u0017{p\f:&W5O\u0015&\u0005\u0014\u0011pm-yK\u000bAW|-Que,x$At\u000bg$'\u0015&q10-FK",
         "41/\\'hd3tSAfvo4\u0013\u0018Cf\u0007\u007fN'n+r=C\u0018l\u00069&q\u0006r6\u0001\u0002m>@\u0011\u001b\u0006o.^+s\u001co\u0007C\u0016;&\u0017\u0010Gb\u0019{w0Y;?\t|(9\u000b:\u0001upA\u0006xtJyb??xP;f`y\bJ\u0006i\u00062uH\b_\u0007z&U,?\u0016\f?.+81z{\u001f/?11D\u001fx:9*4U&q<Cy@?=48}I/<Z#&\u0015{;c( \u0017 \u0003",
         "E$8lD8A#8'{lBc32\u0017^\u0015$hlD\t\u001e&j6\u0012yTx!3{",
         "\u0004OWEc'\u0000HW\u000e\\s\u0003\b\\\u001b0ASD\u0002G\\x\u0001O[\f`o^NL|",
         "XC\u0004_#`\n\u0018AE\u0012i[\u0003\u001e_~[\tDG\b#\f\t\u001b\u001cQw0\nD\u0000Q\u0012",
         "0\u0012_^K\u00074\u001dR\\&\b\"\u0005TVJ:pF\u000e\u000b&P!\u0007\n_]T(\u0017\u000b1\u001b\u000b=\u0005DZJR?G4",
         "up\\H_f#dV\u001b2y(iX\u0015^K|-\u0001K2-|,[\u001bBg\"g^r\u0002y!/U\bTm+|8",
         "gaMk6uluE4\tbky5f0 elE,nk`\u0005\u0004n0zouN0{\u007f\u00064\fnjpv~R%o\u0019gaMk6uluE4\t",
         "O\u0004>2\u0014B\bE6tr\u001f\u001cQ;D\r*z\u0011\u0019oN\u0015t;\tN/\u0010\u0001E\u0003A.\u001dM\u0006eyM=T\u001e\"Z\t\u0011\u007f@\u001eOM\u0011Z\u0006\u0014GO+\b6$B9D\u000f\r z0!y\u0018\u0007TO\u0019o'aP\u001b\u0000N\u0003#j+7\u0000\u0002de\r@KBaW(!SM844A\b\u000f7\u000bO\u0014NC7pK\u001d^BY6\u001c\u0004\u000e\u0013\"2\u0015\u0014\u000f}",
         "-U\u001eMoTwKUE\u0002N$N\u0001NyY\u0003A\u0010Yy4t^\u0012\nlOpW\u0002\u000b\u0002\t'NRZy\r.^S4",
         "?xJX\u0017`<'VXr9m`HV\u001e\u000b9$\u0011\u0000rcd~ATN`;bA1M8buM\rNg~u(",
         "\u001d\u000e\u0011/-\u0002\u0016\u001a\u0019p\u0012\u0007\u0010\u0006i\"+W\u001f\u0003\u0019hu\u001c\u001ajX*+\r\u0015\u001a\u0012t`\b|[P*q\u0007\f\u0011\u000eatn\u001d\u000e\u0011/-\u0002\u0016\u001a\u0019p\u0012",
         "CBBiE_\u0011\tM\u0016[@\u0001\u0012\u0015zi\u0013DMK)>\u0016BOIoRK\u0014H\b\u0016\u0005I\u0007\u0017\u0000i@S\u0001Ir",
         "R4Dl\\1\u0004 N?1.\u000f-@1]\u001c[i\u0018g1z[hC?A0\u0005#FV\u0000r[2I&J,\u00107 g\br\u00018P-V9\u0004Q\u00103Uq\u000f+F'_\"b",
         "\u0007hYfL\u0015FtN\u007f}\nTxVe\u00118\u0000;\t2Fo\u0006u\u0007\u007f\u0000\u0013CzL9}",
         "yz\u001a\u0006\u0006\u001ern\u0012Y9\u0017ezb\u000b\u0000K{w\u0012A^\u0000~\u001e\u0003^AN'r\bJI\u0011\u0018",
         "\u0010|S\u0005\u007fnB'\u0016\u001fNg\u0013<I\u0005\"UGp\u0016S~\u0002A$K\u000b+>B{W\u000bN",
         "]\u0012\u0010k5i\r\u0010KdSg\u001fL+\u007f\u0014<M[6pkm~\u0000DB\u001dyI\\\u0016\u007fizv\u0007&&\u0013zm\u001cJ$\u0012{k\u001a\u001d{\"9}\u0007?[\u0003sl2\u0016U?x\r_6a)^k/4\"0[V+)F.P\u0003Z\u0006b+~H\t\u0017@\u0014b\tQ6'\u001ckn27):\\\u000e=?\u0019nlM^\u0015bje]_{w<9T\u0010G`c8C`",
         "\f\u007f+jp\u0005\u0007k#5O\u0013\ng:*\"iT!?n \u0006\u0006b!+qi\f\u007f+jp\u0005\u0007k#5O",
         "D\u001e;O=_\u0014\u001c`@[Q\u0006@*Vfoo\u001d<A\u001d\u007fZ-.P6iU\u0006\u0012|jlZ\u0001,\u007f7wk>-@by\u001b\n\u0016l>nE\u000e6|%\na.\u0017\u0005\u0017fr-5V\u0019MK\u000b\u0019F=nKR\u0015q\u001bzG]a`\u0018\nTW*\u0007\u0000QL\f\rT#pJ&!Q\nz\u0017\u0005\u0000=fZTR>FbSDSP]9\u000f\u0010TiV?\rKl",
         "N8\u001d\b@\u0006\u001e:F\u0007&\b\ffKAC4K{\u001b\u001ey\u0012R\u0007\u0018\u0005\u00181br\u0016'Z\u000f\u001d;FEz\u000fR\t\u0007\u0018\u0017\u000fc\b\u0007E\u001e\u0011\u0019:+\u0003k\u000bM\u0003\u001b\"MRgu0\ne\u001dor(\u001eF\u001d\u007f\u0012(&BQ|\u001a)FW(Oq\u000b\u001ee\u0004b0\u0006\nA]y\u0015\u000b&b+\u0019$Gz\u001b\u0003^t\u0018\u0001\u001f\nNuv\u001aDV\u001arO\u0011BTAJ",
         "55rI(^|0-QBG+5pv+]'3\u001dXz\u001b!?%]}_/Ss\\yF<od\u0003xQL",
         "@r~SdDDu~\u0018[\u0010G5u\r7\"\u0013y.Ueu\u0013qjPk\u000eX;)\u001a?u",
         "M-\u0018%\u0017fI*\u0018n(2Jj\u0013{D\u0000\u001b'J$\u0018WIyH{Xk^&Il(",
         "w\u0015&\n5E6\t1\u0013\u0004Z$\u0005)\thhpFv^8?v\u001d+\u0007a\u0003uB7\u0007\u0004",
         "wISbmmpI\fa\u001dNW\u000ecP|w|\u0015\u000f[ %m6mE\"EJ\u0011Vzx$.6Usl$J6\baTGb(b<bEZ;[j`xQHX=Sq]\u0011}{QfJ\u0019o]EgL&\u0003KYySIP{or/5U\\MZ}OcZ]wY1B8]ls:r\u0001pv~\u000b^8guh\u00042<sb-\u0018I8zr,v",
         "bE2o\u001fF2Gi`yH \u001b7T\u001aN~[\u0005x\u0012\u007fFR\u0017{\u0012\u001cR\t+y9o\\n\u0000C2M}t2b8nry8~\u0003R^t\u000bm'n3]4'D}]q\u001bs\u0006H6\f'%\u0002F3H\u0006s4s5qgT>fbt#`'p3K; &rQH\u0014O<b6Q\u0000\u001dDCr\t7f@Jb\bYs\u0016\u0016kGedI\u0017|7",
         "AWX\u0001\u000fl\u0013\u001cW~\u0011s\u0003\u0007\u000f\u0012#$E\\TFt'B\u001cPB\u0011x\u000f\u0016\u0010~\u001aqD\u0000\u0018B\r.E\u0017h",
         "\u0013\u0005o`CHA^*zrA\u0010Eu`\u001esD\u0006+7K$@_g{\u0002O\u0011\u0006e9r",
         "J\u001a\u001f\u0005S2\u0012\t\u0015\u00031-B\u0014D\\]\u001f\u0016U\u001b\u0004\u000bH\u0016SE\u0006RqB\u000eAQ_H",
         "N|<\u000beo\u0006lcVUoSj3U9]\u0003)o\te\nOx!\nig[j7WUdQ-4Bis\u000e,#2",
         "O\u0003~kYS\u001dX;qhZLCdk\u0004h\u001c\u000f>=h\u000fD[>a\u0012YPQm\f",
         "\u0000IC-\u001d\u000e\b\u000fS(oW^X[%\bN>,d&-j\b)g\nU\u000f+.^=1C+\u0018^\u00150]\u0018\u0018}\u0016\u0011\u000e\u001e>@\u001d%b\t\u0014\u001a\u0005\u0017Y\u001d:N0\u0013L0\u0014D-RH4\b\u001co\u0012\b\u000e,\u001b\u000b\u0017\u007f\n\u000f\u001b\u001b+I\u0018\bD9\u0001x6\u001d|n*cOKL/\u0002\\\u00039sT\u001dQ\u0015\u0004^k\u0000\r\u0013\u000b!)W\u000bHM\\$\u0017\\\ntO;TU\u0002HXdUBr",
         "o2YEyo|2\r\u0018\u00062z%R@o1\u0000t]X8;{pTH9U",
         "JB8%K\u000b\u0018\u0019}?z\u0002I\u0002\"%\u00160\u001dA|r@g\u0019\u00180>\n\fHA2|z",
         "\u0001\u001f)\u0016\u0014\u0016@\f!\u000f$\u001f\u0014\n \nH-@H|V\u001azHOy\u000eM\n\u0002\u00112\u000b$K@O#\u0004T\u0001\u001e\u0004&m\u0015C@\u0015)\u001d_\u001d\u000b\u0010@\\\u001dC\u001a\u001f0\u0016C\b\u001fv",
         "hj\rA2$0y\u0007GP;`dV\u0018<\t7 \tOm^0~D\u0003 5a'FAP",
         "\u001d2'^E+Hh E//\u00197C\b\u0016m\u001b83BH&\u001eQr\u0000\u00167\u0011!8^]2x",
         "3~I\u001f\f*a5F`\u00125q.\u001e\f h0~F`\u001dcfwFQ\u0019df<yP\u0012<7#\u0003\u0006\u00066dN\u0017\u000fL?}r\u0000PM(\r",
         "vlP\u00048\u0005#6W\u001fR\u0011tt4RkCpfD\u00185\bu\u000f\u0005Zk\u0019z\u007fO\u0004 \u001c\u0013",
         ":#\u0006\u0014:#>$\u0006_\u0005w=d\rJiEi(V\u001d<\u0012i \u0012\u00175i\"jQ]a\u0012m~\u001fQuy<'\u001d\u0013\u0005",
         "93cn/\u00022'k1\u0010\n51t.pnin\"1y\u001e#0i4\u0010",
         "$\r\u0003]\\#/\u0019\u000b\u0002c*8\r{PZv&\u0000\u000b\u001a\u0004=#iJXZ,,\u0019\u0000\u0006\u0011)EXBX\u0000&5\u0012\u001c\u0013\u0005O$\r\u0003]\\#/\u0019\u000b\u0002c",
         "@G\bh9\u001c\u0003Z\u000b\u007fA\u0019\u0014ZUu-+C\u0018\u000f*}|CKD~,A\u0004\u001c\b,A",
         "PGG\u001e\u001aZ\u0006SMMwE\r^CC\u001bwQ\u0013\u001f$GE\u0004\u0018N^\u0011Q\u000eK#J\u0018\u001b\u0007R\u001f]G\u001a\u0010\"",
         "g\u0000v\u0000\ruc\u0007vK2!`G}^^\u00136\u0005!\u0004\u000eD0]oEB/a\u0004m\u00072",
         "Xu\u0001>r`Tt\u0012e\u00168\\3\u0003gz\n\npY:(][v\u0007>ug\u000e&\u0001`\u00167\n$Z?'3\r$\u0011\u0000)9S&\u0006<*fO&c?r?X*_<-#XOSerg\\5\u0005qx41$[:{1\t!\\~u]\f)\u0011|f6]p\u0013>\u00166Mw\rq*7R/\u0001\u0000",
         "k}]v\u0007q=iW%jn6dY+\u0006\\b(\ttV\u000bd|[%\u000f7g#G%j;>|\u0003!\u0010m*vPL",
         "F*oP\u0007;Kj8\u0012>#Vn6\rR\u0011\u0004#n[>7U`nVS#Gv3j",
         "IaKoV~MfK$i*N&@1\u0005\u0018\u001ej\u001afirE(\\&\u0002#\u001c*\u001eVV+A3EjUt]3 ",
         "\r\b\u001caW\u007f\t\u000f\u001c*h+\nO\u0017?\u0004\u0019]\u000fGbXN\t\\L?\u0018r\u001e\u0003M(h",
         "M\u001aY*\u001bc\u001fQVU\u0005|\u000fJ\u000e97!H\u0010QUY,\b\u0012U0\u0006a\u0002Ril\u0001,\tR\t/\u001c/\u001e*",
         "':,< [#=,w\u001f\u000f }'bs=w=}=#j4g(\u007fu\u0015}bwg\u001f",
         "j\u0010#(AOj\u0014yi=Tl2u7RQz\u0002\u00126R\u000ep\u001e.!\r\u000fgn",
         "#\u001b\u000efGf{\b\u0004`%y+\u0015U?IK\u007fT\nf\u001e\u001c!\fWdFf4P\t5%%{\u0012\rd@z6\u0018MX\u0018z4\u0015E3I#6W5",
         "wTqo6\u0011'V*`P\u001f5\nDDi!%hT^\u000f\u001bVzGOi\u0016X\u007fgW/\"ST[,\u001c\u0007&|AR:\u0014u\u007f~w/8[H@w\u0011\u001c|\u001dAD\u0016\ny\u0019ZD0!{Ey]+FwF$\".\u0016wZsm6\u001a J\\w\u001c'X\u001f_p)AiM!&\u001f<R\u0017{\u001do\u001e{O\u007f!lAgO\u001a >\u0004'Ha$7\u0014&&$q?\u001e(\\em(\u0007\u0019",
         "\f\u0007&\"N|\\\u0005}-(rNY*2fv.'\u0017\u001cCT:E=obE\u0001-1)iZ.N<3yS\u0002)}\u001dcY_3v\u001fmm0\u000f\u0016=x]3\u0019\u0013\byz)\u000bp\u0016\u0017y\u000f/\b\u0013E[(,.\u000eT&)\u0015|0\u0013~\u00050 ino\u000e4v\fr]Z%u\u0016BKZ6\u000fP\u0015y\u001cK#+\u0011p\fJMnDx\u0006D7/Xo\u001fu",
         "*m&yf{.j&2Y/-*-'5\u001dzmvyiJqot#0:;1?&Y",
         "\u001f@sB1mITy\u0011\\rBYw\u001f0@\u0016\u001d.D\\&\u0016\u001ct\u0011,lHWqxlrK\u001fz\u0002:fAL\u0017",
         "i,\u0017\"aM32\\*\fW`7\b!w@\rt\u000b%2Cvp\u000253-0'\u001bebV4.\u000bd\f",
         "\tdv0\u001a$\rcv{%p\u000e#}nIB^`%4%(\u0005-ayNy\\/#\t\u0018s\u0011#mbI*\u0013a\u001d",
         "o9Q\u0018wp7*[\u001e\u0015og7\nAy]3vU\u0018*\nr6\u0005[*{d%\u001a\u001a\u0015dep\rV)s:q\u001a&",
         "\u0013]GS\u0003-\u0018IO\f<:\u000fS?^\u0005x\u0011PO\u0014[3\u00149\u000eV\u0005\"\u001bID\bN'r\b\u0006V_(\u0002BX\u001dZA\u0013]GS\u0003-\u0018IO\f<",
         "\u0011-/3([\u001a9'l\u0017^\u001c%WutY\u0000,+lmW\u000fI6ko\u000bO%=\u007fgTp",
         "\u0011\u001cd|H\u001d\u0013E3i6\u0011F\t:V\nKR\u001fhzT\u000e)f\u0013H\u000f>\ni7@P\u000e'\u001c\u0018[oO\u0017\u001a!Ik\b1eghN=PH:mS\u0012\u0012|9vG\u0015:j9w\u007f\t8|` VK[x#@qL3j\u001bkY)WX\u0016@X\n$\u0018\u0019)YO1O\u0015qnMWu4\u0010\u000b\u001a\u0014\u001b6k\u000f\u0013\u0004\u001aX/R\u0016\u0003@d,\r\n\u0003%",
         "7\f%\n$>~\tz\u0012N$'\u0012JIv!$\r8\nr!1\u001bJ\t(.4\u00005@-q,j",
         "+R'UR\u001fy\u0019(*L\u0000i\u0002pF~T*]+\u0010)V*_,SE\u000b|Xm*\u0012\to\u0007eUW\u0013iY\u0017",
         "P\u0015\u001af\u001ca\u0002N_|-hSU\u0000fAZ\u0004\u0015Q;\u0014\rT\u0012\u000b8\u0012<P\u0015\u000bs-",
         "8s\b\u001eR\"hqS\u00114,z-?,e\"\u0004<\u00050R(6b\n\fU4\u0018P:\tx3\no_\u0001Is\u001aJ:\u0010x/.h\u001b\u0013}\u00029D\u001aWU5+S[\u0011\r6=SR3Q\f\u001dP!To5i|\u00023^$\u0011Z\u00125d\u0010\fd%\u0007W\u001b-D\u00045H\u00128\u007f\u0018S\u000b\u000f\u001c`&l^r=8\\]Zu=sc]\rp5h\u0013\u0017S;0\u0001RU\r*?q\u0018\u000bF/V0ZUW &z\u0004\u001eRIg8Z\u000f]9-f\u0011\n4xo8\u0000\u0005D21s\u0005lZ&mf\u0013PMylqc]\rp5h\u0013\u0017S;0\u0001\u0003\u000e\u000fsn8\b\b\r(V",
         ",aP`wQw)[-\u001e[*vDqwW\u0013xDas1#~\u001b{n\r4!\u001al\u001e",
         "*=*\u000f7%#i+\u00066Ghi6\"o(wi\u0003\u001bh<\u00135sRj.c\u007f-\u0019oG\"=s\b`7hc8\r\tv*=)\u0002y<tv,k8~*g#\u001br abJR0'w:([d&~;J",
         "4NJA2(0IJ\n\r|3\tA\u001faNcK\u0010E\r$8\u0007]\bfua\u0005\u001fx0\u007f,\tQ\u0013a&.K!",
         "]:?0H\u0013[6//yMWz59\u0015\u007f\u0003>lfC(\u000b?l=\u0010XAa'8y\u0019\u0003?67\tS]t3^H\u0011\u0003e<.\u0002OH`U9EBT7n?IRK\u0006",
         "SF2-\u0019|\u0012U:4)uFS;1EG\u0012\u0012`k\u0016\u0010\u001a\u0016b5@`PH)0)-EQe8R)LAdV",
         "$f,^3NtdwQU@f8\u001bl\u0004N\u0018)!p3D*w.L4X\u0004E\u001eI\u0019_\u0016z{A(\u001f\u0006_\u001eP\u0019C2}?S\u001cn%Q>\u00174Y7F\u007fQlZ!Fvs0`\u0001E\u0005\u0014\u000eYui&s?H\rO6u\u0005|\u0010q\u0001G6w1Q u)~$j<\u0013jc\u0000u\u0002,:^ w8\u0016)^t*G\u001dl\u001c)}7W2W,\u0014v\u0015lF#d<K'CJt%\u0017o\u001ds\u007f#\u00154%",
         "\n3#WO\u0012K +N\u007f\u001b\u001f&*K\u0013)Kgq\u001cC~CcsO\u0016\u000e\t=8J\u007fC\u001c$tB\u0004G\u00154u,",
         "\u001eWs4\u001eR\u001aPs\u007f!\u0006\u0019\u0010xjM4I\\\"<!S\u0011\b\"`[\u0005\u0005\u0002q\r",
         "N2tA\\V\u001cy{>BI\fb#Rp\u001eA9y>\u001e\u001e\u000e?!W^E\u001d98>",
         "\u0012]zG&hR\u0006iA?\u0001N\nx\u001a$m|^>Cy:+Zj\u0004}oP^c\u0014|\u0001\u0016\tzD-z\u0012\u0000jECoD\\c\n\u007fx\u001b]tz"
      };
      g = var22;
      String[] var23 = new String[164];
      var23[7] = "java/lang/Integer";
      var23[8] = "java/lang/Float";
      var23[13] = "java/lang/Double";
      var23[20] = "java/lang/Long";
      var23[22] = "java/lang/Boolean";
      var23[25] = "java/lang/Void";
      h = var23;
   }

   private enum MioEnum0072 {
      HAND,
      THROWN,
      PERSISTENT,
      EXPLOSIVE;

      // $VF: synthetic method
      private static MioType0070.MioEnum0072[] m$$jOXZhoIBDFG8ARmCZQSM7Qc1wWwblvJ9kYWnERk8EIguewruf4oFMfSaySAYwsGfSfMIzyCkaOX5Am88UcyALslstyjwW14XK() {
         return new MioType0070.MioEnum0072[]{HAND, THROWN, PERSISTENT, EXPLOSIVE};
      }
   }
}
