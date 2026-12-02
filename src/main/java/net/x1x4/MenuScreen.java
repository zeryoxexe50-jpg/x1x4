package net.x1x4;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class MenuScreen extends GuiScreen {
    private String label(String n, boolean on) { return n + ": " + (on ? "ON" : "OFF"); }

    @Override
    public void initGui() {
        buttonList.clear();
        int x = width / 2 - 100, y = height / 2 - 55;
        buttonList.add(new GuiButton(0, x, y, 200, 20, label("HUD", Config.hud)));
        buttonList.add(new GuiButton(1, x, y + 24, 200, 20, label("FPS", Config.hudFps)));
        buttonList.add(new GuiButton(2, x, y + 48, 200, 20, label("Ping", Config.hudPing)));
        buttonList.add(new GuiButton(3, x, y + 72, 200, 20, label("Coordinate", Config.hudXyz)));
        buttonList.add(new GuiButton(4, x, y + 96, 200, 20, label("Hit effect", Config.hitEffect)));
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        switch (b.id) {
            case 0: Config.hud = !Config.hud; break;
            case 1: Config.hudFps = !Config.hudFps; break;
            case 2: Config.hudPing = !Config.hudPing; break;
            case 3: Config.hudXyz = !Config.hudXyz; break;
            case 4: Config.hitEffect = !Config.hitEffect; break;
        }
        Config.save();
        initGui();
    }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "x1x4", width / 2, height / 2 - 80, 0x00E676);
        super.drawScreen(mx, my, pt);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
