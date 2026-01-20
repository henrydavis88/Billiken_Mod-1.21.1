package net.walkingcarpet72.billikenmodneo.entity.custom;

import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec2;
import net.walkingcarpet72.billikenmodneo.entity.ModEntities;
import net.walkingcarpet72.billikenmodneo.item.ModItems;
import net.walkingcarpet72.billikenmodneo.sounds.ModSounds;

import javax.annotation.Nullable;
/*
public class TomatoProjectileEntity  extends AbstractArrow {
    private float rotation;
    public Vec2 groundedOffset;
    private double baseDamage;

    private static final double ARROW_BASE_DAMAGE = (double)2.0F;


    private SoundEvent soundEvent = ModSounds.TOMATO.get();


    public TomatoProjectileEntity(EntityType<? extends AbstractArrow> entityType, Level level) {
        super(entityType, level);
    }


    public TomatoProjectileEntity(LivingEntity shooter, Level level) {
        super(ModEntities.TOMATO.get(), shooter, level, new ItemStack(ModItems.TOMATO.get()), null);
        this.soundEvent = SoundEvents.SNOW_HIT;
    }

    public TomatoProjectileEntity(Level level, double x, double y, double z, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(EntityType.ARROW, x, y, z, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ModItems.TOMATO.get());
    }

    public float getRenderingRotation() {
        rotation += 0.5f;
        if(rotation >= 360) {
            rotation = 0;
        }
        return rotation;
    }



    public boolean isGrounded() {
        return inGround;
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        Entity entity = result.getEntity();
        entity.hurt(this.damageSources().thrown(this, this.getOwner()), 1);

        if(!this.level().isClientSide()) {
            this.level().broadcastEntityEvent(this, (byte) 3);
            this.discard();
        }

        this.setDeltaMovement(this.getDeltaMovement().multiply(-0.01, -0.1, -0.01));
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);

        if(result.getDirection() == Direction.SOUTH) {
            groundedOffset = new Vec2(215f, 180f);
            this.setPos(this.getX(), this.getY(), this.getZ() + 0.5);
        }


        if(result.getDirection() == Direction.NORTH) {
            groundedOffset = new Vec2(215f, 0f);
            this.setPos(this.getX(), this.getY(), this.getZ() - 0.5);
        }

        if(result.getDirection() == Direction.EAST) {
            groundedOffset = new Vec2(215f, -90f);
            this.setPos(this.getX() + 0.5, this.getY(), this.getZ());
        }

        if(result.getDirection() == Direction.WEST) {
            groundedOffset = new Vec2(215f, 90f);
            this.setPos(this.getX() - 0.5, this.getY(), this.getZ());
        }

        if(result.getDirection() == Direction.UP) {
            groundedOffset = new Vec2(115f, 180f);
        }
        if(result.getDirection() == Direction.DOWN) {
            groundedOffset = new Vec2(285f, 180f);
            this.setPos(this.getX(), this.getY() - 0.5, this.getZ());
        }
    }

    @Override
    protected SoundEvent getDefaultHitGroundSoundEvent() {
        //return ModSounds.TOMATO.get();
        return SoundEvents.SNOW_HIT;
    }


    @Override
    public void setSoundEvent(SoundEvent soundEvent) {
        this.soundEvent = soundEvent;
    }

    @Override
    protected double getDefaultGravity() {
        return 0.10;
    }

    @Override
    public void setBaseDamage(double baseDamage) {
        this.baseDamage = baseDamage;
    }


}

 */
