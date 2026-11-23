package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.BufferAllocator;

public class MioType0138 implements VertexConsumer {
   private final BufferAllocator m$$ILxiZVQZtiBpryAljYbsFz9eauYmapapG9iDHb1iypJY2tT0uJ4YBn1EMiTdCDmbvXNxI76DoodC4qJOjkS0Ky29wQhWmh729;
   protected BufferBuilder m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP;
   private DrawMode m$$IQzEA2fcXDgP5LvuQrDJTb1Al1Ts0SkI98x7HjoiPnvfRkqNHZajEYvOBWTYMqyK8vxG5nmW5EsXtJ9a9A2gcjkFaRGIoA47G;
   private VertexFormat m$$gVWVi4lvzT553PvrOjDRvoi9UoevqsuF0UBVCOCKWN3dy71Pc2Vlt7qQkjBL7ppXdWDuEpAuGXw3h4Y5OH2QqJbNlwMroMM1F;
   private static int protectionSeed;

   public static MioType0138 m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn() {
      return m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(786432);
   }

   public static MioType0138 m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(int var0) {
      return m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var0);
   }

   private static MioType0138 m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(int var0) {
      return MioType0441.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var0, -1550424713);
   }

   protected MioType0138(int var1) {
      this.m$$ILxiZVQZtiBpryAljYbsFz9eauYmapapG9iDHb1iypJY2tT0uJ4YBn1EMiTdCDmbvXNxI76DoodC4qJOjkS0Ky29wQhWmh729 = new BufferAllocator(var1);
   }

   public MioType0138 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(DrawMode var1, VertexFormat var2) {
      this.m$$IQzEA2fcXDgP5LvuQrDJTb1Al1Ts0SkI98x7HjoiPnvfRkqNHZajEYvOBWTYMqyK8vxG5nmW5EsXtJ9a9A2gcjkFaRGIoA47G = var1;
      this.m$$gVWVi4lvzT553PvrOjDRvoi9UoevqsuF0UBVCOCKWN3dy71Pc2Vlt7qQkjBL7ppXdWDuEpAuGXw3h4Y5OH2QqJbNlwMroMM1F = var2;
      return this;
   }

   public VertexConsumer vertex(float var1, float var2, float var3) {
      return this.m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5().vertex(var1, var2, var3);
   }

   public VertexConsumer color(int var1, int var2, int var3, int var4) {
      return this.m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5().color(var1, var2, var3, var4);
   }

   public VertexConsumer color(int var1) {
      return this.m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5().color(var1);
   }

   public VertexConsumer texture(float var1, float var2) {
      return this.m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5().texture(var1, var2);
   }

   public VertexConsumer overlay(int var1, int var2) {
      return this.m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5().overlay(var1, var2);
   }

   public VertexConsumer light(int var1, int var2) {
      return this.m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5().light(var1, var2);
   }

   public VertexConsumer normal(float var1, float var2, float var3) {
      return this.m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5().normal(var1, var2, var3);
   }

   public VertexConsumer lineWidth(float var1) {
      return this.m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5().lineWidth(var1);
   }

   public boolean m$$YwhiJX2Iqmwa6o90Iqjrp3LXppqVR2lMFffZfg2HEYDQfRB1arbOLErlisPqgi28xpuLVlZyZIfavQT5mvAoBi2KNreNIZhWe() {
      return this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP != null;
   }

   public BufferBuilder m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(DrawMode var1, VertexFormat var2) {
      this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP = new BufferBuilder(
         this.m$$ILxiZVQZtiBpryAljYbsFz9eauYmapapG9iDHb1iypJY2tT0uJ4YBn1EMiTdCDmbvXNxI76DoodC4qJOjkS0Ky29wQhWmh729, var1, var2
      );
      return this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP;
   }

   public BufferBuilder m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5() {
      if (this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP == null) {
         if (this.m$$IQzEA2fcXDgP5LvuQrDJTb1Al1Ts0SkI98x7HjoiPnvfRkqNHZajEYvOBWTYMqyK8vxG5nmW5EsXtJ9a9A2gcjkFaRGIoA47G == null
            || this.m$$gVWVi4lvzT553PvrOjDRvoi9UoevqsuF0UBVCOCKWN3dy71Pc2Vlt7qQkjBL7ppXdWDuEpAuGXw3h4Y5OH2QqJbNlwMroMM1F == null) {
            throw new IllegalArgumentException("Tried to invoke empty not caching buffer");
         }

         this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP = new BufferBuilder(
            this.m$$ILxiZVQZtiBpryAljYbsFz9eauYmapapG9iDHb1iypJY2tT0uJ4YBn1EMiTdCDmbvXNxI76DoodC4qJOjkS0Ky29wQhWmh729,
            this.m$$IQzEA2fcXDgP5LvuQrDJTb1Al1Ts0SkI98x7HjoiPnvfRkqNHZajEYvOBWTYMqyK8vxG5nmW5EsXtJ9a9A2gcjkFaRGIoA47G,
            this.m$$gVWVi4lvzT553PvrOjDRvoi9UoevqsuF0UBVCOCKWN3dy71Pc2Vlt7qQkjBL7ppXdWDuEpAuGXw3h4Y5OH2QqJbNlwMroMM1F
         );
      }

      return this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP;
   }

   public BuiltBuffer m$$02lyiw9Z9dtWz4fR89gTIIsf7J2kZNjPdiqCntkbNGZ5X7q3M6ziwdpdAR31UNEI6RrOQDbyD03S1l2J5UeTIgb3kDj24lA9p() {
      if (this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP == null) {
         throw new IllegalArgumentException("Tried to end empty buffer");
      }

      BuiltBuffer var1 = this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP.endNullable();
      this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP = null;
      return var1;
   }

   public void m$$rAHmUlz1UYnKKx4zVYrqERjW1UtF4HTVhIaw3co8Abgx72WmHjpXysvO1mGKk1jiLz6bLeTRz4ego795pL2yc9it5cFgWAkAJ() {
      if (this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP != null) {
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP
         );
         this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP = null;
      }
   }

   public void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(RenderLayer var1) {
      if (this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP != null) {
         BuiltBuffer var2 = this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP.endNullable();
         this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP = null;
         if (var2 != null) {
            var1.draw(var2);
         }
      }
   }

   public boolean isEmpty() {
      return this.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP == null;
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0138 var0) {
      if (var0.m$$YwhiJX2Iqmwa6o90Iqjrp3LXppqVR2lMFffZfg2HEYDQfRB1arbOLErlisPqgi28xpuLVlZyZIfavQT5mvAoBi2KNreNIZhWe()) {
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP
         );
         var0.m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP = null;
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BufferBuilder var0) {
      if (var0 != null) {
         BuiltBuffer var1 = var0.endNullable();
         if (var1 != null) {
            MioType1201.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
         }
      }
   }
}
