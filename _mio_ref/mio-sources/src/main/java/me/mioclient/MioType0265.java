package me.mioclient;

import java.util.ArrayDeque;
import java.util.Iterator;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;

public class MioType0265 implements MioContract1416 {
   private final ArrayDeque m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l = new ArrayDeque();
   private final MioType0557 m$$TSG0w9WtImmSRxNm3ab6gxMgGNII1EOkuf0D4VQlRxRQ9K6HQpQn0RgtZgx0Hl8NpsvX16PD9Er92mfXCRVmWhAQqHmNgO9ht = new MioType0557();
   private double m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
   private double m$$cPjg13NRKzfw0UyTyDdpIMz6BwfENp87I1chRfm1a5zpgig0wHZFVhvZFUy3q8AyKgrb2r0oAqCUXUm0GeQ943vBiWDW5T2lI;
   private double m$$M2vcZgcbVteQyksngSFNlQfk7WMpDqRJEOa7waQ4fw78KP8Cz9bZwphmp9klY4GHsNWRYaepv9TurKxxDxs7N73nVm95rFSuz;
   private static int protectionSeed = -1913888678;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0265() {
      MioType0265 var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1042 var1) {
      this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = 0.0;
      this.m$$cPjg13NRKzfw0UyTyDdpIMz6BwfENp87I1chRfm1a5zpgig0wHZFVhvZFUy3q8AyKgrb2r0oAqCUXUm0GeQ943vBiWDW5T2lI = 0.0;
      ArrayDeque var2 = this.m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l;
      var2.clear();
      int var4 = -1036018400;
      MioType0557 var3 = this.m$$TSG0w9WtImmSRxNm3ab6gxMgGNII1EOkuf0D4VQlRxRQ9K6HQpQn0RgtZgx0Hl8NpsvX16PD9Er92mfXCRVmWhAQqHmNgO9ht;
      var3.reset(var4);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      MioType0510 var7 = var1;
      if (var7.m$$OrctfjzaJ87VVH831V1sphIeFgQdmZhYRi3LdqKrIgoZcjoIS5Xzv15XHaZsllqMAmXnuBzdvWdl6Kz503LniUlE9V2sVHNNe()) {
         MioType0265 var8 = this;
         if (!var8.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            int var10 = -1394409084;
            MioType0265 var9 = this;
            this.m$$M2vcZgcbVteQyksngSFNlQfk7WMpDqRJEOa7waQ4fw78KP8Cz9bZwphmp9klY4GHsNWRYaepv9TurKxxDxs7N73nVm95rFSuz = var9.m$$XZgnAK3ZM7W796t8e8rh4C2tAqWIdrh0dQYxQm6T3yjpIwuLVOZgO9NwpscJC4nIGMNjgPiEmE9229I8eORfkCio3bcnp1Xi1(
               var10
            );
            if (!(this.m$$M2vcZgcbVteQyksngSFNlQfk7WMpDqRJEOa7waQ4fw78KP8Cz9bZwphmp9klY4GHsNWRYaepv9TurKxxDxs7N73nVm95rFSuz > 0.0)
               && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age % 4 != 0) {
               ArrayDeque var16 = this.m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l;
               var16.pollFirst();
            } else {
               ArrayDeque var10000 = this.m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l;
               MioType1530 var11 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
               double var12 = this.m$$M2vcZgcbVteQyksngSFNlQfk7WMpDqRJEOa7waQ4fw78KP8Cz9bZwphmp9klY4GHsNWRYaepv9TurKxxDxs7N73nVm95rFSuz
                  * var11.m$$7AyUO77k0shnHcW55kXtckSA8tANrauaicW8XIn7TpOMefMF7yQY1k6Y5rDoPKCH9pe4Pik9Rci1yifPfNOJfuYK3zHdRGLWv();
               Double var15 = var12;
               ArrayDeque var14 = var10000;
               var14.add(var15);
            }

            while (true) {
               ArrayDeque var17 = this.m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l;
               if (var17.isEmpty()) {
                  break;
               }

               ArrayDeque var18 = this.m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l;
               if (var18.size() <= 9) {
                  break;
               }

               ArrayDeque var19 = this.m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l;
               var19.poll();
            }

            double var2 = 0.0;
            ArrayDeque var20 = this.m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l;
            Iterator var4 = var20.iterator();

            while (true) {
               Iterator var21 = var4;
               if (!var21.hasNext()) {
                  ArrayDeque var24 = this.m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l;
                  double var10001;
                  if (var24.isEmpty()) {
                     var10001 = 0.0;
                  } else {
                     ArrayDeque var25 = this.m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l;
                     var10001 = var2 / var25.size();
                  }

                  this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = var10001;
                  long var26 = 4626604192193052672L;
                  if (this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR < 21.0) {
                     this.m$$cPjg13NRKzfw0UyTyDdpIMz6BwfENp87I1chRfm1a5zpgig0wHZFVhvZFUy3q8AyKgrb2r0oAqCUXUm0GeQ943vBiWDW5T2lI = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
                  } else {
                     int var31 = -1642444778;
                     long var29 = 50L;
                     MioType0557 var28 = this.m$$TSG0w9WtImmSRxNm3ab6gxMgGNII1EOkuf0D4VQlRxRQ9K6HQpQn0RgtZgx0Hl8NpsvX16PD9Er92mfXCRVmWhAQqHmNgO9ht;
                     if (var28.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var29, var31)) {
                        this.m$$cPjg13NRKzfw0UyTyDdpIMz6BwfENp87I1chRfm1a5zpgig0wHZFVhvZFUy3q8AyKgrb2r0oAqCUXUm0GeQ943vBiWDW5T2lI = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
                        int var33 = -1036018400;
                        MioType0557 var32 = this.m$$TSG0w9WtImmSRxNm3ab6gxMgGNII1EOkuf0D4VQlRxRQ9K6HQpQn0RgtZgx0Hl8NpsvX16PD9Er92mfXCRVmWhAQqHmNgO9ht;
                        var32.reset(var33);
                     }
                  }

                  return;
               }

               Iterator var22 = var4;
               Double var23 = (Double)var22.next();
               double var5 = var23;
               var2 += var5;
            }
         }
      }
   }

   public double m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4(int var1) {
      return this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
   }

   public double m$$BjrKwy8dZu7FyeWmA1w0EC1yfBniTONKRiLu00G4AWIWxP3XaXkp7rHlUwKUrczMVNMAmPRUYkOiPM3guZU3t6LxEweYhpv2x(int var1) {
      return this.m$$cPjg13NRKzfw0UyTyDdpIMz6BwfENp87I1chRfm1a5zpgig0wHZFVhvZFUy3q8AyKgrb2r0oAqCUXUm0GeQ943vBiWDW5T2lI;
   }

   public double m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF(int var1) {
      return this.m$$M2vcZgcbVteQyksngSFNlQfk7WMpDqRJEOa7waQ4fw78KP8Cz9bZwphmp9klY4GHsNWRYaepv9TurKxxDxs7N73nVm95rFSuz;
   }

   public double m$$XZgnAK3ZM7W796t8e8rh4C2tAqWIdrh0dQYxQm6T3yjpIwuLVOZgO9NwpscJC4nIGMNjgPiEmE9229I8eORfkCio3bcnp1Xi1(int var1) {
      ClientPlayerEntity var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      int var2 = (598684648 ^ var1 << 3) + 9301088 ^ var1;
      int var5 = Integer.reverse(var2) - protectionSeed;
      ClientPlayerEntity var4 = var10001;
      MioType0265 var3 = this;
      return var3.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y((Entity)var4, var5);
   }

   public double m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(Entity var1, int var2) {
      Entity var7 = var1;
      double var25;
      if (var7.hasVehicle()) {
         Entity var8 = var1;
         Entity var9 = var8.getVehicle();
         var25 = var9.getX();
         Entity var10 = var1;
         var25 -= var10.getVehicle().lastX;
      } else {
         Entity var11 = var1;
         var25 = var11.getX() - var1.lastX;
      }

      double var3 = var25;
      Entity var12 = var1;
      if (var12.hasVehicle()) {
         Entity var13 = var1;
         Entity var14 = var13.getVehicle();
         var25 = var14.getZ();
         Entity var15 = var1;
         var25 -= var15.getVehicle().lastZ;
      } else {
         Entity var16 = var1;
         var25 = var16.getZ() - var1.lastZ;
      }

      double var5 = var25;
      double var19 = var5;
      double var17 = var3;
      var25 = Math.hypot(var17, var19);
      long var21 = 4626322717216342016L;
      var25 *= 20.0;
      long var23 = 4615288898129284301L;
      return var25 * 3.6;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         1576596807905083633L,
         -8308105076152291463L,
         2232987376717304173L,
         6242247452740732042L,
         -5236533033588089824L,
         -3684628377466993858L,
         5534311865049648315L,
         -2428909277734460714L,
         2306546753419509618L,
         6581333315576607904L,
         -896146454345043727L,
         7364889187209810540L,
         -4630381158348328844L,
         6166872328062716165L,
         -2597793534499689024L,
         -7927972857259344016L,
         3899992638955783481L,
         1461548868938888932L,
         -1041661061401015698L,
         -9088253391991471406L,
         -3582996625090244447L,
         -6126868305368728644L,
         -2486446290148253564L,
         -846465663783928927L,
         -6028086946016621458L,
         4089797630668189875L,
         -4986229181922333816L,
         3617027612563789937L,
         -1731667682790865715L,
         5374080982045477677L,
         -1494179773796986119L,
         -6252961034423765760L,
         -2137282196152691102L,
         6113683385817805355L,
         -3361765457116359095L
      };
      c = var0;
      Integer[] var1 = new Integer[35];
      d = var1;
      long[] var2 = new long[]{
         4490359967475786301L,
         3569812218174797481L,
         6428212788085292042L,
         -5334932963567030302L,
         5042710951905267459L,
         1818464765192242577L,
         6248612880672795170L
      };
      e = var2;
      Long[] var3 = new Long[7];
      f = var3;
      Object[] var4 = new Object[]{
         "c\u001d#,y\u001fm\u0014d$~\u0004 \u0015)e)\n@M;\u0011X\u0001E\n|*XCl(<\fH\u0005O\u0019C\u0004%;x\u0002E5Q\u0017<(Z9&H;\u0002O2R\u0007J\u001bW;_>`\u000fW\u0014D\u001b|3lvs {\fj\u000e_\u0003o0Gxu$<0G$A*]J\u007f4'FG<9\u0018S)]/T0W",
         "\u000b!w,%n\u0000.fcD`\u000b%b9",
         void.class,
         "2H\u000fV\u0003\u00072H\u0018\n\u000f\b(\u0003\u0018\u0014\u000f\u001d/rJJWY",
         double.class,
         boolean.class,
         "Nb\u007f\u0005(3EmnJB0Qae\u0001",
         long.class,
         "aZ\fC\u0019hjU\u001d\fze\u007fS",
         "7\u00190\u0019\u0006(9\u0010w\u0011\u00013t\u0011:P*\u0004-9{\u0018$q\u0015\u0011[G\u0003\u00005\u0018O\u0012!\u007fl;z\u001f\u0016\u0016(Ki\u0000Z)8\u000fv\"&\u0002\u0014\u001ax3-\b\u0018Kk\u001e-\b\u00028y\u001e\u000e\u0014)\u001dJ3.\u0010\u001f\u000bwL\"\u000e\u000b\u001eu5%ph\u001bv\"Y\u001e.,T\u0018\b!n))9#\"\u000eE[9.",
         int.class,
         "\u001e.#%3S\u0010'd-4H]&)l\u0010d>\f_\f\u000eq\u0012\u0002i\u001fnK\u0005\u001fx\u0012\u0000OG\u001ah\u001fbm',G?\u0011I\u0011;zy\u0002J\u00108z\u0011h\u007f\u001byK\u000e,}\u00153J\t)Z2<;~\u0018~*\u0002y:i\u0004\u0007\u0001T!;u8\u001eX\f\u0018s7\u0012L&\u000fV9/z\u001dl\u007f7y?8\u0014",
         "\u0006)IVlt\u0018!S\u0019\u0003s\u001e)Fs'p\u0019-",
         "4_agAw*W{(&v;Lvr\u0000p",
         "\\d \u00023+Rmg\n40\u001fl*K\u0012+^wW\b\r\u0014Aci+6&\tOf'\u0013\u0013XOVV<+Woy\u0017h&HBB\b2\tkkZ\u0017\" ZU\\]\u000e.zx[]=5[5g[;\u000fvqL>++wD[-k!\u0007N;\u0007m=XEi]\u0000\u000fd3\\$0\u0011\u0005iM\u001e\r",
         "L+^\u001d$nB\"\u0019\u0015#u\u000f#TTt9r\u001b\u0013%<4k\u001f\u00057\u0007j\u0012#\u0004D/ng\u0007\u0001\u0007\u001dqr/A2\u001fkB\u0005\u0018\u0003\u001b{j\n'>;pc\u001aF\u0012!Di-\u0015'\bGE\tD1!tU$\u0018\u0002=eM\u001f:\"\bhQ \n\u001fuF\u0015\u001d\"%\u001f6i=H%\u0014B\u0016%\u0007\u0003\u0001",
         "\u0012 =q\u001c\u0013\u001c)zy\u001b\bQ(78\u001a8I\u000b!j%\u00150wC{>)\u0005(pS\u0006*\u001b'I,0D\u001d\u0003F/$(G\u0015T}\u001e\u0011\u0005,[E1714\\)171?$x\u0011KNwQIM\u00183\u0001|}\u000f+9\f\u007f%\u0005M\u00050yx'33?QJ\u0001\u00142\"&F1(F6@i#",
         "&d\u0001\u001b|C(mF\u0013{Xel\u000bRfb1pV SK\u0019g]\u0019Ba~NMF[~\u0012EC/Wz&SC3F[\u001f{v\u0000\\j(t^3v\u0019)9u<TF,DZ,Lu\tHe\u0010-D\u0001rJ\u0017GV\u0019kv\u0013]x*IY\u0007pJxo[\u0002XC\u001a8\u0017\"y\u001b;@WN ",
         float.class,
         "\u007f8(3\u0004bt79|c`a<97X",
         "R]\u0014\u001c,m\u0014C\b\fIr\u0005A\u0006\u001a%@R\u0006]Gp\u0017RLZCr,\u0010]\t\u001cI",
         "-\u0011ryYamBd8'zq]uE\u001e\"uT15@#~I\t",
         "$\\C\u0015^8oJ\u0013\u0011&+s@Kt\u001fm}]\u0017\u0004Alv@/",
         "\u0001\u001bTw-6G\u0005HgH)V\u0007Fq$\u001b\u0001@\u001d/wL\u0001\n\u001a(swC\u001bIwH",
         "p_S.?\u0001;I\u0003*G\u000b<JE&;\r:'\u000es<V>ZN *\u0017@",
         "\u001bYt\u00171gKSy\bVMaZA>7tJA-5k&[bO+iF|Et\u00143'\u0018bw\u001d''|b*\u000f\u001fDT|@R)Floy\u0004+{g\u001czS\u0018rkE_\u0015\u001ae|MM3\u000edzr!%\u0012ze\u001dr\u0015$q\u0019aw2\u0006YK\u001bA4\u0016toe`V\u0016oEnPok']Y)\u00037\"D\\\u0010PlsE\u0013o\u000e*{\u001e\"",
         "H-9Rc?\u0003;iV\u001b=\u00149U\n%=\u0001m%T$6\u001cUi\bi9\u00125hQ\"ex",
         "\u0006zy\u000f\u00189\u0018\"/~DoH%*\u0001D26Z\u001c\u0011Y\u0001\u0015Dx\"z\u0004\u0007/w?\u001ey*P\u0017\u0012{z*x\u0018<N\u0011\u001dTx\f~\u0005\u0019P93};(s&3o \u0006/=G^?\u000e!>\u0000~>+&(\"c\u0007\u0015N\u0003\u0001l2^a\u001a\u0004Q%6t'Fq\u0012\u0004A7?\u001c\u000e+#FG\u001f*\u001d&6\u0019\u001e!\u0000\u001e\u007f\u0019J<\u0016!}\u0005]/d",
         "\u0001n0\u0016\u000e>Zm=\u0018b)Zkj\u0011\u000f\u001bTr}\u0018b\u007fL*>NY=]yau",
         "O-3LU'G.;I3?N=$PH(#|sFSt\\\"5N\bE\u001cy%J\u0002:B?-\u00113",
         "y\u00175#Z4)\u0017666v+\n&063|\u001d+}Im:\u0015pL\u000fk-\u000e9s\rw:\u001dK",
         "\u001f&F\u0012M\u001dY8Z\u0002(\u0002H:T\u0014D0\u0018v\tO(]E4U\u0016R\u001b[(Es",
         "pZhF)v ZkSE+c\u0010\u007fi>u\u0012awg\f<\u0004CkKu\u000b.CJy?\u00050bjM!)~qTp?\u000b(\u0002'\u0016\u0004+\u0012[tn~\u0015\u0017akMz\u001f+Av[\n6r\fR\u0013:\u00073Gli\u000e\u0001sgnV\u000b6!VsK\u000b\f\u000b\u007fZu'\u0000~@N\u0019&<\u001ef&)xv7G/E$s.B\u0016\u0016\u007f\"/\riH9*t<*\u00127#%\\+K|\u007fO",
         "\u0001\u0013\u0000\u000bBJJ\u0005P\u000f:JU\u0006\u0005\u0010:\u0018V\u0000\u0013\u0018\u0005\u001aJ\u0017\u0000j",
         "\\ l\u0016S<\rgxN1e\u0013e{\b1?\u0013!\"O\n}\u0002r}t\u000bt^#'OIe\r|\u001cN@9\\&'\fQj\u0003\u001d",
         "C\u0019h\u007f-W\u0005\u0007toHH\u0014\u0005zy$zDF$#H\u0011B\u000bwt(\u0010\u001b@+\u001e",
         "}O\u001f\u0014rE-\u0006\u0018\u000f\u000bA`\u0011:\u000f`X\"_\u000f\u001cI\u0014sc#5;\u001fucD\u000esD\rP3\u001aRH)o\u001d$QEwy\u0011\fH^\rR\u001a'`F+|&H[V2\u0004@%KM\u001eF\u0019\u0011ra\u0005X-\u0013vn>Q\u0003*g@r~\u000fH3\u001f\b[\u001c(oi}cG\u000eUd\n{\u0010u7\u001f>P\u0017\u00156Fu\f}",
         "t\u000fKOQF~\u001dJV-_1Q%eB\\T>Neh\u0005BBD\tQ\npM\u000fW\u0011q'\u0001<Nr{q\u0007\u0015\u000fAcL\r,R\u0013f&\f\u0017OlE`9+p\u007fUZL3HUAv?>\u000bK{R83UBb|0\u0010z\u001c\u0000'L4\u0007@}G\u0013\u0016|L]&\u0017\u001eQU\u0003M\u001cL7\u0012\u0000q\u001dDHLFyFu\r\\\u0006#FNOMU|}",
         "A\u0016\"Y:COZ/C\u000b]\u0007\u0006\u0007o{T\u0011d7K7HVU\u001cwAJPe\u001bWS{Io\u001cy;i@\u0012ure\\m\u001auR@GhP%`g`lr\u0018xh|\u0010NxOQ\u0007Qc'up~Q\u0013\u001bv{QKo9\n;slk\u0000\nBiy\u0017{bp{O\u0017,YAVt\u0012\u000127\u0003YG/R6Z\u0012\u001bE",
         "'{\u0005d:d|x\bjVargHj\u0011q\u001b9D;h$ {Uh7\u001f'{\u0005d:d|x\bjV",
         "\u001cA*Ip\u0014\\\u0012<\b\u000e\tD\u0006\u0017\u0018~\u0015-Aj\u0007c\u0003M@3L?i",
         "|:vP.zv(wIRc9d-k\u000bgm\u0007\u0016B\u0014W$,um\fgy\u0001,d\u0003lv1%zcl-2\u000fZ\u00187L(\u0001H7Gs\u0001\u0007l {)u2\u00181B{\u000f*F0tw\u0014&T\u001b]D4\u0006Uc`{)*\u0011iEQt\u0006f\bmL7)\u0015\u0012gNy0v>Vts9(hfg)-R.x{9H\u0017hjuy7I.b.HrYn8.s0H=g\u0015",
         "}\u0018epA)&\u001bh~-6&\u0006:YL.:<2_J/+\u00048\u0013\u0010j9\u001bl\u007fLo \u001eU)\\n\u007f[nkM= `",
         "&MckRvm[3o*fwGb\n\u0015'zU>uKar\u000e\u000f",
         "\u0004N#@\u0012\u0019\r\u0002+\u0007(MB\u001e-1Yu)\r-\u001b\u0010S\u000eTR\u0013w\u0015SQB\u0004CK5{\"\u0004an\u0014[o\u0011IC1\u0002B9N\u00172JU=EF+|-\tqyWQ,)\u0015R\"UJ;ch_J\u007fDpI\r\u0003H\u0013I\u0011\u001fS| Fn)p|\u0005ykU@R\u0014rg*mlxCM\u0016Bm\u0011\u0018O\u0011\u0003\u0012",
         "w,fl,E<:6hTO<\u0019ou(_Gh1\u007f9D'ih4e.",
         "\t%\fu\u0013YB3\\qkJ^9\u0004Z\nHB!`-U[@e\u0010sTP]]"
      };
      g = var4;
      String[] var5 = new String[47];
      var5[2] = "java/lang/Void";
      var5[4] = "java/lang/Double";
      var5[5] = "java/lang/Boolean";
      var5[7] = "java/lang/Long";
      var5[10] = "java/lang/Integer";
      var5[18] = "java/lang/Float";
      h = var5;
   }
}
