package me.mioclient;

import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.crash.CrashException;

public record MioType1625(
   String a, @SerializedName("from") Item b, @SerializedName("to") Item c, @SerializedName("maxPrice") int d, @SerializedName("enchants") List e
) implements MioContract1193 {
   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0491 var1) {
      int var7 = 2126265132;
      MioType0491 var6 = var1;
      ItemStack var10000 = var6.m$$qaCcVAtiN8N9h3MyMRdC2tdIJpOw2M3yuLb3WTG1tMQ3pLUEhQO07xQHZ7gpEa8krxtwbVr6ZW84RxFLH6AeR0uVQOzfc35da(var7);
      Item var9 = this.b;
      ItemStack var8 = var10000;
      if (var8.isOf(var9)) {
         int var11 = 1667532364;
         MioType0491 var10 = var1;
         var10000 = var10.m$$BmQ3PFrzXXJnzPBwIht3KHVgN3QuB53qN6x2VDmW3vsl5tj74jC2WcCI2g38hsuGOBRbpr5qdnpS3w0ZJ14WYbPQ5UunB85qx(var11);
         Item var13 = this.c;
         ItemStack var12 = var10000;
         if (var12.isOf(var13)) {
            int var15 = 2126265132;
            MioType0491 var14 = var1;
            ItemStack var16 = var14.m$$qaCcVAtiN8N9h3MyMRdC2tdIJpOw2M3yuLb3WTG1tMQ3pLUEhQO07xQHZ7gpEa8krxtwbVr6ZW84RxFLH6AeR0uVQOzfc35da(var15);
            if (var16.getCount() > this.d) {
               return false;
            }

            List var17 = this.e;
            Iterator var2 = var17.iterator();

            while (true) {
               Iterator var18 = var2;
               if (!var18.hasNext()) {
                  return true;
               }

               Iterator var19 = var2;
               MioType1021 var3 = (MioType1021)var19.next();
               MioType1021 var20 = var3;
               String var30 = var20.a();
               int var22 = -1038715891;
               String var21 = var30;
               RegistryKey var4 = MioType1060.m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(var21, var22);
               int var24 = 1667532364;
               MioType0491 var23 = var1;
               ItemStack var26 = var23.m$$BmQ3PFrzXXJnzPBwIht3KHVgN3QuB53qN6x2VDmW3vsl5tj74jC2WcCI2g38hsuGOBRbpr5qdnpS3w0ZJ14WYbPQ5UunB85qx(var24);
               RegistryKey var25 = var4;
               int var5 = MioType1060.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25, var26);
               if (var5 > 0) {
                  MioType1021 var27 = var3;
                  if (var27.b() < 0) {
                     continue;
                  }
               }

               MioType1021 var28 = var3;
               if (var5 != var28.b()) {
                  return false;
               }
            }
         }
      }

      return false;
   }

   @SerializedName("name")
   public String m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g() {
      return this.a;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   @Override
   public String getName() {
      return this.a;
   }
}
