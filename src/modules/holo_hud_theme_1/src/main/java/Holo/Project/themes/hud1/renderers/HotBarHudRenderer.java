/**
 * HotBar HUD renderer for HUD Theme 1.
 *
 * <p>Рендерит визуальную часть хотбара — 9 слотов инвентаря + выделение выбранного слота +
 * левую/правую руку (offhand). Позиция всегда авто-центрируется внизу экрана.</p>
 *
 * <h2>Соответствие оригиналу (draggables/HotBar.java):</h2>
 * <pre>
 * blurShape() + round(3) + outline    → ctx.fill() (MVP — без blur/скругления, GAP ниже)
 * rectangle + clientColor outline     → ctx.fill() с accent цветом (точная позиция 1:1)
 * drawStack() 9 слотов               → ctx.drawItem() + ctx.drawStackOverlay() (1:1)
 * drawHotbarBind() ключи биндов      → Fonts.getSize(12, SF_BOLD) (1:1)
 * offhand drawStack()                → ctx.drawItem() (1:1)
 * this.selectItemX interpolateSmooth → this.selectItemX lerp 0.2f/frame (1:1)
 * super("HotBar", 0, 50, 182, 22)   → fixed 182×22 rendering area (1:1)
 * </pre>
 *
 * <h2>Известные расхождения (GAP — Renderer Polish трек):</h2>
 * <ul>
 *   <li>Фон: blurShape() → ctx.fill() (плоский, без blur/скругления/outline)</li>
 *   <li>Выделение слота: clientColor из ThemeColorService → hardcoded accent 0xFF8844FF</li>
 *   <li>XP level, overlay message: рендерятся в MixinInGameHud (не здесь)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.hud.HotBarHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.system.font.FontRenderer;
import Holo.Project.api.system.font.Fonts;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public final class HotBarHudRenderer implements HudElementRenderer {

    // ──────────────────────────────────────────── Dimensions (1:1 с оригиналом) ──

    /** Ширина хотбара: 9 * 20 = 180 + padding 2 = 182 (super("HotBar", 0, 50, 182, 22)) */
    private static final int HOTBAR_WIDTH  = 182;
    /** Высота хотбара: super("HotBar", 0, 50, 182, 22) */
    private static final int HOTBAR_HEIGHT = 22;
    /** Шаг слота: offsetX += 20 (= ITEM_SIZE 16 + ITEM_SPACING 4) */
    private static final int SLOT_STEP     = 20;
    /** Padding внутри фона хотбара */
    private static final int PADDING       = 1;
    /** Смещение offhand (left если main=RIGHT, right если main=LEFT) */
    private static final int OFFHAND_OFFSET = 28;

    // ──────────────────────────────────────────────────────────── Colors ──

    /** Фон хотбара. ⚠️ GAP: оригинал = blurShape()+round(3)+outline */
    private static final int BG_COLOR           = 0xCC000000;
    /** Фон выделенного слота. ⚠️ GAP: оригинал = ColorUtil.getClientColor() (из ThemeFeature) */
    private static final int SELECT_FILL_COLOR  = 0x40FFFFFF;
    /** Outline выделенного слота. ⚠️ GAP: оригинал = ColorUtil.getClientColor() */
    private static final int SELECT_OUTLINE     = 0xFF8844FF;
    /** Цвет текста бинда слота. ⚠️ GAP: оригинал = ColorUtil.getDescription() */
    private static final int BIND_TEXT_COLOR    = 0xFFAAAAAA;

    // ──────────────────────────────────────────────────────── State ──

    /**
     * Плавное смещение выделения по X.
     *
     * <p>1:1 с оригинальным {@code selectItemX}:
     * {@code selectItemX = MathUtil.interpolateSmooth(1.0, selectItemX, selectedSlot * 20)}</p>
     */
    private float selectItemX = 0f;
    private static boolean missingSettingsWarned;

    // ──────────────────────────────────────── HudElementRenderer identity ──

    @Override
    @NotNull
    public String elementId() {
        return "hot_bar";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Hot Bar (Theme 1)";
    }

    // ──────────────────────────────────────────────────────── Render ──

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) return;
        ClientPlayerEntity player = client.player;

        // 1:1: позиция всегда авто-центрируется внизу экрана
        // this.setX((screenWidth - this.getWidth()) / 2); this.setY(screenHeight - 27)
        int screenW  = ctx.getScaledWindowWidth();
        int screenH  = ctx.getScaledWindowHeight();
        int renderX  = (screenW - HOTBAR_WIDTH) / 2;
        int renderY  = screenH - 27;

        // ── Smooth selected slot animation ─────────────────────────────────
        // 1:1: selectItemX = interpolateSmooth(1.0, selectItemX, selectedSlot * 20)
        float targetSelectX = player.getInventory().selectedSlot * (float) SLOT_STEP;
        selectItemX = selectItemX + (targetSelectX - selectItemX) * 0.2f;

        // ── Hotbar background ───────────────────────────────────────────────
        // ⚠️ GAP: оригинал = blurShape()+round(3.0F)+outline
        ctx.fill(renderX - 1, renderY - 1, renderX + HOTBAR_WIDTH + 1, renderY + HOTBAR_HEIGHT + 1, BG_COLOR);

        // ── Selected slot highlight ─────────────────────────────────────────
        // 1:1: rectangle(x + selectItemX + 1, y + 1, 20, 20) + round(2.25F) + clientColor outline
        int selectX = renderX + (int) selectItemX + PADDING;
        int selectY = renderY + PADDING;
        ctx.fill(selectX, selectY, selectX + SLOT_STEP, selectY + SLOT_STEP, SELECT_FILL_COLOR);
        // Outline: 1px border
        ctx.fill(selectX,              selectY,              selectX + SLOT_STEP, selectY + 1,         SELECT_OUTLINE);
        ctx.fill(selectX,              selectY + SLOT_STEP - 1, selectX + SLOT_STEP, selectY + SLOT_STEP, SELECT_OUTLINE);
        ctx.fill(selectX,              selectY,              selectX + 1,         selectY + SLOT_STEP, SELECT_OUTLINE);
        ctx.fill(selectX + SLOT_STEP - 1, selectY,          selectX + SLOT_STEP, selectY + SLOT_STEP, SELECT_OUTLINE);

        // ── 9 inventory slots ───────────────────────────────────────────────
        // 1:1: IntStream.range(0, 9).forEach(i -> { drawStack(inventory.main.get(i), x+i*20+2, y+2) })
        boolean showBinds = getShowBinds();
        for (int i = 0; i < 9; i++) {
            float slotX = renderX + i * SLOT_STEP + 2;
            float slotY = renderY + 2;
            ItemStack stack = player.getInventory().getStack(i);
            drawStack(ctx, client, stack, (int) slotX, (int) slotY);
            if (showBinds) {
                drawHotbarBind(ctx, client, i, (int) slotX, (int) slotY);
            }
        }

        // ── Offhand ─────────────────────────────────────────────────────────
        // 1:1: drawStack(offHand, x + (mainArm == RIGHT ? -28 : 198), y + 2, true)
        ItemStack offHand = Objects.requireNonNull(player).getOffHandStack();
        if (!offHand.isEmpty()) {
            int offX = renderX + (player.getMainArm() == Arm.RIGHT ? -OFFHAND_OFFSET : HOTBAR_WIDTH - 2);
            int offY = renderY + 2;
            // Offhand has own background (1:1: blurShape+round(3)+outline)
            ctx.fill(offX - 3, offY - 3, offX + 19, offY + 19, BG_COLOR);
            drawStack(ctx, client, offHand, offX, offY);
        }
    }

    // ──────────────────────────────────────────────────────── Helpers ──

    /**
     * Рисует предмет (item sprite + overlay).
     *
     * <p>1:1 с оригинальным {@code drawStack(context, stack, x, y, offHand)}:</p>
     * <pre>
     * Render2DUtil.defaultDrawStack(context, stack, x, y, false, true, 1.0F)
     * </pre>
     */
    private static void drawStack(@NotNull DrawContext ctx, @NotNull MinecraftClient client,
                                  @NotNull ItemStack stack, int x, int y) {
        ctx.drawItem(stack, x, y);
        ctx.drawStackOverlay(client.textRenderer, stack, x, y);
    }

    /**
     * Рисует клавишу бинда слота хотбара.
     *
     * <p>1:1 с оригинальным {@code drawHotbarBind(context, slotIndex, x, y)}:</p>
     * <pre>
     * KeyBinding kb = mc.options.hotbarKeys[slotIndex]
     * String keyName = convertRussianToEnglish(kb.getBoundKeyLocalizedText().getString())
     * Fonts.getSize(12, SF_BOLD).drawString(matrices, keyName, x+1, y+2, ColorUtil.getDescription())
     * </pre>
     */
    private static void drawHotbarBind(@NotNull DrawContext ctx, @NotNull MinecraftClient client,
                                       int slotIndex, int x, int y) {
        KeyBinding[] hotbarKeys = client.options.hotbarKeys;
        if (hotbarKeys == null || hotbarKeys.length <= slotIndex) return;

        String keyName = hotbarKeys[slotIndex].getBoundKeyLocalizedText().getString();
        if (keyName == null || keyName.isEmpty() || keyName.equalsIgnoreCase("NONE")) return;

        keyName = convertRussianToEnglish(keyName);

        FontRenderer font = Fonts.getSize(12, Fonts.Type.SF_BOLD);
        // 1:1: textX = x + 1, textY = y + 2; z-offset +250 for overlay
        ctx.getMatrices().push();
        ctx.getMatrices().translate(0f, 0f, 250f);
        font.drawString(ctx.getMatrices(), keyName, x + 1f, y + 2f, BIND_TEXT_COLOR);
        ctx.getMatrices().pop();
    }

    /**
     * Конвертирует русские символы в английские раскладку.
     *
     * <p>1:1 с {@code HotBar.convertRussianToEnglish(text)} оригинала.</p>
     */
    private static String convertRussianToEnglish(@Nullable String text) {
        if (text == null || text.isEmpty()) return text;
        final String russian = "йцукенгшщзхъфывапролджэячсмитьбю.ЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСМИТЬБЮ,";
        final String english = "qwertyuiop[]asdfghjkl;'zxcvbnm,./QWERTYUIOP{}ASDFGHJKL:\"ZXCVBNM<>?";
        StringBuilder result = new StringBuilder(text.length());
        for (char c : text.toCharArray()) {
            int idx = russian.indexOf(c);
            result.append(idx >= 0 ? english.charAt(idx) : c);
        }
        return result.toString();
    }

    /**
     * Получает showBinds из HotBarHudSettings сервиса.
     */
    private static boolean getShowBinds() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return false;
            return core.services().get(HotBarHudSettings.class).map(HotBarHudSettings::showBinds).orElseGet(() -> {
                if (!missingSettingsWarned) {
                    missingSettingsWarned = true;
                    HoloLogger.warn("HotBarHudRenderer: HotBarHudSettings service is missing; slot bind labels are disabled");
                }
                return false;
            });
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                missingSettingsWarned = true;
                HoloLogger.error("HotBarHudRenderer: failed to resolve HotBarHudSettings; slot bind labels are disabled", e);
            }
            return false;
        }
    }
}
