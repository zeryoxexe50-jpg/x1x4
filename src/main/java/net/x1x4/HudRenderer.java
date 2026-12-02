package net.x1x4;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HudRenderer {
    @SubscribeEvent
    public void onRender(RenderGameOverlayEvent.Text e) {
        Minecraft mc = Minecraft.getMinecraft();
        if (!Config.hud || mc.thePlayer == null || mc.gameSettings.showDebugInfo) return;

        List<String> lines = new ArrayList<String>();
        if (Config.hudFps) lines.add("FPS " + Minecraft.getDebugFPS());
        if (Config.hudPing && mc.getNetHandler() != null) {
            NetworkPlayerInfo info = mc.getNetHandler().getPlayerInfo(mc.thePlayer.getUniqueID());
            lines.add("PING " + (info == null ? 0 : info.getResponseTime()) + " ms");
        }
        if (Config.hudXyz) {
            lines.add(String.format("XYZ %.0f %.0f %.0f", mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ));
        }
        if (lines.isEmpty()) return;

        FontRenderer fr = mc.fontRendererObj;
        int w = 0;
        for (String s : lines) w = Math.max(w, fr.getStringWidth(s));
        int x = 6, y = 6, pad = 4;
        int h = lines.size() * 10 + pad * 2 - 2;
        Gui.drawRect(x, y, x + w + pad * 2 + 3, y + h, 0x99000000);
        Gui.drawRect(x, y, x + 2, y + h, 0xFF00E676);
        int ty = y + pad;
        for (String s : lines) {
            fr.drawStringWithShadow(s, x + pad + 3, ty, 0xFFFFFF);
            ty += 10;
        }
    }
}
