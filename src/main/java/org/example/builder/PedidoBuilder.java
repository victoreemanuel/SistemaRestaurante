package org.example.builder;

public class PedidoBuilder {
    String pao = "Frances";
    String carne = "Bovina";
    String queijo = "Prato";
    double preco = 15.00;

    public PedidoBuilder pao(String pao) {
        this.pao = pao;
        return this;
    }

    public PedidoBuilder carne(String carne) {
        this.carne = carne;
        return this;
    }

    public PedidoBuilder queijo(String queijo) {
        this.queijo = queijo;
        return this;
    }

    public PedidoBuilder preco(double preco) {
        this.preco = preco;
        return this;
    }

    public Pedido build() {
        return new Pedido(pao, carne, queijo, preco);
    }
}