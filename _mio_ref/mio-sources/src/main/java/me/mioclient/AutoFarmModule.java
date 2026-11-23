package me.mioclient;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import net.minecraft.block.AttachedStemBlock;
import net.minecraft.block.AzaleaBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.block.MossBlock;
import net.minecraft.block.NetherWartBlock;
import net.minecraft.block.SaplingBlock;
import net.minecraft.block.StemBlock;
import net.minecraft.block.SugarCaneBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.state.State;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.BlockStateRaycastContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class AutoFarmModule extends Module {
   private MioType0042 m$$Sa7AhW5spwc4Gb4BZPWMBSqrkv2zTpf4JgFYpb018Gg9fZA0fozyUYB3GuhtL0tAenihI9MAPKMeydi921IJqDFj1jSmBmtxn;
   private MioType0042 m$$Volh7GhrIWbSiwOTZxJP8p53EtqqNYoDEhFNRz4XrTdhOoEtwr1AhgfnOFhyA5WxdytWZtQ7ciUjEf0ZxYfK8S0eXqaju1Ngl;
   public MioType0042 m$$N9hAweQuWftsBUpPuYFEZyXnlvCJz8nFcndVMW9GKDxgVGsZwjR0FNMBk1bp3xw7o9bwbInwL0IfNbxkFJZcKoiA4fIkMm4xT;
   private MioType0042 m$$y8xm2NXbC1GzhoOA4mPLxDf00bzCEHxaCs8sqkMg3ytIFp4bjZ948HFLVcQL1BzeuI1EqKqajEkZq39Kz1xtXzcHCs60Kbw8i;
   private MioType0042 m$$RfZc9XwOkc3Uo7E8EZhoGL1gDwS7Pts82qGdlUJ3KpAM7eGL2j9lqVK91F8iZiyhx0HWDAA4wC0NmtqiH7jaesi60svn6K5QR;
   private MioType0042 m$$2UOuar5tjlH29c2ltzN2UT8e6tEhqsuYxberCMhWa9jPVy0FioUpG41tQBMDYnxuZihHIAFGSidmdRfgS9C4bHr5LefPODK2r;
   private MioType0042 m$$sime5XZ81HRYN07zHUu8pH47orxqXFzrXZn9tnMjWetAkgIeQfhiZpHgMfn9jEz4fwKRMV0eBWaH7UTETb4VrWJLvlwfU3B90;
   private MioType0042 m$$nF0jWEV8OzwISh5cBmwI5lxWVhItvoV5RdAd9RBQEqjChvc0Qtq8idjLMyFkdQ5BzcNoZe8XTrPaqA5P2wIcvJ9V4jLRitsTH;
   private MioType0042 m$$yVOzrDi9AM3ng8bwTpAulU0AtOXCBRETD6GfeZH9vDUuwsgfu5gobr3YvWzkpBLqmQKeUwqIxHVDH1R2D6jnrp6JGpAJCMZkF;
   private MioType0042 m$$06hBlfkkp2eACgpfgSH1hockIQa8Q692kAneuUFvfMw11FIordDYUN1wziichVf0Ryvg68OVZ5hQioR9MwHEEC5Bs9noWRoRG;
   private MioType0042 m$$KfnVIsmtgkoge3oZuoueTIvgMr7vDBNd7EqpzQLNakdYcbTS1z7FiOv0e4efltAdKsnml9IaHzRoI2c0YsBNDdd6VZft7y54h;
   private MioType0042 m$$JyrarZeaheFQDVXzZRWFGkk86WZbDn2YI3P39AtdVC38iO5fMjaevEKSddrhQajGWQBtONuwSAMAfIOnuW6Q5SmatRddTyyqE;
   private MioType0042 m$$q7QPEz5msxpnM7t1vMUwzZ14mopW0dHeJVumUZ3OnBdVSCQ0FPmE8svLH7EdXdyffoShFLSbrZU4d1g7Ea5ZFlWi7HAxSJKee;
   private MioType0042 m$$j2bhX9qSxssbB0sZ7MgJb4kfqNpuWR8MXwdiCxeskcuSpjBq10Q6sSrgxqrW8u1tX3mMe3ciiEfmmw8SPh1GpjP7ruIzwhxzc;
   private MioType0042 m$$RzDsYSibQRlP0TbEtxeJQvhd3eFfgCLMGbRivxgk0yIY6RBGrkxXgh1JEeKVXJavrTJMhAlkaaCEpAJN5iu6KiPw2SBNyhIXO;
   private MioType0042 m$$tHTae3wYPtBsLp0jnqK7WqsQmZ2KM7aZw2mIyJ8cCsccRIkNXFwzZmEVJ3MzPUlWi8Cx1mj9poPkknE9OHQvh0XmYRMtmh86B;
   private MioType0042 m$$3LheOG1Xn8fgS49aKfX5AInYLGdKvn5nyjsE7mduVVPHAe2yT5xml71elTV6Qe9HXaIhpRJJOwuQOhCtHmJGvgSj2HBALpwAl;
   private MioType0042 m$$LeIsy3HIRZxMi68ZRYBnUkOvupQjIB4v48U4VUwxoBuvJoCB35HKtaSp0frDlt4puAMpTeJHXFKP2Wb1v8DJDizUMlicLm6ba;
   private MioType0042 m$$IGfPVE78thW1I5vhHvDcfiiVhbAKs6XAAEaD98iMRN65mqbRfzGpCnhjf5OLHKeJ9vS723KwHqwWaSZlO8DisHm6ICWFueRDI;
   private MioType0042 m$$vnvkAavci1Cxx15UkJ5As9DucTolSd6ENumGiVpBIQUrcqRi4CMv0Ss7DSUoHzY2jvv1AREEFZcleCu3VMI1FjOD2fBvCevng;
   private MioType0042 m$$RZy1valmeUy5INBp82Rwz6QfYNlKVNXY6bgi5uVYpcQMydahqlNwuITqP47F3IdJLh9j4bAUhJwfbnbwkpUetaz25ft1coRMr;
   private MioType0042 m$$M9TLbUPMeoL5IpJvdNC8xgFadVMs4IWVPzIPjKOy5o0yg23ez55ExKJ1cNTXiJANHYSQwh29Zn7jbsvEHFFfGvAVdsSfwQzjj;
   private final MioType0557 m$$A00uolvk5t8n0nkS8UjraRAg2sUIJC1W88ZVWQjU9jzlBefbI88tsnafdCoEaitoRJaj3UBYBIsl7VWRDBteSSnPxjwQI6AjM;
   private final MioType0557 m$$2a7mRpomzCLxX35qBCg1DW2jWtoZFWJJjn5wc9e1LldgpGjNtHc2B3bNBzkIdNYMcAv8AAI6dfs5INZYhTiLWHDZot8fFIL0S;
   private MioType1253.MioType1254 m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU;
   private int m$$ozJkAeLEzP70nCJ8gklYMCUsjoOxdmTIma10iYXGvRkeUDnLLsbofJXKT0PtHh2YV7GKbINuKKti45tNK4pT6I1Bpgq5hTQgZ;
   private static int protectionSeed = -1169034945;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoFarmModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      AutoFarmModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$A00uolvk5t8n0nkS8UjraRAg2sUIJC1W88ZVWQjU9jzlBefbI88tsnafdCoEaitoRJaj3UBYBIsl7VWRDBteSSnPxjwQI6AjM = new MioType0557();
      this.m$$2a7mRpomzCLxX35qBCg1DW2jWtoZFWJJjn5wc9e1LldgpGjNtHc2B3bNBzkIdNYMcAv8AAI6dfs5INZYhTiLWHDZot8fFIL0S = new MioType0557();
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0516 var1) {
      int var10000 = 13774;
      this.m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU = null;
      int var5 = 1517428458;
      int var2 = MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var5);
      MioType0042 var6 = this.m$$Sa7AhW5spwc4Gb4BZPWMBSqrkv2zTpf4JgFYpb018Gg9fZA0fozyUYB3GuhtL0tAenihI9MAPKMeydi921IJqDFj1jSmBmtxn;
      AutoFarmModule.MioEnum1585 var24 = (AutoFarmModule.MioEnum1585)var6.getValue();
      AutoFarmModule var8 = this;
      AutoFarmModule.MioEnum1585 var7 = var24;
      List var9 = var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8);
      Iterator var3 = var9.iterator();

      while (true) {
         Iterator var10 = var3;
         if (!var10.hasNext()) {
            break;
         }

         Iterator var11 = var3;
         BlockPos var4 = (BlockPos)var11.next();
         var10000 = this.m$$ozJkAeLEzP70nCJ8gklYMCUsjoOxdmTIma10iYXGvRkeUDnLLsbofJXKT0PtHh2YV7GKbINuKKti45tNK4pT6I1Bpgq5hTQgZ;
         MioType0042 var12 = this.m$$y8xm2NXbC1GzhoOA4mPLxDf00bzCEHxaCs8sqkMg3ytIFp4bjZ948HFLVcQL1BzeuI1EqKqajEkZq39Kz1xtXzcHCs60Kbw8i;
         Integer var13 = (Integer)var12.getValue();
         if (var10000 >= var13) {
            break;
         }

         int var16 = -621360542;
         BlockPos var15 = var4;
         AutoFarmModule var14 = this;
         Direction var10002 = var14.m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(var15, var16);
         int var20 = -242145742;
         Direction var19 = var10002;
         BlockPos var18 = var4;
         AutoFarmModule var17 = this;
         var17.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var18, var19, var20);
      }

      this.m$$ozJkAeLEzP70nCJ8gklYMCUsjoOxdmTIma10iYXGvRkeUDnLLsbofJXKT0PtHh2YV7GKbINuKKti45tNK4pT6I1Bpgq5hTQgZ = 0;
      if (this.m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU != null) {
         MioType0042 var21 = this.m$$Volh7GhrIWbSiwOTZxJP8p53EtqqNYoDEhFNRz4XrTdhOoEtwr1AhgfnOFhyA5WxdytWZtQ7ciUjEf0ZxYfK8S0eXqaju1Ngl;
         if (var21.getValue() == AutoFarmModule.MioEnum1588.SILENT) {
            MioType1253.MioType1254 var23 = this.m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU;
            int var22 = var2;
            MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22, var23);
         }
      }
   }

   private void m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(BlockPos var1, Direction var2, int var3) {
      BlockPos var10 = var1;
      ClientWorld var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var4 = ((World)var9).getBlockState(var10);
      Block var12 = Blocks.SUGAR_CANE;
      BlockState var11 = var4;
      boolean var5 = ((AbstractBlockState)var11).isOf(var12);
      Predicate<ItemStack> var10001 = var3x -> {
         ItemStack var4x = var3x;
         Item var10001x = var4x.getItem();
         int var7x = 2046695044;
         Item var6x = var10001x;
         AutoFarmModule var5x = this;
         if (var5x.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(var6x, var7x)) {
            ItemStack var8x = var3x;
            Item var12x = var8x.getItem();
            BlockState var11x = var4;
            BlockPos var10x = var1;
            AutoFarmModule var9x = this;
            if (var9x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10x, var11x, var12x)) {
               return true;
            }
         }

         return false;
      };
      boolean var14 = false;
      Predicate<ItemStack> lambdaLocal13 = var10001;
      this.m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         lambdaLocal13, var14
      );
      MioType1253.MioType1254 var15 = this.m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU;
      boolean var6 = var15.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S();
      MioType0042 var16 = this.m$$Volh7GhrIWbSiwOTZxJP8p53EtqqNYoDEhFNRz4XrTdhOoEtwr1AhgfnOFhyA5WxdytWZtQ7ciUjEf0ZxYfK8S0eXqaju1Ngl;
      if (var16.getValue() == AutoFarmModule.MioEnum1588.NONE) {
         MioType1253.MioType1254 var17 = this.m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU;
         if (!var17.m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O()) {
            var6 = false;
            this.m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU = null;
         }
      }

      MioType0042 var18 = this.m$$RfZc9XwOkc3Uo7E8EZhoGL1gDwS7Pts82qGdlUJ3KpAM7eGL2j9lqVK91F8iZiyhx0HWDAA4wC0NmtqiH7jaesi60svn6K5QR;
      Boolean var19 = (Boolean)var18.getValue();
      if (var19 && var6) {
         MioType1253.MioType1254 var22 = this.m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU;
         BlockPos var21 = var1;
         AutoFarmModule var20 = this;
         var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21, var22);
      } else {
         BlockState var23 = var4;
         Block var24 = ((AbstractBlockState)var23).getBlock();
         Item var43 = var24.asItem();
         int var27 = (2111936762 ^ protectionSeed & var3) - (protectionSeed ^ var3) ^ (protectionSeed | var3);
         Item var26 = var43;
         AutoFarmModule var25 = this;
         if (var25.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(var26, var27)) {
            BlockPos var30 = var1;
            BlockState var29 = var4;
            AutoFarmModule var28 = this;
            boolean var7 = var28.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29, var30);
            int var33 = (-778254781 - (protectionSeed & ~var3) ^ ~var3) - (protectionSeed & var3);
            Item var32 = Items.BONE_MEAL;
            AutoFarmModule var31 = this;
            Hand var8 = var31.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var32, var33);
            MioType0042 var34 = this.m$$sime5XZ81HRYN07zHUu8pH47orxqXFzrXZn9tnMjWetAkgIeQfhiZpHgMfn9jEz4fwKRMV0eBWaH7UTETb4VrWJLvlwfU3B90;
            Boolean var35 = (Boolean)var34.getValue();
            if (var35 && !var7 && var8 != null && !var5) {
               Hand var38 = var8;
               BlockPos var37 = var1;
               AutoFarmModule var36 = this;
               var36.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var37, var38);
            } else {
               boolean var42 = var7;
               Direction var41 = var2;
               BlockPos var40 = var1;
               AutoFarmModule var39 = this;
               var39.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var40, var41, var42);
            }
         }
      }
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      BlockPos var1, Direction var2, boolean var3
   ) {
      BlockPos var6 = var1;
      ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var7 = ((World)var5).getBlockState(var6);
      Block var4 = ((AbstractBlockState)var7).getBlock();
      if (!(var4 instanceof SaplingBlock)) {
         if (!(var4 instanceof MossBlock)) {
            if (var4 != Blocks.PUMPKIN_STEM && var4 != Blocks.MELON_STEM) {
               MioType0042 var8 = this.m$$nF0jWEV8OzwISh5cBmwI5lxWVhItvoV5RdAd9RBQEqjChvc0Qtq8idjLMyFkdQ5BzcNoZe8XTrPaqA5P2wIcvJ9V4jLRitsTH;
               Boolean var9 = (Boolean)var8.getValue();
               if (var9) {
                  MioType0557 var10000 = this.m$$A00uolvk5t8n0nkS8UjraRAg2sUIJC1W88ZVWQjU9jzlBefbI88tsnafdCoEaitoRJaj3UBYBIsl7VWRDBteSSnPxjwQI6AjM;
                  MioType0042 var10 = this.m$$yVOzrDi9AM3ng8bwTpAulU0AtOXCBRETD6GfeZH9vDUuwsgfu5gobr3YvWzkpBLqmQKeUwqIxHVDH1R2D6jnrp6JGpAJCMZkF;
                  Float var11 = (Float)var10.getValue();
                  double var10001 = var11.floatValue();
                  TimeUnit var15 = TimeUnit.SECONDS;
                  double var13 = var10001;
                  MioType0557 var12 = var10000;
                  if (var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var15)) {
                     if (!var3) {
                        MioType0042 var16 = this.m$$06hBlfkkp2eACgpfgSH1hockIQa8Q692kAneuUFvfMw11FIordDYUN1wziichVf0Ryvg68OVZ5hQioR9MwHEEC5Bs9noWRoRG;
                        Boolean var17 = (Boolean)var16.getValue();
                        if (var17) {
                           return;
                        }
                     }

                     Direction var20 = var2;
                     BlockPos var19 = var1;
                     ClientPlayerInteractionManager var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
                     var18.updateBlockBreakingProgress(var19, var20);
                     Hand var22 = Hand.MAIN_HAND;
                     ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     var21.swingHand(var22);
                     int var24 = -1036018400;
                     MioType0557 var23 = this.m$$2a7mRpomzCLxX35qBCg1DW2jWtoZFWJJjn5wc9e1LldgpGjNtHc2B3bNBzkIdNYMcAv8AAI6dfs5INZYhTiLWHDZot8fFIL0S;
                     var23.reset(var24);
                     this.m$$ozJkAeLEzP70nCJ8gklYMCUsjoOxdmTIma10iYXGvRkeUDnLLsbofJXKT0PtHh2YV7GKbINuKKti45tNK4pT6I1Bpgq5hTQgZ++;
                     int var26 = -1036018400;
                     MioType0557 var25 = this.m$$A00uolvk5t8n0nkS8UjraRAg2sUIJC1W88ZVWQjU9jzlBefbI88tsnafdCoEaitoRJaj3UBYBIsl7VWRDBteSSnPxjwQI6AjM;
                     var25.reset(var26);
                     MioType0042 var27 = this.m$$2UOuar5tjlH29c2ltzN2UT8e6tEhqsuYxberCMhWa9jPVy0FioUpG41tQBMDYnxuZihHIAFGSidmdRfgS9C4bHr5LefPODK2r;
                     Boolean var28 = (Boolean)var27.getValue();
                     if (var28) {
                        MioType0626 var35 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                        BlockPos var29 = var1;
                        Vec3d var36 = var29.toCenterPos();
                        int var31 = 628622988;
                        Vec3d var30 = var36;
                        float[] var37 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                           var30, var31
                        );
                        byte var34 = 0;
                        float[] var33 = var37;
                        MioType0626 var32 = var35;
                        var32.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33, var34);
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var1, MioType1253.MioType1254 var2
   ) {
      MioType1253.MioType1254 var4 = var2;
      MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4);
      BlockPos var5 = var1;
      BlockHitResult var3 = new BlockHitResult(var5.toCenterPos(), Direction.UP, var1, false);
      ClientPlayerInteractionManager var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      ClientPlayerEntity var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      MioType1253.MioType1254 var6 = var2;
      Hand var10002 = var6.c();
      BlockHitResult var10 = var3;
      Hand var9 = var10002;
      ClientPlayerEntity var8 = var10001;
      ClientPlayerInteractionManager var7 = var10000;
      var7.interactBlock(var8, var9, var10);
      ClientPlayerEntity var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      MioType1253.MioType1254 var11 = var2;
      Hand var13 = var11.c();
      ClientPlayerEntity var12 = var24;
      var12.swingHand(var13);
      int var15 = -1036018400;
      MioType0557 var14 = this.m$$2a7mRpomzCLxX35qBCg1DW2jWtoZFWJJjn5wc9e1LldgpGjNtHc2B3bNBzkIdNYMcAv8AAI6dfs5INZYhTiLWHDZot8fFIL0S;
      var14.reset(var15);
      this.m$$ozJkAeLEzP70nCJ8gklYMCUsjoOxdmTIma10iYXGvRkeUDnLLsbofJXKT0PtHh2YV7GKbINuKKti45tNK4pT6I1Bpgq5hTQgZ++;
      MioType0042 var16 = this.m$$2UOuar5tjlH29c2ltzN2UT8e6tEhqsuYxberCMhWa9jPVy0FioUpG41tQBMDYnxuZihHIAFGSidmdRfgS9C4bHr5LefPODK2r;
      Boolean var17 = (Boolean)var16.getValue();
      if (var17) {
         MioType0626 var25 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
         BlockPos var18 = var1;
         Vec3d var26 = var18.toCenterPos();
         int var20 = 628622988;
         Vec3d var19 = var26;
         float[] var27 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var19, var20);
         byte var23 = 0;
         float[] var22 = var27;
         MioType0626 var21 = var25;
         var21.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22, var23);
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, Hand var2) {
      MioType0042 var3 = this.m$$2UOuar5tjlH29c2ltzN2UT8e6tEhqsuYxberCMhWa9jPVy0FioUpG41tQBMDYnxuZihHIAFGSidmdRfgS9C4bHr5LefPODK2r;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         MioType0626 var10000 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
         BlockPos var5 = var1;
         Vec3d var10001 = Vec3d.ofBottomCenter((Vec3i)var5);
         int var7 = 628622988;
         Vec3d var6 = var10001;
         float[] var21 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var6, var7);
         byte var10 = 0;
         float[] var9 = var21;
         MioType0626 var8 = var10000;
         var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
      }

      ClientPlayerInteractionManager var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var11 = var1;
      BlockHitResult var15 = new BlockHitResult(Vec3d.ofBottomCenter((Vec3i)var11), Direction.UP, var1, false);
      Hand var14 = var2;
      ClientPlayerEntity var13 = var22;
      ClientPlayerInteractionManager var12 = var20;
      var12.interactBlock(var13, var14, var15);
      Hand var17 = var2;
      ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var16.swingHand(var17);
      int var19 = -1036018400;
      MioType0557 var18 = this.m$$2a7mRpomzCLxX35qBCg1DW2jWtoZFWJJjn5wc9e1LldgpGjNtHc2B3bNBzkIdNYMcAv8AAI6dfs5INZYhTiLWHDZot8fFIL0S;
      var18.reset(var19);
      this.m$$ozJkAeLEzP70nCJ8gklYMCUsjoOxdmTIma10iYXGvRkeUDnLLsbofJXKT0PtHh2YV7GKbINuKKti45tNK4pT6I1Bpgq5hTQgZ++;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var1, BlockState var2, Item var3
   ) {
      boolean var4 = var3 == Items.MELON_SEEDS || var3 == Items.PUMPKIN_SEEDS;
      if (var3 instanceof BlockItem var5) {
         BlockItem var10 = var5;
         Block var6 = var10.getBlock();
         int var13 = 1455874382;
         Block var12 = var6;
         AutoFarmModule var11 = this;
         if (var11.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var12, var13)) {
            TagKey var15 = BlockTags.DIRT;
            BlockState var14 = var2;
            if (!((AbstractBlockState)var14).isIn(var15)) {
               return false;
            }

            BlockPos var16 = var1;
            Box var74 = new Box(var16.up());
            ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var19 = ((Entity)var17).getBoundingBox();
            Box var18 = var74;
            if (var18.intersects(var19)) {
               return false;
            }

            TagKey var21 = BlockTags.DIRT;
            BlockState var20 = var2;
            if (((AbstractBlockState)var20).isIn(var21)) {
               ClientWorld var75 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               BlockPos var22 = var1;
               BlockPos var24 = var22.up();
               ClientWorld var23 = var75;
               BlockState var76 = ((World)var23).getBlockState(var24);
               Block var26 = Blocks.AIR;
               BlockState var25 = var76;
               if (((AbstractBlockState)var25).isOf(var26)) {
                  return true;
               }
            }

            return false;
         }

         if (var6 instanceof NetherWartBlock) {
            Block var28 = Blocks.SOUL_SAND;
            BlockState var27 = var2;
            if (((AbstractBlockState)var27).isOf(var28)) {
               ClientWorld var71 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               BlockPos var29 = var1;
               BlockPos var31 = var29.up();
               ClientWorld var30 = var71;
               BlockState var72 = ((World)var30).getBlockState(var31);
               Block var33 = Blocks.AIR;
               BlockState var32 = var72;
               if (((AbstractBlockState)var32).isOf(var33)) {
                  return true;
               }
            }

            return false;
         }

         if (var6 instanceof CropBlock) {
            var4 = true;
         }

         if (var6 instanceof SugarCaneBlock) {
            ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockPos var34 = var1;
            BlockPos var36 = var34.up();
            ClientWorld var35 = var10000;
            BlockState var65 = ((World)var35).getBlockState(var36);
            Block var38 = Blocks.AIR;
            BlockState var37 = var65;
            if (!((AbstractBlockState)var37).isOf(var38)) {
               return false;
            }

            TagKey var40 = BlockTags.DIRT;
            BlockState var39 = var2;
            if (!((AbstractBlockState)var39).isIn(var40)) {
               TagKey var42 = BlockTags.SAND;
               BlockState var41 = var2;
               if (!((AbstractBlockState)var41).isIn(var42)) {
                  return false;
               }
            }

            Type var43 = Type.HORIZONTAL;
            Iterator var7 = var43.iterator();

            while (true) {
               Iterator var44 = var7;
               if (!var44.hasNext()) {
                  break;
               }

               Iterator var45 = var7;
               Direction var8 = (Direction)var45.next();
               var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               Direction var47 = var8;
               BlockPos var46 = var1;
               BlockPos var49 = var46.offset(var47);
               ClientWorld var48 = var10000;
               FluidState var9 = ((World)var48).getFluidState(var49);
               var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               Direction var51 = var8;
               BlockPos var50 = var1;
               BlockPos var53 = var50.offset(var51);
               ClientWorld var52 = var10000;
               var2 = ((World)var52).getBlockState(var53);
               TagKey var55 = FluidTags.WATER;
               FluidState var54 = var9;
               if (var54.isIn(var55)) {
                  return true;
               }

               Block var57 = Blocks.FROSTED_ICE;
               BlockState var56 = var2;
               if (((AbstractBlockState)var56).isOf(var57)) {
                  return true;
               }
            }
         }
      }

      if (!var4) {
         return false;
      }

      Block var59 = Blocks.FARMLAND;
      BlockState var58 = var2;
      if (((AbstractBlockState)var58).isOf(var59)) {
         ClientWorld var68 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockPos var60 = var1;
         BlockPos var62 = var60.up();
         ClientWorld var61 = var68;
         BlockState var69 = ((World)var61).getBlockState(var62);
         Block var64 = Blocks.AIR;
         BlockState var63 = var69;
         if (((AbstractBlockState)var63).isOf(var64)) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockState var1, BlockPos var2) {
      BlockState var5 = var1;
      Block var3 = ((AbstractBlockState)var5).getBlock();
      if (var3 == Blocks.MOSS_BLOCK) {
         BlockPos var6 = var2;
         BlockPos var7 = var6.up();
         return !MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var7);
      } else {
         int var10 = 1455874382;
         Block var9 = var3;
         AutoFarmModule var8 = this;
         if (var8.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var9, var10)) {
            return false;
         } else if (var3 instanceof CropBlock var4) {
            BlockState var12 = var1;
            CropBlock var11 = var4;
            int var26 = var11.getAge(var12);
            CropBlock var13 = var4;
            return var26 == var13.getMaxAge();
         } else if (var3 instanceof NetherWartBlock) {
            IntProperty var15 = NetherWartBlock.AGE;
            BlockState var14 = var1;
            Integer var16 = (Integer)((State)var14).get((Property)var15);
            return var16 == 3;
         } else if (var3 instanceof SugarCaneBlock) {
            ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockPos var17 = var2;
            BlockPos var19 = var17.down();
            ClientWorld var18 = var10000;
            BlockState var25 = ((World)var18).getBlockState(var19);
            Block var21 = Blocks.SUGAR_CANE;
            BlockState var20 = var25;
            return ((AbstractBlockState)var20).isOf(var21);
         } else if (var3 == Blocks.PUMPKIN || var3 == Blocks.MELON) {
            return true;
         } else if (var3 instanceof StemBlock) {
            IntProperty var23 = StemBlock.AGE;
            BlockState var22 = var1;
            Integer var24 = (Integer)((State)var22).get((Property)var23);
            return var24 == 7;
         } else {
            return var3 instanceof AttachedStemBlock;
         }
      }
   }

   private Direction m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(BlockPos var1, int var2) {
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var3 = ((Entity)var7).getEyePos();
      BlockPos var8 = var1;
      BlockStateRaycastContext var4 = new BlockStateRaycastContext(var3, var8.toCenterPos(), var0 -> true);
      BlockStateRaycastContext var10 = var4;
      ClientWorld var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockHitResult var11 = ((BlockView)var9).raycast(var10);
      Direction var5 = var11.getSide();
      BlockPos var12 = var1;
      List var6 = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var12);
      Direction var14 = var5;
      List var13 = var6;
      if (!var13.contains(var14)) {
         List var15 = var6;
         if (!var15.isEmpty()) {
            List var16 = var6;
            return (Direction)var16.getFirst();
         }
      }

      return var5;
   }

   private Hand m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Item var1, int var2) {
      Predicate<ItemStack> var10001 = var1x -> {
         Item var3x = var1;
         ItemStack var2x = var1x;
         return var2x.isOf(var3x);
      };
      int var5 = (130320023 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
      Predicate<ItemStack> lambdaLocal4 = var10001;
      AutoFarmModule var3 = this;
      return var3.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(lambdaLocal4, var5);
   }

   private Hand m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(Predicate var1, int var2) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var5 = ((LivingEntity)var3).getMainHandStack();
      Predicate var4 = var1;
      if (var4.test(var5)) {
         return Hand.MAIN_HAND;
      }

      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var8 = ((LivingEntity)var6).getOffHandStack();
      Predicate var7 = var1;
      return var7.test(var8) ? Hand.OFF_HAND : null;
   }

   private boolean m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(Item var1, int var2) {
      if (var1 == Items.MOSS_BLOCK) {
         MioType0042 var5 = this.m$$M9TLbUPMeoL5IpJvdNC8xgFadVMs4IWVPzIPjKOy5o0yg23ez55ExKJ1cNTXiJANHYSQwh29Zn7jbsvEHFFfGvAVdsSfwQzjj;
         Boolean var6 = (Boolean)var5.getValue();
         return var6;
      }

      label101: {
         label122: {
            if (var1 instanceof BlockItem var3) {
               BlockItem var7 = var3;
               Block var4 = var7.getBlock();
               int var10 = (-2100245214 ^ var2 >>> 4) - 381172480 ^ protectionSeed & var2;
               Block var9 = var4;
               AutoFarmModule var8 = this;
               if (var8.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var9, var10)) {
                  MioType0042 var11 = this.m$$RZy1valmeUy5INBp82Rwz6QfYNlKVNXY6bgi5uVYpcQMydahqlNwuITqP47F3IdJLh9j4bAUhJwfbnbwkpUetaz25ft1coRMr;
                  Boolean var12 = (Boolean)var11.getValue();
                  return var12;
               }

               if (var4 == Blocks.MELON) {
                  break label101;
               }

               int var13 = ((300274506 + (protectionSeed - var2) >>> 6 | 300274506 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
               int var16 = Integer.reverseBytes(var13) ^ protectionSeed;
               Block var15 = var4;
               AutoFarmModule var14 = this;
               if (var14.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var15, var16)) {
                  break label101;
               }

               if (var4 == Blocks.PUMPKIN) {
                  break label122;
               }

               int var21 = ((-2001992142 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-2001992142 - (protectionSeed ^ var2) ^ var2 + 31) << 19)
                  ^ -1169034928;
               Block var20 = var4;
               AutoFarmModule var19 = this;
               if (var19.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var20, var21)) {
                  break label122;
               }
            }

            if (var1 == Items.WHEAT_SEEDS) {
               MioType0042 var24 = this.m$$JyrarZeaheFQDVXzZRWFGkk86WZbDn2YI3P39AtdVC38iO5fMjaevEKSddrhQajGWQBtONuwSAMAfIOnuW6Q5SmatRddTyyqE;
               Boolean var25 = (Boolean)var24.getValue();
               if (var25) {
                  return true;
               }
            }

            if (var1 == Items.CARROT) {
               MioType0042 var26 = this.m$$q7QPEz5msxpnM7t1vMUwzZ14mopW0dHeJVumUZ3OnBdVSCQ0FPmE8svLH7EdXdyffoShFLSbrZU4d1g7Ea5ZFlWi7HAxSJKee;
               Boolean var27 = (Boolean)var26.getValue();
               if (var27) {
                  return true;
               }
            }

            if (var1 == Items.POTATO) {
               MioType0042 var28 = this.m$$j2bhX9qSxssbB0sZ7MgJb4kfqNpuWR8MXwdiCxeskcuSpjBq10Q6sSrgxqrW8u1tX3mMe3ciiEfmmw8SPh1GpjP7ruIzwhxzc;
               Boolean var29 = (Boolean)var28.getValue();
               if (var29) {
                  return true;
               }
            }

            if (var1 == Items.BEETROOT_SEEDS) {
               MioType0042 var30 = this.m$$RzDsYSibQRlP0TbEtxeJQvhd3eFfgCLMGbRivxgk0yIY6RBGrkxXgh1JEeKVXJavrTJMhAlkaaCEpAJN5iu6KiPw2SBNyhIXO;
               Boolean var31 = (Boolean)var30.getValue();
               if (var31) {
                  return true;
               }
            }

            if (var1 == Items.SUGAR_CANE) {
               MioType0042 var32 = this.m$$LeIsy3HIRZxMi68ZRYBnUkOvupQjIB4v48U4VUwxoBuvJoCB35HKtaSp0frDlt4puAMpTeJHXFKP2Wb1v8DJDizUMlicLm6ba;
               Boolean var33 = (Boolean)var32.getValue();
               if (var33) {
                  return true;
               }
            }

            if (var1 == Items.NETHER_WART) {
               MioType0042 var34 = this.m$$IGfPVE78thW1I5vhHvDcfiiVhbAKs6XAAEaD98iMRN65mqbRfzGpCnhjf5OLHKeJ9vS723KwHqwWaSZlO8DisHm6ICWFueRDI;
               Boolean var35 = (Boolean)var34.getValue();
               if (var35) {
                  return true;
               }
            }

            if (var1 == Items.MELON_SEEDS) {
               MioType0042 var36 = this.m$$tHTae3wYPtBsLp0jnqK7WqsQmZ2KM7aZw2mIyJ8cCsccRIkNXFwzZmEVJ3MzPUlWi8Cx1mj9poPkknE9OHQvh0XmYRMtmh86B;
               Boolean var37 = (Boolean)var36.getValue();
               if (var37) {
                  return true;
               }
            }

            if (var1 == Items.PUMPKIN_SEEDS) {
               MioType0042 var38 = this.m$$3LheOG1Xn8fgS49aKfX5AInYLGdKvn5nyjsE7mduVVPHAe2yT5xml71elTV6Qe9HXaIhpRJJOwuQOhCtHmJGvgSj2HBALpwAl;
               Boolean var39 = (Boolean)var38.getValue();
               if (var39) {
                  return true;
               }
            }

            int var42 = ((-771121168 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-771121168 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -1169034928;
            Item var41 = var1;
            AutoFarmModule var40 = this;
            if (var40.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(var41, var42)) {
               MioType0042 var43 = this.m$$vnvkAavci1Cxx15UkJ5As9DucTolSd6ENumGiVpBIQUrcqRi4CMv0Ss7DSUoHzY2jvv1AREEFZcleCu3VMI1FjOD2fBvCevng;
               Boolean var44 = (Boolean)var43.getValue();
               if (var44) {
                  return true;
               }
            }

            return false;
         }

         MioType0042 var22 = this.m$$3LheOG1Xn8fgS49aKfX5AInYLGdKvn5nyjsE7mduVVPHAe2yT5xml71elTV6Qe9HXaIhpRJJOwuQOhCtHmJGvgSj2HBALpwAl;
         Boolean var23 = (Boolean)var22.getValue();
         return var23;
      }

      MioType0042 var17 = this.m$$tHTae3wYPtBsLp0jnqK7WqsQmZ2KM7aZw2mIyJ8cCsccRIkNXFwzZmEVJ3MzPUlWi8Cx1mj9poPkknE9OHQvh0XmYRMtmh86B;
      Boolean var18 = (Boolean)var17.getValue();
      return var18;
   }

   private boolean m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(Item var1, int var2) {
      if (var1 != Items.RED_MUSHROOM && var1 != Items.BROWN_MUSHROOM) {
         return var1 == Items.CRIMSON_FUNGUS || var1 == Items.WARPED_FUNGUS;
      }

      int var4 = ((2007566740 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var2) & 0xFF);
      MioType0406 var3 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      MioEnum1200 var5 = var3.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var4);
      return !var5.m$$GPnbVS9PPHQGV8R5X62isqWrN5VOVMOOngn6pqF39jTYcyioFP5ErPFCulirjnluWDGRA0NZvlxdQhJAVN2GxdCo1Sg175RkA();
   }

   private boolean m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(Block var1, int var2) {
      return var1 == Blocks.MELON_STEM || var1 == Blocks.ATTACHED_MELON_STEM;
   }

   private boolean m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(Block var1, int var2) {
      return var1 == Blocks.PUMPKIN_STEM || var1 == Blocks.ATTACHED_MELON_STEM;
   }

   private boolean m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(Block var1, int var2) {
      return var1 instanceof SaplingBlock || var1 instanceof AzaleaBlock;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "C\u0087\u0094\u00d0\u00dd\u00fa\u00df\u0014\u00d8r\u00e0\u0011JB\u0005\u00b9\u00feL\u0094Q0oM\u00ce\u0005", "O\u0092\u00f4\u00e6\"?\u00b8\u00c7"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -4516066965572117607L,
         -4273721202927493703L,
         -9046012343049051370L,
         6024283532910828246L,
         5438842407582426605L,
         -9097211420601503667L,
         3809599895715448771L,
         -7540869109123361216L,
         2549028341305245600L,
         -2081102205660351394L,
         -3405629181855681152L,
         7761466365369895181L,
         8953639380652224670L,
         6027452750456019150L,
         -6036322379081042501L,
         -7853445253253042394L,
         -8175137886530593460L,
         4998793459928362665L,
         7854575024774607886L,
         1639498649078576910L,
         -4642612471588468152L,
         6359503457075058049L,
         5438510893466383597L,
         6664148721337793664L,
         8215724445842317677L,
         7960748918690067410L,
         5818112698019307985L,
         8413231760847794627L,
         5745346749713833964L,
         9035423395190088760L,
         4855145729214172939L,
         2282825110301031738L,
         4076998827925908341L,
         -5150117783636580327L,
         -6461012760116403336L,
         2744017615551010320L,
         -4850534260823061236L,
         1361449308625139313L,
         963486612248529084L,
         7450407044033639812L,
         -173525297397510090L,
         -4218655624353943963L,
         3727571384104338779L,
         675409163949415977L,
         -3234120018493690753L,
         -515776442500070333L,
         -7748040279322997680L,
         3776998911437038320L,
         -5788538001054092221L,
         9018501082395289284L,
         7243790603210043576L,
         9127989084934863306L,
         5617269240068154489L,
         8916600363457809738L,
         1501862756984760840L,
         8002093142085999692L,
         -7503262584371397163L,
         -7019750023172766814L,
         -745247857904731543L,
         -7309545164320071077L,
         -256194325624195306L,
         8591013795880597891L,
         420380269945986494L
      };
      g = var2;
      Integer[] var3 = new Integer[63];
      h = var3;
      long[] var4 = new long[]{
         2166145158082743117L,
         6993287856551540537L,
         7462606612834720272L,
         4520483139193796303L,
         3807305564391202305L,
         3891247526025255315L,
         2928866106446722765L,
         -2455282327627156161L,
         -243014507618420332L,
         3300342959952820518L,
         8265715697365922934L
      };
      i = var4;
      Long[] var5 = new Long[11];
      j = var5;
      Object[] var6 = new Object[]{
         "qY\\e(yqYK9$vk\u0012K'$clc\u001ex}",
         "f\u001f>\r\u0004qf\u001f)Q\b~|T)O\bk{%x\u0010Z ",
         "\u001fq\r\u0011\u0004l\u001fq\u001aM\bc\u0005:\u001aS\bv\u0002KJ\tX5",
         "\u000fJ> i+\u000fJ)|e$\u0015\u0001)be1\u0012px8<r",
         "xH\n^j/xH\u001d\u0002f b\u0003\u001d\u001cf5erLB3~",
         boolean.class,
         "\\HzV]\u0015\\Hm\nQ\u001aF\u0003m\u0014Q\u000fAr?O\u0004K",
         "aDS'\t@\u007fLIhnAnWD2HG",
         "Ex\b=\u001cwNw\u0019r}yE|\u001d(",
         "\u00188x|)\u0002\u00188o %\r\u0002so>%\u0018\u0005\u0002;fr",
         "b\"\u001b4)-b\"\fh%\"xi\fv%7\u007f\u0018])|",
         "FsK7\b;Fs\\k\u00044\\8\\u\u0004![I\r*Pb",
         "D>MF\u0010_J7\nN\u0017D\u00076G\u000f\f\u0000\u001f\u0017\u0002`>EH\u001a\u0006xLZE<\u000eO\r\u0000Ch&a\u0010_\u001c\u000fT[\u0018[J\u001c\u0006\u0018\r\u0000|8Tn5tZ4\u0014S\u001bYa(\u0004q\u0001\u0003d\u000f\u000fOL\bk\u0018-f!\u0005e\b7Y\u0000Sm2\u0019aL\u0001l<P\u001bH@q/4e(G@o.\u007fN",
         int.class,
         "B\u0004?Zb}B\u0004(\u0006nrXO(\u0018ng_>}L9&",
         "\u001b\u0017\u0019\u007f\u001f\f\u001b\u0017\u000e#\u0013\u0003\u0001\\\u000e=\u0013\u0016\u0006-_bGUQ\u0011\u00010\u0001\u0016*@^dA",
         "4Wp+[@:^7#\\[w_zb[ejY;\u000fx\u007f\u001f\u007f\r1cvj\\\u0016(VJ\f\\8-@mi^'\b\u0003W2c\u001d<t\u001djQ\u001a)@\u0018\u000ed?<PJ=J\u000b\"b\u001d?\u0002\u0014\u0005|i#\u0004\u001c/Gy<`\u0018\fH\u001d\u001c\u007f\u000f\u0013\u0003\u001f\u0014W\r5\u0001n\bD,.f\u00181\u0002,3j",
         "k(\t}\u000fee!Nu\b~( \u00034\u000f@5&BY,Z@\u0000tg7S5#o~\u0002oS#A{\u0014H6!^^Wrm\u001cdj 85.c\u007f\u0014=Q\u001bFj\u0004ob5rt68`}mS(L|{ey\u0013\\c\u001faZ\u001c8C\u0000vEW:K(tcUKW;Ux2=n}Ue>.ki\u0003D.Se\u0017\u0012~2do%Lq\u000ecs\u000b~A\u000bNt\u0019A$\u0003\u007f4\tdA\u0012Nh=F`\u0011KE*jaUcr8} \u0013;q.})1gK\u000e~ZVYrzRy1hc\u0002ti7RW\u001fJ^\u0005a\\>j\u007f7~U+QcQ=H\u000fN]",
         void.class,
         "\u0010k*\u0015\u0007H\u001bd;Z`J\u000eo;\u0011[",
         "\u0007h\u0007af\u0005\ta@ia\u001eD`\r(zZ\\AHGH\u001f\u000bLL_:\u0000\u0006jDh{Z\u0000>lFf\u0005_Y\u001e|n\u0001\tJL?{Z?n\u001eIC.\u0019b^tm\u0003\"~NVwY'YEh:R(NgAW_&^}~v\t.dSF:[/j\u001a<>\u001a2y~B^\u001d\u00039dX8N\u0007)\rXG3\tW\u001cb[\u0004\u0003eBmg\u0003\u001fKp]b.\u0018YO8j\u001fXIj]{.\u0004}H|x+)jd}<\u0003\u001exs<z[\u001dns5X\u0007'NpF?9\u001e:\\eX\b\u000fBzu^2;_DBl\u00010~dc^\u001e9k_\u007f8]$O@A",
         "X\r\n#5&F\u0005\u0010lW:A\u0018",
         "\u00163\u0004\u0004\bv\u0018:C\f\u000fmU;\u000eMQN5\f^3Rx><\u0013\u001eR IdB\u0002-c\u0011&~'7vH\u0013b.)i\t1Y'\u0012p\u0002\u001bf\n\bT!&A\u001c;wC>\u001a\u001aUq?:\u00188\u0000L\u000f\u0002l] r45N\u0019'+!\u0005r,9I2\u000e\u0013/(R4n\u001c\u000e\u0010a\u00169M \u0005",
         "I@0UI0I@'\tE?S\u000b'\u0017E*TzwB\u0012l",
         "ux\"\u0016c{ux5Joto35ToahBd\f=",
         "3Oh0Ez3O\u007flIu)\u0004\u007frI`.u))\u0018!",
         "\u0017,j9YL\u0019%-1^WT$`p_T\u0002>|d\u0002y\u0011\u00017:uS\u0002%2,\u0004Q\u000eq'\u0017~l\u0000\b\u0001\u001dDf\u0019%\"-IA8+\u001ccY\u0012\u0019&+>SM\u000by)\u0011r\u0012H$\u00058tMK\"\u0002`{B*'1'BT5\u0001\u0006\u0016[i\u001b\u001ct \u0002kKp61Jt\u00023/\u0018C",
         "i M\u000f3%b/\\@_&l-^\u000fs",
         "\bw1g`/\bw&;l \u0012<&%l5\u0015Mt~4t",
         ".\u0005p\u0016\u000110\rjYI1*\u0007r\u001e@*j4t\u0012K-'\u0005r\u0012",
         "dk=7>@dk*k2O~ *u2ZyQx+e\u0011",
         "4i0\u0005q\n4i'Y}\u0005.\"'G}\u0010)Sv\u001c*Z",
         "\f0Q4\u0000\u0018\u0007?@{m\u001b\u000b!F'O\u0016\n4",
         "J:5a@\u001dJ:\"=L\u0012Pq\"#L\u0007W\u0000s|\u001dF",
         "M_ }5_CVgu2D\u000eW*47[g\t?e\u0016_\u0012U<c\u0015\\Ds`|2VmUCE\u0014d\u0018VEXdvW[_[0s\u0018JF&\u0017\\ZsDS\u001e[m|})\bAUI@v\u001aYF\fgz\u000bj\u0016Lcf+^XSO}-^zK`X\u000f~B\u000e\u007fi/grRoC\u001b",
         "\u00167;@P{\u00167,\u001c\\t\f|,\u0002\\a\u000b\r~Y\u0004+",
         "\u0019\u007fL\n<y\u0019\u007f[V0v\u00034[H0c\u0004E\u000e\u0017g",
         "Q_x$lTQ_ox`[K\u0014of`NLe=87\u0004",
         "J\u00147!#\u000fD\u001dp)$\u0014\t\u001c=h\u0007U]7Q\u001bz2p>n*\u000e,ID %\u0005'hE[\u001525dFw(\u0005S_Di+.\u0007\u001e\u001c]\u0004\u0007$O\u0012[=\u001aRo\u001fj=0\u0006B$-$}*e\u0006N*\":\u0014\u0010V~\u001e#\u0012\u0012x\u000f\u000f\rj\u0004]\u000f\u0004YM\u001fQ <)v9O'\u000f",
         "Y!",
         "u\u00177=fg{\u001ep5a|6\u001f=tEPU5K\u0014[Ey;}\u0007;\u007fn&l\nU{,#|\u00077YL\u0015S'D}z\u0002naW~{\u0001n\t=Kp@_\u0016yI~\n^\u0011|nY\u0005/fMJA;m\"<0l8@9nAS'L\u0014MG\\+X>ZbR\u0016n\u00059K\\@+ A",
         "\u007fa",
         ",n`\u0011!\u0011'aq^I\u0011)nb",
         float.class,
         double.class,
         "^%4|Md@-.3\u0000~Z'7o\u0011tZ0lI\n|Q\u0011,t\u0017",
         "\u0003QoQ}/\rX(Yz4@Ye\u0018Q4#{'xW\u0017-d\u0013O\\\u0003\r`\u001b\bZ09QxwW\u0002\n\u0007%D@/8G+uR5+l0In-<Y3j]\u0011\b\u0007+J$x/e\u0010rX\u0003*f\u0016{mv8\u0005)eY\u0014\u0000Gr[g+#B\u0011\u000b~y\"\u0007xWv\u0011*X Z`",
         "Z\u00101U\u0003]T\u0019v]\u0004F\u0019\u0018;\u001c\rCQ\u0017T\u000e\u001c\u0005@<PY\u0019Ec\u000f/\\(Qq2.Q\r^r\u0016w`,F\u0004AR{\u0012[}\u0005o}\u001cc\u00000vV\u0005jX:{\\-AQDQr\u000ex\u0003\u0010{j\u001c\u007fy'-}(wb\u001b[J\u0006qQ/W\u00000SB\f+U\u0001\u0006_$M\b\r",
         "\u000b5B\u0019\u000e\u0010\u000b5UE\u0002\u001f\u0011~U[\u0002\n\u0016\u000f\u0004\u0004[K",
         "n\\k,f\u000f`U,$a\u0014-TaeJ#t| -DVLT\u0000rc'l]\u0014'AX5~!*v1q\u000e25:\u000eaJ-\u0017F%M_#\u0006M/A\u000e0+M/[}\"+n3pX\u0011\u0006N7FN,yB)R[.\u0000EW1^-\u001799wi\u000f-h\u00067lr\fC\u0005W\u0000\u0000\fN",
         long.class,
         "L,xn6tM)oV8t\n r:\n)My+Vd#Fzp)a'\u0016-\u0015o<a\u000f/,og$\u001d@",
         ">hu`\u0011-<o:int4y\u0015f\nh?\u0005z`\u0001l;90n\u0004eR",
         "rN\u000f\\(\u0017sO\u001d^K\u00144\u000e\u001crp\u0012uc?h\u00054C]$ap\u0017XD\u0011]\u0016\u0017vA\u0007zs\u0015idD@((SP3\np\u001aTE\u0007\u000f\u0014/qP\u0017]'\u0001EN%\n%IZi;~9ORC\u0000n&+V`\u000f\n\u00064A\u007fD\b\u000e\u001cCYFy\u0012\u000fbB!\u000f+Ib_-0z\u001ew[\u0014\f0\u0010rR}\u0001$\u001eaKAK*\u001bh\"",
         "*E;klh&\u0004&j\u001246\u0016\u0012zJ8Wt\u0002K-5t^\u0018qP<vCstW\u0017\\f2lP?_Y!Kwl\u007fy$3-n^|\u000e5H`U\u000b\u0007SH\u0017G\u00072gKhYg=e^m@F\u0000U^ zb<J+;@e{AQ*Q\\|u{!zY)xu\u0018\\X8\nq`u\u0002'fokkPB;}>cS~qs;j:!w\" f\u0007soj(\u001a",
         "`Y\u0016\u00182+lL\u0010RV(0BT)k?9B\u0015\u00102!=I(",
         "\f\u001cn)j)\u0000]s(\u0014u\u0010Or\u000bMqD,I\"RA\r\u0007*\rJqP*s\u0004Ez_\u001az\u001a%z\u0004\u0019P:^!e\u0003^(qQZ*X\ffm\u0000^mxwTR$u&vb^?y4]Km\u001fY5%vR\u0002uq/Sx_Y\u0006N{e\u001cvuTqgRo\u0016x@]XfHvv[\u0011w8t.^\u000f\u0017y{\u007fE\n+3uzLc,3*uU\u001fkrul<",
         "\u0004\u00055S\u0015\u0015\bD(RkI\u0018V6C\fPx\"\t@)tN'\nlQ\u0011m 3[5]m\u00163s4C^\u0016\u0010p\u0015\u0010X0-{!|O\u001awc\u0013G[4#V\u0017Rv\u001a)KVVr\u0006q\t\u0016\u0016H\"vm\u0013aL\u0001v}/W^\u0006)_\u0005fp\u0013\u0011\b.}\tE!I\u0006BE7\u001e2R\u0016\u0004@)MW\u0012T\u0017L\r\r\u0015T\u0016=\u0003\u0011OKzwIUI]\u00060\b\nP4\u00114W\u0011I\tKp\u0003\b,",
         "#;\u0002\u001c\u0002|\":\u0010\u001ea\u007fe{\n\u0001\u0006f\u0005\u000f5\u0002#B3\n6.['\u0010\r\u000f\u0019?k\u0010;\u000f1>u#;,2\u001f&%\u001d\u00119+J27K!\u0019q&\u0019\u001f\u0014\u001dd\u000b7\u0015\t\\`\u000f+MK\u001c 5\u000fJ/\u0019W1,J?%a#+\u0015\u001d\u000fP\r>-J$Kth\u001d\u000b\ft8\u001a\"p\u000ba2f\u0017\u001f\r`8fp\u001b\u0019\u007f32MA]+*W",
         "6c\"&\u0000\u00183grqe\u0002b%r{\t06a*-^g0?+|\t\u0016>#qce^5i(y\u001a[19\u007f\u001c",
         "Ffmp\u0019LJ'pqg\u0010Z5Fx5\u001e\u001dv_X]L5VSx+IO}ZN,\u001c*)P)<ENTKP\u001e\u001e<vEpX6\u0011rZP+M\u0007$+\u007f\u0018\u001b\u000ep+u#-8^e!*5\u0016RSTV\u001b-G+i\u0016\u0013H mt\u001a-1`j\u007f\u0005'GwrJ\b\u000e5Er\u0011^OF#qn[K\u0016t\u0014 \b\u001a\u000fp(j\u0006\u001f\u0006\u0019+w^\u0015\u001ah%k\u0004\nv",
         "\u001eJ\u001db;\u0004TM\u001a'[&+\fs\u000f:\u001f\u0000\u0017\u001f\u0004fM\u00114}\u001ad-6\u0013F%>LR4E,*L64\u0018>\u0012/\u001e*rc$-&9K5&\u0010-JHb\u0015\u0019!\u0013m$\u0017\u000e6\u001b\u007f\u0002\u0003\u000f0$\u0013\u0014\u001f\u0011/K@$)\u001aS7E\u0003\u000b2\u0001Ms\u0005\u001b\u001f%3Rg\u001b\u0004\u000f8b^*\u000e\u000eHO!`O\u0016D\"o4\u001b\u0016\u001d\u001e%:\u001e\u001ft",
         "{W@6=^zRW\u000e3^=[Jb\u0001\b{\u000b\u001d6VS#QL3gV&Y\u0011\u000e9\u0002}B\\m9Zq@-",
         "\r\u0018<6~\u0011\b\u001cla\u001b\u000bY^lkw9\r\u001a43'n\r\u0018<6~\u0011\b\u001cla\u001b",
         "\b\u000bNyLtXAG!\"u[F\u0017|NG\r\u0001J$\u001b\u0010V\u000bH Rr\fE\u001c!\"",
         "%nbN~s)/\u007fO\u0000/9=GoQ!G,}sf+urrOa7[@BJL0I\u007f'B}pYZBSL,mxcPI\u0001zTb\u0014a6hC#R95~C*pe\u000f^@Y\u0017[6*lzpj'RJjvP\u0013Ot]Dc\u0018nT|v|\u0011{o`\u0010?\f_p^/9p%+~P<tu|\u001bL}zdm&\u001ee2l\u0011pWe0p,*\u00131)\u0015",
         "O2<d\u007fHHr=oCHX05~C\u0003Z$!k\u007fIT!(\u0002(JP1=?r\u000e\u0004(X",
         "U\u0011nb\n8_YsbceCEl6\u001fcE(+4]5[M'![\u007f?",
         "\u001bCC\u0013Ra\u000f^NUn:\nRI\u0003\u0012<\f?\u000e\u0001Pj\u0012Z\u0002\u0014V v",
         "\u0014>{\u0004on\u001bksD^8\u0017+D\u0013:*\u0017W'\u000b:'Gn~\u0015>,z",
         "'D)\u0007\u0018udX~Mgrr\b\"S f8H.g5Tcy\u0010P\\*\u001c\u001d3L\u0002hg^rG9XnA/iZR \u001e\u001cm%]\fh\u0002p_S\u000fz\t\u000b\t- \u001dr^>y3\u001by]5q7\u001c\u000f\f(P9\\={^E\u0007\\\u001fN\fZ\u0013\u0019\fZ\u0016u>@>F'l\u001bc|7\u0007&a\u001f2U]h5\u001eB\u0006\bx'M~L\u0006}.$9N\u0001p&\u0019/S[)^",
         "`,\f[ala-\u001eY\u0002o&l\"wSaX}\u0018kdkj#\u0017WcwD\u0011'RNpV.BZ\u007f0F\u000b'KNlr)\u0006HKAe\u0005\u0007\fcvw\u0012FJ;ua\u0012OhgOA\u0011<\u000fYv5=\u001fhhgM\u001b\u000fnRSP%8\\aXq\u0005\u0019n~Qd>\u0005\b=L@!;73ee9\u0017\u000byk`0~]yq;'\u0011[x{;@\u0015Ogpo}O\u000b3i\n",
         "\\IOFG\u0017]H]D$\u0014\u001a\tG[C\rz}xXf)Lx{t\u001eLo\u007fBCz\u0000oIBk{\u001e\\IahZMZo\\cn!ME\u0006{\\\u001aYkRNX\u000ftEXS\u0019\u000bpY\u0000\u0011YKJ}\u0007u\\<N^\u0007e`\n\\YXGJ;rL`\u0010a \u000b\u001aPQI\u001fGho*G@Y\u001dXFYKGO=\u0011_OSLAV\u001e\u0010J%WQ_@QJQPU@6",
         "i3\u007f\u000bc\u0007erb\n\u001d[u`Z*LU\u000bq`6{_9/o\n|C\u0017\u001d_\u000fQD\u0005\":\u0007`\u0004\u0015\u0007_\u0016QX!%~\u0015Tu6\t\u007fQ|B$\u001e>\u0017$A2\u001e75x{\u0012\u001dDRFBf1g5wS\u001e\u0017w3Mg\u0003)@\u0001~l\"\ta3ae72}U\"x\u0013-Cj'U:rmWtD(s\u0006S'\u000ec)yV#^4L=\u0011#[00zP|BY",
         "\u001d/; \u000fz\u0005;((d~\b=5~\bL_qd'd%Tx7w\u0000u\u001eqo\u0019\u0007fU0)$U~\u001d8UvU'\u001c06v\r+\u001eA,p[$\u001a;>z\u000f&e",
         "~\u0000Y\n$F8_\u000e\u001a\u001aA(\u0012W\u001fvsuU\u0007I\u001aF#\tE\u0018jD{\f[x",
         "7\u0000\u0003\u0000\u001d9)\u000b\u001dRx)9J\u00108E$0AQ\u0001\u001c:4Jl\u0003\u0003k1X\u0010DB4(1",
         "\u001cg\u0001AT\u0005^(\u000b\u001e$\u0019\u0004?\u001aRz\u001e\u0004%\u001e.YN\u001dfH\u0014IF\u0011fs",
         "t@p3<zx\u0001m2B&h\u0013e/\r\u000e\u000b`5;\u000b>\n\u000fD\u0016<s\b\u0007Y1-y\u000e\u007f{j\u0000\u001c}Yu\u0003y\rtNO*8\u0006\u0019}{c\u007f\u0004\u0015nV(r8\u0000vv\u0003\"\u00008\u0002b<\u0019r8VD-\u001e(\u0005}k\u000b\u001b\u001c\u0003\u007fC0\u0006-\u0002|k*>\u0006-~L\t$|u\u0006nR %#Mi\"\"}&S\tc-,=V5)#)4?2)|&-Cuh#?D",
         "M30\rK$K2:\r,.\u000bd\u000fpW\f_\u0004$CP7c\u0016{sm\u0019\\\n\fr\u00149_\u0018\u0002\u0003W\u0006\u007f\u0010p[L\u0012I'.\u0002a\u0014W.\u0016Pq\u000fw)\nEv C\u00172\u007fR [8:C\u0017wB'wV\u001dpY\u00044AR\nds2gP!A(ugq%w\u0007'WUvls\f<\u00170\u0019-\"@PqF4K",
         "!\u0010c\u0010w6$\u00143G\u0012,uV3M~\u001e$\u0014n\u0017\"Ix\u001bl\u0011b+\"U8\u0010\u0012",
         "LL\u0012\u0003p\u0005\u001f]\u0000\u0002\u001b]\u001b[\u0011ZwoL\u0019K\u0005'8MI\u001fO%Z\u000b\u0016H_\u001b",
         "O\u00192\u0017\u000b+@\u0013<\u001a;5\u001d\u000em\u0012W\u0007AC1u\u0004;O\u0010=\u000e\u000b1A\u001d\rN@n\u0015\u001bq\t\u00011\fr",
         "H\u001a|`IxD\u000fz*-}\u001c\n\u0004<]auJ9oHt\t\rx0Q\u001d",
         "&$\u00073?\"!d\u00068\u0003=pq?\u0015R3\u000e`\u0005\te9<>\n5b%\u0012\f:0O\"\u00003_8~b\u0010\u0016:)O>$4\u001b*J\u00133\u0018\u001anb$!\u000f[(:'7\u000fR\nf\u001d\u0017\f!mX$c \u0002\ni5\u001b\u0006\u0012\fS\u0001\u00068%>`\n'\u0018\u0004\f\u007f\u00032#\u0018j<\u001e\u0016<&U~(<'\n/q8- c+}e2!\u0003$=)\"]X.==5!\u001fob$\\",
         "?:fO'Fu=a\nGP5a\u0004\u000e\u0018p38\u00019\u001bo\rm>>)j\u001fy7\n\u001bz\u0012X8/5o'C\u0003+\u0004nwK<B+U\u0003n -%Vqcb2\u0018ivCf9\u001aU*<25)f\u0015he+zM\u0004z'\u0001~\n\u0000o\u001d>#y4y\u0006\u0001+\\\u000f_\u0017>=L5`+szG*tdJ#Y.\u007fY\u0018?S4adB{\u0007-\u0004",
         "pu?\u0002?;3ihH@<%9\br\u00112[(2n&8iv=R!$GD\rW\f#U{h_=cE^\rN\f?q|,M\t\u0012fP-\t!%tGlOy&bGem%\u001cBD\u0016\n\u001b%6h5m*4NN%k\u0010\u0000Sp\u0012Y#\u000brP3k<\u0002gk/\r\u007f\u001fCt\u00112; or,\u000f-=5+T\u0003/6p|hI!3y\u0015?J%#l(e\u000eq:\t",
         "\u0005\u0015<\u0002\u0005f\u0003\u00146\u0002blCB\u0018Z^S.2\u0005\u000e\u000fg5\u0011~b8WU_\u0001t\u000bX^?\t\b3o_(!s\u001dh?S#P\u0007x\u000017VZ[?P\u0006B/m=55x\u001btV \u001d]!QQ,\r\u007f\f106\u0006}]SQ+wB!D2\u0000\fk\u0013s/\u00178Y\u001982\u0017\u001e3\u0001t_\u001f;\u000eSl\u0017\u0017G",
         "x\u0012W[JLtSJZ4\u0010dAWAU\u0011$*OWv\u000b\r!jGP\u0005$'jTm2\u001a]\u0013j~71?dPX+0,I\n\n)\u0004&IDO553btzD\u0012\tp\u007fx.r3edV\u0007\u0010\u000euYyH0\rj\u0006f\u00124/@\u0003x.6)`kt?\u000e\u0010oj^\u001a*\u0007G:\rOxWKE\bK(\u0000.\u0005RL(\u0001_\u000bN\u00167m\u001fU[\f!QU[^\u0005H\u0006V_N\u0010u\\\u0012\u000bWu",
         "\u001bF\u0016GG\u0010\u001dG\u001cG \u001a]\u0011?6\u001aG\u001eb\u000f\u001aP\u0002\u001bv*\b\u001c>H\u000145qE*@\u0002;DC\u001bXUMX;Ae\u0007\u0013B9/_$\u0006F\u0016(~!\u0004\u001e\u0010\u0012T45z1,\r\u000e\nf=8\u0006)\fF3\u0016R/9p1\u0000~\r:[\u001d7D\u001d<]8\u0016^-=L>@\u00006v\u001b\u0004OX\u0004\n\\E\u0010Am",
         "@IJu:^\u0010\u0003C-T_\u0013\u0004\u0013p8m@AK+TY\u0003H\u0002ki\u000b\u001b\u0000\n\u0017?B\u001b\u0002\u0016*e\u0006O\u001bs",
         "#\u001fa7\u0006fp\u000es6m>t\bbn\u0001\f#J;7Q[(\txh\u0017\"hI3sm`bJg`\u0011'#\u0015~\t",
         "\u001ft#G0\tO>*\u001f^\bL9zB2:\u001f}%\u0014^\nF<k\u001c4TMy&%",
         "AbCb\u0014x\u001fi\u0006/-wKyZtAE\u00194\u0002\"-p@bHs]r\u0018gV\u0013",
         "m\u0002(T5P>\u0013:U^\b:\u0015+\r2:mV{Wdml\u0007%\u0018`\u000f*Xr\b^V,W.\u0003\"\u0011m\b7j",
         "\b|Q\u001d\f!M#\u0011\u00075\"Y0\n\u0010Y\u0010\u000bsSN5|Z\"\u0018IW:\u0005u\bw",
         "=?!\bZ\u000f=g-\n+\t?r}\u0016G;k1\"A\u0013lmh$\u0011G\u001dct~\u000e+",
         "Nm\u0012j_#B,\u000fk!\u007fR>\u0002KZ!#O\nEhh5m\u0016i\u0011_\u001fm7[[Q\u0001L\u0017oE}O_)R[_\u0019,Z4`\u007f#u\tL\u001aA&O\u0016o\u001eK\u001ao\u000bynbC\"/1^S\u0002i\u0011KjUBI\u0013tob\u0010x\u000eioX:Q'WCTOn3;Bh/H[\u000bC|\u0019`\u000b{A$\u001c~k:Nu\u0007{Wp@p\u000e\u0012\bv\u0011k\u0002/ZnYc~",
         "EhZ\u00031D\u0015\"S[_E\u0016%\u0003\u00063wFiYP_\u001f\u0010f\u0001Q$\u0010\u001ah\fa",
         "V5ziojB(w/S;\\/vy26@I7a7 \u0006pn\u007f3+;rq.69G50q/P",
         "\u0007Q\u000e{\bo_I\u001a7s:M\u001b\u0005>\u0012;\rp\u001d(1!${88\u0017/\r}8+*\u00183\u0007A\u00159\u001d\u0018e6/\u001f\u0001\u0019v\u001buM\u0003-|\u001b;\b\u001f\u001ci0\u000b=n;S\"\u0000?\u0004[i7\u001b\u0011-9T'&>b\u0019W8y!8\u001du\u0012|?\u0004\u001fs2\u00143\u0015'J=\u0015\u00190\u0003]\u0015EJeQ\r\u0019:Oa\u0001Z|~\ba\u0004^\u00009I>\u001d7",
         "\u0014KNQ7A\u0015NYi9ARGD\u0005\u000b\u001c\u0015\u001d\u001bie\u0016\u001e\u001dF\u0016`\u0012NJ#S7O\u0010L\u001e\u0000&]\u0011'",
         "{\u0001TfaCw@Ig\u001f\u001fgR\u0016k`\u001f:,i]p\u0002\t\u000fw9C!\f\u001d\u001c6^Eq0cVs r0KY]\u0015\u0019\u0007g9m%\r\u0003cxR&32@gR4(\u001c\u001c|&\u00057\u0014\u0012\u007fa%61\u0015iC8\u000f\u000f}B`7:DR[e\n-,Gf'*\u001a\u001erv^G\u00061\u0010\u0007$\u0014%\f\u0013ebKr\u001c-6p\u00152\u0017\u0011|~\u0010;~\u0016|!\u001f\"\u0002Q=~\u0006K",
         "FSGB&\u0004@\u0003B\t^\u0004\u0015\u001fC<$\u001dUh\f\n20CVg ?[ywX\u0019e\u0011e\u000bd'e\rWke8\u001d#]M}\b\u00143kMY\u001a\u0002#rOU\u0018\u0014_yH\u0005?\u0013\f\u0003jF\u0005#\u000bIh\u0006\u001a\u0001\u001cxZ\u00058\u0018\u0002R_u\u0017dQ_Bc@\u001c8kxP2\u0013%ba}xo\u000eVJUD%\u0000SC<\u0007 ]TIUDf\u0013\u00023",
         "x\u007f{MRht>fL,4d,[Vr.\u0006a3\u0013T8\u0004MN\u0016f\u0001\n{E@o 8`y\u0012V!!z2l\u0010\u00017bpgC-\u0016D`T`)u]X\u0013G\u000f9~f^e6yM[aRm\u0007{N~O)4{3WL\r\u0014y~IV/\u0006cgVb\u00014g2\u0013Q\u001b.oD,\u0017?&r<NQ`qb\u0002\u001dC>1i>WM;8\u00009W\u00124!|~\u0016M-H",
         "n \u001e[wx-fP\r\rt=rmnk{O\u0005\u0013nUQH\u0011|\u0006W,A`\u0018WvhN$d\u000bSVO\u001beqk~w`ZOC* <~gf`p9ln0\\k\u0006l}pup$@PilN\u0012mlD)W\f\\R}}H>`\u007fSW+\u0011RZFv(\u0005M\u000f2,K=k66j/;KJq+p\"\"",
         "AH_\tB\u0016\u001b\u0006\u000b\b2\u0011L\u0005\u0000U^#\u001bEQ\u000f\u000ftQ\u001f\u000fS\t\u000fO\b\u000eC2\u0014\u0010F[BPN^\u0012Z2",
         "\u001c)72;<\u001crr T`H4/,8R\u001cupuk\u0005\u001455*.|Tu~1T>^v*\"(y\u001f)3K",
         "u~\u0006\u0006CMwyI\u000f<\u000ftmU\u0013G\u0018SbD\u0004Gu(|W\u0010UIbrR\u0019<Dv|A\u0000\u0000\u000exyHi",
         "Bz\u0005*\u0004\\Rj\u001fxo\t\u00034:Z>\u0007}%\u0000F\t\rO{\u000fz\u000e\u0011aI?\u007f#\u0016svZw\u0012VcS?f#\nWq\u001ee&'@]\u001f!\u000e\u0010RJ^gV\u0013DJWE\n)dI$\"4\u0010\u0010e\u0007E\u0005\u0001hC\u0017C?5u} q\f>T]\u0001C\u00137Af\u001d%P*ey#\u001a_\u0013Vy\u0018#SRKxfw\u0013\u001cV$\\c\u000e\u0011\u0010\u0018",
         "\u001f\u0003d/\no\u0007\u0017w'ak\n\u0011jq\rY]\\2,a7]]0s\u001e2Y\rg\u0016^h^\rfgPt\u0004\u0012\n-\u001a0\u0002\u0004vj[o\u001bm",
         "\u0005\t_\u0005miV\\\tE\u001f>\u0000VT\u0018v29XT\brT\\J\u000e\u0010v(\u001b\u000bQ\t\u001f",
         "oJ?\f]-<[-\r6u8]<UZGl\u0018b\u000f\n\u00101Y`\tR*0\u001a-W6u-\u001a.QTb;A52",
         "s.+j\u0012qg3&,.$s.\u0015rT0bRfbJ;#k?|N0\u001e",
         ">\u0001\u0017^r&7A\u0007\u0007M<6\f\t\u0004!\u000ej@S\\Mh4\u001f\u0010\nq\":\u001a\u0019c",
         "rF(s&\f\"\f!+H\r!\u000bqv$?rO-.H\u000f+\u000e`(\"Q K-\u0011",
         "/5\u001f\u0015\u0016oq>ZX/`%.\u0006\u0003CRsk[[\u0013\u0005*4\u0001\u0016Ou(l\u0004\b/>3l\u0003\rSyr3\u001ad",
         "\fofY\r|\u0000.{Xs \u0010<fY-?s)Xt*,\f!n\t-(\u0003i/J\u001d\u001a\u0001YmrO~P}ts?tXO~\u0007<'\u0005JEJ\u0019\u0003|Q~G!\u0015`|{X\u0010{\u0005w rI,mH^YL\u0000_Y |?\u000bbA g,z\u0002zV^\u0001'AI{B6\u0017ays8H+Rb!Z\u000et\u0005r\u001f\t\u001c*Ey#C\u0012/L\u0010$CM Ulc\u0002\u00129<",
         "\u0012`\u0013x7M\u0006}\u001e>\u000b\u0016\u0004Q\u0006yw\u0006\u007f'\u0018?n\u001e\u0003`Y`ww",
         ".86M!\u001a+<f\u001aD\u0000z~f\u0010(2.:>Gxe.86M!\u001a+<f\u001aD",
         "H%=\u001b#}G>f\u001d[b\u0005oj<\u0017\u007f\u0017}`\t*^u/C'=wg\u0013~\u001a\"C\u00122T\u001b\u001a^p*G\u001e?8l H\u0010gJ\u0016\u001f9@4[q\u001e>2\u0007No&I\u0000::J\u001f?7\u0010v\u0017\u0007K\u0014\u001aAK3;A9Jl8~\u0012\u0005[`\r8@\u001cu\u0011{yF\u0012Ae$Xyb=\u0019ya\u0006g9I.\u0004\u0014'wP\u007f>\u0000:z\u0016C",
         "LU\u000b\bF\b@\u0014\u0016\t8TP\u0006.)iZ.\u0017\u00145^P\u001cI\u001b\tYL2{+\ftK DN\u0004E\u000b0a+\u0015tW\u0004C\n\u0016qz\u0013o\u000bRYM\u0001xJ\u0014\u0001N\u0017xC6]t7{0QcMCW\u00136R\\;q\u00030hh&O4\u0002[c\u0007o\u00150Dj\u0012T\tV\u0007w6K7i\u0001\u000bL\u0010\u0017\u0016\u0004\u000f\u001cGrSSRBAO\u0000B@C*\u0010\u000f_C\u001cZ\u0012WZ]|\u0011\tW]X\u0000VH\bD1",
         "XM9)\u0006_Q\r)p9EP@'sUw\f\f}%9\u001aV_y\u007f\u0004IGMx\u0014\bORE.(BAWLG",
         "\u00199%8Uv\u0015x89+*\u0005j\u0000\u0019z${{:\u0005M.I%59J2g\u0017\u0005<g5u(`4Vue\r\u0005%g)Q/$&b\u0004F\u0003%bJ3T\u0014d$\u00120B\u0014m\u0006N\nb\u0017\u001eap3\u0016;=\u0006A\"n\u001d-\u0000{\u0016s#\u001a2H\u001dR\u0003;\u0000W\u0014G8'f\u0014\tc'\u0019Y\u0012u\u0019|9&\u0017qI+\\3P4\u0018!35Q>\u0018F7!N5L{me\u001a,)"
      };
      m = var6;
      String[] var7 = new String[124];
      var7[5] = "java/lang/Boolean";
      var7[13] = "java/lang/Integer";
      var7[18] = "java/lang/Void";
      var7[43] = "java/lang/Float";
      var7[44] = "java/lang/Double";
      var7[50] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoFarm";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Farms your crops for you.";
   }

   private enum MioEnum1585 implements MioContract1193 {
      CROSSHAIR("Crosshair") {
         @Override
         public List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(AutoFarmModule var1) {
            HitResult var2 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget;
            Vec3d var3 = var2.getPos();
            BlockPos var4 = BlockPos.ofFloored((Position)var3);
            return Collections.singletonList(var4);
         }
      },
      SPHERE("Sphere") {
         @Override
         public List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(AutoFarmModule var1) {
            ClientPlayerEntity var2 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var10000 = ((Entity)var2).getEntityPos();
            MioType0042 var3 = var1.m$$N9hAweQuWftsBUpPuYFEZyXnlvCJz8nFcndVMW9GKDxgVGsZwjR0FNMBk1bp3xw7o9bwbInwL0IfNbxkFJZcKoiA4fIkMm4xT;
            Float var4 = (Float)var3.getValue();
            float var10001 = var4;
            boolean var7 = true;
            float var6 = var10001;
            Vec3d var5 = var10000;
            return MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var7);
         }
      };

      private final String m$$Fm0gfIxPTa0oZaXt5dZMVqiMW1MLgG7T1Htc4iuPCRT1hArFy0PHyBltKirWu5fr8sLR1tuxrLywSRDYuVKq7QvbxdyT0FGof;

      MioEnum1585(String var3) {
         this.m$$Fm0gfIxPTa0oZaXt5dZMVqiMW1MLgG7T1Htc4iuPCRT1hArFy0PHyBltKirWu5fr8sLR1tuxrLywSRDYuVKq7QvbxdyT0FGof = var3;
      }

      @Override
      public String getName() {
         return this.m$$Fm0gfIxPTa0oZaXt5dZMVqiMW1MLgG7T1Htc4iuPCRT1hArFy0PHyBltKirWu5fr8sLR1tuxrLywSRDYuVKq7QvbxdyT0FGof;
      }

      public abstract List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(AutoFarmModule var1);

      // $VF: synthetic method
      private static AutoFarmModule.MioEnum1585[] m$$MhxlcssVtg2zh17y27h5WLEUaVkROmtrwrX5GAxYuxacqoy4K8u4oaWP1XRGtk9d3rslIZU4v9OCihfgRN0DfFkDEPLBofxyY() {
         return new AutoFarmModule.MioEnum1585[]{CROSSHAIR, SPHERE};
      }
   }

   public enum MioEnum1588 implements MioContract1193 {
      NONE("None"),
      NORMAL("Normal"),
      SILENT("Silent");

      private final String m$$pkY3OcI6jYXmm8edbhg0zzgP1gHYxlnlRrB99XTCM05Ox7rlZi4flsuRRFqhCgggkWEcJxUyyV0FkOYkaZbahFde2xVSrFTDN;

      MioEnum1588(String var3) {
         this.m$$pkY3OcI6jYXmm8edbhg0zzgP1gHYxlnlRrB99XTCM05Ox7rlZi4flsuRRFqhCgggkWEcJxUyyV0FkOYkaZbahFde2xVSrFTDN = var3;
      }

      @Override
      public String getName() {
         return this.m$$pkY3OcI6jYXmm8edbhg0zzgP1gHYxlnlRrB99XTCM05Ox7rlZi4flsuRRFqhCgggkWEcJxUyyV0FkOYkaZbahFde2xVSrFTDN;
      }

      // $VF: synthetic method
      private static AutoFarmModule.MioEnum1588[] m$$A1cOsvU49F48Uu89e7mRtORlh9w9nRn33KDZrN9gW5TSECFaMx8cHH2fxNNo1MdcN35lVXRo1c0E2GaVnRZX0q4DbrYkflqGq() {
         return new AutoFarmModule.MioEnum1588[]{NONE, NORMAL, SILENT};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private AutoFarmModule m$$w4aNjw2jDCEMgpNc982cz3JL4ogd8xnABekdMMmQf4PtU8MVjYcwyc9weYzxgeb3NqvYSPdoENGOdhEzgo2TG67MsMyAmSueJ;

      public VisibilityRule01(AutoFarmModule var1) {
         this.m$$w4aNjw2jDCEMgpNc982cz3JL4ogd8xnABekdMMmQf4PtU8MVjYcwyc9weYzxgeb3NqvYSPdoENGOdhEzgo2TG67MsMyAmSueJ = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$w4aNjw2jDCEMgpNc982cz3JL4ogd8xnABekdMMmQf4PtU8MVjYcwyc9weYzxgeb3NqvYSPdoENGOdhEzgo2TG67MsMyAmSueJ.m$$Sa7AhW5spwc4Gb4BZPWMBSqrkv2zTpf4JgFYpb018Gg9fZA0fozyUYB3GuhtL0tAenihI9MAPKMeydi921IJqDFj1jSmBmtxn;
         return var2.getValue() == AutoFarmModule.MioEnum1585.SPHERE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private AutoFarmModule m$$0CbtcQUIlYXlYbYVLcAJpJ3BbNexn8PbJrXz4ssDzWEbPEvWmuAKsX7jwZuN4oRL3jbSlhSFm5mpbj63CWnkipNo6mva5mPna;

      public VisibilityRule02(AutoFarmModule var1) {
         this.m$$0CbtcQUIlYXlYbYVLcAJpJ3BbNexn8PbJrXz4ssDzWEbPEvWmuAKsX7jwZuN4oRL3jbSlhSFm5mpbj63CWnkipNo6mva5mPna = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$0CbtcQUIlYXlYbYVLcAJpJ3BbNexn8PbJrXz4ssDzWEbPEvWmuAKsX7jwZuN4oRL3jbSlhSFm5mpbj63CWnkipNo6mva5mPna.m$$nF0jWEV8OzwISh5cBmwI5lxWVhItvoV5RdAd9RBQEqjChvc0Qtq8idjLMyFkdQ5BzcNoZe8XTrPaqA5P2wIcvJ9V4jLRitsTH;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private AutoFarmModule m$$5opjSm75qGyKF82tfP2kgm1GmGRvivVoZ4yPEr2rqMYyDB6jSmRkHYV4Au4ek75xZzgmF5MObcjpp8ejDP8PvOuMDX3DykPNT;

      public VisibilityRule03(AutoFarmModule var1) {
         this.m$$5opjSm75qGyKF82tfP2kgm1GmGRvivVoZ4yPEr2rqMYyDB6jSmRkHYV4Au4ek75xZzgmF5MObcjpp8ejDP8PvOuMDX3DykPNT = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$5opjSm75qGyKF82tfP2kgm1GmGRvivVoZ4yPEr2rqMYyDB6jSmRkHYV4Au4ek75xZzgmF5MObcjpp8ejDP8PvOuMDX3DykPNT.m$$nF0jWEV8OzwISh5cBmwI5lxWVhItvoV5RdAd9RBQEqjChvc0Qtq8idjLMyFkdQ5BzcNoZe8XTrPaqA5P2wIcvJ9V4jLRitsTH;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private AutoFarmModule m$$5FC5u7TXTGioSoF7LUwJ2guCmAozf7l8BW8EMSnYl3xGz1DzCMsVmqK5WBME36E3PTlLkpwIOVC12aejMKVRItkAolZVeaa89;

      public VisibilityRule04(AutoFarmModule var1) {
         this.m$$5FC5u7TXTGioSoF7LUwJ2guCmAozf7l8BW8EMSnYl3xGz1DzCMsVmqK5WBME36E3PTlLkpwIOVC12aejMKVRItkAolZVeaa89 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$5FC5u7TXTGioSoF7LUwJ2guCmAozf7l8BW8EMSnYl3xGz1DzCMsVmqK5WBME36E3PTlLkpwIOVC12aejMKVRItkAolZVeaa89.m$$KfnVIsmtgkoge3oZuoueTIvgMr7vDBNd7EqpzQLNakdYcbTS1z7FiOv0e4efltAdKsnml9IaHzRoI2c0YsBNDdd6VZft7y54h;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private AutoFarmModule m$$B2T6kO6WxmdutHPWjEMxlYldZCrSARF1M0Fu2izTK7uvkvmff7anjmvoN82U0PCsz3YM6mfhASPtW0bPBAMvTxIUeFew3DCBe;

      public VisibilityRule05(AutoFarmModule var1) {
         this.m$$B2T6kO6WxmdutHPWjEMxlYldZCrSARF1M0Fu2izTK7uvkvmff7anjmvoN82U0PCsz3YM6mfhASPtW0bPBAMvTxIUeFew3DCBe = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$B2T6kO6WxmdutHPWjEMxlYldZCrSARF1M0Fu2izTK7uvkvmff7anjmvoN82U0PCsz3YM6mfhASPtW0bPBAMvTxIUeFew3DCBe.m$$KfnVIsmtgkoge3oZuoueTIvgMr7vDBNd7EqpzQLNakdYcbTS1z7FiOv0e4efltAdKsnml9IaHzRoI2c0YsBNDdd6VZft7y54h;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private AutoFarmModule m$$PJDWNOBWadoS9kjpVXTKfupknfc705p2WPD16s7BIUr5kQA78ynR4hfz4y78fBTHUft2EkKiC0Jl9Qg09psVsDRu4XlFm3IM0;

      public VisibilityRule06(AutoFarmModule var1) {
         this.m$$PJDWNOBWadoS9kjpVXTKfupknfc705p2WPD16s7BIUr5kQA78ynR4hfz4y78fBTHUft2EkKiC0Jl9Qg09psVsDRu4XlFm3IM0 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$PJDWNOBWadoS9kjpVXTKfupknfc705p2WPD16s7BIUr5kQA78ynR4hfz4y78fBTHUft2EkKiC0Jl9Qg09psVsDRu4XlFm3IM0.m$$KfnVIsmtgkoge3oZuoueTIvgMr7vDBNd7EqpzQLNakdYcbTS1z7FiOv0e4efltAdKsnml9IaHzRoI2c0YsBNDdd6VZft7y54h;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private AutoFarmModule m$$1GUSKj4wvZHhKwXW6Z5cWMXxrnFZryDY9cuYX1XvhJEtQ151RuOTADRSM0yKHc1OSjXYiml3qqTc1oPbwpeg5QgooakGcFDUZ;

      public VisibilityRule07(AutoFarmModule var1) {
         this.m$$1GUSKj4wvZHhKwXW6Z5cWMXxrnFZryDY9cuYX1XvhJEtQ151RuOTADRSM0yKHc1OSjXYiml3qqTc1oPbwpeg5QgooakGcFDUZ = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$1GUSKj4wvZHhKwXW6Z5cWMXxrnFZryDY9cuYX1XvhJEtQ151RuOTADRSM0yKHc1OSjXYiml3qqTc1oPbwpeg5QgooakGcFDUZ.m$$KfnVIsmtgkoge3oZuoueTIvgMr7vDBNd7EqpzQLNakdYcbTS1z7FiOv0e4efltAdKsnml9IaHzRoI2c0YsBNDdd6VZft7y54h;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
