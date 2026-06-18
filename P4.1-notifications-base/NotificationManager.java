public class NotificationManager {
    
    private NotificationService service;

    public NotificationManager(NotificationService service) {
        this.service = service;
    }

    public void send(String message, String recipient) {
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío");
        }
        if (recipient == null || recipient.isEmpty()) {
            throw new IllegalArgumentException("El destinatario no puede estar vacío");
        }
        service.send(message, recipient);
    }
}
