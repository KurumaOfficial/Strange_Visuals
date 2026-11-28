package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.platform.cursor.CursorType;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;

public final class aU {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = -1;
   public static final int d = 1;
   public static final int e = 0;
   public static final int f = 3;
   public static final int g = 192;
   public static final int h = 768;
   public static final int i = 3072;
   public static final int j = 4096;
   public static final int k = 8192;
   public static final int l = 0;
   public static final int m = 44;
   public static final int n = 52;
   public static final int o = 54;
   public static final int p = 45;
   public static final int q = 55;
   public static final int r = 56;
   public static final int s = 51;
   public static final int t = 46;
   public static final int u = 39;
   public static final int v = 30;
   public static final int w = 31;
   public static final int x = 32;
   public static final int y = 33;
   public static final int z = 34;
   public static final int A = 35;
   public static final int B = 36;
   public static final int C = 37;
   public static final int D = 38;
   public static final int E = 4;
   public static final int F = 5;
   public static final int G = 6;
   public static final int H = 7;
   public static final int I = 8;
   public static final int J = 9;
   public static final int K = 10;
   public static final int L = 11;
   public static final int M = 12;
   public static final int N = 13;
   public static final int O = 14;
   public static final int P = 15;
   public static final int Q = 16;
   public static final int R = 17;
   public static final int S = 18;
   public static final int T = 19;
   public static final int U = 20;
   public static final int V = 21;
   public static final int W = 22;
   public static final int X = 23;
   public static final int Y = 24;
   public static final int Z = 25;
   public static final int aa = 26;
   public static final int ab = 27;
   public static final int ac = 28;
   public static final int ad = 29;
   public static final int ae = 47;
   public static final int af = 49;
   public static final int ag = 48;
   public static final int ah = 53;
   public static final int ai = 100;
   public static final int aj = 50;
   public static final int ak = 41;
   public static final int al = 40;
   public static final int am = 43;
   public static final int an = 42;
   public static final int ao = 73;
   public static final int ap = 76;
   public static final int aq = 79;
   public static final int ar = 80;
   public static final int as = 81;
   public static final int at = 82;
   public static final int au = 75;
   public static final int av = 78;
   public static final int aw = 74;
   public static final int ax = 77;
   public static final int ay = 57;
   public static final int az = 71;
   public static final int aA = 83;
   public static final int aB = 70;
   public static final int aC = 72;
   public static final int aD = 58;
   public static final int aE = 59;
   public static final int aF = 60;
   public static final int aG = 61;
   public static final int aH = 62;
   public static final int aI = 63;
   public static final int aJ = 64;
   public static final int aK = 65;
   public static final int aL = 66;
   public static final int aM = 67;
   public static final int aN = 68;
   public static final int aO = 69;
   public static final int aP = 104;
   public static final int aQ = 105;
   public static final int aR = 106;
   public static final int aS = 107;
   public static final int aT = 108;
   public static final int aU = 109;
   public static final int aV = 110;
   public static final int aW = 111;
   public static final int aX = 112;
   public static final int aY = 113;
   public static final int aZ = 114;
   public static final int ba = 115;
   public static final int bb = 98;
   public static final int bc = 89;
   public static final int bd = 90;
   public static final int be = 91;
   public static final int bf = 92;
   public static final int bg = 93;
   public static final int bh = 94;
   public static final int bi = 95;
   public static final int bj = 96;
   public static final int bk = 97;
   public static final int bl = 99;
   public static final int bm = 84;
   public static final int bn = 85;
   public static final int bo = 86;
   public static final int bp = 87;
   public static final int bq = 88;
   public static final int br = 103;
   public static final int bs = 225;
   public static final int bt = 224;
   public static final int bu = 226;
   public static final int bv = 227;
   public static final int bw = 229;
   public static final int bx = 228;
   public static final int by = 230;
   public static final int bz = 231;
   public static final int bA = 101;
   public static final int bB = 1450;
   public static final int bC = 0;
   public static final int bD = 1;
   public static final int bE = 2;
   public static final int bF = 0;
   public static final int bG = 1;
   public static final int bH = 2;
   public static final int bI = 3;
   public static final int bJ = 4;
   public static final int bK = 5;
   public static final int bL = 6;
   public static final int bM = 7;
   public static final int bN = 7;
   public static final int bO = 0;
   public static final int bP = 1;
   public static final int bQ = 3;
   public static final int bR = 11;
   public static final int bS = 11;
   public static final int bT = 7;
   public static final int bU = 7;
   public static final int bV = 8;
   public static final int bW = 8;
   public static final int bX = 5;
   public static final int bY = 6;
   public static final int bZ = 9;
   public static final int ca = 10;
   public static final int cb = 4;
   public static final int cc = 290;
   private static final Int2ObjectMap<CursorType> cd;
   private static final int[] ce;
   private static final int[] cf;

   private aU() {
   }

   public static native int a(int var0);

   public static native int b(int var0);

   public static native int a(MouseButtonEvent var0);

   public static native int a(MouseButtonInfo var0);

   public static native char c(int var0);

   public static native int d(int var0);

   public static native int e(int var0);

   public static native int f(int var0);

   public static native int g(int var0);

   public static native int h(int var0);

   public static native int i(int var0);

   public static native boolean j(int var0);

   public static native boolean k(int var0);

   public static native int a();

   public static native String l(int var0);

   public static native String m(int var0);

   public static native double b();

   public static native double c();

   public static native void a(double var0, double var2);

   public static native CursorType n(int var0);

   public static native void o(int var0);

   public static native long p(int var0);

   public static native void a(long var0);

   public static native boolean d();

   public static native void e();

   private static native Window f();

   public static native int q(int var0);

   private static native int t(int var0);

   public static native int r(int var0);

   public static native int s(int var0);

   private static native int u(int var0);

   static {
      NativeMethodLookup.lookup(aU.class, 208);
      compiled$clinit$5e8b4e4a();
   }
}
