#version 150

/**
 * Round Rectangle Fragment Shader
 * Port of original round.fsh from Holo_Visuals.
 *
 * Placed in minecraft namespace for automatic loading in 1.21.4.
 *
 * Supports:
 * - 4-corner gradient (color1-4)
 * - Rounded corners (radius)
 * - Outline with thickness (thickness, outlineColor)
 * - Edge softness (softness)
 *
 * @author Padej_ (original), Kuruma (port)
 * @since 4.0.0
 */

// === Gradient colors (4 corners) ===
uniform vec4 color1;  // top-left
uniform vec4 color2;  // bottom-left
uniform vec4 color3;  // top-right
uniform vec4 color4;  // bottom-right

// === Outline ===
uniform vec4 outlineColor;
uniform float thickness;  // outline thickness (0 = no outline)

// === Geometry ===
uniform vec2 size;      // size in pixels (scaled)
uniform vec2 location;  // position in screen coordinates
uniform vec4 radius;    // corner radius for each corner

// === Effects ===
uniform float softness; // edge blur (0 = sharp edge)

out vec4 fragColor;

/**
 * SDF for rounded rectangle.
 * @param center position relative to center
 * @param size half size
 * @param radius corner radii (topRight, bottomRight, topLeft, bottomLeft)
 * @return distance to edge (negative = inside)
 */
float roundedBoxSDF(vec2 center, vec2 size, vec4 radius) {
    // Select radius based on quadrant
    radius.xy = (center.x > 0.0) ? radius.xy : radius.zw;
    radius.x  = (center.y > 0.0) ? radius.x : radius.y;

    vec2 q = abs(center) - size + radius.x;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - radius.x;
}

/**
 * Creates gradient from 4 colors based on position.
 * Adds slight dithering to smooth gradient transitions.
 */
vec4 createGradient(vec2 coords, vec4 c1, vec4 c2, vec4 c3, vec4 c4) {
    // Bilinear interpolation of 4 corners
    vec4 color = mix(mix(c1, c2, coords.y), mix(c3, c4, coords.y), coords.x);

    // Dithering to eliminate banding
    float dither = mix(0.0019607843, -0.0019607843,
                       fract(sin(dot(coords.xy, vec2(12.9898, 78.233))) * 43758.5453));
    color += dither;

    return color;
}

void main() {
    // Calculate distance to edge
    vec2 halfSize = size / 2.0;
    float distance = roundedBoxSDF(gl_FragCoord.xy - location - halfSize, halfSize, radius);

    // Smooth alpha
    float smoothedAlpha = 1.0 - smoothstep(-1.0, thickness > 0.0 ? 1.0 : softness + 1.0, distance);
    float smoothedBorderAlpha = 1.0 - smoothstep(-softness, softness, distance);

    // Outline alpha
    float borderAlpha = 1.0 - smoothstep(thickness - 2.0, thickness, abs(distance));

    if (smoothedAlpha < 0.49 && thickness > 0.0) {
        // Only outline (inside is transparent)
        fragColor = vec4(outlineColor.rgb, smoothedBorderAlpha * outlineColor.a);
    } else {
        // Main color (gradient)
        vec2 gradCoords = (gl_FragCoord.xy - location) / size;
        vec4 gradient = createGradient(gradCoords, color1, color2, color3, color4);
        vec4 basicColor = vec4(gradient.rgb, gradient.a * smoothedAlpha);

        // Mix with outline if present
        vec4 outlineCol = thickness > 0.0 ? outlineColor : basicColor;
        fragColor = mix(vec4(gradient.rgb, 0.0), mix(basicColor, outlineCol, borderAlpha), smoothedAlpha);
    }
}
