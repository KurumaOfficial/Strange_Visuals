package dev.kuruma.core.client;

import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Semaphore;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.Clip;
import javax.sound.sampled.Control;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.Line;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.Mixer;
import javax.sound.sampled.spi.MixerProvider;

/**
 * A mixer for tests whose clips play nothing and write down what is done to them (ADR-0131):
 * selected by the {@code javax.sound.sampled.Clip} property, registered in
 * {@code META-INF/services/javax.sound.sampled.spi.MixerProvider} of the tests.
 */
public final class RecordingMixerProvider extends MixerProvider {

    static final String NAME = "Kuruma recording mixer";
    static final Mixer.Info INFO = new Mixer.Info(NAME, "Kuruma", "a test mixer", "1") {
    };

    /** Every clip made, in order. */
    static final List<RecordedClip> CLIPS = new CopyOnWriteArrayList<>();
    /** When set, opening a clip waits for a permit. */
    static volatile Semaphore openGate;
    /** When set, opening a clip fails. */
    static volatile boolean failOpen;
    /** Whether clips offer a master gain. */
    static volatile boolean withGain = true;

    @Override
    public Mixer.Info[] getMixerInfo() {
        return new Mixer.Info[] {INFO};
    }

    @Override
    public Mixer getMixer(Mixer.Info info) {
        if (info != null && info != INFO) {
            throw new IllegalArgumentException("not this provider's mixer");
        }
        return MIXER;
    }

    static final class Gain extends FloatControl {
        final List<Float> values = new ArrayList<>();

        Gain() {
            super(FloatControl.Type.MASTER_GAIN, -80.0f, 6.0206f, 0.01f, -1, 0.0f, "dB");
        }

        @Override
        public void setValue(float newValue) {
            super.setValue(newValue);
            values.add(newValue);
        }
    }

    /** What was done to one clip. */
    static final class RecordedClip {
        final List<String> events = new CopyOnWriteArrayList<>();
        final List<LineListener> listeners = new CopyOnWriteArrayList<>();
        final Gain gain = new Gain();
        volatile long frames = -1;
        volatile boolean started;
        Clip clip;

        void stop() {
            for (LineListener listener : listeners) {
                listener.update(new LineEvent(clip, LineEvent.Type.STOP, 0));
            }
        }
    }

    private static final Line.Info CLIP_INFO = new DataLine.Info(Clip.class, null);

    private static final Mixer MIXER = (Mixer) Proxy.newProxyInstance(RecordingMixerProvider.class.getClassLoader(),
        new Class<?>[] {Mixer.class}, (proxy, method, args) -> switch (method.getName()) {
            case "getMixerInfo" -> INFO;
            case "getSourceLineInfo" -> new Line.Info[] {CLIP_INFO};
            case "getTargetLineInfo" -> new Line.Info[0];
            case "isLineSupported" -> ((Line.Info) args[0]).getLineClass() == Clip.class;
            case "getLine" -> clip();
            case "getMaxLines" -> -1;
            case "getSourceLines", "getTargetLines" -> new Line[0];
            case "isOpen", "isSynchronizationSupported", "isControlSupported" -> false;
            case "getControls" -> new Control[0];
            case "getLineInfo" -> new Line.Info(Mixer.class);
            case "hashCode" -> System.identityHashCode(proxy);
            case "equals" -> proxy == args[0];
            case "toString" -> NAME;
            default -> null;
        });

    private static Clip clip() {
        RecordedClip record = new RecordedClip();
        Clip clip = (Clip) Proxy.newProxyInstance(RecordingMixerProvider.class.getClassLoader(), new Class<?>[] {Clip.class},
            (proxy, method, args) -> {
                switch (method.getName()) {
                    case "open" -> {
                        Thread thread = Thread.currentThread();
                        record.events.add("thread " + thread.getName() + " daemon " + thread.isDaemon());
                        if (args != null && args.length == 1 && args[0] instanceof AudioInputStream audio) {
                            record.frames = audio.getFrameLength();
                            record.events.add("open " + audio.getFormat() + " frames " + audio.getFrameLength());
                        } else {
                            record.events.add("open other");
                        }
                        Semaphore gate = openGate;
                        if (gate != null) {
                            gate.acquireUninterruptibly();
                        }
                        if (failOpen) {
                            record.events.add("open fails");
                            throw new LineUnavailableException("test");
                        }
                        return null;
                    }
                    case "isControlSupported" -> {
                        boolean supported = withGain && args[0] == FloatControl.Type.MASTER_GAIN;
                        record.events.add("supports " + args[0] + " " + supported);
                        return supported;
                    }
                    case "getControl" -> {
                        record.events.add("control " + args[0]);
                        if (withGain && args[0] == FloatControl.Type.MASTER_GAIN) {
                            return record.gain;
                        }
                        throw new IllegalArgumentException("no " + args[0]);
                    }
                    case "getControls" -> {
                        return withGain ? new Control[] {record.gain} : new Control[0];
                    }
                    case "addLineListener" -> {
                        record.events.add("listener");
                        record.listeners.add((LineListener) args[0]);
                        return null;
                    }
                    case "removeLineListener" -> {
                        record.events.add("listener removed");
                        record.listeners.remove(args[0]);
                        return null;
                    }
                    case "start" -> {
                        record.events.add("start");
                        record.started = true;
                        return null;
                    }
                    case "close" -> {
                        record.events.add("close");
                        return null;
                    }
                    case "getLineInfo" -> {
                        return CLIP_INFO;
                    }
                    case "hashCode" -> {
                        return System.identityHashCode(proxy);
                    }
                    case "equals" -> {
                        return proxy == args[0];
                    }
                    case "toString" -> {
                        return "recorded clip";
                    }
                    default -> {
                        record.events.add("call " + method.getName());
                        Class<?> type = method.getReturnType();
                        if (type == boolean.class) {
                            return false;
                        }
                        if (type == int.class) {
                            return 0;
                        }
                        if (type == long.class) {
                            return 0L;
                        }
                        if (type == float.class) {
                            return 0f;
                        }
                        return null;
                    }
                }
            });
        record.clip = clip;
        CLIPS.add(record);
        return clip;
    }
}
