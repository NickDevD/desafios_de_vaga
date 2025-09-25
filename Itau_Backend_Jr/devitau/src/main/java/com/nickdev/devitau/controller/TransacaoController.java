package com.nickdev.devitau.controller;

import com.nickdev.devitau.model.Transacao;
import com.nickdev.devitau.service.TransacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transacoes")
public class TransacaoController {

    private final TransacaoService service;

    public TransacaoController(TransacaoService transacaoService) {
        this.service = transacaoService;
    }

    @PostMapping("/criar{valor}")
    public ResponseEntity<Void> criarTransacao(@RequestBody Transacao transacao) {
        service.adicionar(transacao);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/limpar")
    public ResponseEntity<Void> limparTransacao(){
        service.limparTransacoes();
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
