package net.x1x4;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class Effects {
    private static final Random rand = new Random();
    private static EntityLivingBase lastTarget;
    private static int lastTargetAge;

    public static void setTarget(EntityLivingBase e) {
        lastTarget = e;
        lastTargetAge = 0;
    }

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent e) {
        if (e.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null || mc.theWorld == null) return;
        World w = mc.theWorld;

        if (Config.targetAura && mc.objectMouseOver != null
                && mc.objectMouseOver.entityHit instanceof EntityLivingBase) {
            Entity t = mc.objectMouseOver.entityHit;
            double base = (w.getTotalWorldTime() % 40) / 40.0 * Math.PI * 2;
            double r = t.width * 0.9 + 0.2;
            for (int i = 0; i < 4; i++) {
                double a = base + i * Math.PI / 2;
                double yy = t.posY + t.height * (0.5 + 0.45 * Math.sin(base * 2 + i));
                w.spawnParticle(EnumParticleTypes.VILLAGER_HAPPY,
                    t.posX + Math.cos(a) * r, yy, t.posZ + Math.sin(a) * r, 0, 0, 0);
            }
        }

        if (Config.trails && (Math.abs(mc.thePlayer.motionX) > 0.06 || Math.abs(mc.thePlayer.motionZ) > 0.06)) {
            float hue = (System.currentTimeMillis() % 3000L) / 3000f;
            int rgb = java.awt.Color.HSBtoRGB(hue, 0.7f, 1f);
            double rr = ((rgb >> 16) & 255) / 255.0, gg = ((rgb >> 8) & 255) / 255.0, bb = (rgb & 255) / 255.0;
            w.spawnParticle(EnumParticleTypes.REDSTONE,
                mc.thePlayer.posX, mc.thePlayer.posY + 0.1, mc.thePlayer.posZ, rr, gg, bb);
        }

        if (lastTarget != null) {
            lastTargetAge++;
            if (Config.killEffect && (lastTarget.isDead || lastTarget.getHealth() <= 0)) {
                for (int i = 0; i < 40; i++) {
                    w.spawnParticle(EnumParticleTypes.FIREWORKS_SPARK,
                        lastTarget.posX, lastTarget.posY + lastTarget.height * 0.5, lastTarget.posZ,
                        (rand.nextDouble() - 0.5) * 0.6, rand.nextDouble() * 0.5, (rand.nextDouble() - 0.5) * 0.6);
                }
                w.spawnParticle(EnumParticleTypes.EXPLOSION_LARGE,
                    lastTarget.posX, lastTarget.posY + lastTarget.height * 0.5, lastTarget.posZ, 0, 0, 0);
                lastTarget = null;
            } else if (lastTargetAge > 200) {
                lastTarget = null;
            }
        }
    }
}
