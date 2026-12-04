package memory;

// Ye code interview me bolna
enum PaymentStatus {
    PENDING("Payment pending"),
    SUCCESS("Payment done"),
    FAILED("Payment failed");

    private final String message;
    PaymentStatus(String message) {
        this.message = message;
    }
    public String getMessage() { return message; }
}
//"Enum is the best way to create Singleton. Because Enum is thread-safe by default,
// and JVM guarantees only one instance.
// It also prevents reflection and serialization attacks, which normal Singleton cannot.


//"Enum is a special type in Java that represents a fixed set of constants.
// For example, Days, OrderStatus, PaymentStatus."
//Q. Can Enum have constructor?
//
//"Yes, but it must be private. We cannot create Enum objects using new. JVM creates them."
//
//Q. Can Enum implement interface?
//
//"Yes, Enum can implement an interface, but it cannot extend a class because it already extends java.lang.Enum."