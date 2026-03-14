/**
 * Стек scissor-областей для GUI-рендеринга.
 *
 * <p>Утилита уровня rendering-base: может использоваться любой темой (GUI/HUD),
 * которая имеет зависимость от {@code holo_rendering}.</p>
 *
 * <p>Порт поведения {@code ScissorManager} из оригинального Holo_Visuals.</p>
 *
 * <h2>Контракт вызова</h2>
 * <pre>
 * ScissorStack.push(context, x, y, width, height);
 * try {
 *     // ... рендер ...
 * } finally {
 *     ScissorStack.pop(context);
 * }
 * </pre>
 *
 * <p><b>Вложенность:</b> каждый {@link #push} пересекает новую область с текущей верхней.
 * Это гарантирует, что дочерний scissor не выйдет за пределы родительского.</p>
 *
 * <p><b>КРИТИЧНО:</b> перед каждым изменением scissor-состояния вызывается
 * {@code context.draw()} для флаша накопленного батча. Это необходимо потому, что
 * Minecraft использует отложенный рендеринг (VertexConsumerProvider.Immediate):
 * все вершины накапливаются в батч и отправляются в GPU позже. Без флаша вершины,
 * добавленные ДО scissor.push(), будут отрендерены с НОВЫМ scissor при следующем
 * флаше (например, при cursor-blink через context.fill()), что приводит к неправильному
 * клиппингу (иконка Home, кнопки Friends/Config исчезают при мигании курсора).</p>
 *
 * <p><b>Thread-safety:</b> Стек — static, используется только на render-потоке.
 * Не использовать из других потоков.</p>
 *
 * @author Kuruma (перенесён из holo_gui_theme_1, Сессия 27 · 2026-03-05; флаш-фикс Сессия 28)
 * @since 4.0.0
 */
package Holo.Project.rendering.util;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.ArrayDeque;
import java.util.Deque;

public final class ScissorStack {

    private static final Deque<Scissor> STACK = new ArrayDeque<>();

    private ScissorStack() {
    }

    /**
     * Помещает новый scissor-регион на стек.
     *
     * <p>Перед изменением GL scissor вызывает {@code context.draw()} для флаша
     * накопленного MC батча. Это гарантирует, что ранее добавленные вершины
     * (до этого push) рендерятся с ТЕКУЩИМ scissor, а не с новым.</p>
     *
     * <p>Если стек не пуст, новый регион пересекается с предыдущим верхним.
     * Это предотвращает выход дочернего scissor за пределы родительского.</p>
     *
     * @param context DrawContext текущего кадра (для флаша батча и матрицы)
     * @param x       левая координата (GUI-space)
     * @param y       верхняя координата (GUI-space)
     * @param width   ширина области
     * @param height  высота области
     */
    public static void push(DrawContext context, float x, float y, float width, float height) {
        // Флаш накопленного батча ПЕРЕД изменением scissor.
        // Без этого вершины от предыдущих draw-вызовов будут отрендерены с НОВЫМ scissor.
        context.draw();

        Matrix4f matrix = context.getMatrices().peek().getPositionMatrix();
        Vector3f pos = matrix.transformPosition(x, y, 0.0f, new Vector3f());
        Vector3f scale = matrix.getScale(new Vector3f());
        Vector3f size = scale.mul(width, height, 0.0f);

        Scissor next = new Scissor();
        if (!STACK.isEmpty()) {
            Scissor prev = STACK.peek();
            double intersectX = Math.max(prev.x, pos.x);
            double intersectY = Math.max(prev.y, pos.y);
            double intersectWidth = Math.min(prev.x + prev.width, pos.x + size.x) - intersectX;
            double intersectHeight = Math.min(prev.y + prev.height, pos.y + size.y) - intersectY;
            next.set(intersectX, intersectY, intersectWidth, intersectHeight);
        } else {
            next.set(pos.x, pos.y, size.x, size.y);
        }

        STACK.push(next);
        applyScissor(next);
    }

    /**
     * Снимает верхний scissor-регион со стека.
     *
     * <p>Перед восстановлением предыдущего scissor вызывает {@code context.draw()}
     * для флаша батча. Это гарантирует, что вершины внутри текущего scissor
     * рендерятся с ним, а не с восстановленным родительским.</p>
     *
     * <p>Если после pop стек пуст — scissor полностью отключается.
     * Иначе восстанавливается предыдущий регион.</p>
     *
     * <p><b>ВАЖНО:</b> вызывать строго после парного {@link #push}.
     * Вызов без парного push — no-op (безопасно).</p>
     *
     * @param context DrawContext текущего кадра (для флаша батча)
     */
    public static void pop(DrawContext context) {
        if (STACK.isEmpty()) {
            return;
        }

        // Флаш ПЕРЕД восстановлением scissor: вершины накопленные внутри этого scissor
        // должны рендериться с ним, а не с родительским.
        context.draw();

        STACK.pop();
        if (STACK.isEmpty()) {
            RenderSystem.disableScissor();
        } else {
            applyScissor(STACK.peek());
        }
    }

    private static void applyScissor(Scissor scissor) {
        MinecraftClient mc = MinecraftClient.getInstance();
        double scale = mc.getWindow().getScaleFactor();
        int x = (int) Math.round(scissor.x * scale);
        int y = (int) Math.round(mc.getWindow().getHeight() - (scissor.y * scale + scissor.height * scale));
        int width = (int) Math.round(scissor.width * scale);
        int height = (int) Math.round(scissor.height * scale);
        RenderSystem.enableScissor(x, y, width, height);
    }

    private static final class Scissor {
        int x;
        int y;
        int width;
        int height;

        void set(double x, double y, double width, double height) {
            this.x = Math.max(0, (int) Math.round(x));
            this.y = Math.max(0, (int) Math.round(y));
            this.width = Math.max(0, (int) Math.round(width));
            this.height = Math.max(0, (int) Math.round(height));
        }
    }
}
