package me.mioclient;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ArrowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.RangedWeaponItem;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.potion.Potion;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class BowAimModule extends Module {
   private MioType0042 m$$pR26MbE7ZlNIj8Ze5KbJsXUgAe5mcJK9j5wYT1BNS1cpcmmU7vk4oT73sfpPy6eeupLhbJ8Si8s4Q7GrK3K9POzl8MHWoDfFJ;
   private MioType0042 m$$vkbjta3gP5z6nC8JTR5cFNi21Xn8bMK5GOu3TUrX5MZApGGgGFz5ghZGGZnp8CwmDNC1qeW89rPyVGFNXi9A7ALA93kE46t1s;
   private MioType0042 m$$vgxQuAB0IU92VsA3NE0E2wVH0islOMqABheDRDA5PsqlJPkZsiS2ToSL29ReBX9mUxM24sZvYTUXTIiTE04KF81WBpNKrq7L2;
   private MioType0042 m$$ws6lgtyIoAQZAiaLGPIZPEUMY54KWzKoxjxS1yGyMOSirDdThOhfLuMMeNFAoY08ZRHYulquadQRE6idd2OoKjGnGcRojxEjz;
   private MioType0042 m$$agIOcDkMe9WW6l4MuS3o4X84wca6PwIq5CAHDbUa0QtM7FdEjS2Nf9SsXRCjvxbBLIFYac5B0to5kYja1kyRXzQIuo5g7fa90;
   private MioType0042 m$$kfWuNc9Gaz3v1UKJUa3mdYCRS5LCxgwmzC6ZS573euCt6lhrB2qaO0bsxgus1I0FwX9F3mWSRowsYUEWg6D0tQPmRAkxHRiUi;
   private float[] m$$UKR0FwQ35OON8lEoz14TaBavADIunCavDUDmmidkHBxOiclZmMDtgSlLEOqut2n9TItchXVRc9wEsiY5eI1uPK2ArwnFzw856;
   private static int protectionSeed = -649286039;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public BowAimModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      BowAimModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var12 = ((LivingEntity)var11).getMainHandStack();
      Item var2 = var12.getItem();
      boolean var3 = var2 instanceof RangedWeaponItem;
      ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      boolean var4 = var13.isUsingItem();
      ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var15 = ((LivingEntity)var14).getMainHandStack();
      if (CrossbowItem.isCharged(var15)) {
         var4 = true;
      }

      if (var3 && var4) {
         int var17 = -728897994;
         BowAimModule var16 = this;
         Potion var18 = var16.m$$5O7SfazbYic9ZtLlqLxJhAoN0xNUhkxg6i9ExqwaM8F4AKpBYlVXel5PLwmGo6CC82VVvO1kkLNDO2xEXRN2DWGchpgiMa6Sy(var17);
         List var19 = var18.getEffects();
         Iterator var5 = var19.iterator();

         RegistryEntry var7;
         StatusEffect var24;
         do {
            Iterator var20 = var5;
            if (!var20.hasNext()) {
               MioType1443 var10000 = new MioType1443();
               MioType0042 var25 = this.m$$vkbjta3gP5z6nC8JTR5cFNi21Xn8bMK5GOu3TUrX5MZApGGgGFz5ghZGGZnp8CwmDNC1qeW89rPyVGFNXi9A7ALA93kE46t1s;
               Boolean var26 = (Boolean)var25.getValue();
               boolean var10001 = var26;
               int var29 = 544784150;
               boolean var28 = var10001;
               MioType1443 var27 = var10000;
               var10000 = var27.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var28, var29);
               MioType0042 var30 = this.m$$kfWuNc9Gaz3v1UKJUa3mdYCRS5LCxgwmzC6ZS573euCt6lhrB2qaO0bsxgus1I0FwX9F3mWSRowsYUEWg6D0tQPmRAkxHRiUi;
               Boolean var31 = (Boolean)var30.getValue();
               var10001 = var31;
               int var34 = -367929876;
               boolean var33 = var10001;
               MioType1443 var32 = var10000;
               var10000 = var32.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var33, var34);
               MioType0042 var35 = this.m$$ws6lgtyIoAQZAiaLGPIZPEUMY54KWzKoxjxS1yGyMOSirDdThOhfLuMMeNFAoY08ZRHYulquadQRE6idd2OoKjGnGcRojxEjz;
               Boolean var36 = (Boolean)var35.getValue();
               var10001 = var36;
               int var39 = 1770651645;
               boolean var38 = var10001;
               MioType1443 var37 = var10000;
               var10000 = var37.m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(var38, var39);
               MioType0042 var40 = this.m$$agIOcDkMe9WW6l4MuS3o4X84wca6PwIq5CAHDbUa0QtM7FdEjS2Nf9SsXRCjvxbBLIFYac5B0to5kYja1kyRXzQIuo5g7fa90;
               Boolean var41 = (Boolean)var40.getValue();
               var10001 = var41;
               int var44 = -507232250;
               boolean var43 = var10001;
               MioType1443 var42 = var10000;
               var10000 = var42.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(var43, var44);
               MioType0042 var45 = this.m$$vgxQuAB0IU92VsA3NE0E2wVH0islOMqABheDRDA5PsqlJPkZsiS2ToSL29ReBX9mUxM24sZvYTUXTIiTE04KF81WBpNKrq7L2;
               Boolean var46 = (Boolean)var45.getValue();
               var10001 = var46;
               int var49 = -207152679;
               boolean var48 = var10001;
               MioType1443 var47 = var10000;
               var10000 = var47.m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(var48, var49);
               Function<Entity, Float> lambdaLocal50 = BowAimModule::m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb;
               Comparator var52 = Comparator.comparing(lambdaLocal50);
               MioType1443 var51 = var10000;
               var10000 = var51.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var52);
               int var53 = 1124073472;
               int var56 = -1763504287;
               float var55 = 128.0F;
               MioType1443 var54 = var10000;
               MioType1443 var81 = var54.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var55, var56);
               int var58 = 2071592803;
               MioType1443 var57 = var81;
               Entity var82 = var57.m$$ek4o8RnwSluoVK5UdOtKdnzwmuMQyoqp2LtaASzc1lMmJRHkH3O7I2Bs3PCLPr8ribc1K1Pznu2XCjcNgwrtSdqipU8feQjfd(var58);
               if (var82 != null && !(var82 instanceof EndermanEntity)) {
                  Entity var59 = var82;
                  Box var83 = var59.getBoundingBox();
                  Box var60 = var83;
                  Vec3d var8 = var60.getCenter();
                  int var62 = -303994655;
                  Box var61 = var83;
                  if (MioType0626.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var61, var62)) {
                     int var64 = 100281933;
                     Vec3d var63 = var8;
                     if (MioType1312.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var63, var64)) {
                        Entity var65 = var82;
                        Vec3d var90 = var65.getEntityPos();
                        ClientPlayerEntity var66 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        Vec3d var68 = ((Entity)var66).getEyePos();
                        Vec3d var67 = var90;
                        double var91 = var67.distanceTo(var68);
                        long var69 = 4620693217682128896L;
                        float var9 = (float)(var91 / 8.0);
                        int var71 = 1082130432;
                        float var74 = 4.0F + var9;
                        boolean var73 = true;
                        Entity var72 = var82;
                        float[] var10 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           var72, var73, var74
                        );
                        float var75 = var10[0];
                        if (Float.isNaN(var75)) {
                           return;
                        }

                        float var76 = var10[1];
                        if (Float.isNaN(var76)) {
                           return;
                        }

                        this.m$$UKR0FwQ35OON8lEoz14TaBavADIunCavDUDmmidkHBxOiclZmMDtgSlLEOqut2n9TItchXVRc9wEsiY5eI1uPK2ArwnFzw856 = var10;
                        boolean var80 = true;
                        byte var79 = 5;
                        float[] var78 = var10;
                        MioType0626 var77 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                        var77.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var78, var79, var80);
                     }
                  }

                  return;
               } else {
                  return;
               }
            }

            Iterator var21 = var5;
            StatusEffectInstance var6 = (StatusEffectInstance)var21.next();
            StatusEffectInstance var22 = var6;
            var7 = var22.getEffectType();
            RegistryEntry var23 = var7;
            var24 = (StatusEffect)var23.value();
         } while (!var24.isBeneficial() || var7 == StatusEffects.SLOW_FALLING || var7 == StatusEffects.JUMP_BOOST);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0539 var1) {
      MioType0539 var3 = var1;
      PlayerInteractItemC2SPacket var2 = var3.m$$4scPzi427kg4iq6Tbzk8cGaUa6MuOwpUwStbryAQkUXWrxOozfeuEVDyp1wR9yvAdDizfO9U6uNcBoavTaQ7mgkbC7Z8M0qr0();
      ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInteractItemC2SPacket var4 = var2;
      Hand var6 = var4.getHand();
      ClientPlayerEntity var5 = var10000;
      ItemStack var11 = ((LivingEntity)var5).getStackInHand(var6);
      Item var8 = Items.CROSSBOW;
      ItemStack var7 = var11;
      if (var7.isOf(var8) && this.m$$UKR0FwQ35OON8lEoz14TaBavADIunCavDUDmmidkHBxOiclZmMDtgSlLEOqut2n9TItchXVRc9wEsiY5eI1uPK2ArwnFzw856 != null) {
         float[] var10 = this.m$$UKR0FwQ35OON8lEoz14TaBavADIunCavDUDmmidkHBxOiclZmMDtgSlLEOqut2n9TItchXVRc9wEsiY5eI1uPK2ArwnFzw856;
         MioType0539 var9 = var1;
         var9.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10);
      }
   }

   private Potion m$$5O7SfazbYic9ZtLlqLxJhAoN0xNUhkxg6i9ExqwaM8F4AKpBYlVXel5PLwmGo6CC82VVvO1kkLNDO2xEXRN2DWGchpgiMa6Sy(int var1) {
      int var2 = 0;

      while (true) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var5 = ((PlayerEntity)var4).getInventory();
         if (var2 >= var5.size()) {
            return MioType0730.m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5;
         }

         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var10000 = ((PlayerEntity)var6).getInventory();
         int var8 = var2;
         PlayerInventory var7 = var10000;
         ItemStack var3 = var7.getStack(var8);
         ItemStack var9 = var3;
         if (var9.getItem() instanceof ArrowItem) {
            int var11 = ((-1868353098 + var1 >>> 5 | -1868353098 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            ItemStack var10 = var3;
            return MioType0730.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var10, var11);
         }

         var2++;
      }
   }

   private static float[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Entity var0, boolean var1, float var2
   ) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Entity var10 = var0;
      float var10000 = var10.getHeight();
      int var11 = 1073741824;
      var10000 /= 2.0F;
      int var12 = 1036831949;
      float var4 = var10000 + 0.1F;
      Entity var13 = var0;
      Vec3d var78 = var13.getEntityPos();
      double var10002 = var4;
      double var19 = 0.0;
      double var17 = var10002;
      double var15 = 0.0;
      Vec3d var14 = var78;
      Vec3d var5 = var14.add(var15, var17, var19);
      ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var6 = ((Entity)var21).getEyePos();
      if (var1) {
         Entity var22 = var0;
         var10002 = var22.getX() - var0.lastX;
         Entity var23 = var0;
         double var10003 = var23.getY() - var0.lastY;
         Entity var24 = var0;
         Vec3d var79 = new Vec3d(var10002, var10003, var24.getZ() - var0.lastZ);
         double var26 = var2;
         Vec3d var25 = var79;
         Vec3d var7 = var25.multiply(var26);
         Vec3d var29 = var7;
         Vec3d var28 = var5;
         var5 = var28.add(var29);
         ClientPlayerEntity var30 = var3;
         var10002 = ((Entity)var30).getX() - var3.lastX;
         ClientPlayerEntity var31 = var3;
         var10003 = ((Entity)var31).getY() - var3.lastY;
         ClientPlayerEntity var32 = var3;
         Vec3d var80 = new Vec3d(var10002, var10003, ((Entity)var32).getZ() - var3.lastZ);
         double var34 = var2;
         Vec3d var33 = var80;
         var7 = var33.multiply(var34);
         Vec3d var37 = var7;
         Vec3d var36 = var6;
         var6 = var36.add(var37);
      }

      Vec3d var39 = var6;
      Vec3d var38 = var5;
      var5 = var38.subtract(var39);
      double var42 = var5.z;
      double var40 = var5.x;
      double var75 = Math.hypot(var40, var42);
      ClientPlayerEntity var44 = var3;
      var10000 = ((LivingEntity)var44).getItemUseTime();
      int var45 = 1101004800;
      float var9 = var10000 / 20.0F;
      Item var47 = Items.CROSSBOW;
      ClientPlayerEntity var46 = var3;
      if (((LivingEntity)var46).isHolding(var47)) {
         int var48 = 1065353216;
         var9 = 1.0F;
      }

      var10000 = var9 * var9;
      int var49 = 1073741824;
      var10000 += var9 * 2.0F;
      int var50 = 1077936128;
      var9 = var10000 / 3.0F;
      int var51 = 1065353216;
      if (var9 > 1.0F) {
         int var52 = 1065353216;
         var9 = 1.0F;
      }

      float[] var84 = new float[2];
      double var55 = var5.x;
      double var53 = var5.z;
      double var88 = Math.atan2(var53, var55);
      long var57 = 4640537203540230144L;
      var84[0] = (float)(var88 * 180.0 / MioType0353.m$$g1oQ6qW4rOlsdwRBWQZv40tLElD3TLhwJArP9XtfzcwMgeQNEPLuBJwJR5RMURbqsAJ9EOm19L2Nz06hx710EXBoA3Jco4J1q)
         - MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      var88 = var9 * var9;
      double var10004 = var9 * var9 * var9 * var9;
      long var59 = 4573567551241453568L;
      long var61 = 4573567551241453568L;
      double var10006 = 0.006F * (var75 * var75);
      long var63 = 4611686018427387904L;
      double var65 = var10004 - 0.006F * (var10006 + 2.0 * var5.y * (var9 * var9));
      var88 -= Math.sqrt(var65);
      long var67 = 4573567551241453568L;
      double var69 = var88 / (0.006F * var75);
      double var71 = Math.atan(var69);
      var84[1] = (float)(-Math.toDegrees(var71));
      return var84;
   }

   private static float m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb(Entity var0) {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var1).getEyePos();
      Entity var2 = var0;
      Box var4 = var2.getBoundingBox();
      Vec3d var3 = var10000;
      var10000 = MioType0725.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var4);
      int var6 = -1737085014;
      Vec3d var5 = var10000;
      return MioType1663.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var5, var6);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "x\u0095\"\u000b\u00d6?\u00a6\u00aa\u00f4x0,\u0085y\u00fd\u00c2\u0093\u0082u\u001b\u00f7\u0092I", "g\u000e\u0091\u0002\u00c2D"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -5173521625833267582L,
         -3462472964224655860L,
         -158633718360745912L,
         -2299784227933483921L,
         1454790000110583270L,
         -6878144889743503693L,
         6666350492477454338L,
         -5996535578715193102L,
         2377289563269603554L,
         8793786255447623678L,
         -5095344216418439216L,
         -9199764115210325041L,
         1583071135837598253L,
         -224183917475004710L,
         6461265101572439822L,
         5271580866766421107L,
         -4118797714235040268L,
         -4412231859599728239L,
         -4872140787453737370L,
         -5826041804699535395L,
         -6565652758827460230L,
         7967627202047549386L,
         -5115566514717376782L,
         8009580056635093581L,
         -4127253536358508196L,
         8665054023767837050L,
         -3217782902650294427L,
         7662848312581438409L,
         6494063062842499909L,
         5385532802607336003L,
         944868754467044872L,
         -5195535610193429281L,
         -7412627486790842819L,
         -4199598938357899860L,
         -6318810850179831238L,
         2439597309731596010L,
         -3784910259218272467L,
         8425560324423260305L,
         3529462548725338140L,
         9036489080535331412L,
         -3191179931545214834L,
         7593035304639502600L,
         -6233477447191977721L,
         -2145834285735360335L,
         -8412336462612612266L,
         3772100220738753085L,
         -6251957620449896512L,
         -7536449875841019522L,
         5888433343635991377L,
         6052599401738066738L,
         -4614630028748843537L,
         9087210667199037786L,
         -322151081232907684L,
         -2407896860077997432L,
         -3463490555701674511L,
         3614577340418696923L,
         -1712036771330791440L,
         2737259348657015867L,
         -1569857343103073364L,
         1756110114178669058L,
         481301945506363876L,
         3385597741288537247L,
         -3946529133061916832L,
         -3026750756164382725L,
         8644311134043147973L,
         -3675520415806598578L,
         8080403455775590854L,
         513779781089874045L,
         -373307869879768261L,
         5618559517617397165L
      };
      g = var2;
      Integer[] var3 = new Integer[70];
      h = var3;
      long[] var4 = new long[]{
         214063733090597117L,
         2798205657840094198L,
         7623909435277998523L,
         3841365292945798611L,
         3919156449262116623L,
         6707144637272775474L,
         921627539135572371L,
         5311724559273923968L,
         8530445750671162669L,
         2536309829017549351L,
         804141382089998531L,
         8009349643370269754L
      };
      i = var4;
      Long[] var5 = new Long[12];
      j = var5;
      Object[] var6 = new Object[]{
         "ur`a6E{{'i1^6zj(\u001aioR+`\u0014\u001cWz\u000b?3mws\u001fj\u0011\u0012.P*g&{j 9xjDzd&Z\u0016oVq(K\u001deZ ;f\u001de@S)f>ykv\u001aK\u001e}]`'4\u0012cIu%M\u0015\u001d*p&ZislG\u0004`8L,ByA\u0013OL.\u000bA\u001e",
         long.class,
         int.class,
         "g\u0004/QZ6g\u00048\rV9}O8\u0013V,z>jI\u0001n",
         "%&k\u000b];%&|WQ4?m|IQ!8\u001c.\u0012\tk",
         "6nu[fe8g2Sa~uf\u007f\u0012_Y2}\f{6Do2<t>h\u0012c\u0015LD:\u0019O\u0016cz|\u0012n:F<_\u001e\\\"_xh?\u007f*GG~3h\u0011p[z\u0017h(fJs\u0001l\fACS\u001fm\u0014smK\u0011=\u0017t`P\u000f[\r\u0007zZlH8F~o\u0010qn|@CbqheJ",
         "D\u0010:e>.D\u0010-92!^[-'24Y*\u007fsgu",
         "^#$<\u00193^#3`\u0015<Dh3~\u0015)C\u0019g&B",
         "EC\u000e\t7WEC\u0019U;X_\b\u0019K;MXyK\u0010c\f",
         "wAJd5%yH\rl2>4I@-\u0016rI\u001c7D4:CF\u0002k6>R]\be:sVL7S7/bN3<(\u001bU]\fC\u000b\u0019UF\u0013b\r2ml%A8\t*\u0015VDm\u0005c\u001cRA(zU\u0017\u000fKe\u0000~\u0011>8>;s@*\u007f%:w]\u0012Xe2_qR[\u0006)rH<\u007f6",
         "B\u0013",
         void.class,
         boolean.class,
         "\u0012ly!]>\u0012ln}Q1\b'ncQ$\u000fV?7\ba",
         "oDToqGoDC3}Hu\u000fC-}]r~\u0011s*\u0016",
         ";1\u001fc`\u0003%9\u0005,\u0007\u00024\"\bv!\u0004",
         "{tN\u0011\nDp{_^kJ{p[\u0004",
         "/8aED\u000f/8v\u0019H\u00005sv\u0007H\u00152\u0002$Y\u0010W",
         "\rf-\u001eC\u0014\rf:BO\u001b\u0017-:\\O\u000e\u0010\\h\u0007\u0018I",
         "/\u000e\u0016z?\r!\u0007Qr8\u0016l\u0006\u001c3&/:\u0002[E7\u0017,Z^{\u000eZp#sv\u00065\r1UN\u001c\u0013\f(NE\u0010\u0001+;bN%T\n\u0001\rb>86\u0019vY:5\u0007!VN\u001b)::Pxc\f08Sv\u001d18\u0013uC,U\u0016$RC8-*Y}|\u000e\u0006.#Ru\u001bP5<JTd",
         float.class,
         "\u0013cG'\u001a\u0014\u0018lVhr\u0014\u0016cE",
         "\u0005r\u000bt'J\u000b{L| QFz\u0001=|u</PO$H]@rz/G\u001aCwJ\u000bv\u0006Rak,\u0017_Gwn#T\u0018/\u0012h\u0002T\rU\\T<f\u0005qV]9t\u0007#\u0015J\u0004|\u000e.N`\u0006N-^VK\u007fV;Dik\u001ec1[\u0013i,@\f}Ks\u001fB\u001a'Hx(\u0010\rABz\u0001",
         "@\u007fAm\u0007G@\u007fV1\u000bHZ4V/\u000b]]E\u0004qS\u0019",
         "3~",
         "\u0010*]%\u001e\u001e\u0010*Jy\u0012\u0011\naJg\u0012\u0004\r\u0010\u001b8K",
         "%?s3G[%?doKT?tdqKA8\u00055)\u0019",
         "/\r%bk%!\u0004bjl>l\u0005/+O\u007f8.CX2\u0018\u0015'|iF\u0006,]2fM\r\r\\IVz\u001f\u0001_ekMy:]{hf-{\u0005OGO\u000e*\u000bI~Rx\n\u0006x~x,'=?g5\u0000\u0000\u001f\\ij\u0010q\tD=V\tw\u000bjLG'\u000f\u001dOLLs(\u0006Cct\u0003\u0013 ]dG",
         "S}!*\u00196Mu;e{*Jh",
         "+\u0000\u001b\u000bNb%\t\\\u0003Iyh\b\u0011B\u0017Z\b?A<\u0014l\u0003\u000f\f\u0011\u00144tW]\rkw,\u0015a(qbu }!o}4\u0002F(Td?(y\u0005N@\u001c\u0015^\u0013}c~\r\u0005\u0015\u0013e\u0002\t\u00077FX21sRff\t\u0006Q\u0016a?\u001c6m#\u007f]\u000f=\f nF\t]\u0003\u0001Vu+\nR/C",
         "?j",
         double.class,
         "\u0019WO7QM\u0012X^x=N\u001cZ\\7\u0011",
         "-\u0019\\\u001e\u000ea-\u0019KB\u0002n7RK\\\u0002{0#\u0019\u0002Z;",
         ";8\u0017(&E;8\u0000t*J!s\u0000j*_&\u0002U>s\u001c",
         "~\u0002ML7\u001c`\nW\u0003Z\u0006y\u0013Z_x\u001d{\u0011",
         "lWck\u0012[r_y$Z[hUacS@(p`d_ZoY{",
         "euX\n\f^k|\u001f\u0002\u000bE&}RC\u000eZO#G\u0012/^:\u007fD\u0014,]lY\u0018\u000b\u000bWE\u007f;2-e0|=/]w\u007fq',\tr0`>Q.]rY<$'ZEV\u0005^1@}c8\u0001#Xn&\u001f\r2k>f\u001b\u0011\u0012_py7\n\u0014_Ra\u0018/6\u007fj$\u0007\u001e\u0016fZx\u00174\"",
         "\u000eq\u0017Y!o\u0005~\u0006\u0016Kl\u0011r\r]",
         "B|p\u0010KALu7\u0018LZ\u0001tzYU\u001fg\\0\u0012tII@\n?\u0013GWp\u0004\u001ei~ANg:J\u001chp\u00175\u001aO\u007fQ\u0015ENxhz\u0017\nNBUt\b4mC]!/OA\u0017}a2'D}Wx=3\u0011F\u0018 \u000f\u001frFhH?+XXfA&4@~dS2\u0007alYQl\u0005E",
         "Vr|r1IX{;z6R\u0015zv;\bb\fU\u0003I\u0017Tt\u007fcr-O}o8.>wSZck-_S'0Q\u000b^j +l rB[\u0001s\u0014\u0014a\u007faN\u0014UO^\u0019U5_}v\u0017Q\u0000TKnaG9b|t\u0002Y\u0012`CugG2qb&\u0007~3BX@\u0000L\u001ahH 4R6",
         "=}\f&\u0002S6r\u001dia^#t",
         "|\u0012' 6TvT{-\u0007H~W&vkz)\u0010}+>-wI-z|VaH;l\u0007",
         "cgd\u00102d3ft\u0010Qsgsyh;y399\u0016:e3b\u0005",
         "\u0004jV}r0\u0004eBp\u001b'\u0003dP~w\u0015S%\u000f\"\u001br\u0002a_! 8^}N\u0019",
         "/\u0001\f\u0012\u0005))GBU;%\u007fEROW\u0017(\u0005\u000f\u0011\u000b@/^@\u0012Byh\u0005\b\u0018;p~@]\u0010\u0000:\"\\L(",
         "4\u0015ZJw\u0012&O]\u001d\u0019\u00052\fE\u0010u7`O\u0015N\u0019[g\u000eO\u001d'Q8\fYw)\f&\u001f\u001dLcP:\u000e%",
         "<|>\u0013sS::pTM_l8`N!m?|<\u0019M\u0003d6xN$Ao(0)",
         ";@\u0019y\u0001(mPX4>q{\u0010\u0015Wxk2[uL\u0005.'r\u0019\\fR%v`B[O7FF9|(\u0011\u0001gbC_\u0006vou\u0002fgxn{aZ\u000bgheT[<\\\u001c{u*7l\u001dz\u0003X)\u0001\u001aGEn\u0016Qt^QM\u0015B\u0015ASN\u0006\u0001AL\u0003SnEg~\u0001q\fNK\u0005S*6\u0000[8\u0004/.D%<[f/[L~Pxg<Iy\u0002hh\u0000\u001fiC%W",
         "\"cVqWh33Q)23*%}(N)\u0010>y-U;0Y\u000e,@*+0L'^bL4\t(\u000e,qc\f0JR",
         "}j\u0013@fKkmBP\u0006\u0010?/&zW\u001eA>\u001cf`\u0014s`\u0013Zg\b]R#_J\u000fOmFW{O_H#FJ\u0013kj\u0002EO>|F\u0003\u0001g\tnQBG?\nxQKec0XR8\u0002]\t,~\u001bel\u0018TX\u000bcV,If<Qe'hF\u001dcz.}}\u0001\u000593Yb?:iLr2KCc\n.?z\nj\f|;A@6\u0010m\u0003\u0017\u0004gIm>@\u0001\u007f\r\u0013gEKj\u0014b|\u0007B~u",
         "\u0001m%0!P\u001cbf\"\\LW,|1dl1Iz\u0014%y6DA#\u001b\u0016?za2dv!\u007f/#?\u0011BNEu\u0012S\u0012rCs\u0007Y0^U\u0006\u0002u@yq%es0_l1<H\u0004_&\u00153\u0010%Dx#\u001a\u0017\u0012\u007fb!mv\"|o.;x\u0015{`\u0005\f\u0015+{p\u0000;\u0017'yxL=\u0018\u0000pl|dJ\u001e0\u001eu9[\u0003gw72EK\u0000sr=\u0015\u0005=$w%Q{",
         "\u000e\u0005t\u0001\u007f<_\u0002s>B\u001dJhE_{6Q\u0004N\u0003)'rfP\u0001I\u0000U]o[(dr^fO(\u0000r\u0003twK(li)AI\u0010\u007fP\u007fCt\u001b\fS(p}\u0017Uvnrj\u0000]dHfk\u0006b\b^zu\u0019\r[nL~eq^InV7\u000bhO~{\u0013uI-~`9~y\u0014\u0007z4^^r^)!\u000e9-[b!UPoP|i2",
         "UK\u0019C\u001cV\f\u0019\u0007\u0003n\u0003Y\u0006\u0002T\u00021\rBY\nn\u0002V\u0011\tH\u0015\u0014W\u0007\u001f3\n\u0004_\u0011\u0019H\u001c\u0005I\u0007bW\f\r_\u0001\u0019A\r\u001bIz\u0003\u0002\u0015\u0016FJZP\u000bV4",
         "\u000fm'5QC\bl&)o@\u0002n~)\u0003rV*&soD^in<_\u001d\fw.N",
         "\u0007F\u001e}kn\u0001\u0000P:UbW\u0002@ 9P\u0001E\u001dxl\u0007[O[7'7\u0002\u001dEwU",
         "\f=\u0004$m\u0014Z-EiRMLmD>o\u0013%\u001f\\b\u0016s^\bu:nz\u0010\u001cT#mN)1|5\u0019\u0013 *J9*\u00119\u0010\u0003\u001b\rO0,z\u0002bjY\u0011}\u001b\u0012c\u0005\u0007X5oT\u0000/\u000533z\u0018\u0007\u0006b\u0002l.\u0002di\"x\u0019\u001ct\u001d6T\u001e\u0000\\&1q.\u000f\u007f(\u0012y'\u0000AXbD\u0019.\u0000c(\u0018\u0005?8a7Z\u0018&Q#<DPAT$nT_}\u00024/\u0019`",
         "Nc -4\u001d\u0018sa`\u000bD\u000e3@\u0003ge}Pe:1\u0011`Rc\u0015@xS}y\u00101bpfe\u001fTam M:w\u0018e\"}5DB\u001b\"W\u001a6yPeniM\u0019\u0018{e)0NgoD\u0003v\u0010{^N3rQ\u0019&C2hX[]^\u001aSCmgU\u001f6cipL,`eicSQ;M[p$jq\u0011Ga\u001chnSZxu*eM\u0012\u001fp-7]\u001d#&=v\u0010\"",
         "\u0000s\u0017\u0010YX\u00107HWeOM !\u001e=C,B1/ZN\u000fh+\u0015'G\ru@\u0010 l'P\u0001\b'D$o\u0012/\u0000\u0017\u0004O\u0017WZ\u0015%J=Q?\u001b.=47?l<1\u0001\u0003<\u0013\"Q\u000e\u0001)\u0016;p31)[\u0001T\u000f.\\@;SH%&Q*jO\u0011\fZ\u0001o\u001a\u001c\u0002c'n\u000bn\u0005UXwO\b\u0002TYkqW\u0000X\u0019k\u0018\u0015\u000bFQ\fA\u0002\u001cEY7\u000b^\u0000Ta",
         "\u000b5+%v\t\u0016257O\u0006\u0014a523\u0000\u0012\f&?.\u001f\u000b}v>>\u001fh",
         "Gr-Fq6A4c\u0001O:\u00176s\u001b#\bG{\"LOn\u0006:~\u0010/4Dwh|tg\u0004 yB~8\u00066\u0013",
         "UV$7bC\n@.<R\u0016[M\u000246\u0004[161kC\nO7-k\u00186",
         "\u0013#.D\u0005lHu>\u0000g5B`4\u001c\u000b\u0007\u001f$hJg3\u0016x*B\t.\u0011f8{",
         "cc b\u0006Ua`~d:\u0010\u007fQ-i@\u0001uf@bX\u0007sf;tY\u0011e\u001d$dQ\u0007cf2eG\u0011\u0018",
         "*p\u0000A|Js\"\u001e\u0001\u000e\u001f&=\u001bVb-ryA\u000b\u000e\u001bz:\u000bC>B($K1j\u0018 *\u0000J|\u00196<{",
         ":W\u0003Z$\u0003+\u0007\u0004\u0002AX/+\u000b$ATj\f^\u001c|\u0003o\u0014\u001abqU-\u0002ZY;\t1\u0013b",
         "{y\u0003\u0010u\fsaN\u001d\u001f\u000bpg\u001e\u000bs9 &A]\u001f\bxc@Vt\u001fv%\u001al",
         "\nJrnzC\\Z3#E\u001aJ\u001a'ntBX\b\u0010W\u001c\u001d\u0016N2^\u0005.7|-+(F\u0006suMt;\u0014tuU<#\u0000O0x{'\u0004G.W4A\rt\u0005q#\u0006&S R\u00070\"OqO/\u0019Xp)b5 (n*(%\u0002%H+\u007f>\u000e6U3W4\u000e\by\u001cp>\"\rz\u001c\u0012u\u0013\u001fYv)?O\u0003HN+ \r\u001eQ'i+\u0013V6\"ny\u0003Y\nt~8Nf",
         "pY\\4TB+\u0002Ybo\u001c'O\u0002:\u0003.w\u000fYmo@/A\u001a:\u0006\u0002$_R]TA4Y\bc^\u001e6Ob",
         "\":):&\u001c54o`\u001c\u001c#:)S'Ku_;h%Mx!:t%\u0016D",
         "\\\u0013$:\u000f.\u0005A:z}{P^?-\u0011I\u0004\u001aes}z_I41\u0006l^_\"J\u001c/FR-zE}X\u0012_",
         "TL'i++\u0004M7iH:TS\u0000|8&=\u0018*h'b\u0006Rvt6Z",
         "!\u001e\rJ\u0002Yw\u000eL\u0007=\u0000aN\\U\u0001\u0002}8WIf\u00010\u0005ou\u00008!%MuQ\u0003?\u001dTKx<<\u0005HN\u0007!1\u000bxmO\u000et\u0006tS\u007f?\r\u0001q\rzZ\fX{M\u0006=\u0006&iL\r\u001f,\bZ\u000f~\\\u0015\u0010WK\u00075\u0006\u0000ZpR\u001a7\u001ejZD\u00045?\u0001XP</\f]6\u0004\u0000?\u001aV_F\u000b!R1Y\u0004\u0004|SHSBXqb",
         "\u001cu(<~\u0012Mr/\u0003w\fE\u00145\\W\n\u001c\u0011\u0002_H4I.\u0005mM&]'1_]+|(\u0014qH\u001eg\u0013\u0010@INo,yor:J0\u0016aqHGr\t\\NOgv\u0002^r\u0013\u0018\"\u000emA,Lu\u0010>j=^7::-9K\r\u0005g^\r]\u0016:o{6{\u0007\u0005yk\fD;Hi}N\u001au6haNAIw}-\u001cL2&3 \f ",
         "2,\u0014TN~k;BF+a |AC@\\~1A\u0002\u0014gcl\u001cA\u0015Xf\"\u001e\b@Ke\r\u0014\u0006nyK/\u0005eT_p:\u0007Ib]o\r-gQtK7\u000fVFyA\u000e1IS=s\nLIUM`\u001c\u001cJEC=\rCEmoF7\u0014FwmUo\u0018WHnGo/\bn<u*E8\u001aj}>\u001bUS8v6}",
         "XP-c;hF\u000f2*KkFV9\u0010*sZl1\u0016,rKT;ZreL\\1<+6Y\fV>)dJK-((r\\0",
         "\u0011]&&$S\u001b\u001bz+\u0015O\u0013\u0018'py}A_~'$*\u001fU<gg\u001aF\u0007\"'\u0015",
         "R\\JC\u001cXX\u0003HUv\u0003\u0004\u0018TN\u001a1VU\f\u0018v[\u000e\u0016\u000ePO\u001cU^\u0004)",
         "{NV|nD}\b\u0018;PH+\n\b!<z|MS|i-\"\u0014\u0003-+V4\u0015\u0015;P",
         "^quk\u0015\u000b\\r+m)[Yfs\u000fMPNdnt[QXr\u0015kKYNtn}JOX\u000f",
         "\u0004\u001cj\tI\u0010R\f+DvIDL)\u000e\u001b\u0013# ',\u0018O\u0011\u0001j\r4r\u000eY\u001a,$J\f\u000bi\u001c\r|\b\u0010(76\u001c+X\u00195\nv&2=\n\u001aO\u0014\u000e\u000b<=u1\u0007-(<\u0012X'\u001d\u001b-t(\u001b'80i\u0012\u0007\u0011\u0015\u0010f\u000b\r\r\u001c9a'Z\f\u00041a\u0019\u00126\u001c8L\u0001\u000e<uF@\u0011\u000fnN\f\u001c\r\u001eVL\u0013^\u0010\u0007?\u000e\u0018@X`:\tJPW\\l\u0019\u000b\u001dh",
         "\u0006Q |\u00134\f\u0017|q\"(\u0004\u0014!*N\u001aSSzt\u001dM\r\n*&Y6\u001b\u000b<0\"",
         "z\bI_6\u0016pN\u0015R\u0007\nxMH\tk8,\u000e\u0016^=ox\u000fIRyR/\nQ\u0016\u0007",
         "\u0015-J\u000f\u0006i\u00123IKzb\u0002sfN#:I'Q\u0004&Xa$S\u0015(gC9\u0017K\u0005AA.qM\u001e>\u0014?jJ\u0005>~\u001aVN7vcdQ>\u000b>r:\u0015\u0013\u001c}k`h09lwbfN\u001ae|e\u0014\u0014:Cj?M5'X\u0015-w,:`\u001e>\u0016HFV\u001f8\u0016N=AB:btA?P5CJK`R#)M\u001fuV8@\u000f\u0014k\u001e_\u0015K\u00008LcN\u001d\u0010|.",
         "<\u0012sH0\u00056T/E\u0001\u0019>Wr\u001em+i\u0010)@1|7Iy\u0012z\u0007!Ho\u0004\u0001",
         "?z=\u001d}Kij|PB\u0012\u007f*p:(\t\u0013bs?+)\u0001T9\u0011\u0007N\u001d]}\u00063\u00152@G,\u0018\u001bk}~]z\r.a?'\u0003MhaS'(J\u0010ts\"8\u0015\"]F\u0011yJ9^h\f\u0006.,by\u0005=5\u000exp \u0001\t\u0018zY\u0019+J3lN>\u001e\u0006\u0014J\u007f:xO\rz[ar\u001b*i9Z8G6x\u0001X'\u0005+ah\u001a,\u001bc\u0006m\u001d~\u000bl:;\r?FS",
         "m>\u0017j\u0007\u0017o=Il;Gj)\u00114;Jt+\u001cu@\\u=\n\u000e_L}+\fuIMk=wjYE};\f|XSk@",
         ";)gD;M-.6T[\u0016yl3yd(;)|T\n\u0012>q\\B\u001f\u0017,\u0004~|;:2\u00066N\u001d.5#~Qe\u0012d\r~G$\u001a\u0010p@\u0002\u00120-\n_Z\u0005#8$3f\u001f\f0\u000fi\u0000\u00108ezP`%4l#mz\u001d?\u0012z~s\u000b)\u0013zBa\u0014\u001858a_\u001e\u001ak\u001b\u007f>b\u0016'8iW \u001d9p\u000e\u0002d\tj\"2Y2\u0019.@",
         "-D\u001b\u0005>i+\u0002UB\u0000e}\u0000EXlW+E\u0018\u00030\u0000*\u0016\u001bV;;qM\u001e\u0000\u0000",
         "m?[\u0004bho<\u0005\u0002^1g9\\\u001c^5t*P\u001b%#u<F`:3}*@\u001b,2k<;\u0004<:}:@\u0012=,kA",
         "\\se,,^L7:k\u0010I\u0011 _\u0012AGo1e\u000evM]oj2qQs]Z7\\Vab??m\u0016qGZ.\\JEe{-YgRIziqP@^;/)SV^2\ruiv]AjKP\u0002qb\rzAzWr\u000b@ugiE9s~FId\u000blwSrxm/jwmFRt\u0013L`b#oQEt\u0003ku^Ekj)~@\r\f3>iC\u00057ybuR=3}n{@Fb3ck,",
         "'SsT[\u000b~D%F>\u00145\u0003`IY\rUw_J|)cr\\f\u0004L@ueQ`\u0000@Ceya\u001esCFz@Mue{qt!bO!iF\u001avau\\B\u000f[O\u007fA\u0003\u000b_S'\u0003CKew gF<aT wz\nsS\u007fUP;]FG\u0002{ $\u0010wCS\u001fhbH8ZNhC{IA\faW\u001a\u0007@MrCaV\u000e@b/",
         "ao^}S\u00128=@=!Gm\"EjMu9f\u001c<!C1%U\u007f\u0011\u001ac;\u0015\r@\u0013{.W=\u0019Aen%",
         "3ut\u001a{M){g\u0001F\\1yo\u0013/P\bwo\u0003+6frr\u0011~\r,.n\u0000F",
         "X2g\u0005z(^t)BD$\bv9X(\u0016[2e\u0000Dz]t3Uzp\u0002v%?",
         "4_\u0011<\u001d\u001d6\\O:!_6[\rXEF$J\n#SG2\\q<CO$Z\n*BY2!",
         "E3\u0016Pt)\u001d+\u0001\u0015\u0014{E<\u0000GnqD6xVq,Ng\u0018PziOY\u001fDznB`G\\m+\"",
         "\u0001\r\u001euQ#W\u001d_8nzA]~I?t?LDU\b~\r\u0012Ki\u000fb# {l\"e1\u001f\u001ed\u0013%!:{u\"y\u0015\u0018Zv'T\u00024[2\u000fc\u0010#\u001atW`\u0006#\u0013V\u000bZ& `15cR\fCV\u0004r**SP>F7\u0014db\rM\u00164EP\u0012D\u0003\u000fY6QY'\u0010g\t\tu\u0003\u000fB0Qm\u0014J\"e\u0012#\u0011N\u001e3\u0002b\\q",
         "n?mJ\\l5dh\u001cg29)3D\u000b\u0000iih\u0012gn1'+D\u000e,:9c#",
         "\u00138>V)\u0005\u0019g<@C^E| [/l\u00139}\u0003\u007f;\u0015g2\u0006:\u0002R<z\fC\u000bDy/\u0004xA\u0018e><",
         "Gt\u0003^)NA2M\u0019\u0017B\u00170]\u0003{p@w\u0006]''\u001e.V\u000fl\\\b/@\u0019\u0017",
         "\u0001\u0007gt\u0011Z\u0017\boa*OUMeZQ\u0011$<mTcX2\u001eqx\u001ao\u0018\u001ePJPa\u0006?p~NMH,NCPo\u001e_=%kO$\u0006n]\u0011q!<q~\u0015{\u001d\u001clheRDQH Uc\u0005\u001avZaeE:tedR\u0017\u000bixdh=\"@FHdH\u001dT*IX(;<\u001aK\u001b\u0002\u0011~*\u0012I\u001cQ\f#OX\u0001\u0006eaDFIa<vSEAZv*OTy",
         "\u0005{ob\u0019F\u000f=3o(Z\u0007>n4DhWr4b(_\u0015{umNX\u0014ziS",
         "x\t\t\u000e\n<p\u000b\u0004M05.[\u001fCW,N/ @r\bx*#l\nm[-\u001a[n![\u001b\u001aso?h\u001b9pNln=\u0004{z\u0000y\u0017^cH;m9\nVL.@\u0017\u0000K\r*D\u000bX\tMj~/_mH\u001dz\f_}t+h\u000b\u0000_^\u001aF\u001e8\bu\u0001?H\bI]>s:72Qay\u0007\u0017\u0002\b3gGeROiyI\u0003UNhew\u0004\u0003K pG]QU`\u0002",
         " o\u001a\u007f\no&)T84cp+D\"XQ'l\u001f|\u000b\u0006y5O.O}o4Y84",
         "\u0017\u000eQK\u001bD^\\ZC}LK\u001c@B\u0011~\u001fZ\u001d\u0018D)\u0017\u001cPH\u0011IM^\u001d^}",
         "p@O+PJ)\u0012Qk\"\u001f|\rT<N-(I\u000ec\"\u001b \nD)\u0012Br\u0014\u0004[CKj\u0001Fk\u001a\u0019tA4",
         "Q=T\"urW{\u001aeK~\u0001y\n\u007f'LR<S%K+\u0000|\u0005 pa\\`\u0014\u0018"
      };
      m = var6;
      String[] var7 = new String[108];
      var7[1] = "java/lang/Long";
      var7[2] = "java/lang/Integer";
      var7[11] = "java/lang/Void";
      var7[12] = "java/lang/Boolean";
      var7[20] = "java/lang/Float";
      var7[31] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "BowAim";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Helps aiming with bows.";
   }

   public static class VisibilityRule01 implements Predicate {
      private BowAimModule m$$qLfhh43bXdrDDzMT8NnX4xiwCg5sTR5Ls0gb71LFiOPnbkD9hnbK0tzDjF5PRbqh8pOyFYFInhvlsHA7hfbcdvfzs4kx9h5IF;

      public VisibilityRule01(BowAimModule var1) {
         this.m$$qLfhh43bXdrDDzMT8NnX4xiwCg5sTR5Ls0gb71LFiOPnbkD9hnbK0tzDjF5PRbqh8pOyFYFInhvlsHA7hfbcdvfzs4kx9h5IF = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$qLfhh43bXdrDDzMT8NnX4xiwCg5sTR5Ls0gb71LFiOPnbkD9hnbK0tzDjF5PRbqh8pOyFYFInhvlsHA7hfbcdvfzs4kx9h5IF.m$$pR26MbE7ZlNIj8Ze5KbJsXUgAe5mcJK9j5wYT1BNS1cpcmmU7vk4oT73sfpPy6eeupLhbJ8Si8s4Q7GrK3K9POzl8MHWoDfFJ;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private BowAimModule m$$MNmuOoQSFwu7X1m5LBMTx8vDpUNQ08lzxGb6inweOK88ZtATDNECojtKbpayKW6komFA68HPUUgVbu2N8QLqUkCGokolnWvuc;

      public VisibilityRule02(BowAimModule var1) {
         this.m$$MNmuOoQSFwu7X1m5LBMTx8vDpUNQ08lzxGb6inweOK88ZtATDNECojtKbpayKW6komFA68HPUUgVbu2N8QLqUkCGokolnWvuc = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$MNmuOoQSFwu7X1m5LBMTx8vDpUNQ08lzxGb6inweOK88ZtATDNECojtKbpayKW6komFA68HPUUgVbu2N8QLqUkCGokolnWvuc.m$$pR26MbE7ZlNIj8Ze5KbJsXUgAe5mcJK9j5wYT1BNS1cpcmmU7vk4oT73sfpPy6eeupLhbJ8Si8s4Q7GrK3K9POzl8MHWoDfFJ;
         if (var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3)) {
            int var5 = 298435390;
            MioType0042 var4 = this.m$$MNmuOoQSFwu7X1m5LBMTx8vDpUNQ08lzxGb6inweOK88ZtATDNECojtKbpayKW6komFA68HPUUgVbu2N8QLqUkCGokolnWvuc.m$$vkbjta3gP5z6nC8JTR5cFNi21Xn8bMK5GOu3TUrX5MZApGGgGFz5ghZGGZnp8CwmDNC1qeW89rPyVGFNXi9A7ALA93kE46t1s;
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
      private BowAimModule m$$TqG2CPJvDt3Dc8BsrIHH969LxKW0LluAFN1xGPT2SWfvPFQ5DLGwbyzmUB7sGfKbppWGtOp4Ki0tk7IuudDDfgxhUPAI0JjQj;

      public VisibilityRule03(BowAimModule var1) {
         this.m$$TqG2CPJvDt3Dc8BsrIHH969LxKW0LluAFN1xGPT2SWfvPFQ5DLGwbyzmUB7sGfKbppWGtOp4Ki0tk7IuudDDfgxhUPAI0JjQj = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$TqG2CPJvDt3Dc8BsrIHH969LxKW0LluAFN1xGPT2SWfvPFQ5DLGwbyzmUB7sGfKbppWGtOp4Ki0tk7IuudDDfgxhUPAI0JjQj.m$$pR26MbE7ZlNIj8Ze5KbJsXUgAe5mcJK9j5wYT1BNS1cpcmmU7vk4oT73sfpPy6eeupLhbJ8Si8s4Q7GrK3K9POzl8MHWoDfFJ;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private BowAimModule m$$Wp8YSs6cCDP7D2V5ZaEbF2imCNglrl8afopBLi0zzDzsr5Eka73cCMR7S0s9NLok7h7IykjvV6W2NxI8GLgVJwyVas9Gdl8lZ;

      public VisibilityRule04(BowAimModule var1) {
         this.m$$Wp8YSs6cCDP7D2V5ZaEbF2imCNglrl8afopBLi0zzDzsr5Eka73cCMR7S0s9NLok7h7IykjvV6W2NxI8GLgVJwyVas9Gdl8lZ = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$Wp8YSs6cCDP7D2V5ZaEbF2imCNglrl8afopBLi0zzDzsr5Eka73cCMR7S0s9NLok7h7IykjvV6W2NxI8GLgVJwyVas9Gdl8lZ.m$$pR26MbE7ZlNIj8Ze5KbJsXUgAe5mcJK9j5wYT1BNS1cpcmmU7vk4oT73sfpPy6eeupLhbJ8Si8s4Q7GrK3K9POzl8MHWoDfFJ;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
