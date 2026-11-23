package ru.method.linkenvisuals.punchy.client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import ru.method.linkenvisuals.punchy.client.debug.PunchyDebug;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

public final class PunchyDebugCommands {
  private PunchyDebugCommands() {
  }

  public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
    dispatcher.register(
      (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("punchy")
              .then(
                CommandManager.literal("debugposition")
                  .executes(
                    context -> {
                      boolean enabled = PunchyDebug.toggleDebugPosition();
                      PunchyConfig.Data data = PunchyConfig.snapshot();
                      if (enabled) {
                        data.enableTuning = true;
                        data.enableMod = true;
                        PunchyConfig.applyAndSave(data);
                      } else if (data.enableTuning) {
                        data.enableTuning = false;
                        PunchyConfig.applyAndSave(data);
                      }

                      ((ServerCommandSource)context.getSource())
                        .sendFeedback(
                          () -> Text.translatable(
                            "punchy.commands.debug_position",
                            new Object[]{enabled ? Text.translatable("punchy.toggle.on") : Text.translatable("punchy.toggle.off")}
                          ),
                          false
                        );
                      return 1;
                    }
                  )
              ))
            .then(
              CommandManager.literal("pos")
                .then(
                  CommandManager.argument("x", FloatArgumentType.floatArg())
                    .then(
                      CommandManager.argument("y", FloatArgumentType.floatArg())
                        .then(
                          CommandManager.argument("z", FloatArgumentType.floatArg())
                            .executes(
                              context -> {
                                PunchyDebug.POS_X = FloatArgumentType.getFloat(context, "x");
                                PunchyDebug.POS_Y = FloatArgumentType.getFloat(context, "y");
                                PunchyDebug.POS_Z = FloatArgumentType.getFloat(context, "z");
                                ((ServerCommandSource)context.getSource())
                                  .sendFeedback(
                                    () -> Text.translatable("punchy.commands.pos_set", new Object[]{PunchyDebug.POS_X, PunchyDebug.POS_Y, PunchyDebug.POS_Z}),
                                    false
                                  );
                                return 1;
                              }
                            )
                        )
                    )
                )
            ))
          .then(
            CommandManager.literal("rot")
              .then(
                CommandManager.argument("x", FloatArgumentType.floatArg())
                  .then(
                    CommandManager.argument("y", FloatArgumentType.floatArg())
                      .then(
                        CommandManager.argument("z", FloatArgumentType.floatArg())
                          .executes(
                            context -> {
                              PunchyDebug.ROT_X = FloatArgumentType.getFloat(context, "x");
                              PunchyDebug.ROT_Y = FloatArgumentType.getFloat(context, "y");
                              PunchyDebug.ROT_Z = FloatArgumentType.getFloat(context, "z");
                              ((ServerCommandSource)context.getSource())
                                .sendFeedback(
                                  () -> Text.translatable("punchy.commands.rot_set", new Object[]{PunchyDebug.ROT_X, PunchyDebug.ROT_Y, PunchyDebug.ROT_Z}),
                                  false
                                );
                              return 1;
                            }
                          )
                      )
                  )
              )
          ))
        .then(CommandManager.literal("scale").then(CommandManager.argument("s", FloatArgumentType.floatArg()).executes(context -> {
          PunchyDebug.SCALE = FloatArgumentType.getFloat(context, "s");
          ((ServerCommandSource)context.getSource()).sendFeedback(() -> Text.translatable("punchy.commands.scale_set", new Object[]{PunchyDebug.SCALE}), false);
          return 1;
        })))
    );
  }
}
