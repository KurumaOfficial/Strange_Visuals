package me.mioclient;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.DataResult.Success;
import java.awt.Color;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import me.mioclient.mixin.MioContract1970;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.entity.BeehiveBlockEntity.BeeData;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.tooltip.BundleTooltipComponent;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BeesComponent;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.TypedEntityData;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.map.MapState;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import org.joml.Matrix3x2fStack;

public class TooltipsModule extends Module {
   private MioType0042 m$$tgtnKhj6GpdrkeQ4lEaglGNqpYNE0QTpdwlpzz8MYH8E3iaqG5rouenMOc8l1rBlDnikbjBPGVxmxVshryHle7EphqnLNpbLo;
   public MioType0042 m$$D4rLJtDbT5dSKW8nQOCUkQDa9dAyBBTLqMo1KIBkfgTWAGg7F1Q0GpMd3EDMdvEWkMAlaTOGW2ypSl0gKfqB0TxKBS71BZSG1;
   private MioType0042 m$$umrmLXpqvg8YAnzDmSO8AJ78LYR3CKDj3ZFh4MZEAXMAnU3lz8TQZVeWphCtdPm9zMcpPmKOQczqVesSgAcwwndqQzW43wWRR;
   private MioType0042 m$$0iHBJTgCKv1E7Gg4pugY4wZRJ8aB5rBoBAthbG8nwD039m7eYMGo9LDi3A5hPEFXInR9k8JLA5PFu5nX3nc1px76tRr90hw84;
   public MioType0042 m$$Qmsw4nJatK6Ck8bXRD4xKdrXD2oYn5fGalkAW9Ik8JKJELaNBx16pAKmrj6BYEdDH8CfoL5XlyHnZqeOoYYdsobaUjSOb2FEH;
   private MioType0042 m$$m9klgq3A2CS7Ykwo1yycTeW89SgAHcWLUy33NQs9iHH5aD397WcQNjxIl607GyKxcwewUn30dVBx3GoKehcqCnb6zmH2gcWex;
   public MioType0042 m$$3jnYuQNjTLfLiG9nrfmG48NRrnY9NfoRJUO5KztruLu1oaULfuDEZ5qo8kMJrBY4LO57VGzEYGJvE6kxMz3qb5EotX1P9yiO2;
   private MioType0042 m$$doKZq2G0THiht1AilXXETzC54J6q1cnCge4SYXnTNQUsabRPH6A91LyGcizDd6KHIJJLDSaCageqLqLB7tqiKBKdfLAqT5C6Y;
   public final List m$$SGSeozg2M5X0cWhzEZ6zhw62FfLbPdfTKefdr5E2wSzFNnLZR58VMr0z7VJ9upc8QxXu7wy5TzPQpJujKr3mqplzvvPwd27fu;
   private Color m$$d4emO9KEQPhORL7Ix1nBWjAnUYk0zQmQqWShZ332O4PQdxqh7AH8aGaypcToa1sUDOLXeNK4rRDIIVAmL0ILjaqRIpxFoDFLJ;
   private boolean m$$P6tjFmtNppxScR4zaj9kpguImjn0tvu1tI39PDNBB7FTYtFfy3D7QaPGBOyxms2MexZY8IvxkkqI8tUO01RNDIpehG56w2bkb;
   private static int protectionSeed = -584374323;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public TooltipsModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.YELLOW))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.YELLOW))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1()),
         MioEnum1311.RENDER
      );
      TooltipsModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      ArrayList var2 = new ArrayList();
      this.m$$SGSeozg2M5X0cWhzEZ6zhw62FfLbPdfTKefdr5E2wSzFNnLZR58VMr0z7VJ9upc8QxXu7wy5TzPQpJujKr3mqplzvvPwd27fu = Collections.synchronizedList(var2);
      int var5 = 11325847;
      boolean var4 = false;
      TooltipsModule var3 = this;
      var3.setDrawn(var4, var5);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1042 var1) {
      Object var3 = null;
      TooltipsModule var2 = this;
      var2.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((Color)var3);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      Screen var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
      if (!(var2 instanceof HandledScreen) || ((MioContract1970)var2).mio$getFocusedSlot() == null) {
         Object var4 = null;
         TooltipsModule var3 = this;
         var3.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((Color)var4);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1544 var1) {
      MioType1544 var2 = var1;
      if (var2.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX() instanceof HandledScreen) {
         this.m$$P6tjFmtNppxScR4zaj9kpguImjn0tvu1tI39PDNBB7FTYtFfy3D7QaPGBOyxms2MexZY8IvxkkqI8tUO01RNDIpehG56w2bkb = true;
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1769 var1) {
      this.m$$P6tjFmtNppxScR4zaj9kpguImjn0tvu1tI39PDNBB7FTYtFfy3D7QaPGBOyxms2MexZY8IvxkkqI8tUO01RNDIpehG56w2bkb = true;
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      if (this.m$$P6tjFmtNppxScR4zaj9kpguImjn0tvu1tI39PDNBB7FTYtFfy3D7QaPGBOyxms2MexZY8IvxkkqI8tUO01RNDIpehG56w2bkb
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null) {
         List var5 = this.m$$SGSeozg2M5X0cWhzEZ6zhw62FfLbPdfTKefdr5E2wSzFNnLZR58VMr0z7VJ9upc8QxXu7wy5TzPQpJujKr3mqplzvvPwd27fu;
         var5.clear();
         DefaultedList var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler.slots;
         Iterator var2 = ((AbstractList)var6).iterator();

         while (true) {
            Iterator var7 = var2;
            if (!var7.hasNext()) {
               this.m$$P6tjFmtNppxScR4zaj9kpguImjn0tvu1tI39PDNBB7FTYtFfy3D7QaPGBOyxms2MexZY8IvxkkqI8tUO01RNDIpehG56w2bkb = false;
               return;
            }

            Iterator var8 = var2;
            Slot var3 = (Slot)var8.next();
            Slot var9 = var3;
            ItemStack var10000 = var9.getStack();
            int var11 = 85641552;
            ItemStack var10 = var10000;
            MioType1673 var4 = MioType1673.m$$1TKlmMIEI4yOIKGB0OSwpo9TbQS8LmXToVpsRrS3zO1xzSuIVntGw1q27XQ1S4DEfzCeKS0XVVcd33gNT2evnldK9e3N0U2SW(var10, var11);
            if (var4 != null) {
               MioType1673 var13 = var4;
               List var12 = this.m$$SGSeozg2M5X0cWhzEZ6zhw62FfLbPdfTKefdr5E2wSzFNnLZR58VMr0z7VJ9upc8QxXu7wy5TzPQpJujKr3mqplzvvPwd27fu;
               var12.add(var13);
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0729 var1) {
      MioType0729 var14 = var1;
      if (var14.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX() instanceof HandledScreen) {
         MioType0729 var15 = var1;
         Slot var2 = ((MioContract1970)var15.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX())
            .mio$getFocusedSlot();
         if (var2 != null) {
            ItemStack var3;
            DefaultedList var4;
            label116: {
               Slot var16 = var2;
               var3 = var16.getStack();
               ItemStack var18 = ItemStack.EMPTY;
               byte var17 = 27;
               var4 = DefaultedList.ofSize(var17, var18);
               ItemStack var19 = var3;
               if (var19.getItem() instanceof BlockItem var5) {
                  BlockItem var20 = var5;
                  if (var20.getBlock() instanceof ShulkerBoxBlock var6) {
                     ShulkerBoxBlock var21 = var6;
                     if (var21.getColor() != null) {
                        ShulkerBoxBlock var22 = var6;
                        DyeColor var23 = var22.getColor();
                        Color var170 = new Color(var23.getMapColor().color, false);
                        float[] var8 = new float[3];
                        float[] var25 = var8;
                        Color var24 = var170;
                        var24.getColorComponents(var25);
                        float var10003 = var8[0];
                        float var10004 = var8[1];
                        float var10005 = var8[2];
                        int var26 = 1061158912;
                        Color var28 = new Color(var10003, var10004, var10005, 0.75F);
                        TooltipsModule var27 = this;
                        var27.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var28);
                        break label116;
                     }
                  }
               }

               Object var30 = null;
               TooltipsModule var29 = this;
               var29.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((Color)var30);
            }

            Slot var31 = var2;
            MioType0964 var167 = MioType0964.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var31);
            if (var167 != null) {
               MioType0042 var32 = this.m$$Qmsw4nJatK6Ck8bXRD4xKdrXD2oYn5fGalkAW9Ik8JKJELaNBx16pAKmrj6BYEdDH8CfoL5XlyHnZqeOoYYdsobaUjSOb2FEH;
               Boolean var33 = (Boolean)var32.getValue();
               if (var33) {
                  MioType0729 var34 = var1;
                  List var10000 = var34.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB();
                  Predicate<TooltipComponent> lambdaLocal36 = var0 -> var0 instanceof BundleTooltipComponent;
                  List var35 = var10000;
                  var35.removeIf(lambdaLocal36);
                  MioType0729 var37 = var1;
                  var10000 = var37.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB();
                  MioType0964 var39 = var167;
                  List var38 = var10000;
                  var38.add(var39);
               }
            }

            ComponentType var41 = DataComponentTypes.CONTAINER;
            ItemStack var40 = var3;
            ContainerComponent var168 = (ContainerComponent)((ComponentHolder)var40).get(var41);
            if (var168 != null) {
               ContainerComponent var42 = var168;
               Stream var43 = var42.stream();
               List var171 = var43.toList();
               int var174 = 0;

               while (true) {
                  List var44 = var171;
                  if (var174 >= var44.size() || var174 >= 27) {
                     break;
                  }

                  int var46 = var174;
                  List var45 = var171;
                  ItemStack var9 = (ItemStack)var45.get(var46);
                  ItemStack var47 = var9;
                  if (var47.getCount() == 0) {
                     byte var49 = 69;
                     ItemStack var48 = var9;
                     var48.setCount(var49);
                  }

                  ItemStack var52 = var9;
                  int var51 = var174;
                  DefaultedList var50 = var4;
                  ((List)var50).set(var51, var52);
                  var174++;
               }
            }

            DefaultedList var55 = var4;
            ItemStack var54 = var3;
            TooltipsModule var53 = this;
            var53.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var54, (List)var55);
            DefaultedList var56 = var4;
            Stream var187 = ((Collection)var56).stream();
            Predicate<ItemStack> lambdaLocal58 = ItemStack::isEmpty;
            Stream var57 = var187;
            if (!var57.allMatch(lambdaLocal58)) {
               MioType0042 var59 = this.m$$0iHBJTgCKv1E7Gg4pugY4wZRJ8aB5rBoBAthbG8nwD039m7eYMGo9LDi3A5hPEFXInR9k8JLA5PFu5nX3nc1px76tRr90hw84;
               Boolean var60 = (Boolean)var59.getValue();
               if (var60) {
                  int var62 = 1324550072;
                  byte var61 = 2;
                  if (MioType1213.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var61, var62)) {
                     MioType0729 var63 = var1;
                     if (!(var63.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX() instanceof MioType1202)
                        )
                      {
                        MinecraftClient var188 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                        ClientPlayerEntity var64 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        PlayerInventory var10006 = ((PlayerEntity)var64).getInventory();
                        ItemStack[] var66 = new ItemStack[27];
                        DefaultedList var65 = var4;
                        ShulkerBoxScreenHandler var203 = new ShulkerBoxScreenHandler(1337, var10006, new SimpleInventory((ItemStack[])((List)var65).toArray(var66)));
                        ClientPlayerEntity var67 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        PlayerInventory var204 = ((PlayerEntity)var67).getInventory();
                        ItemStack var68 = var3;
                        Text var205 = var68.getName();
                        MioType0729 var69 = var1;
                        MioType1202 var71 = new MioType1202(
                           var203, var204, var205, var69.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX()
                        );
                        MinecraftClient var70 = var188;
                        var70.setScreen((Screen)var71);
                     }
                  }

                  MioType0042 var72 = this.m$$umrmLXpqvg8YAnzDmSO8AJ78LYR3CKDj3ZFh4MZEAXMAnU3lz8TQZVeWphCtdPm9zMcpPmKOQczqVesSgAcwwndqQzW43wWRR;
                  Boolean var73 = (Boolean)var72.getValue();
                  if (var73) {
                     MioType0729 var74 = var1;
                     List var189 = var74.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB();
                     MioType1031 var76 = new MioType1031(var4);
                     List var75 = var189;
                     var75.add(var76);
                  } else {
                     MioType0729 var77 = var1;
                     List var78 = var77.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB();
                     var78.clear();
                     MioType0729 var79 = var1;
                     List var190 = var79.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB();
                     ItemStack var80 = var3;
                     Text var81 = var80.getName();
                     OrderedText var82 = var81.asOrderedText();
                     TooltipComponent var10001 = TooltipComponent.of(var82);
                     MioType1031 var84 = new MioType1031(var4);
                     TooltipComponent var83 = var10001;
                     List var86 = List.of(var83, var84);
                     List var85 = var190;
                     var85.addAll(var86);
                  }
               }
            }

            ItemStack var87 = var3;
            if (var87.getItem() == Items.FILLED_MAP) {
               ComponentType var89 = DataComponentTypes.MAP_ID;
               ItemStack var88 = var3;
               MapIdComponent var172 = (MapIdComponent)((ComponentHolder)var88).get(var89);
               int var191;
               if (var172 == null) {
                  var191 = -1;
               } else {
                  MapIdComponent var90 = var172;
                  var191 = var90.id();
               }

               int var175 = var191;
               int var93 = var175;
               ItemStack var92 = var3;
               MioType1154 var91 = MioClient.m$$Zv7VVOu7Z9taIjKm8ehZa4ChxWDdSz140aCFUSxCGI0AwuXjcGHsJYCDVP6N3HiX4HzQ25nQWObwLDgtN6WpDWWkJyGDSJqgD;
               MapState var178 = var91.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var92, var93);
               if (var178 != null) {
                  MioType0042 var94 = this.m$$umrmLXpqvg8YAnzDmSO8AJ78LYR3CKDj3ZFh4MZEAXMAnU3lz8TQZVeWphCtdPm9zMcpPmKOQczqVesSgAcwwndqQzW43wWRR;
                  Boolean var95 = (Boolean)var94.getValue();
                  if (!var95) {
                     MioType0729 var96 = var1;
                     List var97 = var96.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB();
                     var97.clear();
                     MioType0729 var98 = var1;
                     List var192 = var98.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB();
                     ItemStack var99 = var3;
                     Text var100 = var99.getName();
                     OrderedText var101 = var100.asOrderedText();
                     TooltipComponent var200 = TooltipComponent.of(var101);
                     MioType0737 var103 = new MioType0737(var175, var178);
                     TooltipComponent var102 = var200;
                     List var105 = List.of(var102, var103);
                     List var104 = var192;
                     var104.addAll(var105);
                  } else {
                     MioType0729 var106 = var1;
                     List var193 = var106.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB();
                     MioType0737 var108 = new MioType0737(var175, var178);
                     List var107 = var193;
                     var107.add(var108);
                  }

                  MioType0042 var109 = this.m$$3jnYuQNjTLfLiG9nrfmG48NRrnY9NfoRJUO5KztruLu1oaULfuDEZ5qo8kMJrBY4LO57VGzEYGJvE6kxMz3qb5EotX1P9yiO2;
                  Boolean var110 = (Boolean)var109.getValue();
                  if (var110) {
                     String var111 = recoveredText$2();
                     MutableText var10 = Text.literal(var111);
                     UnaryOperator<Style> lambdaLocal113 = var0 -> {
                        Formatting var2x = Formatting.YELLOW;
                        Style var1x = var0;
                        return var1x.withFormatting(var2x);
                     };
                     MutableText var112 = var10;
                     var10 = var112.styled(lambdaLocal113);
                     MioType0729 var114 = var1;
                     List var194 = var114.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB();
                     MutableText var115 = var10;
                     OrderedText var116 = var115.asOrderedText();
                     TooltipComponent var118 = TooltipComponent.of(var116);
                     List var117 = var194;
                     var117.add(var118);
                  }
               }
            }

            ComponentType var120 = DataComponentTypes.BEES;
            ItemStack var119 = var3;
            BeesComponent var173 = (BeesComponent)((ComponentHolder)var119).get(var120);
            if (var173 != null) {
               MioType0042 var121 = this.m$$m9klgq3A2CS7Ykwo1yycTeW89SgAHcWLUy33NQs9iHH5aD397WcQNjxIl607GyKxcwewUn30dVBx3GoKehcqCnb6zmH2gcWex;
               Boolean var122 = (Boolean)var121.getValue();
               if (var122) {
                  BeesComponent var123 = var173;
                  List var176 = var123.bees();
                  List var124 = var176;
                  Iterator var179 = var124.iterator();

                  while (true) {
                     Iterator var125 = var179;
                     if (!var125.hasNext()) {
                        break;
                     }

                     Iterator var126 = var179;
                     BeeData var182 = (BeeData)var126.next();
                     BeeData var127 = var182;
                     TypedEntityData var128 = var127.entityData();
                     NbtCompound var11 = var128.copyNbtWithoutId();
                     String var130 = recoveredText$3();
                     NbtCompound var129 = var11;
                     if (var129.contains(var130)) {
                        String var201 = recoveredText$4();
                        Codec var133 = BlockPos.CODEC;
                        String var132 = var201;
                        NbtCompound var131 = var11;
                        Optional var195 = var131.get(var132, var133);
                        Object var135 = null;
                        Optional var134 = var195;
                        BlockPos var12 = (BlockPos)var134.orElse(var135);
                        if (var12 != null) {
                           MioType0729 var136 = var1;
                           List var196 = var136.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB();
                           BlockPos var137 = var12;
                           String var138 = new MioType1511()
                              .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 ((Vec3i)var137).toShortString()
                              )
                              .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5());
                           MutableText var139 = Text.literal(var138);
                           OrderedText var140 = var139.asOrderedText();
                           TooltipComponent var142 = TooltipComponent.of(var140);
                           List var141 = var196;
                           var141.add(var142);
                        }
                     }
                  }
               }
            }

            MioType0042 var143 = this.m$$doKZq2G0THiht1AilXXETzC54J6q1cnCge4SYXnTNQUsabRPH6A91LyGcizDd6KHIJJLDSaCageqLqLB7tqiKBKdfLAqT5C6Y;
            Boolean var144 = (Boolean)var143.getValue();
            if (var144) {
               MioType0951 var177 = new MioType0951();
               ClientPlayerEntity var145 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               DynamicRegistryManager var197 = ((Entity)var145).getRegistryManager();
               NbtOps var147 = NbtOps.INSTANCE;
               DynamicRegistryManager var146 = var197;
               RegistryOps var180 = ((WrapperLookup)var146).getOps((DynamicOps)var147);
               ItemStack var150 = var3;
               RegistryOps var149 = var180;
               Codec var148 = ItemStack.CODEC;
               if (var148.encodeStart((DynamicOps)var149, var150) instanceof Success var184) {
                  try {
                     Success var151 = var184;
                     NbtElement var198 = (NbtElement)var151.value();
                     MioType0951 var153 = var177;
                     NbtElement var152 = var198;
                     var152.write(var153);
                     int var155 = -325626849;
                     MioType0951 var154 = var177;
                     int var185 = var154.m$$I9ZwyaYpJ2XgJBoyldYJRJpzY3n9PwYHsbNjsLKaeZy5tq4v9CnXIImHlClIXzg37Pa1FqDs13AI7iEhBI5Y7y9AyuQDAAgrN(var155);
                     long var202 = var185;
                     int var159 = -1496739632;
                     long var157 = var202;
                     TooltipsModule var156 = this;
                     String var160 = var156.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var157, var159);
                     MutableText var161 = Text.literal(var160);
                     OrderedText var13 = var161.asOrderedText();
                     MioType0729 var162 = var1;
                     List var199 = var162.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB();
                     OrderedText var163 = var13;
                     TooltipComponent var165 = TooltipComponent.of(var163);
                     List var164 = var199;
                     var164.add(var165);
                  } catch (Throwable var166) {
                  }
               }
            }
         }
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      DrawContext var1, ItemStack var2, float var3, float var4
   ) {
      int var7 = 1059061760;
      float var5 = 0.625F;
      DrawContext var8 = var1;
      Matrix3x2fStack var6 = var8.getMatrices();
      Matrix3x2fStack var9 = var6;
      var9.pushMatrix();
      float var12 = var5;
      float var11 = var5;
      Matrix3x2fStack var10 = var6;
      var10.scale(var11, var12);
      int var13 = 1093664768;
      float var16 = 0.0F;
      float var15 = 11.0F;
      Matrix3x2fStack var14 = var6;
      var14.translate(var15, var16);
      int var10002 = (int)(var3 / var5);
      int var20 = (int)(var4 / var5);
      int var19 = var10002;
      ItemStack var18 = var2;
      DrawContext var17 = var1;
      var17.drawItem(var18, var19, var20);
      Matrix3x2fStack var21 = var6;
      var21.popMatrix();
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(ItemStack var1, List var2) {
      ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      DynamicRegistryManager var10000 = ((Entity)var14).getRegistryManager();
      NbtOps var16 = NbtOps.INSTANCE;
      DynamicRegistryManager var15 = var10000;
      RegistryOps var3 = ((WrapperLookup)var15).getOps((DynamicOps)var16);
      ComponentType var18 = DataComponentTypes.CUSTOM_DATA;
      ItemStack var17 = var1;
      net.minecraft.component.type.NbtComponent var4 = (net.minecraft.component.type.NbtComponent)((ComponentHolder)var17).get(var18);
      if (var4 != null) {
         net.minecraft.component.type.NbtComponent var19 = var4;
         NbtCompound var5 = var19.copyNbt();
         String var21 = recoveredText$6();
         NbtCompound var20 = var5;
         if (var20.contains(var21)) {
            String var23 = recoveredText$6();
            NbtCompound var22 = var5;
            NbtCompound var6 = var22.getCompoundOrEmpty(var23);
            String var25 = recoveredText$7();
            NbtCompound var24 = var6;
            if (var24.contains(var25)) {
               String var27 = recoveredText$7();
               NbtCompound var26 = var6;
               NbtList var7 = var26.getListOrEmpty(var27);
               int var8 = 0;

               while (true) {
                  NbtList var28 = var7;
                  if (var8 >= var28.size()) {
                     return;
                  }

                  int var30 = var8;
                  NbtList var29 = var7;
                  NbtCompound var9 = var29.getCompoundOrEmpty(var30);
                  String var10001 = recoveredText$8();
                  String var33 = recoveredText$9();
                  String var32 = var10001;
                  NbtCompound var31 = var9;
                  if (!var31.getString(var32, var33).equals(recoveredText$10())) {
                     NbtCompound var36 = var9;
                     RegistryOps var35 = var3;
                     Codec var34 = ItemStack.CODEC;
                     if (var34.parse((DynamicOps<NbtCompound>)var35, var36) instanceof Success var11) {
                        Success var37 = var11;
                        ItemStack var12 = (ItemStack)var37.value();
                        byte var13 = -1;
                        String var39 = recoveredText$11();
                        NbtCompound var38 = var9;
                        if (var38.contains(var39)) {
                           var10001 = recoveredText$11();
                           byte var42 = 0;
                           String var41 = var10001;
                           NbtCompound var40 = var9;
                           var13 = var40.getByte(var41, var42);
                        }

                        if (var12 != null && var13 == 0) {
                           byte var44 = 69;
                           ItemStack var43 = var12;
                           var43.setCount(var44);
                           ItemStack var47 = var12;
                           int var46 = var8;
                           List var45 = var2;
                           var45.set(var46, var47);
                        }
                     }
                  }

                  var8++;
               }
            }
         }
      }
   }

   private String m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(long var1, int var3) {
      long var4 = var1 / 1024L;
      long var6 = var4 / 1024L;
      if (var6 > 0L) {
         String var21 = recoveredText$12();
         Object[] var23 = new Object[1];
         long var8 = var6;
         var23[0] = var8;
         Object[] var11 = var23;
         String var10 = var21;
         return String.format(var10, var11);
      } else if (var4 > 0L) {
         String var20 = recoveredText$13();
         Object[] var22 = new Object[1];
         long var12 = var4;
         var22[0] = var12;
         Object[] var15 = var22;
         String var14 = var20;
         return String.format(var14, var15);
      } else {
         String var10000 = recoveredText$14();
         Object[] var10001 = new Object[1];
         long var16 = var1;
         var10001[0] = var16;
         Object[] var19 = var10001;
         String var18 = var10000;
         return String.format(var18, var19);
      }
   }

   public Color m$$3tTnUCSVkLJ3Nn8cSyJtvPd556pMHBSm0ophBpBUOfMggkboKZ3h4V5hSpOovg3VP8AKsVxnTi0mp27PehUolVnIRBwM7ta67(int var1) {
      MioType0042 var2 = this.m$$tgtnKhj6GpdrkeQ4lEaglGNqpYNE0QTpdwlpzz8MYH8E3iaqG5rouenMOc8l1rBlDnikbjBPGVxmxVshryHle7EphqnLNpbLo;
      Boolean var3 = (Boolean)var2.getValue();
      return !var3 ? null : this.m$$d4emO9KEQPhORL7Ix1nBWjAnUYk0zQmQqWShZ332O4PQdxqh7AH8aGaypcToa1sUDOLXeNK4rRDIIVAmL0ILjaqRIpxFoDFLJ;
   }

   public boolean m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(ItemStack var1, int var2) {
      TooltipsModule var3 = this;
      if (!var3.isToggled()) {
         return false;
      }

      int var4 = ((48860189 + var2 >>> 5 | 48860189 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
      if (!MioType1213.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var4)) {
         return false;
      }

      MioType0042 var5 = this.m$$0iHBJTgCKv1E7Gg4pugY4wZRJ8aB5rBoBAthbG8nwD039m7eYMGo9LDi3A5hPEFXInR9k8JLA5PFu5nX3nc1px76tRr90hw84;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         ItemStack var7 = var1;
         Item var10000 = var7.getItem();
         int var9 = -1082611122 - (584374322 | var2) ^ var2 >>> 1;
         Item var8 = var10000;
         if (MioType0373.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var8, var9)) {
            return true;
         }
      }

      MioType0042 var10 = this.m$$Qmsw4nJatK6Ck8bXRD4xKdrXD2oYn5fGalkAW9Ik8JKJELaNBx16pAKmrj6BYEdDH8CfoL5XlyHnZqeOoYYdsobaUjSOb2FEH;
      Boolean var11 = (Boolean)var10.getValue();
      if (var11) {
         TagKey var13 = ItemTags.BUNDLES;
         ItemStack var12 = var1;
         if (var12.isIn(var13)) {
            return true;
         }
      }

      return false;
   }

   public void m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(Color var1) {
      this.m$$d4emO9KEQPhORL7Ix1nBWjAnUYk0zQmQqWShZ332O4PQdxqh7AH8aGaypcToa1sUDOLXeNK4rRDIIVAmL0ILjaqRIpxFoDFLJ = var1;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "+\u0091\u00d4\u00dcl\u0013\u0007U",
         "\u0006\u00ac\u00c5\u0002\u0002",
         "E\u009e\u00adD\u000f",
         "tZ\u00a7\u00a0\u009d9&\rf\u0003",
         "\u00c1P\u00dd\u0083\u001e\u0016",
         "\r\u001e@U\u00efAd{\u00a5",
         "\u00c0M\u00fd \u001cb",
         "\u009f\u00d0\u0096\u0098;Y\u000f\u00b2+\u00d8X\u00b5<\u000f",
         "\u00d4\u0090\u00b7\u00f47:\u00a7\u00e4I\u001b\u0092\u0087O1gm6G\u008b\u00e9P\u00f5\u00aa\u00eetJg\u00e8\u00a5?\u0001\u000b\u008f\u00ec",
         "\u0006a%\u00a5\u000e",
         "$9\u00da\u00cb\u00f4",
         "\u00ca\u00fa\u0096\u00e8",
         "v\u0016\u000bT\u0086aF`\u0013\u0001",
         "B\u0098\u00e62\u001c\u00fd\u00ed\u00e5\u0084,\u000b\u0091^",
         "\u0006\u00e2",
         "\u00cf\u00ff\u00a7\u0013[",
         "\u0001\u00a0E\u0096A\u0098@\u008a\u00c2\u00dfeU\u009b\u0013",
         "\u00ca*\u00f4\u000e\u00a0xhO6`\u0010\"\u00c4/qye\u00baB\u00f5\u00dd\u00f31Ix[E\u00c9bim\u00ba\u0017\u00b9\u00f5\u00dd\u00b8\u00f3\u0097^vF\u000fB\u00a9\n\u00b7n\u00d9\u00aa?k\u00ab\u0005|\u0010\u000bv\u0088\u0086Z\n\u00a6\u00153\u00b2\u008f\u0081\u00bd\u00af\u00f2L\b\u0092K\u00f2\u00b4m\u007fG\u00a8\u0087\u007f\u00a9H\u00d2\u00a0\u00b0\u0017X\u00cf\u00ed8\u0019F\u0080u\u009a\u0015\u001b\u00bf\u00a2z\u0018\u00b3\b\u009f\u00ca\u00b8J\u00f0\u0083\u00be\"\u00f4\u00c7z\u00aa\u00a8\u009f\u00fc\u00ae\u009b\u00eb?\u0015\u00ee\u0012Y6\u00c2\u008e\u0013\u000b\u0089+\u0006\u00b6\u00b8\u00cb\u00aaV\u00c6\u009a\u00bb\u00da\u0094/\u00c2\u00c4\u00cf\"\u0017"
      };
      e = var0;
      String[] var1 = new String[18];
      f = var1;
      long[] var2 = new long[]{
         -1710157198614633651L,
         -3266882267578749996L,
         -6528817037491676628L,
         4917600734197788346L,
         6062209252415503444L,
         9137497531561293518L,
         1982242205300551651L,
         -1684266094667255799L,
         7114430518671743127L,
         -1340956898357164065L,
         -7393339240029600414L,
         1669707849405698746L,
         -1799161391727191887L,
         -3423672267171208497L,
         8432883152947872970L,
         -2509545863245929892L,
         678071486746656328L,
         580251781868419713L,
         -2108034823127174555L,
         8524696698007509725L,
         3617077343408327058L,
         -86002218351810519L,
         5518516206400418396L,
         2756251848705019649L,
         4688934960581459300L,
         6905500674199316768L,
         -7558796889095188398L,
         1292492620147932903L,
         -7069580541702016674L,
         6633526591645414390L,
         8789538500716474937L,
         -3513447460686399205L,
         2095773718393108841L,
         -7183018846852831059L,
         -3410663584868918680L,
         3205686135142382313L,
         8023066176951882638L,
         3159814850267131021L,
         -548482729931017678L,
         -3509799490944254256L,
         -48646124436653705L,
         8076956299175633338L,
         3031392214204175522L,
         123497137786253536L,
         -2382208832009988379L,
         -4140683787735617618L,
         7439795544438076454L,
         6703018655840633595L,
         3101316398107495135L,
         8498391571843414297L,
         4733411007314069370L,
         -3696722218093473510L,
         7427434225258864445L,
         -5315339662698508935L,
         3537857236723621425L
      };
      g = var2;
      Integer[] var3 = new Integer[55];
      h = var3;
      long[] var4 = new long[]{
         3469906226806345750L,
         7384884365109454749L,
         299190734968839281L,
         1598789788533977424L,
         1795317024143360765L,
         2542319287800221535L,
         3624839437970431946L,
         2266942188353864319L,
         2192170696638171508L
      };
      i = var4;
      Long[] var5 = new Long[9];
      j = var5;
      Object[] var6 = new Object[]{
         "\u0001/o\u0002\u0017(\u0001/x^\u001b'\u001bdx@\u001b2\u001c\u0015(\u001fH",
         "\u001fZ\u0005%RO\u001dDLFYT\u0002A\u001a8@\u0012\u0016{\u0016j[K",
         "\u0002\u000bky=6\t\u0004z6U6\u0007\u000bi",
         int.class,
         float.class,
         ";^t\u0014>Z9@=w5A&Ek\t,\u00072",
         "JL3H\u000f\u0018JL$\u0014\u0003\u0017P\u0007$\n\u0003\u0002WvvQ[H",
         void.class,
         "\u0007k\u001b%1*\u0019c\u0001jS6\u001e~",
         "{?2d\u0013\np0#+r\u0004{;'q",
         "J\u00157\u001a\u000f\u000fT\u001d-Uh\u000eE\u0006 \u000fN\b",
         "\u0013O4[W5\u0013O#\u0007[:\t\u0004#\u0019[/\u000euqB\fk",
         "g\u0005\r^<@g\u0005\u001a\u00020O}N\u001a\u001c0Zz?JFc\u0019",
         "\tiqP0\u0014\u0007`6X7\u000fJa{\u0019\u00013\"t\u0019|.O\u0010N\u0012x,*\r>%L-\u0019\tz\fR\u001e\u000b\rn\u0011Ol\u0019\u001eKhz\u0000\u0017\u0000D\u0006o0\u0012+8(~\u001fC\u001cx\u0017H><*J\u0010n8\t\u0010<f\u000e/I\u00179\bD!\u0002U87Wm\u0002(Z8S\u00017=e\u000b\u0004\u001f\u0013-i9K?",
         boolean.class,
         "p'\f!\u0015dp'\u001b}\u0019kjl\u001bc\u0019~m\u001dJ;@:",
         "\u001566*z+\u001e9'e\u00073\r>.,",
         "\u001a?NCN\u000f\u00131M\n\r\u0013\u001c\"J\fO\t\u00031W\u0004L\u000eW\u0013L\tF\u0003",
         "K\u000eO(SLU\u0006Ug2IU\u0006V'\u001cU",
         "XFf/{6XFqsw9B\rqmw,E|'3#o",
         "W]2X\u0016\u0003W]%\u0004\u001a\fM\u0016%\u001a\u001a\u0019JgsBC[",
         "\u0013k\u0011nuD\u0013k\u00062yK\t \u0006,y^\u000eQ\\s+\u001c",
         "_\u0012\u0004kN\u000fA\u001a\u001e$#\u0015Y\u001f\u0017i\u0014\u0013Z\u001d",
         "F\u00139\u0007!*H\u001a~\u000f&1\u0005\u001b3N.\u0007j\u000e  8\u0000\u0012\u000e[\r!6M8f\u0007 \u0015H\u0003r\u0010\u000f\bo=B\u001a\u0003\u0006J5R\u001e\u001f5y\u001e`8)(`3D;\u001e\b^3p\u001d\u0000pY;{\u000f&0oA`\u0004+$L\u001a#[\u00067J\u0007s9&\u0006E\u001dg\u001cpv\u001c\u0010c 0*o\u0018n\u001b;",
         "\u0001V-9Y%\u0001V:eU*\u001b\u001d:{U?\u001clk%",
         "e\u0007\u0004A/\u0007e\u0007\u0013\u001d#\b\u007fL\u0013\u0003#\u001dx=B[z^",
         "u'YMs\u0001{.\u001eEt\u001a6/S\u0004*9V\u0018\u0003z)\u000f](NW)W*p\u001fKV\u0014r2#nL\u0001+\u0007?gR\u001ej%\u0004ni\u0007a\u000f;Cs#B2\u001cU@\u0000 *GS.\u0006\\.Eq{;l\u00161\u0014[\u0005W!\u0013P\\\\B\u0011/eB>Q\u001aNfS%WzAGk\u0016u-\u0010i~",
         "\u0004*OS~\u0005\n#\b[y\u001eG\"E\u001a{)\u0018\u0019UI\"\t\u001b*2zN\r\u0000-1_S_&.XmY<\u000e: tm8#!\u0000\bZ&3\"\u001b\tOR\u0002|\u0003_P>\bv2\\\\^^\u0018\"f`\u0003\u0001\u001eSro$\u000f5\u0013\u000eN\u0018\u0000\"\u000fQQ\u00190\b\fZg;\u001c\u0002\u0014iS\u0010\u000e\u00153ue",
         long.class,
         "\u007fyz~rk\u007fym\"~de2m<~qbC:d'05\u007fb1lqN%=`&",
         ">Ea]\u00034>Ev\u0001\u000f;$\u000ev\u001f\u000f.#\u007f$B[e`",
         "\u001e\u0000_mk+\u001e\u0000H1g$\u0004KH/g1\u0003:\u0012q>z",
         "\u0015!<C\u0016*\u000b)&\fK+\r%+O\u0016\f\u000b2/CU",
         "WI\u000fr}=Y@Hzz&\u0014A\u0005;D\u0000[NmPy`wmGEF\u0017kBQ}YepDcUS?pmEWQ\u0018K\u0019s,v*[d\u0017gP>HNq*U\u0000jzk.lfy\u0019TKYa\r^L^&\u000bY\u001bEmn\u0011^IFq\u007f<V\u001bo+p\u0017JClvG\nIC@k}",
         "'GM^\u0006x'GZ\u0002\nw=\fZ\u001c\nb:}\u000bC\\ ",
         "F.g,<YF.pp0V\\epn0C[\u0014!7g\u0001",
         "7J4`;S>D7)xO1W0/:U.D-'9Rza8:7n1V,\"\"\u0018\u0007P:-3O'",
         "pxcqg1pxt-k>j3t3k+mB%l9`",
         "#d\u001a]\r7#d\r\u0001\u000189/\r\u001f\u0001->^_DYl",
         "pxD\u0006uBpxSZyMj3SDyXmB\u0004\u001b/",
         "f,\u0013\u0007*_f,\u0004[&P|g\u0004E&E{\u0016V\u0019p\u0006>",
         "=+\u001d\u0018t&=+\nDx)'`\nZx< \u0011[\u0003+\u007f",
         "\u0010F*e\u0011\u0013\u0015\t\u0018eK\u001b5R(tJ\u000e",
         "\u001f0diS\u0019\u001f0s5_\u0016\u0005{s+_\u0003\u0002\n!p\nG",
         "ekx\u0017]5ekoKQ:\u007f oUQ/xQ>\u000b\u0004d",
         "YqKRK_GyQ\u001d\u0003_]sIZ\nD\u001d@OV\u0001CPqIV",
         "I8&\u0018E_T-~:\u0004RL+",
         "\u0001|",
         "\"\u0000",
         "+{D='\t%r\u00035 \u0012hsNt\u0016\u0012\u000f.:c\u0000P6J8;y/\"M'4\u0002Pr/\u0001\u0002\u0006\u0002#h9>!31\\R\u001a($0l\u000787\u0016>'\u0010\u0019>3$K\u0005\u0001\u001d)4':\t$(\u0007v \u0014\u0017)\u0010Y^\u001b\u0004Qqq?9\u0004+4V\u0002g\n\u0004\u0011GX\"> \t,'%\"",
         "\rr_-<\n\rrHq0\u0005\u00179Ho0\u0010\u0010H\u001a4bV",
         "\f%-]O%\f%:\u0001C*\u0016n:\u001fC?\u0011\u001fnG\u0014",
         ".{+\\G!.{<\u0000K.40<\u001eK;3AnD\u001cy",
         "\bYn:%t}ye54;\u001cwn>0ah",
         "_)/l$p*\t$c5?K\u0007/h1e?",
         "&\u0014F\u001064-\u001bW_Z7#\u0019U\u0010v",
         "b\b(Lb\u0017b\b?\u0010n\u0018xC?\u000en\r\u007f2iV:K",
         "b\u0001\u0010}\u0003ik\u000f\u00134@ud\u001c\u00142\u0002o{\u000f\t:\u0001h/*\u0004=\u000fkh\r2#\u001d",
         "wk\u0003\u0015[Ewk\u0014IWJm \u0014WW_jQA\u0002\u0006\u001f",
         "\b}\u001c?`\u001d\b}\u000bcl\u0012\u00126\u000b}l\u0007\u0015G]'5@",
         "\u000b)Kaz\u001b\u0002'H(9\u0007\r4O.{\u001d\u0012'R&x\u001aF\u0002G;v&\r5S#c",
         "\"Ust2:,\\4|5!a]y=3\u0017#q\u000fhjc\u000bV\u001c[?l\u0015c1])\u000f\u007fSd\u007fm&\u0002J7}\f,\u000b[6w<!-e\u0011m\u000e \u001e`-c*;6x\u0007H(c\u0002[2*\u0010=*\b\u001f\u007f5\u0016\u001fy-\\\u0001&\tW\u000b!*\u0007\u001d\u0005dO\u0012\u001f\f\t,x\u0002\u0016>}\u001cI3",
         "A\u0017477{A\u0017#k;t[\\#u;a\\-y+j+",
         "\u0011bJ\u000b\u00104\u0011b]W\u001c;\u000b)]I\u001c.\fX\r\u0014M",
         "TKn=\u000b\u001bJCtrC\u001bPIl5J\u0000\u0010\u007fv=W\u0017qZ}.D\u001aQX",
         "c\u0003\u00194E}m\n^<Bf \u000b\u0013}_KyV\u0004\u000fEdF-Y\u001agdY7c \u001e^e-g?\u0019C\\V}\u000eTh>\"{*IcYSbl\u007fE?2[\u0016bu]$V\u0010XZB?n/aF`^D\u0012j+f\u0013m\u001dMA8 x4}|e\nd\rd+>>V Mk}#`\bz",
         "/sgu9-/sp)5\"58p7572I!nlw",
         "\u000f7csUg\u000f7t/Yh\u0015|t1Y}\u0012\r&o\f",
         "\u0002'BYa\u001dw\u0007IVpR\u0016\tB]t\bb",
         "\u00198~\u001e\bt\u00127oQjw\u001d>",
         "\u000b-c\"r\"\u000b-t~~-\u0011ft`~8\u0016\u0017%8&r",
         "^7\u0017&z\u001d^7\u0000zv\u0012D|\u0000dv\u0007C\rZ: M",
         byte.class,
         "TO\u001b)\f\u0010ZF\\!\u000b\u000b\u0017G\u0011`$/\n\u001bw\u0002\r\u001dk\u0012{\u0001U\u001cW}L,\u000bLL\u0013A\b2\u001cuFW\u0016\u0001\u0013\fB~r\u001f1WFQ<Q+zEW6PIrEM \u000b\u0014qg{\u0016\u000b\n\u0001\u001fD#/JZa\u0002\u0014POHy\u0002\u000e&\u000f\u0001kZ\u00057\fa^X\u0007\u0000K\u000eF\r\u0012=",
         "Y;WS\u0016RG3M\u001c{H_6DQLN\\4R",
         "yXC`T!wQ\u0004hS::PI)x\rcx\bavx[P(>Q\t{Y<ksv\"z\tfD\u001ff\n\u001ay\b vN\u0005[t\u000bZ[\u000bJ\u007f\u0001V\n\u0018g\u007f\u0001Ly\ng\\\u001dg\\9J|\u0019QJ\u00045p\u0007E_\u0006Lwy&Z\u0005[\u000b\u0017`m'aZ( hZ@q+@\u0004(@|",
         "a/\u0010\u00112\u000bo&W\u00195\u0010\"'\u001aX,(=%jJh\u0000=|v(\b\tn\u001bQ\r\u0016]H\u0003Q**\u000f~?\t\u00047<4:|0\u00191{3S\u00104=j&\u000e58\u0003V\u000fl)>\\X{_I\u001e*m\u0006d\u001fj\u001d\u007f&W.:(z)\u000b\u0006c\u00114|yLh=k3tH\u000bQA\u0019xI<",
         "D\u0016S}#?J\u001f\u0014u$$\u0007\u001eY4\u000e\u0002]4\u0011X(>F<OV\u001fe\\5($9\u0012x\u0010KWsb}\u000b>#/7]B\u0012Yr\u0002{#0v,eS\u001e1W&eN\u001d\u001as3$g>;Q\u0013%E8\u0018t/'o+7|'\n@\u0018\u0018W|\u0006C\u0004\u000bt\"\u0018\u007f\"4j\u0018?\u001b\u0010NG|",
         "&b=<Ha&b*`Dn<)*~D{;X\u007f*\u0013:",
         "Rl3W\u001bx\u00155>N\u007f`\u0001\u000bfWC}\u000b66W\u0019~o5>\r\u0005cRe>W\u0006\u0007Rl3W\u001bx\u00155>N\u007f",
         "p=FvY>woLi;$\"|\u0001\n\u0005$sv\u00197U$)u}",
         "])\u000fF\u0011@\u0012 UKxK\u000f3V\u0010\u0014y]p\u0007Kx\u001e\u00022\u000b\b\u001e\u0011\u0013u[w",
         "yxr\u0006\u001e~##z\u0007 gd6ZNr}9sJ\u0007b8\u0018uY5Gs,vJ=z@0hJDF3\u0010eJ?[h\u000ex`;ck%HjB\\{td*4FR\t[~?DI,[K\rO9wBrFn{\u0004a\"DiCw{V\u001fjCuK$\u000e\u0011K9gB3iK'`]\u007f\u001ab$t&\u001a\u001eb#f\u001bE@n&'~A@i4\u001a",
         "A;`\u0011)\u0002\u001776\u0015XVLq9\u001b$8A;`\u0011)\u0002\u001776\u0015X\u0001Ag3L4[P46\u0002XR\u001b7?\u0003b\u0004\u0017a;r",
         "{&QUw\u0002<\u007f\\L\u0013\u0014*-:\ruA<%\u0007]u\u001b?AS\u000b#D#\u007fBOp\u0006F",
         "KChs]\u001b\u0016[9<;\u0001\u0014D\u0012`G\u001b._\u0016e\\\t\u000e8baW\u000eO]faP\u001cr\u0003g;@\\I\u0006)fA`",
         "&i\u000f\u0001\u0013\u001ctkP\u0007\u007f@\"qP\u001d\u0013rq2\fKF%%=\f\u0019\u000e\u001fs1Z\u001d\u007fNsw\u000e\u0003\u000f\u001d \u007f]z\u0014F27_D\u0016Hqv0",
         "\u0011s$\u0001\u000b5\u00012-Sy+\u0010r'\u000f\u0015\u0019F6vSFN\u0010`5\t\u0012)D1(Vy",
         "4\u001cN\u0002Q\rsEC\u001b5\u0019m\u0016L\u001e5OhF\u001c\\X\u00116\u0004\\d",
         "[\u001ayaCu\r\r#!BM01=\u0001(,\t\u001a&m#p[\u000b\u0005\u000f=r;,\"4\u0002(ZH\u00057\u000b<Z,\u0005j\u0019\u00049\u0004\u001b\u0000D2;<\b9\u00120\u00067{:E\u0003\u000f;\"\u001f\u0003\u0001\u0018,*\r%\u0015\u0019*\u0015a3\t\u00075z2\u0003?\fI\u00067$\u001d$\u001b|\u0001\"\r\t?\u0002 @\r\u0012\u0015\t\u0010y/\u0013\u0011+6\u0013$S\u000b+PC-\u000e\u001bx5G-\t\tE",
         "\"\r2Zj\u000fp\u000fm\\\u0006S&\u0015mFjauY0\u001f76!Y1Bw\fwUgF\u0006\u000f \u000b\u007f\u0010>Z4VuN\u0006",
         "Y7FB&<\u0002hKZK\"\b+J['\u0010Xg\u0014\rwG\u000bo\u0011R'+\u00060J\u0000Ky\u0003kPXv)\u00031S<",
         "Y\u001e#\u0000\u0001J\u001eG.\u0019e\\\b\u0015\u0001\u0002\u00015\n\u00192\u0006\u0014W\u0000\u0003q\u0005e\\\\Iq\u0003[M\u0018\u001a3f",
         "{\u0006\nq\f\u0010)\u0004Uw`L\u007f\u001eUm\f~,R\b4P)xR\ti\u0011\u0013.^_m`@v]NfY\u0012t\u0002H\n",
         "\u001do;\u0002q#H{f\b/\u001bAi%\u0010'ws:iMp!$>9\u001c.&A:9\u001b<\u001bM`f\u000b,\"\u001fb9\r@",
         "\u0013'\u001cU1\"\u0017'\nY\u0000|\t8\u001cZ|z\u000fUY\u0002;a\u0017)^P1~u",
         "^\u000f`\u0010~U\f\r?\u0016\u0012\tZ\u0017?\f~;\t[bU(l][c\bcV\u000bW5\f\u0012UZT-\u0013l\t\u0007\u0012c\u0004\u0012UZT-\u0013l\t\u0007\u0012c\u0004\u0012",
         "jf\u001c'R\u0012}0\tt*O)q\t;MVI\u000568hr\u007f\u00005\u0014\u0010\u0017\\\u0007\f#t[\\1\f\u000buEo1/\bT\u0016i\u0017\u0012\u0003`z~=H\u001bRAj\u0013\u001c.VTG=\u00163\u0017PC!NqW\u0010y\u0005I\u0015Rg}&I\u0005nQo!\u0016'D`A4.po{8b\u001e1GDt\u0010!J\u0016Ji#\u001e1M\u0015d;spJFk`\u0016tJAy]\u001c7GFu#C-ER\u0005",
         "\"\u001e\u0016\u00028\u0019eG\u001b\u001b\\\u0007c\u0014\u0007\r \u0001eyBUg\u001a}\u0005E\u0007m\u0005\u001f",
         "\t\u0011|\u007f\u0010r\f@g,k|\u0004\fer\u0007NPH8/[\u0019V\u0016<$\u0002w\u0019\u001ff)k",
         "\u0015p\u0005\\\u00119\u001f-\u0001\u0010k,\u0019=eE\u000f>\u0019A\u0005JW9\u0010|UJ\r:t",
         "\u0015R\u0001\u0017$\u000eKW\u0004V_\u0017[@6\u0011\u0006O\u0010\u0014\u0001[\u0003-8\u0017\u0003J\r\u0012\u001a\nG\u0014 4\u0018\u001d!\u0012;KM\f:\u0015 K')\u0006\u0011\u0012\u0003:W\u0001a.K+\tEL9\b2S8o\u001c\u0019.Q6\u0011?\u0010%VDK\u001f63\f\u001dj\u0002-L\u001e's\u001f\u0015G\rF\u0017c#F\u000bF\u0011\u00184\u001b\t2+=\u0003\u0013\u0002\u001fA6C\t\u0002y\u0011?\u001e\u0019Q\u001c\u0015?\u0019\u000bl\u0013\u001bc\u0011\u0006VE\u00175\u0015w",
         "kw\u0002j\u000b_9u]lg\u0003oo]v\u000b1<#\u0000/[fh#\u0001r\u0016\\>/Wvg\f2/^`]Z>yZ\u0011\rV>pL+[Zht=",
         ")\u0001\u0000l(\u0005)\u0005I+T\u0010-\u000f\tAnGqSqu(\u00031UI+3\u0002-j",
         "kr;>\u0002Y)a0\"\u0002(7vv%YD\u0005!5z\u0006\u0016R\"`\u007fBDo+r$\u0000\u0016R\"ctE\u0014#`p\u007fY\u0014R",
         "#8)[ Vq&rF;'a;if1Ne0\u0015Cs\u0017#3+R7DaV/J'I'3+J [\u001akt\u0017r\u001fw5*U2'",
         "a4n\u0000\u0007wo~<;\tcro9W;373d\u0004l2nc V\u0017i1n8;Vnbac^Rnes^\u0001\fb`2;\u0005\fer\u000fcZQ76b=\u0004\u0013w\u000e",
         "\u0002\u001ePI/\u0017\f\u0001\rIO\u0003\u000b\u001f\r_#1[\\Q\b~f\u0003\u0006\r@(W\u0017S\b\u0001O",
         "cb\u001bi[E}pLi4\u001e)%Yx\u000b\u000b8M\u0016Y]\u0007yR@bH\u0003\u007fnbem>^E\u001c[Q\u000b~6tv~\u0007_`JTY7|ic[NCnO]aI*:TwWX\u0001BfaTW\u001f?olaW\u000bKRDKs\u0004`tX)f\u0016`p\u0019$H\u001dnbtrT\u0001}sl\u0019\t\u001cnoBfNEcv&",
         "dv?\u000f~f#/2\u0016\u001av4mTSzu7,1Wzr%\u0011j\u000f&c=,:\u000f|`Y",
         "Pt2\u0013JWW&8\f(K\u0006>O\u0002XWo,1_\u0011NQ=u\fS+",
         "%]\"\"*m!]4.\u001b7.S8#w\u0005z\u0017b} RyO4*&7}O38\u001bl%\u0013\" &<%I!D} 9Ii{y /EX",
         "ay*qvD7np1w|>ms\u001d1#\u001ek*\u0018\u0006 \u0001U\u007f'\u0001\u0012\u0004Gk.5 \u0014JJ!\u0010\u000e\u0001\u007fQ\u001a\u0014?\u0000/Y%}\u0010;[|9\u0012\u001e8)q{\r#\u0007.Q\u007f\u0006!;r.+\n\u0012\bMz|\u0014A#\\h>>EdX}\u0004\u0001\u0018\u0017lk\u001f>\u00102WM\u000e\u0001\u0006\"mr2LB>*l$q\u0012>po@q\u001de/.-/C'o\u0016",
         "E3\bGeR]5\r\u0002TFO\"\u0012\u00198t\u0019fCEk#O0\u0000\u001f?D\u001ba\u001d@T",
         "\u0012\u000f}|]WD@'+l\u0018\u001c\u0019`,lX\u0013Ag%Q\b\u0013\u001bdA",
         "qk\u00178<l\"8\u001fkEds-\u0016kE%&kV6!nd/\u000emE\"|k\u0017bxr|1\u0014\u0006|!d(\\mtm#/\t\u0006",
         ":\u00157\u0015a1aJ:\r\f/k\t;\f`\u001d=LfT7J?\u00147\u0011cuaH0\u0001uJoMkRit~\t8\u0010\f",
         "v}eHfP7!>LZ\bb>bI6:5y2\u0013fmer>M+W3~hIZ",
         "}4|4f`&kq,\u000b~,(p-gL~e+{\u000b!!8~wn%!?lJ6z|m('h$>-\u0010",
         "\fT]q_R^^R\u007fB<P\u0018\u0018wg\u007fQQq\u000fv}\tEs\u000fxs\u007f\fs\u0015DDR\u0005h$bg\u0005pQ\u001eg[kLO\u0014Ag\u000eFswKNnIu\u0010]@zK\r7\u0001\u0003em\r\u0015\u0007pxZF\u0005V\u007fn\fd\u0010eWY\u000f\u000f!}`\u000fYJ(_Pv\u0005Yu}\u0004h\u000eo\u0011;\u0000UXJ#@[\nURN\u0001\\YZ\t+\u0005\\^H4w[U\nPZ%QZ\u0004M4",
         "\u0017,~ YSLss84MF0r9X\u007f\u0014}*o4QN*($NL[.{^",
         "\u000f\f\t;Zs\u0011\u001e^;5(EKF!O\u0014\u0019\"V\u0012h|\u0005>o\bv\u0002T?\u000f\u0010o(%\u001eD\"\t\u0014\u00027t\u0006uuY\"p:Op\u0016?\u0004\u0017p|5\u001ey.s\u000f,\u0019w\u0015J-\"(p\u000fz\u00175\u000bH)upP\u0018_\u0010{*\u001b(\u000f)Tr\tWR\u0002e+#\u001dD\tj\u0006\u0004\u001cdKOs\u0004\u000bP0[\"\u0015[4",
         "h\u001d]Ft'`\u001d\rF\u000f0u\u0004\u001bj4f\"\\c\u0000h0t\u0005\u001cG1=ma",
         "\u001dQ\u0007c\u0000?\t\u0004\u0002\"gr\u001fp\u0006`\u001b\u000eES\f}\u0003q\u0002\n\u0001dg",
         "\u000eQ\u001fpQ\u007fK\u0013\f,5\u007f\u001f\u0016\u0014sYMKRK-\u000e\u001a\u000e\u0012\u0010uIg\u0019PJv5'\u0013WM,XyM\u0015\r\u0014",
         "\u0010r^E\u001e:\n3\u0018\u0003a2\u0001r\u0004X\r\u0000S1]\u0006a*\u000e>YF[4Ri\u0018?",
         "sVj&\u0013;(\tg>~%\"Jf?\u0012\u0017p\u00078d~'\"L?i\u000f?$IzX",
         "C\u001ci\u001dP[\u0004Ed\u00044^\u0013\u001ee\u0005Ye\u0010{|\u0014T\u001a\u0015\u001fl\u0003WH~\u0012:K\rA@\u0003~\u0018O$",
         "SsgR]k\u0004rbH?x\r2@XCz\u000b:\u0005\b\u0006b\t(n_\u0007g\u0013J",
         "\\\b\n1Hn\u001bQ\u0007(,j\u0000\u001d\fW\u0016q\r\u0001\\2\u0012q\n\u0013a",
         "l{~\u001fM\u0019t}{Z|\rfjdA\u0010?7-8\u0019Dha&8E\rR7*nA|\u0004vumT\u0007\u00147|?&",
         "m>L\u0015+z:?I\u000fIi)|N3 m.f^vp(6dL\u001d')3~.",
         "Nv]\u00016\u0000\u0015)P\u0019[\u001e\u001fjQ\u00187,M'\r@[A\u0012z_B>E\u0012}M\u007f",
         "ixb1$A}-gpC\u0019hyG ?\u001bl\u001d|&#Ngyl1 \u001c\ft:yz\u00152e~*8p",
         "L9X\u007fc|N7\u001b>\f%]\u0017A>aB\u0019<\u0019?h\u007fI<C<\f|Af_!1,A<\\E",
         "Uq|[5l\u0007o'F.\u001d\rd\u001cM1r\br,*7%\\&%\u0014&a\u000fd@",
         "J?\u0011,/,\u001e0N/t^\b \u0014./$\u00147\u00137\"270\t9Oc\u0014:\u0014!0$M7\rEr9\u00187\u0016:5`\u0015.r",
         "0\u007f\\\u001cw]lcP\u000e(<l3\u0000&swkZq5L\\T|q\u0016mGN!pOW_l~v\u000fp{{&r&_\fG_R\"w_c^|$q\u0003`Rh\u0013Xs4R\u0016D\u007fZ@{]\u0019hYGPkG#WW{K\u000e*\u0000YvW;+mHSs-Tcy@\u0011&W\u0006NBMO\u0013Ely\u0016\u0005iXy}E\u007f)\\eq\u0011\u001a-\\bc,\u0016+\f0z\u0012\u0007o_r\u001f",
         "ZAB>\u001e\b\u0014\u001a\u0000%{\u0019H\u00017%\u001f\u0011_6\u001b'\u0003\u0011C\u0010\u001a>\u0000vU\u0005\u001d}\u0012\u0017DE\u0002/{\u0006]\u001cC+\u001a\u0017\u001d\u0003\u0011B",
         "\u007fv['fEt#F3\nP\"6T\u0007FM0$^2{lRv}\u001clE@J@!sq5kj KlWsy%n\nKyv+6x1F\u0007{eiVG\u0000\tV|H\u007fw;k\bmF\u0001\fAD0^u/Kslj\u0005zhxKa@)TiGT\u0006{MG6\"G}CsB}fB{IopP'wOsd:3fTkvJ83I\u007f\u001a",
         "\u0010QhT0,\u0014ZgT5\u0014LL)O<np\u0010@_\u000fI\u0018\f\\f\u0015Wf]]\u0006\rNL,|M?(p\u000bU}\u001bT\u0011P@y'n\u0014\u001f]\r\nQ\u0018<|p3Rk%{~\bkI+Jy\u0012[s<iA4T\u0014YzV\rZN\u0012J\u00064u\u0016\u00005[\u001fDO*\u007fM\u0014Kb\r~mVn\u0017\riY-zF\u001c9=",
         "\r\u0000\u0004mv'\u0014\r\u000bwL!\u0012\u0013\u0001n \u0013DV\\5|DFW\u000be/6\u0018S\nh!D",
         "-F?H'\u000buInU5zjDfZ%=z-`V,\u0014rGk\u00166\u0014\u0014\u0014i\u001a'\u0015eLfK:\u0007\u0014",
         "+x|6L/uc}*sr%xd*\u001f@w>9qK\u0017!`;6\u001f.sbd0s",
         "q\u0019+`\u0006\u001f#\u001btfjCu\u0001t|\u0006q!E)'W&rM(x\u001b\u001c$A~|jO M-~T^d\u001eo\u001b",
         "Y\u001d<)\u0014k\u001eD10ph\u00033-5\u0019edC=#\u001f*\b\u0019,p\u001addC=#\u001f*\b\u0019,p\u001add",
         "d\u0011f]\u0003Xj[4f\rLwJ1\n?\u001c2\u0016jVh\u00182H5\u0004\u0003O3M/f",
         ">Kr#3\u001d2Mn7Y\u001d\"Ks.5/p\t,vYD/[m$\"\u001fpVuI",
         "\u0006;v\u000f\u001b-\u0004>v\u0003O\u0014Ufi\u0002\u001a}Y_g\u0002\ny?h6VNq\u0001yr\u0005\f\u0014",
         "\u001a\u0004J>1jM\u0005O$S}YTN&7h_P(fl;X\u0001\u0013c\"fY=\u0013biz\u001f\u0006\u0016,4{#\u0006Ra,n[\u0006F&4\u0001",
         "\u0011\u00173O%`U\u0014bN,\u0003M\u0005tL\u0015MtE4jtlw`8j~3jl\u0001~\u0013AaN=C7gYF\u0011\u0013\u0006|p\u0011(}\u0010dkN\u0002\u001f>:RSfi%YWj3X2e\u0012M\u0007]1:J{\t\u001b.:Yc h\u0004A\u0013I#l4Cct n\u0013\\k\u0019c{thU\u0013\u0015jO9HE6\u001e*=HB$#&;\u0018\u0010=\u001d7\u007fKRX",
         "4\u001c\u001d\u0017IO|\u001fANB6hJ[\u0016^ZZ\u001a\u0018N\b\r\r\u001e\u001bJ\u0002\u0006iUY\u000eZ]\r\u001e\u001b\u0012^G\u007fNH\u0011\bL\r",
         " 0\u0019_N#w1\u001cE,3r`\u001fQ,s&3\u0000\u0000\u0017vhn\u0001<\u0017w#rG\u0007\u00129~s{\u0007Vtff\u0003\u0007B3~\t",
         "\b|#Z\u0014`Vy&\u001boyFn4<!@\u0006.\u0012]\u0000C#\"\u0012W_^/\u001b\u0006:-U\r';\u001e\u000bm\u0005\u000bk/\u0010DR2\u00059\b_\r\u0018g\u0017Vf\u0010|\u0011\f5c)) \u001b\t&\u000e\u001d%\u0018V~8\u0013c\u0007Vm :\u0010--'\n9\u0014\u001d/W7:\u0016:0_Zy\u0003]\u0004aP\u000f\u0012f\u0010 T>>\u0018^{\u0016%[[\u000e!Sz6\u0005Pc\u0013B",
         "/&yS\thz2$YWPm,iL8jv!u\u001c]nv&g!",
         "\u0004+5Op?P}5[xYX{v_g5j-0\u0001>c={dMa2Z/5P>Y\u0004+5Op?P}5[xY",
         "\nMK\u001f\u0012#THN^i:D_IR\u000e#$+vQ+\u0007\u0012.u}Sb1)LJ7.1\u001fLb60\u0002\u001foa\u0017c\u00049Rj#\u000f\u0013\u0013\br\u00114\u0007=\\G\u0015!*\u0013VZT%.\u000f\u000e\u0018\u0014e\u0014+\t|\u0011\u0012\u0010\b\tl-$\u0002\u000fVN\u0007\u0015,\u001an\u0019,\u000eUL^X\u00041\u0019>a#U?\u0004\r^X\u000e`\t\u00153\u001e\u000e4\u000e\u0017LYW9\u0017s\u000eBTfP\u001eP\u001c\u0016&h",
         "I5\u0017\u000fEM\u000el\u001a\u0016!I\b(\u0011\u0000D2\u00117\u001c\u0011F\u0003\u0005b\u0019P!",
         "mK2\u0006\u0005\u001b>\u0018:U|\u0006`\u001c/T\u00110z\u001e2D|R:Ks\b\u0018\u0019x\u000f+S|U`K2\\A\u0005`\u001118EVx\bySM\u001a?\u000f,8",
         "9XwO\u0013\u000f~\u0001zVw\u000biC\u001c\u0013\u0017\u001cj\u0002y\u0017\u0017\u001bx?\"OK\n`\u0002rO\u0011\t\u0004\u0001z\u0015\r\u00149QzO\u000ep",
         "o0:;=g038?v\u001831+2at\u0001ahn8!V53m}tog12{\u0018",
         "&AGV}EbB\u0016Wt&zS\u0000u-\u007f\"\u0018TBgz@0W@vt\u007f\u0012J\u0004(YY\u0010]b.B&ELy)Y&/iE-kn2\u0017B]W&#I\u0006p@e:\u0013{Set&\u0011u-F}-\u0016\u0007wf[;L^V{@D^dOfxOM\u0005+\u001aNNK\u0005-aY\u0013Iq\u0017\u001c\u007f\u0013B\u0007r\u0018\u007f\u0014P:-Fs\u0011\u0011_)Ft\u0003,S/\u0016&\u001a\u0012BkEd\u007f",
         "D\t<\u001c\u000b\u001dMUj\r\fp\u0016Qf\n$JF\u000f>rI\u0010\u0011X>\u0017M\u0010\u0016J\u0003",
         "\u0012.H\\OJ\u000b#GFuL\r=M_\u0019~]\u007f\u0013\u0007N)Yz\u0017Y\u0005P\u0011yK\u0000\u000e)",
         "uvusQ7}#uqUF)+7l\b*\u001b\u007fv4PF6x&`\u000b=\")70o{-{r4\u0002%s92\f",
         "\u0013-J\u0006+F\u0003lCTYX\u0012,I\b5jEo\u0017^e=F`S\u0012'@\r>U\u000e5=\u0013-J\u0006+F\u0003lCTY"
      };
      m = var6;
      String[] var7 = new String[166];
      var7[3] = "java/lang/Integer";
      var7[4] = "java/lang/Float";
      var7[7] = "java/lang/Void";
      var7[14] = "java/lang/Boolean";
      var7[28] = "java/lang/Long";
      var7[72] = "java/lang/Byte";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Tooltips";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Draws advanced tool tips on items.\n\u0001Middle Click a shulker to open the preview screen.\n\u0001Hold Left Alt when hovering over a shulker to inspect it's items.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Hold Left-Alt to hide item amount.";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "FlowerPos";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "flower_pos";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Position \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "BlockEntityTag";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Items";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "id";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "null";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "minecraft:air";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Count";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "%,d MB";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "%,d KB";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "%,d B";
   }
}
