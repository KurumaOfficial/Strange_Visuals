package kotakbaz.rain.emote;

public record EmoteControllerPartPosition(float x, float y, float z) {
    public static EmoteControllerPartPosition forPart(String var0) {
        return switch (var0) {
            case "rightArm" -> new EmoteControllerPartPosition(-5.0F, 2.0F, 0.0F);
            case "leftArm" -> new EmoteControllerPartPosition(5.0F, 2.0F, 0.0F);
            case "rightLeg" -> new EmoteControllerPartPosition(-1.9F, 12.0F, 0.0F);
            case "leftLeg" -> new EmoteControllerPartPosition(1.9F, 12.0F, 0.0F);
            default -> new EmoteControllerPartPosition(0.0F, 0.0F, 0.0F);
        };
    }
}
