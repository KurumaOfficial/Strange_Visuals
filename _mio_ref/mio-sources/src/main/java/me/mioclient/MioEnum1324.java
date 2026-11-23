package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.enums.BedPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.state.State;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

enum MioEnum1324 implements MioContract1193 {
   WHITELIST("WhiteList") {
      @Override
      public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         BlockPos var1, Block var2, NukerModule var3
      ) {
         MioType0042 var4 = var3.m$$R8YhaLkcLfvb6vWeHWlTHKOLVySWDl6piVPaDJ9nklYeMq2GrBCL1l2YsQ3HaHB3v2aulWRhr9c6NDMi1kHC8Zn6IEwMDVPJX;
         Set var10000 = (Set)var4.getValue();
         Block var6 = var2;
         Set var5 = var10000;
         return var5.contains(var6);
      }
   },
   BLACKLIST("BlackList") {
      @Override
      public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         BlockPos var1, Block var2, NukerModule var3
      ) {
         NukerModule var7 = var3;
         Block var6 = var2;
         BlockPos var5 = var1;
         MioEnum1324 var4 = MioEnum1324.WHITELIST;
         return !var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var7);
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   },
   SHULKERS("Shulkers") {
      @Override
      public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         BlockPos var1, Block var2, NukerModule var3
      ) {
         if (!(var2 instanceof ShulkerBoxBlock)) {
            return false;
         }

         MioType0042 var6 = var3.m$$iqi4xPSEYNpQkheB0xfqrZo5DmwgYKuUTcbTCD0zULH5zRxQTQ7DzgHlgDdzovvLBr7pYoyUT6wowDds3509ZKGqpUCZkhIck;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7) {
            ClientWorld var8 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            List var9 = var8.getPlayers();
            Iterator var4 = var9.iterator();

            while (true) {
               Iterator var10 = var4;
               if (!var10.hasNext()) {
                  return false;
               }

               Iterator var11 = var4;
               AbstractClientPlayerEntity var5 = (AbstractClientPlayerEntity)var11.next();
               AbstractClientPlayerEntity var12 = var5;
               if (!MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var12)) {
                  AbstractClientPlayerEntity var14 = var5;
                  MioType0973 var13 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                  if (!var13.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var14)) {
                     AbstractClientPlayerEntity var15 = var5;
                     Vec3d var10000 = ((Entity)var15).getEyePos();
                     BlockPos var16 = var1;
                     Vec3d var18 = var16.toCenterPos();
                     Vec3d var17 = var10000;
                     if (!(var17.distanceTo(var18) > 6.5)) {
                        return true;
                     }
                  }
               }
            }
         } else {
            return true;
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   },
   BEDS("Bed") {
      @Override
      public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         BlockPos var1, Block var2, NukerModule var3
      ) {
         if (var2 instanceof BedBlock) {
            BlockPos var5 = var1;
            ClientWorld var4 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var10000 = ((World)var4).getBlockState(var5);
            EnumProperty var7 = BedBlock.PART;
            BlockState var6 = var10000;
            if (((State)var6).get((Property)var7) == BedPart.HEAD) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   },
   CLICK("Click") {
      private static final long a = 4131307648124726016L;

      @Override
      public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         BlockPos var1, Block var2, NukerModule var3
      ) {
         int var5 = (int)a;
         NukerModule var4 = var3;
         return var4.m$$ynamFmNKyXzdazB3tqC2HDRX95zAq829HoRTi1YsdSsGEJC5KYxzi7O4VMlvHobWVdskj3tlENV10xz5EXdlLfwk1hNJSnTws(var5) == var2;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   };

   private final String m$$3aqwWEvQ1bmGKAPn5qPRD3xAW7o68P9m6tvOuYlevcsWOLlAOmkKheqMsHejdEgVzesKmf0OdjaZKyAzCtDL3XdcD13C0qzOO;

   MioEnum1324(String var3) {
      this.m$$3aqwWEvQ1bmGKAPn5qPRD3xAW7o68P9m6tvOuYlevcsWOLlAOmkKheqMsHejdEgVzesKmf0OdjaZKyAzCtDL3XdcD13C0qzOO = var3;
   }

   @Override
   public String getName() {
      return this.m$$3aqwWEvQ1bmGKAPn5qPRD3xAW7o68P9m6tvOuYlevcsWOLlAOmkKheqMsHejdEgVzesKmf0OdjaZKyAzCtDL3XdcD13C0qzOO;
   }

   public abstract boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var1, Block var2, NukerModule var3
   );

   // $VF: synthetic method
   private static MioEnum1324[] m$$mx5JetNWDVJeqzjgTLUS9FvxveJ83gIQdqhQbodkLAO3CK8BQxS0KfYrCAbYG3Q1Eu8WpzKizE9cB2QqjqlJqGHylHRALjkW8() {
      return new MioEnum1324[]{WHITELIST, BLACKLIST, SHULKERS, BEDS, CLICK};
   }
}
