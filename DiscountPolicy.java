public interface DiscountPolicy {
    double calculateDiscount(double price);
}

class NoDiscount implements DiscountPolicy {
    @Override
    public double calculateDiscount(double price) { return price; }
}

class StudentDiscount implements DiscountPolicy {
    @Override
    public double calculateDiscount(double price) { return price * 0.85; }
}