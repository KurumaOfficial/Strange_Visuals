package ru.method.linkenvisuals.utils.render;

import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.DisplayEntityRenderer;
import net.minecraft.client.render.entity.state.TextDisplayEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.api.events.impl.EventRenderWorld;

import java.util.ArrayList;
import java.util.List;

/**
 * Отложенный рендер ников-голограмм (text display). Ванильный порядок отрисовки не сортирует
 * полупрозрачный текст голограмм против сущностей/блок-энтити: попав в буфер раньше шалкера или
 * таблички, текст закрашивался ими, даже с see-through-слоем (тот не пишет глубину). Поэтому
 * ваниль-рендер голограмм отменяется ({@code TextDisplayRendererMixin}), а сами они рисуются здесь —
 * в мировой фазе мода, ПОСЛЕ всего мира, тем же рендерером в тот же Immediate с немедленным flush.
 */
public final class HologramLateRenderer {

    /** true — идёт наш повторный рендер: перехват в миксине пропускает вызов (защита от рекурсии). */
    public static volatile boolean replaying;

    private static final int QUEUE_CAP = 512;
    private static final List<Entry> QUEUE = new ArrayList<>();
    private static boolean loggedActive;

    private record Entry(DisplayEntityRenderer.TextDisplayEntityRenderer renderer,
                         TextDisplayEntityRenderState state,
                         Matrix4f pose, Matrix3f normal, int light, float progress) {
    }

    public static void queue(DisplayEntityRenderer.TextDisplayEntityRenderer renderer,
                             TextDisplayEntityRenderState source, MatrixStack matrices, int light, float progress) {
        // Стейт у диспетчера ОДИН на тип рендерера и мутируется под каждую сущность — копируем поля,
        // которые читает render (data/textLines — иммутабельные записи, ссылки безопасны).
        TextDisplayEntityRenderState copy = new TextDisplayEntityRenderState();
        copy.data = source.data;
        copy.textLines = source.textLines;
        // ClickGui-фаза не постит EventRenderWorld — не даём очереди расти бесконечно.
        if (QUEUE.size() >= QUEUE_CAP) {
            QUEUE.clear();
        }
        QUEUE.add(new Entry(renderer, copy,
                new Matrix4f(matrices.peek().getPositionMatrix()),
                new Matrix3f(matrices.peek().getNormalMatrix()),
                light, progress));
        if (!loggedActive) {
            loggedActive = true;
            LinkenVisuals.LOGGER.info("[HologramLateRenderer] активен — голограммы рисуются поверх мира");
        }
    }

    @EventHandler
    public void onRenderWorld(EventRenderWorld event) {
        flush();
    }

    private static void flush() {
        if (QUEUE.isEmpty()) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        VertexConsumerProvider.Immediate vcp = mc.getBufferBuilders().getEntityVertexConsumers();
        replaying = true;
        try {
            for (Entry entry : QUEUE) {
                MatrixStack stack = new MatrixStack();
                stack.peek().getPositionMatrix().set(entry.pose());
                stack.peek().getNormalMatrix().set(entry.normal());
                entry.renderer().render(entry.state(), stack, vcp, entry.light(), entry.progress());
            }
            vcp.draw();
        } catch (Exception e) {
            LinkenVisuals.LOGGER.error("[HologramLateRenderer] ошибка отложенного рендера:", e);
        } finally {
            replaying = false;
            QUEUE.clear();
        }
    }
}
