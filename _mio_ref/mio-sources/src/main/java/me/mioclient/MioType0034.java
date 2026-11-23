package me.mioclient;

import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.thread.ThreadExecutor;

public class MioType0034 implements MioContract1416 {
   private static SwingModule swing;
   private static AutoCrystalModule m$$N7KnZY2fWg238w03wd7WNbXaa4s9OO9qPTnU6cfPi23QMLdWjrLArWvxlQRvVTihfRpdh8UZPWnioWN70af4zkQ29YsG8vw2I;
   private final MioType0557 m$$bVp2riCymoI0kWvBtHFWvW4sd6fplsbVkm8XBiJFGKOQcRBsJUtbWiJQE2KbyMtQcbKXmUByYlRPgytRoZJGpuefBrxJPhufC = new MioType0557();
   private long m$$UVy2gA9c7lrQlYNIJL9PbfNIWLCK1M4vsBHL7fMvRrz4KQ3pABcCrNodCFPfUbZk9lvxH4TYta3KgDO23IrwyazmQS16CkgzX;
   private int m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe;
   private static int protectionSeed = -903502988;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0034() {
      MioType0034 var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -300)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
   }

   public void m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N(int var1, int var2) {
      this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe = var1;
   }

   public boolean m$$0WNZtZ3aEj9w3922hkLzjpTNVo3EHGHprgsNsiyMLciMZpkuZn8h0s4hDl2QaUtTF4AkOcdpF2ZSXEXPIX9FIKO86gqxmogId(int var1, int var2) {
      int var3 = ((733090748 + (protectionSeed - var2) >>> 6 | 733090748 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
      int var7 = Integer.reverseBytes(var3) ^ protectionSeed;
      boolean var6 = false;
      int var5 = var1;
      MioType0034 var4 = this;
      return var4.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var6, var7);
   }

   public boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(int n, boolean bl, int n2) {
        block6: {
            int n3;
            MioType0034 mioType0034 = this;
            int n4 = (0x33667E20 ^ protectionSeed & n2) - (protectionSeed ^ n2) ^ (protectionSeed | n2);
            if (!mioType0034.m$$FOK2RzWlOohlmEKKmtHFl1py0BERy1onKlHfAMOcvKbg6kIHreLyIiktMGtCJbbr1mRskq07WaOhH3CaGjKEiGrPfQWYHH7U1(n4) && bl) {
                return false;
            }
            if (this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe != me.mioclient.MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD && me.mioclient.MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(n3 = (((0xCB82591E ^ n2 + 14) + 15 >>> 15 | (0xCB82591E ^ n2 + 14) + 15 << 17) ^ protectionSeed) - 14)) {
                return false;
            }
            int n5 = ((1106341545 - (protectionSeed ^ n2) ^ n2 + 31) >>> 13 | (1106341545 - (protectionSeed ^ n2) ^ n2 + 31) << 19) ^ 0xCA25A385;
            int n6 = me.mioclient.MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(n5);
            int n7 = n;
            net.minecraft.client.world.ClientWorld clientWorld = MioType0034.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            net.minecraft.entity.Entity entity = clientWorld.getEntityById(n7);
            boolean bl2 = false;
            if (entity instanceof net.minecraft.entity.decoration.EndCrystalEntity) {
                int n8 = ((((0x30CC274C ^ protectionSeed + n2) >>> 7 | (0x30CC274C ^ protectionSeed + n2) << 25) ^ n2) >>> 3 | (((0x30CC274C ^ protectionSeed + n2) >>> 7 | (0x30CC274C ^ protectionSeed + n2) << 25) ^ n2) << 29) ^ protectionSeed;
                MioType0034 mioType00342 = this;
                bl2 = mioType00342.m$$0UDDQHj3o2X9kuX6IOpmZrNhaJZ4rkAfUWOiNHx70D8kynUJROMt5RnCJ10wT3ao9jxmlsLdWz1G2B6ezHeY7F9fieM26rZjJ(n8);
            }
            this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe = n;
            int n9 = ((((0xFDDA8AAE ^ protectionSeed + n2) >>> 7 | (0xFDDA8AAE ^ protectionSeed + n2) << 25) ^ n2) >>> 3 | (((0xFDDA8AAE ^ protectionSeed + n2) >>> 7 | (0xFDDA8AAE ^ protectionSeed + n2) << 25) ^ n2) << 29) ^ protectionSeed;
            boolean bl3 = bl;
            net.minecraft.entity.Entity entity2 = entity;
            MioType0034 mioType00343 = this;
            net.minecraft.util.Hand hand = mioType00343.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(entity2, bl3, n9);
            int n10 = -1665632328 - (0x35DA5C8B | n2) ^ n2 >>> 1;
            int n11 = this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe;
            me.mioclient.MioType1000.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(n11, n10);
            try {
                Class<MioType0034> clazz = MioType0034.class;
                java.security.ProtectionDomain protectionDomain = clazz.getProtectionDomain();
                java.security.CodeSource codeSource = protectionDomain.getCodeSource();
                codeSource.getLocation();
                int n12 = ((((0x7AE85BA1 ^ protectionSeed + n2) >>> 7 | (0x7AE85BA1 ^ protectionSeed + n2) << 25) ^ n2) >>> 3 | (((0x7AE85BA1 ^ protectionSeed + n2) >>> 7 | (0x7AE85BA1 ^ protectionSeed + n2) << 25) ^ n2) << 29) ^ protectionSeed;
                me.mioclient.MioType1296.m$$zAbsKoQyM7kyIOaU74wPVd9ReFRT5h6puBGIWI4VxSHpGdkUR6xUu5hZkbCtWb6KH1M8NIfWOfJReJjryJHbT9FXrDIUNDYly(n12);
            }
            catch (Throwable throwable) {
                me.mioclient.MioType0042 mioType0042;
                if (!bl) {
                    net.minecraft.util.Hand hand2 = hand;
                    me.mioclient.MioType0038 mioType0038 = me.mioclient.MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
                    mioType0038.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(hand2);
                }
                me.mioclient.MioEnum0366 mioEnum0366 = me.mioclient.MioEnum0366.HIT;
                net.minecraft.util.Hand hand3 = net.minecraft.util.Hand.MAIN_HAND;
                me.mioclient.MioType0038 mioType0038 = me.mioclient.MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
                mioType0038.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(hand3, mioEnum0366);
                int n13 = (1028986616 + (~n2 & protectionSeed) ^ n2 >>> 3) - 680955344;
                net.minecraft.util.Hand hand4 = hand;
                MioType0034 mioType00344 = this;
                mioType00344.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(hand4, n13);
                int n14 = ((1011356386 + n2 >>> 5 | 1011356386 + n2 << 27) ^ n2 >>> 8) - protectionSeed;
                int n15 = n;
                MioType0034 mioType00345 = this;
                mioType00345.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc(n15, n14);
                if (!bl2 || (mioType0042 = ((me.mioclient.AutoCrystalModule)me.mioclient.portable.NativeBridge.module(me.mioclient.AutoCrystalModule.class)).m$$brYhUTUBs71OOmJ4DtWajpy9jfCIhfwYi8LpY8a14HgUxoHgHemoDyleZ5yz2hyCUpnI6nT4BPssv5sAprgXVorbNgWaJaihO).getValue() != me.mioclient.MioEnum0316.SILENT) break block6;
                int n16 = ((((0x7C0BCE24 ^ protectionSeed + n2) >>> 7 | (0x7C0BCE24 ^ protectionSeed + n2) << 25) ^ n2) >>> 3 | (((0x7C0BCE24 ^ protectionSeed + n2) >>> 7 | (0x7C0BCE24 ^ protectionSeed + n2) << 25) ^ n2) << 29) ^ protectionSeed;
                me.mioclient.AutoCrystalModule autoCrystalModule = (me.mioclient.AutoCrystalModule)me.mioclient.portable.NativeBridge.module(me.mioclient.AutoCrystalModule.class);
                autoCrystalModule.m$$in2rohtXnnA640iGy96aqsbLHtgw0n0dU6Hs8Vr8X3kJh4Zd3WMQRILoUIaF6trVXHfBM1B6liHgDXDu4PrUqN2bWcPoq6Es1(n16);
                int n17 = 830445831;
                int n18 = 830445831;
                int n19 = ((Integer.reverseBytes(n17) ^ n2 - 37) + 43 << 16 | (Integer.reverseBytes(n18) ^ n2 - 37) + 43 >>> 16) ^ 0xCA25A39D;
                int n20 = Integer.reverse(n19) - 37;
                int n21 = n6;
                me.mioclient.MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(n21, n20);
            }
        }
        return true;
    }

   public boolean m$$FOK2RzWlOohlmEKKmtHFl1py0BERy1onKlHfAMOcvKbg6kIHreLyIiktMGtCJbbr1mRskq07WaOhH3CaGjKEiGrPfQWYHH7U1(int var1) {
      MioType0042 var2 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$JxkfcPxbVj9kibw2ZAgxjE2DgQ3LUTrs8mxJYDzDEtAwsD8VTlhiE6AoxwjikI1qj4iovWEN4hCGhDFhPdfYiop9KDxqZSUsa;
      return var2.getValue() != MioEnum1049.NONE;
   }

   public int m$$P0mEnY2nrFt41E8xLd1JNErAKnNWi1Epy12F5YNrlriVyw8ij0DMQ4XSz2Fmr0EiUJ1TOtou2XVdjIu2szyXLgxIuIvmU9WVM(int var1) {
      MioType0042 var2 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$aRmaiYT1CKruVrnAmVpJ96F5F2LJwbwQ5V4WYs6H9Fz30my2pQaasTeiV6KAiRn4wstZLQ4inAxT2pg7MfYQ65XNCrIIriHty;
      Integer var3 = (Integer)var2.getValue();
      return var3;
   }

   public int m$$BWsHe4wFimEln1l4GeV1pxSKgouylhDNhir1iQhPqH2fNYCq5vKbKVskV5qc1IK6SwQTrMh1H896bMBBW23QppSucnG9IoS9J(int var1) {
      MioType0042 var2 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$PiAocxKb9cR6XlZMum2BApxrYLZtmHHuHXI9JBa7FuBYvnq2ej8fkrVEc3YBIk7tCR3ncYsomXXeedhGw7Laymn7eRTJHC18L;
      Integer var3 = (Integer)var2.getValue();
      return var3;
   }

   private Hand m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Entity var1, boolean var2, int var3) {
      if (var1 instanceof EndCrystalEntity && !var2) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var5 = ((LivingEntity)var4).getOffHandStack();
         return var5.getItem() == Items.END_CRYSTAL ? Hand.OFF_HAND : Hand.MAIN_HAND;
      } else {
         return Hand.MAIN_HAND;
      }
   }

   private void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Hand var1, int var2) {
      MioContract1002 var3 = (MioContract1002)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var3.mio$resetLastAttackedServer();
      long var10001 = 200L + this.m$$UVy2gA9c7lrQlYNIJL9PbfNIWLCK1M4vsBHL7fMvRrz4KQ3pABcCrNodCFPfUbZk9lvxH4TYta3KgDO23IrwyazmQS16CkgzX;
      int var7 = -1832488060 - (903502987 | var2) ^ var2 >>> 1;
      long var5 = var10001;
      MioType0557 var4 = this.m$$bVp2riCymoI0kWvBtHFWvW4sd6fplsbVkm8XBiJFGKOQcRBsJUtbWiJQE2KbyMtQcbKXmUByYlRPgytRoZJGpuefBrxJPhufC;
      if (var4.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var5, var7) && var1 == Hand.MAIN_HAND) {
         MioType0042 var8 = ((SwingModule)NativeBridge.module(SwingModule.class)).m$$AzULV9isOtuVJyZvJWI6a7WY4Ij3GYKjVO5jYH7yp9hmbLD5ibqlXqNq2TtW2kRWbWEe2qdoFz9QaneyKM74GDRVIeDPRJFhY;
         if (var8.getValue() != SwingModule.MioEnum1789.OFFHAND) {
            MioType0042 var9 = ((SwingModule)NativeBridge.module(SwingModule.class)).m$$BLIVPwNqHUUXCmIayByRNRQY0sWGrYM8uapKnP8d05DHfC9WrXYixM7bu7BjJcaIstTDVj34Nh4t2pJHyrMfuqDuk5vgczWY1;
            if (var9.getValue() != SwingModule.MioEnum1790.VANILLA) {
               ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ((PlayerEntity)var10).resetTicksSinceLastAttack();
               double var13 = Math.random();
               long var11 = 4643985272004935680L;
               this.m$$UVy2gA9c7lrQlYNIJL9PbfNIWLCK1M4vsBHL7fMvRrz4KQ3pABcCrNodCFPfUbZk9lvxH4TYta3KgDO23IrwyazmQS16CkgzX = (long)(var13 * 300.0);
            }
         }
      }
   }

   private boolean m$$0UDDQHj3o2X9kuX6IOpmZrNhaJZ4rkAfUWOiNHx70D8kynUJROMt5RnCJ10wT3ao9jxmlsLdWz1G2B6ezHeY7F9fieM26rZjJ(int var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var10000 = ((LivingEntity)var4).getMainHandStack();
      ComponentType var6 = DataComponentTypes.TOOL;
      ItemStack var5 = var10000;
      boolean var2 = ((ComponentHolder)var5).contains(var6);
      MioType0042 var7 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$brYhUTUBs71OOmJ4DtWajpy9jfCIhfwYi8LpY8a14HgUxoHgHemoDyleZ5yz2hyCUpnI6nT4BPssv5sAprgXVorbNgWaJaihO;
      if (var7.getValue() != MioEnum0316.NONE) {
         RegistryEntry var9 = StatusEffects.WEAKNESS;
         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var8).hasStatusEffect(var9) && !var2) {
            Predicate<ItemStack> var17 = var0 -> {
               ComponentType var2x = DataComponentTypes.WEAPON;
               ItemStack var1x = var0;
               return ((ComponentHolder)var1x).contains(var2x);
            };
            int var11 = -1546768076 - (903502987 | var1) ^ var1 >>> 1;
            Predicate<ItemStack> lambdaLocal10 = var17;
            int var3 = MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(lambdaLocal10, var11);
            if (var3 != -1) {
               MioType0042 var12 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$brYhUTUBs71OOmJ4DtWajpy9jfCIhfwYi8LpY8a14HgUxoHgHemoDyleZ5yz2hyCUpnI6nT4BPssv5sAprgXVorbNgWaJaihO;
               if (var12.getValue() == MioEnum0316.SILENT) {
                  AutoCrystalModule var18 = (AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class);
                  int var14 = (((1174322776 ^ var1 + 14) + 17 >>> 17 | (1174322776 ^ var1 + 14) + 17 << 15) ^ protectionSeed) - 14;
                  AutoCrystalModule var13 = var18;
                  var13.m$$in2rohtXnnA640iGy96aqsbLHtgw0n0dU6Hs8Vr8X3kJh4Zd3WMQRILoUIaF6trVXHfBM1B6liHgDXDu4PrUqN2bWcPoq6Es1(var14);
               }

               int var16 = (-604203911 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
               int var15 = var3;
               MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var15, var16);
               return true;
            }
         }
      }

      return false;
   }

   private void m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc(int var1, int var2) {
      int var3 = (((121708622 ^ var2 + 14) + 14 >>> 14 | (121708622 ^ var2 + 14) + 14 << 18) ^ protectionSeed) - 14;
      if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var3)) {
         int var4 = (-57900190 ^ var2 >>> 4) - -680955348 ^ protectionSeed & var2;
         if (!MioType0626.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var4)) {
            MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Runnable var6 = () -> {
               int var3x = var1;
               ClientWorld var2x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               Entity var1x = var2x.getEntityById(var3x);
               if (var1x != null) {
                  Entity var5x = var1x;
                  ClientPlayerEntity var4x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ((PlayerEntity)var4x).attack(var5x);
               }
            };
            MinecraftClient var5 = var10000;
            ((ThreadExecutor)var5).execute(var6);
         }
      }
   }

   public boolean m$$4ExAaDP4maRBBDhS3kzbl2nl4Fl8GhwHHSajemCDXyyP2YM4VLWLJbXS34LywQbJbqRZ7oX8nh7D96DnonJUvQF0ei8mfCtkG(int var1) {
      MioType0042 var2 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$XYHgOkaoyrv1ZkP2us0vs13NOFJK2NyP5I1pKJLbX3zy4iOVDKL6SeKka20c3hlBpAOIqGePU8cQ0ZrLRh5jkPRpj0AD1xfRz;
      Boolean var3 = (Boolean)var2.getValue();
      return var3;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -1466052046769877336L,
         1789697208901903987L,
         3650308382194548395L,
         636950370127719267L,
         -305641134735802515L,
         -3737839081033036505L,
         6690371142945775826L,
         -7506045567683576147L,
         3264517853476548630L,
         7871229860106328528L,
         3871803673138357962L,
         7355503091919020876L,
         3851723893170786475L,
         -9043673861972698644L,
         -1525953944879115359L,
         3576902039927803150L,
         7541305014655868437L,
         7354317687995895450L,
         -5661986320095072657L,
         9072371891686066612L,
         6501524330636104346L,
         2635791966474364201L,
         -6170497248629751620L,
         -7670302774859451300L,
         4336684811401963335L,
         -18220176778863474L,
         4158107610691288532L,
         -1624564784721207349L,
         -86766247973203340L,
         -337747260524100315L,
         4745911563279755979L,
         6808375288203263042L,
         4149691928464612070L,
         -4156392588304191812L,
         1969971514678198679L,
         -5654889758946466651L,
         5324516961967976782L,
         -5015707980531767216L,
         -1275667161347042713L,
         6775413584417259042L,
         5118260260713023628L,
         6934358813455609543L,
         -8994411272488002859L,
         8913932527310466111L,
         5583195223324078825L,
         -8989018672729256818L,
         -3204797127075890661L,
         -439400584791707457L,
         4503929768382180163L,
         4130598792346936591L,
         7250715004161731125L,
         -6695517476010986438L,
         1605350963307980356L,
         8583932027111926565L,
         -4998621956439964063L,
         591243891127927873L,
         -359893168347574998L,
         1783285070665550065L,
         8660342005709549839L,
         2095046215618050540L,
         390171567080933155L
      };
      c = var0;
      Integer[] var1 = new Integer[61];
      d = var1;
      long[] var2 = new long[]{2392987596901432590L, 1711678833971289721L, 8706757287587364110L};
      e = var2;
      Long[] var3 = new Long[3];
      f = var3;
      Object[] var4 = new Object[]{
         "\u001bv\b\u0019If\u001bv\u001fEEi\u0001=\u001f[E|\u0006LM\u0000\u001d6",
         "&;Y\u0011p}&;NM|r<pNS|g;\u0001\u0014\f.%",
         boolean.class,
         "\n\t*\u000e\u001a\"\u0001\u0006;A} \u0014\r;\nF",
         int.class,
         "t.\b\b!_z'O\u0000&D7&\u0002AxgW\u0011R?{Q\\!\u001f\u0012{\t+yN\u000e\u0004Js;r+\u001e_*\u000en\"\u0000@k,U+;Y`\u0006j\u0006!}C;M\u0010\u0012^!#\u0016\u0016|X]'\u00144)em\u001f`Q\t[V(B\u0015\u000e\u0002C\u0018~ \u0010`P\u0013\u001f#\u0001{Vs\u0010\u00029Ht$A,,",
         "\t\u001ace\u0005\b\u0002\u0015r*d\u0006\t\u001evp",
         "8}\u0017\u0015!03r\u0006ZB=&t",
         double.class,
         "/\u000f\bST*!\u0006O[S1l\u0007\u0002\u001aw\u001d\u000f-tzi\b##Bi\t24>Sdg6v;Ci\u0005\u0014\u0016\rlIv0 \u001aQ\u000fe3!\u0019Qg\u000f\u0006*X`xK\u0004$\u0012a\u007fN#\u0003\u001d\u0010\b\u007f\u0007\u001b#RL\u000e}6 \u007fW\\\f\t?sz\u007f\n\u00063gPh/\b\u000eQk\u000b\u0006\u0006X\u0014Ns",
         long.class,
         "DJ\u001ee^6OE\u000f*45[I\u0004a",
         ">4x!\u000eF>4o}\u0002I$\u007foc\u0002\\#\u000e;;U",
         void.class,
         "\u001ci=p\n2\u0012`zx\r)_a799<+opz \u001cC=XZ,<58\"q%\n2mG%/m\"4#X4\u0014\u0000oQz:4FG|~%\u00145<j(T;\u0006jc|T1=\\UR\u001ae4D{^,\u0010Hj@KT-\bb%,\u00120\u0004\\\\l\u0015;\u001bV*{\r\u000e\u0016\u007fXI\r",
         "VXy:\u001fFVXnf\u0013IL\u0013nx\u0013\\Kb<#K\u001d",
         "\"q_P=f,x\u0018X:}ayU\u0019ms\u0001!Gm\u001cx\u0004f\u0000V\u001c:-D@p\f|\u000eu?xaB9n9I\u0015n}D&Eb1zn3N\u0016~\u000bw+G\u001bG!c+h\u0000b=_\u0010\n7Y:`\u0016r\u001bz.\\;\u00041]}\\;X\u0005S\u001c&\u0003Hc?\u0006PEd\u0017P\u001cC(L\u0013",
         "X#v2\\YV*1:[B\u001b+|{puB\u0003=3~\u0000z+\u001dlYqZ\"\t9{\u000e\u0003\u0001<4LgGq/+\u0000XW50\t|s{ >\u0018wywq-5wym\u0002?5TeF'\f\u0018tap11gx\u007fd$3\u001e\u007f\u0001\u0007!0\t\u0003oA\u0016\u00123RP\u0001\u0013o\u0012ySa\u007f\u001d\u0012t",
         "9X\u0012\u0013X\t9X\u0005OT\u0006#\u0013\u0005QT\u0013$bP\u0005\rP",
         "\u00122bRf\u0010\u001c;%Za\u000bQ:h\u001bD\u001e\bc\u0002Nz\u0007'o\u001d\bfH2/*\nJ\f\u001a':N8:*!\u001aSWK*\u0001\u0015Q}\u0007&\u001b{wK.)'=FG\u001d\u0014\u0014?\tG5/\u0010\u001dU75\u0016<\u0016p8;\u0005e\u0014^N\u001b6g\u001f[b\u0006\u0006&\u0015tI\u000f\r\u0019*IeM\t9\rTF",
         "=\b\u001cX(e3\u0001[P/~~\u0000\u0016\u0011(@c\u0006W|\u000bZ\u0016 aB\u0010Sc\u0003z[%o\u0005\u0003T^3H`\u0001K{pr;<qO\u00078c\u000evZ3=\u0007;SO#o4\u0015gQ\u001186]xv\u000fL*[p\\4\\5?t\u007f;8\u0015 c`p:\u001d\baFrK\u0001\u001b@]\u0015=8]@@\u0019",
         "\u0003\u000f E=h\u001d\u0007:\nuh\u0007\r\"M|sG>$Awt\n\u000f\"A",
         "\u0015\u0010\u0018b\u0007\u0015\u0015\u0010\u000f>\u000b\u001a\u000f[\u000f \u000b\u000f\b*]~SK",
         ";N}k]=;Nj7Q2!\u0005j)Q'&t?v\b",
         "N\u001e[#\u001d%A\u001cX0Z\"]Q}0\\\"A\u001cY+\\8`\u0010@#Z8",
         "d\u0015\u001c\u001c\u000bxk\u0017\u001f\u000fL\u007fwZ)\u0012An]\u001b\u001f\u000fFn",
         "\u001fr\n7ul\u0011{M?rw\\z\u0000~v{\nVf\u0010JI3&\u0010>iwFP`?V7+VB\u0014iz\u001fbA\tW@DnB;~u3nc\tkg\"|Ln(QJTckW[\u0015P\u00158rw\u0005Yg\u0000hp9QT?~2\u001fyIk]l\"!chD1\u0011qb\u0012TsK\"@;M",
         "K.\u0019*\"RE'^\"%I\b&\u0013c{qHs\\t?mK\rf\u0015\noQ\u001eP-|Ho&|!\u000fj\u001e\ba.\nU@\u0005T?\u0006\t\u00161o\nyTS\u0013e\r'tu\u0006[\u000f\u001a\tJ$X$zX\u0014\u0002Y.\fjl3CuxH\u0010\u001bz\b&EU}U\u0013\u0013u\u0016\u0005E\u000e\u001aG|zQ\u001f\u0019",
         "$D,+x9$D;wt6>\u000f;it#9~i7#h",
         "_B^yh{QK\u0019qo`\u001cJT0[Lzt%gs!~k\u0002\"[xcu\u001e#TPhf\u0006'w|h^1g1Sx\u00134mFwTP7meDGkHNPNhiHR2B\nn '2VHQI\u007fBLus!w3N@i(}bdK}7pec\u007fW\u0011ekd|a\u001cyX",
         "4\u0011m;R\u001c:\u0018*3U\u0007w\u0019gr\u000b=\u001e;$>K#\u0013;\u0010\u0003|8\u0017\u0001\u0014?|#\u0017=:gw\u0012\u0016\u00073!z'\u0018$$\u001d}5<\u001e;\"Q\u0000\u0016\u0018\u0004\u0013W+6E98\u000f\t=\u0016\u00141W1\fF\u0014=s%;.\b\u000fA\u0000\u000f\u0010\n\u001fW\u0016\u00173\u001a\u001fP6j3qfpFi5(\u0010\t",
         "lO\u000bq(ebFLy/~/G\u00018\f?{lmKqXVeRz\u0005Fo\u001f\u001cu\u000eMN\u001egE9_B\u001dKx\u000e9y\u001fU{%m8GaT\fNiIgm\u00118IDVm;ld\u007f\u0011tv@C]rz)P2Kj.\u0015I4ID_\u0004gL_a_\u000f3kDmp7CPbsw\u0004",
         "=i\n\u0003\u0016w6f\u001bL{w6{\u000f",
         "4\u0017&\u0014(\u0005;\u0002~ T'",
         "PIp\bh$^@7\u0000o?\u0013AzAExp[\tRl1eF.\\7\u001a\u0004\u001c\f5h(|\u0019\u0017R@<S\u001b2SU\fDb2,k<\rEi5h%n}3T7x\bcoW4\u000e\rU?$M\fSm;#O\u0019mEi\fT\u0007P_\u0019$U|\nX\u000f\u0002J\u0012\u000eX\u001b#v%_T\u0007\n0",
         "\"\"1Jg\u0010)- \u0005\u000b\u0013'/\"J'",
         "\\01D\u001b<\\0&\u0018\u00173F{&\u0006\u0017&A\nv[F",
         "\tMSw\u0001\n\u0002BB8}\u0013\rBDtC\u0003",
         "\u0015\u0006f\u001aY\u0003\u0006\u000bi\u0012$\u0002\u0017\u000bN\u0005H\u0000!\u0010x\u0018O\u0000z\u0017d\u001a\u001d\u0012\u0015\n`\u001c\u0014m",
         "?b+xEDibfh\"Dc{\u0005jFXh\u0007`;\u0019H994y\u0018W\u0005",
         "^\u001bzAj`C\u0017'C\u00118\u001fY h*>^4\u0003r_\u0018h\n\u0018{*;s\u0013-GL;]\u0016;`)9B3xZr\u0004x\u0007\u000f\u0010*6\u007f\u0012;\u0015N\u0003Z\u0007+G}-n\u0019\u0019\u0010\u007feq>\u0007dccy\u0014<t|\u0007}73\u0010\\\u0018j(x\u0012T0h\u000ezcH#I\u0015\u001d\u0015qeI\b\u0011**e\b\u0018}\u0014~'\t\u0007A\u0011)f^I\u007fEkgAu",
         "\u0002\u00007s7t\tW+iXkO\u0011)J2u Z\u0002r\u001d1\u0000L\u001aD1S\\\u0001$[\u0006bRg6M\u0002R^]e{%D,|\u0004BdP\u0013f\u001b{\u0017b\u0000`\u0001=(S\u001e\u0000;Q;d(A\u0004ifM#\u0004\u001e3\u001eO\rb\u001cm\u001aT\u000e\u007f9y)L#W\u00072\u0016^\u0019q\u001a^\u001eB2Y*\u0003c6XPg=7tYO[27e\u0012X5dg1\n=",
         "!mD2\u000e\r||\u001e!bSo(|9)T\u0006Yo\u0006\u0002k YL'\u0019q}X\u0015\u001d\u0001S\"^U:%DzZ|\u0015Rx\u0003zx=\u0001\\\u0002T~;]_\u000e@I\u0012-\u000b\u000e>\u001e5\u0004\u007f'uC\"\u0007x\fC\u001di\th'cT`^f*\u007faa3w\u000f[w\u001e=F\u001c9|\u001dXq\u001ee\u0015Y\u0000T~aH+\u0013\n:u%bZ\r.8\u001b6\u0018\f1\u0004\u00146\tG&jBf]_C",
         "\u001a'D6uK\u001fv\u00069\u001e\u001fUaJ6d\u000bE\u0003V7@J\u0019}D1P'\u001f#k\u0017.\u00029\u0013X\u001e%\u0000\u0013*\t\u0011RE+\u0006y\u0019o\u0001$\u0016H$c\u0007\u001a\u0000\u0006<|*\u00066r\"XJ\u0000$Gd#\u001d\u0012\u0016T\u001f#;I&W .D #dlp\u0018\u001b\u0014T1$0)0oal0\u0013<\u000b]%BB \ncq\u0000C?6f&A\u0014q\b2d@\u000bM\u00072u\u000b\u001c#Qb!\u0013y",
         "l\u00183;d%=\t(?\u0015\u0015B\u0012\u0007\ft,i\tk\u0007(~x*\t\u0019*\u001e_\r2&p\u007f;*1/d\u007f_*l=\\\u001cw4\u0006`j\u001eO'?6h#DT<a[*H\r\u0019'Y=_\u0005\u000b\u0001M<Y:g\u0017Q\"FU4'g):)1\u0000E\u0001hS\u0007\u0006U,L-&dU7f&\u0016]*w>\toguxc\bVf-|kVh2o}tj",
         "xF\u000fdG[4\r\u0017#<Y,\u001b\u0018>Y#{A\u001e)QR.\u000f\u0014&<",
         "eN\u000bQ_=8_QB3c+\u000b\u0003zH=Zz\u000btztLX\u0017X\u0003CfX6jIMxy\u0016^Wa6j(cIC`\u0019[\u0005rcZ@\b}\b]_z\u0017^\fWcZ\nH|~:\u0017.\u0000LO{\\\u0010zxI;|\u0012E}~iM\u000fX}DCd&fQH6[2\nPtV}Z:\b><JV\u0004\\|=Uj\u0003Hg<FW\u0005\f\u007fd'Q\u0002\bk;\u0019\u0005@\tt\u0007\u001e\u0011[\bg:\u0018UCP\u0006",
         "\u0010I\r)~\\K]\u0015;\u0002@V\nK=}@\u000bt4\u000bm]8W*o^~=EA`C\u001a@h>\u0000n\u007fCh\u0016\u000f@J(_:opz<[>.Oy\u0002j\u001d1Ok\u0019DA*;Z\u0006LO)|z\u0007iH?^g>W \u0014}h\u000b\u001c\u000f\rxU\u001ct\u001a0:u+F/ C\u00187iMQ>_\u0014XN){[\u0017Bp`mN\u000bC\u001e6=\u001a\u0013&",
         "q8n4+\u0018y338\u0017\u00149v\u000b\u0003*#E>!\u001e+/s\n2\u0017'\u000b$?\u0001/+,|\b<#[+O*<?[\u0017W\u0000\u0014:y\n*7<\u0003n\u001fq\u000bn=q*+\n0\u001bM\u000bzf\u000e:E?{:\u001dxOLyd\u001a'*/E\u0010)*w:S7)\nm5N=\u0013\u000b~A\u007f\n1E,I.7m{x\u000b/(Q|l\u0010.;lz(\bvZ",
         "=,v\u0018=\b`=,\u000bQVsi/.\u001d\u007f\u0006\u0005uH6\t\u000ftt\u000e\u0001\r\u001e\u0002o\u0016\u0003I\u0019%~1\u0003\u000f%&^\u001d\fl\u0018$Q3!\fg\t'\u0010 U\u0002\u0007M4\u0014Ob\u001fq8\u0013\ng:KH8Tn'g\u00165H\u001b)H\u0001h|e\u000f)\u001e#s2\u0014(=`]>(RIoI\r'Usj\u000bd(+M>Ie7\u0017J*Rd$*LnJ<E",
         "T*~&MI\u0002*36*R\u00031c'QEnt6fG\u0014P tgX(Uw50\u0016\u0016\u000154/*",
         "\u001f[.8H)BJt+$wQ\u001e\u0001\u0014g('@\u00107cu\u001dV*\u001egQ\u0018N\u000f\u001d@+\u0005Cw\u0019iH\f\u000b(5gv=\\\u0006\u0016cy\u0003q%<\u001aq<r5>`c<S,/a]\u0001y\r9NhDW\u0015(GkE\r\u0010:cr=\t\u0004:kp>\u007f.\u001c^J\u0013k\u0010\u0002dRBovS\u001f*F_smKhG@Oj_sFSrl\u001bk\u001e2",
         "\u0002zp\u00186*\u0000x2[H<\nh\u0017_//\n\u007f3D/5+s*L)5g{>F0.\th3I8S",
         "\u001aFn%EjNHe)50GZk)Y\u0002\u0015\u001b1v\u000eU\u001bI`?P;M\u00194'5",
         "1_\t$S7,ST&(op\u001d\u0003/q{\u001dTT\u0010\u00163'^|1LDglU\td68AK~Dm\u0003\u000bV\tGte\\l,Yd\u0000@N-zd\u001fv\r\u0015ei=Km-\u0014p5pX#D4\u0000C\u000b\u001dIv\"vI uT\"[TpgRl\\j\u0012R[\u0003Sn7sk\u0012\u0001QO\u00132g\\\u000eqGpfC2t\u001011\r\f R0.1\u0003 C{9_Up\u0017c\\",
         "Q\u0003\u007fgD%L\u000f\"e?}\u0010A-LD#a0%Bvjw\u00129n\u000f]]\u0012\u0018\\ESC38h[\u007f\r \u0006UE][Su3~}a\n&K\u0004Cd09h\u0000IX\u0010$~p`\u0001]\u00006@Q@\u0016>LtW\u00006<sq`R\u0007!nqZx.\bP]V\r\u0011\u001c<\\jm7t\fRjB\u0013+4\u000evLRD7\u0007#QQzcE\"Nm\u007f4\u0004u\u0000S+v\u0005j<",
         "QV\n\u007f?/\u0004\nJ>Y|\u0000\u0017m.=n\u0000k\u000f=7mS\u0013J94wm",
         "b'jz'?gd(tW#*0 z0:JD\u001fy\u0015\u001e|A\u001cUm{_F%b\t7_p%J\b)lp\u0006I)zjV;B\u001d\u0016}|aZ/-iR5o+8D|?rj<@`g0*|zD`T/\u000b~g`D\u0013=l`?f9\fBu\u00071\u0012\u0017;#7p:(wQ\b\u000b5$;y7y&z\u007fmZlj+e#'f0&>\u001ckd<7cr=4h/\u0006",
         "\\R\u0003qD\u0011\t\u0014Gs!H\fO\u00135LV\u0000T{&ZQ$TC&JN\u0000Dd\"[S\u0000R?~NF\u001cMQ(\u001e\u0012\u0004(",
         " \t`\u00037\u0002v\t-\u0013P\u0019w\u0012}\u0002+\u000eP\u001dl\u0015+c!T+\u0015l]u\u0016*\nPX\"W}Dn\f`Vbx",
         "ylFsN.w\u007fEh$=ybAxM1@lAhIW'~D.Ej!:\\v$",
         "X(FhJb\f&Md:8\u00054CdV\nVp\u001f<:b\u0014uXn\\m\u0004w#",
         "q\\-bSC,Mwq?\u001d?\u0019+q{\u001azDvkt?qU*H`@Yl+UN\u0011#h%VF:Jq\u0013Js:i\r\u0012dV (u5j\u007f$]N1Xo\tPR\u00128E1bl*G\u0005\u0012oR<k\u00041yR\u0001jt\u0006MN-cU(U\u007f|R~\u0018tz/IE\u001d\"U'\t\u0004@(Xp7P\u0002)GL2\u0007C~\trfEBa5}fT\tv[+6\u0000\u0011\u0013",
         "\u0017]ux\r?CS~t}eJApt\u0011W\u0019\u0005-\"}k]Bwo\u0018>_\u0003`\u0013D{F\u0006q.B?^^\u0010",
         "&8\u000eEl\u0003#{LK\u001c\u001fn/{\u007f|8-at[&\u001a\u00133g\u000e\u007f(&D\\O \u001cx?UsP=\u0018\\ri`6rN\u0002\b\u007fCrdqt{9>;c_c\u0015=;dP[\u0000\u0006H\u0003NV\u001b|fR\bb>\u001a}XVf!\u000e>Smp?sglm\\&\u0018Xzo[>\u0004hz4~\u0018\u007ffSFmF;r>\u0005s\u00113fPS#E+\u0003",
         "H9DR\r{P$\u0005W`i@7_@\u001ci0#]^\n<\t KL\u000f\u0004\u00015_L\u0005jWe\u000bT`",
         "5IMS\u0000\"=B\u0010_<.}\u00079BF-3w?Pz\u0004`\u0017K\u001fq/=w8@br;A\u0016f|\u0000;\u001b\bF\u0007 +\u00128\u001aL5\u001fK.B]$\u0012\u0017\u0013me.\u0011hB~Rt<r(pp*?q\b`@\r\u001cZ\u0003}\u0007)aw)e]*,k\u0013r`2nl=od-=u>\"\u0007sjFN\u001cS1kYr\u001bG*jJO\u001d\u000322+",
         "YIcxa{\u0018H}a\\!K\u001bCf\u0017&\"jPY<\u0019\u0004jsx'\u0003Yk*B?!\u0006mje\u001b6^iCJl\n'IGb?.&gAdc-*svM\u0013y*\r!j:\r\u0003F|}9\n(p\"67\u001a\u0003Pk?`\u0014\u000eL^>\r\u0005+hHA\u000348\nCBf\u0003:V*\u0006ct_T#<<{\u0002U\u001a=d\u007f\n\u000b$i&~\u00157#}=\u007f\u0006\n%9%'g",
         "MAn}\u00059\u001dL|34g\r\u0006\u007f$\u000exFJb\u0012Rdh\u0014\"zUMP\u001b +MyKn^>[}\u0019L&.i<aQ.\u001cN2q\u0011}\u0000T>sF%\u001dq[{kZ%iCHd >N\\qjp\bq;k\u0014z#tmmzR?\bZ[wg\u0004\u000eh~AF%M<lQ'B\u000f:\u001aG\"|[x\u001bX\u001es[iPOp%\u000b=H*",
         "}Wp(NV F*;\"\b3\u0012x\u0003YVBcp\rk\u001fTAl!\u0012(~AM\u0013X&``m'F\n.sS\u001aX(x\u0000 |c\bBYs\u0004\u00196Gcl'\u001d<{Cq1m\u0015\"\u000eUy]$cEk\u0003i\"#ei<l\u0015qTt!l/[}]\u001f@#.BIsA\u001fNd!CL\u0011.E+3KP\"^\u0011zY\f$_,|\u001d\u0014|>*{\u0019\u0000#\u0000~9\u0018\u001f\u001f\\s~G\u0000mO-:Sm",
         "BR]]m3MB_&e8\u0001N\u0007JWhB\u001eZ\u0018\u0000lB\u0016\u0002Bk.\u0018E_&9.\u001c\u0015\u0001\u001b?j\u0004M`",
         "nRB#\u0015Hl\u001d\u0001$zO6E\u0013\u0012\u001bW*\u007f\u001b\u0014\u001dV;G\u0011XE\u001bi@Eb\u001a\u00144A|fFA!N\r3\bK.#",
         "p4[P\u001f*$:P\\op-(^\\\u0003B\u007fo\u0004\u0007o{<eE\u0001\u001f|}i^;^z+%[U\b*\u007f=>",
         "R\tp\u0014z\u0006\u0003\u00000\u000fC[PL(\u0002/i\r\fvTC\u0005\u0005\u000b%Y}QG\n:e-B\fKr\u0015*\u0003\u0000PH",
         "o\u0001\u0011;S\u0012r\u0005\u00172,\u0012b\u001c-eG\u0014s\u0001\u000ed,\u001b2\u0006\u0014oPCl\u001c\u000e\u0002",
         "@tOU\u0006Y\u0014zDYv\u0003\u001dhJY\u001a1N,\u0015\u000fvY\f)QS\u0010V\u001c+*",
         "T\u001b\u0015\rz\u000b[\u000b\u0017vr\u0000\u0017\u0007O\u001a@RZ_\u0019v~\t\u0016\u0001S\f*\t\u0015]("
      };
      g = var4;
      String[] var5 = new String[77];
      var5[2] = "java/lang/Boolean";
      var5[4] = "java/lang/Integer";
      var5[8] = "java/lang/Double";
      var5[10] = "java/lang/Long";
      var5[13] = "java/lang/Void";
      h = var5;
   }
}
