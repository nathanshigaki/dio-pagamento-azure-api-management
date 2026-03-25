package com.dio.pagamento.dto;

import java.math.BigDecimal;

public record PagamentoRequest(
    String numeroCartao,
    String nomeTitular,
    BigDecimal valor,
    String cvv
) {}
