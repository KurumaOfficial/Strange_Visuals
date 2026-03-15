/**
 * AttackEvent — событие атаки игрока (1:1 с оригиналом EventAttack).
 *
 * <p>Публикуется дважды для каждой атаки:</p>
 * <ul>
 *   <li><b>PRE</b> ({@code pre=true}, cancellable) — сразу в HEAD метода {@code attackEntity},
 *       до нанесения урона. Если отменить — атака не произойдёт.</li>
 *   <li><b>POST</b> ({@code pre=false}, не cancellable) — после завершения {@code attackEntity}
 *       (RETURN). Цель уже атакована.</li>
 * </ul>
 *
 * <h2>Подписчики (в RECODE):</h2>
 * <ul>
 *   <li>F046 HitSoundsFeature — кастомные и vanilla-звуки удара</li>
 *   <li>F040 HitBubblesFeature (будущее)</li>
 *   <li>F041 HitParticlesFeature (будущее)</li>
 * </ul>
 *
 * <h2>Публикация (1:1 с оригиналом):</h2>
 * <pre>
 *   // HEAD — до атаки
 *   AttackEvent event = new AttackEvent(target, true, hitPos);
 *   core.events().publish(event);
 *   if (event.isCancelled()) ci.cancel();
 *
 *   // RETURN — после атаки
 *   AttackEvent event = new AttackEvent(target, false, hitPos);
 *   core.events().publish(event);
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.event.events;

import Holo.Project.api.event.CancellableEvent;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AttackEvent implements CancellableEvent {

    // ═══════════════════════════════════════════════════════════════════════════════
    // FIELDS
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Цель атаки (может быть null если цель исчезла до завершения атаки). */
    @Nullable
    private final Entity target;

    /**
     * Фаза события.
     * <ul>
     *   <li>{@code true} — PRE (до атаки, cancellable)</li>
     *   <li>{@code false} — POST (после атаки, не cancellable)</li>
     * </ul>
     *
     * <p>1:1: {@code EventAttack.isPre()} в оригинале.</p>
     */
    private final boolean pre;

    /**
     * Точка попадания (hitPos).
     *
     * <p>Рассчитывается в миксине:
     * если {@code crosshairTarget} — EntityHitResult на {@code target},
     * берётся {@code ehr.getPos()}; иначе — {@code target.getPos() + (0, height/2, 0)}.</p>
     */
    @NotNull
    private final Vec3d hitPos;

    /** Флаг отмены (только PRE может быть реально отменён). */
    private boolean cancelled;

    // ═══════════════════════════════════════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Создаёт AttackEvent.
     *
     * @param target цель атаки (может быть null)
     * @param pre    true = PRE (до атаки), false = POST (после)
     * @param hitPos точка попадания, не null
     */
    public AttackEvent(@Nullable Entity target, boolean pre, @NotNull Vec3d hitPos) {
        this.target   = target;
        this.pre      = pre;
        this.hitPos   = hitPos;
        this.cancelled = false;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // GETTERS (1:1 с оригиналом EventAttack)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Возвращает цель атаки.
     *
     * <p>1:1: {@code EventAttack.getTarget()}</p>
     *
     * @return Entity или null
     */
    @Nullable
    public Entity getTarget() {
        return target;
    }

    /**
     * Проверяет, является ли это PRE-событием (до атаки).
     *
     * <p>1:1: {@code EventAttack.isPre()}</p>
     *
     * @return true если PRE (отменяемое), false если POST
     */
    public boolean isPre() {
        return pre;
    }

    /**
     * Возвращает точку попадания.
     *
     * <p>1:1: {@code EventAttack.getHitPos()}</p>
     *
     * @return Vec3d, не null
     */
    @NotNull
    public Vec3d getHitPos() {
        return hitPos;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // CANCELLABLE EVENT (от CancellableEvent)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * {@inheritDoc}
     *
     * <p>Имеет смысл только для PRE-событий.
     * POST-события технически cancellable через интерфейс, но отмена не даст эффекта.</p>
     */
    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    /** {@inheritDoc} */
    @Override
    public void cancel() {
        this.cancelled = true;
    }
}
