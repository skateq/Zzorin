package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import pl.zzorin.Zzorin;
import net.minecraft.client.renderer.GameRenderer;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "displayItemActivation", at = @At("HEAD"), cancellable = true)
    private void zz_displayItemActivation(CallbackInfo ci) { if (!Config.on("h.totem")) ci.cancel(); }
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void zz_fov(net.minecraft.client.Camera camera, float tick, boolean useSetting, CallbackInfoReturnable<Double> cir) {
        if (useSetting) cir.setReturnValue(cir.getReturnValueD() / Zzorin.zoomFactor());
    }
}
