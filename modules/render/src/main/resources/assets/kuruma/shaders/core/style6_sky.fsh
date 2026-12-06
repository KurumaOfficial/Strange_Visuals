#version 330

in vec2 texCoord;
out vec4 fragColor;

// time, mode(int via float), tanHalfFov, aspect packed into Common.
// camForward/camRight/camUp passed as vec4 (xyz used).
layout(std140) uniform Sky {
    vec4 Common;      // x=time, y=mode, z=tanHalfFov, w=aspect
    vec4 CamForward;  // xyz
    vec4 CamRight;    // xyz
    vec4 CamUp;       // xyz
};

// =========================================
// Shared 3D value-noise fbm
// =========================================

float n3(vec3 p) {
    return sin(p.x * 3.0 + sin(p.y * 2.7 + p.z * 1.3))
         * cos(p.y * 1.1 + cos(p.x * 2.3 + p.z * 0.7));
}

float fbm3(vec3 p) {
    float v = 0.0;
    float a = 1.0;
    for (int i = 0; i < 6; i++) {
        v += n3(p) * a;
        p *= 2.0;
        a *= 0.5;
    }
    return v;
}

// =========================================
// Nebula (mode 0)
// =========================================

vec3 nebula(vec3 d, float t) {
    vec3 p = d * 2.0;
    vec3 n = vec3(fbm3(p + t * 0.3 + 1.0));
    vec3 c =
          vec3(0.1, 0.2, 0.6) / (length(p + vec3(sin(t * 2.2), 0.0, sin(t)) + n) * 2.1)
        + vec3(0.7, 0.5, 0.2) / (length(p + vec3(cos(t * 2.0), 0.0, sin(t)) + n) * 2.1)
        + vec3(1.3)            / (length(p + vec3(sin(t * 1.2), 0.0, cos(t * 1.3)) + fbm3(p + t * 0.3 + 2.0)) * 2.1);
    return c * 0.8 / (3.5 + c);
}

// =========================================
// Aurora (mode 1)
// =========================================

vec3 aurora(vec3 d, float t) {
    float y = d.y;
    float band = 0.0;
    for (int i = 0; i < 5; i++) {
        float fi = float(i);
        float phase = d.x * (4.5 + fi * 1.8) + d.z * (1.2 + fi * 0.6);
        float w = sin(phase + t * (0.6 + fi * 0.15)) * 0.25
                + cos(d.z * (6.9 - fi * 0.9) - d.x * 4.5 - t * 0.4) * 0.15;
        band += exp(-pow((y - w - 0.2 - fi * 0.05) * 6.0, 2.0)) * (0.8 - fi * 0.12);
    }
    vec3 col = mix(vec3(0.02, 0.05, 0.12), vec3(0.0, 0.0, 0.0), smoothstep(0.0, 0.6, y));
    col += vec3(0.2, 1.0, 0.5) * band;
    col += vec3(0.6, 0.3, 1.0) * band * smoothstep(0.0, 0.4, y);
    return col;
}

// =========================================
// Galaxy (mode 2)
// =========================================

vec3 galaxy(vec3 d, float t) {
    vec2 p = d.xz * 1.5;
    float r = length(p);
    float a = atan(p.y, p.x) + r * 3.0 + t * 0.1;
    float arms = 0.5 + 0.5 * sin(a * 3.0);
    float core = exp(-r * 2.5);
    float dust = fbm3(d * 4.0 + t * 0.05);
    vec3 col = vec3(0.0);
    col += vec3(0.15, 0.1, 0.35) * arms * exp(-r * 1.5);
    col += vec3(1.0, 0.9, 0.7) * core;
    col += vec3(0.3, 0.5, 1.0) * dust * arms * 0.4;
    return col;
}

// =========================================
// Sunset (mode 3)
// =========================================

vec3 sunset(vec3 d, float t) {
    float ty = clamp(d.y * 0.5 + 0.5, 0.0, 1.0);
    vec3 horizon = vec3(1.00, 0.42, 0.18);
    vec3 mid     = vec3(0.55, 0.18, 0.38);
    vec3 zenith  = vec3(0.04, 0.06, 0.22);
    vec3 col = mix(horizon, mid, smoothstep(0.0, 0.35, ty));
    col = mix(col, zenith, smoothstep(0.35, 0.9, ty));
    // ADR-0496: the sun goes where the game's sun is (east to west over the top), handed in the axes' fourth
    // components; the reference's sun circled the horizon. Without it, the reference's path.
    vec3 gameSun = vec3(CamForward.w, CamRight.w, CamUp.w);
    vec3 sunDir = dot(gameSun, gameSun) > 0.5 ? gameSun : normalize(vec3(cos(t * 0.2), 0.05, sin(t * 0.2)));
    float sunAmt = pow(clamp(dot(d, sunDir), 0.0, 1.0), 64.0);
    col += vec3(1.0, 0.85, 0.6) * sunAmt;
    return col;
}

// =========================================
// Lava (mode 4)
// =========================================

vec3 lava(vec3 d, float t) {
    vec3 p = d * 1.5 + vec3(t * 0.12, 0.0, t * 0.05);
    float v = fbm3(p) * 0.6 + fbm3(p * 2.3 + t * 0.2) * 0.4;
    vec3 col = vec3(0.0);
    col += vec3(0.6, 0.05, 0.0) * smoothstep(-0.5, 0.4, v);
    col += vec3(1.0, 0.4, 0.0) * smoothstep(-0.1, 0.7, v);
    col += vec3(1.0, 0.9, 0.3) * smoothstep(0.4, 1.0, v);
    return col;
}

// =========================================
// Cosmos (mode 5): sun and planets, black hole, stars, comets
// =========================================

float hash11(float n) {
    return fract(sin(n * 91.345) * 43758.5453);
}

vec3 hash33(vec3 p) {
    p = vec3(
        dot(p, vec3(127.1, 311.7, 74.7)),
        dot(p, vec3(269.5, 183.3, 246.1)),
        dot(p, vec3(113.5, 271.9, 124.6))
    );
    return -1.0 + 2.0 * fract(sin(p) * 43758.5453);
}

vec3 buildSide(vec3 axis) {
    vec3 up = abs(axis.y) < 0.95 ? vec3(0.0, 1.0, 0.0) : vec3(1.0, 0.0, 0.0);
    return normalize(cross(axis, up));
}

vec3 stellarColor(float temp) {
    if (temp < 0.25)      return vec3(1.00, 0.55, 0.35);
    else if (temp < 0.45) return vec3(1.00, 0.82, 0.55);
    else if (temp < 0.65) return vec3(1.00, 0.97, 0.85);
    else if (temp < 0.85) return vec3(0.95, 0.96, 1.00);
    else                  return vec3(0.72, 0.85, 1.00);
}

vec3 realStarfield(vec3 d, float t) {
    vec3 col = vec3(0.0);

    {
        vec3 dS = d * 120.0;
        vec3 g = floor(dS);
        vec3 f = fract(dS);
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    vec3 nb = vec3(float(x), float(y), float(z));
                    vec3 h3 = hash33(g + nb + 17.3);
                    float density = (h3.x + 1.0) * 0.5;
                    if (density < 0.72) continue;
                    vec3 starPos = nb + (h3 * 0.5 + 0.5) - f;
                    float dist = length(starPos);
                    float intensity = smoothstep(0.04, 0.0, dist) * (density - 0.72) / 0.28;
                    vec3 sc = stellarColor((h3.z + 1.0) * 0.5);
                    col += sc * intensity * 0.45;
                }
            }
        }
    }

    {
        vec3 dS = d * 60.0;
        vec3 g = floor(dS);
        vec3 f = fract(dS);
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    vec3 nb = vec3(float(x), float(y), float(z));
                    vec3 h3 = hash33(g + nb + 41.1);
                    float density = (h3.x + 1.0) * 0.5;
                    if (density < 0.86) continue;
                    vec3 starPos = nb + (h3 * 0.5 + 0.5) - f;
                    float dist = length(starPos);
                    float bright = pow((density - 0.86) / 0.14, 1.5);
                    float size = 0.025 + bright * 0.020;
                    float intensity = smoothstep(size, 0.0, dist);
                    if (intensity <= 0.0) continue;
                    float tw = 0.75 + 0.25 * sin(t * (1.5 + abs(h3.y) * 1.5) + density * 70.0);
                    intensity *= max(tw, 0.0);
                    vec3 sc = stellarColor((h3.z + 1.0) * 0.5);
                    col += sc * intensity * bright * 1.8;
                }
            }
        }
    }

    {
        vec3 dS = d * 22.0;
        vec3 g = floor(dS);
        vec3 f = fract(dS);
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    vec3 nb = vec3(float(x), float(y), float(z));
                    vec3 h3 = hash33(g + nb + 73.5);
                    float density = (h3.x + 1.0) * 0.5;
                    if (density < 0.94) continue;
                    vec3 starPos = nb + (h3 * 0.5 + 0.5) - f;
                    float dist = length(starPos);
                    float bright = pow((density - 0.94) / 0.06, 1.3);
                    float size = 0.030 + bright * 0.025;
                    float core = smoothstep(size, 0.0, dist);
                    float glow = exp(-dist * dist * 220.0) * 0.40;
                    float intensity = core + glow;
                    if (intensity <= 0.0) continue;
                    float tw = 0.80 + 0.20 * sin(t * (1.0 + abs(h3.y) * 1.2) + density * 40.0);
                    intensity *= max(tw, 0.4);
                    vec3 sc = stellarColor((h3.z + 1.0) * 0.5);
                    col += sc * intensity * bright * 3.0;

                    if (bright > 0.80 && dist < 0.10) {
                        float spikeH = exp(-abs(starPos.y) * 280.0) * exp(-abs(starPos.x) * 25.0);
                        float spikeV = exp(-abs(starPos.x) * 280.0) * exp(-abs(starPos.y) * 25.0);
                        col += sc * (spikeH + spikeV) * bright * 0.50;
                    }
                }
            }
        }
    }

    return col;
}

vec3 nebulaCloud(vec3 d, vec3 center, float radiusRad,
                 vec3 emissionCol, vec3 reflectionCol, float seed, float t) {
    float c = dot(d, center);
    float cosLimit = cos(radiusRad);
    if (c < cosLimit) return vec3(0.0);

    float ang = acos(clamp(c, -1.0, 1.0));
    float falloff = 1.0 - ang / radiusRad;
    falloff = pow(max(falloff, 0.0), 2.5);

    vec3 right = buildSide(center);
    vec3 up    = normalize(cross(center, right));
    vec3 perp  = d - center * c;
    vec2 uvc   = vec2(dot(perp, right), dot(perp, up));

    vec3 p1 = vec3(uvc * 3.0,  seed);
    vec3 p2 = vec3(uvc * 6.0,  seed + 3.1);
    vec3 p3 = vec3(uvc * 10.0, seed + 7.7);
    float c1 = fbm3(p1 + vec3(t * 0.01, 0.0, 0.0));
    float c2 = fbm3(p2);
    float c3 = fbm3(p3);
    float density = c1 * 0.55 + c2 * 0.30 + c3 * 0.15;
    density = max(density + 0.1, 0.0);
    density = smoothstep(0.0, 0.5, density);
    density = pow(density, 1.2) * falloff;

    float cores = smoothstep(0.25, 0.85, density);
    float halo  = smoothstep(0.02, 0.40, density) - cores * 0.6;

    vec3 col = vec3(0.0);
    col += emissionCol   * halo  * 1.6;
    col += reflectionCol * cores * 2.4;
    col += emissionCol * reflectionCol * cores * halo * 2.8;

    float dustNoise = fbm3(p2 * 1.7);
    col *= 0.7 + 0.6 * dustNoise;
    return col;
}

vec3 realMilkyWay(vec3 d) {
    vec3 axis = normalize(vec3(0.4, 0.75, 0.5));
    float bandDist = abs(dot(d, axis));
    float band = exp(-pow(bandDist * 4.5, 2.0));

    vec3 centerDir = normalize(vec3(-0.55, 0.25, 0.78));
    float toCenter = max(dot(d, centerDir), 0.0);
    float bulge = pow(toCenter, 3.5) * 3.0;

    vec3 col = vec3(0.0);
    col += vec3(0.30, 0.32, 0.45) * band * 0.40;
    col += vec3(1.00, 0.78, 0.45) * band * bulge * 0.60;

    float awayFromCenter = pow(1.0 - toCenter, 2.0);
    col += vec3(0.35, 0.18, 0.32) * band * awayFromCenter * 0.25;

    vec3 dustP = d * 12.0;
    float dust = fbm3(dustP) * 0.6 + fbm3(dustP * 2.1) * 0.4;
    float dustMask = smoothstep(0.15, 0.65, dust) * band;
    col *= 1.0 - dustMask * 0.55;
    return col;
}

vec3 cosmosSun(vec3 d, vec3 sunDir, float t) {
    float a = max(dot(d, sunDir), 0.0);
    float core = pow(a, 1800.0);
    float chromosphere = pow(a, 250.0) * 0.55;
    float corona = pow(a, 22.0) * 0.18;
    float flare = pow(a, 5.0) * 0.04;
    vec3 col = vec3(1.0, 0.97, 0.85) * core * 3.0;
    col += vec3(1.0, 0.7, 0.3) * chromosphere;
    col += vec3(1.0, 0.45, 0.15) * corona;
    col += vec3(0.6, 0.3, 0.1) * flare;
    float surf = fbm3(d * 10.0 + t * 0.3);
    col += vec3(0.6, 0.2, 0.0) * pow(a, 800.0) * surf * 0.6;
    return col;
}

vec3 realPlanet(vec3 d, vec3 dir, vec3 sunDir, float angRadius,
                vec3 colorA, vec3 colorB, vec3 atmosCol,
                float seed, float t, bool isTerrestrial) {
    float c = dot(d, dir);
    float cosSurf = cos(angRadius);
    float cosAtm  = cos(angRadius * 1.07);
    if (c < cosAtm) return vec3(0.0);

    vec3 right = buildSide(dir);
    vec3 up    = normalize(cross(dir, right));
    vec3 perp  = d - dir * c;
    vec2 uvp   = vec2(dot(perp, right), dot(perp, up));

    float ndotl = max(dot(d, sunDir), 0.0);
    float litSoft = pow(ndotl, 0.7);

    if (c < cosSurf) {
        float ring = smoothstep(cosAtm, cosSurf, c);
        return atmosCol * ring * (0.15 + 0.85 * litSoft);
    }

    vec3 surfP = vec3(uvp * 6.0, seed);
    vec3 surfCol;
    if (isTerrestrial) {
        float elev = fbm3(surfP);
        float land = smoothstep(0.0, 0.18, elev);
        surfCol = mix(colorA, colorB, land);
        surfCol = mix(surfCol, colorB * 0.7, smoothstep(0.25, 0.5, elev));
    } else {
        float bandLat = uvp.y * 9.0;
        float jets    = fbm3(vec3(uvp.x * 4.0, uvp.y * 12.0, seed));
        float band    = sin(bandLat + jets * 1.8 + seed) * 0.5 + 0.5;
        surfCol = mix(colorA, colorB, band);
        float storm = fbm3(surfP * 3.0);
        surfCol = mix(surfCol, colorB * 1.15, smoothstep(0.55, 0.8, storm) * 0.5);
    }

    float clouds = fbm3(surfP * 1.7 + vec3(t * 0.04, 0.0, 0.0));
    clouds = smoothstep(0.38, 0.62, clouds);
    float cloudAmount = isTerrestrial ? 0.55 : 0.25;
    surfCol = mix(surfCol, vec3(0.96, 0.96, 0.98), clouds * cloudAmount);

    vec3 nightCol = isTerrestrial ? vec3(0.04, 0.03, 0.02) : vec3(0.02, 0.01, 0.03);
    surfCol = mix(nightCol, surfCol * (0.25 + 0.85 * litSoft), litSoft);

    float limbT = (c - cosSurf) / max(1.0 - cosSurf, 1e-5);
    surfCol *= mix(0.6, 1.0, sqrt(clamp(limbT, 0.0, 1.0)));

    if (isTerrestrial) {
        float edge = 1.0 - clamp(limbT, 0.0, 1.0);
        surfCol += atmosCol * pow(edge, 2.5) * litSoft * 0.7;
    }
    return surfCol;
}

float planetCoverage(vec3 d, vec3 dir, float angRadius) {
    float c = dot(d, dir);
    float cosSurf = cos(angRadius);
    float aa = (1.0 - cosSurf) * 0.04;
    return smoothstep(cosSurf - aa, cosSurf + aa, c);
}

vec3 bendLight(vec3 d, vec3 bhDir, float rs, float t) {
    float c = dot(d, bhDir);
    float angSep = acos(clamp(c, -1.0, 1.0));
    if (angSep > 0.55 || angSep < 0.001) return d;

    float bend = rs * 1.3 / max(angSep, rs * 0.6);
    bend = clamp(bend, 0.0, 0.5);
    bend *= smoothstep(0.55, 0.12, angSep);

    float ripple = sin(angSep * 28.0 - t * 1.2) * 0.16
                 + sin(angSep * 14.0 + t * 0.7) * 0.08;
    bend *= 1.0 + ripple;

    vec3 perpDir = normalize(d - bhDir * c);

    vec3 bhT = buildSide(bhDir);
    vec3 bhB = normalize(cross(bhDir, bhT));
    float perpAngle = atan(dot(perpDir, bhB), dot(perpDir, bhT));
    float drag = sin(t * 0.45) * 0.10;
    float newAng = perpAngle + drag;
    perpDir = bhT * cos(newAng) + bhB * sin(newAng);

    return normalize(d * cos(bend) + perpDir * sin(bend));
}

vec3 realComet(vec3 d, vec3 cometPos, vec3 velDir, float brightness) {
    vec3 tailDir = -velDir;
    tailDir = normalize(tailDir - cometPos * dot(tailDir, cometPos));

    vec3 fromComet = d - cometPos;
    float along   = dot(fromComet, tailDir);
    float perpDist = length(cross(fromComet, tailDir));

    float width = 0.0015 + max(along, 0.0) * 0.030;
    float perpFalloff = exp(-pow(perpDist / width, 2.0));

    float lengthFalloff;
    if (along < 0.0) {
        lengthFalloff = exp(-pow(along * 700.0, 2.0));
    } else {
        lengthFalloff = exp(-along * 2.8);
    }

    float intensity = perpFalloff * lengthFalloff;

    vec3 headCol    = vec3(1.00, 0.97, 0.90);
    vec3 tailEndCol = vec3(0.60, 0.78, 1.00);
    vec3 cometCol   = mix(headCol, tailEndCol, clamp(max(along, 0.0) * 6.0, 0.0, 1.0));

    return cometCol * intensity * 9.0 * brightness;
}

vec3 blackHoleSmooth(vec3 d, vec3 bhDir, float t, float rs, out float occlusion) {
    float c = dot(d, bhDir);
    float angSep = acos(clamp(c, -1.0, 1.0));

    occlusion = exp(-pow(angSep / (rs * 1.05), 8.0));

    if (angSep > 0.55) return vec3(0.0);

    vec3 contribution = vec3(0.0);

    vec3 perp = (angSep > 1e-3) ? normalize(d - bhDir * c) : buildSide(bhDir);
    vec3 dR = buildSide(bhDir);
    vec3 dU = normalize(cross(bhDir, dR));

    float photonR = rs * 1.06;
    contribution += vec3(1.00, 0.95, 0.85)
                  * exp(-pow((angSep - photonR) * 180.0, 2.0)) * 7.5;
    contribution += vec3(1.00, 0.92, 0.75)
                  * exp(-pow((angSep - photonR * 1.08) * 90.0, 2.0)) * 1.0;

    float diskIn  = rs * 1.40;
    float diskOut = rs * 5.50;

    if (angSep > diskIn * 0.95 && angSep < diskOut * 1.30) {
        float u = dot(perp, dR);
        float v = dot(perp, dU);

        float tilt = 0.32;
        float diskV = v / tilt;
        float diskR_perp = sqrt(u * u + diskV * diskV);
        float diskR = angSep;

        float thickness = mix(rs * 0.32, rs * 0.18, smoothstep(diskIn, diskOut, diskR));
        float planeBand = exp(-pow(v / thickness, 2.0));

        float radial = smoothstep(diskIn, diskIn * 1.15, diskR)
                     * smoothstep(diskOut, diskOut * 0.78, diskR);

        float rT = clamp((diskR - diskIn) / (diskOut - diskIn), 0.0, 1.0);
        vec3 hot  = vec3(1.00, 0.96, 0.85);
        vec3 warm = vec3(1.00, 0.58, 0.18);
        vec3 cool = vec3(0.55, 0.12, 0.03);
        vec3 diskCol = mix(mix(hot, warm, smoothstep(0.0, 0.45, rT)),
                           cool, smoothstep(0.45, 1.0, rT));

        float dopplerSide = u / max(diskR_perp, 1e-3);
        float doppler = 1.0 + 1.8 * smoothstep(-0.4, 0.8, dopplerSide);

        float orbitAng = atan(diskV, u);
        float orbital = sin(orbitAng * 5.0  + t * 2.6 / (rT * 1.2 + 0.4))       * 0.40
                      + sin(orbitAng * 11.0 - t * 3.4 / (rT * 1.4 + 0.5) + rT * 5.0) * 0.25
                      + sin(orbitAng * 19.0 + t * 4.5 / (rT * 1.6 + 0.6) - rT * 9.0) * 0.15;
        orbital = orbital * 0.5 + 0.5;
        orbital = pow(orbital, 1.3) * 0.6 + 0.4;

        contribution += diskCol * radial * planeBand * doppler * orbital * 3.5;

        float wrapV  = rs * 1.05;
        float wrapW  = rs * 0.30;
        float wrapBand   = exp(-pow((v - wrapV) / wrapW, 2.0));
        float wrapSide   = smoothstep(diskOut * 0.95, diskOut * 0.40, abs(u));
        float wrapRadial = smoothstep(rs * 1.10, rs * 1.45, angSep);

        float wrapRT = clamp((angSep - diskIn * 0.9) / (diskOut - diskIn * 0.9), 0.0, 1.0);
        vec3 wrapCol = mix(mix(hot, warm, smoothstep(0.0, 0.45, wrapRT)),
                           cool, smoothstep(0.45, 1.0, wrapRT));
        contribution += wrapCol * wrapBand * wrapSide * wrapRadial * doppler * orbital * 2.4;
    }

    return contribution;
}

vec3 cosmos(vec3 d, float t) {
    vec3 bhDir = normalize(vec3(-0.55, 0.42, -0.50));
    float bhRs = 0.038;

    vec3 bentD = bendLight(d, bhDir, bhRs, t);

    vec3 mwAxis = normalize(vec3(0.4, 0.75, 0.5));
    float mwProx = exp(-pow(abs(dot(bentD, mwAxis)) * 3.0, 2.0));
    vec3 col = vec3(0.0005, 0.0010, 0.003) + vec3(0.004, 0.008, 0.022) * mwProx;

    col += nebulaCloud(bentD,
                       normalize(vec3( 0.60,  0.20, -0.40)), 0.65,
                       vec3(1.00, 0.20, 0.45),
                       vec3(0.65, 0.10, 0.85),
                       3.7, t);
    col += nebulaCloud(bentD,
                       normalize(vec3(-0.50, -0.10,  0.60)), 0.50,
                       vec3(0.10, 0.30, 0.95),
                       vec3(0.30, 0.85, 1.00),
                       9.1, t);
    col += nebulaCloud(bentD,
                       normalize(vec3( 0.10,  0.65,  0.65)), 0.40,
                       vec3(0.10, 0.70, 0.45),
                       vec3(0.70, 0.95, 0.55),
                       15.3, t) * 0.85;
    col += nebulaCloud(bentD,
                       normalize(vec3(-0.70,  0.50, -0.20)), 0.35,
                       vec3(0.75, 0.20, 0.95),
                       vec3(1.00, 0.55, 0.95),
                       22.5, t) * 0.80;

    col += realMilkyWay(bentD);
    col += realStarfield(bentD, t);

    vec3 sunDir = normalize(vec3(0.40 + sin(t * 0.05) * 0.05,
                                 0.18 + cos(t * 0.04) * 0.03,
                                 0.90));
    col += cosmosSun(d, sunDir, t);

    vec3 oR = buildSide(sunDir);
    vec3 oF = normalize(cross(sunDir, oR));

    {
        float orbitR = 0.30;
        float ang = t * 0.13 + 0.5;
        vec3 sideDir = cos(ang) * oR + sin(ang) * oF;
        vec3 pDir = normalize(sunDir * cos(orbitR) + sideDir * sin(orbitR));
        col *= 1.0 - planetCoverage(d, pDir, 0.028);
        col += realPlanet(d, pDir, sunDir, 0.028,
                          vec3(0.07, 0.20, 0.45),
                          vec3(0.28, 0.38, 0.16),
                          vec3(0.45, 0.70, 1.00),
                          3.7, t, true);
    }
    {
        float orbitR = 0.48;
        float ang = t * 0.085 + 2.3;
        vec3 sideDir = cos(ang) * oR + sin(ang) * oF;
        vec3 pDir = normalize(sunDir * cos(orbitR) + sideDir * sin(orbitR));
        col *= 1.0 - planetCoverage(d, pDir, 0.020);
        col += realPlanet(d, pDir, sunDir, 0.020,
                          vec3(0.55, 0.28, 0.16),
                          vec3(0.80, 0.50, 0.28),
                          vec3(0.85, 0.45, 0.25),
                          7.1, t, true);
    }
    {
        float orbitR = 0.72;
        float ang = t * 0.045 + 4.1;
        vec3 sideDir = cos(ang) * oR + sin(ang) * oF;
        vec3 pDir = normalize(sunDir * cos(orbitR) + sideDir * sin(orbitR));
        col *= 1.0 - planetCoverage(d, pDir, 0.045);
        col += realPlanet(d, pDir, sunDir, 0.045,
                          vec3(0.72, 0.52, 0.28),
                          vec3(0.92, 0.83, 0.62),
                          vec3(0.95, 0.85, 0.60),
                          11.5, t, false);
    }

    float bhOcc = 0.0;
    vec3 bhEmission = blackHoleSmooth(d, bhDir, t, bhRs, bhOcc);
    col *= 1.0 - bhOcc;
    col += bhEmission;

    for (int i = 0; i < 2; i++) {
        float fi = float(i);
        float period = 24.0 + fi * 9.0;
        float ct = mod(t * 0.28 + fi * 6.0, period) / period;
        vec3 a1 = normalize(vec3(sin(fi * 7.3 + 0.5),  0.55 - fi * 0.10, cos(fi * 3.7)));
        vec3 a2 = normalize(vec3(cos(fi * 4.1) + 0.4, -0.20 - fi * 0.07, sin(fi * 5.9) - 0.35));
        vec3 cometPos = normalize(mix(a1, a2, ct));
        vec3 velDir = normalize(a2 - a1);
        col += realComet(d, cometPos, velDir, 1.4 - fi * 0.3);
    }

    return col;
}

// =========================================
// BlackHole (mode 6) — 1:1 port of BlackHole_AccretionDisc_Stars
// from iterationT 3.2.0; noisetex replaced by procedural 3D value noise.
// =========================================

vec3 bh_blackbody(float temperature) {
    const mat2x4 splineX = mat2x4(-0.2661293e9, -0.2343589e6, 0.8776956e3, 0.179910,
                                  -3.0258469e9,  2.1070479e6, 0.2226347e3, 0.240390);
    const mat3x4 splineY = mat3x4(-1.1063814, -1.34811020, 2.18555832, -0.20219683,
                                  -0.9549476, -1.37418593, 2.09137015, -0.16748867,
                                   3.0817580, -5.87338670, 3.75112997, -0.37001483);
    float rt = 1.0 / temperature;
    float rt2 = rt * rt;
    vec4 coeffX = vec4(rt2 * rt, rt2, rt, 1.0);
    float x = dot(coeffX, temperature < 4000.0 ? splineX[0] : splineX[1]);
    float x2 = x * x;
    vec4 coeffY = vec4(x2 * x, x2, x, 1.0);
    float z = 1.0 / dot(coeffY, temperature < 2222.0 ? splineY[0] : temperature < 4000.0 ? splineY[1] : splineY[2]);
    vec3 xyz = vec3(x * z, 1.0, z);
    xyz.z -= xyz.x + 1.0;
    const mat3 xyzToSrgb = mat3( 3.24097, -0.96924,  0.05563,
                                -1.53738,  1.87597, -0.20398,
                                -0.49861,  0.04156,  1.05697);
    return max(xyzToSrgb * xyz, vec3(0.0));
}

float bh_pcurve(float x) {
    float x2 = x * x;
    return 12.207 * x2 * x2 * (1.0 - x);
}

mat3 bh_rotateMatrix(float x, float y, float z) {
    mat3 matx = mat3(1.0, 0.0, 0.0,
                     0.0, cos(x), sin(x),
                     0.0, -sin(x), cos(x));
    mat3 maty = mat3(cos(y), 0.0, -sin(y),
                     0.0, 1.0, 0.0,
                     sin(y), 0.0, cos(y));
    mat3 matz = mat3(cos(z), sin(z), 0.0,
                     -sin(z), cos(z), 0.0,
                     0.0, 0.0, 1.0);
    return maty * matx * matz;
}

void bh_warpSpace(inout vec3 eyevec, inout vec3 raypos) {
    vec3 origin = vec3(0.0);
    float singularityDist = distance(raypos, origin);
    float warpFactor = 1.0 / (singularityDist * singularityDist + 0.000001);
    vec3 singularityVector = normalize(origin - raypos);
    float warpAmount = 0.06;
    eyevec = normalize(eyevec + singularityVector * warpFactor * warpAmount);
}

float bh_hash13(vec3 p) {
    p = fract(p * 0.3183099 + vec3(0.71, 0.113, 0.419));
    p *= 17.0;
    return fract(p.x * p.y * p.z * (p.x + p.y + p.z));
}

float bh_noise3(vec3 position) {
    vec3 p = floor(position);
    vec3 f = fract(position);
    f = f * f * (3.0 - 2.0 * f);
    float n000 = bh_hash13(p);
    float n100 = bh_hash13(p + vec3(1.0, 0.0, 0.0));
    float n010 = bh_hash13(p + vec3(0.0, 1.0, 0.0));
    float n110 = bh_hash13(p + vec3(1.0, 1.0, 0.0));
    float n001 = bh_hash13(p + vec3(0.0, 0.0, 1.0));
    float n101 = bh_hash13(p + vec3(1.0, 0.0, 1.0));
    float n011 = bh_hash13(p + vec3(0.0, 1.0, 1.0));
    float n111 = bh_hash13(p + vec3(1.0, 1.0, 1.0));
    return mix(
        mix(mix(n000, n100, f.x), mix(n010, n110, f.x), f.y),
        mix(mix(n001, n101, f.x), mix(n011, n111, f.x), f.y),
        f.z
    );
}

float bh_cloudFBM(vec3 position, vec3 shift) {
    const int octaves = 4;
    const float octAlpha = 0.87;
    const float octScale = 2.5;
    const float octShift = (octAlpha / octScale) / float(octaves);
    float accum = 0.0;
    float alpha = 0.5;
    for (int i = 0; i < octaves; i++) {
        accum += alpha * bh_noise3(position);
        position = (position + shift) * octScale;
        alpha *= octAlpha;
    }
    return accum + octShift;
}

float bh_ign(vec2 c) {
    return fract(52.9829189 * fract(0.06711056 * c.x + 0.00583715 * c.y));
}

vec3 bh_stars(vec3 worldDir, vec3 sunDir, float t) {
    float angleY = t * 0.001;
    mat3 rotY = mat3(cos(angleY), 0.0, sin(angleY),
                     0.0, 1.0, 0.0,
                     -sin(angleY), 0.0, cos(angleY));
    worldDir = rotY * worldDir;

    const float scale = 384.0;
    const float coverage = 0.007;
    const float maxLuminance = 0.28;
    const float minTemperature = 4000.0;
    const float maxTemperature = 8000.0;

    float cosine = dot(sunDir, vec3(0.0, 0.0, 1.0));
    vec3 axis = cross(sunDir, vec3(0.0, 0.0, 1.0));
    float cosecantSquared = 1.0 / max(dot(axis, axis), 1e-6);
    worldDir = cosine * worldDir + cross(axis, worldDir)
             + (cosecantSquared - cosecantSquared * cosine) * dot(axis, worldDir) * axis;

    vec3 p = worldDir * scale;
    ivec3 i = ivec3(floor(p));
    vec3 f = p - vec3(i);
    float r = dot(f - 0.5, f - 0.5);

    vec3 i3 = fract(vec3(i) * vec3(443.897, 441.423, 437.195));
    i3 += dot(i3, i3.yzx + 19.19);
    vec2 hash = fract((i3.xx + i3.yz) * i3.zy);
    hash.y = 2.0 * hash.y - 4.0 * hash.y * hash.y + 3.0 * hash.y * hash.y * hash.y;

    float c = clamp((hash.x - (1.0 - coverage)) / coverage, 0.0, 1.0);
    float rTerm = clamp((r - 0.25) / -0.25, 0.0, 1.0);
    return (maxLuminance * rTerm * c * c) * bh_blackbody(mix(minTemperature, maxTemperature, hash.y));
}

void bh_accretion(inout vec3 color, vec3 rayDir, vec3 lightDir, float t) {
    const float steps = 50.0;
    const float rSteps = 1.0 / steps;
    const float stepLength = 0.2;

    const float discRadius = 2.25;
    const float discWidth  = 3.5;
    const float discInner  = discRadius - discWidth * 0.5;

    float noise = bh_ign(gl_FragCoord.xy);

    vec3 eye    = -lightDir * 8.0;
    vec3 rayPos = eye + rayDir * 3.0;

    mat3 rotation = bh_rotateMatrix(0.1, 0.0, -0.35);

    vec3 result = vec3(0.0);
    float transmittance = 1.0;

    rayPos += rayDir * stepLength * noise;

    for (int i = 0; i < 50; i++) {
        if (transmittance < 0.0001) break;

        bh_warpSpace(rayDir, rayPos);
        rayPos += rayDir * stepLength;

        vec3 discPos = rotation * rayPos;

        float r = length(discPos);
        float p = atan(-discPos.x, -discPos.z);
        float h = discPos.y;

        float radialGradient = 1.0 - clamp((r - discInner) / discWidth * 0.5, 0.0, 1.0);
        float dist = abs(h);

        float discThickness = 0.1 * radialGradient;

        float fr = abs(r - discInner) + 0.4;
        fr = fr * fr;
        float fade = fr * fr * 0.04;
        float bloomFactor = 1.0 / (h * h * 40.0 + fade + 0.00002);
        bloomFactor *= clamp(2.0 - abs(dist) / discThickness, 0.0, 1.0);
        bloomFactor = bloomFactor * bloomFactor;

        float dr = bh_pcurve(radialGradient);
        float density = dr;

        density *= clamp(1.0 - abs(dist) / discThickness, 0.0, 1.0);
        density = clamp(density * 0.7, 0.0, 1.0);
        density = clamp(density + bloomFactor * 0.1, 0.0, 1.0);

        if (density > 0.0001) {
            vec3 discCoord = vec3(r, 0.0, h * 0.1) * 3.5;
            float fbm = bh_cloudFBM(discCoord, t * vec3(0.03, 0.05, 0.0));
            fbm = fbm * fbm;
            fbm = fbm * fbm;

            density *= fbm * dr;

            float gr = 1.0 - radialGradient;
            gr = gr * gr;
            float glowStrength = 1.0 / (gr * gr * 400.0 + 0.002);
            vec3 glow = bh_blackbody(2700.0 + glowStrength * 50.0) * glowStrength;

            glow *= sin(p - 1.07) * 0.75 + 1.0;

            float stepTransmittance = exp2(-density * 7.0);
            float integral = 1.0 - stepTransmittance;
            transmittance *= stepTransmittance;

            result += integral * transmittance * glow;
        }

        vec2 tor = vec2(1.0, 0.01);
        float torusDist = length(length(discPos + vec3(0.0, -0.05, 0.0)) - tor);
        float bloomDisc = 1.0 / (pow(torusDist, 3.5) + 0.001);
        vec3 torCol = bh_blackbody(12000.0);
        bloomDisc *= step(0.5, r);

        result += torCol * bloomDisc * 0.1 * transmittance;
    }
    result *= rSteps;

    color += bh_stars(rayDir, lightDir, t);
    color *= transmittance;
    color += result;
}

vec3 blackHole(vec3 d, float t) {
    const float TAU = 6.28318530718;
    const float END_PLANET_CYCLE = 15.0;
    float timeFactor = fract(t * ((1.0 / 60.0) / END_PLANET_CYCLE) + 0.282) * TAU;

    vec3 lightDir = normalize(vec3(sin(timeFactor), 0.2, cos(timeFactor)));

    vec3 col = vec3(0.0);
    bh_accretion(col, d, lightDir, t);
    return col;
}

// =========================================
// Halloween (mode 7): кровавая луна, облака в её свете, звёзды и летучие мыши
// =========================================

float hw_hash11(float p) {
    p = fract(p * 0.1031);
    p *= p + 33.33;
    p *= p + p;
    return fract(p);
}

float hw_hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

float hw_hash13(vec3 p) {
    p = fract(p * 0.1031);
    p += dot(p, p.zyx + 31.32);
    return fract((p.x + p.y) * p.z);
}

float hw_noise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    vec2 u = f * f * (3.0 - 2.0 * f);
    return mix(mix(hw_hash12(i), hw_hash12(i + vec2(1.0, 0.0)), u.x),
               mix(hw_hash12(i + vec2(0.0, 1.0)), hw_hash12(i + vec2(1.0, 1.0)), u.x), u.y);
}

float hw_fbm(vec2 p) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 5; i++) {
        v += a * hw_noise(p);
        p = p * 2.03 + vec2(17.1, 9.2);
        a *= 0.5;
    }
    return v;
}

float hw_sdTriangle(vec2 p, vec2 q) {
    p.x = abs(p.x);
    p.y = q.y - p.y;
    vec2 a = p - q * clamp(dot(p, q) / dot(q, q), 0.0, 1.0);
    vec2 b = p - q * vec2(clamp(p.x / q.x, 0.0, 1.0), 1.0);
    float s = -sign(q.y);
    vec2 dd = min(vec2(dot(a, a), s * (p.x * q.y - p.y * q.x)), vec2(dot(b, b), s * (p.y - q.y)));
    return -sqrt(dd.x) * sign(dd.y);
}

float hw_bat(vec2 p, float flap) {
    float d = length(p / vec2(0.13, 0.2) - vec2(0.0, -0.1)) - 1.0;
    d *= 0.13;
    d = min(d, length(p - vec2(0.0, 0.2)) - 0.1);
    d = min(d, hw_sdTriangle(vec2(abs(p.x) - 0.06, p.y - 0.24), vec2(0.04, 0.13)));
    float x = abs(p.x);
    float xn = clamp((x - 0.08) / 0.92, 0.0, 1.0);
    float top = 0.1 + xn * mix(-0.55, 0.75, flap) * 0.6 + sin(xn * 3.1416) * 0.12 * (1.0 - flap);
    float bottom = top - 0.4 * (1.0 - xn * 0.6) + 0.09 * abs(sin(xn * 9.42));
    float wing = max(max(p.y - top, bottom - p.y), max(0.08 - x, x - 1.0));
    return min(d, wing);
}

vec3 halloween(vec3 d, float t) {
    float y = d.y;
    vec3 col = mix(vec3(0.42, 0.12, 0.05), vec3(0.14, 0.05, 0.2), smoothstep(-0.02, 0.3, y));
    col = mix(col, vec3(0.025, 0.015, 0.05), smoothstep(0.3, 0.9, y));
    col += vec3(0.55, 0.2, 0.05) * 0.3 * exp(-abs(y) * 12.0);

    // звёзды
    vec3 sp = d * 160.0;
    vec3 id = floor(sp);
    float h = hw_hash13(id);
    if (h > 0.986) {
        float dd = length(fract(sp) - 0.5);
        float tw = 0.5 + 0.5 * sin(t * (1.5 + h * 3.0) + h * 40.0);
        col += vec3(0.95, 0.9, 1.0) * (1.0 - smoothstep(0.06, 0.22, dd)) * tw * smoothstep(0.05, 0.35, y);
    }

    // луна: в касательной плоскости к её направлению координаты считаются в её радиусах
    vec3 moonDir = normalize(vec3(0.55, 0.32, -0.77));
    float cosA = dot(d, moonDir);
    float radius = 0.085;
    float outside = max(acos(clamp(cosA, -1.0, 1.0)) - radius, 0.0);
    col += vec3(1.0, 0.45, 0.15) * 0.35 * exp(-outside * 14.0);
    col += vec3(0.9, 0.4, 0.2) * 0.12 * exp(-outside * 3.0);
    vec3 mr = normalize(cross(vec3(0.0, 1.0, 0.0), moonDir));
    vec3 mu = cross(moonDir, mr);
    vec2 lp = vec2(dot(d, mr), dot(d, mu)) / radius;
    if (cosA > 0.0) {
        float r = length(lp);
        float disc = 1.0 - smoothstep(0.97, 1.0, r);
        float maria = smoothstep(0.5, 0.74, hw_fbm(lp * 2.2 + 4.0));
        vec3 moonCol = mix(vec3(1.0, 0.84, 0.62), vec3(0.86, 0.56, 0.38), maria * 0.75);
        moonCol = mix(moonCol, vec3(1.0, 0.55, 0.3), smoothstep(0.55, 1.0, r) * 0.5);
        col = mix(col, moonCol, disc);
    }

    // облака на плоскости над головой, подсвечены луной
    if (y > 0.0) {
        vec2 cp = d.xz / (y + 0.15) * 0.9 + vec2(t * 0.01, 0.0);
        float cl = hw_fbm(cp);
        float cloud = smoothstep(0.5, 0.78, cl) * smoothstep(0.02, 0.2, y);
        vec3 cloudCol = vec3(0.09, 0.05, 0.13) + vec3(0.7, 0.38, 0.24) * exp(-outside * 5.0) * 0.8;
        col = mix(col, cloudCol, cloud * 0.9);
    }

    // стая летучих мышей у луны
    if (cosA > 0.0 && length(lp) < 4.5) {
        for (int i = 0; i < 6; i++) {
            float fi = float(i);
            float hs = hw_hash11(fi * 3.7 + 1.0);
            float span = 9.0;
            float bx = mod(t * mix(0.25, 0.5, hs) + hw_hash11(fi * 1.9 + 5.0) * span, span) - span * 0.5;
            float by = mix(-1.6, 1.8, hw_hash11(fi * 7.3 + 2.0)) + sin(t * 0.9 + fi * 2.1) * 0.15;
            float size = mix(0.12, 0.22, hs);
            vec2 bp = (lp - vec2(bx, by)) / size;
            if (abs(bp.x) < 1.3 && abs(bp.y) < 1.0) {
                float flap = 0.5 + 0.5 * sin(t * mix(13.0, 9.0, hs) + fi * 1.7);
                float b = 1.0 - smoothstep(-0.07, 0.07, hw_bat(bp, flap));
                col = mix(col, vec3(0.02, 0.01, 0.03), b);
            }
        }
    }
    return col;
}

// =========================================

void main() {
    float time = Common.x;
    int mode = int(Common.y + 0.5);
    float tanHalfFov = Common.z;
    float aspect = Common.w;
    vec3 camForward = CamForward.xyz;
    vec3 camRight = CamRight.xyz;
    vec3 camUp = CamUp.xyz;

    vec2 ndc = texCoord * 2.0 - 1.0;
    vec3 d = normalize(camForward
                     + camRight * (ndc.x * aspect * tanHalfFov)
                     + camUp    * (ndc.y * tanHalfFov));

    float t = time;

    // Затухание у горизонта считаем ПЕРВЫМ: ниже горизонта результат всё равно 0
    // (и терейн закрашивает эти пиксели), поэтому пропускаем дорогой расчёт неба.
    float horizon = (mode == 5 || mode == 6)
            ? smoothstep(-0.35, -0.05, d.y)
            : smoothstep(-0.15, 0.05, d.y);
    if (horizon <= 0.0) {
        fragColor = vec4(0.0, 0.0, 0.0, 1.0);
        return;
    }

    vec3 col;
    if (mode == 0) {
        col = nebula(d, t);
    } else if (mode == 1) {
        col = aurora(d, t);
    } else if (mode == 2) {
        col = galaxy(d, t);
    } else if (mode == 3) {
        col = sunset(d, t);
    } else if (mode == 4) {
        col = lava(d, t);
    } else if (mode == 5) {
        col = cosmos(d, t);
    } else if (mode == 6) {
        col = blackHole(d, t);
    } else {
        col = halloween(d, t);
    }

    col *= horizon;
    fragColor = vec4(col, 1.0);
}
