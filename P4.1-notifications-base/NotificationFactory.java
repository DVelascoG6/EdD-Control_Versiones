public class NotificationFactory {

    public static NotificationService createService(String type) {

        if (type.equalsIgnoreCase("email")) {
            return new EmailService();
        }

        if (type.equalsIgnoreCase("sms")) {
            return new SMSService();
        }

        if (type.equalsIgnoreCase("push")) {
            return new PushService();
        }

        throw new IllegalArgumentException("Tipo de notificación no soportado");
    }

}