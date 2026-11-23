package kotakbaz.rain.mixin;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.inventory.InventoryLayoutManager;
import kotakbaz.rain.inventory.InventorySlotState;
import kotakbaz.rain.inventory.InventorySlotVisual;
import kotakbaz.rain.inventory.InventorySorter;
import kotakbaz.rain.inventory.MissingItem;
import kotakbaz.rain.module.modules.hud.InterfaceAnimationModule;
import kotakbaz.rain.module.modules.player.ItemScrollerModule;
import kotakbaz.rain.module.modules.player.ShulkerHelperModule;
import kotakbaz.rain.module.modules.render.ItemHighliterModule;
import kotakbaz.rain.render.access.InventoryAnimationAccess;
import kotakbaz.rain.render.state.OverlayRenderScope;
import kotakbaz.rain.server.TeamSelector;
import kotakbaz.rain.ui.inventory.AutoSortButton;
import kotakbaz.rain.ui.inventory.InventoryManagerButton;
import kotakbaz.rain.ui.inventory.InventoryManagerScreen;
import kotakbaz.rain.ui.inventory.InventorySortButton;
import kotakbaz.rain.ui.inventory.SortButtonAccess;
import kotakbaz.rain.util.text.PlayerNameSanitizer;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.ingame.ScreenHandlerProvider;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Mixin(HandledScreen.class)
public abstract class MixinHandledScreen<T extends ScreenHandler> extends Screen
        implements InventoryAnimationAccess, SortButtonAccess, ScreenHandlerProvider {
    @Unique private static final float INVENTORY_ANIMATION_START_SCALE = 0.9F;
    @Shadow protected int y;
    @Unique private static final int SORT_BUTTON_HEIGHT = 20;
    @Unique private static final int MISSING_LIST_TOP = 22;
    @Unique private InventorySortButton rain$chestSorterButton;
    @Unique private long rain$inventoryAnimationStart;
    @Unique private static final int MISSING_ROW_SIZE = 18;
    @Shadow protected int backgroundWidth;
    @Unique private AutoSortButton rain$funTimeOnlineHelperButton;
    @Unique private static final Identifier MISSING_SLOT;
    @Unique private ButtonWidget rain$sortButton;
    @Unique private static final long INVENTORY_ANIMATION_DURATION_NANOS = 240000000L;
    @Unique private static final int MISSING_PANEL_WIDTH = 86;
    @Unique private InventoryManagerButton rain$inventoryChestButton;
    @Shadow protected int backgroundHeight;
    @Shadow protected int x;
    @Unique private static final int SORT_BUTTON_WIDTH = 92;
    @Unique private static final int MISSING_PANEL_GAP = 4;
    @Shadow protected Slot focusedSlot;
    @Unique private boolean rain$backgroundAnimationPose;
    @Unique private boolean rain$inventoryAnimationFinished;
    @Unique private static final Identifier MISSING_PANEL_BACKGROUND;
    @Unique private static final Identifier MISSING_SLOT_HIGHLIGHT;
    @Unique private static final int MISSING_ROW_HEIGHT = 20;
    @Unique private long lastQuickMoveAt;
    @Unique private int rain$missingScroll;

    @Inject(method = "renderMain", at = @At("RETURN"))
    private void rain$tintSortingButton(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        if (this.rain$sortButton != null
                && this.rain$sortButton.visible
                && InventoryLayoutManager.INSTANCE.isSorting()) {
            drawcontext.fill(
                    this.rain$sortButton.getX() + 2,
                    this.rain$sortButton.getY() + 2,
                    this.rain$sortButton.getRight() - 2,
                    this.rain$sortButton.getBottom() - 2,
                    953236283);
        }
    }

    @Shadow
    protected abstract void onMouseClick(Slot slot, int i, int j, SlotActionType slotactiontype);

    @Inject(method = "mouseClicked", at = @At("RETURN"))
    private void rain$dropSortButtonFocus(
            Click click, boolean flag, CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (this.getFocused() == this.rain$sortButton) {
            this.setFocused(null);
        }
    }

    @Unique
    private boolean rain$showMissingPanel() {
        MinecraftClient minecraftclient = MinecraftClient.getInstance();
        ServerInfo serverinfo = minecraftclient.getCurrentServerEntry();
        return (Object) this instanceof InventoryScreen
                && InventoryLayoutManager.INSTANCE.hasLoadedInventory()
                && RainClient.INSTANCE.getCustomScreen() == null
                && serverinfo != null
                && serverinfo.address != null
                && serverinfo.address.toLowerCase(Locale.ROOT).contains("funtime")
                && !InventoryLayoutManager.INSTANCE.missingItems().isEmpty();
    }

    @Unique
    private boolean rain$isDelayComplete() {
        return System.currentTimeMillis() - this.lastQuickMoveAt
                >= ItemScrollerModule.INSTANCE.delayMs();
    }

    public boolean rain$pushInventoryAnimation(DrawContext drawcontext) {
        float f = this.rain$getInventoryAnimationProgress();
        if (f >= 1.0F) {
            return false;
        }

        float f1 = 0.9F + 0.100000024F * f;
        float f2 = this.x + this.backgroundWidth * 0.5F;
        float f3 = this.y + this.backgroundHeight * 0.5F;
        drawcontext.getMatrices().pushMatrix();
        drawcontext.getMatrices().translate(f2, f3);
        drawcontext.getMatrices().scale(f1, f1);
        drawcontext.getMatrices().translate(-f2, -f3);
        OverlayRenderScope.push();
        return true;
    }

    @Unique
    private int rain$missingVisibleRows() {
        return Math.max(1, (this.backgroundHeight - 22 - 2) / 20);
    }

    @Unique
    private boolean rain$isOverMissingItem(double d0, double d1, int i, int j) {
        return d0 >= i && d0 < i + 18 && d1 >= j && d1 < j + 18;
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void rain$handleInventoryManagerOverlay(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        this.rain$updateInventoryButtons();
        if (this.rain$isInventoryManagerOpen()) {
            callbackinfo.cancel();
        }
    }

    @Shadow
    private boolean isPointOverSlot(Slot slot, double d0, double d1) {
        return false;
    }

    @Unique
    private int rain$missingPanelX() {
        return this.x - 4 - 86;
    }

    @Unique
    private void rain$renderMissingPanel(DrawContext drawcontext, int i, int j) {
        if (!this.rain$showMissingPanel()) {
            this.rain$missingScroll = 0;
        } else {
            MinecraftClient minecraftclient = MinecraftClient.getInstance();
            List list = InventoryLayoutManager.INSTANCE.missingItems();
            int k = this.rain$missingPanelX();
            int l = this.rain$missingVisibleRows();
            int i1 = Math.max(0, list.size() - l);
            this.rain$missingScroll = Math.min(this.rain$missingScroll, i1);
            drawcontext.drawGuiTexture(
                    RenderPipelines.GUI_TEXTURED,
                    MISSING_PANEL_BACKGROUND,
                    k,
                    this.y,
                    86,
                    this.backgroundHeight);
            drawcontext.drawText(
                    minecraftclient.textRenderer, "Не хватает:", k + 8, this.y + 7, -1, true);
            if (list.isEmpty()) {
                drawcontext.drawText(
                        minecraftclient.textRenderer,
                        "Ничего",
                        k + 8,
                        this.y + 22 + 5,
                        -5592406,
                        false);
            } else {
                int j1 = Math.min(list.size(), this.rain$missingScroll + l);

                for (int k1 = this.rain$missingScroll; k1 < j1; k1++) {
                    MissingItem missingItem = (MissingItem) list.get(k1);
                    int l1 = this.y + 22 + (k1 - this.rain$missingScroll) * 20;
                    int i2 = k + 7;
                    String s = "x" + missingItem.getCount();
                    int j2 = i2 + 18 + 6;
                    drawcontext.drawGuiTexture(
                            RenderPipelines.GUI_TEXTURED, MISSING_SLOT, i2, l1, 18, 18);
                    drawcontext.drawItem(missingItem.getStack(), i2 + 1, l1 + 1);
                    drawcontext.drawText(minecraftclient.textRenderer, s, j2, l1 + 5, -1, true);
                    if (this.rain$isOverMissingItem(i, j, i2, l1)) {
                        drawcontext.drawGuiTexture(
                                RenderPipelines.GUI_TEXTURED,
                                MISSING_SLOT_HIGHLIGHT,
                                i2 - 3,
                                l1 - 3,
                                24,
                                24);
                    }
                }

                if (i1 > 0) {
                    this.rain$renderMissingScrollbar(drawcontext, k, list.size(), l, i1);
                }
            }
        }
    }

    @Inject(method = "renderMain", at = @At("HEAD"))
    private void rain$positionInventoryChestButton(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        this.rain$updateInventoryButtons();
        this.rain$processItemScroller(i, j);
        if ((Object) this instanceof InventoryScreen) {
            InventoryLayoutManager.INSTANCE.beginInventoryFrame(this.getScreenHandler());
            this.rain$renderMissingPanel(drawcontext, i, j);
        }
    }

    @Unique
    private boolean rain$isInventoryManagerOpen() {
        return (Object) this instanceof InventoryScreen
                && RainClient.INSTANCE.getCustomScreen() == InventoryManagerScreen.INSTANCE;
    }

    @Unique
    private void rain$processItemScroller(int i, int j) {
        if (!this.rain$isInventoryManagerOpen() && !this.rain$isAutomationSorting()) {
            MinecraftClient minecraftclient = MinecraftClient.getInstance();
            if (minecraftclient.player != null && minecraftclient.world != null) {
                if (ItemScrollerModule.INSTANCE.isEnabled()) {
                    if (!ItemScrollerModule.INSTANCE.isBlockedOnCurrentServer()) {
                        if (this.rain$isShiftDown(minecraftclient)
                                && this.rain$isHoldingLeftMouse(minecraftclient)) {
                            if (this.rain$isDelayComplete()) {
                                List list = this.getScreenHandler().slots;

                                for (int k = 0; k < list.size(); k++) {
                                    Slot slot = (Slot) list.get(k);
                                    if (slot != null
                                            && slot.isEnabled()
                                            && !slot.getStack().isEmpty()
                                            && this.isPointOverSlot(slot, i, j)) {
                                        this.onMouseClick(slot, k, 0, SlotActionType.QUICK_MOVE);
                                        this.lastQuickMoveAt = System.currentTimeMillis();
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void rain$blockInventoryKey(
            KeyInput keyinput, CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (this.rain$isInventoryManagerOpen() || this.rain$isAutomationSorting()) {
            callbackinforeturnable.setReturnValue(true);
        }
    }

    @Unique
    private boolean rain$isInsideMissingPanel(double d0, double d1) {
        int i = this.rain$missingPanelX();
        return d0 >= i && d0 < i + 86 && d1 >= this.y && d1 < this.y + this.backgroundHeight;
    }

    public void rain$popInventoryAnimation(DrawContext drawcontext) {
        OverlayRenderScope.pop();
        drawcontext.getMatrices().popMatrix();
    }

    @Unique
    private List<Text> rain$slotTooltip(
            InventorySlotVisual inventorySlotVisual, ItemStack itemstack) {
        List list = new ArrayList<>();
        if (!itemstack.isEmpty()) {
            list.addAll(Screen.getTooltipFromItem(MinecraftClient.getInstance(), itemstack));
        }

        if (!list.isEmpty()) {
            list.add(Text.empty());
        }

        switch (inventorySlotVisual.getState()) {
            case CORRECT:
                list.add(Text.literal("На своём месте").formatted(Formatting.GREEN));
                break;
            case MISSING:
                list.add(
                        Text.literal("Должно быть: ")
                                .formatted(Formatting.YELLOW)
                                .append(inventorySlotVisual.getExpected().getName()));
                list.add(
                        Text.literal(
                                        inventorySlotVisual.getAvailable()
                                                ? "Предмет находится в другом слоте"
                                                : "Предмета нет в инвентаре")
                                .formatted(
                                        inventorySlotVisual.getAvailable()
                                                ? Formatting.GOLD
                                                : Formatting.RED));
                break;
            case MISPLACED:
                list.add(Text.literal("Не на своём месте").formatted(Formatting.GOLD));
                Integer integer = inventorySlotVisual.getDestination();
                list.add(
                        Text.literal(
                                        integer == null
                                                ? "Для предмета нет места в шаблоне"
                                                : "Правильное место: "
                                                        + InventoryLayoutManager.INSTANCE.slotName(
                                                                integer))
                                .formatted(Formatting.GRAY));
                break;
            case CONFLICT:
                list.add(
                        Text.literal("Должно быть: ")
                                .formatted(Formatting.RED)
                                .append(inventorySlotVisual.getExpected().getName()));
        }

        return list;
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void rain$blockInventoryClick(
            Click click, boolean flag, CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (this.rain$isInventoryManagerOpen()) {
            callbackinforeturnable.setReturnValue(true);
        } else if (this.rain$isAutomationSorting()
                && !this.rain$isSortButtonHovered(click.x(), click.y())) {
            callbackinforeturnable.setReturnValue(true);
        } else {
            if (click.button() == 0) {
                MissingItem missingItem = this.rain$missingItemAt(click.x(), click.y());
                if (missingItem != null) {
                    this.rain$searchAuction(missingItem);
                    callbackinforeturnable.setReturnValue(true);
                }
            }
        }
    }

    @Unique
    private MissingItem rain$missingItemAt(double d0, double d1) {
        if (this.rain$showMissingPanel() && this.rain$isInsideMissingPanel(d0, d1)) {
            int i = (int) d1 - this.y - 22;
            if (i < 0) {
                return null;
            }

            int j = i / 20;
            if (j >= this.rain$missingVisibleRows()) {
                return null;
            }

            int k = this.rain$missingPanelX() + 7;
            int l = this.y + 22 + j * 20;
            if (!this.rain$isOverMissingItem(d0, d1, k, l)) {
                return null;
            }

            List list = InventoryLayoutManager.INSTANCE.missingItems();
            int i1 = this.rain$missingScroll + j;
            return i1 < list.size() ? (MissingItem) list.get(i1) : null;
        } else {
            return null;
        }
    }

    @Unique
    private boolean rain$isShiftDown(MinecraftClient minecraftclient) {
        return InputUtil.isKeyPressed(minecraftclient.getWindow(), 340)
                || InputUtil.isKeyPressed(minecraftclient.getWindow(), 344);
    }

    @Unique
    private void rain$drawSlotBorder(DrawContext drawcontext, int i, int j, int k) {
        drawcontext.fill(i - 1, j - 1, i + 17, j, k);
        drawcontext.fill(i - 1, j + 16, i + 17, j + 17, k);
        drawcontext.fill(i - 1, j, i, j + 16, k);
        drawcontext.fill(i + 16, j, i + 17, j + 16, k);
    }

    @Unique
    private boolean rain$isHoldingLeftMouse(MinecraftClient minecraftclient) {
        return GLFW.glfwGetMouseButton(minecraftclient.getWindow().getHandle(), 0) == 1;
    }

    @Inject(method = "drawMouseoverTooltip", at = @At("HEAD"), cancellable = true)
    private void rain$renderInventoryLayoutTooltip(
            DrawContext drawcontext, int i, int j, CallbackInfo callbackinfo) {
        if (this.focusedSlot != null
                && ShulkerHelperModule.INSTANCE.scheduleTooltip(
                        drawcontext, this.focusedSlot.getStack(), i, j)) {
            callbackinfo.cancel();
        } else if ((Object) this instanceof InventoryScreen) {
            if (this.focusedSlot != null) {
                int k = this.getScreenHandler().slots.indexOf(this.focusedSlot);
                InventorySlotVisual inventorySlotVisual =
                        InventoryLayoutManager.INSTANCE.visualAt(k);
                if (inventorySlotVisual != null) {
                    ItemStack itemstack = this.focusedSlot.getStack();
                    ItemStack itemstack1 =
                            itemstack.isEmpty() ? inventorySlotVisual.getExpected() : itemstack;
                    drawcontext.drawTooltip(
                            MinecraftClient.getInstance().textRenderer,
                            this.rain$slotTooltip(inventorySlotVisual, itemstack),
                            itemstack1.getTooltipData(),
                            i,
                            j,
                            (Identifier) itemstack1.get(DataComponentTypes.TOOLTIP_STYLE));
                    callbackinfo.cancel();
                }
            }
        }
    }

    @Inject(method = "drawSlot", at = @At("RETURN"))
    private void rain$renderInventoryLayoutState(
            DrawContext drawcontext, Slot slot, int i, int j, CallbackInfo callbackinfo) {
        if ((Object) this instanceof InventoryScreen) {
            int k = this.getScreenHandler().slots.indexOf(slot);
            if (k >= 0) {
                InventorySlotVisual inventorySlotVisual =
                        InventoryLayoutManager.INSTANCE.visualAt(k);
                if (inventorySlotVisual != null) {
                    if (inventorySlotVisual.getState() == InventorySlotState.CONFLICT) {
                        drawcontext.fill(
                                slot.x + 7, slot.y + 7, slot.x + 17, slot.y + 17, -871362544);
                        drawcontext.getMatrices().pushMatrix();
                        drawcontext.getMatrices().translate(slot.x + 8, slot.y + 8);
                        drawcontext.getMatrices().scale(0.5F, 0.5F);
                        drawcontext.drawItem(inventorySlotVisual.getExpected(), 0, 0);
                        drawcontext.getMatrices().popMatrix();
                    }

                    this.rain$drawSlotBorder(
                            drawcontext,
                            slot.x,
                            slot.y,
                            this.rain$slotColor(inventorySlotVisual.getState()));
                }
            }
        }
    }

    @Unique
    private void rain$renderMissingScrollbar(DrawContext drawcontext, int i, int j, int k, int l) {
        int i1 = this.y + 22;
        int j1 = k * 20 - 2;
        int k1 = Math.max(12, j1 * k / j);
        int l1 = i1 + (j1 - k1) * this.rain$missingScroll / l;
        int i2 = i + 86 - 4;
        drawcontext.fill(i2, i1, i2 + 2, i1 + j1, -15000805);
        drawcontext.fill(i2, l1, i2 + 2, l1 + k1, -5592406);
    }

    @Unique
    private int rain$slotColor(InventorySlotState inventorySlotState) {
        return switch (inventorySlotState) {
            case CORRECT -> -1942374310;
            case MISSING -> -639121845;
            case MISPLACED -> -639591874;
            case CONFLICT -> -522630325;
            default -> throw new MatchException(null, null);
        };
    }

    @Inject(method = "close", at = @At("HEAD"), cancellable = true)
    private void rain$keepInventoryOpenWhileSorting(CallbackInfo callbackinfo) {
        if (this.rain$isAutomationSorting()) {
            callbackinfo.cancel();
        }
    }

    @Inject(method = "drawSlot", at = @At("HEAD"))
    private void rain$renderItemHighliterBackground(
            DrawContext drawcontext, Slot slot, int i, int j, CallbackInfo callbackinfo) {
        ItemHighliterModule.INSTANCE.renderHighlight(drawcontext, slot.getStack(), slot.x, slot.y);
        if ((Object) this instanceof InventoryScreen) {
            int k = this.getScreenHandler().slots.indexOf(slot);
            if (k >= 0) {
                InventorySlotVisual inventorySlotVisual =
                        InventoryLayoutManager.INSTANCE.visualAt(k);
                if (inventorySlotVisual != null
                        && inventorySlotVisual.getState() == InventorySlotState.MISSING) {
                    drawcontext.drawItem(inventorySlotVisual.getExpected(), slot.x, slot.y);
                    InventoryLayoutManager.INSTANCE.markGhost(this.x + slot.x, this.y + slot.y);
                }
            }
        }
    }

    public float rain$getInventoryAnimationProgress() {
        if (this.rain$inventoryAnimationFinished) {
            return 1.0F;
        } else if (!this.rain$shouldAnimateInventory()) {
            this.rain$inventoryAnimationFinished = true;
            return 1.0F;
        } else {
            long i = Math.max(0L, System.nanoTime() - this.rain$inventoryAnimationStart);
            if (i >= 240000000L) {
                this.rain$inventoryAnimationFinished = true;
                return 1.0F;
            } else {
                float f = (float) i / 2.4E8F;
                float f1 = 1.0F - f;
                return 1.0F - f1 * f1 * f1 * f1;
            }
        }
    }

    @Unique
    private void rain$searchAuction(MissingItem missingItem) {
        MinecraftClient minecraftclient = MinecraftClient.getInstance();
        if (minecraftclient.getNetworkHandler() != null) {
            String s = PlayerNameSanitizer.sanitizeName(missingItem.getStack().getName());
            if (!s.isEmpty()) {
                InventoryLayoutManager.INSTANCE.expectInventoryReturnFromAuction();
                minecraftclient.getNetworkHandler().sendChatCommand("ah search " + s);
            }
        }
    }

    @Inject(method = "mouseReleased", at = @At("HEAD"), cancellable = true)
    private void rain$blockInventoryRelease(
            Click click, CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (this.rain$isInventoryManagerOpen() || this.rain$isAutomationSorting()) {
            callbackinforeturnable.setReturnValue(true);
        }
    }

    @Inject(method = "renderBackground", at = @At("RETURN"))
    private void rain$finishInventoryBackgroundAnimation(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        if (this.rain$backgroundAnimationPose) {
            this.rain$popInventoryAnimation(drawcontext);
            this.rain$backgroundAnimationPose = false;
        }
    }

    @Inject(method = "mouseScrolled", at = @At("HEAD"), cancellable = true)
    private void rain$blockInventoryScroll(
            double d0,
            double d1,
            double d2,
            double d3,
            CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (this.rain$isInsideMissingPanel(d0, d1) && this.rain$showMissingPanel()) {
            int i =
                    Math.max(
                            0,
                            InventoryLayoutManager.INSTANCE.missingItems().size()
                                    - this.rain$missingVisibleRows());
            if (i > 0 && d3 != 0.0) {
                this.rain$missingScroll =
                        Math.max(0, Math.min(i, this.rain$missingScroll + (d3 > 0.0 ? -1 : 1)));
                callbackinforeturnable.setReturnValue(true);
                return;
            }
        }

        if (this.rain$isInventoryManagerOpen() || this.rain$isAutomationSorting()) {
            callbackinforeturnable.setReturnValue(true);
        }
    }

    @Unique
    private boolean rain$shouldAnimateInventory() {
        return InterfaceAnimationModule.INSTANCE.isEnabled()
                && (Boolean) InterfaceAnimationModule.INSTANCE.getAnimateInventory().getValue();
    }

    @Unique
    private void rain$updateInventoryButtons() {
        boolean flag = InventoryLayoutManager.INSTANCE.isSorting();
        if (this.rain$chestSorterButton != null) {
            this.rain$chestSorterButton.attachToContainer(this.x, this.y, this.backgroundWidth);
            this.rain$chestSorterButton.visible = true;
        }

        if (this.rain$funTimeOnlineHelperButton != null) {
            this.rain$funTimeOnlineHelperButton.attachToContainer(
                    this.x, this.y, this.backgroundWidth);
            this.rain$funTimeOnlineHelperButton.visible =
                    TeamSelector.INSTANCE.shouldShowButton(this.title);
        }

        if (this.rain$inventoryChestButton != null) {
            this.rain$inventoryChestButton.attachToInventory(this.x, this.y, this.backgroundWidth);
            this.rain$inventoryChestButton.visible = !flag;
        }

        if (this.rain$sortButton != null) {
            if (this.getFocused() == this.rain$sortButton) {
                this.setFocused(null);
            }

            this.rain$sortButton.setFocused(false);
            this.rain$sortButton.setX(this.x + (this.backgroundWidth - 92) / 2);
            this.rain$sortButton.setY(this.y - 20 - 2);
            this.rain$sortButton.visible =
                    InventoryLayoutManager.INSTANCE.hasLoadedInventory()
                            && RainClient.INSTANCE.getCustomScreen() == null;
            this.rain$sortButton.setMessage(
                    flag
                            ? Text.literal("Сортирую..(Стоп)").formatted(Formatting.RED)
                            : Text.literal("Сортировать"));
        }
    }

    @Inject(method = "mouseDragged", at = @At("HEAD"), cancellable = true)
    private void rain$blockInventoryDrag(
            Click click,
            double d0,
            double d1,
            CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (this.rain$isInventoryManagerOpen() || this.rain$isAutomationSorting()) {
            callbackinforeturnable.setReturnValue(true);
        }
    }

    @Inject(method = "init", at = @At("RETURN"))
    private void rain$addInventoryChestButton(CallbackInfo callbackinfo) {
        this.rain$inventoryAnimationStart = System.nanoTime();
        this.rain$inventoryAnimationFinished = false;
        if (this.getScreenHandler() instanceof GenericContainerScreenHandler) {
            if (TeamSelector.INSTANCE.isSelectorMenu(this.title)) {
                if (TeamSelector.INSTANCE.shouldShowButton(this.title)) {
                    this.rain$funTimeOnlineHelperButton =
                            (AutoSortButton) (Object) this.addDrawableChild(new AutoSortButton());
                }
            } else if (InventorySorter.INSTANCE.isChestScreen(this.title)) {
                this.rain$chestSorterButton =
                        (InventorySortButton)
                                (Object) this.addDrawableChild(new InventorySortButton());
            }
        }

        if (!((Object) this instanceof InventoryScreen)) {
            this.rain$updateInventoryButtons();
        } else {
            this.rain$inventoryChestButton =
                    (InventoryManagerButton)
                            (Object) this.addDrawableChild(new InventoryManagerButton());
            this.rain$sortButton =
                    (ButtonWidget)
                            (Object)
                                    this.addDrawableChild(
                                            ButtonWidget.builder(
                                                            Text.literal("Сортировать"),
                                                            buttonwidget ->
                                                                    this.rain$toggleSorting())
                                                    .dimensions(0, 0, 92, 20)
                                                    .build());
            this.rain$missingScroll = 0;
            this.rain$updateInventoryButtons();
        }
    }

    @Inject(
            method =
                    "onMouseClick(Lnet/minecraft/screen/slot/Slot;IILnet/minecraft/screen/slot/SlotActionType;)V",
            at = @At("HEAD"),
            cancellable = true)
    private void rain$blockInventorySlotAction(
            Slot slot, int i, int j, SlotActionType slotactiontype, CallbackInfo callbackinfo) {
        if (this.rain$isInventoryManagerOpen() || this.rain$isAutomationSorting()) {
            callbackinfo.cancel();
        }
    }

    @Unique
    private void rain$toggleSorting() {
        ((HandledScreen) (Object) this).endTouchDrag();
        InventoryLayoutManager.INSTANCE.toggleSorting();
        this.setFocused(null);
        this.rain$sortButton.setFocused(false);
    }

    @Inject(
            method = "renderBackground",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;drawBackground(Lnet/minecraft/client/gui/DrawContext;FII)V"))
    private void rain$beginInventoryBackgroundAnimation(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        this.rain$backgroundAnimationPose = this.rain$pushInventoryAnimation(drawcontext);
    }

    @Unique
    private boolean rain$isAutomationSorting() {
        return InventoryLayoutManager.INSTANCE.isSorting()
                || InventorySorter.INSTANCE.isSorting()
                || TeamSelector.INSTANCE.isRunning();
    }

    public boolean rain$isSortButtonHovered(double d0, double d1) {
        boolean flag =
                this.rain$sortButton != null
                        && this.rain$sortButton.visible
                        && this.rain$sortButton.isMouseOver(d0, d1);
        boolean flag1 =
                this.rain$chestSorterButton != null
                        && this.rain$chestSorterButton.visible
                        && this.rain$chestSorterButton.isMouseOver(d0, d1);
        boolean flag2 =
                this.rain$funTimeOnlineHelperButton != null
                        && this.rain$funTimeOnlineHelperButton.visible
                        && this.rain$funTimeOnlineHelperButton.isMouseOver(d0, d1);
        return flag || flag1 || flag2;
    }

    protected MixinHandledScreen(Text text) {
        super(text);
    }

    static {
        MISSING_PANEL_BACKGROUND = Identifier.ofVanilla("popup/background");
        MISSING_SLOT = Identifier.ofVanilla("container/slot");
        MISSING_SLOT_HIGHLIGHT = Identifier.ofVanilla("container/slot_highlight_front");
    }
}
