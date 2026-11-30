// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package net.naari3.offershud.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.At;

import net.naari3.offershud.OffersHUD;
import net.minecraft.client.player.LocalPlayer;

@Mixin(LocalPlayer.class)
abstract class CloseScreen {
    @Inject(at = @At("HEAD"), method = "closeContainer")
    public void closeContainer(CallbackInfo ci) {
        OffersHUD.setOpenWindow(false);
    }
}
