package net.walkingcarpet72.billikenmodneo.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.event.EventHooks;
import net.walkingcarpet72.billikenmodneo.BillikenMod;
import net.walkingcarpet72.billikenmodneo.entity.ModEntities;
import net.walkingcarpet72.billikenmodneo.item.ModItems;
import net.walkingcarpet72.billikenmodneo.item.custom.FrisbeeItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FrisbeeProjectileEntity extends AbstractArrow {
    private float rotation;
    public Vec2 groundedOffset;
    private int life;
    private double start_X;
    private double start_Y;
    private double start_Z;
    private double rot_X;
    private double rot_Y;
    private double rot_Z;
    private int counter = 0;
    private double base_change;
    private double grav;
    private double rotate_Y = 0;
    private double move_amount;
    private double curve;

    public static final Logger LOGGER = LoggerFactory.getLogger(BillikenMod.MOD_ID);

    private BlockState lastState;

    public FrisbeeProjectileEntity(EntityType<? extends FrisbeeProjectileEntity> entityType, Level level) {
        super(entityType, level);
    }

    public FrisbeeProjectileEntity(LivingEntity shooter, Level level) {
        super(ModEntities.FRISBEE.get(), shooter, level, new ItemStack(ModItems.FRISBEE.get()), null);
    }



    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ModItems.FRISBEE.get());
    }

    public float getRenderingRotation() {
        rotation+= 0.5;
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
        entity.hurt(this.damageSources().thrown(this, this.getOwner()), 4);

        if (!this.level().isClientSide) {
            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
        }
    }

    public void setCurve(double curve) {
        this.move_amount = curve;
        //LOGGER.info("Curve");
        //LOGGER.info(String.valueOf(this.move_amount));
    }

    @Override
    public Vec3 getMovementToShoot(double x, double y, double z, float velocity, float inaccuracy) {
        return (new Vec3(x, y, z)).normalize().add(this.random.triangle((double)0.0F, 0.0172275 * (double)inaccuracy), this.random.triangle((double)0.0F, 0.0172275 * (double)inaccuracy), this.random.triangle((double)0.0F, 0.0172275 * (double)inaccuracy)).scale((double)velocity);
    }

    @Override
    protected double getDefaultGravity() {
        return 0.00;
    }

    @Override
    public void shootFromRotation(Entity shooter, float x, float y, float z, float velocity, float inaccuracy) {
        float f = -Mth.sin(y * ((float)Math.PI / 180F)) * Mth.cos(x * ((float)Math.PI / 180F));
        float f1 = -Mth.sin((x + z) * ((float)Math.PI / 180F));
        float f2 = Mth.cos(y * ((float)Math.PI / 180F)) * Mth.cos(x * ((float)Math.PI / 180F));
        this.shoot((double)f, (double)f1, (double)f2, velocity, inaccuracy);
        Vec3 vec3 = shooter.getKnownMovement();
        this.setDeltaMovement(this.getDeltaMovement().add(vec3.x, shooter.onGround() ? (double)0.0F : vec3.y, vec3.z));
        Vec3 curMovement = this.getDeltaMovement();
        this.start_X = curMovement.x;
        this.start_Y = curMovement.y;
        this.start_Z = curMovement.z;
        //LOGGER.info(String.valueOf("X"));
        //LOGGER.info(String.valueOf(start_X));
        //LOGGER.info(String.valueOf("Y"));
        //LOGGER.info(String.valueOf(start_Y));
        //LOGGER.info(String.valueOf("Z"));
        //LOGGER.info(String.valueOf(start_Z));
        if (shooter instanceof Player player) {
            Vec3 rotation = player.getLookAngle();
            this.rot_X = rotation.x;
            this.rot_Y = rotation.y;
            this.rot_Z = rotation.z;
            //LOGGER.info(String.valueOf("Rotation X"));
            //LOGGER.info(String.valueOf(this.rot_X));
            //LOGGER.info(String.valueOf(this.rot_X * 180/ Math.PI));
            //LOGGER.info(String.valueOf("Rotation Y"));
            //LOGGER.info(String.valueOf(this.rot_Y));
            //LOGGER.info(String.valueOf(this.rot_Y * 180/ Math.PI));
            //LOGGER.info(String.valueOf("Rotation Z"));
            //LOGGER.info(String.valueOf(this.rot_Z));
            //LOGGER.info(String.valueOf(this.rot_Z * 180/ Math.PI));
            this.base_change = 0.998 - (this.rot_Y / Math.PI) * 0.998;
            //LOGGER.info(String.valueOf("Base Change"));
            //LOGGER.info(String.valueOf(this.base_change));
            if(this.base_change > 0.998) {
                this.base_change = 0.998;
            }
            //LOGGER.info(String.valueOf("Base Change"));
            //LOGGER.info(String.valueOf(this.base_change));
            this.grav = 0.02 * (1/this.base_change);
            if(this.grav < 0.02) {
                this.grav = 0.02;
            }
            //LOGGER.info(String.valueOf("Grav"));
            //LOGGER.info(String.valueOf(this.grav));
            this.rotate_Y = this.rot_Y;

        }
    }

    @Override
    public void tick() {
        super.tick();
        boolean flag = this.isNoPhysics();
        Vec3 vec3 = this.getDeltaMovement();

        this.counter++;

        if(!isGrounded()) {
            // calculate how delta movement should change
            //double change =  ((double) (counter * counter) / 1000);
            if(this.counter % 3 == 0) {

                double new_x = vec3.x;
                double new_z = vec3.z;
                //LOGGER.info(String.valueOf("Delta_Before"));

                if (this.move_amount != 0) {
                    double x_comp = vec3.x;
                    double z_comp = vec3.z;

                    //LOGGER.info("Initial X");
                    //LOGGER.info(String.valueOf(x_comp));

                    //LOGGER.info("Initial Z");
                    //LOGGER.info(String.valueOf(z_comp));

                    double x_z_angle = Math.atan(x_comp / z_comp);
                    //LOGGER.info("Angle");
                    //LOGGER.info(String.valueOf(x_z_angle));

                    double hyp = Math.sqrt(x_comp * x_comp + z_comp * z_comp);
                    //LOGGER.info("Hyp");
                    //LOGGER.info(String.valueOf(hyp));

                    //LOGGER.info("Move Amount");
                    //LOGGER.info(String.valueOf(this.move_amount));

                    double new_angle = x_z_angle + this.move_amount;

                    //LOGGER.info("New Angle");
                    //LOGGER.info(String.valueOf(new_angle));

                    new_x = Math.sin(new_angle) * hyp;

                    new_z = Math.cos(new_angle) * hyp;

                    if (vec3.x > 0) {
                        new_x = Math.abs(new_x);
                    } else {
                        new_x = -1 * Math.abs(new_x);
                    }

                    if (vec3.z > 0) {
                        new_z = Math.abs(new_z);
                    } else {
                        new_z = -1 * Math.abs(new_z);
                    }


                    if(Math.abs(new_angle) > Math.PI / 2) {
                        //LOGGER.info("Flip Z");
                        new_z *= -1;
                    }


                    if (new_angle * x_z_angle < 0) {
                        //LOGGER.info("Flip X");
                        new_x *= -1;
                    }


                    //LOGGER.info("New X");
                    //LOGGER.info(String.valueOf(new_x));

                    //LOGGER.info("New Z");
                    //LOGGER.info(String.valueOf(new_z));
                }


                new_x = new_x * (double) base_change;
                double new_y = vec3.y - (double) grav;
                new_z = new_z * (double) base_change;




                //LOGGER.info(String.valueOf("Change"));
                //LOGGER.info(String.valueOf(change));
            /*
            LOGGER.info(String.valueOf("X"));
            LOGGER.info(String.valueOf(new_x));
            LOGGER.info(String.valueOf("Y"));
            LOGGER.info(String.valueOf(new_y));
            LOGGER.info(String.valueOf("Z"));
            LOGGER.info(String.valueOf(new_z));


             */
                this.setDeltaMovement(new_x, new_y, new_z);

                //LOGGER.info("Changed Rotation");
                this.setYRot((float) this.rotate_Y * (float) (180/Math.PI));


                //LOGGER.info("Rotate Y");
                //LOGGER.info(String.valueOf(this.rotate_Y));
                //LOGGER.info(String.valueOf(this.getYRot()));
                //LOGGER.info(String.valueOf("Delta"));
                //LOGGER.info(String.valueOf(this.getDeltaMovement()));
            }



        }
        /*
        if (this.xRotO == 0.0F && this.yRotO == 0.0F) {
            double d0 = vec3.horizontalDistance();
            this.setYRot((float)(Mth.atan2(vec3.x, vec3.z) * (double)180.0F / (double)(float)Math.PI));
            this.setXRot((float)(Mth.atan2(vec3.y, d0) * (double)180.0F / (double)(float)Math.PI));
            this.yRotO = this.getYRot();
            this.xRotO = this.getXRot();
        } */

        BlockPos blockpos = this.blockPosition();
        BlockState blockstate = this.level().getBlockState(blockpos);
        if (!blockstate.isAir() && !flag) {
            VoxelShape voxelshape = blockstate.getCollisionShape(this.level(), blockpos);
            if (!voxelshape.isEmpty()) {
                Vec3 vec31 = this.position();

                for(AABB aabb : voxelshape.toAabbs()) {
                    if (aabb.move(blockpos).contains(vec31)) {
                        this.inGround = true;
                        break;
                    }
                }
            }
        }

        if (this.shakeTime > 0) {
            --this.shakeTime;
        }

        if (this.isInWaterOrRain() || blockstate.is(Blocks.POWDER_SNOW) || this.isInFluidType((fluidType, height) -> this.canFluidExtinguish(fluidType))) {
            this.clearFire();
        }

        if (this.inGround && !flag) {
            if (this.lastState != blockstate && this.shouldFall()) {
                this.startFalling();
            } else if (!this.level().isClientSide) {
                this.tickDespawn();
            }

            ++this.inGroundTime;
        } else {
            this.inGroundTime = 0;
            Vec3 vec32 = this.position();
            Vec3 vec33 = vec32.add(vec3);
            HitResult hitresult = this.level().clip(new ClipContext(vec32, vec33, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
            if (hitresult.getType() != HitResult.Type.MISS) {
                vec33 = hitresult.getLocation();
            }

            while(!this.isRemoved()) {
                EntityHitResult entityhitresult = this.findHitEntity(vec32, vec33);
                if (entityhitresult != null) {
                    hitresult = entityhitresult;
                }

                if (hitresult != null && hitresult.getType() == HitResult.Type.ENTITY) {
                    Entity entity = ((EntityHitResult)hitresult).getEntity();
                    Entity entity1 = this.getOwner();
                    if (entity instanceof Player && entity1 instanceof Player && !((Player)entity1).canHarmPlayer((Player)entity)) {
                        hitresult = null;
                        entityhitresult = null;
                    }
                }

                if (hitresult != null && hitresult.getType() != HitResult.Type.MISS && !flag) {
                    if (EventHooks.onProjectileImpact(this, hitresult)) {
                        break;
                    }

                    ProjectileDeflection projectiledeflection = this.hitTargetOrDeflectSelf(hitresult);
                    this.hasImpulse = true;
                    if (projectiledeflection != ProjectileDeflection.NONE) {
                        break;
                    }
                }

                if (entityhitresult == null || this.getPierceLevel() <= 0) {
                    break;
                }

                hitresult = null;
            }

            vec3 = this.getDeltaMovement();
            double d5 = vec3.x;
            double d6 = vec3.y;
            double d1 = vec3.z;
            if (this.isCritArrow()) {
                for(int i = 0; i < 4; ++i) {
                    this.level().addParticle(ParticleTypes.CRIT, this.getX() + d5 * (double)i / (double)4.0F, this.getY() + d6 * (double)i / (double)4.0F, this.getZ() + d1 * (double)i / (double)4.0F, -d5, -d6 + 0.2, -d1);
                }
            }

            double d7 = this.getX() + d5;
            double d2 = this.getY() + d6;
            double d3 = this.getZ() + d1;
            double d4 = vec3.horizontalDistance();
            if (flag) {
                this.setYRot((float)(Mth.atan2(-d5, -d1) * (double)180.0F / (double)(float)Math.PI));
            } else {
                this.setYRot((float)(Mth.atan2(d5, d1) * (double)180.0F / (double)(float)Math.PI));
            }

            this.setXRot((float)(Mth.atan2(d6, d4) * (double)180.0F / (double)(float)Math.PI));
            this.setXRot(lerpRotation(this.xRotO, this.getXRot()));
            this.setYRot(lerpRotation(this.yRotO, this.getYRot()));
            float f = 0.99F;
            if (this.isInWater()) {
                for(int j = 0; j < 4; ++j) {
                    float f1 = 0.25F;
                    this.level().addParticle(ParticleTypes.BUBBLE, d7 - d5 * (double)0.25F, d2 - d6 * (double)0.25F, d3 - d1 * (double)0.25F, d5, d6, d1);
                }

                f = this.getWaterInertia();
            }

            this.setDeltaMovement(vec3.scale((double)f));
            if (!flag) {
                this.applyGravity();
            }

            this.setPos(d7, d2, d3);
            this.checkInsideBlocks();
        }

    }

    private void startFalling() {
        this.inGround = false;
        Vec3 vec3 = this.getDeltaMovement();
        this.setDeltaMovement(vec3.multiply((double)(this.random.nextFloat() * 0.2F), (double)(this.random.nextFloat() * 0.2F), (double)(this.random.nextFloat() * 0.2F)));
        this.life = 0;
    }

    private boolean shouldFall() {
        return this.inGround && this.level().noCollision((new AABB(this.position(), this.position())).inflate(0.06));
    }

    protected void tickDespawn() {
        ++this.life;
        if (this.life >= 1200) {
            LOGGER.info("Tick Discarded");
            this.discard();
        }

    }


}
