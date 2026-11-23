package me.mioclient;

import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;

public final class MioType1363 extends MioType0065 {
   private final double m$$VLU9C1OpEwAxMgODmkgeRKyIbCqAii04MH5KnFmMJViFZ9D2AlbU9nul4QGrbSo3I61gzJD81wDv6BUK0HKxBKGI3lDYU9XM4;
   private final double m$$ia1Mo13bPj6rrzQtKj23Nkur2ZREwVgRyanZ8lwCZrhlyVnMSg2CHpRVKiT7TacIt81Hh1ytybWVfFUUWxkkOyznNsnWy0Emk;
   private final double m$$3S0bRPrDYxLCUxrpr9VSHwQDPPFPlRASV0q8fbO8nG4FYhvq8BN1vuEfxlAgJGDIC76G5KhGL4h16JnDMzNmqUBfKG9yAQDUJ;
   private final float m$$F2Y9obmdSrITEGtLgUpO3cwwy7SveZ22WclK2A1O1Gcqps4GTv70I3xh2eaq2jkYS67MjoETqa9NImO1UK3MfnE4s4vKzGNuz;
   private float m$$hAP2J3jluCbYfERC3jFkZzKtuK4qG5kRyYebvi8QFBWES6ustyMF11iGIa6TgyIoRiSo47Gd394Y5dYSHyNKSqfVNbPi0rQJk;
   private float m$$wkdlMG64JnVugr9rlDe1NCetxaU4LpDZ4AE0gM7YMyoxGXfLdT8zdZRIcMKrk3Ja9TImAAmVU5kTKM9lyoumbVBMNie7eLqoe;
   private float m$$sflLkP8jwSp7y0SLVeaL4DSSczMn8FqMNn53lbFgY6Ec43w9eNM4ObEBqwjKvxdnu0Up8elMKY9AIztHCQGBgZcWF3tIXi7aW;
   private static int protectionSeed;

   public MioType1363(ExplosionS2CPacket var1) {
      this.m$$VLU9C1OpEwAxMgODmkgeRKyIbCqAii04MH5KnFmMJViFZ9D2AlbU9nul4QGrbSo3I61gzJD81wDv6BUK0HKxBKGI3lDYU9XM4 = var1.center().x;
      this.m$$ia1Mo13bPj6rrzQtKj23Nkur2ZREwVgRyanZ8lwCZrhlyVnMSg2CHpRVKiT7TacIt81Hh1ytybWVfFUUWxkkOyznNsnWy0Emk = var1.center().y;
      this.m$$3S0bRPrDYxLCUxrpr9VSHwQDPPFPlRASV0q8fbO8nG4FYhvq8BN1vuEfxlAgJGDIC76G5KhGL4h16JnDMzNmqUBfKG9yAQDUJ = var1.center().z;
      this.m$$F2Y9obmdSrITEGtLgUpO3cwwy7SveZ22WclK2A1O1Gcqps4GTv70I3xh2eaq2jkYS67MjoETqa9NImO1UK3MfnE4s4vKzGNuz = 6.0F;
      var1.playerKnockback().ifPresent(var1x -> {
         this.m$$hAP2J3jluCbYfERC3jFkZzKtuK4qG5kRyYebvi8QFBWES6ustyMF11iGIa6TgyIoRiSo47Gd394Y5dYSHyNKSqfVNbPi0rQJk = (float)var1x.x;
         this.m$$wkdlMG64JnVugr9rlDe1NCetxaU4LpDZ4AE0gM7YMyoxGXfLdT8zdZRIcMKrk3Ja9TImAAmVU5kTKM9lyoumbVBMNie7eLqoe = (float)var1x.y;
         this.m$$sflLkP8jwSp7y0SLVeaL4DSSczMn8FqMNn53lbFgY6Ec43w9eNM4ObEBqwjKvxdnu0Up8elMKY9AIztHCQGBgZcWF3tIXi7aW = (float)var1x.z;
      });
   }

   public MioType1363(double var1, double var3, double var5, float var7, float var8, float var9, float var10) {
      this.m$$VLU9C1OpEwAxMgODmkgeRKyIbCqAii04MH5KnFmMJViFZ9D2AlbU9nul4QGrbSo3I61gzJD81wDv6BUK0HKxBKGI3lDYU9XM4 = var1;
      this.m$$ia1Mo13bPj6rrzQtKj23Nkur2ZREwVgRyanZ8lwCZrhlyVnMSg2CHpRVKiT7TacIt81Hh1ytybWVfFUUWxkkOyznNsnWy0Emk = var3;
      this.m$$3S0bRPrDYxLCUxrpr9VSHwQDPPFPlRASV0q8fbO8nG4FYhvq8BN1vuEfxlAgJGDIC76G5KhGL4h16JnDMzNmqUBfKG9yAQDUJ = var5;
      this.m$$F2Y9obmdSrITEGtLgUpO3cwwy7SveZ22WclK2A1O1Gcqps4GTv70I3xh2eaq2jkYS67MjoETqa9NImO1UK3MfnE4s4vKzGNuz = var7;
      this.m$$hAP2J3jluCbYfERC3jFkZzKtuK4qG5kRyYebvi8QFBWES6ustyMF11iGIa6TgyIoRiSo47Gd394Y5dYSHyNKSqfVNbPi0rQJk = var8;
      this.m$$wkdlMG64JnVugr9rlDe1NCetxaU4LpDZ4AE0gM7YMyoxGXfLdT8zdZRIcMKrk3Ja9TImAAmVU5kTKM9lyoumbVBMNie7eLqoe = var9;
      this.m$$sflLkP8jwSp7y0SLVeaL4DSSczMn8FqMNn53lbFgY6Ec43w9eNM4ObEBqwjKvxdnu0Up8elMKY9AIztHCQGBgZcWF3tIXi7aW = var10;
   }

   public double m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms() {
      return this.m$$VLU9C1OpEwAxMgODmkgeRKyIbCqAii04MH5KnFmMJViFZ9D2AlbU9nul4QGrbSo3I61gzJD81wDv6BUK0HKxBKGI3lDYU9XM4;
   }

   public double m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb() {
      return this.m$$ia1Mo13bPj6rrzQtKj23Nkur2ZREwVgRyanZ8lwCZrhlyVnMSg2CHpRVKiT7TacIt81Hh1ytybWVfFUUWxkkOyznNsnWy0Emk;
   }

   public double m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj() {
      return this.m$$3S0bRPrDYxLCUxrpr9VSHwQDPPFPlRASV0q8fbO8nG4FYhvq8BN1vuEfxlAgJGDIC76G5KhGL4h16JnDMzNmqUBfKG9yAQDUJ;
   }

   public float m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ() {
      return this.m$$F2Y9obmdSrITEGtLgUpO3cwwy7SveZ22WclK2A1O1Gcqps4GTv70I3xh2eaq2jkYS67MjoETqa9NImO1UK3MfnE4s4vKzGNuz;
   }

   public float m$$pGZzznvH1gjv1fWYjqO83OlFPBbenMPyGGZz83CvmdMG86tXQgJ2A5xcR1sT8sBaVSxt8rtIEdcUerIUV4aNBeAnuZKV2IzT8() {
      return this.m$$hAP2J3jluCbYfERC3jFkZzKtuK4qG5kRyYebvi8QFBWES6ustyMF11iGIa6TgyIoRiSo47Gd394Y5dYSHyNKSqfVNbPi0rQJk;
   }

   public void m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(float var1) {
      this.m$$hAP2J3jluCbYfERC3jFkZzKtuK4qG5kRyYebvi8QFBWES6ustyMF11iGIa6TgyIoRiSo47Gd394Y5dYSHyNKSqfVNbPi0rQJk = var1;
   }

   public float m$$rtGyErV56CUPsov26RDyFkas1rYYmHbiCOdLqET4kOkoeAvqP8JYRRvDHunDo1LxfDs1re16qEBV8s5FFrSfXxuMuseZ7fcA0() {
      return this.m$$wkdlMG64JnVugr9rlDe1NCetxaU4LpDZ4AE0gM7YMyoxGXfLdT8zdZRIcMKrk3Ja9TImAAmVU5kTKM9lyoumbVBMNie7eLqoe;
   }

   public void m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(float var1) {
      this.m$$wkdlMG64JnVugr9rlDe1NCetxaU4LpDZ4AE0gM7YMyoxGXfLdT8zdZRIcMKrk3Ja9TImAAmVU5kTKM9lyoumbVBMNie7eLqoe = var1;
   }

   public float m$$Y6Y9CG66bT1B63fmJemmHSplJJKaoh9Xlga4JM0qJOblprkVRKmZptoQITtHbavJQRzcqwESiPcTHRV0j4CU53uC3zxB54EzA() {
      return this.m$$sflLkP8jwSp7y0SLVeaL4DSSczMn8FqMNn53lbFgY6Ec43w9eNM4ObEBqwjKvxdnu0Up8elMKY9AIztHCQGBgZcWF3tIXi7aW;
   }

   public void m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(float var1) {
      this.m$$sflLkP8jwSp7y0SLVeaL4DSSczMn8FqMNn53lbFgY6Ec43w9eNM4ObEBqwjKvxdnu0Up8elMKY9AIztHCQGBgZcWF3tIXi7aW = var1;
   }
}
