interface MessageSender { void envoyer(String message);
    }
class SmsSender implements MessageSender {
    public void envoyer(String message){System.out.println("SMS : "+message);} }
class EmailSender implements MessageSender {
    public void envoyer(String message){System.out.println("Email : "+message);} }
class NotificationService { private final MessageSender sender;
    NotificationService(MessageSender sender){this.sender=sender;} void notifier(String message){sender.envoyer(message);} }

public class Main {
    public static void main(String[] args) {
        new NotificationService(new SmsSender()).notifier("Commande reçue");
        new NotificationService(new EmailSender()).notifier("Commande reçue");
    }
}
