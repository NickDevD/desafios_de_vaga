package com.nickdev.devitau.model;

import java.time.OffsetDateTime;

public class Transacao {
    private Long valor;
    private OffsetDateTime dataHora;

    public Transacao(Long valor, OffsetDateTime dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public Long getValor() {
        return valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }
}
