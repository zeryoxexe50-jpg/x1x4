package net.x1x4;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class MenuScreen extends GuiScreen {
    private static final String[] NAMES = {
        "HUD", "FPS", "Ping", "Coordinate", "Ora", "Colori arcobaleno",
        "Hit effect", "Kill effect", "Target aura", "Scie"
    };

    private boolean get(int i) {
        switch (i) {
            case 0: return Config.hud; case 1: return Config.hudFps; case 2: return Config.hudPing;
            case 3: return Config.hudXyz; case 4: return Config.hudTime; case 5: return Config.rainbow;
            case 6: return Config.hitEffect; case 7: return Config.killEffect;
            case 8: return Config.targetAura; default: return Config.trails;
        }
    }

    private void flip(int i) {
        switch (i) {
            case 0: Config.hud = !Config.hud; break; case 1: Config.hudFps = !Config.hudFps; break;
            case 2: Config.hudPing = !Config.hudPing; break; case 3: Config.hudXyz = !Config.hudXyz; break;
            case 4: Config.hudTime = !Config.hudTime; break; case 5: Config.rainbow = !Config.rainbow; break;
            case 6: Config.hitEffect = !Config.hitEffect; break; case 7: Config.killEffect = !Config.killEffect; break;
            case 8: Config.targetAura = !Config.targetAura; break; default: Config.trails = !Config.trails;
        }
    }

    @Override
    public void initGui() {
        buttonList.clear();
        int top = height / 2 - 62;
        for (int i = 0; i < NAMES.length; i++) {
            int col = i < 6 ? 0 : 1;
            int row = i < 6 ? i : i - 6;
            int x = width / 2 - 155 + col * 160;
            buttonList.add(new GuiButton(i, x, top + row * 24, 150, 20,
                NAMES[i] + ": " + (get(i) ? "ON" : "OFF")));
        }
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        flip(b.id);
        Config.save();
        initGui();
    }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "x1x4", width / 2, height / 2 - 92, HudRenderer.accent() & 0xFFFFFF);
        drawCenteredString(fontRendererObj, "HUD", width / 2 - 80, height / 2 - 76, 0xAAAAAA);
        drawCenteredString(fontRendererObj, "EFFETTI", width / 2 + 80, height / 2 - 76, 0xAAAAAA);
        super.drawScreen(mx, my, pt);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
