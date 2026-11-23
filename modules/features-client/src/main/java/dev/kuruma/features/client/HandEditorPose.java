package dev.kuruma.features.client;

import dev.kuruma.api.client.HandTransform.EditablePose;
import dev.kuruma.api.setting.FloatSetting;

/** Adapts the existing pose settings to the layout editor, including mirrored X and per-axis scale. */
final class HandEditorPose implements EditablePose {
    private final FloatSetting x;
    private final FloatSetting y;
    private final FloatSetting z;
    private final FloatSetting[] sizes;
    private final FloatSetting[] rotations;
    private final int sign;
    private final float step;

    HandEditorPose(FloatSetting x, FloatSetting y, FloatSetting z, FloatSetting[] sizes, FloatSetting[] rotations,
                   int sign, float step) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.sizes = sizes;
        this.rotations = rotations;
        this.sign = sign;
        this.step = step;
    }

    @Override public float x() { return x.get() * sign; }
    @Override public float y() { return y.get(); }
    @Override public float z() { return z.get(); }
    @Override public float size() { return sizes[0].get(); }

    @Override
    public void place(float nextX, float nextY) {
        x.set(nextX * sign);
        y.set(nextY);
    }

    @Override
    public void depth(double wheel) {
        z.set(z.get() + (float) wheel * Math.max(0.015f, step));
    }

    @Override
    public boolean axisScale() {
        return sizes.length == 3;
    }

    @Override
    public void resize(double wheel, int axis) {
        float factor = (float) Math.pow(1.035, wheel);
        for (int i = 0; i < sizes.length; i++) {
            if (axis < 0 || axis == i) {
                FloatSetting size = sizes[i];
                float previous = size.get();
                size.set(previous * factor);
                if (size.get() == previous && step > 0) {
                    size.set(previous + Math.copySign(step, (float) wheel));
                }
            }
        }
    }

    @Override public boolean rotating() { return rotations.length != 0; }
    @Override public float pitch() { return rotating() ? rotations[0].get() : 0; }
    @Override public float yaw() { return rotating() ? rotations[1].get() * sign : 0; }

    @Override
    public void rotate(float pitch, float yaw) {
        if (rotating()) {
            rotations[0].set(pitch);
            rotations[1].set(yaw * sign);
        }
    }

    @Override
    public void roll(double wheel) {
        if (rotating()) {
            rotations[2].set(rotations[2].get() + (float) wheel * 3 * sign);
        }
    }

    @Override
    public void reset() {
        x.reset();
        y.reset();
        z.reset();
        for (FloatSetting size : sizes) {
            size.reset();
        }
        for (FloatSetting rotation : rotations) {
            rotation.reset();
        }
    }
}
