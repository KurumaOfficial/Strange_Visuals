package me.mioclient;

import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class MioType0462 {
   private final Vec3d m$$4tfkOnxzKtUGSEkgupJcYRkTrzKbB0MQy2NC5ioBM2EhW5lEVHGlJcRergl1SoQRElukcTwOH536qsMJBP2hVOso1xYQOFRiH;
   private final Vec3d m$$zlAwlIwqPB0y5xppjWHLPI9QuYFPnwCaq8cHikZBuopxBED4jcp8YrrAR8YACv6RYwB8vUHjmiKep7Dm9rVJceXlEd0KrTuiH;
   private final ShapeType m$$RxVjBeNqpSX1BziYLfdAofJSh1qtNw1TBQ1OVxc8GUEvr2xQ3Gdgjzu5AhO0BWaSxnvRKxlix2KLJcYjiqxpKdEtRWLhYHlGq;
   private final FluidHandling m$$6mN44aITewFj9m7qPHRTK7kq9xrYy4WuzLrWnTv8PfMY7AW5hDzazslSpKAEFk85PhJ0MeQYJEQhsx9Kn3kZZ0BuXYWWneMmK;
   private final ShapeContext m$$sCYNkNFc9ZOJRiuPoLIZvOryNcpHA5Kft3muQLAuoceM9m8R87mTlelfsjpe7eUOiM22iGmSZZKANWHe3tlPi3NpRdkesM7Pz;
   private final MioContract1705 m$$I7zAe5M5ujYITOiMO4r7gqmSOw1KhngtgXwsU9x3TklnJZUMNBSsV5TgyEo320mgNXUTZmBp4JMEnPSzR7Z0dlt51cvpVMDkJ;

   public MioType0462(Vec3d var1, Vec3d var2, ShapeType var3, FluidHandling var4, Entity var5, MioContract1705 var6) {
      this.m$$4tfkOnxzKtUGSEkgupJcYRkTrzKbB0MQy2NC5ioBM2EhW5lEVHGlJcRergl1SoQRElukcTwOH536qsMJBP2hVOso1xYQOFRiH = var1;
      this.m$$zlAwlIwqPB0y5xppjWHLPI9QuYFPnwCaq8cHikZBuopxBED4jcp8YrrAR8YACv6RYwB8vUHjmiKep7Dm9rVJceXlEd0KrTuiH = var2;
      this.m$$RxVjBeNqpSX1BziYLfdAofJSh1qtNw1TBQ1OVxc8GUEvr2xQ3Gdgjzu5AhO0BWaSxnvRKxlix2KLJcYjiqxpKdEtRWLhYHlGq = var3;
      this.m$$6mN44aITewFj9m7qPHRTK7kq9xrYy4WuzLrWnTv8PfMY7AW5hDzazslSpKAEFk85PhJ0MeQYJEQhsx9Kn3kZZ0BuXYWWneMmK = var4;
      Entity var7 = var5;
      this.m$$sCYNkNFc9ZOJRiuPoLIZvOryNcpHA5Kft3muQLAuoceM9m8R87mTlelfsjpe7eUOiM22iGmSZZKANWHe3tlPi3NpRdkesM7Pz = ShapeContext.of(var7);
      this.m$$I7zAe5M5ujYITOiMO4r7gqmSOw1KhngtgXwsU9x3TklnJZUMNBSsV5TgyEo320mgNXUTZmBp4JMEnPSzR7Z0dlt51cvpVMDkJ = var6;
   }

   public Vec3d m$$sxZRtywKqPOYMm648Sri2KVz6mXphvQeQLTEtBwjIAv6cfap0qxOAQxEDcDluJftFtMNiVxzAKA10ZALmGxBKElfmmdhr5L7D(int var1) {
      return this.m$$4tfkOnxzKtUGSEkgupJcYRkTrzKbB0MQy2NC5ioBM2EhW5lEVHGlJcRergl1SoQRElukcTwOH536qsMJBP2hVOso1xYQOFRiH;
   }

   public Vec3d m$$eZcuGnTtFM3ZXfZPnisSEGw1l5M9NrNA7paYr2ysL2f240VpcRpUkZF1J4hXl3f7vFacQTzw71c2BZp006lrCSF7pZr42wXFc(int var1) {
      return this.m$$zlAwlIwqPB0y5xppjWHLPI9QuYFPnwCaq8cHikZBuopxBED4jcp8YrrAR8YACv6RYwB8vUHjmiKep7Dm9rVJceXlEd0KrTuiH;
   }

   public ShapeType m$$J8S8SMhpYbfbjtHyllf9LhSZkexjW5tQOyhJWSObwkQxwHAHdC012M1Oy86Ht0O3kB9Jd5Z1bqidNvypmyvQ9xEU6RZchlXvj(int var1) {
      return this.m$$RxVjBeNqpSX1BziYLfdAofJSh1qtNw1TBQ1OVxc8GUEvr2xQ3Gdgjzu5AhO0BWaSxnvRKxlix2KLJcYjiqxpKdEtRWLhYHlGq;
   }

   public FluidHandling m$$aToO49RLk2RTN5rWk6fhlH4nMt9Dgb0KV3b7oIMVSwgZgB25pmVHDIXpHIafDTOivCUBOAaM6qpJ9xw1yE8BnLASi9nUfazRZ(int var1) {
      return this.m$$6mN44aITewFj9m7qPHRTK7kq9xrYy4WuzLrWnTv8PfMY7AW5hDzazslSpKAEFk85PhJ0MeQYJEQhsx9Kn3kZZ0BuXYWWneMmK;
   }

   public ShapeContext m$$ZdXKEwwlzZKS1giOzCgos1BM0gmuAN4YUfmTEja9yKymAxEYwt5pcvQACcvQQl8HKISaf4GSAKMXtyT33Nu5ADGjnILRDOs0v(int var1) {
      return this.m$$sCYNkNFc9ZOJRiuPoLIZvOryNcpHA5Kft3muQLAuoceM9m8R87mTlelfsjpe7eUOiM22iGmSZZKANWHe3tlPi3NpRdkesM7Pz;
   }

   public MioContract1705 m$$qCZyJPX3UP1pJOnf3NOxGN9yvT104Zy4FS45le8dGHJRSd19q348PSj5wb474HopPVFYU72oxREIhTETbcCBUPWWfiobCwNBd(int var1) {
      return this.m$$I7zAe5M5ujYITOiMO4r7gqmSOw1KhngtgXwsU9x3TklnJZUMNBSsV5TgyEo320mgNXUTZmBp4JMEnPSzR7Z0dlt51cvpVMDkJ;
   }

   public VoxelShape m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockState var1, BlockView var2, BlockPos var3
   ) {
      ShapeContext var8 = this.m$$sCYNkNFc9ZOJRiuPoLIZvOryNcpHA5Kft3muQLAuoceM9m8R87mTlelfsjpe7eUOiM22iGmSZZKANWHe3tlPi3NpRdkesM7Pz;
      BlockPos var7 = var3;
      BlockView var6 = var2;
      BlockState var5 = var1;
      ShapeType var4 = this.m$$RxVjBeNqpSX1BziYLfdAofJSh1qtNw1TBQ1OVxc8GUEvr2xQ3Gdgjzu5AhO0BWaSxnvRKxlix2KLJcYjiqxpKdEtRWLhYHlGq;
      return var4.get(var5, var6, var7, var8);
   }

   public VoxelShape m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      FluidState var1, BlockView var2, BlockPos var3
   ) {
      FluidState var5 = var1;
      FluidHandling var4 = this.m$$6mN44aITewFj9m7qPHRTK7kq9xrYy4WuzLrWnTv8PfMY7AW5hDzazslSpKAEFk85PhJ0MeQYJEQhsx9Kn3kZZ0BuXYWWneMmK;
      VoxelShape var10000;
      if (var4.handled(var5)) {
         BlockPos var8 = var3;
         BlockView var7 = var2;
         FluidState var6 = var1;
         var10000 = var6.getShape(var7, var8);
      } else {
         var10000 = VoxelShapes.empty();
      }

      return var10000;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   public static class MioType0463 {
      private final Vec3d m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO;
      private final Vec3d m$$LGw0M8iBZFFf0sTjONVZ62E8tgVyZb6Px6apZz9q8gHtAOsoTo9S34nLJjbKf9CvxXzK9oK8OrOFAKZXwsxgt0dC7DlkiSH6r;
      private ShapeType m$$RxVjBeNqpSX1BziYLfdAofJSh1qtNw1TBQ1OVxc8GUEvr2xQ3Gdgjzu5AhO0BWaSxnvRKxlix2KLJcYjiqxpKdEtRWLhYHlGq = ShapeType.COLLIDER;
      private FluidHandling m$$6mN44aITewFj9m7qPHRTK7kq9xrYy4WuzLrWnTv8PfMY7AW5hDzazslSpKAEFk85PhJ0MeQYJEQhsx9Kn3kZZ0BuXYWWneMmK = FluidHandling.NONE;
      private Entity m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q = MinecraftClient.getInstance().player;
      private MioContract1705 m$$I7zAe5M5ujYITOiMO4r7gqmSOw1KhngtgXwsU9x3TklnJZUMNBSsV5TgyEo320mgNXUTZmBp4JMEnPSzR7Z0dlt51cvpVMDkJ = MioContract1705.m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ;

      public MioType0463(Vec3d var1, Vec3d var2) {
         this.m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO = var1;
         this.m$$LGw0M8iBZFFf0sTjONVZ62E8tgVyZb6Px6apZz9q8gHtAOsoTo9S34nLJjbKf9CvxXzK9oK8OrOFAKZXwsxgt0dC7DlkiSH6r = var2;
      }

      public MioType0462.MioType0463 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ShapeType var1) {
         this.m$$RxVjBeNqpSX1BziYLfdAofJSh1qtNw1TBQ1OVxc8GUEvr2xQ3Gdgjzu5AhO0BWaSxnvRKxlix2KLJcYjiqxpKdEtRWLhYHlGq = var1;
         return this;
      }

      public MioType0462.MioType0463 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(FluidHandling var1) {
         this.m$$6mN44aITewFj9m7qPHRTK7kq9xrYy4WuzLrWnTv8PfMY7AW5hDzazslSpKAEFk85PhJ0MeQYJEQhsx9Kn3kZZ0BuXYWWneMmK = var1;
         return this;
      }

      public MioType0462.MioType0463 m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(Entity var1) {
         this.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q = var1;
         return this;
      }

      public MioType0462.MioType0463 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract1705 var1) {
         this.m$$I7zAe5M5ujYITOiMO4r7gqmSOw1KhngtgXwsU9x3TklnJZUMNBSsV5TgyEo320mgNXUTZmBp4JMEnPSzR7Z0dlt51cvpVMDkJ = var1;
         return this;
      }

      public MioType0462.MioType0463 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MioContract1705... var1
      ) {
         MioContract1705[] var2 = var1;
         this.m$$I7zAe5M5ujYITOiMO4r7gqmSOw1KhngtgXwsU9x3TklnJZUMNBSsV5TgyEo320mgNXUTZmBp4JMEnPSzR7Z0dlt51cvpVMDkJ = MioContract1705.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var2
         );
         return this;
      }

      public MioType0462 m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR() {
         return new MioType0462(
            this.m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO,
            this.m$$LGw0M8iBZFFf0sTjONVZ62E8tgVyZb6Px6apZz9q8gHtAOsoTo9S34nLJjbKf9CvxXzK9oK8OrOFAKZXwsxgt0dC7DlkiSH6r,
            this.m$$RxVjBeNqpSX1BziYLfdAofJSh1qtNw1TBQ1OVxc8GUEvr2xQ3Gdgjzu5AhO0BWaSxnvRKxlix2KLJcYjiqxpKdEtRWLhYHlGq,
            this.m$$6mN44aITewFj9m7qPHRTK7kq9xrYy4WuzLrWnTv8PfMY7AW5hDzazslSpKAEFk85PhJ0MeQYJEQhsx9Kn3kZZ0BuXYWWneMmK,
            this.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q,
            this.m$$I7zAe5M5ujYITOiMO4r7gqmSOw1KhngtgXwsU9x3TklnJZUMNBSsV5TgyEo320mgNXUTZmBp4JMEnPSzR7Z0dlt51cvpVMDkJ
         );
      }
   }
}
