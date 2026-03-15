package Holo.Project.features.part2.playerinfo;

/**
 * Компоненты PlayerInfo HUD.
 *
 * <p>Используется как тип для {@code MultiSelectSettingImpl<PlayerInfoComponent>}
 * внутри {@code PlayerInfoFeature}. Порядок ordinal = порядок отображения в GUI.
 * Отображаемые имена совпадают с оригинальными строками MultiSelectSetting.</p>
 *
 * <h2>1:1 маппинг оригинала:</h2>
 * <pre>
 * playerInfoComponents.value("BPS", "TPS", "XYZ") → PlayerInfoComponent.BPS/TPS/XYZ
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public enum PlayerInfoComponent {

    /** Blocks Per Second — скорость движения игрока. */
    BPS,

    /** Ticks Per Second — серверный TPS, из WorldTimeUpdateS2CPacket. */
    TPS,

    /** X, Y, Z координаты блоков игрока. */
    XYZ
}
