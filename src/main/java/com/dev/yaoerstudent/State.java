package com.dev.yaoerstudent;

public class State {

    public enum Mode {
        CUSTOM,
        RANDOM
    }

    public static boolean ENABLED = true;
    public static Mode MODE = Mode.RANDOM;
    public static int CUSTOM_LEVEL = 1;
    public static boolean NOTIFIER = false;

    private State() {
    }
}
