package br.com.superdev;


import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPedidoTest {
    @Test
    void deveCalcularSubtotalQuandoPrecoDezEQuantidadeTres() {
        // O que são os 3 AAA dos testes?
        // Arrange: Preparar e organizar o cenário de teste
        CalculadoraPedido calculadora = new CalculadoraPedido();

        // Act: Executar o cenário de teste
        double subtotal = calculadora.calculadorSubtotal(10.00, 3);

        // Assert: Verificar o resultado do cenário de teste
        assertEquals(30.00, subtotal, 0.001);
    }

    @Test
    void deveCalcularSubtotalQuandoPrecoDezenoveNocentaQuantidadeDois() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double subtotal = calculadora.calculadorSubtotal(19.90, 2);
        assertEquals(39.80, subtotal, 0.001);
    }

    @Test
    void deveCalcularSubtotalQuandoPrecoDezeCinquentaQuantidadeTres() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double subtotal = calculadora.calculadorSubtotal(12.50, 3);
        assertEquals(37.50, subtotal, 0.001);
    }


        @Test
        void deveCalcularDescontoQuandoValorCemEPercentualDez() {
            CalculadoraPedido calculadora = new CalculadoraPedido();
            double desconto = calculadora.calcularDesconto(100.00, 10);
            assertEquals(10.00, desconto, 0.001);
        }

        @Test
        void deveCalcularDescontoQuandoValorDuzentosEPercentualVinte() {
            CalculadoraPedido calculadora = new CalculadoraPedido();
            double desconto = calculadora.calcularDesconto(200.00, 20);
            assertEquals(40.00, desconto, 0.001);
        }

        @Test
        void deveCalcularDescontoQuandoValorCinquentaEPercentualQuinze() {
            CalculadoraPedido calculadora = new CalculadoraPedido();
            double desconto = calculadora.calcularDesconto(50.00, 15);
            assertEquals(7.50, desconto, 0.001);
        }


}
