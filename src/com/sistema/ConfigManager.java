package com.exemplo;

import java.util.HashMap;
import java.util.Map;

public class ConfigManager {
    // Volatile garante visibilidade em ambiente multi-thread
    private static volatile ConfigManager instance;

    private final Map<String, Config> configs;

    // Construtor privado (evita nova instância externa)
    private ConfigManager() {
        configs = new HashMap<>();
        carregarConfiguracoesPadrao();
    }

    // Método público para obter a instância única (Lazy + Thread-Safe)
    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }

    private void carregarConfiguracoesPadrao() {
        configs.put("app.name", new Config("app.name", "ConfigManagerAPI"));
        configs.put("app.version", new Config("app.version", "1.0.0"));
        configs.put("app.mode", new Config("app.mode", "development"));
    }

    public void setConfig(String key, String value) {
        if (configs.containsKey(key)) {
            configs.get(key).setValue(value);
        } else {
            configs.put(key, new Config(key, value));
        }
    }

    public String getConfig(String key) {
        Config config = configs.get(key);
        if (config == null) {
            throw new ConfigException("Configuração não encontrada: " + key);
        }
        return config.getValue();
    }

    public void listAllConfigs() {
        System.out.println("\n===== CONFIGURAÇÕES ATUAIS =====");
        configs.values().forEach(System.out::println);
        System.out.println("=================================\n");
    }
}