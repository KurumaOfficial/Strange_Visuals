package ru.method.linkenvisuals.punchy.client.command;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.text.Text;
import ru.method.linkenvisuals.punchy.client.debug.PunchyDebug;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

public class PunchyCommands {
  public PunchyCommands() {
  }

  public static void register() {
    ClientCommandRegistrationCallback.EVENT
      .register(
        (ClientCommandRegistrationCallback)(dispatcher, registryAccess) -> dispatcher.register(
          (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommandManager.literal("punchy")
                  .then(
                    ClientCommandManager.literal("debugposition")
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

                          ((FabricClientCommandSource)context.getSource())
                            .sendFeedback(
                              Text.translatable(
                                "punchy.commands.debug_position",
                                new Object[]{enabled ? Text.translatable("punchy.toggle.on") : Text.translatable("punchy.toggle.off")}
                              )
                            );
                          return 1;
                        }
                      )
                  ))
                .then(
                  ClientCommandManager.literal("pos")
                    .then(
                      ClientCommandManager.argument("x", FloatArgumentType.floatArg())
                        .then(
                          ClientCommandManager.argument("y", FloatArgumentType.floatArg())
                            .then(
                              ClientCommandManager.argument("z", FloatArgumentType.floatArg())
                                .executes(
                                  context -> {
                                    PunchyDebug.POS_X = FloatArgumentType.getFloat(context, "x");
                                    PunchyDebug.POS_Y = FloatArgumentType.getFloat(context, "y");
                                    PunchyDebug.POS_Z = FloatArgumentType.getFloat(context, "z");
                                    ((FabricClientCommandSource)context.getSource())
                                      .sendFeedback(
                                        Text.translatable("punchy.commands.pos_set", new Object[]{PunchyDebug.POS_X, PunchyDebug.POS_Y, PunchyDebug.POS_Z})
                                      );
                                    return 1;
                                  }
                                )
                            )
                        )
                    )
                ))
              .then(
                ClientCommandManager.literal("rot")
                  .then(
                    ClientCommandManager.argument("x", FloatArgumentType.floatArg())
                      .then(
                        ClientCommandManager.argument("y", FloatArgumentType.floatArg())
                          .then(
                            ClientCommandManager.argument("z", FloatArgumentType.floatArg())
                              .executes(
                                context -> {
                                  PunchyDebug.ROT_X = FloatArgumentType.getFloat(context, "x");
                                  PunchyDebug.ROT_Y = FloatArgumentType.getFloat(context, "y");
                                  PunchyDebug.ROT_Z = FloatArgumentType.getFloat(context, "z");
                                  ((FabricClientCommandSource)context.getSource())
                                    .sendFeedback(
                                      Text.translatable("punchy.commands.rot_set", new Object[]{PunchyDebug.ROT_X, PunchyDebug.ROT_Y, PunchyDebug.ROT_Z})
                                    );
                                  return 1;
                                }
                              )
                          )
                      )
                  )
              ))
            .then(ClientCommandManager.literal("scale").then(ClientCommandManager.argument("s", FloatArgumentType.floatArg()).executes(context -> {
              PunchyDebug.SCALE = FloatArgumentType.getFloat(context, "s");
              ((FabricClientCommandSource)context.getSource()).sendFeedback(Text.translatable("punchy.commands.scale_set", new Object[]{PunchyDebug.SCALE}));
              return 1;
            })))
        )
      );
  }
}
