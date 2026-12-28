package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import pl.zzorin.Zzorin;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.world.level.block.entity.BlockEntity;

@Mixin(BlockEntityRenderDispatcher.class)
public class BlockEntityMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void zz_cull(BlockEntity be, float tick, com.mojang.blaze3d.vertex.PoseStack pose,
                         net.minecraft.client.renderer.MultiBufferSource buffers, CallbackInfo ci) {
        if (!Config.on("b.chest") && be instanceof net.minecraft.world.level.block.entity.ChestBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.ender") && be instanceof net.minecraft.world.level.block.entity.EnderChestBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.shulker") && be instanceof net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.sign") && be instanceof net.minecraft.world.level.block.entity.SignBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.banner") && be instanceof net.minecraft.world.level.block.entity.BannerBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.bed") && be instanceof net.minecraft.world.level.block.entity.BedBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.skull") && be instanceof net.minecraft.world.level.block.entity.SkullBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.beacon") && be instanceof net.minecraft.world.level.block.entity.BeaconBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.enchant") && be instanceof net.minecraft.world.level.block.entity.EnchantingTableBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.campfire") && be instanceof net.minecraft.world.level.block.entity.CampfireBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.bell") && be instanceof net.minecraft.world.level.block.entity.BellBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.conduit") && be instanceof net.minecraft.world.level.block.entity.ConduitBlockEntity) { ci.cancel(); return; }
        if (!Config.on("b.pot") && be instanceof net.minecraft.world.level.block.entity.DecoratedPotBlockEntity) { ci.cancel(); return; }
        var cam = net.minecraft.client.Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
        double max = Config.get.blockEntityDistance;
        if (be.getBlockPos().getCenter().distanceToSqr(cam) > max * max) ci.cancel();
    }
}
