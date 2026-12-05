package br.com.superdev;

public class CalculadoraPedido {
    public double calculadorSubtotal(double precoUnitario, int quantidade) {
        double subtotal = precoUnitario * quantidade;
        // Arredonda para 2 casas decimais (centavos)
        return Math.round(subtotal * 100) / 100.0;
    }

    /*
     * git checkout main
     * git pull origin main
     * git checkout -b feature/calculadora
     */

    public double calcularDesconto(double valor, double percentual) {
        double desconto = valor * percentual / 100;
        return Math.round(desconto * 100) / 100.0;
    }

    public double calcularValorFinal(double precoUnitario, int quantidade, double percentualDesconto) {
        double percentualAplicado = percentualDesconto;
        if (quantidade >= 10) {
            percentualAplicado = percentualAplicado + 5;
        }

        if (percentualAplicado > 50) {
            percentualAplicado = 50;
        }

        double subtotal = calculadorSubtotal(precoUnitario, quantidade);
        double desconto = calcularDesconto(precoUnitario, percentualAplicado);
        double valorFinal = subtotal - desconto;
        return Math.round(valorFinal * 100) / 100.0;
    }

}



