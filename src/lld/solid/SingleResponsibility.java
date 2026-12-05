package lld.solid;

// S - Single Responsibility Principle (SRP)
// Ek class ka sirf ek kaam (ek hi reason to change) hona chahiye.
// Agar calculation, printing aur DB save sab ek class me hoga to ek change se sab toot sakta hai.
class Invoice {
    private String item;
    private double price;
    private int quantity;

    public Invoice(String item, double price, int quantity) {
        this.item = item;
        this.price = price;
        this.quantity = quantity;
    }

    public double calculateTotal() {
        return price * quantity;
    }

    public String getItem() {
        return item;
    }
}

class InvoicePrinter {
    public void print(Invoice invoice) {
        System.out.println(invoice.getItem() + " -> Total: " + invoice.calculateTotal());
    }
}

class InvoiceRepository {
    public void save(Invoice invoice) {
        System.out.println("Saved invoice for " + invoice.getItem() + " to DB");
    }
}

public class SingleResponsibility {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("Keyboard", 1200, 2);
        new InvoicePrinter().print(invoice);
        new InvoiceRepository().save(invoice);
    }
}
