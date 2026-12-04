package net.walkingcarpet72.billikenmodneo.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.Input;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.phys.Vec2;
import net.walkingcarpet72.billikenmodneo.BillikenMod;
import net.walkingcarpet72.billikenmodneo.item.custom.FrisbeeItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import static net.walkingcarpet72.billikenmodneo.BillikenMod.LOGGER;

@Mixin(KeyboardInput.class)
public abstract class PlayerMixin {
    public final Logger LOGGER = LoggerFactory.getLogger(BillikenMod.MOD_ID);


    @Inject(method = "tick",
        at = @At("TAIL"),
        cancellable = true)
    private void noMovement(boolean isSneaking, float sneakingSpeedMultiplier, CallbackInfo ci) {
        Minecraft minecraft = Minecraft.getInstance();
        if(minecraft.player.getMainHandItem().getItem() instanceof FrisbeeItem) {
            minecraft.player.input.forwardImpulse = 0.0F;
            minecraft.player.input.leftImpulse = 0.0F;
            minecraft.player.input.jumping = false;
            //LOGGER.info("Holding Frisbee");
        } else {
            //LOGGER.info("Not Holding Frisbee");
        }
    }


/*
    @Overwrite
    public Vec2 getMoveVector() {
        Minecraft minecraft = Minecraft.getInstance();
        Vec2 vec2 = new Vec2(minecraft.player.input.leftImpulse, minecraft.player.input.forwardImpulse);
        if(minecraft.player.getMainHandItem().getItem() instanceof FrisbeeItem) {
            vec2 = new Vec2(0.0F, 0.0F);
        }
        LOGGER.info(String.valueOf("Vec2"));
        LOGGER.info(String.valueOf(vec2));
        return vec2;
    }

 */


}
