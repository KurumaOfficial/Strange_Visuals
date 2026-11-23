package me.mioclient;

import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.util.function.IntConsumer;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.collection.PaletteStorage;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.chunk.ArrayPalette;
import net.minecraft.world.chunk.BiMapPalette;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.Palette;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.WorldChunk;

public final class MioType0531 {
   private static final IntSet m$$h4Xmd4CQl0ZN5LoHsWRuSPpZNwqEzdpmjSvcso7Xl0V6D79VkVcwVsVVf3AeK9SYVhFamf4oQf0BNOyrEXiaoYwpfaB7FYZot = new IntOpenHashSet();
   private static int protectionSeed = -1500197714;
   private static final long[] a;
   private static final Integer[] b;
   private static final Object[] c;
   private static final String[] d;

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(net.minecraft.world.chunk.WorldChunk worldChunk) {
        int n = 839718121;
        me.mioclient.MioEnum1200 mioEnum1200 = me.mioclient.MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(n);
        return switch (me.mioclient.MioTypeEnumSwitches2.m$$N560NUUZzbWwXL06nljenUhjSrdl5YXeamQ7MPSPo4IoOTfDBAJzfPTi6Bag0Yrtsr8sLxIUC8dzohtJF144AmOXt2OsAiBAz[((Enum)mioEnum1200).ordinal()]) {
            default -> throw new MatchException(null, null);
            case 1 -> {
                boolean var6_4 = true;
                net.minecraft.world.chunk.WorldChunk var5_5 = worldChunk;
                MioType0531 var4_6 = this;
                MioEnum0533 var7_7 = var4_6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5_5, var6_4);
                switch (((Enum)var7_7).ordinal()) {
                    default: {
                        throw new MatchException(null, null);
                    }
                    case 0: {
                        yield false;
                    }
                    case 1: {
                        yield true;
                    }
                    case 2: 
                }
                int var10_8 = 1295048184;
                net.minecraft.world.chunk.WorldChunk var9_9 = worldChunk;
                MioType0531 var8_10 = this;
                yield var8_10.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9_9, var10_8);
            }
            case 2, 3 -> {
                boolean var13_11 = false;
                net.minecraft.world.chunk.WorldChunk var12_12 = worldChunk;
                MioType0531 var11_13 = this;
                yield var11_13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12_12, var13_11) == MioEnum0533.PLAINS_IN_PALETTE;
            }
        };
    }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Palette var1) {
      Palette var2 = var1;
      return var2.getSize() <= 0 || !(var1 instanceof ArrayPalette) && !(var1 instanceof BiMapPalette);
   }

   private synchronized boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      PalettedContainer var1, int var2
   ) {
      IntSet var5 = m$$h4Xmd4CQl0ZN5LoHsWRuSPpZNwqEzdpmjSvcso7Xl0V6D79VkVcwVsVVf3AeK9SYVhFamf4oQf0BNOyrEXiaoYwpfaB7FYZot;
      var5.clear();
      PalettedContainer var6 = var1;
      Palette var3 = MioContract0481.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6);
      PalettedContainer var7 = var1;
      PaletteStorage var4 = MioContract0481.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      IntSet var8;
      IntConsumer var10 = (var8 = m$$h4Xmd4CQl0ZN5LoHsWRuSPpZNwqEzdpmjSvcso7Xl0V6D79VkVcwVsVVf3AeK9SYVhFamf4oQf0BNOyrEXiaoYwpfaB7FYZot)::add;
      PaletteStorage var9 = var4;
      var9.forEach(var10);
      Palette var11 = var3;
      int var10000 = var11.getSize();
      IntSet var12 = m$$h4Xmd4CQl0ZN5LoHsWRuSPpZNwqEzdpmjSvcso7Xl0V6D79VkVcwVsVVf3AeK9SYVhFamf4oQf0BNOyrEXiaoYwpfaB7FYZot;
      return var10000 > var12.size();
   }

   public boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(WorldChunk var1, int var2) {
      WorldChunk var10 = var1;
      ChunkSection[] var3 = ((Chunk)var10).getSectionArray();
      if (var3.length == 0) {
         return false;
      }

      ChunkSection var4 = var3[0];
      ChunkSection var11 = var4;
      PalettedContainer var12 = var11.getBlockStateContainer();
      Palette var5 = MioContract0481.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var12);
      Palette var14 = var5;
      MioType0531 var13 = this;
      if (var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14)) {
         return false;
      }

      if (var5 instanceof ArrayPalette) {
         byte var16 = 0;
         Palette var15 = var5;
         BlockState var17 = (BlockState)var15.get(var16);
         return ((AbstractBlockState)var17).getBlock() == Blocks.AIR;
      }

      int var6 = 0;

      while (true) {
         int var10001 = var3.length;
         int var19 = (1835963440 ^ var2 >>> 4) - 1705823556 ^ protectionSeed & var2;
         int var18 = var10001;
         if (var6 >= Math.min(var18, var19)) {
            return false;
         }

         ChunkSection var7 = var3[var6];
         ChunkSection var20 = var7;
         PalettedContainer var8 = var20.getBlockStateContainer();
         PalettedContainer var21 = var8;
         Palette var9 = MioContract0481.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var21);
         Palette var23 = var9;
         MioType0531 var22 = this;
         if (!var22.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23)) {
            int var26 = ((-424227168 + var2 >>> 5 | -424227168 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
            PalettedContainer var25 = var8;
            MioType0531 var24 = this;
            if (var24.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var25, var26)) {
               return true;
            }
         }

         var6++;
      }
   }

   private synchronized MioType0531.MioEnum0533 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      WorldChunk var1, boolean var2
   ) {
      WorldChunk var12 = var1;
      ChunkSection[] var3 = ((Chunk)var12).getSectionArray();
      if (var3.length == 0) {
         return MioType0531.MioEnum0533.NO_PLAINS;
      }

      ChunkSection var4 = var3[0];
      ChunkSection var13 = var4;
      if (var13.getBiomeContainer() instanceof PalettedContainer var6) {
         PalettedContainer var14 = var6;
         Palette var7 = MioContract0481.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14);
         Predicate<RegistryEntry> lambdaLocal16 = var0 -> {
            RegistryKey var2x = BiomeKeys.PLAINS;
            RegistryEntry var1x = var0;
            return var1x.matchesKey(var2x);
         };
         Palette var15 = var7;
         boolean var8 = var15.hasAny(lambdaLocal16);
         if (var8 && var2) {
            Palette var17 = var7;
            if (var17.getSize() == 1) {
               return MioType0531.MioEnum0533.PLAINS_PRESENT;
            }

            PalettedContainer var18 = var6;
            PaletteStorage var9 = MioContract0481.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18);
            IntSet var19 = m$$h4Xmd4CQl0ZN5LoHsWRuSPpZNwqEzdpmjSvcso7Xl0V6D79VkVcwVsVVf3AeK9SYVhFamf4oQf0BNOyrEXiaoYwpfaB7FYZot;
            var19.clear();
            IntSet var20;
            IntConsumer var22 = (var20 = m$$h4Xmd4CQl0ZN5LoHsWRuSPpZNwqEzdpmjSvcso7Xl0V6D79VkVcwVsVVf3AeK9SYVhFamf4oQf0BNOyrEXiaoYwpfaB7FYZot)::add;
            PaletteStorage var21 = var9;
            var21.forEach(var22);
            IntSet var23 = m$$h4Xmd4CQl0ZN5LoHsWRuSPpZNwqEzdpmjSvcso7Xl0V6D79VkVcwVsVVf3AeK9SYVhFamf4oQf0BNOyrEXiaoYwpfaB7FYZot;
            IntIterator var10 = var23.iterator();

            while (true) {
               IntIterator var24 = var10;
               if (!var24.hasNext()) {
                  break;
               }

               IntIterator var25 = var10;
               Integer var26 = (Integer)var25.next();
               int var11 = var26;
               int var28 = var11;
               Palette var27 = var7;
               RegistryEntry var10000 = (RegistryEntry)var27.get(var28);
               RegistryKey var30 = BiomeKeys.PLAINS;
               RegistryEntry var29 = var10000;
               if (var29.matchesKey(var30)) {
                  return MioType0531.MioEnum0533.PLAINS_PRESENT;
               }
            }
         }

         if (var8) {
            return MioType0531.MioEnum0533.PLAINS_IN_PALETTE;
         }
      }

      return MioType0531.MioEnum0533.NO_PLAINS;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static void a() {
      c[0] = "M\u0014RJ>uF\u001bC\u0005YwS\u0010CNb";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "Q\u0000(n`|Q\u0000?2lsKK?,lfL:jt4%";
      c[3] = "'A[{\u0004e9IA4Le#CYsE~ciCni\u007f#SXwOb";
      c[4] = void.class;
      d[4] = "java/lang/Void";
      c[5] = "srLS^6}{\u000b[Y-0zF\u001ap\u000bF\u007f4X\u0002;{R.dmkLu.zy\u000edq\u0018ip\u0016SX\u0013xu\u0015./\u001akU\u000eDgZo\u000flie4p\\\u000fPnUjf\u001fgA\u0014\u007f\u000f\u0017ur%Zr\tmG\nMz-|O\u000e}v(Uc\u0015\b\u0003\u0017[U {^5lr4G\\";
      c[6] = "\u001f/\u0006h,v\u001f/\u00114 y\u0005d\u0011* l\u0002\u0015@~u.";
      c[7] = "0Pm'\u0013\u00030Pz{\u001f\f*\u001bze\u001f\u0019-j+1M]";
      c[8] = "\u001ag\u0006|iX\u0004o\u001c3\u000eY\u0015t\u0011i(_";
      c[9] = "`]}oP\u0002kRl 1\f`Yhz";
      c[10] = "\u0010~4n\u0012J\u0014c4\u007f\u000fJWl{h\bV\rcv5\u0015M\ry4R\u0012W*on";
      c[11] = ")\n\u00193#p7\u0002\u0003|kp-\b\u001b;bkm;\u001d7il \n\u001b7";
      c[12] = boolean.class;
      d[12] = "java/lang/Boolean";
      c[13] = "KB\r\u0015&/O_\r\u0004;/\fPB\u0013<3V_ON!(VE\r)&2kBF\u0012)2MD";
      c[14] = "bRL\u0000\u001c\u0010bR[\\\u0010\u001fx\u0019[B\u0010\n\u007fh\u000e\u0016II";
      c[15] = "\u000bp\u0001\u0016\u0012\u001e\u000bp\u0016J\u001e\u0011\u0011;\u0016T\u001e\u0004\u0016J@\u000bMF";
      c[16] = "\u0019V\u00104t\u0011\u0019V\u0007hx\u001e\u0003\u001d\u0007vx\u000b\u0004lV\"+N";
      c[17] = "H.\u0019U1-H.\u000e\t=\"Re\u000e\u0017=7U\u0014ZNnv";
      c[18] = "zyK*\u007f}dqQe\u001ejz}^?\"";
      c[19] = "k^8y\u0012nk^/%\u001eaq\u0015/;\u001etvd~oN?";
      c[20] = "gr\u000blfwQW\u000blq+]X\u0011'q5]M\u0016V a\u000e\b^";
      c[21] = "i\u001a7:fUg\u0013p2aN*\u0012=sFL\\\nx\u0002Y`SH@\u000fvpe\b \u0010bN=\fj\u0019Yif\u001cs\u0014mXlMx:<bp\u000bJ\u0013y\n5\u0019*\u001aCIi4! 8xGFN\u0003u_rNs\u0000Yvb4x\u0018`\rs,SfBpM\u0019|?d\u000eqO*\u0013JjS8]:~";
      c[22] = "\u0010=|\u0007|)\u0010=k[p&\nvkEp3\r\u0007:\u001f)p";
      c[23] = "UN3i\u007fbUN$5smO\u0005$+sxHtuu&3";
      c[24] = "\r\b\t\u0015]R\u0006\u0007\u0018Z>_\u0013\u0001";
      c[25] = "\b/Y\\\u001am\u0006&\u001eT\u001dvK'S\u0015:t=?\u0016d%X2}.i\nH\u0004=Nv\u001ev\\9\u0004\u007f%Q\u0007)\u001dr\u0011`\rx\u0016\\@Z\u0011>$u\u00052T,D|?q\b\u0001OFD@&s e\tg\u0013{\u001df%N\u0003\u0001\u0016~\u001c5\u0012\u0019=\u0000>H,,\u0012Y\u00186\u0010zDu6R2\r3\\\u0002&\bnSe;[\u0006\u0010B_'l\f\"\u001cP\u001bk\u0010\f.`\u001eF\u0017\u001e\u0011\u0005\u0016wW\u000e4`\u0007F\u000b:\u0016A\u0004C&-:@@k\u0011?-\u0001\u00063\u0012)-\b$o(\t.{CQ\u0011}\u0002X$`\u0000\u0005$H\"Z4\u0018\u001a\u007f\u0010i?9:^\"v6,\u0001BD5+\b\u001e|";
      c[26] = "4\u0006\u0014Jl}:\u000fSBkfw\u000e\u001e\u0003bc?\u0001q\u0011s%.*uFve\r\u0019\nCGq\u001f$\u000bNb~\u001c\u0000R\u007fCfjWwd}{\u0013\u0013JbsCn&SIjJ6,^CBa?RtmaXm\u0006^us_\u00171\bbGW\f\r~UiQ?9r\u001f_s,\u001a\u000eJn&12h\u0017b";
      c[27] = "2XXJ\u0017<<Q\u001fB\u0010'qPR\u0003\u00158\u0018\u000eGR4<mRDT7?;t\u0018K\u00105\u0012R;r6\u0007gQ=oF\u0015(\\'l\u0012\u0010gM>\u00115?%t<d<8\u0012{\u0005\u001e*\"*N8A8:9\u000b\u001fM)\tiK\u001bQ\t='T7J\u000f=\u0005L\u0018o-\u001d=\t\u0007^\r\u0004\rU\u0017t9";
      c[28] = "Z^\u001aUX'TW]]_<\u0019V\u0010\u001ct\u000b@~QTz~xVq\u000b]\u000fX_e^\u007fp\u0001|PSH\u0019E\fCL\u0004&UH\\nx\ry]R\u007fs\u0007u\fARs\u0007o\u007fSRP\u001bDZ`\u007fp\u001frL]\u0000|\u0001fY_y{\u007f\u0005\\\\n\u0007\u0011Ck~TV.\u0003n\u0003u}-c\u0002qup";
      c[29] = long.class;
      d[29] = "java/lang/Long";
      c[30] = "W\u0010sQ\u0007E\u0001\u0015jB9Y\u0016Eg\u0006`|\u0006-,[_QKXnV`Sf\u0013ud~MV+QxF\u007fq1UzVaKYOz\u007f|v\u0011u\u0002hx\u00023(bHf[\u0015ZiP\u0006k\u0010R`\b~fR'_\u0001]_\u0015+ECY\u0000S[_~Vf\u0018&]p`gPu@T\u0000v&l;UQ\u0003\u0010pRCQ\u0001\u0006\u0017\u0002\u0003N\u0001Rk_VZ\u0006i'E@]H\u0015kA@D:";
      c[31] = "FWB\u001b'aIZ\u001eb?`Pf\u0017\u0006#k,\u0001D\u0010e=P\\\u0011\u0004b\u0006";
      c[32] = "\u0002c\t \u0015\u0017Tf\u00103+\u000bC61\nz\u0005='\u000b\u0016M\u000f\u000fy\u0004*J\u0013!K4/g\u00143tQ'VT#Q46g\b\u0017s\u00155b%\u0000_\u0014qJ\u0012\u0012HU7\u0012\u0011\u0004H\\\u0015N+$K/rp\u0012Pg\f\u0015A\u0003(A\u001c\u0013{75\u007f+!H<\u0014_\n\u0013W5\u0001d\u0016u\u0014(%{(JG\u0003Vc\n#Q\u0003TumzU\u0017\u000eh\u00116Q\u0017\u0017\u001a\r'P\u000f\tk\u001cvLUo";
      c[33] = "\u0019B\tA\u0016\u007fOG\u0010R(cX\u0017\u001d\u0016qFH\u007fVKNk\u0005\n\u0014Fqi(A\u000ftow\u0018y+hWE?c/jG[\u0005\u000b5jnF8C\u000f\u0012yBLaRrY\\\u0015G yA<%B(p\u0019D(\u0000]O\u0010g\u0011GQURcN\u0001!Ool(J\\MaZ)\u0002\u000fPE:8t\u0016+\u0014|\u001f\u0007VIC`\u0011Cm\u0012\u0012tO\u0000\u0011OG`H;]UQg\u0006G\u0011QQ~t";
      c[34] = ")\u0014Q\u0007.F\u007f\u0002SHH@y\u0003MwvM)NI\u00103Ox\t1";
      c[35] = "o\u0001\u000e,F2?\u000eWj;$5\u001c\u0005/;th\tW8\u0003)6\u0014SU";
      c[36] = " F-,|fpItj\u0001zb[5<}|d6~l>*oV38||\u001e";
      c[37] = "sLW?tT E\t>\tfUZd\u0013h_~A\b\u00184\robj\u00066mHEQ9l\f,bR0x\fHb\u000f\"@o`|e\u007fvmXo\\)tPS\u001c_~GY_Ez8ENHMh\u001eQONr\u0004\bMQQ\u001dW8{Z-aR\u001fYr\u007f\u001bd\u0019I_[eE{IDqnuBjWcOLzqN!\u00135{3F*\u0019I&fR-\"";
      c[38] = "\u0001w\u00042fQ\u0015u\u000f=\u001a_\u0006iU<vmR/\u000fe':Wo^g!X\u0000sP#\u001a";
      c[39] = "?i\u0005B#hjnS\u0016\u001bb>+DJau\u00155_mf|7R\u0007@&%+5BBwbSlR\u0016&`4)PGa\u0018";
      c[40] = "\u001cMb\u001cYH\nM`\n>D\u001d\\;\u0002RvI\u001ac]\u0000!\u001dB2\u0018\u0003Z\u0001\u0011!\u0000>";
      c[41] = ">\u001f\u001fe<$h\u001a\u0006v\u00028\u007fJ'OS6\u0001[\u001dSd<3\u0005\u0012oc \u001d7\"jN'\u000f\bGb\u007fg\u001f-\"sN;+\u000f\u0003pK\u0016<#\u00024c!.4Cr;\"84JPg\u0018\u0018797Y!l\u001b\u001aPh0\u0014=\nVR\u0004\t\u0003=da\u000f(#\u001cV~\u0006=\u0018\u00000=\u001b\u0019\u0007>\u000f?c(\u0006Guc=0\u0005{?|$2\u0014\u0007sx$+f";
      c[42] = "\u0016HXPM@\u0011NCI6J\rI@U_Iw\u001c\u001bA\r\u0016\u000bANU\n-";
      c[43] = ";z$&&\u001b|$=mA\u0014,7\u0007\u0016\u0010\u001aR&=\n'\u0010`x26 \fNJ\u00023\r\u000b\\ug;<KLP\u0002*\r\u0017xr#)\b:o^\"m \r}Ic+x\u000ekIj\t$4KJ\u0019n\u001a\r?f:\t+\u001cG@*\u000f\u0011(Z~\u001d=\"#{^<\u000f=*ne i~7Jz\u001eV}\u000bk'`4*\u0017ec[o#\u00120y&7(\u0011r\u001b";
      c[44] = "6\u0006L3\u0018k<\u0005C~#b7X=7\u0019um\u0005AjLaj>\u00044Q<mBYaE;V\u0007\u0007|\u0018<*ZRh\u001f\u0007";
      c[45] = "J35qGV\u0012863%N\u001e-6&I|Ihiz\u0014+I)$'KZ\u001f80\"%\u0010J)m,\u001dM\u00144iA";
      c[46] = "'r[\u00003\"`,BKT-0?^\u000134PKa\u0002\u0016\u0010fNb.nuEI[\u0019\n9E\u007f[1\u000b'v\u007fx2*tpYE9\u001e\u0018gs\u001f!,#s]K\u0014(6^sA\ti2Zo\u0019K)r`K\u001e/,\u0005dh\u001e?\u00103voA\u001d:\u0002XzyJ\u0011\u0019!,I\u000b9&m^vph2w/\u001f\u0012?.yk$Mj3|/^\u00114+\u007f\u0013";
      c[47] = "\u001e\u0014b\u001f)~\u000fE~EOh\u0004\u0015x\u0018&k~@#\ft4\u0002\u001dv\u0018s\u000f";
      c[48] = "V\u000bd\b|*\nU|\u000b@5\u0006I\u007f\u000f,\u0007R\u0004\"R}PTI{\u000e02W\u0005`\t@`\u0015L~\u001a<,\u0011Lgh";
      c[49] = "\u0010\u0019<\u001f+fBA!K\u0017?\u0014]<\u0016{\rE\u0019fK*Z\u0010Z0IheEN9A\u0017j\u0007X=\u0003k&\u0003X$q";
      c[50] = "\u0019\u0011r\t,<F\u001cx\t\u00107\u001a\nc\r|\u0005MH9R,R\u0018Nz\u0004|+\u001d\u001fcV\u0010";
      c[51] = "EcX\u0012=aQaS\u001dAoB}\t\u001c-]\u00141SJ}\nDk\u0014\u0015<o\u00178\u0018\u0005A";
      c[52] = "d&LD\u0001\u00178xTG=\b4dWCQ:`\"\u000e\u0015\u0002m`\"E\u001f\u0006\u0011=wQ\u0018=";
      c[53] = "ynBj\u0019O%0Zi%P),YmIb}j\u0003:\u00155}jK1\u001eI ?_6%\u000b/m\u0004rBN-<C\n";
      c[54] = ".;tb\u001a\u000fx-v-|\u000fz'R\u007f\f\u0013\u0013ljk\u001d\u001do nk\u0004o";
      c[55] = "\u001dT\u001cj8aM[E,EgBV\u0013\u0013|&Q\u001fEo!sE\u0018~";
      c[56] = ".R)RV\u0014#ZqU4\b`\u0012l.N\u0011 e#\u0018X<6[H2UW\fzw\u000b\u000f\u001d\u0010\u0006K5\u000f\u0001\"fJ*w/(@R\u001a~?\u001e@v\bh/\u0007Bz\n~S\fE*-y\u0000vgi\u0017I\u0007<e)\bk\u0010\rW**r\u000e'RZ\u0005\u000e]*OLRv4\u001eu\u007f y)\u0017lRj\rW>\u0005(\u0016P\u0002*\u0002\u0013\u000bY\u0014/E~\f_\u000f6>";
   }

   static {
      long[] var14 = new long[]{
         -1475857793303807797L,
         -1583075438080847108L,
         4164465295843731974L,
         -689858253251797994L,
         -770324839876773461L,
         4844474733133805664L,
         5111671366572647354L,
         -1644425972813269356L,
         -2281217781266173901L,
         3200357659893957588L,
         -9172631571558187539L,
         -8688429096269660713L,
         8445547657529788957L,
         8706539617437454096L,
         1861233121555965668L,
         -2814835866623586056L,
         -5724022575959248430L
      };
      a = var14;
      Integer[] var15 = new Integer[17];
      b = var15;
      Object[] var16 = new Object[]{
         "M\u0014RJ>uF\u001bC\u0005YwS\u0010CNb",
         int.class,
         "Q\u0000(n`|Q\u0000?2lsKK?,lfL:jt4%",
         "'A[{\u0004e9IA4Le#CYsE~ciCni\u007f#SXwOb",
         void.class,
         "srLS^6}{\u000b[Y-0zF\u001ap\u000bF\u007f4X\u0002;{R.dmkLu.zy\u000edq\u0018ip\u0016SX\u0013xu\u0015./\u001akU\u000eDgZo\u000flie4p\\\u000fPnUjf\u001fgA\u0014\u007f\u000f\u0017ur%Zr\tmG\nMz-|O\u000e}v(Uc\u0015\b\u0003\u0017[U {^5lr4G\\",
         "\u001f/\u0006h,v\u001f/\u00114 y\u0005d\u0011* l\u0002\u0015@~u.",
         "0Pm'\u0013\u00030Pz{\u001f\f*\u001bze\u001f\u0019-j+1M]",
         "\u001ag\u0006|iX\u0004o\u001c3\u000eY\u0015t\u0011i(_",
         "`]}oP\u0002kRl 1\f`Yhz",
         "\u0010~4n\u0012J\u0014c4\u007f\u000fJWl{h\bV\rcv5\u0015M\ry4R\u0012W*on",
         ")\n\u00193#p7\u0002\u0003|kp-\b\u001b;bkm;\u001d7il \n\u001b7",
         boolean.class,
         "KB\r\u0015&/O_\r\u0004;/\fPB\u0013<3V_ON!(VE\r)&2kBF\u0012)2MD",
         "bRL\u0000\u001c\u0010bR[\\\u0010\u001fx\u0019[B\u0010\n\u007fh\u000e\u0016II",
         "\u000bp\u0001\u0016\u0012\u001e\u000bp\u0016J\u001e\u0011\u0011;\u0016T\u001e\u0004\u0016J@\u000bMF",
         "\u0019V\u00104t\u0011\u0019V\u0007hx\u001e\u0003\u001d\u0007vx\u000b\u0004lV\"+N",
         "H.\u0019U1-H.\u000e\t=\"Re\u000e\u0017=7U\u0014ZNnv",
         "zyK*\u007f}dqQe\u001ejz}^?\"",
         "k^8y\u0012nk^/%\u001eaq\u0015/;\u001etvd~oN?",
         "gr\u000blfwQW\u000blq+]X\u0011'q5]M\u0016V a\u000e\b^",
         "i\u001a7:fUg\u0013p2aN*\u0012=sFL\\\nx\u0002Y`SH@\u000fvpe\b \u0010bN=\fj\u0019Yif\u001cs\u0014mXlMx:<bp\u000bJ\u0013y\n5\u0019*\u001aCIi4! 8xGFN\u0003u_rNs\u0000Yvb4x\u0018`\rs,SfBpM\u0019|?d\u000eqO*\u0013JjS8]:~",
         "\u0010=|\u0007|)\u0010=k[p&\nvkEp3\r\u0007:\u001f)p",
         "UN3i\u007fbUN$5smO\u0005$+sxHtuu&3",
         "\r\b\t\u0015]R\u0006\u0007\u0018Z>_\u0013\u0001",
         "\b/Y\\\u001am\u0006&\u001eT\u001dvK'S\u0015:t=?\u0016d%X2}.i\nH\u0004=Nv\u001ev\\9\u0004\u007f%Q\u0007)\u001dr\u0011`\rx\u0016\\@Z\u0011>$u\u00052T,D|?q\b\u0001OFD@&s e\tg\u0013{\u001df%N\u0003\u0001\u0016~\u001c5\u0012\u0019=\u0000>H,,\u0012Y\u00186\u0010zDu6R2\r3\\\u0002&\bnSe;[\u0006\u0010B_'l\f\"\u001cP\u001bk\u0010\f.`\u001eF\u0017\u001e\u0011\u0005\u0016wW\u000e4`\u0007F\u000b:\u0016A\u0004C&-:@@k\u0011?-\u0001\u00063\u0012)-\b$o(\t.{CQ\u0011}\u0002X$`\u0000\u0005$H\"Z4\u0018\u001a\u007f\u0010i?9:^\"v6,\u0001BD5+\b\u001e|",
         "4\u0006\u0014Jl}:\u000fSBkfw\u000e\u001e\u0003bc?\u0001q\u0011s%.*uFve\r\u0019\nCGq\u001f$\u000bNb~\u001c\u0000R\u007fCfjWwd}{\u0013\u0013JbsCn&SIjJ6,^CBa?RtmaXm\u0006^us_\u00171\bbGW\f\r~UiQ?9r\u001f_s,\u001a\u000eJn&12h\u0017b",
         "2XXJ\u0017<<Q\u001fB\u0010'qPR\u0003\u00158\u0018\u000eGR4<mRDT7?;t\u0018K\u00105\u0012R;r6\u0007gQ=oF\u0015(\\'l\u0012\u0010gM>\u00115?%t<d<8\u0012{\u0005\u001e*\"*N8A8:9\u000b\u001fM)\tiK\u001bQ\t='T7J\u000f=\u0005L\u0018o-\u001d=\t\u0007^\r\u0004\rU\u0017t9",
         "Z^\u001aUX'TW]]_<\u0019V\u0010\u001ct\u000b@~QTz~xVq\u000b]\u000fX_e^\u007fp\u0001|PSH\u0019E\fCL\u0004&UH\\nx\ry]R\u007fs\u0007u\fARs\u0007o\u007fSRP\u001bDZ`\u007fp\u001frL]\u0000|\u0001fY_y{\u007f\u0005\\\\n\u0007\u0011Ck~TV.\u0003n\u0003u}-c\u0002qup",
         long.class,
         "W\u0010sQ\u0007E\u0001\u0015jB9Y\u0016Eg\u0006`|\u0006-,[_QKXnV`Sf\u0013ud~MV+QxF\u007fq1UzVaKYOz\u007f|v\u0011u\u0002hx\u00023(bHf[\u0015ZiP\u0006k\u0010R`\b~fR'_\u0001]_\u0015+ECY\u0000S[_~Vf\u0018&]p`gPu@T\u0000v&l;UQ\u0003\u0010pRCQ\u0001\u0006\u0017\u0002\u0003N\u0001Rk_VZ\u0006i'E@]H\u0015kA@D:",
         "FWB\u001b'aIZ\u001eb?`Pf\u0017\u0006#k,\u0001D\u0010e=P\\\u0011\u0004b\u0006",
         "\u0002c\t \u0015\u0017Tf\u00103+\u000bC61\nz\u0005='\u000b\u0016M\u000f\u000fy\u0004*J\u0013!K4/g\u00143tQ'VT#Q46g\b\u0017s\u00155b%\u0000_\u0014qJ\u0012\u0012HU7\u0012\u0011\u0004H\\\u0015N+$K/rp\u0012Pg\f\u0015A\u0003(A\u001c\u0013{75\u007f+!H<\u0014_\n\u0013W5\u0001d\u0016u\u0014(%{(JG\u0003Vc\n#Q\u0003TumzU\u0017\u000eh\u00116Q\u0017\u0017\u001a\r'P\u000f\tk\u001cvLUo",
         "\u0019B\tA\u0016\u007fOG\u0010R(cX\u0017\u001d\u0016qFH\u007fVKNk\u0005\n\u0014Fqi(A\u000ftow\u0018y+hWE?c/jG[\u0005\u000b5jnF8C\u000f\u0012yBLaRrY\\\u0015G yA<%B(p\u0019D(\u0000]O\u0010g\u0011GQURcN\u0001!Ool(J\\MaZ)\u0002\u000fPE:8t\u0016+\u0014|\u001f\u0007VIC`\u0011Cm\u0012\u0012tO\u0000\u0011OG`H;]UQg\u0006G\u0011QQ~t",
         ")\u0014Q\u0007.F\u007f\u0002SHH@y\u0003MwvM)NI\u00103Ox\t1",
         "o\u0001\u000e,F2?\u000eWj;$5\u001c\u0005/;th\tW8\u0003)6\u0014SU",
         " F-,|fpItj\u0001zb[5<}|d6~l>*oV38||\u001e",
         "sLW?tT E\t>\tfUZd\u0013h_~A\b\u00184\robj\u00066mHEQ9l\f,bR0x\fHb\u000f\"@o`|e\u007fvmXo\\)tPS\u001c_~GY_Ez8ENHMh\u001eQONr\u0004\bMQQ\u001dW8{Z-aR\u001fYr\u007f\u001bd\u0019I_[eE{IDqnuBjWcOLzqN!\u00135{3F*\u0019I&fR-\"",
         "\u0001w\u00042fQ\u0015u\u000f=\u001a_\u0006iU<vmR/\u000fe':Wo^g!X\u0000sP#\u001a",
         "?i\u0005B#hjnS\u0016\u001bb>+DJau\u00155_mf|7R\u0007@&%+5BBwbSlR\u0016&`4)PGa\u0018",
         "\u001cMb\u001cYH\nM`\n>D\u001d\\;\u0002RvI\u001ac]\u0000!\u001dB2\u0018\u0003Z\u0001\u0011!\u0000>",
         ">\u001f\u001fe<$h\u001a\u0006v\u00028\u007fJ'OS6\u0001[\u001dSd<3\u0005\u0012oc \u001d7\"jN'\u000f\bGb\u007fg\u001f-\"sN;+\u000f\u0003pK\u0016<#\u00024c!.4Cr;\"84JPg\u0018\u0018797Y!l\u001b\u001aPh0\u0014=\nVR\u0004\t\u0003=da\u000f(#\u001cV~\u0006=\u0018\u00000=\u001b\u0019\u0007>\u000f?c(\u0006Guc=0\u0005{?|$2\u0014\u0007sx$+f",
         "\u0016HXPM@\u0011NCI6J\rI@U_Iw\u001c\u001bA\r\u0016\u000bANU\n-",
         ";z$&&\u001b|$=mA\u0014,7\u0007\u0016\u0010\u001aR&=\n'\u0010`x26 \fNJ\u00023\r\u000b\\ug;<KLP\u0002*\r\u0017xr#)\b:o^\"m \r}Ic+x\u000ekIj\t$4KJ\u0019n\u001a\r?f:\t+\u001cG@*\u000f\u0011(Z~\u001d=\"#{^<\u000f=*ne i~7Jz\u001eV}\u000bk'`4*\u0017ec[o#\u00120y&7(\u0011r\u001b",
         "6\u0006L3\u0018k<\u0005C~#b7X=7\u0019um\u0005AjLaj>\u00044Q<mBYaE;V\u0007\u0007|\u0018<*ZRh\u001f\u0007",
         "J35qGV\u0012863%N\u001e-6&I|Ihiz\u0014+I)$'KZ\u001f80\"%\u0010J)m,\u001dM\u00144iA",
         "'r[\u00003\"`,BKT-0?^\u000134PKa\u0002\u0016\u0010fNb.nuEI[\u0019\n9E\u007f[1\u000b'v\u007fx2*tpYE9\u001e\u0018gs\u001f!,#s]K\u0014(6^sA\ti2Zo\u0019K)r`K\u001e/,\u0005dh\u001e?\u00103voA\u001d:\u0002XzyJ\u0011\u0019!,I\u000b9&m^vph2w/\u001f\u0012?.yk$Mj3|/^\u00114+\u007f\u0013",
         "\u001e\u0014b\u001f)~\u000fE~EOh\u0004\u0015x\u0018&k~@#\ft4\u0002\u001dv\u0018s\u000f",
         "V\u000bd\b|*\nU|\u000b@5\u0006I\u007f\u000f,\u0007R\u0004\"R}PTI{\u000e02W\u0005`\t@`\u0015L~\u001a<,\u0011Lgh",
         "\u0010\u0019<\u001f+fBA!K\u0017?\u0014]<\u0016{\rE\u0019fK*Z\u0010Z0IheEN9A\u0017j\u0007X=\u0003k&\u0003X$q",
         "\u0019\u0011r\t,<F\u001cx\t\u00107\u001a\nc\r|\u0005MH9R,R\u0018Nz\u0004|+\u001d\u001fcV\u0010",
         "EcX\u0012=aQaS\u001dAoB}\t\u001c-]\u00141SJ}\nDk\u0014\u0015<o\u00178\u0018\u0005A",
         "d&LD\u0001\u00178xTG=\b4dWCQ:`\"\u000e\u0015\u0002m`\"E\u001f\u0006\u0011=wQ\u0018=",
         "ynBj\u0019O%0Zi%P),YmIb}j\u0003:\u00155}jK1\u001eI ?_6%\u000b/m\u0004rBN-<C\n",
         ".;tb\u001a\u000fx-v-|\u000fz'R\u007f\f\u0013\u0013ljk\u001d\u001do nk\u0004o",
         "\u001dT\u001cj8aM[E,EgBV\u0013\u0013|&Q\u001fEo!sE\u0018~",
         ".R)RV\u0014#ZqU4\b`\u0012l.N\u0011 e#\u0018X<6[H2UW\fzw\u000b\u000f\u001d\u0010\u0006K5\u000f\u0001\"fJ*w/(@R\u001a~?\u001e@v\bh/\u0007Bz\n~S\fE*-y\u0000vgi\u0017I\u0007<e)\bk\u0010\rW**r\u000e'RZ\u0005\u000e]*OLRv4\u001eu\u007f y)\u0017lRj\rW>\u0005(\u0016P\u0002*\u0002\u0013\u000bY\u0014/E~\f_\u000f6>"
      };
      c = var16;
      String[] var17 = new String[57];
      var17[1] = "java/lang/Integer";
      var17[4] = "java/lang/Void";
      var17[12] = "java/lang/Boolean";
      var17[29] = "java/lang/Long";
      d = var17;
   }

   enum MioEnum0533 {
      NO_PLAINS,
      PLAINS_IN_PALETTE,
      PLAINS_PRESENT;

      // $VF: synthetic method
      private static MioType0531.MioEnum0533[] m$$bIkiU3Z5jzI5nz4OdqfqVQwsDlaBBR6hGoDmUeH1llijmEqCxzbDDAt3zFOSbY77RDiMjAKUNQH1Yi4OczJB9beanrqSGiQp3() {
         return new MioType0531.MioEnum0533[]{NO_PLAINS, PLAINS_IN_PALETTE, PLAINS_PRESENT};
      }
   }
}
