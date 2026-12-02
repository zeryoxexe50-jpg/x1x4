package net.x1x4;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HudRenderer {
    private final SimpleDateFormat clock = new SimpleDateFormat("HH:mm");

    public static int accent() {
        if (Config.rainbow) {
            float h = (System.currentTimeMillis() % 5000L) / 5000f;
            return Color.HSBtoRGB(h, 0.65f, 1f) | 0xFF000000;
        }
        return 0xFF00E676;
    }

    @SubscribeEvent
    public void onRender(RenderGameOverlayEvent.Text e) {
        Minecraft mc = Minecraft.getMinecraft();
        if (!Config.hud || mc.thePlayer == null || mc.gameSettings.showDebugInfo) return;

        List<String> lines = new ArrayList<String>();
        if (Config.hudFps) lines.add("FPS  " + Minecraft.getDebugFPS());
        if (Config.hudPing && mc.getNetHandler() != null) {
            NetworkPlayerInfo info = mc.getNetHandler().getPlayerInfo(mc.thePlayer.getUniqueID());
            lines.add("PING  " + (info == null ? 0 : info.getResponseTime()) + " ms");
        }
        if (Config.hudXyz) {
            lines.add(String.format("XYZ  %.0f  %.0f  %.0f", mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ));
        }
        if (Config.hudTime) lines.add("TIME  " + clock.format(new Date()));

        FontRenderer fr = mc.fontRendererObj;
        String title = "x1x4";
        int w = fr.getStringWidth(title) + 10;
        for (String s : lines) w = Math.max(w, fr.getStringWidth(s));
        int x = 6, y = 6, pad = 5;
        int h = 14 + lines.size() * 10 + pad;
        int col = accent();

        Gui.drawRect(x, y, x + w + pad * 2, y + h, 0xAA0A0A0F);
        Gui.drawRect(x, y, x + w + pad * 2, y + 2, col);
        Gui.drawRect(x, y + 14, x + w + pad * 2, y + 15, 0x33FFFFFF);
        fr.drawStringWithShadow(title, x + pad, y + 5, col & 0xFFFFFF);
        int ty = y + 19;
        for (String s : lines) {
            fr.drawStringWithShadow(s, x + pad, ty, 0xFFFFFF);
            ty += 10;
        }
    }
}
