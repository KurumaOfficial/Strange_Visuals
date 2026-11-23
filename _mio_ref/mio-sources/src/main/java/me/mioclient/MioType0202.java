package me.mioclient;

import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;

public final class MioType0202 extends MioType0065 {
   private final MioEnum0880 m$$vrpI63zMvRJlBhfQFyZcMZRjlfBxBZqSQyxewQrsyRlJUkfPom7Pj5pzWSAsn6Sew4zvOOidPhuP3cAOwkKUweeQiDY5fovX5;
   private final MessageIndicator m$$ZjL3ACZiBH2xGosUJdtyIuYOQ4M0FM9Yl205KZLIVkFV6Day61LSXzouWQ8dTa3olERg89tCRMXZwFlwYOp1u4PtArMAhgdjV;
   private MessageSignatureData signature;
   private Text m$$1vRovFlV3No56YLUfHiQX20chrnydT1NJEQR6jnbZCMzQNyEzjIKD0KTuzXeq0kX7d64dDxsjXl5UnybvUmLNrai647DBiT2o;
   private Visible m$$n796xfcP6NLZy05Dzt1lXiFR8sdKN1X9bce70dubSm2za8u3V5kWnYtwrQZ1x1emtg6E8ZAT6ALMFngpHwiAM730dfycw3zSh;
   private Text m$$53pmWDE7z3cbHh1Q7YkEJsenBa1Ath46u5L4cjf3bFuicnuOOcCFGmmHtxyM5pexmaXFZDI7GqxCDtvrIFJ4WQ6d5D48CcSt5;
   private String m$$peow4T6fBw0A18FtROQpOT8C2ilSTUeEEEZmvWddvzJIWu2Gh6yFxpotIa2dtxCuHR8ZP0lNzD2mLwe8bv4HkfOr7gTlQrZF9;
   private static int protectionSeed;

   public MioType0202(MessageIndicator var1, MessageSignatureData var2, Text var3) {
      this.m$$ZjL3ACZiBH2xGosUJdtyIuYOQ4M0FM9Yl205KZLIVkFV6Day61LSXzouWQ8dTa3olERg89tCRMXZwFlwYOp1u4PtArMAhgdjV = var1;
      this.signature = var2;
      this.m$$1vRovFlV3No56YLUfHiQX20chrnydT1NJEQR6jnbZCMzQNyEzjIKD0KTuzXeq0kX7d64dDxsjXl5UnybvUmLNrai647DBiT2o = var3;
      this.m$$vrpI63zMvRJlBhfQFyZcMZRjlfBxBZqSQyxewQrsyRlJUkfPom7Pj5pzWSAsn6Sew4zvOOidPhuP3cAOwkKUweeQiDY5fovX5 = MioEnum0880.Pre;
      this.m$$53pmWDE7z3cbHh1Q7YkEJsenBa1Ath46u5L4cjf3bFuicnuOOcCFGmmHtxyM5pexmaXFZDI7GqxCDtvrIFJ4WQ6d5D48CcSt5 = var3 == null
         ? null
         : Text.empty().append(var3);
      this.m$$peow4T6fBw0A18FtROQpOT8C2ilSTUeEEEZmvWddvzJIWu2Gh6yFxpotIa2dtxCuHR8ZP0lNzD2mLwe8bv4HkfOr7gTlQrZF9 = var3 == null ? null : var3.getString();
   }

   public MioType0202(Visible var1) {
      this.m$$n796xfcP6NLZy05Dzt1lXiFR8sdKN1X9bce70dubSm2za8u3V5kWnYtwrQZ1x1emtg6E8ZAT6ALMFngpHwiAM730dfycw3zSh = var1;
      this.m$$vrpI63zMvRJlBhfQFyZcMZRjlfBxBZqSQyxewQrsyRlJUkfPom7Pj5pzWSAsn6Sew4zvOOidPhuP3cAOwkKUweeQiDY5fovX5 = MioEnum0880.Post;
      this.m$$ZjL3ACZiBH2xGosUJdtyIuYOQ4M0FM9Yl205KZLIVkFV6Day61LSXzouWQ8dTa3olERg89tCRMXZwFlwYOp1u4PtArMAhgdjV = null;
   }

   public MessageSignatureData getSignature() {
      return this.signature;
   }

   public void setSignature(MessageSignatureData var1) {
      this.signature = var1;
   }

   public Text m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP() {
      return this.m$$1vRovFlV3No56YLUfHiQX20chrnydT1NJEQR6jnbZCMzQNyEzjIKD0KTuzXeq0kX7d64dDxsjXl5UnybvUmLNrai647DBiT2o;
   }

   public void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Text var1) {
      this.m$$1vRovFlV3No56YLUfHiQX20chrnydT1NJEQR6jnbZCMzQNyEzjIKD0KTuzXeq0kX7d64dDxsjXl5UnybvUmLNrai647DBiT2o = var1;
   }

   public Visible m$$dsEpNudnCQWVJhhfmk8bcR1Sn5d9M51GKPH5lTpn2zEevs6VwKmRtZXsW0SvI6qRRad5ghUMmBDIvr9r1HvcUlD5GQaJ5T0zw() {
      return this.m$$n796xfcP6NLZy05Dzt1lXiFR8sdKN1X9bce70dubSm2za8u3V5kWnYtwrQZ1x1emtg6E8ZAT6ALMFngpHwiAM730dfycw3zSh;
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Visible var1) {
      this.m$$n796xfcP6NLZy05Dzt1lXiFR8sdKN1X9bce70dubSm2za8u3V5kWnYtwrQZ1x1emtg6E8ZAT6ALMFngpHwiAM730dfycw3zSh = var1;
   }

   public MioEnum0880 m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() {
      return this.m$$vrpI63zMvRJlBhfQFyZcMZRjlfBxBZqSQyxewQrsyRlJUkfPom7Pj5pzWSAsn6Sew4zvOOidPhuP3cAOwkKUweeQiDY5fovX5;
   }

   public String m$$ILxiZVQZtiBpryAljYbsFz9eauYmapapG9iDHb1iypJY2tT0uJ4YBn1EMiTdCDmbvXNxI76DoodC4qJOjkS0Ky29wQhWmh729() {
      return this.m$$peow4T6fBw0A18FtROQpOT8C2ilSTUeEEEZmvWddvzJIWu2Gh6yFxpotIa2dtxCuHR8ZP0lNzD2mLwe8bv4HkfOr7gTlQrZF9;
   }

   public Text m$$aW7FrZrVGYIZFERngkX1pVrEzAbmZI5PWDEt2M7xdKC92WU1v8ia5pS6rs9Iq9vV0hQPS7ZPuuxY5XlIxHfIEzCwW43vePLnP() {
      return this.m$$53pmWDE7z3cbHh1Q7YkEJsenBa1Ath46u5L4cjf3bFuicnuOOcCFGmmHtxyM5pexmaXFZDI7GqxCDtvrIFJ4WQ6d5D48CcSt5;
   }

   public MessageIndicator m$$IQzEA2fcXDgP5LvuQrDJTb1Al1Ts0SkI98x7HjoiPnvfRkqNHZajEYvOBWTYMqyK8vxG5nmW5EsXtJ9a9A2gcjkFaRGIoA47G() {
      return this.m$$ZjL3ACZiBH2xGosUJdtyIuYOQ4M0FM9Yl205KZLIVkFV6Day61LSXzouWQ8dTa3olERg89tCRMXZwFlwYOp1u4PtArMAhgdjV;
   }
}
