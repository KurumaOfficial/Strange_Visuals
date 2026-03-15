/**
 * Interpolations — набор готовых интерполяций.
 *
 * <p>1:1 порт оригинального {@code padej.holo.base.util.animation.Interpolations}.
 * Содержит 11 предустановленных типов интерполяции.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.rendering.animation;

public final class Interpolations {

    // ═══════════════════════════════════════════════════════════════════════════════
    // 1:1 CONSTANTS (11 interpolation types)
    // ═══════════════════════════════════════════════════════════════════════════════

    public static final Interpolation LINEAR = new Interpolation() {
        @Override public double interpolate(double progress) { return progress; }
        @Override public String getName() { return "Linear"; }
    };

    public static final Interpolation EASE_IN = new Interpolation() {
        @Override public double interpolate(double progress) { return progress * progress; }
        @Override public String getName() { return "Smooth"; }
    };

    public static final Interpolation EASE_OUT = new Interpolation() {
        @Override public double interpolate(double progress) { return 1.0 - Math.pow(1.0 - progress, 2.0); }
        @Override public String getName() { return "Fast"; }
    };

    public static final Interpolation EASE_IN_OUT = new Interpolation() {
        @Override public double interpolate(double progress) {
            return progress < 0.5
                ? 2.0 * progress * progress
                : 1.0 - Math.pow(-2.0 * progress + 2.0, 2.0) / 2.0;
        }
        @Override public String getName() { return "Balanced"; }
    };

    public static final Interpolation EASE_OUT_BACK = new Interpolation() {
        @Override public double interpolate(double progress) {
            return 1.0 + 2.70158 * Math.pow(progress - 1.0, 3.0) + 1.70158 * Math.pow(progress - 1.0, 2.0);
        }
        @Override public String getName() { return "Back"; }
    };

    public static final Interpolation EASE_IN_BACK = new Interpolation() {
        @Override public double interpolate(double progress) {
            double c1 = 1.70158;
            double c3 = c1 + 1.0;
            return c3 * progress * progress * progress - c1 * progress * progress;
        }
        @Override public String getName() { return "Overshoot"; }
    };

    public static final Interpolation ELASTIC = new Interpolation() {
        @Override public double interpolate(double progress) {
            if (progress == 0.0) return 0.0;
            if (progress == 1.0) return 1.0;
            double c4 = Math.PI * 2.0 / 3.0;
            return Math.pow(2.0, -10.0 * progress) * Math.sin((progress * 10.0 - 0.75) * c4) + 1.0;
        }
        @Override public String getName() { return "Elastic"; }
    };

    public static final Interpolation BOUNCE = new Interpolation() {
        @Override public double interpolate(double progress) {
            double n1 = 7.5625;
            double d1 = 2.75;
            if (progress < 1.0 / d1) {
                return n1 * progress * progress;
            } else if (progress < 2.0 / d1) {
                double p = progress - 1.5 / d1;
                return n1 * p * p + 0.75;
            } else if (progress < 2.5 / d1) {
                double p = progress - 2.25 / d1;
                return n1 * p * p + 0.9375;
            } else {
                double p = progress - 2.625 / d1;
                return n1 * p * p + 0.984375;
            }
        }
        @Override public String getName() { return "Bounce"; }
    };

    public static final Interpolation IOS_EASE_OUT = new Interpolation() {
        @Override public double interpolate(double progress) { return 1.0 - Math.pow(1.0 - progress, 3.0); }
        @Override public String getName() { return "Ease Out"; }
    };

    public static final Interpolation IOS_SPRING = new Interpolation() {
        @Override public double interpolate(double progress) {
            double damping   = 0.7;
            double frequency = 1.5;
            double decay       = Math.exp(-damping * frequency * progress);
            double oscillation = Math.cos(frequency * progress * Math.PI * 2.0);
            return 1.0 - (decay * oscillation * 0.1 + decay * (1.0 - progress));
        }
        @Override public String getName() { return "Spring"; }
    };

    public static final Interpolation IOS_DECELERATE = new Interpolation() {
        @Override public double interpolate(double progress) { return progress * (2.0 - progress); }
        @Override public String getName() { return "Decelerate"; }
    };

    // ═══════════════════════════════════════════════════════════════════════════════
    // UTILS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Получает интерполяцию по имени.
     *
     * <p>1:1: {@code Interpolations.getByName(String)} из оригинала.
     * По умолчанию возвращает LINEAR.</p>
     */
    public static Interpolation getByName(String name) {
        return switch (name) {
            case "Linear"     -> LINEAR;
            case "Smooth"     -> EASE_IN;
            case "Fast"       -> EASE_OUT;
            case "Balanced"   -> EASE_IN_OUT;
            case "Back"       -> EASE_OUT_BACK;
            case "Overshoot"  -> EASE_IN_BACK;
            case "Elastic"    -> ELASTIC;
            case "Bounce"     -> BOUNCE;
            case "Ease Out"   -> IOS_EASE_OUT;
            case "Spring"     -> IOS_SPRING;
            case "Decelerate" -> IOS_DECELERATE;
            default           -> LINEAR;
        };
    }

    /**
     * Все имена интерполяций (для SelectSetting.options).
     *
     * <p>1:1: {@code Interpolations.getAllNames()} из оригинала.</p>
     */
    public static String[] getAllNames() {
        return new String[]{
            "Linear", "Smooth", "Fast", "Balanced", "Back",
            "Overshoot", "Elastic", "Bounce", "Ease Out", "Spring", "Decelerate"
        };
    }

    private Interpolations() {
        throw new UnsupportedOperationException("Utility class");
    }
}
