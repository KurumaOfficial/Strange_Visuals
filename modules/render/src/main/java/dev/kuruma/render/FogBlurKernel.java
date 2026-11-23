package dev.kuruma.render;

/** Sampling offsets and normalized weights for the two separable passes. */
final class FogBlurKernel {

    static final int MAX_TAPS = 20;
    static final int BYTES = 16 + 16 * MAX_TAPS;

    private final float[] offsets = new float[MAX_TAPS];
    private final float[] weights = new float[MAX_TAPS];
    private float center;
    private int count;

    static float scale(float strength) {
        if (strength >= 14) {
            return 0.45f;
        }
        if (strength >= 10) {
            return 0.55f;
        }
        return strength >= 6 ? 0.7f : 0.85f;
    }

    void compute(float strength, float scale, boolean paired) {
        double sigma = Math.max(1, strength * scale + (1 - scale) * 4);
        int radius = Math.min(MAX_TAPS, (int) Math.ceil(sigma * 2.2));
        double exponent = -0.5 / (sigma * sigma);
        double mass = 1.0;
        count = 0;
        for (int i = 1; i <= radius;) {
            double first = Math.exp(exponent * i * i);
            double weight = first;
            double offset = i;
            if (paired && i < radius) {
                double second = Math.exp(exponent * (i + 1) * (i + 1));
                weight += second;
                offset += second / weight;
                i++;
            }
            offsets[count] = (float) offset;
            weights[count++] = (float) weight;
            mass += 2 * weight;
            i++;
        }
        center = (float) (1.0 / mass);
        for (int i = 0; i < count; i++) {
            weights[i] *= center;
        }
    }

    float center() {
        return center;
    }

    int count() {
        return count;
    }

    float offset(int index) {
        return offsets[index];
    }

    float weight(int index) {
        return weights[index];
    }
}
