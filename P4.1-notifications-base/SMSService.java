public class SMSService implements NotificationService {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Enviando SMS a " + recipient);
        System.out.println("Mensaje: " + message);
    }

}