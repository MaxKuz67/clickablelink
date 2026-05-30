package com.avilix.clickablelinks;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ClickableLinks.MODID)
public final class ClickableLinks {
    public static final String MODID = "clickablelinks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ClickableLinks() {
        LOGGER.info("ClickableLinks loaded");
    }
}
