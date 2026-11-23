package me.mioclient;

import java.util.Iterator;
import java.util.List;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.AttributeModifiersComponent.Entry;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;
import net.minecraft.registry.entry.RegistryEntry;

public final class MioType1749 {
   private MioType1749() {
   }

   public static Entry m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      RegistryEntry var0, AttributeModifiersComponent var1
   ) {
      AttributeModifiersComponent var2 = var1;
      List var4 = var2.modifiers();
      RegistryEntry var3 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   public static Entry m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(RegistryEntry var0, List var1) {
      List var4 = var1;
      Iterator var2 = var4.iterator();

      Entry var3;
      Entry var7;
      do {
         Iterator var5 = var2;
         if (!var5.hasNext()) {
            return null;
         }

         Iterator var6 = var2;
         var3 = (Entry)var6.next();
         var7 = var3;
      } while (var7.attribute() != var0);

      return var3;
   }

   public static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      RegistryEntry var0, double var1, AttributeModifiersComponent var3
   ) {
      AttributeModifiersComponent var4 = var3;
      List var8 = var4.modifiers();
      double var6 = var1;
      RegistryEntry var5 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var8);
   }

   public static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      RegistryEntry var0, double var1, List var3
   ) {
      double var4 = var1;
      List var8 = var3;
      Iterator var6 = var8.iterator();

      while (true) {
         Iterator var9 = var6;
         if (!var9.hasNext()) {
            return var4;
         }

         Iterator var10 = var6;
         Entry var7 = (Entry)var10.next();
         Entry var11 = var7;
         if (var11.attribute() == var0) {
            Entry var12 = var7;
            EntityAttributeModifier var17 = var12.modifier();
            double var15 = var4;
            double var13 = var1;
            var4 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var15, var17);
         }
      }
   }

   private static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var0, double var2, EntityAttributeModifier var4
   ) {
      int[] var10000 = MioTypeEnumSwitches14.m$$y51CWUTIXBao1QHPJsdnS6lLQb2ROvA1SOfCEXxWdvNCEPNDOQmPLNEZdwYwLBMvLUvhTMfo6kbgFGDrydB2gG816vpYmN2EQ;
      EntityAttributeModifier var7 = var4;
      Operation var8 = var7.operation();
      double var12;
      switch (var10000[((Enum)var8).ordinal()]) {
         case 1:
            EntityAttributeModifier var9 = var4;
            var12 = var9.value();
            break;
         case 2:
            EntityAttributeModifier var10 = var4;
            var12 = var10.value() * var0;
            break;
         case 3:
            EntityAttributeModifier var11 = var4;
            var12 = var11.value() * var2;
            break;
         default:
            throw new MatchException(null, null);
      }

      double var5 = var12;
      return var2 + var5;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }
}
