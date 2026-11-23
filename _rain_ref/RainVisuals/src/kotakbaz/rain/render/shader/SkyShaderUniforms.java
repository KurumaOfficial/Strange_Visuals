package kotakbaz.rain.render.shader;

public record SkyShaderUniforms(
        int id,
        int time,
        int skyColor,
        int cameraForward,
        int cameraLeft,
        int cameraUp,
        int sunDirection,
        int tanHalfFov,
        int aspect,
        int dayTime,
        int rain,
        int thunder,
        int fogColor,
        int fogStrength) {}
