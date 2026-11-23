package validation;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.text.Text;
import net.minecraft.util.math.RotationAxis;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.api.accessors.ICharacterRenderState;
import ru.method.linkenvisuals.cosmetics.model.CosmeticProfile;
import ru.method.linkenvisuals.cosmetics.model.CosmeticSlot;
import ru.method.linkenvisuals.cosmetics.preview.CosmeticPreviewState;
import ru.method.linkenvisuals.screen.settings.GraphicsSettings;
import ru.method.linkenvisuals.screen.settings.SettingsHubScreen;

import java.util.Map;

/** Opt-in development integration test. Included only by validation.init.gradle. */
public final class ClientSmoke implements ClientModInitializer {
    private int ticks;
    private Screen studio;
    private PingSmoke ping;

    @Override public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getOverlay() != null) return;
            try {
                if (++ticks == 40) {
                    studio = new Studio();
                    client.setScreen(studio);
                }
                if (ticks == 70) screenshot(client, "rudy-validation.png");
                if (ticks == 80) {
                    Screen screen = GraphicsSettings.create(new SettingsHubScreen(null));
                    boolean sodium = Boolean.getBoolean("validation.sodium");
                    if (sodium != screen.getClass().getName().startsWith("net.caffeinemc.mods.sodium"))
                        throw new AssertionError("Sodium screen not selected: " + screen.getClass());
                    client.setScreen(screen);
                    if (sodium) testSodiumApply(screen);
                    LinkenVisuals.LOGGER.info("[Validation] Graphics screen opened: {}", screen.getClass().getName());
                }
                if (ticks == 100) screenshot(client, "sodium-validation.png");
                if (ticks == 110) {
                    ping = new PingSmoke();
                    client.setScreen(ping.screen);
                    ping.begin();
                }
                if (ticks == 170) ping.timeout();
                if (ticks == 190) {
                    if (!ping.stalledClosed.get()) throw new AssertionError("Timed-out socket was not closed");
                    LinkenVisuals.LOGGER.info("[Validation] PASS: character render, held items, attachments, Sodium apply/restore, status/pong, timeout/socket cleanup");
                    client.scheduleStop();
                }
            } catch (Throwable failure) {
                LinkenVisuals.LOGGER.error("[Validation] FAILED", failure);
                client.scheduleStop();
            }
        });
    }

    private static void testSodiumApply(Screen screen) throws Exception {
        var field = screen.getClass().getDeclaredField("pages"); field.setAccessible(true);
        var pages = (java.util.List<?>) field.get(screen);
        if (pages.size() < 4) throw new AssertionError("Sodium pages missing");
        Object performance = pages.get(2);
        for (Object option : (java.util.List<?>) performance.getClass().getMethod("getOptions").invoke(performance)) {
            var type = Class.forName("net.caffeinemc.mods.sodium.client.gui.options.Option");
            Object original = type.getMethod("getValue").invoke(option);
            if (!(original instanceof Boolean value)) continue;
            var apply = screen.getClass().getDeclaredMethod("applyChanges"); apply.setAccessible(true);
            try {
                type.getMethod("setValue", Object.class).invoke(option, !value);
                if (!(Boolean) type.getMethod("hasChanged").invoke(option)) throw new AssertionError("Sodium option did not change");
                apply.invoke(screen);
                if ((Boolean) type.getMethod("hasChanged").invoke(option)) throw new AssertionError("Sodium apply did not commit");
            } finally {
                type.getMethod("setValue", Object.class).invoke(option, value);
                apply.invoke(screen);
            }
            LinkenVisuals.LOGGER.info("[Validation] Sodium performance option changed, applied and restored");
            return;
        }
        throw new AssertionError("No Sodium performance toggle found");
    }

    private static void screenshot(MinecraftClient client, String name) throws Exception {
        try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) {
            java.nio.file.Path out = client.runDirectory.toPath().resolve("validation").resolve(name);
            java.nio.file.Files.createDirectories(out.getParent());
            image.writeTo(out);
        }
    }

    private static final class Studio extends Screen {
        final PlayerEntityRenderer renderer;
        Studio() throws Exception {
            super(Text.literal("Rudy integration validation"));
            var field = net.minecraft.client.render.entity.EntityRenderDispatcher.class.getDeclaredField("modelRenderers");
            field.setAccessible(true);
            renderer = (PlayerEntityRenderer) ((Map<?, ?>) field.get(MinecraftClient.getInstance().getEntityRenderDispatcher()))
                    .get(SkinTextures.Model.WIDE);
        }

        @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
            context.fill(0, 0, width, height, 0xFF343842);
            context.drawTextWithShadow(textRenderer, "Rudy / idle - walk - crouch / sword + shield / halo + wings", 12, 12, 0xFFFFFFFF);
            for (int i = 0; i < 3; i++) drawPlayer(context, i);
        }

        private void drawPlayer(DrawContext context, int pose) {
            PlayerEntityRenderState state = new PlayerEntityRenderState();
            state.skinTextures = DefaultSkinHelper.getSkinTextures(java.util.UUID.fromString("00000000-0000-0000-0000-000000000001"));
            ((ICharacterRenderState) state).linkenvisuals$setRudy(true);
            state.name = "validation";
            state.baseScale = state.ageScale = 1;
            state.limbFrequency = pose == 1 ? 1.7f : 0f;
            state.limbAmplitudeMultiplier = pose == 1 ? .7f : 0f;
            state.isInSneakingPose = pose == 2;
            state.rightArmPose = BipedEntityModel.ArmPose.ITEM;
            state.leftArmPose = BipedEntityModel.ArmPose.ITEM;
            client.getItemModelManager().update(state.rightHandItemState, new ItemStack(Items.DIAMOND_SWORD),
                    ModelTransformationMode.THIRD_PERSON_RIGHT_HAND, false, null, null, 0);
            client.getItemModelManager().update(state.leftHandItemState, new ItemStack(Items.SHIELD),
                    ModelTransformationMode.THIRD_PERSON_LEFT_HAND, true, null, null, 0);
            var profile = new CosmeticProfile().with(CosmeticSlot.CHARACTER, "character_rudy")
                    .with(CosmeticSlot.HAT, "hat_halo").with(CosmeticSlot.WINGS, "wings_angel");
            CosmeticPreviewState.begin(new CosmeticPreviewState.Snapshot(profile, CosmeticSlot.CHARACTER,
                    pose == 1, 1f, pose == 1 ? 1f : 0f, .05f, true));
            var matrices = context.getMatrices();
            matrices.push();
            try {
                float size = Math.min(width / 7f, height / 3f);
                matrices.translate(width * (pose + .5f) / 3f, height * .8f, 200);
                matrices.scale(size, size, -size);
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(180));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(pose == 1 ? 130 : 180));
                var buffers = client.getBufferBuilders().getEntityVertexConsumers();
                renderer.render(state, matrices, buffers, 0xF000F0);
                buffers.draw();
                // PlayerEntityRenderer reuses one model for multiple players. Verify no character pivots leak.
                renderer.getModel().setAngles(new PlayerEntityRenderState());
                if (Math.abs(renderer.getModel().rightArm.pivotY - 2f) > .001f)
                    throw new AssertionError("Rudy arm pivot leaked into the next vanilla player");
            } finally { matrices.pop(); CosmeticPreviewState.end(); }
        }
    }
}
