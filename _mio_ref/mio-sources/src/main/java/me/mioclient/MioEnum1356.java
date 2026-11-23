package me.mioclient;

import java.util.Arrays;
import java.util.List;
import net.minecraft.util.math.Vec3i;

public enum MioEnum1356 implements MioContract1193 {
   FULL(
      "Full",
      new Vec3i(1, 0, 0),
      new Vec3i(0, 0, 1),
      new Vec3i(-1, 0, 0),
      new Vec3i(0, 0, -1),
      new Vec3i(1, 1, 0),
      new Vec3i(0, 1, 1),
      new Vec3i(-1, 1, 0),
      new Vec3i(0, 1, -1),
      new Vec3i(0, 2, 0),
      new Vec3i(0, 3, 0)
   ),
   SURROUND("Surround", new Vec3i(1, 0, 0), new Vec3i(0, 0, 1), new Vec3i(-1, 0, 0), new Vec3i(0, 0, -1)),
   CEV("Cev", new Vec3i(0, 2, 0), new Vec3i(0, 3, 0)),
   CEV_EXTENDED("CevExtend", new Vec3i(1, 1, 0), new Vec3i(0, 1, 1), new Vec3i(-1, 1, 0), new Vec3i(0, 1, -1));

   private final String m$$F0cSXKEfcZzmWM4vZR15VgDSTTrOCKySZLRm1xxUYPCao5rX84FERkXbUDsfw5ddIirfvYSBsvUcP9K6PgWrLi0MfTW2wtoLr;
   private final List m$$CPwMcHY5uN9EB39iXxrKc0WPgjTP7ut9kAeCvWuY5IzEBeHGuAkaLggN0yKp4NA3MaSvNFPSkLgTrlUDvXich04CbGoPfYu6E;

   MioEnum1356(String var3, Vec3i... var4) {
      this.m$$F0cSXKEfcZzmWM4vZR15VgDSTTrOCKySZLRm1xxUYPCao5rX84FERkXbUDsfw5ddIirfvYSBsvUcP9K6PgWrLi0MfTW2wtoLr = var3;
      Vec3i[] var5 = var4;
      this.m$$CPwMcHY5uN9EB39iXxrKc0WPgjTP7ut9kAeCvWuY5IzEBeHGuAkaLggN0yKp4NA3MaSvNFPSkLgTrlUDvXich04CbGoPfYu6E = Arrays.asList(var5);
   }

   @Override
   public String getName() {
      return this.m$$F0cSXKEfcZzmWM4vZR15VgDSTTrOCKySZLRm1xxUYPCao5rX84FERkXbUDsfw5ddIirfvYSBsvUcP9K6PgWrLi0MfTW2wtoLr;
   }

   public List m$$0KrHVg66eZLyT5l5cHBigBePdaOGI2pVk0fgZBJMslVinEfllknKzspW5JLg959n2Rn5KuJEA7VJuxUmyK0vPKw84vpbBKmJb() {
      return this.m$$CPwMcHY5uN9EB39iXxrKc0WPgjTP7ut9kAeCvWuY5IzEBeHGuAkaLggN0yKp4NA3MaSvNFPSkLgTrlUDvXich04CbGoPfYu6E;
   }

   // $VF: synthetic method
   private static MioEnum1356[] m$$xCSQYHdN4DtLlxfphAeejqOrGM2aDj4CJJPk2Hosa0PBv4RbslCWGIMBoyc5GS4I8oYQnZN1PrFPZ98d7pzex3slOKcCiNhrS() {
      return new MioEnum1356[]{FULL, SURROUND, CEV, CEV_EXTENDED};
   }
}
