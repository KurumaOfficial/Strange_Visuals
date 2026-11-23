package me.mioclient;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import java.awt.Color;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1966;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.world.World;
import net.minecraft.world.attribute.WorldEnvironmentAttributeAccess;
import net.minecraft.world.attribute.WorldEnvironmentAttributeAccess.Builder;

public class SkyboxModule extends Module {
   public MioType0042 m$$onrOZpitexFiWDHB4JecRyd4Irdtsn7WZ0C3XjB7tk0A6rIVS3LtTHCdvoMdIKUS3ynddEe5uAzAGf5CRMn1yG6Z0OwdL49Hw;
   public MioType0042 m$$FZuz1AnlO1u2yhlWTkeeREyXBcTopchbi54eFT8QuYHhrCNG5b7Rz694piiqv4DGyBW8b3vpYtwYP6RbTjxvHhbzR3WI1ORxU;
   public MioType0042 m$$RbAUHGSqSZJsoLABVdLXWHwfRoa71C0aacpYxSWxezUmtEqG79HAIowl7CS6YxAfYafK7MrMosDkrrlsnfyCTEChrrmoypXEP;
   public MioType0042 m$$5n4VdAp6HsUtBKC2T3bDYOCgpWELrxfyue9PguSQmf3YnliLBUbmd1LykfhotK1oxfBweCQx3EBhdPMsCujTrdSvy1rVjM25f;
   public MioType0042 m$$hNjhj8hEIaXZgyDqoRap5MsYyAPtjmHBW9H2pea7iSeK4mcAsuOlBG7IgZPiXZ1tCvz4Lu5wFcLwAhYN5Er60ZuUw79e2T1NN;
   public MioType0042 m$$8PJdqz2hnM783oLhSV056DI0iKqUvjU5mtaoVs5EX4u80RkJdv2KlznRZtIsq1Z7HjJM3nH8ZzN0Bcp4X9dypHDmAvoqxMR4A;
   public MioType0042 m$$wqps6UcxZBW4Rjjf8iexRXObLv1sUFkcZWximZNQbHVpaAspjANSc7oBcjdA00uqSmCAwA8XDP4iFjBIYVY42rCho4AMbz6MK;
   public MioType0042 m$$OgTBaoskjIlwNPnuAaCsF7OFEl0FcNjBdP3rFowIFUTzqT3Ff5zUMsdppm9rsKKYfE3Yclw1B5bHUn9q43lQFeJALjr7G9OG3;
   public MioType0042 m$$5a7vc35jR5GyWUI865UsRrJR7Hj80ORgJSVhQJXZeWyouyocNzlt3ycgM15wYdeqHnVOnbyGSTCZk4C0OCDPWw0C6g4sLECHf;
   public MioType0042 m$$hUwZlUbNaxxpf6RF81VQ3FuWlJAC7PUX49rd9VVyKMdIjZjphlI1syEE88OlTOEsFM7MORHiVXZQACxYrQ3ZvGxIfJWCjxg0V;
   public MioType0042 m$$T0rVFEmsAAldoOz6rWm6SsT5TKcLTV0uL8jWACnU6blWG9eytsTbOJUIh2ACcMO7eIQpicsuRX6VSRNXsIUh2FFIxmvrAvT0Z;
   public MioType0042 m$$202ETETpNV2jG2Jowev1ONsGFE49I0Rj9rJaFr9GUF1dHOzG5AIfB0FhOhovBdDtTFPTBs9MUMDmsINLLqpBe03gNAapyUgYv;
   public MioType0042 m$$xNtsEwSIBVxKmVZ8ZZrdSq3UK37uEDCj3pAc4lYH3uHaPkl7mWVP0dq4mdHJnsm7gTxaoW2GYuuPIv3LgKBnFm2yoEMYdtIQX;
   public MioType0042 m$$HXJcLOAKKNj5KuzXT8oY1b5xcEb9kWNx9fjq2V3QjEU0kvLkBLQlMEKzusDomMNcGCFxe457Kn1rUQdhL7g6Ri2aEFIacYZol;
   public MioType0042 m$$YI2sDHw4dE1fKbG2Q0PWaTNbsd4OAng3gxyCCBoUMexnBowSqJTByQeo5847VoWP5dPadazNLHI2RIZPAVX4CaartiCLc1as3;
   private MioType0042 m$$RaJcWM5CPYkEzvA439Zk1nTQqj8AhfzVUECIcIgZZXPPS7uvKEgJlpHk7ze5QvNarEUKFxDfBoGhDMLNhhGXfTZqCMMXylcFN;
   private MioType0042 m$$NFa0ygfQahEmKyQgZXiDSRozKc999LfbPgz1NdhHMZ5zo601lUhWuoi0YVsgqLIVPr8KAdzEwy6tV32LTrCujyrGfoe6pCE1M;
   private MioType0042 m$$EaWU0k2XpdElkXidui3zn0q4WWMsyC1Jqj9YikR7lNY3LEmJ6AidLAhKINXwa4dS21IxltqAOavnGAQLVvZRWdJX7wkieUZIh;
   private MioType0042 m$$h085TaJYVNV6FacuZkFp0Rh81AO3bL274hJec1lfvBDY8y70nS130KzEkZar8sCAmHT6c4xtRL6Lkp75rar3CuqIlIeP2wrtr;
   private MappableRingBuffer m$$TPeQ1x5UVnMFVnRMLTmQvvCXIiRDRzFMVeM1mZV5NhvVZe5dmiST2ClWGaY0Qkw7RO73dg25KmHoD0RsV3n2uM3vTJUYaEIgW;
   private volatile boolean m$$CEfgONpLejtydTNPzY0hnIO28EvjEBJdpTkFWY23ZDPWeVQ962jToFvdvaV0X5v0uh8tMHp9ph3J9iPHZ3grUKbGoFKjxKkZR;
   private static int protectionSeed = -2047911731;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final Object[] i;
   private static final String[] j;

   public SkyboxModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      SkyboxModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var4 = 11325847;
      boolean var3 = false;
      SkyboxModule var2 = this;
      var2.setDrawn(var3, var4);
      MioType0042 var10000 = this.m$$onrOZpitexFiWDHB4JecRyd4Irdtsn7WZ0C3XjB7tk0A6rIVS3LtTHCdvoMdIKUS3ynddEe5uAzAGf5CRMn1yG6Z0OwdL49Hw;
      Runnable var6 = this::m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW;
      MioType0042 var5 = var10000;
      var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6);
      var10000 = this.m$$5n4VdAp6HsUtBKC2T3bDYOCgpWELrxfyue9PguSQmf3YnliLBUbmd1LykfhotK1oxfBweCQx3EBhdPMsCujTrdSvy1rVjM25f;
      String var10001 = recoveredText$2();
      int var9 = 1473752668;
      String var8 = var10001;
      MioType0042 var7 = var10000;
      var7.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var8, var9);
      var10000 = this.m$$HXJcLOAKKNj5KuzXT8oY1b5xcEb9kWNx9fjq2V3QjEU0kvLkBLQlMEKzusDomMNcGCFxe457Kn1rUQdhL7g6Ri2aEFIacYZol;
      Predicate<Color> var19 = var1x -> {
         MioType0042 var2x = this.m$$onrOZpitexFiWDHB4JecRyd4Irdtsn7WZ0C3XjB7tk0A6rIVS3LtTHCdvoMdIKUS3ynddEe5uAzAGf5CRMn1yG6Z0OwdL49Hw;
         return var2x.getValue() != SkyboxModule.MioEnum0971.END;
      };
      int var12 = 462569197;
      Predicate<Color> lambdaLocal11 = var19;
      MioType0042 var10 = var10000;
      var10.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal11, var12);
      var10000 = this.m$$202ETETpNV2jG2Jowev1ONsGFE49I0Rj9rJaFr9GUF1dHOzG5AIfB0FhOhovBdDtTFPTBs9MUMDmsINLLqpBe03gNAapyUgYv;
      Predicate<Boolean> var20 = var1x -> {
         MioType0042 var2x = this.m$$onrOZpitexFiWDHB4JecRyd4Irdtsn7WZ0C3XjB7tk0A6rIVS3LtTHCdvoMdIKUS3ynddEe5uAzAGf5CRMn1yG6Z0OwdL49Hw;
         if (var2x.getValue() != SkyboxModule.MioEnum0971.FLAT) {
            MioType0042 var3x = this.m$$EaWU0k2XpdElkXidui3zn0q4WWMsyC1Jqj9YikR7lNY3LEmJ6AidLAhKINXwa4dS21IxltqAOavnGAQLVvZRWdJX7wkieUZIh;
            Boolean var4x = (Boolean)var3x.getValue();
            if (!var4x) {
               MioType0042 var5x = this.m$$h085TaJYVNV6FacuZkFp0Rh81AO3bL274hJec1lfvBDY8y70nS130KzEkZar8sCAmHT6c4xtRL6Lkp75rar3CuqIlIeP2wrtr;
               Boolean var6x = (Boolean)var5x.getValue();
               if (!var6x) {
                  return false;
               }
            }

            MioType0042 var7x = this.m$$onrOZpitexFiWDHB4JecRyd4Irdtsn7WZ0C3XjB7tk0A6rIVS3LtTHCdvoMdIKUS3ynddEe5uAzAGf5CRMn1yG6Z0OwdL49Hw;
            return var7x.getValue() == SkyboxModule.MioEnum0971.NONE;
         } else {
            return true;
         }
      };
      int var15 = 462569197;
      Predicate<Boolean> lambdaLocal14 = var20;
      MioType0042 var13 = var10000;
      var13.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal14, var15);
   }

   @Override
   public void onToggle() {
      SkyboxModule var1 = this;
      var1.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW();
   }

   @MioContract0703
   private void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (!(var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerRespawnS2CPacket)) {
         MioType1552.MioType1554 var3 = var1;
         if (!(var3.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof GameJoinS2CPacket)) {
            return;
         }
      }

      SkyboxModule var4 = this;
      var4.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      if (this.m$$CEfgONpLejtydTNPzY0hnIO28EvjEBJdpTkFWY23ZDPWeVQ962jToFvdvaV0X5v0uh8tMHp9ph3J9iPHZ3grUKbGoFKjxKkZR) {
         MioContract1966 var2 = (MioContract1966)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         Builder var10002 = WorldEnvironmentAttributeAccess.builder();
         ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         Builder var3 = var10002;
         Builder var5 = var2.mio$addClientSideAttributes(var3.world((World)var4));
         var2.mio$setEnvironmentAttributeAccess(var5.build());
         this.m$$CEfgONpLejtydTNPzY0hnIO28EvjEBJdpTkFWY23ZDPWeVQ962jToFvdvaV0X5v0uh8tMHp9ph3J9iPHZ3grUKbGoFKjxKkZR = false;
      }
   }

   private void m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW() {
      this.m$$CEfgONpLejtydTNPzY0hnIO28EvjEBJdpTkFWY23ZDPWeVQ962jToFvdvaV0X5v0uh8tMHp9ph3J9iPHZ3grUKbGoFKjxKkZR = true;
   }

   public MappableRingBuffer m$$TWgM3DxJkN92x7Dx0wh1R7wauLscDnGh7P6IZd7mWWlJKygZ9ZmUrXUmsOAnu0tXwmZAQtOYyz0QUmixoOc5Z4TAcz7fqHMl8(int var1) {
      if (this.m$$TPeQ1x5UVnMFVnRMLTmQvvCXIiRDRzFMVeM1mZV5NhvVZe5dmiST2ClWGaY0Qkw7RO73dg25KmHoD0RsV3n2uM3vTJUYaEIgW == null) {
         this.m$$TPeQ1x5UVnMFVnRMLTmQvvCXIiRDRzFMVeM1mZV5NhvVZe5dmiST2ClWGaY0Qkw7RO73dg25KmHoD0RsV3n2uM3vTJUYaEIgW = new MappableRingBuffer(
            () -> recoveredText$3(), (536869724 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1), FogRenderer.FOG_UBO_SIZE
         );
      }

      return this.m$$TPeQ1x5UVnMFVnRMLTmQvvCXIiRDRzFMVeM1mZV5NhvVZe5dmiST2ClWGaY0Qkw7RO73dg25KmHoD0RsV3n2uM3vTJUYaEIgW;
   }

   public GpuBufferSlice getSkySlice(int var1) {
      int var3 = (-1640319927 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      SkyboxModule var2 = this;
      MappableRingBuffer var4 = var2.m$$TWgM3DxJkN92x7Dx0wh1R7wauLscDnGh7P6IZd7mWWlJKygZ9ZmUrXUmsOAnu0tXwmZAQtOYyz0QUmixoOc5Z4TAcz7fqHMl8(var3);
      GpuBuffer var10000 = var4.getBlocking();
      long var8 = FogRenderer.FOG_UBO_SIZE;
      long var6 = 0L;
      GpuBuffer var5 = var10000;
      return var5.slice(var6, var8);
   }

   public float m$$M3CEVueKGrHvjIrhMxEa2E0YFGvb8TjqAv0xpGq3U86RBuynX9OOkz3nphiDJaWHkqRSwDtGRMRBlkiY9x6VfXCnq2nIHs0qB(int var1) {
      MioType0042 var2 = this.m$$8PJdqz2hnM783oLhSV056DI0iKqUvjU5mtaoVs5EX4u80RkJdv2KlznRZtIsq1Z7HjJM3nH8ZzN0Bcp4X9dypHDmAvoqxMR4A;
      Float var3 = (Float)var2.getValue();
      return var3;
   }

   public Color m$$J0pai7y1mxUbkE60spGtgvz6n54vuzwPeLaZovCXc5GP6G7rjBFk3CnJ52Dwj8kYerGkSAHHlyxwh2qTu7YZPyOXukkdQMwco(int var1) {
      MioType0042 var2 = this.m$$wqps6UcxZBW4Rjjf8iexRXObLv1sUFkcZWximZNQbHVpaAspjANSc7oBcjdA00uqSmCAwA8XDP4iFjBIYVY42rCho4AMbz6MK;
      return (Color)var2.getValue();
   }

   public Float m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(Float var1, int var2) {
      SkyboxModule var3 = this;
      if (var3.isToggled()) {
         MioType0042 var4 = this.m$$OgTBaoskjIlwNPnuAaCsF7OFEl0FcNjBdP3rFowIFUTzqT3Ff5zUMsdppm9rsKKYfE3Yclw1B5bHUn9q43lQFeJALjr7G9OG3;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5) {
            MioType0042 var6 = this.m$$5a7vc35jR5GyWUI865UsRrJR7Hj80ORgJSVhQJXZeWyouyocNzlt3ycgM15wYdeqHnVOnbyGSTCZk4C0OCDPWw0C6g4sLECHf;
            return (Float)var6.getValue();
         }
      }

      return var1;
   }

   public boolean m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X(int var1) {
      int[] var10000 = SkyboxModuleEnumSwitches.m$$rQr1yl90GcgOCLZlC1zjXBdPOM2G9hMqPUy9KwoR1zVWkhvYKwdQ01VvHEbvXD9gNYjKpluOudmNdAQ4c6ZqbQh8IEncTf7NW;
      int var2 = ((-396945998 + (protectionSeed ^ var1) ^ 33) >>> 10 | (-396945998 + (protectionSeed ^ var1) ^ 33) << 22) - (var1 << 20) ^ 274298;
      MioEnum1200 var3 = MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var2);
      boolean var10;
      switch (var10000[var3.ordinal()]) {
         case 1:
            MioType0042 var4 = this.m$$NFa0ygfQahEmKyQgZXiDSRozKc999LfbPgz1NdhHMZ5zo601lUhWuoi0YVsgqLIVPr8KAdzEwy6tV32LTrCujyrGfoe6pCE1M;
            Boolean var5 = (Boolean)var4.getValue();
            var10 = var5;
            break;
         case 2:
            MioType0042 var6 = this.m$$EaWU0k2XpdElkXidui3zn0q4WWMsyC1Jqj9YikR7lNY3LEmJ6AidLAhKINXwa4dS21IxltqAOavnGAQLVvZRWdJX7wkieUZIh;
            Boolean var7 = (Boolean)var6.getValue();
            var10 = var7;
            break;
         default:
            MioType0042 var8 = this.m$$h085TaJYVNV6FacuZkFp0Rh81AO3bL274hJec1lfvBDY8y70nS130KzEkZar8sCAmHT6c4xtRL6Lkp75rar3CuqIlIeP2wrtr;
            Boolean var9 = (Boolean)var8.getValue();
            var10 = var9;
      }

      return var10;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00efd\u00a5\u0004\u008a\u00ff#\u00b8\u0089\u0084",
         "Q\u00d7`\u00f1&\u00f8<\u00f6\u00ec\u009bKW\u00a6\u00c2T\u0099\u00b4|\u00f2\u00a9zt\u001d#e\u00fe\f\u008d\u00a2<",
         "\u0097\u00fa\u00b2yFd!.\u00fa\u00a3\u00ef",
         "O\u0098\u00a9w\f\u00b8"
      };
      e = var0;
      String[] var1 = new String[4];
      f = var1;
      long[] var2 = new long[]{
         2830125291406393889L,
         -163979828920683270L,
         202350527019446490L,
         -1479075806939794179L,
         -3211043397846058420L,
         4416095576665207114L,
         306136013171774235L,
         -3319499940446334994L,
         -2415326793226135327L,
         8850157122106395040L,
         -64148617042808535L,
         -8928464954112908828L,
         -5126226632947427327L,
         8305777156916896303L,
         7616755215079187305L,
         -7237837964454144863L,
         -3242760401548118543L,
         2981766461123992827L,
         6165858478148124448L,
         7137680119087600626L,
         8201789954265981331L,
         -7549583178643928432L,
         -3208985167087187389L,
         -5757372105341675897L,
         -1821657447767235254L,
         5267058861250344491L,
         -1032724046849205982L,
         -7366850978128178673L,
         7808229695560008189L,
         417091843674452992L,
         6726494161075002825L,
         -5567850344223135350L,
         2676772373539518349L,
         -5969123388254768341L,
         -1549412455734037780L,
         -6503514505736543221L,
         -2217090733282321211L,
         300864567564890180L,
         -1906026094497263856L,
         793923811344299632L,
         -363975090408600070L,
         -7715268598600269532L,
         -8017827875953072510L
      };
      g = var2;
      Integer[] var3 = new Integer[43];
      h = var3;
      Object[] var4 = new Object[]{
         " =YH5N.4\u001e@2Uc5S\u0001lv\u0003\u0002\u0003\u007fo@\b2NRo\u0018\u007fj\u001fN\u0010['(#k\nN~\u001d?b\u0014Q??\u0004k/H4\u0015;F5l\u0017(\u001cP\u0006Ou0GVhI\t4Et=t9\f1\u0011\u001dJ\u0002;\u0013U\u001a\u0013\u0017\u000b/`\u0004q\u0004\u0000Nc\u0015j\u0002`AB-Y 7\u0010l8",
         "\"Fe\u001ew1)ItQ\n):N}\u0018",
         int.class,
         void.class,
         "{\b$F%sp\u00075\tYj\u007f\u00073Egz",
         "\u0012#\nW6w\f+\u0010\u0018~w\u0016!\b_wlV\u0012\u000eS|k\u001b#\bS",
         "i\u0007z\u0016\u0001Fg\u000e=\u001e\u0006]*\u000fp_)y7S\u0016=\u0000KVZ\u001a>XJj5-\u0013\u0006\u001aq[ 7?JH\u000e6)\fE1\n\u001fM\u0012gj\u000e0\u0003\\}G\r6\t]\u001fO\r,\u001f\u0006BL/\u001a)\u0006\\<W%\u001c\"\u001cg)c+]\u0019u1c1+Y<#;::Z\\\u001698\r\u001d3\u000el-0",
         boolean.class,
         "\u001a3%FR#\u0014:bNU8Y;/\u000f~\u000f\u0000\u0013nGpz8;N\u0018W\u000b\u00182ZMutA\u0011o@B\u001d\u0005a|_\u000e\"\u0015%c}r\t90mly\u00035a~Ay\u0003/\u0012lAZ\u001f\u00047_lz\u001b2!b\u0013v\u0005&4`jq{E1c}\r\u0015\u0003\u0006AG\\*C\u0003<fw)#oNfz",
         "\\A\bOVeWN\u0019\u00007k\\E\u001dZ",
         "P)\u001cgNv[&\r(\"uU$\u000fg\u000e",
         "Et\u001f\u001bL\"K}X\u0013K9\u0006|\u0015RB<Nsz@Sz_X~\u0017V:|k\u0001\u0012g.nV\u0000\u001fB!mrY.c9\u001b%|5]$baA3S\u001c\u001fTX\u0018J\u0015G^U\u0012b>N \u007f<A\u0007\u001ctU$S\u0000fC\u00033g\b}\u007fu\u0004I\u000eNKyN\u007f,]h\u0005\u001bNy@@cFB",
         "TQ\b\u000b3fZXO\u00034}\u0017Y\u0002B1b~\u0007\u0017\u0013\u0010f\u000b[\u0014\u0015\u0013e]}H\n4ot[k3\u0012]\u0001Xm.bONUw-6J\u0001DnP\u0011eC}l%\u0018btrU_\u000exLGh\u0000\u001c`_\u0002O\f\rS\u000fBK\u0010-gA]g\u000b+gcEH.\tG[\u0000W\u001f)^k\\G5\u001d",
         "\u000b>I\u001d)9\u00057\u000e\u0015.\"H6CT\u0019d%2^)*,.\u0017\u000e?\u0014`\u001e\u0011.8\u0002/T\u0003\u000b\u0005\u00143Q\u0016\u0006A(\u0013Q\u001e\u0005$\u0019c0\u000b5\u001a\u00057\u00143!\u001a4.\"\u0014PH\t2\u001f.\u0004\u0005,\u0003\u000f\u00171\b\u0013\u000e2\u0003\u001f;\u0012;#\u0001/*0\u0003.c\u0003<\u0006o\u0003\b\u0003\b\b7\u0007\u0015\u0003&p",
         "[\u0013pN\u0016WU\u001a7F\u0011L\u0018\u001bz\u0007\fWa\u0017)F\u001c\u0000\u0007\u001e(t)\u000fX&\nW\nytF:Z\bt\u000e\u0004-U\u0013]_>oS\u0016\u000bz4\tA6V\u0007O8\u0010Nr_\u0005\u000eb(Te\u000f\u0004P\u000fjX\u0014\u0013D\u0012YoGm\u001b'\u000f\u00008\u0018\u0012'\to\u0007\u000bo\u0005J^;+W\nl\u0002\u0014lEG",
         "TZc\u000e\"\u0018TZtR.\u0017N\u0011tL.\u0002I`%\u0015vG",
         long.class,
         "\u0005e8z3.\u000ej)5[.\u0000e:",
         float.class,
         "~\u001d>,Zr~\u001d)pV}dV)nVhc'{0\u0005+%\\)nVhc'{0\u0004*$",
         "Q\u0006CG\u0014IQ\u0006T\u001b\u0018FKMT\u0005\u0018SL<\u0006PJ\u0017",
         "_qm\b\u0000M_qzT\fBE:zJ\fWBK(\u0014_\u0014\u0004",
         "\u0016o#b\u000f'\u0016o4>\u0003(\f$4 \u0003=\u000bUf}PvM",
         "NpX\t\u001d9G~[@^4A~OBC2\u0003}@A\u00163_l\u001b`\u0000#ojSA\u0015$",
         "\u0016\u0018%tV8\u001f\u0016&=\u00155\u0019\u00162?\b3[\u0015=<]2\u0007\u0004f\u001dK\"7\u0002.<^%&\u001b!9^",
         "\f\\\u001e\n<\n\u000b\u0010CmiT\u001c\r\u0016*}\u001e\\\u0001\"?OEm?\u0015V1:\t\u001c\t\bsAJ]\u00023CHU\u0000,PI\u0006\n3(/F*|-5UH)n&N\u00036\u0006\t]\u001b4b\u0015\u000fV\u0018?j\u0011\b I\"K\u001fH\u0012>T^!H0\u000b\u0006A5\r#\u001f\u001cn\u0018T\u0011\u0003-w=wSr\u001fj\u001e[UL\rr\u001f0WJ\u0016j\u0019R\\J\u001dgx\n\tJ\u0002a\u001bNU\t\b\f",
         "2T\u0012.TT5\u0018OI\u0001\n\"\u001f\u000f.\u0018jV \f\u000b<\\S# sY\u007fT\u001a\u0017\u0017\u0015\u007fb\u001a?\u0016\u000bLb9<7XJD\u00047\u00034]n^/1\u000fI@\n\u001a5\u001adn\u0000\u0007t\u001e`rXE4^ZV_!1)^u_1\r\u001fLr\u0000\u0013'.bg8D\f5\u001b1\b\u0005$\nWC7~s\u001aL6\u0001\u001ctXCheD-\\Ic\u0006\u0000q\u001fC\u000e",
         "{rp\u0004k\r*j&D\u000bRzs-\u001bg`(1qE;7zo7\u0004lKhss\u0013\u000b[j25\u001c1\nrdu|",
         "\u007fYG\u0000'lp\u0017CYW\u007f'\u0000\u001fS>s\u001e\u000e\u001fC:\u0015|\u0016\u0007P3(zW\u0018\u0003W",
         "2\u0006Y\u001dOM5J\u0004z\u001a\u0013\"G\b#?\u0003J\fU\u001c\u0012N?NX#\u0010ctUj=\u000eSLqv\u0005<tVut\u0015\"N>ot<?svU\f+;\u0007T\bl\u000b%^rzg\u0013EnwrnK=c5\u0007QB\u001eZr\u000bK\u0000\u001a\u00054{Q=\u0015c\u007f\u0006S3#b7UN\u0017CsAL5FC_1PJ\u0001G\u000627\u000fB\u0004YoU\u0004B\u000fT\u000e\rQB\u0010RmI\r\u0001\u001a?",
         "CO\u0003{|#\u0005M\n.M`\u0012S&>$d\u0019/V51u\u001b\u0012Pt.&\u007f\u0015R?+z\u001d\u001eR4&\u001bEKR+ x\u0001\u0017\u0011!M",
         "9IYAz[>TVDG\u000e7PQ[\u0019\t7JU'+Y2]I]7\u001b=E8",
         "qS#D4XpJpYI\u0001l\u001f\u001d`&!{\u007f1}*\"q\t1\u0000\u0005\u0014xL!\u0006\u0013[?Z<{2\u000f\fU\u000e_v<~r\u0013Sv\u0001\u001fl%}\n\u0015/apm,9:c\u001cZ2#\tU<\u000754?V\u0013v\u0010\u0018\u0007b0Mq=\u001dV O.#+\u000e\u0013\u0003\u0015-+A~Q0$\u0005Wq?s\\;U ]x\\0XAQ \u000e{N*G/]y3",
         "zi02kt<k9gZ-=U>b5(+eY1+0(md7j/{\t",
         "\u0006>W6t`\b(\u0007m\u0013>\u0006%\f0\u007f\fTgWf/[\u0007$Q/saV<\u0007o\u0013",
         "#\u0002`S\u0011\u0016\"\u001b3NlO>Ns\u0018VnJ<~ZTh\\\rGA'mB\bYl\u001cLL\u00139\u0012VfB\u0003}F/@n\u0005kD PRYXpU{c\u001e`j\u0005Hs\u001bDh\niq\u0019fY<jH\u0010LN\u0007qiY]p\u001ec~'ED,gI\u001cBK\u000fDR>Bu\u0002Jw\u0005](VN*\roK\u0012\u0012i\u0007\u0002",
         "i?{\u0016v\u0012j&lX\u001fy\u0010%Wv~@;>;}\"\u0012*\u001dYc r\r:b\\z\u0013i\u001daUn\u0013\r\u001d<GVp%\u0003V\u001a`r\u001d\u0010oLbO\u0016cl\u001bQF\u001a:I]SQ\r2[{GP\u000b\r7m[N\u0014bd]mEh\u001eazOm:dW|_@\u001e\u001av\u001e_[4\u0011F'uO9=mCu\u001a68\u0006\u001d'P2<d\u0016'[?]",
         "\r%A1N\u0004\u0002eDw4\u0011\u0006zQ%4\u0000\u0006vZ#P\u0000Sy_H^\u000e\u000f{Q,^[\u0000~:'S[]q\u000b)\u0005\u0005\u0007\u001b",
         "pS7 \"#,H/s\u0013,m\u0002\u00056Mr(N$s*t.I,,\\\b;M\t>A-\u001dl*\u0002M*\u0019D*\u0010\"13_)\u001eIpyP\n1#s(j\"\fJ\"y\u0013r!T\r\u0018m!\no\u0010(t\u00020\"\u0011\n\u0016)\ti\u000e\"M4$u\u0004\u0019D\u0003tk\u00073K\u0012*rp3\u007f\u0004Nz.*B\"/a5(\u0015H",
         "\t\u0013MH1\u0000\n\nZ\u0006X_O\u0014m\u0004\u0007\u007fIMh3\u0004`w\u0018W46ee\f^\u0000\u0004uh-Q%*`]6j!\u001ba\r>UH4Zy\u001bI':Y\u000b\u0016\u000b8\u0007f\f6\u000f3\u0005ZPI[?6io\u001d\f!eB~\u000fN\u000ba\u0005z\u001at4<vN\fo\u000b4Su*~4\"CO\u0015ByfI\fLA\u0004&\u0000[\u000f0C<\u0001[\u001cS\u0007`BQq",
         "Ea)L>)\u0014y\u007f\f^vD`tS2D\u0016\"(\rf\u0013D{/U9(Jm\u007f\u000e^",
         "\u0005\u001ewO7>\u0006\u0017-S\u000f6@\u0015vLf5:C/Qi0XH/ZdQ",
         "\u0005\u001eO WJZJJ$/\u001f\u0019^J\u0007U\u0006Y)\u00051C+O\u0017n\u001bN@u6Q\"\u0014\niJm\u001c\u0014\u0016[*l\u0003l8Q\ft3e(g\fP!s8~\u000e\\#eDu\t\f\u0004b\u0017\u000f+O>R\u0010E)\u000f!p\u0007t\u001b\f\u0003i\u0019^\u001e|,\u0015JS\u0003j{m#g9Y\tb>n tC\u0015BN\u0014T!\u001eBE\u00195|H\u001aPJZ\u007fA@Lr",
         "\u00101pAV\u0014\u0006>#C+\u001a\u0013$z\u001dG(Aa#C\u001a\u007f\u0011fa\u0003Q\u0011\u001e&dE+",
         "\u001b\u001b|DW@\u001cW!#\b_[tyG\u001a_'\u0014`\u001bZCZT)L\u00192"
      };
      i = var4;
      String[] var5 = new String[45];
      var5[2] = "java/lang/Integer";
      var5[3] = "java/lang/Void";
      var5[7] = "java/lang/Boolean";
      var5[16] = "java/lang/Long";
      var5[18] = "java/lang/Float";
      j = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Skybox";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Changes vanilla sky rendering.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "StarsColor";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Sky Fog UBO";
   }

   public enum MioEnum0971 implements MioContract1193 {
      NONE("Vanilla"),
      OVERWORLD("Overworld"),
      FLAT("Flat"),
      END("End");

      private final String m$$IUkJFGodXteDvGQqImBCRMAJ3WsNITRtlTFN7akIVkiwV5h1RWu82ZdWDN0jL5bePjHAEbdna0HIyeh0GnOy4b9IBfPAfoUM9;

      MioEnum0971(String var3) {
         this.m$$IUkJFGodXteDvGQqImBCRMAJ3WsNITRtlTFN7akIVkiwV5h1RWu82ZdWDN0jL5bePjHAEbdna0HIyeh0GnOy4b9IBfPAfoUM9 = var3;
      }

      @Override
      public String getName() {
         return this.m$$IUkJFGodXteDvGQqImBCRMAJ3WsNITRtlTFN7akIVkiwV5h1RWu82ZdWDN0jL5bePjHAEbdna0HIyeh0GnOy4b9IBfPAfoUM9;
      }

      // $VF: synthetic method
      private static SkyboxModule.MioEnum0971[] m$$5bv2ILy3Y70RYNPkHiGbvYnY02aqFF9RKDALDDPGw2hArXlQBrsMPP64uUdNwn9oLiTMsHzFlYFd7sEYd2jqW4PBko5PJNetY() {
         return new SkyboxModule.MioEnum0971[]{NONE, OVERWORLD, FLAT, END};
      }
   }

   public record MioType0970(float a, float b, float c, float d, float e, float f) {
   }
}
