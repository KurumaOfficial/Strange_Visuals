package me.mioclient;

import java.util.Collection;
import java.util.Collections;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;

public class MioType0713 implements MioContract1524 {
   @Override
   public Collection m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(String var1) {
      DefaultedRegistry var3 = Registries.BLOCK;
      MioContract1524 var10000 = MioContract1524.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         (Registry)var3
      );
      String var5 = var1;
      MioContract1524 var4 = var10000;
      Collection var2 = var4.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var5);
      Collection var6 = var2;
      if (!var6.isEmpty()) {
         Collection var7 = var2;
         Stream var11 = var7.stream();
         Function<MioType0458, MioType0458> lambdaLocal9 = var0 -> {
            int var2x = -2025440148;
            MioType0458 var1x = var0;
            String var10002 = var1x.m$$eLdRobYVUfMv4Y93qgorZyyT10FhoBNAOsbeQXToFhShfqWqaXaffNCTX1h8UNzZIcrsFIJp4wOanqyBvT1F8amdhcH1y0M9w(var2x);
            MioType0458 var3x = var0;
            Block var4x = (Block)var3x.b();
            return new MioType0458(var10002, var4x.asItem());
         };
         Stream var8 = var11;
         Stream var10 = var8.map(lambdaLocal9);
         return var10.toList();
      } else {
         return Collections.emptyList();
      }
   }

   @Override
   public Collection m$$CmNr54TCRXvmRkTf0g2q1yNrR3tI4AkpqtkRYSpQiCZS7FSEpvG4OK84y1Y0CwZHP153WvvqbDNSnj5Y10Dk6X3kd8KP3dqcc() {
      DefaultedRegistry var1 = Registries.BLOCK;
      MioContract1524 var2 = MioContract1524.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         (Registry)var1
      );
      return var2.m$$CmNr54TCRXvmRkTf0g2q1yNrR3tI4AkpqtkRYSpQiCZS7FSEpvG4OK84y1Y0CwZHP153WvvqbDNSnj5Y10Dk6X3kd8KP3dqcc();
   }

   @Override
   public Identifier m$$NaoznRS7xuAPytXTfBuYp2QGWk1labziLB1VPlEyYaVF5AI8z7YBFUy8MyY8aPt6uqEohb6E1bxGSCTZGAWZkxgn4xR3yHv3R() {
      RegistryKey var1 = RegistryKeys.ITEM;
      return var1.getValue();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
