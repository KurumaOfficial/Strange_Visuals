package me.mioclient;

import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;

public final class MioType0106 extends MioType0065 {
   private MatrixStack m$$XHFxFAw4tBMEuQi2zqtbmvSoGpibNr5bzG7GYldHYRiiO4wCF8xtHugGNFOSart093v2s5Wyxy14hj4yLVgnXLYiT9FhIefvf;
   private VertexConsumer m$$PciGzJA9kPD0pvzAnBcNrK6yehb8DzSZgrd9kJkpscGEvJLRa1iS6F7HHPB7iOV7TsubGtMqie1ZpOGCNqcAubCATzM9KnVoh;
   private BlockPos pos;
   private BlockState state;
   private static int protectionSeed;

   public MioType0106(MatrixStack var1, VertexConsumer var2, BlockPos var3, BlockState var4) {
      this.m$$XHFxFAw4tBMEuQi2zqtbmvSoGpibNr5bzG7GYldHYRiiO4wCF8xtHugGNFOSart093v2s5Wyxy14hj4yLVgnXLYiT9FhIefvf = var1;
      this.m$$PciGzJA9kPD0pvzAnBcNrK6yehb8DzSZgrd9kJkpscGEvJLRa1iS6F7HHPB7iOV7TsubGtMqie1ZpOGCNqcAubCATzM9KnVoh = var2;
      this.pos = var3;
      this.state = var4;
   }

   public MatrixStack m$$9D84N3iHgJp12ByDBUpTjnDT3U9cs2h6J7oHxcwZoAc43ZWdn870lBSdfur0hbSvLFKCsUGvCVKdPhg0f2vE11bUaW8JTcSKG() {
      return this.m$$XHFxFAw4tBMEuQi2zqtbmvSoGpibNr5bzG7GYldHYRiiO4wCF8xtHugGNFOSart093v2s5Wyxy14hj4yLVgnXLYiT9FhIefvf;
   }

   public void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(MatrixStack var1) {
      this.m$$XHFxFAw4tBMEuQi2zqtbmvSoGpibNr5bzG7GYldHYRiiO4wCF8xtHugGNFOSart093v2s5Wyxy14hj4yLVgnXLYiT9FhIefvf = var1;
   }

   public VertexConsumer m$$sZdWW0JtOWjZdrmxsc6sKjjd4jzJ6s8yCXfuP82GVP9AYVd0ulbjoQo4WB00opu5sC22W4jElO6fSMyA9DRrMh9Z2zgOjvFUH() {
      return this.m$$PciGzJA9kPD0pvzAnBcNrK6yehb8DzSZgrd9kJkpscGEvJLRa1iS6F7HHPB7iOV7TsubGtMqie1ZpOGCNqcAubCATzM9KnVoh;
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(VertexConsumer var1) {
      this.m$$PciGzJA9kPD0pvzAnBcNrK6yehb8DzSZgrd9kJkpscGEvJLRa1iS6F7HHPB7iOV7TsubGtMqie1ZpOGCNqcAubCATzM9KnVoh = var1;
   }

   public BlockPos m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ() {
      return this.pos;
   }

   public void m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(BlockPos var1) {
      this.pos = var1;
   }

   public BlockState m$$o1vYgYazOAcWhHitZ7bmT1yA7IRvGnllQAudbQRHdbrBb209IvmOrM8cIxG7NTgGN43AuvxwjFDUpToyRTTnsFugfo9RFb6hw() {
      return this.state;
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(BlockState var1) {
      this.state = var1;
   }
}
