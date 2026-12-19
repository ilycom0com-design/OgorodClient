package ru.ogorod.client;

import net.minecraft.client.Minecraft;
import java.io.*;
import java.util.Properties;

public final class ClientConfig {
    private ClientConfig() {}
    public static boolean menuOpen = false;
    public static boolean snow = true;
    public static boolean espPlayers = false;
    public static boolean espMobs = false;
    public static boolean hud = true;
    public static float handOffset = 0.0F;

    private static File file() {
        return new File(Minecraft.getInstance().gameDirectory, "config/ogorodclient.properties");
    }
    public static void load() {
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream(file())) {
            p.load(in);
            snow = Boolean.parseBoolean(p.getProperty("snow", "true"));
            espPlayers = Boolean.parseBoolean(p.getProperty("espPlayers", "false"));
            espMobs = Boolean.parseBoolean(p.getProperty("espMobs", "false"));
            hud = Boolean.parseBoolean(p.getProperty("hud", "true"));
            handOffset = Float.parseFloat(p.getProperty("handOffset", "0.0"));
        } catch (Exception ignored) {}
    }
    public static void save() {
        Properties p = new Properties();
        p.setProperty("snow", Boolean.toString(snow));
        p.setProperty("espPlayers", Boolean.toString(espPlayers));
        p.setProperty("espMobs", Boolean.toString(espMobs));
        p.setProperty("hud", Boolean.toString(hud));
        p.setProperty("handOffset", Float.toString(handOffset));
        try {
            File f = file();
            File parent = f.getParentFile();
            if (parent != null) parent.mkdirs();
            try (FileOutputStream out = new FileOutputStream(f)) {
                p.store(out, "Ogorod Client settings");
            }
        } catch (Exception ignored) {}
    }
}
