package me.mioclient;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;

public final class MioType0903 extends MioType0065 {
   public static final MioType0903 m$$Z9SRP4dTUETEM33k1817G2QOQ97mSFVNCgzA2AW10A5tQy1PR3ini5pxKCabJVSN9eXXtPcq2dVX3xnEEfGs712GnXKVEcnxW = new MioType0903();
   private VoxelShape m$$OyqmzSYjV52sm3gW4eECcp5oOaoGWswsto20o2pzKb0bQbRYmiByHjHcc3601Ff8fb48j1aid3wNenUp0fSBvSyIBFOok4zfK;
   private BlockPos pos;
   private BlockState state;
   private static int protectionSeed;

   private MioType0903() {
   }

   public static MioType0903 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      VoxelShape var0, BlockPos var1, BlockState var2
   ) {
      m$$Z9SRP4dTUETEM33k1817G2QOQ97mSFVNCgzA2AW10A5tQy1PR3ini5pxKCabJVSN9eXXtPcq2dVX3xnEEfGs712GnXKVEcnxW.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var0
      );
      m$$Z9SRP4dTUETEM33k1817G2QOQ97mSFVNCgzA2AW10A5tQy1PR3ini5pxKCabJVSN9eXXtPcq2dVX3xnEEfGs712GnXKVEcnxW.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(
         var1
      );
      m$$Z9SRP4dTUETEM33k1817G2QOQ97mSFVNCgzA2AW10A5tQy1PR3ini5pxKCabJVSN9eXXtPcq2dVX3xnEEfGs712GnXKVEcnxW.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         var2
      );
      return m$$Z9SRP4dTUETEM33k1817G2QOQ97mSFVNCgzA2AW10A5tQy1PR3ini5pxKCabJVSN9eXXtPcq2dVX3xnEEfGs712GnXKVEcnxW;
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(VoxelShape var1) {
      this.m$$OyqmzSYjV52sm3gW4eECcp5oOaoGWswsto20o2pzKb0bQbRYmiByHjHcc3601Ff8fb48j1aid3wNenUp0fSBvSyIBFOok4zfK = var1;
   }

   public void m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(BlockPos var1) {
      this.pos = var1;
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(BlockState var1) {
      this.state = var1;
   }

   public VoxelShape m$$WY7CeWXVaTYG6HQcBizbeIvJ3yO07cEg9dkJPvzjz8n096gjA5hgRPv0TuEhLbqtkypiVPa16kZC7I8W5v9HdZJe4rsLweAzO() {
      return this.m$$OyqmzSYjV52sm3gW4eECcp5oOaoGWswsto20o2pzKb0bQbRYmiByHjHcc3601Ff8fb48j1aid3wNenUp0fSBvSyIBFOok4zfK;
   }

   public BlockPos m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ() {
      return this.pos;
   }

   public BlockState m$$o1vYgYazOAcWhHitZ7bmT1yA7IRvGnllQAudbQRHdbrBb209IvmOrM8cIxG7NTgGN43AuvxwjFDUpToyRTTnsFugfo9RFb6hw() {
      return this.state;
   }
}
