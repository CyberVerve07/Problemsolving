package lld.oop;

// Abstraction: sirf "kya karna hai" expose karo, "kaise karna hai" hide rakho.
// LLD me isse loose coupling milti hai - kal ko gateway badalna ho to caller code nahi badlega.
interface PaymentGateway {
    void pay(double amount);
}

class RazorpayGateway implements PaymentGateway {
    @Override
    public void pay(double amount) {
        // yahan Razorpay ki actual API/SDK call hogi
        System.out.println("Paid " + amount + " via Razorpay");
    }
}

class StripeGateway implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Stripe");
    }
}

public class AbstractionDemo {
    public static void main(String[] args) {
        PaymentGateway gateway = new RazorpayGateway();
        gateway.pay(499.0);

        gateway = new StripeGateway();
        gateway.pay(999.0);
    }
}
