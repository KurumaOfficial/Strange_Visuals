package local.flower.offline;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.SymbolLookup;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import org.slf4j.LoggerFactory;

final class EmptyRegistry {
   private static final Arena ARENA = Arena.ofShared();

   private static MemorySegment wide(String var0) {
      return ARENA.allocate((var0 + "\u0000").getBytes(StandardCharsets.UTF_16LE).length, 2L)
         .copyFrom(MemorySegment.ofArray((var0 + "\u0000").getBytes(StandardCharsets.UTF_16LE)));
   }

   static void install() throws Throwable {
      Linker var0 = Linker.nativeLinker();
      SymbolLookup var1 = SymbolLookup.libraryLookup("advapi32.dll", ARENA);
      MethodHandle var2 = var0.downcallHandle(
         var1.find("RegCreateKeyExW").orElseThrow(),
         FunctionDescriptor.of(
            ValueLayout.JAVA_INT,
            ValueLayout.ADDRESS,
            ValueLayout.ADDRESS,
            ValueLayout.JAVA_INT,
            ValueLayout.ADDRESS,
            ValueLayout.JAVA_INT,
            ValueLayout.JAVA_INT,
            ValueLayout.ADDRESS,
            ValueLayout.ADDRESS,
            ValueLayout.ADDRESS
         )
      );
      MethodHandle var3 = var0.downcallHandle(
         var1.find("RegOverridePredefKey").orElseThrow(), FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS, ValueLayout.ADDRESS)
      );
      MethodHandle var4 = var0.downcallHandle(var1.find("RegCloseKey").orElseThrow(), FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS));
      MethodHandle var5 = var0.downcallHandle(
         var1.find("RegDeleteTreeW").orElseThrow(), FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS, ValueLayout.ADDRESS)
      );
      MemorySegment var6 = MemorySegment.ofAddress(-2147483647L);
      MemorySegment var7 = wide("Software\\WhiteLord\\FlowerOfflineTests\\" + UUID.randomUUID());
      MemorySegment var8 = ARENA.allocate(ValueLayout.ADDRESS);
      MemorySegment var9 = ARENA.allocate(ValueLayout.JAVA_INT);
      int var10 = (int)var2.invokeExact(
         (MemorySegment)var6,
         (MemorySegment)var7,
         (int)0,
         (MemorySegment)MemorySegment.NULL,
         (int)1,
         (int)983103,
         (MemorySegment)MemorySegment.NULL,
         (MemorySegment)var8,
         (MemorySegment)var9
      );
      if (var10 != 0) {
         throw new IllegalStateException("Cannot create isolated registry: " + var10);
      } else {
         MemorySegment var11 = var8.get(ValueLayout.ADDRESS, 0L);
         int var12 = (int)var3.invokeExact((MemorySegment)var6, (MemorySegment)var11);
         if (var12 != 0) {
            throw new IllegalStateException("Cannot isolate registry: " + var12);
         } else {
            LoggerFactory.getLogger("FlowerOffline").info("TEST: HKCU redirected to a new empty process-local registry view.");
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
               try {
                  int var6x = (int)var3.invokeExact((MemorySegment)var6, (MemorySegment)MemorySegment.NULL);
                  int var7x = (int)var4.invokeExact((MemorySegment)var11);
                  int var8x = (int)var5.invokeExact((MemorySegment)var6, (MemorySegment)var7);
               } catch (Throwable var9x) {
               }
            }, "flower-registry-cleanup"));
         }
      }
   }
}
