package me.mioclient;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.mixin.MioContract1964;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FallingBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.CollisionView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class ScaffoldModule extends Module {
   private static AntiCheatModule m$$3xb3phlUMBChICP70QG0buou25iSQQ7s16txbqve8MamCnksA9DD1cvJnUvhSVyChjGGYCCHQJjdattxsPTC48z5x6kUWI8rS;
   private MioType0042 m$$4HQsB7Utzwpswd7GAyv3nCkRVi2kfyhbxj2MlJdnazUdL2hCajnvugtLgQkmbaAjizwPhcWtACUcu9Y8gRGswGaM1FxEDDGdY;
   private MioType0042 m$$lvfOdy4OipeDSbkWOd4rhT3nm7LyoLsvukHv8sZ5wRz43qsyeciKkbaPPChUxHIUcKQlsxKaV3wOhDEM5BUC0q5Ij6INMNS6d;
   private MioType0042 m$$7E3kBIG299jgYV5Cwd6c1Hod6LDR64pIvjMvPSM8ksNNLAs57BO2NNv2sj5MLRwW7zF9PAQPghT0dYXMKiGmiM27ZravkeqIk;
   public MioType0042 m$$3IELdmrmF5EpD10E0EfINFJ7q9wGEsQHdpuM2Yf5DW7jrKTnm434i1a2ToKLdmld9JQ6iJI40uypiqcWD2ipxNXvYpcVFwqzG;
   private MioType0042 m$$ZjqX4l6fkxUKu8ydSaBPjN783u9boT1ZQa0QVvtbFiDrch0ZTVA7CQA4LFkLl31t6cIhAiaMw9JmzlfEtIWcjKcJcNNmYuXZ3;
   private MioType0042 m$$n7Jf7ueNg14tBnmBLMlBF3SME5oXbxh8g2WOpXU1xnIh3r3Bz9xUKBxRlfSBGaFYaW1Bv8YJINkQyV5A0PAkBqHsqrwZvOQU3;
   private MioType0042 m$$i6VYXAu9vOAx8wnZmYQ13f4YFYelIk8AvsUyTIG1folhejHIt7Ld4nkozEL7SFIS9XtpPE2ErrHOcrK2p2a0lxZYP9KqNWMQB;
   private MioType0042 m$$sJ3Irt400dqAMmLXyzHz8ukOzaVWBHtWtovCBdmiV2P8DeEd8SZJpYXx26HFsuUlhvrX83WmGIOQRfU0FlDTCgFeUwO9Eln0p;
   private MioType0042 m$$FQCTp0s3HhCggcV8NeIgcVOfW9C7IqfLlUCGATb1qPCNPe9Pg7sNc1HUsbQlmLUcOHif4kOqW79V9ZWYSFDaKrP3f20GZc9Bv;
   public MioType0042 m$$8bivIfkAKFJSStc0jTRZCOnBkQO9ZpdB0FdfQfa6WneMXNQ8gGaPHMW7a4qtWEzZJQmMygxaxwqDRRxo7W82jsveCukN3Cnr3;
   private MioType0042 m$$NLcBtBLfmgmKneX5ufaMq4voUmmvSoQHOj0uxB8eYw9ac8spUZOo035LJLGkD2fkJW5i6EUVw4cKPIJDblf73jgW3yFmPCBWw;
   private MioType0042 m$$z2rKr8wum5AAJawfSOihnISLIaHcCVGmkKhxA8jRMBsZ1QyT2GAt6szdf2gI9yy4ilbVVnHQAyteRxDVirXxiYcAuX4C7BDqq;
   private MioType0042 m$$4HR1xUnAw8u9JpbzJzn1ogGjFBujrwXapXKrJ3bAjw3WXdiCKbeOJPb0zGMqLRmy18lkwja18wypymBJqPP3sUf4zrLh5va05;
   public MioType0042 m$$5JfBnnc4MOaqWBbNN1kjeLfDLjPM3AB0IlMeEE1hRnj3diuZNn2DtoMjCULySu4SWp4GARdKF7S9dsiReEs2PntiIaJek09PH;
   private MioType0042 m$$mEKqH9oATlAjxtbHCoxyOmimf8QoOVwZkVFd0km12MyyfKOxXm39blHhYK0OrEs2vOOCvdLBvBxeDClTu2tVa69woiWOAei1D;
   private MioType0042 m$$QO8UozzWPUABc7udRTF5y8LQcYXx3Bp7oFMDp0RBCJJOHdcnpKmfbMqGJVnBCRN0uHBIoBbkDstQ2XllKqazq1bBBuYNQGmK0;
   private MioType0042 m$$Yd1MjAKC6jkLW4x7TbBZtkqAAavBnUhOcthL8uC6XgjaaM0boy4pLX4IQ3AxPNMYVpi7f83on1pRpgYQPdtwk0ZCgdHMRYvwl;
   private MioType0042 m$$exToaKSB3YIdK5BuSFmk8FjMwEedBhaX5X929vDECYYxG2Tqc1DjK0Lh0oKMqJcWgusfQzCDgJZ8XnIbtNtYvm8M6TZkJdozM;
   private MioType0042 m$$rycpJTVnF8HAuwMp69P11cWPkAXEqZeulWAKdqjIHyZOuCvRuwkw0Mkf34RjZ6Pb2iXXWzKS7EOflUMdoTsH76SxG0kZrD6st;
   private MioType0042 m$$F2NwcafbOcPH8VFnQBkXsYMomWge68i4g2npB7Bvevo9t6EJakRDBsbwKoqVoglyIzGe3ThcXU7mMsWqhkhd2ckzMd0msPsPP;
   private final MioType0557 m$$qxx76vbfgTK55ore3vHlnaGu7KvbSPm0MllDQhL12XaxpBlfnyYPfjM1XrW9Sw2lTlkY6GRZ94BHQseYqhA9tXNf9pkEGDMuu;
   private final MioType0557 m$$bXbQmvMTooEa4Se2sqfxt4aBYP4suGryFK3T7XEDIgAQHtUFH1Mxgl1AgBAMFOtq0MxgDKUKzDQ8ElCqiYSzgSJ5lBvDMAl7U;
   private final MioType0557 m$$1zJf5loXycmU45aez3jgXBPKWjX9e0D80OEDQujsNZOZLaEYgrKyr2nBMD3zl3rMZIdclYHlGkvcCXZrFbr1aLIAnZPpV8Vqo;
   private final MioType0557 m$$nk6lYDRo85JuDnF7IwSIfhDMQ7oPogfBudcvO2sRB91jHvtor5B9LR0RGnOtM5WW5JcQnLwQfiKzg89YCoF27d2jp0Z0XxhtR;
   private final MioType0557 m$$gc2HMR2t04oHFucaMyriih512RIDgDDflJ5PTIldfAOEYP7MeG7U6Hj4wFDwMmeZ0sgOEjb6MjixjPX5BlPV5KYn7y5lnmu3h;
   private final List m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B;
   private float[] m$$cFtbWld7tlY99HsTH7jxxLi7VX53f63QqSX0d8mJnv0OpJUxR7u4Cawd17k68mVnYf7QqgFOWJ9Hrk0sGKesqx2S71NgYnxOG;
   private int m$$kMAIPsihBENNbFMrgnNoDZuPROoBEhfcA8c4Ezw9xiesH8PGDJGv7BZxAy49jS924bjXZcEDEzLAwrDh1wFuYM4YW5cFUV6Uk;
   private int m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L;
   private double m$$T73JxHoubOW08PQQQB7NWyL4oWra8G2fqZKodn6sbrPXbHjLLQiKs8YWcDGhBuwzZ2W9JznVLl2NUwbB09GptXKAtEt7svmh9;
   private float m$$SlWf2bTExSgK5kVXHmpE4mCWEXPlEAtTP300edIjbgvNBWuF9tfcJPhowzKqQHW9b5GMNTlucUZpTfZEggKavx4dJXzLxgW1k;
   private static int protectionSeed = -1755886857;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ScaffoldModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      ScaffoldModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$qxx76vbfgTK55ore3vHlnaGu7KvbSPm0MllDQhL12XaxpBlfnyYPfjM1XrW9Sw2lTlkY6GRZ94BHQseYqhA9tXNf9pkEGDMuu = new MioType0557();
      this.m$$bXbQmvMTooEa4Se2sqfxt4aBYP4suGryFK3T7XEDIgAQHtUFH1Mxgl1AgBAMFOtq0MxgDKUKzDQ8ElCqiYSzgSJ5lBvDMAl7U = new MioType0557();
      this.m$$1zJf5loXycmU45aez3jgXBPKWjX9e0D80OEDQujsNZOZLaEYgrKyr2nBMD3zl3rMZIdclYHlGkvcCXZrFbr1aLIAnZPpV8Vqo = new MioType0557();
      this.m$$nk6lYDRo85JuDnF7IwSIfhDMQ7oPogfBudcvO2sRB91jHvtor5B9LR0RGnOtM5WW5JcQnLwQfiKzg89YCoF27d2jp0Z0XxhtR = new MioType0557();
      this.m$$gc2HMR2t04oHFucaMyriih512RIDgDDflJ5PTIldfAOEYP7MeG7U6Hj4wFDwMmeZ0sgOEjb6MjixjPX5BlPV5KYn7y5lnmu3h = new MioType0557();
      this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B = new ArrayList();
      this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      this.m$$SlWf2bTExSgK5kVXHmpE4mCWEXPlEAtTP300edIjbgvNBWuF9tfcJPhowzKqQHW9b5GMNTlucUZpTfZEggKavx4dJXzLxgW1k = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      MioType0093 var10000 = MioClient.m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE;
      MioType0093.MioType0095 var3 = new MioType0093.MioType0095(
         this,
         this.m$$Yd1MjAKC6jkLW4x7TbBZtkqAAavBnUhOcthL8uC6XgjaaM0boy4pLX4IQ3AxPNMYVpi7f83on1pRpgYQPdtwk0ZCgdHMRYvwl,
         this.m$$exToaKSB3YIdK5BuSFmk8FjMwEedBhaX5X929vDECYYxG2Tqc1DjK0Lh0oKMqJcWgusfQzCDgJZ8XnIbtNtYvm8M6TZkJdozM,
         this.m$$QO8UozzWPUABc7udRTF5y8LQcYXx3Bp7oFMDp0RBCJJOHdcnpKmfbMqGJVnBCRN0uHBIoBbkDstQ2XllKqazq1bBBuYNQGmK0,
         this.m$$F2NwcafbOcPH8VFnQBkXsYMomWge68i4g2npB7Bvevo9t6EJakRDBsbwKoqVoglyIzGe3ThcXU7mMsWqhkhd2ckzMd0msPsPP,
         () -> {
            MioType0042 var1x = this.m$$7E3kBIG299jgYV5Cwd6c1Hod6LDR64pIvjMvPSM8ksNNLAs57BO2NNv2sj5MLRwW7zF9PAQPghT0dYXMKiGmiM27ZravkeqIk;
            MioEnum1684 var2x = (MioEnum1684)var1x.getValue();
            boolean var3x = var2x.m$$1nBLRKS5Fs4as13Ax1bQUaYR0Vr63EOZKli8K7R2bZ5M0XPU5LM07aiT8grudzfuWTwJHXo5VDafhuspyUYCHtiytHG4AKoWr();
            return var3x;
         },
         this.m$$rycpJTVnF8HAuwMp69P11cWPkAXEqZeulWAKdqjIHyZOuCvRuwkw0Mkf34RjZ6Pb2iXXWzKS7EOflUMdoTsH76SxG0kZrD6st,
         450
      );
      MioType0093 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
   }

   @Override
   public void onToggle() {
      int var2 = -1036018400;
      MioType0557 var1 = this.m$$qxx76vbfgTK55ore3vHlnaGu7KvbSPm0MllDQhL12XaxpBlfnyYPfjM1XrW9Sw2lTlkY6GRZ94BHQseYqhA9tXNf9pkEGDMuu;
      var1.reset(var2);
      int var4 = -1036018400;
      MioType0557 var3 = this.m$$bXbQmvMTooEa4Se2sqfxt4aBYP4suGryFK3T7XEDIgAQHtUFH1Mxgl1AgBAMFOtq0MxgDKUKzDQ8ElCqiYSzgSJ5lBvDMAl7U;
      var3.reset(var4);
      List var5 = this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B;
      var5.clear();
      this.m$$cFtbWld7tlY99HsTH7jxxLi7VX53f63QqSX0d8mJnv0OpJUxR7u4Cawd17k68mVnYf7QqgFOWJ9Hrk0sGKesqx2S71NgYnxOG = null;
      this.m$$kMAIPsihBENNbFMrgnNoDZuPROoBEhfcA8c4Ezw9xiesH8PGDJGv7BZxAy49jS924bjXZcEDEzLAwrDh1wFuYM4YW5cFUV6Uk = 0;
      this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
   }

   @Override
   public void onEnable() {
      ScaffoldModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         this.m$$T73JxHoubOW08PQQQB7NWyL4oWra8G2fqZKodn6sbrPXbHjLLQiKs8YWcDGhBuwzZ2W9JznVLl2NUwbB09GptXKAtEt7svmh9 = ((Entity)var2).getY();
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      MioType0042 var2 = this.m$$4HR1xUnAw8u9JpbzJzn1ogGjFBujrwXapXKrJ3bAjw3WXdiCKbeOJPb0zGMqLRmy18lkwja18wypymBJqPP3sUf4zrLh5va05;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var5 = 1671698766;
         ScaffoldModule var4 = this;
         var4.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var5);
      }
   }

   @MioContract0703
   private void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(MioType0515 var1) {
      MioType0042 var2 = this.m$$4HR1xUnAw8u9JpbzJzn1ogGjFBujrwXapXKrJ3bAjw3WXdiCKbeOJPb0zGMqLRmy18lkwja18wypymBJqPP3sUf4zrLh5va05;
      Boolean var3 = (Boolean)var2.getValue();
      if (!var3) {
         MioType0515 var4 = var1;
         MioEnum0880 var5 = var4.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ();
         if (var5.m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1()) {
            int var7 = 1671698766;
            ScaffoldModule var6 = this;
            var6.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var7);
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0856 var1) {
      MioType0042 var2 = this.m$$8bivIfkAKFJSStc0jTRZCOnBkQO9ZpdB0FdfQfa6WneMXNQ8gGaPHMW7a4qtWEzZJQmMygxaxwqDRRxo7W82jsveCukN3Cnr3;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!var4.isRiding()) {
            MioType0856 var5 = var1;
            var5.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
      MioType0042 var4 = this.m$$8bivIfkAKFJSStc0jTRZCOnBkQO9ZpdB0FdfQfa6WneMXNQ8gGaPHMW7a4qtWEzZJQmMygxaxwqDRRxo7W82jsveCukN3Cnr3;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         int var6 = -1555323580;
         if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var6)) {
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((Entity)var7).isOnGround()) {
               ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!var8.isRiding()) {
                  ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Box var10000 = ((Entity)var9).getBoundingBox();
                  MioType1362 var10 = var1;
                  double var10001 = var10.m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms();
                  MioType1362 var11 = var1;
                  double var17 = var11.m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj();
                  double var15 = 0.0;
                  double var13 = var10001;
                  Box var12 = var10000;
                  Box var2 = var12.offset(var13, var15, var17);
                  ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  boolean var3 = var19.isSneaking();
                  ClientWorld var38 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  double var10003 = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
                  double var25 = 0.0;
                  double var23 = var10003;
                  double var21 = 0.0;
                  Box var20 = var2;
                  Box var28 = var20.stretch(var21, var23, var25);
                  ClientWorld var27 = var38;
                  if (((CollisionView)var27).isSpaceEmpty(var28)) {
                     if (!var3) {
                        boolean var30 = true;
                        ClientPlayerEntity var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        ((Entity)var29).setSneaking(var30);
                     }

                     double var34 = 0.0;
                     double var32 = 0.0;
                     MioType1362 var31 = var1;
                     var31.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var32, var34);
                  } else if (!var3) {
                     boolean var37 = false;
                     ClientPlayerEntity var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     ((Entity)var36).setSneaking(var37);
                  }

                  return;
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var2 = var1;
      if (!var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         MioType1552.MioType1555 var3 = var1;
         if (var3.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ClickSlotC2SPacket) {
            int var5 = -1036018400;
            MioType0557 var4 = this.m$$nk6lYDRo85JuDnF7IwSIfhDMQ7oPogfBudcvO2sRB91jHvtor5B9LR0RGnOtM5WW5JcQnLwQfiKzg89YCoF27d2jp0Z0XxhtR;
            var4.reset(var5);
         }
      }
   }

   private void m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(int var1) {
      ScaffoldModule var7 = this;
      MioType1530.MioType1531 var6 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
      var6.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var7);
      if (this.m$$SlWf2bTExSgK5kVXHmpE4mCWEXPlEAtTP300edIjbgvNBWuF9tfcJPhowzKqQHW9b5GMNTlucUZpTfZEggKavx4dJXzLxgW1k > 0.0F) {
         int var10 = (-1425737371 ^ var1 >>> 4) - -1566387168 ^ protectionSeed & var1;
         float var9 = this.m$$SlWf2bTExSgK5kVXHmpE4mCWEXPlEAtTP300edIjbgvNBWuF9tfcJPhowzKqQHW9b5GMNTlucUZpTfZEggKavx4dJXzLxgW1k;
         ScaffoldModule var8 = this;
         var8.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var9, var10);
         this.m$$SlWf2bTExSgK5kVXHmpE4mCWEXPlEAtTP300edIjbgvNBWuF9tfcJPhowzKqQHW9b5GMNTlucUZpTfZEggKavx4dJXzLxgW1k = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      }

      ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!var11.isRiding()) {
         int var15 = ((-1195693059 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-1195693059 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1755886840;
         long var13 = 50L;
         MioType0557 var12 = this.m$$nk6lYDRo85JuDnF7IwSIfhDMQ7oPogfBudcvO2sRB91jHvtor5B9LR0RGnOtM5WW5JcQnLwQfiKzg89YCoF27d2jp0Z0XxhtR;
         if (!var12.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var13, var15)) {
            ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((Entity)var16).isOnGround()) {
               MioType0042 var17 = ((AntiCheatModule)NativeBridge.module(AntiCheatModule.class)).m$$I7PDZHF6N3rQPhprVguMHeBcAHBq5pclAtz5l1vF7tR6SKlDwDCd16Z1o5FHX3lb2ZGyVJcjQ802TB2qkh7iuUBL5tBhZpmCs;
               Boolean var18 = (Boolean)var17.getValue();
               if (var18) {
                  return;
               }
            }
         }

         int var19 = (-1645091315 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216;
         if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var19)
            || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.horizontalCollision) {
            ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            this.m$$T73JxHoubOW08PQQQB7NWyL4oWra8G2fqZKodn6sbrPXbHjLLQiKs8YWcDGhBuwzZ2W9JznVLl2NUwbB09GptXKAtEt7svmh9 = ((Entity)var20).getY();
         }

         boolean var78;
         label74: {
            int var22 = (-1892758907 + (~var1 & protectionSeed) ^ var1 >>> 3) - 1566387164;
            ScaffoldModule var21 = this;
            var21.m$$Mhw3FA4yHNEI78ruFHu7kCeml3BUY5tN56CW6EyOK4YWUITThgeFTYtZG6Hvml029rilbpOkoSqygTuqFGmxXL4Hq5HLx8Nz0(var22);
            int var23 = 1922359928;
            int var10001 = (Integer.reverseBytes(var23) ^ var1 - 37) + 43 << 16;
            int var24 = 1922359928;
            int var25 = (var10001 | (Integer.reverseBytes(var24) ^ var1 - 37) + 43 >>> 16) ^ -1755886816;
            int var27 = Integer.reverse(var25) - 37;
            ScaffoldModule var26 = this;
            List var2 = var26.m$$e9I5ZrG0vKCeZvfLXad055QQSg7nGT8XvLBDOk7mPjQTz5iMZNkcFHu5j0Vj4EsnN8Z6bEQ8cvzhmsEyUpfB9gYZKMD4D3XdM(var27);
            List var28 = this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B;
            var28.clear();
            List var30 = var2;
            List var29 = this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B;
            var29.addAll(var30);
            if (this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L
               != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
               ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var10000 = ((PlayerEntity)var31).getInventory();
               int var33 = this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L;
               PlayerInventory var32 = var10000;
               ItemStack var34 = var32.getStack(var33);
               if (!var34.isEmpty()) {
                  var78 = false;
                  break label74;
               }
            }

            var78 = true;
         }

         boolean var3 = var78;
         MioType0042 var35 = this.m$$ZjqX4l6fkxUKu8ydSaBPjN783u9boT1ZQa0QVvtbFiDrch0ZTVA7CQA4LFkLl31t6cIhAiaMw9JmzlfEtIWcjKcJcNNmYuXZ3;
         if (var35.getValue() == MioEnum0681.NONE) {
            ClientPlayerEntity var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var81 = ((LivingEntity)var36).getMainHandStack();
            int var39 = ((-1322203617 + (protectionSeed ^ var1) ^ 38) >>> 10 | (-1322203617 + (protectionSeed ^ var1) ^ 38) << 22) - (var1 << 20) ^ 9685;
            ItemStack var38 = var81;
            ScaffoldModule var37 = this;
            if (var37.m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg(var38, var39) == 0) {
               var3 = true;
            }
         }

         if (var3) {
            List var40 = this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B;
            var40.clear();
         } else {
            List var41 = this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B;
            Iterator var4 = var41.iterator();

            ScaffoldModule var44;
            MioType1551 var45;
            do {
               Iterator var42 = var4;
               if (!var42.hasNext()) {
                  break;
               }

               Iterator var43 = var4;
               MioType1551 var5 = (MioType1551)var43.next();
               var45 = var5;
               var44 = this;
            } while (!var44.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45));

            int var47 = (
                  (((1077357627 ^ protectionSeed + var1) >>> 7 | (1077357627 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                     | (((1077357627 ^ protectionSeed + var1) >>> 7 | (1077357627 ^ protectionSeed + var1) << 25) ^ var1) << 29
               )
               ^ protectionSeed;
            ScaffoldModule var46 = this;
            var46.m$$mGkEfkzKHMigCTorG7ZfISqnBZK6bs8q9L0ddnxCas6Xwlp0SBAQR1qJ4DvQdpmDrkwzGd1BQMRDWkZcGmrfS32tEwpbUkE3M(var47);
            MioType0557 var79 = this.m$$1zJf5loXycmU45aez3jgXBPKWjX9e0D80OEDQujsNZOZLaEYgrKyr2nBMD3zl3rMZIdclYHlGkvcCXZrFbr1aLIAnZPpV8Vqo;
            MioType0042 var48 = this.m$$n7Jf7ueNg14tBnmBLMlBF3SME5oXbxh8g2WOpXU1xnIh3r3Bz9xUKBxRlfSBGaFYaW1Bv8YJINkQyV5A0PAkBqHsqrwZvOQU3;
            Integer var49 = (Integer)var48.getValue();
            long var82 = var49.intValue();
            int var53 = ((1050855736 + var1 >>> 5 | 1050855736 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            long var51 = var82;
            MioType0557 var50 = var79;
            if (var50.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var51, var53)) {
               List var54 = this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B;
               var4 = var54.iterator();

               while (true) {
                  Iterator var55 = var4;
                  if (!var55.hasNext()) {
                     break;
                  }

                  Iterator var56 = var4;
                  MioType1551 var77 = (MioType1551)var56.next();
                  if (var77 != null) {
                     int var58 = (763548368 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
                     MioType1551 var57 = var77;
                     BlockPos var83 = var57.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var58);
                     int var62 = ((1414575487 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (1414575487 - (protectionSeed ^ var1) ^ var1 + 31) << 19)
                        ^ -1755886840;
                     int var61 = this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L;
                     BlockPos var60 = var83;
                     ScaffoldModule var59 = this;
                     if (var59.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var60, var61, var62)) {
                        MioType0042 var63 = this.m$$ZjqX4l6fkxUKu8ydSaBPjN783u9boT1ZQa0QVvtbFiDrch0ZTVA7CQA4LFkLl31t6cIhAiaMw9JmzlfEtIWcjKcJcNNmYuXZ3;
                        MioEnum0681 var80 = (MioEnum0681)var63.getValue();
                        int var84 = this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L;
                        Runnable var66 = () -> {
                           MioType0042 var6x = this.m$$mEKqH9oATlAjxtbHCoxyOmimf8QoOVwZkVFd0km12MyyfKOxXm39blHhYK0OrEs2vOOCvdLBvBxeDClTu2tVa69woiWOAei1D;
                           Boolean var7x = (Boolean)var6x.getValue();
                           if (var7x) {
                              MioType0093 var10000x = MioClient.m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE;
                              int var9x = 40922728;
                              MioType1551 var8x = var77;
                              BlockPos var12x = var8x.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(
                                 var9x
                              );
                              ScaffoldModule var11x = this;
                              MioType0093 var10x = var10000x;
                              var10x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11x, var12x);
                           }

                           boolean var14 = true;
                           MioType1551 var13x = var77;
                           MioType1205 var2x = MioType1205.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                              var13x, var14
                           );
                           int var16x = 1971744835;
                           MioType1205 var15x = var2x;
                           Vec3d var3x = var15x.m$$GWAxwEZ2QqqXoYYlOpMGuZjEutpuWbJ4LMZpYrI8jZjpqtLdXBKZFgZ2xlTsyTNcxrVDO2TatSQofPVkcXX0sOwS5Zbsu9gFk(var16x);
                           ClientPlayerEntity var17x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           double var102 = ((Entity)var17x).getY();
                           ClientPlayerEntity var18x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           double var19x = ((Entity)var18x).getY();
                           float var4x = (float)(var102 - Math.floor(var19x));
                           int var22x = -587240152;
                           MioType1205 var21x = var2x;
                           if (var21x.m$$N7KnZY2fWg238w03wd7WNbXaa4s9OO9qPTnU6cfPi23QMLdWjrLArWvxlQRvVTihfRpdh8UZPWnioWN70af4zkQ29YsG8vw2I(var22x)
                              == Direction.DOWN) {
                              Axis var10001x = Axis.Y;
                              int var24x = 40922728;
                              MioType1551 var23x = var77;
                              BlockPos var25x = var23x.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(
                                 var24x
                              );
                              double var28x = ((Vec3i)var25x).getY();
                              Axis var27x = var10001x;
                              Vec3d var26x = var3x;
                              var3x = var26x.withAxis(var27x, var28x);
                           } else {
                              int var31x = 1141643558;
                              MioType1205 var30x = var2x;
                              VoxelShape var32x = var30x.m$$fytpjVqjROU1C6GueDsOHLpEzujw88joDZ4Pdv97EFUCEUVcyM9Fl5UZnpzgVEPpIvYRzdoC6qBiss7GuCU1lPrKbemSAEhGW(
                                 var31x
                              );
                              if (!var32x.isEmpty()) {
                                 int var34x = 1141643558;
                                 MioType1205 var33x = var2x;
                                 VoxelShape var35x = var33x.m$$fytpjVqjROU1C6GueDsOHLpEzujw88joDZ4Pdv97EFUCEUVcyM9Fl5UZnpzgVEPpIvYRzdoC6qBiss7GuCU1lPrKbemSAEhGW(
                                    var34x
                                 );
                                 double var38x = var4x;
                                 double var36x = var35x.getBoundingBox().maxY;
                                 double var10002 = Math.max(var36x, var38x);
                                 long var40x = 4587366580439587226L;
                                 var10002 -= 0.05;
                                 double var47x = 0.0;
                                 double var45x = var10002;
                                 double var43x = 0.0;
                                 Vec3d var42x = var3x;
                                 var3x = var42x.add(var43x, var45x, var47x);
                              } else {
                                 double var54x = 0.0;
                                 double var52 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
                                 double var50x = 0.0;
                                 Vec3d var49x = var3x;
                                 var3x = var49x.add(var50x, var52, var54x);
                              }
                           }

                           int var57x = -252028213;
                           MioType1551 var56x = var77;
                           if (var56x.m$$4Mx6hDZLXZwaUJPu1IVHu1IRKplgTcYhNpH201ejyRzkOugpYrBDCqtBvrKhz3xblpRmUClfqXxdqm8gyPCrMWXY69j6Ej76o(var57x)) {
                              int var59x = 40922728;
                              MioType1551 var58x = var77;
                              BlockPos var60x = var58x.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(
                                 var59x
                              );
                              var3x = var60x.toCenterPos();
                              int var62x = -587240152;
                              MioType1205 var61x = var2x;
                              var2x = new MioType1205(
                                 var61x.m$$N7KnZY2fWg238w03wd7WNbXaa4s9OO9qPTnU6cfPi23QMLdWjrLArWvxlQRvVTihfRpdh8UZPWnioWN70af4zkQ29YsG8vw2I(var62x),
                                 var3x,
                                 VoxelShapes.fullCube()
                              );
                           }

                           Hand var5x = Hand.MAIN_HAND;
                           int var64x = 957386385;
                           ScaffoldModule var63x = this;
                           if (var63x.m$$9j1RjaBUkWGx676vxI5AiJmg0cXulgHXok5AVpP0EJCF5CwQtMva4Og15LbdPES4moennSnrHSQKmNPO7NckNx3SXwRGg1rKZ(var64x)) {
                              int var66x = -252028213;
                              MioType1551 var65x = var77;
                              if (var65x.m$$4Mx6hDZLXZwaUJPu1IVHu1IRKplgTcYhNpH201ejyRzkOugpYrBDCqtBvrKhz3xblpRmUClfqXxdqm8gyPCrMWXY69j6Ej76o(var66x)) {
                                 int var68x = 235895651;
                                 Hand var67x = var5x;
                                 var5x = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                                    var67x, var68x
                                 );
                                 int var69x = 711019043;
                                 MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var69x);
                              }
                           }

                           int var71 = 40922728;
                           MioType1551 var70x = var77;
                           BlockPos var103 = var70x.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var71);
                           int var73x = -587240152;
                           MioType1205 var72x = var2x;
                           Direction var106 = var72x.m$$N7KnZY2fWg238w03wd7WNbXaa4s9OO9qPTnU6cfPi23QMLdWjrLArWvxlQRvVTihfRpdh8UZPWnioWN70af4zkQ29YsG8vw2I(
                              var73x
                           );
                           MioType0042 var74x = this.m$$NLcBtBLfmgmKneX5ufaMq4voUmmvSoQHOj0uxB8eYw9ac8spUZOo035LJLGkD2fkJW5i6EUVw4cKPIJDblf73jgW3yFmPCBWw;
                           Boolean var75x = (Boolean)var74x.getValue();
                           boolean var10003 = var75x;
                           Hand var80x = var5x;
                           boolean var79x = var10003;
                           Direction var78x = var106;
                           Vec3d var77x = var3x;
                           BlockPos var76x = var103;
                           MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                              var76x, var77x, var78x, var79x, var80x
                           );
                           int var82x = 957386385;
                           ScaffoldModule var81x = this;
                           if (var81x.m$$9j1RjaBUkWGx676vxI5AiJmg0cXulgHXok5AVpP0EJCF5CwQtMva4Og15LbdPES4moennSnrHSQKmNPO7NckNx3SXwRGg1rKZ(var82x)) {
                              int var84x = -252028213;
                              MioType1551 var83x = var77;
                              if (var83x.m$$4Mx6hDZLXZwaUJPu1IVHu1IRKplgTcYhNpH201ejyRzkOugpYrBDCqtBvrKhz3xblpRmUClfqXxdqm8gyPCrMWXY69j6Ej76o(var84x)) {
                                 int var85 = 711019043;
                                 MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var85);
                              }
                           }

                           int var86 = -794544040;
                           if (MioType0626.m$$MmsdzkeANpTLf3d4MAJeGbKs1wUp1oulizaBBbFT7OXpvyKrEW3Nebjw8OYqaGuJd37pv5MdqMBlbca6HIRsgELsnpAze3yUq(var86)) {
                              Vec3d var89 = var3x;
                              MioType1205 var88 = var2x;
                              MioEnum0269 var87 = MioEnum0269.POST;
                              MioEnum0269 var91 = var87.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var88, var89
                              );
                              ScaffoldModule var90 = this;
                              float[] var104 = var90.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var91);
                              int var94 = 877463615;
                              float[] var93 = var104;
                              ScaffoldModule var92 = this;
                              var92.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var93, var94);
                           }

                           int var96 = -1036018400;
                           MioType0557 var95 = this.m$$1zJf5loXycmU45aez3jgXBPKWjX9e0D80OEDQujsNZOZLaEYgrKyr2nBMD3zl3rMZIdclYHlGkvcCXZrFbr1aLIAnZPpV8Vqo;
                           var95.reset(var96);
                           int var98 = -1036018400;
                           MioType0557 var97 = this.m$$bXbQmvMTooEa4Se2sqfxt4aBYP4suGryFK3T7XEDIgAQHtUFH1Mxgl1AgBAMFOtq0MxgDKUKzDQ8ElCqiYSzgSJ5lBvDMAl7U;
                           var97.reset(var98);
                           int var100 = -1036018400;
                           MioType0557 var99 = this.m$$qxx76vbfgTK55ore3vHlnaGu7KvbSPm0MllDQhL12XaxpBlfnyYPfjM1XrW9Sw2lTlkY6GRZ94BHQseYqhA9tXNf9pkEGDMuu;
                           var99.reset(var100);
                        };
                        int var65 = var84;
                        MioEnum0681 var64 = var80;
                        var64.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var65, var66);
                     }
                  }
               }
            }

            int var68 = (((-21297217 ^ var1 + 15) + 20 >>> 20 | (-21297217 ^ var1 + 15) + 20 << 12) ^ protectionSeed) - 15;
            ScaffoldModule var67 = this;
            var67.m$$ulotY08VW0RL5xasJngLZttnUdG9h6xc2VyCZTppgCc2sK5lKqasEhmjZ6zPDUg49eUueE6dURX4W1jQVFjJS0FNaMBFH7ZM1(var68);
            int var72 = (
                  (((486295377 ^ protectionSeed + var1) >>> 7 | (486295377 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                     | (((486295377 ^ protectionSeed + var1) >>> 7 | (486295377 ^ protectionSeed + var1) << 25) ^ var1) << 29
               )
               ^ protectionSeed;
            long var70 = 150L;
            MioType0557 var69 = this.m$$qxx76vbfgTK55ore3vHlnaGu7KvbSPm0MllDQhL12XaxpBlfnyYPfjM1XrW9Sw2lTlkY6GRZ94BHQseYqhA9tXNf9pkEGDMuu;
            if (var69.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var70, var72)) {
               int var74 = ((-620402563 + var1 >>> 5 | -620402563 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
               MioType0557 var73 = this.m$$qxx76vbfgTK55ore3vHlnaGu7KvbSPm0MllDQhL12XaxpBlfnyYPfjM1XrW9Sw2lTlkY6GRZ94BHQseYqhA9tXNf9pkEGDMuu;
               var73.reset(var74);
               List var75 = this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B;
               var75.clear();
            }
         }
      }
   }

   private boolean m$$9j1RjaBUkWGx676vxI5AiJmg0cXulgHXok5AVpP0EJCF5CwQtMva4Og15LbdPES4moennSnrHSQKmNPO7NckNx3SXwRGg1rKZ(int var1) {
      return false;
   }

   private void m$$ulotY08VW0RL5xasJngLZttnUdG9h6xc2VyCZTppgCc2sK5lKqasEhmjZ6zPDUg49eUueE6dURX4W1jQVFjJS0FNaMBFH7ZM1(int var1) {
      int var3 = (-2060293620 ^ var1 << 3) + 9918282 ^ var1;
      int var2 = Integer.reverse(var3) - protectionSeed;
      int var4 = ((-109762151 + (protectionSeed - var1) >>> 6 | -109762151 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var5 = Integer.reverseBytes(var4) ^ protectionSeed;
      if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var5)) {
         AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
         int var7 = (509762580 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         AntiCheatModule var6 = var10000;
         var2 = var6.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var7)
            ? ((-32561785 + var1 >>> 15 | -32561785 + var1 << 17) ^ var1 >>> 4) - protectionSeed
            : MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      }

      int var8 = (((-232645461 ^ var1 + 12) + 19 >>> 19 | (-232645461 ^ var1 + 12) + 19 << 13) ^ protectionSeed) - 12;
      if (!MioType0626.m$$MmsdzkeANpTLf3d4MAJeGbKs1wUp1oulizaBBbFT7OXpvyKrEW3Nebjw8OYqaGuJd37pv5MdqMBlbca6HIRsgELsnpAze3yUq(var8)) {
         List var9 = this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B;
         if (!var9.isEmpty()) {
            MioEnum0269 var11 = MioEnum0269.PRE;
            ScaffoldModule var10 = this;
            float[] var10001 = var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11);
            int var14 = (-1280192577 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
            float[] var13 = var10001;
            ScaffoldModule var12 = this;
            var12.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var13, var14);
         }
      }

      if (this.m$$cFtbWld7tlY99HsTH7jxxLi7VX53f63QqSX0d8mJnv0OpJUxR7u4Cawd17k68mVnYf7QqgFOWJ9Hrk0sGKesqx2S71NgYnxOG != null) {
         int var17 = (-1361488752 ^ var1 >>> 4) - -1566387168 ^ protectionSeed & var1;
         float[] var16 = this.m$$cFtbWld7tlY99HsTH7jxxLi7VX53f63QqSX0d8mJnv0OpJUxR7u4Cawd17k68mVnYf7QqgFOWJ9Hrk0sGKesqx2S71NgYnxOG;
         MioType0626 var15 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
         var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17);
      }

      long var22 = var2;
      int var21 = ((1878336598 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      long var19 = var22;
      MioType0557 var18 = this.m$$bXbQmvMTooEa4Se2sqfxt4aBYP4suGryFK3T7XEDIgAQHtUFH1Mxgl1AgBAMFOtq0MxgDKUKzDQ8ElCqiYSzgSJ5lBvDMAl7U;
      if (var18.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var19, var21)) {
         this.m$$cFtbWld7tlY99HsTH7jxxLi7VX53f63QqSX0d8mJnv0OpJUxR7u4Cawd17k68mVnYf7QqgFOWJ9Hrk0sGKesqx2S71NgYnxOG = null;
      }
   }

   private void m$$mGkEfkzKHMigCTorG7ZfISqnBZK6bs8q9L0ddnxCas6Xwlp0SBAQR1qJ4DvQdpmDrkwzGd1BQMRDWkZcGmrfS32tEwpbUkE3M(int var1) {
      MioType0042 var4 = this.m$$3IELdmrmF5EpD10E0EfINFJ7q9wGEsQHdpuM2Yf5DW7jrKTnm434i1a2ToKLdmld9JQ6iJI40uypiqcWD2ipxNXvYpcVFwqzG;
      boolean var2 = var4.getValue() == ScaffoldModule.MioEnum0182.FAST;
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var6 = ((Entity)var5).getY();
      int var3 = (int)Math.floor(var6);
      if (this.m$$kMAIPsihBENNbFMrgnNoDZuPROoBEhfcA8c4Ezw9xiesH8PGDJGv7BZxAy49jS924bjXZcEDEzLAwrDh1wFuYM4YW5cFUV6Uk == var3) {
         int var8 = ((1888589342 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var1) & 0xFF);
         if (!MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var8)) {
            return;
         }
      }

      int var10 = (-2036715775 + (~var1 & protectionSeed) ^ var1 >>> 3) - 1566387164;
      MioType0431 var9 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      MioType0557 var10000 = var9.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(var10);
      int var14 = ((1645630490 + var1 >>> 5 | 1645630490 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      long var12 = 200L;
      MioType0557 var11 = var10000;
      if (var11.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var12, var14) || !var2) {
         this.m$$kMAIPsihBENNbFMrgnNoDZuPROoBEhfcA8c4Ezw9xiesH8PGDJGv7BZxAy49jS924bjXZcEDEzLAwrDh1wFuYM4YW5cFUV6Uk = var3;
         MioType0042 var15 = this.m$$3IELdmrmF5EpD10E0EfINFJ7q9wGEsQHdpuM2Yf5DW7jrKTnm434i1a2ToKLdmld9JQ6iJI40uypiqcWD2ipxNXvYpcVFwqzG;
         if (var15.getValue() != ScaffoldModule.MioEnum0182.NONE) {
            PlayerInput var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
            if (var16.jump()
               && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.forwardSpeed == 0.0F
               && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.sidewaysSpeed == 0.0F) {
               MioType0042 var17 = this.m$$3IELdmrmF5EpD10E0EfINFJ7q9wGEsQHdpuM2Yf5DW7jrKTnm434i1a2ToKLdmld9JQ6iJI40uypiqcWD2ipxNXvYpcVFwqzG;
               if (var17.getValue() == ScaffoldModule.MioEnum0182.GRIM) {
                  ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (((Entity)var18).isOnGround()) {
                     int var20 = (-881358866 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
                     ScaffoldModule var19 = this;
                     this.m$$SlWf2bTExSgK5kVXHmpE4mCWEXPlEAtTP300edIjbgvNBWuF9tfcJPhowzKqQHW9b5GMNTlucUZpTfZEggKavx4dJXzLxgW1k = var19.m$$oklffBrKHRbhqywtQJ6aG7PbuOUsSDR8nEgPViEf5HT4IrmMCUQSZ5gz0oFsATNr55NI1pJyYkNB2xzYiXCrUzZVv9IcmuxVE(
                        var20
                     );
                     int var21 = ((69147995 + (protectionSeed - var1) >>> 6 | 69147995 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
                     int var22 = Integer.reverseBytes(var21) ^ protectionSeed;
                     float var10001 = Float.intBitsToFloat(var22);
                     int var25 = (int)(165372397L ^ var1 >>> 8);
                     float var24 = var10001;
                     ScaffoldModule var23 = this;
                     var23.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var24, var25);
                  }
               } else if (this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B != null) {
                  if (var2) {
                     MioType1530.MioType1531 var39 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
                     int var26 = (
                           (((-1066238788 ^ protectionSeed + var1) >>> 7 | (-1066238788 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                              | (((-1066238788 ^ protectionSeed + var1) >>> 7 | (-1066238788 ^ protectionSeed + var1) << 25) ^ var1) << 29
                        )
                        ^ protectionSeed;
                     float var29 = Float.intBitsToFloat(var26);
                     ScaffoldModule var28 = this;
                     MioType1530.MioType1531 var27 = var39;
                     var27.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29);
                  }

                  long var30 = 4601237667055665185L;
                  double var37 = 0.0;
                  double var35 = 0.41999998688698;
                  double var33 = 0.0;
                  ClientPlayerEntity var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ((Entity)var32).setVelocity(var33, var35, var37);
               }
            }
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1551 var1) {
      if (var1 == null) {
         return false;
      }

      MioType0042 var4 = this.m$$5JfBnnc4MOaqWBbNN1kjeLfDLjPM3AB0IlMeEE1hRnj3diuZNn2DtoMjCULySu4SWp4GARdKF7S9dsiReEs2PntiIaJek09PH;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         MioType0557 var10000 = this.m$$gc2HMR2t04oHFucaMyriih512RIDgDDflJ5PTIldfAOEYP7MeG7U6Hj4wFDwMmeZ0sgOEjb6MjixjPX5BlPV5KYn7y5lnmu3h;
         int var7 = 85117328;
         MioType0034 var6 = MioClient.m$$bE0Ydkbh2ZAKIAJYbs1bU8jIILcTOJgFSDjZNPlPptjmv8vvpn5hoUMbVlbHEDv2W1xlHA4AY3KxZd1JsID8pqXo0ZHvUezA6;
         long var10001 = var6.m$$P0mEnY2nrFt41E8xLd1JNErAKnNWi1Epy12F5YNrlriVyw8ij0DMQ4XSz2Fmr0EiUJ1TOtou2XVdjIu2szyXLgxIuIvmU9WVM(var7);
         int var11 = -1642444778;
         long var9 = var10001;
         MioType0557 var8 = var10000;
         if (var8.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var9, var11)) {
            int var13 = 40922728;
            MioType1551 var12 = var1;
            BlockPos var25 = var12.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var13);
            int var15 = 303345839;
            MioType0034 var14 = MioClient.m$$bE0Ydkbh2ZAKIAJYbs1bU8jIILcTOJgFSDjZNPlPptjmv8vvpn5hoUMbVlbHEDv2W1xlHA4AY3KxZd1JsID8pqXo0ZHvUezA6;
            int var17 = var14.m$$BWsHe4wFimEln1l4GeV1pxSKgouylhDNhir1iQhPqH2fNYCq5vKbKVskV5qc1IK6SwQTrMh1H896bMBBW23QppSucnG9IoS9J(var15);
            BlockPos var16 = var25;
            Entity var2 = MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17);
            if (var2 != null) {
               int var19 = -1836670382;
               Entity var18 = var2;
               float[] var3 = MioType0626.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(var18, var19);
               int var22 = 877463615;
               float[] var21 = var3;
               ScaffoldModule var20 = this;
               var20.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var21, var22);
               int var24 = -1036018400;
               MioType0557 var23 = this.m$$gc2HMR2t04oHFucaMyriih512RIDgDDflJ5PTIldfAOEYP7MeG7U6Hj4wFDwMmeZ0sgOEjb6MjixjPX5BlPV5KYn7y5lnmu3h;
               var23.reset(var24);
               return true;
            }

            return false;
         }
      }

      return false;
   }

   private void m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(float[] var1, int var2) {
      MioType0042 var3 = this.m$$4HR1xUnAw8u9JpbzJzn1ogGjFBujrwXapXKrJ3bAjw3WXdiCKbeOJPb0zGMqLRmy18lkwja18wypymBJqPP3sUf4zrLh5va05;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         int var5 = (((-88646792 ^ var2 + 14) + 12 >>> 12 | (-88646792 ^ var2 + 14) + 12 << 20) ^ protectionSeed) - 14;
         if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var5)) {
            int var7 = ((859040415 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (859040415 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -1755886840;
            float[] var6 = var1;
            var1 = MioType0626.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var6, var7);
         }

         int var8 = (1690358796 ^ var2 >>> 4) - -1566387168 ^ protectionSeed & var2;
         if (MioType0626.m$$MmsdzkeANpTLf3d4MAJeGbKs1wUp1oulizaBBbFT7OXpvyKrEW3Nebjw8OYqaGuJd37pv5MdqMBlbca6HIRsgELsnpAze3yUq(var8)) {
            int var11 = ((-1206667021 + var2 >>> 5 | -1206667021 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
            float[] var10 = var1;
            MioType0626 var9 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            var9.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10, var11);
            int var14 = (-1247605694 ^ var2 >>> 4) - -1566387168 ^ protectionSeed & var2;
            float[] var13 = var1;
            MioType0626 var12 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var14);
         } else {
            this.m$$cFtbWld7tlY99HsTH7jxxLi7VX53f63QqSX0d8mJnv0OpJUxR7u4Cawd17k68mVnYf7QqgFOWJ9Hrk0sGKesqx2S71NgYnxOG = var1;
         }
      }
   }

   private void m$$Mhw3FA4yHNEI78ruFHu7kCeml3BUY5tN56CW6EyOK4YWUITThgeFTYtZG6Hvml029rilbpOkoSqygTuqFGmxXL4Hq5HLx8Nz0(int var1) {
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var10001 = ((LivingEntity)var6).getMainHandStack();
      int var9 = (((1797127436 ^ var1 + 18) + 14 >>> 14 | (1797127436 ^ var1 + 18) + 14 << 18) ^ protectionSeed) - 18;
      ItemStack var8 = var10001;
      ScaffoldModule var7 = this;
      if (var7.m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg(var8, var9) > 0) {
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var11 = ((PlayerEntity)var10).getInventory();
         this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L = var11.getSelectedSlot();
      } else {
         ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var13 = ((PlayerEntity)var12).getInventory();
         int var2 = var13.getSelectedSlot();
         ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var26 = ((PlayerEntity)var14).getInventory();
         int var16 = var2;
         PlayerInventory var15 = var26;
         var10001 = var15.getStack(var16);
         int var19 = ((1412445829 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (1412445829 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1755886840;
         ItemStack var18 = var10001;
         ScaffoldModule var17 = this;
         int var3 = var17.m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg(var18, var19);

         for (int var4 = 0;
            var4 < (((-2117633732 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-2117633732 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1755886840);
            var4++
         ) {
            ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var28 = ((PlayerEntity)var20).getInventory();
            int var22 = var4;
            PlayerInventory var21 = var28;
            var10001 = var21.getStack(var22);
            int var25 = ((-1951108403 + var1 >>> 5 | -1951108403 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            ItemStack var24 = var10001;
            ScaffoldModule var23 = this;
            int var5 = var23.m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg(var24, var25);
            if (var5 > var3) {
               var2 = var4;
               var3 = var5;
            }
         }

         if (var3 == 0) {
            this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
         } else {
            this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L = var2;
         }
      }
   }

   private int m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg(ItemStack var1, int var2) {
      ItemStack var5 = var1;
      if (var5.getItem() instanceof BlockItem var3) {
         BlockItem var6 = var3;
         Block var27 = var6.getBlock();
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!var7.isSneaking() && var27 == Blocks.POWDER_SNOW) {
            return 0;
         }

         int var10 = (((465605814 ^ var2 + 17) + 18 >>> 18 | (465605814 ^ var2 + 17) + 18 << 14) ^ protectionSeed) - 17;
         BlockItem var9 = var3;
         ScaffoldModule var8 = this;
         if (!var8.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9, var10)) {
            return 0;
         }

         MioType0042 var11 = this.m$$lvfOdy4OipeDSbkWOd4rhT3nm7LyoLsvukHv8sZ5wRz43qsyeciKkbaPPChUxHIUcKQlsxKaV3wOhDEM5BUC0q5Ij6INMNS6d;
         MioEnum1089 var10000 = (MioEnum1089)var11.getValue();
         MioType0042 var12 = this.m$$4HQsB7Utzwpswd7GAyv3nCkRVi2kfyhbxj2MlJdnazUdL2hCajnvugtLgQkmbaAjizwPhcWtACUcu9Y8gRGswGaM1FxEDDGdY;
         Collection var15 = (Collection)var12.getValue();
         Block var14 = var27;
         MioEnum1089 var13 = var10000;
         if (var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15)) {
            int var18 = ((711146546 + (protectionSeed ^ var2) ^ 36) >>> 10 | (711146546 + (protectionSeed ^ var2) ^ 36) << 22) - (var2 << 18) ^ 9685;
            Block var17 = var27;
            ScaffoldModule var16 = this;
            if (!var16.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(var17, var18)) {
               return 1;
            }

            Block var19 = var27;
            BlockState var28 = var19.getDefaultState();
            BlockPos var22 = BlockPos.ORIGIN;
            ClientWorld var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var20 = var28;
            VoxelShape var23 = ((AbstractBlockState)var20).getCollisionShape((BlockView)var21, var22);
            int var29;
            if (MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23)) {
               var29 = ((-2126003140 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-2126003140 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -1755886840;
            } else {
               int var24 = -2099254879;
               int var30 = (Integer.reverseBytes(var24) ^ var2 - 37) + 43 << 16;
               int var25 = -2099254879;
               int var26 = (var30 | (Integer.reverseBytes(var25) ^ var2 - 37) + 43 >>> 16) ^ -1755886816;
               var29 = Integer.reverse(var26) - 37;
            }

            return var29;
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   private boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(BlockItem var1, int var2) {
      int var4 = ((1732569040 + (protectionSeed ^ var2) ^ 35) >>> 10 | (1732569040 + (protectionSeed ^ var2) ^ 35) << 22) - (var2 << 15) ^ 2421;
      int var3 = MioType0744.m$$2lbJh2rtoTas6dPD01DrOUB73A6nmGMZEvj3XkidlhgLlYpEyhRHuKEfXnCw2pAtK6YetpxiynFJhhYvRY1Uf54clDYscUSTS(var4);
      BlockItem var5 = var1;
      return !(var5.getBlock() instanceof FallingBlock) || var3 <= 1;
   }

   private float[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0269 var1) {
      if (var1 == MioEnum0269.PRE) {
         List var7 = this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B;
         if (!var7.isEmpty()) {
            List var8 = this.m$$EEFMNzTAjzrlZU38J9FvZFzLmNi2vPxBFpmUTk1ZQh5Wbicr758qd8XDi2qoYCnv99mszJv3P0gNPAonbnYtGSS207yFHEt3B;
            MioType1551 var78 = (MioType1551)var8.getFirst();
            boolean var10 = true;
            MioType1551 var9 = var78;
            MioType1205 var77 = MioType1205.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
            short var79 = 23704;
            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var3 = ((Entity)var11).getEyePos();
            int var12 = -1555323580;
            if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var12)) {
               int var14 = -1769742260;
               MioType0332 var13 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
               var3 = var13.m$$g8e7UsiZm1fC2rXcpcZkZIOVjgm9vU0a1CQhGxBjTfmSJvzxJvpPvfqbN2O6d19fuXcvHg9K83BYc1ASjDi38zNLg7QLcmxu8(var14);
            }

            int var16 = 1971744835;
            MioType1205 var15 = var77;
            Vec3d var10001 = var15.m$$GWAxwEZ2QqqXoYYlOpMGuZjEutpuWbJ4LMZpYrI8jZjpqtLdXBKZFgZ2xlTsyTNcxrVDO2TatSQofPVkcXX0sOwS5Zbsu9gFk(var16);
            int var18 = 1141643558;
            MioType1205 var17 = var77;
            VoxelShape var19 = var17.m$$fytpjVqjROU1C6GueDsOHLpEzujw88joDZ4Pdv97EFUCEUVcyM9Fl5UZnpzgVEPpIvYRzdoC6qBiss7GuCU1lPrKbemSAEhGW(var18);
            double var10003;
            if (var19.isEmpty()) {
               var10003 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
            } else {
               int var21 = 1141643558;
               MioType1205 var20 = var77;
               VoxelShape var22 = var20.m$$fytpjVqjROU1C6GueDsOHLpEzujw88joDZ4Pdv97EFUCEUVcyM9Fl5UZnpzgVEPpIvYRzdoC6qBiss7GuCU1lPrKbemSAEhGW(var21);
               long var23 = 4576918229304087675L;
               var10003 = var22.getBoundingBox().maxY - 0.01;
            }

            double var30 = 0.0;
            double var28 = var10003;
            double var26 = 0.0;
            Vec3d var25 = var10001;
            Vec3d var33 = var25.add(var26, var28, var30);
            Vec3d var32 = var3;
            float[] var4 = MioType0626.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var32, var33);
            int var34 = -1661869041;
            if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var34)) {
               int var35 = -1555323580;
               if (!MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var35)) {
                  ClientPlayerEntity var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  float var80 = ((Entity)var36).getYaw();
                  long var37 = 4607182418800017408L;
                  double var41 = 1.0;
                  Input var40 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
                  float var39 = var80;
                  double[] var5 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var39, var40, var41
                  );
                  double var81 = var5[1];
                  double var45 = var5[0];
                  double var43 = var81;
                  double var47 = Math.atan2(var43, var45);
                  double var82 = Math.toDegrees(var47);
                  long var49 = 4643457506423603200L;
                  float var6 = (float)(var82 - 270.0);
                  float var52 = var4[0];
                  float var51 = var6;
                  float var83 = MathHelper.angleBetween(var51, var52);
                  int var53 = 1114636288;
                  if (var83 < 60.0F) {
                     var4[0] = var6;
                  }
               }
            }

            int var54 = -1555323580;
            if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var54)) {
               int var55 = -1661869041;
               if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var55)) {
                  float var84 = var4[0];
                  ThreadLocalRandom var85 = ThreadLocalRandom.current();
                  byte var57 = 8;
                  ThreadLocalRandom var56 = var85;
                  var4[0] = var84
                     + var56.nextInt(var57)
                        * AntiCheatModule.m$$SffF3bMyZBrql7ZIrTAI7JEOJCVHGBUfDIW4SfQNQPmsy7uJeU4XOvALnAxv8K2NEedLTbcpuwqzElstg3cYUQuVL7l6CZC6f;
               }
            }

            int var59 = -1036018400;
            MioType0557 var58 = this.m$$bXbQmvMTooEa4Se2sqfxt4aBYP4suGryFK3T7XEDIgAQHtUFH1Mxgl1AgBAMFOtq0MxgDKUKzDQ8ElCqiYSzgSJ5lBvDMAl7U;
            var58.reset(var59);
            return var4;
         }
      }

      Vec3d var10000 = var1.m$$GgYHLoEQ7DpmmyWIWaLmaT1HuFAwN5zzXgcEm8ZOT5URizPth9HdvMX9SikfyAjVh9Enb3ToriHBlyszbryNEWq2U7foSf6JC;
      int var61 = 1141643558;
      MioType1205 var60 = var1.m$$leEHonhkNzzOs9iyLGFrVe1pPDujn1PaldUBHMCFo9Km98YqzIGFCsY1Yh6XiIRiFbBb0OU2YIu4L1E32HeMH2r9Yfu28CVpw;
      VoxelShape var62 = var60.m$$fytpjVqjROU1C6GueDsOHLpEzujw88joDZ4Pdv97EFUCEUVcyM9Fl5UZnpzgVEPpIvYRzdoC6qBiss7GuCU1lPrKbemSAEhGW(var61);
      double var10002;
      if (var62.isEmpty()) {
         var10002 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      } else {
         int var64 = 1141643558;
         MioType1205 var63 = var1.m$$leEHonhkNzzOs9iyLGFrVe1pPDujn1PaldUBHMCFo9Km98YqzIGFCsY1Yh6XiIRiFbBb0OU2YIu4L1E32HeMH2r9Yfu28CVpw;
         VoxelShape var65 = var63.m$$fytpjVqjROU1C6GueDsOHLpEzujw88joDZ4Pdv97EFUCEUVcyM9Fl5UZnpzgVEPpIvYRzdoC6qBiss7GuCU1lPrKbemSAEhGW(var64);
         long var66 = 4576918229304087675L;
         var10002 = var65.getBoundingBox().maxY - 0.01;
      }

      double var73 = 0.0;
      double var71 = var10002;
      double var69 = 0.0;
      Vec3d var68 = var10000;
      Vec3d var2 = var68.add(var69, var71, var73);
      int var76 = 628622988;
      Vec3d var75 = var2;
      return MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var75, var76);
   }

   private List m$$e9I5ZrG0vKCeZvfLXad055QQSg7nGT8XvLBDOk7mPjQTz5iMZNkcFHu5j0Vj4EsnN8Z6bEQ8cvzhmsEyUpfB9gYZKMD4D3XdM(int var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var5 = ((Entity)var4).getBoundingBox();
      Vec3d var2 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
      MioType0042 var6 = this.m$$z2rKr8wum5AAJawfSOihnISLIaHcCVGmkKhxA8jRMBsZ1QyT2GAt6szdf2gI9yy4ilbVVnHQAyteRxDVirXxiYcAuX4C7BDqq;
      Boolean var7 = (Boolean)var6.getValue();
      if (var7) {
         double var10 = this.m$$T73JxHoubOW08PQQQB7NWyL4oWra8G2fqZKodn6sbrPXbHjLLQiKs8YWcDGhBuwzZ2W9JznVLl2NUwbB09GptXKAtEt7svmh9;
         Axis var9 = Axis.Y;
         Vec3d var8 = var2;
         var2 = var8.withAxis(var9, var10);
      }

      ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var12).hasVehicle()) {
         ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Entity var14 = ((Entity)var13).getVehicle();
         Box var15 = var14.getBoundingBox();
         var2 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15);
      }

      ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      boolean var10000;
      if (((Entity)var16).hasVehicle()) {
         ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var10000 = ((Entity)var17).getVehicle().groundCollision;
      } else {
         var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.groundCollision;
      }

      boolean var3 = var10000;
      int[] var29 = ScaffoldModuleEnumSwitches.m$$jtyh5Pq6qzAE1ejYuLILRPHGpYvjgQ7cHewdZGbZvC2u5vKA633MYdUzn7AOeQjc0tyr1JxqktyrFjhDJ1tWW69unoLh9BVj2;
      MioType0042 var18 = this.m$$7E3kBIG299jgYV5Cwd6c1Hod6LDR64pIvjMvPSM8ksNNLAs57BO2NNv2sj5MLRwW7zF9PAQPghT0dYXMKiGmiM27ZravkeqIk;
      MioEnum1684 var19 = (MioEnum1684)var18.getValue();
      List var30;
      switch (var29[var19.ordinal()]) {
         case 1:
            boolean var22 = var3;
            Vec3d var21 = var2;
            ScaffoldModule var20 = this;
            MioType1551 var24 = var20.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var21, var22);
            ScaffoldModule var23 = this;
            var30 = var23.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var24);
            break;
         case 2:
            int var28 = ((-108020515 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var1) & 0xFF);
            boolean var27 = var3;
            Vec3d var26 = var2;
            ScaffoldModule var25 = this;
            var30 = var25.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var26, var27, var28);
            break;
         default:
            throw new MatchException(null, null);
      }

      return var30;
   }

   private List m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1551 var1) {
      List var10000;
      if (var1 == null) {
         var10000 = Collections.emptyList();
      } else {
         MioType1551 var2 = var1;
         var10000 = Collections.singletonList(var2);
      }

      return var10000;
   }

   private MioType1551 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Vec3d var1, boolean var2) {
      BlockPos var3 = null;
      Vec3d var12 = var1;
      float var10001 = (float)var12.getY();
      int var15 = 234569576;
      float var14 = var10001;
      ScaffoldModule var13 = this;
      double var4 = var13.m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl(var14, var15);
      int var6 = 0;

      while (true) {
         float var10000 = var6;
         MioType0042 var16 = this.m$$i6VYXAu9vOAx8wnZmYQ13f4YFYelIk8AvsUyTIG1folhejHIt7Ld4nkozEL7SFIS9XtpPE2ErrHOcrK2p2a0lxZYP9KqNWMQB;
         Float var17 = (Float)var16.getValue();
         var10001 = var17;
         int var18 = 1065353216;
         if (!(var10000 < var10001 + 1.0F)) {
            break;
         }

         label76: {
            int var19 = -1661869041;
            if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var19)) {
               ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (((Entity)var20).isOnGround()) {
                  break label76;
               }
            }

            if (var6 > 0) {
               break;
            }
         }

         label71: {
            double var23 = var4;
            Axis var22 = Axis.Y;
            Vec3d var21 = var1;
            Vec3d var69 = var21.withAxis(var22, var23);
            int var25 = -1090480562;
            Vec3d var74 = MioType0342.m$$br9kyv3vT1sxwYXzlfLmRyBuWiFHTby3qK5dlzSNhFC0A1y79p4oW5kuWepBbyAZCMHMCSWigZO0liCRIzcFpRvCubYD0BWhA(var25);
            double var27 = var6;
            Vec3d var26 = var74;
            Vec3d var30 = var26.multiply(var27);
            Vec3d var29 = var69;
            Vec3d var31 = var29.add(var30);
            var3 = BlockPos.ofFloored((Position)var31);
            int var33 = -684393245;
            ScaffoldModule var32 = this;
            if (!var32.m$$i0PBrfkfB5bU103fhE9faYtQ5PZqWTkFxinsY90hfuu0OI26AB0QZAIzl9nyUbBxjFYZIdm6AygOZ3Abh4y0OQqYHrUkUhqa5(var33)) {
               if (var2) {
                  break label71;
               }

               MioType0042 var34 = this.m$$z2rKr8wum5AAJawfSOihnISLIaHcCVGmkKhxA8jRMBsZ1QyT2GAt6szdf2gI9yy4ilbVVnHQAyteRxDVirXxiYcAuX4C7BDqq;
               Boolean var35 = (Boolean)var34.getValue();
               if (var35) {
                  break label71;
               }
            }

            BlockPos var37 = var3;
            ClientWorld var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var38 = ((World)var36).getBlockState(var37);
            if (!((AbstractBlockState)var38).isReplaceable()) {
               BlockPos var39 = var3;
               var3 = var39.up();
            }
         }

         int var43 = 1376693443;
         int var42 = this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L;
         BlockPos var41 = var3;
         ScaffoldModule var40 = this;
         if (var40.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var41, var42, var43)) {
            break;
         }

         var3 = null;
         var6++;
      }

      if (var3 == null) {
         return null;
      }

      int var44 = -561111701;
      boolean var46 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var44);
      BlockPos var45 = var3;
      Direction var67 = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var45, var46);
      if (var67 != null) {
         int var49 = -819188856;
         Direction var48 = var67;
         BlockPos var47 = var3;
         return MioType1551.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var47, var48, var49);
      }

      MioType0042 var50 = this.m$$NLcBtBLfmgmKneX5ufaMq4voUmmvSoQHOj0uxB8eYw9ac8spUZOo035LJLGkD2fkJW5i6EUVw4cKPIJDblf73jgW3yFmPCBWw;
      Boolean var51 = (Boolean)var50.getValue();
      if (var51) {
         Vec3d var52 = var1;
         BlockPos var53 = BlockPos.ofFloored((Position)var52);
         BlockPos var72 = var53.down();
         int var55 = 1232684240;
         BlockPos var54 = var72;
         return MioType1551.m$$5FS3sZeuZj06XUyLAkQl4IDXl3QmIgpNrTBwsa7ryjgUuGMY0v2edK8MKZeD0JJwB1vLuSAWmLPZglJ2HC09LWFAkAzQVB2S2(var54, var55);
      }

      for (int var7 = 1; var7 < 3; var7++) {
         for (Direction var11 : Direction.values()) {
            if (var11 != Direction.UP) {
               int var58 = var7;
               Direction var57 = var11;
               BlockPos var56 = var3;
               BlockPos var70 = var56.offset(var57, var58);
               int var59 = -561111701;
               boolean var61 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var59);
               BlockPos var60 = var70;
               Direction var68 = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var60, var61);
               if (var68 != null) {
                  Direction var63 = var11;
                  BlockPos var62 = var3;
                  var70 = var62.offset(var63);
                  int var66 = -819188856;
                  Direction var65 = var68;
                  BlockPos var64 = var70;
                  return MioType1551.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var64, var65, var66);
               }
            }
         }
      }

      return null;
   }

   private List m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Vec3d var1, boolean var2, int var3) {
      MioType0042 var13 = this.m$$FQCTp0s3HhCggcV8NeIgcVOfW9C7IqfLlUCGATb1qPCNPe9Pg7sNc1HUsbQlmLUcOHif4kOqW79V9ZWYSFDaKrP3f20GZc9Bv;
      Integer var14 = (Integer)var13.getValue();
      int var4 = var14 - 1;
      ArrayList var5 = new ArrayList();
      Vec3d var15 = var1;
      float var10001 = (float)var15.getY();
      int var18 = ((-836249550 + var3 >>> 15 | -836249550 + var3 << 17) ^ var3 >>> 4) - protectionSeed;
      float var17 = var10001;
      ScaffoldModule var16 = this;
      double var6 = var16.m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl(var17, var18);

      for (int var8 = -var4; var8 <= var4; var8++) {
         for (int var9 = -var4; var9 <= var4; var9++) {
            double var70 = var8;
            Vec3d var19 = var1;
            double var10002 = -var19.getY() + var6;
            double var25 = var9;
            double var23 = var10002;
            double var21 = var70;
            Vec3d var20 = var1;
            Vec3d var27 = var20.add(var21, var23, var25);
            BlockPos var10 = BlockPos.ofFloored((Position)var27);
            int var29 = (-1635555418 + (~var3 & protectionSeed) ^ var3 >>> 3) - 1566387164;
            ScaffoldModule var28 = this;
            if (var28.m$$i0PBrfkfB5bU103fhE9faYtQ5PZqWTkFxinsY90hfuu0OI26AB0QZAIzl9nyUbBxjFYZIdm6AygOZ3Abh4y0OQqYHrUkUhqa5(var29)) {
               BlockPos var31 = var10;
               ClientWorld var30 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               BlockState var32 = ((World)var30).getBlockState(var31);
               if (!((AbstractBlockState)var32).isReplaceable()) {
                  BlockPos var33 = var10;
                  var10 = var33.up();
               }
            }

            int var71 = this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L;
            int var34 = -1342523341;
            int var10003 = (Integer.reverseBytes(var34) ^ var3 - 37) + 43 << 16;
            int var35 = -1342523341;
            int var36 = (var10003 | (Integer.reverseBytes(var35) ^ var3 - 37) + 43 >>> 16) ^ -1755886816;
            int var40 = Integer.reverse(var36) - 37;
            int var39 = var71;
            BlockPos var38 = var10;
            ScaffoldModule var37 = this;
            if (var37.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var38, var39, var40)) {
               int var41 = ((-1302356921 + (protectionSeed - var3) >>> 6 | -1302356921 + (protectionSeed - var3) << 26) ^ protectionSeed + var3) - var3;
               int var42 = Integer.reverseBytes(var41) ^ protectionSeed;
               boolean var44 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var42);
               BlockPos var43 = var10;
               Direction var11 = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var43, var44);
               MioType0042 var45 = this.m$$NLcBtBLfmgmKneX5ufaMq4voUmmvSoQHOj0uxB8eYw9ac8spUZOo035LJLGkD2fkJW5i6EUVw4cKPIJDblf73jgW3yFmPCBWw;
               Boolean var46 = (Boolean)var45.getValue();
               if (var46) {
                  var11 = null;
               }

               if (var11 == null) {
                  MioType0042 var47 = this.m$$NLcBtBLfmgmKneX5ufaMq4voUmmvSoQHOj0uxB8eYw9ac8spUZOo035LJLGkD2fkJW5i6EUVw4cKPIJDblf73jgW3yFmPCBWw;
                  Boolean var48 = (Boolean)var47.getValue();
                  if (!var48) {
                     continue;
                  }
               }

               BlockPos var49 = var10;
               Vec3d var10000 = var49.toCenterPos();
               int var52 = ((393436438 + var3 >>> 5 | 393436438 + var3 << 27) ^ var3 >>> 8) - protectionSeed;
               Vec3d var51 = var1;
               Vec3d var50 = var10000;
               float var12 = MioType0527.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
                  var50, var51, var52
               );
               ScaffoldModule.MioType0181 var54 = new ScaffoldModule.MioType0181(var10, var11, var12);
               ArrayList var53 = var5;
               var53.add(var54);
            }
         }
      }

      ArrayList var55 = var5;
      Stream var67 = var55.stream();
      Function<ScaffoldModule.MioType0181, Float> lambdaLocal56 = ScaffoldModule.MioType0181::c;
      Comparator var58 = Comparator.comparing(lambdaLocal56);
      Stream var57 = var67;
      var67 = var57.sorted(var58);
      Function<ScaffoldModule.MioType0181, MioType1551> lambdaLocal60 = ScaffoldModule.MioType0181::m$$lZ1LLBEEwo4z2a5moO8j2FAX4sNaA7R1AM1owO9U9goT3L5heJJnnKwwY7Vj9Rrji0KNcEDXAdxbpUKTc0QIVMApQtSq7adf9;
      Stream var59 = var67;
      var67 = var59.map(lambdaLocal60);
      MioType0042 var61 = this.m$$sJ3Irt400dqAMmLXyzHz8ukOzaVWBHtWtovCBdmiV2P8DeEd8SZJpYXx26HFsuUlhvrX83WmGIOQRfU0FlDTCgFeUwO9Eln0p;
      Integer var62 = (Integer)var61.getValue();
      long var64 = var62.intValue();
      Stream var63 = var67;
      Stream var66 = var63.limit(var64);
      return var66.toList();
   }

   private double m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl(float var1, int var2) {
      ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var3 = ((Entity)var22).getBoundingBox();
      ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      boolean var4 = ((Entity)var23).isOnGround();
      ClientPlayerEntity var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var24).hasVehicle()) {
         ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Entity var26 = ((Entity)var25).getVehicle();
         var3 = var26.getBoundingBox();
         ClientPlayerEntity var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Entity var28 = ((Entity)var27).getVehicle();
         var4 = var28.isOnGround();
      }

      double var5 = var3.minX;
      double var7 = var3.minZ;
      double var9 = var3.maxX;
      double var11 = var3.maxZ;
      ArrayList var13 = new ArrayList();
      Box var29 = var3;
      Vec3d var10001 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29);
      double var32 = var1;
      Axis var31 = Axis.Y;
      Vec3d var30 = var10001;
      Vec3d var35 = var30.withAxis(var31, var32);
      ArrayList var34 = var13;
      var34.add(var35);
      if (var4) {
         var10001 = new Vec3d(var5, var1, var7);
         Vec3d var10002 = new Vec3d(var9, var1, var7);
         Vec3d var10003 = new Vec3d(var5, var1, var11);
         Vec3d var39 = new Vec3d(var9, var1, var11);
         Vec3d var38 = var10003;
         Vec3d var37 = var10002;
         Vec3d var36 = var10001;
         List var41 = List.of(var36, var37, var38, var39);
         ArrayList var40 = var13;
         var40.addAll(var41);
      }

      long var42 = -4571373524106608640L;
      double var14 = -999.0;
      ArrayList var44 = var13;
      Iterator var16 = var44.iterator();

      while (true) {
         Iterator var45 = var16;
         if (!var45.hasNext()) {
            return var14;
         }

         Iterator var46 = var16;
         Vec3d var17 = (Vec3d)var46.next();
         double var10005 = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
         double var52 = 0.0;
         double var50 = var10005;
         double var48 = 0.0;
         Vec3d var47 = var17;
         MioType0462.MioType0463 var10000 = new MioType0462.MioType0463(var17, var47.add(var48, var50, var52));
         ClientPlayerEntity var54 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Entity recoveredEntityResult$0;
         if (((Entity)var54).hasVehicle()) {
            ClientPlayerEntity var55 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            recoveredEntityResult$0 = ((Entity)var55).getVehicle();
         } else {
            recoveredEntityResult$0 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         }

         Object var57 = recoveredEntityResult$0;
         MioType0462.MioType0463 var56 = var10000;
         MioType0462.MioType0463 var58 = var56.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(
            (Entity)var57
         );
         MioType0462 var18 = var58.m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR();
         MioType0462 var59 = var18;
         BlockHitResult var19 = MioType0744.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var59);
         BlockHitResult var60 = var19;
         double var73;
         if (var60.getType() == Type.MISS) {
            Vec3d var61 = var17;
            double var72 = var61.getY();
            long var62 = 4607182418800017408L;
            var73 = var72 - 1.0;
         } else {
            BlockHitResult var64 = var19;
            Vec3d var65 = ((HitResult)var64).getPos();
            double var74 = var65.getY();
            long var66 = 4576918229175238656L;
            var73 = var74 - 0.01F;
         }

         double var20 = var73;
         double var70 = var20;
         double var68 = var14;
         var14 = Math.max(var68, var70);
      }
   }

   private boolean m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(BlockPos var1, int var2, int var3) {
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var10000 = ((PlayerEntity)var7).getInventory();
      int var10001;
      if (var2 == MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var9 = ((PlayerEntity)var8).getInventory();
         var10001 = var9.getSelectedSlot();
      } else {
         var10001 = var2;
      }

      int var11 = var10001;
      PlayerInventory var10 = var10000;
      ItemStack var4 = var10.getStack(var11);
      ItemStack var12 = var4;
      if (var12.getItem() instanceof BlockItem var5) {
         BlockItem var13 = var5;
         Block var36 = var13.getBlock();
         int var16 = 990392583 - (1755886856 | var3) ^ var3 >>> 1;
         Block var15 = var36;
         ScaffoldModule var14 = this;
         if (var14.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(var15, var16)) {
            BlockItem var17 = var5;
            Block var18 = var17.getBlock();
            BlockState var35 = var18.getDefaultState();
            BlockPos var21 = var1;
            ClientWorld var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var19 = var35;
            if (!((AbstractBlockState)var19).canPlaceAt((WorldView)var20, var21)) {
               return false;
            }
         }

         BlockItem var22 = var5;
         Block var37 = var22.getBlock();
         MioType0042 var23 = this.m$$5JfBnnc4MOaqWBbNN1kjeLfDLjPM3AB0IlMeEE1hRnj3diuZNn2DtoMjCULySu4SWp4GARdKF7S9dsiReEs2PntiIaJek09PH;
         Boolean var24 = (Boolean)var23.getValue();
         boolean var28 = var24;
         boolean var27 = true;
         Block var26 = var37;
         BlockPos var25 = var1;
         return MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25, var26, var27, var28);
      } else {
         MioType0042 var29 = this.m$$5JfBnnc4MOaqWBbNN1kjeLfDLjPM3AB0IlMeEE1hRnj3diuZNn2DtoMjCULySu4SWp4GARdKF7S9dsiReEs2PntiIaJek09PH;
         Boolean var30 = (Boolean)var29.getValue();
         boolean var10002 = var30;
         int var34 = ((597127761 - (protectionSeed ^ var3) ^ var3 + 31) >>> 13 | (597127761 - (protectionSeed ^ var3) ^ var3 + 31) << 19) ^ -1755886840;
         boolean var33 = var10002;
         boolean var32 = true;
         BlockPos var31 = var1;
         return MioType1431.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var31, var32, var33, var34);
      }
   }

   private boolean m$$i0PBrfkfB5bU103fhE9faYtQ5PZqWTkFxinsY90hfuu0OI26AB0QZAIzl9nyUbBxjFYZIdm6AygOZ3Abh4y0OQqYHrUkUhqa5(int var1) {
      if (this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L
         == MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
         return false;
      }

      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var10000 = ((PlayerEntity)var4).getInventory();
      int var6 = this.m$$boHZLP1LdE52Ox4rn8KOgRhgqd60mapgI5yk76eJGQp4IfZv2zY1yzU8YK1F7mUS6IPCvH8yNgemLWBUL3bWFKfA1jqrXhV4L;
      PlayerInventory var5 = var10000;
      ItemStack var7 = var5.getStack(var6);
      if (var7.getItem() instanceof BlockItem var2) {
         BlockItem var8 = var2;
         Block var10001 = var8.getBlock();
         int var11 = (-375793315 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         Block var10 = var10001;
         ScaffoldModule var9 = this;
         if (var9.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(var10, var11)) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(Block var1, int var2) {
      return !((MioContract1964)var1).isCollidable();
   }

   private float m$$oklffBrKHRbhqywtQJ6aG7PbuOUsSDR8nEgPViEf5HT4IrmMCUQSZ5gz0oFsATNr55NI1pJyYkNB2xzYiXCrUzZVv9IcmuxVE(int var1) {
      RegistryEntry var3 = EntityAttributes.JUMP_STRENGTH;
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      EntityAttributeInstance var4 = ((LivingEntity)var2).getAttributeInstance(var3);
      return (float)var4.getBaseValue();
   }

   private void m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(float var1, int var2) {
      RegistryEntry var4 = EntityAttributes.JUMP_STRENGTH;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      EntityAttributeInstance var10000 = ((LivingEntity)var3).getAttributeInstance(var4);
      double var6 = var1;
      EntityAttributeInstance var5 = var10000;
      var5.setBaseValue(var6);
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u000f\r\u00b9\u00c8\u001c\u00dcE}",
         "\u0012\u0098\u001e\bn\u00aaW\u0012\u00b2a\u00db\u00d4\u0092\u00e1\u0019\u00e4\u0081\u00d9{\u0018\u00cd\u00b9\u00e8\u000e\u00a9V\u00d6~\u00feV\u00fa\u00a9~\u00ad\u0000"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         2899248190884318709L,
         9038580171821898495L,
         8673717795264980927L,
         -5911281830279514186L,
         5176233392007473790L,
         -4528925897028209365L,
         -5761877933597047670L,
         -880607059558047703L,
         193173199086823492L,
         -4222994715730777539L,
         209711648210409166L,
         -5890519920129574427L,
         -238581676056002621L,
         -3455109210402163738L,
         -1354227171498505441L,
         7960548605175232121L,
         -584418154049026756L,
         -6451191286994793677L,
         -4336561443390888850L,
         -8690710008213688330L,
         -1501731502607987258L,
         -2423307082885017805L,
         5751427063049724331L,
         6223656782548008704L,
         -3398764490711708673L,
         8120567388051074998L,
         -749517757623049264L,
         2905353318675678967L,
         -1918232546338100951L,
         -4930417470171248277L,
         5932680830072537158L,
         2216867218723280237L,
         8087620104159628705L,
         1005144083552681469L,
         6431566642540658060L,
         8420926427016451144L,
         7648545794887888889L,
         -7660726972557282631L,
         -3669306073812954472L,
         6015097441456674867L,
         6925559424019706189L,
         -5450939927147695972L,
         677398191341512957L,
         8339515585755983299L,
         -2895212191153409223L,
         -847515675093591963L,
         -7169254102302196981L,
         2194848068473809185L,
         9188110198334134611L,
         7267723638785356213L,
         3043839396566523103L,
         6554152853920471625L,
         -4553864838975653506L,
         -2949694732710630924L,
         -7041107223020928008L,
         9203327468951749585L,
         -7235732998151815792L,
         -6148043218667880324L,
         1124423959580655916L,
         -1944558830373824750L,
         2270845941408679707L,
         -7055762600463573050L,
         -3201743189725881294L,
         -6945241979371132047L,
         -9069118117149897533L,
         8602411137218983737L,
         -6059381997307932095L,
         -1107591424091516263L,
         7471261138272949174L,
         -887153230986357360L,
         -2170613054112888921L,
         7289044010343837108L,
         -5716838804116160779L,
         2365937679111472809L,
         -982555142606852775L,
         -4913204148918253925L,
         -8945780140773151343L,
         -152645646975368757L,
         6381832195893676419L,
         7811165121712825044L,
         -8333222707810480571L,
         -8013599306607490434L,
         3960619719972258047L,
         7796569190026188698L,
         3520300225727176017L,
         6273695502309119903L,
         7320849804816212330L,
         5714517542975110451L,
         7228844411462073241L,
         -919709981405880247L,
         -3438318510164393412L,
         -6703553329526631098L,
         -21055576784515992L,
         1720467186886833411L,
         8468988204552051381L,
         342276834770034278L,
         -6084967329509615878L,
         8446925000737516455L,
         -3889916878378618221L,
         6262701104597263425L,
         -3153301739191241754L,
         1942008442214802889L,
         -4757356857464462554L,
         -1581732467454428814L,
         1205012364407587281L,
         5366684259146877575L,
         -3946421824493922382L,
         4903904991059040494L,
         1122111386148192576L,
         4064982272218987790L,
         632029548313616503L,
         390946620840661547L,
         6979784463777508607L,
         -3259834718159919566L,
         310722808286714303L,
         1150471037699098911L,
         -573606661217125252L,
         2715707943691405477L,
         4732355737514802674L,
         5439719555200745369L,
         7471906827885811491L,
         -8247564460906593796L,
         -8290767379647440611L,
         4034322585803413088L,
         7109587069415002518L,
         -6118881695332018801L,
         -8628288853366149869L,
         4567073303881997982L,
         4771663686293062791L,
         -4101217041511307412L,
         2952282800590761190L,
         -5516435017662250811L,
         -8579298064836117132L,
         -6673790773292905345L,
         4563886417481101371L,
         2022261229305731438L,
         -202609940343688668L,
         5383251989483232599L,
         7787749838318222856L,
         5804874806775236909L,
         2498094546377040940L,
         2895025340273482848L,
         3563345274166695876L,
         -5707650191669170348L,
         -3924367363944495695L,
         -6895908191622944950L,
         -6462053929289944229L,
         -2913034257327416099L,
         2932113981713593165L,
         -4132123146336584153L,
         2434639901634616017L,
         -702121889273881052L,
         4630823939275676392L,
         -7385142595057452502L,
         -257331016277937890L,
         -1034497580584671671L,
         -1556384981820578724L,
         -8375473836809780260L,
         5499839411943088590L,
         -5654966288680073502L,
         -8851694636334403664L,
         -4812116773453251058L,
         1617267273177982391L,
         7012080982729202179L,
         -8668818683718184399L,
         -4506772804521202676L,
         -1310591217292344895L,
         -2665315370248872554L,
         -8656858270692123040L,
         4760918652896152017L,
         7129696420547822600L,
         6958372845177448586L,
         -6229014679408271772L,
         1518098498988039987L,
         -2777170032731556778L,
         6585058982147291974L,
         -4801755824231788403L,
         -2264826522626105582L,
         5442320833835593470L,
         4460749199733292966L,
         -8295105645068002335L,
         5368138561462553816L,
         -5661125758309080516L,
         165154231370998093L,
         -8504844551768988051L,
         2947076814644736570L,
         184098470633443183L,
         -8002917535218378588L,
         3789609142495607930L,
         -24833317159052364L,
         -1702807755988107285L,
         1915429750485168318L,
         6224327458142409186L,
         6257951321947695139L,
         1839396913563431439L,
         -5065364710012462511L,
         -7788199061769098135L,
         -7055876484282647900L,
         -5958302165354583405L,
         -6642486241449582985L,
         7803201294157274445L,
         2621067831079247238L,
         210376480496531916L,
         6551554726763865040L,
         -551423182424630539L,
         -2594360061582429797L,
         -1279016541429977807L,
         -2919864401303000654L,
         -9202705758843125876L,
         -1529158108047721634L,
         3336991330678928729L,
         8320303405083607100L,
         -713725680074304674L,
         1581599964920501804L,
         -1294141992968296437L,
         2864859240305374126L,
         -4823507835918924049L,
         4399585912573012744L,
         -2227870168511062440L,
         -1893911220340197808L,
         4421863218520327529L,
         -6386094462867904837L,
         2424036281814314982L,
         2549248263886323778L,
         5237782666814274462L,
         5431249409942283496L,
         3587572439722360752L,
         -473692819291991675L,
         -7935441158838785593L,
         8143898137442901323L,
         2394474518622646142L,
         7681924329643097125L,
         -6320626223428222639L,
         -8414267432384881162L
      };
      g = var2;
      Integer[] var3 = new Integer[234];
      h = var3;
      long[] var4 = new long[]{
         4275081376152506403L,
         8757146520951043580L,
         -4713097438125352807L,
         1762807035941355841L,
         2523150167189120584L,
         6422554557581942272L,
         1222908999362659686L,
         1264121672161760682L,
         9169366538135480496L,
         619084572340610042L,
         7363926919532246632L,
         2780956052424100799L,
         3372692989326753128L,
         1433139771735784992L,
         1916996346128252600L,
         4108973729036111128L,
         6612799675654714765L,
         199143355967213196L,
         7170368586260340841L,
         6728483583883812999L,
         4630908971012423091L,
         5183456738813593970L,
         5997802594740208338L,
         -957638854148860128L,
         712973970119930025L,
         7238354805634563338L,
         4106641343892681205L,
         3912498992348093469L,
         1353895589999825946L,
         3192883870892413801L,
         5218704493760258579L,
         1652262069813517253L
      };
      i = var4;
      Long[] var5 = new Long[32];
      j = var5;
      Object[] var6 = new Object[]{
         "1\u007fm\u0018v\u001a1\u007fzDz\u0015+4zZz\u0000,E(\u0004\"D",
         boolean.class,
         "iM!}>\u0006iM6!2\ts\u00066?2\u001ctwbge",
         "\u0007*ml\u0012%\u0019\"w#u$\b9zyS\"",
         "c,2)\u001e h##f\u007f.c('<",
         "\u0013\nxW\"?\u001d\u0003?_%$P\u0002r\u001e\f\u0012\u000b_\"x/\u0001\u0011,\u0017R-=7( q!=&\u001dgL9 K\\.~>\u001bI)\u0012V\u0019\b\u0019\u0018:m310\u0015\u0007s<=\u0011\u001c\u0012X=:;.\u001aK\u0011=0;'};;\f^!y?e\u0016\u001e>|s76)\u0003|)=3+\u0010C\u00004\u0011#\u0019i$t\u0013Krn\u0003\t\u001d5cT\u001f>\u0017\u0007=[#9\u000b)\u000fk&\u0014\f;0\u000e.%L+\u0015k?\u0014\u0010\u001f7J<\u0011=\b\u001bKx9\n\u001a\f\n>a\t\f\f\u0003\u001c=3,\u000fp{\u0003\nX#S\u001c2\u001b \u0005C\u001a\b/=;t(;$\u001c\u001bU\u001a$-\t I|g0-?w",
         "1xj=\u000f(?q-5\b3rp`t!\u0005)-0\u0012\u0002\u00163^\u00058\u0000*\u0015Z2\u001b\f*\u0004ou&\u00147i.<\u0014\u0013\fk[\u0000<4\u001f;j(\u0007\u001e&\u0012g\u0015\u0019\u0011*3n\u00002\u0010-\u0019\\\b!<*\u0012I5\u0017\u0016,.,3\u0013\u0012r4l,\u0016^ \u0014[\u0011\u0016\u0004*\u0011Y\u0002)-#3Q\u000b\u0003\t",
         "T\nN^K\u0004Z\u0003\tVL\u001f\u0017\u0002D\u0017s[c\u0003\u000ef\u001b.m[\"jz\u001cz\u001a0jh8\\<\u0010[sRS\r8ZQ\u001eU\b2Pa\f\t\u0004\u0016J\u0015<x\f\u000e\u0002d][)(uN\u000et!\u0019tE\u0013l\f\nrQ9s\u0019:rA\u0003Z?\naJ\u0006X\u0016\bBk<h8\u001aEl\u0018\u0000&8`m",
         ",\u001a'J|\u0019,\u001a0\u0016p\u00166Q0\bp\u00031 `]'E",
         "\nGj\u0017(5\u0014OpXJ)\u0013R",
         "\u0011M A?\u0018\u0011M7\u001d3\u0017\u000b\u00067\u00033\u0002\fwf\\j",
         "R5*;;fR5=g7iH~=y7|O\u000fl&o+_<?f%P\u000edn",
         "P:$%/\u001fP:3y#\u0010Jq3g#\u0005M\u0000b?q",
         double.class,
         "\u000bz:\u0013UA\u0015r \\8[\rw)\u0011\u000f]\u000eu",
         "\u0007/BUUN\u0007/U\tYA\u001ddU\u0017YT\u001a\u0015\u0004H\r\u0017M)Z\u001aKT6x\u0005N\t",
         "28.\u0001mm97?N\u0007n-;4\u0005",
         long.class,
         "ly\u000bEH\u001fgv\u001a\n+\u0012rp",
         "kEKUu\reL\f]r\u0016(MA\u001cL&1b4nS\u0010IHTUi\u000b@X\u000f\tz3nmTLi\u001bn\u0010\u0007vO\u001aW\u0017\u001cKd6\u007fl6TPP\\HViP\u0011ri.rq\u001b@A vD\u0010vYV`}&AC5~V$~BP`v5_\u00110Yw\u0006ew7k^,u\u0017\u0003ur",
         void.class,
         "\u0002cGiSd\tlV&?g\u0007nTi\u0013",
         "rv_S\u000e>|\u007f\u0018[\t%1~U\u001a\n\u0016QV\u0013h=\u0015-V\u0018\u000b!\u0010{[)\t%%Sr&xQ\"Wi$N\u0006c.kG|\u0012eSj\u001b}_\u001dXYDm-i]p=\\!)~#F\u000e\u0006\u0000lU<S\u0001\u001eg&@X\be[!\u0002H\f5r\"4D!!/\"\u0002x)&pT:\n ",
         "7iwaH]9`0iOFta}(l\u0007 J\u0011[\u0011`\rC.je~49`enu\u00158\u001bUYg\u0019;7hn\u0001\"9)kEUca\u001dDlv2o\u001b}q\u0000\u0012b*}[T?Ymd\u0016x\u0018{\u000ejIhim\u0016>uqoo8Od_\u0017y\u001dOo\u000b0b\u0011`W{\u000bD\u000fgd",
         int.class,
         "?0BNqH?0U\u0012}G%{U\f}R\"\n\u0000S$",
         "\\fW-7\u0003Ro\u0010%0\u0018\u001fn]dn;\u007fY\r\u001am\rti@7mU\u00031\u0011+\u0012\u0016[s-\u000e\b\u0003\u0002F1\u0007\u0016\u001cCd\n\u000e-\u0005HN5#7!ks\u00125\u0004\u0002\tkI3j\u0004uoK\u0011?9EW?t\u001f\u0007~`\u001d0\u0018^kP!\u0005\u0006<x[@\u0006\u0017'~;O'/\u0014\\l\u001e\t:",
         "X9\u000eFq\u007fV0INvd\u001b1\u0004\u000fL(A\u001bqdt~\u0004\u0015\u0012HBbb\u001dWMbwG7\u0018BW[\u0003\u000b\u0019_PDl-i^K_B\u001bnxBB^\u001d\u0019a@|r&l\u007fKr\f+O\u0019|iM\u000eCR+ff\u001dHX]([:Xm]aW7vIt f\u0010\u0013MH~d-KrL",
         "\u0000n1\u001bf`\u000egv\u0013a{Cf;R:\u007f9eZ/bA*2q\u0001Kb\u0006mS>;K\\9y\u0000f^\u001cfr\u0018El\u0018Me\u0004KH^Nx<W\\;Bt1Fg=Z{?Gz:;[\u0002\\7=AF/He\u0014y}4JK\u0000Xf:I9\u0003qL\u0007L:\u0014gq4;?\\gzE{",
         "v\u0003Y5-\u001bx\n\u001e=*\u00005\u000bS|}0K\u00039\u001b57A\u001c6.21x3\u0000\u000f&=n\u0000\u0011.\u0017;|(\u001e\u001d.\u0012J\u0015A1\u0003\u0001}W\u0012\u0002'\u0019*51`\u000fGm%\u0007\u0012\u0010%\"\n\u00004\u0013\u0005,0\"(\"1}\u0004A\u001b\u0010Lp'37\u0000-l<'\r 6C3\u0010/\u00029H\u0001\r>r",
         "q[",
         "BjUi:HIeD&]J\\nDmf",
         "'i",
         "CXh#\u001e)MQ/+\u00192\u0000Pbj=\u001ecz\u0014\n#\u000bOt\"\u0019C1Xi3\u0014-5\u001al#\u0019O\u0017zZ\f9<3LM1\u007f/0MN1\u0017E\u0005F\u000f\u0000\b\u0001\u0007HE\u0001\u000f\u0004 oJpx5\u0004wt2<D~Zw\u001f'\u0016\u000feh\u0013\n5\tjd\u0007 \",dY1\u001bA\u0005j\u000ft>9",
         "O_",
         "529\u0018nm52.Dbb/y.Zbw(\b\u007f\u0000;4",
         "-4t\u00157P&;eZ_P(4v",
         float.class,
         "\u000ev%q\u001f=\u000ev2-\u00132\u0014=23\u0013'\u0013LclAl",
         "P#D\u007f\u0000BP#S#\fMJhS=\fXM\u0019\u0002bX\u001b",
         "e\"x\u001f)Rk+?\u0017.I&*rV/Jp0nBrgc\u000f%\u001c\u0005Mp+ \ntO|\u007f51\u000err\u0006\u0013;4xk+0\u000b9_J%\u000eE)\fk(9\u0018#Syw;7\u0002\f:*\u0017\u001e\u0004S9,\u0010F\u000b\\X)#\u00012JG\u000f\u00140+wi\u0012f\u0006ru9~$\u0017:jp==>3",
         "\u0004\u0002o7\u000fw\n\u000b(?\blG\ne~<P[W&\r\f|\u0011\u0012#\u0019)n].pn7S0U\u0012/\u0001]\u0005S#7V+\u0019+y\n\u0004u\u0003)\u00170'`\u0007\u0006\u0010\u0011\"b_\u0000*;7S;!\u0014b\rl'-\u0000i*j\u0007#.=,_1!8\u0011\u000e\\\u001a\r\u000f+\u001eZ\u001c(.1.[\r.xo5",
         "1+N_!\u0007?\"\tW&\u001cr#D\u0016\u000b$\b\b\u0011\u0006p?>\u0004\bG{\u000b\u0014\u001e\"b\u0010.-\b\u0019\u0000:>k>\u0007y\u0002Y:\u001b\u0018e\u0006\u0004%\u007f\r^\u001c=\r\r'~$1\u00066TQ;X:7\u0019d,#\n\u0018\u0014A{/%;&x\u0001\u001f**\u000bb\u001f\u001b\u0012\u0004\u0004V;!\u0010/\u0014\u0001\u0010\u00049\u001b\u0018\u0002y",
         "O>\u007fS}\u007fA78[zd\f6u\u001agvN\u0017:n,zU\b!\tm q\u0017\u0007[u\\\u0016\u001f\u0002mwjo5ixe]l5d\rxrd<\b\bQs\u0016h&\u0007q^oo\u001e\\QRS,;ubhF5$\u000eA`\u001a>=s_I\u001b\u001a\u0018D`Xa\n\u0016|sJA\f\u0017\r`Yz2f_C",
         "\u0002\u0013Y\t\rz46Y\t\u001a&89CB\u001a88,D3Kglo\f",
         ":l:k*\u0001:l-7&\u000e '-)&\u001b'V|vp\\",
         "e^K>WFkW\f6P]&VAwvSXs\f'JhyP\"\u001bGA_P\r;RE;]V\u0010|\u001dZk-cz`:W\f:VaOi$;\u0007Nc\nQ>kM`K\u00045\u000b|raT\u0015N^e|\t\u001dx\u0019pU\u0007\u001at@~u(e[Yo\f\u001d\u0001O{zR\u000fkmc_~\u0004*l",
         "L\n\u0013\fEuB\u0003T\u0004Bn\u000f\u0002\u0019Ey}H]m7KLv\npVe\"dZE\u0010}s\u0015XU\u0014YnY[r7fXV\u0017\u000e\u0012nQG\u0001t&\u007fHH\u001f~Si_H;e\u000f|[[<K\tui\u00107E\u0017]p\u0012\u0018e#Y`d9\u000e\u0000O+[$K\u0017ecW\u001b\n(\u001fyh>h\n\u0019",
         "\tK%-A|\u0007Bb%FgJC/d_x\u0000BF\u0007\u001e'.@]5Oa]\\g\u0004M\"*mn4Pr1\u001aG0lIPoNpO^SwF9Gk#vm\fLG\\To\u001azZ\u0007c@2C .O2\u0014a~%of\u0016}&\u000fz@\r\u0011\u007f\u001dA~-JE&cE)M$\u0001bz/M",
         "\u000epgQ &\u000epp\r,)\u0014;p\u0013,<\u0013J\"Hyx",
         "lbb\u0018@QlbuDL^v)uZLKqX$\u0004\u0019\u0000",
         "[\u00038t/\b[\u0003/(#\u0007AH/6#\u0012F9xoqY",
         "q\u001aYq\u00143q\u001aN-\u0018<kQN3\u0018)l \u001ciOk",
         "#7\u001d \u0007\u0014#7\n|\u000b\u001b9|\nb\u000b\u000e>\rX9SD",
         "T<\ns\rZT<\u001d/\u0001UNw\u001d1\u0001@I\u0006OjY\u0001",
         "\u0001\u001a_]\u000f.\u0001\u001aH\u0001\u0003!\u001bQH\u001f\u00034\u001c \u001a@Ps",
         "_\u0018?g\u00000_\u0018(;\f?ES(%\f*B\"}qUi",
         "=H\u0000\ta#=H\u0017Um,'\u0003\u0017Km9 rE\u001e>x",
         "o77BO\\o7 \u001eCSu| \u0000CFr\rqZ\u0017",
         "\u0003`\u0001}}H\riFuzS@h\u000b4p\u0016[g}{#e\u0017PHgEk\u0005MKtc}\\CEquh\u0002qHH`U>}y#fn\u001c\u007fbhpV\nv\u001c]ewVH\u001eQvS?SV|$\u0011=Q\u001avEK\u0018m{d~PXo^!L\u0013YOZSA\u007f\f|JcAk(KmxL",
         ">rJ%(\u0013 zPju\u0012&v])(5 aY%k",
         "5\u0005'\u001aqH+\r=U9H1\u0007%\u00120Sq\"$\u0015<I6\u000b?",
         "\u0005nEx\u0001 \u001bf_7l:\u0002\u007fRkN!\u0000}",
         "\"$\n\u0011\u007f\u0004,-M\u0019x\u001fa,\u0000X_2v\u000bo\u000ew]=\u0006\u0017\bE\n\u001cxF${8,\u0003B&q>w\u0010r\u000bZ#\fwP7D(8\u0016h\fpZ\u001e\u0010kIX&\u001bwk6B\u0013*\u0011]EP%:su\u0010 >z\u0003\u00176g*72g:|\r\u0019'V5x\n\u000b\u000bI$#'\u001f\u0012P1n",
         "\u001f]\u001f1\u000fT\u0011TX9\bO\\U\u0015x\u000ez\"\n{o\fW\u0007{S\u0005\u0000~ {\u00026 P(Bz(\u0013pFIvi\ri\u000baT>\u0010RJiw\u001e1~!\u000eD/\u0012B?~\u0000m\u000f|;Y\u0007\b\u0001B;Wc55TF\u000fv8U\u0002Fa\u00048?h:A\u007f\u00175J\u0014n\u007f>6RBJ`\u0016\r",
         "faga2\u001efap=>\u0011|*p#>\u0004{[\"}iO",
         "\u0006&Yz1e\b/\u001er6~E.S3j`$\u00043&-]$s&R>M(\n\u001cY-K2v\u0015P\u001fl936'aZZ$\u000fg2\\\f3FP2<Xt\u0016d\bb^/'!<O\u001f\u0014By6E\u00017:A4d\u001d\"$C\u001cm\u001f)4o-A\u0001\r\u0015q,}\u0006\u0000\u000ep2y\u0003\t\u001dR\u0001",
         "rreG[K|{\"O\\P1zo\u000eJ\u0011N_\u007ff\u0001Lqr2\u0013CANp\u001fXXsPn/`|oh\\\bzxmxB2\u0012bmQ_\u000fZX\u0015F[{x\u0005ufE\"^w~~%\u0012[\u007fw&]\u001f\u0019\nH/~&^\u0006Rmzy\u0018vHPu\u001fS\u000bJ^C\u001e\u001bXWz#\u000fmA",
         "I\u0001yHJsI\u0001n\u0014F|SJn\nFiT;?S\u001e",
         ",|A\u0006\u0007l\"u\u0006\u000e\u0000wotKO4[\tJ:\u0018\u001c6\rU\u001d]4o\u0010K\u0001\\;G\u001bX\u0019X\u0018k\u001b`.\u0018^D\u000b-+\u0012)`'n(\u0012\nS4UW1?Y\u001bWW-]UyP?X]A;oV\u0000-[\u0006M>\b\\Y3W7\u0002\rs8C(\u000f\nt\fi\u000e\u001a\u0004s\u000f_\u0003\u00067",
         "n(",
         "7,D_Ki)$^\u0010\u0006s3.GL\u0017y39\u001cj\rn8,Vr\n\u007f<!`_\u000bx2 ",
         "R$Swf.R$D+j!HoD5j4O\u001e\u0014l8u",
         "W\u0004P\r^cY\r\u0017\u0005Yx\u0014\fZDt<|\fF\u000bsI\b\u00143\u0005_Y^\u000f3,PGN;\u000b\rmJ\n\u0018\u0014Tx5IS\u0019S@K\u0002()Wg_KP\u0014\u0019Y8}\u000e)QTT^%\u0016\u0005\u000eJ\b\t3\tpET\u0019\u0007\u0003\u00024L.M$~Dq\u0016\u00124AIv0\u0017\f\u0003Zi*-\"Y",
         "\u000e\u0012\u0017a\u0002 \u000e\u0012\u0000=\u000e/\u0014Y\u0000#\u000e:\u0013(T{[",
         "?\u0017",
         "&\u0015",
         "\u0002'V\bve\f.\u0011\u0000q~A/\\A/F\u0001z\u0013VkZ\u0002\u0004)7^X\u0018\u0017\u001f\u000f(\u007f&/3\u0003[]W\u0001.\f^b\t\f\u001b\u001dR>_8 (-c\u001a\u001a*/sC<\u000f\u0014-N>\u0003-\u0017\u0006.o]\u000b\u0016\fX]%:\fW,\u007fY\u00125*rr\u001ct\u001a1GB_\f\n,Np5s\u001e=M",
         "f\u001b",
         "\u000e]%@z\u0013\u0000TbH}\bMU/\t\"15J8HY&\u0004`\u007f`E\u0016\u0002\u0000_oCJ\u0000PIta\u0004 \u000fJ\u0014V\u0006&\\]^~\u0010\u0016m^hu\u001aQ\fN\u001d}\r\u000f\th^\u007fK\u0012\f_a&>\u0011u<Ea+*\toTT\b/}[_j;4ty\u007f~\u0018U\\fh|\u0014'\u0000s\u001az",
         "3Pawl\u0004=Y&\u007fk\u001fpXk>@()p*vN]\u0011X\n)i,1Q\u001e|KShr+q|:,\u00028n0\u0005<F'LL.\u0010S)]G$\u001c\u0002:pG$\u0006q(pd8-T\u001b]D<\u001bB&\"H\"\u000fW$[O\\lR'L32*e\u0005vb\rj`xWI\u000e\n\f\nWD",
         "7,K@\u000b19%\fH\f*t$A\t\u00111\r(\u0012H\u0001fk!\u0013z4i4\u00191Y\u0017\u001f\u0018y\u0001T\u0015\u0012b;\u0016[\u000e;3\u0001T]\u000bm\u0016\u000b2O+0kp\u0003\u001eS\u00143:5l52\t0?^\u0012\f4+(J\u000f?\u0003xV\u0015:il\u0007#\u001c:o\u000380a\u0018,2\u0004\u0010Y\u0017\nn+WKZ",
         "^*>j\\A^*)6PNDa)(P[C\u0010xq\b\u001e",
         "[|M\u000b>0Uu\n\u00039+\u0018tGB$\u0011Lh\u001a0\u00118d\u007f\u0011\t\u0000\u0012\u0003V\u0001V\u0019\ro]\u000f?\u0015\t[K\u000f#\u0004(bc:\u0010\u001e\u0019Ul\u0012#4jT!9,\u00165Q\\\u0016<\u000e\u0006tP)\u0000o7|j\u0006\u0007\u0005%ds:\u0003\u001f\u000bWQ\u0015\u001729\u0005w\u0017\u0012\u001a0g [2;hFX\u001b^b",
         "9^\u0014\n.\b7WS\u0002)\u0013zV\u001eC\u00067g\nx!/\u0005\u0006\u0003t\"w\u0004:lC\u000f)T!\u0002N+\u0010\u0004\u0018WX5#\u000baSqQ=):W^\u001fs3\u0017TX\u0015rQ\u001fTB\u0003)\f\u001cvt5)\u0012l\u000eK\u0000\rR7p\r7rW%h\r-\u0004\u0017lzU&\u0015\u0014\fOW$\"ScW\u00021\u001f",
         "kDvwM)eM1\u007fJ2(L|>j*MH;mr\u0011COhPM\u0007G\u00166}f3Ih+\u007fJ JW\u0012HL\u0017rR=|H\u0017\\H\u0000\u007fJ.7[\roU\u0011So\u0015LM\u007fbe\u000eUE\u001es\u0015(h]!cxaPS+\\Q\rq\u0011\u0003dH\r^p\u007f\u007fv\u0012Rl\u0011Mginu",
         "/#\u0011\u0013q@$,\u0000\\\rY+,\u0006\u00103I",
         "G\u001a\u0014/GxI\u0013S'@c\u0004\u0012\u001ef\u001c}e8~s[@eOk\u0007HPi6Q\f[VsJX\u0005iqx\u000f{r\u0017G\u001b\u0018B2DAM\u000f\u000b\u0005D!\u0019H[1~\u007f\u001f\u0013jtJR^(\u000f,@X@\u000bw\u0014By\\\u001ei\u0016jp^\u0015y:[\\@1X$Z`G<C%DdB5P\u0007w3G[\u001e0Wx^;j\u000fT]z\ro\fx%\u001f.h5OAS.^5g@M\u001d^\u0016da\u001e\u001bx+oUr\fRqwgI\u0018|%Bc\\5R/_\"X1Nw\u001db\u0018\u000bjpygo\u000fIpi[Y\u001dN/Kqh3[\u0017\u001cZsJ\r']rL\u0006\u007f\u0018",
         "\u000bm",
         "\u0001\u001f",
         "/x",
         "C'}\u0004>F]/gKS\\E*n\u0006dZF(x",
         "3l\u0012V8B=eU^?Ypd\u0018\u001f>ihG\u000eM\u0001D\u0011;l\\\u001ax$d_t\"{:kf\u000b\u0014\u0015<Oi\b\u0000yfY{Z:@$`tb\u0015f\u0010xs\u000e\u0015f\u0010s\u000b_5\u001ao;~niI\u0012MSZ+z\u0018@P\u0002!\u001c$|V_\u0003b\u0012s~m%E\u0013n\ta\u0015ygzoN\u0007",
         "4mKW.&4m\\\u000b\").&\\\u0015\"<)W\u000eIrwo",
         "jM6,h6dDq$o-)E<eG1B_T'H\u0014jK}sllo\u001eJ1W\u0016q\u0010)\b`\u0015ocz+E\u0016fQ*q8\u001bb\u001fI\u0003V\u001ah\u001alyW-i{{\u0017L2r{R\fr\u0001i~s5q\u0017VF@\fy!7mJ02\u001b?Rs\u0007ThB\u007f,9Ki4Qo6v",
         "6}jpwr9/n\u007f\u000ex5:Rijd>Fcxo\u007fn?u?1dS",
         "(\f\n\u00169\u0003tKP\u0011G]\u007fGL(}E,\f\fL8\u0005uO0",
         "\u001d\u0001@\u0011\bt^\u0001\u0017\u0017r~O\u0001.\u0015\f)\u0018QJPLp[m\u0017\u0017K)J\u001cRFIr#",
         "lzw-\f|}r gsyrc\fw\u000fcHx\br\u0014qh\u001f)n\u0012~)f?)Le\u0014g9u\u001ei.g),\u0017\u0018",
         "n\u0006xQSzv\f3\t9`z\u001aj\u000bUR.^2]\u0002\u0005m]w\f@w+\rv\u000e9|w\u00147\u0006Fd}_ol",
         "_kG`3`\t=U05P\u0003w\u0010\u001f\u0013\u0019\u0016$q\u0002v\t\u001f\"l7\u001d\u0001\u0002\u001cD\u0015\u0003-49q-0(\u001b\u0004V\u0012p\u0014#\tD\u00016\u0011V9n24)\u001a\u001fP\u0000\u0006\u00134\u0015S\u0002v \u0002\u0007G!\u0010\u0016\r+F\u000e\u0000\u0017\\\u0007U,\u0017\t\u00015d\u000e/;6\u000b\u0004+\u000b/=fn:7-W4r3L?\u001e:Zm5)YdAP|<\u0018k[!+?Y0<",
         "\u0010\u007fNmm\bHq\u000f/gfL1X]\f\u0016yD6&')kw\b-'>D~5J\u001a<Lv\n.\u001d#pt(v>!S 9+\u0019!mS)q&%G}J+\u00017lw\u0017)-^K~=z:[mW\rP\u0019\u001cBm.~\u001a\u0006[^N(;\u0016Dq\u0019w\u0015\u0002\u0012mIt3\rBtEn\\_\u0011$J~-\u001a@&\u0011\u0017",
         "t,\u0014)m\u000f#/Ur\n\u001b)<\n~f)}xQ \nO#\"\u0016hnB#>T\u0019;\u0019&<\u001b}6\u0019:~j(m\u001c81\u000e%m\u0000z@ZutN#1\rv5\u0015D",
         " l_g=\\cl\baGTzmX#GR.g\u000f%\"A&1@Y",
         "[\\}Vr@\u001aAz\u001c\u0003U\u000fC|\u0001ogY\u0001 [?0\u001a@\u007f\u000br\n\u001aP&\u0002\u0003",
         "?\b,u+\u001f~\u001c5t@\u001dhO5\u0016\u0005\u0006y\u0006\u000er\u007f:\u0004. q*<(2\u001bq\u000f#\u001e\nw(x\u0005$)#t$)\u0002Y\",9\u0018\u001d\u0003\u000e'{\u0014\u0007[\u0003\b,\u00154)\u0015\u0000#(\u0015\u0007|\u001a\r\t4- ;\u001b!\u000b*\u001d\u000e\r\u0019\u0018;|+\u001b\u001e~\u0013.,*<\u007f\b\u001c91&:##K/\u0000%\u0005z29G{\u001eGrxAz\n67)C!c",
         "/ aO)Yl 6ISS} F\u00157: 5h\u001d(St0kNS\u0003)u1\u0018\"Fxwjq",
         "3\u000e?YpZr\u00138\u0013\u0001Og\u0011>\u000em}1VcV8*:\u0001 Yf[m\u0002a\u0002\u0001",
         ")+\u001fO\u001a/*7COpwgu`K\u000f)\u0005\u0010\u0019Z0T\u0006\u0018\u001a\u001b\no\u0005\u0019X\u0014\u0013Y&<A\u0010:O\u001adYmM,\u0000\u0006\u001bf\u0001U\bett-S\u0017\u0005ED\u001d\\\u0017\bYy?,\u000b'@OH(z#DO\u001aj\f:Bp\tc$\u0005XR>].)uoLR2deo\u0000\"\r+\u001d+\u001fj*?\u0018R\t-t$%F@uu%@UH#:Y",
         "w\u001bB;\t1t\u0007\u001e;ci9E\u0015\u0016!QDT:\u0018\u001bh\\\u0007)\r_mu\u000b\u0007g'BrRH\u001d^AG\u0018F5=WD+\u001e/:=\u007f\u0014\u0007g OxRG>Yv+%$3\u001eEG2\u0007d=eL\b8<^Th\f5\u001d<]q\u0016*1\u001cv(\u00124n=4J3\n\u0003\u0005T_;H_\u001bsv\u0004\te\u001bc/\rx0\u001bmsT\u0001&\\3hi\u0015o\u00042i\f\u0006gR}\u0015",
         "':\u0006\u001ecz o\u0015\u0011\u0003y,,\u001b\u001d\u0003l96\u0010\\zz~h\u000ban3&i\n\u0004};p&v",
         "Q\u0003\u0015uX,R\u001fIu2t\u001f]J^Q\\]\u0012]RrTR\u001edMUk|N}\u007fsJJ\u0017eCq/Y\n\u001fh\u0003U\u000b\u001dCwBZZ\n\u0011AMuKIt[{HiHVS\u000e]M(CiW]I\u0012Pc}}\n;vTh]l\u0012}z}tI\u001ft*\bm~\u000eW{or~Jj\u0011]iR\u0017\u0012hK.\f\f/|\u0002v\r\rJo\n Bq",
         "\by\u0013\u0012>\u0005\\>\u001bT<}T.\r\t0\u0011f}HXm}\u0000$\u0013\u0015&\u0019\r$\u000fWW\u0010\u0001$O\u00152\u0003\tr\u0000i",
         ">\u0011+!A .\u0014?t\"\u007f~A\r\bsq\u0000P7\u0014D{2\u000e8(Cg\u001c<\b-n`\u000e\u0003m%_ \u001e&\b4n|*\u0004)7kQ=((sCf/?i5\u001be9?`\u0017G_\u0019<\u0013pyfm\u00100\u0017Hw\u00156 \u0011rC\b\b\u0017#AH)(6\u0011^A<\u0013*w\u001d\\\u0018\f\u0014H\u001b&mTnx^*o\u0013.H\u001b\"kS89^si\bQ",
         "q\u0013A\u0011Dvs\u0013\u000e\u0002BK-\u000e\u001c&m\u001a#p\r\u001cq-)BS\u0013M*5la#H\u00072~^F@6rn{#Q\u0007.ZY\u0002R\u0002\u0003Mu\u0003\u0016*4_bBPr7IbKr.\ria8\u0015\u00104\u001dM\u001br!%ek\u000bt\u001b\u0011xU<F(\u001aYu\u001dt7\u0013LN\u0001\u0012t\u000ehQ?-r/FT\u0007F9*\u001a\u000eD-rp\u001b\u000e\u0013\\7!\u0019Uz",
         ">{ J\n}o$&Ec(2`\u001fG\u0007:2\u001c{P]|cx>\u0010\u0004?_",
         "\u0002\u0013aq\u0001c\u001b\u0001fx>g\b\u00048|Wdr\u0007!{X=\u000b\u0011f%C\u0000",
         "<IT|LzkJ\u0015'+naYJ+G\\5\u001d\u0010u\u0017\u000b=BH0Zo0BTr+",
         "k\u001cJt;anO\u00124A~(\u000eM+\u0006jbNA\u001f\u0013X9\u007f\u007f(z&F\u001b\\4$d=X\u001d?\u001fT4G@\u0011|^z\u0018s\u0015\u0003QVnm\by_U|fs/!z\u001b\u001d&\u0018ui\u001d\u0016%\u0013}m\u001a`t\u000e\\cZR\u0003xI]Zp6*VI\u001fc\"0ydFQ>\u0001`Ae\u0013Oqwz\u0012J>&t;I- 9zb\u001fT6~$y\"\u00146$ybX\u0012u?~u\"",
         "d6J\u001cP<c6J\u00014i6%R\u001dX[ba\u000b@4=<;N\u000bP0<'\fz\u0005k9%C\u001e\bk%g2KSn'(VFSreY\r\u0015Lj?i\n\u0015Lw[",
         "#h\u0017\u00123E.l\t\u0015YC/X\u001dD#R%op\u001a>]4e\u0014\u0017>Av\u0014AL;C9pLL'\u0001H",
         "]q.>.v\txz M5Ysk/\n%0..{s\"Ak\u007fy(K]q.>.v\txz M",
         "9\u0015\f\u001d!px\b\u000bWPem\n\rJ<W=IT\u0010P98OSD!|iM\b-",
         "\\JX\u000e\u0019L^JX\u000f|Q\f\u0001\b\u0015MWQSY\u0011 \r[]\u001d>,FDC&\n&EjP=\u000e2t|G\u0013T\u0005w\u001dA\u0006\u001d'r@c)W5\rQ\u0012S\u0017@S\u007f\u0010\u0001\u0012#YXg\b\u001e5fkh\"*7o\u007fL\r=;\fDL)5=FKc\u001a5\u0002\u007f]G3#D~\u007fM+o\u0013LAK_\u0016\u0005\u000b\u001fPb_\u0010J\u0010J\u0013\b\u0013\u000bK-",
         "Z }&D)\u000b!a4'6MuD9\u007f\u0013\u0000%x\u0002^0.\u0019u+x0\u00019`/\u001c=Z\u0012Nw}\u000b!aH\n\u001d7\u00008d\u000bh\t(95$Dj]<Y'G+\b79\u0016U\u0001X\u0017|4B\u001c\u0005\u001fJsW5\u000b\u0018F*Y\u0015$gi3Hl\u0011\u0003}\u0011]2\u0003i_\tx\u001e\b(^K\u001b?\u00033dsM2\u001e9\u0004",
         "<6p\u0007Z|s.(\u0007`wl,u\u0018\fE8o*O[\u0012>/v\r\nkd5(C`",
         "YE,K\u0017z\\\u0016t\u000bme\u001aW\u0012\u0010&bs&\u0001/\r]U&\"\u000e\u0016G\b'{4\u000eeW!;\u0013*r\u000f%\u0012<]Nv\u0005\u0016\u0014\u000ejw+\u0010\u0012Ri{?';\"={Ap\u001c\u000bIR\n-\u000b\bNy<s@\u0006^R\u001c:IQP_\u0000\u000fH<Az$\u001972piF\u00124WGk\u001a{pTyS\u0019-\nR:H\u001e:p\u0002xW\u001dv\t\u0014?\t\u0006KI\u0014eT\u001d1OW~S\nK",
         "Y*f*\u0018\u000f\u000bb9/\u0003?\u0005\u007f}7\u0003S7/=lT?\u000fj`1YF\u0019->*d\u0006Y{?%\tBP)f0d",
         "4,#s\u0007.n,`qYShe7C|\u0002f\u001b&y`5l)xv\\2p\u0007JFY\u001fw\u0015u#Q.7\u0005PF@\u001fk1rgC\u001aF&^f\u00072q4I'Ajr\"I.c6H\u0002J]\u0004\bqvf~c9`\u000e@ne\u0003T\u0013~YW0_2^xe/V'ed\u0003lK\u0003zZ<jh1\u007f.\u0000/r0*q<+r*vn\u0006+bs\u007f\u001fQcjwgzBk<8\u001b",
         "\u0017P\u007fWlC\u0014L#W\u0006\u001bY\u000e$\u000b^4\u000fL&]LC\u001f\u007f|\u000b=\u0010\u0015ot]o/\t{xkT\u0007*~&}v\u001f\u0013Y\u0014\u0002>\u001e\u001b_8\u000bA?O\u001c\fy>''k\u0004AbO\u0013S\u0018YL\u000e\u0017l\u0014aG\u0012\u0010\u001c\fBi9'\u0019\fYfB\u0004\u001a\u0002j\u007f/5X\u0018P[\u001e\fKx3i\u0006\u0014DxJ\u007fAJ_E\n>GKK4OoE\u0010\"",
         "\u0006\turgwE\t\"t\u001dsVe!2#/\u0004\u0001drzl8_er&(\\\u001a%+e\u0014\u0002\u001b%w!pG[|4\u001d.F[ pyk\u0006\u0002cL#xV[a/`x\u0001]\u001b",
         "\rK\u0015\u001d~<\rS\u0015\u0001|PRSI#a\u000frU\u0010&V\fmkE\u0019Q>hyQ\u0010e\fxtp\u001f@\"mAk$D\u0013l\u0011c\u001b-<WeF\u0007B2T\u0017KE]\u000fk\u0010kAV\rWL\u0014\u0015Z>ds@BDmObR\u0000ni\bfG:Q4{RQ!n<^iw0Q*NSH\f\u001cjJ\u0016\u0017Bx/\nOT~q`S\u0016P\u001bbh\u0005Y,",
         "RBUQH\u0003\u0003CIC+\u001cE\u0017\u001cge\tWVpXP4\u0014X~`g\u0002\bxhgZ\u001d6b]lRI'A\u0012Wy:$~V\u0002K=P\u0004^\\\u001b\u0012,Eo\u0006n\u001bR`BF\u0013\u0012\u0019\u000b^Wf\u0018%\u0001Nf\u001b5;\nKB\u001b\u0016\u0013JUUs\u001a\u0010d`\fo\u00016\neCNB8\u0007A<H\u0019\u0003UJ[\u0011\u0001P;\u0017ER\u0014\nAFDN\u0006i",
         "\u001bL\u0004\u0006\u0017SI\u0004[\u0003\fcG\u0019\u001f\u001b\f\u000fuJ\\FPY\"\u001b\u001b\u001a\r^[\r\\D\u0016c",
         "\u0014d\u0004*M\u001e\u0017xX*'FZ:Ns~cJR\u0005.AN\u0007'G#~L*l\\\u0011`R\u001aTx\rX`=N|\u000fH~\u0007&f\u000fac:n\\wvgNL\u0001\u0017Vy\u0017js\u001cN\u0019'o{\u0015\u0016a*-\u000e*\u001fB\u0013j\u00020]FL,r*`I*g\u000f(n\u007f+/\\5J\u001f:YENV\u001c\t-E,L\u001cIl>!_B\u0010+G7\u0018\u001c\u000b\u0016\u0007v\u001e\u001d\u001fgB'\u001cFv",
         "$)\u0011\u0011u\u001c!1\u001e\u0016M\u0005).\u0012\",\u001d5\u0014\u001a$*\u001c$,\u0010h&P#.\u001f\r3^3-}Y*\u000329\u0019T*\u001fpH",
         "7QP\u0000\u0004\u0013,KCG`K`\u001ac|1E\u001e\u000bY`\u0006O,UV\\\u0001S\u0002gfY,T\u0010X\u0003Q\u001d\u0014\u0000}f@,H4_GC)e#sF\u0007\u0001R1d\u0007AYQ'd\u000ec\u0005k\u0007g}\u0004;RsK^c\nC\u000bmNe0w\u0016SyW\u0003|7sXe\u001cu\"HD\u0003_h\u0006Wz<\u0018Q/[N\u0006\u0018AvR?\u0005\u000eS&\u000f[\\Q\\!W?\r\u0007L0G[\u0000\u0007Pr6\u0006R\u0011QrT\u0007E\u0007S66",
         "`\u001e92c)m\u001a'5\t6b\u0012^:n1w\u0013:7n-5bolk/z\u0006blwm\u000bS9iu\"o^9u7S",
         " \u001fO\\\fW%L\u0017\u001cvHc\rm\u0002\rA=BE.0U\u0013eF\\\u001a\u0011\nhj\n9G\fZ\u0011\u0018+UvFU\u0003\u0017_&kb\r8qpfx\u001f\b\\\f[e8Mk\"KJ\u0018Fj\u001eXA(\u000bo#\u001a\u0017\u001f\b\u0010\nMQ\"<I%JAY6l\u0015ZG*2V)Ya\u0015\u001b\u0016>|Qg\u0019U.G\u0015\u001e\u000f\u0012p\\(^N\u0014qHY\u001b\u001f\u0016*!",
         "\u000bOP5i)\r\\W#Y7\u0006RN)5\u0005R\u001e\u0016tgRTAV(=bSAV5YkS\u0017\u0010'(.\u0002\u0015KN",
         "P,C\u0015_\u0004C-K\u00192Z\u0001m\u000eki\u0004V\u0013^X`]\u0015\u007fcxC{d\"jA\u000e~a\u0011W\u001ekZl.KcHcg>HL\rE\\#\\xOph\u0010\u000b[\bRA\u0002\u0003`qm@\r\u000bgp@gxMaOdd\u001eVajmB%q\u001frt\u0015pwz|vN\bA|lu\u0017\u001a\t%K__|YZSU\u0014$3JJ^K|J\\\r\u0000PANHB\u000f@z]IJ\u0003-",
         "5\n(\u0013\u001b'6\u0016t\u0013q\u007f{ThK\u001f#\b=@\r4Q\u001a\u0004\u007f\u001b(z\u000e\u0007\\'L|.*S0\u0016b5\u001eX\u0007\u0015}(#\u007f,Jg39@\u0019A\\6\u0014~\u0014\fA+\u0016v7Hu\u000e3h6\u000bJ\u0010\t*2JZ<\u001c]\u0017JJ\u0018%b7\bQ\u000e\u001eM/\fv8*c\u001b.H\f\u0002vw\te4\u0015cM\tum\u001c\u0012\u0018\t{1Ek\u000eN%*x#\u0010\u0013f&\u001c.\u0010\u000f$W",
         "J,Cu\rt\u000b8Ztfv\u001dkR:\u0001o}\u001fm9$KK\u001an\u0015\\.h\u001dW\"8bh+W\n9|[+t\t\u0018/]\rI\u0002,CJ'\u0013\u001a\u001ex^\tG/\u001ams'M2[iw;\u0015p\u001b)M\u001f\u0012\u0014\u001e^I<\u0012\u0004\"h[;M&\bYu.uq#B\fxE0\u000b}@\nzK\u001fsCzB4\u0007y\b\"(r^*\u000f.Y7\u000f(TGRp\u001bsH5\u0014 \u001aq1",
         "i(}r\u000b\u0019)xfuYx,rZk\u0013\u0004P+rdV\u00023hr3Px",
         "\u0002V+Wl-\u0018Vk\u0016\u0017*\u001e\u00154\u000b{\u0018LVmU\u0017>\u0001\u0015=\u000b,3\u000fY6l",
         "3Nrmt@0R.m\u001e\u0018}\u0010yk''3U\u0002T}\"\u001eLv6 \u0003!}u@\u007f?4SpbN\u00005S\bYy\u001elu\u0016qFE\u001c~\u0003G#6.e4L`\u0014m{'0#9;P\u0010DEA4[%ox&7F\bRG>4z\u0010N!;:_\u000ey%&\u0001C\u0012FqD+\u007f\u001a\tq\u00050ZupgBnAH0&DoU9uwF4<",
         "!`M\u0018\u0007I{`\u000e\u001aY4})Y\u001ayx`;K\u0010LEAY\u00193bRhK%\u000e_M\\>\u0004$^uA\\\u001c7[P'@\u00168U\bU:)I\u0005[D](NwhQC\u00109EU%f)Or\u007fi;1;Qu^g\u0005K\u0004VU@\u000e\u000eWjDL;H\u0005sj=M\t\u0003}^I\u0012(<\r}}\u0011E\u0000Hg|D\u001a<Y(bK\bYJ 4\u0004t",
         "kP\\U[e*M[\u001f*p?O]\u0002FBo\u0003\u0007T**=K[\u0001\u001a-=KFe",
         "YODpf\u0015\u0018[]q\r\u0017\u000e\b_sT2\u001e`\u0014.k\u001fS\u0015V#T\u001d~^M\u0011J\u0003Nfi\rr1i|m\u000fb/S\u0014w\u000fK2n\\Mw\\6\u001a~\u0010\u0017|(CXb\u001cdHs]j\u0015<0~\u001f\u001f*5\u0013GX\u00130w\u0017\u0018\u001ec*J\u0018~U\u001e(D.\u007f\u001dM5`NnkTNt\u0012P\u0019E1l\u0018\u001bA/w5K\u001cM^2dIG$\u0016v4LKUS'6\u0017\"KW/kO[]\u0010qpr\u001b\u001c\u0016pd\u0003^M\u0014+\r",
         "d;})\"_y60+\u001b\u0003n# sw19ay$'f:gxua\u0016{ !.}fz?2)q\u0019b5yq\u001b_;f~}j\u001ajd%\u0014",
         "boDu`8d+Yz\u0012l/=n\u007fhoaMhmTF2-\u001c\"_moMo}L0i{A[RBi!_{)by(o'bwMqy\u007fsf@-DPKlCR\u0015C|6nH\u007fM^hmK_]nON`T@)k3M~Xsh~QDONp<VjRJooOi\u001f}qbw\u0018fk6<l%&*0=xTc{2f\u0011",
         "<\u007fF1'%$t\u0010*H$o9e3\u0010$;I\u0011\u001c\t|\u0004Pc6p\u0013\u001eYf\u000b,\u000e%Yd(\u0017'&Us\u0016,\u0011'iB\b\u0006\bxSA<\u0007\u0010\fSV\u00066\r\u001aLc\u000793\u0001Qt0\u0018\rz*\u001fo\u001a\u001a%\\V\u0007y\u001f.hN\t\n\"/%I3\u0010|%xb6%\u000f#zmV7?9{_h,;:$/",
         "%Z\u007f2`\u0006dNf3\u000b\u0004r\u001dHLZ\n\f\frPm\u0000>R}lj\u001c\u0010`MiG\u001b\u0002_(av[\u0012zMpG\u0007&XlsB*1tm7j\u001d#c,q2\u001e5c%Sn$\u0015`V4P\u001daLuSa\f\u0019jeU[8\u0004TRgh3%tsUw:0Oo34'\u0014PQ\fr\u0001,\f~sj\u000bgT\u0014}y\u001d7V/pwQ<1-42_7@he0\u0004^\b,55\b/M}7nag\t-2b\u0010\"X/i\u000b",
         "M\n<nV\u001f@\u000e\"i<\fZ\u001f=m<TA\u0014'&XYA\beW\r\u0002D\n*3\u0000\u0002XH[f[\u0007Z\u0007?k[\u001b\u0018v",
         "EB4\nKd\nZl\nqo\u0015X1\u0015\u001d]A\u001bnBM\nHH/B\u0016{\u001fKn\u0019q",
         "~\u0003\u000f\u0001]3:\u0010CVPY\"BSW\u001c4x3\u0004Y~<~\u00004\u0002V\t,\u0016\u0014jO\u000b\u0006)!ZC<v\u0010\"\u0000E`\f7\u001fw\\\u0013%2\u0011]w\u001b9\u001c\u000fzR!\u001f\u0010\u0011AF\u001f})AT\u0015h)\u0013/SR\u0019(_<\b\u0017\u0013\u0016\u0005Fqw;\u000b\u000fD\b^\u001f\u0003\u0001@ah2\"\u001e\u0002\b,6?\u000f\u0019\u0005U xQ\u00028\u001c59^\u0018IK6x\u0005\u007f",
         "\u0019\u0005nmE\r\u0002\u001f}*!UNNz\u001aP\t0\u0019Xk\u0010\u0000\u00072B(Eb9\u001e:;\u001fR-\u00020:}T\u000f\u00048,}J,'e<\u0011\u007f<9k*Xz93p\u0015Sq\u0013,daqA0\u001ao\u0012Ck\u0002\tj2Fp<\u001ad+`~'\u001bc>O\bZ<q+{i\u0012\u00001jHa/\u0006GQNH\u0003\u0004<(X\u000f]\u001f\u0001h\u0019\t\\\u000bp-H\u000b\u0007b",
         "jb|GU\u000e+\u007f{\r$\u001b>}}\u0010H)h8 K\u0014~j9z\nXN8q%\u000fC~",
         "!5Z<?F.g^3FW)pQ6=@\u000e\u007f@!=-+v]*{T=1\u00031FB<oZq?T{1AL",
         "HG:#nk\tZ=i\u001f~\u001cX;tsLH\u0014k+'\u001b@C9on\u007fMC%-\u001f*\u0016F'b{'\u0016Ze\u0013.|\u0013X*w#|\u000f\u001a[~/|OX>m'*\u0000$",
         "_rt\n)\u0010\u001eos@X\u0005\u000bmu]47[!(\u0006X\u0003\u0006{{\\?Z\u001e(\u0015",
         "\u000e\u000ek\u000e\fPY\r*UkDS\u001euY\u0007v\u0007Z,\u000fk\u0011R\u001c%Y\u001aFQ]~>[M@RrO\fN\u0001\t\u0015",
         "c}|\"X\u007ff.$b\"` oahEy@\u001b^k`]v\u001e]G\u00188U\u0019dp|tU/dX}jf/G[\\9`\tzPhUw# HZnc\rt}^{N#~`\u001f\u007fJ?&\"_?p\u001b!FZHt8!Vf~f?~tLOH*F#gT1|vbOk}\u000eI\u0019\u001b|i!}c\u001d?r&j\u0019M}m%&`[:3>\u001bt\u0012b2?~g\u001a4}C",
         ";|b\u0014\u0019\u000bkf7\u0012fQ*:Sn7_T+ir\u0000UfufN\u0007IHGVK*NZx3C\u001b\u000eJ]VR*R~\u007fwQ/\u007fiSv\u0015\u0007H{D7S_KmD>q\u0003qMGM\u0016=H9knq\fYAM~w6m\\sIE\u0005f}Shw\u001aohht\u0011YrLwJ.ZXd|o\u0016\fUyv\u000f\u0013\u0000Q~,a\\\u0018\t~\u0016",
         ">*h\u001706}*?\u0011J:m:HH0.|F<Wtn<\"y\u0017--\u0000",
         "PYh=ha\u0011Dow\u0019t\u0004FijuFW\u000252\u0019(PS7\u007ftlY\u0001nj\u0019",
         "8fF\"\u0015\";z\u001a\"\u007fzv8%&4}\u001fI6\u0019\u001fB9I\u00158\u0004XdHL\u0002\u001cz;N\f%8mcJ%\nOQ\u001aj!\"\u001cu\u001bD'$@v\u0017P\u0010\r0\"\u0017.G*\u0019V>e\u001a=\u001aQ\u0015SDv\u0014A>s\r\u007fCO3o8~.^\u0016K.\u0001 o\u0005)%\u0002EX\u0007uLF\u0006\u007f()\u00169\u001eucq|)\u0007~<)\u0005?@ '\u0014\u0013>\u001eygm\u0005y@bZ-D\u007fAv+h\u0015}\u001a\u001f",
         "j\t+dl\u0006r\u0003`<\u0006\u001c~\u00159>j.*Qaf7yiR$9\u007f\u000b/\u0002%;\u0006\u0016k\b?d\u007f\u0000,V$Y\u007f\u0019aT3&g\u0013*\fY",
         "p\u0004\u001dq:Gs\u0018AqP\u001f>Z@v4\u0014|<]V\u0010 x\u0016^d/\u0006K4\u0019|\u001fEJ\u001cZR\r\u0001I:}%67}.yt\u001d\u0014/6{)\u0011\u0000w3lH\t!@KHgh\u001d\\\rnI\u0016\u0000/KaTi\u0002P\u0007vv\u00160(\u0006UD1*Y\fzg\u0002$lGf~5\u0007b(j\u0015?\u0002s\u0010\u001al)E-\u000b'm/\u0019\u007f\u0007\u001dm?@vv",
         "&B\u0004\u0012\u001e\u0001g_\u0003Xo\u0014r]\u0005E\u0003&%\u001a^\u001b_q.F\u0007^\u001e\u0015#F\u001b\u001co",
         "\u000b\u007fKNqnH\u007f\u001cH\u000bvIiH\u0019n\r\f.F\bhlL~]\u000f:\r",
         "`R\b~\u0019txXC&sntN\u001a$\u001f\\ \nBsO\u000b`R\b~\u0019txXC&s",
         "ZU87GV\u001bH?}6C\u000eJ9`ZqY\ni=\u0006&Z\u000e`9_W\u001f_bb6",
         "A{Mg\u001dG\u0004wO ]w\u001d*\u000e>E\u001b/~Kf\u001dwG(\n8FG@(\n%\"",
         "\t\u000fe \u000eV\u0019\nqum\tI_C\t<\u00077Ny\u0015\u000b\r\u0005\u0010v)\f\u0011+\"F,!\u00169\u001d#$\u0010V)8F5!\n\u001d\u001ag6$'\n6fr\f\u0010\u0018!'4T\u0013\u000e!.\u0016\b).\"]q6\u0010Z\u000e~\u0016\u0007\u0001\"(n\u0010=5?\u0016Y\"\u000e>\u001e6x\u0010\u00117\u000b\rdvR*/\u0012ZIR\u0003\u001d\u0015{yU\u0003\u001d\b\u001fy\u0001\u0012U\u0014n.\u0002S\u000es",
         "9\f<7-}$\u0001q5\u0014!3\u0014amx\u0013bU=5(DgP84}5\"\u0001:o\u0014",
         "piM\u001b\u0012~)mD\u0017\u0019\u0000,%\u0019;+{\td\t\u000e:a,DQ\u0017MduFX/Mx9Rv\u001e\u0013}8mU=2`(s\f\u0010-`\u0011puK\u001aF\u0018BLL\nC#Jk\n\u0017^tp^H5CwRJ((z\fi\f1D1wcp;>_s2l\t\f[4bS>EA.R\u00043to1hSL\ryv6Hq\u001bx(o\b\b\r?vt5",
         "\n\u001d|TM\u000eX\f)@J\u007fX\fkB_\u0019Oq(T_\u0013L\u0000zE\n\u0007Kq",
         "pT\u0007Wt$&\u0002\u0015\u0007r\u0014,HP\tzh1\u0006\"\u001eiN\u000e9E,5[4\t0\u001cLT\r\u001c1\u0015vv6TL\u0005lX\u001bX$\u000bu%v)2:@Y\u0014:\u0017\u0016N%\u0007\u0000A:Yr1\u0016\u00139FL1%\u00026Qf%\u00037Yr^(\u001f\u0007XDi\u00029E\u0003Sn\n\u000e\u0011\u0002P]\u0004\u000438\u000b{1\u0005\u001aZrmv[\u0001g2(v]CWw$t\u001a\u0003g",
         "M|\u0011h/\rMd\u0011t-a&[PZ\u001c\u0000\u001fpK6\u0017\\MahT\t^-FOo6\u0004L\"hl?\u0010LFh1-(/nv[p\u001e-Veb&\u001c\u0010]\u0016aq/\u0019QOD7-\u000eFGV\u00119\u000f@x:\u0007%\u0011_\u0017i7\u0013\u001a#kl\u001012q\u0011Z\u0016!\u001fUo{t!\u0004\u007fdKM\nErNi(\u001fKbM\u000b\"\u0019\u0015y\u0015r4^Kb(",
         "9@gco1:\\;c\u0005iw\u001e\u0001GTg\t\u000f;[cm;Q4gdq\u0015c\u0004bIv\u0007\\ajx6\u0017y\u0004{Ij#[%xLG4w$<dp&`ez<s0`lX`I\u0010c\u001f?^pdO<Xoa\u001ci,^UU\u0001W\u001blf^ w:^yW5L&8:J\u0011S\u0018\u0007ff<Vl=w|0\t]>|i9T'8?r>C]",
         "y\u0011+JG<|Bs\n=#:\u0003\u00167\u0000\u0014FK<*\u0001\u0018p\u007f/#\r<'J\u001c\u001b\u0001\u001b\u007f}!\u0017q\u001cL_!\u000bq Tu\t\u000eS=)B!7D(r~s\t[\u001d(\u007f-/g<y\u0013\u0013\u000eo\bxO\u0000Le{z\u0011\u0007\u0013\u0000\u0018Fe4\u001e]\rPB4>G\u0002MH\u000e?Tv|\u007f,qR>wIq\bDy)RLH\u0005\u007f(F=\rT}s/",
         "A$\u001bG8 Y.P\u001fR:U8\t\u001d>\b\u0001|QEn_A$\u001bG8 Y.P\u001fR",
         "\ro\r\nx1\u000fo\u0005\nxOQ M&d\u0011\u000fe\u0001\u0007!v\tc\u0006\u000f~\u0000uv\u0002*l\u001dPP#\tP\u0011WT\u000b\tB~L~\u0010\nL\u0015\r4\u001f)c\u007f\u000ee%\u0001^\u0016_4\\Qs\bpU\"\u0002X3me;!b~lGY\n[5so\u0002\u0017v)yT\u000b &7z~\u00041x.\r~0'\u001cvW|\n\u0004eqZa]\u0007\u001c",
         "4@gHud6@gI\u0010yd\u000b4ik'\u0015z<gYn\u0003X K Y)X\u0001yjW7y!Mt{yj\u001fpjY/\u0019l\u0016Qy\u0015@?n+G\u0010z M/M,Z=[_du\u0017\u0019\u0013oU4\\'i[St|%V^d&M8K^^\fd\u0011urRy[\u0005\u0019sn\u0019}m))-yJ#Ohrw\u001a,)\u007fd)A`Pi#wZ]\u0010!-%Y;Q~#uV]",
         ",,bT!</0>TKdbr5\u0001\n<\u001c$\u0017\b5B\u00053\nN%E\u001e74\bv<\u0017\u0007\u0003_tg\u0001\u0002h`5E\u0004\u0012\u001fStd\u0016<\u0001l9</\u001b\nv(j\u0000\u001e%\r)9\u0010<d}0g\bn\n\u000e!L\u0017n3N9a+%\u0015A\u0016y \u0014i_\u001aS\r\u001b\u0014\f\u0007:\u001e2\u001d0$y/8eI2>q#X\u000e'op$;M'8v^",
         "\u0012E[?\u001d{\nO\u0010gwa\u0006YIe\u001bSR\u001d\u0013<K\u0004\u0004]HdJ}\u0012\u001a\u0016\u007fw",
         "Q)5X})R5iX\u0017q\u001fwrXphbc?bH,i\u001f2L~oq=`xEhO=RPX%Se\u007fW-JB\u0010]`ol\\\u0010d\u0006lW\u000e?LE~o~;j^E*A\u0003Cax(\u00026RAzY\r7RfG(lbmeIZQ\u0019T\u0004YRZ\u001eErW+a\u001e6<xlR=2En+\f&\u000fQ's\r'jB/%B[",
         "hXJw%L+X\u001dq_N*Y^ #H,4\u001ere\u0011(\fB5?\u0016V",
         "y-\u000eD%wz1RDO/7sNQ(6W\u0007qR\r\u0012a\u0002r~uwB\u0005KI\u0011;B3Ka\u0010%q3hb1vw\u0015Ui\u0005\u001a`?\u000fq7!t\u0011[D34Y?QYr0]#\t\u001b2pg\u0007\u000e\u007f7\u0007c$\u000eo\u000b1q#QM!\u0000_6i\u001a\n\u001b&`Y[\"$j\u0012f 2'koY\u001b!&cc4\u001e#$%%W]#s#_",
         "_\u0007_\u0000-\u0014XRL\u000fM\b\u0015FF?6Vd7N1\u0004\u001fr\u0015R\u001d}(X\u0015s/7&F4S\u001b)\n\b'm&7(^T\u001e@\f\bd\rM8v6a7R\u001br<]\u0017O\r\u0002\u0015\u0004ZkE2$E\u0011U?\u0006\"\u00051W\u0000\u0003\u0015W\u0000J\u001d\u0003/})c#/#\b\u0016wO.\u001fh0\u001f\u007f&\\T\fM\u001a3RD\u000f/\u00105\f_WV\u0006rRDj\u0016GtSP\u001bS\u0016v\b9",
         "\u000eYU^N[\u0004QOP,GL\u0012ArhO?N}La{<\u0006\u001d\u007f\u0012{?pUklp[EfN}p;N\u001b\u0004I\u00130|gu\u0017P*DgJFB)cuoiG%sHMlN<z\u001cYJK>DBLK\u0013>]]yWs*{hiLx\u0005Q\u0018LL\u001b8Q\u007fTa{ [^4\u001dE\u0002BTP\u0010E\u001e\u0000%",
         "R,#]I\"\u00131$\u001787\u00063\"\nT\u0005Vp|P8kSv|\u0004I.\u0002t'm",
         "R\u001c0}}\u001dWOh=\u0007\u0002\u0011\u000e\u0012\rg%R@\u001d)=\u0007l\u0012\u000e|d5Ye5=;\u0001\u0007\u001e<\u0001K g}\u001b\u001b{+\rokzd^\rE\u0018\u0006`$A\u001a\n-x\bB\u001a\r\"@\u001dyij<M\u0006\u0003G;zy#e\\1$}<q\u001f:\u001fk\"\fF\u0005\u001fG;gy\u0013\u001d@#{I\u0013F7\u000bC\u001207`\b\u0002IWvk\u0019\rE&!hXV\"n?b\u0005[Xh|y\u0002L\"",
         "\u0011qC\u0012a<\u0012m\u001f\u0012\u000bd_/\u0003\u0007l}?[<\u0004IY\t^?(1<*Y\u0006\u001fUp*o\u00067Tn\u0019o%4u=\u001fI\u0018?AQ\bcB'sj\u001cM\u0016\u0012w\u007f1c\u001c\u000f6{5\u007fDMv;\u000f[C)sL\u000bxC9Oz\u0019\u007f\u001c\u001beK7j$LNPN<\u0014\rfo\u0002N+v;m\r3\u001e\u0007lnLhyO38Mj\b\nb:\u0016\u0003\u0004\u001b{1\u001e8\u0017\u001as=s",
         "\"x\u001e..\b/vR%IV>v\u0002 %db7\\{IT77_~pI:z]G",
         "UGK\u0001~]FFC\r\u0013\u0003\u0004\u0006dM|\rD\u001aftP>UV\u0005\\T-\u0011n\u000ba+\b\u0012\u0012An\u007f7Bt\u0002QuVIwg\u000fH\u0019GMYkT\raT@T\\<L\u0013tVi\"\u0017hZRrW\u0014a\u0003H}YVIC\u0000W(Q{\u0004mAY\u0014c\u007f`p\nez\u0000\\T_tn|1|\u001eIL\u0006HjY\u0017W;Hs\u0014\u0015@DPy_M*",
         "v\fo< /-\u0004\u007f*iN\"\u0013x<)\n.\r|@f\"!Hz#%\"vN\u0000",
         "r@uKdocH\"\u0001\u001benB-\fEbnX)pctiH5Jcd0AD",
         "\u0012Y10U+D\u000f#`S\u001bNEfF\u0015XM;\u001b:DDDSq0U#\u0010\u0016&?u]A9#i\u0016`\u001a.\r1SCw\u000f\u0017>Aus\bp;s^o\u0005\u0015bP_b\u0013\u0015~Z\u007fr34^vzK\u0007\u0010xF{\u001b4\u0018Xu}J\u000e\u0015F\u0015#B\u0007vrIB\u0011X\u001b{e+U\u0016pA*tS\b,=Sb\u0014V7\u0000P V\t3r\u0016pW\u000bJ",
         "\u001e<\u0011\u001cK\u0013\u00066ZD!\t\n \u0003FM;[b^\u001c\u0011lW0\u001d\u0011F\u001d\u00003\\J!",
         "*\t0@}\u0016lY1B\u0004\u001a9V0M\u007fd.\u000b=\u001fd\u0002!]?Y\u0004",
         "HjZB;4N;F\u0002fW\u0014mBS`;&9\u0006\f8WH<\u0001\n8g\r0\u0003MxW",
         "0\u000fjgj;7\u000fjz\u000enb\u001crfb\\>P#\u0001?lm\u001cce2lq^\u00120iis\u0011v=iu1`#flw~\u0004.fp5\u000f_}yho?X}yu\u000b",
         "!\f\u0013\u0014\u0007Gv\u000fRO`S|\u001c\rC\fa(XW\u001d`\u0007v\u0002\u0011U\u0004\nv\u001eS$PZoP\nU\u0007Y.\u000bm",
         "ySe+Y7!]$iSY%\u001ds\u0014Re:o#\u00181f\u0012\n\u0014(\u0006!&k\u0004i0\u0006\u0003o\u0012k6\u001e\u001c|f\u000b-<>\\\"\u001d0>\nM\r\u001e\u0001)\u0001ael8b\u0006{4:\u00063\u001c\u000e\u00033&c\u001a\u000f&\u0017Y\u001f\u000ek\"-6\u0003\u001aL1\u001d)$zWo\u0014\u00188}O.\u0015T)\u001ec!\u0016h4pVa-\r'x\u0000.Q",
         "myCNG3ne\u001fN-k#'?@h>SU\u0007`qvvBHMsWcR8Oglr6:e\\\\dM\u001bNlAfj;d\u0010I2T;U|^nF<v}plr\u0015clp`T5Q\u0010r_G\u0012raqMt\u0001XBr3I\"tg@eI'j|L1M\u0013Nb|Uf\u0016*\u00147f5\u000bGP>4l\u001e*BvnmDST10vyEUoi6\u0000S\u00121r\u000b",
         "H\t&V_/\u0014N|Q!w\u001bIZ\u0005Qkr\u000b$Q\u001f~\u0003NuSD\u0017",
         "Y6g\u007fS%\u001c:e8\u0013\u0015\u0005g$&\u000by73a\u007fT\u0015Y2ax\u0005d\u001ccc#l",
         "F;\u00101H'ChHq28\u0005)+Jc6{8\u0011VT<If\u001ejS gT.o~'ukKgOgeN.v~;Ql\u000fu{\u0016F@\u000e1S!TWOw\u000b\"BWFUW\u0018bT52i!\u0016x\u0016UX0n^\u0006Sb\u0004s`1aQ\u000fR@\u0010SN\u0006G{\f5\r\u001bcd2\n\u000b$Lg\u0011p\rgW`\u0006\n]%HcJsKb\u0016xwg\u0002:\u0017y\u0012t\nlX\u0005",
         ".z@\u00119^r'\u001dE9grz^Og\u000b@.\u001f\u0014=Y\u0017o]Lm\u0016-oM\u0015dgohABq]ox\u0018K\u0000\u001fhtO^:\u001fx-F/",
         "cl=+ZS\"q:a+F7s<|Gtg>m%+\u001aaa,uM\\gf%$+\u001a`m'rSN'eap+",
         "u\u0019eT=~,M2U8\u0011)^r]8|\u001d\u0019d]Ci\u0014C\f|gm#K\u0002\u001eD+\t\u000e;HY}\u0002\u00125cXx!\u001c?]l !6\u000euM_\u0016\u0010\u0003GIh>\"\u0012DX~|\u00190\u0019~xrLnJG{4.\u0019\u001evt\u0017\u0017\u000e\u0018Ul\u000b?\u0005eZW0\u000f\u001b_JW\u00133\u0015~\u0007~4\u00138\u0018~hsM#%j!+L\"@y)}\u0003^",
         "M`l&4l\ti>\u007f!\u0001\u00114yx!m#f4 w\u0001M`{w)q\u0017d4\u007f$\u0001",
         "BH9`Y\u007f\u001bPj\u000eZu]H4bh\"\u001d\u0018i>?!\u0019\u0011mgNdH\u00136\u000e",
         "\u000658\nYCRr0L[;Zb&\u0011WWh1`I\t;\u000eh8\rA_\u0003h$O0",
         "\u0007](^sNFI1_\u0018LP\u001a\u001f IB.\u000b%<~H\u001cU*\u0000yT2g\u001a\u0005TS X\u007f\re\u00130}\u001a\u001cTO\u0004_;\u001fQb\u0013s:[yU\u0001d{\u001d!V\u0017dr?}l7g\u0001XCUCK\"?rD;m29Hp&S\u0005\u000b{{\u0007s$9dr\u0012H8_'o6W\u0006`aI\u000e\u000b)\u001fyCESC\u000f`H\u001a\u000b:\u0019'\u0016\u00016 \u0000rG\u001aQy\u0018!)",
         "2,\u0015D\u0006r4?\u0012R6l?1\u000bXZ^bvQ\u00076p2?VUIh8t\u000e?QmopR\u0006L`\"rk",
         "\u0001\u0001_kao\u000b\tEe\u0003sCJdfGW+,sP2fR\fe?R]5\u001bwY_y\u0005;rejh6_LHIs6\fFDqZ>7F[zy\u0012;A<Rx\t%aqJQ+\th\\;*!/Po<tS6Ly:r\u001e:T0>g #U9`MS>V\\zk\u0003\tM\u00012q\r\u001a^e?q\u0011X/",
         "n=!-{Vm!}-\u0011\u000e c~\nH\nt\u0000E#W:=+&\fO\n`\u0006\u007f\u0005@\u0001o6v\u001b \u000145\\;[ZU/R)t*j\u0006T\rc\u00160rayr/b\by's\u0019n\u0013u5X0]3U4 \rb.yp*(HsU\u0007K\u0000U0ztQ\nW~c\u0017};mtjI`\u0019p&|rm\u0017<-\u001b&i\njrb0.TqO\"q(Ue>g *\u000e\f",
         "\u001dgs\u0017}r\u00125w\u0018\u0004c\u0015\"x\u001d\u007ftx3m\u0006b$\u0001%*Xy\u0019\u0017$t\u00019`\u0001c*\u001a\u0004",
         "\r\u0014A?,v\bG\u0019\u007fViN\u0006Jy\u0019A-u\u001am\u001fq,\u001ak@(<.\u0012vg96(jT<\u0014S[LZUmBR[`|,I?hT5kK3{y~fw&cYU6O\u001e\u0017Mj\r=\u001eCk{\ng#hD]\u000fS%jlf\u0012b$iD|*I\u000bkc_03S\u0013A\u00045l\bD@clt[*I|7j_S_;iqb\u0013_a4j\u0018\u0015\u001cz3}b",
         "h\u0007(%\u0007),\u000ez|\u0012D4S={\u0012(\u0006\u0001p%MDh\u0006x%\u001c5-Wz~u",
         "5\u0014kS#z7\u0014$@%Gi\t6d\n\u0016gw'^\u0016!mEyQ*&qkKa/\u000bvyt\u0004':6iQa6\u000bj]s@5\u000eGJ_Aq&pXH\u00007~sNH\t\u0015\"InKzr\u001cp\u001agY\u0015-abAI\u0013\u0017U\u007f\u007f~!$^^__\u0013;WKdCuxJo{}J~eEeTs:~B*\u0000J>lW'R5&f\u001c\u007f8'wk\u001bf]4\u007f=T\u001a",
         "\u0006)\nK])\u00173\u0006\u0014lvIo1o=x7~\u000bs\nr\u0005 \u0004O\rn+\u00124J i9-QB\u0011))\b4S u\u001d*\u0015P%X\n\u0006\u0014\u0014\ro\u0018\u0011URUl\u000e\u0011\\p\tV.\u0012/\u00177oZ>\fp\u0006~\"\u0018\u001cv<J?&+D\u000fA\u001e\u0006\nv\u0010H\u000b=\u0016\u0010SU/\"(/U#\u001es\u0012\u001f\u0003u\f#\u0014/\\\u007f\u001bs\n^\u000b|Z(mL\u0006t\u0001rW]\u001cx^C",
         "g\u0005g\u007f#H>\u0001ns(6;I3M}S\u0013\u0003N/#L\u0010\u0019#,\b\u0006.!s,\u0007p\u0013\u001fVV#p\u0001\u0004&X=Gg_Q(\u0014p$\u0001et\u001bG!U~w}z\u001b<#E\u001eDd+zo}{?8],\u0019q\"\u0002b/\u0015h2\u0007^h\u007fM,\u0014OQ*F\u001f\u0018^k ko:APEY&\u0004y(<OaZb\u0015*N?\u0003\"l<\ta\u0018\u001f",
         "d\u0000\u001a?~\u0000$P\u00018,a9\\\u001c&aa6\f\u0014!\u007f\u0004#\u0002\u0004\"\u001dX`^\u0001$|\u00180E\u0006v\u001d",
         "\u0011,5\u0019g_\u0015)8TnfMftz\u001e7C\u0018e@\u0002\u0000I*;O>\u0007U\u0004\t\u007f;*R\u00166\u001a3\u001b\u0012\u0006\u0013\u007f\"*N21^!/c%\u001d_e\u0007T7\n\u001e#_W!\n\u0017\u0001\u0003m\u0001\tdf=Tu%G\u0001\fE\r\u0003W\u00076q\u0010=`5\u0005z1\u001dA\u0007\u001as$&]aYn\u00009c^\tP+>\u001b'\u001f\u0017u%&g\u0001\u0019&%\u001e0\u0018\u0012;d&3VOt$C ^\u0019;X",
         "p\nxf\u0006J+\u0002hpO+2\u0011qu\u001aF5\u0017q^\u001fP5p-d@\u0010u\u0014h$\u0019SIN{t@Q*\r{#F+",
         "U\u0010\u0005V.fV\fYVD>\u001bNO\u000f\u001d\u001b\u000b&\u0004R\"6FSF_\u001d4k\u0018]m\u0003*[ yq;\u0018|:}s+\u0006FRgs\u0002\u001b{\u001a]\u000b\u0015\u001f\u000f8\u0000k5\u0001V\u001er`-af\u001bziu\u0019kY\u000fV|:R\u001e\u0003L>>\rXsV\u00031k\u0013\u000eT\r\u0007j[]I)g{-D2t7IRXC#4\b\t?\u000b|b\t\u000bNN-`RbPJ%=\n\u001bF\r{&7\\S\\z!T\u001fS\u000b|[",
         "\u0016^=<q\u0017\u001bZ#;\u001b\u0003\u0019E=\u007f\u001b\\\u001a@&t\u007fQ\u001a\\d\u0005*\n\u001f^+a'\n\u0003\u001cZ",
         "\u001e*\u0000J\n[^z\u001bMX:B~\u001b2P\u0004^v\u0012@\u0010\u0000D,\u00122P\u0007Do\u0000S\u0010W_hR2",
         "*&\u0011* /+aE</Cvv\u0003*`sN6W\u001c\u0017\fO\u001fb\u0002\u0011\u0011Pfd\u0004\u0011{J\u0005\u007f\u0001\f>I\u0005t\u0005\u001c$_\u0017b+ 3q(\u007f\r\u0016\u001a(3P\nl\u0012Ikm&\u0001>V8\u001646:C\u0014k\u001d3sU9I~0\u0007q\u0017uy\u0017\u001c-\bPvh9B>h\u0005i-k\u001bF\u001fP,k;I{):,eRF6.c%O?1{p*/",
         "E\u001cF\u0011?.\u0004\u0001A[N;\u0011\u0003GF\"\tAA\u0019\u0019NgDF\u0019H?\"\u0015DB!#n\u001bA[D0fM\u000e'",
         "~d\u0011-1E*mE3R\u0012teM<;\u001eMkM,?x*:\u0010o;\tok\u00124R",
         "B$,S\u0000\u0017Q%$_mI\u0013e#\n<Fy\u000f#\u0006\\\u0016d+!\u00046\u0017x\u0005$%,CRsd(.UP)\"\u0019\u001d\\p/\u0003\u001f\u0014b\u00050`&)~\u0002&\f2\u0014Ayx5\u001fUqt56#WRB'%R\u0011o_1#\u00056\u0011\u007f\u0018;8\nQ\u000fr \f\b\u0015Z3%\u0006\u0010t\u0002-\u001ec\u0014LMt6\u001c\fF\u0006,\\\u0019VQ_0._\u0006P]I3\u001b\fJ\u00020%\\RQ?41\u0013]A\u0004'0\u001bQ,",
         "U'\u0006[\u0010E\u00143\u001fZ{G\u0002`1%*I|q\u000b9\u001dCN/\u0004\u0005\u001a_`\u001d4\u00007Xr\"Q\b\u0006\u0018b\u00074\u00197DV%\u0015\u001a2iA\t\u0014^\u001a^S\u001eU\u0018B]E\u001e\\:\u001ege\u001d/] ^\u00111\f:\u0011Oi\u0017\u001c<+{t)+\u000e\u0018pU\t\n<\u0007y@2\u0016ZDdd-(e\u0002B\\q\u0007\u001a\u001aH\u0017)mU\u0017\\\u001e+\u001c\u0002\u0014\u001dEL\u0017^\u0006BW>Q\u000e\u0007@.uU\\EK_0\u0004^\u001e\"\u0017}\\\b\u0005DV\"RX\n\"\u0017tT[\u0012SR%V\u0000{",
         "\t<j\u0004O4\u00141'\u0006vh\u0003$7^\u001aZTfm\u0003N\rWc.BJrQfi]K\r\u00178%\u0004\u001cr\u000f2n\\v4Rgn\u0006Fq^e)Fv",
         "o<\n]Oc2?R]\r\u00133-\u001a\u007ftB=S\u000bEhu7aUJTr+OgzQ_,]X\u001fYnlM}zH_0y_[KZ\u001dnsZ\u000fr*|d\u001bI*)jd\u0012kv\u0013Jga\fH*>KBky;FmRmC\u000f[Se_p\u0004zsDmo\roHX\u000b,\u0010KWf4)(?\r\u001fPlhfN#\u0005j1mMJQo2>6\u001a\f*hhG_](3\u0001",
         ".\u0017d&VDf\u0013e.W~|Oo8\u000f\u0004vNe@_@nI{2\u001fDt\u0013{@_AyN:z\u0017ExF;@",
         "-M/IeL.QsI\u000f\u0014c\u0013Im^\u001a\u001d\u0002sqi\u0010/\\|Mn\f\u0001nLHC\u000b\u0013Q)@rK\u0003tLQC\u00177VmRF: zl\u0016n\r2m-P6\u000e$m$rj4\u0004nW\u0015T\rpBtre\u001c\bddt_(\u0015ZSFl#4zrts*!An\u001207\u0005^P-r\u001c?\u000fx\u0016a\u001d7\u0003\u0015\u00147HqVdQfJ*?",
         "C'PZ\u001a\u0011X#S\u0005jJ\u0010uf\u000f/PcfOF:MDh\u0014m[\u0017f\u0001K_#\u0012}fcK\f\u0010Xgv{\u001biX\u0018HKRN\u0003\u0001KR1vY`\u0014\u000fWh\u0005c\u0017yR^U\u0010n{\ffQ\u0017ln2N\u00038wp\u000fTs\u0010v\u000bUSe6ieQSq\u0017UR\u0000_m>\u00134S\u0017\u0005gCE\u0016F\u0007<*",
         "\u007frGw(f?\"\\pz\u0007=(^s&kFv\u001ba-7|>\u001f`%6Fv\u0019l3d'6Iw46F",
         ">O0JuD~K:\u0017e\u007fb\u0018rdB\u000fk\u000e\u0010TfCwI!\u007fZ5uO\u0011xz'DV\u001b\u007fTOV_f\u0016_\u0011crn\u0016\u007f4xw$FM\u0013_s\u0006{U\u001cC\u000f:\u001bb%8N\u0017DX\u0004ANgx[\u000fnT\u001bZ'OLs\u001fc'6Vfc\u0018O\u0004DPcOt5ikfb\u001fF?\r`On\u0003n\u000f;&",
         "y3b/(\u0018:35)R\u001a<\u0012ii.\nGf4(l\u00126#e*7{",
         ";z'\u001d >3a4\u001fc\\if:\u000eJg;?dv$d;?6\u0007a59d_",
         ":\u000b5/pOj\u0011`)\u000f\u0015+Mbqe2g[\"ih,n\u001afyW<?X\u0014oH-M^c\\1\u0016b.\u001dGB\u000eeZ\bvn\u001cc\u00017Qk!\u007f,)uU0z\"\u0015{_\u0016L\u001ebmF\fD_\txs\bw\u0000)sA2g\u0001\tkU!><6(3\u001bc-\tnd-\\=\u0003\u0015`\bf\u0007elvO8\u001cXzw\u0011a\\!l0Oza",
         "^iB346\u001ftEyE#\nvCd)\u0011\\3\u001f?E\u007f_3\u001dj4:\u000e1F\u0003",
         "\\\u001aH[\u000b^V\u0012RUiB\u001eQH\f0g\u000e9\u0003Q\u000fJCLA\\0Hn\u0007Zn.V^?~r\u0016dy%zp\u0006zCM`p/g~\u0005Z\b8c\n'\u0007h\u0018}S\u0001uc\u0000\u001dc\u0004}jXenF\bUQFW\u0001\u0004O\u0013B\bGtU.Mn\f\tW {oDZJ\u0004\u001b~2C1X@P\u0001IUU@LC8\u0000\u000eEN\f\\\r\u000eY\f}U\u0001\u000e\u0019N\u0018F\tXV2",
         ")\u0007o0Cz1\r$h)`=\u001b}jERlV#6\u0019\u0005.\u001ed4E<h\u0015~o)|0\u0015 gVd:^x\r",
         "4.\u000b\u0002\fUm6Xl\u000f_+.\u0006\u0000=\u000fgtPlU]/(\u0005\\R]/5a",
         "%9C\u0004\u000bx68K\bf&tx\u000fq\u0016}8\u0018ap6\u0011'=nv>>a\u0015mt\u001bz\u0019\u000epL\u0002,\u0004?bT ;\u0018n\u000b\r\u000b!)\u000eAW!>7,bN,\u000f\u0013-O~\u00189\u001b4A\u000f\u0016)<,iQ;\b<:Jd\u0016/!1\u0003[\u0017\u001b\u0013.vk6\u0012feQ\n+!gjT4\t;92\u000eM\u001f|g)3\r^zf=BH\u000fx=T",
         "\u0000Xk0`\u0004\u0019Jl9_\u0002\\\u000fj=\u0015#*`\bf\u0011\u001cLJ(bd.\u0000\u001a9\u0002\u0002\u000e!yk\u0005%YKn\u0014\t\u001c\u0003\u0011\u0013\u0010d\u0005]\u001aqn\u001eg7(~n\u001f\u001a_OJ2\u0007o\b\n^?)1\u001a/\u007f,\u0019\u001f7\u0017\u001e\r\u00176\t\u0010^(#.:!h\u0013'>\u0016\fc\u001cg\u0016$\u0017|)[f_I\u001d:*#\u000eKFS",
         "i\u000e\u001f\u0012~J>\r^I\u0019^4\u001e\u0001EulbR]\u0013(;0\u0019\u000b\\(]'\u0007Q\u0013\u0019\n>\u0000\u001dS}\u0007>\u001c_\")W'R\u0006S~Tf\ta",
         "1dhXe|2x4X\u000f$\u007f:\u0002LW(\u001eX\u0012}0%=r\bGM,?ocBJ\u0007\u0015J\"ZM/\u0016u1}j|6U4\u00050~\u0017P\u001e\u0003Up\u001c'\u0017eU\u0007\u000e+\"QVx\u0010K-SC}\tj\u0010cC03N,|6+\tIkwL:\u0018plCf13u9Nh\b\u0015t(<686t4F0{-s#<`92poEv~lkRQ?&mj7B7p\"\u0016",
         "\u0013\t?d]hE_-4[XO\u0015h\bb\tAky2~>KY'=B9Ww\u0015\rG\u0014Pe*hO%\u0010u\u000f\r^\u0014LA-,]\u0011aV\u0001-\u00199VD\u0016l_aUR\u0016e}=or\u0015\u0016\u001a\u0003V\u000695}2G~\u001f%{\bsc!\u0012I;xB\u00013{$qW:/\u001dgls%\u0011\"%GIt9\u00196FAxT\u001b`\u0013\u0007-%^1\u0011\\Dm\u0012#\u001aFt;D1J@D",
         "\fuP&\u0011O^d\u00052\u0016>StM6/XI\u0019R2\u000fX\b`DuQC5vE+\b\u0003L`\u0002u\u0013>",
         "_C'%lw\\_{%\u0006/\u0011\u001d&-y/LcY\u001bi2\u007f@G\u007fZ\u0011zR,pGu\u0007\u007fS\u0010j\u0010\u0004\u007f{\u001fD%oHW\u007ft\u0015{LS>K\u0016E}p!K\u0004^S,:?5A[\"9x\u0015@~%/Z\by@M\u0004y\u0007L\u000bb\u001d|:[cw >\u001alQB0Gwp~ Ai2\\W 8\u007fu\u0002L\u001d,6-\u0003Mx?>{L1",
         "CvAte\u001eD6\u00112'&\u001fjWS;m\u0018\u0003&@\u0004F'%&c%]=x':\u001fE\u001f'!z8a\b\u007f%S\u0017\u00164\u0006\u0005W?E\u0010\u0007+Q9\u0019\u0013\u000b?f\u0010iG\u000bA17@3\"\nl C4\t<2kM$\"\u001c{b\u001a*/\u0000Ncw;\n$X\u001cy\n\u0019FS\u001f\u001c=\u001b\u001a:[\u0016\u00168Km*A\u0015y\u0010\nkJ\u0004v\u001c{<IE-{e#G\u001c{\u0002sd\u0019\u0007F\u0003u8K\u000b|\u0003eaBz"
      };
      m = var6;
      String[] var7 = new String[259];
      var7[1] = "java/lang/Boolean";
      var7[13] = "java/lang/Double";
      var7[17] = "java/lang/Long";
      var7[20] = "java/lang/Void";
      var7[24] = "java/lang/Integer";
      var7[37] = "java/lang/Float";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Scaffold";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Speedbridges for you automatically.";
   }

   public enum MioEnum0182 implements MioContract1193 {
      NONE("None"),
      PLAIN("Plain"),
      FAST("Fast"),
      GRIM("GrimV3");

      private final String m$$0xdQc9lDyza3UXBrqSyg7RmXnf7R2yV4rWpogRmaIBSbr51NPFADzQGHb9Ik7rpcoksVTgHuFm63qRIBIbfsLDZ4VUeujiBth;

      MioEnum0182(String var3) {
         this.m$$0xdQc9lDyza3UXBrqSyg7RmXnf7R2yV4rWpogRmaIBSbr51NPFADzQGHb9Ik7rpcoksVTgHuFm63qRIBIbfsLDZ4VUeujiBth = var3;
      }

      @Override
      public String getName() {
         return this.m$$0xdQc9lDyza3UXBrqSyg7RmXnf7R2yV4rWpogRmaIBSbr51NPFADzQGHb9Ik7rpcoksVTgHuFm63qRIBIbfsLDZ4VUeujiBth;
      }

      // $VF: synthetic method
      private static ScaffoldModule.MioEnum0182[] m$$15umxvAIUctsdreqNCesbwpzcPxcypcFH0XsdlIhrWS1PDogCjQQgrqW27GSTiEqaIHV2smE7niiJvyJhd2sn8BiaxG639sGR() {
         return new ScaffoldModule.MioEnum0182[]{NONE, PLAIN, FAST, GRIM};
      }
   }

   record MioType0181(BlockPos a, Direction b, float c) {
      MioType1551 m$$lZ1LLBEEwo4z2a5moO8j2FAX4sNaA7R1AM1owO9U9goT3L5heJJnnKwwY7Vj9Rrji0KNcEDXAdxbpUKTc0QIVMApQtSq7adf9() {
         ScaffoldModule.MioType0181 var1 = this;
         if (var1.b() == null) {
            ScaffoldModule.MioType0181 var2 = this;
            BlockPos var10 = var2.a();
            int var4 = 1232684240;
            BlockPos var3 = var10;
            return MioType1551.m$$5FS3sZeuZj06XUyLAkQl4IDXl3QmIgpNrTBwsa7ryjgUuGMY0v2edK8MKZeD0JJwB1vLuSAWmLPZglJ2HC09LWFAkAzQVB2S2(var3, var4);
         } else {
            ScaffoldModule.MioType0181 var5 = this;
            BlockPos var10000 = var5.a();
            ScaffoldModule.MioType0181 var6 = this;
            Direction var10001 = var6.b();
            int var9 = -819188856;
            Direction var8 = var10001;
            BlockPos var7 = var10000;
            return MioType1551.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var7, var8, var9);
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private ScaffoldModule m$$AtKGvhcFS9XZzyLLo451MAAeFJxvz5MIFzFkqkyQcwrl0mYP0MgJdnOn4U3Sbv12WAfQVJFWDpone96aFpfx1hiGCjnI3jZF2;

      public VisibilityRule01(ScaffoldModule var1) {
         this.m$$AtKGvhcFS9XZzyLLo451MAAeFJxvz5MIFzFkqkyQcwrl0mYP0MgJdnOn4U3Sbv12WAfQVJFWDpone96aFpfx1hiGCjnI3jZF2 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$AtKGvhcFS9XZzyLLo451MAAeFJxvz5MIFzFkqkyQcwrl0mYP0MgJdnOn4U3Sbv12WAfQVJFWDpone96aFpfx1hiGCjnI3jZF2.m$$7E3kBIG299jgYV5Cwd6c1Hod6LDR64pIvjMvPSM8ksNNLAs57BO2NNv2sj5MLRwW7zF9PAQPghT0dYXMKiGmiM27ZravkeqIk;
         MioEnum1684 var3 = (MioEnum1684)var2.getValue();
         return var3.m$$ExlF1Ar4ehiu4XNPPyFB2vrn4ZADx4hNPCTQurbQd6FwtVg74serPiIAgSLXmEpuHiiETnNfNduDHm2FN9kod2ZSrpUhmUBXX();
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private ScaffoldModule m$$ohs5BnX7fZnDz85s5GgDVtSChTGZTmkXW5mamzR1rc601Wngvphlp0il4pRUxxwHR6FLCmXnUb8z1nqinldfv6Zd9jh5GRFyA;

      public VisibilityRule02(ScaffoldModule var1) {
         this.m$$ohs5BnX7fZnDz85s5GgDVtSChTGZTmkXW5mamzR1rc601Wngvphlp0il4pRUxxwHR6FLCmXnUb8z1nqinldfv6Zd9jh5GRFyA = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$ohs5BnX7fZnDz85s5GgDVtSChTGZTmkXW5mamzR1rc601Wngvphlp0il4pRUxxwHR6FLCmXnUb8z1nqinldfv6Zd9jh5GRFyA.m$$7E3kBIG299jgYV5Cwd6c1Hod6LDR64pIvjMvPSM8ksNNLAs57BO2NNv2sj5MLRwW7zF9PAQPghT0dYXMKiGmiM27ZravkeqIk;
         MioEnum1684 var3 = (MioEnum1684)var2.getValue();
         return var3.m$$1nBLRKS5Fs4as13Ax1bQUaYR0Vr63EOZKli8K7R2bZ5M0XPU5LM07aiT8grudzfuWTwJHXo5VDafhuspyUYCHtiytHG4AKoWr();
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private ScaffoldModule m$$NRcGllFDxU4GagkOKroniCnSnttnXR4aAF937RirA7lHaDU4y5107hOBHl6rvKZeAFmQm8zdw7NyE6OsxzBCTeDkTOqUCcvv4;

      public VisibilityRule03(ScaffoldModule var1) {
         this.m$$NRcGllFDxU4GagkOKroniCnSnttnXR4aAF937RirA7lHaDU4y5107hOBHl6rvKZeAFmQm8zdw7NyE6OsxzBCTeDkTOqUCcvv4 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$NRcGllFDxU4GagkOKroniCnSnttnXR4aAF937RirA7lHaDU4y5107hOBHl6rvKZeAFmQm8zdw7NyE6OsxzBCTeDkTOqUCcvv4.m$$7E3kBIG299jgYV5Cwd6c1Hod6LDR64pIvjMvPSM8ksNNLAs57BO2NNv2sj5MLRwW7zF9PAQPghT0dYXMKiGmiM27ZravkeqIk;
         MioEnum1684 var3 = (MioEnum1684)var2.getValue();
         return var3.m$$1nBLRKS5Fs4as13Ax1bQUaYR0Vr63EOZKli8K7R2bZ5M0XPU5LM07aiT8grudzfuWTwJHXo5VDafhuspyUYCHtiytHG4AKoWr();
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private ScaffoldModule m$$0OdpOPai6AhEmKXHa85R3iC3w0wXvoL4EM4UWFnEFT8NrzAZBLzkA8EgMJdkCqd4AqwWGc6GNpDuaaKxO1YjiEYwcgIl5tD4H;

      public VisibilityRule04(ScaffoldModule var1) {
         this.m$$0OdpOPai6AhEmKXHa85R3iC3w0wXvoL4EM4UWFnEFT8NrzAZBLzkA8EgMJdkCqd4AqwWGc6GNpDuaaKxO1YjiEYwcgIl5tD4H = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$0OdpOPai6AhEmKXHa85R3iC3w0wXvoL4EM4UWFnEFT8NrzAZBLzkA8EgMJdkCqd4AqwWGc6GNpDuaaKxO1YjiEYwcgIl5tD4H.m$$mEKqH9oATlAjxtbHCoxyOmimf8QoOVwZkVFd0km12MyyfKOxXm39blHhYK0OrEs2vOOCvdLBvBxeDClTu2tVa69woiWOAei1D;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private ScaffoldModule m$$yFFHoG9GeJhk4wQI4b9vJY8O9jcMK70CCEZlVt5ahVGWQXHy0D3ZW7DQn5jbef32Hp7qiMuar4P2CAXKSlmhmfsjbQryNl9EO;

      public VisibilityRule05(ScaffoldModule var1) {
         this.m$$yFFHoG9GeJhk4wQI4b9vJY8O9jcMK70CCEZlVt5ahVGWQXHy0D3ZW7DQn5jbef32Hp7qiMuar4P2CAXKSlmhmfsjbQryNl9EO = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$yFFHoG9GeJhk4wQI4b9vJY8O9jcMK70CCEZlVt5ahVGWQXHy0D3ZW7DQn5jbef32Hp7qiMuar4P2CAXKSlmhmfsjbQryNl9EO.m$$mEKqH9oATlAjxtbHCoxyOmimf8QoOVwZkVFd0km12MyyfKOxXm39blHhYK0OrEs2vOOCvdLBvBxeDClTu2tVa69woiWOAei1D;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private ScaffoldModule m$$fwnNJ6Y3rdce9vPjHXLuBHmTLAejj6DpJi6BeQHeC2cGUvAYAZsbDvAveAnL0928f1MfMEtrDqE3WENnZZMzZgrV48p0MGVtX;

      public VisibilityRule06(ScaffoldModule var1) {
         this.m$$fwnNJ6Y3rdce9vPjHXLuBHmTLAejj6DpJi6BeQHeC2cGUvAYAZsbDvAveAnL0928f1MfMEtrDqE3WENnZZMzZgrV48p0MGVtX = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$fwnNJ6Y3rdce9vPjHXLuBHmTLAejj6DpJi6BeQHeC2cGUvAYAZsbDvAveAnL0928f1MfMEtrDqE3WENnZZMzZgrV48p0MGVtX.m$$mEKqH9oATlAjxtbHCoxyOmimf8QoOVwZkVFd0km12MyyfKOxXm39blHhYK0OrEs2vOOCvdLBvBxeDClTu2tVa69woiWOAei1D;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private ScaffoldModule m$$L1TjLcg6tSIfkLX4SYXU8FSJ6ZhOGELffJPs8h3PwwRabvuhJJOJh6Tja4vB3rAbGXESwFpo4OhMvHr7ACw1us8T2e1EOHA34;

      public VisibilityRule07(ScaffoldModule var1) {
         this.m$$L1TjLcg6tSIfkLX4SYXU8FSJ6ZhOGELffJPs8h3PwwRabvuhJJOJh6Tja4vB3rAbGXESwFpo4OhMvHr7ACw1us8T2e1EOHA34 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$L1TjLcg6tSIfkLX4SYXU8FSJ6ZhOGELffJPs8h3PwwRabvuhJJOJh6Tja4vB3rAbGXESwFpo4OhMvHr7ACw1us8T2e1EOHA34.m$$mEKqH9oATlAjxtbHCoxyOmimf8QoOVwZkVFd0km12MyyfKOxXm39blHhYK0OrEs2vOOCvdLBvBxeDClTu2tVa69woiWOAei1D;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule08 implements Predicate {
      private ScaffoldModule m$$irLyKWNsVh1tMaIiCqOKTiRBcHNDALkYPsdQtvYy5eme73UjYVpla0PkaPmxo1sYcL6ImIFE2vNmLcOkU2lrq0qYW6LgNkHgm;

      public VisibilityRule08(ScaffoldModule var1) {
         this.m$$irLyKWNsVh1tMaIiCqOKTiRBcHNDALkYPsdQtvYy5eme73UjYVpla0PkaPmxo1sYcL6ImIFE2vNmLcOkU2lrq0qYW6LgNkHgm = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$irLyKWNsVh1tMaIiCqOKTiRBcHNDALkYPsdQtvYy5eme73UjYVpla0PkaPmxo1sYcL6ImIFE2vNmLcOkU2lrq0qYW6LgNkHgm.m$$mEKqH9oATlAjxtbHCoxyOmimf8QoOVwZkVFd0km12MyyfKOxXm39blHhYK0OrEs2vOOCvdLBvBxeDClTu2tVa69woiWOAei1D;
         if (var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3)) {
            MioType0042 var4 = this.m$$irLyKWNsVh1tMaIiCqOKTiRBcHNDALkYPsdQtvYy5eme73UjYVpla0PkaPmxo1sYcL6ImIFE2vNmLcOkU2lrq0qYW6LgNkHgm.m$$rycpJTVnF8HAuwMp69P11cWPkAXEqZeulWAKdqjIHyZOuCvRuwkw0Mkf34RjZ6Pb2iXXWzKS7EOflUMdoTsH76SxG0kZrD6st;
            Boolean var5 = (Boolean)var4.getValue();
            if (var5) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
