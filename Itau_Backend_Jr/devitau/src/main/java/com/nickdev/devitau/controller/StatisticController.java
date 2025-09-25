package com.nickdev.devitau.controller;

import com.nickdev.devitau.dto.StatisticResponse;
import com.nickdev.devitau.service.TransacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.DoubleSummaryStatistics;

@RestController
@RequestMapping("/api/v1/statitic")
public class StatisticController {

    private final TransacaoService transacaoService;

    public StatisticController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @GetMapping("/coletar{tempo}")
    public ResponseEntity<StatisticResponse> getColetores(@RequestParam int tempo) {
        DoubleSummaryStatistics stats = transacaoService.getStatus(tempo);
        return ResponseEntity.status(HttpStatus.OK).body(new StatisticResponse(stats));
    }
}
