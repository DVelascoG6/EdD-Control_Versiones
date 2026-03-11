public class PushService implements NotificationService {
    
    @Override
    public void send(String message, String recipient) {
        if (!validate(recipient)) {
            NotificationLogger.log("PUSH", recipient, false);
            return;
        }
        System.out.println("[PUSH] Enviando a " + recipient + ": " + message);
        NotificationLogger.log("PUSH", recipient, true);
    }

    @Override
    public boolean validate(String recipient) {
        return recipient != null && !recipient.isEmpty();
    }
}
