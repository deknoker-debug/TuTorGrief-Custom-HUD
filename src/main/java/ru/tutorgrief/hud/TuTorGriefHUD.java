
package ru.tutorgrief.hud;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class TuTorVisuals implements ClientModInitializer {

    private static final int PURPLE = 0xFFB77AFF;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int GLASS = 0xC820192F;

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((draw, tickCounter) -> {
            renderWatermark(draw);
        });
    }

    private void renderWatermark(DrawContext draw) {
        MinecraftClient mc = MinecraftClient.getInstance();

        if (mc.player == null || mc.world == null) return;

        int width = mc.getWindow().getScaledWidth();

        int x = width / 2 - 105;
        int y = 12;

        // Dark Glass watermark
        draw.fill(x, y, x + 210, y + 48, GLASS);

        // Purple accent
        draw.fill(x, y, x + 3, y + 48, PURPLE);

        // Logo
        draw.fill(x + 10, y + 8, x + 42, y + 40, 0xFF39265F);
        draw.drawBorder(x + 10, y + 8, 32, 32, PURPLE);

        draw.drawTextWithShadow(
            mc.textRenderer, "TV",
            x + 17, y + 20, WHITE
        );

        // Name
        draw.drawTextWithShadow(
            mc.textRenderer, "TuTor Visuals",
            x + 50, y + 10, PURPLE
        );

        // FPS and ping
        int ping = 0;

        if (mc.getNetworkHandler() != null) {
            var entry = mc.getNetworkHandler()
                .getPlayerListEntry(mc.player.getUuid());

            if (entry != null) {
                ping = entry.getLatency();
            }
        }

        String info = "FPS: " + mc.getCurrentFps()
            + "   PING: " + ping;

        draw.drawTextWithShadow(
            mc.textRenderer, info,
            x + 50, y + 27, WHITE
        );

        // Version
        draw.fill(x + 166, y + 14, x + 201, y + 34, 0xFF39265F);

        draw.drawTextWithShadow(
            mc.textRenderer, "3.0",
            x + 174, y + 20, PURPLE
        );
    }
          }
                  
