import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;

/** Грузит инжектированный дешифратор из финального jar в НАСТОЯЩЕЙ JVM и проверяет round-trip. */
public class VerifyDec {
    static final int KEY = 0x5C3A, STEP = 0x1F;
    static String enc(String s) {
        char[] c = s.toCharArray();
        for (int i = 0; i < c.length; i++) c[i] = (char) ((c[i] ^ (KEY + i * STEP)) & 0xFFFF);
        return new String(c);
    }
    public static void main(String[] args) throws Exception {
        URL u = new java.io.File(args[0]).toURI().toURL();
        try (URLClassLoader cl = new URLClassLoader(new URL[]{u}, ClassLoader.getPlatformClassLoader())) {
            Class<?> dec = Class.forName("ru.method.linkenvisuals.obf.zz", true, cl);
            Method d = dec.getMethod("d", String.class);
            String[] samples = {"https://t.me/linkenvisuals", "HmacSHA256",
                    "settings.streamermode.donate", "ru.vidtu.ias.IASFabric", "a", "§бВЛАДЕЛЕС"};
            int ok = 0;
            for (String s : samples) {
                String back = (String) d.invoke(null, enc(s));
                boolean good = s.equals(back);
                if (good) ok++;
                System.out.println((good ? "ok   " : "FAIL ") + s + "  ->  " + back);
            }
            // повторный вызов — проверяем кэш (тот же результат)
            String twice = (String) d.invoke(null, enc("cache-check"));
            System.out.println((twice.equals("cache-check") ? "ok   " : "FAIL ") + "cache path -> " + twice);
            System.out.println(ok == samples.length ? "DECRYPTOR LOADS + RUNS: ALL PASS" : "SOME FAILED");
        }
    }
}
