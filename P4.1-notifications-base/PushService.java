public class PushService implements NotificationService {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Enviando PUSH a " + recipient);
        System.out.println("Mensaje: " + message);
    }

}