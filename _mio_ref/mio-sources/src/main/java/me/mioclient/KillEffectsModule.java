package me.mioclient;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.EntityView;

public class KillEffectsModule extends Module {
   private MioType0042 m$$eTZ2afcA8yL7FpcPbcyiCMaqzKkSB1ZYwri7olY9QfwSrym9juzIqkbaGY0GgQ4rVquiPsETvBa78bCTHT42lYwZmTIyQjzh2;
   private MioType0042 m$$hXX7VtCTKjrznKzYwn3pMg6xnSAqxCqQREBdfvXtSureLIOp9WU8KnF3LVbQV0J84RhXkWnZ0bRhoiUv8ufn8e8UQJywYvds4;
   private MioType0042 m$$SsVn5dE9QtLmgWXRNmx2DNwjzeit6se8urHGyMQFyF3pDwA1NV1KpR0qN50EB0SI6IXmBmNgUUEAKm8VF2Fl3V1WQ3h57cPV2;
   private MioType0042 m$$BIUDHyxyKrXiUTASrG3wWBsTOY851jP7buwPdVinhCfNNZLIdkCVyDGgL4ITQWiyCHvSQdJxcoPhGYLuzhzPyCCRoNHQPWLeQ;
   private MioType0042 m$$tABY6sbBpaQc31VXnxuXL3Yu2SdydR3MB5FmyEelzjMbrasOlT3rOcIN8SoyPuysPDyTCLdAqMueMleH0h5bbejs1m7z6hhfu;
   private MioType0042 m$$W5Url7EZTZYNrhFdOGlngcguRVNe7QmFCxt9I3XucRaXUFSKt4zLGaKMMFXtCbD7IIsfOk2GNJhx9dmZUYoS9JZeWmXU8nN0E;
   protected MioType0042 m$$ANll40oWl95Ekl6WXervjl23yLXlXHD8INVncAp8aNm4U6GDY92QNUsd7ZF69mv09PDqjb79n7A5kdCwLNKHtTiJp7C8Hk7SY;
   protected MioType0042 m$$vJjXXSS2XpdTQvAKpIngHY7DiAgJWxo44vlS4jqSA6iQy3VbiZXdusdrR7oJOwsfi20CwgD0uXVIKEFY9J685Fsi7XuSAnEOt;
   protected MioType0042 m$$GTSyZF8RvbUiqLBEimZRf7SmcjwjrZNjqnHs8L49BuClLunJWuwy69rxjGQGH1u3dsDzzEhHYu71qBFF6PD0rzH9vkwRXe0o4;
   protected MioType0042 m$$sguZ4m744e2K6NtN068ucTirQZTCxKvdZgQ8z9slg2wuC2XqbvzAo8YXpHtNjKB1ZH0WmCtBKMbjpqBVVrqSJnTN2kdqohpi4;
   protected MioType0042 m$$MlRNtVEN2BYe7OjHP9LiALO15iKfWx36YCmAI1yr8i07iKkNK32TWjgQzTnTeQzpkYnFRwXhuXIBYE2mgYVvmXsdgGO4ueOnG;
   protected MioType0042 m$$MDylHjjiV4cdVeVRH9pSjALOYtB1qmjFX0NqB3GyMYrtFzLUCLZqEiBqC9GzaoWqiYIvcqVb8VA6FEMJYFHFQSam8oKrjeaNe;
   public MioType0042 m$$K1UNYZIjwC0mtV5M2Ld8m36ibQM70OsVs5uQMvDQ6eBG4xWnTfL6yIz8dcQ4SufkJE8KvGTiyw0eVZ9ez0IxxJQ0B7o1dBFMl;
   private MioType0042 m$$Cev7kz0YCXx8MSavP5Vi5PvZK0eOBavrrwOsG8TXVFjAvXEyy7QD6Kp1vxm1pOVIx4eq9bOJ3BZiRTIpPUw2DZLlFFyJI4fAH;
   public MioType0042 m$$QBUegwADIlyb0WG8ZiTqCL3ttvd3PNOb7p6Px21teNbR3TElrtkmyoxeEuPuKPkRfUNzVwrw02d0O3AweHLdeYqKs5gpw43qS;
   private MioType0042 m$$xCxjj1Laru17C0afAG3xUbHlcoKHQJnhLC77JnwmLxJgskruYkRC9TzKkiSw7SMQsHxL23khWfN3r14NKrIs48l0i5kH6t1HV;
   protected MioType0042 m$$5ajrRNQJ64Fh3AZEk8EMTYwyFBifWNApgE2WxeP1m6xrkDN2kpKU3mjHtPujRiD1nLNGYEPqwHPEXw1qnWLnoXv2XCrIzhifH;
   private MioType0042 m$$kqG4IowCMazQn1oDgZAPluvGpHZvWj7m58tbMhsHIyv2wDdX3KGTF0aix8OtzNgZ1Hplgu7N1vkMpQYLOUYqhtDCjPLb80Xuo;
   private MioType0042 m$$AbcCtuCdFIrxZ1PYM7WSxmJxNJUHcA5HDELolFWjzkY3abETpSy5DBGLc4uqP2fChTTgtRVSXCMBYYfpzWTKdZCblIe67cMKw;
   private MioType0042 m$$xlftc9D2gy9guQIvz1oPaCGN5edaKXaquufwoL5SRvRYLxoY1hbOHHZq3STseWkuL0iqB8jU06dWpDsEYbAJjAbPEa98nnl9e;
   private final MioType1676 m$$LCxFV5K8bPJVAhOnhh15oEUuPW8yDBjygeMxkMqy8lGZ4TuhlpxI11ImLkyakCjKL5ubfwriDu7jJf8xwFDRZkx8rPSEwBtxY;
   private final ConcurrentHashMap m$$kLxiYaLXPyq6HhYBghxEXaD0MK6IIZ25JuAOtv9KPX7L4I8zd3f43eoOJQTCE9VBAFaTN0fZAlYssxxYzeexPI6ylR4KI3UwR;
   private final ObjectList m$$IxrPy0wZucMKq2huwts50yDuGG33iT6PQ8lOLeL0wW6WNcvSlshCG34itzYC0CMaEVHWPX0qsoTJkUpPlSgn0Ew4ANoD9YaD2;
   private int m$$3MK2Jhnz8cyQq2gQUFSZ72V1tfAC34asaHA0YBDZv7FLgzLgVzdAUvmctCZj5Bm5GIQ2BlCRM6XEBOXOQPIvNyXSljyeTz5dr;
   private static int protectionSeed = 1963151808;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public KillEffectsModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      KillEffectsModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$LCxFV5K8bPJVAhOnhh15oEUuPW8yDBjygeMxkMqy8lGZ4TuhlpxI11ImLkyakCjKL5ubfwriDu7jJf8xwFDRZkx8rPSEwBtxY = new MioType1676(this);
      this.m$$kLxiYaLXPyq6HhYBghxEXaD0MK6IIZ25JuAOtv9KPX7L4I8zd3f43eoOJQTCE9VBAFaTN0fZAlYssxxYzeexPI6ylR4KI3UwR = new ConcurrentHashMap();
      ObjectArrayList var2 = new ObjectArrayList();
      this.m$$IxrPy0wZucMKq2huwts50yDuGG33iT6PQ8lOLeL0wW6WNcvSlshCG34itzYC0CMaEVHWPX0qsoTJkUpPlSgn0Ew4ANoD9YaD2 = ObjectLists.synchronize(var2);
      this.m$$3MK2Jhnz8cyQq2gQUFSZ72V1tfAC34asaHA0YBDZv7FLgzLgVzdAUvmctCZj5Bm5GIQ2BlCRM6XEBOXOQPIvNyXSljyeTz5dr = 0;
      MioType0042 var10000 = this.m$$W5Url7EZTZYNrhFdOGlngcguRVNe7QmFCxt9I3XucRaXUFSKt4zLGaKMMFXtCbD7IIsfOk2GNJhx9dmZUYoS9JZeWmXU8nN0E;
      String var10001 = recoveredText$2();
      int var5 = 1473752668;
      String var4 = var10001;
      MioType0042 var3 = var10000;
      var3.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var4, var5);
      var10000 = this.m$$ANll40oWl95Ekl6WXervjl23yLXlXHD8INVncAp8aNm4U6GDY92QNUsd7ZF69mv09PDqjb79n7A5kdCwLNKHtTiJp7C8Hk7SY;
      Runnable var7 = () -> {
         int var3x = -427618331;
         boolean var2x = false;
         MioType1676 var1x = this.m$$LCxFV5K8bPJVAhOnhh15oEUuPW8yDBjygeMxkMqy8lGZ4TuhlpxI11ImLkyakCjKL5ubfwriDu7jJf8xwFDRZkx8rPSEwBtxY;
         var1x.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var2x, var3x);
      };
      MioType0042 var6 = var10000;
      var6.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7);
      var10000 = this.m$$GTSyZF8RvbUiqLBEimZRf7SmcjwjrZNjqnHs8L49BuClLunJWuwy69rxjGQGH1u3dsDzzEhHYu71qBFF6PD0rzH9vkwRXe0o4;
      Runnable var9 = () -> {
         int var3x = -427618331;
         boolean var2x = true;
         MioType1676 var1x = this.m$$LCxFV5K8bPJVAhOnhh15oEUuPW8yDBjygeMxkMqy8lGZ4TuhlpxI11ImLkyakCjKL5ubfwriDu7jJf8xwFDRZkx8rPSEwBtxY;
         var1x.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var2x, var3x);
      };
      MioType0042 var8 = var10000;
      var8.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var9);
      var10000 = this.m$$MDylHjjiV4cdVeVRH9pSjALOYtB1qmjFX0NqB3GyMYrtFzLUCLZqEiBqC9GzaoWqiYIvcqVb8VA6FEMJYFHFQSam8oKrjeaNe;
      Runnable var11 = () -> {
         MioType0042 var1x = this.m$$MDylHjjiV4cdVeVRH9pSjALOYtB1qmjFX0NqB3GyMYrtFzLUCLZqEiBqC9GzaoWqiYIvcqVb8VA6FEMJYFHFQSam8oKrjeaNe;
         Boolean var2x = (Boolean)var1x.getValue();
         if (var2x) {
            int var5x = -427618331;
            boolean var4x = true;
            MioType1676 var3x = this.m$$LCxFV5K8bPJVAhOnhh15oEUuPW8yDBjygeMxkMqy8lGZ4TuhlpxI11ImLkyakCjKL5ubfwriDu7jJf8xwFDRZkx8rPSEwBtxY;
            var3x.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var4x, var5x);
            MioType0042 var10000x = this.m$$MDylHjjiV4cdVeVRH9pSjALOYtB1qmjFX0NqB3GyMYrtFzLUCLZqEiBqC9GzaoWqiYIvcqVb8VA6FEMJYFHFQSam8oKrjeaNe;
            boolean var6x = false;
            Boolean var8x = var6x;
            MioType0042 var7x = var10000x;
            var7x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var8x);
         }
      };
      MioType0042 var10 = var10000;
      var10.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var11);
      var10000 = this.m$$MlRNtVEN2BYe7OjHP9LiALO15iKfWx36YCmAI1yr8i07iKkNK32TWjgQzTnTeQzpkYnFRwXhuXIBYE2mgYVvmXsdgGO4ueOnG;
      MioType1676 var12;
      MioType1676 var26 = var12 = this.m$$LCxFV5K8bPJVAhOnhh15oEUuPW8yDBjygeMxkMqy8lGZ4TuhlpxI11ImLkyakCjKL5ubfwriDu7jJf8xwFDRZkx8rPSEwBtxY;
      Objects.requireNonNull(var12);
      Runnable var14 = var26::reset;
      MioType0042 var13 = var10000;
      var13.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14);
      var10000 = this.m$$5ajrRNQJ64Fh3AZEk8EMTYwyFBifWNApgE2WxeP1m6xrkDN2kpKU3mjHtPujRiD1nLNGYEPqwHPEXw1qnWLnoXv2XCrIzhifH;
      Predicate<Set> var27 = var1x -> {
         MioType0042 var2x = this.m$$xCxjj1Laru17C0afAG3xUbHlcoKHQJnhLC77JnwmLxJgskruYkRC9TzKkiSw7SMQsHxL23khWfN3r14NKrIs48l0i5kH6t1HV;
         return var2x.getValue() == MioEnum0636.CUSTOM;
      };
      int var17 = 462569197;
      Predicate<Set> lambdaLocal16 = var27;
      MioType0042 var15 = var10000;
      var15.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal16, var17);
      int var20 = 11325847;
      boolean var19 = false;
      KillEffectsModule var18 = this;
      var18.setDrawn(var19, var20);
   }

   @Override
   public void onEnable() {
      this.m$$3MK2Jhnz8cyQq2gQUFSZ72V1tfAC34asaHA0YBDZv7FLgzLgVzdAUvmctCZj5Bm5GIQ2BlCRM6XEBOXOQPIvNyXSljyeTz5dr = 0;
      int var3 = -427618331;
      boolean var2 = true;
      MioType1676 var1 = this.m$$LCxFV5K8bPJVAhOnhh15oEUuPW8yDBjygeMxkMqy8lGZ4TuhlpxI11ImLkyakCjKL5ubfwriDu7jJf8xwFDRZkx8rPSEwBtxY;
      var1.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var2, var3);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      if (this.m$$3MK2Jhnz8cyQq2gQUFSZ72V1tfAC34asaHA0YBDZv7FLgzLgVzdAUvmctCZj5Bm5GIQ2BlCRM6XEBOXOQPIvNyXSljyeTz5dr == -1) {
         this.m$$3MK2Jhnz8cyQq2gQUFSZ72V1tfAC34asaHA0YBDZv7FLgzLgVzdAUvmctCZj5Bm5GIQ2BlCRM6XEBOXOQPIvNyXSljyeTz5dr = 0;
         MioType0042 var10 = this.m$$xlftc9D2gy9guQIvz1oPaCGN5edaKXaquufwoL5SRvRYLxoY1hbOHHZq3STseWkuL0iqB8jU06dWpDsEYbAJjAbPEa98nnl9e;
         Boolean var11 = (Boolean)var10.getValue();
         if (!var11) {
            return;
         }

         MioType0042 var12 = this.m$$eTZ2afcA8yL7FpcPbcyiCMaqzKkSB1ZYwri7olY9QfwSrym9juzIqkbaGY0GgQ4rVquiPsETvBa78bCTHT42lYwZmTIyQjzh2;
         Boolean var13 = (Boolean)var12.getValue();
         if (var13) {
            MioType0042 var14 = this.m$$BIUDHyxyKrXiUTASrG3wWBsTOY851jP7buwPdVinhCfNNZLIdkCVyDGgL4ITQWiyCHvSQdJxcoPhGYLuzhzPyCCRoNHQPWLeQ;
            Float var15 = (Float)var14.getValue();
            if (var15 > 0.0F) {
               MioType0285 var10000 = MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa;
               MioType0042 var16 = this.m$$SsVn5dE9QtLmgWXRNmx2DNwjzeit6se8urHGyMQFyF3pDwA1NV1KpR0qN50EB0SI6IXmBmNgUUEAKm8VF2Fl3V1WQ3h57cPV2;
               MioType0478 var18 = (MioType0478)var16.getValue();
               MioType0285 var17 = var10000;
               MioType0401 var2 = var17.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18);
               if (var2 != null) {
                  MioType0042 var19 = this.m$$BIUDHyxyKrXiUTASrG3wWBsTOY851jP7buwPdVinhCfNNZLIdkCVyDGgL4ITQWiyCHvSQdJxcoPhGYLuzhzPyCCRoNHQPWLeQ;
                  Float var20 = (Float)var19.getValue();
                  float var22 = var20;
                  MioType0401 var21 = var2;
                  var21.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var22);
               }
            }
         }

         ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10001 = ((Entity)var23).getEntityPos();
         int var26 = 1791695142;
         Vec3d var25 = var10001;
         KillEffectsModule var24 = this;
         var24.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(var25, var26);
         ClientPlayerEntity var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var10001 = ((Entity)var27).getEntityPos();
         int var30 = -1981039801;
         Vec3d var29 = var10001;
         KillEffectsModule var28 = this;
         var28.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(var29, var30);
      }

      ObjectList var31 = this.m$$IxrPy0wZucMKq2huwts50yDuGG33iT6PQ8lOLeL0wW6WNcvSlshCG34itzYC0CMaEVHWPX0qsoTJkUpPlSgn0Ew4ANoD9YaD2;
      var31.clear();
      synchronized (this.m$$kLxiYaLXPyq6HhYBghxEXaD0MK6IIZ25JuAOtv9KPX7L4I8zd3f43eoOJQTCE9VBAFaTN0fZAlYssxxYzeexPI6ylR4KI3UwR) {
         ConcurrentHashMap var32 = this.m$$kLxiYaLXPyq6HhYBghxEXaD0MK6IIZ25JuAOtv9KPX7L4I8zd3f43eoOJQTCE9VBAFaTN0fZAlYssxxYzeexPI6ylR4KI3UwR;
         KeySetView var33 = var32.keySet();
         Iterator var3 = var33.iterator();

         while (true) {
            Iterator var34 = var3;
            if (!var34.hasNext()) {
               break;
            }

            Iterator var35 = var3;
            UUID var4 = (UUID)var35.next();

            try {
               UUID var37 = var4;
               ClientWorld var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               PlayerEntity var5 = ((EntityView)var36).getPlayerByUuid(var37);
               if (var5 == null) {
                  UUID var39 = var4;
                  ObjectList var38 = this.m$$IxrPy0wZucMKq2huwts50yDuGG33iT6PQ8lOLeL0wW6WNcvSlshCG34itzYC0CMaEVHWPX0qsoTJkUpPlSgn0Ew4ANoD9YaD2;
                  var38.add(var39);
               } else {
                  int var97 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age;
                  UUID var41 = var4;
                  ConcurrentHashMap var40 = this.m$$kLxiYaLXPyq6HhYBghxEXaD0MK6IIZ25JuAOtv9KPX7L4I8zd3f43eoOJQTCE9VBAFaTN0fZAlYssxxYzeexPI6ylR4KI3UwR;
                  Integer var42 = (Integer)var40.get(var41);
                  int var6 = var97 - var42;
                  if (var6 > 200) {
                     UUID var44 = var4;
                     ObjectList var43 = this.m$$IxrPy0wZucMKq2huwts50yDuGG33iT6PQ8lOLeL0wW6WNcvSlshCG34itzYC0CMaEVHWPX0qsoTJkUpPlSgn0Ew4ANoD9YaD2;
                     var43.add(var44);
                  } else {
                     PlayerEntity var45 = var5;
                     if (((LivingEntity)var45).getHealth() <= 0.0F) {
                        UUID var47 = var4;
                        ObjectList var46 = this.m$$IxrPy0wZucMKq2huwts50yDuGG33iT6PQ8lOLeL0wW6WNcvSlshCG34itzYC0CMaEVHWPX0qsoTJkUpPlSgn0Ew4ANoD9YaD2;
                        var46.add(var47);
                        this.m$$3MK2Jhnz8cyQq2gQUFSZ72V1tfAC34asaHA0YBDZv7FLgzLgVzdAUvmctCZj5Bm5GIQ2BlCRM6XEBOXOQPIvNyXSljyeTz5dr++;
                        MioType1676 var98 = this.m$$LCxFV5K8bPJVAhOnhh15oEUuPW8yDBjygeMxkMqy8lGZ4TuhlpxI11ImLkyakCjKL5ubfwriDu7jJf8xwFDRZkx8rPSEwBtxY;
                        PlayerEntity var48 = var5;
                        Text var49 = var48.getName();
                        String var52 = var49.getString();
                        PlayerEntity var51 = var5;
                        MioType1676 var50 = var98;
                        var50.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var51, var52);
                        PlayerEntity var53 = var5;
                        Vec3d var101 = ((Entity)var53).getEntityPos();
                        int var56 = 1791695142;
                        Vec3d var55 = var101;
                        KillEffectsModule var54 = this;
                        var54.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(var55, var56);
                        PlayerEntity var57 = var5;
                        var101 = ((Entity)var57).getEntityPos();
                        int var60 = -1981039801;
                        Vec3d var59 = var101;
                        KillEffectsModule var58 = this;
                        var58.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(var59, var60);
                        MioType0042 var61 = this.m$$eTZ2afcA8yL7FpcPbcyiCMaqzKkSB1ZYwri7olY9QfwSrym9juzIqkbaGY0GgQ4rVquiPsETvBa78bCTHT42lYwZmTIyQjzh2;
                        Boolean var62 = (Boolean)var61.getValue();
                        if (var62) {
                           MioType0042 var63 = this.m$$BIUDHyxyKrXiUTASrG3wWBsTOY851jP7buwPdVinhCfNNZLIdkCVyDGgL4ITQWiyCHvSQdJxcoPhGYLuzhzPyCCRoNHQPWLeQ;
                           Float var64 = (Float)var63.getValue();
                           if (var64 > 0.0F) {
                              MioType0285 var99 = MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa;
                              MioType0042 var65 = this.m$$hXX7VtCTKjrznKzYwn3pMg6xnSAqxCqQREBdfvXtSureLIOp9WU8KnF3LVbQV0J84RhXkWnZ0bRhoiUv8ufn8e8UQJywYvds4;
                              MioType0478 var67 = (MioType0478)var65.getValue();
                              MioType0285 var66 = var99;
                              MioType0401 var7 = var66.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var67
                              );
                              if (var7 != null) {
                                 MioType0042 var68 = this.m$$BIUDHyxyKrXiUTASrG3wWBsTOY851jP7buwPdVinhCfNNZLIdkCVyDGgL4ITQWiyCHvSQdJxcoPhGYLuzhzPyCCRoNHQPWLeQ;
                                 Float var69 = (Float)var68.getValue();
                                 float var71 = var69;
                                 MioType0401 var70 = var7;
                                 var70.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var71);
                              }
                           }
                        }

                        MioType0042 var72 = this.m$$tABY6sbBpaQc31VXnxuXL3Yu2SdydR3MB5FmyEelzjMbrasOlT3rOcIN8SoyPuysPDyTCLdAqMueMleH0h5bbejs1m7z6hhfu;
                        Boolean var73 = (Boolean)var72.getValue();
                        if (var73 && this.m$$3MK2Jhnz8cyQq2gQUFSZ72V1tfAC34asaHA0YBDZv7FLgzLgVzdAUvmctCZj5Bm5GIQ2BlCRM6XEBOXOQPIvNyXSljyeTz5dr >= 2) {
                           MioType0042 var74 = this.m$$W5Url7EZTZYNrhFdOGlngcguRVNe7QmFCxt9I3XucRaXUFSKt4zLGaKMMFXtCbD7IIsfOk2GNJhx9dmZUYoS9JZeWmXU8nN0E;
                           Float var75 = (Float)var74.getValue();
                           if (var75 > 0.0F) {
                              int var78 = -1284091418;
                              int var77 = this.m$$3MK2Jhnz8cyQq2gQUFSZ72V1tfAC34asaHA0YBDZv7FLgzLgVzdAUvmctCZj5Bm5GIQ2BlCRM6XEBOXOQPIvNyXSljyeTz5dr;
                              MioType0285 var76 = MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa;
                              MioType0401 var96 = var76.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(
                                 var77, var78
                              );
                              if (var96 != null) {
                                 MioType0042 var79 = this.m$$W5Url7EZTZYNrhFdOGlngcguRVNe7QmFCxt9I3XucRaXUFSKt4zLGaKMMFXtCbD7IIsfOk2GNJhx9dmZUYoS9JZeWmXU8nN0E;
                                 Float var80 = (Float)var79.getValue();
                                 float var82 = var80;
                                 MioType0401 var81 = var96;
                                 var81.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var82);
                              }
                           }
                        }
                     }
                  }
               }
            } catch (Exception var88) {
            }
         }
      }

      synchronized (this.m$$IxrPy0wZucMKq2huwts50yDuGG33iT6PQ8lOLeL0wW6WNcvSlshCG34itzYC0CMaEVHWPX0qsoTJkUpPlSgn0Ew4ANoD9YaD2) {
         try {
            ObjectList var83 = this.m$$IxrPy0wZucMKq2huwts50yDuGG33iT6PQ8lOLeL0wW6WNcvSlshCG34itzYC0CMaEVHWPX0qsoTJkUpPlSgn0Ew4ANoD9YaD2;
            ObjectListIterator var94 = var83.iterator();

            while (true) {
               ObjectListIterator var84 = var94;
               if (!var84.hasNext()) {
                  break;
               }

               ObjectListIterator var85 = var94;
               UUID var95 = (UUID)var85.next();
               UUID var87 = var95;
               ConcurrentHashMap var86 = this.m$$kLxiYaLXPyq6HhYBghxEXaD0MK6IIZ25JuAOtv9KPX7L4I8zd3f43eoOJQTCE9VBAFaTN0fZAlYssxxYzeexPI6ylR4KI3UwR;
               var86.remove(var87);
            }
         } catch (Exception var89) {
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0638 var1) {
      MioType0638 var5 = var1;
      if (var5.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         KillEffectsModule var6 = this;
         if (!var6.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            MioType0638 var7 = var1;
            if (var7.m$$Z4zBeTtFFvIV9Rn0nFcWlyONqgmYiX2NTelEjlENQCL617BASzMzUQC5ClD9YToXaW38hMKpIiCRfozDvfOx3dAhuPFEni9tl() instanceof PlayerEntity var3) {
               if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player == var3) {
                  return;
               }

               PlayerEntity var9 = var3;
               MioType0973 var8 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               if (var8.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var9)) {
                  return;
               }

               int var11 = 369094740;
               PlayerEntity var10 = var3;
               if (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn((LivingEntity)var10, var11)
                  )
                {
                  MioType0042 var12 = this.m$$AbcCtuCdFIrxZ1PYM7WSxmJxNJUHcA5HDELolFWjzkY3abETpSy5DBGLc4uqP2fChTTgtRVSXCMBYYfpzWTKdZCblIe67cMKw;
                  Boolean var13 = (Boolean)var12.getValue();
                  if (var13) {
                     return;
                  }
               }

               PlayerEntity var14 = var3;
               if (MioType0869.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var14) > 0.0F) {
                  try {
                     ConcurrentHashMap var10000 = this.m$$kLxiYaLXPyq6HhYBghxEXaD0MK6IIZ25JuAOtv9KPX7L4I8zd3f43eoOJQTCE9VBAFaTN0fZAlYssxxYzeexPI6ylR4KI3UwR;
                     PlayerEntity var15 = var3;
                     UUID var10001 = ((Entity)var15).getUuid();
                     int var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age;
                     Integer var19 = var16;
                     UUID var18 = var10001;
                     ConcurrentHashMap var17 = var10000;
                     var17.put(var18, var19);
                  } catch (Exception var20) {
                  }
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DeathMessageS2CPacket) {
         this.m$$3MK2Jhnz8cyQq2gQUFSZ72V1tfAC34asaHA0YBDZv7FLgzLgVzdAUvmctCZj5Bm5GIQ2BlCRM6XEBOXOQPIvNyXSljyeTz5dr = -1;
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1042 var1) {
      this.m$$3MK2Jhnz8cyQq2gQUFSZ72V1tfAC34asaHA0YBDZv7FLgzLgVzdAUvmctCZj5Bm5GIQ2BlCRM6XEBOXOQPIvNyXSljyeTz5dr = 0;
   }

   public void m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(PlayerEntity var1, int var2) {
      if (var1 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
         MioType0973 var10000 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
         PlayerEntity var4 = var1;
         Text var5 = var4.getName();
         String var10001 = var5.getString();
         int var8 = (-1308208381 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
         String var7 = var10001;
         MioType0973 var6 = var10000;
         if (!var6.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var7, var8)) {
            try {
               ConcurrentHashMap var15 = this.m$$kLxiYaLXPyq6HhYBghxEXaD0MK6IIZ25JuAOtv9KPX7L4I8zd3f43eoOJQTCE9VBAFaTN0fZAlYssxxYzeexPI6ylR4KI3UwR;
               PlayerEntity var9 = var1;
               UUID var16 = ((Entity)var9).getUuid();
               int var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age;
               Integer var13 = var10;
               UUID var12 = var16;
               ConcurrentHashMap var11 = var15;
               var11.put(var12, var13);
            } catch (Exception var14) {
            }
         }
      }
   }

   private void m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(Vec3d var1, int var2) {
      MioType0042 var5 = this.m$$K1UNYZIjwC0mtV5M2Ld8m36ibQM70OsVs5uQMvDQ6eBG4xWnTfL6yIz8dcQ4SufkJE8KvGTiyw0eVZ9ez0IxxJQ0B7o1dBFMl;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         int var3 = 0;

         while (true) {
            MioType0042 var7 = this.m$$Cev7kz0YCXx8MSavP5Vi5PvZK0eOBavrrwOsG8TXVFjAvXEyy7QD6Kp1vxm1pOVIx4eq9bOJ3BZiRTIpPUw2DZLlFFyJI4fAH;
            Integer var8 = (Integer)var7.getValue();
            if (var3 >= var8) {
               return;
            }

            LightningEntity var4 = new LightningEntity(
               EntityType.LIGHTNING_BOLT, m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world
            );
            Vec3d var10 = var1;
            LightningEntity var9 = var4;
            ((Entity)var9).setPosition(var10);
            Vec3d var12 = var1;
            LightningEntity var11 = var4;
            ((Entity)var11).refreshPositionAfterTeleport(var12);
            MioContract0345 var10000 = (MioContract0345)var4;
            boolean var14 = true;
            MioContract0345 var13 = var10000;
            var13.mio$setClient(var14);
            LightningEntity var16 = var4;
            ClientWorld var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            var15.addEntity((Entity)var16);
            var3++;
         }
      }
   }

   private void m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(Vec3d var1, int var2) {
      MioType0042 var4 = this.m$$xCxjj1Laru17C0afAG3xUbHlcoKHQJnhLC77JnwmLxJgskruYkRC9TzKkiSw7SMQsHxL23khWfN3r14NKrIs48l0i5kH6t1HV;
      MioEnum0636 var10000 = (MioEnum0636)var4.getValue();
      KillEffectsModule var6 = this;
      MioEnum0636 var5 = var10000;
      ParticleEffect var3 = var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
      if (var3 != null) {
         MioType0042 var7 = this.m$$xCxjj1Laru17C0afAG3xUbHlcoKHQJnhLC77JnwmLxJgskruYkRC9TzKkiSw7SMQsHxL23khWfN3r14NKrIs48l0i5kH6t1HV;
         var10000 = (MioEnum0636)var7.getValue();
         Vec3d var10 = var1;
         ParticleEffect var9 = var3;
         MioEnum0636 var8 = var10000;
         var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00afs\u00bbF\u00d3O\u00f1&\u00f7y\u0082",
         "hhC%\u00da1\u0010\u00b9_\u0095\u00f0\u00db\u00ee\u008cQ/",
         "\nw\u00e8\u001f\u00f4\u0088\u00db\u00db_(\u00da\u00f4\u00a0\u00f7Xm\u0000\u008e\u00d0zp\u0003\u00f2k\u00b7\u00bd\u00bd\u00c7PW\u00ad\r6\f\u008b\fFf"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         7460415524990147109L,
         2109496770098850656L,
         -7144737482194830994L,
         -4428068424938056481L,
         4531887533556892148L,
         9183639815547582747L,
         8757156081240991716L,
         -5768162995830860132L,
         -1710108122968760891L,
         3666552077214399233L,
         -4040113573891677924L,
         -5096784891758094973L,
         752754495546391045L,
         5799937222006458079L,
         2096876757480684511L,
         -2318643664898178323L,
         -178810281454866594L,
         4412807989802550573L,
         6986625487978565579L,
         -1576296128666768771L,
         4965541457536021644L,
         829801567410398287L,
         -7524243551490695345L,
         3124019360048924598L,
         -4675348899585904892L,
         778932807102805554L,
         4510006139358837242L,
         -5466601136955394577L,
         -4693428952028371916L,
         8200866034752895469L,
         5431088313113861124L,
         -9120235135504648962L,
         9092759831892046286L,
         2576814954705509103L,
         8177756305083950697L,
         -1004529824833936537L,
         -760648502911795485L,
         -4023754809540681501L,
         -4786855878557881657L,
         -1753121045598807467L,
         4239217855313746488L,
         -2337916589003743934L,
         -7558619379667935042L,
         -1602591352490871651L,
         -7771485727345287186L,
         2791941032222935904L,
         2087831385200553454L,
         5390635059640796008L,
         2743990044515580805L,
         5622863194128286765L,
         -6922599729778809860L,
         -343759901460103369L,
         -5171424259416261908L,
         -527008573747844373L,
         -6031799308990304017L,
         -4125790467158459911L
      };
      g = var2;
      Integer[] var3 = new Integer[56];
      h = var3;
      long[] var4 = new long[]{1423952133329995210L, 8878072506086891839L, 5583258256219211935L};
      i = var4;
      Long[] var5 = new Long[3];
      j = var5;
      Object[] var6 = new Object[]{
         "?K9\u000e\u0011_4D(Av]!O(\nM",
         int.class,
         "'y:sR\u0004)p}{U\u001fdq0:x'\u001eZe*\u0003<(V|k\b\b\u0002LVNc-;Zm,I=}lsUqZ,IlIu\u00073-yro>\u001b_SRW2\u0010d }H[,emH_ \u001cJ`m\b,3iRTr\u001c<x\u007fNl\u0018\u0004VpzH\"\u0006}`-c\u0007/Il.\n",
         "\u001a\u000e.\r#\u001e\u001a\u000e9Q/\u0011\u0000E9O/\u0004\u00074k\u0010~N",
         boolean.class,
         "$\u001b\\C\f<*\u0012\u001bK\u000b'g\u0013V\n(\u000506\u001fv\u0011\u0019\u0011\r\u0007d\u00137%\u0016=f2\u0014\u001d6\u001amW0'O&f\u0007\u0010\n5\u0004| \u001b1L(^\u001d+=\u001b$O-> <\u001a]\u001d1y2(\u0019&c\u0006JGa\u000e\u0010\u0003.0m+c\u0001\f\u001bY)'\u001b\u001f:V\u000b>'+*i\u0014\n32'~\u001d",
         "\u0017w\u000b7\u00172\u0017w\u001ck\u001b=\r<\u001cu\u001b(\nMN+Cl",
         "\u0011\\|\u0004`\f\u001fU;\fg\u0017RTvM\\:LX7?a\u000f9a\u0018\u0019B\u0004\u0012U\u0016!F\u00011u\u0016'Y\u0006%\u000b\u001b\u001cH)8h\u0014*x\u0001\u0006Wd\u0011M\u0001E\f\bQ`\u0016/T$P{\u0004\u0015Q\u0017^_)-\r\u0019[:-\u0019W$-_;:N\"+bVEs(,1 \u001ePd\f9\u0000\u0016v`\u0005C",
         float.class,
         "\u0007\r\u0018\u001b5-\f\u0002\tTY.\u0002\u0000\u000b\u001bu",
         "*A8G\u0006\u0000$H\u007fO\u0001\u001biI2\u000e6Y\u001e\u001dUmYY%p'hY\\!I\\O\u0002\u0002\u000fwfF%%\fEyBV7+Cw\u001e%\"wU\\e\r\u00037V}|=$*~f^\u0000>\u000epbb\r\u000e1nGx\u0015\f6SSy\u0006?$p^x9_-\u0010U\u007fZ\\2g%P\u0017-r\u0010SP.",
         "\u001f\u000exI}(\u001f\u000eo\u0015q'\u0005Eo\u000bq2\u00024=Q%v",
         " ]L3F|.T\u000b;AgcUFz@W{vP(\u007fz\u0002\n29dF7U\u0001\u0011\\E)Z8nj+/~7m~Guh%?D~7Q*\u0007kX\u0003I-kkX\u0003BU:K$|\n \u000b\u0017w\u0001|\r?UD\u000bq\u000eg_\"7M\b:}\\\u0001B \b[{\u0000_W\u0004kGtK1+y",
         "Z<sEm T54Mj;\u00194y\fQ(^k\r~c\u0019`<\u0010\u001fMwrl%YU&\u0003n5]q;Om\u0012~N\r@!n[F\u0004Q7\u0014oW\u001d^)\u001e\u001aA\n^\r\u0005FT\u000eM\n+@]<\u0006\u0001%^u%\u0004.\u0005jq5r\u000fnIg~M\u0012+^M6A-ja7,~\b\bC1",
         "\u0003!V\f\u0011D\u001d)LC\\^\u0007#U\u001fMT\u00074\u000e.P_\n5R\u001fZ_\u001d\bA\u001eW|\b0",
         "\u0001CY)ku\nLHf\n{\u0001GL<",
         "BfZ\u0011\u007f\u0000\\n@^\u0004 aC",
         "\u0016wEK?p\u0018~\u0002C8kU\u007fO\u0002fH5H\u001f|e~>xRQe&I \u0003M\u001ae\u0011b?h\u0000pHW#a\u001eo\tu\u0018h%v\u0002_'E?R!b\u0000S\fqCz[Ubw?~Yw7J\u000fF-\u0012\u0017t4q\u000fV\u0010-!A3c\u000eO2JR`\u001fT4*]A'g\u0016}\fo2",
         "qYnL22qYy\u0010>=k\u0012y\u000e>(lc+Wlc",
         "I$\u0018\u000e>,I$\u000fR2#So\u000fL26T\u001e^\u0014`",
         void.class,
         "SO\nk;N]FMc<U\u0010G\u0000\"\u0011rQ^\\5(L\u007frH3aK_E\u0016~\u0018eqNpt$\u0010R\u0018hG%Wzo\u0015@\u0006\u0013QmB?\u001fmv`ra7MU\\tD\u0018\u0011nBEue\u0019zl\u0013?;jjmBN\u001eddsps\u0013ifcuq\u0015s\u000fRrM3\u0011Lmqa1",
         "q\u001f\n@[0q\u001f\u001d\u001cW?kT\u001d\u0002W*l%H]\u000e",
         "@\u001dQ]fk@\u001dF\u0001jdZVF\u001fjq]'\u0012G=",
         "|VO]\u0002\u000fb^U\u0012e\u000esEXHC\b",
         "9j8\b:Y7c\u007f\u0000=Bzb2A\u0012w'V&\u0013!T\u0007gY0cG?ztR)\u000e ?x7=|euC4\u000bt\u001fJbV+Z\u000emG\"\u0007w\u0015W.6#~.fo\u00021[c: V\u001fW2A[\u001f;Q%dC\u001fe\u0007$>u\naq#yuWf\u007f\u001aHL'\u0001\u0003#7 \u0003\u0016",
         "?>6CV/17qKQ4|6<\nz0\u0004hyF[ucn\u007fAS*\u0015\u0012jEv8\b7LdU\u0004\u00040HLU\u0016k+bWV\u0018\u0000j(Xu7jiyb]\n\u00038(\u001b\r'\u001d\u0017Ie^\f&\ny|}6k\u000b[\u001eV\u000f \u0014sEK\"<\u001eHL|r\"\u001dbCm,;jbw{",
         "C_\u00143XD]W\u000e|\u0015^G]\u0017 \u0004TGJL\u0011\u0019_JK\u0010 \u0013_]v\u0003!\u001e|HNF\u0019\u0013Hz[\u0016\u0004\u001fT^",
         "\"@N:\u0002j&]N+\u001fjeR\u0001<\u0018v?]\fa\u0003a!Q\u0003;\u001f-\u0004V\n*\u000fw\u0007]\u0013;",
         "\u0011rhrT\"\u0015ohcI\"V`'tN>\fo*)U)\u0012c%sIe7d,bY?4o5ss?\u001dt'sU9",
         "C=_\u001dO\rC=HAC\u0002YvH_C\u0017^\u0007\u0019\u0006\u0014U",
         ",xM8\u0004\u0010\"q\n0\u0003\u000bopGqT/\fw c;\n,tS\u001f\u001f\u0019\u000etR$\u000e\u00152X0fY\u0010\u0016^5\u0016\u0001'(q\u00106)\u0005\u0007r/ ;\b\u000ez2\u0018T\u0010\u0014z\"\u0010\u001d\u001cv~Q0$&\f\\.g\u0015J\nT\u00104\u001d\u0014$e)2&9\u000e~\u0000f\u0000\u00165V;\u001d\u001f1s+\u0016\r+",
         "\u007fG&\u0004\u0017}qNa\f\u0010f<O,M9_DIG[\bU|Ko]&CBZ}9\u0019wC\u0016k\"<}EsD+\bQXC0\u00079AZQJ\u0007\u0019!FTQ,\u001cE\"Ug\u000e7*Zuy \u0004QZa1]\u0013scOyY\u0014Ea\u0011L\u001e0aFeq<<JZ\u0012Z=&*kgl\\\u001d",
         "]\u0014\u0000\u000b\u0002\u0018V\u001b\u0011D\u007f\u0000E\u001c\u0018\r",
         "\u0004\u000b\"~a\u0014\u000f\u000431\t\u0014\u0001\u000b ",
         "RqoISS\\x(ATH\u0011ye\u0000MmtL-\u0013\u0002D~A\r}YEYC%CX\u007fPq)\u0014rQw-2\u0016wTux5|m\nRw\u0010\u001dK}O~3\u0012IuEU\u001bIrmZF5\u0013v_\u000bR)V\bTOs0Ql\u000fsm\u000bi|SrdrBnzWg2}HJ\b%\u0010r\u000f",
         "\u0004Thds<\n]/lt'G\\b-i<>P1lykXY0^Ld\u0007a\u0012}o\u0012+\u0001\"pm\u001fQC5\u007fv6\u0000ywys`%s\u0011kS=X\b :+\u0019\u0000B\u0016HM?:H\u001czj\u0001\u0007S\u000bnw20\u0000u1Bd_\u007f\u00008Bb0@\u0013E`!\u0001|3}o\u0007]Sto\"",
         ")G7\u0016_()G JS'3\f TS24}q\r\u000bw",
         "n\u000b\u0002\nuae\u0004\u0013E\txj\u0004\u0015\t7h",
         "9s&UA['{<\u001a\t[=q$]\u0000@}B\"Q\u000bG0s$Q",
         "\u0015v#\bW\f\u001b\u007fd\u0000P\u0017V~)A\u007f3K\"O#V\u0001*+C \u000e\u0000\u0016Dt\rPP\r*y)i\u00004\u007fo7Z\u000fM{FSD-\u0016\u007fi\u001d\n7;|o\u0017\u000bU3|u\u0001P\b0^C7P\u0016@&|\u0002tV\u001bX:5\u000bS\t@:/}\u0013@Rb$l\u0010 g`&[WO\u007f53f",
         "6D=;N\u001b2Y=*S\u001bqVr=T\u0007+Y\u007f`O\u00105Up:S\\\u0010Ry+C\u0006\u0013Y`:S",
         "a?4ouf\u007f7. \u0014qa;!z(",
         "bw)B>\u0015l~nJ9\u000e!\u007f#\u000b\u00129xWbC\u001cL@\u007fB\u001c;=`vVI\u0019B9UcD.+}%p[b\u0014maoy\u001e?Atah\u00155M%rE\u00155WV`E6)|sSh\u0016-Jen\u0017\u001a3^pln\u001dM=uoya#{BMC0\u001c;G0b\u001b\u001f[+Bb\u0016",
         "L\u000f\r<ejB\u0006J4bq\u000f\u0007\u0007uAWr-b\u0001i3g\r[\u00125dN\ft2b_`+Q\"XrY\rId?Ru\u0007B!TSDS\u0017b<qe]j\u0019e7D\u001bZ65UnSq`vBx\u0018g+`A\u0016(V\u0015mox(@eDo\u0011%\u0011%Ovt\tR\u0004GiMX\u001a+X",
         "\u0018n\u001dB9%\u0018n\n\u001e5*\u0002%\n\u00005?\u0005T[_mx",
         long.class,
         "4HFZQ[6\u0017MH<T5\u000e\u001cVPfcIA\u000e\u000014BF__^>\u0015\u0003]<\\8\u0000\u0001\n\u0007A>\u0011\u00011",
         "(\u000b=\u0018\u001d\f#\u000f'D!\u0013t\u0017'VLip\u0003~YC\u0014i\u0015,\u0017!\u0000hL1J\\\u0019~\u001e\u007f(",
         "G7\fSit\u0016(\u0019)dy\u000b\u0017\u001eMxrwpNQgdIw\u001d\u0013k\u001f",
         "o>4\u0018\u007f5{=w\u0016\u001c*m(lAp\u0018?o5\u0016-Old6H\u007f f3sJ\u001c",
         "BQW=?\fMP\u001b.[\u0010\u0005\u0016E)\u001c\u0004OVI\u001d\t6\u0014gw*`Hk\u0003T6>\n\u0010@\u0015=\u0005:\u0019_H\u0013f0W\u0000{\u0017\u0019?{ve\nc1xdnq5OW\u0003\u0015$\u0002\u001bD\u0005\u001e'\t\u0013@\u0002hv\u00142NBZ\u0001b'pBx408d\u0007k *\u0017I^Y<\u001b\u000el}\u001bM=\u001c\u0016ZErcL[_%tb\rKA\u001bs1OG:H-)\b\u0012\u0001U+8\b)",
         "o\u001e-EaAp\u000b.U\u0006\u001am\u001c44o\r>\u001d*Iv\u001blSH",
         "\u0002\u0018z\u00009-\f\t$[G,N[\u0001`\"3\u000eF;d\r\"3\u001c\u001bu8&&54K%'\t& D.;Y\u0017\tv\u0000\u0003(\u0006/}8\u0000\f\u001c;P!5\u0010\u0011r[\f'<\u0017pu,':& evp'\bv\u00005*)4{T\u0001s(\u001e.K<\u0017\u0000\u0006\u001bf\u000b2=5\u000e\u0002\u00001_,\t:~p\u001a\u00151\u0004y#X\u0019J\u0003~1\u0000\ft\u0004-s\fw+B}/\u001fI(\u000b 2b",
         "\bT\u0019<\r%\u0007@\u000086\u00151E*\u0014W,\u001a^F\u001f\u000b~\u000b}$\u0001\t\u001e,Z\u001f>S\u007fH}\u001c7G\u007f,}A%\u007f\u001c\u0004c+xI\u001e<p\u0012.K#7\u0003\u0011yx*;Z4?z=,R&\u0019n<*mJ\u000fr\"5\u0002\u0019?D)I~\u001c\u0018f\u0001\u001b\u0004*\u001ev,?z\u000b|v7\u0015q;EI)\u0018\u0004\u0010,V$MM{|\u000f?\u0017FE{\\}\u001b=",
         "Y[\u001f)00W\u0018I4T,JO~+37\u001e(Rv\u001f7\u001f_j\u0001\u0014\u001b?\td\u001b%3\r=\u001a\u0014;.Z?\u001d})\u0010*\u0004g\t/\u0006\u0004ZRx\u0006-\u001c[n\tk%+'E94 +Y^\u001c\u001dqY \u001b)\u0017\u0004%)X-hp\u0019\fZ}\u0014%\u0005\b\u001f\r2\u0012V_y\u0003\u00170V\u001f\u001aF2 Y\u0003@ylp\u0014\u0006 \u007fm1\u0004\u0018\u001ex>s\bc\u001b{$r_\u000f]y%uf",
         "\u001e6=9xv\u0004w>'\u0003sUk\u001a\"]-\u0010';g:+\u0016 38LW\u0003$\u0016*Qr%\u00055\u0016]u!-5\u00042n\u000b66\nY/A9\u0015%3,\u0010\u0003=\u0018Z}Azm5DR \u0004>\u001e\u007fO\u0010\u001d\u001d$2N2\u007f6\u001dyQ\u001a$+0e[!-\u001c`{X\u000b\"\r>b/\u000b\u0016\u001bZ{q\u0010>8*`x\u00079W",
         "\u0012\u0007fK[\u007f\u000bA0Rcc\u0003\u0006}T\u0019t(\u0018fs\u001e}\n\u007fiD]h\f\u0002pR\u000f&n\u0016q\u000b\u0012{\u0013\u000fgY\\\u0019",
         "Z73zc\rQ3)&_\u000b\u0006?\u0015'#h\n?%10\n\u0010+'-_",
         "b`\u0013dH04aLeq,0a\u0010m\u001d\u001e`#N5q#`s\fv\u001fs4}A\n",
         "\u0003\u001ax\u001aPx\u0006\u000ep\n6oRKB6ga,Zx*Pk\u001e\u0004w\u0016Ww06G\u0013zp\"\t\"\u001bK02,G\nzl\u0006\u000ef\t\u007fA\u0011\"gMWv\u00035&\u000b\u000fu\u00155/)SO56\\NmvA\u001a\u007f)\\g9<o/fS$\u0002X\u001dUX\u0005\"y/JQ\u0010\u0019eI\tL4\u0006[vH`\u001e]r\u0004\fj\u0019^\u001e\u001a\u00060\u0010\u0004q\u0010Qu\u0012gs\u0016DwE\\n\u0010Uw~",
         ",[>Q{\u0011#ZrB\u001f\u0007*L\u0012H{\u0015*0%P!\u0019%M<FsWG",
         "\fV\u0012b+<ZWMc\u0012 ^W\u0011k~\u0012\f\u0010H<#E_\u001bKbq*UL\u000e`\u0012",
         "MwU\u00010y\u001bv\n\u0000\te\u001fvV\beWL2\rU\t>Lp[\fu{\u0013{Fo",
         "'\u0019X\u001a4<{\u001cVKL)oS\u0004Y\u0003\u0001\f TM\u00051\rO%`2|\u000fG8G#v\t?\u001a\u001c\u000e\u0013z\u0019\u0014uw\u0002s\u000e.\\6\t\u001e=\u001a\u0015q\u000b\u0012.7^|7\u00076\u0017u,\u000f?B\u0003J\u0017}?\u0016%[\u0010'\u0002=\n}\u0015\u0013\u0004?\"F\b\"\u0005<\n\\0\t*>-\u007f*srF\u000f$ |y\u0011\u000bK*+<\u0013h\u001du4!\u0004V\u001a&v-\u007f\u0005D>1xD\u0018B/1C",
         "dA}]~yhUy\u001e\u0015ugFr\u0000yG3\n.X-\u0010`\u0007|\u001bi~0SrV\u0015/wY|^lyv\u0006}g",
         "sxW\u0014o;}m\u001cT\u0014$$e\u0011\u0007S4M:Q\u001a/c!|S\u001b(ZsxW\u0014o;}m\u001cT\u0014",
         "QMvmf(\u0003P},\u0018pF\u0011H`j_\u0007af\u0012Vk+c+\u0006~-\fsq\u0003|d-{c3}D\u000bm \u001aDx\u000epx8US3v^b!* tA.]g7dQaSq&\fK\u0000\u007fE\u0003b!lxP)E[=SO\u0004Zh\u0010f{-M!0Qu\u0017eT\u0011~t[A~\\$|\r\u0002|\"(p\u0004\u0004\u001a",
         "\u001cec\u0003\u001de\u0019%m\rew\u001b1j\u0006eq\u001f.~G^l\u0019?~|",
         "PNz|\u00115MT8d-<GIIgD8L5> ]|\u0013Yx\"\\{*\f<eO<\u0014\u000bo'CGGUw`\u0016|ZSf`-",
         "^}HB$nC-B\f\u001a=]&B\u0002D:]<F~$mC,H\u0002a2H1+",
         "Hr{dPe]j/f+\"Bk-=Q>Ul40+:\nm9%R?Jc7]H`Sr>$M ]|F",
         "\u001bV\u0000o\u0012y\u001e\u0016\u000eaji\u0014\u0003`y\u001b>\t\r\u001d`\rlGo[-\u001a;A\u0003\u001d/\u001b<x",
         "&\u000eGT\u007f}9\u001bDD\u0018  \u0007dHh<IG\u001fU#y%\u0001\u001dT$@",
         "pA\u000429X}K\u0017rX\u0001\u007f\u001cFx5\u0018U\u001f\u000bn>\u0018\u001e@Wsc]r\u0006Urdds\u001b\u0018~c_n\u001d\t~X",
         "N\u001d#\u0005[mA\t:\u0001`iH\u0011\u001c\u0001?INH\u00196<Vp\u001d&1\u000eSb\t/\u0005<Co(  \u0012VZ3\u001b$#W\n;$M\fl~\u001e8\"\u0002o\f\u0013z=?P\u000b3~6=lWL*:\u000e_h\u0018}$]ty\n?\u000eY3}\u001f\u00051\u0004@I\t\u001e\u000e\fer/\u000f1\u001auH\u00103|\t~\r\u0005#\u0001\u0010h_KA\u0011\u0000}NOz\f\u0006lNt",
         "-A.xd\u0001.\bse\u0019Z`\u0015Y@Ve\f\u0004[sDBtUrx#}\u0017~oaGR0sKN[E\nHonZ@\u0000HwGTU7fOS~e\u0006\u0006Pu#zp\u0002he\u007fO\tAXBDRs\b[@ u1ZP'Xb4\u0004s\"Bv\u0001KkuwD%z$@$t\u0005zp\u001e'\u00016Twbb^=I\u0014syM1\u0002/n\u007f\\19",
         "$Un:[P/QtfgZxP\u0013c\u0016\u000bdNnz\u0000Y*,z{YDwQcm\u000b\n\u0015",
         ".\u001ffIrw\u007f\u0000s3`uz\u001cptp\u001c'XeQe\" \u000b']\u001e,`\u001ag_u}\u007f\u000f\u001d",
         "i7\u0013r\r'f6_ai;.p\u001bs\u000e\"N\u0004$p+\u0006x\u0001'\\Sc[\u0006\u001ek7/[0\u001eC61h0=@\u0017bn\u0016\u0000K#\u000ey<ZS\u00115m\u0012\u000ef\u0015 @<\u0004{T$D \\9\u0014d~\u0004[]\u0011\u0013z'[M-%h \u0004o\u0007\u0014F5<8,\u000f?c\fy\u00040s\u00113\u0002\u00101p-\u001e`\b?:2ao\t,\u007fgZr\u000f=\u007f\\",
         "\u0010\fW\u0011\r~\u0016\u001f\u0012C3b\u0001OY\u0013jG\u0011'\u0012NUj\\RPCjhq\u0019KqtvA!omLDf;ko\\Z\\SqouGa\u001bK\u0017bC\u00159\u0016wB]L\u001fd|Z=|\u001alu\u0002EqX\u0019J\u000bfH\u001f\u0015PIb\u0017YeJtmq\u0012\u0018Hz[pZKU^;a,R.\u000fnJ\\OP\u0003bCZ)\u0010\r}@\u0000UURv]c",
         "^}<[\u0004eP>jF`yMiln.@\r)J\u000f\u000fC(%J\u0005P^$\u001c^h\"U\u0006 cL\u0004m\u000e\f3}\u001fDY5]k\u0007_\u0006\u001f?EYf\u001b{I^:c\".xI\u0006&\u0005\u001a}JY~3\u0014;UYm+=H\u007f\"'\u0001>LO W<=Nh?_Q~[\u000f\u000ba[\bJ4_a\u0002+:M\t`]*\u0003\u000f]lZ|oI_m]E",
         ")\\\u001c\n1\f,H\u0014\u001aW\u001bx\r&&\u0006\u0015\u0006\u001c\u001c:1\u001f4B\u0013\u00066\u0003\u001ap#\u0003\u001b\u0004\bOF\u000b*D\u0018j#\u001a\u001b\u0018,H\u0002\u0019\u001e5;d\u0003]6\u0002)sB\u001bn\u0001?sK92;\u001fp8^\f\u0002k\\\u001b9=\u0013\u0013z\u000b?\u0007'\u000eD<\r4,/d\u001d?+%:_\u0001Yh8\u001e@?f3\u0018d\u001f\u0002\u0016o\u001djNz\u0018=\u001enM\b\\7\u0019m!",
         "J\tYt_~\u0018\u0014R5!&]U\u007f y&\t%\u000b\u000f`~6<y%\u0019\u0011,5|\u0018E\f\u00175~;~%\u00149i\u0005E\u0013\u0015\u0005X\u001bo\nJ?[/n\u0012>?L\u0015_\u000f( y\u0014P13=n#q\u000fHF\u0005|s\u0018\u00170L\u0014\u0010\u001d\u001c\u0004T\u001ac \u001dIS y~\u0017\u0014x%L\r\u0011\u0016wE\u0010-\u001a\u0014It\\\u007f\u0001H5",
         "2NW'R\u001c(ZU;=\u001f/RF5A\u0019)?S.X\u000f4\u0002L;[\u001fS",
         "4)\u0006(lt1i\b&\u0014l+}\u001c>hj-\u0010\u0005gy`jr\u0006,*jW",
         "\u0002M\\`G)@\u000f\u000ft-}\u0017\u001eTo\u0015]q{RJTHvvi}j'\u007fHIl\u0015GaM\u0007}N \u0002|m+cbR@k-vhpl}XsD\u0000KY{\u0014BpmDoMyDm\u000eKB!evP}k&RMJ\u007f\u001cGbNGpJIUIH[}$kIX^J&gKP\u0012\u0017vU[X.\u0013i\u0000\u000b6+\u0014`YI\b,G\"U2\r/]#\u0002^K-\\$;",
         "1C+@^7gBtAg+cB(I\u000b\u00193\u0002w\u0011g*b]xDYv`A..",
         "kl|XgXdm0K\u0003D,+`mOY>9jXrx\\kIveQNWtKze;v^JBxYnMOg\u001eEdBA?l?[3\u0011l}XZ4c_hFbCQb\u001cc[5fHP>CAEBgbw1\u0010alE|tC]}II2\u0011DS8?s\u0017JgL`R(jP>vlUsFl8\u000eEcS}<5XeB}\u0007",
         "1.\u001eJmP??@\u0011\u0013Q}mr0B_\u0003|H,uU1\"G\u0010rI\u001f\u0010w\u0015_N\r/\u0012\u001dn\u000e\u001d\nw\f_R)(V\u000fZ\u007f>\u0004WKrH,\u0013\u0016\r*K:\u0013\u001f/vq\u001a\u0010lHHHn<O/yY\u0016\u001a_)Cm\u000b$h\u001bpf*\u0004I)oo??UO,r\u001b kpvW7pEH/P+\u007f.\u0011k\u000e7<\u0010\u0012\"S*A",
         "\u0012H\u0012\u0007C\u0018\u001c]YG8\u0013KVM\u0014Q\u001frXM\u0004Uy\u0017\fYB\u0001\u0015Q\u000eXE8",
         "\u0000{W\u00165\u0010\\yK@_A\tkoZ%O\u0002x4@6\u0011\u0004w\u000b\u001ef\\\u0001\u0017",
         "%5\u007foLu*43|(ibr}\"qLr\u001a6\u007fNa?otrqc\u0012$o@o}\"\u001cK\\WO\u0005\u0006O^GQ?nU^nL\u0002&o&yHv\u00042FYV/\"@MA6\u001f'HD\u0019N\u0012e={\u0010m+\"1aRitdA{of\u0012/<yaP\u0013godE0\u0002\u0011v\u001fRo,9jm\u00171r1\r&\u0011t,%3!B6 ^`\u007fZque}yKqN",
         "\u0000=5\\1O\u0001 mE[Z\u001ch\u0017z+S\n\n'^gOM;\fb\u0011MK\u000b\u000bB\u0003|R\u0001\flkn[|eg5[vteG\u0010@s>5u7gw\u001c\bm8{\u000b hZ\u0001\u0000J\r7` yJ}\u000bc+VP\u0001)\u001fktw\u0005\u0010\u001f\u0012nbykw |Ty<L\u0011Qo|\u0011'`\u0002@\u007flK&\u0000AxU",
         "\u0003f }N\u000fUs/!#\u0015H1\u001e\u0004r\u001b6 $\u0018E\u0011\u0004~+$B\r*L\u001b!o\n8s~)^J(V\u001b8o\u0016\u001ct:;j;\u000bX;\u007fB\f\u0019Oz9\u001a\u000f\u000fOs\u001bF5/L\u0000|x\f[`#\u001bI\u001d#F3\u001ds)>x\u0004/@\"\u001fX%\u001d_+\nc9{\u001c6.|\u0007D\u001c\r\u0007s{=J\fXrB\"JO\u0004}}|\u001a\u0002\u0001\u001d/$Q\r_&2\"@\rd",
         "(/l\u001b\u0018j*pg\tue)i6\u0017\u0019W~$jAH\u0000(%l\u001e\u0016o\"r)\u001cum$g+KNp\"v+p",
         "GN\u001cV\n6\u001bK\u0012\u0007r#\u000f\u0004I++'[gr\u00024\u0017\u0012L\u0011-,'OaH$#,@QA:C,\u001bRk\u001a8wzHe\b\u0017\u0007Eac,\u0000;\u001f\u0015VX\u0011\u0002MoN\u0006\u00104AtB\u0014;\u001drTb\u0015C MINQI\u0005g\u0014b&(-zWMU2'x\u0019T6\u001e\u0016B\u0013]h\u001ev\u0019FO\u0007\u0014!\\D,QK>AS\u0012V\u0018|M(A\b\u0000;\u0018\u0013\\\u000e\u0011;#",
         "\u0018\tI\r\u001e\u001f\u0013\rSQ\"\u0002T\f4TSDX\u0012IME\u0016\u0016p]L\u001c\u000bK\rDZNE)\u0019E\u0003S\u0018T\u0000SQ\u001dz",
         "WpeTd\u0001[da\u0017\u000f\rTwj\tc?\u00040:Q2h\u0005bmQi\u0016\tndW\u000f\u0005YywU4\u0018_hwn",
         "Exe\u0001*e\u0013mj]G\u007f\u000e/]\u007fz#B;xb\u001eq|BLi-@]Ye_'URHlW|F@xhX\u0004&c|?}~Sy2YfvQf?F\u007f-{g8{r\u000eZpndD\u0006%\u00139MC.A]OY_~p@;Vy\u001eZyQIx\u000bdChY}\u001aDKBC8|'R8>T:%S?\u0007\u0001~b@x9\u0006- L\u0003jX5g\u00198w^$g\""
      };
      m = var6;
      String[] var7 = new String[100];
      var7[1] = "java/lang/Integer";
      var7[4] = "java/lang/Boolean";
      var7[8] = "java/lang/Float";
      var7[20] = "java/lang/Void";
      var7[46] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "KillEffects";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Does various things when someone dies.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "KillStreakVolume";
   }

   public static class VisibilityRule01 implements Predicate {
      private KillEffectsModule m$$Xw2ocg1QXVOLlPhpRM0IgeHkZP6nz15YBXX37glgEWLoLQ3lShhyoFxFV1HQIrnoxz5wxSqTOAafPWn5qr989XoyfrXFsfhvd;

      public VisibilityRule01(KillEffectsModule var1) {
         this.m$$Xw2ocg1QXVOLlPhpRM0IgeHkZP6nz15YBXX37glgEWLoLQ3lShhyoFxFV1HQIrnoxz5wxSqTOAafPWn5qr989XoyfrXFsfhvd = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$Xw2ocg1QXVOLlPhpRM0IgeHkZP6nz15YBXX37glgEWLoLQ3lShhyoFxFV1HQIrnoxz5wxSqTOAafPWn5qr989XoyfrXFsfhvd.m$$eTZ2afcA8yL7FpcPbcyiCMaqzKkSB1ZYwri7olY9QfwSrym9juzIqkbaGY0GgQ4rVquiPsETvBa78bCTHT42lYwZmTIyQjzh2;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private KillEffectsModule m$$2eHEQpcwskwzVoe9PH5PfpvL0xHdjGwDGASHJRPI4plxavWCezUY7YkbB11FrrlKmxdH9TrB7Hq5CoSByXUpot3CkdQ0UEshI;

      public VisibilityRule02(KillEffectsModule var1) {
         this.m$$2eHEQpcwskwzVoe9PH5PfpvL0xHdjGwDGASHJRPI4plxavWCezUY7YkbB11FrrlKmxdH9TrB7Hq5CoSByXUpot3CkdQ0UEshI = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$2eHEQpcwskwzVoe9PH5PfpvL0xHdjGwDGASHJRPI4plxavWCezUY7YkbB11FrrlKmxdH9TrB7Hq5CoSByXUpot3CkdQ0UEshI.m$$eTZ2afcA8yL7FpcPbcyiCMaqzKkSB1ZYwri7olY9QfwSrym9juzIqkbaGY0GgQ4rVquiPsETvBa78bCTHT42lYwZmTIyQjzh2;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private KillEffectsModule m$$t3FDf8lvPSR6q97YeBie4VIFX2aDIgKkyUkLxpVJwABbIFztcfoazqs6Ec7YQgGD5ymwd0BXSNAkZsz7sQAvtFNn7PE4IZgXl;

      public VisibilityRule03(KillEffectsModule var1) {
         this.m$$t3FDf8lvPSR6q97YeBie4VIFX2aDIgKkyUkLxpVJwABbIFztcfoazqs6Ec7YQgGD5ymwd0BXSNAkZsz7sQAvtFNn7PE4IZgXl = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$t3FDf8lvPSR6q97YeBie4VIFX2aDIgKkyUkLxpVJwABbIFztcfoazqs6Ec7YQgGD5ymwd0BXSNAkZsz7sQAvtFNn7PE4IZgXl.m$$eTZ2afcA8yL7FpcPbcyiCMaqzKkSB1ZYwri7olY9QfwSrym9juzIqkbaGY0GgQ4rVquiPsETvBa78bCTHT42lYwZmTIyQjzh2;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private KillEffectsModule m$$l9EsrxNvWALHKaKtqZJDssC0VeMYaMe4OdG2G6Ailv6xcPtPVX8cd9Idz6pOWTyarwt4NvK6eRWdXenUfYYdX9PTNy7xpqaPX;

      public VisibilityRule04(KillEffectsModule var1) {
         this.m$$l9EsrxNvWALHKaKtqZJDssC0VeMYaMe4OdG2G6Ailv6xcPtPVX8cd9Idz6pOWTyarwt4NvK6eRWdXenUfYYdX9PTNy7xpqaPX = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$l9EsrxNvWALHKaKtqZJDssC0VeMYaMe4OdG2G6Ailv6xcPtPVX8cd9Idz6pOWTyarwt4NvK6eRWdXenUfYYdX9PTNy7xpqaPX.m$$tABY6sbBpaQc31VXnxuXL3Yu2SdydR3MB5FmyEelzjMbrasOlT3rOcIN8SoyPuysPDyTCLdAqMueMleH0h5bbejs1m7z6hhfu;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
