package br.com.esdevcode;

public abstract class NotificationSevice {

    protected abstract Notification createNotification();

    public void sendNotification(String message) {
        Notification notification = createNotification();
        notification.send(message);
    }
}
