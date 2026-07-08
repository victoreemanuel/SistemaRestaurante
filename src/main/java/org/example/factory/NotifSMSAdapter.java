package org.example.factory;

class NotifSMSAdapter implements Notificacao {
    SistemaSMSAntigo antigo = new SistemaSMSAntigo();

    public void enviar(String msg) {
        antigo.dispararSMS(msg, 55);
    }
}