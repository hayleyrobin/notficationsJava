import java.util.HashMap;
import java.util.Map;

import manager.NotificationManager;
import service.EmailNotificationService;
import service.NotificationService;
import service.PushNotificationService;
import service.SMSNotificationService;
public class Main {

    public static void main(String[] args) {
        Map<String, NotificationService> notificationStrategies = new HashMap<>();

        notificationStrategies.put("email", new EmailNotificationService());
        notificationStrategies.put("sms", new SMSNotificationService());
        notificationStrategies.put("push", new PushNotificationService());

        NotificationManager notificationManager = new NotificationManager(notificationStrategies);
        notificationManager.notifyUser("sms", "555-928", "Your order is ready!");
        notificationManager.notifyUser("email", "hayley@example.com", "Your interview is tomorrow!");
    }
}