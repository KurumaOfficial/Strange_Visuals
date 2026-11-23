package me.mioclient;

import net.minecraft.block.AnvilBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ProjectileItem;
import net.minecraft.item.RangedWeaponItem;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class NoInteractModule extends Module {
   public MioType0042 m$$bPsZgWDJeyUh1yXOq9R2RtN5hWxor8FUObvSuj1nuq7Dbj5IH1cfqGa64efomENfyQui2o74t1mJUXZLo5oDNsdFtxm2JVDbv;
   public MioType0042 m$$TWGle5b0XHlautmrOejLbGKV7qr3EQ341jfPuB1b9PrUuxFdTq2AH2B4GmhjsMtQEgniHQyEcun4MUH0YJHV4wHIGsFG5VHLf;
   public MioType0042 m$$H4ziGGQM3wwbYCt70FHjSGcl4NXOMl5rAxwO6Vwb1GzrgTfHxXFQphFE9U5tM2taURikOp2t0O226zKJTRAlwg7hh59u9T7NM;
   public boolean m$$kcz1RC6cjFz9EJixaV4VFNftyswgWLzBs03Z8QKmUHeHERy5lWXuqxAAxpoINSyNu9yoZf15PTKFXJaDhzV3IXsJD3cCuVt6Q;
   private static int protectionSeed = -1069278305;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final Object[] i;
   private static final String[] j;

   public NoInteractModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      NoInteractModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   public static boolean m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(ItemStack var0, int var1) {
      ComponentType var3 = DataComponentTypes.FOOD;
      ItemStack var2 = var0;
      if (!((ComponentHolder)var2).contains(var3)) {
         ItemStack var4 = var0;
         if (!(var4.getItem() instanceof EnderPearlItem)) {
            ItemStack var5 = var0;
            if (!(var5.getItem() instanceof ProjectileItem)) {
               ItemStack var6 = var0;
               if (!(var6.getItem() instanceof RangedWeaponItem)) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public static Hand m$$Qm9Yz3cwAXR10Hd3qPifcSvmjr0SmfE7w96DWNHcMeQS69HZt1YhTDQLoewbIFLBKTA4sPyFzBXbjm6gw808kM6iOUyvepU34(int var0) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var1 = ((LivingEntity)var3).getMainHandStack();
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var2 = ((LivingEntity)var4).getOffHandStack();
      int var6 = -1350310522 - (1069278304 | var0) ^ var0 >>> 1;
      ItemStack var5 = var1;
      if (!m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var5, var6)) {
         int var8 = ((-1015872992 + var0 >>> 15 | -1015872992 + var0 << 17) ^ var0 >>> 4) - protectionSeed;
         ItemStack var7 = var2;
         if (m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var7, var8)) {
            return Hand.OFF_HAND;
         }
      }

      return Hand.MAIN_HAND;
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var1, BlockPos var2) {
      NoInteractModule var4 = this;
      if (var4.isToggled()) {
         MioType0042 var5 = this.m$$H4ziGGQM3wwbYCt70FHjSGcl4NXOMl5rAxwO6Vwb1GzrgTfHxXFQphFE9U5tM2taURikOp2t0O226zKJTRAlwg7hh59u9T7NM;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6) {
            ComponentType var8 = DataComponentTypes.FOOD;
            ItemStack var7 = var1;
            if (!((ComponentHolder)var7).contains(var8)) {
               return false;
            }
         }

         BlockPos var10 = var2;
         ClientWorld var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var3 = ((World)var9).getBlockState(var10);
         MioType0042 var11 = this.m$$bPsZgWDJeyUh1yXOq9R2RtN5hWxor8FUObvSuj1nuq7Dbj5IH1cfqGa64efomENfyQui2o74t1mJUXZLo5oDNsdFtxm2JVDbv;
         if (var11.getValue() == NoInteractModule.MioEnum0841.SPAWN_POINT) {
            BlockState var13 = var3;
            NoInteractModule var12 = this;
            return var12.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var13);
         }

         MioType0042 var14 = this.m$$bPsZgWDJeyUh1yXOq9R2RtN5hWxor8FUObvSuj1nuq7Dbj5IH1cfqGa64efomENfyQui2o74t1mJUXZLo5oDNsdFtxm2JVDbv;
         if (var14.getValue() == NoInteractModule.MioEnum0841.BLOCKS) {
            int var17 = 1535630117;
            BlockState var16 = var3;
            NoInteractModule var15 = this;
            return var15.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var16, var17);
         }

         int var20 = 1535630117;
         BlockState var19 = var3;
         NoInteractModule var18 = this;
         if (!var18.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var19, var20)) {
            BlockState var22 = var3;
            NoInteractModule var21 = this;
            if (!var21.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var22)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(BlockState var1) {
      int var3 = 52081136;
      MioType0406 var2 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      MioEnum1200 var4 = var2.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var3);
      if (var4.m$$QMWWEWV0qEXEEmxeMmu4sFODi6XD478JWJrXQLbs2qHo0nTkQqkI8U5HgPxbJvivg2NKy0mJ5TBoANaRSlJSqmqhu1TvRY0ap()) {
         BlockState var5 = var1;
         return ((AbstractBlockState)var5).getBlock() instanceof BedBlock;
      } else {
         int var7 = 52081136;
         MioType0406 var6 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
         MioEnum1200 var8 = var6.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var7);
         if (var8.m$$GPnbVS9PPHQGV8R5X62isqWrN5VOVMOOngn6pqF39jTYcyioFP5ErPFCulirjnluWDGRA0NZvlxdQhJAVN2GxdCo1Sg175RkA()) {
            BlockState var9 = var1;
            return ((AbstractBlockState)var9).getBlock() instanceof RespawnAnchorBlock;
         } else {
            return false;
         }
      }
   }

   private boolean m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(BlockState var1, int var2) {
      BlockState var3 = var1;
      if (((AbstractBlockState)var3).getBlock() instanceof AnvilBlock) {
         return true;
      }

      BlockState var4 = var1;
      if (((AbstractBlockState)var4).hasBlockEntity()) {
         BlockState var5 = var1;
         if (!(((AbstractBlockState)var5).getBlock() instanceof BedBlock)) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00dbn\u00b5!\u00a2\u00e2\u00dc\u00f4\u00c4\u00a7",
         "N\u009f\u00f6\u00b9r\u00e1\u00f3\u00ec\u00a4\u00f9\u00df\u001cY>}\u0002\u00fe\u00e2v\u0016\u00fe\u0004W(\u00b5<\u00d0\u00139\u00e1\u00dbq\u0096\u0002\bQL\u00bc\u00a8V\u00b9\u0080\u008a\u00da\u00dfvd\u00f9k"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -2996355340826176778L,
         6391868177285128794L,
         -6136119656338468764L,
         554054865663872243L,
         -4775477002799934023L,
         -6742208494803886050L,
         5172538282549344173L,
         -6077010390540916266L,
         687531351774136977L,
         1856642319207254160L,
         1868677218227553376L,
         -3774165081061193812L,
         4002850936272872317L,
         3332858705909689650L,
         1370881693580477402L,
         3536326935665819886L,
         5756071406247409013L,
         2188360471929390831L,
         6691031715958463350L,
         1460734914353632335L,
         -3985577597481238900L,
         -4611897761868193305L,
         -7070173945178243291L,
         -2873443816925123558L,
         -5671531729722643579L
      };
      g = var2;
      Integer[] var3 = new Integer[25];
      h = var3;
      Object[] var4 = new Object[]{
         "X\u00007|\u0003*X\u0000  \u000f%BK >\u000f0E:qdVs",
         "C&\u0004|J4C&\u0013 F;Ym\u0013>F.^\u001cB`\u0013e",
         boolean.class,
         "\u001dh\u00008<z\u001dh\u0017d0u\u0007#\u0017z0`\u0000RC\"g",
         "IcJG16Ic]\u001b=9S(]\u0005=,TY\u000f^ef",
         "nJ{\u0003\u001a1`C<\u000b\u001d*-BqJ'\u000fPae\u0003:1UK\u0005^K\nQ~c\u0017\u0011fEZa\u001f>\u001c;{8:Kmoi;:4-pi/\u001c!lpi![\u0011+Lk'\u0007\u001b\u0010PK\r \u0018\u0018Z_4Y6mt~\u0011_6'mz\u001c\u0001\u001b0vx\u001b\u00016)zf\u001889oJj6-J",
         int.class,
         "\\V\u000f@\u00043R_HH\u0003(\u001f^\u0005\t(\u001fFvDA&j~^d\u001e\u0001\u001b^WpK#d\u0007tEF\u0014\rC\u0004VYX2S@I{$\u0019\u007fUGj/\u0013s\u0004TG/\u0013iwFG\f\u000fBRuj,\u000btDH\u0015 \u0015`QJl'k\u0003TI{[\u0005EckA\n:\u0005f\u0016`!9e\nd`,",
         "mt& a\u001ff{7o\u0000\u0011mp35",
         void.class,
         "E^SG6vE^D\u001b:y_\u0015D\u0005:lXd\u001eZh.",
         "rxP\u001eEtrxGBI{h3G\\InoB\u0015\u0007\u0011/",
         "=<z_@V63k\u0010,U81i_\u0000",
         "Bd@7DtLm\u0007?Co\u0001lJ~lK\u001c0,\u001cEy}9 \u001f\u001dxAV\u00172C(Z8\u001a\u0016zxcm\f\bIw\u001ai%lWUAm\n\"\u0019Oln\f(\u0018-dn\u0016>CpgL \bCn\u00174\u001f=g.LJY\n\u0018+^RY\u0010nk\u0017@\u0001\u001b\u007fhwu\u0003\u0019H/\u0018mV\fu",
         "\u0005WfKGS\u0005Wq\u0017K\\\u001f\u001cq\tKI\u0018m$V\u0012",
         ";^k\n\u0018\u007f;^|V\u0014p!\u0015|H\u0014e&d-\u0017F.",
         "gTD\u007f7Bi]\u0003w0Y$\\N6nzDk\u001eHmLO[Sem\u00148\u0003\u0002y\u0012W`A>\\\bB9t\"U\u0016]xV\u0019\\-Ds|&q7`PA\u0001g\u0004C2YZajEN]XC?x~e,&\u001fFER\u000eb\u0018\u001fPb2W\u0006}CiST\u0017fE\t\\u/Ug^\r[:",
         long.class,
         "ewhA~(k~/Iy3&\u007fb\bR3E] hT\u0010KB\u0014__\u0004kF\u001c\u0018Y7_w\u007fgT\u0005l!\"TC(^a,eQ2MJ7Ym*Z\u007f4z^\u0016n!,Z'\u007fIC\u0017b[\u0004L@\u0011knq^#.uZ\u0013fauKd,Ed\u0016\u001b}~D!\u007fGu\u0016L~'Jc",
         "4n\u000e$:f:gI,=}wf\u0004m4x?ik\u007f%>.Bo( ~\rq\u0010-\u0011j\u001fL\u0011 4e\u001chH\u0011\u0015}j?m\n+`\u0013{P\f%XnNI'<Q6DD-\u0014z?:n\u00037CmnD\u001b%D\u0017Y\u0012\f\u0011L\fed;?J?Qhq\th,r\u0014$8=1Zry4",
         "n\u000e\u0015N#-<]ELI99\u000b@G 5\u0000\u0005@W$Sg\u001c[\u00126* W\\ZI",
         "\u001c_|\r\u0011?FUk\u0010r9K\u0013n\u0007\u001e\u000b\u0018W2_rg\u001f\u0010u\u0002\u000f2J\u00066`",
         "F+:[M&\u001c+~\u00190+\f\u0012#K_.\u001a\"D\u001d@5O1=Z\u000b2\u0007N",
         "\u00178w~CyCx)g1r\u0013\u007f+x]@N8q'1~\u00073!p]z\u000ex4\u001fUv\u0003j/$@kF\u0003",
         "\u00058\u0012_#i\u0007$M\u0019L}Bt\u000bg6d\u0002\u0003DQ I\u0014=/{-\".\u001c\u0010Bwh2`,|wt\u0000\u0000-c\u000fZ\n&5S\u0006J<&\u0011A\u0010Z%$\u001dC\u0006&.#Md\u0001uT\u0001\u000e^1r\u001e\u0003NA\u0013e/1Mc\n{\u00054=Lv(\b)+\u001b\u000eA<\u0013\u0018i\u0001\\5\n5#p)\u0015\"J\u0013%#\u0003*tO&b\fd\u001eD((\u0010X",
         "\u00162Z'\t&L=\f'mMot;\u000f\ftDoW\u0004P&UL5\u001aRFrk\u000e%\b'\u0016L\r,\u001c'rLP>$DZR:c\u0012FbA\u00035\u0010{i2\u0000b#rek%$!erc7\u00025dt\\[\u0014)zk3\b$\u001fq\u0017O\r\u0003=YE5;\u0005-taK\u001ag-oK@*^\u0006&Y2\u0001fVcHrjb\\dQ2Z7VrY\f",
         "}/2Pkmv!xLWb=i\u0007j1mO\u001eyj\u000fGH\n\u0016\u0002\r:A{rS,~N?\u000e\u000f\t@O\u0000\u000fu1hw{0K\u0019< '\u0014c<vp\"\u0006jjJk\u001d\u0006y*cp?*T3zN\t\u0007h\u001e?W\u00176V'kH%\n{\tA+\n8^\u001c`(\u001e'\u000bh:K&\u00012nwn}7K)<i5H",
         "pbD\u0012~'e\u007f\u0001{\u007fqhc^\u0017M&*9\u0001G\u001a%}=ZAvpeb_{",
         "_1\u007f&$\u0003\u0005>)&@\\\u0019j\u0012\"\u001f|\u001f3\u0017\u0015\u001cc!f(\u0012.f3r!&\u001cv>S.\u00032c\u000bH\u0015\u0007\u0003b[@*n,Y/e6\u0001\"Z]ht\u001e\u001feZHp\u0015\u001dY\u00067$\u0019.j9cs\u0007}A(q1-y\u0006,d\u000b\u0012$u\u0018r\u0010-,P#T\u0001\u0012:@\u0019k=_~\u0007\u001a6r>8A]fOa$_\u0010l&d}\u0003[\u000f",
         "8[\u0016\u00039\u0004-FSj8R Z\f\u0006\n\u0004e\u0005S[]\u0006,ES\u0015$AgB\u001bj",
         "\u007f\"Nzal*wX9\u0003t)gQfoFy$\u0001;=\u0011zjScis=g\u000e;\u0003(4d\t~zo\u007fcA\u0001",
         "j\u007fT6OW0uC+,Q=3F<@cnw\u0019j,\u000fi0]9QZ<&\u001e[",
         "Q\u0000e*QZ\u0010\u0013bt/MFMq\u0017at\u0006\rWv@w#\u0001W|\u001fj/8C\u0011ma\r\u0004~5KY\u0005(.\u0004PpR\u0011@\u0012Hk\r;\"<\u0016R\u0010_T'uW)\ne0I\u0012\u000e>`3\u0016J80&,\u0016Y \u0019U\u0006m\u0013\n\u001aQ6oc7\u0019S\u0011pkZZFvDUP,WMKI\u0017\bzv^TRa'=P\u0010\u0015\u0018`vWXj",
         "\u0019\u001a|+J\u001dX\t{u4\n\u000eWHvmRE\u0003\u007f<h0m\u0000}-f\u000fO\u001d9sK)M\n_uPV\u0018\u001bDrKVr>xvy\u001eo@\u007f\u0006EV~\u001e;+R\u0015gDF\bw\u0004{FHvT\rpA:,t+f\u001bc\ri0\u0019\tY\u0014t\b\u0012\u001a8p\b>\u0013\u001c8vs)N\u001eLLP\u000e_\u0012cwE\u0013\u001a{;}O\u0015\u001cKnwY\u001d\"Bw3\f\u0010[\u0005<4Do",
         "(8\\CpC#6\u0016_LLh~\u007fd\u0013v\t\rx\u00195d\u0014\u001fkD<D\u00017[\u001d7g\u0003\u001eG\u001f\u001cexm\u0016c\u0013k>\u0002\u007fe&R~+fFtO\u00181\u007fX/ht\u000f\u001ba#q48d_-W+h`b=\u0011!\u0010\u001b}\u0006N\r\u0014O{\u0017M\u0006\t_D5I9kz_\u0016x|;^!uY;jYX2\u0012<\"&",
         "?GQ\b\u001c{j\u0012GK~ci\u0002N\u0014\u0012Q;O\u0016B~6;\u0012U\u000f\u001c\u007f9\u0017\u0013s",
         "\u0000)\u000e?Y/\u001b>\u0015?0.\u0007;*?T<\u0007GJkHxW&\f-\u000f(j",
         "h49_\u0001A)'>\u0001\u007fV\u007fy\u0012w%K?\u0017~_8Y\u000e\u0013\u0000j#Q\u001f(%J3Vm):G#v,\u0010;e/\u000f\u0003\u0012}ZC]\u001c,{]=cb5\u0006{6h\u0014\b|h\u0007\n?$\u0018f\u001f|\u000f(:\u0000%h\u0003\u0014\b\u007f\u0001B\u000b\u001frVOzl\u0013$a\u0011}\n\u0019!T j\u000e\u0013\b8D\n,. E\u0011_:mB\u0004NH)krQD^!U{H\u0000\u000b,,<\u0003\u0007CS"
      };
      i = var4;
      String[] var5 = new String[38];
      var5[2] = "java/lang/Boolean";
      var5[6] = "java/lang/Integer";
      var5[9] = "java/lang/Void";
      var5[17] = "java/lang/Long";
      j = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NoInteract";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Prevents you from interacting with tile entities.";
   }

   public enum MioEnum0840 implements MioContract1193 {
      CANCEL("Cancel"),
      SHIFT("Shift");

      private final String m$$bGQYxxQJpDby5u59VJNJg3eA4jAB7MOjbTkFrMCaJ8f3ABm5yxG4xhnAIfflO3kysxjnoOcaSPUpKwUvnobvSosj7ELOkADoq;

      MioEnum0840(String var3) {
         this.m$$bGQYxxQJpDby5u59VJNJg3eA4jAB7MOjbTkFrMCaJ8f3ABm5yxG4xhnAIfflO3kysxjnoOcaSPUpKwUvnobvSosj7ELOkADoq = var3;
      }

      @Override
      public String getName() {
         return this.m$$bGQYxxQJpDby5u59VJNJg3eA4jAB7MOjbTkFrMCaJ8f3ABm5yxG4xhnAIfflO3kysxjnoOcaSPUpKwUvnobvSosj7ELOkADoq;
      }

      // $VF: synthetic method
      private static NoInteractModule.MioEnum0840[] m$$aAjyWGyIy6eOQAhlmQZvozzFi2wAPsDpVKWiR5vXYfqE1FqkOpDYv1eq5ZuLtsJyJgd5yfn3y1XmwFB303bYkXwSZ4xUBodPs() {
         return new NoInteractModule.MioEnum0840[]{CANCEL, SHIFT};
      }
   }

   public enum MioEnum0841 implements MioContract1193 {
      BLOCKS("Blocks"),
      SPAWN_POINT("SpawnPoint"),
      BOTH("Both");

      private final String m$$FuzheuN7xvSOoj1Nan9JHtiXZmiDUnHx9FdTDbkDvpM6aDA77fOyUFpARCXX4W4fH91eKckvWU2mbradgGMiYeOMeznBbCNcG;

      MioEnum0841(String var3) {
         this.m$$FuzheuN7xvSOoj1Nan9JHtiXZmiDUnHx9FdTDbkDvpM6aDA77fOyUFpARCXX4W4fH91eKckvWU2mbradgGMiYeOMeznBbCNcG = var3;
      }

      @Override
      public String getName() {
         return this.m$$FuzheuN7xvSOoj1Nan9JHtiXZmiDUnHx9FdTDbkDvpM6aDA77fOyUFpARCXX4W4fH91eKckvWU2mbradgGMiYeOMeznBbCNcG;
      }

      // $VF: synthetic method
      private static NoInteractModule.MioEnum0841[] m$$SOYuqvx9OlJa05sRleOpdv0dy8S0Xxw2kujgwUVhTbdnp41rbWxPCPaeXcQdcZnKvPAlHiwfLbWoklP5BWAXZPq0qPjFhfuhH() {
         return new NoInteractModule.MioEnum0841[]{BLOCKS, SPAWN_POINT, BOTH};
      }
   }
}
