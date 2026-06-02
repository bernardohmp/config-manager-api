package com.sistema;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class AmbienteController {
    // Diferente: usa volatile + ReentrantLock
    private static volatile AmbienteController instanciaUnica;
    private static final ReentrantLock lock = new ReentrantLock();
    
    private final ConcurrentHashMap<String, Variavel> armazenamento;
    private int totalModificacoes;
    private String ambienteAtual;

    private AmbienteController() {
        this.armazenamento = new ConcurrentHashMap<>();
        this.totalModificacoes = 0;
        this.ambienteAtual = "desenvolvimento";
        carregarVariaveisIniciais();
    }

    public static AmbienteController obterInstancia() {
        if (instanciaUnica == null) {
            lock.lock();
            try {
                if (instanciaUnica == null) {
                    instanciaUnica = new AmbienteController();
                    System.out.println("✓ AmbienteController inicializado (modo singleton lazy)");
                }
            } finally {
                lock.unlock();
            }
        }
        return instanciaUnica;
    }

    private void carregarVariaveisIniciais() {
        adicionarNova("SISTEMA_NOME", "Gerenciador de Ambiente", "Nome do sistema atual");
        adicionarNova("SISTEMA_VERSAO", "2.0.0", "Versão do software");
        adicionarNova("MODO_OPERACAO", "DEV", "Modo: DEV, TEST, PROD");
        adicionarNova("TIMEOUT_PADRAO", "30000", "Timeout em milissegundos");
    }

    public void adicionarNova(String chave, String valor) {
        adicionarNova(chave, valor, "Configuração automática");
    }

    public void adicionarNova(String chave, String valor, String descricao) {
        Variavel var = new Variavel(chave, valor, descricao);
        armazenamento.put(chave, var);
        totalModificacoes++;
    }

    public String consultar(String chave) {
        Variavel var = armazenamento.get(chave);
        if (var == null) {
            throw new ErroPersonalizado("Chave nao registrada: '" + chave + "' - Use registrar() primeiro");
        }
        return var.getValor();
    }

    public void alterar(String chave, String novoValor) {
        Variavel var = armazenamento.get(chave);
        if (var == null) {
            throw new ErroPersonalizado("Não é possível alterar: chave '" + chave + "' não existe");
        }
        String antigo = var.getValor();
        var.setValor(novoValor);
        totalModificacoes++;
        System.out.printf("  ↳ Atualizado: %s | %s → %s%n", chave, antigo, novoValor);
    }

    public boolean existeChave(String chave) {
        return armazenamento.containsKey(chave);
    }

    public void remover(String chave) {
        Variavel removida = armazenamento.remove(chave);
        if (removida != null) {
            totalModificacoes++;
            System.out.println("  ✗ Removido: " + chave);
        }
    }

    public String getAmbienteAtual() {
        return ambienteAtual;
    }

    public void setAmbienteAtual(String ambienteAtual) {
        if (ambienteAtual != null && !ambienteAtual.trim().isEmpty()) {
            this.ambienteAtual = ambienteAtual;
            alterar("MODO_OPERACAO", ambienteAtual.toUpperCase());
        }
    }

    public ConcurrentHashMap<String, Variavel> getArmazenamento() {
        return new ConcurrentHashMap<>(armazenamento);
    }

    public int getTotalModificacoes() {
        return totalModificacoes;
    }

    public int getTotalVariaveis() {
        return armazenamento.size();
    }
}