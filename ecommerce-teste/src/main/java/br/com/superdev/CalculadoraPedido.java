package br.com.superdev;

public class CalculadoraPedido {
    public double calculadoraSubtotal(double precoUnitario, int quantidade){
        double subtotal = precoUnitario * quantidade;
        // Arredonda para 2 casas decimais (centavos)
        return Math.round(subtotal * 100) / 100.0;
    }
}