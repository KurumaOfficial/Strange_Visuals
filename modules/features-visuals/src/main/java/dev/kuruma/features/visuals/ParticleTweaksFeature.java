package dev.kuruma.features.visuals;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.ParticleLooks;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;

/**
 * Tunes how chosen vanilla particles look: totem, firework, explosion, hit marks, portal, ash and
 * white ash, each with its own tint, size, speed and amount. Only the look of particles that
 * vanilla already spawns changes; nothing is added where vanilla shows nothing.
 *
 * <p>The hook is in the particle engine ({@code ParticleLooks}, ADR-0311).
 */
public final class ParticleTweaksFeature extends Feature {

    /** The kinds that can be tuned, with the vanilla particle types each stands for. */
    enum Kind {
        TOTEM("totem", ParticleTypes.TOTEM_OF_UNDYING, 0xFF55FFAA),
        FIREWORK("firework", ParticleTypes.FIREWORK, 0xFFFFC857),
        EXPLOSION("explosion", ParticleTypes.EXPLOSION, 0xFFFF7A59),
        DAMAGE("damage", ParticleTypes.DAMAGE_INDICATOR, 0xFFFF4D6D),
        PORTAL("portal", ParticleTypes.PORTAL, 0xFFB388FF, ParticleTypes.REVERSE_PORTAL),
        ASH("ash", ParticleTypes.ASH, 0xFFFF8A4C),
        WHITE_ASH("whiteash", ParticleTypes.WHITE_ASH, 0xFF9AD1FF);

        private final String id;
        private final int tint;
        private final ParticleType<?>[] types;

        Kind(String id, ParticleType<?> type, int tint, ParticleType<?>... more) {
            this.id = id;
            this.tint = tint;
            ParticleType<?>[] all = new ParticleType<?>[more.length + 1];
            all[0] = type;
            System.arraycopy(more, 0, all, 1, more.length);
            this.types = all;
        }
    }

    /** One kind's settings. */
    private final class Tuning {

        final Kind kind;
        final GroupSetting group;
        final BooleanSetting tinted;
        final ColorSetting tint;
        final FloatSetting size;
        final FloatSetting speed;
        final FloatSetting count;

        Tuning(Kind kind) {
            this.kind = kind;
            group = settings().group(kind.id, true, false);
            tinted = settings().in(group).bool(kind.id + "tinted", false);
            tint = settings().in(group).when(tinted::get).color(kind.id + "tint", kind.tint);
            size = settings().in(group).steppedFloat(kind.id + "size", 1.0f, 0.25f, 3.0f, 0.05f);
            speed = settings().in(group).steppedFloat(kind.id + "speed", 1.0f, 0.1f, 3.0f, 0.05f);
            count = settings().in(group).steppedFloat(kind.id + "count", 1.0f, 0.0f, 4.0f, 0.05f);
        }

        ParticleLooks.Look look() {
            return new ParticleLooks.Look(tinted.get() ? tint.get() & 0xFFFFFF : -1, size.get(), speed.get(), count.get());
        }

        void onChange(Runnable apply) {
            group.addListener(ignored -> apply.run());
            tinted.addListener(ignored -> apply.run());
            tint.addListener(ignored -> apply.run());
            size.addListener(ignored -> apply.run());
            speed.addListener(ignored -> apply.run());
            count.addListener(ignored -> apply.run());
        }
    }

    private final List<Tuning> tunings = new ArrayList<>();
    private Overrides overrides;

    public ParticleTweaksFeature() {
        super("particletweaks", FeatureCategory.VISUALS);
        for (Kind kind : Kind.values()) {
            Tuning tuning = new Tuning(kind);
            tuning.onChange(this::apply);
            tunings.add(tuning);
        }
    }

    /** The looks of the kinds that are switched on and change something. */
    static Map<ParticleType<?>, ParticleLooks.Look> looks(List<Kind> kinds, List<ParticleLooks.Look> looks) {
        Map<ParticleType<?>, ParticleLooks.Look> map = new HashMap<>();
        for (int i = 0; i < kinds.size(); i++) {
            ParticleLooks.Look look = looks.get(i);
            if (look != null && !look.neutral()) {
                for (ParticleType<?> type : kinds.get(i).types) {
                    map.put(type, look);
                }
            }
        }
        return map;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.PARTICLE_LOOKS);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides == null) {
            return;
        }
        List<Kind> kinds = new ArrayList<>();
        List<ParticleLooks.Look> looks = new ArrayList<>();
        for (Tuning tuning : tunings) {
            kinds.add(tuning.kind);
            looks.add(tuning.group.get() ? tuning.look() : null);
        }
        Map<ParticleType<?>, ParticleLooks.Look> map = looks(kinds, looks);
        if (map.isEmpty()) {
            overrides.clear(OverrideSlots.PARTICLE_LOOKS);
        } else {
            overrides.set(OverrideSlots.PARTICLE_LOOKS, new ParticleLooks(map));
        }
    }
}
