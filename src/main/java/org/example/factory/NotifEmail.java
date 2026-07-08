package org.example.factory;

class NotifEmail implements Notificacao {
    public void enviar(String msg) {
        System.out.println("[EMAIL] " + msg);
    }
}