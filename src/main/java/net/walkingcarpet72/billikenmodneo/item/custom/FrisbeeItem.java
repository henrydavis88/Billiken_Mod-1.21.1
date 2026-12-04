package net.walkingcarpet72.billikenmodneo.item.custom;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.LodestoneTracker;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.event.EventHooks;
import net.walkingcarpet72.billikenmodneo.BillikenMod;
import net.walkingcarpet72.billikenmodneo.component.ModDataComponents;
import net.walkingcarpet72.billikenmodneo.entity.custom.FrisbeeProjectileEntity;
//import net.walkingcarpet72.billikenmodneo.gui.FrisbeeScreen;
import org.jline.keymap.KeyMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Properties;

public class FrisbeeItem extends Item {

    private int power = 0;

    public FrisbeeItem(Properties properties) {
        super(properties);
    }
    public static final Logger LOGGER = LoggerFactory.getLogger(BillikenMod.MOD_ID);

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 40;
    }

    public static float getPowerForTime(int charge) {
        float f = (float)charge / 20.0F;
        f = (f * f + f * 2.0F) / 3.0F;
        if (f > 1.0F) {
            f = 1.0F;
        }
        //LOGGER.info(String.valueOf(f));
        return f;
    }



    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        player.startUsingItem(hand);
        return InteractionResultHolder.consume(itemstack);
    }




    public void releaseUsing(ItemStack stack, Level pLevel, LivingEntity entityLiving, int timeLeft) {
        if(entityLiving instanceof Player pPlayer) {
            int i = this.getUseDuration(stack, entityLiving) - timeLeft;
            float chargeTime = getPowerForTime(i);
            pLevel.playSound(null, pPlayer.getX(), pPlayer.getY(), pPlayer.getZ(),
                    SoundEvents.SNOWBALL_THROW, SoundSource.NEUTRAL, 0.5F, 0.4F / (pLevel.getRandom().nextFloat() * 0.4F + 0.8F));
            if (!pLevel.isClientSide) {
                FrisbeeProjectileEntity frisbeeEntity = new FrisbeeProjectileEntity(pPlayer, pLevel);
                frisbeeEntity.shootFromRotation(pPlayer, pPlayer.getXRot(), pPlayer.getYRot(), 0.0F, 1.5F * chargeTime, 0F);
                frisbeeEntity.setCurve(stack.get(ModDataComponents.CURVE));
                frisbeeEntity.setXRot(stack.get(ModDataComponents.CURVE).floatValue());
                pLevel.addFreshEntity(frisbeeEntity);
                stack.set(ModDataComponents.POWER, 0);

            }
            stack.consume(1, entityLiving);
        }

    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int itemSlot, boolean isSelected) {
        if (level instanceof ServerLevel serverlevel) {
            if(entity instanceof  Player pPlayer) {
                if(isSelected) {
                    //Minecraft.getInstance().setScreen(new FrisbeeScreen());
                    //Override movement
                    pPlayer.setDeltaMovement(0, pPlayer.getY(), 0);

                    //add new functionality to movement keys
                    if(Minecraft.getInstance().player.input.up) {
                        if(stack.get(ModDataComponents.CURVE) < 0.2) {
                            stack.set(ModDataComponents.CURVE, stack.get(ModDataComponents.CURVE) + 0.01);
                        }
                    } else if (Minecraft.getInstance().player.input.down) {
                        if(stack.get(ModDataComponents.CURVE) > -0.2) {
                            stack.set(ModDataComponents.CURVE, stack.get(ModDataComponents.CURVE) - 0.01);
                        }
                    }

                } else {
                    stack.set(ModDataComponents.CURVE, 0.0);
                    stack.set(ModDataComponents.POWER, 0);
                    stack.set(ModDataComponents.Y_ANGLE, 0.0);
                }
            }
        }


    }

    @Override
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack stack, int remainingUseDuration) {
        if(stack.get(ModDataComponents.POWER) <= 40) {
            stack.set(ModDataComponents.POWER, stack.get(ModDataComponents.POWER) + 1);
            //LOGGER.info(String.valueOf(ModDataComponents.POWER));
        } else {
            stack.set(ModDataComponents.POWER, 0);
        }
    }

}
