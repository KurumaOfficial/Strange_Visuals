package me.mioclient;

import com.mojang.authlib.GameProfile;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.util.Window;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import org.lwjgl.glfw.GLFW;

public class MiddleClickModule extends Module {
   private static FireworksModule m$$MhYOfUr6q0EQ58Nd2HVhGUTnTus5IN1ax96GZ6yrKOLbjF7vfyUXXDRJ1wKdabXODZRKsIIlItIuExViFh9gMOmFyyywn5quc;
   private static RocketExtenderModule m$$1JoXcIdb30TGgkLJBqLvP8o5VzGxC1wUJKsqGtIDjDZVhYPwb8VCr0xqllN373T3QYBsSZnH2hK5p8vxKYrD4norA6jAg1Tp1;
   private MioType0042 m$$EsqNqagKxH3jnSPPm31RTJfflRHVxRZg3QEtbegUJAPlMIPF5Xg9NsFRtIhBmePg6CElAVrFaUsuYmLpM5wbQxXGRU0aJ0ZNT;
   private MioType0042 m$$B4x80xrvz4dFFV97YdzavFCDgAFpfoXVhvXmE134bR6AFBpc8YT9XmzPrYmGHCrciaTXO6GtcrfmIokjGSbHHINlvjFHkIvEU;
   private MioType0042 m$$WeLs6JMhqKsdbphA7dOULiS66QX0m60WBrdhRipKNQHALlIocdGb6G3qkPKsO6ODWsrudvy6M2UBlbj10UGgDRoyVERLerL8d;
   private MioType0042 m$$M6BbdUKay2rde5aU0NJ7IWEnaFvsMbqlnJmjrXyS9g3ZivF1rukxfCjbcckPdGAYIiTnCfOthdipvspzgrR1o0XFFraK0d33R;
   private boolean m$$MDWhuhk0gZPzZ8eOiaFOODW7vO9c9HTkNZwRwDLNQE85JT8EfQvUnzUGp7wytyMw4K4SaXPotSaNmhbndR5AotZHk1IeHqYMj;
   private boolean m$$ZVizdOYKSpzSacZXggsHGqf03itHOW8NZiD85EJRbiFcUJxEWULWRuMmZ5NOBtL97qvRUmFWMyW2E3sbB3TXuaFVcwU5dRtlx;
   private static int protectionSeed = -1539759605;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public MiddleClickModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      MiddleClickModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var4 = 11325847;
      boolean var3 = false;
      MiddleClickModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      if (this.m$$ZVizdOYKSpzSacZXggsHGqf03itHOW8NZiD85EJRbiFcUJxEWULWRuMmZ5NOBtL97qvRUmFWMyW2E3sbB3TXuaFVcwU5dRtlx) {
         int var3 = -881261862;
         MiddleClickModule var2 = this;
         var2.m$$P1nUt6ELuczQBK5XouracNJIZCOlDu2JcKHOsi6YWLMI6fXx4WF3HJ701zG5ASLtYlCOIJ6XlExX797sM0kB8PX0gBjdLTWWQ(var3);
         this.m$$ZVizdOYKSpzSacZXggsHGqf03itHOW8NZiD85EJRbiFcUJxEWULWRuMmZ5NOBtL97qvRUmFWMyW2E3sbB3TXuaFVcwU5dRtlx = false;
      }

      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen == null) {
         MinecraftClient var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         Window var5 = var4.getWindow();
         long var10000 = var5.getHandle();
         byte var8 = 2;
         long var6 = var10000;
         if (GLFW.glfwGetMouseButton(var6, var8) == 1
            && !this.m$$MDWhuhk0gZPzZ8eOiaFOODW7vO9c9HTkNZwRwDLNQE85JT8EfQvUnzUGp7wytyMw4K4SaXPotSaNmhbndR5AotZHk1IeHqYMj) {
            this.m$$MDWhuhk0gZPzZ8eOiaFOODW7vO9c9HTkNZwRwDLNQE85JT8EfQvUnzUGp7wytyMw4K4SaXPotSaNmhbndR5AotZHk1IeHqYMj = true;
            int var10 = -862480224;
            MiddleClickModule var9 = this;
            var9.m$$bKVwhjSMBBhDywCx71DUVN0BC6Zv8pcJATUWqR7B0ZFokrTwABd33wOePlrmoKArqAsTCoF1gv8x9YITqDSxXez2Y9B7SEIlg(var10);
         } else {
            MinecraftClient var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Window var12 = var11.getWindow();
            var10000 = var12.getHandle();
            byte var15 = 2;
            long var13 = var10000;
            if (GLFW.glfwGetMouseButton(var13, var15) == 0) {
               this.m$$MDWhuhk0gZPzZ8eOiaFOODW7vO9c9HTkNZwRwDLNQE85JT8EfQvUnzUGp7wytyMw4K4SaXPotSaNmhbndR5AotZHk1IeHqYMj = false;
            }
         }
      }
   }

   private void m$$bKVwhjSMBBhDywCx71DUVN0BC6Zv8pcJATUWqR7B0ZFokrTwABd33wOePlrmoKArqAsTCoF1gv8x9YITqDSxXez2Y9B7SEIlg(int var1) {
      HitResult var2;
      boolean var47;
      label59: {
         var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget;
         int var7 = (1221898637 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var7)) {
            FireworksModule var10000 = (FireworksModule)NativeBridge.module(FireworksModule.class);
            int var8 = (2045135016 ^ var1 << 3) + 10762530 ^ var1;
            int var11 = Integer.reverse(var8) - protectionSeed;
            boolean var10 = false;
            FireworksModule var9 = var10000;
            label49:
            if (!var9.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var10, var11)) {
               MioType0042 var12 = ((FireworksModule)NativeBridge.module(FireworksModule.class)).m$$K0YrLfrG7Hhwvzkt2XbJQzLeVkSMbTE94d92RCEp3B11YjNJkPenFT2KygWdoINHuIQnJAMKYASn0YZYOnp86IpXT5AzVt1iH;
               Boolean var13 = (Boolean)var12.getValue();
               if (var13) {
                  int var14 = (((-1190330911 ^ var1 + 22) + 18 >>> 18 | (-1190330911 ^ var1 + 22) + 18 << 14) ^ protectionSeed) - 22;
                  if (MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var14)) {
                     break label49;
                  }
               }

               var47 = false;
               break label59;
            }
         }

         var47 = true;
      }

      boolean var3 = var47;
      ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var15).isOnGround()) {
         MioType0042 var16 = this.m$$WeLs6JMhqKsdbphA7dOULiS66QX0m60WBrdhRipKNQHALlIocdGb6G3qkPKsO6ODWsrudvy6M2UBlbj10UGgDRoyVERLerL8d;
         Boolean var17 = (Boolean)var16.getValue();
         if (!var17) {
            var3 = false;
         }
      }

      if (var3) {
         MioType0042 var18 = this.m$$B4x80xrvz4dFFV97YdzavFCDgAFpfoXVhvXmE134bR6AFBpc8YT9XmzPrYmGHCrciaTXO6GtcrfmIokjGSbHHINlvjFHkIvEU;
         Boolean var19 = (Boolean)var18.getValue();
         if (var19) {
            ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((Entity)var20).isOnGround()) {
               int var23 = ((-535181339 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var1) & 0xFF);
               boolean var22 = true;
               MioType1739 var21 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
               var21.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var22, var23);
               int var24 = 902000752;
               int var10001 = (Integer.reverseBytes(var24) ^ var1 - 37) + 43 << 16;
               int var25 = 902000752;
               int var26 = (var10001 | (Integer.reverseBytes(var25) ^ var1 - 37) + 43 >>> 16) ^ -1539759564;
               int var28 = Integer.reverse(var26) - 37;
               MiddleClickModule var27 = this;
               var27.m$$P1nUt6ELuczQBK5XouracNJIZCOlDu2JcKHOsi6YWLMI6fXx4WF3HJ701zG5ASLtYlCOIJ6XlExX797sM0kB8PX0gBjdLTWWQ(var28);
               this.m$$ZVizdOYKSpzSacZXggsHGqf03itHOW8NZiD85EJRbiFcUJxEWULWRuMmZ5NOBtL97qvRUmFWMyW2E3sbB3TXuaFVcwU5dRtlx = true;
            } else {
               int var30 = (-1660254320 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
               MiddleClickModule var29 = this;
               var29.m$$P1nUt6ELuczQBK5XouracNJIZCOlDu2JcKHOsi6YWLMI6fXx4WF3HJ701zG5ASLtYlCOIJ6XlExX797sM0kB8PX0gBjdLTWWQ(var30);
            }

            return;
         }
      }

      if (var2 instanceof EntityHitResult var4) {
         EntityHitResult var31 = var4;
         if (var31.getEntity() instanceof PlayerEntity var5) {
            MioType0042 var32 = this.m$$EsqNqagKxH3jnSPPm31RTJfflRHVxRZg3QEtbegUJAPlMIPF5Xg9NsFRtIhBmePg6CElAVrFaUsuYmLpM5wbQxXGRU0aJ0ZNT;
            Boolean var33 = (Boolean)var32.getValue();
            if (var33) {
               PlayerEntity var34 = var5;
               GameProfile var35 = var34.getGameProfile();
               String var46 = var35.name();
               int var38 = (int)(-1291110429L ^ var1 >>> 8);
               String var37 = var46;
               MioType0973 var36 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               if (var36.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var37, var38)) {
                  MioType0973 var48 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                  int var39 = ((-693428704 + (protectionSeed - var1) >>> 6 | -693428704 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
                  int var42 = Integer.reverseBytes(var39) ^ protectionSeed;
                  String var41 = var46;
                  MioType0973 var40 = var48;
                  var40.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var41, var42);
               } else {
                  int var45 = ((-842227970 + var1 >>> 15 | -842227970 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
                  String var44 = var46;
                  MioType0973 var43 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                  var43.m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(var44, var45);
               }
            }
         }
      }
   }

   public void m$$P1nUt6ELuczQBK5XouracNJIZCOlDu2JcKHOsi6YWLMI6fXx4WF3HJ701zG5ASLtYlCOIJ6XlExX797sM0kB8PX0gBjdLTWWQ(int var1) {
      int var8 = ((-782838592 + var1 >>> 15 | -782838592 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      Item var7 = Items.FIREWORK_ROCKET;
      Hand var2 = MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var7, var8);
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var10 = ((PlayerEntity)var9).getInventory();
      int var3 = var10.getSelectedSlot();
      Item var11 = Items.FIREWORK_ROCKET;
      int var4 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var11);
      int var13 = (
            (((513184124 ^ protectionSeed + var1) >>> 7 | (513184124 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((513184124 ^ protectionSeed + var1) >>> 7 | (513184124 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      Item var12 = Items.FIREWORK_ROCKET;
      int var5 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var12, var13);
      if (var2 != null) {
         Hand var16 = var2;
         ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ClientPlayerInteractionManager var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
         var14.interactItem((PlayerEntity)var15, var16);
      } else if (var4 != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
         boolean var10000;
         label18: {
            if (var5 != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
               MioType0042 var17 = this.m$$M6BbdUKay2rde5aU0NJ7IWEnaFvsMbqlnJmjrXyS9g3ZivF1rukxfCjbcckPdGAYIiTnCfOthdipvspzgrR1o0XFFraK0d33R;
               Boolean var18 = (Boolean)var17.getValue();
               if (!var18) {
                  var10000 = false;
                  break label18;
               }
            }

            var10000 = true;
         }

         boolean var6 = var10000;
         boolean var22 = var6;
         int var21 = var4;
         int var20 = var5;
         MiddleClickModule var19 = this;
         var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21, var22);
         Hand var25 = Hand.MAIN_HAND;
         ClientPlayerEntity var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ClientPlayerInteractionManager var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
         var23.interactItem((PlayerEntity)var24, var25);
         RocketExtenderModule var31 = (RocketExtenderModule)NativeBridge.module(RocketExtenderModule.class);
         ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var31.m$$qRFnVZMdcGCM3ltjqTZhFh2nJNXpPlGeCFbnc92zXRB3mVjlCtfdVBFgQKIqfKIAo7EbwItBMLbNq6gz8MsZ4aFmDBTxJPbm5 = ((Entity)var26).getEntityPos();
         boolean var30 = var6;
         int var29 = var4;
         int var28 = var3;
         MiddleClickModule var27 = this;
         var27.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29, var30);
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var1, int var2, boolean var3) {
      if (var3) {
         int var5 = -213459677;
         int var4 = var2;
         MioType1253.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var4, var5);
      } else {
         int var7 = -1456070922;
         int var6 = var1;
         MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var6, var7);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "t\u00b2\u000evEC\n\u00cd\u0003;O", "m\u0090-2!\u00cb\u00e5\u00d3\u00f4\u001c\u001c\u00ac\u00ac\u00f2\u00d2g<y\u00ad\u00de8"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         3140817385086538446L,
         -845186192722748934L,
         8249433829580250710L,
         -2896227297083923658L,
         8917004372950484534L,
         4728659754817213367L,
         -6569340401638902175L,
         -3196742579110499146L,
         -3656372376684133281L,
         4548829258522419280L,
         801890734023273311L,
         -7578913755025846288L,
         -4012390443581307290L,
         -5897582549997648592L,
         8694788164408175423L,
         -3014669757710103385L,
         4983634244293574201L,
         5102098245647972731L,
         585612735700384444L,
         -2499943245075746395L,
         -1203605738780710227L,
         2438389014497614591L,
         -355953022739106454L,
         4706658659936994313L,
         5471877979449287645L,
         2958633133349818524L,
         -4469607595052691831L,
         -1664225389790066865L,
         7445342859660757542L,
         3158686263751151283L,
         1658549349643264152L,
         -1156343052852389322L,
         6066132150481235011L,
         3402303954483344249L,
         6300733752283034531L,
         -2171606245218704654L,
         7864666014647959158L,
         3490627859093634103L,
         3448778905588473797L,
         253617135198068002L,
         5443365527666084495L,
         555618345643325647L,
         -7851008688571956601L,
         -7317034592114489019L,
         4422935591539636801L,
         8557270387175414723L,
         -8525675108277415125L,
         2430415273421275499L,
         4211606933419887786L,
         -5107957657123637193L,
         -7034680765343790958L,
         9064848887034013722L,
         -316992536703139801L,
         4635862850044736320L,
         6626573023138110293L,
         1431248654907512733L,
         6363433993035221806L,
         5858260797213409536L,
         -7319813670978673798L
      };
      g = var2;
      Integer[] var3 = new Integer[59];
      h = var3;
      long[] var4 = new long[]{
         3162791544845558116L,
         4422583935526311604L,
         8108484420386626072L,
         5543756466190223671L,
         7745898356552611095L,
         1350682712215998731L,
         -8436230105893366162L,
         -3139879127429392553L
      };
      i = var4;
      Long[] var5 = new Long[8];
      j = var5;
      Object[] var6 = new Object[]{
         "\u0006,cf(F\b%$n/]E$i/(cX\"(B\u000by-\u0004\u001e|\u0010pX'\u0005e%L>'+`3k[%4EpQ\u0000\u0018\u000eq\u0007\u001bX*\td3\u001e<\u001f,q#L\u000f1\u0018o\u0011\u001b\ry\u0007H\u000fo\u0011\u007f\u000fb4\u007f\u000e\u001b\u000bA;\u001b.\u0004\u001c^p\u0019&,\u001exrh:??c\u0015\u001e\u0003y?~\u0019",
         "\u00062\u0013\u0007\u0018:\u00062\u0004[\u00145\u001cy\u0004E\u0014 \u001b\bV\u001eLa",
         int.class,
         "l\u0003\f5X:l\u0003\u001biT5vH\u001bwT q9O/\u0003",
         "X,Ky9DX,\\%5KBg\\;5^E\u0016\rcg",
         "e\u001d\u001c\r&ek\u0014[\u0005!~&\u0015\u0016D\u0003k0\bd\u0012$S^\tE\u000b#rq\u000eG\u0016\fCjOPS6?D(\u0001\u0005\u0016kb g\u0001\u0016Ma>`\u0010<e]:c/}hf\fp9+Fk?\u00075#`<2\u0005/\u00023E\u0001_\u0005>|E\u0014x\n7~G\u000eb\u0006:r>4HT\t?K@v\u000f-",
         boolean.class,
         void.class,
         "}/69R\u0006v 'v>\u0005x\"%9\u0012",
         "G>$B?\u0005G>3\u001e3\n]u3\u00003\u001fZ\u0004f_d",
         "\u0013Wm Hf\u0013Wz|Di\t\u001czbD|\u000em(8\u00108",
         "m345\u0016\u0013m3#i\u001a\u001cwx#w\u001a\tp\tq)MB",
         ";\u0016,bW@;\u0016;>[O!]; [Z&,i~\f\u0010",
         "S`skhCS`d7dLI+d)dYNZ6s3\u001b",
         "!$0#g\u000e/-w+`\u0015b,:j>6\u0002\u001bj\u0014=\u0000\t+'9=X~sv%B\u001b&1J\u0000X\u000e\u007f\u0004V\tF\u0011>&m\u0000}\b5\fR-g,\u00161u;T\u000ft).=:\t\b-,\u001fo48\u0015XzO\n\u0003\"z>HS\u0016\u0012F\u000bV1\u0005\u0019'\bG*\u0003y()\u007f\u0019!.y\u0007j",
         "\u0019$N\u001ff1\u0012+_P\u0007?\u0019 [\n",
         "<m\u0000\n6I2dG\u00021R\u007fe\nC\u001cj\u0005N_Sgq3BF\u0012lE\u0019Xl7\u0007` NWU-pfxI,\u0015\u00177]V0\u0011J(9C\u000b\u000bs\u0000Ki+3\u007f\u000bp\u001a\u0004,\u00167qW1;m\u0007^Z\u0014la(}h-\u0016Q'lE7\bU\u001fBJ\u0003,o\u001diZT\u0007J4]VWn",
         "X2kZV[V;,RQ@\u001b:a\u0013f\u0002ln\u0006p\t\u0002W\u0003tu\t\u0007S:\u000fRRY}\u00045[u~~6*_\u0006lY0$\u0003uy\u0005&\u000fx]XE%.am\u007fX\r5CPe|\u00031\u007f]UC\u001d\u0014eEWD \u0000dVdV\u0003\rei\u0004_c\u0006b\n\u0007@\u0014vMGv\u0000c\u0000M~",
         "CRu,E\u0018H]dc8\u0000[Zm*",
         "@)\n;\u001a?@)\u001dg\u00160Zb\u001dy\u0016%]\u0013M,A`",
         "lV\u0002F)[lV\u0015\u001a%Tv\u001d\u0015\u0004%AqlGZ}\u0005",
         "B\bk%\u0007\u001dL\u0001,-\u0000\u0006\u0001\u0000al_C\\+t\u001b\u0006\u000b[]wp\u000fFN?7.\u0016\"L\u001b\u0006\u0005%\u0000D\\-\u001b\u0003!A\b\u0011$\u0005\u0016y4\u0017:\u0001\u0002U\u001e1=$Fn\u0005}!\r>U&t\u0011<#W+(\"=<~[4\u0004\r\u0017w\u000e\u0006y^\u001fX\u0000\u0001\u007f<Jx8\u0004\r_\n\u001b!!.]",
         "(`9i\u001b7!n: X9>{<+\u001f:eH5*\u0013\b9`2.\u001a=",
         ">>\u0003-?\u000051\u0012bX\u0002 :\u0012)c",
         "xI\u0001s$\\v@F{#G;A\u000b:4wq\u0014Ax+\u0004M\u001a\u001aI#{QgbX#zmZ{.xf-zL/$_@m\u001f|\u000bPeMeZ)JT`f_\u000eG!fZy?Qw\u0019\\R\fi'VNv\u0002[AZhL\u001cKtD}v{[\u007fO\u0016\\\u001b\u0006w`|U=]t\u0014yp\t",
         "K\u0013>EHEE\u001ayMO^\b\u001b4\fdiQ3uDj\u001ci\u001bU\u001bMmI\u0012ANo\u0012\u00101tCX{TAg\\\u0014DD\u0005x~hoh\u0010vocedAeBce~2wB@yU\u0017Do`}c\u0001y\u0010lcw\u0014{ik\u001d\u0014\u0011x~\u0017sR&ZDFL\u0012#'emOrOUe`",
         long.class,
         "A\b\u0014Q4\u0014O\u0001SY3\u000f\u0002\u0000\u001e\u0018\u001c+\u001f\\xz5\u0019~Utym\u0018B:CT3HYTNp\n\u0018`\u0001Xn9\u0017\u0019\u0005q\n'5B\u0001^Di/o\u0002XNhMg\u0002BX3\u0010d tn3\u000e\u0014XK[\u0017NO&\rlhK]>\rv\u001e\u000b\u0014,U}\u000f\bt\u0019W\u007f8O\u001b\u0001\u0002j\u0005",
         "#**\u0017jU#*=KfZ9a=UfO>\u0010o\t3\r",
         "\u000b:\"\u007fv\t\u000b:5#z\u0006\u0011q5=z\u0013\u0016\u0000e`+",
         "KK,x\u0018BN^'x\u0013YBNe\u00118ss",
         "\u000f BH/xU(B!*=\u0012?HF3]f\u0000Kc\u0017kc\u0003g\u001brHd:P\u007f>HR:x~ {R\u0019{_s}t$pk\u001fj^~hY$~p*]]1S^ @\u001c5WBx\u0002\\umf\u007ffY\u0002iE\u007fve4{B TO\u0005UW\u0018\u0003d\u001e,\u0001(BL!`s\u00179\u0018pl\u0006!\u0001C \u007fBE\u0003\u0018wl\u0004\"\u0002H~w>",
         "*\u0019P\u001d`\u0012*C\n\u000e\r\u0007}\u0003\u000e\u001ba5/DWL<b+A\u0011\u0000s\u0012a\u001f\u001e\u0000\r",
         "2{U\u0000\b, vV\u0017spt0\u001a\u001c\u0003_c~D\u001c:HgX_\f\u001fTarW\u001f\n_%!u\u001a\u0014xcQL\u00061t9uF\u0001\u0015\u007f9\u007fg]5O\u0015|kW\tVdu]\t=_8fb#-s\t\\E\u001c\b$*wa\u0001\u000f/\u0002NL>(w'[H::M\tdn\"\u0018)9zdfI,`a\u001d\u0001H|iz'Z\u001dt;zIY\u0016%3\u001c",
         "E5-\u0006\t\u0001\u0012=?\u000e8\u0016Ra\u001c\u000e^.\u0002s\tsE\u0018\f\u0014\u000et\u0005#\u00190>^S5<\f\u0016|\u007f\u001720~uS0>\n?V\u0006\"!\t\u0001v\u0006\u001d.=xhvH>\u000f{\u000f\u0001\u00011p\rl|\u000f/)\u000fpy1@\u001d zH#A|{L}K\u001d\u0007tohK\u0011\u0007&[|/!\u0012\u001d7\u0002JF0~P\u0003\u001aO+D\n\u0006\u000b\u001f+(]^M\u000fM",
         "\u0002c\u0002\u001440\u001e<^\u000fY8\u0003z\u0001\u00185\nW9^Oc]\u0002t\u0005\u00160`_|\u0011\u0001Y",
         "-}byz-(y7<C\u0000\tcZP\"9\"x6[~k3[TE|\u000b\u0014|oz&jp[ls2j\u0014[1a\n\t<E[<<\u000b\u0004Vbj>6\u000f%a=\r?\u0003|D{\u000f(\u0014tV]\u001b)\u0012K:K\u00077\r$i{1<qXl\\\u0013\u0014#\"ZZ\u00039\u0007\\{8\u0003\"-WK\u0001\"k=tqg-3\"d\u000b;zj0!l:*c+\u001b",
         "_HJ\\Kv\rSV@{j\fRGV\u0017X[\u001f\u001e\u0000{0\\HE\u000f\u0001w\u000e\\\u00171K?\u0000WCMDh\u000eA'\u0001\u001b5]K]^Dj\u0010.",
         "\u000b[\u0003Y(f\u000bI\u0011QN}M\t-\u0005)f\u0019n\u0001X\u0005f\u0018\u00199/\u000eJ8O75?b\n{I:!\u007f]yNS3A-B4'5W\u0003\u001c\u0001V\u001c|\u001b\u001d='qt,a\u0016\u0017.q,\u001f\r2\u0007 ^fH\u0007\rU\"o\u000b\u0003r!\u001eJ\tS\u000et\u0002NL#(CQ\u0019*-\raQYIh%x\u0013OKX1!\u001eNsRw \u001c\u001f\u0014S')\u0007%O\u0006/{\u0007KL\r~sa",
         "#I;\u0013[\u001fyA;z^Z>\\}#{JV\u0017 \u001cV\u0007#U-#T*hN\u001f=J\u001aPj\u0003\u0005x=Jn\u0001\u0015f\u0007\"t\u0001<{:jNy+\u007fNH\u0013\u0019\u000ba\u0017na\u0012\u0013\u0001'ki\u001bKy*)\u001c$BZ\u0013n\u0010>\u0000^L(`$=Q*c\u001d&3g++N;\u0017\u0007:]W@C\u0004\u000b*Hx\u0018T\u0018n,zC\u0003\u000b(K{\u0013\n\u0010\u0012\u0016yBFLu\u0017)K]v",
         "\u000fFy\rI_\u0007^h\u0012#\u0005\u0000Ez\u0011O7Q\u0005+N#\u0001TIu\fE\u000e\fVev",
         "5+\u001f\u0010Z\u0014b#\r\u0018k\u0003\"\u007f\u001cb5\u0019n1-d!,n\u001f\u0007^ \u00161j:|5 6\u0019=\u001f9\u0018>+\u001dc\":S\f\u000f{T,6\u00018F\b\u001cR,?k\u0007]5,1L3\u0002t6\u0011b\"\u001cw\u001a\r} \u0001@j\u0019_[\u0016?\u00027}\u0012*U#&L\u0019\\_b<\u001e0+O7\u0019!Q_6.LFP\u000f?5v\u001cU\u001eo5\u001aK\rX\u007fS",
         "X#\t\nK_J\"\u0001\u0019sFZg\u000b\r\bQ7#_O\u000e\u0006P\"\u000fF\u0015<\r ^\nI[\fpW\u0011s",
         "\u0016\r\u0013!_\u001cL\u0005\u0013HZY\u000b\u0001(3\u0004(z\t&\u0001M>X\u0015\nxz\u0014X482t\ny\u0014\f,XDj*12z\u0012\u0019YW\tZ(@\n/sd-z\u0015\fwn\u0011Z\b\u001a\u0007GH\u0017,R7v\t\\\u0012(\u0003pI|\u0010\u0017\u0006G\u001bM\r\n\u0006}1d$4*qD[0X+M$}Xhq\u0000\b\u001f\fP*P\u001b[hRq\u0007\b\u001d\u000fS!\u000e\u0013'XX)F\u0011[W\u000f'Pu",
         "\u0019u\u00013Tw\u0015i\u001bkk\u007f\u0017n\u001ee\u0007M@(@2P\u001a\u0018m\u001dy\u0001%\u0010u\ffk",
         "p\u0012U.BG7@A||X\"SS+\u0010jp\u0014\bp|S&\u0012Aq@G+T\u000bL",
         "0\"\u000b&\u0016^!o\u0017{|C71\u0010\u0004\u0011P\u00168\u00120\u0011f.#\u0013,\u001a,2f\u001f$\u0006J=>\u00004|\u0016jg\u0012q\u001b\u0017:n\tKF\u0015k\"U,GEb9o",
         "\u001bT_TEK\u0017F\u0002\u0002&\u0011W\u0011[\u0015@\u0014\u001dqX\u000bv,8}Y\u0013\u007fN$|Q[h+KAU\u0011t\u0010D}F!i5\u0004~d7a8\"WU\fZ1*dV;\u0017\u000f+yu.l2\u001ftc\u0013a4&\u007fY)GK\u0001]g3\u001fE\u001aa~)O\u0006\u0005ba!e2\u0019\u0004vTw\rKaDk\u001a\u001a\u001a^^\u0005\u0019\u0011KV8Q\u001fL\u0006\u0007_POE\u001d=\u0005U^\u0015\u001dQR\r\u0018\u0005{",
         "\u000eW*\u0011:\n\u000e\rp\u0002W\u001fYMt\u0017;-\u000f\b)Lgz\u0005\u000bl\fg\u001dF\r\u007fNW",
         "s[\u0017X\r\\)S\u00171\b\u0019n\u000f\fh\u001ct'X3\u000fTN-p\u0012U#\u000e\u001fY*}QQ2G]]\njxZ*^\u0013\f/`\u000f@\u0003i3B\u000ec\u0003v\u0005\u00016|\u000eT8a\u000e\r\u0017\\\u0003T\u0000]Si0\u0007>P\u0011K\u0005E\u0003l3K(XS~5\u0005/f1K<j b\u0014j\f{r]l\u000bT\r?\u0004\u000b\n\u0004\u0004$>V\bUHxYWX\\SB\u0003RI\fS.T\n\u000f\u001c5",
         "\u0015\u00162i\u0012)\u0019\u001er5k#I\u0018\u00138\u000f1Id'iP.^\u0000|1S>$",
         "$\u000b{&mD$\u0019i.\u000b_bYm[B@6IJQkP$9fF5\u0001\u001c8L+OG7-:FISs\u00150lkgt76~Ez\u0010Llkve.\u0012prW\u0000\u0000\u000fw/4[\u0004\u001bvIF\u000b\u001f?5pOw\u0010:O&5v*\u0005H\\ME\u000f?oNpk\u007f\u0005tn{@\u0015EF\u0017`Z<\u001f3't\u00031\u001e\u000b-2\u00023Ol,b\u000b(u6)s[(\u0019aq5KN",
         "#52f\n@14:u2Y!q0aIN\u0006~!vI#v6ef\bDwfl}2\u0019u7 !U\u0018%>;\u001b",
         "\u0011\u001f7\u001ettF\u0017%\u0016Ec\u0006K\u0002o\u0014mxZ8s#gJ\u00047O${d6\u0007J\t|v\tbB8<f,\u0007S\t`R\u000e&P\fME\"'\u0014$zW5fR|yA5op Ca6\u001c\u0017\u001ez\u0015\u001a?p/km</v\u0015_p\u0002\u0018D&TQ\"9v9]D\u0019%\u0010z@`\u0006\u001b/\u007f?\u0012\u001adH~o\u001b\u0001^\u0015|>W]9\u0014,7LgbA$eL\taJum*Z`W$`F\r8\u00114\u0006",
         "mR%\\IEoP?CpI7S I\u0019E\u000e] Y\u001d#lZ%G\u0016MoQtOp",
         "Tl=|S}\u0006xl#j|[|\u001e<\u0003xP\u0000n(\u000bdPnm#Zl6:k~\u0017=Q;;w\f\u0007\u000b>*'\fk\\fl7j",
         "\u001f$\u0005/\u0006&\u001f6\u0017'`=YvIyQ\u0016\bf\u001aT\u0007'1\u0018\u0015]#\u0007)77yZ\u00177f\b}\rf\bj\u0012{!\u0012.\u00186q\u0006\u0015.\u000b\bn&)\n+\u0019S\n\u0019H?\u0017P\u001d8\u0014\u0014>@\u000b#\u0007\u0000\u001eg'\bD\u0004\u0014^9\u0017D?:/=\u001c\u001a&\u0018F*\u0000\u0017d1p\u001f\u0011-\u0013\f\u001e\u000b8\u00070M.\u001fa\n1u$Y`\b`\u0012%\ti\u0013ZIp\u0001;\u00134J{P3u",
         "l,-s\u0016J?<pv&M-~\u0018E|Pm\u0010tmaB\\\u0014\nXzJM//xjM?.0uzm~\u00171Wv\u0014Q\u0015wh\u001aFN+qodx02\fIosF\u000fvZ^\u0011m#\u0012TFg]/02|sQ\u0013\u0002MXYY\u0018xd\u0016a>\u0014.SHfX\u001e+fyq\\\u0014\u0002\n\u001aF`1.d\u0019M19H0\u001f\u0010|h/1O\u0019gRtdGKg<wo\u0016C\u0001",
         ")}\u007f\u0006\u0017e=p9L*?.q/tA95~zDU`8\u007fB",
         "PA)^rxUE|\u001bKaKB\u001d[\u0014AM\u001b\u0018l\u0017^sN'k%[aZ._\u0017Kl{!z9^Y`\u001a~\b_\th%\u0017'd}M9x)g\u000f@{g\u0014X\b`\u007fl\u0016dT\u001f+`%WkK|~v|zY>Tr;~L\u0004k/HJZ\u001fT'mq|\u000ek1}KC2&!?\u000bE:Bzg\bU@\u001bu\u007fQA,L-9A'",
         "Wiwp\b\b\u0014od28\n\u000b/okT8Xl27\u0002o\\j7q\u0002\b]:>j8",
         ";uB\fOt)xA\u001b4(}>m\u000b\u000f#\u0017S\t4\n,\b+w/xq,Tw#Vu`p\nRRp\u0003~\u000f\u0001f(\bLA\u0007m0k.}\u0006S\n=)I\bZ\u0002\u0017XL\u0000]\t<bi:q\u0017\t.\b\u0018I)8UW4R<3bJ5P2=U}2T\u0012.K}[^\u0003jb\bj\u000etio\n\r\u000f$`t0VZ,2t^UQ}:\u0012",
         ";#=3*n;yg G{l9c5+I;y3hw\u001e=+b1!p> 39G",
         "Csp.-H\u0019{pG(\r^x6\u00073P.+t\u0005#AKgj\u001b\u0004X\u001boMw0d>}s\u001e\u000eo\u001eZ6\u0018sc\u000f}v|\u0001qM(ry\u0016Z/tM\u0001/}1\\j\u0006\u0015\u001a\u0012sE}\f{)o7\u007f\u0006\u00192Md\u0018,m.ru\nsa\u0018Ip%.Y\ftI\u0019&\u0010\u0010w\u000b}t\u0019\u000f,l|$\u0010\u0014\u00161~u\\Hq0.|Gr+5?,G\u001e|my<!"
      };
      m = var6;
      String[] var7 = new String[64];
      var7[2] = "java/lang/Integer";
      var7[6] = "java/lang/Boolean";
      var7[7] = "java/lang/Void";
      var7[26] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "MiddleClick";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Middle click actions.";
   }
}
