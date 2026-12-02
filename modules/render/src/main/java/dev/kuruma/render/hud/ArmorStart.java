package dev.kuruma.render.hud;

/**
 * Where the armour stands beside the hotbar until the user moves it (ADR-0333): on the side of the main
 * hand, past the offhand slot and the attack indicator the hotbar draws at its sides, and flush with the
 * bottom of the screen like the hotbar. The layouts that let the user place the armour anywhere start it
 * here instead of in the corner.
 */
public final class ArmorStart {

    /** The hotbar's half width. */
    private static final float HALF_HOTBAR = 91;
    /** Past the hotbar's side slot (22 wide, 7 from the bar) and the attack indicator (18 wide), with air. */
    private static final float GAP = 28;

    private ArmorStart() {
    }

    /** Left edge of a plate {@code width} wide; kept on the screen. */
    public static float x(int screenWidth, boolean rightHanded, float width) {
        float x = rightHanded ? screenWidth / 2f + HALF_HOTBAR + GAP : screenWidth / 2f - HALF_HOTBAR - GAP - width;
        return Math.max(0, Math.min(x, screenWidth - width));
    }

    /** Top edge of a plate {@code height} tall: its bottom on the hotbar's bottom. */
    public static float y(int screenHeight, float height) {
        return Math.max(0, screenHeight - height);
    }
}
