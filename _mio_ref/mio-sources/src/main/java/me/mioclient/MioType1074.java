package me.mioclient;

import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.util.crash.CrashException;

public class MioType1074 {
   private static SecretKey m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI;
   private static IvParameterSpec m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO;
   private static final String a = "AES";

   public static void reset(int var0) {
      m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI = null;
      m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO = null;
   }

   public static SecretKey m$$BIFPbMQKtDGViRd5w1Tgr2hQcGccQSQm6In3Ni6y6B4kQHEu2MezwWu8RPFyVg7Ysbv7BmHyGaxXLLw3zHsNXwNhLgjYjbXr6(int var0) {
      return m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI;
   }

   public static IvParameterSpec m$$ykdUT8P2mfEeQLYDwj2dDxr1vjOLl9OYnaeefJA0Za5Oy5YA5LCrQQ5o5japDTDBHtT5exUi9n9VhilreOPZAg7z5kXe1S1Nl(int var0) {
      return m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO;
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(byte[] var0, byte[] var1) {
      m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI = new SecretKeySpec(var0, a);
      m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO = new IvParameterSpec(var1);
   }

   public static boolean m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(int var0) {
      return m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI != null;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
