package me.mioclient;

import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public final class MioType0093 extends MioType1773 implements MioContract1416 {
   private final Map m$$maWc3GueMTeA74JiYjuMuyfZq5LughbkmHM85dCOroyl1URrfVEu7vpzYVN4bbzchq6Q9THMCiCwsSEHIb5uLS1JndsP7sy0B = new HashMap();

   public MioType0093() {
      super(new ArrayList());
      MioType0093 var2 = this;
      MioType0280 var1 = MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1695 var1, BlockPos var2) {
      if (var2 != null) {
         Box var5 = new Box(var2);
         MioType1695 var4 = var1;
         MioType0093 var3 = this;
         var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1695 var1, Box var2) {
      if (var2 != null) {
         Predicate<MioType0093.MioType0095> lambdaLocal10 = var1x -> {
            MioType0093.MioType0095 var2x = var1x;
            return var2x.a().equals(var1);
         };
         MioType0093 var9 = this;
         MioType0093.MioType0095 var3 = (MioType0093.MioType0095)var9.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            lambdaLocal10
         );
         if (var3 == null) {
            throw new NoSuchElementException();
         }

         synchronized (this.m$$maWc3GueMTeA74JiYjuMuyfZq5LughbkmHM85dCOroyl1URrfVEu7vpzYVN4bbzchq6Q9THMCiCwsSEHIb5uLS1JndsP7sy0B) {
            MioType0093.MioType0095 var12 = var3;
            Map var11 = this.m$$maWc3GueMTeA74JiYjuMuyfZq5LughbkmHM85dCOroyl1URrfVEu7vpzYVN4bbzchq6Q9THMCiCwsSEHIb5uLS1JndsP7sy0B;
            Set var5 = (Set)var11.get(var12);
            MioType0093.MioType0095 var13 = var3;
            if (var13.m$$dJtmMBYJ8bc8W8JNRqOmqUi59UeSpjhA8VmktXdHhLz2RITJ7qiNw9Gfxh9RO2SIv3TLltvS0Wr5XVb1phuKoQMUg8dIoGMTH()) {
               Set var14 = var5;
               Iterator var6 = var14.iterator();

               while (true) {
                  Iterator var15 = var6;
                  if (!var15.hasNext()) {
                     break;
                  }

                  Iterator var16 = var6;
                  MioType1226 var7 = (MioType1226)var16.next();
                  int var18 = -1448028202;
                  MioType1226 var17 = var7;
                  if (var2.equals(var17.m$$G3P9oLFEzqnwiHPFtmEs9cF6bo9doOpYggqPgZ1vgFhCywM9kcBC27J4TRP2GZ6GSgHdDHukdkLV44FwQe14ov4gYRC7oxGnp(var18))) {
                     int var20 = -1920268977;
                     MioType1226 var19 = var7;
                     var19.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW(var20);
                     return;
                  }
               }
            } else {
               Set var21 = var5;
               var21.clear();
            }

            MioType1226 var30 = new MioType1226();
            int var24 = -2037131335;
            Box var23 = var2;
            MioType1226 var22 = var30;
            var22.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var23, var24);
            int var26 = -1920268977;
            MioType1226 var25 = var30;
            var25.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW(var26);
            MioType1226 var28 = var30;
            Set var27 = var5;
            var27.add(var28);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      synchronized (this.m$$maWc3GueMTeA74JiYjuMuyfZq5LughbkmHM85dCOroyl1URrfVEu7vpzYVN4bbzchq6Q9THMCiCwsSEHIb5uLS1JndsP7sy0B) {
         Map var6 = this.m$$maWc3GueMTeA74JiYjuMuyfZq5LughbkmHM85dCOroyl1URrfVEu7vpzYVN4bbzchq6Q9THMCiCwsSEHIb5uLS1JndsP7sy0B;
         Set var7 = var6.entrySet();
         Iterator var3 = var7.iterator();

         while (true) {
            Iterator var8 = var3;
            if (!var8.hasNext()) {
               return;
            }

            Iterator var9 = var3;
            Entry var4 = (Entry)var9.next();
            Entry var10 = var4;
            Set var10000 = (Set)var10.getValue();
            Predicate<MioType1226> lambdaLocal12 = var1x -> {
               Entry var2 = var4;
               MioType0093.MioType0095 var3x = (MioType0093.MioType0095)var2.getKey();
               float var10001 = var3x.m$$lUvHCMHHylioryJ49hnh5sxdc1OLlCwRKfCNc7ZnlrGuuddeuW4i7CTnk4s9wO4RMsb4qYPCNFIrOU7uxOx4mfIbkun8Mhgzr();
               int var6x = -392177958;
               float var5 = var10001;
               MioType1226 var4x = var1x;
               return var4x.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var5, var6x) == 0.0F;
            };
            Set var11 = var10000;
            var11.removeIf(lambdaLocal12);
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1208.MioType1212 var1) {
      synchronized (this.m$$maWc3GueMTeA74JiYjuMuyfZq5LughbkmHM85dCOroyl1URrfVEu7vpzYVN4bbzchq6Q9THMCiCwsSEHIb5uLS1JndsP7sy0B) {
         Map var9 = this.m$$maWc3GueMTeA74JiYjuMuyfZq5LughbkmHM85dCOroyl1URrfVEu7vpzYVN4bbzchq6Q9THMCiCwsSEHIb5uLS1JndsP7sy0B;
         Set var10 = var9.entrySet();
         Iterator var3 = var10.iterator();

         while (true) {
            Iterator var11 = var3;
            if (!var11.hasNext()) {
               return;
            }

            Iterator var12 = var3;
            Entry var4 = (Entry)var12.next();
            Entry var13 = var4;
            MioType0093.MioType0095 var5 = (MioType0093.MioType0095)var13.getKey();
            Entry var14 = var4;
            Set var15 = (Set)var14.getValue();
            Iterator var6 = var15.iterator();

            while (true) {
               Iterator var16 = var6;
               if (!var16.hasNext()) {
                  break;
               }

               Iterator var17 = var6;
               MioType1226 var7 = (MioType1226)var17.next();
               MioType0093.MioType0095 var18 = var5;
               float var10001 = var18.m$$stMBZpjAqh1mORGsjA3KLCz5lZK41ZyZF65vsXsg9Q2bfMNvjjerLun6YPXj6PUVcBPRRLn3sjOQwDZyyGQsZk49i56fTcOuq();
               int var21 = -894328868;
               float var20 = var10001;
               MioType1226 var19 = var7;
               var19.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var20, var21);
               MioType1208.MioType1212 var22 = var1;
               MatrixStack var34 = var22.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
               MioType0093.MioType0095 var23 = var5;
               Color var10002 = var23.m$$mCLcgQl9w3ezwAPhRKp6IQ0jT6l0E0m0CSwXkxMfkA8k19snZ2HVXFczjmlgYgumttQwHWrw2UdUQdqa3vuuzzchxqjF4gb2W();
               MioType0093.MioType0095 var24 = var5;
               Color var10003 = var24.m$$GUIVcnrfe0iqpdwrCzgelXCSfm9QgWcEoBFJ0QZEC10pT2pco3atwcJg1hSqawh6LLrK0veIwOIffFmeAnwknSBlZu9RYlw6T();
               MioType0093.MioType0095 var25 = var5;
               float var10004 = var25.m$$lUvHCMHHylioryJ49hnh5sxdc1OLlCwRKfCNc7ZnlrGuuddeuW4i7CTnk4s9wO4RMsb4qYPCNFIrOU7uxOx4mfIbkun8Mhgzr();
               MioType0093.MioType0095 var26 = var5;
               boolean var32 = var26.m$$DLzXGQi8URExRm0Mj29vl6iI3y0iLub7zZOtpkp0YYyxCfptfWpLAYnbQMm1wWahbVsRIvwNlSGEephctAczdl4lwxqyGCnI3();
               float var31 = var10004;
               Color var30 = var10003;
               Color var29 = var10002;
               MatrixStack var28 = var34;
               MioType1226 var27 = var7;
               var27.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29, var30, var31, var32);
            }
         }
      }
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0093.MioType0095 var1) {
      Map var10000 = this.m$$maWc3GueMTeA74JiYjuMuyfZq5LughbkmHM85dCOroyl1URrfVEu7vpzYVN4bbzchq6Q9THMCiCwsSEHIb5uLS1JndsP7sy0B;
      ObjectLinkedOpenHashSet var4 = new ObjectLinkedOpenHashSet();
      MioType0093.MioType0095 var3 = var1;
      Map var2 = var10000;
      var2.put(var3, var4);
      MioType0093 var5 = this;
      List var8 = (List)var5.getRegistry();
      MioType0093.MioType0095 var7 = var1;
      List var6 = var8;
      return var6.add(var7);
   }

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0093.MioType0095 var1) {
      throw new UnsupportedOperationException();
   }

   // $VF: synthetic method
   @Override
   public boolean unregister(Object var1) {
      MioType0093.MioType0095 var3 = (MioType0093.MioType0095)var1;
      MioType0093 var2 = this;
      return var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
   }

   // $VF: synthetic method
   @Override
   public boolean register(Object var1) {
      MioType0093.MioType0095 var3 = (MioType0093.MioType0095)var1;
      MioType0093 var2 = this;
      return var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
   }

   private static NoSuchElementException a(NoSuchElementException var0) {
      return var0;
   }

   public static class MioType0094 {
      private final MioType1695 m$$2LbxwghwL3kzFZQWjxUSR1bcxSevyTPiuPDKd4T2zBo8LcIbEaOezuQlliVU5JMiGVT85yEibfG4MwysFcwqTFXcMag6ViYK9;
      private final MioContract0301 m$$yUgc7GiJJggoQlsoU5pqhJ5QSa7Vdk6bMRzMZ3p2xEOEU2G87iXKm8QS3HgOBffPprJzucFhu4g5Za2hN4XooAtHNSvFzfmwm;
      private final MioContract0301 m$$3Qk2NqccWCwh5Uu92ID0bLSknybZ8JN9ubDh5dnLTqFLZgXN06Q7L2e4S3YocLjAXsZ2MNGKxtKdjkAlMcH0BsRsUm1FA7DaB;
      private MioContract0301 m$$x6Jt7LTDzJ6LyLMINyXigSB2oVGyuZZMdc0uATU8veo4tIaN8vqca9HcvWFJZqC9bU1MzgT1T4Hl7vqbD2QtMZdIwsxAnlhjg = () -> {
         int var0 = 1065353216;
         float var1x = 1.0F;
         return var1x;
      };
      private MioContract0301 m$$ohwnGBaGq97eUZnhi2jAdoYYdipOuIrpT17cKE21RmFKrPPTXxNSd99wyLnkyspMW31gXnjYp6ndrTWRU6ZecfW4pMSbFi1fo = () -> {
         int var0 = 1065353216;
         float var1x = 1.0F;
         return var1x;
      };
      private MioContract0301 m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY = () -> {
         boolean var0 = true;
         return var0;
      };
      private MioContract0301 m$$iK3EV2QLHrOeQW9tvy3FXqGES2iE5qztFSLaw35XVi2bpgfxVAiyO1MEA5HnXXHk1qkSFN3qiCBfY90v3IYeDGYTNxbnM0XsN = () -> {
         boolean var0 = true;
         return var0;
      };
      private int m$$yWv0NA9uZncM3K8V3YwQdajdSx2hmymw7tepmUdAZRiEDkaUTO6HNg2IDAAYZbjuvH0D6yXcWGnaKEp2sDu0PP8u2bx2K4b1a = 1000;

      public MioType0094(MioType1695 var1, MioContract0301 var2, MioContract0301 var3) {
         this.m$$2LbxwghwL3kzFZQWjxUSR1bcxSevyTPiuPDKd4T2zBo8LcIbEaOezuQlliVU5JMiGVT85yEibfG4MwysFcwqTFXcMag6ViYK9 = var1;
         this.m$$yUgc7GiJJggoQlsoU5pqhJ5QSa7Vdk6bMRzMZ3p2xEOEU2G87iXKm8QS3HgOBffPprJzucFhu4g5Za2hN4XooAtHNSvFzfmwm = var2;
         this.m$$3Qk2NqccWCwh5Uu92ID0bLSknybZ8JN9ubDh5dnLTqFLZgXN06Q7L2e4S3YocLjAXsZ2MNGKxtKdjkAlMcH0BsRsUm1FA7DaB = var3;
      }

      public MioType0093.MioType0094 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract0301 var1) {
         this.m$$x6Jt7LTDzJ6LyLMINyXigSB2oVGyuZZMdc0uATU8veo4tIaN8vqca9HcvWFJZqC9bU1MzgT1T4Hl7vqbD2QtMZdIwsxAnlhjg = var1;
         return this;
      }

      public MioType0093.MioType0094 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioContract0301 var1) {
         this.m$$ohwnGBaGq97eUZnhi2jAdoYYdipOuIrpT17cKE21RmFKrPPTXxNSd99wyLnkyspMW31gXnjYp6ndrTWRU6ZecfW4pMSbFi1fo = var1;
         return this;
      }

      public MioType0093.MioType0094 m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioContract0301 var1) {
         this.m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY = var1;
         return this;
      }

      public MioType0093.MioType0094 m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioContract0301 var1) {
         this.m$$iK3EV2QLHrOeQW9tvy3FXqGES2iE5qztFSLaw35XVi2bpgfxVAiyO1MEA5HnXXHk1qkSFN3qiCBfY90v3IYeDGYTNxbnM0XsN = var1;
         return this;
      }

      public MioType0093.MioType0094 m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(int var1) {
         this.m$$yWv0NA9uZncM3K8V3YwQdajdSx2hmymw7tepmUdAZRiEDkaUTO6HNg2IDAAYZbjuvH0D6yXcWGnaKEp2sDu0PP8u2bx2K4b1a = var1;
         return this;
      }

      public MioType0093.MioType0095 m$$dnVuntGAml6RUBwoTloqFV0VUlB8DhzLPggwKgKMEH67Ly6iiqnz349vZynbLYX6TLXd3EBuWsgFJJQOcmE4XwuRllHWzEjjH() {
         return new MioType0093.MioType0095(
            this.m$$2LbxwghwL3kzFZQWjxUSR1bcxSevyTPiuPDKd4T2zBo8LcIbEaOezuQlliVU5JMiGVT85yEibfG4MwysFcwqTFXcMag6ViYK9,
            this.m$$yUgc7GiJJggoQlsoU5pqhJ5QSa7Vdk6bMRzMZ3p2xEOEU2G87iXKm8QS3HgOBffPprJzucFhu4g5Za2hN4XooAtHNSvFzfmwm,
            this.m$$3Qk2NqccWCwh5Uu92ID0bLSknybZ8JN9ubDh5dnLTqFLZgXN06Q7L2e4S3YocLjAXsZ2MNGKxtKdjkAlMcH0BsRsUm1FA7DaB,
            this.m$$x6Jt7LTDzJ6LyLMINyXigSB2oVGyuZZMdc0uATU8veo4tIaN8vqca9HcvWFJZqC9bU1MzgT1T4Hl7vqbD2QtMZdIwsxAnlhjg,
            this.m$$ohwnGBaGq97eUZnhi2jAdoYYdipOuIrpT17cKE21RmFKrPPTXxNSd99wyLnkyspMW31gXnjYp6ndrTWRU6ZecfW4pMSbFi1fo,
            this.m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY,
            this.m$$iK3EV2QLHrOeQW9tvy3FXqGES2iE5qztFSLaw35XVi2bpgfxVAiyO1MEA5HnXXHk1qkSFN3qiCBfY90v3IYeDGYTNxbnM0XsN,
            this.m$$yWv0NA9uZncM3K8V3YwQdajdSx2hmymw7tepmUdAZRiEDkaUTO6HNg2IDAAYZbjuvH0D6yXcWGnaKEp2sDu0PP8u2bx2K4b1a
         );
      }
   }

   public record MioType0095(
      MioType1695 a, MioContract0301 b, MioContract0301 c, MioContract0301 d, MioContract0301 e, MioContract0301 f, MioContract0301 g, int h
   ) {
      public Color m$$mCLcgQl9w3ezwAPhRKp6IQ0jT6l0E0m0CSwXkxMfkA8k19snZ2HVXFczjmlgYgumttQwHWrw2UdUQdqa3vuuzzchxqjF4gb2W() {
         MioContract0301 var1 = this.b;
         return (Color)var1.getValue();
      }

      public Color m$$GUIVcnrfe0iqpdwrCzgelXCSfm9QgWcEoBFJ0QZEC10pT2pco3atwcJg1hSqawh6LLrK0veIwOIffFmeAnwknSBlZu9RYlw6T() {
         MioContract0301 var1 = this.c;
         return (Color)var1.getValue();
      }

      public float m$$stMBZpjAqh1mORGsjA3KLCz5lZK41ZyZF65vsXsg9Q2bfMNvjjerLun6YPXj6PUVcBPRRLn3sjOQwDZyyGQsZk49i56fTcOuq() {
         MioContract0301 var1 = this.d;
         Float var2 = (Float)var1.getValue();
         return var2;
      }

      public float m$$lUvHCMHHylioryJ49hnh5sxdc1OLlCwRKfCNc7ZnlrGuuddeuW4i7CTnk4s9wO4RMsb4qYPCNFIrOU7uxOx4mfIbkun8Mhgzr() {
         MioContract0301 var1 = this.g;
         Boolean var2 = (Boolean)var1.getValue();
         float var10000;
         if (var2) {
            MioContract0301 var3 = this.e;
            Float var4 = (Float)var3.getValue();
            var10000 = var4 * this.h;
         } else {
            var10000 = 0.0F;
         }

         return var10000;
      }

      public boolean m$$dJtmMBYJ8bc8W8JNRqOmqUi59UeSpjhA8VmktXdHhLz2RITJ7qiNw9Gfxh9RO2SIv3TLltvS0Wr5XVb1phuKoQMUg8dIoGMTH() {
         MioContract0301 var1 = this.f;
         Boolean var2 = (Boolean)var1.getValue();
         return var2;
      }

      public boolean m$$DLzXGQi8URExRm0Mj29vl6iI3y0iLub7zZOtpkp0YYyxCfptfWpLAYnbQMm1wWahbVsRIvwNlSGEephctAczdl4lwxqyGCnI3() {
         MioContract0301 var1 = this.g;
         Boolean var2 = (Boolean)var1.getValue();
         return var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            MioType0093.MioType0095 var2 = (MioType0093.MioType0095)var1;
            return Objects.equals(this.a, var2.a);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         Object[] var1 = new Object[]{this.a};
         return Objects.hash(var1);
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
