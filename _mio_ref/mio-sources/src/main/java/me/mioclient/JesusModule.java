package me.mioclient;

import java.util.Iterator;
import java.util.Set;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1924;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;

public class JesusModule extends Module {
   private MioType0042 m$$bk7JY6upU9dwlaMdym9LC42Yo0BS0eM9OV35zbemaB3qU4SX7CIxXdVXCLPGTuOm8w2GvkyI3sChuWCNj3FGw4VxJ0WdSPCFE;
   private MioType0042 m$$aDQz5cK5wKrkZBBcz1omdNZRQaw1aF46U6xruNU4Q5ttlp3NJyOEUu1XPkMIxLzHwGCWyLE7qOjm8GxeIXqVXvuCpjp30oU1D;
   private MioType0042 m$$RyAv4Dfh4r6fziZuRxZTwfQi2rTAN1jDLA1h6FjOQkUeawDC43lkPAqQRPWO7dw6wej8PZP86oa5wzGGdYaGOn2EVRlbZLn1m;
   private final double[] m$$Hv4TSaQCJstZ5DLUE9MS5canjVv9ABYhjVGeU344WWSv7Iuvz81jwVwiZAEhKwfQpDglnvaLINrmqHXI2ZiTIjx0fgBshjEwC;
   private int m$$tzrHS6YCPfX5j5sq2Lnuvl43P74ZyCe6t2vuxQZ8DmOLIqH80Ou3Hi9fuFlRQUrdlH8Fu4CXGUIwWYp7RuxpwegTt8QzrUJ70;

   public JesusModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      JesusModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      double[] var10001 = new double[6];
      long var2 = 4590596676834315394L;
      var10001[0] = 0.08232659236482401;
      long var4 = 4594186111131777582L;
      var10001[1] = 0.13927999979019162;
      long var6 = 4595128048006538934L;
      var10001[2] = 0.1654239999427795;
      long var8 = 4592898539957638545L;
      var10001[3] = 0.11427136035293574;
      long var10 = 4586206011794593297L;
      var10001[4] = 0.04194693730418576;
      long var12 = 4578280644290880618L;
      var10001[5] = 0.01236341326161235;
      this.m$$Hv4TSaQCJstZ5DLUE9MS5canjVv9ABYhjVGeU344WWSv7Iuvz81jwVwiZAEhKwfQpDglnvaLINrmqHXI2ZiTIjx0fgBshjEwC = var10001;
   }

   @Override
   public void onToggle() {
      this.m$$tzrHS6YCPfX5j5sq2Lnuvl43P74ZyCe6t2vuxQZ8DmOLIqH80Ou3Hi9fuFlRQUrdlH8Fu4CXGUIwWYp7RuxpwegTt8QzrUJ70 = 0;
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$bk7JY6upU9dwlaMdym9LC42Yo0BS0eM9OV35zbemaB3qU4SX7CIxXdVXCLPGTuOm8w2GvkyI3sChuWCNj3FGw4VxJ0WdSPCFE;
      JesusModule.MioEnum0349 var2 = (JesusModule.MioEnum0349)var1.getValue();
      return var2.getName();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      int var3 = 750903442;
      JesusModule var2 = this;
      if (var2.m$$ggOdSOrqHAiQaUlpii1dEJb1T8l8te3qQzMhLtlkbChsDChtTWdavAvxqusFonUmjqNCzbGKg45bjzfwRJr8QPaGUnmM4XYZ1(var3)) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var4).isTouchingWater()) {
            ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            MioType0042 var5 = this.m$$bk7JY6upU9dwlaMdym9LC42Yo0BS0eM9OV35zbemaB3qU4SX7CIxXdVXCLPGTuOm8w2GvkyI3sChuWCNj3FGw4VxJ0WdSPCFE;
            double var10002;
            if (var5.getValue() == JesusModule.MioEnum0349.DOLPHIN) {
               long var6 = 4585911017040021081L;
               var10002 = 0.0399;
            } else {
               long var8 = 4590429028186199163L;
               MioType0042 var10 = this.m$$RyAv4Dfh4r6fziZuRxZTwfQi2rTAN1jDLA1h6FjOQkUeawDC43lkPAqQRPWO7dw6wej8PZP86oa5wzGGdYaGOn2EVRlbZLn1m;
               Float var11 = (Float)var10.getValue();
               var10002 = 0.08 * var11.floatValue();
            }

            double var17 = 0.0;
            double var15 = var10002;
            double var13 = 0.0;
            ClientPlayerEntity var12 = var10000;
            ((Entity)var12).addVelocity(var13, var15, var17);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType0042 var4 = this.m$$bk7JY6upU9dwlaMdym9LC42Yo0BS0eM9OV35zbemaB3qU4SX7CIxXdVXCLPGTuOm8w2GvkyI3sChuWCNj3FGw4VxJ0WdSPCFE;
      if (var4.getValue() == JesusModule.MioEnum0349.SOLID) {
         int var6 = 750903442;
         JesusModule var5 = this;
         if (var5.m$$ggOdSOrqHAiQaUlpii1dEJb1T8l8te3qQzMhLtlkbChsDChtTWdavAvxqusFonUmjqNCzbGKg45bjzfwRJr8QPaGUnmM4XYZ1(var6)) {
            MioType1552.MioType1555 var7 = var1;
            if (var7.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket var2
               )
             {
               MioType0042 var8 = this.m$$aDQz5cK5wKrkZBBcz1omdNZRQaw1aF46U6xruNU4Q5ttlp3NJyOEUu1XPkMIxLzHwGCWyLE7qOjm8GxeIXqVXvuCpjp30oU1D;
               Boolean var9 = (Boolean)var8.getValue();
               if (var9) {
                  int var11 = -2124548312;
                  JesusModule var10 = this;
                  if (var10.m$$TNLpdvcAUgfHjdYVwdrk0nAumnA4OhzSINcNVA41JEfyPGAtAkGMT5hIC5x7DynWOCJdtbivWF6w7EgBsZ5qa63GokxC6elSr(var11)) {
                     ((MioContract1924)var2).setOnGround(false);
                     MioContract1924 var10000 = (MioContract1924)var2;
                     double var13 = 0.0;
                     PlayerMoveC2SPacket var12 = var2;
                     var10000.setY(
                        var12.getY(var13)
                           + this.m$$Hv4TSaQCJstZ5DLUE9MS5canjVv9ABYhjVGeU344WWSv7Iuvz81jwVwiZAEhKwfQpDglnvaLINrmqHXI2ZiTIjx0fgBshjEwC[this.m$$tzrHS6YCPfX5j5sq2Lnuvl43P74ZyCe6t2vuxQZ8DmOLIqH80Ou3Hi9fuFlRQUrdlH8Fu4CXGUIwWYp7RuxpwegTt8QzrUJ70++]
                     );
                     this.m$$tzrHS6YCPfX5j5sq2Lnuvl43P74ZyCe6t2vuxQZ8DmOLIqH80Ou3Hi9fuFlRQUrdlH8Fu4CXGUIwWYp7RuxpwegTt8QzrUJ70 = this.m$$tzrHS6YCPfX5j5sq2Lnuvl43P74ZyCe6t2vuxQZ8DmOLIqH80Ou3Hi9fuFlRQUrdlH8Fu4CXGUIwWYp7RuxpwegTt8QzrUJ70
                        % this.m$$Hv4TSaQCJstZ5DLUE9MS5canjVv9ABYhjVGeU344WWSv7Iuvz81jwVwiZAEhKwfQpDglnvaLINrmqHXI2ZiTIjx0fgBshjEwC.length;
                  }
               }
            }

            return;
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0903 var1) {
      JesusModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((Entity)var3).isTouchingWater()) {
            MioType0042 var4 = this.m$$bk7JY6upU9dwlaMdym9LC42Yo0BS0eM9OV35zbemaB3qU4SX7CIxXdVXCLPGTuOm8w2GvkyI3sChuWCNj3FGw4VxJ0WdSPCFE;
            if (var4.getValue() == JesusModule.MioEnum0349.SOLID) {
               int var6 = 750903442;
               JesusModule var5 = this;
               if (var5.m$$ggOdSOrqHAiQaUlpii1dEJb1T8l8te3qQzMhLtlkbChsDChtTWdavAvxqusFonUmjqNCzbGKg45bjzfwRJr8QPaGUnmM4XYZ1(var6)) {
                  MioType0903 var7 = var1;
                  BlockPos var8 = var7.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
                  float var10000 = ((Vec3i)var8).getY();
                  int var9 = 1045220557;
                  double var23 = var10000 + 0.2F;
                  ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (var23 > ((Entity)var10).getY()) {
                     return;
                  }

                  MioType0903 var11 = var1;
                  BlockState var24 = var11.m$$o1vYgYazOAcWhHitZ7bmT1yA7IRvGnllQAudbQRHdbrBb209IvmOrM8cIxG7NTgGN43AuvxwjFDUpToyRTTnsFugfo9RFb6hw();
                  Block var13 = Blocks.WATER;
                  BlockState var12 = var24;
                  if (((AbstractBlockState)var12).isOf(var13)) {
                     long var14 = 4607182418800017408L;
                     long var16 = 4607002274814922588L;
                     long var18 = 4607182418800017408L;
                     Box var20 = new Box(0.0, 0.0, 0.0, 1.0, 0.98, 1.0);
                     VoxelShape var22 = VoxelShapes.cuboid(var20);
                     MioType0903 var21 = var1;
                     var21.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var22);
                  }

                  return;
               }
            }
         }
      }
   }

   public boolean m$$ggOdSOrqHAiQaUlpii1dEJb1T8l8te3qQzMhLtlkbChsDChtTWdavAvxqusFonUmjqNCzbGKg45bjzfwRJr8QPaGUnmM4XYZ1(int var1) {
      JesusModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input != null) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((Entity)var3).hasVehicle()) {
            PlayerInput var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
            if (!var4.sneak()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean m$$TNLpdvcAUgfHjdYVwdrk0nAumnA4OhzSINcNVA41JEfyPGAtAkGMT5hIC5x7DynWOCJdtbivWF6w7EgBsZ5qa63GokxC6elSr(int var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY - ((Entity)var4).getY();
      double var10000 = Math.abs(var5);
      long var7 = 4576918229304087675L;
      if (var10000 > 0.01) {
         return false;
      }

      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Set var10 = MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((LivingEntity)var9);
      Iterator var2 = var10.iterator();

      BlockPos var14;
      int var15;
      do {
         Iterator var11 = var2;
         if (!var11.hasNext()) {
            return true;
         }

         Iterator var12 = var2;
         BlockPos var3 = (BlockPos)var12.next();
         BlockPos var13 = var3;
         BlockPos var16 = var13.down();
         var15 = (1526299838 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
         var14 = var16;
      } while (MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var14, var15) == Blocks.WATER);

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Jesus";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to walk on water.";
   }

   public enum MioEnum0349 implements MioContract1193 {
      SOLID("Solid"),
      DOLPHIN("Dolphin");

      private final String m$$NYLL03WcsOG80xDvBg8rlgXaP2gj2djnwfDgqHaEOfC6nC8lZ8g4yRfNXpxXKJn59qxWDWrzyimhCTuMvt5CdS1vlLa6yQoET;

      MioEnum0349(String var3) {
         this.m$$NYLL03WcsOG80xDvBg8rlgXaP2gj2djnwfDgqHaEOfC6nC8lZ8g4yRfNXpxXKJn59qxWDWrzyimhCTuMvt5CdS1vlLa6yQoET = var3;
      }

      @Override
      public String getName() {
         return this.m$$NYLL03WcsOG80xDvBg8rlgXaP2gj2djnwfDgqHaEOfC6nC8lZ8g4yRfNXpxXKJn59qxWDWrzyimhCTuMvt5CdS1vlLa6yQoET;
      }

      // $VF: synthetic method
      private static JesusModule.MioEnum0349[] m$$ehX5qA8f5giRtaMQtp9jVqawavfNwADvkDlACRQpVgeDzSqDj1ShnW1TDDOIyhCo3YjZUjpeBc3asn6M4AznxZYUJ5AgAUO6h() {
         return new JesusModule.MioEnum0349[]{SOLID, DOLPHIN};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private JesusModule m$$rUME7idSEEl1HxfHp75xJz82MaKpD9AcwxkVRxMnpocnQJOp1yXHL4NgX6VAHx45zjvLmLvM5fy5nhKNJN1JtiKUsZvU7irEs;

      public VisibilityRule01(JesusModule var1) {
         this.m$$rUME7idSEEl1HxfHp75xJz82MaKpD9AcwxkVRxMnpocnQJOp1yXHL4NgX6VAHx45zjvLmLvM5fy5nhKNJN1JtiKUsZvU7irEs = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$rUME7idSEEl1HxfHp75xJz82MaKpD9AcwxkVRxMnpocnQJOp1yXHL4NgX6VAHx45zjvLmLvM5fy5nhKNJN1JtiKUsZvU7irEs.m$$bk7JY6upU9dwlaMdym9LC42Yo0BS0eM9OV35zbemaB3qU4SX7CIxXdVXCLPGTuOm8w2GvkyI3sChuWCNj3FGw4VxJ0WdSPCFE;
         return var2.getValue() == JesusModule.MioEnum0349.SOLID;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private JesusModule m$$Lst62TlBzei4JYPq19eWte1Hi7F8P1OGCENiOQvpg2O5J9eWeFkGUUe8WGQZt47SjPWhU0C2Mp8GzMh60cCatFwMbHdhU9vaW;

      public VisibilityRule02(JesusModule var1) {
         this.m$$Lst62TlBzei4JYPq19eWte1Hi7F8P1OGCENiOQvpg2O5J9eWeFkGUUe8WGQZt47SjPWhU0C2Mp8GzMh60cCatFwMbHdhU9vaW = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$Lst62TlBzei4JYPq19eWte1Hi7F8P1OGCENiOQvpg2O5J9eWeFkGUUe8WGQZt47SjPWhU0C2Mp8GzMh60cCatFwMbHdhU9vaW.m$$bk7JY6upU9dwlaMdym9LC42Yo0BS0eM9OV35zbemaB3qU4SX7CIxXdVXCLPGTuOm8w2GvkyI3sChuWCNj3FGw4VxJ0WdSPCFE;
         return var2.getValue() == JesusModule.MioEnum0349.SOLID;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
