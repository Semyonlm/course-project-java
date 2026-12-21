import java.util.function.DoubleUnaryOperator;

public interface DiscountPolicy {
    double apply(double basePrice);

    static DiscountPolicy noDiscount() {
        return basePrice -> basePrice;
    }

    static DiscountPolicy studentDiscount() {
        return basePrice -> basePrice * 0.85;
    }

    static DiscountPolicy promoDiscount(double amount) {
        return basePrice -> Math.max(0.0, basePrice - amount);
    }
}