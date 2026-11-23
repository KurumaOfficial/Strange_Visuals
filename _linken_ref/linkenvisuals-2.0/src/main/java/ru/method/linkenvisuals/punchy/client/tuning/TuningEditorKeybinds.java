package ru.method.linkenvisuals.punchy.client.tuning;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Type;
import ru.method.linkenvisuals.punchy.client.config.PunchyConfigScreen;
import ru.method.linkenvisuals.punchy.platform.Services;

public final class TuningEditorKeybinds {
  private static final String CATEGORY = "key.categories.punchy.tuning";
  private static KeyBinding openConfigKey;
  private static boolean registered = false;

  private TuningEditorKeybinds() {
  }

  public static void register() {
    // Хоткей меню punchy УБРАН (был F8): F8 занят тест-режимом HUD, а смена дефолта не помогла бы —
    // ваниль хранит все бинды в options.txt, и записанный там F8 продолжил бы открывать меню.
    // Поэтому бинд не регистрируется вовсе; сохранённая строка в options.txt становится сиротой и
    // игнорируется. Вернуть: восстановить регистрацию KeyBinding + tick-обработчик из истории git.
    registered = true;
  }
}
