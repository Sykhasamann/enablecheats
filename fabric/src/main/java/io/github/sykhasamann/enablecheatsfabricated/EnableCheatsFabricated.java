package io.github.sykhasamann.enablecheatsfabricated;

import io.github.sykhasamann.enablecheats.EnableCheats;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;

public class EnableCheatsFabricated implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((mc, screen, width, height) -> EnableCheats.initGui(
                mc,
                screen,
                Screens.getWidgets(screen),
                button -> Screens.getWidgets(screen).add(button)));
    }
}
