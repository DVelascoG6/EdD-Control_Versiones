public class Main {
    public static void main(String[] args) {
        NotificationManager emailManager = new NotificationManager(NotificationFactory.create("email"));
        emailManager.send("Bienvenido al sistema", "usuario@email.com");

        NotificationManager smsManager = new NotificationManager(NotificationFactory.create("sms"));
        smsManager.send("Tu código es 1234", "+34123456789");

        NotificationManager pushManager = new NotificationManager(NotificationFactory.create("push"));
        pushManager.send("Tienes un nuevo mensaje", "user_device_001");
    }
}
