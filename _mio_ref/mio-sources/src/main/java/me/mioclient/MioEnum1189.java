package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;

public enum MioEnum1189 {
   FORWARD(1.0F, 0.0F),
   FORWARD_RIGHT(1.0F, 1.0F),
   RIGHT(0.0F, 1.0F),
   BACKWARD_RIGHT(-1.0F, 1.0F),
   BACKWARD(-1.0F, 0.0F),
   BACKWARD_LEFT(-1.0F, -1.0F),
   LEFT(0.0F, -1.0F),
   FORWARD_LEFT(1.0F, -1.0F);

   private final float m$$6QzHuXgoeahCqpjiITfQeGDyM1oCixrdxCXgomIZckc05KU01pofqheEFY5pRRoyv64NClVgzBMeRHNktoN6WnGVqemYcjgdu;
   private final float m$$b26jmEY3qOAG0mvrcN1deoOAdogJ63RBSWvJIOCJ0GdtbqWjv8qCxB7MFqwlT2pRyrgXkPksXIjCBb5oTgQZS8mwqtgJLVww5;

   MioEnum1189(float var3, float var4) {
      this.m$$6QzHuXgoeahCqpjiITfQeGDyM1oCixrdxCXgomIZckc05KU01pofqheEFY5pRRoyv64NClVgzBMeRHNktoN6WnGVqemYcjgdu = var3;
      this.m$$b26jmEY3qOAG0mvrcN1deoOAdogJ63RBSWvJIOCJ0GdtbqWjv8qCxB7MFqwlT2pRyrgXkPksXIjCBb5oTgQZS8mwqtgJLVww5 = var4;
   }

   public float m$$fWaw53oS236yc3ResnRG7k4IMcSGJihcVv70kMWU0OJX9v7rYO6wGVF4bEShYiVMG7OZCBzFEqsAM5yOW7knF8mKFkVTRVKDF() {
      return this.m$$6QzHuXgoeahCqpjiITfQeGDyM1oCixrdxCXgomIZckc05KU01pofqheEFY5pRRoyv64NClVgzBMeRHNktoN6WnGVqemYcjgdu;
   }

   public float m$$2lx1XFXnVY2bWolLulT3SHxN0Uhd4b8Jp13CivrxRYWwypcjf55Xmthn4FBNw73wHq49v4rHqMNnK9tVHCcRkMAfCdokzlE5h() {
      return this.m$$b26jmEY3qOAG0mvrcN1deoOAdogJ63RBSWvJIOCJ0GdtbqWjv8qCxB7MFqwlT2pRyrgXkPksXIjCBb5oTgQZS8mwqtgJLVww5;
   }

   public net.minecraft.util.PlayerInput m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(net.minecraft.util.PlayerInput playerInput) {
        MioEnum1189 mioEnum1189;
        MioEnum1189 mioEnum11892 = this;
        boolean bl = mioEnum11892.m$$fWaw53oS236yc3ResnRG7k4IMcSGJihcVv70kMWU0OJX9v7rYO6wGVF4bEShYiVMG7OZCBzFEqsAM5yOW7knF8mKFkVTRVKDF() > 0.0f;
        MioEnum1189 mioEnum11893 = this;
        MioEnum1189 mioEnum11894 = this;
        MioEnum1189 mioEnum11895 = this;
        net.minecraft.util.PlayerInput playerInput2 = playerInput;
        net.minecraft.util.PlayerInput playerInput3 = playerInput;
        net.minecraft.client.network.ClientPlayerEntity clientPlayerEntity = me.mioclient.MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
        return new net.minecraft.util.PlayerInput(bl, mioEnum11893.m$$fWaw53oS236yc3ResnRG7k4IMcSGJihcVv70kMWU0OJX9v7rYO6wGVF4bEShYiVMG7OZCBzFEqsAM5yOW7knF8mKFkVTRVKDF() < 0.0f, mioEnum11894.m$$2lx1XFXnVY2bWolLulT3SHxN0Uhd4b8Jp13CivrxRYWwypcjf55Xmthn4FBNw73wHq49v4rHqMNnK9tVHCcRkMAfCdokzlE5h() > 0.0f, mioEnum11895.m$$2lx1XFXnVY2bWolLulT3SHxN0Uhd4b8Jp13CivrxRYWwypcjf55Xmthn4FBNw73wHq49v4rHqMNnK9tVHCcRkMAfCdokzlE5h() < 0.0f, playerInput2.jump(), playerInput3.sneak(), ((net.minecraft.entity.Entity)clientPlayerEntity).isSprinting() && (mioEnum1189 = this).m$$fWaw53oS236yc3ResnRG7k4IMcSGJihcVv70kMWU0OJX9v7rYO6wGVF4bEShYiVMG7OZCBzFEqsAM5yOW7knF8mKFkVTRVKDF() > 0.0f);
    }

   // $VF: synthetic method
   private static MioEnum1189[] m$$MDH3Wzs3V5qNQbOOE94Pcmu0YE7wUKFr8J5XyWpgMQ7gGngA6P3nd5gZigBG90HYXEZLyVT3VlWfpsMbUVnY3B7hC2h12DbwU() {
      return new MioEnum1189[]{FORWARD, FORWARD_RIGHT, RIGHT, BACKWARD_RIGHT, BACKWARD, BACKWARD_LEFT, LEFT, FORWARD_LEFT};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
