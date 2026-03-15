/**
 * Mixin для ClientPlayerInteractionManager — перехват атаки игрока.
 *
 * <p>Публикует {@link AttackEvent} дважды для каждого вызова {@code attackEntity}:</p>
 * <ol>
 *   <li><b>PRE</b> (HEAD, cancellable) — до нанесения урона.
 *       Если отменён → атака блокируется через {@code ci.cancel()}.</li>
 *   <li><b>POST</b> (RETURN) — после завершения атаки.</li>
 * </ol>
 *
 * <h2>Подписчики AttackEvent:</h2>
 * <ul>
 *   <li>F046 HitSoundsFeature — кастомные звуки удара</li>
 *   <li>F040 HitBubblesFeature (будущее)</li>
 *   <li>F041 HitParticlesFeature (будущее)</li>
 * </ul>
 *
 * <h2>Оригинальный mixin (1:1):</h2>
 * <pre>
 *   {@literal @}Inject(method = "attackEntity", at = {@literal @}At("HEAD"), cancellable = true)
 *   private void onAttackEntityPre(PlayerEntity player, Entity target, CallbackInfo ci) {
 *       Vec3d hitPos = getHitPosition(target);
 *       EventAttack event = new EventAttack(target, true, hitPos);
 *       EventManager.callEvent(event);
 *       if (event.isCancelled()) ci.cancel();
 *   }
 *
 *   {@literal @}Inject(method = "attackEntity", at = {@literal @}At("RETURN"))
 *   private void onAttackEntityPost(PlayerEntity player, Entity target, CallbackInfo ci) {
 *       Vec3d hitPos = getHitPosition(target);
 *       EventAttack event = new EventAttack(target, false, hitPos);
 *       EventManager.callEvent(event);
 *   }
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.event.EventBus;
import Holo.Project.api.event.events.AttackEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class MixinClientPlayerInteractionManager {

    // ─── Shadow ───────────────────────────────────────────────────────────────────

    /**
     * Клиент — нужен для {@code crosshairTarget}.
     *
     * <p>1:1: {@code @Shadow @Final private MinecraftClient client} из оригинала.</p>
     */
    @Shadow
    @Final
    private MinecraftClient client;

    // ═══════════════════════════════════════════════════════════════════════════════
    // INJECT: HEAD (PRE, cancellable)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Перехват атаки до нанесения урона (PRE).
     *
     * <p>1:1 с оригиналом — {@code onAttackEntityPre}.</p>
     *
     * @param player  атакующий игрок
     * @param target  цель атаки
     * @param ci      callback (ci.cancel() блокирует атаку)
     */
    @Inject(method = "attackEntity", at = @At("HEAD"), cancellable = true)
    private void holo$onAttackEntityPre(
        PlayerEntity player,
        Entity target,
        CallbackInfo ci
    ) {
        EventBus bus = holo$getEventBus();
        if (bus == null) return;

        Vec3d hitPos = holo$getHitPosition(target);
        AttackEvent event = new AttackEvent(target, true, hitPos);
        bus.publish(event);

        // 1:1: if (event.isCancelled()) ci.cancel();
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // INJECT: RETURN (POST)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Перехват атаки после нанесения урона (POST).
     *
     * <p>1:1 с оригиналом — {@code onAttackEntityPost}.</p>
     *
     * @param player  атакующий игрок
     * @param target  цель атаки
     * @param ci      callback (не отменяется)
     */
    @Inject(method = "attackEntity", at = @At("RETURN"))
    private void holo$onAttackEntityPost(
        PlayerEntity player,
        Entity target,
        CallbackInfo ci
    ) {
        EventBus bus = holo$getEventBus();
        if (bus == null) return;

        Vec3d hitPos = holo$getHitPosition(target);
        AttackEvent event = new AttackEvent(target, false, hitPos);
        bus.publish(event);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Получает EventBus через HoloCoreAccessor.
     *
     * @return EventBus или null если core не инициализирован
     */
    @Unique
    @Nullable
    private EventBus holo$getEventBus() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return null;
        return core.events();
    }

    /**
     * Рассчитывает точку попадания.
     *
     * <p>1:1 с оригинальным {@code getHitPosition(Entity target)}:</p>
     * <ol>
     *   <li>Если {@code client.crosshairTarget} является {@code EntityHitResult}
     *       для данной {@code target} — берётся {@code ehr.getPos()}.</li>
     *   <li>Иначе — центр цели: {@code target.getPos() + (0, height/2, 0)}.</li>
     * </ol>
     *
     * @param target цель атаки
     * @return Vec3d точки попадания, не null
     */
    @Unique
    @NotNull
    private Vec3d holo$getHitPosition(@NotNull Entity target) {
        HitResult hr = client.crosshairTarget;
        if (hr != null && hr.getType() == HitResult.Type.ENTITY) {
            EntityHitResult ehr = (EntityHitResult) hr;
            if (ehr.getEntity() == target) {
                return ehr.getPos();
            }
        }
        // Fallback — центр bbox цели
        return target.getPos().add(0.0, target.getHeight() / 2.0, 0.0);
    }
}
