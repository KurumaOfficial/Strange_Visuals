package pulse.utils.animation;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import pulse.utils.animation.util.Easing;
import pulse.utils.animation.util.Easings;

@Environment(EnvType.CLIENT)
public class Animation {
   private long a;
   private double b;
   private double c;
   private double d;
   private double e;
   private Easing f;
   private AnimationType g;

   public Animation() {
      this(Easings.f, AnimationType.b);
   }

   public Animation(Easing easing, AnimationType animationType) {
      this.f = easing;
      this.g = animationType;
   }

   public Animation a(double targetValue, double durationSeconds, Easing easing, boolean avoidRestart) {
      if (this.a(avoidRestart, targetValue)) {
         return this;
      } else {
         this.a(AnimationType.b).a(easing).a(durationSeconds * 1000.0).a(System.currentTimeMillis()).b(this.e).c(targetValue);
         return this;
      }
   }

   public Animation a(double targetValue, double durationSeconds) {
      return this.a(targetValue, durationSeconds, Easings.f, false);
   }

   public Animation a(double targetValue, double durationSeconds, Easing easing) {
      return this.a(targetValue, durationSeconds, easing, false);
   }

   public Animation a(double targetValue, double durationSeconds, boolean avoidRestart) {
      return this.a(targetValue, durationSeconds, Easings.f, avoidRestart);
   }

   public boolean a() {
      if (!this.b()) {
         this.d(this.d);
         this.a(0L);
         return false;
      } else {
         this.e(this.a(this.c, this.d, this.f.ease(this.e())));
         return true;
      }
   }

   public boolean b() {
      return !this.d();
   }

   public boolean c() {
      return this.j() > 0.0;
   }

   public boolean d() {
      return this.e() >= 1.0;
   }

   public double e() {
      return this.b <= 0.0 ? 1.0 : (System.currentTimeMillis() - this.a) / this.b;
   }

   public boolean a(boolean avoidRestart, double targetValue) {
      return avoidRestart && this.b() && (targetValue == this.c || targetValue == this.d || targetValue == this.e);
   }

   public double a(double startValue, double endValue, double progress) {
      return startValue + (endValue - startValue) * progress;
   }

   public Animation a(long startTimeMillis) {
      this.a = startTimeMillis;
      return this;
   }

   public Animation a(double durationMillis) {
      this.b = durationMillis;
      return this;
   }

   public Animation b(double startValue) {
      this.c = startValue;
      return this;
   }

   public Animation c(double targetValue) {
      this.d = targetValue;
      return this;
   }

   public Animation d(double value) {
      this.e = value;
      this.c = value;
      this.d = value;
      return this;
   }

   private Animation e(double value) {
      this.e = value;
      return this;
   }

   public Animation a(Easing easing) {
      this.f = easing;
      return this;
   }

   public Animation a(AnimationType animationType) {
      this.g = animationType;
      return this;
   }

   @Generated
   public long f() {
      return this.a;
   }

   @Generated
   public double g() {
      return this.b;
   }

   @Generated
   public double h() {
      return this.c;
   }

   @Generated
   public double i() {
      return this.d;
   }

   @Generated
   public double j() {
      return this.e;
   }

   @Generated
   public Easing k() {
      return this.f;
   }

   @Generated
   public AnimationType l() {
      return this.g;
   }
}
