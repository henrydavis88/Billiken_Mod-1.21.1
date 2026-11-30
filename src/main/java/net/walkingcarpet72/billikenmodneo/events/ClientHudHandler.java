package net.walkingcarpet72.billikenmodneo.events;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.walkingcarpet72.billikenmodneo.BillikenMod;
import net.walkingcarpet72.billikenmodneo.component.ModDataComponents;
import net.walkingcarpet72.billikenmodneo.item.custom.FrisbeeItem;

import static net.walkingcarpet72.billikenmodneo.BillikenMod.LOGGER;

@EventBusSubscriber(modid = BillikenMod.MOD_ID, value = Dist.CLIENT)
public class ClientHudHandler {

    @SubscribeEvent
    public static void onRegisterGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(
                ResourceLocation.fromNamespaceAndPath(BillikenMod.MOD_ID, "frisbee_hud"), ((guiGraphics, deltaTracker) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    if (minecraft.player == null || minecraft.options.hideGui) {
                        return;
                    }
                    if (minecraft.player.getMainHandItem().getItem() instanceof FrisbeeItem) {
                        double curve = minecraft.player.getMainHandItem().get(ModDataComponents.CURVE);
                        String text = "Curve: " + String.format("%.3f", curve);
                        //LOGGER.info(text);

                        guiGraphics.drawString(minecraft.font, text, 10, 10, 0xFFFFFF);

                        int power = minecraft.player.getMainHandItem().get(ModDataComponents.POWER);
                        //LOGGER.info(String.valueOf(power));
                        String text2 = "Power: " + String.valueOf(power);

                        guiGraphics.drawString(minecraft.font, text2, 10, 20, 0xFFFFFF);
                    }
                }));
    }
}
