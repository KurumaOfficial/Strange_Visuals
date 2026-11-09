package dev.kuruma.features.client.particles;

/**
 * Initial-motion choices for a shared world particle.
 *
 * <p>{@link #GAUSSIAN} is Soup's hit/kill burst motion ({@code speed × 0.05} per axis).
 * {@link #BASE} is Soup's ambient/geometric motion, which depends only on the physics mode.</p>
 */
public enum ParticleMotion {
    GAUSSIAN,
    BASE
}
