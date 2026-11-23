package kotakbaz.rain.mixin;

import kotakbaz.rain.inventory.InventoryLayoutManager;
import kotakbaz.rain.ui.inventory.SortButtonAccess;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.ingame.RecipeBookScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RecipeBookScreen.class)
public abstract class MixinRecipeBookScreenSorting {
    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void rain$lockRecipeBookClick(
            Click click, boolean flag, CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (this.rain$isSorting()
                && !((SortButtonAccess) (Object) this)
                        .rain$isSortButtonHovered(click.x(), click.y())) {
            callbackinforeturnable.setReturnValue(true);
        }
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void rain$lockRecipeBookKey(
            KeyInput keyinput, CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (this.rain$isSorting()) {
            callbackinforeturnable.setReturnValue(true);
        }
    }

    @Inject(method = "charTyped", at = @At("HEAD"), cancellable = true)
    private void rain$lockRecipeBookText(
            CharInput charinput, CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (this.rain$isSorting()) {
            callbackinforeturnable.setReturnValue(true);
        }
    }

    @Inject(method = "mouseDragged", at = @At("HEAD"), cancellable = true)
    private void rain$lockRecipeBookDrag(
            Click click,
            double d0,
            double d1,
            CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (this.rain$isSorting()) {
            callbackinforeturnable.setReturnValue(true);
        }
    }

    @Unique
    private boolean rain$isSorting() {
        return (Object) this instanceof InventoryScreen
                && InventoryLayoutManager.INSTANCE.isSorting();
    }
}
