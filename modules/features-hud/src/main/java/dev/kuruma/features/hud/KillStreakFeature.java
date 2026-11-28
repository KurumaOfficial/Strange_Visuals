package dev.kuruma.features.hud;

import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.Sounds;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.KillStreakView;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;

/**
 * Kill streak (ADR-0187): style 5's KillStreak. A kill counts when a living target the player hurt
 * - by a confirmed swing, or by a damage the game shows came from the player or the player's
 * projectile - is seen with no health left while it is still in the world. A target that only
 * leaves the world does not count. Players always count, mobs by the setting, armour stands and
 * client-only entities never. Kills within the window go on with the streak; from the second the
 * card shows for three seconds and a new tier is announced by voice.
 */
public final class KillStreakFeature extends Feature implements KillStreakView, Attacks.Listener {

    /** A hurt target is remembered this long. */
    static final long DAMAGE_MILLIS = 4_500;
    /** The voice lines of the five tiers, from double kill to rampage. */
    static final String[] VOICES = {
        "killstreak/double_kill", "killstreak/triple_kill", "killstreak/mega_kill", "killstreak/monster_kill",
        "killstreak/rampage"};
    private static final String[] TITLES = {
        "hud.killstreak.tier.0", "hud.killstreak.tier.1", "hud.killstreak.tier.2", "hud.killstreak.tier.3",
        "hud.killstreak.tier.4"};

    private final FloatSetting window = settings().steppedFloat("window", 10, 2, 60, 1);
    private final BooleanSetting countMobs = settings().bool("countmobs", true);
    private final BooleanSetting comboTimer = settings().bool("combotimer", true);
    private final BooleanSetting themeAccent = settings().bool("themeaccent", true);
    private final BooleanSetting voice = settings().bool("voice", true);
    private final FloatSetting voiceVolume = settings().when(() -> voice.get()).steppedFloat("voicevolume", 130, 0, 200, 5);

    private final Map<Entity, Long> hurt = new IdentityHashMap<>();
    private final Streak streak = new Streak();
    private Attacks attacks;
    private Sounds sounds;
    private LocalizationService lang;
    private ClientLevel level;

    public KillStreakFeature() {
        super("killstreak", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        attacks = services.require(Attacks.class);
        sounds = services.require(Sounds.class);
        lang = services.require(LocalizationService.class);
        attacks.addListener(this);
        reset();
        services.require(Hud.class).show(HudElements.KILL_STREAK, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.KILL_STREAK);
        if (attacks != null) {
            attacks.removeListener(this);
        }
        reset();
    }

    private void reset() {
        hurt.clear();
        streak.reset();
        level = null;
    }

    @Override
    public void afterAttack(Entity target) {
        if (target instanceof LivingEntity living && counted(living) && living.isAlive() && living.getHealth() > 0) {
            // Only a living target: the corpse stays clickable while it falls over.
            hurt.put(living, System.currentTimeMillis());
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null) {
            reset();
            return;
        }
        if (minecraft.level != level) {
            reset();
            level = minecraft.level;
        }
        long now = System.currentTimeMillis();
        streak.expire(now, windowMillis());
        for (Entity entity : minecraft.level.entitiesForRendering()) {
            if (entity instanceof LivingEntity living && counted(living) && living.isAlive() && living.getHealth() > 0
                && byPlayer(living.getLastDamageSource(), player)) {
                hurt.put(living, now);
            }
        }
        Iterator<Map.Entry<Entity, Long>> entries = hurt.entrySet().iterator();
        while (entries.hasNext()) {
            Map.Entry<Entity, Long> entry = entries.next();
            Entity entity = entry.getKey();
            if (now - entry.getValue() > DAMAGE_MILLIS || entity.level() != minecraft.level) {
                entries.remove();
            } else if (entity instanceof LivingEntity living && (!living.isAlive() || living.getHealth() <= 0)) {
                entries.remove();
                int tier = streak.kill(now, windowMillis());
                if (tier >= 0) {
                    announce(tier);
                }
            } else if (entity.isRemoved()) {
                // Gone without dying in sight: out of range, logged out or unloaded.
                entries.remove();
            }
        }
    }

    /** Players other than the player always, mobs by the setting, nothing else and no client-only entity. */
    private boolean counted(LivingEntity entity) {
        if (entity.getId() < 0) {
            return false;
        }
        if (entity instanceof Mob) {
            return countMobs.get();
        }
        return entity instanceof Player && entity != Minecraft.getInstance().player;
    }

    /** Whether the game says the damage came from {@code player} or a projectile of theirs. */
    static boolean byPlayer(DamageSource source, Player player) {
        if (source == null) {
            return false;
        }
        if (source.getEntity() == player) {
            return true;
        }
        return source.getDirectEntity() instanceof Projectile projectile && projectile.getOwner() != null
            && projectile.getOwner().getUUID().equals(player.getUUID());
    }

    private long windowMillis() {
        return (long) (window.get() * 1000);
    }

    private void announce(int tier) {
        float volume = voiceVolume.get() / 100f;
        if (voice.get() && volume > 0 && sounds != null) {
            sounds.play(VOICES[tier], volume, 1);
        }
    }

    @Override
    public int kills() {
        return streak.kills;
    }

    @Override
    public int tier() {
        return streak.tier;
    }

    @Override
    public int previousTier() {
        return streak.previousTier;
    }

    @Override
    public long lastKill() {
        return streak.lastKill;
    }

    @Override
    public long appeared() {
        return streak.appeared;
    }

    @Override
    public CharSequence title() {
        return lang == null ? "" : lang.get(TITLES[Math.max(0, streak.tier)]);
    }

    @Override
    public CharSequence overline() {
        return lang == null ? "" : lang.get("hud.killstreak.overline");
    }

    @Override
    public boolean timerBar() {
        return comboTimer.get();
    }

    @Override
    public boolean themeAccent() {
        return themeAccent.get();
    }

    /**
     * The streak's counting, as the reference keeps it: the card's three seconds and the window to
     * go on are separate, so a streak can go on after its card has gone and comes back with it.
     */
    static final class Streak {

        int kills;
        int tier = -1;
        int previousTier = -1;
        long lastKill;
        long appeared;

        void reset() {
            kills = 0;
            tier = -1;
            previousTier = -1;
        }

        /** Ends the streak once the window has passed since its last kill. */
        void expire(long now, long window) {
            if (kills > 0 && now - lastKill > window) {
                reset();
            }
        }

        /** Counts a kill at {@code now}; returns the new tier to announce, or -1. */
        int kill(long now, long window) {
            expire(now, window);
            boolean hidden = kills < 2 || now - lastKill > DISPLAY_MILLIS + FADE_MILLIS;
            kills++;
            lastKill = now;
            if (kills < 2) {
                return -1;
            }
            int next = Math.min(kills - 2, TOP_TIER);
            boolean up = next != tier;
            if (up || hidden) {
                // The dots move only when the tier changes; a repeat shows them still.
                previousTier = up ? tier : next;
                tier = next;
                appeared = now;
            }
            return up ? next : -1;
        }
    }
}
