public class SMSService implements NotificationService {

    @Override
    public void send(String message, String recipient) {
        if (!validate(recipient)) {
            NotificationLogger.log("SMS", recipient, false);
            return;
        }
        System.out.println("[SMS] Enviando a " + recipient + ": " + message);
        NotificationLogger.log("SMS", recipient, true);
    }

    @Override
    public boolean validate(String recipient) {
        return recipient != null && recipient.startsWith("+") && recipient.length() >= 9;
    }
}
