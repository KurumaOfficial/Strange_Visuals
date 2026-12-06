package dev.kuruma.hooks;

import dev.kuruma.api.client.ClientInput;
import dev.kuruma.api.client.ClientTick;
import dev.kuruma.api.client.Consumptions;
import dev.kuruma.api.client.ItemPickups;
import dev.kuruma.api.client.OverrideSlot;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.OverrideSlots.TabView;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.hud.HudSurface;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.start.StartScreens;
import dev.kuruma.hooks.mixin.ChatScreenAccessor;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;
import org.joml.Matrix4f;

/**
 * The single crossing from vanilla into the runtime.
 *
 * <p>Mixins stay one line long and call this class; everything here checks the runtime once and
 * forwards. Before the runtime is ready the hooks are inert, which is what keeps the early loading
 * screens from touching half-built services.
 */
public final class RuntimeBridge {

    private static final NameFilter NAMES = new NameFilter();
    private static final Style4TabView STYLE4_TAB = new Style4TabView();
    private static final dev.kuruma.render.menu.HandLayoutEditor HAND_EDITOR = new dev.kuruma.render.menu.HandLayoutEditor();

    static {
        dev.kuruma.render.Fonts.textFilter(RuntimeBridge::filterText);
        dev.kuruma.render.Fonts.textFilterState(() -> override(OverrideSlots.NAME_PROTECT));
    }

    private RuntimeBridge() {
    }

    public static boolean hideVanillaOverlay(OverlayEffect effect) {
        OverrideSlots.HiddenOverlays overlays = override(OverrideSlots.HIDDEN_OVERLAYS);
        return overlays != null && overlays.effects().contains(effect);
    }

    /** Whether the world pass leaves out {@code entity}, a dying body a feature draws itself (ADR-0493). */
    public static boolean hiddenBody(net.minecraft.world.entity.Entity entity) {
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity living) || !living.isDeadOrDying()) {
            return false;
        }
        OverrideSlots.HiddenBodies bodies = override(OverrideSlots.HIDDEN_BODIES);
        return bodies != null && bodies.hidden(entity);
    }

    /** Lets features draw into the world; once per frame from the main pass. */
    public static void renderWorld(com.mojang.blaze3d.vertex.PoseStack pose,
                                   net.minecraft.client.renderer.MultiBufferSource.BufferSource buffers,
                                   net.minecraft.client.renderer.culling.Frustum frustum) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        var services = KurumaRuntime.services();
        var overrides = services.require(Overrides.class);
        var fogBlur = overrides.get(OverrideSlots.FOG_BLUR);
        var renderer = minecraft.gameRenderer;
        var camera = renderer.getMainCamera();
        if (fogBlur != null && !Minecraft.useShaderTransparency() && !renderer.isPanoramicMode()
            && !OverrideSlots.EffectLimits.of(overrides).skipScreenFilters()) {
            fogBlur.render(minecraft.getMainRenderTarget(), renderer.getDepthFar(), camera.yRot(), camera.xRot());
        }
        var world = services.require(dev.kuruma.api.client.WorldRender.class);
        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        if (world.deferred() && lateStageRuns(minecraft)) {
            // Fog Blur blurs the world in the late stage and the mod's own drawing is to stay sharp (ADR-0379):
            // the frame is noted here and drawn after the blur.
            dev.kuruma.render.frame.DeferredWorld.instance().fog();
            world.hold(camera.position(), frustum, partialTick);
        } else {
            world.render(pose, buffers, camera.position(), frustum, partialTick);
        }
        OverrideSlots.DownpourLook rain = overrides.get(OverrideSlots.DOWNPOUR_LOOK);
        if (rain != null && minecraft.level != null) {
            dev.kuruma.render.Style8Downpour.draw(pose, buffers, camera.position(), rain, rainLevel(minecraft.level));
        }
    }

    /**
     * How hard it pours as the player sees it: the local weather chosen, else the level's own; 0 to 1. Zero while
     * the chosen weather is snow: the eighth style's rain is rain, snow stays vanilla's.
     */
    private static float rainLevel(net.minecraft.client.multiplayer.ClientLevel level) {
        OverrideSlots.WeatherLevels weather = VisualWeatherEnvironment.active(level);
        if (weather == null) {
            return level.getRainLevel(1.0F);
        }
        return weather.snow() ? 0.0F : weather.precipitation();
    }

    /** Whether the shader weather is chosen: it draws the drops where they land itself, so vanilla's splash particles stay out (ADR-0369). */
    public static boolean shaderWeather() {
        return KurumaRuntime.isReady() && Minecraft.getInstance().level != null && override(OverrideSlots.SHADER_WEATHER) != null;
    }

    /** Whether the shader weather's own cloud deck covers the sky: vanilla's clouds are not drawn then (ADR-0369). */
    public static boolean shaderWeatherClouds() {
        return dev.kuruma.render.weather.ShaderWeather.ownsClouds();
    }

    /** Whether the eighth style's rain stands in for vanilla's precipitation now (ADR-0290): chosen, and not snow. */
    public static boolean ownDownpour() {
        Minecraft minecraft = Minecraft.getInstance();
        if (KurumaRuntime.isReady() && minecraft.level != null && override(OverrideSlots.SHADER_WEATHER) != null) {
            // The shader weather draws rain and snow both (ADR-0369).
            return true;
        }
        if (!KurumaRuntime.isReady() || override(OverrideSlots.DOWNPOUR_LOOK) == null || minecraft.level == null) {
            return false;
        }
        OverrideSlots.WeatherLevels weather = VisualWeatherEnvironment.active(minecraft.level);
        return weather == null || !weather.snow();
    }

    /** Adds death effect models and the worn companion to the current entity pass. */
    public static void submitDeathEffect(com.mojang.blaze3d.vertex.PoseStack pose,
                                         net.minecraft.client.renderer.state.CameraRenderState camera,
                                         net.minecraft.client.renderer.SubmitNodeCollector collector) {
        var effect = override(OverrideSlots.DEATH_EFFECT_MODEL);
        if (effect != null) {
            effect.submit(pose, camera, collector);
        }
        var companion = override(OverrideSlots.COMPANION_MODEL);
        if (companion != null) {
            companion.submit(pose, camera, collector);
        }
    }

    /** Tells the client of a totem pop; {@code true} when vanilla's totem particles are to be left out. */
    public static boolean totemPopped(net.minecraft.world.entity.Entity entity) {
        return KurumaRuntime.isReady()
            && KurumaRuntime.services().require(dev.kuruma.api.client.TotemPops.class).pop(entity);
    }

    /** Reports a confirmed local ground-item pickup before vanilla shrinks its world stack. */
    public static void itemPickup(int collectorId, int itemId, int amount) {
        if (!KurumaRuntime.isReady() || amount <= 0) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player != null && minecraft.level != null && player.getId() == collectorId
            && minecraft.level.getEntity(itemId) instanceof ItemEntity item) {
            KurumaRuntime.services().require(ItemPickups.class).pickedUp(player, item.getItem(), amount);
        }
    }

    /** Hands the projection service the matrices the world is about to be drawn with. */
    public static void worldMatrices(org.joml.Matrix4f view, org.joml.Matrix4f projection) {
        dev.kuruma.render.frame.FrameDepth.beginFrame();
        dev.kuruma.render.frame.FrameScratch.endFrame();
        dev.kuruma.render.frame.NoiseAtlas.beginFrame();
        if (KurumaRuntime.isReady()) {
            if (KurumaRuntime.services().require(dev.kuruma.api.client.WorldRender.class).deferred()) {
                dev.kuruma.render.frame.DeferredWorld.instance().matrices(view, projection);
            }
            dev.kuruma.render.PlayerOutlineEffect.beginFrame();
            dev.kuruma.render.ProceduralSky.worldProjection(projection);
            var rings = override(OverrideSlots.TARGET_RINGS);
            if (rings != null) {
                rings.beginFrame();
                dev.kuruma.render.TargetRingsEffect.beginFrame(view, projection,
                    net.minecraft.client.Minecraft.getInstance().gameRenderer.getMainCamera().position());
            }
            dev.kuruma.render.PlayerBoneEffect.worldFrame(true);
            KurumaRuntime.services().require(dev.kuruma.api.client.WorldProjection.class)
                .frame(view, projection, net.minecraft.client.Minecraft.getInstance().gameRenderer.getMainCamera().position());
        }
    }

    /** Paints the procedural sky over vanilla's sky disc, when a feature sets one of the sixth style's. */
    public static void drawSkyShader() {
        dev.kuruma.api.client.SkyShader sky = override(OverrideSlots.SKY_SHADER);
        if (sky != null && !sky.replacesSky()) {
            dev.kuruma.api.client.SkyShader.Style8 style8 = sky.style8();
            if (style8 != null) {
                dev.kuruma.render.ProceduralSky.drawStyle8(style8.look(), sky.advance(), style8.opacity(), style8.stars(),
                    style8.scale(), style8.rgb());
            } else {
                dev.kuruma.render.ProceduralSky.draw(sky.mode(), sky.advance());
            }
        }
    }

    /**
     * Whether the sky shader painted over vanilla's sky has a sun of its own (the sixth style's Sunset): vanilla then leaves
     * out its sun, moon, stars and sunrise glow, which stood beside the shader's sun (ADR-0496).
     */
    public static boolean skyShaderOwnsSun() {
        dev.kuruma.api.client.SkyShader sky = override(OverrideSlots.SKY_SHADER);
        return sky != null && !sky.replacesSky() && sky.style8() == null
            && dev.kuruma.render.ProceduralSky.ownsSun(sky.mode());
    }

    /** Whether the eighth style's sky is painted: vanilla then leaves out its sunrise glow and the dark disc (ADR-0216). */
    public static boolean style8SkyActive() {
        dev.kuruma.api.client.SkyShader sky = override(OverrideSlots.SKY_SHADER);
        return sky != null && sky.style8() != null;
    }

    /**
     * Paints one of the seventh style's skies instead of vanilla's sky pass, when a feature sets
     * one (ADR-0211); {@code true} when it was painted and vanilla's pass is to be skipped. The
     * weather levels are those the world shows, the local weather's included; a fog set by the fog
     * feature lends the horizon its colour, unless that fog is removed or keeps vanilla's colour.
     */
    public static boolean replaceSky(net.minecraft.client.renderer.state.SkyRenderState state) {
        dev.kuruma.api.client.SkyShader sky = override(OverrideSlots.SKY_SHADER);
        net.minecraft.client.Minecraft minecraft = net.minecraft.client.Minecraft.getInstance();
        net.minecraft.client.multiplayer.ClientLevel level = minecraft.level;
        if (sky == null || !sky.replacesSky() || level == null) {
            return false;
        }
        float partialTick = minecraft.gameRenderer.getMainCamera().getPartialTickTime();
        OverrideSlots.WeatherLevels weather = VisualWeatherEnvironment.active(level);
        float thunder = weather == null ? level.getThunderLevel(partialTick) : weather.thunder();
        OverrideSlots.FogValue fog = override(OverrideSlots.FOG);
        boolean coloured = fog != null && fog.style6() != OverrideSlots.FogValue.Style6.CLEAR
            && (fog.style6() == OverrideSlots.FogValue.Style6.NONE || fog.color() >>> 24 != 0);
        return dev.kuruma.render.Style7Sky.draw(sky.mode(), sky.advance(), state.skyColor, state.sunAngle,
            1.0f - state.rainBrightness, thunder, coloured ? fog.color() : state.skyColor,
            coloured ? sky.fogStrength() : 0.0f);
    }

    /** The world, the hand and the entity outlines of this frame are on the screen. */
    public static void worldFinished() {
        dev.kuruma.api.client.HandItemLayers layers = override(OverrideSlots.HAND_ITEM_LAYERS);
        if (layers != null) {
            layers.worldFinished();
        }
    }

    /** Offers a command about to be sent to the client's own commands; {@code true} when one answered it. */
    public static boolean clientCommand(String command) {
        return KurumaRuntime.isReady()
            && KurumaRuntime.services().require(dev.kuruma.api.client.ClientCommands.class).handle(command);
    }

    /**
     * The client commands' syntax when {@code typed} is on its way to one ({@code .name ...}), for
     * the chat's suggestions; {@code null} otherwise, and the game's commands answer.
     */
    public static com.mojang.brigadier.CommandDispatcher<net.minecraft.commands.SharedSuggestionProvider> clientCommandSyntax(String typed) {
        if (!KurumaRuntime.isReady()) {
            return null;
        }
        dev.kuruma.api.client.ClientCommands commands = KurumaRuntime.services().require(dev.kuruma.api.client.ClientCommands.class);
        return commands.claims(typed) ? commands.syntax() : null;
    }

    /** The background to draw behind {@code name} in the player list, or 0 for none. */
    public static int tabFriendBackground(String name) {
        Integer color = override(dev.kuruma.api.client.OverrideSlots.TAB_FRIEND_BACKGROUND);
        return color != null && color != 0 && KurumaRuntime.services().require(dev.kuruma.api.client.Friends.class).isFriend(name)
            ? color : 0;
    }

    /** Tells the crystal look, if any, that an end crystal left the world. */
    public static void crystalRemoved(net.minecraft.world.entity.Entity crystal) {
        dev.kuruma.api.client.CrystalLook look = override(dev.kuruma.api.client.OverrideSlots.CRYSTAL_LOOK);
        if (look != null) {
            look.removed(crystal);
        }
    }

    /** Draws the chat translator's bar over the chat line. */
    public static void translatorBar(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, int width, int height,
                                     String typed) {
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(dev.kuruma.api.client.ChatTranslation.class)
                .drawBar(graphics, mouseX, mouseY, width, height, typed);
        }
    }

    /** A press on the chat screen; whether the translator's bar took it. */
    public static boolean translatorClick(double mouseX, double mouseY, int button, int width, int height, String typed) {
        return KurumaRuntime.isReady() && KurumaRuntime.services().require(dev.kuruma.api.client.ChatTranslation.class)
            .clickBar(mouseX, mouseY, button, width, height, typed);
    }

    /** A key on the chat screen; whether the translator took it. */
    public static boolean translatorKey(int key, boolean control) {
        return KurumaRuntime.isReady() && KurumaRuntime.services().require(dev.kuruma.api.client.ChatTranslation.class)
            .key(key, control);
    }

    /** A message sent from the chat line; whether the translator took it. */
    public static boolean translatorSend(String message, boolean addToHistory) {
        return KurumaRuntime.isReady() && KurumaRuntime.services().require(dev.kuruma.api.client.ChatTranslation.class)
            .send(message, addToHistory);
    }

    /** Tells the client of a message added to the chat. */
    public static void chatReceived(net.minecraft.network.chat.Component message, boolean signed, boolean tagged) {
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(dev.kuruma.api.client.ChatMessages.class).dispatch(message, signed, tagged);
        }
    }

    /** Tells the client the local player jumped. */
    public static void jumped() {
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(dev.kuruma.api.client.Jumps.class).jumped();
        }
    }

    /** Captures a local consumable's name before vanilla can replace the stack. */
    public static Runnable prepareConsumption(LivingEntity user, ItemStack stack) {
        if (!(user instanceof LocalPlayer player) || Minecraft.getInstance().player != player || !KurumaRuntime.isReady()) {
            return null;
        }
        Consumptions consumptions = KurumaRuntime.services().require(Consumptions.class);
        if (!consumptions.hasListeners()) {
            return null;
        }
        Consumptions.Kind kind = switch (stack.getUseAnimation()) {
            case EAT -> Consumptions.Kind.FOOD;
            case DRINK -> Consumptions.Kind.DRINK;
            default -> null;
        };
        if (kind == null) {
            return null;
        }
        var name = stack.getHoverName();
        return () -> consumptions.finished(player, kind, name);
    }

    /** The glint pipeline's colour modulator, multiplied by the Glint colour when one is set. */
    public static org.joml.Vector4f glintColor(com.mojang.blaze3d.pipeline.RenderPipeline pipeline, org.joml.Vector4f color) {
        if (pipeline == net.minecraft.client.renderer.RenderPipelines.GLINT) {
            dev.kuruma.api.client.OverrideSlots.GlintLook look = override(dev.kuruma.api.client.OverrideSlots.GLINT);
            if (look != null) {
                color.mul(look.red(), look.green(), look.blue(), 1.0f);
            }
        }
        return color;
    }

    /**
     * Before a glint draw opens its render pass: loads the Glint texture if it is not loaded yet,
     * since loading uploads to the GPU, which is not allowed while a pass is open.
     */
    public static void prepareGlint(com.mojang.blaze3d.pipeline.RenderPipeline pipeline) {
        if (pipeline == net.minecraft.client.renderer.RenderPipelines.GLINT) {
            dev.kuruma.api.client.OverrideSlots.GlintLook look = override(dev.kuruma.api.client.OverrideSlots.GLINT);
            if (look != null) {
                Minecraft.getInstance().getTextureManager().getTexture(look.texture());
            }
        }
    }

    /** The texture a glint draw samples: the Glint texture (loaded by {@link #prepareGlint}) when one is set. */
    public static com.mojang.blaze3d.textures.GpuTextureView glintTexture(com.mojang.blaze3d.pipeline.RenderPipeline pipeline,
                                                                         com.mojang.blaze3d.textures.GpuTextureView view) {
        if (pipeline != net.minecraft.client.renderer.RenderPipelines.GLINT) {
            return view;
        }
        dev.kuruma.api.client.OverrideSlots.GlintLook look = override(dev.kuruma.api.client.OverrideSlots.GLINT);
        return look == null ? view : Minecraft.getInstance().getTextureManager().getTexture(look.texture()).getTextureView();
    }

    private static int glintShaderMode;
    private static com.mojang.blaze3d.buffers.GpuBufferSlice glintBlock;

    /**
     * Before a glint draw opens its render pass: when the glint is drawn by its own shader, writes the
     * shader's block (an upload, not allowed while a pass is open) and sets the mode: 1 replaces vanilla's
     * pipeline, 2 is drawn over it, 0 leaves the draw alone.
     */
    public static void prepareGlintShader(net.minecraft.client.renderer.rendertype.RenderType type) {
        glintShaderMode = 0;
        glintBlock = null;
        if (type.pipeline() != net.minecraft.client.renderer.RenderPipelines.GLINT) {
            return;
        }
        dev.kuruma.api.client.OverrideSlots.GlintShaderLook look = override(dev.kuruma.api.client.OverrideSlots.GLINT_SHADER);
        if (look == null) {
            return;
        }
        boolean item = type == net.minecraft.client.renderer.rendertype.RenderTypes.glint()
            || type == net.minecraft.client.renderer.rendertype.RenderTypes.glintTranslucent();
        glintBlock = dev.kuruma.render.GlintShader.write(look.colorA(), look.colorB(), look.mode(), look.pattern(),
            look.speed(), look.scale(), look.brightness(), dev.kuruma.render.GlintShader.texels(item));
        glintShaderMode = look.overVanilla() ? 2 : 1;
    }

    /** What {@link #prepareGlintShader} decided for the draw in progress. */
    public static int glintShaderMode() {
        return glintShaderMode;
    }

    /** The shader's block for the draw in progress. */
    public static com.mojang.blaze3d.buffers.GpuBufferSlice glintBlock() {
        return glintBlock;
    }

    /** Whether every piece of gear with durability glints, as the glint shader's look asks. */
    public static boolean glintsWithoutEnchantments(net.minecraft.world.item.ItemStack stack) {
        if (!stack.isDamageableItem()) {
            return false;
        }
        dev.kuruma.api.client.OverrideSlots.GlintShaderLook look = override(dev.kuruma.api.client.OverrideSlots.GLINT_SHADER);
        return look != null && look.allGear();
    }

    /** The glint pattern's scale, multiplied by the Glint spread when one is set. */
    public static float glintScale(float scale) {
        dev.kuruma.api.client.OverrideSlots.GlintLook look = override(dev.kuruma.api.client.OverrideSlots.GLINT);
        return look == null ? scale : scale * look.scale();
    }

    /** Lets the client's decorations draw on one player. */
    public static void decoratePlayer(com.mojang.blaze3d.vertex.PoseStack pose,
                                      net.minecraft.client.renderer.SubmitNodeCollector collector, int light,
                                      net.minecraft.client.renderer.entity.state.AvatarRenderState state,
                                      net.minecraft.client.model.player.PlayerModel model) {
        if (KurumaRuntime.isReady()) {
            var services = KurumaRuntime.services();
            boolean doll = dev.kuruma.hooks.gui.CosmeticDoll.isDoll(state);
            services.require(dev.kuruma.api.client.Cosmetics.class).submit(doll, pose, collector, light, state, model);
            if (!doll) {
                services.require(dev.kuruma.api.client.PlayerDecorations.class).submit(pose, collector, light, state, model);
            }
        }
    }

    /** Whether a feature draws the block outline in vanilla's place. */
    public static boolean blockOutlineHidden() {
        return overridden(dev.kuruma.api.client.OverrideSlots.BLOCK_OUTLINE_HIDDEN);
    }

    /** Whether a feature set the switch {@code slot} on. */
    public static boolean overridden(OverrideSlot<Boolean> slot) {
        return Boolean.TRUE.equals(override(slot));
    }

    /** Reports an attack of the player, {@code before} it is sent or after. */
    public static void attack(net.minecraft.world.entity.Entity target, boolean before) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        dev.kuruma.api.client.Attacks attacks = KurumaRuntime.services().require(dev.kuruma.api.client.Attacks.class);
        if (before) {
            attacks.before(target);
        } else {
            attacks.after(target);
        }
    }

    /** How much louder or quieter {@code sound} is played; 1 unless a feature changes it. */
    public static float soundVolume(Identifier sound) {
        if (!Identifier.DEFAULT_NAMESPACE.equals(sound.getNamespace()) || !KurumaRuntime.isReady()) {
            return 1.0f;
        }
        Overrides overrides = KurumaRuntime.services().require(Overrides.class);
        if (sound.equals(SoundEvents.TOTEM_USE.location())) {
            Float totem = overrides.get(OverrideSlots.TOTEM_VOLUME);
            return totem == null ? 1.0f : totem;
        }
        var attack = overrides.get(OverrideSlots.ATTACK_VOLUMES);
        if (attack != null) {
            if (sound.equals(SoundEvents.PLAYER_ATTACK_STRONG.location()) || sound.equals(SoundEvents.PLAYER_ATTACK_WEAK.location())) {
                return attack.hit();
            }
            if (sound.equals(SoundEvents.PLAYER_ATTACK_SWEEP.location())) {
                return attack.sweep();
            }
            if (sound.equals(SoundEvents.PLAYER_ATTACK_CRIT.location())) {
                return attack.critical();
            }
            if (sound.equals(SoundEvents.PLAYER_ATTACK_KNOCKBACK.location())) {
                return attack.knockback();
            }
        }
        var world = overrides.get(OverrideSlots.WORLD_SOUND_VOLUMES);
        return world == null ? 1.0f : world.multiplier(sound.getPath());
    }

    /** {@code text} with protected names replaced; the same object when nothing is protected. */
    public static CharSequence filterText(CharSequence text) {
        return NAMES.apply(text, override(OverrideSlots.NAME_PROTECT));
    }

    public static FormattedCharSequence filterGlyphs(FormattedCharSequence text) {
        return NAMES.apply(text, override(OverrideSlots.NAME_PROTECT));
    }

    /** Returns the displayed chat text, keeping the EditBox value available to vanilla. */
    public static String maskChatInput(EditBox input, String value) {
        return isProtectedChatInput(input) ? AuthInputMask.mask(value) : value;
    }

    public static boolean hideAuthSuggestions(EditBox input) {
        return isProtectedChatInput(input) && AuthInputMask.protects(input.getValue());
    }

    private static boolean isProtectedChatInput(EditBox input) {
        OverrideSlots.NameProtectValue protection = override(OverrideSlots.NAME_PROTECT);
        return protection != null && protection.maskAuth()
            && Minecraft.getInstance().screen instanceof ChatScreen screen
            && ((ChatScreenAccessor) screen).kuruma$input() == input;
    }

    /** Runs one client tick. Called at the end of every vanilla client tick. */
    public static void tick() {
        net.minecraft.client.multiplayer.ServerData server = Minecraft.getInstance().getCurrentServer();
        if (server != null) {
            lastServer = server;
        }
        if (Minecraft.getInstance().level == null) {
            dev.kuruma.render.frame.FrameDepth.releaseAll();
            dev.kuruma.render.frame.FrameScratch.releaseAll();
            dev.kuruma.render.frame.NoiseAtlas.releaseAll();
        }
        if (!KurumaRuntime.isReady()) {
            return;
        }
        KurumaRuntime.services().require(ClientTick.class).tick();
    }

    /**
     * Forwards a key press.
     *
     * @return whether the runtime acted on the press and vanilla must ignore it
     */
    public static boolean press(int code) {
        if (!KurumaRuntime.isReady()) {
            return false;
        }
        return KurumaRuntime.services().require(ClientInput.class).pressed(code);
    }

    /**
     * The screen to show in place of {@code screen}: the chosen start screen style's main menu for
     * vanilla's title screen and its pause menu for vanilla's pause menu with buttons (ADR-0170);
     * otherwise {@code screen} itself.
     */
    public static net.minecraft.client.gui.screens.Screen startScreen(net.minecraft.client.gui.screens.Screen screen) {
        StartScreens start = startScreens();
        if (start == null || screen == null) {
            return screen;
        }
        net.minecraft.client.gui.screens.Screen replacement = null;
        if (screen instanceof net.minecraft.client.gui.screens.TitleScreen) {
            replacement = start.titleScreen();
        } else if (screen instanceof net.minecraft.client.gui.screens.PauseScreen pause && pause.showsPauseMenu()) {
            replacement = start.pauseScreen();
        } else if (screen instanceof net.minecraft.client.gui.screens.DisconnectedScreen disconnected) {
            replacement = disconnectScreen(start, disconnected);
        } else {
            replacement = start.replacement(screen);
        }
        return replacement == null ? screen : replacement;
    }

    /** The server the player was last connected to; what the lost-connection screen's "join again" joins. */
    private static net.minecraft.client.multiplayer.ServerData lastServer;

    /** The chosen style's lost-connection screen for vanilla's {@code disconnected}, or {@code null}. */
    private static net.minecraft.client.gui.screens.Screen disconnectScreen(StartScreens start,
        net.minecraft.client.gui.screens.DisconnectedScreen disconnected) {
        var accessor = (dev.kuruma.hooks.mixin.DisconnectedScreenAccessor) disconnected;
        net.minecraft.client.gui.screens.Screen parent = accessor.kuruma$parent();
        boolean toServerList = parent instanceof net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
        Minecraft minecraft = Minecraft.getInstance();
        net.minecraft.client.multiplayer.ServerData server = toServerList ? lastServer : null;
        Runnable back = () -> minecraft.setScreen(parent);
        Runnable reconnect = server == null ? null : () -> net.minecraft.client.gui.screens.ConnectScreen.startConnecting(parent,
            minecraft, net.minecraft.client.multiplayer.resolver.ServerAddress.parseString(server.ip), server, false, null);
        return start.disconnectScreen(disconnected.getTitle(), accessor.kuruma$details().reason(), toServerList, back, reconnect);
    }

    /** The start screen choice, or {@code null} before the runtime is ready. */
    public static StartScreens startScreens() {
        if (!KurumaRuntime.isReady()) {
            return null;
        }
        return KurumaRuntime.services().get(StartScreens.class).orElse(null);
    }

    /** The value overriding {@code slot}, or {@code null} while vanilla's applies or the runtime is not ready. */
    public static <T> T override(OverrideSlot<T> slot) {
        if (!KurumaRuntime.isReady()) {
            return null;
        }
        return KurumaRuntime.services().require(Overrides.class).get(slot);
    }

    /**
     * Lays a dropped item flat at the physics scale, spinning flat by 24 degrees a tick while in
     * the air, when item physics is on.
     */
    public static void layItemFlat(com.mojang.blaze3d.vertex.PoseStack pose, float ageInTicks, boolean onGround) {
        Float scale = override(dev.kuruma.api.client.OverrideSlots.ITEM_PHYSICS);
        if (scale == null) {
            return;
        }
        pose.scale(scale, scale, scale);
        pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90.0f));
        if (!onGround) {
            pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(ageInTicks * 24.0f));
        }
    }

    /** The swayed view, reused every frame (P-15): the world pass reads it only within its frame. */
    private static final Matrix4f SWAYED_VIEW = new Matrix4f();

    /**
     * The world's view matrix with the view sway applied, or {@code view} itself when there is none.
     * Feeds the sway this frame's camera direction.
     */
    public static Matrix4f swayView(net.minecraft.client.Camera camera, net.minecraft.client.DeltaTracker delta, Matrix4f view) {
        dev.kuruma.api.client.ViewSway sway = override(dev.kuruma.api.client.OverrideSlots.VIEW_SWAY);
        if (sway == null) {
            return view;
        }
        net.minecraft.client.CameraType type = net.minecraft.client.Minecraft.getInstance().options.getCameraType();
        sway.update(camera.yRot(), camera.xRot(), delta.getGameTimeDeltaPartialTick(true), !type.isFirstPerson(),
            type.isMirrored(), override(dev.kuruma.api.client.OverrideSlots.FREE_LOOK) != null);
        Matrix4f swayed = SWAYED_VIEW.set(view);
        sway.applyToWorld(swayed);
        return swayed;
    }

    /**
     * Draws the item highlight's tint under the item a container slot is about to draw (ADR-0160):
     * after the slot's drag marker and before the item, its decorations and the hover highlight.
     */
    public static void highlightSlotItem(net.minecraft.client.gui.GuiGraphics graphics,
                                         net.minecraft.world.item.ItemStack stack, int x, int y) {
        dev.kuruma.api.hud.ItemHighlightView highlights = override(dev.kuruma.api.client.OverrideSlots.ITEM_HIGHLIGHTS);
        if (highlights != null) {
            dev.kuruma.render.hud.SlotHighlight.underSlot(graphics, highlights, stack, x, y, System.currentTimeMillis());
        }
    }

    /**
     * The light that bursts from a clicked slot (ADR-0193): a round glow from the slot's centre,
     * 8 units growing by 13 as it runs, in the accent lightened a quarter, its alpha 150 fading as
     * the square of what is left.
     */
    public static void slotBurst(net.minecraft.client.gui.GuiGraphics graphics, float centerX, float centerY, float run) {
        float left = 1.0f - run;
        int alpha = Math.round(150 * left * left);
        int accent = KurumaRuntime.services().require(dev.kuruma.api.client.ClientTheme.class).accent();
        dev.kuruma.render.Draw.radialGlow(graphics, centerX, centerY, 8.0f + run * 13.0f,
            alpha << 24 | dev.kuruma.render.HsvColor.lighten(accent & 0xFFFFFF, 0.25f) & 0xFFFFFF);
    }

    /** Draws the item preview over a container screen, if one is set. */
    public static void renderItemPreview(net.minecraft.client.gui.GuiGraphics graphics, net.minecraft.world.inventory.Slot hovered,
                                         int mouseX, int mouseY) {
        dev.kuruma.api.client.ItemPreview preview = override(dev.kuruma.api.client.OverrideSlots.ITEM_PREVIEW);
        if (preview != null) {
            preview.render(graphics, hovered != null && hovered.hasItem() ? hovered.getItem()
                : net.minecraft.world.item.ItemStack.EMPTY, mouseX, mouseY);
        }
    }

    /** Lets the arm pose override pose a humanoid model's arms after vanilla. */
    public static void poseArms(net.minecraft.client.renderer.entity.state.HumanoidRenderState state,
                                net.minecraft.client.model.geom.ModelPart rightArm,
                                net.minecraft.client.model.geom.ModelPart leftArm) {
        dev.kuruma.api.client.ArmPose pose = override(dev.kuruma.api.client.OverrideSlots.ARM_POSE);
        if (pose != null) {
            pose.pose(state, rightArm, leftArm);
        }
    }

    /** Lets the body pose (ADR-0474) pose a humanoid model's parts, after the arm pose and before animations. */
    public static void poseBody(net.minecraft.client.renderer.entity.state.HumanoidRenderState state,
                                net.minecraft.client.model.HumanoidModel<?> model) {
        dev.kuruma.api.client.BodyPose pose = override(dev.kuruma.api.client.OverrideSlots.BODY_POSE);
        if (pose != null) {
            pose.pose(state, model);
        }
        if (character(state)) {
            dev.kuruma.api.client.AvatarCharacter figure = override(dev.kuruma.api.client.OverrideSlots.AVATAR_CHARACTER);
            if (figure != null) {
                figure.pose(state, model);
            }
        }
    }

    /** Whether the character override (ADR-0482) draws the player of {@code state}; asked once, as the state is extracted. */
    public static boolean replacedByCharacter(net.minecraft.client.renderer.entity.state.AvatarRenderState state, boolean doll) {
        dev.kuruma.api.client.AvatarCharacter figure = override(dev.kuruma.api.client.OverrideSlots.AVATAR_CHARACTER);
        return figure != null && figure.replaces(state, doll);
    }

    /** Whether {@code state} was extracted as a player drawn as a character: vanilla leaves out its body, armour and cape. */
    public static boolean character(net.minecraft.client.renderer.entity.state.LivingEntityRenderState state) {
        return state instanceof CharacterRenderState figure && figure.kuruma$character();
    }

    /** Hips of a player model above its feet, in blocks once the model's own scale is applied (12 of 24 texels × 0.9375 scale, measured from the model's top). */
    private static final float HIP_HEIGHT = (1.501f - 0.75f) * 0.9375f;
    private static final org.joml.Quaternionf LEAN = new org.joml.Quaternionf();

    /**
     * Leans the player of {@code state} forward about the hips by the body pose's angle (ADR-0474). Called right after
     * the body is turned, before the model is flipped into its own space, so a lean forward is a negative turn about x.
     */
    public static void leanBody(net.minecraft.client.renderer.entity.state.AvatarRenderState state,
                                com.mojang.blaze3d.vertex.PoseStack pose) {
        dev.kuruma.api.client.BodyPose body = override(dev.kuruma.api.client.OverrideSlots.BODY_POSE);
        if (body == null) {
            return;
        }
        float lean = body.lean(state);
        if (lean != 0.0f) {
            pose.translate(0.0f, HIP_HEIGHT, 0.0f);
            pose.mulPose(LEAN.rotationX(-lean));
            pose.translate(0.0f, -HIP_HEIGHT, 0.0f);
        }
    }

    /** Lets a playing animation pose the model's parts, after vanilla and the arm pose. */
    public static void animateParts(net.minecraft.client.renderer.entity.state.HumanoidRenderState state,
                                    net.minecraft.client.model.HumanoidModel<?> model) {
        dev.kuruma.api.client.AvatarAnimation animation = override(dev.kuruma.api.client.OverrideSlots.AVATAR_ANIMATION);
        if (animation != null && animation.animates(state)) {
            animation.pose(state, model);
        }
    }

    /** Whether a feature draws this model's animation itself, so vanilla leaves out its body and held items. */
    public static boolean animated(net.minecraft.client.renderer.entity.state.LivingEntityRenderState state) {
        dev.kuruma.api.client.AvatarAnimation animation = override(dev.kuruma.api.client.OverrideSlots.AVATAR_ANIMATION);
        return animation != null && animation.animates(state);
    }

    /** Whether the item preview replaces the tooltip of the hovered slot's stack. */
    public static boolean previewReplacesTooltip(net.minecraft.world.inventory.Slot hovered) {
        dev.kuruma.api.client.ItemPreview preview = override(dev.kuruma.api.client.OverrideSlots.ITEM_PREVIEW);
        return preview != null && hovered != null && hovered.hasItem() && preview.replacesTooltip(hovered.getItem());
    }

    /** The tint for a dropped item's block-entity model, set while that item is submitted; -1 for none. */
    private static int droppedTint = -1;

    /** Scales a dropped stack and remembers its tint for its model, as the item preview asks. */
    public static void beginDroppedItem(com.mojang.blaze3d.vertex.PoseStack pose, net.minecraft.world.item.ItemStack stack,
                                        boolean onGround) {
        dev.kuruma.api.client.ItemPreview preview = override(dev.kuruma.api.client.OverrideSlots.ITEM_PREVIEW);
        if (preview == null || stack == null || stack.isEmpty()) {
            droppedTint = -1;
            return;
        }
        float scale = preview.droppedScale(stack, onGround);
        if (scale != 1) {
            pose.scale(scale, scale, scale);
        }
        droppedTint = preview.droppedTint(stack, onGround);
    }

    /** Forgets the dropped item's tint once it is submitted. */
    public static void endDroppedItem() {
        droppedTint = -1;
    }

    /** The colour a shulker box model is submitted with: the dropped item's tint, or {@code color}. */
    public static int shulkerColor(int color) {
        return droppedTint == -1 ? color : droppedTint;
    }

    public static void updateTab(boolean visible) {
        var style4 = override(OverrideSlots.TAB_VIEW);
        STYLE4_TAB.update(visible, style4 == null ? 0 : style4.animationSpeed(), style4 == null ? 0 : System.nanoTime());
    }

    public static int tabPingWidth(List<PlayerInfo> players, boolean numeric) {
        int width = 13;
        if (numeric) {
            Font font = Minecraft.getInstance().font;
            for (PlayerInfo player : players) {
                width = Math.max(width, font.width(Style4TabView.ping(player.getLatency())) + 4);
            }
        }
        return width;
    }

    public static int tabColumnCount(int requested, int entries, int screenWidth, int cellWidth) {
        return Style4TabView.columnCount(requested, entries, screenWidth - 50, cellWidth);
    }

    public static boolean drawNumericPing(GuiGraphics graphics, int cellWidth, int x, int y, PlayerInfo player) {
        TabView style4 = override(OverrideSlots.TAB_VIEW);
        if (style4 == null || !style4.numericPing()) {
            return false;
        }
        Font font = Minecraft.getInstance().font;
        int latency = player.getLatency();
        String text = Style4TabView.ping(latency);
        graphics.drawString(font, text, x + cellWidth - font.width(text) - 1, y, Style4TabView.pingColor(latency));
        return true;
    }

    /** Applies the selected player-list animation. */
    public static void transformTab(org.joml.Matrix3x2f pose, int screenWidth) {
        TabView style4 = override(OverrideSlots.TAB_VIEW);
        if (style4 != null) {
            if (style4.animationSpeed() > 0) {
                pose.translate(0, STYLE4_TAB.offset());
            }
            return;
        }
        dev.kuruma.api.client.InterfaceMotion motion = override(dev.kuruma.api.client.OverrideSlots.INTERFACE_MOTION);
        if (motion != null) {
            motion.transformTab(pose, screenWidth);
        }
    }

    /** Applies the chat screen's motion, if any (BetterMinecraft). */
    public static void transformChat(org.joml.Matrix3x2f pose, int screenHeight) {
        dev.kuruma.api.client.InterfaceMotion motion = override(dev.kuruma.api.client.OverrideSlots.INTERFACE_MOTION);
        if (motion != null) {
            motion.transformChat(pose, screenHeight);
        }
    }

    /**
     * Whether the player list is still folding away after its key was let go; {@link #drawActiveTab}
     * then draws it only when vanilla would show it at all: on a server, with company, or with a list
     * objective.
     */
    public static boolean tabClosing() {
        dev.kuruma.api.client.InterfaceMotion motion = override(OverrideSlots.INTERFACE_MOTION);
        return motion != null && motion.tabClosing() && !Minecraft.getInstance().options.keyPlayerList.isDown();
    }

    public static boolean style4TabClosing() {
        TabView style4 = override(OverrideSlots.TAB_VIEW);
        return style4 != null && style4.animationSpeed() > 0 && STYLE4_TAB.closing();
    }

    public static void drawActiveTab(net.minecraft.client.gui.components.PlayerTabOverlay tab, GuiGraphics graphics) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null || minecraft.getConnection() == null) {
            return;
        }
        net.minecraft.world.scores.Scoreboard scoreboard = minecraft.level.getScoreboard();
        net.minecraft.world.scores.Objective objective = scoreboard.getDisplayObjective(net.minecraft.world.scores.DisplaySlot.LIST);
        if (minecraft.isLocalServer() && minecraft.getConnection().getListedOnlinePlayers().size() <= 1 && objective == null) {
            return;
        }
        graphics.nextStratum();
        tab.render(graphics, graphics.guiWidth(), scoreboard, objective);
    }

    /** How far a chat line sits left while sliding in (BetterMinecraft), 0 without the motion. */
    public static int chatLineOffset(net.minecraft.client.GuiMessage.Line line) {
        dev.kuruma.api.client.InterfaceMotion motion = override(dev.kuruma.api.client.OverrideSlots.INTERFACE_MOTION);
        if (motion == null) {
            return 0;
        }
        int age = Math.max(0, net.minecraft.client.Minecraft.getInstance().gui.getGuiTicks() - line.addedTime());
        return motion.chatLineOffset(line, age);
    }

    /** Tells the interface motion of the line a new message put at the bottom of the chat. */
    public static void chatLineAdded(net.minecraft.client.GuiMessage.Line line, int chatWidth) {
        dev.kuruma.api.client.InterfaceMotion motion = override(dev.kuruma.api.client.OverrideSlots.INTERFACE_MOTION);
        if (motion != null) {
            motion.chatLineAdded(line, chatWidth);
        }
    }

    /** Tells the interface motion that the chat screen has just been laid out. */
    public static void chatOpened() {
        dev.kuruma.api.client.InterfaceMotion motion = override(dev.kuruma.api.client.OverrideSlots.INTERFACE_MOTION);
        if (motion != null) {
            motion.chatOpened();
        }
    }

    /** How far below its place the chat input sits this frame, 0 without the motion. */
    public static int chatInputOffset() {
        dev.kuruma.api.client.InterfaceMotion motion = override(dev.kuruma.api.client.OverrideSlots.INTERFACE_MOTION);
        return motion == null ? 0 : motion.chatInputOffset();
    }

    /**
     * A camera environment value as features change it: the sky colour moved towards the
     * overriding one. Every other value passes unchanged.
     */
    public static Object environmentValue(net.minecraft.world.attribute.EnvironmentAttribute<?> attribute, Object value,
                                          net.minecraft.world.level.Level level, float partialTick) {
        if (attribute != net.minecraft.world.attribute.EnvironmentAttributes.SKY_COLOR || !(value instanceof Integer vanilla)) {
            return value;
        }
        dev.kuruma.api.client.OverrideSlots.SkyColorValue sky = override(dev.kuruma.api.client.OverrideSlots.SKY_COLOR);
        if (sky == null || sky.blend() <= 0) {
            return value;
        }
        double red = (sky.rgb() >> 16 & 0xFF) / 255.0;
        double green = (sky.rgb() >> 8 & 0xFF) / 255.0;
        double blue = (sky.rgb() & 0xFF) / 255.0;
        if (sky.weather() && level != null) {
            var weather = VisualWeatherEnvironment.active(level);
            float rain = weather == null ? level.getRainLevel(partialTick) : weather.rain();
            float thunder = weather == null ? level.getThunderLevel(partialTick) : weather.thunder();
            double darken = 1.0 - Math.min(0.45, rain * 0.24 + thunder * 0.20);
            red *= darken;
            green *= darken;
            blue *= darken;
        }
        float blend = Math.min(1, sky.blend());
        int r = channel((vanilla >> 16 & 0xFF) / 255.0, red, blend);
        int g = channel((vanilla >> 8 & 0xFF) / 255.0, green, blend);
        int b = channel((vanilla & 0xFF) / 255.0, blue, blend);
        return vanilla & 0xFF000000 | r << 16 | g << 8 | b;
    }

    private static int channel(double from, double to, float blend) {
        double value = from + (to - from) * blend;
        return (int) Math.round(Math.max(0, Math.min(1, value)) * 255);
    }

    /** Reports a time update from the server. Called after vanilla handles one. */
    public static void serverTime() {
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(dev.kuruma.api.client.ServerTimeUpdates.class).timeUpdate();
        }
    }

    /** Draws the HUD unless the player hid it (F1). Called at the end of vanilla's HUD. */
    public static void renderHud(GuiGraphics graphics) {
        if (!KurumaRuntime.isReady() || Minecraft.getInstance().options.hideGui) {
            return;
        }
        KurumaRuntime.services().require(HudSurface.class)
            .render(graphics, Minecraft.getInstance().screen instanceof net.minecraft.client.gui.screens.ChatScreen);
        KurumaRuntime.services().require(dev.kuruma.api.client.HudOverlays.class).render(graphics);
    }

    /**
     * Drags the held element; a drag ends as soon as the left button is up. Chat screen only.
     *
     * <p>The button is read from GLFW: vanilla's own left-button flag is only updated while no
     * screen is open, so in the chat screen it never changes (Fix/008).
     */
    public static void editHud(GuiGraphics graphics, int mouseX, int mouseY, boolean chatEmpty) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        var services = KurumaRuntime.services();
        HudSurface hud = services.require(HudSurface.class);
        Minecraft game = Minecraft.getInstance();
        long window = game.getWindow().handle();
        if (GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) != GLFW.GLFW_PRESS) {
            hud.release();
        }
        hud.renderLayoutEditor(graphics, mouseX, mouseY, game.hasAltDown());
        if (chatEmpty) {
            hud.renderEditorControls(graphics, mouseX, mouseY);
        }
        var transform = services.require(Overrides.class).get(OverrideSlots.HAND_TRANSFORM);
        if (chatEmpty && transform != null) {
            HAND_EDITOR.render(graphics, game, transform,
                services.require(dev.kuruma.api.localization.LocalizationService.class), mouseX, mouseY, true,
                services.require(dev.kuruma.api.client.ClientTheme.class).accent());
        } else {
            HAND_EDITOR.clear();
        }
    }

    /**
     * Offers a chat-screen click to the HUD.
     *
     * @return whether a HUD element was grabbed and the chat must ignore the click
     */
    public static boolean grabHud(double mouseX, double mouseY, int button, boolean chatEmpty) {
        return KurumaRuntime.isReady() && ((chatEmpty && HAND_EDITOR.press(mouseX, mouseY, button, Minecraft.getInstance().hasAltDown()))
            || KurumaRuntime.services().require(HudSurface.class).grab(mouseX, mouseY, button));
    }

    /** Offers a chat-screen key to the HUD editor (Ctrl+Z, Ctrl+Y); the chat input must be empty. */
    public static boolean hudKey(int key, boolean control, boolean shift) {
        return KurumaRuntime.isReady() && KurumaRuntime.services().require(HudSurface.class).key(key, control, shift);
    }

    /** Gives the current hand handle the vertical wheel before vanilla scrolls chat. */
    public static boolean scrollHand(double mouseX, double mouseY, double wheel) {
        Minecraft game = Minecraft.getInstance();
        return HAND_EDITOR.scroll(mouseX, mouseY, wheel, game.hasShiftDown(), game.hasControlDown(), game.hasAltDown());
    }

    /** Ends a drag when the chat screen closes. */
    public static void releaseHud() {
        HAND_EDITOR.clear();
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(HudSurface.class).release();
        }
    }

    /** The size items are drawn at; 1 before the runtime is ready. */
    public static float itemScale() {
        return KurumaRuntime.isReady() ? KurumaRuntime.services().require(HudSurface.class).itemScale() : 1.0f;
    }

    /** @return whether the item overlay drew the durability bar and vanilla must not */
    public static boolean decorateBar(GuiGraphics graphics, ItemStack stack, int x, int y) {
        return KurumaRuntime.isReady()
            && KurumaRuntime.services().require(HudSurface.class).decorateBar(graphics, stack, x, y);
    }

    /** @return whether the item overlay drew the count and vanilla must not */
    public static boolean decorateCount(GuiGraphics graphics, Font font, ItemStack stack, int x, int y, String text) {
        return KurumaRuntime.isReady()
            && KurumaRuntime.services().require(HudSurface.class).decorateCount(graphics, font, stack, x, y, text);
    }

    /** @return whether the item overlay drew the cooldown and vanilla must not */
    public static boolean decorateCooldown(GuiGraphics graphics, ItemStack stack, int x, int y) {
        if (!KurumaRuntime.isReady()) {
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        float progress = minecraft.player == null ? 0.0f : minecraft.player.getCooldowns()
            .getCooldownPercent(stack, minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(true));
        return KurumaRuntime.services().require(HudSurface.class).decorateCooldown(graphics, stack, x, y, progress);
    }

    // Inventory overlays (ADR-0019). The effect boxes are collected while vanilla draws them in
    // this frame of the survival inventory and handed over with the panel and the recipe book.
    private static final java.util.List<dev.kuruma.api.client.InventoryOverlays.Solid> INVENTORY_EFFECTS =
        new java.util.ArrayList<>();
    private static final int EFFECT_BOX_HEIGHT = 32;

    /** A new frame of the survival inventory begins: forget last frame's effect boxes. */
    public static void inventoryFrameStarted() {
        INVENTORY_EFFECTS.clear();
    }

    /** Vanilla drew a status effect box {@code width} wide at ({@code x}, {@code y}). */
    public static void inventoryEffectBox(int x, int y, int width) {
        INVENTORY_EFFECTS.add(new dev.kuruma.api.client.InventoryOverlays.Solid(x, y, x + width, y + EFFECT_BOX_HEIGHT));
    }

    /** Draws the inventory overlays over the survival inventory, which has just drawn itself. */
    public static void renderInventoryOverlays(net.minecraft.client.gui.screens.inventory.InventoryScreen screen,
                                               net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        java.util.List<dev.kuruma.api.client.InventoryOverlays.Solid> solids = new java.util.ArrayList<>();
        var panel = (dev.kuruma.hooks.mixin.AbstractContainerScreenAccessor) screen;
        solids.add(new dev.kuruma.api.client.InventoryOverlays.Solid(panel.kuruma$left(), panel.kuruma$top(),
            panel.kuruma$left() + panel.kuruma$imageWidth(), panel.kuruma$top() + panel.kuruma$imageHeight()));
        var book = ((dev.kuruma.hooks.mixin.AbstractRecipeBookScreenAccessor) screen).kuruma$recipeBook();
        if (book.isVisible()) {
            var origin = (dev.kuruma.hooks.mixin.RecipeBookComponentAccessor) book;
            int x = origin.kuruma$xOrigin();
            int y = origin.kuruma$yOrigin();
            solids.add(new dev.kuruma.api.client.InventoryOverlays.Solid(x, y,
                x + net.minecraft.client.gui.screens.recipebook.RecipeBookComponent.IMAGE_WIDTH,
                y + net.minecraft.client.gui.screens.recipebook.RecipeBookComponent.IMAGE_HEIGHT));
        }
        solids.addAll(INVENTORY_EFFECTS);
        KurumaRuntime.services().require(dev.kuruma.api.client.InventoryOverlays.class)
            .render(graphics, mouseX, mouseY, solids);
    }

    /** A press on a recipe-book screen; {@code true} when it is the survival inventory and an overlay took it. */
    public static boolean inventoryPress(Object screen, double mouseX, double mouseY, int button) {
        return screen instanceof net.minecraft.client.gui.screens.inventory.InventoryScreen && KurumaRuntime.isReady()
            && KurumaRuntime.services().require(dev.kuruma.api.client.InventoryOverlays.class).press(mouseX, mouseY, button);
    }

    /** Whether this screen requests the optional survival inventory blur. */
    public static boolean inventoryBlur(Object screen) {
        return screen instanceof net.minecraft.client.gui.screens.inventory.InventoryScreen && KurumaRuntime.isReady()
            && KurumaRuntime.services().require(dev.kuruma.api.client.ClientTheme.class).inventoryBlur();
    }

    /** A release on the survival inventory. */
    public static void inventoryRelease(double mouseX, double mouseY, int button) {
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(dev.kuruma.api.client.InventoryOverlays.class).release(mouseX, mouseY, button);
        }
    }

    /** A drag on a recipe-book screen; only the survival inventory's reach the overlays. */
    public static void inventoryDrag(Object screen, double mouseX, double mouseY, int button) {
        if (screen instanceof net.minecraft.client.gui.screens.inventory.InventoryScreen && KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(dev.kuruma.api.client.InventoryOverlays.class).drag(mouseX, mouseY, button);
        }
    }

    private static final Matrix4f ATMOSPHERE_VIEW_PROJECTION = new Matrix4f();
    private static final org.joml.Vector3d ATMOSPHERE_CAMERA = new org.joml.Vector3d();

    /**
     * Draws the atmosphere pass over the world image, when SkyColor sets one (ADR-0207): only under
     * an overworld sky, and not while the effect limits skip screen filters.
     */
    private static void drawAtmosphere() {
        OverrideSlots.AtmosphereValue atmosphere = override(OverrideSlots.ATMOSPHERE);
        if (atmosphere == null) {
            dev.kuruma.render.AtmospherePass.release();
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        var limits = override(OverrideSlots.EFFECT_LIMITS);
        if (minecraft.level == null || (limits != null && limits.skipScreenFilters())
            || minecraft.level.dimensionType().skybox() != net.minecraft.world.level.dimension.DimensionType.Skybox.OVERWORLD
            || !KurumaRuntime.services().require(dev.kuruma.api.client.WorldProjection.class)
                .lastFrame(ATMOSPHERE_VIEW_PROJECTION, ATMOSPHERE_CAMERA)) {
            return;
        }
        float partial = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        float sunDegrees = minecraft.gameRenderer.getMainCamera().attributeProbe()
            .getValue(net.minecraft.world.attribute.EnvironmentAttributes.SUN_ANGLE, partial);
        dev.kuruma.render.AtmospherePass.apply(atmosphere, ATMOSPHERE_VIEW_PROJECTION, ATMOSPHERE_CAMERA,
            sunDegrees * net.minecraft.util.Mth.DEG_TO_RAD);
    }

    private static final Matrix4f DOWNPOUR_VIEW_PROJECTION = new Matrix4f();
    private static final org.joml.Vector3d DOWNPOUR_CAMERA = new org.joml.Vector3d();
    private static final org.joml.Vector3d DOWNPOUR_PLAYER = new org.joml.Vector3d();

    /**
     * Draws the eighth style's wet ground over the world image when rain is chosen (ADR-0290): only under
     * an overworld sky, and not while the effect limits skip screen filters.
     */
    private static void drawDownpour() {
        OverrideSlots.DownpourLook rain = override(OverrideSlots.DOWNPOUR_LOOK);
        Minecraft minecraft = Minecraft.getInstance();
        if (rain == null || minecraft.level == null) {
            dev.kuruma.render.Style8WetPass.release();
            return;
        }
        var limits = override(OverrideSlots.EFFECT_LIMITS);
        if ((limits != null && limits.skipScreenFilters())
            || minecraft.level.dimensionType().skybox() != net.minecraft.world.level.dimension.DimensionType.Skybox.OVERWORLD
            || !KurumaRuntime.services().require(dev.kuruma.api.client.WorldProjection.class)
                .lastFrame(DOWNPOUR_VIEW_PROJECTION, DOWNPOUR_CAMERA)) {
            return;
        }
        var player = minecraft.player;
        if (player != null) {
            DOWNPOUR_PLAYER.set(player.getX(), player.getY(), player.getZ());
        }
        dev.kuruma.render.Style8WetPass.apply(rain, rainLevel(minecraft.level), DOWNPOUR_VIEW_PROJECTION, DOWNPOUR_CAMERA,
            player == null ? null : DOWNPOUR_PLAYER, player != null && player.onGround());
    }

    /**
     * The late world stage (ADR-0359): the whole world is on the main target and the depth buffer is still the
     * world's. Runs the passes features added, ahead of the atmosphere, the rain, the outlines and the tint, so that
     * the blur of the world meets them as vanilla's own layers do. Skipped in a panoramic shot and while the
     * optimisation setting leaves screen shaders out.
     */
    private static void runLatePasses() {
        var services = KurumaRuntime.services();
        var latePasses = services.require(dev.kuruma.api.client.LatePasses.class);
        var world = services.require(dev.kuruma.api.client.WorldRender.class);
        if (!latePasses.wanted(dev.kuruma.api.client.LatePasses.Stage.LAYERS)
            && !latePasses.wanted(dev.kuruma.api.client.LatePasses.Stage.BLUR)
            && !latePasses.wanted(dev.kuruma.api.client.LatePasses.Stage.AFTER_BLUR)) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        var renderer = minecraft.gameRenderer;
        if (!lateStageRuns(minecraft)) {
            return;
        }
        var camera = renderer.getMainCamera();
        latePasses.run(minecraft.getMainRenderTarget(), renderer.getDepthFar(), camera.yRot(), camera.xRot());
        // A frame held back for this stage that no pass drew is not kept for the next one.
        world.dropHeld();
    }

    /**
     * Whether the late world stage runs this frame: there is a world, it is not a panoramic shot and the optimisation
     * setting leaves screen shaders in. The main pass asks the same, to know whether it may hold its drawing back.
     */
    private static boolean lateStageRuns(Minecraft minecraft) {
        return minecraft.level != null && !minecraft.gameRenderer.isPanoramicMode()
            && !OverrideSlots.EffectLimits.of(KurumaRuntime.services().require(Overrides.class)).skipScreenFilters();
    }

    private static final Matrix4f WEATHER_VIEW_PROJECTION = new Matrix4f();
    private static final org.joml.Vector3d WEATHER_CAMERA = new org.joml.Vector3d();
    private static boolean weatherAttached;
    private static final dev.kuruma.api.client.WorldRender.DepthEffect WEATHER_PASS = (target, far, yaw, pitch) -> {
        var look = override(OverrideSlots.SHADER_WEATHER);
        Minecraft minecraft = Minecraft.getInstance();
        if (look == null || minecraft.level == null || !KurumaRuntime.services()
            .require(dev.kuruma.api.client.WorldProjection.class).lastFrame(WEATHER_VIEW_PROJECTION, WEATHER_CAMERA)) {
            return;
        }
        dev.kuruma.render.weather.ShaderWeather.layers(target, look, VisualWeatherEnvironment.active(minecraft.level),
            WEATHER_VIEW_PROJECTION, WEATHER_CAMERA);
    };
    private static final dev.kuruma.api.client.HandPass.Listener WEATHER_POST = () ->
        dev.kuruma.render.weather.ShaderWeather.post(Minecraft.getInstance().getMainRenderTarget());

    /**
     * Keeps the shader weather's pass in the late stage while the look is set and the world is an overworld one
     * (ADR-0369); takes it out, and frees what it holds, when it is not. One boolean compared per frame when off.
     */
    private static void syncShaderWeather() {
        Minecraft minecraft = Minecraft.getInstance();
        boolean wanted = override(OverrideSlots.SHADER_WEATHER) != null && minecraft.level != null
            && minecraft.level.dimensionType().skybox() == net.minecraft.world.level.dimension.DimensionType.Skybox.OVERWORLD;
        if (wanted == weatherAttached) {
            return;
        }
        var services = KurumaRuntime.services();
        weatherAttached = wanted;
        if (wanted) {
            services.require(dev.kuruma.api.client.LatePasses.class)
                .add(dev.kuruma.api.client.LatePasses.Stage.LAYERS, WEATHER_PASS);
            services.require(dev.kuruma.api.client.HandPass.class).add(WEATHER_POST);
        } else {
            services.require(dev.kuruma.api.client.LatePasses.class).remove(WEATHER_PASS);
            services.require(dev.kuruma.api.client.HandPass.class).remove(WEATHER_POST);
            dev.kuruma.render.weather.ShaderWeather.release();
        }
    }

    /** The main pass is over: the scene is drawn and the particles, clouds and precipitation are not (ADR-0359). */
    public static void sceneDrawn() {
        dev.kuruma.render.frame.FrameDepth.capture(dev.kuruma.render.frame.FrameDepth.Point.SCENE);
    }

    /** The opaque terrain is drawn and the entities are not (ADR-0359). */
    public static void terrainDrawn() {
        dev.kuruma.render.frame.FrameDepth.capture(dev.kuruma.render.frame.FrameDepth.Point.TERRAIN);
    }

    /** Vanilla is about to draw the first-person hand (ADR-0020). */
    public static void beforeHand() {
        dev.kuruma.render.frame.FrameDepth.capture(dev.kuruma.render.frame.FrameDepth.Point.FRAME);
        if (KurumaRuntime.isReady()) {
            syncShaderWeather();
            runLatePasses();
            if (dev.kuruma.render.frame.FrameDepthProbe.ENABLED) {
                Minecraft minecraft = Minecraft.getInstance();
                dev.kuruma.render.frame.FrameDepthProbe.apply(minecraft.getMainRenderTarget(),
                    net.minecraft.client.renderer.GameRenderer.PROJECTION_Z_NEAR,
                    minecraft.gameRenderer.getDepthFar());
            }
            drawAtmosphere();
            drawDownpour();
            dev.kuruma.render.PlayerBoneEffect.worldFrame(false);
            var outline = override(OverrideSlots.PLAYER_OUTLINES);
            dev.kuruma.render.PlayerOutlineEffect.composite(outline == null ? null : outline.look());
            var rings = override(OverrideSlots.TARGET_RINGS);
            if (rings != null) {
                dev.kuruma.render.TargetRingsEffect.composite(rings.look());
            }
            var tint = override(OverrideSlots.WORLD_TINT);
            if (tint != null) {
                dev.kuruma.render.WorldTint.apply(tint);
            }
            KurumaRuntime.services().require(dev.kuruma.api.client.HandPass.class).beforeHand();
        }
    }

    /** Whether a hand pass listener wants each hand drawn and reported on its own this frame. */
    public static boolean splitHands() {
        return KurumaRuntime.isReady() && KurumaRuntime.services().require(dev.kuruma.api.client.HandPass.class).splitHands();
    }

    /** One hand was drawn to the screen on its own. */
    public static void handDrawn(boolean mainHand, net.minecraft.world.item.ItemStack item) {
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(dev.kuruma.api.client.HandPass.class).handDrawn(mainHand, item);
        }
    }

    /** Vanilla has drawn the first-person hand (ADR-0020). */
    public static void afterHand() {
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(dev.kuruma.api.client.HandPass.class).afterHand();
        }
    }
}
