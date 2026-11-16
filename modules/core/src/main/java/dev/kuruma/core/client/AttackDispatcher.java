package dev.kuruma.core.client;

import dev.kuruma.api.client.Attacks;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Passes the player's attacks to the listeners in the order they were added; one failing does not
 * stop the rest.
 *
 * <p>An attack on a living entity waits up to 0.3 s for the target to show the hit - a higher hurt
 * time, less health, or death - checked each tick; then the listeners are told it landed. Strength
 * and the critical and sweep conditions are read just before the attack is sent, while the
 * strength is still the one the attack uses.
 */
public final class AttackDispatcher implements Attacks {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/attacks");
    private static final long CONFIRMATION_MILLIS = 300;

    private final List<Listener> listeners = new CopyOnWriteArrayList<>();
    private final Map<Integer, Pending> pending = new HashMap<>();
    private float strength;
    private boolean critical;
    private boolean sweeping;
    private long lastLanded;

    private record Pending(int entityId, int hurtTimeBefore, float healthBefore, float strength, boolean critical,
                           boolean sweeping, long expires) {
    }

    @Override
    public void addListener(Listener listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(Listener listener) {
        listeners.remove(listener);
    }

    @Override
    public long lastLanded() {
        return lastLanded;
    }

    @Override
    public void before(Entity target) {
        LocalPlayer player = Minecraft.getInstance().player;
        strength = player == null ? 0 : player.getAttackStrengthScale(0.5f);
        critical = player != null && target instanceof LivingEntity && strength > 0.9f && criticalConditions(player);
        sweeping = player != null && strength > 0.9f && player.onGround() && player.isSprinting();
        for (Listener listener : listeners) {
            try {
                listener.beforeAttack(target);
            } catch (RuntimeException e) {
                LOGGER.error("An attack listener failed", e);
            }
        }
    }

    /** Vanilla's conditions for a critical hit, besides the strength. */
    private static boolean criticalConditions(LocalPlayer player) {
        return player.fallDistance > 0 && !player.onGround() && !player.isSprinting() && !player.onClimbable()
            && !player.isInWater() && !player.isPassenger() && !player.hasEffect(MobEffects.BLINDNESS);
    }

    @Override
    public void after(Entity target) {
        if (target instanceof LivingEntity living && !target.isRemoved()) {
            pending.put(target.getId(), new Pending(target.getId(), living.hurtTime, living.getHealth(), strength, critical,
                sweeping, System.currentTimeMillis() + CONFIRMATION_MILLIS));
        }
        for (Listener listener : listeners) {
            try {
                listener.afterAttack(target);
            } catch (RuntimeException e) {
                LOGGER.error("An attack listener failed", e);
            }
        }
    }

    /** Looks for the waiting attacks' hits; once a tick, before the features. */
    public void tick() {
        if (pending.isEmpty()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            pending.clear();
            return;
        }
        long now = System.currentTimeMillis();
        Iterator<Pending> waiting = pending.values().iterator();
        while (waiting.hasNext()) {
            Pending attack = waiting.next();
            if (!(minecraft.level.getEntity(attack.entityId()) instanceof LivingEntity living)) {
                waiting.remove();
                continue;
            }
            float health = living.getHealth();
            boolean lostHealth = health + 0.001f < attack.healthBefore();
            boolean killed = !living.isAlive() || living.deathTime > 0;
            if (living.hurtTime > attack.hurtTimeBefore() || lostHealth || killed) {
                waiting.remove();
                lastLanded = now;
                landed(new Hit(living, attack.healthBefore(), health, attack.strength(), attack.critical(), attack.sweeping(),
                    lostHealth || killed, killed));
            } else if (now > attack.expires()) {
                waiting.remove();
            }
        }
    }

    private void landed(Hit hit) {
        for (Listener listener : listeners) {
            try {
                listener.landed(hit);
            } catch (RuntimeException e) {
                LOGGER.error("An attack listener failed", e);
            }
        }
    }
}
