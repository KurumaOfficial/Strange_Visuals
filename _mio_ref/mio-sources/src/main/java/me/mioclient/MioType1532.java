package me.mioclient;

import java.awt.Color;
import java.util.function.Supplier;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;

public class MioType1532 {
   private static HUDModule m$$I83SmjFEQ0MjxuGnW8O1cPhNPZWu44Jh8o6I5iz4VNPACCSP854G3PIogo7r6xupI45REGMMe8wkj5beZSDoO37x7YSLtKeib;
   private final Supplier<Text> m$$VTBx4FqNb6xQeOCux36bbQdkIalVrR9beZHLqGjzqHWOWapsG99Z8yyfW9ypM5xTlUrPGYDEgLFzvdWMGZpcEwj6JWPB5eijR;
   private final Supplier m$$IFZ3aPpgiVgZ55z2I7WWfhhLYrLWxIwTG74n8O1R55D7KfciP2r2uRgTEu9T35ak7MHi12mpJKxTQtf8Uxm3R4dQUFBo358dD;
   private float m$$catK4NAIu7ErX9JtxN6z4hHaUJRpKiO34AqJcxP4CL1LhFYh38tr2rQw5JkrxdBtKQBu4QMlFoSaqvBXcIgBMqaPnzjeN67Zk;
   private Text m$$iQpkedvNA2WdxGQv2X03vcFQV2Vu2949KiLwuNLMEXU0BdpIqbf4RZKqVKrSErJ3Xi9szwd8QMNqk4oXoM6NDeA35j0NkLuuQ = Text.empty();
   public final MioType0150 m$$OiEuAOlBz8oeR2CbZybPJw7mNT420GjPO3L1g7gRQvawoyX7rrhdDonqsHepmsdHf5RNBITsQ6dhuztxpWLyUx9eWoajVFKrB;
   private static int protectionSeed = 200885086;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] k;
   private static final String[] l;

   public MioType1532(Supplier<Text> var1, Supplier var2) {
      int var3 = 1073741824;
      this.m$$OiEuAOlBz8oeR2CbZybPJw7mNT420GjPO3L1g7gRQvawoyX7rrhdDonqsHepmsdHf5RNBITsQ6dhuztxpWLyUx9eWoajVFKrB = new MioType0150(2.0F, true);
      this.m$$VTBx4FqNb6xQeOCux36bbQdkIalVrR9beZHLqGjzqHWOWapsG99Z8yyfW9ypM5xTlUrPGYDEgLFzvdWMGZpcEwj6JWPB5eijR = var1;
      this.m$$IFZ3aPpgiVgZ55z2I7WWfhhLYrLWxIwTG74n8O1R55D7KfciP2r2uRgTEu9T35ak7MHi12mpJKxTQtf8Uxm3R4dQUFBo358dD = var2;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, float var2, float var3, Color var4, boolean var5
   ) {
      if (this.m$$catK4NAIu7ErX9JtxN6z4hHaUJRpKiO34AqJcxP4CL1LhFYh38tr2rQw5JkrxdBtKQBu4QMlFoSaqvBXcIgBMqaPnzjeN67Zk == 0.0F) {
         int var10 = 329914885;
         float var9 = 0.0F;
         MioType0150 var8 = this.m$$OiEuAOlBz8oeR2CbZybPJw7mNT420GjPO3L1g7gRQvawoyX7rrhdDonqsHepmsdHf5RNBITsQ6dhuztxpWLyUx9eWoajVFKrB;
         var8.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var9, var10);
      } else {
         MioType0674 var10000 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
         int var12 = -1920533816;
         MioType1532 var11 = this;
         Text var13 = var11.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(var12);
         float var6 = var10000.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var13.getString());
         MioType0042 var14 = ((HUDModule)NativeBridge.module(HUDModule.class)).m$$WVn6oxaxfOvF4HOVKt4fVtRzcDnadXntYHp3hUpAydsuoQopj7JIOMCFJv7KYs6fKWakPsECXmFpYJLNDohLyVnuhlFFGLXcC;
         Boolean var15 = (Boolean)var14.getValue();
         if (var15) {
            float var17 = var6;
            MioType0150 var16 = this.m$$OiEuAOlBz8oeR2CbZybPJw7mNT420GjPO3L1g7gRQvawoyX7rrhdDonqsHepmsdHf5RNBITsQ6dhuztxpWLyUx9eWoajVFKrB;
            var16.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var17);
         } else {
            int var20 = 329914885;
            float var19 = var6;
            MioType0150 var18 = this.m$$OiEuAOlBz8oeR2CbZybPJw7mNT420GjPO3L1g7gRQvawoyX7rrhdDonqsHepmsdHf5RNBITsQ6dhuztxpWLyUx9eWoajVFKrB;
            var18.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var19, var20);
         }

         if (this.m$$catK4NAIu7ErX9JtxN6z4hHaUJRpKiO34AqJcxP4CL1LhFYh38tr2rQw5JkrxdBtKQBu4QMlFoSaqvBXcIgBMqaPnzjeN67Zk > 0.0F) {
            Color var21 = var4;
            double var10001 = var21.getAlpha();
            int var22 = 1073741824;
            double var10002 = this.m$$catK4NAIu7ErX9JtxN6z4hHaUJRpKiO34AqJcxP4CL1LhFYh38tr2rQw5JkrxdBtKQBu4QMlFoSaqvBXcIgBMqaPnzjeN67Zk * 2.0F;
            long var23 = 4591870180066957722L;
            long var25 = 4607182418800017408L;
            double var31 = 1.0;
            double var29 = 0.1;
            double var27 = var10002;
            int var7 = MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
               var4, (int)(var10001 * MathHelper.clamp(var27, var29, var31))
            );
            if (var5) {
               int var34 = -1920533816;
               MioType1532 var33 = this;
               MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                     var1, var33.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(var34), var2, var3, var7
                  );
            } else {
               int var36 = -1920533816;
               MioType1532 var35 = this;
               MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var1, var35.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(var36), var2, var3, var7
                  );
            }
         }
      }
   }

   public void m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(int var1) {
      int var3 = ((836194582 + (protectionSeed - var1) >>> 6 | 836194582 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var4 = Integer.reverseBytes(var3) ^ protectionSeed;
      float var10000 = Float.intBitsToFloat(var4);
      int var6 = (
            (((-2051353655 ^ protectionSeed + var1) >>> 7 | (-2051353655 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-2051353655 ^ protectionSeed + var1) >>> 7 | (-2051353655 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      MioType0205 var5 = MioClient.m$$nsR17iH5wJHLjSTYrGE0hcxBeL8FLk4Muy51DLlkFQTS3wyyIcVlRKLYV1FQikKMQe9tzN5qaDWcPXn0bwVUhvwCWagzVqAO5;
      float var2 = var10000
         / (
            var5.m$$W6yAqq7NUF8FZxCu6GZoWG1N6bXkli5SFNdKPs3sWLMG54qBaj3dQ9npgiNmpqh1RPknXlFhxgrseTogidNXaQShc4zMQSsxV(var6)
               >> ((-1444808932 + var1 >>> 15 | -1444808932 + var1 << 17) ^ var1 >>> 4) - protectionSeed
         );
      int var8 = (
            (((-999056853 ^ protectionSeed + var1) >>> 7 | (-999056853 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-999056853 ^ protectionSeed + var1) >>> 7 | (-999056853 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      MioType1532 var7 = this;
      if (var7.isDrawn(var8)) {
         this.m$$catK4NAIu7ErX9JtxN6z4hHaUJRpKiO34AqJcxP4CL1LhFYh38tr2rQw5JkrxdBtKQBu4QMlFoSaqvBXcIgBMqaPnzjeN67Zk += var2;
      } else {
         this.m$$catK4NAIu7ErX9JtxN6z4hHaUJRpKiO34AqJcxP4CL1LhFYh38tr2rQw5JkrxdBtKQBu4QMlFoSaqvBXcIgBMqaPnzjeN67Zk -= var2;
      }

      float var10001 = this.m$$catK4NAIu7ErX9JtxN6z4hHaUJRpKiO34AqJcxP4CL1LhFYh38tr2rQw5JkrxdBtKQBu4QMlFoSaqvBXcIgBMqaPnzjeN67Zk;
      int var9 = (
            (((1201653183 ^ protectionSeed + var1) >>> 7 | (1201653183 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((1201653183 ^ protectionSeed + var1) >>> 7 | (1201653183 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      float var12 = Float.intBitsToFloat(var9);
      float var11 = 0.0F;
      float var10 = var10001;
      this.m$$catK4NAIu7ErX9JtxN6z4hHaUJRpKiO34AqJcxP4CL1LhFYh38tr2rQw5JkrxdBtKQBu4QMlFoSaqvBXcIgBMqaPnzjeN67Zk = MathHelper.clamp(var10, var11, var12);
      if (this.m$$catK4NAIu7ErX9JtxN6z4hHaUJRpKiO34AqJcxP4CL1LhFYh38tr2rQw5JkrxdBtKQBu4QMlFoSaqvBXcIgBMqaPnzjeN67Zk > 0.0F) {
         Supplier var13 = this.m$$VTBx4FqNb6xQeOCux36bbQdkIalVrR9beZHLqGjzqHWOWapsG99Z8yyfW9ypM5xTlUrPGYDEgLFzvdWMGZpcEwj6JWPB5eijR;
         this.m$$iQpkedvNA2WdxGQv2X03vcFQV2Vu2949KiLwuNLMEXU0BdpIqbf4RZKqVKrSErJ3Xi9szwd8QMNqk4oXoM6NDeA35j0NkLuuQ = (Text)var13.get();
      }
   }

   public float m$$yJ2fMie2GMSsreaBAtATYuRGBHFklZiD8PF6WvNmvSEV8HDwFbuqxeNO9cB37wbOk6bjgiXL3SoZq6HjmrP8XXjaZbKp8jGCf(int var1) {
      return this.m$$catK4NAIu7ErX9JtxN6z4hHaUJRpKiO34AqJcxP4CL1LhFYh38tr2rQw5JkrxdBtKQBu4QMlFoSaqvBXcIgBMqaPnzjeN67Zk;
   }

   public boolean isDrawn(int var1) {
      Supplier var2 = this.m$$IFZ3aPpgiVgZ55z2I7WWfhhLYrLWxIwTG74n8O1R55D7KfciP2r2uRgTEu9T35ak7MHi12mpJKxTQtf8Uxm3R4dQUFBo358dD;
      Boolean var3 = (Boolean)var2.get();
      return var3;
   }

   public Text m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(int var1) {
      return this.m$$iQpkedvNA2WdxGQv2X03vcFQV2Vu2949KiLwuNLMEXU0BdpIqbf4RZKqVKrSErJ3Xi9szwd8QMNqk4oXoM6NDeA35j0NkLuuQ;
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -8047606822103634998L,
         1611846834948332236L,
         1112828220883140302L,
         -4645312720026572140L,
         8765954799578998299L,
         6404018969746732737L,
         -4862931797949052668L,
         -8652116655355246345L,
         4000894015741804716L,
         -3374304180096080454L,
         2554426369307711436L,
         4825800385675872109L,
         6635412831550003203L,
         -5777639135824822226L,
         -6770784815508911269L,
         -5351130377197182682L,
         6873558297230367619L,
         -7075943366449274659L,
         982137719917955927L,
         6403673703326616234L,
         -4930284671568810255L,
         1569137131813064121L,
         -4925244815276321127L,
         -7410219572647799450L,
         -4988220366923846552L,
         -7159308700622585285L,
         5183317679766095137L,
         -4714238441918196543L,
         5587528966729817592L,
         -3260393643451519958L,
         2230172918348561722L,
         763336288638472724L,
         -7484481952333290792L,
         -4847820092427468874L,
         -3246146987056624409L,
         3390158560816923742L,
         3636730624153574975L,
         -1239813631744035955L
      };
      e = var0;
      Integer[] var1 = new Integer[38];
      f = var1;
      long[] var2 = new long[]{3238153334556495927L, 7884104111769177950L, 8182038213670950805L, 5521369271280548685L, 6098070903029915646L};
      i = var2;
      Long[] var3 = new Long[5];
      j = var3;
      Object[] var4 = new Object[]{
         ".E$1\u0018G Lc9\u001f\\mM.x4k4eo0:\u001e\fMOo\u001do,D[:?\u0010ugn7\by1\u0017}(DF!Sb\n8m\rFl\u001b3g\u0001\u0017\u007f63g\u001bdm6\u0010{0A^\u001b0\u007f\u0006Wcd<a\u0012Ba\u001d;\u001fqGb\nGq7p@0\u0016Nwu=\u0011=M\u0017\u0019O\u00110",
         long.class,
         int.class,
         "#8\u001aFn:>-Bd/7&+",
         "9W&\u001dJa7^a\u0015Mzz_,T\u0017V\u000e\u0000g\nzF\u0017fC:tB7xm1Ht0^I\n@i\u0017Ee\bfw\u0004yN\u0012QO2qY!\u0012a\u001c@d8Wi\u0002\u0005I)RYl@c\"\u0017@$J`F\u0011DeUX&P;9\u0002K\u001a\u0016x\u0002Jo?T;e\u0002~6\u001ag\u0006C]AU",
         float.class,
         void.class,
         "{\u0003`U{\u0012p\fq\u001a\u0017\u0011~\u000esU;",
         boolean.class,
         "\u0002kAUw\r\u0002kV\t{\u0002\u0018 V\u0017{\u0017\u001fQ\u0007N,U",
         "u<Gbw6~3V-\n.m4_d",
         "\u001e\u00118gW7\u001e\u0011/;[8\u0004Z/%[-\u0003+\u007f|\tl",
         double.class,
         "AP\u0015d!\bJ_\u0004+I\bDP\u0017",
         "\u007f!Idsdq(\u000elt\u007f<)C-i_K)=Z\"fV\u0007VorH@+\u001fQn]j\u0005\u001fH,z }\u0002nI>|r\u0016B/n`\u001e3QvFX\u000b>EyI\"%#d]De4\u0011^yQ\u007f)\r0S_j&%Xx8e\u001d-<.`Q\u0015ShwD\\\u0002PY^zp\u00100E\\",
         "\u000ft+ e\r\u0004{:o\u000f\u000e\u0010w1$",
         "TZa\u0015w7ZS&\u001dp,\u0017Rk\\.\u000fwe;\"-9|Uv\u000f-a\u000b\r'\u0013R\"SO\u001b6H7\nz\u0007?V(KX<6m1@r\u0003\u001bw\u0015cO$\rD6\u0001W\u007f\u000b*0}S})\u007f\rMk\tL_3v\\+\bXjcl\u0017=F\bpgv>W\u0013v\u0007y\u001fo TP(1z",
         "7p\u000bf|o<\u007f\u001a)\u001da7t\u001es",
         "Wf@HD\nWfW\u0014H\u0005M-W\nH\u0010J\\\u0001T\u001cS",
         "\u0011ZTO\u00058\u001fS\u0013G\u0002#RR^\u0006Z0\u001ax#Q \"6y\tA:/&u8l\u000f;*u;q!.Ju\u0015n8d=x-i\u001d\u00138\f<z) LJ\u000fTYe\u0015R\bu/=/P\bF\u001d\"3N\u0003J\u001d2\u001elLw\u001b;\u0017x\"Q\u0004\u001d\u000e\n7r$\r(i.\u0016!\u0013=KIK\b",
         "80Tbh\u0016&8N- \u0016<2Vj)\r|\u0002Ws6\u000f;4P",
         "mB\u001cFv\u0011fM\r\t\u0011\u0013sF\rB*",
         "H^|N#\u001bA_g\u0016J\u0000\u0002icB5\u0007y\u001chMz\u001d\u001eZ\u007fW,aD_fO,\u000eH\u001caHJ",
         "8I%\u0003%^f\u0015<S][o\u0005\u001cZ%TkylO;\u0004~\u001e*X!R\u0002",
         "4\\\u001a}Dwk\u001c\u001a'=b\"\u0000\u001f8\\cbk\u0007.\u007fyK`\">Ywbf\"-d@\\\u001c[\u0013wEw~,)QYvm\u0001s\u0003[Bg\u0001=FGsr*\rs6TH8\u0006q\\4r-\u001d_uVO= p:vL\"\u007fo`rn\bzq\\ph(\u0012}MHQ'\u0013WhlF\u000fC\u0001>4E\f2Mfw\u0010f\u007fF9qC\u00053Cb?,",
         "9\\\u0007\"!\u0010b\u0010\u0000}FEc\u0007\u001a)/IZ\t\u001a9+/9\u001a\u0001  @5Y\u0006'F",
         "*!\u001cQ\u000e\u007fn-[D\u007fay>9T\u0005or-b\u0017\u0016l{{\u0001T\u001fvmB",
         ").S-P\u001e%(\u0005r!\u0015tiU%M' (\u000e\u007f\u0019p)sU.A\u0016txD!!@\u007fuY\"G\u001dtdVB\u0011\u0016yyU$L\u001dhv5rG\u0010uuS/L\u0001z\u0015",
         "j-\u000e\u0018\u0001+j&\u0007X{,=8#\u0005\u00076\u0007#'\u0000\u001c$'DP\u0015\u001d}'#\u0016\u0002\u0007+[xP^\u0012'*4\b\u001dGM",
         "M!w(\u00135\n!(\u00100\u0014\t\u001d\u001dq\t?\u0012q\u0016-[.1\u0013\b/;\t\u0016(7uZm1+>aZ\t1v,Y9!/\u001cqo;\u0019<%'m\u0006\u0012O&p^\u000f\u001e\u0016\u00036\\\u0018\t\u001e\u0011\u0010H\u0019\u000f!}\u0006T\u0007\u0010N.6b\fl2+\u0011@$>H\u001d\u0017P\t\u001a6<uP\u00120=\fL)\u000eo\u000f<!,\u0001 \u0003Lua\u0004`\r+3v\u001e6q",
         "^u\u001d7\u0001\nRsKhp\u0001\u00032\u001b?\u001c3Ws@fKdRwA1\u001a\u0015\u001e/\u0002dpXWt\u00122\u0001\u0014\u000f7GXL]T'\u0011)\u0000\u0005\u0017r{dI^\u0007$\n(\u0011\u001dRN",
         "W^*}@WR\u00025w*@\u0017\u0013\u0015)[lBFuQwk\u000bq\u0018gaX\u0005p\u0018puj\u0002yt}zF_^wLdcW|\u0012l\u0011^d{\u000fX\u0017\u0019Bu#u\u0011Ib\u000e,oED}Z2nJ\u001cag)qzAu_:xP^Vc-xKI}o#NqEP\u00038Rs~@O\u0014\u0017\u0013T]\u000f6pUCGYJ.[C\u000bC-hLY]?",
         "\u0010$WRP+\u001eeTV1z\u0010il]^s\u0004.S\u000fH,B\u0015",
         "hPCx(/aQX A0u\u0007Wb=88kxP\n\u0018\u000b\u0013mb\u0019nfFfz\u0018?aW^Zq(+\u0017IB\f0hOed\u00101\u0006p\u0018#>%:mJ \u00130dgtG>\u001eajdQ!(\u0004GF#>)={\u001at\u0005'(F\u007fs%\u001e3OxR\u001c\u0017\u001bQTP;2+tH\u001dx$?\u001bZz>3%M&#\"+ ZWg.l5+",
         "M:W6frY8Dj\u0014iC$Y\u001cuq_\u001eQ\u001aspN&[V-a\u001b<F;(nT06frmH\"P;y|GB",
         "_\b\t-kY\u001b\u0004N8\u001aM\f\u0017\u00173v\u007f]PKk!(\n\b\t8|K\u001a\u0006\u001a4\u001a",
         "u\u001a^lu+y[\u001d3\u0012;rV|<v)r*I:t-$\u0015\u001b,+k\u001f",
         "ACh1F*\u001e\u0003hk??W\u001fkfn0=ukj\u000e` Qihda<\u007flI~5\u0016\t,D|#\u0014SjuO*4UKsF\u0014AJ(J{\bF\\D^F7=\u0002}s\u0007\u00070O~O\u0005$\u0006]m>C\u0019\u001bKkidg;bsTX'K\bh`Zc\u001eImjB\u0002FWV\u000f\u0003cAZ~~O;\u0002\u000f\u00146N<KOspY&\u001d3(t\u0001%\u0014PdqZk{",
         "Hx\u000eQ\u00154_<O[{2Hz\u0018Q\u0000%ou\tF\u0000H\u001cu\u0013\u001b\u0007/Zb\tM{qTbEW\u001c7Cx\u0013+"
      };
      k = var4;
      String[] var5 = new String[39];
      var5[1] = "java/lang/Long";
      var5[2] = "java/lang/Integer";
      var5[5] = "java/lang/Float";
      var5[6] = "java/lang/Void";
      var5[8] = "java/lang/Boolean";
      var5[12] = "java/lang/Double";
      l = var5;
   }
}
