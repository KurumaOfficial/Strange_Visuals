package me.mioclient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.crash.CrashException;

public final class MioType0857 implements MioContract1416 {
   private static boolean m$$02lyiw9Z9dtWz4fR89gTIIsf7J2kZNjPdiqCntkbNGZ5X7q3M6ziwdpdAR31UNEI6RrOQDbyD03S1l2J5UeTIgb3kDj24lA9p = false;
   private static List m$$70Nyi9yK71S1NVJWANuszgDCdHblXDcv9hxF3IqjBHPxVd8d1dttexbotTyCqKFW7JHilbl6i5ZE66ufIecHpSMyWfMRapMZW;
   private static int protectionSeed = 2073353644;
   private static final Object[] c;
   private static final String[] d;

   private MioType0857() {
      throw new AssertionError();
   }

   public static List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      DrawContext var0, List var1, Optional var2
   ) {
      m$$02lyiw9Z9dtWz4fR89gTIIsf7J2kZNjPdiqCntkbNGZ5X7q3M6ziwdpdAR31UNEI6RrOQDbyD03S1l2J5UeTIgb3kDj24lA9p = true;
      byte var8 = 0;
      byte var7 = 0;
      Optional var6 = var2;
      List var5 = var1;
      TextRenderer var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer;
      DrawContext var3 = var0;
      var3.drawTooltip(var4, var5, var6, var7, var8);
      m$$02lyiw9Z9dtWz4fR89gTIIsf7J2kZNjPdiqCntkbNGZ5X7q3M6ziwdpdAR31UNEI6RrOQDbyD03S1l2J5UeTIgb3kDj24lA9p = false;
      return m$$70Nyi9yK71S1NVJWANuszgDCdHblXDcv9hxF3IqjBHPxVd8d1dttexbotTyCqKFW7JHilbl6i5ZE66ufIecHpSMyWfMRapMZW == null
         ? new ArrayList()
         : new ArrayList(m$$70Nyi9yK71S1NVJWANuszgDCdHblXDcv9hxF3IqjBHPxVd8d1dttexbotTyCqKFW7JHilbl6i5ZE66ufIecHpSMyWfMRapMZW);
   }

   public static boolean m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn(int var0) {
      return m$$02lyiw9Z9dtWz4fR89gTIIsf7J2kZNjPdiqCntkbNGZ5X7q3M6ziwdpdAR31UNEI6RrOQDbyD03S1l2J5UeTIgb3kDj24lA9p;
   }

   public static void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(List var0, int var1) {
      m$$70Nyi9yK71S1NVJWANuszgDCdHblXDcv9hxF3IqjBHPxVd8d1dttexbotTyCqKFW7JHilbl6i5ZE66ufIecHpSMyWfMRapMZW = var0;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      Object[] var0 = new Object[]{
         "b\bx^z>l\u0001?V}%!\u0000r\u0017V\u0012x(3_Xg@\u0000\u0013\u0000\u007f\u0016`\t\u0007U]i9*2Xj\u0000}Z!G&?m\u001e>eZ\u0014A\u000b0tQ\u001eMZ#YQ\u001eW)1Yr\u0002|\f\u0002tR\u0006J\u001a?\u000b^\u0018^\u000f=rYf=\n>e%\b{=\u001c_t7;8a~_4[T\u0013~R",
         long.class,
         int.class,
         "Izl\u0016%CIz{J)LS1{T)YT@+\u000bz",
         "W\u001d\u0013'AHW\u001d\u0004{MGMV\u0004eMRJ'T;\u001b",
         "$i\b>!4:a\u0012qC(=|",
         "t6\fKK\u0004j>\u0016\u0004*\u0001j>\u0015D\u0004\u001d",
         void.class,
         "\\\u000fm\u00152?W\u0000|ZS1\\\u000bx\u0000",
         "Um=9]tQav76`\u0002r,:ZRQ2tf\u0006\u0005T55,KhT3);6>\u001ep*4]t\u001d2r]\n|\u0015>}!ZiPgLdO;\u00014| F~\u0003\u000eu$\bkU>1-Mio3&\"\fw\u001104>[\u0005",
         "\u000b=\u0015Uo\t\u0012/\u0013;D=\u0018\u001e:Z}\u0016\u0003r1\u0006/\u0007 \u0010/\u0004O \u0007+\u0010^.D (\u0019J.  u\u000brM\b>\u001fVDO0-&\u0000Fr;^%Wu{7\u0007\u0000\u0011wl \u000f\u00127cm&0~!\u007fs9_-\u0011IxE#(6kP\u0017Y\u001e0{}3'?R{f\u0019,\u000fk\u0002-\u0005\u0002w\u0011_x\u0019\u0010ORB(\u0017Z\u007f\u0016Km\u0015`"
      };
      c = var0;
      String[] var1 = new String[11];
      var1[1] = "java/lang/Long";
      var1[2] = "java/lang/Integer";
      var1[7] = "java/lang/Void";
      d = var1;
   }
}
