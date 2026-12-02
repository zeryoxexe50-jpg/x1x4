package net.x1x4;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;

public class HitEffects {
    private final Random rand = new Random();

    @SubscribeEvent
    public void onAttack(AttackEntityEvent e) {
        if (!Config.hitEffect) return;
        if (e.entityPlayer != Minecraft.getMinecraft().thePlayer) return;
        Entity t = e.target;
        World w = t.worldObj;
        for (int i = 0; i < Config.hitParticles; i++) {
            double a = rand.nextDouble() * Math.PI * 2;
            w.spawnParticle(EnumParticleTypes.CRIT_MAGIC,
                t.posX, t.posY + t.height * 0.6, t.posZ,
                Math.cos(a) * 0.4, rand.nextDouble() * 0.3, Math.sin(a) * 0.4);
        }
    }
}
