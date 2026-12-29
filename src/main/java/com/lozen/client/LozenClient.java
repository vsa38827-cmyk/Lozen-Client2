
package com.lozen.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class LozenClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementBefore(
            VanillaHudElements.CHAT,
            Identifier.fromNamespaceAndPath("lozenclient", "hud"),
            (graphics, delta) -> {
                Minecraft mc = Minecraft.getInstance();

                if (mc.player == null || mc.options.hideGui) {
                    return;
                }

                graphics.fill(4, 4, 130, 48, 0xB9101424);
                graphics.drawString(
                    mc.font, "LOZEN CLIENT", 10, 10, 0xFFFFFFFF, false
                );
                graphics.drawString(
                    mc.font, "FPS: " + mc.getFps(), 10, 25, 0xFFB8C7FF, false
                );
            }
        );
    }
}
