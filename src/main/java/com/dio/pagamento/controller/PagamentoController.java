package com.dio.pagamento.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dio.pagamento.dto.PagamentoRequest;
import com.dio.pagamento.dto.PagamentoResponse;
import com.dio.pagamento.service.PagamentoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/v1/pagamentos")
public class PagamentoController {

    @Autowired
    private PagamentoService pagamentoService;

    @PostMapping
    @Operation(summary = "Processar pagamento")
    public PagamentoResponse criarPagamento(@RequestBody PagamentoRequest request) {
        return pagamentoService.processar(request);
    }
}