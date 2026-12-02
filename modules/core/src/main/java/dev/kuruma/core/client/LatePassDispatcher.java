package dev.kuruma.core.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import dev.kuruma.api.client.LatePasses;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.core.feature.FeatureFailures;
import java.util.EnumMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Runs the late world passes stage by stage; one that fails is no longer called and its feature is turned off (ADR-0146). */
public final class LatePassDispatcher implements LatePasses {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/late-pass");
    private static final Stage[] STAGES = Stage.values();

    private final Map<Stage, OwnedListeners<WorldRender.DepthEffect>> passes = new EnumMap<>(Stage.class);
    private final int[] counts = new int[STAGES.length];
    private final String[] timings = new String[STAGES.length];

    public LatePassDispatcher(FeatureFailures failures) {
        for (Stage stage : STAGES) {
            passes.put(stage, new OwnedListeners<>(failures, "late pass", LOGGER));
            timings[stage.ordinal()] = "world/late-" + stage.name().toLowerCase(java.util.Locale.ROOT);
        }
    }

    @Override
    public void add(Stage stage, WorldRender.DepthEffect pass) {
        if (find(pass) != null) {
            return;
        }
        passes.get(stage).add(pass);
        counts[stage.ordinal()]++;
    }

    @Override
    public void remove(WorldRender.DepthEffect pass) {
        Stage stage = find(pass);
        if (stage != null) {
            passes.get(stage).remove(pass);
            counts[stage.ordinal()]--;
        }
    }

    private Stage find(WorldRender.DepthEffect pass) {
        for (Stage stage : STAGES) {
            if (counts[stage.ordinal()] > 0) {
                for (WorldRender.DepthEffect added : passes.get(stage)) {
                    if (added == pass) {
                        return stage;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public boolean wanted(Stage stage) {
        return counts[stage.ordinal()] > 0;
    }

    @Override
    public void run(RenderTarget target, float far, float yaw, float pitch) {
        for (Stage stage : STAGES) {
            if (counts[stage.ordinal()] == 0) {
                continue;
            }
            OwnedListeners<WorldRender.DepthEffect> stagePasses = passes.get(stage);
            for (WorldRender.DepthEffect pass : stagePasses) {
                long started = dev.kuruma.core.perf.Timings.start();
                try {
                    pass.render(target, far, yaw, pitch);
                } catch (RuntimeException e) {
                    counts[stage.ordinal()]--;
                    stagePasses.fail(pass, e);
                }
                dev.kuruma.core.perf.Timings.end(timings[stage.ordinal()], started);
            }
        }
    }
}
