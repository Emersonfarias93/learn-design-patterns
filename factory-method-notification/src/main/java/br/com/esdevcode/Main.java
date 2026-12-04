package br.com.esdevcode;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        NotificationSevice sms = new SmsNotificationService();
        sms.sendNotification("Oi, Maria...");

        NotificationSevice email = new EmailNotificationService();
        email.sendNotification("Oi, Maria...");

        NotificationSevice whatsapp = new WhatsAppNotificationService();
        whatsapp.sendNotification("oi, Jhon..");
    }
}