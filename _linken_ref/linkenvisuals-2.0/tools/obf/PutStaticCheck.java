import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.util.*;
import java.util.jar.*;

/**
 * Статически ловит баг «PUTSTATIC по нестатическому полю» (IncompatibleClassChangeError на линковке),
 * который LoadCheck пропускает для MC-зависимых классов. Для каждого класса собирает его собственные
 * поля и их флаги, затем проверяет каждый PUTSTATIC/GETSTATIC, чей owner == сам класс: поле обязано
 * быть ACC_STATIC. Работает без MC/Fabric в classpath.
 */
public class PutStaticCheck {
    public static void main(String[] args) throws Exception {
        String jar = args[0];
        int bad = 0, scanned = 0;
        try (JarFile jf = new JarFile(jar)) {
            Enumeration<JarEntry> en = jf.entries();
            while (en.hasMoreElements()) {
                JarEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) continue;
                String in = e.getName();
                if (!(in.startsWith("ru/method/") || in.startsWith("unkw/"))) continue;
                ClassNode cn = new ClassNode();
                new ClassReader(jf.getInputStream(e).readAllBytes()).accept(cn, ClassReader.SKIP_FRAMES);
                scanned++;
                Map<String, Integer> ownFields = new HashMap<>();
                for (FieldNode fn : cn.fields) ownFields.put(fn.name + " " + fn.desc, fn.access);
                for (MethodNode mn : cn.methods) {
                    if (mn.instructions == null) continue;
                    for (AbstractInsnNode insn = mn.instructions.getFirst(); insn != null; insn = insn.getNext()) {
                        if (insn instanceof FieldInsnNode f
                                && (f.getOpcode() == Opcodes.PUTSTATIC || f.getOpcode() == Opcodes.GETSTATIC)
                                && f.owner.equals(cn.name)) {
                            Integer acc = ownFields.get(f.name + " " + f.desc);
                            if (acc != null && (acc & Opcodes.ACC_STATIC) == 0) {
                                bad++;
                                System.out.println("!! " + cn.name + "." + f.name + " : "
                                        + (f.getOpcode() == Opcodes.PUTSTATIC ? "PUTSTATIC" : "GETSTATIC")
                                        + " по НЕстатическому полю (в " + mn.name + ")");
                            }
                        }
                    }
                }
            }
        }
        System.out.println("scanned=" + scanned + "  bad static-access to non-static field = " + bad);
        if (bad != 0) System.exit(1);
    }
}
