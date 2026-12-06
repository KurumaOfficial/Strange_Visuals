package dev.kuruma.features.visuals;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.EntityTexture;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.StringSetting;
import dev.kuruma.features.visuals.companion.CompanionKind;
import dev.kuruma.features.visuals.companion.CompanionMotion;
import dev.kuruma.features.visuals.companion.RavenScene;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.fish.Pufferfish;
import org.joml.Quaternionf;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A creature that follows one's own player - a bat, a parrot, a fairy, a bee, a vex, an axolotl, a
 * fox, a pig, a frog, a pufferfish, a slime or a raven - drawn with the game's own model of it, on the client only
 * (ADR-0425, ADR-0473, ADR-0474). The raven is the parrot's model in a picture of our own: the picture is put in the
 * texture manager while a raven exists and taken out when none does, and only our creatures' render states are drawn
 * with it, so parrots in the world keep their own.
 * Each is an item of the cosmetics menu; one is worn at a time. The creature is a client-side entity
 * that never joins the world: it is ticked here at the game's rate, placed by {@link CompanionMotion}
 * and submitted in the entity pass, so nothing is sent and nothing else sees it.
 *
 * <p>The doll of the wardrobe shows the worn creature, or the one being tried on (ADR-0476): a creature of another
 * kind than the worn one is a second body of its own, ticked while the doll is drawn and dropped two seconds after
 * it is not, so trying one on never remakes the creature in the world.
 *
 * <p>The raven has a scene of its own (ADR-0483), played by its key or its menu button: it rises, a flock of ravens in
 * its picture circles the player in dark smoke and breaks away ({@link RavenScene}); the flock is the raven's render
 * state submitted again at each bird's place. Nothing of it is heard: the scene has no sounds.
 *
 * <p>While no companion is worn the entity pass is not asked for anything (the override slot is
 * empty) and no creature exists. Outside the raven's scene the per-frame work allocates nothing of its own: the
 * creature and its render state are made once when it is put on.
 */
public final class CompanionsFeature extends Feature implements WorldRender.EntityEffect {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/cosmetics");
    private static final long TICK_MILLIS = 50L;
    private static final int MAX_CATCH_UP = 3;
    private static final long DOLL_IDLE_MILLIS = 2000L;

    private final StringSetting worn = settings().string("worn", "", 32);
    private final FloatSetting radius = settings().steppedFloat("radius", 0.65f, 0.15f, 2.5f, 0.01f);
    private final FloatSetting height = settings().steppedFloat("height", 0.95f, -0.5f, 3.0f, 0.01f);
    private final FloatSetting speed = settings().steppedFloat("speed", 1.15f, 0.05f, 5.0f, 0.01f);
    private final FloatSetting scale = settings().steppedFloat("scale", 0.55f, 0.15f, 2.0f, 0.01f);
    private final BooleanSetting firstPerson = settings().bool("firstperson", true);
    private final KeyBindSetting sceneKey = settings().keyBind("scenekey", KeyBindSetting.UNBOUND);
    private final Setting<?> scenePlay = settings().action("sceneplay", this::playScene);

    private final CompanionMotion motion = new CompanionMotion();
    private final Quaternionf turn = new Quaternionf();
    private final Body world = new Body();
    private final Body doll = new Body();
    private final RavenScene scene = new RavenScene();
    private final double[] bird = new double[5];
    private EntityRenderState flock;
    private EntityRenderer<Entity, EntityRenderState> flockRenderer;
    private boolean sceneHeld;
    private final Map<CompanionKind, Identifier> pictures = new EnumMap<>(CompanionKind.class);
    private final EntityTexture pictureSwap = this::pictureFor;
    private Overrides overrides;
    private long dollSeen;
    private boolean installed;
    private boolean swapping;
    private String failed = "";

    /** One creature, made for a kind in a level, with its renderer, render state and tick clock. */
    private static final class Body {
        Entity creature;
        CompanionKind kind;
        ClientLevel level;
        EntityRenderer<Entity, EntityRenderState> renderer;
        EntityRenderState state;
        long lastTick;

        boolean holds(CompanionKind wanted, ClientLevel in) {
            return creature != null && kind == wanted && level == in;
        }

        void clear() {
            creature = null;
            kind = null;
            level = null;
            renderer = null;
            state = null;
            lastTick = 0L;
        }
    }

    public CompanionsFeature() {
        super("companions", FeatureCategory.VISUALS);
    }

    @Override
    public boolean alwaysEnabled() {
        return true;
    }

    @Override
    public boolean visibleInMenu() {
        return false;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        var cosmetics = services.require(Cosmetics.class);
        List<Setting<?>> shown = List.of(radius, height, speed, scale, firstPerson);
        var category = new Cosmetics.Category("companions", "cosmetics.category.companions");
        for (CompanionKind kind : CompanionKind.values()) {
            cosmetics.register(category, new Cosmetics.Item("companion_" + kind.id(), "cosmetics.companion." + kind.id(),
                "cosmetics.companion.desc", kind == CompanionKind.RAVEN ? ravenSettings(shown) : shown, () -> kind.id().equals(worn.value()), on -> wear(kind, on),
                (pose, collector, light, state, model) -> { },
                (pose, collector, light, state, model) -> drawBesideDoll(kind, pose, collector)));
        }
        sync();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        sync();
        Minecraft minecraft = Minecraft.getInstance();
        boolean down = sceneKey.isBound() && minecraft.screen == null && sceneKey.isDown(minecraft.getWindow());
        if (down && !sceneHeld) {
            playScene();
        }
        sceneHeld = down;
        smoke(minecraft);
    }

    private List<Setting<?>> ravenSettings(List<Setting<?>> shown) {
        var list = new ArrayList<Setting<?>>(shown);
        list.add(sceneKey);
        list.add(scenePlay);
        return List.copyOf(list);
    }

    /** Starts the raven's scene (ADR-0483) when the raven is worn and in the world; nothing otherwise. */
    private void playScene() {
        if (CompanionKind.of(worn.value()) == CompanionKind.RAVEN && world.creature != null) {
            scene.start(Util.getMillis());
        }
    }

    /** Dark smoke about the player while the flock circles; client-side particles only. */
    private void smoke(Minecraft minecraft) {
        long elapsed = scene.elapsed(Util.getMillis());
        LocalPlayer player = minecraft.player;
        if (elapsed < 0L || player == null || minecraft.level == null) {
            return;
        }
        float thick = RavenScene.smoke(elapsed);
        var random = player.getRandom();
        // A thin veil: the birds have to show through it. Ink now and then, grey smoke otherwise.
        int count = random.nextFloat() < thick * 0.9f ? (random.nextFloat() < thick * 0.5f ? 2 : 1) : 0;
        for (int i = 0; i < count; i++) {
            double angle = random.nextDouble() * Math.PI * 2.0;
            double r = 0.5 + random.nextDouble() * 0.5;
            minecraft.level.addParticle(random.nextInt(4) == 0 ? ParticleTypes.SQUID_INK : ParticleTypes.SMOKE,
                player.getX() + Math.cos(angle) * r, player.getY() + random.nextDouble() * 1.8,
                player.getZ() + Math.sin(angle) * r, 0.0, 0.02, 0.0);
        }
    }

    private void wear(CompanionKind kind, boolean on) {
        if (on) {
            worn.set(kind.id());
        } else if (kind.id().equals(worn.value())) {
            worn.set("");
        }
        sync();
    }

    /**
     * Fills the entity pass slot while a companion is worn, and empties it (and drops the creature) when none is;
     * drops the doll's creature once the doll is no longer drawn, and pictures no creature uses.
     */
    private void sync() {
        if (overrides == null) {
            return;
        }
        boolean want = CompanionKind.of(worn.value()) != null;
        if (want && !installed) {
            overrides.set(OverrideSlots.COMPANION_MODEL, this);
            installed = true;
        } else if (!want && installed) {
            overrides.clear(OverrideSlots.COMPANION_MODEL);
            installed = false;
            world.clear();
            motion.reset();
            scene.stop();
        }
        if (doll.creature != null && Util.getMillis() - dollSeen > DOLL_IDLE_MILLIS) {
            doll.clear();
        }
        dropUnusedPictures();
        if (!worn.value().equals(failed)) {
            failed = "";
        }
    }

    @Override
    public void submit(PoseStack pose, CameraRenderState camera, SubmitNodeCollector collector) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        CompanionKind kind = CompanionKind.of(worn.value());
        long elapsed = scene.elapsed(Util.getMillis());
        if (kind == null || player == null || minecraft.level == null || player.isSpectator()
            || minecraft.options.getCameraType().isFirstPerson() && !firstPerson.get() && elapsed < 0L
            || !ensure(world, minecraft.level, kind)) {
            return;
        }
        float partial = advance(player, kind);
        Entity creature = world.creature;
        if (creature == null) {
            return;
        }
        float size = scale.get();
        double x = creature.xo + (creature.getX() - creature.xo) * partial;
        double y = creature.yo + (creature.getY() - creature.yo) * partial;
        double z = creature.zo + (creature.getZ() - creature.zo) * partial;
        y += RavenScene.LIFT * RavenScene.rise(elapsed);
        world.renderer.extractRenderState(creature, world.state, partial);
        pose.pushPose();
        pose.translate(x - camera.pos.x, y - camera.pos.y, z - camera.pos.z);
        pose.scale(size, size, size);
        minecraft.getEntityRenderDispatcher().submit(world.state, camera, 0.0, 0.0, 0.0, pose, collector);
        pose.popPose();
        if (elapsed >= 0L && kind == CompanionKind.RAVEN) {
            drawFlock(player, creature, elapsed, partial, size, pose, camera, collector);
        }
    }

    /**
     * The flock of the raven's scene (ADR-0483): the raven's render state once more, without its shadow, submitted at
     * each bird's place and turned its way; a bird going away shrinks, as the entity pass draws no see-through bodies.
     */
    private void drawFlock(LocalPlayer player, Entity creature, long elapsed, float partial, float size, PoseStack pose,
                           CameraRenderState camera, SubmitNodeCollector collector) {
        if (flock == null || flockRenderer != world.renderer) {
            flockRenderer = world.renderer;
            flock = world.renderer.createRenderState();
        }
        flockRenderer.extractRenderState(creature, flock, partial);
        flock.shadowRadius = 0.0f;
        flock.shadowPieces.clear();
        float facing = flock instanceof LivingEntityRenderState living ? living.bodyRot : 0.0f;
        var feet = player.getPosition(partial);
        var dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
        for (int i = 0; i < RavenScene.FLOCK; i++) {
            if (!RavenScene.bird(i, elapsed, bird)) {
                continue;
            }
            float each = (float) (size * bird[4]);
            pose.pushPose();
            pose.translate(feet.x + bird[0] - camera.pos.x, feet.y + bird[1] - camera.pos.y, feet.z + bird[2] - camera.pos.z);
            // The renderer turns the body by its own yaw; this turn makes up the difference to the bird's.
            pose.mulPose(Axis.YP.rotationDegrees(facing - (float) bird[3]));
            pose.scale(each, each, each);
            dispatcher.submit(flock, camera, 0.0, 0.0, 0.0, pose, collector);
            pose.popPose();
        }
    }

    /** The creature, standing beside the doll of the cosmetics menu, turned to face the front. */
    private void drawBesideDoll(CompanionKind kind, PoseStack pose, SubmitNodeCollector collector) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        long now = Util.getMillis();
        dollSeen = now;
        Body body;
        if (world.holds(kind, minecraft.level)) {
            body = world;
        } else if (ensure(doll, minecraft.level, kind)) {
            body = doll;
            tickDoll(minecraft.player, now);
        } else {
            return;
        }
        float partial = Math.min(1.0f, (now - body.lastTick) / (float) TICK_MILLIS);
        body.renderer.extractRenderState(body.creature, body.state, partial);
        float size = scale.get();
        pose.pushPose();
        pose.translate(-0.55f, 1.501f, -0.45f);
        pose.mulPose(turn.rotationZ((float) Math.PI));
        pose.scale(size, size, size);
        minecraft.getEntityRenderDispatcher().submit(body.state, DOLL_CAMERA, 0.0, 0.0, 0.0, pose, collector);
        pose.popPose();
    }

    private static final CameraRenderState DOLL_CAMERA = new CameraRenderState();

    /** Makes the creature of {@code kind} for {@code level} in {@code body} when it holds none; {@code false} when it cannot be made. */
    @SuppressWarnings("unchecked")
    private boolean ensure(Body body, ClientLevel level, CompanionKind kind) {
        if (body.holds(kind, level)) {
            return true;
        }
        if (kind.id().equals(failed)) {
            return false;
        }
        body.clear();
        if (body == world) {
            motion.reset();
        }
        try {
            Entity made = kind.type().create(level, EntitySpawnReason.LOAD);
            if (made == null) {
                throw new IllegalStateException("no creature of " + kind.id());
            }
            made.setSilent(true);
            made.setNoGravity(true);
            made.setInvulnerable(true);
            made.noPhysics = true;
            if (made instanceof Mob mob) {
                mob.setNoAi(true);
            }
            body.renderer = (EntityRenderer<Entity, EntityRenderState>) Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(made);
            body.state = body.renderer.createRenderState();
            body.creature = made;
            body.kind = kind;
            body.level = level;
            usePicture(kind);
            return true;
        } catch (RuntimeException e) {
            failed = kind.id();
            body.clear();
            LOGGER.error("Companion '{}' cannot be made; it is not drawn", kind.id(), e);
            return false;
        }
    }

    /** The picture drawn on one of our creatures in place of the game's, or {@code null} for any other entity. */
    private Identifier pictureFor(LivingEntityRenderState state) {
        if (state == world.state && world.kind != null) {
            return pictures.get(world.kind);
        }
        if (state == flock && world.kind != null) {
            return pictures.get(world.kind);
        }
        if (state == doll.state && doll.kind != null) {
            return pictures.get(doll.kind);
        }
        return null;
    }

    /**
     * Puts the picture of {@code kind}, if it has one, in the texture manager and fills the entity texture slot.
     * Render thread, once per creature made.
     */
    private void usePicture(CompanionKind kind) {
        if (kind.picture() == null || pictures.containsKey(kind)) {
            return;
        }
        try (InputStream in = CompanionsFeature.class.getResourceAsStream(kind.picture())) {
            if (in == null) {
                LOGGER.error("The picture {} of companion '{}' is missing; it keeps the creature's own", kind.picture(), kind.id());
                return;
            }
            NativeImage image = NativeImage.read(in);
            Identifier id = Identifier.fromNamespaceAndPath("kuruma", "companions/" + kind.id());
            Minecraft.getInstance().getTextureManager().register(id, new DynamicTexture(() -> "kuruma companion", image));
            pictures.put(kind, id);
            if (!swapping) {
                overrides.set(OverrideSlots.ENTITY_TEXTURE, pictureSwap);
                swapping = true;
            }
        } catch (IOException e) {
            LOGGER.error("The picture {} of companion '{}' cannot be read; it keeps the creature's own", kind.picture(), kind.id(), e);
        }
    }

    private void dropUnusedPictures() {
        if (pictures.isEmpty()) {
            return;
        }
        var each = pictures.entrySet().iterator();
        while (each.hasNext()) {
            var entry = each.next();
            if (entry.getKey() != world.kind && entry.getKey() != doll.kind) {
                Minecraft.getInstance().getTextureManager().release(entry.getValue());
                each.remove();
            }
        }
        if (pictures.isEmpty() && swapping) {
            overrides.clear(OverrideSlots.ENTITY_TEXTURE);
            swapping = false;
        }
    }

    /** Ticks the worn creature for the time that has passed, at most a few ticks at once; returns how far into the next tick it is. */
    private float advance(LocalPlayer player, CompanionKind kind) {
        long now = Util.getMillis();
        if (world.lastTick == 0L || now - world.lastTick > TICK_MILLIS * 10L) {
            world.lastTick = now - TICK_MILLIS;
            motion.reset();
        }
        int ticks = 0;
        while (world.creature != null && now - world.lastTick >= TICK_MILLIS && ticks < MAX_CATCH_UP) {
            tick(player, kind);
            world.lastTick += TICK_MILLIS;
            ticks++;
        }
        if (now - world.lastTick >= TICK_MILLIS) {
            world.lastTick = now;
        }
        return Math.min(1.0f, (now - world.lastTick) / (float) TICK_MILLIS);
    }

    private void tick(LocalPlayer player, CompanionKind kind) {
        Entity creature = world.creature;
        creature.setOldPosAndRot();
        if (creature instanceof LivingEntity living) {
            living.yBodyRotO = living.yBodyRot;
            living.yHeadRotO = living.yHeadRot;
        }
        creature.tickCount++;
        motion.step(kind.gait(), player.getX(), player.getY(), player.getZ(), player.yBodyRot, player.onGround(),
            radius.get(), height.get(), speed.get());
        place(kind);
        puff(creature);
        creature.setDeltaMovement(motion.moveX, motion.moveY, motion.moveZ);
        if (!tickSafely(world, kind)) {
            return;
        }
        place(kind);
    }

    /**
     * Ticks the doll's own creature at the game's rate while the doll is drawn, so it moves as the worn one does; it
     * stays at the player (whose light it takes), facing the front.
     */
    private void tickDoll(LocalPlayer player, long now) {
        if (doll.lastTick == 0L || now - doll.lastTick > TICK_MILLIS * 10L) {
            doll.lastTick = now - TICK_MILLIS;
        }
        int ticks = 0;
        while (doll.creature != null && now - doll.lastTick >= TICK_MILLIS && ticks < MAX_CATCH_UP) {
            Entity creature = doll.creature;
            creature.setOldPosAndRot();
            creature.tickCount++;
            creature.setPos(player.getX(), player.getY() + 1.0, player.getZ());
            creature.setDeltaMovement(0.0, 0.0, 0.0);
            puff(creature);
            if (!tickSafely(doll, doll.kind)) {
                return;
            }
            creature.setPos(player.getX(), player.getY() + 1.0, player.getZ());
            doll.lastTick += TICK_MILLIS;
            ticks++;
        }
        if (now - doll.lastTick >= TICK_MILLIS) {
            doll.lastTick = now;
        }
    }

    private boolean tickSafely(Body body, CompanionKind kind) {
        try {
            body.creature.tick();
            return true;
        } catch (RuntimeException e) {
            failed = kind.id();
            body.clear();
            LOGGER.error("Companion '{}' failed while ticking; it is not drawn", kind.id(), e);
            return false;
        }
    }

    private static void puff(Entity creature) {
        if (creature instanceof Pufferfish fish) {
            int puff = CompanionMotion.puff(creature.tickCount * (TICK_MILLIS / 1000.0));
            if (fish.getPuffState() != puff) {
                fish.setPuffState(puff);
            }
        }
    }

    /** Puts the worn creature where the motion says, turned its way; the game's own tick moves it a little on its own. */
    private void place(CompanionKind kind) {
        Entity creature = world.creature;
        creature.setPos(motion.x, motion.y + motion.hop, motion.z);
        creature.setYRot(motion.yaw);
        creature.setXRot(0.0f);
        creature.setOnGround(motion.grounded(kind.gait()));
        if (creature instanceof LivingEntity living) {
            living.yBodyRot = motion.yaw;
            living.yHeadRot = motion.yaw;
        }
    }
}
