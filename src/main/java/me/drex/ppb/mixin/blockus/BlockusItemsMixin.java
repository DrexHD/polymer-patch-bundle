package me.drex.ppb.mixin.blockus;

import com.brand.blockus.registry.content.BlockusItems;
import eu.pb4.polymer.core.api.entity.PolymerEntityUtils;
import me.drex.ppb.entity.PolyBaseEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockusItems.class)
public class BlockusItemsMixin {
    @Inject(method = "registerBoat(Ljava/lang/String;Lnet/minecraft/world/entity/EntityType;Z)Lnet/minecraft/world/item/Item;", at = @At("RETURN"))
    private static void polymerifyBoats(String name, EntityType<? extends AbstractBoat> type, boolean isBurnable, CallbackInfoReturnable<Item> cir) {
        PolymerEntityUtils.registerOverlay(type, object -> PolyBaseEntity.createBoat(name));
    }
}
