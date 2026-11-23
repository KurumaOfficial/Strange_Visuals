package me.mioclient;

import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;

public interface MioContract1508 {
   Entity mio$getEntity();

   void mio$setEntity(Entity var1);

   static Entity m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(EntityRenderState var0) {
      MioContract1508 var1 = (MioContract1508)var0;
      return var1.mio$getEntity();
   }

   static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(EntityRenderState var0, Entity var1) {
      MioContract1508 var10000 = (MioContract1508)var0;
      Entity var3 = var1;
      MioContract1508 var2 = var10000;
      var2.mio$setEntity(var3);
   }
}
