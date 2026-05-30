package com.avilix.clickablelinks.client;

import com.avilix.clickablelinks.ClickableLinks;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientChatReceivedEvent;

@EventBusSubscriber(modid = ClickableLinks.MODID, value = Dist.CLIENT)
public final class ClientChatHandler {
    private ClientChatHandler() {
    }

    @SubscribeEvent
    public static void onClientChatReceived(ClientChatReceivedEvent event) {
        event.setMessage(Linkifier.linkify(event.getMessage()));
    }
}
