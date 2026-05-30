package com.avilix.clickablelinks.client;

import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ConfirmLinkOpener {
    private ConfirmLinkOpener() {
    }

    public static void show(String url, Screen previousScreen) {
        Minecraft minecraft = Minecraft.getInstance();

        ConfirmScreen screen = new ConfirmScreen(
                confirmed -> {
                    if (confirmed) {
                        Util.getPlatform().openUri(url);
                    }
                    minecraft.setScreen(previousScreen);
                },
                Component.translatable("screen.clickablelinks.confirm.title"),
                Component.translatable("screen.clickablelinks.confirm.warning"),
                Component.translatable("screen.clickablelinks.confirm.open"),
                Component.translatable("screen.clickablelinks.confirm.cancel")
        );

        minecraft.setScreen(screen);
    }
}
