package br.com.esdevcode;

public class EmailNotificationService extends NotificationSevice {
    @Override
    protected Notification createNotification() {
        return new EmailNotification();
    }
}
