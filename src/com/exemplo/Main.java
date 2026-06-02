package com.exemplo;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        // Obtém a instância única do ConfigManager (Singleton Lazy)
        ConfigManager config = ConfigManager.getInstance();

        // Lista configurações iniciais
        config.listAllConfigs();

        // Acessa uma configuração existente
        String appName = config.getConfig("app.name");
        System.out.println("app.name = " + appName);

        // Atualiza uma configuração
        config.setConfig("app.mode", "production");

        // Adiciona nova configuração
        config.setConfig("database.url", "jdbc:mysql://localhost:3306/app");

        // Lista novamente (mostra a atualização)
        config.listAllConfigs();

        // Testa Singleton: outra referência aponta para o mesmo objeto
        ConfigManager anotherReference = ConfigManager.getInstance();
        System.out.println("Mesma instância? " + (config == anotherReference));
        anotherReference.listAllConfigs();

        // Tenta acessar chave inexistente (lança exceção)
        try {
            String unknown = config.getConfig("inexistente");
        } catch (ConfigException e) {
            System.out.println("ERRO: " + e.getMessage());
        }
    }
}