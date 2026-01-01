package com.dev.yaoerstudent;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

@Mod(modid = CustomXP.MODID, version = CustomXP.VERSION)
public class CustomXP
{
    public static final String MODID = "Custom XP";
    public static final String VERSION = "1.0";

    @EventHandler
    public void preInit(FMLPreInitializationEvent event)
    {
        Config.loadIntoState();
        MinecraftForge.EVENT_BUS.register(new Fluctuator());
        MinecraftForge.EVENT_BUS.register(new Notifier());
    }

    @EventHandler
    public void onServerStarting(FMLServerStartingEvent event)
    {
        event.registerServerCommand(new Command());
    }
    
    @EventHandler
    public void init(FMLInitializationEvent event)
    {
        System.out.println("CustomXP Load Succeeded!");
    }
}
