package lld.oop;

// Inheritance + Polymorphism: common contract parent me, specific behaviour child me.
// LLD me ye bada if-else / switch block hatane ke kaam aata hai.
abstract class Notification {
    protected String recipient;

    public Notification(String recipient) {
        this.recipient = recipient;
    }

    public abstract void send(String message);
}

class EmailNotification extends Notification {
    public EmailNotification(String recipient) {
        super(recipient);
    }

    @Override
    public void send(String message) {
        System.out.println("Email to " + recipient + ": " + message);
    }
}

class SmsNotification extends Notification {
    public SmsNotification(String recipient) {
        super(recipient);
    }

    @Override
    public void send(String message) {
        System.out.println("SMS to " + recipient + ": " + message);
    }
}

public class InheritanceAndPolymorphismDemo {
    public static void main(String[] args) {
        // Runtime polymorphism: same method call, alag behaviour
        Notification n1 = new EmailNotification("user@example.com");
        Notification n2 = new SmsNotification("+91-9876543210");

        n1.send("Order confirmed!");
        n2.send("OTP is 4321");
    }
}
