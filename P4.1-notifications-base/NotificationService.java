public interface NotificationService {
    void send(String message, String recipient);
    boolean validate(String recipient);
}
