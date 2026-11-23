package me.mioclient;

import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.CollisionView;

public class SpeedModule extends Module {
   private static ObstaclePasserModule m$$cmoJUiF3zya33PisGxadlbQKlqEAmRAk9MuxSQ0VPkPrkIoRR5TMQfctKXwSEBcu4zdUwkgc5l8iFJSkIbFG8FsmkY9xbjZ06;
   public MioType0042 m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
   public MioType0042 m$$jV714ye1Fr0qepd9326DVneVwHtQVL4gi40ypHjNEArZbTTWj7DIg9qzrl2nJJxPX0NsZ6afJMibpfvScCgC92zSqQNU7CN75;
   public MioType0042 m$$mhEiBdLt3XQnwmbp1EfwMGkrPz6EmpUT1F4EzyC5KHmICpyozNl5Q6qPkpvW9GjuZzaflxTtBcgHQNgO5tkpDHfo0JzC1AK3N;
   public MioType0042 m$$fJeacVwTZuKGwdi7qA8R1FMGtOT0N1AULGzQM8i33wSsG3CWXksWT3JDnnlpoMURQ1BkNLNnB9DsFA9KeOakvfK2mk2yR31Mi;
   public MioType0042 m$$k9o5Nj0TIKNEndAxWwAlQkFYhrGUr5twEDnW9swzE90oKUCOD9w8Zrr0OdpNpfVoxGsXRLdgGlLqdgUjwjLonM9u8OHRlCCE6;
   public MioType0042 m$$5SFFXHw4BtdUDvpvfkVI1r8hI2f9LXV8tgi1KVjUV5yApAxqao46oafLiQgaPVGqgrJX5ppEZllMqzHtOrASYXMJySWzRJbyy;
   private boolean m$$W5NxwPQV5ZyRmEwqkk3j1NxD1568HoZ5lqeNQE2QiM4sZV6lJnr3lbfNGQy1RP7JYqxDx0Wo8NtsiwjmAZFpPdUk5RsWW09wo;
   public final MioType0557 m$$JXS39tVH0SrSqXk4QWMYrTFArToQl3Y2MkytVAVf6fAeNIOwXhWG8C3JfvSc5xAdEotYnItn8vO05hjIYWfEy1aLzKqiytxpV;
   private final MioType0425 m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
   private static int protectionSeed = -1184395516;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public SpeedModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      SpeedModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$JXS39tVH0SrSqXk4QWMYrTFArToQl3Y2MkytVAVf6fAeNIOwXhWG8C3JfvSc5xAdEotYnItn8vO05hjIYWfEy1aLzKqiytxpV = new MioType0557();
      this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc = new MioType0425(
         this.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY
      );
      MioType0425 var10000 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
      SpeedModule.MioEnum0603 var10001 = SpeedModule.MioEnum0603.Strafe;
      MioType1401 var4 = new MioType1401(this);
      SpeedModule.MioEnum0603 var3 = var10001;
      MioType0425 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
      var10000 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
      var10001 = SpeedModule.MioEnum0603.StrafeStrict;
      MioType0410 var7 = new MioType0410(this);
      SpeedModule.MioEnum0603 var6 = var10001;
      MioType0425 var5 = var10000;
      var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
      var10000 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
      var10001 = SpeedModule.MioEnum0603.Vanilla;
      MioType1094 var10 = new MioType1094(this);
      SpeedModule.MioEnum0603 var9 = var10001;
      MioType0425 var8 = var10000;
      var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
      var10000 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
      var10001 = SpeedModule.MioEnum0603.OnGround;
      MioType0958 var13 = new MioType0958(this);
      SpeedModule.MioEnum0603 var12 = var10001;
      MioType0425 var11 = var10000;
      var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13);
      var10000 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
      var10001 = SpeedModule.MioEnum0603.Grim;
      MioType1724 var16 = new MioType1724(this);
      SpeedModule.MioEnum0603 var15 = var10001;
      MioType0425 var14 = var10000;
      var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16);
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
      SpeedModule.MioEnum0603 var2 = (SpeedModule.MioEnum0603)var1.getValue();
      return var2.getName();
   }

   @Override
   public void onEnable() {
      int var2 = 1537506874;
      MioType0425 var1 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
      MioType1580 var10000 = (MioType1580)var1.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var2);
      int var4 = -1961623531;
      MioType1580 var3 = var10000;
      var3.onEnable(var4);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0855 var1) {
      MioType0042 var2 = this.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
      if (var2.getValue() == SpeedModule.MioEnum0603.StrafeStrict) {
         int var4 = -1168320507;
         SpeedModule var3 = this;
         if (!var3.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3(var4)) {
            boolean var6 = true;
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((LivingEntity)var5).setSprinting(var6);
            return;
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1407 var1) {
      MioType1407 var2 = var1;
      if (!var2.m$$FzJhGoTsVvZNyg2yPhVoALKu0qVSrYC3mhv53GayC0Wl7cbNzZnx62fT8GwF0BV9X3uuYazVJKRhkTuXus5HUc0YQ2KTYdfnP()) {
         int var4 = 1537506874;
         MioType0425 var3 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
         MioType1580 var5 = (MioType1580)var3.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var4);
         var5.m$$CQoDutVF8L7y5IwdPddrKeRezP3tBFu6H0NOEp0SlHZcBzS7fC78SgWQRAhkMYzPlI1Jkm4yxrg5Vp3SGJ1qr8sjnnh2ZpG1r();
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1362 var1) {
      int var3 = -1860666407;
      MioType0431 var2 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      MioType0557 var10000 = var2.m$$3JrNI5SZeKtLNrBtrdT3k80JV2lH2kawqevfDDytcvlx5WqAig1Au7CTVzFS1e0A6RoQt6txtW5iMgIBEqExe0yYE5hK2hxrW(var3);
      int var7 = -1642444778;
      long var5 = 10L;
      MioType0557 var4 = var10000;
      if (var4.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var7)) {
         int var9 = 1537506874;
         MioType0425 var8 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
         MioType1580 var12 = (MioType1580)var8.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var9);
         MioType1362 var11 = var1;
         MioType1580 var10 = var12;
         var10.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var11);
      }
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
               this.m$$W5NxwPQV5ZyRmEwqkk3j1NxD1568HoZ5lqeNQE2QiM4sZV6lJnr3lbfNGQy1RP7JYqxDx0Wo8NtsiwjmAZFpPdUk5RsWW09wo = true;
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0515 var1) {
      int var3 = -1860666407;
      MioType0431 var2 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      MioType0557 var10000 = var2.m$$3JrNI5SZeKtLNrBtrdT3k80JV2lH2kawqevfDDytcvlx5WqAig1Au7CTVzFS1e0A6RoQt6txtW5iMgIBEqExe0yYE5hK2hxrW(var3);
      int var7 = -1642444778;
      long var5 = 10L;
      MioType0557 var4 = var10000;
      if (var4.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var7)) {
         int var9 = 1537506874;
         MioType0425 var8 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
         MioType1580 var12 = (MioType1580)var8.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var9);
         MioType0515 var11 = var1;
         MioType1580 var10 = var12;
         var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11);
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         int var4 = 149013416;
         SpeedModule var3 = this;
         var3.reset(var4);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1360 var1) {
      MioType0042 var2 = this.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
      if (var2.getValue() == SpeedModule.MioEnum0603.Grim) {
         MioType1360 var3 = var1;
         var3.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1363 var1) {
      MioType1363 var5 = var1;
      double var10002 = var5.m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms();
      MioType1363 var6 = var1;
      double var10003 = var6.m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb();
      MioType1363 var7 = var1;
      Vec3d var2 = new Vec3d(var10002, var10003, var7.m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj());
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var8 = var2;
      double var3 = MioType1623.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, (LivingEntity)var9);
      int var10 = -1661869041;
      if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var10)) {
         int var12 = -1272949615;
         MioType0431 var11 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         MioType0557 var10000 = var11.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(var12);
         int var16 = -1642444778;
         long var14 = 500L;
         MioType0557 var13 = var10000;
         if (var13.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var14, var16)) {
            MioType0042 var17 = this.m$$mhEiBdLt3XQnwmbp1EfwMGkrPz6EmpUT1F4EzyC5KHmICpyozNl5Q6qPkpvW9GjuZzaflxTtBcgHQNgO5tkpDHfo0JzC1AK3N;
            Boolean var18 = (Boolean)var17.getValue();
            if (var18) {
               Vec3d var20 = var2;
               ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var21 = ((Entity)var19).squaredDistanceTo(var20);
               double var29 = Math.sqrt(var21);
               long var23 = 4618441417868443648L;
               if (!(var29 > 6.0)) {
                  long var25 = 4616189618054758400L;
                  if (!(var3 < 4.0)) {
                     int var28 = -1036018400;
                     MioType0557 var27 = this.m$$JXS39tVH0SrSqXk4QWMYrTFArToQl3Y2MkytVAVf6fAeNIOwXhWG8C3JfvSc5xAdEotYnItn8vO05hjIYWfEy1aLzKqiytxpV;
                     var27.reset(var28);
                     return;
                  }
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1005 var1) {
      MioType0042 var2 = this.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
      if (var2.getValue() == SpeedModule.MioEnum0603.StrafeStrict) {
         int var3 = -1661869041;
         if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var3)) {
            int var5 = -1168320507;
            SpeedModule var4 = this;
            if (!var4.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3(var5)) {
               MioType1005 var6 = var1;
               var6.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            }
         }
      }
   }

   public void reset(int var1) {
      int var3 = (int)(1538039801L ^ var1 >>> 8);
      MioType0425 var2 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
      ((MioType1580)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3)).m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96 = 0.0;
      MioType0425 var10000 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
      int var4 = ((-1238401467 + (protectionSeed - var1) >>> 6 | -1238401467 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var6 = Integer.reverseBytes(var4) ^ protectionSeed;
      MioType0425 var5 = var10000;
      ((MioType1580)var5.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var6)).m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = 0.0;
      int var8 = (1856625948 ^ var1 >>> 4) - 442614764 ^ protectionSeed & var1;
      MioType0425 var7 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
      MioType1580 var16 = (MioType1580)var7.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var8);
      int var9 = ((496543766 + (protectionSeed - var1) >>> 6 | 496543766 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      var16.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = Integer.reverseBytes(var9) ^ protectionSeed;
      MioType0042 var10 = this.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
      if (var10.getValue() == SpeedModule.MioEnum0603.OnGround) {
         var10000 = this.m$$3f4uObJuyV2H7DW1i8hzn7AcRGb2vHlG1wKoZeI1FCTUU0vz6QOasDpf4Yo7QPdgbOl6xhX669pvWfVABfvtPLg3MnZ2hxNjc;
         int var11 = 1837176482;
         int var10001 = (Integer.reverseBytes(var11) ^ var1 - 37) + 43 << 16;
         int var12 = 1837176482;
         int var13 = (var10001 | (Integer.reverseBytes(var12) ^ var1 - 37) + 43 >>> 16) ^ -1184395475;
         int var15 = Integer.reverse(var13) - 37;
         MioType0425 var14 = var10000;
         ((MioType1580)var14.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var15)).m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = (
               863762531 + (~var1 & protectionSeed) ^ var1 >>> 3
            )
            - -442614768;
      }
   }

   public boolean m$$KOKxj6b3ft7PUEavTj9ScjJcuzJb1pUWgURF7Swy0kr3CwnwqbYrkfAdwl2NVO4dBAADFaNgrCFFm48bgemTREkpCipqgo31B(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((PlayerEntity)var2)) {
         MioType0042 var3 = this.m$$fJeacVwTZuKGwdi7qA8R1FMGtOT0N1AULGzQM8i33wSsG3CWXksWT3JDnnlpoMURQ1BkNLNnB9DsFA9KeOakvfK2mk2yR31Mi;
         Boolean var4 = (Boolean)var3.getValue();
         if (!var4) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$INrlSwSKCnYmyvqVxNJZYowIPIYbEbMYdDPwUuXMwyQd34eKDNNafEzwJdIXVLmPrws3UwypXxg6UaQdxC7zXeXsoUl0ioBg7(int var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var2 = ((Entity)var4).getBoundingBox();
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var6 = ((Entity)var5).getBlockPos();
      double var10002 = ((Vec3i)var6).getX();
      double var10003 = var2.minY;
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var8 = ((Entity)var7).getBlockPos();
      double var10004 = ((Vec3i)var8).getZ();
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var10 = ((Entity)var9).getBlockPos();
      double var10005 = ((Vec3i)var10).getX();
      long var11 = 4607182418800017408L;
      var10005 += 1.0;
      double var10006 = var2.maxY;
      ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var14 = ((Entity)var13).getBlockPos();
      double var10007 = ((Vec3i)var14).getZ();
      long var15 = 4607182418800017408L;
      Box var10000 = new Box(var10002, var10003, var10004, var10005, var10006, var10007 + 1.0);
      long var17 = 4502148214488346440L;
      double var20 = 1.0E-7;
      Box var19 = var10000;
      Box var3 = var19.contract(var20);
      Box var24 = var3;
      ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ClientWorld var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      if (((CollisionView)var22).canCollide((Entity)var23, var24)) {
         MioType0042 var25 = this.m$$5SFFXHw4BtdUDvpvfkVI1r8hI2f9LXV8tgi1KVjUV5yApAxqao46oafLiQgaPVGqgrJX5ppEZllMqzHtOrASYXMJySWzRJbyy;
         Boolean var26 = (Boolean)var25.getValue();
         if (var26) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$e3qGV0Ax8trvWjTg6F5Wn7zI4WBThyJBu7TbIXudtxraJfdLkqKJBlvzgKAdDHIHv7qNkzOjS5e3JH3pu2RItr9bOi1wFYwGt(int var1) {
      if ((ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class) == null) {
         return false;
      }

      ObstaclePasserModule var10000 = (ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class);
      int var3 = 164976737 - (1184395515 | var1) ^ var1 >>> 1;
      ObstaclePasserModule var2 = var10000;
      return var2.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var3);
   }

   public boolean m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3(int var1) {
      SpeedModule var2 = this;
      if (var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         return true;
      }

      int var4 = (2065231689 ^ var1 >>> 4) - 442614764 ^ protectionSeed & var1;
      SpeedModule var3 = this;
      if (!var3.m$$INrlSwSKCnYmyvqVxNJZYowIPIYbEbMYdDPwUuXMwyQd34eKDNNafEzwJdIXVLmPrws3UwypXxg6UaQdxC7zXeXsoUl0ioBg7(var4)) {
         int var5 = -1616841643;
         int var10001 = (Integer.reverseBytes(var5) ^ var1 - 37) + 43 << 16;
         int var6 = -1616841643;
         int var7 = (var10001 | (Integer.reverseBytes(var6) ^ var1 - 37) + 43 >>> 16) ^ -1184395475;
         int var9 = Integer.reverse(var7) - 37;
         SpeedModule var8 = this;
         if (!var8.m$$KOKxj6b3ft7PUEavTj9ScjJcuzJb1pUWgURF7Swy0kr3CwnwqbYrkfAdwl2NVO4dBAADFaNgrCFFm48bgemTREkpCipqgo31B(var9)) {
            int var10 = (1262034776 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
            if (!MioType0342.m$$EFqldQg2shL2M4Rne8cO9bL7gmrkQjRt3U6Fey3i9uI7UyEiE1ljnKCSifJAgmtPWm6kWuno7zpM4CcvYzwKoMQ4GbchQohNH(var10)) {
               ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((LivingEntity)var11).isGliding()) {
                  ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (!((PlayerEntity)var12).isSpectator()) {
                     MioContract0829 var13 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
                     if (!var13.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
                        return false;
                     }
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

   static {
      String[] var0 = new String[]{
         "\u00c4?\u00c4\u00fc5", "\u00ca\u00ca\u00d6q\u00af\u00c7\u0091\u00b3\u0011\u00d4\u0094\u00d1$\u00dd\u001c\u0014\u00c6[\u00e1\u0013\u00b4\u0085"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -4140410767782698371L,
         -6568979060561828029L,
         647746859674926224L,
         -5009247385246737966L,
         8069150017798709997L,
         -1536655542288625128L,
         -9066696178440836363L,
         -9163437729447738089L,
         -5078253538672632142L,
         -1580303871275623968L,
         5468872885235385876L,
         349841798639467199L,
         7463038361797506477L,
         4397842435932200256L,
         -6844352701761524443L,
         -1855862014993078245L,
         -4778085154267750214L,
         -8829369381762588576L,
         7510795568733072939L,
         437539605016777289L,
         -2530464856260082187L,
         5528731194459802875L,
         5404141148084322304L,
         8047625533765915622L,
         1661388865221365205L,
         41273165074707595L,
         -4041336386709253766L,
         7263556505209063326L,
         650242982085672388L,
         -8853548668383906489L,
         -1662117130102508793L,
         7866452823419382089L,
         5592906489812283795L,
         -172038646267396378L,
         -8535662281901703748L,
         2253260038174712124L,
         -9197232230812686520L,
         8345490181081450654L,
         4634272822686717636L,
         6847394653616338871L,
         3118773600592040876L,
         -3647214680327383928L,
         -5501572029232593519L,
         3675664804771250874L,
         -1101369343809694283L,
         6790081445920352597L,
         6730396335417096694L,
         6378587027953296025L,
         2663781406684977416L,
         3488139150960684231L,
         -7698052417756212211L,
         5342379530641825843L,
         8001256745572105161L,
         5822902619597924062L,
         -6343641997108456199L,
         -74168154414290663L,
         -3960997212743748098L,
         8050745403915680402L,
         7124081229840301745L,
         -7417103960363210072L,
         -3927444652660749099L,
         -7994437570913347799L,
         -2891439991232996461L,
         -5703711362533885652L,
         -1524787251225178388L,
         8938493426932748233L,
         -4268403409332695934L,
         1515274601981047283L,
         2120154904544969454L,
         -3523112008241226760L,
         -8453865655322166402L,
         1857991268557896804L,
         -8853421551000221475L,
         1298002751570875101L,
         -5417131115732020533L,
         6859273016582483741L,
         5463361792670715360L,
         8393232313322209552L
      };
      g = var2;
      Integer[] var3 = new Integer[78];
      h = var3;
      long[] var4 = new long[]{
         5850874313844706948L,
         7391397192218868490L,
         3051573139698652279L,
         3854902877315849584L,
         6952769645231716614L,
         1820038711197917266L,
         4829175557635184682L,
         3867280670665510962L,
         882775983704018417L,
         2902190139043390808L,
         2826669234473107300L,
         3058817155081605456L,
         5507542774447276876L,
         8094695747149262112L,
         509282405898581325L,
         5952698723205721288L,
         4781964414770235230L,
         4014018709884995255L,
         6596968236555677206L
      };
      i = var4;
      Long[] var5 = new Long[19];
      j = var5;
      Object[] var6 = new Object[]{
         "@jj|\u000f\u0017Nc-t\b\f\u0003b`5QMA@\u0000\\)\bY\\|#\u000f/bD1Z4\fbX\" '\u001fcL3FU\u001etn*D ;Lc|]$+U:w\"\b?Nw|T\u0013\u0002kw\fA\u0015\u0019|=\f^1I_d(z\u000e\u000e\u0019Yu|\u0010J\u001c7\u0017r\u000f\u000fnl-iTKfu\u0014p\u0014",
         "%NGU*\u001b+G\u0000]-\u0000fFM\u001c\u0016\u0013!\u00199n$\"\u001fN$\u000f\nL\r\u001e\u0011I\u0012\u001d|\u001c\u0001M6\u00000\u001f&n\t6?SZK\u0001?.E \u007f\u0010&![*\n\u00061!\u007f1V\u001352x\u001fP\u001a\u0007ys\u0011N2\u001e{\\1z6\u000e\r}ZY E2`\u001fN\n\r>_^qp\u0017\u0001z<Sv",
         float.class,
         "ho4U}uc`%\u001a\u0017vwl.Q",
         long.class,
         double.class,
         "\fAZI<1\fAM\u00150>\u0016\nM\u000b0+\u0011{\u0019Sg",
         boolean.class,
         "\u001e\u001a\u0013FhG\u0010\u0013TNo\\]\u0012\u0019\u000fM\u001b\u0005/\u0004\u001dri9\tzhH@ 3eb4nE,X\u0013L{>%ZgNn!\u001bg_xl!\u001e^x4C0-q\u001b1a)NT|3rE(Veik$-kL9|5\fG~qN7\rI~XD>0o`8R\u0004LM}k^\u0001\u0018Yfo",
         int.class,
         "\u000er\thJ\u001c\u0000{N`M\u0007Mz\u0003!\u0012>5e\u0014`i)\u0004OSHu\u0019\u0002/sGsE\u0000\u007fe\\Q\u000b  f<f\t&sqvN\u001f\u0016Br@E\u0015Q#b5M\u0002\u000f&DvOD\u0012#sI\u00161\u0011Z\u0010mQ$*&C|d\u0007/RwwZ44[UWN\u0017UsJ@L\u001b'/_2J",
         void.class,
         "r\u000f3\u00134\u000f|\u0006t\u001b3\u00141\u00079Z\u0007(-Zz)7\u0004g\u001f\u007f=\u0012\u0016+#,J\f+FXN\u000b:%s^\u007f\u0013mSo&%.?\ru$K\u0014\u001c\u0018q\u000bL5\u0019\u001a)\rv\u001f\f+M,HF6\u0014Q \\M\u0011\u0012q.r\u0019\u0017'G,d55$l\u0000S\u000f%\"j%r\u0015\u0015#{#$K\u000e",
         "~\u0019K,wup\u0010\f$pn=\u0011Ae.M]&\u0011\u001b-{V\u0016\\6-#!N\r*R`y\f1\u000fHu 9-\u0006Vja\u001b\u0016\u000fmsj1)\"wWI\f\u000e4Dt+\u0014U2*rW\u0010W\u0010\u007fOg(#u_q\\\u001f\u00011X(I/=\u0004FJZ$\\\u0007WQ\\DS&ob~\u0013\u0002\bz",
         "qYV5`OzVGz\u0001Aq]C ",
         "/])7<t!Tn?;olU#~:_tv5,\u0005r\r\nW=\u001eN8Ud\u0015&M&Z]j\u0010# ~Ri\u0004Ozh@;>v8QO\u0003\u0011P\fIHo\u0011P\fB0>1,s\nE\u000fm\u007f\u000e|h;/L\u0004qkc%*8Mm>\u0007T\u000eBE\f!s\u000f_2\u0000\u0011O{KT/\u0003",
         "\u0014rj\u0015Mj\u001f}{Z*h\nv{\u0011\u0011",
         "y4i\u001eH|w=.\u0016Og:<cWu'G\u001fw\u0015\u0019eP\u0000 \nb+'d.CO\\}:!\u0003OJL)\u001e\"qq !\u000bEvy|=\u0013\u0017pJr\u0010\u0000\u0019`k,7\u0006\u0012K ]\u00067=lzG&pD\u0019$_5\u0016\u001cF~f\u001c-\u0010ODB#\u0012\u001dHTA\u0001\f\u0017\u0018cQd7!H",
         "\u0018\u0014be\t9\u0016\u001d%m\u000e\"[\u001ch,#\u001a!7=<X\u0001\u0017;$}S5=!\u000eX8\u0010\u000475:\u0012\u0000B\u0001+C*g\u0013$4_.:\f@!d4\u0003$2\u000bD\f\u000f/\txk\u0013f\u0013\b5^\u0004\u001d#'8{S\u0011\f\u0004\nB)!\u0003\u0015'X7%;;(l\u0013\u001f9\u00108;8:\u0010$48Q",
         "!L/N=\u0012/EhF:\tbD%\u0007\u00121<sqYl7\u0000G0\u001b\u0005\u00075a@r\u0006\u0005\u0018jlQ\u001a\u001f\"EiI&\u0012\u0004\\rq 1\u0002QTH\u0003\u0019+DW\u001a\u0010/\u0007oRy\u000eN n{j\"\t{\u001ch{928lgB\u0006\u000b\r^Ild>{\u0011Wk\u0002;&[Uv<?\u001azRG\u0004",
         "C_\u000bw7zMVL\u007f0a\u0000W\u0001>\u0018}kMi|\u0017XCY@(3 F\fwj\bZX\u0002\u0014S?YFqGp\u001aZOC\u0017*gWK\rtX\tVA\bQ\"\ba@iFL\u0013~[ioW-M@lNn.[\u007fT}W&m\u001e\u007fwkmW\u0016@N\\\u000b$km\u0011b\u0014%\u001dCRm)",
         "\u00072G\u001d\u000bz\t;\u0000\u0015\faD:MT(M'\u0010;46X\u000b\u001e\r'Vb\u001c\u0003\u001c*8f^\u0006\f'ZD>0#\u0007)`\b'\u001eA:c\t$\u001e)PV\u0002e/6\u0014T\f/.1\u0011s+ _F W3\u001e\u001d\u0002Q-\u001e\u001d0\u0019\u0003\\!\u0002<4 Z.\u000e(\u001e7\u007f 3\u001e%TV.e[\u0000,",
         "D3Ru|\u0007J:\u0015}{\u001c\u0007;X<a\u0006a9\t@,<L\u0007/,&\rf\u0014\u0013a 0b&\u001aYbYF\"LJc%j85,Q'\\\u001e\u0006uq\u0012jn\u001bzY\u0012H\f2mr\u001c[\f/r'Qd\f0 ^+s1\r@sZ@3\fUzY~bJll\u001f\u00188\u0014t\\\u0005P:\b]s",
         "a4AOEVo=\u0006GBM\"<K\u0006A~B\u0014\rtv}>\u0014\u0006\u0017jxh\u00197\u0015nM@08d\u001aJD+:RM\u000b=)Y`Y\r@(\u0005a\u0014uK\u001bZqf\u0001N2#@jAmaX\u0012Mh\u007f\u0017\"OJvtd^DC\rHc\u001cTG]a`*XjI<`\u001cdbNc\u0016$\u0016k",
         "`!\u0006@\u0005Ln(AH\u0002W#)\f\t)`z\u0001MA'\u0015B)m\u001e\u0000db yK\"\u001b;\u0003LF\u0015r\u007fs_YYMo7@{%fC\"Nj.lOs]G.lU\u0000OG\rp~%|j-tH3A\u0015!j\\&Cl&\u0014?#@{Zzy\u0014bA\u000bE9\u0011\u001f` FY}m`-",
         "n3\u001ct(.`:[|/5-;\u0016=4&5>EN\"\u0012;=W+\r\u0019E\u001ah]\u0017.f#y-&\rpgf}7\tV/{H8\u000bW;DC60o\u0011ZV2+m3|w&+y,vt/\tE\u001avC\u000752\u0010Dh)7[\u001fYt-\u0015j=\u007f\\\u0017\u0003j\u000e`)*xIfur\b",
         "\u0016m\u0001@Uw\u0016m\u0016\u001cYx\f&\u0016\u0002Ym\u000bWGZ\u000b",
         "\u001dg+Hv\u0007\u001dg<\u0014z\b\u0007,<\nz\u001d\u0000]nU+W",
         "\u000b^s7\u0015;\u0005W4?\u0012 HVy~\u0011\u001d\u001fI$.\u001b&7o;\nJ2#h\u0012l\u001eg.N-\u000b\u0013-\u0017j\u001b\u001c\r9*]*+-0P\u000f1\u0012\f\"6Q$=5g\b]1+D\u0012\u0001U.\r\u001b%)\b\n2:\u00117Z;h\t\u001d6N'iL\u0016)|1\rE\u0012\u0004K\u0018l>\u0016\u0001P'j*",
         "peniIW{j\u007f&%Tuh}i\t",
         "K\f<(an@\u0003-g\u0002cU\u0005",
         "\u0001o8r[I\u000ff\u007fz\\RBg2;Uq Xdj{p\"R#[Vw\u001cm\\Gf\u0013\u001aNEL\u0003p\u0001Sa}_n<]f{\u0007t%`fipj/sanvH\">arXA\u0000\\SqKi\u001aICo\u0002J9zlrxT^oFUaq\u0019A/lJe\u00183yKp\u0010\u0019~PF@",
         "X\u0013?-\f2S\u001c.bq*@\u001b'+",
         "\u0003\t0<xW\u0003\t'`tX\u0019B'~tM\u001e3u$ \t",
         "\u00138,S|_\u001d1k[{DP0&\u001aD^\u0015.v\u000esQ\u001f\u0005CKVj8ljD]\u0003?\u0015N||H$\tqYE`\b.LOQXIlh\u0007ZY\r\fvS@|\u0019nNH~AJ%1T$X\u0013\t:\nM\u0005\u001c\u001fcWB\u0001$0aM'f\u0019\fw}S\u00075\u0005Vt\\]77Dn}",
         "\u0014\u0003(T +\u001f\f9\u001bK)\u000b\u000f",
         "%\b@&n++\u0001\u0007.i0f\u0000Jot+\u001f\f\u0019.d|y\u0005\u0018\u001cQs&=:?r\u0005\n]\n2p\bp\u001f\u001d=k!!%_;nw\u0004/9)N*yT\bx6\u000e!\u001e>\nP(\u001b\u001448w\u0016&\u000f#,j%\u0011\\]s_s~#(z_u\u0011\u001c;\u0007}6  \u001b?r\u0010|\u000f\\-?",
         "-6h[? -6\u007f\u00073/7}\u007f\u00193:0\f.@k\u007f",
         "l&u-\u0000\u007fb/2%\u0007d/.\u007fd!jQ\u000b24\u001dQp(\u001c\b\u0010xV(3(\u0005|2%h\u0003+$S\u0013\u0013p-Y3/2)\u0001XF\u0011\u001a(Pwjro-<ti3:&\\E{\u0019j\u0006\u0019gl\u00047\u000e/ y-9\t#yw\r\u0016v\f`ft#\u0012\u0018Bs*1x:ZV\u0006:9;",
         "[am's\u0013[az{\u007f\u001cA*ze\u007f\tF[+:-B",
         "e>>b7\u001ce>)>;\u0013\u007fu) ;\u0006x\u0004x\u007fb",
         "QH\u0018+YsQH\u000fwU|K\u0003\u000fiUiLrZ6\f",
         "\u0016\u0006fct\b\u0016\u0006q?x\u0007\fMq!x\u0012\u000b<#\u007f V",
         "x18GsQv8\u007fOtJ;92\u000etJqe|\u001ajtr?c\u001e^pd\u0002 XndVd!cn\u000bG#g\u0018B]tgGam_@<x\u001bsW`\u0012dgc{M\u001c|h\"\b|&N\u0012RvC\rN\u001cNJT\u001f&zrT#mT\u001f-Qg9eMwxbgcn#qT\u001a]P{",
         "B9@\u00166/L>DE\\qP/\u0005X\u0004X@omamr\rGGVd^?[\u0007u$F\u0005JCt\u0002LFgLE\u001ey,Cgz\u0001LL[\u0002k=oLJpt9S\u0011auU\u001fY82fd\"N>QCe\u0019.\u000encc\u0002w!H\u0007daF\u0012:CR-H8~RS\u0015pFH\u0007(b%GyCBmlDx<\u0015`vB9\f\u00103d\u0000\u0003",
         "\u0003\u0017=3#\nH\u0006*2C\u0017\u0014\u0002/$/%@Fu}{rGOt9<\u0018H\u0006w8C",
         "(]\u0005C2v.\u0015\u0015N\u0003I\f\u001c6pbp'\u0007Z{>\"6$8e<B\u0011\u0003\u0003Zf#u$\u0000Sr#\u0011$]AJ@9:7\u001c|B\u0001)\u000eJ~\u007f\nZ\r\u001dMv\u0006\u0003([Oa\u0011\u000b:}[`\u00174VkG~\b[\u0005[qut'\u0000|S]&]6zCp\u0002#\u0017\u0018Ck(('!8r'\u0004[Dd$:\u000eg\u001f2 2\u001b\r\u0010{#3d",
         "\u0001cs#)]\b=,|PTO +]\u0014\\<|\u0017c\u001dh?4wPnh<B?D\u0010cXw\fa\u0001c8|q+5\u00003N\rZkC)v\re:Q*Q\u001f@\u0015T&A\"b\u0010]?Hvv6X=v(c7\u0000=o7V+`)I\u0002F0k\u0006crc0\b;c\u0015{\u001dh#i4\u001bkC\u0004n0fa\n]iO",
         "\u0007jd$&@\u000e`{i]WF'.\u0016't+6N\u00060q\u0016OS.\u0017N\u0010gIo>\u0002RIKn9rPh|+$_\u0014eY\u0018,N\u0001uq$`m\u0013Bt;d{\u00174^\b\u0003@$P,9e{TQr\r!\f\u0016{i\u000b`S/dT\u001e\u0010K'{xl,c'6u\u0017gR\u001aqJTc\u0003Qqj>lJRp\u0015:b\\Vdr0;@\u0015\u000b",
         "m\u0016\\K\u00144gCV\u0018{`9S{\f%>|\u001fZIB8z\u0018R\u00164Do\u001cw\u0004)aI=T8%fM\u0015T*J}g\u000eW$!<-\u0001t\u000bK?|;\\6\"n-B\f\u001b<AL<_0\u0007\\|%|\nJ]^GW3\u0001Bv\u001cJ\u001e\u001dHM\u0015}N\u0003Kg\u001al\u0010\u001a<g.zt\u0002l$\u000e\rKK{j\u001c6",
         "\u0003\u0006uBmZ\u0015\u0012q\\\u000bD\u0015\u001f)GgvCRu\u001d7!\u0004\u0002#Gi\u001dH\u000e+B\u000bZB\u0013 B1\u001a\u0017\u0000* 6\u001d\u001a]s\u00103N\b\u001fI",
         "PAOaL8\u0004XCsu0\u0012\r_r\u0012)ry`q7\rD|c]Ohg{Zj+$gMZB*:TMyA\u000biRkDJ?\u0005EA\u001eR\r>QoJg\t+|A@zH/x]\u00188\boBy\u001f\\\r\u0018FZ\u001fL1.T]@n\u001b\u001fzHx90\u0004\u0003\u001eHx\u0018;Olw\u0003\u001alXON;\u0015?\u0005E%<\t2\u0006S\u00143\u0010?\u0003!",
         "s\u007f\u000fcaay&\u0013 \u000e|p;\f#\u000e8,{\u001b d7ex\u001a_1zzx\u0013n>cw}a",
         "F\n&i8yLS:*W{\u0004\u0019!\u0015,%uh)\u001b\u001elcJ57g[IJ\u0014\u0005-UWk413y\u0019x\n\f-[O\u000byj\u0016{uR*\u0012lEph51hOLH('\u0018f\u0015\u0005\fo(WTN2\u0015\u001cQ\u0014n0*\u0019fF_-7\u0019\\lv\u0004\t5P\u0019I\u0010e4lyoxUlwGUt00!Z_Hkf%RJ\"d/&S5ui5 \u0012\u0005p:'b(",
         "Dt\u001ccTG\b&\u0018k-\u0014\u0018d&2I\u0006\u0018\u0018\u0011k\u001c\t\u0014e\u0005=C\u0003u",
         "vu\u0010=\bzc)\u0007kou~5;k\nw\u0013,\u0018p\u0002!ow@2\u0012\u001a",
         "m42o*g`<ssS:<-.e?\blnv=S>a1(yc>5+(\u0002h-631\u007fbdo4N",
         "!aK%[M(?\u0014z\"Do\"<zf`\u0007D+L\u0013Q~d=#sj\u0019s/E~N)S*yK_\u001a7\u0014ThD\u001ad\u001eXPm\u0012_\u001eG[N>S\u0019 sO%M9mkf\u0007a0@\u001a\u001d\rG\bs\u001dC\u007f^\u0014e\u001bE2R\f,\u001fP\fK\r%Az\u007fV\u000e@[\\/a\u0015\u001d\u0019S$l\b`\u0013\u001a}kw",
         "%\u0019\u001dIH4,GB\u00161=kZM3u\b\u0016\b^!V\u0016<F\u0010\u001br)\u001a\tc0J\u0018\u0000\u001c[M^\u001c\b1[Jx\u0011!5B\u001aC\t{Jh\u001ah\u00017\u0010[\u0013S\u001d??C\u0001|).=^\rpf\u007f)\u001d\f\t\u0016z4\u0018KH\u0013)-K\u0018{=<\u000bz\tJ$v(\u001c\ns\u0017\"\u0019Kq\n* \u0014^\f\u0000cy\u0013!",
         "V\u007fZ1\u001d}_zJl!h\u00162d\u0014pfh#^\bGlZ}Q4@ptOa1mwfp\u00049\\7vUa(mkBw@+hFU[Ao@qGL\u0000)\u0018rQL\t\u000bDHqOzlzq\u0005cY\u000bK`}EI\rqT`{~?B_A[_\r]VT`Ck\u001eKp\u007f}TF<P~A$O|\u0005\"8=\u0011<H\u007fE)GcB\u001e\u0007(F5H/\b1K0:",
         "o-S\\(9)>SZR3|`-\u0003n,\u000e0!`m\u0004k\u0007\u0011W*0\n\u0017Pa\r\u0015\u000e\u0001Rg\u0015\n\u001du2|7(=1$a5\u001c,\u001e'P\"\u0017\u0000vUii\u0010\u001a'\u0003W8\no\u0010\nwh\fn5.\b\u0014\u0018\n1\u0014g\b\f-\"$x/l6|-I3k.=,\u0005\"\b\u00022/9m*7t\u001a\bb3:qh",
         ":_|\u0012\u001a\u00077W=\u000ecZkF`\u0018\u000fh;\u0005:Oc\u0002:X>ES\u0007iJ|\u007f\\Ca\u0002rNSZl\u0007\u0000",
         "\u0015\u0001vr\u007f;\u0013If\u007fN0\u000e]Im\u0011\u0010\b\u0004LZ\u0012\u000f6Qs] \n$Ezi\u0012\u001a)duL<\u000f\u001c\u007fNH\r\u000eLwq!\"58RmN,6J_/Q\u0011\tM\u007f+Z\u00135\u0011\u0000\u007fV \u0006.T(Hs-?Fjbwj;SP]*\u0019\u000fEKb\"<4cZ]4,\u000e\\f\u0010'fDJum30\u001b@\u0014/21MJ% +<H8",
         "P\fG\u001b~\u0013\u001b\u001dP\u001a\u001e\u000eG\u0019U\fr<\u0013]\u000fU%k\u0014T\u000e\u0011a\u0001\u001b\u001d\r\u0010\u001e",
         "[\"@%R:_m_i8:\u0006u@RY\"\u001aOHT_#\u000bwB\u0018\u00037\u000es\u0013}_a\u0013y/#J9\u0003lR)\u0003`\u0004\u0013",
         "Y7\u0019\u0011poW0\u001dB\u001a1K!$i`0<r>lQ26h\u0014Qc\n\u0017K'}K3\u0018L=nK>*g ~v\u0018?r8RJ\u0011\u0018|<C!h\nN)i\\=\t@\u0017PX8&];k\u007f\f\u001dr\u001e\u0014G+\u0016u5_uj:d<Cj\u001fX\u007f5BJ/\u0000P\u0001\u0017{3-bZ/$e\\w\u001aE+,_ve\u0012&6Y7U\u0017u$\u001b\r",
         "5c\tt\u0010\\8kHhi\u0001dz\u0015~\u000537?O)iY5dK#Y\\fv\t\u0019",
         "\u001c=\n\u001b4]\u00176\u0005IE\u0006Pk;2\u0014\b.z\u0001.#\u0002\u001c$\u000e\u0012$\u001e2\u0016>\u0017\t\u0019 )[\u001f8Y0\f>\u000e\t\u0005\u0004.\u001f\r\f(\u0013\u0002\u001eI$\u001f\u0001\u0015_\u000f|\u001c\u0017\u0015V- &7\u0016%J\u001e\u001fC:\u0006-/\u000e;\u001c\u0016+\u0015:&\"!\u0019&1\u0007\u0002\u0000+98\u00129\u001cMz%6&\"r$S\u001c!\u001cB$\u0007\u0006!g\u0013;\u001c\u0001\u007f\u0005C;\u0019\u0012G^\u0000z\u001b\u0019(\t\u0019$\u001d|",
         "G\u0015Y,\u001fqER[erp\u0007\u0002$V\u0012WDL+rHuz\u001e8'\u0011GOi\u0003fNs\u0011\u0012\nZ>Rqq-@\u000eY\u001bc]!\u0011,\u001bI.]\u0015VW\u0016<v\rzT\u0016;y5ooe\\g8t\u0015K\r!\fQsP\u0007\u007f\bNg\u0013\fD\u001eP\u001aJ3D2Iqu%F5QmE%\u001d\u0014tQW_$\u0011xBRa Nw\u0015\u0014Q%\u001deW.",
         ".c\\m'E#k\u001dq^\u0018\u007fz@g2*/6\u001a1^\u0006(vIbdF}eC\u0000",
         " 2}b\u000e\f0|e\u000bUKeL`tP\u00060>IDi;5mYQH#\f?_lv\f\n\u007f3{q\u00049<xP\u007fY\fKZk[\u0000\t[YKS:\u000fYXvR\u001e0_Rb\u000b\n3HXz~\u0007/rgmn8\u0012Nr0\u000e#\fN|tn\by?d[y59S~G`\u001e\u0013A\u00022BX1gme[\u00067\u0002",
         "s\u0003ir\u0012QeH*$wU9T\u0013_.uH;\u0015V\u001eU.7\u0005RNHkF(W\u0012\no%*i\u001e\t%\u0012\u0007i&\bp@\u001f)\u001a\nS\u00062#\u0005t~\u0017\u0013e6OZ(\u001b\\1te?\tw%i,!0hO\br\u0007h@*Pj8\u001e%\u001ckp5>xNuW\u0005\td\u001aOE$k\u0019I\u0001.\u0002*sFH-\u0003U$KR+Be!\u0018@ix",
         "|,ZF\f\u0015r+^\u0015fT/mK\u0004f\u0010s-\\\u0007\f\u001f:.]xYR%.TIVK(+&",
         "\u001czJyEAJwP3>A\u001bd[;EVv$\u0007zDD\u001c+NyE;H+\r;AQGb\u000e:>",
         "K<cS\"n\u000bipY@1]zs],\u0003\t>*\u0003@oBaqE=e\u000b8v:;n@oq\u0000{;Se\u0013",
         "dl~\u001bC[n{{\u0016?@#*K:q\u001fIkR<SiFEJ\u0002PJ\u007f@-\u0014sawIW#N\u001e1lS\u0003\\uIyK\u0013\u0005xe`REv\u0019r=F7BWb7E\u001d\u0007xSAS\u0019b`]W(\u0002COt[Y\u0002|~koZG\u0000`L?E;\u007f^76n=\u0006_qw]z\u0002\u0019m8.J\u0007J\u007fz\u0014",
         "\u0007R:%U\u0006\u0005\u00158l8\u0007GEOZA\u0006\u00070m.C\u0002/SG(b\u0004\u0006YiS\t\b/VmqB\u00012\u000bXh\u0003?U'oe\u0003\u0003Z\u0014C+e\u0013&\bO-\\\u0000\r*IOY\f) mqD:4\f<wg\u001f\r\u000e=f@'W\"iji\u0010\u0014*eQa^$\u0003ita\u0005\u000b/B\u0014\u0006SP\u0013}~\t\u001aS\u0012\u0002)\u0004\u0000US2,W\u0012\u0017i",
         "cdmtQ<9t|u0i\u007f*nFA5\u0001}L7\u0001<6VVtT^\bz.g\u000en\u001cf$flh>`,plv\u001dCq`\u0000C\r]\u007fvIF\bWdIBM\"Hp=`}\u0001~{NRW3m~nWL\r~pwqB\u0016\u007fwb^4kXewjU#d%6Y]\u001ebS\r\u000e=h|jg\u0001tk}\u00150\fnm<%5_|/\u0006",
         ",?\u0016+<\f!7W7EQ}&\n!)c*fW\u007fx4j3\u00186%L!\"\u000f7E",
         "}Y,@.ks^(\u0013D5oO\u00139\u0007 !]:E*,|;\r3-.\u001f\u0001a%/2\u0001\b-\f\u0006:z\u001b\r!+\r\u0019-o%;!{\u0000*E\u000f/%\u001c)\u0014\u0015* \r\u0019\u0012;4y%\u000e9x<\t*\u00192\n9\u0005\f*5\n\u001e&_`\u0014+=&?\n3'(\b\u0002(\u0007+7xZ\u001a~zax\u0019/\u0014u({\u0018PCx2}Y`F+ ?c",
         "AP)\u0012\u000e6\u0015I%\u00007>\u0003\u001c\u001f0f0}\r%,Q:OS*\u0010V&aa\u001a\u0015{!s^\u007f\u001dJac{\u001a\f{=WY;\u000f~\u0010@u:KV'Rb{\r\u000e$Dbr/R\u001eda\u0001Hl'\u0010M\"/]6hk2)g\u0002uU\u0005\u001bT\tTu$)K\u0000AN8O\b\u001deQ\u0006pN$QW'\u000b\u0006&JTCOK<\u0017Br@R1\u00120",
         "#(\u000e\u0012\nQu%\u0014XqQ$6\u001fP\nF\u00039\u000eG\n+wyIP\u000eAx0JQq\u0015xs\bU\u001b\u001a1p\t*",
         "\u0004\tZ?^\u0018\r\u0003Er%\u000fEDG\u007f\u00157\u0005\u0010q\bj6,%o\u000ew)U#i\u000e\u001d368l\u0013X063h\u0003B&$%F?U\b\u001b8`\t|Q\u0000\u0017gst0X*K\u001eX/\u000bQY)\\:',p,\u0015,\n\u000e\u0013/a\b$2\u0014\bzT;\u0017\u001bw_;\r/hvK\u0012(\u0001rO\u001b[R\u0012T%\u0014\u0012Q\u0013+!\u001a\u0004U\u0007L+C\u0018\u0016h",
         "\u0001~\u0018X\u000f\u001b\b{\b\u00053\u000eA35\u0001h\r<[\u0002dB2\u0001~\u001cO\\QVp&@U\r\u0016_+\u0006s:,U7bc3=\\#\u007fY-\u0012@4gCS(~BDj\u0012\u001c]7Sw\u0002\u001dP\u001bepZ1S\u0002o~\u0007\u0014];\u0004\tP\u001dV>tT\u00046^\u0002p\u0002\u0002 UC\fyS3$*=\rZVe\u0005W\u0002\u0013UdzT\u0003Z\u001f~\u0007@U\u0005\u0015\u001f",
         "\"ey,;\u001dc*l6D\u0014r6R%\u0006\u0011\u0011}@,\u001a\u000f\f\\m8~\u0000\u0006zB0\r5\u001dg$.\u001a*$KWl!\u0011 ''\u0018-\u0000\u0015\"C3{\u001a4\\n\u0005\"\u0001` r\u000bt>!T$\u001d\u001a@\u000e!a*\u0015\u0018,D^\u0014\u001e\u0011=Fa\u00079\ncZA<| \u0007 _\u000b\u0015\u001d0|DWyM<$&g|\u001e.f\u001c",
         "0u&\u0001ew ;>h>0u\u000f<0>d\u0005{\u0013)f[\u001c\t9P\tA\u0015\f\u0004\f\u0014z\u0015\u000e'7=y\u0019\u0019\u0019\f\u000bx%(\u0007&\u0012'\u001f+3'\nS\u001f<\t\u0016\u0017E\u0000\t\b\u0019)^\u001d\u001e?8\u0017%fu`:\u0000z\u0010<\bY\u0005q$$\u0006*8pi#<0fz4\b9\u0005\u0015|6\u0007YQ2' ('\u000b5|)E",
         "\u0006h4\u0004\u007f4U8*\u0000\u0016?\u00021!\n\u007f3;?!\u001a{UXj'Y,e]95\u001b\u0016",
         "69S5\u0015I\"(\u0015gj\u000e+.Q\u000bQ\u000756Rv[Nl1-0\u0018\u00120+P:QK7T",
         "\u0012;\"\u0014\u001a:F\".\u0006#0\u001a\u0016.\u001fI3\u0011[vG\u0018-\u00031y\u000e\u001b,|d4\u0011\u001b%Mk-\u001c\u001eW",
         "y\u0000RKN\u000bh\r^\n7\u0012<B!oG\u001b* \u0011K\u000b\u0007m\u0011:w}\u0005k!=Wo4r+:y\u0007&{VSrY\u0013V^SR|\bS\u0014\u0003`[/W6>xT3+\n^OmHj'\u0001uL1jW=vG\u001ep+\u001f\n\u0007<W/&\n~&BS]bL4tS\nY}\u0019OV'2\nKrPY\u0002\u000f\u0018`\u0012c",
         " >\u0017pL=-6Vl5`q'\u000bzYR#`Q 58 9U'\u0005=s+\u0017\u001d",
         "\u0002F\u0003Pp\"\u000fNBL\t\u007fS_\u001fZeM\u0004\u001fO\u00079\u001a\u0003\u001f\u001d\u00033*\u0006L\u000fA\t",
         "0\u0015\u001a:(cd\f\u0016(\u0011krY;\u0001vB#\t.\u0016!Ja\u0004M\u0019nb\u0006\u0019\u001c\"Rc\u0004\u0018\u0002\u0000*r\u0014;\rfQ6\u00182= )U:5\"3[|\u0005J\u001e\u0013.>\u0005\u001a/\u0001KG>\u00165\tcV:4I\u001arkb\u0004\u0000\"~3\u0000\rK\u0003^Lg\f\nhjl8\u0013\u0010bCv\u0011L\nX.r9M\u0002i!k4Hp"
      };
      m = var6;
      String[] var7 = new String[93];
      var7[2] = "java/lang/Float";
      var7[4] = "java/lang/Long";
      var7[5] = "java/lang/Double";
      var7[7] = "java/lang/Boolean";
      var7[9] = "java/lang/Integer";
      var7[11] = "java/lang/Void";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Speed";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Makes you move faster.";
   }

   public enum MioEnum0603 implements MioContract1193 {
      Strafe {
         private static final String a = "Strafe";

         @Override
         public String getName() {
            return a;
         }
      },
      StrafeStrict {
         private static final String a = "StrafeStrict";

         @Override
         public String getName() {
            return a;
         }
      },
      Vanilla {
         private static final String a = "Vanilla";

         @Override
         public String getName() {
            return a;
         }
      },
      OnGround {
         private static final String a = "OnGround";

         @Override
         public String getName() {
            return a;
         }
      },
      Grim {
         private static final String a = "Grim";

         @Override
         public String getName() {
            return a;
         }
      };

      // $VF: synthetic method
      private static SpeedModule.MioEnum0603[] m$$2bjOmQdlXp2Prn4dK3EV3akJMlj9VCVjJDHLNXaRTXMb6Xp5hW5CajeO5ZQCDiZjbMtZCPcTmV0qhK6Ij1CNQsp4wqnlrBNB1() {
         return new SpeedModule.MioEnum0603[]{Strafe, StrafeStrict, Vanilla, OnGround, Grim};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private SpeedModule m$$4aB9J6NRo2lrxqEjpzHLrxpHL6CGjqFQR2iZ3VyUE3ssOyzdrvQ0Wkj5pPCtyqzmJBgT2dRjsZoiWyt6ijlb6Z4K5SksLP8dG;

      public VisibilityRule01(SpeedModule var1) {
         this.m$$4aB9J6NRo2lrxqEjpzHLrxpHL6CGjqFQR2iZ3VyUE3ssOyzdrvQ0Wkj5pPCtyqzmJBgT2dRjsZoiWyt6ijlb6Z4K5SksLP8dG = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$4aB9J6NRo2lrxqEjpzHLrxpHL6CGjqFQR2iZ3VyUE3ssOyzdrvQ0Wkj5pPCtyqzmJBgT2dRjsZoiWyt6ijlb6Z4K5SksLP8dG.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
         if (var2.getValue() != SpeedModule.MioEnum0603.StrafeStrict) {
            MioType0042 var3 = this.m$$4aB9J6NRo2lrxqEjpzHLrxpHL6CGjqFQR2iZ3VyUE3ssOyzdrvQ0Wkj5pPCtyqzmJBgT2dRjsZoiWyt6ijlb6Z4K5SksLP8dG.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
            if (var3.getValue() != SpeedModule.MioEnum0603.Grim) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private SpeedModule m$$e5mGx6hRAwzDPNvJr3tdFIY5U90e3FtoTDB8i2Y2XbCLWJBKb7gcSZgY2SaEc8mVbBqrzwUn2zUmWzqFuF4HSNH78j0j0bLjm;

      public VisibilityRule02(SpeedModule var1) {
         this.m$$e5mGx6hRAwzDPNvJr3tdFIY5U90e3FtoTDB8i2Y2XbCLWJBKb7gcSZgY2SaEc8mVbBqrzwUn2zUmWzqFuF4HSNH78j0j0bLjm = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$e5mGx6hRAwzDPNvJr3tdFIY5U90e3FtoTDB8i2Y2XbCLWJBKb7gcSZgY2SaEc8mVbBqrzwUn2zUmWzqFuF4HSNH78j0j0bLjm.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
         if (var2.getValue() != SpeedModule.MioEnum0603.StrafeStrict) {
            MioType0042 var3 = this.m$$e5mGx6hRAwzDPNvJr3tdFIY5U90e3FtoTDB8i2Y2XbCLWJBKb7gcSZgY2SaEc8mVbBqrzwUn2zUmWzqFuF4HSNH78j0j0bLjm.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
            if (var3.getValue() != SpeedModule.MioEnum0603.Strafe) {
               return false;
            }
         }

         return true;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private SpeedModule m$$dlErMeEPeMmlPts9N8W8EPW502yxvvD7IdawZG38ktsCClm3fYcJaz1XCKC0jy5i7H6evm8J4kRzWwHEB8pZZmllxG5X1o04T;

      public VisibilityRule03(SpeedModule var1) {
         this.m$$dlErMeEPeMmlPts9N8W8EPW502yxvvD7IdawZG38ktsCClm3fYcJaz1XCKC0jy5i7H6evm8J4kRzWwHEB8pZZmllxG5X1o04T = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$dlErMeEPeMmlPts9N8W8EPW502yxvvD7IdawZG38ktsCClm3fYcJaz1XCKC0jy5i7H6evm8J4kRzWwHEB8pZZmllxG5X1o04T.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
         return var2.getValue() != SpeedModule.MioEnum0603.Grim;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private SpeedModule m$$TyAfdt53Tfevs5k4jQw3YtYLq6bF8xWEuLdHHD7bDxahxp612KctelthboreTNpGGN38GnyYDcLNMZj2m6tYTgfltFZNhHpie;

      public VisibilityRule04(SpeedModule var1) {
         this.m$$TyAfdt53Tfevs5k4jQw3YtYLq6bF8xWEuLdHHD7bDxahxp612KctelthboreTNpGGN38GnyYDcLNMZj2m6tYTgfltFZNhHpie = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$TyAfdt53Tfevs5k4jQw3YtYLq6bF8xWEuLdHHD7bDxahxp612KctelthboreTNpGGN38GnyYDcLNMZj2m6tYTgfltFZNhHpie.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
         return var2.getValue() != SpeedModule.MioEnum0603.Grim;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private SpeedModule m$$TYnUzFr2SRxqCIvDMOMsV52WWWMXcd3cZ2XPahmYBD4yTn3cD6ECt29BQYLWjS3VHZZmHnDbWFv04VOzCnxlcK9ZV9arSWDAT;

      public VisibilityRule05(SpeedModule var1) {
         this.m$$TYnUzFr2SRxqCIvDMOMsV52WWWMXcd3cZ2XPahmYBD4yTn3cD6ECt29BQYLWjS3VHZZmHnDbWFv04VOzCnxlcK9ZV9arSWDAT = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$TYnUzFr2SRxqCIvDMOMsV52WWWMXcd3cZ2XPahmYBD4yTn3cD6ECt29BQYLWjS3VHZZmHnDbWFv04VOzCnxlcK9ZV9arSWDAT.m$$Oobhk0z2KDjVZ2krXTDUldZ6qFhTSwiBcVc9KWvSBJmf9EgU3KnK46Mis5d7ofth1kTGpXaQCyv5bBSZLaIr01xPYn47d0pFY;
         return var2.getValue() != SpeedModule.MioEnum0603.Grim;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
