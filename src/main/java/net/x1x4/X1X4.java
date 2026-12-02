package net.x1x4;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import org.lwjgl.input.Keyboard;

@Mod(modid = "x1x4", name = "x1x4", version = "1.0.0",
     clientSideOnly = true, acceptedMinecraftVersions = "[1.8.9]")
public class X1X4 {
    public static final KeyBinding MENU_KEY = new KeyBinding("Open x1x4 menu", Keyboard.KEY_RSHIFT, "x1x4");

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        Config.load(e.getSuggestedConfigurationFile());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent e) {
        ClientRegistry.registerKeyBinding(MENU_KEY);
        MinecraftForge.EVENT_BUS.register(new HudRenderer());
        MinecraftForge.EVENT_BUS.register(new HitEffects());
        FMLCommonHandler.instance().bus().register(this);
        FMLCommonHandler.instance().bus().register(new Effects());
    }

    @SubscribeEvent
    public void onKey(InputEvent.KeyInputEvent e) {
        if (MENU_KEY.isPressed()) {
            Minecraft.getMinecraft().displayGuiScreen(new MenuScreen());
        }
    }
}
