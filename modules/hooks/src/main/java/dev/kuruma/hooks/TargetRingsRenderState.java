package dev.kuruma.hooks;

/** Whether the living entity of a render snapshot goes into the target rings' mask (ADR-0120). */
public interface TargetRingsRenderState {

    boolean kuruma$ringMask();

    void kuruma$ringMask(boolean marked);
}
