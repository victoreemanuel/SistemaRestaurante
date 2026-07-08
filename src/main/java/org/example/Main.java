package org.example;

import org.example.builder.Pedido;
import org.example.builder.PedidoBuilder;

import org.example.decorator.ItemPedido;
import org.example.decorator.PedidoBasico;
import org.example.decorator.EmbalagemEspecial;

import org.example.strategy.TipoEntrega;
import org.example.strategy.Motoboy;

import org.example.factory.Notificacao;
import org.example.factory.NotifFactory;

import org.example.observer.Cliente;
import org.example.observer.PedidoMonitorado;


public class Main {
    public static void main(String[] args) {
        Pedido p1 = new PedidoBuilder()
                .pao("Brioche")
                .carne("Frango")
                .queijo("Cheddar")
                .preco(18.00)
                .build();

        ItemPedido comEmbalagem = new EmbalagemEspecial(new PedidoBasico(p1));
        System.out.println(comEmbalagem.getDescricao());

        double total = comEmbalagem.getPreco();
        System.out.println("subtotal: " + total);

        TipoEntrega entrega = new Motoboy();
        double frete = entrega.calcular(total);
        total = total + frete;

        System.out.println("frete: " + frete);
        System.out.println("total do pedido: " + total);
        System.out.println();

        PedidoMonitorado monitor = new PedidoMonitorado();
        Cliente victor = new Cliente("Victor");
        monitor.addObservador(victor);

        monitor.setStatus("Preparando");
        monitor.setStatus("Saiu para entrega");
        System.out.println();

        Notificacao email = NotifFactory.criar("e-mail");
        if (email != null)
            email.enviar("Pedido de R$ " + total + " entregue!");

        Notificacao sms = NotifFactory.criar("sms");
        if (sms != null)
            sms.enviar("Pedido entregue com sucesso");
    }
}