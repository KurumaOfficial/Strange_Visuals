package me.mioclient;

import java.awt.Color;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class MioType1725 implements MioContract1416 {
   private static SpeedMineModule m$$nIqlTDjvQBSme21Ye07zZF7otQ6WEvMeqtqD3mlsW2pSgyaFmuOfk9tAtfTexH2z2GERvQ8rhPccXlIClOFEkBh5S0jGKtyAM;
   private final MioType1456 m$$1oosoMxLn1QMe6FiGHIFvXabE8DE6DBEqkCHxaXmCvtZuiGMPQmf0XedVnoV8rrFIKaqg7MwNWqp5hIabQxJ5e8L3yD0gWl9V = new MioType1456();
   private final BlockPos m$$0J2Ko9daKdowEQecF9zud4KkK1NJ1goWejP8xqJlnwARDYefWyXhlrdHEaJy6tB1u5EKrd9l9WbcaBfVox6L5t0aUAV6PWcd8;
   private Box m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;
   private long m$$vT9BQf47FFGArDxu1VsSKsIXu7b2pjzxnXkkdgwLAXSRCslMz4WHPDVfp2S76JlOcDNTZn8JpD5dkhQzN64yfZF0c5u2pDhWU = b(8553, 6271673989666795609L);
   private float m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4;
   private float m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt;
   private static int protectionSeed = -714211;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType1725(BlockPos var1, float var2) {
      this.m$$0J2Ko9daKdowEQecF9zud4KkK1NJ1goWejP8xqJlnwARDYefWyXhlrdHEaJy6tB1u5EKrd9l9WbcaBfVox6L5t0aUAV6PWcd8 = var1;
      this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 = var2;
      this.m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt = var2;
      MioType1456 var10000 = this.m$$1oosoMxLn1QMe6FiGHIFvXabE8DE6DBEqkCHxaXmCvtZuiGMPQmf0XedVnoV8rrFIKaqg7MwNWqp5hIabQxJ5e8L3yD0gWl9V;
      int var3 = (13 ^ protectionSeed & 0xFF) << 24
         | (5 ^ protectionSeed >>> 8 & 0xFF) << 16
         | (33 ^ protectionSeed >>> 16 & 0xFF) << 8
         | 199 ^ protectionSeed >>> 24 & 0xFF;
      float var10001 = Float.intBitsToFloat(var3);
      int var6 = (~(-237195868 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535);
      float var5 = var10001;
      MioType1456 var4 = var10000;
      var4.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5, var6);
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208 var1) {
      int var11 = 273292251 ^ protectionSeed;
      MioType1725 var10 = this;
      var10.m$$FreNJTFkXofbrmPxRnCGHNA5N5ROgNFJCyuXQdkB3SgArfKGw7t0U8FrGXsQz54USMol8P3xROTexhELVSOrbOfYXbT8zNxMb(var11);
      MioType0042 var12 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$hVrmgElQK0sbEd9Dp79SNqMzaaqEhZ1gu7IDxT3jqHV3OrORTJNUwErnv9YdnhC8CtoGrAzO9TQNuZ6baBj88zSkI96UwCefE;
      boolean var2 = var12.getValue() == MioEnum1507.INSTANT;
      int var14 = ((int)(b(9435, 2895072952639845864L) - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
         | (int)(b(31321, 321978834520746856L) - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535;
      MioType1725 var13 = this;
      label26:
      if (var13.isEmpty(var14)) {
         if (var2) {
            MioType0042 var15 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$JWvkCSmZbVQHW6uVrzb1RLhfWIFhhbnaiyu30kjdVJFwiQU8VOc43EksozK96CqoNa8FNO25NU7gp4MlvhbgBF85YEJS9OX0v;
            Boolean var16 = (Boolean)var15.getValue();
            if (var16) {
               break label26;
            }
         }

         MioType0042 var17 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$jbMTn2lX9t4LZBqwIuqsadJYQr4jNzPBkqLE58XiVNo2OD84Bqv7hkRzm68MMOYHCxatGJPvlBVpV40n2PWjoJuJEw9Nvkoad;
         Boolean var18 = (Boolean)var17.getValue();
         if (!var18) {
            return;
         }
      }

      BlockPos var20 = this.m$$0J2Ko9daKdowEQecF9zud4KkK1NJ1goWejP8xqJlnwARDYefWyXhlrdHEaJy6tB1u5EKrd9l9WbcaBfVox6L5t0aUAV6PWcd8;
      ClientWorld var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var3 = ((World)var19).getBlockState(var20);
      BlockPos var23 = this.m$$0J2Ko9daKdowEQecF9zud4KkK1NJ1goWejP8xqJlnwARDYefWyXhlrdHEaJy6tB1u5EKrd9l9WbcaBfVox6L5t0aUAV6PWcd8;
      ClientWorld var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var21 = var3;
      VoxelShape var4 = ((AbstractBlockState)var21).getOutlineShape((BlockView)var22, var23);
      VoxelShape var24 = var4;
      if (!var24.isEmpty()) {
         VoxelShape var25 = var4;
         this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO = var25.getBoundingBox();
      }

      float var10000 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      float var28 = this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4;
      float var27 = this.m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt;
      float var26 = var10000;
      float var5 = MathHelper.lerp(var26, var27, var28);
      int var29 = ((-1761929682 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1761929682 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
         ^ protectionSeed >>> 16;
      float var32 = Float.intBitsToFloat(var29);
      float var31 = 0.0F;
      float var30 = var5;
      float var6 = MathHelper.clamp(var30, var31, var32);
      int var34 = ((-1158532708 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-1158532708 ^ protectionSeed ^ protectionSeed << 1) << 29)
         ^ protectionSeed
         ^ protectionSeed >>> 1;
      MioType1456 var33 = this.m$$1oosoMxLn1QMe6FiGHIFvXabE8DE6DBEqkCHxaXmCvtZuiGMPQmf0XedVnoV8rrFIKaqg7MwNWqp5hIabQxJ5e8L3yD0gWl9V;
      float var7 = var33.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var34);
      int var37 = (~((34663 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (41310 ^ protectionSeed >>> 16 & 65535) & 65535;
      float var36 = var6;
      MioType1725 var35 = this;
      Color[] var8 = var35.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var36, var37);
      float var40 = var6;
      VoxelShape var39 = var4;
      MioType1725 var38 = this;
      Box var9 = var38.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var39, var40);
      MioType1208 var41 = var1;
      MatrixStack var51 = var41.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
      Color var10003 = var8[0];
      float var44 = var7;
      Color var43 = var10003;
      MioType1725 var42 = this;
      MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var51, var9, var42.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var43, var44)
      );
      MioType1208 var45 = var1;
      MatrixStack var52 = var45.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
      var10003 = var8[1];
      float var48 = var7;
      Color var47 = var10003;
      MioType1725 var46 = this;
      Color var10002 = var46.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var47, var48);
      MioType0042 var49 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$qSIePf2YfvkZ3tTtKp0UJQC9CwkklDFwQTnwDOfVRzZxFXWT4YMmFO30G5eFAFNDL37yPOmda8xFJDUEQldfz82apozD1lO6I;
      Float var50 = (Float)var49.getValue();
      MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var52, var9, var10002, var50);
   }

   public void m$$NwCasRiFSHiauOh6hDuYtai5Fid8IYB1VIh87MiqCDYdnJv9kMTXNtYkBgOuDOv6Pj3VgZHKgFOVzYXOSWCHWikBsIQfyw2WU() {
      this.m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt = this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4;
   }

   public void m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(float var1, int var2) {
      int var3 = (int)(b(514, 5863036308975735606L) ^ protectionSeed << 8 ^ var2 >>> 8);
      float var6 = Float.intBitsToFloat(var3);
      float var5 = 0.0F;
      float var4 = var1;
      var1 = MathHelper.clamp(var4, var5, var6);
      this.m$$vT9BQf47FFGArDxu1VsSKsIXu7b2pjzxnXkkdgwLAXSRCslMz4WHPDVfp2S76JlOcDNTZn8JpD5dkhQzN64yfZF0c5u2pDhWU = System.currentTimeMillis();
      float var8 = var1;
      float var7 = this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4;
      this.m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt = Math.min(var7, var8);
      this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 = var1;
   }

   public boolean m$$9OFv2PoQk1WoGryWQRzJEPzFauZG2PtWpHTek3tyZcCk5ihJ6oO6sC6wKzuJKeW72UfTnb9yctIlrUrXUpmBU0XDlWzLOnGNE(int var1) {
      int var3 = (((2115970291 ^ protectionSeed << 4) + var1 >>> 5 | (2115970291 ^ protectionSeed << 4) + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      MioType1456 var2 = this.m$$1oosoMxLn1QMe6FiGHIFvXabE8DE6DBEqkCHxaXmCvtZuiGMPQmf0XedVnoV8rrFIKaqg7MwNWqp5hIabQxJ5e8L3yD0gWl9V;
      return var2.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var3) == 0.0F;
   }

   public BlockPos m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(int var1) {
      return this.m$$0J2Ko9daKdowEQecF9zud4KkK1NJ1goWejP8xqJlnwARDYefWyXhlrdHEaJy6tB1u5EKrd9l9WbcaBfVox6L5t0aUAV6PWcd8;
   }

   private void m$$FreNJTFkXofbrmPxRnCGHNA5N5ROgNFJCyuXQdkB3SgArfKGw7t0U8FrGXsQz54USMol8P3xROTexhELVSOrbOfYXbT8zNxMb(int var1) {
      long var2 = System.currentTimeMillis() - this.m$$vT9BQf47FFGArDxu1VsSKsIXu7b2pjzxnXkkdgwLAXSRCslMz4WHPDVfp2S76JlOcDNTZn8JpD5dkhQzN64yfZF0c5u2pDhWU;
      if (var2 <= b(9184, 6209647266284532439L)) {
         MioType1456 var17 = this.m$$1oosoMxLn1QMe6FiGHIFvXabE8DE6DBEqkCHxaXmCvtZuiGMPQmf0XedVnoV8rrFIKaqg7MwNWqp5hIabQxJ5e8L3yD0gWl9V;
         int var4 = ((297929895 + (protectionSeed ^ var1) ^ 21) >>> 10 | (297929895 + (protectionSeed ^ var1) ^ 21) << 22) - (var1 << 14)
            ^ protectionSeed >>> 7;
         float var10001 = Float.intBitsToFloat(var4);
         int var7 = (2031181400 ^ protectionSeed << 2) - (~protectionSeed | var1) ^ var1 >>> 1;
         float var6 = var10001;
         MioType1456 var5 = var17;
         var5.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var6, var7);
      } else {
         MioType0042 var8 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$jbMTn2lX9t4LZBqwIuqsadJYQr4jNzPBkqLE58XiVNo2OD84Bqv7hkRzm68MMOYHCxatGJPvlBVpV40n2PWjoJuJEw9Nvkoad;
         Boolean var9 = (Boolean)var8.getValue();
         if (!var9) {
            int var12 = (783463207 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
            float var11 = 0.0F;
            MioType1456 var10 = this.m$$1oosoMxLn1QMe6FiGHIFvXabE8DE6DBEqkCHxaXmCvtZuiGMPQmf0XedVnoV8rrFIKaqg7MwNWqp5hIabQxJ5e8L3yD0gWl9V;
            var10.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var11, var12);
         } else {
            MioType1456 var10000 = this.m$$1oosoMxLn1QMe6FiGHIFvXabE8DE6DBEqkCHxaXmCvtZuiGMPQmf0XedVnoV8rrFIKaqg7MwNWqp5hIabQxJ5e8L3yD0gWl9V;
            long var15 = b(10311, 1335534991259695473L);
            float var14 = 0.0F;
            MioType1456 var13 = var10000;
            var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15);
         }
      }
   }

   private Color m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Color var1, float var2) {
      Color var3 = var1;
      return MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, (int)(var3.getAlpha() * var2)
      );
   }

   private Color[] m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(float var1, int var2) {
      MioType0042 var3 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$xVpV8fzK9EuLFZuHrR8Vuwhr5hWBm81PbsmUSdIKRLY5k7nSihR1GANDqlc0mE19CRP3bPuPt8X6WJZzhMxVSoxDtPxtPez2D;
      MioEnum0417 var10000 = (MioEnum0417)var3.getValue();
      SpeedMineModule var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      float var6 = var1;
      SpeedMineModule var5 = var10001;
      MioEnum0417 var4 = var10000;
      return var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
   }

   private Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(VoxelShape var1, float var2) {
      Box var3 = new Box(BlockPos.ORIGIN);
      BlockPos var4 = this.m$$0J2Ko9daKdowEQecF9zud4KkK1NJ1goWejP8xqJlnwARDYefWyXhlrdHEaJy6tB1u5EKrd9l9WbcaBfVox6L5t0aUAV6PWcd8;
      if (MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var4)) {
         if (this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO != null) {
            var3 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;
         }

         BlockPos var6 = this.m$$0J2Ko9daKdowEQecF9zud4KkK1NJ1goWejP8xqJlnwARDYefWyXhlrdHEaJy6tB1u5EKrd9l9WbcaBfVox6L5t0aUAV6PWcd8;
         Box var5 = var3;
         return var5.offset(var6);
      } else {
         VoxelShape var7 = var1;
         if (!var7.isEmpty()) {
            VoxelShape var8 = var1;
            var3 = var8.getBoundingBox();
         }

         BlockPos var10 = this.m$$0J2Ko9daKdowEQecF9zud4KkK1NJ1goWejP8xqJlnwARDYefWyXhlrdHEaJy6tB1u5EKrd9l9WbcaBfVox6L5t0aUAV6PWcd8;
         Box var9 = var3;
         var3 = var9.offset(var10);
         MioType0042 var11 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$5IPOEqejcXeFgEpg7F611n3otCm80wTQxmoiSyr6i03ZPSeRG8zMfqezr6HEl1b1bKTucTUYPkqVkfaL9B9xSBWPS2ye9n09O;
         MioEnum1245 var10000 = (MioEnum1245)var11.getValue();
         SpeedMineModule var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         float var15 = var2;
         Box var14 = var3;
         SpeedMineModule var13 = var10001;
         MioEnum1245 var12 = var10000;
         return var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var14, var15);
      }
   }

   private boolean isEmpty(int var1) {
      BlockPos var5 = this.m$$0J2Ko9daKdowEQecF9zud4KkK1NJ1goWejP8xqJlnwARDYefWyXhlrdHEaJy6tB1u5EKrd9l9WbcaBfVox6L5t0aUAV6PWcd8;
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var2 = ((World)var4).getBlockState(var5);
      BlockPos var8 = this.m$$0J2Ko9daKdowEQecF9zud4KkK1NJ1goWejP8xqJlnwARDYefWyXhlrdHEaJy6tB1u5EKrd9l9WbcaBfVox6L5t0aUAV6PWcd8;
      ClientWorld var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var6 = var2;
      VoxelShape var3 = ((AbstractBlockState)var6).getOutlineShape((BlockView)var7, var8);
      VoxelShape var9 = var3;
      if (!var9.isEmpty()) {
         BlockPos var10 = this.m$$0J2Ko9daKdowEQecF9zud4KkK1NJ1goWejP8xqJlnwARDYefWyXhlrdHEaJy6tB1u5EKrd9l9WbcaBfVox6L5t0aUAV6PWcd8;
         if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var10)) {
            return false;
         }
      }

      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 20786) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   private static void a() {
      g[0] = "p;!5y\u0010~2f=~\u000b33+| (S\u0004{\u0002#\u001eX46/#F/lg3\\\u0005w.[\u0016F\u0010.\u001bG\u001fX\u000fo9|\u0016c\u0016d\u0013C;y2G.d-J\u0011%6?+$\u0017Y2=\tq*i\nIlQ\u0014R=k(VMG\rW\u001dH/T\u00066\u001eY4Rf9?a\u0007p1h\u0011t";
      g[1] = "b!+Zxfi.:\u0015\u0019hb%>O";
      g[2] = "uI|!0e{@;)7~6Avh\u001f=vK4+\u0010iT] |/Hp[*%\u0017Zb\u007fb\u0003;F|\u001ak\u000b1gzn\u0010+?FWe\u0006-h@iA\b%<[bZ(~oL.I%\u0016.mpec|\u001bIOYg(/@[ef\"?Sj@\u000b\u0015-^SA6>5Y@d\u0002\t:";
      g[3] = "d`v\u0016J6ji1\u001eM-'h|_vm<J.)b\u000bOs\u001c\u0019Yok_\u0011<T\u0000}A\b\u001aH\u001d:d5\u0001q7>ml:Bljw<9I\r^Un\u0010S?d34\u0018A5=7 J{\u0000E4,2g4;B\u0013.\u0014\u0001[Ci\u001f[1pO\u001f6\u0016-fd\u001cJl\u0000|I6<s";
      g[4] = float.class;
      h[4] = "java/lang/Float";
      g[5] = "M=tU&\u001c8\u0010i@~>y\u001dqFk";
      g[6] = "<'f`\u001a\b2.!h\u001d\u0013\u007f/l)6$&\u0007-a8Q\u001e/\r>\u001f >&\u0019k=_g\u0005,f\n6#u?yF\t31 [:\"\u001f$.J1(\u0013u=g1(\t\u0006/g\u00124\"#\u001cJ20\u00145!5>.\u0000 #L9Pc% [E>%\u0012\u0002a\u0014\u0001e\u0017\u007f@?\u0002\u0005{\r@2";
      g[7] = long.class;
      h[7] = "java/lang/Long";
      g[8] = int.class;
      h[8] = "java/lang/Integer";
      g[9] = "b\u0018[\u0016Fn\u007f\r\u00034\u0007cg\u000b";
      g[10] = "\u0012~I0\u0013\u007f\u0012~^l\u001fp\b5^r\u001fe\u000fD\u000f-F";
      g[11] = "\u0016xz3y(\u0016xmou'\f3mqu2\u000bB<.'y";
      g[12] = "q[\u0010alZ\u007fRWikA2S\u001a(n^[\r\u000fyOZ.Q\f\u007fLYxwP`kSQQsYMa$RuD=sk_oGiv$Nv:NYfwtOG^QxM5QDiMpjC\\z\bWfRo*HSzr[dW\u007fat[FOPDV{~\nOuvbNV__B";
      g[13] = boolean.class;
      h[13] = "java/lang/Boolean";
      g[14] = "4 \u00131)::)T9.!w(\u0019x)bn*t)7&a\fP14\u0006!\u000e|,\u0012,4=Z\u0004\u0013\u0002\u0015/gk1l0\u0010Mm\u00038)\n\f>\u000b\u0000+4P\f\u00066\u00102j\u0017\u0003>1\u0016Vd\u0019\u001c\n\u0017E%2\u0013..g,\r\u001b`\u000eP4-\u001eo#|9x\u00141.\u000e\u0012%\u001a1=\\\u0013u";
      g[15] = "Ks6N{EKs!\u0012wJQ8!\fw_VIpV#";
      g[16] = "7\u0007\u001aE\\#7\u0007\r\u0019P,-L\r\u0007P9*=XX\t";
      g[17] = "\r]uX5\u007f\r]b\u00049p\u0017\u0016b\u001a9e\u0010g3@`&";
      g[18] = "jw\u0000\u00185?jw\u0017D90p<\u0017Z9%wME\u000fjd";
      g[19] = "u%h_p\u0018{,/Ww\u00036-b\u0016i\u0005H)tFQ4(\u0005\u001fcu\u001d^\nw\u0004WBrt\u0003DM:b\fu\\]\u0001O1\u007f\u0006~\u0016b7\"G)\u0011~\u0004\tBn\u0011*\u0002\u0016W|\r\u007f:>vh\u0001]p-pNN_\u0014\u007f\u0001-E[\u0012tTwD},\u0005y]Co\u0016ttw\u0001[&sx*";
      g[20] = "Mh%CPUFg4\f-@T}6O";
      g[21] = "\"?Q-G|)0@b$q<6";
      g[22] = "#)!xP (&078 &)#";
      g[23] = "m\u0013\fj<bm\u0013\u001b60mwX\u001b(0xp)Kqb9";
      g[24] = void.class;
      h[24] = "java/lang/Void";
      g[25] = "\fRDAyy\u0007]U\u000e\u0015z\t_WA9";
      g[26] = "\u001bq\u0007MHc\u0015x@EOxXy\r\u0004X>\u0011fs\u0015D{\u000f[lZ`kE\u007fpQ`a/\"DmIe0LDnp?\u000ez[\u0016in9\u007fEHfu\u001eqktm;!ucrJ41Nx\u0013\u00134\u001bL\u007fZE`\u0002\"\u007fqGU\u0014Ll\u0010d_\u0019[Cy{\u007f\u0001,b\u0014LX  Amy";
      g[27] = "Q;r2\f1_25:\u000b*\u00123x{\r\u001cek\u0004\u0013\u0003&D?\n<-0E=6n#\u000bU\u001d;-\u000e\bon\tg\u0012hf8\u0006\u0014\u0001kF(93\f\nX0-(\u0007\u0012H\u0007?%\u0006jr6\u001bkS\u0018{\u0011e\u0017\u0014'i:\u0012\u0014\u001c6F:\u001b/\t\b\f\td0\u0001-m\r\u0015\n'ol\u001bj<\f";
      g[28] = "^IfCNh^Iq\u001fBgD\u0002q\u0001BrCs&X\u001b6";
      g[29] = "H\u0002\u0018\u001a\u000e\u001e=/\u0005\u000fV<|\"\u001d\tC";
      g[30] = "\u000e{30'pY\u007f<']dN=\u0003\u001b\fj0,9\u0007;`\u0002r6;<|,@\u0006>\u0011{>\u007fc6 ;.Z\u0006'\u0011g\u001ax'$\u0014J\rT&`<}\u001fCg&d~\tCn\u00048D)@\u001dc\u0006}]l>\u00047l%J.\u0002\rX8t\u00190>S\u0019T8\u0002!Z\fo$dbG(p\u001a[gp\\~;;0>\u001bq_fb8\u0000(`e4d\u001c\u0011?17s\u000f|-%!bb";
      g[31] = "]+e'+\u0010Rxi!\u001b\u0017Ma\u007f7}\u0000lz`7^\u001dT\u007fd!\u001bA\u000f\"gc$BY~{Z";
      g[32] = "xR\n\u001ftl&\u000e\u000f\u0016\u00140d\u0012\u0004+Z\t$R\"J{\n\u0001^\"@$\u0017\rg6-V\u001c/[\u000b\tp$'w[8k\rpN5.s\u0016/dW\u0000-/2\u0000!\u001bN*\u000bU\u0010\fro,a\u0015\u000f-7\u001aoS\u0010-$\u0002F :Vn(E$\nT\u001e\u0015F&-K\u0016x\u00053J\u007f(rs\"q+(.X\u0013\u0010p%\"]k@~)1E\u0002\u001fe<:>";
      g[33] = "\rg&?&c\u0001`4i[d\u000fu(57V[7tij\u0001Xxv=?a\u000f612[;\u00137'6;l]p(Rap\\f,26>\u001biHh*?\rm(?dx\u0002\t";
      g[34] = "k6\u0003\u0012h~4,MM\u0006}c.v\u001czgY5r\u0019auyR\u0001\rdrahC\u0013:!\u0005hMCixe?\u0003\u0004f\u001c";
      g[35] = "\u0010\tH\u0018=\u0011NUM\u0011]M\fIP\r<LL\"H\u001b\u001fVe)m\u000b9XL/m\u0018\u0004orU\u0014&\u0017jY7c\u001c1vX$NFctl.N\b&h];e8\u0013\u0019z\u0001w3\u0011s\u001a;b(?Zx\u0006r\u0015\u0010\u0015X\u0005mJ\u000fO\\'GO\u0011s^!g'\u001dbf\u0018h&7GB\u000f@vbUF\u0003Q\u00179XJ\u0006)G7TY\u001e@\u0018,ARe";
      g[36] = "L|\u0018U\u007f\u001cZ-\rP\u0011\u0015Kn\u0002W}'\u0016)X\b\u0011O[t\u0004Hp\u0014Vx\u00010z\u001fW*X\u000fnHL`b";
      g[37] = "E\u0005e\u001c\u0002QA\u0002f\u001eoQ\u0000\u0015Xa>_~\u0004b}\tULZmA\u000eIbh]D#NpW8L\u0012\u000e`r]]#RTP|^&\u007fC|}\u001a\u000eHQk<\\VKGk5~\nqghF\u00194H\u0013De~\u0005Ykbux?mv\\BJ\ffW|cx\u0013oBG\u007f\u001ePrfXA!UWI^m\u0018^R@\u0000\u0004\u001f\u001d\u0005JG8Q\bJO9>PQ[HYi\u001e\u0016T,\u0007v\u0010\tJ\u0010Ic_\f4";
      g[38] = "j\u000epyD4=\n\u007fn> *Ha.Ezf.fmx\u0005~]|L\u007f\u0002\\\"Ltc\bXXv/e=_\u001e{We%](Xh^#v4P}ozm!CN\u0006:m''Oz\u001dO\u0003dTC:z\u001f\u007fJg\bL;Dyr4?\u001dZpR$w\u0007mv@7I.xP\u000f'T>&\u0012\u00035d\nx(A+:Y\u001c(O{i\u0000|\u007f\u0001<fd";
      g[39] = "\u0007ypEwMP}j_Kg\u007fb\\j*^Ty0av\fEZR\u007ftlb}i@.\r\u0006ZjI:\rbZ7[\u0002nJD]\u00064lrWdP6Qy$g\u0007\u0005Xu}BA\u0007ObuPg\u0013NdJ<q\u000fP{%oA9[\u0007Yjf\u001bsU#\\`\u000b^q]}\u0002\u000bE[VM;v\n\u0002x4\u0004u\\^d\r\u0006;WU~7D%\t\u0006\u001a";
      g[40] = "\u0002emza3\u000e%h<\f;Ov\u0011\rl\u001c\f8\u001e)6>2j\r|o\f\u0007\u001d6=08Yf?\u0001@\u00199\u0005\u0018\u001bp\u0012S\u0017hzogS=\u001b\u0006k\u001d\u001fb\t-s1\u001cb\u000e\"K$'\u0011i<F?]?8zr\u001a;$2$v\u0005/g9\u001f`\u001bR>\u0006\u001fL\u00029\u0001\u0010\u001dK\u001a%1\u0010F2!\nf=%r7YbT|}`\f>4+3'\u0003Zj9eb\n9*/6fc";
      g[41] = "k\u001cRh\n[\u007fKI\"0\u0001m\u000fC7\\3:M\u0019i\u0000dlH\u001a6\u0001_|\u0015F,0[}\u0015E(Q\u0000p\u0019@PY\n9\u0019S BYy\u0015#";
      g[42] = "d\b[\u0018jSz\\Ijc\u0003}:N\u000eq\u0003\u0001]\u001b\r=\u0007m_E\u0015pn";
      g[43] = "\u00048Bk\u001e\u0015L%\u0006$l\n\u0011m`Y=\u0004o|ZE\n\u000e]\"Uy\r\u0012s\u0010e| \u0015a/\u0000t\u0011Uq\nee \tE(Df%$R\u0004E\"\r\u0013@\u0013\u0004dU\u0010V\u0013\rF\t*v\u0010~!7\u0013\u0002<]F\u0006\u0002z\u001aM@<6g$zr\u000f=F\u0004[@\u00104S?G&S)w y\u0019V\fX&U ]\tQx<#\u001dQR%\\tS\u0016]A_}\u0003\u0006Mx\u0002h\r\u000f=";
      g[44] = "\u001f_\u001c_,g_IO[EkL\\<\u0007=dH H\u0013'jE\u001a\n\ry9!";
      g[45] = "%po]R\u0014ke X,Mv~>\\@\u007f*3`;\u0013U}d&ZHXqa^\u0005^\u0019}|bKKVx\u0002";
      g[46] = "^Z=\\%\u001fR\u001a8\u001aH\u0013D(a\u00184\u0003?Xt\u0002&\u0016\u0005\u001aj\\ur\u000e\u000fx\u00193\u001bQ\u0014m\u0012H";
      g[47] = "?H-3\u0013\f!\u001ft5\u007fV0\u0013Du\u000e\r>\u0011$\"@J1u~>A\\5\u0015)p\u0006SQO5q\u0010W1\u0018{6\u001f3";
      g[48] = "*\u0017405j&W1vXbg\u0004Cv5A\ttCo\b`%Bwi\u0000w\u0011NFC\u0018A\u0002\u0015K1\u0002@$nCN\u0013v6xT`;MpsbE\"i\bgr3$?\u0016\u0018Cv\u0017W0q\u007f1dZ\u0010mjhh_pXWK\u0004j;H@H\u0006\\\fRgK6V\u001bBQ<*A;mg\few)Fi6'iw\u0015\rl2m9E`~&{((";
      g[49] = "\u007f\u0000kT\u0014\u0007!\u001e=N~\u0006x\u001c`@\u0017\nA\u0012`P\u0013l.\u0011xT\u0005\u0005q\nm_~";
      g[50] = "q5y8\n\u0006./7gd\n{6/+:\r{,+W^\u0015!>\"7\t[f1F";
      g[51] = "fY6pGy:\u001fwr9,(Mn@\u007f\u000bj\u0000@Zax}Q2wb%o(WVz-BZJkZ\u001bO\u001fE'r9Z?e]@3v0I\\Z\u0003M\b5 w\u0005}\u000eQQ|\tC=`TZ)jZqv{;[\\p#\t5[%kVt\u000f\u007f;U_S2v\u00041AX\u0017<\u001f4\u001b[;m\u001fa&Gw5\u001f\u000b";
      g[52] = "TLrrAmXK`$<jV^|xPX\u0002\u001f'!\u0007\u000f\u0001S\"pXoV\u001de\u007f<5J\u001cs{\\b\u0004[|\u001f\u0006~\u0005Mx\u007fQ0BB\u001c%M1TF|r\u0003v[\"";
      g[53] = "k:\t?\u0012\u0006piI3b\u0013o(P2\u000e!;m\tmbGh(I.\u000b\u0018s=BU";
      g[54] = "?| El83<%\u0003\u00010roE9P>\f~\u007f%g4> p\u0019`(\u0010\u0012@\u001cM/\u0002-%\u0014|o\u0012\b@\u0005M3&*a\u0006H\u001e1\u0006`B`)#\u0011!\u00048*5\u0011(&d\u0010\u0015\u0012[AZ)a>x&k8\u0019\u0018h Q\f\u0004&_\u0012b\u0007%\u0006~ }\u000e0=bF>\u0013\u0014\"\\yh;g)i\tsh'%\u0019Cpk1'y\u0014>,>C'\u000b03 \u007fi\u001e\u007f6^";
      g[55] = "t>\n\u0011/Ix~\u000fWBA9-|w\u0012DKo\u000eG/iQSa\u0017\u0018NQMur0Jg^|j\u0007clOyiz\u0014e\\Yr\u0010\\%X\u0003\u0010=^KGPs\u0004U*]jc3zkH\u0003k!IZm~u9|uzvQ(tqJzT\u0001Xj?\u000fk\u000fn_LRI8IKpP-xU+nWM/\u001bla3\u00102F{e\tR,\u0018(\u0001PI-Me8\r\\#D\u0015";
      g[56] = "_X\u0006\u007f\u007fFD\u000bFs\u000fS[J_rca\u000f\u000f\u0007*\u000f\bD\u0007Yk3FQH\\\u0015";
      g[57] = "W;6vyo\u0000?9a\u0003{\u0017}%tRt}\u0017%x2$`3'zX%|\u001d\"[BqVkbV@gT1$gsnt7\u0005azP\u0001(fXGL\u0006>\nLzs}`3a;Cp-0]9`F?#,\u007f][)%{X#{\u0000=Fdc\u000bj&rf'^+#x~F\u00065\u0018\u001d9o\u0005>>}n!B1Z s|U5`bm\"\u0006Q:wilV<(c\u007f};";
   }

   static {
      long[] var18 = new long[]{
         -4899832159473327734L,
         7205364602997275915L,
         5342882925273550927L,
         6104071789677575747L,
         3523755122692802684L,
         -8847115383433209105L,
         -203591642424383620L,
         1162661164501138743L,
         -1048977647272991416L,
         8916829833733642234L,
         -6870727894471980340L,
         5831861504132630835L,
         1820926073145489577L,
         2787508878542276364L,
         -750703056007937071L,
         2678220283584401359L,
         -757333145045910103L,
         1741809190443011178L,
         7436196864938165804L,
         -2596645636844721941L,
         -3349285627164282728L,
         -673100563486316156L,
         -244932214720600217L,
         -3348285238459033337L,
         -5923785418464625256L,
         4781975589626475112L,
         3509485104029064737L,
         5818713164599020239L,
         -2457836656804513885L,
         9139034014202668212L,
         -8011426277359699683L,
         2860928943778174030L,
         -8632537508936227305L,
         5859349002925654764L,
         7453818964596519467L,
         5185316912482520550L,
         -8765838546719060746L,
         8680141776465825919L,
         -8675731823325107305L,
         -106902137347964464L,
         278841025968700281L,
         4764720362561245692L,
         1244679388606437341L
      };
      c = var18;
      Integer[] var19 = new Integer[43];
      d = var19;
      long[] var20 = new long[]{
         783383325382966550L,
         2895072952639968554L,
         -6271673989666795610L,
         321978834520684954L,
         1335534991259695237L,
         6209647266284532403L,
         5863036308807043729L
      };
      e = var20;
      Long[] var21 = new Long[7];
      f = var21;
      Object[] var22 = new Object[]{
         "p;!5y\u0010~2f=~\u000b33+| (S\u0004{\u0002#\u001eX46/#F/lg3\\\u0005w.[\u0016F\u0010.\u001bG\u001fX\u000fo9|\u0016c\u0016d\u0013C;y2G.d-J\u0011%6?+$\u0017Y2=\tq*i\nIlQ\u0014R=k(VMG\rW\u001dH/T\u00066\u001eY4Rf9?a\u0007p1h\u0011t",
         "b!+Zxfi.:\u0015\u0019hb%>O",
         "uI|!0e{@;)7~6Avh\u001f=vK4+\u0010iT] |/Hp[*%\u0017Zb\u007fb\u0003;F|\u001ak\u000b1gzn\u0010+?FWe\u0006-h@iA\b%<[bZ(~oL.I%\u0016.mpec|\u001bIOYg(/@[ef\"?Sj@\u000b\u0015-^SA6>5Y@d\u0002\t:",
         "d`v\u0016J6ji1\u001eM-'h|_vm<J.)b\u000bOs\u001c\u0019Yok_\u0011<T\u0000}A\b\u001aH\u001d:d5\u0001q7>ml:Bljw<9I\r^Un\u0010S?d34\u0018A5=7 J{\u0000E4,2g4;B\u0013.\u0014\u0001[Ci\u001f[1pO\u001f6\u0016-fd\u001cJl\u0000|I6<s",
         float.class,
         "M=tU&\u001c8\u0010i@~>y\u001dqFk",
         "<'f`\u001a\b2.!h\u001d\u0013\u007f/l)6$&\u0007-a8Q\u001e/\r>\u001f >&\u0019k=_g\u0005,f\n6#u?yF\t31 [:\"\u001f$.J1(\u0013u=g1(\t\u0006/g\u00124\"#\u001cJ20\u00145!5>.\u0000 #L9Pc% [E>%\u0012\u0002a\u0014\u0001e\u0017\u007f@?\u0002\u0005{\r@2",
         long.class,
         int.class,
         "b\u0018[\u0016Fn\u007f\r\u00034\u0007cg\u000b",
         "\u0012~I0\u0013\u007f\u0012~^l\u001fp\b5^r\u001fe\u000fD\u000f-F",
         "\u0016xz3y(\u0016xmou'\f3mqu2\u000bB<.'y",
         "q[\u0010alZ\u007fRWikA2S\u001a(n^[\r\u000fyOZ.Q\f\u007fLYxwP`kSQQsYMa$RuD=sk_oGiv$Nv:NYfwtOG^QxM5QDiMpjC\\z\bWfRo*HSzr[dW\u007fat[FOPDV{~\nOuvbNV__B",
         boolean.class,
         "4 \u00131)::)T9.!w(\u0019x)bn*t)7&a\fP14\u0006!\u000e|,\u0012,4=Z\u0004\u0013\u0002\u0015/gk1l0\u0010Mm\u00038)\n\f>\u000b\u0000+4P\f\u00066\u00102j\u0017\u0003>1\u0016Vd\u0019\u001c\n\u0017E%2\u0013..g,\r\u001b`\u000eP4-\u001eo#|9x\u00141.\u000e\u0012%\u001a1=\\\u0013u",
         "Ks6N{EKs!\u0012wJQ8!\fw_VIpV#",
         "7\u0007\u001aE\\#7\u0007\r\u0019P,-L\r\u0007P9*=XX\t",
         "\r]uX5\u007f\r]b\u00049p\u0017\u0016b\u001a9e\u0010g3@`&",
         "jw\u0000\u00185?jw\u0017D90p<\u0017Z9%wME\u000fjd",
         "u%h_p\u0018{,/Ww\u00036-b\u0016i\u0005H)tFQ4(\u0005\u001fcu\u001d^\nw\u0004WBrt\u0003DM:b\fu\\]\u0001O1\u007f\u0006~\u0016b7\"G)\u0011~\u0004\tBn\u0011*\u0002\u0016W|\r\u007f:>vh\u0001]p-pNN_\u0014\u007f\u0001-E[\u0012tTwD},\u0005y]Co\u0016ttw\u0001[&sx*",
         "Mh%CPUFg4\f-@T}6O",
         "\"?Q-G|)0@b$q<6",
         "#)!xP (&078 &)#",
         "m\u0013\fj<bm\u0013\u001b60mwX\u001b(0xp)Kqb9",
         void.class,
         "\fRDAyy\u0007]U\u000e\u0015z\t_WA9",
         "\u001bq\u0007MHc\u0015x@EOxXy\r\u0004X>\u0011fs\u0015D{\u000f[lZ`kE\u007fpQ`a/\"DmIe0LDnp?\u000ez[\u0016in9\u007fEHfu\u001eqktm;!ucrJ41Nx\u0013\u00134\u001bL\u007fZE`\u0002\"\u007fqGU\u0014Ll\u0010d_\u0019[Cy{\u007f\u0001,b\u0014LX  Amy",
         "Q;r2\f1_25:\u000b*\u00123x{\r\u001cek\u0004\u0013\u0003&D?\n<-0E=6n#\u000bU\u001d;-\u000e\bon\tg\u0012hf8\u0006\u0014\u0001kF(93\f\nX0-(\u0007\u0012H\u0007?%\u0006jr6\u001bkS\u0018{\u0011e\u0017\u0014'i:\u0012\u0014\u001c6F:\u001b/\t\b\f\td0\u0001-m\r\u0015\n'ol\u001bj<\f",
         "^IfCNh^Iq\u001fBgD\u0002q\u0001BrCs&X\u001b6",
         "H\u0002\u0018\u001a\u000e\u001e=/\u0005\u000fV<|\"\u001d\tC",
         "\u000e{30'pY\u007f<']dN=\u0003\u001b\fj0,9\u0007;`\u0002r6;<|,@\u0006>\u0011{>\u007fc6 ;.Z\u0006'\u0011g\u001ax'$\u0014J\rT&`<}\u001fCg&d~\tCn\u00048D)@\u001dc\u0006}]l>\u00047l%J.\u0002\rX8t\u00190>S\u0019T8\u0002!Z\fo$dbG(p\u001a[gp\\~;;0>\u001bq_fb8\u0000(`e4d\u001c\u0011?17s\u000f|-%!bb",
         "]+e'+\u0010Rxi!\u001b\u0017Ma\u007f7}\u0000lz`7^\u001dT\u007fd!\u001bA\u000f\"gc$BY~{Z",
         "xR\n\u001ftl&\u000e\u000f\u0016\u00140d\u0012\u0004+Z\t$R\"J{\n\u0001^\"@$\u0017\rg6-V\u001c/[\u000b\tp$'w[8k\rpN5.s\u0016/dW\u0000-/2\u0000!\u001bN*\u000bU\u0010\fro,a\u0015\u000f-7\u001aoS\u0010-$\u0002F :Vn(E$\nT\u001e\u0015F&-K\u0016x\u00053J\u007f(rs\"q+(.X\u0013\u0010p%\"]k@~)1E\u0002\u001fe<:>",
         "\rg&?&c\u0001`4i[d\u000fu(57V[7tij\u0001Xxv=?a\u000f612[;\u00137'6;l]p(Rap\\f,26>\u001biHh*?\rm(?dx\u0002\t",
         "k6\u0003\u0012h~4,MM\u0006}c.v\u001czgY5r\u0019auyR\u0001\rdrahC\u0013:!\u0005hMCixe?\u0003\u0004f\u001c",
         "\u0010\tH\u0018=\u0011NUM\u0011]M\fIP\r<LL\"H\u001b\u001fVe)m\u000b9XL/m\u0018\u0004orU\u0014&\u0017jY7c\u001c1vX$NFctl.N\b&h];e8\u0013\u0019z\u0001w3\u0011s\u001a;b(?Zx\u0006r\u0015\u0010\u0015X\u0005mJ\u000fO\\'GO\u0011s^!g'\u001dbf\u0018h&7GB\u000f@vbUF\u0003Q\u00179XJ\u0006)G7TY\u001e@\u0018,ARe",
         "L|\u0018U\u007f\u001cZ-\rP\u0011\u0015Kn\u0002W}'\u0016)X\b\u0011O[t\u0004Hp\u0014Vx\u00010z\u001fW*X\u000fnHL`b",
         "E\u0005e\u001c\u0002QA\u0002f\u001eoQ\u0000\u0015Xa>_~\u0004b}\tULZmA\u000eIbh]D#NpW8L\u0012\u000e`r]]#RTP|^&\u007fC|}\u001a\u000eHQk<\\VKGk5~\nqghF\u00194H\u0013De~\u0005Ykbux?mv\\BJ\ffW|cx\u0013oBG\u007f\u001ePrfXA!UWI^m\u0018^R@\u0000\u0004\u001f\u001d\u0005JG8Q\bJO9>PQ[HYi\u001e\u0016T,\u0007v\u0010\tJ\u0010Ic_\f4",
         "j\u000epyD4=\n\u007fn> *Ha.Ezf.fmx\u0005~]|L\u007f\u0002\\\"Ltc\bXXv/e=_\u001e{We%](Xh^#v4P}ozm!CN\u0006:m''Oz\u001dO\u0003dTC:z\u001f\u007fJg\bL;Dyr4?\u001dZpR$w\u0007mv@7I.xP\u000f'T>&\u0012\u00035d\nx(A+:Y\u001c(O{i\u0000|\u007f\u0001<fd",
         "\u0007ypEwMP}j_Kg\u007fb\\j*^Ty0av\fEZR\u007ftlb}i@.\r\u0006ZjI:\rbZ7[\u0002nJD]\u00064lrWdP6Qy$g\u0007\u0005Xu}BA\u0007ObuPg\u0013NdJ<q\u000fP{%oA9[\u0007Yjf\u001bsU#\\`\u000b^q]}\u0002\u000bE[VM;v\n\u0002x4\u0004u\\^d\r\u0006;WU~7D%\t\u0006\u001a",
         "\u0002emza3\u000e%h<\f;Ov\u0011\rl\u001c\f8\u001e)6>2j\r|o\f\u0007\u001d6=08Yf?\u0001@\u00199\u0005\u0018\u001bp\u0012S\u0017hzogS=\u001b\u0006k\u001d\u001fb\t-s1\u001cb\u000e\"K$'\u0011i<F?]?8zr\u001a;$2$v\u0005/g9\u001f`\u001bR>\u0006\u001fL\u00029\u0001\u0010\u001dK\u001a%1\u0010F2!\nf=%r7YbT|}`\f>4+3'\u0003Zj9eb\n9*/6fc",
         "k\u001cRh\n[\u007fKI\"0\u0001m\u000fC7\\3:M\u0019i\u0000dlH\u001a6\u0001_|\u0015F,0[}\u0015E(Q\u0000p\u0019@PY\n9\u0019S BYy\u0015#",
         "d\b[\u0018jSz\\Ijc\u0003}:N\u000eq\u0003\u0001]\u001b\r=\u0007m_E\u0015pn",
         "\u00048Bk\u001e\u0015L%\u0006$l\n\u0011m`Y=\u0004o|ZE\n\u000e]\"Uy\r\u0012s\u0010e| \u0015a/\u0000t\u0011Uq\nee \tE(Df%$R\u0004E\"\r\u0013@\u0013\u0004dU\u0010V\u0013\rF\t*v\u0010~!7\u0013\u0002<]F\u0006\u0002z\u001aM@<6g$zr\u000f=F\u0004[@\u00104S?G&S)w y\u0019V\fX&U ]\tQx<#\u001dQR%\\tS\u0016]A_}\u0003\u0006Mx\u0002h\r\u000f=",
         "\u001f_\u001c_,g_IO[EkL\\<\u0007=dH H\u0013'jE\u001a\n\ry9!",
         "%po]R\u0014ke X,Mv~>\\@\u007f*3`;\u0013U}d&ZHXqa^\u0005^\u0019}|bKKVx\u0002",
         "^Z=\\%\u001fR\u001a8\u001aH\u0013D(a\u00184\u0003?Xt\u0002&\u0016\u0005\u001aj\\ur\u000e\u000fx\u00193\u001bQ\u0014m\u0012H",
         "?H-3\u0013\f!\u001ft5\u007fV0\u0013Du\u000e\r>\u0011$\"@J1u~>A\\5\u0015)p\u0006SQO5q\u0010W1\u0018{6\u001f3",
         "*\u0017405j&W1vXbg\u0004Cv5A\ttCo\b`%Bwi\u0000w\u0011NFC\u0018A\u0002\u0015K1\u0002@$nCN\u0013v6xT`;MpsbE\"i\bgr3$?\u0016\u0018Cv\u0017W0q\u007f1dZ\u0010mjhh_pXWK\u0004j;H@H\u0006\\\fRgK6V\u001bBQ<*A;mg\few)Fi6'iw\u0015\rl2m9E`~&{((",
         "\u007f\u0000kT\u0014\u0007!\u001e=N~\u0006x\u001c`@\u0017\nA\u0012`P\u0013l.\u0011xT\u0005\u0005q\nm_~",
         "q5y8\n\u0006./7gd\n{6/+:\r{,+W^\u0015!>\"7\t[f1F",
         "fY6pGy:\u001fwr9,(Mn@\u007f\u000bj\u0000@Zax}Q2wb%o(WVz-BZJkZ\u001bO\u001fE'r9Z?e]@3v0I\\Z\u0003M\b5 w\u0005}\u000eQQ|\tC=`TZ)jZqv{;[\\p#\t5[%kVt\u000f\u007f;U_S2v\u00041AX\u0017<\u001f4\u001b[;m\u001fa&Gw5\u001f\u000b",
         "TLrrAmXK`$<jV^|xPX\u0002\u001f'!\u0007\u000f\u0001S\"pXoV\u001de\u007f<5J\u001cs{\\b\u0004[|\u001f\u0006~\u0005Mx\u007fQ0BB\u001c%M1TF|r\u0003v[\"",
         "k:\t?\u0012\u0006piI3b\u0013o(P2\u000e!;m\tmbGh(I.\u000b\u0018s=BU",
         "?| El83<%\u0003\u00010roE9P>\f~\u007f%g4> p\u0019`(\u0010\u0012@\u001cM/\u0002-%\u0014|o\u0012\b@\u0005M3&*a\u0006H\u001e1\u0006`B`)#\u0011!\u00048*5\u0011(&d\u0010\u0015\u0012[AZ)a>x&k8\u0019\u0018h Q\f\u0004&_\u0012b\u0007%\u0006~ }\u000e0=bF>\u0013\u0014\"\\yh;g)i\tsh'%\u0019Cpk1'y\u0014>,>C'\u000b03 \u007fi\u001e\u007f6^",
         "t>\n\u0011/Ix~\u000fWBA9-|w\u0012DKo\u000eG/iQSa\u0017\u0018NQMur0Jg^|j\u0007clOyiz\u0014e\\Yr\u0010\\%X\u0003\u0010=^KGPs\u0004U*]jc3zkH\u0003k!IZm~u9|uzvQ(tqJzT\u0001Xj?\u000fk\u000fn_LRI8IKpP-xU+nWM/\u001bla3\u00102F{e\tR,\u0018(\u0001PI-Me8\r\\#D\u0015",
         "_X\u0006\u007f\u007fFD\u000bFs\u000fS[J_rca\u000f\u000f\u0007*\u000f\bD\u0007Yk3FQH\\\u0015",
         "W;6vyo\u0000?9a\u0003{\u0017}%tRt}\u0017%x2$`3'zX%|\u001d\"[BqVkbV@gT1$gsnt7\u0005azP\u0001(fXGL\u0006>\nLzs}`3a;Cp-0]9`F?#,\u007f][)%{X#{\u0000=Fdc\u000bj&rf'^+#x~F\u00065\u0018\u001d9o\u0005>>}n!B1Z s|U5`bm\"\u0006Q:wilV<(c\u007f};"
      };
      g = var22;
      String[] var23 = new String[58];
      var23[4] = "java/lang/Float";
      var23[7] = "java/lang/Long";
      var23[8] = "java/lang/Integer";
      var23[13] = "java/lang/Boolean";
      var23[24] = "java/lang/Void";
      h = var23;
      long var16 = b(31028, 8350640983440173062L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
