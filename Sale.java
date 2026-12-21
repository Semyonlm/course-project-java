public class Sale {
    private final BaseProduct product;
    private DiscountPolicy policy;

    public Sale(BaseProduct product, DiscountPolicy policy) {
        this.product = product;
        this.policy = policy;
    }

    public void setPolicy(DiscountPolicy policy) {
        this.policy = policy;
    }

    public double finalPrice() {
        return policy.apply(product.getPrice().asDouble());
    }

    public void printFinalPrice() {
        System.out.printf("Товар: %s | Итоговая цена: %.2f руб.%n",
                product.getTitle(), finalPrice());
    }
}