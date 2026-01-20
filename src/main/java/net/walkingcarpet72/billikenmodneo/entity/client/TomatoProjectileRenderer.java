package net.walkingcarpet72.billikenmodneo.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.logging.LogUtils;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.walkingcarpet72.billikenmodneo.BillikenMod;
//import net.walkingcarpet72.billikenmodneo.entity.custom.TomatoProjectileEntity;
import org.slf4j.Logger;
/*
public class TomatoProjectileRenderer<T extends TomatoProjectileEntity> extends EntityRenderer<T> {



    private TomatoModel model;

    public TomatoProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new TomatoModel(context.bakeLayer(TomatoModel.LAYER_LOCATION));

    }

    @Override
    public void render(T pEntity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        if(!pEntity.isGrounded()) {
            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, pEntity.yRotO, pEntity.getYRot())));
            poseStack.mulPose(Axis.XP.rotationDegrees(pEntity.getRenderingRotation() * 5f));
        } /*else {
            poseStack.mulPose(Axis.YP.rotationDegrees((float) pEntity.groundedOffset.y));
            poseStack.mulPose(Axis.XP.rotationDegrees((float) pEntity.groundedOffset.x));
            poseStack.translate(0, -1.0f, 0);
        }

        VertexConsumer vertexConsumer = ItemRenderer.getFoilBufferDirect(
                buffer, this.model.renderType(this.getTextureLocation(pEntity)), false, false);
        this.model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        super.render(pEntity, entityYaw, partialTicks, poseStack, buffer, packedLight);

    }

    @Override
    public ResourceLocation getTextureLocation(T t) {

        return ResourceLocation.fromNamespaceAndPath(BillikenMod.MOD_ID, "textures/entity/tomato/tomato.png");
    }
}
*/
