package br.com.utfpr.td.tsi;

import java.math.BigDecimal;

public record Produto(Long id, String nome, BigDecimal preco) {
}
