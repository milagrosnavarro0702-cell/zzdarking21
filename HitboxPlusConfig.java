package com.hitboxplus;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Configuración local del mod. */
public final class HitboxPlusConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = Path.of("config", "hitboxplus.json");
    private static HitboxPlusConfig INSTANCE = new HitboxPlusConfig();

    public boolean hitboxesEnabled = true;
    public int tipColor = 0xFFCC22FF;
    public float lineThickness = 6.0f;
    public float squareSize = 0.70f;

    private HitboxPlusConfig() {}

    public static HitboxPlusConfig get() {
        return INSTANCE;
    }

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                HitboxPlusConfig loaded = GSON.fromJson(Files.readString(FILE), HitboxPlusConfig.class);
                if (loaded != null) {
                    INSTANCE = loaded;
                    INSTANCE.sanitize();
                }
            } else {
                save();
            }
        } catch (Exception exception) {
            HitboxPlusClient.LOGGER.error("No se pudo cargar config/hitboxplus.json. Se usarán valores predeterminados.", exception);
            INSTANCE = new HitboxPlusConfig();
        }
    }

    private void sanitize() {
        if (tipColor == 0) tipColor = 0xFFCC22FF;
        lineThickness = Float.isFinite(lineThickness)
                ? Math.max(1.0f, Math.min(10.0f, lineThickness)) : 6.0f;
        squareSize = Float.isFinite(squareSize)
                ? Math.max(0.10f, Math.min(1.0f, squareSize)) : 0.70f;
    }

    public static void save() {
        INSTANCE.sanitize();
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(INSTANCE));
        } catch (IOException exception) {
            HitboxPlusClient.LOGGER.error("No se pudo guardar config/hitboxplus.json", exception);
        }
    }
}
