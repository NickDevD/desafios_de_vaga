package com.nickdev.devitau.service;

import com.nickdev.devitau.model.Transacao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
public class TransacaoService {

    private static final Logger log = LoggerFactory.getLogger(TransacaoService.class);
    private final List<Transacao> transacoes =  new ArrayList<>();

    public void adicionar(Transacao transacao) {

            log.info("Adicionando Transacao");

        if (transacao == null || transacao.getValor() <= 0){
            log.error("transação não aceita valores nulos, negativos ou iguais a 0");
            throw new RuntimeException("Transação inválida (valor nulo ou negativo)");
        }
        if (transacao.getDataHora().isAfter(OffsetDateTime.now())){
            log.error("transações com data e hora futura, não são aceitas");
            throw new RuntimeException("transação invalida (data hora invalida)");
        }

        transacoes.add(transacao);
    }

    public void limparTransacoes() {

        log.info("Limpando Transacoes");

        transacoes.clear();
    }

    public DoubleSummaryStatistics getStatus(Integer intervalo){
        log.info("coletando estatus");

        OffsetDateTime tempo = OffsetDateTime.now().minusSeconds(intervalo);
        return transacoes.stream()
                .filter(t -> t.getDataHora()
                .isAfter(tempo))
                .mapToDouble(Transacao::getValor)
                .summaryStatistics();
    }
}
