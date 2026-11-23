package me.mioclient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class FishTrapModule extends AutoTrapModule {
   private Object m$$pzTypZdd9H1XU7NS5E5Dx689IccvvzfgziYdYeBsDzLWpPLrJK0TreXSF7HuhBtw12w8Gt5LmRQ58U9BkZhmKnhYShMOBfC5k;
   private Object m$$mkn3581oURWK2R0FwgZThFUV2bS1ItW9aFNt0l91oqAk9FiQE16n8CFoon5bsoxahSHtJEi6KdurjqWRzvufu9wkCEs1oDOL6;
   private static int protectionSeed = -491833179;
   private static final String[] i;
   private static final String[] j;
   private static final long[] q;
   private static final Integer[] r;
   private static final long[] y;
   private static final Long[] z;
   private static final Object[] O;
   private static final String[] P;

   public FishTrapModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      int var2 = -1245007353;
      FishTrapModule var1 = this;
      var1.m$$xHsRTNZvQUtfdVNGe2mEzLqk2PExAi0POycoVPg3PercZsykfztVDeofo0FBp3ujbBzEWYIWDbWulTI4ZrLdS0CLfN5r1sI9f(var2);
      int var5 = 1555497271;
      boolean var4 = false;
      FishTrapModule var3 = this;
      var3.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var5);
      int var8 = -450665252;
      MioType0042 var7 = this.m$$Yt9fLHeNAQOTXlG81sT2w8rnps3Ye1ulOCf5auH2EGoy0wxlla0O1GWa2Ha3Q3xOZH0r5tanMBKGboMAPEkvNqrVj1GmhqqT0;
      FishTrapModule var6 = this;
      var6.unregister(var7, var8);
      int var11 = -450665252;
      MioType0042 var10 = this.m$$dHANn6DnYekKNyDIwiMEGaNVFYuvalSdMcgg7izNdEYAqSMf7zXB8ZzEOlJ4GG61sUDWgL5PYabtALp1kFGpuUQ2Q7Vra6ejT;
      FishTrapModule var9 = this;
      var9.unregister(var10, var11);
      int var14 = -450665252;
      MioType0042 var13 = this.m$$FThO7JxofFo49MoQjXxkx6hv9p8HajKN04dcRdPtf31DF4pLg9vMSusYFQO7pcbFVS6z3tIJxDwQTMIxb1N70iauh0MNaLHIh;
      FishTrapModule var12 = this;
      var12.unregister(var13, var14);
      int var17 = -450665252;
      MioType0042 var16 = this.m$$0sEKUsPYEGTHMI3RRg7gDHx92C6Bts5zYaslDqdKCv4Bts12LBDCnGLZP2pB75JBxUFG75laVYm8ZDhEMRVRNEchHSwYGKB8V;
      FishTrapModule var15 = this;
      var15.unregister(var16, var17);
      int var20 = -450665252;
      MioType0042 var19 = this.m$$O2lZ1NM5YiI3axwW0kzyQ0m8IYiWvKgDcWbKesyDczkcQHkRWpfByAUrYKWEKJJWzGQhWVExGoY8iw00Z0z4ulqipG4uLFODk;
      FishTrapModule var18 = this;
      var18.unregister(var19, var20);
      int var23 = -450665252;
      MioType0042 var22 = this.m$$RF6Ny3A5bs6bvE4m6wS1BbFT5vP1Xu5nYX8lCSFgWIdbhuPGmkQqkOlf0n25JLWwkjOeseRP9GclDP2VUs9n3Xagx4ZE2tDeG;
      FishTrapModule var21 = this;
      var21.unregister(var22, var23);
      int var26 = -450665252;
      MioType0042 var25 = this.m$$sZZB3YQsUre35VOoRrkLsodB5Fnmw2ZbT9ZKhp8hT17gcqfmfOAIKFePRjGC8N26HxJJCCzR8BZZCjpUhJvgXh2W71Anfw2hi;
      FishTrapModule var24 = this;
      var24.unregister(var25, var26);
      int var29 = -450665252;
      MioType0042 var28 = this.m$$Xk9HW4bC74YcoXwg5tA7ZqV2Lz46jEg3R1LigFmRveWgpdyEz8G6kYkCsbf75nWHeFzpiGqoqFjrjv4NCvIEadCJZ2RxhoUOc;
      FishTrapModule var27 = this;
      var27.unregister(var28, var29);
      MioType0042 var10000 = this.m$$dHANn6DnYekKNyDIwiMEGaNVFYuvalSdMcgg7izNdEYAqSMf7zXB8ZzEOlJ4GG61sUDWgL5PYabtALp1kFGpuUQ2Q7Vra6ejT;
      boolean var30 = true;
      Boolean var32 = var30;
      MioType0042 var31 = var10000;
      var31.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var32);
      var10000 = this.m$$FThO7JxofFo49MoQjXxkx6hv9p8HajKN04dcRdPtf31DF4pLg9vMSusYFQO7pcbFVS6z3tIJxDwQTMIxb1N70iauh0MNaLHIh;
      boolean var33 = false;
      Boolean var35 = var33;
      MioType0042 var34 = var10000;
      var34.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var35);
      var10000 = this.m$$0sEKUsPYEGTHMI3RRg7gDHx92C6Bts5zYaslDqdKCv4Bts12LBDCnGLZP2pB75JBxUFG75laVYm8ZDhEMRVRNEchHSwYGKB8V;
      boolean var36 = false;
      Boolean var38 = var36;
      MioType0042 var37 = var10000;
      var37.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var38);
   }

   @Override
   protected Vec3d m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(PlayerEntity var1) {
      int var4 = 1604608996;
      FishTrapModule var3 = this;
      MioType0042 var10000 = var3.m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl(var4);
      int var6 = -1955929507;
      MioType0042 var5 = var10000;
      if (!var5.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var6)) {
         MioType0332 var15 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
         int var8 = 1604608996;
         FishTrapModule var7 = this;
         MioType0042 var9 = var7.m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl(var8);
         Integer var10 = (Integer)var9.getValue();
         int var13 = var10;
         PlayerEntity var12 = var1;
         MioType0332 var11 = var15;
         Box var2 = var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13);
         Box var14 = var2;
         return MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14);
      } else {
         return super.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var1);
      }
   }

   @Override
   protected boolean m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(PlayerEntity var1) {
      if (var1 instanceof MioContract1002 var2) {
         MioContract1002 var3 = var2;
         if (!var3.mio$wasCrawling()) {
            return false;
         }
      }

      PlayerEntity var4 = var1;
      return ((LivingEntity)var4).isGliding()
         ? false
         : super.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var1);
   }

   @Override
   protected List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, int var2, float var3) {
      int var5 = 387718369;
      FishTrapModule var4 = this;
      MioType0042 var6 = var4.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b(var5);
      FishTrapModule.MioEnum0805 var7 = (FishTrapModule.MioEnum0805)var6.getValue();
      return new ArrayList(var7.m$$bE0Ydkbh2ZAKIAJYbs1bU8jIILcTOJgFSDjZNPlPptjmv8vvpn5hoUMbVlbHEDv2W1xlHA4AY3KxZd1JsID8pqXo0ZHvUezA6());
   }

   @Override
   protected boolean m$$fPo6SKP3FkILJ0ZlBBmTEXAoPRrspcc8CE2GI8kFErPGV9VvyBbX3HAV6REcTBTLJdcnV1RbDJKpYejCtkhzY4BJMzdiEVmhU() {
      return true;
   }

   @Override
   protected boolean m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq() {
      return false;
   }

   private void m$$xHsRTNZvQUtfdVNGe2mEzLqk2PExAi0POycoVPg3PercZsykfztVDeofo0FBp3ujbBzEWYIWDbWulTI4ZrLdS0CLfN5r1sI9f(int var1) {
      String var10003 = recoveredText$2();
      byte var3 = 0;
      Integer var10004 = Integer.valueOf(var3);
      byte var4 = 0;
      Integer var10005 = Integer.valueOf(var4);
      int var5 = (
            (((-1044224260 ^ protectionSeed + var1) >>> 7 | (-1044224260 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-1044224260 ^ protectionSeed + var1) >>> 7 | (-1044224260 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      MioType0535 var7 = new MioType0535(var10003, var10004, var10005, var5);
      FishTrapModule var6 = this;
      MioType0042 var2 = var6.add(var7);
      String var10001 = recoveredText$3();
      MioEnum0731 var10 = MioEnum0731.MIN;
      String var9 = var10001;
      MioType0042 var8 = var2;
      var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
      this.m$$mkn3581oURWK2R0FwgZThFUV2bS1ItW9aFNt0l91oqAk9FiQE16n8CFoon5bsoxahSHtJEi6KdurjqWRzvufu9wkCEs1oDOL6 = var2;
      MioType0394 var12 = new MioType0394(recoveredText$4(), FishTrapModule.MioEnum0805.HEAD);
      FishTrapModule var11 = this;
      this.m$$pzTypZdd9H1XU7NS5E5Dx689IccvvzfgziYdYeBsDzLWpPLrJK0TreXSF7HuhBtw12w8Gt5LmRQ58U9BkZhmKnhYShMOBfC5k = var11.add(var12);
   }

   private MioType0042 m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl(int var1) {
      return (MioType0042)this.m$$mkn3581oURWK2R0FwgZThFUV2bS1ItW9aFNt0l91oqAk9FiQE16n8CFoon5bsoxahSHtJEi6KdurjqWRzvufu9wkCEs1oDOL6;
   }

   private MioType0042 m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b(int var1) {
      return (MioType0042)this.m$$pzTypZdd9H1XU7NS5E5Dx689IccvvzfgziYdYeBsDzLWpPLrJK0TreXSF7HuhBtw12w8Gt5LmRQ58U9BkZhmKnhYShMOBfC5k;
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "A0\u00d5*\u00f3R\u00c1\u0006",
         "N\u00a3v8\u00f0Yz`l\u00fcv\u00c6\u0084t^.n\u00f2$*\u00ce!\u001ciZ\u0001vm\u0089\u00f2_\u0015\u00caR\u00d6iP\u0086v\u009b\u00c3\u0098\u0011>\u00b7\u00edZ",
         "3)\u008f\u00c2",
         "\u00e7ReO7\u00a5\u00c4\u00a6{AK\u00bdC",
         "\u00ef\u00c5}_"
      };
      i = var0;
      String[] var1 = new String[5];
      j = var1;
      long[] var2 = new long[]{
         -3096928950489542545L,
         5239488862046742455L,
         -4020353852695440275L,
         -7221592340205146577L,
         -8427776065306366398L,
         -5098463378641838308L,
         842106834795573308L,
         6278733650958344418L,
         -5995783927661147137L,
         -2581245795908985272L,
         2299724672997825420L,
         4134634825626049222L,
         6208201531972505241L,
         -4998703543540512413L,
         6719971679378594263L,
         -6405300811096630380L,
         6309938031142086276L,
         8961534123619209620L,
         -4442753425032428681L,
         -2135100064517694058L,
         -9214709469359618482L,
         657596842760849403L,
         1194840546872096106L,
         -8488847694257906400L,
         4157187936258411160L,
         7522092447198575430L,
         -8861504655329035431L,
         -3967611216268317726L,
         -3120443375604913534L,
         -8581761627411877716L,
         -6365319546690129193L,
         8352649065000029556L,
         6810882727746939745L,
         -29451836133971266L,
         8280717142478910424L,
         7257693437644007017L,
         4611672152876900493L,
         -8552564718526593629L,
         2379823773397068538L,
         -8700945169782567129L,
         5532903057981097467L,
         3119680789715222655L
      };
      q = var2;
      Integer[] var3 = new Integer[42];
      r = var3;
      long[] var4 = new long[]{5957119894572669406L, 8125701356079155543L, 8535978393006396407L, 8111532236811171572L, 2392233862900350557L};
      y = var4;
      Long[] var5 = new Long[5];
      z = var5;
      Object[] var6 = new Object[]{
         "\\N1Fw\u0012RGvNp\t\u001fF;\u000f[>FnzGUK~FZ\u0018r:^ONMPE\u0007l{@g,C\u001ch_+\u0013SXw}W8\u007fMyl\\2s\u001cjA\\2ioxA\u007f.BJKl_*t\\v\u0013S4`ItjTJ\u0003Lw}($E{UGy\u001b\u0005~(fR\u0018e\u0012Zf_",
         long.class,
         int.class,
         "iyc\u001dFjbvrR!hw}r\u0019\u001a",
         "My*0Z9Cpm8]\"\u000eq y\u0003\u0001nFp\u0007\u00007ev=*\u0000o\u0012.l6\u007f,JlP\u0013e9\u0013YL\u001a{&R{w\u0013@?YQH>Z\u001bzlo(i8\u0018t4.\u0007>dp6\fR\u0003THBir=o\u007f`-udzO\\\u0018k\u0006iD=\u001bz\u001do$2:B.Msc\u0014W",
         boolean.class,
         "Kc!\u0012wrEjf\u001api\bk+[]-`k7\u0014ZX\u0014sB\u001avHBhB3yVR\\z\u0012D[\u0016\u007feKQ$U4hLiZ\u001eOXHNNW7e\u0006p)aiXN}EBBg\u001a'[\u0014nB\u0016YTH~v\u001c+%PI<;WUmqc+hXjWf\u0013*KuM\\=p",
         "\b\u0006Z\u001336\b\u0006MO?9\u0012MMQ?,\u0015<\u001f\u000bkh",
         "Pgi$w=Pg~x{2J,~f{'M]/9\"",
         "eos-=\u0003kf4%:\u0018&gyd\u0007Yei>q\u0001\u0015l;\u001c6m\t`z\u0005\u0016\u0010U><\u00165\u0018\\L2\u001a'%%\u007fs>5\u0018;Z>\f\u0016\u0016'f](\u0002f\u0018Z[\u0016y\f\u001fYE\u0015\u0018f.Y>\u001f\t#\u001b0A\u0017\u000eb;m^\u001f5b_9]h\u0002\u0007\tez\u0011+dX|>\r-#",
         "G_Sd,JLPB+MDG[Fq",
         "E\bH:MmK\u0001\u000f2Jv\u0006\u0000BstF\u001f/7\u0001kpg\u0005W:Qkn\u0015\ffBS@ W#Q{@]\u0004\u0019wzyZ\u001f$\\VQ!5;h0r\u0005U\u0006hq\\$-\u001dI{n\f#\u0019|pX\u0014U\u000fEFo\u000e6\u0011nDP\u000fS\u000fNUq\\36OfK:4\u0004fL[Z\u0000\u001aJ",
         "e!\t\u007f]\u0005e!\u001e#Q\n\u007fj\u001e=Q\u001fx\u001bOe\u0003",
         "#4byu\u0005-=%qr\u001e`<h0F\u000b\u00142/s_+|`\u0007SS\u000b\ne}xZ=\r0\u0018,PZ\u001di|QK#?2\u000esE\u0003y\u001a#wZ#\na5!+\f97<u+\u0006\u0002\u0001\n[eR\u000b\u0019$WS'w7\u001fB+\u001a7?z%m\u0007;\u0001\u0003ej\f$\u000burr9)\"\u0007@r",
         "2Rg@@I9]v\u000f=Q*Z\u007fF",
         "2X,\u0019\u001ef<Qk\u0011\u0019}qP&P']\u0015\fl\u0017@s\u0015Rp\u0016ED*Gq\r\u0006x=Q0BND\u0018hF=\"X\rzF=?Km\u000f3>.Xl^:L!j+\\[\u0019\u0001M6h50F:\u001a[t@>=fS`M\u00010\u001c\bG\u00043Sk\tG-\"\\&wQF>]ikz\u0003%",
         "vcid1Ixj.l6R5kc-`KHq\u0002j\u0002bik\u007f:<E}v0@\u0013s\\@1j\u000bqaQ\u0015z=uw~\"d,m#a1D\u0000@ia~~\u0012Ik|w9mt(?\"o\u0012Dj`=C\u000b\u007fv7)Q\u000fLRa\t@\rHQW\u000b]\u0013VVuwX\u001c|h~\u00028l",
         "\u0000\u0012%\u0013M1\u000e\u001bb\u001bJ*C\u001a/Zwk\u0000\u0014hOq'\tFJ\b\u001d;\u0005\u0007S(`g[A@\u000bhn)OL\u0019U\u0017\u001a\u000eh\u000bh\t?CZ(f\u0015\u0003 ~<\u0016*?&@G|-<8C&\u0016\u001c<CI7S)U<A0\u0012\t\b#I\u000b\u0012m\\ ><w;\u0000\u0007G\u0015\u0014j\u0019C[\u0013Sz\u0000S/*l\u0007\u000e->\u0010p0\u0004\u001f`\u001fL7\u00181R/I\u001a\u001f#mJA+_3H/P\u001a\u0003\u0007j\u000eS\u001f.\u0010F\u000f\u00177\u0019\u0002QNQo\u001a\u0014QGs3 4R4\u0014\r\u0019@~\u0017s<\b8X\u0007u\u0006<%f0G57\u0004F\u0011u*>\u0011}\r\u0013i#5b3",
         ".O~X\u0010c0Gd\u0017}y(BmZJ\u007f+@",
         ">2y\u000fmK0;>\u0007jP}:sFEt`f\u0015$lF\u0001o\u0019'4G=\u0000.\nj\u0017&n#.SG\u001f;50`Hf?\u001cT~j=;3\u001a0p\u001085\u00101\u0012\u00188/\u0006jO\u001b\u001a\u00190jQkb&\u0005N\u00110\u001c`21\u0014\"\u0004`(GTk\u00168#VW\u000b#:!a\u0010d;o4\\",
         void.class,
         "+\u001aF2\"\" \u0015W}N!.\u0017U2b",
         "GL\u001au*2\u0000V\u001fnCk\u001bH\u007fy'w\u00104\u0018n&t\u0005\u000eJ-,d}",
         "h\u0014\fJAM/\u000e\tQ(\u000b;\bJBo\u001bRUIJV\rh\u0007\n@Fuh\u0014\fJAM/\u000e\tQ(",
         "T3e\u00175o\u00000$S\nh^.u\u0007knD9bh0d\\7\u007fPf~B-\u0018QtpF,\"\u00037zVT$P:s\u0000+zUf-8",
         "D\u0019\u001e:N\u000b\u0012\u0003\u0000 )VRD\u0014\u001ceK@V\u001e)Xj\"\u0004=\u0007OC08\u0000:PwE\u0019*;hj'\u00019>M\f;\u000b60\u0015~A4G`Fo&5@\u0012uz8\r7 H\u000e\u001d4A\u0017bB@,54hu\u001c\u0018EaK~;\u0013\u00002wo7&F`nAFP\u0007f`u2\u000f&Y\u0016]\u0014WC<\u0016\r\u0002Pz4\u0015\b\u0000\u000bE%VC@h",
         "\u0018f\u000b!2\"Mc\u0019u]<\u001f:\r&\u001a,vbH{;z\t<M'eB\u0018f\u000b!2\"Mc\u0019u]",
         "4Gb\u001dn!b]|\u0007\t|\"\u001aM$lcb\u0007w Cr_]W1vvJtx\u000fkwegl\u0000`k5VE2NSDGc9vP`]w\u0014oe|P>\u001fBwPV<1bwVgl!8 KI:D{zEu7\u0010O#D_b\u000frGlGW\"EbQtBFNa3mE~0gkH~Db$aX\u0006B1)h\u000ey\u001c4u66",
         "Vq\u0001UFF\t+QG>\\\u0006=\u000f^RnUxU\t>\u0005Sq\t\u0001A[V-W9",
         "Z\u001cX\u0012cj\u000e\u0005\fM\u0002tHV\u0013lyK8<1R[L\u0018\u0014\u000frD^\t@\u0006apU\u001d\u0019YtOa-\u001b[tE`\u000f\u001d=tm*<\u0017\u0019GPj\u0015\u0019\r^~O(\u0017\u0004Be)*0\u001b\u0017\u007fs\u000e0\u0011a]@%%/F]l\u0000&\"\u0010Pk \u00168\u0014IU\n<^V;j%K\r,;o\u0001\u0004\u001b\u0016i,\u000b\u0014cA>*\u001a\u0019\\P}aZz",
         "w\u0004p&R^(\u000b}6cYgF]\u00162W\u0019Wg\n\u0005]+\th6\u0002A\u0005;X3/F\u0017\u0004=;\u001e\u0006\u0007!X*/Z3\u0003y)*w$/xm\u0002@689+ZC 80\t\u0006y\u0000;Cn8@t\u0017`\t\tQ\f1p\u000f3e\u0011\u000fG=\u0000n0/f\u000f\u001fg%\u0014zi\\z\u0001\u000bDV^\f%\u0006y)\u0001Vu\u0014\u0001o\u001dY5\u0012;=^S%j</\u001a]6\u0001<)Z\u0004K",
         "#v\\3\u0010two\blqj1<\u0007_\u0011?l^$CHE$Z\\}\f@\"v\u0018F.QzN=f\u001cFL*\"r,J}tXT4V{,%G\u0003ler=c;od|91\bmzu^U/Adh\u0002H.DA\u007f:F4_%N\f0\fU{.=\\6i,!(0?_]^\u0003\rHqxn\u001f7\u001a2r~g7\u0000k~w_a\u001aud\u0010",
         "D5^\u000f\u007f\u0004\u0015rX5\u001d\"\u0003]0T$\t\u00181;\bv\u0018;S%\n\u0016?\u001ch\u001aPw[;k\u0013Dw?;6\u0001|\u0014\u0017%\\\\J\u0016/6e\nH+$Ef]{\"(\u001cC\u001by5?\u0014Q=m49+=+q*&Dn\u001bG!Z8k<e\t\bB]:u$,<|Xu?\u00067LaLt\u0006\u0001a\u0011L2\u001c{5\u001fP1\u001eAg\\Z!f",
         "7Z_/\u0007\u000ea@A5`S!\u0007g\f1]_\u0016]\u0010\u0006WmHR,\u0001KCzb),LQE\u0007!\u001d\fA`b0,PuBC3)}bnBw\u0001Jpy\u00031YIfy\n\u0013\u0005sFzyt;J2VZ\u0013\n[JpJ\u00150oWN}'\u0003dvn\\\u0015\u001cmcU@s_pGJ~L\tZvNQ<\u000bZbU;%\u001fKm@T%\u0001_r+\u0001=\u0004Uj\u0013W'\u001aO\r",
         "!\u001bs\"yW9\u0014lxB\tgWd\u00009W\u0016&l\u000e\u000b\u001e\u0000\u0004p\"r)*\u0004Q\u00108'4%q$&\u000bz6O\u00198),E<\u007f\u0003\t\u0016\u001co\u0007y7\u0013&p$}=/\u0006m2\r\u0014vKIz=%7\u0000w\u0000\t#w u?\f\u0014%\u0011h\"\f.\u000f8A\u001c \"z\u0007Up!\u001e\u001a!=@~T{\u001d5? Q'C\ry<\t5\u00037+\u007f\u0003%{`|y\u0012(Dq?2RK",
         "Gh\u0013r6n\u0019i\u00053Mh\u00171U}$v=,\u0010})l\u00109y>u=\u0010n\u0006`paNV",
         "zg_1s-/i\u00039\u000f#<5Y\u00157\u0017|zY85\u0014YZr\u0011M\u0017zb\n2RvrXr\u001cd\u001aW[\\\u0016T\nrKu\u0000k\u001eheQ=qvngK>2&wDv2Q\"zY~\u0014q|O C<O\u000f,PbcL6Bu\n\u001at\u0007\\)K!_!(Ks&R+bP\rXd?za\u000fdo!ov3",
         "\u0003&lEq#W?8\u001a\u0010=\u0011l\u00199`=V%41P Z,\u0013\u0017J\u001cv)k%i\u0006W',Ku;V-\u0005>[\u0011a\u0001h\u001dY\u001eL)\u001d\u001b}`P!(\u000b !b\u0018iJ[)W\"=\u0018M!P>0B\u007f*Oy'F](\u0005y\r\",>E\u001f<GW\u001eVy6!O\u0015g\u007f={)&X>/A{eR.WAa<^'o\u0017{\"D@",
         "r\u000125_aj\u000e-od3t\rLm\u0015>{\u0006t;\u000f aav&\u00009\u007fY <\u001e#\u0018",
         "S\f>|\u0017G\u0005\u0016 fp\u0010\u0004\u0001\u0004v\u0014\u0002\u0004}eq\u001a@P\u0018e!\fGi",
         "\u001c4X\u0018q<D1\u0012\f\u0017\"\u000fa>(F,qp\u00044q&C.\u000b\bv:m\u001c;\r[=\u007f#^\u0005j}o\u0006;\u0014[![$\u001a\u0017^\fL\b\u001bSv;^\u001fZ\u0015.8H\u001fS7r\u0002h\u001c PL;\u001c0\u00037}*d\u0016\u00131G\u001ey($\u0003t\u0015X\b\u00051k\u001cM3\u0019W(\u0001i,'h*>Z,\u001f\u0003*8\u001aubX|yX}ZYf,DM"
      };
      O = var6;
      String[] var7 = new String[41];
      var7[1] = "java/lang/Long";
      var7[2] = "java/lang/Integer";
      var7[5] = "java/lang/Boolean";
      var7[20] = "java/lang/Void";
      P = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FishTrap";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Traps your enemies in fish (crawling) position.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Extrapolation";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "None";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Mode";
   }

   enum MioEnum0805 implements MioContract1193 {
      HEAD("Head", new Vec3d(0.0, 1.0, 0.0)),
      BELOW("Below", new Vec3d(0.0, -1.0, 0.0)),
      BOTH("Both", new Vec3d(0.0, 1.0, 0.0), new Vec3d(0.0, -1.0, 0.0));

      private final String m$$C6eP6gU1hDegnAXTIzsNgdeQKyPCAvp9QxDGa9NKEzDgl06C3vAKHJEkknj3yjU3o7dUckRtkalo3p4swbOPoyS83QN0qf9mV;
      private final Vec3d[] m$$LwLxzQB1JXUwdmkVskkGIIkhv7zDG2cfwYNYYLZ91qMVxr3ZBlKk14ppN0BBKBXWktuoPVNFQN9iUQxbrQyVCsITZO2eZDnfG;

      MioEnum0805(String var3, Vec3d... var4) {
         this.m$$C6eP6gU1hDegnAXTIzsNgdeQKyPCAvp9QxDGa9NKEzDgl06C3vAKHJEkknj3yjU3o7dUckRtkalo3p4swbOPoyS83QN0qf9mV = var3;
         this.m$$LwLxzQB1JXUwdmkVskkGIIkhv7zDG2cfwYNYYLZ91qMVxr3ZBlKk14ppN0BBKBXWktuoPVNFQN9iUQxbrQyVCsITZO2eZDnfG = var4;
      }

      @Override
      public String getName() {
         return this.m$$C6eP6gU1hDegnAXTIzsNgdeQKyPCAvp9QxDGa9NKEzDgl06C3vAKHJEkknj3yjU3o7dUckRtkalo3p4swbOPoyS83QN0qf9mV;
      }

      public Collection m$$bE0Ydkbh2ZAKIAJYbs1bU8jIILcTOJgFSDjZNPlPptjmv8vvpn5hoUMbVlbHEDv2W1xlHA4AY3KxZd1JsID8pqXo0ZHvUezA6() {
         Vec3d[] var1 = this.m$$LwLxzQB1JXUwdmkVskkGIIkhv7zDG2cfwYNYYLZ91qMVxr3ZBlKk14ppN0BBKBXWktuoPVNFQN9iUQxbrQyVCsITZO2eZDnfG;
         return Arrays.asList(var1);
      }

      // $VF: synthetic method
      private static FishTrapModule.MioEnum0805[] m$$Zv7VVOu7Z9taIjKm8ehZa4ChxWDdSz140aCFUSxCGI0AwuXjcGHsJYCDVP6N3HiX4HzQ25nQWObwLDgtN6WpDWWkJyGDSJqgD() {
         return new FishTrapModule.MioEnum0805[]{HEAD, BELOW, BOTH};
      }
   }
}
