package net.x1x4;

import java.io.File;
import net.minecraftforge.common.config.Configuration;

public class Config {
    public static boolean hud = true, hudFps = true, hudPing = true, hudXyz = true, hitEffect = true;
    public static int hitParticles = 12;
    private static Configuration cfg;

    public static void load(File f) {
        cfg = new Configuration(f);
        hud = cfg.get("general", "hud", true).getBoolean();
        hudFps = cfg.get("general", "hudFps", true).getBoolean();
        hudPing = cfg.get("general", "hudPing", true).getBoolean();
        hudXyz = cfg.get("general", "hudXyz", true).getBoolean();
        hitEffect = cfg.get("general", "hitEffect", true).getBoolean();
        hitParticles = cfg.get("general", "hitParticles", 12).getInt();
        cfg.save();
    }

    public static void save() {
        cfg.get("general", "hud", true).set(hud);
        cfg.get("general", "hudFps", true).set(hudFps);
        cfg.get("general", "hudPing", true).set(hudPing);
        cfg.get("general", "hudXyz", true).set(hudXyz);
        cfg.get("general", "hitEffect", true).set(hitEffect);
        cfg.get("general", "hitParticles", 12).set(hitParticles);
        cfg.save();
    }
}
