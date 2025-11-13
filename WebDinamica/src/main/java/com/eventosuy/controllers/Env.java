package com.eventosuy.controllers;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Env {
    private static final String CONFIG_PATH = "/ens/devel01/tpgr28/defensa/tpgr28-Tarea3/.env";
    private static final Properties props = new Properties();

    static {
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar config.env", e);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        return props.getProperty(key, defaultValue);
    }
}
