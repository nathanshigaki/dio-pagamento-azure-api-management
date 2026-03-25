package com.dio.pagamento.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.dio.pagamento.dto.PagamentoRequest;
import com.dio.pagamento.dto.PagamentoResponse;

@Service
public class PagamentoService {
    public PagamentoResponse processar(PagamentoRequest request) {
        String id = UUID.randomUUID().toString();
        
        if (request.valor() != null && request.valor().doubleValue() > 0) {
            return new PagamentoResponse(id, "APROVADO", "Sucesso via Azure APIM");
        } 
        
        return new PagamentoResponse(id, "NEGADO", "Valor inválido");
    }
}