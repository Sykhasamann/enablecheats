package io.github.sykhasamann.enablecheatsneoforged;

import io.github.sykhasamann.enablecheats.EnableCheats;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = "enablecheatsneoforged", dist = Dist.CLIENT)
public class enablecheatsneoforged {

    public enablecheatsneoforged() {
        NeoForge.EVENT_BUS.addListener(this::initGui);
    }

    private void initGui(ScreenEvent.Init.Post event) {
        EnableCheats.initGui(
                Minecraft.getInstance(),
                event.getScreen(),
                event.getListenersList(),
                event::addListener);
    }
}
