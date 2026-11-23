package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public class MioType0143 extends MioType0618 implements MioContract0389 {
   private final List m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN = new ArrayList(3);
   public final MioType0557 m$$9xA76doMa71drYzSJ0Wqt8p3vu9uzpksyKQnMmNI8fSM5pxs9fe4wEmjpNgsDHcS2u8ZqJ10WZsMqZrgnUBsmdclezV0rXKuq = new MioType0557();
   public final MioType0557 m$$vQA5CbwWFbNGSR8VnWnknSixVoj7ucptfbZ7ah3JmyjQ9ahTQpJgdYPDdOIn4OP2jBn9CWRTC8y03aguFEQRoVZqrZH5R9V3d = new MioType0557();
   public final MioType0557 m$$sLc4Hw4Ps54oyBc44cIqg9yvySJcPKF4fpRyo7hoE9QAaf0rhpDMLYx57oOGbVk6wFzDWkRSyQMY1m66hpZz7kTZZ9gJH9w8T = new MioType0557();
   private boolean m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI;
   private boolean m$$Ok93cKJREstQOt2j2R5twZRw9s6abN3fGoSkevYWdXc5VZoIpODKXm3mtctbltZGQ5F5hBlhmZYwrwiIPssFQlVWmMv36NfDx;
   private boolean m$$7BFbfR8yhkKJjVbwYvl9P1ISkkCW4LkNh3okbIT99WvRaIBtocrSHEYgdLqZo5hT4jR3ggTFqzfw9YQ1EywgIKR28s48B248Y;
   private boolean m$$MR4GygXIFcKO4V5UacKgj6jB8RIjbE9vcZU26B9us3qq3zpyvZQiNk2ULHGLjhUl10R6YOyY8lTk7ML4HgQZAUWPpPiLdrcXG;
   private float[] m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX = new float[3];
   protected final MioType0150 m$$YAycc2lMZbQfAkJQg75d8U23CO1Cyn3ZQ4I4CJ7Ms50ri7Yv66495J1vk6A7Hdv6OjovZUPqH6A9XCrYgRR8aAJFMMY3sBoLk = new MioType0150(
      5.0F, true
   );
   protected final MioType0150 m$$XLWZtORLjcb1IMYVRNhjds6m5d7VYqn6a49CK0EXc8sz0FJKLKBiIgMQsfVUlH5lKLXrfSXrlEk6CSRhHvxrXgWLmCIletQxs = new MioType0150(
      5.0F, true
   );
   protected final MioType0150 m$$p2Mn87ZwwR3dX4hKWUEVKHVNyOLyP26oHavUQN8ZmUbKtHNPo4DWAM4sGhLdQISh8D7zHTCQFnEplhmu3koDmVxtjxUgVB4Pa = new MioType0150(
      5.0F, true
   );
   protected final MioType0150 m$$sBhF1lmquetXQv50EUYjLbiWQQnHMzriCH8zsnHRo5ppM1FdJz7LFmsIiTifY38cCbdw4LvwHkl1nfV0ei0gCtr6UWIBhJknr = new MioType0150(
      5.0F, true
   );
   private final MioType1557 m$$whsapzgFa7EeinRZQsFW3lyLkUkUIyCHuWFUoilQ8dwNoEctlzpKyBhFs4ZbF1whjBvJdtP7zUESbNUx4wAMwqpYOE32iQFtp = new MioType1557(4.0F, false);
   private final MioType1557 m$$j9ywBw3dEohxUySOI1fQUEidQwJdDlcxeVGz4qeoXtudlWcstmvRAFU4GSexSNBu2zBrQ1qQgGLPSh7bPfslFQYYOCZM1zCFt = new MioType1557(4.0F, true);
   private static int protectionSeed = -567769957;

   public MioType0143(MioType0051 var1, MioContract0389 var2, MioType0042 var3) {
      super(var1, var2, (MioType1595)var3);
      int var4 = (int)(
         this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci()
               + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
            + 6.5
            + this.m$$RqxOUyh3ud4vJJq7LZzRKNks8imxDcAOsNl48nFECranwTqePlB9GuDofYwJvh88DNkys8p2s4etk2dXWNYMSj9N7W76y67dg(-1899454140)
      );
      this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN.add(new MioType0143.MioType0144(var4, this));
      this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN.add(new MioType0143.MioType0146(var4, this));
      if (!((MioType1595)var3).m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(-1204609922)) {
         this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN.add(new MioType0143.MioType0145(this));
      }

      this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN.add(new MioType0143.MioType0147(this));
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
      if (this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()
         || !this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI) {
         this.m$$YAycc2lMZbQfAkJQg75d8U23CO1Cyn3ZQ4I4CJ7Ms50ri7Yv66495J1vk6A7Hdv6OjovZUPqH6A9XCrYgRR8aAJFMMY3sBoLk
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(0.0F, 329914885);
         this.m$$XLWZtORLjcb1IMYVRNhjds6m5d7VYqn6a49CK0EXc8sz0FJKLKBiIgMQsfVUlH5lKLXrfSXrlEk6CSRhHvxrXgWLmCIletQxs
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(0.0F, 329914885);
         this.m$$p2Mn87ZwwR3dX4hKWUEVKHVNyOLyP26oHavUQN8ZmUbKtHNPo4DWAM4sGhLdQISh8D7zHTCQFnEplhmu3koDmVxtjxUgVB4Pa
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(0.0F, 329914885);
         this.m$$sBhF1lmquetXQv50EUYjLbiWQQnHMzriCH8zsnHRo5ppM1FdJz7LFmsIiTifY38cCbdw4LvwHkl1nfV0ei0gCtr6UWIBhJknr
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(0.0F, 329914885);
      }

      if (!this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         int var6 = this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
               .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
            - 1;
         if (this.m$$aULPPDDrJcA4hdWuaVQ5lP3Tlh3pmbQ5bFZMABFU7jq0Gq5m1oqhVBCDJ9k5fJMgurE9Fdbf89mHPBqw5kE0EnhdWEl9SwUYI
            && this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI) {
            MioType0380.m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ = MioEnum0743.STANDARD;
         }

         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getName(),
            () -> MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var1,
                  this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getName(),
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 4,
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                     + this.m$$GxhN2UcrRR25FWhZq9RwOs9hgXtEZkff5inwkVG34wg4xEmTiuJ0iFQHd0SMKDYtCh59AYjlpW3YVKraUZSiro79TGveMXH6G()
                     - this.m$$ePQGDZYgyd1c0UCswXv9a8k4oZr4Y5DyelkxDCMnd3ADu9el4lgksBvjsmw9BsoYI67FbXF8ujMvXxcKVeoeRlwfGnPs5s3uv()
                     + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
                  (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                     .m$$TsD0LOyYabeNz90fys330RDlNQGWMu1CGu2jg76YIHHFEpo2LqNPzN5st2zQdTbzC4la4nnpyWu6N4AvAy9U90FrOMEhh8zJa
                     .getValue()
               )
         );
         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1,
            this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417)
               + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               - 12.5F,
            this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + 1.0F,
            this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417)
               + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               - 3.5F,
            this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + 10.0F,
            (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
               .m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut
               .getValue()
         );
         if (!this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.m$$yRAkuKtAstSgAXfNHKqsxPgKB6kXtzp1HyPM5YmcfIzddfRqnp1p2nTSUQruhi6zhalyNdVQnhyz149jHkIkpNLGZQ8T8e1i0
            )
          {
            this.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var1, -932411346);
         }

         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1,
            this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417)
               + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               - 12.0F,
            this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + 1.5F,
            this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417)
               + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               - 4.0F,
            this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + 9.5F,
            (Color)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()
         );
         if (this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI) {
            int var7 = ((Color)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()).getAlpha();
            int var8 = this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci();
            if (this.m$$Ok93cKJREstQOt2j2R5twZRw9s6abN3fGoSkevYWdXc5VZoIpODKXm3mtctbltZGQ5F5hBlhmZYwrwiIPssFQlVWmMv36NfDx) {
               MioType0380.m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ = MioEnum0743.POINTER;
               this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[1] = (float)MathHelper.clamp(
                  (var2 - this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) - 5.0)
                     / (var6 - 8),
                  0.0,
                  1.0
               );
               this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[2] = 1.0F
                  - (float)MathHelper.clamp(
                     (var4 - this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) - var8 - 3.0)
                        / (var6 - 8),
                     0.0,
                     1.0
                  );
            } else if (this.m$$7BFbfR8yhkKJjVbwYvl9P1ISkkCW4LkNh3okbIT99WvRaIBtocrSHEYgdLqZo5hT4jR3ggTFqzfw9YQ1EywgIKR28s48B248Y) {
               MioType0380.m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ = MioEnum0743.POINTER;
               float var9 = (float)Math.min(
                  Math.max(this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417), var2 - 1.0),
                  this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + (var6 - 4)
               );
               this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[0] = Math.min(
                  (var9 - this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417)) / (var6 - 4),
                  1.0F
               );
            } else if (this.m$$MR4GygXIFcKO4V5UacKgj6jB8RIjbE9vcZU26B9us3qq3zpyvZQiNk2ULHGLjhUl10R6YOyY8lTk7ML4HgQZAUWPpPiLdrcXG
               && !this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.m$$yRAkuKtAstSgAXfNHKqsxPgKB6kXtzp1HyPM5YmcfIzddfRqnp1p2nTSUQruhi6zhalyNdVQnhyz149jHkIkpNLGZQ8T8e1i0
               )
             {
               MioType0380.m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ = MioEnum0743.POINTER;
               float var22 = (float)Math.min(
                  Math.max(this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417), var2 - 3.0),
                  this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + (var6 - 4)
               );
               var7 = (int)(
                  Math.min(
                        1.0F
                           - (var22 - this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417))
                              / (var6 - 4),
                        1.0F
                     )
                     * 255.0F
               );
            }

            int var23 = Color.HSBtoRGB(this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[0], 1.0F, 1.0F);
            float var10 = (var23 >> 16 & 0xFF) / 255.0F;
            float var11 = (var23 >> 8 & 0xFF) / 255.0F;
            float var12 = (var23 & 0xFF) / 255.0F;
            int var13 = this.m$$Ok93cKJREstQOt2j2R5twZRw9s6abN3fGoSkevYWdXc5VZoIpODKXm3mtctbltZGQ5F5hBlhmZYwrwiIPssFQlVWmMv36NfDx
               ? -1
               : ((Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                     .m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut
                     .getValue())
                  .hashCode();
            MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1.peek().getPositionMatrix(),
               this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + 2.5F,
               this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + var8 + 0.5F,
               var6 - 3,
               var6 - 3,
               var13,
               var13,
               var13,
               var13
            );
            MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1.peek().getPositionMatrix(),
               this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + 3.0F,
               this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + var8 + 1.0F,
               var6 - 4,
               var6 - 4,
               -1,
               var23,
               -16777216,
               -16777216
            );
            MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1.peek().getPositionMatrix(),
               this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + 2.5F,
               this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + var6 + var8 - 0.5F,
               var6 - 3,
               7.0F,
               this.m$$7BFbfR8yhkKJjVbwYvl9P1ISkkCW4LkNh3okbIT99WvRaIBtocrSHEYgdLqZo5hT4jR3ggTFqzfw9YQ1EywgIKR28s48B248Y
                  ? -1
                  : this.m$$rOR4xRAXj4JzPFlPg7gzBwLLirGzVRh5t17HQOApepZicMa65e3MxHYQrRlzygaF1AbZtCy67eAetP7jFeWpFW6jAFT46L6SP(1665951158).hashCode(),
               this.m$$7BFbfR8yhkKJjVbwYvl9P1ISkkCW4LkNh3okbIT99WvRaIBtocrSHEYgdLqZo5hT4jR3ggTFqzfw9YQ1EywgIKR28s48B248Y
                  ? -1
                  : this.m$$rOR4xRAXj4JzPFlPg7gzBwLLirGzVRh5t17HQOApepZicMa65e3MxHYQrRlzygaF1AbZtCy67eAetP7jFeWpFW6jAFT46L6SP(1665951158).hashCode()
            );
            MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1.peek().getPositionMatrix(),
               this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + 3.0F,
               this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + var6 + var8,
               var6 - 4,
               6.0F,
               -65536,
               -256,
               -16711936,
               -16711681,
               -16776961,
               -65281,
               -65536
            );
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               this.m$$p2Mn87ZwwR3dX4hKWUEVKHVNyOLyP26oHavUQN8ZmUbKtHNPo4DWAM4sGhLdQISh8D7zHTCQFnEplhmu3koDmVxtjxUgVB4Pa,
               this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[0] * (var6 - 2)
            );
            float var14 = MathHelper.clamp(
               this.m$$p2Mn87ZwwR3dX4hKWUEVKHVNyOLyP26oHavUQN8ZmUbKtHNPo4DWAM4sGhLdQISh8D7zHTCQFnEplhmu3koDmVxtjxUgVB4Pa
                  .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(),
               3.0F,
               var6 - 3
            );
            MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               var1,
               (int)(this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + var14) - 0.5F,
               (int)(this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + var6 + var8)
                  - 0.5F,
               (int)(this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + var14 + 2.0F)
                  + 0.5F,
               (int)(this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + var6 + var8 + 6.5F),
               this.m$$Ok93cKJREstQOt2j2R5twZRw9s6abN3fGoSkevYWdXc5VZoIpODKXm3mtctbltZGQ5F5hBlhmZYwrwiIPssFQlVWmMv36NfDx
                  ? -1
                  : this.m$$rOR4xRAXj4JzPFlPg7gzBwLLirGzVRh5t17HQOApepZicMa65e3MxHYQrRlzygaF1AbZtCy67eAetP7jFeWpFW6jAFT46L6SP(1665951158).hashCode()
            );
            MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               var1,
               (int)(this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + var14),
               (int)(this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + var6 + var8),
               (int)(this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + var14 + 2.0F),
               (int)(this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + var6 + var8 + 6.5F),
               -1
            );
            if (!this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.m$$yRAkuKtAstSgAXfNHKqsxPgKB6kXtzp1HyPM5YmcfIzddfRqnp1p2nTSUQruhi6zhalyNdVQnhyz149jHkIkpNLGZQ8T8e1i0
               )
             {
               MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var1.peek().getPositionMatrix(),
                  this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + 2.5F,
                  (int)this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + var6 + var8
                     + 7.5F,
                  var6 - 3,
                  7.0F,
                  this.m$$MR4GygXIFcKO4V5UacKgj6jB8RIjbE9vcZU26B9us3qq3zpyvZQiNk2ULHGLjhUl10R6YOyY8lTk7ML4HgQZAUWPpPiLdrcXG
                     ? -1
                     : this.m$$rOR4xRAXj4JzPFlPg7gzBwLLirGzVRh5t17HQOApepZicMa65e3MxHYQrRlzygaF1AbZtCy67eAetP7jFeWpFW6jAFT46L6SP(1665951158).hashCode(),
                  this.m$$MR4GygXIFcKO4V5UacKgj6jB8RIjbE9vcZU26B9us3qq3zpyvZQiNk2ULHGLjhUl10R6YOyY8lTk7ML4HgQZAUWPpPiLdrcXG
                     ? -1
                     : this.m$$rOR4xRAXj4JzPFlPg7gzBwLLirGzVRh5t17HQOApepZicMa65e3MxHYQrRlzygaF1AbZtCy67eAetP7jFeWpFW6jAFT46L6SP(1665951158).hashCode()
               );
               this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var1,
                  (int)this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + 3,
                  (int)this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + var6 + var8 + 8,
                  var6 - 4,
                  6,
                  var10,
                  var11,
                  var12,
                  var7 / 255.0F
               );
            }

            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               this.m$$YAycc2lMZbQfAkJQg75d8U23CO1Cyn3ZQ4I4CJ7Ms50ri7Yv66495J1vk6A7Hdv6OjovZUPqH6A9XCrYgRR8aAJFMMY3sBoLk,
               MathHelper.clamp(this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[1], 0.0F, 1.0F)
                  * (var6 - 8)
            );
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               this.m$$XLWZtORLjcb1IMYVRNhjds6m5d7VYqn6a49CK0EXc8sz0FJKLKBiIgMQsfVUlH5lKLXrfSXrlEk6CSRhHvxrXgWLmCIletQxs,
               (
                     1.0F
                        - MathHelper.clamp(
                           this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[2], 0.0F, 1.0F
                        )
                  )
                  * (var6 - 8)
            );
            float var15 = this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417)
               + 5.0F
               + this.m$$YAycc2lMZbQfAkJQg75d8U23CO1Cyn3ZQ4I4CJ7Ms50ri7Yv66495J1vk6A7Hdv6OjovZUPqH6A9XCrYgRR8aAJFMMY3sBoLk
                  .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
            float var16 = this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347)
               + var8
               + 3.0F
               + this.m$$XLWZtORLjcb1IMYVRNhjds6m5d7VYqn6a49CK0EXc8sz0FJKLKBiIgMQsfVUlH5lKLXrfSXrlEk6CSRhHvxrXgWLmCIletQxs
                  .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
            this.m$$j9ywBw3dEohxUySOI1fQUEidQwJdDlcxeVGz4qeoXtudlWcstmvRAFU4GSexSNBu2zBrQ1qQgGLPSh7bPfslFQYYOCZM1zCFt
               .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(
                  this.m$$Ok93cKJREstQOt2j2R5twZRw9s6abN3fGoSkevYWdXc5VZoIpODKXm3mtctbltZGQ5F5hBlhmZYwrwiIPssFQlVWmMv36NfDx, 612736200
               );
            float var17 = 2.0F
               * (
                  1.0F
                     * this.m$$j9ywBw3dEohxUySOI1fQUEidQwJdDlcxeVGz4qeoXtudlWcstmvRAFU4GSexSNBu2zBrQ1qQgGLPSh7bPfslFQYYOCZM1zCFt
                        .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2()
               );
            Color var18 = Color.getHSBColor(
               this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[0],
               this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[1],
               this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[2]
            );
            float var19 = 1.0F - (float)(0.2126 * (var18.getRed() / 255.0F) + 0.7152 * (var18.getGreen() / 255.0F) + 0.0722 * (var18.getBlue() / 255.0F));
            this.m$$whsapzgFa7EeinRZQsFW3lyLkUkUIyCHuWFUoilQ8dwNoEctlzpKyBhFs4ZbF1whjBvJdtP7zUESbNUx4wAMwqpYOE32iQFtp
               .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var19 > 0.5F, 612736200);
            float var20 = this.m$$whsapzgFa7EeinRZQsFW3lyLkUkUIyCHuWFUoilQ8dwNoEctlzpKyBhFs4ZbF1whjBvJdtP7zUESbNUx4wAMwqpYOE32iQFtp
               .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
            int var21 = this.m$$rOR4xRAXj4JzPFlPg7gzBwLLirGzVRh5t17HQOApepZicMa65e3MxHYQrRlzygaF1AbZtCy67eAetP7jFeWpFW6jAFT46L6SP(1665951158).hashCode();
            if (this.m$$Ok93cKJREstQOt2j2R5twZRw9s6abN3fGoSkevYWdXc5VZoIpODKXm3mtctbltZGQ5F5hBlhmZYwrwiIPssFQlVWmMv36NfDx) {
               var21 = new Color(var20, var20, var20, 1.0F).hashCode();
            }

            MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               var1, var15 - 1.5F - var17, var16 - 1.5F - var17, var15 + 1.5F + var17, var16 + 1.5F + var17, var21
            );
            MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
               var1,
               var15 - 1.0F - var17,
               var16 - 1.0F - var17,
               var15 + 1.0F + var17,
               var16 + 1.0F + var17,
               this.m$$Ok93cKJREstQOt2j2R5twZRw9s6abN3fGoSkevYWdXc5VZoIpODKXm3mtctbltZGQ5F5hBlhmZYwrwiIPssFQlVWmMv36NfDx ? var18 : var18.darker()
            );
            this.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var2, var4, 53758738);
            this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN
               .forEach(((java.util.function.Consumer<me.mioclient.MioContract0271>) (var5 -> var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4))));
            this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
               .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                  MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                     new Color(
                        Color.HSBtoRGB(
                           this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[0],
                           this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[1],
                           this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[2]
                        )
                     ),
                     MathHelper.clamp(var7, 0, 255)
                  )
               );
            if (((MioType1595)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP)
               .m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(-1526660875)) {
               this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[0] = Color.RGBtoHSB(
                  ((Color)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()).getRed(),
                  ((Color)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()).getGreen(),
                  ((Color)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()).getBlue(),
                  null
               )[0];
            }
         }
      }
   }

   private void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(double var1, double var3, int var5) {
      int var6 = (int)(
         this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci()
               + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               + (
                  ((-585314216 - (((protectionSeed ^ var5) & 0xFF) << 2) ^ var5) - (((protectionSeed ^ var5) & 0xFF) << 1) ^ protectionSeed)
                     - ((protectionSeed ^ var5) & 0xFF)
               )
            + this.m$$RqxOUyh3ud4vJJq7LZzRKNks8imxDcAOsNl48nFECranwTqePlB9GuDofYwJvh88DNkys8p2s4etk2dXWNYMSj9N7W76y67dg(
               ((-1693587589 + var5 >>> 5 | -1693587589 + var5 << 27) ^ var5 >>> 8) - protectionSeed
            )
      );
      float var7 = Float.intBitsToFloat((int)(1057174603L ^ var5 >>> 8));

      for (MioContract0271 var9 : ((java.util.List<me.mioclient.MioContract0271>) (java.util.List) (this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN))) {
         var9.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var1, var3);
         var9.m$$xbuZusGWRu8ZIWlpUMHf2GgyUiMsGm6QRONpsdrHWG8l9S8gHpHIDEQbjesZMaIsAstava00bQ4dvGLq8aH0KqeExTNrsLyq8(var6);
         if (!(var9 instanceof MioType0760)) {
            var6 += (int)(var9.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() + var7);
            var9.m$$xbuZusGWRu8ZIWlpUMHf2GgyUiMsGm6QRONpsdrHWG8l9S8gHpHIDEQbjesZMaIsAstava00bQ4dvGLq8aH0KqeExTNrsLyq8(var6);
         }
      }
   }

   private void m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(MatrixStack var1, int var2) {
      for (int var3 = 0;
         var3
            < ((373559414 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var2) & 0xFF);
         var3++
      ) {
         int var4 = (int)(
               this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(
                     (519538161 ^ var2 >>> 4) - -2023887472 ^ protectionSeed & var2
                  )
                  + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                     .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                  - Float.intBitsToFloat(
                     ((1459884170 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
                        - ((protectionSeed ^ var2) & 0xFF)
                  )
            )
            + var3
               % (1312178051 - (567769956 | var2) ^ var2 >>> 1)
               * (
                  Integer.reverse(
                        ((Integer.reverseBytes(-188635060) ^ var2 - 37) + 43 << 16 | (Integer.reverseBytes(-188635060) ^ var2 - 37) + 43 >>> 16) ^ -567769916
                     )
                     - 37
               );
         int var5 = (int)(
               this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(
                     ((-523708519 + (protectionSeed ^ var2) ^ 30) >>> 10 | (-523708519 + (protectionSeed ^ var2) ^ 30) << 22) - (var2 << 12) ^ 14218
                  )
                  + Float.intBitsToFloat((int)(1061710984L ^ var2 >>> 8))
            )
            + (var3 > 1 ? (1016600954 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2) : 0);
         MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1,
            var4,
            var5
               + Float.intBitsToFloat(
                  (
                        (((851670057 ^ protectionSeed + var2) >>> 7 | (851670057 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                           | (((851670057 ^ protectionSeed + var2) >>> 7 | (851670057 ^ protectionSeed + var2) << 25) ^ var2) << 29
                     )
                     ^ protectionSeed
               ),
            var4 + (((1570922793 + var2 >>> 15 | 1570922793 + var2 << 17) ^ var2 >>> 4) - protectionSeed),
            var5 + Float.intBitsToFloat(((95451701 + var2 >>> 5 | 95451701 + var2 << 27) ^ var2 >>> 8) - protectionSeed),
            var3 != 0 && var3 != (1269792473 + (~var2 & protectionSeed) ^ var2 >>> 3) - 2023887468
               ? Integer.reverse(
                     ((Integer.reverseBytes(-1453238353) ^ var2 - 37) + 43 << 16 | (Integer.reverseBytes(-1453238353) ^ var2 - 37) + 43 >>> 16) ^ -567769916
                  )
                  - 37
               : -1
         );
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, int var2, int var3, int var4, int var5, float var6, float var7, float var8, float var9
   ) {
      boolean var10 = true;
      int var11 = var5 / 2;

      for (int var12 = -var11; var12 < var4; var12 += var11) {
         if (!var10) {
            MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               var1, var2 + var12, var3, var2 + var12 + var11, var3 + var5, -1
            );
            MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               var1, var2 + var12, var3 + var11, var2 + var12 + var11, var3 + var5, -7303024
            );
            if (var12 < var4 - var11) {
               int var13 = var2 + var12 + var11;
               int var14 = Math.min(var2 + var4, var2 + var12 + var11 * 2);
               MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                  var1, var13, var3, var14, var3 + var5, -7303024
               );
               MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                  var1, var13, var3 + var11, var14, var3 + var5, -1
               );
            }
         }

         var10 = !var10;
      }

      MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1.peek().getPositionMatrix(), var2, var3, var4, var5, new Color(var6, var7, var8, 1.0F).hashCode(), 0
      );
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         this.m$$sBhF1lmquetXQv50EUYjLbiWQQnHMzriCH8zsnHRo5ppM1FdJz7LFmsIiTifY38cCbdw4LvwHkl1nfV0ei0gCtr6UWIBhJknr, var4 - (var4 - 2) * var9
      );
      float var15 = var2
         + this.m$$sBhF1lmquetXQv50EUYjLbiWQQnHMzriCH8zsnHRo5ppM1FdJz7LFmsIiTifY38cCbdw4LvwHkl1nfV0ei0gCtr6UWIBhJknr
            .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2()
         - 1.0F;
      MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
         var1,
         var15 - 1.5F,
         var3 - 0.5F,
         var15 + 1.5F,
         var3 + var5 + 0.5F,
         this.m$$MR4GygXIFcKO4V5UacKgj6jB8RIjbE9vcZU26B9us3qq3zpyvZQiNk2ULHGLjhUl10R6YOyY8lTk7ML4HgQZAUWPpPiLdrcXG
            ? Color.white
            : this.m$$rOR4xRAXj4JzPFlPg7gzBwLLirGzVRh5t17HQOApepZicMa65e3MxHYQrRlzygaF1AbZtCy67eAetP7jFeWpFW6jAFT46L6SP(1665951158)
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var15 - 1.0F, var3, var15 + 1.0F, var3 + var5, -1
      );
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      if (!this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         int var6 = this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci();
         if (this.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var1, var3) && var5 == 1) {
            this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI = !this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI;
         }

         if (this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI) {
            this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN
               .forEach(((java.util.function.Consumer<me.mioclient.MioContract0271>) (var5x -> var5x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5))));
         }

         if (this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI && var5 == 0) {
            if (var1 > this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + 2.0F
               && var1
                  < this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417)
                     + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     - 2.0F
               && var3 > this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347) + var6
               && var3
                  < this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347)
                     + var6
                     + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     - 2.0F) {
               this.m$$Ok93cKJREstQOt2j2R5twZRw9s6abN3fGoSkevYWdXc5VZoIpODKXm3mtctbltZGQ5F5hBlhmZYwrwiIPssFQlVWmMv36NfDx = true;
            }

            if (var1 > this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + 2.0F
               && var1
                  < this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417)
                     + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     - 2.0F
               && var3
                  > this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347)
                     + var6
                     + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               && var3
                  < this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347)
                     + var6
                     + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     + 6.0F) {
               this.m$$7BFbfR8yhkKJjVbwYvl9P1ISkkCW4LkNh3okbIT99WvRaIBtocrSHEYgdLqZo5hT4jR3ggTFqzfw9YQ1EywgIKR28s48B248Y = true;
            }

            if (var1 > this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417) + 2.0F
               && var1
                  < this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(1127997417)
                     + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     - 2.0F
               && var3
                  > this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347)
                     + var6
                     + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     + 8.0F
               && var3
                  < this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(1270535347)
                     + var6
                     + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     + 14.0F
               && !this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.m$$yRAkuKtAstSgAXfNHKqsxPgKB6kXtzp1HyPM5YmcfIzddfRqnp1p2nTSUQruhi6zhalyNdVQnhyz149jHkIkpNLGZQ8T8e1i0
               )
             {
               this.m$$MR4GygXIFcKO4V5UacKgj6jB8RIjbE9vcZU26B9us3qq3zpyvZQiNk2ULHGLjhUl10R6YOyY8lTk7ML4HgQZAUWPpPiLdrcXG = true;
            }

            super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
         }
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(double var1, double var3, int var5) {
      if (!this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN
            .forEach(((java.util.function.Consumer<me.mioclient.MioContract0271>) (var5x -> var5x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1, var3, var5))));
         super.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1, var3, var5);
         this.m$$Ok93cKJREstQOt2j2R5twZRw9s6abN3fGoSkevYWdXc5VZoIpODKXm3mtctbltZGQ5F5hBlhmZYwrwiIPssFQlVWmMv36NfDx = this.m$$7BFbfR8yhkKJjVbwYvl9P1ISkkCW4LkNh3okbIT99WvRaIBtocrSHEYgdLqZo5hT4jR3ggTFqzfw9YQ1EywgIKR28s48B248Y = this.m$$MR4GygXIFcKO4V5UacKgj6jB8RIjbE9vcZU26B9us3qq3zpyvZQiNk2ULHGLjhUl10R6YOyY8lTk7ML4HgQZAUWPpPiLdrcXG = false;
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(char var1) {
      if (!this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN
            .forEach(((java.util.function.Consumer<me.mioclient.MioContract0271>) (var1x -> var1x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1))));
         super.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1);
      }
   }

   @Override
   public void m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(int var1) {
      if (!this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN
            .forEach(((java.util.function.Consumer<me.mioclient.MioContract0271>) (var1x -> var1x.m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(var1))));
         super.m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(var1);
      }
   }

   @Override
   public int m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() {
      if (this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI
         && !this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         int var1 = (int)(
            this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               + 7.0F
               + this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci() * 2
               + this.m$$RqxOUyh3ud4vJJq7LZzRKNks8imxDcAOsNl48nFECranwTqePlB9GuDofYwJvh88DNkys8p2s4etk2dXWNYMSj9N7W76y67dg(-1899454140)
         );
         if (this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN.size() > 2) {
            var1 = (int)(
               var1
                  + (
                     this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci()
                           * (this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN.size() - 2)
                        + 0.5F
                  )
            );
         }

         return var1;
      } else {
         return super.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
      }
   }

   @Override
   public void init() {
      this.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(
         (Color)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue(), 896473868
      );
      this.m$$ZsmaS82EH62ahIMfsSVBUIXEuhmyX7LROWDLE7NWjFGj9hBqPLNtFz391SxnTSt8DeLeNHPM9zZOcKl6ucda7bjLRsefMGjGN.forEach(((java.util.function.Consumer<me.mioclient.MioContract0271>) (MioContract0271::init)));
   }

   @Override
   public boolean isClosed() {
      return this.m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo.isClosed()
         || !this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI;
   }

   public boolean m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(double var1, double var3) {
      return var1 > this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
         && var1
            < this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
               + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
         && var3
            > this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
               + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
         && var3
            < this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
               + this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci()
               + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx;
   }

   private float m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(int var1) {
      return this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
         .getX(((1585875590 + var1 >>> 5 | 1585875590 + var1 << 27) ^ var1 >>> 8) - protectionSeed);
   }

   private float m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(int var1) {
      return this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
            .getY(
               Integer.reverseBytes(
                     ((-1846802837 + (protectionSeed - var1) >>> 6 | -1846802837 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1
                  )
                  ^ protectionSeed
            )
         + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx;
   }

   private Color m$$rOR4xRAXj4JzPFlPg7gzBwLLirGzVRh5t17HQOApepZicMa65e3MxHYQrRlzygaF1AbZtCy67eAetP7jFeWpFW6jAFT46L6SP(int var1) {
      return MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
            .m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut
            .getValue(),
         Float.intBitsToFloat((((1786095357 ^ var1 + 7) + 17 >>> 17 | (1786095357 ^ var1 + 7) + 17 << 15) ^ protectionSeed) - 7)
      );
   }

   private float m$$RqxOUyh3ud4vJJq7LZzRKNks8imxDcAOsNl48nFECranwTqePlB9GuDofYwJvh88DNkys8p2s4etk2dXWNYMSj9N7W76y67dg(int var1) {
      return this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.m$$yRAkuKtAstSgAXfNHKqsxPgKB6kXtzp1HyPM5YmcfIzddfRqnp1p2nTSUQruhi6zhalyNdVQnhyz149jHkIkpNLGZQ8T8e1i0
         ? Float.intBitsToFloat(
            ((-2010574833 + (protectionSeed ^ var1) ^ 16) >>> 10 | (-2010574833 + (protectionSeed ^ var1) ^ 16) << 22) - (var1 << 15) ^ 1863598669
         )
         : Float.intBitsToFloat((2124434366 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1));
   }

   @Override
   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3) {
      return super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3)
         || this.m$$7BFbfR8yhkKJjVbwYvl9P1ISkkCW4LkNh3okbIT99WvRaIBtocrSHEYgdLqZo5hT4jR3ggTFqzfw9YQ1EywgIKR28s48B248Y
         || this.m$$Ok93cKJREstQOt2j2R5twZRw9s6abN3fGoSkevYWdXc5VZoIpODKXm3mtctbltZGQ5F5hBlhmZYwrwiIPssFQlVWmMv36NfDx
         || this.m$$MR4GygXIFcKO4V5UacKgj6jB8RIjbE9vcZU26B9us3qq3zpyvZQiNk2ULHGLjhUl10R6YOyY8lTk7ML4HgQZAUWPpPiLdrcXG;
   }

   private void m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(Color var1, int var2) {
      float[] var3 = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[0] = var3[0];
      this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[1] = var3[1];
      this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[(-23118020 ^ protectionSeed & var2)
            - (protectionSeed ^ var2)
         ^ (protectionSeed | var2)] = var3[(-1464243828 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2)];
   }

   private Color m$$X6iwqWWXn3cL1ZQ2xkZ3YH2V4YW0DpHOl4jnwWGRvrfVlHuHVB9N4iVuBV0JO4lgqGo2Zs3fxO2s3uxgy4LqlHrOkWFh1nLdM(int var1) {
      return MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         Color.getHSBColor(
            this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[0],
            this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[1],
            this.m$$OMCbg6LozKuhNMcugnVY8dTQfgHcHWrdHXrV1wP6FJClpasOPksETFqkf4wuupjH80HolXPvIIlrLpjpsgV6SbOzLkpmDEIYX[(
                  -702972625 + (~var1 & protectionSeed) ^ var1 >>> 3
               )
               - 2023887468]
         ),
         ((Color)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()).getAlpha()
      );
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0150 var1, float var2) {
      var1.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var2);
   }

   // $VF: synthetic method
   static MioType0042 m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0143 var0, int var1) {
      return var0.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP;
   }

   // $VF: synthetic method
   static MioType0051 m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType0143 var0, int var1) {
      return var0.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc;
   }

   // $VF: synthetic method
   static MioType0042 m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(MioType0143 var0, int var1) {
      return var0.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP;
   }

   private static class MioType0144 extends MioType0760 {
      public MioType0144(int var1, MioType0143 var2) {
         super(
            var1,
            var2,
            "Copy",
            () -> {
               m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.keyboard
                  .setClipboard(
                     MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                        var2.m$$X6iwqWWXn3cL1ZQ2xkZ3YH2V4YW0DpHOl4jnwWGRvrfVlHuHVB9N4iVuBV0JO4lgqGo2Zs3fxO2s3uxgy4LqlHrOkWFh1nLdM(1155308171), true
                     )
                  );
               var2.m$$sLc4Hw4Ps54oyBc44cIqg9yvySJcPKF4fpRyo7hoE9QAaf0rhpDMLYx57oOGbVk6wFzDWkRSyQMY1m66hpZz7kTZZ9gJH9w8T.reset(-1036018400);
            }
         );
      }

      @Override
      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MatrixStack var1, double var2, double var4
      ) {
         if (!this.m$$OyMeqh0Wi42B51VYiDC1Etn0zIhlFgkNe7kD1NbWUoo1BUIqWIeEP02f3vXDmtz9iWke8Ki5hqCHKFWwXZgqEffo6RyQwZ803
            .m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
            MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
               var1,
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 2,
               (int)(
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                        + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
                     + this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
               ),
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
                  + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     / 2.0F
                  - 0.5F,
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                     + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
                  + this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
                  + this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                  - 0.5F,
               (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                  .m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut
                  .getValue()
            );
            super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
         }
      }

      @Override
      public float m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd() {
         return this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               / 4.0F
            - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(this.getName())
               / 2.0F;
      }

      @Override
      public float m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK() {
         return 0.0F;
      }

      @Override
      public String getName() {
         return !this.m$$OyMeqh0Wi42B51VYiDC1Etn0zIhlFgkNe7kD1NbWUoo1BUIqWIeEP02f3vXDmtz9iWke8Ki5hqCHKFWwXZgqEffo6RyQwZ803
               .m$$sLc4Hw4Ps54oyBc44cIqg9yvySJcPKF4fpRyo7hoE9QAaf0rhpDMLYx57oOGbVk6wFzDWkRSyQMY1m66hpZz7kTZZ9gJH9w8T
               .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(1000L, -1642444778)
            ? "Copied"
            : super.getName();
      }
   }

   private static class MioType0145 extends MioType1426 {
      public MioType0145(MioType0143 var1) {
         super(
            var1.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc,
            var1,
            new MioType1316(
               "",
               ((MioType1595)var1.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP)
                  .m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(532932449)
            )
         );
         this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               () -> ((MioType1595)MioType0143.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                     var1, -1981577836
                  ))
                  .m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
                     (Boolean)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()
                  )
            );
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1256.PADDING_SHIFT);
      }

      @Override
      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MatrixStack var1, double var2, double var4
      ) {
         super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
         String var6 = "Sync";
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            var6,
            () -> MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var1,
                  var6,
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
                     + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                           .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                        * 0.5F
                     - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                           .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var6)
                        * 0.5F,
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                     + this.m$$GxhN2UcrRR25FWhZq9RwOs9hgXtEZkff5inwkVG34wg4xEmTiuJ0iFQHd0SMKDYtCh59AYjlpW3YVKraUZSiro79TGveMXH6G()
                     - this.m$$ePQGDZYgyd1c0UCswXv9a8k4oZr4Y5DyelkxDCMnd3ADu9el4lgksBvjsmw9BsoYI67FbXF8ujMvXxcKVeoeRlwfGnPs5s3uv()
                     + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
                  (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                     .m$$TsD0LOyYabeNz90fys330RDlNQGWMu1CGu2jg76YIHHFEpo2LqNPzN5st2zQdTbzC4la4nnpyWu6N4AvAy9U90FrOMEhh8zJa
                     .getValue()
               )
         );
      }

      @Override
      public void init() {
         MioType0143 var1 = (MioType0143)this.m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo;
         MioType1595 var2 = (MioType1595)var1.m$$fQoBlk1VyTVhysaKppCw9OUdq8LzQZFXyDAbCQor50RgbjP4LQ5o4lEqg7NidJOW5jSWoxcoC8nrLWEsGYAWUutYASdqLbPew();
         this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
            .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
               var2.m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(532932449)
            );
      }
   }

   private static class MioType0146 extends MioType0760 {
      public MioType0146(int var1, MioType0143 var2) {
         super(
            var1,
            var2,
            "Paste",
            () -> {
               try {
                  Color var1x = MioType1030.m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(
                     m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.keyboard.getClipboard().trim()
                  );
                  var2.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var1x, 896473868);
                  var2.m$$fQoBlk1VyTVhysaKppCw9OUdq8LzQZFXyDAbCQor50RgbjP4LQ5o4lEqg7NidJOW5jSWoxcoC8nrLWEsGYAWUutYASdqLbPew()
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var1x);
               } catch (Exception var2x) {
                  var2.m$$9xA76doMa71drYzSJ0Wqt8p3vu9uzpksyKQnMmNI8fSM5pxs9fe4wEmjpNgsDHcS2u8ZqJ10WZsMqZrgnUBsmdclezV0rXKuq.reset(-1036018400);
                  return;
               }

               var2.m$$vQA5CbwWFbNGSR8VnWnknSixVoj7ucptfbZ7ah3JmyjQ9ahTQpJgdYPDdOIn4OP2jBn9CWRTC8y03aguFEQRoVZqrZH5R9V3d.reset(-1036018400);
            }
         );
      }

      @Override
      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MatrixStack var1, double var2, double var4
      ) {
         if (!this.m$$OyMeqh0Wi42B51VYiDC1Etn0zIhlFgkNe7kD1NbWUoo1BUIqWIeEP02f3vXDmtz9iWke8Ki5hqCHKFWwXZgqEffo6RyQwZ803
            .m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
            MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
               var1,
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
                  + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     / 2.0F
                  + 0.5F,
               (int)(
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                        + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
                     + this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
               ),
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
                     + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                  - 1.0F,
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                     + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
                  + this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
                  + this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                  - 0.5F,
               (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                  .m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut
                  .getValue()
            );
            super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
         }
      }

      @Override
      public float m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd() {
         return this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
               .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
            - this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               / 4.0F
            - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(this.getName())
            + MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(this.getName())
               * 0.5F;
      }

      @Override
      public float m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK() {
         return 0.0F;
      }

      @Override
      public String getName() {
         if (!this.m$$OyMeqh0Wi42B51VYiDC1Etn0zIhlFgkNe7kD1NbWUoo1BUIqWIeEP02f3vXDmtz9iWke8Ki5hqCHKFWwXZgqEffo6RyQwZ803
            .m$$9xA76doMa71drYzSJ0Wqt8p3vu9uzpksyKQnMmNI8fSM5pxs9fe4wEmjpNgsDHcS2u8ZqJ10WZsMqZrgnUBsmdclezV0rXKuq
            .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(1000L, -1642444778)) {
            return "Invalid";
         } else {
            return !this.m$$OyMeqh0Wi42B51VYiDC1Etn0zIhlFgkNe7kD1NbWUoo1BUIqWIeEP02f3vXDmtz9iWke8Ki5hqCHKFWwXZgqEffo6RyQwZ803
                  .m$$vQA5CbwWFbNGSR8VnWnknSixVoj7ucptfbZ7ah3JmyjQ9ahTQpJgdYPDdOIn4OP2jBn9CWRTC8y03aguFEQRoVZqrZH5R9V3d
                  .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(1000L, -1642444778)
               ? "Pasted"
               : super.getName();
         }
      }
   }

   private static class MioType0147 extends MioType1426 {
      public MioType0147(MioType0143 var1) {
         super(
            MioType0143.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var1, -1954953157),
            var1,
            new MioType1316(
               "",
               ((MioType1595)MioType0143.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var1, -1766815004))
                  .m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(-1526660875)
            )
         );
         this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               () -> ((MioType1595)var1.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP)
                  .m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                     (Boolean)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue(), 627831021
                  )
            );
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1256.PADDING_SHIFT);
      }

      @Override
      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MatrixStack var1, double var2, double var4
      ) {
         super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
         String var6 = "Rainbow";
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            var6,
            () -> MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var1,
                  var6,
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
                     + this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                           .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                        * 0.5F
                     - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                           .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var6)
                        * 0.5F,
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                     + this.m$$GxhN2UcrRR25FWhZq9RwOs9hgXtEZkff5inwkVG34wg4xEmTiuJ0iFQHd0SMKDYtCh59AYjlpW3YVKraUZSiro79TGveMXH6G()
                     - this.m$$ePQGDZYgyd1c0UCswXv9a8k4oZr4Y5DyelkxDCMnd3ADu9el4lgksBvjsmw9BsoYI67FbXF8ujMvXxcKVeoeRlwfGnPs5s3uv()
                     + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
                  (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                     .m$$TsD0LOyYabeNz90fys330RDlNQGWMu1CGu2jg76YIHHFEpo2LqNPzN5st2zQdTbzC4la4nnpyWu6N4AvAy9U90FrOMEhh8zJa
                     .getValue()
               )
         );
      }
   }
}
