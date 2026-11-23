package me.mioclient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1926;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ArrowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.RangedWeaponItem;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.potion.Potion;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

public class ArrowsModule extends Module {
   private static final AtomicBoolean m$$g79recz4MK7KCynZET8wMdc5nmvojr78vcmsnaj1hgrgp9RrC5OACYXVLjtqogd5DSudn11antScrsUETO8DqFjVvKqtniTNk = new AtomicBoolean();
   public MioType0042 m$$eiZ6tBOzthLwMXKxAtPczF7MW3wkL55KCXtH8JqLXzbiXh7gKetWQo9C5NuKtS5lD37Xtov1n5EIbkbjDK39Z2abv9XWIcvad;
   private MioType0042 m$$XQqVSkRroU5s4v6IBdRy3cWfeuSaq9EplZKJLcFE9efMzGmNq1bwIOPfxbK30BQDjAI7GNw7lAeNpMiBG4ZgUI8gxXLxenRfM;
   public MioType0042 m$$ocI9x6O8n01CM2OwvK6sKfaGP0tUVj8nSZS6lBsvMhDOqQCmGzUArffky7MVhtvA9zYAnZG5Th2Yk06oF6kYSiCa1Y5zitZWK;
   private MioType0042 m$$9R952OeassWr6Xu3lKdrBugF5mMJEBL3goi4PEhImElLPc29tdXNTfXT6Ex30P19yrgCPvpq4hPFQ6bmYfvc19iVyOmwDERv4;
   private MioType0042 m$$xBYDm9n8hIlwbnheUQGu5rg6JWuULoCihxaxXqSPuOnZ4WQKdDF0iAAAQFDTgjh4GTsfsc8Mqjhmu56v53zSfGGlinKt0etj4;
   private final Map m$$S9KtIHNoPVrtqIPc1xVaAusBbVCckudbNHOZEYmonH6q9kqIttDSmtCjSDidkEAgiozxElFIXTDQWQcgTg1SX96AkUvoa39VP;
   private final List m$$BTjMwUastDOzVnICsIs9HbnrVEwdwut7lhgc1iTgJj9dLFXETGdIkcD8tCc1wNCpRC7kyRzFbGDnTtQH0FF23LuINVKT0FoJw;
   private final MioType0557 m$$3JpFLq5u0M903N1zPpHQWWRXphKU3lyOh7PIdOaEIpiU0V3zYEdUVrK3TLUn8MNi4SFVYNowuVhtILEx9l9ma6DhDzpLfIZOn;
   private int m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt;
   private Potion m$$fu9WOngq2otqDur2GCENbLE1JaPniuHbNZTOgOfqsocH2Kyc9CoYGjgjqkTnMNiiYSnCGmYUvXQ4kTibzrsNTYSNDY146k5xn;
   private boolean m$$K8HzPqdZotaG9ppRrmqqtiYqkZN7DpjmlQtnvxrkvauNHcbWzCGi7MlQfDiQCfO2AovRvQdbRecW5ynyG0fzscdkRGcRR7vQi;
   private static int protectionSeed = 1425692544;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ArrowsModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT, recoveredText$2());
      ArrowsModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$S9KtIHNoPVrtqIPc1xVaAusBbVCckudbNHOZEYmonH6q9kqIttDSmtCjSDidkEAgiozxElFIXTDQWQcgTg1SX96AkUvoa39VP = new HashMap();
      this.m$$BTjMwUastDOzVnICsIs9HbnrVEwdwut7lhgc1iTgJj9dLFXETGdIkcD8tCc1wNCpRC7kyRzFbGDnTtQH0FF23LuINVKT0FoJw = new ArrayList();
      this.m$$3JpFLq5u0M903N1zPpHQWWRXphKU3lyOh7PIdOaEIpiU0V3zYEdUVrK3TLUn8MNi4SFVYNowuVhtILEx9l9ma6DhDzpLfIZOn = new MioType0557();
   }

   @Override
   public void onEnable() {
      AtomicBoolean var1 = m$$g79recz4MK7KCynZET8wMdc5nmvojr78vcmsnaj1hgrgp9RrC5OACYXVLjtqogd5DSudn11antScrsUETO8DqFjVvKqtniTNk;
      if (var1.get()) {
         ArrowsModule var2 = this;
         var2.disable();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1514 var1) {
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Hand var2 = var5.getActiveHand();
      int var7 = -313431769;
      ArrowsModule var6 = this;
      PlayerEntity var3 = var6.m$$QRoZSVfo0HcjIObm6TuQKhKAZCCcxd0RpNRGFYwkQ8Gxq63Y68reHMMNQHzZ5rNYtNZ0QcN7a9APBhHDpSeQ0wxm23dqGXUcC(var7);
      Hand var9 = var2;
      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var10 = ((LivingEntity)var8).getStackInHand(var9);
      if (var10.getItem() instanceof RangedWeaponItem) {
         label28: {
            if (var3 != null) {
               if (this.m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt == -1) {
                  break label28;
               }

               ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var10001 = ((PlayerEntity)var11).getInventory();
               int var13 = this.m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt;
               PlayerInventory var12 = var10001;
               ItemStack var33 = var12.getStack(var13);
               PlayerEntity var16 = var3;
               ItemStack var15 = var33;
               ArrowsModule var14 = this;
               if (var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16) <= 0) {
                  break label28;
               }
            }

            int var28 = 436547539;
            ArrowsModule var27 = this;
            var27.m$$Zxcw8gBRfA6d1nUobpX1CDoUAeT15t90VENWybgo9mjxHoF2Wo3djIJFgFKpoLJzi9AXwYerJ1tNSQPQlta28RIX1Ls2icCv0(var28);
            MioType0042 var29 = this.m$$ocI9x6O8n01CM2OwvK6sKfaGP0tUVj8nSZS6lBsvMhDOqQCmGzUArffky7MVhtvA9zYAnZG5Th2Yk06oF6kYSiCa1Y5zitZWK;
            Boolean var30 = (Boolean)var29.getValue();
            if (!var30) {
               int var32 = 26501086;
               ArrowsModule var31 = this;
               var31.m$$BqyAKyPWJqVORoLRRC1IYWh6AJOzyGsYq3oNbgcxwleoRyT7CbRlshui4ZJe8cqqLvXhIac7pZ3MHOZZeFSjyb1toApfHv9QF(var32);
            }

            return;
         }

         ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var18 = ((PlayerEntity)var17).getInventory();
         int var4 = var18.getSelectedSlot();
         int var10000 = (var4 + 1) % 9;
         int var20 = -1456070922;
         int var19 = var10000;
         MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var19, var20);
         Direction var23 = Direction.DOWN;
         BlockPos var22 = BlockPos.ORIGIN;
         Action var21 = Action.RELEASE_USE_ITEM;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21, var22, var23);
         int var25 = -1456070922;
         int var24 = var4;
         MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var24, var25);
         MioType1514 var26 = var1;
         var26.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1139 var1) {
      MioType0042 var2 = this.m$$ocI9x6O8n01CM2OwvK6sKfaGP0tUVj8nSZS6lBsvMhDOqQCmGzUArffky7MVhtvA9zYAnZG5Th2Yk06oF6kYSiCa1Y5zitZWK;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         MioType1139 var4 = var1;
         Hand var7 = var4.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
         MioType1139 var6 = var1;
         ArrowsModule var5 = this;
         var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0469 var1) {
      MioType0042 var2 = this.m$$ocI9x6O8n01CM2OwvK6sKfaGP0tUVj8nSZS6lBsvMhDOqQCmGzUArffky7MVhtvA9zYAnZG5Th2Yk06oF6kYSiCa1Y5zitZWK;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         MioType0469 var4 = var1;
         Hand var7 = var4.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
         MioType0469 var6 = var1;
         ArrowsModule var5 = this;
         var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 200)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1257 var1) {
      int var9 = -313431769;
      ArrowsModule var8 = this;
      Object var2 = var8.m$$QRoZSVfo0HcjIObm6TuQKhKAZCCcxd0RpNRGFYwkQ8Gxq63Y68reHMMNQHzZ5rNYtNZ0QcN7a9APBhHDpSeQ0wxm23dqGXUcC(var9);
      if (var2 == null) {
         var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      }

      Map var10 = this.m$$S9KtIHNoPVrtqIPc1xVaAusBbVCckudbNHOZEYmonH6q9kqIttDSmtCjSDidkEAgiozxElFIXTDQWQcgTg1SX96AkUvoa39VP;
      Set var10000 = var10.entrySet();
      Predicate<Entry> lambdaLocal12 = var0 -> {
         Entry var1x = var0;
         Long var2x = (Long)var1x.getValue();
         return var2x + 750L < System.currentTimeMillis();
      };
      Set var11 = var10000;
      var11.removeIf(lambdaLocal12);
      int var3 = -1;
      int var4 = -1;
      int var5 = 0;

      while (true) {
         ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var14 = ((PlayerEntity)var13).getInventory();
         if (var5 >= var14.size()) {
            this.m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt = var4;
            if (this.m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt != -1) {
               ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var10001 = ((PlayerEntity)var21).getInventory();
               int var23 = this.m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt;
               PlayerInventory var22 = var10001;
               ItemStack var27 = var22.getStack(var23);
               int var25 = -1968154896;
               ItemStack var24 = var27;
               this.m$$fu9WOngq2otqDur2GCENbLE1JaPniuHbNZTOgOfqsocH2Kyc9CoYGjgjqkTnMNiiYSnCGmYUvXQ4kTibzrsNTYSNDY146k5xn = MioType0730.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(
                  var24, var25
               );
            }

            return;
         }

         ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var26 = ((PlayerEntity)var15).getInventory();
         int var17 = var5;
         PlayerInventory var16 = var26;
         ItemStack var6 = var16.getStack(var17);
         Object var20 = var2;
         ItemStack var19 = var6;
         ArrowsModule var18 = this;
         int var7 = var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20);
         if (var7 >= 0 && var7 > var3) {
            var4 = var5;
            var3 = var7;
         }

         var5++;
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      label18: {
         MioType0042 var2 = this.m$$eiZ6tBOzthLwMXKxAtPczF7MW3wkL55KCXtH8JqLXzbiXh7gKetWQo9C5NuKtS5lD37Xtov1n5EIbkbjDK39Z2abv9XWIcvad;
         Boolean var3 = (Boolean)var2.getValue();
         if (var3) {
            if (this.m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt == -1) {
               break label18;
            }

            ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var10001 = ((PlayerEntity)var4).getInventory();
            int var6 = this.m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt;
            PlayerInventory var5 = var10001;
            ItemStack var13 = var5.getStack(var6);
            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var8 = var13;
            ArrowsModule var7 = this;
            if (var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9) <= 0) {
               break label18;
            }

            int var12 = -2961778;
            ArrowsModule var11 = this;
            var11.m$$ac6PLpLaFHUfllno9uuaFF67O4UPaPVlb2MrpMdwHMEp2SVatGGthdLYocebrp5lk8OEBffsFtuCSQnE4e3UsI08nue7Kzztv(var12);
         }

         return;
      }

      ArrowsModule var10 = this;
      var10.disable();
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0065 var1, Hand var2) {
      Hand var4 = var2;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var5 = ((LivingEntity)var3).getStackInHand(var4);
      if (var5.getItem() instanceof RangedWeaponItem) {
         if (this.m$$K8HzPqdZotaG9ppRrmqqtiYqkZN7DpjmlQtnvxrkvauNHcbWzCGi7MlQfDiQCfO2AovRvQdbRecW5ynyG0fzscdkRGcRR7vQi) {
            this.m$$K8HzPqdZotaG9ppRrmqqtiYqkZN7DpjmlQtnvxrkvauNHcbWzCGi7MlQfDiQCfO2AovRvQdbRecW5ynyG0fzscdkRGcRR7vQi = false;
         } else {
            MioType0065 var6 = var1;
            var6.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            int var8 = 26501086;
            ArrowsModule var7 = this;
            var7.m$$BqyAKyPWJqVORoLRRC1IYWh6AJOzyGsYq3oNbgcxwleoRyT7CbRlshui4ZJe8cqqLvXhIac7pZ3MHOZZeFSjyb1toApfHv9QF(var8);
            MioType0530 var10000 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
            Runnable var10 = this::m$$GaRoDGTVqDAsIYesMumIfzizAHJm92qt0fi8iNvzAISe4dYS9JJWmMTqkiUa4b1TJk5wB8uOCIkIo8gKddKO04K6cIoT1f6To;
            MioType0530 var9 = var10000;
            var9.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10);
            this.m$$K8HzPqdZotaG9ppRrmqqtiYqkZN7DpjmlQtnvxrkvauNHcbWzCGi7MlQfDiQCfO2AovRvQdbRecW5ynyG0fzscdkRGcRR7vQi = true;
         }
      }
   }

   private void m$$BqyAKyPWJqVORoLRRC1IYWh6AJOzyGsYq3oNbgcxwleoRyT7CbRlshui4ZJe8cqqLvXhIac7pZ3MHOZZeFSjyb1toApfHv9QF(int var1) {
      int var9 = (1253672047 ^ var1 >>> 4) - -1407802884 ^ protectionSeed & var1;
      long var7 = 50L;
      MioType0557 var6 = this.m$$3JpFLq5u0M903N1zPpHQWWRXphKU3lyOh7PIdOaEIpiU0V3zYEdUVrK3TLUn8MNi4SFVYNowuVhtILEx9l9ma6DhDzpLfIZOn;
      if (var6.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var7, var9)) {
         int var2 = 0;

         while (true) {
            ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var11 = ((PlayerEntity)var10).getInventory();
            if (var2 >= var11.size()) {
               return;
            }

            ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var10000 = ((PlayerEntity)var12).getInventory();
            int var14 = var2;
            PlayerInventory var13 = var10000;
            ItemStack var3 = var13.getStack(var14);
            ItemStack var15 = var3;
            if (var15.getItem() instanceof ArrowItem) {
               if (var2 != this.m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt) {
                  int var4 = var2;
                  int var17 = 1854649038 - (-1425692545 | var1) ^ var1 >>> 1;
                  MioType0557 var16 = this.m$$3JpFLq5u0M903N1zPpHQWWRXphKU3lyOh7PIdOaEIpiU0V3zYEdUVrK3TLUn8MNi4SFVYNowuVhtILEx9l9ma6DhDzpLfIZOn;
                  var16.reset(var17);
                  MioType0948 var40 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
                  int var18 = 1307210301;
                  int var10002 = (Integer.reverseBytes(var18) ^ var1 - 37) + 43 << 16;
                  int var19 = 1307210301;
                  int var20 = (var10002 | (Integer.reverseBytes(var19) ^ var1 - 37) + 43 >>> 16) ^ 1425692585;
                  int var23 = Integer.reverse(var20) - 37;
                  boolean var22 = true;
                  MioType0948 var21 = var40;
                  var21.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var22, var23);
                  MioType0626 var41 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                  Runnable var10001 = () -> {
                     int var3x = -1867425045;
                     int var2x = var4;
                     int var10000x = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                        var2x, var3x
                     );
                     int var5x = -1867425045;
                     int var4x = this.m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt;
                     int var10001x = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                        var4x, var5x
                     );
                     int var8 = -1023718069;
                     int var7x = var10001x;
                     int var6x = var10000x;
                     MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6x, var7x, var8);
                  };
                  int var24 = ((-1847205497 + (protectionSeed - var1) >>> 6 | -1847205497 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
                  int var27 = Integer.reverseBytes(var24) ^ protectionSeed;
                  Runnable var26 = var10001;
                  MioType0626 var25 = var41;
                  var25.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var26, var27);
                  int var30 = ((-185584746 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-185584746 - (protectionSeed ^ var1) ^ var1 + 31) << 19)
                     ^ 1425692561;
                  boolean var29 = false;
                  MioType0948 var28 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
                  var28.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var29, var30);
                  this.m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt = -1;
               }

               if (this.m$$fu9WOngq2otqDur2GCENbLE1JaPniuHbNZTOgOfqsocH2Kyc9CoYGjgjqkTnMNiiYSnCGmYUvXQ4kTibzrsNTYSNDY146k5xn != null) {
                  Potion var31 = this.m$$fu9WOngq2otqDur2GCENbLE1JaPniuHbNZTOgOfqsocH2Kyc9CoYGjgjqkTnMNiiYSnCGmYUvXQ4kTibzrsNTYSNDY146k5xn;
                  List var32 = var31.getEffects();
                  Iterator var39 = var32.iterator();

                  while (true) {
                     Iterator var33 = var39;
                     if (!var33.hasNext()) {
                        break;
                     }

                     Iterator var34 = var39;
                     StatusEffectInstance var5 = (StatusEffectInstance)var34.next();
                     List var42 = this.m$$BTjMwUastDOzVnICsIs9HbnrVEwdwut7lhgc1iTgJj9dLFXETGdIkcD8tCc1wNCpRC7kyRzFbGDnTtQH0FF23LuINVKT0FoJw;
                     StatusEffectInstance var35 = var5;
                     RegistryEntry var36 = var35.getEffectType();
                     StatusEffect var38 = (StatusEffect)var36.value();
                     List var37 = var42;
                     var37.add(var38);
                  }
               }

               return;
            }

            var2++;
         }
      }
   }

   private PlayerEntity m$$QRoZSVfo0HcjIObm6TuQKhKAZCCcxd0RpNRGFYwkQ8Gxq63Y68reHMMNQHzZ5rNYtNZ0QcN7a9APBhHDpSeQ0wxm23dqGXUcC(int var1) {
      MioType0042 var12 = this.m$$eiZ6tBOzthLwMXKxAtPczF7MW3wkL55KCXtH8JqLXzbiXh7gKetWQo9C5NuKtS5lD37Xtov1n5EIbkbjDK39Z2abv9XWIcvad;
      Boolean var13 = (Boolean)var12.getValue();
      if (var13) {
         return m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      }

      ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var10000 = ((Entity)var14).getPitch();
      int var15 = ((-1588684237 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-1588684237 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 1425692561;
      if (var10000 < Float.intBitsToFloat(var15)) {
         return m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      }

      AbstractClientPlayerEntity var2 = null;
      long var16 = 5183643170566569984L;
      double var3 = Float.MAX_VALUE;
      ClientWorld var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var19 = var18.getPlayers();
      Iterator var5 = var19.iterator();

      while (true) {
         Iterator var20 = var5;
         if (!var20.hasNext()) {
            return var2;
         }

         Iterator var21 = var5;
         AbstractClientPlayerEntity var6 = (AbstractClientPlayerEntity)var21.next();
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != var6) {
            AbstractClientPlayerEntity var23 = var6;
            MioType0973 var22 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (!var22.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var23)) {
               int var25 = (int)(-1838419141L ^ var1 >>> 8);
               AbstractClientPlayerEntity var24 = var6;
               float[] var7 = MioType0626.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(
                  (Entity)var24, var25
               );
               ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               var10000 = ((Entity)var26).getYaw();
               float var28 = var7[0];
               float var27 = var10000;
               var10000 = MathHelper.angleBetween(var27, var28);
               AbstractClientPlayerEntity var29 = var6;
               EntityPose var31 = ((Entity)var29).getPose();
               AbstractClientPlayerEntity var30 = var6;
               EntityDimensions var32 = ((LivingEntity)var30).getDimensions(var31);
               float var10001 = var32.width();
               int var33 = ((-2035600402 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var1) & 0xFF);
               float var8 = var10000 - var10001 * Float.intBitsToFloat(var33);
               ClientPlayerEntity var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               var10000 = ((Entity)var34).getPitch();
               float var36 = var7[1];
               float var35 = var10000;
               var10000 = MathHelper.angleBetween(var35, var36);
               AbstractClientPlayerEntity var37 = var6;
               EntityPose var39 = ((Entity)var37).getPose();
               AbstractClientPlayerEntity var38 = var6;
               EntityDimensions var40 = ((LivingEntity)var38).getDimensions(var39);
               var10001 = var40.height();
               int var41 = ((1972335627 + var1 >>> 5 | 1972335627 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
               float var9 = var10000 - var10001 * Float.intBitsToFloat(var41);
               MioType0042 var42 = this.m$$9R952OeassWr6Xu3lKdrBugF5mMJEBL3goi4PEhImElLPc29tdXNTfXT6Ex30P19yrgCPvpq4hPFQ6bmYfvc19iVyOmwDERv4;
               Float var43 = (Float)var42.getValue();
               if (!(var8 > var43)) {
                  MioType0042 var44 = this.m$$9R952OeassWr6Xu3lKdrBugF5mMJEBL3goi4PEhImElLPc29tdXNTfXT6Ex30P19yrgCPvpq4hPFQ6bmYfvc19iVyOmwDERv4;
                  Float var45 = (Float)var44.getValue();
                  if (!(var9 > var45)) {
                     double var54 = var8;
                     double var48 = var9;
                     double var46 = var54;
                     double var10 = Math.hypot(var46, var48);
                     if (var10 < var3) {
                        var2 = var6;
                        var3 = var10;
                     }
                  }
               }
            }
         }
      }
   }

   private int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var1, Object var2) {
      ItemStack var13 = var1;
      if (var13.getItem() instanceof ArrowItem && var2 instanceof PlayerEntity var3) {
         Potion var4;
         boolean var10000;
         label54: {
            int var15 = -1968154896;
            ItemStack var14 = var1;
            var4 = MioType0730.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var14, var15);
            if (var3 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
               PlayerEntity var17 = var3;
               MioType0973 var16 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               if (!var16.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var17)) {
                  var10000 = false;
                  break label54;
               }
            }

            var10000 = true;
         }

         boolean var5 = (boolean)var10000;
         int var6 = 0;
         Potion var18 = var4;
         List var19 = var18.getEffects();
         if (var19.isEmpty()) {
            var6 = var5 ? -1 : 1;
         }

         Potion var20 = var4;
         List var21 = var20.getEffects();
         Iterator var7 = var21.iterator();

         while (true) {
            Iterator var22 = var7;
            if (!var22.hasNext()) {
               return var6;
            }

            Iterator var23 = var7;
            StatusEffectInstance var8 = (StatusEffectInstance)var23.next();
            StatusEffectInstance var24 = var8;
            RegistryEntry var9 = var24.getEffectType();
            RegistryEntry var26 = var9;
            PlayerEntity var25 = var3;
            boolean var10 = ((LivingEntity)var25).hasStatusEffect(var26);
            if (var10) {
               RegistryEntry var28 = var9;
               PlayerEntity var27 = var3;
               StatusEffectInstance var11 = ((LivingEntity)var27).getStatusEffect(var28);
               MioContract1766 var29 = (MioContract1766)var11;
               float var12 = var29.mio$getDurationRation();
               int var30 = 1120403456;
               float var43 = var12 * 100.0F;
               MioType0042 var31 = this.m$$xBYDm9n8hIlwbnheUQGu5rg6JWuULoCihxaxXqSPuOnZ4WQKdDF0iAAAQFDTgjh4GTsfsc8Mqjhmu56v53zSfGGlinKt0etj4;
               Integer var32 = (Integer)var31.getValue();
               if (var43 < var32.intValue()) {
                  var10 = false;
               }
            }

            if (!var10) {
               Map var44 = this.m$$S9KtIHNoPVrtqIPc1xVaAusBbVCckudbNHOZEYmonH6q9kqIttDSmtCjSDidkEAgiozxElFIXTDQWQcgTg1SX96AkUvoa39VP;
               RegistryEntry var33 = var9;
               Object var35 = var33.value();
               Map var34 = var44;
               if (!var34.containsKey(var35)) {
                  RegistryEntry var36 = var9;
                  StatusEffect var41 = (StatusEffect)var36.value();
                  StatusEffect var37 = var41;
                  int var10000IntegerPhi;
if (!var37.isInstant()) {
                     StatusEffectInstance var38 = var8;
                     var10000IntegerPhi = var38.getAmplifier();
                  } else {
                     var10000IntegerPhi = 0;
                  }

                  int var42 = var10000IntegerPhi + 1;
                  RegistryEntry var40 = var9;
                  ArrowsModule var39 = this;
                  if (var39.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var40) != var5) {
                     var42 *= -1;
                  }

                  var6 += var42;
               }
            }
         }
      } else {
         return -1;
      }
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(RegistryEntry var1) {
      if (var1 == StatusEffects.SLOW_FALLING) {
         return false;
      }

      RegistryEntry var2 = var1;
      StatusEffect var3 = (StatusEffect)var2.value();
      return var3.isBeneficial();
   }

   public boolean m$$13A14mzZwqioSox3HHy7vAHDZBq5rsfZ2rIofIzy7YgCkmTtvFPmZb6MoNB5OatLTKuK4tS98dFuHlpyrw2mKfMXmMPV4Nynu(int var1) {
      ArrowsModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$eiZ6tBOzthLwMXKxAtPczF7MW3wkL55KCXtH8JqLXzbiXh7gKetWQo9C5NuKtS5lD37Xtov1n5EIbkbjDK39Z2abv9XWIcvad;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            int var6 = (int)(-1681614500L ^ var1 >>> 8);
            Item var5 = Items.BOW;
            if (MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var5, var6) != -1) {
               ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!var7.isUsingItem()) {
                  return true;
               }

               AtomicBoolean var8 = m$$g79recz4MK7KCynZET8wMdc5nmvojr78vcmsnaj1hgrgp9RrC5OACYXVLjtqogd5DSudn11antScrsUETO8DqFjVvKqtniTNk;
               if (var8.get()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void m$$ac6PLpLaFHUfllno9uuaFF67O4UPaPVlb2MrpMdwHMEp2SVatGGthdLYocebrp5lk8OEBffsFtuCSQnE4e3UsI08nue7Kzztv(int var1) {
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var6 = ((PlayerEntity)var5).getInventory();
      int var2 = var6.getSelectedSlot();
      int var8 = (-253632596 + (~var1 & protectionSeed) ^ var1 >>> 3) - 1407802880;
      Item var7 = Items.BOW;
      int var3 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var7, var8);
      MioType0626 var10000 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
      float[] var10001 = new float[((1615412544 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (1615412544 - (protectionSeed ^ var1) ^ var1 + 31) << 19)
         ^ 1425692561];
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var10001[0] = ((Entity)var9).getYaw();
      var10001[1] = -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      int var12 = (485 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
      float[] var11 = var10001;
      MioType0626 var10 = var10000;
      var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var12);
      if (var3 != -1) {
         ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!var13.isUsingItem()) {
            ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var4 = ((Entity)var14).getPitch();
            int var15 = ((1306588120 + (protectionSeed - var1) >>> 6 | 1306588120 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
            int var17 = Integer.reverseBytes(var15) ^ protectionSeed;
            int var16 = var3;
            MioType1253.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var16, var17);
            float var19 = -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
            ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((Entity)var18).setPitch(var19);
            Hand var22 = Hand.MAIN_HAND;
            ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ClientPlayerInteractionManager var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
            var20.interactItem((PlayerEntity)var21, var22);
            float var24 = var4;
            ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((Entity)var23).setPitch(var24);
            AtomicBoolean var25 = m$$g79recz4MK7KCynZET8wMdc5nmvojr78vcmsnaj1hgrgp9RrC5OACYXVLjtqogd5DSudn11antScrsUETO8DqFjVvKqtniTNk;
            if (!var25.get()) {
               boolean var27 = true;
               AtomicBoolean var26 = m$$g79recz4MK7KCynZET8wMdc5nmvojr78vcmsnaj1hgrgp9RrC5OACYXVLjtqogd5DSudn11antScrsUETO8DqFjVvKqtniTNk;
               var26.set(var27);
               MioType0530 var33 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
               Runnable var34 = () -> {
                  ClientPlayerEntity var3x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ClientPlayerInteractionManager var2x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
                  var2x.stopUsingItem((PlayerEntity)var3x);
                  int var5x = 1002650110;
                  int var4x = var2;
                  MioType1253.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var4x, var5x);
                  MioType0530 var10000x = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
                  Runnable var10001x = this::m$$Aj1dsyKWRGWr0YrJt49jIaPfIwPcAnYotj7f0lcKr7Z7PVHAIeTcIIAH50ZR0hs86WKhI3i9IBQWNtPrvWBOyIWlPMLqpAVub;
                  byte var8x = 1;
                  Runnable var7x = var10001x;
                  MioType0530 var6x = var10000x;
                  var6x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7x, var8x);
               };
               MioType0042 var28 = this.m$$XQqVSkRroU5s4v6IBdRy3cWfeuSaq9EplZKJLcFE9efMzGmNq1bwIOPfxbK30BQDjAI7GNw7lAeNpMiBG4ZgUI8gxXLxenRfM;
               Integer var29 = (Integer)var28.getValue();
               int var32 = var29;
               Runnable var31 = var34;
               MioType0530 var30 = var33;
               var30.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31, var32);
            }

            return;
         }
      }
   }

   private void m$$Aj1dsyKWRGWr0YrJt49jIaPfIwPcAnYotj7f0lcKr7Z7PVHAIeTcIIAH50ZR0hs86WKhI3i9IBQWNtPrvWBOyIWlPMLqpAVub() {
      boolean var2 = false;
      AtomicBoolean var1 = m$$g79recz4MK7KCynZET8wMdc5nmvojr78vcmsnaj1hgrgp9RrC5OACYXVLjtqogd5DSudn11antScrsUETO8DqFjVvKqtniTNk;
      var1.set(var2);
      ArrowsModule var3 = this;
      var3.disable();
   }

   private void m$$Zxcw8gBRfA6d1nUobpX1CDoUAeT15t90VENWybgo9mjxHoF2Wo3djIJFgFKpoLJzi9AXwYerJ1tNSQPQlta28RIX1Ls2icCv0(int var1) {
      List var4 = this.m$$BTjMwUastDOzVnICsIs9HbnrVEwdwut7lhgc1iTgJj9dLFXETGdIkcD8tCc1wNCpRC7kyRzFbGDnTtQH0FF23LuINVKT0FoJw;
      Iterator var2 = var4.iterator();

      while (true) {
         Iterator var5 = var2;
         if (!var5.hasNext()) {
            List var12 = this.m$$BTjMwUastDOzVnICsIs9HbnrVEwdwut7lhgc1iTgJj9dLFXETGdIkcD8tCc1wNCpRC7kyRzFbGDnTtQH0FF23LuINVKT0FoJw;
            var12.clear();
            return;
         }

         Iterator var6 = var2;
         StatusEffect var3 = (StatusEffect)var6.next();
         Map var10000 = this.m$$S9KtIHNoPVrtqIPc1xVaAusBbVCckudbNHOZEYmonH6q9kqIttDSmtCjSDidkEAgiozxElFIXTDQWQcgTg1SX96AkUvoa39VP;
         long var7 = System.currentTimeMillis();
         Long var11 = var7;
         StatusEffect var10 = var3;
         Map var9 = var10000;
         var9.put(var10, var11);
      }
   }

   private void m$$GaRoDGTVqDAsIYesMumIfzizAHJm92qt0fi8iNvzAISe4dYS9JJWmMTqkiUa4b1TJk5wB8uOCIkIo8gKddKO04K6cIoT1f6To() {
      ((MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh).setItemUseCooldown(0);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      m[0] = ")N{\u001eeT'G<\u0016bOjFqWEM\u0006Lm9t|1g\u001b?;k\bD\u0001<cy%Y>9z\f&cm2C~<b\u0005\u0015[v|dc\u0015K\u0003\u0013Z\r9<K\u0002\u007f\u0000\teas@7\u0006Y\t)i!?Yt7\u001b>\u0007Kb\t\u0019>8kZ\u001dF8']h+gl>nO*\u001d7KA";
      m[1] = "\u000b\u001d\u000ec+g\u0000\u0012\u001f,W~\u000f\u0012\u0019`in";
      m[2] = int.class;
      n[2] = "java/lang/Integer";
      m[3] = void.class;
      n[3] = "java/lang/Void";
      m[4] = "h+Q\u001b.if\"\u0016\u0013)r+#[R.L6%\u001a?\rVC\u0003,\u0001\u0016_6 7\u0018#cP \u0019\u001d5D5\"\u00068v~n\u001f<\f\u000146-;\u001951R\u0018\u001e\f%ca6*\u0012\u00174c~55\t@\u007fx=\u001f2P`\u001c9<=4@\u0003.#v6H+,\u0005tGT8\r\u001e\u00131m~\r\u0003\u001f";
      m[5] = "sF\t\u001di9sF\u001eAe6i\r\u001e_e#n|K\u00002";
      m[6] = "ohm\u0012~LohzNrCu#zPrVrR(\n&\u0012";
      m[7] = "6l\u0004\u0002^(=c\u0015M9*(h\u0015\u0006\u0002";
      m[8] = "*_o\u001c\u000e\u0004*_x@\u0002\u000b0\u0014x^\u0002\u001e7e,\u0006U";
      m[9] = float.class;
      n[9] = "java/lang/Float";
      m[10] = "\u000ebs\u0016d*\u000ebdJh%\u0014)dTh0\u0013X6\n?{";
      m[11] = ">\r\u000b \u0005w>\r\u001c|\tx$F\u001cb\tm#7N<^'";
      m[12] = "e~neW\ne~y9[\u0005\u007f5y'[\u0010xD+|\u0003Q";
      m[13] = "S>oa_8]7(iX#\u00106e({bD\u001d\t[\u0006\u0005i\u00146jr\u001bPnxey\u0010qo\u0003UN\u0002}l/hydFn1kR0\u00076\u0005D{\u0013V8\u0003}fev52}L1[\u000eud\u0001\u001d|,\u0016j^\r\r:\u000e>b\u0014\u000b8 Os:s.\u0005OxnT5\t`@\u001eo\u0013\u0017gs";
      m[14] = "l\u007f";
      m[15] = "A\u0006xQ\u0011]A\u0006o\r\u001dR[Mo\u0013\u001dG\\<=IJ\u0005";
      m[16] = "Jv'v\u000bTT~=9FNNt$eWDNc\u007fvQNM~29dUOz8tgNO{4vK";
      m[17] = boolean.class;
      n[17] = "java/lang/Boolean";
      m[18] = "IU\u0015\u001douG\\R\u0015hn\n]\u001fT6MjjO*5{aZ\u0002\u00075#\u0016\u0002S\u001bJ`N@o>Pu\u0017us7NjVWH>us]}w\u0013oW~@P\u0005\\t\u001cX\u000b\u00032r`\\\t!gOPd}DGqkS_\u0000@(~cc5^Jmh\u00026OQk\b\r\u0017wbI_\\9b";
      m[19] = ";e`\u007fMj0jq0,d;auj";
      m[20] = "%XlD4\u0015+Q+L3\u000efPf\r\u001c*{\f\u0000o5\u0018\u001a\u0005\flm\u0019&j;A3I=\u00046e\n\u0019\u0004Q {9\u0016}U\t\u001f'4&Q&Qi.\u000bR [hL\u0003R:M3\u0011\u0000p\f{3\u000fp\b3N\u0017O+vuyhJ9nuc\u001e\np|-h\u000f\t\u0010I/j8N\u007fQz\u007f\u0005";
      m[21] = "qrl2\u001b,z}}}w/t\u007f\u007f2[";
      m[22] = "W(\u0002%?dY!E-8\u007f\u0014 \bl\u0003ft\u007f^x&|r\u001bdq\u0013[r\u0017c-f]\t:\u007f{&:l\t\\xeRI,N\r;\\c\u000e~$;>h9vy\u001cFr%@\u0011\u0017~v8d\u001d\u000exx*\u0019\n8OR\u0004D-\u001cjS!e\u001b\u0018[S%j'\u0013CQ\bv1\u001eoW7\u0018\u007f?";
      m[23] = "_Vr49xQ_5<>c\u001c^x}aZdAo<\u001aMUk(\u0014\u0006}S\u000b\b\u001b\u0000!Q[\u001e\u0000\"oq\u0004\u001d`\u0015mwW\n*={Gf\t\u001c6q\u0000\u0007\u0019i>f^\u0002?*< C\u0007\b\u0015eU@~k1\"@{\u00028 \u0017c~v\f+)Pe\u007f.\u000b=s\u0004W1\u001c?\u007fv\u000b$n9";
      m[24] = "\\}w'MtRt0/Jo\u001fu}nAARm\u001e$powUj\u0010|}kH7#WHt_.{H.|!\u00178jZ\u0006h8\u0013V)Hk\u0015xB)\u0005(\u000f:GIAM2\u0010b*{,1\u0012H(W//\fEx`L#=\u0013*R*\u001b\u0010T+\u0001.58gHw/)\u0010V/\u0003o\u0001\fG";
      m[25] = "$y7O\u0011\u0002$y \u0013\u001d\r>2 \r\u001d\u00189CrVER";
      m[26] = "Ah0_+5_`*\u0010V%_";
      m[27] = "vU6<)Jh],saJrW44hQ2d28cV\u007fU48";
      m[28] = "n^< fc`W{(ax-V6i__jME\u00006B7\u0002u\u000f>nJS\\7D<A\u007f_\u0018zzJ^s=<YFlk$xngOc<GxkXX\u000b[|OXa\u001dJuY\\E:CUG]]\bmMI\r^\u000f`VWkD|z\\4xq=~iHA'\u0007@E:A!\u001eJ";
      m[29] = "\u001a\u0006KAQB\u001a\u0006\\\u001d]M\u0000M\\\u0003]X\u0007<\u000eW\b\u0019";
      m[30] = "sOZ+jfmG@d\tri";
      m[31] = "b's=gml.45`v!/ytTZG\u0011\b#|7C\u000e/fTn^\u00103g[FU\u0003+cxjU;\u001c#>EEv\u0019)Iai5\u001a)jRz\u000ee\n_XU\fe\u0016=T7\u000b\rc=@u4d;MZH\u0016\f3<X}\f\u00059mrv\u0018\u001a4juB2<!drA\u00041=W";
      m[32] = "Jv\u001etK\u0004Jv\t(G\u000bP=\t6G\u001eWLXb\u0012[\u0000p\u0006;U\u001e{!Rn\u0011";
      m[33] = "B\u0011Cwo\u0019B\u0011T+c\u0016XZT5c\u0003_+\u0005j1H";
      m[34] = "6\u0005%h676\u000524:8,N2*:-+?cunn";
      m[35] = "\u0003'%aIV\u0003'2=EY\u0019l2#EL\u001e\u001d`}\u001d\u000e";
      m[36] = "O\u007fUOj\u0012O\u007fB\u0013f\u001dU4B\rf\bRE\u0017Y?K";
      m[37] = ">\u001fVb\u007fR5\u0010G-\u0002G'\nEn";
      m[38] = long.class;
      n[38] = "java/lang/Long";
      m[39] = ",$\u0010VvX2,\n\u0019\u0011Y#7\u0007C7_";
      m[40] = "kL3M[|uD)\u00029`rY";
      m[41] = "\u000ev$<\u000ba\u0005y5sib\np";
      m[42] = "\u0018\u0011FD{\u0006\u0016\u0018\u0001L|\u001d[\u0019L\rU/<8/N+\u0000/\u0019%|{!!\u00049\u001f#\u00070C\u0005\u0019g.\u001a=\u000eqF\u001f\u0018\u0013]\u0019J\u0013;\u0013\u0019S\"\u0004/\u0016\u0007O \u0011M\u0000\tM{,\u0012<\u000f]Z^\u001cM\t\u001aQ\u0005-M;\u007fH^@M\u0003xy\u000e-\u0011=\\ZX\r\u0019X^WZ\u001d$\u0000pp";
      m[43] = "X\u0006_YnPX\u0006H\u0005b_BMH\u001bbJE<\u001cC1";
      m[44] = "#mEzk\u0005#mR&g\n9&R8g\u001f>W\u0005d3\\";
      m[45] = "&KG1H\u000b-DV~ \u000b#KE";
      m[46] = "!5-i:+/<ja=0b=' \nr\u0015i@Cer.\u00042Few*=Ia>)\u0004\u0003sh\u0019\u000e\u00071llj\u001c 7b0\u0019\t|!IK1(<\"hR\u0001\u000f!\nsp<\u0015\u0005\u0004wL1%:\u001aRV)'='FW:\u0014/\u0004KV\u0005t&d@Qfw9\u00130~+\u0006ydF~\u0012";
      m[47] = "ECBwUyECU+Yv_\bU5YcXy\u0002i\f(";
      m[48] = "0o#A^:0o4\u001dR5*$4\u0003R -Ua\\\u000b";
      m[49] = "<s\"GbG<s5\u001bnH&85\u0005n]!Ig[6\u0019";
      m[50] = "*:";
      m[51] = "?\bV_C\u0019?\bA\u0003O\u0016%CA\u001dO\u0003\"2\u0011D\u001dB";
      m[52] = "\u0015\f\u007fPr8\u001e\u0003n\u001f\u0018;\n\u000feT";
      m[53] = double.class;
      n[53] = "java/lang/Double";
      m[54] = "}\\+\nO\bvS:E,\u0005cU";
      m[55] = "a\u0005T'%A\u007f\rNhFU{@g(\u007fFr";
      m[56] = "\u0019&TMDy\u0017/\u0013ECbZ.^\u0004hU\u0003\u0006\u001fLf ;.?\u0013AQ\u001b'+Fc.B\u0004\u001eKTG\u0006t\rT\u0018x\u00160\u0012vdS:%\u001cgoY6t\u000fJoY,\u0007\u001dJLE\u0007\".glA14\u0013\u0018`_%!\u0011ag!F$\u0012v\u001bO\u0000\u00130LJp@\u0016Mmas z?ml";
      m[57] = "24\u0000bU624\u0017>Y9(\u007f\u0017 Y,/\u000eE~\u0001l";
      m[58] = "\u0002pLEx-\fy\u000bM\u007f6AxF\fI\u0001\u0002Z)qA\u0007\u0004Q\u0016z!\t\u0018!Tma3\u0006l/\u0018At\u0001G\u0005`\\\u0006[`\u000f\u0011)8\u0000W:]v\u0003-m+\u0019#/6C0@@7Zs\nbR\u0003\u000e_\u000f\u001e^s\u0018[\u0001\u0019a\u0006#F\f\u001f%v]-Qopz?CVoi\u0017-S\ta_";
      m[59] = "=Z}RlD3S:Zk_~Rw\u001bOs\u001dx\u0001{Qf1v7h1\\&k&e_Xdn6h=z\u0004X\u0019HN^2O$\u000e]]3L$f7h8\r\u0015ysj6G\u0014~vM\u0011He\tGi\tv'M6\u0013$u\nVdb\u001bj\u0006{Gd\u0014f\u0012QPA\u001a[$j3h\u0014\raOK";
      m[60] = "\u001a[\u000fW\u000fC\u0014RH_\bXYS\u0005\u001e\u001f[\u0003[Hr0i4{{\n%['\r\u0016_.C&\\\u0011N\u0016cOK[\u000e\u0001{2S\u0018V-].RviP\u001a\u0000FJt\u0002\u0019-S\u0014~<~\u0000}\u0011s,h\u001fKt^\u000e\u001a\u0000JMbRM;DX_7J\u001b}CV0k\"tkH\u001ci\u0005Q[m\u0000";
      m[61] = "W!puOc\u0001j#h,g\fmBgH{\u0007\u0011%|R=[mznH8j";
      m[62] = "\u0003\\s\u0004Gx\u001d_y\u00139b\u0006\\c\u0011_u'G|\u0011|h\u001fBx\u00079p\u0016^tBS3\u0016X}|";
      m[63] = "2\n\u0011wB6lW\b'$+8\u0012\u001aqH\u0019hSE-$$+\n\u0011)@\u007f'\f\u0015\u0016";
      m[64] = "BOa\t\\=[@v\u001fa%U\u0001rm\r|]\u0015~\r\u0019=\u0004I\u000e";
      m[65] = "CoDS_\b\u0014'WY'\u001c\u0013bKRK.@&\u0016\u0005'F@zJZC@\u0006zE5";
      m[66] = "?\u001a{8\u001bc!K-r\"e(\u001c\u001ce\u001di \u0000|q\\0|pvwFg{\u0014-{@cD";
      m[67] = "w4Qt\u0016\u0014u=O,q\no!`)\r\u0010U:d,\u0016\u0002u]\u0013:\u000fP8!L(\u0015U\tcO*A\u001b2e\u0013:\u001fk";
      m[68] = "^O\u0013Nz\u0006PI@A\u0010\r\u001c\u001d\u000bZw\u0014|i4YR0Jl7u*Uik\u000eBN\u0019i]\u000ejO\u0007Z]-inT\\{\u0010bZ8KQJzh\u0003_\u007f\u001eOl\u0016rQ\u0014R-\u0012vML\u0010mRLiKth%HJKdT\u0013ZM\u0014F~\"tX,\u0011U9\r\u000e\u001cP}\u0006A|#+hVO\u000e\u0018Z|\u0017K\u000fqAn\f[\u000e\u0015\u001ab\n_1";
      m[69] = "\u000f![K'X\u0011p\r\u0001\u001e\\\u0010&U\u0000\u001e\r\u00129G\u001dp\u000b\u001a'[z";
      m[70] = "c.8\u0017\nqe'(I5g{,-/\u000f5,tUFPn,9n@\f~rI";
      m[71] = "\u0016\u0014U\u00059VR\u0011\u001f\tmg}k\u00173\r\u0006D@\f_\u0006Z\u0016Q/=\u0018Xvv\b\u0006'\u0002\u0017\u0012/\u0005.\u0016\u0017v/X<.t^12a\u0018vf\"\u000b7\u001aKmQ\b`)Ba\b-&+Uv\u0000?\u0000?Tp?S\u0016#JoP\u0000&\u0015A\u0013,\u0005\u00017iAV3\u0007'De(\u0012e'_O#\"\\\u001eBW\u0002\\6]BQ\u000bbe\u0015Q\u0014^\u001e:\u0007K\u0011o";
      m[72] = "DVI\u00154C\u0003MET\u0005\u001b\u0014\u0018)VX\u0006q^HWI\u0003BR('\\\u001d[_?\u0013w\u001a@z\u0015*f\u0007bx\u0019\f|\u0002Ur6Zk\u001bGJ\b\u000b58BP\u00023UE^SCQ>!QO\u0012\u001bk0\u0004n\u0012\u0001~O\u007fH\u0001R:\u001b\u0000\f!\u001b^5~^74?\u001aZL\u0015'G\u0001\t\r\u001aj:@\\U\u0016\u000e<\u0006\\Zy";
      m[73] = "\u0019Oe\u0019f\u0019N\u0007v\u0013\u001e\rIBj\u0018r?\u001f\u00006B\"h\u001a[hOnS\u001c\u0007x\u0011\u001e";
      m[74] = "5\u0001\u0006\u001ex60\u001aT\u0018G\"}U9!\u0016,\u0003D\u0003=!&1\u001a\f\u0001&:\u001f(<\u0004\u000b=\r\u0017Y\f:}\u001d2<\u001d\u000b!)\u0010\u001d\u001e\u000e\f><\u001cZ&;,+]\u001c~8:+T>\"\u0002\u001a('Y\u001c;n\u0004\u0004>-*\u0016\"\u00148\u0017\u001e\u000b\u001c#\n$\u0015*<\u00028;\u001c?\u0007\u001e^x\u0001\u001b\u0018 a\"%?\u0004XZ9;#\u0012e\u0007*5/H\u0003\u001c;z,y\u0003\u0002|7=\u0004\u0019\u0000~{QC\u0003\u0013< ?E\u000b\r G";
      m[75] = "\u000f\u0010 4{\u0010WGg s{L@b6k{\u000f_g`&\u0007PM}e\u0017AP_b<yGXA~[";
      m[76] = "l\u0003FL\rD`\u001cBQ0\u001fq@\u000bRi\u000b\u001c\t\\m\u000eC&\u0003tLT4f1]t|F9\u001cC\u0003\\\u001d\u0002V^t_\u0004d\u0001dQA\u0014\u0001\u001dFPb\u0014\u001e+\u0005h}\u0019<\u0016eP\f\u00004-P^\\D\u0001\u001e\u0003`Q\u0006#+A]m$#\u0006\\\r\u007f\"m\u0001boJ+\u0002\u000efJk\u001b\u0013\\Y2M\bd\bV[WFll\u0003@NAl\u0010\\RTD]V\\@K\u001d3PT^Wz";
      m[77] = "]\u001a{RAEX\u0005%W}^Y\u00018C\u001cSE$)[}Y\u0001\u0002 Z\u001dM@[|*\u0017KZ\f{NLG\\\bD";
      m[78] = "&\u0000,\u001cNM1\b*\u0017s\u001b!\u0010C\u0006\r\u0010'S']\u0001\u0016#l";
      m[79] = "w*xMaUy,+B\u000b^5xFhZPKi|tmZy7sHjFW\u0005CMGAE:&Ev\u0001U\u001fCTG]a=bWBpv\u0011c\u0013jGd\u0006\"U2Dr\u0006+wn~R\u0005X\u0010PG&){waV^\u000fkq[bC1\\Chib\u0011}qw`w*a\u00174}S5_(d\u0003}j~L4Cte\u001a\u00175_x;~\u0011s_wT Ny@~:&Fg\\\u0019";
      m[80] = "E\u001b\u0011h\n4K\u001dBg`?\u0007I9t\u0011\u0013h\u0014+R\"#u\")j$\u0000q.JL1\u0005K[:O'(Z*\b\\\u0019aL#\u0019b\u000b*T\u0001\u001ej:+wZ8g:>P\u0005\u000el\\\bi\bCf\u0019#o\u001b#m!3@Z\u000b_[\u001fk\"!_\r\u0014p\u0007\u0002gY&L,\u000bc $\u001a<=\rY(U^Bq\u0006:O[s7\u0006(P\u0002\u001d1\u000e6Le";
      m[81] = "o4.?)`qexu\u0010nh33glhn^30\u007fk) *?h}\u0014";
      m[82] = "q\\\u0011\u000fG96\u000e]I%1fI\\Q|%\u000b\u0000\u000bn\u001bm1\n#OA\u001aq8\nwih.\u0015\u0014\u0000I3\u0015_\twJ*s\b3RT:\u0016\u0014\u0011Sw:\t\"Rkh7+\u001f2S\u0019.#$\u0007]Ij\u0016\u0017TcD(4\"\u0016^x\n4\u000f\u000b\u000ej\fz\b5l_\u0005\u0015\u00071I~5\u0004U\u000e1\u001c&4^\\MC4.[m\bW*qT\u0011WE0teWWW/-\u000bQ_I3J";
      m[83] = "ZaH4nf\u00026\u000f f\r\u0006p]2BvX\u0001,:LD\u0011\u0017\u000e&`=&=\u000e\u0007Rw(#/'fi\u0004m<\u0019[w&;Oj=L\u0006\u0001\u00169E68\u0004,&f228\f;pB\u001baA\u001f8r* \n!BF,`*#}C\u001b2\u001b>`C!\u00182\u0017^o-m\r\u00032n\u0011\r+k\u0002t\u000e$\u001ceh7\u000e\"\u0015[;\u007f\u001dg@'dm\u0007bq1|i\bc\u0015jpo\f\\";
      m[84] = "\\=\u0001I\n@\u000bu\u0012CrT\f0\u000eH\u001ef\\}_\u001fr\u000e_(\u000f@\u0016\b\u0019(\u0000/\u0012A^&\u0012IK\u000fZwn";
      m[85] = "CbY?[f\u0012?C(`{\u0012{I>\fIA>\u0010c`fAx\u00160\u0011r\u0000|\u0017YY%\u0002lU!\u001a.\u001a7@Y";
      m[86] = "f=oP\u00195z6hO}5g{_[\u0019'g\u0007m\r\u0018>zgyLAb\n";
      m[87] = "+2p5*-}6i3\u0011rh`ZjLo\r&;k]j>*[\u001bHt''L/cs<\u0002f\u0016rn\u001e\u0000j0hk)\nEf\u007fr;2{7!Q>(q\u000fA,\"+0m*H-7a'\u007fYx\u0016a=j&\u00030rn.r|tR'J\\\u0002&D\b+s&4f\u001bShuuiV.) -e2(o \"\n";
      m[88] = "m^t?\u0003yu\u0018 0i\u007fc\u001c\u007f(\u0005M>X#~iad\u0007.v\u0006\u007f5QdO";
      m[89] = "\u0006\u0018#:H8G\u000f+`$1\u0016\u000f;;H\u0003BC`c\u001aT\u0006\u000f!fC7\tH$&$";
      m[90] = "D7xzyHF>f\"\u001eY^9j:@^^#nF RXns}&\u000eH0\u0003";
      m[91] = "\u007f2\u0010?f\u0014<9\bdsl#d\u00114}\u0000\u00114Pk+l>7\u0012ks\u001d*v\u0016j\u001a";
      m[92] = "\u0003+[:\u00043TcH0|'S&T;\u0010\u0015\u0005d\baAB\u0000?Vl\fy\u0006cF2|";
      m[93] = "C\u000bA\u0000#\u0000G\u000b@@GTG\b@\u001a+f\u0017H\u001bMG\bX\n\u001bL;WJ\u0010\u001e}'A\u0015\u001e\\\u001b~\u000f\u0011O ";
      m[94] = "yJ\u0007\u000f\u0003\u0015m\u000b\u0003\u000ej\u000ff\u0011\u0000gQX0t\u0014\u000f\u000f\u0000q\u0014\u0000NV\\\u0001";
      m[95] = "\u001a{d7\u00153J;m8q2YoE3M-+?IPN\u0005N\byg\t1/\u00188Q.\u0014+\u000e:W6\u000b8zZL\u0014)\u0018>LQ\u0016\u001d\t\u0011O`\u0001\u0016%y=YJ\u0011?(kg\u001b\u000bJ\u001fbGK\rK:F87\u0019/>|W+\r\b-LH\fm\u0013sEy\u0010j\u000b2D5\u0001\t'=G\tK1\u00078ggM9\u0019$\u0000";
      m[96] = "[`\f[q`Nn\u001dU\r?Fu\u0011Ba\r\u00129M\u00183ZPc\u0016\u001445N2@^\r";
      m[97] = "\t\u0014sa>s@\u0013q)=\tU\u0004`g7HKg\b6ds\u0000O\u0012\u001a\u0003rBd)\u001e\u0018R\\Q\u0003f\u000ep_Ww\u0012%1}J\u0017*,B]l \u0017/k\fH\f4&g]\u0016\u0002e,nhn\u00147\u0000fVs \u001e\"TMi!`3FVe\u0002f\u0002nQJ#\u001b\u001fW~P\u0013\b\u001ejie0\u0019^cNL'g:8BJ#Xg{N\u0013}$8iT\u0016Lb8{KO\"d0eW(";
      m[98] = "3at&jy*nc0Wg $]/'{I5e&<8-ni 8\u0007";
      m[99] = "I.0B\u000ez\r+zNZK\u0016nox\u0016\u00146h6}!\u0017)VcB&%,DwK\u0012\u0017<IVD79)|M\u007f3\b(,E@Z'\u0013X`\\5)\u0010*m\u001e*\u0014/-M\u001a!\u0016\u0013q2N-% Nf\u00193v\u000b_t[\u0019rL[aa&/?owz\u0019'\u001aTQk&1\nnnWk'OpnU\u000b3\u000e)2%Q-\u0002nmKW%\u001cr\n";
      m[100] = ">\tl)\u0019\u00062\u0016h4$]#JL\u0017uS][v\u000bBYo\u0005y7EEA7I2hBS\b,:Y\u0002C-I+h^w\u000fh(ms`#ilEDr4(*\u001dGd4!\bA}D7Ro\u007fD0\u001bq\bNUH=a\u000etaU\u0003V<Gjt#w\u000eXca\u0018kh\u001b~E\u0007UWUD}\u000bh4FEp^\u0010nVF4Wl1D\\1f*1VCh\b,9H_\u000f";
      m[101] = "z]Y-\u0013\\~]Xmw\b~^X7\u001b:-\u001d\u0005kMm*PFkF\u0011uB\\nw";
      m[102] = ">\fJ\u0004Q5<JC\u000e4/!\nC\u000fX\u001duK\u0018U\nJr\u0013AXDqtOQ\u00064t)\u0014\u0013\u0018\u000fru\u0004Mh\n/.FSS\fs>\u0018#";
      m[103] = "5AGYy.e\u0018\u0006Y4Ph\u001e\u001a\u000f\u000f1p\u0002 \u0007\t7q\u0013\u0018\rE)a\u0001\u0011^/ja\u0007\u0018`|i4\u0017\u0015\u0007%56\u0005\u0010`";
      m[104] = "c\u001cQt(B4\u0013N9VK5\u0004A#:ybH\u0010{V\u0012=\bG\u007f.C`\u0012PDlH*\u0003F*j@4\u001f!";
      m[105] = "\u0016E>\u0014AzG@{\u000e#t\u001a\u0004/\u0004Gu{E \u001cX\u007f\u0015C(\u0002D\u0018";
      m[106] = "#Ubw>Oz\u001bf&BL.Y=z.~|\u0014e,B\u0019!Wl-8G=Wg\u001d";
      m[107] = ".a\u001d6\fy gN9frl3-#\rhpp5\t\b^~sF5;p*g/j-['B6>:.}cNk8Z\u0006@\u000e9\tpqz\u001d#&p\u000e% 4]{\"^=\u001d\tY\u0003g\u0018\u0017$e!.6\u0003\u0019F-e=j\u001aQ\u001bF'\n\u0002k)%O\t'Gy[\u0004i\u0007|\u000baGS_e>$N/\u0000w$!\u007fi\u0000e;x\u0011o\b{'\u001f";
      m[108] = "P$\u0005gh0E?@Yqw\u0019\u0001>\b\u007f\t\b;\"?u;V4\u001e8i\u0015d\u0004\u001b\u0015n\u0007[a\u0013$.\u0017~\u0004\u0002\u0015r#\\%\u0001\u0010_4p$E8h&ge\u0003`k0gl!<Q\u0010d\u001fF\u0002hdH<!3y\u001cn,'\tM\u0001P\u001b\u0015:F p:'%O5K&AfR\u0011T\u0018~$fbQ1\u0017>(j5g\u0018+o<[a\u00105s[";
      m[109] = "~'CLp89u\u000f\n\u00120i2V2in\u0018C^<['\u000eaB\u0010\"\u0010$ac\"h\u001e:@C\u0016v2tS}+h\u0010\" \u000eMS0\u0018y]5)\u000e\u001dCB\u0016-\u0004!c_\u0000]-x.{Hm\u001c9eE2Y\u001ayEG\r\\-+tZ\u0010\\\u0017\u0001]s.p\u001btbgBq'\u0014D\u000fr+';%\u000e\u000et5! ?K`+~/C\u0014r1{\u001e\u0006\u0000lntbY\u0012vkE$Y\u0000i2+\"Q\u001euU";
      m[110] = "\u0005\u0007r\u0002Hr\u000b\u0001!\r\"yGUL'sw9Dv;D}\u000b\u001ay\u0007Ca%(I\u0002nf7\u0017,\n_&'2I\u001bnz\u0013\u0010h\u0018kW\u0004<i\\C`\u0016+(\u001a\u001bc\u0000+!8GY (R_y`T\u0004q8Hq,\"a>rE1\u001cV\fAN\u0010<w>^G\u0005\u0007kX\u001dZ!\u0018UgBlT\u0013l\u0001\u001b\"PB\u0010\u000b\u001dy\u000f\tp\u001f\\ Sy)\u0015\\'Z\u0005v\u0007F\"k";
      m[111] = "\u001cG}n8M\u001c\u0006.n\u0005R\u0010\u001e*thi\u0013{,vnIFE3{z\u0010}\u00113nn\u0017\u0019J?hj(";
      m[112] = "\u001a9TFh>\u0014?\u0007I\u00025Xkoye\u0002/\u0019XD:\u0010\u001f%wdh5J\u001bKzA07\u000edhI;\u0004+\u000eyz\u0016.\bxr}3-wyS{nO\u0016\b\u0013x=4\u0002se[\u0010\u0006\u0015\u000bYD\u0001\b\u0001d\u001b[;2x_\u0012K\b>'voz\u000b\u0019\u001e\u000e\\r5N|ZZM\u0000),}#;\"\n|\u0007_d0\u0010y6\u001fg \u0012|NN::\u0005G";
      m[113] = "5>\u0010?6qd;U%Tr#X\u000f*;w5hh/*w3;\ft&q7\u0004";
      m[114] = "G>\\PmX\u00028@\u0012\t\\\u0015mNvGeU-h\u0017ffp!h\u001d9{|\u0018|pKp^$ATmHV\b\u0011eva\u00011\u007fsnz^\u001b\u001d]0CC\u007fkFSFz*ZQo\u0003]\u001e_R0[k\u0010\u0019M0Hs9jgK\u0002Y:nWIrd9lpVz\tzy\u0017bD\u0003\fh,5\\I'\u001aTd\u0001S0!Fw]R~E\u001d{[VA";
      m[115] = "D&O$\u000e\nQ=\n\u001a\u0017M\r\u0003tK\u00193\u001c9h|\u0013\u0001B6T{\u000f/p\u0006QV\b=OcYgH-j\u0006HV\u0014\u0019H'KS9\u000ed&\u000f{\u000e\u001csgI#\r\nsnk\u007f7*p\u001d\fA\u000e^\\>kp\u001f&z.mJ+;D\u0019_y \u001ad8mf)\u000f_$\u000b%4+@\u001a4g\u0000XE3]}NP!fFdIP]9T~La\u001b9Fa\u0015\u000f\u001d1X}r";
      m[116] = "'[y u\u001apTfm\u000b\u0013qCiwg!&\u000e0!\u000bJyOo+s\u001b$Ux\u00104Hx^ft2\u000exQ\t :\u0011}YxjdIv?";
      m[117] = "Lz/s\u0010G\u000b(c5rO[o#p+jK\u0007h-\u0014G\u0006r* +E+91\u00125[\u001b\u0001\u0015\u000e\ri<\u001b\u0011\f\u001dw\u0006s\u000b\f4j;;1t#nO\u0019l\u0014\u0003p\u0016?\u001e\u001f\u001b\u0010&:\u0016\u0016Ch+xc)JK\u0012?o3\bOMy\u001f)5@+2b+;v*z16\u001f\u0016;\f(MBH\u0005rc7\u001cT\u0005ySt\u0000TLr/+\u0012NICj?\f\u0011F?5-\u0016\u0014w";
      m[118] = "\u001a\u001d\u0003!g\"\u0007\b\u000b!\u0017(TJ.xNp\u001f\u001e\u00192K\u00127\u001d\u001b#E-\u0015\u0000_}h\u000b\u0017\u00179{stB\u0006\"|ht(#\u001exZ<5]\u0019\bft$\u0003]%q7=Y \u0006T&![.xw/*\\\\\"W\t<\u0006\u0005\u0003J\u0012C\u0014?\u001aW*H\u0007^~+\u001cI\u0001^xP\u000b\u0014\u0003*Bw=G\f\u001d$.sC]a{e3CW\u001d$w)Ff\u0002||=\u0012\u0005\u001a:(2x";
      m[119] = "\fFe%eQ\tY; YY\u0012GZ1fD\u000bK:%'\u001dW;6b<E\u001f[\"#e\u0019oWe8=Q\u000fC$aa!";
      m[120] = "\u0002f\u001b\u001aK:\u000ey\u001f\u0007va\u001f%\u000b\u00199I|V[\r?y}9* \b4\u007f17\u0007\u0019>yI\u0015\\4[\no\u001b5MJ\u0003x!\u001c\fAnK\u0015UKCbX8\u001eF\u007fw@\u00185\u0016GO4\f\n-5O`*\u001b*orK\u0005=/[tI-\u00062juJ\u0005\u001c\nAZH\"?\u0010;\u00020\u0000d\u0007j\nb\u001f\u0015\u000ft\u000fwg]\u0004z\b8\u001b\u0002\u0016`\r\t\u0016\u0018\u0004iKj\u0005\u0019\t<3";
      m[121] = "a32f\u0011-7xa{r21}3g\t%\\:,cIy e>yLHeq &C4:c:#r";
      m[122] = "P\u0011!f\u0004,G\u0019'm9nW\u0001N|GqQB*'KwU}tpKn]\u0013rxUr:";
      m[123] = "0,\u007f\u000e]>gdl\u0004%*`!p\u000fI\u00186d-T\u0015Od\"q\u0015A~`\"pU%";
      m[124] = "\u001dzN@..\u0007%\u0011_\u001f9\u000f{TJX)ffD_ry\f%DY{G\u001dzN@..\u0007%\u0011_\u001f";
      m[125] = "O92\u000fxE\u0012jv\u0017`'\u0016q6\u0016d'O9v\u001fq@\u0016et\rt'O9v\u001fq@\u0016et\rt'O9v\u001fq@\u0016et\rt'";
      m[126] = "!ztGJ\u001fw1'Z)\u0000q4uFR\u0017V;dQRz%8f\u0007\u0018\u0006z*|\u0002)Cn4#\rU\u001c|.&<";
      m[127] = "VJ\fx\u0004(\u0007Q\nsk3\\K\n$\u0002?eE\n4\u0006YQR\n\"T=\n^\f&k";
      m[128] = ")\u000f9h\"n'\tjgHek]2fvX\u0003\t\u001fd\u0006@\u001a\u001f?i.gv\f&d\u0006NyN\u001c1\u0015X.)\u0005i\":\u0002\u000b#H$\u007f\u00074\u0016ur[\u0019\u0018'B\u0007|'\u001d\u001f\\/k*\u001b!uud$A\u001c@\u0002n)\n\u0015q5K\u001c(=@tm|, Lp0!\f62\u000br5\r%\rqr9Jjq.`#O[7.r<\u001651&l q";
      m[129] = "#OE\u000e!n9\u0010\u001a\u0011\u0010c?LM7yc%G\"\u0010}\u007f5\u0014HS}y<*";
      m[130] = "\u0019\u001dc*;\u0015\u001d\u001dbj_A\u001d\u001eb03sM^9f_\u001d\u0002\u001c9f#B\u0010\u0006<W";
      m[131] = "i\u0004\u0012*\u0001n.V^lcf~\u0011\u000ep$r4Q\u0002D1@o`<sX>\u0010\u0004\u001fo\u0006|kG^d=LbX\u0003J^F,\u00070N!I\u0000q.S[G\u0003c%(\r9,\u0004^}:m?\u0002U~1e;\u0005#/,D5E\u0011XZQ\u000bE3m\bN\u001f\u0000 y\u0012a2Y\u0012e#x\u0017zP\u0014Zq,\u0006_h\u0005c6\u0003n-\u0011}i\f\u0012r\u0003gl=Wf\u001d8cA\bt\u0007=R";
      m[132] = "|\u0002\f\u001ad\u0007z[G\u0016pw ^\u001b\\e\u001a9s\u0001\nc\u000b$X\u001a*c\u000b$X\u001ap4\u0012'\u000f\fK2N7Q|";
      m[133] = "k'FkDEuv\u0010!}Kk\u0000D\"\u0001[\u0010'_>\u0016\u0015t|S8\u0012*";
      m[134] = "*RQ< \u0019p\u0016^-'g|\u0005\u0013\u000b7\u0003n\u0005o9a\u0002w\u0018\u000f- [+h";
      m[135] = "\u00160~<N9Gmd+u$G)n=\u0019\u0016\u0014m3ku9\u0014*13\u0004-U.0Z\u001f?N>1>D3H:\u000e";
      m[136] = "VQha\u0013b\u0015Zp:\u0006\u001a\n\u0007ij\bv8W(5_\u001aV\u0018k1^f\t\nq4o";
      m[137] = "LzP\u0005(a\u0012'IUN|Fb[\u0003\"N\u0016#\u0005]NsUzP[*(Y|Td";
      m[138] = "|oS\u0012$Jyp\r\u0017\u0018Wyn\u0016\u001bCWc\u0012\rV(^\"w\r\u0017{^\u001f";
      m[139] = "f\u000em\u0015\u0007`!\\!Sehq\u001bZb?o3O}t\u0004a#skv B:rmB\u000b`cX[\u0014Tn1Zct\u000etdG/[\u000fd&\f|[:o\u001ee|u\u0014Ifl+S)O3Yi\u00145O\u001b\u000fQ`44\u0019p~v$Jg{hy\u0019mdQuI8J:\\-m,a;T,+\\\u007f#\f W\u0003m9\t\u0011\u0012\u0017sf\u0006mM\u0005ic7+M\u0017v:Y-E\tj]";
      m[140] = "XYN.\u0014r^P^p+d@[[\u0016\u00116\u0017\u0000#\u007fNm\u0017N\u0018y\u0012}I>";
      m[141] = "\u001eT39B,_C;c.%\u000eC+8B\u0017Z\u000fp`\u0011@\u001eC1eI#\u0011\u00044%.?\u0004R$`S9\rBz_";
      m[142] = "Z@w>kB\r\bd4\u0013V\nMx?\u007fdY\b!e\u0013Y\u0019Usgw\u0002\u0015SwX";
      m[143] = "X27JE8\u000fz$@=,\b?8KQ\u001e^}d\u0011\u0002I[&:\u001cMr]z*B=s\u00031#KSu\u000b/?,";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Arrows";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Will swap between effect arrows in your inventory.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "projectiles";
   }

   static {
      String[] var25 = new String[]{
         "f\u00e6\u00d7\u008f\u00b1\u0000",
         "1\u00c87O\u0001\u00ad\u009d\u00d3%[6",
         "+\u0082\u00b4xW\u009d\u00b9\u00cf\u00de\u0094\u00c7\u00d3\u00a2\u00c4\u00cbd\u00dee\u001d\u00ee\f\u0012H\u00ff&d\u0092\u00b3\u0001=\u00d1\u001eN\u0089\u00ad\u00eb\u00fe^/0\u00b0L$ORT\u0086\u0002+R"
      };
      e = var25;
      String[] var26 = new String[3];
      f = var26;
      long[] var27 = new long[]{
         -471839815743532025L,
         -7751257851038668771L,
         -5753929910030491225L,
         5031899974336311636L,
         -7423831619281873297L,
         8090236544873703307L,
         6991484024130584395L,
         -2148771391131620764L,
         1357011055485214492L,
         -7786106125547323268L,
         3268789689503974924L,
         -1625015789932450078L,
         -3538765240898367423L,
         -7696706500050855891L,
         -3755756795441435041L,
         -388441510391253776L,
         -7992256757413300364L,
         5534752187370355545L,
         9045422257833331289L,
         2093543567804638240L,
         9035810551982504707L,
         2546725445684451251L,
         5823857165093168644L,
         7620780289781516469L,
         9100802092624039465L,
         371082926137928572L,
         -5545769108848044281L,
         -8010874315506277092L,
         8305742411181092983L,
         8744319978645681926L,
         8094505913254406959L,
         8428176378151221800L,
         -1886308429640584187L,
         -5623732848968201913L,
         -6663306117828406217L,
         4973005365380185176L,
         7598786589991675208L,
         8028439260753303647L,
         -2010680531770140135L,
         4925776072663174691L,
         1713962838725093125L,
         3869743581479224914L,
         7375428109962461324L,
         6102376797497088146L,
         -4646658213022111464L,
         5228455726431925153L,
         2982351468817609423L,
         -9007489209868590547L,
         -2713834526158495668L,
         3165465276587270741L,
         6424484055468685745L,
         -6550861034229414507L,
         7226105056388710997L,
         7460042029079822546L,
         6001497927201819044L,
         4469367622450362038L,
         4791693575468359211L,
         -4413640377631270346L,
         5230819954097540241L,
         5700593306052957650L,
         -5307126029788762292L,
         -5334166598462665872L,
         -3455659154389606415L,
         753628550735304098L,
         7679106026315713751L,
         815345374821692569L,
         4659788091820183454L,
         4784405175464076516L,
         -7128415126425103851L,
         4926359027227292458L,
         -5655689399053540449L,
         7576787697327189529L,
         3414649994660499641L,
         -754242420299801697L,
         -2625371074348398938L,
         7675909678542410234L,
         -8895347109464417334L,
         3818522489479441249L,
         -7117782647108677915L,
         -6177469678784887812L,
         -6018019948891880038L,
         -33052415610436801L,
         5845770266570031579L,
         -7609130660883243749L,
         3751921437157958515L
      };
      g = var27;
      Integer[] var28 = new Integer[85];
      h = var28;
      long[] var29 = new long[]{
         763501909238292545L,
         1779371853013200043L,
         -5687552998120240824L,
         5532540414777122053L,
         5534858677817064273L,
         3340661674565151713L,
         8097820431504784326L,
         3899842893274752442L,
         4354235387156541066L,
         4950500461502827668L,
         1708208794266273674L,
         5982160488220296990L
      };
      i = var29;
      Long[] var30 = new Long[12];
      j = var30;
      Object[] var31 = new Object[]{
         ")N{\u001eeT'G<\u0016bOjFqWEM\u0006Lm9t|1g\u001b?;k\bD\u0001<cy%Y>9z\f&cm2C~<b\u0005\u0015[v|dc\u0015K\u0003\u0013Z\r9<K\u0002\u007f\u0000\teas@7\u0006Y\t)i!?Yt7\u001b>\u0007Kb\t\u0019>8kZ\u001dF8']h+gl>nO*\u001d7KA",
         "\u000b\u001d\u000ec+g\u0000\u0012\u001f,W~\u000f\u0012\u0019`in",
         int.class,
         void.class,
         "h+Q\u001b.if\"\u0016\u0013)r+#[R.L6%\u001a?\rVC\u0003,\u0001\u0016_6 7\u0018#cP \u0019\u001d5D5\"\u00068v~n\u001f<\f\u000146-;\u001951R\u0018\u001e\f%ca6*\u0012\u00174c~55\t@\u007fx=\u001f2P`\u001c9<=4@\u0003.#v6H+,\u0005tGT8\r\u001e\u00131m~\r\u0003\u001f",
         "sF\t\u001di9sF\u001eAe6i\r\u001e_e#n|K\u00002",
         "ohm\u0012~LohzNrCu#zPrVrR(\n&\u0012",
         "6l\u0004\u0002^(=c\u0015M9*(h\u0015\u0006\u0002",
         "*_o\u001c\u000e\u0004*_x@\u0002\u000b0\u0014x^\u0002\u001e7e,\u0006U",
         float.class,
         "\u000ebs\u0016d*\u000ebdJh%\u0014)dTh0\u0013X6\n?{",
         ">\r\u000b \u0005w>\r\u001c|\tx$F\u001cb\tm#7N<^'",
         "e~neW\ne~y9[\u0005\u007f5y'[\u0010xD+|\u0003Q",
         "S>oa_8]7(iX#\u00106e({bD\u001d\t[\u0006\u0005i\u00146jr\u001bPnxey\u0010qo\u0003UN\u0002}l/hydFn1kR0\u00076\u0005D{\u0013V8\u0003}fev52}L1[\u000eud\u0001\u001d|,\u0016j^\r\r:\u000e>b\u0014\u000b8 Os:s.\u0005OxnT5\t`@\u001eo\u0013\u0017gs",
         "l\u007f",
         "A\u0006xQ\u0011]A\u0006o\r\u001dR[Mo\u0013\u001dG\\<=IJ\u0005",
         "Jv'v\u000bTT~=9FNNt$eWDNc\u007fvQNM~29dUOz8tgNO{4vK",
         boolean.class,
         "IU\u0015\u001douG\\R\u0015hn\n]\u001fT6MjjO*5{aZ\u0002\u00075#\u0016\u0002S\u001bJ`N@o>Pu\u0017us7NjVWH>us]}w\u0013oW~@P\u0005\\t\u001cX\u000b\u00032r`\\\t!gOPd}DGqkS_\u0000@(~cc5^Jmh\u00026OQk\b\r\u0017wbI_\\9b",
         ";e`\u007fMj0jq0,d;auj",
         "%XlD4\u0015+Q+L3\u000efPf\r\u001c*{\f\u0000o5\u0018\u001a\u0005\flm\u0019&j;A3I=\u00046e\n\u0019\u0004Q {9\u0016}U\t\u001f'4&Q&Qi.\u000bR [hL\u0003R:M3\u0011\u0000p\f{3\u000fp\b3N\u0017O+vuyhJ9nuc\u001e\np|-h\u000f\t\u0010I/j8N\u007fQz\u007f\u0005",
         "qrl2\u001b,z}}}w/t\u007f\u007f2[",
         "W(\u0002%?dY!E-8\u007f\u0014 \bl\u0003ft\u007f^x&|r\u001bdq\u0013[r\u0017c-f]\t:\u007f{&:l\t\\xeRI,N\r;\\c\u000e~$;>h9vy\u001cFr%@\u0011\u0017~v8d\u001d\u000exx*\u0019\n8OR\u0004D-\u001cjS!e\u001b\u0018[S%j'\u0013CQ\bv1\u001eoW7\u0018\u007f?",
         "_Vr49xQ_5<>c\u001c^x}aZdAo<\u001aMUk(\u0014\u0006}S\u000b\b\u001b\u0000!Q[\u001e\u0000\"oq\u0004\u001d`\u0015mwW\n*={Gf\t\u001c6q\u0000\u0007\u0019i>f^\u0002?*< C\u0007\b\u0015eU@~k1\"@{\u00028 \u0017c~v\f+)Pe\u007f.\u000b=s\u0004W1\u001c?\u007fv\u000b$n9",
         "\\}w'MtRt0/Jo\u001fu}nAARm\u001e$powUj\u0010|}kH7#WHt_.{H.|!\u00178jZ\u0006h8\u0013V)Hk\u0015xB)\u0005(\u000f:GIAM2\u0010b*{,1\u0012H(W//\fEx`L#=\u0013*R*\u001b\u0010T+\u0001.58gHw/)\u0010V/\u0003o\u0001\fG",
         "$y7O\u0011\u0002$y \u0013\u001d\r>2 \r\u001d\u00189CrVER",
         "Ah0_+5_`*\u0010V%_",
         "vU6<)Jh],saJrW44hQ2d28cV\u007fU48",
         "n^< fc`W{(ax-V6i__jME\u00006B7\u0002u\u000f>nJS\\7D<A\u007f_\u0018zzJ^s=<YFlk$xngOc<GxkXX\u000b[|OXa\u001dJuY\\E:CUG]]\bmMI\r^\u000f`VWkD|z\\4xq=~iHA'\u0007@E:A!\u001eJ",
         "\u001a\u0006KAQB\u001a\u0006\\\u001d]M\u0000M\\\u0003]X\u0007<\u000eW\b\u0019",
         "sOZ+jfmG@d\tri",
         "b's=gml.45`v!/ytTZG\u0011\b#|7C\u000e/fTn^\u00103g[FU\u0003+cxjU;\u001c#>EEv\u0019)Iai5\u001a)jRz\u000ee\n_XU\fe\u0016=T7\u000b\rc=@u4d;MZH\u0016\f3<X}\f\u00059mrv\u0018\u001a4juB2<!drA\u00041=W",
         "Jv\u001etK\u0004Jv\t(G\u000bP=\t6G\u001eWLXb\u0012[\u0000p\u0006;U\u001e{!Rn\u0011",
         "B\u0011Cwo\u0019B\u0011T+c\u0016XZT5c\u0003_+\u0005j1H",
         "6\u0005%h676\u000524:8,N2*:-+?cunn",
         "\u0003'%aIV\u0003'2=EY\u0019l2#EL\u001e\u001d`}\u001d\u000e",
         "O\u007fUOj\u0012O\u007fB\u0013f\u001dU4B\rf\bRE\u0017Y?K",
         ">\u001fVb\u007fR5\u0010G-\u0002G'\nEn",
         long.class,
         ",$\u0010VvX2,\n\u0019\u0011Y#7\u0007C7_",
         "kL3M[|uD)\u00029`rY",
         "\u000ev$<\u000ba\u0005y5sib\np",
         "\u0018\u0011FD{\u0006\u0016\u0018\u0001L|\u001d[\u0019L\rU/<8/N+\u0000/\u0019%|{!!\u00049\u001f#\u00070C\u0005\u0019g.\u001a=\u000eqF\u001f\u0018\u0013]\u0019J\u0013;\u0013\u0019S\"\u0004/\u0016\u0007O \u0011M\u0000\tM{,\u0012<\u000f]Z^\u001cM\t\u001aQ\u0005-M;\u007fH^@M\u0003xy\u000e-\u0011=\\ZX\r\u0019X^WZ\u001d$\u0000pp",
         "X\u0006_YnPX\u0006H\u0005b_BMH\u001bbJE<\u001cC1",
         "#mEzk\u0005#mR&g\n9&R8g\u001f>W\u0005d3\\",
         "&KG1H\u000b-DV~ \u000b#KE",
         "!5-i:+/<ja=0b=' \nr\u0015i@Cer.\u00042Few*=Ia>)\u0004\u0003sh\u0019\u000e\u00071llj\u001c 7b0\u0019\t|!IK1(<\"hR\u0001\u000f!\nsp<\u0015\u0005\u0004wL1%:\u001aRV)'='FW:\u0014/\u0004KV\u0005t&d@Qfw9\u00130~+\u0006ydF~\u0012",
         "ECBwUyECU+Yv_\bU5YcXy\u0002i\f(",
         "0o#A^:0o4\u001dR5*$4\u0003R -Ua\\\u000b",
         "<s\"GbG<s5\u001bnH&85\u0005n]!Ig[6\u0019",
         "*:",
         "?\bV_C\u0019?\bA\u0003O\u0016%CA\u001dO\u0003\"2\u0011D\u001dB",
         "\u0015\f\u007fPr8\u001e\u0003n\u001f\u0018;\n\u000feT",
         double.class,
         "}\\+\nO\bvS:E,\u0005cU",
         "a\u0005T'%A\u007f\rNhFU{@g(\u007fFr",
         "\u0019&TMDy\u0017/\u0013ECbZ.^\u0004hU\u0003\u0006\u001fLf ;.?\u0013AQ\u001b'+Fc.B\u0004\u001eKTG\u0006t\rT\u0018x\u00160\u0012vdS:%\u001cgoY6t\u000fJoY,\u0007\u001dJLE\u0007\".glA14\u0013\u0018`_%!\u0011ag!F$\u0012v\u001bO\u0000\u00130LJp@\u0016Mmas z?ml",
         "24\u0000bU624\u0017>Y9(\u007f\u0017 Y,/\u000eE~\u0001l",
         "\u0002pLEx-\fy\u000bM\u007f6AxF\fI\u0001\u0002Z)qA\u0007\u0004Q\u0016z!\t\u0018!Tma3\u0006l/\u0018At\u0001G\u0005`\\\u0006[`\u000f\u0011)8\u0000W:]v\u0003-m+\u0019#/6C0@@7Zs\nbR\u0003\u000e_\u000f\u001e^s\u0018[\u0001\u0019a\u0006#F\f\u001f%v]-Qopz?CVoi\u0017-S\ta_",
         "=Z}RlD3S:Zk_~Rw\u001bOs\u001dx\u0001{Qf1v7h1\\&k&e_Xdn6h=z\u0004X\u0019HN^2O$\u000e]]3L$f7h8\r\u0015ysj6G\u0014~vM\u0011He\tGi\tv'M6\u0013$u\nVdb\u001bj\u0006{Gd\u0014f\u0012QPA\u001a[$j3h\u0014\raOK",
         "\u001a[\u000fW\u000fC\u0014RH_\bXYS\u0005\u001e\u001f[\u0003[Hr0i4{{\n%['\r\u0016_.C&\\\u0011N\u0016cOK[\u000e\u0001{2S\u0018V-].RviP\u001a\u0000FJt\u0002\u0019-S\u0014~<~\u0000}\u0011s,h\u001fKt^\u000e\u001a\u0000JMbRM;DX_7J\u001b}CV0k\"tkH\u001ci\u0005Q[m\u0000",
         "W!puOc\u0001j#h,g\fmBgH{\u0007\u0011%|R=[mznH8j",
         "\u0003\\s\u0004Gx\u001d_y\u00139b\u0006\\c\u0011_u'G|\u0011|h\u001fBx\u00079p\u0016^tBS3\u0016X}|",
         "2\n\u0011wB6lW\b'$+8\u0012\u001aqH\u0019hSE-$$+\n\u0011)@\u007f'\f\u0015\u0016",
         "BOa\t\\=[@v\u001fa%U\u0001rm\r|]\u0015~\r\u0019=\u0004I\u000e",
         "CoDS_\b\u0014'WY'\u001c\u0013bKRK.@&\u0016\u0005'F@zJZC@\u0006zE5",
         "?\u001a{8\u001bc!K-r\"e(\u001c\u001ce\u001di \u0000|q\\0|pvwFg{\u0014-{@cD",
         "w4Qt\u0016\u0014u=O,q\no!`)\r\u0010U:d,\u0016\u0002u]\u0013:\u000fP8!L(\u0015U\tcO*A\u001b2e\u0013:\u001fk",
         "^O\u0013Nz\u0006PI@A\u0010\r\u001c\u001d\u000bZw\u0014|i4YR0Jl7u*Uik\u000eBN\u0019i]\u000ejO\u0007Z]-inT\\{\u0010bZ8KQJzh\u0003_\u007f\u001eOl\u0016rQ\u0014R-\u0012vML\u0010mRLiKth%HJKdT\u0013ZM\u0014F~\"tX,\u0011U9\r\u000e\u001cP}\u0006A|#+hVO\u000e\u0018Z|\u0017K\u000fqAn\f[\u000e\u0015\u001ab\n_1",
         "\u000f![K'X\u0011p\r\u0001\u001e\\\u0010&U\u0000\u001e\r\u00129G\u001dp\u000b\u001a'[z",
         "c.8\u0017\nqe'(I5g{,-/\u000f5,tUFPn,9n@\f~rI",
         "\u0016\u0014U\u00059VR\u0011\u001f\tmg}k\u00173\r\u0006D@\f_\u0006Z\u0016Q/=\u0018Xvv\b\u0006'\u0002\u0017\u0012/\u0005.\u0016\u0017v/X<.t^12a\u0018vf\"\u000b7\u001aKmQ\b`)Ba\b-&+Uv\u0000?\u0000?Tp?S\u0016#JoP\u0000&\u0015A\u0013,\u0005\u00017iAV3\u0007'De(\u0012e'_O#\"\\\u001eBW\u0002\\6]BQ\u000bbe\u0015Q\u0014^\u001e:\u0007K\u0011o",
         "DVI\u00154C\u0003MET\u0005\u001b\u0014\u0018)VX\u0006q^HWI\u0003BR('\\\u001d[_?\u0013w\u001a@z\u0015*f\u0007bx\u0019\f|\u0002Ur6Zk\u001bGJ\b\u000b58BP\u00023UE^SCQ>!QO\u0012\u001bk0\u0004n\u0012\u0001~O\u007fH\u0001R:\u001b\u0000\f!\u001b^5~^74?\u001aZL\u0015'G\u0001\t\r\u001aj:@\\U\u0016\u000e<\u0006\\Zy",
         "\u0019Oe\u0019f\u0019N\u0007v\u0013\u001e\rIBj\u0018r?\u001f\u00006B\"h\u001a[hOnS\u001c\u0007x\u0011\u001e",
         "5\u0001\u0006\u001ex60\u001aT\u0018G\"}U9!\u0016,\u0003D\u0003=!&1\u001a\f\u0001&:\u001f(<\u0004\u000b=\r\u0017Y\f:}\u001d2<\u001d\u000b!)\u0010\u001d\u001e\u000e\f><\u001cZ&;,+]\u001c~8:+T>\"\u0002\u001a('Y\u001c;n\u0004\u0004>-*\u0016\"\u00148\u0017\u001e\u000b\u001c#\n$\u0015*<\u00028;\u001c?\u0007\u001e^x\u0001\u001b\u0018 a\"%?\u0004XZ9;#\u0012e\u0007*5/H\u0003\u001c;z,y\u0003\u0002|7=\u0004\u0019\u0000~{QC\u0003\u0013< ?E\u000b\r G",
         "\u000f\u0010 4{\u0010WGg s{L@b6k{\u000f_g`&\u0007PM}e\u0017AP_b<yGXA~[",
         "l\u0003FL\rD`\u001cBQ0\u001fq@\u000bRi\u000b\u001c\t\\m\u000eC&\u0003tLT4f1]t|F9\u001cC\u0003\\\u001d\u0002V^t_\u0004d\u0001dQA\u0014\u0001\u001dFPb\u0014\u001e+\u0005h}\u0019<\u0016eP\f\u00004-P^\\D\u0001\u001e\u0003`Q\u0006#+A]m$#\u0006\\\r\u007f\"m\u0001boJ+\u0002\u000efJk\u001b\u0013\\Y2M\bd\bV[WFll\u0003@NAl\u0010\\RTD]V\\@K\u001d3PT^Wz",
         "]\u001a{RAEX\u0005%W}^Y\u00018C\u001cSE$)[}Y\u0001\u0002 Z\u001dM@[|*\u0017KZ\f{NLG\\\bD",
         "&\u0000,\u001cNM1\b*\u0017s\u001b!\u0010C\u0006\r\u0010'S']\u0001\u0016#l",
         "w*xMaUy,+B\u000b^5xFhZPKi|tmZy7sHjFW\u0005CMGAE:&Ev\u0001U\u001fCTG]a=bWBpv\u0011c\u0013jGd\u0006\"U2Dr\u0006+wn~R\u0005X\u0010PG&){waV^\u000fkq[bC1\\Chib\u0011}qw`w*a\u00174}S5_(d\u0003}j~L4Cte\u001a\u00175_x;~\u0011s_wT Ny@~:&Fg\\\u0019",
         "E\u001b\u0011h\n4K\u001dBg`?\u0007I9t\u0011\u0013h\u0014+R\"#u\")j$\u0000q.JL1\u0005K[:O'(Z*\b\\\u0019aL#\u0019b\u000b*T\u0001\u001ej:+wZ8g:>P\u0005\u000el\\\bi\bCf\u0019#o\u001b#m!3@Z\u000b_[\u001fk\"!_\r\u0014p\u0007\u0002gY&L,\u000bc $\u001a<=\rY(U^Bq\u0006:O[s7\u0006(P\u0002\u001d1\u000e6Le",
         "o4.?)`qexu\u0010nh33glhn^30\u007fk) *?h}\u0014",
         "q\\\u0011\u000fG96\u000e]I%1fI\\Q|%\u000b\u0000\u000bn\u001bm1\n#OA\u001aq8\nwih.\u0015\u0014\u0000I3\u0015_\twJ*s\b3RT:\u0016\u0014\u0011Sw:\t\"Rkh7+\u001f2S\u0019.#$\u0007]Ij\u0016\u0017TcD(4\"\u0016^x\n4\u000f\u000b\u000ej\fz\b5l_\u0005\u0015\u00071I~5\u0004U\u000e1\u001c&4^\\MC4.[m\bW*qT\u0011WE0teWWW/-\u000bQ_I3J",
         "ZaH4nf\u00026\u000f f\r\u0006p]2BvX\u0001,:LD\u0011\u0017\u000e&`=&=\u000e\u0007Rw(#/'fi\u0004m<\u0019[w&;Oj=L\u0006\u0001\u00169E68\u0004,&f228\f;pB\u001baA\u001f8r* \n!BF,`*#}C\u001b2\u001b>`C!\u00182\u0017^o-m\r\u00032n\u0011\r+k\u0002t\u000e$\u001ceh7\u000e\"\u0015[;\u007f\u001dg@'dm\u0007bq1|i\bc\u0015jpo\f\\",
         "\\=\u0001I\n@\u000bu\u0012CrT\f0\u000eH\u001ef\\}_\u001fr\u000e_(\u000f@\u0016\b\u0019(\u0000/\u0012A^&\u0012IK\u000fZwn",
         "CbY?[f\u0012?C(`{\u0012{I>\fIA>\u0010c`fAx\u00160\u0011r\u0000|\u0017YY%\u0002lU!\u001a.\u001a7@Y",
         "f=oP\u00195z6hO}5g{_[\u0019'g\u0007m\r\u0018>zgyLAb\n",
         "+2p5*-}6i3\u0011rh`ZjLo\r&;k]j>*[\u001bHt''L/cs<\u0002f\u0016rn\u001e\u0000j0hk)\nEf\u007fr;2{7!Q>(q\u000fA,\"+0m*H-7a'\u007fYx\u0016a=j&\u00030rn.r|tR'J\\\u0002&D\b+s&4f\u001bShuuiV.) -e2(o \"\n",
         "m^t?\u0003yu\u0018 0i\u007fc\u001c\u007f(\u0005M>X#~iad\u0007.v\u0006\u007f5QdO",
         "\u0006\u0018#:H8G\u000f+`$1\u0016\u000f;;H\u0003BC`c\u001aT\u0006\u000f!fC7\tH$&$",
         "D7xzyHF>f\"\u001eY^9j:@^^#nF RXns}&\u000eH0\u0003",
         "\u007f2\u0010?f\u0014<9\bdsl#d\u00114}\u0000\u00114Pk+l>7\u0012ks\u001d*v\u0016j\u001a",
         "\u0003+[:\u00043TcH0|'S&T;\u0010\u0015\u0005d\baAB\u0000?Vl\fy\u0006cF2|",
         "C\u000bA\u0000#\u0000G\u000b@@GTG\b@\u001a+f\u0017H\u001bMG\bX\n\u001bL;WJ\u0010\u001e}'A\u0015\u001e\\\u001b~\u000f\u0011O ",
         "yJ\u0007\u000f\u0003\u0015m\u000b\u0003\u000ej\u000ff\u0011\u0000gQX0t\u0014\u000f\u000f\u0000q\u0014\u0000NV\\\u0001",
         "\u001a{d7\u00153J;m8q2YoE3M-+?IPN\u0005N\byg\t1/\u00188Q.\u0014+\u000e:W6\u000b8zZL\u0014)\u0018>LQ\u0016\u001d\t\u0011O`\u0001\u0016%y=YJ\u0011?(kg\u001b\u000bJ\u001fbGK\rK:F87\u0019/>|W+\r\b-LH\fm\u0013sEy\u0010j\u000b2D5\u0001\t'=G\tK1\u00078ggM9\u0019$\u0000",
         "[`\f[q`Nn\u001dU\r?Fu\u0011Ba\r\u00129M\u00183ZPc\u0016\u001445N2@^\r",
         "\t\u0014sa>s@\u0013q)=\tU\u0004`g7HKg\b6ds\u0000O\u0012\u001a\u0003rBd)\u001e\u0018R\\Q\u0003f\u000ep_Ww\u0012%1}J\u0017*,B]l \u0017/k\fH\f4&g]\u0016\u0002e,nhn\u00147\u0000fVs \u001e\"TMi!`3FVe\u0002f\u0002nQJ#\u001b\u001fW~P\u0013\b\u001ejie0\u0019^cNL'g:8BJ#Xg{N\u0013}$8iT\u0016Lb8{KO\"d0eW(",
         "3at&jy*nc0Wg $]/'{I5e&<8-ni 8\u0007",
         "I.0B\u000ez\r+zNZK\u0016nox\u0016\u00146h6}!\u0017)VcB&%,DwK\u0012\u0017<IVD79)|M\u007f3\b(,E@Z'\u0013X`\\5)\u0010*m\u001e*\u0014/-M\u001a!\u0016\u0013q2N-% Nf\u00193v\u000b_t[\u0019rL[aa&/?owz\u0019'\u001aTQk&1\nnnWk'OpnU\u000b3\u000e)2%Q-\u0002nmKW%\u001cr\n",
         ">\tl)\u0019\u00062\u0016h4$]#JL\u0017uS][v\u000bBYo\u0005y7EEA7I2hBS\b,:Y\u0002C-I+h^w\u000fh(ms`#ilEDr4(*\u001dGd4!\bA}D7Ro\u007fD0\u001bq\bNUH=a\u000etaU\u0003V<Gjt#w\u000eXca\u0018kh\u001b~E\u0007UWUD}\u000bh4FEp^\u0010nVF4Wl1D\\1f*1VCh\b,9H_\u000f",
         "z]Y-\u0013\\~]Xmw\b~^X7\u001b:-\u001d\u0005kMm*PFkF\u0011uB\\nw",
         ">\fJ\u0004Q5<JC\u000e4/!\nC\u000fX\u001duK\u0018U\nJr\u0013AXDqtOQ\u00064t)\u0014\u0013\u0018\u000fru\u0004Mh\n/.FSS\fs>\u0018#",
         "5AGYy.e\u0018\u0006Y4Ph\u001e\u001a\u000f\u000f1p\u0002 \u0007\t7q\u0013\u0018\rE)a\u0001\u0011^/ja\u0007\u0018`|i4\u0017\u0015\u0007%56\u0005\u0010`",
         "c\u001cQt(B4\u0013N9VK5\u0004A#:ybH\u0010{V\u0012=\bG\u007f.C`\u0012PDlH*\u0003F*j@4\u001f!",
         "\u0016E>\u0014AzG@{\u000e#t\u001a\u0004/\u0004Gu{E \u001cX\u007f\u0015C(\u0002D\u0018",
         "#Ubw>Oz\u001bf&BL.Y=z.~|\u0014e,B\u0019!Wl-8G=Wg\u001d",
         ".a\u001d6\fy gN9frl3-#\rhpp5\t\b^~sF5;p*g/j-['B6>:.}cNk8Z\u0006@\u000e9\tpqz\u001d#&p\u000e% 4]{\"^=\u001d\tY\u0003g\u0018\u0017$e!.6\u0003\u0019F-e=j\u001aQ\u001bF'\n\u0002k)%O\t'Gy[\u0004i\u0007|\u000baGS_e>$N/\u0000w$!\u007fi\u0000e;x\u0011o\b{'\u001f",
         "P$\u0005gh0E?@Yqw\u0019\u0001>\b\u007f\t\b;\"?u;V4\u001e8i\u0015d\u0004\u001b\u0015n\u0007[a\u0013$.\u0017~\u0004\u0002\u0015r#\\%\u0001\u0010_4p$E8h&ge\u0003`k0gl!<Q\u0010d\u001fF\u0002hdH<!3y\u001cn,'\tM\u0001P\u001b\u0015:F p:'%O5K&AfR\u0011T\u0018~$fbQ1\u0017>(j5g\u0018+o<[a\u00105s[",
         "~'CLp89u\u000f\n\u00120i2V2in\u0018C^<['\u000eaB\u0010\"\u0010$ac\"h\u001e:@C\u0016v2tS}+h\u0010\" \u000eMS0\u0018y]5)\u000e\u001dCB\u0016-\u0004!c_\u0000]-x.{Hm\u001c9eE2Y\u001ayEG\r\\-+tZ\u0010\\\u0017\u0001]s.p\u001btbgBq'\u0014D\u000fr+';%\u000e\u000et5! ?K`+~/C\u0014r1{\u001e\u0006\u0000lntbY\u0012vkE$Y\u0000i2+\"Q\u001euU",
         "\u0005\u0007r\u0002Hr\u000b\u0001!\r\"yGUL'sw9Dv;D}\u000b\u001ay\u0007Ca%(I\u0002nf7\u0017,\n_&'2I\u001bnz\u0013\u0010h\u0018kW\u0004<i\\C`\u0016+(\u001a\u001bc\u0000+!8GY (R_y`T\u0004q8Hq,\"a>rE1\u001cV\fAN\u0010<w>^G\u0005\u0007kX\u001dZ!\u0018UgBlT\u0013l\u0001\u001b\"PB\u0010\u000b\u001dy\u000f\tp\u001f\\ Sy)\u0015\\'Z\u0005v\u0007F\"k",
         "\u001cG}n8M\u001c\u0006.n\u0005R\u0010\u001e*thi\u0013{,vnIFE3{z\u0010}\u00113nn\u0017\u0019J?hj(",
         "\u001a9TFh>\u0014?\u0007I\u00025Xkoye\u0002/\u0019XD:\u0010\u001f%wdh5J\u001bKzA07\u000edhI;\u0004+\u000eyz\u0016.\bxr}3-wyS{nO\u0016\b\u0013x=4\u0002se[\u0010\u0006\u0015\u000bYD\u0001\b\u0001d\u001b[;2x_\u0012K\b>'voz\u000b\u0019\u001e\u000e\\r5N|ZZM\u0000),}#;\"\n|\u0007_d0\u0010y6\u001fg \u0012|NN::\u0005G",
         "5>\u0010?6qd;U%Tr#X\u000f*;w5hh/*w3;\ft&q7\u0004",
         "G>\\PmX\u00028@\u0012\t\\\u0015mNvGeU-h\u0017ffp!h\u001d9{|\u0018|pKp^$ATmHV\b\u0011eva\u00011\u007fsnz^\u001b\u001d]0CC\u007fkFSFz*ZQo\u0003]\u001e_R0[k\u0010\u0019M0Hs9jgK\u0002Y:nWIrd9lpVz\tzy\u0017bD\u0003\fh,5\\I'\u001aTd\u0001S0!Fw]R~E\u001d{[VA",
         "D&O$\u000e\nQ=\n\u001a\u0017M\r\u0003tK\u00193\u001c9h|\u0013\u0001B6T{\u000f/p\u0006QV\b=OcYgH-j\u0006HV\u0014\u0019H'KS9\u000ed&\u000f{\u000e\u001csgI#\r\nsnk\u007f7*p\u001d\fA\u000e^\\>kp\u001f&z.mJ+;D\u0019_y \u001ad8mf)\u000f_$\u000b%4+@\u001a4g\u0000XE3]}NP!fFdIP]9T~La\u001b9Fa\u0015\u000f\u001d1X}r",
         "'[y u\u001apTfm\u000b\u0013qCiwg!&\u000e0!\u000bJyOo+s\u001b$Ux\u00104Hx^ft2\u000exQ\t :\u0011}YxjdIv?",
         "Lz/s\u0010G\u000b(c5rO[o#p+jK\u0007h-\u0014G\u0006r* +E+91\u00125[\u001b\u0001\u0015\u000e\ri<\u001b\u0011\f\u001dw\u0006s\u000b\f4j;;1t#nO\u0019l\u0014\u0003p\u0016?\u001e\u001f\u001b\u0010&:\u0016\u0016Ch+xc)JK\u0012?o3\bOMy\u001f)5@+2b+;v*z16\u001f\u0016;\f(MBH\u0005rc7\u001cT\u0005ySt\u0000TLr/+\u0012NICj?\f\u0011F?5-\u0016\u0014w",
         "\u001a\u001d\u0003!g\"\u0007\b\u000b!\u0017(TJ.xNp\u001f\u001e\u00192K\u00127\u001d\u001b#E-\u0015\u0000_}h\u000b\u0017\u00179{stB\u0006\"|ht(#\u001exZ<5]\u0019\bft$\u0003]%q7=Y \u0006T&![.xw/*\\\\\"W\t<\u0006\u0005\u0003J\u0012C\u0014?\u001aW*H\u0007^~+\u001cI\u0001^xP\u000b\u0014\u0003*Bw=G\f\u001d$.sC]a{e3CW\u001d$w)Ff\u0002||=\u0012\u0005\u001a:(2x",
         "\fFe%eQ\tY; YY\u0012GZ1fD\u000bK:%'\u001dW;6b<E\u001f[\"#e\u0019oWe8=Q\u000fC$aa!",
         "\u0002f\u001b\u001aK:\u000ey\u001f\u0007va\u001f%\u000b\u00199I|V[\r?y}9* \b4\u007f17\u0007\u0019>yI\u0015\\4[\no\u001b5MJ\u0003x!\u001c\fAnK\u0015UKCbX8\u001eF\u007fw@\u00185\u0016GO4\f\n-5O`*\u001b*orK\u0005=/[tI-\u00062juJ\u0005\u001c\nAZH\"?\u0010;\u00020\u0000d\u0007j\nb\u001f\u0015\u000ft\u000fwg]\u0004z\b8\u001b\u0002\u0016`\r\t\u0016\u0018\u0004iKj\u0005\u0019\t<3",
         "a32f\u0011-7xa{r21}3g\t%\\:,cIy e>yLHeq &C4:c:#r",
         "P\u0011!f\u0004,G\u0019'm9nW\u0001N|GqQB*'KwU}tpKn]\u0013rxUr:",
         "0,\u007f\u000e]>gdl\u0004%*`!p\u000fI\u00186d-T\u0015Od\"q\u0015A~`\"pU%",
         "\u001dzN@..\u0007%\u0011_\u001f9\u000f{TJX)ffD_ry\f%DY{G\u001dzN@..\u0007%\u0011_\u001f",
         "O92\u000fxE\u0012jv\u0017`'\u0016q6\u0016d'O9v\u001fq@\u0016et\rt'O9v\u001fq@\u0016et\rt'O9v\u001fq@\u0016et\rt'",
         "!ztGJ\u001fw1'Z)\u0000q4uFR\u0017V;dQRz%8f\u0007\u0018\u0006z*|\u0002)Cn4#\rU\u001c|.&<",
         "VJ\fx\u0004(\u0007Q\nsk3\\K\n$\u0002?eE\n4\u0006YQR\n\"T=\n^\f&k",
         ")\u000f9h\"n'\tjgHek]2fvX\u0003\t\u001fd\u0006@\u001a\u001f?i.gv\f&d\u0006NyN\u001c1\u0015X.)\u0005i\":\u0002\u000b#H$\u007f\u00074\u0016ur[\u0019\u0018'B\u0007|'\u001d\u001f\\/k*\u001b!uud$A\u001c@\u0002n)\n\u0015q5K\u001c(=@tm|, Lp0!\f62\u000br5\r%\rqr9Jjq.`#O[7.r<\u001651&l q",
         "#OE\u000e!n9\u0010\u001a\u0011\u0010c?LM7yc%G\"\u0010}\u007f5\u0014HS}y<*",
         "\u0019\u001dc*;\u0015\u001d\u001dbj_A\u001d\u001eb03sM^9f_\u001d\u0002\u001c9f#B\u0010\u0006<W",
         "i\u0004\u0012*\u0001n.V^lcf~\u0011\u000ep$r4Q\u0002D1@o`<sX>\u0010\u0004\u001fo\u0006|kG^d=LbX\u0003J^F,\u00070N!I\u0000q.S[G\u0003c%(\r9,\u0004^}:m?\u0002U~1e;\u0005#/,D5E\u0011XZQ\u000bE3m\bN\u001f\u0000 y\u0012a2Y\u0012e#x\u0017zP\u0014Zq,\u0006_h\u0005c6\u0003n-\u0011}i\f\u0012r\u0003gl=Wf\u001d8cA\bt\u0007=R",
         "|\u0002\f\u001ad\u0007z[G\u0016pw ^\u001b\\e\u001a9s\u0001\nc\u000b$X\u001a*c\u000b$X\u001ap4\u0012'\u000f\fK2N7Q|",
         "k'FkDEuv\u0010!}Kk\u0000D\"\u0001[\u0010'_>\u0016\u0015t|S8\u0012*",
         "*RQ< \u0019p\u0016^-'g|\u0005\u0013\u000b7\u0003n\u0005o9a\u0002w\u0018\u000f- [+h",
         "\u00160~<N9Gmd+u$G)n=\u0019\u0016\u0014m3ku9\u0014*13\u0004-U.0Z\u001f?N>1>D3H:\u000e",
         "VQha\u0013b\u0015Zp:\u0006\u001a\n\u0007ij\bv8W(5_\u001aV\u0018k1^f\t\nq4o",
         "LzP\u0005(a\u0012'IUN|Fb[\u0003\"N\u0016#\u0005]NsUzP[*(Y|Td",
         "|oS\u0012$Jyp\r\u0017\u0018Wyn\u0016\u001bCWc\u0012\rV(^\"w\r\u0017{^\u001f",
         "f\u000em\u0015\u0007`!\\!Sehq\u001bZb?o3O}t\u0004a#skv B:rmB\u000b`cX[\u0014Tn1Zct\u000etdG/[\u000fd&\f|[:o\u001ee|u\u0014Ifl+S)O3Yi\u00145O\u001b\u000fQ`44\u0019p~v$Jg{hy\u0019mdQuI8J:\\-m,a;T,+\\\u007f#\f W\u0003m9\t\u0011\u0012\u0017sf\u0006mM\u0005ic7+M\u0017v:Y-E\tj]",
         "XYN.\u0014r^P^p+d@[[\u0016\u00116\u0017\u0000#\u007fNm\u0017N\u0018y\u0012}I>",
         "\u001eT39B,_C;c.%\u000eC+8B\u0017Z\u000fp`\u0011@\u001eC1eI#\u0011\u00044%.?\u0004R$`S9\rBz_",
         "Z@w>kB\r\bd4\u0013V\nMx?\u007fdY\b!e\u0013Y\u0019Usgw\u0002\u0015SwX",
         "X27JE8\u000fz$@=,\b?8KQ\u001e^}d\u0011\u0002I[&:\u001cMr]z*B=s\u00031#KSu\u000b/?,"
      };
      m = var31;
      String[] var32 = new String[144];
      var32[2] = "java/lang/Integer";
      var32[3] = "java/lang/Void";
      var32[9] = "java/lang/Float";
      var32[17] = "java/lang/Boolean";
      var32[38] = "java/lang/Long";
      var32[53] = "java/lang/Double";
      n = var32;
   }

   public static class VisibilityRule01 implements Predicate {
      private ArrowsModule m$$DLwMLiEuPqhMmjJbssgZJ5W8TNEi4whO1xGBBZcxwBoF58vE6uic7jdWe6kBnTER3YCy70wva3vNWSw5YQhtCVKQsFXt1mbKV;

      public VisibilityRule01(ArrowsModule var1) {
         this.m$$DLwMLiEuPqhMmjJbssgZJ5W8TNEi4whO1xGBBZcxwBoF58vE6uic7jdWe6kBnTER3YCy70wva3vNWSw5YQhtCVKQsFXt1mbKV = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$DLwMLiEuPqhMmjJbssgZJ5W8TNEi4whO1xGBBZcxwBoF58vE6uic7jdWe6kBnTER3YCy70wva3vNWSw5YQhtCVKQsFXt1mbKV.m$$eiZ6tBOzthLwMXKxAtPczF7MW3wkL55KCXtH8JqLXzbiXh7gKetWQo9C5NuKtS5lD37Xtov1n5EIbkbjDK39Z2abv9XWIcvad;
         Boolean var3 = (Boolean)var2.getValue();
         return !var3;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
