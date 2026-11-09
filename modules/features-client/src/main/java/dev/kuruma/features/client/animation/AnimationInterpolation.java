package dev.kuruma.features.client.animation;

import dev.kuruma.api.localization.Translatable;

/**
 * Soup interpolation set used by three-stage animations.
 */
public enum AnimationInterpolation implements Translatable {
    LINEAR("linear") {
        @Override
        public double apply(double progress) {
            return progress;
        }
    },
    SMOOTH("smooth") {
        @Override
        public double apply(double progress) {
            return progress * progress;
        }
    },
    FAST("fast") {
        @Override
        public double apply(double progress) {
            return 1.0 - Math.pow(1.0 - progress, 2.0);
        }
    },
    BALANCED("balanced") {
        @Override
        public double apply(double progress) {
            return progress < 0.5
                ? 2.0 * progress * progress
                : 1.0 - Math.pow(-2.0 * progress + 2.0, 2.0) / 2.0;
        }
    },
    BACK("back") {
        @Override
        public double apply(double progress) {
            return 1.0 + 2.70158 * Math.pow(progress - 1.0, 3.0)
                + 1.70158 * Math.pow(progress - 1.0, 2.0);
        }
    },
    OVERSHOOT("overshoot") {
        @Override
        public double apply(double progress) {
            double c1 = 1.70158;
            double c3 = c1 + 1.0;
            return c3 * progress * progress * progress - c1 * progress * progress;
        }
    },
    ELASTIC("elastic") {
        @Override
        public double apply(double progress) {
            if (progress == 0.0) {
                return 0.0;
            }
            if (progress == 1.0) {
                return 1.0;
            }
            double c4 = Math.PI * 2.0 / 3.0;
            return Math.pow(2.0, -10.0 * progress)
                * Math.sin((progress * 10.0 - 0.75) * c4) + 1.0;
        }
    },
    BOUNCE("bounce") {
        @Override
        public double apply(double progress) {
            double n1 = 7.5625;
            double d1 = 2.75;
            if (progress < 1.0 / d1) {
                return n1 * progress * progress;
            }
            if (progress < 2.0 / d1) {
                double shifted = progress - 1.5 / d1;
                return n1 * shifted * shifted + 0.75;
            }
            if (progress < 2.5 / d1) {
                double shifted = progress - 2.25 / d1;
                return n1 * shifted * shifted + 0.9375;
            }
            double shifted = progress - 2.625 / d1;
            return n1 * shifted * shifted + 0.984375;
        }
    },
    EASE_OUT("ease_out") {
        @Override
        public double apply(double progress) {
            return 1.0 - Math.pow(1.0 - progress, 3.0);
        }
    },
    SPRING("spring") {
        @Override
        public double apply(double progress) {
            double damping = 0.7;
            double frequency = 1.5;
            double decay = Math.exp(-damping * frequency * progress);
            double oscillation = Math.cos(frequency * progress * Math.PI * 2.0);
            return 1.0 - (decay * oscillation * 0.1 + decay * (1.0 - progress));
        }
    },
    DECELERATE("decelerate") {
        @Override
        public double apply(double progress) {
            return progress * (2.0 - progress);
        }
    };

    private final String translationKey;

    AnimationInterpolation(String id) {
        this.translationKey = "setting.hitbubbles.interpolation." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }

    /**
     * Maps normalized progress through this curve.
     *
     * @param progress progress in {@code [0, 1]}
     * @return interpolated value
     */
    public abstract double apply(double progress);
}
