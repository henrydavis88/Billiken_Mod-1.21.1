package net.walkingcarpet72.billikenmodneo.entity.client;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.logging.LogUtils;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.walkingcarpet72.billikenmodneo.BillikenMod;
import net.walkingcarpet72.billikenmodneo.entity.custom.BillikenEntity;
import org.slf4j.Logger;

public class BillikenRenderer extends MobRenderer<BillikenEntity, BillikenModel<BillikenEntity>> {
    public static final Logger LOGGER = LogUtils.getLogger();


    public BillikenRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new BillikenModel<>(pContext.bakeLayer(BillikenModel.LAYER_LOCATION)),0.85f);
        LOGGER.atInfo().log(BillikenModel.LAYER_LOCATION.toString());
    }


    @Override
    public ResourceLocation getTextureLocation(BillikenEntity entity) {
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(BillikenMod.MOD_ID, "textures/entity/billiken/billiken.png");
        BillikenMod.LOGGER.atInfo().log(location.toDebugFileName());
        return ResourceLocation.fromNamespaceAndPath(BillikenMod.MOD_ID, "textures/entity/billiken/billiken_mob.png");
    }

    @Override
    public void render(BillikenEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}
