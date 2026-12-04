package br.com.esdevcode;

public class SmsNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println(
                "Enviar por sms \n" + message
        );
    }
}
