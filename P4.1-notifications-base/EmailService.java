public class EmailService implements NotificationService {
    
    @Override
    public void send(String message, String recipient) {
        if (!validate(recipient)){
            NotificationLogger.log("EMAIL", recipient, false);
            return;
        }
        System.out.println("[EMAIL] Enviando a " + recipient + ": " + message);
        NotificationLogger.log("EMAIL", recipient, true);
    }

    @Override
    public boolean validate(String recipient) {
        return recipient != null && recipient.contains("@");
    }
}
