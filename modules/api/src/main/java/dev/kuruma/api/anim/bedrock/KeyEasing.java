package dev.kuruma.api.anim.bedrock;

import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The easing of the way into a keyframe, as animation files name it ({@code easeInOutQuad} and so
 * on): the curves of easings.net, each family's "out" and "in-out" made from its "in" curve.
 * {@link #STEP} holds the previous value until the keyframe is reached.
 */
public enum KeyEasing {
    LINEAR(null, Mode.IN),
    STEP(null, Mode.IN),
    IN_SINE(Curve.SINE, Mode.IN), OUT_SINE(Curve.SINE, Mode.OUT), IN_OUT_SINE(Curve.SINE, Mode.IN_OUT),
    IN_QUAD(Curve.QUAD, Mode.IN), OUT_QUAD(Curve.QUAD, Mode.OUT), IN_OUT_QUAD(Curve.QUAD, Mode.IN_OUT),
    IN_CUBIC(Curve.CUBIC, Mode.IN), OUT_CUBIC(Curve.CUBIC, Mode.OUT), IN_OUT_CUBIC(Curve.CUBIC, Mode.IN_OUT),
    IN_QUART(Curve.QUART, Mode.IN), OUT_QUART(Curve.QUART, Mode.OUT), IN_OUT_QUART(Curve.QUART, Mode.IN_OUT),
    IN_QUINT(Curve.QUINT, Mode.IN), OUT_QUINT(Curve.QUINT, Mode.OUT), IN_OUT_QUINT(Curve.QUINT, Mode.IN_OUT),
    IN_EXPO(Curve.EXPO, Mode.IN), OUT_EXPO(Curve.EXPO, Mode.OUT), IN_OUT_EXPO(Curve.EXPO, Mode.IN_OUT),
    IN_CIRC(Curve.CIRC, Mode.IN), OUT_CIRC(Curve.CIRC, Mode.OUT), IN_OUT_CIRC(Curve.CIRC, Mode.IN_OUT),
    IN_BACK(Curve.BACK, Mode.IN), OUT_BACK(Curve.BACK, Mode.OUT), IN_OUT_BACK(Curve.BACK, Mode.IN_OUT),
    IN_BOUNCE(Curve.BOUNCE, Mode.IN), OUT_BOUNCE(Curve.BOUNCE, Mode.OUT), IN_OUT_BOUNCE(Curve.BOUNCE, Mode.IN_OUT);

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/animations");

    private enum Mode { IN, OUT, IN_OUT }

    private enum Curve { SINE, QUAD, CUBIC, QUART, QUINT, EXPO, CIRC, BACK, BOUNCE }

    private final Curve curve;
    private final Mode mode;

    KeyEasing(Curve curve, Mode mode) {
        this.curve = curve;
        this.mode = mode;
    }

    /** The eased progress for {@code t} in [0, 1]. */
    public float apply(float t) {
        if (curve == null) {
            return t;
        }
        return switch (mode) {
            case IN -> in(t);
            case OUT -> 1.0f - in(1.0f - t);
            case IN_OUT -> t < 0.5f ? in(t * 2.0f) / 2.0f : 1.0f - in((1.0f - t) * 2.0f) / 2.0f;
        };
    }

    private float in(float t) {
        return switch (curve) {
            case SINE -> 1.0f - (float) Math.cos(t * Math.PI / 2.0);
            case QUAD -> t * t;
            case CUBIC -> t * t * t;
            case QUART -> t * t * t * t;
            case QUINT -> t * t * t * t * t;
            case EXPO -> t == 0.0f ? 0.0f : (float) Math.pow(2.0, 10.0 * t - 10.0);
            case CIRC -> 1.0f - (float) Math.sqrt(1.0 - t * t);
            case BACK -> 2.70158f * t * t * t - 1.70158f * t * t;
            case BOUNCE -> 1.0f - bounceOut(1.0f - t);
        };
    }

    private static float bounceOut(float t) {
        float n = 7.5625f;
        float d = 2.75f;
        if (t < 1.0f / d) {
            return n * t * t;
        } else if (t < 2.0f / d) {
            float s = t - 1.5f / d;
            return n * s * s + 0.75f;
        } else if (t < 2.5f / d) {
            float s = t - 2.25f / d;
            return n * s * s + 0.9375f;
        }
        float s = t - 2.625f / d;
        return n * s * s + 0.984375f;
    }

    /** The easing a file names ({@code linear}, {@code step}, {@code easeInOutQuad}, ...); unknown ones ease linearly, reported. */
    public static KeyEasing named(String name, String source) {
        String lower = name.toLowerCase(Locale.ROOT);
        if (lower.equals("linear") || lower.equals("catmullrom")) {
            return LINEAR;
        }
        if (lower.equals("step")) {
            return STEP;
        }
        if (lower.startsWith("ease")) {
            String rest = lower.substring(4);
            Mode mode = rest.startsWith("inout") ? Mode.IN_OUT : rest.startsWith("in") ? Mode.IN : rest.startsWith("out") ? Mode.OUT : null;
            if (mode != null) {
                String family = rest.substring(mode == Mode.IN_OUT ? 5 : mode == Mode.IN ? 2 : 3);
                for (KeyEasing easing : values()) {
                    if (easing.curve != null && easing.mode == mode && easing.curve.name().equalsIgnoreCase(family)) {
                        return easing;
                    }
                }
            }
        }
        LOGGER.warn("{}: easing '{}' is not known; eased linearly", source, name);
        return LINEAR;
    }
}
