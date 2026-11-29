package net.walkingcarpet72.billikenmodneo;

import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.layers.ArrowLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;
import net.walkingcarpet72.billikenmodneo.component.ModDataComponents;
import net.walkingcarpet72.billikenmodneo.entity.client.BillikenModel;
import net.walkingcarpet72.billikenmodneo.entity.client.BillikenRenderer;
import net.walkingcarpet72.billikenmodneo.billiken_recipe.AllBillikenRecipes;
import net.walkingcarpet72.billikenmodneo.billiken_recipe.BillikenRecipe;
//import net.walkingcarpet72.billikenmodneo.entity.client.TomatoLayer;
//import net.walkingcarpet72.billikenmodneo.entity.client.TomatoProjectileRenderer;
import net.walkingcarpet72.billikenmodneo.entity.client.FrisbeeProjectileRenderer;
import net.walkingcarpet72.billikenmodneo.sounds.ModSounds;
import net.walkingcarpet72.billikenmodneo.util.ModUtils;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import net.walkingcarpet72.billikenmodneo.item.ModItems;
import net.walkingcarpet72.billikenmodneo.blocks.ModBlocks;
import net.walkingcarpet72.billikenmodneo.entity.ModEntities;
import net.walkingcarpet72.billikenmodneo.enchantment.ModEnchantmentEffects;


// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(BillikenMod.MOD_ID)
public class BillikenMod {
    // Define mod id in a common place for everything to reference
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "billikenmodneo";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();


    public BillikenMod(IEventBus modEventBus,  ModContainer modContainer) {


        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);



        // Register ourselves for server and other game events we are interested in
        NeoForge.EVENT_BUS.register(this);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModEntities.register(modEventBus);
        ModEnchantmentEffects.register(modEventBus);

        ModUtils.register(modEventBus);

        ModSounds.register(modEventBus);

        ModDataComponents.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.TUITION);
            event.accept(ModItems.FRISBEE);
        }

        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.TUITION_BLOCK);
            event.accept(ModBlocks.BILLIKEN_BLOCK);
        }
    }


    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = BillikenMod.MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {

        public static final ResourceKey<Registry<BillikenRecipe>> BILLIKEN_RECIPE_REGISTRY =
                ResourceKey.createRegistryKey(
                        ResourceLocation.fromNamespaceAndPath(BillikenMod.MOD_ID,"billiken_recipe")
                        );

        public static final ResourceKey<Registry<AllBillikenRecipes>> ALL_BILLIKEN_RECIPE_REGISTRY =
                ResourceKey.createRegistryKey(
                        ResourceLocation.fromNamespaceAndPath(BillikenMod.MOD_ID,"billiken_crafts")
                );

        @SubscribeEvent
        public static void addRegistries(DataPackRegistryEvent.NewRegistry event) {
            event.dataPackRegistry(
                    BILLIKEN_RECIPE_REGISTRY,
                    BillikenRecipe.BILLIKEN_RECIPE_CODEC,
                    BillikenRecipe.BILLIKEN_RECIPE_CODEC,
                    builder -> builder.maxId(256)

            );
            event.dataPackRegistry(
                    ALL_BILLIKEN_RECIPE_REGISTRY,
                    AllBillikenRecipes.ALL_BILLIKEN_RECIPES_CODEC,
                    AllBillikenRecipes.ALL_BILLIKEN_RECIPES_CODEC,
                    builder -> builder.maxId(256)
            );
        }

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            LOGGER.atInfo().log(BillikenModel.LAYER_LOCATION.toString());
            EntityRenderers.register(ModEntities.BILLIKEN.get(), BillikenRenderer::new);
            EntityRenderers.register(ModEntities.FRISBEE.get(), FrisbeeProjectileRenderer::new);
            //EntityRenderers.register(ModEntities.TOMATO.get(), TomatoProjectileRenderer::new);
        }
        /*
        @SubscribeEvent
        public static void addLayers(EntityRenderersEvent.AddLayers event) {
            for (PlayerSkin.Model skin : event.getSkins()) {
                if (event.getSkin(skin) instanceof PlayerRenderer playerRenderer) {
                    playerRenderer.addLayer(new TomatoLayer<>(playerRenderer));
                    LOGGER.atInfo().log("RenderCheck");
                    LOGGER.atInfo().log(playerRenderer.toString());
                }
            }
        }

         */
    }
}
