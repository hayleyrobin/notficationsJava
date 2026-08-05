public class NotificationManager {
    // final = This dependency is fixed for the lifetime of this object.
    private final NotificationService notificationStrategy; // selected notification strategy

    public NotificationManager(NotificationService notificationService){
        this.notificationStrategy = notificationService;
    }

    public void notifyUser(String recipient, String message){
        notificationStrategy.send(recipient, message);
    }

}
