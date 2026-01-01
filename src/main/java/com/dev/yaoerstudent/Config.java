package com.dev.yaoerstudent;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

import static java.nio.charset.StandardCharsets.*;

public class Config {

    public static final File CONFIG_FILE = new File("customxp", "customxpconfig.txt");

    private Config() {
    }

    public static void loadIntoState() {
        ensureDir();

        if (!CONFIG_FILE.exists()) {
            saveFromState();
            return;
        }

        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(new FileInputStream(CONFIG_FILE), UTF_8));
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                int idx = line.indexOf('=');
                if (idx <= 0) {
                    continue;
                }

                String key = line.substring(0, idx).trim();
                String value = line.substring(idx + 1).trim();

                if ("enabled".equalsIgnoreCase(key)) {
                    State.ENABLED = Boolean.parseBoolean(value);
                    continue;
                }

                if ("mode".equalsIgnoreCase(key)) {
                    if ("custom".equalsIgnoreCase(value)) {
                        State.MODE = State.Mode.CUSTOM;
                    } else {
                        State.MODE = State.Mode.RANDOM;
                    }
                    continue;
                }

                if ("customLevel".equalsIgnoreCase(key)) {
                    try {
                        State.CUSTOM_LEVEL = Integer.parseInt(value);
                    } catch (NumberFormatException ignored) {
                    }
                    continue;
                }

                if ("notifier".equalsIgnoreCase(key)) {
                    State.NOTIFIER = Boolean.parseBoolean(value);
                }
            }
        } catch (IOException ignored) {
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    public static void saveFromState() {
        ensureDir();

        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(CONFIG_FILE), UTF_8));
            writer.write("enabled=" + State.ENABLED);
            writer.newLine();
            writer.write("mode=" + (State.MODE == State.Mode.CUSTOM ? "custom" : "random"));
            writer.newLine();
            writer.write("customLevel=" + State.CUSTOM_LEVEL);
            writer.newLine();
            writer.write("notifier=" + State.NOTIFIER);
            writer.newLine();
        } catch (IOException ignored) {
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    private static void ensureDir() {
        File dir = CONFIG_FILE.getParentFile();
        if (dir != null && !dir.exists()) {
            dir.mkdirs();
        }
    }
}
