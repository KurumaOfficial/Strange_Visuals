package dev.kuruma.core.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.PlayerDecorations;
import dev.kuruma.core.feature.FeatureFailures;
import java.util.List;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Runs the player decorations in order; one that fails is no longer called and its feature is turned off (ADR-0146). */
public final class PlayerDecorationDispatcher implements PlayerDecorations {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/player-decorations");

    private final OwnedListeners<Decoration> decorations;

    public PlayerDecorationDispatcher(FeatureFailures failures) {
        this.decorations = new OwnedListeners<>(failures, "player decoration", LOGGER);
    }

    @Override
    public void add(Decoration decoration) {
        decorations.add(decoration);
    }

    @Override
    public void remove(Decoration decoration) {
        decorations.remove(decoration);
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state, PlayerModel model) {
        for (Decoration decoration : decorations) {
            long started = dev.kuruma.core.perf.Timings.start();
            pose.pushPose();
            PoseStack.Pose mark = pose.last();
            try {
                decoration.submit(pose, collector, light, state, model);
            } catch (RuntimeException e) {
                decorations.fail(decoration, e);
            }
            PoseGuard.restore(pose, mark, LOGGER);
            dev.kuruma.core.perf.Timings.end("player/decorations", started);
        }
    }
}
