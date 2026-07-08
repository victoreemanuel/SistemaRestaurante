package org.example.observer;

public class Cliente implements Observador {
    String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }

    public void atualizar(String status) {
        System.out.println(nome + ", seu pedido agora esta: " + status);
    }
}
