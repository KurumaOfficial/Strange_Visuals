package me.mioclient;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Stream;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.thrown.SplashPotionEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.CollisionView;
import net.minecraft.world.World;

public class AutoPotModule extends Module {
   private MioType0042 m$$Q6zbw3ZEDA1ELVkp29pf6LBGqY8cxQ8L6C67xrnglp6qSC4aWmOxb7jjWPE072qHXlUheguRrJvJJ4SzYs61RMPEk5ywcqBay;
   private MioType0042 m$$ESdq4ltveuLQW8vhMk1or1ZAx44RNFwOZeTPZTkwzcyhcLGqmjNgYDRdA5pCKovnVApf4LcmBDYDNFVmWnS7geraIHe40JcA0;
   private MioType0042 m$$9D83h2Bic6W8eni3YlcMgoJKZIR5BmwpLVi6i9IgVdlBLTl28gWSo4SQs88jpuwkhaoBekfFfh6whVUNqKro2A1jZn8BSeRWw;
   private MioType0042 m$$rD1pLmLwd63CfUe1w9wF2g8bjkCC6FoaeyrkvZ9Ae4crhFogRbhoLBcw7M5VYPMDggN1LOrAUOfP6bUpqPF18Zk3boPsrRPxS;
   private MioType0042 m$$v0CQGbXiWCf4dV62KK22wsNTrmbrypZO8roopzIiUkIo03JhLJ90lpEBQMw97EpABVig2yOf92dVIbV6Rv4EOYE4SsqP5PN85;
   private MioType0042 m$$181gtOG1vd5Qi1NU4xZ1JiLdmd821aJmUcteQUUCM89Tq9jtjE8WhnqrcU9SxekEzosrTtLGYImAQwxDrFXNkjdqLiUekyoMo;
   private MioType0042 m$$kVSeo2u4Qj6UURu05ZPcB9xqXT5aJcj5vYrLOi66pzi0pJZAdrlFOwgA7zzYVW4hmzoi3CRQiRhz7qa1Dqu2Sbf1986qklnzM;
   private final MioType0557 m$$ZaoOhOo0KOZKPw6T2cRSyUlc4LTSDDMXVgxlYKoV36LIJNiDQdnUkzbDKhJhSenULEzP45rzJUXpt3eGpPaeZmnrk9VlzUcQg;
   private static int protectionSeed = -1423097376;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoPotModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      AutoPotModule var2 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var2);
      this.m$$ZaoOhOo0KOZKPw6T2cRSyUlc4LTSDDMXVgxlYKoV36LIJNiDQdnUkzbDKhJhSenULEzP45rzJUXpt3eGpPaeZmnrk9VlzUcQg = new MioType0557();
      MioType0042 var10000 = this.m$$rD1pLmLwd63CfUe1w9wF2g8bjkCC6FoaeyrkvZ9Ae4crhFogRbhoLBcw7M5VYPMDggN1LOrAUOfP6bUpqPF18Zk3boPsrRPxS;
      String var10001 = recoveredText$2();
      MioEnum0731 var5 = MioEnum0731.MAX;
      String var4 = var10001;
      MioType0042 var3 = var10000;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
      var10000 = this.m$$v0CQGbXiWCf4dV62KK22wsNTrmbrypZO8roopzIiUkIo03JhLJ90lpEBQMw97EpABVig2yOf92dVIbV6Rv4EOYE4SsqP5PN85;
      var10001 = recoveredText$2();
      MioEnum0731 var8 = MioEnum0731.MAX;
      String var7 = var10001;
      MioType0042 var6 = var10000;
      var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
      RegistryEntry var9 = Potions.HEALING;
      Potion var21 = (Potion)var9.value();
      RegistryEntry var10 = Potions.STRONG_HEALING;
      Potion var12 = (Potion)var10.value();
      Potion var11 = var21;
      List var1 = List.of(var11, var12);
      int var14 = -1247798321;
      MioType0042 var13 = this.m$$Q6zbw3ZEDA1ELVkp29pf6LBGqY8cxQ8L6C67xrnglp6qSC4aWmOxb7jjWPE072qHXlUheguRrJvJJ4SzYs61RMPEk5ywcqBay;
      Set var22 = (Set)var13.m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(var14);
      List var16 = var1;
      Set var15 = var22;
      var15.addAll(var16);
      MioType0042 var17 = this.m$$Q6zbw3ZEDA1ELVkp29pf6LBGqY8cxQ8L6C67xrnglp6qSC4aWmOxb7jjWPE072qHXlUheguRrJvJJ4SzYs61RMPEk5ywcqBay;
      Set var23 = (Set)var17.getValue();
      List var19 = var1;
      Set var18 = var23;
      var18.addAll(var19);
   }

   @MioContract0703
   private void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(MioType0516 var1) {
      int var7 = 806099473;
      MioType0042 var6 = this.m$$rD1pLmLwd63CfUe1w9wF2g8bjkCC6FoaeyrkvZ9Ae4crhFogRbhoLBcw7M5VYPMDggN1LOrAUOfP6bUpqPF18Zk3boPsrRPxS;
      if (!var6.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var7)) {
         int var8 = 805030793;
         float var10000 = MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var8);
         MioType0042 var9 = this.m$$rD1pLmLwd63CfUe1w9wF2g8bjkCC6FoaeyrkvZ9Ae4crhFogRbhoLBcw7M5VYPMDggN1LOrAUOfP6bUpqPF18Zk3boPsrRPxS;
         Integer var10 = (Integer)var9.getValue();
         if (var10000 > var10.intValue()) {
            return;
         }
      }

      int var12 = 806099473;
      MioType0042 var11 = this.m$$v0CQGbXiWCf4dV62KK22wsNTrmbrypZO8roopzIiUkIo03JhLJ90lpEBQMw97EpABVig2yOf92dVIbV6Rv4EOYE4SsqP5PN85;
      if (!var11.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var12)) {
         Predicate<ItemStack> var48 = var0 -> {
            Item var2x = Items.TOTEM_OF_UNDYING;
            ItemStack var1x = var0;
            return var1x.isOf(var2x);
         };
         int var14 = -1219961081;
         Predicate<ItemStack> lambdaLocal13 = var48;
         int var49 = MioType1253.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(lambdaLocal13, var14);
         MioType0042 var15 = this.m$$v0CQGbXiWCf4dV62KK22wsNTrmbrypZO8roopzIiUkIo03JhLJ90lpEBQMw97EpABVig2yOf92dVIbV6Rv4EOYE4SsqP5PN85;
         Integer var16 = (Integer)var15.getValue();
         if (var49 > var16) {
            return;
         }
      }

      MioType0557 var50 = this.m$$ZaoOhOo0KOZKPw6T2cRSyUlc4LTSDDMXVgxlYKoV36LIJNiDQdnUkzbDKhJhSenULEzP45rzJUXpt3eGpPaeZmnrk9VlzUcQg;
      MioType0042 var17 = this.m$$ESdq4ltveuLQW8vhMk1or1ZAx44RNFwOZeTPZTkwzcyhcLGqmjNgYDRdA5pCKovnVApf4LcmBDYDNFVmWnS7geraIHe40JcA0;
      Integer var18 = (Integer)var17.getValue();
      long var10001 = var18.intValue();
      int var22 = -368287667;
      long var20 = var10001;
      MioType0557 var19 = var50;
      if (var19.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var20, var22)) {
         int var24 = 1047536425;
         AutoPotModule var23 = this;
         if (!var23.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR(var24)) {
            ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var51 = ((Entity)var25).getBoundingBox();
            long var26 = -4611686018427387904L;
            double var33 = 0.0;
            double var31 = -2.0;
            double var29 = 0.0;
            Box var28 = var51;
            Box var2 = var28.stretch(var29, var31, var33);
            ClientPlayerEntity var35 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((LivingEntity)var35).isGliding()) {
               Box var38 = var2;
               ClientPlayerEntity var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ClientWorld var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               if (!((CollisionView)var36).isBlockSpaceEmpty((Entity)var37, var38)) {
                  int var40 = -406251761;
                  AutoPotModule var39 = this;
                  int var3 = var39.m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(var40);

                  for (int var4 = 0; var4 < var3; var4++) {
                     MioType0042 var41 = this.m$$Q6zbw3ZEDA1ELVkp29pf6LBGqY8cxQ8L6C67xrnglp6qSC4aWmOxb7jjWPE072qHXlUheguRrJvJJ4SzYs61RMPEk5ywcqBay;
                     Collection var52 = (Collection)var41.getValue();
                     int var44 = 1872914903;
                     Collection var43 = var52;
                     AutoPotModule var42 = this;
                     boolean var5 = var42.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var43, var44);
                     if (!var5) {
                        break;
                     }
                  }

                  MioType0042 var45 = this.m$$kVSeo2u4Qj6UURu05ZPcB9xqXT5aJcj5vYrLOi66pzi0pJZAdrlFOwgA7zzYVW4hmzoi3CRQiRhz7qa1Dqu2Sbf1986qklnzM;
                  Boolean var46 = (Boolean)var45.getValue();
                  if (var46) {
                     AutoPotModule var47 = this;
                     var47.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
                  }

                  return;
               }
            }
         }
      }
   }

   public boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Collection var1, int var2) {
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var7 = ((PlayerEntity)var6).getInventory();
      int var3 = var7.getSelectedSlot();
      Predicate<ItemStack> var10000 = var2x -> {
         Collection var5x = var1;
         ItemStack var4x = var2x;
         AutoPotModule var3x = this;
         return var3x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4x, var5x);
      };
      boolean var9 = true;
      Predicate<ItemStack> lambdaLocal8 = var10000;
      MioType1253.MioType1254 var4 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         lambdaLocal8, var9
      );
      MioType1253.MioType1254 var10 = var4;
      if (!var10.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S()) {
         return false;
      }

      int var11 = ((-210924534 + (protectionSeed - var2) >>> 6 | -210924534 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
      int var13 = Integer.reverseBytes(var11) ^ protectionSeed;
      AutoPotModule var12 = this;
      float[] var5 = var12.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q(var13);
      MioType1253.MioType1254 var14 = var4;
      MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14);
      MioType1253.MioType1254 var15 = var4;
      Hand var10001 = var15.c();
      float var10002 = var5[0];
      float var19 = var5[1];
      float var18 = var10002;
      Hand var17 = var10001;
      AutoPotModule var16 = this;
      var16.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var17, var18, var19);
      MioEnum0366 var22 = MioEnum0366.INTERACT;
      Hand var21 = Hand.MAIN_HAND;
      MioType0038 var20 = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
      var20.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var21, var22);
      MioType1253.MioType1254 var23 = var4;
      ItemStack var33 = var23.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV();
      MioType1253.MioType1254 var24 = var4;
      Hand var27 = var24.c();
      ItemStack var26 = var33;
      AutoPotModule var25 = this;
      var25.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26, var27);
      MioType1253.MioType1254 var29 = var4;
      int var28 = var3;
      MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29);
      int var32 = (((-963330981 ^ var2 + 5) + 15 >>> 15 | (-963330981 ^ var2 + 5) + 15 << 17) ^ protectionSeed) - 5;
      float[] var31 = var5;
      MioType0626 var30 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
      var30.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31, var32);
      return true;
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Hand var1, float var2, float var3) {
      int var5 = 1079249820;
      PlayerInteractItemC2SPacket var4 = new PlayerInteractItemC2SPacket(
         var1, MioType1000.m$$7OsbogrPnWsOIIG7ktJfl7wFZglrBSzUIDmwXZt1yCrD7H7OfxdlqNkWbwYJ3a7WqnfGKWYkWSF9ZmgDg1Wz7ThlNzqfwF1pA(var5), var2, var3
      );
      PlayerInteractItemC2SPacket var6 = var4;
      MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Packet)var6);
      PlayerInteractItemC2SPacket var7 = var4;
      MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var7);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var1, Hand var2) {
      Hand var9 = var2;
      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ClientWorld var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ItemStack var6 = var1;
      ItemStack var4;
      if (var6.use((World)var7, (PlayerEntity)var8, var9) instanceof Success var5) {
         Success var10 = var5;
         var4 = var10.getNewHandStack();
      } else {
         Hand var12 = var2;
         ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var4 = ((LivingEntity)var11).getStackInHand(var12);
      }

      if (var4 != var1) {
         ItemStack var15 = var4;
         Hand var14 = var2;
         ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((LivingEntity)var13).setStackInHand(var14, var15);
      }
   }

   private int m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(int var1) {
      MioType0042 var6 = this.m$$Q6zbw3ZEDA1ELVkp29pf6LBGqY8cxQ8L6C67xrnglp6qSC4aWmOxb7jjWPE072qHXlUheguRrJvJJ4SzYs61RMPEk5ywcqBay;
      Set var7 = (Set)var6.getValue();
      Stream var10000 = var7.stream();
      Predicate<Potion> lambdaLocal9 = this::m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ;
      Stream var8 = var10000;
      if (!var8.anyMatch(lambdaLocal9)) {
         return 1;
      }

      int var2 = 0;

      for (int var3 = 0;
         var3
            < ((1290033589 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var1) & 0xFF);
         var3++
      ) {
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var22 = ((PlayerEntity)var10).getInventory();
         int var12 = var3;
         PlayerInventory var11 = var22;
         ItemStack var4 = var11.getStack(var12);
         int var14 = (-926419609 ^ var1 >>> 4) - 1397422204 ^ protectionSeed & var1;
         ItemStack var13 = var4;
         Potion var5 = m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var13, var14);
         if (var5 != null) {
            Potion var16 = var5;
            AutoPotModule var15 = this;
            if (var15.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var16)) {
               var2++;
            }
         }
      }

      MioType0042 var17 = this.m$$9D83h2Bic6W8eni3YlcMgoJKZIR5BmwpLVi6i9IgVdlBLTl28gWSo4SQs88jpuwkhaoBekfFfh6whVUNqKro2A1jZn8BSeRWw;
      Integer var18 = (Integer)var17.getValue();
      int var21 = var18;
      byte var20 = 1;
      int var19 = var2;
      return MathHelper.clamp(var19, var20, var21);
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Potion var1) {
      RegistryEntry var2 = Potions.HEALING;
      if (var1 != var2.value()) {
         RegistryEntry var3 = Potions.STRONG_HEALING;
         if (var1 != var3.value()) {
            return false;
         }
      }

      return true;
   }

   private float[] m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q(int var1) {
      ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var2 = ((Entity)var14).getEyePos();
      ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var16 = ((Entity)var15).getEntityPos();
      BlockPos var3 = BlockPos.ofFloored((Position)var16);
      MioType0332 var10000 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
      ClientPlayerEntity var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      int var17 = -474954567;
      int var10002 = (Integer.reverseBytes(var17) ^ var1 - 37) + 43 << 16;
      int var18 = -474954567;
      int var19 = (var10002 | (Integer.reverseBytes(var18) ^ var1 - 37) + 43 >>> 16) ^ -1423097335;
      int var22 = Integer.reverse(var19) - 37;
      ClientPlayerEntity var21 = var10001;
      MioType0332 var20 = var10000;
      Box var4 = var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((PlayerEntity)var21, var22);
      Box var23 = var4;
      Vec3d var5 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23);
      int var25 = (-724063403 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      Vec3d var24 = var5;
      float[] var6 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var24, var25);
      int var27 = (int)(1021710204L ^ var1 >>> 8);
      MioType0265 var26 = MioClient.m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb;
      double var94 = var26.m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF(var27);
      long var28 = 4624633867356078080L;
      Vec3d var98;
      if (var94 > 15.0) {
         float var95 = var6[1];
         float var31 = var6[0];
         float var30 = var95;
         Vec3d var96 = Vec3d.fromPolar(var30, var31);
         long var32 = 4616189618054758400L;
         double var35 = 4.0;
         Vec3d var34 = var96;
         Vec3d var97 = var34.multiply(var35);
         Vec3d var38 = var2;
         Vec3d var37 = var97;
         var98 = var37.add(var38);
      } else {
         ClientPlayerEntity var39 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var99 = ((Entity)var39).getEntityPos();
         long var40 = -4646453807679537152L;
         double var47 = 0.0;
         double var45 = -0.01F;
         double var43 = 0.0;
         Vec3d var42 = var99;
         var98 = var42.add(var43, var45, var47);
      }

      Vec3d var7 = var98;
      MioType0462.MioType0463 var49 = new MioType0462.MioType0463(var2, var7);
      MioType0462 var8 = var49.m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR();
      MioType0462 var50 = var8;
      BlockHitResult var51 = MioType0744.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var50);
      if (var51.getType() != Type.MISS) {
         float[] var108 = new float[(-1280543838 + (~var1 & protectionSeed) ^ var1 >>> 3) - -1397422208];
         var108[0] = var6[0];
         var108[1] = var6[1];
         return var108;
      } else {
         ClientPlayerEntity var52 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Box var9 = ((Entity)var52).getBoundingBox();
         double var54 = var9.minY;
         Box var53 = var9;
         Box var100 = var53.withMaxY(var54);
         long var56 = -4616189618054758400L;
         double var63 = 0.0;
         double var61 = -1.0;
         double var59 = 0.0;
         Box var58 = var100;
         Box var10 = var58.stretch(var59, var61, var63);
         double var66 = var9.maxY;
         Box var65 = var9;
         Box var101 = var65.withMinY(var66);
         long var68 = 4607182418800017408L;
         double var75 = 0.0;
         double var73 = 1.0;
         double var71 = 0.0;
         Box var70 = var101;
         Box var11 = var70.stretch(var71, var73, var75);
         ClientPlayerEntity var77 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var12 = ((Entity)var77).getEntityPos();
         Box var78 = var10;
         Stream var102 = BlockPos.stream(var78);
         Box var79 = var11;
         Stream var81 = BlockPos.stream(var79);
         Stream var80 = var102;
         Stream var103 = Stream.concat(var80, var81);
         Function<BlockPos, BlockPos> lambdaLocal83 = BlockPos::toImmutable;
         Stream var82 = var103;
         Stream var104 = var82.map(lambdaLocal83);
         Predicate<BlockPos> lambdaLocal85 = MioType1312::m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5;
         Stream var84 = var104;
         Stream var105 = var84.filter(lambdaLocal85);
         ToDoubleFunction<BlockPos> lambdaLocal86 = var1x -> {
            double var7x = var12.z;
            double var5x = var12.y;
            double var3x = var12.x;
            BlockPos var2x = var1x;
            return ((Vec3i)var2x).getSquaredDistanceFromCenter(var3x, var5x, var7x);
         };
         Comparator var88 = Comparator.comparingDouble(lambdaLocal86);
         Stream var87 = var105;
         Optional var106 = var87.min(var88);
         BlockPos var90 = var3;
         Optional var89 = var106;
         BlockPos var13 = ((net.minecraft.util.math.BlockPos) (java.lang.Object) (var89.orElse(var90)));
         BlockPos var91 = var13;
         Vec3d var107 = var91.toCenterPos();
         int var93 = 1484688558 - (1423097375 | var1) ^ var1 >>> 1;
         Vec3d var92 = var107;
         return MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var92, var93);
      }
   }

   public boolean m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR(int var1) {
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var10000 = ((Entity)var5).getBoundingBox();
      long var6 = 4613937818241073152L;
      double var9 = 3.0;
      Box var8 = var10000;
      Box var2 = var8.expand(var9);
      ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var12 = var11.getEntities();
      Iterator var3 = var12.iterator();

      while (true) {
         Iterator var13 = var3;
         if (!var13.hasNext()) {
            return false;
         }

         Iterator var14 = var3;
         Entity var4 = (Entity)var14.next();
         if (var4 instanceof SplashPotionEntity) {
            Entity var15 = var4;
            Vec3d var17 = var15.getEntityPos();
            Box var16 = var2;
            if (var16.contains(var17)) {
               return true;
            }
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var1, Collection var2) {
      int var8 = -797349221;
      ItemStack var7 = var1;
      Potion var3 = m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var7, var8);
      if (var3 == null) {
         return false;
      }

      Potion var9 = var3;
      List var10 = var9.getEffects();
      if (var10.isEmpty()) {
         return false;
      }

      boolean var4 = false;
      Potion var11 = var3;
      List var12 = var11.getEffects();
      Iterator var5 = var12.iterator();

      while (true) {
         Iterator var13 = var5;
         if (!var13.hasNext()) {
            Potion var21 = var3;
            Collection var20 = var2;
            return var20.contains(var21) && var4;
         }

         Iterator var14 = var5;
         StatusEffectInstance var6 = (StatusEffectInstance)var14.next();
         ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         StatusEffectInstance var15 = var6;
         RegistryEntry var17 = var15.getEffectType();
         ClientPlayerEntity var16 = var10000;
         if (((LivingEntity)var16).hasStatusEffect(var17)) {
            MioType0042 var18 = this.m$$181gtOG1vd5Qi1NU4xZ1JiLdmd821aJmUcteQUUCM89Tq9jtjE8WhnqrcU9SxekEzosrTtLGYImAQwxDrFXNkjdqLiUekyoMo;
            Boolean var19 = (Boolean)var18.getValue();
            if (!var19) {
               continue;
            }
         }

         var4 = true;
      }
   }

   private static Potion m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(ItemStack var0, int var1) {
      Item var5 = Items.SPLASH_POTION;
      ItemStack var4 = var0;
      if (!var4.isOf(var5)) {
         return null;
      }

      ComponentType var7 = DataComponentTypes.POTION_CONTENTS;
      ItemStack var6 = var0;
      PotionContentsComponent var2 = (PotionContentsComponent)((ComponentHolder)var6).get(var7);
      if (var2 == null) {
         return null;
      }

      PotionContentsComponent var8 = var2;
      Optional var10000 = var8.potion();
      Object var10 = null;
      Optional var9 = var10000;
      RegistryEntry var3 = (RegistryEntry)var9.orElse(var10);
      if (var3 == null) {
         return null;
      }

      RegistryEntry var11 = var3;
      return (Potion)var11.value();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "'\u00d9\r\u00dc",
         "\u0019\u00d0\u00ca\u00fd",
         "|\u00bf#\u00fd/N\\\u00b5\u008f\u008b\u00ba{\u00bc\u00fa\u00bd\u00fd}\u00f5\u00cb~8\u00b2\u00ba\u000b\u00c4B\u00fc\u0088\u00d4p|\u00c4\u0013\u00b5\u00f7\u009c\u000f\u001e",
         "Vk\u00d7\u00d9P\u00d6$"
      };
      e = var0;
      String[] var1 = new String[4];
      f = var1;
      long[] var2 = new long[]{
         3062520858750661207L,
         -6383618100829092039L,
         -217505747393052514L,
         6745660454555665650L,
         -3428639922296729174L,
         6121811813616941594L,
         -6941312256073880645L,
         -6453897109334104480L,
         8261246943652641101L,
         7233468969592172841L,
         -7966715017509421001L,
         -3198449723463190916L,
         -6362668391991528374L,
         6264321791645719819L,
         -5214929601003010461L,
         6542854370489946229L,
         6628173248552879070L,
         6698544251243169968L,
         -1317429704239067121L,
         -4347626389450751130L,
         -7719836933784522448L,
         5771227818644810646L,
         -423462797325601507L,
         -6729201110674641719L,
         -2797702158698970241L,
         2340926747765358979L,
         4280622997264242285L,
         -800020711287256016L,
         7145944227133547258L,
         -3032851900196244096L,
         -3966720187131764939L,
         2485258106372173648L,
         -2654363669108162657L,
         2323074701267664044L,
         -7017352658621364814L,
         -5422346446896778843L,
         -7770527245799203272L,
         -6856702715419565930L,
         1045870888450431344L,
         8747011234473329145L,
         2538059433245943246L,
         14277116566742407L,
         -8671233384777665698L,
         -6201654191086122044L,
         2658806019864449528L,
         5347655211614238575L,
         -9055521349364247880L,
         5682418760426053624L,
         -2515137748531716335L,
         -2168592244866995275L,
         -5957987231734649832L,
         -609617343352954820L,
         207503007415931490L,
         -4926977203892011526L,
         5115768960120331220L,
         -6060061164632374018L,
         5303122464335244253L,
         3234962342472102380L,
         -7468789204977673201L,
         5956031713835932339L,
         126186198693259241L,
         -150828781076417481L,
         6078640622206097693L,
         -8207642371153202005L,
         1137005644479601796L,
         2010502316905347784L,
         5058713382115836848L
      };
      g = var2;
      Integer[] var3 = new Integer[67];
      h = var3;
      long[] var4 = new long[]{
         -5376756186495928362L,
         -4986049460027029746L,
         932281890463134146L,
         1561659391724173857L,
         1779368663180564894L,
         2191832803593152145L,
         8063118868626664709L,
         8563666636198088191L,
         1923386477983023793L,
         -8141153813456064978L,
         7341630669716743499L
      };
      i = var4;
      Long[] var5 = new Long[11];
      j = var5;
      Object[] var6 = new Object[]{
         "<zV\u0003\u0019\u0010<zA_\u0015\u001f&1AA\u0015\n!@\u0013\u001fB@v|NL\u0007\n\r&\u001a\u001bD",
         "Py\u001fu\u0017(Py\b)\u001b'J2\b7\u001b2MCZlCx",
         "Z/Z3rbZ/Mo~m@dMq~xG\u0015\u0019))",
         "\u001c6Z\u0017,\u0019\u001c6MK \u0016\u0006}MU \u0003\u0001\f\u001f\u000bwH",
         void.class,
         "v,TOoav,C\u0013cnlgC\rc{k\u0016\u0011X1?",
         "!obeBJ!ou9NE;$u'NP<U'}\u001a\u0014",
         "b=\u001aP.5b=\r\f\":xv\r\u0012\"/\u007f\u0007_Lue",
         "Mh6+t\u0016Mh!wx\u0019W#!ix\fPRt=!O",
         "\u0011[^\u000b\nR\u001aTODk\\\u0011_K\u001e",
         "L[11?DL[&m3KV\u0010&s3^Qat(k\u001f",
         boolean.class,
         "Q.zK?mZ!k\u0004XoO*kOc",
         int.class,
         "+~~uo^5vd:2_3ziyox5mmu,",
         "\u0001)]G9\u000f\u001f!G\bq\u000f\u0005+_Ox\u0014E\u0018YCs\u0013\b)_C",
         "~M\u0007_\u00043pD@W\u0003(=E\r\u0016\f\u0004QN^~86Di|pX+Z\u001d]j.\u0004I|CQ+\u000bGR\u001e\u00059:]}G\u0007\f\u0012t\u007fz^\nk~JLw\u0018hq\u001d\u001cy4\u0005~F]@\u001d\u0014FbaY\u001a\u0016z\u001d}[\t._fH\u00015\u0004\\jd~\u001b(IBB\u0003)\u001dik~v?",
         "\u0013i\u0015:( \u0013i\u0002f$/\t\"\u0002x$:\u000eSP,q{",
         "6x[E}S6xL\u0019q\\,3L\u0007qI+B\u001e]&\u000b",
         "\"W9-\r@\"W.q\u0001O8\u001c.o\u0001Z?m~6S\u001b",
         "f#4I\u0016nx+.\u0006k~x",
         "\nH\u001b\u0000;T\u0004A\\\b<OI@\u0011Ibl)wA7aZ\"G\f\u001aa\u0002U\u001f]\u0006\u001eA\r]a#\u0004TTh}*\u001aK\u0015JF#!R\u001e`y\u000e;v=]^\u0018\bU_E\u0005\u001efS#A\u0007<3n\u0013ysY\u0013P(NQ\u001d\u0014\t=~m(\nk.u\f+\u001bp(\u0015\u0003\n#C\nBR$6",
         ">)rB\u001e\u00130 5J\u0019\b}!x\u000b\u001e6`'9f=,\u0015\u0001\u000fX&%`\"\u0014A\u0013\u0019\u0006\":D\u0005>c %aF\u00048\u001d\u001fU1N`/\u0018@\u0005K\u0004\u001a=U\u0015\u001974\tK'N5|\u0016l9:)z\u001eF\u0002*6\u001e\u001ae\rN\u0016\u0001\rzFL\u001e)\u000f\\D=\u0002:.G#K;|.Z/",
         "J9o]{lD0(U|w\t1e\u0014{I\u00147$yXSa\u0011\u0012GCZ\u00142\t^vfr2'[`A\u001708~#{L\r\u0002JT1\u0014?\u0005_`4p\n JpfC$\u0014TB1Al\u000bs\\E]j\u0003YgUB\u000e\u0007zh1b\u0011\u0010e#3j9\u0012C!Bv*3XF4Ol3EJ'JxedZZD\u0006t^FmN4*QzjR\u001a\u0018a\u007fGU\b'\u0004wv\u0015\u0018\u0002afGI, @eBd;\fA!jS)\u001b\u0000g2P?\u001b\tEnj\u001f\u0018z\"PSk4YEaB\u0013\u0012IC[v\u000e,~qh}/\f_Cwt:7C%4i\u001e(}",
         "t ",
         float.class,
         ">\u0012=h_)0\u001bz`X2}\u001a7!{s)1[R\u0006\u0014\u00048dcr\n=B*ly\u0001\u001cCQ\\N\u0013\u0010@}ayu+BcbR!j\u001aWM{\u0002;\u0014Qtft\u001b\u0019`tL 6\"'m\u0001\f\u0011\u0000Dc^\u001c`\u0016\\7b\u0005f\u0014rFs+\u001e\u0002WFx\u007f9\u0019[i@\u000f\u0002?Ens",
         "3\u001e",
         "+X\u001d\u0010:q%QZ\u0018=jhP\u0017YcP\u0001rT\u0015#N\fr`(\u0014U\bHd\u0014\u0014N\btJL\u001f\u007f\tNC\n\u0012J\u0007mT6\u0015X#WK\t9m\tQt8?F)\fI\u0013gd\"_d\u001a?\\\u0013\u000fd\u0016\u001bH$gx$)m\u0010Yz4?{\bzj48[uz\u0001M\u0018+v|X;a",
         "q~J.'\u0017\u007fw\r& \f2v@g\nKQl3t#\u0002Dq\u0014zx)%+6\u0013'\u001b].-t\u000f\u000fr,\bu\u001a?eU\b\n$\u000f,rS\u0013'\u0016OJ\trxK)TUq{=,b\u0005\u0002\u0002?rZ\u0001\u0005\u0000*LrS*\u001b4qh#\u0002\u001aO+o5$\u0005!/o!\u00059\u0016~c=,\u007f",
         "^\u0002]Sb\u0017@\nG\u001c\u0000\u000bG\u0017",
         "V\u0016H?\u001d@]\u0019Yp`XN\u001eP9",
         "@?\u0015AoON6RIhT\u00037\u001f\bVtgkUO1Zg5IN4mX HUwQO6\t\u001a?mj\u000f\u007feSq\u007f\u001d\u007feNb\u001fh\nf_q\u001e9\u0003\u0014PCY;bApdD\u000f\fh7\u0013h<M\u0018O\u0014\u00144Y\u0015p\u0019no~\\Bz\u0019n~uSuT\u0010h\u001eOt\u001b\fC[T",
         "\u0003S$|*I\rZct-R@[.5\u0006e\u0019so}\b\u0010![O\"/a\u0001R[w\r\u001eXqnz:w\u001c\u0001}evH\fEbG\nc PlV\u0001i,\u0001\u007f{\u0001i6rm{\"u\u001dW^V\u0002q+Ac)\u000eo?TaP\t\u0011\\QbGu\u007f\u001af@}$@Zc=\\\u000fC:\u000fO\\\u0002",
         "c\u0017p\u0004!R}\u001fjKLHe\u001ac\u0006{Nf\u0018",
         "\n.`+_}\u0014&zd>x\u0014&y$\u0010d",
         "o\u000fx\u007f\u000f\u000bo\u000fo#\u0003\u0004uDo=\u0003\u0011r55bQS",
         "](b\u0005\u0005J](uY\tEGcuG\tP@\u0012'\u0013\\\u0017",
         long.class,
         "]\u001cZu`s]\u001cM)l|GWM7li@&\u001co>",
         ".I\u0011\u0012\u001d7 @V\u001a\u001a,mA\u001b[M`\u0010y\\*\u0005m\t}J8>3pAKK\u00167\u0005eN\b$(\u0010M\u000e=&2 gW\f\"\"\bhh1\u0002)\u0001x\t\u001d\u0018\u001d\u000bOZ(1\u001e'k\u000b>\u0018-7FW\r\u0004</}u-113BE\u0010L\u001fw\u007fm*&o\u000b_\u0007*-\u001btGH\f8",
         double.class,
         "Sg.2l[Sg9n`TI,9p`AN]h/2\n",
         "\u0002PNONF\u0002PY\u0013BI\u0018\u001bY\rB\\\u001fj\bR\u001b",
         "!\f\f/\u0006\u001c/\u0005K'\u0001\u0007b\u0004\u0006f,C\n\u0004\u001a)+6~\u001co'\u0007&(\u0007o\u000e\b883W/55|\u0010Hv J?[Eq\u00184t uu? =XH;\u0001G\u000b\u0006us\f+(-J'V5~\u0001o+(:\"\u0011[!ZK:&\u0011\u0006&;\u0007\u001eN\u0016\u00196\u00008K.[%\u001f\"q\u0000\u0001",
         "u6\\ _dk>Fo2~r'K3\u0010ep%",
         "\nI",
         "\nRnEvl\u0014Zt\n>l\u000ePlM7wNumJ;m\t\\v",
         "\u0004b,#U \nkk+R;Gj&j{\r\u001c7v\fX\u001e\u0006DC&Z\" @t\u0005V\"1u38N?\\4z\nI\u0004^AF\"n\u0017\u000epn\u0019D.'}S\u0007K\"\u0006tF,J%,FN?f\"'Ss\tL$\u001b6u\rHz\u0001vj\b\u0004(!AW\b^\"$CD7w+\u0006KM\u001dSk\u0004#&\u001at\u0016\n]7 h!\u0000oi/T&\u001cA[\u001fQ\u000b\u001bSdzY:[CA\u001fH\u000b\u0007wc>K\u000e*`O?\u000f&\u001drX~I~\u001edXwk\"$D[\u0004\f\u001c\u001d0w'k-\fHQ7m\u00178Uo\u0000_$3tO!m;:at=\u000bx'Ek\u0003",
         "JcD1+_Dj\u00039,D\tkNx\u0005rR6\u001e\u001e&aHE+4$]nA\u001c\u0017(]\u007ft[*0@\u00125\u0012\u00187{\u0010@.0\u0010h@q\u0006\u000b:Qi|;\u00155]Hu.>4ZbG&-\u0018]iR\u001b\u001b2[U7\u001d\u001f6\u0005Ow\u0002\u001azWo@?\u001a ]jB,%\tTHJ%\u000f-",
         "&\\\u0018jf\u001f(U_ba\u0004eT\u0012#^@\u0011UXR65\u001f\rt^W\u0007\bLf^E#.jFo^I![nn|\u0005'^ddL\u0017{R@~8'\nZX6IF)\u007f~Ac\u0015\u0006wO@h\b\u001eZ\\F|\"\u0001OlFl\u0018(i\\Ug\u001d*@^vF'\u001anLqA\u0003rpnT@",
         "3\u0010\u0010n4\u00133\u0010\u000728\u001c)[\u0007,8\t.*WyoO",
         "BP3dj=BP$8f2X\u001b$&f'_juy>pOY&9t\u000b\u001e\u0001w",
         "r#Cc^Al+Y,\u0016Av!Ak\u001fZ6\u0016ZF\u001fAz.PD\u0005Z{6\\m\u001e",
         "(qeqVf(qr-Zi2:r3Z|5K#l\f;",
         "8xLdnL3w]+\u0004O'{V`",
         ":y?!;/4px)<4yq5h\u0002\u0004`^@\u001a\u001d2\u0018t !')\u0011d{}4\u0011?Q 8'9?,s\u0002\u00018\u0006+h?*\u0014.PB \u001er\rt\"\u001d\u001e3#UZ\u0006?9\u0011}T\u0002\n2'e\"\u00143\u0004\u0010\u007fA\n\u0018\u0006/~$\u00148\u0017\u000e-D-9$4KC\u001f\u0010\u000e$+w\u0001<",
         "^z\u000br\u001cFUu\u001a=pE[w\u0018r\\",
         "H\u001ac>L`F\u0013$6K{\u000b\u0012iwWY_\u0013|+qJR\u0018y=\u0016mkI}&}VS\u000ey<d?\u0016G=\u0019b~i\t\tc\u0012XR>\b?TFg5t!RjL'5=neL\u000eu\u0002q<H\fz6ochK*\u0004N`O-)4Sk\u0014\u0014\u001c\u0016u]\u0013M\tc|6R0$\u0005Q",
         "'\u0000\u0015 *w)\tR(-ld\b\u001fi\u0016Az\u0004^\u001b+t\u000f=q=\b\u007f$\t\u007f\u0005\fz\u0007)\u007f\u0003\u0013}\u0013Wr8\u0002R\u000e4}\u000e2z0\u000b\r5\u0007zsPau*m\u0019\bMt1\u007f#\r~z\u0015R\u001bQp\u007fpV/\u000bM\t\u0015@\f\u0012K\u000f(-s/A\b{[(\f\r(s{ *\t!\t",
         "$^4q,a*Wsy+zgV>8\u000fV\u0004|HX\u0011C(r~Kqy?ooF\u001f}}j\u007fK}_\u001d\\Pk\u000e{+Km-\u001dx*HmEwM!\t\\Z3O/C]]6h\bL,*\u0007L\u0010rnnv6=qCu$G\u0002nOX\u0007A\rb[r\u0010d\u0003_mIsM\r\t(l\u000b",
         "bv?}c bv(!o/x=(?o:\u007fL}`6",
         "95\n`\rs95\u001d<\u0001|#~\u001d\"\u0001i$\u000fO|Y-",
         "h\u0005hl0\u0003v\rr#W\u0002g\u0016\u007fyq\u0004",
         "|u5:>(|u\"f2'f>\"x22aOp&jr",
         "*x\u0016\fT&!w\u0007C3>%k\u0001\u000f\u0016/",
         "2I\u0016Z\u0006m<@QR\u0001vqA\u001c\u00135Z\u0017\u007fmD\u001d7\u0013`J\u00015n\u000e~V\u0000:F\u0005mN\u0004\u0019j\u0005UyD_E\u0015\u0018|N(a9[\u007fN\u000bR*`\u0000m>X\u0005b\u0000q\\Tgeh\u0004\\@%Z\u0001\\,Z\u0018xiT]X-b`^\fr&v\u007fS\u000bu\u0012\\YF\u0005r\u0011jTZ6",
         "7m\u000ba\u000bE7m\u001c=\u0007J-&\u001c#\u0007_*WMz_\u001a",
         "\u0005(Q^T}Ks\f\u0011omS0h\u0006\u000bqXL\u0007\u0000\u001f6Y/Z_\u001405",
         "0c9;T#?`v~%#glA)Y!a\u001dnx\u0019s9odq\u001fs\u0001\"y2]t1o5<\u001dJ",
         "\u0012X6?{BG\f+?F\u0019T\u001e\tD\u0017\u0017*\u000f3X \u001d\u0018Q<d'\u00016c\fa\n\u0006$\\ii;F4y\fx\n\u001a\u0000[-{\u000f7\u0017w,?'\u0000\u0005`my\u007f\u0003\u0013`d[#93c\u0017<\u001d\u0000GO4[,\u0011?i$]\u0016%\"W\u0013o%.\u0003w2]:'\u0016L.;y:2S\u0010\u0004\u007f@\u0012\u000e2<>\u001f\u001f]U>-MG\u000b>mv\u0018\u00162n={\u0011\u0000\u0003%;=\u001ex",
         "jo\u001a1Ym8{\u0017&cr>b\u0007*\u000f@l%^}R\u0017)\u007f\u0019sZ+!`\u0003 c",
         "J&\b+S._+_`-x@H\u000f`I|V'JxF$.vK~NgA3Sq\u0016\u001fJ&\b+S._+_`-",
         "Z`1+\u0002\u0005\u0000`\u007fq^t\u000521mcJ\u0019;\"i\f\u000f\u00014z\u0011",
         "6T\u001b|I#$WI(/\u007ft\u0014\u007f'dx\u001del\u0018OG;eO9T]fd\u0016\u0003L\u007f9bV$hhaf\u007f\u000b\u001fT\u0018F{#Lp\u0019h}%\u0010s\u0015|J\f`'\u0015\u0002\u001d+IS<I@<JT\u0017\u007f\u001ewDD<_W~\u0013J1Cb\u007f~[\u0014gt\u0000pj\u0007\u0005\u007f\u0003\u0015]\u0005Y\u0016GE\"d\u0001\u001e5O+b\u0001&v@jbTE+\u001fad8\u0017(_ 4[JwT&X",
         "=\u0014I\u000fS=/\u0017\u001b[5a\u007fT\u000eERx\u001f 1Fw\\)%2j\u000f9\n\"\u000b]ku\n\u0014\u000bujk9\u0014(vK8?2\u0015}\u007fT(\u0018OeMo<6\u001bPIz\u0011\u0018\u0011M\b~\u0015\u0004I\u000fH>/ NkMI+\u0003N{q\u007f9\u0004\u0011Y[N\u0017\u0011)\u000epUnG\u0019OXj\"5&4Za9DIYS=m\u001ft\u000f\f9>\u0000ED\n\u007f1x",
         "Dr\":p]@c4yN[\u0015/\u0010\u0001\u001fUk>*\u001d(_Y`%!/CwR\u0015$\u0002Demp,3\u0004uH\u0015=\u0002XAj4>\u0007uVF5z/BDQt<wARQ}\u001e+{rR\u000ey\u0015B\u0006~-\u001e$S~X=\u0018\u001egcf\n*-lBF+\u00182eW}7~qxsb\tAr\u000e^j6.-LSmLp!N\u0003o/-~E\u0005\u00031*+XWju-1N9",
         "qf9Y\u0000c4$>E\u0012^-vp\u0018\to\u0006'`K$97\u001e\u001eD-\u001d\u0017\u00061f\td\u0007\u0018`Y\r3v'lC\u000b\u001f\u0002\u0001\u001eg\u00018\u0005\u0001\rY\u001e\u00189%-H#4\tg9F #(;\u0012o053(\u0006O\u0017\u0019\u0018k\u0002E.\u0007\u0007k9k_\u0003\f5 I6\u0014\u00108b`\u0000!\u0001\u0002\u0015]neqg1\\_.w!>$",
         "Te2V\tjP`%i\r8Le0\u0005?k\t>fWhl\fok\u000eP-Sb8i",
         "\u0018{QGM,DzL\u000e<\u0015:9z'],\u0011\"\u0016,\u0001~\u0000\u0001t2\u0003\u001e'&O\rY\u007fC\u0001L\u0004M\u007f'\u0001\u0011\u0016u\u001c\u000f\u001f{KC\u001e7\fB\u001dA#<\u007fAJr*0&d\fp='.v*d<!\u0011\u001a<x\">~I\fN)B\u0002L+l\u0001\u0010xz-|,4\u0006[O|7\u001e\rkvE&E=M\t\u0002'\u0005|+GS7D-H\u001a\f<BA",
         "\u0001k<m'\u001c\tt&>\u001eE\u0016v\"4rwB2yj\u001e[\u00007;<.^\t0-Se[Fs-c`RAeB(e\u001d\u0002er-l\u001a\u0014\n82`\u001eB60-zM{",
         "\u0003l\"\u000f\u0003sB3/\\d.W,(T\b\u001c\u0007`v\u0002XKB1(YUpYo,\\du@4+K\u000b0X;s3",
         "~GxK\u0013#+\u0013eK.x8\u0001G0\u007fvF\u0010},H|tNr\u0010O`Z|B\u0015bgHC'\u001dS'XfB\fb{lDc\u000fgV{hbKOai\u007f#\r\u0017b\u007f\u007f*/KX_|YHua+Pz/DpSvj)~DNH]\u001bMOoh|)RFzS`O\u0011[^L^p\u0017!~\u0011|HV~sB\u001b\u0016S,}HtL\u0016gp-$\r\\e*\u001diAR%\u0014",
         "W\u001d\u0010\t\u000f\u007f\t\u0010\u0002\f\u000e\u000e\u000fP\u0012\nZr\tV\u007fI\f~TM\u000e\u0013\f0\u000e\u0011\u007f",
         "~H\\f\\W,\\QqfH*EA}\nz|\u0002\u001c%_-=X_$_\u00115GEwf",
         "\u0010d\u000f\u001e\fIE0\u0012\u001e1\u0012V\"\u0005eJL'S\rkx\u00051q\u0011G\u00012\u001bq0uK<\u0005P\u0010AU\u0010KC.|K2\u001d0]\u001ap\u0012'i\u000eb\n,\"S\u0011A\u000e&\u001es\fW~\u000fG>(\u001fN>\u0006u\u0016ez8FU\u0014Z\u007f\u000f\u0014d\tG\u007f5>M yS9Kr4\u0015R\u0005+T\\%W\nKg\tJ\rO\u0000jl\u0014^\u0007@b\u000fI\u0001\fF\u000eSXC\u000fD>\u001e\u0014MOz",
         "c\u007fc\u0013\u001aPvr4Xd\u0000{| K\u0018\u0006}\u0011c\u001d\u0014[f`9\u001dZ\u0001:\u0011",
         "Ep[3yR\u0017dV$CM\u0011}F(/\u007fA0\u0017\u007fC\u0012\u00170\u0019v(ALeHOz\u0014\u0016=Aw;K\u001bn&",
         "\u0003ibc#@Sc`<SV\u0003v\u0006e7D\u0003\nfv7Z\u0016e#n8\u0002n",
         "\u0018CBDt~FY\nVOwV\u000eHN(n6zwM\rJ\u0000\u007ftau/#xMV\u0011c#NM~\u0010}\u0010Nn}1.\u0016hSv\u0005B\u0001B\tn7y\u0015l][3l8BWFrh<^\u000f\u00042(\u0006z\b`7_\u0002Y\bp\u000bi\u0010^WR!X>Ko\u0005\nCG\u001d_D\"|\u000bo`?uyK\u001d\u000bT&\"\u001eL2\\#j\u001d[I\u0006\")\n\"\t\u0006r\u007f\u0002\u0013B\u00004pz",
         "XR\u0011\u0014\u0018\u0016\t@\u0011\u0005~C\u0015\u0006\u001f\u00139W_F\u0013',e\u0004w-\u0010E\u001b{\u0013\u000e\f\u001bY\u0000PO\u0007 i\tO\u0012)CcG\u0010!-<lkf?0Fbht4K\u0010\u001cG\u0013O\u001e'HT\u0015D\u001d,@P\u00122L1a^R\u0000;Gt`R\"\u000e\u0015kt\u00171\u001a\u000fDYN\u0003\u0006>]|mAw\u0004GG\u0014FK\fX]G\u007fF\u0011V\u0003F\u001c\u001bN]\u0005*\u0000FG[YAOL\u0002@9",
         "-\u001f4+5 ?\u001cf\u007fS|o_UP\u0002r\u0011NoL5x#\u0010`p2d\r\"Pu\u001fc\u001f\u001d5}.#\u000f8Pl\u001f\u007f;\u001aqo\u001aR,6p+2e>!1mjf(!8O6\\\b\"K(\be|\u000ehO9t\u0004(xI\u0003@\u0019\u0016O{0K86nI/B-\rr/l_\t\u0012L\u0010bv3Ies?)8O\t\u007f6s\u007fNdvj'$s2)nt;By/({C",
         "\u000bH}G/_\f\u000e|TDQ\r\t'^(cPM{\bDP\u000eLvGuE\u0003\u001b=9",
         "\"z\u0003\u001a?\u00000yQNY\\`:DP>E\u0000N{S\u001ba6Kx\u007fc\u0004\u0015LAH\u0007H\u0015zA`\u0006V&zbc'\u0005 \\_h\u0013i7v\u0005p!R#XQE%G\u000ev[XdC\nj\u0003\u001a$\u00030N\u0004~!t4m\u0004n\u001dB&j[L7s\b\u007fc\u001b\u001chq)SZ4W=[l!3\u0001p/\u0006S9\bv/>\u001e$K4(\u000eShEt\u0016QD3\u0005q{X\u0018g^L",
         "sZbKx#7]x]\u0016/cMgJz\u001d7\t>\u0017\u00161u\f~B&4|\u000bh-m13Hh\u001dh84^\u0007Vmww^7Sdpa1zFs,`X>Ai:\u000e",
         "q\u00065I\u001d19\u0006oF|:-A\u0012\u000b$\u001f`\u0011.0\u0005<N-#\u0019#<a\r6\u001dG1:&\u0018E&\u0007AU\u001e8F;`\f293\u0005H\rc\u0016\u001ff=\b\u000f\u0015\u001c'h\u0003o$\u000e\r8#*\u0006\u0019\u0010e+\u001cA\f9k,\u0010\u0018\u0002\u0019DS?\u0001\u0013`q7+#\u0006>c]\t;#\u0012h\u001c\by\r`1\u0011.\u0013F&;QR",
         "EeV\u001c}\u000f\u00101K\u001c@T\u0003#OV'McWpU\u0002iURsyz\fvUJN\u001e@vcJf\u001f^Ecie>\rCETn\naTo\u000ev8Z@AZC<OmoP^}Kis\b\u001c=\u000bSW\u000fx8|Wt\u000fh\u0004JEsPJ.{kfh\u001d\u0005`\u00120X\\-_^Bg'zZ\u001e0\fL)\u0001Ka5G$\fOi[[\"\u0001W\u000fUC}QIaIEpI/4\f\u001a-I\u001e\u007f\n\\\"1",
         "\u000bs\tKF\u0017Ys\u0007EM+WnW\u0001FLN\u000e#>Eij8&=i\u0011\u000f\u001b!\u0004^uC\u001b\u0017\u0004vt](\u0017'uU\u000e.1\u001a~ab9\u001b@fSY-5\u0014SWL\u0000\u001b\u001eN\u0016H\u0004\u0007F\fV\b>#AhS\u007f:\u0000AxoI(\u0007\u001eZEx\u0006\u0012&\rnc\u007fD\u0016LF\\36)7\u0012[\"\tDZNX \u000b\u000b7\u0010\u000b\u007f\u0016\u0003\u0006[\r9\u0019{",
         "M\u0014!D\u001eRE\u0018)\u0012|QR\u001a.D\u0010c\u0006Yq\u0013G4\u0006^\u007f^EN]\\s\u001f\u001a4",
         "s\u0015iaHG&F*4D!/Hmm\u001fM\u001d\u0018,2I!wAhf\u0001]8Iugx",
         "\u0014w}111D}\u007fnA-U8\u001b\u001e\u0010#+)!\u0002')\u0019w.> 57E\u001e;\r2%z{3<r5_\u001e\"\r.\u0001}?!\b\u0003\u0016Q>e 4\u0004F\u007f#x7\u0012Fv\u0001$\r2E\u0005f\u001a4Fi&\u0001+%>O6\u0007\u0011\u0011#q\u00015\"\u001a\u0002Q \u0007=\u0013\u0017j<a~\u000e3u\u0002^$vE*#4!vDpG;#)Hy)/\u007f9\u0017\u0014*={'\tmz7yxy",
         "Nr@]JZ@5PU!P_1Y_Mb\u000es\u0004\u0005\u00115H,G\u0006\u0018\t@3]U!",
         "YIRS\u0004YC]EWt@_ML\u000b\u0018r\u000f\r\u0017\\t\u0014]A\u0016\u0000\u0017I\u0002J\u0010lM\u0019X\rKT\fFU^,",
         "1\u001f\u0015{;}~\u0017\bzBjk\u001e\u0014Gy=={Rj&bt\u0014\u0017r):\f",
         "\\!0D\u001a\u001c\u0003ye\u0002Xz\u00000 @OD\u0005cSV{J\u0006q6yp4!N@cG\u0017\u0018_0Rd\u0001\\@`C`'\u0014]ULb&\u0000b^BY\u001e*|KFB\u001c\bZjRB\b\u0017Pi[`4!P^s\\C+bu]^*$\u007fiY|\u001b\u0006YAcj\u001b5F4^\u00118]So| K\nl6QC\u0016Ug0=@\u001eX|jS\\\u0018Ud\f",
         "A8\u0015HQ\u001eI'\u000f\u001bhGV%\u000b\u0011\u0004u\u0002aQOhY@d\u0012\u0019X\\Ic\u0004v\u0012CEgRJ\u001a\\_4k",
         "vuD\u0013\u000fD,u\nIS5/#Oo\u0003E3J\u000bT\u001cMqzF\u0018\u0012\rO",
         "Glm\u0000`4\u001bmpI\u00119Z3JLN\u0019\\jO{M\u0006b?p|\u007f\u0003p+yHM\u0013}\nvmc\u0006H\u0011MiR\u0007\u0018\u0019r\u0000}<l<nos?\u001e1,pN\u0000\u0019\u0011({L<En|w\u007f\u000fz:+i,$k(iC(co=S|u\u0010[+HC}5`\rY|k%Z2e1/%E5o^j=Jm\u0017\n(bL.&A.$CV",
         "MTxb\\\u001d\u001cFxs:H\u0000\u0000JAkF~\u0011p]\\LLO\u007fa[Pb}OdvWpB*lG\u0017`gO}vKTEn~sfCio:[QQ~.|\u0003RG~'^_hg}T9aQ\u0013Qw^P@kwgXjtvIPjY\u007fWiqXFvBRm>\u0005kfMS\u0001E\u001c\u0015Qvj\n\u0016PJ\u00160U]\u0016@um\nV\u0010,-8\u0007@T\u001df>AO,",
         "dlcG\\'~xtC,>bh}\u001f@\f1+ C\u0016[>{mB@8c$fD,",
         "j\u0001@h/4c]\u00143\u0012<)Hu=.\u0003D8hi\u007f7_\u001b\u0013\u0005H\u0007?Ul\u0013{\b45doC?5\"L\u0014m8UYN7w(j;Z1*\u000bUZk%_=W?X\u001fk$<*p:Q\u0001;&`\u0018|aZ<k\u001a-\u0003;!\u001a%Q\u0014X\na\fc#E\u001dU>ihX\u001dsT(24[\u0013?{ia\n*",
         "m&!>\n\u0010`;xjoGl*P6\u000b.f;(;\nA<~c6o\u0011}4al_\\1:!R",
         "\u0016\t=Vu{\u001e\u0016'\u0005L\"\u0001\u0014#\u000f \u0010UPxPL'\bU#\u000e\";\u000eX;h,#Q\b%\u00060%\\\u0010C\u0012-9RQ\u007f\u001a2#\u0001h",
         "'-\tst@.q](IHdd1\u000fs\u0015'\u0017\u0001#9P\"\u0003$1ulqt:\f\u0018\u0017\u00135\f\u0002-\u0011\"-[t1ix\u0010\t*+k\u0016**?/D\u0011\u000b/=wB+!:\f\u0013c\u0015x\u00003\u000fo\u0001s'5/a/'!\u0000\u0019c9\u000b\u0003\u00032O\u000e1\u0013\u00054j/+#\u0004%lyu8OvP:0]\u007f;\u001c4pc",
         "}Dj\u0014~8.B=\fo\u0001 \u0019b\u0007^`8\u0005X\u000fXf9\u0014`\u0005\u0014x%Ex\u000ek?$\u00059hozy\u0007kXjs~\u0011\u0004",
         "1R@0\u0017`>Q\u000fufgaH\u0001&\u001c\tj\u0014Ar^{`\u001dGrf8~\u0011\u0006:\u000f7}^CK",
         "k\u007fjw:59kg`\u0000*?rwll\u0018l7-;\u0000p/|o50=cr/\u000b",
         ")N\u000b=rO&MDx\u0003M\u007fV]/\u007f&)N\u000b=rO&MDx\u0003\u0017f\rM7j\u0018eB\bF2X%KG/=[j\u000e6",
         "\u0004U\\\u000fW\u000eE\nQ\\0SP\u0015VT\\a\u0002X\u000f\b0\n\u0006\r\\ZRO\u0006\u0011W3\f\u0006Z\u0000L\\SDW\u00076\t[\u0007\u0002P]Z\u0000RSi\u000b\nWRERS\u000eMZ=",
         "Y\u0011\u0004J[~\\OJ]V\u001c\u0005CGF[p7\u0011\u0000\u001f\f-`TZX\u0002%\\\\EBQ\u001c",
         "G\n\u001e\u000b\u001en\u0003_\u001e\u000e#d\u0010ML7^\\z+6-IG\f:2\fFg@\u0018C2bj^(3:\u001eep[9*\u0019B\u0003-\u000e6JMbX6+h}G]9\u0018bH\f\u001c7\u001do8F\u001aF.JqE\u00133(Mn~\u001d\u0006\u0013\u0013MA\u0007$\u0004N?V];\r\\aW\u001fF\u0019BEU(2v\u0012nL[\u0010\u0015O1G]|\rX<E\u000eL\bQ;Sa",
         "\u0011\u0012F\u001fgUDF[\u001fZ\u000eWTj\u001e\u0003V\u001c\u0000]T\u000644\u0003_E\b\u000b\u0016\u001e\u001b\u001b%-\u0014\t}\u001d>RA\u0018f\u001a%R+=Z\u001e\u0017\u001a6C]n+R'\u001d\u0019C<\u0011>Gd`\u0019\u0000\"Ej\u001e:\t)B\u0018D\u001a/?\u0018Ae\u00074@\n{|\u001a\fK\u0019\u001a\u0018f:J\u001f\u001a\u001e\u001d-\u0017\u001dn$cW\u0011DB\u001c\"\b\u001c\u0017%\u00155\u001bA\u0014FHj\u0010GxN\u0019`\u0015\u0010\u0013I_a\u0006{",
         "l/u\u0013\u0018)9{h\u0013%r*ize\u0018]F;R\u0012gOB\u0015|T\u001f(M)Zy^-E\u0005MFj)|\u001a{llHj\u001en\u0010LNC\u000b\u007fv}lt}(A\u0018K?(J\u0013|km\u000b|\u0016np_,\u007fLlyv.O\u0013TM?=qo@f|=/hFTD.}\u0010Oy=~o(\u0014xv\u007fzKI'}y\u0016W\u0014.{%}\u0018\u001ek`E",
         "xx]k>T*xSe5h$e\u0003\u0007\u000f9*\u001b\u0012=\u0013\u000e )L2/\t<\u0007~\u0002*$;\u0015Ag\"\u0015{\u0005d\u00023$'1F#0!\n&j\"t\t=4}c2Q>\"}j\u0010\r\u0004\u0002~\u0019w3=vR:\u0010\u0002,\u000et*\u00168\u0018\u0013J\u001d$\u000b\u00132j<\u0016\u0014\u001a'Q pW\u0007\u0003N\u001eOQ()]d\"\r++_+OSxtB#~\u0018~2M[",
         "\u0012C\u0005\u000b4L\u001c\u0004\u0015\u0003_F\u0003\u0000\u001c\t3tTMCWb#\u0013\u0017\u0019\b1JW\u0010\u0003\u001e_\u0012\u0010A\u0007\u001f6\u001d\u0013\u000eBn",
         "\u0000MOg\u001e1RYBp$.T@R|H\u001c\u0004\f\b*$6RYTuMrUCB\u001b",
         "\rr\u0014J\u0004!S`\u0005Cf'\u0010D\u0000I\u000b@Ts\u0000Q\u001e/\u0011k\u000f\tf~\u0010m\u0007J\t;\bb_2",
         "\u00184\u0013\u001dhi\\3\t\u000b\u0006e\b#\u0016\u001cjW\\gOG\u0006{\u001eb\u000f\u00146~\u0017e\u0019{{k\u00009\u0018\u0012?l\u001a/v",
         "\u001f2tH<\u0004Qi)\u0007\u0007\u000fB(~\u0003|\u0018/g|\t=\u0019L:#\u0002;u\u001e9cCk\u0016CfhE\u0007",
         "c\u001a1n\u001306N,n.k%\\($IrE(\u0017'lVs-\u0014\u000b\u00143P*-<p\u007fP\u001c-\u0014qac\u001c\u000e\u0017P2e:3\u001cd^r\u0010i\u0004Vef>=1RpK\u00107,\u0013tO\fonS4u(h\nVCq\u000bh\u001ajuc\f78@DM\u0019\u000fok_4O?.C`x=\u0000UE33\u000e9>Bu2\u001dRjS|qNb'\u001fr1p",
         "<3:\u0002\u0017\u001930uGf\u0015l+\u0007\u0007V\u0000<6d\u001a\u0001\tnM`\u0002\u0016\bo,>\u0010\u0007\u0001\r",
         "\\~\u0012%\u0007XR9\u0002-lRM=\u000b'\u0000`\u0019yQ~\\7[:V9\u0003\u0007^3Q/lL[|\u0012/\\IR{\u0004@\u0017L\u001d8\u0004p\u0012E\u001a.k;\u0017\nY.[>\u001e\rOA",
         "{Q\t<bp'\u0014\u001dh#\u0016'\u0002\u0011g:z\u0015RW:c'BVR81q S\fv&|B\u0012\u0006b;x+V\u0001x-\u0016}\u0012\u001f\u007fc&0^\u0011?]",
         "QF*\u0017Y\u001c\u0003R'\u0000c\u0003\u0005K7\f\u000f1S\u000ejWSf\u0003O)T\u0013\u001a\u0019[>Pc",
         "+.g\u0019Vf\",;\u000egr*.=\u0012\u000b@~ofI_\u0017v=-O\u000bt+b&Ig&(\"g\u0019\u0004{w)auVx7h1\u0016\u000b'<n]D\bg}>>\u0019Wl{R",
         "WZ/A\u000fyPLk\rnqIVk&T!\u0011\u0003\u0013\u0016\u0015jVQrH\u0007{_3",
         "xrK{\u001b\u0001<uQmu\rheNz\u0019?>$\u0013\"Eh~b\u0013d\u001aX{k\u0014ru\u0015n|Hs\u001cQif^\u001d",
         ",XF\u0007s-b\u0003\u001bHH&qBLL31VM][3\\-SQ\f$?p\fZ\nHmsL\u001bZ+0,G\u001d6",
         "YVfK\u0004<VU)\u000eu0\u0001P[@H%\u0004\u0015%[\n?\u000f(jNH.\u0019AeM\u0007kh",
         "\u0014\u0013@qX=\u001dO\u0014*e5WZi\u000b^\u0013?\u0006tw+77\u0010f\f.h\u0000\u0019A+[;\u001b\u0010t# h<\u0016C?\u0001*\u0000<p'Y0\u0001\bm\t\\\u001d#8z1\f>\u001e2\u00144\u0003\u000e+4\u001bt_0\u0012I\u0011\u0010^i@\u0012O7,h;\tw\u001dU\u001c;&Z|,\u0011>Ow\u0001\u001b\u0014=\u0006tM\\l\u0011JMu\u001d3\u001c\u0019*",
         "\u0014n\\*[hPiF<5d\u0004yY+YVP=\u0001r5{\b{\u0007u\ts\u0017aTL\n|\u001b}\u0007|G0\u0015=9",
         "\":/XSPf=5N=\\2-*YQndlw\u0001\u00009$*wGR\t!#pQ=D44,PT\u00003.:>",
         "]k+\f\u001eO\u000fk%\u0002\u0015s\u0001vu\u0003(\b\u000e=6F7\u0015;!\u001e}.<[9%~\u0001\u0017[%\u0017n\u0000\u0017\u001e\u0010\u0002N22(?&l=\u000f]+\u0012F#L$e\u001eR\u001f\u001f\u0000#\u001f_0\u0019\u001b\u000b\u001b\u0007\u0006L;#?R 0;\u000b:c4=U\b<S#\u001c]\u0005+\u00033\u0013\u0000\u001c+E\u0001\f*c!uoB\u000b*cP\f\u001fT!e<^\u001c\u0014`5_\u0003C\u001ffY",
         "A&\u007fr\u0010'I9e!)~V;a+EL\u0002\u007f8})aZ9?u\u0015iE#lLSzEy8p[e_*\u0001",
         "\n \u0016\u001a\u0013E^\u007fQ\u0012\u0002tY|\b\u000f\u0012\u001dUE\u0006\u000f\u0002\u00193$\u0012\u0019\u0007J\u0003i^\u0017Gt",
         "b#\"zS9mi>b<#<4\u0004[m-B%>GZ'p{1{];^I\u0001~p<LvdvA|\\S\u0001gp hq du\r\u007f]! ]:mJ`f\u00059{JiDY\u0003[I\u001a#g:/e9DV+WC)Bl\u001fJ}\u001ep_\u0014k]?B@\u001d~f#$\u0003\u0000Zy\u001d\u001bMy d$q\u0006?*$XiN)wz>aB!!\u0018",
         "J\u0013\f\u000f\u0001w\u0016V\u0018[@\u0011\u0016@\u0014TY}$\u0014X\r\u0007+s\u0014Y[G-\u0002JTIB,s",
         "\u001au\u0000\u007fD$Ha\rh~;Nx\u001dd\u0012\t\u001d=G9~dH5B:\u00157\u0013`\u0013\u0003GbI8\u001a;\u0006=Dk}8GcN|LsA%A\u0004",
         "\t\u0007\u0006L\u001e7[\u0013\u000b[$(]\n\u001bWH\u001a\u000eNF\u0001$pT\u000f\u0010IX?\\\u0012\u00110\u001b0B\u000eE\u0000V|LN{",
         "cE\u000f(En\"\u001a\u0002{\"37\u0005\u0005sN\u0001a@X+\u001eVd\u000b\u001aq[?9\u001d\u001ep\"i'\u000b\u001d*\u0012$k\u0005]\u0014",
         "\u0012^*\u0011A\u0006BT(N1\u001aS\u0011+%m#\u0012gr=u\u001eFfr&\t\u000f'G(\u0002`;0|RFw\r\u000e\u0001K\u001f\r&-|R\u0006SD yv$\nD.\ru\u0000v.\u001bZ|\u0005A6\u001aX[>\u000b\u0001-xoCq9\u0012Xl!m%\u000eD-%x.\u0010^bDx6?EmC@\u0014\u001a^h~\u0000\u0010\u000f\u0007|\u001d]O\u0004\u0001\u0010AL\r\u0007\u0003 \f\u0000\u0003G=",
         "C9\u0011z\u001fNV4F1a\u001e\\\u001aM3\u001d\u000e'hU9\u0019A\u0017%\u00197Y\u007f",
         "V5=93I\tun937\n'/Xk|\rN^KTW2h^huL(5_1OT\njYqhp\u001d2]XG\u0007!K}\\oT\u0005JSZi\b\u0006FGm@xRF9:gQ&orgpR!DD9;\\1odp2\u000b?bxE3f.G\\SLh\u001fT>XO\r(Vb1\u000bN\u000e0\u007fgt\t\u000fp>\u0001:X\u001f1obg\u0007\u00147\u0003>vE\u001753s:KW\u000b",
         "4/\u007fK*D)xv\u0019QL-zw\u0013+F,pC\u001d,M.r\u000fCi[4s0\u0001.\u001aut\u000f\u0004aW{dl\u00196^)\u001f",
         "n0|a\u0001\\`wlijV\u007fsec\u0006d.>;?Z3+6ca[\niuyd\u00113n0|a\u0001\\`wlij",
         "KM\u0006q~Z\u001bG\u0004.\u000eF\n\u0002_pTjh\u001f{c6ho@nbiE\u001blc{JdWN~sM~e\u0013}RL\u0019CPmD2xdUV}?I\u001c\u0011coPezom\u007f^~\u001er\r]IR\u0019\u0013Xl>`O`\u0004uTZxSB%\\cWGC_K\u0018K\u0013S$>j~\u0016\u0002\u001e?LV\u0014P}b\u0013]\u0012< tGEVSelH\u001d.",
         "Bh;W\u0013\u0013\u0017<&W.H\u0004.\u00065\u0017v\u0014L\u0016/qLg^\u0005>\u0017Ai[%&Qubp\u0019]bP\u0017X\u0003#DCD[<\u0006Qojl\u0002\u0006oKM9\u00035h]H=\u00185NvJa;,U\u0011FbfSPAF~1\u001cHM\u0011n\u001e\u0006bpi;\u001d\u0001W\u0016XicWakc39l\u001fBX84\u000fB\u001dS>X]A]\u0012n;\u0000\u001eV\u0014\u0002",
         "?^C],\\2C\u001a\tI\u0019.D\u0016X,bc@FJ8\u000blC\t\u000fI",
         "R\u0002o24%\bG$?Q!S\u0019\"20,O\u007f`!5)L\u0010%9:q4@#))t\u0004\ro'iJ",
         "\\\u000b$L3S\t_9L\u000e\b\u001aM;\u0007I0O&|Mo\"Y\u001f\u00175g3m\u001f\u0019\u001aRPyX(H0)g\u0019\b&`\u0015H\u0018!/0!M\u001b\b1k\u0016U\u0005\u001e\u000eG\bG\f:3h\u001d\u0007$\f\u00143\u0014UY&\u00184Vd!8\bW\u001du'\"\u0015t\f\u0006\u001dz/l5F\u001e\f,j\u0002q&\u001dw?\u0002F[+\u0014b]M]GHs\u001fN_w\u0005?\u0011\u000ea",
         "\u0011R{%D\u000bJ\u0010}+BvMEo\u0010i'C;~*u\u0010I\t %I\u0017U'\u0012\u0015L:R5-pD\u000b\u0012%\b\u0015U:N\u0011*4V?c\u0006\u00065\u0012\u0017T\u0014\u0011tTOW\u0002\u0011}v\u0013m\"\u0012\u000e\u0011-TV>-v\u001cE.\u0018=p&q3&\nB\u0015z\u0012\u0006+p\ns\u0007=7\u0016In#\"\t)\u000bC\f%\"@OD\u00163LS\u0017VWzp[\bL\u0004C"
      };
      m = var6;
      String[] var7 = new String[161];
      var7[4] = "java/lang/Void";
      var7[11] = "java/lang/Boolean";
      var7[13] = "java/lang/Integer";
      var7[25] = "java/lang/Float";
      var7[38] = "java/lang/Long";
      var7[41] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoPot";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Throws a potion in certain conditions.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "None";
   }
}
