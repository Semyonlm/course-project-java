public class Sale {
    private BaseProduct product;
    private DiscountPolicy policy;

    public Sale(BaseProduct product, DiscountPolicy policy) {
        this.product = product;
        this.policy = policy;
    }

    public void setPolicy(DiscountPolicy policy) { this.policy = policy; }

    public void printFinalPrice() {
        double finalPrice = policy.calculateDiscount(product.getPrice());
        System.out.println("Товар: " + product.getTitle() + " | Итоговая цена: " + finalPrice + " руб.");
    }
}