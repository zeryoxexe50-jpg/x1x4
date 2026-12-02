package net.x1x4;

import java.io.File;
import net.minecraftforge.common.config.Configuration;

public class Config {
    public static boolean hud = true, hudFps = true, hudPing = true, hudXyz = true, hudTime = true;
    public static boolean hitEffect = true, killEffect = true, targetAura = true, trails = true, rainbow = true;
    public static int hitParticles = 16;
    private static Configuration cfg;

    private static boolean b(String k, boolean d) { return cfg.get("general", k, d).getBoolean(); }
    private static void s(String k, boolean v) { cfg.get("general", k, v).set(v); }

    public static void load(File f) {
        cfg = new Configuration(f);
        hud = b("hud", true); hudFps = b("hudFps", true); hudPing = b("hudPing", true);
        hudXyz = b("hudXyz", true); hudTime = b("hudTime", true);
        hitEffect = b("hitEffect", true); killEffect = b("killEffect", true);
        targetAura = b("targetAura", true); trails = b("trails", true); rainbow = b("rainbow", true);
        hitParticles = cfg.get("general", "hitParticles", 16).getInt();
        cfg.save();
    }

    public static void save() {
        s("hud", hud); s("hudFps", hudFps); s("hudPing", hudPing); s("hudXyz", hudXyz); s("hudTime", hudTime);
        s("hitEffect", hitEffect); s("killEffect", killEffect); s("targetAura", targetAura);
        s("trails", trails); s("rainbow", rainbow);
        cfg.get("general", "hitParticles", 16).set(hitParticles);
        cfg.save();
    }
}
