package me.mioclient;

import java.util.function.Consumer;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;

public class MioType0206 {
   private BlockPos pos;
   private BlockPos m$$lldyr5KepFnbRv9I5g1Vlsn80CC9H9uy0eupoir9ZmMXNYaoPEEykhZvqhfJYfTZSECNVDiwdbxZpKqW8KZGItIrF6IAkHKzu;
   private boolean m$$HbmMOoYKoGJ6MmDXErDRUJq8FuQFQhpdMtI3QTSn3B72btCAjbaQVqtkW6Pf4PvCWtGbSqIdHXxgI5rJUr3pU0aJvFPXuSs3J;
   private int m$$MmnYF5FUHUW4pYQxiOVicjP6m5DwMoMzceg0cO1GZpLYFBs4YWMqy3aYIBmebg0wuv3v3M7Gkm9X01wlMT3hBt1hgw9TTaS7Q;
   private static int protectionSeed = 1412117735;
   private static final long[] a;
   private static final Integer[] b;
   private static final Object[] c;
   private static final String[] d;

   public void reset(int var1) {
      this.pos = null;
      this.m$$HbmMOoYKoGJ6MmDXErDRUJq8FuQFQhpdMtI3QTSn3B72btCAjbaQVqtkW6Pf4PvCWtGbSqIdHXxgI5rJUr3pU0aJvFPXuSs3J = false;
   }

   public void m$$RpiCKCnwSofbLh1JqdDvtEQpHUfMZIXV255cOY9H9vqwmwss6QdRE5zcoKoWv6qvql7xfQUaFKsHapHWxUln8PTUt2JZtA49z(int var1) {
      this.m$$HbmMOoYKoGJ6MmDXErDRUJq8FuQFQhpdMtI3QTSn3B72btCAjbaQVqtkW6Pf4PvCWtGbSqIdHXxgI5rJUr3pU0aJvFPXuSs3J = true;
   }

   public boolean m$$xXqeNuVZqsmT21Vx94YtjMbXwiOOEtG0rx7T33zzHGI9Zdz5Zg5qJkjwjKFubyGBSfRMf2fNyRRGBfbSoXHCl4PdngVO1myN3(int var1) {
      return this.m$$HbmMOoYKoGJ6MmDXErDRUJq8FuQFQhpdMtI3QTSn3B72btCAjbaQVqtkW6Pf4PvCWtGbSqIdHXxgI5rJUr3pU0aJvFPXuSs3J;
   }

   public BlockPos m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(int var1) {
      return this.pos;
   }

   public void m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(BlockPos var1, int var2) {
      this.pos = var1;
   }

   public BlockPos m$$0ZKFxqHvHlYAWxU6TrnvD4BnyWuuC1yGGzsPSMpB3Tx7W999ghxLbNv8XNXWG9l3X68njTXPfJMEha02F3kE0WLnuFW3x8l0f(int var1) {
      return this.m$$lldyr5KepFnbRv9I5g1Vlsn80CC9H9uy0eupoir9ZmMXNYaoPEEykhZvqhfJYfTZSECNVDiwdbxZpKqW8KZGItIrF6IAkHKzu;
   }

   public void m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(BlockPos var1, int var2) {
      this.m$$lldyr5KepFnbRv9I5g1Vlsn80CC9H9uy0eupoir9ZmMXNYaoPEEykhZvqhfJYfTZSECNVDiwdbxZpKqW8KZGItIrF6IAkHKzu = var1;
   }

   public void m$$rzNqCbO04Q1wSexmQoq6dhokH7DAGdnQGVrVRDb8xeii9yytFJxVk0C696U8U06C9Tn7332aqTNVgEIEXqj4kXEwaer8CAfNA(int var1) {
      int var4 = (
            (((-332570785 ^ protectionSeed + var1) >>> 7 | (-332570785 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-332570785 ^ protectionSeed + var1) >>> 7 | (-332570785 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      MioType0206 var3 = this;
      BlockPos var2 = var3.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var4);
      this.pos = this.m$$lldyr5KepFnbRv9I5g1Vlsn80CC9H9uy0eupoir9ZmMXNYaoPEEykhZvqhfJYfTZSECNVDiwdbxZpKqW8KZGItIrF6IAkHKzu;
      this.m$$lldyr5KepFnbRv9I5g1Vlsn80CC9H9uy0eupoir9ZmMXNYaoPEEykhZvqhfJYfTZSECNVDiwdbxZpKqW8KZGItIrF6IAkHKzu = var2;
   }

   public int m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(int var1) {
      return this.m$$MmnYF5FUHUW4pYQxiOVicjP6m5DwMoMzceg0cO1GZpLYFBs4YWMqy3aYIBmebg0wuv3v3M7Gkm9X01wlMT3hBt1hgw9TTaS7Q;
   }

   public void m$$fDJmDuLXjPwsZGbo5in30HHVgRdJRiWJIkpEwG00Ub9oVSqer9PPgV8Se717OEFGhEbN33HvG9QJlMDb0TRM6zs2tpT4yWjQ2(int var1, int var2) {
      this.m$$MmnYF5FUHUW4pYQxiOVicjP6m5DwMoMzceg0cO1GZpLYFBs4YWMqy3aYIBmebg0wuv3v3M7Gkm9X01wlMT3hBt1hgw9TTaS7Q = var1;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var1, Consumer var2) {
      if (this.m$$MmnYF5FUHUW4pYQxiOVicjP6m5DwMoMzceg0cO1GZpLYFBs4YWMqy3aYIBmebg0wuv3v3M7Gkm9X01wlMT3hBt1hgw9TTaS7Q > var1) {
         int var4 = -106414197;
         MioType0206 var3 = this;
         if (var3.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var4) != null) {
            int var6 = -456127308;
            MioType0206 var5 = this;
            if (!var5.m$$xXqeNuVZqsmT21Vx94YtjMbXwiOOEtG0rx7T33zzHGI9Zdz5Zg5qJkjwjKFubyGBSfRMf2fNyRRGBfbSoXHCl4PdngVO1myN3(var6)) {
               return;
            }
         }
      }

      MioType0206 var8 = this;
      Consumer var7 = var2;
      var7.accept(var8);
      this.m$$MmnYF5FUHUW4pYQxiOVicjP6m5DwMoMzceg0cO1GZpLYFBs4YWMqy3aYIBmebg0wuv3v3M7Gkm9X01wlMT3hBt1hgw9TTaS7Q = var1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         4788680079749459104L,
         -3862741239410623343L,
         -9076028493646524796L,
         3381084400493559914L,
         6305418518202985756L,
         7638746400305445888L,
         3841475975057336587L,
         -5963728813941895506L,
         -2973408940507308401L,
         -2777012742049359100L,
         -576985039921096823L,
         2113634662768768339L,
         6917364349567614954L,
         8727967951527995463L,
         -2247200676357760484L,
         -1806089744575760448L,
         7288167992947256875L,
         -5872106931493489745L,
         -835251408919784276L,
         1661725481581803085L,
         -392134987093108817L,
         4613221516583081098L
      };
      a = var0;
      Integer[] var1 = new Integer[22];
      b = var1;
      Object[] var2 = new Object[]{
         "_)[W\u001ecQ \u001c_\u0019x\u001c!Q\u001e2OE\t\u0010V<:}!0\t\u001bK]($\\94\u0004\u000b\u0011Q\u000e]@{\u0002NBbP?\u001dl>I|*\u0013}5Cp{\u0000P5Cj\b\u0012P\u0016_A-!}6[w;\u001c\u0002:Ec.\u001e{=;\u0000+\u001dlAUF\u001c?V\u0010j\u0006\u0019Bw;ifu0w6",
         long.class,
         int.class,
         "g\u0001e\u0011~ri\b\"\u0019yi$\toX!pDP\u007f\u001d^Io\u0013\r\u0016.p=\u0015\u001b4EIAS \r.ex=2H@hp(9+yI|\\\u001b\u001aZD=%\u001cI\u007fYp\u00051\u000f{Nz/\n9Qv2Q\u001b\u0014]-G\u0001\u001a%]X[\f8\u0004.VdW &M-H\u0011\u0013%@Jd\u0001\u0006\u0011\\",
         "Q\u000fE;/!Q\u000fRg#.KDRy#;L5\u0003&qp",
         boolean.class,
         "*cny\u001834kt6P3.alqY(nAwvE3-gj",
         "!z\u00121(~*u\u0003~Ip!~\u0007$",
         void.class,
         "\u001fK=fe,\u0015\u00001\u0014\r\u0014V \nu4?ML\u0001)f.n.\u001f+\u0006\tI\u0015 qgmn\u0016)eg\tnK;]\u0004!p!fk\u0006\u0019c\u00180i;\u0012\u0010\u001bgZ2\u001eI>!X%\tA,\u0007L$\u000f~@\u0011P:\u0010\u0011\u0013!f1lm\u0016\u0006D\u0019>\u0017 \u0000T4\u001ai\u0001bT/0b1[-f.O\u0014kl`o\u0017qbm1:\u0016\u00175f#o.",
         "^?\u001fr-\u0017\u0007>\u0003wV\u0016H-\u001e\u0004\r1.x9\u0015iI\u0002;<*\n\t6\u007fU\u0014,\tUC\u000b\u00055\u0010\u0004c\u0007\t\u001cM\u0002G\\r'5\rP=\u000e\u000f=)E>))\u000b\u001dc\u000b83\u001a5]&q\u0016\u0011\u001fM\u0019\u000b\u000f*\u001dn)x\u001aK\nz^\b\u0011\"/K?67\"\u0014P\u0006\u0001\u0011\b\u0002q=Ho\n\nk\\.8\u0001\u0018>dr+\u0019\u0015<\u0016.3\u000e^\u0001",
         "D`>Y\"KEo)MM\u001e\u0013m#D1wEd$Z|\u001d\u0004=sSMJ\u001c{~\u0004t\u0011C{><",
         "\u007fQp9^@&Pl<%AiC{S\\I\u0003\u0012UQ\\_ 31:{TtSZ\u007fGa/?tbbc\b\u0013D;_Tz308WV\u0005 J2wH7RYl\u0018]\u0007\fi|Gg\u000b\u0012arjn\u001e\u0001QFK\u001e+)zY\u007fk\u000f\u0001aXBt\u0005$o?}H#\u0000UD\u001cA4)0\u0003\u001c]+\u00053eKV9P\u000b8FG<\u0003{=\u0018\u001b*o"
      };
      c = var2;
      String[] var3 = new String[13];
      var3[1] = "java/lang/Long";
      var3[2] = "java/lang/Integer";
      var3[5] = "java/lang/Boolean";
      var3[8] = "java/lang/Void";
      d = var3;
   }
}
