package manager;

import java.util.Map;

import service.NotificationService;

public class NotificationManager {
    // final = This dependency(class chosen) is fixed for the lifetime of this object.
    private final Map<String, NotificationService> notificationStrategies; // selected notification strategy

    public NotificationManager(Map<String, NotificationService> notificationServices){
        this.notificationStrategies = notificationServices;
    }

    public void notifyUser(String notificationType, String recipient, String message){
        NotificationService selectedStrategy = notificationStrategies.get(notificationType.toLowerCase()); // get the type of notifcation
        
        // guard
        if(selectedStrategy == null) {
            throw new IllegalArgumentException(
                "Unsupported notification type: " + notificationType
            );
        }
        selectedStrategy.send(recipient, message);
    }

}
