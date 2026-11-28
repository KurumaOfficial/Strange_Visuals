package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.AvatarAnimation;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.HudOverlays;
import dev.kuruma.api.client.LookCapture;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.PlayerDecorations;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.features.visuals.emote.EmoteLibrary;
import dev.kuruma.features.visuals.emote.EmotePlayer;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import org.lwjgl.glfw.GLFW;

/**
 * Local emotes: holding the key opens a wheel of the chosen emotes, letting it go plays the one
 * the cursor points at on one's own player. Only this client sees it; nothing is sent.
 *
 * <p>The emote stops when it ends (one that does not loop), and when the player dies, is hurt,
 * turns invisible without armour, swims, glides, is inside a block, attacks or uses an item,
 * jumps or sneaks, or walks more than three blocks from where it started. From the first-person
 * view the camera turns to face the player while it plays, unless free look is held, and goes
 * back afterwards.
 */
public final class EmotesFeature extends Feature
    implements AvatarAnimation, PlayerDecorations.Decoration, HudOverlays.Overlay, LookCapture {

    /** The shipped emotes, in the source's catalogue order. */
    public enum Choice {
        MOG, NOWKIE, TOPLESS, SCUBA, FLOSS, GRIDDY, TWERK, SQUATKICK, ORANGEJUSTICE, GANGNAM, CRYING, SIXSEVEN, LDANCE,
        HYPE;

        String key() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    private static final double WANDER_SQUARED = 3.0 * 3.0;

    private final KeyBindSetting key = settings().keyBind("key", GLFW.GLFW_KEY_B);
    private final MultiSelectSetting<Choice> wheel = settings().multiSelect("wheel", Choice.class,
        Arrays.asList(Choice.values()), Arrays.asList(Choice.values()).subList(0, 7));
    private final FloatSetting volume = settings().floating("volume", 1.0f, 0.0f, 1.0f, 2);
    private final BooleanSetting faceCamera = settings().bool("facecamera", true);

    private final EmotePlayer player = new EmotePlayer();
    private EmoteLibrary library;
    private Overrides overrides;
    private PlayerDecorations decorations;
    private HudOverlays overlays;
    private LocalizationService localization;
    private ClientTheme theme;
    private boolean held;
    private CameraType previousCamera;

    public EmotesFeature() {
        super("emotes", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        if (library == null) {
            library = EmoteLibrary.load();
        }
        overrides = services.require(Overrides.class);
        decorations = services.require(PlayerDecorations.class);
        overlays = services.require(HudOverlays.class);
        localization = services.require(LocalizationService.class);
        theme = services.require(ClientTheme.class);
        overrides.set(OverrideSlots.AVATAR_ANIMATION, this);
        decorations.add(this);
        overlays.add(this);
        held = false;
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        stop();
        player.wheel().reset();
        if (overrides != null) {
            overrides.clear(OverrideSlots.AVATAR_ANIMATION);
            releaseCursor();
        }
        if (decorations != null) {
            decorations.remove(this);
        }
        if (overlays != null) {
            overlays.remove(this);
        }
        overrides = null;
        decorations = null;
        overlays = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer self = minecraft.player;
        if (self == null || minecraft.level == null) {
            stop();
            player.wheel().reset();
            releaseCursor();
            held = false;
            return;
        }
        boolean down = key.isDown(minecraft.getWindow()) && minecraft.screen == null;
        if (down && !held && !player.wheel().isOpen() && overrides.get(OverrideSlots.LOOK_CAPTURE) == null) {
            openWheel(self);
        } else if (!down && held && player.wheel().isOpen()) {
            releaseCursor();
            EmoteLibrary.Emote picked = player.wheel().close(EmotePlayer.millis());
            if (picked != null) {
                start(self, picked);
            }
        }
        held = down;
        if (player.playing() != null && (player.finished() || interrupted(minecraft, self))) {
            stop();
        }
    }

    private void openWheel(LocalPlayer self) {
        List<EmoteLibrary.Emote> chosen = new java.util.ArrayList<>();
        List<String> names = new java.util.ArrayList<>();
        for (Choice choice : wheel.value().selected()) {
            EmoteLibrary.Emote emote = library.emote(choice.key());
            if (emote != null) {
                chosen.add(emote);
                names.add(localization.get("emote.kuruma." + choice.key()));
            }
        }
        if (chosen.isEmpty()) {
            self.displayClientMessage(Component.literal(localization.get("message.emotes.none")), true);
            return;
        }
        player.wheel().open(chosen, names, localization.get("message.emotes.pick"), EmotePlayer.millis());
        overrides.set(OverrideSlots.LOOK_CAPTURE, this);
    }

    private void releaseCursor() {
        if (overrides != null && overrides.get(OverrideSlots.LOOK_CAPTURE) == this) {
            overrides.clear(OverrideSlots.LOOK_CAPTURE);
        }
    }

    private void start(LocalPlayer self, EmoteLibrary.Emote emote) {
        if (!visible(self)) {
            self.displayClientMessage(Component.literal(localization.get("message.emotes.invisible")), true);
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (player.playing() == null && faceCamera.get() && overrides.get(OverrideSlots.FREE_LOOK) == null
            && minecraft.options.getCameraType() == CameraType.FIRST_PERSON) {
            previousCamera = CameraType.FIRST_PERSON;
            minecraft.options.setCameraType(CameraType.THIRD_PERSON_FRONT);
        }
        player.start(emote, self.position(), volume.get());
    }

    private void stop() {
        if (player.playing() == null) {
            return;
        }
        player.stop();
        Minecraft minecraft = Minecraft.getInstance();
        if (previousCamera != null && overrides != null && overrides.get(OverrideSlots.FREE_LOOK) == null
            && minecraft.options.getCameraType() == CameraType.THIRD_PERSON_FRONT) {
            minecraft.options.setCameraType(previousCamera);
        }
        previousCamera = null;
    }

    private boolean interrupted(Minecraft minecraft, LocalPlayer self) {
        if (self.isDeadOrDying() || self.hurtTime > 0 || !visible(self) || self.isSwimming() || self.isFallFlying()
            || self.isInWall() || minecraft.options.keyAttack.isDown() || minecraft.options.keyUse.isDown()
            || self.input.keyPresses.jump() || self.input.keyPresses.shift()) {
            return true;
        }
        var from = player.origin();
        double dx = self.getX() - from.x;
        double dz = self.getZ() - from.z;
        return dx * dx + dz * dz > WANDER_SQUARED;
    }

    /** Visible, or wearing armour that shows where the player is. */
    static boolean visible(LocalPlayer self) {
        return !self.isInvisible() || !self.getItemBySlot(EquipmentSlot.HEAD).isEmpty()
            || !self.getItemBySlot(EquipmentSlot.CHEST).isEmpty() || !self.getItemBySlot(EquipmentSlot.LEGS).isEmpty()
            || !self.getItemBySlot(EquipmentSlot.FEET).isEmpty();
    }

    @Override
    public boolean animates(LivingEntityRenderState state) {
        LocalPlayer self = Minecraft.getInstance().player;
        return player.playing() != null && self != null && state instanceof AvatarRenderState avatar
            && avatar.id == self.getId();
    }

    @Override
    public void pose(HumanoidRenderState state, HumanoidModel<?> model) {
        if (state instanceof AvatarRenderState avatar) {
            player.poseParts(library, avatar, model);
        }
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state, PlayerModel model) {
        if (!state.isInvisible && animates(state)) {
            player.submit(library, pose, collector, light, state);
        }
    }

    @Override
    public void render(GuiGraphics graphics) {
        player.wheel().render(graphics, theme, EmotePlayer.millis());
    }

    @Override
    public void turn(double yawDelta, double pitchDelta) {
        player.wheel().turn(yawDelta, pitchDelta);
    }
}
