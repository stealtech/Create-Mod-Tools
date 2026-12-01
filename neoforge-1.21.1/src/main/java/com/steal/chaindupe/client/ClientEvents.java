package com.steal.chaindupe.client;

import com.steal.chaindupe.ChainDupeMod;
import net.createmod.catnip.platform.CatnipServices;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

@EventBusSubscriber(modid = ChainDupeMod.MOD_ID, value = Dist.CLIENT)
public final class ClientEvents {
    private ClientEvents() {}

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        ModKeys.ALL.forEach(event::register);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        ModKeys.handlePresses(CatnipServices.NETWORK::sendToServer);
    }
}
