package dev.kuruma.features.visuals.emote;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * Turns the vanilla parts of a humanoid model to follow the rig, so armour, the cape and other
 * layers drawn on those parts move with the emote while the rig draws the body itself.
 *
 * <p>Head, body and arms follow the {@code head}, {@code low_body}, {@code right_arm} and
 * {@code left_arm} bones: the part's pivot is moved by the bone's skinning matrix and the part
 * takes that matrix's rotation. A leg's pivot follows its thigh bone, and the leg points from
 * there to where the knee bone moves the point below the pivot, keeping only the thigh's turn
 * about the vertical. Part space is y down from 24 pixels and faces the other way on z, so the
 * rotation is mirrored on y and z before it is read as vanilla's z, y, x angles.
 */
final class PartPose {

    private static final float PIXELS = 16.0f;
    private static final float PIVOT_HEIGHT = 24.0f;

    private final Vector3f point = new Vector3f();
    private final Vector3f knee = new Vector3f();
    private final Vector3f angles = new Vector3f();
    private final Matrix3f basis = new Matrix3f();
    private final Quaternionf turn = new Quaternionf();
    private final Quaternionf yaw = new Quaternionf();
    private final Quaternionf aim = new Quaternionf();

    void apply(HumanoidModel<?> model, RiggedMesh rig, Matrix4f[] skin) {
        part(model.head, skin, rig.bone("head"));
        part(model.body, skin, rig.bone("low_body"));
        part(model.rightArm, skin, rig.bone("right_arm"));
        part(model.leftArm, skin, rig.bone("left_arm"));
        leg(model.rightLeg, skin, rig.bone("right_leg"), rig.bone("low_leg_right"));
        leg(model.leftLeg, skin, rig.bone("left_leg"), rig.bone("low_left_leg"));
    }

    private void part(ModelPart part, Matrix4f[] skin, int bone) {
        if (bone < 0) {
            return;
        }
        movePivot(part, skin[bone]);
        rotation(skin[bone], turn);
        angles(part, turn);
    }

    private void leg(ModelPart part, Matrix4f[] skin, int thigh, int calf) {
        if (thigh < 0) {
            return;
        }
        if (calf < 0) {
            part(part, skin, thigh);
            return;
        }
        float x = part.x / PIXELS;
        float z = -part.z / PIXELS;
        skin[thigh].transformPosition(x, (PIVOT_HEIGHT - part.y) / PIXELS, z, point);
        skin[calf].transformPosition(x, 0.0f, z, knee);
        part.x = point.x * PIXELS;
        part.y = PIVOT_HEIGHT - point.y * PIXELS;
        part.z = -point.z * PIXELS;
        knee.sub(point);
        rotation(skin[thigh], turn);
        if (knee.lengthSquared() < 1.0e-8f) {
            angles(part, turn);
            return;
        }
        aim.rotationTo(0.0f, -1.0f, 0.0f, knee.x, knee.y, knee.z);
        yaw.set(0.0f, turn.y, 0.0f, turn.w);
        if (yaw.lengthSquared() > 1.0e-6f) {
            yaw.normalize();
        } else {
            yaw.identity();
        }
        angles(part, aim.mul(yaw));
    }

    private void movePivot(ModelPart part, Matrix4f skin) {
        skin.transformPosition(part.x / PIXELS, (PIVOT_HEIGHT - part.y) / PIXELS, -part.z / PIXELS, point);
        part.x = point.x * PIXELS;
        part.y = PIVOT_HEIGHT - point.y * PIXELS;
        part.z = -point.z * PIXELS;
    }

    private void rotation(Matrix4f skin, Quaternionf out) {
        basis.set(skin.m00(), skin.m01(), skin.m02(), skin.m10(), skin.m11(), skin.m12(), skin.m20(), skin.m21(), skin.m22());
        out.setFromUnnormalized(basis);
    }

    private void angles(ModelPart part, Quaternionf rig) {
        turn.set(rig.x, -rig.y, -rig.z, rig.w);
        basis.set(turn).getEulerAnglesZYX(angles);
        part.setRotation(angles.x, angles.y, angles.z);
    }
}
