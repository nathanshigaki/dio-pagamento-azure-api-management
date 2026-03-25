package com.dio.pagamento.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.dio.pagamento.dto.PagamentoRequest;
import com.dio.pagamento.dto.PagamentoResponse;

@Service
public class PagamentoService {
    
    private static final List<PagamentoResponse> transacoes = new ArrayList<>();

    public PagamentoResponse processar(PagamentoRequest request) {
        String id = UUID.randomUUID().toString();
        PagamentoResponse response;

        if (request.valor() != null && request.valor().compareTo(BigDecimal.ZERO) > 0) {
            response = new PagamentoResponse(id, "APROVADO", "Sucesso via Azure APIM");
        } else {
            response = new PagamentoResponse(id, "NEGADO", "Valor inválido");
        }

        transacoes.add(response); // Guarda para o GET listar depois
        return response;
    }

    public List<PagamentoResponse> listarTodos() {
        return transacoes;
    }
}