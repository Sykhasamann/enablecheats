package io.github.sykhasamann.enablecheatsneoforged;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.storage.PrimaryLevelData;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = "enablecheatsneoforged", dist = Dist.CLIENT)
public class enablecheatsneoforged {
    public enablecheatsneoforged() {
        NeoForge.EVENT_BUS.addListener(this::initGui);
    }

    private static Component label(boolean enabled) {
        return Component
                .translatable(enabled ? "gui.enablecheatsneoforged.disable" : "gui.enablecheatsneoforged.enable");
    }

    private void initGui(ScreenEvent.Init.Post event) {
        Minecraft mc = Minecraft.getInstance();
        IntegratedServer server = mc.getSingleplayerServer();
        if (!(event.getScreen() instanceof PauseScreen) || server == null
                || server.isPublished() || mc.player == null
                || !(server.getWorldData() instanceof PrimaryLevelData data)) {
            return;
        }

        // Find the lowest existing button rather than relying on legacy IDs.
        int bottom = -1;
        for (var listener : event.getListenersList()) {
            if (listener instanceof Button button) {
                bottom = Math.max(bottom, button.getY() + button.getHeight());
            }
        }
        if (bottom < 0)
            return;
        int width = event.getScreen().width;
        int height = event.getScreen().height;
        int y = bottom + 4;
        if (y + 20 > height)
            return;
        event.addListener(Button.builder(label(data.isAllowCommands()), button -> {
            if (mc.getSingleplayerServer() != server || server.isPublished())
                return;
            button.active = false;
            server.execute(() -> {
                if (server.isPublished()) {
                    mc.execute(() -> button.active = true);
                    return;
                }
                boolean enabled = !data.isAllowCommands();
                data.setAllowCommands(enabled);
                for (var player : server.getPlayerList().getPlayers()) {
                    server.getPlayerList().sendPlayerPermissionLevel(player);
                    server.getCommands().sendCommands(player);
                    player.sendSystemMessage(Component.translatable(enabled
                            ? "message.enablecheatsneoforged.enabled"
                            : "message.enablecheatsneoforged.disabled")
                            .withStyle(enabled ? ChatFormatting.GREEN : ChatFormatting.RED));
                }
                mc.execute(() -> {
                    button.setMessage(label(enabled));
                    button.active = true;
                });
            });
        }).bounds(width / 2 - 100, y, 200, 20).build());
    }
}