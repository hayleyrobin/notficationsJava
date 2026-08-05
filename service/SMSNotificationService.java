package service;
public class SMSNotificationService  implements NotificationService{

    @Override
    public void send(String recipient, String message) {
        System.out.println("SMS sent to " + recipient + ": " + message);
    }
    
}
