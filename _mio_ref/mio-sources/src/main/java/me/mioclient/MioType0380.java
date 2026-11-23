package me.mioclient;

import java.awt.Color;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;

public class MioType0380 extends Screen implements MioContract1416 {
   private static final Identifier m$$VSsYLcQ2ZbsmqrfwUzfH1ppqZPHHf5B0CsoB8EhuHM8qMofwKLkwmQjUMbU1r2rKMeGxkUJR1yG8mUc8qOrVPQG2xcu8szvfK = Identifier.of(
      "mio", "textures/aero.png"
   );
   private static BlurModule m$$nopib7gqxCM9ORHwSaz3jf4y5rtsHITwQGd1cbyMmM22RBg27sXSyQ14trMucUPaKOV525CGS64gfQQupMIFBxyecX9BrDAT2;
   private static UIModule m$$fM1SvX1aKr1SLwZyASm63uF883FQNjjLcrq9efidbiBJwlKHmyZ1FRiMqufpX7TyjWZ6z3FKGPamq0AjDStJ5mzo7mL6cBY4j;
   public static MioEnum0743 m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ = MioEnum0743.STANDARD;
   private static final int m$$Y0f19xwjgg4ugA5PUTRNijUe1z2uiKMk41doGFZuh1aKTomu8Lz3nZDN07Ul77nCxv1gRpd9WOZwsPoNgj79M3wO9UXmY5cIY = 25;
   protected final ArrayList m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57 = new ArrayList();
   protected final List m$$vBen8No3HADSewzUbC6WdxM2dGT07w1J9hpat5snH6t4affvWbt4ocfDZM9GZDFigLe7Pum4GV2XFIPL2zo9j0YOIBV0iMCQw = new ArrayList();
   protected final MioType0150 m$$BiKgpYM445jPL51YExgT0mGTBuEe6DfaxyKaVufGhUV7t3cPJ3Q4Jn4y4BMBLCFBWzTYSNyeAHTPy74xTlIYQLhoFLegthvse = new MioType0150(
      2.5F, true
   );
   protected final MioType0150 m$$chNFVjbFn2ySJx60Xf0vAoiekM7qTIn9BUlyOw4amNQCAW8vWVPbZqqerUblvPFgXSYFg1M41jv9nyI5AMskWQqbZt55DuJrr = new MioType0150(
      2.5F, true
   );
   protected boolean m$$jB2ufYzSXr5GvVN8gwry5mD6FKZkpZv44PRbL1H5TGrF4J4KEc3L2qDZYKvwjubdvLE1wXGkKLtgeh52Ynk1ZOdFSWS4kCxSc = false;
   protected float m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik;
   protected boolean m$$WtRpz16S9MZWFk1uabRxCjlN4CY8NexyS0zseMuiYuDdu4Hq2AUIMWPNKDUfV3XAaZv36Z5fUaG6d8zB3tkSOpnnaDLuUAsai;
   protected String m$$GfuJq8sOTy9UIHtA7vq9PicpOvii1kCn9bGg4fP3WeAlVcvAhBijJMJdylu6NqaceTXpr1yWx21T0d4mFCQr6SOa6HW2r6AMp = "";
   protected long m$$S2W0dsHbSFLor4X2aWukzedYyTznIw9u6U5Mm2f0Y6QUSV74MAUIl0cu7qfCaYcrhd0J7ruK0MTazYNmpg1C5CLMCX0v1LnJf = 0L;
   protected long m$$aUFXGDbeT8VVF9LjhmCZtc7uVRfTa391aUh4eG4geSBZjvzElXihS4BSbzHM9gOBGfXcdmEtOFKcWxK3ToIDNpVvWGcBNdUAj;
   private Screen m$$pa3dOjOnI4pgVwKopjRg2tKbpLQqvfcsInTGTMOdH3FzSIuMysCTSGGT3QAcT3NgY4kRyIVea3WsFJRva91xgCb21SShzmCS1;
   protected boolean m$$aGcERo2ZAFn8PAlTs8MWJwKoPmiLtWnSr8VOLapt7ZXkgPPZhDFhCU8lzi81xXrS8EI4uDayv3KHnDjwITIXzgDM2LPDkAojz;
   private boolean m$$1MePmSSR9mSZFKFUC8ANbRpT6jRVLqCvZ14ArT6zVXlSmXtxDB3vvcIjkqHttMD6KW7qsqTSrc7VMCiwFXrEUFjwNq6qeCO1O;
   private boolean m$$7wfv36qVJWxdtHx408F2ald8r1wzkAt4EGsIlfzdmJiyxjABFR1zR0hiP29xyhElK3XMrK06GkOqtk1ZgkoUzuiRoPTQVW6ar;
   private static int protectionSeed = -1867094073;

   protected MioType0380() {
      super(Text.literal("mio"));
      this.m$$NknvIcNWFs0pVwDh2QouKj81fTE9fDMsjvVnuv9X63ATET0yeVhGzalATjVzU2AgxiWuGGy5qaiTFhnptwRkkB8vjSpTBTOSB(-64977173);
   }

   protected void init() {
      int var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth();
      int var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight();
      if (this.m$$uQmbBEWZrx66yc3Kfk7HTnZTO6tFE4KV0WRKZ5aaK0XIESyH8B9WxJ7w9S30JkTg8rl0fuqEGrRGfYYLx6DkDGBEBRgoo8tFV(-2035956164) != null) {
         this.m$$uQmbBEWZrx66yc3Kfk7HTnZTO6tFE4KV0WRKZ5aaK0XIESyH8B9WxJ7w9S30JkTg8rl0fuqEGrRGfYYLx6DkDGBEBRgoo8tFV(-2035956164).init(var1, var2);
      }

      if (!this.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         this.m$$BiKgpYM445jPL51YExgT0mGTBuEe6DfaxyKaVufGhUV7t3cPJ3Q4Jn4y4BMBLCFBWzTYSNyeAHTPy74xTlIYQLhoFLegthvse
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var1 / 2.0F, 329914885);
         this.m$$chNFVjbFn2ySJx60Xf0vAoiekM7qTIn9BUlyOw4amNQCAW8vWVPbZqqerUblvPFgXSYFg1M41jv9nyI5AMskWQqbZt55DuJrr
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var2 / 2.0F, 329914885);
      }

      this.m$$jB2ufYzSXr5GvVN8gwry5mD6FKZkpZv44PRbL1H5TGrF4J4KEc3L2qDZYKvwjubdvLE1wXGkKLtgeh52Ynk1ZOdFSWS4kCxSc = false;
      this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(551646330)
         .forEach(((java.util.function.Consumer<me.mioclient.MioType0051>) (var0 -> var0.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI(false, -1654816501))));
      this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik = (Float)UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc
         .m$$iZou0G61q9RgxYndTwyocawGz4P07jfF7yhblI6uOQuFIq6guduNl1sVa3Rpp0Czi4hhLG8IhKow3ithFBJodJoPdMmGLrxh8
         .getValue();
      this.m$$WtRpz16S9MZWFk1uabRxCjlN4CY8NexyS0zseMuiYuDdu4Hq2AUIMWPNKDUfV3XAaZv36Z5fUaG6d8zB3tkSOpnnaDLuUAsai = false;

      for (MioType0051 var4 : ((java.util.ArrayList<me.mioclient.MioType0051>) (java.util.ArrayList) (this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57))) {
         var4.init();
      }

      if (this.m$$7wfv36qVJWxdtHx408F2ald8r1wzkAt4EGsIlfzdmJiyxjABFR1zR0hiP29xyhElK3XMrK06GkOqtk1ZgkoUzuiRoPTQVW6ar) {
         this.m$$aUFXGDbeT8VVF9LjhmCZtc7uVRfTa391aUh4eG4geSBZjvzElXihS4BSbzHM9gOBGfXcdmEtOFKcWxK3ToIDNpVvWGcBNdUAj = -1L;
         this.m$$7wfv36qVJWxdtHx408F2ald8r1wzkAt4EGsIlfzdmJiyxjABFR1zR0hiP29xyhElK3XMrK06GkOqtk1ZgkoUzuiRoPTQVW6ar = false;
      } else {
         this.m$$aUFXGDbeT8VVF9LjhmCZtc7uVRfTa391aUh4eG4geSBZjvzElXihS4BSbzHM9gOBGfXcdmEtOFKcWxK3ToIDNpVvWGcBNdUAj = System.currentTimeMillis();
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      MatrixStack var5 = MioType1674.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
      this.m$$BiKgpYM445jPL51YExgT0mGTBuEe6DfaxyKaVufGhUV7t3cPJ3Q4Jn4y4BMBLCFBWzTYSNyeAHTPy74xTlIYQLhoFLegthvse
         .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var2);
      this.m$$chNFVjbFn2ySJx60Xf0vAoiekM7qTIn9BUlyOw4amNQCAW8vWVPbZqqerUblvPFgXSYFg1M41jv9nyI5AMskWQqbZt55DuJrr
         .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var3);
      float var6 = this.m$$BiKgpYM445jPL51YExgT0mGTBuEe6DfaxyKaVufGhUV7t3cPJ3Q4Jn4y4BMBLCFBWzTYSNyeAHTPy74xTlIYQLhoFLegthvse
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      float var7 = this.m$$chNFVjbFn2ySJx60Xf0vAoiekM7qTIn9BUlyOw4amNQCAW8vWVPbZqqerUblvPFgXSYFg1M41jv9nyI5AMskWQqbZt55DuJrr
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      var5.translate(0.0F, 0.0F, 1000.0F);
      m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ.m$$kAQQ2cdj1ufA4OuMQRnJ0PYHc6QGIV5fotvB7vQQclRf1sk9iDGt1ZMZY719GCVrNzaHwo9QumxMPDjJhHjnuSq2yauNHrArx();
      m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ = MioEnum0743.STANDARD;
      this.m$$vBen8No3HADSewzUbC6WdxM2dGT07w1J9hpat5snH6t4affvWbt4ocfDZM9GZDFigLe7Pum4GV2XFIPL2zo9j0YOIBV0iMCQw
         .removeIf(((java.util.function.Predicate<me.mioclient.MioType0670>) (MioType0670::m$$1BNwsAhJXRoxNPBBdDPgTMN3mTxgeuLfoszVxRhcdARPalYX70qG1jaZfsJ8e3VEV4pHEttH6GsXeBxuMgibd9aTVBlJ9YwSO)));
      if (this.m$$vBen8No3HADSewzUbC6WdxM2dGT07w1J9hpat5snH6t4affvWbt4ocfDZM9GZDFigLe7Pum4GV2XFIPL2zo9j0YOIBV0iMCQw.size() < 25) {
         this.m$$vBen8No3HADSewzUbC6WdxM2dGT07w1J9hpat5snH6t4affvWbt4ocfDZM9GZDFigLe7Pum4GV2XFIPL2zo9j0YOIBV0iMCQw.add(new MioType0670());
      }

      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         1.0F, 1.0F, 1.0F, this.m$$Yyd1FNgDvM5mI70OA1IMwFFRmIAyKcBJbjYRfeaIBsg9wn9CvKtr8rM7RSoHnWL15UiIhjr1swpEE53Ti78CxHZSFX7nakrco(-1208767851)
      );
      float var8 = (float)MioType0375.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
         this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik, -1441590597
      );
      MioType0375.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
         this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik, 117006050
      );
      var5.scale(var8, var8, 1.0F);
      var2 = (int)(var2 / var8);
      var3 = (int)(var3 / var8);
      var6 /= var8;
      var7 /= var8;
      this.m$$GfuJq8sOTy9UIHtA7vq9PicpOvii1kCn9bGg4fP3WeAlVcvAhBijJMJdylu6NqaceTXpr1yWx21T0d4mFCQr6SOa6HW2r6AMp = "";
      this.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var5);
      if ((Boolean)((UIModule)NativeBridge.module(UIModule.class))
         .m$$nrFAh2vtIJ46VMdzZ2dniensEi7zJMEMle2vkD0D8rftk3zWqrpZ0PthIefwTgiHS2qEQDBBGnvAdGmYK0HfWFcHVQEd7qYKH
         .getValue()) {
         this.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var5, 1173378183);
      }

      float var9 = ((BlurModule)NativeBridge.module(BlurModule.class))
            .m$$89eXJBZqP54o4EcwDjn9MJgxo7vWc2hP7N6U0uIyoZ6o9oEKXkAFOlk7t2Ydkz9LKEVB8loGIYCwZjczCeE3eEWewpfIsYXsQ(1113547950)
         * this.m$$Yyd1FNgDvM5mI70OA1IMwFFRmIAyKcBJbjYRfeaIBsg9wn9CvKtr8rM7RSoHnWL15UiIhjr1swpEE53Ti78CxHZSFX7nakrco(-1208767851);
      if (!this.m$$9Gtie21fKRkpNjlCWvPMOzXo3Xcwg3kBEOhJEzXW8LJU3fky6PsRsd5bUeMN1ZjGr8pqQCOSXtdRyrsIzKQzmlGnkOMm1D1rr(-2034161031)
         && ((BlurModule)NativeBridge.module(BlurModule.class)).isToggled()) {
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         MioType1010.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            () -> {
               for (MioType0051 var3x : ((java.util.ArrayList<MioType0051>)(java.util.ArrayList)(this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(551646330)))) {
                  float var4x = var3x.m$$fkjgUW4Uj9Tv2bw5PhKJ94lP11SetkIKCeWeadP4yFyMLsI5zXrnCaquSk61K35kvnE5H9LI12NqJbsv3mZD3PRfMfC2ZyU5L(-963727211);
                  float var5x = (
                        var3x.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                           - var3x.m$$2YLswMkpECx664vfnvZcPmgjbxW2nlOnBOS11cv2qyCz6hnS0nBRRXBAEFOdjzsZzbZJs7LCIlbYFGzYXdDKyDPGuN5hJZErV(712792466)
                     )
                     * var4x;
                  MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                     var5,
                     var3x.getX(-1624988687),
                     var3x.getY(977417090),
                     var3x.getX(-1624988687) + var3x.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo(),
                     var3x.getY(977417090)
                           + var3x.m$$2YLswMkpECx664vfnvZcPmgjbxW2nlOnBOS11cv2qyCz6hnS0nBRRXBAEFOdjzsZzbZJs7LCIlbYFGzYXdDKyDPGuN5hJZErV(712792466)
                        + var5x,
                     -1
                  );
               }

               MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
            },
            var9
         );
      }

      if (MioEnum1383.WINTER
         .m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(LocalDate.now().getMonthValue())) {
         for (MioType0670 var11 : ((java.util.List<me.mioclient.MioType0670>) (java.util.List) (this.m$$vBen8No3HADSewzUbC6WdxM2dGT07w1J9hpat5snH6t4affvWbt4ocfDZM9GZDFigLe7Pum4GV2XFIPL2zo9j0YOIBV0iMCQw))) {
            var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
         }
      }

      for (MioType0051 var29 : ((java.util.ArrayList<me.mioclient.MioType0051>) (java.util.ArrayList) (this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57))) {
         var29.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var2, var3, -1229886734);
         var29.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var2, var3);
      }

      if (!this.m$$GfuJq8sOTy9UIHtA7vq9PicpOvii1kCn9bGg4fP3WeAlVcvAhBijJMJdylu6NqaceTXpr1yWx21T0d4mFCQr6SOa6HW2r6AMp.isBlank()) {
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         String[] var28 = this.m$$GfuJq8sOTy9UIHtA7vq9PicpOvii1kCn9bGg4fP3WeAlVcvAhBijJMJdylu6NqaceTXpr1yWx21T0d4mFCQr6SOa6HW2r6AMp.split("\n");
         float var30 = 0.0F;

         for (String var15 : var28) {
            float var16 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var15);
            if (var16 > var30) {
               var30 = var16;
            }
         }

         float var31 = var6 + 9.0F;
         float var32 = var6 + var30 + 10.0F;
         if (var32 > MioType0375.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo(1262428833)) {
            var31 = var6 - var30 - 2.0F;
            var32 = var6 - 1.0F;
         }

         float var33 = var31;
         float var34 = var32;
         int var35 = (int)var7;
         float var17 = var7
            - 1.0F
            + (
                  MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                        .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                     + 1.0F
               )
               * var28.length;
         MioType1010.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            () -> MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var5,
                  var33,
                  var35 - 1.0F,
                  var34,
                  var17,
                  MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(10, 10, 10, 140)
               ),
            6.0F
         );
         var5.push();
         var5.translate(0.0F, 0.0F, 500.0F);
         MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               var5, var31, var7 - 1.0F, var32, var17, new Color(10, 10, 10, 80)
            );
         int var18 = 0;

         for (String var22 : var28) {
            MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var5,
                  var22,
                  var31 + 1.0F,
                  var7
                     + (
                           MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                                 .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                              + 1.0F
                        )
                        * var18,
                  Color.white
               );
            var18++;
         }

         this.m$$S2W0dsHbSFLor4X2aWukzedYyTznIw9u6U5Mm2f0Y6QUSV74MAUIl0cu7qfCaYcrhd0J7ruK0MTazYNmpg1C5CLMCX0v1LnJf = System.currentTimeMillis();
         var5.pop();
      } else if (this.m$$S2W0dsHbSFLor4X2aWukzedYyTznIw9u6U5Mm2f0Y6QUSV74MAUIl0cu7qfCaYcrhd0J7ruK0MTazYNmpg1C5CLMCX0v1LnJf != 0L
         && System.currentTimeMillis() > this.m$$S2W0dsHbSFLor4X2aWukzedYyTznIw9u6U5Mm2f0Y6QUSV74MAUIl0cu7qfCaYcrhd0J7ruK0MTazYNmpg1C5CLMCX0v1LnJf + 750L) {
         this.m$$S2W0dsHbSFLor4X2aWukzedYyTznIw9u6U5Mm2f0Y6QUSV74MAUIl0cu7qfCaYcrhd0J7ruK0MTazYNmpg1C5CLMCX0v1LnJf = 0L;
      }

      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var5, var2, var3, var4);
      MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(1.0F, 1.0F, 1.0F, 1.0F);
      MioType0375.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN(383159437);
      var5.translate(0.0F, 0.0F, -1000.0F);
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      if (this.m$$WtRpz16S9MZWFk1uabRxCjlN4CY8NexyS0zseMuiYuDdu4Hq2AUIMWPNKDUfV3XAaZv36Z5fUaG6d8zB3tkSOpnnaDLuUAsai) {
         return false;
      }

      var1 = new Click(
         var1.x()
            / MioType0375.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
               this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik, -1441590597
            ),
         var1.y()
            / MioType0375.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
               this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik, -1441590597
            ),
         var1.buttonInfo()
      );
      boolean var3 = super.mouseClicked(var1, var2);
      MioType0051 var4 = null;

      for (int var5 = this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.size() - 1; var5 >= 0; var5--) {
         MioType0051 var6 = (MioType0051)this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.get(var5);
         if (var6.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var1.x(), var1.y(), -1694744315)
            && var1.button() == 0
            && var4 == null) {
            var4 = var6;
            var6.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI(true, -1654816501);
            var6.m$$FAvHM6iWIQ1ALUvrodCwBRJa7YfXthQJbRugbpu8dRaD1P1MVqlLWpFY5tTIF9um0VEuIgAzEwolqSkVD7kOkhJPMdrfZyBjW = (int)(var1.x() - var6.getX(-1624988687));
            var6.m$$TA6Btt32C0PNvLncVlvGElERHCX2A8W2MduyhnZGF0o9Sa0bLNb7gXZ6JjS5CFi3cWCGLC1af8yviRcX5fT1QBDAPqQqRg2wd = (int)(var1.y() - var6.getY(977417090));
         }

         var6.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1.x(), var1.y(), var1.button());
      }

      if (var4 != null) {
         this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.remove(var4);
         this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.add(var4);
      }

      this.reset();
      this.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var1.x(), var1.y(), var1.button());
      return var3;
   }

   public boolean mouseReleased(Click var1) {
      var1 = new Click(
         var1.x()
            / MioType0375.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
               this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik, -1441590597
            ),
         var1.y()
            / MioType0375.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
               this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik, -1441590597
            ),
         var1.buttonInfo()
      );

      for (int var2 = this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.size() - 1; var2 >= 0; var2--) {
         MioType0051 var3 = (MioType0051)this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.get(var2);
         var3.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI(false, -1654816501);
         var3.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1.x(), var1.y(), var1.button());
      }

      this.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var1.x(), var1.y(), var1.button());
      return super.mouseReleased(var1);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      double var9 = MioType0375.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
         this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik, -1441590597
      );
      var1 /= var9;
      var3 /= var9;
      this.m$$1MePmSSR9mSZFKFUC8ANbRpT6jRVLqCvZ14ArT6zVXlSmXtxDB3vvcIjkqHttMD6KW7qsqTSrc7VMCiwFXrEUFjwNq6qeCO1O = true;
      if (var7 != 0.0) {
         for (MioType0051 var12 : ((java.util.ArrayList<me.mioclient.MioType0051>) (java.util.ArrayList) (this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57))) {
            if (!var12.m$$i3JkrlkMtyicxMpoOF4azD8wsYtRqWclxjI69JnnDsWaHYRfL2TSqbXPREiw1ih0rm4sTapp4DYrXKnqxykKB6DGDoJWp7Mpz(80216621)) {
               var12.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var1, var3, var7);
            }
         }
      }

      this.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var1, var3, var7, 604475371);
      return super.mouseScrolled(var1, var3, var5, var7);
   }

   public boolean charTyped(CharInput var1) {
      for (int var2 = this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.size() - 1; var2 >= 0; var2--) {
         ((MioType0051)this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.get(var2))
            .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1.asString().charAt(0));
      }

      return super.charTyped(var1);
   }

   public void tick() {
      if (this.m$$WtRpz16S9MZWFk1uabRxCjlN4CY8NexyS0zseMuiYuDdu4Hq2AUIMWPNKDUfV3XAaZv36Z5fUaG6d8zB3tkSOpnnaDLuUAsai
         && System.currentTimeMillis() >= this.m$$aUFXGDbeT8VVF9LjhmCZtc7uVRfTa391aUh4eG4geSBZjvzElXihS4BSbzHM9gOBGfXcdmEtOFKcWxK3ToIDNpVvWGcBNdUAj + 150L) {
         for (MioType0051 var2 : ((java.util.ArrayList<me.mioclient.MioType0051>) (java.util.ArrayList) (this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57))) {
            var2.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI(false, -1654816501);
         }

         if (this.m$$pa3dOjOnI4pgVwKopjRg2tKbpLQqvfcsInTGTMOdH3FzSIuMysCTSGGT3QAcT3NgY4kRyIVea3WsFJRva91xgCb21SShzmCS1 != null) {
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.setScreen(
               this.m$$pa3dOjOnI4pgVwKopjRg2tKbpLQqvfcsInTGTMOdH3FzSIuMysCTSGGT3QAcT3NgY4kRyIVea3WsFJRva91xgCb21SShzmCS1
            );
         } else {
            this.close();
         }

         this.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(null);
      }
   }

   public boolean keyPressed(KeyInput var1) {
      this.m$$aGcERo2ZAFn8PAlTs8MWJwKoPmiLtWnSr8VOLapt7ZXkgPPZhDFhCU8lzi81xXrS8EI4uDayv3KHnDjwITIXzgDM2LPDkAojz = true;

      for (int var2 = this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.size() - 1; var2 >= 0; var2--) {
         ((MioType0051)this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.get(var2))
            .m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(var1.key());
      }

      if (var1.key() == 256 && this.m$$aGcERo2ZAFn8PAlTs8MWJwKoPmiLtWnSr8VOLapt7ZXkgPPZhDFhCU8lzi81xXrS8EI4uDayv3KHnDjwITIXzgDM2LPDkAojz) {
         this.m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR();
      }

      return false;
   }

   public boolean shouldPause() {
      return false;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      DrawContext var1, MatrixStack var2, int var3, int var4, float var5
   ) {
   }

   public void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(double var1, double var3, int var5) {
   }

   public void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(double var1, double var3, int var5) {
   }

   public void m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
      double var1, double var3, double var5, int var7
   ) {
   }

   public void close() {
      super.close();
      MioEnum0743.STANDARD.m$$kAQQ2cdj1ufA4OuMQRnJ0PYHc6QGIV5fotvB7vQQclRf1sk9iDGt1ZMZY719GCVrNzaHwo9QumxMPDjJhHjnuSq2yauNHrArx();
   }

   protected void reset() {
      this.m$$S2W0dsHbSFLor4X2aWukzedYyTznIw9u6U5Mm2f0Y6QUSV74MAUIl0cu7qfCaYcrhd0J7ruK0MTazYNmpg1C5CLMCX0v1LnJf = 0L;
   }

   public void m$$NknvIcNWFs0pVwDh2QouKj81fTE9fDMsjvVnuv9X63ATET0yeVhGzalATjVzU2AgxiWuGGy5qaiTFhnptwRkkB8vjSpTBTOSB(int var1) {
      this.m$$vBen8No3HADSewzUbC6WdxM2dGT07w1J9hpat5snH6t4affvWbt4ocfDZM9GZDFigLe7Pum4GV2XFIPL2zo9j0YOIBV0iMCQw.clear();

      for (int var2 = 0; var2 < (((-808628574 ^ var1 + 3) + 15 >>> 15 | (-808628574 ^ var1 + 3) + 15 << 17) ^ protectionSeed) - 3; var2++) {
         this.m$$vBen8No3HADSewzUbC6WdxM2dGT07w1J9hpat5snH6t4affvWbt4ocfDZM9GZDFigLe7Pum4GV2XFIPL2zo9j0YOIBV0iMCQw.add(new MioType0670());
      }
   }

   public float m$$Yyd1FNgDvM5mI70OA1IMwFFRmIAyKcBJbjYRfeaIBsg9wn9CvKtr8rM7RSoHnWL15UiIhjr1swpEE53Ti78CxHZSFX7nakrco(int var1) {
      float var2 = (float)(
            System.currentTimeMillis() - this.m$$aUFXGDbeT8VVF9LjhmCZtc7uVRfTa391aUh4eG4geSBZjvzElXihS4BSbzHM9gOBGfXcdmEtOFKcWxK3ToIDNpVvWGcBNdUAj
         )
         / Float.intBitsToFloat(((-1216421083 + var1 >>> 5 | -1216421083 + var1 << 27) ^ var1 >>> 8) - protectionSeed);
      if (this.m$$WtRpz16S9MZWFk1uabRxCjlN4CY8NexyS0zseMuiYuDdu4Hq2AUIMWPNKDUfV3XAaZv36Z5fUaG6d8zB3tkSOpnnaDLuUAsai) {
         var2 = Float.intBitsToFloat(
               ((415613940 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var1) & 0xFF)
            )
            - var2;
      }

      return MathHelper.clamp(
         var2,
         0.0F,
         Float.intBitsToFloat(
            Integer.reverse(
                  ((Integer.reverseBytes(-73465903) ^ var1 - 37) + 43 << 16 | (Integer.reverseBytes(-73465903) ^ var1 - 37) + 43 >>> 16) ^ -1867094032
               )
               - 37
         )
      );
   }

   public void m$$nCMd0aZbWkWOfuars6o9wi1OogxB5bOuObKkHscuF0jfMP0012cJO4TY9XbrfktXImITpdN18fXnTarMKniqjCZLKWbljVNtU(int var1) {
      this.m$$NknvIcNWFs0pVwDh2QouKj81fTE9fDMsjvVnuv9X63ATET0yeVhGzalATjVzU2AgxiWuGGy5qaiTFhnptwRkkB8vjSpTBTOSB(
         ((-1224147337 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var1) & 0xFF)
      );
      this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57
         .sort(
            Comparator.comparing(
               var0 -> var0 instanceof MioType0058 var1x
                  ? var1x.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe.ordinal()
                  : 100
            )
         );
      int var2 = ((841031430 + var1 >>> 5 | 841031430 + var1 << 27) ^ var1 >>> 8) - protectionSeed;

      for (MioType0051 var4 : ((java.util.ArrayList<me.mioclient.MioType0051>) (java.util.ArrayList) (this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57))) {
         var4.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(
            var2,
            Integer.reverse(
                  ((Integer.reverseBytes(1231729390) ^ var1 - 37) + 43 << 16 | (Integer.reverseBytes(1231729390) ^ var1 - 37) + 43 >>> 16) ^ -1867094032
               )
               - 37
         );
         var4.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(
            ((1653483080 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (1653483080 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1867094056,
            Integer.reverse(
                  ((Integer.reverseBytes(-357533391) ^ var1 - 37) + 43 << 16 | (Integer.reverseBytes(-357533391) ^ var1 - 37) + 43 >>> 16) ^ -1867094032
               )
               - 37
         );
         var2 += var4.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
            + ((1502213839 + (~var1 & protectionSeed) ^ var1 >>> 3) - 1121558300);
      }
   }

   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
   }

   public void m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(MatrixStack var1) {
      Color var2 = (Color)UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc
         .m$$q93G2NeivRN2txoZXFaCAVsCREIr1dcFWJGbpVQlDbhQUvLyEAwL6hQgRFHFY985DqON8br0iVHVvFTCUwq52Qnar1pccmH0z
         .getValue();
      int var3 = Math.min(var2.getAlpha(), 180);
      MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
         var1,
         0.0F,
         0.0F,
         MioType0375.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo(1262428833),
         MioType0375.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt(-316349325),
         MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var3)
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1,
         0.0F,
         0.0F,
         MioType0375.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo(1262428833),
         MioType0375.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt(-316349325),
         MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            (Color)UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc
               .m$$q0yhVv5ALWDCFlE5Hf6EEXUO8sEA5EFH6wo2R1bgnBoWTbhBUbCKNFtRYlu7K8kJcl4QVLn6HlI4WWZXZX5Hx7SwTag9hR6rC
               .getValue(),
            0
         ),
         ((Color)UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc
               .m$$q0yhVv5ALWDCFlE5Hf6EEXUO8sEA5EFH6wo2R1bgnBoWTbhBUbCKNFtRYlu7K8kJcl4QVLn6HlI4WWZXZX5Hx7SwTag9hR6rC
               .getValue())
            .hashCode()
      );
      MioType0235.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(false);
   }

   public void m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(MatrixStack var1, int var2) {
      int var3 = MioType0910.m$$Wq6B3JdS2XOJQHdh2rmAluw80IYjK3lQFPyTarRInytdSAuvtJHZBqnCt9iL7gpaVKODhlCxEN7SrD4T3LyHaF1Z0SotkZHw9()[(
               (1800467949 + var2 >>> 15 | 1800467949 + var2 << 17) ^ var2 >>> 4
            )
            - protectionSeed]
         / ((((-1995913599 ^ var2 + 1) + 13 >>> 13 | (-1995913599 ^ var2 + 1) + 13 << 19) ^ protectionSeed) - 1);
      int var4 = ColorHelper.withAlpha(var3, -1);

      for (MioType0051 var6 : ((java.util.ArrayList<me.mioclient.MioType0051>) (java.util.ArrayList) (this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(
         (551646839 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0
      )))) {
         int var7 = ((java.lang.Boolean)(((UIModule)NativeBridge.module(UIModule.class))
               .m$$RWn5owhCtYv3K8wuH3WDYVYZ5zTDBDBZFha1rULCSfVhP8i185F6rPbDEH9P8Ol03bfNscJ9PKFOtcgwkGVBScEmj7JXT0tSA
               .getValue()))
            ? ((-662528213 + var2 >>> 5 | -662528213 + var2 << 27) ^ var2 >>> 8) - protectionSeed
            : 0;
         int var8 = var6.getX(((32012152 + (protectionSeed ^ var2) ^ 30) >>> 10 | (32012152 + (protectionSeed ^ var2) ^ 30) << 22) - (var2 << 13) ^ 18523);
         int var9 = var6.getY((-1001770238 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2));
         float var10 = var6.m$$fkjgUW4Uj9Tv2bw5PhKJ94lP11SetkIKCeWeadP4yFyMLsI5zXrnCaquSk61K35kvnE5H9LI12NqJbsv3mZD3PRfMfC2ZyU5L(
            ((-1400785896 + (protectionSeed ^ var2) ^ 28) >>> 10 | (-1400785896 + (protectionSeed ^ var2) ^ 28) << 22) - (var2 << 13) ^ 74092
         );
         float var11 = var6.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
            - var6.m$$2YLswMkpECx664vfnvZcPmgjbxW2nlOnBOS11cv2qyCz6hnS0nBRRXBAEFOdjzsZzbZJs7LCIlbYFGzYXdDKyDPGuN5hJZErV(
               (-706359554 + (~var2 & protectionSeed) ^ var2 >>> 3) - 1121558300
            );
         float var12 = var6.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo();
         if ((Boolean)((UIModule)NativeBridge.module(UIModule.class))
            .m$$RWn5owhCtYv3K8wuH3WDYVYZ5zTDBDBZFha1rULCSfVhP8i185F6rPbDEH9P8Ol03bfNscJ9PKFOtcgwkGVBScEmj7JXT0tSA
            .getValue()) {
            var8--;
            var9--;
            var12 += Float.intBitsToFloat(-755890430 - (1867094072 | var2) ^ var2 >>> 1);
         } else {
            var11 -= var7;
         }

         var11 *= var10;
         var1.push();
         var1.translate(var8, var9, 0.0F);
         MioType1636.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
            var8,
            var9,
            (int)var12,
            (int)Math.floor(
               var6.m$$2YLswMkpECx664vfnvZcPmgjbxW2nlOnBOS11cv2qyCz6hnS0nBRRXBAEFOdjzsZzbZJs7LCIlbYFGzYXdDKyDPGuN5hJZErV(
                     (-731896558 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2)
                  )
                  + var11
                  + var7
            )
         );
         MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            m$$VSsYLcQ2ZbsmqrfwUzfH1ppqZPHHf5B0CsoB8EhuHM8qMofwKLkwmQjUMbU1r2rKMeGxkUJR1yG8mUc8qOrVPQG2xcu8szvfK,
            (int)(
               Float.intBitsToFloat(
                     ((508662274 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (508662274 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -1867094056
                  )
                  + var8
                     / Float.intBitsToFloat(
                        ((-1794753152 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
                           - ((protectionSeed ^ var2) & 0xFF)
                     )
            ),
            0,
            0.0F,
            0.0F,
            (85 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0,
            ((-1680292577 + (protectionSeed ^ var2) ^ 17) >>> 10 | (-1680292577 + (protectionSeed ^ var2) ^ 17) << 22) - (var2 << 13) ^ 151742076,
            ((-662506261 + var2 >>> 5 | -662506261 + var2 << 27) ^ var2 >>> 8) - protectionSeed,
            -1829631936 - (1867094072 | var2) ^ var2 >>> 1,
            var4
         );
         MioType0910.m$$0dkCeeIL2tjTJTBnQr3FGdYl5dSAz4G5BF512Qkzg0aOZFkxK7efCgeVaoBMCylfwNTT6YU46EqLZq4fHZjCnj7wNgLJoTl5f().draw();
         MioType1636.m$$u3oNiiYo1UunB9vBY6XHFmZT8RcQ1bPnFA59U0IqEVoG4sDVFePecTU21zpWNJxlnGmjsND7NZd7bfCGw80aA2fuwgmfEM1F0();
         var1.pop();
      }
   }

   public void m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR() {
      if (!this.m$$WtRpz16S9MZWFk1uabRxCjlN4CY8NexyS0zseMuiYuDdu4Hq2AUIMWPNKDUfV3XAaZv36Z5fUaG6d8zB3tkSOpnnaDLuUAsai) {
         this.m$$jB2ufYzSXr5GvVN8gwry5mD6FKZkpZv44PRbL1H5TGrF4J4KEc3L2qDZYKvwjubdvLE1wXGkKLtgeh52Ynk1ZOdFSWS4kCxSc = false;
         this.m$$aUFXGDbeT8VVF9LjhmCZtc7uVRfTa391aUh4eG4geSBZjvzElXihS4BSbzHM9gOBGfXcdmEtOFKcWxK3ToIDNpVvWGcBNdUAj = System.currentTimeMillis();
         if (UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc.isToggled()) {
            UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc
               .m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
         }
      } else {
         this.close();
      }

      this.m$$WtRpz16S9MZWFk1uabRxCjlN4CY8NexyS0zseMuiYuDdu4Hq2AUIMWPNKDUfV3XAaZv36Z5fUaG6d8zB3tkSOpnnaDLuUAsai = true;
   }

   public void m$$MexMEMkct87BoxnzDot71CqZxgAbPIADOHwCaQ20Gcv6BOMIiePW0HZydSXEI08gTnUH83p2rxh3VhBSwSz6x3MnFhSYAmWef(int var1) {
      this.m$$S2W0dsHbSFLor4X2aWukzedYyTznIw9u6U5Mm2f0Y6QUSV74MAUIl0cu7qfCaYcrhd0J7ruK0MTazYNmpg1C5CLMCX0v1LnJf = System.currentTimeMillis();
   }

   public void m$$ZXHSUsr5LLr6ZlQRn7UDZAv3vhZyAs0GJ4DyGcfwGydPuL8ZQZZN8F3V8IP33Bzv9kCXGTQc2ZrNXicpyZGddwMpaqjpNFlmY(String var1, int var2) {
      this.m$$GfuJq8sOTy9UIHtA7vq9PicpOvii1kCn9bGg4fP3WeAlVcvAhBijJMJdylu6NqaceTXpr1yWx21T0d4mFCQr6SOa6HW2r6AMp = var1;
   }

   public ArrayList m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(int var1) {
      return this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57;
   }

   public boolean m$$x3mpv60iRENkrGUBO4IZFOwQnBNQrgvLpIdkCnYcc20gCGFvxMySqEy8EyzJgxoDGkFXepope6phJIoPFKe22OBX09YLhQuJN(int var1) {
      return this.m$$jB2ufYzSXr5GvVN8gwry5mD6FKZkpZv44PRbL1H5TGrF4J4KEc3L2qDZYKvwjubdvLE1wXGkKLtgeh52Ynk1ZOdFSWS4kCxSc;
   }

   public void m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg(boolean var1, int var2) {
      this.m$$jB2ufYzSXr5GvVN8gwry5mD6FKZkpZv44PRbL1H5TGrF4J4KEc3L2qDZYKvwjubdvLE1wXGkKLtgeh52Ynk1ZOdFSWS4kCxSc = var1;
   }

   public boolean m$$9Gtie21fKRkpNjlCWvPMOzXo3Xcwg3kBEOhJEzXW8LJU3fky6PsRsd5bUeMN1ZjGr8pqQCOSXtdRyrsIzKQzmlGnkOMm1D1rr(int var1) {
      return this.m$$WtRpz16S9MZWFk1uabRxCjlN4CY8NexyS0zseMuiYuDdu4Hq2AUIMWPNKDUfV3XAaZv36Z5fUaG6d8zB3tkSOpnnaDLuUAsai;
   }

   public void m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx(int var1) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof MioType0380 var2) {
         this.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
            var2.m$$pa3dOjOnI4pgVwKopjRg2tKbpLQqvfcsInTGTMOdH3FzSIuMysCTSGGT3QAcT3NgY4kRyIVea3WsFJRva91xgCb21SShzmCS1
         );
         var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(null);
         this.m$$7wfv36qVJWxdtHx408F2ald8r1wzkAt4EGsIlfzdmJiyxjABFR1zR0hiP29xyhElK3XMrK06GkOqtk1ZgkoUzuiRoPTQVW6ar = true;
      } else {
         this.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen
         );
      }

      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.setScreen(this);
   }

   protected boolean m$$tvEnY3BvD4sqD45qmHClaci3rfsJkg8iaI47FwxyZcZnM6IeKkzyUxomDuZOwMPh0n1vZjTeXsJfNKaEkcmQVoNJKXMo8nHUi() {
      return true;
   }

   public float m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(int var1) {
      return this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik;
   }

   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Screen var1) {
      this.m$$pa3dOjOnI4pgVwKopjRg2tKbpLQqvfcsInTGTMOdH3FzSIuMysCTSGGT3QAcT3NgY4kRyIVea3WsFJRva91xgCb21SShzmCS1 = var1;
   }

   public boolean m$$AIawk8PpIZSFJjBnfCMUE4Q3VxVJW9yvh7850RJiyC2Z12jFbDKvaqnADDN1LFOViRaBq2EhaN5LSx1JNJiwZdfnr0ju5EK8c(int var1) {
      return this.m$$uQmbBEWZrx66yc3Kfk7HTnZTO6tFE4KV0WRKZ5aaK0XIESyH8B9WxJ7w9S30JkTg8rl0fuqEGrRGfYYLx6DkDGBEBRgoo8tFV(
            526990886 - (1867094072 | var1) ^ var1 >>> 1
         ) instanceof TitleScreen
         || this.m$$uQmbBEWZrx66yc3Kfk7HTnZTO6tFE4KV0WRKZ5aaK0XIESyH8B9WxJ7w9S30JkTg8rl0fuqEGrRGfYYLx6DkDGBEBRgoo8tFV(
            ((2068769350 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var1) & 0xFF)
         ) instanceof DisconnectedScreen
         || this.m$$uQmbBEWZrx66yc3Kfk7HTnZTO6tFE4KV0WRKZ5aaK0XIESyH8B9WxJ7w9S30JkTg8rl0fuqEGrRGfYYLx6DkDGBEBRgoo8tFV(
            526990886 - (1867094072 | var1) ^ var1 >>> 1
         ) instanceof MultiplayerScreen;
   }

   public Screen m$$uQmbBEWZrx66yc3Kfk7HTnZTO6tFE4KV0WRKZ5aaK0XIESyH8B9WxJ7w9S30JkTg8rl0fuqEGrRGfYYLx6DkDGBEBRgoo8tFV(int var1) {
      return this.m$$pa3dOjOnI4pgVwKopjRg2tKbpLQqvfcsInTGTMOdH3FzSIuMysCTSGGT3QAcT3NgY4kRyIVea3WsFJRva91xgCb21SShzmCS1;
   }

   public void m$$l9h7AzKN90ZgpurBkX5J0iL5ZrEA7Yf3hWxoWQZJrq3mXsjgsHCujgtIKnA8qc0IPScX9ixh7NccjXpK6EkgBCLfp8yYfcIlC(int var1) {
      this.m$$aGcERo2ZAFn8PAlTs8MWJwKoPmiLtWnSr8VOLapt7ZXkgPPZhDFhCU8lzi81xXrS8EI4uDayv3KHnDjwITIXzgDM2LPDkAojz = false;
   }

   public void m$$tEyo79SPWJCyXZIbgiQFH12CAl7GfO61wimjPZIOCcaJJ4m2YV3z6jmTQ3A5VFMDAW70xptRlBsa8xrtNrKwypZwujobhFs3S(int var1) {
      this.m$$1MePmSSR9mSZFKFUC8ANbRpT6jRVLqCvZ14ArT6zVXlSmXtxDB3vvcIjkqHttMD6KW7qsqTSrc7VMCiwFXrEUFjwNq6qeCO1O = false;
   }
}
