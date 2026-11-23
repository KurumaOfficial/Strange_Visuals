package pulse.ui.clickgui.menu.friends;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class CloudFriendEntry {
   private int a;
   private String b;
   private String c;
   private String d;
   private CloudFriendEntry.Status e;
   private String f;
   private String g;
   private String h;
   private Integer i;
   private float j = -1.0F;
   private float k = 20.0F;
   private float l = 0.0F;

   public boolean a() {
      return this.j >= 0.0F;
   }

   public float b() {
      return this.j;
   }

   public float c() {
      return this.k;
   }

   public float d() {
      return this.l;
   }

   public void a(float var1, float var2, float var3) {
      this.j = var1;
      this.k = var2;
      this.l = var3;
   }

   public void e() {
      this.j = -1.0F;
   }

   public String f() {
      return this.d;
   }

   public void a(String var1) {
      this.d = var1;
   }

   public String g() {
      return this.g;
   }

   public void b(String var1) {
      this.g = var1;
   }

   public String h() {
      return this.h;
   }

   public void c(String var1) {
      this.h = var1;
   }

   public Integer i() {
      return this.i;
   }

   public void a(Integer var1) {
      this.i = var1;
   }

   public CloudFriendEntry(String var1, String var2, CloudFriendEntry.Status var3, String var4) {
      this(0, var1, var2, var3, var4);
   }

   public CloudFriendEntry(String var1, String var2, CloudFriendEntry.Status var3) {
      this(0, var1, var2, var3, null);
   }

   public CloudFriendEntry(int var1, String var2, String var3, CloudFriendEntry.Status var4, String var5) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.e = var4;
      this.f = var5;
   }

   public int j() {
      return this.a;
   }

   public void a(int var1) {
      this.a = var1;
   }

   public String k() {
      return this.b;
   }

   public void d(String var1) {
      this.b = var1;
   }

   public String l() {
      return this.c;
   }

   public void e(String var1) {
      this.c = var1;
   }

   public CloudFriendEntry.Status m() {
      return this.e;
   }

   public void a(CloudFriendEntry.Status var1) {
      this.e = var1;
   }

   public String n() {
      return this.f;
   }

   public void f(String var1) {
      this.f = var1;
   }

   public boolean o() {
      return this.f != null && !this.f.isEmpty();
   }

   @Environment(EnvType.CLIENT)
   public static enum Status {
      a,
      b,
      c;

      private static CloudFriendEntry.Status[] a() {
         return new CloudFriendEntry.Status[]{a, b, c};
      }
   }
}
