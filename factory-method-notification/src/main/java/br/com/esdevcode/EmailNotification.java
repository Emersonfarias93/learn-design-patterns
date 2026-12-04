package br.com.esdevcode;

public class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println(
                "Enviar mensagem por email \n" + message
        );
    }
}
