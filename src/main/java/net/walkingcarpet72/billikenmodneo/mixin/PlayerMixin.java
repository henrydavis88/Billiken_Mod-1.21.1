package net.walkingcarpet72.billikenmodneo.mixin;

import net.minecraft.client.player.Input;
import net.minecraft.world.phys.Vec2;
import net.walkingcarpet72.billikenmodneo.BillikenMod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Input.class)
public abstract class PlayerMixin {
    /*
    @Inject(method = "getMoveVector",
        at = @At("TAIL"),
        cancellable = true)
    private void noMovement(CallbackInfoReturnable<Vec2> vector) {
        vector.setReturnValue(new Vec2(0.0F, 0.0F));
    }

     */

    @Overwrite
    public Vec2 getMoveVector() {
        return new Vec2(0.0F, 0.0F);
    }


}
