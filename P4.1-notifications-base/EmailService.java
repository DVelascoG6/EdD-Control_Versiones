public class EmailService implements NotificationService {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Enviando EMAIL a " + recipient);
        System.out.println("Mensaje: " + message);
    }

}