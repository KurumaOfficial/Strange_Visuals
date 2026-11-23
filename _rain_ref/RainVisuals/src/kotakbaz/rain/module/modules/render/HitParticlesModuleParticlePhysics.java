package kotakbaz.rain.module.modules.render;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum HitParticlesModuleParticlePhysics {
    EXPLOSION,
    BOUNCE;

    private static final EnumEntries<HitParticlesModuleParticlePhysics> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<HitParticlesModuleParticlePhysics> getEntries() {
        return $ENTRIES;
    }
}
