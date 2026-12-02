class SmsSender { void envoyer(String message){System.out.println("SMS : "+message);} }
class NotificationService { private final SmsSender sender=new SmsSender();
    void notifier(String message){sender.envoyer(message);} }

public class Main {
    public static void main(String[] args) {
        new NotificationService().notifier("Commande reçue");
    }
}
