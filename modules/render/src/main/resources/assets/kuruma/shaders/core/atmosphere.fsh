#version 150

// The atmosphere pass (ADR-0207): a procedural sky in ten looks with aurora and clouds, a wet
// world with ripples of falling drops and screen-space reflections, and volumetric ground fog,
// over the world image and its depth. Restored from the reference strings with only the dropped
// top-level braces put back (ADR-0208); the plain uniforms are gathered into one std140 block and
// one comment reworded; nothing else changed.

in vec2 uv;
out vec4 outColor;
uniform sampler2D scene;
uniform sampler2D depthTex;
layout(std140) uniform Atmosphere {
    mat4 invVP;
    mat4 VP;
    vec3 cam;
    float time;
    vec3 sunDir;
    float skyAmt;
    vec3 customHor;
    float wetAmt;
    vec3 customZen;
    float auroraAmt;
    float cloudAmt;
    float fogAmt;
    int skyMode;
    float fogHeight;
    float fogTexture;
    float fogRays;
    float fogDist;
};
float hash12(vec2 p) { vec3 p3 = fract(vec3(p.xyx) * 0.1031); p3 += dot(p3, p3.yzx + 33.33); return fract((p3.x + p3.y) * p3.z); }
float hash13(vec3 p) { p = fract(p * 0.1031); p += dot(p, p.zyx + 31.32); return fract((p.x + p.y) * p.z); }
float hash31(vec3 p) {
    p = fract(p * 0.1031);
    p += dot(p, p.zyx + 31.32);
    return fract((p.x + p.y) * p.z);
}
float noise(vec2 p) {
    vec2 i = floor(p), f = fract(p);
    vec2 u = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash12(i), hash12(i + vec2(1.0, 0.0)), u.x), mix(hash12(i + vec2(0.0, 1.0)), hash12(i + vec2(1.0, 1.0)), u.x), u.y);
}
float noise3D(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    vec3 u = f * f * (3.0 - 2.0 * f);
    return mix(
        mix(mix(hash31(i + vec3(0.0, 0.0, 0.0)), hash31(i + vec3(1.0, 0.0, 0.0)), u.x),
            mix(hash31(i + vec3(0.0, 1.0, 0.0)), hash31(i + vec3(1.0, 1.0, 0.0)), u.x), u.y),
        mix(mix(hash31(i + vec3(0.0, 0.0, 1.0)), hash31(i + vec3(1.0, 0.0, 1.0)), u.x),
            mix(hash31(i + vec3(0.0, 1.0, 1.0)), hash31(i + vec3(1.0, 1.0, 0.0)), u.x), u.y),
        u.z);
}
float fbm(vec2 p) {
    float v = 0.0, a = 0.5;
    mat2 r = mat2(0.8, -0.6, 0.6, 0.8);
    for (int i = 0; i < 5; ++i) { v += a * noise(p); p = r * p * 2.03 + 11.7; a *= 0.5; }
    return v;
}
float fbm3D(vec3 p) {
    float v = 0.0;
    float a = 0.52;
    for (int i = 0; i < 3; ++i) {
        v += a * noise3D(p);
        p = p * 2.15 + vec3(5.2, 1.3, 7.1);
        a *= 0.48;
    }
    return v;
}
void getAtmosphere(out vec3 hor, out vec3 zen, out vec3 sunC, out vec3 moonC, out vec3 fogAmb, out vec3 fogDir, vec3 dir) {
    float sh = sunDir.y;
    float day = smoothstep(-0.18, 0.22, sh);
    float night = 1.0 - smoothstep(-0.25, 0.0, sh);
    float dusk = 1.0 - smoothstep(0.0, 0.32, abs(sh + 0.03));
    float toSun = pow(max(dot(normalize(dir.xz + 1e-4), normalize(sunDir.xz + 1e-4)), 0.0), 2.0);
    if (skyMode == 1) {
        // Sunset Gold
        zen = mix(vec3(0.08, 0.04, 0.16), vec3(0.24, 0.12, 0.45), day);
        hor = mix(vec3(0.20, 0.08, 0.04), vec3(1.0, 0.60, 0.15), day);
        hor = mix(hor, vec3(1.0, 0.82, 0.35), toSun * 0.7);
        sunC = vec3(1.0, 0.85, 0.45) * 1.6;
        moonC = vec3(1.0, 0.75, 0.50);
        fogAmb = vec3(0.35, 0.18, 0.22);
        fogDir = vec3(1.0, 0.70, 0.25) * 1.5;
    } else if (skyMode == 2) {
        // Blood Moon
        zen = mix(vec3(0.03, 0.003, 0.008), vec3(0.12, 0.015, 0.03), day);
        hor = mix(vec3(0.35, 0.02, 0.02), vec3(0.65, 0.08, 0.06), day);
        hor = mix(hor, vec3(0.95, 0.12, 0.08), toSun * 0.6);
        sunC = vec3(1.0, 0.20, 0.10) * 1.5;
        moonC = vec3(1.0, 0.15, 0.08) * 1.8;
        fogAmb = vec3(0.12, 0.015, 0.02);
        fogDir = vec3(0.95, 0.12, 0.08) * 1.6;
    } else if (skyMode == 3) {
        // Twilight Purple
        zen = mix(vec3(0.06, 0.02, 0.18), vec3(0.18, 0.05, 0.45), day);
        hor = mix(vec3(0.45, 0.08, 0.35), vec3(0.96, 0.25, 0.62), day);
        hor = mix(hor, vec3(1.0, 0.45, 0.82), toSun * 0.6);
        sunC = vec3(1.0, 0.65, 0.90) * 1.4;
        moonC = vec3(0.70, 0.45, 1.0) * 1.5;
        fogAmb = vec3(0.22, 0.08, 0.35);
        fogDir = vec3(0.98, 0.32, 0.70) * 1.4;
    } else if (skyMode == 4) {
        // Cosmic Galaxy
        zen = mix(vec3(0.003, 0.005, 0.015), vec3(0.04, 0.08, 0.22), day);
        hor = mix(vec3(0.02, 0.05, 0.12), vec3(0.15, 0.28, 0.55), day);
        sunC = vec3(0.80, 0.92, 1.0) * 1.4;
        moonC = vec3(0.65, 0.85, 1.0) * 1.6;
        fogAmb = vec3(0.04, 0.06, 0.15);
        fogDir = vec3(0.55, 0.80, 1.0) * 1.3;
    } else if (skyMode == 5) {
        // Cyberpunk
        zen = mix(vec3(0.015, 0.05, 0.22), vec3(0.05, 0.12, 0.48), day);
        hor = mix(vec3(0.40, 0.03, 0.28), vec3(0.98, 0.10, 0.55), day);
        hor = mix(hor, vec3(0.10, 0.95, 1.0), toSun * 0.7);
        sunC = vec3(0.20, 0.95, 1.0) * 1.7;
        moonC = vec3(0.98, 0.15, 0.65) * 1.8;
        fogAmb = vec3(0.08, 0.05, 0.22);
        fogDir = vec3(0.98, 0.15, 0.62) * 1.5;
    } else if (skyMode == 6) {
        // Toxic Green
        zen = mix(vec3(0.008, 0.03, 0.015), vec3(0.02, 0.10, 0.04), day);
        hor = mix(vec3(0.08, 0.28, 0.07), vec3(0.25, 0.75, 0.20), day);
        hor = mix(hor, vec3(0.60, 1.0, 0.30), toSun * 0.6);
        sunC = vec3(0.70, 1.0, 0.30) * 1.5;
        moonC = vec3(0.45, 0.95, 0.35) * 1.6;
        fogAmb = vec3(0.05, 0.15, 0.06);
        fogDir = vec3(0.40, 0.95, 0.25) * 1.5;
    } else if (skyMode == 7) {
        // Dark Void / Eclipse
        zen = vec3(0.002, 0.003, 0.006);
        hor = mix(vec3(0.03, 0.04, 0.08), vec3(0.08, 0.12, 0.22), day);
        sunC = vec3(0.90, 0.95, 1.0) * 1.8;
        moonC = vec3(0.85, 0.90, 1.0) * 1.4;
        fogAmb = vec3(0.04, 0.05, 0.08);
        fogDir = vec3(0.85, 0.92, 1.0) * 1.5;
    } else if (skyMode == 8) {
        // Winter Frost
        zen = mix(vec3(0.02, 0.06, 0.18), vec3(0.08, 0.25, 0.62), day);
        hor = mix(vec3(0.12, 0.24, 0.38), vec3(0.74, 0.88, 0.98), day);
        sunC = vec3(0.95, 0.98, 1.0) * 1.5;
        moonC = vec3(0.85, 0.95, 1.0) * 1.5;
        fogAmb = vec3(0.30, 0.42, 0.55);
        fogDir = vec3(0.90, 0.95, 1.0) * 1.4;
    } else if (skyMode == 9) {
        // Custom
        zen = customZen;
        hor = customHor;
        sunC = mix(vec3(1.0), customHor * 1.3, 0.5);
        moonC = mix(vec3(0.8, 0.9, 1.0), customZen * 1.4, 0.5);
        fogAmb = customZen * 0.5;
        fogDir = customHor * 1.3;
    } else {
        // Realistic
        zen = mix(vec3(0.010, 0.016, 0.045), vec3(0.16, 0.36, 0.86), day);
        hor = mix(vec3(0.035, 0.045, 0.10), vec3(0.62, 0.78, 0.96), day);
        hor = mix(hor, vec3(1.0, 0.42, 0.16), dusk * (0.45 + 0.55 * toSun));
        zen = mix(zen, vec3(0.30, 0.20, 0.42), dusk * 0.45);
        sunC = mix(vec3(1.0, 0.55, 0.25), vec3(1.0, 0.95, 0.85), smoothstep(0.0, 0.4, sh));
        moonC = vec3(0.75, 0.8, 1.0);
        fogAmb = mix(vec3(0.035, 0.045, 0.09), vec3(0.58, 0.68, 0.80), day);
        fogDir = mix(vec3(0.55, 0.65, 0.85) * 0.4, sunC, day + dusk * 0.5);
    }
}
vec3 sky(vec3 dir, bool withSun) {
    float sh = sunDir.y;
    float day = smoothstep(-0.18, 0.22, sh);
    float night = 1.0 - smoothstep(-0.25, 0.0, sh);
    float dusk = 1.0 - smoothstep(0.0, 0.32, abs(sh + 0.03));
    float y = dir.y;
    float up = pow(clamp(y, 0.0, 1.0), 0.45);
    vec3 hor, zen, sunCol, moonCol, fogAmb, fogDir;
    getAtmosphere(hor, zen, sunCol, moonCol, fogAmb, fogDir, dir);
    vec3 c = mix(hor, zen, up);
    if (y < 0.0) c = mix(hor, hor * 0.35, smoothstep(0.0, -0.4, y));
    float mu = dot(dir, sunDir);
    float mm = dot(dir, -sunDir);
    if (withSun) {
        if (skyMode == 7) {
            float distToSun = 1.0 - max(mu, 0.0);
            float blackDisk = smoothstep(0.00045, 0.00035, distToSun);
            float coronaRing = smoothstep(0.0035, 0.0004, distToSun) * (1.0 - blackDisk);
            float angle = atan(dir.z - sunDir.z, dir.x - sunDir.x);
            float rayStreamers = 0.6 + 0.4 * sin(angle * 14.0 + fbm(vec2(angle * 3.0, time * 0.05)) * 6.0);
            float coronaGlow = pow(max(mu, 0.0), 380.0) * rayStreamers;
            c = mix(c, vec3(0.0), blackDisk);
            c += sunCol * (coronaRing * 6.5 + coronaGlow * 2.8 + pow(max(mu, 0.0), 8.0) * 0.15);
        } else {
            c += sunCol * (smoothstep(0.9993, 0.9997, mu) * 6.0 + pow(max(mu, 0.0), 350.0) * 1.6 + pow(max(mu, 0.0), 8.0) * 0.25 * (day + dusk));
            if (skyMode == 8 && mu > 0.0) {
                float halo = smoothstep(0.012, 0.0, abs(mu - 0.927));
                c += vec3(0.75, 0.90, 1.0) * halo * 0.5 * day;
            }
        }
        if (skyMode == 2) {
            float moonDisk = smoothstep(0.9990, 0.9996, mm);
            float moonCrater = 0.75 + 0.25 * noise(dir.xy * 80.0);
            c += moonCol * (moonDisk * 4.5 * moonCrater + pow(max(mm, 0.0), 220.0) * 2.2 + pow(max(mm, 0.0), 14.0) * 0.45);
        } else {
            c += moonCol * (smoothstep(0.9994, 0.9997, mm) * 1.8 + pow(max(mm, 0.0), 600.0) * 0.6) * night;
        }
    }
    float starVis = night;
    if (skyMode == 4) starVis = max(starVis, 0.85);
    if (skyMode == 7) starVis = max(starVis, 0.95);
    if (y > 0.0 && starVis > 0.0) {
        vec3 sd = dir * (skyMode == 4 ? 380.0 : 260.0);
        vec3 cell = floor(sd);
        float h = hash13(cell);
        float starThresh = (skyMode == 4) ? 0.991 : 0.9965;
        float star = step(starThresh, h) * smoothstep(0.55, 0.0, length(fract(sd) - 0.5));
        float tw = 0.6 + 0.4 * sin(time * (2.0 + h * 6.0) + h * 40.0);
        vec3 starColor = vec3(0.85, 0.92, 1.0);
        if (skyMode == 2) starColor = vec3(1.0, 0.35, 0.30);
        else if (skyMode == 3) starColor = mix(vec3(0.7, 0.9, 1.0), vec3(1.0, 0.5, 0.9), h);
        else if (skyMode == 4) starColor = mix(vec3(0.5, 0.8, 1.0), vec3(1.0, 0.8, 0.5), h);
        else if (skyMode == 6) starColor = vec3(0.5, 1.0, 0.5);
        c += starColor * star * tw * starVis * smoothstep(0.0, 0.15, y) * 1.5;
    }
    if (y > 0.02 && (skyMode == 4 || (auroraAmt > 0.0 && night > 0.0))) {
        if (skyMode == 4) {
            vec2 np = dir.xz / (dir.y + 0.2) * 0.8 + vec2(time * 0.005, time * 0.002);
            float nebFbm = fbm(np * 2.2);
            float nebBand = exp(-abs(dir.y - 0.35 - 0.15 * sin(dir.x * 2.5)) * 4.0);
            float nebInt = smoothstep(0.35, 0.75, nebFbm) * nebBand;
            vec3 nebCol = mix(vec3(0.05, 0.45, 0.95), vec3(0.85, 0.18, 0.75), sin(dir.x * 3.0 + dir.z) * 0.5 + 0.5);
            c += nebCol * nebInt * 1.4 * smoothstep(0.05, 0.25, y);
        }
        if (auroraAmt > 0.0 && (night > 0.0 || skyMode == 8)) {
            vec3 acc = vec3(0.0);
            for (int i = 0; i < 6; ++i) {
                float hgt = 1.0 + float(i) * 0.12;
                vec2 p = dir.xz / (dir.y + 0.15) * hgt * 0.6;
                float band = fbm(vec2(p.x * 0.7 + time * 0.03, p.y * 0.25 + time * 0.015));
                float a = smoothstep(0.52, 0.78, band) * (1.0 - float(i) / 6.0);
                vec3 aurCol = mix(vec3(0.1, 1.0, 0.55), vec3(0.6, 0.25, 1.0), float(i) / 5.0);
                if (skyMode == 2) aurCol = mix(vec3(0.9, 0.1, 0.05), vec3(0.4, 0.0, 0.15), float(i) / 5.0);
                else if (skyMode == 3) aurCol = mix(vec3(0.9, 0.15, 0.7), vec3(0.2, 0.8, 1.0), float(i) / 5.0);
                else if (skyMode == 6) aurCol = mix(vec3(0.3, 1.0, 0.1), vec3(0.1, 0.6, 0.2), float(i) / 5.0);
                acc += aurCol * a;
            }
            float aurVis = (skyMode == 8) ? max(night, 0.7) : night;
            c += acc * 0.25 * auroraAmt * aurVis * smoothstep(0.02, 0.3, y);
        }
    }
    if (y > 0.0 && cloudAmt > 0.0) {
        vec2 p = dir.xz / (dir.y + 0.08) * 1.4 + vec2(time * 0.012, time * 0.004);
        float d = fbm(p * 1.3);
        d = smoothstep(0.48, 0.85, d) * cloudAmt;
        float lit = clamp(0.55 + 0.45 * dot(dir, sunDir), 0.0, 1.0);
        vec3 cc = mix(vec3(0.08, 0.09, 0.13), vec3(1.0), day * 0.85 + 0.1);
        if (skyMode == 1) {
            cc = mix(vec3(0.25, 0.12, 0.28), vec3(1.0, 0.75, 0.45), lit);
        } else if (skyMode == 2) {
            cc = mix(vec3(0.12, 0.02, 0.03), vec3(0.75, 0.15, 0.10), lit);
        } else if (skyMode == 3) {
            cc = mix(vec3(0.20, 0.08, 0.32), vec3(0.95, 0.45, 0.75), lit);
        } else if (skyMode == 5) {
            cc = mix(vec3(0.08, 0.05, 0.20), vec3(0.20, 0.85, 1.0), lit);
        } else if (skyMode == 6) {
            cc = mix(vec3(0.05, 0.12, 0.05), vec3(0.55, 0.90, 0.30), lit);
        } else if (skyMode == 7) {
            cc = mix(vec3(0.03, 0.04, 0.06), vec3(0.65, 0.70, 0.80), lit);
        } else {
            cc = mix(cc, vec3(1.0, 0.55, 0.35), dusk * 0.6);
            cc *= 0.75 + 0.35 * lit;
        }
        c = mix(c, cc, d * smoothstep(0.0, 0.18, y));
    }
    return c;
}
float sampleFogDensity(vec3 p) {
    float groundRef = min(cam.y - 2.0, 68.0);
    float h = p.y - groundRef;
    float heightFade = exp(-max(h, 0.0) / max(fogHeight, 8.0));
    heightFade *= smoothstep(-30.0, 0.0, h);
    if (heightFade <= 0.002) return 0.0;
    if (fogTexture <= 0.0) return heightFade;
    vec3 wind = vec3(time * 0.035, sin(time * 0.02 + p.x * 0.015) * 0.01, time * 0.018);
    vec3 coord = p * 0.025 + wind;
    float n = noise3D(coord);
    float billow = 1.0 - abs(n * 2.0 - 1.0);
    float wisps = n;
    float textureShape = mix(1.0, billow * 1.35 * (0.6 + 0.55 * wisps), fogTexture);
    return max(heightFade * textureShape, 0.0);
}
float getPhase(float cosTheta) {
    float g1 = 0.72;
    float g1sq = g1 * g1;
    float p1 = (1.0 - g1sq) / pow(max(1.0 + g1sq - 2.0 * g1 * cosTheta, 0.001), 1.5);
    float g2 = -0.22;
    float g2sq = g2 * g2;
    float p2 = (1.0 - g2sq) / pow(max(1.0 + g2sq - 2.0 * g2 * cosTheta, 0.001), 1.5);
    return mix(p2, p1, 0.8) * 0.25;
}
vec3 applyFog(vec3 c, vec3 dir, float dist, bool isSky) {
    if (fogAmt <= 0.0) return c;
    float maxDist = min(fogDist, 320.0);
    float L = isSky ? maxDist : min(dist, maxDist);
    if (L <= 0.5) return c;
    vec3 hor, zen, sunCol, moonCol, ambCol, directCol;
    getAtmosphere(hor, zen, sunCol, moonCol, ambCol, directCol, dir);
    vec3 lightDir = (sunDir.y >= -0.05) ? sunDir : -sunDir;
    float mu = dot(dir, normalize(lightDir + 1e-4));
    float phase = getPhase(mu);
    // Bound the forward-scattering peak: looking toward the sun must not
    // turn the whole fog layer white, even with an older high-rays config.
    float rayStrength = max(fogRays, 0.0);
    float rayPeak = phase / (1.0 + phase);
    vec3 lightScattered = directCol * (0.35 + rayPeak * rayStrength * 0.9);
    vec3 fogLight = ambCol + lightScattered;
    float peakLight = max(fogLight.r, max(fogLight.g, fogLight.b));
    float lightScale = 1.0 / max(1.0, peakLight / 0.95);
    // Short rays need fewer samples; retain the original budget at long range.
    int steps = int(clamp(ceil(L / 24.0), 2.0, 4.0));
    float stepLen = L / float(steps);
    float jitter = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715)) + fract(time * 0.07)));
    float trans = 1.0;
    vec3 accLight = vec3(0.0);
    for (int i = 0; i < 4; ++i) {
        if (i >= steps) break;
        float t = (float(i) + jitter) * stepLen;
        vec3 p = cam + dir * t;
        float dens = sampleFogDensity(p);
        if (dens > 0.001) {
            float extinction = dens * fogAmt * 0.035;
            float stepOpticalDepth = extinction * stepLen;
            float stepTrans = exp(-stepOpticalDepth);
            float shadowTrans = exp(-dens * fogAmt * 0.08);
            vec3 stepLight = (ambCol + lightScattered * shadowTrans) * lightScale;
            accLight += trans * (stepLight * (1.0 - stepTrans));
            trans *= stepTrans;
            if (trans < 0.015) break;
        }
    }
    return c * trans + accLight;
}
vec3 worldPos(vec2 t, float d) {
    vec4 p = invVP * vec4(t * 2.0 - 1.0, d * 2.0 - 1.0, 1.0);
    return p.xyz / p.w;
}
void main() {
    vec3 base = texture(scene, uv).rgb;
    float d = texture(depthTex, uv).r;
    vec4 fp = invVP * vec4(uv * 2.0 - 1.0, 1.0, 1.0);
    vec3 dir = normalize(fp.xyz / fp.w);
    if (d >= 0.99999) {
        vec3 skyColor = base;
        if (skyAmt > 0.0) skyColor = mix(base, sky(dir, true), skyAmt);
        outColor = vec4(applyFog(skyColor, dir, 0.0, true), 1.0);
        return;
    }
    vec3 pos = worldPos(uv, d);
    if (wetAmt <= 0.0) { outColor = vec4(applyFog(base, dir, length(pos), false), 1.0); return; }
    vec3 n = normalize(cross(dFdx(pos), dFdy(pos)));
    if (dot(n, dir) > 0.0) n = -n;
    vec3 w = pos + cam;
    float dist = length(pos);
    float up = smoothstep(0.75, 0.97, n.y);
    float puddle = 0.0;
    if (up > 0.0) puddle = smoothstep(0.42, 0.62, fbm(w.xz * 0.28)) * up;
    // drop ripples: expanding rings in a grid of random drops
    vec2 g = w.xz * 2.2;
    vec2 cell = floor(g);
    vec2 rip = vec2(0.0);
    if (puddle > 0.0) {
    for (int i = -1; i <= 1; ++i)
        for (int j = -1; j <= 1; ++j) {
            vec2 c = cell + vec2(i, j);
            float h = hash12(c);
            vec2 o = c + vec2(hash12(c + 3.1), hash12(c + 7.7));
            float ph = fract(time * 0.9 + h);
            vec2 v = g - o;
            float r = length(v);
            float ring = sin((r - ph * 1.2) * 25.0) * smoothstep(0.0, 0.1, ph) * (1.0 - ph) * smoothstep(1.2 * ph + 0.15, 1.2 * ph, r);
            rip += normalize(v + 1e-4) * ring;
        }
    }
    vec3 nn = normalize(n + vec3(rip.x, 0.0, rip.y) * 0.08 * puddle);
    float day = smoothstep(-0.18, 0.22, sunDir.y);
    float wet = wetAmt * (0.45 + 0.55 * up);
    vec3 c = base * mix(1.0, 0.85, wet);
    float l = dot(c, vec3(0.299, 0.587, 0.114));
    c = mix(vec3(l), c, 1.0 + 0.25 * wet);
    vec3 r = reflect(dir, nn);
    float fres = 0.04 + 0.96 * pow(1.0 - max(dot(-dir, nn), 0.0), 5.0);
    vec3 refl = vec3(0.0);
    if (up > 0.0) refl = sky(r, true);
    // screen-space reflection march
    float hit = 0.0;
    if (puddle > 0.01 && r.y > 0.0) {
        vec3 p = pos;
        float stepLen = max(0.25, dist * 0.04);
        for (int i = 0; i < 24; ++i) {
            p += r * stepLen;
            vec4 cp = VP * vec4(p, 1.0);
            if (cp.w <= 0.0) break;
            vec3 ndc = cp.xyz / cp.w;
            vec2 su = ndc.xy * 0.5 + 0.5;
            if (su.x < 0.0 || su.x > 1.0 || su.y < 0.0 || su.y > 1.0) break;
            float sd = texture(depthTex, su).r;
            float rd = ndc.z * 0.5 + 0.5;
            if (sd < rd - 0.00002 && sd < 0.99999) {
                vec3 hp = worldPos(su, sd);
                if (length(hp - p) < stepLen * 2.0) {
                    float edge = smoothstep(0.0, 0.1, min(min(su.x, 1.0 - su.x), min(su.y, 1.0 - su.y)));
                    refl = mix(refl, texture(scene, su).rgb, edge);
                    hit = 1.0;
                }
                break;
            }
            stepLen *= 1.12;
        }
    }
    float gloss = wetAmt * (0.25 * up + 0.85 * puddle);
    // Reflections only add light: a dark night sky must not paint puddles black.
    float k = clamp(fres * gloss + puddle * wetAmt * 0.3, 0.0, 0.7);
    c = mix(c, max(c, refl), k) + refl * k * 0.15;
    // humid air: distant terrain melts into the horizon colour (daytime only;
    // at night the horizon is near black and would swallow the world)
    if (day > 0.0) {
        vec3 hz = sky(normalize(vec3(dir.x, 0.02, dir.z)), false);
        c = mix(c, max(c, hz), (1.0 - exp(-dist * 0.003)) * wetAmt * 0.4 * day);
    }
    outColor = vec4(applyFog(c, dir, dist, false), 1.0);
}
