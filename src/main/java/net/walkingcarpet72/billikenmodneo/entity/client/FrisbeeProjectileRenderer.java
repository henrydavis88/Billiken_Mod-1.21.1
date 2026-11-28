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
import net.walkingcarpet72.billikenmodneo.BillikenMod;
import net.walkingcarpet72.billikenmodneo.entity.custom.FrisbeeProjectileEntity;

public class FrisbeeProjectileRenderer extends EntityRenderer<FrisbeeProjectileEntity> {
    private FrisbeeProjectileModel model;

    public FrisbeeProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new FrisbeeProjectileModel(context.bakeLayer(FrisbeeProjectileModel.LAYER_LOCATION));
    }

    @Override
    public void render(FrisbeeProjectileEntity pEntity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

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
