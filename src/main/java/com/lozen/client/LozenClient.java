package com.lozen.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public final class LozenClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath("lozen", "main_hud"),
            (graphics, deltaTracker) -> {
                Minecraft mc = Minecraft.getInstance();
                if (mc.options.hideGui || mc.player == null) return;

                int x = 8;
                int y = 8;
                int panel = 0xB8101628;
                int blue = 0xFF55C8FF;
                int white = 0xFFFFFFFF;

                graphics.fill(x - 4, y - 4, x + 112, y + 62, panel);
                graphics.fill(x - 4, y - 4, x + 112, y - 2, blue);

                graphics.drawString(mc.font, "LOZEN CLIENT", x, y, blue, true);
                graphics.drawString(mc.font, "FPS: " + mc.getFps(), x, y + 13, white, true);

                boolean w = mc.options.keyUp.isDown();
                boolean a = mc.options.keyLeft.isDown();
                boolean s = mc.options.keyDown.isDown();
                boolean d = mc.options.keyRight.isDown();

                drawKey(graphics, mc, "W", x + 36, y + 28, w, blue);
                drawKey(graphics, mc, "A", x + 20, y + 43, a, blue);
                drawKey(graphics, mc, "S", x + 36, y + 43, s, blue);
                drawKey(graphics, mc, "D", x + 52, y + 43, d, blue);
            }
        );
    }

    private static void drawKey(
        net.minecraft.client.gui.GuiGraphics graphics,
        Minecraft mc,
        String key,
        int x,
        int y,
        boolean pressed,
        int accent
    ) {
        int background = pressed ? 0xFF245A78 : 0xFF252D40;
        graphics.fill(x, y, x + 14, y + 13, background);
        graphics.drawString(mc.font, key, x + 4, y + 3, pressed ? accent : 0xFFFFFFFF, false);
    }
}
