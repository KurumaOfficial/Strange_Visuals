package pulse.utils.net;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class ApiRouter {
   private static final String[] a = new String[]{
      "ruapi.pulsevisuals.pro",
      "euapi.pulsevisuals.pro",
      "api.pulsevisuals.pro",
      "testapi.pulsevisuals.pro",
      "testapi2.pulsevisuals.pro",
      "testapi3.pulsevisuals.pro"
   };
   private static final int b = 1500;
   private static final int c = 443;
   private static volatile List<String> d = null;
   private static final Object e = new Object();

   private ApiRouter() {
   }

   public static List<String> a() {
      if (d == null) {
         synchronized (e) {
            if (d == null) {
               d = a(1500);
            }
         }
      }

      return d;
   }

   public static String b() {
      return a().get(0);
   }

   private static List<String> a(int timeoutMillis) {
      ExecutorService probeExecutor = Executors.newFixedThreadPool(a.length, task -> {
         Thread probeThread = new Thread(task, "api-probe");
         probeThread.setDaemon(true);
         return probeThread;
      });
      ArrayList<Future<long[]>> pendingProbes = new ArrayList<>();

      for (int hostIndex = 0; hostIndex < a.length; hostIndex++) {
         int probeIndex = hostIndex;
         String host = a[hostIndex];
         pendingProbes.add(probeExecutor.submit(() -> {
            long startNanos = System.nanoTime();
            try {
               long[] result;
               try (Socket socket = new Socket()) {
                  socket.connect(new InetSocketAddress(host, 443), timeoutMillis);
                  long latencyMillis = (System.nanoTime() - startNanos) / 1000000L;
                  result = new long[]{probeIndex, latencyMillis};
               }
               return result;
            } catch (IOException exception) {
               return new long[]{probeIndex, -1L};
            }
         }));
      }

      ArrayList<long[]> probeResults = new ArrayList<>();
      for (Future<long[]> pendingProbe : pendingProbes) {
         try {
            probeResults.add(pendingProbe.get(timeoutMillis + 1000L, TimeUnit.MILLISECONDS));
         } catch (Exception exception) {
         }
      }

      probeExecutor.shutdownNow();
      probeResults.sort((left, right) -> {
         boolean leftFailed = left[1] < 0L;
         boolean rightFailed = right[1] < 0L;
         if (leftFailed && rightFailed) {
            return 0;
         } else if (leftFailed) {
            return 1;
         } else {
            return rightFailed ? -1 : Long.compare(left[1], right[1]);
         }
      });
      ArrayList<String> apiUrls = new ArrayList<>();
      for (long[] result : probeResults) {
         if (result[1] >= 0L) {
            apiUrls.add("https://" + a[(int)result[0]] + "/api");
         }
      }
      if (apiUrls.isEmpty()) {
         for (String host : a) {
            apiUrls.add("https://" + host + "/api");
         }
      }
      return apiUrls;
   }
}
