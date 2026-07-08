package org.example.builder;

public class Pedido {
    String pao;
    String carne;
    String queijo;
    double preco;

    public Pedido(String pao, String carne, String queijo, double preco) {
        this.pao = pao;
        this.carne = carne;
        this.queijo = queijo;
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public String getDescricao() {
        return "Lanche de pao " + pao + ", carne " + carne + " e queijo " + queijo;
    }
}