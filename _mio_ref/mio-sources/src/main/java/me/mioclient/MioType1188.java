package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.command.CommandSource;
import net.minecraft.command.CommandSource.RelativePosition;
import net.minecraft.command.argument.CoordinateArgument;
import net.minecraft.command.argument.Vec3ArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.CommandManager.CommandParser;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public class MioType1188 implements ArgumentType {
   private static final Collection m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ;
   private static int protectionSeed = -687368;
   private static final long[] a;
   private static final Integer[] b;
   private static final Object[] c;
   private static final String[] d;

   public Vec3d parse(StringReader var1) {
      try {

      StringReader var7 = var1;
      int var2 = var7.getCursor();
      StringReader var8 = var1;
      CoordinateArgument var3 = CoordinateArgument.parse(var8);
      StringReader var9 = var1;
      if (var9.canRead()) {
         StringReader var10 = var1;
         if (var10.peek() == ' ') {
            StringReader var11 = var1;
            var11.skip();
            boolean var13 = false;
            StringReader var12 = var1;
            CoordinateArgument var4 = CoordinateArgument.parse(var12, var13);
            StringReader var14 = var1;
            if (var14.canRead()) {
               StringReader var15 = var1;
               if (var15.peek() == ' ') {
                  StringReader var16 = var1;
                  var16.skip();
                  ClientPlayerEntity var17 = MinecraftClient.getInstance().player;
                  Vec3d var5 = ((Entity)var17).getEntityPos();
                  StringReader var18 = var1;
                  CoordinateArgument var6 = CoordinateArgument.parse(var18);
                  double var20 = var5.x;
                  CoordinateArgument var19 = var3;
                  double var10002 = var19.toAbsoluteCoordinate(var20);
                  double var23 = var5.y;
                  CoordinateArgument var22 = var4;
                  double var10003 = var22.toAbsoluteCoordinate(var23);
                  double var26 = var5.z;
                  CoordinateArgument var25 = var6;
                  return new Vec3d(var10002, var10003, var25.toAbsoluteCoordinate(var26));
               }
            }

            int var29 = var2;
            StringReader var28 = var1;
            var28.setCursor(var29);
            StringReader var31 = var1;
            SimpleCommandExceptionType var30 = Vec3ArgumentType.INCOMPLETE_EXCEPTION;
            throw var30.createWithContext(var31);
         }
      }

      int var33 = var2;
      StringReader var32 = var1;
      var32.setCursor(var33);
      StringReader var35 = var1;
      SimpleCommandExceptionType var34 = Vec3ArgumentType.INCOMPLETE_EXCEPTION;
      throw var34.createWithContext(var35);
   
      } catch (Throwable $sourceException40) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException40);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      CommandContext<?> var5 = var1;
      if (!(var5.getSource() instanceof CommandSource)) {
         return Suggestions.empty();
      }

      String var3;
      Collection var4;
      label16: {
         SuggestionsBuilder var6 = var2;
         var3 = var6.getRemaining();
         String var7 = var3;
         if (!var7.isEmpty()) {
            byte var9 = 0;
            String var8 = var3;
            if (var8.charAt(var9) == '^') {
               RelativePosition var10 = RelativePosition.ZERO_LOCAL;
               var4 = Collections.singleton(var10);
               break label16;
            }
         }

         CommandContext<?> var11 = var1;
         CommandSource var12 = (CommandSource)var11.getSource();
         var4 = var12.getPositionSuggestions();
      }

      Collection var10001 = var4;
      CommandParser var13 = this::parse;
      Predicate var17 = CommandManager.getCommandValidator(var13);
      SuggestionsBuilder var16 = var2;
      Collection var15 = var10001;
      String var14 = var3;
      return CommandSource.suggestPositions(var14, var15, var16, var17);
   }

   @Override
   public Collection getExamples() {
      return m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      c[0] = "\u0006\u0015W<7\u0015\u0006\u0015@`;\u001a\u001c^@~;\u000f\u001b/\u0011#mN";
      c[1] = "\u001b\u0017+l;^\u0005\u001f1#VD\u001d\u001a8naB\u001e\u0018";
      c[2] = "\u001f\u0004PW#[\u0014\u000bA\u0018^C\u0007\fHQ";
      c[3] = int.class;
      d[3] = "java/lang/Integer";
      c[4] = char.class;
      d[4] = "java/lang/Character";
      c[5] = "p:\u0006h):y4\u0005!j7a<\f' <v'E512t0\u00182-:}{83#2v&\u001f/+;`\u0017\u001e/(1v'";
      c[6] = "VVCG4=_X@\u000ew0GPI\b=;PK\u0000\u001a,5R\\]\u001d0=[\u0017}\u001c>5PJZ\u00006<F";
      c[7] = "I_\u00033!\u001bWW\u0019|l\u0001M]\u0000 }\u000bMJ[\u0011`\u0003SR\u0010&n\fO[3'{\u001bQ[";
      c[8] = "xUOr*|f]U=b||WMzkg<dKv``qUMv";
      c[9] = boolean.class;
      d[9] = "java/lang/Boolean";
      c[10] = "w@m\u0001\u001bOiHwNvUqM~\u0003ASrOh";
      c[11] = "\u0002\u0012}\u001d7\u0019\t\u001dlRV\u0017\u0002\u0016h\b";
      c[12] = "BO\\~\u0003F\\GF1~V\\";
      c[13] = "Ri9L\u001fw[g:\u0005\\zCo3\u0003\u0016qTtz\u0001\u001dvEc,\u0016\\[^k9\u0003\u001c|ri:\u0016\u0017`E";
      c[14] = "}\u001fje\nt}\u001f}9\u0006{gT}'\u0006n`%,zP-";
      c[15] = "IF\u0006Ax\u0010IF\u0011\u001dt\u001fS\r\u0011\u0003t\nT|@^\"I\u0003@\u001e\u000ef\nx\u0011CX$";
      c[16] = "E+n#=jK\")+:q\u0006#dj3Un:\u0010}cnM:\u001a\u00000ix95\u000b\u0017Nk \fvdfb+\u0005\u001e\u0001}p/2%=\\\u0011+r( i[|\u0015\u0006\u0004PR\u0007w*\u0018m\u001f\u000b\u000fvmBE\u0017\u00179 O`\u000b7!dqq-v\u0005:Vr\b!\u000b\u0019op\u0000#\u0018d\u007fz)r\u001c\u001b";
      c[17] = "\\P$L\u000flU^'\u0005LaMV.\u0003\u0006jZMg1\u0016qVQ.0\u0007b[Z;";
      c[18] = "t\u000e{w9@t\u000el+5OnEl55Zi4=mg";
      c[19] = "M\u000eD\"SGC\u0007\u0003*T\\\u000e\u0006Nk\u007fkW.\u000f#q\u001eo\u0006/|VoO\u000f;)t\u0010\u0016,\u000e$CyR\\\u001d;\u000fFB\u0018\u0002\u0019smn\r\f\bxgb\\\u001f%xgx/\r%[{S\n>\b{\u007fe\u001c\u0003wwaq\t\u0001\u000ep\u001f\u0012\f\u0002\u0019\fqT; #]N\u0014>]\u0002vMtR/\u0002{";
      c[20] = long.class;
      d[20] = "java/lang/Long";
      c[21] = "h\"%\u001e\f\u001cv*?Qc\u001bp\"*\f";
      c[22] = "eC+y<\\\u0010c v-\u0013qm+})I\u0005";
      c[23] = "C$e;ui],\u007ft\u0017uZ1";
      c[24] = void.class;
      d[24] = "java/lang/Void";
      c[25] = "A\u0010zbBEA\u0010m>NJ[[m N_\\*9x\u0019";
      c[26] = "#|Kr-\u0018#|\\.!\u001797\\0!\u0002>F\rnwI";
      c[27] = "db| \u0018adbk|\u0014n~)kb\u0014{yX;?E";
      c[28] = "\"t/Gp++z,\u000e3&3r%\by-$il\fe'$k6\u0000r*25\u0011\u0000p4-~\u0001\u0006p) u&,e'$k6\u0000r*\u0015b2\f";
      c[29] = "9\u000fy'H`0\u0001zn\u000bm(\tshAf?\u0012:@Hb/\u0014ukIj\t\u0014f`Kh\b\u0005um@}";
      c[30] = "tJDw\n6}DG>I;eLN8\u00030rW\u0007<\u001f:rU]0\b7d\u000bj6\n4vKM\n\u001e7cDQ\u001c\u001f:rU]0\b7";
      c[31] = double.class;
      d[31] = "java/lang/Double";
      c[32] = "Y})\\\u000f<^wg\\b#_jR\u0019\u0018#Ul\u0019^S7Tn{\u0014[>N\u0016y\u000e\u0003cLkz\t\u0004f2";
      c[33] = "o=x\u0012\f[mh)PuTb$(J\u0019f0cq\u001dD1d#$@\fNe*'\u0010u";
      c[34] = "\u001dl)L\t0Kx*w\u0017?Pb \u001b%k\u0013=xMr#P{w\f\u0003nInG";
      c[35] = "\u0000/>S\u007fD\u00010r\u000b\u0011\r\u0003-9X\u0011\u001e\u0001gzXu\u0019\u000b)z5z\u000e\u0006:;J{\u0007\u0005jB";
      c[36] = "GK+/\u00185@Ae/u:EFAz\u001c=,\u001eumO2\u0013\u0010$-\u0016Q";
      c[37] = "/yR|$\u00054y\u0002}K\\#}\fe'n\u007f>W3KR%1To/U/\u007fT\u0002*Ap\u007f\u0003>1A ~l";
      c[38] = ".[[B,8)Q\u0015BA'&Q\u0013z!6$\u000b\u0015\u0007\"1#\u000ek";
      c[39] = "\u0005RB*\u0012-BP_h~4\\GWS\u0002_\u0006\u001fB|\u0006=L\u0017Kf~dVRFw\u0014`\u0007^F\u001a";
      c[40] = "IWE\u0006)\u0014L^\u0018\u0011S\u001aE[D\u0007?(\u0011\u001a\u0019YS\u001eXFB\u001a8\u001bQ\u001bU`";
      c[41] = "Q\b3ys V\u0002}y\u001e+W\u001fH<d?]\u0019\u0003{/+\\\u001ba1'\"Fc";
      c[42] = "a-$I+\u0011e&*SM\u000e7*\u001b](\b;0 V\"ac*.\u0000!\u0013$(3BM";
      c[43] = "V \bjDD\u0004n\u000fv#JN?\u001e{N~U.\u0017LDGH?\u0007{#BY6L6\u001aYO4\u0016\u0007GM[o\u0014cZDDow";
      c[44] = "n\u0018dW%w3\u0011>A\u0015FF\u0006U`t\u007fm\u001d9k(-|>[u*M[\u0019`Jp,?>cCd,[>>Q\\Os T\fjMK3mZhp@@n\r[yL\u0019KKYn[\u0011YmMo].5{QqBAfKgz>=clERlGUjU\u007fH9t\bUdb2D1yi}\u000f{Aesr\u0001\u0004\u000b${d\u0006fA,r~~";
      c[45] = "=,\u0015\u001e-ay'S@\\gd6P\u000e\\7o*\u0010\u0014b:q5\u0011\u007f";
      c[46] = "t[J\u0017s\u0012o[\u001a\u0016\u001cKx_\u0014\u000epy$\u001cHQ\u001cK(G\u0011RnT%S\u0015iy\u0013qFO\u001bf\u001eeBt";
      c[47] = "tM\n%X\u001esGD%5\u0002rKY\u001d\u000e\u0010cMWw\nAoM:";
      c[48] = "LUm#~b@L?,\u0002uZw7<~\u001cOZm+kuXYkw\u0002sJL7!bvQ\u000blG";
      c[49] = "WS|qp\fLS,p\u001fU[W\"hsg\u0007\u0014~4\u001f[]\u001bzb{\\WUz\u000f!^L\u0011!0/\u000f\fHBng\u000eHD~ug^I+";
      c[50] = "`j {-#6~#@3,-d),\u0001pk:v@o=>4\"2(?#vN1*8a\u007f?|3-Q?5%/'!;>+5Al|p)k:8\u007f6xV|?`r+hq!\u007fs@";
      c[51] = "Xl02w;\u001fn-p\u001b(\u001a]:zg8a.1x!*^ `8xI";
      c[52] = "LiL\u000fk\u0003\u0014m\u0010\f[\u0005\u00125E\u00196\u0002\u00145*B#A\b*G\u0001>\u0011\u0017S\u001a\u0000*\u0017\u0017iVM$\u001bs";
      c[53] = "\u0019f3l\u0019\u0017ZqdwkEEv\u0003y\u0016PCgX!\u0013\u0015Ss5b\u000eEL\n";
      c[54] = "\"Oc3,8lJ1$A!~Ni?-\u0013\"\b2hA-mIma.{)XdX|<-[4#(?k\n\t";
   }

   static {
      long[] var26 = new long[]{
         9047993318251144940L,
         -6925192450111863890L,
         -3823999518958942050L,
         -3478989664005544108L,
         -3723150469158069854L,
         2103531270978696865L,
         5540342140666921102L,
         8938686136025446688L,
         -396236770080394611L,
         3988855524718489610L,
         -8199757489156472160L,
         3296466844440648610L,
         8466154870602535431L,
         -9136509277410086240L,
         -1545052785761023307L,
         -4548147718259466067L,
         -3474099175253602505L,
         7477029411098133416L,
         2965223763110564093L,
         2399790640405689985L,
         7434333781070883639L,
         5666026935120016730L,
         -5844948092726972862L,
         1205075448127643833L,
         -9083667487615771836L,
         -5749216531255137452L,
         -3272410614158672961L,
         -5134212900721562006L,
         -2171925777361692648L,
         4831431302732925525L,
         -5796344650279854250L,
         -7452962298095470600L,
         7666579647574935061L,
         -2712948779077729405L,
         402134423146699173L,
         6808187798616429130L
      };
      a = var26;
      Integer[] var27 = new Integer[36];
      b = var27;
      Object[] var28 = new Object[]{
         "\u0006\u0015W<7\u0015\u0006\u0015@`;\u001a\u001c^@~;\u000f\u001b/\u0011#mN",
         "\u001b\u0017+l;^\u0005\u001f1#VD\u001d\u001a8naB\u001e\u0018",
         "\u001f\u0004PW#[\u0014\u000bA\u0018^C\u0007\fHQ",
         int.class,
         char.class,
         "p:\u0006h):y4\u0005!j7a<\f' <v'E512t0\u00182-:}{83#2v&\u001f/+;`\u0017\u001e/(1v'",
         "VVCG4=_X@\u000ew0GPI\b=;PK\u0000\u001a,5R\\]\u001d0=[\u0017}\u001c>5PJZ\u00006<F",
         "I_\u00033!\u001bWW\u0019|l\u0001M]\u0000 }\u000bMJ[\u0011`\u0003SR\u0010&n\fO[3'{\u001bQ[",
         "xUOr*|f]U=b||WMzkg<dKv``qUMv",
         boolean.class,
         "w@m\u0001\u001bOiHwNvUqM~\u0003ASrOh",
         "\u0002\u0012}\u001d7\u0019\t\u001dlRV\u0017\u0002\u0016h\b",
         "BO\\~\u0003F\\GF1~V\\",
         "Ri9L\u001fw[g:\u0005\\zCo3\u0003\u0016qTtz\u0001\u001dvEc,\u0016\\[^k9\u0003\u001c|ri:\u0016\u0017`E",
         "}\u001fje\nt}\u001f}9\u0006{gT}'\u0006n`%,zP-",
         "IF\u0006Ax\u0010IF\u0011\u001dt\u001fS\r\u0011\u0003t\nT|@^\"I\u0003@\u001e\u000ef\nx\u0011CX$",
         "E+n#=jK\")+:q\u0006#dj3Un:\u0010}cnM:\u001a\u00000ix95\u000b\u0017Nk \fvdfb+\u0005\u001e\u0001}p/2%=\\\u0011+r( i[|\u0015\u0006\u0004PR\u0007w*\u0018m\u001f\u000b\u000fvmBE\u0017\u00179 O`\u000b7!dqq-v\u0005:Vr\b!\u000b\u0019op\u0000#\u0018d\u007fz)r\u001c\u001b",
         "\\P$L\u000flU^'\u0005LaMV.\u0003\u0006jZMg1\u0016qVQ.0\u0007b[Z;",
         "t\u000e{w9@t\u000el+5OnEl55Zi4=mg",
         "M\u000eD\"SGC\u0007\u0003*T\\\u000e\u0006Nk\u007fkW.\u000f#q\u001eo\u0006/|VoO\u000f;)t\u0010\u0016,\u000e$CyR\\\u001d;\u000fFB\u0018\u0002\u0019smn\r\f\bxgb\\\u001f%xgx/\r%[{S\n>\b{\u007fe\u001c\u0003wwaq\t\u0001\u000ep\u001f\u0012\f\u0002\u0019\fqT; #]N\u0014>]\u0002vMtR/\u0002{",
         long.class,
         "h\"%\u001e\f\u001cv*?Qc\u001bp\"*\f",
         "eC+y<\\\u0010c v-\u0013qm+})I\u0005",
         "C$e;ui],\u007ft\u0017uZ1",
         void.class,
         "A\u0010zbBEA\u0010m>NJ[[m N_\\*9x\u0019",
         "#|Kr-\u0018#|\\.!\u001797\\0!\u0002>F\rnwI",
         "db| \u0018adbk|\u0014n~)kb\u0014{yX;?E",
         "\"t/Gp++z,\u000e3&3r%\by-$il\fe'$k6\u0000r*25\u0011\u0000p4-~\u0001\u0006p) u&,e'$k6\u0000r*\u0015b2\f",
         "9\u000fy'H`0\u0001zn\u000bm(\tshAf?\u0012:@Hb/\u0014ukIj\t\u0014f`Kh\b\u0005um@}",
         "tJDw\n6}DG>I;eLN8\u00030rW\u0007<\u001f:rU]0\b7d\u000bj6\n4vKM\n\u001e7cDQ\u001c\u001f:rU]0\b7",
         double.class,
         "Y})\\\u000f<^wg\\b#_jR\u0019\u0018#Ul\u0019^S7Tn{\u0014[>N\u0016y\u000e\u0003cLkz\t\u0004f2",
         "o=x\u0012\f[mh)PuTb$(J\u0019f0cq\u001dD1d#$@\fNe*'\u0010u",
         "\u001dl)L\t0Kx*w\u0017?Pb \u001b%k\u0013=xMr#P{w\f\u0003nInG",
         "\u0000/>S\u007fD\u00010r\u000b\u0011\r\u0003-9X\u0011\u001e\u0001gzXu\u0019\u000b)z5z\u000e\u0006:;J{\u0007\u0005jB",
         "GK+/\u00185@Ae/u:EFAz\u001c=,\u001eumO2\u0013\u0010$-\u0016Q",
         "/yR|$\u00054y\u0002}K\\#}\fe'n\u007f>W3KR%1To/U/\u007fT\u0002*Ap\u007f\u0003>1A ~l",
         ".[[B,8)Q\u0015BA'&Q\u0013z!6$\u000b\u0015\u0007\"1#\u000ek",
         "\u0005RB*\u0012-BP_h~4\\GWS\u0002_\u0006\u001fB|\u0006=L\u0017Kf~dVRFw\u0014`\u0007^F\u001a",
         "IWE\u0006)\u0014L^\u0018\u0011S\u001aE[D\u0007?(\u0011\u001a\u0019YS\u001eXFB\u001a8\u001bQ\u001bU`",
         "Q\b3ys V\u0002}y\u001e+W\u001fH<d?]\u0019\u0003{/+\\\u001ba1'\"Fc",
         "a-$I+\u0011e&*SM\u000e7*\u001b](\b;0 V\"ac*.\u0000!\u0013$(3BM",
         "V \bjDD\u0004n\u000fv#JN?\u001e{N~U.\u0017LDGH?\u0007{#BY6L6\u001aYO4\u0016\u0007GM[o\u0014cZDDow",
         "n\u0018dW%w3\u0011>A\u0015FF\u0006U`t\u007fm\u001d9k(-|>[u*M[\u0019`Jp,?>cCd,[>>Q\\Os T\fjMK3mZhp@@n\r[yL\u0019KKYn[\u0011YmMo].5{QqBAfKgz>=clERlGUjU\u007fH9t\bUdb2D1yi}\u000f{Aesr\u0001\u0004\u000b${d\u0006fA,r~~",
         "=,\u0015\u001e-ay'S@\\gd6P\u000e\\7o*\u0010\u0014b:q5\u0011\u007f",
         "t[J\u0017s\u0012o[\u001a\u0016\u001cKx_\u0014\u000epy$\u001cHQ\u001cK(G\u0011RnT%S\u0015iy\u0013qFO\u001bf\u001eeBt",
         "tM\n%X\u001esGD%5\u0002rKY\u001d\u000e\u0010cMWw\nAoM:",
         "LUm#~b@L?,\u0002uZw7<~\u001cOZm+kuXYkw\u0002sJL7!bvQ\u000blG",
         "WS|qp\fLS,p\u001fU[W\"hsg\u0007\u0014~4\u001f[]\u001bzb{\\WUz\u000f!^L\u0011!0/\u000f\fHBng\u000eHD~ug^I+",
         "`j {-#6~#@3,-d),\u0001pk:v@o=>4\"2(?#vN1*8a\u007f?|3-Q?5%/'!;>+5Al|p)k:8\u007f6xV|?`r+hq!\u007fs@",
         "Xl02w;\u001fn-p\u001b(\u001a]:zg8a.1x!*^ `8xI",
         "LiL\u000fk\u0003\u0014m\u0010\f[\u0005\u00125E\u00196\u0002\u00145*B#A\b*G\u0001>\u0011\u0017S\u001a\u0000*\u0017\u0017iVM$\u001bs",
         "\u0019f3l\u0019\u0017ZqdwkEEv\u0003y\u0016PCgX!\u0013\u0015Ss5b\u000eEL\n",
         "\"Oc3,8lJ1$A!~Ni?-\u0013\"\b2hA-mIma.{)XdX|<-[4#(?k\n\t"
      };
      c = var28;
      String[] var29 = new String[55];
      var29[3] = "java/lang/Integer";
      var29[4] = "java/lang/Character";
      var29[9] = "java/lang/Boolean";
      var29[20] = "java/lang/Long";
      var29[24] = "java/lang/Void";
      var29[31] = "java/lang/Double";
      d = var29;
      long[] var30 = new long[]{12060L, 7611140416037150399L, 106367L};
      long[] var0 = var30;
      String[] var31 = new String[]{"^1 ^ ^-5", "^ ^ ^", "0.1 -0.5 .9", "~0.5 ~1 ~-5", "0 0 0", "~ ~ ~"};
      String[] var16 = var31;
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(7611140416037150399L);
      String[] var10000 = new String[]{var16[4], var16[5], var16[1], var16[0], var16[2], null};
      var10000[((int)(var0[2] - 59211L - 47156L) & 65535) << 16 | (int)(var0[0] - 59211L + 47156L) & 65535] = var16[3];
      String[] var25 = var10000;
      m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ = Arrays.asList(var25);
   }
}
