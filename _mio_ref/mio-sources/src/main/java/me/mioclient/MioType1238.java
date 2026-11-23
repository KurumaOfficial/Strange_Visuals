package me.mioclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.RepairableComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.EquipmentSlot.Type;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public final class MioType1238 {
   private static final Map m$$tAfeRjLFYun4o9aLkm954zCxCG4zAgCPQguIIcRQexKmHTfAzGy9gRCkgQuvLqIU0x1vKoDQZnDwbhJVohgqbexAiC3nckrbk;
   private static final List m$$DQKaaG5YTxB8icR4n99SBEChaNPKnlrKTesHQzErUrKru1EjeDem1xKDLEqe4OZi2eALkP3KA90uBvCkg9UO23iyMDtHV9KMg;
   private static final List m$$oU6rW46BilUwU9lCzWtCLANi7QjCwv2E9Xdeg2PGSdPg3kkI7V0YNHarEoSKhfjXBa5XVgTnxWnM8PJwDESVtawDKjYQSzDA3;
   private static final List m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm;
   private static final List m$$e86hdpSFSBIvK6HlLZmZisERXLlAULepRuF8aP9FmS4VajSQB7HDpPfpaU0ABHIpVlRVqQ7YrodYTF3hXFZdoJaINV0AAnVO2;
   private static final List m$$HisUnejRcK4V042GBMyJK069XegM6QWTm1MsG4i880E55A5OETWwZkBjpNTKwCvn4tyNx9839qYK9zXUURuisH5qzTnh2lyIt;
   private static final List m$$f7WdYweqfYNY6F8xWxON85AzRbMIM6F3YeajNckb0j4JFDvKhebCRxLzIXn6bS3ERcBxcGtdDLX1tyu72uQfj1EarVLlSUszK;
   private static int protectionSeed = 402174;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   private MioType1238() {
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(net.minecraft.item.ItemStack itemStack) {
        net.minecraft.item.ItemStack itemStack2 = itemStack;
        net.minecraft.component.ComponentType<net.minecraft.component.type.EquippableComponent> componentType = net.minecraft.component.DataComponentTypes.EQUIPPABLE;
        net.minecraft.component.type.EquippableComponent equippableComponent = ((net.minecraft.component.ComponentHolder)itemStack2).get(componentType);
        if (equippableComponent instanceof net.minecraft.component.type.EquippableComponent) {
            net.minecraft.component.type.EquippableComponent equippableComponent2;
            net.minecraft.component.type.EquippableComponent equippableComponent3 = equippableComponent2 = equippableComponent;
            net.minecraft.entity.EquipmentSlot equipmentSlot = equippableComponent3.slot();
            return switch (me.mioclient.MioTypeEnumSwitches5.m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz[((Enum)equipmentSlot).ordinal()]) {
                default -> throw new MatchException(null, null);
                case 1, 2, 3, 4 -> false;
                case 5 -> {
                    java.util.List var8_7 = m$$e86hdpSFSBIvK6HlLZmZisERXLlAULepRuF8aP9FmS4VajSQB7HDpPfpaU0ABHIpVlRVqQ7YrodYTF3hXFZdoJaINV0AAnVO2;
                    net.minecraft.item.ItemStack var7_8 = itemStack;
                    yield MioType1238.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7_8, var8_7);
                }
                case 6 -> {
                    java.util.List var10_9 = m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm;
                    net.minecraft.item.ItemStack var9_10 = itemStack;
                    yield MioType1238.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9_10, var10_9);
                }
                case 7 -> {
                    java.util.List var12_11 = m$$oU6rW46BilUwU9lCzWtCLANi7QjCwv2E9Xdeg2PGSdPg3kkI7V0YNHarEoSKhfjXBa5XVgTnxWnM8PJwDESVtawDKjYQSzDA3;
                    net.minecraft.item.ItemStack var11_12 = itemStack;
                    yield MioType1238.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11_12, var12_11);
                }
                case 8 -> {
                    java.util.List var14_13 = m$$DQKaaG5YTxB8icR4n99SBEChaNPKnlrKTesHQzErUrKru1EjeDem1xKDLEqe4OZi2eALkP3KA90uBvCkg9UO23iyMDtHV9KMg;
                    net.minecraft.item.ItemStack var13_14 = itemStack;
                    yield MioType1238.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13_14, var14_13);
                }
            };
        }
        net.minecraft.item.ItemStack itemStack3 = itemStack;
        net.minecraft.component.ComponentType<net.minecraft.component.type.WeaponComponent> componentType2 = net.minecraft.component.DataComponentTypes.WEAPON;
        if (((net.minecraft.component.ComponentHolder)itemStack3).contains(componentType2)) {
            java.util.List list = m$$f7WdYweqfYNY6F8xWxON85AzRbMIM6F3YeajNckb0j4JFDvKhebCRxLzIXn6bS3ERcBxcGtdDLX1tyu72uQfj1EarVLlSUszK;
            net.minecraft.item.ItemStack itemStack4 = itemStack;
            return MioType1238.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(itemStack4, list);
        }
        net.minecraft.item.ItemStack itemStack5 = itemStack;
        net.minecraft.item.Item item = net.minecraft.item.Items.ELYTRA;
        if (itemStack5.isOf(item)) {
            java.util.List list = m$$HisUnejRcK4V042GBMyJK069XegM6QWTm1MsG4i880E55A5OETWwZkBjpNTKwCvn4tyNx9839qYK9zXUURuisH5qzTnh2lyIt;
            net.minecraft.item.ItemStack itemStack6 = itemStack;
            return MioType1238.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(itemStack6, list);
        }
        return false;
    }

   public static List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PlayerEntity var0) {
      ArrayList var1 = new ArrayList();

      for (EquipmentSlot var5 : EquipmentSlot.values()) {
         EquipmentSlot var6 = var5;
         if (var6.getType() == Type.HUMANOID_ARMOR) {
            PlayerEntity var7 = var0;
            PlayerInventory var10001 = var7.getInventory();
            byte var9 = 36;
            EquipmentSlot var8 = var5;
            int var11 = var8.getOffsetEntitySlotId(var9);
            PlayerInventory var10 = var10001;
            ItemStack var13 = var10.getStack(var11);
            ArrayList var12 = var1;
            var12.add(var13);
         }
      }

      return var1;
   }

   private static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var0, Iterable var1) {
      Iterable var4 = var1;
      Iterator var2 = var4.iterator();

      MioType1238.MioType1240 var10;
      int var11;
      do {
         Iterator var5 = var2;
         if (!var5.hasNext()) {
            return true;
         }

         Iterator var6 = var2;
         MioType1238.MioType1240 var3 = (MioType1238.MioType1240)var6.next();
         MioType1238.MioType1240 var7 = var3;
         RegistryKey var10000 = var7.a();
         ItemStack var9 = var0;
         RegistryKey var8 = var10000;
         var11 = MioType1060.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9);
         var10 = var3;
      } while (var11 == var10.b());

      return false;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var0, Item var1) {
      ComponentType var6 = DataComponentTypes.REPAIRABLE;
      ItemStack var5 = var0;
      RepairableComponent var2 = (RepairableComponent)((ComponentHolder)var5).get(var6);
      if (var2 == null) {
         return false;
      }

      RepairableComponent var7 = var2;
      RegistryEntryList var8 = var7.items();
      Optional var10000 = var8.getTagKey();
      Object var10 = null;
      Optional var9 = var10000;
      TagKey var3 = (TagKey)var9.orElse(var10);
      if (var3 == null) {
         return false;
      }

      Map var15 = m$$tAfeRjLFYun4o9aLkm954zCxCG4zAgCPQguIIcRQexKmHTfAzGy9gRCkgQuvLqIU0x1vKoDQZnDwbhJVohgqbexAiC3nckrbk;
      TagKey var11 = var3;
      Identifier var12 = var11.id();
      String var14 = var12.toString();
      Map var13 = var15;
      Item var4 = (Item)var13.get(var14);
      return var4 != null && var4 == var1;
   }

   private static Map m$$d15bRk7ByUgwQLkHddwZ2FjaaOltgXtrPxV3rIrzMxdqds3MqP8M1AbtQVyl06ST5fQlvhTtjw6jq1X47JuCUXbyesULFNBhX(int var0) {
      String var10000 = recoveredText$0();
      int var2 = (-557182200 ^ var0 >>> 4) - -2046554692 ^ protectionSeed & var0;
      String var1 = var10000;
      var10000 = m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var1, var2);
      Item var10001 = Items.IRON_INGOT;
      String var10002 = recoveredText$1();
      int var3 = ((2016611303 + (protectionSeed - var0) >>> 6 | 2016611303 + (protectionSeed - var0) << 26) ^ protectionSeed + var0) - var0;
      int var5 = Integer.reverseBytes(var3) ^ protectionSeed;
      String var4 = var10002;
      var10002 = m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var4, var5);
      Item var10003 = Items.DIAMOND;
      String var10004 = recoveredText$2();
      int var7 = (-1574282872 + (~var0 & protectionSeed) ^ var0 >>> 3) - 2046554688;
      String var6 = var10004;
      var10004 = m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var6, var7);
      Item var10005 = Items.GOLD_INGOT;
      String var10006 = recoveredText$3();
      int var9 = (-557182200 ^ var0 >>> 4) - -2046554692 ^ protectionSeed & var0;
      String var8 = var10006;
      var10006 = m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var8, var9);
      Item var10007 = Items.IRON_INGOT;
      String var10008 = recoveredText$4();
      int var10 = 448943301;
      int var10009 = (Integer.reverseBytes(var10) ^ var0 - 37) + 43 << 16;
      int var11 = 448943301;
      int var12 = (var10009 | (Integer.reverseBytes(var11) ^ var0 - 37) + 43 >>> 16) ^ 511638713;
      int var14 = Integer.reverse(var12) - 37;
      String var13 = var10008;
      var10008 = m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var13, var14);
      Item var42 = Items.LEATHER;
      String var10010 = recoveredText$5();
      int var16 = (-1574282872 + (~var0 & protectionSeed) ^ var0 >>> 3) - 2046554688;
      String var15 = var10010;
      var10010 = m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var15, var16);
      Item var10011 = Items.NETHERITE_INGOT;
      String var10012 = recoveredText$6();
      int var18 = 1148274863 - (-511638673 | var0) ^ var0 >>> 1;
      String var17 = var10012;
      var10012 = m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var17, var18);
      Item var10013 = Items.TURTLE_SCUTE;
      String var10014 = recoveredText$7();
      int var20 = 1148274863 - (-511638673 | var0) ^ var0 >>> 1;
      String var19 = var10014;
      var10014 = m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var19, var20);
      Item var36 = Items.ARMADILLO_SCUTE;
      String var35 = var10014;
      Item var34 = var10013;
      String var33 = var10012;
      Item var32 = var10011;
      String var31 = var10010;
      Item var30 = var42;
      String var29 = var10008;
      Item var28 = var10007;
      String var27 = var10006;
      Item var26 = var10005;
      String var25 = var10004;
      Item var24 = var10003;
      String var23 = var10002;
      Item var22 = var10001;
      String var21 = var10000;
      return Map.of(var21, var22, var23, var24, var25, var26, var27, var28, var29, var30, var31, var32, var33, var34, var35, var36);
   }

   private static String m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(String var0, int var1) {
      String var10000 = recoveredText$8();
      Object[] var3 = new Object[]{var0};
      String var2 = var10000;
      return var2.formatted(var3);
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static void a() {
      e[0] = "/J\u0000q\u0019\u0001!CGy\u001e\u001alB\n8\u0018\u0014tETYA\bwK~S!<4Eae(\u0004py\u001eW; \u0007`iw7\u001f)Uc+B\u0003\bJ@i@^\u000fim,E={uW/:\u0014{\u001cYu):\u0015go-\u0002\u001a\u0012LkL$(\u0015m{^E(4C\u001dI\u0004\u001b8}\u001bE3^\n_M,\u0016";
      e[1] = "\"\u0014\u000e\u0011\\\u001c)\u001b\u001f^!\u0004:\u001c\u0016\u0017";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = "\u0014\u00156*\u00021\u001f\u001a'ee3\n\u0011'.^";
      e[4] = "\f[}4,s\u0012Sg{Og\u0016";
      e[5] = "H/~8W\nC ow6\u0004H+k-";
      e[6] = "5\f:8K\u001a@,17ZU!\":<^\u000fU";
      e[7] = "~\u0001z\u0016Y.~\u0001mJU!dJmTU4c;?\u000e\u0001p";
      e[8] = "<,\"p{{<,5,wt&g52wa!\u0016gh #";
      e[9] = "k25\u000fh\u0016u:/@\n\nr'";
      e[10] = boolean.class;
      f[10] = "java/lang/Boolean";
      e[11] = "tw:%NPtw-yB_n<-gBJiM\u007f8\u0013\r";
      e[12] = "\u0007\u0013\u0002\u0017Xe\u0007\u0013\u0015KTj\u001dX\u0015UT\u007f\u001a)G\u000e\f5";
      e[13] = "\u0018h#:\u001cV.M#:\u000b\n\"B9q\u000b\u0014\"W>\u0000YKs\u0010v";
      e[14] = "}o<:zx}o+fvwg$+xvb`Uy''%7i$udbL;{$\"";
      e[15] = "r?6LnU|6qDiN17<\u0005o@)0bd6\\*>HnVhi0WX_P-\f(jLtZ\u0015_J@Kt U\u00165WU?vT7\nR\u001c[\u00112i&\u0000a\u0012M@&ioH^nH\u0012Y\u0010uNO9]qS|H\u0018Mc2|i6+tsOe\b-xD\nW*{\u0011a\u001er~<uOc|\u0000-OSTv2s@oSj\u001cApj~m\u000e~\u0015bO-\u001e[ps~q*yQp{\\=UP4Sk/B\u0011r\u000bh9B\u0018PWR\u0019Ak7ikmmHPXz\u0015KXVbN\buodQE)UNVNL<nR0\rQ\u0018ql";
      e[16] = "h\u00156r@\u0001h\u0015!.L\u000er^!0L\u001bu/wo\u001fY";
      e[17] = "bS\u001dD \b|[\u0007\u000bG\tm@\nQa\u000f";
      e[18] = "^}_\u0019\u0011\u001dUrNVv\u0005QnH\u001aS\u0014";
      e[19] = ".:4T\u0018% 3s\\\u001f>m2>\u001d\u0013!\u0019:I{#+\u001a\u001aL]3(\u0014\u000eLw:\u00137+)\b\u0018~s\u0007|\\\u001c~\u0011\u001c\\\r+\u0013\u00121l\u0000\u00188\u0011=hm%8)\u0010C{\u0006\u001d\u0017(oM\u0006~(gPZ5z\u0007\u001d\\[E\f.\u0011/a\u001c\u001c\u0010lPZ3\u001aw\u0006na3\u001av\u0011qv\u0003";
      e[20] = ">4Z`\u0001\u0017>4M<\r\u0018$\u007fM\"\r\r#\u000e\u0018vTK";
      e[21] = "W\u0017\bVE\u001dI\u001f\u0012\u0019$\u0018I\u001f\u0011Y\n\u0004";
      e[22] = "m\rf`k[m\rq<gTwFq\"gAp7$v0\u0000";
      e[23] = "o0]y67o0J%:8u{J;:-r\n\u001bnmn";
      e[24] = "L\\Rb\u0000FL\\E>\fIV\u0017E \f\\Qf\u001f\u007f^\u001e";
      e[25] = "b\u001bc\tdxb\u001btUhwxPtKhb\u007f!.\u001f0!";
      e[26] = "PQ2G\u001a\u0015PQ%\u001b\u0016\u001aJ\u001a%\u0005\u0016\u000fMkwYFE\f";
      e[27] = "q\u001a\u0005l\u000f,q\u001a\u00120\u0003#kQ\u0012.\u00036l @u[w";
      e[28] = "i4\u0000y/\u0004g=Gq(\u001f*<\n0\u0003(s\u0014Kx\r]K<k'*,k5\u007fr\bS2\u0016J\u007f?:vfY`s\u0005f\"FB\u000f.J7HS\u0004$Ff[~\u0004$\\\u0015I~'8w0zS\u0007<A&G,\u000b\"U3EU\f\\66FBp2p\u0001dx!\r0\u0004\u0019Y\n\u000ePhkY\u0007";
      e[29] = long.class;
      f[29] = "java/lang/Long";
      e[30] = "\u0014BsY<gMD`\bB|QV`\u0003+\u007f+\u0003`\u0007|!@@1]!\u001b";
      e[31] = "\u0010BWc\u0019\r\u0012@\u0005eh\u0017@&\u0001|\u0013\u001fBD\u0005`\u0005\u0013.\u001dZg\u0007\u001cL\u0019Fq\u000bp\u0010BWc\u0019\r\u0012@\u0005eh";
      e[32] = "@p\u0017\f\f:G+\u0004]02F?\u0015e\u000b4P \u0005\u0007\u000f(F,i";
      e[33] = "\u0016r6?1\u0013S1%\"Q\u001dF4,)=/\u0010qqrax\u00167q*i\u0011I1+$Q";
      e[34] = "st2<\u0019\u0004}|+1y\u001du\u007f+\u0000BO-&Sh\u0001\u0004.d/1\u0007\u0017\u007f\u001a";
      e[35] = "_\u0002x\u007f k]\u0000*yQ\u007f\r\n\u0015;1m\u000e\nw?-{\u0002f*;o&\u0010\rno>pa";
      e[36] = "~V3%i0y\u0004-,\u0007,j 88jK+\r',k)/\u00111 \u0007pp\u00163/etl\u0000?C";
      e[37] = "x\t$/8\u001erJ/#FKq]m\u0004}\u001a)8z7'PqFw)~O\u0016";
      e[38] = "E\u001c{r5`F\u0012q\u000f2*\u00031@^<T\u0012\u000b\\i6fL\u0004`n*H~4eC-ZAQmrmJd4|C1~F\u0015\u007fF\u001cij\u0014;n+{}U}6(m}\\_j\u0012M~/8T+9R\f_e:At\u001cY_\u000e\\J+kl\u0005}j\nYs\fhQ\u0016?0\u0011LN(\u0000?,kB\u0000on3<\u0012mkh8<R\fz`-b/R;1gwD\u0016o`1\u0006";
      e[39] = ">6\u001dU\u0016`#!\nL\u007f[\u0018+<|\u001eb30PwB0\"\u00132i@P\u00054\tV\u001a1a\u0013\n_\u000e1\u0005\u0013WM6R-\r=\u0010\u0000P\u0015\u001e\u0004F\u0002m\u001em\u0007\u00111d\u00124\"W3s\u0005<0q'r\u0003\u0003\\g;l\u001cl\u000fW\rg`\u0010\np/O2j<v?b\u0016\u0014\u001d\u0014?y<\u001f--\u001cf7>\u0011\u0013@ta!m\u0014\u001ekbi\u0006WO1?S";
      e[40] = "Kp=e\tIIrocxS\u001b\u0014kz\u0003[\u0019vof\u0015Wu/0a\u0017X\u0017+,w\u001b4Nt+u\u0014VJh=yx\n\u0011y/k\u0005\b\u0013+)\u001a";
      e[41] = "i|\u001a| 2k~HzQ(9\u0018Lc* ;zH\u007f<,W#\u0017x>#5'\u000bn2Olx\fl=-hd\u001a`Qt7c\u0018o3p+u\u0014\u0003j/,w\u001ban3:{w8148t\u0015<-\"4\u0018Ig<0&eKen6W";
      e[42] = "\n\u0004\u001adxk[\u001bM4\u0015aW\u0003\u0017nyS\u0007OI8)\u0004U\u0001\u0015ciaF\u0010\u0019`\u0015?Z\u0004\u0018ew;F\u0012\u0014\t";
      e[43] = "YuyQ.\u001bH}l\u000fS\u001bN\u007fl\u0002/\u001dH\u0012}T-\u0013\u000e|z\u000f>B2";
      e[44] = "r|+\u0013Ij5$,\t;a%f=\f@vH!1\u0014\u0005!#b`NX\u001bqy2H\u0001p2(h\u0015;";
      e[45] = "\u000f?h=8\fV9{lF\u0015];zf*'\rv <FA@%$b*\u001e^yj\u0001";
      e[46] = "CjdS|s@dn.{9\u0005w&\u0013tOJ$U_CzVB[M^yEdM\u0014Pw@rXJbzygevnK\u0012a^TlPYwfBe.lbG\u001e[,`qcw@dM#!uB(GB{P~IUy`\u0010|l\u0010K#\u0011\\hbFODoxRF[`X_IK\u001f\u0017\u007fw\u0017!tT.-J\u001b%Sg%BdeEt+)";
      e[47] = "oH9CPym[oDm,hF,yWv4\u0012TC\u0001}d\u0013jK]|i#";
      e[48] = "o'T\u0010@)/1G\u001e+1;Z\u0016@P998\u0012\\F5UaM[D:7eQMHVn:VOG4j&@C+m5!BLIi)7N \u00106.5AB\u0014*89-\u001bK-:6O\u001fW;6Z\u0016@P998\u0012\\F5UaM[D:7eQMHVn:VOG4j&@C+m5!BLIi)7N \u00106.5AB\u0014*89-\u001bK-:6O\u001fW;6Z\u0016@P998\u0012\\F5UaM[D:7eQMHVn:VOG4j&@C+m5!BLIi)7N \u0011+,jF_Q=?d-";
      e[49] = "o\n3F^kb\u0014jY9ig5.LXson-\bTnn\u00012GI\u0015";
      e[50] = "\u0010:\u0016EO3Wb\u0011_=8G \u0000ZF/`/\u0011MFB\u0013?\u000f\u001e\u0007)PnUC={K<S\u001aV8\u001af\u000e ";
      e[51] = "!7<R+[)6>^[Udb@M\u001fI,7C]!M*~0o%\u0001!)ig;Oy7\u007f\u000fgn\u0017\u0012r\f\u0019My\u0003o\f\u001cM,>Bn2}+\u0002mW\u0001Q8*fu#T#sol8I-3M\b&_v~{J:mw\b8k\"[3\u0017BT\u001cZu4Mf'h)r071\u000b-!xZkR9*\u0000";
      e[52] = "U/;yaK]s:tQ\u0010U?au=\"\u0004~0(luVxnt?\u000eQ*p}Q";
      e[53] = "pM5P\u0005d0[&^nt'LL[\u000e`%\\._\u0012v)0w\u0000\u0015t&Rs\u001c\u0003xJ";
      e[54] = "\u001aM5*p]CK&{\u000eDHI'qbv\u001e\u000f|,6!\u001cT%(4J_\u0005\u007fu\u000e\u0018DWy,e[\u0015\r$\u0016";
      e[55] = "\u007fuLy\u00069 s\u0016w>5/v\u0011zR\u0007\u007f6J->i#hO'U*r2\u0012\u001d\u000e+/g\u001cr_4x7q";
      e[56] = "\u0004\u001bL\u0013t\u001aU\u0004\u001bC\u0019\u0010Y\u001cA\u0019u\"\u000fY\u001cA%uVZJ\u0019u\bN\r\u001d\u0018\u0019J\u000f^\u0011\u000fr\u000e[\u000fG~";
      e[57] = "?d\u001a|\u001cq<j\u0010\u0001\u001b;yY\u0002f0t\u001f+\u000f<@/-D\u0002{\u001ce(J(8\u0004q>g.o\u000e}hi\"F\u0015|1,<|Gjjx\u001bj\u0004u\u0005k\u0001oN(>W\u0013<$K\u001eK\u001cgFNl,\u0001=>-%k\nb\f^hH\u0019|\u0004h\u001c(\bB>-\n*PC\u001d+\u0017Ya~@z.{\u000ea\u000fgU,\u0000c@->oQ9\u001d\u0017*+\fz\u0010x5d\u0011\u0001";
      e[58] = "on'\u0016A\u0019h54G}\u0017m*\u001f\u0012\r\u000b\u0004nbAM\u0006o*6\u0010\u001bw";
      e[59] = "%Fn-n1|@}|\u00103sZa|kM+P{r/=$Gnh\u0010";
      e[60] = "a\u0012\u00106]\u0013c\u0010B0,\t1vF)W\u00013\u0014B5A\r_M\u001d2C\u0002=I\u0001$Ond\u0016\u0006&@\f`\n\u0010*,U?\r\u0012%NQ#\u001b\u001eI\u0012\n2\t\f4\u0010\b`\u000f}";
      e[61] = "0.u^},a1\"\u000e\u0010&m)xT|\u0014=j(\t.Co+zYl&|:vZ\u0010|;k(B{8o:~3";
      e[62] = "1sn)86.<sR8>4(j.*4\"M?9g$2\"y5l+N2=?-7!-r\"V";
      e[63] = "}\u0014^\u001c k\u007f\u0012T]\u0019e=Bz-HkCS@1\u007faq\rO\rx}_?\u007f\bUzM\u0000\u001a\u0000d:]%\u007f\u0011Ufi\u0007^\u0012PK~+_Vx|l<\u001e\u0010 \u007fz<\u00172|EZ?dUB|.\u0013G2smV5W4IYK\u000b`\u0006zRj+A4e[\u007f\u0010]R&F[\u000fcms;t\u0001^\u0000)b`\n&]bm|\u0003I\f}:,n\u001f\f{>+\u0005\\]!c\u0011";
      e[64] = ".jjsnV&kh\u007f\u001eXk?j)wv8M\u0007Ib\u007f#K?M\\y\u001eT--`ZzI2}dd\u0003X\u001fps\u0005\u0003B3t&\u0003\u0003ig+rS,M\b+]~>/\b.lc,w2[#_7}9Uoa<)j\\%}\u000b#\u001f|P\u0004?ViU#EzU)*'v}h\u0017\u0016'\\%-l}d\r\u007fpV";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "chain";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "diamond";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "gold";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "iron";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "leather";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "netherite";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "turtle";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "wolf";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "minecraft:repairs_%s_armor";
   }

   static {
      String[] var47 = new String[]{
         "\u0004\u00e1.\u001d\u0005\u0018\u00ceY\u00e0\u00bb\u0094o\u00deE\u00cc\u0097\u00ae\u0091\u00ed\u00f5c\u00c2\u00aax\u0006\u00bd",
         "<}P\u000e\u0095\u00d6\u0012\u0092c",
         "\u0092\u0007\u00b5\u0006",
         "\u00a1\u00fe\u001f\u008d",
         "\u00f7\u00ec\u000by",
         "\u00ef\u009a}\u00ee\u008aBF",
         "\u0080\u00e5~\u00b0\u00ec",
         "\u001eGJ\u00c1k\u0096\u008b",
         "&\u00eaL\u00f2\u00d9\u00c1"
      };
      a = var47;
      String[] var48 = new String[9];
      b = var48;
      long[] var49 = new long[]{
         -7085891399429452168L,
         -3238064979385417769L,
         -4915554132554074596L,
         -5183302970904465517L,
         -2697060885973026931L,
         1785820909343888276L,
         4738569765803742409L,
         -1405484524351194982L,
         2946708294225038518L,
         6931137664449670515L,
         5893873272818067811L,
         2635746171416179628L,
         -277792728215921741L,
         -2107244566848558563L,
         -6291908862120448414L,
         5024399165726153459L,
         -2456422616496595041L,
         -6672765890269006826L,
         3417845038227247060L,
         -3888026012319195775L,
         -8265303931515308911L,
         -4367556030460968931L,
         -431216555579522526L,
         4265377617670378049L,
         457183421844065263L,
         8200355986188628841L,
         5400691617260182191L,
         9164627092829593776L,
         -7433458544943764120L,
         1005876709683579306L,
         8546640122684241310L,
         -5267301481006095862L,
         -5012766845958684067L,
         5423952430639885076L,
         -2306088639202353211L,
         -7637335463063533393L,
         -1116023084215547956L,
         6967081203997901380L,
         9170496700693077814L,
         298484614617237695L,
         -7492411673378678390L,
         -3631134274145318204L,
         345498975698982508L,
         5361752372406412654L,
         6743054481552271474L,
         -782865204813376085L,
         -6907822444666770431L,
         -7820798981503455880L,
         7142242200810701103L,
         -8652300687262275437L,
         3383126232369371637L,
         -3341081741140570432L,
         -2443970346683753296L,
         -3512553823706349092L,
         5999381854226786100L,
         2124279961575983733L,
         -779038758993592228L,
         8808026282992306938L,
         -3773917840491930470L,
         2894415877976397857L,
         1509369059669115457L,
         -8155353488751692506L,
         6505011526662593116L,
         7170897310970257604L,
         -2135994258855677300L,
         -3398346442118471651L,
         2808063076072177871L,
         -174675560334370306L,
         -8229335238346759434L,
         -3808238645695679574L,
         -2255120750637394074L,
         1731710945198600074L
      };
      c = var49;
      Integer[] var50 = new Integer[72];
      d = var50;
      Object[] var51 = new Object[]{
         "/J\u0000q\u0019\u0001!CGy\u001e\u001alB\n8\u0018\u0014tETYA\bwK~S!<4Eae(\u0004py\u001eW; \u0007`iw7\u001f)Uc+B\u0003\bJ@i@^\u000fim,E={uW/:\u0014{\u001cYu):\u0015go-\u0002\u001a\u0012LkL$(\u0015m{^E(4C\u001dI\u0004\u001b8}\u001bE3^\n_M,\u0016",
         "\"\u0014\u000e\u0011\\\u001c)\u001b\u001f^!\u0004:\u001c\u0016\u0017",
         int.class,
         "\u0014\u00156*\u00021\u001f\u001a'ee3\n\u0011'.^",
         "\f[}4,s\u0012Sg{Og\u0016",
         "H/~8W\nC ow6\u0004H+k-",
         "5\f:8K\u001a@,17ZU!\":<^\u000fU",
         "~\u0001z\u0016Y.~\u0001mJU!dJmTU4c;?\u000e\u0001p",
         "<,\"p{{<,5,wt&g52wa!\u0016gh #",
         "k25\u000fh\u0016u:/@\n\nr'",
         boolean.class,
         "tw:%NPtw-yB_n<-gBJiM\u007f8\u0013\r",
         "\u0007\u0013\u0002\u0017Xe\u0007\u0013\u0015KTj\u001dX\u0015UT\u007f\u001a)G\u000e\f5",
         "\u0018h#:\u001cV.M#:\u000b\n\"B9q\u000b\u0014\"W>\u0000YKs\u0010v",
         "}o<:zx}o+fvwg$+xvb`Uy''%7i$udbL;{$\"",
         "r?6LnU|6qDiN17<\u0005o@)0bd6\\*>HnVhi0WX_P-\f(jLtZ\u0015_J@Kt U\u00165WU?vT7\nR\u001c[\u00112i&\u0000a\u0012M@&ioH^nH\u0012Y\u0010uNO9]qS|H\u0018Mc2|i6+tsOe\b-xD\nW*{\u0011a\u001er~<uOc|\u0000-OSTv2s@oSj\u001cApj~m\u000e~\u0015bO-\u001e[ps~q*yQp{\\=UP4Sk/B\u0011r\u000bh9B\u0018PWR\u0019Ak7ikmmHPXz\u0015KXVbN\buodQE)UNVNL<nR0\rQ\u0018ql",
         "h\u00156r@\u0001h\u0015!.L\u000er^!0L\u001bu/wo\u001fY",
         "bS\u001dD \b|[\u0007\u000bG\tm@\nQa\u000f",
         "^}_\u0019\u0011\u001dUrNVv\u0005QnH\u001aS\u0014",
         ".:4T\u0018% 3s\\\u001f>m2>\u001d\u0013!\u0019:I{#+\u001a\u001aL]3(\u0014\u000eLw:\u00137+)\b\u0018~s\u0007|\\\u001c~\u0011\u001c\\\r+\u0013\u00121l\u0000\u00188\u0011=hm%8)\u0010C{\u0006\u001d\u0017(oM\u0006~(gPZ5z\u0007\u001d\\[E\f.\u0011/a\u001c\u001c\u0010lPZ3\u001aw\u0006na3\u001av\u0011qv\u0003",
         ">4Z`\u0001\u0017>4M<\r\u0018$\u007fM\"\r\r#\u000e\u0018vTK",
         "W\u0017\bVE\u001dI\u001f\u0012\u0019$\u0018I\u001f\u0011Y\n\u0004",
         "m\rf`k[m\rq<gTwFq\"gAp7$v0\u0000",
         "o0]y67o0J%:8u{J;:-r\n\u001bnmn",
         "L\\Rb\u0000FL\\E>\fIV\u0017E \f\\Qf\u001f\u007f^\u001e",
         "b\u001bc\tdxb\u001btUhwxPtKhb\u007f!.\u001f0!",
         "PQ2G\u001a\u0015PQ%\u001b\u0016\u001aJ\u001a%\u0005\u0016\u000fMkwYFE\f",
         "q\u001a\u0005l\u000f,q\u001a\u00120\u0003#kQ\u0012.\u00036l @u[w",
         "i4\u0000y/\u0004g=Gq(\u001f*<\n0\u0003(s\u0014Kx\r]K<k'*,k5\u007fr\bS2\u0016J\u007f?:vfY`s\u0005f\"FB\u000f.J7HS\u0004$Ff[~\u0004$\\\u0015I~'8w0zS\u0007<A&G,\u000b\"U3EU\f\\66FBp2p\u0001dx!\r0\u0004\u0019Y\n\u000ePhkY\u0007",
         long.class,
         "\u0014BsY<gMD`\bB|QV`\u0003+\u007f+\u0003`\u0007|!@@1]!\u001b",
         "\u0010BWc\u0019\r\u0012@\u0005eh\u0017@&\u0001|\u0013\u001fBD\u0005`\u0005\u0013.\u001dZg\u0007\u001cL\u0019Fq\u000bp\u0010BWc\u0019\r\u0012@\u0005eh",
         "@p\u0017\f\f:G+\u0004]02F?\u0015e\u000b4P \u0005\u0007\u000f(F,i",
         "\u0016r6?1\u0013S1%\"Q\u001dF4,)=/\u0010qqrax\u00167q*i\u0011I1+$Q",
         "st2<\u0019\u0004}|+1y\u001du\u007f+\u0000BO-&Sh\u0001\u0004.d/1\u0007\u0017\u007f\u001a",
         "_\u0002x\u007f k]\u0000*yQ\u007f\r\n\u0015;1m\u000e\nw?-{\u0002f*;o&\u0010\rno>pa",
         "~V3%i0y\u0004-,\u0007,j 88jK+\r',k)/\u00111 \u0007pp\u00163/etl\u0000?C",
         "x\t$/8\u001erJ/#FKq]m\u0004}\u001a)8z7'PqFw)~O\u0016",
         "E\u001c{r5`F\u0012q\u000f2*\u00031@^<T\u0012\u000b\\i6fL\u0004`n*H~4eC-ZAQmrmJd4|C1~F\u0015\u007fF\u001cij\u0014;n+{}U}6(m}\\_j\u0012M~/8T+9R\f_e:At\u001cY_\u000e\\J+kl\u0005}j\nYs\fhQ\u0016?0\u0011LN(\u0000?,kB\u0000on3<\u0012mkh8<R\fz`-b/R;1gwD\u0016o`1\u0006",
         ">6\u001dU\u0016`#!\nL\u007f[\u0018+<|\u001eb30PwB0\"\u00132i@P\u00054\tV\u001a1a\u0013\n_\u000e1\u0005\u0013WM6R-\r=\u0010\u0000P\u0015\u001e\u0004F\u0002m\u001em\u0007\u00111d\u00124\"W3s\u0005<0q'r\u0003\u0003\\g;l\u001cl\u000fW\rg`\u0010\np/O2j<v?b\u0016\u0014\u001d\u0014?y<\u001f--\u001cf7>\u0011\u0013@ta!m\u0014\u001ekbi\u0006WO1?S",
         "Kp=e\tIIrocxS\u001b\u0014kz\u0003[\u0019vof\u0015Wu/0a\u0017X\u0017+,w\u001b4Nt+u\u0014VJh=yx\n\u0011y/k\u0005\b\u0013+)\u001a",
         "i|\u001a| 2k~HzQ(9\u0018Lc* ;zH\u007f<,W#\u0017x>#5'\u000bn2Olx\fl=-hd\u001a`Qt7c\u0018o3p+u\u0014\u0003j/,w\u001ban3:{w8148t\u0015<-\"4\u0018Ig<0&eKen6W",
         "\n\u0004\u001adxk[\u001bM4\u0015aW\u0003\u0017nyS\u0007OI8)\u0004U\u0001\u0015ciaF\u0010\u0019`\u0015?Z\u0004\u0018ew;F\u0012\u0014\t",
         "YuyQ.\u001bH}l\u000fS\u001bN\u007fl\u0002/\u001dH\u0012}T-\u0013\u000e|z\u000f>B2",
         "r|+\u0013Ij5$,\t;a%f=\f@vH!1\u0014\u0005!#b`NX\u001bqy2H\u0001p2(h\u0015;",
         "\u000f?h=8\fV9{lF\u0015];zf*'\rv <FA@%$b*\u001e^yj\u0001",
         "CjdS|s@dn.{9\u0005w&\u0013tOJ$U_CzVB[M^yEdM\u0014Pw@rXJbzygevnK\u0012a^TlPYwfBe.lbG\u001e[,`qcw@dM#!uB(GB{P~IUy`\u0010|l\u0010K#\u0011\\hbFODoxRF[`X_IK\u001f\u0017\u007fw\u0017!tT.-J\u001b%Sg%BdeEt+)",
         "oH9CPym[oDm,hF,yWv4\u0012TC\u0001}d\u0013jK]|i#",
         "o'T\u0010@)/1G\u001e+1;Z\u0016@P998\u0012\\F5UaM[D:7eQMHVn:VOG4j&@C+m5!BLIi)7N \u00106.5AB\u0014*89-\u001bK-:6O\u001fW;6Z\u0016@P998\u0012\\F5UaM[D:7eQMHVn:VOG4j&@C+m5!BLIi)7N \u00106.5AB\u0014*89-\u001bK-:6O\u001fW;6Z\u0016@P998\u0012\\F5UaM[D:7eQMHVn:VOG4j&@C+m5!BLIi)7N \u0011+,jF_Q=?d-",
         "o\n3F^kb\u0014jY9ig5.LXson-\bTnn\u00012GI\u0015",
         "\u0010:\u0016EO3Wb\u0011_=8G \u0000ZF/`/\u0011MFB\u0013?\u000f\u001e\u0007)PnUC={K<S\u001aV8\u001af\u000e ",
         "!7<R+[)6>^[Udb@M\u001fI,7C]!M*~0o%\u0001!)ig;Oy7\u007f\u000fgn\u0017\u0012r\f\u0019My\u0003o\f\u001cM,>Bn2}+\u0002mW\u0001Q8*fu#T#sol8I-3M\b&_v~{J:mw\b8k\"[3\u0017BT\u001cZu4Mf'h)r071\u000b-!xZkR9*\u0000",
         "U/;yaK]s:tQ\u0010U?au=\"\u0004~0(luVxnt?\u000eQ*p}Q",
         "pM5P\u0005d0[&^nt'LL[\u000e`%\\._\u0012v)0w\u0000\u0015t&Rs\u001c\u0003xJ",
         "\u001aM5*p]CK&{\u000eDHI'qbv\u001e\u000f|,6!\u001cT%(4J_\u0005\u007fu\u000e\u0018DWy,e[\u0015\r$\u0016",
         "\u007fuLy\u00069 s\u0016w>5/v\u0011zR\u0007\u007f6J->i#hO'U*r2\u0012\u001d\u000e+/g\u001cr_4x7q",
         "\u0004\u001bL\u0013t\u001aU\u0004\u001bC\u0019\u0010Y\u001cA\u0019u\"\u000fY\u001cA%uVZJ\u0019u\bN\r\u001d\u0018\u0019J\u000f^\u0011\u000fr\u000e[\u000fG~",
         "?d\u001a|\u001cq<j\u0010\u0001\u001b;yY\u0002f0t\u001f+\u000f<@/-D\u0002{\u001ce(J(8\u0004q>g.o\u000e}hi\"F\u0015|1,<|Gjjx\u001bj\u0004u\u0005k\u0001oN(>W\u0013<$K\u001eK\u001cgFNl,\u0001=>-%k\nb\f^hH\u0019|\u0004h\u001c(\bB>-\n*PC\u001d+\u0017Ya~@z.{\u000ea\u000fgU,\u0000c@->oQ9\u001d\u0017*+\fz\u0010x5d\u0011\u0001",
         "on'\u0016A\u0019h54G}\u0017m*\u001f\u0012\r\u000b\u0004nbAM\u0006o*6\u0010\u001bw",
         "%Fn-n1|@}|\u00103sZa|kM+P{r/=$Gnh\u0010",
         "a\u0012\u00106]\u0013c\u0010B0,\t1vF)W\u00013\u0014B5A\r_M\u001d2C\u0002=I\u0001$Ond\u0016\u0006&@\f`\n\u0010*,U?\r\u0012%NQ#\u001b\u001eI\u0012\n2\t\f4\u0010\b`\u000f}",
         "0.u^},a1\"\u000e\u0010&m)xT|\u0014=j(\t.Co+zYl&|:vZ\u0010|;k(B{8o:~3",
         "1sn)86.<sR8>4(j.*4\"M?9g$2\"y5l+N2=?-7!-r\"V",
         "}\u0014^\u001c k\u007f\u0012T]\u0019e=Bz-HkCS@1\u007faq\rO\rx}_?\u007f\bUzM\u0000\u001a\u0000d:]%\u007f\u0011Ufi\u0007^\u0012PK~+_Vx|l<\u001e\u0010 \u007fz<\u00172|EZ?dUB|.\u0013G2smV5W4IYK\u000b`\u0006zRj+A4e[\u007f\u0010]R&F[\u000fcms;t\u0001^\u0000)b`\n&]bm|\u0003I\f}:,n\u001f\f{>+\u0005\\]!c\u0011",
         ".jjsnV&kh\u007f\u001eXk?j)wv8M\u0007Ib\u007f#K?M\\y\u001eT--`ZzI2}dd\u0003X\u001fps\u0005\u0003B3t&\u0003\u0003ig+rS,M\b+]~>/\b.lc,w2[#_7}9Uoa<)j\\%}\u000b#\u001f|P\u0004?ViU#EzU)*'v}h\u0017\u0016'\\%-l}d\r\u007fpV"
      };
      e = var51;
      String[] var52 = new String[65];
      var52[2] = "java/lang/Integer";
      var52[10] = "java/lang/Boolean";
      var52[29] = "java/lang/Long";
      f = var52;
      long[] var53 = new long[]{7274989268415299563L, 72462L, -56847L, -56848L, 72462L};
      long[] var0 = var53;
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(7274989268415299563L);
      int var25 = 1621620543;
      m$$tAfeRjLFYun4o9aLkm954zCxCG4zAgCPQguIIcRQexKmHTfAzGy9gRCkgQuvLqIU0x1vKoDQZnDwbhJVohgqbexAiC3nckrbk = m$$d15bRk7ByUgwQLkHddwZ2FjaaOltgXtrPxV3rIrzMxdqds3MqP8M1AbtQVyl06ST5fQlvhTtjw6jq1X47JuCUXbyesULFNBhX(
         var25
      );
      MioType1238.MioType1240 var10000 = new MioType1238.MioType1240(Enchantments.PROTECTION, 4);
      MioType1238.MioType1240 var10001 = new MioType1238.MioType1240(Enchantments.UNBREAKING, 3);
      MioType1238.MioType1240 var28 = new MioType1238.MioType1240(Enchantments.MENDING, 1);
      MioType1238.MioType1240 var27 = var10001;
      MioType1238.MioType1240 var26 = var10000;
      m$$DQKaaG5YTxB8icR4n99SBEChaNPKnlrKTesHQzErUrKru1EjeDem1xKDLEqe4OZi2eALkP3KA90uBvCkg9UO23iyMDtHV9KMg = List.of(var26, var27, var28);
      var10000 = new MioType1238.MioType1240(Enchantments.PROTECTION, 4);
      var10001 = new MioType1238.MioType1240(Enchantments.UNBREAKING, 3);
      MioType1238.MioType1240 var31 = new MioType1238.MioType1240(Enchantments.MENDING, 1);
      MioType1238.MioType1240 var30 = var10001;
      MioType1238.MioType1240 var29 = var10000;
      m$$oU6rW46BilUwU9lCzWtCLANi7QjCwv2E9Xdeg2PGSdPg3kkI7V0YNHarEoSKhfjXBa5XVgTnxWnM8PJwDESVtawDKjYQSzDA3 = List.of(var29, var30, var31);
      var10000 = new MioType1238.MioType1240(Enchantments.BLAST_PROTECTION, 4);
      var10001 = new MioType1238.MioType1240(Enchantments.UNBREAKING, 3);
      MioType1238.MioType1240 var34 = new MioType1238.MioType1240(Enchantments.MENDING, 1);
      MioType1238.MioType1240 var33 = var10001;
      MioType1238.MioType1240 var32 = var10000;
      m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm = List.of(var32, var33, var34);
      var10000 = new MioType1238.MioType1240(Enchantments.PROTECTION, 4);
      var10001 = new MioType1238.MioType1240(Enchantments.UNBREAKING, 3);
      MioType1238.MioType1240 var10002 = new MioType1238.MioType1240(Enchantments.MENDING, 1);
      MioType1238.MioType1240 var38 = new MioType1238.MioType1240(Enchantments.FEATHER_FALLING, 4);
      MioType1238.MioType1240 var37 = var10002;
      MioType1238.MioType1240 var36 = var10001;
      MioType1238.MioType1240 var35 = var10000;
      m$$e86hdpSFSBIvK6HlLZmZisERXLlAULepRuF8aP9FmS4VajSQB7HDpPfpaU0ABHIpVlRVqQ7YrodYTF3hXFZdoJaINV0AAnVO2 = List.of(var35, var36, var37, var38);
      var10000 = new MioType1238.MioType1240(Enchantments.UNBREAKING, 3);
      MioType1238.MioType1240 var40 = new MioType1238.MioType1240(Enchantments.MENDING, 1);
      MioType1238.MioType1240 var39 = var10000;
      m$$HisUnejRcK4V042GBMyJK069XegM6QWTm1MsG4i880E55A5OETWwZkBjpNTKwCvn4tyNx9839qYK9zXUURuisH5qzTnh2lyIt = List.of(var39, var40);
      var10000 = new MioType1238.MioType1240(Enchantments.SHARPNESS, 5);
      var10001 = new MioType1238.MioType1240(Enchantments.FIRE_ASPECT, 2);
      var10002 = new MioType1238.MioType1240(Enchantments.KNOCKBACK, ((int)(var0[4] - 7806L - 64656L) & 65535) << 16 | (int)(var0[3] - 7806L + 64656L) & 65535);
      MioType1238.MioType1240 var10003 = new MioType1238.MioType1240(Enchantments.SWEEPING_EDGE, 3);
      MioType1238.MioType1240 var10004 = new MioType1238.MioType1240(
         Enchantments.UNBREAKING, ((int)(var0[1] - 7806L - 64656L) & 65535) << 16 | (int)(var0[2] - 7806L + 64656L) & 65535
      );
      MioType1238.MioType1240 var46 = new MioType1238.MioType1240(Enchantments.MENDING, 1);
      MioType1238.MioType1240 var45 = var10004;
      MioType1238.MioType1240 var44 = var10003;
      MioType1238.MioType1240 var43 = var10002;
      MioType1238.MioType1240 var42 = var10001;
      MioType1238.MioType1240 var41 = var10000;
      m$$f7WdYweqfYNY6F8xWxON85AzRbMIM6F3YeajNckb0j4JFDvKhebCRxLzIXn6bS3ERcBxcGtdDLX1tyu72uQfj1EarVLlSUszK = List.of(var41, var42, var43, var44, var45, var46);
   }

   private record MioType1240(RegistryKey a, int b) {
   }
}
