package dev.kuruma.features.visuals;

import dev.kuruma.api.client.ClientEntities;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.Settings;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/** Style 4's opt-in player shapes in the shared hitbox module. */
final class PlayerMarkers {

    enum Shape { BOX, CORNERS }

    private final GroupSetting group;
    private final BooleanSupplier style4;
    private final EnumSetting<Shape> shape;
    private final FloatSetting cornerLength;
    private final FloatSetting width;
    private final ColorSetting color;
    private final BooleanSetting skeleton;
    private final BooleanSetting friends;
    private final BooleanSetting self;

    PlayerMarkers(Settings settings, BooleanSupplier style4) {
        this.style4 = style4;
        group = settings.when(style4).group("playermarkers", true, false);
        var options = settings.in(group);
        shape = options.enumValue("markershape", Shape.class, Shape.CORNERS);
        cornerLength = options.when(() -> shape.value() == Shape.CORNERS)
            .steppedFloat("markercorner", 0.2f, 0.0f, 0.64f, 0.01f);
        width = options.steppedFloat("markerwidth", 2.0f, 1.0f, 10.0f, 0.5f);
        color = options.color("markercolor", 0xFFFFFFFF);
        skeleton = options.bool("markerbones", false);
        friends = options.bool("markerfriends", true);
        self = options.bool("markerself", false);
    }

    boolean active() {
        return style4.getAsBoolean() && group.get();
    }

    boolean skeleton() {
        return active() && skeleton.get();
    }

    boolean allows(Minecraft minecraft, Entity entity, Friends friendsList) {
        return entity instanceof Player player && !ClientEntities.fakePlayer(player)
            && (player == minecraft.player ? self.get() && !minecraft.options.getCameraType().isFirstPerson()
                : friends.get() || !friendsList.isFriend(player));
    }

    float cornerLength() {
        return shape.value() == Shape.CORNERS ? cornerLength.get() : -1.0f;
    }

    int color() {
        return color.get();
    }

    float width() {
        return width.get();
    }
}
