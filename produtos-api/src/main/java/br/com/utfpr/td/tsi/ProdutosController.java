package br.com.utfpr.td.tsi;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProdutosController {

    private static final List<Produto> PRODUTOS = List.of(
        new Produto(1L, "Notebook", new BigDecimal("3500.00")),
        new Produto(2L, "Mouse", new BigDecimal("150.00")),
        new Produto(3L, "Teclado", new BigDecimal("250.00"))
    );

    @GetMapping("/produtos")
    public List<Produto> listar() {
        return PRODUTOS;
    }
}
