package Holo.Project.api.feature.settings;

/**
 * Интерфейс настроек F050 Balancer (MCTIERS).
 *
 * <p>Позволяет другим модулям запрашивать текущий режим баланса
 * через ServiceRegistry без прямой зависимости на BalancerFeature.</p>
 *
 * <p>1:1 с оригинальным {@code Balancer.java} — вспомогательные методы
 * isVanilla/isUHC/isPot/isNethOP/isSMP/isSword/isAxe/isMace.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public interface BalancerSettings {

    /** @return true если Balancer включён */
    boolean isEnabled();

    /** @return true если выбран режим Vanilla */
    boolean isVanilla();

    /** @return true если выбран режим UHC */
    boolean isUHC();

    /** @return true если выбран режим Pot */
    boolean isPot();

    /** @return true если выбран режим NethOP */
    boolean isNethOP();

    /** @return true если выбран режим SMP */
    boolean isSMP();

    /** @return true если выбран режим Sword */
    boolean isSword();

    /** @return true если выбран режим Axe */
    boolean isAxe();

    /** @return true если выбран режим Mace */
    boolean isMace();

    /**
     * Иконка для Discord RPC — название режима в нижнем регистре,
     * пустая строка если Balancer отключён.
     *
     * <p>1:1 с {@code Balancer.rpcIcon()}.</p>
     *
     * @return lowercase имя режима или ""
     */
    String getRpcIcon();
}
