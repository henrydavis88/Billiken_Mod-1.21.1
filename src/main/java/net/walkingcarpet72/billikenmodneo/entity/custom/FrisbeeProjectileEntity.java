package net.walkingcarpet72.billikenmodneo.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.fml.common.Mod;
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
    public double start_X = 0.0;
    public double start_Y = 0.0;
    public double start_Z = 0.0;
    private double rot_X;
    private double rot_Y;
    private double rot_Z;
    private int counter = 0;
    private double base_change;
    private double grav;
    public double rotate_Y = 0;
    public double move_amount = 0.0;
    private double curve;

    protected static final EntityDataAccessor<Float> FRISBEE_CURVE_AMOUNT = SynchedEntityData.defineId(FrisbeeProjectileEntity.class, EntityDataSerializers.FLOAT);

    protected static final EntityDataAccessor<Float> Y_ROT_AMOUNT = SynchedEntityData.defineId(FrisbeeProjectileEntity.class, EntityDataSerializers.FLOAT);

    protected static final EntityDataAccessor<Float> X_START_AMOUNT = SynchedEntityData.defineId(FrisbeeProjectileEntity.class, EntityDataSerializers.FLOAT);

    protected static final EntityDataAccessor<Float> Z_START_AMOUNT = SynchedEntityData.defineId(FrisbeeProjectileEntity.class, EntityDataSerializers.FLOAT);




    public static final Logger LOGGER = LoggerFactory.getLogger(BillikenMod.MOD_ID);

    private BlockState lastState;

    public FrisbeeProjectileEntity(EntityType<? extends FrisbeeProjectileEntity> entityType, Level level) {
        super(entityType, level);
    }

    public FrisbeeProjectileEntity(LivingEntity shooter, Level level) {
        super(ModEntities.FRISBEE.get(), shooter, level, new ItemStack(ModItems.FRISBEE.get()), null);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(FRISBEE_CURVE_AMOUNT, 0.0F);
        builder.define(Y_ROT_AMOUNT, 0.0F);
        builder.define(X_START_AMOUNT, 0.0F);
        builder.define(Z_START_AMOUNT, 0.0F);
    }

    @Override
    protected SoundEvent getDefaultHitGroundSoundEvent() {
        return SoundEvents.HEAVY_CORE_HIT;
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

        if (entity instanceof Player player) {
            player.addItem(ModItems.FRISBEE.toStack());
        } else {
            entity.hurt(this.damageSources().thrown(this, this.getOwner()), 4);
        }


        if (!this.level().isClientSide) {
            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
        }
    }

    public void setCurve(double curve) {
        this.move_amount = curve;
        this.setFrisbeeCurveAmount((float) curve);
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
        this.setStart_Amount((float) this.start_X, (float) this.start_Z);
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
            this.setY_Rot_Amount((float) this.rot_Y);

        }

        this.setBaseDamage(0.0F);


    }

    @Override
    public void tick() {
        super.tick();
        boolean flag = this.isNoPhysics();
        Vec3 vec3 = this.getDeltaMovement();

        this.counter++;

        //LOGGER.info(String.valueOf(this.getXRot()));

        if(!isGrounded()) {
            // calculate how delta movement should change
            //double change =  ((double) (counter * counter) / 1000);
            if(this.counter % 3 == 0) {

                double new_x = vec3.x;
                double new_z = vec3.z;
                //LOGGER.info(String.valueOf("Delta_Before"));
                //LOGGER.info(String.valueOf("Move Amount: ") + String.valueOf(this.move_amount));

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


    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        this.lastState = this.level().getBlockState(result.getBlockPos());
        super.onHitBlock(result);
        Vec3 vec3 = result.getLocation().subtract(this.getX(), this.getY(), this.getZ());
        Vec3 pos = this.position();
        ItemStack newFrisbee = new ItemStack(ModItems.FRISBEE.asItem());
        ItemEntity frisbeeEntity = new ItemEntity(this.level(), pos.x, pos.y, pos.z, newFrisbee);
        frisbeeEntity.spawnAtLocation(newFrisbee);
        //LOGGER.info(String.valueOf(frisbeeEntity.getName()));
        //LOGGER.info(String.valueOf(frisbeeEntity.position()));
        this.kill();
    }

    protected void tickDespawn() {
        ++this.life;
        if (this.life >= 1200) {
            LOGGER.info("Tick Discarded");
            this.discard();
        }

    }

    protected void doKnockback(LivingEntity entity, DamageSource damageSource) {
        float var10000;
        label18: {
                Level var6 = this.level();
                if (var6 instanceof ServerLevel) {
                    ServerLevel serverlevel = (ServerLevel) var6;
                    break label18;
                }


            var10000 = 0.0F;
        }

        double d0 = (double) 2.0F;
        if (d0 > (double)0.0F) {
            double d1 = Math.max((double)0.0F, (double)1.0F - entity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
            Vec3 vec3 = this.getDeltaMovement().multiply((double)1.0F, (double)0.0F, (double)1.0F).normalize().scale(d0 * 0.6 * d1);
            if (vec3.lengthSqr() > (double)0.0F) {
                if (!(entity instanceof Player)) {
                    entity.push(vec3.x, 0.1, vec3.z);

                }
            }
        }

    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setFrisbeeCurveAmount(compound.getFloat("FrisbeeCurveAmount"));
        this.setY_Rot_Amount(compound.getFloat("YRotAmount"));
        this.setStart_Amount(compound.getFloat("XStart"), compound.getFloat("ZStart"));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putFloat("FrisbeeCurveAmount", this.getFrisbeeCurveAmount());
        compound.putFloat("YRotAmount", this.getY_Rot_Amount());
        compound.putFloat("XStart", this.getX_Start_Amount());
        compound.putFloat("ZStart", this.getZ_Start_Amount());
    }


    private void setFrisbeeCurveAmount(float coolDown) {
        this.entityData.set(FRISBEE_CURVE_AMOUNT, coolDown);
    }

    public float getFrisbeeCurveAmount() {
        return this.entityData.get(FRISBEE_CURVE_AMOUNT);
    }


    private void setY_Rot_Amount(float y_rot_amount) {
        this.entityData.set(Y_ROT_AMOUNT, y_rot_amount);
    }

    public float getY_Rot_Amount() {
        return this.entityData.get(Y_ROT_AMOUNT);
    }

    private void setStart_Amount(float start_X, float start_Z) {
        this.entityData.set(X_START_AMOUNT, start_X);
        this.entityData.set(Z_START_AMOUNT, start_Z);
    }

    public float getX_Start_Amount() {
        return this.entityData.get(X_START_AMOUNT);
    }

    public float getZ_Start_Amount() {
        return this.entityData.get(Z_START_AMOUNT);
    }

}
