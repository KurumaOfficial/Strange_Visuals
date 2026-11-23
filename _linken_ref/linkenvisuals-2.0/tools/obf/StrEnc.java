import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.util.CheckClassAdapter;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import java.util.zip.ZipEntry;

/**
 * Пост-ProGuard шифровальщик строковых констант для LinkenVisuals.
 *
 * Закрывает утечку plaintext (URL, команды, пути пакетов, намёки логики), которую ProGuard
 * оставляет: он переименовывает имена, но строки в пуле констант — открытым текстом.
 *
 * Три источника строк:
 *   1. LDC String в теле метода         -> LDC(enc) + INVOKESTATIC decrypt
 *   2. ConstantValue у static final String -> атрибут снимается, поле инициализируется в <clinit>
 *   3. (indy makeConcatWithConstants — НЕ трогаем: это в аргументах bootstrap, в основном логи)
 *
 * Пропускается:
 *   - миксины (@Mixin или классы из *.mixins.json) — их читает mixin-процессор, аннотации не трогаем;
 *   - библиотеки (всё вне ru/method/ и unkw/);
 *   - сам класс-дешифратор.
 *
 * Дешифратор: позиционный XOR + кэш ConcurrentHashMap (строка расшифровывается один раз,
 * дальше — lookup, чтобы не бить по FPS в рендер-циклах). Идентичный текст -> идентичный шифр -> дедуп.
 *
 * Fail-safe: класс, который не удалось трансформировать, копируется байт-в-байт.
 */
public final class StrEnc {

    // Ключ и шаг XOR. Симметрично, позиция внутри строки.
    static final int KEY = 0x5C3A;
    static final int STEP = 0x1F;

    static final String DEC_OWNER = "ru/method/linkenvisuals/obf/zz";
    static final String DEC_NAME = "d";
    static final String DEC_DESC = "(Ljava/lang/String;)Ljava/lang/String;";

    static int classesTouched = 0, ldcEnc = 0, fieldEnc = 0, skippedMixin = 0, failed = 0, copiedLib = 0, oversize = 0;

    /** CONSTANT_Utf8 в class-файле — Modified UTF-8, максимум 65535 байт. Шифр может раздуть ASCII
     *  (1 байт) до 2–3 байт на символ, поэтому крупные blob'ы оставляем как есть (это ассеты, не логика). */
    static boolean tooBig(String s) {
        long bytes = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 0x0001 && c <= 0x007F) bytes += 1;
            else if (c == 0 || c <= 0x07FF) bytes += 2;
            else bytes += 3;
            if (bytes > 65000) return true;
        }
        return false;
    }

    /** Классы, уходящие в нативную виртуализацию J2C: их строки НЕ шифруем, иначе нативный код
     *  должен звать Java-дешифратор — это ломает проверенный путь. Internal-имена (obf/lg …). */
    static final Set<String> SKIP_NATIVE = new HashSet<>();

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Usage: StrEnc <inputJar> <outputJar> [skipInternalName ...]");
            System.exit(2);
        }
        Path in = Path.of(args[0]);
        Path out = Path.of(args[1]);
        for (int i = 2; i < args.length; i++) SKIP_NATIVE.add(args[i].replace('.', '/'));

        // 1) self-test шифра до всякой работы
        selfTest();

        // 2) собрать имена миксин-классов из json-конфигов
        Set<String> mixinClasses = new HashSet<>();
        try (JarFile jf = new JarFile(in.toFile())) {
            Enumeration<JarEntry> en = jf.entries();
            while (en.hasMoreElements()) {
                JarEntry e = en.nextElement();
                if (e.getName().endsWith(".mixins.json") || e.getName().endsWith("mixins.json")) {
                    String txt = new String(jf.getInputStream(e).readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
                    collectMixins(txt, mixinClasses);
                }
            }
        }
        System.out.println("[strenc] mixin classes from configs: " + mixinClasses.size());

        List<String> verifyErrors = new ArrayList<>();

        try (JarFile jf = new JarFile(in.toFile());
             JarOutputStream jos = new JarOutputStream(new BufferedOutputStream(Files.newOutputStream(out)))) {

            // сначала — дешифратор
            writeEntry(jos, DEC_OWNER + ".class", genDecryptor());

            Enumeration<JarEntry> en = jf.entries();
            while (en.hasMoreElements()) {
                JarEntry e = en.nextElement();
                String name = e.getName();
                if (e.isDirectory()) continue;
                byte[] data = jf.getInputStream(e).readAllBytes();

                if (!name.endsWith(".class")) {          // ресурсы — как есть
                    writeEntry(jos, name, data);
                    continue;
                }
                String internal = name.substring(0, name.length() - 6);
                if (!isApp(internal) || internal.equals(DEC_OWNER) || SKIP_NATIVE.contains(internal)) {
                    copiedLib++;
                    writeEntry(jos, name, data);
                    continue;
                }

                byte[] outData;
                try {
                    outData = transform(data, mixinClasses);
                    // структурная верификация результата
                    String err = verify(outData);
                    if (err != null) {
                        verifyErrors.add(internal + " :: " + err.split("\n")[0]);
                        failed++;
                        outData = data;                  // откат на оригинал
                    }
                } catch (Throwable t) {
                    failed++;
                    verifyErrors.add(internal + " :: EXC " + t);
                    outData = data;                      // fail-safe
                }
                writeEntry(jos, name, outData);
            }
        }

        System.out.println("[strenc] classes touched=" + classesTouched
                + " ldc-encrypted=" + ldcEnc + " field-consts=" + fieldEnc
                + " oversize-skipped=" + oversize
                + " mixins-skipped=" + skippedMixin + " libs-copied=" + copiedLib
                + " failed(copied raw)=" + failed);
        if (!verifyErrors.isEmpty()) {
            System.out.println("[strenc] VERIFY FAILURES (left as original):");
            verifyErrors.stream().limit(20).forEach(s -> System.out.println("   " + s));
        }
        System.out.println("[strenc] OK -> " + out);
    }

    static boolean isApp(String internal) {
        return internal.startsWith("ru/method/") || internal.startsWith("unkw/");
    }

    // --- трансформ одного класса ---
    static byte[] transform(byte[] data, Set<String> mixinClasses) {
        ClassNode cn = new ClassNode();
        new ClassReader(data).accept(cn, 0);

        if (isMixin(cn, mixinClasses)) { skippedMixin++; return data; }

        boolean changed = false;

        // 2) ConstantValue у String-полей. КРИТИЧНО: PUTSTATIC можно эмитить ТОЛЬКО по статическому
        //    полю, иначе IncompatibleClassChangeError "Expected static field" на линковке класса.
        //    Нестатическое final-поле с ConstantValue (ProGuard такие оставляет) реально
        //    инициализируется putfield'ом в конструкторе — а его LDC мы уже зашифровали в блоке (1),
        //    поэтому переинициализировать не нужно; просто снимаем ConstantValue (JVM его для
        //    нестатических полей и так игнорирует), чтобы убрать plaintext из пула.
        List<String[]> constFields = new ArrayList<>(); // {name, desc, plaintext} — ТОЛЬКО static
        for (FieldNode fn : cn.fields) {
            if (fn.value instanceof String s && "Ljava/lang/String;".equals(fn.desc)
                    && !s.isEmpty() && !tooBig(enc(s))) {
                if ((fn.access & Opcodes.ACC_STATIC) != 0) {
                    constFields.add(new String[]{fn.name, fn.desc, s});
                }
                fn.value = null;   // снять ConstantValue
                changed = true;
            }
        }

        // 1) LDC String в телах методов
        for (MethodNode mn : cn.methods) {
            if (mn.instructions == null) continue;
            for (AbstractInsnNode insn = mn.instructions.getFirst(); insn != null; insn = insn.getNext()) {
                if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String s && !s.isEmpty()) {
                    String e = enc(s);
                    if (tooBig(e)) { oversize++; continue; } // огромный blob: шифр раздул бы MUTF-8 за лимит
                    ldc.cst = e;
                    mn.instructions.insert(ldc, new MethodInsnNode(
                            Opcodes.INVOKESTATIC, DEC_OWNER, DEC_NAME, DEC_DESC, false));
                    ldcEnc++;
                    changed = true;
                }
            }
        }

        // 2b) переинициализация const-полей в <clinit>
        if (!constFields.isEmpty()) {
            MethodNode clinit = null;
            for (MethodNode mn : cn.methods) {
                if (mn.name.equals("<clinit>") && mn.desc.equals("()V")) { clinit = mn; break; }
            }
            if (clinit == null) {
                clinit = new MethodNode(Opcodes.ACC_STATIC, "<clinit>", "()V", null, null);
                clinit.instructions.add(new InsnNode(Opcodes.RETURN));
                cn.methods.add(clinit);
            }
            InsnList init = new InsnList();
            for (String[] f : constFields) {
                init.add(new LdcInsnNode(enc(f[2])));
                init.add(new MethodInsnNode(Opcodes.INVOKESTATIC, DEC_OWNER, DEC_NAME, DEC_DESC, false));
                init.add(new FieldInsnNode(Opcodes.PUTSTATIC, cn.name, f[0], f[1]));
                fieldEnc++;
            }
            clinit.instructions.insert(init); // в самое начало — до любых меток
            changed = true;
        }

        if (!changed) return data;
        classesTouched++;

        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        return cw.toByteArray();
    }

    static boolean isMixin(ClassNode cn, Set<String> mixinClasses) {
        if (mixinClasses.contains(cn.name)) return true;
        return hasMixinAnno(cn.visibleAnnotations) || hasMixinAnno(cn.invisibleAnnotations);
    }

    static boolean hasMixinAnno(List<AnnotationNode> anns) {
        if (anns == null) return false;
        for (AnnotationNode a : anns) {
            if (a.desc != null && a.desc.startsWith("Lorg/spongepowered/asm/mixin/")) return true;
        }
        return false;
    }

    // --- шифр (должен совпадать с дешифратором) ---
    static String enc(String s) {
        char[] c = s.toCharArray();
        for (int i = 0; i < c.length; i++) {
            c[i] = (char) ((c[i] ^ (KEY + i * STEP)) & 0xFFFF);
        }
        return new String(c);
    }

    static String dec(String s) { return enc(s); } // XOR симметричен

    static void selfTest() {
        String[] t = {"https://t.me/linkenvisuals", "settings.streamermode.donate",
                "ru.vidtu.ias.IASFabric", "", "a", "§бВЛАДЕЛЕС", "/ah search"};
        for (String s : t) {
            if (!dec(enc(s)).equals(s)) throw new AssertionError("cipher round-trip failed: " + s);
        }
        System.out.println("[strenc] cipher self-test OK");
    }

    // --- генерация класса-дешифратора с кэшем ---
    static byte[] genDecryptor() {
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS | ClassWriter.COMPUTE_FRAMES);
        cw.visit(Opcodes.V21, Opcodes.ACC_PUBLIC | Opcodes.ACC_FINAL, DEC_OWNER, null, "java/lang/Object", null);

        // static final Map C = new ConcurrentHashMap();
        cw.visitField(Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL,
                "C", "Ljava/util/Map;", null, null).visitEnd();

        MethodVisitor ci = cw.visitMethod(Opcodes.ACC_STATIC, "<clinit>", "()V", null, null);
        ci.visitTypeInsn(Opcodes.NEW, "java/util/concurrent/ConcurrentHashMap");
        ci.visitInsn(Opcodes.DUP);
        ci.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/util/concurrent/ConcurrentHashMap", "<init>", "()V", false);
        ci.visitFieldInsn(Opcodes.PUTSTATIC, DEC_OWNER, "C", "Ljava/util/Map;");
        ci.visitInsn(Opcodes.RETURN);
        ci.visitMaxs(0, 0);
        ci.visitEnd();

        // public static String d(String e)
        MethodVisitor m = cw.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, DEC_NAME, DEC_DESC, null, null);
        m.visitCode();
        // String hit = (String) C.get(e); if (hit != null) return hit;
        m.visitFieldInsn(Opcodes.GETSTATIC, DEC_OWNER, "C", "Ljava/util/Map;");
        m.visitVarInsn(Opcodes.ALOAD, 0);
        m.visitMethodInsn(Opcodes.INVOKEINTERFACE, "java/util/Map", "get",
                "(Ljava/lang/Object;)Ljava/lang/Object;", true);
        m.visitTypeInsn(Opcodes.CHECKCAST, "java/lang/String");
        m.visitVarInsn(Opcodes.ASTORE, 1);
        Label miss = new Label();
        m.visitVarInsn(Opcodes.ALOAD, 1);
        m.visitJumpInsn(Opcodes.IFNULL, miss);
        m.visitVarInsn(Opcodes.ALOAD, 1);
        m.visitInsn(Opcodes.ARETURN);
        m.visitLabel(miss);
        // char[] a = e.toCharArray();
        m.visitVarInsn(Opcodes.ALOAD, 0);
        m.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/String", "toCharArray", "()[C", false);
        m.visitVarInsn(Opcodes.ASTORE, 2);
        // for (int i=0;i<a.length;i++) a[i]=(char)((a[i]^(KEY+i*STEP))&0xFFFF);
        m.visitInsn(Opcodes.ICONST_0);
        m.visitVarInsn(Opcodes.ISTORE, 3);
        Label loop = new Label(), end = new Label();
        m.visitLabel(loop);
        m.visitVarInsn(Opcodes.ILOAD, 3);
        m.visitVarInsn(Opcodes.ALOAD, 2);
        m.visitInsn(Opcodes.ARRAYLENGTH);
        m.visitJumpInsn(Opcodes.IF_ICMPGE, end);
        m.visitVarInsn(Opcodes.ALOAD, 2);
        m.visitVarInsn(Opcodes.ILOAD, 3);
        m.visitVarInsn(Opcodes.ALOAD, 2);
        m.visitVarInsn(Opcodes.ILOAD, 3);
        m.visitInsn(Opcodes.CALOAD);
        // (KEY + i*STEP)
        m.visitLdcInsn(KEY);
        m.visitVarInsn(Opcodes.ILOAD, 3);
        m.visitLdcInsn(STEP);
        m.visitInsn(Opcodes.IMUL);
        m.visitInsn(Opcodes.IADD);
        m.visitInsn(Opcodes.IXOR);
        m.visitLdcInsn(0xFFFF);
        m.visitInsn(Opcodes.IAND);
        m.visitInsn(Opcodes.I2C);
        m.visitInsn(Opcodes.CASTORE);
        m.visitIincInsn(3, 1);
        m.visitJumpInsn(Opcodes.GOTO, loop);
        m.visitLabel(end);
        // String r = new String(a);
        m.visitTypeInsn(Opcodes.NEW, "java/lang/String");
        m.visitInsn(Opcodes.DUP);
        m.visitVarInsn(Opcodes.ALOAD, 2);
        m.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/String", "<init>", "([C)V", false);
        m.visitVarInsn(Opcodes.ASTORE, 4);
        // C.put(e, r); return r;
        m.visitFieldInsn(Opcodes.GETSTATIC, DEC_OWNER, "C", "Ljava/util/Map;");
        m.visitVarInsn(Opcodes.ALOAD, 0);
        m.visitVarInsn(Opcodes.ALOAD, 4);
        m.visitMethodInsn(Opcodes.INVOKEINTERFACE, "java/util/Map", "put",
                "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
        m.visitInsn(Opcodes.POP);
        m.visitVarInsn(Opcodes.ALOAD, 4);
        m.visitInsn(Opcodes.ARETURN);
        m.visitMaxs(0, 0);
        m.visitEnd();

        cw.visitEnd();
        return cw.toByteArray();
    }

    // --- утилиты ---
    /**
     * Структурная проверка БЕЗ data-flow: ловит битые операнды/опкоды/порядок визитов, не требуя
     * classpath. Полный анализатор типов бесполезен без MC/Fabric в classpath (он валит любой класс,
     * ссылающийся на net.minecraft.*), а сам трансформ frame-нейтрален — семантику кадров он не рушит.
     * Финальная гарантия — J2C-верификатор ниже по пайплайну и запуск игры.
     */
    static String verify(byte[] data) {
        try {
            ClassReader cr = new ClassReader(data);
            cr.accept(new CheckClassAdapter(new ClassWriter(0), false), 0);
            return null;
        } catch (Throwable t) {
            return "structural: " + t;
        }
    }

    static void collectMixins(String json, Set<String> out) {
        String pkg = extract(json, "\"package\"");
        for (String key : new String[]{"\"mixins\"", "\"client\"", "\"server\""}) {
            int k = json.indexOf(key);
            if (k < 0) continue;
            int lb = json.indexOf('[', k), rb = json.indexOf(']', lb);
            if (lb < 0 || rb < 0) continue;
            for (String part : json.substring(lb + 1, rb).split(",")) {
                String cls = part.trim().replaceAll("^\"|\"$", "").trim();
                if (cls.isEmpty()) continue;
                String fq = (pkg == null ? cls : pkg + "." + cls).replace('.', '/');
                out.add(fq);
            }
        }
    }

    static String extract(String json, String key) {
        int k = json.indexOf(key);
        if (k < 0) return null;
        int c = json.indexOf(':', k), q1 = json.indexOf('"', c + 1), q2 = json.indexOf('"', q1 + 1);
        if (q1 < 0 || q2 < 0) return null;
        return json.substring(q1 + 1, q2);
    }

    static void writeEntry(JarOutputStream jos, String name, byte[] data) throws IOException {
        ZipEntry ze = new ZipEntry(name);
        jos.putNextEntry(ze);
        jos.write(data);
        jos.closeEntry();
    }
}
