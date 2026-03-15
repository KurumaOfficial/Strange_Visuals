/**
 * TotemPopEvent — событие срабатывания тотема бессмертия.
 *
 * <p>Публикуется единожды при получении {@code EntityStatusS2CPacket}
 * со статусом {@code EntityStatuses.USE_TOTEM_OF_UNDYING (35)} для любой
 * {@link net.minecraft.entity.LivingEntity} в мире клиента.</p>
 *
 * <h2>Публикация (MixinClientPlayNetworkHandler):</h2>
 * <pre>
 *   // onEntityStatus HEAD:
 *   if (packet.getStatus() == EntityStatuses.USE_TOTEM_OF_UNDYING) {
 *       Entity entity = packet.getEntity(this.world);
 *       if (entity != null) core.events().publish(new TotemPopEvent(entity));
 *   }
 * </pre>
 *
 * <h2>Подписчики:</h2>
 * <ul>
 *   <li>F042 TotemParticlesFeature — 3D-частицы при срабатывании тотема</li>
 * </ul>
 *
 * <h2>1:1 с оригиналом:</h2>
 * <p>В оригинале TotemParticles.onTotemPop(Entity) вызывался напрямую из
 * {@code TotemPop.playFakeTotemEffect()} и из миксина (не EventBus).
 * В RECODE используется стандартный EventBus для развязки зависимостей.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.event.events;

import Holo.Project.api.event.Event;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;

public final class TotemPopEvent implements Event {

    // ═══════════════════════════════════════════════════════════════════════════════
    // FIELDS
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Сущность, использовавшая тотем (всегда != null в момент публикации). */
    @NotNull
    private final Entity entity;

    // ═══════════════════════════════════════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Создаёт TotemPopEvent.
     *
     * @param entity сущность, использовавшая тотем
     */
    public TotemPopEvent(@NotNull Entity entity) {
        this.entity = entity;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ACCESSORS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Возвращает сущность, которая использовала тотем.
     *
     * @return entity (never null)
     */
    @NotNull
    public Entity getEntity() {
        return entity;
    }
}
