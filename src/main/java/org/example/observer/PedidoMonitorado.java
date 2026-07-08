package org.example.observer;

import java.util.ArrayList;
import java.util.List;

public class PedidoMonitorado {
    List<Observador> observadores = new ArrayList<>();
    String status;

    public void addObservador(Observador o) {
        observadores.add(o);
    }

    public void setStatus(String s) {
        status = s;
        for (Observador o : observadores) {
            o.atualizar(status);
        }
    }
}