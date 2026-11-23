package me.mioclient;

import java.text.SimpleDateFormat;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.vehicle.TntMinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.EntityView;

public class AutoLogModule extends Module {
   private static IllegalDisconnectModule m$$J1afOeTFqvnpUqUym7Adg3boMBcnS8K67wNUbGCHYF1FUCpboE1TRxtGuiJbeftJedDLr5fdQGh2gOlYbddriYdNcyhZabRHB;
   private static AutoReconnectModule m$$OSViEXUrTcT5g2gSM1loPPDsCaR4yhuglOhakE2nahaWjnHpEooxZVHMszQAkYXDNiNUJizCYwW6RqZnGyWQZslKDHW40Itsf;
   private MioType0042 m$$E0z2RICahQfXa4OPxFH9mcaTKdc8tleUpiufPsU38btSefC4WkLH2ciOSdcaM9pwpOjyglDyx6l03HKZcMNpbPbtzBP2uZyzN;
   private MioType0042 m$$jWzI4hhtSBA6FRtoXCcqknWT3aFLwJ7gXQM0eCyeQn4Vb7PdfC7gLUPVIGRmkPBIUwe1xRk26wz8HQLfqB01IEacZQXSexCpI;
   private MioType0042 m$$mbUkC9sMLqYJWHY06VXzNwED2jHhKcQ4b7zPrJ54pOXwGq7WBc499EYIvrwKe3ypKmtgO8rkPZy911KKOwhxpZeLSroTPoqLL;
   private MioType0042 m$$Rebahn5fckXPnlAsrt39Sg5IZe3YbHINyiFIv1dCOMEUELAgByz03HDYgIksDRnnFKAI2qvhEgRkoZDz1gj9Fsgnq8HXW1vwd;
   private MioType0042 m$$jTld93FSIZxE1Mf8aCFMpUxZ6Coio1bo64MS1VD4GvsXIK8DWbRdfpKGZWdZ1YvidD8N3VWQkOqECiGaEYFCbGRmHmtXfYW1s;
   private MioType0042 m$$UDlWVaFkyi2OYyxf3vtykUZt5i34Qgo3h0reLG73TwKdm9Vg5q7kf5Kaq7aUUlfhILvP9wONW28W5Os1zchozU5GccOAwpxje;
   private MioType0042 m$$zzPpiJyUmT4CJcnwx4RJEj6irL86C1QLu65ZQFjfUFaehYdWS0C6dsY2g9ahfOzwvLVyMwTiABNOZDu5Yy5hPMpVWAciStnSZ;
   private MioType0042 m$$BS77NSa3evRtw67tDBBvKOvIfUDf6hQwXK3BHef2FYHGEl4EY1yRsd9toO3FCkdLwQIEhdAefWornZB6HxJLmsctA83JHZYzx;
   private MioType0042 m$$tALUGEkGTulVGjDLvuYKWDKr4mkSQS05LqAeUfbMjgFWmNnmh1tzo7OdJQHKArYt6SM9zAzYQvgGWZYA9idvVF6IkNuymMhQM;
   private MioType0042 m$$AOzbK3xJgiBxPvw5PqeLRKMne9eJ2c6IxwMCEyyG01k2n9PVyZuOUX29cW5EPfH7VUTOyr8UM1OP5ZzYhfNIxDkKakCmc5yW2;
   private MioType0042 m$$UHda892iyBOWEoPE0ahnRn1DBTK0G3JKoz2Ck8TkDd4ZgeAKzkkyww0ENGYi1Oo69PbragFFYc7PAcA1UoFs72SdEMilkQS4w;
   private MioType0042 m$$tAluFE86CXEGAbdZZkDUh5Wz2knBu7VXwUuPnORtdE7qJPXuNoDGoqqvXq04IAxJiymoptESG3Ys1tpRlYZCp1UUbxkF2hmFj;
   private MioType0042 m$$oxRaIIJTUdKRVkdpgKgpZjtMZl2zHjXipDbIHX3TvsSrAbTDbF5JEuHANfWj7pm0i2ixFRhlDVmd2xbEFT3bVsOJ6nTWMzSJj;
   private MioType0042 m$$lNDKt6F3t61j501tnwwB3ghfVADja1hjhOuUqb3jEFwYIQeeJUGbOHPr1ydoH5l3b3UAzBMz9QteKPIsB4MjzUUFkAi2HXe3B;
   public MioType0042 m$$Gf3arin7BgWS0JIv5Ln8OlNnqhHZnCnx3nnI5BqYmrMG7n3sGSL7mRKrWeU2bfc8s4wAUWg2GhfDpRfCeTQrIVpWRZGi4LAY6;
   private MioType0042 m$$PDmEuyx5a6Tyhj6I3hRKdKFp8PgBR9uSamWzsk9TCpQqFAPaNe7m5dV90UdEUn7QH50BcyEzJ06EVWWmR80CvDmPn71cAaKqk;
   private MioType0042 m$$NXtYLJ6qx3VieeP6TVIC8O4F58V6UXLz0xq2Irgmg1pTSSlZ0f7cQQWYGaLYhF5ggK3vRghqKxTZ01TFF1cADCcMPDtDb21Ev;
   private MioType0042 m$$V94mVfJamvs33w1qU8KwGQa1qssWrAgguRRfV9R8fXqmIOM41HAdh1AqkS6sISrTxCIc4RwEJt7en9kuCYREskmLMzpZghd67;
   private Runnable m$$x8GW1IVbuK0DZe8nN49FcG77qxmjf3tNJqyLKnz0PTpWtr3mnA9vpzN9FsePJ6HFDFotH0Gu7LPHC5HW9o3VdaVFWhSku36V8;
   private final MioType0557 m$$eEwGKsld1JJ3uWY42uhFbs8SjzJPulaX84RNaZxJPyhew0dc1VoSOwThNjqjSxufxXX5lPH39rL19oqVK1LW81l0jY0foztVw;
   private long m$$lUvHCMHHylioryJ49hnh5sxdc1OLlCwRKfCNc7ZnlrGuuddeuW4i7CTnk4s9wO4RMsb4qYPCNFIrOU7uxOx4mfIbkun8Mhgzr;
   private static int protectionSeed = -230305064;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoLogModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      AutoLogModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$eEwGKsld1JJ3uWY42uhFbs8SjzJPulaX84RNaZxJPyhew0dc1VoSOwThNjqjSxufxXX5lPH39rL19oqVK1LW81l0jY0foztVw = new MioType0557();
      this.m$$lUvHCMHHylioryJ49hnh5sxdc1OLlCwRKfCNc7ZnlrGuuddeuW4i7CTnk4s9wO4RMsb4qYPCNFIrOU7uxOx4mfIbkun8Mhgzr = -1L;
   }

   @Override
   public void onEnable() {
      this.m$$x8GW1IVbuK0DZe8nN49FcG77qxmjf3tNJqyLKnz0PTpWtr3mnA9vpzN9FsePJ6HFDFotH0Gu7LPHC5HW9o3VdaVFWhSku36V8 = null;
   }

   @Override
   public String getInfo() {
      String var10000 = recoveredText$2();
      Object[] var10001 = new Object[1];
      MioType0042 var1 = this.m$$E0z2RICahQfXa4OPxFH9mcaTKdc8tleUpiufPsU38btSefC4WkLH2ciOSdcaM9pwpOjyglDyx6l03HKZcMNpbPbtzBP2uZyzN;
      var10001[0] = var1.getValue();
      Object[] var3 = var10001;
      String var2 = var10000;
      return var2.formatted(var3);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      AutoLogModule var6 = this;
      if (!var6.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((PlayerEntity)var7).isSpectator()) {
            ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((PlayerEntity)var8).isInCreativeMode()) {
               MioType0042 var9 = this.m$$jTld93FSIZxE1Mf8aCFMpUxZ6Coio1bo64MS1VD4GvsXIK8DWbRdfpKGZWdZ1YvidD8N3VWQkOqECiGaEYFCbGRmHmtXfYW1s;
               Boolean var10 = (Boolean)var9.getValue();
               if (var10) {
                  int var12 = 369094740;
                  ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                     (LivingEntity)var11, var12
                  )) {
                     return;
                  }
               }

               MioType0042 var13 = this.m$$tAluFE86CXEGAbdZZkDUh5Wz2knBu7VXwUuPnORtdE7qJPXuNoDGoqqvXq04IAxJiymoptESG3Ys1tpRlYZCp1UUbxkF2hmFj;
               Boolean var14 = (Boolean)var13.getValue();
               if (var14) {
                  int var16 = -44645539;
                  AutoLogModule var15 = this;
                  if (var15.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7(var16)) {
                     String var143 = recoveredText$3();
                     int var19 = -724514048;
                     String var18 = var143;
                     AutoLogModule var17 = this;
                     var17.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB(var18, var19);
                     return;
                  }
               }

               MioType0042 var20 = this.m$$Gf3arin7BgWS0JIv5Ln8OlNnqhHZnCnx3nnI5BqYmrMG7n3sGSL7mRKrWeU2bfc8s4wAUWg2GhfDpRfCeTQrIVpWRZGi4LAY6;
               Boolean var21 = (Boolean)var20.getValue();
               if (var21) {
                  ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var10000 = ((Entity)var22).getY();
                  MioType0042 var23 = this.m$$PDmEuyx5a6Tyhj6I3hRKdKFp8PgBR9uSamWzsk9TCpQqFAPaNe7m5dV90UdEUn7QH50BcyEzJ06EVWWmR80CvDmPn71cAaKqk;
                  Float var24 = (Float)var23.getValue();
                  if (var10000 < var24.floatValue()) {
                     MioType0042 var25 = this.m$$PDmEuyx5a6Tyhj6I3hRKdKFp8PgBR9uSamWzsk9TCpQqFAPaNe7m5dV90UdEUn7QH50BcyEzJ06EVWWmR80CvDmPn71cAaKqk;
                     Object var26 = var25.getValue();
                     String var142 = new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var26))
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$4());
                     int var29 = -724514048;
                     String var28 = var142;
                     AutoLogModule var27 = this;
                     var27.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB(var28, var29);
                     return;
                  }
               }

               int var31 = -2127441713;
               MioType0640 var30 = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
               List var2 = var30.getVisible(var31);
               MioType0042 var32 = this.m$$NXtYLJ6qx3VieeP6TVIC8O4F58V6UXLz0xq2Irgmg1pTSSlZ0f7cQQWYGaLYhF5ggK3vRghqKxTZ01TFF1cADCcMPDtDb21Ev;
               Boolean var33 = (Boolean)var32.getValue();
               if (var33) {
                  List var34 = var2;
                  if (!var34.isEmpty()) {
                     List var35 = var2;
                     MioType0167 var125 = (MioType0167)var35.getFirst();
                     ClientPlayerEntity var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     Vec3d var10001 = ((Entity)var36).getEyePos();
                     int var39 = 1793284534;
                     Vec3d var38 = var10001;
                     MioType0167 var37 = var125;
                     double var126 = var37.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var38, var39);
                     MioType0042 var40 = this.m$$V94mVfJamvs33w1qU8KwGQa1qssWrAgguRRfV9R8fXqmIOM41HAdh1AqkS6sISrTxCIc4RwEJt7en9kuCYREskmLMzpZghd67;
                     Float var41 = (Float)var40.getValue();
                     if (var126 <= var41.floatValue()) {
                        String var140 = recoveredText$5();
                        Object[] var145 = new Object[1];
                        List var42 = var2;
                        MioType0167 var43 = (MioType0167)var42.getFirst();
                        var145[0] = var43.getName();
                        Object[] var45 = var145;
                        String var44 = var140;
                        String var141 = var44.formatted(var45);
                        int var48 = -724514048;
                        String var47 = var141;
                        AutoLogModule var46 = this;
                        var46.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB(var47, var48);
                        return;
                     }
                  }
               }

               float var127 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age;
               int var49 = 1101004800;
               var127 /= 20.0F;
               MioType0042 var50 = this.m$$jWzI4hhtSBA6FRtoXCcqknWT3aFLwJ7gXQM0eCyeQn4Vb7PdfC7gLUPVIGRmkPBIUwe1xRk26wz8HQLfqB01IEacZQXSexCpI;
               Float var51 = (Float)var50.getValue();
               if (var127 < var51) {
                  return;
               }

               MioType0042 var52 = this.m$$zzPpiJyUmT4CJcnwx4RJEj6irL86C1QLu65ZQFjfUFaehYdWS0C6dsY2g9ahfOzwvLVyMwTiABNOZDu5Yy5hPMpVWAciStnSZ;
               Boolean var53 = (Boolean)var52.getValue();
               if (var53) {
                  ClientWorld var54 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  List var55 = var54.getPlayers();
                  Iterator var3 = var55.iterator();

                  while (true) {
                     Iterator var56 = var3;
                     if (!var56.hasNext()) {
                        break;
                     }

                     Iterator var57 = var3;
                     PlayerEntity var4 = (PlayerEntity)var57.next();
                     if (!(var4 instanceof FakeplayerComponent.MioType0483)) {
                        MioType0973 var129 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                        PlayerEntity var58 = var4;
                        Text var59 = var58.getName();
                        String var134 = var59.getString();
                        int var62 = -1278762885;
                        String var61 = var134;
                        MioType0973 var60 = var129;
                        if (!var60.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var61, var62)
                           && var4 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
                           PlayerEntity var63 = var4;
                           Text var64 = var63.getName();
                           var134 = new MioType1511()
                              .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var64.getString())
                              .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$6());
                           int var67 = -724514048;
                           String var66 = var134;
                           AutoLogModule var65 = this;
                           var65.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB(var66, var67);
                        }
                     }
                  }
               }

               ClientWorld var130 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               ClientPlayerEntity var68 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Box var10002 = ((Entity)var68).getBoundingBox();
               long var69 = 4620693217682128896L;
               double var72 = 8.0;
               Box var71 = var10002;
               var10002 = var71.expand(var72);
               Predicate<TntMinecartEntity> lambdaLocal77 = TntMinecartEntity::isPrimed;
               Box var76 = var10002;
               Class<TntMinecartEntity> var75 = TntMinecartEntity.class;
               ClientWorld var74 = var130;
               List var78 = ((EntityView)var74).getEntitiesByClass(var75, var76, lambdaLocal77);
               if (!var78.isEmpty()) {
                  MioType0042 var79 = this.m$$tALUGEkGTulVGjDLvuYKWDKr4mkSQS05LqAeUfbMjgFWmNnmh1tzo7OdJQHKArYt6SM9zAzYQvgGWZYA9idvVF6IkNuymMhQM;
                  Boolean var80 = (Boolean)var79.getValue();
                  if (var80) {
                     String var136 = recoveredText$7();
                     int var83 = -724514048;
                     String var82 = var136;
                     AutoLogModule var81 = this;
                     var81.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB(var82, var83);
                  }
               }

               MioType0042 var84 = this.m$$BS77NSa3evRtw67tDBBvKOvIfUDf6hQwXK3BHef2FYHGEl4EY1yRsd9toO3FCkdLwQIEhdAefWornZB6HxJLmsctA83JHZYzx;
               Boolean var85 = (Boolean)var84.getValue();
               if (var85) {
                  ClientWorld var86 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  Iterable var131 = var86.getEntities();
                  Consumer<Entity> lambdaLocal88 = var1x -> {
                     if (var1x instanceof EndCrystalEntity) {
                        Entity var5x = var1x;
                        ClientPlayerEntity var4x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        double var10000x = ((Entity)var4x).squaredDistanceTo(var5x);
                        long var6x = 4638707616191610880L;
                        if (var10000x <= 128.0) {
                           Entity var8x = var1x;
                           Vec3d var15x = var8x.getEntityPos();
                           ClientPlayerEntity var10x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           Vec3d var9x = var15x;
                           double var2x = MioType1623.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                              var9x, (LivingEntity)var10x
                           );
                           int var11x = 805030793;
                           if (var2x
                              >= MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var11x)) {
                              String var10001x = recoveredText$13();
                              int var14x = -724514048;
                              String var13x = var10001x;
                              AutoLogModule var12x = this;
                              var12x.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB(var13x, var14x);
                           }
                        }
                     }
                  };
                  Iterable var87 = var131;
                  var87.forEach(lambdaLocal88);
               }

               int var89 = 805030793;
               int var122 = (int)MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var89);
               ClientPlayerEntity var90 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((LivingEntity)var90).isDead() && var122 != 0) {
                  MinecraftClient var91 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                  if (var91.isWindowFocused()) {
                     MioType0042 var92 = this.m$$UDlWVaFkyi2OYyxf3vtykUZt5i34Qgo3h0reLG73TwKdm9Vg5q7kf5Kaq7aUUlfhILvP9wONW28W5Os1zchozU5GccOAwpxje;
                     Boolean var93 = (Boolean)var92.getValue();
                     if (var93) {
                        return;
                     }
                  }

                  ClientPlayerEntity var94 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  PlayerInventory var95 = ((PlayerEntity)var94).getInventory();
                  DefaultedList var96 = var95.getMainStacks();
                  Stream var132 = ((Collection)var96).stream();
                  Predicate<ItemStack> lambdaLocal98 = var0 -> {
                     Item var2x = Items.TOTEM_OF_UNDYING;
                     ItemStack var1x = var0;
                     return var1x.isOf(var2x);
                  };
                  Stream var97 = var132;
                  Stream var133 = var97.filter(lambdaLocal98);
                  ToIntFunction<ItemStack> lambdaLocal100 = ItemStack::getCount;
                  Stream var99 = var133;
                  IntStream var101 = var99.mapToInt(lambdaLocal100);
                  int var123 = var101.sum();
                  PlayerScreenHandler var102 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler;
                  List var103 = var102.getInputSlots();
                  Stream var137 = var103.stream();
                  Predicate<Slot> lambdaLocal105 = this::m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM;
                  Stream var104 = var137;
                  var137 = var104.filter(lambdaLocal105);
                  ToIntFunction<Slot> lambdaLocal107 = var0 -> {
                     Slot var1x = var0;
                     ItemStack var2x = var1x.getStack();
                     return var2x.getCount();
                  };
                  Stream var106 = var137;
                  IntStream var108 = var106.mapToInt(lambdaLocal107);
                  var123 += var108.sum();
                  ClientPlayerEntity var109 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ItemStack var110 = ((LivingEntity)var109).getOffHandStack();
                  if (var110.getItem() == Items.TOTEM_OF_UNDYING) {
                     ClientPlayerEntity var111 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     ItemStack var112 = ((LivingEntity)var111).getOffHandStack();
                     var123 += var112.getCount();
                  }

                  MioType0042 var113 = this.m$$UHda892iyBOWEoPE0ahnRn1DBTK0G3JKoz2Ck8TkDd4ZgeAKzkkyww0ENGYi1Oo69PbragFFYc7PAcA1UoFs72SdEMilkQS4w;
                  Integer var114 = (Integer)var113.getValue();
                  boolean var5 = var123 <= var114;
                  MioType0042 var115 = this.m$$AOzbK3xJgiBxPvw5PqeLRKMne9eJ2c6IxwMCEyyG01k2n9PVyZuOUX29cW5EPfH7VUTOyr8UM1OP5ZzYhfNIxDkKakCmc5yW2;
                  Boolean var116 = (Boolean)var115.getValue();
                  if (!var116) {
                     var5 = true;
                  }

                  MioType0042 var117 = this.m$$E0z2RICahQfXa4OPxFH9mcaTKdc8tleUpiufPsU38btSefC4WkLH2ciOSdcaM9pwpOjyglDyx6l03HKZcMNpbPbtzBP2uZyzN;
                  Integer var118 = (Integer)var117.getValue();
                  if (var122 <= var118 && var5) {
                     String var139 = new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var122)
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$8());
                     int var121 = -724514048;
                     String var120 = var139;
                     AutoLogModule var119 = this;
                     var119.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB(var120, var121);
                  }

                  return;
               }

               return;
            }
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Slot var1) {
      Slot var2 = var1;
      ItemStack var10000 = var2.getStack();
      Item var4 = Items.TOTEM_OF_UNDYING;
      ItemStack var3 = var10000;
      return var3.isOf(var4);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      AutoLogModule var2 = this;
      if (var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         this.m$$x8GW1IVbuK0DZe8nN49FcG77qxmjf3tNJqyLKnz0PTpWtr3mnA9vpzN9FsePJ6HFDFotH0Gu7LPHC5HW9o3VdaVFWhSku36V8 = null;
      }

      if (this.m$$x8GW1IVbuK0DZe8nN49FcG77qxmjf3tNJqyLKnz0PTpWtr3mnA9vpzN9FsePJ6HFDFotH0Gu7LPHC5HW9o3VdaVFWhSku36V8 != null) {
         int var6 = -1642444778;
         long var4 = 1500L;
         MioType0557 var3 = this.m$$eEwGKsld1JJ3uWY42uhFbs8SjzJPulaX84RNaZxJPyhew0dc1VoSOwThNjqjSxufxXX5lPH39rL19oqVK1LW81l0jY0foztVw;
         if (var3.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var6)) {
            Runnable var7 = this.m$$x8GW1IVbuK0DZe8nN49FcG77qxmjf3tNJqyLKnz0PTpWtr3mnA9vpzN9FsePJ6HFDFotH0Gu7LPHC5HW9o3VdaVFWhSku36V8;
            var7.run();
            this.m$$x8GW1IVbuK0DZe8nN49FcG77qxmjf3tNJqyLKnz0PTpWtr3mnA9vpzN9FsePJ6HFDFotH0Gu7LPHC5HW9o3VdaVFWhSku36V8 = null;
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DisconnectS2CPacket) {
         this.m$$x8GW1IVbuK0DZe8nN49FcG77qxmjf3tNJqyLKnz0PTpWtr3mnA9vpzN9FsePJ6HFDFotH0Gu7LPHC5HW9o3VdaVFWhSku36V8 = null;
      }
   }

   private boolean m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7(int var1) {
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var10000 = ((PlayerEntity)var6).getInventory();
      int var8 = ((1645099883 + var1 >>> 15 | 1645099883 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      EquipmentSlot var7 = EquipmentSlot.CHEST;
      int var10 = var7.getOffsetEntitySlotId(var8);
      PlayerInventory var9 = var10000;
      ItemStack var2 = var9.getStack(var10);
      Item var12 = Items.ELYTRA;
      ItemStack var11 = var2;
      if (var11.isOf(var12)) {
         ItemStack var13 = var2;
         if (var13.isDamageable()) {
            ItemStack var14 = var2;
            float var30 = MioType1253.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var14);
            MioType0042 var15 = this.m$$oxRaIIJTUdKRVkdpgKgpZjtMZl2zHjXipDbIHX3TvsSrAbTDbF5JEuHANfWj7pm0i2ixFRhlDVmd2xbEFT3bVsOJ6nTWMzSJj;
            Integer var16 = (Integer)var15.getValue();
            boolean var3 = var30 > var16.intValue();
            if (var3) {
               return false;
            }

            MioType0042 var17 = this.m$$lNDKt6F3t61j501tnwwB3ghfVADja1hjhOuUqb3jEFwYIQeeJUGbOHPr1ydoH5l3b3UAzBMz9QteKPIsB4MjzUUFkAi2HXe3B;
            Boolean var18 = (Boolean)var17.getValue();
            if (var18) {
               ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var20 = ((PlayerEntity)var19).getInventory();
               DefaultedList var21 = var20.getMainStacks();
               Iterator var4 = ((AbstractList)var21).iterator();

               while (true) {
                  Iterator var22 = var4;
                  if (!var22.hasNext()) {
                     break;
                  }

                  Iterator var23 = var4;
                  ItemStack var5 = (ItemStack)var23.next();
                  Item var25 = Items.ELYTRA;
                  ItemStack var24 = var5;
                  if (var24.isOf(var25)) {
                     ItemStack var26 = var5;
                     if (!var26.isDamageable()) {
                        return false;
                     }

                     ItemStack var27 = var5;
                     float var31 = MioType1253.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var27);
                     MioType0042 var28 = this.m$$oxRaIIJTUdKRVkdpgKgpZjtMZl2zHjXipDbIHX3TvsSrAbTDbF5JEuHANfWj7pm0i2ixFRhlDVmd2xbEFT3bVsOJ6nTWMzSJj;
                     Integer var29 = (Integer)var28.getValue();
                     if (var31 > var29.intValue()) {
                        return false;
                     }
                  }
               }
            }

            return true;
         }
      }

      return false;
   }

   private void m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB(String var1, int var2) {
      MioType0042 var5 = this.m$$Rebahn5fckXPnlAsrt39Sg5IZe3YbHINyiFIv1dCOMEUELAgByz03HDYgIksDRnnFKAI2qvhEgRkoZDz1gj9Fsgnq8HXW1vwd;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         AutoLogModule var7 = this;
         var7.disable();
      }

      ClientPlayNetworkHandler var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
      ClientConnection var3 = var8.getConnection();
      if (var3 != null) {
         this.m$$lUvHCMHHylioryJ49hnh5sxdc1OLlCwRKfCNc7ZnlrGuuddeuW4i7CTnk4s9wO4RMsb4qYPCNFIrOU7uxOx4mfIbkun8Mhgzr = System.currentTimeMillis();
         MioType0042 var9 = this.m$$mbUkC9sMLqYJWHY06VXzNwED2jHhKcQ4b7zPrJ54pOXwGq7WBc499EYIvrwKe3ypKmtgO8rkPZy911KKOwhxpZeLSroTPoqLL;
         Boolean var10 = (Boolean)var9.getValue();
         if (!var10) {
            MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz.m$$uHljFKOjEUmhFDTus5zJdNFv9hzWmk7LSyDL4Ufp92Gy43PVtnUdO2cmtPuXVvLDifodoFKe7tqHCSZ8eLk9SCgsy2h3j8O87 = true;
            AutoReconnectModule var11 = (AutoReconnectModule)NativeBridge.module(AutoReconnectModule.class);
            var11.disable();
         }

         boolean var10000;
         label34: {
            MioType0042 var12 = ((IllegalDisconnectModule)NativeBridge.module(IllegalDisconnectModule.class)).m$$VmCC339Ltn5Yf8tCmHjDr0AVKbmQKqXTRxbXzmKtyEdLV1k6DsUGrOq48DAquFFKwgjdlvNMa8LDy9M8X8wBviZPuR0H5HmOF;
            Boolean var13 = (Boolean)var12.getValue();
            if (var13) {
               int var14 = ((583396903 + var2 >>> 5 | 583396903 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
               if (IllegalDisconnectModule.m$$uGvXGU6CZ6Ek7Yg2iDu0pxeGMqm5QOeuw2XD2vbFWMKlMlp7HLFtcLajLydQu0iO2WkAQy3npmeolbvd2ZCshIKyOvwXQ9VRo(var14)) {
                  var10000 = false;
                  break label34;
               }
            }

            var10000 = true;
         }

         boolean var4 = var10000;
         IllegalDisconnectModule var15 = (IllegalDisconnectModule)NativeBridge.module(IllegalDisconnectModule.class);
         if (var15.isToggled() && var4) {
            int var16 = (-2132554893 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
            IllegalDisconnectModule.m$$yp4Fve3U9kLF2YCrA9Jidg7UIiYrMxxAJ5oUqK6DiSvxLWENxvrbrHmpPen6BaOHWryElJeyQ5e2NAlK5jwxKPVkBzyl8kLjR(var16);
            if (this.m$$x8GW1IVbuK0DZe8nN49FcG77qxmjf3tNJqyLKnz0PTpWtr3mnA9vpzN9FsePJ6HFDFotH0Gu7LPHC5HW9o3VdaVFWhSku36V8 == null) {
               MioType0557 var25 = this.m$$eEwGKsld1JJ3uWY42uhFbs8SjzJPulaX84RNaZxJPyhew0dc1VoSOwThNjqjSxufxXX5lPH39rL19oqVK1LW81l0jY0foztVw;
               int var17 = ((1883320874 + (protectionSeed - var2) >>> 6 | 1883320874 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
               int var19 = Integer.reverseBytes(var17) ^ protectionSeed;
               MioType0557 var18 = var25;
               var18.reset(var19);
            }

            this.m$$x8GW1IVbuK0DZe8nN49FcG77qxmjf3tNJqyLKnz0PTpWtr3mnA9vpzN9FsePJ6HFDFotH0Gu7LPHC5HW9o3VdaVFWhSku36V8 = () -> {
               int var5x = -1132675757;
               String var4x = var1;
               AutoLogModule var3x = this;
               Text var7x = var3x.m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU(var4x, var5x);
               ClientConnection var6x = var3;
               var6x.disconnect(var7x);
            };
            return;
         }

         int var22 = (-912827260 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
         String var21 = var1;
         AutoLogModule var20 = this;
         Text var24 = var20.m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU(var21, var22);
         ClientConnection var23 = var3;
         var23.disconnect(var24);
      }
   }

   private Text m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU(String var1, int var2) {
      SimpleDateFormat var10000 = new SimpleDateFormat(recoveredText$9());
      Date var6 = new Date(this.m$$lUvHCMHHylioryJ49hnh5sxdc1OLlCwRKfCNc7ZnlrGuuddeuW4i7CTnk4s9wO4RMsb4qYPCNFIrOU7uxOx4mfIbkun8Mhgzr);
      SimpleDateFormat var5 = var10000;
      String var3 = var5.format(var6);
      MutableText var4 = Text.empty();
      String var7 = recoveredText$10();
      MutableText var10001 = Text.literal(var7);
      Formatting var9 = Formatting.GRAY;
      MutableText var8 = var10001;
      MutableText var11 = var8.formatted(var9);
      MutableText var10 = var4;
      var10.append((Text)var11);
      String var12 = var1;
      var10001 = Text.literal(var12);
      Formatting var14 = Formatting.RED;
      MutableText var13 = var10001;
      MutableText var16 = var13.formatted(var14);
      MutableText var15 = var4;
      var15.append((Text)var16);
      String var18 = recoveredText$11();
      MutableText var17 = var4;
      var17.append(var18);
      String var19 = new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$12());
      var10001 = Text.literal(var19);
      Formatting var21 = Formatting.GRAY;
      MutableText var20 = var10001;
      MutableText var23 = var20.formatted(var21);
      MutableText var22 = var4;
      var22.append((Text)var23);
      return var4;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "z\u00da\u00ed\u00beS8\u0083\u0080!\u00e6\u00dfG\u00ab\u0085\u008e",
         "F<\u00cfw\u0002\u00ba\u0001S\u0085S9\u00b0+A\u0001Ak\u00bd\u00cfY\u00b2\u00bd\u00f5\u000e\u0093\u00e4v\u0093",
         "\u008d%\u001e|",
         "\b+\u0006\u00c7z\u00aeg\u00c9Di\u00e5\u00a5\u00f1\u00fb\u0011BK\n\u00cb\u008c8n\u00ba^\u00c3\u00e8\u00fb\u00f47\u00dfp\u0017\u00b74\u00a2}H\u00f2\u0007i\u00e44\u00f6\fy2b\u00e8m\u00dd\u0005\u00c6\u0099\u00c5",
         ",\u000b\u0082\u00c3\u00ea.u\u00d9\u0004s\u00e0\u00fc\u00fb\u00a2\u00c2\u001f\u0082D\u0007)\u008a`\u00b11\u000f1\r\u0016#",
         "T\u00a2\u008d\u00f6\u000b\u0088I\r\u0082\u00e0\u0012\u00ba\u00d4\u00f5Z\u00baU\u0016=ns$\u008e",
         "\u00df\u0088\u00e6\u00a5jY\u00ef",
         "\u00f3~",
         "\u00e4\u00ee\u00d9\u00c0\u008f\u00ae\u001cw\\E",
         "\u0083\u00bd9\u00f213^,vCF\u00c4\u0090q\u0083eS\\\u0091\u00c5s\u00ea\u00c3\u009b\u00e2\u009a\u0004\u001e\u001b\u00f3\u001f\u00ea\u00cd\u009b\u0097",
         "\u00b0\u00cf\u00b4\b=e\u00ec\u008f?E\u00b6^-B\u00eeu&\u00e5\u00e7\u001eC\u0088\u00ee\u00b4\nu\u00d3\u00ebiU\u00b5\u0017\u00fd8[J\u00a6e+\u00e9\u00few\u00eb\"E\u00a3%",
         "\u00dei\u00a0\u0001\u0004",
         "\u00bcc\u0090\u009c\u00e9\u00cau\u00e9;\u0019\u00fc?\u00b6\u00b6Ll\u00d7\u00a9\u00b8\u0018\u0082>\u008a\u00f8\u0006{\u00a9$\u00a0&\u00fa\u008f\u00c9R",
         "\u00ac2\u0092\u00e4\u00e8\u00ca5E\u000e\u00f8\u00ac\u0097\u00d8\u00bd4\u008a\u00ef\u0013_\u00af\u00aa\n\u00e8\u00d2\u0089y\u00b2\u00c6\u001e\u0099U\u00df\u0013-6^\u00da\u0096U\u00e5\u00e0\u00d1\u00dap\u00f6\u008dU\u00e7\u00dc\u00b3\u00b9\n\u00a1-"
      };
      e = var0;
      String[] var1 = new String[14];
      f = var1;
      long[] var2 = new long[]{
         3292855298352351263L,
         -4680301319069157509L,
         -5887541746114319632L,
         -7298501988565686644L,
         1592903194568998250L,
         7921943919570048831L,
         -1966444958479295426L,
         -3342162826069283800L,
         -352187666037223956L,
         -2662288971013283735L,
         8049604334149742459L,
         1527575678806547153L,
         -8448616212495384524L,
         1711007907241881685L,
         137797037797365444L,
         598372682701422832L,
         -2597370578274669810L,
         1331810090839552813L,
         -4726546969681404424L,
         -8645910575520174963L,
         -2204227217163868755L,
         2096741520480725057L,
         -4673830219266842421L,
         -97823464291367217L,
         7803835495460961696L,
         -8745677524838783588L,
         4287706625739081234L,
         3578162358340496707L,
         8328534878018955974L,
         -9089769573726925036L,
         171287902148755164L,
         -6947375118051516629L,
         -6712881036254238704L,
         3310599545146150189L,
         757590072734406295L,
         4335869972730479120L,
         4513478975324419485L,
         8042275452474809659L,
         -5799962141406472231L,
         2500690784552980334L,
         4450085205109102786L,
         -680208907796870985L,
         4644852991186721380L,
         3129328229306855793L,
         3545453561820026980L,
         -7383496388486326247L,
         162652609443929046L,
         -7367624557532594888L,
         -6033897775423311226L,
         -2243167464186115466L,
         6837241559988189871L,
         3960401293335409183L,
         3627496802257264679L,
         -1340800742856929385L
      };
      g = var2;
      Integer[] var3 = new Integer[54];
      h = var3;
      long[] var4 = new long[]{
         8308587308443423620L,
         -2414681266972534031L,
         8575839776409918924L,
         9158357763970161707L,
         1089400002709620399L,
         3845690744266119828L,
         1443899463296423546L,
         9057421761581904600L,
         1221230029774483531L,
         2990727386519792975L,
         6432647978785963062L
      };
      i = var4;
      Long[] var5 = new Long[11];
      j = var5;
      Object[] var6 = new Object[]{
         "85Ls:u6<\u000b{=n{=F:\u0016Y\"\u0015\u0007r\u0018,\u001a='-?]:43x\u001d\"c\u0017\u0006u*K'g\u0015jft7#\nH\u001a_\u001b6\u0004Y\u0011U\u0017g\u0017t\u0011U\r\u0014\u0005t2I&16Y\u0012M\u0010'\u000b&\u001eS\u00042\t_\u0019-g7\nHeC!\u0000(r4|a\u0005US\u001f\u007f\u0001i'S\u0012",
         "B\u0011PF\u0017\u0006I\u001eA\tv\bB\u0015ES",
         void.class,
         "h+c\u000e5;h+tR94r`tL9!u\u0011&\u0017ak",
         "Wb`%_\u001eWbwyS\u0011M)wgS\u0004JX%<\u000bE",
         boolean.class,
         "CJ@\u0001AmHEQN&o]NQ\u0005\u001d",
         int.class,
         "yy2/'\u0007gq(`@\u0006vj%:f\u0000",
         "4ggfJ.?hv)76,o\u007f`",
         ".E\u000eL\u0015#.E\u0019\u0010\u0019,4\u000e\u0019\u000e\u001993\u007fMVN",
         "1U@').1UW{%!+\u001eWe%4,o\u0006:|",
         "mgQI/&fh@\u0006G&hgS",
         float.class,
         "9w\u000f\"\u001e|9w\u0018~\u0012s#<\u0018`\u0012f$MH=C",
         "r$\u0006\fHc|-A\u0004Ox1,\fEx:Fxk&\u0017:}\u0015\u0019#\u0017?y,b\u0004LaW\u0012X\rkFT G\t\u0018Ts&IUkA/0b.C`o3C7sGr\u001bX\u0015N]V\u0015\\)Cmi\u000by3[on6m2H\\|\u0015`3w<uuk4\u0014?j\u0002\u001b\u001bYN*um\u001b`",
         "Z2\u0014T[?T;S\\\\$\u0019:\u001e\u001d`)v\u0012\t\u0001p\u001fE\u001etjB?\u000e>kLB&Z\u0003{L\u0003(}2Ncz9r5HUH$@nYWH${\u0002l\u000e`7]:n^z D\u0002nq\u00036a\u0006\rHA1T&[~yi[;P\u007f|#g\u001f\rX\u0002\tyeW\rs8S2x|s",
         "gV`|d%i_'tc>$^j5@(Sv\u0017!t.i\u0006vw?/zK#&;xd\u0007\u001d(h=l_\u0003S=\u001cR\\8ZO\u007fm\u0006|cj\u000feJ\u001ch?,ei-Bn;<w?|G2~|\u001drF\u001eoC~En}a\u00064Tc\u000e9\u0007&AE#CA\u001bvB&IX\u0005|C",
         "HT'>=\u0019V\\=q_\u0005QA",
         "\u0006V\u0003N`\u007f\u0006V\u0014\u0012lp\u001c\u001d\u0014\fle\u001blFV;'",
         "\r+x\\`\u0002\r+o\u0000l\r\u0017`o\u001el\u0018\u0010\u0011>A:Z",
         double.class,
         "j]-o{\u0015j]:3w\u001ap\u0016:-w\u000fwgku%",
         "O$\u0012Fw&A-UNp=\f,\u0018\u000f.\u001el\u001bHq-(g+\u0005\\-p\u0010sT@R3H1heH&\u0011\u0004tlV9P&Oem [\fpHw\u0004x1W^D'\u001a)\fX*!f-\u000ez\u007f\u001cV\u0015z\u001f_\"m\"X[X{x\u0012dnF\u0019k\u0019\u0005mW\u0002my\nLo1O.[bz",
         "up%\u0012>\u0010kx?]c\u0011mt2\u001e>6kc6\u0012}",
         "(\u001dVmlx6\u0015L\"$x,\u001fTe-cl(OE,y\u0004\tNo6d-\u0012",
         "*\u0013\u0015\u001cV24\u001b\u000fS\u000b32\u0017\u0002\u0010V\u000e.\u00060\t\n\"!\u001f",
         "W>Jg_qY7\roXj\u00146@.\u0003-J63Ns)@h\u0007h~v\u000b\nSS][p(\u0001dt\u007f\u000b\u001a\u0010b\u0002(On(>Ut\\h\u0006LCwY5\u0011Ey}y\u001d#g[VN#\u001dG\u0003n_#\tknX`\u001f-=qoB\u0018 ~@ls\u001d.>aO\f?QN\u0002&y87~\u0003",
         "d\u0015=MJ\u0011j\u001czEM\n'\u001d7\u0004`2]6b\u0014\u001b)k:{U\u0010\u001dA Qp{8x6j\u0012Q(>\u0000tkiOo%kwm\u0012pA~Lw+X3TlO'S\b'CPNo\tjvG5_&gS\u00109p\u0005Ujj\t\u007f\u0014xpt\rG:wDP7E\u0011g\u0013{\u0012l%k\u0010\u0012",
         "\rFiP@\u0018\rF~\fL\u0017\u0017\r~\u0012L\u0002\u0010|,M\u001dH",
         ",[$O\nj,[3\u0013\u0006e6\u00103\r\u0006p1aaWR4",
         "I\u0010EM\u000eWI\u0010R\u0011\u0002XS[R\u000f\u0002MT*\u0003VU\u000f",
         "<oAQ\u001b\r7`P\u001ew\u000e9bRQ[",
         "&\rw\t>\u001e&\r`U2\u0011<F`K2\u0004;75\u0014k",
         "\u000eQFlC\u0003\u0005^W#$\u001b\u0001BQo\u0001\n",
         "YH4*~gRG%e\u0013gRZ1",
         "pP:`/QnX /gQtR8hnJ4a>deMyP8d",
         "\u0001l\r\u000f$A\u001fd\u0017@lA\u0005n\u000f\u0007eZEN\u0014\u0000yA\u0006h\t",
         "?\u000eWS\u0006i1\u0007\u0010[\u0001r|\u0006]\u001a\u0000Bd%KH?o\u001dY)Y$S(\u0006\u001aq\u001cP6\t#\u000e*>0-,\r>Rj;>_\u0004k(\u00021g+M\u001c\u001a6\u000b+M\u001c\u0011NZ\u000b1cY;kWb\u001e/\u0016_\u0015Q\u0014\"\u0015\u0007\u001f7(\u001e\u0013Z=I\u001e\u0011;h\u001bn\u001f\fLd+Rk\u0018*K9",
         "Qc?n\n%_jxf\r>\u0012k5'6\u0013\fgtU\u000b&y^[s(-RjUK,(qJUM3/e4Xv\"\u0000xWW@\u0012(Fh'{'(\u00053K;\n?okg:\u0011-UnT45\u0000m2Z1P\u0004YhgG5\u0012zqaA\b\u007f\u0005LkF[\t^o'fS)VI#o)",
         "MI3Z]u8i8UL:Yg3^H`-",
         "CJpQ2VHEa\u001eXU\\IjU",
         long.class,
         "\u001e\u0012\u001f[1\u0017\u001e\u0012\b\u0007=\u0018\u0004Y\b\u0019=\r\u0003(ZBnM",
         "\u001eH|g\u0013E\u0010A;o\u0014^]@v.\u000fMEE%]\u0019yKF786r5a\bN,E\u0016X\u0019>\u001df\u0000\u001c\u0006n\fb&T\u001b[\u0003`'@$P\r[\u001fj:E\t@\u001dH\u001cd\u001d@\tW\u0016g\u0014b5a\u0016P<^Bk${\u0012\\+d9g\u0016~\u001aF\u001fO,h\u001au\u0000:\u0011\u00139\u001d\u0015a3",
         "T3[\t\u0015}T3LU\u0019rNxLK\u0019gI\t\u001e\u0015A#",
         "r.h^)6r.\u007f\u0002%9he\u007f\u001c%,o\u0014-Ctk",
         "\u0015\u0010tBgx\u001b\u00193J`cV\u0018~\u000bg]K\u001e?fDG>8\tX_NK\u001b\u0012Ajr-\u001b<D|UH\u0019#a?o\u0013$\u0019UH%K\u0016\u001e@| /#;Ulr\u001c\r\u000fK^%\u001eE\u0010l@Q\u0002C\u0018F{A\u001d'\u001cet%=8\u000bz?'5\u0010\t\\=V)\u0003(GZ \u0010E(ZV",
         "_\u0013?\u0011oM_\u0013(McBEX(ScWB)z\b1\u0011",
         "F\u0014\u0011&\f'H\u001dV.\u000b<\u0005\u001c\u001bo\u0016'|\u0010H.\u0006p\u001a\u0019I\u001c3\u007fE!k?\u0010\tiA[2\u0012\u0004\u0013\u0003L=\t-B9\u000e;\f{g3h),&\u001aHYxT\u0002B\u0002o\n2$x\be8\u0015\u001aE\u0013r,\b)r@\fs=\u007f\u001d?yz=yr\u0000j\u0007\u001f:C<J?\u0010\u001c\u001f\u0013\r-]",
         ")RAi\r])RV5\u0001R3\u0019V+\u0001G4h\u0007rY\u0002",
         "i\u00193;\"Jg\u0010t3%Q*\u00119r\u0012Q@\u0004+:\u001f\u0014G\bh\u0013\u0011\u0010w/[\u0014\nOS\u0012x?\u0001I|&[\u0011\u001al}\u0005Of{_}\fN1\u001chg*e:/}TJk\u0010\u0011PT9*?\u001fc2\r*;(wP6%\u001c|\u001ch\u0014S=\u0004\u0010HJ^9\u0001m1\u0010P\"-Ka1V\u001e-",
         "\u0014&kdB1\u0014&|8N>\u000em|&N+\t\u001c-\u007f\u001cm",
         "|\u00061s@zw\t <=oe\u0013\"\u007f",
         "aV\u001f)Vno_X!Qu\"^\u0015`~Q?\u0002s\u0002Wc^\u000b\u007f\u0001\u000fbbdH,Q2y\nE\bhb@_S\u0016[m9[zrEOb_U<\u000bUO\\S6\n7G\\I QjD~\u007f\u0016Qt4\u0006@#u4ox\u0006\u0014\n1}`\u0006\u000e|q4r^\u0005mrTG\\\u0007Z5;_\t\u0012g",
         "\u001c\u0019g?-\u0000\u0012\u0010 7*\u001b_\u0011mv\u000e7<;\u001b\u0016\u0010\"\u00105-\u0005p\u0018\u0007(<\b\u001e\u001cE-,\u0005|>%\u001b\u0003%\u000f\u001a\u0013\f>c\u001c\u0019\u0012\u000f>\u000bv,\u0019N\u000f\u00142.\u0017\u0004\u000e\u00137\t0\u000b\u007fd\u0006-(5= wW\u00056\u0010;%&:)\u001c\u0016\u0006 5%\b<\u0011\u0005;\u0018>\u0007r,5N{\"\n",
         "g}7njGg} 2fH}6 ,f]zGus3",
         "7\n.\u001b+U7\n9G'Z-A9Y'O*0o\u0007s\f",
         "\u0005{ U!,\u0005{7\t-#\u001f07\u0017-6\u0018AeIx",
         "D|^3Q1Ke\\|,,CmD7;$Zxn=\r(Oi",
         "T6T&voJ>Ni\u001c{J2",
         "w\u0016n%:e|\u0019\u007fjF|s\u0019y&xl",
         "\"\u0018F}>}zM\\a_qx\txw;msu\u001b'%+ D\u0019'%}\u001e",
         "j[\"h~I2\u0005cy\"+8\u001e!qvM/?:nvn2\u0007?j`+/\b74pOn\u00020q\u001b",
         "\u0002$2[(7\u000e21\u0004L5R34?uo\u000699\u0006s-\\:H",
         "\u00152s|\"xTdqbR&Brpt>\u0014\u0010?.(RxHeso;!W|h\u0013",
         "_\u0005o97\u0016\r\u001b36\\\n\b\u0003,?\u001b\u001aa^mk&\u0005XX/1%t_\u0005o97\u0016\r\u001b36\\",
         "vRfMKP/\u000fn\u0002sW IF\u0013\u000fM\u001aRB\u0016\u0014_:51K\t\rx\u00043K\t[F\u0004b\u0013\u0018Q4\u000ef\u0019O6",
         "\u0005\u0018l=oL^\u001fi5e=F[f\f$AFEf`z^BF\u0000",
         "S`U_S\u0007ItY:y OJh[@\u000bT&c\u0007\u0012\u001awD}\u0005r=P\u007fB_\u0013Yw|KK\u0013=w!Ysp\u0015iK\u0004Er-zrRGO&\tq\u0005tF*PTCvQ=XFebP;g*s~N$\byCHEXt|djm\n\u000eJbz@.pk\u0000z[\u0004{[9F@\b\bp]\u0007J\u000fM\u001b\u0004\u0003Q_\t*\u0006\u0003Q\t7",
         "c\u0012)lDsq\u001b,v'y&^\fa@br9 <lbsN\u0018KgNS\u0018\u0016QVfa,h^H{6.o7ZEF\u0015\u0015C\\ShK 2uxpJ\u001cC\u0018pG67sGuGH,Vn$51icdQI8*g\u001b%u\u001d(7gpi\u0019mGAG:N\u000bIde:\u000eh\f\u0019~4\u00199nK`h\u0016R1\u001ef1Lc3\u001efgrikL\u007fv\u001b0tUd\n",
         "E</\u000e.SE.'IN\u000e\u0018r\fJ\u0010P]>-\u000fwV[9%P\u0001*N=\u0000B\u001c\u000fh\u001c#~\u0010\bl4#l\u007f\u0013F/ b\u0014R\f \u0003M~Q]\u001a+p\u0017\u0000\fc{]\t/m\u001d(v22]\u0004\u000bL\u007f3\u007ff u4,W==X(&l4\n\b6%F;\u001bV/RF\u000f\r2<R\b?(H#\u0010\b:A",
         "^A\u007fnVJZ\r~:.E\rL\u007fmBw[\u000b\"5\u0017 \u000e^}j\u0015P\\\tc2.",
         "wf-W\u0017tj%1X&xf49PZ~`Y~^\\}~=rH_\"\u001a",
         "\u000e_z9\u001dWX\u0018vbA2M\b16X2\n\\0`\u001a\u0003\b\\06$\u000bK\u001f)=HUT\u001b*[",
         "F\u001e=(\"D\u0016_%%\u007ft\u001aH?8$\u0018(\u001f|frO\u007f\u001b!f(\u001f\u001dI?:'tF\u001e=(\"D\u0016_%%\u007ft",
         "ztU:C8{nBk97skGlU\u0005\",\u001b4\u0002R',Y{XbwmAv\u0005R",
         "cg\\\u001br\u0012paO\u0001\u0019\u0001s0O\ne\u0007u]\b\u0004c\u0004k9\u0004\u0012`[\u000f",
         "\r^\u000f<d'\t\u0012\u000eh\u001c(^S\u000f?p\u001a\t\u001eR` M\bH\u0004;`$QW\u001d \u001c",
         "E@FAZY\u0013\u0007J\u001a\u0006<\u0019VZJ#GG'+B-u\u000e1\t^\u0001\f9\u001b\t\u007f3F7\u0005(_\u0007X\u001bK;a:F9\u001dH\u0012\\}\u0019'\u0011A$\u0007'\"+^\u0007\u0003-\u001e\u000bC\u0011s\u0004GFgYC5\u0006\rY#w3F-[\u001cr\u0004\u0014\u001cF\u0001r>>5o?^2K\n{S_\u000e+,\u0013c@\u0017\u0016IH\u0007\u0001\u001d\u0011\f#^\u0005\u0006AH\u0012\\\u0005\u0006\u0017v\u0018\u0004W\u001f\u0006\u001fA\u001bN\u0004z",
         "z{JH\\Gj9\u0003_.Ix:/NJ[xFH\u001b\u0017\\d\u007fNYM_\u0015",
         "\u0019w9B|2Ms3R\u001e.\u001fq\u0005K_-\n\t9Pf2\u000e9bQw)vh!\u001c|0\ny?NxK",
         "n\u0015SZZ#,\u0004\u0016\u0004<+0F]\u001d\u0000\u0000b\u0007\u00178\r-X$\u00164w4U[n\u0004P!#7m\u0004m4Y\u001a\\,~s{7U&\u0002\u0002}1R\u0015x\u0011Q,\\\u001bF$f*I\u001dd#zTf\f{\u000eC\u0010](X\fq\u001buXQtZ#H&\u0001,c\u001ao=b-V\u0018]\u0001\f-X\bve\u0001wfQ\u0012T\u0003wf\u0007,\\@4\u007f\f@\u0002_0|j",
         "pZJEVyq_SB\u001d\u0012,\u000fR\\A~\u001e[\u0016\u0003\u001a-I\u0006MN\u0017h#\u0007WYF\u0012p\u001eT_@~.\u0001P\\&",
         "@}B<SoX)I0cq\u0006a` -dq3b-#+h6@<^yC'Q\t\u001dkP|Eh\u000fnJ#@\u0011!uM\tq\u000e\u001adH\u000bd\u0001\tJLus\b\u0004mI\u0000V\f\u0005V\u0016\u0006j\u001e\rtz-`/\u001a+T\u001dD<)EP\u0016Rl\u0000eWqd,*{\u0012+y?\u0019ng'eP]v\u0014&S2\u000fhH)8mZn\u0011s\toZnGM\\3\u0011%P'])\u0006t*",
         "De+vP\f\u001d8#9h\u0004\u0010e(56\u0003\u0010\u007f,IY\u0004\u0015i&;S\u0000\u001f>A",
         "G=at\u001f\u001c\u00112%4eGF,=+\tu\u0016lf|e\u001f\u0012*frT\u001d\u0012*0L_\u001eH?-w\u001eHJ!]",
         "@snr@*\u0002b+,&\"\u001e l\u0002X\u0017}Q/\u0006ty\u007fo.\u001cI}S@lu^7_CT4CzkK|0Y}b@+3L\tmIR)c#J3Q\th;YHx/b6^UluG\u0000\bSr\u0004\u007f6\tji(K Vfo!\u001c\u0015ywq\fe6urn\u001d\u007fvlVvM\u001b~H7/|\u0019~Ha\u0011vA,Qpx/^5J\f",
         "\u0012\rOV^h\u0019\u0018DD%=DF\bK\u001b8\u00175\u001e\u007f\u0015;\u0005P1tk\u001c:&+CH%+V\u001a`^a4\u0006\u000bdx))3\u0004fy=\u00168\n]A\u0017\b-\u000eFC5.\f\u001aFW*$\u000f\u0013dk\u001c$8;X\u001c\u0016\u0016\u0013\u0015Zu\u0019\u000b\u000f\u0011xD;-'+nD\b2R\u0016\u0015g`'\t4$\u0018a\u0012QK\u0015\u001aa\u0012\u0007u\u0015K9\u0003\r\u0007\u001fO3Tj",
         "\f\u001b(\u000fVp\t\u001a8R/t\u0004\u0018\"TCFPT~\u000e\u0011\u0011\u0005^+KDc\u0016X8Q/",
         "v2Dj|Oz$G5\u0018K\".xchWKnYe{W\"7F|`+",
         "\u007f\"\f\u000f['{n\r[#(,/\f\fO\u001a|cQ[#3&3\u001d\u000eY<<*\u0015kN):?\u0002\u0017Drxkl",
         "\u0019z4O\u00001\u0003n8*\u001e)\u0018\\%u>/AY\u0012v!\u0011\u0014f\u0015D$\u0003\u0000o!v4\u000e!`\u0004X!;:[\u0000i k2diF\u001b\u001f\u0017x\u0006H\u0018m\u001a:\u0019u'j:>\u0012w\u001b6Ej\u001eD(\t\u0011=\u0000\u0017\u0003\u0018\u0003\u007f*\u0013D\u001c\u0016E\u0015N7(\u0000^*F\u0012\u0013&O\u0015P\u0002)\u0019sX\u0013Dk\u0007pa\u0015\u00061\u0004\u0001aV\u00021\u001bm?I\u00062}",
         "^KTM2%\fU\bBY)\u0007S\u000fO%;\rEj]e#\u0000T\u000bEex])TDg,\u000bK\u0006Z;#`",
         "2\u0015\u0011H\u001e#'\u0010\u0006O\u007f&.\u001c\u0002z\u001e>2&\n|\u0018?#\u001e\u00000\u0003)%E\u0006TB#\"\u0000m]\u001b9%\u0014\u0011W@{qz",
         "\u0017)J\u0014d\u001aC-@\u0004\u0006\r\u00193V\u0017|c\u0000=\u0014\b8\f\u0017kG\u0014\u0006\f\u00067D\u0018\u007fX\u0002=Tz",
         "!;('\u0000[<x4(1M0~+ T6#z&'SOw~,71",
         "Lhxp\u001byH$y$cv\u001fexs\u000fDL!'%c)NzwdXh\u0018xi\u0014",
         "f,\tQ@\ri6\u0010Y%\u0012u7\tGI 'pP\u0010\u0014wv%\u000b@\u001e\u0007$r\u0015\u0018%",
         "9L\\*ad?\u001bQ9b\u0018l\u0014X2v|mu\u001a'f{f\u0019D8bx\u0000",
         "\u0015\u0011A$10TGC:AnBQB,-\\\u0010\u001c\u001azA0\u0017]N,\"fIP\u001fK",
         "\u0018$\u00131<4Z>\u001a8D7Itv\u001f\u001597eL\u0003\"3\u0005;C?%/+\ts:\b(96\u001629h)\u0013s#\b4\u001d1R \r\u0019\n\u001dSd%.\u0018\n\u0012\"}-\u000e\n\u001b\u0000!\u0017.\thg\u001f.Z%K\u0000.?\"\u0003[\u0006\u0014\u000b?=l4'\u0000\u001e\u001dM\u00068\t\u000b&Q`{\u0014/9o_*<\u00078\u0011/xk\u0019`*<<m\u0007=S/(5\u001bX\u001b1%9\u0002*\u00115/ne",
         "g=\u001a\b>2f'\rYD=n\"\b^(\u000f?eT\u0006|X=<VR/:o\"\n]Da8 \u0018Xt1y8\u0015\u0005D",
         "\u0019W,\u0014Ge\u001d\u001b-@?jJZ,\u0017SX\u001a\u0016vA?0X\u001e2K\u00025\u001cM2p",
         "m@rwoq,\u0016pi\u001f/:\u0000q\u007fs\u001dhM-'\u001fwn\u0006*&.un\u0006|\u0018",
         "lmjB\tLj:gQ\n04/IT\u001b_19y3OW>7iZ\u0016H',\u0015",
         "\u0019\u0005)bE\u0003\u0010\\p&:Z\u001dIs9VhI\b-o:\u0004\u0017^p\"S]\bGk^",
         "pt4Xl]h ?T\\C6hrm0]g/'\b<@_{\b]9LB\rpW2tv\u0019ri2|t\u0001\u0005~\u001b@T;\u0017v:\u001b`\u001e$u\u0015EWts\u000e,|V<%QdHA>)\u007f\u0005h ' jdMC)\u0014m\u0005j\"\u0018)p$O#*\u001fed\u001c^\u00066O\u0013\u0018D\tq4a\u001f`\u007fp\u0005c\u001f`)N\u000f;My8'V$TbD",
         "3\u001a{=\u0015\u0010eEzjr\u00195_]2\t\u00172GnSOO\"\u0018=bMO\"N\u0003?H\u001f Hq,N\f:#",
         "[AHO\u0000\u0017\rN\f\u000fzLZP\u0014\u0010\u0016~\t\u0013ILA)Z\u0013\u001a\u0019KDGP\u0006\u0016z",
         "\u0017\u0010:xC,\u0012TixxtE\u0013ba\u0014F\u0011W;:x|L\u0014nh\u0004v\u0017V:\u0006Gn\u0010\u00119;B*C\u0011\u0002",
         "u=m3\u0012rmif?\"l3!U\u0007FyopP9\u001dQBPS$\u001eeUIj\u001fIMvdH\u0002Cx\u007fbv\u0005YC!WIoE[dQ|=ZfSfO\u001det!Q&\u001e\\I%Kx!Nq\"3s8}6a`n\u0006PRpl(=`4\\\\U\u001daMVpfozr$O]_\u001ck!f|=Nu}i\u0017b\u001bs$3&`\u001bsr\r.#Xjyap<\\i\u001f",
         "[Ib,c;_\u0005cx\u001b4\bDb/w\u0006^\u0001?t+Q\tU>pao_Zz0\u001b",
         "\tL\u00019p2\n\u001fV\"=M^\u0016C.%10H\u0004,) V\u0014C'3.0O[u'&R\u001dE)(M",
         "\b-\u0015b5v\u0018iWfUz[{`\u00125]\u00185o6o\u007f&g|c6M\u0013\u0010G\"iyMkN\u001e\u0019X-\bi\u0004)SG\u001a\u0019e6&G0j\u00192\\\u000box2*p\bo\u007f=\u0012e3\u001c\u0018#\u001f~I2Ie+[/)C;/D;jH\u00009ZF3w\u0000\u0015C-\fa\u0002\u0012[1<aYo#\u00148Ub.u\u0016&%h;~\u001c0Wb?tKW",
         "#'/{~%{r5g\u001f2r4\"bd%U;3udH\"s5#!y s5u\u001fu&0t&.w&0\"\u0018",
         "7q\u0002\u0002K )~\u0006\b&38f=\u0001C1U$\u0019VM77v\u0007\nB\\",
         "\bL)]\u0012WX\r1POgT\u001a+M\u0014\u000bfMh\u0013B]1NkM\u0002\u001a[\u0015hO\u0017\b1NlS\u0003\u0006\u0001\u001e-K\u000e[1",
         ",/;!\u0014T(%:#(Hby7>\u0010h\u0004\u001c1\u001bQ}\u0003\u0011\n,o\u0012\n/*=\u0010r\u0014*d,K\u0015w\u001b\u000ezfW''\b|s]\u0005\u000b\u001e\tvqu,:*\u0011w\u0005\n'>HL1\nm\u001aG\u0014\u0010\u00113,n\u0013'*).\u0019r\u0017)$!O| .+\nx\u0011\u001e.;\u000fO\u0013\u0012,3CKUq70:XA)+U~\u0011Wukd|\u0011W#Un$CN2<7;ZUN",
         "\u0019.E\u001b\u0014\u001cD&\u0006RvC\u0010;WM\u001aq@{\b\u0015vB\u001e5\u0006P\u001cC\u0004\"W*",
         "*\u001e+<\u0014V!Y7x+H7\u001f.$Gze]q|+\u0017f\u0000!3\u0010V0\u0002?C",
         "xI2\u0006|\u0016fF6\f\u0011\u000f6\u000e:7{\u0014ZF92x4Hps\u001cTSTy7\u000b`\b{d\r!K\u0006\"Y4P)\u0010gEu*PP!E\u0019*{WYP9/k\bky\f\u001c*Wpz\"\u0001U3eF3\bn(G\\:-R\u0014Q^\u0013\u0014xWzH\u00043M\u001b]n57+RD^\u0011l\u007f\u0004xBp\u001c-Sf\u001aKQ(\u0010!\u001czS(\u0010w\"&\bj\u0006t^,S(R\u001a",
         "\u00150f\u001d\u0013}\u001ctd\u000f\"|\u0017h\u007f\u0000Kp.f\u007f\u0010O\u0016Khp\u000e^\u007f\u0012wi\u0015\"",
         "Z\u001d&\u007f<$[\u00071.F!S\u0002\u000f2</X\u0011Tp$pU\u00156\":,Z~",
         "\\Q(\u007fnfOW;e\u0005{]\u0017\u000ff\u007foLkx;<nAR~yfm0",
         "g)'[\u0007yb(7\u0006~}o*-\u0000\u0012O;ft^D\u0018d-w\u0006\u0006c9&\"\u000e~",
         "}\u0019%\u00161+x\u00185KH/u\u001a/M$\u001d(]~\u0012H-\u007f[\"\u0012x+`\u001a#*w5 \u0018t\u0017rqs\u0018OR\"tjX Et'vf#\u0010!2s\u00140\u00162(\u0018",
         "97\u000ei\u001eF#8\\exJ+%Uh\u0014x}c\u000e5@/{`O4F\u001ey`Obx\u0012\u007f#\u000e1I\u0010\u007f#X\u000f",
         "'U!\t!lz^t\u0001Yy&TV\u00012wAW'Qcsp\u0014$Y8\u0017xRa\u000b?{&Me\bY",
         "DFxEP UX*A+'X[H\u001a\u0012&\u001e\u0000y\u0018\u0012&H>",
         "+@)hDM*\u0016z( \u0016~\u0003WOP\u001fhagk\u001c\u0003/PLWj\u0001)`Kwx00jLY\u0010\"9\u0017%RN\u0017\u0014\u001f%rk\f\u0011Uu@L+\u0015wHXC7iK(ozL(fwU[5(\u0016KVP\u001a2ji*\u00108\u0015nP*i\"\u0000\u0012+B[06\u0012|yj\u001d\r\u0017Q\u0012\u001b\u00149Li{B\u000b W\u0015",
         "H\u007f\u001e(uzL3\u001f|\ru\u001br\u001e+aGK0O}7\u0010Mi\u0015/qy\u0014v\f4\r",
         "n\u001d\u000f\rU:/K\r\u0013%d9]\f\u0005IVo\u0018Q]\u0019\u0001o\u0019\u001c\u000eBb9G\u0011_%:3J\u000f\u001eLc,S\u0014b",
         "\u001a\u001eeo5\u001c\u001eRd;M\u0013I\u0013el!!\u001eT>2}vI\u000b~g#\nCP<3M",
         "\u0016rG\u0016\"\u0005\u0005tT\fI\f\u00062C\u0007,w\u00156N\u0000+\u000eA2D\u0010I",
         "\u0006H\n\u0002e\u0018\u0015N\u0019\u0018\u000e\u000b\u0011?\u0006\u0002r\u001bjI\u0004\u0011m\u0016\u0003\u0010\u001b\bvj",
         "iP{ZO.m\u001cz\u000e7!:]{Y[\u0013h\u001a!\u00037\u007f0JxB^&/Sc>",
         "\u0016\u001f&\u0017\u001dyUJ-\u000bY\u0003JI0\u0011\u0004ox\u0018|KR=/\u001dt\u0015\u001asD\u001cq\f\u001d8/",
         "\u0002sXRmcOmW\u001c\u00038\u0013q\\Eo\n@4\u0002\u00183]\u00127UZh/\u00011F@\u0003",
         "DJ?_E~\u0014\u000b'R\u0018N\u0018\u001c=OC\"*Hy\u001f\u0019t}\u0015\"]\u00154\u0017\u00148JDNDJ?_E~\u0014\u000b'R\u0018N"
      };
      m = var6;
      String[] var7 = new String[140];
      var7[2] = "java/lang/Void";
      var7[5] = "java/lang/Boolean";
      var7[7] = "java/lang/Integer";
      var7[13] = "java/lang/Float";
      var7[21] = "java/lang/Double";
      var7[42] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoLog";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Logs you out so you don't have to fight anyone.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "%d.0";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Your elytra durability is too low!";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "You are below Y level \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "You are close to %s waypoint!";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "\u0001 has entered your render distance!";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "You are at risk of getting blown up by a TNT minecart!";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "Your health is too low! (\u0001).";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "HH:mm";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "[AutoLog] ";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "\n\n";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "Logged out at \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "You are at risk of getting blown up by an end crystal!";
   }

   public static class VisibilityRule01 implements Predicate {
      private AutoLogModule m$$bFxb7KcL7Y5mDnuBZPy999R6CjE1en5LJUXl9elqgO7GDcxfe8ZTwV0hHNntQunuSbtpTEgK6zIp3pQrmvsC3JIDf935EJM17;

      public VisibilityRule01(AutoLogModule var1) {
         this.m$$bFxb7KcL7Y5mDnuBZPy999R6CjE1en5LJUXl9elqgO7GDcxfe8ZTwV0hHNntQunuSbtpTEgK6zIp3pQrmvsC3JIDf935EJM17 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$bFxb7KcL7Y5mDnuBZPy999R6CjE1en5LJUXl9elqgO7GDcxfe8ZTwV0hHNntQunuSbtpTEgK6zIp3pQrmvsC3JIDf935EJM17.m$$AOzbK3xJgiBxPvw5PqeLRKMne9eJ2c6IxwMCEyyG01k2n9PVyZuOUX29cW5EPfH7VUTOyr8UM1OP5ZzYhfNIxDkKakCmc5yW2;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
