package me.mioclient;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public final class MioType1661 extends MioType0276 {
   public MioType1661(TracersModule var1) {
      super(var1);
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(MatrixStack var1, float var2) {
      MioType0042 var8 = this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH.m$$DgpBE5ofksG401RcXtj4den0rmYYD2XQQ1MWnIc7lFrGh3iTceMbncyaWiT57BF1FBYxuKW2KTf0flWCT0S1jiYi6fO3DKvlQ;
      Float var9 = (Float)var8.getValue();
      MioType0192.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var9);
      ClientWorld var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var11 = var10.getPlayers();
      Iterator var3 = var11.iterator();

      while (true) {
         Iterator var12 = var3;
         if (!var12.hasNext()) {
            MioType0192.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
            return;
         }

         Iterator var13 = var3;
         AbstractClientPlayerEntity var4 = (AbstractClientPlayerEntity)var13.next();
         int var16 = -1687699258;
         AbstractClientPlayerEntity var15 = var4;
         MioType1661 var14 = this;
         if (!var14.m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB((PlayerEntity)var15, var16)) {
            int var19 = -212926994;
            AbstractClientPlayerEntity var18 = var4;
            TracersModule var17 = this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH;
            MioType0817 var5 = var17.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(
               (PlayerEntity)var18, var19
            );
            MioType0042 var20 = this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH.m$$WfzQXCFxfSppmOvz3u23sTBeMsIn8cjkE6gGou28wlWAfNHUS6yy9BRbkbLLogkg2zjP7p2bBBqrKRs7hFW0cXEZBdWBlwOi6;
            MioEnum1444 var21 = (MioEnum1444)var20.getValue();
            float var10000 = var21.m$$u2xZ9mRZApGZzJb0UkUHr41dthWxuvpuLlSAg8yES5fXfMcpNv4o3dPoN0sHif0dXdbcQyDm68I9y32rYLdmmYux2xIF0RgT6();
            int var23 = -1817738061;
            MioType0817 var22 = var5;
            Vec3d var10001 = var22.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw(var23);
            int var25 = -1696498663;
            MioType0817 var24 = var5;
            Vec3d var28 = var24.m$$YQqCDx0AbD8qG86xFt4qrYtaIRdQCguOhmAP9ol0I0xMvU3q16FxJQdBYz0qfKXE7TagtW3gYhn0Ssap4bVWylLPdXK0HZIui(var25);
            Vec3d var27 = var10001;
            float var26 = var10000;
            Vec3d var6 = MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26, var27, var28);
            Vec3d var31 = var6;
            AbstractClientPlayerEntity var30 = var4;
            MioType1661 var29 = this;
            Color var7 = var29.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((PlayerEntity)var30, var31);
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
            MioType0042 var32 = this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH.m$$y5N1T5aIvDJ7G2WZvgAlY8YEl05qw3I8xSs3mM1cq7NINOZiavtjaDBTmo2u3ut5bLNOsPwuicEkUWaTLwxbbwa5gdUXkGyyu;
            Boolean var33 = (Boolean)var32.getValue();
            if (var33) {
               int var35 = -1817738061;
               MioType0817 var34 = var5;
               Vec3d var38 = var34.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw(var35);
               int var37 = -1696498663;
               MioType0817 var36 = var5;
               MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var38, var36.m$$YQqCDx0AbD8qG86xFt4qrYtaIRdQCguOhmAP9ol0I0xMvU3q16FxJQdBYz0qfKXE7TagtW3gYhn0Ssap4bVWylLPdXK0HZIui(var37), var7
               );
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
