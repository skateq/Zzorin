package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import pl.zzorin.Zzorin;
import net.minecraft.client.renderer.FogRenderer;

@Mixin(FogRenderer.class)
public class FogMixin {
    @Inject(method = "setupFog", at = @At("TAIL"))
    private static void zz_fog(CallbackInfo ci) {
        var cam = net.minecraft.client.Minecraft.getInstance().gameRenderer.getMainCamera();
        if (!Config.get.fog && cam.getFluidInCamera() == net.minecraft.world.level.material.FogType.NONE) {
            com.mojang.blaze3d.systems.RenderSystem.setShaderFogStart(100000f);
            com.mojang.blaze3d.systems.RenderSystem.setShaderFogEnd(100001f);
        }
    }
}
