package me.mioclient;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.thread.ThreadExecutor;
import net.minecraft.world.RaycastContext.ShapeType;

public class AntiPearlModule extends MioType0259 {
   protected MioType0042 m$$QPmDWZp1fL0FMGc2CriyUoHRLaPFbX7LuLbiZlzsrbDzv4DcapXG5XExne1ZrfEOpMwKDhE9omMBCflbc5yDg5PALCjH2TYOq;
   protected MioType0042 m$$iEs4MXds3QJ3BQutW7PNpGHrUMrxsib3hwcaTb3BiM18sNoXpajwpTBPn80kd0Y5nZq6HbsHTksR6dbjO71C379FzhjT4KuTy;
   protected MioType0042 m$$E6MLV5QDAiQWX0czD5AHl1Z47XOz9GpPREqWX87390XShW7PnzrAoJiBMHpcJVpfhqJ8lsDx4yU6IIi5OTrJ5FYzBjlZfwLP2;
   protected MioType0042 m$$CJZE92FgJKMrCGSQ2zHpbbpxN43tyvGjbQyS54P7cA2qjGupsM5aW0fIyqcAqKTLVlOpJcamXGG20cha76yhTUqkYW5hNt6ZA;
   private final Map m$$mklFS81CrmayhtTQQGxIh7ozdVjlrKvygF9wP9H4IElXrNbQIM1QGKDUHR5u3kws2VtO5fz6sHXoTSpUHZb2SzEWxvPPkLdOD;
   private final Map m$$rQ5JEVWl4Q2tCMkXGFsQcuF4Cqcksx5GPnufiNH35B8wBXTcZBLy0ESWUtPG3iete4gADFMrLmC90RBUKzFNiM43J4SPQ2vll;
   private final Map m$$7Kj0fRIwnPMB6XdxZYajo2uRWMgOEBgrlQ5NkkcktCIxAOWu6evOes6S3Dnxs88HdCVLeo6Ke3UAg12CU4AuT5lZGwhTYVZ8Q;
   private static int protectionSeed = -1164397537;
   private static final String[] g;
   private static final String[] h;
   private static final long[] i;
   private static final Integer[] j;
   private static final long[] o;
   private static final Long[] p;
   private static final Object[] q;
   private static final String[] r;

   public AntiPearlModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT, recoveredText$2());
      AntiPearlModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$mklFS81CrmayhtTQQGxIh7ozdVjlrKvygF9wP9H4IElXrNbQIM1QGKDUHR5u3kws2VtO5fz6sHXoTSpUHZb2SzEWxvPPkLdOD = new HashMap();
      this.m$$rQ5JEVWl4Q2tCMkXGFsQcuF4Cqcksx5GPnufiNH35B8wBXTcZBLy0ESWUtPG3iete4gADFMrLmC90RBUKzFNiM43J4SPQ2vll = new HashMap();
      this.m$$7Kj0fRIwnPMB6XdxZYajo2uRWMgOEBgrlQ5NkkcktCIxAOWu6evOes6S3Dnxs88HdCVLeo6Ke3UAg12CU4AuT5lZGwhTYVZ8Q = new HashMap();
      MioType0042 var10000 = this.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz;
      boolean var2 = false;
      Boolean var4 = var2;
      MioType0042 var3 = var10000;
      var3.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var4);
      var10000 = this.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI;
      boolean var5 = false;
      Boolean var10001 = var5;
      int var8 = 984079846;
      Boolean var7 = var10001;
      MioType0042 var6 = var10000;
      var6.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var7, var8);
      int var10 = 1145116624;
      AntiPearlModule var9 = this;
      var9.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var10);
   }

   @Override
   public void onToggle() {
      Map var1 = this.m$$rQ5JEVWl4Q2tCMkXGFsQcuF4Cqcksx5GPnufiNH35B8wBXTcZBLy0ESWUtPG3iete4gADFMrLmC90RBUKzFNiM43J4SPQ2vll;
      var1.clear();
      Map var2 = this.m$$7Kj0fRIwnPMB6XdxZYajo2uRWMgOEBgrlQ5NkkcktCIxAOWu6evOes6S3Dnxs88HdCVLeo6Ke3UAg12CU4AuT5lZGwhTYVZ8Q;
      var2.clear();
   }

   @MioContract0703
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof EntitySpawnS2CPacket var2) {
         EntitySpawnS2CPacket var5 = var2;
         if (var5.getEntityType() == EntityType.ENDER_PEARL) {
            EntitySpawnS2CPacket var6 = var2;
            double var10002 = var6.getX();
            EntitySpawnS2CPacket var7 = var2;
            double var10003 = var7.getY();
            EntitySpawnS2CPacket var8 = var2;
            Vec3d var11 = new Vec3d(var10002, var10003, var8.getZ());
            MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Runnable var10 = () -> {
               EntitySpawnS2CPacket var3 = var2;
               int var10001 = var3.getEntityId();
               EntitySpawnS2CPacket var4x = var2;
               Vec3d var8x = var4x.getVelocity();
               Vec3d var7x = var11;
               int var6x = var10001;
               AntiPearlModule var5x = this;
               var5x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6x, var7x, var8x);
            };
            MinecraftClient var9 = var10000;
            ((ThreadExecutor)var9).execute(var10);
         }
      }
   }

   @MioContract0703
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1489 var1) {
      Map var10000 = this.m$$rQ5JEVWl4Q2tCMkXGFsQcuF4Cqcksx5GPnufiNH35B8wBXTcZBLy0ESWUtPG3iete4gADFMrLmC90RBUKzFNiM43J4SPQ2vll;
      MioType1489 var2 = var1;
      int var3 = var2.getId();
      Integer var5 = var3;
      Map var4 = var10000;
      var4.remove(var5);
   }

   @Override
   public List m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba() {
      MioType0042 var2 = this.m$$E6MLV5QDAiQWX0czD5AHl1Z47XOz9GpPREqWX87390XShW7PnzrAoJiBMHpcJVpfhqJ8lsDx4yU6IIi5OTrJ5FYzBjlZfwLP2;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var5 = -1142475873;
         AntiPearlModule var4 = this;
         var4.m$$Oa5JshMWeA4GSnJaH6XOdF7v09TIJk4p95p0yU3s5UgTb4Ge2IhVisbWuttXBd8aUyIi7IoXHKYEkZrBi0RoxcQ94Di5C0TPr(var5);
      }

      ArrayList var1 = new ArrayList();
      Map var6 = this.m$$7Kj0fRIwnPMB6XdxZYajo2uRWMgOEBgrlQ5NkkcktCIxAOWu6evOes6S3Dnxs88HdCVLeo6Ke3UAg12CU4AuT5lZGwhTYVZ8Q;
      Collection var10000 = var6.values();
      Consumer<AntiPearlModule.MioType0643> lambdaLocal8 = var1x -> {
         AntiPearlModule.MioType0643 var2x = var1x;
         List var4x = var2x.a();
         List var3x = var1;
         var3x.addAll(var4x);
      };
      Collection var7 = var10000;
      var7.forEach(lambdaLocal8);
      Map var9 = this.m$$7Kj0fRIwnPMB6XdxZYajo2uRWMgOEBgrlQ5NkkcktCIxAOWu6evOes6S3Dnxs88HdCVLeo6Ke3UAg12CU4AuT5lZGwhTYVZ8Q;
      var10000 = var9.values();
      Predicate<AntiPearlModule.MioType0643> lambdaLocal11 = var0 -> {
         long var10000x = System.currentTimeMillis();
         AntiPearlModule.MioType0643 var1x = var0;
         return var10000x > var1x.b();
      };
      Collection var10 = var10000;
      var10.removeIf(lambdaLocal11);
      Map var12 = this.m$$mklFS81CrmayhtTQQGxIh7ozdVjlrKvygF9wP9H4IElXrNbQIM1QGKDUHR5u3kws2VtO5fz6sHXoTSpUHZb2SzEWxvPPkLdOD;
      var10000 = var12.values();
      Predicate<Long> lambdaLocal14 = var0 -> {
         long var10000x = System.currentTimeMillis();
         Long var1x = var0;
         return var10000x > var1x;
      };
      Collection var13 = var10000;
      var13.removeIf(lambdaLocal14);
      Predicate<BlockPos> lambdaLocal16 = var1x -> {
         BlockPos var2x = var1x;
         Vec3d var10000x = var2x.toCenterPos();
         ClientPlayerEntity var3x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var5x = ((Entity)var3x).getEyePos();
         Vec3d var4x = var10000x;
         double var10x = var4x.distanceTo(var5x);
         MioType0042 var6x = this.m$$QPmDWZp1fL0FMGc2CriyUoHRLaPFbX7LuLbiZlzsrbDzv4DcapXG5XExne1ZrfEOpMwKDhE9omMBCflbc5yDg5PALCjH2TYOq;
         Float var7x = (Float)var6x.getValue();
         if (!(var10x > var7x.floatValue())) {
            BlockPos var9x = var1x;
            Map var8x = this.m$$mklFS81CrmayhtTQQGxIh7ozdVjlrKvygF9wP9H4IElXrNbQIM1QGKDUHR5u3kws2VtO5fz6sHXoTSpUHZb2SzEWxvPPkLdOD;
            if (!var8x.containsKey(var9x)) {
               return false;
            }
         }

         return true;
      };
      ArrayList var15 = var1;
      var15.removeIf(lambdaLocal16);
      return var1;
   }

   @Override
   protected void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, boolean var2) {
      MioType0042 var3 = this.m$$CJZE92FgJKMrCGSQ2zHpbbpxN43tyvGjbQyS54P7cA2qjGupsM5aW0fIyqcAqKTLVlOpJcamXGG20cha76yhTUqkYW5hNt6ZA;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         Map var10000 = this.m$$mklFS81CrmayhtTQQGxIh7ozdVjlrKvygF9wP9H4IElXrNbQIM1QGKDUHR5u3kws2VtO5fz6sHXoTSpUHZb2SzEWxvPPkLdOD;
         BlockPos var5 = var1;
         BlockPos var10001 = var5.toImmutable();
         long var6 = System.currentTimeMillis() + 250L;
         Long var10 = var6;
         BlockPos var9 = var10001;
         Map var8 = var10000;
         var8.put(var9, var10);
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var1, Vec3d var2, Vec3d var3) {
      long var4 = -4614388178203810202L;
      if (!(var3.y < -1.4)) {
         int var8 = var1;
         Vec3d var7 = var2;
         AntiPearlModule var6 = this;
         var6.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7, var8);
         int var12 = var1;
         Vec3d var11 = var3;
         Vec3d var10 = var2;
         AntiPearlModule var9 = this;
         var9.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10, var11, var12);
      }
   }

   private void m$$Oa5JshMWeA4GSnJaH6XOdF7v09TIJk4p95p0yU3s5UgTb4Ge2IhVisbWuttXBd8aUyIi7IoXHKYEkZrBi0RoxcQ94Di5C0TPr(int var1) {
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var5 = var4.getEntities();
      Iterator var2 = var5.iterator();

      while (true) {
         Iterator var6 = var2;
         if (!var6.hasNext()) {
            return;
         }

         Iterator var7 = var2;
         Entity var3 = (Entity)var7.next();
         if (var3 instanceof EnderPearlEntity) {
            Entity var8 = var3;
            Vec3d var10001 = var8.getEntityPos();
            int var10 = (int)(18950001L ^ var1 >>> 8);
            Entity var9 = var3;
            Vec3d var10002 = MioType1663.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var9, var10);
            Entity var11 = var3;
            int var15 = var11.getId();
            Vec3d var14 = var10002;
            Vec3d var13 = var10001;
            AntiPearlModule var12 = this;
            var12.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var13, var14, var15);
         }
      }
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Vec3d var1, Vec3d var2, int var3) {
      Map var10000 = this.m$$rQ5JEVWl4Q2tCMkXGFsQcuF4Cqcksx5GPnufiNH35B8wBXTcZBLy0ESWUtPG3iete4gADFMrLmC90RBUKzFNiM43J4SPQ2vll;
      int var9 = var3;
      Integer var11 = var9;
      Map var10 = var10000;
      if (var10.get(var11) != null) {
         var10000 = this.m$$7Kj0fRIwnPMB6XdxZYajo2uRWMgOEBgrlQ5NkkcktCIxAOWu6evOes6S3Dnxs88HdCVLeo6Ke3UAg12CU4AuT5lZGwhTYVZ8Q;
         int var12 = var3;
         Integer var14 = var12;
         Map var13 = var10000;
         if (var13.get(var14) == null) {
            MioType0042 var15 = this.m$$iEs4MXds3QJ3BQutW7PNpGHrUMrxsib3hwcaTb3BiM18sNoXpajwpTBPn80kd0Y5nZq6HbsHTksR6dbjO71C379FzhjT4KuTy;
            Float var16 = (Float)var15.getValue();
            double var18 = var16.floatValue();
            Vec3d var17 = var2;
            Vec3d var21 = var17.multiply(var18);
            Vec3d var20 = var1;
            Vec3d var4 = var20.add(var21);
            MioType0462.MioType0463 var66 = new MioType0462.MioType0463(var1, var4);
            ShapeType var23 = ShapeType.COLLIDER;
            MioType0462.MioType0463 var22 = var66;
            MioType0462.MioType0463 var24 = var22.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23);
            MioType0462 var5 = var24.m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR();
            MioType0462 var25 = var5;
            BlockHitResult var6 = MioType0744.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25);
            BlockHitResult var26 = var6;
            if (var26.getType() != Type.MISS) {
               MioType0042 var27 = this.m$$CJZE92FgJKMrCGSQ2zHpbbpxN43tyvGjbQyS54P7cA2qjGupsM5aW0fIyqcAqKTLVlOpJcamXGG20cha76yhTUqkYW5hNt6ZA;
               Boolean var28 = (Boolean)var27.getValue();
               if (!var28) {
                  return;
               }

               BlockHitResult var29 = var6;
               var4 = ((HitResult)var29).getPos();
            }

            long var30 = 4591870180066957722L;
            long var32 = 4591870180066957722L;
            long var34 = 4591870180066957722L;
            double var41 = 0.1;
            double var39 = 0.1;
            double var37 = 0.1;
            Vec3d var36 = var4;
            Box var7 = Box.of(var36, var37, var39, var41);
            Box var43 = var7;
            Stream var67 = BlockPos.stream(var43);
            Function<BlockPos, BlockPos> lambdaLocal45 = BlockPos::toImmutable;
            Stream var44 = var67;
            Stream var68 = var44.map(lambdaLocal45);
            Collector var47 = Collectors.toList();
            Stream var46 = var68;
            List var8 = ((java.util.List) (java.lang.Object) (var46.collect(var47)));
            int var50 = -911016143;
            List var49 = var8;
            AntiPearlModule var48 = this;
            if (!var48.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var49, var50)) {
               MioType0042 var51 = this.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf;
               Boolean var52 = (Boolean)var51.getValue();
               if (!var52) {
                  int var55 = -1924538470;
                  List var54 = var8;
                  AntiPearlModule var53 = this;
                  var53.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var54, var55);
               }
            }

            MioType0042 var56 = this.m$$CJZE92FgJKMrCGSQ2zHpbbpxN43tyvGjbQyS54P7cA2qjGupsM5aW0fIyqcAqKTLVlOpJcamXGG20cha76yhTUqkYW5hNt6ZA;
            Boolean var57 = (Boolean)var56.getValue();
            if (var57) {
               Vec3d var60 = var4;
               List var59 = var8;
               AntiPearlModule var58 = this;
               var58.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var59, var60);
            }

            var10000 = this.m$$7Kj0fRIwnPMB6XdxZYajo2uRWMgOEBgrlQ5NkkcktCIxAOWu6evOes6S3Dnxs88HdCVLeo6Ke3UAg12CU4AuT5lZGwhTYVZ8Q;
            int var61 = var3;
            Integer var10001 = var61;
            AntiPearlModule.MioType0643 var64 = new AntiPearlModule.MioType0643(var8, System.currentTimeMillis() + 100L);
            Integer var63 = var10001;
            Map var62 = var10000;
            var62.put(var63, var64);
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(List var1, Vec3d var2) {
      ArrayList var3 = new ArrayList();
      HashSet var4 = new HashSet();
      List var7 = var1;
      Iterator var5 = var7.iterator();

      while (true) {
         Iterator var8 = var5;
         if (!var8.hasNext()) {
            ArrayList var20 = var3;
            if (!var20.isEmpty()) {
               ArrayList var22 = var3;
               List var21 = var1;
               var21.removeAll(var22);
            }

            HashSet var23 = var4;
            if (!var23.isEmpty()) {
               HashSet var25 = var4;
               List var24 = var1;
               var24.addAll(var25);
            }

            return;
         }

         Iterator var9 = var5;
         BlockPos var6 = (BlockPos)var9.next();
         int var11 = -1492826137;
         BlockPos var10 = var6;
         if (MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var10, var11)) {
            BlockPos var12 = var6;
            BlockPos var10000 = var12.down();
            int var14 = -1492826137;
            BlockPos var13 = var10000;
            if (!MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var13, var14)) {
               BlockPos var16 = var6;
               ArrayList var15 = var3;
               var15.add(var16);
               BlockPos var17 = var6;
               BlockPos var19 = var17.up();
               HashSet var18 = var4;
               var18.add(var19);
            }
         }
      }
   }

   private boolean m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(List var1, int var2) {
      List var5 = var1;
      Iterator var3 = var5.iterator();

      BlockPos var10;
      boolean var11;
      do {
         Iterator var6 = var3;
         if (!var6.hasNext()) {
            return false;
         }

         Iterator var7 = var3;
         BlockPos var4 = (BlockPos)var7.next();
         int var8 = ((-1794900864 + (protectionSeed - var2) >>> 6 | -1794900864 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
         int var9 = Integer.reverseBytes(var8) ^ protectionSeed;
         var11 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var9);
         var10 = var4;
      } while (MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10, var11) == null);

      return true;
   }

   private void m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(List var1, int var2) {
      List var3 = null;
      List var7 = var1;
      Iterator var4 = var7.iterator();

      while (true) {
         Iterator var8 = var4;
         if (!var8.hasNext()) {
            break;
         }

         Iterator var9 = var4;
         BlockPos var5 = (BlockPos)var9.next();
         int var10 = ((434906870 + (protectionSeed - var2) >>> 6 | 434906870 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
         int var10001 = Integer.reverseBytes(var10) ^ protectionSeed;
         int var11 = ((-799574322 + (protectionSeed ^ var2) ^ 36) >>> 10 | (-799574322 + (protectionSeed ^ var2) ^ 36) << 22) - (var2 << 17) ^ 5971;
         boolean var15 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var11);
         boolean var14 = true;
         int var13 = var10001;
         BlockPos var12 = var5;
         List var6 = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var12, var13, var14, var15
         );
         List var16 = var6;
         if (!var16.isEmpty()) {
            var3 = var6;
            break;
         }
      }

      if (var3 != null) {
         List var19 = var3;
         byte var18 = 0;
         List var17 = var1;
         var17.addAll(var18, var19);
      }
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Vec3d var1, int var2) {
      long var10 = 4651998512748167168L;
      double var3 = 999.0;
      AbstractClientPlayerEntity var5 = null;
      ClientWorld var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var13 = var12.getPlayers();
      Iterator var6 = var13.iterator();

      while (true) {
         Iterator var14 = var6;
         if (!var14.hasNext()) {
            if (var5 == null) {
               return;
            }

            if (var5 == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
               return;
            }

            AbstractClientPlayerEntity var22 = var5;
            MioType0973 var21 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (var21.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var22)) {
               return;
            }

            Map var27 = this.m$$rQ5JEVWl4Q2tCMkXGFsQcuF4Cqcksx5GPnufiNH35B8wBXTcZBLy0ESWUtPG3iete4gADFMrLmC90RBUKzFNiM43J4SPQ2vll;
            int var23 = var2;
            Integer var10001 = var23;
            AbstractClientPlayerEntity var26 = var5;
            Integer var25 = var10001;
            Map var24 = var27;
            var24.put(var25, var26);
            return;
         }

         Iterator var15 = var6;
         AbstractClientPlayerEntity var7 = (AbstractClientPlayerEntity)var15.next();
         AbstractClientPlayerEntity var16 = var7;
         Vec3d var10000 = ((Entity)var16).getEyePos();
         Vec3d var18 = var1;
         Vec3d var17 = var10000;
         double var8 = var17.distanceTo(var18);
         long var19 = 4613937818241073152L;
         if (!(var8 > 3.0) && var8 < var3) {
            var3 = var8;
            var5 = var7;
         }
      }
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u0017\u0084\u00ffZUj\u0091\u00f6\u0013",
         "\u00f46\u0081}\u0011\u00f1\u00af\u007fw\u0006\u0084\u00b4",
         "\u00d2j\f\u00c7p\u00a6v\u009ec\u0015\u00f6K\u0092(M\u00be\u0088\u0098\u00d0cW\u00c8\u0083\u0090\u0091-X"
      };
      g = var0;
      String[] var1 = new String[3];
      h = var1;
      long[] var2 = new long[]{
         -3253424605111657153L,
         2322602578880035098L,
         7474173905701342852L,
         -2732015793577783819L,
         -5171402038938503483L,
         5686321707215455304L,
         619603380335335704L,
         2124566883686605031L,
         8277853431266400645L,
         277811302315993212L,
         8927322281328463743L,
         -55037203193917975L,
         2520799870976600642L,
         -4038155014726007773L,
         6213934681271428865L,
         -6319936200596293407L,
         -3731013512595793240L,
         766939582579654110L,
         890886447597348101L,
         74617856201166145L,
         -6147654079967889837L,
         6379641264985508158L,
         -675904871399916883L,
         7093979070394912796L,
         -9150988562093888877L,
         -1692010591631478380L,
         1384529278975819355L,
         8742350330333791597L,
         785797698438822097L,
         -8287277396615176186L,
         -7188134611565451656L,
         -5949530886942552372L,
         1115456155747096658L,
         917135241671968984L,
         7493858999950596489L,
         3857262967790802867L,
         5966363433435350472L,
         -6083396002303854960L,
         -848287861398698742L,
         -6099622464041213372L,
         -4860121605652395477L,
         -5388121312428541556L,
         -8295313562182717938L
      };
      i = var2;
      Integer[] var3 = new Integer[43];
      j = var3;
      long[] var4 = new long[]{
         435104005968190876L,
         8573676376098150933L,
         5592871791634851009L,
         6291294142623125457L,
         8989107974594408368L,
         -6506623034387577983L,
         2014890843547201647L,
         4907630500515274967L,
         9073584240063695710L,
         9071754324884447444L,
         2138202834745378303L,
         -2321004587589998970L,
         3175344800056183910L
      };
      o = var4;
      Long[] var5 = new Long[13];
      p = var5;
      Object[] var6 = new Object[]{
         "\u001a\u0004q\u0017HE\u0014\r6\u001fO^Y\f{^di\u0000$:\u0016j\u001c8\f\u001aIMm\u0018\u0005\u000e\u001co\u0012A&;\u0011X{\u0005V(\u000e\u0014D\u0015\u00127,ho9\u00079=ce5V*\u0010ce/%8\u0010@y\u0004\u0000\u000b=`}2\u00166Blc&\u00034;k\u001dE\u00067,\u0017s\u00031\u0015\u0016FLC4h7mO#X\u001a7`",
         long.class,
         int.class,
         "\u001bf\u0005\fNi\u0010i\u0014C)k\u0005b\u0014\b\u0012",
         "$1\u0004o\u0010\u0013/>\u0015 m\u0006=$\u0017c",
         "D\u0012*ts<D\u0012=(\u007f3^Y=6\u007f&Y(ln-",
         "q\u0010tZl-o\u0018n\u0015\u000f9k",
         "\u000b-ZCi*\u0000\"K\f\b$\u000b)OV",
         "8|q\u0007[-3s`H7.=qb\u0007\u001b",
         boolean.class,
         "\u0004~F\u0014@M\nw\u0001\u001cGVGvL]n`\u001c+\u001c;Ms\u0006X)\u0011OO \\\u001e2CO1iY\u000f[R\\(\u0010=\\i^],\u0015{z\u000el\u0004.QC'a90^O\u0006h,\u001b_H,Z$\bsO'O\u0019>YI\u001b*\u001f:]\u0017\u0001j\u0000?\u0011E!]=?KO$_.\u0000bF\u0006W'*F\u0006\u0004?L-a{\nA]\u0017}L\u0000s\u0003\u0018AK\u001c]1(Df\u001bO\u000eMLW[_+(]f\u0007k\t\t^c*|%\b\u001aK\u001dn2I\\\u0013\u001ex2@~O$X13\u0019q\u001d,\u001d\u0010~@\fT;\u0000xz8I\u00057JI3h%\u0016xV:}\u001e\n\u001e\u0015'Y\u00014",
         "\u0015s\t[<V\u001bzNS;MV{\u0003\u0012\u0012{\r&St1h\u0017Uf^3T1QQ}?T d\u0016@'IM%_r rOPcZ\u0007a\u001faKa-X6lv\u007f\"T\u0017ecT#S=WkG\u000fT6BVq%R\n'Pu!\f\u0010gOpm^0Prp7T5RaO\u001e]\u0017Zhe:",
         "}_l\u001d?~sV+\u00158e>WfT\u0007!JV,%oTD\u000e\u0000)\u000efSO\u0012)\u001cBui2\u0018\u0007(zX\u001a\u0019%d|]\u0010\u0013\u0015v Q4\taFQY,A\u0010'r|\n6:t]t;71iEY(1%CZL\u001815ysj(\">|qC*\u0001\u001fFAm8\u0006\u0018b)s\u001a#\u0019",
         "iv~\u000b\b#iviW\u0004,s=iI\u00049tL9\u001cS\u007f",
         "'\u0011jMTl'\u0011}\u0011Xc=Z}\u000fXv:+,P\n=",
         "L\u000e-A\b=L\u000e:\u001d\u00042VE:\u0003\u0004'Q4k\\]",
         "V99\u000b\u00178H1#DJ9N=.\u0007\u0017\u001eH**\u000bT",
         "e*xT2\u0017n%i\u001bZ\u0017`*z",
         float.class,
         "Th'\u0002B,Th0^N#N#0@N6IRa\u001f\u0016aYa2_\\\u001a\b9c",
         double.class,
         "\u0012tOYj \f|U\u00167!\npXUj\u0016\u0017yU]'!\u0017g",
         "k\u0014ny\u007f\u0001e\u001d)qx\u001a(\u001cd0[\bI\u000b\fMl^L'5u\"\u0016w\b5|#\u000bi&\u0012|s\\E\u001a\u0016[`\u00057\u0017\u0006Z^4vEuZp,RG/Vf\\A\"%zg\u0006b\u00176vn\u000bh56es\b`#,GxYOI2Dr\u001fw\u0018&D\u007f\t2&\u0013^.(2\u0007-cN",
         "DH~s\u0018QZ@d<zM]]",
         void.class,
         "cHy[\u0019+hGh\u0014s(|Kc_",
         "~L\u0015\u0015M]~L\u0002IARd\u0007\u0002WAGcvR\u0002\u0015\r4J\rZSGO\u001aX\r\u0010",
         "5L@LE\u0000;E\u0007DB\u001bvDJ\u0005\u001c8\u0016s\u001a{\u001f\u000e\u001dCWV\u001fVj\u001b\u0006J`\u00152Y:oz\u0000kl&fd\u001f*N\u001do_\u0006!d\"BE\"\u0002Y\u0005Tv\u0001`A^R\u0018\u0007\u001cE\\pM:,}(\u0015m\u0004\u0017J\nQj]\u0002z6dt?\u0011qWge$\u0017\u0011XF]\u00175F\thH",
         "cIS?@\u0014}AIp\u001d\u0015{MD3@\"fDI;\r\u0015fZV",
         "G$&1U,Y,<~\u001d,C&$9\u00147\u0003\u0003%>\u0018-D*>",
         "\u0016\r7\u0019BE\u0016\r ENJ\fF [N_\u000b7t\u0003\u0019",
         "T)F@!\u0006J!\\\u000fF\u0007[:QU`\u0001",
         ",\u0007=q\u0007N2\u000f'>jT*\n.s]R)\b",
         "Z\u001f\f{U\u001eD\u0017\u00164(\u000eD",
         "\u0005%<%/>\u000b,{-(%F-6l-:/s#=\f>Z/ ;\u000f=\f\t|$(7%/_\u001d\u000e\u0005P,Y\u0000~\u0017\u001f!C\u0003*\u0012P0Z~\r=\u0012\tX\u000b\u0004:%\u0006aq\u0012 \u001d3\\.\u00008\u000ev{\"\u0011\u000b^6\u007f>1?\u0010)S%7?21|\u0000\u0015\u001f\ntc15\u0006:(s\u001b\u0001",
         "O0?8E$A9x0B?\f85q\u0014&q\"T6v\u000fP8)fH(D%f\u001cg\u001ee\u0013g6\u007f\u001cX\u0002C&I\u0018N-t8X\u0000\u001a2g\u0018t-P2(\"f$R/!e\u0019\u0019\u0011lt3f)S3k\u001f\u007f\u0012Od\u007f\r{!k2_\u001cy%h\u0004]\u0001g;o&!\u0004h\u0011Q-Td\u0018",
         "\u0013\u0016\u00108;9\u001d\u001fW0<\"P\u001e\u001aq\u001f01\tr\f(f4%K4f.\u000f\nK=g3\u0011$l=7d=\u0018h\u001a$=O\u0015x\u001b\u001a\f\u000eG\u000b\u001b4\u0014*EQ\u0017\"d9 [;#>\u001a\u0015H7*3\u00107H$70\u0018!R\u0006<a7KL\u00056'\u000f\u001aX\u0005;1J$m\u001fj\u0010J\u0005S\"\nr\u0013W\u001a\u0001\u001a\u000f\u001d)\u000b;\u00068\u0017\u001bU4:?\u000b5g\u0004?\u0012\f'Xa7#L7}\u0004&\u0012\u0010\u0003_%%\u0017=\u0014s$a?\n\u0006de'g\t\u0010dl\u0005;30g\u001fb\u0005\nDK<\u00054\u001b<m,\u0003\u000e/!S\u001b1=$\u0000s:\u0003\"-\u0015H&ea01W\u0018",
         "zDCC<QqKR\f^R~B",
         "\u001b\u0004pa\u000e_\u0015\r7i\tDX\fz(\u0016_\u0017$-v\u0006s<8\u0016n\u000b^#W\u0019_^tE#\u00144\"\u00047Y\bz\b\u0001\u0000%)b\u000f\u0006\u0006\u0005lB\u0014\u00028/\u0011oWg\u0006$\bd6{,\u0006\u0010u3CB1?{.rO*1t\u0016WB \u000em\b\u0004C\"kJ%[>*\u0016}*w\u0010R\n=(",
         "\u0003Td\u0017Nh\u0003TsKBg\u0019\u001fsUBr\u001en\"\u000f\u00135",
         "|(N~aW|(Y\"mXfcY<mMa\u0012\ta<",
         ":yi*_]1vxe#D>v~)\u001dT",
         "_p\u001ejbt_p\t6n{E;\t(nnBJ[v6$",
         "=C\b*]_3JO\"ZD~K\u0002cG_\u0007GQ\"W\baNP\u0010b\u0007>vr3Aq\u0012\u0016B>C|hTU1XU9n\u00177]\u0003\u001cdq%}^a\u001f@t\u0005z9Uv\u0006c\\\u0003_|4Db>Dk YQ\t\u0017\u0015\u007fl\u0007fh`vl\u0001\tWs\u000bNB8kS3AddD\u0014!\f",
         "+2\u0007_\u0018\u001c+2\u0010\u0003\u0014\u00131y\u0010\u001d\u0014\u00066\bADLC",
         "Q(>;`\\_!y3gG\u0012 4r~\u0002t\b~9_TZ\u0014D\u00148ZD$J5BcR\u001a)\u0011a\u0001{$Y\u001e1Rl\u0005[nee{.Y!e_F F\u001fF^Nuadj\nn5|\fo`D,s\u0018:[\u000btA4Y[{\u001cq\u0000sEu\u0015h\u001fkcw\u0007|,JqJ\u0005\".n",
         "21\u007fM^r21h\u0011R}(zh\u000fRh/\u000b:Q\n,",
         "{rhpJf{r\u007f,Fia9\u007f2F|fH*m\u001f",
         "\u0016d/@\u0013K\u001dk>\u000ftS\u0019w8CQB",
         "H1m-\u000fDH1zq\u0003KRzzo\u0003^U\u000b.7P",
         ")\u0000&\u0011\b\u0005'\ta\u0019\u000f\u001ej\b,X8\\\u001d\\K;W\\&19>WY\"\bB\u0019\f\u0007\f6x\u0010+ \u000f\u0004g\u0014X2(\u0002iH+'t\u0014B3\u0003\u00064\u0017c*3!)?x\b\u000e;\r1|4\u0003\u000b2/Y.\u001b\t5\u0012M/\b:'1@.7Z.QK)TY1&;\u0006\u0019(qQM\u0006 ",
         "j,[f\u0005\u0019j,L:\t\u0016pgL$\t\u0003w\u0016\u001e~]G",
         "=/f l:3&!(k!~'lij\"(=p}7\u000f;\u0002;#@%(&>51'$r+\u000eK\u001a*\u000b\r\u0004q\u00103&.4|7\u0012(\u0010zld3%''f;!z%\bGdb'\t!A;a!\u000eyN4\u0000$=>w\"\u001f\u0002\n\u000fn\u001f1\u001fx97\u001das:(\u007f\u0002(0#\u0001v",
         "\nz yqe\nz7%}j\u001017;}\u007f\u0017@fd)<",
         " +mv@.>#w9\b.$)o~\u00015d\u001air\n2)+or",
         "\r\u00147Jp\u0007\u0013\u001c-\u00058\u0007\t\u00165B1\u001cI6.E-\u0007\n\u00103",
         "i\u0005\n\\\u0010H3\u0017TVsJ\"CL[N\u0014K1T\u00077t0&}_O}~2\\FLIG\u001ftP8\u0014N\u0004B\\\u000b\u0016W>\u000b~,H^\u0002rgCm7?u~3dk)PPNSn\u0001\rV\u0012}v)\u000e\u0007#k@,l\f\u0003\u007fw2|x\u0017Sp.TC\u0010v@!wM3~I.I=JT`\r\f\u0003NHeT0R\rBbWK\f\u0015Uto",
         "V\bW0IHVYV&v_\u0010BI7\u0010H1YV73U\t\\R!vI\u000fUR\"\u001fV\u0002I3",
         ">`b/z\u0000f)'5\u0002\n7i#^?\u0003?#%0iPcw_",
         "\u0010\u0019SDtU\u0011\b\f\u0000\u0012G\u0012\u0004<\u0001}KD\u0012RW.\u0017\u0010h\u0002RuI\u001a\t\u0001_+A~",
         "l\u0001r_-5e\u00011CD7pLoC(\u0005&\u000b2\u001b}R&N>_)4dN1HD",
         "4~\u000f#tr/j\u0012+H&'s\u0015-$\u0014w1OzHz1a\u0017vv~-dNJ",
         "t\nqVi6r\b5o^\u0003ec\u001b\u000eg(~\u000f\u0010R59]m\u000ePU\u001ezV1\n4z]U8\u001e4\u001e]\b*&W6Cbw\u0010U\u000eP[!\u0012h\u0005#Xv!a\tz}0#v\u001ero\u00167w\u0018M\u0003\u0000+i\u0007\"P0\u001db{^U\u0017?J)$c\u0011/g\rZBs/|'QrJ\u0012n*|J#\rc6\u001d\u000b1\u0001n{#\u000f-\u00047G",
         "k\u0010T\u0006Q?(B\u0013\u0001\fT7\u0004AI0\u0011,\u0015\brTk\u0010h \\W>\u0016D<gW\u001b\tr\u0004\u000b\u000el/H'_R0\u0003nW^\n-2q\rr\u0001o>kU\u007f.8?X'i&7\u0002y\t\u0000<\u0019#X#\\\u001d\u000f\u000bg$a(\u00193t5\u0000\r\u000f4\u0012\u001dR\n>\u0016\u0013\u0006`\u001f%\fV-_mm)F\u000f\u0007Si5CV;S:5O\tZP7kGm",
         "\u001a8\u0012\u0005Jo\u00173\u001d\u0014/fF?\u0018\u0010CT\u0012{@H\u0013\u0003\u001a8\u0012\u0005Jo\u00173\u001d\u0014/",
         "Z)]mVI[8\u0002)0[X4{qT2Q!\u000f|V[]f_.0\fZ?UqQ\u000fWa]\u0015",
         "\u001aG-\u0012a\u0014\u001dN!^\u000b\u000eK\u0002\u001dTUP\u000eN<\u00112V\bI4ND*\u001dM\u0011\\Y\u000f;l2`U\b?D2r:\u0013\u0015_1|QR_P\u0012S;Q\u000ej:nR\u0000_\u0013jCL/>m9hw2\u000et\u001aR:3,\u00161kq,\u0004M,Fm&?D\u001b\u0016s%\u0015K\nHjR\u0015\u007f\u001c,uR\bQn\u0017p\u0015\u001f^P",
         "\u0004I\rVG0\u0014O\u001f\t~n\bG\u000e^\u0002h\u000e*\u0010NC~\fFH\u0007\u0006dt",
         "ewn:\u0012\u000bb~j~{Rkpq$\u0017`=7,|B7=r 8\u0016Q\u007fr//{",
         "o>\ng3mob\u001bjWq;~\u000fI\b.k6\u001dD6)S\u0003\u001cxlL^\u0016\u0016w&\u007fx\u000e\u0015\u007f\bv(*O-\u0018y&<\u001bt\u001d)K25q3lw\f>liL'5Hw;i*(\nt>tn,\u0018^ltPk/r\u0019.m4;r&$e\u0019*n\u0005}^\t!i8oh\u0002,\u00159ex*\u0017n8t'nq",
         " \"CH0$}$\u0010\u0010S?{'\u0005\u001822g\u0002\u0014\u0000Sis$C\u000b=? x\u0017qm:{&\u001d\u0010n7%.y",
         "&\u0016)\u001f\u0005I'\u0007v[cS4\n<\u000e\u001fU2g\"\u001e^C0\u000bzW\u001bYH",
         "x*H*K\u0000g;Q<*\u001e:{l\u0004{\u0010DjV\u0018L\u001av4Y$K\u0006X\u0006i!f\u0001J9\f)WAZ\u001ci8f\u001dn>H;c0y\u0012I\u007fK\u0007k\u0005\b9\u0013\u0004}\u0005\u0001\u001bO>]\u0006r|q\u0007)*Q\u001b@\u0016Q\fA\u001dz\"L2v/I)m\u0012W\u001dV x)K{\u0015=\\6uDD\ny/V?E\u001b&k0\u007fTJm:V=TEzW_:G\u0017.,\u0001\"P\u0001\u0016",
         "<\u000b\u0018} Zd\nG~B\n6\f#}-\u0006`\u001aM+~Z4`\u001d.%\u0004>\u0001\u001e#{\fZ",
         "B\n\u0011Y\u001f,\u001a\u001cLTn3N\rq\u0001\n!Nq\u0012\u0007\u000bfY\u001fDTW2#",
         "\u0007\nm[Or\u0002D*\t6r\u0013\u0004\u0012\u000f6$\u0005\u00161_\b \u0019\u0013hc",
         "xE(=|\u0017;\u0017o:!|$Q=z1\u001b=1IE2>\u0019\u0007LF\u001eF|$K\u007f)\"0$}\u007f\u0001#.\u0017}\\\u0002\u0002}\u0011[a\t6\u0011\u0006q;\u0011\u0004*\u0012_o$\u0000??qe9A;;m={\u0001{\u0001I:\u001f\u0004\f\u0005j:\u000f8:\u0017me-\u0012\u000b9x]z9\u0010@.m;\u0011/\f\\R@M:\u0017ce,@1\u0018r\u0000y\u0007/\u001f->}\u001b*F\u0011>.\u001b&\u0019p=#E.}/n'\u001b%\u001c,cy\u0013A\u0013`o8\u001a:\u0012q0||",
         ")#uXH,k#zO%/\u007f!$DI\u001d+e~\u0019%qll?NC3lc(#I;m&u^N/y0D",
         "]\u00047rB'\u001d\u0005i%<b\n[,q{rc\u0001?{[x\u0002\u00022%S\u001c]\u00047rB'\u001d\u0005i%<",
         "\\\u001f\"2gIC\u000e;$\u0006W\u001eN\u0006\u001cWY`_<\u0000`SR\u00013<gO|3\u00039JHn\ff1{\b~)\u0003 JTJ\u000b\"#Oy]'#ggNO0b!?MY0k\u0003cwy3\u0018d]N\r\u001f;\u0003l_u9+\u0005Vkh\u0007\u001c7e`I'=\u0005zi\\\u001c!c9tx\u0003\u001f\\?I\\\u0000fb;UYYZgx\u0003I\u000f<%x\f^ba\"7I_\u0004#\"8^2\r$1j\nIS<&|2",
         "@L\u0015\rX\u001f\u001dJFU;\u0000\u0011S/\tT\nFUA_\u0007V\u0012/\u0012[^U\u0006AD\b\u0002\u0001|",
         "fn\t\u0019\b{ke\u0006\bmr:i\u0003\f\u0001@n-[UW\u0017fn\t\u0019\b{ke\u0006\bm",
         "YE\u00060-p\tAX6G,J\t\"#\u001f\t\u0007Y\u001e\u0018>*)e\u00131\u0018*\u0006E\u00065|']n(m\u001d\u0011&\u001d.\u0010}-\u0007D\u0002\u0011\b\u0013/ES>$pZ@?='1\u000fK_\f5\u001b_k\u001a.\"\u0006\u0002c,i7/\fd 09\u000f#\u001b\u000f)(v\u0016\u007f\u001b\u000b=(\u0004\u00159\u0013\u0018\u0004\u000fT8Qx3_\u0014\u001b?&/\r[b",
         "k\u0016\r6\u0010\fg\u0002\u00193n\u00179U0s7Or\u0001\u000792-Z\u0002\u0005(<\u0012x\u001fAv\u00114z\b'p\nK/\u0019<w\u0011KE<\u0000s#\u0003XB\u0007\u0003\u001fKI\u001cC.\b\bPF>\r-\u0019LD0s\u000e\u0010GCB).6Q\u0019\u001b\b3-.\u000b!\u0011.\u0015%\u0018@uR#$\u001e@s)4y\u001c4I\u0010\u0003o\u0010Cx\u000b\u0017r\u0018\u007fp\u0015\u001cwEAt\t\u0019.yD7_\tx\u001f\u00067P\u001e\u0015",
         "'8f\u0000u\u0002&)9D\u0013\u0010%%@\u001cwyp2g\u001a/Gt.bC\u0013\u001c0t`\u001ez\u0010w$2x-\u0017..m\u0019.\u001ap&\t",
         "Hx=\u000e[\u007f\u001c9=\u0015`.G/7\u0000>)G53|\u000b;\\y/\u0002\fy\u001e2^",
         "kpOe8#1#V\u007fB976L{.\u000bcu\u0013,y\\6'Ww<b(w\u0016uB",
         "aTq=AXl_~,$Q=S{(Hcl\u0011&r\u00144kQ*4IR)Q%#$",
         "H_[&i&SN\u0005\u007fU2CY\t8)23O\u0018{%2YW\u001c7j_\\J\u000f)m$\u0002R\u0018?U",
         "e\u0017-1g\u0001'\u0017\"&\n\u00023\u0015|-f0gQ&s\n\u000b/\u0016g{w\f;\u0002qJ1\u0019o\u0012q,s\u0019`\u0005\u001c",
         "6\u0012N\u0019@m,Z\u000e\t*0$\u001c\u0016\u0007F\u0002pPJ]\u0014U'\u0011\u0019\u0018L.&\u0000F\\*",
         "8DQz(6`\r\u0014`P:5F*f &\\\u0003\u0002l7>=\u0000\u000f2?Z",
         "#\u0014\u001e\u0016Bd%\u0016Z/An/qXpahvtos~V#KhA{D7B\\skI\u0016My]~|\rv}l\u007f,\u0005I\u0014CDX U{MG*-\u0017dpx-\r\u0013orDqrGcAwN&\u0010}\u0012\\_4RW\u0016\u001b[!hhKho7sWCMT\u0011bhU]n.^%\u0012HppVKD\u001b,$,JQJyrW\u0014I]oJ",
         "\u0018Z.\u0012\u001a'\u0015\u001a'\u0003+zR\r\u001d\u0015u`0@uPSv2l\bUaO<Z\u0003\u0003hn\u000eA?QQo\u0017[t/\u0017O\u0001C6$Dc e&\u0017ggC|\u001eP@A\u000f_ \u001dbxOl\u001d\"U#1Z\b=Hg\u0002Zu\u0014KC\"X8\nQa0B!\u0015eO\u0002FtPVU\u0018N\u0002o\u001ad\u0014S!\u0003\u0017o\u001bBDVPq\u001c\u001dzRLtE!z\u0001Lx\u001a@y\f\u0012p~",
         "OY\u0017\u0003Jf\u001e]\u001e\u0016):H^H&H\"Td@ N#E\\JlT<BY_\u0005K1^8K\u001dV%\u001eEL\tB3/",
         "5r\u0017iJB95G;,Q=nM~Aj>\u000b\u00139OZ1yF9LN4\u000b\u0014nKL4j\u0017c\u0015DP",
         "9\b\u001b\ta\u001b\"\u001c\u0006\u0001]O*\u0005\u0001\u00071}xBXPl*|\u0007P\u001b0L>\u0007_\f]",
         "\u001dLI85\u0007@J\u001a`V\u001cEB\u001a{V\u0018_B\u001f9-FGU\t\u0001",
         "\u0000\u0007>2[uCUy5\u0006\u001e\\\u0013+u\u0016yEs_J\u0015\\aEZI9$\u0004f]p\u000e@Hfkp&AVUkS%`\u0005SMn.TiDg46fRPI`\u0003bG}gj\u001e#Cy{2\\c\u0003C_58ftG|5(ZBU{j\nps{nR][h\u00028b\u001csWNJ]g/BUuj\u000b\"IZd\u000fYp^XcnZ}\u0000P\u00076_a\u0003\u00049i]}_D\u0007",
         "\u0005\u0015i\u0006MYN\u0013e\u0015$\u0018V\u0015t\u0013c\b?Hr\u0010FZ\u0001Ln\u0015\u001ff\u0005\u0015i\u0006MYN\u0013e\u0015$",
         "kwSky,jf\f/\u001f-hc[mr\u0016k\u0006\u0005*|&dtP*\u007f2a\u0006\u0002}x0ag\u0001p&8\u0005",
         "=I\u000bc'c0B\u0004rBjaN\u0001v.X6\u0003^(\u007f\u000feW\u0019l{7tW\naBemQ\u001fn2c5P\n\u0011",
         "9K?\u0012\u000ba8Z`Vm`:_7\u0014\u0000S3^P\u000f\u0014'>\\9\u0003Swl:n\u0004\n}3[m\tTuW",
         "'{X\u000fi\u001ez}\u000bW\n\u0010r|\u001f[qn~a__l\u0007r&\u000f\r\n",
         "`FO(sql\u0001\u001fz\u0015vbE?(~x\u0005\u0006H'dzh_I(j`\u0005P\f,y ~\u000e\u0014;o\u0018",
         "> z1K]1>7~{Wc~)T5n#>\u000f5\u0014m\u00062\u000f?Kp\n\u000b\u001bR9{(7&v\u001fC \u001bvG\u0004jw\"\u0018Q\u001cq(\bz\u007fBH5l\fd!M\f9=s\u001d\b+\r8pBP\u001d\u0003~oBC\u0005*\rE9\t/)\tu;y\u0012*\u000bR$q\u007fi\u001e5\u0010Ou\u001f\u000f\u000e\tWs\"~|BJ>cF0\u0015U(6'3\u0018\u000b R",
         "}\\\u000f\u00002\b8[\r\nRPjM\u001d\u0006>b>\bD_m5>J\u0013\u0003n\u000b:V\u0016ZR",
         "\u0002a\u0001)i5\u0013a\u0012$Ph\u0006x\u00193<ZP<Ah`\rPzH/=k\u0012zG8Pa\u001a{\u0002e-f\u000eo\u0014T<|\u0014\u007fH);h\u0000iy8!r\u00105\u0004?5f\u0006\u0004\u00101(pR<\u00011;}k",
         "\f\u0002p|T'T\u0014-q%2AU\u001e=}> 7\u000e\f\u001a3\u0003\u001d\u00146g:\u0001\u0000\u007f3`\u0011+%>+g9(\u001a-\f@j\b:(t\u001ah)?\u0002r\u007ff\"H\u000b\u0014\u007f\u00110D> |n.$1\"ik7\u0005\f\u0012i&\r!0\r\u001c=7&w\u0006f,&\u001fp2L'\r\u001a%?B\u001e+\u001b4M\u00188\bC4#NkT\u0017Nt^9\u000fEppB<Vy!3H;U\u0002\u007f+_-m",
         "ug\u000bAEN0`\tK%\u0016bv\u0019GI$63@\u001e\u0014ss6\tAU\u001frj\u0012E%",
         "6\u001a@\u00122n0BA\u0007Mu;\u001fG\u0001&b\\\u0015\u001c\u000fp}<\u0001GR,\u001ea\u0014FV7p7G\u001a\u0002M",
         "ggx\u001c/\u0010:a+DL\u0018&xB\u0018#\u0005a~,NpY5\u0004\u007fJ)Z!j)\u0019u\u000e[9-@v\u001a5o~\u001c\"`",
         "||\u0016A2\u0001&/\u000f[H\u001b :\u0015_$)tyJ\bt~v8DC%\u001848KTH",
         "\u0014\u0016}_wX\u000b\u0007dI\u0016FVG\u007f@q_63@CT{\u00006Co,\u001e#1zXHR#\u0007zpIL\u0010\u0007Ysh\u001f\u0016!dx\\s\u0001\u000b>`nH\u0015%jUj]8\u000b`H+Y<\u00178\nk\u0019\u00063?nnn\u0002\u0010?~RX\u0010\u0017`\\xi>\u0002X\u000bSrGThJ{M\u000b&W1-]K\u0010hWo]D\u0007\u0005\nh\u0012\u0001\u0006cHh\u001d\u0016k<JxAFU8V}\u0018z\u0004{\\z\u001b\u0001ZcKl#",
         "3@3E\r;cDmCgg \f\u000bd6i^\u001d1x\u0001clC>D\u0006\u007fBq\u000eA+xPNkI\u001a8@k\u000eX+dtI/[.Ice.\u001f\u0006~qroY^}grf{\u0002GGq\u0015\u001c<~3]6{\roK{&}7[VE\u0011O\u0004Pwe0}\u001bYb^,\u001bXDFA\u0012$\u0006?p[2\u001f_a3YW\u001b\u0007fmJnK\u00038k ",
         "\u0013'#\u0018l9\u000e:)\u0011\u0010|\u00022o\u001fWlk+p\u001fqz\u00024}\u0003\u0010z\u001agx\u000e+g\u0007mqr",
         "p2L\u0007?:55N\r_bg#^\u00013P3f\u0007Yc\u0007f.A\u001dnza:U\u000b_",
         ";\u001fJ\u0010\u001c\u0004=GK\u0005c\u00118\u0006)\r_J<\u0019\u0016\u0003S\u001do~C\u000f\u0000\n.\u000eEW\u0001\u001fQ",
         "\u0019z7b\u0010>R|;qy{N`:`\u0002lio+w\u0002\u0001\u001ae9xE?\u001ey<!y8Xp5&G<Dul\u001a",
         "\"|<Dz0zjaI\u000b%o+l0G8}9f\u0005z\u0019\u001fkE+m0\rWx\u0016r\u0004xvR\u0017J\u0019\u001anA\u0012o\u007f\u0006dN\u001c7\r|[?Ld\u001c\u001bZ8>W\t\u0005bO\fj} [9;@1}CM\u0018J\u0006!w=Mi\r\u0006|x\u001eU\u001c\nI>LL2{?\u007fJB\u0006\u000f`^u6/&=x\u001b`|zi\u0002\u001au-/?yDm:9\u0007",
         "Ys\u0003?9\u001b\u001bs\f(T\u0018\u000fqR#8*[5\u000buTF\u001c<I)2\u0004\u001c3^Do\u0003Sv_\"-\u0003\\a2",
         "r<Lc\u0011L2=\u00124o\u001d+`N`\u0006\u0011\u0012nNp\u0002wriMj\u000b\u0016qd\u0013bo",
         "\"\u0004bh\u001f0c\u000bbz|$>JPG-*@[j[\u001a r\u0005eg\u001d<\\7Ub0;N\b0j\u0001{^-U{0'j\u000ftx5\n}#u<\u001d=o44zE>y4=X\u0019\u0004Y7N?'=-\u001bmX\u0016,U=}^,\u0018H\u0003Jl\u001f\u0013i#k^\u0000\u001a|\u0018w8C\u0007X\u0007I\u0007C;+Wui\u001d'y\u0018\f6F\"k\u001csl\u0015;qf",
         "r*=>\u001a\thb}.pT`$e \u001cf4h<~J1};|&I\u000em=nyp",
         "\u0001\u001cg\u001e\u0019C\u001c\u0001m\u0017e\u001c\u001e\u000b9*\f\u001c\u0004\u0000V\t\u0007\u0015\u0018\u0015?\u0016\n\ty",
         "\u0014z-Y{F\u000bk4O\u001aXV+\u0012^'\u007f\u0001g\u0010hwtFH\u000eQXT:9\u0005pvsEym\u0006F|8diO+\u0000\u0002?$j!FGZ:kp\u00015jovzc\u001b|?hgA\u0006W\u001f[*T'v\u0014V%|\u001dW\u0015tKp\u0019U/}{\u0005 `%\\C\fFK4\nQ\u0005&_/7#F\u0014ei\t'Z\u0011<UXdP\u0016?.\u0006|G\u0000\u0007",
         "?@BV\\\u000b Q[@=\u0015}\u0011@IZ\f\u001de\u007fJ\u007f(+`|f\u0007M\bgEQc\u0001\bQEyb\u001f;QfzCL=w[qw *]\u0001iE\u001b>sU\\A\u000e\u0013]_A\u0000\n\u0017A\u0007\u0003@J-e\u0000gE=)F\u0000wy\u000b;A_US:\u0015Tg\u0002x!l\u0002WCP\u001e ph8\u0006\u000e`FW^D\u000eoQ:\u0001F\u001e3\u0001\u0004\u0005Z\u001bj=UFP\u001ciF\u000b^G\nQ",
         ";p\u0015\rYUcqJ\u000e;\r&VKHG\u001d]%@W\\\b<&M\tTl",
         "\u0002+\rI\u0019B\u0003:R\r\u007fX\u0017\u0017\u0007I\u0003Hld\fV\u0018]\rg\u0001\b\u00109",
         ")\u001d'\u0001x\u0017l\u001a%\u000b\u0018O>\f5\u0007t}jIl_%*?\u0001*\u001b)W8\u0015>\r\u0018",
         ",j\u007f(\u001a7!ap9\u007f>pmu=\u0013\f$)-jC[,j\u007f(\u001a7!ap9\u007f",
         "qf<t+lnw%bJr37uz\u0013f^~\"Et.dt\nd.Y$F#\\\u0006+{k=+&p@! \\%i&v\u001ay;yCj8x\u0018y\\\\{@\u0007t~a\u001bxvmvZ.v&)Ci}H+ka\\?u\u0017Iaq\"%\u0005O/v\u001cG0F@y\u0018b\u0011vQ+'\u001a$fpc\"a%w/'D#1y}'z'-|$\u001bzt-p{zyysx\u001f",
         "sJ\u0016-$[l[\u000f;EE1\u001b\u001f*\u0007ZE\u000f.\u0006\u0014\u007fZQ12\u0017\u007f{p\u001e\u0003tPOY?'\u0015Z,^#\u000e\u0019L'^09\u007f\u0010pM\u0017x\u000ei]Z+\u0005#BB^03\u0019@bO\u0007\u0004x\u001a}f!\r\u001aaOzP\u0004\u001fXZ\u000f)3\u0002R\"oR\u00044|#Y51z\u001dtH1C+QrO\b8*@-\u000bnz>N\u007f\u000bP~\"K&7\u0001=(L%L_%?Z\u001d",
         "O\u001agAd\n\n\u001deK\u0004RX\u000buGh`\nL-\u001087\u000e\t$[iQL\t+L\u0004",
         "5XIV8Sh^\u001a\u000e[Yd^\u0014\u00116#4T\u0016U!Mb\u0007J\u0001[\u001ef^I\u00155H5\u0002\u001do",
         "\u0001G\u001d=zeD@\u001f7\u001a=\u0016V\u000f;v\u000fB\u0013Vc$X\u0017[\u0010'+%\u0010O\u00041\u001a",
         "Fmwoe7@(\u007f!^4CT{$\"HJ/yb=(^t$>^",
         " \u0003:\u001av: _+\u0017\u0012&tC-\rC)6+%\u000bX/\u0001T?\u0010w1*=;\u0003R$\u0012\b9&x\u001e\u001fR/,x\u0013\t#'\u0004[\u001bb\u0003\u0011:h\"b&=\u0017K% _\u0005\u0018(=\u001a\u0013\r\u000e#*9\u001d80|;\u0017\f-\u0019(3!\u0004\u0007Y#r6\u0004=UI\u0006hSq-u\u0012&\t1ho!5\u000e9\u0001p,)o"
      };
      q = var6;
      String[] var7 = new String[138];
      var7[1] = "java/lang/Long";
      var7[2] = "java/lang/Integer";
      var7[9] = "java/lang/Boolean";
      var7[18] = "java/lang/Float";
      var7[20] = "java/lang/Double";
      var7[24] = "java/lang/Void";
      r = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AntiPearl";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Stops ender pearls mid-air.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "pearlblocker";
   }

   record MioType0643(List a, long b) {
   }
}
