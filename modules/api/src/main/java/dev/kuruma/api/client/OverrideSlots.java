package dev.kuruma.api.client;

import dev.kuruma.api.hud.ItemHighlightView;
import java.util.Set;

/** Every vanilla value a feature can take over. */
public final class OverrideSlots {

    /** The red hurt flash of every living entity recoloured and optionally smoothed (HitColor's seventh-style variant). */
    public static final OverrideSlot<HurtOverlay> HURT_OVERLAY = new OverrideSlot<>("hurt_overlay", HurtOverlay.class);
    /** Atmospheric fog: distance and colour. */
    public static final OverrideSlot<FogValue> FOG = new OverrideSlot<>("fog", FogValue.class);
    /** Distance-masked blur of the rendered world. */
    public static final OverrideSlot<WorldRender.DepthEffect> FOG_BLUR =
        new OverrideSlot<>("fog_blur", WorldRender.DepthEffect.class);
    /** Time of day in ticks, pinned regardless of the server. */
    public static final OverrideSlot<Long> DAY_TIME = new OverrideSlot<>("day_time", Long.class);
    /** Weather gradients read by client presentation. An empty slot follows the server. */
    public static final OverrideSlot<WeatherLevels> VISUAL_WEATHER =
        new OverrideSlot<>("visual_weather", WeatherLevels.class);
    /** The sky's colour blended towards a chosen one (SkyColor). */
    public static final OverrideSlot<SkyColorValue> SKY_COLOR = new OverrideSlot<>("sky_color", SkyColorValue.class);
    /** A procedural sky over vanilla's sky disc (SkyColor). */
    public static final OverrideSlot<SkyShader> SKY_SHADER = new OverrideSlot<>("sky_shader", SkyShader.class);
    /** The atmosphere pass over the world image, before the hand: sky looks, wet world, volumetric fog (SkyColor). */
    public static final OverrideSlot<AtmosphereValue> ATMOSPHERE = new OverrideSlot<>("atmosphere", AtmosphereValue.class);
    /** The eighth style's rain (ADR-0290): falling drops in place of vanilla's and a wet, rippling ground. */
    public static final OverrideSlot<DownpourLook> DOWNPOUR_LOOK = new OverrideSlot<>("downpour_look", DownpourLook.class);
    /**
     * The shader weather (ADR-0369): rain, storm, snow and blizzard drawn into the world image by five shaders, with
     * wet ground, puddles, snow cover, volumetric particles and lightning. It takes the weather the client shows
     * ({@link #VISUAL_WEATHER} or the level's own) and replaces vanilla's precipitation while it is set.
     */
    public static final OverrideSlot<ShaderWeatherLook> SHADER_WEATHER =
        new OverrideSlot<>("shader_weather", ShaderWeatherLook.class);
    /**
     * Dropped items lie flat instead of floating and turning, at this scale (ItemPhysics); in the
     * air they spin flat.
     */
    public static final OverrideSlot<Float> ITEM_PHYSICS = new OverrideSlot<>("item_physics", Float.class);
    /** The enchantment glint drawn with another texture, tinted and its pattern scaled (Glint). */
    public static final OverrideSlot<GlintLook> GLINT = new OverrideSlot<>("glint", GlintLook.class);
    /** The enchantment glint drawn by its own shader instead of vanilla's texture (ADR-0263). */
    public static final OverrideSlot<GlintShaderLook> GLINT_SHADER =
        new OverrideSlot<>("glintshader", GlintShaderLook.class);
    /** How the chat handles repeats, history and local display options (ChatHelper). */
    public static final OverrideSlot<ChatValue> CHAT = new OverrideSlot<>("chat", ChatValue.class);
    /** Emoji in the chat: codes shown as pictures and the palette on the chat screen. */
    public static final OverrideSlot<ChatEmoji> CHAT_EMOJI = new OverrideSlot<>("chat_emoji", ChatEmoji.class);
    /** A camera looking around on its own; mouse turns go to it (FreeLook). */
    public static final OverrideSlot<FreeLookCamera> FREE_LOOK = new OverrideSlot<>("free_look", FreeLookCamera.class);
    /** A feature's own pointer takes the mouse's turns before the free-look camera and the player do. */
    public static final OverrideSlot<LookCapture> LOOK_CAPTURE = new OverrideSlot<>("look_capture", LookCapture.class);
    /** The field-of-view transition controlled by the Zoom feature. */
    public static final OverrideSlot<ZoomCamera> ZOOM_CAMERA = new OverrideSlot<>("zoom_camera", ZoomCamera.class);
    /** The magnified interface held with the zoom key and its modifiers while a screen is open (ADR-0453). */
    public static final OverrideSlot<GuiZoom> GUI_ZOOM = new OverrideSlot<>("gui_zoom", GuiZoom.class);
    /** Optional positioning of the third-person camera. */
    public static final OverrideSlot<CameraPlacement> CAMERA_PLACEMENT =
        new OverrideSlot<>("camera_placement", CameraPlacement.class);
    /** A visual sway of the view and hands behind camera turns (SmoothCamera). */
    public static final OverrideSlot<ViewSway> VIEW_SWAY = new OverrideSlot<>("view_sway", ViewSway.class);
    /**
     * The item tints the hot bar's highlights set, drawn under the items of open container screens
     * too (ADR-0160); none while the hot bar is off.
     */
    public static final OverrideSlot<ItemHighlightView> ITEM_HIGHLIGHTS =
        new OverrideSlot<>("item_highlights", ItemHighlightView.class);
    /** A preview of hovered items in container screens instead of their tooltip (ShulkerPreview). */
    public static final OverrideSlot<ItemPreview> ITEM_PREVIEW = new OverrideSlot<>("item_preview", ItemPreview.class);
    /**
     * Whether leaving the world must be confirmed first (PvP Safe): asked when the player presses
     * leave in the pause menu.
     */
    public static final OverrideSlot<java.util.function.BooleanSupplier> LEAVE_GUARD =
        new OverrideSlot<>("leave_guard", java.util.function.BooleanSupplier.class);
    /** Drawn over every open screen (CursorParticles). */
    public static final OverrideSlot<ScreenOverlay> SCREEN_OVERLAY = new OverrideSlot<>("screen_overlay", ScreenOverlay.class);
    /** Opening and closing motion of vanilla's interface (BetterMinecraft). */
    public static final OverrideSlot<InterfaceMotion> INTERFACE_MOTION = new OverrideSlot<>("interface_motion", InterfaceMotion.class);
    /** Visual model scaling for visible remote players (PlayerScaler). */
    public static final OverrideSlot<AvatarScale> AVATAR_SCALE = new OverrideSlot<>("avatar_scale", AvatarScale.class);
    /** The skin picture players are drawn with, in place of their own (SkinSwap). */
    public static final OverrideSlot<AvatarSkins> AVATAR_SKINS = new OverrideSlot<>("avatar_skins", AvatarSkins.class);
    /** Optional styling of vanilla-eligible player names. */
    public static final OverrideSlot<PlayerNameplates> PLAYER_NAMEPLATES =
        new OverrideSlot<>("player_nameplates", PlayerNameplates.class);
    /** Glow from visible player silhouettes. */
    public static final OverrideSlot<PlayerOutlines> PLAYER_OUTLINES = new OverrideSlot<>("player_outlines", PlayerOutlines.class);
    /** Rings around the visible silhouette of the single marked target. */
    public static final OverrideSlot<TargetRings> TARGET_RINGS = new OverrideSlot<>("target_rings", TargetRings.class);
    /** Glow on the visible parts of living entity models. */
    public static final OverrideSlot<BodyGlow> BODY_GLOW = new OverrideSlot<>("body_glow", BodyGlow.class);
    /** Player markers for Hitboxes' depth-tested skeleton. */
    public static final OverrideSlot<PlayerBones> PLAYER_BONES = new OverrideSlot<>("player_bones", PlayerBones.class);
    /** Arms of humanoid models posed after vanilla (PlayerAnimations). */
    public static final OverrideSlot<ArmPose> ARM_POSE = new OverrideSlot<>("arm_pose", ArmPose.class);
    /** A whole-body pose of one's own player (the ninja run, ADR-0474), over the arm pose and under animations. */
    public static final OverrideSlot<BodyPose> BODY_POSE = new OverrideSlot<>("body_pose", BodyPose.class);
    /** A character drawn in place of one's own player model (Rudy, ADR-0482). */
    public static final OverrideSlot<AvatarCharacter> AVATAR_CHARACTER =
        new OverrideSlot<>("avatar_character", AvatarCharacter.class);
    /** Optional death effect models submitted in the entity pass. */
    public static final OverrideSlot<WorldRender.EntityEffect> DEATH_EFFECT_MODEL =
        new OverrideSlot<>("death_effect_model", WorldRender.EntityEffect.class);
    /**
     * Dying bodies the world pass leaves out because a feature draws them itself: the target of the drone kill effect runs
     * off instead of falling (ADR-0493). Asked only for living things that are dying.
     */
    public static final OverrideSlot<HiddenBodies> HIDDEN_BODIES = new OverrideSlot<>("hidden_bodies", HiddenBodies.class);
    /** Another picture for a living entity's model: the raven companion is a parrot in black (ADR-0474). */
    public static final OverrideSlot<EntityTexture> ENTITY_TEXTURE = new OverrideSlot<>("entity_texture", EntityTexture.class);
    /** The start-up intro played over the game's first loading screen in place of its logo (ADR-0475). */
    public static final OverrideSlot<LoadingIntro> LOADING_INTRO = new OverrideSlot<>("loading_intro", LoadingIntro.class);
    /** Players' capes drawn as waving cloth in place of the game's stiff board (ADR-0473). */
    public static final OverrideSlot<CapeLook> CAPE_LOOK = new OverrideSlot<>("cape_look", CapeLook.class);
    /** The worn companion creature, submitted in the entity pass beside the death effect (ADR-0425). */
    public static final OverrideSlot<WorldRender.EntityEffect> COMPANION_MODEL =
        new OverrideSlot<>("companion_model", WorldRender.EntityEffect.class);
    /** The colour of worn humanoid armor (Armor Color). */
    public static final OverrideSlot<ArmorTint> ARMOR_TINT = new OverrideSlot<>("armor_tint", ArmorTint.class);
    /** The opacity of living models a feature submits itself (KillEffect's souls); vanilla's colour when absent. */
    public static final OverrideSlot<ModelFade> MODEL_FADE = new OverrideSlot<>("model_fade", ModelFade.class);
    /** The local player's model plays an animation the feature draws itself (emotes). */
    public static final OverrideSlot<AvatarAnimation> AVATAR_ANIMATION =
        new OverrideSlot<>("avatar_animation", AvatarAnimation.class);
    /** Body colour after an attack by the local player. */
    public static final OverrideSlot<HitColor> HIT_COLOR = new OverrideSlot<>("hit_color", HitColor.class);
    /** Limits on the client's own effects, for frame rate (Optimization); none when absent. */
    public static final OverrideSlot<EffectLimits> EFFECT_LIMITS = new OverrideSlot<>("effect_limits", EffectLimits.class);
    /** The sound played when a feature is turned on or off (ModuleSounds); vanilla-free default when absent. */
    public static final OverrideSlot<ToggleSound> TOGGLE_SOUND = new OverrideSlot<>("toggle_sound", ToggleSound.class);

    public static final OverrideSlot<InterfaceSounds> INTERFACE_SOUNDS =
        new OverrideSlot<>("interface_sounds", InterfaceSounds.class);
    /** Aspect ratio of the world projection, asked for every projection. */
    public static final OverrideSlot<ProjectionRatio> ASPECT_RATIO =
        new OverrideSlot<>("aspect_ratio", ProjectionRatio.class);
    /** Colour multipliers of the finished world, before hand effects capture it. */
    public static final OverrideSlot<WorldTintValue> WORLD_TINT = new OverrideSlot<>("world_tint", WorldTintValue.class);
    /** Colour of block and sky light, RGB. */
    public static final OverrideSlot<Integer> LIGHT_COLOR = new OverrideSlot<>("light_color", Integer.class);
    /** Lowest gamma the light texture uses. */
    public static final OverrideSlot<Float> MIN_GAMMA = new OverrideSlot<>("min_gamma", Float.class);
    /** Vanilla overlays and effects hidden besides the fire (NoRender). */
    public static final OverrideSlot<HiddenOverlays> HIDDEN_OVERLAYS = new OverrideSlot<>("hidden_overlays", HiddenOverlays.class);
    /** The fire overlay of a burning player. */
    public static final OverrideSlot<FireValue> FIRE_OVERLAY = new OverrideSlot<>("fire_overlay", FireValue.class);

    /** Scale of the item that pops up over the screen when a totem is used. */
    public static final OverrideSlot<Float> TOTEM_SIZE = new OverrideSlot<>("totem_size", Float.class);
    /** Volume multiplier of the totem's sound. */
    public static final OverrideSlot<Float> TOTEM_VOLUME = new OverrideSlot<>("totem_volume", Float.class);

    /** Volume multipliers of the player's attack sounds. */
    public static final OverrideSlot<AttackVolumes> ATTACK_VOLUMES = new OverrideSlot<>("attack_volumes", AttackVolumes.class);
    /** Volume multipliers for other vanilla sound events. */
    public static final OverrideSlot<WorldSoundVolumes> WORLD_SOUND_VOLUMES =
        new OverrideSlot<>("world_sound_volumes", WorldSoundVolumes.class);

    /** Tint, size, speed and amount of chosen kinds of vanilla particles. */
    public static final OverrideSlot<ParticleLooks> PARTICLE_LOOKS =
        new OverrideSlot<>("particle_looks", ParticleLooks.class);

    /** {@code true} when a feature draws the outline of the looked-at block instead of vanilla. */
    public static final OverrideSlot<Boolean> BLOCK_OUTLINE_HIDDEN =
        new OverrideSlot<>("block_outline_hidden", Boolean.class);

    /**
     * Vanilla's air bubbles ride one row (ten pixels) higher, over the saturation row drawn above the food icons
     * (Saturation, ADR-0434). Set while that row is on screen.
     */
    public static final OverrideSlot<Boolean> AIR_BUBBLES_LIFT = new OverrideSlot<>("air_bubbles_lift", Boolean.class);
    /** {@code true} when a feature draws the hitbox view (F3+B) instead of vanilla. */
    public static final OverrideSlot<Boolean> HITBOXES_REPLACED = new OverrideSlot<>("hitboxes_replaced", Boolean.class);

    /** Names shown as something else in every text: the player's and, optionally, others. */
    /** How the first-person hands are held and swung (HandTweaks). */
    public static final OverrideSlot<HandTransform> HAND_TRANSFORM = new OverrideSlot<>("hand_transform", HandTransform.class);

    /** What is drawn with the first-person item: a pattern over it, its outline and its trail (HandsShader). */
    public static final OverrideSlot<HandItemLayers> HAND_ITEM_LAYERS =
        new OverrideSlot<>("hand_item_layers", HandItemLayers.class);

    /** How opaque the item in a first-person hand is (HeldItemFade, ADR-0238). */
    public static final OverrideSlot<HandItemFade> HAND_ITEM_FADE =
        new OverrideSlot<>("hand_item_fade", HandItemFade.class);

    /**
     * How opaque the totem that pops up over the screen is drawn (HeldItemFade, ADR-0293): asked for the
     * item the pop-up shows; an item other than the totem of undying is asked as well and may answer one.
     */
    public static final OverrideSlot<HandItemFade> TOTEM_POP_FADE =
        new OverrideSlot<>("totem_pop_fade", HandItemFade.class);

    /** How end crystals are drawn (EndCrystal). */
    public static final OverrideSlot<CrystalLook> CRYSTAL_LOOK = new OverrideSlot<>("crystal_look", CrystalLook.class);

    /** Background drawn behind friends in the player list (TabList); ARGB. */
    public static final OverrideSlot<Integer> TAB_FRIEND_BACKGROUND = new OverrideSlot<>("tab_friend_background", Integer.class);

    public static final OverrideSlot<TabView> TAB_VIEW = new OverrideSlot<>("tab_view", TabView.class);
    /** The sixth style's player list: own row, order, heads, latency and decorations; absent leaves vanilla's. */
    public static final OverrideSlot<TabLook> TAB_LOOK = new OverrideSlot<>("tab_look", TabLook.class);

    public static final OverrideSlot<NameProtectValue> NAME_PROTECT =
        new OverrideSlot<>("name_protect", NameProtectValue.class);

    private OverrideSlots() {
    }

    /**
     * Fog as the fog hook applies it.
     *
     * @param start where the spherical fog starts, in blocks
     * @param distance where the fog becomes opaque, in blocks
     * @param color ARGB
     * @param style4 whether to animate the fog and keep the vanilla visibility limits
     * @param style6 the sixth style's fog, or {@link Style6#NONE}; with it a colour of alpha 0 keeps vanilla's
     */
    public record FogValue(float start, float distance, int color, boolean style4, Style6 style6, boolean style8) {

        /**
         * The sixth style's fog (ADR-0124): vanilla's distances in the chosen colour; its own range
         * (from 0 to {@code distance}, the sky and clouds ending there too, the render-distance fog
         * kept); or no fog at all.
         */
        public enum Style6 { NONE, VANILLA, RANGE, CLEAR }

        public FogValue(float start, float distance, int color, boolean style4, Style6 style6) {
            this(start, distance, color, style4, style6, false);
        }

        public FogValue(float start, float distance, int color, boolean style4) {
            this(start, distance, color, style4, Style6.NONE);
        }

        /** Style 1 starts fog at two blocks and uses the specified colour for the entire fog. */
        public FogValue(float distance, int color) {
            this(2.0f, distance, color, false);
        }

        /** The sixth style's fog: {@code mode}, ending at {@code distance} for its own range. */
        public static FogValue style6(Style6 mode, float distance, int color) {
            return new FogValue(0.0f, distance, color, false, mode);
        }

        /**
         * Style 8's fog (ADR-0192): the colour mixed three quarters into vanilla's, the fog from 35 %
         * of {@code distance} to {@code distance}, the sky and clouds ending at 1.6 times it.
         */
        public static FogValue style8(float distance, int color) {
            return new FogValue(distance * 0.35f, distance, color, false, Style6.NONE, true);
        }
    }

    /**
     * The atmosphere pass (ADR-0207), every amount 0 to 1 unless said otherwise.
     *
     * @param look the sky look, 0 (realistic) to 9 (custom), the pass's own numbering
     * @param sky how much of vanilla's sky the procedural one replaces
     * @param wet how wet the ground looks: darker, glossy, puddles with ripples and reflections
     * @param aurora northern lights at night
     * @param clouds the procedural cloud cover
     * @param fog the volumetric fog's density, 0 for none
     * @param fogHeight the fog layer's vertical thickness in blocks
     * @param fogTexture how billowy the fog is, 0 for a smooth layer
     * @param fogRays the sun's scattering in the fog, 0 to 3
     * @param fogDistance how far the fog is marched, in blocks
     * @param horizon the custom look's horizon colour, RGB
     * @param zenith the custom look's zenith colour, RGB
     */
    public record AtmosphereValue(int look, float sky, float wet, float aurora, float clouds, float fog, float fogHeight,
                                  float fogTexture, float fogRays, float fogDistance, int horizon, int zenith) {
    }

    /**
     * The eighth style's rain in a downpour (ADR-0290).
     *
     * @param quality whether the ground reflects at its fuller quality (more drops, more ripple layers,
     *     longer reflection rays), else the fast one
     * @param strength how strongly the ground shows the rain and how bright the drops are, 0.2 to 2
     * @param color the tint of the ripples and drops, RGB
     */
    public record DownpourLook(boolean quality, float strength, int color) {
    }

    /** A weather the shader weather shows whatever the level or the weather preset says. */
    public enum WeatherSpecial {
        /** The weather the client shows: rain, storm or snow by the preset or the level. */
        NONE,
        /** Snow in a gale: white haze, drifting snow along the ground, snow plastered on the windward walls. */
        BLIZZARD,
        /** Halloween (ADR-0407): a blood moon and ragged clouds, ground fog, wisps that light it, embers, a purple and pumpkin tone. */
        HALLOWEEN,
        /** Autumn (ADR-0407): gold and red foliage, fallen and falling leaves, clouds with gaps, warm sun with its rays, rain now and then. */
        AUTUMN
    }

    /** How often an autumn has rain (ADR-0407): spells of rain between dry ones, rain all the time, or none. */
    public enum AutumnWet {
        INTERMITTENT, CONTINUOUS, NONE
    }

    /**
     * What the footprints, Halloween and autumn of the shader weather show (ADR-0407).
     *
     * @param tracks whether players and mobs leave footprints in lying snow and falling snow fills them
     * @param wisps how many wisps float over the ground in Halloween, 0 to 8
     * @param embers how many embers rise in Halloween, 0 to 2 (1 is the standard amount)
     * @param foliage whether crowns and grass go gold, orange and red in autumn
     * @param litter whether fallen leaves lie on the ground and the water in autumn
     * @param tone whether autumn warms the light and shades the faces (clouds' shadows on the ground)
     * @param lite with {@code tone}: the light tone (ADR-0449), which warms the frame by brightness alone and leaves out the
     *             light on the faces and the clouds' shadows on the ground; costs almost nothing
     * @param leaves how many leaves swirl in the air in autumn, 0 to 2 (1 is the standard amount)
     * @param shafts whether sun rays stand in the gaps of autumn clouds
     * @param autumnCover how much of the sky autumn's clouds cover between the wet spells, 0 to 1
     * @param autumnWet how often autumn is wet
     */
    public record SeasonLook(boolean tracks, int wisps, float embers, boolean foliage, boolean litter, boolean tone,
                             boolean lite, float leaves, boolean shafts, float autumnCover, AutumnWet autumnWet) {

        /** Footprints on, no wisps, embers, leaves or autumn effects set. */
        public static final SeasonLook PLAIN = new SeasonLook(true, 0, 1.0f, true, true, true, false, 1.0f, true, 0.55f,
            AutumnWet.INTERMITTENT);

        /**
         * Whether autumn has anything to change on the surfaces: crowns and grass to paint, leaves to lay on the ground and the
         * water, or the full tone's light on the faces (ADR-0450). Without any (the light tone or no tone, paint and leaves
         * off) the surface work stays out and the picture is the same bit for bit; the sky, the haze, the clouds and the
         * falling leaves are not surface work.
         */
        public boolean touchesSurface() {
            return foliage || litter || tone && !lite;
        }
    }

    /** How large the volumetric particles are drawn compared with the screen. */
    public enum WeatherDetail {
        /** At the screen's resolution. */
        FULL,
        /** At half the screen's width and height; the fog layer at a quarter. */
        HALF,
        /** At a quarter, the fog layer at an eighth. */
        QUARTER
    }

    /**
     * The shader weather's look (ADR-0369).
     *
     * @param special a fixed weather in place of the one shown, or {@link WeatherSpecial#NONE}
     * @param strength how dense the falling rain and snow are, 0.2 to 2
     * @param wind how hard the wind slants the rain, carries the snow and drifts the blizzard, 0 to 2
     * @param puddles whether the wet ground gathers puddles
     * @param reflections whether puddles and wet ground reflect the world (rays through the depth image)
     * @param lens whether drops run on the camera in a downpour
     * @param clouds whether heavy clouds replace the sky in rain and snow
     * @param fog how thick the haze of the weather is, 0 to 2
     * @param detail the size of the particle buffers
     * @param season footprints, Halloween and autumn (ADR-0407)
     */
    public record ShaderWeatherLook(WeatherSpecial special, float strength, float wind, boolean puddles,
                                    boolean reflections, boolean lens, boolean clouds, float fog,
                                    WeatherDetail detail, SeasonLook season) {
    }

    public record WorldTintValue(float red, float green, float blue) {

        public static final WorldTintValue NEUTRAL = new WorldTintValue(1.0f, 1.0f, 1.0f);
    }

    /**
     * The sky colour as the sky hook applies it: vanilla's colour moved {@code blend} of the way to
     * {@code rgb}, which rain and thunder darken when {@code weather} is set.
     *
     * @param rgb the target colour, RGB
     * @param blend 0 keeps vanilla's colour, 1 takes the target
     * @param weather whether rain and thunder darken the target
     */
    public record SkyColorValue(int rgb, float blend, boolean weather) {
    }

    /**
     * The enchantment glint's look: every draw of vanilla's glint pipeline samples {@code texture}
     * instead of its own, its colour multiplied by red, green and blue (0 to 1), and the glint
     * pattern's scale multiplied by {@code scale}.
     */
    public record GlintLook(net.minecraft.resources.Identifier texture, float red, float green, float blue, float scale) {
    }

    /**
     * The glint drawn by the shader: colours as ARGB (their alpha weakens the light), {@code mode} 0 static, 1
     * gradient, 2 pearl, {@code pattern} 0 silk, 1 snake, 2 pixels, a speed and a pattern scale (1 is the
     * default), a brightness, whether it is laid over vanilla's glint instead of replacing it and whether every
     * piece of gear with durability glints, enchanted or not.
     */
    public record GlintShaderLook(int colorA, int colorB, int mode, int pattern, float speed, float scale,
                                  float brightness, boolean overVanilla, boolean allGear) {
    }

    /**
     * Local weather as client presentation reads it: a preset, or levels on their way between two
     * (the sixth style's smooth weather, ADR-0168). Values may change from tick to tick.
     */
    public interface WeatherLevels {
        /** The rain gradient the sky, light and environment see, 0 to 1. */
        float rain();

        /** The thunder gradient, 0 to 1. */
        float thunder();

        /** How much precipitation falls on screen, 0 to 1. */
        float precipitation();

        /** Whether rain falls as snow. */
        boolean snow();
    }

    /**
     * Local weather presets with vanilla rain and thunder gradients. Snow, as the sixth style shows
     * it, leaves the sky clear (no rain gradient) while snow falls in full wherever rain would.
     */
    public enum VisualWeather implements WeatherLevels {
        CLEAR(0f, 0f, 0f, false), RAIN(1f, 0f, 1f, false), THUNDER(1f, 1f, 1f, false), SNOW(0f, 0f, 1f, true);

        private final float rain;
        private final float thunder;
        private final float precipitation;
        private final boolean snow;

        VisualWeather(float rain, float thunder, float precipitation, boolean snow) {
            this.rain = rain;
            this.thunder = thunder;
            this.precipitation = precipitation;
            this.snow = snow;
        }

        @Override
        public float rain() {
            return rain;
        }

        @Override
        public float thunder() {
            return thunder;
        }

        @Override
        public float precipitation() {
            return precipitation;
        }

        @Override
        public boolean snow() {
            return snow;
        }
    }

    /**
     * The chat as the chat hook handles it.
     *
     * @param stackRepeats a message equal to the one before replaces it with a count, " [x2]"
     * @param keepHistory the sent-message history survives leaving a world or server
     * @param groupRecent also look for a repeat among the five newest messages
     * @param extendedHistory use the extended in-memory history limit
     * @param keepMessages preserve received messages on automatic chat clears
     * @param copyMessage allow copying full messages with the right mouse button
     * @param showTime show the local arrival time in the chat display
     */
    public record ChatValue(boolean stackRepeats, boolean keepHistory, boolean groupRecent, boolean extendedHistory,
                            boolean keepMessages, boolean copyMessage, boolean showTime, boolean fixCommandLayout) {

        public ChatValue(boolean stackRepeats, boolean keepHistory, boolean groupRecent, boolean extendedHistory,
                         boolean keepMessages, boolean copyMessage) {
            this(stackRepeats, keepHistory, groupRecent, extendedHistory, keepMessages, copyMessage, false, false);
        }
    }

    /**
     * The fire overlay as the overlay hook draws it.
     *
     * @param hidden whether the overlay is not drawn at all
     * @param offsetY vertical shift of the flames, in screen units of the overlay (negative lowers them)
     * @param alpha opacity of the flames
     */
    public record FireValue(boolean hidden, float offsetY, float alpha) {
    }

    /** Width divided by height of the world projection, which may move between two values over time. */
    @FunctionalInterface
    public interface ProjectionRatio {

        /**
         * The ratio for the projection being built now.
         *
         * @param window the window's own width divided by its height, where a transition may start
         */
        float ratio(float window);
    }

    /** Style 4 player-list layout. Zero columns or speed selects the automatic layout or disables motion. */
    public record TabView(boolean numericPing, boolean hideDecorations, int columns, float animationSpeed) {
    }

    /** How the sixth style shows each player's latency. */
    public enum TabPing { BARS, NUMBERS, HIDDEN }

    /**
     * The sixth style's player list. Row backgrounds replace vanilla's instead of lying over them.
     *
     * @param selfBackground background of the player's own row, ARGB; 0 for vanilla's
     * @param friendsFirst the player first, then friends, then everyone else, each in vanilla's order
     * @param heads whether player heads are shown, in singleplayer too
     * @param ping latency as vanilla's bars, as numbers coloured by how high it is, or not at all
     */
    public record TabLook(int selfBackground, boolean friendsFirst, boolean heads, TabPing ping, boolean hideHeader,
                          boolean hideFooter) {
    }

    /**
     * Local privacy preferences for chat and other displayed text.
     *
     * @param ownName the local nickname, or an empty string if its alias is disabled
     * @param replacement the alias for the local player
     * @param friends the names to hide behind {@code friendAlias}
     * @param friendAlias the localised alias shown in place of every friend's name
     * @param maskAuth whether to mask auth arguments in the chat field
     */
    public record NameProtectValue(String ownName, String replacement, java.util.List<String> friends,
                                   String friendAlias, boolean maskAuth) {

        public NameProtectValue {
            java.util.Objects.requireNonNull(ownName, "ownName");
            java.util.Objects.requireNonNull(replacement, "replacement");
            java.util.Objects.requireNonNull(friendAlias, "friendAlias");
            friends = java.util.List.copyOf(friends);
        }
    }

    public enum OverlayEffect {
        WALK_BOB, NAUSEA, ATTACK_INDICATOR, STATUS_EFFECTS, SCOREBOARD, BOSS_BARS, AIR_BUBBLES,
        PLAYER_GLOW, PRECIPITATION, VIGNETTE, HOTBAR_SLOTS, INACTIVE_CHAT, TOTEM_ACTIVATION,
        /** The world's particles (vanilla's particle engine, not the client's own effects). */
        PARTICLES,
        /** Armour worn by humanoids. */
        ARMOR,
        /** The dimming behind container screens in the world. */
        CONTAINER_BACKGROUND,
        /** Weather as if clear: no rain or snow, clear sky, no lightning flash (the sixth style's tweak). */
        WEATHER,
        /** The withered hearts of the player's health bar shown as ordinary ones. */
        WITHER_HEARTS,
        /** Underwater bubbles, bubble columns, currents and underwater motes not created. */
        UNDERWATER_PARTICLES,
        /** The water texture over the view while the camera is under water (style 6's NoFluid overlay). */
        WATER_OVERLAY,
        /** The thick fog with the camera inside lava: the view takes the atmospheric fog instead (style 7's NoFluid). */
        LAVA_FOG,
        /** The first-person hands' lag behind the view when it turns (the seventh style's tweak). */
        HAND_SWAY,
        /** Mobs (every entity with its own mind: animals, monsters, villagers) not drawn. */
        MOBS,
        /** The glowing outline of every entity, not only players. */
        ENTITY_GLOW
    }

    /**
     * Vanilla overlays and effects a feature hides.
     *
     * @param blockOverlay the block texture seen with the head inside a block
     * @param hurtTilt the camera's tilt when the player is hurt
     * @param pumpkin the carved pumpkin's view
     * @param portal the nether portal's swirl
     * @param scoreboard the scoreboard at the side
     * @param effects additional visual passes to skip
     */
    /** Which dying bodies the world pass leaves out (see {@link #HIDDEN_BODIES}). */
    @FunctionalInterface
    public interface HiddenBodies {
        boolean hidden(net.minecraft.world.entity.Entity body);
    }

    public record HiddenOverlays(boolean blockOverlay, boolean hurtTilt, boolean pumpkin, boolean portal, boolean scoreboard,
                                 Set<OverlayEffect> effects) {

        public HiddenOverlays {
            effects = Set.copyOf(effects);
        }

        public HiddenOverlays(boolean blockOverlay, boolean hurtTilt, boolean pumpkin, boolean portal, boolean scoreboard) {
            this(blockOverlay, hurtTilt, pumpkin, portal, scoreboard, Set.of());
        }
    }

    /**
     * The sounds of turning a feature on and off.
     *
     * @param on the sound on turning on, {@code null} for none
     * @param off the sound on turning off, {@code null} for none
     * @param wav whether they are WAV sounds ({@link Sounds#playWav}) rather than game sounds
     * @param volume 0..1
     */
    public record ToggleSound(String on, String off, boolean wav, float volume) {
    }

    /** Cues enabled in the interface sound profile and their gain from zero to one. */
    public record InterfaceSounds(java.util.Set<Sounds.InterfaceEvent> events, float volume) {

        public InterfaceSounds {
            events = java.util.Set.copyOf(events);
        }
    }

    /** Volume multipliers of the normal, sweep, critical and knockback attack sounds. */
    public record AttackVolumes(float hit, float sweep, float critical, float knockback) {
    }

    @FunctionalInterface
    public interface WorldSoundVolumes {
        /** Returns the volume multiplier for a vanilla event path. */
        float multiplier(String path);
    }

    /**
     * Limits on the client's own effects, as the effects read them each frame.
     *
     * @param skipHudBlur the style 2 HUD draws its elements without their backing boxes
     * @param skipScreenFilters screen filters are not applied
     * @param skipHandShaders hand shaders are not applied
     * @param skipModuleParticles hit bubbles, hit particles and ambient particles are not made
     * @param particleMultiplier how many of those particles are made, 1 as set
     * @param limitWorldEffects world effects make fewer shapes: dash cubes
     */
    public record EffectLimits(boolean skipHudBlur, boolean skipScreenFilters, boolean skipHandShaders,
                               boolean skipModuleParticles, float particleMultiplier, boolean limitWorldEffects,
                               boolean skipTrailBloom, boolean limitEntityEsp) {

        /** No limits. */
        public static final EffectLimits NONE = new EffectLimits(false, false, false, false, 1, false, false, false);

        /** The limits set now, {@link #NONE} when nothing sets them. */
        public static EffectLimits of(Overrides overrides) {
            EffectLimits limits = overrides == null ? null : overrides.get(EFFECT_LIMITS);
            return limits == null ? NONE : limits;
        }

        /** {@code count} as the multiplier makes it: none when particles are off, else at least one. */
        public int particles(int count) {
            if (skipModuleParticles || particleMultiplier <= 0) {
                return 0;
            }
            return Math.max(1, Math.round(count * particleMultiplier));
        }
    }
}
