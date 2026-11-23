package me.mioclient;

import java.util.List;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.MathHelper;

public final class MioType1633 implements MioContract1416 {
   private final AuraModule m$$XETHK73K5nvEx6lYb7Hgy4SZHGm3LOOnnrU3XD9CEenLCPTzGD8WB1yKET86XQj9KV9gTQvC1Jcgb8iPKUtDcBBE9ibOEnTon;
   private static int protectionSeed = -1397934594;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType1633(AuraModule var1) {
      this.m$$XETHK73K5nvEx6lYb7Hgy4SZHGm3LOOnnrU3XD9CEenLCPTzGD8WB1yKET86XQj9KV9gTQvC1Jcgb8iPKUtDcBBE9ibOEnTon = var1;
   }

   public float m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1253.MioType1254 var1, int var2) {
      MioType1253.MioType1254 var4 = var1;
      ItemStack var10000;
      if (!var4.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S()) {
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var10000 = ((LivingEntity)var5).getMainHandStack();
      } else {
         MioType1253.MioType1254 var6 = var1;
         var10000 = var6.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV();
      }

      ItemStack var3 = var10000;
      int var9 = ((-1726517421 + (protectionSeed ^ var2) ^ 32) >>> 10 | (-1726517421 + (protectionSeed ^ var2) ^ 32) << 22) - (var2 << 18) ^ 176820;
      ItemStack var8 = var3;
      MioType1633 var7 = this;
      return var7.m$$0WNZtZ3aEj9w3922hkLzjpTNVo3EHGHprgsNsiyMLciMZpkuZn8h0s4hDl2QaUtTF4AkOcdpF2ZSXEXPIX9FIKO86gqxmogId(var8, var9);
   }

   public float m$$0WNZtZ3aEj9w3922hkLzjpTNVo3EHGHprgsNsiyMLciMZpkuZn8h0s4hDl2QaUtTF4AkOcdpF2ZSXEXPIX9FIKO86gqxmogId(ItemStack var1, int var2) {
      float var3 = (float)MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      MioType0042 var11 = this.m$$XETHK73K5nvEx6lYb7Hgy4SZHGm3LOOnnrU3XD9CEenLCPTzGD8WB1yKET86XQj9KV9gTQvC1Jcgb8iPKUtDcBBE9ibOEnTon.m$$na4calHmRCanUEvnIjj2obwV2onkpHyadMmIa0YsG8SGCcBic1WxJBvQOsDc7SFGnWtDAHLgEhzQzxVdHWfhBg4wBqFr4Uq7F;
      Boolean var12 = (Boolean)var11.getValue();
      if (var12) {
         int var13 = (1690269118 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
         float var10001 = Float.intBitsToFloat(var13);
         int var15 = (((-1295761735 ^ var2 + 14) + 16 >>> 16 | (-1295761735 ^ var2 + 14) + 16 << 16) ^ protectionSeed) - 14;
         MioType0431 var14 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         var3 -= var10001 - var14.m$$hMUJ8AVHTUz3I8ZhJlJLjho4dJ0MLNe44hHJ8UgpTy1MZN2fd1Z2RsJH6i82YZDMjtuehWZTnpTaH3zsb4nmLUu4uIHHkbGia(var15);
      }

      int var4;
      double var7;
      label18: {
         MioContract1002 var16 = (MioContract1002)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var4 = var16.mio$getLastAttackedTicksServer();
         RegistryEntry var18 = EntityAttributes.ATTACK_SPEED;
         ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var5 = ((LivingEntity)var17).getAttributeBaseValue(var18);
         var7 = var5;
         ComponentType var20 = DataComponentTypes.ATTRIBUTE_MODIFIERS;
         ItemStack var19 = var1;
         AttributeModifiersComponent var9 = (AttributeModifiersComponent)((ComponentHolder)var19).get(var20);
         Item var22 = Items.MACE;
         ItemStack var21 = var1;
         if (var21.isOf(var22)) {
            int var24 = ((1464012471 + var2 >>> 5 | 1464012471 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
            MioType1463 var23 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
            float var10000 = var23.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var24);
            int var25 = (943975422 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
            if (var10000 > Float.intBitsToFloat(var25)) {
               var7 = var5;
               break label18;
            }
         }

         if (var9 != null) {
            RegistryEntry var39 = EntityAttributes.ATTACK_SPEED;
            AttributeModifiersComponent var26 = var9;
            List var30 = var26.modifiers();
            double var28 = var5;
            RegistryEntry var27 = var39;
            var7 = MioType1749.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var27, var28, var30);
         }
      }

      long var31 = 4607182418800017408L;
      double var40 = 1.0 / var7;
      long var33 = 4626322717216342016L;
      float var10 = (float)(var40 * 20.0);
      float var41 = (var4 + var3) / var10;
      int var35 = (1247623743 + (~var2 & protectionSeed) ^ var2 >>> 3) - -1296771080;
      float var38 = Float.intBitsToFloat(var35);
      float var37 = 0.0F;
      float var36 = var41;
      return MathHelper.clamp(var36, var37, var38);
   }

   private double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var1, double var3, EntityAttributeModifier var5
   ) {
      int[] var10000 = MioTypeEnumSwitches3.m$$woDIb0GNpI7rIq3N0StpX866FrMDkc5TF9zoMVRZzp75mRBmWz3Cr1vceTQ3A14Hdcs2Ss9z3Tv5k4toUrtVe1Fg4KeZFjuDh;
      EntityAttributeModifier var8 = var5;
      Operation var9 = var8.operation();
      double var13;
      switch (var10000[((Enum)var9).ordinal()]) {
         case 1:
            EntityAttributeModifier var10 = var5;
            var13 = var10.value();
            break;
         case 2:
            EntityAttributeModifier var11 = var5;
            var13 = var11.value() * var1;
            break;
         case 3:
            EntityAttributeModifier var12 = var5;
            var13 = var12.value() * var3;
            break;
         default:
            throw new MatchException(null, null);
      }

      double var6 = var13;
      return var3 + var6;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -2093556431241546293L,
         -8753059764122796479L,
         1600626416399361151L,
         1528153259854259810L,
         179110600962616693L,
         -1762399595785752197L,
         -3460916769187329512L,
         -3209415061840282248L,
         -5857720155876438009L,
         1265804544298187894L,
         -3412743538409184143L,
         -3063761420138836610L,
         2139578565395642924L,
         -8101333799484215853L,
         -3390581153594198292L,
         -2768977308862966579L,
         -1803698245586073151L,
         5521196719255695229L,
         9161820033238454746L,
         9126198017243200576L,
         -772615894317099436L
      };
      c = var0;
      Integer[] var1 = new Integer[21];
      d = var1;
      long[] var2 = new long[]{980847895645963732L, 5642439560177815636L, 7889546798046373479L};
      e = var2;
      Long[] var3 = new Long[3];
      f = var3;
      Object[] var4 = new Object[]{
         "_LlQ\u0006UQE+Y\u0001N\u001cDf\u0018)Rw^\u000eZ&w_J'\u000e\u0002\u000fZ\u001f\u0010L9uD\u0011su\u000evZb V+uSPp\fVxW\u001e\u0013~8y]\u001b6\u00049N\\z!j\"QGz\bq\u001cb\\\u007f)H\u001ftcG\u001aq\u0017B\u0002l\u0010M\\x\nS)z:\u000bw~vD%\n\u0001P5K\u0018",
         int.class,
         float.class,
         "\u007f\u000f&\u0005\u001d\u0019t\u00007Jq\u001az\u00025\u0005]",
         boolean.class,
         "\rDOT)\u0005\u0006K^\u001bA\u0005\bDM",
         "k[bIS\u0005k[u\u0015_\nq\u0010u\u000b_\u001fva!S\b",
         "DH\u001cg?NDH\u000b;3A^\u0003\u000b%3TYr^qj\u0017",
         double.class,
         "{(V/|\u0000u!\u0011'{\u001b8 \\fO\u000eL.\u001b%V.$|3\u0005Z\u000eRyI.S8U,,zY_EuH\u0007B&g.:%L\u0006!\u0006\u0017!S&R}\u0001w\"\ta+\b#\"\u0003Z\u001d>\rlWS\u0005\u0010\u0001Z\"/++\u0014\"\u001fo#Nsd\u0002c\u001d73c\t|\u0017A${<q>3\u0016{",
         "X\u001e\u001b\n\"\u0003X\u001e\fV.\fBU\fH.\u0019E$^\u0013vS",
         "\u001a}B\u0002\u001eT\u001a}U^\u0012[\u00006U@\u0012N\u0007G\u0007\u001bJ\u000f",
         "4\u0012\u0010P\u001c`4\u0012\u0007\f\u0010o.Y\u0007\u0012\u0010z)(]MB8",
         "l\u001a\bkZZg\u0015\u0019$;Tl\u001e\u001d~",
         "IaZz9KIaM&5DS*M85QT[\u001dag\u0010",
         "P\u001fF\r)$^\u0016\u0001\u0005.?\u0013\u0017LD9\u0019|\u0011\u001d+4\nN\u000e;\u0007\u0001\u0013[4 +18E*\u000f+\u0002}V\"\u001c\u001a0zu\u00038-u\u0012P\u0019\u000e):/Y\u001c:\u0011.;\f\nZ\u000e\u0014\u0018h+\u001a\u0015(\"\u000b\u0000\u0000\u0001,2s\u001e>1.#D\u0000YTy!u\u0011!\u000b0\u0005q=21x\u001f\u0005\u001fY\tp",
         "e-\u001e\u001ekW{%\u0004Q\tK|8",
         "|F\u0005`\fKwI\u0014/fHcE\u001fd",
         long.class,
         "u7f\u0005V\tu7qYZ\u0006o|qGZ\u0013h\r+\u0019\u0003U",
         "!!|]\u0010 /(;U\u0017;b)v\u0014I\u0018\u0002\u001e&jJ.\t.kGJv~v:[55&4\u0006~/ \u007f\u0001\u001aw1?>#!~\n&5\t\u001eS\u0010\u0002\u001649E#!t,bCM'\b(`a\u0018\u001a8\u0010\u0014\u00048$\u0003'6@?}\u0016\u0017\nu!\u001f\u0005\u001ckv0\u0004\u0003|dW\b7!+5y\u001d",
         "\u00194wj\u0011\u007f\u0017=0b\u0016dZ<}#\t \u0001\u0016\u0014^\u0010`8\b\u0003cME%\u001d\tC:a3\u001d u;]6\u000173\u0015`$+7I.vE>\u0011@\u001eBEg<d\"c'i60KE=\u0019:i,R2\u0013)5\u001a{\u0006c+c\"x@\t!]0{B\u0016;P\u000b{-))5\u0010uC$-O)",
         "4khXrG:b/Pu\\wcb\u0011rbje#|Qx\u001fC\u0015BJqj`\u000e[\u007fM\f` ^ijib?{*P2_\u0005O]\u001ajm\u0002Zi\u001f\u000eX'OyM=v\u0013QK\u001a?>\fvUn#8\u0004\\n~<\\\u0000\u007fa\u001a\u001cC\u0017`*\u0018\u0014k\u0015F(i\bx4]O\u001f1>4@C\f4*baSq:Ts[OF0f-TsA,H\u001fdvl+Z \u0001~]kJ\u0005dol7~'Eli\u001ai\u000bD(A-{\u001c\u0005n\u0019.m\u001c\fLE\u0014M\u001f\u007f+{-93\\LJ<A\u0015LJp\b\\+{xC\u0003}\u000bZJ\\\nh0F,\u001f\u0017L/x",
         "\u0001-\u0006\u0006x\u0003\u000f$A\u000e\u007f\u0018B%\fOgY9\u001b\u001f |<\n\u0010\u001d\\$\u0014\u0019\r\u007f\u0006z?T\u007fC;r\\X>\u001f\u0018[\u0001?1l>d*;\"q_E\u0005\u0016#b\u001ek$:\u0019y8K\u0015?\"P,@4(qg A-\u001a}\u001a\u0003i\u0002\u00002{\u0013d_]\u0001p] \u000e\t2zZC\u0014\u0015-x\u0012g",
         "w+\"\r\u0010<y\"e\u0005\u0017'4#(D<\u0010m\u000bi\f2eU#IS\u0015\u0014u*]\u00067k,\th\u000b\u0000\u0002hy{\u0014L=x=d60\u0016T(j';\u001cXyy\n;\u001cB\nk\n\u0018\u0000i/X'8\u0004_9eX4\u001aK,g!3d()d6O\nn\u001eF\f\u001e5.\u001b;-56NwI-8",
         "O\nR\u0015\u001a\u0016O\nEI\u0016\u0019UAEW\u0016\fR0\u0017\bEM",
         "5FW%{\u00035F@yw\f/\r@gw\u0019(|\u00128$X\u007f@Oje\u0019\u0004\u0012\u00109%",
         "\f=*Y\u001a\u0001\u0019}\"Uw\u001dNk\u0004sL;&7\u0019\u000f9\u001f.!\u000bt<@\u0019(,SI\u0013\u0002!\u0019[2@%'.G\u0013\u0002\u0019\r\u001d_K\u0018\u00189\u0000qN5:\t\u0017I\u001e\u0016\u0007\u0003yL\u0011&2\u0005v\fM\u0018\u000bx|hLAY#\"O>@\"8\u001aeG4\"\u00177\u0004>9'~\u001ay\t<$7\u00195HAR79LH\u001b\u000e G",
         "\u0018a.C+SHc;x/\u0006Xn\u0001%\b\u001a=P\u0004$\u0017XOOt**h\u0010L\u0000\u001a*MHb\u0006@\u000fn2cxD*j6>\u0019\u00172v\u00057\u0001*\f\u0010\u001ab}*pp\u000fL\u0004F+\u001aN_\u00164\u000fH\bs)\u0018\u0015x(h<$#jO|?\u0012vL\u0011J\u0019\u0005vW5N\u0004\u001b e\u0015gD\u0004(IJn=\u0015.Lt7#\ns\u0014\u0012s-\u001aw*",
         "G\u007f\u0012/\u0006$Ld\n}gp\u001aa\u0016)\u000e|#o\u00169\n\u001aFh\n9Y{Ex\u0017tg",
         "5\u0006\"~q9,\u001d9\u007f\u0010>2\u00048C*ihY@u)/e\u001b)(rh;a",
         "\b&4\u0015$]\u0002)$NOWU>\u0000D3Mo%\u0004A(_OB6G,\bS;'A)6\n%8\u001cqPN+(\u0018O",
         "@\"oO^|F=x\u0011ew\u00118f\u0016\tEB|:Ne-Etv\u000f\u001c-\u001f(aq",
         "%@\u000fkq=#_\u00185J6tZ\u00062&\u0004%\u001b]otS%X\u000128nw\u001e\fdJn}G\u000524<{LWU",
         "$\rQUW\u0001+UQ\u00018b\u0000InhY[+R\u0002c\u0005\t:q`}\u0007i\u001dV[B]\byqXKI\b\u001dq\u0005Yqk5oo\u0004Gi\r|VRET\u0006\u000fU\u0005v]\nVpCtJ\u001d^be`K\u001ba\u000es|U\u0004\u000e]CJ^xrXdhv*\bnbx[\u000evO\u0000x@$}\u007f9SH\"\u0001\u0002R\u0006A/@?EZSzQFT\\VD",
         "\u0000\f`\u0012^,N\u000e9Udr_\u0012)B\tkz\u001c~Q-kB\u001cnN\t{b\u0014nN\u001fLS\u000f{@\u001e\u0017B\u0017f\u0013\u0004nS\u0011c-",
         "(\u0012%Qui(HyF\u000buzWuFgG,\u0012(\u001e7\u0010'\u001bq\u0011:w+Kh^\u000b+ySh\u001fj(iN%!",
         "W3CYW:Wi\u001fN)&\u0005v\u0013NE\u0014U:M\u0018\u0015CXd\u000b\u0013P<\u0019uO\u0017)r\u0003t\u001dHT3\u000bo\u0001)",
         "Z\"\t--b\nbE'\u001c8^dXzp\n\n%\u0003#']\n\u007fJ$\";NqZ \u001cdTj\u0001#z Zz\u0005\u001d%:A!\u0006{a4Q%8${/\n&^`u?\u000e\u0018",
         "\u0002\u0003^FAf\u001a\u0002D\u0003x3G@\u007f:)=9QE&\u001e7\u000b\u000fJ\u001a\u0019+%=z\u001f4,7\u0002\u001f\u0017\u0005l''z\u000640\u0013\u0005[\u00051\u001d\u0004)ZA\u0019*\u0016>\u001b\u0007A)\u0000>\u0012%\u001d\u0013 =aB#*T\u0011B%\u0012;,7R#(\u000f1\te\u0011\u001b\u0004\u0010)D#\u0004\r\u0005\u0012XEG\u0010!\rfzD(\f\u000bQG\u0016n\u0001]#G\u001c7\b\u000b]\u0015\u001a<ZlI\u0000En\u0004\u0000Y\u0001\u0017fkQG\u001b\u001b1\u0015\u0003A\u0010IV",
         ">UPlY?+\u0015X`4#|\u0003o@\u000e~?p_lD;:dz~\b\u0007i\u0013dCe|\u000bRRMPz:J\u0005;L\u0002`wWeV\u0000\u000eMtpR/\tlqr\n)3FdCn\b\r\u001f^|r\u0004\u0019\u0014yzR\n7@\u007fOd\b!l]LO$\u0016VMJI\u00017L}KX\u0007a\u0012f\u0000\u000f((R\u0003a\f85\u001f=",
         "\u0018\u00112\u001f|\\\bC+F\u0004\u0007\u0014\u001c83e\u001f\b&05c\u001e\u0019\u001e:yo\u001b\u0015Jj\u0012:\u0012\u0018\u000bWD`\u0002\u0010\u001d)\u0016f\tBz",
         "w\u007f\u0018lb\u000fnd\u0003m\u0003\bp}\u0002Q9_+)z;g\u0002t\u007f\u0004ia\t&\u0018",
         "jV|&\u0007k7\r;x}eq\u0003gp\u0014f\u000b\u0013duCbr\u0002bp}",
         "0OI\u001aA\u001e;TP[z\u0010;OP}@@m\u0011(@\u0000FdEDP\u0001\u0014l*",
         "D^g-\u0006VJ^/cyDD\u001b\u00036\u001dVDgl4\u0007EH\u001a-<\u001cY)",
         "1X\"g\u001dL<\u001f!+q\u0018p\f[i\f\u001aaEZ\u0019\u001c\u0000\u0011] b\u001d\u00103CZ04\u0013\u0012Z\u007f\u001388=Kcf/\u0012\u0017Jc7\u0010\u0003g\\O\u001b\u0013>\u0017]P\u00076\u0011bbS`M\rlKYh#\u0011lN#aH\f\u001eBC\u001a\u00158dZA\u0014\f\u0019\u0018\u0011oa\u0012\u0016\"oD\u0004;\u0013\u000eR\\Y\r\u001f?\u001e~ \u001c\u0019: '>\u0003DbFc0\u0013@\\",
         "C7\r \u001aJG'\n|p\u0013\u0000t_\u001b6$P\n\\-=\u0014\u001d'\\uJLL;#6\u0012\u000ep\u001e9#K;l\u0017'<\n\u0019W\u001e\u001c%\u00013h3\u0006\u0001\"\u000eO%5\"@\u0016\u0014#[$<\u0012\u0016\u0001\u000e\u0019\f*bd.'7\u001d@ )~\"-|\u00157\u001c1&\u001d\u0016&\u00077F\u00127\u001e4\u0015\u0011C\u0019\u000bDOO\u001c(\u0019=O\u0015@?g8\u0012\u0015\u00128\u001e)\u0014\u0010,a\u00006IHJ%\u000e&Mv"
      };
      g = var4;
      String[] var5 = new String[48];
      var5[1] = "java/lang/Integer";
      var5[2] = "java/lang/Float";
      var5[4] = "java/lang/Boolean";
      var5[8] = "java/lang/Double";
      var5[18] = "java/lang/Long";
      h = var5;
   }
}
