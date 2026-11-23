package me.mioclient;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.SetCursorItemS2CPacket;
import net.minecraft.network.packet.s2c.play.SetPlayerInventoryS2CPacket;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class AntiCheatModule extends MioType0844 {
   public static SpeedMineModule m$$YBzDpTZyhesxquh4GeWmjmIAtF0wB3Qfl99B8rK4juE3WxP10w2pGRjienMPHG5fBDYb6nQmY2WrY0H04yUCXWSJkdnIdc4YB;
   public static VelocityModule m$$CjEzNLWO5VIiVtusNtQSaG2Phv0T4FCj0kAkBIBe25t1gDRuXqkyf7AAhBI0gKujHxfHm4MXknIN3b1mPqLlIKqI9Y2srNbY9;
   public static final float m$$SffF3bMyZBrql7ZIrTAI7JEOJCVHGBUfDIW4SfQNQPmsy7uJeU4XOvALnAxv8K2NEedLTbcpuwqzElstg3cYUQuVL7l6CZC6f;
   public MioType0042 m$$JTFgqfKjgO3HVnF0WYluJLdvcQo80puAHndGm5zABLa9NkALiwZNOROS6cIDBNaXfWshPuRBKFMqPMNorWrl9kQPkssNUSuJd;
   private MioType0042 m$$kESYYlQK4Ji78DshJ2uDZCSz9RDTHJVl7Hil6tI9LWx3TMOektfG4jL31u86O7SEjidLlVwTmwkNW1kkf6k5PJMEb2rBceVHC;
   public MioType0042 m$$19JlwPpFe0yh7HLqaYecJz9uxpc2k2PsEP3zG97vrkcgZGOw3qd8sHh0DI8yxsC5PKmL15Z0wsvGvuvJ8FUcHzauoH69HIS9U;
   public MioType0042 m$$WHudDYaraxgtmzkvWE9MNbndvOkx2zrqGyOG65YOpVmv2p0JamPARSYIr7FGsizV1C78ZBg5fCu087PQlUJZup5dW9hQcZKE9;
   public MioType0042 m$$mS3CNl8dEMB2b7BbZ7t13v4NuSxCDPRg1F6IvS5zunsZlDqpqWCx43xpEUbk8XyoksYzkLpzw8RFQnf4oXl2s7F2bKPW1ZL68;
   public MioType0042 m$$PNroDcVD5xhm9MVITSXVC7ywvCfqAWfCWRNIlHim2WlhcuLyhcy8z4DRTPZQD0FaV28dKtAR8xBv0WRUT8DXiqDsbj5CCtDZr;
   public MioType0042 m$$I7PDZHF6N3rQPhprVguMHeBcAHBq5pclAtz5l1vF7tR6SKlDwDCd16Z1o5FHX3lb2ZGyVJcjQ802TB2qkh7iuUBL5tBhZpmCs;
   public MioType0042 m$$J45aiz3r6mnO6q2WLzGCm7Mm7X3YZSmUWJa4eN3igPnEiJd8xm9Xz8IS0qbzL75rLEdid1lboJPyvXV7tzfj7WiSGUB8BIx10;
   public MioType0042 m$$AzULV9isOtuVJyZvJWI6a7WY4Ij3GYKjVO5jYH7yp9hmbLD5ibqlXqNq2TtW2kRWbWEe2qdoFz9QaneyKM74GDRVIeDPRJFhY;
   public MioType0042 m$$GfQuvgVIiI1L9Jpl6UFmijYHoChVCjy7KoqLXiQ7o1WGYRgE514W1YYtUzvCBs2e9qTvN2D1KrsZaZhw0Q42V98PQ2wwQCRGf;
   public MioType0042 m$$pY58YTwIKYGo2KtkkpCnb1PHNNomBYPcVgraPkKaiS6PV4W7366NJSGNMGIHAw10RIZ6MVPfeE82AzX7o3NZVnIOYNQC9mgCs;
   public MioType0042 m$$nKQdEsoEo5JOKmmJW1OREGGK7IBX6SeasJu8KINBx2xaXTLGBBYI94EDwwOJNw47y2vBl7gW82AYAFWIJsE2fbA9RLZCkTdzM;
   public MioType0042 m$$bDsZ1L2IOIXQf17uUwc9CyQgSG6OXcDQN79wkLwIVuyCPFWb2Hs7mZiriw8PdcWb8gydtR2jpuU9K1CKrzxLKYqeRvujKdjrt;
   private final MioType1675 m$$rxD2wKHSWSt7fBh03B69TELECqKuYPZybI7590CqerGVHrHxJihUSstz65YKiwVMNd9ADuN5w3QMBG75thd1jUupjtepmP0O7;
   private final MioType0219 m$$Apfm3bMPoC8k9PTIFPQsqmMTaDksMOU5H8RYeLOb1U8AhWxXhEFE6XstfJ11ulApNZtNBw7h6KzGSMf6QS29H7ZgMY2fwJHAV;
   private boolean m$$xdhb2jZzrxd2djaQ3OCthfohupLtct7npcchrAu0N96D0pwLPwDo6gaCK9qm1RsRa6QyTbd40QzCAgaxMRu1WvIxym8bgH73g;
   private boolean m$$oKnhVVEWRMckma3HNo674v3zI652hTMR00SvnQoLviSsDSurEAJLDRG3Mh6UR8KVzq3KNlfMa34qRlVraousYvpT4VoKNMOKB;
   private boolean m$$mx5JetNWDVJeqzjgTLUS9FvxveJ83gIQdqhQbodkLAO3CK8BQxS0KfYrCAbYG3Q1Eu8WpzKizE9cB2QqjqlJqGHylHRALjkW8;
   private int m$$S3HE5UTNIB76Xi52QZRRmFlcPHZ1Kb6kFus8n2yg2w7v4vuSwMVKS3BIPQTIciuWUIYsfTqIWl3QnASVDKooW9aBMSzyFXLSx;
   protected boolean m$$ynamFmNKyXzdazB3tqC2HDRX95zAq829HoRTi1YsdSsGEJC5KYxzi7O4VMlvHobWVdskj3tlENV10xz5EXdlLfwk1hNJSnTws;
   private static int protectionSeed = 1303399054;
   private static final String[] g;
   private static final String[] h;
   private static final long[] i;
   private static final Integer[] j;
   private static final long[] m;
   private static final Long[] n;
   private static final Object[] q;
   private static final String[] r;

   public AntiCheatModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.CLIENT);
      AntiCheatModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$rxD2wKHSWSt7fBh03B69TELECqKuYPZybI7590CqerGVHrHxJihUSstz65YKiwVMNd9ADuN5w3QMBG75thd1jUupjtepmP0O7 = new MioType1675(this);
      this.m$$Apfm3bMPoC8k9PTIFPQsqmMTaDksMOU5H8RYeLOb1U8AhWxXhEFE6XstfJ11ulApNZtNBw7h6KzGSMf6QS29H7ZgMY2fwJHAV = new MioType0219(this);
      AntiCheatModule var3 = this;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
      MioType0042 var10000 = this.m$$J45aiz3r6mnO6q2WLzGCm7Mm7X3YZSmUWJa4eN3igPnEiJd8xm9Xz8IS0qbzL75rLEdid1lboJPyvXV7tzfj7WiSGUB8BIx10;
      Runnable var5 = this::m$$5pTnEYmNG9nwDmkfLH4D12fviQqmmnJcuFzrDG3EgJXSVIkGIhPQdIHuW0DtS8PJYYGjyrbBEDmSyLF6nzSqC5ylnB401le3t;
      MioType0042 var4 = var10000;
      var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5);
      var10000 = this.m$$I7PDZHF6N3rQPhprVguMHeBcAHBq5pclAtz5l1vF7tR6SKlDwDCd16Z1o5FHX3lb2ZGyVJcjQ802TB2qkh7iuUBL5tBhZpmCs;
      Runnable var7 = this::m$$5pTnEYmNG9nwDmkfLH4D12fviQqmmnJcuFzrDG3EgJXSVIkGIhPQdIHuW0DtS8PJYYGjyrbBEDmSyLF6nzSqC5ylnB401le3t;
      MioType0042 var6 = var10000;
      var6.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7);
      var10000 = this.m$$mS3CNl8dEMB2b7BbZ7t13v4NuSxCDPRg1F6IvS5zunsZlDqpqWCx43xpEUbk8XyoksYzkLpzw8RFQnf4oXl2s7F2bKPW1ZL68;
      Runnable var9 = this::m$$sflLkP8jwSp7y0SLVeaL4DSSczMn8FqMNn53lbFgY6Ec43w9eNM4ObEBqwjKvxdnu0Up8elMKY9AIztHCQGBgZcWF3tIXi7aW;
      MioType0042 var8 = var10000;
      var8.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var9);
      var10000 = this.m$$nKQdEsoEo5JOKmmJW1OREGGK7IBX6SeasJu8KINBx2xaXTLGBBYI94EDwwOJNw47y2vBl7gW82AYAFWIJsE2fbA9RLZCkTdzM;
      String var10001 = recoveredText$2();
      int var12 = 1473752668;
      String var11 = var10001;
      MioType0042 var10 = var10000;
      var10.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var11, var12);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1574 var1) {
      this.m$$xdhb2jZzrxd2djaQ3OCthfohupLtct7npcchrAu0N96D0pwLPwDo6gaCK9qm1RsRa6QyTbd40QzCAgaxMRu1WvIxym8bgH73g = false;
      this.m$$oKnhVVEWRMckma3HNo674v3zI652hTMR00SvnQoLviSsDSurEAJLDRG3Mh6UR8KVzq3KNlfMa34qRlVraousYvpT4VoKNMOKB = false;
      MioType0530 var10000 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
      Runnable var10001 = this::m$$5pTnEYmNG9nwDmkfLH4D12fviQqmmnJcuFzrDG3EgJXSVIkGIhPQdIHuW0DtS8PJYYGjyrbBEDmSyLF6nzSqC5ylnB401le3t;
      byte var4 = 5;
      Runnable var3 = var10001;
      MioType0530 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerActionC2SPacket var2) {
         PlayerActionC2SPacket var5 = var2;
         if (var5.getAction() == Action.START_DESTROY_BLOCK) {
            MioType0042 var6 = this.m$$mS3CNl8dEMB2b7BbZ7t13v4NuSxCDPRg1F6IvS5zunsZlDqpqWCx43xpEUbk8XyoksYzkLpzw8RFQnf4oXl2s7F2bKPW1ZL68;
            if (var6.getValue() == MioEnum0915.GRIM_STRICT) {
               MioType1552.MioType1555 var7 = var1;
               Packet var8 = var7.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
               MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8);
            }
         }
      }

      int var10 = -780296236;
      AntiCheatModule var9 = this;
      if (var9.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var10)) {
         MioType0042 var11 = this.m$$kESYYlQK4Ji78DshJ2uDZCSz9RDTHJVl7Hil6tI9LWx3TMOektfG4jL31u86O7SEjidLlVwTmwkNW1kkf6k5PJMEb2rBceVHC;
         Boolean var12 = (Boolean)var11.getValue();
         if (var12) {
            MioType0219 var10000 = this.m$$Apfm3bMPoC8k9PTIFPQsqmMTaDksMOU5H8RYeLOb1U8AhWxXhEFE6XstfJ11ulApNZtNBw7h6KzGSMf6QS29H7ZgMY2fwJHAV;
            MioType1552.MioType1555 var13 = var1;
            Packet var15 = var13.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
            MioType0219 var14 = var10000;
            if (var14.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var15)) {
               MioType1552.MioType1555 var16 = var1;
               var16.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerActionC2SPacket var2) {
         MioType1552.MioType1555 var5 = var1;
         if (!var5.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            PlayerActionC2SPacket var6 = var2;
            if (var6.getAction() == Action.START_DESTROY_BLOCK) {
               PlayerActionC2SPacket var8 = var2;
               AntiCheatModule var7 = this;
               var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8);
            }

            PlayerActionC2SPacket var9 = var2;
            if (var9.getAction() == Action.STOP_DESTROY_BLOCK) {
               MioType0042 var10 = this.m$$mS3CNl8dEMB2b7BbZ7t13v4NuSxCDPRg1F6IvS5zunsZlDqpqWCx43xpEUbk8XyoksYzkLpzw8RFQnf4oXl2s7F2bKPW1ZL68;
               if (var10.getValue() == MioEnum0915.GRIM) {
                  ThreadLocalRandom var10000 = ThreadLocalRandom.current();
                  byte var12 = 50;
                  ThreadLocalRandom var11 = var10000;
                  int var22 = var11.nextInt(var12) + 500;
                  Action var23 = Action.ABORT_DESTROY_BLOCK;
                  PlayerActionC2SPacket var13 = var2;
                  BlockPos var10001 = var13.getPos();
                  byte var17 = 0;
                  int var16 = var22;
                  byte var15 = 0;
                  BlockPos var14 = var10001;
                  var10001 = var14.add(var15, var16, var17);
                  PlayerActionC2SPacket var18 = var2;
                  Direction var21 = var18.getDirection();
                  BlockPos var20 = var10001;
                  Action var19 = var23;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20, var21);
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      int var8 = -780296236;
      AntiCheatModule var7 = this;
      if (var7.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var8)) {
         MioType1552.MioType1554 var9 = var1;
         if (var9.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CloseScreenS2CPacket var2) {
            CloseScreenS2CPacket var10 = var2;
            if (var10.getSyncId() == 0) {
               MioType1552.MioType1554 var11 = var1;
               var11.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            }
         }

         MioType1552.MioType1554 var12 = var1;
         if (var12.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof InventoryS2CPacket var36) {
            InventoryS2CPacket var13 = var36;
            List var10000 = var13.contents();
            Consumer<ItemStack> lambdaLocal15 = this::m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5;
            List var14 = var10000;
            var14.forEach(lambdaLocal15);
            InventoryS2CPacket var16 = var36;
            ItemStack var18 = var16.cursorStack();
            AntiCheatModule var17 = this;
            var17.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var18);
         }

         MioType1552.MioType1554 var19 = var1;
         if (var19.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ScreenHandlerSlotUpdateS2CPacket var37
            )
          {
            ScreenHandlerSlotUpdateS2CPacket var20 = var37;
            ItemStack var22 = var20.getStack();
            AntiCheatModule var21 = this;
            var21.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var22);
         }

         MioType1552.MioType1554 var23 = var1;
         if (var23.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof SetPlayerInventoryS2CPacket var38
            )
          {
            SetPlayerInventoryS2CPacket var45 = var38;

            try {
               SetPlayerInventoryS2CPacket var24 = var45;
               var24.slot();
            } catch (Throwable var35) {
               throw new MatchException(var35.toString(), var35);
            }

            var45 = var38;

            net.minecraft.item.ItemStack var47;
try {
               SetPlayerInventoryS2CPacket var25 = var45;
               var47 = var25.contents();
            } catch (Throwable var34) {
               throw new MatchException(var34.toString(), var34);
            }

            ItemStack var6 = var47;
            ItemStack var4 = var6;
            ItemStack var27 = var4;
            AntiCheatModule var26 = this;
            var26.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var27);
         }

         MioType1552.MioType1554 var28 = var1;
         if (var28.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof SetCursorItemS2CPacket var39
            )
          {
            SetCursorItemS2CPacket var48 = var39;

            net.minecraft.item.ItemStack var49;
try {
               SetCursorItemS2CPacket var29 = var48;
               var49 = var29.contents();
            } catch (Throwable var33) {
               throw new MatchException(var33.toString(), var33);
            }

            ItemStack var44 = var49;
            ItemStack var42 = var44;
            ItemStack var31 = var42;
            AntiCheatModule var30 = this;
            var30.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var31);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      int var3 = 2002863986;
      AntiCheatModule var2 = this;
      if (var2.m$$9DPeNCqCZzAvvEcUwWbIuffvSOgNiEjfQs6iGuf1eZcm1SF8K3vCpJTQ9lwlWq7VUpfEfb6CT8kADoDYwZPUdBXUgwFMSgzf6(var3)) {
         this.m$$S3HE5UTNIB76Xi52QZRRmFlcPHZ1Kb6kFus8n2yg2w7v4vuSwMVKS3BIPQTIciuWUIYsfTqIWl3QnASVDKooW9aBMSzyFXLSx = 3;
      }

      if (this.m$$S3HE5UTNIB76Xi52QZRRmFlcPHZ1Kb6kFus8n2yg2w7v4vuSwMVKS3BIPQTIciuWUIYsfTqIWl3QnASVDKooW9aBMSzyFXLSx > 0) {
         this.m$$S3HE5UTNIB76Xi52QZRRmFlcPHZ1Kb6kFus8n2yg2w7v4vuSwMVKS3BIPQTIciuWUIYsfTqIWl3QnASVDKooW9aBMSzyFXLSx--;
         if (this.m$$S3HE5UTNIB76Xi52QZRRmFlcPHZ1Kb6kFus8n2yg2w7v4vuSwMVKS3BIPQTIciuWUIYsfTqIWl3QnASVDKooW9aBMSzyFXLSx == 0) {
            int var6 = 1283725381;
            boolean var5 = true;
            MioType1463 var4 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
            var4.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var5, var6);
            int var9 = 1283725381;
            boolean var8 = false;
            MioType1463 var7 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
            var7.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var8, var9);
         }
      }

      int var10 = -2002170807;
      this.m$$mx5JetNWDVJeqzjgTLUS9FvxveJ83gIQdqhQbodkLAO3CK8BQxS0KfYrCAbYG3Q1Eu8WpzKizE9cB2QqjqlJqGHylHRALjkW8 = MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(
         var10
      );
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PlayerActionC2SPacket var1) {
      MioType0042 var4 = this.m$$mS3CNl8dEMB2b7BbZ7t13v4NuSxCDPRg1F6IvS5zunsZlDqpqWCx43xpEUbk8XyoksYzkLpzw8RFQnf4oXl2s7F2bKPW1ZL68;
      if (var4.getValue() == MioEnum0915.GRIM_STRICT) {
         int var5 = 1079249820;
         int var2 = MioType1000.m$$7OsbogrPnWsOIIG7ktJfl7wFZglrBSzUIDmwXZt1yCrD7H7OfxdlqNkWbwYJ3a7WqnfGKWYkWSF9ZmgDg1Wz7ThlNzqfwF1pA(var5);
         Action var10002 = Action.STOP_DESTROY_BLOCK;
         PlayerActionC2SPacket var6 = var1;
         BlockPos var10003 = var6.getPos();
         PlayerActionC2SPacket var7 = var1;
         PlayerActionC2SPacket var3 = new PlayerActionC2SPacket(var10002, var10003, var7.getDirection(), var2);
         PlayerActionC2SPacket var8 = var1;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Packet)var8);
         PlayerActionC2SPacket var9 = var3;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Packet)var9);
         PlayerActionC2SPacket var10 = var3;
         MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var10);
      } else {
         this.m$$xdhb2jZzrxd2djaQ3OCthfohupLtct7npcchrAu0N96D0pwLPwDo6gaCK9qm1RsRa6QyTbd40QzCAgaxMRu1WvIxym8bgH73g = true;
      }
   }

   private void m$$sflLkP8jwSp7y0SLVeaL4DSSczMn8FqMNn53lbFgY6Ec43w9eNM4ObEBqwjKvxdnu0Up8elMKY9AIztHCQGBgZcWF3tIXi7aW() {
      AntiCheatModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var3 = -780296236;
         AntiCheatModule var2 = this;
         if (var2.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var3)) {
            MioType0042 var4 = this.m$$mS3CNl8dEMB2b7BbZ7t13v4NuSxCDPRg1F6IvS5zunsZlDqpqWCx43xpEUbk8XyoksYzkLpzw8RFQnf4oXl2s7F2bKPW1ZL68;
            if (var4.getValue() == MioEnum0915.GRIM_STRICT) {
               MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               if (!var5.isInSingleplayer()) {
                  if (!this.m$$xdhb2jZzrxd2djaQ3OCthfohupLtct7npcchrAu0N96D0pwLPwDo6gaCK9qm1RsRa6QyTbd40QzCAgaxMRu1WvIxym8bgH73g) {
                     return;
                  }

                  String var6 = recoveredText$3();
                  MutableText var10000 = Text.literal(var6);
                  MioType0941.MioEnum0942 var9 = MioType0941.MioEnum0942.HIGH;
                  MessageSignatureData var8 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
                  MutableText var7 = var10000;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var7, var8, var9);
                  return;
               }
            }
         }
      }
   }

   private void m$$5pTnEYmNG9nwDmkfLH4D12fviQqmmnJcuFzrDG3EgJXSVIkGIhPQdIHuW0DtS8PJYYGjyrbBEDmSyLF6nzSqC5ylnB401le3t() {
      MioType0042 var2 = this.m$$J45aiz3r6mnO6q2WLzGCm7Mm7X3YZSmUWJa4eN3igPnEiJd8xm9Xz8IS0qbzL75rLEdid1lboJPyvXV7tzfj7WiSGUB8BIx10;
      if (var2.getValue() == MioEnum1289.SILENT) {
         MioType0042 var3 = this.m$$I7PDZHF6N3rQPhprVguMHeBcAHBq5pclAtz5l1vF7tR6SKlDwDCd16Z1o5FHX3lb2ZGyVJcjQ802TB2qkh7iuUBL5tBhZpmCs;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            if (!var5.isInSingleplayer()) {
               int var6 = 1544213453;
               if (MioType0684.m$$ZnTxgT3x2u3ZKnZFztYUzSSKykLWIIPF99xQEq9MdDgUo4UYH47QtQk1v2T3uiEaGhd1C1ZTmMZ6rNvMTQ6Lqq0fCtT4nSdnd(var6)) {
                  int var7 = 1278209335;
                  MioContract0627 var8 = MioType0684.m$$0Y2KlTjiZweEQlNQw7lwjSQv7AcANYj1LCWaSKXPbTEfYDzHkyjFlLvkmjSptWmXGHez7L0kHOr002NBNyYrmmBThiZKAs6tv(var7);
                  if (var8.olderEq_1_20_6()) {
                     return;
                  }
               }

               if (this.m$$oKnhVVEWRMckma3HNo674v3zI652hTMR00SvnQoLviSsDSurEAJLDRG3Mh6UR8KVzq3KNlfMa34qRlVraousYvpT4VoKNMOKB) {
                  return;
               }

               MioType1088 var10000 = MioClient.m$$j35BCGx0n9z1zfwMPxtSIXyBKGMzWVqehts7hnixhakgOWNgxkcDo5dzGLI4P1fk7XHULOXTmO5dsw1d2soKKQSWzvGqGjEYq;
               String var10001 = recoveredText$4();
               String var11 = recoveredText$5();
               String var10 = var10001;
               MioType1088 var9 = var10000;
               String var1 = var9.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var10, var11);
               String var12 = var1;
               MutableText var16 = Text.literal(var12);
               MioType0941.MioEnum0942 var15 = MioType0941.MioEnum0942.HIGH;
               MessageSignatureData var14 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
               MutableText var13 = var16;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var13, var14, var15);
               this.m$$oKnhVVEWRMckma3HNo674v3zI652hTMR00SvnQoLviSsDSurEAJLDRG3Mh6UR8KVzq3KNlfMa34qRlVraousYvpT4VoKNMOKB = true;
               return;
            }
         }
      }
   }

   private boolean m$$9DPeNCqCZzAvvEcUwWbIuffvSOgNiEjfQs6iGuf1eZcm1SF8K3vCpJTQ9lwlWq7VUpfEfb6CT8kADoDYwZPUdBXUgwFMSgzf6(int var1) {
      MioType0042 var2 = this.m$$I7PDZHF6N3rQPhprVguMHeBcAHBq5pclAtz5l1vF7tR6SKlDwDCd16Z1o5FHX3lb2ZGyVJcjQ802TB2qkh7iuUBL5tBhZpmCs;
      Boolean var3 = (Boolean)var2.getValue();
      if (!var3) {
         return false;
      }

      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (var4.isSneaking()) {
         return false;
      }

      int var5 = (398577933 ^ var1 << 3) + 5091402 ^ var1;
      int var6 = Integer.reverse(var5) - protectionSeed;
      if (MioType0684.m$$ZnTxgT3x2u3ZKnZFztYUzSSKykLWIIPF99xQEq9MdDgUo4UYH47QtQk1v2T3uiEaGhd1C1ZTmMZ6rNvMTQ6Lqq0fCtT4nSdnd(var6)) {
         int var7 = (
               (((187486013 ^ protectionSeed + var1) >>> 7 | (187486013 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                  | (((187486013 ^ protectionSeed + var1) >>> 7 | (187486013 ^ protectionSeed + var1) << 25) ^ var1) << 29
            )
            ^ protectionSeed;
         MioContract0627 var8 = MioType0684.m$$0Y2KlTjiZweEQlNQw7lwjSQv7AcANYj1LCWaSKXPbTEfYDzHkyjFlLvkmjSptWmXGHez7L0kHOr002NBNyYrmmBThiZKAs6tv(var7);
         if (!var8.olderEq_1_21_5()) {
            if (this.m$$mx5JetNWDVJeqzjgTLUS9FvxveJ83gIQdqhQbodkLAO3CK8BQxS0KfYrCAbYG3Q1Eu8WpzKizE9cB2QqjqlJqGHylHRALjkW8) {
               int var9 = (-1850609544 ^ var1 >>> 4) - -918628924 ^ protectionSeed & var1;
               if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var9)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public boolean m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(int var1) {
      MioType0042 var2 = this.m$$JTFgqfKjgO3HVnF0WYluJLdvcQo80puAHndGm5zABLa9NkALiwZNOROS6cIDBNaXfWshPuRBKFMqPMNorWrl9kQPkssNUSuJd;
      Boolean var3 = (Boolean)var2.getValue();
      return var3;
   }

   public boolean m$$NlKicwVWEn0JiAA7ngBuOIsenfLvJRhQtseflQZiXenh1zUuqWUNMVi9dDVOaXu4prygeY9JwmZpUk5EbiUDT9yWJHHWKF1tQ(int var1) {
      int var3 = (-797008428 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216;
      AntiCheatModule var2 = this;
      if (var2.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var3)) {
         int var5 = ((-1763690657 + var1 >>> 15 | -1763690657 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         AntiCheatModule var4 = this;
         if (var4.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var5)) {
            MioType0042 var6 = this.m$$kESYYlQK4Ji78DshJ2uDZCSz9RDTHJVl7Hil6tI9LWx3TMOektfG4jL31u86O7SEjidLlVwTmwkNW1kkf6k5PJMEb2rBceVHC;
            Boolean var7 = (Boolean)var6.getValue();
            if (var7) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Packet var1, int var2) {
      Packet var4 = var1;
      MioType0219 var3 = this.m$$Apfm3bMPoC8k9PTIFPQsqmMTaDksMOU5H8RYeLOb1U8AhWxXhEFE6XstfJ11ulApNZtNBw7h6KzGSMf6QS29H7ZgMY2fwJHAV;
      return var3.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var4);
   }

   public boolean m$$HOe9QSdvFlrCY0xlzu9Vulbj8QYGUaioq8C0jtFcmQ2QOPGOKiaI3R4Ljqp3E0bPN4JlOb0xVHIli9B9uPH0jVNNnkEJrtb0t(int var1) {
      int var2 = -609342356;
      int var10001 = (Integer.reverseBytes(var2) ^ var1 - 37) + 43 << 16;
      int var3 = -609342356;
      int var4 = (var10001 | (Integer.reverseBytes(var3) ^ var1 - 37) + 43 >>> 16) ^ 1303399095;
      int var6 = Integer.reverse(var4) - 37;
      AntiCheatModule var5 = this;
      if (var5.m$$NlKicwVWEn0JiAA7ngBuOIsenfLvJRhQtseflQZiXenh1zUuqWUNMVi9dDVOaXu4prygeY9JwmZpUk5EbiUDT9yWJHHWKF1tQ(var6)) {
         MioType0219 var10000 = this.m$$Apfm3bMPoC8k9PTIFPQsqmMTaDksMOU5H8RYeLOb1U8AhWxXhEFE6XstfJ11ulApNZtNBw7h6KzGSMf6QS29H7ZgMY2fwJHAV;
         int var8 = ((-1878162173 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var1) & 0xFF);
         MioType0219 var7 = this.m$$Apfm3bMPoC8k9PTIFPQsqmMTaDksMOU5H8RYeLOb1U8AhWxXhEFE6XstfJ11ulApNZtNBw7h6KzGSMf6QS29H7ZgMY2fwJHAV;
         MioType0219.MioType0220 var10 = var7.m$$yOeOdfCuf2QhWoQQD3IWt6zmryJ8bjz2nceharwqNVwHe9MJQBjBYAESCMsu0ie4p0YmTq5d1gYSCgMw8ruTIHKlrCySYHbIo(var8);
         MioType0219 var9 = var10000;
         if (var9.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10)) {
            return true;
         }
      }

      return false;
   }

   public int m$$PfFaiI8knDM3ky7jbykLhMBvOpDZlkd3RTNJwsh0YYUYRPxUjheF7dlUxngaklNCaxLMyvzYPe60jr8bLUHwv2d4dcMK3J0Yc(int var1) {
      MioType0219 var10000 = this.m$$Apfm3bMPoC8k9PTIFPQsqmMTaDksMOU5H8RYeLOb1U8AhWxXhEFE6XstfJ11ulApNZtNBw7h6KzGSMf6QS29H7ZgMY2fwJHAV;
      int var3 = 125804535;
      MioType0219 var2 = this.m$$Apfm3bMPoC8k9PTIFPQsqmMTaDksMOU5H8RYeLOb1U8AhWxXhEFE6XstfJ11ulApNZtNBw7h6KzGSMf6QS29H7ZgMY2fwJHAV;
      MioType0219.MioType0220 var5 = var2.m$$yOeOdfCuf2QhWoQQD3IWt6zmryJ8bjz2nceharwqNVwHe9MJQBjBYAESCMsu0ie4p0YmTq5d1gYSCgMw8ruTIHKlrCySYHbIo(var3);
      MioType0219 var4 = var10000;
      return var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
   }

   public int m$$JC5eqY4pcXbOPKDj836MIW0NvgIs69Ux40ip4lssvbliZ4dlWL0CUvcuGcY35rQbUkDKRfhaH0C96ogoGVsAvA9fWkYpi2dUd(int var1) {
      int var3 = 125804535;
      MioType0219 var2 = this.m$$Apfm3bMPoC8k9PTIFPQsqmMTaDksMOU5H8RYeLOb1U8AhWxXhEFE6XstfJ11ulApNZtNBw7h6KzGSMf6QS29H7ZgMY2fwJHAV;
      MioType0219.MioType0220 var4 = var2.m$$yOeOdfCuf2QhWoQQD3IWt6zmryJ8bjz2nceharwqNVwHe9MJQBjBYAESCMsu0ie4p0YmTq5d1gYSCgMw8ruTIHKlrCySYHbIo(var3);
      return var4.b();
   }

   public boolean m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(int var1) {
      MioType0042 var2 = this.m$$I7PDZHF6N3rQPhprVguMHeBcAHBq5pclAtz5l1vF7tR6SKlDwDCd16Z1o5FHX3lb2ZGyVJcjQ802TB2qkh7iuUBL5tBhZpmCs;
      Boolean var3 = (Boolean)var2.getValue();
      return var3;
   }

   public boolean m$$7sYgLZcQcnO9ic3IcZYOonk2RaMtM3K6RI0HHPFIGkZs1ETHShEYCcEVJ7qs9HixBpDmvnZLKyr9mNWFGdaCJ5VbH8YrnfV9J(int var1) {
      MioType0042 var2 = this.m$$PNroDcVD5xhm9MVITSXVC7ywvCfqAWfCWRNIlHim2WlhcuLyhcy8z4DRTPZQD0FaV28dKtAR8xBv0WRUT8DXiqDsbj5CCtDZr;
      return var2.getValue() == MioEnum0541.PAPER;
   }

   public MioType1675 m$$U45OvRARFvDbz6bZIGwYtDPakD3amzRn7h4Aa5crdBjTWP6kpfm6lcbl42x1XYL1tIDm2GKU7XRF1dxhyJGM5toaD1OYuLnGP(int var1) {
      return this.m$$rxD2wKHSWSt7fBh03B69TELECqKuYPZybI7590CqerGVHrHxJihUSstz65YKiwVMNd9ADuN5w3QMBG75thd1jUupjtepmP0O7;
   }

   private void m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(ItemStack var1) {
      if (var1 != null) {
         ItemStack var5 = var1;
         if (!var5.isEmpty()) {
            ComponentType var7 = DataComponentTypes.BUNDLE_CONTENTS;
            ItemStack var6 = var1;
            BundleContentsComponent var2 = (BundleContentsComponent)((ComponentHolder)var6).get(var7);
            ComponentType var9 = DataComponentTypes.CONTAINER;
            ItemStack var8 = var1;
            ContainerComponent var3 = (ContainerComponent)((ComponentHolder)var8).get(var9);
            if (var2 != null) {
               List var10000 = var2.stacks;
               Consumer<ItemStack> lambdaLocal11 = this::m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5;
               List var10 = var10000;
               var10.forEach(lambdaLocal11);
               BundleContentsComponent var12 = var2;
               Stream var13 = var12.stream();
               List var14 = var13.toList();
               List var4 = var14.reversed();
               ComponentType var10001 = DataComponentTypes.BUNDLE_CONTENTS;
               BundleContentsComponent var17 = new BundleContentsComponent(var4);
               ComponentType var16 = var10001;
               ItemStack var15 = var1;
               var15.set(var16, var17);
            } else if (var3 != null) {
               DefaultedList var20 = var3.stacks;
               Consumer<ItemStack> lambdaLocal19 = this::m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5;
               DefaultedList var18 = var20;
               ((Iterable)var18).forEach(lambdaLocal19);
            }

            return;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static void g() {
      q[0] = "oD\u0002)W\u0014oD\u0015u[\u001bu\u000f\u0015k[\u000er~O?\tI";
      q[1] = "T-9\u0007|,T-.[p#Nf.Ep6I\u0017|\u001e(|";
      q[2] = "s{*QAKs{=\rMDi0=\u0013MQnAlI\u0018\u001b";
      q[3] = ">\u0014-=\u0006, \u001c7rd0'\u0001";
      q[4] = "\b'\u001158]\u0006.V=?FK/\u001b|\u0005\n\u0011\u0005n\u0017=\\T\u000b\r;\u000b@2\u0003H>+U\u0017)\u00071\u001eyS\u0015\u0006,\u0019f<3v-\u0002}\u0012\u0005q\u000b\u000b`\u000e\u0003\u0006\u0012\t^\"8s\f\u0002P\\5Pj5K\u001d\u0010\\!bD6\u0003W+\u0014\n\u000b$G\u001e\u0014C\u0007)i:=\u00026\u000e\f>\u0001\\43T\u0001\u0005";
      q[5] = int.class;
      r[5] = "java/lang/Integer";
      q[6] = boolean.class;
      r[6] = "java/lang/Boolean";
      q[7] = "R\u0013F\u007f-\bR\u0013Q#!\u0007HXQ=!\u0012O)\u0000gtT";
      q[8] = "Wqp\\L6Iyj\u0013\u00046SsrT\r-\u0013SiS\u00116Put";
      q[9] = void.class;
      r[9] = "java/lang/Void";
      q[10] = "\u0006B)Hdw\bKn@clEJ#\u0001<U=U4@GB\f\u007fsh[r\n\u001fSg].\bOE|\u007f`(\u0010F\u001cHb.CQV`t\u001erR`k~Y\u0013B\u0015ci\u0007\u0016dVa/\u001a\u0013Si8Z\u0019j0M\u007fO\"\u0016c\\Jl'bWWt_<kuw`|]Cj`bp/\u001f\u007f\u0012d";
      q[11] = "G'\u0017Yc\u0016I.PQd\r\u0004/\u001d\u0010y\u0016}#NQiA\u001b*Oc\\ND\u0012m@\u007f8hr]M}5\u00120JBf\u001cC\n\bDcJf\u0000nVC\u0017\u001b{_\u0007;3C1iu]\u0015y;cGz+D tSg\u0018ss\n\fRN\u001c\f\u007f\u0005RHs3lxp\u000bB\u000fL@\u007f-\u001e \u000bR2";
      q[12] = "B\\I%b~B\\^ynqX\u0017^gnd_f\u000f>6!";
      q[13] = "8\fe lE8\fr|`J\"Grb`_%6#84\u001f";
      q[14] = "-bE\u0014\u001fa-bRH\u0013n7)RV\u0013{0X\b\u0002A=";
      q[15] = "^R\tqZ\u001cU]\u0018> \u0018F\\\bq\u0016\u001cQ";
      q[16] = "\u001dX\u0007,w#\u0016W\u0016c\n;\u0005P\u001f*";
      q[17] = "4dDWq\u0013:m\u0003_v\bwlN\u001eV\u0010-HSR`\u0005oR\u001a~/2\u001ay#pL?\u00004\u001e{t/\u0018S\rPI&\u0014V\u001ekq)*O\u0007`AH\u0015T+\u007f.\u00047mYQy\u001a\u0016@\u001dk`$7g>PqN5u>B[N,9?\u0002YN\rs]p($<U\u001b^ \u0018/69yB";
      q[18] = "gQ$\u0000hpiXc\bok$Y.IL'\u007f[?\u0000MWoAO\u00187,nQm\u0006M~GRL\u001fh]Kyc\u000et(\\SI\u000ftycB9\u0019XU`\u007fI\u0018GIEP<'D.>L2\u000eN&PP2\u000b4/;M@\u0007TTfy:\u001fVZ\u007fXFTx/aW|*SJHRP\u0017K";
      q[19] = "\u001a\u0012~>4N\u001a\u0012ib8A\u0000Yi|8T\u0007(9!i";
      q[20] = "M1\u0015c~uF>\u0004,\u0012vH<\u0006c>";
      q[21] = "fQ\u001b}D\u0019fQ\f!H\u0016|\u001a\f?H\u0003{k]f\u001fA";
      q[22] = "~f\u0007U\u0015\"~f\u0010\t\u0019-d-\u0010\u0017\u00198c\\FIM{";
      q[23] = "\u0005Z T^y\u000bSg\\YbFR*\u001do \u0001H\u007fn`N\u0006\fmu\u0006L9\rvRm%1w<o\u0003O?\u000fJI\u007fY\u0004\u000bdW@A/mxKQ@\u0004w{qaTQq:Pac*i>sx\"\u0004X\u007f~X$2L=_OYZL=LOq\u0011\u000bBH[^\u001apenq~YQB]z";
      q[24] = "E|Z`L\nE|M<@\u0005_7M\"@\u0010XF\u0019z\u0017Z";
      q[25] = "Oz\u000fO~\u0000AsHGy\u001b\fr\u0005\u0006OYKhPu@7L,Bn&5s-YIM\\{W\u0013t#6u/eR_ N+KL`8eMWPq9NWTjA-\u001bQ\u0015KA\u001a`I\u0011hX[NxPex]xl\u0012Do \u0010l\u0012Wo\b[+mS{'PPJuQ\u0007\u0013qmFZKO;\u0005v_6AE\u0014LC\u0001KwJC\u007f\u0006WYxsz+PKG\u0016r\u001a\u0010[bsc+Lo@R`.axlS$\u0006Vj{\u0012b^U|{\u001b@\u0002o\\xh'<V(TK@\rGPr[F7sMLlt\u0004xllMF\u001bqyWQ Xl]Ho";
      q[26] = "Ey\u000f\u0011PDKpH\u0019W_\u0006q\u0005XZ]j[\u0010>Rm\u001dkm5uE\u001fM\u00171S\u001cIQp\u0019p_|wc;MxgkG)\u0000ymTl\u000e|\u007f_Qh\u0019~~P,h\u0013aIEy\u00113Hqcrl\u0017\u007f\u001a\u007f~w\u000eV|BQhLAX\u007f(N\u0016pj\u001dRK\u0005p@l[m.\u0000";
      q[27] = "\r\u000edZ;<\u0003\u0007#R<'N\u0006n\u0013b\u0004.1>ma2%\u0001s@ajRY\"\\\u001e)\n\u001b\u001ey\u0004<S.\u0002p\u001a#\u0012\f9y!:\u0019&\u0006T;\u001e:\u001b!B\b=X\u0003zDf;$\u0007xf3\u0006\u0014?\f\u0003\u00138/\b.G\u0014a:8\u0012r\n\u0003)3sq\u001b\u0018/S|P#+\r\u0004-~6";
      q[28] = "yx z\u0012trw15szy|5o";
      q[29] = "-MJ7x\u0007#D\r?\u007f\u001cnE@~R$\u0014n\u0015n)?\"b\f/\"\u000b\bx&\nI.1n\u001dhc>wX\u0003\u0011[Y&}\u001c\r_\u00049\u0019\t6E=\u0011k#\u0016}1\u001aPP9bX&Q\u001d\fu#\u0016~\u0010)\"/9]\"\u0010X\u001f6L\u000f\nF\u001b\u000eb\u0000>b!\fI\u0010iI\u0004%}\u001cj ";
      q[30] = "~\u0007Ws6\b~\u0007@/:\u0007dL@1:\u0012c=\u0014im";
      q[31] = "\"\u000fr_rC)\u0000c\u0010\u0015A<\u000bc[.";
      q[32] = "TjXJeBJbB\u00058CLnOFedJyKJ&";
      q[33] = "\u0016L\u00156`\u0001\u0016L\u0002jl\u000e\f\u0007\u0002tl\u001b\u000bvX+>Y";
      q[34] = "\u0012_\u000b@Y\u0001\u0012_\u001c\u001cU\u000e\b\u0014\u001c\u0002U\u001b\u000feF\\\u0003^";
      q[35] = "q\u001cA\u0019g\u001eq\u001cVEk\u0011kWV[k\u0004l&\u0007\u0004=F";
      q[36] = "+X\u0011>tx%QV6schP\u001bwl'3zr\nug\nde7(B\u0017qo\u0017_f\u0001qF!^Z\u0004mQgpg\u0016GQ\u001dKqwRw\u0014{Ew\u000bZ0Gd\u0015\u0005Pd.B\u000fu\\=IU\u0000\u007fOa\u007f|4\u000fM7G\u007freG\tU|pz]\u0004n|\u001fEOaurqHK\u001bL";
      q[37] = "`EcN]GnL$FZ\\#Mi\u0007\u0003\u0010o\u0011.\u0014e@Y\u0017ukxCLz\tesCYC,ME\u0010=\u0019>AApjr\u0015S|G~o\u0000\u0016\u0007{?u=eXg{E\t\u0015E[tW\u001eqU\\>y\u000bT@klP\u0014dnqxk{l^\u001a~Z&L\u0006\u001fH\u0010<OD`jx>\u001a\u0005";
      q[38] = "Q\u001a\u0004Kd\u0007_\u0013CCc\u001c\u0012\u0012\u000e\u0002:P^NI\u0011\\\u0000hH\u0012nA\u0003}%n`J\u0003h\u001cKH|P\fFYDx0[-rVE\u0007O0g\u0013>;\u000e*Z`a'J\u001an\u0010|\u001bE\bytl\u001c\u000f&lQy+]\u000fsaW1I4\u001cigZO\u0005AI?_yO[J} ['Y\u001f<LQ[\u000erE1_%\u001fHY\u0006U\u0017AGe\u0001I9sw`,N+L\u0012h\u001d\u000e;iwy,R\u000fKVz)\u007f\u0018gW>\u0001H\np\u0016xYK\u001cp\u001fZ\u0005q<sl=;HH_OZ\nY0y_\\0m-Ghn\u0003f\fgI\\\u001co\u0019\\U:_r=Ck";
      q[39] = "=jY\u0002Ai3c\u001e\nFr~bSKap\u0012hO%PA%C9#\u001fV\u001c`# GD1}\u001c%^12GO.gC(F'\t\u007fKh@A\to>\u0007~/%\u0018v\u0016[\"\u0015A\\gd\u0015\u001a}4=M\u0003#}I#?\u001c\u001bo_\u001d=\u001c$Og\tb\u001a;yU?CN\"Jr>9\u0015We";
      q[40] = "YH\u00050\u0011_RG\u0014\u007fmF]G\u00123SV";
      q[41] = "\u0012\u0017:B\u0003#\u0012\u0017-\u001e\u000f,\b\\-\u0000\u000f9\u000f-|TZ|";
      q[42] = "E\u00140X\f;[\u001c*\u0017A!A\u00163KP+A\u0001hmJ<J\u0014\"uM-N\u0019\u0014XL*@\u0018";
      q[43] = "P=|\u0017$\u007fP=kK(pJvkU(eM\u0007:\u0001} \u001a;dX:eaj0\r~";
      q[44] = "G'\u001c\u0004oIG'\u000bXcF]l\u000bFcSZ\u001dZ\u00191\u0018";
      q[45] = "`clhk=`c{4g2z({*g'}Y*u3d";
      q[46] = "To:\u0016HBZf}\u001eOY\u0017g0_{uqYA\bS\u0018uFfM{AhXzLticKbHWEcsU\b\u0011js>P\u0002fN_}S\u0002E}LF,!pwcD,=\u0012{\u0001CDH\u0012oC|-\u0010bu~^E\u0018\u0013wKDL\u0012B]@PS\u001fEZtzu\nK]wLx\u0016x";
      q[47] = "}O,s\u0006fsFk{\u0001}>G&:Vs^\u001f4N'x[Xsu':rz3S7|QKL[ZBfPJj.n\"zUfY1%P@m-~TIXd G~]XK;bbac)\fYe^eQ zqbH'\n]\"bH{>SC\u0018pkX?Yn6G,PC}[o(";
      q[48] = "\\^\u00156\u00002RWR>\u0007)\u001fV\u001f\u007f,\u001eF~^7\"k~V~h\u0005\u001a^_j='e\u0007|_0\u0010\fC\fL/\\3SHS\r \u0018\u007f]]\u001c+\u0012s\fN1+\u0012i\u007f\\1\b\u000eBZo\u001c(\ntLRc$\u0014`YP\u001a#j\u0003\\S\r_\u0004Ekq7\u000e;\u0005n\f\u0016%8e\u0002~\u0016(";
      q[49] = "ZG\fFOuTNKNHn\u0019O\u0006\u000fI^\u0001l\u0010]vsx\u0010rLmOMOAdULS@x\u001bc\"Udw\u0018wN\u000freJMwMKjrbQySm\u001ebQyX\u0015OB-\u0006\u0010`~\u001e~{fMJ\\MqkN\u0012V+MWHOtU{X`}RrzE\u0017qbN\u000eQq^p";
      q[50] = long.class;
      r[50] = "java/lang/Long";
      q[51] = "fGf\u0013/\u0010mHw\\L\u001dxN";
      q[52] = double.class;
      r[52] = "java/lang/Double";
      q[53] = "6$:IPB=++\u0006:A)' M";
      q[54] = "\u001fmV\u001e~.Lg\u001f\u0003\u001a*Q+\u0007\u001c]>\u001bk\u000b(H\f@Z5\u001f!r?>\u0016\u0003\u007f0D}W\bD\u0000Mb\n&'\n\u0003=9\"X\u0005/K'?\"\u000b,Y,Dtu\u0003>W\u0011C!\u00108\\\u0012H)\u0014?*CU\b\u001a\u007f\u00184#\u001d$\u007f:\u0001q\u00020:)\u0015k-\u001dc\u001b\tZ48@YxptCz\u001d\u0004k/LmgCbr@}W\u0006#*\u0007\u0007Y\u0014{uFg\u0006Cd=}";
      q[55] = "q\u007f>?\u001ct5\u007f|9\"n/z9\u0007\u00195s.AjE{0s10K5.\u001f";
      q[56] = "'U1\u0013@(j[+V'&4\u001a\u0000=W\u0013At{\u0016h\u0001rJp\u0016\u007f.{w\u0017+}&sHs,b\u001aqj+\u000f`9%{v(`\u0007Vk,\u0017d-x\bv0v\u0006rUt\u001c\u001f!{\u007f'\u000b\u001a\u0007RO\r(](hl#+G1[\fu\nW.t[*$Cxh\u000b)\u0002L(q\u00073m\u001b'x\u000b;SM,(XJ";
      q[57] = "%KDoSY:WU )\n$PTpO\u001dYVOw[\u001baISf\u0014a";
      q[58] = "v\u000f`pdV#\u000fueZL0R^q\u0006Ys\"7g`T',Oq\bgn\u0002]J(rG=}t\u001ev]?TYk\u0018l'Anklp2cJ=\u0015A/L+ep`'o.$\u0013@Eqv\u0017@S\u001e`.\u0011\u0010N\"iR\b\u0017f8rR\u0006p\":unbGW\u0002P+<rp\u0018`\u0017aQ!Cv'$\u0010y\u0004\f+>I!\u000f2}5\u0019r~";
      q[59] = "\u0016\n5R\u0004=PQiW`4\u0001\u001dUn]\u0003}U\u007fs\\\u000fKalzP+\u001cT_B\\\fDcbN,\u000bwAbR,7okJW\u000e*\u0012\\bn\u0019?I`0P\u0006\n\u0013anv:+B\rPW2\u001fCQC\u00158lA\u000fDJ]\u000f}{wG\u0000\u001ak\\wg\u001a\u0015vVMf\taGao([)\u0010\fu\u0018\u001ehHK\u000f\u0014\u00041\u0010@1B\u000faC1";
      q[60] = "_uN\"\u0018\u001fF(\u0018d{\"ka.\u000f\u001a\u001b@zB\u0004FIQY \u001aD)v~\u001b%\u001eH\u0012Y\u0018,\nHvYE>2+^G/c\u0004)fT\u00165\u0006\u0014m'\u0015b5\u001da~0$7\nvv\"\u0002#\u000bpIN\u0014?\u0015o&\u001d$\t\u001e\u0013Z\u0018\u0003+6A .\u0005;\u001be^\u000fg;\u0000OU?^\tJO%\u000f1\u0007@\u0015\"\u007fe\u0003M\u0012cO B\u0015U\u0019";
      q[61] = "i-y3VRjp+5;^=lz8Wlm $n\u0007;6. .ZT5`}e;Y)y!0\u0001\u000b,o _";
      q[62] = "\u0004\u0016T EOR\u0017W$u@\u0017K{ +\u001eR\u0007ZeL\u0018T\u0000R::dA\u0004w('Ag%T\u0014+Fc\rT\u0006D]I\u0016W\b/\u001c\u0003\u0019t'E\u001fR#\\\u001a,N\u0003Z\f72ab$_\u001c\t|R=|&D}p_W\u001f\u000fbX\u0004J2\u0013hc\r}b\rkI\u0002l<\u0014\u001cI6zXEZZ\tI2\u0019BR\n6";
      q[63] = "\u000bwh,#$\\r#$[(W2r/7\u001a\u0003w.tjM\u0003sq$6$\u0000.#\"[";
      q[64] = "\u0004\u001a@SL<\u0001\u0005\u0000\u0012%8\u0014\u0019XKI\n@]\u0000\u0012\u0014]B\u001d\u0005\u0011_m\u0007\\]V%f\u0001X\u0005V\u0015#@\u0000B,\u001e%DXB\u001c[d\u001c\u001f8QZ%\u0006\fYTEeGe";
      q[65] = "\u0014fM\u000fv\u000f\b`OV\u000b\u0012@r_\u000eL\u0006\n2S:Y4Q\u0003m\r0J.gN\u0011n\bU$\u000f\u001aU8\\;R462\u0012da0I=>\u0012\u007f-33=\u0000tVeM\u0012g\u000f\u0003R\u0019\u0001a\u0004\u0000Y\u0011\u0005frQD0\u000b&@&2%5&b\u0013`:!cq\u0007z\u0015\f:C\u001bK\f)\u0019\u0001j7\u0013\fcNTa\u0018\\0?QsJQ$\u000f\u00142\u0012\u0016^\u0001\u0006jMW>^Qu\u0005l";
      q[66] = "?LG[\tKp\bK_8Dm\u001fq}iJ\u0013\u000eKa^@!PD]Y\\\u000fbtXt[\u001d]\u0011PE\u001b\rxtAtG9ZUBqj.vT\u0006Y]<a\u0015@\u0001^*a\u001cb]d\nbo\u0005c]~NLbRL\u0006h\\dhx\u001bVkV[s:vJdDz/MV\u0002\u0007g\u000bRh=E\u001az\u000f\u001cTCG'Z-@GY>ZLEX\u0019\u007f3SD\u0003H-SB\u0001EYA\rA\\\u0002\u001a!R\u0016CJ!";
      q[67] = "yuJ(%\u007fgn\u00158D8lorj|#ku\no6*h rj|#ku\no6*h rj|#ku\no6*h r";
      q[68] = "Ndtk,RK!-6\u0015\b\u0003s\"\u0017Y\u0015\u0011a(\"d4s3\u000b\fs\u001da\u000f61l)\u0014.\u001c0T4v6\u000f5qRj<\u0000;) \u0010\u0003qkz1w\u0002v\u0019I$i:\u0001+tPL\u0003w\u001c^\u001c\u0011\u001b\u0003?T+M/sjw j$69K1f\u0011pkR\u001f\u0017g1m\\+c8\u0010R\u007fV\u0011\"6.d\r\u001e5L8.SR%0#u\\E_&i+\u0010U#=2$\u0007/";
      q[69] = "$\u0012L $-w\u0018\u0005=@#+\u0004#/$1+x\u001f?)w)BM:?vF";
      q[70] = "yF\u00062>nb\u0000\u00070\\5-\u0014\u0006\u0010\u0010(?\u0006\f%-\t]T/\u000b: Oh\u00126%\u0014:I87\u001d\tXQ+28oD[$<`\u001d>dUl3\fYeR\u001e\u0000\u0019G]%,=mbdS\u001b\u0017!?|'8\u001d\u0016cHWm>\u001dDC\u0012>\u0002\fHvTl\u001b\"9\u0000\u0015j\u0015\u0016M_4Ul/`V\u0017?07hUhi80<IV?3`o8";
      q[71] = "i o\u000e\u000b\u007fm mrQcj&]H\n57^3OYhb70\u0012\u000bn\u000f";
      q[72] = "AB_\u007fQ\u0017G\u000f\u0002xa\u0012N_\u0003h,\f}\n9(Y\"\u00143Rv\u0001H[\r\u0004}Q\u001b*";
      q[73] = "oZS6pjbES~\u001d0aY\u000e(q\u00021\u001aWr\u001dihES>#?c\u0015\u0000O";
      q[74] = "I\u001e\u001a>j|\u0006Z\u0016:[s\u001bM\n)<j{95*\u0019NM<6\u0006a+n;\u000f1\u0005gn\r\u000f\u0019\u0004y]\r,\u001a%*[+\u0011\u0011\u0011FL\u0001K\t#}X/\u001f<'hu\u0001\u0015!flq\u001dMc&,K9J\u0007#[O\u001aJ\u0017\u001fm]\u001d\u001555\\s\b-b\u001eG\n^\u001d#6xF,\"XkiV\u000f\u000f27q^\fpf7w\rZ\u00109`hEa";
      q[75] = "f]\t7o] \u0006U2\u000bTqJu)HP6\u0019m\u0012FWe$R\u0004B\u000e;\ty0Lp&\u000bU#OO\u001f<S\u0014wJ0\bW\u0014YP\r\u000bU-2C\u0000\u001bJ\u0012Vw\u00188R|g}\u0003!Z\u001dv\r%\u001cB\"f`l$L(YI\u0000\u0005\u000e\u0000aP\u0000*o|zn\u001f&s\u0012H\u007fd\u001ajM0I`[I}u\b8\u001c3qoQ`\u0017\r'd\u00013f";
      q[76] = "v}\u001b:\u001e*,sU$r4+`(+\u0019:L'\u0015sB0 v_}\u001cZrv\u0004xI:-!\u001b0r";
      q[77] = "&4r$Vpk:ha1~5{L`\raG+@\u0003\u000eI\"\u001cp4I}C\f1\u0002nXG\u001a3\u0004vGTnS\u001fTet*E\u0002VQe\u0005F3AZIm4\n\n]S<b4[G&\u000bk\u0014\u000bA'.OkwUC*u\u0004kAd9E\u001bL!\u007fgL*P&g&MfAEK)NZ\u000fwxm2:P g%\t";
      q[78] = "hj\bA-|2dF_Av?s\u001bC:a>\rL^?t>}\u0016PqjR";
      q[79] = "\"u&\u001ca3;(pZ\u0002:)|J\u001d]\u001a/%O*^\u0005\u0011pp-l\u0000\u0003dy\u0019^\u0010\u000eEv<p\u0005;^M8A\u0004kVrQn?\u001fsn>`<m~,!]\u0003j^(*_?6!|&l\f\tu+8?'\u0018gi\u0012;`\u001crS-f\u0013(dH\u0012n6\u0013BY-x&)}e``%;\"xZ2 -#\u0017^n=h\"w\u00019\" \u0019";
      q[80] = "\b:*\u0010\u0002\t\f%)Yi]\u001e#8\u0006\u0005oJec_Q8\r&c\b\u0005X\u001cc%\u0019i";
      q[81] = "\t\bY~\u0006hQWM$E\u000bTWF(}jLK| {lMZD*7y\nP\u001c7Xw\u0000\n\u001bG\u000e3SPE?\u000byZS\u0010G";
      q[82] = "T\"\u0006Z&\f_h\u0015\rX\u0007Zv\u0010kb\\\f*h\u0007 Q\u0000iXBa\tG\u0013";
      q[83] = "v\u0015V\u0010Q>#\u0015C\u0005o$0H\u0002&U\u0002x8X\u0016=>q)c\u0013)\u0018c[^\b\r\u001aE\u001a\u0005>\u0004\bZ5XN+\nC\ra4?\u0019v8w\u0019>\rn$Y\u0006\r\u000fx D\u0014\n#G\u001cF(\n\u0011S$W\u0005P\u0005$\u0007z0\u0015y$^|=)0M\u001e_\u0012%\u001d|\u0005h4&:\"\u0018DwT9!Y@G\u0011xy\u001e:\u001c\u001epqTX\u001aS-vd";
      q[84] = "-K \u0004\u0015{8Je\u0013{~/m>\u000e\u0007\u0002rN!\r\u0017r(@o\u0013{";
      q[85] = "\u001a\u0010^[l)G^\u000bY\u0014pU\u0002Z\\d_BL\u0004\\]HFj\u001fLxT@@\u0017_m_\u0004\u00135ZsxBc\fFVt\u0018G\u0006Ar\u007f\u0018M'\u001dRO4N+\u0017nVEG\u001dIZ_\u0019T\"cJs(n\u0005\\o$\u000bE!Ah/#|\f~Ow\u0006i\bz]M(V.b\u007f)\u0018H$&/mD\u0013\u001d\u0016j,\u001cTg\u001apuD_YL{%\u0017.";
      q[86] = "yR\u0019<\u0004,*XP!`(7\u0014R+\u00071W`m(\"\u0015aen\u0004ZpBbW3><BTW\u001b?\"qTt\u0018\u001eqwrI\u0013*\u001d`X\u0013\u000b\u0018&tvG>\u001c3YXM#]7]D\u0015a\u001dwg`\u0012\u0005\u0018\u0000cC\u0012\u0015$6qDM7\u000e\u0007_Qu`%\u001c&\u0007E!\r#juzZ\u001a1bF\u00179X}p_(d\f,!\u0003H;[3i8";
      q[87] = ";\u0002\u0014N\rN}YHKiG,\u0015\u001fx1OFrW\u007f;PIGPy\u0002\u007f\u007ffDu\u0014LnGus\u0006datLZ0Y>XaI\u0007\u001bmkEQPyN\tm\u000f\u0017ix{rmXF\u007f]qMV|]A@y\u0007H>rr\u0004\nkL^be\u0016pXdB~9\u007foF`q2MrW\u00104RZ=\u0004T\u0004\u0017\u001beC.\b\rB=H\u0010^\u0006\u0012n9";
      q[88] = "7c0Y\u0013ox'<]\"`e0\u0006\u007fsn\u001b!<cDd)\u007f3_Cx\u0007M\u0003Zn\u007f\u0015rfR_?\u0005W\u0003Cnc1u\"@kN&Y#\u0004Cy4NbB\u001bz\"Nk`G@\u0002M\u0018\u0007yyva;`Hh\u000eG+fr\\\u0013y\u001cTAW2Y=f^^'b!\u0000\u001dC\u0003}\u001f?\u0012z(r%UNb qZ\u0001Nds':^\u0019{;\u001c";
      q[89] = "2dy\u001fC(>lo\f2p2~\u007f\u0005^Bc9#]\n\u001559!\u001fHi.b.\b2{4g%\u0019\btnb$b";
      q[90] = "K@7)q)\r\u001bk,\u0015 \\WF3o#\u0012'@!S\nAG4nX!\u001c'G1K|\u001a\u0011i\u0017U\u000e\u001aKw7..\nBGke;>\u001bQ3t*3Gl\u001cL 08=\u000f{z\u001d\"W\u0001Y$\u001e!w\u0011i\u0003=\n|\f.'@'V\u0014t$\r;l\u0003I<O<B\u001eM#\u001c%AS.=MFwck|\u0015\u0001\roq%M\n39zu\u001e{";
      q[91] = "?L1D-O&@2SOIi\n\fz\u001eG\u0017\u001b6f)M%E9Z.Q\u000bw\t_\u0003V\u0019HlW2\u0016\tm\tF\u0003J=O(E\u0006g*c)\u0001.P8thGvS.tae*i\u000ew\u0012\u0002\u0014Pz[1e%A\u0002}!c\u001fu\u001fC\u0016Q,~>c7c3w+X+\u0005pj\u000fG\u0015:5P<XoYw\u001c.AP\u00017\u0011x\\`DvI?&nV.\u0016~F1\u00011^E";
      q[92] = "R%//-^\u0007h.s\u0016\u0003\u00114\u0018\u000eG\ro%\"\u0012p\u0007]{-.w\u001bsI\u001d+Z\u001cavx#k\\qS\u001d2Z\u0000Eq<1_-R]=uw\u001a@J|3/\u0019VJu\u0011s#vI\u0006vM\u001a\u0002e%\u0011|\u000bzC5\u0017F?g}\u0002%u4F]#\u0017j=Sf?q) wy\u0001N{\u0000[e5sw\bMvD!p\nWr=u(\rO\u0018$4f^Qa87|\u001a=&(/,]]y\u007f0df";
      q[93] = "\u0002`0\u0005La\u0006\u007f3L'5\u0014y\"\u0013K\u0007@?yJ\u001dP\u0004z:\u000bN1\u0001ezJ'";
      q[94] = "b@3'-\u001bsA\u007fzIO1\t6w6OlwIA&R_TW%\u0015qZF<*\b\u0015'kCJ%p$kkE\u000bEO\\G%;u[XCd\u0004vei`{\u0004d~G<`pUaO2c7u`j5u\u0015hYT]^6gl\u001frG3Z{wgzqzLERj\b\u0017Pj0\u001b+St\u001eb!yVb\u001f\r%%K'\u001emzrTo%";
      q[95] = "'N\u0003G-\u0006<\b\u0002EO]s\u001c1`\u001eS\r\r\u000b|)Y?S\u0004@.E\u0011a4E\u0003B\u0003^QM2\u0002\u0013{4\\\u0003^'Y\u0015_\u0006s0u\u0014\u001b.D\"bU]vG4b\\\u007f*}\u0014a/\u0018\u0014D`M\f\u007f%U\u0018k\u001cy\u001fa\u0005U+K,j$u\ny3c1N\u0016\u001fp~\u0015Q( 5\u0000?T\u001f\u001au]4\nm\u001b7\u0005bJ]^v]%0";
      q[96] = "oB5B|{t\u00044@\u001e ;\u0010*bs\u0002{R\u0010Xp\u007fN\\\u0004BG\u001c[\u0007\u001azb{eY!T\\u}^)\u001fx.z\\2_a<Qb$estR~\u0002o|\u000fFu\u0016~U\u0000lAcDsyo\u0004\n@B<*PbJO\u001e\\S\u001eZ.?j`\u001ae]!mw*~O\u0005}}<%%=*\u0001!\u0015`|rF[_&%sNa\u001f{.-<";
      q[97] = "MN?\u0002\u007f/R_$\u0014@jDB6\u0007;})\u0007#@}j\u0019Bb\u0018:\u0010\u0012Df@: W\u0005>\u0007@";
      q[98] = ".l2yLu-1`\u007f!yz-1rMK*nj*\u0010\u001cqokd@sr!6/!~n8jz\u001b,k.k\u0015Ce~j>/\u0011`hkQ";
      q[99] = " k7,\f4#6e*a8t*4'\r\n&gjxaa}6i1_7vf:@";
      q[100] = "\u0015c\u0001&\t\u0011\u000e%\u0000$kJA1\u00150\fS!E*3)w\u0017@)\u001fQ\u00124G\u0010(5^4q\u0010\u00004@\u0007q3\u0003\u0015\u0013\u0001W\u000e\b!\u007f\u0016}T\u0010\u0013D\u0002S\u0000%\u0017Q/}\n8VU+aRz\u0016\u0015\u0011EU\u001e\u0013b\u0015fU\u000e/T\u0007a\n,\u0005e)t2{.~P\"\u0002:\u0006A\u001cP=A\u0011\u0017\ry\u001d{QJ\u0006'o}\u000fOPlQ+\u0004\u001f\u0003\u001d";
      q[101] = "k\u0011)bL\u0012`[:52\u0019eE?S\bB3\u001aG=\u000f\u0011nM.>RCh ";
      q[102] = "\u0005^tS5s\u0003\u0013)T\u0005v\nC(DHh9\u0016\u0012\u0004<FS/yZe,\u001f\u0011/Q5\u007fn";
      q[103] = "q\u0019\u0018g\u001e&n\b\u0003q!cx\u0015\u0011bZt_\u001a\u0000uZ\u0019.\u0013A%[)kR\u0019b!\"mVAb\u0011g,\u000e\u0006\u0018";
      q[104] = "0Sg?R\u0014\u007f\u0017k;c\u001bb\u00002\u001e\u0018\u0014)Cw\u0001\u0005!5kL\u0018,A-PO7\u0007A1b_6\u0007\u0004\u0004w\u007f\u0004\"2+S]\u000b\u001fG?gw\u0015\\>qkc)\u000f\u001a7jn\u0006\t\u0001\u001fn60\\!7Jc\u0016 !\u001fOR\u0002-O\u001cIb\u0015\fG\u0011^2\u0005\u0003\u001a\b^t7\u001c0wTDYX\u0006s\u0011wi\u001dG+V\rb\u001bCsV='Z\u001b4,";
      q[105] = "XY\u000bENoD^R\u0011 zYFPLLH\r\u0007\f\u0011 #PZ\rZ\u001eu[\n^+";
      q[106] = "ONmF#8\t\u00151CG1XY\u000b|\u0016?&H1`!5\u0014\u0016>\\&):$\u000eY\u000b.(\u001bkQ:n8>\u000e@\u000b2\f\u001c/C\u000e\u001f\u001b0.\u0007&(\t'oA~+\u001f'fc\"\u0011?$\u0015\u0004\u001c(K\b6c-93.&e\u0017\r.\u0010\u0011W$\u0006\u000f00e;\u000f\u001a\u000b,\u0003x\u0012>\u0014\u0012<<1\u0006\u0004<\r8.\u0005MW\u0002+5NN7]|*\u0006u";
      q[107] = "+M\u0015*O\r-CM4pW T\u00139\u0019[\u0019Z\u0013)\u001d={W\u0017i\u0001\u0003-\\G:p";
      q[108] = "\u0016m\u0010mg\u000bRmRkY\u0011Hh\u0017UbJ\u00135o;d\u0019C`\u000689KE\r";
      q[109] = "D\u000foqdW\u001c\rlv\u0007]\u0015\f7zkoCNn!78C\bj }\b\u0006I2g\u0007";
      q[110] = "<HR;x\u001c8WQr\u0013H*Q@-\u007fz~\u0017\u001bt(-:\u0016\u001bv\"D<KF#\u0013";
      q[111] = "_\u0012\u001af6qA\u0010Yu\u000fi\u0002\u0006$Q\u007f`\u0014d\u0014u3|SU?IE~Ue8iWOLo?G?]E\u0012VLahh\u001aVlDsmP\u0006^cTir;FlH\u0015N[qU3Tc\u0004KtJT\u00138H\u007feNo\u001a4?Gik#4F]|\u0017X\\tOJ\u0017\u000fgEbq\u0012\"\f3hN\u0017\u00172ec\u001eDf";
      q[112] = "@+ST%g\u0000vX\nW8\u0016?\u007f\r\u001emfwS\n\u0018\u001c\\O]S\u000fcWu\u000b`<\u0001\u000b|kV4leuMs\u0011fynS\n2e\\cIm\u0010\u001esCi\\&\u0000E)JAj\u0014\u0003oK\\/\u0012\u0003Z|h8\u0014}lC\f\u001c>k+hk0?[S^W\u000b4|#Us\u0017\"cU\u000b0l%\u0007.I\u0000)d_i3";
      q[113] = "\u0014\u00157]\u0018]RNkX|T\u0003\u00026K\u0003T^|I}\u0013Im_W\u0019 jhM<\u0016=\u000e\u0015`Cv\u0010k\u0016`ky>^}WG\u0019\u000eniSCX1mWb`G1\u007fLL<\\ENSD2_\u0002nRa5I sk_]b\u0003|^\u0014r{\u0006AI|gFDa~NRV=\fba0'E\fLB`NFQ\u001eD\r\u0019\u0010P\u0015\u0015mFGO].";
      q[114] = "\u007fAbTQcc\u001bf[-ju\u0007{CAX%J$\u001c\u0012\u000f}\u0019dUCvh\u0018!B-";
      q[115] = "c?\u0016\\~>v$\u001dZ\u001amc!)Tqc\u0004f\u0014\f*ih7^\u0002t\u0003:7\u0005\u0007!ce`\u001aO\u001a";
      q[116] = "0)e\u0003\u0002R/5tLx\f!8s0\u001e\u0016LswLE\u0010|66\u0014\u0002jw02L\u0002Z2qj\u000bx";
      q[117] = ";w/@A\u0002l{-T<\u001c5J8H]\u0006=\u0011.\t\u0002\u001d(m5R\r\nR";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AntiCheat";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Manages the client's behavior on different anti-cheats.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "MiningSwing";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "To use GrimStrict mining you must reconnect to the server.\n";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "anticheat.SilentRotationsWarning";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Rotations mode \"Silent\" works only when you have ViaFabric(Plus) set to version 1.17 - 1.20.6.";
   }

   static {
      String[] var39 = new String[]{
         "V\u0007\u00d7*Ci&)y",
         "\u000e\u00fe?(\u00b0\u00bb+\u00f93\u00f97(RN\u00d9\u0096\u000b\u00fd\u00f6\u00f2ps\u00c3M\u00fb[4H$\u00bf\u00d5D\u0015\u00b5*\u00f7\u001aX\"\u00e7\u0082<\u00ed\u00a83^\u00bc=\u00db8>\u00bd\u0086\u00d8oB'\u00af\u00d2",
         "\u00a0\u00eax\u00be\u0081\u00f3\u00a5TE\t\u00d8j\u00bf\u00aa?\u00be\u0090\u00d8G:g\u00fam\u0085\u00bc\u00fb|\u0096\u00c0\u00f4j\u00d4\u00a3@\u00b5)\u00fa\u00d9T\u00d2P\u0011)\u0080\u0096U\u00c1\u0082\u00a0\u00cfY\u0004)\u00ac\u00c9\u00aa~\n\u00a3\u001e5\u00ec4o\u00bb\u00926;/\u00e9\u00ae\u00e7!\u00bd\u00ee\r\u0088\u00d3;\u00d8\u00f5\u0011\u0098\u00fe$#\u0080\u00dd\u001a\u009e\u0098\u0089\u0013\u00f4",
         "\u00e8\u0094\u0097\u00bf?\u00d4\u0017f\u00b2;u",
         "]\u00c0!4\u00e0\u00ae\u00e4<\u00f5\u00cb!<\u008e\u00cf\u00b7}\u00dc\u0012\u001f\u00cb\u0000\u0006A\u0086\u0080\u00c34\u00af\u00b0WE\u00a0\n\u00d3\f\u00f4\u00a3Q\u00ac\u0086\u00c7m{6%\u00ffn(\u00ea\u00e57\u00b8[)\u00bf",
         "^\u00cb\u00f2\u00b3\u00c7Z\u0092O\u00ef\u008aT\u00d3\u00df[t\u00d6\u007fO\u0083\n\u00feeJ\u0086\u00b8$kKN<\u0004\u00a4"
      };
      g = var39;
      String[] var40 = new String[6];
      h = var40;
      long[] var41 = new long[]{
         2403889373856071764L,
         -40112769817533731L,
         7954202163402808617L,
         -2017275389620205342L,
         738588306830372812L,
         -4141659325634956276L,
         -3606085293184510287L,
         -1036956451889069955L,
         3490437321124498715L,
         2056291229432133265L,
         -7520641661342096455L,
         -8276217151487560645L,
         -8549419214678911160L,
         -7020502174466569160L,
         -766739510708907253L,
         5180970248322786217L,
         7817746846866754227L,
         7198719935764366164L,
         8030492755000659684L,
         -6853339467461873944L,
         -8878160412662102707L,
         1674742714864436419L,
         -2979984689592608154L,
         -1673234969384972228L,
         -3228559327758879038L,
         -1990504293346453414L,
         -3082268314319190942L,
         2582490589629687039L,
         6872337917679862171L,
         -2612003190731567631L,
         8568760952917650747L,
         -661976487435519728L,
         296372966448379372L,
         1362201216495120316L,
         2384754327548478351L,
         3487897700169887416L,
         -10429499084550783L,
         1852295087150965264L,
         -6137786409179345791L,
         7183212019746446819L,
         5206881786204688152L,
         5000695334448170728L,
         -6433631126102135445L,
         771530633952118785L,
         -6998830292703963237L,
         1205576157325193707L,
         -7689402019390601435L,
         -2256540034053726757L,
         -2232127141359204552L,
         -7909291335175550855L,
         -7388476199611366799L,
         -1186406600037676909L,
         -4306119935082889151L,
         -3293021657798815514L,
         6741900571984847178L,
         -675439167276248633L,
         -1789501635981203226L,
         -1302502629760143500L,
         2951588934650057744L,
         -1369800271309877571L,
         6306711267962037514L,
         -4547224133605697103L,
         -8466057358722354922L,
         -8751514384750501659L,
         7659810757125600896L,
         3368930102643263209L,
         6684016715712779634L
      };
      i = var41;
      Integer[] var42 = new Integer[67];
      j = var42;
      long[] var43 = new long[]{
         645948906656859824L,
         7886897980016691939L,
         2496220046516627594L,
         5831844891615452192L,
         7427987811082139351L,
         6924712708213046321L,
         4683192902983798908L,
         3610720800505607583L,
         9134057329655048648L,
         -6336384549303640357L,
         4147794181713973373L,
         8123752642640663458L,
         3576706469045324088L,
         5906980654792544053L
      };
      m = var43;
      Long[] var44 = new Long[14];
      n = var44;
      Object[] var45 = new Object[]{
         "oD\u0002)W\u0014oD\u0015u[\u001bu\u000f\u0015k[\u000er~O?\tI",
         "T-9\u0007|,T-.[p#Nf.Ep6I\u0017|\u001e(|",
         "s{*QAKs{=\rMDi0=\u0013MQnAlI\u0018\u001b",
         ">\u0014-=\u0006, \u001c7rd0'\u0001",
         "\b'\u001158]\u0006.V=?FK/\u001b|\u0005\n\u0011\u0005n\u0017=\\T\u000b\r;\u000b@2\u0003H>+U\u0017)\u00071\u001eyS\u0015\u0006,\u0019f<3v-\u0002}\u0012\u0005q\u000b\u000b`\u000e\u0003\u0006\u0012\t^\"8s\f\u0002P\\5Pj5K\u001d\u0010\\!bD6\u0003W+\u0014\n\u000b$G\u001e\u0014C\u0007)i:=\u00026\u000e\f>\u0001\\43T\u0001\u0005",
         int.class,
         boolean.class,
         "R\u0013F\u007f-\bR\u0013Q#!\u0007HXQ=!\u0012O)\u0000gtT",
         "Wqp\\L6Iyj\u0013\u00046SsrT\r-\u0013SiS\u00116Put",
         void.class,
         "\u0006B)Hdw\bKn@clEJ#\u0001<U=U4@GB\f\u007fsh[r\n\u001fSg].\bOE|\u007f`(\u0010F\u001cHb.CQV`t\u001erR`k~Y\u0013B\u0015ci\u0007\u0016dVa/\u001a\u0013Si8Z\u0019j0M\u007fO\"\u0016c\\Jl'bWWt_<kuw`|]Cj`bp/\u001f\u007f\u0012d",
         "G'\u0017Yc\u0016I.PQd\r\u0004/\u001d\u0010y\u0016}#NQiA\u001b*Oc\\ND\u0012m@\u007f8hr]M}5\u00120JBf\u001cC\n\bDcJf\u0000nVC\u0017\u001b{_\u0007;3C1iu]\u0015y;cGz+D tSg\u0018ss\n\fRN\u001c\f\u007f\u0005RHs3lxp\u000bB\u000fL@\u007f-\u001e \u000bR2",
         "B\\I%b~B\\^ynqX\u0017^gnd_f\u000f>6!",
         "8\fe lE8\fr|`J\"Grb`_%6#84\u001f",
         "-bE\u0014\u001fa-bRH\u0013n7)RV\u0013{0X\b\u0002A=",
         "^R\tqZ\u001cU]\u0018> \u0018F\\\bq\u0016\u001cQ",
         "\u001dX\u0007,w#\u0016W\u0016c\n;\u0005P\u001f*",
         "4dDWq\u0013:m\u0003_v\bwlN\u001eV\u0010-HSR`\u0005oR\u001a~/2\u001ay#pL?\u00004\u001e{t/\u0018S\rPI&\u0014V\u001ekq)*O\u0007`AH\u0015T+\u007f.\u00047mYQy\u001a\u0016@\u001dk`$7g>PqN5u>B[N,9?\u0002YN\rs]p($<U\u001b^ \u0018/69yB",
         "gQ$\u0000hpiXc\bok$Y.IL'\u007f[?\u0000MWoAO\u00187,nQm\u0006M~GRL\u001fh]Kyc\u000et(\\SI\u000ftycB9\u0019XU`\u007fI\u0018GIEP<'D.>L2\u000eN&PP2\u000b4/;M@\u0007TTfy:\u001fVZ\u007fXFTx/aW|*SJHRP\u0017K",
         "\u001a\u0012~>4N\u001a\u0012ib8A\u0000Yi|8T\u0007(9!i",
         "M1\u0015c~uF>\u0004,\u0012vH<\u0006c>",
         "fQ\u001b}D\u0019fQ\f!H\u0016|\u001a\f?H\u0003{k]f\u001fA",
         "~f\u0007U\u0015\"~f\u0010\t\u0019-d-\u0010\u0017\u00198c\\FIM{",
         "\u0005Z T^y\u000bSg\\YbFR*\u001do \u0001H\u007fn`N\u0006\fmu\u0006L9\rvRm%1w<o\u0003O?\u000fJI\u007fY\u0004\u000bdW@A/mxKQ@\u0004w{qaTQq:Pac*i>sx\"\u0004X\u007f~X$2L=_OYZL=LOq\u0011\u000bBH[^\u001apenq~YQB]z",
         "E|Z`L\nE|M<@\u0005_7M\"@\u0010XF\u0019z\u0017Z",
         "Oz\u000fO~\u0000AsHGy\u001b\fr\u0005\u0006OYKhPu@7L,Bn&5s-YIM\\{W\u0013t#6u/eR_ N+KL`8eMWPq9NWTjA-\u001bQ\u0015KA\u001a`I\u0011hX[NxPex]xl\u0012Do \u0010l\u0012Wo\b[+mS{'PPJuQ\u0007\u0013qmFZKO;\u0005v_6AE\u0014LC\u0001KwJC\u007f\u0006WYxsz+PKG\u0016r\u001a\u0010[bsc+Lo@R`.axlS$\u0006Vj{\u0012b^U|{\u001b@\u0002o\\xh'<V(TK@\rGPr[F7sMLlt\u0004xllMF\u001bqyWQ Xl]Ho",
         "Ey\u000f\u0011PDKpH\u0019W_\u0006q\u0005XZ]j[\u0010>Rm\u001dkm5uE\u001fM\u00171S\u001cIQp\u0019p_|wc;MxgkG)\u0000ymTl\u000e|\u007f_Qh\u0019~~P,h\u0013aIEy\u00113Hqcrl\u0017\u007f\u001a\u007f~w\u000eV|BQhLAX\u007f(N\u0016pj\u001dRK\u0005p@l[m.\u0000",
         "\r\u000edZ;<\u0003\u0007#R<'N\u0006n\u0013b\u0004.1>ma2%\u0001s@ajRY\"\\\u001e)\n\u001b\u001ey\u0004<S.\u0002p\u001a#\u0012\f9y!:\u0019&\u0006T;\u001e:\u001b!B\b=X\u0003zDf;$\u0007xf3\u0006\u0014?\f\u0003\u00138/\b.G\u0014a:8\u0012r\n\u0003)3sq\u001b\u0018/S|P#+\r\u0004-~6",
         "yx z\u0012trw15szy|5o",
         "-MJ7x\u0007#D\r?\u007f\u001cnE@~R$\u0014n\u0015n)?\"b\f/\"\u000b\bx&\nI.1n\u001dhc>wX\u0003\u0011[Y&}\u001c\r_\u00049\u0019\t6E=\u0011k#\u0016}1\u001aPP9bX&Q\u001d\fu#\u0016~\u0010)\"/9]\"\u0010X\u001f6L\u000f\nF\u001b\u000eb\u0000>b!\fI\u0010iI\u0004%}\u001cj ",
         "~\u0007Ws6\b~\u0007@/:\u0007dL@1:\u0012c=\u0014im",
         "\"\u000fr_rC)\u0000c\u0010\u0015A<\u000bc[.",
         "TjXJeBJbB\u00058CLnOFedJyKJ&",
         "\u0016L\u00156`\u0001\u0016L\u0002jl\u000e\f\u0007\u0002tl\u001b\u000bvX+>Y",
         "\u0012_\u000b@Y\u0001\u0012_\u001c\u001cU\u000e\b\u0014\u001c\u0002U\u001b\u000feF\\\u0003^",
         "q\u001cA\u0019g\u001eq\u001cVEk\u0011kWV[k\u0004l&\u0007\u0004=F",
         "+X\u0011>tx%QV6schP\u001bwl'3zr\nug\nde7(B\u0017qo\u0017_f\u0001qF!^Z\u0004mQgpg\u0016GQ\u001dKqwRw\u0014{Ew\u000bZ0Gd\u0015\u0005Pd.B\u000fu\\=IU\u0000\u007fOa\u007f|4\u000fM7G\u007freG\tU|pz]\u0004n|\u001fEOaurqHK\u001bL",
         "`EcN]GnL$FZ\\#Mi\u0007\u0003\u0010o\u0011.\u0014e@Y\u0017ukxCLz\tesCYC,ME\u0010=\u0019>AApjr\u0015S|G~o\u0000\u0016\u0007{?u=eXg{E\t\u0015E[tW\u001eqU\\>y\u000bT@klP\u0014dnqxk{l^\u001a~Z&L\u0006\u001fH\u0010<OD`jx>\u001a\u0005",
         "Q\u001a\u0004Kd\u0007_\u0013CCc\u001c\u0012\u0012\u000e\u0002:P^NI\u0011\\\u0000hH\u0012nA\u0003}%n`J\u0003h\u001cKH|P\fFYDx0[-rVE\u0007O0g\u0013>;\u000e*Z`a'J\u001an\u0010|\u001bE\bytl\u001c\u000f&lQy+]\u000fsaW1I4\u001cigZO\u0005AI?_yO[J} ['Y\u001f<LQ[\u000erE1_%\u001fHY\u0006U\u0017AGe\u0001I9sw`,N+L\u0012h\u001d\u000e;iwy,R\u000fKVz)\u007f\u0018gW>\u0001H\np\u0016xYK\u001cp\u001fZ\u0005q<sl=;HH_OZ\nY0y_\\0m-Ghn\u0003f\fgI\\\u001co\u0019\\U:_r=Ck",
         "=jY\u0002Ai3c\u001e\nFr~bSKap\u0012hO%PA%C9#\u001fV\u001c`# GD1}\u001c%^12GO.gC(F'\t\u007fKh@A\to>\u0007~/%\u0018v\u0016[\"\u0015A\\gd\u0015\u001a}4=M\u0003#}I#?\u001c\u001bo_\u001d=\u001c$Og\tb\u001a;yU?CN\"Jr>9\u0015We",
         "YH\u00050\u0011_RG\u0014\u007fmF]G\u00123SV",
         "\u0012\u0017:B\u0003#\u0012\u0017-\u001e\u000f,\b\\-\u0000\u000f9\u000f-|TZ|",
         "E\u00140X\f;[\u001c*\u0017A!A\u00163KP+A\u0001hmJ<J\u0014\"uM-N\u0019\u0014XL*@\u0018",
         "P=|\u0017$\u007fP=kK(pJvkU(eM\u0007:\u0001} \u001a;dX:eaj0\r~",
         "G'\u001c\u0004oIG'\u000bXcF]l\u000bFcSZ\u001dZ\u00191\u0018",
         "`clhk=`c{4g2z({*g'}Y*u3d",
         "To:\u0016HBZf}\u001eOY\u0017g0_{uqYA\bS\u0018uFfM{AhXzLticKbHWEcsU\b\u0011js>P\u0002fN_}S\u0002E}LF,!pwcD,=\u0012{\u0001CDH\u0012oC|-\u0010bu~^E\u0018\u0013wKDL\u0012B]@PS\u001fEZtzu\nK]wLx\u0016x",
         "}O,s\u0006fsFk{\u0001}>G&:Vs^\u001f4N'x[Xsu':rz3S7|QKL[ZBfPJj.n\"zUfY1%P@m-~TIXd G~]XK;bbac)\fYe^eQ zqbH'\n]\"bH{>SC\u0018pkX?Yn6G,PC}[o(",
         "\\^\u00156\u00002RWR>\u0007)\u001fV\u001f\u007f,\u001eF~^7\"k~V~h\u0005\u001a^_j='e\u0007|_0\u0010\fC\fL/\\3SHS\r \u0018\u007f]]\u001c+\u0012s\fN1+\u0012i\u007f\\1\b\u000eBZo\u001c(\ntLRc$\u0014`YP\u001a#j\u0003\\S\r_\u0004Ekq7\u000e;\u0005n\f\u0016%8e\u0002~\u0016(",
         "ZG\fFOuTNKNHn\u0019O\u0006\u000fI^\u0001l\u0010]vsx\u0010rLmOMOAdULS@x\u001bc\"Udw\u0018wN\u000freJMwMKjrbQySm\u001ebQyX\u0015OB-\u0006\u0010`~\u001e~{fMJ\\MqkN\u0012V+MWHOtU{X`}RrzE\u0017qbN\u000eQq^p",
         long.class,
         "fGf\u0013/\u0010mHw\\L\u001dxN",
         double.class,
         "6$:IPB=++\u0006:A)' M",
         "\u001fmV\u001e~.Lg\u001f\u0003\u001a*Q+\u0007\u001c]>\u001bk\u000b(H\f@Z5\u001f!r?>\u0016\u0003\u007f0D}W\bD\u0000Mb\n&'\n\u0003=9\"X\u0005/K'?\"\u000b,Y,Dtu\u0003>W\u0011C!\u00108\\\u0012H)\u0014?*CU\b\u001a\u007f\u00184#\u001d$\u007f:\u0001q\u00020:)\u0015k-\u001dc\u001b\tZ48@YxptCz\u001d\u0004k/LmgCbr@}W\u0006#*\u0007\u0007Y\u0014{uFg\u0006Cd=}",
         "q\u007f>?\u001ct5\u007f|9\"n/z9\u0007\u00195s.AjE{0s10K5.\u001f",
         "'U1\u0013@(j[+V'&4\u001a\u0000=W\u0013At{\u0016h\u0001rJp\u0016\u007f.{w\u0017+}&sHs,b\u001aqj+\u000f`9%{v(`\u0007Vk,\u0017d-x\bv0v\u0006rUt\u001c\u001f!{\u007f'\u000b\u001a\u0007RO\r(](hl#+G1[\fu\nW.t[*$Cxh\u000b)\u0002L(q\u00073m\u001b'x\u000b;SM,(XJ",
         "%KDoSY:WU )\n$PTpO\u001dYVOw[\u001baISf\u0014a",
         "v\u000f`pdV#\u000fueZL0R^q\u0006Ys\"7g`T',Oq\bgn\u0002]J(rG=}t\u001ev]?TYk\u0018l'Anklp2cJ=\u0015A/L+ep`'o.$\u0013@Eqv\u0017@S\u001e`.\u0011\u0010N\"iR\b\u0017f8rR\u0006p\":unbGW\u0002P+<rp\u0018`\u0017aQ!Cv'$\u0010y\u0004\f+>I!\u000f2}5\u0019r~",
         "\u0016\n5R\u0004=PQiW`4\u0001\u001dUn]\u0003}U\u007fs\\\u000fKalzP+\u001cT_B\\\fDcbN,\u000bwAbR,7okJW\u000e*\u0012\\bn\u0019?I`0P\u0006\n\u0013anv:+B\rPW2\u001fCQC\u00158lA\u000fDJ]\u000f}{wG\u0000\u001ak\\wg\u001a\u0015vVMf\taGao([)\u0010\fu\u0018\u001ehHK\u000f\u0014\u00041\u0010@1B\u000faC1",
         "_uN\"\u0018\u001fF(\u0018d{\"ka.\u000f\u001a\u001b@zB\u0004FIQY \u001aD)v~\u001b%\u001eH\u0012Y\u0018,\nHvYE>2+^G/c\u0004)fT\u00165\u0006\u0014m'\u0015b5\u001da~0$7\nvv\"\u0002#\u000bpIN\u0014?\u0015o&\u001d$\t\u001e\u0013Z\u0018\u0003+6A .\u0005;\u001be^\u000fg;\u0000OU?^\tJO%\u000f1\u0007@\u0015\"\u007fe\u0003M\u0012cO B\u0015U\u0019",
         "i-y3VRjp+5;^=lz8Wlm $n\u0007;6. .ZT5`}e;Y)y!0\u0001\u000b,o _",
         "\u0004\u0016T EOR\u0017W$u@\u0017K{ +\u001eR\u0007ZeL\u0018T\u0000R::dA\u0004w('Ag%T\u0014+Fc\rT\u0006D]I\u0016W\b/\u001c\u0003\u0019t'E\u001fR#\\\u001a,N\u0003Z\f72ab$_\u001c\t|R=|&D}p_W\u001f\u000fbX\u0004J2\u0013hc\r}b\rkI\u0002l<\u0014\u001cI6zXEZZ\tI2\u0019BR\n6",
         "\u000bwh,#$\\r#$[(W2r/7\u001a\u0003w.tjM\u0003sq$6$\u0000.#\"[",
         "\u0004\u001a@SL<\u0001\u0005\u0000\u0012%8\u0014\u0019XKI\n@]\u0000\u0012\u0014]B\u001d\u0005\u0011_m\u0007\\]V%f\u0001X\u0005V\u0015#@\u0000B,\u001e%DXB\u001c[d\u001c\u001f8QZ%\u0006\fYTEeGe",
         "\u0014fM\u000fv\u000f\b`OV\u000b\u0012@r_\u000eL\u0006\n2S:Y4Q\u0003m\r0J.gN\u0011n\bU$\u000f\u001aU8\\;R462\u0012da0I=>\u0012\u007f-33=\u0000tVeM\u0012g\u000f\u0003R\u0019\u0001a\u0004\u0000Y\u0011\u0005frQD0\u000b&@&2%5&b\u0013`:!cq\u0007z\u0015\f:C\u001bK\f)\u0019\u0001j7\u0013\fcNTa\u0018\\0?QsJQ$\u000f\u00142\u0012\u0016^\u0001\u0006jMW>^Qu\u0005l",
         "?LG[\tKp\bK_8Dm\u001fq}iJ\u0013\u000eKa^@!PD]Y\\\u000fbtXt[\u001d]\u0011PE\u001b\rxtAtG9ZUBqj.vT\u0006Y]<a\u0015@\u0001^*a\u001cb]d\nbo\u0005c]~NLbRL\u0006h\\dhx\u001bVkV[s:vJdDz/MV\u0002\u0007g\u000bRh=E\u001az\u000f\u001cTCG'Z-@GY>ZLEX\u0019\u007f3SD\u0003H-SB\u0001EYA\rA\\\u0002\u001a!R\u0016CJ!",
         "yuJ(%\u007fgn\u00158D8lorj|#ku\no6*h rj|#ku\no6*h rj|#ku\no6*h r",
         "Ndtk,RK!-6\u0015\b\u0003s\"\u0017Y\u0015\u0011a(\"d4s3\u000b\fs\u001da\u000f61l)\u0014.\u001c0T4v6\u000f5qRj<\u0000;) \u0010\u0003qkz1w\u0002v\u0019I$i:\u0001+tPL\u0003w\u001c^\u001c\u0011\u001b\u0003?T+M/sjw j$69K1f\u0011pkR\u001f\u0017g1m\\+c8\u0010R\u007fV\u0011\"6.d\r\u001e5L8.SR%0#u\\E_&i+\u0010U#=2$\u0007/",
         "$\u0012L $-w\u0018\u0005=@#+\u0004#/$1+x\u001f?)w)BM:?vF",
         "yF\u00062>nb\u0000\u00070\\5-\u0014\u0006\u0010\u0010(?\u0006\f%-\t]T/\u000b: Oh\u00126%\u0014:I87\u001d\tXQ+28oD[$<`\u001d>dUl3\fYeR\u001e\u0000\u0019G]%,=mbdS\u001b\u0017!?|'8\u001d\u0016cHWm>\u001dDC\u0012>\u0002\fHvTl\u001b\"9\u0000\u0015j\u0015\u0016M_4Ul/`V\u0017?07hUhi80<IV?3`o8",
         "i o\u000e\u000b\u007fm mrQcj&]H\n57^3OYhb70\u0012\u000bn\u000f",
         "AB_\u007fQ\u0017G\u000f\u0002xa\u0012N_\u0003h,\f}\n9(Y\"\u00143Rv\u0001H[\r\u0004}Q\u001b*",
         "oZS6pjbES~\u001d0aY\u000e(q\u00021\u001aWr\u001dihES>#?c\u0015\u0000O",
         "I\u001e\u001a>j|\u0006Z\u0016:[s\u001bM\n)<j{95*\u0019NM<6\u0006a+n;\u000f1\u0005gn\r\u000f\u0019\u0004y]\r,\u001a%*[+\u0011\u0011\u0011FL\u0001K\t#}X/\u001f<'hu\u0001\u0015!flq\u001dMc&,K9J\u0007#[O\u001aJ\u0017\u001fm]\u001d\u001555\\s\b-b\u001eG\n^\u001d#6xF,\"XkiV\u000f\u000f27q^\fpf7w\rZ\u00109`hEa",
         "f]\t7o] \u0006U2\u000bTqJu)HP6\u0019m\u0012FWe$R\u0004B\u000e;\ty0Lp&\u000bU#OO\u001f<S\u0014wJ0\bW\u0014YP\r\u000bU-2C\u0000\u001bJ\u0012Vw\u00188R|g}\u0003!Z\u001dv\r%\u001cB\"f`l$L(YI\u0000\u0005\u000e\u0000aP\u0000*o|zn\u001f&s\u0012H\u007fd\u001ajM0I`[I}u\b8\u001c3qoQ`\u0017\r'd\u00013f",
         "v}\u001b:\u001e*,sU$r4+`(+\u0019:L'\u0015sB0 v_}\u001cZrv\u0004xI:-!\u001b0r",
         "&4r$Vpk:ha1~5{L`\raG+@\u0003\u000eI\"\u001cp4I}C\f1\u0002nXG\u001a3\u0004vGTnS\u001fTet*E\u0002VQe\u0005F3AZIm4\n\n]S<b4[G&\u000bk\u0014\u000bA'.OkwUC*u\u0004kAd9E\u001bL!\u007fgL*P&g&MfAEK)NZ\u000fwxm2:P g%\t",
         "hj\bA-|2dF_Av?s\u001bC:a>\rL^?t>}\u0016PqjR",
         "\"u&\u001ca3;(pZ\u0002:)|J\u001d]\u001a/%O*^\u0005\u0011pp-l\u0000\u0003dy\u0019^\u0010\u000eEv<p\u0005;^M8A\u0004kVrQn?\u001fsn>`<m~,!]\u0003j^(*_?6!|&l\f\tu+8?'\u0018gi\u0012;`\u001crS-f\u0013(dH\u0012n6\u0013BY-x&)}e``%;\"xZ2 -#\u0017^n=h\"w\u00019\" \u0019",
         "\b:*\u0010\u0002\t\f%)Yi]\u001e#8\u0006\u0005oJec_Q8\r&c\b\u0005X\u001cc%\u0019i",
         "\t\bY~\u0006hQWM$E\u000bTWF(}jLK| {lMZD*7y\nP\u001c7Xw\u0000\n\u001bG\u000e3SPE?\u000byZS\u0010G",
         "T\"\u0006Z&\f_h\u0015\rX\u0007Zv\u0010kb\\\f*h\u0007 Q\u0000iXBa\tG\u0013",
         "v\u0015V\u0010Q>#\u0015C\u0005o$0H\u0002&U\u0002x8X\u0016=>q)c\u0013)\u0018c[^\b\r\u001aE\u001a\u0005>\u0004\bZ5XN+\nC\ra4?\u0019v8w\u0019>\rn$Y\u0006\r\u000fx D\u0014\n#G\u001cF(\n\u0011S$W\u0005P\u0005$\u0007z0\u0015y$^|=)0M\u001e_\u0012%\u001d|\u0005h4&:\"\u0018DwT9!Y@G\u0011xy\u001e:\u001c\u001epqTX\u001aS-vd",
         "-K \u0004\u0015{8Je\u0013{~/m>\u000e\u0007\u0002rN!\r\u0017r(@o\u0013{",
         "\u001a\u0010^[l)G^\u000bY\u0014pU\u0002Z\\d_BL\u0004\\]HFj\u001fLxT@@\u0017_m_\u0004\u00135ZsxBc\fFVt\u0018G\u0006Ar\u007f\u0018M'\u001dRO4N+\u0017nVEG\u001dIZ_\u0019T\"cJs(n\u0005\\o$\u000bE!Ah/#|\f~Ow\u0006i\bz]M(V.b\u007f)\u0018H$&/mD\u0013\u001d\u0016j,\u001cTg\u001apuD_YL{%\u0017.",
         "yR\u0019<\u0004,*XP!`(7\u0014R+\u00071W`m(\"\u0015aen\u0004ZpBbW3><BTW\u001b?\"qTt\u0018\u001eqwrI\u0013*\u001d`X\u0013\u000b\u0018&tvG>\u001c3YXM#]7]D\u0015a\u001dwg`\u0012\u0005\u0018\u0000cC\u0012\u0015$6qDM7\u000e\u0007_Qu`%\u001c&\u0007E!\r#juzZ\u001a1bF\u00179X}p_(d\f,!\u0003H;[3i8",
         ";\u0002\u0014N\rN}YHKiG,\u0015\u001fx1OFrW\u007f;PIGPy\u0002\u007f\u007ffDu\u0014LnGus\u0006datLZ0Y>XaI\u0007\u001bmkEQPyN\tm\u000f\u0017ix{rmXF\u007f]qMV|]A@y\u0007H>rr\u0004\nkL^be\u0016pXdB~9\u007foF`q2MrW\u00104RZ=\u0004T\u0004\u0017\u001beC.\b\rB=H\u0010^\u0006\u0012n9",
         "7c0Y\u0013ox'<]\"`e0\u0006\u007fsn\u001b!<cDd)\u007f3_Cx\u0007M\u0003Zn\u007f\u0015rfR_?\u0005W\u0003Cnc1u\"@kN&Y#\u0004Cy4NbB\u001bz\"Nk`G@\u0002M\u0018\u0007yyva;`Hh\u000eG+fr\\\u0013y\u001cTAW2Y=f^^'b!\u0000\u001dC\u0003}\u001f?\u0012z(r%UNb qZ\u0001Nds':^\u0019{;\u001c",
         "2dy\u001fC(>lo\f2p2~\u007f\u0005^Bc9#]\n\u001559!\u001fHi.b.\b2{4g%\u0019\btnb$b",
         "K@7)q)\r\u001bk,\u0015 \\WF3o#\u0012'@!S\nAG4nX!\u001c'G1K|\u001a\u0011i\u0017U\u000e\u001aKw7..\nBGke;>\u001bQ3t*3Gl\u001cL 08=\u000f{z\u001d\"W\u0001Y$\u001e!w\u0011i\u0003=\n|\f.'@'V\u0014t$\r;l\u0003I<O<B\u001eM#\u001c%AS.=MFwck|\u0015\u0001\roq%M\n39zu\u001e{",
         "?L1D-O&@2SOIi\n\fz\u001eG\u0017\u001b6f)M%E9Z.Q\u000bw\t_\u0003V\u0019HlW2\u0016\tm\tF\u0003J=O(E\u0006g*c)\u0001.P8thGvS.tae*i\u000ew\u0012\u0002\u0014Pz[1e%A\u0002}!c\u001fu\u001fC\u0016Q,~>c7c3w+X+\u0005pj\u000fG\u0015:5P<XoYw\u001c.AP\u00017\u0011x\\`DvI?&nV.\u0016~F1\u00011^E",
         "R%//-^\u0007h.s\u0016\u0003\u00114\u0018\u000eG\ro%\"\u0012p\u0007]{-.w\u001bsI\u001d+Z\u001cavx#k\\qS\u001d2Z\u0000Eq<1_-R]=uw\u001a@J|3/\u0019VJu\u0011s#vI\u0006vM\u001a\u0002e%\u0011|\u000bzC5\u0017F?g}\u0002%u4F]#\u0017j=Sf?q) wy\u0001N{\u0000[e5sw\bMvD!p\nWr=u(\rO\u0018$4f^Qa87|\u001a=&(/,]]y\u007f0df",
         "\u0002`0\u0005La\u0006\u007f3L'5\u0014y\"\u0013K\u0007@?yJ\u001dP\u0004z:\u000bN1\u0001ezJ'",
         "b@3'-\u001bsA\u007fzIO1\t6w6OlwIA&R_TW%\u0015qZF<*\b\u0015'kCJ%p$kkE\u000bEO\\G%;u[XCd\u0004vei`{\u0004d~G<`pUaO2c7u`j5u\u0015hYT]^6gl\u001frG3Z{wgzqzLERj\b\u0017Pj0\u001b+St\u001eb!yVb\u001f\r%%K'\u001emzrTo%",
         "'N\u0003G-\u0006<\b\u0002EO]s\u001c1`\u001eS\r\r\u000b|)Y?S\u0004@.E\u0011a4E\u0003B\u0003^QM2\u0002\u0013{4\\\u0003^'Y\u0015_\u0006s0u\u0014\u001b.D\"bU]vG4b\\\u007f*}\u0014a/\u0018\u0014D`M\f\u007f%U\u0018k\u001cy\u001fa\u0005U+K,j$u\ny3c1N\u0016\u001fp~\u0015Q( 5\u0000?T\u001f\u001au]4\nm\u001b7\u0005bJ]^v]%0",
         "oB5B|{t\u00044@\u001e ;\u0010*bs\u0002{R\u0010Xp\u007fN\\\u0004BG\u001c[\u0007\u001azb{eY!T\\u}^)\u001fx.z\\2_a<Qb$estR~\u0002o|\u000fFu\u0016~U\u0000lAcDsyo\u0004\n@B<*PbJO\u001e\\S\u001eZ.?j`\u001ae]!mw*~O\u0005}}<%%=*\u0001!\u0015`|rF[_&%sNa\u001f{.-<",
         "MN?\u0002\u007f/R_$\u0014@jDB6\u0007;})\u0007#@}j\u0019Bb\u0018:\u0010\u0012Df@: W\u0005>\u0007@",
         ".l2yLu-1`\u007f!yz-1rMK*nj*\u0010\u001cqokd@sr!6/!~n8jz\u001b,k.k\u0015Ce~j>/\u0011`hkQ",
         " k7,\f4#6e*a8t*4'\r\n&gjxaa}6i1_7vf:@",
         "\u0015c\u0001&\t\u0011\u000e%\u0000$kJA1\u00150\fS!E*3)w\u0017@)\u001fQ\u00124G\u0010(5^4q\u0010\u00004@\u0007q3\u0003\u0015\u0013\u0001W\u000e\b!\u007f\u0016}T\u0010\u0013D\u0002S\u0000%\u0017Q/}\n8VU+aRz\u0016\u0015\u0011EU\u001e\u0013b\u0015fU\u000e/T\u0007a\n,\u0005e)t2{.~P\"\u0002:\u0006A\u001cP=A\u0011\u0017\ry\u001d{QJ\u0006'o}\u000fOPlQ+\u0004\u001f\u0003\u001d",
         "k\u0011)bL\u0012`[:52\u0019eE?S\bB3\u001aG=\u000f\u0011nM.>RCh ",
         "\u0005^tS5s\u0003\u0013)T\u0005v\nC(DHh9\u0016\u0012\u0004<FS/yZe,\u001f\u0011/Q5\u007fn",
         "q\u0019\u0018g\u001e&n\b\u0003q!cx\u0015\u0011bZt_\u001a\u0000uZ\u0019.\u0013A%[)kR\u0019b!\"mVAb\u0011g,\u000e\u0006\u0018",
         "0Sg?R\u0014\u007f\u0017k;c\u001bb\u00002\u001e\u0018\u0014)Cw\u0001\u0005!5kL\u0018,A-PO7\u0007A1b_6\u0007\u0004\u0004w\u007f\u0004\"2+S]\u000b\u001fG?gw\u0015\\>qkc)\u000f\u001a7jn\u0006\t\u0001\u001fn60\\!7Jc\u0016 !\u001fOR\u0002-O\u001cIb\u0015\fG\u0011^2\u0005\u0003\u001a\b^t7\u001c0wTDYX\u0006s\u0011wi\u001dG+V\rb\u001bCsV='Z\u001b4,",
         "XY\u000bENoD^R\u0011 zYFPLLH\r\u0007\f\u0011 #PZ\rZ\u001eu[\n^+",
         "ONmF#8\t\u00151CG1XY\u000b|\u0016?&H1`!5\u0014\u0016>\\&):$\u000eY\u000b.(\u001bkQ:n8>\u000e@\u000b2\f\u001c/C\u000e\u001f\u001b0.\u0007&(\t'oA~+\u001f'fc\"\u0011?$\u0015\u0004\u001c(K\b6c-93.&e\u0017\r.\u0010\u0011W$\u0006\u000f00e;\u000f\u001a\u000b,\u0003x\u0012>\u0014\u0012<<1\u0006\u0004<\r8.\u0005MW\u0002+5NN7]|*\u0006u",
         "+M\u0015*O\r-CM4pW T\u00139\u0019[\u0019Z\u0013)\u001d={W\u0017i\u0001\u0003-\\G:p",
         "\u0016m\u0010mg\u000bRmRkY\u0011Hh\u0017UbJ\u00135o;d\u0019C`\u000689KE\r",
         "D\u000foqdW\u001c\rlv\u0007]\u0015\f7zkoCNn!78C\bj }\b\u0006I2g\u0007",
         "<HR;x\u001c8WQr\u0013H*Q@-\u007fz~\u0017\u001bt(-:\u0016\u001bv\"D<KF#\u0013",
         "_\u0012\u001af6qA\u0010Yu\u000fi\u0002\u0006$Q\u007f`\u0014d\u0014u3|SU?IE~Ue8iWOLo?G?]E\u0012VLahh\u001aVlDsmP\u0006^cTir;FlH\u0015N[qU3Tc\u0004KtJT\u00138H\u007feNo\u001a4?Gik#4F]|\u0017X\\tOJ\u0017\u000fgEbq\u0012\"\f3hN\u0017\u00172ec\u001eDf",
         "@+ST%g\u0000vX\nW8\u0016?\u007f\r\u001emfwS\n\u0018\u001c\\O]S\u000fcWu\u000b`<\u0001\u000b|kV4leuMs\u0011fynS\n2e\\cIm\u0010\u001esCi\\&\u0000E)JAj\u0014\u0003oK\\/\u0012\u0003Z|h8\u0014}lC\f\u001c>k+hk0?[S^W\u000b4|#Us\u0017\"cU\u000b0l%\u0007.I\u0000)d_i3",
         "\u0014\u00157]\u0018]RNkX|T\u0003\u00026K\u0003T^|I}\u0013Im_W\u0019 jhM<\u0016=\u000e\u0015`Cv\u0010k\u0016`ky>^}WG\u0019\u000eniSCX1mWb`G1\u007fLL<\\ENSD2_\u0002nRa5I sk_]b\u0003|^\u0014r{\u0006AI|gFDa~NRV=\fba0'E\fLB`NFQ\u001eD\r\u0019\u0010P\u0015\u0015mFGO].",
         "\u007fAbTQcc\u001bf[-ju\u0007{CAX%J$\u001c\u0012\u000f}\u0019dUCvh\u0018!B-",
         "c?\u0016\\~>v$\u001dZ\u001amc!)Tqc\u0004f\u0014\f*ih7^\u0002t\u0003:7\u0005\u0007!ce`\u001aO\u001a",
         "0)e\u0003\u0002R/5tLx\f!8s0\u001e\u0016LswLE\u0010|66\u0014\u0002jw02L\u0002Z2qj\u000bx",
         ";w/@A\u0002l{-T<\u001c5J8H]\u0006=\u0011.\t\u0002\u001d(m5R\r\nR"
      };
      q = var45;
      String[] var46 = new String[118];
      var46[5] = "java/lang/Integer";
      var46[6] = "java/lang/Boolean";
      var46[9] = "java/lang/Void";
      var46[50] = "java/lang/Long";
      var46[52] = "java/lang/Double";
      r = var46;
      double var10000 = Math.pow(0.2F, 3.0);
      long var33 = 4620693217682128896L;
      var10000 *= 8.0;
      long var35 = 4594572339843380019L;
      var10000 *= 0.15;
      long var37 = 4562254508917369340L;
      m$$SffF3bMyZBrql7ZIrTAI7JEOJCVHGBUfDIW4SfQNQPmsy7uJeU4XOvALnAxv8K2NEedLTbcpuwqzElstg3cYUQuVL7l6CZC6f = (float)(var10000 - 0.001);
   }

   public static class VisibilityRule01 implements Predicate {
      private AntiCheatModule m$$KDZlAOvpXwx0SIackoUX2CjHfL6S1mU853t581r0qmg3u3fGnuyoCmuoWUldpCrpsn7KLLLzzyav4j4BaA8xBZ38Ut81jXVy2;

      public VisibilityRule01(AntiCheatModule var1) {
         this.m$$KDZlAOvpXwx0SIackoUX2CjHfL6S1mU853t581r0qmg3u3fGnuyoCmuoWUldpCrpsn7KLLLzzyav4j4BaA8xBZ38Ut81jXVy2 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$KDZlAOvpXwx0SIackoUX2CjHfL6S1mU853t581r0qmg3u3fGnuyoCmuoWUldpCrpsn7KLLLzzyav4j4BaA8xBZ38Ut81jXVy2.m$$JTFgqfKjgO3HVnF0WYluJLdvcQo80puAHndGm5zABLa9NkALiwZNOROS6cIDBNaXfWshPuRBKFMqPMNorWrl9kQPkssNUSuJd;
         Boolean var3 = (Boolean)var2.getValue();
         return var3;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private AntiCheatModule m$$xYb1EOElQ96psnrPxSx6J3L1DO6lrJakbCgmDGyzblZ5KldIT6d5q3vowwxcpWezGaIcEOciyYBNCDSvt0I5ezKERkHLat3OB;

      public VisibilityRule02(AntiCheatModule var1) {
         this.m$$xYb1EOElQ96psnrPxSx6J3L1DO6lrJakbCgmDGyzblZ5KldIT6d5q3vowwxcpWezGaIcEOciyYBNCDSvt0I5ezKERkHLat3OB = var1;
      }

      @Override
      public boolean test(Object var1) {
         return false;
      }
   }
}
