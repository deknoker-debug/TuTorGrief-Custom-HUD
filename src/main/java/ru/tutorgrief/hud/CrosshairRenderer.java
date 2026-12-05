
package ru.tutorgrief.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class CrosshairRenderer {

    public static boolean enabled = true;
    public static int color = 0xFFB77AFF;
    public static int size = 5;
    public static int thickness = 2;
    public static int gap = 3;

    public static void render(DrawContext draw) {
        MinecraftClient mc = MinecraftClient.getInstance();

        if (!enabled || mc.player == null || mc.options.hudHidden) {
            return;
        }

        int centerX = mc.getWindow().getScaledWidth() / 2;
        int centerY = mc.getWindow().getScaledHeight() / 2;

        // Верхняя часть
        draw.fill(
            centerX - thickness / 2,
            centerY - gap - size,
            centerX + (thickness + 1) / 2,
            centerY - gap,
            color
        );

        // Нижняя часть
        draw.fill(
            centerX - thickness / 2,
            centerY + gap,
            centerX + (thickness + 1) / 2,
            centerY + gap + size,
            color
        );

        // Левая часть
        draw.fill(
            centerX - gap - size,
            centerY - thickness / 2,
            centerX - gap,
            centerY + (thickness + 1) / 2,
            color
        );

        // Правая часть
        draw.fill(
            centerX + gap,
            centerY - thickness / 2,
            centerX + gap + size,
            centerY + (thickness + 1) / 2,
            color
        );
    }
}
