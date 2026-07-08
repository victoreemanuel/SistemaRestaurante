package org.example.decorator;

public class EmbalagemEspecial implements ItemPedido {
    ItemPedido item;

    public EmbalagemEspecial(ItemPedido item) {
        this.item = item;
    }

    public String getDescricao() {
        return item.getDescricao() + " + embalagem termica";
    }

    public double getPreco() {
        return item.getPreco() + 2.50;
    }
}