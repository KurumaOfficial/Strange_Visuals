package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.util.crash.CrashException;

public final class MioType0096 {
   private final List m$$FOK2RzWlOohlmEKKmtHFl1py0BERy1onKlHfAMOcvKbg6kIHreLyIiktMGtCJbbr1mRskq07WaOhH3CaGjKEiGrPfQWYHH7U1;
   private final int m$$P0mEnY2nrFt41E8xLd1JNErAKnNWi1Epy12F5YNrlriVyw8ij0DMQ4XSz2Fmr0EiUJ1TOtou2XVdjIu2szyXLgxIuIvmU9WVM;
   private final int m$$BWsHe4wFimEln1l4GeV1pxSKgouylhDNhir1iQhPqH2fNYCq5vKbKVskV5qc1IK6SwQTrMh1H896bMBBW23QppSucnG9IoS9J;

   public MioType0096(int var1) {
      this(1000, var1);
   }

   public MioType0096(int var1, int var2) {
      ArrayList var3 = new ArrayList();
      this.m$$FOK2RzWlOohlmEKKmtHFl1py0BERy1onKlHfAMOcvKbg6kIHreLyIiktMGtCJbbr1mRskq07WaOhH3CaGjKEiGrPfQWYHH7U1 = Collections.synchronizedList(var3);
      this.m$$P0mEnY2nrFt41E8xLd1JNErAKnNWi1Epy12F5YNrlriVyw8ij0DMQ4XSz2Fmr0EiUJ1TOtou2XVdjIu2szyXLgxIuIvmU9WVM = var1;
      this.m$$BWsHe4wFimEln1l4GeV1pxSKgouylhDNhir1iQhPqH2fNYCq5vKbKVskV5qc1IK6SwQTrMh1H896bMBBW23QppSucnG9IoS9J = var2;
   }

   public void m$$tdY8I8VEXuURv5806kZDbtRyb0mvppDGbJbSQC1zobdxFxS5owIX4VbUQDcRgmcrqoPCgWo5JBs7ONELmzLtCXSy8cLaKWrPH(int var1) {
      List var10000 = this.m$$FOK2RzWlOohlmEKKmtHFl1py0BERy1onKlHfAMOcvKbg6kIHreLyIiktMGtCJbbr1mRskq07WaOhH3CaGjKEiGrPfQWYHH7U1;
      long var2 = System.currentTimeMillis();
      Long var5 = var2;
      List var4 = var10000;
      var4.add(var5);
   }

   public boolean m$$b4EgApKwtKDWGVRaNxOCRQgSORKiHUng67i8xxF30aMu5fhoImPcxBJjfeqzkcuhaQw2HU2aQNMZczJlJgomy4j9UUtmAHZCD(int var1) {
      List var2 = this.m$$FOK2RzWlOohlmEKKmtHFl1py0BERy1onKlHfAMOcvKbg6kIHreLyIiktMGtCJbbr1mRskq07WaOhH3CaGjKEiGrPfQWYHH7U1;
      return var2.size() > this.m$$BWsHe4wFimEln1l4GeV1pxSKgouylhDNhir1iQhPqH2fNYCq5vKbKVskV5qc1IK6SwQTrMh1H896bMBBW23QppSucnG9IoS9J;
   }

   public void m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(int var1) {
      List var10000 = this.m$$FOK2RzWlOohlmEKKmtHFl1py0BERy1onKlHfAMOcvKbg6kIHreLyIiktMGtCJbbr1mRskq07WaOhH3CaGjKEiGrPfQWYHH7U1;
      Predicate<Long> lambdaLocal3 = var1x -> {
         long var10000x = System.currentTimeMillis();
         Long var2x = var1x;
         return var10000x > var2x + this.m$$P0mEnY2nrFt41E8xLd1JNErAKnNWi1Epy12F5YNrlriVyw8ij0DMQ4XSz2Fmr0EiUJ1TOtou2XVdjIu2szyXLgxIuIvmU9WVM;
      };
      List var2 = var10000;
      var2.removeIf(lambdaLocal3);
   }

   public void m$$ZjnD8LJGoeO306uf3T3ys6KJSQRIo7xjYrEr9K2491fHQSTtUknlSyIPSCTIwx43lqxnww8tKlh6sXzlzRrbk78pEvXukt0P5(int var1) {
      List var2 = this.m$$FOK2RzWlOohlmEKKmtHFl1py0BERy1onKlHfAMOcvKbg6kIHreLyIiktMGtCJbbr1mRskq07WaOhH3CaGjKEiGrPfQWYHH7U1;
      var2.clear();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
