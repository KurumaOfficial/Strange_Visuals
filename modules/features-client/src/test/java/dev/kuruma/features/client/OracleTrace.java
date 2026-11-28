package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;

/**
 * An output trace compared with one recorded from an earlier version of the code (ADR-0130).
 *
 * <p>Every number is written by its bits ({@code f:} and eight hex digits for a float, {@code d:}
 * and sixteen for a double), so two traces are equal only when every value is equal bit for bit.
 * {@link #verify} writes the trace to {@code build/oracle/<name>.txt} and compares it with the
 * recorded {@code /oracle/<name>.txt.gz} on the test class path; on a difference it reports how
 * many lines differ, the first of them, and the largest difference between numbers at the same
 * place. To record, gzip the written file into {@code src/test/resources/oracle/}
 * ({@code gzip -n -c build/oracle/<name>.txt > src/test/resources/oracle/<name>.txt.gz}).
 */
final class OracleTrace {

    private final StringBuilder text = new StringBuilder(1 << 16);
    private int lines;
    private java.security.MessageDigest digest;
    private int digested;

    OracleTrace line(Object... parts) {
        StringBuilder out = digest == null ? text : new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                out.append(' ');
            }
            out.append(word(parts[i]));
        }
        out.append('\n');
        if (digest != null) {
            digest.update(out.toString().getBytes(StandardCharsets.UTF_8));
            digested++;
        } else {
            lines++;
        }
        return this;
    }

    /**
     * From here until {@link #endDigest} lines are not kept but hashed (SHA-256): a long run is
     * still compared exactly while the recorded file stays small.
     */
    void beginDigest() {
        try {
            digest = java.security.MessageDigest.getInstance("SHA-256");
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
        digested = 0;
    }

    void endDigest() {
        byte[] hash = digest.digest();
        digest = null;
        StringBuilder hex = new StringBuilder();
        for (byte b : hash) {
            hex.append(String.format("%02x", b));
        }
        line("digest", hex, "of", digested, "lines");
    }

    /**
     * Every setting in order: id, kind, default and current value, whether shown and stored, its
     * group, and for numbers the range and where two probe values are stored (the step).
     */
    OracleTrace settings(List<dev.kuruma.api.setting.Setting<?>> settings) {
        return settings(settings, option -> true);
    }

    /** As {@link #settings(List)}, listing only the choices {@code keepOption} accepts. */
    OracleTrace settings(List<dev.kuruma.api.setting.Setting<?>> settings,
                         java.util.function.Predicate<Object> keepOption) {
        for (dev.kuruma.api.setting.Setting<?> setting : settings) {
            List<Object> parts = new ArrayList<>(List.of("setting", setting.id(), setting.getClass().getSimpleName(),
                "default", word(setting.defaultValue()), "value", word(setting.value()), "shown", setting.isVisible(),
                "stored", setting.isPersistent(), "group", setting.group().map(g -> g.id()).orElse("-")));
            if (setting instanceof dev.kuruma.api.setting.FloatSetting number) {
                float before = number.get();
                parts.addAll(List.of("range", number.min(), number.max(), "decimals", number.decimalPlaces()));
                for (float probe : new float[] {0.123456f, 0.987654f}) {
                    number.set(number.min() + (number.max() - number.min()) * probe);
                    parts.add(number.get());
                }
                number.set(before);
            } else if (setting instanceof dev.kuruma.api.setting.IntSetting number) {
                parts.addAll(List.of("range", number.min(), number.max()));
            } else if (setting instanceof dev.kuruma.api.setting.EnumSetting<?> choice) {
                parts.addAll(List.of("options", choice.options().stream().filter(keepOption).toList()));
            } else if (setting instanceof dev.kuruma.api.setting.GroupSetting group) {
                parts.addAll(List.of("toggle", group.hasToggle()));
            }
            line(parts.toArray());
        }
        return this;
    }

    /** Whether each setting is shown now, in one line. */
    OracleTrace shown(List<dev.kuruma.api.setting.Setting<?>> settings) {
        StringBuilder out = new StringBuilder();
        for (dev.kuruma.api.setting.Setting<?> setting : settings) {
            out.append(setting.isVisible() ? '1' : '0');
        }
        return line("shown", out);
    }

    /** A record's components in order, each as {@link #word}. */
    static String record(Record value) {
        if (value == null) {
            return "null";
        }
        StringBuilder out = new StringBuilder(value.getClass().getSimpleName()).append('(');
        java.lang.reflect.RecordComponent[] parts = value.getClass().getRecordComponents();
        for (int i = 0; i < parts.length; i++) {
            try {
                java.lang.reflect.Method accessor = parts[i].getAccessor();
                accessor.setAccessible(true);
                Object part = accessor.invoke(value);
                out.append(i == 0 ? "" : " ").append(part instanceof Record inner ? record(inner) : word(part));
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException(e);
            }
        }
        return out.append(')').toString();
    }

    static String word(Object part) {
        if (part instanceof Float f) {
            return String.format("f:%08x", Float.floatToRawIntBits(f));
        }
        if (part instanceof Double d) {
            return String.format("d:%016x", Double.doubleToRawLongBits(d));
        }
        if (part instanceof float[] values) {
            StringBuilder out = new StringBuilder("[");
            for (int i = 0; i < values.length; i++) {
                out.append(i == 0 ? "" : " ").append(word(values[i]));
            }
            return out.append(']').toString();
        }
        return String.valueOf(part);
    }

    int size() {
        return lines;
    }

    void verify(String name) {
        String actual = text.toString();
        Path written = Path.of("build", "oracle", name + ".txt");
        try {
            Files.createDirectories(written.getParent());
            Files.writeString(written, actual, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        String expected;
        try (InputStream in = OracleTrace.class.getResourceAsStream("/oracle/" + name + ".txt.gz")) {
            if (in == null) {
                fail("No recorded trace /oracle/" + name + ".txt.gz; this run's is " + written.toAbsolutePath());
                return;
            }
            expected = new String(new GZIPInputStream(in).readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        if (expected.equals(actual)) {
            return;
        }
        String[] want = expected.split("\n", -1);
        String[] got = actual.split("\n", -1);
        List<String> report = new ArrayList<>();
        int differing = 0;
        double largest = 0;
        String largestAt = "";
        for (int i = 0; i < Math.max(want.length, got.length); i++) {
            String a = i < want.length ? want[i] : "<none>";
            String b = i < got.length ? got[i] : "<none>";
            if (a.equals(b)) {
                continue;
            }
            differing++;
            if (report.size() < 8) {
                report.add("line " + (i + 1) + "\n  recorded: " + a + "\n  now:      " + b);
            }
            String[] wa = a.split(" ");
            String[] wb = b.split(" ");
            for (int k = 0; k < Math.min(wa.length, wb.length); k++) {
                double da = number(wa[k]);
                double db = number(wb[k]);
                if (!Double.isNaN(da) && !Double.isNaN(db) && Math.abs(da - db) > largest) {
                    largest = Math.abs(da - db);
                    largestAt = "line " + (i + 1) + " word " + (k + 1) + ": " + da + " now " + db;
                }
            }
        }
        fail(name + ": " + differing + " of " + want.length + " lines differ from the recorded trace; largest numeric"
            + " difference " + largest + (largestAt.isEmpty() ? "" : " (" + largestAt + ")") + "\n"
            + String.join("\n", report));
    }

    private static double number(String word) {
        try {
            if (word.startsWith("f:") && word.length() == 10) {
                return Float.intBitsToFloat(Integer.parseUnsignedInt(word.substring(2), 16));
            }
            if (word.startsWith("d:") && word.length() == 18) {
                return Double.longBitsToDouble(Long.parseUnsignedLong(word.substring(2), 16));
            }
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
        return Double.NaN;
    }
}
