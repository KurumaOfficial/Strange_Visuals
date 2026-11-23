package me.mioclient;

import java.util.Iterator;
import java.util.List;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BedBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.enums.BedPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.state.State;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class MioType1097 implements MioContract0110 {
   private final BedAuraModule m$$Tw0AfnOWDOspSRkyxvrma8FGZRj4iR7aiPkUgwJhx9G70fkvrSUGyqL5wewlSKvf6wXYrPeISsA3DsoByhrqhPDiFoy4sebaq;
   private Vec3d m$$qw9JdPSE45NAIieSzMnXIlD6bKVhlc2zo5LDJw8fcBZNNGfpk4QRb3d5yPWYD1dxQWEgtoF7GjnyNw2M3q0JF3mWCMpxsjyqq;
   private float m$$nMjMPSZVUMi5dt9LNQtIkxUhXEqbfbdFvaYCiDNbvtTWP2waKGXndiCmqbrE9hUe131yvrg30rZ4SKpyxAaHE6DMJmjo5G0eP;
   private float m$$l6ydWl02aeJi7fhSUNfX5kPiSENlx35oIcaNvd4cZ5vdFgtMykhyB6wCqSFzC0a4RT0kmnRxtyRhq1IBGVc8Aqabv280BviBs;
   private float m$$AM4mXTlflHqLEJpZ3NVq6Y709aum7wL0ZaGLo6YKHyV3cQzMGOzdDx4o6xBL1mYV1vyq0QFUqT7EoigjhYhkbx1mRwSBeGFPM;
   private static int protectionSeed = -1110555939;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   public MioType1097(BedAuraModule var1) {
      this.m$$Tw0AfnOWDOspSRkyxvrma8FGZRj4iR7aiPkUgwJhx9G70fkvrSUGyqL5wewlSKvf6wXYrPeISsA3DsoByhrqhPDiFoy4sebaq = var1;
   }

   private void m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      this.m$$qw9JdPSE45NAIieSzMnXIlD6bKVhlc2zo5LDJw8fcBZNNGfpk4QRb3d5yPWYD1dxQWEgtoF7GjnyNw2M3q0JF3mWCMpxsjyqq = ((Entity)var2).getEyePos();
      MioType0042 var3 = this.m$$Tw0AfnOWDOspSRkyxvrma8FGZRj4iR7aiPkUgwJhx9G70fkvrSUGyqL5wewlSKvf6wXYrPeISsA3DsoByhrqhPDiFoy4sebaq.m$$uLD5Eo5z9kI6ji8wvnnDYTEWkjlCuajyeQYbPNf75UerBXhFlVeSp0ErXadY1LrCW7l1VmmVLZ3xQ3rQJXNibHp7UFUY5uxD5;
      Float var4 = (Float)var3.getValue();
      this.m$$nMjMPSZVUMi5dt9LNQtIkxUhXEqbfbdFvaYCiDNbvtTWP2waKGXndiCmqbrE9hUe131yvrg30rZ4SKpyxAaHE6DMJmjo5G0eP = var4;
      MioType0042 var5 = this.m$$Tw0AfnOWDOspSRkyxvrma8FGZRj4iR7aiPkUgwJhx9G70fkvrSUGyqL5wewlSKvf6wXYrPeISsA3DsoByhrqhPDiFoy4sebaq.m$$xUNgoNo8OgDbTygc6qPJ4mOJYTFogegZwIznq4dMDoSDLmb7VT4mfy6VhASY0HcewGXEdFqNKBoSIx8TjQtGz1zHg0VwnJKnb;
      Float var6 = (Float)var5.getValue();
      this.m$$l6ydWl02aeJi7fhSUNfX5kPiSENlx35oIcaNvd4cZ5vdFgtMykhyB6wCqSFzC0a4RT0kmnRxtyRhq1IBGVc8Aqabv280BviBs = var6;
      MioType0042 var7 = this.m$$Tw0AfnOWDOspSRkyxvrma8FGZRj4iR7aiPkUgwJhx9G70fkvrSUGyqL5wewlSKvf6wXYrPeISsA3DsoByhrqhPDiFoy4sebaq.m$$Y1WtkNaBRG8AbqfzgcomEPmKvjlBjB43MqXVvRvUQZwZoGhf1CpF8ICdwCVBTbtkPg0MqNH2U8KwDwqNHqT1IPfsNj239bEXC;
      Float var8 = (Float)var7.getValue();
      this.m$$AM4mXTlflHqLEJpZ3NVq6Y709aum7wL0ZaGLo6YKHyV3cQzMGOzdDx4o6xBL1mYV1vyq0QFUqT7EoigjhYhkbx1mRwSBeGFPM = var8;
   }

   public BlockPos m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(LivingEntity var1, int var2) {
      int var11 = (((-663813913 ^ var2 + 15) + 17 >>> 17 | (-663813913 ^ var2 + 15) + 17 << 15) ^ protectionSeed) - 15;
      MioType1097 var10 = this;
      var10.m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(var11);
      float var3 = 0.0F;
      BlockPos var4 = null;
      int var13 = -37913419 - (1110555938 | var2) ^ var2 >>> 1;
      MioType0406 var12 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      List var14 = var12.m$$4ABRMzXKitflrqG0VngWmqpA4tDvIUy7It76vOabngpShTSTU67u0xFDfMCHtq5DMX6Pwi1KJoc98fYPfDJGq4uuboAyJwkFE(var13);
      Iterator var5 = var14.iterator();

      while (true) {
         Iterator var15 = var5;
         if (!var15.hasNext()) {
            return var4;
         }

         Iterator var16 = var5;
         BlockEntity var6 = (BlockEntity)var16.next();
         if (var6 instanceof BedBlockEntity) {
            BlockEntity var17 = var6;
            BlockState var10000 = var17.getCachedState();
            EnumProperty var19 = BedBlock.PART;
            BlockState var18 = var10000;
            BedPart var7 = (BedPart)((State)var18).get((Property)var19);
            if (var7 != BedPart.FOOT) {
               BlockEntity var20 = var6;
               BlockPos var21 = var20.getPos();
               Vec3d var36 = var21.toCenterPos();
               Vec3d var23 = this.m$$qw9JdPSE45NAIieSzMnXIlD6bKVhlc2zo5LDJw8fcBZNNGfpk4QRb3d5yPWYD1dxQWEgtoF7GjnyNw2M3q0JF3mWCMpxsjyqq;
               Vec3d var22 = var36;
               if (!(var22.distanceTo(var23) > this.m$$nMjMPSZVUMi5dt9LNQtIkxUhXEqbfbdFvaYCiDNbvtTWP2waKGXndiCmqbrE9hUe131yvrg30rZ4SKpyxAaHE6DMJmjo5G0eP)) {
                  BlockEntity var24 = var6;
                  BlockPos var25 = var24.getPos();
                  Vec3d var37 = var25.toCenterPos();
                  LivingEntity var27 = var1;
                  Vec3d var26 = var37;
                  float var8 = MioType1623.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var26, var27);
                  BlockEntity var28 = var6;
                  BlockPos var29 = var28.getPos();
                  Vec3d var38 = var29.toCenterPos();
                  ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Vec3d var30 = var38;
                  float var9 = MioType1623.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                     var30, (LivingEntity)var31
                  );
                  int var32 = (
                        (((1628262825 ^ protectionSeed + var2) >>> 7 | (1628262825 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                           | (((1628262825 ^ protectionSeed + var2) >>> 7 | (1628262825 ^ protectionSeed + var2) << 25) ^ var2) << 29
                     )
                     ^ protectionSeed;
                  if (var9 >= MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var32)) {
                     MioType0042 var33 = this.m$$Tw0AfnOWDOspSRkyxvrma8FGZRj4iR7aiPkUgwJhx9G70fkvrSUGyqL5wewlSKvf6wXYrPeISsA3DsoByhrqhPDiFoy4sebaq.m$$Ik1IiSRbqZAztE8M7GAVvabFWRiJLlDZa2DDrKGNvBewC8IDRdmRB1Y5pJ3M5Sih5wuI0NXbsktUWiLLp1KSsVcilbHIJWHEv;
                     Boolean var34 = (Boolean)var33.getValue();
                     if (var34) {
                        continue;
                     }
                  }

                  if (!(var9 > this.m$$AM4mXTlflHqLEJpZ3NVq6Y709aum7wL0ZaGLo6YKHyV3cQzMGOzdDx4o6xBL1mYV1vyq0QFUqT7EoigjhYhkbx1mRwSBeGFPM)
                     && !(var8 < this.m$$l6ydWl02aeJi7fhSUNfX5kPiSENlx35oIcaNvd4cZ5vdFgtMykhyB6wCqSFzC0a4RT0kmnRxtyRhq1IBGVc8Aqabv280BviBs)
                     && (var4 == null || var8 > var3)) {
                     BlockEntity var35 = var6;
                     var4 = var35.getPos();
                     var3 = var8;
                  }
               }
            }
         }
      }
   }

   // $VF: synthetic method
   @Override
   public Object m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(Object var1) {
      LivingEntity var10001 = (LivingEntity)var1;
      int var4 = 217826314;
      LivingEntity var3 = var10001;
      MioType1097 var2 = this;
      return var2.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var3, var4);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -7599673888252837006L,
         2914912741222669003L,
         -777635282493952084L,
         8899407686648060169L,
         3389585268662621892L,
         -8185571522324674162L,
         3172766944192057853L,
         562362580357787521L,
         2767065928025379011L,
         662370629419980490L,
         2659542232518431769L,
         -155851080489935924L,
         4996109323069231457L,
         2041792217764845773L,
         -2138362785758249611L,
         -1843269610727197096L,
         -4360677143138056143L,
         -1389966628260707899L,
         -6430459394522603804L,
         4268367381939097040L,
         104157284798161454L
      };
      c = var0;
      Integer[] var1 = new Integer[21];
      d = var1;
      Object[] var2 = new Object[]{
         ":\u000e=-Z\\4\u0007z%]Gy\u00067dW\u000bo>w0a|\u0010?^\u0005\u007fz\r '\u0003yzg:D\u0018|g\"9D\u0013xw8/V\u0005VK/\u0001i\u0018p}\u0006Xr7w\u0007\u000e9*\n[j\"&yqI]&3U\f`Xo%x.\u0003[\u001b\u0001V\u0012\u0004|\u0000]I7\u000b\u0003%2\u007f\u000fx\u00021\u001bZ!b",
         "\u0018'y+Aq\u0018'nwM~\u0002lniMk\u0005\u001d<6\u001c!",
         int.class,
         "\u0011H<5n\u001e\u0011H+ib\u0011\u000b\u0003+wb\u0004\frz(0O",
         "\u0007\u0011py\\\u000e\f\u001ea64\u000e\u0002\u0011r",
         float.class,
         "$o%9]2$o2eQ=>$2{Q(9Uf#\u0006",
         "<7-d\u001b\r<7:8\u0017\u0002&|:&\u0017\u0017!\rk~E",
         "`\u001f\b>,kn\u0016O6+p#\u0017\u0002wuSC R\tveH\u0010\u001f$v=?HN8\t~g\nr\u001d\u0013k>?n\u0014\rt\u007f\u001dU\u001d6mt7j0,IW\nM&\u001fj5\u0012\u0016 qlI\u0016\u0014\u0002$Qy.`g\u0004oB\u0019B#\u00036W)~\u0016\u001dTD\"\u001f\u0015\fOBB\u001044|`\u0015A\u001a!",
         "U$\u001b5^\u0019^+\nz?\u0017U \u000e ",
         "-i\u001cPrH#`[XuSna\u0016\u0019^S\rCTyXp\u0003\\`NSd#Xh\tUW\u0017i\u000bvXe$?VEOH\u0016\u007fXt]R\u0005TCHaJ\u0012a@kRv&?XK+\u001f\u0001]csWd\u0004^ezb\u0011\u0016=ZdVs.\u007f\u0001ZhL\rzb\nq\u001e\f?\u000bVyv\u0004`S[o",
         "\u0010B\b\u000b\u0006\u0010\u000eJ\u0012Dd\f\tW",
         "sN\u0017]X)}GPU_20F\u001d\u0014D!(CNgR\u0015&@\\\u0002}\u001eXgctg){^r\u0004V\nm\u001amTG\u000eKRpaH\fJFOjF7rlQ\u007fB,pNw^V,dQ}]_\u000eXg}jw2/mOAY0FbR]]\u0012w@tug\u0004wsk\u0000Z\u007fT\u001b~[x",
         double.class,
         "}\u001d^\u0016Hlc\u0015DY/mr\u000eI\u0003\tk",
         "R%\u0019Z&\"Y*\b\u0015J!W(\nZf",
         boolean.class,
         "/\u0005dni^/\u0005s2eQ5Ns,eD2?\"v<\u0007",
         "?\u0000eV{N?\u0000r\nwA%Kr\u0014wT\":#O \u001e",
         "Bb\u0015dR]Im\u0004+?^Es\u0002w\u001dSDf",
         "]!\u0004K\u00033S(CC\u0004(\u001e)\u000e\u0002?\u0005\u0000%Op\u00020u\u001c`V!;^(nn%>}\bnh:9ivcS+\u0016t\u0015le\u001b>J*\u001c^.>\tqp\u001e\u0003)c)\\\u001f\u0018;Y,o\u0011<\u0016apa\u0014Y\u0012U*\\b<\u0004v3Zd\u0001i\t\u000ePcR\u001fR-\u001cCZ?Z\u000b\u0018J ",
         void.class,
         "\u0000\u0015c\f\u0010.\u0000\u0015tP\u001c!\u001a^tN\u001c4\u001d/%\u0017Eq",
         "Hu\u0005\bXAF|B\u0000_Z\u000b}\u000fAtmRUN\tz\u0018j}nV]iJtz\u0003\u007f\u0016\u0013WO\u000eH\u007fW'\\\u0011\u0004@GcC3xkkvM\"sag'^\u000fsa}TL\u000fP}Vq\u007f\"py`gB]|gtr@${\u0019\u0017wC3\u0007wQ@a\tVH\u0011E\u001c(}Kq)n(p",
         long.class,
         "\u00108\fv\u0018U\u0011jU\"y^\u0003%V\u000f3aj{:\u0005\u0018GAm\u0010?6\u0003qo\u0005\u0019\u001cBW@V:5EnT\u001by8G\u00107\u0014\u0001\u0010QIf\u0012\u001d\u0019gtU7xFF\u0017y$\n\u0017~dI\u0016?DwjYT\u001e\u0006Z\u0016J(!\u0012\n\u001fg;\u001e\u0017wmF\u0013z\u0004FEn#7;DLG'F@YSp\f/\u0003\nH9jvHD\u00147Zz\u000bT\u0012\t",
         "y\"u\u0003'C8)5YHYea\u007f\u0014/@\u0005\u0015@\u0017\nd3\u0010C;r\u0001\u0010\u0017z\f\u0016M\u0010!z$\u0017S#!Y'6\u0000%\u0007d,\u0002l2->40W&\u0003j\u00014B\u000b-`\u001cuF\u000f18^5\u00065\u0015?:0q16?*\fG#1`\b&v\r$X_\rmtrh\u001e%R8\u0000Weu^w<l\f,W &\u0005\\r\u00053sfZ)P9M>\u001c2Dx|tX3MI",
         "+2AF,vr;\u0016\\Ez{,\u001fP)H/hE\rE\"tn\u000e^,{}9\u00147t}g?\u001aY5`qm\u007f",
         "\u0018\u007f9Q\n\u0012Wbj\u0010w\u0018Du(lI\u0001R\u007fn\u0002\u000bOUyT",
         "&`u_<\u0004'4rP@\u0001+=\u007f\u0003)\r\u00123\u007f\u0013-k&9f\u0003*\u000f-kb\u0005@",
         "~\u0003lKZ%hS\u007f\u00005*xA}\u0017Y\u0018,\u0004#M\tO~Oc\u0016V%eVcA5#zR$\u001fKsp\\%p",
         "Z4Z3v\u0001\u000bo\bqG\u000b\u0005b\u000b4\u0019\f\u0005x\u000fH|\u001c\u001b}Sy6X\u001atb",
         "`L\u001bP\u001d7r\u000f\u000f\rs\u0018JF7e\u0012!a][nNsp~9pL\u0013WY\u0002O\u0016r3~\u0001F\u0002rW~\\T:\u0011\u007f`6\t\f\u0013Gs\u000f_\u000e.L\u0000\f\b='@Y)N?0WQ;h+1QnW~7/N\u0001\u0004N\u0001$2}\u0001i#\f`\u00077o3!Dy\u0016\r3:nr&4\u0013zw_\u001cZ\u0002/jWf\r\u00116wX\u000fNB->>",
         "\u000bVM1\u0015WH\u001dJo{K\\\u001b\u0017j\u0017y\rYJ0K.\f\u0005I|\u0012GU\f\u001ef{",
         "/B\u000b-NF<RV,%\u001cn\fO|\u001b\u0019=\u007fYH\u0015\u001a/\u001avCk=\u0010lltH\u0004\u0001\u001c]W^@\u001eLLSx\b\u0003yCQy\u001c<rMjA6\"gIqC\u0014\u0004F]qW\u000b\u000eETSk=\u000er|o\u001c7<YRmu8!EVOD\u001a\u0007mlYD)\u0018\u0018Q\"gA\rCs\u0013\u001c\u001b>YTz_H%\u00102(\\\u0003:\u0011\u0003b\u0018\u00023 ",
         "YZ\u001c\u0017\u0015a\u0016GOVhm\u0001[7G\u0018qhJ\u0012W\u0005g\fA@S\u0003\r",
         "\u0011(k\u0003b>\u0012+s\f\u00061@1p\u0005j\u0003\u0016v-]?T\u0010/.\u0013o=I&y\t\u0006",
         "h+c\u001d\u000fgs:k!Q7-\u0014oDl`c<VFw^C)[ZTBN*W]vDD\u000e`\u007fNpmhrxpA0\u0013m\u001eWGE2M\u001bYXOnHsOQS\b3[\u000b*?44`UcQ&K\u001cfJY\u001dt\u0019\u0005\"`\u0004mFD#D\u000eTYWEH\u00133]k`=\u001b\n\u0018Vgx0c[\u0005|1Vg[Pxo*kQM&\u0001",
         "\u0017!YdCC\u001c*\u001a0\"\u001f\u0014&\u0001jN-@cY4\u001czCk[1L\u0003\u0000 \\o\"",
         "EyK\u0018dr^hC$:\"\u0000K\u0018}biT|Rx\u0000AW~Cv?cJ:\u001d[\u0019a]\\\u001b@f4LG\u001c[f^i{\u0018i.C\u0017|hUfRI8EB%K\u0013Efg4W\u0011K\u0018D=\\\u00169Bd\u001bJL`cy\u00005^Zzd8>M;\u001e\u0018\u000e?K;\u0018c\u0019bIO\"\u001de7V:A\u001b>b\\\u0004\u001bF#wJmX\u00158>,>\u0013\u001ec`U}X\u0019=\u000e",
         "}SrN^\rq\u0010bH`\\1\u000fw\u001c\u001cZ7b<\u000f\r\u00000\u000es\u0012^AM",
         "\ftD\u0005mk\t\"^V\u0016u_2\u007f\u0002rg_N\u001f\u0014m`\b ]Zjf2",
         "_Nu/\u001anTE6{{2\\I-!\u0017\u0000\b\fu\u007fCWZ\u000b<}\u0014=L[/6{"
      };
      e = var2;
      String[] var3 = new String[43];
      var3[2] = "java/lang/Integer";
      var3[5] = "java/lang/Float";
      var3[13] = "java/lang/Double";
      var3[16] = "java/lang/Boolean";
      var3[21] = "java/lang/Void";
      var3[24] = "java/lang/Long";
      f = var3;
   }
}
