import java.time.LocalDateTime;

public class NotificationLogger {
    
    public static void log(String type, String recipient, boolean success) {
        String status = success ? "OK" : "FAIL";
        System.out.println("[LOG " + LocalDateTime.now() + "] " + type + " -> " + recipient + " | Estado: " + status);
    }
}
