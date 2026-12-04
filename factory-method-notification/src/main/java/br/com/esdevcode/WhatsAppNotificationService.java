package br.com.esdevcode;

public class WhatsAppNotificationService extends NotificationSevice {
    @Override
    protected Notification createNotification() {
        return new WhatsAppNotification();
    }
}
