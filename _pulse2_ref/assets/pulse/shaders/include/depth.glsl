#ifndef PULSE_DEPTH_GLSL
#define PULSE_DEPTH_GLSL

// 26.3 depth conventions for shaders that read a depth texture.
//
// Depth is reversed-Z: the far plane and the cleared depth (sky) are 0.0, the near plane is 1.0
// (RenderSystem.DEFAULT_DEPTH_CLEAR_VALUE = 0.0, Projection.getMatrix swaps near and far).
// For the same near/far planes a reversed depth value is exactly 1.0 minus the 1.21.11 value,
// so a 1.21.11 test "depth >= 1.0 - e" (sky) becomes "depth <= e" and "a < b" (a is nearer)
// becomes "a > b".
//
// NDC z depends on the device: zero-to-one (Vulkan, GL with ARB_clip_control) or -1..1.
// The engine defines RENDERPEARL_DEPTH_IS_ZERO_TO_ONE for the former (GlslCompiler); vanilla
// oit_common.glsl uses the same switch. Matrices that unproject with this NDC z must be built
// from the reversed-Z projection the scene was rendered with.

const float PULSE_DEPTH_FAR = 0.0;
const float PULSE_DEPTH_NEAR = 1.0;

float pulse_depth_to_ndc(float deviceDepth) {
#ifdef RENDERPEARL_DEPTH_IS_ZERO_TO_ONE
    return deviceDepth;
#else
    return deviceDepth * 2.0 - 1.0;
#endif
}

#endif
