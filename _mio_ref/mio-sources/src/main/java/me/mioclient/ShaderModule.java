package me.mioclient;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.awt.Color;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.ProjectionMatrix3;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.FishEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.SquidEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class ShaderModule extends Module {
   private static NameTagsModule m$$bNVqvUf05gVj15XiGpeP6MquQcHdFCMSDkKbxdGkst0TSixbDcdNdBf1j41VCcJY4vucBtTt2hTf914D2S59uA2aKogl0QRxm;
   private static FreecamModule m$$VAqk9t4i7bmxxcjtb0wVS1CZUgerOQPVgx3HrmDZ4YefnmcT3Prf6hz7EXVGSJoHzq3SBgGOCTTzCxMdCyQWEJAIDqcTDkMCC;
   private static NoRenderModule m$$OhhSagzmKyeZm8e6wNnYlmdADxvpduZuWEg7SPoO4edFgcGZPIbhRbTFC482faalBM3882VqDWVp0rnGruq5xuoVbD0urziZ8;
   public MioType0042 m$$fM2acneptIRTEoQc1uic7XTAH9gCn11MYNq4CWOp2xGBstYw0aqwLJczn66GuNyLRv0gYwrFQemrVYzT80bkAOOh984j7wStD;
   private MioType0042 m$$ve3mVJrJ2NRMWndHG7OCREwzGg3yPqdeWDlXizg9DfgiruEPlWWKnNdzdFgh8zn4L2L9yhuas0nqwbZnA5OwJMxUuEiO2jwnk;
   public MioType0042 m$$Y6f1AMGqy985oMMwzHO8m81sW5HFL33C0g9QR1ptYWq4TvrnrdvsZ5C2qluXkVOCjdDbW1hdaQcHolQU12pdwmxyvVLeA7RWc;
   public MioType0042 m$$EUTlAhKFHD5MTZdKeLSJT03etI9swKPNcTnEgeOU5hKSEdweFWZeTvDJMotuqiW6kYFDHK3drDXStBBkbGKCzEVYC3584eG0g;
   public MioType0042 m$$wDTKiRntnaZ9hRhBqrwleybC532XXnrTKBAGApyjzjuouM8MzhBNn0cVU8j7Uqb6NjhpzHuEbhNXRnGzXzDMqHT3kuU0EEEPk;
   public MioType0042 m$$pZfSpeZsK4YSBSHAXLbEVkWGrPP4jxz7iBT8zyojGd0BzkB4rMXdrRh6emJYEQqOhR7lTLw93YSUc5h8yKWfbifkZOvK9Igoo;
   public MioType0042 m$$UyEEPUseK3pWAThivkicfgYHcsesj7wZVFORrho71c1YE9YZCGZD6DTqvEznDWOU25Xc04eI40aNoVaB5KV3BOUiX2ux6cr8s;
   public MioType0042 m$$H7ZtHneUGzvdc3OxEmukVhbYuIIOVy6jJi6ni0iipppCaafaB8qP18KvgzSmZnheluh7MyVSQCD0tJxLN9JqyzXUWsxNSWV5U;
   public MioType0042 m$$IO4jz0uIqL1H8EztnMxL9hgvYgMWpO92XbEtkmyVmXDJcS8yVo53euDSHsMOpFDq2LfYNBVn1Gp6qCVrbtcSuiZL16d5xngTn;
   public MioType0042 m$$fxtldV1WNecBsgaRWb8NrAA4Ob1Mx7oeRXiP68ISh4oQ8YkTfRbtWUSNYZSMk8GRzfUbvpb3dgOX7PCaoECnyiKYB3RZ4xm36;
   public MioType0042 m$$6QwYtr0NJxEZe2I10K7TJTIJWrpdiJXGxl8pT1j3NZUxvJshE7yslnZqc3VMmRQ1O22hXoSIBkxy9FXM4HM2zuSSSsKH5KGUa;
   public MioType0042 m$$GAcgX1BPtYxNpHaMOGfvq8KtIqKy5xdXPKpARFCSEuBBw5YflsFq7vxXL2gvhVTOCYDrJoGlx52XnGJYHqXpQ2qjQydTfFd2Y;
   public MioType0042 m$$Hbv6P76xNVo2Leg1IILSTVjffJbaCuz9h3ImbpZH2CNkXpwqoQnVhkDjvQDz72fVznSewSqNiE0II2jmcod7APtAArOOQ3CrZ;
   public MioType0042 m$$KJpZuFNNk89XH9KoBqxtitPmyqDqXoQdGZaCB6QtU0rkWqdKn1IE9UNgyDd1I8lz1waV90cseExUrndt3pIbPo0YAOgOVFMNo;
   public MioType0042 m$$pkehxXpPvBq5nkAePEvk8Ku99tMNDYq5xAmlhRROm78u9LhIskR6etRIq9tE2R9wPzLopD4bYYExvM7OT0gbFYlvP0QopSUsk;
   public MioType0042 m$$3q5cy1jyMFTyyI2DyQ4SjhFuIxMIjb5pUs3RYhjbIzHNzt66I6fwUmzOuOrBp8pVkGsUsFqQWDgcgUPgTL1YpHsHc6roae6gK;
   public MioType0042 m$$mtGDxglcNXVDcYsPcjmj3Z5R1ENTrOxj4NV1fMOxKsLS9o7miW159utmHKoxVOIkx7T5f5pW1uwCXfd6cnXYFoFRG4gr4XM9L;
   public MioType0042 m$$GVgwBAfGw8cM1PGoqdNfUTkO5t4JVDf9xQlsDLlXxl9cOxKPA7mSEG8Yzf7TWv7e7mNJrzulLwRxs7PZxTEM56IgaJ1iKNe53;
   public MioType0042 m$$RxQ3a0PLjxBowx6p8AGtd1Ee17czTcA9ZGC159slgdby4DaH6a6Jj2Te9OmCsLskkTbEuBllnqjiUw6UFY8MFECnCG4vhx8WZ;
   private MioType0042 m$$cHfxOqA5p8PeVnAl7Iukbf7clIw0unvo8LpWunRjInjhNkOVqAKboLPuh7g0GKMrRW2444mTYAMe9ngB4TpLMvOV6D2hLZItD;
   public MioType0042 m$$rw8CKqGBjsx3atQ9k6uklgwgC8UWFgjV7E2BMWohIDoNhR44Fb6gH3RdOEvUdojptXq4T84Fa0ku2WDh9pwgrJU9maVjoY542;
   public MioType0042 m$$O6LW4aSNoXi0pRv6s5cTiucxQm1WgduxmY4A0vzvoHo1JRWm4gdHsW27wB5rpln0SsDPD3ajktk5t5SpePSwEtJxApa6jzlus;
   public MioType0042 m$$RRwd0oEgKob8LNfn7Cu3a8rzshXS0d0K5YKYSnKyVKgXjEF4XGVO4QdBnMZde6bVy9yCSB0ONOOwWCNZPX8EWj9h7CHw04ue2;
   public MioType0042 m$$pSHMqvDWbCX7YOmklngHWIcrIBPu2eTBiRpxmaZ4li570NOvD6IXULuXB5HNZRcWx4WEfO3PvSwwaoHZrwQfyAlXCgcuSknso;
   public MioType0042 m$$zrlNTCrXuONvJiwvalIuzYl9HUF3xYdr2NiCnCVNawLeDSu3dB8jked9kngOGfEWNvSUmltvvetne775ckPCU15iF40UDQ3Qb;
   private MioType0042 m$$K2eDTsfwWcGSt8K2CUf2f4tf345CFbipjzI4rkGYuuCsY0qcX0pIXVhTXwiF99Pn6RQuWeYkuwPcLlH5dfmWw2NUqlfpgNjY5;
   public MioType0042 m$$rt6R76l9pdAIvdvdaqrUPCQ6ZbgY2KWlFrIswGjXyRVMFlTas2TSGuY4Fqd64DvgGoP5k9BAinMwjbOldh5LNBl8gXxOQ1O7t;
   public MioType0042 m$$6gbGgmO9lejBZzSeklHuvjeyUPiJKdgm41hA2wA6h0K3VZg4sEu792xH1E0UAZplAjOb7Nk9oYwNFljDeVAEckY6szdWMdLDQ;
   public MioType0042 m$$il92jzD493WWiofCY96LQ0beK94d2vXrZJ8P20618jyN0nPrTyp9ytUGZza24jNofftYd0yaLtYRr7s2Bz09JI8B2ikALQZvD;
   public MioType0042 m$$FXuDoD5wXSmUb5czRIwRiBCkDDihL4BF4jjRf6aWWbxhmH5goZRW7sq36YfJz2awvKQOsZtcYsRF5aPhEFw6jUTgsvbeEYDvx;
   private MioType0042 m$$Hxs6qthzFWmFHafra8nYNFDKwKPuxp26AkzUvBBjVI0dRPR5giBDjg9AUqjHXa9iSQwIobeC6q9pppQ1IsNwnZE6EFeNGmcsI;
   private MioType0042 m$$jX2mqH5ibNtOLWuZlpZz2Sb6FuEFfzjL7zM2nF2NpHsiqaCagcnohzZsKTYXYCPanX6IHpT1z3z0JVt9EXe1QnZZAEdV68u5Z;
   private MioType0042 m$$pLOuhRMRrctzpqyOpqIg6FHTOo6cyo1jKJRp1iTRmgJEOvMNsrw3b1ts1NETyUTKUvl2EksskJ5gTRIY4nCltQPQkQtIiJeWu;
   private MioType0042 m$$jjNjjOZ2sh3aTZwSfeYpmRWWLLTNqHuuQFcLlCXEnxW6IbnaZFk4YzLpYkabEY6bXQ71MwZYg8RGwMw0mNOcCYlBPOUNcHuJf;
   private MioType0042 m$$0BJJdpPxx0USmi7mTL2EBPDRp3X6NUhh5rH9POEMghNU2HKC0BybBXoAA3KEUMvJc4Au6CrmCvoqnSnkqugZ3kPAbR2hozUhu;
   private MioType0042 m$$1SkQQoz2xkzJV6XYMeJpMTMgw4VfWnaN4U1fyfTt4KJ1tjZ9ruh70sFtl6CMwV3WxfWXVuL1tSRDpVeBe9IEE0FhfYjqGamzZ;
   private MioType0042 m$$9sf58heevFyVnFaNgh1ukeHhEdnoyNRutcoJlutRxWFeBzY5PAi3agEhU4adZ0Zaf5jEyTJFVvFigZy5LpwSxxjS4BezXgXfn;
   private MioType0042 m$$sTpfofEyudUyNqht9wpgxtMa03aLwQrwiznEw1y9Piwd0faJ4xU7w6iioBprcuTiJXX6RAE2eQgkajm8Ab7YeiY2X7acXik8e;
   private MioType0042 m$$mzxwzqxPsskcPAu0hkkulga7cvtDC5v4CJ66QcaSEsspxFBax8I0d3EnMeEwffq5ukwZTl5iR1qUL84zXg7uqHwMeIKFTUYwk;
   private MioType0042 m$$72qYiurjhl42FcUYpIlwW5VXikPSjwflR4XScXEx6X6UQ0RSgPloOlMghaXoRMjmzOr4z0Fvg4murOOUjW6hCHPy8Ten1TKSO;
   private MioType0042 m$$JGhUrC9s7BkSqyeowHh8Y4YNPnB6nmChSed9Q8BXCZi8OJLnDv5EH9GaYqC25k2Ffgu7Pz1k7wGGcN3QpMCWFq931PXkGSFjJ;
   private MioType0042 m$$ZhUPpXlN83DHha8fSoQNUHsecqTgX40xXuxSs0877WukjVGEHIEnyB8sddnQWoPAlUiit2UYR9ACgPoBlN2gLUagre92mlEzb;
   private MioType0042 m$$qJd7Ixgl54DUuHyE30GmbpHLy7oadLE6DbkfTqf4KtNlQmcOsQiiBsKutekCMxCF2P2DzYykWdx5pboqmUTgWwfUr4z9simRY;
   private final ObjectArrayList m$$vD4o4zO4Qfhr42CemUFfOeTrAs68C9hfryToQ5USmnDh9JpdzZQjmUcWAmF3fbqgyKSXb1sdbrMIsyS0zsvY1VgtgDt4XWdY1;
   private float m$$oAqwGUoR5pe7LEBxLp5q7m4bM97QFFP9FCatfbH9kVqJRvhKncIiZRAtZDUbxZDy1cpp5VpGtHurKxA44E3eWy6KYUhtHQxdq;
   private static int protectionSeed = 1579401569;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ShaderModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      ShaderModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$vD4o4zO4Qfhr42CemUFfOeTrAs68C9hfryToQ5USmnDh9JpdzZQjmUcWAmF3fbqgyKSXb1sdbrMIsyS0zsvY1VgtgDt4XWdY1 = new ObjectArrayList(128);
      int var2 = 1065353216;
      this.m$$oAqwGUoR5pe7LEBxLp5q7m4bM97QFFP9FCatfbH9kVqJRvhKncIiZRAtZDUbxZDy1cpp5VpGtHurKxA44E3eWy6KYUhtHQxdq = 1.0F;
      MioType0042 var10000 = this.m$$GVgwBAfGw8cM1PGoqdNfUTkO5t4JVDf9xQlsDLlXxl9cOxKPA7mSEG8Yzf7TWv7e7mNJrzulLwRxs7PZxTEM56IgaJ1iKNe53;
      String var10001 = recoveredText$2();
      int var5 = 1473752668;
      String var4 = var10001;
      MioType0042 var3 = var10000;
      var3.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var4, var5);
      var10000 = this.m$$RxQ3a0PLjxBowx6p8AGtd1Ee17czTcA9ZGC159slgdby4DaH6a6Jj2Te9OmCsLskkTbEuBllnqjiUw6UFY8MFECnCG4vhx8WZ;
      var10001 = recoveredText$3();
      int var8 = 1473752668;
      String var7 = var10001;
      MioType0042 var6 = var10000;
      var6.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var7, var8);
      var10000 = this.m$$6gbGgmO9lejBZzSeklHuvjeyUPiJKdgm41hA2wA6h0K3VZg4sEu792xH1E0UAZplAjOb7Nk9oYwNFljDeVAEckY6szdWMdLDQ;
      var10001 = recoveredText$4();
      int var11 = 1473752668;
      String var10 = var10001;
      MioType0042 var9 = var10000;
      var9.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var10, var11);
      var10000 = this.m$$il92jzD493WWiofCY96LQ0beK94d2vXrZJ8P20618jyN0nPrTyp9ytUGZza24jNofftYd0yaLtYRr7s2Bz09JI8B2ikALQZvD;
      var10001 = recoveredText$5();
      int var14 = 1473752668;
      String var13 = var10001;
      MioType0042 var12 = var10000;
      var12.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var13, var14);
      var10000 = this.m$$pZfSpeZsK4YSBSHAXLbEVkWGrPP4jxz7iBT8zyojGd0BzkB4rMXdrRh6emJYEQqOhR7lTLw93YSUc5h8yKWfbifkZOvK9Igoo;
      var10001 = recoveredText$6();
      int var17 = 1473752668;
      String var16 = var10001;
      MioType0042 var15 = var10000;
      var15.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var16, var17);
      var10000 = this.m$$jjNjjOZ2sh3aTZwSfeYpmRWWLLTNqHuuQFcLlCXEnxW6IbnaZFk4YzLpYkabEY6bXQ71MwZYg8RGwMw0mNOcCYlBPOUNcHuJf;
      var10001 = recoveredText$7();
      int var20 = 1473752668;
      String var19 = var10001;
      MioType0042 var18 = var10000;
      var18.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var19, var20);
      var10000 = this.m$$jX2mqH5ibNtOLWuZlpZz2Sb6FuEFfzjL7zM2nF2NpHsiqaCagcnohzZsKTYXYCPanX6IHpT1z3z0JVt9EXe1QnZZAEdV68u5Z;
      var10001 = recoveredText$8();
      int var23 = 1473752668;
      String var22 = var10001;
      MioType0042 var21 = var10000;
      var21.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var22, var23);
      var10000 = this.m$$Y6f1AMGqy985oMMwzHO8m81sW5HFL33C0g9QR1ptYWq4TvrnrdvsZ5C2qluXkVOCjdDbW1hdaQcHolQU12pdwmxyvVLeA7RWc;
      var10001 = recoveredText$9();
      MioEnum0731 var26 = MioEnum0731.MAX;
      String var25 = var10001;
      MioType0042 var24 = var10000;
      var24.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25, var26);
      var10000 = this.m$$Y6f1AMGqy985oMMwzHO8m81sW5HFL33C0g9QR1ptYWq4TvrnrdvsZ5C2qluXkVOCjdDbW1hdaQcHolQU12pdwmxyvVLeA7RWc;
      Predicate<Float> var53 = var1x -> {
         MioType0042 var2x = this.m$$fM2acneptIRTEoQc1uic7XTAH9gCn11MYNq4CWOp2xGBstYw0aqwLJczn66GuNyLRv0gYwrFQemrVYzT80bkAOOh984j7wStD;
         return var2x.getValue() != ShaderModule.MioEnum1660.SOLID;
      };
      int var29 = 462569197;
      Predicate<Float> lambdaLocal28 = var53;
      MioType0042 var27 = var10000;
      var27.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal28, var29);
      var10000 = this.m$$6gbGgmO9lejBZzSeklHuvjeyUPiJKdgm41hA2wA6h0K3VZg4sEu792xH1E0UAZplAjOb7Nk9oYwNFljDeVAEckY6szdWMdLDQ;
      Predicate<Boolean> var54 = var1x -> {
         MioType0042 var2x = this.m$$FXuDoD5wXSmUb5czRIwRiBCkDDihL4BF4jjRf6aWWbxhmH5goZRW7sq36YfJz2awvKQOsZtcYsRF5aPhEFw6jUTgsvbeEYDvx;
         Boolean var3x = (Boolean)var2x.getValue();
         return !var3x;
      };
      int var32 = 462569197;
      Predicate<Boolean> lambdaLocal31 = var54;
      MioType0042 var30 = var10000;
      var30.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal31, var32);
      var10000 = this.m$$il92jzD493WWiofCY96LQ0beK94d2vXrZJ8P20618jyN0nPrTyp9ytUGZza24jNofftYd0yaLtYRr7s2Bz09JI8B2ikALQZvD;
      Predicate<Boolean> var55 = var1x -> {
         MioType0042 var2x = this.m$$FXuDoD5wXSmUb5czRIwRiBCkDDihL4BF4jjRf6aWWbxhmH5goZRW7sq36YfJz2awvKQOsZtcYsRF5aPhEFw6jUTgsvbeEYDvx;
         Boolean var3x = (Boolean)var2x.getValue();
         return !var3x;
      };
      int var35 = 462569197;
      Predicate<Boolean> lambdaLocal34 = var55;
      MioType0042 var33 = var10000;
      var33.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal34, var35);
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$fM2acneptIRTEoQc1uic7XTAH9gCn11MYNq4CWOp2xGBstYw0aqwLJczn66GuNyLRv0gYwrFQemrVYzT80bkAOOh984j7wStD;
      return MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var1.getValue());
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -1000)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1208.MioType1211 var1) {
      int var8 = 805556337;
      MioType0228.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z(var8);
      MioType1208.MioType1211 var9 = var1;
      MatrixStack var10 = var9.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
      var10.push();
      Supplier var11 = NameTagsModule.m$$nxp8lNKnvZ5fDqhuuK18pQ3gPEqzuSauA2EutP9n43DNW7Mu8tvPOscdKg1GSl6Kek505T5QWASzy0coFyfEn4B0YcKazTsBM;
      Framebuffer var2 = (Framebuffer)var11.get();
      MioType0042 var12 = this.m$$fM2acneptIRTEoQc1uic7XTAH9gCn11MYNq4CWOp2xGBstYw0aqwLJczn66GuNyLRv0gYwrFQemrVYzT80bkAOOh984j7wStD;
      ShaderModule.MioEnum1660 var13 = (ShaderModule.MioEnum1660)var12.getValue();
      String var3 = var13.getId();
      ObjectArrayList var14 = this.m$$vD4o4zO4Qfhr42CemUFfOeTrAs68C9hfryToQ5USmnDh9JpdzZQjmUcWAmF3fbqgyKSXb1sdbrMIsyS0zsvY1VgtgDt4XWdY1;
      var14.clear();
      ClientWorld var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var16 = var15.getEntities();
      Iterator var4 = var16.iterator();

      while (true) {
         Iterator var17 = var4;
         if (!var17.hasNext()) {
            ObjectArrayList var61 = this.m$$vD4o4zO4Qfhr42CemUFfOeTrAs68C9hfryToQ5USmnDh9JpdzZQjmUcWAmF3fbqgyKSXb1sdbrMIsyS0zsvY1VgtgDt4XWdY1;
            Function<ShaderModule.MioType1659, Double> lambdaLocal29 = ShaderModule.MioType1659::b;
            Comparator var31 = Comparator.comparing(lambdaLocal29);
            ObjectArrayList var30 = var61;
            var30.sort(var31);
            MioType0042 var32 = this.m$$rt6R76l9pdAIvdvdaqrUPCQ6ZbgY2KWlFrIswGjXyRVMFlTas2TSGuY4Fqd64DvgGoP5k9BAinMwjbOldh5LNBl8gXxOQ1O7t;
            Boolean var33 = (Boolean)var32.getValue();
            if (var33) {
               MioType0042 var34 = this.m$$FXuDoD5wXSmUb5czRIwRiBCkDDihL4BF4jjRf6aWWbxhmH5goZRW7sq36YfJz2awvKQOsZtcYsRF5aPhEFw6jUTgsvbeEYDvx;
               Boolean var35 = (Boolean)var34.getValue();
               if (var35) {
                  MioType1208.MioType1211 var37 = var1;
                  ShaderModule var36 = this;
                  var36.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var37);
               }
            }

            MioType0042 var38 = this.m$$qJd7Ixgl54DUuHyE30GmbpHLy7oadLE6DbkfTqf4KtNlQmcOsQiiBsKutekCMxCF2P2DzYykWdx5pboqmUTgWwfUr4z9simRY;
            Boolean var39 = (Boolean)var38.getValue();
            if (var39) {
               NameTagsModule var40 = (NameTagsModule)NativeBridge.module(NameTagsModule.class);
               if (var40.isToggled()) {
                  MinecraftClient var41 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                  Framebuffer var42 = var41.getFramebuffer();
                  GpuTextureView var44 = var42.getColorAttachmentView();
                  Framebuffer var43 = var2;
                  var43.drawBlit(var44);
               }
            }

            MioType1682 var62 = MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6;
            Runnable var47 = () -> {
               MioType0042 var3x = this.m$$qJd7Ixgl54DUuHyE30GmbpHLy7oadLE6DbkfTqf4KtNlQmcOsQiiBsKutekCMxCF2P2DzYykWdx5pboqmUTgWwfUr4z9simRY;
               Boolean var4x = (Boolean)var3x.getValue();
               if (var4x) {
                  NameTagsModule var5x = (NameTagsModule)NativeBridge.module(NameTagsModule.class);
                  if (var5x.isToggled()) {
                     MioType1682.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik()
                        .m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(-1);
                     MioType0910.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var2);
                  }
               }

               ObjectArrayList var10000x = this.m$$vD4o4zO4Qfhr42CemUFfOeTrAs68C9hfryToQ5USmnDh9JpdzZQjmUcWAmF3fbqgyKSXb1sdbrMIsyS0zsvY1VgtgDt4XWdY1;
               Consumer<ShaderModule.MioType1659> lambdaLocal7 = var2xx -> {
                  ShaderModule.MioType1659 var3xx = var2xx;
                  Entity var6xx = var3xx.a();
                  MioType1208.MioType1211 var5xx = var1;
                  ShaderModule var4xx = this;
                  var4xx.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5xx, var6xx);
               };
               ObjectArrayList var6x = var10000x;
               var6x.forEach(lambdaLocal7);
               MioType1682.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik()
                  .m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(-1);
               MioType0042 var8x = this.m$$FXuDoD5wXSmUb5czRIwRiBCkDDihL4BF4jjRf6aWWbxhmH5goZRW7sq36YfJz2awvKQOsZtcYsRF5aPhEFw6jUTgsvbeEYDvx;
               Boolean var9x = (Boolean)var8x.getValue();
               if (var9x) {
                  MioType0042 var10x = this.m$$rt6R76l9pdAIvdvdaqrUPCQ6ZbgY2KWlFrIswGjXyRVMFlTas2TSGuY4Fqd64DvgGoP5k9BAinMwjbOldh5LNBl8gXxOQ1O7t;
                  Boolean var11x = (Boolean)var10x.getValue();
                  if (var11x) {
                     MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE = true;
                     MioType1208.MioType1211 var13x = var1;
                     ShaderModule var12x = this;
                     var12x.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var13x);
                     MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE = false;
                  }
               }
            };
            String var46 = var3;
            MioType1682 var45 = var62;
            var45.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var46, var47);
            MioType0042 var48 = this.m$$FXuDoD5wXSmUb5czRIwRiBCkDDihL4BF4jjRf6aWWbxhmH5goZRW7sq36YfJz2awvKQOsZtcYsRF5aPhEFw6jUTgsvbeEYDvx;
            Boolean var49 = (Boolean)var48.getValue();
            if (!var49) {
               MioType0042 var50 = this.m$$rt6R76l9pdAIvdvdaqrUPCQ6ZbgY2KWlFrIswGjXyRVMFlTas2TSGuY4Fqd64DvgGoP5k9BAinMwjbOldh5LNBl8gXxOQ1O7t;
               Boolean var51 = (Boolean)var50.getValue();
               if (var51) {
                  MioType1208.MioType1211 var53 = var1;
                  ShaderModule var52 = this;
                  var52.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var53);
                  MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE = true;
                  MioType1682 var63 = MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6;
                  Runnable var56 = () -> {
                     MioType1682.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik()
                        .m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(-1);
                     MioType1208.MioType1211 var3x = var1;
                     ShaderModule var2x = this;
                     var2x.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var3x);
                  };
                  String var55 = var3;
                  MioType1682 var54 = var63;
                  var54.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var55, var56);
                  MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE = false;
               }
            }

            MioType1208.MioType1211 var57 = var1;
            MatrixStack var58 = var57.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            var58.pop();
            int var59 = -2135019337;
            MioType0228.m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB(var59);
            return;
         }

         Iterator var18 = var4;
         Entity var5 = (Entity)var18.next();
         int var21 = 415619245;
         Entity var20 = var5;
         ShaderModule var19 = this;
         if (var19.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var20, var21)) {
            GameRenderer var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
            Camera var23 = var22.getCamera();
            Vec3d var10000 = var23.getCameraPos();
            Entity var24 = var5;
            Vec3d var26 = var24.getEntityPos();
            Vec3d var25 = var10000;
            double var6 = -var25.squaredDistanceTo(var26);
            ObjectArrayList var60 = this.m$$vD4o4zO4Qfhr42CemUFfOeTrAs68C9hfryToQ5USmnDh9JpdzZQjmUcWAmF3fbqgyKSXb1sdbrMIsyS0zsvY1VgtgDt4XWdY1;
            ShaderModule.MioType1659 var28 = new ShaderModule.MioType1659(var5, var6);
            ObjectArrayList var27 = var60;
            var27.add(var28);
         }
      }
   }

   private void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(MioType1208 var1) {
      boolean var10000;
      label12: {
         MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         if (var5.getCameraEntity() instanceof LivingEntity var3) {
            LivingEntity var6 = var3;
            if (var6.isSleeping()) {
               var10000 = true;
               break label12;
            }
         }

         var10000 = false;
      }

      boolean var2 = var10000;
      RenderSystem.backupProjectionMatrix();
      int var8 = -1405987045;
      ShaderModule var7 = this;
      GpuBufferSlice var20 = var7.m$$aHEOV0wdHYT7tpe4gK1IeNgAKKBRyCprkDzNOIX3ZDBeJqwS6kfH0ReXv61Ypxk1vD29DqW5PxrYw3vpkvsMJlNlIm5x4oaPn(var8);
      ProjectionType var10 = ProjectionType.PERSPECTIVE;
      GpuBufferSlice var9 = var20;
      RenderSystem.setProjectionMatrix(var9, var10);
      GameRenderer var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var12 = var11.getCamera();
      Quaternionf var21 = var12.getRotation();
      Quaternionf var14 = new Quaternionf();
      Quaternionf var13 = var21;
      Quaternionf var18 = var13.conjugate(var14);
      Matrix4f var19 = new Matrix4f();
      Quaternionf var16 = var18;
      Matrix4f var15 = var19;
      var15.rotation(var16);
      MioType1208 var17 = var1;
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer
         .renderHand(var17.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o(), var2, var19);
      RenderSystem.restoreProjectionMatrix();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      ObjectArrayList var2 = this.m$$vD4o4zO4Qfhr42CemUFfOeTrAs68C9hfryToQ5USmnDh9JpdzZQjmUcWAmF3fbqgyKSXb1sdbrMIsyS0zsvY1VgtgDt4XWdY1;
      Stream var10001 = var2.stream();
      Function<ShaderModule.MioType1659, Float> lambdaLocal4 = this::m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM;
      Stream var3 = var10001;
      var10001 = var3.map(lambdaLocal4);
      Function<Float, Float> lambdaLocal5 = var0 -> var0;
      Comparator var7 = Comparator.comparing(lambdaLocal5);
      Stream var6 = var10001;
      Optional var14 = var6.min(var7);
      int var8 = 1065353216;
      float var9 = 1.0F;
      Float var11 = var9;
      Optional var10 = var14;
      Float var12 = ((java.lang.Float) (java.lang.Object) (var10.orElse(var11)));
      this.m$$oAqwGUoR5pe7LEBxLp5q7m4bM97QFFP9FCatfbH9kVqJRvhKncIiZRAtZDUbxZDy1cpp5VpGtHurKxA44E3eWy6KYUhtHQxdq = var12;
   }

   private GpuBufferSlice m$$aHEOV0wdHYT7tpe4gK1IeNgAKKBRyCprkDzNOIX3ZDBeJqwS6kfH0ReXv61Ypxk1vD29DqW5PxrYw3vpkvsMJlNlIm5x4oaPn(int var1) {
      MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      RenderTickCounter var10000 = var5.getRenderTickCounter();
      boolean var7 = true;
      RenderTickCounter var6 = var10000;
      float var2 = var6.getTickProgress(var7);
      GameRenderer var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var3 = var8.getCamera();
      ProjectionMatrix3 var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer.hudProjectionMatrix;
      MinecraftClient var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var10 = var9.getWindow();
      int var10001 = var10.getFramebufferWidth();
      MinecraftClient var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var12 = var11.getWindow();
      int var10002 = var12.getFramebufferHeight();
      float var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer.getFov(var3, var2, false);
      int var15 = var10002;
      int var14 = var10001;
      ProjectionMatrix3 var13 = var4;
      return var13.set(var14, var15, var16);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1208 var1, Entity var2) {
      Entity var18 = var2;
      if (!var18.isAlive()) {
         MioType0042 var19 = this.m$$ZhUPpXlN83DHha8fSoQNUHsecqTgX40xXuxSs0877WukjVGEHIEnyB8sddnQWoPAlUiit2UYR9ACgPoBlN2gLUagre92mlEzb;
         Boolean var20 = (Boolean)var19.getValue();
         if (!var20 && var2 instanceof LivingEntity) {
            return;
         }
      }

      MioType1208 var21 = var1;
      MatrixStack var3 = var21.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
      GameRenderer var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      CameraRenderState var4 = var22.getEntityRenderStates().cameraRenderState;
      GameRenderer var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var24 = var23.getCamera();
      Vec3d var5 = var24.getCameraPos();
      MioType1208 var25 = var1;
      float var6 = var25.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
      double var10000 = var6;
      double var10001 = var2.lastRenderX;
      Entity var26 = var2;
      double var31 = var26.getX();
      double var29 = var10001;
      double var27 = var10000;
      double var7 = MathHelper.lerp(var27, var29, var31) - var5.x;
      var10000 = var6;
      var10001 = var2.lastRenderY;
      Entity var33 = var2;
      double var38 = var33.getY();
      double var36 = var10001;
      double var34 = var10000;
      double var9 = MathHelper.lerp(var34, var36, var38) - var5.y;
      var10000 = var6;
      var10001 = var2.lastRenderZ;
      Entity var40 = var2;
      double var45 = var40.getZ();
      double var43 = var10001;
      double var41 = var10000;
      double var11 = MathHelper.lerp(var41, var43, var45) - var5.z;
      MioType0042 var47 = this.m$$Y6f1AMGqy985oMMwzHO8m81sW5HFL33C0g9QR1ptYWq4TvrnrdvsZ5C2qluXkVOCjdDbW1hdaQcHolQU12pdwmxyvVLeA7RWc;
      Float var48 = (Float)var47.getValue();
      float var97 = var48;
      int var49 = 1120403456;
      float var13 = var97 / 100.0F;
      float var51 = var6;
      Entity var50 = var2;
      Vec3d var53 = var50.getLerpedPos(var51);
      Vec3d var52 = var5;
      var10000 = var52.distanceTo(var53);
      int var56 = -1811272067;
      Entity var55 = var2;
      ShaderModule var54 = this;
      float var14 = (float)(var10000 / var54.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var55, var56));
      if (var14 >= var13) {
         int var57 = 1065353216;
         float var105 = var14 - var13;
         int var58 = 1065353216;
         float var106 = var105 / (1.0F - var13);
         int var59 = 1065353216;
         float var62 = 1.0F;
         float var61 = 0.0F;
         float var60 = var106;
         var14 = 1.0F - MathHelper.clamp(var60, var61, var62);
      } else {
         int var63 = 1065353216;
         var14 = 1.0F;
      }

      var10000 = var14;
      long var64 = 4576918229304087675L;
      if (!(var10000 <= 0.01)) {
         int var67 = 139643750;
         byte var66 = -1;
         MioType1682.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var66, var67);
         MioType0910.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var14);
         MinecraftClient var68 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         EntityRenderManager var100 = var68.getEntityRenderDispatcher();
         float var71 = var6;
         Entity var70 = var2;
         EntityRenderManager var69 = var100;
         EntityRenderState var15 = var69.getAndUpdateRenderState(var70, var71);
         MinecraftClient var72 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         EntityRenderManager var101 = var72.getEntityRenderDispatcher();
         EntityRenderState var74 = var15;
         EntityRenderManager var73 = var101;
         EntityRenderer var16 = var73.getRenderer(var74);
         EntityRenderState var76 = var15;
         EntityRenderer var75 = var16;
         Vec3d var17 = var75.getPositionOffset(var76);
         MatrixStack var77 = var3;
         var77.push();
         var10001 = var7 + var17.x;
         double var10002 = var9 + var17.y;
         double var83 = var11 + var17.z;
         double var81 = var10002;
         double var79 = var10001;
         MatrixStack var78 = var3;
         var78.translate(var79, var81, var83);
         int var85 = 1176691011;
         MioType1786 var10003 = MioType1682.m$$0i5wkBBy4yJh6YAXZVXf2sOfRS9MivZPe6KYHRx6vxPsoyRW1npa0wEkmtm5BXkSdgDFCt7xLjZQe01KsRqNXXvVTAk3HyWRI(var85);
         CameraRenderState var90 = var4;
         MioType1786 var89 = var10003;
         MatrixStack var88 = var3;
         EntityRenderState var87 = var15;
         EntityRenderer var86 = var16;
         var86.render(var87, var88, (OrderedRenderCommandQueue)var89, var90);
         int var91 = 67852289;
         MioType1682.m$$xAIpKq2CGe0lthao1l5QDgMYrcu1p6oROgELnJf3O7AOrpBVMR436RiXjTSwO6wkb08ZCEEBzGpSB9DuWtzF3vE9WgfhRNyrs(var91);
         short var102 = 19565;
         MatrixStack var92 = var3;
         var92.pop();
         int var93 = 1065353216;
         MioType0910.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(1.0F);
      }
   }

   private float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ShaderModule.MioType1659 var1) {
      ShaderModule.MioType1659 var8 = var1;
      Entity var2 = var8.a();
      if (var2 != null) {
         NoRenderModule var9 = (NoRenderModule)NativeBridge.module(NoRenderModule.class);
         if (var9.isToggled()) {
            MioType0042 var10 = ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).m$$JtQXbj4BMMPeXL31D17mBzq4Bx2j1Q6Z504WjRXVTPGoTyaDOXSovmWEQQIkseOGtwiX8qr0kRUDTqB0DFpeGnVjEwvZ5u3j7;
            Boolean var11 = (Boolean)var10.getValue();
            if (var11) {
               ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var10000 = ((Entity)var12).getEntityPos();
               Entity var13 = var2;
               Vec3d var15 = var13.getEntityPos();
               Vec3d var14 = var10000;
               double var3 = var14.distanceTo(var15);
               Entity var16 = var2;
               float var5 = var16.getWidth();
               if (var3 <= var5 && var2 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
                  float var6 = (float)(var3 / var5);
                  MioType0042 var17 = ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).m$$hTpUMH655DlwbbYVqtho3wUqh49IMS6fyhdLEPlWCknr4MlpMGCCEnL5FweWNWlRqzZo7GtnRV4VaQC0wvmKDUjk7HsSK3zpB;
                  Integer var18 = (Integer)var17.getValue();
                  float var22 = var18.intValue();
                  int var19 = 1132396544;
                  float var7 = var22 / 255.0F;
                  int var20 = 1065353216;
                  return var7 + var6 * (1.0F - var7);
               }
            }
         }
      }

      int var21 = 1065353216;
      return 1.0F;
   }

   public Color m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(Color var1, int var2) {
      float var3 = this.m$$oAqwGUoR5pe7LEBxLp5q7m4bM97QFFP9FCatfbH9kVqJRvhKncIiZRAtZDUbxZDy1cpp5VpGtHurKxA44E3eWy6KYUhtHQxdq;
      if (MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE
         )
       {
         int var4 = (686929698 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
         var3 = Float.intBitsToFloat(var4);
      }

      Color var5 = var1;
      return MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, (int)(var3 * var5.getAlpha())
      );
   }

   public float m$$ICEhGP7kekwfbjeFiV9kr9Gkk3Mo7fQex4PKMTXIbs4a8aUvLJkKX8M4IqCCcEQXmg0RIrd7lucE84YRLPLAgnHDVoR3s1Nyo(int var1) {
      if (MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE
         )
       {
         MioType0042 var2 = this.m$$6QwYtr0NJxEZe2I10K7TJTIJWrpdiJXGxl8pT1j3NZUxvJshE7yslnZqc3VMmRQ1O22hXoSIBkxy9FXM4HM2zuSSSsKH5KGUa;
         Float var3 = (Float)var2.getValue();
         return var3;
      } else {
         MioType0042 var4 = this.m$$6QwYtr0NJxEZe2I10K7TJTIJWrpdiJXGxl8pT1j3NZUxvJshE7yslnZqc3VMmRQ1O22hXoSIBkxy9FXM4HM2zuSSSsKH5KGUa;
         Float var5 = (Float)var4.getValue();
         return var5 * this.m$$oAqwGUoR5pe7LEBxLp5q7m4bM97QFFP9FCatfbH9kVqJRvhKncIiZRAtZDUbxZDy1cpp5VpGtHurKxA44E3eWy6KYUhtHQxdq;
      }
   }

   public Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0042 var1, MioType0042 var2) {
      MioType0042 var3 = var1;
      Color var10001 = (Color)var3.getValue();
      MioType0042 var4 = var2;
      Color var7 = (Color)var4.getValue();
      Color var6 = var10001;
      ShaderModule var5 = this;
      return var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6, var7);
   }

   public Color m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Color var1, Color var2) {
      Color var8 = var1;
      int var10000 = var8.getRed();
      Color var9 = var1;
      int var10001 = var9.getGreen();
      Color var10 = var1;
      int var10002 = var10.getBlue();
      Object var14 = null;
      int var13 = var10002;
      int var12 = var10001;
      int var11 = var10000;
      float[] var3 = Color.RGBtoHSB(var11, var12, var13, (float[])var14);
      Color var15 = var2;
      var10000 = var15.getRed();
      Color var16 = var2;
      var10001 = var16.getGreen();
      Color var17 = var2;
      var10002 = var17.getBlue();
      Object var21 = null;
      int var20 = var10002;
      int var19 = var10001;
      int var18 = var10000;
      float[] var4 = Color.RGBtoHSB(var18, var19, var20, (float[])var21);
      float var5 = var4[0] - var3[0];
      int var22 = 1056964608;
      if (var5 > 0.5F) {
         float var52 = var3[0];
         int var23 = 1065353216;
         var3[0] = var52 + 1.0F;
      } else {
         int var24 = -1090519040;
         if (var5 < -0.5F) {
            float var53 = var4[0];
            int var25 = 1065353216;
            var4[0] = var53 + 1.0F;
         }
      }

      float[] var44 = new float[3];
      float var10003 = var3[0];
      int var26 = 1056964608;
      var10003 *= 0.5F;
      float var10004 = var4[0];
      int var27 = 1056964608;
      var44[0] = var10003 + var10004 * 0.5F;
      var10003 = var3[1];
      int var28 = 1056964608;
      var10003 *= 0.5F;
      var10004 = var4[1];
      int var29 = 1056964608;
      var44[1] = var10003 + var10004 * 0.5F;
      var10003 = var3[2];
      int var30 = 1056964608;
      var10003 *= 0.5F;
      var10004 = var4[2];
      int var31 = 1056964608;
      var44[2] = var10003 + var10004 * 0.5F;
      float[] var6 = var44;
      float var54 = var6[0];
      int var32 = 1065353216;
      float var55 = var54 + 1.0F;
      int var33 = 1065353216;
      var6[0] = var55 % 1.0F;
      float var45 = var6[0];
      float var47 = var6[1];
      float var36 = var6[2];
      float var35 = var47;
      float var34 = var45;
      Color var7 = Color.getHSBColor(var34, var35, var36);
      Color var37 = var1;
      float var48 = var37.getAlpha();
      int var38 = 1132396544;
      float var49 = var48 / 255.0F;
      int var39 = 1056964608;
      float var50 = var49 * 0.5F;
      Color var40 = var2;
      float var56 = var40.getAlpha();
      int var41 = 1132396544;
      float var57 = var56 / 255.0F;
      int var42 = 1056964608;
      return MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var50 + var57 * 0.5F);
   }

   public boolean m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(Entity var1, int var2) {
      boolean var40;
      label124: {
         int var8 = (-1811206532 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 0;
         Entity var7 = var1;
         ShaderModule var6 = this;
         float var3 = var6.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var7, var8);
         Entity var9 = var1;
         Box var10000 = var9.getBoundingBox();
         int var11 = ((-1797404544 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-1797404544 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 1579401586;
         Box var10 = var10000;
         if (MioType0626.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var10, var11)) {
            Entity var13 = var1;
            ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!(((Entity)var12).distanceTo(var13) > var3)) {
               var40 = false;
               break label124;
            }
         }

         var40 = true;
      }

      boolean var4 = var40;
      if (var1 instanceof PlayerEntity var5) {
         PlayerEntity var14 = var5;
         if (((LivingEntity)var14).isDead()) {
            return false;
         }
      }

      if (var4) {
         return false;
      }

      Entity var15 = var1;
      if (MioType0869.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var15)) {
         return false;
      }

      label115: {
         GameRenderer var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var17 = var16.getCamera();
         if (!var17.isThirdPerson()) {
            FreecamModule var18 = (FreecamModule)NativeBridge.module(FreecamModule.class);
            if (!var18.isToggled()) {
               var40 = false;
               break label115;
            }
         }

         var40 = true;
      }

      boolean var39 = var40;
      if (var1 instanceof PlayerEntity) {
         if (var39) {
            MioType0042 var19 = this.m$$sTpfofEyudUyNqht9wpgxtMa03aLwQrwiznEw1y9Piwd0faJ4xU7w6iioBprcuTiJXX6RAE2eQgkajm8Ab7YeiY2X7acXik8e;
            Boolean var20 = (Boolean)var19.getValue();
            if (var20 && var1 == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
               MioType0042 var21 = this.m$$9sf58heevFyVnFaNgh1ukeHhEdnoyNRutcoJlutRxWFeBzY5PAi3agEhU4adZ0Zaf5jEyTJFVvFigZy5LpwSxxjS4BezXgXfn;
               Boolean var22 = (Boolean)var21.getValue();
               return var22;
            }
         }

         MioType0042 var23 = this.m$$9sf58heevFyVnFaNgh1ukeHhEdnoyNRutcoJlutRxWFeBzY5PAi3agEhU4adZ0Zaf5jEyTJFVvFigZy5LpwSxxjS4BezXgXfn;
         Boolean var24 = (Boolean)var23.getValue();
         return var24 && var1 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      } else {
         if (var1 instanceof ItemEntity) {
            MioType0042 var25 = this.m$$pLOuhRMRrctzpqyOpqIg6FHTOo6cyo1jKJRp1iTRmgJEOvMNsrw3b1ts1NETyUTKUvl2EksskJ5gTRIY4nCltQPQkQtIiJeWu;
            Boolean var26 = (Boolean)var25.getValue();
            if (var26) {
               return true;
            }
         }

         if (var1 instanceof ExperienceBottleEntity) {
            MioType0042 var27 = this.m$$mzxwzqxPsskcPAu0hkkulga7cvtDC5v4CJ66QcaSEsspxFBax8I0d3EnMeEwffq5ukwZTl5iR1qUL84zXg7uqHwMeIKFTUYwk;
            Boolean var28 = (Boolean)var27.getValue();
            if (var28) {
               return true;
            }
         }

         if (var1 instanceof PassiveEntity || var1 instanceof FishEntity || var1 instanceof SquidEntity) {
            MioType0042 var29 = this.m$$0BJJdpPxx0USmi7mTL2EBPDRp3X6NUhh5rH9POEMghNU2HKC0BybBXoAA3KEUMvJc4Au6CrmCvoqnSnkqugZ3kPAbR2hozUhu;
            Boolean var30 = (Boolean)var29.getValue();
            if (var30) {
               return true;
            }
         }

         if (var1 instanceof Monster) {
            MioType0042 var31 = this.m$$1SkQQoz2xkzJV6XYMeJpMTMgw4VfWnaN4U1fyfTt4KJ1tjZ9ruh70sFtl6CMwV3WxfWXVuL1tSRDpVeBe9IEE0FhfYjqGamzZ;
            Boolean var32 = (Boolean)var31.getValue();
            if (var32) {
               return true;
            }
         }

         if (var1 instanceof EnderPearlEntity) {
            MioType0042 var33 = this.m$$72qYiurjhl42FcUYpIlwW5VXikPSjwflR4XScXEx6X6UQ0RSgPloOlMghaXoRMjmzOr4z0Fvg4murOOUjW6hCHPy8Ten1TKSO;
            Boolean var34 = (Boolean)var33.getValue();
            if (var34) {
               return true;
            }
         }

         if (var1 instanceof EndCrystalEntity) {
            MioType0042 var35 = this.m$$Hxs6qthzFWmFHafra8nYNFDKwKPuxp26AkzUvBBjVI0dRPR5giBDjg9AUqjHXa9iSQwIobeC6q9pppQ1IsNwnZE6EFeNGmcsI;
            Boolean var36 = (Boolean)var35.getValue();
            if (var36) {
               return true;
            }
         }

         if (var1 instanceof AbstractMinecartEntity) {
            MioType0042 var37 = this.m$$JGhUrC9s7BkSqyeowHh8Y4YNPnB6nmChSed9Q8BXCZi8OJLnDv5EH9GaYqC25k2Ffgu7Pz1k7wGGcN3QpMCWFq931PXkGSFjJ;
            Boolean var38 = (Boolean)var37.getValue();
            if (var38) {
               return true;
            }
         }

         return false;
      }
   }

   private float m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(Entity var1, int var2) {
      if (var1 instanceof EndCrystalEntity) {
         MioType0042 var3 = this.m$$jX2mqH5ibNtOLWuZlpZz2Sb6FuEFfzjL7zM2nF2NpHsiqaCagcnohzZsKTYXYCPanX6IHpT1z3z0JVt9EXe1QnZZAEdV68u5Z;
         Integer var4 = (Integer)var3.getValue();
         return var4.intValue();
      } else if (var1 instanceof ItemEntity) {
         MioType0042 var5 = this.m$$jjNjjOZ2sh3aTZwSfeYpmRWWLLTNqHuuQFcLlCXEnxW6IbnaZFk4YzLpYkabEY6bXQ71MwZYg8RGwMw0mNOcCYlBPOUNcHuJf;
         Integer var6 = (Integer)var5.getValue();
         return var6.intValue();
      } else {
         MioType0042 var7 = this.m$$ve3mVJrJ2NRMWndHG7OCREwzGg3yPqdeWDlXizg9DfgiruEPlWWKnNdzdFgh8zn4L2L9yhuas0nqwbZnA5OwJMxUuEiO2jwnk;
         Integer var8 = (Integer)var7.getValue();
         return var8.intValue();
      }
   }

   public boolean m$$mUiDID5frVj72WFjAxvYrkwyBvC2MXcKkg2zuBivRZYZOIGquEUwGyNj4TrFFmzn6eyaXBo99DHUGzznHttW0t2A0zfRT3alW(int var1) {
      if (MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE
         )
       {
         MioType0042 var2 = this.m$$6gbGgmO9lejBZzSeklHuvjeyUPiJKdgm41hA2wA6h0K3VZg4sEu792xH1E0UAZplAjOb7Nk9oYwNFljDeVAEckY6szdWMdLDQ;
         Boolean var3 = (Boolean)var2.getValue();
         if (!var3) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$ARDdcpB3Su0vIOTx4kD1zlh5Bw2MTRJRNHtq0R3YuK7M4y3loQ8lLJDtQUROd7TtMXy5H8eRPuEMZlvgjY4XrR20fx3Zb6BT6(int var1) {
      if (MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE
         )
       {
         MioType0042 var2 = this.m$$il92jzD493WWiofCY96LQ0beK94d2vXrZJ8P20618jyN0nPrTyp9ytUGZza24jNofftYd0yaLtYRr7s2Bz09JI8B2ikALQZvD;
         Boolean var3 = (Boolean)var2.getValue();
         if (!var3) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$7UjfoAeGij8xZBHJwFBXW9f9D7GzglZCfa2hNQxfwzwyd6WTu7zgOGa9wJXKQWd9BhNKhLUm2e9pIuoHATQJaeWE4HBWLLKQa(int var1) {
      ShaderModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$qJd7Ixgl54DUuHyE30GmbpHLy7oadLE6DbkfTqf4KtNlQmcOsQiiBsKutekCMxCF2P2DzYykWdx5pboqmUTgWwfUr4z9simRY;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00a2!\u00fb\u0082\u0002\u00b3\bT\u0089Ia0\u00a5\u0019",
         "\r\u00ed\u00be4\u0001\u00a8\u00e6~5b\u00d1\u00f1#\u00113\u0090\u00151!\u00deh\u00a7\f\u00dc\u001b!q",
         ";+\u00a9=\u0011*\b\u00f8\u00f1\u0095b\u00a9\u00e1",
         "\u00c1\u00e6\u0097z\u008f\u00ac\u00b9\u00b7\u00bf&\u00aa\u00b8q\u008a\u0019",
         "\u00c0 @\u0005 :",
         "#\u00df\u008d\u001c",
         "\u00b7\u009a\u00a4\u001c\u00b6\u00ff@\u00e0\u0088j;\u008b",
         "+\u001dJ\u008a\u0099\u00f6[\f\u00dc\u0012\u0014c",
         "\u00d6\u00be\u00df@`\u00a9z\u001f\u0089",
         "\u00fd\u0095\u0090\u009b\u00c2\u00dd,Y\u00ad"
      };
      e = var0;
      String[] var1 = new String[10];
      f = var1;
      long[] var2 = new long[]{
         3228365022809902109L,
         -1217380413809448666L,
         5537492029172574105L,
         8065536047178064433L,
         4267059224015627371L,
         -321639430837674729L,
         -1317966347309060366L,
         -2189041575289098651L,
         1945002522239524014L,
         2481623766432122579L,
         -2315263739966336517L,
         -4769356727350442129L,
         437012319729925775L,
         -6030190786980561863L,
         -183442798846270248L,
         814424235390363894L,
         5293387720745839060L,
         43499003985394484L,
         3754692137736864006L,
         -4734120949528832418L,
         6279699169239827774L,
         -6930923384954353859L,
         2107175024777042253L,
         5105843101389756866L,
         -3779844974164640669L,
         -4936720021859634413L,
         -8644660213166509987L,
         -7686411550627886484L,
         -5262261449151235155L,
         8925188589216568067L,
         3516580709179295981L,
         2331542189766605175L,
         -5870159237753203263L,
         -1194522450738463042L,
         6870633947233228640L,
         2359298196702093185L,
         8911415776747579019L,
         3895885229849266993L,
         3515986982187456158L,
         -3503651469512901363L,
         8076005214863544823L,
         8414331145260408886L,
         8234149693910533143L,
         8756795413895131663L,
         6678507700352477520L,
         -5998705399795664051L,
         3912386077753073958L,
         -6438280153240940431L,
         -3947803685160684279L,
         5259183874117635014L,
         1673637996667109358L,
         5613367357118537005L,
         -3661052608073686090L,
         9102911120514934900L,
         4710915577781236668L,
         -6511743072024175522L,
         -4746028272599457856L,
         2145883950158381850L,
         6021874249240161523L,
         8549479424737292903L,
         8767401516791734838L,
         1405411128168321300L,
         2480188097082144391L,
         -6157799309461881578L,
         6188790845827322341L,
         -1541427279071519794L,
         -4423441197442433221L,
         -5401062979061151778L,
         -339941266183417935L,
         7177531824478147805L,
         -1046853247568617918L,
         3457624997433820910L,
         6633756238698123211L,
         -9035835610775592907L,
         -2688474255780358811L,
         -7121675855806952537L,
         -6719697915441988378L,
         3189988947964943125L,
         -8478962827570836032L,
         8968165652001037380L,
         -3708593357763188420L,
         101516087670066551L,
         -2587798077552572842L,
         6369770954870788407L,
         2601201674797245832L,
         -6682935182609981013L,
         7581707949802882138L,
         -106908481757152268L,
         -8794775086614249319L,
         -2447206460200387627L,
         -3787812535641748613L,
         -1399756740831007343L,
         3115236954308116001L,
         -2772096788840513407L,
         -4217336576493576297L,
         956292372212069574L,
         -4680087783758774541L,
         -2593014270698342816L,
         -1836377027344184404L,
         -8464881344790723885L,
         2286353976786211876L,
         -2492575368659823406L,
         -4541844898239318586L,
         2198080270155835634L,
         5645145343563120114L,
         -8493663507863583725L
      };
      g = var2;
      Integer[] var3 = new Integer[106];
      h = var3;
      long[] var4 = new long[]{
         6979046399063372614L,
         7061844473005028136L,
         2802084685974168729L,
         1821016015145940459L,
         -1186285471083317114L,
         8837886789508378733L,
         -8865106174298845033L,
         8059131669215947941L,
         5089914783276248991L,
         -781902585001801876L,
         2401674986882184016L,
         711344235540369174L,
         5533278152434227402L,
         1654305586602361247L,
         2804036735270505921L,
         8118439514478309406L,
         -7571569148563793202L,
         4427600891342782930L,
         3027810237958853260L,
         6179590713947525985L,
         436222486762314629L,
         6604736440033134826L
      };
      i = var4;
      Long[] var5 = new Long[22];
      j = var5;
      Object[] var6 = new Object[]{
         "ah!2ZHjg0}=J\u007fl06\u0006",
         int.class,
         "_\"\u001bRS1Q+\\ZT*\u001c*\u0011\u001b\n\t|\u001dAe\t?w-\fH\tg\u0000u]Tv$X7aql1\u0001\u0002}xr.@ FqI7K\ny\\S\u0013h7^J`0\n/\u0005L\u000e6v+\u0007n[\u000bF\u0013s\u000b{5}$QO|lh\u0014mzb\u000e{\u001f\fys\u0015}\u007f\u0003XK&_(Rv^",
         "fZ\u0019<J~mU\bs+pf^\f)",
         "}S\u000f,\u0005\u0019yN\u000f=\u0018\u0019:A@*\u001f\u0005`NMw\u0004\u0012~BB-\u0018^[EK<\b\u0004UUS8\u0012<}TU",
         ",P(\u0005+\u00112X2Jc\u0011(R*\rj\nhr1\nv\u0011+T,",
         void.class,
         "\u0006\u0001LGnv\b\b\u000bOimE\tF\u000epq-0Z~Cm\f\u00058K2{\n0*s`m;\\,NNM,W%rtK;):\u0019ws>]\u0013\u0013Fi^\u0003 |K@#\u00156\u001a_m#VZ\u0012Q]\u001e]/YWx\u0000\\TE?I;1\u001a`4v\u001f'5i3/[!\rM3V[#\u0018Dh",
         "u<??\u0006t{5x7\u0001o645v\u0016/Q<f\u001f-hr\u001dR\u00119Ui#%<$R\\=Z\u0006_hv\u0001)+\u0005zQ\u001e&\u001b\u001bHH-F\u0015<\"/!b\u0016;/R\u0001Ec8\"{\u001f(=\u0017]tkk\";(l\u0017H!;\\s\nT+'X+=E\u0013\tS]\u001c&k\u0001-T?W+[",
         "%]FSj\u0016+T\u0001[m\rfUL\u001au\t&[\u0005\u000fe3)p0]s\u0011>]%WT:<],rv;\u0018N\ril:\u0005A)OD\u000f\u001fA\u0004dGN,h\u000e\u000f5A\u0011{#[R-;y\u001bJE\u0000\"L\u001dMV\u0003'\u007f2J{?\u001en!\u000eH4:L:lF\u001e!|*LDO\u0000NQoz",
         "p9tLRj~03DUq31~\u0005SGDi\u0002m]}e=\fBskd?0\u0010}Pt\u001f=SPSNl\u000f\u0019L3G:\u0000j_0g*?MRQy2+VYIi\u00059[X1S4\u001d\u0015\rCZ\u0013ciJ|H8\u0014jBmg8\u001dQWS-\u000bbN_vL\u000f\u0013ty4M\u0019lBR",
         "Nu&LL\u0017Ez7\u0003 \u0014Kx5L\f",
         boolean.class,
         "\u0016\u0007Dsa#\u0018\u000e\u0003{f8U\u000fN:I\u001cHS(X`.)Z$[8/\u00155\u0013vf\u007f\u000e[\u001eR_/7\u000e\bLl N\n!(r\u0002\u0015\u000e\u000ef<\u00188\r\bl=z0\r\u0012zf'3/$Lf9CW\u001byBy\u0018)]N=|\n1]TK<C#\u0005_Z?#\u0016\u0007]mxL\u000eRHP",
         "h!S@LKh!D\u001c@DrjD\u0002@Qu\u001b\u0016\\\u0018\u0015",
         double.class,
         "S\u001ci_>\u0015S\u001c~\u00032\u001aIW~\u001d2\u000fN&.@c",
         "[\u007fzqu.[\u007fm-y!A4m3y4FE6f ",
         float.class,
         "\u0012\u0011yv8H\u0012\u0011n*4G\bZn44R\u000f+?lf",
         "Rv7zb0Yy&5\n0Wv5",
         "\u0015/\u001d\n5]\u0015/\nV9R\u000fd\nH9G\b\u0015^\u0011o",
         "8%]vb\u00148%J*n\u001b\"nJ4n\u000e%\u001f\u0018i9Hn",
         "$\u000fR}^H$\u000fE!RG>DE?RR95\u001ej\u0004",
         "\u0018\u0017^6;\u001e\u0018\u0017Ij7\u0011\u0002\\It7\u0004\u0005-\u001b(fFA",
         "F\u0005\u0000\u0006?9F\u0005\u0017Z36\\N\u0017D3#[?@\u001djg",
         "3m\u001e\u001cDf3m\t@Hi)&\t^H|.W[\u0003\u001f:d",
         "\u0010_s1q2\u0010_dm}=\n\u0014ds}(\re6-,lK",
         "YZgE-]YZp\u0019!RC\u0011p\u0007!GD` ^s\u0006",
         "]\u0017\u001dm\u0013u]\u0017\n1\u001fzG\\\n/\u001fo@-]rF(",
         "r\u001d4[,:|\u0014sS+!1\u0015>\u0012?8qOT\u0002$\u0007'\f\u007fC\f\u0013W-pu'\r(\"Sp\u0011bF.*w2\u001dr\u0019`^\u000f\u0006Y((q1gu<wO\u0013a{\u0011|Yu/V\u0017~~7\u001d-\u001a,S\u0016\u0018G\rj{\u000e%&\u0012iR\u0010<w1v\u0005!ep\u001b-F1=w=^Xu",
         "\u000by$]\u0000G\u0000v5\u0012jD\u0014z>Y",
         long.class,
         "L\u007f*WINBvm_NU\u000fw \u001eebV_aVk\u0017nwA\tLfN~U\\n\u0019\u0017]`QYpS-sN\u0015OCillido|b}bnc-qPbny^cPArR{P}avdmm\u0002mhpxo{j\u0016\u0013}ll\u0016xUJNVGG\u0015O3wlDu#Awa",
         "f\u0016-h]6d\bd\u0017B8}\u00018(^6g\u0002",
         "b\u000b\r\u0010N=k\u0005\u000eY\r0m\u0005\u001a[\u00106/\u0006\u0015XE7s\u0017NyS'C\u0011\u0006XF R\b\t]F",
         "rp\u001f\u000eU\u0001{~\u001cG\u0016\f}~\bE\u000b\n?l\u000bSL\u000b|l\\r]\u0000uz\u0000sA\u001dez\u001f",
         "^C\u000f]Nx\\]F>EcCX\u0010GB",
         "[\u0018\u001bUL Y\u0006R*S.@\u000f\u000e\u0015O Z\f\u001f",
         "&H*g\u0004\u001c&H=;\b\u0013<\u0003=%\b\u0006;royZC~",
         "8r@w\u0019L8rW+\u0015C\"9W5\u0015V%H\u0005jD\u001c",
         ".|b\u000b\tC3i:)HN+o",
         "$\u0011\\;\u0018\\$\u0011Kg\u0014S>ZKy\u0014F9+\u0011\"B\f",
         ")M3N\u0005\u0019)M$\u0012\t\u00163\u0006$\f\t\u00034wvQZG~",
         "b\u0019JQ{xb\u0019]\rwwxR]\u0013wb\u007f#\u000fO\" ",
         "h \u0012\\+\u0015h \u0005\u0000'\u001ark\u0005\u001e'\u000fu\u001aQFp",
         "\u0003\u0017\u0012\f$\u0013\r\u001eU\u0004#\b@\u001f\u0018E;\f\u0000\u0011QP+6\u000f:d\u0002=\u0014\u0018\u0017q\b\u001a?\u001a\u0017x-8>>\u0004Y6\"?#\u000b}\u0010\n\n9\u000bP;\tK\n\"ZP{D71w\u0004\u001c(\u001d3O\u0015\u000b\u0005\u0004\u0006I\u0012\u0018\u0006\u00015f\u00155:8$uQ\u00061\u001c\u0006n3\b\u001b\u00076~\u0013\nJ&\u0004\u000504X\u0003V\u0018\u00134\u0013\u001a6l,76>\u0000i/\u001bN[#n\u0016,*\u0017#X\u0016\u0004+\t\u0010X5\u0007\nZ\u0016~\b\f>6\u0001TR\u0014\f\r\u0015z\u0006!\b\u00188T\f<I\u001c<HT~\t\\\u0006lS\u001a\f+\u0002OS\n0\u001d\u0010H\f(\u001a,>]4\u007f17G\u000b\u0004>\u0019\b\u000by;",
         "\u001cp'>^'\u0002x=q9&\u0013c0+\u001f ",
         "r.*\u0012Hfy!;]5~j&2\u0014",
         "Y\t ^G|R\u00061\u0011;e]\u00067]\u0005u",
         "y\biyH\u0012r\u0007x6/\nv\u001b~z\n\u001b",
         "&jARbh&jV\u000eng<!V\u0010nr;P\u0007K9",
         "0_\u0018K/(9Q\u001b\u0002l%?Q\u000f\u0000q#}D\u0010\u001d62!U\u0006K\u00057&d\u0010\u001d62!U#\f'0",
         "\u0018;~\u00027\\\u00063dMZF\u001f*i\u0011x]\u001d(",
         "\u001f\u007fv34!\u0011v1;3:\\w|z+>\u001cy5o;\u0004\u0013R\u0000=-&\u0004\u007f\u00157\n\r\u0006\u007f\u001c\u0012(\f\"l=\t2\r?c\u0019/\u001a8%c4\u0004\u0019y\u0016J>okv+Y\u0013;\f\u001a\u0001[+*\u001b7\u0018n--\b4\u001d]\u0002*%\b$L\u0011n\u0016\u0003\u0000n\n\f\u0018)\u001b^\u001a,\u001ax:la\u000f$j\u001f>|&h\u001f:.\u0014m5 \u0017ca/8\u001f\u0015N*4\n\u0001\u000b~\u0012\u0010\u001699Y\b\u0014\u0014)'c`\u000e\u0014\u0000:^(4l\u0017>*\ni\f7 s,\u001b\u0007/@C)\u0013\u000ew8Nkf1~\u001bw,j+<\u001f(j\u001a1\u0001\u0010N!g3\u000f&Oi4.+F^\u001f-",
         "H]GnnZH]P2bUR\u0016P,b@Ug\u0005s;",
         "X~\u0003X\u0001]Fv\u0019\u0017I]\\|\u0001P@F\u001cY\u0000WL\\[p\u001b",
         "ny\u0015| <`pRt''-q\u001f5~\u001cp~Tv;\u0003mKH^\u0000\u001aD+Pe\u00035o+LW\u00134onyB3\u0006JXVf\u0011\tw-BR;\u00174T\f^/+gpJ_\"\u0004akb[z24KJ\u007f/\u0014HKbz\u001e\u0000E%a|.\u0017d-lk~\u0007kpuk85tZ\na\b",
         "]\t}\u0017\u0013>C\u0001gX[>Y\u000b\u007f\u001fR%\u0019;~\u0006M'^\ry",
         "wX\b~NFiP\u00121\u0013Go\\\u001frN`iK\u001b~\r",
         "2\\4}r>,T.2\u0013;,T-r='",
         "[pO\t}KExUF5K_rM\u0001<P\u001fAK\r7WRpM\r",
         "%\u0002\tO`v+\u000bNGgmf\n\u0003\u0006YM\u0002VIA>c\u0002\bU@;T=\u001dT[xh*\u000b\u0015\u00140T\u000f2ck\\H\u001a ckA[zU\u0016hPH{\u0004\u001f\u001a_z<\u0006~O\u007f]!2\u0010f8*\r\u0001Q\u0016@-q\tE\u001b\u007f \u000bRbRMC|Sb{\\L1-t\u0010@M~1_U[",
         "m1",
         ";\u0003",
         "B\u000e)<\u0001-B\u000e>`\r\"XE>~\r7_4l$Ys",
         "\u0007tU8G \u0007tBdK/\u001d?BzK:\u001aN\u0013%\u0012",
         "x'g$2dv. ,5\u007f;/mm\u0016>o\u0004\u0001\u001ekYB\r>/\u001fG{wp \u0014LZv\u000b\u0010#^Vu'-\u00148mw9.?l,/\r\u0001\u0016O}!\u000b8\u000b9],:8!mp\u0017}!lAW5\u001e/3Q&#\u0006{\u000fH !(\n\u001efX7\r\n\u00152\u007f,\u0001%-BD\n\u001f\"\u001e",
         "Cye\u0018\u0001OMp\"\u0010\u0006T\u0000qoQ=y\u001e}.#\u0000LkD\u0001\u0005#G@p\u000f='BcP\u000f;8Ew.\u0002\u0000)jjM\r6\u0019BTr}\r,B\u0017)\u0011M\u0001U}q=L\u001aGGt\u000eB>j\u007f(\u0000G[nKr=1>xhk;7\u0003\u0015\u0017V10PcLu}\u0010XCDSy\u0019\"",
         "?]d\u0005\u000fG9\u0012g\u000f3\u001e;\u001c8Y_,l[c\u0004\n{?\u00007P\u000b\u001em\u001d9Z3",
         "F\u0001\u001c\u001f[u@\bU}\u0004)V3E\u0019\u0018\"*T\u0013G\u001er\u0015\u0007L\r\u0007O",
         "\u00020k)\u001d\u0016\bj==v\u001c\u0005.d\"\u001a.Vk5{Hy\u00144{~JB\u0006>g,v",
         "O\u00001 &\\\t\u001cb/\u0017Z\\\u001e>8{h\u000eYgo&?]\u0003;$g\u0005J\u0000a4\u0017",
         "6\u0000\\\u0006\t`0O_\f592A\u0000ZY\u000bb\rX\u00005l-AYS^1&\fZ=",
         "45As\u0019\u0004wmYcr[!{\\|5Ok;PH }0\nn\u007fI\u0003OnMc\u0017A4-\fh,q=2QFO{smbB0t_\u001b|_Jz\\\tw$\u001c\u0004sn\fq+P`h\u0007r Xdoq#=yj/CTKlT/aa\u0019s@jru\u0003\\m3@i2EH\u0010\u0002\u0018\u0002Sa.N'LUb5<!M\u0004vj\u0003r\u0012NoW\u0000rKE0=PiL@\r",
         "\f%s\u0018F\u007f\u0006qjP${\u0011mdj\u001ep\u0017 q\u001aK~\u0010l\u0018",
         "x_ jFCx\u0012>?\u0019s$\u0003;5D\u001f\u0016Tvh\u001bOA^5)\u001a\u001d*\u0003>d\u0019s",
         "$HMz\u0016{.\u0012\u001bn}q#VBq\u0011Cw\u0017\u001c/}~1CX'\u001c)t\u0015@\u0016",
         "\fBJ\"L\u0007\u0006\u0018\u001c6'\r\u000b\\E)K?_\u001d\u001bv'\u0001[\u001c\u001er\u001b\u0007\u0014\u001f\u0014N",
         "aq@\u001b\u0003\bsqQ\u000emRj5a\u0017\u0011HP.e\u0012\nZpI\u0012IWH1vA\u0016\u001dQ\f%\u0013\r\\SjtU\u0014\u00003",
         "\u0000d\u001ah7.\u0015}\rlO:\u0000a\u00037#\bR'Riu_\u0003g\u0006j#3\fxR=O",
         "Q\u0018tV|OH\u00182\u0014\u0010UB\\n\f|g\u0013\u001d6U\u0010\t\u0010\u001auV/ZOPlk",
         "X;/7\u00051\u0001jo;{\rz#\u0000\u0018\u001a4Q8l\u0013Ff@\u001b\u000e\rD\u0006g<52\u001eg\u0003\u001b6;\ngg\u001bk)2\u0004O\u0005\u0001t\u0004\u0006w\u00168\"\u0006;|e;u52p<\u001e37%g4\f\u0015#$a\u000b`\u0003?:~d33\t1\u0002\u00186\u0014+\u0019Pb\u0000\u0012;4t\u001c!p;/^\u0017\u0011I\u001e=\u0005!48J0O8QpDeEfn#\u001b/\\[",
         "&;\r\u001c~Y0)\bWG]06 W*_;JV\u0012}I`u\u0005M7P]",
         "1\u0000RUl=w\u001c\u0001Z];\"\u001e]M1\tr]\u0006\u001b]7r^\u0006\u0016a1=]\f*1f4S]L` -\u000f=",
         "1\u007fd\t\u000eN3xl\u0017>V?).\u001eBP9D$OUE!&.\u001bL\rC",
         ";vw\u0012j\u00041,!\u0006\u0001\u000e<hx\u0019m<k.&N:k/,bCm\u00146,$\u0001\u0001",
         ")f\\vf/?tY=_+?k~\u001c\u0015\u000f5sY=_(jl\u000f'9y,uSG3|)&^!b:0z>+g?cwXz!&?\u0017E6=uk|S$8>R",
         "A\u001e\b2PaG\u001f\b5*>P^\u0011=\u0017`9,\tan\u0000B; 9\u0016\t\f/\u0001 \u0015=5\u0002)6a`<\u0019\u001f:Rb%#V\u0018u<,\u001f/\u0001\u001a\u0019E\"(\u0018j\u0010\u00194\r6\u0017'\u001c\u001cP0K\t\u00044Saz\u001f211jZ\u000b\u0005/!\u001eN'\u00023\t%I\u00022<*+j\n;3\u0014[\u0013dF\tPd@;\f\u0010mb\u0015a\u0007OR1J+\u001erQ1\u0013 A\u0018\u0001*\u0014%|",
         "jiL\\5v,`\u000e\u000bNf=hs\f#dlm\u0003Y-c \u0004CD26?o\u001eO\u007f5Q",
         "w+7w`\u001c~.4a?r+nbZ!*'\u000f\u0000J\u0010M*,*P*0#.7;/7\b\u0004\u0012z70 \u0007-i\u0010\u0017s'\rlhMq\u0006\bFn(\u007f\r\u007fO\b(\b\u001fsz<+w\u0001\u0013u>>r\u00182H\u000e>?\"\u0016t\u0011K$\u0018\u00113\u001a15\t(4.\u001b>\"-a#\u0015\u0007\u0004,pQK\u007f8)n4\u001f~s>tQKqx57n\u0018.2,\na\u00002{ a<\u000b\u007fxN",
         "k\u00101l\u0013.y\u001a->/pz\n.0CB)Npl\u0010\u0015'\u00042nA~z\u000f\u007fm/y/\r\u007f7I(i\u0014#W",
         "c3\u0010\u001cJL%:RK1^<3F\f1\t2gTK[Y)`Qv",
         "(;,%K\u001a>))nr\u001e>6\u0004p\u000f\u001cSsq.\tLl .d\u0010q",
         "Fy@ ;]\u0005!X0P\b\u0012gc\"4\u001a\u0012\u001b\u0007&;Z\u0016kR(<\u0016\u007f",
         "'9\u0005\bB8{8\\\t+a*&\u0006\u000eGS}`WQ\u001a\u0004{0_\u0012\u0016n++X\u0017+",
         "D\f\u0000u\u0007WO\u0002F+v@FN\u0019u\u001ar\u0011\t@,G%DW\u0006.\u0010KH\t\u001avvIJW\u0002bL^I\r\u0012\u0012",
         "\u001bnilW/\u001doik-p\n.o9}TTPs8azWCcUKSgD7ig\u007fBOCAB.[gBzfdDk2B\u0011XzRm;\u001dy\u001d{mX\u0012yLEUlCdhBVK\u0010g\u001aYW{\u0012Zh]PEBIc=1CcgA~4_]WT[hXng\u001cCo\u0005\u0010eV;7`RkHc\f",
         "*\u0010\u0006V\u0002\t=\u0013\\FrV+\r\u0003J\u001ed\u007fIY\u0017r_'\u0014\u0018]HH$N\b-\u001bS)\u001f[HIN'\u0015c",
         "L:AD\u000eEY\"\u0007\u0002`Z\u001eiDP^f{\u001e\u0001b>\u0007K\u0018\\C\u0000Ro,[N_nU/\u0005n\u000brx'ap\u0019\u007fl\u001bc`=\u0007c\nQ\u00028a}7`}\u001fEn:]r\u0004yv\u0003\u000ea+mh\u001a\u0002A\u001c{h{Va$F@%N\u007f\u001fC\u0002\u0006AB%\u0003\u000e'\u0007q\u0000\u0000\u0002.f<\t\u0002\u000e~\u0003\u0000\u000fM\rt?",
         "/d\u0014:\u0013\u001a<m]3zO>dG6\u0002}-hF&\u0011Y6hB\u000e\u0013Y-nTKFOnt\u0019!\u0016Tiq$",
         "LN\u001af!1R^Vd\\8\\\\\u000b80\n\u000e\u0019Sna]\b\u001fQ$ab[@\u001b=\\d\u000e\u001a\u0010bc7QP\t_0eJ\u0011\u000b9a#SMk80$\rP\n  b\u000f ",
         "UX(gM1\u001a_rx0.JC#\u007f\\\u001c\u0018\u0006}#\u0001K\u001e\u0007,%P$\u001dC3fMK",
         "!\u0007#7\n*~\u001b.uz).\u001d-l\u0016\u001bz_q0DL*\u0001\"eB)x\u001c,oz%#\u000e#3\u001fw>\u0000)\u000b\u0013,,\u000funA1\"\u0005Mb\u001a#-Y(0\u0007-'a",
         "0\u0018V7Y%\"\u0018G\"7p9GT&iw9]PZ[&&\u0011]<\n`?M=",
         "4\u001a\u001e9\u001d\u0018wB\u0006)vG!T?\u0012'I_E\u0005\u000e\u0010Cm\u001b\n2\u0017_C):7:XQ\u0016_?\u000b\u0018A3:.:Du\u0011\u001b-?ib=\u001ai\u0017^p*[/O]f*R\r\u0013gF)!j-^2\u0005\u0002\r\u001cOJ#\u0012\u000b&{W\u001d%9\u0015pv=\u0004\u000b\nyc\u0006\u0018mIdG\u0019&R\u0006Oa\u0001\u0011mHIb\u001ackIF}A\fm\u000fR=\nck\u0014_f\u0013Y(LGvx",
         "\u0006ZGYnD\u0015S\u000eP\u0007\u0001\u0013J\u000bO}\u0016&K\u0010Jj\u0010\u0002P\u0010NB\u0012\u0002K\u0016X\u0007G\u0014\b\f\u0015m\u0017\u000f\u000f\t(",
         "Z<F\n! I5\u000f\u0003HdO+.\u0001/}O<\n\u001a/yg>\n\u0001)o\"0\u001a\u0002toC(\nDv\u001fXl\u000f\u00079![gN\u0006H#Hn\rF\"sSi\b{",
         "R\u0004HMN(\r\u0018E\u000f>+]\u001eF\u0016R\u0019\t_\u001dO\u0005N\\Z]@^(\r\u001cD\u001c>\"\b\u0019\u0017\u0011XsN\u0000KqRvKSF\u0017\u00030R\u000f&\u001d\u00065\u0001\u0002@L@,]b",
         "\u0004/\f\u000b?\u000bSjZ\u0013\u000e\u000f\u0003,\u0005\u0016b=QjTN1j\u0007mYJ2V\u0001\"Z@\u000e\u0006V+T\u0011hW\u00102\bqa\u000f\u0011l\u0003\u001fmQ\r4e",
         "+g5\u001f2?!3,WP=2$\u0018\u0000 ![o,\u0011i302'\\j]",
         "daC&qX=0\u0003*\u000fPyd`%Pp\u007f=e\u0012SoAhZ\u0015ajS|S!Sz^]\\\u0004}okFg\u0000Ln;NXicUOkD\u0006mV=f\u0006\u0019Pi:F\u0002\u0012RUf9V\u001eafYm\u0001\u00002MH\u007fC*6\nLjy\u0015kyx|b*c\\CZs\u0015uLyeOX5[i<T(`Unp=de\u000fy<W4~\b|\u0001",
         "*2\u007f\u0012_u,3\u007f\u0015%*;r\"\u001a\u00180t\u0014P\n\u0019>U>$*l\u001fE\u0000J\u0015\u001f4P0@ \u0014\nv H#HqT\u000fZ!Uqi.B\u0000B>M\u0001#\u001d]&/!W\u0018@3rcP+F\u0014{1V5n3(.^\u0019w\u0016zf#8^\u0015n\u0018J+[\u0011K\u0017y@e>H\u0004[{\u001cp-%'DO/g<\u001a\u001f\u001e5n$d\u000b]\"m^",
         "\u0007U\u0005X\u0006;\u0001T\u0005_|d\u0016\u0015\u0010x=yy@Zz3l\u0002]\u001cQ\u0015f\u0003]]h0n\u007fh\u001aZ\u00018B\u0007\u0007k;nw}\u0006s\u0012:}\u0006)v\u0006ypg%k@:\u0004c\u0001a\u001e]aF'\u000f\u0003bP\u0001Pc7Lws\u0012~\u0004Zp\b,L#}Hw[O10eV\u000eQ&GKC\u001b1E>\u0000B]\u000e\u0016aJ[`\r\u00168A\u0004\n]\r?D9",
         "\n\\\r!&\u001aQH\u00007Y\u0015\u0004E\u001f45'S\u0002@mfp\u000f^Fm8\u0013\u0013@BkY",
         "M`y%c Xyn!\u001b4Me`zw\u0006\u0019(<$+QC|rod;\u0018h\u007fy\u001b",
         "\u0006a[,Y\u001d\u000bk\u0017x&C\u0005uH^G[\u0019O@XAZ\bwJ\u0014CEYiBe\u0017H\u0013p'}FH\f+B/[F\u0006\u0013",
         "&Q\fk?\b \u001e\u000fa\u0003Q\"\u0010P7ocpW\t`24#\rU+s\u000e4\u000e\u000f;\u0003",
         "iAC\u0014'\u0015u_G\u0012F\u001dh@\u0018W)\u001fsKzL!O1G\u0019P?K7&\u001cM\u007fHnE\u0000S{N\u000f",
         "'BN'E:kAKb\u007f<5\u0004\u001b\u001f2\u001eG\u0010\r3?\bE\u0017\u000e'\u0012evkK\u001e\u0012\u001fva1\u001c5\u0003hc\n%\u001c\u0015kn5\u001e/bKd82= fsL<\u0011\u0019!r\u001f\u000f\u0001g y\n/\u001c`gdHn3 F\u0015*/\u0005\bf\u0013\f'\u001c'bm0;9=XMO/C>pp\u0014_Ff#SO`\u00159iJr8\u0013 %X\u0013 \u0003f'(",
         "?>3$\u0006@s=6a<F-xJ\u0017\\an6E3\u0006CPdVf_qe\u0013m'\u0000E;hd\u001bpd[\u000bC\u0001@o1\u00193`_\u001a13@\u001c[`}lR7CL~lU8{YE\u001f2&vB?1c`BgY*i>FxMib\u0005Pf00]\u0005|\u007f[\u000fK\u0007{gG?K\\\u0003Od8d:PG~d\u000f`V\u001azie0M\u001d\u007fT",
         "7c,aZ%qjn6!'pt~bD\\53#pJ<|`cf\u001b\\",
         "m&\u001bIH]>.\u0001\u0015#^~f\u0003|G\u0005\u0019{\u0015bs\\+v\u0010LhX6\u0006C`iw\"\u0010\u0001H\u0019F\u0010(\u001b\u001e^F\b\u0010O^\u001bGj&#dAd7$O\u0018d[\u00137\u0007iJ\u007f\rt\u0004KIg\n\n0\u001al{0\u001a3|l\n\r&NF{E2u7DH\u0003\u00003=\u001aIP?t\u0019%O\u0003){\u001eC\u001eE0'~",
         ",p%S.\u0002*?&Y\u0012[(1y\u000f~i~u(U*>)ubYrXx3{\u0005\u0012R$(b\u0018(E'rrh",
         "}2s^\u001cO11v\u001b&Iot\u0000|vL\u001d6rLKa\u0007\n\u001d\u001c|F\u0007\u0014\tyTB1\u0007\u0000ack:\u0016\u0005b\u001e\u001c3\u0005%ytTs\u0001\u007f\u001bYV\u001d\u001e,x`]|\u0004\u0016hWr=\u0011\u007f`EA\f4\u0002~]t##\nZL|'\u0013\u0006_eP<fs`kf\t\u0015.B\\A\u001d),&O\u0011\u007fcs\u001aI^|iO\u001f\u0019\u00168epLF\\!X#\u001e]\u001d#>rXDAC",
         "t\"9:Sx8!<\u007fi~fdN\u0019\u000eg:sw' K.u> \u0000|p8G\u000e.w\u00162{{\r!\u000e\u0001z<%Vs\u0006Yx\u000eT$y@\u0006)Y\u0014'h&\ne\u0012\u0002Gz1{#3:r%Uuyd\u00015T$\bA\u000f;J\u00165L\u00029Z\u00137J\u0018Pk\u0014\u000blz\u0013T\u0017'nB\u0000&vs9~\u0006iuy\u0005{V!1u:(\tk(H50\u0015\"$#h;X!J",
         "-l%qT<hpdkk:2`q}\n'3\u001cap\u00142'zrm\u0007;Udh<\u001b\u007f)!t}\u0001@",
         "q\u0002?\u001aT:pN&\n]T/E\r\u0002A9H\u0005-\r\u0007=8P#\nKTrR+[S$'\\,\u0017:",
         " \u007f\u000b \u0002\u001bq&Y6?\u0002j\u001e]2P\u0007|.:mM\u001f(,Q0FR+B",
         "/=88]H)r;2a\u0011+|dd\r#|;?:^t/`kmY\u0011}}ega",
         "Y~\tbcm@~O \u000fwJ:\u00138cE\u001bzCn\u000f+\u0018|\bb0xG6\u0011_",
         "m[s\u0017-\u0005kZs\u0010WZ|\u001bJ>\u0006T\u0002\np\"1^0T\u007f\u001e6B\u001efO\u001b\u001bE\fY*\u0013*\u0005\u001c|O\u0002\u001bY(^n\u0001\u001et?roE6C-e.\u0003n@;e'!2z\u001bfTF\fCoJw!=R\u0017lg'\u0007f\nRP\u00154m+rq'+d>ImAhy\u001aVS~'R<NdAiT?U\u0016\u000fhT6L'\u00150F 7*\u0014nDm]z\u000fiAP",
         "Y^}|66RP;\"G![\u001cd|+\u0013\rQ?%G+S\u001f8})'\r\u0003`\u001b''U\u0001m'{&\f\u0000\u0004z%+J\u0018xg-uY`ec9xZ\\n~$/6\\n\"<y\\\fu%9D",
         "iYw<VBo\u0016t6j\u001bm\u0018+`\u0006):_p>Z~i\u0004$iR\u001b;\u0019*cj",
         "2i-oL(#t``24%i?i^\u0006v,f52a:if`Y<1$e\u000e",
         "\u001d\u000b\"2aGQ\b'w[A\u000fMB\n\nOq\\x\u0016=EC\u0002w*:Ym0G/\u0017^\u007f\u000f\"'&\u001eo*G6\u0017B[\bf5\u0012oL$gq:X^3&7b[H3/\u0015>ah0\\r\u0000X\u001c\u001c\u007f\u00151Id:o\u0013\u000b}y\u0004X!8vX$y\u0013'\u007fM\u001feudbi\u0000[JdHF\ru,7@\\Q\u001e#f\u0018\u0018]\"%)\u001b\u0012a\" b_\u001e\u000br;eZ#",
         "Q)]0W0\u001d*Xum6Co\u001b9\n/#\u001b$:/\u000b\u0015\u001e'\u0016Wn6\u0019\u001e!3\"6/\u001e\t2<\u0005/=\n\u0013o\u0003\t\u0000\u0001'\u0003\u0014#Z\u0019\u00158\u0000\r\u000e,\u0011--#\u00041P))?\\s\u0010i\u0013\u001b[\u0017\u0015\u001e\u00178[\u0007)(\u0005?\u0004%\u0003\u0019+*<r(\u0002R|\f3\u0000=\u001e\u000e3H\u0016\"\rrX#\u00000\b9a3\u001c1^z\n%\u000e4\u0015C\u001a9\u000fbV(\f+\n)o",
         "\u0013jJ2#\u001fZ9\n$r\u007fO6\u001cIqF\u00154\u0000\"-\u0006\u001a-\u0016IqBU+\u0014'p\u000eL;\u001dI",
         "eA\u0012\u0010h\b*FH\u000f\u0015\u0017zZ\u0019\by%)\u0016ES(r.\u001e\u0016Ru\u001d-Z\t\u0011hr+L@\u0014(\u0018{WG\u0011\u0015",
         "v\u000f\n>3Nd\u000f\u001b+]\u000brS\u001c>\u001a\u001b\u001b[Y(l\u0015}\n\u001f10uv\u000f\n>3Nd\u000f\u001b+]",
         ";6\u0019\u0015\u0006A}?[B}Cg!Z\u007fD\u0001?8\\\u0014\u0018A0!J\u007fAR9 \u001b\u0015\u0011I>%&",
         "\u0015\u0013\u0016m\u0002t\u0015W\t`\b\u0004CG\u0016C\u0001\u0004\\G\u0006{\u001f;\u0012A\u0005`m",
         "H:O<\u0014M\u001f\u007f\u0019$%IO9F!I{\u001cu\u0016}\u001f,M YzCBA~E\"%C\u001c<A7WH\u0012z\u001fF",
         "\\$QY\u001d:J6T\u0012$\u000bh\u001fO\u000fd\nmU\nW\u001e*\u001ajY\bT3'l\fR_l\u0018?S\u0018FQ\u001ej\t\u0013\u0019nM5C\n$h\u0017;_\u0016K-_mJP$h\u0017;_\u0016K-_mJP$",
         "gW)=!\u0019.\u0004i+py;\u0003aFsBoP#9v\u0002gRaFsDn\u0011r&:\u0017.\u0007#F",
         ";Ri\"z\u000e-@liC\n-_Bw;\u0005)#2,y\u001e}\u001cas3\u0007@",
         "\u001c&B\u000b\u001b\u001dZ/\u0000\\`\n@10\b\u000b\u0004'p\u0006\u001b\t\u001aJ(\u0010Y\u0019d\u001b!D\u001a]\u000eK:C\u001f`",
         "og#q6We=ue]]hy,z1o<8v']Jbn3`'\u0005e4,\u001d",
         "!\t\"bO\u0006z\u001d/t0\t/\u00100w\\;{]k+\u000blr\u001e,)^\u0007/\u0015a*0",
         "C<OBT|C|Q\u001fet\u001b'LL\fx\")L\\\b\u001eL2T\u0018\u000bu\u00119\u0019\u001be",
         "\tO\u001c\rq\u0007J\u0017\u0004\u001d\u001aX\u001c\u0001\u0011[C}\fiZ\u0006|PA\u001c\u0018\u000bCRlW\u00039]L\\o'%e~{u#'u`A\u001d9'\\}|U\u0003_Ky\bw^?kgQQ,4s\u0007aT$=+\u007fl\u0016Q\u0002\"\\UQ]\u0018`X\n\u0017-\u0002]Wl\\P\u0000Sam\u0014\u0003\u001dw\u0001|b\u001af#\u0003@TQ\u0014dSPM\u0019f#\u0002\nV\\Yp]@OaZp\u0004K\u0010\u000b\nk\u0003N-",
         "\u0012\u0018e\u0010\u000f\u0000\u001aLcNUjNO\u007f\u0016R\u0006|\u001b3O\fP+P8FKZRR?NUj",
         "QWqLx\u0002\u0002_k\u0010\u0013\u0001B\u0017q{U&\u0000Z_aKU\u0017\u000b-LH\b\u0005rHmP\u0000(\u0000UPp6%EZ\u001cX\u00140ezfj\u001e\u001cjVgp.'R*\u001b](\u0017TNjV$)g\u007fop\u0004\u0000\u0000nMQ\u00161\u0006o\u0018#\u00181\u007ftm^\"\u0015aJdy\u001f\u001c^.zr:VE+ s\u0007\rZ}\u001c/\u0006T[\u0014",
         "FfY=\u001a;\u001drT+e4H\u007fK(\t\u0006\u001a:\u0012r[QIbN4\u0015k^a\u0014$e",
         "/\u0019&B\u0007\\sY)[\u00117}G|Y\u0014MwFv!D\f'\u001a#^AL/\u0018a!D\u000e)CcJ\u0018N&Zu!",
         ",AF]>$lG\u001c\u0007\u007fFpQV=`\u0006EE@\u0007J\u007fS&\u0018\u001e^\u0016*\u001fE\u001c<zd?7-C?.\u00160\u0002{\u0002/&\u0006]I{WGF\u0000}\tS%5\u001eI+\u007f/\u0007\u0007C\u0004d\r:\u001cE\u001eQ\u001d&\u001d:\u0002J48ZI\u0016w8%\bG\u0017%\u0007\u0019/VzE01/d\u0000x\u0017\u0001)\u0007\u007f*G\u0001^8,u\r\u0018c;,,\u0006G\tk7+\u0003z",
         "\n-M\u001c;sV,\u0014\u001dR*\u00072N\u001a>\u0018Pt\u001fEnO\u0003.A\u0013j*Q3O\u0019R&\n!@E7t\u0017/J};/\u0005 \u0016\u0018i2\u000b*.A8v\u0011sD\u0011#q\u0014N",
         "F\u001e{H4-EG`\u0003o_\u0010O~2>2\u0014\u001fkBk<\u0013S\u0002",
         "\u001d\u0000\u0004hEV\u001bO\u0007by\u000f\u0019AX4\u0015=I\r\u0002bySEG_7\u001c\u0007D\fH-y",
         "oPLjcc3Q\u0015k\n:bOOlf\b5\t\u001e31_3Y\u0016p75cB\u0011u\n",
         "N.\u007fh\u000f4Y-%x\u007fkO3zt\u0013Y\u001bw .\u007fbC*acEu@pq\u0013\u0016nM!\"vDsC+\u001a",
         "(a\u00031\t\u0000\u007f:\u0006<\u00029t'A\"+ui5S(\u001eHHW\u0001\u000b0_aE=6\r@U0\u001c\u001c\fxHR\u0004\u000f\t].N\u000e\u0000\u0007\u0005\\41qWVMS0v%eXM\b\u0001\u0017X,h1w r`5)\u0003\u0003xWi\u001dsV[\\N\u00166\u0005gMB#pW~c3U1QpWG\n\u0010nP,7VpRVc4\\L^Km2\u0003'\u0003@ 1m",
         "q\u0017,\u0000G8wX/\n{auVp\\\u0017S!\u0015.\u000bB\u0004t\u0012k\n\u001bb%TrV{",
         "=fpvB\u0018+tu={\u001c+kH*\u0017s\u007f((<FL,wb%{",
         "\\\u0006j>wS\u001c\u00000d61\u0000\u0016zF(s/S\u0018j\rp\u001b}\u0011Z*]\u0014Uh]sL\u001b[\u0017{\bt8~\u0007E)_Yj9N(n8e9XtK\tp40pa<h\u0012jvz\u000bG\u0012D\u007f\u000fYX\u0014_\fr\u000f]\u0010<pX\u0003\u007fkJ5n(Tnd\u0013N\u0019\u0004\u0012;-qT\u0002nRN\bZ\u0000-=q[\u0005J4\u0000r[\\Akj\"@[DV"
      };
      m = var6;
      String[] var7 = new String[165];
      var7[1] = "java/lang/Integer";
      var7[6] = "java/lang/Void";
      var7[12] = "java/lang/Boolean";
      var7[15] = "java/lang/Double";
      var7[18] = "java/lang/Float";
      var7[32] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Shader";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Advanced ESP using shaders.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "DecoratorRadius";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "DecoratorAlpha";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "HandsFill";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "HandsOutline";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "GradientSpeed";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "ItemRange";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "CrystalRange";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "None";
   }

   public enum MioEnum1658 implements MioContract1193 {
      NONE("None"),
      DOTS("Dots"),
      GRID("Grid");

      private final String m$$zNWVbQaWlHw8aTpHqixg8kZJJ1NpVEKfDf46ezWclzDRh1Jfrzyrwfq1tfhOTv00RGsNtu4Nsm7f2rS3wKvx9XTvergGdkAPC;

      MioEnum1658(String var3) {
         this.m$$zNWVbQaWlHw8aTpHqixg8kZJJ1NpVEKfDf46ezWclzDRh1Jfrzyrwfq1tfhOTv00RGsNtu4Nsm7f2rS3wKvx9XTvergGdkAPC = var3;
      }

      @Override
      public String getName() {
         return this.m$$zNWVbQaWlHw8aTpHqixg8kZJJ1NpVEKfDf46ezWclzDRh1Jfrzyrwfq1tfhOTv00RGsNtu4Nsm7f2rS3wKvx9XTvergGdkAPC;
      }

      // $VF: synthetic method
      private static ShaderModule.MioEnum1658[] m$$G494IWzCHuXIJYhEn7HkexUciRUM5ol57ADClV0s4iDm4A8UHfpBnpezbC36JNWZLAYfJTLorQYRYVU2AhRDnFbq5ZpE1WFqv() {
         return new ShaderModule.MioEnum1658[]{NONE, DOTS, GRID};
      }
   }

   public enum MioEnum1660 implements MioContract1193 {
      SOLID("Solid"),
      RAINBOW("Rainbow"),
      GRADIENT("Gradient"),
      BLOOM("Bloom"),
      CUSTOM("Custom");

      private final String m$$TZEfKhbrCznWuKLqwf9DoWG3AKwmVai1AJWVpxEKbIkhxxjoBU245xiIN5EcXQnASlvmXX27pYwtX8PUoPi2GpwTOgdYWk2cG;

      MioEnum1660(String var3) {
         this.m$$TZEfKhbrCznWuKLqwf9DoWG3AKwmVai1AJWVpxEKbIkhxxjoBU245xiIN5EcXQnASlvmXX27pYwtX8PUoPi2GpwTOgdYWk2cG = var3;
      }

      @Override
      public String getName() {
         return this.m$$TZEfKhbrCznWuKLqwf9DoWG3AKwmVai1AJWVpxEKbIkhxxjoBU245xiIN5EcXQnASlvmXX27pYwtX8PUoPi2GpwTOgdYWk2cG;
      }

      public String getId() {
         Locale var2 = Locale.ROOT;
         String var1 = this.m$$TZEfKhbrCznWuKLqwf9DoWG3AKwmVai1AJWVpxEKbIkhxxjoBU245xiIN5EcXQnASlvmXX27pYwtX8PUoPi2GpwTOgdYWk2cG;
         return var1.toLowerCase(var2);
      }

      // $VF: synthetic method
      private static ShaderModule.MioEnum1660[] m$$78i5W9tjOGqnzDhstNNhqbT8TOGLixGiO1MAZrvzit15OBNgfpPrl0iRvZumLRb6WBb2bat0qXRYHza1QKOpAX3Hn23CFkVvO() {
         return new ShaderModule.MioEnum1660[]{SOLID, RAINBOW, GRADIENT, BLOOM, CUSTOM};
      }
   }

   private record MioType1659(Entity a, double b) {
   }

   public static class VisibilityRule01 implements Predicate {
      private ShaderModule m$$1j1lu1E4njxL9ITlVppzmTNsPUtXheX7h6hfppLfukGXQhlVSdgeM3USKnEQ3HtcPDyqk4n4bC2qV4MLCvq7ObBbZ1fLkxUsR;

      public VisibilityRule01(ShaderModule var1) {
         this.m$$1j1lu1E4njxL9ITlVppzmTNsPUtXheX7h6hfppLfukGXQhlVSdgeM3USKnEQ3HtcPDyqk4n4bC2qV4MLCvq7ObBbZ1fLkxUsR = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$1j1lu1E4njxL9ITlVppzmTNsPUtXheX7h6hfppLfukGXQhlVSdgeM3USKnEQ3HtcPDyqk4n4bC2qV4MLCvq7ObBbZ1fLkxUsR.m$$fM2acneptIRTEoQc1uic7XTAH9gCn11MYNq4CWOp2xGBstYw0aqwLJczn66GuNyLRv0gYwrFQemrVYzT80bkAOOh984j7wStD;
         return var2.getValue() == ShaderModule.MioEnum1660.GRADIENT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private ShaderModule m$$5FWlgaQCYRGjQ9OGHzAWX4VXe1JYAPe3WzE47Vnj2GtvcunxwuVW54FZgxLybKJ80DgcVHencFssmqLdGtUVaZTcLzrYeTnlI;

      public VisibilityRule02(ShaderModule var1) {
         this.m$$5FWlgaQCYRGjQ9OGHzAWX4VXe1JYAPe3WzE47Vnj2GtvcunxwuVW54FZgxLybKJ80DgcVHencFssmqLdGtUVaZTcLzrYeTnlI = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$5FWlgaQCYRGjQ9OGHzAWX4VXe1JYAPe3WzE47Vnj2GtvcunxwuVW54FZgxLybKJ80DgcVHencFssmqLdGtUVaZTcLzrYeTnlI.m$$fM2acneptIRTEoQc1uic7XTAH9gCn11MYNq4CWOp2xGBstYw0aqwLJczn66GuNyLRv0gYwrFQemrVYzT80bkAOOh984j7wStD;
         return var2.getValue() == ShaderModule.MioEnum1660.GRADIENT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private ShaderModule m$$hXwGFYODjieS8zLaQESqNBd8FXoDdAPPG5o5U7ADExLlaOMPnC94BPEfIlogD1gqdQ4yapOWjJ3st5YHhyiW4ew1qmPBLpdib;

      public VisibilityRule03(ShaderModule var1) {
         this.m$$hXwGFYODjieS8zLaQESqNBd8FXoDdAPPG5o5U7ADExLlaOMPnC94BPEfIlogD1gqdQ4yapOWjJ3st5YHhyiW4ew1qmPBLpdib = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$hXwGFYODjieS8zLaQESqNBd8FXoDdAPPG5o5U7ADExLlaOMPnC94BPEfIlogD1gqdQ4yapOWjJ3st5YHhyiW4ew1qmPBLpdib.m$$fM2acneptIRTEoQc1uic7XTAH9gCn11MYNq4CWOp2xGBstYw0aqwLJczn66GuNyLRv0gYwrFQemrVYzT80bkAOOh984j7wStD;
         return var2.getValue() == ShaderModule.MioEnum1660.RAINBOW;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private ShaderModule m$$hXxkzuvVQJdw2iHMYt7z3N76h0gTINmTTloSw8h9zxg1isZSTEKw9xm2zDMLjJp3VvTbzzXFWFoat4MpKDSFoJZV3zMrK4dvc;

      public VisibilityRule04(ShaderModule var1) {
         this.m$$hXxkzuvVQJdw2iHMYt7z3N76h0gTINmTTloSw8h9zxg1isZSTEKw9xm2zDMLjJp3VvTbzzXFWFoat4MpKDSFoJZV3zMrK4dvc = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$hXxkzuvVQJdw2iHMYt7z3N76h0gTINmTTloSw8h9zxg1isZSTEKw9xm2zDMLjJp3VvTbzzXFWFoat4MpKDSFoJZV3zMrK4dvc.m$$fM2acneptIRTEoQc1uic7XTAH9gCn11MYNq4CWOp2xGBstYw0aqwLJczn66GuNyLRv0gYwrFQemrVYzT80bkAOOh984j7wStD;
         return var2.getValue() == ShaderModule.MioEnum1660.RAINBOW;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private ShaderModule m$$pqTooQhSdHKcdlWAGwpnzePWTvsSRbjYN39mtvHnuU5GzfKWkew4XmOkV9k4FHvPxg6uUNiSkgn7x3wk7g9uTdQWdnCdtzKbR;

      public VisibilityRule05(ShaderModule var1) {
         this.m$$pqTooQhSdHKcdlWAGwpnzePWTvsSRbjYN39mtvHnuU5GzfKWkew4XmOkV9k4FHvPxg6uUNiSkgn7x3wk7g9uTdQWdnCdtzKbR = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$pqTooQhSdHKcdlWAGwpnzePWTvsSRbjYN39mtvHnuU5GzfKWkew4XmOkV9k4FHvPxg6uUNiSkgn7x3wk7g9uTdQWdnCdtzKbR.m$$fM2acneptIRTEoQc1uic7XTAH9gCn11MYNq4CWOp2xGBstYw0aqwLJczn66GuNyLRv0gYwrFQemrVYzT80bkAOOh984j7wStD;
         return var2.getValue() == ShaderModule.MioEnum1660.RAINBOW;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private ShaderModule m$$t1cl3SaoZpVSOUGGETnsU081XKzZwVH3RMCUoyKq9CDVBjBfvkj2QxX0oQauJLBN1bxDKzEfwswWIgOwK36RWMpApXMFthI5r;

      public VisibilityRule06(ShaderModule var1) {
         this.m$$t1cl3SaoZpVSOUGGETnsU081XKzZwVH3RMCUoyKq9CDVBjBfvkj2QxX0oQauJLBN1bxDKzEfwswWIgOwK36RWMpApXMFthI5r = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$t1cl3SaoZpVSOUGGETnsU081XKzZwVH3RMCUoyKq9CDVBjBfvkj2QxX0oQauJLBN1bxDKzEfwswWIgOwK36RWMpApXMFthI5r.m$$EUTlAhKFHD5MTZdKeLSJT03etI9swKPNcTnEgeOU5hKSEdweFWZeTvDJMotuqiW6kYFDHK3drDXStBBkbGKCzEVYC3584eG0g;
         Integer var3 = (Integer)var2.getValue();
         return var3 > 0;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private ShaderModule m$$QoIcTmeKIW7rmjYWyZJq3YqDd6nDyGxOB8tdQLWwxoG3hTAOFMZvt1h2aJgq8vKQan4NpTDKbRkD1X5CPtYTE9Ku6sCslWsx8;

      public VisibilityRule07(ShaderModule var1) {
         this.m$$QoIcTmeKIW7rmjYWyZJq3YqDd6nDyGxOB8tdQLWwxoG3hTAOFMZvt1h2aJgq8vKQan4NpTDKbRkD1X5CPtYTE9Ku6sCslWsx8 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$QoIcTmeKIW7rmjYWyZJq3YqDd6nDyGxOB8tdQLWwxoG3hTAOFMZvt1h2aJgq8vKQan4NpTDKbRkD1X5CPtYTE9Ku6sCslWsx8.m$$fM2acneptIRTEoQc1uic7XTAH9gCn11MYNq4CWOp2xGBstYw0aqwLJczn66GuNyLRv0gYwrFQemrVYzT80bkAOOh984j7wStD;
         return var2.getValue() == ShaderModule.MioEnum1660.GRADIENT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule08 implements Predicate {
      private ShaderModule m$$Gulzss7Fj5rkHC7kZVHFYztgIdsfPmsxahAD0k9aPXH1UPEYHf6imOopXCCEBKcUwBUIP43EvfSWbiGRKVJl6hrjgiIRGpEkU;

      public VisibilityRule08(ShaderModule var1) {
         this.m$$Gulzss7Fj5rkHC7kZVHFYztgIdsfPmsxahAD0k9aPXH1UPEYHf6imOopXCCEBKcUwBUIP43EvfSWbiGRKVJl6hrjgiIRGpEkU = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$Gulzss7Fj5rkHC7kZVHFYztgIdsfPmsxahAD0k9aPXH1UPEYHf6imOopXCCEBKcUwBUIP43EvfSWbiGRKVJl6hrjgiIRGpEkU.m$$fM2acneptIRTEoQc1uic7XTAH9gCn11MYNq4CWOp2xGBstYw0aqwLJczn66GuNyLRv0gYwrFQemrVYzT80bkAOOh984j7wStD;
         return var2.getValue() == ShaderModule.MioEnum1660.GRADIENT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
