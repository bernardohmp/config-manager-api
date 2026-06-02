package com.sistema;

public class ErroPersonalizado extends RuntimeException {
    
    private final long timestamp;
    private final String codigoErro;

    public ErroPersonalizado(String mensagem) {
        this(mensagem, "ERR-0001");
    }

    public ErroPersonalizado(String mensagem, String codigoErro) {
        super(mensagem);
        this.timestamp = System.currentTimeMillis();
        this.codigoErro = codigoErro;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getCodigoErro() {
        return codigoErro;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %s", codigoErro, getMessage(), new java.util.Date(timestamp));
    }
}