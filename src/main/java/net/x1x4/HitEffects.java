package net.x1x4;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HitEffects {
    private final Random rand = new Random();

    @SubscribeEvent
    public void onAttack(AttackEntityEvent e) {
        if (e.entityPlayer != Minecraft.getMinecraft().thePlayer) return;
        Entity t = e.target;
        if (t instanceof EntityLivingBase) Effects.setTarget((EntityLivingBase) t);
        if (!Config.hitEffect) return;
        World w = t.worldObj;
        for (int i = 0; i < Config.hitParticles; i++) {
            double a = rand.nextDouble() * Math.PI * 2;
            w.spawnParticle(EnumParticleTypes.CRIT_MAGIC,
                t.posX, t.posY + t.height * 0.6, t.posZ,
                Math.cos(a) * 0.4, rand.nextDouble() * 0.35, Math.sin(a) * 0.4);
        }
        for (int i = 0; i < 6; i++) {
            double a = rand.nextDouble() * Math.PI * 2;
            w.spawnParticle(EnumParticleTypes.SPELL_WITCH,
                t.posX, t.posY + t.height * 0.5, t.posZ,
                Math.cos(a) * 0.2, rand.nextDouble() * 0.2, Math.sin(a) * 0.2);
        }
    }
}
