package service;
public class PushNotificationService implements NotificationService {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Pushing " + recipient + ": " + message);
    }
    
}
