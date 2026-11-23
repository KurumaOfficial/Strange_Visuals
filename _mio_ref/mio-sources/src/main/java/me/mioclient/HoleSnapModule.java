package me.mioclient;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import java.util.stream.Stream;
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
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.CollisionView;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class HoleSnapModule extends Module {
   protected MioType0042 m$$kJQvH1imw1gTuBjh4rM5RNDZuLDSkm3MlqTG1UsVbhffWT4X5DEsUCmBz9kaXB73heFwz2AYQMxsm5e6MqtJv6Kyos1ILadnV;
   private MioType0042 m$$T5S3AzaAwqaIVDhu914lEUj2zIPrSI2QRK3ww2gdLKziS6EvUGjlphWBRCCXnAQMhDzrOjyBJy7EQ0VFcA4bpkppNNrx7yRkR;
   private MioType0042 m$$j0XzO0WNw1KbUZvyDbgGTJyBCJGYDRPBz3pzAulWUGLnRvTSziJVKE06ZimT8HF8AvM9nb3YccLNqzESfg4PmsG0o9Qa4NYHw;
   private MioType0042 m$$ci0hnQYNzFsqKRQ3lXGXQSTlzaKqs8MVaNgYHRThehUNPJPaAxxlBOhfj93LX8RdPyq3JIZ6OXxnaZoYJcyYzDxWKs7wHRzy2;
   private MioType0042 m$$djlid9toY8w5GakFHS3qfNfUmyD9Jzf7i4mk7p6FGC4lfLcWHdqLMFhm9RxQYeJrqW9yuXKuo2ICHl0vulCMN2A9B3dYSJdPY;
   private MioType0042 m$$4N6cX6whGygX5IoX1hNwD1XC1mV7Gl9Hy0SlkkmMSqqReg84rAsXjex4oXUt2rxZ4lsF36GT1WWOLgHpethowtmvnAsUel6FH;
   private MioType0042 m$$TNTyKCAZNLZpHsMLLKvscv9SHj1CMGKwx41ilW62lt3FhCsWZcLQszOleMIA0hAx8mmLRbjeBvl8De6Y3jKZP801FrH8I9sw4;
   private MioType0042 m$$PIsRLFqXKb50OahBDhqjxgX6nuvdSLznHnwUYzeNRIRi9G2AnY6eeVG8oBVuEEUVfpO1rOJdU3yx4FbiPKUIPOyDcuWtNCyYi;
   private MioType0042 m$$zr4eQHffpqyQSng1h5HxTik1rdHIZiwheOm68SHBgwjrPIGkfrYLXFpPBEO0JRn9SUe3RzguucYFCV951iiQbEgxjHwNC1WHI;
   protected MioType0042 m$$33fdIOIgxNuMHbserMKfTvjhfjXIQehCRWsZWXT2ywBrG4ziUjh7tyyncuMOh3qXJHKR26dWNBd3n9RQ4zIUjn2jMoBeZAEN7;
   protected MioType0042 m$$5OKTEDHWBMCBKpfSlo3PviFzDoFFw1VfoeJm9I0aKHphcsowIEdeWkBkCvWxrzKvJNymOTYudUoeCYrjLNd3eWGGyhq6GZzwV;
   protected MioType0042 m$$LUotIs5inCDlWZJaQdzPLAxVkeZxs4AzzCintKYWeNpBQrPAQM7SkpeVi5JZHXfRKv7virdSSWwtL04z9Xka0H7TwQo9jQycn;
   private MioType0042 m$$ddeyDAR2svuAqZrJXk4xAYRhAWQGXLDr9VyCyQpVKUbMBLsb1wXEqtQ4uQi7be7mOidgrOBM0RI2OArrcmQV15Y5ykQ0MCpVN;
   private MioType0042 m$$YEjhNm4rEu7fIUV1AwMBZA8b7h7spJVBipPWBpkZwBq4fo6nEFYZKjPJklmzEc0RdSmDM631mmTJRPYyd4TQMzSc925lQTHGZ;
   protected MioType0042 m$$Dt9GUfj9337jE4xsC7N2CZ5PYj0frT1KWfAGYFJ7P34SHdgyh21CsvpKqfQErrkr77N2XYZq7qiaLcnnjDXrHU3f1ZcVfr7NQ;
   protected MioType0042 m$$5rXG1lb950Y1F6YIHD8tuRVJB1JJEsdTXDQMToZWbO85Pt3zSMSjQS29BbpsdIaC59kg7lsvbiCbquwwLtokLlEjVNICWU8jz;
   private MioType0042 m$$e3hulAeWwjfNsbEqTIvxRyuHlrFFK8VMTmlZDqieLJHwOARYCQrw1I406eMVqDIeqKNY09WuOR2PGlI4Ci0CqzsihjQAM6M6b;
   private final MioType1220 m$$HkVWUIwxqqj8exSQpxskS7aw62AL3nbTn7n4buHSRewezjDh0ftOSIq7pDP3S7wMYmQltfTPwxsn5wd25KKxYJ6eb8TQwAlRj;
   private final MioType0557 m$$vzn0STmJZCe7r10Zdjk45OqudrKK04izqDu0hHj8sEbHgDHl6esRbPcRpsHRf8nO12oZiX8BeHw4h9fdugUn0j87RjtfWmLG3;
   public final MioType0557 m$$tG3iskWQgRLgVxHew6pcmk4lxzZmFahRSEkvgQyWFCCtgO9Hk1nAwjUjkscgcC7k7h0quIQFKu2JDxJkCeUCQu723hJYFOxP2;
   private HoleSnapModule.MioType1504 m$$xFcJ6b5JMYJVl1r7rBqwHQ08pDRJOr3VrCKkrf3CfryWV3ApaAmbrzyxzAz7MqntKoh96Tp6C5m0MchArOWLSLej2e407BmQP;
   private boolean m$$h3fC6ZHGu8osAVjZwkFMLDq2KesJQduvyd6bmJ5wOi0gZRXu9k8e5RDyUWCMKJ0A1bzOcqkNCYe0E1bPpE1kJruLktSCzewR2;
   private boolean m$$jAPDgecGsifY8CLGvI8DlmcSnocfeT2VssYSED3xHcPpVrGR1EXdPsH5Qq3pfWKUiOjju74zsz2mfESq21hMZCmGFo5t93uL3;
   private static int protectionSeed = -1892069060;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public HoleSnapModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT, recoveredText$2(), recoveredText$3());
      HoleSnapModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$HkVWUIwxqqj8exSQpxskS7aw62AL3nbTn7n4buHSRewezjDh0ftOSIq7pDP3S7wMYmQltfTPwxsn5wd25KKxYJ6eb8TQwAlRj = new MioType1220(this);
      this.m$$vzn0STmJZCe7r10Zdjk45OqudrKK04izqDu0hHj8sEbHgDHl6esRbPcRpsHRf8nO12oZiX8BeHw4h9fdugUn0j87RjtfWmLG3 = new MioType0557();
      this.m$$tG3iskWQgRLgVxHew6pcmk4lxzZmFahRSEkvgQyWFCCtgO9Hk1nAwjUjkscgcC7k7h0quIQFKu2JDxJkCeUCQu723hJYFOxP2 = new MioType0557();
      MioType0042 var10000 = this.m$$4N6cX6whGygX5IoX1hNwD1XC1mV7Gl9Hy0SlkkmMSqqReg84rAsXjex4oXUt2rxZ4lsF36GT1WWOLgHpethowtmvnAsUel6FH;
      String var10001 = recoveredText$4();
      MioEnum0731 var4 = MioEnum0731.MIN;
      String var3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
      var10000 = this.m$$e3hulAeWwjfNsbEqTIvxRyuHlrFFK8VMTmlZDqieLJHwOARYCQrw1I406eMVqDIeqKNY09WuOR2PGlI4Ci0CqzsihjQAM6M6b;
      var10001 = recoveredText$5();
      MioEnum0731 var7 = MioEnum0731.MIN;
      String var6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
   }

   @Override
   public void onToggle() {
      MioType0557 var1 = this.m$$tG3iskWQgRLgVxHew6pcmk4lxzZmFahRSEkvgQyWFCCtgO9Hk1nAwjUjkscgcC7k7h0quIQFKu2JDxJkCeUCQu723hJYFOxP2;
      var1.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      HoleSnapModule var5 = this;
      MioType1530.MioType1531 var4 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
      var4.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5);
      int var7 = 1180309965;
      HoleSnapModule var6 = this;
      this.m$$xFcJ6b5JMYJVl1r7rBqwHQ08pDRJOr3VrCKkrf3CfryWV3ApaAmbrzyxzAz7MqntKoh96Tp6C5m0MchArOWLSLej2e407BmQP = var6.m$$q0yhVv5ALWDCFlE5Hf6EEXUO8sEA5EFH6wo2R1bgnBoWTbhBUbCKNFtRYlu7K8kJcl4QVLn6HlI4WWZXZX5Hx7SwTag9hR6rC(
         var7
      );
      int var9 = -130419953;
      MioType1494 var8 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
      boolean var2 = var8.m$$e5aD5lPFjoiq4WB5STjPMHgHaYPTo0uXm0vU5KrnkwtPn8ux5MG9Ia4zjM6vRJjZcg61gDVFg5kMSBzs3VPOHA6pHGBNfVKEO(var9);
      ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var10).isOnGround() && var2 != this.m$$h3fC6ZHGu8osAVjZwkFMLDq2KesJQduvyd6bmJ5wOi0gZRXu9k8e5RDyUWCMKJ0A1bzOcqkNCYe0E1bPpE1kJruLktSCzewR2) {
         this.m$$h3fC6ZHGu8osAVjZwkFMLDq2KesJQduvyd6bmJ5wOi0gZRXu9k8e5RDyUWCMKJ0A1bzOcqkNCYe0E1bPpE1kJruLktSCzewR2 = var2;
         int var12 = -1036018400;
         MioType0557 var11 = this.m$$vzn0STmJZCe7r10Zdjk45OqudrKK04izqDu0hHj8sEbHgDHl6esRbPcRpsHRf8nO12oZiX8BeHw4h9fdugUn0j87RjtfWmLG3;
         var11.reset(var12);
      }

      int var14 = 208721634;
      HoleSnapModule var13 = this;
      if (!var13.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3(var14)) {
         int var16 = -40664456;
         HoleSnapModule var15 = this;
         if (!var15.m$$dtTa3kMDCVPvFcNcpSPNHuczU3QhmlrNOkXxeFTAow7xOagyjpdjOqrBjjVuFaf50zeR1NVpOWPQGRK4FIXJgwlokQKszGAfn(var16)) {
            int var18 = 1098359757;
            HoleSnapModule var17 = this;
            HoleSnapModule.MioType1504 var3 = var17.m$$q93G2NeivRN2txoZXFaCAVsCREIr1dcFWJGbpVQlDbhQUvLyEAwL6hQgRFHFY985DqON8br0iVHVvFTCUwq52Qnar1pccmH0z(var18);
            if (var3 == null) {
               this.m$$jAPDgecGsifY8CLGvI8DlmcSnocfeT2VssYSED3xHcPpVrGR1EXdPsH5Qq3pfWKUiOjju74zsz2mfESq21hMZCmGFo5t93uL3 = false;
               return;
            }

            int var19 = -1555323580;
            if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var19)) {
               int var21 = -1223290350;
               MioType0626 var20 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
               var20.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3(var21);
               MioType0626 var10000 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
               HoleSnapModule.MioType1504 var22 = var3;
               Vec3d var10001 = var22.a();
               int var24 = 628622988;
               Vec3d var23 = var10001;
               float[] var33 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var23, var24);
               boolean var28 = true;
               int var27 = 99999;
               float[] var26 = var33;
               MioType0626 var25 = var10000;
               var25.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26, var27, var28);
            }

            this.m$$jAPDgecGsifY8CLGvI8DlmcSnocfeT2VssYSED3xHcPpVrGR1EXdPsH5Qq3pfWKUiOjju74zsz2mfESq21hMZCmGFo5t93uL3 = true;
            MioType0042 var29 = this.m$$33fdIOIgxNuMHbserMKfTvjhfjXIQehCRWsZWXT2ywBrG4ziUjh7tyyncuMOh3qXJHKR26dWNBd3n9RQ4zIUjn2jMoBeZAEN7;
            Boolean var30 = (Boolean)var29.getValue();
            if (var30) {
               int var32 = 1113215696;
               MioType1220 var31 = this.m$$HkVWUIwxqqj8exSQpxskS7aw62AL3nbTn7n4buHSRewezjDh0ftOSIq7pDP3S7wMYmQltfTPwxsn5wd25KKxYJ6eb8TQwAlRj;
               var31.m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb(var32);
            }

            return;
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
      int var5 = 208721634;
      HoleSnapModule var4 = this;
      if (!var4.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3(var5)) {
         label50: {
            int var7 = 1180309965;
            HoleSnapModule var6 = this;
            this.m$$xFcJ6b5JMYJVl1r7rBqwHQ08pDRJOr3VrCKkrf3CfryWV3ApaAmbrzyxzAz7MqntKoh96Tp6C5m0MchArOWLSLej2e407BmQP = var6.m$$q0yhVv5ALWDCFlE5Hf6EEXUO8sEA5EFH6wo2R1bgnBoWTbhBUbCKNFtRYlu7K8kJcl4QVLn6HlI4WWZXZX5Hx7SwTag9hR6rC(
               var7
            );
            MioType1494 var10000 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
            int var8 = 1396976350;
            BlockPos var10001 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var8);
            int var11 = 28274283;
            BlockPos var10 = var10001;
            MioType1494 var9 = var10000;
            if (var9.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var10, var11)) {
               MioType0042 var12 = this.m$$TNTyKCAZNLZpHsMLLKvscv9SHj1CMGKwx41ilW62lt3FhCsWZcLQszOleMIA0hAx8mmLRbjeBvl8De6Y3jKZP801FrH8I9sw4;
               Boolean var13 = (Boolean)var12.getValue();
               if (var13) {
                  if (this.m$$xFcJ6b5JMYJVl1r7rBqwHQ08pDRJOr3VrCKkrf3CfryWV3ApaAmbrzyxzAz7MqntKoh96Tp6C5m0MchArOWLSLej2e407BmQP == null) {
                     break label50;
                  }

                  long var14 = 4576918229304087675L;
                  if (this.m$$xFcJ6b5JMYJVl1r7rBqwHQ08pDRJOr3VrCKkrf3CfryWV3ApaAmbrzyxzAz7MqntKoh96Tp6C5m0MchArOWLSLej2e407BmQP.b < 0.01) {
                     break label50;
                  }
               }

               int var18 = -1036018400;
               MioType0557 var17 = this.m$$tG3iskWQgRLgVxHew6pcmk4lxzZmFahRSEkvgQyWFCCtgO9Hk1nAwjUjkscgcC7k7h0quIQFKu2JDxJkCeUCQu723hJYFOxP2;
               var17.reset(var18);
            }

            int var20 = -40664456;
            HoleSnapModule var19 = this;
            if (!var19.m$$dtTa3kMDCVPvFcNcpSPNHuczU3QhmlrNOkXxeFTAow7xOagyjpdjOqrBjjVuFaf50zeR1NVpOWPQGRK4FIXJgwlokQKszGAfn(var20)) {
               int var21 = -1555323580;
               if (!MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var21)) {
                  int var23 = 1098359757;
                  HoleSnapModule var22 = this;
                  HoleSnapModule.MioType1504 var2 = var22.m$$q93G2NeivRN2txoZXFaCAVsCREIr1dcFWJGbpVQlDbhQUvLyEAwL6hQgRFHFY985DqON8br0iVHVvFTCUwq52Qnar1pccmH0z(
                     var23
                  );
                  if (var2 == null) {
                     this.m$$jAPDgecGsifY8CLGvI8DlmcSnocfeT2VssYSED3xHcPpVrGR1EXdPsH5Qq3pfWKUiOjju74zsz2mfESq21hMZCmGFo5t93uL3 = false;
                     return;
                  }

                  MioType0042 var24 = this.m$$YEjhNm4rEu7fIUV1AwMBZA8b7h7spJVBipPWBpkZwBq4fo6nEFYZKjPJklmzEc0RdSmDM631mmTJRPYyd4TQMzSc925lQTHGZ;
                  Boolean var25 = (Boolean)var24.getValue();
                  if (var25) {
                     MioType0042 var26 = this.m$$ddeyDAR2svuAqZrJXk4xAYRhAWQGXLDr9VyCyQpVKUbMBLsb1wXEqtQ4uQi7be7mOidgrOBM0RI2OArrcmQV15Y5ykQ0MCpVN;
                     Boolean var27 = (Boolean)var26.getValue();
                     if (var27) {
                        HoleSnapModule.MioType1504 var28 = var2;
                        double var57 = var28.b();
                        long var29 = 4576918229304087675L;
                        if (var57 < 0.01) {
                           return;
                        }
                     }
                  }

                  HoleSnapModule.MioType1504 var31 = var2;
                  Vec3d var58 = var31.a();
                  ClientPlayerEntity var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Vec3d var34 = ((Entity)var32).getEntityPos();
                  Vec3d var33 = var58;
                  Vec3d var59 = var33.subtract(var34);
                  double var37 = 0.0;
                  Axis var36 = Axis.Y;
                  Vec3d var35 = var59;
                  Vec3d var39 = var35.withAxis(var36, var37);
                  Vec3d var60 = var39.normalize();
                  int var41 = -389614214;
                  boolean var40 = true;
                  double var61 = MioType0993.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var40, var41);
                  MioType0042 var42 = this.m$$djlid9toY8w5GakFHS3qfNfUmyD9Jzf7i4mk7p6FGC4lfLcWHdqLMFhm9RxQYeJrqW9yuXKuo2ICHl0vulCMN2A9B3dYSJdPY;
                  Float var43 = (Float)var42.getValue();
                  double var62 = var61 * var43.floatValue();
                  HoleSnapModule.MioType1504 var44 = var2;
                  double var47 = var44.b();
                  double var45 = var62;
                  double var50 = Math.min(var45, var47);
                  Vec3d var49 = var60;
                  Vec3d var3 = var49.multiply(var50);
                  double var55 = var3.z;
                  double var53 = var3.x;
                  MioType1362 var52 = var1;
                  var52.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var53, var55);
                  return;
               }
            }

            return;
         }

         HoleSnapModule var16 = this;
         var16.disable();
         this.m$$jAPDgecGsifY8CLGvI8DlmcSnocfeT2VssYSED3xHcPpVrGR1EXdPsH5Qq3pfWKUiOjju74zsz2mfESq21hMZCmGFo5t93uL3 = false;
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   private void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(MioType1257 var1) {
      if (this.m$$jAPDgecGsifY8CLGvI8DlmcSnocfeT2VssYSED3xHcPpVrGR1EXdPsH5Qq3pfWKUiOjju74zsz2mfESq21hMZCmGFo5t93uL3) {
         int var4 = 208721634;
         HoleSnapModule var3 = this;
         if (!var3.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3(var4)) {
            int var6 = -40664456;
            HoleSnapModule var5 = this;
            if (!var5.m$$dtTa3kMDCVPvFcNcpSPNHuczU3QhmlrNOkXxeFTAow7xOagyjpdjOqrBjjVuFaf50zeR1NVpOWPQGRK4FIXJgwlokQKszGAfn(var6)) {
               int var7 = -1555323580;
               if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var7)) {
                  int var10 = 2142634138;
                  boolean var9 = true;
                  MioType1739 var8 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                  var8.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var9, var10);
                  int var11 = 1065353216;
                  int var14 = -412451317;
                  float var13 = 1.0F;
                  MioType1739 var12 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                  var12.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(var13, var14);
               }

               ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Box var10000 = ((Entity)var15).getBoundingBox();
               ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var18 = ((Entity)var16).getY();
               Box var17 = var10000;
               var10000 = var17.withMaxY(var18);
               long var20 = 4587366580439587226L;
               double var23 = 0.05;
               Box var22 = var10000;
               Box var2 = var22.expand(var23);
               ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (((Entity)var25).isTouchingWater()) {
                  MioType1494 var37 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
                  ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  BlockPos var27 = ((Entity)var26).getBlockPos();
                  BlockPos var10001 = var27.down();
                  int var30 = 28274283;
                  BlockPos var29 = var10001;
                  MioType1494 var28 = var37;
                  if (var28.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var29, var30)) {
                     Box var31 = var2;
                     Stream var32 = BlockPos.stream(var31);
                     if (var32.count() == 1L) {
                        int var35 = 979265132;
                        boolean var34 = true;
                        MioType1739 var33 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                        var33.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var34, var35);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m$$dtTa3kMDCVPvFcNcpSPNHuczU3QhmlrNOkXxeFTAow7xOagyjpdjOqrBjjVuFaf50zeR1NVpOWPQGRK4FIXJgwlokQKszGAfn(int var1) {
      if (this.m$$xFcJ6b5JMYJVl1r7rBqwHQ08pDRJOr3VrCKkrf3CfryWV3ApaAmbrzyxzAz7MqntKoh96Tp6C5m0MchArOWLSLej2e407BmQP != null) {
         return false;
      }

      MioType0557 var10000 = this.m$$tG3iskWQgRLgVxHew6pcmk4lxzZmFahRSEkvgQyWFCCtgO9Hk1nAwjUjkscgcC7k7h0quIQFKu2JDxJkCeUCQu723hJYFOxP2;
      MioType0042 var2 = this.m$$j0XzO0WNw1KbUZvyDbgGTJyBCJGYDRPBz3pzAulWUGLnRvTSziJVKE06ZimT8HF8AvM9nb3YccLNqzESfg4PmsG0o9Qa4NYHw;
      Float var3 = (Float)var2.getValue();
      double var10001 = var3.floatValue();
      TimeUnit var7 = TimeUnit.SECONDS;
      double var5 = var10001;
      MioType0557 var4 = var10000;
      return !var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var7);
   }

   public HoleSnapModule.MioType1504 m$$q93G2NeivRN2txoZXFaCAVsCREIr1dcFWJGbpVQlDbhQUvLyEAwL6hQgRFHFY985DqON8br0iVHVvFTCUwq52Qnar1pccmH0z(int var1) {
      MioType0042 var13 = this.m$$zr4eQHffpqyQSng1h5HxTik1rdHIZiwheOm68SHBgwjrPIGkfrYLXFpPBEO0JRn9SUe3RzguucYFCV951iiQbEgxjHwNC1WHI;
      Boolean var14 = (Boolean)var13.getValue();
      if (var14) {
         int var15 = ((1489248660 + (protectionSeed ^ var1) ^ 29) >>> 10 | (1489248660 + (protectionSeed ^ var1) ^ 29) << 22) - (var1 << 19) ^ 2346580;
         if (MioType0340.m$$16IZUxagUgprIIYIOb7fKXUnTdrfbYkUh43bhM3FGUsGzdbQgTpHl1tNl0oPhURC7YEsteJkMTyHlbHhqrJuQryDBe0OgQ0n1(var15)) {
            return null;
         }
      }

      if (this.m$$xFcJ6b5JMYJVl1r7rBqwHQ08pDRJOr3VrCKkrf3CfryWV3ApaAmbrzyxzAz7MqntKoh96Tp6C5m0MchArOWLSLej2e407BmQP != null) {
         return this.m$$xFcJ6b5JMYJVl1r7rBqwHQ08pDRJOr3VrCKkrf3CfryWV3ApaAmbrzyxzAz7MqntKoh96Tp6C5m0MchArOWLSLej2e407BmQP;
      }

      long var16 = 4666722622711529472L;
      double var2 = 9999.0;
      MioType0045 var4 = null;
      Vec3d var5 = null;
      ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var18).getEntityPos();
      long var19 = 4576918229304087675L;
      double var26 = 0.0;
      double var24 = 0.01;
      double var22 = 0.0;
      Vec3d var21 = var10000;
      Vec3d var6 = var21.add(var22, var24, var26);
      ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10002 = ((Entity)var28).getHeight();
      double var34 = 0.0;
      double var32 = var10002;
      double var30 = 0.0;
      Vec3d var29 = var6;
      Vec3d var7 = var29.add(var30, var32, var34);
      int var37 = ((426189519 + var1 >>> 5 | 426189519 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      MioType1494 var36 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
      List var38 = var36.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO(var37);
      Iterator var8 = var38.iterator();

      while (true) {
         Iterator var39 = var8;
         if (!var39.hasNext()) {
            if (var4 == null) {
               return null;
            }

            MioType0042 var134 = this.m$$ci0hnQYNzFsqKRQ3lXGXQSTlzaKqs8MVaNgYHRThehUNPJPaAxxlBOhfj93LX8RdPyq3JIZ6OXxnaZoYJcyYzDxWKs7wHRzy2;
            Float var135 = (Float)var134.getValue();
            return var2 > var135.floatValue() ? null : new HoleSnapModule.MioType1504(var5, var2);
         }

         MioType0045 var9;
         double var11;
         Vec3d var136;
         label82: {
            Iterator var40 = var8;
            var9 = (MioType0045)var40.next();
            int var42 = -1384038500 - (1892069059 | var1) ^ var1 >>> 1;
            MioType0045 var41 = var9;
            Box var43 = var41.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var42);
            var136 = var43.getCenter();
            Vec3d var45 = var136;
            Vec3d var44 = var6;
            var11 = var44.distanceTo(var45);
            MioType0042 var46 = this.m$$YEjhNm4rEu7fIUV1AwMBZA8b7h7spJVBipPWBpkZwBq4fo6nEFYZKjPJklmzEc0RdSmDM631mmTJRPYyd4TQMzSc925lQTHGZ;
            Boolean var47 = (Boolean)var46.getValue();
            if (var47) {
               MioType0042 var48 = this.m$$ddeyDAR2svuAqZrJXk4xAYRhAWQGXLDr9VyCyQpVKUbMBLsb1wXEqtQ4uQi7be7mOidgrOBM0RI2OArrcmQV15Y5ykQ0MCpVN;
               Boolean var49 = (Boolean)var48.getValue();
               if (var49) {
                  Axis var141 = Axis.Y;
                  Vec3d var68 = var6;
                  var10002 = var68.getY();
                  double var10003 = var136.y;
                  double var10004 = var136.y;
                  MioType0042 var69 = this.m$$T5S3AzaAwqaIVDhu914lEUj2zIPrSI2QRK3ww2gdLKziS6EvUGjlphWBRCCXnAQMhDzrOjyBJy7EQ0VFcA4bpkppNNrx7yRkR;
                  Float var70 = (Float)var69.getValue();
                  var10004 += var70.floatValue();
                  long var71 = 4602678819172646912L;
                  double var77 = var10004 - 0.5;
                  double var75 = var10003;
                  double var73 = var10002;
                  double var81 = MathHelper.clamp(var73, var75, var77);
                  Axis var80 = var141;
                  Vec3d var79 = var136;
                  var136 = var79.withAxis(var80, var81);
                  break label82;
               }
            }

            long var50 = 4602678819172646912L;
            double var57 = 0.0;
            double var55 = 0.5;
            double var53 = 0.0;
            Vec3d var52 = var136;
            var136 = var52.add(var53, var55, var57);
            ClientPlayerEntity var59 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var10001 = ((Entity)var59).getEntityPos();
            int var62 = ((1663566751 + var1 >>> 5 | 1663566751 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            Vec3d var61 = var10001;
            Vec3d var60 = var136;
            var11 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var60, var61, var62);
            ClientPlayerEntity var63 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var64 = ((Entity)var63).getY() - var136.y;
            double var137 = Math.abs(var64);
            MioType0042 var66 = this.m$$T5S3AzaAwqaIVDhu914lEUj2zIPrSI2QRK3ww2gdLKziS6EvUGjlphWBRCCXnAQMhDzrOjyBJy7EQ0VFcA4bpkppNNrx7yRkR;
            Float var67 = (Float)var66.getValue();
            if (var137 > var67.floatValue()) {
               continue;
            }
         }

         int var84 = ((463325232 + var1 >>> 15 | 463325232 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         MioType0045 var83 = var9;
         BlockPos var85 = var83.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var84);
         double var138 = ((Vec3i)var85).getY();
         Vec3d var86 = var6;
         if (!(var138 >= var86.getY())) {
            int var88 = (((-838291099 ^ var1 + 13) + 19 >>> 19 | (-838291099 ^ var1 + 13) + 19 << 13) ^ protectionSeed) - 13;
            MioType0045 var87 = var9;
            if (!var87.m$$PRabLOm2MAfZREQnpbM7JhBJGmJAdHEJq5R3bxaH6xDlrbP5ARPVJ1x4C5uTM37rmA2Yc7drzCdegnknl7N4dEpoMiSXsoati(var88)) {
               MioType0042 var89 = this.m$$ddeyDAR2svuAqZrJXk4xAYRhAWQGXLDr9VyCyQpVKUbMBLsb1wXEqtQ4uQi7be7mOidgrOBM0RI2OArrcmQV15Y5ykQ0MCpVN;
               Boolean var90 = (Boolean)var89.getValue();
               if (var90) {
                  int var92 = (-1778105833 ^ var1 >>> 4) - -1021658356 ^ protectionSeed & var1;
                  Vec3d var91 = var136;
                  if (!MioType0993.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var91, var92)) {
                     long var93 = 4587366580439587226L;
                     if (var11 > 0.05) {
                        continue;
                     }
                  }
               }

               MioType0042 var95 = this.m$$ci0hnQYNzFsqKRQ3lXGXQSTlzaKqs8MVaNgYHRThehUNPJPaAxxlBOhfj93LX8RdPyq3JIZ6OXxnaZoYJcyYzDxWKs7wHRzy2;
               Float var96 = (Float)var95.getValue();
               if (!(var11 > var96.floatValue())) {
                  ClientWorld var139 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  int var98 = (
                        (((1197297145 ^ protectionSeed + var1) >>> 7 | (1197297145 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                           | (((1197297145 ^ protectionSeed + var1) >>> 7 | (1197297145 ^ protectionSeed + var1) << 25) ^ var1) << 29
                     )
                     ^ protectionSeed;
                  MioType0045 var97 = var9;
                  Box var142 = var97.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var98);
                  ClientPlayerEntity var99 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var101 = ((Entity)var99).getBoundingBox().maxY;
                  Box var100 = var142;
                  Box var104 = var100.withMaxY(var101);
                  ClientWorld var103 = var139;
                  if (((CollisionView)var103).isSpaceEmpty(var104)) {
                     int var108 = ((1163568633 + (protectionSeed ^ var1) ^ 34) >>> 10 | (1163568633 + (protectionSeed ^ var1) ^ 34) << 22) - (var1 << 19)
                        ^ 73330;
                     Vec3d var107 = var136;
                     Vec3d var106 = var6;
                     HoleSnapModule var105 = this;
                     Vec3d var144 = var105.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(
                        var106, var107, var108
                     );
                     int var112 = (-71932566 ^ var1 >>> 4) - -1021658356 ^ protectionSeed & var1;
                     Vec3d var111 = var144;
                     Vec3d var110 = var6;
                     HoleSnapModule var109 = this;
                     if (!var109.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var110, var111, var112)) {
                        int var116 = ((-566317165 + var1 >>> 15 | -566317165 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
                        Vec3d var115 = var136;
                        Vec3d var114 = var7;
                        HoleSnapModule var113 = this;
                        Vec3d var145 = var113.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(
                           var114, var115, var116
                        );
                        int var120 = ((1421901932 + var1 >>> 5 | 1421901932 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
                        Vec3d var119 = var145;
                        Vec3d var118 = var7;
                        HoleSnapModule var117 = this;
                        if (!var117.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var118, var119, var120)
                           )
                         {
                           int var124 = (944699714 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
                           Vec3d var123 = var136;
                           Vec3d var122 = var7;
                           HoleSnapModule var121 = this;
                           Vec3d var146 = var121.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(
                              var122, var123, var124
                           );
                           int var128 = ((1421901932 + var1 >>> 5 | 1421901932 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
                           Vec3d var127 = var146;
                           Vec3d var126 = var136;
                           HoleSnapModule var125 = this;
                           if (!var125.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(
                              var126, var127, var128
                           )) {
                              if (var4 != null) {
                                 MioType0042 var129 = this.m$$kJQvH1imw1gTuBjh4rM5RNDZuLDSkm3MlqTG1UsVbhffWT4X5DEsUCmBz9kaXB73heFwz2AYQMxsm5e6MqtJv6Kyos1ILadnV;
                                 MioEnum1335 var130 = (MioEnum1335)var129.getValue();
                                 Comparator var140 = var130.m$$E3FJPmntuPH4HAbmtV3N98zrR7PpaE5WTaT8nNuSNUve7TccQ2ASeNfpBSy2DXakSnE441eV45VtHQxqJ4zBJE4IzxWaUcPxS();
                                 MioType0045 var133 = var4;
                                 MioType0045 var132 = var9;
                                 Comparator var131 = var140;
                                 if (var131.compare(var132, var133) >= 0) {
                                    continue;
                                 }
                              }

                              var4 = var9;
                              var2 = var11;
                              var5 = var136;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private HoleSnapModule.MioType1504 m$$q0yhVv5ALWDCFlE5Hf6EEXUO8sEA5EFH6wo2R1bgnBoWTbhBUbCKNFtRYlu7K8kJcl4QVLn6HlI4WWZXZX5Hx7SwTag9hR6rC(int var1) {
      MioType0042 var6 = this.m$$Dt9GUfj9337jE4xsC7N2CZ5PYj0frT1KWfAGYFJ7P34SHdgyh21CsvpKqfQErrkr77N2XYZq7qiaLcnnjDXrHU3f1ZcVfr7NQ;
      Boolean var7 = (Boolean)var6.getValue();
      if (var7) {
         int var9 = ((747743166 + var1 >>> 15 | 747743166 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         MioType1494 var8 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
         if (var8.m$$e5aD5lPFjoiq4WB5STjPMHgHaYPTo0uXm0vU5KrnkwtPn8ux5MG9Ia4zjM6vRJjZcg61gDVFg5kMSBzs3VPOHA6pHGBNfVKEO(var9)) {
            ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((Entity)var10).isOnGround()) {
               int var11 = ((-1639742724 + (protectionSeed - var1) >>> 6 | -1639742724 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
               int var12 = Integer.reverseBytes(var11) ^ protectionSeed;
               if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var12)) {
                  ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  float var10000 = ((Entity)var13).getPitch();
                  MioType0042 var14 = this.m$$e3hulAeWwjfNsbEqTIvxRyuHlrFFK8VMTmlZDqieLJHwOARYCQrw1I406eMVqDIeqKNY09WuOR2PGlI4Ci0CqzsihjQAM6M6b;
                  Float var15 = (Float)var14.getValue();
                  if (var10000 < var15) {
                     int var17 = (-1320659573 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
                     MioType0042 var16 = this.m$$e3hulAeWwjfNsbEqTIvxRyuHlrFFK8VMTmlZDqieLJHwOARYCQrw1I406eMVqDIeqKNY09WuOR2PGlI4Ci0CqzsihjQAM6M6b;
                     if (!var16.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var17)) {
                        return null;
                     }
                  }

                  MioType1494 var40 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
                  int var18 = (471029570 ^ var1 >>> 4) - -1021658356 ^ protectionSeed & var1;
                  BlockPos var10001 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var18);
                  int var21 = (-1547343778 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
                  BlockPos var20 = var10001;
                  MioType1494 var19 = var40;
                  MioType0045 var2 = var19.m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB(var20, var21);
                  if (var2 != null) {
                     int var23 = ((-1679753266 + (protectionSeed ^ var1) ^ 31) >>> 10 | (-1679753266 + (protectionSeed ^ var1) ^ 31) << 22) - (var1 << 15)
                        ^ 36665;
                     MioType0045 var22 = var2;
                     Box var24 = var22.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var23);
                     double var41 = var24.getAverageSideLength();
                     long var25 = 4607182418800017408L;
                     if (var41 == 1.0) {
                        MioType0042 var27 = this.m$$5rXG1lb950Y1F6YIHD8tuRVJB1JJEsdTXDQMToZWbO85Pt3zSMSjQS29BbpsdIaC59kg7lsvbiCbquwwLtokLlEjVNICWU8jz;
                        Boolean var28 = (Boolean)var27.getValue();
                        if (var28) {
                           return null;
                        }
                     }

                     int var29 = (-1829742545 ^ var1 << 3) + 9386321 ^ var1;
                     int var31 = Integer.reverse(var29) - protectionSeed;
                     MioType0045 var30 = var2;
                     Box var32 = var30.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var31);
                     Vec3d var3 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var32);
                     ClientPlayerEntity var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     Vec3d var42 = ((Entity)var33).getEntityPos();
                     Vec3d var35 = var3;
                     Vec3d var34 = var42;
                     double var4 = var34.distanceTo(var35);
                     int var36 = ((1855521963 + (protectionSeed - var1) >>> 6 | 1855521963 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
                     int var37 = Integer.reverseBytes(var36) ^ protectionSeed;
                     double var43;
                     if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var37)) {
                        long var38 = 4591870180066957722L;
                        var43 = 0.1;
                     } else {
                        var43 = 0.0;
                     }

                     if (var4 < var43) {
                        return null;
                     }

                     return new HoleSnapModule.MioType1504(var3, var4);
                  }

                  return null;
               }
            }
         }
      }

      return null;
   }

   private boolean m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var10000 = ((Entity)var2).getPitch();
      MioType0042 var3 = this.m$$4N6cX6whGygX5IoX1hNwD1XC1mV7Gl9Hy0SlkkmMSqqReg84rAsXjex4oXUt2rxZ4lsF36GT1WWOLgHpethowtmvnAsUel6FH;
      Float var4 = (Float)var3.getValue();
      if (var10000 < var4) {
         MioType0042 var5 = this.m$$4N6cX6whGygX5IoX1hNwD1XC1mV7Gl9Hy0SlkkmMSqqReg84rAsXjex4oXUt2rxZ4lsF36GT1WWOLgHpethowtmvnAsUel6FH;
         Float var6 = (Float)var5.getValue();
         if (var6 != 0.0F) {
            return true;
         }
      }

      int var8 = (-1298965651 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      MioType0431 var7 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      MioType0557 var15 = var7.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(var8);
      int var12 = ((2105403883 + (protectionSeed ^ var1) ^ 29) >>> 10 | (2105403883 + (protectionSeed ^ var1) ^ 29) << 22) - (var1 << 16) ^ 293322;
      long var10 = 250L;
      MioType0557 var9 = var15;
      if (var9.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var10, var12)) {
         ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((PlayerEntity)var13).isSpectator()) {
            ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((LivingEntity)var14).isGliding()) {
               return false;
            }
         }
      }

      return true;
   }

   protected boolean m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(Vec3d var1, Vec3d var2, int var3) {
      MioType0462 var4 = new MioType0462(
         var1,
         var2,
         ShapeType.COLLIDER,
         FluidHandling.NONE,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player,
         MioContract1705.m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ
      );
      MioType0462 var5 = var4;
      BlockHitResult var6 = MioType0744.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
      return var6.getType() != Type.MISS;
   }

   public boolean m$$ImOhXPgB2rloETeFR5Pb3Y5o7UTcJF94iNAnLWdZlIDObCHSYd6pl9OHe6DpuWTIv7k10V9ivRc6hTns4Y2sfviqCHqKI2uue(int var1) {
      int var5 = ((-1086144220 + (protectionSeed ^ var1) ^ 29) >>> 10 | (-1086144220 + (protectionSeed ^ var1) ^ 29) << 22) - (var1 << 16) ^ 293322;
      long var3 = 400L;
      MioType0557 var2 = this.m$$vzn0STmJZCe7r10Zdjk45OqudrKK04izqDu0hHj8sEbHgDHl6esRbPcRpsHRf8nO12oZiX8BeHw4h9fdugUn0j87RjtfWmLG3;
      if (!var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var5)) {
         int var7 = (int)(-126660882L ^ var1 >>> 8);
         MioType1494 var6 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
         if (var6.m$$e5aD5lPFjoiq4WB5STjPMHgHaYPTo0uXm0vU5KrnkwtPn8ux5MG9Ia4zjM6vRJjZcg61gDVFg5kMSBzs3VPOHA6pHGBNfVKEO(var7)) {
            MioType0042 var8 = this.m$$PIsRLFqXKb50OahBDhqjxgX6nuvdSLznHnwUYzeNRIRi9G2AnY6eeVG8oBVuEEUVfpO1rOJdU3yx4FbiPKUIPOyDcuWtNCyYi;
            Boolean var9 = (Boolean)var8.getValue();
            if (var9) {
               return true;
            }
         }
      }

      return false;
   }

   private Vec3d m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(Vec3d var1, Vec3d var2, int var3) {
      Axis var10001 = Axis.Y;
      Vec3d var4 = var1;
      double var7 = var4.getY();
      Axis var6 = var10001;
      Vec3d var5 = var2;
      return var5.withAxis(var6, var7);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "A\u00be\u0006\u001c\u00a0\u0094",
         "\u0083+`",
         "C_AXP\u001d\u00e3\u00c77\u00dbD\u00c9\u00c2\t\u0094\u00fbx4\u0006aR\u00c56\u00ef\u00ab\u0099>\u0010e\u00be\u00e7|\u000e\u00ca\u00cc`\u00a4\u0082\u00d8\u00cf\u0013\u001e",
         "\u00b9\u009b\u001a\u0094\u00f15fu",
         "m}\u00a4H\u0001\u00b0",
         "6?/\u0000"
      };
      e = var0;
      String[] var1 = new String[6];
      f = var1;
      long[] var2 = new long[]{
         -2009053337332783463L,
         -7358064389211989962L,
         -4535352731797936155L,
         -1881490014084404001L,
         3394112791957085611L,
         -1948031311673015813L,
         -6405448488200042852L,
         3461985827506103353L,
         -2462347926549223282L,
         7313346209687458299L,
         6813006441120718753L,
         -8464877085198309219L,
         -200619022798533192L,
         -1436266302019560019L,
         -1754409050046153561L,
         1427045682578701556L,
         9133289275070513158L,
         -7087471622493008420L,
         -6176850724337170702L,
         -2263908650768902692L,
         4953650127745004968L,
         8942652695792490718L,
         -4304414557275348144L,
         2177425138097202619L,
         2576358499033673577L,
         7829776148695695498L,
         -4338389107764785102L,
         5034077758888619963L,
         7759843460730033593L,
         -3851600560640800767L,
         4393019017810752440L,
         2087571117021257727L,
         -8745147367609229705L,
         1010402144032432710L,
         -8109426802698941211L,
         7444477803885624266L,
         -1528633860612526540L,
         -7961053451784388764L,
         -4236981523591851863L,
         -596553591341997339L,
         7234939333932978230L,
         1374289842732606470L,
         1928282274616101854L,
         6403173843745246600L,
         -8209135184759273560L,
         -7116645801865291293L,
         -5732121828306148910L,
         8248915898010281606L,
         2297806817548022821L,
         -4152091474386786409L,
         800522543729378776L,
         -8830556410177136613L,
         1589287339695880320L,
         -7093902577420500826L,
         4108623011811888016L,
         7557887838754204607L,
         8647709401612901451L,
         -5864572933135133393L,
         -8187841787993734156L,
         -1135697915710352707L,
         5177513459399055902L,
         -1391793092857058972L,
         3139527156072532437L,
         4655973005137225177L,
         -6092000021002748512L,
         4237817282147577436L,
         -7257423739199826650L,
         7558014722465559809L,
         8648039098303973019L,
         7898760161767392343L,
         7431321926696792859L,
         -1079167852812320965L,
         6866614300573927822L,
         -7431102949179903222L,
         -74904415719133466L,
         -271296773019022765L,
         -7062296866663769727L,
         107361439772947649L,
         -8838599579995682599L,
         -8365667242315879951L,
         445873930004324545L,
         -4195544612679386818L,
         -6689197259428390098L,
         5306262654656167188L,
         6580751472795242801L,
         -3737722861537066669L,
         4772212953596060637L,
         -4208072891965502435L,
         1730056744008426875L,
         6560213302701317435L,
         411494979051516340L,
         1144583195561584573L,
         1457823165793829207L,
         719749907771331710L,
         -1196947262820739440L,
         -9124109670069685501L,
         -7115761606460066798L,
         -6518471381674322524L,
         2872031211954615416L,
         -5595409275860528157L,
         3433030121800378012L,
         -4062894825414826668L,
         2172133005651011489L,
         -4176024915340612462L,
         6090825395136672475L,
         7533580177050741005L,
         9123102013036838350L,
         -3574928100889627964L,
         -3193217832235345160L,
         5180406541595381054L,
         -8267012473518604377L,
         4932960946337424267L,
         -1057547848220233588L,
         -2446634912238693260L,
         8331999117569007998L,
         8651109885466910034L,
         -912371121617519809L,
         3734463154085290061L,
         3753228920103962047L,
         1157248182156698361L,
         -3310880969741607930L,
         661674025381159802L,
         8774699713736759436L
      };
      g = var2;
      Integer[] var3 = new Integer[123];
      h = var3;
      long[] var4 = new long[]{
         2574854264775810314L,
         8131352887412117703L,
         8467124126017724060L,
         359214860534857071L,
         5146384852622687723L,
         3990737402810971351L,
         7350784477137903606L,
         8764351999584141824L,
         4780429401172488966L,
         8435135848276003215L,
         2752107843559706679L,
         8402898688526842870L,
         3909480208678414742L,
         -4357557454229397250L,
         6413068432119253996L,
         863893514590297786L,
         6678618727229464038L
      };
      i = var4;
      Long[] var5 = new Long[17];
      j = var5;
      Object[] var6 = new Object[]{
         "J6P\u0019VUD?\u0017\u0011QN\t>ZPMYh'\b8^Kk\u001aK#fT\u001e`0>J\n\u007f\u00024,|WO\u0011O\u001cfut\u0010)6zk`c1\u000e^Ntg\u0010\rOvN\u0006;1\u000f\u000fO\u0014\u000b5|nJ\u001fH\u0017X\u000fu0I$fMUj\u0019$\u000eV\u0014!J\rguRf\nA~~o5\u0016\u0011m",
         int.class,
         boolean.class,
         "N8d\u000e\u0017\"N8sR\u001b-TssL\u001b8S\u0002\"\u0013Is",
         "\t!T*_%\t!CvS*\u0013jChS?\u0014\u001b\u00127\n",
         "\u0000}r+ZE\u001euhd\u0007D\u0018ye'Zc\u001ena+\u0019",
         "m\u001c]O!\u000fm\u001cJ\u0013-\u0000wWJ\r-\u0015p&\u001eUz",
         "\u001cw\fp\u001a\u007f\u0017x\u001d?r\u007f\u0019w\u000e",
         float.class,
         "\u001c}`2'J\u0012t': Q_uj{7a\u0015  9(\u0012).{\b m5S\u0003\u0019 l\tn\u001ao{pIN-n'I$Y~=\bF\u0001y\u0004\u001b*\\0T\u0007\u001e\rQER;8<G\u0013-=\u0013\u000f\u007fCb/7\u0001M%n\t\r\u001f]\u0010p\u001c7xM\u001b{w\u001d\u0018\u0010\u0013T\u001d\u0014>K\u0010 \u00181\n",
         void.class,
         ")\u0011\u0001!-I'\u0018F)*Rj\u0019\u000bh6\u0012t\u0001\u0017\u0019\u0003e\u0006@X<%i>DF\b0\u0010&\u0007\u001a=\u0000S&@au\u001dK&1Dt0K='\u0018-\u0003h)\fCzw^\t2F&\u0012v\u0002$B\u001e\u000eT>G\u00169*P\"\u0012n45L-\u0010\u001f/\u000e_21}\u001c\"W\u00146\u007f\b\u000fu0A]z2",
         long.class,
         double.class,
         "\"L#k\u000eB,Edc\tYaD)\"*\u00185oEQW\u007f\u0018fz`#a!\u001c4o(j\u0000\u001dO_\u001fx\f\u001ecb(\u001e7\u001c}a\u0003JvDIN*i'JOw7\u001f\u0007G~w\u001dK*|9nPg\r^Z`\u000fw|HB43nzJlE\"@\u0002\\IE)\u0014%GEj\u0011d\u001ea[m\"",
         "K\";1\u0004:@-*~n9T!!5",
         "D\u0015Pc\u001cWJ\u001c\u0017k\u001bL\u0007\u001dZ*Eog*\nTFYl\u001aGyF\u0001\u001bB\u0016e9BC\u0000*@#W\u001a56I=H[\u0017\r@\u0006QP=2m\u001cus\u0000\u0015{/V\u0011\u0018N}APm\u001cL_\u0014m]$8:4Sf\u0013\u001a~3\ns#&K-h`(GH<sfHHi\u0004@D\u001f\u0019G\u0011",
         "\u000bxcYz\u0015\u0000wr\u0016\u0007\r\u0013p{_",
         "kAe5\u0005@eH\"=\u0002[(Io|<{L\u0015%;[ULK9:^bs^8!\u001d^dHynUbAq\u000f\u00119~Tc\u000f\u0011$m4\u0016z\u00125~5Gs`:LrE\u00125\u001akoq|\u001c]\u001cCB=l%\u001b?J)a\u001a\u0016E\u0011\u000e((u2\u0010\u000e\u00019z\u007fn\u0018j%{0r3/>",
         "iM\u0003huRgDD`rI*E\t!Y~smHiW\u000bKEh6pzkL|cR\u00052oInelv\u001fZq)Sf[ESUxJNKB^rF\u001fXo^r\\lJo}nwIyB]jA_D=QtUJFDV\n6OES*dpxgi{[0}\u001aHPXP\u0011hH]",
         "7C\u0011+M5<L\u0000d,;7G\u0004>",
         "f\u0006[4Hwf\u0006LhDx|MLvDm{<\u001d.\u0016",
         "\u0004p\b^\u0005!\u0004p\u001f\u0002\t.\u001e;\u001f\u001c\t;\u0019JNC]xNv\u0010\u0011\u001b;5'OEY",
         "Q\u0010~Q =Z\u001fo\u001eL>T\u001dmQ`",
         "5d0\u0013d};mw\u001bcfvl:ZGJ\u0015FL:Y_9Hz)9e.Uk$WalP{)5C\ffT\tFg:qiOUd;ri'?Q03X8{S>yY?~t\u0019v(HOP\u0001Hj\f>*,KG\u0017l[\u0013TK:O]\u001cX_\u0010Xx\u0012ei+;Q\u001c3,\u000eC",
         "\u0017-U`'0\u0019$\u0012h +T%_)\b7??7k\u0007\u0012\u0017+\u001e?#j\u0012~)}\u0018\u0010\fpJD/\u0013\u0012\u0003\u0019g\n\u0010\u001b1I=w\u001d\u001f\u007f*O\u0019\u001c\u0015z\u000f5\u0018+\u0014\u001b\u0018[\u00034\u000f\u001b1@=\u0007\u0014\u001e\u0010y>\u0011+&#@6'J\r)|}\u001dB2\u0010K\u001bn?\u001fOu\u0004oI1\fz9",
         "J\u0003|%)\tD\n;-.\u0012\t\u000bvl2\u0005h\u0012$\u0004!\u0017k/g\u001f\u0019\b\u001eU\u001c\u00025V\u007f7\u0018\u0010\u0003\u000bO$c \u0019)t%\u0005\n\u00057`V\u001d2!\u0012tR<10*N3\u0017\rpSO!'\t\u00032J*d+'Su\u0005e\u0018\u0019\u0011U_5\u0018q\n\u0014\u0014f1\u0018)RS&}\u0001\"o\u0000:-\u0012BJBv\u001c\b?D<g&\u0014\bN\u000e9)(\u000fR \u000b\u0019-\"U24|%\u0013\u0015\"\u0011\u00194\"I\u0016387'd\u0001\u001f9s\u000fS\u0013\bx5WP\u0005\bq\u0017\u000bj%\u000b\u0002p5SQ'!\u0017\u0004B)\u00011\u0011>v4?\u0006#\r}\u0015\u001f'\u0011\u0012t\u0000$;wQi$;\u0005",
         "hd;Y\u0016Bfm|Q\u0011Y+l1\u0010\fc\u007fplb9JWgg[(`0Nw\u00041\u007f\\Eym={hSyq,ZQ{LB6kftdq\u001c\u0018g9O~>GbD`n&tGH_RGEOrpU-WWkLQ7ydIcE\u001aK6oa@2BT8-`\u0013\u001au@m\fJ",
         "g\tzOY\u0016i\u0000=G^\r$\u0001p\u0006q)9]\u0016dX\u001bXT\u001ag\u0000\u001ad;-J^J\u007fU ng\u001aF\u00006pT\u0015?\u0004\u001f\u0014J7d\u00000Z\u0004-I\u00036P\u0005OA\u0003,F^\u0012B!\u001ap^\f2Y%EzLi'cr\u0005I{?chs\t2-;cb\nR\u00189aUM=\u0000lth",
         "2\u0005dRKh<\f#ZLsq\rn\u001bJV\n\u0002\u0013KP^/\u0012\u0004NeK13\u0019Mpv\u000f4\u000bZQI-&#\n\u0016}9U({\u0015I2\u001a\tzCa0\f;iH7=$\u0001i\u0017bl:\u0010~rJ\u0006\u0012#\nnU-5\u000bKHq\u00199\u0005rN2\u00058{UG0\u0017\u0006{mt7\u000f(\u0005ih",
         "^\"",
         "7\n",
         "W0,\u001fx\u0017\\?=P\u001b\u001aI9",
         "}AH})2sH\u000fu.)>IB4\u001a\u0015\"\u0014\u0001G*9hQ\u0004S\u000f+$mW$\u0011\u0016I\u00165e'\u0018|\u0010\u0004}pn`h^@\"0zj0z\u0001%~E7[\u0004'&C\rq\u0011\u0016Bb3(+)^n'#\f/~`\tw\n\u001aHb\u001f[(\u0019cN(a8\u001fek\t{\b\u001etm_%\u0013",
         "&mmJo\u001a(d*Bh\u0001eeg\u0003k2\u0005M!q\\1yM*\u0012@4/@\u001b\u0010D\u0001\u0007i\u0014a0\u0006\u0003r\u0016WgGzpuesA\u0007q)d>9\fBvtLM\tk\u000fE@\r*8t\u0017g$8N\u000eJ`:3=rAiA\u000f:0Qm\u0011&9\u0006]@\u0005{90aH\u0002$O\b\u0013A",
         "\rczny\u0013\u0003j=f~\bNkp'S04@%7(+\u0002L<v#\u001f(V\u0016SH:\u0011@-1b*Wv3HZM\u0006S,T^\u0010\u001979oD)1E\u0013O|%:~``cL\u0006\u007f-Ut76P p#;\u0019s\u0012IY\u000b\u0016b?SG\u000f.L0gc5,g 0H\u0010\u0005S,3!",
         "]w![vlS~fSqw\u001e\u007f+\u0012/g[QjSVO\u0002febUWr|^D,EwvVZ*gcSu\u0002X6rT:\u0007-R[hh\u0006~LjTdNT4UtLQzUQ}M{\\z\\txxKW\u0006KZ\u0002)FA^UG+exHeuqi\u0007eAQSI_Fc\u0003y",
         "x;'F=Hs46\tZJf?6Ba",
         ";:GMU253\u0000ER)x2M\u0004l\u0019a\u001d8vs/\u00197XMI4\u0010'\u0003\u0011Z\f>\u0012XTI$>o\u000bno%\u0007h\u0010SD\t/\u0013:Lpo\f7Zqp.\"\u0016\"jQ$\u0010>,nd/&&Zx]\u0019\u0011<9fv\u001b.=\\xV\n\u000fn<AW95\b;s~\u0013%h\u000fmR",
         "\u0019\u001erL\t*\u0007\u0016h\u0003D0\u001d\u001cq_U:\u001d\u000b*yN2\u0016*jDS",
         "/y\u0000\u0016F?!pG\u001eA$lq\n_~`\u0018p@.\u0016\u0015\u0016(l\"w'\u0001i~\"e\u0003'O^\u0013~i(~v\u0012\\%.{|\u0018l7rwX\u0002\u0018\u0007\u0003\u007f@Jif Zf=C5\u000fRW<H(\u0017\u007fD:\\\u0002\bjt:L8!LD)G=#eF\nf\u0007\u0013KT\ra#{Uv(`",
         "h,W(\u0019Kf%\u0010 \u001eP+$]a7fpy\r\u0007\u0014uj\n8-\u0016IL\u000e\u000f\u000e\u001aI];H3\u0002T0z\u0001\u0001\u0005o2\u000f=)\"|b>\u0015\u0012\bEK3(\f\u0007Ij:='\u0006N@\b54*IK\u001d\b\u0002\u0000Owx\u000e\u0006\u0004\u0011m8\u0011\u0003HCM\u000f,\u0003\u0012IH\r?<;@j\u00056\u0016\u001f",
         "Ny/Q9\u000eNy8\r5\u0001T28\u00135\u0014SChFbR",
         "A7\u0013/}*A7\u0004sq%[|\u0004mq0\\\rU2)gL>\u0006rc\u001c\u001dfW",
         "\u000emGDfg\u0010e]\u000b\u0001f\u0001~PQ'`",
         "I(<*8=I(+v42Sc+h4'T\u0012{1ff",
         "S$Ge^8M,]*3\"T5Pv\u00119V7",
         "C)r;\u001e~M 53\u0019e\u0000!xr4TD!-a=Rk'8\u0000\u0018dj)\u000f%ECx{:a\u0015Sj\b2\u00110rK6\u0004c.hZx:\u0017\u000fiM:*\u0014.gf\u0019\u0011\f\u0010{Y?\u0019\u001b\u0010@\u0016\u0003n\u0013\u0005$].\u0005\u0017<KI.1,.v^\u007f\u0011n F[y3\u0005>CX$$2\u0001",
         "KJ\u0002]\u0014cUB\u0018\u0012v\u007fR_",
         "\u0016\u0002B 8]\u0018\u000b\u0005(?FU\nHi=C66\u0007=\u001ex\u001e7\u0000+aX16\t\u0003 a\b\u0006Y\u0002;bO%#9\u0016\u0000\u0010\u001fX,9\u0007\t_#\u0015\u0001F!\u0010&\f\u0012V\u001c#\u0014\u001a \u0001\u001a\n\r*;h\u0013\b\u000157`61]x:w9?:,+K8 /\u0003\u0000D\u0001\u000e9\u000eaB?&(\u00158",
         "=A$\u0018\u0016d3Hc\u0010\u0011\u007f~I.Q6RinA\u0007\u001e=\"c9\u0001,j\u0003\u001dh-\u0012X3fl/\u0018^hu\\\u00023C\u0013\u0012~>-H'sF\u0005\u0019:\u0001uE@1F\u0004\u0012E?+s5tsL9E%\u0016[\u0019I^ef9?\u000eJ(WI3\u0015m\u0006Bx<\u0011j\u0014ng-JG\u0000w~8\u0007",
         "\u0011\u0004R\u0006/\u001c\u0011\u0004EZ#\u0013\u000bOED#\u0006\f>\u0010\u001bz",
         "\u0000}W#e\u0012B:@3XLQ>N$4~\u0003y\u0017si)R~S;6UP.A~X",
         "\u0001DKpkXAHK}\u0006O\u0011Q\u000e\u0000k@\u0005\u001fKz:@\u001fQr",
         "\u001eaG0chZ|F)\u0006lDc51zv~x14ad^\u001fF;dhLv\u0016+`d\"\"\u0007*wtMb\u0007?a\r",
         "\\}'\\^L\u0004|2^;\u0013N=\u0015ryO\u0004zr\\y\u0011\u0018{wkF\u0004\u0019`4WQ\u0012X/|kt+.P\u0010wa9.P\rd\u0001L[S\u001cw\u0000\u001dR!\u0013EG\u001f3t3bZ+]]t\u0015v\u0018\u001c-\f\u0012\n\u0010\b 3\u001fpK/i\u0001|\u0007J/@\u0010sJ49+\fr\u0005(\u0012n\u0017.\u0006\u000e\u0018`4AF\u000e\rvM\u0017P\u0014\u0007\u007f$G@\u0010\u000b\u0011r\u0012]\b\u0000c<\u0011\u0006\u0018b",
         "xHC\u0004AW\"D\u000e=U\u00010c{gRCdDm\\\\SXRox\u007fJYT[S]\u0013sb\r\fSAqZmVI\u0014l\u0016BWYV'EBbRnNElLt\u0016G\u0012JqrCrP\rmrk$hyl\ti[Go|w\u0017PQ`AP\u0014zLP`wJw\u0014tt\\K\u007f\u00152S\fPdFNQ\\B!(\\\u0001MUrT^Q_\u0010\u001c\u0011Y_UCuAI[Y-%MB\u0006^LyFQG0",
         "\u00046\u0006-:x\u0019j\u0003nTM,-;\u00045t\u00076W\u000fi&\u0016\u00155\u0011kF12\u000e.1'U\u0015\r'%'1\u0015P5\u001dD\u0019\u000b:h+F!\u0018\u0003>){*k\u0000i\u001ar&2%/\u0018e1:7\t\fd7\u0005[\u001f\u0010z(j\b/&qT\u0016\r\b\u0004Y\u0006l;\u000e\u0014t\"\u0012\u001al\u0014o\b\u0019*Udb\u0017;\u0014>j.\u0013:jl?}\r;\u0003</y\u0001U",
         "\u000fz\u007fX\u0019r\r*m\u001dwk\f:bG\u001bYX~9\u0019w?\\\">Q\u001dg\f7: F3\u0005zsJ\u001ec\u0010~\u0002\u0011Jj]7hI\u001a\u007fYFl\u001c\nv\u000f:nL\u00183a",
         "bgaGt, 5kT\u001b\"4'o\\w\u0010`c7\u0006\u001b)e&wUg+542;",
         "x\n'~\u0000\u0011cT>ig\u0004`P:j\u001d\u0002\u0007X+zYV}\t+`\u0017oj\\;=^\u0015;\\!sgVlW'm\u000e\u0006|S+\u0003",
         "\u0018j=\u000bQ?B|d\u0013!a\u0005;_*\u001cVysu7\u001dZOGf>\u0011~\u0018rU\u0006\u001dY@Eh\nm^sgh\u0016mbkM@\u0013O\u007f\u0016zh*XjMF:\u0014G_\u0017Gd2{~F+Z\u0013sJGwIQy9E)N\u000e\u001cZy]}\u0003AOoz}#[@rpG\"H4CGel\u0018oKrk\u0005H\u007fO~\u0005UDt\u0012yd\tOgS\u0017",
         "NJ|V<cOTd\t\u0000;\u0019X`\u0001l\tM\u001c8Y<^NJ|V<cOTd\t\u0000",
         "<S\\Tst2\rCSOlo\u001a\u001d\u000e\u000e[\u001eFM_\u0012f;Leq\u001eH\u0004\\\u001b^\fY\u001ePx\\5g)gGm/5x\\DutG\fk_\u007f=e)oKl7I'\u000fXv+1$nDm\u0015B|giK3d\u0001Ual>I'\\dP6s\u0001K}J>E\t[\u001cw P{P\u001d0vb!SJY&r%_$\t*yxXEU!j96",
         "K/(0\f%\rp/32:\u001f>N!]4_\"L\u0018q\u0007Nn/0u\u0014\nV!\r\n1\t*k\u0002^\u000eYL(=ToROMci \\us\u0007u4zlj8}\u0005W+^:H\u001b\fPp>Sn\u000fY)$\\`Mqilv\u0011JC.\u0001``\u000f[U\fQ3~B*0ufoVV]\u000b4Qw\u007f4[$U{\u0011g\\#\u0003.,fB;\\\u0012",
         "n?EaK\u0004c:\u0018a6\u000fc|Oo6LeeG}_\u001cuaK\u0013\tIhy@aGJ3i\"",
         "\u001d\rX\u0011p\u0019\u0017\f\u001f[\u001f@V_\fyQY\"H\\BrY(5\u000fEGZ\u0007>(bTC>C[J]H7+>QOL\u0000\u0010\u0002p.H@\u001d\u001fEd\u001f'3;|mdE\u001f'A h=CRnzt%\f\u001fc_h\u0005\u0014[]NND0\u0005zMk\u0013>&COc\u0011-[SEJ@)$!&N\u0018\u0016\rHv^\u001c\u001ac\u001bqYJO^\u001aoA\u0015s",
         "\u001c\u001c\u0007O\u0015 ZC\u0000L+?H\rQ\u001e\u001b\u0011\bC|zTj\u001d@\u0007XO+\u000e`_CA:<Sx\u001e\u0017\u0004-{\u000f]e>4B\u0007kL\u0001\\Q\u000fE\u00176=j\u0003\u001el$\u0016QW\u0019s\nTgNM\u001bg\u001eB`\u001b\u0017\u0015\tkEoDe\u001b\u001e@KH\u0016\u001bFAXw<\u001cNogZ:\u001bau\"\u00121\u0006DPKB!\u0002H>\u0019\u00174\u0018NU[E>\u000b!",
         "\u0004PgX\u0018?\u0005N\u007f\u0007$gSB{\u000fHU\u0007\u0006!V\u0018\u0002\u0007Uy\rJkWE}\u0001$",
         "9KpT^\u001bcG=mJMqG}1FZ>nM&q9#ej+D\u0019\u0006sG-R\n/v:4O\u00049QG*L1-FO1f\u0006\"\u0014q*F\u000e,Iy\u0001M&$QK\u000fM? eh\u0003\u0012Y/F[Ti?%l^5v.\u0007h=#n1\u001fD~\tH\u0002\u0004hz\u001f`(3M\u0001TD\u00038Eh\u0004T\u00074+8\b_Z3Jd\u0003L\u001b]",
         "|w\n|6!t#_<V+ppAn*-v\u001dFbo:al\u0006no7\f",
         "y\u0007\u0005\u000f|6t\u0002X\u000f\u0001\"5\u0013\u000b=z|Db\u00033H5R@\u001f\u001f1\u0002x@>-{\ffa\u001e\u0019e (r ${\u0002~\u0001SB@\"DX\u0000::\u001cAb\u001f\u0019>\u0016}B\u0002\u000fN?$\u000f&G~\u000eeD\u0018=J\b%d\u001a\u0002O?wU\u0007\u001fO\u0005]|.!c\t(C:Mb5HeR}1:fQ\u001c\u0016?vbPbDj%|Q\u000b\u0014z!p?[\u0018q|w^\u0007\u0013b=\u0019",
         "<EipA\u000ekI=:\u007f\u0011;\u0005\t)\u001b\u0003;y:)\u0006@o\u0003k)\u001c\u000eV",
         "\u0000t\u0006:j~\u0002$\u0014\u007f\u0004g\u00034\u001b%hUWpA{8\u0002_u\u001f~uh\u0007%\nz\u0004",
         "v4}0\t!,\"$(y\u007fke%3>k!%)\u0007+Yz\u0014\u00170B'\u0005p4,\u001ce~3u''Uw,(\tD_9s\u001b\r;P\u0015\u0005\u0005\u0010A^\u0016\u0017\u000ek\u0017 9pu> t*v~=+|.q\bl6] 1:\u001b@H\u001e1\u0018.\u0012W\nt\u000b:\bx'-9&9a\u0002\u000e{W\u0017&:1++\u0015v(tEn\u0012x\"',>\u0002|.I!/\u0013`?\"yl\u000b+G",
         "w4{\u001fts-86&`%?-;\u001dJ3U9kX_O)(zAWY]=Ao[rX\u000eGg\u007f0\u007f?DyGFy,T\u007faEy4S{{Mb\u0019CYA7s\re|KI]\u0005;\u00168Ej\u0013L\u0016os+5Tf[w]\bA{zp.nS@ls*,aM`I+&\n\u001fnkv:cO~ozTkH;oa/e\\5y\u0013",
         "\nU\b\u0007R4\b\u0005\u001aB<-\t\u0015\u0015\u0018P\u001f]QOE<&X\u0014\r\u0011@$\b\u0006H\u007f\ru\u0000U\u0004\u0015U%\u0015Qu",
         "\u0018\u0019d\u001b|P\fC/[\u0013ZEQY]]}1\u0018r\u001ang)AT/yZ\u0015#/ \"\u000f\u001b\u0007NYKG\u00000)9OV5Mr nd/ j\u000b,c\u0002\u0016M\\Zd\u0004;z\u001eYd\u0018GX6z\\2\u001bYZ/\u0006\u0004#([MC)$d\u001fQ\u0003\u001b7V+/~\u001b\rK\u000fNT1\rOfl\u0000\f\u0000s\u0018w^\u0015\u0017\u0014",
         "\f\tg~6#\u0001\f:~K7@\u001df3&\u00105C\\=\u00170\rO13\u0004b,|ytt\u0002\u0007{Nc\u00149,u`o\u0015\b\u0007I=@50VuPk-hPZLr\u0016\u0015UHPmz#\n_jb\u0016\u0002\u0006\u000bZA1h2~a7qk4Qo<{\t=A1B$\u0017/\u000byVv\u001e0]A\ftn\nOb~:mQ_\u0000",
         "8\u0018n\u001e_1b\u000e7\u0006/o%Io@TD0>6\bS23U?EFPs\u000b&!DtB \u0015\u0003L3i>3\"IgU\u00015\u0015q[S\u001f1\u0001]qu\u0018\u0014Efj9\u0004==]I04\f _Dl\u0007\r?v4p!=\u0014\u007faB\\n\u001cPoEZ\fIpW@(o\t\u0013Ne\u000bmy\u0016ak\u00008\u0010Fqo\fVF\u0013lw\u0007$\b\u00107ge",
         "jVn\u0014_\u0010.Ko\r:\u001b2O?\bd\u001c2U;t\u0007\r,Y/\u001bG\r9OV",
         "v`\u0011\nk*}`W\u0007\u0006p(p@{}.Y\u0001HuOgO#TY6Pe#uk|^{\u0002U_br5\u0011kb|Pcb\u0018\u0004GpY;K|=N\\\u0001T_9D`!IIIm9lm\u0001y\\x'S{MZ8\u0007QDHmj6LYHW@\u001fegd[5 q\u000begU\u0006\u0019;h)y$GGjyka)U:h|2UWjz9\\\u0010Pdpj5@@`|\u0004aQAwlk!QTa\u0015",
         "5Yh\u007f^\b7\u001fp\u007f=W$\\azQep\u001f>-\u000624\u001dxyFB-\u001c|~=",
         ")c\u0001=\u001c7~oUw\"\"oscMs,\u0011bYQD&#<VmC:\r\u000efhn=\u001f1\u0003`_}\u000f\u0014fqn!;6Grk\f,\u001aF6C;>\r\u0007p\u001b8(\r\u000eRG\u0002\b\u000e}5y;|\"^RH*\u0004\u0004NTr\u001e\u0019:yfA\u00158\u001aXT^\u001c-!D2\u001d\u0001\t>z\rI{-bR3G <0?f]8:\"\u000ep@;{_U1\u001cw}/\u0002=H=C",
         "\u0000q+\u000160B6<\u0011\u000bnQ22\u0006g\\\u0007pn\\6\u000b\u00016(\u0010rdA6=\u0006\u000b",
         "du\u0012nFZ=tQf~Rw#b]E\u000e\u0011AKo$\u0007\u001dB\u0013n\u0018h*oM>\u0003\u0006'Ktn:S1UGaCW\u00181YC\u0018S7\u007f\u0017Y5P1u\u0016;=P+cMf>r\u001dUMxN\n\"`i8\u0015tdW\u0016=\u0007ldM`}N~<Fq~.K>DF9ASkQ{\u0005DY'?\u00178EG?`+<\u0015U>aBl\u0005Q2\u000f\u0012`\u000e\f5nNk\u001dM[",
         "0Lb\u0002([h\u0017uTVYlVmNV\u0002vTeL=\f:Pd2",
         "\r#jYe6U\"\u007f[\u0000i\u001fc}gG^w\u0010PT{C\rp:Hj3H\u0012AH<USuyY@EjqjKJoL.zvAe]\u0016_q[SKtGocEj+A\u001aB]~$GDCSk/OlD|\f/^@\\EO#N\u001aP6a\u0016yUCGY$N\u001a}1a\u001e^+9iCtnJebP5\u0000\u0012knV!iB{jZO?\u0017frQ=q\u0014=b3",
         "\u000e*u\u0004h\u007fT&8=|)F3<Ly[\u0014wMyFI!\u0004`p$E\u0004tIpIX-z\u007fpP8'\u0004D\u0003fbP\u0010=Wvc -[ase \u0017nvZC$6^l}xU\t4^[n\u000ev]c]cT\n`|%Z5\u0018ToI8*:;ffY\u0003%5]C;\u0010\u0001\u0004\u0004rg\u000f$mTbc\u0003JeS'c\u00181kG)uj",
         "9s?a\u001f\u0014;#-$q\r:3\"~\u001d?nwx qYj+~h\u001b\u0001:>z\u0019\u001fT*7,e\u001d\u00048rB",
         "J\u007f\u0007J0r\ns\u0007G]c^axW-\u007f7#[JfmV\u007fPY'\u0003",
         "n,\u001f;hPsp\u001ax\u0006Qy*.>Yq\u007fs+\tZnA&\u0014\u000ehkS2\u001d:Z{^\u0013\u0012\u001ftnk\b)\u001bEo;\u0000\u0016rjTO%\n\u001ddW=(H\u0002Yh:\bL\t[Tfw\u0018\u0005hgY#O\u001b;LH1\r1?\u000bL$7\u000ebxx2,1j]C\u0014=\u000e|My+\u0001Ck^{qJ9:^a?s|:Q|-\u000129\nlO",
         "V\u001d0\u001eRB[\u0018m\u001e/V\u001a\t\u000b,~Xd\u001810IRVF>\fNNxt\u000e\tcIjKk\u0001R\tzn\u000e\u0010cUNL/\u0013fxY`.WNOKwo\u0011\u0016L]wf3Jv}t\u0015TtO\tX63E^q~&5\u007fjl@\u0011\u0007LaM`05ShX[,S\u0010u|D\u0012l\u001e\u000eR\u0019&\u0006F^G\u001dW\u0016\u0013S\u000fDi\bNN\u000f%n\t_\bXD2\u0002LI6",
         "T]Lm\t\u0014\u000fP\u0013\u007ff\u0018\u001e\u001c\u0007>?=\u000etLc\u0000\u0010C\u0001\u000en?\u0012nJ\u0015\\!\f^r1@\u0019>yh5B\t C\u0000/B =~H\u0015:79\njHZ\u0017'SL:Q\u000fGcI2XW?n\u000bGg^\u001cWLK}\u001c\u0018\b\n;g!\u0017nAFe/!o\t\u0015x\u000bA~\u007f\f\u0003\bAOH\u0019\u007f\n\u0011]\rw:\r\u001fW^\u001ej\u001d\u001b[0Nf\u0016F\\Q\u0012m\u0005\u00072",
         "%>SBX\\|.\u001f\u001f!T+#Mm@L7\u0019EkFM&!O'\u0011M3+\\L\u001f\u00017*\"\u0016\u001cTp4HNLAtE",
         "w\u000bg>;85Lp.\u0006f&H~9jTu\r$n\u0006:.D%0gf%Wd^",
         "\t\u0015vQL\f\u0005Gp\u001bs\t\u0016\u0002sD\u001f;BN+\u0019Ml@B}_\u001c\u0007\u0002\u0010wLsU\u001e\u000e(M\u0012\t\u0015\u001di#",
         "QpV\u0010\u0019\u007fVoG\u001cvvR{@\u0017\u0012w3?\u0015\u001b\bxAq\u0016@\u0018\u001a",
         "z\u001d\u001f\u000e_]\"\u001c\n\f:\u0002h]\u0015\u0018}\u0016\"\u001d\u0019,h$y,'\u001b\u0001Z\u0006H\u0004\u0007_\u0018}\u000bE\fd(t\u0014\u0018\"\u0007\":K+&x-\u0016=5;\u0002#\u0015/>@T]:HE\u0015c\t)NN\u0016h\u0001-I8Gu #\t\n0\u00035\u001d\t(\u0005Q*\tL;\u0011K\u0005$\u0015\t\rz\u001c\u00016K|\u0003\u00024J\u001b\u001d_\t'\u000buEQ\u0005!\u001f\u001c\u0015A\u0001-qJ@\\\u0019&\u0003\u0004C\u0007\tD",
         "\u000ea\u001fHL_\rp\u0002\u0019p]C3\f1<@Q!\u0006\u0004\u0001a3s%*\u0016H!O\u0018\u0017\t|Tn2\u00161a6v!\u0013\u0014\u0007*|.\u001dLuPC_M\u001fd7BX?,q)z/\r\u0011\u0005\fCY:;IQ[-\u00191~\ro]L\u0012u*d\u0018\u001f.d&Q^M7JW'\u001fK9~#x>t\u0012H\u0010r\r\u0011\u0015W\u0001~bKL^\u0011}\u0010\u0005O\u0005\u0001\u001f",
         ")\u0007\u0000]O*(\u0019\u0018\u0002sr~\u0015\u001c\n\u001f@)XCTN\u0017(U\u0012\u0011\u001c|j\u0007\u0018\u0002s,t\u0000L\u0013\u001at/\u0017\u001am",
         "pUG\u0019~*q@D@\f\"cQ_\u0017`\u00107\u0010\u0004M4G?\u0010[L}-g@NH\fv3I\u0003\u0001f.c\\\u0007p=zj\u0011N\u001ae*\u007f\u0015?A1#2\\U\u0019a66-",
         "EeY\u0017ev\u0007\"N\u0007X(\u0014&@\u00104\u001aDj\u001aFXvE4\\\u001834\u0017>Ow",
         "\u001a?|`S \u00149}{k)\u00159\u0016 V$C3|x\u00061GB',\u000f|\u000e(\u007f|\u001ax\u007f",
         "\u000fMf?#LM\nq/\u001e\u0012^\u000e\u007f8r \u000eM.n\u001eNV\u0002$1\u007f\u0012]\u0011e_",
         ")a\u001f\u0010AKul\u001dD'\u0011f-\u001ccY0\u000b`.\u0010\u00162\u0000EBz@M\u0013oFU\u0018\u0019)}\u0019\u0013]2\u0005_ q\u0019\t2S@Um%%12JN=\f~0Pd\u0012\u001b\u007f=h\u001a\u0014s_F\u0018V\t\b]\u0003C\u00184\fSL\u0016E2\u001aH:bU8\u000e]\rNv\u0011\u0015hCmD:;d\u0016(\u001e\u001f(d\u0012AN\u000f,h|\u0017\u001b\u00124c\u000eY\u0018I$\u0001",
         "mu%mY\u001e7yhTMH%{i\u0014V\u0015U(+\u0016F\u00040d5\ba\u001d`l\u0012dU!E~,\rk*eYi\u000b\u0016&t~)od46+-js\u001fTw\u0012\u0012J8J_5\u0015p_ip\u001ani>Rlhlc\\IN;\u000bI(Uq*\u0019\u0016$cJ/6K\u001cww\u0016\nCUktT:\u0014\u0019q{(8D\u000b4\u0015:hU\u001cgi88GY\t,?6M\n`|/2Adg)),F\u0018ey;i(",
         "`X\u0002bR:\"\n\bq=46\u0018\fyQ\u0006b\\U\"=`f\u0000PoW86\u0015T\u001e\u0006m5\u0018\u0003uD??\u000bl",
         "U~\u0001#i0]9C/\r5A:\u0013+v\",}\u00153h!E-\u00057dO\u0015/\u001c4c&E?\u00188\r",
         "VA3GGF\u0014\u0006$Wz\u0018\u0007\u0002*@\u0016*PBw\u001eG}P\u00106\u0017F@Q\u000e.Hz",
         "o\u0017M{\u0010q4\u001a\u0012i\u007f}%V\r^\u000e![\u0001//N(l*5l\u001bJR\u0006M\u007fAzF\u001aG~#|d\u001cOh#bG?\u0012xOWW!\u001cn\u0006RR+\u0007Q\rYx4\u0013%/i[\u0002\u0018V\u001dCi\u0011\u001dv\u0018XW\u0002\u0013o>VL\u0003\u0014z\u0011 1$\u0006o%Ay\u0018F.\u0016ID\u001e0\u0015Fsk\u001f\u0018|\u0016co\u0013v,\u001ah2\u0014\u0017p\u0011{sz",
         "SJ-\u0005O\u0011\u0011\u0018'\u0016 \u001f\u0005\n#\u001eL-SK~F\u0010zYK'EQ\u0010\u0001\u001b2A AT\u0018?\u0016K\u0003\u0006\u0012,y",
         "e3N2+\ngc\\wE\u0013fsS-)!27\t{E\u00187rK$9\u001ag`\u000eJ",
         " wt\u001cwvyv7\u0014O~3! J&W\"i\u00159-|~tq(\u0005&DQ//\n[pM$&\u0017Gx50'*#aPp45}|r1/)+b}p2\u0000*^dq\u0005-^!s\u00175-ItbsN WAC\"J,^DG?\ftEGJ\r>qc_B\u00071!E\\@\nwvp}h#\u001e&`ydMN*k$c,\u0012!xe\r",
         "$`.rs6*t d\u0001(i\"[,O(um\\Y;0\u0000cpIm+\u0000J\u007fW}\u001f8kBZ9<'2W%zw*5o[1\f\u001a1HOxt'\u007fv(N*\u001a7{Dm\u0001%c!Z;-\u0000o_Ug=4e-$\u007f\n~BQTB2!RnYE\u0014$j,JZ\u000e\u001eDv\u0014oq8v~hm!*3\u0010",
         "\u001bG\u0004\u0013~TAQ]\u000b\u000e\n\u0006\u0016`4_\u0004x\u0007Z(h\u000eJYU\u0014o\u0012dke\u0011B\u0015vT\u0000\u0019sUfqe\bB\tRSD\u000bG$E\u007fEOo\u0013Wh\u0004\t7\u0010Ah\r+k*ak~LU\u0013\u0015G]+d\u0002maM-^6p_z\u001fm=Q\u007f[-r4DDGK1)`[ytj\u0017@@D\u001f2TX\u000b<Me\rOTU\u001du\tC:\u0005\u0011~TD[Y\u001am\u0015*\u0005\u0000\u0012p\rXK\u0003I`o",
         "f\u0013\b\u0019\u0019{l\u0006\u0003\u0016`s*M\rGPKj\u0019;0/JC,%62U:*#6XOY1&+\u001dLY:\";\u0007ZK,\f\u0007\u0010tt1*19-o\u001e-K1L7#\u0001&\u001dSdX\u0013\u0011\u0019FH%:\u0014PPe\u0007Y\u0017$tK;^0?(T\u001eQO\u001aGb&\"N\u000enG\b8wY}d\u0004\u000f\u001e\tm`\ba\u0017Xqt\u001c\u0010\u001a],ta",
         "\u001a\u001c\nA`\"\u0014\b\u0004W\u0012<W^V\u0018r?+/\u0005\u001doc65Wuo\u001eD\u0011K~Qb\u001a;Xvcd&\u0011P\u0019Ob\u000bKLy,\u0018!Hp\u001c*!D#Q\u007fBi20U\u001eU\u0019K\"xEI\u0013'(\fbS\u001b\u0016L]blc\u000b,d\\p\u0001\u001f\u0010JFc!#\u001cliCb2#]'#d\u001fNEM{4\nJ4",
         "=4\u0006FbD5sDJ\u0006A)p\u0014N}V\u000e\u007f\u0005Y};}e\u001bQhR-u\u001f]\u0006\u0002/l\u001cZoR?h\u00104",
         "+\"\"XX\u0002m}%[f\u001d\u007f3Co\u000f\u0012\u0017X~\u000f#1=MAx?\u001e+u^\n$\u0018\u0019]TP$1?_Vw\u001fE\t$qE\u000f8moWQ\u001c\u0012\u000b\"Ro>&\u0011&k\t-E.C^\u000eY\u00026V!d\rG?ei~\n\u0015<yxS\u0002G\u0015#wx\u001e\u001f\u0016~@e\u001d\u001f:cz5_\u00131zu\\\u000f\u00035v\u001b\f\u0003\bhqzP\b\u001b)\u001f",
         "Y=|\bqC\u0003111e\u0015\u0011d}iL\u0005Q\fD\u0000fHy&s\tJzefPIR@t\"QoX\u0003Y-`smi}\u0006_lX\tecNP{\tt\u0011QTGT_\u0014prM}\f\u0007AOZ{o\"@t:KP\u0002FocdvfA\fRW\u0004\"w@\\}@3vxd\u0003vf\r\bk[X3dX{_T]4Tp\u0002S<h_cC=",
         "oX\u0014\u0014\u0007}a^\u0015\u000f?xkC~T\u0002y6T\u0014\fRl2%OX[!{O\u0017\bN%\n\u0014C\u0001\u0003l`L\u0013\u0014\u0007\u001d",
         "!:.}DHv6z7z]g*[\u0017\u001fB'7a\u00130S\u001amA\u0002\u0005W\u000fDn<\u0018V Wz3\u0013JpfS\u0001=r\u0001wu\n\u0005q%ma'\u001cD9`(,1V\u0015f*\u0002\u0011V\u0013Wz\u0012K\u0001\u000ey,w\b[\u0000E!#<\u0002\u0001ot<\u0001f)wA\u00116C\u0014DTu=@v]SMCS)c~$\u0013C-o\u0010t\u001fHphq(\u0014[1\u0006",
         "\u0006&\u0019E^V\u000e}I\u0019=\u0005\u000eq\u001cET\t7\u007f\u001cUPoPs\b\u0013S\u000e\fx\u001bR=",
         "-UBW\u0017\u0005'U\u001bVo\u001azA.,>\u0014\u0004P\u00140\t\u001e6\u000e\u001b\f\u000e\u0002\u0018<+\t#\u0005\n\u0003N\u0001\u0012E\u001a&+\u0010#\u0019.\u0004\n\u0013&49(\u000bW\u000e\u0003+?J\u0011V\u0000=?C3\n:\u001d<0T4\u0003i\u0010\u00133\u0005\u0012\u00116\u00035?&\f\b4\u0007\f--(\u00155\u0013$8\u0013\tSP9\u001c\f7l\u0014\u00102\u001f\u0018\u0007R\u000ehQr\u0010\u0016\u00164\u000eH\u0012P\u000e4m",
         "wv\u001f\u0012f\u0003.w\\\u001a^\u000bd f\u0005b\u0005pth\u001d\u001c_\u000e7\u0017\u0001>^-4gG.\u00144r\u0017@c-\rNOHnT$cI3\u001c^&6T0\u0005U8C@3n*7o[\u0004a/8A\u007f\u0004\u0006\u0016vkE\t<<6F~8\u0015V8R\u0018\u000b'WprmA\u0012+\u0006OY\u0001&\u000byFayg\u0005*iH\u00107\u0015.e&\t4_3lM\u0001`\ns\f",
         "Q|x:\u0007d\u0013;o*::\u0000?a=V\bWx:c\n_\\~efK5\u0004.pb:",
         "UZ\u0007\u0012r\u000e\u000eWX\u0000\u001d\u0002\u001f\u001bl\fE\u000e~y|=\"\u0003]Sf\u0007_\n_N\r\u0002X!ukL\u001a_\tvT_=xZVtZE\"XwqpCGV|\u0006y%G!n\nL\u0011D^pjC\u0013Q[iK~#Q\u0016SoB<$\rih\u00057^\u001cxQ\u0002\u0003t\u0017STW\u000ez.uUF|$\u0002C\fR\u001dx\tPM<Ev\u0005VYU\u0015f\u0001Z7\rAy[B]U\u0011l_3",
         "PFg\u0004\u0015)\tG$\f-!C\u0010/\u001e|\u0019+\u00043\ni}\u0014r`\u0010S+\u000bl0\u0004v>$\u0001\u0013\u0006\u001d\u001f-N\u001f=K4^\u0001$R}\u007f\u0005W\"\u0003t\u001e-S3>C-\u0002E\u001c\u0011\u0011#\u000bP%3]\t!\u0000e2Bt)R3\u0015`\u0000.A\u00122P\u0015*]d)G/\u0010r\u0003\"\u0014\u000e3G\u0014o\u0017*\u0013\fbR\u00164\u000bS^VF&\nR7\u0006V\"\u0006<&R\u0014)QF`\r\u0013*o",
         "P2\u0004q\u0007I\u0012u\u0013a:\u0017\u0001q\u001dvV%U2C!\u0000rQu\u0007`C\u001d\u0011u\u0012v:",
         "r15NVs0v\"^k-#r,I\u0007\u001fq5v\u0013kq+~w@\n- m6.",
         "x\u0010#Oe}d\u0013!\u0000\u0018h2[.BAM\"3e\u001f~`oF'\u0012AbB\r< _|r5\u0018<gNU/\u001c>wPoG\u0006>^MR\u000f<FII&-a&iW\u007f\u000b\u0013-q7O\u000e\u001b$)OBLn\u001b l{\u000bb\u0001bh$M\u0012\u001b_gB\u0006o\u0019QQCN<\u0004u1R8%\u007f)0zK/\u0015q`oO^N%i\"\u00064\u0016u|&waC~s|\u0005/@%c\u001e",
         "JdBU\u00073\b6HFh=\u001c$LN\u0004\u000f@i\u0011)Ye\u0015d]C\u00015\u0000`,",
         "/=<\u0007\u0004`-m.Bjy,}!\u0018\u0006Kz1}N[\u001c/n\"C\nm$z/Ej-|e}\u000e\u0000u,py\u007f\u0004 <y/\u0003\u0006p.<A",
         "][8\f)^\u001f\u001c/\u001c\u0014\u0000\f\u0018!\u000bx2[XqV$eX\u00011Wz\u0004\u0004\n\"\u0016\u0014",
         "d\u0001\u007f\u0000\u0006=fQmEh$gAb\u001f\u0004\u00163\u00058@h/6@z\u0016\u0014-fR?x\u0006}wEl\u0004\u0004-e\u0000\u0002",
         "\r\\t\u0012[\u0006\u0017\u0019(A7\t[HE8f\u0007%Y\u007f$Q\r\u0017\u0007p\u0018V\u001195@\u001d{\u0016+\n%\u0015JV;/@\u0004{\n\u000f\ra\u0007~'\u0018!`CV\u0010\n6!\u0005\u000e\u0013\u001c6('R)<5[@l\u0010H\u0019x']\u00010?h!g5-\u0001_\u0013T>\f!~!K7\u0019\u001abG\b*=\u0005\\x\fP\u0019\u0018v\u0013N\u0002\u0013\u000b\u0019\u0016\u000b\u0011\u000f\ne\u0014[\u0003Jd"
      };
      m = var6;
      String[] var7 = new String[137];
      var7[1] = "java/lang/Integer";
      var7[2] = "java/lang/Boolean";
      var7[8] = "java/lang/Float";
      var7[10] = "java/lang/Void";
      var7[12] = "java/lang/Long";
      var7[13] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "HoleSnap";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Pushes you into holes as you go past them.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "holetp";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "anchor";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "None";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Any";
   }

   public record MioType1504(Vec3d a, double b) {
   }

   public static class VisibilityRule01 implements Predicate {
      private HoleSnapModule m$$eGZLZ94ICQDvepx0EaIgvliepm9iz6kbhL3jCb7Q3bXCeMWHTZHixRqT8y7g3EBX5GIfh6MQ96XwysYC7P7p2JcdMcZrXmTQ2;

      public VisibilityRule01(HoleSnapModule var1) {
         this.m$$eGZLZ94ICQDvepx0EaIgvliepm9iz6kbhL3jCb7Q3bXCeMWHTZHixRqT8y7g3EBX5GIfh6MQ96XwysYC7P7p2JcdMcZrXmTQ2 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var2 = -1555323580;
         return !MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var2);
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
