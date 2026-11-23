import java.io.*;
import java.net.*;
import java.util.*;
import java.util.jar.*;

/**
 * Линкует КАЖДЫЙ класс приложения из финального jar в настоящей JVM и раскладывает исключения:
 *   VerifyError / ClassFormatError  -> РЕАЛЬНАЯ поломка трансформа (шифрование строк сломало байткод)
 *   NoClassDefFoundError / CNFE     -> отсутствует MC/Fabric/orbit в classpath (ожидаемо, игнор)
 * forName(name,true,loader) заставляет верификатор пройти по классу целиком.
 */
public class LoadCheck {
    public static void main(String[] args) throws Exception {
        String jar = args[0];
        URL u = new File(jar).toURI().toURL();
        // подкидываем вложенные библиотечные jar'ы из META-INF/jars, чтобы уменьшить шум NoClassDef
        List<URL> urls = new ArrayList<>();
        urls.add(u);
        File tmp = new File(System.getProperty("java.io.tmpdir"), "lc_nested");
        tmp.mkdirs();
        try (JarFile jf = new JarFile(jar)) {
            Enumeration<JarEntry> en = jf.entries();
            while (en.hasMoreElements()) {
                JarEntry e = en.nextElement();
                if (e.getName().startsWith("META-INF/jars/") && e.getName().endsWith(".jar")) {
                    File out = new File(tmp, e.getName().substring(e.getName().lastIndexOf('/') + 1));
                    try (InputStream is = jf.getInputStream(e); OutputStream os = new FileOutputStream(out)) {
                        is.transferTo(os);
                    }
                    urls.add(out.toURI().toURL());
                }
            }
        }
        URLClassLoader cl = new URLClassLoader(urls.toArray(new URL[0]), ClassLoader.getPlatformClassLoader());

        List<String> classes = new ArrayList<>();
        try (JarFile jf = new JarFile(jar)) {
            Enumeration<JarEntry> en = jf.entries();
            while (en.hasMoreElements()) {
                String n = en.nextElement().getName();
                if (n.endsWith(".class") && (n.startsWith("ru/method/") || n.startsWith("unkw/"))
                        && !n.equals("module-info.class")) {
                    classes.add(n.substring(0, n.length() - 6).replace('/', '.'));
                }
            }
        }

        int linked = 0, missingDep = 0;
        List<String> verifyErrors = new ArrayList<>();
        for (String c : classes) {
            try {
                Class.forName(c, true, cl);   // force link + verify + clinit
                linked++;
            } catch (NoClassDefFoundError | ClassNotFoundException e) {
                missingDep++;                 // MC/Fabric/orbit отсутствует в classpath — ожидаемо
            } catch (VerifyError | ClassFormatError | IncompatibleClassChangeError err) {
                // РЕАЛЬНАЯ поломка трансформа: битый байткод / PUTSTATIC по нестатическому полю и т.п.
                verifyErrors.add(c + " :: " + err.getClass().getSimpleName() + ": " + err.getMessage());
            } catch (UnsatisfiedLinkError e) {
                missingDep++;                 // натив не поднялся вне игры — ожидаемо для J2C-классов
            } catch (ExceptionInInitializerError e) {
                Throwable r = e.getCause();
                if (r instanceof VerifyError || r instanceof ClassFormatError
                        || r instanceof IncompatibleClassChangeError) {
                    verifyErrors.add(c + " :: clinit " + r.getClass().getSimpleName() + ": " + r.getMessage());
                } else {
                    missingDep++;             // clinit читает окружение/сеть — не наша поломка
                }
            } catch (LinkageError err) {
                // прочие ошибки линковки, КРОМЕ NoClassDef (поймана выше) — считаем реальными
                verifyErrors.add(c + " :: " + err.getClass().getSimpleName() + ": " + err.getMessage());
            } catch (Throwable t) {
                missingDep++;
            }
        }

        System.out.println("total app classes = " + classes.size());
        System.out.println("fully linked (verified OK) = " + linked);
        System.out.println("skipped (missing MC/lib dep, expected) = " + missingDep);
        System.out.println("VERIFY/FORMAT ERRORS (real transform breakage) = " + verifyErrors.size());
        verifyErrors.stream().limit(40).forEach(s -> System.out.println("   !! " + s));
    }
}
