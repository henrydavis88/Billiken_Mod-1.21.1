package net.walkingcarpet72.billikenmodneo.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.walkingcarpet72.billikenmodneo.BillikenMod;
import net.walkingcarpet72.billikenmodneo.entity.custom.FrisbeeProjectileEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FrisbeeProjectileRenderer extends EntityRenderer<FrisbeeProjectileEntity> {
    private FrisbeeProjectileModel model;

    public static final Logger LOGGER = LoggerFactory.getLogger(BillikenMod.MOD_ID);

    public FrisbeeProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new FrisbeeProjectileModel(context.bakeLayer(FrisbeeProjectileModel.LAYER_LOCATION));
    }

    @Override
    public void render(FrisbeeProjectileEntity pEntity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        double start_x = pEntity.getX_Start_Amount();
        double start_z = pEntity.getZ_Start_Amount();
        double horizontal = Math.sqrt(start_x * start_x + start_z * start_z);
        double rot_x = 0;
        double rot_z = 0;
        if (start_x == 0) {
            rot_z = (start_z / horizontal) * pEntity.getY_Rot_Amount();
        } else if (start_z == 0) {
            rot_x = (start_x/ horizontal) * pEntity.getY_Rot_Amount();
        } else {
            rot_x = (start_x/ horizontal) * pEntity.getY_Rot_Amount();
            rot_z = (start_z / horizontal) * pEntity.getY_Rot_Amount();
        }

        LOGGER.info("Rot_X" + String.valueOf(start_x));
        LOGGER.info("Rot_Z" + String.valueOf(start_z));
        //poseStack.mulPose(Axis.YP.rotation((pEntity.getFrisbeeCurveAmount())));
        //poseStack.mulPose(Axis.XP.rotation((pEntity.getFrisbeeCurveAmount())));
        poseStack.mulPose(Axis.ZP.rotation(pEntity.getFrisbeeCurveAmount()* (float) (4)));
        poseStack.mulPose(Axis.XP.rotation((pEntity.getY_Rot_Amount())));
        //poseStack.mulPose(Axis.YP.rotation((float) rot_x * -1));
        LOGGER.info(String.valueOf(pEntity.getFrisbeeCurveAmount() * 4));

        VertexConsumer vertexConsumer = ItemRenderer.getFoilBufferDirect(
                buffer, this.model.renderType(this.getTextureLocation(pEntity)), false, false);
        this.model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        super.render(pEntity, entityYaw, partialTicks, poseStack, buffer, packedLight);

    }

    @Override
    public ResourceLocation getTextureLocation(FrisbeeProjectileEntity frisbeeProjectileEntity) {
        return ResourceLocation.fromNamespaceAndPath(BillikenMod.MOD_ID, "textures/entity/frisbee/frisbee.png");
    }


}
