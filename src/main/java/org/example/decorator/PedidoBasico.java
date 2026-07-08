package org.example.decorator;

import org.example.builder.Pedido;

public class PedidoBasico implements ItemPedido {
    Pedido pedido;

    public PedidoBasico(Pedido pedido) {
        this.pedido = pedido;
    }

    public String getDescricao() {
        return pedido.getDescricao();
    }

    public double getPreco() {
        return pedido.getPreco();
    }
}
