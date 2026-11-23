package dev.kuruma.hooks;

import net.minecraft.client.CameraType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.Team;

/** The local avatar's world label captured from the entity during render-state extraction. */
public record SelfNameTag(Component name, Vec3 attachment) {

    public static boolean eligible(CameraType camera, double distanceToCameraSq, boolean discrete, Team.Visibility visibility) {
        double maxDistance = discrete ? 32.0 : 64.0;
        return !camera.isFirstPerson() && distanceToCameraSq < maxDistance * maxDistance
            && visibility != Team.Visibility.NEVER && visibility != Team.Visibility.HIDE_FOR_OWN_TEAM;
    }

    public interface State {
        SelfNameTag kuruma$selfNameTag();

        void kuruma$selfNameTag(SelfNameTag tag);
    }
}
