package me.mioclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import java.util.function.Supplier;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import org.slf4j.Logger;

public final class MioType0494 implements MioContract1416, MioContract1450 {
   private static IRCModule m$$eHbmCj0ChS5uYSEksKNli6Y2ak27Pn8eGtERcRHyqtDrduPCBkNE2MRSvWbIcBkBWS1F7gKWUxgbq4EwLCawcaUZCCB9hDNbG;
   public static final String m$$01kiPfvoG7wrZ0qSCVgttQA3EK8JGOsquTpJHiNf6kv7efvhzaITvEmCFzLuxhjT4aJ6nB3iN2art823iMnodsxkfsrVJZMwU;
   public static final int m$$QXcSbpOJsf6tiah3e2f9kJHEGBMjU5RUdX6qSSaVU1VQcRN5aupdQ8k84RV8RqQ9ZkQrLzpRElWTCQtEAPk6dmtwqwU8SknkW;
   public static final int m$$G99D8TcWMeFLZ8hJBvEN75YEPuvlzxK4wuMbtNLbjjnsWvrJiYVRh914dZM7Orv4CGz9URKd69wSLgLjEdZ03RW5byLZM2em1;
   private CompletableFuture m$$P1nUt6ELuczQBK5XouracNJIZCOlDu2JcKHOsi6YWLMI6fXx4WF3HJ701zG5ASLtYlCOIJ6XlExX797sM0kB8PX0gBjdLTWWQ;
   private final Set m$$yp4Fve3U9kLF2YCrA9Jidg7UIiYrMxxAJ5oUqK6DiSvxLWENxvrbrHmpPen6BaOHWryElJeyQ5e2NAlK5jwxKPVkBzyl8kLjR;
   private final Map m$$gzGyhO2Rm6AKRi94bT1yDEpkYYBXeizVsso6VOXL4mNOpVn1IV3jSu2j9pOhaKmSGp8BAM2s6Hje6islpATR5XDMGnyuYYfIa;
   private final List m$$uGvXGU6CZ6Ek7Yg2iDu0pxeGMqm5QOeuw2XD2vbFWMKlMlp7HLFtcLajLydQu0iO2WkAQy3npmeolbvd2ZCshIKyOvwXQ9VRo;
   private String[] m$$OVQbfHQPpCua9QNTgsOldvlJl8bwb7uGVnJrdUY102QEub18GekteSbWbrawZpDySt1ayy0tvBUCFHipmaiN8jIEZQpU3unYu;
   private final EventLoopGroup m$$s8TQjOChkFQeqhf7M6lqh4hNT0CcK7r5CCsFV6vhj4YNTWhV5fg5jDCfZ47UuQbGsBxa4XrAgv4SLASTUqf5ZC0CtmDER5Xjw;
   private final Bootstrap m$$NEm6osrRqCkHtU6ScBCji6gtPvsb7m1BKhauxvy2fj2J3dBXiR1eb3SG903EmssWrJoeMjyLBiWH1rOxUpHAb1H4WcZ928h2N;
   private Channel m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
   private boolean m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6;
   private long m$$Rbt8uoQ8sINfGiZCrVo9M0wFj2wGTaIZcZLooABEKY1yXMbpmCpfGP8LOkZoALU4CYbDmaeVGJsw6U1Z3FLIydJWH8t5Bg4JX;
   private static int protectionSeed;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] g;
   private static final Long[] h;
   private static final Object[] i = new Object[93];
   private static final String[] j = new String[93];

   public MioType0494() {
      Object var1 = null;
      this.m$$P1nUt6ELuczQBK5XouracNJIZCOlDu2JcKHOsi6YWLMI6fXx4WF3HJ701zG5ASLtYlCOIJ6XlExX797sM0kB8PX0gBjdLTWWQ = CompletableFuture.completedFuture(var1);
      this.m$$yp4Fve3U9kLF2YCrA9Jidg7UIiYrMxxAJ5oUqK6DiSvxLWENxvrbrHmpPen6BaOHWryElJeyQ5e2NAlK5jwxKPVkBzyl8kLjR = new HashSet();
      this.m$$gzGyhO2Rm6AKRi94bT1yDEpkYYBXeizVsso6VOXL4mNOpVn1IV3jSu2j9pOhaKmSGp8BAM2s6Hje6islpATR5XDMGnyuYYfIa = new ConcurrentHashMap();
      this.m$$uGvXGU6CZ6Ek7Yg2iDu0pxeGMqm5QOeuw2XD2vbFWMKlMlp7HLFtcLajLydQu0iO2WkAQy3npmeolbvd2ZCshIKyOvwXQ9VRo = new ArrayList();
      this.m$$s8TQjOChkFQeqhf7M6lqh4hNT0CcK7r5CCsFV6vhj4YNTWhV5fg5jDCfZ47UuQbGsBxa4XrAgv4SLASTUqf5ZC0CtmDER5Xjw = new NioEventLoopGroup();
      MioType0494 var3 = this;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
      this.m$$NEm6osrRqCkHtU6ScBCji6gtPvsb7m1BKhauxvy2fj2J3dBXiR1eb3SG903EmssWrJoeMjyLBiWH1rOxUpHAb1H4WcZ928h2N = new Bootstrap();
      EventLoopGroup var5 = this.m$$s8TQjOChkFQeqhf7M6lqh4hNT0CcK7r5CCsFV6vhj4YNTWhV5fg5jDCfZ47UuQbGsBxa4XrAgv4SLASTUqf5ZC0CtmDER5Xjw;
      Bootstrap var4 = this.m$$NEm6osrRqCkHtU6ScBCji6gtPvsb7m1BKhauxvy2fj2J3dBXiR1eb3SG903EmssWrJoeMjyLBiWH1rOxUpHAb1H4WcZ928h2N;
      Bootstrap var10000 = (Bootstrap)var4.group(var5);
      Class<NioSocketChannel> var7 = NioSocketChannel.class;
      Bootstrap var6 = var10000;
      var10000 = (Bootstrap)var6.channel(var7);
      MioType1355 var9 = new MioType1355();
      Bootstrap var8 = var10000;
      var8.handler(var9);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      IRCModule var2 = (IRCModule)NativeBridge.module(IRCModule.class);
      if (var2.isToggled()) {
         if (this.m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6) {
            int var4 = 1443695564;
            MioType0494 var3 = this;
            if (!var3.m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(var4)
               && this.m$$Rbt8uoQ8sINfGiZCrVo9M0wFj2wGTaIZcZLooABEKY1yXMbpmCpfGP8LOkZoALU4CYbDmaeVGJsw6U1Z3FLIydJWH8t5Bg4JX + 10000L
                  < System.currentTimeMillis()) {
               this.m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6 = false;
               int var6 = -776076906;
               MioType0494 var5 = this;
               var5.m$$nFtDT12IM5d6QCrmyVXCHhhzZU4w7y943Acsi4rJQyY3ckXBHdWkMqxL1puZYYFd7zqbJpnJUfES68vgX3Dy8syrjEPXrLbUz(var6);
            }
         }
      }
   }

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      JsonArray var2 = new JsonArray();
      Set var5 = this.m$$yp4Fve3U9kLF2YCrA9Jidg7UIiYrMxxAJ5oUqK6DiSvxLWENxvrbrHmpPen6BaOHWryElJeyQ5e2NAlK5jwxKPVkBzyl8kLjR;
      Iterator var3 = var5.iterator();

      while (true) {
         Iterator var6 = var3;
         if (!var6.hasNext()) {
            String var10001 = recoveredText$0();
            JsonArray var12 = var2;
            String var11 = var10001;
            JsonObject var10 = var1;
            var10.add(var11, var12);
            return var1;
         }

         Iterator var7 = var3;
         String var4 = (String)var7.next();
         String var9 = var4;
         JsonArray var8 = var2;
         var8.add(var9);
      }
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var5 = var1;
      JsonObject var2 = var5.getAsJsonObject();
      String var7 = recoveredText$0();
      JsonObject var6 = var2;
      if (var6.has(var7)) {
         String var9 = recoveredText$0();
         JsonObject var8 = var2;
         JsonArray var10 = var8.getAsJsonArray(var9);
         Iterator var3 = var10.iterator();

         while (true) {
            Iterator var11 = var3;
            if (!var11.hasNext()) {
               break;
            }

            Iterator var12 = var3;
            JsonElement var4 = (JsonElement)var12.next();
            Set var10000 = this.m$$yp4Fve3U9kLF2YCrA9Jidg7UIiYrMxxAJ5oUqK6DiSvxLWENxvrbrHmpPen6BaOHWryElJeyQ5e2NAlK5jwxKPVkBzyl8kLjR;
            JsonElement var13 = var4;
            String var15 = var13.getAsString();
            Set var14 = var10000;
            var14.add(var15);
         }
      }
   }

   @Override
   public String getConfigName() {
      return recoveredText$1();
   }

   public void m$$nFtDT12IM5d6QCrmyVXCHhhzZU4w7y943Acsi4rJQyY3ckXBHdWkMqxL1puZYYFd7zqbJpnJUfES68vgX3Dy8syrjEPXrLbUz(int var1) {
      CompletableFuture var2 = this.m$$P1nUt6ELuczQBK5XouracNJIZCOlDu2JcKHOsi6YWLMI6fXx4WF3HJ701zG5ASLtYlCOIJ6XlExX797sM0kB8PX0gBjdLTWWQ;
      if (var2.isDone()) {
         Supplier<Channel> var10001 = () -> {
            try {
               Bootstrap var10001x = this.m$$NEm6osrRqCkHtU6ScBCji6gtPvsb7m1BKhauxvy2fj2J3dBXiR1eb3SG903EmssWrJoeMjyLBiWH1rOxUpHAb1H4WcZ928h2N;
               String var10002 = recoveredText$10();
               char var4x = '\ubc7a';
               String var3x = var10002;
               Bootstrap var2x = var10001x;
               ChannelFuture var5 = var2x.connect(var3x, var4x);
               ChannelFuture var6 = var5.sync();
               this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy = var6.channel();
            } catch (InterruptedException var7) {
            }

            return this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
         };
         ExecutorService var4 = m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB;
         Supplier<Channel> lambdaLocal3 = var10001;
         this.m$$P1nUt6ELuczQBK5XouracNJIZCOlDu2JcKHOsi6YWLMI6fXx4WF3HJ701zG5ASLtYlCOIJ6XlExX797sM0kB8PX0gBjdLTWWQ = CompletableFuture.supplyAsync(
            lambdaLocal3, var4
         );
      }
   }

   public void m$$HCgPUZBFI095QwCUgBZu709SEhq9GekdL5qJ3zfMexbvHMNbpY8Ysdgl8JpnLMmZiiBz4lyvGu94e3A2G0Ss3NBLfqcCTO0Cr(int var1) {
      int var3 = (-1716440046 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      MioType0494 var2 = this;
      if (var2.m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(var3)) {
         CompletableFuture var4 = this.m$$P1nUt6ELuczQBK5XouracNJIZCOlDu2JcKHOsi6YWLMI6fXx4WF3HJ701zG5ASLtYlCOIJ6XlExX797sM0kB8PX0gBjdLTWWQ;
         if (var4.isDone()) {
            Channel var5 = this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
            var5.disconnect();
         } else {
            CompletableFuture var10000 = this.m$$P1nUt6ELuczQBK5XouracNJIZCOlDu2JcKHOsi6YWLMI6fXx4WF3HJ701zG5ASLtYlCOIJ6XlExX797sM0kB8PX0gBjdLTWWQ;
            Consumer<Object> lambdaLocal7 = var1x -> {
               int var3x = 294736302;
               MioType0494 var2x = this;
               var2x.m$$HCgPUZBFI095QwCUgBZu709SEhq9GekdL5qJ3zfMexbvHMNbpY8Ysdgl8JpnLMmZiiBz4lyvGu94e3A2G0Ss3NBLfqcCTO0Cr(var3x);
            };
            CompletableFuture var6 = var10000;
            var6.thenAccept(lambdaLocal7);
         }
      }

      this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy = null;
   }

   public void m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(String var1, int var2) {
      int var4 = ((554772941 + var2 >>> 5 | 554772941 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
      MioType0494 var3 = this;
      if (var3.m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(var4)) {
         Channel var10000 = this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
         MioType0066 var6 = new MioType0066(recoveredText$2(), var1);
         Channel var5 = var10000;
         var5.writeAndFlush(var6);
      }
   }

   public void m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(String var1, String var2) {
      int var4 = 1443695564;
      MioType0494 var3 = this;
      if (var3.m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(var4)) {
         Channel var10000 = this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
         MioType0066 var6 = new MioType0066(
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$3()),
            var1
         );
         Channel var5 = var10000;
         var5.writeAndFlush(var6);
      }
   }

   public void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(String var1, int var2) {
      int var4 = (1460472265 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 16777216;
      MioType0494 var3 = this;
      if (var3.m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(var4)) {
         Channel var10000 = this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
         MioType0066 var6 = new MioType0066(recoveredText$4(), var1);
         Channel var5 = var10000;
         var5.writeAndFlush(var6);
      }
   }

   public void m$$WibX01ziqn4CAXnKKzCIrKbABJZujS4KkkbQNdkyCtXRLIci6NNFgIG9LWuxXyFesr9hqOitZU2W4IJtEZhHBTaxYwnyY1obH(int var1) {
      int var3 = 1714805830 - (-894328386 | var1) ^ var1 >>> 1;
      MioType0494 var2 = this;
      if (var2.m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(var3)) {
         Channel var10000 = this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
         MioType0066 var5 = new MioType0066(recoveredText$5(), recoveredText$6());
         Channel var4 = var10000;
         var4.writeAndFlush(var5);
      }
   }

   public void m$$zAbsKoQyM7kyIOaU74wPVd9ReFRT5h6puBGIWI4VxSHpGdkUR6xUu5hZkbCtWb6KH1M8NIfWOfJReJjryJHbT9FXrDIUNDYly(String var1, int var2) {
      int var4 = ((1004003142 + var2 >>> 5 | 1004003142 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
      MioType0494 var3 = this;
      if (var3.m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(var4)) {
         Channel var10000 = this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
         MioType0315 var6 = new MioType0315(var1);
         Channel var5 = var10000;
         var5.writeAndFlush(var6);
      } else {
         int var8 = ((1144101582 + var2 >>> 15 | 1144101582 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
         MioType0494 var7 = this;
         var7.m$$ToRqKBuzYEdqjL5UT3RbOMZgyfhKB3d5ckzbkMG3CxAbbSyogJsDnIKtdqE0fP2kpCmRSPiAGmrtEmWtoyezYYM0gbZu6ZfJs(var8);
      }
   }

   public void m$$uS1p9HsyI8P50NZaGgEZ9UYHM9qxKw8P7OuniBRpvvN3zRD93E37ERxw3yBVq9b1XBunuvZ5uESldHkYCzJcsz5TEeUhAJP18(int var1) {
      int var3 = (
            (((1321738517 ^ protectionSeed + var1) >>> 7 | (1321738517 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((1321738517 ^ protectionSeed + var1) >>> 7 | (1321738517 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      MioType0494 var2 = this;
      if (var2.m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(var3)) {
         Channel var10000 = this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
         MioType1767 var5 = new MioType1767();
         Channel var4 = var10000;
         var4.writeAndFlush(var5);
      } else {
         int var6 = ((-1999477935 + (protectionSeed - var1) >>> 6 | -1999477935 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
         int var8 = Integer.reverseBytes(var6) ^ protectionSeed;
         MioType0494 var7 = this;
         var7.m$$ToRqKBuzYEdqjL5UT3RbOMZgyfhKB3d5ckzbkMG3CxAbbSyogJsDnIKtdqE0fP2kpCmRSPiAGmrtEmWtoyezYYM0gbZu6ZfJs(var8);
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var1, String var2, BlockPos var3) {
      int var5 = 1443695564;
      MioType0494 var4 = this;
      if (var4.m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(var5)) {
         Channel var10000 = this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
         BlockPos var6 = var3;
         int var10005 = ((Vec3i)var6).getX();
         BlockPos var7 = var3;
         int var10006 = ((Vec3i)var7).getY();
         BlockPos var8 = var3;
         MioType1388 var10 = new MioType1388(var1, var2, var10005, var10006, ((Vec3i)var8).getZ());
         Channel var9 = var10000;
         var9.writeAndFlush(var10);
      } else {
         int var12 = -686420039;
         MioType0494 var11 = this;
         var11.m$$ToRqKBuzYEdqjL5UT3RbOMZgyfhKB3d5ckzbkMG3CxAbbSyogJsDnIKtdqE0fP2kpCmRSPiAGmrtEmWtoyezYYM0gbZu6ZfJs(var12);
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      String var1, String var2, String var3, byte[] var4
   ) {
      int var6 = 1443695564;
      MioType0494 var5 = this;
      if (var5.m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(var6)) {
         Channel var10000 = this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
         MioType1300 var8 = new MioType1300(var1, var2, var3, var4);
         Channel var7 = var10000;
         var7.writeAndFlush(var8);
      } else {
         int var10 = -686420039;
         MioType0494 var9 = this;
         var9.m$$ToRqKBuzYEdqjL5UT3RbOMZgyfhKB3d5ckzbkMG3CxAbbSyogJsDnIKtdqE0fP2kpCmRSPiAGmrtEmWtoyezYYM0gbZu6ZfJs(var10);
      }
   }

   public void m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L(String var1, int var2) {
      int var4 = (((1413419980 ^ var2 + 14) + 17 >>> 17 | (1413419980 ^ var2 + 14) + 17 << 15) ^ protectionSeed) - 14;
      MioType0494 var3 = this;
      if (var3.m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(var4)) {
         Channel var10000 = this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
         MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         Session var6 = var5.getSession();
         MioType1763 var8 = new MioType1763(var1, var6.getUsername());
         Channel var7 = var10000;
         var7.writeAndFlush(var8);
      } else {
         int var9 = (1489242213 ^ var2 << 3) + 3493470 ^ var2;
         int var11 = Integer.reverse(var9) - protectionSeed;
         MioType0494 var10 = this;
         var10.m$$ToRqKBuzYEdqjL5UT3RbOMZgyfhKB3d5ckzbkMG3CxAbbSyogJsDnIKtdqE0fP2kpCmRSPiAGmrtEmWtoyezYYM0gbZu6ZfJs(var11);
      }
   }

   public boolean m$$xQVKg6MLquwmsVOMBawJpxrMvBMt5oIQnOKjpVmsir1FUk74yeDki0jLXZR9S7yLt3OGzE5iEJcXu8vXvZDLOB2b6EovNSfj7(int var1) {
      if (this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy != null) {
         Channel var2 = this.m$$cDlZiH3BXM9O7LYYzfdSamPYEQf5GKm8bpzzYuq9hT8mXna88e1ocvcdACbEi3D9tXzJvBFHPjNPtusOEyWy66GlEmSLOlCuy;
         if (var2.isActive()) {
            return true;
         }
      }

      return false;
   }

   private void m$$ToRqKBuzYEdqjL5UT3RbOMZgyfhKB3d5ckzbkMG3CxAbbSyogJsDnIKtdqE0fP2kpCmRSPiAGmrtEmWtoyezYYM0gbZu6ZfJs(int var1) {
      try {
         Formatting var3 = Formatting.RED;
         String var4 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var3))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$7());
         MutableText var10000 = Text.literal(var4);
         int var10001 = (
               (((1204163014 ^ protectionSeed + var1) >>> 7 | (1204163014 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                  | (((1204163014 ^ protectionSeed + var1) >>> 7 | (1204163014 ^ protectionSeed + var1) << 25) ^ var1) << 29
            )
            ^ protectionSeed;
         int var6 = ((276646984 + var1 >>> 5 | 276646984 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
         int var5 = var10001;
         MessageSignatureData var11 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            var5, var6
         );
         MioType0941.MioEnum0942 var9 = MioType0941.MioEnum0942.MID;
         MessageSignatureData var8 = var11;
         MutableText var7 = var10000;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var7, var8, var9);
      } catch (Exception var10) {
      }
   }

   public List m$$La8pVrkYVqwklxyvuvCIb7b3y5LP3eYajXUaYGiFRpsoUBQO2bntBYdLcG5Ulj4J7OM9MymeqvMlJjxtOvPfux6Lz4F5C8Dob(int var1) {
      return this.m$$uGvXGU6CZ6Ek7Yg2iDu0pxeGMqm5QOeuw2XD2vbFWMKlMlp7HLFtcLajLydQu0iO2WkAQy3npmeolbvd2ZCshIKyOvwXQ9VRo;
   }

   public Map m$$NHiiLDHGgafemXer9bo1zmcY5oCs0bmgoxgLr2ruPWUu0TbGZQhkePMD0XgySqtRg3ieUr2BnSB2xvw2FSUjOeamQHfOCa9YR(int var1) {
      return this.m$$gzGyhO2Rm6AKRi94bT1yDEpkYYBXeizVsso6VOXL4mNOpVn1IV3jSu2j9pOhaKmSGp8BAM2s6Hje6islpATR5XDMGnyuYYfIa;
   }

   public Identifier m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7(String var1, int var2) {
      for (IRCModule.MioEnum0435 var6 : IRCModule.MioEnum0435.values()) {
         IRCModule.MioEnum0435 var7 = var6;
         String var10000 = var7.getName();
         String var9 = var1;
         Map var8 = this.m$$gzGyhO2Rm6AKRi94bT1yDEpkYYBXeizVsso6VOXL4mNOpVn1IV3jSu2j9pOhaKmSGp8BAM2s6Hje6islpATR5XDMGnyuYYfIa;
         String var11 = (String)var8.get(var9);
         String var10 = var10000;
         if (var10.equalsIgnoreCase(var11)) {
            IRCModule.MioEnum0435 var12 = var6;
            return var12.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar();
         }
      }

      return null;
   }

   public String[] m$$UtyqoOCa1tDE0CSb2yW4wyymd7j9z6yeOrKvSpwNUIqbqCCU8GCtUb31oEZaNJmsjUbklC7jN4tV8jvawmZCH4GGIH83jvv7Z(int var1) {
      return this.m$$OVQbfHQPpCua9QNTgsOldvlJl8bwb7uGVnJrdUY102QEub18GekteSbWbrawZpDySt1ayy0tvBUCFHipmaiN8jIEZQpU3unYu;
   }

   public void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(String[] var1, int var2) {
      this.m$$OVQbfHQPpCua9QNTgsOldvlJl8bwb7uGVnJrdUY102QEub18GekteSbWbrawZpDySt1ayy0tvBUCFHipmaiN8jIEZQpU3unYu = var1;
   }

   public Set m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA(int var1) {
      return this.m$$yp4Fve3U9kLF2YCrA9Jidg7UIiYrMxxAJ5oUqK6DiSvxLWENxvrbrHmpPen6BaOHWryElJeyQ5e2NAlK5jwxKPVkBzyl8kLjR;
   }

   public void m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(boolean var1, int var2) {
      if (var1 && !this.m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6) {
         IRCModule var4 = (IRCModule)NativeBridge.module(IRCModule.class);
         if (var4.isToggled()) {
            String var3 = recoveredText$8();
            String var6 = var3;
            Logger var5 = m$$7yOAzy6zUaDtL14XyGYNTibaj5Toijy12FvVVGU117D1GMXOsx6Wbs70mn44utMnlkBJf88TpWH5zqbKf2yX2hO0HWrqnP8CZ;
            var5.error(var6);
            MioType0530 var10000 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
            Runnable var10001 = () -> {
               Formatting var1x = Formatting.RED;
               String var2x = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3)
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var1x))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$9());
               MutableText var10000x = Text.literal(var2x);
               int var4x = -627233106;
               int var3x = 8345486;
               MessageSignatureData var10001x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                  var3x, var4x
               );
               MioType0941.MioEnum0942 var7x = MioType0941.MioEnum0942.MID;
               MessageSignatureData var6x = var10001x;
               MutableText var5x = var10000x;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var5x, var6x, var7x);
            };
            byte var9 = 0;
            Runnable var8 = var10001;
            MioType0530 var7 = var10000;
            var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9);
         }
      }

      this.m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6 = var1;
      this.m$$Rbt8uoQ8sINfGiZCrVo9M0wFj2wGTaIZcZLooABEKY1yXMbpmCpfGP8LOkZoALU4CYbDmaeVGJsw6U1Z3FLIydJWH8t5Bg4JX = System.currentTimeMillis();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
recoveredInitializationExit: {

      a();
      String[] var21 = new String[13];
      int var19 = 0;
      String var18 = "0sM\u00b8\u0004\u00ccj\u00a0k\u00b6\u00f7\u000e=\u00e4\u00fd\u00c7V\u00ef\u0005!v\u00ab\u001d\u00ec9H\u00b0\u00f9\u0098@\u00bc\u0095\u00f6\u00c2\u000f\u00c0\u009ar=\u0018\f\u0006\u00f8\f0\u00b4\u00d8\u0010\u0006\u00acf\u00ba\u00f9\u0089\u00b9\u0002j\u007f:1\u00e4\u0095\u00bb\u0080\u008f\u00e7\u0081*\u00f3T\u00cc\u008d\u00b0\u008a\u008e\u0083K\u00a5\u00feDQ\u00f7\u0085c\u00d1\u001c\u00eb\u001b\u0006\t\u00aew~\u00b5\u00c25\u001c\u001b7\u0081\u000f\u0019\u00f8\u00a5,\u00f1\u0080\u0010\u0015\u000f\u00e2q-\u00e9x\u00ca\u00e5\u0005\u0095Z\u00d9\u00d5\u0011\b#\u0004FC\u00a2\u0091\u00a0P\u0006j\u00cf\u00fe\u00fed\u0000\u0011L\u00a0\u00b5vm\u00a7\u0093Jo\u00a2Z\u00df\u0000\u00fa\u009c\u00f2\u0018\u0003C\u0003D\u0011i\u001a\u0011!\u00f9M\u0001\u0017=\t\u0010\u00aaIT\u00b5'=";
      int var20 = "0sM\u00b8\u0004\u00ccj\u00a0k\u00b6\u00f7\u000e=\u00e4\u00fd\u00c7V\u00ef\u0005!v\u00ab\u001d\u00ec9H\u00b0\u00f9\u0098@\u00bc\u0095\u00f6\u00c2\u000f\u00c0\u009ar=\u0018\f\u0006\u00f8\f0\u00b4\u00d8\u0010\u0006\u00acf\u00ba\u00f9\u0089\u00b9\u0002j\u007f:1\u00e4\u0095\u00bb\u0080\u008f\u00e7\u0081*\u00f3T\u00cc\u008d\u00b0\u008a\u008e\u0083K\u00a5\u00feDQ\u00f7\u0085c\u00d1\u001c\u00eb\u001b\u0006\t\u00aew~\u00b5\u00c25\u001c\u001b7\u0081\u000f\u0019\u00f8\u00a5,\u00f1\u0080\u0010\u0015\u000f\u00e2q-\u00e9x\u00ca\u00e5\u0005\u0095Z\u00d9\u00d5\u0011\b#\u0004FC\u00a2\u0091\u00a0P\u0006j\u00cf\u00fe\u00fed\u0000\u0011L\u00a0\u00b5vm\u00a7\u0093Jo\u00a2Z\u00df\u0000\u00fa\u009c\u00f2\u0018\u0003C\u0003D\u0011i\u001a\u0011!\u00f9M\u0001\u0017=\t\u0010\u00aaIT\u00b5'="
         .length();
      char var17 = ')';
      int var28 = -1;

      label88:
      while (true) {
         short var10000 = 22;
         String var10001 = var18.substring(++var28, var28 + var17);
         byte var10002 = -1;

         while (true) {
            char[] var50;
label83: {
               char[] var58 = var10001.toCharArray();
               int var10004 = var58.length;
               int var22 = 0;
               byte var61 = (byte)var10000;
               var50 = var58;
               int var37 = var10004;
               byte var70;
               char[] var78;
               int var10006;
               if (var10004 <= 1) {
                  var78 = var58;
                  var70 = (byte)var10000;
                  var10006 = var22;
               } else {
                  var61 = (byte)var10000;
                  var37 = var10004;
                  if (var10004 <= var22) {
                     break label83;
                  }

                  var78 = var58;
                  var70 = (byte)var10000;
                  var10006 = var22;
               }

               while (true) {
                  var78[var10006] = (char)(var78[var10006] ^ var70 ^ switch (var22 % 7) {
                     case 0 -> 102;
                     case 1 -> 2;
                     case 2 -> 29;
                     case 3 -> 69;
                     case 4 -> 120;
                     case 5 -> 29;
                     default -> 103;
                  });
                  var22++;
                  if (var61 == 0) {
                     var10006 = var61;
                     var78 = var50;
                     var70 = var61;
                  } else {
                     if (var37 <= var22) {
                        break;
                     }

                     var78 = var50;
                     var70 = var61;
                     var10006 = var22;
                  }
               }
            }

            String var63 = new String(var50).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var63;
                  if ((var28 += var17) >= var20) {
                     c = var21;
                     d = new String[13];
                     long var8 = 3272763478798351956L;
                     long[] var14 = new long[71];
                     int var11 = 0;
                     String var12 = "\u00fc\u00c5\u00c8x0\u00fd\u00cf;\u00e4\u0086\u0018\u0017+Q~\u00bd\u0082\u0089\u009e8+\u00ef\u00b6!0\u00f8\u00e3\u00e7T\u00c1\u0017\u00dd\u00e7\n^Zr\u00cf}s\u00acJ\u0096\u0006\u00b9uA\u00c3\u00ad\u009be\u008e\u009f\u00b8W\u00ea\u00e1\u00ad2h\u00bb:T\u00bd\u0005:}\u00a1V\u0080W\u00c1qR\u0015\u0001\u00be\u0011)\u00d1\u0099\u008a?M\u00f1\u0017{\u00a9, 5\u00f28\u0015:2#\u0089\u00ed\tn\u0090\u00f1\u00df\u00cc\u00a2^I\u0084h\u0083\u00e8\u00b1X\u00f6\u0094\\\u00cew\u0017Iw$\u00af\u00c3W,Q2[m\u0017~%\u00b9Yh\n\u0010qo\\\u00ffY@\u001d\u00a4\u0084W\u00ec\u00bb[\f\u008ac(\u00df\u00d8\u0014\u0086\u00c8\u00a5\u0001\u00f3pQIb\u00a0\u00d4I\u00d1\u001d\u00f2(A\u00b6\u00cc\u00dd\u00fe\u00a1|\u0010\u00b7Q\u00a9l\u00ca\t\\\u00d9\u001f\u00f6\u0097\u00db5\u0087{\u0084\u00d1\u00bcN,C\u0082\u00b3yh\u00c5\u00ee\u009cU\u008f\u008b\u0014\u0014\u001f\u008bw\u00c5D\n5\u00d2\u0004\u00b4\u00f1.\u00c4S\u0093\u0002k8\u00ab@\u0012\u00c4<\u0002\u0084Tv\u00dd\u00c3\u00a3\u00c2\u0096\u0084\u0092W\u00eb\u0080\u008c\u00bfv\u0099[,Z\u001fqI}E\r\u00b0\t\u0086\u00f0Z$y\u001e\u0084w\u00c5\u0010\u009c\u00c7\u00e3\u0007+\u0085\u0012t\u00eaG\u00b0Y\u00a03\u00a4\u009e\u008b\u0004bK\u008a\u00ab\u00af\u0019\u00830\u00f6\u00af*#\u00dc\u00d8\u00b4\u001a>\u00a6\u00dau\u0088m9d\u00d9c\u0099w \u00ae\u007fk\u0086V\u0083\u009d\u00a3\u00a6;\u008c\\\u00e1\u00a2\u00ba\u0087\u0001o\u00abqL:\u00f08?\f\u0083\u00f7\t9P\u00f8&\u0000\u0010\u0090\u00ea\u00b4\u00dc\u008f\u008b\u00d1\u00bf\u00f5\u0001W\u00145\u00b5,TG\u00e1\u0006\\tS\u00b0`Q\u00a8y\u0014\u0085\u0094\u0089@\u00e0\u0090\b\u001c\u00d4\u00d0\u0098\u00a5\u0086@\u00e0\u00f7\u00b8\u009e(\u009aH?{^\u00a6\u0085E\u00ff\u00c0pA\u0096\u00a19ZcC\u00fa\u00d4\u0086\u0087A\u00aa\u00e5\"\u00c8\u0003\u009f\n!\u00dc\u00ea\u0017\u00c9v{\u000f\u00fd=f\u00b0\u00aa\u00cf\u00be+~\u008f\u001e\u0010\u008b?\u009e\u00f1\u00b6\u0082\u00b0\u00cf\u00b9\u0012\u0005<\u001c\u00b6j\"i4\u0097\u00de\u000bu\u00f8>\u0001\u00e2K\u00c7\u0018\u00e0Y\u0081\"\u0097\u00e9=3a\u00e3\u00e3\u00df\u00bb\u00e2\u00fa\u0097\u009b\u00c1\u00be\u00d0\u00ef;\u00f3M7\u00b2\u0000$\u00de=\u00e8\u00ef\u009f\u0017h\u00f3G\u00b1\u0099\u00f1D\u00b5?E\u00c1\u00e0\u00c5\u00fa7{\u00ed\u0081\u008f\u0097\u00b6\u0003\u00b3D\u00cd\u00a1\u00b7\u0003\u00d4\u00cf\u008d\u00e4";
                     int var13 = "\u00fc\u00c5\u00c8x0\u00fd\u00cf;\u00e4\u0086\u0018\u0017+Q~\u00bd\u0082\u0089\u009e8+\u00ef\u00b6!0\u00f8\u00e3\u00e7T\u00c1\u0017\u00dd\u00e7\n^Zr\u00cf}s\u00acJ\u0096\u0006\u00b9uA\u00c3\u00ad\u009be\u008e\u009f\u00b8W\u00ea\u00e1\u00ad2h\u00bb:T\u00bd\u0005:}\u00a1V\u0080W\u00c1qR\u0015\u0001\u00be\u0011)\u00d1\u0099\u008a?M\u00f1\u0017{\u00a9, 5\u00f28\u0015:2#\u0089\u00ed\tn\u0090\u00f1\u00df\u00cc\u00a2^I\u0084h\u0083\u00e8\u00b1X\u00f6\u0094\\\u00cew\u0017Iw$\u00af\u00c3W,Q2[m\u0017~%\u00b9Yh\n\u0010qo\\\u00ffY@\u001d\u00a4\u0084W\u00ec\u00bb[\f\u008ac(\u00df\u00d8\u0014\u0086\u00c8\u00a5\u0001\u00f3pQIb\u00a0\u00d4I\u00d1\u001d\u00f2(A\u00b6\u00cc\u00dd\u00fe\u00a1|\u0010\u00b7Q\u00a9l\u00ca\t\\\u00d9\u001f\u00f6\u0097\u00db5\u0087{\u0084\u00d1\u00bcN,C\u0082\u00b3yh\u00c5\u00ee\u009cU\u008f\u008b\u0014\u0014\u001f\u008bw\u00c5D\n5\u00d2\u0004\u00b4\u00f1.\u00c4S\u0093\u0002k8\u00ab@\u0012\u00c4<\u0002\u0084Tv\u00dd\u00c3\u00a3\u00c2\u0096\u0084\u0092W\u00eb\u0080\u008c\u00bfv\u0099[,Z\u001fqI}E\r\u00b0\t\u0086\u00f0Z$y\u001e\u0084w\u00c5\u0010\u009c\u00c7\u00e3\u0007+\u0085\u0012t\u00eaG\u00b0Y\u00a03\u00a4\u009e\u008b\u0004bK\u008a\u00ab\u00af\u0019\u00830\u00f6\u00af*#\u00dc\u00d8\u00b4\u001a>\u00a6\u00dau\u0088m9d\u00d9c\u0099w \u00ae\u007fk\u0086V\u0083\u009d\u00a3\u00a6;\u008c\\\u00e1\u00a2\u00ba\u0087\u0001o\u00abqL:\u00f08?\f\u0083\u00f7\t9P\u00f8&\u0000\u0010\u0090\u00ea\u00b4\u00dc\u008f\u008b\u00d1\u00bf\u00f5\u0001W\u00145\u00b5,TG\u00e1\u0006\\tS\u00b0`Q\u00a8y\u0014\u0085\u0094\u0089@\u00e0\u0090\b\u001c\u00d4\u00d0\u0098\u00a5\u0086@\u00e0\u00f7\u00b8\u009e(\u009aH?{^\u00a6\u0085E\u00ff\u00c0pA\u0096\u00a19ZcC\u00fa\u00d4\u0086\u0087A\u00aa\u00e5\"\u00c8\u0003\u009f\n!\u00dc\u00ea\u0017\u00c9v{\u000f\u00fd=f\u00b0\u00aa\u00cf\u00be+~\u008f\u001e\u0010\u008b?\u009e\u00f1\u00b6\u0082\u00b0\u00cf\u00b9\u0012\u0005<\u001c\u00b6j\"i4\u0097\u00de\u000bu\u00f8>\u0001\u00e2K\u00c7\u0018\u00e0Y\u0081\"\u0097\u00e9=3a\u00e3\u00e3\u00df\u00bb\u00e2\u00fa\u0097\u009b\u00c1\u00be\u00d0\u00ef;\u00f3M7\u00b2\u0000$\u00de=\u00e8\u00ef\u009f\u0017h\u00f3G\u00b1\u0099\u00f1D\u00b5?E\u00c1\u00e0\u00c5\u00fa7{\u00ed\u0081\u008f\u0097\u00b6\u0003\u00b3D\u00cd\u00a1\u00b7\u0003\u00d4\u00cf\u008d\u00e4"
                        .length();
                     int var10 = 0;

                     label62:
                     while (true) {
                        int var39 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var39, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var30 = var14;
                        int var40 = var11++;
                        long var54 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var64 = -1;

                        while (true) {
                           long var75 = var54 ^ var8;
                           switch (var64) {
                              case 0:
                                 var30[var40] = var75;
                                 if (var10 >= var13) {
                                    e = var14;
                                    f = new Integer[71];
                                    protectionSeed = -343598;
                                    long var0 = 8179031968171635272L;
                                    long[] var6 = new long[10];
                                    int var3 = 0;
                                    String var4 = "\u0011G\u0019\u00efw\u000e\u0000\u00caw\u0085v4\u0081\u00b3\u0098\u00dexm\u00c0\u0011\u000et\u00f2\u00a1<\u00ef/P\u000fG`\u007fx\u001b$\b\u00a1\u00dc\u00fc-\u0014U\u0088_\u0093\u0090<\u00e4a\u00ec+\u00a9\u000b\u00b1)\u0006\u0005<O\u00d8\u001c\n\u001a_";
                                    int var5 = "\u0011G\u0019\u00efw\u000e\u0000\u00caw\u0085v4\u0081\u00b3\u0098\u00dexm\u00c0\u0011\u000et\u00f2\u00a1<\u00ef/P\u000fG`\u007fx\u001b$\b\u00a1\u00dc\u00fc-\u0014U\u0088_\u0093\u0090<\u00e4a\u00ec+\u00a9\u000b\u00b1)\u0006\u0005<O\u00d8\u001c\n\u001a_"
                                       .length();
                                    int var2 = 0;

                                    label52:
                                    while (true) {
                                       int var42 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var42, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var31 = var6;
                                       int var43 = var3++;
                                       long var56 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var66 = -1;

                                       while (true) {
                                          var75 = var56 ^ var0;
                                          switch (var66) {
                                             case 0:
                                                var31[var43] = var75;
                                                if (var2 >= var5) {
                                                   g = var6;
                                                   h = new Long[10];
                                                   long var23 = 2084567749055004534L;
                                                   protectionSeed = 894328385;
                                                   var10000 = -16432;
                                                   m$$G99D8TcWMeFLZ8hJBvEN75YEPuvlzxK4wuMbtNLbjjnsWvrJiYVRh914dZM7Orv4CGz9URKd69wSLgLjEdZ03RW5byLZM2em1 = 65536;
                                                   short var45 = -31872;
                                                   m$$QXcSbpOJsf6tiah3e2f9kJHEGBMjU5RUdX6qSSaVU1VQcRN5aupdQ8k84RV8RqQ9ZkQrLzpRElWTCQtEAPk6dmtwqwU8SknkW = 48250;
                                                   m$$01kiPfvoG7wrZ0qSCVgttQA3EK8JGOsquTpJHiNf6kv7efvhzaITvEmCFzLuxhjT4aJ6nB3iN2art823iMnodsxkfsrVJZMwU = "auth.mioclient.me";
                                                   break recoveredInitializationExit;
                                                }
                                                break;
                                             default:
                                                var31[var43] = var75;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var4 = "og\u00d5j\u00abM>^r\u008b\u0085\u00e9\u007fS\t\u00c5";
                                                var5 = "og\u00d5j\u00abM>^r\u008b\u0085\u00e9\u007fS\t\u00c5".length();
                                                var2 = 0;
                                          }

                                          int var44 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var44, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var31 = var6;
                                          var43 = var3++;
                                          var56 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var66 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var30[var40] = var75;
                                 if (var10 < var13) {
                                    continue label62;
                                 }

                                 var12 = "\u00c6\u0000\u00da\u00f25\u0013\u00a3\u00df9\u0017\u00a9\u00b4\u0097\\\u008b\u00f1";
                                 var13 = "\u00c6\u0000\u00da\u00f25\u0013\u00a3\u00df9\u0017\u00a9\u00b4\u0097\\\u008b\u00f1".length();
                                 var10 = 0;
                           }

                           int var41 = var10;
                           var10 += 8;
                           var15 = var12.substring(var41, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var30 = var14;
                           var40 = var11++;
                           var54 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var64 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var28);
                  break;
               default:
                  var21[var19++] = var63;
                  if ((var28 += var17) < var20) {
                     var17 = var18.charAt(var28);
                     continue label88;
                  }

                  var18 = "\u0000\u00c0\u0099_\u00cej\u0007\u0091k\u0000\f\u000f\u00ec\u00cf";
                  var20 = "\u0000\u00c0\u0099_\u00cej\u0007\u0091k\u0000\f\u000f\u00ec\u00cf".length();
                  var17 = 6;
                  var28 = -1;
            }

            var10000 = 31;
            var10001 = var18.substring(++var28, var28 + var17);
            var10002 = 0;
         }
      }
   
}
}

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      i[0] = "\u007f\u0017yCGfq\u001e>K@}<\u001fs\niz%K\u0011TvMa oYXgZC'\u0018fpt\u000b.\u0019]Jz<#\u0019\u001cJc\u0000\u0002jKP{*1\u0017{=T\u0005\u0010bzf]\u0001\u001elKs}\u001e9TC\u007f\u007fJ=\u0017J]g\u0011>\u001a\\hg\u001bcYobj b\u0016yM_1dGHEe3\u0018aI";
      i[1] = int.class;
      j[1] = "java/lang/Integer";
      i[2] = boolean.class;
      j[2] = "java/lang/Boolean";
      i[3] = "+\u0012\\V s6\u0004\\[-f,\u0013\u0017TkD*\u001c\u001cV k";
      i[4] = "N>>\u0018 xE1/WAvN:+\r";
      i[5] = "\fB_i\bB\u0011T_d\u0005W\u000bC\u0014kCu\rL\u001fi\bZ#X\u0005r\u001fS";
      i[6] = void.class;
      j[6] = "java/lang/Void";
      i[7] = "z\u0018*[IKd\u00100\u0014\u0004Q~\u001a)H\u0015[~\rry\bS`\u00159N\u0006\\|\u001c\u001aO\u0013Kb\u001c";
      i[8] = "\u001d\u0000\u001fQ't\u0013\tXY o^\b\u0015\u0018wa>P\u0007l\u0006j;\u0017@W\u0006(\u00125\u0000q\u0016n1\u0004\u007fy{P\u0006\u001fyH\u000f|B5fDx#E\u001fsO\fl4\u0006kF\u0001U\u001e\u0012ki\u001ap\u0002.P\u000b-K\u0005\u0011Vs\u0001h\u0011-{\u0005+OB-{Y\u001fA#WCIy-9!\u0005e\rB#2hM\t";
      i[9] = "]jox*\u000f@|ot \u0014@v5d.\u000b\u001aG.y;\b@w f";
      i[10] = "\u0013j\u00035Hb\u0018e\u0012z%b\u0018x\u0006";
      i[11] = "\u0016,\u001cw\b+\u000b:\u001c{\u00020\u000b0Fk\f/Q\u0002Pj\u0019-\u001e F[\u00020\u000b0Fk\f/";
      i[12] = "\u0018(V\u001b)w\u0005>V\u0016$b\u001f)\u001d\u0019bF\u0007\"\u0016\u0001\u0000l\u001e7?\u0007#v\u0001";
      i[13] = "Z?QDS\u001bG)QI^\u000e]>\u001aF\u0018,[1\u0011DS\u0003{1\u0011NZ\nA";
      i[14] = "\f?\u000bi>:\u00070\u001a&C/\u0015*\u0018e";
      i[15] = long.class;
      j[15] = "java/lang/Long";
      i[16] = "c\u0019@<k&m\u0010\u00074l= \u0011JuC\u0019=M,\u0017j+\\D \u00142*`+\u00179lz{E\u001a\u001dU*B\u0010\f\u0003f%;\u0014%gx\u0007`\u0010\n)6\u001dM\u0013\f#7\u007fE\u0013\u00165l\"F1 \u0003l<6I\u001f6H|m7Y\u00017y\u007f/Y\u001bA96=\u0001\u0010P:V\b\u0003\u0012g}9\u0010V\u0007Z";
      i[17] = "O\b:t!\u0012C\u0000;?h\u001a_\b9t\f\u000eC\t\u00126#\u0010I\t#";
      i[18] = "ex\u0018_PUnw\t\u0010-M}p\u0000Y";
      i[19] = "\u001cb\u001f\u0003;t\u0002j\u0005L\\u\u0013q\b\u0016zs";
      i[20] = "ew\u001b<-\u0010i\u007f\u001awd\u0018uw\u0018<\u0000\fiv9p \u001ael";
      i[21] = "|4[\u0001-sp<ZJd{l4X\u0001\u0000op5w]8}f";
      i[22] = ")KX1\u001f77CB~b'7";
      i[23] = "`\u0004S=t~n\r\u00145se#\fYt[{z\t\u0014!)RJ0)$zB_\u00111\u001d(Db/\u001e\u001bh(u(\u0016(+c^&K\u001d\\Ae\u0002\u0012\u0018LBE\n(\u001eNCx\u000b\f!HIlR\u0018\"_Ct'\u0015>e|c7*\u0003Yi>W1\u001dYgz7\u001ah(\u007fU '(DeI9\f\u0002V5`EY\u0004UHn;H>I\u007fd\t\u00161uxx'$\u0001pU\u007f5\u001bdxd?%>\u0001iUc\u0011\u001c jPN\u00060!.xy\u0014'`h z\u0002'iJ|@\"$\u001a-ByV\b9Jsh..)LI\\3\u0010\u001e~zW\u00120?Le^\u0007\u000b#*&C#\u0014\u001d";
      i[24] = "\u001e\u0007<{?.,$2rx&+?\u007fs5g\u0003!&vx2q\b\u0016OE7\"\u0018\u0003n]\u000ep\u001e>Pr\b0r)Wz;s9\u0002Y'\u000e\u0004\u001b9}~\u000b\u0014\u0018\u0019uD\r\u0016\u0019$t`2\u0010\u00130-t1\u0007\u0019(Xy-=&?HF\u0010\u00013b(]\u000e\u0001=&Hv{p%\t_K;\u001c?\u0015F`\u0011\u000eo<:5\u0017\r\u00122D$-\u0011%8vz\"-\"$XH\u0012(\u000f#Jww >cZR\u00121\u000f?np32\n\u0012y\\2v\"%kKs0z&}Kz\u0012&\u001c]H\tu\u0018%)d*\u0012)4QB:\u0014\u0013\u0000L|\r& \u000bm\\,\u0014?\u0002xg0r|\u001f\\x\u000e~";
      i[25] = "\u0006AN\u0013)[\u0018IT\\JO\u001c";
      i[26] = "\r}\u0015!u-\r}\u0002}y\"\u00176\u0002cy7\u0010GS6.t";
      i[27] = "V\u000fVi\u0011\u0002]\u0000G&v\u0000H\u000bGmM";
      i[28] = "\u00107tC@r\u000e?n\f\br\u00145vK\u0001iT\u0005wR\u001ek\u00133p";
      i[29] = "R\u001fS6LXL\u0017Iy\u0001BV\u001dP%\u0010HV\n\u000b\u0012\u001aH[\u000bQ8\u0010";
      i[30] = "d(|Xe_d(k\u0004iP~ck\u001aiEy\u0012:C>\u0007";
      i[31] = "%TW\u0007o#%T@[c,?\u001f@Ec98n\u0016\u001b7z";
      i[32] = "\u000ejqwei\u0000c6\u007fbrMb{>T0\nx.M[^\r<<V=\\2='qV5:GmL8_4?\u001bjDI\u000f;5t{Q$])hjP\u000fG*RZDZAksZs!YoPC2\u000fh.]c49|l|tIQ|lota\u001a;\u0013k`N\u0011@4MJnRa\u0013~A";
      i[33] = "{J\u0014IN{{J\u0003\u0015Bta\u0001\u0003\u000bBafpWS\u0015+";
      i[34] = "\frS\u001d6R\u0002{\u0014\u00151IOzYT\u0007\u000b\b`\f'\be\u000f$\u001e<ng0%\u0005\u001b\u0005\u000e8_O&kd6'9\u0000\u0017r\r#\u0017\u001e(j&E\u000b\u00029k\r_\b8\t\u007fXYI\u0019\tH#AM:\u0010\t\rp\f70\u000f;dN\u0016'rSdN\u0005'Z\u0018#1\u00013u\u0013X\u0016'\u0019UPy1\u0014\u0012\u0019\f3Y$\u0017d\u0002MH\u001e\u000bS\b\u007f\u0016\u00117T\u0014Q$!2y\u0013C\u001bD:HSS>!+y\u000fg\u001c\u0000(|\"p0\u0001lT\u0015b'@*\f\u0016t'I\bP,T$:on\u0015 \b\u0019\b_\u0004X.\t\u000ee0E\u0010><V;d0\u001f\u000eI2q\u000b\u0003h\n/U\u0014=";
      i[35] = "\u0000\u000e?\u001fd:\u001e\u0006%P,:\u0004\f=\u0017%!D,&\u00109:\u0007\n;";
      i[36] = "q'\b\t4~q'\u001fU8qkl\u001fK8dl\u001dO\u0016i";
      i[37] = "OO\r\u0019a1OO\u001aEm>U\u0004\u001a[m+RuJ\u0005<";
      i[38] = "\u001f.\u0002]\u0005w\u0011'EU\u0002l\\&\b\u0014)[\u0005\u000eI\\'.=&i\u0003\u0000_\u001d/}V\" D\fH[\u0015I\u0000|[DYv\u00108Df%]<-Jw.W0|YZ.W*\u000fKZ\rK\u0001*xw-O7<E\b!Q#)Gq&/@,DfZA\u0006\u001bf\\\u000b~F\u001e\u001b} }&ri}-";
      i[39] = "x7G\u0003YRx7P_U]b|PAUHe\r\u0001\u001e\u0007\u0003";
      i[40] = "^m0KinW+=KVmVx2\u0017";
      i[41] = "\n\u0006\u0012v*]\u0004\u000fU~-FI\u000e\u0018?\nD%\u0004\u0004Q;u\u0012/rWtb+\fhT,p\u0006\u0011WQ5\u0005\u0005+\u0004Z\fw\u001f*l}\u0014\u007f_,\n}\u0004\n0\u0012dQsB!7ia*hP\b^n\u0016\u0000\n!HW\u0016}\u0014SWo\u0004k*QWP$S>\u000eQO\u0012a\b/\u0005V!F\tU^#\u000e";
      i[42] = "^ B~EWU/S19NZ/U}\u0007^";
      i[43] = "Z\u0012k{sm[\u0004w \u001f5M\u0005ovs\u0007\u0019A5/'P]\u001awk\u007f\"OBh\u0011";
      i[44] = "\u0018)s*g\u0014\u001322=\u001c\u0016T(9?z\u0001u3&?Y\u001cM6\")\u001c\u0014Xj~=s\u000fJ\"rR";
      i[45] = "vD>\u001e\u001c\u0014&\u0018#\u0018|\nwS?'GUbG,H\u0018\u0006pQC";
      i[46] = "uF.Q57'EoB[$wFkC\u001c4\u001e\u0019/V?5qF|D)ZuF.Q57'EoB[";
      i[47] = "g$\r\u0004plfb\u0014\u0006@v&P\u0007\u0007!i0\u0019VC>z u\f\u0019xt]";
      i[48] = "s5/\u0011.\u0018097\u0015N(N=\u000f\u007f/\u0011e&ctsCt\u0005\u0001jq#S\":U+B7\u00059\\?BS\u0005dN\u0007!{\u001b\u000e\u00131#C\b7E3\u001eH{4\u0012\u0000\u0017D\"\u0011T\u0002\u0000S*\u0003r\u0016\u0001U\u0015od\n\u001fJz<T<\u00146\u00069s\u001e<d|\u000fu\u000e\u0011@\u0002.\u0017\u000e\nj\t\u001e.'\u000b2x1A<\u0019zt^S-\u0002p%,Au\u001d\n";
      i[49] = ":X/\f\u001f#~Xp\u0015'.aV,\u0012J!\u0001\u0005w\u0015Xuz\u00041\fZE";
      i[50] = "0=^4#\u00034o\u001b<R\u00122.g77\u0010_9Ef-\u00132kF'>}";
      i[51] = "\u000fq&\u007f\u0007zS1?l~;R&8J\u0015,_3\"\u0003\u0019,Sq5y\u001c6\u000e*^>D?N2cb\u0004&]K";
      i[52] = "%:\u001ePe+$,\u0002\u000b\ts2-\u001a]eAfi@\u00045\u0016\"2\u0002@id0j\u001d:";
      i[53] = "q,%e48'nzZ!nf4\t&\b\u001esh\u0006\u001fy.t\u000b\f !3\u0014\u0002\f\u001a$\"8\u0000\u001af;};c{a\r)13{ \u0006\u001b;\u0003|1'\u0012\u0000\u0012+\u0005'\u00073\"\u0003c<?\u0018\u0003\u0016\u0014(}8+-\u0018<$\b\u000f)\u0017\u001f|z,(\n\u007f\u000e;b<+> \u0007\n\u0017 \u0000(\u0017 G'':0255\u007f%Jny`}}*jyktB";
      i[54] = " k#_c\u00114fb\u000e[E\"jR\\bT*i=\u00031F<\u0006h_%A3j2\u0005cON";
      i[55] = "<~x\u0011A/=8a\u0013q8g8r\t\u00172k(enJ3c;!\b\u000e3<\"\u0019";
      i[56] = "!Pt=Z>7\u0019w%'/%\u001bL<Cw3\u000e!n@6 `voY\"1\f,5\u001f,L";
      i[57] = "_$QqcL\u000f}\fw\u0005I^+nsa\u0018M)\u0003!bY^GR&?\u0019\r'V&4\u00102";
      i[58] = "_[ #7cZ\u0005bbE|RF\u0010i|k[U\u007f6/yM:+k=wPUt8/a?";
      i[59] = "\b\u0012\u0010z>\u0017\u001e[\u0013bC\t\b^ak\u0001\u001d\u0002Daj9\u000f\u0014\"Ct{\u0019\u000bO\u0011w:\neOK/*\u0000\t\u001f\u0012r,f";
      i[60] = "Pcg\\,XT1\"T]C\u0013 '\u000b9asI_N!}\u000f6yi\u001aeBOBJ\u001ayQ5QY\u001bm@S#X\fOYQV}4B\u000fHRm-\u001b\u00047~y6V\u000fAeD\u0013V\u007fTc_\u0004\u001c\u007fKG\u000f'E[oxHax\u0006if\fd\u0016dgyI\u0016M^|\"\r\u001eTgeb6<^Sb)\u00068\u0017Yg\u0018";
      i[61] = "UL.;D\r\u0017F{24QA\u000b'3Xc\u0015Ixj4_HO8:Y\rK\u000e+T";
      i[62] = "xV\u007f\u0016g\u001c(\nb\u0010\u0007\u0004}JDBw\u0018\u0014\u000b:Qj\u0019xQ`\u0017dd";
      i[63] = "f#\u000b\u0003u(1c\b\r\u0016>83\u000e\u0014{1Xd\u0019N,/f7\u000b\n&UheS\f)+&`\t\u000e\u0016";
      i[64] = "B;\u000e6\u0010rC-\u0012m|*U,\n;\u0010\u0018\u0001hPbGOE3\u0012&\u001c=Wk\r\\";
      i[65] = "<SrW6e=\u0015kU\u0006a|\u000foEOxj wU}~\u0006U*Pbqi\nyBt\u001e=\tvP>xy\t)I\u0006";
      i[66] = "E\u007fTJ,w\u0012?WDOj\u0012`[_\"p{7P]#0\ndT@3\nK9\fEpt\u0005<VGO";
      i[67] = "\nY\b2\u0011<\u0001\u0015\u0019.u4\u000b\u001f\u0011.u2\u0015]\t:\u0018`\u0016\u001c\u001aTIgK\\I4Mg@Uv";
      i[68] = "SP6\b\b\u0012\u0004\u00105\u0006k\u0004\nO3\u0014\u0000\u0013mB1A\u0014\u0001\u0000\u00102\u0000\u0007o\u0010J-\u0003\u000b\u001d\u0002\u00122yP\b\bQm\u001f\u0014\bWHU";
      i[69] = "{05\u0013\u001eN-rj,\u000b\u0018l\u00120v\u0017w\n3%}#X9,\u0013\u00113h{\u0014=k+f/?9L-~{\"jG\rF*-\u0012cU\u007f0\u0007=F5E'!\u0015W\"R\u0001\r+@\u0017yx \u000f\u0016\rL\u000b+\rw6U\t\u00012V\u0012y%\u0011+K\u001fY2\u001f\u0006iV[*\u001c*\u0012<Z\u00025WQ\rL:.%CUS@ri\u0016W\u000b vi\u001d^4";
      i[70] = "z4\u001a\u0015Yv$6\u001bP%,sv\u0000KI\u001e\"1\\\u0013\u001dIunXSK$'m\u0019@%-g1^WOy#2\\,";
      i[71] = "J*=V\nA\u001chbi\u001f\u0017]\u0014\u0014\u0006\"f#\u001e\u0011(B\nL\r \"'T;\u0006\"VB\n*\u0019?\u0010Kt\u001c73-GB3o-\u0007?V\u0001>!)?}\u001b,\u000eY+@\u001d;;Y8C\u0017\u0010\u001a\f(Z\u0010\u001e-U\u001eJ\u000f\u001b\"XFVJ\u001de&B`\no\u0019#>U\b?\u00145=\u0003:._\u0014\u0019C\u000b4-\u0006A\\qhaSC\u0004\u0011laXJ;";
      i[72] = "&Si7Cz5^d?$~7e2aK{!UU4\u001ca!D9nF'/9";
      i[73] = "d`+vbhnd?9_j3+\u001c\u000b\u000edM:&\u00179n\u007fd)+>rQV\u0019.\u0013uCi|&\"5SL\u00197\u0013ign84\u0016DpB9p>sbUx6fptUq\u0014:JTV\u0002s\u0004s z!\u00145bX\\1\u0012\u000fVEb\u0006 <]dB'\u0012#Tqy;t`IUf\u0005K#e!c8ufdab@6<weg2$dh\u001f;~qf0\u007f?~zo\u000f";
      i[74] = "d7f7EJ64'$+Jv.7,Pf`592Flf(3H@C7,0%\u0012@v?^r\u0013Yb.2(I\u001flS";
      i[75] = "-R:];-;\u001b9EF5,\u000e\u0002\\\"d?\fo\u000e!%,bi\f'#-\u0002p\f,g@^<\r\u007fc Z<\u0006v\\";
      i[76] = "^Gj\u0001{\u0000RRg\u001b\t\u000b\u0017\u0005\n\u000eQ\u0007vg\u001a?6\nUM\u0000\u0005K\u0003WPk\u0000L(}u*\u0018K\u0000~J9?lS^j<G6Q\u007fo\u0016AS_t\u0018\u001f'S(f\u0014*\u0013PWxt%\u0011ERaU\u0018!E\u001f[q$>0\u0004avc5J\u0015pOd\u0001`\u001e[J1\fn'}K ~t\rCS:\ffU\\)'\u001dq\u0014[[5Enn]B'\u0002e\b\u0003\u0011?\u001c\t";
      i[77] = "\u000f\u0003C\u0017*>\u0003\u0016N\rX5FA/(\t;8P\u00154>1\n\u000e\u001a\b9-$<*\r\u0014*6\u0003O\u0005%j&&*\u0014\u00146\u0012\u0004\u000b\u0017\u0011\u001b\u0005(\nS9,\u0017?K\u0015a/\u0001?B7=\u0015!<1P\u0003,U\u0010\u001272=-6\u00021\b\t0\b5\u0003;\u0002\u0011(\u00141$\u000b\u0004\u0013\bWg\u0016 \f6h<n\u0010T\u000fWbl\u0011\u0011s\u000e3-\u0016\u0001\u0015P`5\bm\u0014Ta:TW\u000b\u0015$=jQMRao\nUMYhP";
      i[78] = "\r\u0001o{ZT\u000bL=n=S\u001f\u0012o}BSBl\u0010KRNqO\u000e/amt]e |\t\tp\u001a@Ql\np2O\u007fYaG\u001e/OiuC\u001anpjKr9qpxP\\ej\u0004IOTkiCiNql\u007fatwO\u0004TB{B\u0004+MGFUl>p\u0005fb^\u000b`|\u000b~qi\u0011\u0006\u000fKZ;~Y\\YLT-\u0003\f\n\u00014)\u0003\u0007\u0003>";
      i[79] = "\u001dGo{4\u0002A\u0007vhM^[1pa ?\u001aEij0S@\u001f/dM";
      i[80] = "J\u0000a\u0006c~\u000e\u0000>\u001f[c\u0000\u0001o~`\u007f\u0014\u001f<\u0018$\u007fK\u0006\u0004";
      i[81] = "/hqI3Fv$\"@RZ ',])MM$\"_(@?6z@R].!;G Ov>A";
      i[82] = "\u0015Na\u0004B{I\u000ex\u0017;=U\fa\u001cJ\u000fS\u0005\u007f\u0013;$X\u0011&\u0006Y<\u0014\u001aaxXy\u0019\u0014zET(\u0011\u0004\u0019E\u0001>T\r$\u0019A'Gt";
      i[83] = "*p\u0006J?!3p\r\u000eR.,7.N\u0010:&- _0,*7gXby+6\u0016N+z3K";
      i[84] = "g\u0019* \bd>Uy)ixhVw4\u0012oOYf#\u0012\u0002xKb4\tpj\u0013}N\u0014a}Rz<\u00069b(";
      i[85] = "<\u0019&2?>j[y\r*h+\u0017\u001dS\f+9\"\u0000t2;b\u001c\u001aJ\n\u000en\u0018\u0006u?>B\u0019\u000eH3y`&\u001dk\b\u0007e\u001f\u001ah4%}^\nP,{;\u0016)A,%?\u0005\u0000]\u001d\u001e6<{|\u000b8< \u000b\u007f\u0002yf*\u0006f\u001f97\u0019\u0014s\u001d\bC \u000e7%zJ\u0000:K\u0014*eXDp,<}\u00076bt#\u0007]|s\"9k\u0007&5,D";
      i[86] = "T1$;\b|M1/\u007fesRv\f?>`Ek#+ew[2:*\b%Xs)D";
      i[87] = "\u0011,q\u0019\u0003\u007fR*%\nsa\u0004:|\u000f\u001fSP{ Xs}R/s\u0018J?Xzzh";
      i[88] = "F@\u001b3KxB\u0012^;:x@K\u00194A\u0006FP\u00164HbT]X4:";
      i[89] = "i=^}=a}0\u001f,\u0005={=U,y;}PC\"xeg(\u0013~ec\u0007";
      i[90] = "\u001f\u00176\u0011\u000fyCW/\u0002v/EH6\t\u001b8OA\u0000\u0010\n9X@NVO<FB!\t\u001c.P-sW\u000e8[\u0010/\u0017\u0017+\"";
      i[91] = "5%I_!`beJQBrq;WVB-lcKL#t37\u0011.r\"0\"\u0015P<'j *";
      i[92] = "-\u0001<20C}Xa4VN<\u000fy2*H:bo<+\u0016 \u001a?`6\u0010@";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ignore";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "irc.json";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "crash";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "mute \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "unmute";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "players";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "asd";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "\u0001You are not connected to the chat server";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "Lost connection to the chat server. Retrying in 10 seconds";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "\u0001\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "auth.mioclient.me";
   }
}
