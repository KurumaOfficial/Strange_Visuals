package local.flower.offline;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.SymbolLookup;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class NativeClient implements ClientModInitializer {
   private static final Logger LOG = LoggerFactory.getLogger("FlowerOffline");
   private static final AtomicBoolean STARTED = new AtomicBoolean();
   private static final String CLIENT_HASH = "3a5e4f61882e304e7f7a3ee716092c67c523363d6c356b557e9ca8d008cdfc55";
   private static final String MAPPER_HASH = "728a23593d782bb25e3c3e74c3e8c8fdbcb8805daaf628e27d1297a59dd89c50";

   public void onInitializeClient() {
      LOG.info("Local client registered; waiting for the render loop.");
   }

   private static byte[] verify(Path var0, String var1) throws Exception {
      byte[] var2 = Files.readAllBytes(var0);
      String var3 = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var2));
      if (!var3.equals(var1)) {
         throw new IllegalStateException("Unexpected native library: " + var0);
      } else {
         return var2;
      }
   }

   public static void start() {
      if (STARTED.compareAndSet(false, true)) {
         try {
            try (Arena var0 = Arena.ofConfined()) {
               if (Boolean.getBoolean("flower.test.emptyRegistry")) {
                  EmptyRegistry.install();
               }

               Path var1 = Path.of(System.getProperty("flower.native.dir")).toAbsolutePath().normalize();
               Path var2 = var1.resolve("flower-map-helper.dll");
               verify(var2, "728a23593d782bb25e3c3e74c3e8c8fdbcb8805daaf628e27d1297a59dd89c50");
               byte[] var3 = verify(var1.resolve("client-offline.dll"), "3a5e4f61882e304e7f7a3ee716092c67c523363d6c356b557e9ca8d008cdfc55");
               System.load(var2.toString());
               Linker var4 = Linker.nativeLinker();
               SymbolLookup var5 = SymbolLookup.libraryLookup("kernel32.dll", var0);
               MethodHandle var6 = var4.downcallHandle(
                  var5.find("GetModuleHandleA").orElseThrow(), FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS)
               );
               MemorySegment var7 = (MemorySegment)var6.invokeExact((MemorySegment)var0.allocateUtf8String(var2.getFileName().toString()));
               if (var7.address() == 0L) {
                  throw new IllegalStateException("Mapper module was not found");
               }

               MemorySegment var8 = var0.allocate(var3.length, 16L);
               var8.copyFrom(MemorySegment.ofArray(var3));
               MemorySegment var9 = var0.allocate(24L, 8L);
               var9.set(ValueLayout.JAVA_LONG, 0L, var8.address());
               var9.set(ValueLayout.JAVA_LONG, 8L, var8.address() + var3.length);
               var9.set(ValueLayout.JAVA_LONG, 16L, var8.address() + var3.length);
               MethodHandle var10 = var4.downcallHandle(
                  MemorySegment.ofAddress(var7.address() + 11264L), FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS)
               );
               MemorySegment var11 = (MemorySegment)var10.invokeExact((MemorySegment)var9);
               if (var11.address() == 0L) {
                  throw new IllegalStateException("Native mapping failed");
               }

               LOG.info("Local native image mapped at 0x{}; no launch ticket supplied.", Long.toUnsignedString(var11.address(), 16));
            }
         } catch (Throwable var14) {
            throw new IllegalStateException("Cannot initialize the local native client", var14);
         }
      }
   }
}
