package br.com.superdev;


import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPedidoTest {
    @Test
    void deveCalcularSubtotalQuandoPrecoDezEQuantidadeTres(){
        // O que são os 3 AAA dos testes?
        // Arrange: Preparar e organizar o cenário de teste
        CalculadoraPedido calculadora = new CalculadoraPedido();

        // Act: Executar o cenário de teste
        double subtotal = calculadora.calculadoraSubtotal(10.00, 3);

        // Assert: Verificar o resultado do cenário de teste
        assertEquals(30.00, subtotal, 0.001);
    }

}
