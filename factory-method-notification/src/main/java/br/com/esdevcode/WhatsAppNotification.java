package br.com.esdevcode;

public class WhatsAppNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println(
                "Enviar mensagem por whatsapp \n" + message
        );
    }
}
