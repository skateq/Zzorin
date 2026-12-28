package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import pl.zzorin.Zzorin;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.decoration.Painting;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;

@Mixin(EntityRenderDispatcher.class)
public class EntityCullMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void zz_cull(Entity e, net.minecraft.client.renderer.culling.Frustum f, double x, double y, double z,
                         CallbackInfoReturnable<Boolean> cir) {
        if (e instanceof Player) return;
        Config c = Config.get;
        double max = c.entityDistance;
        if (hidden(e, "e.monster", net.minecraft.world.entity.monster.Enemy.class)
                || hidden(e, "e.animal", net.minecraft.world.entity.animal.Animal.class)
                || hidden(e, "e.villager", net.minecraft.world.entity.npc.AbstractVillager.class)
                || hidden(e, "e.fish", net.minecraft.world.entity.animal.WaterAnimal.class)
                || hidden(e, "e.bat", net.minecraft.world.entity.ambient.Bat.class)
                || hidden(e, "e.minecart", net.minecraft.world.entity.vehicle.AbstractMinecart.class)
                || hidden(e, "e.boat", net.minecraft.world.entity.vehicle.Boat.class)
                || hidden(e, "e.arrow", net.minecraft.world.entity.projectile.Projectile.class)
                || hidden(e, "e.falling", net.minecraft.world.entity.item.FallingBlockEntity.class)
                || hidden(e, "e.tnt", net.minecraft.world.entity.item.PrimedTnt.class)
                || e.distanceToSqr(x, y, z) > max * max
                || (!c.armorStands && e instanceof ArmorStand) || (!c.itemFrames && e instanceof ItemFrame)
                || (!c.droppedItems && e instanceof ItemEntity) || (!c.paintings && e instanceof Painting)
                || (!c.xpOrbs && e instanceof ExperienceOrb))
            cir.setReturnValue(false);
    }

    @org.spongepowered.asm.mixin.Unique
    private static boolean hidden(Entity e, String key, Class<?> type) { return !Config.on(key) && type.isInstance(e); }
}
