package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.SliderSetting;

import org.jetbrains.annotations.NotNull;

public final class ScoreBoardModule extends ClientModule {
    @NotNull private static final SliderSetting scoreboardScale;
    @NotNull public static final ScoreBoardModule INSTANCE;
    @NotNull private static final BooleanSetting noScoreboard;
    @NotNull private static final BooleanSetting noNumber;

    @NotNull
    public final BooleanSetting getNoScoreboard() {
        return noScoreboard;
    }

    @NotNull
    public final SliderSetting getScoreboardScale() {
        return scoreboardScale;
    }

    private ScoreBoardModule() {
        super(
                "ScoreBoard",
                ModuleCategories.getRENDER(),
                "Настройки скорборда",
                "ScoreBoardModule");
    }

    @NotNull
    public final BooleanSetting getNoNumber() {
        return noNumber;
    }

    static {
        INSTANCE = new ScoreBoardModule();
        noScoreboard = INSTANCE.booleanSetting("Убрать скорборд", false, "noScoreboard");
        noNumber = INSTANCE.booleanSetting("Убрать числа", true, "noNumber");
        scoreboardScale =
                ScoreBoardModule.INSTANCE.slider(
                        "Размер", 1.0F, 0.1F, 3.0F, 0.01F, "scoreboardScale");
    }
}
