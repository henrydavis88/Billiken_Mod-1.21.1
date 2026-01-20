package net.walkingcarpet72.billikenmodneo.entity.client;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.StuckInBodyLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.walkingcarpet72.billikenmodneo.BillikenMod;
//import net.walkingcarpet72.billikenmodneo.entity.custom.TomatoProjectileEntity;
/*
@OnlyIn(Dist.CLIENT)
public class TomatoLayer<T extends LivingEntity, M extends PlayerModel<T>> extends StuckInBodyLayer<T ,M> {
    public static final ResourceLocation TOMATO_LAYER_LOCATION = ResourceLocation.fromNamespaceAndPath(BillikenMod.MOD_ID, "textures/entity/tomato/tomato.png");

    public TomatoLayer(LivingEntityRenderer<T, M> renderer) {
        super(renderer);
    }


    @Override
    protected int numStuck(T entity) {
        return 2;
    }


    @Override
    protected void renderStuckItem(
            PoseStack poseStack, MultiBufferSource buffer, int packedLight, Entity entity, float x, float y, float z, float partialTick
    ) {
        BillikenMod.LOGGER.atInfo().log("Getting Tomato Texture");
        float f = Mth.sqrt(x * x + z * z);
        TomatoProjectileEntity tomato = new TomatoProjectileEntity(entity.level(), entity.getX(), entity.getY(), entity.getZ(), ItemStack.EMPTY, null);
        tomato.setYRot((float)(Math.atan2((double)x, (double)z) * 180.0F / (float)Math.PI));
        tomato.setXRot((float)(Math.atan2((double)y, (double)f) * 180.0F / (float)Math.PI));
        tomato.yRotO = tomato.getYRot();
        tomato.xRotO = tomato.getXRot();
        BillikenMod.LOGGER.atInfo().log("Getting Tomato Texture2");

        //VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(TOMATO_LAYER_LOCATION));
        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entitySolid(TOMATO_LAYER_LOCATION));

        for(int i = 0; i < 4; ++i) {
            poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
            PoseStack.Pose posestack$pose = poseStack.last();
            vertex(vertexConsumer, posestack$pose, -4.5F, -1, 0.0F, 0.0F, packedLight);
            vertex(vertexConsumer, posestack$pose, 4.5F, -1, 0.125F, 0.0F, packedLight);
            vertex(vertexConsumer, posestack$pose, 4.5F, 1, 0.125F, 0.0625F, packedLight);
            vertex(vertexConsumer, posestack$pose, -4.5F, 1, 0.0F, 0.0625F, packedLight);
        }
        BillikenMod.LOGGER.atInfo().log(vertexConsumer.toString());

    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, int y, float u, float v, int packedLight) {
        consumer.addVertex(pose, x, (float)y, 0.0F).setColor(-1).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY).setLight(packedLight).setNormal(pose, 0.0F, 1.0F, 0.0F);
    }

}

 */

