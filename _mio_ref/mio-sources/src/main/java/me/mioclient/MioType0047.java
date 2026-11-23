package me.mioclient;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.OptionalDouble;
import java.util.function.ToDoubleFunction;
import java.util.stream.DoubleStream;
import java.util.stream.Stream;
import net.minecraft.util.crash.CrashException;

public final class MioType0047 {
   private final int m$$2oNoXj9g4EIyCGUwmEvYLNKveYlYKc7BW7lLBVpUVPYZ1cNawzhTrmAeau5Z9DlNNwpuRUzx0OndS1BoAJDlxqBXr94GA6LDZ;
   private final Deque m$$QUOm7DeVxlOwSxWw07piLklmytsqPfSuDlIIzDVTv1VN3K3GA5PxMAx62Ff6YdIvlck26IjFCYqKbILgkT2F7JTHqW6PJJk9E;

   public MioType0047(int var1) {
      this.m$$2oNoXj9g4EIyCGUwmEvYLNKveYlYKc7BW7lLBVpUVPYZ1cNawzhTrmAeau5Z9DlNNwpuRUzx0OndS1BoAJDlxqBXr94GA6LDZ = var1;
      this.m$$QUOm7DeVxlOwSxWw07piLklmytsqPfSuDlIIzDVTv1VN3K3GA5PxMAx62Ff6YdIvlck26IjFCYqKbILgkT2F7JTHqW6PJJk9E = new ArrayDeque(var1);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0757 var1) {
      Deque var2 = this.m$$QUOm7DeVxlOwSxWw07piLklmytsqPfSuDlIIzDVTv1VN3K3GA5PxMAx62Ff6YdIvlck26IjFCYqKbILgkT2F7JTHqW6PJJk9E;
      if (var2.size() >= this.m$$2oNoXj9g4EIyCGUwmEvYLNKveYlYKc7BW7lLBVpUVPYZ1cNawzhTrmAeau5Z9DlNNwpuRUzx0OndS1BoAJDlxqBXr94GA6LDZ) {
         Deque var3 = this.m$$QUOm7DeVxlOwSxWw07piLklmytsqPfSuDlIIzDVTv1VN3K3GA5PxMAx62Ff6YdIvlck26IjFCYqKbILgkT2F7JTHqW6PJJk9E;
         var3.pollFirst();
      }

      MioType0757 var5 = var1;
      Deque var4 = this.m$$QUOm7DeVxlOwSxWw07piLklmytsqPfSuDlIIzDVTv1VN3K3GA5PxMAx62Ff6YdIvlck26IjFCYqKbILgkT2F7JTHqW6PJJk9E;
      var4.addLast(var5);
   }

   public boolean isEmpty(int var1) {
      Deque var2 = this.m$$QUOm7DeVxlOwSxWw07piLklmytsqPfSuDlIIzDVTv1VN3K3GA5PxMAx62Ff6YdIvlck26IjFCYqKbILgkT2F7JTHqW6PJJk9E;
      return var2.isEmpty();
   }

   public MioType0757 m$$AtKtZEzyDG4RY3ifCY936bNtvyqEmSm4i7wfqxH23wo7DXmxHzJgyVfMkH4i5LxD1ZH9lNdILG0iJcMpPX2oXB8Xu4Jk4R7iA(int var1) {
      Deque var2 = this.m$$QUOm7DeVxlOwSxWw07piLklmytsqPfSuDlIIzDVTv1VN3K3GA5PxMAx62Ff6YdIvlck26IjFCYqKbILgkT2F7JTHqW6PJJk9E;
      return (MioType0757)var2.peekLast();
   }

   public double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ToDoubleFunction var1) {
      Deque var9 = this.m$$QUOm7DeVxlOwSxWw07piLklmytsqPfSuDlIIzDVTv1VN3K3GA5PxMAx62Ff6YdIvlck26IjFCYqKbILgkT2F7JTHqW6PJJk9E;
      if (var9.isEmpty()) {
         return 0.0;
      }

      double var2 = 0.0;
      double var4 = 0.0;
      int var6 = 1;
      Deque var10 = this.m$$QUOm7DeVxlOwSxWw07piLklmytsqPfSuDlIIzDVTv1VN3K3GA5PxMAx62Ff6YdIvlck26IjFCYqKbILgkT2F7JTHqW6PJJk9E;
      Iterator var7 = var10.iterator();

      while (true) {
         Iterator var11 = var7;
         if (!var11.hasNext()) {
            return var2 / var4;
         }

         Iterator var12 = var7;
         MioType0757 var8 = (MioType0757)var12.next();
         MioType0757 var14 = var8;
         ToDoubleFunction var13 = var1;
         var2 += var13.applyAsDouble(var14) * var6;
         var4 += var6++;
      }
   }

   public double m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(ToDoubleFunction var1) {
      Deque var2 = this.m$$QUOm7DeVxlOwSxWw07piLklmytsqPfSuDlIIzDVTv1VN3K3GA5PxMAx62Ff6YdIvlck26IjFCYqKbILgkT2F7JTHqW6PJJk9E;
      Stream var10000 = var2.stream();
      ToDoubleFunction var4 = var1;
      Stream var3 = var10000;
      DoubleStream var5 = var3.mapToDouble(var4);
      OptionalDouble var9 = var5.average();
      double var7 = 0.0;
      OptionalDouble var6 = var9;
      return var6.orElse(var7);
   }

   public void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(int var1) {
      Deque var2 = this.m$$QUOm7DeVxlOwSxWw07piLklmytsqPfSuDlIIzDVTv1VN3K3GA5PxMAx62Ff6YdIvlck26IjFCYqKbILgkT2F7JTHqW6PJJk9E;
      var2.clear();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
