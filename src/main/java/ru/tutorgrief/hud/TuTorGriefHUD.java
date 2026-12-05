package ru.tutorgrief.hud;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class TuTorGriefHUD implements ClientModInitializer {

    private static final int BACKGROUND = 0xC8142233;
    private static final int BLUE = 0xFF65D8FF;
    private static final int WHITE = 0xFFFFFFFF;

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((draw, tickCounter) -> {
            renderHud(draw);
        });
    }

    private void renderHud(DrawContext draw) {
        MinecraftClient mc = MinecraftClient.getInstance();

        if (mc.player == null || mc.world == null) {
            return;
        }

        int width = mc.getWindow().getScaledWidth();

        // Main watermark
        draw.fill(8, 8, 195, 65, BACKGROUND);
        draw.fill(8, 8, 11, 65, BLUE);

        draw.drawTextWithShadow(
            mc.textRenderer,
            "TG  TuTorGrief",
            18, 14, BLUE
        );

        // FPS
        draw.drawTextWithShadow(
            mc.textRenderer,
            "FPS: " + mc.getCurrentFps(),
            18, 31, WHITE
        );

        // Ping
        int ping = 0;

        if (mc.getNetworkHandler() != null) {
            var entry = mc.getNetworkHandler()
                .getPlayerListEntry(mc.player.getUuid());

            if (entry != null) {
                ping = entry.getLatency();
            }
        }

        draw.drawTextWithShadow(
            mc.textRenderer,
            "Ping: " + ping,
            100, 31, WHITE
        );

        // Coordinates
        String coords = String.format(
            "XYZ: %.0f / %.0f / %.0f",
            mc.player.getX(),
            mc.player.getY(),
            mc.player.getZ()
        );

        draw.drawTextWithShadow(
            mc.textRenderer,
            coords,
            18, 48, 0xFFB9DFFF
        );

        // Keystrokes
        int x = width - 85;
        int y = 25;

        drawKey(draw, mc, "W", x + 25, y,
            mc.options.forwardKey.isPressed());

        drawKey(draw, mc, "A", x, y + 25,
            mc.options.leftKey.isPressed());

        drawKey(draw, mc, "S", x + 25, y + 25,
            mc.options.backKey.isPressed());

        drawKey(draw, mc, "D", x + 50, y + 25,
            mc.options.rightKey.isPressed());

        drawKey(draw, mc, "SPACE", x + 5, y + 50,
            mc.options.jumpKey.isPressed());
    }

    private void drawKey(
        DrawContext draw,
        MinecraftClient mc,
        String name,
        int x,
        int y,
        boolean pressed
    ) {
        int background = pressed
            ? 0xFF397FA8
            : BACKGROUND;

        draw.fill(x, y, x + 23, y + 22, background);
        draw.drawBorder(x, y, 23, 22, BLUE);

        int textWidth = mc.textRenderer.getWidth(name);

        draw.drawTextWithShadow(
            mc.textRenderer,
            name,
            x + (23 - textWidth) / 2,
            y + 7,
            WHITE
        );
    }
    }
