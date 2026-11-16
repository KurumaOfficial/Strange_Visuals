package dev.kuruma.core.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.PlayerDecorations;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Runs the player decorations in order; one that fails is reported and removed. */
public final class PlayerDecorationDispatcher implements PlayerDecorations {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/player-decorations");

    private final List<Decoration> decorations = new CopyOnWriteArrayList<>();

    @Override
    public void add(Decoration decoration) {
        decorations.add(Objects.requireNonNull(decoration, "decoration"));
    }

    @Override
    public void remove(Decoration decoration) {
        decorations.remove(decoration);
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state, PlayerModel model) {
        for (Decoration decoration : decorations) {
            long started = dev.kuruma.core.perf.Timings.start();
            try {
                pose.pushPose();
                decoration.submit(pose, collector, light, state, model);
            } catch (RuntimeException e) {
                LOGGER.error("A player decoration failed and is removed", e);
                decorations.remove(decoration);
            } finally {
                pose.popPose();
            }
            dev.kuruma.core.perf.Timings.end("player/decorations", started);
        }
    }
}
