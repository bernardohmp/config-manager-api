package com.sistema;

import java.util.Map;

public class RelatorioUtil {
    
    public static void exibirPainelSimples(AmbienteController ctrl) {
        for (Map.Entry<String, Variavel> entry : ctrl.getArmazenamento().entrySet()) {
            Variavel var = entry.getValue();
            System.out.printf("Configuracao %s : %s%n", var.getId(), var.getValor());
        }
    }
    
    public static void exibirConfiguracao(String chave, AmbienteController ctrl) {
        try {
            String valor = ctrl.consultar(chave);
            System.out.printf("Configuracao %s : %s%n", chave, valor);
        } catch (ErroPersonalizado e) {
            System.out.printf("Configuracao %s : NAO ENCONTRADA%n", chave);
        }
    }
}