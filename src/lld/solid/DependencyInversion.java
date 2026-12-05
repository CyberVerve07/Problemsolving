package lld.solid;

// D - Dependency Inversion Principle (DIP)
// High-level business logic concrete DB/API par nahi, abstraction (interface) par depend kare.
// Constructor injection se testing aur DB switch dono easy ho jaate hain.
interface Database {
    void saveOrder(String orderId);
}

class MySqlDatabase implements Database {
    @Override
    public void saveOrder(String orderId) {
        System.out.println("Order " + orderId + " saved in MySQL");
    }
}

class MongoDatabase implements Database {
    @Override
    public void saveOrder(String orderId) {
        System.out.println("Order " + orderId + " saved in MongoDB");
    }
}

class OrderService {
    private final Database db;

    public OrderService(Database db) {
        this.db = db;
    }

    public void placeOrder(String orderId) {
        db.saveOrder(orderId);
    }
}

public class DependencyInversion {
    public static void main(String[] args) {
        OrderService mysqlService = new OrderService(new MySqlDatabase());
        mysqlService.placeOrder("ORD-101");

        OrderService mongoService = new OrderService(new MongoDatabase());
        mongoService.placeOrder("ORD-102");
    }
}
