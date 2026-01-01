package com.dev.yaoerstudent;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Notifier {

    @SubscribeEvent
    public void onJoinWorld(EntityJoinWorldEvent event) {
        if (!(event.entity instanceof EntityPlayer)) {
            return;
        }
        if (State.NOTIFIER) {
            return;
        }

        EntityPlayer player = (EntityPlayer) event.entity;
        player.addChatMessage(new ChatComponentText("[CustomXP] Type /customxp help"));

        State.NOTIFIER = true;
        Config.saveFromState();
    }
}
