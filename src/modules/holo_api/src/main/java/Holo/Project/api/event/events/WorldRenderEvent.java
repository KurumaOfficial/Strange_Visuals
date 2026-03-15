/**
 * WorldRenderEvent — событие рендера мира (3D).
 *
 * <p>Публикуется из {@code MixinGameRenderer.hookWorldRender} непосредственно
 * перед рендером рук игрока (до {@code renderHand}), пока GL-состояние
 * мирового рендера ещё активно (projection + modelView матрицы установлены).</p>
 *
 * <h2>1:1 с оригиналом (WorldRenderEvent):</h2>
 * <ul>
 *   <li>Поле {@code stack} — MatrixStack текущего мирового пространства</li>
 *   <li>Поле {@code tickDelta} — интерполяция тика (0.0..1.0)</li>
 * </ul>
 *
 * <h2>Подписчики (в RECODE):</h2>
 * <ul>
 *   <li>F040 HitBubblesFeature — 3D-пузыри при ударе</li>
 *   <li>F041 HitParticlesFeature (будущее)</li>
 *   <li>F039 AmbientParticlesFeature (будущее)</li>
 *   <li>F042 TotemParticlesFeature (будущее)</li>
 * </ul>
 *
 * <h2>Последовательность вызовов в MixinGameRenderer:</h2>
 * <pre>
 *   1. core.events().publish(new WorldRenderEvent(stack, tickDelta));
 *      → все фичи добавляют draw-команды в Render3DUtil очереди
 *   2. Render3DUtil.onWorldRender();
 *      → все накопленные команды флашатся одним батчем
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.event.events;

import Holo.Project.api.event.Event;
import net.minecraft.client.util.math.MatrixStack;

public final class WorldRenderEvent implements Event {

    // ═══════════════════════════════════════════════════════════════════════════════
    // FIELDS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * MatrixStack текущего мирового пространства.
     *
     * <p>1:1: {@code WorldRenderEvent.getStack()} из оригинала.
     * Содержит трансформацию камера-мир.</p>
     */
    private final MatrixStack stack;

    /**
     * Частичный тик (интерполяция).
     *
     * <p>1:1: {@code WorldRenderEvent.getPartialTicks()} из оригинала.</p>
     */
    private final float tickDelta;

    // ═══════════════════════════════════════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════════════════════════════════════

    public WorldRenderEvent(MatrixStack stack, float tickDelta) {
        this.stack = stack;
        this.tickDelta = tickDelta;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ACCESSORS
    // ═══════════════════════════════════════════════════════════════════════════════

    public MatrixStack getStack() {
        return stack;
    }

    /** 1:1: оригинал getPartialTicks() */
    public float getTickDelta() {
        return tickDelta;
    }
}
