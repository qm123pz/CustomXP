package com.dev.yaoerstudent;

import java.util.Random;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class Fluctuator {

    private final Random random = new Random();

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (!State.ENABLED) {
            return;
        }

        VanillaSnap.capture(event.player);

        int nextLevel;
        if (State.MODE == State.Mode.CUSTOM) {
            nextLevel = State.CUSTOM_LEVEL;
        } else {
            nextLevel = random.nextInt(10000) + 1;
        }

        event.player.experienceLevel = nextLevel;
        event.player.experience = 0.0F;
        event.player.experienceTotal = 0;
        event.player.addExperienceLevel(0);
    }
}
