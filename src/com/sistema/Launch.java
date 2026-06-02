package com.sistema;

public class Launch {
    public static void main(String[] args) {
        System.out.println("SISTEMA DE GERENCIAMENTO DE AMBIENTES");
        System.out.println("Singleton (Lazy Loading)");

        AmbienteController sistema = AmbienteController.obterInstancia();
        
        System.out.println("1. ESTADO INICIAL DO SISTEMA");
        RelatorioUtil.exibirPainelSimples(sistema);
        
        System.out.println("2. CONSULTANDO VARIAVEIS");
        System.out.printf("Configuracao SISTEMA_NOME : %s%n", sistema.consultar("SISTEMA_NOME"));
        System.out.printf("Configuracao MODO_OPERACAO : %s%n", sistema.consultar("MODO_OPERACAO"));
        System.out.printf("Configuracao TIMEOUT_PADRAO : %s%n", sistema.consultar("TIMEOUT_PADRAO"));
        
        System.out.println("3. REALIZANDO ALTERACOES");
        sistema.alterar("MODO_OPERACAO", "PRODUCAO");
        sistema.alterar("TIMEOUT_PADRAO", "60000");
        sistema.adicionarNova("DB_URL", "jdbc:postgresql://localhost:5432/appdb", "URL do banco de dados");
        sistema.adicionarNova("CACHE_TTL", "3600", "Tempo de vida do cache em segundos");
        
        System.out.println("4. VALIDANDO SINGLETON");
        AmbienteController outraReferencia = AmbienteController.obterInstancia();
        boolean mesmoObjeto = (sistema == outraReferencia);
        System.out.printf("Duas chamadas obtem mesma instancia? %s%n", mesmoObjeto ? "SIM" : "NAO");
        System.out.printf("HashCode unico: %d%n", sistema.hashCode());
        
        System.out.println("5. PAINEL FINAL (COM ALTERACOES)");
        RelatorioUtil.exibirPainelSimples(sistema);
        
        System.out.println("6. TESTE DE TRATAMENTO DE EXECOES");
        System.out.println("Tentando consultar chave inexistente...");
        try {
            String fake = sistema.consultar("CHAVE_INEXISTENTE");
        } catch (ErroPersonalizado e) {
            System.out.printf("Erro capturado: %s%n", e.getMessage());
        }
        
        System.out.println("7. EXIBINDO CONFIGURACAO ESPECIFICA");
        RelatorioUtil.exibirConfiguracao("DB_URL", sistema);
        RelatorioUtil.exibirConfiguracao("CACHE_TTL", sistema);
        
        System.out.println("8. REMOVENDO CONFIGURACAO");
        if (sistema.existeChave("CACHE_TTL")) {
            sistema.remover("CACHE_TTL");
            System.out.println("CACHE_TTL removido com sucesso");
        }
        
        System.out.println("9. PAINEL APOS REMOCAO");
        RelatorioUtil.exibirPainelSimples(sistema);
        
        System.out.println("EXECUCAO CONCLUIDA");
        System.out.printf("Total de operacoes realizadas: %d%n", sistema.getTotalModificacoes());
    }
}