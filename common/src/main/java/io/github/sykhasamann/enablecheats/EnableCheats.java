package io.github.sykhasamann.enablecheats;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.storage.PrimaryLevelData;

import java.util.function.Consumer;

public final class EnableCheats {

    private EnableCheats() {
    }

    private static Component label(boolean enabled) {
        return Component.translatable(enabled
                ? "gui.enablecheats.disable"
                : "gui.enablecheats.enable");
    }

    public static void initGui(
            Minecraft mc,
            Screen screen,
            Iterable<?> listeners,
            Consumer<Button> addButton) {

        IntegratedServer server = mc.getSingleplayerServer();

        if (!(screen instanceof PauseScreen)
                || server == null
                || server.isPublished()
                || mc.player == null
                || !(server.getWorldData() instanceof PrimaryLevelData data)) {
            return;
        }

        Button lastButton = null;

        for (var listener : listeners) {
            if (listener instanceof Button button) {
                if (lastButton == null || button.getY() > lastButton.getY()) {
                    lastButton = button;
                }
            }
        }

        if (lastButton == null)
            return;

        int y = lastButton.getY();

        if (y + 24 + lastButton.getHeight() > screen.height)
            return;

        lastButton.setY(y + 24);

        addButton.accept(Button.builder(label(data.isAllowCommands()), button -> {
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
                            ? "message.enablecheats.enabled"
                            : "message.enablecheats.disabled")
                            .withStyle(enabled
                                    ? ChatFormatting.GREEN
                                    : ChatFormatting.RED));
                }

                mc.execute(() -> {
                    button.setMessage(label(enabled));
                    button.active = true;
                });
            });
        }).bounds(screen.width / 2 - 100, y, 200, 20).build());
    }
}
