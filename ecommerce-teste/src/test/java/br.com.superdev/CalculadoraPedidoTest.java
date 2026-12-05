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

    @Test
    void deveCalcularValorFinalQuandoPrecoDezQuantidadeTresEDescontoDezPorCento() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(10.00, 3, 10);
        assertEquals(27.00, valorFinal, 0.001);
    }

    @Test
    void deveCalcularValorFinalQuandoPrecoVinteeCincoQuantidadeQuatroDescontoVinteCincoPorCento(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(25.0, 4, 25);
        assertEquals(75.00, valorFinal, 0.001);

    }

    @Test
    void deveCalcularValorFinalQuandoPrecoDozeCinquentaQuantidadeOitoDescontoQuinzePorCento(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(12.50, 8, 15);
        assertEquals(85.00,valorFinal,0.001);
    }

    @Test
    void deveCalcularValorFinalQuandoQuantidadeForNoveSemBonusDeVolume() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(10.00, 9, 10);
        assertEquals(81.00, valorFinal, 0.001);
    }

    @Test
    void deveCalcularValorFinalQuandoQuantidadeForDezComBonusDeVolume() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(10.00, 10, 10);
        assertEquals(85.00, valorFinal, 0.001);
    }

    @Test
    void deveCalcularValorFinalQuandoDescontoForExatamenteCinquentaPorCento() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(20.00, 5, 50);
        assertEquals(50.00, valorFinal, 0.001);
    }

    @Test
    void deveCalcularValorFinalQundoPassadeCinquentaPorCento() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(20.00, 5, 60);
        assertEquals(50.00, valorFinal, 0.001);
    }

    @Test
    void deveAplicarTetoDeCinquentaPorCentoAposBonusDeVolume() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calcularValorFinal(10.00, 10, 48);
        assertEquals(50.00, valorFinal, 0.001);

        System.out.println("Valor final: R$ " + valorFinal);
    }

}

// --- Combinação das duas regras ---
//
//   Cenário 8: R$ 10,00 × 10 com 48%: o bônus de volume leva a 53%,
//      e o teto traz de volta para 50%.
//      Subtotal R$ 100,00, desconto R$ 50,00 → valor final R$ 50,00.
//      Se o teto fosse aplicado antes do bônus, daria 53% e R$ 47,00:
//      este teste garante a ordem das regras.