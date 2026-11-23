package me.mioclient;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1816;
import me.mioclient.mixin.MioContract1964;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.CollisionView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class FastFallModule extends Module {
   private static SpeedModule m$$ijsCfBEYNczwcqi39MWaoRnKEhMbpoDP6x4TyQhVWXAOn2vb2ItvEP4yP2jAD9I9sllXgVsG4cFwQLeuEBbgc2nmsbuoSTiBo;
   private static HoleSnapModule m$$A2H0SDXUnnsZDj239mj4OuIz5KPCiAE4VjP5L6BVrHKDyBqkQGP0vn7Xccbm5LNOzPDRyJ8QhnG7fVY1qhCFWrxiF0drmeCGj;
   private static AntiCheatModule m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn;
   private static PhaseModule m$$4S766ilZbD1xvlBi9a0iVlGuoax5Ta4PVN1UcQJPtWjq99QCkyEPGZgc4FdpG6XDiLMDT0F79t9ezL9RUC9zkkwJIIMv3G0nC;
   private MioType0042 m$$5xfUNEIr5YdbyivFjCZmI5RW4RfxjiJQ9zObHPAqxeje8qLNf1uoLeVas9oQnV2DjLvkSt2CWSSzN2jcaWfvRadm41uEBukU7;
   private MioType0042 m$$05oHlg8nx0A5KVzQXM4bLkydQnZSedkwr352EgYG1IYwLyrXFjuLKVjtUkq36mvWeditYyeR83wWbycf9uirfajPo053gkzNo;
   private MioType0042 m$$3cw9OfW8ExzgUVbmxwng37tFB0LV4xFxGuDvHKagLAg1SfZA0bAJ5w7guJGmx6ibmgM1DhMC8uPulkIk11tCTnTdabOsU5e5O;
   private MioType0042 m$$ZFbxtJYihXo3lR8zu12Usuq7RRlqEDoq3xznYp7fwjcSHWdtPe1zvxTbGX2Bm8E1OIYsEGuEi9uxQ8jWeW6Lv6Vlm7XZnyY5S;
   private MioType0042 m$$BikClCanJqqbUAVIe1MOFJkMKLXruClDr76Hzrgufb1hISklb0OdxjoXX6J0swKaZck852fnxL6dVhfS9mG4rKY8OXY5jtuRp;
   private MioType0042 m$$VOOgCLrA5JCJ49XYy8YT04sQ7gGKJKVwfGI08trMX7C7gApq30Rxg0sp2eoquWLOdbSd3pAPZstm4xcrw9PaV9x9PtLqTzY29;
   public boolean m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT;
   private boolean m$$ndJ14wlplp8RthiWlHn2WIGvAKry3jw7enbIvgiBv5eDAtrpGslZDqBkLjBVB5FR9vZc4AzW2z0JntiaaH55R92xlZH6gVxiM;
   private boolean m$$6WmrfRJhAHy0bASoaT1OqlI3WJcJMqUXcWFlJSVFTL6RXkvATSQK6rROGYExwbFjupBbXeToOqPGBp7TCIOnB24vvDjplpDnh;
   private boolean m$$HT0ROLsYQ5ALpnpdxOpxlWPSUNXvMfphtl2qGHjdjn7MhrFjrVmCpw5JdS5APmVyjUNYJ3tcABrbN9izMgBb9zm8aAVYLWwjN;
   private boolean m$$a1ATGyJQ4nUpu9TD25Qxp5SwqpzyQJd9c8l48wx4n7rzz4aQMQNCIifVm4fj6TQLP3Aj5MhxNBve3W7jOZAS76KQvD6SUDw0l;
   private boolean m$$W5NxwPQV5ZyRmEwqkk3j1NxD1568HoZ5lqeNQE2QiM4sZV6lJnr3lbfNGQy1RP7JYqxDx0Wo8NtsiwjmAZFpPdUk5RsWW09wo;
   private boolean m$$IM3YviDmLgvnqcHz9vqCuLT8U9KgZUrYbUO6BRmUyxEpgVtXvEhCH1BRJ9vcpC5xU8zqtwgOtxlInZr3oVULZaL6n4j2IlbMH;
   private double m$$HLlEkZ9RiLGHCtebmcDiewzIv1kAWSiFNKzlOoVSqlKsTdqWsq1X27xpk5bYDpSxa0biObi7BilG8Pb7FYbRL2age6Z43QXYj;
   private double m$$XtIiMrfCicsZB2YRxXOintKZ1MUPsRaJY27Rjr5V4p3tks6kA5oiYK5JXzLC6efFziVGQlUMV2h3yKzOx5g4dkjwSgQ4jEwfL;
   private final MioType0557 m$$OLBBdgmwfsh1snIgpBO4okKUQTufHcATxRYoeA4fzaO2Wv8bCWq03qSIZyuCtPeC1diZ9FDtBgIknlPPPmfuBiCMyWALOU35b;
   private static int protectionSeed = -766247441;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public FastFallModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT, recoveredText$2());
      FastFallModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$OLBBdgmwfsh1snIgpBO4okKUQTufHcATxRYoeA4fzaO2Wv8bCWq03qSIZyuCtPeC1diZ9FDtBgIknlPPPmfuBiCMyWALOU35b = new MioType0557();
   }

   @Override
   public void onToggle() {
      this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT = false;
      this.m$$W5NxwPQV5ZyRmEwqkk3j1NxD1568HoZ5lqeNQE2QiM4sZV6lJnr3lbfNGQy1RP7JYqxDx0Wo8NtsiwjmAZFpPdUk5RsWW09wo = false;
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      MioType0042 var2 = this.m$$VOOgCLrA5JCJ49XYy8YT04sQ7gGKJKVwfGI08trMX7C7gApq30Rxg0sp2eoquWLOdbSd3pAPZstm4xcrw9PaV9x9PtLqTzY29;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var5 = -130419953;
         MioType1494 var4 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
         if (var4.m$$e5aD5lPFjoiq4WB5STjPMHgHaYPTo0uXm0vU5KrnkwtPn8ux5MG9Ia4zjM6vRJjZcg61gDVFg5kMSBzs3VPOHA6pHGBNfVKEO(var5)
            && this.m$$W5NxwPQV5ZyRmEwqkk3j1NxD1568HoZ5lqeNQE2QiM4sZV6lJnr3lbfNGQy1RP7JYqxDx0Wo8NtsiwjmAZFpPdUk5RsWW09wo) {
            FastFallModule var6 = this;
            var6.disable();
            return;
         }
      }

      int var8 = -235693413;
      FastFallModule var7 = this;
      label54:
      if (var7.m$$iGyd10BTL4JK9IQ7eziGklMBPkpJcf0FwGLsKUcDdlslQV6pTqWINX01bJsz4tUZrbYmi6VyMOnLrdyP9NhUrKFQJ76hijBzZ(var8)) {
         if (!this.m$$HT0ROLsYQ5ALpnpdxOpxlWPSUNXvMfphtl2qGHjdjn7MhrFjrVmCpw5JdS5APmVyjUNYJ3tcABrbN9izMgBb9zm8aAVYLWwjN) {
            MioType0042 var9 = this.m$$BikClCanJqqbUAVIe1MOFJkMKLXruClDr76Hzrgufb1hISklb0OdxjoXX6J0swKaZck852fnxL6dVhfS9mG4rKY8OXY5jtuRp;
            Boolean var10 = (Boolean)var9.getValue();
            if (var10) {
               break label54;
            }
         }

         ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((Entity)var13).isOnGround()) {
            int var17 = -1642444778;
            long var15 = 500L;
            MioType0557 var14 = this.m$$OLBBdgmwfsh1snIgpBO4okKUQTufHcATxRYoeA4fzaO2Wv8bCWq03qSIZyuCtPeC1diZ9FDtBgIknlPPPmfuBiCMyWALOU35b;
            if (var14.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var15, var17)) {
               this.m$$6WmrfRJhAHy0bASoaT1OqlI3WJcJMqUXcWFlJSVFTL6RXkvATSQK6rROGYExwbFjupBbXeToOqPGBp7TCIOnB24vvDjplpDnh = !this.m$$6WmrfRJhAHy0bASoaT1OqlI3WJcJMqUXcWFlJSVFTL6RXkvATSQK6rROGYExwbFjupBbXeToOqPGBp7TCIOnB24vvDjplpDnh;
               int var19 = -1036018400;
               MioType0557 var18 = this.m$$OLBBdgmwfsh1snIgpBO4okKUQTufHcATxRYoeA4fzaO2Wv8bCWq03qSIZyuCtPeC1diZ9FDtBgIknlPPPmfuBiCMyWALOU35b;
               var18.reset(var19);
            }

            ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((Entity)var20).getVelocity().y < 0.0
               && this.m$$ndJ14wlplp8RthiWlHn2WIGvAKry3jw7enbIvgiBv5eDAtrpGslZDqBkLjBVB5FR9vZc4AzW2z0JntiaaH55R92xlZH6gVxiM
               && this.m$$6WmrfRJhAHy0bASoaT1OqlI3WJcJMqUXcWFlJSVFTL6RXkvATSQK6rROGYExwbFjupBbXeToOqPGBp7TCIOnB24vvDjplpDnh) {
               int var21 = 1073741824;
               float var24 = 2.0F;
               FastFallModule var23 = this;
               MioType1530.MioType1531 var22 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
               var22.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23, var24);
               this.m$$W5NxwPQV5ZyRmEwqkk3j1NxD1568HoZ5lqeNQE2QiM4sZV6lJnr3lbfNGQy1RP7JYqxDx0Wo8NtsiwjmAZFpPdUk5RsWW09wo = true;
            } else {
               int var26 = 700204222;
               FastFallModule var25 = this;
               var25.m$$e7copkSBAyXKE91DhVDr6YPRk2P3F3ZhBA3B5AIuI4nIG1PniycO7kBY9jnetzIBvk6ADBONrDnOSZY3K81SMnzKH8JotmWn2(var26);
            }
         } else {
            this.m$$ndJ14wlplp8RthiWlHn2WIGvAKry3jw7enbIvgiBv5eDAtrpGslZDqBkLjBVB5FR9vZc4AzW2z0JntiaaH55R92xlZH6gVxiM = true;
            FastFallModule var28 = this;
            MioType1530.MioType1531 var27 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
            var27.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var28);
            int var30 = -983183308;
            MioType1463 var29 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
            if (var29.m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO(var30) > 3) {
               int var32 = -1036018400;
               MioType0557 var31 = this.m$$OLBBdgmwfsh1snIgpBO4okKUQTufHcATxRYoeA4fzaO2Wv8bCWq03qSIZyuCtPeC1diZ9FDtBgIknlPPPmfuBiCMyWALOU35b;
               var31.reset(var32);
               this.m$$6WmrfRJhAHy0bASoaT1OqlI3WJcJMqUXcWFlJSVFTL6RXkvATSQK6rROGYExwbFjupBbXeToOqPGBp7TCIOnB24vvDjplpDnh = true;
            }
         }

         return;
      }

      int var12 = 700204222;
      FastFallModule var11 = this;
      var11.m$$e7copkSBAyXKE91DhVDr6YPRk2P3F3ZhBA3B5AIuI4nIG1PniycO7kBY9jnetzIBvk6ADBONrDnOSZY3K81SMnzKH8JotmWn2(var12);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      boolean var105;
      label98: {
         int var14 = -1661869041;
         label88:
         if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var14)) {
            HoleSnapModule var15 = (HoleSnapModule)NativeBridge.module(HoleSnapModule.class);
            if (var15.isToggled()) {
               HoleSnapModule var10000 = (HoleSnapModule)NativeBridge.module(HoleSnapModule.class);
               int var17 = 1098359757;
               HoleSnapModule var16 = var10000;
               if (var16.m$$q93G2NeivRN2txoZXFaCAVsCREIr1dcFWJGbpVQlDbhQUvLyEAwL6hQgRFHFY985DqON8br0iVHVvFTCUwq52Qnar1pccmH0z(var17) != null) {
                  break label88;
               }
            }

            var105 = false;
            break label98;
         }

         var105 = true;
      }

      boolean var2 = var105;
      if (!this.m$$HT0ROLsYQ5ALpnpdxOpxlWPSUNXvMfphtl2qGHjdjn7MhrFjrVmCpw5JdS5APmVyjUNYJ3tcABrbN9izMgBb9zm8aAVYLWwjN) {
         MioType0042 var18 = this.m$$BikClCanJqqbUAVIe1MOFJkMKLXruClDr76Hzrgufb1hISklb0OdxjoXX6J0swKaZck852fnxL6dVhfS9mG4rKY8OXY5jtuRp;
         Boolean var19 = (Boolean)var18.getValue();
         if (var19) {
            return;
         }
      }

      if (var2) {
         if (this.m$$IM3YviDmLgvnqcHz9vqCuLT8U9KgZUrYbUO6BRmUyxEpgVtXvEhCH1BRJ9vcpC5xU8zqtwgOtxlInZr3oVULZaL6n4j2IlbMH) {
            this.m$$IM3YviDmLgvnqcHz9vqCuLT8U9KgZUrYbUO6BRmUyxEpgVtXvEhCH1BRJ9vcpC5xU8zqtwgOtxlInZr3oVULZaL6n4j2IlbMH = false;
         } else {
            this.m$$a1ATGyJQ4nUpu9TD25Qxp5SwqpzyQJd9c8l48wx4n7rzz4aQMQNCIifVm4fj6TQLP3Aj5MhxNBve3W7jOZAS76KQvD6SUDw0l = false;
            if (((MioContract1816)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player).lastOnGround()) {
               ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var21 = ((Entity)var20).getVelocity();
               if (var21.getY() <= 0.0) {
                  int var23 = 704846165;
                  FastFallModule var22 = this;
                  if (var22.m$$gqUITOAAVio9GxiVycnQff5PmNgVLM2F9AS1VdYiLDzf6PZkJ4e77Ha4jnKopdIEyXmdqIkbIGqtBWpCSpHxwW4cOqVjnz3MK(var23)) {
                     int var25 = 1406624166;
                     FastFallModule var24 = this;
                     if (!var24.m$$MiGVIUrNkl2vZv4ATB3XODuMsxk6VIk9WwBmiVteqAcf5pssg0WBbRlr82F2zSw1ceUJxZ0iIq5P3N8OQQK4P2PbIYgwbpxIt(var25)) {
                        ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        double var3 = ((Entity)var26).getY();
                        ClientPlayerEntity var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        Box var106 = ((Entity)var27).getBoundingBox();
                        MioType0042 var28 = this.m$$05oHlg8nx0A5KVzQXM4bLkydQnZSedkwr352EgYG1IYwLyrXFjuLKVjtUkq36mvWeditYyeR83wWbycf9uirfajPo053gkzNo;
                        Float var29 = (Float)var28.getValue();
                        double var10002 = -var29;
                        double var35 = 0.0;
                        double var33 = var10002;
                        double var31 = 0.0;
                        Box var30 = var106;
                        Box var107 = var30.stretch(var31, var33, var35);
                        double var38 = var3;
                        Box var37 = var107;
                        Box var5 = var37.withMaxY(var38);
                        Box var42 = var5;
                        ClientPlayerEntity var41 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        ClientWorld var40 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                        if (((CollisionView)var40).isSpaceEmpty((Entity)var41, var42)) {
                           Box var44 = var5;
                           ClientWorld var43 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                           if (!((WorldView)var43).containsFluid(var44)) {
                              return;
                           }
                        }

                        Box var47 = var5;
                        ClientPlayerEntity var46 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        ClientWorld var45 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                        Iterable var6 = ((CollisionView)var45).getBlockCollisions((Entity)var46, var47);
                        ClientWorld var48 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                        double var49 = ((WorldView)var48).getBottomY();
                        AtomicReference var7 = new AtomicReference<>(var49);
                        Consumer<VoxelShape> lambdaLocal52 = var1x -> {
                           AtomicReference var2x = var7;
                           Double var3x = (Double)var2x.get();
                           double var10001x = var3x;
                           Axis var5x = Axis.Y;
                           VoxelShape var4 = var1x;
                           double var8x = var4.getMax(var5x);
                           double var6x = var10001x;
                           double var10x = Math.max(var6x, var8x);
                           Double var13x = var10x;
                           AtomicReference var12x = var7;
                           var12x.set(var13x);
                        };
                        Iterable var51 = var6;
                        var51.forEach(lambdaLocal52);
                        AtomicReference var53 = var7;
                        Double var54 = (Double)var53.get();
                        double var108 = var54;
                        ClientPlayerEntity var55 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        if (var108 < ((Entity)var55).getY()) {
                           double var8;
                           Vec3d var10;
                           label67: {
                              AtomicReference var56 = var7;
                              Double var57 = (Double)var56.get();
                              var8 = var57;
                              ClientPlayerEntity var58 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              var10 = ((Entity)var58).getVelocity();
                              ClientPlayerEntity var59 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              double var109 = ((Entity)var59).getX();
                              ClientPlayerEntity var60 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              double var65 = ((Entity)var60).getZ();
                              double var63 = var8;
                              double var61 = var109;
                              BlockPos var11 = BlockPos.ofFloored(var61, var63, var65);
                              ClientWorld var110 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                              Vec3i var68 = new Vec3i((int)var10.x, -1, (int)var10.z);
                              BlockPos var67 = var11;
                              BlockPos var70 = var67.add(var68);
                              ClientWorld var69 = var110;
                              if (!((WorldView)var69).isAir(var70)) {
                                 int var72 = -1860666407;
                                 MioType0431 var71 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
                                 MioType0557 var111 = var71.m$$3JrNI5SZeKtLNrBtrdT3k80JV2lH2kawqevfDDytcvlx5WqAig1Au7CTVzFS1e0A6RoQt6txtW5iMgIBEqExe0yYE5hK2hxrW(
                                    var72
                                 );
                                 int var76 = -1642444778;
                                 long var74 = 25L;
                                 MioType0557 var73 = var111;
                                 if (var73.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var74, var76)) {
                                    MioType0042 var77 = this.m$$5xfUNEIr5YdbyivFjCZmI5RW4RfxjiJQ9zObHPAqxeje8qLNf1uoLeVas9oQnV2DjLvkSt2CWSSzN2jcaWfvRadm41uEBukU7;
                                    if (var77.getValue() != FastFallModule.MioEnum1382.PLAIN) {
                                       var105 = false;
                                       break label67;
                                    }
                                 }
                              }

                              var105 = true;
                           }

                           boolean var12 = var105;
                           ClientPlayerEntity var78 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           double var113 = ((Entity)var78).getY() - var8;
                           long var79 = 4611686018427387904L;
                           if (var113 > 2.0 || var12) {
                              ClientPlayerEntity var81 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              double var114 = ((Entity)var81).getY();
                              long var82 = 4611686018427387904L;
                              var8 = var114 - 2.0;
                              this.m$$a1ATGyJQ4nUpu9TD25Qxp5SwqpzyQJd9c8l48wx4n7rzz4aQMQNCIifVm4fj6TQLP3Aj5MhxNBve3W7jOZAS76KQvD6SUDw0l = true;
                              MioType0042 var84 = this.m$$5xfUNEIr5YdbyivFjCZmI5RW4RfxjiJQ9zObHPAqxeje8qLNf1uoLeVas9oQnV2DjLvkSt2CWSSzN2jcaWfvRadm41uEBukU7;
                              float var115;
                              if (var84.getValue() == FastFallModule.MioEnum1382.PLAIN) {
                                 MioType0042 var85 = this.m$$3cw9OfW8ExzgUVbmxwng37tFB0LV4xFxGuDvHKagLAg1SfZA0bAJ5w7guJGmx6ibmgM1DhMC8uPulkIk11tCTnTdabOsU5e5O;
                                 Float var86 = (Float)var85.getValue();
                                 var115 = var86;
                              } else {
                                 int var87 = 1065353216;
                                 var115 = 1.0F;
                              }

                              float var13 = var115;
                              if (var13 != 0.0F) {
                                 ClientPlayerEntity var116 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                                 double var90 = -var13;
                                 Axis var89 = Axis.Y;
                                 Vec3d var88 = var10;
                                 Vec3d var93 = var88.withAxis(var89, var90);
                                 ClientPlayerEntity var92 = var116;
                                 ((Entity)var92).setVelocity(var93);
                              }
                           }

                           if (!var12) {
                              ClientPlayerEntity var94;
                              ClientPlayerEntity var117 = var94 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              double var10001 = ((Entity)var94).getX();
                              ClientPlayerEntity var95 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              double var101 = ((Entity)var95).getZ();
                              double var99 = var8;
                              double var97 = var10001;
                              ClientPlayerEntity var96 = var117;
                              ((Entity)var96).setPosition(var97, var99, var101);
                           }

                           PhaseModule var118 = (PhaseModule)NativeBridge.module(PhaseModule.class);
                           int var104 = -1304648027;
                           PhaseModule var103 = var118;
                           var103.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy(var104);
                           this.m$$W5NxwPQV5ZyRmEwqkk3j1NxD1568HoZ5lqeNQE2QiM4sZV6lJnr3lbfNGQy1RP7JYqxDx0Wo8NtsiwjmAZFpPdUk5RsWW09wo = true;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
      int var5 = 1855364181;
      this.m$$HLlEkZ9RiLGHCtebmcDiewzIv1kAWSiFNKzlOoVSqlKsTdqWsq1X27xpk5bYDpSxa0biObi7BilG8Pb7FYbRL2age6Z43QXYj = MioType0744.m$$SKrzzlcdgguEe8fuTN0lSXbBPhOvanzHgWhHtU8pdkrkvjlHYtn1tGrL4sQyOrub7wWDr4rI3jUjhROBeSozMBzpFACrmffvc(
         var5
      );
      int var6 = -992256260;
      this.m$$XtIiMrfCicsZB2YRxXOintKZ1MUPsRaJY27Rjr5V4p3tks6kA5oiYK5JXzLC6efFziVGQlUMV2h3yKzOx5g4dkjwSgQ4jEwfL = MioType0744.m$$2lbJh2rtoTas6dPD01DrOUB73A6nmGMZEvj3XkidlhgLlYpEyhRHuKEfXnCw2pAtK6YetpxiynFJhhYvRY1Uf54clDYscUSTS(
         var6
      );
      MioType1494 var10001 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var10002 = ((Entity)var7).getBlockPos();
      int var9 = (int)this.m$$XtIiMrfCicsZB2YRxXOintKZ1MUPsRaJY27Rjr5V4p3tks6kA5oiYK5JXzLC6efFziVGQlUMV2h3yKzOx5g4dkjwSgQ4jEwfL;
      BlockPos var8 = var10002;
      var10002 = var8.down(var9);
      int var12 = 28274283;
      BlockPos var11 = var10002;
      MioType1494 var10 = var10001;
      this.m$$HT0ROLsYQ5ALpnpdxOpxlWPSUNXvMfphtl2qGHjdjn7MhrFjrVmCpw5JdS5APmVyjUNYJ3tcABrbN9izMgBb9zm8aAVYLWwjN = var10.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(
         var11, var12
      );
      if (!this.m$$HT0ROLsYQ5ALpnpdxOpxlWPSUNXvMfphtl2qGHjdjn7MhrFjrVmCpw5JdS5APmVyjUNYJ3tcABrbN9izMgBb9zm8aAVYLWwjN) {
         MioType0042 var13 = this.m$$BikClCanJqqbUAVIe1MOFJkMKLXruClDr76Hzrgufb1hISklb0OdxjoXX6J0swKaZck852fnxL6dVhfS9mG4rKY8OXY5jtuRp;
         Boolean var14 = (Boolean)var13.getValue();
         if (var14) {
            return;
         }
      }

      double var2;
      boolean var44;
      label50: {
         long var15 = 4599075939470750515L;
         var2 = 0.3;
         HoleSnapModule var17 = (HoleSnapModule)NativeBridge.module(HoleSnapModule.class);
         if (var17.isToggled()) {
            int var21 = -1642444778;
            long var19 = 500L;
            MioType0557 var18 = ((HoleSnapModule)NativeBridge.module(HoleSnapModule.class)).m$$tG3iskWQgRLgVxHew6pcmk4lxzZmFahRSEkvgQyWFCCtgO9Hk1nAwjUjkscgcC7k7h0quIQFKu2JDxJkCeUCQu723hJYFOxP2;
            if (var18.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var19, var21)) {
               HoleSnapModule var10000 = (HoleSnapModule)NativeBridge.module(HoleSnapModule.class);
               int var23 = 1098359757;
               HoleSnapModule var22 = var10000;
               if (var22.m$$q93G2NeivRN2txoZXFaCAVsCREIr1dcFWJGbpVQlDbhQUvLyEAwL6hQgRFHFY985DqON8br0iVHVvFTCUwq52Qnar1pccmH0z(var23) != null) {
                  var44 = true;
                  break label50;
               }
            }
         }

         var44 = false;
      }

      label54: {
         boolean var4 = var44;
         int var25 = 1406624166;
         FastFallModule var24 = this;
         if (var24.m$$MiGVIUrNkl2vZv4ATB3XODuMsxk6VIk9WwBmiVteqAcf5pssg0WBbRlr82F2zSw1ceUJxZ0iIq5P3N8OQQK4P2PbIYgwbpxIt(var25)) {
            int var27 = 704846165;
            FastFallModule var26 = this;
            if (var26.m$$gqUITOAAVio9GxiVycnQff5PmNgVLM2F9AS1VdYiLDzf6PZkJ4e77Ha4jnKopdIEyXmdqIkbIGqtBWpCSpHxwW4cOqVjnz3MK(var27)) {
               int var29 = -1541233608;
               FastFallModule var28 = this;
               if (var28.m$$AjLi0ABOC7Pr6kEyE88NyhpVBrqAbXspSqaywRNiFMJqd602vr85xLCcH9eDQ3FJMwG0cbcmui2rTqhVp3HBGjFBbYsIDJ1qE(var29)) {
                  ClientPlayerEntity var30 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (((Entity)var30).isOnGround()) {
                     break label54;
                  }
               }
            }
         }

         if (!this.m$$a1ATGyJQ4nUpu9TD25Qxp5SwqpzyQJd9c8l48wx4n7rzz4aQMQNCIifVm4fj6TQLP3Aj5MhxNBve3W7jOZAS76KQvD6SUDw0l || var4) {
            return;
         }

         int var32 = -542494533;
         FastFallModule var31 = this;
         if (!var31.m$$lu0LxH7SlAlPXOo1MyXi2BjbuXDrfXTLZm4i7KPtBzWmJOmtb6rRxdnNBJQSA0XpUaxL4hpkzt4SoSRuxU27YHMPnyd6jcGeM(var32)) {
            return;
         }
      }

      MioType1362 var33 = var1;
      Vec3d var45 = var33.m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4();
      MioType1362 var34 = var1;
      double var46 = var34.m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms() * var2;
      MioType1362 var35 = var1;
      double var48 = var35.m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb();
      MioType1362 var36 = var1;
      double var42 = var36.m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj() * var2;
      double var40 = var48;
      double var38 = var46;
      Vec3d var37 = var45;
      MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var37, var38, var40, var42);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0215 var1) {
      MioType0215 var2 = var1;
      if (var2.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Post) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var3).isOnGround()) {
            MioType0215 var4 = var1;
            double var10000 = var4.m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK();
            long var5 = 4603579539098121011L;
            if (var10000 > 0.6) {
               this.m$$IM3YviDmLgvnqcHz9vqCuLT8U9KgZUrYbUO6BRmUyxEpgVtXvEhCH1BRJ9vcpC5xU8zqtwgOtxlInZr3oVULZaL6n4j2IlbMH = true;
            }
         }
      }
   }

   private boolean m$$AjLi0ABOC7Pr6kEyE88NyhpVBrqAbXspSqaywRNiFMJqd602vr85xLCcH9eDQ3FJMwG0cbcmui2rTqhVp3HBGjFBbYsIDJ1qE(int var1) {
      ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var2 = ((Entity)var16).getBoundingBox();
      Box var17 = var2;
      Vec3d var3 = var17.getCenter();
      double var4 = var2.minX;
      double var6 = var2.minZ;
      double var8 = var2.maxX;
      double var10 = var2.maxZ;
      HashMap var12 = new HashMap();
      long var18 = 4607182418800017408L;
      Vec3d var22 = new Vec3d(var3.x, var3.y - 1.0, var3.z);
      Vec3d var21 = var3;
      HashMap var20 = var12;
      var20.put(var21, var22);
      Vec3d var10001 = new Vec3d(var4, var3.y, var6);
      long var23 = 4607182418800017408L;
      Vec3d var27 = new Vec3d(var4, var3.y - 1.0, var6);
      Vec3d var26 = var10001;
      HashMap var25 = var12;
      var25.put(var26, var27);
      var10001 = new Vec3d(var8, var3.y, var6);
      long var28 = 4607182418800017408L;
      Vec3d var32 = new Vec3d(var8, var3.y - 1.0, var6);
      Vec3d var31 = var10001;
      HashMap var30 = var12;
      var30.put(var31, var32);
      var10001 = new Vec3d(var4, var3.y, var10);
      long var33 = 4607182418800017408L;
      Vec3d var37 = new Vec3d(var4, var3.y - 1.0, var10);
      Vec3d var36 = var10001;
      HashMap var35 = var12;
      var35.put(var36, var37);
      var10001 = new Vec3d(var8, var3.y, var10);
      long var38 = 4607182418800017408L;
      Vec3d var42 = new Vec3d(var8, var3.y - 1.0, var10);
      Vec3d var41 = var10001;
      HashMap var40 = var12;
      var40.put(var41, var42);
      HashMap var43 = var12;
      Set var44 = var43.keySet();
      Iterator var13 = var44.iterator();

      while (true) {
         Iterator var45 = var13;
         if (!var45.hasNext()) {
            int var53 = ((-1445237393 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var1) & 0xFF);
            FastFallModule var52 = this;
            if (!var52.m$$lu0LxH7SlAlPXOo1MyXi2BjbuXDrfXTLZm4i7KPtBzWmJOmtb6rRxdnNBJQSA0XpUaxL4hpkzt4SoSRuxU27YHMPnyd6jcGeM(var53)) {
               return false;
            }

            ClientWorld var69 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            ClientPlayerEntity var54 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var74 = ((Entity)var54).getX();
            ClientPlayerEntity var55 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10002 = ((Entity)var55).getY();
            long var56 = 4607182418800017408L;
            var10002 -= 1.0;
            ClientPlayerEntity var58 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var63 = ((Entity)var58).getZ();
            double var61 = var10002;
            double var59 = var74;
            BlockPos var66 = BlockPos.ofFloored(var59, var61, var63);
            ClientWorld var65 = var69;
            BlockState var68 = ((World)var65).getBlockState(var66);
            if (var68 != null) {
               BlockState var67 = var68;
               if (((AbstractBlockState)var67).getBlock() != Blocks.AIR) {
                  return false;
               }
            }

            return true;
         }

         Iterator var46 = var13;
         Vec3d var14 = (Vec3d)var46.next();
         ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         Vec3d var48 = var14;
         HashMap var47 = var12;
         RaycastContext var50 = new RaycastContext(
            var14,
            (Vec3d)var47.get(var48),
            ShapeType.COLLIDER,
            FluidHandling.NONE,
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
         );
         ClientWorld var49 = var10000;
         BlockHitResult var15 = ((BlockView)var49).raycast(var50);
         if (var15 != null) {
            BlockHitResult var51 = var15;
            if (var51.getType() == Type.BLOCK) {
               return false;
            }
         }
      }
   }

   private boolean m$$lu0LxH7SlAlPXOo1MyXi2BjbuXDrfXTLZm4i7KPtBzWmJOmtb6rRxdnNBJQSA0XpUaxL4hpkzt4SoSRuxU27YHMPnyd6jcGeM(int var1) {
      ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var2 = ((Entity)var12).getVelocity();
      double var3 = var2.x;
      double var5 = var2.z;
      double var13 = var5;
      double var10000 = Math.abs(var13);
      double var15 = var3;
      if (var10000 > Math.abs(var15)) {
         var10000 = 0.0;
      } else {
         double var17 = var3;
         var10000 = Math.signum(var17);
      }

      var3 = var10000;
      double var19 = var3;
      var10000 = Math.abs(var19);
      double var21 = var5;
      if (var10000 > Math.abs(var21)) {
         var10000 = 0.0;
      } else {
         double var23 = var5;
         var10000 = Math.signum(var23);
      }

      var5 = var10000;
      ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var7 = (int)((Entity)var25).getY();
      ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var27 = ((Entity)var26).getY() - var7;
      double var9 = var7 + Math.signum(var27);
      ClientWorld var47 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientPlayerEntity var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10001 = ((Entity)var29).getX() + var3;
      long var30 = 4607182418800017408L;
      double var10002 = var9 - 1.0;
      ClientPlayerEntity var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var37 = ((Entity)var32).getZ() + var5;
      double var35 = var10002;
      double var33 = var10001;
      BlockPos var40 = BlockPos.ofFloored(var33, var35, var37);
      ClientWorld var39 = var47;
      BlockState var11 = ((World)var39).getBlockState(var40);
      if (var11 != null) {
         BlockState var41 = var11;
         return ((MioContract1964)((AbstractBlockState)var41).getBlock()).isCollidable();
      } else {
         return true;
      }
   }

   private boolean m$$gqUITOAAVio9GxiVycnQff5PmNgVLM2F9AS1VdYiLDzf6PZkJ4e77Ha4jnKopdIEyXmdqIkbIGqtBWpCSpHxwW4cOqVjnz3MK(int var1) {
      SpeedModule var2 = (SpeedModule)NativeBridge.module(SpeedModule.class);
      if (var2.isToggled()) {
         MioType0042 var3 = ((SpeedModule)NativeBridge.module(SpeedModule.class)).m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
         if (var3.getValue() != SpeedModule.MioEnum0603.OnGround) {
            MioType0042 var4 = ((SpeedModule)NativeBridge.module(SpeedModule.class)).m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
            if (var4.getValue() != SpeedModule.MioEnum0603.Vanilla) {
               return false;
            }
         }
      }

      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!var5.isSneaking()) {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((LivingEntity)var6).isGliding()) {
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((LivingEntity)var7).isInsideWall()) {
               ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((PlayerEntity)var8)) {
                  MioType0042 var9 = this.m$$ZFbxtJYihXo3lR8zu12Usuq7RRlqEDoq3xznYp7fwjcSHWdtPe1zvxTbGX2Bm8E1OIYsEGuEi9uxQ8jWeW6Lv6Vlm7XZnyY5S;
                  Boolean var10 = (Boolean)var9.getValue();
                  if (var10) {
                     return false;
                  }
               }

               int var12 = (668945085 + (~var1 & protectionSeed) ^ var1 >>> 3) - 1229977532;
               MioType0431 var11 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
               MioType0557 var10000 = var11.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(var12);
               int var16 = (
                     (((-619947808 ^ protectionSeed + var1) >>> 7 | (-619947808 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                        | (((-619947808 ^ protectionSeed + var1) >>> 7 | (-619947808 ^ protectionSeed + var1) << 25) ^ var1) << 29
                  )
                  ^ protectionSeed;
               long var14 = 500L;
               MioType0557 var13 = var10000;
               if (var13.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var14, var16)) {
                  ClientWorld var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Vec3d var18 = ((Entity)var17).getEntityPos();
                  BlockPos var20 = BlockPos.ofFloored((Position)var18);
                  ClientWorld var19 = var22;
                  BlockState var21 = ((World)var19).getBlockState(var20);
                  if (!(((AbstractBlockState)var21).getBlock() instanceof BedBlock)) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private boolean m$$MiGVIUrNkl2vZv4ATB3XODuMsxk6VIk9WwBmiVteqAcf5pssg0WBbRlr82F2zSw1ceUJxZ0iIq5P3N8OQQK4P2PbIYgwbpxIt(int var1) {
      MioType0042 var2 = this.m$$5xfUNEIr5YdbyivFjCZmI5RW4RfxjiJQ9zObHPAqxeje8qLNf1uoLeVas9oQnV2DjLvkSt2CWSSzN2jcaWfvRadm41uEBukU7;
      return var2.getValue() == FastFallModule.MioEnum1382.STRICT;
   }

   private boolean m$$iGyd10BTL4JK9IQ7eziGklMBPkpJcf0FwGLsKUcDdlslQV6pTqWINX01bJsz4tUZrbYmi6VyMOnLrdyP9NhUrKFQJ76hijBzZ(int var1) {
      int var3 = (704911698 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
      FastFallModule var2 = this;
      if (var2.m$$gqUITOAAVio9GxiVycnQff5PmNgVLM2F9AS1VdYiLDzf6PZkJ4e77Ha4jnKopdIEyXmdqIkbIGqtBWpCSpHxwW4cOqVjnz3MK(var3)) {
         int var4 = -593813020;
         int var10001 = (Integer.reverseBytes(var4) ^ var1 - 37) + 43 << 16;
         int var5 = -593813020;
         int var6 = (var10001 | (Integer.reverseBytes(var5) ^ var1 - 37) + 43 >>> 16) ^ -766247400;
         int var8 = Integer.reverse(var6) - 37;
         FastFallModule var7 = this;
         if (var7.m$$MiGVIUrNkl2vZv4ATB3XODuMsxk6VIk9WwBmiVteqAcf5pssg0WBbRlr82F2zSw1ceUJxZ0iIq5P3N8OQQK4P2PbIYgwbpxIt(var8)
            && this.m$$HLlEkZ9RiLGHCtebmcDiewzIv1kAWSiFNKzlOoVSqlKsTdqWsq1X27xpk5bYDpSxa0biObi7BilG8Pb7FYbRL2age6Z43QXYj != 0.0
            && this.m$$XtIiMrfCicsZB2YRxXOintKZ1MUPsRaJY27Rjr5V4p3tks6kA5oiYK5JXzLC6efFziVGQlUMV2h3yKzOx5g4dkjwSgQ4jEwfL != 0.0) {
            double var10000 = this.m$$XtIiMrfCicsZB2YRxXOintKZ1MUPsRaJY27Rjr5V4p3tks6kA5oiYK5JXzLC6efFziVGQlUMV2h3yKzOx5g4dkjwSgQ4jEwfL;
            MioType0042 var9 = this.m$$05oHlg8nx0A5KVzQXM4bLkydQnZSedkwr352EgYG1IYwLyrXFjuLKVjtUkq36mvWeditYyeR83wWbycf9uirfajPo053gkzNo;
            Float var10 = (Float)var9.getValue();
            if (var10000 <= var10.floatValue()) {
               return true;
            }
         }
      }

      return false;
   }

   private void m$$e7copkSBAyXKE91DhVDr6YPRk2P3F3ZhBA3B5AIuI4nIG1PniycO7kBY9jnetzIBvk6ADBONrDnOSZY3K81SMnzKH8JotmWn2(int var1) {
      int var2 = ((696986482 + (protectionSeed - var1) >>> 6 | 696986482 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var4 = Integer.reverseBytes(var2) ^ protectionSeed;
      FastFallModule var3 = this;
      if (var3.m$$MiGVIUrNkl2vZv4ATB3XODuMsxk6VIk9WwBmiVteqAcf5pssg0WBbRlr82F2zSw1ceUJxZ0iIq5P3N8OQQK4P2PbIYgwbpxIt(var4)) {
         this.m$$ndJ14wlplp8RthiWlHn2WIGvAKry3jw7enbIvgiBv5eDAtrpGslZDqBkLjBVB5FR9vZc4AzW2z0JntiaaH55R92xlZH6gVxiM = false;
         FastFallModule var6 = this;
         MioType1530.MioType1531 var5 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
         var5.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var6);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "o\u00c8\u00a7\u00b5>\f\u009e\u00efn\u0085G",
         "\u00b0\u00aa\u0013\u00db\u00f4\u008a'5\u00af\u0085W\u001f\u00a19\u00d1f\u00c5%+\u00ee\u0001\u0016k\u00cb\u008a\u00eb\u00b8\u0017Z\u000fg;\u00ec\"'l\u00d7",
         "\u00b1\u0015\u00cb\u009b\"\u00e8\u00a6<"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         -987482833180019650L,
         -7581842394184362582L,
         -4845431280015709657L,
         7106641997695527264L,
         5657188300508633426L,
         7210844728863916468L,
         6597679993552227253L,
         3470164384267861859L,
         535344003796505916L,
         -5343362902269970452L,
         7786362628833291198L,
         -2605370047936714032L,
         -3089590176808459839L,
         -8067144016907378932L,
         5107713079232941670L,
         -8075918298111567462L,
         8406632554343844534L,
         -2604656504598282259L,
         3359945549022921777L,
         -5389110326866666969L,
         3774052232965007873L,
         1770409567127524950L,
         -1220978764646846841L,
         8800414452078505483L,
         -2736316009081794698L,
         6993733745405567753L,
         -4386792197919192682L,
         6813027115164021445L,
         -7698778526648427526L,
         -2716460803676050584L,
         5683253282523666461L,
         2985971355846653684L,
         5707142127115771723L,
         -236623355222160502L,
         6537668396481834090L,
         5238605928570156391L,
         -234329609508822211L,
         3650054106354118823L,
         -8599576285983162210L,
         991028411976819357L,
         -6701042514829703094L,
         7410319687797366786L,
         7255850255708847838L,
         4533482363737110811L,
         5327848361514773025L,
         3880780623133124217L,
         6166130122242421230L,
         1008532110097265146L,
         -6417767158851815067L,
         -3537939926160101910L,
         -9084778631483946659L,
         7442169065771816509L,
         -289628602908686264L,
         2121531461806114853L,
         -3801634824844827757L,
         -6942891706160731995L,
         -4902331621569716915L,
         5584511455931393234L,
         912471611097185782L,
         -362962713289358241L,
         7059698883755990187L,
         -5882727537627590499L,
         -4284342812193693210L,
         -5002676681085075992L,
         2578150209703046669L,
         -5730291030186332734L,
         5230165809254885258L,
         -987749290699219470L,
         4728004147727056672L,
         -9127533644250173659L,
         1933700512682445975L,
         7102359326710168171L,
         -6020355737127618432L,
         -4484034894539134965L,
         7602616729318917004L,
         -2940112145309176841L,
         -8895286156371204365L,
         6964430978526497304L,
         -6969468227677239628L,
         -7199312816772300646L,
         -5075500934567892520L,
         -4566516767838770470L,
         5910372694085705026L
      };
      g = var2;
      Integer[] var3 = new Integer[83];
      h = var3;
      long[] var4 = new long[]{
         57551988873908072L,
         2372795518445538943L,
         1581187957051646885L,
         4758077066340683832L,
         8778301528268639291L,
         5459796708055872460L,
         158183358157566001L,
         1364361001532655399L,
         6156935095824453447L,
         7358363174187210467L,
         6033301081747215303L,
         5753451924984855865L,
         1062603197447984668L,
         1314232248985729932L,
         8050431900874699382L,
         3287158865178007303L,
         3173169284898320218L,
         8325430247520467550L,
         3177059238068414199L,
         4176651784943939625L,
         2413195019511920307L,
         1258287944508012190L,
         7353761870920412307L,
         2284264910078831752L,
         7809796717432947572L,
         2187431062087373565L
      };
      i = var4;
      Long[] var5 = new Long[26];
      j = var5;
      Object[] var6 = new Object[]{
         ">\t3qMm0\u0000tyJv}\u000198WL)\u001ddJbe\u0001\nossOf#\u007f,jP\n(qEfT>>qYwu\u0007\u0016DjmD0\u0019lYG71TGVeh4)hF}[\u0011%Wz\u001cj\u0019\u001fx}vx\u0001\u0006DylV2$kmAd`\u0002ihim\u0002U%HH5#-e$\u0011",
         "S<\u0006z\u0005d]5Ar\u0002\u007f\u00104\f3-[\rhjQ\u0004ilafR\\hP\u000eQ\u007f\u00028K`\\[;hr5JE\bg\u000b1c!\u0016EP5LoX_}6JeY=u6Ps\u0002`v\u0014fE\u0002~\u0006lYp&>]\u0012\u001fGY;O\n\u001f]/{\u0006\u0018GV>xf-ET\t?\t5\u0010A4",
         void.class,
         "Q+0]nR_\"wUiI\u0012#:\u0014i\u000eM~*\u007f6HX9UxlE{<PGrKt,XjmYp\u000bpShhk\u0000xzmQF8Rvdy[\u001e.]b~n\u0017U@U\u000fh\u000bRF1He:}\u0004JNH$Q^S~\b;}aEym\u001ertuj\u000bx*CT\u000fV\u0019(fi",
         int.class,
         boolean.class,
         "\u0001\u0003T0#\u0001\n\fE\u007fD\u0003\u001f\u0007E4\u007f",
         "\r&M\u0006LD\u0003/\n\u000eK_N.GO`h\u0017\u0006\u0006\u0007n\u001d/.&XIl\u000f'2\rk\u0013V\u0004\u0007\u0000\\z\u0012t\u0014\u001f\u0010E\u00020\u000b=ln.%\u0005,gd\"t\u0016\u0001gd8\u0007\u0004\u0001Dx\u0013\"7,d|%4\nShb1!\b*o\u001cR$\u000b=\u0013r\u0014\u0013)\u0007BMT\u0016T&iN4z&&d",
         "\u001dZ,\u0019] \u0016U=V<.\u001d^9\f",
         "dWw=4\fdW`a8\u0003~\u001c`\u007f8\u0016ym5 a",
         "%.wod{%.`3ht?e`-ha8\u00141r:*",
         "! ^(L@! It@O;kIj@Z<\u001a\u001d2\u0017",
         "y 'Jl.y 0\u0016`!ck0\b`4d\u001aaP2",
         "XV\u000bgy2XV\u001c;u=B\u001d\u001c%u(ElN{-l",
         "\u0015\u0004u'b\u0007\u0015\u0004b{n\b\u000fOben\u001d\b>3:7",
         "mc9F!\u001afl(\tF\u0002bp.Ec\u0013",
         "9\u0015JL0L2\u001a[\u0003XL<\u0015H",
         float.class,
         "\u00152/\u00138\u0014\u001e=>\\R\u0017\n15\u0017",
         double.class,
         "\u0011v\u0016.MO\u001f\u007fQ&JTR~\u001cgbH9dt%mm\u0011p]qI\u0015\u0014%j3ro\n+\t\nEl\u0014XZ)`o\u001dj\ns\u001db\u0019$i\u0001sc\u0013!L{rT\u0012@[\u0015iK\t@r\u000eWx\u0012ES7Tn-}`\u000e\\XLVj2\u0017bDiS\u0005q\u00119D\f;n\u0010OjO4S",
         "xA-T(HvHj\\/S;I'\u001d\u000b\u007fXcQ}\u0015jtmgnuPcpvc\u001bT!ufnyvACIN\nRwTt\b\u0019QvWt`sd}\u0016E\u007f7fs\\Dx2ATS5\u000f\u0003eLmwKr\u001fanZP n^qV}\u0003hQ}BW\u0014M_@tlwdQ\u00161I\u000f",
         "f,d.%Mx$~ahWb.g=y]b9<.\u007fWa$qaJLc {,Y]j(`*e[i",
         "D\u001cg\u00142\u0011J\u0015 \u001c5\n\u0007\u0014m]\u00016\u001bI..1\u001aQ\f+:\u0014\b\u001d0xM\n5pK\u001a\f<;EM+\u0014kMY5q)9\u0013C7\u001f\u0013\u001a\u0006G\u0018\u00182\u001f\u0004\u001f\u001e\"\u0018\n5{?\u001cA0\ng3\bJ\u0017\fG=&\u001e\u00119q?023:Z\u0013\u0007\b#<\\6&\u0012\u0013=M0pL\b",
         long.class,
         "\u001cc>\u000e\u0012'\u0012jy\u0006\u0015<_k4GK\u001f?\\d9H)4l)\u0014HqC4x\b72\u001bvD--'BCX$38\u0003ac-\b!\bK\\\u0000\u0012\u0005+v{\u0016!&In \u0010O 5j\"2\u001a\u001d\u0005RVW:#>et\u0013=z+UH&#\u00188^)%2\u0003>>&\u0004\n0\u001ciw*\u001f",
         "\u001a.\u001b6@-\u001a.\fjL\"\u0000e\ftL7\u0007\u0014]+\u0015v",
         "\u0006*xB\u000b/\b#?J\f4E\"r\u000b\u0010#$; c\u00031'\u0006cx;.R|\u0018e\u0017p3\u001e\u001cw!-\u0003\rgG;\u000f8\f\u0001m'\u0011,\u007f\u0019U\u000348{8V\u0012\f\u0002\u001a\u0013jRu\u0003\b#n!\u0014\u0006\u0003`L\u0005u9,a\u007f;7\u0019v1\u007fS,X=bV:\u000f\u001ez\"\u001a#\u0004#)>J0",
         "zk~Q#>tb9Y$%9ct\u001882Xz&p+ [Gek\u0013?.=\u001ev?aO_\u001ad\t<\u007fLaT\u0013\u001eDM\u0007~\u000f\u0000P>\u001fF+%D:>E:\u001d~[\u0015yzd\u007fI%}\t\u0005zBf_-dEmgl\u0013&e77l{=$|dE\u0012\u001eb;$\t\u000b\u0015_h8Y\u0018uz*th\u0002\btTeR\u001e?~f;]\"8bH\tm'\u0015eZ6\b/$%J\u0013m>\u0015y~1L=\u0010Ti\u001dMy8c{\n\f?``m\n\u0005\u001d<ZM\tvz\u0002c9%U\u001d3rA\u0003E\u001b\tF\\=r):M}\u001dS\u001b%Dh&O}fYL9q",
         "gl@\u0018!GlcQWMDbaS\u0018a",
         "\u0012].'!w\fU4hiw\u0016_,/`lV\u007f7(|w\u0015Y*",
         "#\u0003`\u0013QD-\n'\u001bV_`\u000bjZ\u0000\u001a\u007f\u0005,\u000f\no\u001d3\u0002\u0011\u000bc\f\u0016\u00188{[\u001b\f&6\u000bl\u00146:Jh[,2)\u0006[Z|\u0003\"/BC\u0002%&+~x=5 \u0010_Mv?8\u001f{xz\"(N\u000fH&+(\u001a[s$P\u0004K]R{$\u0001?~h(<\u0004\u0017bB!#~8}",
         "U\u0018;\u0019P\u0018U\u0018,E\\\u0017OS,[\\\u0002H\"}\u0004\bA\u001f\u001e#VN\u0002dO|\u0002\f",
         "=@)fJF=@>:FI'\u000b>$F\\ zo~\u001f\u001f",
         "\"&OiWi))^&4d</",
         "9h<\u00073\u00159h+[?\u001a##+E?\u000f$Rz\u001bjD",
         "V\u001a\u0017\u001aCgV\u001a\u0000FOhLQ\u0000XO}K Q\u0002\u001b",
         "}YDq\u0001.sP\u0003y\u00065>QN8+\rDz\u001b(P\u0016rv\u0002i[\"Xl(L0\u0007az\u0013.\u001a\u0017'L\rW\"pvi\u0012K&-i\r\u0007p<\u0014A\u007f-P\u0004\u0018JD^\u007f\u001bqvE\u0013J\f\nFj\u001eo[\u0006iI,V!6fX\u0001L?2^v\u000ex\u001b\b\\]\u001e/0-ui\u0012,Y",
         ")3:\\'')3-\u0000+(3x-\u001e+=4\t\u007fD\u007fy",
         "~\u0006Lh\u001c0~\u0006[4\u0010?dM[*\u0010*c<\nuFm",
         "g#FX\u000fVi*\u0001P\bM$+L\u0011\u0017\t\u007f\u0001%l\u000eIF\u001f2QSl[\n8q$HM\n\u0011G%tH\u0016\u0006\u0001\u000bIZ<\u0006{0_;) r\u0000k;p\rV<JY~\u0007\u0002UlC\u000e\u000b[2{L\u0004\u0018\u0007\u0004Rxt\u001aQ<Q>\u001e\u0010o.R<\u0001\nb\u0015RS>\u0018\u0007\u000e\\=3\u001c}7",
         "\u001dlk3\tF\u0013e,;\u000e]^daz\u0012\u001d@|}\u000b'j2=2.\u0001f\n9,\u001a\u0014\u001f\u0012zp/$\\\u0012=\u000bg9D\u0012L.f\u0014D\tZr?'g\u001dq)hSQ=O,46y6Y(\f*[\n:|+\u000e_\u0016o\u0004&\u0011C\u0019mu=*P\u0006L\u0017\u000e\u0006X K\u0015\u001a+z\u0004<7h\u0016",
         "9d\na|\u00177mMi{\fzl\u0000(x?\u001aDFZO<fDM9S90I|;W\f\u0018`sJ#\u000b\u001c{q|tJey\u0012N`L\u0018xNO-4\u0013K\u0011__@\u0016bhnS\u000051\u0013<t)'Gias7,4\u0015jzL\u00103Wz~\u001c90avS\bd0WJ[\u000f;Fo8R",
         "\u0004pJ32\u007f\ny\r;5dGx@z\n 3y\n\u000bbU=!&\u0007\u0003g*`4\u0007\u0011C\fF\u00146\n)\u0003w<7(e\u0005r6=\u0018wY~\u0012'lG(v\no\u001d&\u000bS,\u00187u$[\u001d\u0019<h<v\u000e\u001f(B#c>\u001f8x\nE\u000e\f3}\bl\f/\u0012G8B\u001e(\u0015cP\\<\r\u0014",
         "oS\u001d[\u0003(aZZS\u00043,[\u0017\u0012#\u001e;|xD\u000bqpq\u0000B9&Q\u000fQn\u0007\u0014atUl\r\u0012:geA&\u000fA\u0000G}8\u0004ua\u007fF\fvSg|\u0003$\nV\u0000||>?gfJ\u000f,\tw\u0004bZ\\\u00127t\u0000|\u001b\u0006zEpp\u0000!TPA\u007f\u0004&F|^n_\u000bReG{\u0012",
         "|j\u00174pErcP<w^?b\u001d}.\u001f}@}\u0014VZe\\\u0001kp}^DL\u0012K^^X_hXM_LN\u000e*LHnW\f_ipc\u0001\u0015[yi:\njwmrw\u0001\u001clPWwq\tjK@=q\u0016N\u001bcdU2q\\%Y\b4o\u0018 7j:p]RlP!+\u0019Zui8k",
         "\u0004=T\u007fs#\n4\u0013wt8G5^6O+\u0000j*D}\u001a>=7%St,m\u0002cK%]o\u0012go8\u0011l5DP\u000e\u001e IaX\u0007\u000f63UI\u001e\u0000(9 _\t\u0000\f\"|J\r\u0013\u000b\fzC?X\u0000\u0002dk&Z/\"Po6,\u000eIsy}\u0013\u0013\fdS5\u001f,M[)/ \t/y/",
         "c+\u001220\u0014c+\u0005n<\u001by`\u0005p<\u000e~\u0011U%hD",
         "_WCHSU_WT\u0014_ZE\u001cT\n_OBm\u0004_\b\t",
         "h\u000fDBS.v\u0007^\r4/g\u001cSW\u0012)",
         "FPhCv_XXr\f\u0015K\\",
         "n7\u001b/`=p?\u0001`\u001d-p",
         "\u001e)\u0017\u001e\"\u001e\u001e)\u0000B.\u0011\u0004b\u0000\\.\u0004\u0003\u0013Q\u0003vS\u0013 \u0002C<(BxS",
         "6D]\u0000(\bu\\EGKUdGE\u001e'g6\u0000\u001cIz09DF\u0003%P1ZT\u001eK",
         "\u00173\u0005\u0000q5\u001e-\u0015]Jm\n2\u001bcwo\u0006:\t\t+4\u001c'g",
         "/^9Xj\blF!\u001f\tU}]!Feg)\u0011~\u001080 ^\"[gP(@0F\t\t}\u001b'X9[{\u001c9!",
         "~Mv?(2|L>0Z--U&;6\u001fz\u0011ve`HqF6%0-x\u0014\u007fmZy>W~ f3/M6\\318L#`*r8HF",
         "(\u0005+z\u0001nr\u0018d$k1$\u0015\u001ey\u0017+\u001e\u000e\u001a|\f9>io Q:-\u0011mw\u000fmB\u00028j\u000bmy\t6b\u0017P",
         "90D$EOdlY<zO/#H\u0017\u000bF:7c\u0004>\u0016AL\u0018\u0019#\u0015n}H\u0017\u0019NFEq;\u0002hha\u0011\u0016\u0005eGtj\u0005\u0011fokR<#t=wu!%kE_\u0011a\u0010hx}\u0015$'xyex=\u001b\u0014]~l\u001f\u001cnycX\u0000KlcRS\u001b4sA0\u00178\u001bHI}{XA\u00129eF CEg2)c\u0005S<3\u0010e\u001dJh\u000f",
         "\u0013c?y\u0014j\u0016hjl$YjwPRE`Al<Y\u00192PO^G\u001bRwhexA3\u0013OfqU3wO;cmP_QQ>[RgBhhYol1k?jf`hNyhqw`\\_|pq_0I`nn0cyVe\u0012Lf^tM@6PXd`dHq:d{NCA\u0003Kz\u001fdfeKsPl\u00018\u001c1D`y:Ko\u0013\u000f",
         "\u000e\u001dn\u00042.D\ftLNwR\u001fp[\"E\u0006[(\u0001N\"@\u0000jR.*^\u0012w<",
         "[Q)*\u00053UZs+}-WL\u007fp\u0010\u001fYUhy}-SPljC?\n\u0001p\u0014",
         "38;\r!t %p\u0000Ewru00?T\u001fdP (Q\"\u001dM\b\u000fn$5WI&\"f\u001bUH!Rd:b\r<\u007f 7G>4n5'o\u0002xM'\u0010j\u001d|[#f@.\u001b`\u0010\u00022\u001f}[`\u0003l+9,\")w-xs\u001b6J8\bk\u0013)fJ4C\u0013dk1\u007fr.#Tr~*d3d\n|}:d\u000b\u001f>)'4t\b#`#Y",
         "=<^QBkbk^\u0006<d>,8TXj+>R\b\u0003p6P",
         "\f`;#i\rS7;t\u0017\u0016\u000fp]&s\f\u001ab7z(\u0016\u0007\fdv-\u000b\u001b<6p*\u0015b",
         "qw:Sy,fjsW\u0014)qwlV\u0014h$6kEljsh<*->&jx\u001a\u007f8!t\u0001",
         "N zM?i\u0013|gU\u0000iX3xH]M(X^x^m\u0013.XAaR\u0005tqhnbIGrwoR0Z-\u007f1E/&I]Qm0Se_>T&|U\rm3K_~\rbj7xo]AA\u0005Or]yM\u0017uV~yp>@oz[t4ohn<g3fISf~OZT1;4NuxI9c\u0010\"\u0017\n\u007fuK#.\fgl\u001f\u001f",
         "K2\b5CF\\/A1.\\\neZ\fU\u0002{\u0014R\u0002gKm6N.\u001e|G6o\u001cTrY\u0017O(J^\u0017\u0004q\u0015T|Aw\u0002so\\{.Q\u000b\u0015b~\u0014N(\u0011hB4S>aA\u001bywvQpZ2I\fev\u001a\u0012K3`AH#V.`{b\n\u007f\u0010Lw\u00175k|MKw\u0013\u0003LAH\u0017\"T*AAX*3w\u0016\u0003L&KuA]\u001bI\b3W\u0006\u001ap\u000e+NR&",
         "_\u0006\n\u001a2\u000bQN\f\u000f\t\u001e\u000f\u001b\u0002&M\u0016|G>\u0018D\"\u007f\u000f^+7\"|y\u0016?I)\u0018L%\u001aX)xGXPlJsu$!2\tiM$\u001ec\u001bjj6;L\u001efz\u000b\u0019I\u0017\u007fs_\ro\u0012}M\u0001\u0018nJ}T\u001e-r*ir+=i!FX[\u0018iB{X<\u0000D\"cR\u001d`e\u0018BN\u0018^wA\u0013Rf",
         "~\u0018D= \u001cpBO3E\u0003s\u0000w*!\u0011s|\u0014'$\u0014p\u0016H|>\t\u001e",
         "\u000bv+\u001b\u000f\u001f\u0003h9\u0006a\u001aVu(\u0006\r(\u00021rX]\u007fWj)\u0018\u001fAE3x\u0004a",
         "D+\u001a\fv!\u000e:\u0000D\nx\u0018)\u0004SfJLm]\u000e\nq\u00164\u001dJ4cOe\u00014f~\u0014,\u001a\nt'E0dXi|\f+ZJ0-\u0010UUJt%\ti\u001f[nmu",
         "i2I\u0017389g\u000bJQe;qUL=Wo5\r\u001bh\u000072\u000eZ-}np\u000eUQ?iq\tIio<3T+",
         "tAfg\u0014\u00037Y~ w^&B~y\u001blr\u000e!/G;{A}d\u0019[s_oyw",
         "WM)B^\"\u0006@t[3&\u001a\u001eo\u001a\b\f\ft{JM\u0019p\bj[T\u0011f|\u007f`z\u001dMyLfr9\u000f^}el\u0001yXnuj'zXvrn=rC[bL\u0007\bRODi\rv|G\u001a\u0003~zKQm\u0003)L\nwus\u001dH|J`n<O\u000f,rU*L\u000bn@X&v\nd+\b{\fXyS\n,R\u000f\u0016IL\"D\u0002y\u0011V3\n2",
         "\u001aO'\u0001\u0002\t\u0014\u0007!\u00149\u001cJR41^\u0000\\\u0014-\u0014p\u001d;\"\u0016\u001d\\\u00048C\u0011\u0014t\u0013\u0016B)\u001dt?>8-\u001c\bB\f1.\u001fP\u0007\u001f\u0013w\u0004|I6N&8X>\u00164v\u001bI$,F\"$\b5[\u0019w7\u0006;8N\"=u;\"\f\u0006\u0003i7$\u00065!T9\u0007O%\u0011\u0002&\u0006!w{\t\u0006\u0005\u0004%\u001b\u0001\u0018\u0017\u0019K",
         "\u001d\u001d%\u001eJ\"^\u0005=Y)\u007fO\u001e=\u0000EM\u001f]dZ)!]\u001bb[\u0010'E\u00026g",
         "\u001fM\u000fDw\u0011\u0011DB\u0019IF\u0000\t~\u0014-H\u0015\u001b\u0014HvR\buCM(Q\u0003\u001f\u001f\u00162Lm",
         "zGw6O\"xF?9==)_'2Q\u000f\u007f\u001aym\u0002X\u007f\u001b}?R }L#h=",
         "\u001d\u0005%\b\u0015|@Y8\u0010*|\u000b\u0016%KA~_Y\u0013>chwy\u0005E\u0013UGd\u0004\u000e\u0014H\u007f`+Nr\"i\u0001\u001a\u0014`P\u001cpu=kdf\u0006.5e \u007f\\)\u0005A^\u0018Y\u0002%\u001b{AW4\u0006kSYYv=fS`|28L^|h\u0019Oi)\u001ea\r\u0012XZg\n\n\u0013V|x\\rt\u0011!\u001dP'\f\u0013vC\u0007HMG#ACx\u001fA$_:",
         "D|;]\fGF}sR~X\u0017dkY\u0012jJ%;\u0001~\f\u0015hrT\u001b\u0005G!:>OC\u0004 w\u0002\u0005R\u001eh\u000b\u0005\u0001DE$2\u0003\u0019]\u0011\u0018",
         "!\"S3{&{?\u001cm\u0011v/)E-Oq/3AQzt9.\u0011jqz12,",
         "\"5\u0001\u0011{u+-\u001bX\n~?4\u001fOfLkw@\u00181\u001bkp\u0007Wqe56@Gg\u001b",
         "^\tG\u0000`0\u0003UZ\u0018_0H\u001ao\u001d\u0010\u000b%kP:<1^Hx\u0002c\u001c8|\u0011,\u0018\u0019\u0019sQ\f<k:wIM\u0000*.SK\"#8\u001d\u007fA\u0012b-\u001fMED\u0000\u001f\u000elN\u0006oo*\fX' l\u000f[w>/\u0007\\Wk\u0005b\r_p\u001a;\u0006\f'\nrF\u0007?%gE\u00035-\u0014wV|dm^\\E\u0004f:\u0000\u000b*G ,[\n\u0013A85\u000f6",
         "\u001b\u001aGDao\u001e\u001bT\u0019]`K\u000er{f<-l[I\u00075!o\u0003H;Z\u0016B]\u0018 4\u001bfdH\u0019a\rxWG`e$\u001cIe;a\u000bR\u0007\u007f\u0016b\rX\u0006\u001d\u001eb\u0017N]@\u001d@!x]^m8\u001eMy\u001e6FXz\u0006\u001b$^X`p[mL\u0000kaX\ry\u0002iV\u001fbaW|k#b:\u001b\u001eY\u001b2oYC;\u0018e?\rMC\u001a2aZ\"\u0000\\$:[\u001b\u0006D=ng",
         "HF\"hQWW\u001d>c3IC\u0003\"t_{\u0014Ax+\u000f,I\u0016$r\u000e]_B-j3",
         "\u0017u\u000ba\nF\u0019~Q`rJ\u0015qJ25Z|yT>\u000bJBk\ro\u00174\u0017u\u000ba\nF\u0019~Q`r",
         ";v\n\u001c\u001c0d}M$\t w\u001b4u\u0007^f!(B\rl8.\u0014E\u0011B\n\u001e\u0011h\u0016P5{\u0019YV@\u0010\u001e\bh\nt2?\u000bm'c\u001e>OE\u0010q\t\u007f\t\u001d\u0013g\tv+A)G\n\u0005L\u007f\u00103&&+N\u0001K\u00006-t5V>\u0001\u001fG>w\u001e -X7b%<K\u001b*F:\u0002t\u001d\u00074%y\u0011H\\hcG\u001fH\u001elf|\u0014F\u0016p[~\u0019\u001e\nuk,\u001f\u0019\u0014\f",
         "\u0001\"fT\u007f~\b<v\tD \u0018(BZ4<qh{N{|HncW/@",
         "(\u0003e\u0017'\u001a-\b0\u0002\u0017\u001dn\n\u0006\u0010H=hS\u0003'K\"V\u0006< y'D\u00125\u0014K7I3:1e\"|(\u00015T#, >\\{\u0018X\u0005\"3u\u001b*\b`,H$-(d'J\u0018qW0+y+N\u0003g5*\u0000_\u0011%\u001f.G[\u0004\u001f s4o\u0012\u0004\u001f{\u0011T4\u0015 m\u0001n\u000b)m*\u001ft\u00175\u0007vDn\n[TzAs\u0016k\u0006|Fmo",
         "}g\u001eLm\"p~X\\R#54\tb6\u0014xXYd\u0002\u0003(_]j\u0003\u0017kv\u000eu;#AI/w<{V[\u0007\u001e8>kj3S+wyDRK\u0002 p(RCk!rf\tB\u001b\rsU\u0003\u0015\u001eweH\u0010l,\fWX:L\u0014\u001eee\u0019i\u001f7Fi\\\u0010\u001d\"T}9j\u0015\"Re\u0013.i~#r\rVk)}%b\u0017?|\u007faRE9{a\u0018",
         "*\u0006\u0010c\r*$N\u0016v6?z\u001b\u0010[r\n\u0007I\u0003IQ\u0014-\u0007Msu+\u000bH>XM\u001a\u0011]\u0006%Y\u001e\u0019p\u0006\"\u007f\u00130t\u001frD\u000bj\u000b5ro\u0003&Q\u0006{T\u001f.~\u001ei{+?|\u0003ewdnh@d\u000e\u0014kuE#O\u00118l\u0016p|?-J'aM&giAbt\u00153X\u0016\u0019Z97N\u0002'H`fR|",
         "Q0K\u001a\u00195_;\u0011\u001ba#]6\u0018n\u0000;A\f\u0010h\u0006:P4\u001a$\u000e6\u000b;\u0010B\u000e?D3wH\u0002&C.IZ[w_P",
         "\u0018BGpXDC\u0005\u001adhJ\u0016\u000f!c\u000bN\u0006\u0001\u001fqR\u001f\u001a\u007fMl\tV\u0001A_5XJ\u007f\u0013Bn\u0011QA\u0001\u001b?\r/",
         "\u000bgU1OMH\u007fMv,\u0010YdM/@\"\n!\u0017x,NKa\u0012t\u0015HSxFH",
         "b>T\u0000?*7e\bF\u0001#:.\u0005\u0014e\"[l\u0001Dg6k>\u0007CyO",
         "\u000e~\u0017\u0013n~Mf\u000fT\r#\\}\u000f\ra\u0011\u000b:TP4F]b\u000e\u0013sxO;_\u000f\r",
         "q[\u0017\u0003p!m\u0003\u0016V\u0016. L|yl9~\u0004LVy$q-J\nx6P&\u001f^M\u001bf*\u007fZQ5e\u0006Uzy\u0014l [g&3`\u0003]Yh)h vFprp/]~*0U\u0011`@k!3\u001fxvlwv!\u001cXK)l:`p{\u0010k\u0012bpd3B)l@s%b\u001eL:-s6\nHB/$h]'\u0001.qf\u000f_\u0003y/1`",
         "CBH8pfQH\u0004{H9\u0012\u0016hG\u00197l\u0007R[.=^Y]g)!pkmb\u0004&bT\bj5frqm{\u0004:FSLx\u0001\u0017Q\u007fM<) Ch\fzq#Uh\u0005X-\u0019ukv?\u0013 \u0001GUX\"1yaE^\u0018\u0005d_rl+\u000eE\u007fS^4\u0007PDO8w\u001at[q\u0007x#]@Zgp=O]4k+=GD\nyrl[:Xd)%@\u0004J=x9>VWf1\"\u0000D\u000e7-\\\u0007W\u000ea1lUQ\t\u007fH",
         ".y<9S\u0018,xt6!\u0007}al=M5*'7f\u001eb/\"pfCZ\u007fw2;!Yod3f\u0018_w}gZ",
         "H%\u0013MzT\u0017.TuoD\u0004z(9rV\u0016p\u001d\u0004S4DS3\u0013z&xn\u000e\fNSYD\u000f4S1AW\n\u00115-KX\u0004IGWt)T\u001aV0u.&)C.MY\u0014\u00147\u000bt/#>{Vl[\u00004L\nX+U\u0017G-Sn\u0006+V!f(T2xP\u0010iR<L$OHmLaPV*\b\u0019:\f\u0010\u0014T\u00180\u000eQ$\u0006\u001e7\u0010(",
         "2\u0018\u001a:dA,\u0019\u0014v\u0001\u001cg\u00051\u0003a;$K>';\u0019\u001a\u0019-rb+/n\u00163=\u001fq\u0015\u001f\u000fM>\u0011v8\u0015}5{dHtb@{N;\bf:7\u0011)#~\u00164\u0011.,F\u0003\u000fbI2K\u0018uL\u0018t\u007f=\u0013W\u0012*{\"\u0007\u0014\u0019\u0011m<zM&\u0011A%\u0011r0\u0013F=\rB0Hx\u001e&\u0014I3\u007f\u0016z\u0019ts~\u0000t\u0015Muf\u0019 )",
         "f\tm7:5;Up/\u00055p\u001aI)A1d\u007fJ\fNo\u0004L>(H!\u0011\u00060\rt0$hJ1|\u00196f{3^)5G\u007f\u0011C1\u0012sB2ind\f~15m,rK Ea1zYpK\u0012\u0019IOsn:7S}*?*\u0000O`\u0015}k\u001c|O)K\u001a6g{\nI\u0012eOMK>hf\\o3<?8\u000b\u0000pz)c\n9vb076",
         "\u001c!A}}n_9Y:\u001e3N\"Ycr\u0001\u001en\u00035\u001eg] \u0001x\"-L:I\u0004",
         "`^\u0001\u000f)b5\u0005]I\u0017f\"i^\u001exc4Y9Jh~f\t\u0000Lpg25",
         "\u0003\r\u000102\u0000\u0001\fI?@\u001fP\u0015Q4,-\rR\u000bk@E\u0002\u0015\r1x\u0015WWPS&C]\u0012S(9\u0018A\u00191",
         "ciI\n_H8.\u0014\u001eoJn//\u0019\fB}*\u0011\u000bU\u0013aTC\u0016\u000eZzjQO_F\u0004",
         "x.\r;\u007f(vf\u000b.D=(3*&\u0000\u0019@U=\u0010u(9u+\u007f\u0015\u0013^b9\u0019\u00187nB<%-&]&\u0002\b\u000e=]u\b\u00046\u0014UN\b\u001b=7yB\u000f|\u00156b\\/1\r\u001f@p&\u001c|dJV\u001e/{:8O\u00029}<uC\u001apy)KZ\u001by'\u00038G\u0018\u001c=%hp\u0003A(;ef\u001f\u007f:b4za",
         "2cI<\u0010BpmB=q]`/v4\u000eX-z\u0004\u001d>a\u0010\u007fW\r+@\bF\u0005\u000b\u0016~'@Eg\u0001y/s\u0006,*wrFq\u000e\u0011S+Ca\r1[\u0011Ec\f\fZ5ze\u0006\u0018\u0003!yr\f\u0000v,eH3\u0017f\u0013Xt&J\u0006\bFt(\u000ef#3\u00050!q\u001esi*=h5Y{V\u001aT>c\u0005m\u0011Z6\u007f8",
         "H#\u0000\u0015w~\u000b;\u0018R\u0014#\u001a \u0018\u000bx\u0011JcES\u0014}\b%GP-{\u0010<\u0013l",
         "dV^+X/?\u0011\u0003?h?b\u0004^)\rDo\bY-\u0016z}Q\b1h(`\nA*V:9[]T",
         "JL\u0002\t+,\u000bT\u001f\u000fOq\u001d\n0\u0014\u0005.am#RpixK*\u00173F_c\t\u000b~_U{!*1)cM+\r\u0011nkk&6\u0013rst)P\u0013_~\\\u001a\b*HKB7\u001a1_SK7\u0002!m~l)Urk\u0000w!2=i\nA\u0016\u00155oML\n\u00157[\u0001j\u000b\u0016\u0006Wc^<ht,\u000bL\u0014\u0010v{U\u001b{Sw.[I\u0003Q p\f&",
         "Ov=m\u0003\u0006H!~h}\u0007Z0gq\u00115\u000eu?+}\u0007J yx\u0004^H%h\u0016\u0011\u0001V5y(\u0003X\u0007)\u0007",
         "J8J\u0001\u0016YD1\u0007\\(\u0019E|;QL\u0000@nQ\r\u0017\u001a]\u0000\u0006\bI\u0019VjZSS\u00048=_\rP\u000fRa\u0004\u0017Ma",
         "c\u001e\u000f5,\u00032\u0015\u0018jU\u00022\n\u001ap.\u0015_OO0?\u0017'M\u0018nhxdLM`:\u0000f\u001b\u00137U",
         "y;T\u0015\u000f0*=R\u0006b>:*\u0011'\u0013bD}3VSksV)\u0015\u0006\tMzQ\u0006\\9Yf[\u0007>?{`S\u0011>!XC\u000e\u0001R\u0014H]\u0000\u0017\u001b\u0011MW\u001b(\u0010\u001agH\u000f\\2*D~\u0004/\u0000\u0000vm\u0001\u000f\u0005\u001bH~\u000f\u0016#\u0015S\u007f\b\u0003\fc.X\u001a\u00168\u0002fdZW\u000b\n[b,lYc,l\u0005\u0014[4r;jW\u001d\"):SQ\u0005;}\u0006",
         "t\u0004g\u001bL\u00117\u001c\u007f\\/L&\u0007\u007f\u0005C~qG\"[\u0012)tDc^M\u0011$\u0011!\u0003/",
         "hXG|\u001b5fQ\n!%nw\u0011m|Y\rh\u0006J+L\u007fp\u001fTw%",
         "\u0019.\rg0~I{O:R#Km\u0011<>\u0011\u001f)IkmF\u001d)K1=>\u001f~\u0015fRy\u0019mM9j)L/\u0010[",
         "MC`-ya\u0007Rze\u00058\u0011A~ri\nG\u0000#*5]\u0010^\u007fl{c\u0002\u0007.p\u0005l\u0002C&i9&\u0013Yn\u0015",
         "\u0017\n\u0012qdR\u0012\u000b\u0001,X]G\u001e\u0003+1tVV6X:_\nKRI\u0012\u00050n\fN\u001dx\u0004r\u0007G\u0000d\f\n\u0013F=\u0000\u0015oSU\"^\bM\u0012N>\b\u0016BSS\u0017\t*[Rd:}UL4T:j\u0000]P/7t5|\u0001+;}0x\u001cmcf3u._f@+}$P6f(\u007f)\u0016c\u0000QX\u0001naW\u000f\u000fn-'AT\u000eW+?X\u00002",
         "_0\tFr~\u000e;\u001e\u0019\u000b\u007f\u000e$\u001c\u0003ph)+\r\u0014p\u0005XbK\u0013d}Z5\u0015D\u000b>[`\u001b\u0016s<\f>Ly",
         "\u001bAcg~\u0001\b\\(j\u001a\u0002Z\f?(*:\u001aX\t_U;3m\u0017YH$Jk\u0011Y\">)p\u0014Dg=){\u0010T}+;m>hj\u0005\u0004p\u0018^C\\\u001f_\u001f$K=Gb3Ig\"\u0014\u0019!~c78d\b{*!\u0015Fkx^\u0005;zl_EY$_c `6\u0012g\u0010!t\u001f7I\n\u0018!_LJ<`#\b\u0012\u001dSua\\\u000fM,b|\u0015\u000b ",
         "wxm+Dx'-/v&%%;qpJ\u0017tv/,\u0019@$$pnX~6}!r&,+&hi\u0018>rwt\u0017J#)>o)Xzx\"\u0011(\u0019<t%)xL~)G",
         "\u001a4\u0015 Tz\u00185]/&eI,E$JW\u001do\u001a\u007f\u001c\u0000[7N3OoE\"A'&pY.\u001c2HyA4UC",
         "t\\\u0014V\tR6R\u001fWhM&\u0010/Y0Mr`[v)\u0015My)\\PzWp,a\fglp.B7No|9|\fxn@\bb&a1z\u000bV'yEz\u001cl\u0016dSe)m\u0019ZHx>Z8d3\u0003U\u0005:slu\u001cmYvgA\u0004c*Kf\f\u0003Y0\u0015lQ(\\\u0005fjS'<\u0017E4E\tC\u0010Bm[e",
         "D\u0007\b\u0019tCF\u0006@\u0016\u0006\\\u0017\u001fX\u001djn@Y\u0003F;9K\u001dFBz\u0005\u0001\f\\\n\u0006\u0002\u0005\u001a\u0007F?\u0004\u001d\u0003Sz",
         "f6kx\u007f'}!f=\u00154b=m/|8[3m?x^>%p})g8=i)\u0015",
         "\u0018Skk\u001ex\u0000Ju7wk\u0016Xm8\u000bm\u00105g \u0015iQ\u000bn>\u00054j",
         "z\u001a\u0001g#\ncY\u0001cFXt\u00194k-V\u0013\u0007\u0012}9\\y\u0004\u0017;&6*\u000eCd?\u0006x\bDzF",
         "'a\fyl\u0010dy\u0014>\u000fMub\u0014gc\u007f\"%O9?(t}\u0015yq\u0016f$De\u000f",
         "\"Lk\u0019\\@\u007f\u0010v\u0001c@4_b\u0018[ah39>\u0007l|+V\"\u0004\u001c]\u0002V\u0004Yoz\u0019{5/_v#Z!1@$\u00129&;YR\u0001Y\u0000!b}\u000fl[\u0019\u007fh\u001f`#)gA(O]3]E\u001av!_E`\u0010t\u0019_~\u007f(\\\u0018\u0013x\"LW%&}~\u0002j[\u0001NW\u001eCeX\u001d\"\u0019i\u001dZJ|N\u0006^\u001c\\'O?X\u0004Ess",
         "5A\u0017\u0019=1)\u0019\u0016L[>dV\u001dD1\u0019(@]\\<\u0007!\u0001\u0019L\u0003\u0017pCkZ\u001c\u0006\u0002E\u001cie=-5br\u0016%*AwC:7,\u001aHd?\n07V@\u0001\u001b59jN\u000b=\u0003\u0005\u001dX\u0012'\u000bDvM'#8\u001bVF\u0015\u0019(\u001av^\u0001\nq'I\u001dg0,6v[0\u0006\u0013&| `cr\u0010HXb4,G'\u001bca\"\u0015_\u00194?uz",
         "I\u001cI\u0014L\u0007\n\u0004QS/Z\u001b\u001fQ\nChKS\bQ/S\u0015\u0002H\u0013\u0011ALSTmC\\\u0017\u001aOSQ\u0005F\u00061\u0001L^\u000f\u001d\u000f\u0013\u0015\u000f\u0013c\b\u0000\u0015Y\u000fSZ\u0006\u0012Gv",
         "cS\u0005\u0010~h3\u0006GM\u001c51\u0010\u0019Kp\u0007`]G\u0017,P&\u000f\u0013Gl3=U\u0002F\u001coc\u0010EN$?6R\u0018,",
         "5FYK:\u000ev^A\fYSgEAU5a0\u0002\u001a\u000bf6fZ@K'\bt\u0003\u0011WY",
         "t8\u00007g\u0001|&\u0012*\t\u0004);\u0003*e6\u007fw_|8a!:\u000f3g\u0018x8\n\"\t\r'&\u001a37\u001f~w\u0006M9\u001e'=\r-1\u00005 c",
         "\u001aA3{\u000fWYY+<l\nHB+e\u00008\u001f\u0002{8\\o\u001eA2=PV\u0018Y+il"
      };
      m = var6;
      String[] var7 = new String[138];
      var7[2] = "java/lang/Void";
      var7[4] = "java/lang/Integer";
      var7[5] = "java/lang/Boolean";
      var7[17] = "java/lang/Float";
      var7[19] = "java/lang/Double";
      var7[24] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FastFall";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to get in holes with ease.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "reversestep";
   }

   public enum MioEnum1382 implements MioContract1193 {
      PLAIN("Plain"),
      STRICT("Strict"),
      INSTANT("Instant");

      private final String m$$sagLHDyi4MCWcM1i1WlwZ0dOsUYFlQPOaLWU1ZPb6RgdNOXX67i7NODws8JbcbrkWkPMb3aGQD6zJt0CNcS2UglmqI96twmR3;

      MioEnum1382(String var3) {
         this.m$$sagLHDyi4MCWcM1i1WlwZ0dOsUYFlQPOaLWU1ZPb6RgdNOXX67i7NODws8JbcbrkWkPMb3aGQD6zJt0CNcS2UglmqI96twmR3 = var3;
      }

      @Override
      public String getName() {
         return this.m$$sagLHDyi4MCWcM1i1WlwZ0dOsUYFlQPOaLWU1ZPb6RgdNOXX67i7NODws8JbcbrkWkPMb3aGQD6zJt0CNcS2UglmqI96twmR3;
      }

      // $VF: synthetic method
      private static FastFallModule.MioEnum1382[] m$$RNZNW9VofIU0ECdux5ZozdAtEItdDVEzatPeuu5obk4z4cgGkGfGACwavchX1En8T6JWid5wpNUkTf1Q6CmntBbiBGU3cchuH() {
         return new FastFallModule.MioEnum1382[]{PLAIN, STRICT, INSTANT};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private FastFallModule m$$EmnAI9vM3Ame81ZPW8wA9uxhGkYhX5etL9Euc7665bbXH3OV5HZSORs172vFMJmY02gUolu0xSJ9tNcNdNPQ3dTzkCojaIF3x;

      public VisibilityRule01(FastFallModule var1) {
         this.m$$EmnAI9vM3Ame81ZPW8wA9uxhGkYhX5etL9Euc7665bbXH3OV5HZSORs172vFMJmY02gUolu0xSJ9tNcNdNPQ3dTzkCojaIF3x = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$EmnAI9vM3Ame81ZPW8wA9uxhGkYhX5etL9Euc7665bbXH3OV5HZSORs172vFMJmY02gUolu0xSJ9tNcNdNPQ3dTzkCojaIF3x.m$$5xfUNEIr5YdbyivFjCZmI5RW4RfxjiJQ9zObHPAqxeje8qLNf1uoLeVas9oQnV2DjLvkSt2CWSSzN2jcaWfvRadm41uEBukU7;
         return var2.getValue() == FastFallModule.MioEnum1382.PLAIN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
