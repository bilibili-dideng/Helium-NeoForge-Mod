package com.dideng.helium;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.ModContainer;

@Mod(HeliumMod.MODID)
public class HeliumMod {
    public static final String MODID = "helium";
    public static final Logger LOGGER = LogUtils.getLogger();
    public void heliumMod() {
        LOGGER.info("HELLO FROM HELIUM MOD!");
    }
    
    @SubscribeEvent
    public void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        LOGGER.info("Player logged in: {}", event.getEntity().getName());
        event.getEntity().sendSystemMessage(net.minecraft.network.chat.Component.translatable("helium.gamestart.message"));
    }
}
