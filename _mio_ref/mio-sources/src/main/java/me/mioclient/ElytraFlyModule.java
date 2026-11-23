package me.mioclient;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1926;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.thread.ThreadExecutor;

public class ElytraFlyModule extends Module {
   private static MiddleClickModule m$$Cn8rntMGvjc640LyhnimWK2EpkzIKIsKUWNQX9QsV8uuBbqKm55IdgbZbfvsnbeNKy1VDI25LMqPMPd8aBIZo0z9uvmNixloO;
   private static ObstaclePasserModule m$$2uFwemYFyrLbvMWkyS9JDQJnFzfqC3ucFp0SBlFF8TKwiYqM1Pc3UC1SBSTZkauwZU9soZGbPfAjwmFt5sdQXOmUAS1ZxiftC;
   private static NoSlowModule m$$ZcWWFvQ0a07bUd7FWBw8eFz7suffPx3T7Z7LWtwHxVELfe0VSQkHAhSnHyfy3xNMHNb8ARPm2rOe7j6qcsRwHwZUskZlgU82h;
   private static AntiCheatModule m$$R7Ln69WXuGgrkx59afRRLGFxTimIFDW4b0IgbvNQst042kSusHM02N89WBuVSfpGx32acojIt5I1OMSzTpefhwXEdIPK0gk6Q;
   public static boolean hook = false;
   public MioType0042 m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
   public MioType0042 m$$oNnjccJ9By317Nj4HroWn9TUeZ1uOGo4tGnzYC7JLTMM26VbIVby8RjXMLXDDnQQgTvaRsttGNQqQuz9J7mZXLvkxmM8fGb3P;
   public MioType0042 m$$ugwYy0oV6gTaZahUgmM2dHUQv8YLzvFLPE1TVVDTJqICzoLASjkPGxHnybKcPojM2vWAzOQiBtD6nzA45RFNGcoto4xrx5WFs;
   public MioType0042 m$$1xzsj3Oj6Ma8oEyxdkcHlvc9T2nPLBzHjtQbCwn0kqtUzXhETJdMH6RIgstgNgiEYQi38IfSva3dJAqRxuk6gmBoVLN6JQ7pO;
   public MioType0042 m$$BKpwHUbyMqZ7uLi5cK8WPrjQrl0YZmfZX5jR0XjW5GlCNXdMhAeBIW122LcLAxMnWWQoPn3iqW8lUPiuEmjJyLToZeHurXWJK;
   public MioType0042 m$$KJq0hdlyBDBlh1mK4PCexp27V0EFnwe594L6AfQxAGhOb16gE8RitX1rusoE3tRTjhFRciY2ljatUb8JISwGpZllPNIRF1aLy;
   public MioType0042 m$$jjfxVmSOutQPXAXkpoQScRrkAEmMxXb5Kps3p85sXkt4AYgO0rJpOYqQlGg3NSNCP6LfE7WA5tYuzsKEGGLNxO1yeIeIspSlt;
   public MioType0042 m$$p74H7CP6KoTrTqDC6UTEuz95LrLFEzoHkoWqRWuMt3yAbyzivGbUosZldNwyjYQQ0xo2hScGc1dWDzHfl27znpmWJIZc0F9V6;
   public MioType0042 m$$gRcVksGh8FNV8cHti9vtwG2LJLxhBQ8vtVbmZWSJgWBPzUjws0ut4DkAkMHur9pvJkRgIbS8iomAtrUB1w8NqGBAMfNNxEoVK;
   public MioType0042 m$$Ag3ZUMCbgcNuAO2WCv6OLDgo2lkEwbpnl8AXLRHzaOO8vSRJ8uVWSO8iPxuvkhpmGlq9mEEVbjMoHssBDDnReb9GDFlTbhFZB;
   public MioType0042 m$$43mHy7YnwvrdxVDTeOCH8fTzMyiFXtLZVb5lTGOJUdsP0uuU7yQlvMz53Gkq9zciYdi4zQ4zRslPi5AdcmdCI8wkQZq8yBbvj;
   public MioType0042 m$$tXxnbElKMpci9Ze6Gq6gYfBpMOlWRXXYd7n79lHgpYy6YPbxc7YVH9Vv67Mlxwcc4AUKQTwVAfpft4Vrexp9YIS3euxVMfCXk;
   public MioType0042 m$$UWYfSEReviI4w2zfLBVT6adAWEivNhrqozPAg4gLBVpzIQ9Rmyb5IiGgwyMmYG16y4da1Qz71tX33r1NV8T1OSQ7AgVNFlKhP;
   public MioType0042 m$$1yeC4VNuG6GuWbqL1IkOv7UKKvCUvmABwrT4BUeb36ySzbCx5VZmwqylnVO6ZZIMJyjsGs1eOGRgLYhinjU5ppPI1YmFsJC05;
   public MioType0042 m$$UIKb97YpDuDAqF4SOyMGvuExhMPt1LBjdSJM4Pm8EVxhZGSvH91K2wNkXGMdK2joyHdzzDYFRWb9CDFUljT46Qtrkfv4OETOK;
   public MioType0042 m$$pzl11RoTC7p23CQPBP1aXJkaQzvtLWNqKgeyz0nqI7Nhbhlm7wDFiPVEp8sW3zJcu6iGLERLjxzyg6iDy1IF8CEEXF2Hgxws9;
   public MioType0042 m$$FvPkjm2EbWQ975kMBTXzyyboBcWwsdzNTTiPjrUns5oAkf9Tu1KswsaGpw4v1myhwzHm99B1c4oRccvwHYEShG8JstkcVaBEB;
   public MioType0042 m$$sEVOnZnrtMqeEJr3lHF168B5fYoxGP3JVc6uVqxtfyRTcdoUS73ABDstc3CSQGBcHS6lYo6PtrkvO0VyN7FJsaTGeCSmLn6yq;
   public MioType0042 m$$7AXwnVx2RBFlEq1jOm2tEyhJYeOXzPIZG15yiVEzteGNVpCP0wqbNhM3y3g21THCkNA0mjKPSbQnbwMac5SQOI1JzQRlNIFF2;
   public MioType0042 m$$4ZuJB8fOwSwg66ayd3tWbpPgEQb1K87ZvdZOzZwVs2dD2GgzwD9TyxN9YuHk4loaO21SlUjFUxWiadRKBcIBKlgUkhsF09utu;
   public MioType0042 m$$5jRuOyCZ7HaMwb1cdbvs5dB3uCsbv6wL6Fs09JFxhAIA7MoI2XKIShZA23H2qDeRUqpaSJTERkg4TjdpRqAvqy1IUBYgTKsn8;
   public MioType0042 m$$weXH9Yye94K28GDuQRMxqcBAFRMlywclgVrrOoEeEg63FoFHMVbzxgAZRe2nNcVWs5GRRJlUpQ5OWbpRvk8bzy0C0A5JSwuE1;
   public MioType0042 m$$4hPPXa2S3lYjESvhrfSXMhB2lnD6IU5XSmne5T51LcWApLCemvKrPeYhhZvETtzLe1LQpI1xFBqW0pfeGZfGIwZrrFKVivw9l;
   public MioType0042 m$$poxdbws0ki83SglPwbR1Uhg69TWSwCRvkqJ6PcEBUsvTn4BjAvwQogw38F2dNKjdKx4NIHxinlSPYo86ajFnRMKySHuTTuW6y;
   public MioType0042 m$$rsx1Ff96icUaZGoLtnRmZbvoTeIpqKyITABILLzOqfkV4MCXOnELl1wmMJ9OOibG0nGKRWN3EjBx9PJr6HRkYESeI1Vckmud9;
   public MioType0042 m$$teQuzGrXPCKk22yXY1E0o4osgGKzmsJpEr3fVKGMhMs8SaWEYz55p9HtUkA2KAxXqEkFpM8u0fGI9OET8KdXJ0nhU4yrZbadw;
   public MioType0042 m$$yRgXZh9At5i6bM4zVS8CvkXtMSlg1b3VSatVo4LjTxDTbFOTJ3vXrBGvGAH6GKpfaNi9PipHF9d2Gide2fcQGz4rohOyk1ito;
   public MioType0042 m$$24vWoREStKA5LCS9p6yHh8hvUl0tozDa9vCCfWkrVRFM97jmAC1mim4F42tYUfiS6G1OCBnQ4c9UcvA20Zglt0sE2CxpJEA3W;
   public MioType0042 m$$GKJMFsLyx2hkvqmSPv9NU3A8uNSPjqN2IPGKZcYJ2QxWUw5a7pyjbrTNkhDuAaXXQvEMpwbJp0aF8lqSmQp0sZbXoDlY8Pp7f;
   public MioType0042 m$$G5j29wBhXVlL4rZEAgU3XIFcR43ivx60jjsU7A2JL8Oe8sCbaXZX1Gr88hKTLArKc52FHeyyj9KsPO5qEg5qiTH2JP3hlG0GN;
   public MioType0042 m$$ndAaql0WMmB1Ic2V6pRaSgNd1GJDvkSmF3RC8RRcUvizHWzmM30dQr9yrbnSsFfDcxsRe0weP7FDab9D6pzMWCN5Ill3Atifd;
   public MioType0042 m$$RqxzHUHNi5pgSryhyhQ83Fz9caUfuUbRO2dYaVYivoyILro7RrSJ7WKv9TPfht6qs2odIWpRiNpINek4L7VNcqBWP0ZQCLRDS;
   public MioType0042 m$$NB7gfc8SmkEqVkXSRp9KLcIVuNr9sCEFPphaKhmOh8Rp2fslnKpnCrCVVn4JxTKqDTbs4NVdNjLDZRMt1bAq7qXbciWzOsthY;
   public MioType0042 m$$uHky7W44X2pHcZSdBJP8DotZwBDCpTDtHqtmBvhbvSjdRee8oETyZzDlbZX3mh13x3TUdajBOuNjjuAvefpjRvmVEzTnNrZle;
   public MioType0042 m$$uda5MRvcqw8Ry2iXqt7BsBQKgxAhxN8kPd586Sv7IIJ6XN1spNJVhCH93io2JbAEkTW2MDmRxxdfFelGoYMUzmtY31qyjAj2N;
   public MioType0042 m$$wSGEEEiL1wrSC6vDpCfDVvcDpTdQMYhbvJSzyU0ydCszakauVPPqK0V75pAVLStX2U2WJag0bbR9u2zNjEHEt67xsO4dXLQg0;
   public MioType0042 m$$lWkUXpPu6FRumTw1o5g636VLhaK1rDTS1nN4rVdrbu8M7QazX5kru0IFwFSWjM1AiB964g6WMAACiaH3oL8dDi0BdPv5Hf0jy;
   public MioType0042 m$$q6MdNrwYgjoNk8zsVk90267RtJIOVeoocuI4Pu0hHzi1KJb9cg9VovrMAsJzwg3LRs288O1riyPkkXxrGGDja86maTnG7lPzE;
   public MioType0042 m$$1B9Pnbw2Wc4vFzHz5KOXaFsPTpNtBFmqIZER4WN0CJweXRMrv8XrHqmGork7Qwcr2qm5g1BMLuHv3fSRCdE7oK9pGCsrumgk7;
   public MioType0042 m$$nZW2aqpJF5sMaRgG8qS3TvETLzPxNWh6Ogs1A6HGtvyplyXtWxKVvniwJT2tvhgwKqPx2XOPvVBL1vLeM6ygyM3Ptq4mM5vkT;
   public MioType0042 m$$44M5hbLlidMHPjJVqBeJNcdW5MbwnhcwOUc3tU2lLkOhbVTKg9GS7MjZOtMXMarnXtE82xeuAvSI7uMkJq36rghsC7w0XQR9c;
   public MioType0042 m$$fmreeyBqd0qaiD0EyHuccVLcH4CUmwPvPkxTo599gHKEDNhO7xqGrld8kBxliWuVO8VkZBHfQA2RLrOeoBoGrX4tZ4q82IcPz;
   public MioType0042 m$$JDFx6MRLU7mlvoSB2q4e6O0nOjoXwweSc3QSILUhWEKW3qgh6jwnZhgjEMzEaWN8e7s3g1aWufQaeFanQN5g9tBRwitJFlZnd;
   private final MioType0425 m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
   public final MioType0557 m$$Ks0HpRlJsymywol4sm6wCJzCMUld3B0IUyypVKkwv5ivYNGxyDWpjLnnHD7HqBMmm4bgsQSXIXpz83yGI4WtTsjFbhbjJfejM;
   public final MioType0557 m$$gNYFKc0GYvWEvpxR8kjMecaN3WUv84unEczTEMJbbHRb3xKgMspVyQFDvwoUhju2oY5wL9TIoBfDY8pJPMQMJVlpby3GVSrBc;
   private final MioType0557 m$$5ue8uPCQRuaqBBhHnXqafnfgrq0BUCawqvIhXflUA3eCREHRrV7Ri9Flh0Q1FOtZkfwy5uDA8IbG6IFlsxCvvfmbtiktxCft7;
   public final MioType0557 m$$HwgHW5FdgrpCZU6Ma6yNu2nXlk5hIsinkkfmnseQjUSp0mQprM5bkktCvXuRvrEOIErQg2oEiiFGIk5Ir6FIcis23dQjg7za7;
   private final MioType0557 m$$6UekIGBWtKDIaPwn7GMt1KhIuSM9gCxtv8aivlaqcZUiUrQfTfqExbkRxsF9TjfY49atQEyZR4lfZl4nx6Awtropu5SSGBf5F;
   private final MioType0557 m$$l4qD1nk9NJKL6e2bv2hYSJ2NDqFzuu93WVhzZLta2Z489OMMysXd5YDmVRsnBioE6ayqjEKMWDy3ItBcuX105nJlb3EH1IYZQ;
   public boolean m$$GRNBY9IulFDjFgbgvrCbcoz3H74tPRdC7pe1bHKrRyXEBCXy4Qxe1os2x6A4wNArwjFDrAemqdf7vCJA9f8IPLNvdJPNLKRor;
   public boolean m$$DjalWFIWazWD47U4WZ0o6VV4mBvxvUjMaRWhfAqQYDeuUXh12jJ1HlWwwzfOGssQfmKJGmUy8SssPFXJZVAbDs8CjoLBk2V81;
   private boolean m$$v3ZRk7CitykYJ6n95DrPe6S8HMS8ZkXZn9uCfw3mHOuqoe2wtxsIqqoii1o0zsshb7BoLZ6RLlYqGELQ63i9Y5bmJhzwes8JJ;
   private boolean m$$tboES8TVd8b1iV5rf1AO4O5X9M9WDaVJhk6fONX2wEr7JS7jEXzVIvIy4QphyovFEGR8q3nLhxkcIU1njL5yAg5izWCGjYLFO;
   private boolean m$$0w86jnE2He7BeNMkJK1PRVpEqk9RAlgDzDbgDwTAo06j2HV2YJifleDc1isFSCeTuFEoDRNwajChIXTjBksaS2l9s9YdubwdO;
   private boolean m$$uffgqk20hEYCSWNCyDORtfl4kX3vJQvEFPc5MCT4QDOsNdnneZlXQL6RQUsSvOF1RhmsEKe0bJgrHkW9fpxIlTKY3GX390egg;
   private boolean m$$KV0LWdaGhu3IEDO9LAAOpTnpMnZbG3C6Z8ms9bkwG1TOjuDOBuMbuUVMOPHKvIUHiT3kQsac5tyobVSEBjOTmjCMdAF0Prwkz;
   private ElytraFlyModule.MioEnum0821 m$$AvrpavGI85CBaMvX5mgmoF97VygscLzjXRHZeDcqX9zYMHtOVkkWuUYPsq3ePfwTzzV2JVqXvCKFndc2dbgrxFEUP1aECzTCS;
   private static int protectionSeed = 1017011952;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ElytraFlyModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT, recoveredText$2());
      ElytraFlyModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0 = new MioType0425(
         this.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t
      );
      this.m$$Ks0HpRlJsymywol4sm6wCJzCMUld3B0IUyypVKkwv5ivYNGxyDWpjLnnHD7HqBMmm4bgsQSXIXpz83yGI4WtTsjFbhbjJfejM = new MioType0557();
      this.m$$gNYFKc0GYvWEvpxR8kjMecaN3WUv84unEczTEMJbbHRb3xKgMspVyQFDvwoUhju2oY5wL9TIoBfDY8pJPMQMJVlpby3GVSrBc = new MioType0557();
      this.m$$5ue8uPCQRuaqBBhHnXqafnfgrq0BUCawqvIhXflUA3eCREHRrV7Ri9Flh0Q1FOtZkfwy5uDA8IbG6IFlsxCvvfmbtiktxCft7 = new MioType0557();
      this.m$$HwgHW5FdgrpCZU6Ma6yNu2nXlk5hIsinkkfmnseQjUSp0mQprM5bkktCvXuRvrEOIErQg2oEiiFGIk5Ir6FIcis23dQjg7za7 = new MioType0557();
      this.m$$6UekIGBWtKDIaPwn7GMt1KhIuSM9gCxtv8aivlaqcZUiUrQfTfqExbkRxsF9TjfY49atQEyZR4lfZl4nx6Awtropu5SSGBf5F = new MioType0557();
      this.m$$l4qD1nk9NJKL6e2bv2hYSJ2NDqFzuu93WVhzZLta2Z489OMMysXd5YDmVRsnBioE6ayqjEKMWDy3ItBcuX105nJlb3EH1IYZQ = new MioType0557();
      MioType0042 var10000 = this.m$$43mHy7YnwvrdxVDTeOCH8fTzMyiFXtLZVb5lTGOJUdsP0uuU7yQlvMz53Gkq9zciYdi4zQ4zRslPi5AdcmdCI8wkQZq8yBbvj;
      String var10001 = recoveredText$3();
      int var4 = 1473752668;
      String var3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var3, var4);
      var10000 = this.m$$4hPPXa2S3lYjESvhrfSXMhB2lnD6IU5XSmne5T51LcWApLCemvKrPeYhhZvETtzLe1LQpI1xFBqW0pfeGZfGIwZrrFKVivw9l;
      var10001 = recoveredText$4();
      int var7 = 1473752668;
      String var6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var6, var7);
      var10000 = this.m$$GKJMFsLyx2hkvqmSPv9NU3A8uNSPjqN2IPGKZcYJ2QxWUw5a7pyjbrTNkhDuAaXXQvEMpwbJp0aF8lqSmQp0sZbXoDlY8Pp7f;
      var10001 = recoveredText$5();
      int var10 = 1473752668;
      String var9 = var10001;
      MioType0042 var8 = var10000;
      var8.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var9, var10);
      var10000 = this.m$$uHky7W44X2pHcZSdBJP8DotZwBDCpTDtHqtmBvhbvSjdRee8oETyZzDlbZX3mh13x3TUdajBOuNjjuAvefpjRvmVEzTnNrZle;
      var10001 = recoveredText$6();
      int var13 = 1473752668;
      String var12 = var10001;
      MioType0042 var11 = var10000;
      var11.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var12, var13);
      var10000 = this.m$$jjfxVmSOutQPXAXkpoQScRrkAEmMxXb5Kps3p85sXkt4AYgO0rJpOYqQlGg3NSNCP6LfE7WA5tYuzsKEGGLNxO1yeIeIspSlt;
      var10001 = recoveredText$7();
      MioEnum0731 var16 = MioEnum0731.MAX;
      String var15 = var10001;
      MioType0042 var14 = var10000;
      var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16);
      var10000 = this.m$$p74H7CP6KoTrTqDC6UTEuz95LrLFEzoHkoWqRWuMt3yAbyzivGbUosZldNwyjYQQ0xo2hScGc1dWDzHfl27znpmWJIZc0F9V6;
      var10001 = recoveredText$8();
      MioEnum0731 var19 = MioEnum0731.MAX;
      String var18 = var10001;
      MioType0042 var17 = var10000;
      var17.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18, var19);
      var10000 = this.m$$uda5MRvcqw8Ry2iXqt7BsBQKgxAhxN8kPd586Sv7IIJ6XN1spNJVhCH93io2JbAEkTW2MDmRxxdfFelGoYMUzmtY31qyjAj2N;
      var10001 = recoveredText$9();
      int var22 = 1473752668;
      String var21 = var10001;
      MioType0042 var20 = var10000;
      var20.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var21, var22);
      var10000 = this.m$$lWkUXpPu6FRumTw1o5g636VLhaK1rDTS1nN4rVdrbu8M7QazX5kru0IFwFSWjM1AiB964g6WMAACiaH3oL8dDi0BdPv5Hf0jy;
      var10001 = recoveredText$10();
      int var25 = 1473752668;
      String var24 = var10001;
      MioType0042 var23 = var10000;
      var23.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var24, var25);
      MioType0425 var54 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      ElytraFlyModule.MioEnum0824 var68 = ElytraFlyModule.MioEnum0824.BOOST;
      MioType1374 var28 = new MioType1374(this);
      ElytraFlyModule.MioEnum0824 var27 = var68;
      MioType0425 var26 = var54;
      var26.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var27, var28);
      MioType0425 var55 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      ElytraFlyModule.MioEnum0824 var69 = ElytraFlyModule.MioEnum0824.CONTROL;
      MioType1032 var31 = new MioType1032(this);
      ElytraFlyModule.MioEnum0824 var30 = var69;
      MioType0425 var29 = var55;
      var29.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var30, var31);
      MioType0425 var56 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      ElytraFlyModule.MioEnum0824 var70 = ElytraFlyModule.MioEnum0824.PACKET;
      MioType1061 var34 = new MioType1061(this);
      ElytraFlyModule.MioEnum0824 var33 = var70;
      MioType0425 var32 = var56;
      var32.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33, var34);
      MioType0425 var57 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      ElytraFlyModule.MioEnum0824 var71 = ElytraFlyModule.MioEnum0824.STRICT;
      MioType0848 var37 = new MioType0848(this);
      ElytraFlyModule.MioEnum0824 var36 = var71;
      MioType0425 var35 = var57;
      var35.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var36, var37);
      MioType0425 var58 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      ElytraFlyModule.MioEnum0824 var72 = ElytraFlyModule.MioEnum0824.BOUNCE;
      MioType1069 var40 = new MioType1069(this);
      ElytraFlyModule.MioEnum0824 var39 = var72;
      MioType0425 var38 = var58;
      var38.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var39, var40);
      MioType0425 var59 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      ElytraFlyModule.MioEnum0824 var73 = ElytraFlyModule.MioEnum0824.NEWGRIM;
      MioType1758 var43 = new MioType1758(this);
      ElytraFlyModule.MioEnum0824 var42 = var73;
      MioType0425 var41 = var59;
      var41.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var42, var43);
      MioType0425 var60 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      ElytraFlyModule.MioEnum0824 var74 = ElytraFlyModule.MioEnum0824.VANILLA;
      MioType0226 var46 = new MioType0226(this);
      ElytraFlyModule.MioEnum0824 var45 = var74;
      MioType0425 var44 = var60;
      var44.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45, var46);
   }

   @Override
   public void onEnable() {
      MioType0557 var1 = this.m$$HwgHW5FdgrpCZU6Ma6yNu2nXlk5hIsinkkfmnseQjUSp0mQprM5bkktCvXuRvrEOIErQg2oEiiFGIk5Ir6FIcis23dQjg7za7;
      var1.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
      this.m$$GRNBY9IulFDjFgbgvrCbcoz3H74tPRdC7pe1bHKrRyXEBCXy4Qxe1os2x6A4wNArwjFDrAemqdf7vCJA9f8IPLNvdJPNLKRor = true;
      ElytraFlyModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var4 = 1537506874;
         MioType0425 var3 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
         MioType0207 var5 = (MioType0207)var3.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var4);
         var5.onEnable();
         this.m$$uffgqk20hEYCSWNCyDORtfl4kX3vJQvEFPc5MCT4QDOsNdnneZlXQL6RQUsSvOF1RhmsEKe0bJgrHkW9fpxIlTKY3GX390egg = true;
         int var7 = -1036018400;
         MioType0557 var6 = this.m$$l4qD1nk9NJKL6e2bv2hYSJ2NDqFzuu93WVhzZLta2Z489OMMysXd5YDmVRsnBioE6ayqjEKMWDy3ItBcuX105nJlb3EH1IYZQ;
         var6.reset(var7);
      }
   }

   @Override
   public void onDisable() {
      ElytraFlyModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var3 = 1537506874;
         MioType0425 var2 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
         MioType0207 var4 = (MioType0207)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
         var4.onDisable();
      }

      int var6 = -1036018400;
      MioType0557 var5 = this.m$$Ks0HpRlJsymywol4sm6wCJzCMUld3B0IUyypVKkwv5ivYNGxyDWpjLnnHD7HqBMmm4bgsQSXIXpz83yGI4WtTsjFbhbjJfejM;
      var5.reset(var6);
   }

   @Override
   public String getInfo() {
      try {
         MioType0042 var2 = this.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         ElytraFlyModule.MioEnum0824 var3 = (ElytraFlyModule.MioEnum0824)var2.getValue();
         return MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var3.getName());
      } catch (Exception var4) {
         return null;
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((LivingEntity)var2).isGliding()) {
         this.m$$GRNBY9IulFDjFgbgvrCbcoz3H74tPRdC7pe1bHKrRyXEBCXy4Qxe1os2x6A4wNArwjFDrAemqdf7vCJA9f8IPLNvdJPNLKRor = true;
      }

      int var4 = 1537506874;
      MioType0425 var3 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      MioType0207 var10000 = (MioType0207)var3.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var4);
      MioType0320 var6 = var1;
      MioType0207 var5 = var10000;
      var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerActionC2SPacket var2) {
         PlayerActionC2SPacket var5 = var2;
         if (var5.getAction() == Action.RELEASE_USE_ITEM) {
            AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
            int var7 = -780296236;
            AntiCheatModule var6 = var10000;
            if (var6.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var7)) {
               int var9 = -1036018400;
               MioType0557 var8 = this.m$$5ue8uPCQRuaqBBhHnXqafnfgrq0BUCawqvIhXflUA3eCREHRrV7Ri9Flh0Q1FOtZkfwy5uDA8IbG6IFlsxCvvfmbtiktxCft7;
               var8.reset(var9);
            }
         }
      }

      int var11 = 1537506874;
      MioType0425 var10 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      MioType0207 var14 = (MioType0207)var10.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var11);
      MioType1552.MioType1555 var13 = var1;
      MioType0207 var12 = var14;
      var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1139 var1) {
      int var3 = 307814232;
      ElytraFlyModule var2 = this;
      if (var2.m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx(var3)) {
         if (!this.m$$v3ZRk7CitykYJ6n95DrPe6S8HMS8ZkXZn9uCfw3mHOuqoe2wtxsIqqoii1o0zsshb7BoLZ6RLlYqGELQ63i9Y5bmJhzwes8JJ) {
            ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            MioType1139 var4 = var1;
            Hand var6 = var4.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
            ClientPlayerEntity var5 = var10000;
            ItemStack var11 = ((LivingEntity)var5).getStackInHand(var6);
            Item var8 = Items.FIREWORK_ROCKET;
            ItemStack var7 = var11;
            if (var7.isOf(var8)) {
               int var9 = 2103672663;
               if (!MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var9)) {
                  this.m$$DjalWFIWazWD47U4WZ0o6VV4mBvxvUjMaRWhfAqQYDeuUXh12jJ1HlWwwzfOGssQfmKJGmUy8SssPFXJZVAbDs8CjoLBk2V81 = true;
                  MioType1139 var10 = var1;
                  var10.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
               }
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -300)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      int var3 = -983183308;
      MioType1463 var2 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
      if (var2.m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO(var3) > 2) {
         int var5 = -1036018400;
         MioType0557 var4 = this.m$$l4qD1nk9NJKL6e2bv2hYSJ2NDqFzuu93WVhzZLta2Z489OMMysXd5YDmVRsnBioE6ayqjEKMWDy3ItBcuX105nJlb3EH1IYZQ;
         var4.reset(var5);
      }

      int var7 = -187730346;
      ElytraFlyModule var6 = this;
      var6.m$$R4bQeqRUCFcw3uaYet075iwaXwBUsZcHYzWGeUkYGGKdUt6Hg5krcnYRxPuZlxeeGYO2Us5FmZtwjy5YPcYjMOrW7XBzQ7WnP(var7);
      int var9 = 1537506874;
      MioType0425 var8 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      MioType0207 var10000 = (MioType0207)var8.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var9);
      MioType1257 var11 = var1;
      MioType0207 var10 = var10000;
      var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof EntitySpawnS2CPacket var2) {
         EntitySpawnS2CPacket var5 = var2;
         if (var5.getEntityType() == EntityType.FIREWORK_ROCKET) {
            EntitySpawnS2CPacket var6 = var2;
            double var10002 = var6.getX();
            EntitySpawnS2CPacket var7 = var2;
            double var10003 = var7.getY();
            EntitySpawnS2CPacket var8 = var2;
            Vec3d var20 = new Vec3d(var10002, var10003, var8.getZ());
            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var11 = ((Entity)var9).getEntityPos();
            Vec3d var10 = var20;
            double var10000 = var10.squaredDistanceTo(var11);
            long var12 = 4630263366890291200L;
            if (var10000 <= 36.0) {
               int var15 = -1036018400;
               MioType0557 var14 = this.m$$5ue8uPCQRuaqBBhHnXqafnfgrq0BUCawqvIhXflUA3eCREHRrV7Ri9Flh0Q1FOtZkfwy5uDA8IbG6IFlsxCvvfmbtiktxCft7;
               var14.reset(var15);
            }
         }
      }

      int var17 = 1537506874;
      MioType0425 var16 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      MioType0207 var21 = (MioType0207)var16.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var17);
      MioType1552.MioType1554 var19 = var1;
      MioType0207 var18 = var21;
      var18.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var19);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -200)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1362 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      MioType0207 var10000 = (MioType0207)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      MioType1362 var5 = var1;
      MioType0207 var4 = var10000;
      var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      MioType0207 var10000 = (MioType0207)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      MioType0515 var5 = var1;
      MioType0207 var4 = var10000;
      var4.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var5);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1407 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      MioType0207 var10000 = (MioType0207)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      MioType1407 var5 = var1;
      MioType0207 var4 = var10000;
      var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      MioType0207 var10000 = (MioType0207)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      MioType0510 var5 = var1;
      MioType0207 var4 = var10000;
      var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0855 var1) {
      int var3 = -1689524032;
      ElytraFlyModule var2 = this;
      if (var2.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var3)) {
         MioType0042 var4 = this.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var4.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE) {
            boolean var6 = true;
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((LivingEntity)var5).setSprinting(var6);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0624 var1) {
      int var3 = 307814232;
      ElytraFlyModule var2 = this;
      if (var2.m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx(var3)) {
         MioType0624 var4 = var1;
         if (var4.m$$RyAE38BOrINSpo9iQupvmTAu1xJetZHiEbrlztw9cnztLUV7RgjmTgHpsUTH1fVQ7qsacqaGK9lljFNsPH7a0YN2m4AhdeBEA() != null) {
            MioType0624 var5 = var1;
            SoundInstance var6 = var5.m$$RyAE38BOrINSpo9iQupvmTAu1xJetZHiEbrlztw9cnztLUV7RgjmTgHpsUTH1fVQ7qsacqaGK9lljFNsPH7a0YN2m4AhdeBEA();
            if (var6.getId() != null) {
               MioType0624 var7 = var1;
               SoundInstance var8 = var7.m$$RyAE38BOrINSpo9iQupvmTAu1xJetZHiEbrlztw9cnztLUV7RgjmTgHpsUTH1fVQ7qsacqaGK9lljFNsPH7a0YN2m4AhdeBEA();
               Identifier var9 = var8.getId();
               String var10000 = var9.toString();
               String var11 = recoveredText$11();
               String var10 = var10000;
               if (var10.contains(var11)) {
                  MioType0624 var12 = var1;
                  var12.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1144 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      MioType0207 var10000 = (MioType0207)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      MioType1144 var5 = var1;
      MioType0207 var4 = var10000;
      var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      MioType0207 var10000 = (MioType0207)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      MioType0516 var5 = var1;
      MioType0207 var4 = var10000;
      var4.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1470 var1) {
      MioType1470 var2 = var1;
      PlayerInput var3 = var2.m$$hj5oyKTZFzggN0KaFF0r24SH0jWRq33IpInpLwM69svQenG6ybdNhzrLPJM0YhlUtpzSxzQcnW8dZTR6YnMFhrWa698wr3sqq().playerInput;
      this.m$$tboES8TVd8b1iV5rf1AO4O5X9M9WDaVJhk6fONX2wEr7JS7jEXzVIvIy4QphyovFEGR8q3nLhxkcIU1njL5yAg5izWCGjYLFO = var3.jump();
      MioType1470 var4 = var1;
      PlayerInput var5 = var4.m$$hj5oyKTZFzggN0KaFF0r24SH0jWRq33IpInpLwM69svQenG6ybdNhzrLPJM0YhlUtpzSxzQcnW8dZTR6YnMFhrWa698wr3sqq().playerInput;
      this.m$$0w86jnE2He7BeNMkJK1PRVpEqk9RAlgDzDbgDwTAo06j2HV2YJifleDc1isFSCeTuFEoDRNwajChIXTjBksaS2l9s9YdubwdO = var5.sneak();
      int var7 = 211687713;
      ElytraFlyModule var6 = this;
      if (var6.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var7)) {
         label41: {
            MioType0042 var8 = this.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
            if (var8.getValue() == ElytraFlyModule.MioEnum0824.PACKET) {
               MioType0042 var9 = this.m$$4hPPXa2S3lYjESvhrfSXMhB2lnD6IU5XSmne5T51LcWApLCemvKrPeYhhZvETtzLe1LQpI1xFBqW0pfeGZfGIwZrrFKVivw9l;
               Boolean var10 = (Boolean)var9.getValue();
               if (!var10 || !this.m$$tboES8TVd8b1iV5rf1AO4O5X9M9WDaVJhk6fONX2wEr7JS7jEXzVIvIy4QphyovFEGR8q3nLhxkcIU1njL5yAg5izWCGjYLFO) {
                  ElytraFlyModule var14 = this;
                  MioType1530 var13 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
                  var13.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var14);
                  break label41;
               }
            }

            int var12 = -2060279941;
            ElytraFlyModule var11 = this;
            var11.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var12);
         }

         if (this.m$$AvrpavGI85CBaMvX5mgmoF97VygscLzjXRHZeDcqX9zYMHtOVkkWuUYPsq3ePfwTzzV2JVqXvCKFndc2dbgrxFEUP1aECzTCS != null) {
            ElytraFlyModule.MioEnum0821 var15 = this.m$$AvrpavGI85CBaMvX5mgmoF97VygscLzjXRHZeDcqX9zYMHtOVkkWuUYPsq3ePfwTzzV2JVqXvCKFndc2dbgrxFEUP1aECzTCS;
            switch (var15.ordinal()) {
               case 0:
                  int var18 = -2001240675;
                  boolean var17 = false;
                  MioType1739 var16 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                  var16.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var17, var18);
                  this.m$$AvrpavGI85CBaMvX5mgmoF97VygscLzjXRHZeDcqX9zYMHtOVkkWuUYPsq3ePfwTzzV2JVqXvCKFndc2dbgrxFEUP1aECzTCS = ElytraFlyModule.MioEnum0821.TAKEOFF;
                  break;
               case 1:
                  int var21 = -2001240675;
                  boolean var20 = true;
                  MioType1739 var19 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                  var19.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var20, var21);
                  this.m$$AvrpavGI85CBaMvX5mgmoF97VygscLzjXRHZeDcqX9zYMHtOVkkWuUYPsq3ePfwTzzV2JVqXvCKFndc2dbgrxFEUP1aECzTCS = ElytraFlyModule.MioEnum0821.POST;
                  break;
               case 2:
                  int var24 = -2001240675;
                  boolean var23 = false;
                  MioType1739 var22 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                  var22.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var23, var24);
                  this.m$$AvrpavGI85CBaMvX5mgmoF97VygscLzjXRHZeDcqX9zYMHtOVkkWuUYPsq3ePfwTzzV2JVqXvCKFndc2dbgrxFEUP1aECzTCS = null;
            }
         }
      }
   }

   public MioType0207 m$$hzdbPl8CtamTN2BJ3UaD5y687PChIsLYee1FoWPxgi8Af2lkwSNG9KkKAXRr7SruZrQYbLolz518IalFqvLsCJ1q6vot27OjX(int var1) {
      int var3 = (1537506360 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
      MioType0425 var2 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      return (MioType0207)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
   }

   private void m$$kMQa1tv8ggLhgKLFcvhqZVCkcuLQiSg7Jb3u8Ys8pcgZex7aCnn3DsiAsqrN7nsKT9ejSrgIKctDKMgNfuUcqXpBFxhZEDQ8j(int var1) {
      int var5 = (-1717930106 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      long var3 = 500L;
      MioType0557 var2 = this.m$$HwgHW5FdgrpCZU6Ma6yNu2nXlk5hIsinkkfmnseQjUSp0mQprM5bkktCvXuRvrEOIErQg2oEiiFGIk5Ir6FIcis23dQjg7za7;
      if (var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var5)) {
         int var7 = (int)(-199672984L ^ var1 >>> 8);
         MioType0042 var6 = this.m$$JDFx6MRLU7mlvoSB2q4e6O0nOjoXwweSc3QSILUhWEKW3qgh6jwnZhgjEMzEaWN8e7s3g1aWufQaeFanQN5g9tBRwitJFlZnd;
         if (!var6.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var7)) {
            int var9 = ((-78295460 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-78295460 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 1017011969;
            ElytraFlyModule var8 = this;
            if (!var8.m$$WKgyYTg76SJwwLGt5r2qnXlf8mlpLGz28o0Xwu8oweWmTyb1VXpPEFxgSRU0LJNTabnVn9KmNAmyGM7Nriz7IFjJR3KHgXv0R(var9)) {
               return;
            }
         }
      }

      int var10 = (1164818657 ^ var1 << 3) + 3972702 ^ var1;
      int var11 = Integer.reverse(var10) - protectionSeed;
      MioType1000.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var11);
      ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ((PlayerEntity)var12).startGliding();
   }

   private void m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(int var1) {
      MioType0042 var7 = this.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
      if (var7.getValue() != ElytraFlyModule.MioEnum0824.BOUNCE) {
         MioType0042 var8 = this.m$$oNnjccJ9By317Nj4HroWn9TUeZ1uOGo4tGnzYC7JLTMM26VbIVby8RjXMLXDDnQQgTvaRsttGNQqQuz9J7mZXLvkxmM8fGb3P;
         boolean var2 = var8.getValue() != ElytraFlyModule.MioEnum0823.NONE
            || this.m$$KV0LWdaGhu3IEDO9LAAOpTnpMnZbG3C6Z8ms9bkwG1TOjuDOBuMbuUVMOPHKvIUHiT3kQsac5tyobVSEBjOTmjCMdAF0Prwkz;
         MioContract0829 var9 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
         if (!var9.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
            int var11 = (211688222 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
            ElytraFlyModule var10 = this;
            if (var10.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var11)) {
               ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((LivingEntity)var12).isGliding()) {
                  ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (!MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var13)
                     && var2) {
                     ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (((Entity)var16).isTouchingWater()) {
                        return;
                     }

                     MioType0042 var17 = this.m$$oNnjccJ9By317Nj4HroWn9TUeZ1uOGo4tGnzYC7JLTMM26VbIVby8RjXMLXDDnQQgTvaRsttGNQqQuz9J7mZXLvkxmM8fGb3P;
                     if (var17.getValue() == ElytraFlyModule.MioEnum0823.STRICT) {
                        MioType1530 var10000 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
                        int var18 = ((228066891 + (protectionSeed - var1) >>> 6 | 228066891 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
                        int var19 = Integer.reverseBytes(var18) ^ protectionSeed;
                        float var22 = Float.intBitsToFloat(var19);
                        ElytraFlyModule var21 = this;
                        MioType1530 var20 = var10000;
                        var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21, var22);
                     }

                     long var3 = 100L;
                     MioType0042 var23 = this.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
                     if (var23.getValue() == ElytraFlyModule.MioEnum0824.STRICT) {
                        MioType0042 var24 = this.m$$G5j29wBhXVlL4rZEAgU3XIFcR43ivx60jjsU7A2JL8Oe8sCbaXZX1Gr88hKTLArKc52FHeyyj9KsPO5qEg5qiTH2JP3hlG0GN;
                        Integer var25 = (Integer)var24.getValue();
                        var3 = var25.intValue();
                     }

                     int var29 = ((2089273043 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (2089273043 - (protectionSeed ^ var1) ^ var1 + 31) << 19)
                        ^ 1017011969;
                     long var27 = var3;
                     MioType0557 var26 = this.m$$gNYFKc0GYvWEvpxR8kjMecaN3WUv84unEczTEMJbbHRb3xKgMspVyQFDvwoUhju2oY5wL9TIoBfDY8pJPMQMJVlpby3GVSrBc;
                     if (!var26.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var27, var29)) {
                        return;
                     }

                     boolean var42;
                     label61: {
                        int var30 = ((214412427 + (protectionSeed - var1) >>> 6 | 214412427 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
                        int var31 = Integer.reverseBytes(var30) ^ protectionSeed;
                        if (MioType0684.m$$ZnTxgT3x2u3ZKnZFztYUzSSKykLWIIPF99xQEq9MdDgUo4UYH47QtQk1v2T3uiEaGhd1C1ZTmMZ6rNvMTQ6Lqq0fCtT4nSdnd(var31)) {
                           int var32 = (
                                 (((-1638900117 ^ protectionSeed + var1) >>> 7 | (-1638900117 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                                    | (((-1638900117 ^ protectionSeed + var1) >>> 7 | (-1638900117 ^ protectionSeed + var1) << 25) ^ var1) << 29
                              )
                              ^ protectionSeed;
                           MioContract0627 var33 = MioType0684.m$$0Y2KlTjiZweEQlNQw7lwjSQv7AcANYj1LCWaSKXPbTEfYDzHkyjFlLvkmjSptWmXGHez7L0kHOr002NBNyYrmmBThiZKAs6tv(
                              var32
                           );
                           if (var33.olderEq_1_21_5()) {
                              var42 = true;
                              break label61;
                           }
                        }

                        var42 = false;
                     }

                     label56: {
                        boolean var5 = var42;
                        if (!var5) {
                           int var34 = (-2126327302 ^ var1 << 3) + 3972702 ^ var1;
                           int var35 = Integer.reverse(var34) - protectionSeed;
                           if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var35)) {
                              ElytraFlyModule.MioEnum0821 var10001;
                              label51: {
                                 MioType1463 var43 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
                                 int var38 = (1429805099 ^ var1 << 3) + 3972702 ^ var1;
                                 int var40 = Integer.reverse(var38) - protectionSeed;
                                 MioType1463 var39 = var43;
                                 PlayerInput var6 = var39.m$$6mN44aITewFj9m7qPHRTK7kq9xrYy4WuzLrWnTv8PfMY7AW5hDzazslSpKAEFk85PhJ0MeQYJEQhsx9Kn3kZZ0BuXYWWneMmK(
                                    var40
                                 );
                                 if (var6 != null) {
                                    PlayerInput var41 = var6;
                                    if (var41.jump()) {
                                       var10001 = ElytraFlyModule.MioEnum0821.PRE;
                                       break label51;
                                    }
                                 }

                                 var10001 = ElytraFlyModule.MioEnum0821.TAKEOFF;
                              }

                              this.m$$AvrpavGI85CBaMvX5mgmoF97VygscLzjXRHZeDcqX9zYMHtOVkkWuUYPsq3ePfwTzzV2JVqXvCKFndc2dbgrxFEUP1aECzTCS = var10001;
                              break label56;
                           }
                        }

                        ClientPlayerEntity var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        ((PlayerEntity)var36).startGliding();
                        int var37 = (-703866755 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
                        MioType1000.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var37);
                     }

                     this.m$$KV0LWdaGhu3IEDO9LAAOpTnpMnZbG3C6Z8ms9bkwG1TOjuDOBuMbuUVMOPHKvIUHiT3kQsac5tyobVSEBjOTmjCMdAF0Prwkz = false;
                     return;
                  }
               }
            }
         }

         this.m$$AvrpavGI85CBaMvX5mgmoF97VygscLzjXRHZeDcqX9zYMHtOVkkWuUYPsq3ePfwTzzV2JVqXvCKFndc2dbgrxFEUP1aECzTCS = null;
         ElytraFlyModule var15 = this;
         MioType1530 var14 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
         var14.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var15);
      }
   }

   public void m$$w3MJyaktSQLW8lgLCoTqOQBAwgshAp34vrm2SmjYFe9uz9664VqqBW1Mcl1grJXAy9GEFJ1lms6lDgCPpI5p9kBWRa314fhwq(int var1) {
      this.m$$KV0LWdaGhu3IEDO9LAAOpTnpMnZbG3C6Z8ms9bkwG1TOjuDOBuMbuUVMOPHKvIUHiT3kQsac5tyobVSEBjOTmjCMdAF0Prwkz = true;
   }

   public boolean m$$f5oAW3WoQcZKGDbEKJYUtzuuYRogkD9AmE1yo5txfrbkQWkspGEUALIpbCN0Bgjme2zM6qFZRHLJuTn4oVhkxp57UgaEAEVlJ(int var1) {
      ElytraFlyModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$JDFx6MRLU7mlvoSB2q4e6O0nOjoXwweSc3QSILUhWEKW3qgh6jwnZhgjEMzEaWN8e7s3g1aWufQaeFanQN5g9tBRwitJFlZnd;
         if (var3.getValue() != ElytraFlyModule.MioEnum0822.NONE) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      ElytraFlyModule.MioEnum0822 var1, boolean var2
   ) {
      int var5 = 2103672663;
      if (!MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var5)) {
         int var6 = 992211377;
         ItemStack var7 = MioType1253.m$$FLpZpz8JLn18QzyHAQRxTCmrNbnlhjroHusRtLNxUkWdgmV9DRKFSZZ3lGzIvt75iXmOtEfaRvAwHO0C78VHVFjrTUhBVSSdP(var6);
         if (!var7.isEmpty()) {
            return false;
         }
      }

      int var9 = 1115717334;
      ElytraFlyModule var8 = this;
      if (var8.m$$WKgyYTg76SJwwLGt5r2qnXlf8mlpLGz28o0Xwu8oweWmTyb1VXpPEFxgSRU0LJNTabnVn9KmNAmyGM7Nriz7IFjJR3KHgXv0R(var9)) {
         int var10 = 2103672663;
         if (MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var10)) {
            return true;
         }
      }

      int var13 = 670469504;
      byte var12 = 3;
      MioType0948 var11 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
      if (var11.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var12, var13)) {
         return false;
      }

      boolean var10000;
      label109: {
         label95:
         if (!this.m$$uffgqk20hEYCSWNCyDORtfl4kX3vJQvEFPc5MCT4QDOsNdnneZlXQL6RQUsSvOF1RhmsEKe0bJgrHkW9fpxIlTKY3GX390egg) {
            if ((ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class) != null) {
               ObstaclePasserModule var14 = (ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class);
               if (var14.isToggled()) {
                  break label95;
               }
            }

            var10000 = false;
            break label109;
         }

         var10000 = true;
      }

      boolean var3 = var10000;
      if (var1 == ElytraFlyModule.MioEnum0822.GRIM && var3) {
         int var18 = -1642444778;
         long var16 = 100L;
         MioType0557 var15 = this.m$$l4qD1nk9NJKL6e2bv2hYSJ2NDqFzuu93WVhzZLta2Z489OMMysXd5YDmVRsnBioE6ayqjEKMWDy3ItBcuX105nJlb3EH1IYZQ;
         if (!var15.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var16, var18)) {
            return false;
         }
      }

      ElytraFlyModule.MioEnum0822 var19 = var1;

      return switch (var19.ordinal()) {
         case 0 -> false;
         case 1 -> true;
         case 2 -> {
            int var20 = -2002170807;
            yield !MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var20);
         }
         case 3 -> {
            int var21 = 2103672663;
            if (MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var21)) {
               yield true;
            } else if (var2) {
               yield false;
            } else {
               label105: {
                  MioType0042 var22 = this.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
                  if (var22.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE) {
                     MioType0042 var23 = this.m$$ndAaql0WMmB1Ic2V6pRaSgNd1GJDvkSmF3RC8RRcUvizHWzmM30dQr9yrbnSsFfDcxsRe0weP7FDab9D6pzMWCN5Ill3Atifd;
                     Boolean var24 = (Boolean)var23.getValue();
                     if (var24) {
                        MioType0042 var25 = this.m$$NB7gfc8SmkEqVkXSRp9KLcIVuNr9sCEFPphaKhmOh8Rp2fslnKpnCrCVVn4JxTKqDTbs4NVdNjLDZRMt1bAq7qXbciWzOsthY;
                        Boolean var26 = (Boolean)var25.getValue();
                        if (!var26) {
                           int var28 = 806099473;
                           MioType0042 var27 = this.m$$uHky7W44X2pHcZSdBJP8DotZwBDCpTDtHqtmBvhbvSjdRee8oETyZzDlbZX3mh13x3TUdajBOuNjjuAvefpjRvmVEzTnNrZle;
                           if (var27.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var28)) {
                              int var30 = -332090411;
                              MioType1463 var29 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
                              int var4 = var29.m$$LGw0M8iBZFFf0sTjONVZ62E8tgVyZb6Px6apZz9q8gHtAOsoTo9S34nLJjbKf9CvxXzK9oK8OrOFAKZXwsxgt0dC7DlkiSH6r(var30);
                              ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              if (!((Entity)var31).isOnGround() && var4 != 0 && var4 != 1 && var4 != 6) {
                                 yield false;
                              }
                              break label105;
                           }
                        }
                     }
                  }

                  if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age % 2 == 0
                     || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age % 20 == 1) {
                     yield false;
                  }
               }

               yield true;
            }
         }
         default -> throw new MatchException(null, null);
      };
   }

   private void m$$R4bQeqRUCFcw3uaYet075iwaXwBUsZcHYzWGeUkYGGKdUt6Hg5krcnYRxPuZlxeeGYO2Us5FmZtwjy5YPcYjMOrW7XBzQ7WnP(int var1) {
      AtomicBoolean var5 = FireworksModule.m$$ApFpwU3bwdGVoScNnY9FVcXz0JSlyiUr82IF3cC7HFmwdzGJPzKvPrB4AqhRgXMXSrPpgzBmNwNMGNxSlVGrkpS9XB2z4vvKy;
      if (!var5.get()) {
         int var7 = (1215565456 + (~var1 & protectionSeed) ^ var1 >>> 3) - -226919488;
         MioType0425 var6 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
         if (var6.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var7) instanceof MioType1069 var2) {
            int var9 = ((-1471540172 + var1 >>> 15 | -1471540172 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            MioType1069 var8 = var2;
            if (var8.m$$9CnkreJFef5tvThzGF3b78m0KqG2FuaMLVRE6b3UfDYtvX5lFByt3YIdywZtfjhgg1y2bwO2tjLKQDilNKxpyYglhvY1WgyKQ(var9)) {
               return;
            }
         }

         int var11 = (-1962270377 + (~var1 & protectionSeed) ^ var1 >>> 3) - -226919488;
         Item var10 = Items.ELYTRA;
         int var61 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var10, var11);
         boolean var62 = var61 == -1;
         if (var61 == -1) {
            Item var12 = Items.ELYTRA;
            var61 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var12);
         }

         MioType0042 var13 = this.m$$JDFx6MRLU7mlvoSB2q4e6O0nOjoXwweSc3QSILUhWEKW3qgh6jwnZhgjEMzEaWN8e7s3g1aWufQaeFanQN5g9tBRwitJFlZnd;
         ElytraFlyModule.MioEnum0822 var10001 = (ElytraFlyModule.MioEnum0822)var13.getValue();
         boolean var16 = var62;
         ElytraFlyModule.MioEnum0822 var15 = var10001;
         ElytraFlyModule var14 = this;
         if (var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16)) {
            int var20 = (-1642378732 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
            long var18 = 200L;
            MioType0557 var17 = this.m$$5ue8uPCQRuaqBBhHnXqafnfgrq0BUCawqvIhXflUA3eCREHRrV7Ri9Flh0Q1FOtZkfwy5uDA8IbG6IFlsxCvvfmbtiktxCft7;
            if (var17.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var18, var20)) {
               int var22 = ((-272160121 + var1 >>> 15 | -272160121 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
               ElytraFlyModule var21 = this;
               if (var21.m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx(var22)) {
                  if ((ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class) != null) {
                     ObstaclePasserModule var10000 = (ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class);
                     int var24 = (2122772641 + (~var1 & protectionSeed) ^ var1 >>> 3) - -226919488;
                     ObstaclePasserModule var23 = var10000;
                     if (var23.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var24)) {
                        return;
                     }
                  }

                  int var68;
                  if (var62) {
                     int var25 = 1121900203;
                     int var67 = (Integer.reverseBytes(var25) ^ var1 - 37) + 43 << 16;
                     int var26 = 1121900203;
                     int var27 = (var67 | (Integer.reverseBytes(var26) ^ var1 - 37) + 43 >>> 16) ^ 1017011993;
                     var68 = Integer.reverse(var27) - 37;
                  } else {
                     var68 = ((166510517 + (protectionSeed ^ var1) ^ 13) >>> 10 | (166510517 + (protectionSeed ^ var1) ^ 13) << 22) - (var1 << 12) ^ 508505976;
                  }

                  int var30 = ((-274225396 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                     - ((protectionSeed ^ var1) & 0xFF);
                  int var29 = var68;
                  MioType0948 var28 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
                  if (var28.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var29, var30)) {
                     return;
                  }

                  int var32 = (704161730 + (~var1 & protectionSeed) ^ var1 >>> 3) - -226919488;
                  ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                     (PlayerEntity)var31, var32
                  )) {
                     ClientPlayerEntity var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     ((PlayerEntity)var33).startGliding();
                     int var34 = (-1851202048 ^ var1 >>> 4) - 226919484 ^ protectionSeed & var1;
                     MioType1000.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var34);
                  } else if (var61 != -1) {
                     int var4 = var61;
                     if (var62) {
                        var61 = 0;
                        SlotActionType var37 = SlotActionType.SWAP;
                        byte var36 = 0;
                        int var35 = var4;
                        MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var35, var36, var37);
                     }

                     int var63 = (66052 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
                     SlotActionType var40 = SlotActionType.SWAP;
                     int var39 = var61;
                     int var38 = var63;
                     MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var38, var39, var40);
                     int var42 = ((1456948286 + var1 >>> 15 | 1456948286 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
                     ElytraFlyModule var41 = this;
                     var41.m$$kMQa1tv8ggLhgKLFcvhqZVCkcuLQiSg7Jb3u8Ys8pcgZex7aCnn3DsiAsqrN7nsKT9ejSrgIKctDKMgNfuUcqXpBFxhZEDQ8j(var42);
                     if (this.m$$DjalWFIWazWD47U4WZ0o6VV4mBvxvUjMaRWhfAqQYDeuUXh12jJ1HlWwwzfOGssQfmKJGmUy8SssPFXJZVAbDs8CjoLBk2V81) {
                        int var46 = (-482063044 ^ var1 >>> 4) - 226919484 ^ protectionSeed & var1;
                        long var44 = 150L;
                        MioType0557 var43 = this.m$$Ks0HpRlJsymywol4sm6wCJzCMUld3B0IUyypVKkwv5ivYNGxyDWpjLnnHD7HqBMmm4bgsQSXIXpz83yGI4WtTsjFbhbjJfejM;
                        if (var43.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var44, var46)) {
                           this.m$$v3ZRk7CitykYJ6n95DrPe6S8HMS8ZkXZn9uCfw3mHOuqoe2wtxsIqqoii1o0zsshb7BoLZ6RLlYqGELQ63i9Y5bmJhzwes8JJ = true;
                           MiddleClickModule var47 = (MiddleClickModule)NativeBridge.module(MiddleClickModule.class);
                           if (var47.isToggled()) {
                              MiddleClickModule var64 = (MiddleClickModule)NativeBridge.module(MiddleClickModule.class);
                              int var49 = (-1688500304 + (~var1 & protectionSeed) ^ var1 >>> 3) - -226919488;
                              MiddleClickModule var48 = var64;
                              var48.m$$P1nUt6ELuczQBK5XouracNJIZCOlDu2JcKHOsi6YWLMI6fXx4WF3HJ701zG5ASLtYlCOIJ6XlExX797sM0kB8PX0gBjdLTWWQ(var49);
                           } else {
                              ((MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh)
                                 .interact();
                           }

                           this.m$$v3ZRk7CitykYJ6n95DrPe6S8HMS8ZkXZn9uCfw3mHOuqoe2wtxsIqqoii1o0zsshb7BoLZ6RLlYqGELQ63i9Y5bmJhzwes8JJ = false;
                           this.m$$DjalWFIWazWD47U4WZ0o6VV4mBvxvUjMaRWhfAqQYDeuUXh12jJ1HlWwwzfOGssQfmKJGmUy8SssPFXJZVAbDs8CjoLBk2V81 = false;
                           int var51 = ((175027564 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                              - ((protectionSeed ^ var1) & 0xFF);
                           MioType0557 var50 = this.m$$5ue8uPCQRuaqBBhHnXqafnfgrq0BUCawqvIhXflUA3eCREHRrV7Ri9Flh0Q1FOtZkfwy5uDA8IbG6IFlsxCvvfmbtiktxCft7;
                           var50.reset(var51);
                        }
                     }

                     int var52 = 1117705899;
                     var63 = (Integer.reverseBytes(var52) ^ var1 - 37) + 43 << 16;
                     int var53 = 1117705899;
                     int var54 = (var63 | (Integer.reverseBytes(var53) ^ var1 - 37) + 43 >>> 16) ^ 1017011993;
                     var63 = Integer.reverse(var54) - 37;
                     SlotActionType var57 = SlotActionType.SWAP;
                     int var56 = var61;
                     int var55 = var63;
                     MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var55, var56, var57);
                     if (var62) {
                        SlotActionType var60 = SlotActionType.SWAP;
                        byte var59 = 0;
                        int var58 = var4;
                        MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var58, var59, var60);
                     }
                  }

                  return;
               }
            }
         }
      }
   }

   public boolean m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(int var1) {
      int var3 = ((-893526259 + var1 >>> 5 | -893526259 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      return MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn((PlayerEntity)var2, var3);
   }

   public boolean m$$2zYqD5diUjm9JRIYuegOE70FE6j3zhZv2LlWzrtQhPC92SMVUS38VnLktWHfisdyk2pij0RaJqmF1HIu0sVtSBqP3t1yGBzMq(int var1) {
      ElytraFlyModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input != null) {
         MioType0042 var3 = this.m$$4hPPXa2S3lYjESvhrfSXMhB2lnD6IU5XSmne5T51LcWApLCemvKrPeYhhZvETtzLe1LQpI1xFBqW0pfeGZfGIwZrrFKVivw9l;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            PlayerInput var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
            if (var5.jump()) {
               return false;
            }
         }

         ElytraFlyModule var6 = this;
         if (var6.isToggled()) {
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((Entity)var7).isOnGround()) {
               MioType0042 var8 = this.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
               if (var8.getValue() == ElytraFlyModule.MioEnum0824.PACKET) {
                  int var10 = ((-857622947 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                     - ((protectionSeed ^ var1) & 0xFF);
                  ElytraFlyModule var9 = this;
                  if (var9.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var10)) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean m$$HWSFX4uHL9x8BuXQ1R5U4Jm7hF2dbOlFmlFXWXE1Kav5T2iTZbPQcr3XVDoiTO9hr6EaHs1uIiNkVZGkkQESb17ZogeMb4hNY(int var1) {
      MioType0042 var2 = this.m$$JDFx6MRLU7mlvoSB2q4e6O0nOjoXwweSc3QSILUhWEKW3qgh6jwnZhgjEMzEaWN8e7s3g1aWufQaeFanQN5g9tBRwitJFlZnd;
      ElytraFlyModule.MioEnum0822 var3 = (ElytraFlyModule.MioEnum0822)var2.getValue();
      if (var3.m$$xFYXHRdVWPqx9hyab44XaGpzzldNzBVhg9jaCF7vOCCPoPCGFYD3hpppPjEIJZyyjaFwsCAAxA69aBJK4KNT2Tf45x9YOMvQb()) {
         int var5 = (
               (((1981498097 ^ protectionSeed + var1) >>> 7 | (1981498097 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                  | (((1981498097 ^ protectionSeed + var1) >>> 7 | (1981498097 ^ protectionSeed + var1) << 25) ^ var1) << 29
            )
            ^ protectionSeed;
         ElytraFlyModule var4 = this;
         if (!var4.m$$WKgyYTg76SJwwLGt5r2qnXlf8mlpLGz28o0Xwu8oweWmTyb1VXpPEFxgSRU0LJNTabnVn9KmNAmyGM7Nriz7IFjJR3KHgXv0R(var5)) {
            MioContract0829 var6 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
            if (var6.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
               return false;
            }

            if ((ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class) != null) {
               ObstaclePasserModule var10000 = (ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class);
               int var7 = (1539029369 ^ var1 << 3) + 3972702 ^ var1;
               int var9 = Integer.reverse(var7) - protectionSeed;
               ObstaclePasserModule var8 = var10000;
               if (var8.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var9)) {
                  return false;
               }
            }

            int var11 = ((-1828896969 + var1 >>> 15 | -1828896969 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            ElytraFlyModule var10 = this;
            if (var10.m$$hchrUoASlI6CKPEAdZaH6NywyOSLfcZV77P4SwmNVhlOkIByScdrZAGkvsKo2qQ64qCIEET2eW0Tt9gKBn27rUAszHQIBQOol(var11)) {
               MinecraftClient var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               Runnable var13 = () -> {
                  short var10000x = 661;
                  ClientPlayerEntity var0 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ((PlayerEntity)var0).startGliding();
                  int var1x = -1512842375;
                  MioType1000.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var1x);
               };
               MinecraftClient var12 = var14;
               ((ThreadExecutor)var12).execute(var13);
               return true;
            }

            return false;
         }
      }

      return false;
   }

   public boolean m$$hchrUoASlI6CKPEAdZaH6NywyOSLfcZV77P4SwmNVhlOkIByScdrZAGkvsKo2qQ64qCIEET2eW0Tt9gKBn27rUAszHQIBQOol(int var1) {
      MioContract0829 var2 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (var2.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
         return false;
      }

      if ((ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class) != null) {
         ObstaclePasserModule var10000 = (ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class);
         int var4 = -1686449470 - (-1017011953 | var1) ^ var1 >>> 1;
         ObstaclePasserModule var3 = var10000;
         if (var3.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var4)) {
            return false;
         }
      }

      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((PlayerEntity)var5).getAbilities().flying) {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((Entity)var6).hasVehicle()) {
            int var8 = (986965284 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
            ElytraFlyModule var7 = this;
            if (!var7.m$$SZf07rWjZKt4Yv2Vf5FhTomde4RIZrj1f0jUsfoisDPeOFFJsv20zT4xPtdv40k05nXY0WO20O24Ob37N2Lhp4gYuAgjFhLMj(var8)) {
               int var10 = (
                     (((-499740523 ^ protectionSeed + var1) >>> 7 | (-499740523 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                        | (((-499740523 ^ protectionSeed + var1) >>> 7 | (-499740523 ^ protectionSeed + var1) << 25) ^ var1) << 29
                  )
                  ^ protectionSeed;
               ElytraFlyModule var9 = this;
               if (var9.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var10)) {
                  ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (!((Entity)var11).isTouchingWater()) {
                     RegistryEntry var13 = StatusEffects.LEVITATION;
                     ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (!((LivingEntity)var12).hasStatusEffect(var13)) {
                        PlayerInput var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
                        if (var14.jump()) {
                           return true;
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private boolean m$$SZf07rWjZKt4Yv2Vf5FhTomde4RIZrj1f0jUsfoisDPeOFFJsv20zT4xPtdv40k05nXY0WO20O24Ob37N2Lhp4gYuAgjFhLMj(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((PlayerEntity)var2).isSpectator()) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         BlockState var10000 = ((Entity)var3).getBlockStateAtPos();
         TagKey var5 = BlockTags.CLIMBABLE;
         BlockState var4 = var10000;
         if (((AbstractBlockState)var4).isIn(var5)) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$byjJgSWCQiZh7yMVwXPWcyeKtsg1MWLZje5WtJSfFW2oKcrylUXlA4PeY5PzRrKAgN9ZbpLGosPvEqjHHfhbRWm7sA7WWMOwl(int var1) {
      AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      int var3 = (
            (((59042850 ^ protectionSeed + var1) >>> 7 | (59042850 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((59042850 ^ protectionSeed + var1) >>> 7 | (59042850 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      AntiCheatModule var2 = var10000;
      if (var2.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var3)) {
         return false;
      }

      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (var4.isUsingItem()) {
         NoSlowModule var5 = (NoSlowModule)NativeBridge.module(NoSlowModule.class);
         if (!var5.isToggled()) {
            return true;
         }

         MioType0042 var6 = ((NoSlowModule)NativeBridge.module(NoSlowModule.class)).m$$vH4wIqeTxTQ6pBNIk404SxwLKZQSSKZ81PqK0hwiwRlvVB6ANv7it9RlcunAK1U3m6mWkpG298rcHipqF7FVbCKZADF7HuqJc;
         Boolean var7 = (Boolean)var6.getValue();
         if (!var7) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$F51AJnME1j7QWO4sXApfPknVqY2Hrr6h8wBa9cgxi4oYcheQEFlNzWqvkXY6ifz1KmcVmylZ78K2KooyZLTb3gXIGZMaUqSeN(int var1) {
      ElytraFlyModule var2 = this;
      if (var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         return false;
      }

      if (this.m$$tboES8TVd8b1iV5rf1AO4O5X9M9WDaVJhk6fONX2wEr7JS7jEXzVIvIy4QphyovFEGR8q3nLhxkcIU1njL5yAg5izWCGjYLFO
         || this.m$$0w86jnE2He7BeNMkJK1PRVpEqk9RAlgDzDbgDwTAo06j2HV2YJifleDc1isFSCeTuFEoDRNwajChIXTjBksaS2l9s9YdubwdO) {
         MioType0042 var3 = this.m$$pzl11RoTC7p23CQPBP1aXJkaQzvtLWNqKgeyz0nqI7Nhbhlm7wDFiPVEp8sW3zJcu6iGLERLjxzyg6iDy1IF8CEEXF2Hgxws9;
         if (var3.getValue() == ElytraFlyModule.MioEnum0820.MANUAL) {
            ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((LivingEntity)var4).isGliding()) {
               int var6 = (-1696914292 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
               ElytraFlyModule var5 = this;
               if (var5.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var6)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(int var1) {
      if (hook) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         return ((LivingEntity)var3).isGliding();
      } else {
         hook = true;
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         boolean var2 = ((LivingEntity)var4).isGliding();
         hook = false;
         return var2;
      }
   }

   public boolean m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx(int var1) {
      ElytraFlyModule var4 = this;
      if (!var4.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioContract0829 var5 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
         if (!var5.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA() && !hook) {
            ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var6)) {
               MioType0042 var7 = this.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
               if (var7.getValue() == ElytraFlyModule.MioEnum0824.NEWGRIM) {
                  return false;
               }

               MioType0042 var8 = this.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
               if (var8.getValue() == ElytraFlyModule.MioEnum0824.CONTROL) {
                  return false;
               }
            }

            Item var10000 = Items.ELYTRA;
            int var9 = 312907805;
            int var10001 = (Integer.reverseBytes(var9) ^ var1 - 37) + 43 << 16;
            int var10 = 312907805;
            int var11 = (var10001 | (Integer.reverseBytes(var10) ^ var1 - 37) + 43 >>> 16) ^ 1017011993;
            int var13 = Integer.reverse(var11) - 37;
            Item var12 = var10000;
            int var2 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var12, var13);
            if (var2 == -1) {
               Item var14 = Items.ELYTRA;
               var2 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14);
            } else {
               int var16 = (-1036017888 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
               MioType0557 var15 = this.m$$6UekIGBWtKDIaPwn7GMt1KhIuSM9gCxtv8aivlaqcZUiUrQfTfqExbkRxsF9TjfY49atQEyZR4lfZl4nx6Awtropu5SSGBf5F;
               var15.reset(var16);
            }

            if (var2 == -1) {
               int var20 = (int)(-1643638583L ^ var1 >>> 8);
               long var18 = 150L;
               MioType0557 var17 = this.m$$6UekIGBWtKDIaPwn7GMt1KhIuSM9gCxtv8aivlaqcZUiUrQfTfqExbkRxsF9TjfY49atQEyZR4lfZl4nx6Awtropu5SSGBf5F;
               if (var17.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var18, var20)) {
                  int var21 = (1654422535 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
                  if (!MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var21)) {
                     return false;
                  }
               }
            }

            boolean var29;
label54: {
               label53: {
                  MioType0042 var22 = this.m$$JDFx6MRLU7mlvoSB2q4e6O0nOjoXwweSc3QSILUhWEKW3qgh6jwnZhgjEMzEaWN8e7s3g1aWufQaeFanQN5g9tBRwitJFlZnd;
                  ElytraFlyModule.MioEnum0822 var23 = (ElytraFlyModule.MioEnum0822)var22.getValue();
                  if (!var23.m$$xFYXHRdVWPqx9hyab44XaGpzzldNzBVhg9jaCF7vOCCPoPCGFYD3hpppPjEIJZyyjaFwsCAAxA69aBJK4KNT2Tf45x9YOMvQb()) {
                     int var25 = (371227582 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
                     MioType0042 var24 = this.m$$JDFx6MRLU7mlvoSB2q4e6O0nOjoXwweSc3QSILUhWEKW3qgh6jwnZhgjEMzEaWN8e7s3g1aWufQaeFanQN5g9tBRwitJFlZnd;
                     if (var24.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var25)) {
                        break label53;
                     }
                  }

                  int var27 = (1115716822 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
                  ElytraFlyModule var26 = this;
                  if (!var26.m$$WKgyYTg76SJwwLGt5r2qnXlf8mlpLGz28o0Xwu8oweWmTyb1VXpPEFxgSRU0LJNTabnVn9KmNAmyGM7Nriz7IFjJR3KHgXv0R(var27)) {
                     var29 = false;
                     break label54;
                  }
               }

               var29 = true;
            }

            boolean var3 = var29;
            ElytraFlyModule var28 = this;
            return var28.isToggled() && var3;
         }
      }

      return false;
   }

   public void m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(int var1, int var2) {
      int var6 = (
            (((-1938281240 ^ protectionSeed + var2) >>> 7 | (-1938281240 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
               | (((-1938281240 ^ protectionSeed + var2) >>> 7 | (-1938281240 ^ protectionSeed + var2) << 25) ^ var2) << 29
         )
         ^ protectionSeed;
      MioType0425 var5 = this.m$$LDBJngI0lCDW6YMgnzynatqvJfmNQQMSpC1VDWp6aQi6RqUXjAU5S0oSUs6k6MuSL5RBJdecamXf2pPHHaSTRDa0ojqgCGMV0;
      if (var5.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var6) instanceof MioType1032 var3) {
         int var9 = (((1779568088 ^ var2 + 15) + 16 >>> 16 | (1779568088 ^ var2 + 15) + 16 << 16) ^ protectionSeed) - 15;
         int var8 = var1;
         MioType1032 var7 = var3;
         var7.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var8, var9);
      }
   }

   private boolean m$$WKgyYTg76SJwwLGt5r2qnXlf8mlpLGz28o0Xwu8oweWmTyb1VXpPEFxgSRU0LJNTabnVn9KmNAmyGM7Nriz7IFjJR3KHgXv0R(int var1) {
      MioType0042 var2 = this.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
      if (var2.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE) {
         MioType0042 var3 = this.m$$uda5MRvcqw8Ry2iXqt7BsBQKgxAhxN8kPd586Sv7IIJ6XN1spNJVhCH93io2JbAEkTW2MDmRxxdfFelGoYMUzmtY31qyjAj2N;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            return true;
         }
      }

      return false;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u0084\u0094<'\u00c8g}\u00a7\u008cV#\u0080T\u00dcPx\u000e \u0089E\u00b3AYIn\u00cf\u00e5\u0019\u0017h\u00a9\u00e6\u0092\u00ff\u00df",
         "\u00b6\t\u0010p\u0010\u00fd",
         "#\u0004\u00f7Jrd\u00fa\u00ad\u00c1",
         "{]\u0010G\u00ba.\u001ac&\u009d2",
         "\u0088\u00c6n4u@\u00ec\u00a0\u0001\u001b8\u0006\u00f66",
         "\u00a9\u00fb\u00db\u00c2.\u00c1\u00e0[\u0001\u00eb\u0019[I\u0019",
         "\u0002\u00be\u00f0B:\u00d3\u001d[`\u00ed B",
         "\u00e9T\u008e\u00a6:\u00e9\u001b&\u00ce",
         "\u00a6\u00e4\u00f5\u000bY\u00c0\u00b28\u0005\u00b5\f\u00ef\u001bAU\u0083",
         "\u00c1rG\u00a2P\u0092U\u00f2\u0084y\u0002",
         "\u009e\u009bG\u00e6\u00ccG\u00e3\u00c9\u008b",
         "\u008a\u00ba\u001a\u00c4\u001c\u00a8\u00df\u009f\u00a7\u00e8Y"
      };
      e = var0;
      String[] var1 = new String[12];
      f = var1;
      long[] var2 = new long[]{
         -9069919188825975091L,
         4847165410238106086L,
         793949499403922547L,
         1379864476505425163L,
         6875188398113684472L,
         3876939640336322503L,
         6244528282836836080L,
         -914246038723802428L,
         -4681004250465606751L,
         -5785598904055715343L,
         -5579412441428629181L,
         30686839053188674L,
         -7439745983068004082L,
         -906508453079218190L,
         -7602694397399387318L,
         -5736020554368199941L,
         -2264915845109190489L,
         1542325149229401881L,
         -4054838044317861622L,
         2785368862482162718L,
         -5788158161185637555L,
         -6387652920635818940L,
         4766126017946780812L,
         -1395675296830667766L,
         -6123292355314810025L,
         867391505131011965L,
         -6480927304067813636L,
         3634350743467844006L,
         7184608027899505451L,
         -5184485534799192459L,
         60131728679791717L,
         2443656291081520740L,
         -871875829418796855L,
         -1306157137705820180L,
         5102787733846345481L,
         -1824338380186864694L,
         -8880529036341787576L,
         -6017544728956898800L,
         -7965151667146479406L,
         -4012100095706425989L,
         2931855816173112674L,
         1284983085397322584L,
         -5534901158292971827L,
         -7581011008843656264L,
         5355009246650332324L,
         6681715740725906705L,
         -7665711586225065875L,
         254348758987327462L,
         -3430962099605772357L,
         2356257202296844677L,
         -650944807023300865L,
         978396741005956807L,
         5717584469251013838L,
         4210666083212409168L,
         -3024123844212520902L,
         7005256522386083556L,
         -8639893176613591345L,
         -939172366086990837L,
         -7911018673203165817L,
         3995793005583110632L,
         -4406331873876179732L,
         6160853123573130041L,
         -8227542774165443626L,
         7382586060674631349L,
         -6281564216815976120L,
         6456666159292988201L,
         -7399894652747630744L,
         -4152167911548433046L,
         3807588104655452533L,
         -4710904329574861141L,
         3656085081757419179L,
         8407367044898290901L,
         -1252797499164913887L,
         -8057196492358968905L,
         8514870281500302220L,
         3442753717435824866L,
         6052381077906498631L,
         9133528693035074578L,
         -7067897773823115527L,
         -5152991455539273348L,
         5848804299878398359L,
         799524831458024451L,
         -2796299440152019808L,
         9113478348693419528L,
         2209760956843611102L,
         -1472291063382305668L,
         -7548800888792541499L,
         5480649260031528572L,
         1679663794366945657L,
         -4351158282958684967L,
         -7070736278471538729L,
         -388401874466235904L,
         4235462787203620505L,
         -1028375199740176200L,
         8930182786041796257L,
         -2561951353990288553L,
         -4241737920609598318L,
         -1677237213514465005L,
         -8153462943401512255L,
         6520551879075607602L,
         -4459239673798785672L,
         4866356693322778568L,
         -738714006007250515L,
         4182374155263743858L,
         -7091027223798887304L,
         534319004482419027L,
         1057847728502067093L,
         8315023083089503773L,
         8637526171918969682L,
         2620915786713134334L,
         -8243302049838157560L,
         770085208780491991L,
         6051092332058306315L,
         7824406244606217886L,
         7719120477950267214L,
         5925278182300255226L,
         -2553481521222333785L,
         -6393047090264126753L,
         -6226476240066382464L,
         -469207871331450813L,
         -4027061575630299995L,
         6215150100682661974L,
         -3565903430334559323L,
         -3725383009594876181L,
         -3517113955332469088L,
         -8873418914946190357L,
         464574824127873733L,
         2487514779344285536L,
         5619889661279716291L,
         6892171389061335640L,
         611820185377724861L,
         5975352242251981804L,
         1266925585182823741L,
         6841597726647526049L,
         2393866692292652530L,
         4926386736711724692L,
         -7978702306308265385L,
         -3521695406447849641L,
         -8214573307620024668L,
         -7129054291683414049L,
         8872560131034984919L,
         -6348627316305410113L,
         3109595741173021701L,
         -5098241081141016524L,
         -2012557114899908841L,
         2468806851077581249L,
         2794116379069115216L,
         534653514222254055L,
         7362516759876501458L,
         7151817053248748482L,
         -1680753539907845486L,
         9213015957742346984L,
         -159441920328074556L,
         -2888597395289708743L,
         -8786450521441897002L,
         -6295225929155852553L,
         -2076838913474578449L,
         8615187795392691921L,
         -5708564894349618175L,
         -2341370752683469513L,
         8742450125526438300L,
         7189344690411317074L,
         -4129111874749546880L,
         1394617408377764813L,
         -3828291154824540986L,
         -468310251490389409L,
         7553455986762311271L,
         -2559156495308580827L,
         5130521256139616780L,
         854412509630598283L,
         -8692659683203339801L,
         -811161810767773527L,
         1111371387973216228L,
         5064052247875281997L,
         -6230841146581710413L,
         3114500069741179957L,
         -6135350228088875989L,
         3533806864732376790L,
         176045953967319996L,
         7726378798922920656L,
         8997639184800519879L,
         -4779285814747133476L,
         3565547675741530826L,
         2243235470309287019L,
         3051949523391814172L,
         6053508597165204983L,
         -5144917036610896471L,
         3281436252003405912L,
         -7959663653635745254L,
         -5025655871239977569L,
         2127106322673384591L,
         -8373230620031451473L,
         7575792303794480526L
      };
      g = var2;
      Integer[] var3 = new Integer[193];
      h = var3;
      long[] var4 = new long[]{
         -3292851120843234392L,
         1565339311880405493L,
         4263415263383258253L,
         -7405424159396576230L,
         5393792204634828895L,
         8595142630277065429L,
         1769370440694034116L,
         -6748047122727884390L,
         -2095234913895862029L,
         3740748375615729838L,
         3908957889851582001L,
         4594417299490752825L,
         3213044504417824251L,
         5895752163174433015L,
         2063313054193598931L,
         4928854502579917026L,
         9081803040910704811L,
         8193985919295611538L,
         7712649684204402552L,
         7301550816790099828L,
         8844092528380547361L,
         1672952658865257520L,
         8720048332143054254L,
         2216808947739210391L,
         6838702195847712162L,
         6889028571006225580L,
         -8303374489303471551L,
         9113513766755258329L
      };
      i = var4;
      Long[] var5 = new Long[28];
      j = var5;
      Object[] var6 = new Object[]{
         "x$FQWSv-\u0001YPH;,L\u0018xpe\u001b\u0018F\u0006vY/Y\u0004oFl\t)mlDA\u0002\u0005Np^{-\u0000VLS]4\u001bnJp[9=WiXr,>\u0005zn^\u0007;fd\u000fy\u0006\u0012uHH\"t\u0001dSsa\u0004\u000e]lJT6 s\u000e\u007f\"y>thz\u007f3<iV~C\u0012;Xn",
         int.class,
         "\u0005x#P}\u001c\u000ew2\u001f\u001c\u0012\u0005|6E",
         "*A;P\u001a\n$H|X\u001d\u0011iI1\u0019\u001a/tOpt95\u0001iFJ\"<tJ]S\u0017\u0000\u0012JsV\u0001'wHlsB\u001d,uVG5WtGQR\u0001R\u0010rtG\u0011\u0000#\\@Y#W!\u0014_~=#=\u0012WT\u00063\"vSw\tW\u0002iDhBU\nAFN@$\u0016RgU'R/\u0014gH+",
         "i9\u001fL;ei9\b\u00107jsr\b\u000e7\u007ft\u0003ZUo>",
         "WRve\f\u001dY[1m\u000b\u0006\u0014Z|,=1Wx\u0013Q57Qs,ZU9M\u0003nM\u0015\u0003SN\u001585DTe?@(6\u000eB51]\bUu\u0000}\u00023xO\u00119W\u001fca\n`4\u0007\u000fQ0B&3[}5>*CMy;9\u00156vd6?QF\b\u000fkO\u0004JjalO\u001d'xq3A+",
         boolean.class,
         "\u000f\u0016'\u0017$w\u0001\u001f`\u001f#lL\u001e-^\u001ek\u0013*l?\u0004r\r\u001eBJ\u0017L1>eB|-W>;\u000etB\u0001\u000b=\u0003\u001cK\u00104jH+(\u00066^=\u001eB\u0001\u0002h0?q-\u001epL\u0001k8@O0 j\u0012\u0016SNun\u000e\u00178\u0002\u0014o[+1\fx]-\u0016^Ly]U'_\u0003\u0000(+C<2\u0015",
         "5[QF}B5[F\u001aqM/\u0010F\u0004qX(a\u0014_!\u0018",
         void.class,
         "-\"wR[u#+0Z\\nn*}\u001b~{x7\u000fMYC\u00166.T^b91,IqS\"p;\fK/\f\u0017jZk{*\u001f\f^k])\u0001\u000bOAu\u0015\u0005\bp\u0000x.3\u001bfVV#\u0000lj^pt\rnp\u007f#\r>4ZCl\r+\u0013UJn\u000f1\tYGbv\u000b#\u000bt/\u0003\u007f\u001dPP",
         "pp\u000b\u007fJK~yLwMP3x\u00016y|UFpaQ\u0011QYW$yHLGK%v`GTS!ULGlda\u0013cW!akdG{bbkGthY\u001dHr~G[\u001dT\u0010r%\\u!\u0010fgc\u001cy`|ZAtq\u0011~o[}{@TdObvGSPeDcITSSI\u007fz",
         "\u001fVOrp\u0002\u0011_\bzw\u0019\\^E;zX\u0015\u000b\u000fI.,0B\u0011W.9:B0]C\u0019\u0014t-VC.\u001eY\r\\v\u0000B]R]j\t=^\u0014NH5*VPYA/:z\u0019Rh/\u001cu1PN5'Q\u001b~pU\b]\tq \u0017\u0005Q)E]9\u0004F\bvi\u0003\u0000IYnP<3K-Pn",
         "2\u0006Q!\u0011T<\u000f\u0016)\u0016Oq\u000e[h;w\u000b%\u000ex@l=)\u00179KX\u00173=\u001c }.%\u0006~\nmh\u0013\u0018\u00072\n96\u0007\u001b6W&R\u0012 ,n\u000e 8\u0000\u0014b\u0005\u001bK/\u000b\u000b9\u001a\u0006\u001a\u001cp\t5\u000b?K|&\u00169\u00061L)\u0007\u0014\u001c/H\u0011)\u001b(\u000br\u0013\u0002\u000b\u007f W:6\u0007|I",
         "Jy7\u001cIGJy @EHP2 ^E]WCr\u0004\u0011\u0019",
         "X$Z3r(V-\u001d;u3\u001b,PzZ\u0017\u0006p6\u0018s%gy:\u001b+$[\u0016\r6ut@x\u0000\u0012L$y-\u0016\f\u007f+\u0000)?ha\t[-\u0010&/\u0013v.\u0016,.q~.\f:u,}\f:\fu2\rt\u00059QrV\nC\u000e.wD\u0012C\u0014X7\r\u0000\u001b\u001fI4m5\u0019\u001d~s\u0002-L\bC",
         "nu>0rT`|y8uO-}4yJUhcdm}ZbHQ(XaE!x'S\bBX\\\u001frCYDc:Kkuc^,_S4!zdTRpAd0Nwd#\\+pJ7h#7*SnD(iC\u000eaRq4L\nY}s.)mdAe\u001e]\fHHD\u0017RVJzV\rs",
         "C\u0011GcktM\u0018\u0000klo\u0000\u0019M*HCc3;JVVO=\rY6lX \u001cTXh\u001a%\fY:Jz\u0013#yInL\u0004\u001e?ZmM\u0007\u001eW0XFF/HtZH\f.Oq}o\u0003_8@Yw=\u001d|1#Z>0gcRe!<J@Tj-(`Wqd\u0010\u001e[4XjF[~L",
         long.class,
         "wuO\ry/|z^B\u001e-iq^\t%",
         "\u0018&^(bc\u0006.Dg/y\u001c$];>s\u001c3\u0006(8y\u001f.Kg\rb\u001d*A*\u000ey\u001d+M(\"",
         "b\u001a\u0004e9\u000bb\u001a\u001395\u0004xQ\u0013'5\u0011\u007f G\u007fb",
         "*\u001f,\u0004\u0013:$\u0016k\f\u0014!i\u0017&MJ\u0002\t v3I4\u0002\u0010;\u001eIluHj\u00026/-\nV',:t?J.2%5\u001dq'\t<>7N\n\u0013\u0018\u001d\ni\u001c ;\u007f\u00122\u001aN=\u0003\u001608\u001b\u00003.D];>\b\u0019f\u0019<g\u001d)Z,\"\u0005\u000e\";/3\u001e\bB4\u000e\u000b-*\u0015e \u001e",
         ">dCb\u001ce0m\u0004j\u001b~}lI+&y\"X\bJ<`<l&?/^\u0000L\u00017D?fL_{LP0yYv$Y!F\u000e=\u0013:7D:H&P0p\fE\u0007c\u001cl\u001499y\t2+E\u0018x#d7;M|?e\\w,}jYUy@O\u001cd:9AOdU;v8:\u001a1XG-.>%I[=S0[Xa!d:i\u0006n\u001dc&G4^\u0018N!U\u000b;\u0010\u007faE.^\u0001N=q\f\u007f\u0002K\u0010f ~Fc't7?\u0000;$b76\"g\u001eB4EEY'6\u0018f\"h6N>v$R\u0002S\u0000A\u0016a\tr `$~\u0000g\u001b|B=\u001dC\u0004B",
         "i{D,CRgr\u0003$DI*sNeEy2PX7zTK,:&ah~s\t\u000eYk`|0qo\u0005fX?r{i<N- AP~w\"\u0018nvJo%tnvJd]%N\n5,(\u0014\u0012YHZ\u0005 PjBW\u0006xZ\f~k\u0000%xrHd(\u0017^UIy_\u001bni=m94|",
         "8\"\u001bR,j6+\\Z+q{*\u0011\u001bsk\u001c\u0001`p\bK#\u0013C\r\u000ev%\u0006\rE5mmv{y\"2\u0012\u0006Mh+S\u0018?^\u000e\u000e1`5FX$L'ssh&5\u001f,}P)=/\u0014\u0000N7O9r\u007fX30&~wx\u001fgb\u0015{Q\u0003_>\u0010\u0005\u0006\n|\u0003\bzIsg\u0011,Yu/",
         "&kc~tC(b$vsXeci7pk\u0005K/EGhyK$&[m/F\u0015$_X\u0007o\u001aU+_\u0003t\u0018c|\u001ezv{Qh\u0018\u0007w'P%`\fDx@W\u0014\tm\u0001q[T*>z#|}8H\u0000~{c3;|ur\u0018\u000f<>evH&?\bi[\\{?>US[$I\u0006'Z",
         "%Or\u0001x\u001c%Oe]t\u0013?\u0004eCt\u00068u0\u0017-E",
         " ac\u0015,\u0003 atI \f:*tW \u0019=[&\rt\\",
         "l<\u0014\u0003uVl<\u0003_yYvw\u0003AyLq\u0006Q\u001d)\u00077",
         "\u0000Ln:k\u0017\u000eE)2l\fCDdsVL>gp1:\u000e)x'.A@^\u001c)gl7\u0004B&'l!5Q\u0019\u0006R\u001aYY\faU\u0012\u0005E\u00143S!\u000bh\u0007=C\u0000UO\u00016hK$~0\u0019O\u0011>^w`:O&M\u00118e\u0015\u001fd*4l/;[\u00159k?8y\u000b3;\b(\u001c0\u0005k",
         "[RH.\u0017(P]Yaj0CZP(",
         "E\u00023\u001d\u00106K\u000bt\u0015\u0017-\u0006\n9T)\rbVs\u0013N#b\bo\u0012K\u0014]\u001dn\t\b(J\u000b/F@\u0014o2Y9,\bz Y91\u001b\u001aU,: \b\u001b\u0004%H/:\\\u0006D\u001d\u000f\u001dA2*4Hjm\u0001kD0m\u0011\t\u007fI\u000f`kRX\u0000=\u0003\u001cSX),\fQ-NB0\r\u001e1e\u0007+",
         "5I!-y >F0b\u0012\"*E",
         "-!\u0011Pmb#(VXjyn)\u001b\u0019AN7\u0001ZQO;\u000f)z\u000ehJ/ n[J5v\u0003[V}\\2sHI1c\"7WkMH\u000e\"YzFB\u0002sJWFB\u0018\u0000XWe^3%kzEZ\u00053V\u0005ID\u0011&T|N:r#Wk2T4\u0014uQckt\u0011\bpHh\u0014}zpE",
         "0\u001f\u0004\u0010jn0\u001f\u0013Lfa*T\u0013Rft-%C\u000f7",
         "\r~6Q*\u0003\u0006q'\u001eV\u001a\tq!Rh\n",
         "oDs\u007f:caM4w=x,Ly6 cU@*w043I+E\u0005;lq\tf&M@\u00119k$@:S.d?ikilb:?Nc\np\u001ab3\u0018;!bFkR\rS\u0004`QX\u0007a#^lC\u0010u>m[\u0010n*\u000b;4o\u001b#\u000b=[P\b^)~jl(f&X6Cotk(o\u0005yjf]J\u0015\u0011!;bgXdc6]eu/x\u0004C{E\u0017\\\u0018{Ib\rX\u001akWXeB\u001aBJe-xbUN\u0011\u000f%\u0002uPH)W\tm0x,_\u00005Hun*?<kL)&%~o\u0013oV?C`u$+=MVtlx i6e\u001aa",
         "fRn\u0018\u001d(h[)\u0010\u001a3%ZdQ \u007f\u007fp\u0011:\u0018):~r\u0016.5\\v7\u0013\u000e y\\x\u001c;\f=`y\u0001<\u0013RF\t\u0000'\b|p\u000e&.\u0015`vy?,+LM\f!'%2@/G\u0010>se#\fG1Xv(\u00061\u007feQ8316i\\\u0016\u0017\u0018wX{s\u0013$)ZF+, ",
         "\t?O\u0011\u0014)\t?XM\u0018&\u0013tXS\u00183\u0014\u0005\t\u0007Mv",
         "I&JvAOI&]*M@Sm]4MUT\u001c\f`\u0018\u0010\u0003 R9_Uxq\u0006l\u001b",
         "\u0007r^\u0006R\u001e\t{\u0019\u000eU\u0005DzTOH\u001e=v\u0007\u000eXI[\u007f\u0006<mF\u0004G$\u001fN0('\u0014\u0012L=Re\u0003\u001dW\u0014\u0003_A\u001bRB&U'\tr\u001f[.\u0016X\n;\u0003d *l\u001d9n*\u0018K#\u0004u=\fV\u00103&CScF\\Y6Zc@3f%'A\u0003\u0002Z\u0005\u001fN%^uB\r\u0003",
         "3\bIT3b3\b^\b?m)C^\u0016?x.2\u000fOg=",
         "\u001el{dM(\u0010e<lJ3]dq-Uw\u0006N\u0018PL7?P\u000fm\u0011\u0012\"E\u0005Mf64E,{g\n1Y;=I7#s;Gr!Bf\u001dNB\u0015B?0j~4 1:>\u0017\u0012:A6gp\u00055K%;F,\u0001;'m~/GQ-Sl,EN7^W,*q%;L\"D|!Au",
         "*Us_\u0002\u0000*Ud\u0003\u000e\u000f0\u001ed\u001d\u000e\u001a7o6FVP",
         "\u0010\u0002lAuX\u001b\r}\u000e\u0019[\u0015\u000f\u007fA5",
         "\u0012<#o[f\u001c5dg\\}Q4)&\\}\u001bhg2BC\u00182x6vG\u000e\u000f;pFS<i:KF<-.|0jj\u001ej\\IEh*1c3[`\n\u001f\u007fOKL'\u0011g@\n?\u0016+U:zA)\u0000U4f}>\u0012=RZcI`O7\u0005f\r4~e_O\bjxF\u000bF>\u0017FxS",
         "y3\u0013}2Aw:Tu5Z:;\u00194:@@<ui,\u001d}!mc-`m\"\u000b^?\u0017}\fEy#]W8{@\f\u0019z\u0013yQ\ntB\"\u0005q*\u007fy2\\x+\u001fe\"H$\n\u001b\\<MJ=JF\u0000uE\u0019vcgO'5\\XfWFcGZ\u001fR{\u001d\u0018V\u0003df0m`!\u000fD>",
         "0\u00008|\u007f\f>\t\u007ftx\u0017s\b25T;%=G[/\u0010\u001a/te$\u0010\r\u0000}XC-\u000f\bug'*\u00104wE\u007f\t\u0012\u0017#T\".\u0012)PDx\u0011\u0016\u0003~'\"6\u0004(tz \u001am\u000f}Ps\rh)T`Y./\u0006nCw-5\u001f]#!\f%\u0000rt~\"1Vn$}\u0004>\u0006w(g",
         "Dc\tsm(Ol\u0018<\u0000,Op,w21Kl\u001cw",
         "8F\u000f.\u0015n6OH&\u0012u{N\u0005gML\u0003Q\u0012&6[2{U\u000e*k4\u001bu\u0001,76Kc\u001a\u000ey\u0016\u0014`z9{\u0010Gw0\u0011m vt\u0006\u001agg\u0017ds\u0012p9\u0012B0\u00106$\u0017u\u000fIC'n\u0016+\u000eV\u001c\u0012E:;u\u0019fq1\u0005F\u0002oS\u0011\u0011ecGL\u0006\u0013i\u0011\u001bYt\u0015",
         "A\u001dG\u001bwWA\u001dPG{X[VPY{M\\'\u0002\u0004+\r",
         "`ZVV#|`ZA\n/sz\u0011A\u0014/f}`\u0010Ax%",
         "9\u0003\u0016z\u001e|7\nQr\u0019gz\u000b\u001c3:!`\u0014nc6Bc<\u000bT\u0006u$\bjDGC\u0003-nREE\u001b2}&%^9\u0010]b3C;$LM0r,/`%BKg(zt\u0014u62\u000fC\u001dUf4\u000ef9*\u001a jb\u0003E\u00064Mq3Z!TV/:k=SNn;',0ba8",
         "/\n\u001c\u0000\u0013,/\n\u000b\\\u001f#5A\u000bB\u001f620Z\u0018Fu",
         "?Q%\u0011+h?Q2M'g%\u001a2S'r\"kg\u0007p3",
         "\u0007\u0016g2IS\t\u001f :NHD\u001em{ueZ\u0012,\tHP/+\u0003/k[\u0004\u001f\r\u0017o^'?\r\u0011pY3A\u0000*av.\"\u000f\u001cQ^\u0010\u001d\u007f'd^SF\u0013gII9\u001e?fR[\u0003\u001b\fhvv;G\u0002m\u0013r\u000f\u001d?\u001bvd,\u00049\u001dK\tS93\u001a\u0018\u007f\b\u001a\u007f:\u0010_\u0000<{3j",
         "e.OD\n\ne.X\u0018\u0006\u0005\u007feX\u0006\u0006\u0010x\u0014\nYWZ",
         "N+K\u007fr\u0013N+\\#~\u001cT`\\=~\tS\u0011\u000ec)B",
         "q7`\u001e<#\u007f>'\u0016;82?jW0\u0016\u007f'\t\u001d\u00018Z\u001f})\r*F\u0002 \u001a&\u001fY\u00159B9yQk\u0000\u0001\u001b\r+\"/*'~e!\u0002A3~(b\u0018\u00036\u001el\u0007%)\u0013}Vf&+9\u007fze854/M\u00064\u0004b}\u007f`\f)%|,d\"\u0001\u0016\u001fZe>)'x.%\u001656",
         "Ho2\u0011[8Ffu\u0019\\#\u000bg8X|;QC%\u0014J.\u0013Yl8\u0005\u0019frU6f\u0014|?h=^\u0004dX{\u0016c\rh]h-[\u0002VDq&kci_]9\u0004/Kf/\u0017S1jKk-J\u000fKlH\u0016[eI~H\u0004qeP2IDseqx+6\u0002\u000f@^m\u0018\n3S=O?h",
         "1OGQ=\u0004?F\u0000Y:\u001frGM\u0018\u0019S)E\\Q\u0018#9_,IbX8O\u000eW\u0018\n\u0011L/N=)\u001dg\u0000_!\\\nM*^!\r5\\ZH\r!6a*I\u0012=\u0013N_v\u0011ZhRQ_\u001bR\u0006NQZa[mS#V\u0001 0gYN\u0003.)F%\u0005-[7I\u001f{\u0006>\u001eL3F\u001e",
         "E:o:\u0014,K3(2\u00137\u00062es\u000e\rR.8\u0001;$z938*\u000e\u001d\u0010#g3\u0011q\u001b-\u000e?\u0015E\r-\u0012.4|%\u0018!4\u0005K*0\u0012\u001evJg\u001b\u001d<)O\u001a4\r$\u001aj\u0016\u000b1E+b,$6/9z5\u001825\u0017I\u00177&\u0018%\u001b15#0,yfy\u0003\u0011tX\u001e9oH",
         "<d`rYc7kq=1c9db",
         float.class,
         "$\u001fx\u0006\u001d\f*\u0016?\u000e\u001a\u0017g\u0017rO9V3<\u001e<D1\u001e5!\r0/'Oo\u0002;$\u0006N\u00142\f6\nM8\u000f;P1O&\f\u0010\u0004p\u0017\u0012#9'!\u0019\u0014\u001a$Q\u0001\u0014%\u001a\u000e\u0005,/b\u0003C)\u000b\r\u0001\r\u001c9z\u001b\u0019Y  |\u00197(1\u000e\u0004\u000f\u0012(:Z#\u0014\u001e\u0007\u0002*\u00182\u0000\u00001",
         "LV\rf\u00197B_Jn\u001e,\u000f^\u0007/\u00153\u0015\\\u001bY\u001e/r_Vd&\u0013\u0014fGD\u0004\u0013E]Y|\u001d-lbZd\u0001(\u0013\u007fWj1\u000b[P\u0012g=5kak`8kn\u0004j92+\u0012c`G *\u0019AJi\u0013ij\u0002sq\u001e-\u0013k`a\u0013\u0016FDQ\u007f#<PZS^H>DbIm\u0014",
         "K\u001e\u00144>sE\u0017S<9h\b\u0016\u001e}&_|\u0002p\t\u000f/s+\u000b)\u001dSH\u001d\t\u0017\u0018da5\u0003 !H\u0017K\u000e\u0003.(`(\u000el;y\u001e\u001f}\u0011\u001dNu\u001f\u000b`&/\u0012Cj\n=)Q\u0019\u000encTI\u000bj\u000f\u0011EsL\b6/Nc2R\r\u0012HD\u0018y\u001b\u0002Lq,\\08~e\ft\u001b3",
         "\u00026\u001b\t4m\u00026\fU8b\u0018}\fK8w\u001f\fX\u0013m",
         "\u001b\u001a#\u0006\\y\u0015\u0013d\u000e[bX\u0012)Ofe\u0007&h.||\u0019\u0012F[oB%2aS\u0004#C2?\u001f\fL\u0015\u00079\u0012dE\u00048nYS&\u0012:Z,fL\u0015\u000el!G\u007f9\u0012t]ye,LK!Xd\u0006\u001aW_\r`\u001a\u001b<\u0013laO'5\u001d\u0000S9\u001aZ]\u0001SA+[\u0012x&?O8#m2\u001b[):]U\u001c2X)b~#\u0014X\nCe9IYSy}\u001b\u0016_\u0013^Y\fN[:q.07{>Y}\u00146U8_!\u0017:A\u000fvQC:?XQx7\u0013t\u0005F{08B[\ru \u0013b\u0012\u0004\".\u001e~'\u0005O?;Z1zA\u000e(8:y$9*dS",
         "EX~b'dKQ9j \u007f\u0006Pt+7OL\u0005>i(<p\u000beX Clv\u001dI BPK\u0004?{^\u0010k3>'g}|`m\bhX\\\u001aK*riq\u0019N\r\u007f\u001cw%h<iJ\b#C\u000fQ\u001aG1g\u0001c|K\u0017]\u001fsIU\u0002gxcB^iM\u0018>Jq\u0003D>eI\u0005\u0006a\n",
         "\u0016\u0013]L`7\u0018\u001a\u001aDg,U\u001bW\u0005Z+\n/\u0016d@2\u0014\u001b8\u0011S\f(;\u001f\u00198mN;AU0\u0002\u0018\u000eGXX\u000b\t1\u0010\u0013oh\u001f3$fZ\u0002\u0018\u0007\u0012k{14\u001b\n\u0017E+!E5kd*\u000b\u0013)\u00151.\u0017\u0012BYP/B.KW<\u001d4\u0013$\u0017=\u001dL\"%XDh2FFiQ|\u0016RWSp7\u000f2#ls\u0012+\u0004&o_jN'!Vh\u000e\u0002'\u0017V@\u000f\u001c\u0014\u0017uC.O\u00121HH\u001a#\u0005\u001b\u0012P(\u0018\u00115Fe,\r<\u001bLxm\t8\u0007\u0014:-I\u0002#\u0013^(>\u0006\u0000\u0013N\u0014\b\u0014\u0007Ll>9:\u0012t;\u0015\"CDDz=\u001d\u000f6{",
         "\"\u0013d\u0010SK,\u001a#\u0018TPa\u001bnYrK \u0000\u0013\u001amt?\u0014-9VFw8\"5ss&8\u0012D\\K)\u0018=\u0005\bF65\u0006\u001aRi\u0015\u001c\u001e\u0005B@$\"\u0018OnN\u0004\u000f\u001fO]U%B#I[o\b\u0006\b,KK\t3\u001f?\u000bAy9\u007f\u0015\r]&2-O`o\u001aD\u00186Pq{\u001e\t\fm",
         "VD^k\u007frXM\u0019cxi\u0015LT\"\u007fOYx*EL~\t\u0017\b^loqg&qDJ\u000eB\u0007E\"i\nh\u0004NyP\tF:huNtn(`XL]P\u0011|G~bT\u0013h\"%^q\u0001mlTs\u0012\"ASUUW'3b)\rN\u0018cFV\b`6i\\(|@<Qq|\fl\u0019\\Q",
         "4\n\u0005v\u000fB:\u0003B~\bYw\u0002\u000f?.W\t'Bo\u0012l(\u0004lS\u001fE\u000e\u0004Cs\nAj\t\u0018X$\u0019\u000b?c+\"dk\u0003Br\u000ee\u001e=js_J2^\u001fv3I1\u001fJ}Sx#5\u001a]\u0016Z4(GU \u001d!\u0001IR,D/!f-\u0003]>XSI\u0017\u007f+\u0006A#5g\u000e*Jb4",
         "BIQ\u0007AbBIF[MmX\u0002FEMx_s\u0017\u001d\u001f",
         "\u0005_\u0002*$m\u0005_\u0015v(b\u001f\u0014\u0015h(w\u0018eD2y0",
         " n\t@\u0014: n\u001e\u001c\u00185:%\u001e\u0002\u0018 =TL\\@j",
         double.class,
         "H[\u0005r*7FRBz-,\u000bS\u000f;07r_\\z `\u0014V]H\u0015oKn\u007fk6\u0019g\u000eOf4\u0014\u001dLXi/=Lv\u001ao*ki||}\n6\u0014\u0007M,r\u0012LM{^\u00144vGql3\nK\\fx.9|\u000f\u0018'\u001bo\u0013pm.\u001bi|O~S9*Ms^k6\f\u0011\\\u0019y{|H\u001a\u000fm:7Qz{R9\u0012uL~Q\u0015j\u0010oyh\"\u000e\\oOh\n\u000fB\\OK\t.\u0011Ziv\u0002\u001a}MC,\u001a(FYmx/,StCr2mWp_*p-\u0017J{-\u0014(`NX-\u0004\u0014V\\_r&>grJJq\u0015|\u000b\u001cz0=CGnE",
         "\u001d\u0004T$%\u0006\u0016\u000bEkO\u0005\u0002\u0007N ",
         ")ERNvi'L\u0015FqrjMX\u0007V6,P:Npbt\u0015HYQ@\nr2HsP-s\u0012\u001a/HtIOmTV\u000bN&a&A\rS)\u0015lB\u0017J\u001fQjK\u0016m\u000fTw@wq7zsn/VK{Ya\u0012B8RmB\u0015c\u0005slL\u0001E\u0013\u0013zC*\u0011)l-w>m\u0013{l",
         "\u001c_Z\u0019bX\u001e]\u0001E\\\u0004\u0016[`\u001c8\u0018\u001d'\u0007\u001e\"Z\u0001\u001cF\u000ffTp",
         "\u000bY6O/3T\u0012>@p\rS\u000f{h.qI5`l+j[\u0015\u0007\u001b$s\r\u0018<Z57\u0003i>\u0013w\u007fX\u0005k\u00185}Xi",
         "^\u0007,7A`O[xz9t]@u,UF\u000b\u0005(w\b\u0011R_twUaJ\u0003y!9",
         "+hg\t\u0011,*|q\u0007t,-~s\u0018to+{!\u0015O.:?/dJ3~x`ZMkqf\u001e",
         "\u007f\u0002q\u0018NPn^%U6D|E(\u0003Zv,\byT6\u0018-R%[\rB-\u0007r^6_(@(\u0005\u000eO\u007fPxd",
         "|TO,FB*S\u0005,+@\u007fJ 9OR\u007f6G4MSpT\f,Y\u0014\u0012",
         "'\u0014):u\u001bzP'<- {\u0004tQ+}fa20*lcR>PZy}K3GnRzP\u0016mWCgr\u0014aqYbE\u001eN'N{W&pv\u0010XR<zNp%N?;,\u001bAA#jfNP\u0014\u0002j|[/o$y/\u001f{\u0010`Yf{Un2OI\u001azJ mZba\u0019ab\u0017\u0019\"C5>,C\"\u0016b;\u0017",
         "\u000b\u0019Z\r\r\u0016\u000b\u0014I\u0004tOGVd!%A9G^=\u0012K\u000b\u0019Q\u0001\u0015W%+a\u00048P7\u0014\u0004\f\t\u0010'1a\u001d8L\u0013\u0013@\u001e=a\u0004?AZ\u0015V\u0016(\u0000\u001cMU\u0000(\t>\u0011o +zY/VT\u0007Y>\u001eG,!I8$s1\u001f~\n\u0017x\u0010?_8\bq\u0005\u0004C^Kl!\u001b}aMC\u0000\u001d^X\u0017\u001b\u000f\u000bUaJOU\u0007F_M\u0017Z\u00198",
         "J*+Yk\u0015K>=W\u000e\n\rk4\u000bc-x5\u000e\u0005R\r@9c\u000bA_a\n+L1?J\r\u001c[Q\u0004a\u00032WP5J?oxp\r\u001b\u0003\u0002ShU\u001d,\u001eJS(\u0018>\u0002U?\u001eG)8ZS?K}\bytU\u007f\b3\u000f4Vy'=\u0004>4p7cza*b}+n3#}+\u001340\n\u001f:,\n7R\u0010$R",
         "\u0012\u001cd$\u000eNXH<56WN\u0000\u0014\u000ffR<Bf?[\u007f&~\tolX&`\u001d\nD\\\u0010s\u0014\u0012su\u001bb\u0011\u0011\u000e\u0002\u0012q1\ndJRukhIH<j8\u000bpC]p\u0002\u001bGl\u001cek\u0013U_-@\u0016\rMj\u0002W\u001e)\\b\u0006g\u0012,uN\u001d\u0012g\u0013{x(a:1L_<]8U\u000fY\u001c\u0013*nNHX\u001d[l]L]]`-L\bS,e0\bO\u001c\u0012bh\u0007Qb",
         "P\u0019Uk?\u007fP\u0014FbF&\u001cVG:\u001f\u0003\f>\fg .AKNj\u001f,l\u0000UX\u00012\\8qD9\u0000{\"uF)\u001eAJoF\u0000\u0003|\u0002U>\u0017\u0007\b \b^7\u0019Q\u0006zU/ya\u0003r\\w\u0001lA\u0007c~\"U\u0006\u000by<&\n@{c\u0001)l\u000b\u0006a\u000f\u001fmCU|+\u007f|5L\u0007\u007f-V\u0018\f`4.T\u0000L\u0007x&\u000e\u0007I9\u007f~\u0001\u00197",
         "8\u001f\u001bDj\u0003g\u0018\u0002\u0004)?d\fUd\u0016njrD^\nY`@\u001aQ6^|n(a3s{|\u0017\u0004;B;l2a*sgX\u0010@)vJO<Am^}]+\u0000+\u0006~K+\t\tZDk(znd}\u001f\u0004Y\tUlg\"I\u000foXz\u001c~=\\S[<_\u000fCZN\u0007Ci\u0000Gj\u0018}VV~A\u0001YkG|ZH8o\u000e9R\u0013T:\u0005{P\u00138hZ?]\u0007\u0006o\u00020Cy",
         "\u001a\tI`lt\u0001\u0013\u001fa\f`\u0007\u0016}sS@\u0001OxDP_?\u001aGCbZ-\u000eNwPJ /AR~_\u00154zVO^E<E?`e1\u0019YPnfC\u0014\u001bOSYD4\u001fDQe\u0018KKHbV'\u001f\u001cV1}6\r^|5:2\u0018dChI\u0006\u000e\u007f|`l=(nCv|\u0007\u0017R\u000e5b\u001a\u000fBl~z\u000eH 0i8\u0001\r\u001e717\u001fs",
         "PN\u0000on\u0002\fN\u00009rz\rJ_lF\u001b\u0015Ved@\u001d\u0014G]n\f\u0011\b@Ego\u0007S_^\u00035\u001b\u000fTAse\u001c\n@_\u0003",
         "\u001b^t<ODY\u0019-f&K\nO\u0015\u0014I_w?%h\u0018ud\u001c5\u0013iR\u001b\u0019p.@~B\rz2BVb,8m\u0016I\u001e35*\u0016IY\u000e\u00152z_LZ\u0014\u0007^vk-:8}t{[\u000e\u0015`rO\t,\t@\u001fe\u0006\f\u001eC_i&u\u0011\\OT\\\u000b\u0019Dl|X\t\u0017I~X[\u0010W\u001fEX\\;l^T\u001cRJk\\\u0017\u0019\u0003 0FNDc",
         "(p\u0002cXR)pX7a\u0007k=OD02\u0007KST>:>a\u000ej\u0010\u000b--\u0003Z\b-?cMn\r$5[aj\u000eS%xtD^\u001c\u0000ZtR\u0006:\f^q[-Y'iGr9\u0000\nP}X\u0010\u0013%xqu\u001a)\u000eXOC_S.[}I]!\u0001M\u0005V\u000f^za\u000e[&'9HU\n]\u0018~._`\u0006\u0002's?",
         "\n<#y6\"W($e\tz\u0019\u007fA#oBImT^ttG\nSY4OR.csbYw\u0012KQN{y.#Xb\\u\u0014b{7Nj\u0017\\[7qe#%EG$u\u0011&\"0mznPAMcd7R]H]\u000b\u0003}WyO\nb&aL'V\u0019)BY'Z\u0019{vMCj\f@\u001a0tKlh!qe\u000fb\u0019$l!H-'#4.VS",
         "\b\u0005\u0019L\u00011JB@\u0016h>\u0019\u0014Db12\fDY\u0017\u00074qXHd,\u0015^FG^:\u0005~[LZ,\u0002TcH\u0018*1\u000eE\u0017v\u0013kMSHu\u0005+\nQlA\u000e`yCFn\u0013\"O~\u0018A\u0013\u0018i\tJE3!ZydL\u0014\u0017v}Ha\u0006&hS^w\u0010\u0011{HGu%\u0017l\bE'Q0K\u0007V\u001c\u0010!\u000f\t'\u0019\reHF\u0019\u001eUjV8",
         "\u000bs`5gxTtyu$DW`.'\u001e\bJr<-+5k\u0010n\u000e\u0005\"B\u0002R38=vws\u00199\u0005k\u0015k\n< \r\ta\u00052x\u007fs^tb+n\u0014_s\u0010\u0018{\ng\u0004\"%\u000f/^r\u0015\u000fCrF\u00066\u0005t.rvc&\u007f\ty30\u001an\u0005Lub\u0003@t:4d\rt\u0000e\u0015[-M-z(f<O63Ie!\f1|wby\u0003/\u0002",
         "IM\u0002sr5I@\u0011z\u000bl\u0005\u0002\u001anluev%mIQSs&A14pt\u001fvUxpB\u001f^TfCB<]u5Ed\u0001VAYRN[NsbF`\u000f{wwkN\u0005f6soR]$v3UvZ@sDQUZPOrCR\u0005reCmG=%NX\u0014\u0011\rdfgXc2\u001f2dC\u0010\u001f|jyPT\f\u001f5l\u0017S\u001e!24\u0018M`",
         ")\u0003\u0000kA(l\u001b\fa\u007f-|K-:\u0005.2;+(9\u0007a[_g2,<;,8!q:\r\u0002\u001e?\u0003:W\u001c>D#*^,b\u000f6\u001e\u0007::\u001e'\u0013[\u0007\u0015&-\u0010$V\u0006\u0011w=><\b3)>=\u001c\u0018\u0003\u000e\u001d\u0016\u0017\u0005D*`;=\u001d\u001e)-'\u0007\n#1o )\u0017'.<9*ZF#.X\u0017a\u00072jVff\u0005qo\u0007\f=\u001f(2g",
         "?I\u0000\u001ei/mL\u0005F~\u001fc^L\u0006jxz>89i]^\b=:E%;+:\u0003rAw+\f\u0003Z@i\u0018\f Ya:\u001e*\u001dRUV\t\u0000GJgm\u001d.\u0013\u007fcx0\u0000\u0019b\"|4\u001cA b<\u000e8FDgK\n\u001bFT[}\u0018\u001c\u0019vqL6\t!!ZWO_\u0011`rh\u0003-.\u001b&:NZC%%|\u0015\u001d@\u001b#|K_\u001cqxf\u0012\u0002|",
         "<>\u0005s\u007fi3+E/\u0018amx70R>\u0011\u001f$v'y\b9-3dV/\u0011\u000e/)O%\t&\u000ef9\u0013?,)F~\u001b\u0019!\u0012Db\u0003\u0006.tDO\u000e.\u001d,}X;00>fO#90&v}\u000e\u001e.q%{p\u0005&\u0016jyz3\u00111b\u007f=>\r1`Kq\u0018\f2QG\u0013,;L!o?k\rw`~{e|usz~%G4b>pT",
         "!m8\u0017\u00162!ym\u0007&h>l5\u000bJZo/jQ&4k)'\u0017Xu!|(\u0005&",
         "hM#0\u0014V)\u0007v?\u0006(-\u0012A>\u0015I7\u001a\u001a'RHiK}:\u001fL3u",
         "\n6p,Q\u0007]8`l\u0001;V4r1\bWd`7hP\u00073`o7\u0016CC0h2\u0002]3",
         "F+(!Q\u001eD)s}oYG-!7\u0014N`\"0 \u0014#\u001382r\u001e\u0018R)v|o\u001aA-s<T[Pi}M",
         "??M?u)c9O`\u00131(i\u000fCT\u0006@\u001a\"ph\u001b:zHlyk\u007f\u00183l/\rd\u007f\u000b}S\u001d]{\u0018oY7{$\bRR=j\u001c-UH\u000b|~5Kp\u001d]!3>Q\u0005I.5`P\u000b\\%=HW$;%,dO\u001dx)<>CnV\u001c\u000bqP\u001fn.<>niV\u0014,\u000f*?zz\u00034k.>tr6x*;4Iwin5ENu*kd/\u0015os6\u0004",
         "X~\u001fT\u0016y\u0005dKS+nK.a\u0014IJ\u0005db\u0007\u0014H\u00169\u001c%\u0014k\"K\u001e\u0000oY.3W\u0000OO\u0002m\\3Td:bK\u0013Ae\tyv\r@F?RD\rPQ\u0019PF;Vw=de\u0010sy\u001cCX/us\u0015K\u001e5\u0017B6\\m\u0015\u0017w\u0015=\u001e;@[&My\u000b\u0017N.i~j\u0012`\u0019=WQSq]3&TN5\u001a|\u0018S\u0016:\u0004\u0002",
         "\u0005+ H\u001e\u0011\u0018f$\u0012 \u001d\u0007p<\u0019A\u0010\u001b\u00161\u001e\u001d\u001a\u001cn \n\u001cL`*:I\u001f\u0016\nq \u0010Bv",
         "M*Q,\u0002#\\v\u0005az7Nm\b7\u0016\u0005\u001e,VnER\u001a(\rn\u0014+\u001bz\u0017<BR",
         "l\u0001\t4\u001cK}]]yd_oFP/\bm<\u0002\ryd[|W\u000b1\u0016\\\u007fH\u000bHX@;\u0005P\"\u0003ZbX0",
         "p4%Q\u0018.p96Xauv\u001b&F\bxt:G\u0003\u0004,m)y\u0004\\#sW",
         "4G/\u0018\u001f8$\u0000(\u001ex`#\u0007%@\u0014RwA~\u0019C\u00055A7M\u0018tqJ%\u0016x",
         "r91t;\u0018s9k \u0002Og4m{kL\u001dagc=Y& v'3(",
         "btHIZ+by[@#r.;PTDkNOoWaOxJl{\u0019*[MUL}f[{Ud|xh{vg]+n]KliGyw\u0011t[|mYEA_i@wO\\\u001emDk\u0017\u001e^-~O\u0010z[Zzl\u0010jglhkOHM]F~w\u001ffF?(G^NysZx%\\,dgW\u0019H+<q*\u001bF)\u007fi\u0014\u001c\u001e&a\u0017",
         "~,n{\u000er)\"~;^N\".lfW\"\u0010z)?\u000fsGzq`I67*ve](G",
         "W\u0016\u000e;}WFJZv\u0005CTQW iq\u0006\u0016\rz\u0005\u001aC\u0014\b'oAYMUG",
         "Xu\u001fg/\u001c\b-Za%~\u0004aIZ;7,vUJ\r\u0004 \u000b>x-O\u0000\u0014\u0018x4\u001b=\u0004\u00189:<\f17@+3\u000b7\u0001r6\u0001P&\u0003r6:<\u0013ZZ%\u001c\u0004\u0011\n@2\u0005<\u0011%9$ 8r\u001c{#\u0015\u0018$*C{\u001a\u0005/+F1&!r\f8\u001b8[(YI*\u0012\f\u0007(IJ\f\u001c \u001e0u\f\bu\u000e\u0000",
         "s(B\"\u0003Rv~\u001b!\b5/*\u00019\u0001Y\u001d~Ec[5s(B\"\u0003Rv~\u001b!\b5s&\u001b \u001eE#!\u001e4\u00005",
         "\b/5\u001f2{\u0019saRJo\u000bhl\u0004&]\\(<Yz\nZn5\\*`\u0001tl\u0001J",
         "\bY\u0017S\u0007;_W\u0007\u0013W\u0007T[\u0015N^kf\u000fP\u0017\u000691\u000f\bH@\u007fA_\u000fMTa1",
         "~L\u0015jES'W\u0014b>Zh\u0006WrYC\brhq|g>wk]\u0004\u0002\u001dpRj`N\u001dFRBaP.FqA@\u0003(`LJto?J\u0016RFT+dBgBA\u0006JHz\u0003E\u0002V\u00108C\u00058r\u0017\\Fr<Q\u0017LzD.VHnPu\u0000Cp9{ny\u0015@xSQ5g\u007f\u0003\u0005\u000f{UBf\u0006Y~H-:UA{[\u0016{D\u0005u*",
         "\u0001'0k^o\u0010{d&&{\u0002`ipJIP'0'\u0017\u001eVs6lCyS%ooH\u001e",
         "\u000bG=hQ\u0002]@wh<\nI\tlp{\u001e\u0003I`Dn,Xx^s\u0007R'\u001c}oY\u0010\\_<db U@aJ\u0001*\u001b\u001fRN~%7iLS\u0004+4{G(RU\u001b\u001c<}e\u0001\b\u001a7~n\t\f\u001dA/s(\u0002]sX\u0005=<]QmW\"(\u0018ByM\r\u0005Ape|\u0014 b2\u0014YR\u0005\u001d2sD\u001f\u0001G\f-W\u0011ZT7lFUT%2q\u0002\u0012\u001b\u001b5)\r\fe",
         "'1'/6F'<4&O\u001fk~\u0019\u0003\u001e\u0011\u0015o#\u001f)\u001b'1,#.\u0007\t\u0003\u001c&\u0003\u0000\u001b<y.2@\u000b\u0019\u001c?\u0003\u001c?;=<\u00061(\u0017<x.\u0006:\u0000}>v\u0005,\u0000t\u001c*?\f\u0003\u0007{\u0014\u0006x/$\u001c%\u0017\u0000\t4\u001a\u001f#\u001d7\u0003(,(<\u0017\"\u001a3!),>|p<\r3\u0000C6D~i*~>\u001f}iE}*D:,{zrK$R",
         "\to\u0012\u0004L\u0000^w\u001b\b<\u0019\u0015>A Z\u001fC\u007f2%Q\u0012\u0004n\u000e7\\\u000ev\\K\u0001\u0003L\\*3\u0012sFwo\u0019.x\"c_N\u0001\u0007!W^!\u0017B,\u0004v>!M\u0000\u0002C1\u0007M\u0003kn\u001e\t\\\u0013V+\u0001QV\u0003~(\f\tx?`^\u0011\u000fz?Ij\u0001:S\u0018Yl!Rc\u0013HQ)k\u0005\u0017G-\u0001PD\u0006\u0003#pWFE\u0006r\u001a\f\\\u001c[\u0012",
         "D\u0016\u001b$y\u0018\u0006QB~\u0010\u0017U\u0007\u00185`8BIF5Y/Fo]%|3@EU6i8\u0004\u0016w3w\u001fBfN/R\u0013\u0018BD(v\u0018\u0018HetV(4Ki~j1EB_ ^8\u0019Q`\nN\u0014(kG5kC\u000b@c(lH#yN\u0017K\u0010\u0006lJ\u0013Y*(Sl\u000b{N\u0018MfO)\u0019\u0007\u0014Tth\bC\u001a%sjKFKO(p\u0012\u001b+",
         "q\u001b*zPSq\u001bkp\u00153-\nzFIo8I\n/_\t5\u001d\u0004WIa\u0006T*ErA\u0013}\u0015eLw\u0017g\u0017La\u0002yV\u000fYV\u0002\rJ\u001a{rTt{\u0007T\u0013\f\u0011Z\u000fw\u0016MrzmiN~!i6x\u0016xqt\nqjav\\\u0010jjo\u0011\u0018\u0012mV\u000b&m*H\u0013U\u0013J0x/\n#Xie\u0014K2\u001cg\u0014\u0013Iq\u00196~HS(DV",
         "\\\u001cr\b\u001esG\u0006$\t~S~\u001eJ7\u001fjU\u0005&<C8D&D\"AXc\u0001\u007f\u001d\u001b9\u0007&|\u0014\u000f9c&!\u00067ZK8K[\u0001Xs+r\r\u0003exXqZ0lt\u0001T\u001c2{c\tF:&ze6*,:dzYy\u001c\fo\u0006%|;.GT_J=>jp!k_>qZ*[f\u0015`W\u001a\u007f\u0005\u0003;H\u0001\u001b_\u0015\u007f\u0005\u0017 \u001e\u0004;\u000bf",
         "W*:R3!\u000f\"\u007f\u00111@\u000b7+v\u001e}<Kc\\\u0003|0}WO\np\u0014*b|2|3rUA>\f4AwA\"\f\bY]i'.\u0015$jA\u001e9\u0000\u007fV\u0013 &5%WM\u0006\u001a\u0014t;s'\u0012 ug`e\u0018Sw9g:}0KMT7 %]jT\u0017:*@`n\u0016)^qWLXy\u0005e8]c8\u0014!6,d:W$gF? \u000ey\u0007",
         "\u001f+\u0006\u0016`_\u0005/Y\u0010]KHcp\b\u0003\u0015\r/QMd\u0013\u000b(Y\u0012\u0012o\u001e,|\u0000\u000fJ8\r_<\u0003M<%_.lV\u0016>\\ \u0007\u0017\\1\u007f\u000fm\u0014\r\u000bW2\u0004E\\r\u0007\u001f\u001aj=\fT4!w\r\u0015w\u000elv/w\\7'i\u0007,A\u001a;c<%vJ%`\u0016*g\u0014<\u0017\u0016\u001eqp!\u001e\u000b>T\u001b=N\u00075=",
         "\u007f]Db!zxW@kHv{B\u0000Vs$\"\u001bx=2$#G\u0012f(}~'",
         "\u000bT\t\u0014X\"\u000bY\u001a\u001d!{G\u001b\u0005=mfU\t\u000f\bPG7[,&Gn%g\u0011\u001bXZPF;\u001a`G2^(\u001fE!.T'\u0011\u001dSTkVANB3jQ3}W-R&\u0001@#\bkP6joUs$\u0015`X\tGT@CS.L\u0011\u0013\u007fB\"yWAflS\u000f\u0016GhX'P7x\u0018}\u000eH\u000f\u0002QqUJ\u000ex\u001f{UJ\u0015F\u0018#ZTk",
         "lh\u000fO5+ha\\\u0011J9l-eB0o>1\u000f\u0019*6cQ",
         "D?\u0012?|\u0017\u00045I>(r\u0018\u007f\u0002>g\u0014\u001d5b=y\"%\u0010n<a+G\fo4)<\"cR0c \u0019ln#S=<,m\u0001E51\nD0~\u000e8\u0002w3IC\u0006\u0003j\u0010\\8;7g\u0006a5=\u000el<[\u0013B)N\u0002AKL2r\u001b[\u001b\u000f-q\u0004S1;1\u0017\u0013&#\u0004cr!\u0019N\u0007j\u0011=s\u0015\u001d3L] \u0019\u0003l_fa\bGb.c|L\u0000-\u0010d$C\u001eS",
         "|}n?\u0015,}ix1p3;<~\u0012\u000bmJMv\u001c9$\\oj0@\u0013voK\u0002\n\u001dhNk6\u00141&]U\u000b\n\u0013p.&m13Jwu\u0015K\rOMj6O\u0007smw ?.* Sh\u000f\u001fkkm\u0012;\u0019+Ko->.yzr0>\u0014SS[\u000e\u0012\u0018&lOb\u0013$FJ'R\u001b7zls1\rlew\u0017k\u001b((a,*\nl&\u0010+(Iiwzp2\u00104\u0017",
         "G'Yxo\u0016\u0005`\u0000\"\u0006\u0019V6;SW\u0017('\u0001O`\u001d\u001ay\u000esg\u00014K>vJ\u0006&t[~{F6Q>oJ\u001a\u0002s\u001flO7\u0015_\u001e(g\u0000\u0007H_n?\u0003\u0011HVLc91K%+]\u0000Eg\u0006Ll\u0011=A\u0016JV% \u007f!xe.\u0001_\u0000Jz'\u0014d\u001c,9:0{\"\u0013i\u001dGs^#h\u001d\u001d'g/|EEz\rtf\u001c\u0018\u001a[i?C\u001ap\u0000sf\u001ez",
         "!N.8#\u001f0\u0012zu[\u000b\"\tw#79rJ)y[R5L($1\t/\u0015uD",
         "t3_Gkr6t\u0006\u001d\u0002}e\"\u0001lR \rd\u001a\u0011ku\u0007`YNa`qN\u001ekS`w3X\u0014`R4a=o=tqo\u001dU@}\u000bA0\u0010M%pi\u0010cFb2J=Uig\tw\u000fsn~-b0V@^#o\\sI\u007ft0\u0013Js_\u0007R(W~R3A\u001cT;I\u0010m\u0011,;s71\u0010\u0017zbs?a\u0010x!vn\u000bKbx+\u000e",
         "PF)vd\\\t](~\u001fUF\fM_N[8\u001dwCyQ\nCx\u007f~M$qHzSJ6N-rb\n&kHcSV\u0012Ii`V{\u0005eh$~L\u0017r)b&O\u0001r @zu!qS'DLU]p@u]-{`FOi0EWt|b\u0011evFck\u0004^j  v AT\u001f&[\u0014\u001f`$gJP\u0011\u0011&tNUQ*ge\n[ ,e.U\u0013\u0010m`'\u0001j\u001et!bNT\u0019,.|0",
         "!vj\f\b~c13Vaq0g\u000e[\u000bMq2\u000e:*Zw4o\u001a\bEq7lX\\uc\"\u0004\u0018+Ig\u0019?'0fC\u00049:\u0002ES\u0004\u0017\u000b<h\"\u000b;Z\u0002nw-\u0005=\u0011La\u00190\u0017\fyS\u001a\u0013]<o!\u000515\u001dk~:i69\u007fM)\u0011 \u001bK#\u001b\u001e\u00158+C-\fgX\u007fbt%\\\u0019n&zTY\u0004*a5j^\\%\u007fK",
         "b6%p\u001fo`33}U\u001e47>\u000bG{6Z'pN&e=:=J|[",
         "{V\u0014bj\f{[\u0007k\u0013U7\u0019*NB[I\b\u0010RuQ{V\u001fnrMUd/k_JG[Jcn\nW~/r_Vc\\\u000eqZ{tp\u000f5rLfgNs*OpgGQvuPd46HL$H\u0017Qy]\\n\u0007WCiAP0epb`p\u0011WokuK\r1,vQT3\u000e*^%\n\u001b>uQt\f\u0015\u000e-U%H\b0*\r*Vv",
         "-o\u0005f\u007fz{hOf\u0012ro!hZC|\u00110RFtv#n]zsj\r\\m\u007f^m\u001fc\bwo-\u000fFmf^q;dLe[\\,HM!sk>_\fg+h(_\u0005EwR\b\\v\"Ik|pUExz\u0004VECBN\u0019hrqqE8HSCnL-sO%-Q\tlq\u001aw*#5\n}jg'o4\u007f~~rr\u000e|rk!\rZx#k.`\f\u007fikC",
         "\u0003Uxg/8\\\u0016ypEk\u0014@o\u007f9kdUag4k\u001bH:z)\u0006ZH:\u007f;8]\u00105aE",
         "[sHu/C\u0004%L\u0012'\u0016\u0015I7C)h\u0004s+t#ZZ|\u0017s?thL\u0012^8fW)\u001aoxvrL\u000b^$BPm\b[\tU|lLs>Gk-\n+=Qk$(w\u0007qhWOI>\u0005Dt(x/}bd.B\u001b`\\S\u001cq\u0010A|r.n\u0019TGnH-\u0004pXPww=]K(\u0017n:_\u0005\u0015Nv$F[w\u0005n0\u00019+\u0012,?D\u0007,J#!:",
         "#\rV\u0004\u0013kkX\r\fla}\u001esWP~\u000fN\u007f4SVjyO\u0003\u0014b\u000bi\u000e53G\u000f\u007f\f3+X\u001c\u000bl(\tz<Oz5\u000bN-`y\u0004\u001cE\u0001\b\u000b=WB\u001bY]\u0003\u0006XnnT#V^oKp\\*J\u000bOJ36^,\\z,\u0011>7\u0002s\u001d\r9/CrQ\u001cZ\u0003LqmRaoOHSU9`Q6",
         "pnJ\u001a.ja2\u001eWV~s)\u0013\u0001:L#jIVV'dlL\u0006<|~5\u0011fh~ (\rXo&/6s",
         "\u0006!\u0013e\u0019a\u0006,\u0000l`8Jn\u000149\u001dZ\u0006Ji\u00060\u0017s\bd92:8\u0013V',\n\u00007J\u001f\u001e-\u001a3H\u000f\u0000\u0017r)H&\u001d*:\u001301\u0019^\u0018NP\u0011\u0007\u0007><[\tg7;4RQ\u001f:yAmX<\u0003>Mw\u001a8\\x=m'7:3@o)\u0001;{\u0013r\ra*\r\n\tY<\u0016+\fg\u00024Z#\u0015\t^8X?\u000f7Y`W!q",
         "\u0018/;G|\"\u0017x0G\u0003v\u00058\u0007O8}oUcp=rp-\u001dkO/TR\u001dga+\u0018v`\u0016e.{xeEQvpJ+CZn\u0013(\u0017BdTE/#Lm\\o^&DjWDd\u0003~FIq(b\\~w@S=pebKd qglES\u0017vcLVM\u0017\u001fi]\u0012db.:xW++\u0015{i\u0013%Z\u0012y*\u0016t0IcsK\u0014",
         "\u0014pgNTk\u0005,3\u0003,\u007f\u00177>U@MDrd\u0002,&\u0000raRF}\u001a+<2",
         "P\\kc\u000e^Q\u000eq1X'\f\br=\u0007K>_0d^\u001bi\\48\u0004\\T\u000762\u000eEiYtd_G\u0003\u0002n=\u0002'",
         "\u0010l0\u0014:\u001cFkz\u0014W\u0014R\"{\u0012\u000b)\u00077l'2\u001c\u0014TsYg\u001b\fKJ0**'nl\u0007\u0017,@AE\"\u0015\u0010'K[7\u0017-C\u007fK1; \u0013|b\u0015\u0016\u001f\u0004EF\u0007'\u0011#P{!\u001a0\u001f_@\f\u00115\fIE9\n7\u0018a[%k \u0014cn\r3\u00151qL'0\u001f.2Chn\u001a\u00001pS/\u000bD?\u0001T-HAnk\u000f7\u0011\u001c\u000e",
         "u&\u001f!-au&^+h\u0001)7Ow\u0003;\u000f\u007f?-3S3v.\u00166G\u0015d\\+-c\u0017B\u001dp\u001bj\u0005]2-kE\u0007D\n\u0014\u0011Q\u0014q?\u0002<P\u0000i#,#c\u0002\u007f'11d.@\u001b3\rd\u001cT#\" >\b#\u0000\u000f\u0015{t#Y\t\u0018G=J\u0019*7K\u0010{\u0002\u001d\u0011H7%\u001f1R8'e\\>iy6!ROk?2rS4hopcYO",
         "\u0000UIt1i\u000f\u0002BtN=\u001dB\u0015g>\u0012\n\fKg\u0007\u0005\u000e*Pw\"\u0019\b\u0000Xd7\u0012LSza)5\n#C}\f9P\u0007Iz(2P\rh&\b\u0002|\u000ed,4\u001b\r\u0007Rr\u0000\u0012Q\u0014mX\u0010>`.Jg5iC\u0005nz2bk<CE\u0015:N)GA\u0007\u0000`\u0016aY%dP\bk\u001dw3OQY&6\"\u000b_(!4a\u000e\u000eBz.8Sn",
         "SSO+T1\u0011\u0014\u0016q=>BB\u0011+]!3\t8\u001bY\u001aP%2\u0018p\u0012\u0002<\u0018\u0000\u0003\u001d\u001f\u0011\u0000\u0007f\u001f\u0000\u0005#\u001e\u0002d6R*?X\u001d0\u000e\u0015\u0007^\u001a$\u001f*+Q!<'>#C -\tK9deR\u0017:\u0001p\u00162T\u001c\u001f\u0005\u0007\u0012_\u001e\u0003w=TQ\u000b\u001dt \u001c.(\u0001w\u0002)\t\u0015@\u00040\u0010Q\u0000{E!T_q|GbQ\u000e\u001b'];\fn",
         "Sf\r\u0007\u0016u\n}\f\u000fm|E,{*\u0015K\u0011r\u0005,)\u007fP0l\u001c\u001cY Yo\u001e1R\fzs\u0004\u000b}\tbO\t-d\u0012ZI*+i4cj\u0002\u0002|71y4.W2RgU\tV\u001bAK\u0012R$\bPP)\u0011T\u0007io\u0010$f)G\r%R)7@k \u000fc5]U$3B2lmnTr\u0017?DU\u0015cS15\u0010T`\ta\r\u0000\u0003pY\u0000",
         "\u0015`@\r&cHkX\u0016b\u001cI%\u000e\fx!Kxa0HR^fM*\"_EGlT`&\u0010RbTxCvp\u0019W[dmoZ(eY\u00128Y\u0012CqJF\u001c\u001dppjiP\u0016^DnL\u001a=zxquZ\u001eAl^PI\nE,@[~6$MJLl\f`CE7\u0013\\ef\u0017r[\u0015\u001a%F6\u001cSx,V5\u0019\u001d\u001a",
         "#SYaSfa\u0014\u0000;:i2B:k\u0001bX/^T\u0004mGW Ov0c( CX4/\f]2\\1L\u0002XahiG0\u0016gcq$R*f]KrU\u001ehTCX$\u001b`SHs\u001e>Z\u007fVFR_xGhw)\u0000T\\}|\u001e\u001dU^sr)*RZSa7*;PB%\u001e_\n\u0003g`Q\u00161Bv$_g6@5!\u000e\rmZl|n",
         "\"\r\u0014B\u007fW3\u000f\u000f\u000b\u001e\u000b0.\u0012Uq\u000e&\u001eu\u0006dSt\u0012\u001f]~\n)r",
         "HopFO _n\u007fWu,\u000exH~,\f\u007f\u0017Nw\u001c,\u0019\u001b^sL1\\jsv\u0010sX\tqH\u001cp\u0012>\\H$qGlD\b\u0018sd*i\u0002\u0007\rI;HD46m\u0004@}3\rR\u0013RV'\u0010\u001b\rkIMqE+3a()]\u0014E\u0004\u001e\u0012G\u0019eYL\f`)RE\u00186r\b08L\"\\k\u007f\u0003\r3\u0018e\u000e\u0004\u000fp\u001d4d_\u0015)@T",
         "Yf\u0012\u001fH2\u0000}\u0013\u00173;O,ZKj\u001e_D\u0011\u0016U3\u00121S\u001bj1?zH)t/\u000fBl5L\u001d(Xh7\\\u0003\u00120r7u\u001e/xHOb\u001a[Z\u0015/B\u0004\u0002|g$Zd2yo-\u0002\u001c?;\u001a\u0012\u000b?\u0006|\u0016\bI;Y:f\u0012t4?q\u001b\u0010z\u0002>9H\r^b/OQv\bn\\\u007fE\u0013\u000b8Yb*OX \\q\u0011\u000eIdR\u0000\u0013\u001dMa\u0012;R\f\toc",
         "+2M3\u001d\u0007:n\u0019~e\u0013(u\u0014(\t!x6E~eJ?0K/\u000f\u0011%i\u0016O",
         "{WTP%Q,YD\u0010um'UVM|\u0001\u0015\u0001\u0013\u0014%\\B\u0001K\u0014p]{]Z\u0016|\u0013B",
         "Bw^&lF@u\u0005zR\u0001CqW0)\u0016.6Q4m\n\u0015w@pc{\u0017dDu#@Vu\u0000{R",
         "dP:J6-&\u0017c\u0010_\"uA_s1\u007ff\u0017[C\r\u0004%QU_e\u00197PJA\u0003 <\u0001i\u001d\u0005\u0006\u000b\u0017f\u00181\u007f;0\u007fO8&\"!\\L\u0018\t\u0017/\u007f_e\u007f+18Q\u0007;5\u00138\u0019<\u007fd\u000bTpg\u0018\u001eW<fe{\u001e\u0007?\u001e\u0019}\u001d\r|\u001d0\u0016$$kC\u0011'\u001d(f!f,'Ru\u001a'=c\\\u0004\u001d%~f\rnF?';m",
         "\\)sM:]\\$`DC\u0004\u0010fMa\u0012\nnww}%\u0000\\)xA\"\u001cr\u001bHD\u000f\u001b`$-L>[p\u0001H]\u000f\u0007D#i^\n*S\u000fh\u001a\"\u001dA\u0018)\\z\u001eW\u0018 ~&$w\u001bS\u0019\u0018\u001d\u00037p~)\f{\u0011`x\u00138f/WJ 3G\u000fvx?:R4j\u001e|'v+T!3\n\u0000{j^)\u0000\u0007:\u0011\u001f&_A4/\u0018~P_J",
         "h>EvylxiU&\u00181{{\\qt\u0003)6\u0002.\u0018hl>\u0003vr3vg^\u0016",
         "C&C;`!\u001b%@;^\u007f\ft`\u0012\u0010 f5y\u00142Vi\u001ba*1uP\u001e\u0006<\u0012^X\u0017|\u000b/!\u001e2x+=Jf'`;dGJ>ym\u0017&]cm\u001f#hMin5fG|\u001fx1\u0003_r\t\u0003*\"p[\u0005r*\u001dAD1qoa_can\u0013\u001ea\u0018hE\u0015g`^)vRb`\u0019g_89z@:?",
         "Oi\u0011@u:^5E\r\r.L.H[a\u001c\u001bi\u0016\u0002<K\u001f7\u0016Asu\u0018o\u0019_\r",
         "\fYtR).\u000f\t6C#UR\u0003fVc\u0018L03l#lbZ\n\u0007cl\n\u0007`\\y5Wg",
         "\u0005\u000e)\"Mu\u0005\u0003:+4,IA\u0017\u000ee\"7P-\u0012R(\u0005\u000e\".U4+<\u0012+x39\u0003w#Is)&\u00122x/\u001d\u000431}\u0002\n(2uU5\u0018?s3\r6\u000e?z\u0011Q\f.<\tvo5Z\u0010*\u0011^$\"6:\u0017d\u0010?\b\r%W\u001b\u001e(,\u0017H\u0012\u000b\u00130q\u000b\u000f/\f\u000eNU&Z\u001604\n#\u0015\u000eKpQw\u0018\u0013uw\tx\u0006m",
         "iDfR(I6\u0012b5 \u001c'men#aOZ\u0000D\u001c\\jD+Z\u007f\u000bd~$S#KKsbu\u0014qAo\u0006e\u001d`H{\u001b_\u0003OTl\u0003E}uj\u001a l<AIo7q,@DC\u0001vtlGZ\u000bx)IIc`\u000f~@Bf\u0010R*kJZ\u0014\u0004,}A\u001bh\u007f}n0rY\f.N4SbM?\n:\"`Q#Li@+I7\u000b\u000b",
         "Bn4}e\u0012M{t!\u0002\u001a\u0013(\t\r}Gz4,\bP1qju9^\u001dxB\u0013\u0010<Er41-\\\u000emns\u001arAV|\u001f03\u0006\u000fk\r>K8Dc\u0011%3$\u00048+\u0006@\u001dUG#sI\u0001OT?\u00013\u0018|4\n8E1vG\u001f\u0012}\u0004Ok1zn4\u0000H)!c$\u007f:7B;\u0014A;<yz\u0005\u00055M{i\u0001\u0000uv:xE\u000e\u0004",
         ":ops?75z0/X?k)7)\u001ef{lH\u00105%\tg8)g#\u001fES\u0010\u001be$|8<\"\u000b69V1*\u001e=Zo\u0010&j\u001fkL\u001dg\u0013\u00188i\u0000*35~m\u0017 \u0019\u000eHG/hg\u001feKt\u001d7\u001eTK\u0001\u0001:<u8\u000f>a$W[t\u0012'\u0017TV\u0013>7\u0002`JLa19:xw  }4\t/\"f$ln((b-\u0005",
         "ICnJ2\u0001F\u0014eJMUTTm^uu21k{4`5<PL\n\u000f<\u0002p]uo\"\u0007>L.\bA6T\u001a\u0003J\u0011\nR\u001c\u0016@3&Di\u0013lC\u0001`Jtj3'}^-Q\u0007'7z\"\t&<iL\u000b\u000e\u0011\u0007sN|o!\u0004~A*a\u0016\u0003qj\u001d\f(\u0003ao*\u000e$\u0001i#|B\u0011\u0004mR3A\u0018B\u000f\u001a&NG\t4[7\nIx3Yt\u000f\u0018\u0012hC-Rx",
         "5`k\u000ed{t|i\u001f\u0019~,`7\u0011pr\u0015n7\u0001t\u0014w}jCy~,g3\u001e\u0019",
         "\u0019u\u0003\u001bfy\u00120O\u0004\u0001$Z#=8q-LA\r\u001c=1\u000bp& K3\r@!\u0000Y\u0002\u0014J&.1\u0010\u001d7O%o%0?O\u0005J>5u\u001f7m\u00191W\"/b\u0005MkB\u0018[~\fF\u001d\"z\u0007\f6!!q(\u0016J\u0003]1\n1N:]H\u0010$2A5z\u0002\u00122\u0016\u000eK/)7;e=;O0\u001f\u000ff!\u0016m\u007f",
         "\tl`69\u0002\u0019;pfX_\u001a)y14mLl$id:Le&)7_O3#4X\u0006\rl&62]\u00175{V",
         "*\u0014n%\n2*\u0019},si,:j \u0019j'w2,Ms4I5tBmJ",
         "4_N<`XbX\u0004<\rPv\u0011D\u001bQi7g\u001d\u0003ITcf\u001d\u00185E\u0002GG<\\q\u0015|=xKG+\u0001$!1l\b|=8o\u000e\u0005y\u0019\u001a6\u000e\u000b\r\u001a>Jd>Z\u0013;}|?X4\u00007K\bx\u0000}Ms7X\u0003\u001fQo+DB\u001bDd5^\rzD|\u001aE\u0002}|^?^\u0007@4^$\u0002\u000e{uO`\f\u007f|w\fe]\u0015'mU8=",
         "\\3F?d\u0003]'P1\u0001\u001c\u001brf2J\u001br\u0003u\ra$T\u0003V,z>\t\u0002\u000f\u0016b\u001cV\u0004O1F\u000b\u000e\u0000f\u001e17w b6b\u0013v\u000ed0>\u0010z\u001aS\u0019NDzd\u0004>g0S/Y)d7x\u0019\u0007bj'S9Nk=)^%{jP8{\u0001m\u0015^\thcf\u0016;>j?\u000fRj\u0018Z\"[1|CE9?kj\u0007\b/\u0004*{C\u0006^\u0003(8FW4X2a\u001b7",
         "f..bWMa$*k>Ab1jV\u0005\u0013;o\u0012=D\u0013:4xf^JgT",
         "lIRa\u0011J.\u000e\u000b;xE}X+t\u001aa3\u0012(gGc OVEG@\u0014=T`<r\u0018E\u001d`\u001cd4\u001b\u0016S\u0007O\f\u0014\u0001s\u0012N?\u000f<m\u0013m\t$\u000em\u0003z/&\f[\u0005\\\u000b\u0012/p R*5\u0012O&X#=TUDi\u0000*'uD\\#KT[\u0013p\u0010;3kDe\u0018\u001f4\nAK/K\u001d1\u0000ZkEl4\u001d\u001e,\nR3E\u00112t",
         "\u0010N[\u0016\u0001\u0003B\u0015\u001eK\n;N^K\u001b\u001dRM$\u001e\u0011\u0005\u0004X\u001f_\u0000A\n)",
         "siYF*Ib5\r\u000bR]p.\u0000]>o#kY\u0007R\u0004gk_Z8_}2\u0002:"
      };
      m = var6;
      String[] var7 = new String[189];
      var7[1] = "java/lang/Integer";
      var7[6] = "java/lang/Boolean";
      var7[9] = "java/lang/Void";
      var7[18] = "java/lang/Long";
      var7[64] = "java/lang/Float";
      var7[78] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ElytraFly";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Turns you into a block game boeing.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "elytraflight";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "LavaSpeed";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "VerticalPacket";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "StrictSpeed";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "BouncePitch";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "GrimV3";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "Unlimited";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "BounceBoost";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "BounceMaxBoost";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "item.armor.equip";
   }

   public enum MioEnum0820 implements MioContract1193 {
      NONE("None"),
      PLAIN("Plain"),
      MANUAL("Manual"),
      STRICT("Strict");

      private final String m$$tlJ93y6Uv0K33Y7fhhu6xXT54Jgx2YNecycfTlog1LtAIqdXwq1oZzw4C09BgfyFcLoRaifoZ0YufCxLPl45V2BkgORNEf1Ou;

      MioEnum0820(String var3) {
         this.m$$tlJ93y6Uv0K33Y7fhhu6xXT54Jgx2YNecycfTlog1LtAIqdXwq1oZzw4C09BgfyFcLoRaifoZ0YufCxLPl45V2BkgORNEf1Ou = var3;
      }

      @Override
      public String getName() {
         return this.m$$tlJ93y6Uv0K33Y7fhhu6xXT54Jgx2YNecycfTlog1LtAIqdXwq1oZzw4C09BgfyFcLoRaifoZ0YufCxLPl45V2BkgORNEf1Ou;
      }

      // $VF: synthetic method
      private static ElytraFlyModule.MioEnum0820[] m$$ubsVGEfm65EDrajZkca6zV902pwh5IvfgHWCf6tISVqxgqRGvAdw4Ip9skbCQXYcJz2kmOF9EqGadE860NkltrHJgRyOjTcEv() {
         return new ElytraFlyModule.MioEnum0820[]{NONE, PLAIN, MANUAL, STRICT};
      }
   }

   private enum MioEnum0821 {
      PRE,
      TAKEOFF,
      POST;

      // $VF: synthetic method
      private static ElytraFlyModule.MioEnum0821[] m$$wtOFwV42Wxnblplq5D41YVrSgyWjcqcUHlDCVY4Nf1FZJPeogXV8KsulbhtxyIsSFRLRuZGpZDzckjJ1KeagIPsIZ2MhZJMUm() {
         return new ElytraFlyModule.MioEnum0821[]{PRE, TAKEOFF, POST};
      }
   }

   public enum MioEnum0822 implements MioContract1193 {
      NONE("None"),
      PLAIN("Plain"),
      GRIM("Grim"),
      _2B2T("2b2t");

      private final String m$$zTAFWOTd12RN5KZ7jRQND2kTprjWNcs4smwOoyABdtQlk8RqMmRC2u8e4ItT2i0WA5RQpVP6TLUQM91ht3yqo4Tbi1zitwzzO;

      MioEnum0822(String var3) {
         this.m$$zTAFWOTd12RN5KZ7jRQND2kTprjWNcs4smwOoyABdtQlk8RqMmRC2u8e4ItT2i0WA5RQpVP6TLUQM91ht3yqo4Tbi1zitwzzO = var3;
      }

      @Override
      public String getName() {
         return this.m$$zTAFWOTd12RN5KZ7jRQND2kTprjWNcs4smwOoyABdtQlk8RqMmRC2u8e4ItT2i0WA5RQpVP6TLUQM91ht3yqo4Tbi1zitwzzO;
      }

      public boolean m$$xFYXHRdVWPqx9hyab44XaGpzzldNzBVhg9jaCF7vOCCPoPCGFYD3hpppPjEIJZyyjaFwsCAAxA69aBJK4KNT2Tf45x9YOMvQb() {
         return this == NONE;
      }

      // $VF: synthetic method
      private static ElytraFlyModule.MioEnum0822[] m$$PZfFSWgCl8FvzVPxPxsvmEZVbHkfegYq59TWaVJaKn6hAXXtXfLP7aRENjmocvTjEKA2Rx39gnYspOVUQnEMkAYKYM0X9tRJc() {
         return new ElytraFlyModule.MioEnum0822[]{NONE, PLAIN, GRIM, _2B2T};
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public enum MioEnum0823 implements MioContract1193 {
      NONE("None"),
      PLAIN("Plain"),
      STRICT("Strict");

      private final String m$$kJIHTesMdkNSvB8s6dodPsSzqtjLmIh3IQ6oS1RbwFvCDbOFBtQ4OgITGlS70HtOShwgPNDOMvqBKJJwQhUAwSQB95j8EBQxz;

      MioEnum0823(String var3) {
         this.m$$kJIHTesMdkNSvB8s6dodPsSzqtjLmIh3IQ6oS1RbwFvCDbOFBtQ4OgITGlS70HtOShwgPNDOMvqBKJJwQhUAwSQB95j8EBQxz = var3;
      }

      @Override
      public String getName() {
         return this.m$$kJIHTesMdkNSvB8s6dodPsSzqtjLmIh3IQ6oS1RbwFvCDbOFBtQ4OgITGlS70HtOShwgPNDOMvqBKJJwQhUAwSQB95j8EBQxz;
      }

      // $VF: synthetic method
      private static ElytraFlyModule.MioEnum0823[] m$$FxY9NOn5e8JEJ8MHfSsrmyK5uFss3KK797VPTy3s6XM1IqiepGEhDc9GOOl4R3C0LnQedWN0lIE4hckt6BQxRB7fqzGvz0eNx() {
         return new ElytraFlyModule.MioEnum0823[]{NONE, PLAIN, STRICT};
      }
   }

   public enum MioEnum0824 implements MioContract1193 {
      CONTROL("Control"),
      BOOST("Boost"),
      PACKET("Packet"),
      STRICT("Strict"),
      BOUNCE("Bounce"),
      NEWGRIM("2b2t"),
      VANILLA("Vanilla");

      private final String m$$CY2Fu7XxyzQrSEjLv0yJBKG4iRUzAstofWmNOZ5SbDWq8q6AiPy340H1Ahmrmqtbg4SPttH9K4887QmjGeuY4aEvymPySTwY2;

      MioEnum0824(String var3) {
         this.m$$CY2Fu7XxyzQrSEjLv0yJBKG4iRUzAstofWmNOZ5SbDWq8q6AiPy340H1Ahmrmqtbg4SPttH9K4887QmjGeuY4aEvymPySTwY2 = var3;
      }

      @Override
      public String getName() {
         return this.m$$CY2Fu7XxyzQrSEjLv0yJBKG4iRUzAstofWmNOZ5SbDWq8q6AiPy340H1Ahmrmqtbg4SPttH9K4887QmjGeuY4aEvymPySTwY2;
      }

      // $VF: synthetic method
      private static ElytraFlyModule.MioEnum0824[] m$$mBJvWcS4reOkZZsLyMJImERXsUAwxI5PvIQAXV3ctFNvpLixDYspd4YXbJp4uJeY0dTGCgzlNhvUff48Klb0ToM26Ukd0dhAw() {
         return new ElytraFlyModule.MioEnum0824[]{CONTROL, BOOST, PACKET, STRICT, BOUNCE, NEWGRIM, VANILLA};
      }
   }

   public enum MioEnum0825 implements MioContract1193 {
      NONE("None"),
      STATIC("Static"),
      MOTION("Jitter"),
      TIMER("Timer");

      private final String m$$3L7VXcK9umHPFJ7IJuGFYqRf9VgzIzuhtHT3gk7Ud4HzxYT5XHkmL5WvmfMyOI74OeHDv9Yfh31D1zAYl3xjQbwnqDvinH6FY;

      MioEnum0825(String var3) {
         this.m$$3L7VXcK9umHPFJ7IJuGFYqRf9VgzIzuhtHT3gk7Ud4HzxYT5XHkmL5WvmfMyOI74OeHDv9Yfh31D1zAYl3xjQbwnqDvinH6FY = var3;
      }

      @Override
      public String getName() {
         return this.m$$3L7VXcK9umHPFJ7IJuGFYqRf9VgzIzuhtHT3gk7Ud4HzxYT5XHkmL5WvmfMyOI74OeHDv9Yfh31D1zAYl3xjQbwnqDvinH6FY;
      }

      // $VF: synthetic method
      private static ElytraFlyModule.MioEnum0825[] m$$P38Voppn2q2pfJlvHvmC1WuF8wot2rv3x9BGLxTW08r9oXowzHrFYW1kftQf0knX4qU7bTwQj61ZCbBH2poT19sHHfehX3D2Z() {
         return new ElytraFlyModule.MioEnum0825[]{NONE, STATIC, MOTION, TIMER};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private ElytraFlyModule m$$fwOn4ffslZpzfudHttQmNk1K2khPwekL2HKF8LnsgvggEioaNkv7J3QBjE8cyz6VfKQh0iWJGg5eYAm7EFj39JhSKdLU7kVah;

      public VisibilityRule01(ElytraFlyModule var1) {
         this.m$$fwOn4ffslZpzfudHttQmNk1K2khPwekL2HKF8LnsgvggEioaNkv7J3QBjE8cyz6VfKQh0iWJGg5eYAm7EFj39JhSKdLU7kVah = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$fwOn4ffslZpzfudHttQmNk1K2khPwekL2HKF8LnsgvggEioaNkv7J3QBjE8cyz6VfKQh0iWJGg5eYAm7EFj39JhSKdLU7kVah.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() != ElytraFlyModule.MioEnum0824.PACKET;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private ElytraFlyModule m$$VhFQSM9jDlIs6lc5iAlrXUdnmdugZZW2QA7qGHeSkGO8IehHiSSqYBLMNEowewQ0wdoiYaiSEQtdNUtRQKdL18GW8ZtNAU13C;

      public VisibilityRule02(ElytraFlyModule var1) {
         this.m$$VhFQSM9jDlIs6lc5iAlrXUdnmdugZZW2QA7qGHeSkGO8IehHiSSqYBLMNEowewQ0wdoiYaiSEQtdNUtRQKdL18GW8ZtNAU13C = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$VhFQSM9jDlIs6lc5iAlrXUdnmdugZZW2QA7qGHeSkGO8IehHiSSqYBLMNEowewQ0wdoiYaiSEQtdNUtRQKdL18GW8ZtNAU13C.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOOST;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private ElytraFlyModule m$$lQfJ15JHCBRAf2ZCflPSPo1Kfq2ecYbE6J0dCaKacRe9dT59D5U2F7ri4rvVx1c9Cjt4nFE4lA4l4fOZlDfKIF3vpgTvpl5S2;

      public VisibilityRule03(ElytraFlyModule var1) {
         this.m$$lQfJ15JHCBRAf2ZCflPSPo1Kfq2ecYbE6J0dCaKacRe9dT59D5U2F7ri4rvVx1c9Cjt4nFE4lA4l4fOZlDfKIF3vpgTvpl5S2 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$lQfJ15JHCBRAf2ZCflPSPo1Kfq2ecYbE6J0dCaKacRe9dT59D5U2F7ri4rvVx1c9Cjt4nFE4lA4l4fOZlDfKIF3vpgTvpl5S2.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOOST;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private ElytraFlyModule m$$PXWJTnI8l4M4bixGgYiFUs6BpFYs09zNqCbJoNOvgRLOiBQVcIfdqM9mrAgblhI6kVfDSg2VuyAeKdJudTO8ljimwU7GlaU0m;

      public VisibilityRule04(ElytraFlyModule var1) {
         this.m$$PXWJTnI8l4M4bixGgYiFUs6BpFYs09zNqCbJoNOvgRLOiBQVcIfdqM9mrAgblhI6kVfDSg2VuyAeKdJudTO8ljimwU7GlaU0m = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$PXWJTnI8l4M4bixGgYiFUs6BpFYs09zNqCbJoNOvgRLOiBQVcIfdqM9mrAgblhI6kVfDSg2VuyAeKdJudTO8ljimwU7GlaU0m.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOOST;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private ElytraFlyModule m$$LhpxxZiXZbsPuneqLYBdH1k9RolHD9qnJ0mDyA1la6lx36Im9Jj5Lyl88xJF6i4UyQA0MWJBibSnqVXcajGj7GSQAROAVefN4;

      public VisibilityRule05(ElytraFlyModule var1) {
         this.m$$LhpxxZiXZbsPuneqLYBdH1k9RolHD9qnJ0mDyA1la6lx36Im9Jj5Lyl88xJF6i4UyQA0MWJBibSnqVXcajGj7GSQAROAVefN4 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$LhpxxZiXZbsPuneqLYBdH1k9RolHD9qnJ0mDyA1la6lx36Im9Jj5Lyl88xJF6i4UyQA0MWJBibSnqVXcajGj7GSQAROAVefN4.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOOST;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private ElytraFlyModule m$$bVEHAt9lMToevjKxYChlPcrJaETqtl85FWEThnNt1xvrX7BTZNgIVeBXwENyUuZU6xX8NEw9Zi4EKtqrduH9Pj3HssU8ueDwO;

      public VisibilityRule06(ElytraFlyModule var1) {
         this.m$$bVEHAt9lMToevjKxYChlPcrJaETqtl85FWEThnNt1xvrX7BTZNgIVeBXwENyUuZU6xX8NEw9Zi4EKtqrduH9Pj3HssU8ueDwO = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$bVEHAt9lMToevjKxYChlPcrJaETqtl85FWEThnNt1xvrX7BTZNgIVeBXwENyUuZU6xX8NEw9Zi4EKtqrduH9Pj3HssU8ueDwO.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOOST;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private ElytraFlyModule m$$K2URtIyCEPsIKYLfZhtwfYWI1Us0i8VOEAh8hd7LALHDLMpTSkDdeuENrZM6kGfpQlHnssxZFTRpCOa1oj8IUspnGpfX7yYme;

      public VisibilityRule07(ElytraFlyModule var1) {
         this.m$$K2URtIyCEPsIKYLfZhtwfYWI1Us0i8VOEAh8hd7LALHDLMpTSkDdeuENrZM6kGfpQlHnssxZFTRpCOa1oj8IUspnGpfX7yYme = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$K2URtIyCEPsIKYLfZhtwfYWI1Us0i8VOEAh8hd7LALHDLMpTSkDdeuENrZM6kGfpQlHnssxZFTRpCOa1oj8IUspnGpfX7yYme.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOOST;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule08 implements Predicate {
      private ElytraFlyModule m$$XRvdUdjwp7nkKih5OmOsUSUM3sZy96iLHmcP5mlIP1rvPlOfseN7FJpU0r7zzx18smUYccMHpRzWf4yePrF7k4OiAhyXKqiK3;

      public VisibilityRule08(ElytraFlyModule var1) {
         this.m$$XRvdUdjwp7nkKih5OmOsUSUM3sZy96iLHmcP5mlIP1rvPlOfseN7FJpU0r7zzx18smUYccMHpRzWf4yePrF7k4OiAhyXKqiK3 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$XRvdUdjwp7nkKih5OmOsUSUM3sZy96iLHmcP5mlIP1rvPlOfseN7FJpU0r7zzx18smUYccMHpRzWf4yePrF7k4OiAhyXKqiK3.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOOST;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule09 implements Predicate {
      private ElytraFlyModule m$$dJnpughTG2fzeJFRzBMjFca56Dv4pqAGeaLnzNibqHFDs0kbMlMYhIBFc7NEu5ZxMknePdZVQEi34BAYKQCPgysZWRcXVj3yB;

      public VisibilityRule09(ElytraFlyModule var1) {
         this.m$$dJnpughTG2fzeJFRzBMjFca56Dv4pqAGeaLnzNibqHFDs0kbMlMYhIBFc7NEu5ZxMknePdZVQEi34BAYKQCPgysZWRcXVj3yB = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$dJnpughTG2fzeJFRzBMjFca56Dv4pqAGeaLnzNibqHFDs0kbMlMYhIBFc7NEu5ZxMknePdZVQEi34BAYKQCPgysZWRcXVj3yB.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOOST;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule10 implements Predicate {
      private ElytraFlyModule m$$CDlO0Mbxd0CJWgMQ55A8iHvnMrBUnrvEpvoZjDThmQITyEt9XCoOaqWQxrFo1ydrU1O5fxlltwgNP1x0JgHXqPnIuUXhzutjD;

      public VisibilityRule10(ElytraFlyModule var1) {
         this.m$$CDlO0Mbxd0CJWgMQ55A8iHvnMrBUnrvEpvoZjDThmQITyEt9XCoOaqWQxrFo1ydrU1O5fxlltwgNP1x0JgHXqPnIuUXhzutjD = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$CDlO0Mbxd0CJWgMQ55A8iHvnMrBUnrvEpvoZjDThmQITyEt9XCoOaqWQxrFo1ydrU1O5fxlltwgNP1x0JgHXqPnIuUXhzutjD.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() == ElytraFlyModule.MioEnum0824.BOOST) {
            int var4 = 298435390;
            MioType0042 var3 = this.m$$CDlO0Mbxd0CJWgMQ55A8iHvnMrBUnrvEpvoZjDThmQITyEt9XCoOaqWQxrFo1ydrU1O5fxlltwgNP1x0JgHXqPnIuUXhzutjD.m$$Ag3ZUMCbgcNuAO2WCv6OLDgo2lkEwbpnl8AXLRHzaOO8vSRJ8uVWSO8iPxuvkhpmGlq9mEEVbjMoHssBDDnReb9GDFlTbhFZB;
            if (var3.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var4)) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule11 implements Predicate {
      private ElytraFlyModule m$$rcbGURVksY8PIcyeEeXS43SpC5MbpK1Tz7ApxT2IAJhjhBy7pfUcRQuAc1hgfeORTgkmSAVcZMJf7prOlGk79clzzlhLTY1HA;

      public VisibilityRule11(ElytraFlyModule var1) {
         this.m$$rcbGURVksY8PIcyeEeXS43SpC5MbpK1Tz7ApxT2IAJhjhBy7pfUcRQuAc1hgfeORTgkmSAVcZMJf7prOlGk79clzzlhLTY1HA = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$rcbGURVksY8PIcyeEeXS43SpC5MbpK1Tz7ApxT2IAJhjhBy7pfUcRQuAc1hgfeORTgkmSAVcZMJf7prOlGk79clzzlhLTY1HA.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.VANILLA;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule12 implements Predicate {
      private ElytraFlyModule m$$532m61EnQr9SPUcN3xHZ6BJ7kDxmnW5CEohuDWNWIP7yHjLFKA9fPEUSt38O3givWE0WEyo2TvkJjSVy04HDD4lZl6oijhrGn;

      public VisibilityRule12(ElytraFlyModule var1) {
         this.m$$532m61EnQr9SPUcN3xHZ6BJ7kDxmnW5CEohuDWNWIP7yHjLFKA9fPEUSt38O3givWE0WEyo2TvkJjSVy04HDD4lZl6oijhrGn = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$532m61EnQr9SPUcN3xHZ6BJ7kDxmnW5CEohuDWNWIP7yHjLFKA9fPEUSt38O3givWE0WEyo2TvkJjSVy04HDD4lZl6oijhrGn.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.VANILLA;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule13 implements Predicate {
      private ElytraFlyModule m$$63sRuwS50UrJBJeSMCCx3F0Il2P8Wjs9xDBjF3lVCsVAHElxOoLwxJr4DM1BOHl8lpwNeBGVirGnaadM6mnbIEHGxXZ4Z3eY2;

      public VisibilityRule13(ElytraFlyModule var1) {
         this.m$$63sRuwS50UrJBJeSMCCx3F0Il2P8Wjs9xDBjF3lVCsVAHElxOoLwxJr4DM1BOHl8lpwNeBGVirGnaadM6mnbIEHGxXZ4Z3eY2 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$63sRuwS50UrJBJeSMCCx3F0Il2P8Wjs9xDBjF3lVCsVAHElxOoLwxJr4DM1BOHl8lpwNeBGVirGnaadM6mnbIEHGxXZ4Z3eY2.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.VANILLA;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule14 implements Predicate {
      private ElytraFlyModule m$$NMLyJ5e0dPGeqJbq5c5MQDWA0teX5Q6m3WWb16Pk2j2diGdDckyWLuY7oDws6fdsjBftC12XiutEKUSGES83ilGwiWABqrXSu;

      public VisibilityRule14(ElytraFlyModule var1) {
         this.m$$NMLyJ5e0dPGeqJbq5c5MQDWA0teX5Q6m3WWb16Pk2j2diGdDckyWLuY7oDws6fdsjBftC12XiutEKUSGES83ilGwiWABqrXSu = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$NMLyJ5e0dPGeqJbq5c5MQDWA0teX5Q6m3WWb16Pk2j2diGdDckyWLuY7oDws6fdsjBftC12XiutEKUSGES83ilGwiWABqrXSu.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() != ElytraFlyModule.MioEnum0824.CONTROL) {
            MioType0042 var3 = this.m$$NMLyJ5e0dPGeqJbq5c5MQDWA0teX5Q6m3WWb16Pk2j2diGdDckyWLuY7oDws6fdsjBftC12XiutEKUSGES83ilGwiWABqrXSu.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
            if (var3.getValue() != ElytraFlyModule.MioEnum0824.PACKET) {
               return false;
            }
         }

         return true;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule15 implements Predicate {
      private ElytraFlyModule m$$PGl44JwnwpdzXtWdADizNT3TUqjGsrKoZ8WWGZrisaR3VU03oD0uwVqPP7KEzpanT9lv821SELX4PYEglbSFT8eYN6wKKmxPi;

      public VisibilityRule15(ElytraFlyModule var1) {
         this.m$$PGl44JwnwpdzXtWdADizNT3TUqjGsrKoZ8WWGZrisaR3VU03oD0uwVqPP7KEzpanT9lv821SELX4PYEglbSFT8eYN6wKKmxPi = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$PGl44JwnwpdzXtWdADizNT3TUqjGsrKoZ8WWGZrisaR3VU03oD0uwVqPP7KEzpanT9lv821SELX4PYEglbSFT8eYN6wKKmxPi.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.CONTROL;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule16 implements Predicate {
      private ElytraFlyModule m$$YeOxd9zWNCXNB54Uqh3h2yPYksBFbLcsC7YbvG1awA5CzLNLF8eCv8AN6RF7Rct1VVkaqW5KpoJPB0rmWORpJOPv2NqzM2rmx;

      public VisibilityRule16(ElytraFlyModule var1) {
         this.m$$YeOxd9zWNCXNB54Uqh3h2yPYksBFbLcsC7YbvG1awA5CzLNLF8eCv8AN6RF7Rct1VVkaqW5KpoJPB0rmWORpJOPv2NqzM2rmx = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$YeOxd9zWNCXNB54Uqh3h2yPYksBFbLcsC7YbvG1awA5CzLNLF8eCv8AN6RF7Rct1VVkaqW5KpoJPB0rmWORpJOPv2NqzM2rmx.m$$pzl11RoTC7p23CQPBP1aXJkaQzvtLWNqKgeyz0nqI7Nhbhlm7wDFiPVEp8sW3zJcu6iGLERLjxzyg6iDy1IF8CEEXF2Hgxws9;
         if (var2.getValue() == ElytraFlyModule.MioEnum0820.PLAIN) {
            MioType0042 var3 = this.m$$YeOxd9zWNCXNB54Uqh3h2yPYksBFbLcsC7YbvG1awA5CzLNLF8eCv8AN6RF7Rct1VVkaqW5KpoJPB0rmWORpJOPv2NqzM2rmx.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
            if (var3.getValue() == ElytraFlyModule.MioEnum0824.CONTROL) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule17 implements Predicate {
      private ElytraFlyModule m$$7Y6WWyvZOMMR8KTwKKV4TNewZw705dfhrDH31dL0udD2noeN3AcYGWR5bBdoF56XOVUIjeSA2HLdheNBreycnlpf4d4xrTor0;

      public VisibilityRule17(ElytraFlyModule var1) {
         this.m$$7Y6WWyvZOMMR8KTwKKV4TNewZw705dfhrDH31dL0udD2noeN3AcYGWR5bBdoF56XOVUIjeSA2HLdheNBreycnlpf4d4xrTor0 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$7Y6WWyvZOMMR8KTwKKV4TNewZw705dfhrDH31dL0udD2noeN3AcYGWR5bBdoF56XOVUIjeSA2HLdheNBreycnlpf4d4xrTor0.m$$pzl11RoTC7p23CQPBP1aXJkaQzvtLWNqKgeyz0nqI7Nhbhlm7wDFiPVEp8sW3zJcu6iGLERLjxzyg6iDy1IF8CEEXF2Hgxws9;
         if (var2.getValue() == ElytraFlyModule.MioEnum0820.STRICT) {
            MioType0042 var3 = this.m$$7Y6WWyvZOMMR8KTwKKV4TNewZw705dfhrDH31dL0udD2noeN3AcYGWR5bBdoF56XOVUIjeSA2HLdheNBreycnlpf4d4xrTor0.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
            if (var3.getValue() == ElytraFlyModule.MioEnum0824.CONTROL) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule18 implements Predicate {
      private ElytraFlyModule m$$wFeIIEuOKLgv2Kuvw4aOvV0HZoWCZZCitqFmSnJNts3zR7K8P0FN0Xj6IfJyiMWqJPr74s811fFqwxqbxO0Xgk6GBbKY9yNjS;

      public VisibilityRule18(ElytraFlyModule var1) {
         this.m$$wFeIIEuOKLgv2Kuvw4aOvV0HZoWCZZCitqFmSnJNts3zR7K8P0FN0Xj6IfJyiMWqJPr74s811fFqwxqbxO0Xgk6GBbKY9yNjS = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$wFeIIEuOKLgv2Kuvw4aOvV0HZoWCZZCitqFmSnJNts3zR7K8P0FN0Xj6IfJyiMWqJPr74s811fFqwxqbxO0Xgk6GBbKY9yNjS.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() != ElytraFlyModule.MioEnum0824.CONTROL) {
            MioType0042 var3 = this.m$$wFeIIEuOKLgv2Kuvw4aOvV0HZoWCZZCitqFmSnJNts3zR7K8P0FN0Xj6IfJyiMWqJPr74s811fFqwxqbxO0Xgk6GBbKY9yNjS.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
            if (var3.getValue() != ElytraFlyModule.MioEnum0824.PACKET) {
               return false;
            }
         }

         return true;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule19 implements Predicate {
      private ElytraFlyModule m$$qevpgKInIyxv5073oSIV5avrcz3Kf16DV8uF7juXHeKe3Nrng0C9f3wZSUVacUlelqJjunr6QO6G6i1U1GzrgMKkLustwpn2x;

      public VisibilityRule19(ElytraFlyModule var1) {
         this.m$$qevpgKInIyxv5073oSIV5avrcz3Kf16DV8uF7juXHeKe3Nrng0C9f3wZSUVacUlelqJjunr6QO6G6i1U1GzrgMKkLustwpn2x = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$qevpgKInIyxv5073oSIV5avrcz3Kf16DV8uF7juXHeKe3Nrng0C9f3wZSUVacUlelqJjunr6QO6G6i1U1GzrgMKkLustwpn2x.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.CONTROL;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule20 implements Predicate {
      private ElytraFlyModule m$$cZMq5MJnATGHZwJc6ZcaZxfzTDbCeheyF7d51jdSluBxd47o6e7T676ziBpyVTFRMieVSs4TDnnS26l2q5BcYzWk1aKbpdVe8;

      public VisibilityRule20(ElytraFlyModule var1) {
         this.m$$cZMq5MJnATGHZwJc6ZcaZxfzTDbCeheyF7d51jdSluBxd47o6e7T676ziBpyVTFRMieVSs4TDnnS26l2q5BcYzWk1aKbpdVe8 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$cZMq5MJnATGHZwJc6ZcaZxfzTDbCeheyF7d51jdSluBxd47o6e7T676ziBpyVTFRMieVSs4TDnnS26l2q5BcYzWk1aKbpdVe8.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() == ElytraFlyModule.MioEnum0824.CONTROL) {
            int var4 = 298435390;
            MioType0042 var3 = this.m$$cZMq5MJnATGHZwJc6ZcaZxfzTDbCeheyF7d51jdSluBxd47o6e7T676ziBpyVTFRMieVSs4TDnnS26l2q5BcYzWk1aKbpdVe8.m$$4ZuJB8fOwSwg66ayd3tWbpPgEQb1K87ZvdZOzZwVs2dD2GgzwD9TyxN9YuHk4loaO21SlUjFUxWiadRKBcIBKlgUkhsF09utu;
            if (var3.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var4)) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule21 implements Predicate {
      private ElytraFlyModule m$$0R2hBgMBa2lSUbd9UMC0yh9FZwZDy36M0aOtbgY1CowpjutudgJ9noBYMmO8sflePSx7SgZOBCZyKWTJ3K9wnitLvVT21BFt0;

      public VisibilityRule21(ElytraFlyModule var1) {
         this.m$$0R2hBgMBa2lSUbd9UMC0yh9FZwZDy36M0aOtbgY1CowpjutudgJ9noBYMmO8sflePSx7SgZOBCZyKWTJ3K9wnitLvVT21BFt0 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$0R2hBgMBa2lSUbd9UMC0yh9FZwZDy36M0aOtbgY1CowpjutudgJ9noBYMmO8sflePSx7SgZOBCZyKWTJ3K9wnitLvVT21BFt0.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.PACKET;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule22 implements Predicate {
      private ElytraFlyModule m$$zbS30fbwWHkPMJHBcjckcCQjGrBYpQ3FrMx3KRDpRYou2eKLGGnE7qNC7EDH30jmBgEt9SWGYHf03rWCV1TYWHk7SsjDEVOhJ;

      public VisibilityRule22(ElytraFlyModule var1) {
         this.m$$zbS30fbwWHkPMJHBcjckcCQjGrBYpQ3FrMx3KRDpRYou2eKLGGnE7qNC7EDH30jmBgEt9SWGYHf03rWCV1TYWHk7SsjDEVOhJ = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$zbS30fbwWHkPMJHBcjckcCQjGrBYpQ3FrMx3KRDpRYou2eKLGGnE7qNC7EDH30jmBgEt9SWGYHf03rWCV1TYWHk7SsjDEVOhJ.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.PACKET;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule23 implements Predicate {
      private ElytraFlyModule m$$DZeSCT7fcG9kEFkQPnhmVrpvBmqaCUS3XHdigYExsdCPotC0AXOjzXAezjNGkfQ4QHF22NgW0VTlt5TPmDioAC7eNouTdjttC;

      public VisibilityRule23(ElytraFlyModule var1) {
         this.m$$DZeSCT7fcG9kEFkQPnhmVrpvBmqaCUS3XHdigYExsdCPotC0AXOjzXAezjNGkfQ4QHF22NgW0VTlt5TPmDioAC7eNouTdjttC = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$DZeSCT7fcG9kEFkQPnhmVrpvBmqaCUS3XHdigYExsdCPotC0AXOjzXAezjNGkfQ4QHF22NgW0VTlt5TPmDioAC7eNouTdjttC.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() != ElytraFlyModule.MioEnum0824.PACKET) {
            MioType0042 var3 = this.m$$DZeSCT7fcG9kEFkQPnhmVrpvBmqaCUS3XHdigYExsdCPotC0AXOjzXAezjNGkfQ4QHF22NgW0VTlt5TPmDioAC7eNouTdjttC.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
            if (var3.getValue() != ElytraFlyModule.MioEnum0824.CONTROL) {
               return false;
            }
         }

         return true;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule24 implements Predicate {
      private ElytraFlyModule m$$ZXL6GV28ZonNrb69jzRG9BN3kCJJTcVqnkDRuQVJaeYikUgbkZSRsIGbGJcFkTqcP1wzYHj0ClbVoDPuN2DMnP5utLjUlbQNV;

      public VisibilityRule24(ElytraFlyModule var1) {
         this.m$$ZXL6GV28ZonNrb69jzRG9BN3kCJJTcVqnkDRuQVJaeYikUgbkZSRsIGbGJcFkTqcP1wzYHj0ClbVoDPuN2DMnP5utLjUlbQNV = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$ZXL6GV28ZonNrb69jzRG9BN3kCJJTcVqnkDRuQVJaeYikUgbkZSRsIGbGJcFkTqcP1wzYHj0ClbVoDPuN2DMnP5utLjUlbQNV.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() != ElytraFlyModule.MioEnum0824.PACKET) {
            MioType0042 var3 = this.m$$ZXL6GV28ZonNrb69jzRG9BN3kCJJTcVqnkDRuQVJaeYikUgbkZSRsIGbGJcFkTqcP1wzYHj0ClbVoDPuN2DMnP5utLjUlbQNV.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
            if (var3.getValue() != ElytraFlyModule.MioEnum0824.CONTROL) {
               return false;
            }
         }

         return true;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule25 implements Predicate {
      private ElytraFlyModule m$$qm9yBloMDnz4uIHnp9YjtAamSNfbIqfbFIRQyRxM3fE2cq495JMwZua0wka55IDcX0iYuC7qpFmmjHIuTZ9GmR0XJWlc4XZun;

      public VisibilityRule25(ElytraFlyModule var1) {
         this.m$$qm9yBloMDnz4uIHnp9YjtAamSNfbIqfbFIRQyRxM3fE2cq495JMwZua0wka55IDcX0iYuC7qpFmmjHIuTZ9GmR0XJWlc4XZun = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$qm9yBloMDnz4uIHnp9YjtAamSNfbIqfbFIRQyRxM3fE2cq495JMwZua0wka55IDcX0iYuC7qpFmmjHIuTZ9GmR0XJWlc4XZun.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() != ElytraFlyModule.MioEnum0824.PACKET) {
            MioType0042 var3 = this.m$$qm9yBloMDnz4uIHnp9YjtAamSNfbIqfbFIRQyRxM3fE2cq495JMwZua0wka55IDcX0iYuC7qpFmmjHIuTZ9GmR0XJWlc4XZun.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
            if (var3.getValue() != ElytraFlyModule.MioEnum0824.CONTROL) {
               return false;
            }
         }

         return true;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule26 implements Predicate {
      private ElytraFlyModule m$$opmxkPaqFujtegC8yfURcnUhRjTghmBqZxH0Z2gPCasV2sDivC1x26nvemym8PCFSJ7pKsFYiV8F71JL2V0nb9tAQE01QqjfJ;

      public VisibilityRule26(ElytraFlyModule var1) {
         this.m$$opmxkPaqFujtegC8yfURcnUhRjTghmBqZxH0Z2gPCasV2sDivC1x26nvemym8PCFSJ7pKsFYiV8F71JL2V0nb9tAQE01QqjfJ = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$opmxkPaqFujtegC8yfURcnUhRjTghmBqZxH0Z2gPCasV2sDivC1x26nvemym8PCFSJ7pKsFYiV8F71JL2V0nb9tAQE01QqjfJ.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() != ElytraFlyModule.MioEnum0824.PACKET) {
            MioType0042 var3 = this.m$$opmxkPaqFujtegC8yfURcnUhRjTghmBqZxH0Z2gPCasV2sDivC1x26nvemym8PCFSJ7pKsFYiV8F71JL2V0nb9tAQE01QqjfJ.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
            if (var3.getValue() != ElytraFlyModule.MioEnum0824.CONTROL) {
               return false;
            }
         }

         return true;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule27 implements Predicate {
      private ElytraFlyModule m$$ELWKL5IKfz46kEdNBZCCAUA2tdHivYaVVHTGfmUM9deQ7XOWn4O07YknGYcAep8ZuWHe5UuYnSPcyn1OpWJJ74jwG7UOnDNNq;

      public VisibilityRule27(ElytraFlyModule var1) {
         this.m$$ELWKL5IKfz46kEdNBZCCAUA2tdHivYaVVHTGfmUM9deQ7XOWn4O07YknGYcAep8ZuWHe5UuYnSPcyn1OpWJJ74jwG7UOnDNNq = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$ELWKL5IKfz46kEdNBZCCAUA2tdHivYaVVHTGfmUM9deQ7XOWn4O07YknGYcAep8ZuWHe5UuYnSPcyn1OpWJJ74jwG7UOnDNNq.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.STRICT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule28 implements Predicate {
      private ElytraFlyModule m$$U9U0FdhCzUAqUwvUjzhSRxWh2NTxu4hYxs6c9q8wpd4JXk6cseeXbax6ijtMpvoKHIJAnGOv8qwZU7Linlgn68NOnHdDSQByb;

      public VisibilityRule28(ElytraFlyModule var1) {
         this.m$$U9U0FdhCzUAqUwvUjzhSRxWh2NTxu4hYxs6c9q8wpd4JXk6cseeXbax6ijtMpvoKHIJAnGOv8qwZU7Linlgn68NOnHdDSQByb = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$U9U0FdhCzUAqUwvUjzhSRxWh2NTxu4hYxs6c9q8wpd4JXk6cseeXbax6ijtMpvoKHIJAnGOv8qwZU7Linlgn68NOnHdDSQByb.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.STRICT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule29 implements Predicate {
      private ElytraFlyModule m$$DZQgyGYyAqREbVa9bmS9gWuW3QqruOLJpN0Ua5WaXY3qEb06HyYy1glbJPNyZuyrrnrudoIJ3FTMcb5dtkaMtoRl9YbRYo3Nu;

      public VisibilityRule29(ElytraFlyModule var1) {
         this.m$$DZQgyGYyAqREbVa9bmS9gWuW3QqruOLJpN0Ua5WaXY3qEb06HyYy1glbJPNyZuyrrnrudoIJ3FTMcb5dtkaMtoRl9YbRYo3Nu = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$DZQgyGYyAqREbVa9bmS9gWuW3QqruOLJpN0Ua5WaXY3qEb06HyYy1glbJPNyZuyrrnrudoIJ3FTMcb5dtkaMtoRl9YbRYo3Nu.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.STRICT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule30 implements Predicate {
      private ElytraFlyModule m$$jtyPzHT5h88IaAQLRTZCJdlQgySnDCE14dk9ajUSvAwujsDLPjCk7Hng1Y84NDoWFe1JXARDyU3KQ60Pxo5BGf6yawZlUzAO8;

      public VisibilityRule30(ElytraFlyModule var1) {
         this.m$$jtyPzHT5h88IaAQLRTZCJdlQgySnDCE14dk9ajUSvAwujsDLPjCk7Hng1Y84NDoWFe1JXARDyU3KQ60Pxo5BGf6yawZlUzAO8 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$jtyPzHT5h88IaAQLRTZCJdlQgySnDCE14dk9ajUSvAwujsDLPjCk7Hng1Y84NDoWFe1JXARDyU3KQ60Pxo5BGf6yawZlUzAO8.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule31 implements Predicate {
      private ElytraFlyModule m$$Vlvwk5uRE847WbBOk3bNDWemlFZxTzNfSWSjbptt9hDgp88hWT2pPKBIjCrakKlDdLapH23bv2cgxl0H4yZKKPJHVGE89uNXt;

      public VisibilityRule31(ElytraFlyModule var1) {
         this.m$$Vlvwk5uRE847WbBOk3bNDWemlFZxTzNfSWSjbptt9hDgp88hWT2pPKBIjCrakKlDdLapH23bv2cgxl0H4yZKKPJHVGE89uNXt = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$Vlvwk5uRE847WbBOk3bNDWemlFZxTzNfSWSjbptt9hDgp88hWT2pPKBIjCrakKlDdLapH23bv2cgxl0H4yZKKPJHVGE89uNXt.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE) {
            int var4 = 298435390;
            MioType0042 var3 = this.m$$Vlvwk5uRE847WbBOk3bNDWemlFZxTzNfSWSjbptt9hDgp88hWT2pPKBIjCrakKlDdLapH23bv2cgxl0H4yZKKPJHVGE89uNXt.m$$ndAaql0WMmB1Ic2V6pRaSgNd1GJDvkSmF3RC8RRcUvizHWzmM30dQr9yrbnSsFfDcxsRe0weP7FDab9D6pzMWCN5Ill3Atifd;
            if (var3.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var4)) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule32 implements Predicate {
      private ElytraFlyModule m$$Gj2hvDHcvo34hqU12oi9mnViHhwI0tC8vCAlEgrKlc9dG3yo12HxnZOrhiLRLKC0OXILCSXXCCYTr5iVtyEZGf6PdH2i6tSJM;

      public VisibilityRule32(ElytraFlyModule var1) {
         this.m$$Gj2hvDHcvo34hqU12oi9mnViHhwI0tC8vCAlEgrKlc9dG3yo12HxnZOrhiLRLKC0OXILCSXXCCYTr5iVtyEZGf6PdH2i6tSJM = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$Gj2hvDHcvo34hqU12oi9mnViHhwI0tC8vCAlEgrKlc9dG3yo12HxnZOrhiLRLKC0OXILCSXXCCYTr5iVtyEZGf6PdH2i6tSJM.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE) {
            int var4 = 298435390;
            MioType0042 var3 = this.m$$Gj2hvDHcvo34hqU12oi9mnViHhwI0tC8vCAlEgrKlc9dG3yo12HxnZOrhiLRLKC0OXILCSXXCCYTr5iVtyEZGf6PdH2i6tSJM.m$$ndAaql0WMmB1Ic2V6pRaSgNd1GJDvkSmF3RC8RRcUvizHWzmM30dQr9yrbnSsFfDcxsRe0weP7FDab9D6pzMWCN5Ill3Atifd;
            if (var3.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var4)) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule33 implements Predicate {
      private ElytraFlyModule m$$BjDwIczSJRuxdAGAI956L7g9slPS3RLs3h5DUjOfVIotRwTkXX35r6PegbeF8NPtY55v58MJ4WlMzix0xRhTTAdbtA1Hdww1g;

      public VisibilityRule33(ElytraFlyModule var1) {
         this.m$$BjDwIczSJRuxdAGAI956L7g9slPS3RLs3h5DUjOfVIotRwTkXX35r6PegbeF8NPtY55v58MJ4WlMzix0xRhTTAdbtA1Hdww1g = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$BjDwIczSJRuxdAGAI956L7g9slPS3RLs3h5DUjOfVIotRwTkXX35r6PegbeF8NPtY55v58MJ4WlMzix0xRhTTAdbtA1Hdww1g.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE) {
            int var4 = 298435390;
            MioType0042 var3 = this.m$$BjDwIczSJRuxdAGAI956L7g9slPS3RLs3h5DUjOfVIotRwTkXX35r6PegbeF8NPtY55v58MJ4WlMzix0xRhTTAdbtA1Hdww1g.m$$ndAaql0WMmB1Ic2V6pRaSgNd1GJDvkSmF3RC8RRcUvizHWzmM30dQr9yrbnSsFfDcxsRe0weP7FDab9D6pzMWCN5Ill3Atifd;
            if (var3.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var4)) {
               MioType0042 var5 = this.m$$BjDwIczSJRuxdAGAI956L7g9slPS3RLs3h5DUjOfVIotRwTkXX35r6PegbeF8NPtY55v58MJ4WlMzix0xRhTTAdbtA1Hdww1g.m$$NB7gfc8SmkEqVkXSRp9KLcIVuNr9sCEFPphaKhmOh8Rp2fslnKpnCrCVVn4JxTKqDTbs4NVdNjLDZRMt1bAq7qXbciWzOsthY;
               Boolean var6 = (Boolean)var5.getValue();
               if (!var6) {
                  return true;
               }
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule34 implements Predicate {
      private ElytraFlyModule m$$UKGgjMmxmMWvnOHyYECYGZO84dGAgK5zDfi2AcynAmQ96P7EXgqQCevIjCDKakd78FHd2QqP7TcCKTRvpZVoQT5FnaeY1uxea;

      public VisibilityRule34(ElytraFlyModule var1) {
         this.m$$UKGgjMmxmMWvnOHyYECYGZO84dGAgK5zDfi2AcynAmQ96P7EXgqQCevIjCDKakd78FHd2QqP7TcCKTRvpZVoQT5FnaeY1uxea = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$UKGgjMmxmMWvnOHyYECYGZO84dGAgK5zDfi2AcynAmQ96P7EXgqQCevIjCDKakd78FHd2QqP7TcCKTRvpZVoQT5FnaeY1uxea.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule35 implements Predicate {
      private ElytraFlyModule m$$N8gvwrMt52KBSPbxgjEhJDlD0MIlvtnKpho0zeWTfqU232FY8l0ROkxbzuk10hQoOhVrd7vyabY6vjtlpLlyJw2C0rH0pi3GD;

      public VisibilityRule35(ElytraFlyModule var1) {
         this.m$$N8gvwrMt52KBSPbxgjEhJDlD0MIlvtnKpho0zeWTfqU232FY8l0ROkxbzuk10hQoOhVrd7vyabY6vjtlpLlyJw2C0rH0pi3GD = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$N8gvwrMt52KBSPbxgjEhJDlD0MIlvtnKpho0zeWTfqU232FY8l0ROkxbzuk10hQoOhVrd7vyabY6vjtlpLlyJw2C0rH0pi3GD.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule36 implements Predicate {
      private ElytraFlyModule m$$EaPseh1DGF7WYnMdhocgWVimH61YMZFal1hIKkaOhoXy5AShVZB6nqxyKax9Z1BPJwBxc53hi3JZ1oCHEKxsUfdoC4QaVbfnh;

      public VisibilityRule36(ElytraFlyModule var1) {
         this.m$$EaPseh1DGF7WYnMdhocgWVimH61YMZFal1hIKkaOhoXy5AShVZB6nqxyKax9Z1BPJwBxc53hi3JZ1oCHEKxsUfdoC4QaVbfnh = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$EaPseh1DGF7WYnMdhocgWVimH61YMZFal1hIKkaOhoXy5AShVZB6nqxyKax9Z1BPJwBxc53hi3JZ1oCHEKxsUfdoC4QaVbfnh.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule37 implements Predicate {
      private ElytraFlyModule m$$V5QOUnIxU3UJLsWLIGFqtfBUnm8Mth8HB0wGgnWCaeqw9k5VBYsHIniAXpOj8EQdtTVNeSRWZBgs6QP4p7fOBGX9xB17N56Ar;

      public VisibilityRule37(ElytraFlyModule var1) {
         this.m$$V5QOUnIxU3UJLsWLIGFqtfBUnm8Mth8HB0wGgnWCaeqw9k5VBYsHIniAXpOj8EQdtTVNeSRWZBgs6QP4p7fOBGX9xB17N56Ar = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$V5QOUnIxU3UJLsWLIGFqtfBUnm8Mth8HB0wGgnWCaeqw9k5VBYsHIniAXpOj8EQdtTVNeSRWZBgs6QP4p7fOBGX9xB17N56Ar.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule38 implements Predicate {
      private ElytraFlyModule m$$IHFJfeWFExJvBYI1XdAbayg6f7Yf4wwEo8Xf6tithuBeh8HvzCOCrlepsDMbcZSjXFn68nRqzZo4sQujiUxFrrYLobGnMW2pY;

      public VisibilityRule38(ElytraFlyModule var1) {
         this.m$$IHFJfeWFExJvBYI1XdAbayg6f7Yf4wwEo8Xf6tithuBeh8HvzCOCrlepsDMbcZSjXFn68nRqzZo4sQujiUxFrrYLobGnMW2pY = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$IHFJfeWFExJvBYI1XdAbayg6f7Yf4wwEo8Xf6tithuBeh8HvzCOCrlepsDMbcZSjXFn68nRqzZo4sQujiUxFrrYLobGnMW2pY.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.NEWGRIM;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule39 implements Predicate {
      private ElytraFlyModule m$$qdTueOltuvdh2BXYPwfeiGkpY1CwCSD2eLckklbZmVx3a4YQgcXIiTRJ5aNOlClUv2LgY6D4zSUdEsWlJg4tW5QPXps89fDMx;

      public VisibilityRule39(ElytraFlyModule var1) {
         this.m$$qdTueOltuvdh2BXYPwfeiGkpY1CwCSD2eLckklbZmVx3a4YQgcXIiTRJ5aNOlClUv2LgY6D4zSUdEsWlJg4tW5QPXps89fDMx = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$qdTueOltuvdh2BXYPwfeiGkpY1CwCSD2eLckklbZmVx3a4YQgcXIiTRJ5aNOlClUv2LgY6D4zSUdEsWlJg4tW5QPXps89fDMx.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.NEWGRIM;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule40 implements Predicate {
      private ElytraFlyModule m$$5FJyZqKWiIWJonVuqNxLVHzD0BKm7mgzYSpC4fnI38istj25FnP9hfLJmPqszwj1ggSQcq6pwDDxuYyQgKgS4xsPPsBAJdaY6;

      public VisibilityRule40(ElytraFlyModule var1) {
         this.m$$5FJyZqKWiIWJonVuqNxLVHzD0BKm7mgzYSpC4fnI38istj25FnP9hfLJmPqszwj1ggSQcq6pwDDxuYyQgKgS4xsPPsBAJdaY6 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$5FJyZqKWiIWJonVuqNxLVHzD0BKm7mgzYSpC4fnI38istj25FnP9hfLJmPqszwj1ggSQcq6pwDDxuYyQgKgS4xsPPsBAJdaY6.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         return var2.getValue() == ElytraFlyModule.MioEnum0824.NEWGRIM;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule41 implements Predicate {
      private ElytraFlyModule m$$R50HIkbT56H9fJX6LQ6g4GNfAW4Nx1BJXylELXgeBCdhWtubDok4JeVUegKfFtDxDYHEjtSq6Yto9ef7Z8vEPhbCLNpyduqk0;

      public VisibilityRule41(ElytraFlyModule var1) {
         this.m$$R50HIkbT56H9fJX6LQ6g4GNfAW4Nx1BJXylELXgeBCdhWtubDok4JeVUegKfFtDxDYHEjtSq6Yto9ef7Z8vEPhbCLNpyduqk0 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$R50HIkbT56H9fJX6LQ6g4GNfAW4Nx1BJXylELXgeBCdhWtubDok4JeVUegKfFtDxDYHEjtSq6Yto9ef7Z8vEPhbCLNpyduqk0.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var2.getValue() != ElytraFlyModule.MioEnum0824.BOOST) {
            MioType0042 var3 = this.m$$R50HIkbT56H9fJX6LQ6g4GNfAW4Nx1BJXylELXgeBCdhWtubDok4JeVUegKfFtDxDYHEjtSq6Yto9ef7Z8vEPhbCLNpyduqk0.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
            if (var3.getValue() != ElytraFlyModule.MioEnum0824.NEWGRIM) {
               MioType0042 var4 = this.m$$R50HIkbT56H9fJX6LQ6g4GNfAW4Nx1BJXylELXgeBCdhWtubDok4JeVUegKfFtDxDYHEjtSq6Yto9ef7Z8vEPhbCLNpyduqk0.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
               if (var4.getValue() != ElytraFlyModule.MioEnum0824.VANILLA) {
                  MioType0042 var5 = this.m$$R50HIkbT56H9fJX6LQ6g4GNfAW4Nx1BJXylELXgeBCdhWtubDok4JeVUegKfFtDxDYHEjtSq6Yto9ef7Z8vEPhbCLNpyduqk0.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
                  if (var5.getValue() != ElytraFlyModule.MioEnum0824.BOUNCE) {
                     MioType0042 var6 = this.m$$R50HIkbT56H9fJX6LQ6g4GNfAW4Nx1BJXylELXgeBCdhWtubDok4JeVUegKfFtDxDYHEjtSq6Yto9ef7Z8vEPhbCLNpyduqk0.m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
                     if (var6.getValue() != ElytraFlyModule.MioEnum0824.CONTROL) {
                        return false;
                     }
                  }
               }
            }
         }

         return true;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
