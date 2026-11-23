package me.mioclient;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.command.IBaritoneChatControl;
import baritone.api.event.events.ChatEvent;
import baritone.api.event.events.TabCompleteEvent;
import baritone.api.event.listener.IEventBus;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class BaritoneComponent extends MioType0758 {
   private static final String m$$XK9f9BdtH4CmzWSxTSkhOIbDJ88vvKlHLCKcXuINVUUe9lREvqAx4GYzxAhjuGOtBKkhsCIWqIaigXvs81MeZsYRSvRoG2a0i = "#";
   private static int protectionSeed = 1475340960;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] k;
   private static final String[] l;

   public BaritoneComponent() {
      super(recoveredText$0());
      String[] var2 = new String[]{"b"};
      BaritoneComponent var1 = this;
      var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
   }

   @Override
    public void exec(com.mojang.brigadier.builder.LiteralArgumentBuilder literalArgumentBuilder) {
        com.mojang.brigadier.arguments.StringArgumentType stringArgumentType = com.mojang.brigadier.arguments.StringArgumentType.greedyString();
        String string = BaritoneComponent.recoveredText$1();
        com.mojang.brigadier.suggestion.SuggestionProvider suggestionProvider = (commandContext, suggestionsBuilder) -> {
            com.mojang.brigadier.suggestion.Suggestions suggestions;
            String string2;
            baritone.api.IBaritoneProvider iBaritoneProvider = baritone.api.BaritoneAPI.getProvider();
            baritone.api.IBaritone iBaritone = iBaritoneProvider.getPrimaryBaritone();
            String string3 = "#";
            try {
                com.mojang.brigadier.suggestion.SuggestionsBuilder suggestionsBuilder2 = suggestionsBuilder;
                string3 = new me.mioclient.MioType1511().m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Object)suggestionsBuilder2.getRemaining()).m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Object)string3).m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BaritoneComponent.recoveredText$5());
            }
            catch (Exception exception) {
                // empty catch block
            }
            baritone.api.event.events.TabCompleteEvent tabCompleteEvent = new baritone.api.event.events.TabCompleteEvent(string3);
            int n = 1864894576;
            Runnable runnable = () -> {
                baritone.api.IBaritone iBaritone2 = iBaritone;
                baritone.api.event.events.TabCompleteEvent tabCompleteEvent2 = tabCompleteEvent;
                baritone.api.event.listener.IEventBus iEventBus = iBaritone2.getGameEventHandler();
                ((baritone.api.event.listener.IGameEventListener)iEventBus).onPreTabComplete(tabCompleteEvent2);
            };
            BaritoneComponent baritoneComponent = this;
            baritoneComponent.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(runnable, n);
            if (tabCompleteEvent.completions == null || tabCompleteEvent.completions.length == 0) {
                com.mojang.brigadier.suggestion.SuggestionsBuilder suggestionsBuilder3 = suggestionsBuilder;
                return suggestionsBuilder3.buildFuture();
            }
            com.mojang.brigadier.context.CommandContext<?> commandContext2 = commandContext;
            String string4 = string2 = commandContext2.getInput();
            com.mojang.brigadier.suggestion.SuggestionsBuilder suggestionsBuilder4 = suggestionsBuilder;
            com.mojang.brigadier.suggestion.SuggestionsBuilder suggestionsBuilder5 = suggestionsBuilder;
            String string5 = suggestionsBuilder5.getRemaining();
            int n2 = suggestionsBuilder4.getStart() + string5.length();
            int n3 = string4.length();
            int n4 = Math.min(n3, n2);
            int n5 = 0;
            String string6 = string2;
            String string7 = string6.substring(n5, n4);
            String string8 = " ";
            String string9 = string7;
            String string10 = string7;
            int n6 = string10.length();
            int n7 = string9.lastIndexOf(string8) + 1;
            com.mojang.brigadier.context.StringRange stringRange = com.mojang.brigadier.context.StringRange.between(n7, n6);
            String[] stringArray = tabCompleteEvent.completions;
            java.util.function.Function<String, com.mojang.brigadier.suggestion.Suggestion> lambdaLocal34 = recoveredLambda6221_string -> {
                String recoveredLambda6221_string2;
                String recoveredLambda6221_string3 = recoveredLambda6221_string;
                String recoveredLambda6221_string4 = "#";
                if (recoveredLambda6221_string3.startsWith(recoveredLambda6221_string4)) {
                    int recoveredLambda6221_n = 1;
                    String recoveredLambda6221_string5 = recoveredLambda6221_string;
                    recoveredLambda6221_string2 = recoveredLambda6221_string5.substring(recoveredLambda6221_n);
                } else {
                    recoveredLambda6221_string2 = recoveredLambda6221_string;
                }
                return new com.mojang.brigadier.suggestion.Suggestion(stringRange, recoveredLambda6221_string2);
            };
            java.util.stream.Stream stream = java.util.stream.Stream.of((Object[])stringArray);
            java.util.stream.Collector<com.mojang.brigadier.suggestion.Suggestion, ?, java.util.List<com.mojang.brigadier.suggestion.Suggestion>> collector = java.util.stream.Collectors.toList();
            java.util.stream.Stream<com.mojang.brigadier.suggestion.Suggestion> stream2 = stream.map(lambdaLocal34);
            java.util.List<com.mojang.brigadier.suggestion.Suggestion> list = stream2.collect(collector);
            com.mojang.brigadier.suggestion.Suggestions suggestions2 = suggestions = new com.mojang.brigadier.suggestion.Suggestions(stringRange, list);
            return java.util.concurrent.CompletableFuture.completedFuture(suggestions2);
        };
        com.mojang.brigadier.builder.RequiredArgumentBuilder requiredArgumentBuilder = me.mioclient.MioType0758.argument(string, stringArgumentType);
        com.mojang.brigadier.Command command = commandContext -> {
            String recoveredLambda7599_string;
            baritone.api.IBaritoneProvider iBaritoneProvider = baritone.api.BaritoneAPI.getProvider();
            baritone.api.IBaritone iBaritone = iBaritoneProvider.getPrimaryBaritone();
            Class<String> clazz = String.class;
            String string2 = BaritoneComponent.recoveredText$1();
            com.mojang.brigadier.context.CommandContext<?> commandContext2 = commandContext;
            String string3 = recoveredLambda7599_string = commandContext2.getArgument(string2, clazz);
            String string4 = BaritoneComponent.recoveredText$2();
            if (string4.equalsIgnoreCase(string3)) {
                net.minecraft.util.hit.BlockHitResult blockHitResult;
                net.minecraft.util.hit.BlockHitResult blockHitResult2;
                Object object = BaritoneComponent.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget;
                if (object instanceof net.minecraft.util.hit.BlockHitResult && (blockHitResult2 = (blockHitResult = (net.minecraft.util.hit.BlockHitResult)object)).getType() != net.minecraft.util.hit.HitResult.Type.MISS) {
                    int n;
                    net.minecraft.util.hit.BlockHitResult blockHitResult3 = blockHitResult;
                    object = blockHitResult3.getBlockPos();
                    Object object2 = object;
                    if (!me.mioclient.MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN((net.minecraft.util.math.BlockPos)object2, n = -1492826137)) {
                        Object object3 = object;
                        int n2 = -1492826137;
                        net.minecraft.util.math.BlockPos blockPos = ((net.minecraft.util.math.BlockPos)object3).up();
                        if (me.mioclient.MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(blockPos, n2)) {
                            Object object4 = object;
                            object = ((net.minecraft.util.math.BlockPos)object4).up();
                        }
                    }
                    Object object5 = object;
                    me.mioclient.MioContract0829 mioContract0829 = me.mioclient.MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
                    mioContract0829.m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG((net.minecraft.util.math.BlockPos)object5);
                } else {
                    net.minecraft.client.render.GameRenderer gameRenderer = BaritoneComponent.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
                    net.minecraft.client.render.Camera camera = gameRenderer.getCamera();
                    net.minecraft.util.math.BlockPos blockPos = camera.getBlockPos();
                    me.mioclient.MioContract0829 mioContract0829 = me.mioclient.MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
                    mioContract0829.m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(blockPos);
                }
                return 1;
            }
            String string5 = recoveredLambda7599_string;
            String string6 = BaritoneComponent.recoveredText$3();
            if (string6.equalsIgnoreCase(string5)) {
                BaritoneComponent baritoneComponent = this;
                int n = -240319614;
                net.minecraft.util.math.BlockPos blockPos = baritoneComponent.m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7(n);
                if (blockPos != null) {
                    net.minecraft.util.math.BlockPos blockPos2 = blockPos;
                    me.mioclient.MioContract0829 mioContract0829 = me.mioclient.MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
                    mioContract0829.m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(blockPos2);
                    return 1;
                }
            } else {
                int n;
                BaritoneComponent baritoneComponent;
                net.minecraft.util.math.BlockPos blockPos;
                String string7 = recoveredLambda7599_string;
                String string8 = BaritoneComponent.recoveredText$4();
                if (string8.equalsIgnoreCase(string7) && (blockPos = (baritoneComponent = this).m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7(n = -240319614)) != null) {
                    net.minecraft.client.network.ClientPlayerEntity clientPlayerEntity = BaritoneComponent.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                    int n3 = ((net.minecraft.entity.Entity)clientPlayerEntity).getBlockY();
                    net.minecraft.util.math.BlockPos blockPos3 = blockPos;
                    net.minecraft.util.math.BlockPos blockPos4 = blockPos3.withY(n3);
                    me.mioclient.MioContract0829 mioContract0829 = me.mioclient.MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
                    mioContract0829.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(blockPos4);
                    return 1;
                }
            }
            baritone.api.IBaritone iBaritone2 = iBaritone;
            baritone.api.event.events.ChatEvent chatEvent = new baritone.api.event.events.ChatEvent(new me.mioclient.MioType1511().m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Object)recoveredLambda7599_string).m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Object)baritone.api.command.IBaritoneChatControl.FORCE_COMMAND_PREFIX).m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BaritoneComponent.recoveredText$5()));
            baritone.api.event.listener.IEventBus iEventBus = iBaritone2.getGameEventHandler();
            ((baritone.api.event.listener.IGameEventListener)iEventBus).onSendChatMessage(chatEvent);
            return 1;
        };
        com.mojang.brigadier.builder.RequiredArgumentBuilder requiredArgumentBuilder2 = requiredArgumentBuilder.suggests(suggestionProvider);
        Object t = ((com.mojang.brigadier.builder.ArgumentBuilder)requiredArgumentBuilder2).executes(command);
        com.mojang.brigadier.builder.LiteralArgumentBuilder literalArgumentBuilder2 = literalArgumentBuilder;
        ((com.mojang.brigadier.builder.ArgumentBuilder)literalArgumentBuilder2).then((com.mojang.brigadier.builder.ArgumentBuilder)t);
    }

   private void m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(Runnable var1, int var2) {
      String var3 = BaritoneAPI.getSettings().prefix.value;
      BaritoneAPI.getSettings().prefix.value = "#";
      Runnable var4 = var1;
      var4.run();
      BaritoneAPI.getSettings().prefix.value = var3;
   }

   private BlockPos m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7(int var1) {
      int var8 = ((1311731175 + var1 >>> 5 | 1311731175 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      MioType0494 var7 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
      synchronized (var7.m$$La8pVrkYVqwklxyvuvCIb7b3y5LP3eYajXUaYGiFRpsoUBQO2bntBYdLcG5Ulj4J7OM9MymeqvMlJjxtOvPfux6Lz4F5C8Dob(var8)) {
         MioType0494 var10000 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
         int var9 = ((-2075944066 + (protectionSeed - var1) >>> 6 | -2075944066 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
         int var11 = Integer.reverseBytes(var9) ^ protectionSeed;
         MioType0494 var10 = var10000;
         List var12 = var10.m$$La8pVrkYVqwklxyvuvCIb7b3y5LP3eYajXUaYGiFRpsoUBQO2bntBYdLcG5Ulj4J7OM9MymeqvMlJjxtOvPfux6Lz4F5C8Dob(var11);
         Iterator var3 = var12.iterator();

         while (true) {
            Iterator var13 = var3;
            if (!var13.hasNext()) {
               return null;
            }

            Iterator var14 = var3;
            MioType0522 var4 = (MioType0522)var14.next();
            int var16 = (((-1196009107 ^ var1 + 17) + 13 >>> 13 | (-1196009107 ^ var1 + 17) + 13 << 19) ^ protectionSeed) - 17;
            MioType0522 var15 = var4;
            if (var15.m$$JSoAl0USS9T9wefCPoW4i4GgSH6Lrm3SBMuPNPXhJNtXKSY6r6Spvlvc7qivBh79Vf3bOi13GVgAU14snIhr9DUAkkotn5VaK(var16)) {
               int var18 = (1585659989 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
               MioType0522 var17 = var4;
               String var33 = var17.m$$i7xO2dgT50KRuwyuOOgjw9vEQnTNThd4noLsaTf2DnJ841OxHaPb7te4d7AHKnSonH56b0oCXpa2XvntOPD5EmA66z0ps9CJI(var18);
               ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Text var20 = ((PlayerEntity)var19).getName();
               String var22 = var20.getString();
               String var21 = var33;
               if (!var21.equalsIgnoreCase(var22)) {
                  ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Vec3d var34 = ((Entity)var23).getEyePos();
                  int var25 = (-2055200095 ^ var1 >>> 4) - -1606396548 ^ protectionSeed & var1;
                  MioType0522 var24 = var4;
                  BlockPos var26 = var24.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var25);
                  Vec3d var28 = var26.toCenterPos();
                  Vec3d var27 = var34;
                  float var5 = (float)var27.distanceTo(var28);
                  int var29 = (-1192541244 ^ var1 >>> 4) - -1606396548 ^ protectionSeed & var1;
                  if (!(var5 >= Float.intBitsToFloat(var29))) {
                     int var31 = (171525760 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
                     MioType0522 var30 = var4;
                     return var30.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var31);
                  }
               }
            }
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u0090_N\u00cf\u0081\u00d2\u00a4\u00bd",
         "\u0091\u00d8P\u00f4\u00ab0\\",
         "\u008a\u00ff",
         "=\u00aaX\u00b8\u00d1\u00e5w\u00ac\u00cd",
         "\u00bc\u00e1'\u00a9\u00c0\u00ae\u0004\u00e8\u00cd\r\u009a",
         "\u000f\u00a6\u001e9",
         "P2h\u00a9\u00ac\u009b\u00bc",
         "H\u0083"
      };
      c = var0;
      String[] var1 = new String[8];
      d = var1;
      long[] var2 = new long[]{
         -3196394623229501585L,
         -6527229230937012779L,
         4074823485792485985L,
         2674589104420124849L,
         47046773303601229L,
         -1096005369928861701L,
         -7188438460246398030L,
         -4353657959553224839L,
         6308100130095341432L,
         -6333792972171299499L,
         -8454189459573018515L,
         -6745277958159709946L,
         -2500160908977453221L,
         -7338381910208489884L,
         7021115416791494394L,
         -8516882086045614337L,
         8913461996519467696L,
         -4594767211277292136L,
         554730053444426613L,
         593128969382436308L,
         3307524546577553726L,
         -1533383983507042309L,
         -1066060138268978970L,
         1413983969216360956L,
         4312276951716423264L,
         -5082030506907315275L,
         319317978184172318L,
         -8996744700847850911L,
         2006386627239045066L,
         6385368780336230013L,
         7295963185575827498L,
         329229291925776286L
      };
      e = var2;
      Integer[] var3 = new Integer[32];
      f = var3;
      long[] var4 = new long[]{5171371313293395122L, -4474720518451511322L, 6534123019304911864L};
      i = var4;
      Long[] var5 = new Long[3];
      j = var5;
      Object[] var6 = new Object[]{
         "UU\u0004E\u001f\u001dYQXM\u001b\u001b\u0019Q\u0000I\u0005\u0006\u0019X\u001f_\u001f\u0017YQ\u0004\u0002\"7AQ\u0018X)\u0007D",
         "gV\u0011l)#kRMd-%+R\u0015`38+R\u0015`38v\u00197d?\u000fjZ\u0013i88`r\u0015`38",
         void.class,
         "@\u0004\u001bb\f\u0014L\u0000Gj\b\u0012\f,+j\n\u0012V\n\u0007n",
         "g\u0018Yak0n\u0016Z((=v\u001eS.b6a\u0005\u001a.t8q\u001aQ!r,*$@=o1c6F(s2a\u0019@\u001b\u007f/a",
         "\u001e;^\u00061$\u00175]Or)\u000f=TI8\"\u0018&\u001dJ)\"\u00110VZr\u0019\u0018%FA..\u0019\u0015AO)&\u0018:Gj)\"\u00110VZ",
         "\u000ba\u007fK5\u0011\u0002o|\u0002v\u001c\u001agu\u0004<\u0017\r|<&7\u0013\u0005o|\u0001",
         ";\u001c\rDMP2\u0012\u000e\r\u000e]*\u001a\u0007\u000bDV=\u0001N\bUV4\u0017\u0005\u0018\u000e~*\u0014\u0015\u0007EQ,1\u0015\u0003L[=\u0001",
         "\u001dxh;\u0011G\u0014vkrRJ\f~bt\u0018A\u001be+w\tA\u0012s`gRd\u0017c`g\u001dD?eb`\u0011M\u0010cG`\u0015D\u001arw",
         "\u0014\u0013\"\"\tL\u001d\u001d!kJA\u0005\u0015(m\u0000J\u0012\u000ea\u007f\u0011D\u0010\u0019<x\rL\u0019R\u001cy\u0003D\u0012\u000f;e\u000bM'\u000e z\rG\u0012\u000e",
         "^N&w6YPGa\u007f1B\u001dF,>\u000e^pAEO\u001da[~cO>@@d>NgzXFaH']|Q9L\u000er\u000bm@l\nZXIAB\f\\\u0004JMV;ut\u001eM(lR]jdc1E^mOUo\u000eP}du&\u0007\u0007sii\u0013\u0006jbLM\u0005ydS_/\u000ez\u0001d]sg",
         "pu=\u001f)M{z,PTUh}%\u0019",
         "zF54`XsH6}#Uk@?{i^|[v{\u007fPlD=tyD7h*}xZ|G,NtG|",
         "KVbq2\u0012E_%y5\t\b^h8\u001e>Qv)p\u0010Ki^\t/7:IW\u001dz\u0015E\u0010t(w\",T\u0004;hn\u0013D@$J\u00128hU*[\u00192d\u00049v\u00192~w+v:.UR\u0018[\u001a*cD%$\u00164wQ']\u0011J\u0014T$Jm$Rc\u0006p<\u001b\u0012f{Q\u0017\u0018r\n\tQ\u001a",
         long.class,
         int.class,
         "\u0000s_I\u0003BuSTF\u0012\r\bKGA\u001bD`",
         "\u000b\u0018xFp+\u0000\u0017i\t\f2\u000f\u0017oE2\"",
         "2\u001a^\b\u0016A>\u001e\u0002\u0000\u0012G~9M\u0013\u000bZ?\u0015I 2g",
         "\u0016\u0010-[AG\u001a\u0014qSEAZ\":FAA\u001a\u0016,",
         "c^PX5OmW\u0017P2T VZ\u0011en?\b\r@4G{]\f\u0002\u000eoJo\u0019c\u0019f|M3q2o|Z\u0015\u0007/G;T\tS9xCI\u001d\u0006kkeX\u0019e\rleW\u001a\u007f\u0017GMt\nWnI8]\u0015\u0004:\u0019Io5mll\\\t8X\u001dst\r<m2taZ\u001c\\nQTY\u0010~&",
         "|\u001a\u0001@\"d|\u001a\u0016\u001c.kfQ\u0016\u0002.~a G]|5",
         "<\u001aKX-90\u001e\u0017P)?p2{P+?*\u0014WT\t$1\rPU<$",
         "g\u0002\\I\tJg\u0002K\u0015\u0005E}IK\u000b\u0005Pz8\u001b^R\u0016",
         "2%wK\u001c)2%`\u0017\u0010&(n`\t\u00103/\u001f1VHd?,b\u0016\u0002\u001fnt3",
         "_\t,T\u0019\u001cV\u0007/\u001dZ\u0011N\u000f&\u001b\u0010\u001aY\u0014o\u0019\u001b\u001dH\u00039\u000eZ0S\u000b,\u001b\u001a\u0017\u007f\t/\u000e\u0011\u000bH",
         "N<o2\u0017\u001aE3~}z\u001aE.j",
         "\u0018z\u0010(:\u001b\u0013u\u0001g[\u0015\u0018~\u0005=",
         boolean.class,
         "\u0011\u0015\u000fW\b\u000e\u0011\u0015\u0018\u000b\u0004\u0001\u000b^\u0018\u0015\u0004\u0014\f/LMS",
         "( \u0014\u001a-l&)S\u0012*wk(\u001eS/h\u0002v\u000b\u0002\u000elw*\b\u0004\ro!\fT\u001b*e\b*w\"\fW})q?|E2$k<(@}5rA\u000fo?\fp4\u0006h\b\u0003IN\u0010r06t\u0011\u0002j#sS\u001d\u0013Ys3W\u00013m=,{\u001a5m\u001f4T?\u0017M'qK\u000e7T\u0017-[$\u0003",
         ";M`|j\u00155D'tm\u000exEj5WN\u0005f~w;\f\u0012y)h@Be\u001d'!m5?C(am#\u000eP\u0017@S\u0018bX\u0002'T\u0010>D\u001auR#0i\t{B\u0002nN\u000fpiI\u001f\u007f>_N\u0013\u0005_y&;M\u001dL\u001f~d\u0017$e$rm-\u0000Z\u001b\u007fj=\u0003x\u0005u:\n\u0013\u001d>Cj",
         "K;\u0014\":9K;\u0003~66Qp\u0003`6#V\u0001W9`",
         "%NX\u001c*A%NO@&N?\u0005O^&[8t\u0018\u0003\u007f\u001c",
         "\u0015\u000eJ\u0006R@\u0019\n\u0016\u000eVFY\nN\nH[Y\nN\nH[\u0004A{\u0007G[2\u0019]\u0001R",
         "B\t\u001a7\u007f.K\u0007\u0019~<#S\u000f\u0010xv(D\u0014Yjg&F\u0003\u0004m{.OH$lu&D\u0015\u0003p}/R$\u0002p~%D\u0014",
         "3\u001f\u001d\f/f-\u0017\u0007Cb|7\u001d\u001e\u001fsv7\nE.n~)\u0012\u000e\u0019`q5\u001b-\u0018uf+\u001b",
         "LpM\u000e/qRxWArpTtZ\u0002/WRc^\u000el",
         "\n<\u0011\u0013WP\u00144\u000b\\\nQ\u00128\u0006\u001fWf\u000f1\u000b\u0017\u001aQ\u000f/",
         "a=&\u001a\u0019\u0005h3%SZ\bp;,U\u0010\u0003g eW\u001b\u0004v73@Z9v \"Z\u00138c<,Q",
         "3Ano?,Fae`.c'onk*9S",
         "\u0000y<rf[\u001eq&=;Z\u0018}+~fm\u0005t&v+Z\u0005j9",
         "yp=5\u0010Hr\u007f,zsEgy",
         "AC\u001e:\u0015s_K\u0004u]sEA\u001c2Th\u0005d\u001d5XrBM\u0006",
         "\u001833b\u0005]\u0016:tj\u0002F[;9+%u;9U[4{\u0018\u0017^h8@Ecn}\nf/7*uU`8\u0017hB:{-oW=\"\u0005\rdI8\nS&?[b?X\u0005<Kw*U\u0003=T]'e\u0001\u0015j88\u00012\u0006\\6)sG\u0010V<\u0002\\\u0005`EL\u001bu\u0012\u0002y@;W3\u0004-`4",
         "\u0016<7\r1\u0013\u0016< Q=\u001c\fw O=\t\u000b\u0006q\u0017o",
         double.class,
         "y,SH\t*g$I\u0007n+v?D]H-",
         "N3\u001daC7N3\n=O8Tx\n#O-S\t[z\u0018o",
         "S_Q9[=XP@v3=V_S",
         float.class,
         "p\u0019\t\u0013q\u001d~\u0010N\u001bv\u00063\u0011\u0003Z_\u0001*Ea\u0004@6n.\u001f\tn\u001cUMWHP\u000b{\u0005^Ik1u2SI*1l\u000er:}+t$AGMF[\u000b`2L\u001dR\u000fn<}\br\u0010I\u0004u\u0004pDMG|&h\u001fNJj\u0013h\u0015\u0013\tY\u0019e.\u0012FO6P?\u0014\u0017~>j=h1\u007f",
         "it\u0013Ok+w|\t\u0000\t7pa",
         "t4\u001d\u0003\u0018\f\u007f;\fL\u007f\u000ej0\f\u0007D",
         "?\n\\o\u0010\u001ey\u0004JfoI~\u000bAc\u001e}x\u001cMi\u0000&?\n\\o\u0010\u001ey\u0004Jfo",
         "\u000fp\u001a^fQ\rb\u0016\u001d\u0001[\u001dq\u0017&`F\u0002h\u0015Mx]Hbk",
         "Rp\u001b\u007f<L\u0007aW6CP\u0010a\u0011r9J\u000bdjg'H\u001de\r4#\u0016\u0001\u000bUu2Z\u0012l\u0000d~\u0013m",
         "A[\u0016\u0001\u0012\u0014ZP\u0000F\"EVN1[^_lU5^EML2\u0012^AT^UAZ\u001fH0C\u0003\u0003GUZ\t\u001bH\u0013$",
         "OUb\\H\u0018DLx\u0016(\u0004XC\u0012TZ\u001bT\u001et\u0017Z\f\\%",
         "EW#.<\u0003\u001dS!gA\u000fOF\u001a2$\tC\\!9.`\u001dA1.>\u0007HP}gA",
         "wx\u001b\u00060b+z\u0018\u0018M\f\u0002g#7,5)|O<pg8_-\"r\u0007\u001fx\u0016\u001d(f{_\u0015\u0014<f\u001f_H\u0006\u0004\u00057A\"[2\u0007\u000fR\u001b\r0:\u0004!\u0018Z\u00033\bx=\u001c\u0001$\u001fp/:\u0015%\u0019OC,\t;\u0006 \u0010\u001c?0z\\\u0015;\u001d\u0018(&#=\r5\fX\u0002_\r.&S2f$a,y\u000b\u001b09&/r\u000f)=6q\u0015\\-c*\u001f",
         "\u0016{\t5\u001fWN\u007f\u000b|b[\u001cj18\u000bN\r\u0016\u0003 \u0001D\u001fqP$_Xq",
         "P*Pnai\r8Fe\u0010j^;Kx|X\b|\u0016 )\u000fM'Wtbf\u000b}Pz\u0010",
         "\u001f1\u0017s!\u0014\u00182Mx\u001c\u0004B \u001aI!AS)\u001cqz\u0013\u0012<|t%\tF-D/wHSM",
         "+yP4cN$y\u00144\u0018M(>\u000f1t\u007f~yWg&(,&\f&vO\u007f\"R:\u0018F~}\r-~I~9\rV",
         "cri6`\u0006?ecq\u0002\u001d+9V\u001en<XZs'8HEXu\bI!vwo\r8;Uls\u0002]8H*['~A@(k(M\u001b>(A\u0007? uoxtD@=qs49\u0017BeR\u001e\u007fI^TX.{\b<,U/a\u0001~WH\u0007Z\u001aHmC\u0002?:LzZ1i<LiELlC8wq*cC|w\nup\u001dv.l6p\n~\u0015",
         "lE%F\u0015kt\u0016yV(p{\u0000:DE|\u0016\u0015!JXtqF%\u0014D\u001a\u007f\u0018&YF},\u001cxE(`/\u001c*\u0014Yx|@:)",
         "J0=r&]\u001f!q;Y^\u001c00B?V\u0018;\u000bmY\u0005\u000e:=|>P\u001fvt\u00030^\u0016;\"dcZH'L",
         "poV\u001d\u000402jT\u0016\u0007J(+\u0005\b\u001f6.-h\r\u0007;10\u0004\u000f\u00157rW",
         ":7L<\u001b\u0017|mK2i\u001b)+P0\u0005)}o\nmi\u0000$+[%\u0000F~,UW\u0017\u000f*+Z0P\u0019!20",
         "GLqA\f\\VU'\u0013=_AJNYZNMZ{Y=^VXs\u001eDPIGz#",
         "@\u0014A/\u0001\u0018\u0014\u001fW-x\u0014BRP3\u0014&\u0016\u0011\u000fdCqO\u0016U&\u001bOR^\ndx",
         "e`\u0010AF8j`TA=;f'ODQ\t7e\u0012\u001e\r^u;SHO73aTF=",
         "W\u0017\u0011*_UU\u0005\u001di8YA\u001d&?HE(\u0004\u0006.BRR\r\n=\t9",
         "L;*\u0012\f\u0001D\u007f-Kg\u0001\u0004(\u0019U9\u001bfeq\u0010\u001f\rdI\f\u0015-4j\u007f\u0007C$\u0015Xd;\u0011\u001d\u0014A~po[4Wf2d\b\u0018v@\"W+\u001c\u0015Y\u001a\u0010\f:Yz$].\u0003\u0019I\u0019b\u0019Xg\u007f\f}\u0004\u001cT\u007fqT\u00078t}<J\u001d\u001afg%U)4Tcp\u0010\u001a.Nk\u0006/\t_\u0017f;I\u0006_Sf@F\u0003\u0007Xj'\u0015\u0007YD\u0004\"I\u001b\u001eC~+E\bU(",
         "s\u001dy\u000f{-i\u001es\t\u0003*{\u0003x\u0011o\u0018/N$O3OpEs\u001d95'\u0015z\u0019\u0003",
         "Tg\u0015z?\u001dE~C(\u000e\u001eRa)ur\r^{\u001dc\u000e\u001dVm\u000b|n\u0018Rg\u0000\u0018",
         "(lY)Ten=\u00059.emnH=Cjk\u0001\n#_}hf_2\u00134\u00171X'WszgMfU\f,a\n$Qq{}Y9.",
         "<= \u0003@2h66\u00019>>{1\u001fU\fj8nG\u0006[=<n\u001aB=2<*\u001a9",
         "\u0003VNW%x\u0006FA59r>W\u001di7~-J\u0015M:y\u001a@p\fd/\bNIU$o\u001b-IG;e]K\nG,mf",
         "<LCeTE=QV/=@}\rt:FF5LR-Rt\f\u001bN:~U\tk\u0011\u001e[Zl_i/\u007f{?sQ4^@=yL\u0005bK\u0013xt\u0006Td\u0018\u001cn\u001aMHjzP\u0001Ti4\u0010e$]L?[c\u001e\u0004O?s\u0019\u0003}\u001b<\u001fT`\u0003K,zX2MT\u000e~r3W\u0014\u0018K\u0017]TA2QF:\u0007ElM(3\u0006\u001a3ZN<\u0006^3!",
         "6jI@41c{\u0005\tK-t{CM17o~8X/5y\u007f_\u000b+ke\u0011QU(&gv\u0002Qv:\t.C@:)n{R\fsV",
         "lbGJKzr\"WHs\">u\\=(\u0005X {,L}tc~\u0013/=@'\u0017-\t=#\u001bI<\u0010$r;E09yt\u001f\u001eK\u0002\u0001{\b\u007f7*\t_\u001d|\u0010\f?k;I\u0001\u0016.C\u0005dH3%i\u0015[2*\u001ek6kA?\u007f|\"\u001c14\u0016Y\u0013}\u000f\u0012\u0016b\bD84<t)\u007fq\u001a#q)H\u0016I'/5&\u001fHxp\"@\u0010H<pY",
         "19SF0iu\u007fQDAcf{cR$aFyA]=Lba@_,v\u000bbW\u0005#wggG\nA",
         "Rp:\\\u0005c\u0007av\u0015zi\u0014v\"I\u0001E\u0002m,W\u0017O\u0004p&-E\u007f\u001cz4J\u0010nP3KO\u001cx\u0017`1F\u0010k\\\u000b",
         "x:wvwM%(a}\u0006Nv+l`j| n086+r3owhL!71k\u0006",
         "f\rN/7RdV\u0011)EXxUM+.O\u001fHT%)\u000br\u0000E::3~J[/;XfQ\u0011%E",
         "\u0001>H1JiGo\u0014!0e\u0012\u007f^1W|r\u000ba2rXD\u000eb\u001e\n=g\t[)nqg?[\u0001ooT?x\u0002N<R\u0019E\tzPE3\u001f\u0011HkQ\u001dK$L~|3A9\rzx/\u0019{M:B\u000b\u001e\u001fHMF(\u001e\u000ft{T/A-^Jz:yzuQ\u0003lI;]nO\u001ev@ZdN(\u001cyTk\u000f>$yBeOhB:BrGS",
         "yS\u001f\u0011\u000b#.OL\ft%?\\O\u0000\u000f\"93\u001e\u0015\u001309LD\u0001\u0011aB\b@R\b!?_\\\u0001\u0015^",
         "V|?U,iF;;ZU6[x\u0013P-$J\u0004mM$(Ic8\\ha6",
         "2\u0000\u0010\u000b<\u0019n\u0017\u001aL^\u0002zKC\u0014\u0005\u0018\u001b\f!=$\u0002f\\\u001f\u001a0\u001f)&0,\u0011)(\f(.,8\f\u001c\u001e*:\u0017;\u0002\u000f2n\b(\"#\u001f$\bg\u00181\u0016&\u0015n_N+eV;\t1\u001b'\t$%( ;^07,\u0013\u001f\b\u0010&.\u0017\u001c>\u0012;0\t\u001b\u001cn>?#%\u0017\u001b^Oq0\\i\u0005\b\u0017?\\-\u0005sH,\u0002'\\\u0015\u000b,\u0015/g",
         "h\u0006/n]Mf\u00190g`[k\u0000\u0019q\u0001Qo\u00060A\tNg\u0000&m\r4<B>v\u0011Qx\u0004<t`",
         "6M9<\u0013S4\u0016f:aU!q$%\u001c\f5\t?l\u0001\u0003O\bb2\b@.\n9m\u000e2",
         "@ $^qR\u00151h\u0017\u000eN\u00032/Suj\u001e'5/1N\u000e**Hd_BcUMhI\u00050/DdZN[",
         "\"i\u0014\u001a@p%`\u0017\u00030w?i*\u001aTq.aMIP/2\u000fC\u0017Sb0h\u0010\u0013\r~^fN\u0010@|95JN\\\u0012",
         "\u00166(<\u001b8\u0014mw:i<\u0006rO(Ui\rj5e\u0016!\f\n6i\u000e0\u001dk42Q6o",
         "oicE\u001f\u0001m7{RP<,<aPUG;\u001bnABGV8{^_R1k\u007f\u0000C<?5|MA[l1\"Q/",
         "l<GV-0r|WT\u0015h>+d6rDv?{6N<N6Y\u0000{FJ`yQt1]h}-+Ihb\u001d6_Ho_`5EmPAZ=VVC9\\SNulcX\u0006*tsyl\r*<Li\u001d\u0007Rl+<i3zDO>\u001a\u0016sLr}\u0017!HDqdA\u0011s0Lnem|iqwH\n/m/k&\u000fsqhl\\\u0006\u007fb#\u0007",
         "'8\rS\u000fah*\u001d\u0004s6:9?\u0017\t81*dT\b(&:\u0003\u0001\u0019doE",
         "BOqk6\u0019\u0015S\"vI\t\tB%j5\t\u0002/rs1_\u0018R)v,^y\u0012wf-\u0004AI%'8d",
         "YBFN,MI\u0005BAU\u0012TFbW:\u0000\\WMQUBBKZR2\u0017S\u0007\u0013-4GHJ[Tk\u0000\\K+L.\u000fPD@T5EZ:",
         "3d\u000e8D\u0011fuBq;\u0012ay\u00105[ve{\u001c9U\u00116\u007fB%;",
         "xZ)\u00019T ^+HD]bV.\u001c\nJcJ0\u001dDOsVq\nzXoGsp",
         "$p\u0001X. &e\u0001\b\u0014~z'>\n$c\bq\u00192Jb)h\u001e\u0013ee+u1\"~$<0\u000b^PCmf+\nvK\u000bb+,uU\fs\u0001\u0004IQ\u000fL@\trg\u001cZ\u0016'\u007fTkV\u001e\u0001(YiL?RQj3f\u0003\u001dQ\u007f\u0014i\n\u001fSe\u000ee\u0007\u0013*_$74^_+\u001al\u0010c}\u007f5{\u0014\u0004.{kgzZ,%9y\u0000\u0018)'2zz",
         "\u0013\bqa7>\u0004\u0014`cMk\f\u0001h> |\u0006\b^'1}\u0011\t\u0010;6r\u0002\u001a{#-8\bdh6,;\u0011Z\u007f*=9k",
         "d\u0000+\u0003\u0013\u001ak\u0000o\u0003h\u0019gGt\u0006\u0004+3\u0003,QT|d\u0000+\u0003\u0013\u001ak\u0000o\u0003h",
         "[\u0004>MY*Z\u0019+\u00070/\u001aE\u0005\u0005h#{'\u00154\u000f.X\r\u000f\u000er'Z\u0010d\u000bu\fp5%\u0013r$s\n64UwS*3L\u000fur/\u0019Jj{yX\u0010,j\fkT%\u0018isu4*\u001a|vl\u0015\u0017*|;V1+5\t l6l>s1}\u000fk\nY:V\n>\u0007W\u0003p\u000b/uZ:FX5\u0013Q#\\\u0012U\u001cT)F\u00072OPwZil\u0007U;\r\u000f/\u0007B36",
         "0\f?s\u0006k.L/q>3b\u001b?wN\u0011t[1\u0014\u0003n\rm#7O+\tp1*Ag0z\u0007.b\u0010\u0012W2tX1\nL7\u0014Pl\u0002Q\u001cx\u0002o\tG\u001e!f<qK3tRi\u0007w\u001d.e1(wcvTn)|\u000e0Wl\u001eI84y\u000e\u0002\n\u0013-whpEf0Eg\u0005u\u001fHW2-G0/\u00046s[^wE'?H9\"Tkv7",
         "\ty,#\u0000r\fi#A\u001cx7ot-0~\u0005~W,\u0000e\u0005m\u007fA\u001dg\u0014g~z\u0017%V}\u0012x\t{\u001d9t;\tl\u0015\u0002",
         "\u0003\bFYsO^\u001aPR\u0002L\r\u0019]On~]Y\u0002\u0017\u0002Y\u001d\f\u0005T:\u0016\u000f\u001cR(",
         "cCuAY\t4\u0013|Ec\u0016h\u0005~M\u000f$<H%\u0010SskB!H\u0018\u0015dBeHc",
         "{I\"}]^=T<h \u0012gw\"l\\nyN {\u0018\u00031_?h "
      };
      k = var6;
      String[] var7 = new String[112];
      var7[2] = "java/lang/Void";
      var7[14] = "java/lang/Long";
      var7[15] = "java/lang/Integer";
      var7[28] = "java/lang/Boolean";
      var7[46] = "java/lang/Double";
      var7[50] = "java/lang/Float";
      l = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "baritone";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "command";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "goto";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "goto ping";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "elytra ping";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "\u0001\u0001";
   }
}
