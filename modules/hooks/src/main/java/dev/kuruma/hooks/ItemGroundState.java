package dev.kuruma.hooks;

/** Whether a dropped item lay on the ground when its render state was taken. */
public interface ItemGroundState {

    boolean kuruma$onGround();

    void kuruma$onGround(boolean onGround);
}
