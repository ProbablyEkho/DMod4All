package dev.dmod4all;

import dev.dmod4all.block.BlockRegistry;
import dev.dmod4all.block.entity.BlockEntityRegistry;
import dev.dmod4all.item.ItemRegistry;
import dev.dmod4all.sound.SoundRegistry;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.entity.player.BonemealEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(DMod4All.MODID)
public class DMod4All {
    public static final String MODID = "dmod4all";
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public DMod4All(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (DMod4All) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        BlockRegistry.register(modEventBus);
        ItemRegistry.register(modEventBus);
        SoundRegistry.register(modEventBus);
        BlockEntityRegistry.register(modEventBus);

        FlowerMixingManager.load();

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    @SubscribeEvent
    public void noTallGrass(BonemealEvent event) {
        if(event.getState().is(Blocks.SHORT_GRASS)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void addReloadListener(AddReloadListenerEvent event) {
        FlowerMixingManager.load();
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(BlockRegistry.RED_FLOWER);
            event.accept(BlockRegistry.ORANGE_FLOWER);
            event.accept(BlockRegistry.YELLOW_FLOWER);
            event.accept(BlockRegistry.LIME_FLOWER);
            event.accept(BlockRegistry.GREEN_FLOWER);
            event.accept(BlockRegistry.MINT_FLOWER);
            event.accept(BlockRegistry.AQUA_FLOWER);
            event.accept(BlockRegistry.BLUE_FLOWER);
            event.accept(BlockRegistry.INDIGO_FLOWER);
            event.accept(BlockRegistry.VIOLET_FLOWER);
            event.accept(BlockRegistry.PURPLE_FLOWER);
            event.accept(BlockRegistry.MAGENTA_FLOWER);
            event.accept(BlockRegistry.PINK_FLOWER);
            event.accept(BlockRegistry.WHITE_FLOWER);
            event.accept(BlockRegistry.GRAY_FLOWER);
            event.accept(BlockRegistry.BLACK_FLOWER);
        }
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(BlockRegistry.REVENITE_FACE);
            event.accept(BlockRegistry.SANGUINITE_FACE);
            event.accept(BlockRegistry.TIM);
            event.accept(BlockRegistry.BASKET);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
