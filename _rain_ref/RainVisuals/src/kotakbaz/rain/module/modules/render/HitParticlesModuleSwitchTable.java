package kotakbaz.rain.module.modules.render;

public final class HitParticlesModuleSwitchTable {
    static {
        int[] var0 = new int[HitParticlesModuleParticlePhysics.values().length];

        try {
            var0[HitParticlesModuleParticlePhysics.EXPLOSION.ordinal()] = 1;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[HitParticlesModuleParticlePhysics.BOUNCE.ordinal()] = 2;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}
