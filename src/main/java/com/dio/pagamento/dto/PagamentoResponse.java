package com.dio.pagamento.dto;

public record PagamentoResponse(
    String idTransacao,
    String status,
    String mensagem
) {}