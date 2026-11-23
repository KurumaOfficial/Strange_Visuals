package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import java.awt.Color;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.MapColor;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.block.MapColor.Brightness;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BedBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.DecoratedPotBlockEntity;
import net.minecraft.block.entity.DispenserBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.HopperBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LazyEntityReference;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import net.minecraft.world.EntityView;
import net.minecraft.world.World;

public final class MioType1096 implements MioContract1416 {
   private final ESPModule m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu;
   private final HashMap m$$UVjyTHF0ik0vZFdhyMi2eUkMOtsPZKWJLD3Qo7Y04hesoNTxCvO8zgxDYPgTI9Pk6iWBG6VQEFboIuSNe92Qj4wO67Js22905 = new HashMap();
   private static int protectionSeed = -1320982876;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] g;
   private static final Long[] h;
   private static final Object[] i;
   private static final String[] j;

   public MioType1096(ESPModule var1) {
      this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu = var1;
   }

   public boolean m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(Entity var1, int var2) {
      if (var1 != null) {
         Entity var5 = var1;
         if (var5.getBoundingBox() != null) {
            Entity var6 = var1;
            Box var10000 = var6.getBoundingBox();
            long var7 = 4591870180066957722L;
            double var10 = 0.1;
            Box var9 = var10000;
            var10000 = var9.expand(var10);
            int var12 = ((-1377410834 + (protectionSeed - var2) >>> 6 | -1377410834 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
            int var14 = Integer.reverseBytes(var12) ^ protectionSeed;
            Box var13 = var10000;
            if (!MioType0626.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var13, var14)) {
               return false;
            }

            GameRenderer var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
            Camera var16 = var15.getCamera();
            Vec3d var3 = var16.getCameraPos();
            if (var1 instanceof ItemEntity) {
               Entity var17 = var1;
               Vec3d var26 = var17.getEntityPos();
               Vec3d var19 = var3;
               Vec3d var18 = var26;
               double var27 = var18.distanceTo(var19);
               MioType0042 var20 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$mYQt9Mom4OMonu59BpXsF0AGp52p7tHJ9KIav23lGFxbTPuSrehmKxHEHMZAE1n7ONgeNwtoehuR1IIbmypzKQHwv6UFUe0kb;
               Integer var21 = (Integer)var20.getValue();
               if (var27 > var21.intValue()) {
                  return false;
               }
            }

            if (var1 == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
               return false;
            }

            Entity var22 = var1;
            MioEnum0176 var4 = MioEnum0176.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(var22);
            if (var4 != null) {
               ESPModule var24 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu;
               MioEnum0176 var23 = var4;
               if (var23.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var24)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockEntity var1) {
      if (var1 == null) {
         return false;
      }

      if (var1 instanceof ChestBlockEntity) {
         MioType0042 var2 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$lHC5MWFEiZD5k0kBrZhDxO9PErNaVfCJhUZIY2DfUlTkvq6Dn8LyEYaIqyvwmymFakg1U1uQej5FMhKCUZQ1TGernm1dcmQZe;
         Boolean var3 = (Boolean)var2.getValue();
         if (var3) {
            return true;
         }
      }

      if (var1 instanceof BarrelBlockEntity) {
         MioType0042 var4 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$Lq3H1UKVEr5oJKUDcxPzabuujefagmBMe1kWRxcFUuZ9pUxj2M2vBki69yH4i8bxsc3ZoHHOWnDV4sqkogosiGjesKpxoLowg;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5) {
            return true;
         }
      }

      if (var1 instanceof BedBlockEntity) {
         MioType0042 var6 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$mauQQgvwjSJ35ptNNyvfptKpFTPkMSH5UNsLmUtStDt4XIP9e8RZhCfoMbo2ZcNFMUVd5XQbvP8lSbFC00GSJHSsdZNXgAMr8;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7) {
            return true;
         }
      }

      if (var1 instanceof EnderChestBlockEntity) {
         MioType0042 var8 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$mt09W8xDkdYwTRuYj3rhvkTpFtwSHh1UPQjMYvBUN0BEwqKPaiv4EGHYPABpcq8i1jR6bbYM9M5cZeThFJPpp0jUjPsdYSfoq;
         Boolean var9 = (Boolean)var8.getValue();
         if (var9) {
            return true;
         }
      }

      if (var1 instanceof ShulkerBoxBlockEntity) {
         MioType0042 var10 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$rkDqi6R6d7E7R9MtnFIVelogWHtdz1jVeYWsLt36h1pVQ2SXXsgo7YKeqUACxEis6CtTA88qFMTrVceODLVVHquPFBWqe853A;
         Boolean var11 = (Boolean)var10.getValue();
         if (var11) {
            return true;
         }
      }

      if (var1 instanceof AbstractFurnaceBlockEntity) {
         MioType0042 var12 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$heTywno7itIelm9qCsY4yqMtQHPVzDUgVZP7lZZhk4ZccUC5vatGVbjXb8JAFYtgZ6hCZVlvK7iIupOjTCbMXC1qDk1G7FrBT;
         Boolean var13 = (Boolean)var12.getValue();
         if (var13) {
            return true;
         }
      }

      if (var1 instanceof DispenserBlockEntity) {
         MioType0042 var14 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$4SF2QwHXXvjPmQXmcI7vAfMfBXMctrxxwaEGyDflwcD9Tp85enzoTVB85H7HMZymXZtqMIECTExbv0xIgu9pSSp1TOiNX8vFq;
         Boolean var15 = (Boolean)var14.getValue();
         if (var15) {
            return true;
         }
      }

      if (var1 instanceof HopperBlockEntity) {
         MioType0042 var16 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$cnbjtCaABqsFnp9livubC2voso7wSudsaX45U0LTd7DYz4JyCi9PPvdgYfK29fq7LFyUBmi7eEmz69rJ78yCbqwFtG6lShGMY;
         Boolean var17 = (Boolean)var16.getValue();
         if (var17) {
            return true;
         }
      }

      if (var1 instanceof SignBlockEntity) {
         MioType0042 var18 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$pWfqOvbNslAl5Wn3Rl0XMj50AfKmcFuzzKJmLyzTlzJXF15qqjHLIKPJJVH8oHlpw1EZUlAaRoTjMddyUyGUhbUBeCnR9mpdM;
         Boolean var19 = (Boolean)var18.getValue();
         if (var19) {
            return true;
         }
      }

      if (var1 instanceof DecoratedPotBlockEntity) {
         MioType0042 var20 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$Njcx1XE6z3aToQut2RuhMwAv3XDquu0LmsLGvDcmInEonOWOm4C0fzfIiuXzo9MsUx9kR5koNtXkLZwFaCdBgRqSJq2FEYSBO;
         Boolean var21 = (Boolean)var20.getValue();
         if (var21) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$ljJWjHyAz4vQawTZrghmJYn50w8KEqmYLcR9Unr7sTyklCBfWAypJigC0w2XpnM6raEekanG3eCBhQsUARTXLEgik4v3wHRST(int var1) {
      MioType0042 var2 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$lHC5MWFEiZD5k0kBrZhDxO9PErNaVfCJhUZIY2DfUlTkvq6Dn8LyEYaIqyvwmymFakg1U1uQej5FMhKCUZQ1TGernm1dcmQZe;
      Boolean var3 = (Boolean)var2.getValue();
      if (!var3) {
         MioType0042 var4 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$mt09W8xDkdYwTRuYj3rhvkTpFtwSHh1UPQjMYvBUN0BEwqKPaiv4EGHYPABpcq8i1jR6bbYM9M5cZeThFJPpp0jUjPsdYSfoq;
         Boolean var5 = (Boolean)var4.getValue();
         if (!var5) {
            MioType0042 var6 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$rkDqi6R6d7E7R9MtnFIVelogWHtdz1jVeYWsLt36h1pVQ2SXXsgo7YKeqUACxEis6CtTA88qFMTrVceODLVVHquPFBWqe853A;
            Boolean var7 = (Boolean)var6.getValue();
            if (!var7) {
               MioType0042 var8 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$mauQQgvwjSJ35ptNNyvfptKpFTPkMSH5UNsLmUtStDt4XIP9e8RZhCfoMbo2ZcNFMUVd5XQbvP8lSbFC00GSJHSsdZNXgAMr8;
               Boolean var9 = (Boolean)var8.getValue();
               if (!var9) {
                  MioType0042 var10 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$pWfqOvbNslAl5Wn3Rl0XMj50AfKmcFuzzKJmLyzTlzJXF15qqjHLIKPJJVH8oHlpw1EZUlAaRoTjMddyUyGUhbUBeCnR9mpdM;
                  Boolean var11 = (Boolean)var10.getValue();
                  if (!var11) {
                     MioType0042 var12 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$4SF2QwHXXvjPmQXmcI7vAfMfBXMctrxxwaEGyDflwcD9Tp85enzoTVB85H7HMZymXZtqMIECTExbv0xIgu9pSSp1TOiNX8vFq;
                     Boolean var13 = (Boolean)var12.getValue();
                     if (!var13) {
                        MioType0042 var14 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$cnbjtCaABqsFnp9livubC2voso7wSudsaX45U0LTd7DYz4JyCi9PPvdgYfK29fq7LFyUBmi7eEmz69rJ78yCbqwFtG6lShGMY;
                        Boolean var15 = (Boolean)var14.getValue();
                        if (!var15) {
                           MioType0042 var16 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$heTywno7itIelm9qCsY4yqMtQHPVzDUgVZP7lZZhk4ZccUC5vatGVbjXb8JAFYtgZ6hCZVlvK7iIupOjTCbMXC1qDk1G7FrBT;
                           Boolean var17 = (Boolean)var16.getValue();
                           if (!var17) {
                              return false;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return true;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MioType1208 var1, String var2, Vec3d var3, float var4, Color var5, Color var6
   ) {
      GameRenderer var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var10 = var9.getCamera();
      Vec3d var10000 = var10.getCameraPos();
      double var13 = var4;
      Vec3d var12 = var3;
      Vec3d var11 = var10000;
      double var7 = MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var12, var13);
      if (var6 != null) {
         MioType1208 var15 = var1;
         MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var15.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7(),
               var3,
               0.0F,
               0.0F,
               MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var2),
               MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt(),
               var7,
               var6
            );
      }

      MioType1208 var16 = var1;
      MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var16.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7(),
            var2,
            var3,
            0.0F,
            0.0F,
            var7,
            var5,
            true
         );
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(UUID var1) {
      try {
         HttpClient var2 = HttpClient.newHttpClient();

         try {
            Builder var10000 = HttpRequest.newBuilder();
            UUID var7 = var1;
            String var10003 = var7.toString();
            String var10 = "";
            String var9 = "-";
            String var8 = var10003;
            URI var12 = new URI(
               new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8.replace(var9, var10))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$0())
            );
            Builder var11 = var10000;
            var10000 = var11.uri(var12);
            ChronoUnit var15 = ChronoUnit.SECONDS;
            long var13 = 3L;
            Duration var17 = Duration.of(var13, var15);
            Builder var16 = var10000;
            Builder var18 = var16.timeout(var17);
            Builder var19 = var18.GET();
            HttpRequest var3 = var19.build();
            BodyHandler var22 = BodyHandlers.ofString();
            HttpRequest var21 = var3;
            HttpClient var20 = var2;
            CompletableFuture var47 = var20.sendAsync(var21, var22);
            TimeUnit var26 = TimeUnit.SECONDS;
            long var24 = 15L;
            CompletableFuture var23 = var47;
            CompletableFuture var27 = var23.orTimeout(var24, var26);
            HttpResponse var4 = (HttpResponse)var27.join();
            HttpResponse var28 = var4;
            String var29 = (String)var28.body();
            JsonElement var30 = JsonParser.parseString(var29);
            JsonObject var5 = var30.getAsJsonObject();
            String var32 = recoveredText$1();
            JsonObject var31 = var5;
            if (var31.has(var32)) {
               String var34 = recoveredText$1();
               JsonObject var33 = var5;
               JsonElement var35 = var33.get(var34);
               String var6 = var35.getAsString();
               String var38 = var6;
               UUID var37 = var1;
               HashMap var36 = this.m$$UVjyTHF0ik0vZFdhyMi2eUkMOtsPZKWJLD3Qo7Y04hesoNTxCvO8zgxDYPgTI9Pk6iWBG6VQEFboIuSNe92Qj4wO67Js22905;
               var36.put(var37, var38);
            }
         } catch (Throwable var44) {
            if (var2 != null) {
               try {
                  HttpClient var40 = var2;
                  var40.close();
               } catch (Throwable var43) {
                  var44.addSuppressed(var43);
               }
            }

            throw var44;
         }

         if (var2 != null) {
            HttpClient var39 = var2;
            var39.close();
         }
      } catch (Exception var45) {
      }
   }

   public String m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(Entity var1, int var2) {
      UUID var3 = null;
      if (var1 instanceof EnderPearlEntity var4) {
         EnderPearlEntity var6 = var4;
         if (var6.getOwner() != null) {
            EnderPearlEntity var7 = var4;
            Entity var8 = var7.getOwner();
            Text var9 = var8.getName();
            return var9.getString();
         }
      }

      if (var1 instanceof TameableEntity var5) {
         TameableEntity var10 = var5;
         if (var10.getOwnerReference() != null) {
            TameableEntity var11 = var5;
            LazyEntityReference var12 = var11.getOwnerReference();
            var3 = var12.getUuid();
         }
      }

      if (var3 != null) {
         UUID var14 = var3;
         ClientWorld var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         PlayerEntity var29 = ((EntityView)var13).getPlayerByUuid(var14);
         if (var29 != null) {
            PlayerEntity var15 = var29;
            GameProfile var16 = var15.getGameProfile();
            String var31 = var16.name();
            String var19 = var31;
            UUID var18 = var3;
            HashMap var17 = this.m$$UVjyTHF0ik0vZFdhyMi2eUkMOtsPZKWJLD3Qo7Y04hesoNTxCvO8zgxDYPgTI9Pk6iWBG6VQEFboIuSNe92Qj4wO67Js22905;
            var17.putIfAbsent(var18, var19);
            return var31;
         }

         UUID var21 = var3;
         HashMap var20 = this.m$$UVjyTHF0ik0vZFdhyMi2eUkMOtsPZKWJLD3Qo7Y04hesoNTxCvO8zgxDYPgTI9Pk6iWBG6VQEFboIuSNe92Qj4wO67Js22905;
         if (var20.containsKey(var21)) {
            UUID var23 = var3;
            HashMap var22 = this.m$$UVjyTHF0ik0vZFdhyMi2eUkMOtsPZKWJLD3Qo7Y04hesoNTxCvO8zgxDYPgTI9Pk6iWBG6VQEFboIuSNe92Qj4wO67Js22905;
            return (String)var22.get(var23);
         }

         Object var26 = null;
         UUID var25 = var3;
         HashMap var24 = this.m$$UVjyTHF0ik0vZFdhyMi2eUkMOtsPZKWJLD3Qo7Y04hesoNTxCvO8zgxDYPgTI9Pk6iWBG6VQEFboIuSNe92Qj4wO67Js22905;
         var24.put(var25, var26);
         UUID var30 = var3;
         ExecutorService var10000 = m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB;
         Runnable var28 = () -> {
            UUID var3x = var30;
            MioType1096 var2x = this;
            var2x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x);
         };
         ExecutorService var27 = var10000;
         var27.submit(var28);
      }

      return null;
   }

   public int m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Entity var1, boolean var2) {
      Entity var7 = var1;
      MioEnum0176 var3 = MioEnum0176.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(var7);
      if (var3 == null) {
         return -1;
      }

      MioType0042 var4 = var2
         ? this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$s5gLBLp1bLOJw8o4WUDSO8MqAU5fDQsLNrxtHbejz7QqiNaxkLn94uADu5lEuJlv6P0UPKaBQMBgSgVLA0siRvvByWGioNtIX
         : this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu.m$$2EcEWEKzh8cF7ujr8yqFyUQZtMUIShnsjfYLTInEvARNPapRuI2BNjAzuEl3jbUE6EyIBnngUDONUMuWlAEbzjhtmHbDFfKJZ;
      MioType0042 var10 = var4;
      ESPModule var9 = this.m$$8xO2UJ3kY7IzoIYDiw8ML2yquCZq6aGyKhjGCRkvTIhz6dK7I8WEyPFXGLAXQP0SegBPZeAinvGnnixsTtc27bZokZ1dJljUu;
      MioEnum0176 var8 = var3;
      int var5 = var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
      float var10000 = var1.age + MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      int var11 = 1094713344;
      float var12 = var10000 / 12.0F;
      var10000 = MioType1663.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var12);
      int var13 = var5;
      int var6 = (int)(var10000 * ColorHelper.getAlpha(var13));
      if (var1 instanceof EnderPearlEntity || var1 instanceof ExperienceBottleEntity) {
         int var14 = var5;
         var6 = ColorHelper.getAlpha(var14);
      }

      int var16 = var5;
      int var15 = var6;
      return ColorHelper.withAlpha(var15, var16);
   }

   public Color m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(BlockEntity var1, int var2) {
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockEntity var7 = var1;
      BlockPos var9 = var7.getPos();
      ClientWorld var8 = var10000;
      BlockState var3 = ((World)var8).getBlockState(var9);
      MioType1095 var31 = MioClient.m$$0tCdtTX37HC9xopoxJvSrwvzmUnTQmjHpBvp0geV2ca6eIp43nTGPeZo5fUEB92nW9gWzWexLroyb5nOvsnWypLmIQrpppdLt;
      BlockState var10 = var3;
      Block var10001 = ((AbstractBlockState)var10).getBlock();
      int var13 = (int)(-1965183869L ^ var2 >>> 8);
      Block var12 = var10001;
      MioType1095 var11 = var31;
      Color var4 = var11.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var12, var13);
      if (var4 != null) {
         return var4;
      }

      ClientWorld var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockEntity var14 = var1;
      BlockPos var17 = var14.getPos();
      ClientWorld var16 = var34;
      BlockState var15 = var3;
      MapColor var32 = ((AbstractBlockState)var15).getMapColor((BlockView)var16, var17);
      Brightness var19 = Brightness.HIGH;
      MapColor var18 = var32;
      int var5 = var18.getRenderColor(var19);
      if (var1 instanceof ShulkerBoxBlockEntity) {
         return new Color(
            1405440462 - (1320982875 | var2) ^ var2 >>> 1,
            0,
            ((-655589560 + (protectionSeed ^ var2) ^ 24) >>> 10 | (-655589560 + (protectionSeed ^ var2) ^ 24) << 22) - (var2 << 18) ^ 46468506
         );
      }

      if (var1 instanceof EnderChestBlockEntity) {
         int var10002 = ((522342654 + var2 >>> 5 | 522342654 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
         int var20 = -348928404;
         int var10003 = (Integer.reverseBytes(var20) ^ var2 - 37) + 43 << 16;
         int var21 = -348928404;
         int var22 = (var10003 | (Integer.reverseBytes(var21) ^ var2 - 37) + 43 >>> 16) ^ -1320982835;
         var10003 = Integer.reverse(var22) - 37;
         int var23 = -350566804;
         int var10004 = (Integer.reverseBytes(var23) ^ var2 - 37) + 43 << 16;
         int var24 = -350566804;
         int var25 = (var10004 | (Integer.reverseBytes(var24) ^ var2 - 37) + 43 >>> 16) ^ -1320982835;
         return new Color(var10002, var10003, Integer.reverse(var25) - 37);
      }

      if (var1 instanceof BedBlockEntity var6) {
         BedBlockEntity var26 = var6;
         DyeColor var27 = var26.getColor();
         MapColor var33 = var27.getMapColor();
         Brightness var29 = Brightness.HIGH;
         MapColor var28 = var33;
         var5 = var28.getRenderColor(var29);
      }

      Color var30 = new Color(var5, false);
      return var30.brighter();
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00cdbwd",
         "\u0007\u00c1\u00f1\u00b2\u00b7\u0012\u00c4\u0010!\u00adJ\u000f=\u0093\u008d\u0083w\u001fQ\u00ba\u00e0\u00b0M\u0092\u0003\u00b1)\u001c\u00a8k\u0091\u000f\u009fR\\$1\u00f0T4'HG\u00a7\u00c94\u0082\u00e8\n$\u00c4\u000e \u00d0^\u00f1\r\u001fo+",
         "6\u00f7\b\u00d6"
      };
      c = var0;
      String[] var1 = new String[3];
      d = var1;
      long[] var2 = new long[]{
         6225763244527637329L,
         7276166842932540985L,
         4963886222190955188L,
         183519768196649481L,
         7217272557004401028L,
         8352989825331075801L,
         -6320592604174115668L,
         -4698761277243706824L,
         -6573839874758952304L,
         7321537069503419180L,
         3672508959195164314L,
         -3117768591490185941L,
         -710502513108234401L,
         4520693061081680598L,
         -5058155408483161001L,
         8730114951186520568L,
         8259094630583805533L,
         -8056724351663094967L,
         3548696900621724715L,
         7109227113230428839L,
         -8060947783462490183L,
         8842992768288019311L,
         5663923384434462506L,
         -551583527535041080L,
         4639063040811684256L,
         -2775669242231394219L,
         7613852397360430559L,
         -6066822377541059125L,
         -3644279609386304534L,
         -1903942560288943410L,
         -350477147593984416L,
         -7048811121804603145L
      };
      e = var2;
      Integer[] var3 = new Integer[32];
      f = var3;
      long[] var4 = new long[]{
         6469263602109682108L,
         4477535359516696457L,
         2420680977805362458L,
         3308862847877177567L,
         2675116856101083648L,
         2324806342543707205L,
         -5128429230604906499L
      };
      g = var4;
      Long[] var5 = new Long[7];
      h = var5;
      Object[] var6 = new Object[]{
         "vP\u0010M+avP\u0007\u0011'nl\u001b\u0007\u000f'{kjUU~<",
         "\r\u00033u'%\r\u0003$)+*\u0017H$7+?\u00109vis{",
         "$z\u0002\u0019&%$z\u0015E**>1\u0015[*?9@G\u0004y}",
         "\u0007\u007fw\br\u000f\u0007\u007f`T~\u0000\u001d4`J~\u0015\u001aE2\u0016*^Z",
         "N^|\b7\u0005N^kT;\nT\u0015kJ;\u001fSd>\u0015b",
         "i%)-\u000fHw-3bthJ\u0000",
         "8\u001bT|\f:8\u001bC \u00005\"PC>\u0000 %!\u0011dTd",
         "_\u001b$\u0005W\u001a_\u001b3Y[\u0015EP3G[\u0000B!b\u001e\fB",
         "Hu]/kWCzL`\u0016OP}E)",
         "/\u001f\u000b\u0005=`1\u0017\u0011J[t6\u00160\u0005c",
         "PV#>K\f[Y2q*\u0002PR6+",
         boolean.class,
         ")V\u0013\u00073h X\u0010Npf?M\u0016E7ed~\u001fD;W8V\u0018@2b",
         "Z4\u001e487D<\u0004{u-^6\u001d'd'^!F\u0010n'S \u001c:d\u0011U'\u001e<u'",
         "}\u001b@l\u0010\u0010v\u0014Q#l\ty\u0014WoR\u0019",
         ":A\u000b)V\u0001$I\u0011f\u001b\u001b>C\b:\n\u0011>TS\u000e\r\u0000%R\u0018",
         "ji\u001a\u0016V\u0006d`]\u001eQ\u001d)a\u0010_z*pIQ\u0017t_HaqHS.hhe\u001dqQ1KP\u0010F8u;C\u000f\n\u0007e\u007f\\-v,IjR<}&E;A\u0011}&_HS\u0011^:tm`<~>B{]Cr Vn_:u^5k\\-\t0s\\~\u0017X\u000f3Y\u00036s\fS5q6~",
         long.class,
         int.class,
         "\b'x%\r1\b'oy\u0001>\u0012log\u0001+\u0015\u001d=<Vo",
         "W\rpk}\u001cW\rg7q\u0013MFg)q\u0006J77s\"E",
         "w-(\u0017(Qw-?K$^mf?U$Kj\u0017n\f}\u000f",
         "\no]GU\r\noJ\u001bY\u0002\u0010$J\u0005Y\u0017\u0017U\u001bZ\u000b\\",
         "6*G\u0010E_6*PLIP,aPRIE+\u0010\u0001\b\u0010\u0006",
         "RbJTy\rRb]\bu\u0002H)]\u0016u\u0017OX\fH \\",
         "Qm~\u007fm\u0018_d9wj\u0003\u0012et6`BwR8v@%h:6EP2o\\\n[e Va\u0005Bm=\u0004Z;P7&\u0004m5\\JA^M\u001ahBB\r;\u0002EF\u001ex]'aQ>Jr\u0019H`\u0004D0$ r\rYF(w=5[j\u001b[n/q\u007fe_s2Jy\u001b^h1~z aq",
         "ec\"\u0011\u0002'xvz3C*`p",
         "\u0006=6_Bu\r2'\u0010%w\u00189'[\u001e",
         "\u0003P1t/e\u0003P&(#j\u0019\u001b&6#\u007f\u001ejvlp<IV);1\u007f2\u0003pcv",
         "c\u0006qUk\u001dc\u0006f\tg\u0012yMf\u0017g\u0007~<7N>B",
         "{z&5}U{z1iqZa11wqOf@c\"\"\u000e",
         "GY~&WOLVoi;LBTm&\u0017",
         "\u0005zS<eW\u000bs\u00144bLFrYu<o&E\t\u000b?Y-uD&?\u0001Z-\u0015:@B\u0002o)\u001fZW[Z5\u0016DH\u001ax\u000e\u001f\u007fQ\u0011R12eu2o\u0016$VVPwM\"8P,sO\u0000mm\u001cK;eMS'|\u0019!J\n2L%\u0014Th!GD\u0017Es''K6}@\u0005p\u001a\u0018h",
         "e?7b\"Nk6pj%U&7=+~xglhy-vF\u000b|:\tX>iXd~X;k~A:MR\u0000nc\u0013O\\\u000b@K\u001eiL<ruxC](iF\u0003rf\fk_\u0005gJ\u0017(x'C@\toM?\u0014[\u0014SB\u0013\u0016L,VL'b[6UV2\u0018?\u001fi9\u001bV~mUf,",
         "5X|MdD;Q;Ec_vPv\u0004z\u001a\u0010x<O[L>d\u0006b<B T\bCF{6jkge\u0019\u001fT\u001bh5J\bu\u0019\u0018a}\u001f^\u001bWaG\"P\u0004iBF*\u0005#\u0012n\u0012\nE>zkx \\1n>Co\u0004\u0003B]C\u001fl3vw]\u0011e*io{\u0013w>ZNi.u`Xj",
         float.class,
         "z;\u0000\u0019-<z;\u0017E!3`p\u0017[!&g\u0001M\u000ftm",
         "NdwM\u0014>@m0E\u0013%\rl}\u0004<?sd\u0013nH\u001cGN\u001dS;\u001dPo\u0015Q-7\u0010liR8%R6\u0011\u0018+\u0001Q07N\u000f\u0002uG7u\u001f\u0015UW4i4+dn*B(\u000bAw?O\u0011\u0015Rf\n\u0016\u0016\u0006M7\u001cp\u0018\u001eYgkH8\u0016QBkU\u001ehz`jYD&\u0011Ilt\u0018",
         "6/~\u0017$T= oXLT3/|",
         "\u001a\u0003\u001d\u0019cz\u0015\u0016E\u00109`\u0000L#\f9d\"\u0007\u001a\r(g\u0004F)\r$x\u0014\u0007\u0019",
         "mqMu\b#bd\u0015|R9w>s`R=UuJaC>s",
         "\\xx\u0001H8Sm \b\u0012\"F7F\u0014\u0012&d|}\u0010\t8E|*\"\t2OQo\u000e\u0002:Sk}",
         "*\rzNWL%\u0018\"G\rV0BD[\rR\u0012\t\u007f_\u0016L3\t(m\u0016F9$mA\u001dN%\u001e",
         "Z|?V\\\u0001Vt>\u001d\u0015\tJ|<Vq\u001dV}\u0017\u0014^\u0003\\}&",
         "&x\u0014.R)-w\u0005a?--k1*\r0)w\u0001*",
         "oD\u0017>p'`QO7*=u\u000b)+*9FI\b:0=",
         void.class,
         "\u0019DfE\u0016{\u0007L|\n[a\u001dFeVJk\u001dQ>gWc\u0003IuPYl\u001f@VQL{\u0001@",
         "r>Op\u0016\u0018q2\\?|\u0019j>MxW\u0002",
         ".Kbf\u000bg0Cx)F}*IauWw*^:SL\u007f!\u007fznQ",
         "SWmJ\u0014\u0007\\B5~h ",
         "!Vc]\u000b:-^b\u0016B21V`]&&-WA\u0011\u00060!M",
         "\u001f2>G5|\u0014=/\bOx\u0007<?Gy|\u0010",
         "v\u0010o\t&\u0010u\u001c|F|\u0001q\u0001v\u001ai\b2%|\u0005x\u000bn\u0010u=f\rh",
         "n6i )\fb>hk`\u0004~6j \u0004\u0010b7To<\u0010h+",
         "f\u0007Hc?}i\u0012\u0010jeg|Hvvec^\u0003Mr~}\u007f\u0003",
         "2hlag/<a+i`4q`f(jw\u0019u4?H6\u00148.<~t2a*{c\u0013\u0007K\u0006X~'\nT\u0017kf\t1a\u0006I_!1uvk@$\u0019FrJT(\u001c|7=Hs)O\u000boi\u0003)t\u001byJ\u0018(N\u0007K;\u0015*~4\u007f9/\t}\u0004uH\u0005\tiu^T\u0002\u0019D\u0014;?",
         "_\rZCfe_\rM\u001fjjEFM\u0001j\u007fB7\u001cY8",
         double.class,
         "\u0000}Eq&#\u0000}R-*,\u001a6R3*9\u001dG\u0005ns~",
         "$\r'\\K($\r0\u0000G'>F0\u001eG297aA\u001e",
         "1x\\|I+1xK E$+3K>E1,B\u001fg\u0013",
         "{Cnw|ZpL\u007f8\u0016Yd@ts",
         "CH\u000b\u0014\u0017\u001bMAL\u001c\u0010\u0000\u0000@\u0001]3ATkm.N&ybR\u001f:8@\u0018\u001c\u001013a\u0019g \u0006!m\u001aK\u001d1GV\u0018U\u001e\u001a\u0013\u0017@a130FNg\b.FfCV\b\u0004\u0012Kx\u0011\u0011I>lZr\u001f\u0016.\u001dLjK*7\u001bND:;\u0019cXa:0MDCm\u0015\b=\u007fes\u0012;",
         "[Bb\u001b:'UK%\u0013=<\u0018JhR;\no\u0012\u0014:50NF\u001a\u0015\u001b&OD&G\u0015\u001d_d+\u00048\u001ee\u0017\u0019N$~lA\u0016=7}LQ)\u001a:\u001cRI=\u00011\u0004B~/\f0|xO\u000bBe\u000eqhu>\"1cC\u0002=* LC\u000b\u0006?\u001e\u0006pt\u00197;gt\u0005#\u0011yfbz\u0015:",
         "O{$\u001a#\u000fO{3F/\u0000U03X/\u0015RAd\u0001vQ",
         "{%\u0005)x++mW|\tp|+eqmlwWPiksb*\u0000#7t\u001a",
         "B~?|\u0017\\Vpn(yY\u000b\"|\u0000AZ|ox\b\u0015EL`==\u0000{i5l-\bqNe_p\u0014\u0001B45s9~^JH+\bUGUb \u0016\u0005lM=\u0015(\fVSD\u0002Ag\u0017kG\b&pg^> \u001d`\u0017Jl\u001f\u001fa\u001fMN|GdlQ\u007fr\u001fCAeg*\u0000\u0003\\JxM@\u0007\u001f`?s\u0006\rK>\u0005(\t\u0006\u0016`e<\u0007WB\u000e",
         "wm \u0001{\u001bk?4\u0000\u0004\fvx9\u0004h>$;h_\u0004\u0004!f2^<\u000b+g)c",
         "p}~j`iwczaQ0oo\bf-*Ut\fc68u\u0013)v33qny<o4\tt;=3:ui(;oQ",
         "lL\u0015W<a#\u000eN\u000b\\:tS\u00132c5*\fN\n3bb]u",
         "\u000fy*K&R\u001e\u007fz\u001aL\u0011\u0014zxF1\u0011uom_\"\u0016\u0005$|Nqm\u000fy*K&R\u001e\u007fz\u001aL",
         "JdRmJD]/Re6&df8LW\u001fO}TG\u000bM^^6Y\t-yy\rfSL\u001d^\u000eoGLy^S}\u007f/Q@9 I-iS\u0000vK\u0010b \u0003!x\u0019ny&gz\u000eyq4An\u000f\u007fNXWr\u0011`!\u000bgD\u001a\u001c]\u000e@f2N'8Fv\u001fjY\u0019$v\u0004@R)\u001d\\\n[l\u000e{D\u0017\u001cnivG\u0016Bf\u0014&\rJE\u001e",
         "\u0001&~\u000b8WR<c\u0001I\tP=\u007f\u0005%;\u0002z$^I\\]'!\u000fqUEz b",
         "y.C\u000fw\u0002?$\u0017QMY-i\u001b\u0006!k})D^M\u0001~u\u0006_/S!u\u0016a",
         "\u0004_F}*qP\u0002Y~b\u001fXL\u0010\u0013`GT-r\u0003Q Y\u000eX\u0019k]P\fErnZ{&`3v]S%_ Qz\u0000\u0005\u007f%) \u0002$z\u000f/E\f/\r\u0006IE{=\u00013}F\u0004#a<\u007fS\u0001:@\u0001OSL\u0000d=P&W:cz[\\F+Z}ovM\u0000_(bxt&^9\u0010&\u0003^\u0000'szT\u001a@;\u0010tL\u0002^;m$\u0006^YC/nG\n\u0006? !E\t<",
         "i\u0014'A\n,p\u000ev\u0002c*z\t\u000b\f\u001f4\\\u0012*\u001d\u00050\u0017\b)\u001cR%w\u00113M\u0011L",
         "t~\bBOQ,{N^~\u0006|f.V\u001a\u0014|\u001aORGW*\"\u001f\u0005\u000f\u0006\u0011",
         "\t\u001b/8jwW\u001c53iMZF'%\tr]\u0018uo1\"\nP$T",
         "x8< \u0012(\u007fl<&LY!i\u007fDI<xnj\"E#:=\u0004{\u0005#+:xtJ!(\u0000",
         "\u001a&sO?eHxp68k\u000b$nZ\n<Ku3\u000f]?L|g\fcyF(96",
         "M'x4gG\u001a=%k\u0017Z\u0019<xn{hJ~\"9(?N&vl+_\u001d0uf\u0017",
         "IbF1y)\f.\u0013~\u0019\"\u001f Hhu\u0010Kl\u00140!GI#G1)}ImHo\u0019{\u0015=A~\"(\u000f K\u000f",
         ",(g\t## 7%ZM?|5:\u000e&(\u00113g\u0000)7`75\\qEot9\u0003?4k&e[Mxtt0\t+tk6cg",
         "BPYL2}\u0011\u0016\u001aT;\f\u001e\u0006ZW'`,R\u001e\rz\fBPYL2}\u0011\u0016\u001aT;\fBWML}<\u0003\u001aZY'\f",
         "\u001cTBB\u00027\u0015K\u0002K?4\u001cLS\u001dS\u0006H\t\u000bC\u000fQ\u001dYJ\u0018@#\u0001\u000b^\u0019?",
         "\u000b/+E\u000e@\u001f!z\u0011`EBsk\u0005\u0007\\\"\u0007T\u0006\"x\u0014\u0002W*Z\u001d7\u0005n\u001d>Q73n5?O\u00043M6\u001e\u001c\u0002\u0015p=*p\u0015?*%\u0018K\u0001\u0011~\u0010\u001c^,?t\r]Z(#,O\u001d\u001a\u0012\u0007++\u0018m\u0016$+;$[\u0004#t\u0019\u000ej*6LN%qS`|\u000f\rN\u001f\u0012Ct\u0019\u0019\u0014>c\u000b\u0003CR/\u0011K\u0011Z\u0004emD^X\u0007_",
         "\u000f\u0012D3\u0014\u0019@P\u001fotG\n0E3\u0019G\r\u0010$<\n[\u0002\u000bB$\u0017\u001c\u0000lU3\u0010\u0010\r\u0012V?\rDp\u0013Z6\u0011@I\\\u0018mM ",
         "\r\u0017~\u0002Hu\u0007\bk_v|\u000e\u001be\b\u001aNYY?WJ\u0019\u0003\\bUL|\bZx\u000bv",
         "*u\r3x\u0003;s]b\u0012A*r2(mW6yYbi\u0004/\u0013H?-V:,Y9}\u0007P",
         "t\"Le<\fsf[xov(5\u000fUL'&K\u001eoP\u0010,y@`l\u00170WrPi:7EM5a\u000bwUhPp:+aJqs?\u0006vfp7\u00171dq1qO2rq8S\u0013\bRrK4-1&^hS\u001c ^xxU&\u0014CFOg\u0015\u001fbfnU\n\u0016w]r3I\u000bSBL\fM2v\u001d96M|yC\tsI$d\u0013io\tt|#",
         "\u0013&$QJ=\u0016#~\u0013u<J fD\u00141V\u0005w\\uh@\u007f$\u0016M8\u00177u-J&W, QEiU/\u001a",
         "p\u000f\u001cr*-y\u0017AsGs)\n\u0017Lzpy\u0001\u0014*vo;Rz",
         "\u000bo-]W?\t.$P;$\u00102/@G#\u0010S!\u001cV3\u0006\"#]_>j",
         "k\"b24Er83q]^x&bJ&Ts+\u000exa\u001e-2lg'L*@rb Zr lj:\u0019\u0015?pc8E,p28d%",
         "(m,KQC3ny\u000b-D&{!\u0014Avr>yJ\u0013!%\u007f?IRC!l:\u0018-",
         "8ZcG\u0011^d\u001d SQfd\tfJ\f\nV]+\u0016RV\u0001]'HW\u0006gXbV\u0004\u0006\u0001",
         "\u00055\rU};Pr\u0001\u000b:KXm\b\\H*@q2TN,A`\n^\u0002!Bq\u001cTd9_6\u001e3;wWqS\u0003z:@d\t3",
         "\t\u001b\u0015\u001d\u001dH[B\u0007\tm\u0002E\u0014\u000b\u001a\u0011yQD\u0001\u0001\u0002\t\u0001\u0010UJm\u0013\u0002\u0005\u0014\u0014\nBE\u000f\u001c{",
         "n\u0015*Ho\u0015(\u001f~\u0016UN:RrA9|h\u0015+\u0016d+n\u0015m]'Z=S.E.+",
         "\u0004\u0005F!r\r\u0015\u0003\u0016p\u0018X\u0003\u0002\u001d'\u0018IBXA9zV\u0004\nFK",
         "Q`f\"\u0017\u0014N&4%e\u0010G#\u0017g\u0004\u0012F1'\u001a\u001f\u0010\u001567%\u000e\u0016Eg]",
         "pTBS~\u0013xT\u0000_\u0012H:\u001dgoCFD\f]stLvRROsPX`bJ^WJ_\u0007Bo\u0017ZzbS^KnXCP[fytB\u0014sQkc\u0003R+R}c\npwh]`y\u0017IQ)LZpx@QjJvBtLT}Dq\u007fmt\\vnvxO@\u0010-k\\P~/+\u0016iJI^xP*R@/+\u0016iJI^xP*R@/+\u0011}J\u0006\u001fj\\j_\\/+\u0011}J\u0006\u001fj\\j_\\/",
         "p\u0014C\u0003?Sx\u0014\u0001\u000fS\b:]q6\t\u000fx\tV 2\u0001h5@\"\u0016\"q4F\u0016=\u0000(\u001ep@b\u000ez\u001cH 8\u0014/\u0001\u0004\u000f9\u0004mJW\u000f\f\u000fU#W!\")-*\u0000\u0007\u001f/x\u001fB@\u0003/PIz4\u0002TR6U\"\u0012*,=C-/\r/\u0017^\u001d\u000e*q\u001a\u00069\u001a\u0001p\u0012\u0007\u007f4\u0014,\u0013Q\u0003)\u0007*O:\u0018*Wt\u001aF\u00059Q(q",
         "\u0015#\u0004.LP\u0001-Uz\"U\\\u007fb_s[\"nXCDQ\u00100W\u007fCM>\u0002gznJ,=\u0002r_\n<\u0018gcnV\b:F`k{\u001f\u0016G$CL\r\u0001\u0006b\u001bO\u001b\u0001\u000f@Gu;\u0002|'yLO._@H]7\bOFri*6xtAb\u000b\u0016YF^k\u001e-E \u001dv:2{\u001f[\t\n2L`ASL#>zFH\rb\u0006\"C\u000e\u0011SUn@R\b.\u0005$\u001cUp",
         "|\bu\u007f>G/\u001evu\u0002B+\u0012{}npxP!$9'}\u0011t$2\u001d}_{z\u0002",
         "ZYIa=d\u001f\u0015\u001c.]o\f\u001bG81]Q\\\u001dg]d\u0019\u0019\u001d ?`\n\u001cL_3z\u001a\n\u001939e\u000fW'",
         "{%\u0018\u0004>W (\u0011\u0005E\\7e\\\u0004?H'\u0007@\u0005\u001b\t{yR\u0003\u000bd}'}%uA[\u0017N,~Cq.\u001f#\t\u0006I\u0002o+4BF\u0012^\u00168Dx\u0004\u0010\u000e'id2d\u0010\u0003\tb QVx^p\u0012B-xx+\"A\u0012u\u0007B'r^+[y\u0010B\u0003\u007fsK4yS7sq8\u001do%\u0002|s\u001a\n.\u0004f- \u00044[y1]T~\u0007~IAS(Dw8C\u0012!I\u001b",
         "\b\u0007\u00149E\u0010TPPyYsTTVeF\u001ff\u0000\u0012<\u001ds\b\u0005A~\u001cCIHVkFs\b\u0007\u00149E\u0010TPPyYs",
         "c3UV%13{\u0007\u0003Tqo?\u0006\u001d/f\u0002*\u001a\u00056s\u007fzPY1\u000bi0\t\u0005,v9zU\u0002T",
         "\u0000-\u0019\u001aY*\u0007y\u0019\u001c\u0007[Vx]~\u0002>\u0000{O\u0018\u000e!B(!\u0003\u0004dC\u007fL\u0015]`\u0003\u0015",
         "%3}G\u000e&s5g\u0014\u0012Cugr\"\u001d;dqs\u0002\u001b.p\u000b'A\u0003}rnqG\u0019.n\u000baF\t>,k}\u0006Y&\u001c",
         "5XG!fR:RF:[\u000f5\u001eE-7=a_\u0015pcj:\u001fE%?R)^\u001a{[\u0001)\u0000G2&Qc\\@J",
         "[(FlC\u001b\u00109W?8\fEPR|C\u0019L6Ja\u0004\u001b+i\u0000s\u0007\u001a\u001aj@~TV+ @|V\u0010[kQm\u0005k",
         "\rq\u001f-,\u0001\u001b(\u001bmF\u0003\u001d6i,\u0004\u0017\u0017,g=$\u0001\u001b6 n~T\u0014,Qi*T\u0012r ",
         ">&,fKvnn~3:62*\u007f-A!\u0015%n:AL4%p5B1do,2:'.6p/GwdjwW",
         "}KX(}AwTMuCH~GC\"/z)\u0005\u0019}~-pIH9%RmY\u001d5CCkE\u0019:!Gx@HE.\u0017qP\u001e}!\u001dpK#",
         "\u001a3J\u001c!a\u001f*\u0014^Md\u000f*\u0016\u0004!V\\oMYu\u0001\t'\u0014\u00015|YmH\u0006Mj\u00134\u0014\u001b0:Yh\u0013c",
         "\u0013x\u00193\u000f\u0016Wz@0n\u0010\u0006L\\#\u000f\u0011\u0007\u0017\\8\u0013\b\u000fwB0\tKh",
         "V\u0019II7I@@M\t]KF^?H\u0006XQC\u0010\\]\u0019N\u001b\u0018];\u0015QYK3",
         "S?qp.OJ% 3GDI:f,GP\u00124`q'LRdxA",
         "[.\u0014`D:[`\u001b>t|\u0007\n\u0007$\u0015f\u000fQF;Mn\u000e7J$\u000f=`",
         "+8=%!ir3&y\u001bz(/;+rv\u0011!;;v\u0010p9%,!l\u007fv'/\u001b",
         "6`$ ^O3yzb2J#yx8^xp<#d\n/%tz=JRu>&:2D?gz'O\u0014u;}_Y^,g`\"\t\u0014p`\u0018",
         "E\u0016U_\u0007\t\u0017IUO9\u0004\u0015Tn^C\n\u001eG5\u001f\\R\u0016FS\u0013C\u0010E(",
         "\u001c\u001e\u0002M\u0017e\u0019\u001bX\u000f(`O\u0002<\u000eE6\u001cE\u0004^\u0012~M~\u0003\\\u00111\u0019FS\u000bY`\"",
         "89\u000b)[\u0013eh\u0003$Cqd%@({7Cg\r\u0006a)0p\\tL*mb%\u0011m2eOW\fP\u0012SB\u0012\u0003\u001c:qW2#f\b{{=\u000fg\u0012K@\u0005s\u001b?Mp\u0003\u0017j4AN0&o\u0012agW7M3sVQ6\u0018A}V(-m<Gr6\u0013d\u001bz{\twz\u0010_1\u0012r H02\u000fv\u0011Lfe\\' ",
         ":&\u001c\u0001\u00105?c\u0002R\u0010Sfv\u0002]\u0017?T$G\u0004Mm\u0003\"EB\u000b!rq\u0003\u0001\u0013(\u0003",
         "[v\u0012\u0018 B^sHZ\u001fP\u0018j,[r\u0011[-\u0014\u000b%Y\n\u0016\u0013\t&\u0016^.C^nGe)A]!\u0013]y\u0016\u0015p(",
         "\u0012\\6/\u001ez\u0003Zf~t\n%f\t?\u0012z\u0002P6.\u0014*S:",
         "\u000fl\u0001K[uIfU\u0015a.[+YB\r\u001c\u000bg\u0003\u0014ar\bi\u0005A\u0002._-E]a",
         ":g,t\u0002g}&r<X\u0018{4o5\fC\u007f't(\u000e\u0018>8, \u000f~2'nsae8bo$\fsaf/N",
         "U\u0003\u0012_[8P\u0006H\u001dd*\u0016\u001fmM-8\u0010\u000eJ_dm\u0006Z\u0012\u0018\\=Q\u0012C#[?R]\u0017\u001b\u000bh\u001a\f,\u001c\tkUX\u0014L^#\u0004c"
      };
      i = var6;
      String[] var7 = new String[133];
      var7[11] = "java/lang/Boolean";
      var7[17] = "java/lang/Long";
      var7[18] = "java/lang/Integer";
      var7[35] = "java/lang/Float";
      var7[46] = "java/lang/Void";
      var7[58] = "java/lang/Double";
      j = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "https://sessionserver.mojang.com/session/minecraft/profile/\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "name";
   }
}
