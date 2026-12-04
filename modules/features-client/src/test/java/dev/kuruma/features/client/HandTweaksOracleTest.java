package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.HandTransform;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Setting;
import java.util.ArrayList;
import java.util.List;
import java.util.SplittableRandom;
import net.minecraft.SharedConstants;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.saveddata.maps.MapId;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * The oracle of the hand tweaks (ADR-0132): every swing's pose (position and normal matrices) over
 * the swing for both hands and sides, with changed speeds, sizes and powers and a custom swing;
 * the hand offsets, scales and item poses of every view model; the editors each hand gets and what
 * editing them changes; the settings - recorded from the earlier code and compared bit for bit.
 * The style 4 swings run on the frame clock and are covered by their own tests; here only whether
 * they replace the swing is recorded.
 */
final class HandTweaksOracleTest {

    private static final float[] PROGRESS = {0f, 1.0E-4f, 0.01f, 0.05f, 0.125f, 0.2f, 1f / 3f, 0.4f, 0.5f, 0.61f, 0.75f,
        0.9f, 0.999f, 1f};

    private static final List<HandTweaksFeature.SwingType> RECORDED = java.util.Arrays.stream(
        HandTweaksFeature.SwingType.values()).filter(type -> !type.style6() && !type.style7()).toList();

    private static boolean recorded(Object option) {
        return !(option instanceof HandTweaksFeature.SwingType type && (type.style6() || type.style7()))
            && option != HandTweaksFeature.ViewModelMode.CLIPS;
    }

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    @SuppressWarnings("unchecked")
    void posesTheHandsAsTheEarlierCodeDid() {
        OracleTrace trace = new OracleTrace();
        HandTweaksFeature feature = new HandTweaksFeature();
        // The trace was recorded before the sixth style's swings (ADR-0167) and the hand clips (ADR-0307); they are left out of it.
        List<Setting<?>> settings = feature.settingList().stream().filter(s -> !s.id().startsWith("style6") && !s.id().startsWith("style7") && !s.id().startsWith("handclip")).toList();
        trace.settings(settings, HandTweaksOracleTest::recorded);
        for (HandTweaksFeature.SwingType type : RECORDED) {
            trace.line("type", type, type.ordinal(), type.style2(), type.style4(), type.style5(), type.usesSwingSpeed());
        }
        BooleanSetting enable = (BooleanSetting) feature.setting("enableswing").orElseThrow();
        var swingType = (EnumSetting<HandTweaksFeature.SwingType>) feature.setting("swingtype").orElseThrow();
        trace.line("duration off", feature.swingDuration());
        trace.line("vanilla when off", swing(feature, InteractionHand.MAIN_HAND, 0.5f, 0f, 1, HumanoidArm.RIGHT));
        enable.set(true);
        for (HandTweaksFeature.SwingType type : RECORDED) {
            swingType.set(type);
            trace.shown(settings);
            trace.line("type", type, "duration", feature.swingDuration());
            for (InteractionHand hand : InteractionHand.values()) {
                for (int side : new int[] {1, -1}) {
                    for (float equip : new float[] {0f, 0.6f}) {
                        for (float progress : PROGRESS) {
                            HumanoidArm arm = side > 0 ? HumanoidArm.RIGHT : HumanoidArm.LEFT;
                            if (type.style4()) {
                                trace.line(hand, side, equip, progress, "replaces",
                                    feature.swing(new PoseStack(), hand, progress, equip, side, arm));
                                continue;
                            }
                            trace.line(hand, side, equip, progress, swing(feature, hand, progress, equip, side, arm));
                        }
                    }
                }
                PoseStack four = new PoseStack();
                boolean replaced = feature.swing(four, hand, 0.37f, 1, HumanoidArm.RIGHT);
                trace.line("four arguments", hand, replaced, type.style4() ? "on the frame clock" : pose(four));
            }
        }
        FloatSetting swingSpeed = (FloatSetting) feature.setting("swingspeed").orElseThrow();
        FloatSetting style2Speed = (FloatSetting) feature.setting("style2speed").orElseThrow();
        FloatSetting style2Size = (FloatSetting) feature.setting("style2size").orElseThrow();
        FloatSetting style5Power = (FloatSetting) feature.setting("style5power").orElseThrow();
        for (float[] values : new float[][] {{0.5f, 0.5f, 0.1f, 1f}, {2f, 2f, 3f, 10f}, {1.005f, 1.005f, 1.7f, 2.35f},
            {0.75f, 0.995f, 0.55f, 7.4f}, {1.37f, 1.3f, 2.2f, 5f}}) {
            swingSpeed.set(values[0]);
            style2Speed.set(values[1]);
            style2Size.set(values[2]);
            style5Power.set(values[3]);
            trace.line("speeds", swingSpeed.get(), style2Speed.get(), style2Size.get(), style5Power.get());
            for (HandTweaksFeature.SwingType type : RECORDED) {
                if (type.style4()) {
                    continue;
                }
                swingType.set(type);
                trace.line("type", type, "duration", feature.swingDuration());
                for (int side : new int[] {1, -1}) {
                    for (float progress : PROGRESS) {
                        trace.line(side, progress, swing(feature, InteractionHand.MAIN_HAND, progress, 0.3f, side,
                            HumanoidArm.RIGHT));
                    }
                }
            }
        }
        swingType.set(HandTweaksFeature.SwingType.CUSTOM);
        String[] custom = {"customtranslatex", "customtranslatey", "customtranslatez", "customrotatex", "customrotatey",
            "customrotatez", "customswingrotatex", "customswingrotatey", "customswingrotatez"};
        SplittableRandom random = new SplittableRandom(7);
        for (int variant = 0; variant < 6; variant++) {
            for (String id : custom) {
                FloatSetting setting = (FloatSetting) feature.setting(id).orElseThrow();
                setting.set(variant == 0 ? 0f : (float) random.nextDouble(setting.min(), setting.max()));
            }
            for (int side : new int[] {1, -1}) {
                for (float progress : PROGRESS) {
                    trace.line("custom", variant, side, progress, swing(feature, InteractionHand.MAIN_HAND, progress, 0f, side,
                        HumanoidArm.RIGHT));
                }
            }
        }
        enable.set(false);
        trace.line("duration off again", feature.swingDuration());

        viewModels(trace, feature, settings);
        trace.verify("hand-tweaks");
    }

    @SuppressWarnings("unchecked")
    private static void viewModels(OracleTrace trace, HandTweaksFeature feature, List<Setting<?>> settings) {
        ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
        ItemStack crossbow = new ItemStack(Items.CROSSBOW);
        ItemStack apple = new ItemStack(Items.APPLE);
        ItemStack potion = new ItemStack(Items.POTION);
        ItemStack map = new ItemStack(Items.FILLED_MAP);
        ItemStack idMap = new ItemStack(Items.FILLED_MAP);
        idMap.set(DataComponents.MAP_ID, new MapId(3));
        ItemStack paper = new ItemStack(Items.PAPER);
        paper.set(DataComponents.MAP_ID, new MapId(4));
        List<ItemStack> stacks = List.of(ItemStack.EMPTY, sword, crossbow, apple, potion, map, idMap, paper);
        SplittableRandom random = new SplittableRandom(11);
        for (Setting<?> setting : settings) {
            if (setting instanceof FloatSetting number && !number.id().startsWith("custom")
                && !number.id().startsWith("style2") && !number.id().equals("swingspeed")
                && !number.id().startsWith("style4s") && !number.id().equals("style5power")) {
                number.set((float) random.nextDouble(number.min(), number.max()));
            }
        }
        trace.line("layout values");
        trace.settings(settings, HandTweaksOracleTest::recorded);
        var mode = (EnumSetting<HandTweaksFeature.ViewModelMode>) feature.setting("viewmodelmode").orElseThrow();
        BooleanSetting style4Model = (BooleanSetting) feature.setting("style4viewmodel").orElseThrow();
        BooleanSetting mirror = (BooleanSetting) feature.setting("style4mirror").orElseThrow();
        BooleanSetting landing = (BooleanSetting) feature.setting("punchylanding").orElseThrow();
        List<HandTransform.EditablePose> editors = new ArrayList<>();
        for (HandTweaksFeature.ViewModelMode viewModel : HandTweaksFeature.ViewModelMode.values()) {
            if (viewModel == HandTweaksFeature.ViewModelMode.CLIPS) {
                continue; // added after the trace was recorded (ADR-0307); HandClipRigTest covers it
            }
            for (boolean fourModel : new boolean[] {false, true}) {
                for (boolean reflect : new boolean[] {true, false}) {
                    for (boolean land : new boolean[] {false, true}) {
                        mode.set(viewModel);
                        style4Model.set(fourModel);
                        mirror.set(reflect);
                        landing.set(land);
                        trace.line("view model", viewModel, "style 4 model", fourModel, "mirror", reflect, "landing", land);
                        trace.shown(settings);
                        for (InteractionHand hand : InteractionHand.values()) {
                            trace.line("scale", hand, feature.scale(hand));
                            for (HumanoidArm arm : HumanoidArm.values()) {
                                HandTransform.EditablePose editor = feature.editablePose(hand, arm);
                                int index = editors.indexOf(editor);
                                if (index < 0) {
                                    editors.add(editor);
                                    index = editors.size() - 1;
                                }
                                trace.line("editor", hand, arm, index, editor == null ? "-" : editor(editor));
                                for (ItemStack stack : stacks) {
                                    PoseStack a = new PoseStack();
                                    feature.offset(a, hand, stack);
                                    PoseStack b = new PoseStack();
                                    feature.offset(b, hand, stack, arm);
                                    PoseStack c = new PoseStack();
                                    feature.offset(c, hand, stack, arm, 0.35f);
                                    PoseStack d = new PoseStack();
                                    feature.itemPose(d, hand, stack, arm, apple);
                                    PoseStack e = new PoseStack();
                                    feature.itemPose(e, hand, stack, arm, potion);
                                    trace.line("pose", hand, arm, stack.getItem(), stack.has(DataComponents.MAP_ID), pose(a),
                                        pose(b), pose(c), pose(d), pose(e));
                                }
                            }
                        }
                    }
                }
            }
        }
        mode.set(HandTweaksFeature.ViewModelMode.STYLE5);
        for (String axis : new String[] {"style5mainscalex", "style5mainscaley", "style5mainscalez"}) {
            FloatSetting scale = (FloatSetting) feature.setting(axis).orElseThrow();
            float before = scale.get();
            scale.set(0f);
            PoseStack flat = new PoseStack();
            feature.itemPose(flat, InteractionHand.MAIN_HAND, sword, HumanoidArm.RIGHT, apple);
            trace.line("flat", axis, pose(flat));
            scale.set(before);
        }
        trace.line("editors", editors.size());
        for (int i = 0; i < editors.size(); i++) {
            HandTransform.EditablePose editor = editors.get(i);
            if (editor == null) {
                continue;
            }
            editor.place(0.13f, -0.07f);
            editor.depth(1.5);
            editor.resize(-2, 0);
            editor.resize(1, 1);
            editor.resize(3, 2);
            editor.rotate(12f, -7f);
            editor.roll(3);
            trace.line("edited", i, editor(editor));
            trace.settings(settings, HandTweaksOracleTest::recorded);
            editor.reset();
            trace.line("reset", i, editor(editor));
        }
        for (InteractionHand hand : InteractionHand.values()) {
            trace.line("rendered arm", hand, feature.renderedMainArm(HumanoidArm.RIGHT), feature.renderedMainArm(HumanoidArm.LEFT));
            feature.toggleRenderedArm();
        }
        trace.line("pressing an unbound key", feature.setting("swaphandkey").orElseThrow().value());
    }

    private static String editor(HandTransform.EditablePose editor) {
        return OracleTrace.word(editor.x()) + " " + OracleTrace.word(editor.y()) + " " + OracleTrace.word(editor.z()) + " "
            + OracleTrace.word(editor.size()) + " " + editor.axisScale() + " " + editor.rotating() + " "
            + OracleTrace.word(editor.pitch()) + " " + OracleTrace.word(editor.yaw());
    }

    private static String swing(HandTweaksFeature feature, InteractionHand hand, float progress, float equip, int side,
                                HumanoidArm arm) {
        PoseStack pose = new PoseStack();
        boolean replaced = feature.swing(pose, hand, progress, equip, side, arm);
        return replaced + " " + pose(pose);
    }

    static String pose(PoseStack pose) {
        float[] position = new float[16];
        pose.last().pose().get(position);
        float[] normal = new float[9];
        pose.last().normal().get(normal);
        return OracleTrace.word(position) + " " + OracleTrace.word(normal);
    }
}
