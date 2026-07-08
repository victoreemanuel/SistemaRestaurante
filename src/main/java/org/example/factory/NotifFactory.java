package org.example.factory;

public class NotifFactory {
    public static Notificacao criar(String tipo) {
        if (tipo.equalsIgnoreCase("EMAIL")) {
            return new NotifEmail();
        } else if (tipo.equalsIgnoreCase("SMS")) {
            return new NotifSMSAdapter();
        }
        return null;
    }
}