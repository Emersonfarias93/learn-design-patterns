package br.com.esdevcode;

public class SmsNotificationService extends NotificationSevice{
    @Override
    protected Notification createNotification() {
        return new SmsNotification();
    }
}
