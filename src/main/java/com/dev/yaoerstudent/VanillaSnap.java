package com.dev.yaoerstudent;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.entity.player.EntityPlayer;

public class VanillaSnap {

    private static final Map<UUID, Snapshot> SNAPSHOTS = new ConcurrentHashMap<UUID, Snapshot>();

    private VanillaSnap() {
    }

    public static void capture(EntityPlayer player) {
        if (player == null) {
            return;
        }
        UUID id = player.getUniqueID();
        if (!SNAPSHOTS.containsKey(id)) {
            SNAPSHOTS.put(id, new Snapshot(player.experienceLevel, player.experience, player.experienceTotal));
        }
    }

    public static void restore(EntityPlayer player) {
        if (player == null) {
            return;
        }
        Snapshot s = SNAPSHOTS.remove(player.getUniqueID());
        if (s == null) {
            return;
        }
        player.experienceLevel = s.level;
        player.experience = s.experience;
        player.experienceTotal = s.total;
        player.addExperienceLevel(0);
    }

    private static class Snapshot {
        final int level;
        final float experience;
        final int total;

        Snapshot(int level, float experience, int total) {
            this.level = level;
            this.experience = experience;
            this.total = total;
        }
    }
}
