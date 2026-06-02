package com.sistema;

import java.util.Objects;

public class Variavel {
    private final String identificador;
    private String conteudo;
    private String descricao;

    public Variavel(String identificador, String conteudo) {
        this(identificador, conteudo, "Sem descrição");
    }

    public Variavel(String identificador, String conteudo, String descricao) {
        this.identificador = identificador;
        this.conteudo = conteudo;
        this.descricao = descricao;
    }

    public String getId() { return identificador; }
    public String getValor() { return conteudo; }
    public void setValor(String conteudo) { this.conteudo = conteudo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Variavel that = (Variavel) o;
        return Objects.equals(identificador, that.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    @Override
    public String toString() {
        return String.format("[%s] = %s -> %s", identificador, conteudo, descricao);
    }
}