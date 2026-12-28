package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import pl.zzorin.Zzorin;
import net.minecraft.client.renderer.LevelRenderer;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    @Inject(method = "renderSnowAndRain", at = @At("HEAD"), cancellable = true)
    private void zz_renderSnowAndRain(CallbackInfo ci) { if (!Config.get.weather) ci.cancel(); }
    @Inject(method = "tickRain", at = @At("HEAD"), cancellable = true)
    private void zz_tickRain(CallbackInfo ci) { if (!Config.get.weather) ci.cancel(); }
}
