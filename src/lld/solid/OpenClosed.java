package lld.solid;

// O - Open/Closed Principle (OCP)
// Existing tested code ko modify kiye bina naya feature extend karne ki ability.
// Kal ko naya discount aaye to bas ek nayi class banao, PriceCalculator ko mat chhedo.
interface Discount {
    double apply(double price);
}

class FestivalDiscount implements Discount {
    @Override
    public double apply(double price) {
        return price * 0.90; // 10% off
    }
}

class VipDiscount implements Discount {
    @Override
    public double apply(double price) {
        return price * 0.80; // 20% off
    }
}

class PriceCalculator {
    public double finalPrice(double price, Discount discount) {
        return discount.apply(price);
    }
}

public class OpenClosed {
    public static void main(String[] args) {
        PriceCalculator calc = new PriceCalculator();
        System.out.println("Festival: " + calc.finalPrice(1000, new FestivalDiscount()));
        System.out.println("VIP: " + calc.finalPrice(1000, new VipDiscount()));
    }
}
